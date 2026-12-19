package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Base64.Encoder;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.text.Charsets;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_6w_303 {
   @NotNull
   public static final C_6w_303 fd_6_1132;
   private static String[] fd_2_1133;
   private static final long a = aq.a(7763678850230304656L, -4187455851132814097L, MethodHandles.lookup().lookupClass()).a(214314469889648L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   static {
      m_6_2414(null);
      long var5 = a ^ 60121659953647L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "\nU¹Ñ\u0012PÕ%\\ô<òmV°ë_\u0001ìxÿ\u000b\u0013(\u007fu\u009b'úVa\u0081\u0010²\u00009R²\"</wÚ¿\u0002\u001cj\u0014Ì";
      int var13 = "\nU¹Ñ\u0012PÕ%\\ô<òmV°ë_\u0001ìxÿ\u000b\u0013(\u007fu\u009b'úVa\u0081\u0010²\u00009R²\"</wÚ¿\u0002\u001cj\u0014Ì".length();
      char var10 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[4];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -5317146264338244081L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     fd_6_1132 = new C_6w_303();
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "d,\u0098Oï\u0010\u0018ð»_ÖQñ\u00985Îº\u000fÁ¤\u001eg\u001b\u0099Éd\rsá-«á\u0010«Uµþ\u008bHÌòäë3c÷¯L*";
                  var13 = "d,\u0098Oï\u0010\u0018ð»_ÖQñ\u00985Îº\u000fÁ¤\u001eg\u001b\u0099Éd\rsá-«á\u0010«Uµþ\u008bHÌòäë3c÷¯L*".length();
                  var10 = ' ';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   @NotNull
   public final String m_6_2409(long var1, @NotNull String var3, @NotNull String var4) {
      var1 = a ^ var1;
      Cipher var5 = Cipher.getInstance(a(27108, 5664698715554507993L ^ var1));
      PKCS8EncodedKeySpec var6 = new PKCS8EncodedKeySpec(Base64.getDecoder().decode(var4));
      KeyFactory var7 = KeyFactory.getInstance(a(28394, 3628147201165290453L ^ var1));
      PrivateKey var8 = var7.generatePrivate(var6);
      var5.init(1, var8);
      Encoder var10000 = Base64.getEncoder();
      String var9 = var3;
      byte[] var10002 = var9.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10002, a(9006, 8041830336518170128L ^ var1));
      return var10000.encodeToString(var5.doFinal(var10002));
   }

   @NotNull
   public final Pair m_6_2410(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      KeyPairGenerator var4 = KeyPairGenerator.getInstance(a(28394, 3628212317281609483L ^ var2));
      var4.initialize((int)e);
      KeyPair var5 = var4.generateKeyPair();
      return new Pair(Base64.getEncoder().encodeToString(var5.getPublic().getEncoded()), Base64.getEncoder().encodeToString(var5.getPrivate().getEncoded()));
   }

   @NotNull
   public final String m_4_2411(long var1, byte var3, @NotNull String var4, @NotNull String var5) {
      long var6 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      Cipher var8 = Cipher.getInstance(a(28394, 3628125795765868421L ^ var6));
      PKCS8EncodedKeySpec var9 = new PKCS8EncodedKeySpec(Base64.getDecoder().decode(var5));
      KeyFactory var10 = KeyFactory.getInstance(a(28394, 3628125795765868421L ^ var6));
      PrivateKey var11 = var10.generatePrivate(var9);
      var8.init(2, var11);
      return new String(var8.doFinal(Base64.getDecoder().decode(var4)), Charsets.UTF_8);
   }

   @NotNull
   public final String m_2_2412(long var1, byte var3, @NotNull String var4, @NotNull String var5) {
      long var6 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      Cipher var8 = Cipher.getInstance(a(28394, 3628144042422471845L ^ var6));
      X509EncodedKeySpec var9 = new X509EncodedKeySpec(Base64.getDecoder().decode(var5));
      KeyFactory var10 = KeyFactory.getInstance(a(28394, 3628144042422471845L ^ var6));
      PublicKey var11 = var10.generatePublic(var9);
      var8.init(1, var11);
      Encoder var10000 = Base64.getEncoder();
      String var12 = var4;
      byte[] var10002 = var12.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10002, a(24118, 6606708253196172410L ^ var6));
      return var10000.encodeToString(var8.doFinal(var10002));
   }

   @NotNull
   public final String m_0_2413(@NotNull String var1, @NotNull String var2, long var3) {
      var3 = a ^ var3;
      Cipher var5 = Cipher.getInstance(a(28394, 3628092658838318079L ^ var3));
      X509EncodedKeySpec var6 = new X509EncodedKeySpec(Base64.getDecoder().decode(var2));
      KeyFactory var7 = KeyFactory.getInstance(a(28394, 3628092658838318079L ^ var3));
      PublicKey var8 = var7.generatePublic(var6);
      var5.init(2, var8);
      return new String(var5.doFinal(Base64.getDecoder().decode(var1)), Charsets.UTF_8);
   }

   public static void m_6_2414(String[] var0) {
      fd_2_1133 = var0;
   }

   public static String[] m_6_2415() {
      return fd_2_1133;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3870;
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
            throw new RuntimeException("me/rerere/matrix/_/6w", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6w" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
