package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class C_2F_129 {
   public static final char[] fd_6_422;
   @Nullable
   public static MessageDigest fd_2_423;
   private static final long a = aq.a(-7136504960222336780L, -1771880190689929195L, MethodHandles.lookup().lookupClass()).a(243854742386966L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;

   static {
      long var15 = a ^ 82976581627720L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var15 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var15 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var14 = var12.doFinal("ú\u009aº°\u0001bÈk".getBytes("ISO-8859-1"));
      String var26 = a(var14).intern();
      int var10001 = -1;
      String var11 = var26;
      d = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var15 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var15 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[28];
      int var3 = 0;
      String var4 = "\u0005þøÿ4\u0090\u0095º\u0016,ü\u00ad°eøÔs²oîÿ6\u0013Õ\u0080(Zêo\u0092\u0088ó?háf\u009a\bmJn°y\u009f\u001f&ç\u001d\u009cLÂ¬\u009dÕ_M\u008dôö¸z×4MÏz¿Í\u0016p¶\u0019¼\u009fX\u008a¹©Ù\u001eàô6¸=õ\t à\u001dÎ9²Ë9Ë\u000e\u0015³Ëà\u0000\u0010évÌ\u0093\u000eó$n\u0000PY`2ÀiQjÌÃ I\u0088\u0012(ù¢æC£I\u009b§¶\u001d\u001fx?âo¨\u009an\u0093ÕÏ\u009eÓ©[ñ\u0085\u001aòk0µ%=\u0098\tÚùX\u00ad\u008fRÕ|w\u001c\u0006I~Ð\u0082H¸åN\u008aéD\u0002ä\\¯Ú^ó\u0002\u0087Î{\u000f¾\u0001agOó\u0014¸R\u008b²";
      int var5 = "\u0005þøÿ4\u0090\u0095º\u0016,ü\u00ad°eøÔs²oîÿ6\u0013Õ\u0080(Zêo\u0092\u0088ó?háf\u009a\bmJn°y\u009f\u001f&ç\u001d\u009cLÂ¬\u009dÕ_M\u008dôö¸z×4MÏz¿Í\u0016p¶\u0019¼\u009fX\u008a¹©Ù\u001eàô6¸=õ\t à\u001dÎ9²Ë9Ë\u000e\u0015³Ëà\u0000\u0010évÌ\u0093\u000eó$n\u0000PY`2ÀiQjÌÃ I\u0088\u0012(ù¢æC£I\u009b§¶\u001d\u001fx?âo¨\u009an\u0093ÕÏ\u009eÓ©[ñ\u0085\u001aòk0µ%=\u0098\tÚùX\u00ad\u008fRÕ|w\u001c\u0006I~Ð\u0082H¸åN\u008aéD\u0002ä\\¯Ú^ó\u0002\u0087Î{\u000f¾\u0001agOó\u0014¸R\u008b²"
         .length();
      byte var2 = 0;

      label39:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var21 = var6;
         var10001 = var3++;
         long var28 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var31 = -1;

         while (true) {
            long var8 = var28;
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
            long var33 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var31) {
               case 0:
                  var21[var10001] = var33;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[28];
                     char[] var22 = new char[a(19584, 988264591225879229L ^ var15)];
                     var22[0] = (char)a(6024, 6527638122000556473L ^ var15);
                     var22[1] = (char)a(23564, 7950304097835772463L ^ var15);
                     var22[2] = (char)a(20659, 2616124526277322372L ^ var15);
                     var22[3] = (char)a(27683, 2792160752886700573L ^ var15);
                     var22[4] = (char)a(18826, 3003589274552500138L ^ var15);
                     var22[5] = (char)a(26603, 7529488277708886493L ^ var15);
                     var22[a(2572, 6368358903647190055L ^ var15)] = (char)a(5962, 3919759382186041699L ^ var15);
                     var22[a(17094, 6171261919354320097L ^ var15)] = (char)a(28883, 1582599904365954787L ^ var15);
                     var22[a(32545, 1031183178861431051L ^ var15)] = (char)a(16190, 203250126328170780L ^ var15);
                     var22[a(15453, 3504237186235828856L ^ var15)] = (char)a(20146, 6172956309949085831L ^ var15);
                     var22[a(980, 1267052999946647019L ^ var15)] = (char)a(13107, 8134054479618639114L ^ var15);
                     var22[a(26769, 3299528453031648941L ^ var15)] = (char)a(17897, 7453426114750739407L ^ var15);
                     var22[a(20743, 8104559461515716415L ^ var15)] = (char)a(8304, 3004727465459062347L ^ var15);
                     var22[a(21531, 1144631775245656623L ^ var15)] = (char)a(16543, 7220048693166306988L ^ var15);
                     var22[a(23052, 4014901618237598774L ^ var15)] = (char)a(19645, 5308001428107262607L ^ var15);
                     var22[a(25456, 7077318928271856977L ^ var15)] = (char)a(8116, 8485804132182206876L ^ var15);
                     fd_6_422 = var22;
                     fd_2_423 = null;

                     try {
                        fd_2_423 = MessageDigest.getInstance(var11);
                     } catch (NoSuchAlgorithmException var18) {
                        var18.printStackTrace();
                     }

                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var2 < var5) {
                     continue label39;
                  }

                  var4 = "ñ¦\u0094Öh·æ 3ÁÑ6«¡ñí";
                  var5 = "ñ¦\u0094Öh·æ 3ÁÑ6«¡ñí".length();
                  var2 = 0;
            }

            byte var25 = var2;
            var2 += 8;
            var7 = var4.substring(var25, var2).getBytes("ISO-8859-1");
            var21 = var6;
            var10001 = var3++;
            var28 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var31 = 0;
         }
      }
   }

   @NotNull
   public static String m_6_1175(Object[] var0) {
      byte[] var3 = (byte[])var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      long var4 = var1 ^ 94392143795197L;
      fd_2_423.update(var3);
      return m_2_1173(new Object[]{var4, fd_2_423.digest()});
   }

   @NotNull
   public static String m_6_1176(long var0, @NotNull String var2) {
      var0 = a ^ var0;
      long var3 = var0 ^ 104076360083278L;
      return m_6_1175(new Object[]{var2.getBytes(), var3});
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25440;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/2F", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/2F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
