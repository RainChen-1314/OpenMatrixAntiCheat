package matrix.tools;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

/**
 * Rewrites a Zelix "string table" interface (interface whose clinit fills
 * static fields) into Java-8-legal source:
 *   - the clinit + its private static helpers move into a nested holder class _T
 *   - the interface keeps plain field initializers that read from _T
 *
 * usage: FixStrTable2 <inFile> <outFile> <h|e>
 */
public class FixStrTable2 {
    public static void main(String[] args) throws Exception {
        Path in = Paths.get(args[0]);
        String src = Files.readString(in, StandardCharsets.UTF_8);
        String mode = args[2];

        int clinitStart = src.indexOf("\n   static {");
        if (clinitStart < 0) throw new IllegalStateException("no clinit");
        int ifaceEnd = src.lastIndexOf("\n}");
        String beforeClinit = src.substring(0, clinitStart + 1);
        String afterClinit = src.substring(clinitStart + 1, ifaceEnd);

        // split the trailing section: clinit block, then helper methods
        int closeBlock = afterClinit.indexOf("\n   }\n");
        String clinitBlock = afterClinit.substring(0, closeBlock + "\n   }\n".length());
        String helpers = afterClinit.substring(closeBlock + "\n   }\n".length()).trim();
        String clinitBody = clinitBlock.substring("   static {".length(), clinitBlock.lastIndexOf("   }"));

        StringBuilder out = new StringBuilder();
        if (mode.equals("h")) {
            // drop uninitialised field declarations from the interface body
            String members = beforeClinit.replaceAll("(?m)^\\s+String fd_\\w+;\\r?\\n", "");
            Map<String, Integer> map = new LinkedHashMap<>();
            Matcher m = Pattern.compile("fd_(\\w+) = var0\\[(\\d+)\\]").matcher(clinitBody);
            while (m.find()) map.put("fd_" + m.group(1), Integer.parseInt(m.group(2)));
            clinitBody = clinitBody.replaceAll("(?m)^\\s+fd_\\w+ = var0\\[\\d+\\];\\r?\\n", "");
            clinitBody = clinitBody.replace("return;", "V = var0;\n                      return;");

            out.append(members);
            for (Map.Entry<String, Integer> e : map.entrySet())
                out.append("   String ").append(e.getKey()).append(" = _T.V[").append(e.getValue()).append("];\n");
            out.append("\n   final class _T {\n");
            out.append("      static String[] V;\n");
            out.append("      static {").append(clinitBody).append("      }\n");
            out.append(helpers).append("\n   }\n}\n");
        } else {
            String members = beforeClinit
                    .replaceAll("(?m)^\\s+String\\[\\] c;\\r?\\n", "")
                    .replaceAll("(?m)^\\s+String\\[\\] d;\\r?\\n", "")
                    .replaceAll("(?m)^\\s+long i;\\r?\\n", "");
            out.append(members);
            out.append("   String[] c = _T.c;\n");
            out.append("   String[] d = _T.d;\n");
            out.append("   long i = _T.i;\n\n");
            // the members that used to follow the clinit (methods) go back into the interface
            String memberMethods = afterClinit.contains("private static String a(byte[] var0)")
                    ? afterClinit.substring(afterClinit.indexOf("private static String a(byte[] var0)")).trim()
                    : "";
            // keep everything in the holder instead: simpler and always compiles
            out.append("\n   final class _T {\n");
            out.append("      static String[] c;\n      static String[] d;\n      static long i;\n");
            out.append("      static {").append(clinitBody.replace(" b ^ ", " e.b ^ ")).append("      }\n");
            out.append(helpers).append("\n   }\n}\n");
        }
        Files.writeString(Paths.get(args[1]), out.toString(), StandardCharsets.UTF_8);
        System.out.println("rewrote -> " + args[1] + " (" + out.length() + " chars)");
    }
}
