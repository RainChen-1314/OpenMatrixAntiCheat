package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.a_;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.inventory.InventoryClickEvent;

public final class C_0p_53 {
   @NotNull
   public static final C_0p_53 fd_6_132;
   @NotNull
   private static final Lazy fd_2_133;
   private static final long a = aq.a(-274544933218009827L, 4607254737494647510L, MethodHandles.lookup().lookupClass()).a(155957668034373L);
   private static final String b;

   static {
      long var0 = a ^ 82944997258052L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u001b¸-\u0017£ø«=".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      fd_6_132 = new C_0p_53();
      fd_2_133 = LazyKt.lazy(() -> {
         long var0x = a ^ 85448679835106L;
         String var10001x = b;
         Class[] var10003x = new Class[0];
         return InventoryClickEvent.class.getMethod(a_.b(var10001x, InventoryClickEvent.class, var10003x), var10003x);
      });
   }

   @NotNull
   public static final C_0x_61 m_6_479(@NotNull InventoryClickEvent var0) {
      return C_2m_163.m_6_R6(new Object[]{C_2m_163.m_6_1507(fd_6_132.m_2_478(new Object[0]).invoke(var0))});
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
