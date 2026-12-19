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
import me.rerere.matrix.thirdparty.kotlin.comparisons.ComparisonsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.JvmInline;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

@JvmInline
public final class C_6o_295 {
   @NotNull
   private final String fd_6_1117;
   private static int[] fd_2_1118;
   private static final long a = aq.a(-6033506485071636997L, 6567733672924152258L, MethodHandles.lookup().lookupClass()).a(93839285485221L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public static final String m_2_R0(Object[] var0) {
      return (String)var0[0];
   }

   public static final int m_6_R1(Object[] var0) {
      String var3 = (String)var0[0];
      long var1 = (Long)var0[1];
      int var4 = (Integer)var0[2];
      long var5 = (var1 << 8 | (long)var4 << 56 >>> 56) ^ a;
      long var7 = var5 ^ 89641817873595L;

      int var9;
      try {
         CharSequence var10000 = m_0_R0(new Object[]{var3, var7});
         String[] var12 = new String[]{"."};
         var9 = Integer.parseInt((String)StringsKt.split$default(var10000, var12, false, 0, b(21827, 973514175386959845L ^ var5), null).get(0));
      } catch (Exception var11) {
         var9 = 0;
      }

      return var9;
   }

   @Override
   public int hashCode() {
      return m_2_R2(new Object[]{this.fd_6_1117});
   }

   public static boolean m_6_R2(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 1
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast java/lang/Object
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic me/rerere/matrix/C__/C_6o_295.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 24: istore 5
      // 26: aload 4
      // 28: instanceof me/rerere/matrix/C__/C_6o_295
      // 2b: iload 5
      // 2d: ifne 51
      // 30: ifne 40
      // 33: goto 3a
      // 36: invokestatic me/rerere/matrix/C__/C_6o_295.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 39: athrow
      // 3a: bipush 0
      // 3b: ireturn
      // 3c: invokestatic me/rerere/matrix/C__/C_6o_295.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3f: athrow
      // 40: aload 4
      // 42: checkcast me/rerere/matrix/C__/C_6o_295
      // 45: bipush 0
      // 46: anewarray 4
      // 49: invokevirtual me/rerere/matrix/C__/C_6o_295.m_1_2370 ([Ljava/lang/Object;)Ljava/lang/String;
      // 4c: aload 1
      // 4d: swap
      // 4e: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 51: iload 5
      // 53: ifne 67
      // 56: ifne 66
      // 59: goto 60
      // 5c: invokestatic me/rerere/matrix/C__/C_6o_295.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5f: athrow
      // 60: bipush 0
      // 61: ireturn
      // 62: invokestatic me/rerere/matrix/C__/C_6o_295.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 65: athrow
      // 66: bipush 1
      // 67: ireturn
      // try (24 -> 29): 30 me/rerere/matrix/_/ls
      // try (28 -> 34): 34 me/rerere/matrix/_/ls
      // try (44 -> 47): 48 me/rerere/matrix/_/ls
      // try (46 -> 52): 52 me/rerere/matrix/_/ls
   }

   @Override
   public boolean equals(Object var1) {
      long var2 = a ^ 65550145896232L;
      long var4 = var2 ^ 87238330723885L;
      String var10001 = this.fd_6_1117;
      return m_6_R2(new Object[]{var4, var10001, var1});
   }

   public static final int m_4_R0(Object[] var0) {
      long var2 = (Long)var0[0];
      String var1 = (String)var0[1];
      var2 = a ^ var2;
      long var4 = var2 ^ 40675561069419L;

      int var6;
      try {
         CharSequence var10000 = m_0_R0(new Object[]{var1, var4});
         String[] var10 = new String[]{"."};
         var6 = Integer.parseInt((String)StringsKt.split$default(var10000, var10, false, 0, b(2356, 1341714416416891971L ^ var2), null).get(1));
      } catch (Exception var8) {
         var6 = 0;
      }

      return var6;
   }

   public static final int m_6_2366(String var0, @NotNull String var1) {
      C_6o_295 var10000 = m_6_R0(new Object[]{var0});
      C_6o_295 var10001 = m_6_R0(new Object[]{var1});
      Function1[] var2 = new Function1[]{C_6e_285.fd_6_1094, C_6T_273.fd_6_1054, C_6q_297.fd_6_1123};
      return ComparisonsKt.compareValuesBy(var10000, var10001, var2);
   }

   public static final boolean m_2_R1(Object[] var0) {
      String var2 = (String)var0[0];
      String var1 = (String)var0[1];
      return Intrinsics.areEqual(var2, var1);
   }

   public static final int m_0_R1(Object[] var0) {
      long var2 = (Long)var0[0];
      String var1 = (String)var0[1];
      var2 = a ^ var2;
      long var4 = var2 ^ 131840482167658L;

      int var6;
      try {
         CharSequence var10000 = m_0_R0(new Object[]{var1, var4});
         String[] var10 = new String[]{"."};
         var6 = Integer.parseInt((String)StringsKt.split$default(var10000, var10, false, 0, b(2356, 1341766136366740546L ^ var2), null).get(2));
      } catch (Exception var8) {
         var6 = 0;
      }

      return var6;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 31675293564850L;
      long var3 = var1 ^ 62909685770125L;
      return m_4_R1(new Object[]{this.fd_6_1117, var3});
   }

   @NotNull
   public static String m_6_2369(@NotNull String var0) {
      return var0;
   }

   public static int m_2_R2(Object[] var0) {
      String var1 = (String)var0[0];
      return var1.hashCode();
   }

   @NotNull
   public static String m_4_R1(Object[] var0) {
      String var3 = (String)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      long var4 = var1 ^ 126087090610370L;
      long var6 = var1 ^ 61938899389857L;
      long var8 = var1 ^ 28831759581991L;
      long var10 = (var1 ^ 84854040480369L) >>> 8;
      int var12 = (int)((var1 ^ 84854040480369L) << 56 >>> 56);
      long var13 = var1 ^ 117936637189536L;
      String var10000 = m_0_R0(new Object[]{var3, var4});
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((byte)var12)};
      var10005[1] = var10;
      var10005[0] = var3;
      int var10001 = m_6_R1(var10005);
      int var10002 = m_4_R0(new Object[]{var6, var3});
      Object[] var10006 = new Object[]{null, null, null, null, m_0_R1(new Object[]{var13, var3})};
      var10006[3] = var8;
      var10006[2] = var10002;
      var10006[1] = var10001;
      var10006[0] = var10000;
      return m_6_R3(var10006);
   }

   public static void m_6_2371(int[] var0) {
      fd_2_1118 = var0;
   }

   public static int[] m_6_2372() {
      return fd_2_1118;
   }

   static {
      int[] var10000 = new int[3];
      m_6_2371(var10000);
      long var11 = a ^ 91901183612509L;
      Cipher var13;
      Cipher var24 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "ë0ÚÄ\u0099òE\u0016ëgþ\u008dKLx\u008f\u0012ò(\\·P\\Ú º\u008eãr;o%\u0081\u0006@´~¡\u0001\u0090\u000fþÐp-KïÕÍïå\r(BÚ2\\\u0010þ³\u0019\u009aÿþmpÈA³÷§Ifº";
      int var19 = "ë0ÚÄ\u0099òE\u0016ëgþ\u008dKLx\u008f\u0012ò(\\·P\\Ú º\u008eãr;o%\u0081\u0006@´~¡\u0001\u0090\u000fþÐp-KïÕÍïå\r(BÚ2\\\u0010þ³\u0019\u009aÿþmpÈA³÷§Ifº"
         .length();
      char var16 = 24;
      int var23 = -1;

      label45:
      while (true) {
         String var25 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var34 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var34;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var27.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\n0j¸4y3\u0014?þR½ó\u001fÒc";
                     int var5 = "\n0j¸4y3\u0014?þR½ó\u001fÒc".length();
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
                        byte var39 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var34;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "ºb\u00adkLR¤\u0012<7\u0094 >\u0098\u001a\u0004\u008b\u0007F ¹,¯,\u0018ñ'\ré\u009bäR¾\u0018\u008dr\u0004¡}hÍÄ\u0018\u0002!¢{\n\u0006";
                  var19 = "ºb\u00adkLR¤\u0012<7\u0094 >\u0098\u001a\u0004\u008b\u0007F ¹,¯,\u0018ñ'\ré\u009bäR¾\u0018\u008dr\u0004¡}hÍÄ\u0018\u0002!¢{\n\u0006"
                     .length();
                  var16 = 24;
                  var23 = -1;
            }

            var25 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19188;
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
            throw new RuntimeException("me/rerere/matrix/_/6o", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6o" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3809;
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
            throw new RuntimeException("me/rerere/matrix/_/6o", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/6o" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
