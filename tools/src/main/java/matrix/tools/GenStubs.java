package matrix.tools;

import org.objectweb.asm.*;

import java.io.*;
import java.util.*;
import java.util.jar.*;

/**
 * Generates compile-time stub classes for the server-version specific
 * (NMS) and optional-plugin APIs the decompiled sources reference, by mining
 * the member references out of the plugin's own bytecode. The resulting jar is
 * a *provided*-scope dependency only and is never shipped inside the plugin.
 *
 * usage: GenStubs <pluginJar> <outStubJar>
 */
public class GenStubs {
    static final String[] PREFIXES = {
            "net/minecraft/", "org/bukkit/craftbukkit", "org/geysermc/",
            "com/badbones69/", "fr/nocsy/", "nativebridge/hidden/"
    };

    static class Stub {
        String name;
        boolean isInterface;
        String superName = "java/lang/Object";
        Set<String> interfaces = new LinkedHashSet<>();
        Map<String, String> fields = new LinkedHashMap<>();     // name+desc -> "S"/"I"
        Map<String, Integer> methods = new LinkedHashMap<>();   // name+desc -> access
    }

    public static void main(String[] args) throws Exception {
        Map<String, Stub> stubs = new LinkedHashMap<>();
        List<String> classNames = new ArrayList<>();
        Map<String, byte[]> bytes = new LinkedHashMap<>();
        try (JarFile jf = new JarFile(args[0])) {
            for (Enumeration<JarEntry> e = jf.entries(); e.hasMoreElements();) {
                JarEntry je = e.nextElement();
                if (!je.getName().endsWith(".class")) continue;
                String cn = je.getName().substring(0, je.getName().length() - 6);
                classNames.add(cn);
                bytes.put(cn, jf.getInputStream(je).readAllBytes());
            }
        }

        for (String cn : classNames) {
            ClassReader cr = new ClassReader(bytes.get(cn));
            cr.accept(new ClassVisitor(Opcodes.ASM9) {
                @Override public void visit(int v, int acc, String name, String sig, String sup, String[] itfs) {
                    if (sup != null && isExternal(sup)) {
                        Stub s = stub(stubs, sup);
                        s.superName = "java/lang/Object";
                    }
                    if (itfs != null) for (String i : itfs) {
                        if (isExternal(i)) stub(stubs, i).isInterface = true;
                    }
                }
                @Override public MethodVisitor visitMethod(int a, String n, String d, String sig, String[] ex) {
                    touchTypes(stubs, d);
                    return new MethodVisitor(Opcodes.ASM9) {
                        @Override public void visitMethodInsn(int op, String owner, String name, String desc, boolean itf) {
                            if (!isExternal(owner)) return;
                            Stub s = stub(stubs, owner);
                            if (itf) s.isInterface = true;
                            int acc = op == Opcodes.INVOKESTATIC ? (Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC) : Opcodes.ACC_PUBLIC;
                            if (op == Opcodes.INVOKESPECIAL && name.equals("<init>")) acc = Opcodes.ACC_PUBLIC;
                            s.methods.putIfAbsent(name + desc, acc);
                            touchTypes(stubs, desc);
                        }
                        @Override public void visitFieldInsn(int op, String owner, String name, String desc) {
                            if (!isExternal(owner)) return;
                            Stub s = stub(stubs, owner);
                            boolean st = op == Opcodes.GETSTATIC || op == Opcodes.PUTSTATIC;
                            s.fields.putIfAbsent(name + "#" + desc, st ? "S" : "I");
                            touchTypes(stubs, desc);
                        }
                        @Override public void visitTypeInsn(int op, String type) {
                            if (isExternal(type)) stub(stubs, type);
                        }
                        @Override public void visitLdcInsn(Object v) {
                            if (v instanceof Type) touchTypes(stubs, ((Type) v).getDescriptor());
                        }
                        @Override public void visitMultiANewArrayInsn(String desc, int dims) {
                            touchTypes(stubs, desc);
                        }
                    };
                }
                @Override public FieldVisitor visitField(int a, String n, String d, String sig, Object val) {
                    touchTypes(stubs, d);
                    return null;
                }
            }, 0);
        }

        // second pass: any descriptor types of stubs also need stubs
        boolean changed = true;
        while (changed) {
            changed = false;
            List<Stub> snapshot = new ArrayList<>(stubs.values());
            for (Stub s : snapshot) {
                for (String k : new ArrayList<>(s.methods.keySet())) touchTypes(stubs, k.substring(k.indexOf('(')));
                for (String k : new ArrayList<>(s.fields.keySet())) touchTypes(stubs, k.substring(k.indexOf('#') + 1));
                if (stubs.size() != snapshot.size()) changed = true;
            }
        }

        Map<String, byte[]> out = new LinkedHashMap<>();
        for (Stub s : stubs.values()) out.put(s.name + ".class", build(s));
        try (JarOutputStream jos = new JarOutputStream(new FileOutputStream(args[1]))) {
            for (Map.Entry<String, byte[]> e : out.entrySet()) {
                jos.putNextEntry(new JarEntry(e.getKey()));
                jos.write(e.getValue());
                jos.closeEntry();
            }
        }
        System.out.println("stub classes: " + out.size());
    }

    static boolean isExternal(String internal) {
        for (String p : PREFIXES) if (internal.startsWith(p)) return true;
        return false;
    }

    static Stub stub(Map<String, Stub> m, String name) {
        return m.computeIfAbsent(name, k -> { Stub s = new Stub(); s.name = k; return s; });
    }

    static void touchTypes(Map<String, Stub> stubs, String desc) {
        int i = 0;
        while (i < desc.length()) {
            char c = desc.charAt(i);
            if (c == 'L') {
                int j = desc.indexOf(';', i);
                if (j < 0) return;
                String t = desc.substring(i + 1, j);
                if (isExternal(t)) stub(stubs, t);
                i = j + 1;
            } else if (c == '[') {
                i++;
            } else {
                i++;
            }
        }
    }

    static byte[] build(Stub s) {
        int acc = Opcodes.ACC_PUBLIC | (s.isInterface ? Opcodes.ACC_INTERFACE | Opcodes.ACC_ABSTRACT : 0);
        ClassWriter cw = new ClassWriter(0);
        cw.visit(Opcodes.V1_8, acc, s.name, null, s.superName,
                s.interfaces.isEmpty() ? null : s.interfaces.toArray(new String[0]));
        for (Map.Entry<String, String> f : s.fields.entrySet()) {
            String name = f.getKey().substring(0, f.getKey().indexOf('#'));
            String desc = f.getKey().substring(f.getKey().indexOf('#') + 1);
            int fa = Opcodes.ACC_PUBLIC | (f.getValue().equals("S") ? Opcodes.ACC_STATIC : 0);
            if (s.isInterface) fa |= Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL;
            cw.visitField(fa, name, desc, null, null).visitEnd();
        }
        for (Map.Entry<String, Integer> m : s.methods.entrySet()) {
            String name = m.getKey().substring(0, m.getKey().indexOf('('));
            String desc = m.getKey().substring(m.getKey().indexOf('('));
            int ma = m.getValue();
            if (s.isInterface && !name.equals("<init>")) {
                // interface stub: body-less abstract declaration keeps callers happy
                cw.visitMethod(ma | Opcodes.ACC_ABSTRACT, name, desc, null, null).visitEnd();
                continue;
            }
            MethodVisitor mv = cw.visitMethod(ma, name, desc, null,
                    name.equals("<init>") ? null : new String[]{"java/lang/RuntimeException"});
            mv.visitCode();
            if (!name.equals("<init>")) {
                Type rt = Type.getReturnType(desc);
                mv.visitTypeInsn(Opcodes.NEW, "java/lang/RuntimeException");
                mv.visitInsn(Opcodes.DUP);
                mv.visitLdcInsn("stub");
                mv.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/lang/RuntimeException", "<init>", "(Ljava/lang/String;)V", false);
                mv.visitInsn(Opcodes.ATHROW);
                mv.visitMaxs(3, Math.max(1, argSlots(desc)));
            } else {
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitMethodInsn(Opcodes.INVOKESPECIAL, s.superName, "<init>", "()V", false);
                mv.visitInsn(Opcodes.RETURN);
                mv.visitMaxs(1, Math.max(1, argSlots(desc)));
            }
            mv.visitEnd();
        }
        cw.visitEnd();
        return cw.toByteArray();
    }

    static int argSlots(String desc) {
        int n = 1;
        Type[] a = Type.getArgumentTypes(desc);
        for (Type t : a) n += t.getSize();
        return n;
    }
}
