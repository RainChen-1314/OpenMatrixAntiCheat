package matrix.tools;

import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;

/**
 * Bytecode normalizer v2 for the obfuscated Matrix plugin jar.
 *
 *  - reads the ORIGINAL jar directly (no filesystem round trip, so the 120
 *    case-paired classes such as 6W/6w both survive)
 *  - renames illegal identifiers (digit-leading class/field/method names,
 *    the "81fcb497-..." native-bridge package) to legal, globally unique Java names
 *  - strips Signature attributes (Zelix injects fake generics like <"l">)
 *  - strips JvmDowngrader stub annotations (xyz.wagyourtail.jvmdg.*)
 *
 * usage: Normalize2 <inJar> <outJar> <outClassDir> <mapFile>
 */
public class Normalize2 {
    static final String ROOT_OLD = "81fcb497-f5bf-4937-8953-b6006ca02ddc";
    static final String ROOT_NEW = "nativebridge";
    static final Set<String> RESERVED = new HashSet<>(Arrays.asList(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
            "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native",
            "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void",
            "volatile", "while", "true", "false", "null", "_"));

    public static void main(String[] args) throws Exception {
        Path in = Paths.get(args[0]);
        Path outJar = Paths.get(args[1]);
        Path outDir = Paths.get(args[2]);
        Path mapFile = Paths.get(args[3]);

        Map<String, byte[]> entries = new LinkedHashMap<>();
        try (JarFile jf = new JarFile(in.toFile())) {
            Enumeration<JarEntry> en = jf.entries();
            while (en.hasMoreElements()) {
                JarEntry e = en.nextElement();
                if (e.isDirectory()) continue;
                entries.put(e.getName(), readAll(jf.getInputStream(e)));
            }
        }

        List<String> classEntries = new ArrayList<>();
        for (String n : entries.keySet()) if (n.endsWith(".class")) classEntries.add(n.substring(0, n.length() - 6));
        Collections.sort(classEntries);

        List<String> targets = new ArrayList<>();
        for (String cn : classEntries) if (isPlugin(cn)) targets.add(cn);

        // ---- class renames: deterministic, unique even on case-insensitive FS
        Map<String, String> classMap = new LinkedHashMap<>();
        int idx = 0;
        for (String cn : new ArrayList<>(targets)) {
            String simple = cn.substring(cn.lastIndexOf('/') + 1);
            boolean need = illegal(simple) || RESERVED.contains(simple);
            if (!need) continue;
            String pkg = pkgPath(cn);
            classMap.put(cn, pkg + (pkg.isEmpty() ? "" : "/") + "C_" + sanitize(simple) + "_" + (idx++));
        }
        // ---- member renames
        Map<String, String> fieldMap = new LinkedHashMap<>();
        Map<String, String> methodMap = new LinkedHashMap<>();
        for (String cn : targets) {
            final Map<String, List<String>> byNameParams = new LinkedHashMap<>();
            ClassReader cr = new ClassReader(stripSignatures(entries.get(cn + ".class")));
            cr.accept(new ClassVisitor(Opcodes.ASM9) {
                @Override public FieldVisitor visitField(int acc, String name, String desc, String sig, Object val) {
                    if (illegal(name) || RESERVED.contains(name))
                        fieldMap.putIfAbsent(cn + "#" + name + "#" + desc, "fd_" + sanitize(name) + "_" + fieldMap.size());
                    return null;
                }
                @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                    if (name.startsWith("<")) return null;
                    // methods that differ only in return type are legal bytecode but
                    // illegal Java, so they must be renamed as well
                    byNameParams.computeIfAbsent(name + paramsOf(desc), k -> new ArrayList<>()).add(desc);
                    return null;
                }
            }, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);

            for (Map.Entry<String, List<String>> e : byNameParams.entrySet()) {
                List<String> descs = e.getValue();
                Set<String> rets = new HashSet<>();
                for (String d : descs) rets.add(returnOf(d));
                boolean rtOverload = rets.size() > 1;
                String name = e.getKey().substring(0, e.getKey().indexOf('('));
                boolean badName = illegal(name) || RESERVED.contains(name);
                if (!rtOverload && !badName) continue;
                int k = 0;
                for (String d : new LinkedHashSet<>(descs)) {
                    String base = "m_" + sanitize(name);
                    String neu = rtOverload ? base + "_R" + (k++) : base + "_" + methodMap.size();
                    methodMap.putIfAbsent(cn + "#" + name + "#" + d, neu);
                }
            }
        }

        Remapper remapper = new Remapper() {
            @Override public String map(String internalName) {
                if (internalName.startsWith(ROOT_OLD)) {
                    String tail = internalName.substring(ROOT_OLD.length());
                    String mappedInner = classMap.get(internalName);
                    if (mappedInner != null) return mappedInner;
                    return ROOT_NEW + tail;
                }
                String m = classMap.get(internalName);
                return m != null ? m : internalName;
            }
            private String canon(String owner) {
                if (classMap.containsKey(owner)) return owner;
                for (Map.Entry<String, String> e : classMap.entrySet())
                    if (e.getValue().equals(owner)) return e.getKey();
                return owner;
            }
            @Override public String mapFieldName(String owner, String name, String descriptor) {
                String v = fieldMap.get(canon(owner) + "#" + name + "#" + descriptor);
                if (v != null) return v;
                v = fieldMap.get(owner + "#" + name + "#" + descriptor);
                return v != null ? v : name;
            }
            @Override public String mapMethodName(String owner, String name, String descriptor) {
                if (name.startsWith("<")) return name;
                String v = methodMap.get(canon(owner) + "#" + name + "#" + descriptor);
                if (v != null) return v;
                v = methodMap.get(owner + "#" + name + "#" + descriptor);
                return v != null ? v : name;
            }
        };

        Map<String, byte[]> outEntries = new LinkedHashMap<>();
        for (Map.Entry<String, byte[]> e : entries.entrySet()) {
            String name = e.getKey();
            if (!name.endsWith(".class")) { outEntries.put(renameResource(name), e.getValue()); continue; }
            String cn = name.substring(0, name.length() - 6);
            byte[] bytes = e.getValue();
            if (!isPlugin(cn)) { outEntries.put(name, bytes); continue; }
            byte[] cleaned = stripJvmdgAnnotations(stripSignatures(bytes));
            ClassReader cr = new ClassReader(cleaned);
            ClassWriter cw = new ClassWriter(0);
            cr.accept(new ClassRemapper(cw, remapper), 0);
            String newName = classMap.getOrDefault(cn, cn);
            if (newName.startsWith(ROOT_OLD)) newName = ROOT_NEW + newName.substring(ROOT_OLD.length());
            outEntries.put(newName + ".class", cw.toByteArray());
        }

        StringBuilder sb = new StringBuilder();
        classMap.forEach((k, v) -> sb.append("CLASS ").append(k).append(" -> ").append(v).append('\n'));
        fieldMap.forEach((k, v) -> sb.append("FIELD ").append(k).append(" -> ").append(v).append('\n'));
        methodMap.forEach((k, v) -> sb.append("METHOD ").append(k).append(" -> ").append(v).append('\n'));
        Files.writeString(mapFile, sb);

        Files.createDirectories(outJar.toAbsolutePath().getParent());
        try (JarOutputStream jos = new JarOutputStream(Files.newOutputStream(outJar))) {
            for (Map.Entry<String, byte[]> e : outEntries.entrySet()) {
                jos.putNextEntry(new JarEntry(e.getKey()));
                jos.write(e.getValue());
                jos.closeEntry();
            }
        }
        for (Map.Entry<String, byte[]> e : outEntries.entrySet()) {
            if (!e.getKey().endsWith(".class")) continue;
            String cn = e.getKey().substring(0, e.getKey().length() - 6);
            if (!isPlugin(cn)) continue;
            Path p = outDir.resolve(cn + ".class");
            Files.createDirectories(p.getParent());
            Files.write(p, e.getValue());
        }
        System.out.println("entries=" + entries.size() + " pluginClasses=" + targets.size()
                + " classRenames=" + classMap.size() + " fieldRenames=" + fieldMap.size()
                + " methodRenames=" + methodMap.size());
    }

    static String pkgPath(String cn) {
        String pkg = cn.contains("/") ? cn.substring(0, cn.lastIndexOf('/')) : "";
        if (pkg.startsWith(ROOT_OLD)) pkg = ROOT_NEW + pkg.substring(ROOT_OLD.length());
        StringBuilder np = new StringBuilder();
        for (String seg : pkg.split("/")) {
            if (seg.isEmpty()) continue;
            if (np.length() > 0) np.append('/');
            np.append(illegal(seg) || RESERVED.contains(seg) ? "C_" + sanitize(seg) : seg);
        }
        return np.toString();
    }

    /** parameter part of a JVM descriptor, e.g. (JLjava/lang/String;) -> (JLjava/lang/String;) */
    static String paramsOf(String desc) {
        int i = desc.indexOf(')');
        return i < 0 ? desc : desc.substring(0, i + 1);
    }

    /** return part of a JVM descriptor */
    static String returnOf(String desc) {
        int i = desc.indexOf(')');
        return i < 0 ? desc : desc.substring(i + 1);
    }

    static boolean isPlugin(String cn) {
        if (cn.startsWith("me/rerere/matrix/thirdparty/")) return false;
        return cn.startsWith("me/rerere/matrix/") || cn.startsWith(ROOT_OLD + "/");
    }

    static String renameResource(String name) {
        if (name.startsWith(ROOT_OLD + "/")) return ROOT_NEW + name.substring(ROOT_OLD.length());
        return name;
    }

    static boolean illegal(String s) {
        if (s == null || s.isEmpty()) return true;
        if (!Character.isJavaIdentifierStart(s.charAt(0))) return true;
        for (int i = 0; i < s.length(); i++) if (!Character.isJavaIdentifierPart(s.charAt(i))) return true;
        return false;
    }

    static String sanitize(String s) {
        StringBuilder b = new StringBuilder();
        for (char c : s.toCharArray()) b.append(Character.isJavaIdentifierPart(c) ? c : '_');
        return b.toString();
    }

    static byte[] stripSignatures(byte[] bytes) {
        ClassReader cr = new ClassReader(bytes);
        ClassWriter cw = new ClassWriter(0);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            @Override public void visit(int v, int acc, String name, String sig, String sup, String[] itfs) {
                super.visit(v, acc, name, null, sup, itfs);
            }
            @Override public FieldVisitor visitField(int acc, String name, String desc, String sig, Object val) {
                return super.visitField(acc, name, desc, null, val);
            }
            @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, name, desc, null, ex);
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    @Override public void visitLocalVariable(String n, String d, String s, Label st, Label en, int i) {
                        super.visitLocalVariable(n, d, null, st, en, i);
                    }
                };
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    static byte[] stripJvmdgAnnotations(byte[] bytes) {
        ClassReader cr = new ClassReader(bytes);
        ClassWriter cw = new ClassWriter(0);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            @Override public AnnotationVisitor visitAnnotation(String d, boolean vis) {
                if (d != null && d.startsWith("Lxyz/wagyourtail/")) return null;
                return super.visitAnnotation(d, vis);
            }
            @Override public FieldVisitor visitField(int acc, String name, String desc, String sig, Object val) {
                FieldVisitor fv = super.visitField(acc, name, desc, sig, val);
                return new FieldVisitor(Opcodes.ASM9, fv) {
                    @Override public AnnotationVisitor visitAnnotation(String d, boolean vis) {
                        if (d != null && d.startsWith("Lxyz/wagyourtail/")) return null;
                        return super.visitAnnotation(d, vis);
                    }
                };
            }
            @Override public MethodVisitor visitMethod(int acc, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(acc, name, desc, sig, ex);
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    @Override public AnnotationVisitor visitAnnotation(String d, boolean vis) {
                        if (d != null && d.startsWith("Lxyz/wagyourtail/")) return null;
                        return super.visitAnnotation(d, vis);
                    }
                };
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    static byte[] readAll(InputStream in) throws IOException {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = in.read(buf)) > 0) b.write(buf, 0, n);
        return b.toByteArray();
    }
}
