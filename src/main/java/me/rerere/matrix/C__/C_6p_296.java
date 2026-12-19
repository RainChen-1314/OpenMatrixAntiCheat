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
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;

public final class C_6p_296 {
   private final int fd_6_1119;
   private final int fd_0_1120;
   private final long fd_4_1121;
   private final int fd_2_1122;
   private static final long a = aq.a(-5798054965455851845L, 738758194448214892L, MethodHandles.lookup().lookupClass()).a(102394324988011L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public final C_6p_296 m_6_R0(Object[] var1) {
      int var3 = (Integer)var1[0];
      int var2 = (Integer)var1[1];
      int var4 = (Integer)var1[2];
      return new C_6p_296(var3, var2, var4);
   }

   public final int m_1_2377(Object[] var1) {
      return this.fd_6_1119;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 1285784571494L;
      int var3 = Integer.hashCode(this.fd_6_1119);
      var3 = var3 * b(17350, 4339187903810322157L ^ var1) + Integer.hashCode(this.fd_0_1120);
      return var3 * b(30749, 7248032048750298423L ^ var1) + Integer.hashCode(this.fd_2_1122);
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
      // 00: getstatic me/rerere/matrix/C__/C_6p_296.a J
      // 03: ldc2_w 113752993297886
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
      // 1a: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifne 3e
      // 2a: instanceof me/rerere/matrix/C__/C_6p_296
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_6p_296
      // 41: astore 5
      // 43: aload 0
      // 44: getfield me/rerere/matrix/C__/C_6p_296.fd_6_1119 I
      // 47: aload 5
      // 49: getfield me/rerere/matrix/C__/C_6p_296.fd_6_1119 I
      // 4c: iload 4
      // 4e: ifne 6a
      // 51: if_icmpeq 61
      // 54: goto 5b
      // 57: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5a: athrow
      // 5b: bipush 0
      // 5c: ireturn
      // 5d: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: aload 0
      // 62: getfield me/rerere/matrix/C__/C_6p_296.fd_0_1120 I
      // 65: aload 5
      // 67: getfield me/rerere/matrix/C__/C_6p_296.fd_0_1120 I
      // 6a: iload 4
      // 6c: ifne 94
      // 6f: if_icmpeq 7f
      // 72: goto 79
      // 75: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 78: athrow
      // 79: bipush 0
      // 7a: ireturn
      // 7b: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7e: athrow
      // 7f: aload 0
      // 80: getfield me/rerere/matrix/C__/C_6p_296.fd_2_1122 I
      // 83: iload 4
      // 85: ifne 9e
      // 88: aload 5
      // 8a: getfield me/rerere/matrix/C__/C_6p_296.fd_2_1122 I
      // 8d: goto 94
      // 90: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 93: athrow
      // 94: if_icmpeq 9d
      // 97: bipush 0
      // 98: ireturn
      // 99: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9c: athrow
      // 9d: bipush 1
      // 9e: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 40): 41 me/rerere/matrix/_/ls
      // try (39 -> 45): 45 me/rerere/matrix/_/ls
      // try (51 -> 54): 55 me/rerere/matrix/_/ls
      // try (53 -> 59): 59 me/rerere/matrix/_/ls
      // try (61 -> 67): 68 me/rerere/matrix/_/ls
      // try (70 -> 73): 73 me/rerere/matrix/_/ls
   }

   public C_6p_296(int var1, int var2, int var3) {
      this.fd_6_1119 = var1;
      this.fd_0_1120 = var2;
      this.fd_2_1122 = var3;
      this.fd_4_1121 = nb.x();
   }

   public final int m_0_2380(Object[] var1) {
      return this.fd_2_1122;
   }

   public final boolean m_6_2381(@NotNull Location param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_6p_296.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 09: istore 4
      // 0b: aload 1
      // 0c: invokevirtual org/bukkit/Location.getY ()D
      // 0f: aload 0
      // 10: getfield me/rerere/matrix/C__/C_6p_296.fd_0_1120 I
      // 13: i2d
      // 14: dsub
      // 15: invokestatic java/lang/Math.abs (D)D
      // 18: ldc2_w 3.0
      // 1b: dcmpg
      // 1c: iload 4
      // 1e: ifeq 43
      // 21: ifgt 83
      // 24: goto 2b
      // 27: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2a: athrow
      // 2b: aload 1
      // 2c: invokevirtual org/bukkit/Location.getZ ()D
      // 2f: aload 0
      // 30: getfield me/rerere/matrix/C__/C_6p_296.fd_2_1122 I
      // 33: i2d
      // 34: dsub
      // 35: invokestatic java/lang/Math.abs (D)D
      // 38: ldc2_w 2.0
      // 3b: dcmpg
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 42: athrow
      // 43: iload 4
      // 45: lload 2
      // 46: lconst_0
      // 47: lcmp
      // 48: ifle 72
      // 4b: ifeq 70
      // 4e: ifgt 83
      // 51: goto 58
      // 54: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 57: athrow
      // 58: aload 1
      // 59: invokevirtual org/bukkit/Location.getX ()D
      // 5c: aload 0
      // 5d: getfield me/rerere/matrix/C__/C_6p_296.fd_6_1119 I
      // 60: i2d
      // 61: dsub
      // 62: invokestatic java/lang/Math.abs (D)D
      // 65: ldc2_w 2.0
      // 68: dcmpg
      // 69: goto 70
      // 6c: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6f: athrow
      // 70: iload 4
      // 72: ifeq 80
      // 75: ifgt 83
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/C__/C_6p_296.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7e: athrow
      // 7f: bipush 1
      // 80: goto 84
      // 83: bipush 0
      // 84: ireturn
      // try (6 -> 18): 19 me/rerere/matrix/_/ls
      // try (17 -> 30): 31 me/rerere/matrix/_/ls
      // try (33 -> 40): 41 me/rerere/matrix/_/ls
      // try (39 -> 52): 53 me/rerere/matrix/_/ls
      // try (55 -> 58): 59 me/rerere/matrix/_/ls
   }

   public final int m_5_2382(Object[] var1) {
      return this.fd_0_1120;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 27534851619258L;
      long var3 = var1 ^ 106538870799417L;
      int var10000 = this.fd_6_1119;
      int var10001 = this.fd_0_1120;
      int var10002 = this.fd_2_1122;
      Object[] var10005 = new Object[]{null, null, null, var3};
      var10005[2] = var10002;
      var10005[1] = var10001;
      var10005[0] = var10000;
      return m_6_R1(var10005);
   }

   public final long m_6_R2(Object[] var1) {
      return this.fd_4_1121;
   }

   public final int m_2_R1(Object[] var1) {
      return this.fd_6_1119;
   }

   public final int m_6_R3(Object[] var1) {
      return this.fd_0_1120;
   }

   public final int m_4_2383(Object[] var1) {
      return this.fd_2_1122;
   }

   static {
      long var11 = a ^ 46899437972830L;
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
      String var17 = "\u0007ëÐ\u00ad6\u0080Á\u0003ÆÑL¥4\u000e\u0016\u0090Ø¥(¨&\u008cZP\u0010ÝhEî7T\u0000÷_\u001f\n_BIj!\u0010ø\u001fdFK²R\u0092\u008cº\u001e\u0003Jµ\u0000÷";
      int var19 = "\u0007ëÐ\u00ad6\u0080Á\u0003ÆÑL¥4\u000e\u0016\u0090Ø¥(¨&\u008cZP\u0010ÝhEî7T\u0000÷_\u001f\n_BIj!\u0010ø\u001fdFK²R\u0092\u008cº\u001e\u0003Jµ\u0000÷"
         .length();
      char var16 = 24;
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
            String var4 = "X½\u0083âò'â8×\u0014ø±b\nü§";
            int var5 = "X½\u0083âò'â8×\u0014ø±b\nü§".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13790;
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
            throw new RuntimeException("me/rerere/matrix/_/6p", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6p" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 98;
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
            throw new RuntimeException("me/rerere/matrix/_/6p", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/6p" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
