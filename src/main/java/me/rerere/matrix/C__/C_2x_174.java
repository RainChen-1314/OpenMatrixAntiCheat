package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntries;
import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntriesKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public enum C_2x_174 {
   delay,
   length,
   damage,
   width,
   threshold;

   private static Matrix[] fd_2_587;

   @NotNull
   public static EnumEntries m_6_R1(Object[] var0) {
      return fd_6_585;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = aq.a(3863103245133812990L, -7176600260744799023L, MethodHandles.lookup().lookupClass()).a(192205161876557L) ^ 115222789008116L;
      if (m_6_1578() != null) {
         m_6_1577(new Matrix[1]);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[5];
      int var6 = 0;
      String var5 = "`ß\u009bº[K\u008bö:4w\u0015bú¦O\u0010&7BÑ\u009clOà¨ÑUé¨d\u001a]\b\u0004vù¶O_§Ä";
      int var7 = "`ß\u009bº[K\u008bö:4w\u0015bú¦O\u0010&7BÑ\u009clOà¨ÑUé¨d\u001a]\b\u0004vù¶O_§Ä".length();
      char var4 = 16;
      int var12 = -1;

      label32:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var19;
                  if ((var12 += var4) >= var7) {
                     length = new C_2x_174();
                     threshold = new C_2x_174();
                     delay = new C_2x_174();
                     damage = new C_2x_174();
                     width = new C_2x_174();
                     fd_6_585 = EnumEntriesKt.enumEntries(fd_0_586);
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label32;
                  }

                  var5 = "g\u0093w®â)Ì'\u0010\u0081r\u0082\u001fÚß\u0002;õ\u0083\u008aS·â\u009dY";
                  var7 = "g\u0093w®â)Ì'\u0010\u0081r\u0082\u001fÚß\u0002;õ\u0083\u008aS·â\u009dY".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   public static void m_6_1577(Matrix[] var0) {
      fd_2_587 = var0;
   }

   public static Matrix[] m_6_1578() {
      return fd_2_587;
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
