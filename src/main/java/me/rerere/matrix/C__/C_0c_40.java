package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import net.minecraft.server.v1_12_R1.EnumDirection;

// $VF: synthetic class
public class C_0c_40 {
   private static boolean fd_2_102;

   static {
      long var7 = aq.a(-1895550389941820193L, 2713924852618297233L, MethodHandles.lookup().lookupClass()).a(12520139756715L) ^ 40215839693834L;
      if (m_6_398()) {
         m_6_397(true);
      }

      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2081076174478562656L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var16 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var16;
      fd_6_101 = new int[EnumDirection.values().length];

      try {
         fd_6_101[EnumDirection.UP.ordinal()] = 1;
      } catch (NoSuchFieldError var15) {
      }

      try {
         fd_6_101[EnumDirection.DOWN.ordinal()] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         fd_6_101[EnumDirection.NORTH.ordinal()] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         fd_6_101[EnumDirection.SOUTH.ordinal()] = 4;
      } catch (NoSuchFieldError var12) {
      }

      try {
         fd_6_101[EnumDirection.WEST.ordinal()] = 5;
      } catch (NoSuchFieldError var11) {
      }

      try {
         fd_6_101[EnumDirection.EAST.ordinal()] = (int)var0;
      } catch (NoSuchFieldError var10) {
      }
   }

   public static void m_6_397(boolean var0) {
      fd_2_102 = var0;
   }

   public static boolean m_6_398() {
      return fd_2_102;
   }

   public static boolean m_2_399() {
      boolean var0 = m_6_398();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
