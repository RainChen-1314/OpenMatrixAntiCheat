package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class ws implements Function1 {
   public static final ws threshold;
   private static boolean fd_6_1763;
   private static final long a = aq.a(8516927571626752844L, 1870943665558574381L, MethodHandles.lookup().lookupClass()).a(189009358486357L);
   private static final String b;

   static {
      long var0 = a ^ 117854950415340L;
      m_6_3739(true);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("×ûÕ\b§\u0006D\\".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      threshold = new ws();
   }

   public final CharSequence m_6_R1(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/util/Map$Entry
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic me/rerere/matrix/_/ws.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 65106516825745
      // 1f: lxor
      // 20: lstore 5
      // 22: pop2
      // 23: aload 4
      // 25: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 2a: checkcast java/lang/String
      // 2d: astore 8
      // 2f: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 32: aload 4
      // 34: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 39: astore 9
      // 3b: istore 7
      // 3d: aload 8
      // 3f: aload 9
      // 41: astore 10
      // 43: aload 10
      // 45: instanceof java/lang/String
      // 48: iload 7
      // 4a: ifne 83
      // 4d: ifeq 72
      // 50: goto 57
      // 53: invokestatic me/rerere/matrix/_/ws.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 56: athrow
      // 57: aload 9
      // 59: checkcast java/lang/String
      // 5c: invokestatic me/rerere/matrix/_/lq.z (Ljava/lang/String;)Ljava/lang/String;
      // 5f: bipush 1
      // 60: anewarray 4
      // 63: dup_x1
      // 64: swap
      // 65: bipush 0
      // 66: swap
      // 67: aastore
      // 68: invokestatic me/rerere/matrix/_/ws.m_6_R0 ([Ljava/lang/Object;)Ljava/lang/String;
      // 6b: goto 9a
      // 6e: invokestatic me/rerere/matrix/_/ws.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 71: athrow
      // 72: aload 10
      // 74: iload 7
      // 76: ifne 94
      // 79: instanceof java/lang/Number
      // 7c: goto 83
      // 7f: invokestatic me/rerere/matrix/_/ws.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 82: athrow
      // 83: ifeq 92
      // 86: aload 9
      // 88: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 8b: goto 9a
      // 8e: invokestatic me/rerere/matrix/_/ws.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 91: athrow
      // 92: aload 9
      // 94: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 97: invokestatic me/rerere/matrix/_/lq.z (Ljava/lang/String;)Ljava/lang/String;
      // 9a: lload 5
      // 9c: dup2_x1
      // 9d: pop2
      // 9e: bipush 3
      // 9f: anewarray 4
      // a2: dup_x1
      // a3: swap
      // a4: bipush 2
      // a5: swap
      // a6: aastore
      // a7: dup_x2
      // a8: dup_x2
      // a9: pop
      // aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ad: bipush 1
      // ae: swap
      // af: aastore
      // b0: dup_x1
      // b1: swap
      // b2: bipush 0
      // b3: swap
      // b4: aastore
      // b5: invokestatic me/rerere/matrix/_/ws.m_2_3738 ([Ljava/lang/Object;)Ljava/lang/String;
      // b8: checkcast java/lang/CharSequence
      // bb: areturn
      // try (35 -> 40): 41 me/rerere/matrix/_/ls
      // try (39 -> 55): 55 me/rerere/matrix/_/ls
      // try (57 -> 61): 62 me/rerere/matrix/_/ls
      // try (64 -> 68): 68 me/rerere/matrix/_/ls
   }

   public static void m_6_3739(boolean var0) {
      fd_6_1763 = var0;
   }

   public static boolean m_2_3740() {
      return fd_6_1763;
   }

   public static boolean m_6_3741() {
      boolean var0 = m_2_3740();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
