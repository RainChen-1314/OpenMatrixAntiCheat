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
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_4_178 {
   private final int fd_6_595;
   @NotNull
   private final String fd_0_596;
   private final int fd_4_597;
   private static int fd_2_598;
   private static final long a = aq.a(8040561191720463076L, 4730983580270461348L, MethodHandles.lookup().lookupClass()).a(45847543051711L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public final int m_1_1596(Object[] var1) {
      return this.fd_6_595;
   }

   @NotNull
   public final String m_6_R0(Object[] var1) {
      return this.fd_0_596;
   }

   public final int m_6_R1(Object[] var1) {
      return this.fd_6_595;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 115687503108964L;
      int var3 = this.fd_0_596.hashCode();
      var3 = var3 * b(18816, 3896898203769422353L ^ var1) + Integer.hashCode(this.fd_6_595);
      return var3 * b(25981, 8812349242282503917L ^ var1) + Integer.hashCode(this.fd_4_597);
   }

   @NotNull
   public final C_4_178 m_6_1600(@NotNull String var1, int var2, int var3) {
      return new C_4_178(var1, var2, var3);
   }

   public final int m_2_R0(Object[] var1) {
      return this.fd_4_597;
   }

   public C_4_178(@NotNull String var1, int var2, int var3) {
      this.fd_0_596 = var1;
      this.fd_6_595 = var2;
      this.fd_4_597 = var3;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 12477161096249L;
      long var3 = var1 ^ 65755981846957L;
      String var10000 = this.fd_0_596;
      int var10001 = this.fd_6_595;
      int var10002 = this.fd_4_597;
      Object[] var10005 = new Object[]{null, null, null, var3};
      var10005[2] = var10002;
      var10005[1] = var10001;
      var10005[0] = var10000;
      return m_2_R1(var10005);
   }

   public final int m_4_1603(Object[] var1) {
      return this.fd_4_597;
   }

   @NotNull
   public final String m_0_1604(Object[] var1) {
      return this.fd_0_596;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_4_178.a J
      // 03: ldc2_w 2430127292159
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: iload 4
      // 10: ifne 25
      // 13: aload 1
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifne 3e
      // 2a: instanceof me/rerere/matrix/C__/C_4_178
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_4_178
      // 41: astore 5
      // 43: aload 0
      // 44: getfield me/rerere/matrix/C__/C_4_178.fd_0_596 Ljava/lang/String;
      // 47: aload 5
      // 49: getfield me/rerere/matrix/C__/C_4_178.fd_0_596 Ljava/lang/String;
      // 4c: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 4f: iload 4
      // 51: ifne 68
      // 54: ifne 64
      // 57: goto 5e
      // 5a: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5d: athrow
      // 5e: bipush 0
      // 5f: ireturn
      // 60: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 63: athrow
      // 64: aload 0
      // 65: getfield me/rerere/matrix/C__/C_4_178.fd_6_595 I
      // 68: aload 5
      // 6a: getfield me/rerere/matrix/C__/C_4_178.fd_6_595 I
      // 6d: iload 4
      // 6f: ifne 97
      // 72: if_icmpeq 82
      // 75: goto 7c
      // 78: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7b: athrow
      // 7c: bipush 0
      // 7d: ireturn
      // 7e: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 81: athrow
      // 82: aload 0
      // 83: getfield me/rerere/matrix/C__/C_4_178.fd_4_597 I
      // 86: iload 4
      // 88: ifne a1
      // 8b: aload 5
      // 8d: getfield me/rerere/matrix/C__/C_4_178.fd_4_597 I
      // 90: goto 97
      // 93: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 96: athrow
      // 97: if_icmpeq a0
      // 9a: bipush 0
      // 9b: ireturn
      // 9c: invokestatic me/rerere/matrix/C__/C_4_178.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9f: athrow
      // a0: bipush 1
      // a1: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 41): 42 me/rerere/matrix/_/ls
      // try (40 -> 46): 46 me/rerere/matrix/_/ls
      // try (50 -> 55): 56 me/rerere/matrix/_/ls
      // try (54 -> 60): 60 me/rerere/matrix/_/ls
      // try (62 -> 68): 69 me/rerere/matrix/_/ls
      // try (71 -> 74): 74 me/rerere/matrix/_/ls
   }

   public static void m_6_1605(int var0) {
      fd_2_598 = var0;
   }

   public static int m_0_1606() {
      return fd_2_598;
   }

   public static int m_5_1607() {
      int var0 = m_0_1606();

      try {
         return var0 == 0 ? 24 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var11 = a ^ 106806129034640L;
      m_6_1605(123);
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[3];
      int var18 = 0;
      String var17 = "e\u0006\u001f59#9¿2ý¤.à\u009c\u0090@\u001cê5¬°ðaGÒ\u0004Næ\u009eÉ\u0007'(èl\u0087Î¨I¿\u0095\u0017\u0015\u0012°$âtßF\n1Úï\u0017¡£¥ssF\tèÈVçßÇ\tÊý\u001b\u001e -þ ¬\u009aR=\u009d\u008b?±¦ÿxlÎ½Ï¦(~\u001e\u0086[\u0096ÝLÁ Îþ5";
      int var19 = "e\u0006\u001f59#9¿2ý¤.à\u009c\u0090@\u001cê5¬°ðaGÒ\u0004Næ\u009eÉ\u0007'(èl\u0087Î¨I¿\u0095\u0017\u0015\u0012°$âtßF\n1Úï\u0017¡£¥ssF\tèÈVçßÇ\tÊý\u001b\u001e -þ ¬\u009aR=\u009d\u008b?±¦ÿxlÎ½Ï¦(~\u001e\u0086[\u0096ÝLÁ Îþ5"
         .length();
      char var16 = ' ';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var27 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var27;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new String[3];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "icXÀ\u008d¶\u0088\u0004³Èüà5\u0081©\u0093";
            int var5 = "icXÀ\u008d¶\u0088\u0004³Èüà5\u0081©\u0093".length();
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
            f = new Integer[2];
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20972;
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
            throw new RuntimeException("me/rerere/matrix/_/4", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 987;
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
            throw new RuntimeException("me/rerere/matrix/_/4", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
