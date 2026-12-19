package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.kotlin.TuplesKt;
import me.rerere.matrix.thirdparty.kotlin.collections.MapsKt;
import me.rerere.matrix.thirdparty.kotlin.ranges.RangesKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public final class gg extends kf {
   private int fd_7_1302;
   private static boolean fd_9_1303;
   private long fd_6y_1304 = System.currentTimeMillis();
   private double fd_3_1305;
   @NotNull
   public static final qg threshold;
   private static String fd_8_1306;
   private static final long a = aq.a(520748669728001685L, 5126054779433663486L, MethodHandles.lookup().lookupClass()).a(73343551985644L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   static {
      long var11 = a ^ 103681857427282L;
      m_6_2769(null);
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[8];
      int var18 = 0;
      String var17 = "ÒN<§\u0093æ^DÅ\u0002|·ýC×Ë\u000e\u000f\u0096²Ël©æÒ\u008e÷|LEW9\u0010e\u0001Z$\u0018÷Û\u0007\u007f§p#\ro\u009c\u001f ÈÚ!è\u008a\u001f\u0089\u001fO\rNvZ9si\u0001\u0081\u008e¡çu×\u00adá®KXcåvû\u0010~aÇ\u0088F\u0014Í\u0082#ËÊ¾\u0096ç\u001cÅ µ\u0018\"ýÇL!j\u009d\u007f\u008c¦ÌÝ\u001a\u0012g\u001cÔ\nÅ¦\u0092ü\u0084Fmú¦\u0092Á½(>\re¾P|\u0015>\u009b\fá\u0016Út. ~óx\u0019\u0084¼o\u0011ez+\u0014'\u001f&Ú:\u0016°«Õiå!";
      int var19 = "ÒN<§\u0093æ^DÅ\u0002|·ýC×Ë\u000e\u000f\u0096²Ël©æÒ\u008e÷|LEW9\u0010e\u0001Z$\u0018÷Û\u0007\u007f§p#\ro\u009c\u001f ÈÚ!è\u008a\u001f\u0089\u001fO\rNvZ9si\u0001\u0081\u008e¡çu×\u00adá®KXcåvû\u0010~aÇ\u0088F\u0014Í\u0082#ËÊ¾\u0096ç\u001cÅ µ\u0018\"ýÇL!j\u009d\u007f\u008c¦ÌÝ\u001a\u0012g\u001cÔ\nÅ¦\u0092ü\u0084Fmú¦\u0092Á½(>\re¾P|\u0015>\u009b\fá\u0016Út. ~óx\u0019\u0084¼o\u0011ez+\u0014'\u001f&Ú:\u0016°«Õiå!"
         .length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     f = var20;
                     g = new String[8];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "d©Ú-\u0019\u0093q/¸ZÏÿ¿\u0007\u0094X";
                     int var5 = "d©Ú-\u0019\u0093q/¸ZÏÿ¿\u0007\u0094X".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     l = var6;
                     m = new Integer[2];
                     threshold = new qg(null);
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "»È«dÆËò\u009d¶®\u009c\u0080¨¯Ìë)ìÖ\u009c®:!3ÖP¢ª\u001dTI\u0094 \u008e3û\u001aÞdö\u0085ê¾\u000f/ä\u0019\u0004Ø\u0086ï\u001c#ù\u0088¯<Á1ï¨ ¯I\u0004";
                  var19 = "»È«dÆËò\u009d¶®\u009c\u0080¨¯Ìë)ìÖ\u009c®:!3ÖP¢ª\u001dTI\u0094 \u008e3û\u001aÞdö\u0085ê¾\u000f/ä\u0019\u0004Ø\u0086ï\u001c#ù\u0088¯<Á1ï¨ ¯I\u0004"
                     .length();
                  var16 = ' ';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   public gg(@Nullable mk var1) {
      super(var1, jv.size);
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      float var4 = ub.h(var2.getYaw(), var3.getYaw());
      float var5 = ub.h(var2.getPitch(), var3.getPitch());
      if (var4 > 0.0F && var5 == 0.0F && Math.abs(var3.getPitch()) > 10.0F) {
         double var6 = var2.distance(var3);
         if (var6 == 0.0) {
            int var8 = this.fd_7_1302++;
         }
      }
   }

   public void m_6_2768(long var1, @NotNull BlockBreakEvent var3) {
      long var4 = (var1 ^ 89855748542210L) >>> 8;
      int var6 = (int)((var1 ^ 89855748542210L) << 56 >>> 56);
      long var7 = var1 ^ 109787390456479L;
      if (var3.getPlayer().getGameMode() == GameMode.SURVIVAL && fd_9_1303) {
         double var9 = (System.currentTimeMillis() - this.fd_6y_1304) / 1000.0;
         if (var9 < 1.0) {
            double var11 = this.fd_7_1302 / var9;
            this.fd_3_1305 += var11 - 10.0;
            this.fd_3_1305 = RangesKt.coerceIn(this.fd_3_1305, -50.0, 50.0);
            if (rj.fd_3_1658) {
               int var10000 = this.fd_7_1302;
               double var10003 = this.fd_3_1305;
               Object[] var10006 = new Object[]{null, null, null, null, var7};
               var10006[3] = var10003;
               var10006[2] = var9;
               var10006[1] = var11;
               var10006[0] = var10000;
               np.m_6_3229(m_0_2766(var10006), var4, (byte)var6);
            }

            if (this.fd_3_1305 > 35.0) {
               String var10001 = b(28079, 3034885397668632212L ^ var1);
               String var10002 = b(20087, 8633599704841598287L ^ var1);
               Pair[] var14 = new Pair[]{
                  TuplesKt.to(b(30197, 6238380699311017673L ^ var1), b(20520, 1679272124155603730L ^ var1)),
                  TuplesKt.to("d", km.h(var9)),
                  TuplesKt.to("r", String.valueOf(this.fd_7_1302)),
                  TuplesKt.to(b(30039, 63545810819386985L ^ var1), km.h(this.fd_3_1305))
               };
               boolean var13 = this.h(var10001, var10002, MapsKt.mapOf(var14), 3);
               if (var13) {
                  var3.setCancelled(true);
                  this.fd_3_1305 = this.fd_3_1305 - d(22034, 2984809351416111956L ^ var1);
               }
            }
         }
      }

      this.fd_7_1302 = d(22919, 3509306142716193984L ^ var1);
      this.fd_6y_1304 = System.currentTimeMillis();
   }

   public static void m_6_2769(String var0) {
      fd_8_1306 = var0;
   }

   public static String m_6_2770() {
      return fd_8_1306;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12702;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/gg", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/gg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32741;
      if (m[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = l[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = (Object[])n.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/gg", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         m[var3] = var15;
      }

      return m[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/gg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
