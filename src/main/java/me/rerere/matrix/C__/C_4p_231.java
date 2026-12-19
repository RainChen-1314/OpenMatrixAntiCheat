package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_4p_231 {
   @NotNull
   private static final List fd_6_905;
   private static String[] fd_2_906;

   static {
      long var11 = aq.a(8571905714959853373L, 4587955785483602133L, MethodHandles.lookup().lookupClass()).a(264246583281693L) ^ 37297482754002L;
      if (m_6_1938() != null) {
         m_6_1937(new String[5]);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[11];
      int var4 = 0;
      String var5 = "9\\¨[\tv\u008d\u0013¦7§\u008ai\u0086\u008bÏ\u009f%\u00adq8\u000e\u0088\u0005;\u0085}1/\rýÇ_\u0091qKùA´r6\u0086mÙG>\u0001*\u00063¾\t9¯\u0004\u0099\u0005\u0010d\u0014\u0095Aõ\f/s\u0081M½\u009c½`";
      int var6 = "9\\¨[\tv\u008d\u0013¦7§\u008ai\u0086\u008bÏ\u009f%\u00adq8\u000e\u0088\u0005;\u0085}1/\rýÇ_\u0091qKùA´r6\u0086mÙG>\u0001*\u00063¾\t9¯\u0004\u0099\u0005\u0010d\u0014\u0095Aõ\f/s\u0081M½\u009c½`"
         .length();
      byte var3 = 0;

      label28:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var15 = var0;
         var10001 = var4++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
            byte[] var10 = var1.doFinal(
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var3 >= var6) {
                     Integer[] var13 = new Integer[(int)var0[4]];
                     var13[0] = (int)var0[2];
                     var13[1] = (int)var0[1];
                     var13[2] = (int)var0[0];
                     var13[3] = (int)var0[8];
                     var13[4] = (int)var0[6];
                     var13[5] = (int)var0[9];
                     var13[(int)var0[7]] = (int)var0[10];
                     var13[(int)var0[3]] = (int)var0[5];
                     fd_6_905 = CollectionsKt.listOf(var13);
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var3 < var6) {
                     continue label28;
                  }

                  var5 = "ÈSªê³\b´\u000f\u0090\u0082Kñ\u0088\u0081\bè";
                  var6 = "ÈSªê³\b´\u000f\u0090\u0082Kñ\u0088\u0081\bè".length();
                  var3 = 0;
            }

            byte var17 = var3;
            var3 += 8;
            var7 = var5.substring(var17, var3).getBytes("ISO-8859-1");
            var15 = var0;
            var10001 = var4++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   public static void m_6_1937(String[] var0) {
      fd_2_906 = var0;
   }

   public static String[] m_6_1938() {
      return fd_2_906;
   }
}
