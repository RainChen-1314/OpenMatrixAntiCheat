package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.Timer;
import java.util.TimerTask;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class nb extends TimerTask {
   @NotNull
   private static final Timer fd_6_1584;
   @NotNull
   public static final nb angle;
   private static volatile long fd_0_1585;
   private static String fd_2_1586;
   private static final long a = aq.a(-3218103070613776081L, -7400083088480388217L, MethodHandles.lookup().lookupClass()).a(96216922643369L);
   private static final long b;

   public final void m_6_R0(Object[] var1) {
      fd_6_1584.cancel();
   }

   public final void m_h_R0() {
      long var1 = a ^ 70116276702170L;
      fd_6_1584.schedule(this, b, 1L);
   }

   @Override
   public void run() {
      fd_0_1585 = x();
   }

   public static final long x() {
      return System.currentTimeMillis();
   }

   public static final long m_h_R1() {
      return fd_0_1585;
   }

   public static final double m_6_R1(Object[] var0) {
      long var1 = (Long)var0[0];
      return var1 / 1000.0;
   }

   static {
      long var0 = a ^ 137437568335728L;
      m_6_3219("MvkTw");
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -981429730761267416L;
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
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
      angle = new nb();
      fd_6_1584 = new Timer();
   }

   public static void m_6_3219(String var0) {
      fd_2_1586 = var0;
   }

   public static String m_6_3220() {
      return fd_2_1586;
   }
}
