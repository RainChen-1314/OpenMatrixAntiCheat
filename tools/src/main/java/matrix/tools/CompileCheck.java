package matrix.tools;

import javax.tools.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class CompileCheck {
    public static void main(String[] args) throws Exception {
        // usage: CompileCheck <cp> <listFile> <outDir> <reportFile>
        String cp = args[0];
        List<String> files = Files.readAllLines(Paths.get(args[1]), StandardCharsets.UTF_8);
        Path outDir = Paths.get(args[2]);
        Files.createDirectories(outDir);
        Path report = Paths.get(args[3]);

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        StandardJavaFileManager fm = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8);
        List<String> opts = Arrays.asList("-nowarn", "-encoding", "UTF-8", "-proc:none", "-Xmaxerrs", "50", "-d", outDir.toString());
        // classpath may contain multiple entries separated by File.pathSeparator
        String fullCp = cp;
        StringBuilder sb = new StringBuilder();
        for (String f : files) {
            Path p = Paths.get(f);
            if (!Files.exists(p)) { sb.append("MISSING\t").append(f).append('\n'); continue; }
            DiagnosticCollector<JavaFileObject> dc = new DiagnosticCollector<>();
            Iterable<? extends JavaFileObject> units = fm.getJavaFileObjectsFromPaths(Collections.singletonList(p));
            List<String> withCp = new ArrayList<>();
            withCp.add("-classpath"); withCp.add(cp);
            withCp.addAll(opts);
            StringWriter sw = new StringWriter();
            JavaCompiler.CompilationTask task = compiler.getTask(sw, fm, dc, withCp, null, units);
            boolean ok;
            try { ok = task.call(); } catch (Throwable t) { ok = false; sw.append(t.toString()).append('\n'); }
            int errs = 0;
            StringBuilder first = new StringBuilder();
            for (Diagnostic<? extends JavaFileObject> d : dc.getDiagnostics()) {
                if (d.getKind() == Diagnostic.Kind.ERROR) {
                    errs++;
                    if (first.length() == 0) first.append(d.getLineNumber()).append(": ").append(d.getMessage(Locale.ROOT).replace('\n', ' '));
                }
            }
            sb.append(ok ? "OK\t" : "FAIL\t").append(f).append('\t').append(errs).append('\t').append(first.toString().replace("\r", " ")).append('\n');
            sb.append(sw);
            sb.append('\n');
        }
        Files.write(report, sb.toString().getBytes(StandardCharsets.UTF_8));
        long okCount = Files.readAllLines(report, StandardCharsets.UTF_8).stream().filter(l -> l.startsWith("OK\t")).count();
        System.out.println("OK " + okCount + " / " + files.size());
    }
}
