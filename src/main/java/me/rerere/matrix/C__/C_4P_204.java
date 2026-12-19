package me.rerere.matrix.C__;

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
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.cj;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.qb;
import me.rerere.matrix._.ql;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.potion.PotionTypes;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public class C_4P_204 extends kf {
   private static final Material fd_9_764;
   private long fd_7_765;
   private static int fd_3_766;
   private double fd_8_767 = 0.0;
   private static final long a = aq.a(-8915132213676635526L, -7974662015237601864L, MethodHandles.lookup().lookupClass()).a(30037232554760L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   public C_4P_204(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.chunkSize});
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 126695846408433L;
      long var6 = var4 ^ 81009799849566L;
      long var8 = var4 ^ 73394249412152L;
      long var10 = var4 ^ 97138260439066L;
      long var12 = var4 ^ 105264001298219L;
      long var14 = var4 ^ 118124408310670L;
      Player var16 = var1.getPlayer();
      boolean var17 = false;
      if (w.t(w.token) && var16.isGliding()) {
         var17 = true;
      }

      if (!var16.isFlying() && !var16.getAllowFlight()) {
         if (var16.getVehicle() == null) {
            if (!(Math.abs(var16.getWalkSpeed() - 0.2F) > 0.02F)) {
               if (var16.getGameMode() == GameMode.SURVIVAL || var16.getGameMode() == GameMode.ADVENTURE) {
                  Block var18 = var2.getBlock();
                  Block var19 = var2.getBlock().getRelative(BlockFace.UP);
                  if (var18.getType() == Material.AIR && var18.getRelative(BlockFace.DOWN).getType() == fd_9_764) {
                     boolean var20 = oa.x(var16);
                     Block var21 = var2.getBlock().getRelative(BlockFace.DOWN);
                     if (var20) {
                        boolean var22 = false;

                        for (BlockFace var26 : rb.fd_1_1652) {
                           Block var27 = var21.getRelative(var26);
                           if (var27.getType() != Material.AIR && var27.getType() != fd_9_764) {
                              var22 = true;
                           }
                        }

                        if (var3.getY() < var2.getY()) {
                           var22 = true;
                        }

                        if (var2.getY() % 1.0 != 0.0) {
                           var22 = true;
                        }

                        if (!var22) {
                           String var10001 = b(24941, 1979851911400901043L ^ var4);
                           double var10002 = var3.getY() - var2.getY();
                           Object[] var10005 = new Object[]{null, var12};
                           var10005[0] = var10002;
                           this.h(var10001, m_1_1777(var10005), 3);
                           var1.setTo(var2);
                        }
                     }
                  }

                  if (var18.getType() == fd_9_764 || var19.getType() == fd_9_764) {
                     double var30 = var3.getY() - var2.getY();
                     if (var30 != 0.0) {
                        double var31 = 0.1 + (nb.x() - this.fd_7_765 <= e(2798, 6268666853665105513L ^ var4) ? this.h().m_h_R7().m_x_R0() : 0.0);
                        if (Math.abs(var30) > var31
                           && Math.abs(var30) >= Math.abs(this.fd_8_767)
                           && !rb.m_h_R1(var3)
                           && !rb.h(var2, Material.SOUL_SAND)
                           && var30 != 0.188) {
                           String var38 = b(28039, 8059589808929064283L ^ var4);
                           double var42 = cj.h(var30);
                           Object[] var45 = new Object[]{null, var14};
                           var45[0] = var42;
                           this.h(var38, m_4_1773(var45), 2);
                           if (Math.random() < 0.5 || var30 > 0.5) {
                              var1.setTo(var2);
                           }
                        }
                     }

                     double var32 = qb.m_6_3308(var2, var3);
                     double var33 = 0.121;
                     boolean var35 = oa.x(var16);
                     if (System.currentTimeMillis() - this.fd_7_765 < e(27078, 8302789567880529219L ^ var4)) {
                        var33 += 0.9;
                     }

                     if (this.h().h(PotionTypes.SPEED)) {
                        var33 += oa.h(this.h(), PotionTypes.SPEED) * 0.005;
                     }

                     if (System.currentTimeMillis() - this.h().m_h_R7().m_6_R3(new Object[0]) <= e(6540, 6797497253747520778L ^ var4)) {
                        var33 += this.h().m_h_R7().m_z_R1();
                     }

                     if (var16.isSneaking() && var35) {
                        var33 -= 0.06;
                     }

                     if (w.t(w.token) && this.h().y()) {
                        var33 += 0.2;
                        if (ql.m_6_3349(var16, var2)) {
                           var33 += 0.2;
                        }
                     }

                     float var36 = Matrix.m_x_R0().m_h_R13().h().h(var16);
                     if (!var16.isSprinting()) {
                        var36 *= 1.3F;
                     }

                     if (var36 > 0.14) {
                        var33 += 0.3;
                     }

                     if (var3.getBlock().getType() == fd_9_764) {
                        if (var32 > var33) {
                           String var39 = b(28039, 8059589808929064283L ^ var4);
                           Object[] var46 = new Object[]{null, cj.h(var32)};
                           var46[0] = var6;
                           this.h(var39, m_5_1776(var46), 4);
                           if (this.h().m_h_R13().h(this.h()) >= fd_3_766 && fd_3_766 != -1) {
                              Location var28 = var2.clone();
                              var28.setY(var3.getY());
                              var1.setTo(var28);
                           }
                        }

                        if (!var35 && var3.getY() < var2.getY()) {
                           var33 = 0.075;
                           if (System.currentTimeMillis() - this.fd_7_765 < e(6540, 6797497253747520778L ^ var4)) {
                              var33 += 0.9;
                           }

                           if (w.t(w.token)) {
                              var33 += 0.01;
                              if (this.h().y()) {
                                 var33 += 0.2;
                                 if (ql.m_6_3349(var16, var2)) {
                                    var33 += 0.2;
                                 }
                              }
                           }

                           if (var32 > var33) {
                              String var40 = b(28039, 8059589808929064283L ^ var4);
                              double var43 = cj.h(var32);
                              Object[] var47 = new Object[]{null, var8};
                              var47[0] = var43;
                              this.h(var40, m_0_1774(var47), 4);
                              if (this.h().m_h_R13().h(this.h()) >= fd_3_766 && fd_3_766 != -1) {
                                 Location var37 = var2.clone();
                                 var37.setY(var3.getY());
                                 var1.setTo(var37);
                              }
                           }
                        }
                     } else if (var32 > var33 + 0.2) {
                        String var41 = b(28039, 8059589808929064283L ^ var4);
                        double var44 = cj.h(var32);
                        Object[] var48 = new Object[]{null, var10};
                        var48[0] = var44;
                        this.h(var41, m_9_1778(var48), 4);
                        var1.setTo(var2);
                     }
                  }

                  this.fd_8_767 = var3.getY() - var2.getY();
               }
            }
         }
      }
   }

   static {
      long var31 = a ^ 121456097602099L;
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[12];
      int var27 = 0;
      String var26 = "þvh;rü\u0084bhÃ_Øç»ý\u0012Ln&Ò\u0080\bxbá{qç¿\fÔ\f\u009a¯\u0016\u0015\u007fö!*\u009de[;T\u0089\u001cHüÌ\u0019«g°\u009cl\rÔ'ûÄ\u0080\\Ï\u009cæµýË\u008f\u009dü²\u000eGìjÖP? \u0099Ç¤ã¦nd\u0087\u0000uW\u000eZà\u009d\u007f\u0000 ÈÛ©ª\u0018T»¤¿x®^ê§(\u0005V\u0011ËR\u0005è Wñx\u0096\u0083Ë*×\u0014\u009a?Ì<\u00972¹dB\u0015\u0092g\u0000jlA\u0018à\u0003ÏjØÌ \u0082\u009a¸\u0085ê¢\u009bkôD«ª\u001bö\u00ad¶Ç\u0014\b3Õ\u001eb\u0091ÒNÈûm'\b\u0004 §\u009a®ä\u0007\u0000µ\u0091ÒLür²ãß¤@%*X{XÎb\"Ï \u008e£Ä²ÿ «\u008eñ\u0080\u0010^¨Ó\u0016/½\u0088ì\u008a\u000e=ÅeV\u0000\u0011Ò\u0003nád£c\u0002vÄþ\u0018f\u0004\u0098\u0002Zfù»\fEÛÑ\u0080lº¹ho=@ÄÞ° \u0018¡Zï\"÷µ5bÐÑ^Qr\u009f\bq{B§É+\u0083\u009c/ %C\u00034\u001b\\\u008e6}&C¦÷Ø\u008eÖ$\u0080{Kí\u008e4\u00063»Xp7{«  §¶\u008d_¶\u009c°\u0094\u00189³á©~Û\u0081^ý{\\V\u00ad¡PWeSÔ\u009f\b\u000b\u0001";
      int var28 = "þvh;rü\u0084bhÃ_Øç»ý\u0012Ln&Ò\u0080\bxbá{qç¿\fÔ\f\u009a¯\u0016\u0015\u007fö!*\u009de[;T\u0089\u001cHüÌ\u0019«g°\u009cl\rÔ'ûÄ\u0080\\Ï\u009cæµýË\u008f\u009dü²\u000eGìjÖP? \u0099Ç¤ã¦nd\u0087\u0000uW\u000eZà\u009d\u007f\u0000 ÈÛ©ª\u0018T»¤¿x®^ê§(\u0005V\u0011ËR\u0005è Wñx\u0096\u0083Ë*×\u0014\u009a?Ì<\u00972¹dB\u0015\u0092g\u0000jlA\u0018à\u0003ÏjØÌ \u0082\u009a¸\u0085ê¢\u009bkôD«ª\u001bö\u00ad¶Ç\u0014\b3Õ\u001eb\u0091ÒNÈûm'\b\u0004 §\u009a®ä\u0007\u0000µ\u0091ÒLür²ãß¤@%*X{XÎb\"Ï \u008e£Ä²ÿ «\u008eñ\u0080\u0010^¨Ó\u0016/½\u0088ì\u008a\u000e=ÅeV\u0000\u0011Ò\u0003nád£c\u0002vÄþ\u0018f\u0004\u0098\u0002Zfù»\fEÛÑ\u0080lº¹ho=@ÄÞ° \u0018¡Zï\"÷µ5bÐÑ^Qr\u009f\bq{B§É+\u0083\u009c/ %C\u00034\u001b\\\u008e6}&C¦÷Ø\u008eÖ$\u0080{Kí\u008e4\u00063»Xp7{«  §¶\u008d_¶\u009c°\u0094\u00189³á©~Û\u0081^ý{\\V\u00ad¡PWeSÔ\u009f\b\u000b\u0001"
         .length();
      char var25 = 'P';
      int var34 = -1;

      label71:
      while (true) {
         String var35 = var26.substring(++var34, var34 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var35.getBytes("ISO-8859-1"));
            String var47 = b(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var47;
                  if ((var34 += var25) >= var28) {
                     f = var29;
                     g = new String[12];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[2];
                     int var14 = 0;
                     String var15 = " \u0014I2òÖ½lîÛ*§\u0019Ï\u0093\u0010";
                     int var16 = " \u0014I2òÖ½lîÛ*§\u0019Ï\u0093\u0010".length();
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
                        byte var53 = -1;
                        var17[var10001] = var10004;
                     } while (var13 < var16);

                     l = var17;
                     m = new Integer[2];
                     r = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "SÝ\u008ak\u0001IG\u0080dLè4\u009csp\u0005h\u0004Ú\u00078Ô\u0086É";
                     int var5 = "SÝ\u008ak\u0001IG\u0080dLè4\u009csp\u0005h\u0004Ú\u00078Ô\u0086É".length();
                     byte var2 = 0;

                     do {
                        int var44 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var44, var2).getBytes("ISO-8859-1");
                        var44 = var3++;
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
                        long var56 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var55 = -1;
                        var6[var44] = var56;
                     } while (var2 < var5);

                     p = var6;
                     q = new Long[3];
                     fd_3_766 = d(5316, 3701200166003076314L ^ var31);
                     if (w.x(w.weight)) {
                        fd_9_764 = Material.COBWEB;
                     } else {
                        fd_9_764 = Material.valueOf(b(32669, 624405957237640590L ^ var31));
                     }

                     return;
                  }

                  var25 = var26.charAt(var34);
                  break;
               default:
                  var29[var27++] = var47;
                  if ((var34 += var25) < var28) {
                     var25 = var26.charAt(var34);
                     continue label71;
                  }

                  var26 = "´ÎðzqU\u0089£Ø\u001d°\u0085ë%Ç\r\u0018Òx}ßÔxª\u0082\bcE\u0081\u009a\u000b6ü\u0010\u007fÃ_5\u009anø";
                  var28 = "´ÎðzqU\u0089£Ø\u001d°\u0085ë%Ç\r\u0018Òx}ßÔxª\u0082\bcE\u0081\u009a\u000b6ü\u0010\u007fÃ_5\u009anø".length();
                  var25 = 16;
                  var34 = -1;
            }

            var35 = var26.substring(++var34, var34 + var25);
            var10001 = 0;
         }
      }
   }

   public void m_6_1775(@NotNull EntityDamageEvent var1) {
      this.fd_7_765 = System.currentTimeMillis();
   }

   @Override
   public void z() {
      long var1 = a ^ 71553728948293L;
      fd_3_766 = this.h()
         .m_6_R2(new Object[0])
         .m_2_R0(new Object[0])
         .getInt(b(1785, 2139411194307966613L ^ var1), d(31770, 1906132719739668083L ^ var1));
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31265;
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
            throw new RuntimeException("me/rerere/matrix/_/4P", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4P" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28711;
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
            throw new RuntimeException("me/rerere/matrix/_/4P", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4P" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15997;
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
            throw new RuntimeException("me/rerere/matrix/_/4P", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4P" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
