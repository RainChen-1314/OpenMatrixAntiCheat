package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.nb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public class C_0y_62 {
   private final long fd_2_169;
   private final int fd_6_170;
   private static int fd_0_171;
   private static final long a = aq.a(-2091326518478572675L, 879958061288544853L, MethodHandles.lookup().lookupClass()).a(164181116344701L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public long m_2_577(Object[] var1) {
      return this.fd_2_169;
   }

   @NotNull
   public static C_0y_62 m_6_R0(Object[] var0) {
      int var1 = (Integer)var0[0];
      return new C_0y_62(var1, nb.x());
   }

   public long m_6_R1(Object[] var1) {
      return this.fd_2_169;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0y_62.a J
      // 03: ldc2_w 114627779011084
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: iload 4
      // 10: ifne 25
      // 13: aload 0
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifne 3e
      // 2a: instanceof me/rerere/matrix/C__/C_0y_62
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_0y_62
      // 41: astore 5
      // 43: aload 5
      // 45: aload 0
      // 46: bipush 1
      // 47: anewarray 4
      // 4a: dup_x1
      // 4b: swap
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: invokevirtual me/rerere/matrix/C__/C_0y_62.m_6_R3 ([Ljava/lang/Object;)Z
      // 52: iload 4
      // 54: ifne 6b
      // 57: ifne 67
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: bipush 0
      // 62: ireturn
      // 63: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 66: athrow
      // 67: aload 0
      // 68: invokevirtual me/rerere/matrix/C__/C_0y_62.m_2_583 ()I
      // 6b: iload 4
      // 6d: ifne 97
      // 70: aload 5
      // 72: invokevirtual me/rerere/matrix/C__/C_0y_62.m_2_583 ()I
      // 75: if_icmpeq 85
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7e: athrow
      // 7f: bipush 0
      // 80: ireturn
      // 81: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 84: athrow
      // 85: aload 0
      // 86: bipush 0
      // 87: anewarray 4
      // 8a: invokevirtual me/rerere/matrix/C__/C_0y_62.m_6_R1 ([Ljava/lang/Object;)J
      // 8d: aload 5
      // 8f: bipush 0
      // 90: anewarray 4
      // 93: invokevirtual me/rerere/matrix/C__/C_0y_62.m_6_R1 ([Ljava/lang/Object;)J
      // 96: lcmp
      // 97: iload 4
      // 99: ifne ad
      // 9c: ifeq ac
      // 9f: goto a6
      // a2: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a5: athrow
      // a6: bipush 0
      // a7: ireturn
      // a8: invokestatic me/rerere/matrix/C__/C_0y_62.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ab: athrow
      // ac: bipush 1
      // ad: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (45 -> 51): 51 me/rerere/matrix/_/ls
      // try (55 -> 60): 61 me/rerere/matrix/_/ls
      // try (57 -> 65): 65 me/rerere/matrix/_/ls
      // try (76 -> 79): 80 me/rerere/matrix/_/ls
      // try (78 -> 84): 84 me/rerere/matrix/_/ls
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 140205947287181L;
      int var3 = b(719, 8962578457078963452L ^ var1);
      int var4 = 1;
      var4 = var4 * b(32732, 2115274391798473197L ^ var1) + this.m_2_583();
      long var5 = this.m_6_R1(new Object[0]);
      return var4 * b(32732, 2115274391798473197L ^ var1) + (int)(var5 >>> b(22348, 2502464111037630844L ^ var1) ^ var5);
   }

   public int m_2_583() {
      return this.fd_6_170;
   }

   public void m_6_R2(Object[] var1) {
      long var2 = (Long)var1[0];
      this.fd_2_169 = var2;
   }

   @Override
   public String toString() {
      long var1 = a ^ 67689466542254L;
      long var3 = var1 ^ 137551369641117L;
      int var10001 = this.m_2_583();
      Object[] var10004 = new Object[]{null, null, this.m_6_R1(new Object[0])};
      var10004[1] = var10001;
      var10004[0] = var3;
      return m_6_R4(var10004);
   }

   public boolean m_6_R3(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof C_0y_62;
   }

   public C_0y_62(int var1, long var2) {
      this.fd_6_170 = var1;
      this.fd_2_169 = var2;
   }

   public static void m_6_584(int var0) {
      fd_0_171 = var0;
   }

   public static int m_6_585() {
      return fd_0_171;
   }

   public static int m_0_586() {
      int var0 = m_6_585();

      try {
         return var0 == 0 ? 62 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_6_584(70);
      long var11 = a ^ 38387137882263L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "\u0094\u001aÃhÓ+U¿DOÆ0\u0084Ù_êT\n\u0080ìRTOß\u0084n\u000eÆïUíðµC«ÍJ{\u0003c«09<~V8\u0004M\nÉ{ÿÞùð\u0018\u0003XÛ&\u0099óß\u0092¡K\u0082rµu&_pëa\u0014\u008en>\u009d";
      int var19 = "\u0094\u001aÃhÓ+U¿DOÆ0\u0084Ù_êT\n\u0080ìRTOß\u0084n\u000eÆïUíðµC«ÍJ{\u0003c«09<~V8\u0004M\nÉ{ÿÞùð\u0018\u0003XÛ&\u0099óß\u0092¡K\u0082rµu&_pëa\u0014\u008en>\u009d"
         .length();
      char var16 = '8';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var27 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var27;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new String[2];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[3];
            int var3 = 0;
            String var4 = "\u0000:\u0094%7!r\u0091¹go1\u0011f¼\u0098Áå}c\u0093i\u009e\\";
            int var5 = "\u0000:\u0094%7!r\u0091¹go1\u0011f¼\u0098Áå}c\u0093i\u009e\\".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte[] var10 = var0.doFinal(
                  new byte[]{
                     (byte)(var8 >>> 56),
                     (byte)(var8 >>> 48),
                     (byte)(var8 >>> 40),
                     (byte)(var8 >>> 32),
                     (byte)(var8 >>> 24),
                     (byte)(var8 >>> 16),
                     (byte)(var8 >>> 8),
                     (byte)var8
                  }
               );
               long var10004 = (var10[0] & 255L) << 56
                  | (var10[1] & 255L) << 48
                  | (var10[2] & 255L) << 40
                  | (var10[3] & 255L) << 32
                  | (var10[4] & 255L) << 24
                  | (var10[5] & 255L) << 16
                  | (var10[6] & 255L) << 8
                  | var10[7] & 255L;
               byte var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            e = var6;
            f = new Integer[3];
            return;
         }

         var16 = var17.charAt(var15);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10132;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/0y", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/0y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1717;
      if (f[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = e[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/0y", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/0y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
