package matrix.tools;

import java.io.*;
import java.util.*;
import java.util.jar.*;

public class SplitJar {
    public static void main(String[] a) throws Exception {
        try (JarFile jf = new JarFile(a[0]);
             JarOutputStream out = new JarOutputStream(new FileOutputStream(a[1]))) {
            for (Enumeration<JarEntry> e = jf.entries(); e.hasMoreElements();) {
                JarEntry je = e.nextElement();
                String n = je.getName();
                if (n.startsWith("me/rerere/matrix/thirdparty/")) continue;
                byte[] b = jf.getInputStream(je).readAllBytes();
                out.putNextEntry(new JarEntry(n));
                out.write(b);
                out.closeEntry();
            }
        }
        System.out.println("written " + a[1]);
    }
}
