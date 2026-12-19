package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.attribute.Attribute;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_4r_233 {
   @NotNull
   private final ArrayList fd_0_914;
   private double fd_6_915;
   @NotNull
   private final Attribute fd_5_916;
   private double fd_4_917;
   private boolean fd_1_918;
   private static Matrix[] fd_2_919;
   private static final long a = aq.a(-473453719365846876L, -2689610844803796317L, MethodHandles.lookup().lookupClass()).a(218240937372900L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public final double m_4_1946(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic me/rerere/matrix/C__/C_4r_233.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 4709940990242
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1e: istore 6
      // 20: aload 0
      // 21: iload 6
      // 23: ifne 63
      // 26: getfield me/rerere/matrix/C__/C_4r_233.fd_1_918 Z
      // 29: ifeq 62
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 32: athrow
      // 33: aload 0
      // 34: aload 0
      // 35: lload 4
      // 37: bipush 1
      // 38: anewarray 4
      // 3b: dup_x2
      // 3c: dup_x2
      // 3d: pop
      // 3e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41: bipush 0
      // 42: swap
      // 43: aastore
      // 44: invokespecial me/rerere/matrix/C__/C_4r_233.m_6_R1 ([Ljava/lang/Object;)D
      // 47: putfield me/rerere/matrix/C__/C_4r_233.fd_6_915 D
      // 4a: aload 0
      // 4b: sipush 14644
      // 4e: ldc2_w 2194975374158487934
      // 51: lload 2
      // 52: lxor
      // 53: invokedynamic j (IJ)I bsm=me/rerere/matrix/C__/C_4r_233.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: putfield me/rerere/matrix/C__/C_4r_233.fd_1_918 Z
      // 5b: goto 62
      // 5e: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 61: athrow
      // 62: aload 0
      // 63: getfield me/rerere/matrix/C__/C_4r_233.fd_6_915 D
      // 66: dreturn
      // try (20 -> 25): 26 me/rerere/matrix/_/ls
      // try (23 -> 49): 50 me/rerere/matrix/_/ls
   }

   @NotNull
   public final Attribute m_2_R0(Object[] var1) {
      return this.fd_5_916;
   }

   @NotNull
   public final Attribute m_6_R2(Object[] var1) {
      return this.fd_5_916;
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
      // 00: getstatic me/rerere/matrix/C__/C_4r_233.a J
      // 03: ldc2_w 53543001578009
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: iload 4
      // 10: ifeq 25
      // 13: aload 1
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifeq 3e
      // 2a: instanceof me/rerere/matrix/C__/C_4r_233
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_4r_233
      // 41: astore 5
      // 43: aload 0
      // 44: getfield me/rerere/matrix/C__/C_4r_233.fd_5_916 Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/attribute/Attribute;
      // 47: aload 5
      // 49: getfield me/rerere/matrix/C__/C_4r_233.fd_5_916 Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/attribute/Attribute;
      // 4c: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 4f: iload 4
      // 51: ifeq 70
      // 54: ifne 64
      // 57: goto 5e
      // 5a: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5d: athrow
      // 5e: bipush 0
      // 5f: ireturn
      // 60: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 63: athrow
      // 64: aload 0
      // 65: getfield me/rerere/matrix/C__/C_4r_233.fd_4_917 D
      // 68: aload 5
      // 6a: getfield me/rerere/matrix/C__/C_4r_233.fd_4_917 D
      // 6d: invokestatic java/lang/Double.compare (DD)I
      // 70: iload 4
      // 72: ifeq 91
      // 75: ifeq 85
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7e: athrow
      // 7f: bipush 0
      // 80: ireturn
      // 81: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 84: athrow
      // 85: aload 0
      // 86: getfield me/rerere/matrix/C__/C_4r_233.fd_0_914 Ljava/util/ArrayList;
      // 89: aload 5
      // 8b: getfield me/rerere/matrix/C__/C_4r_233.fd_0_914 Ljava/util/ArrayList;
      // 8e: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 91: iload 4
      // 93: ifeq a7
      // 96: ifne a6
      // 99: goto a0
      // 9c: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9f: athrow
      // a0: bipush 0
      // a1: ireturn
      // a2: invokestatic me/rerere/matrix/C__/C_4r_233.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a5: athrow
      // a6: bipush 1
      // a7: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 41): 42 me/rerere/matrix/_/ls
      // try (40 -> 46): 46 me/rerere/matrix/_/ls
      // try (53 -> 56): 57 me/rerere/matrix/_/ls
      // try (55 -> 61): 61 me/rerere/matrix/_/ls
      // try (68 -> 71): 72 me/rerere/matrix/_/ls
      // try (70 -> 76): 76 me/rerere/matrix/_/ls
   }

   public final double m_0_1957(Object[] var1) {
      return this.fd_4_917;
   }

   @NotNull
   public final ArrayList m_6_R4(Object[] var1) {
      return this.fd_0_914;
   }

   public final double m_2_R1(Object[] var1) {
      return this.fd_4_917;
   }

   public final void m_2_R2(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.fd_1_918 = (boolean)b(5740, 8136878593624927380L ^ var2);
   }

   @NotNull
   public final C_4r_233 m_6_1958(@NotNull Attribute var1, double var2, @NotNull ArrayList var4) {
      return new C_4r_233(var1, var2, var4);
   }

   @NotNull
   public final ArrayList m_2_R3(Object[] var1) {
      return this.fd_0_914;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 112490073091122L;
      long var3 = var1 ^ 136808442048633L;
      Attribute var10000 = this.fd_5_916;
      double var10001 = this.fd_4_917;
      ArrayList var10003 = this.fd_0_914;
      Object[] var10005 = new Object[]{null, null, var3, var10003};
      var10005[1] = var10001;
      var10005[0] = var10000;
      return m_6_R0(var10005);
   }

   public C_4r_233(@NotNull Attribute var1, double var2, @NotNull ArrayList var4) {
      long var5 = a ^ 2747252568953L;
      super();
      this.fd_5_916 = var1;
      this.fd_4_917 = var2;
      this.fd_0_914 = var4;
      this.fd_6_915 = this.fd_4_917;
      this.fd_1_918 = (boolean)b(2082, 832449563422139092L ^ var5);
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 45151820176798L;
      int var3 = this.fd_5_916.hashCode();
      var3 = var3 * b(13985, 3377540391010087603L ^ var1) + Double.hashCode(this.fd_4_917);
      return var3 * b(3224, 5300152029134555272L ^ var1) + this.fd_0_914.hashCode();
   }

   public final void m_6_R5(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_4_917 = var2;
   }

   public static void m_6_1959(Matrix[] var0) {
      fd_2_919 = var0;
   }

   public static Matrix[] m_6_1960() {
      return fd_2_919;
   }

   static {
      m_6_1959(null);
      long var11 = a ^ 70139433442759L;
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
      String var17 = "óÉf\u009eíÖ>¹r\u0086ªä#z/1u\n\r\u0004§¤J¼Í¡2<\u008aäP\u0098C\u0012øBùÈf\u0088VÏ\b<ÔÁÕ¡\u0018¬+hüUå-î8çØì\u000e¤¤\u008f2w\u008426A·& 77\u009cìW¡³\u0090F0\u009dp²\u000fßÂä\u0088U=4n¸~\u0015IM\u0003\u0089±\u0095\u000f";
      int var19 = "óÉf\u009eíÖ>¹r\u0086ªä#z/1u\n\r\u0004§¤J¼Í¡2<\u008aäP\u0098C\u0012øBùÈf\u0088VÏ\b<ÔÁÕ¡\u0018¬+hüUå-î8çØì\u000e¤¤\u008f2w\u008426A·& 77\u009cìW¡³\u0090F0\u009dp²\u000fßÂä\u0088U=4n¸~\u0015IM\u0003\u0089±\u0095\u000f"
         .length();
      char var16 = '0';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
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
            long[] var6 = new long[5];
            int var3 = 0;
            String var4 = "¥ô1\u0087\u009eÍ9\bõ\np7[*à\u009a\u0080<½\u009bë´j\u0089";
            int var5 = "¥ô1\u0087\u009eÍ9\bõ\np7[*à\u009a\u0080<½\u009bë´j\u0089".length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           e = var6;
                           f = new Integer[5];
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "½\u0000w\u007f\u009b\u0000\u0087Îp¾dN\u0018¶²\u0017";
                        var5 = "½\u0000w\u007f\u009b\u0000\u0087Îp¾dN\u0018¶²\u0017".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24215;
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
            throw new RuntimeException("me/rerere/matrix/_/4r", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4r" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12972;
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
            throw new RuntimeException("me/rerere/matrix/_/4r", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4r" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
