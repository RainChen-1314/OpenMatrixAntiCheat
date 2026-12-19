package matrix.tools;

import javax.tools.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * 把两套反编译输出（Vineflower / CFR）按“能编译”的标准逐类合并到 outDir，
 * 并写一份 report（TSV：compiles / needs-bytecode）。
 *
 * usage: MergeSources <vfDir> <cfrDir> <outDir> <reportFile> <classpath> [workDir]
 */
public class MergeSources {
    public static void main(String[] args) throws Exception {
        Path vf = Paths.get(args[0]);
        Path cfr = Paths.get(args[1]);
        Path out = Paths.get(args[2]);
        Path report = Paths.get(args[3]);
        String cp = args[4];
        Path work = args.length > 5 ? Paths.get(args[5]) : Files.createTempDirectory("merge");

        Set<String> vfBad = failingFiles(vf, cp, work.resolve("vf-out"));
        Set<String> cfrBad = failingFiles(cfr, cp, work.resolve("cfr-out"));
        System.out.println("vineflower failing=" + vfBad.size() + " cfr failing=" + cfrBad.size());

        deleteRecursively(out);
        Files.createDirectories(out);

        List<String> lines = new ArrayList<>();
        List<Path> vfFiles = listJava(vf);
        int fromCfr = 0, uncompilable = 0;
        for (Path f : vfFiles) {
            String rel = vf.relativize(f).toString().replace('\\', '/');
            Path target = out.resolve(rel);
            Files.createDirectories(target.getParent());
            boolean vfFailed = vfBad.contains(f.toAbsolutePath().toString());
            Path cfrFile = cfr.resolve(rel);
            boolean cfrFailed = Files.exists(cfrFile)
                    && cfrBad.contains(cfrFile.toAbsolutePath().toString());
            Path pick = f;
            if (vfFailed && Files.exists(cfrFile) && !cfrFailed) {
                pick = cfrFile;
                fromCfr++;
            }
            Files.copy(pick, target, StandardCopyOption.REPLACE_EXISTING);
            String status = (vfFailed && cfrFailed) ? "needs-bytecode" : "compiles";
            if (vfFailed && cfrFailed) uncompilable++;
            lines.add(status + "\t" + rel);
        }
        Collections.sort(lines);
        Files.write(report, lines, StandardCharsets.UTF_8);
        System.out.println("merged=" + vfFiles.size() + " fromCfr=" + fromCfr
                + " compiles=" + (vfFiles.size() - uncompilable)
                + " needs-bytecode=" + uncompilable);
    }

    /** 编译整个目录，返回失败文件（绝对路径）集合 */
    static Set<String> failingFiles(Path dir, String cp, Path outDir) throws IOException {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("需要 JDK（找不到 javac）");
        List<Path> files = listJava(dir);
        Set<String> bad = new LinkedHashSet<>();
        if (files.isEmpty()) return bad;
        Files.createDirectories(outDir);

        // javac 在“解析阶段”出错时不会继续做类型检查，因此单轮只能看到语法错误。
        // 迭代：每轮剔除已知坏文件再编，直到不再产生新错误。
        for (int round = 0; round < 6; round++) {
            List<Path> candidates = new ArrayList<>();
            for (Path f : files) if (!bad.contains(f.toAbsolutePath().toString())) candidates.add(f);
            if (candidates.isEmpty()) break;
            Set<String> roundBad = compileOnce(compiler, candidates, cp, outDir);
            if (roundBad.isEmpty()) break;
            int before = bad.size();
            bad.addAll(roundBad);
            if (bad.size() == before) break;
        }
        return bad;
    }

    static Set<String> compileOnce(JavaCompiler compiler, List<Path> files, String cp, Path outDir)
            throws IOException {
        Set<String> bad = new LinkedHashSet<>();
        try (StandardJavaFileManager fm = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
            Iterable<? extends JavaFileObject> units = fm.getJavaFileObjectsFromPaths(files);
            List<String> opts = new ArrayList<>(Arrays.asList(
                    "-nowarn", "-encoding", "UTF-8", "-proc:none", "-Xmaxerrs", "100000",
                    "--release", "8",
                    "-d", outDir.toString()));
            if (cp != null && !cp.isEmpty()) { opts.add("-classpath"); opts.add(cp); }
            DiagnosticCollector<JavaFileObject> dc = new DiagnosticCollector<>();
            StringWriter sw = new StringWriter();
            JavaCompiler.CompilationTask task = compiler.getTask(sw, fm, dc, opts, null, units);
            try { task.call(); } catch (Throwable ignore) { /* 收集诊断即可 */ }
            for (Diagnostic<? extends JavaFileObject> d : dc.getDiagnostics()) {
                if (d.getKind() != Diagnostic.Kind.ERROR) continue;
                JavaFileObject src = d.getSource();
                if (src == null) continue;
                Path p = Paths.get(src.toUri()).toAbsolutePath().normalize();
                bad.add(p.toString());
            }
        }
        return bad;
    }

    static List<Path> listJava(Path dir) throws IOException {
        List<Path> out = new ArrayList<>();
        if (!Files.isDirectory(dir)) return out;
        try (var s = Files.walk(dir)) {
            s.filter(p -> p.toString().endsWith(".java")).forEach(out::add);
        }
        Collections.sort(out);
        return out;
    }

    static void deleteRecursively(Path p) throws IOException {
        if (!Files.exists(p)) return;
        try (var s = Files.walk(p)) {
            List<Path> all = new ArrayList<>();
            s.forEach(all::add);
            Collections.reverse(all);
            for (Path x : all) Files.deleteIfExists(x);
        }
    }
}
