package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;

public final class xt implements HostnameVerifier {
   public static final xt threshold;
   private static String[] fd_6_1791;
   private static final long a = aq.a(8918151166748682139L, 2468216637333843785L, MethodHandles.lookup().lookupClass()).a(100026232426986L);
   private static final String b;

   @Override
   public final boolean verify(String var1, SSLSession var2) {
      long var3 = a ^ 117463450550409L;
      return Intrinsics.areEqual(var1, b);
   }

   static {
      long var0 = a ^ 27416600825438L;
      m_6_3817(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u0096ØB\u0081Þ\u0091¸O\u0005\u0014Òîæ@\u0001Y".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      threshold = new xt();
   }

   public static void m_6_3817(String[] var0) {
      fd_6_1791 = var0;
   }

   public static String[] m_6_3818() {
      return fd_6_1791;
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
