package matrix.tools;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.util.CheckClassAdapter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Matrix 7.20.1 license-removal patcher.
 *
 * 原始 jar 的授权校验全部位于捆绑的原生库
 * (81fcb497-f5bf-4937-8953-b6006ca02ddc/x64-windows.dll 等)：
 *   - HTTPS POST https://cp.rerere.me/api/pub/v1/verifyplus
 *   - token 取自 config.yml / .auth
 *   - 失败输出 "Invalid token" / "Failed to load Matrix AntiCheat, PLS Check Your Network Connection and Token"
 * 原生库只被两个 Java 类的 <clinit> 触发：
 *   me/rerere/matrix/_/wz  -> Loader.registerNativesForClass(1, wz.class) + Hidden0.special_clinit_1_190
 *   me/rerere/matrix/_/lq  -> Loader.registerNativesForClass(0, lq.class) + Hidden0.special_clinit_0_140
 *
 * 本工具做三件事：
 *   1. 删除原生库目录与 .auth（.auth 中那串 96 字节串即授权密文）
 *   2. 用纯 Java 空实现替换 wz / lq（原生校验入口消失，<clinit> 不再加载 .dll）
 *   3. 把 Matrix 的授权状态与密钥改写为常量：
 *        Matrix.6()V / 6(String)V  -> 固定密钥 "1234qwer"
 *        Matrix.2(Object[])Z       -> 恒 true（6q 授权位）
 *   输出一个不联网、不读 token、密钥固定 1234qwer 的可运行插件 jar。
 */
public final class LicensePatcher implements Opcodes {

    public static final String FIXED_KEY = "1234qwer";

    private static final String MATRIX = "me/rerere/matrix/Matrix";
    private static final String WZ = "me/rerere/matrix/_/wz";
    private static final String LQ = "me/rerere/matrix/_/lq";
    private static final String ZS_DESC = "Lme/rerere/matrix/_/zs;";

    /** 需要整类丢弃的原生库目录前缀 */
    private static final String NATIVE_DIR = "81fcb497-f5bf-4937-8953-b6006ca02ddc";

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("usage: matrix-patcher <input.jar> <output.jar>");
            System.exit(2);
        }
        Path in = Path.of(args[0]);
        Path out = Path.of(args[1]);
        if (!Files.isRegularFile(in)) {
            System.err.println("input not found: " + in);
            System.exit(3);
        }
        Files.createDirectories(out.toAbsolutePath().getParent());

        Stats stats = new Stats();
        try (JarFile jar = new JarFile(in.toFile());
             JarOutputStream jos = new JarOutputStream(Files.newOutputStream(out))) {

            // 保留原始 manifest（去掉签名相关条目）
            JarEntry manifestEntry = jar.getJarEntry("META-INF/MANIFEST.MF");
            if (manifestEntry != null) {
                byte[] manifest = readAll(jar.getInputStream(manifestEntry));
                jos.putNextEntry(new JarEntry("META-INF/MANIFEST.MF"));
                jos.write(stripSignatureAttributes(manifest));
                jos.closeEntry();
                stats.manifest = true;
            }

            Enumeration<JarEntry> entries = jar.entries();
            Set<String> emitted = new LinkedHashSet<>();
            while (entries.hasMoreElements()) {
                JarEntry e = entries.nextElement();
                String name = e.getName();

                if (name.equalsIgnoreCase("META-INF/MANIFEST.MF")) {
                    continue;
                }
                // 1) 原生授权库整体移除
                if (name.startsWith(NATIVE_DIR)) {
                    stats.nativeRemoved++;
                    continue;
                }
                // 1b) .auth（token 密文）移除
                if (name.equals(".auth")) {
                    stats.authRemoved = true;
                    continue;
                }
                // 1c) 签名文件移除
                if (name.startsWith("META-INF/") &&
                        (name.endsWith(".SF") || name.endsWith(".RSA") || name.endsWith(".DSA") ||
                         name.endsWith(".EC") || name.startsWith("META-INF/SIG-"))) {
                    stats.signatureRemoved++;
                    continue;
                }
                if (e.isDirectory()) {
                    if (emitted.add(name)) {
                        jos.putNextEntry(new JarEntry(name));
                        jos.closeEntry();
                    }
                    continue;
                }

                // 2) 原生类替换为纯 Java 空实现
                if (name.equals(WZ + ".class")) {
                    writeEntry(jos, name, generateWz());
                    emitted.add(name);
                    stats.wzStubbed = true;
                    continue;
                }
                if (name.equals(LQ + ".class")) {
                    writeEntry(jos, name, generateLq());
                    emitted.add(name);
                    stats.lqStubbed = true;
                    continue;
                }

                byte[] data = readAll(jar.getInputStream(e));

                // 3) Matrix 授权状态 + 固定密钥
                if (name.equals(MATRIX + ".class")) {
                    data = patchMatrix(data, stats);
                }

                if (emitted.add(name)) {
                    writeEntry(jos, name, data);
                }
            }
        }

        System.out.println("[patch] native entries removed : " + stats.nativeRemoved);
        System.out.println("[patch] .auth removed           : " + stats.authRemoved);
        System.out.println("[patch] wz stubbed              : " + stats.wzStubbed);
        System.out.println("[patch] lq stubbed              : " + stats.lqStubbed);
        System.out.println("[patch] Matrix methods rewritten : " + stats.methodsRewritten
                + " " + stats.rewritten);

        verify(out);
        System.out.println("[verify] OK -> " + out.toAbsolutePath());
    }

    // ------------------------------------------------------------------
    // Matrix.class 改写
    // ------------------------------------------------------------------
    private static byte[] patchMatrix(byte[] original, Stats stats) {
        ClassReader cr = new ClassReader(original);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(ASM9, cw) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String desc,
                                             String signature, String[] exceptions) {
                // 私有静态 String 6i 的 setter： public static void 6(String)
                if (name.equals("6") && desc.equals("(Ljava/lang/String;)V")
                        && (access & ACC_STATIC) != 0) {
                    stats.methodsRewritten++;
                    stats.rewritten.add("Matrix.6(String)V -> fixed key");
                    MethodVisitor mv = super.visitMethod(access, name, desc, signature, exceptions);
                    mv.visitCode();
                    mv.visitLdcInsn(FIXED_KEY);
                    mv.visitFieldInsn(PUTSTATIC, MATRIX, "6i", "Ljava/lang/String;");
                    mv.visitInsn(RETURN);
                    mv.visitMaxs(1, 1);
                    mv.visitEnd();
                    return null;
                }
                // 私有静态 String getter： public static String 6()
                if (name.equals("6") && desc.equals("()Ljava/lang/String;")
                        && (access & ACC_STATIC) != 0) {
                    stats.methodsRewritten++;
                    stats.rewritten.add("Matrix.6()String -> fixed key");
                    MethodVisitor mv = super.visitMethod(access, name, desc, signature, exceptions);
                    mv.visitCode();
                    mv.visitLdcInsn(FIXED_KEY);
                    mv.visitInsn(ARETURN);
                    mv.visitMaxs(1, 0);
                    mv.visitEnd();
                    return null;
                }
                // 授权位 6q 的 getter： public static /*synthetic*/ boolean 2(Object[])
                if (name.equals("2") && desc.equals("([Ljava/lang/Object;)Z")
                        && (access & ACC_STATIC) != 0) {
                    stats.methodsRewritten++;
                    stats.rewritten.add("Matrix.2(Object[])Z -> true");
                    MethodVisitor mv = super.visitMethod(access, name, desc, signature, exceptions);
                    mv.visitCode();
                    mv.visitInsn(ICONST_1);
                    mv.visitInsn(IRETURN);
                    mv.visitMaxs(1, 1);
                    mv.visitEnd();
                    return null;
                }
                return super.visitMethod(access, name, desc, signature, exceptions);
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    // ------------------------------------------------------------------
    // wz / lq 空实现（原类全部是 native，入口即原生授权校验）
    // ------------------------------------------------------------------
    private static byte[] generateWz() {
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
        cw.visit(V17, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, WZ, null, "java/lang/Object", null);
        cw.visitSource("wz.java", "/* license verification removed */");

        cw.visitField(ACC_PRIVATE, "threshold", "Z", null, null).visitEnd();

        MethodVisitor ctor = cw.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
        ctor.visitCode();
        ctor.visitVarInsn(ALOAD, 0);
        ctor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
        ctor.visitInsn(RETURN);
        ctor.visitMaxs(1, 1);
        ctor.visitEnd();

        // public final void x(zs) —— 原授权校验入口，现为空实现
        MethodVisitor check = cw.visitMethod(ACC_PUBLIC, "x", "(" + ZS_DESC + ")V", null, null);
        check.visitCode();
        check.visitInsn(RETURN);
        check.visitMaxs(0, 2);
        check.visitEnd();

        cw.visitEnd();
        return cw.toByteArray();
    }

    private static byte[] generateLq() {
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
        cw.visit(V17, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, LQ, null, "java/lang/Object", null);
        cw.visitSource("lq.java", "/* license verification removed */");
        MethodVisitor ctor = cw.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
        ctor.visitCode();
        ctor.visitVarInsn(ALOAD, 0);
        ctor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
        ctor.visitInsn(RETURN);
        ctor.visitMaxs(1, 1);
        ctor.visitEnd();
        cw.visitEnd();
        return cw.toByteArray();
    }

    // ------------------------------------------------------------------
    // 校验：结构、常量池、字节码合法性
    // ------------------------------------------------------------------
    private static void verify(Path out) throws IOException {
        int checkedClasses = 0;
        List<String> problems = new ArrayList<>();
        try (JarFile jar = new JarFile(out.toFile())) {
            Enumeration<JarEntry> en = jar.entries();
            while (en.hasMoreElements()) {
                JarEntry e = en.nextElement();
                String n = e.getName();
                if (n.startsWith(NATIVE_DIR) || n.equals(".auth")) {
                    problems.add("native/auth entry still present: " + n);
                }
                if (!n.endsWith(".class")) continue;
                byte[] data = readAll(jar.getInputStream(e));
                if (n.equals(MATRIX + ".class")) {
                    if (!containsUtf8(data, FIXED_KEY)) problems.add("fixed key missing in Matrix.class");
                    if (containsUtf8(data, "verifyplus")) problems.add("verifyplus string still in Matrix.class");
                }
                if (n.equals(WZ + ".class") || n.equals(LQ + ".class")) {
                    if (containsUtf8(data, "registerNativesForClass")) problems.add("native hook still present: " + n);
                    if (containsUtf8(data, "81fcb497")) problems.add("native reference still present: " + n);
                }
                try {
                    ClassReader cr = new ClassReader(data);
                    StringWriter sw = new StringWriter();
                    CheckClassAdapter.verify(cr, false, new PrintWriter(sw));
                    if (sw.toString().contains("Error")) problems.add("bytecode verify failed: " + n);
                    checkedClasses++;
                } catch (Throwable t) {
                    problems.add("unreadable class " + n + ": " + t);
                }
            }
        }
        System.out.println("[verify] classes checked: " + checkedClasses);
        if (!problems.isEmpty()) {
            problems.forEach(p -> System.err.println("[verify] FAIL " + p));
            throw new IllegalStateException("verification failed");
        }
    }

    private static boolean containsUtf8(byte[] data, String needle) {
        byte[] n = needle.getBytes(StandardCharsets.UTF_8);
        outer:
        for (int i = 0; i + n.length <= data.length; i++) {
            for (int j = 0; j < n.length; j++) {
                if (data[i + j] != n[j]) continue outer;
            }
            return true;
        }
        return false;
    }

    private static byte[] stripSignatureAttributes(byte[] manifest) {
        String text = new String(manifest, StandardCharsets.UTF_8);
        StringBuilder sb = new StringBuilder();
        for (String line : text.split("\r\n|\n|\r", -1)) {
            String lower = line.toLowerCase();
            if (lower.startsWith("name:") || lower.startsWith("sha-256-digest") ||
                    lower.startsWith("sha1-digest") || lower.startsWith("sha-1-digest") ||
                    lower.startsWith("signature-version")) {
                continue;
            }
            sb.append(line).append("\r\n");
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    private static void writeEntry(JarOutputStream jos, String name, byte[] data) throws IOException {
        JarEntry je = new JarEntry(name);
        je.setTime(0L);
        jos.putNextEntry(je);
        jos.write(data);
        jos.closeEntry();
    }

    private static byte[] readAll(InputStream in) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream(1 << 16);
        in.transferTo(bos);
        in.close();
        return bos.toByteArray();
    }

    private static final class Stats {
        int nativeRemoved;
        int signatureRemoved;
        boolean authRemoved;
        boolean wzStubbed;
        boolean lqStubbed;
        boolean manifest;
        int methodsRewritten;
        final List<String> rewritten = new ArrayList<>();
    }
}
