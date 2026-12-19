package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class bk {
   @NotNull
   private static final Lazy fd_6_1176;
   @NotNull
   public static final bk threshold;
   private static final long a = aq.a(-5260483116401398443L, 5248702514953885972L, MethodHandles.lookup().lookupClass()).a(71435047988217L);
   private static final String b;

   public final boolean x() {
      Lazy var1 = fd_6_1176;
      return (Boolean)var1.getValue();
   }

   public final boolean h(@NotNull String var1) {
      boolean var2;
      try {
         Class.forName(a_.a(var1));
         var2 = true;
      } catch (ClassNotFoundException var4) {
         var2 = false;
      }

      return var2;
   }

   static {
      long var0 = a ^ 102494465845112L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("4\u0087§\u0019ÓÌpo;i\u0082\u008aÃ\u0015\u0003à7ßV\u0089\u0012\u0086\u000e,ÝÍ©Z\u0096wlf¾v\u000bÿÑþ@ë".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      threshold = new bk();
      fd_6_1176 = LazyKt.lazy(() -> {
         long var0x = a ^ 23426935104221L;

         boolean var2x;
         try {
            Class.forName(b);
            var2x = true;
         } catch (ClassNotFoundException var4x) {
            var2x = false;
         }

         return var2x;
      });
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
