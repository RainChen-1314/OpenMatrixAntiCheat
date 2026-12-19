package matrix.tools;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Safe source fixer: rewrites illegal class references (e.g. 4k.d, 4e.b) outside
 * string/char literals and comments, and strips Vineflower generic artifacts <"x">.
 * usage: FixSource <srcDir> <mapFile>
 */
public class FixSource {
    public static void main(String[] args) throws Exception {
        Path src = Paths.get(args[0]);
        List<String> mapLines = Files.readAllLines(Paths.get(args[1]), StandardCharsets.UTF_8);
        Map<String, String> simpleMap = new HashMap<>();
        for (String l : mapLines) {
            if (!l.startsWith("CLASS ")) continue;
            String[] p = l.split(" -> ", 2);
            if (p.length != 2) continue;
            String oldCn = p[0].substring(6), newCn = p[1];
            if (oldCn.equals(newCn)) continue;
            String os = oldCn.substring(oldCn.lastIndexOf('/') + 1);
            String ns = newCn.substring(newCn.lastIndexOf('/') + 1);
            if (!os.equals(ns)) {
                simpleMap.put(os, ns);
                simpleMap.put(os.toLowerCase(Locale.ROOT), ns);
            }
        }
        int changed = 0;
        try (var s = Files.walk(src)) {
            for (Path f : (Iterable<Path>) s.filter(p -> p.toString().endsWith(".java"))::iterator) {
                String t = Files.readString(f, StandardCharsets.UTF_8);
                String r = fix(t, simpleMap);
                if (!r.equals(t)) { Files.writeString(f, r, StandardCharsets.UTF_8); changed++; }
            }
        }
        System.out.println("changed files: " + changed + " map entries: " + simpleMap.size());
    }

    static String fix(String t, Map<String, String> map) {
        StringBuilder out = new StringBuilder(t.length());
        int n = t.length();
        int i = 0;
        while (i < n) {
            char c = t.charAt(i);
            if (c == '/' && i + 1 < n && t.charAt(i + 1) == '/') {
                int j = t.indexOf('\n', i);
                if (j < 0) j = n;
                out.append(t, i, j); i = j; continue;
            }
            if (c == '/' && i + 1 < n && t.charAt(i + 1) == '*') {
                int j = t.indexOf("*/", i + 2);
                j = j < 0 ? n : j + 2;
                out.append(t, i, j); i = j; continue;
            }
            if (c == '"' || c == '\'') {
                int j = i + 1;
                while (j < n) {
                    char d = t.charAt(j);
                    if (d == '\\') { j += 2; continue; }
                    if (d == c) { j++; break; }
                    j++;
                }
                out.append(t, i, Math.min(j, n)); i = Math.min(j, n); continue;
            }
            // strip generic artifact <"x">
            if (c == '<' && i + 2 < n && t.charAt(i + 1) == '"') {
                int q = t.indexOf('"', i + 2);
                if (q > 0 && q + 1 < n && t.charAt(q + 1) == '>') {
                    i = q + 2;
                    continue;
                }
            }
            if (Character.isDigit(c) && (i == 0 || !Character.isJavaIdentifierPart(t.charAt(i - 1)))) {
                int j = i;
                while (j < n && Character.isJavaIdentifierPart(t.charAt(j))) j++;
                String tok = t.substring(i, j);
                if (j < n && t.charAt(j) == '.' && j + 1 < n && Character.isJavaIdentifierStart(t.charAt(j + 1))) {
                    String rep = map.get(tok);
                    if (rep != null) {
                        out.append(rep).append('.');
                    } else {
                        out.append(tok).append('.');
                    }
                    i = j + 1;
                    continue;
                }
                out.append(tok);
                i = j;
                continue;
            }
            out.append(c);
            i++;
        }
        return out.toString();
    }
}
