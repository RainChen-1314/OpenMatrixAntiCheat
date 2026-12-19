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
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public class ld extends kf {
   private int fd_7_1483;
   public static boolean length;
   private long fd_6C_1484;
   private static boolean fd_6y_1485;
   private static int fd_9_1486;
   private static boolean fd_6g_1487;
   private long fd_8_1488;
   private static String[] fd_3_1489;
   private static final long a = aq.a(-7626103442759618042L, -1604241087920046064L, MethodHandles.lookup().lookupClass()).a(265789470836595L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   public void m_6_3065(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 116704325913684L;
      long var9 = var5 ^ 64130776006521L;
      if (this.fd_7_1483 > 0) {
         this.fd_7_1483--;
         var3.setCancelled(true);
      } else {
         Player var11 = var3.getPlayer();
         if (fd_6y_1485
            && fd_6g_1487
            && var3.getBlockPlaced().getY() == var3.getBlockAgainst().getY()
            && var3.getBlockAgainst().getRelative(BlockFace.DOWN).getType() == Material.AIR
            && var3.getBlockPlaced().getRelative(BlockFace.DOWN).getType() == Material.AIR
            && var11.getLocation().getY() > var3.getBlockPlaced().getY() + 1.9
            && var11.getLocation().getY() >= 60.0
            && var3.getBlockPlaced().getType().isSolid()
            && jb.m_6_R0(new Object[]{jb.m_6_2899(var3.getBlockAgainst(), var7, fb.radius)})
            && length) {
            long var12 = nb.x();
            if (var12 - this.fd_8_1488 <= e(30729, 4631232629431091366L ^ var5)
               && var12 - this.fd_6C_1484 <= e(23954, 2717516192026453308L ^ var5)
               && qb.m_6_3308(var11.getLocation(), var3.getBlockPlaced().getLocation().clone().add(0.5, 0.5, 0.5)) <= 0.6) {
               this.h(b(26420, 2913281915571552567L ^ var5), b(29623, 4632812915931436464L ^ var5), fd_9_1486 / 2);
               var3.setCancelled(true);
               Location var14 = var11.getLocation().clone();
               var14.setPitch(0.0F);
               var14.setYaw(var14.getYaw() - 180.0F);
               oa.m_6_R0(new Object[]{var11, var14, var9});
               this.fd_7_1483 = d(12420, 519409880244832153L ^ var5);
            }

            this.fd_8_1488 = var12;
         }
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 45995491974982L;
      fd_6y_1485 = this.h().getBoolean(b(21599, 1639238783973658908L ^ var1), true);
      fd_9_1486 = this.h().getInt(b(1946, 3621528117835875034L ^ var1), 5);
      fd_6g_1487 = this.h().getBoolean(b(32079, 4800071233818867726L ^ var1), true);
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      if (var3.getY() > var2.getY()) {
         double var4 = var3.getY() - var2.getY();
         if (Math.abs(var4 - 0.42) <= 0.001 && qb.m_6_3308(var2, var3) > 0.25) {
            this.fd_6C_1484 = nb.x();
         }
      }
   }

   public ld(mk var1) {
      long var2 = a ^ 62310933346583L;
      super(var1);
      this.fd_7_1483 = d(563, 5607686264237387839L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.scale});
   }

   public static void m_6_3066(String[] var0) {
      fd_3_1489 = var0;
   }

   public static String[] m_6_3067() {
      return fd_3_1489;
   }

   static {
      String[] var10000 = new String[4];
      m_6_3066(var10000);
      long var22 = a ^ 32901199048404L;
      Cipher var24;
      Cipher var35 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var35.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[5];
      int var29 = 0;
      String var28 = "\\\u0095-\u0098à\u001e\u008aÌ16*Õ\u0088\u0007Qnçf`ÐûÑ³H\u0014\u0015\u009d\u001c`QX¤(\u0096Sòª#.Ãr÷\u0092dxO/è!Ì§Ôæ\u0013ö\u0081Uë\ráÛ4Õ\u000e\u001d\u008fí\u0015®\u00adñ°÷(\u001aW\u007f±*Y(÷\u001fÖ\u009b÷,¡\u0082b1\u0007ª@ô]\u000fÕ\u0088bí½ ÀH¹wæ\u009d]\u008dp&\u007f";
      int var30 = "\\\u0095-\u0098à\u001e\u008aÌ16*Õ\u0088\u0007Qnçf`ÐûÑ³H\u0014\u0015\u009d\u001c`QX¤(\u0096Sòª#.Ãr÷\u0092dxO/è!Ì§Ôæ\u0013ö\u0081Uë\ráÛ4Õ\u000e\u001d\u008fí\u0015®\u00adñ°÷(\u001aW\u007f±*Y(÷\u001fÖ\u009b÷,¡\u0082b1\u0007ª@ô]\u000fÕ\u0088bí½ ÀH¹wæ\u009d]\u008dp&\u007f"
         .length();
      char var27 = ' ';
      int var34 = -1;

      label64:
      while (true) {
         String var36 = var28.substring(++var34, var34 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var36.getBytes("ISO-8859-1"));
            String var48 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var48;
                  if ((var34 += var27) >= var30) {
                     f = var31;
                     g = new String[5];
                     n = new HashMap(13);
                     Cipher var11;
                     Cipher var38 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var38.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[2];
                     int var14 = 0;
                     String var15 = "öÅ\u0088\u0099\u0013m\u000f¢Z\u00042\u0087»\u007f`ù";
                     int var16 = "öÅ\u0088\u0099\u0013m\u000f¢Z\u00042\u0087»\u007f`ù".length();
                     byte var13 = 0;

                     do {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        var10001 = var14++;
                        long var19 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte[] var21 = var11.doFinal(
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
                        byte var54 = -1;
                        var17[var10001] = var10004;
                     } while (var13 < var16);

                     l = var17;
                     m = new Integer[2];
                     r = new HashMap(13);
                     Cipher var0;
                     Cipher var39 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                     }

                     var39.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "ö\u0082'\u0019àÁ®éÌ,\u0013UT¢âµ";
                     int var5 = "ö\u0082'\u0019àÁ®éÌ,\u0013UT¢âµ".length();
                     byte var2 = 0;

                     do {
                        int var45 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var45, var2).getBytes("ISO-8859-1");
                        var45 = var3++;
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
                        long var57 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var56 = -1;
                        var6[var45] = var57;
                     } while (var2 < var5);

                     p = var6;
                     q = new Long[2];
                     return;
                  }

                  var27 = var28.charAt(var34);
                  break;
               default:
                  var31[var29++] = var48;
                  if ((var34 += var27) < var30) {
                     var27 = var28.charAt(var34);
                     continue label64;
                  }

                  var28 = "ÜËRC¼\u001c~AHr±\u0011\u0018\u001fhà|ÑÝçÁ\u0098Øùíä@Df¸üh7\u008e´½\u001d\u0087Rü zq\u009f\u0091á}GÖ\u0089år2à¥ô@º\u00931Ï\u008c\u008ci(8\u0012Wõ¾\u0096¸\u0090Ö\u0000os£´°\u000e¼Á$\u000bÌrËå]¡â÷»\u001b½\n©d-(_(&|=÷\u0099\u007f2ý\r\u0081k¨ÛïÀ Y¸";
                  var30 = "ÜËRC¼\u001c~AHr±\u0011\u0018\u001fhà|ÑÝçÁ\u0098Øùíä@Df¸üh7\u008e´½\u001d\u0087Rü zq\u009f\u0091á}GÖ\u0089år2à¥ô@º\u00931Ï\u008c\u008ci(8\u0012Wõ¾\u0096¸\u0090Ö\u0000os£´°\u000e¼Á$\u000bÌrËå]¡â÷»\u001b½\n©d-(_(&|=÷\u0099\u007f2ý\r\u0081k¨ÛïÀ Y¸"
                     .length();
                  var27 = '8';
                  var34 = -1;
            }

            var36 = var28.substring(++var34, var34 + var27);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20236;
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
            throw new RuntimeException("me/rerere/matrix/_/ld", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ld" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7699;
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
            throw new RuntimeException("me/rerere/matrix/_/ld", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/ld" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20897;
      if (q[var3] == null) {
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
         long var5 = p[var3];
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
         Object[] var9 = (Object[])r.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/ld", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         q[var3] = var15;
      }

      return q[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/ld" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
