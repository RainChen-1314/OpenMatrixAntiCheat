package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.time.DurationKt;
import me.rerere.matrix.thirdparty.kotlin.time.DurationUnit;

public final class C_2U_144 {
   private static final long fd_0_479;
   private static final long fd_6_480;
   private static final long fd_5_481;
   private static final long fd_4_482;
   private static final long fd_1_483;
   private static int fd_2_484;

   static {
      long var11 = aq.a(513842517907108347L, 6600303698668713405L, MethodHandles.lookup().lookupClass()).a(229462658364016L) ^ 81475841650604L;
      if (m_6_1276() == 0) {
         m_6_1274(19);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[4];
      int var4 = 0;
      String var5 = ")ÊÉ\u0003k\u0016ðä\u009d\u0092èßç\u0092\u0081´";
      int var6 = ")ÊÉ\u0003k\u0016ðä\u009d\u0092èßç\u0092\u0081´".length();
      byte var3 = 0;

      label28:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var14 = var0;
         var10001 = var4++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var3 >= var6) {
                     fd_1_483 = DurationKt.toDuration((int)var0[0], DurationUnit.MILLISECONDS);
                     fd_5_481 = DurationKt.toDuration((int)var0[2], DurationUnit.MILLISECONDS);
                     fd_0_479 = DurationKt.toDuration(1, DurationUnit.SECONDS);
                     fd_4_482 = DurationKt.toDuration((int)var0[3], DurationUnit.MILLISECONDS);
                     fd_6_480 = DurationKt.toDuration((int)var0[1], DurationUnit.SECONDS);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var3 < var6) {
                     continue label28;
                  }

                  var5 = "og\u0099\u0090;¬*©ªíú@`\u008f\u0011\u007f";
                  var6 = "og\u0099\u0090;¬*©ªíú@`\u008f\u0011\u007f".length();
                  var3 = 0;
            }

            byte var16 = var3;
            var3 += 8;
            var7 = var5.substring(var16, var3).getBytes("ISO-8859-1");
            var14 = var0;
            var10001 = var4++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   public static void m_6_1274(int var0) {
      fd_2_484 = var0;
   }

   public static int m_2_1275() {
      return fd_2_484;
   }

   public static int m_6_1276() {
      int var0 = m_2_1275();

      try {
         return var0 == 0 ? 46 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
