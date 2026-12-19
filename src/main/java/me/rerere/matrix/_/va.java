package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.text.DecimalFormat;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_1e_95;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.kotlin.ranges.RangesKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public final class va extends BukkitRunnable {
   @NotNull
   private static final DecimalFormat fd_1_1725;
   private static double fd_9_1726;
   @NotNull
   private static final Deque fd_2_1727;
   @NotNull
   public static final va fd_4_1728;
   private static final int fd_0_1729;
   private static long fd_6_1730;
   private static String fd_5_1731;
   private static final long a = aq.a(-427187850194916981L, -5444418296820131601L, MethodHandles.lookup().lookupClass()).a(26013432561691L);

   public void run() {
      long var1 = a ^ 75719688780573L;
      long var3 = var1 ^ 54319411555005L;
      long var5 = var1 ^ 26734332111780L;
      long var7 = System.currentTimeMillis();
      long var9 = var7 - fd_6_1730;
      fd_6_1730 = var7;
      C_1e_95.m_6_R2(new Object[]{fd_2_1727, var3});
      C_1e_95.m_6_R0(new Object[]{fd_2_1727, var5, var9});
   }

   static {
      long var26 = a ^ 109093353840500L;
      if (m_6_3649() != null) {
         m_6_3648("fbOkXb");
      }

      Cipher var23;
      Cipher var10000 = var23 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var26 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var24 = 1; var24 < 8; var24++) {
         var10003[var24] = (byte)(var26 << var24 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var25 = var23.doFinal("Î¹«,¢\u0004{ë".getBytes("ISO-8859-1"));
      String var34 = a(var25).intern();
      int var10001 = -1;
      String var22 = var34;
      Cipher var12;
      var10000 = var12 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var26 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var26 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[2];
      int var15 = 0;
      String var16 = "\u001fÏ6¿M[fêÝE¦®Ý\u008fð)";
      int var17 = "\u001fÏ6¿M[fêÝE¦®Ý\u008fð)".length();
      byte var14 = 0;

      do {
         var10001 = var14;
         var14 += 8;
         byte[] var18 = var16.substring(var10001, var14).getBytes("ISO-8859-1");
         var10001 = var15++;
         long var19 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte[] var21 = var12.doFinal(
            new byte[]{
               (byte)(var19 >>> 56),
               (byte)(var19 >>> 48),
               (byte)(var19 >>> 40),
               (byte)(var19 >>> 32),
               (byte)(var19 >>> 24),
               (byte)(var19 >>> 16),
               (byte)(var19 >>> 8),
               (byte)var19
            }
         );
         long var10004 = (var21[0] & 255L) << 56
            | (var21[1] & 255L) << 48
            | (var21[2] & 255L) << 40
            | (var21[3] & 255L) << 32
            | (var21[4] & 255L) << 24
            | (var21[5] & 255L) << 16
            | (var21[6] & 255L) << 8
            | var21[7] & 255L;
         byte var38 = -1;
         var11[var10001] = var10004;
      } while (var14 < var17);

      fd_0_1729 = (int)var11[0];
      Cipher var1;
      var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var26 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var26 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "w\u0019\ti,ær`Î4Hî\u0019>\b¢";
      int var6 = "w\u0019\ti,ær`Î4Hî\u0019>\b¢".length();
      byte var3 = 0;

      do {
         int var32 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var32, var3).getBytes("ISO-8859-1");
         var32 = var4++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var41 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var40 = -1;
         var0[var32] = var41;
      } while (var3 < var6);

      fd_4_1728 = new va();
      fd_1_1725 = new DecimalFormat(var22);
      fd_9_1726 = 20.0;
      fd_6_1730 = System.currentTimeMillis();
      fd_2_1727 = new ArrayDeque<>(Collections.nCopies((int)var11[1], var0[1]));
      if (!FoliaSupport.INSTANCE.isUsingFolia()) {
         fd_4_1728.runTaskTimer((Plugin)Matrix.damage.h(), 1L, 1L);
         Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)Matrix.damage.h(), () -> {
            long var0x = a ^ 53049958896406L;
            long var2x = var0x ^ 100939001045928L;
            fd_9_1726 = m_6_R1(new Object[]{var2x});
         }, 0L, var0[0]);
      }
   }

   public static final double m_6_R1(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 16109654776954L;

      double var5;
      try {
         var5 = RangesKt.coerceAtMost(Double.parseDouble(fd_1_1725.format(1000.0 / fd_4_1728.m_2_3646(new Object[]{var3}))), 20.0);
      } catch (Exception var8) {
         var5 = 20.0;
      }

      return var5;
   }

   public static final double h() {
      return fd_9_1726;
   }

   public static void m_6_3648(String var0) {
      fd_5_1731 = var0;
   }

   public static String m_6_3649() {
      return fd_5_1731;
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
