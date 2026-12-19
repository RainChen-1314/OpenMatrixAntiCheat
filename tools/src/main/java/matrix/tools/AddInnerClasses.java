package matrix.tools;

import org.objectweb.asm.*;

import java.io.*;
import java.util.*;
import java.util.jar.*;

/**
 * ProGuard/shading stripped InnerClasses attributes, so javac refuses to
 * resolve nested types such as okhttp3.Request.Builder from the shaded jar.
 * This tool re-synthesises the missing attributes from the class-name pattern
 * Outer$Inner that is still visible in the jar entry names.
 *
 * usage: AddInnerClasses <inJar> <outJar>
 */
public class AddInnerClasses {
    public static void main(String[] args) throws Exception {
        try (JarFile jf = new JarFile(args[0])) {
            Map<String, byte[]> entries = new LinkedHashMap<>();
            List<String> classNames = new ArrayList<>();
            for (Enumeration<JarEntry> e = jf.entries(); e.hasMoreElements();) {
                JarEntry je = e.nextElement();
                if (je.isDirectory()) continue;
                entries.put(je.getName(), jf.getInputStream(je).readAllBytes());
                if (je.getName().endsWith(".class")) {
                    classNames.add(je.getName().substring(0, je.getName().length() - 6));
                }
            }
            // outer -> list of {fullInner, simpleName}
            Map<String, List<String[]>> inners = new LinkedHashMap<>();
            for (String cn : classNames) {
                int i = cn.lastIndexOf('$');
                if (i < 0) continue;
                String outer = cn.substring(0, i);
                String simple = cn.substring(i + 1);
                if (simple.isEmpty()) continue;
                inners.computeIfAbsent(outer, k -> new ArrayList<>()).add(new String[]{cn, simple});
            }
            int touched = 0, added = 0;
            Map<String, byte[]> out = new LinkedHashMap<>();
            for (Map.Entry<String, byte[]> e : entries.entrySet()) {
                String n = e.getKey();
                if (!n.endsWith(".class")) { out.put(n, e.getValue()); continue; }
                String cn = n.substring(0, n.length() - 6);
                List<String[]> list = inners.get(cn);
                if (list == null) { out.put(n, e.getValue()); continue; }
                ClassReader cr = new ClassReader(e.getValue());
                ClassWriter cw = new ClassWriter(0);
                final List<String[]> add = list;
                cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
                    @Override public void visitEnd() {
                        for (String[] p : add) {
                            super.visitInnerClass(p[0], cn, p[1], Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC);
                        }
                        super.visitEnd();
                    }
                }, 0);
                out.put(n, cw.toByteArray());
                touched++;
                added += list.size();
            }
            try (JarOutputStream jos = new JarOutputStream(new FileOutputStream(args[1]))) {
                for (Map.Entry<String, byte[]> e : out.entrySet()) {
                    jos.putNextEntry(new JarEntry(e.getKey()));
                    jos.write(e.getValue());
                    jos.closeEntry();
                }
            }
            System.out.println("outer classes touched=" + touched + " inner entries added=" + added);
        }
    }
}
