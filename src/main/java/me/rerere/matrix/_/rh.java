package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class rh {
   private static boolean fd_6_1653;
   @NotNull
   private static String fd_0_1654;
   @NotNull
   public static final tj threshold;
   private static int fd_2_1655;
   private static final long a = aq.a(5590691554813200350L, 2000170660236636711L, MethodHandles.lookup().lookupClass()).a(234604572186661L);

   public static final void m_2_3415(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 88665291405716L;
      threshold.m_6_R0(new Object[]{var3});
   }

   static {
      long var4 = a ^ 80678980595648L;
      if (m_6_3421() == 0) {
         m_6_3420(79);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var4 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var4 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var3 = var1.doFinal("gªÞ\u0088ß\u0095h'".getBytes("ISO-8859-1"));
      String var6 = a(var3).intern();
      byte var10001 = -1;
      String var0 = var6;
      threshold = new tj(null);
      fd_0_1654 = var0;
   }

   public static void m_6_3420(int var0) {
      fd_2_1655 = var0;
   }

   public static int m_6_3421() {
      return fd_2_1655;
   }

   public static int m_2_3422() {
      int var0 = m_6_3421();

      try {
         return var0 == 0 ? 115 : 0;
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
