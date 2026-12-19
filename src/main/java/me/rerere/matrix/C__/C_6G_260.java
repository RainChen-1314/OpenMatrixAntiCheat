package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.text.Charsets;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_6G_260 {
   private static final Encoder fd_6_1006;
   @NotNull
   public static final C_6G_260 fd_0_1007;
   private static final Decoder fd_4_1008;
   private static Matrix[] fd_2_1009;
   private static final long a = aq.a(5655142243918325533L, 336260800350574791L, MethodHandles.lookup().lookupClass()).a(270501594108783L);
   private static final String b;

   static {
      Matrix[] var10000 = new Matrix[5];
      long var0 = a ^ 97552055051888L;
      m_6_2110(var10000);
      Cipher var2;
      Cipher var5 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("®t@w®ò\bqãìøínö.\u0097".getBytes("ISO-8859-1"));
      String var6 = a(var4).intern();
      byte var10001 = -1;
      b = var6;
      fd_0_1007 = new C_6G_260();
      fd_6_1006 = Base64.getEncoder();
      fd_4_1008 = Base64.getDecoder();
   }

   @NotNull
   public static final String m_2_2108(long var0, @NotNull String var2) {
      var0 = a ^ var0;
      Encoder var10000 = fd_6_1006;
      String var3 = var2;
      byte[] var10001 = var3.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10001, b);
      byte[] var5 = var10000.encode(var10001);
      return new String(var5, Charsets.UTF_8);
   }

   @NotNull
   public static final String m_6_2109(@Nullable String var0) {
      return new String(fd_4_1008.decode(var0), Charsets.UTF_8);
   }

   public static void m_6_2110(Matrix[] var0) {
      fd_2_1009 = var0;
   }

   public static Matrix[] m_6_2111() {
      return fd_2_1009;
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
