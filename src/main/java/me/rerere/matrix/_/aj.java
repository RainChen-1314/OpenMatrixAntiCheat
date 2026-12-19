package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntries;
import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntriesKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public enum aj {
   angle,
   threshold;

   private static int[] fd_0_1151;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = aq.a(278373391888683664L, 7946665468802797045L, MethodHandles.lookup().lookupClass()).a(191086838266757L) ^ 32207103036004L;
      if (m_6_2461() != null) {
         m_6_2460(new int[3]);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "3;hÝ\rçÙÁÄÍ\u009ec\u0082W\u0089S\u0010Be\u009aGÃñDÆx¸\u008bzUÀU\u009e";
      int var7 = "3;hÝ\rçÙÁÄÍ\u009ec\u0082W\u0089S\u0010Be\u009aGÃñDÆx¸\u008bzUÀU\u009e".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var13 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var13;
         if ((var3 += var4) >= var7) {
            threshold = new aj();
            angle = new aj();
            fd_2_1150 = EnumEntriesKt.enumEntries(fd_6_1149);
            return;
         }

         var4 = var5.charAt(var3);
      }
   }

   @NotNull
   public static EnumEntries m_6_R1(Object[] var0) {
      return fd_2_1150;
   }

   public static void m_6_2460(int[] var0) {
      fd_0_1151 = var0;
   }

   public static int[] m_6_2461() {
      return fd_0_1151;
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
