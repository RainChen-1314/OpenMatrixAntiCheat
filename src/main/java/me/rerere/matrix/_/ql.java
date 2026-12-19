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
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_1W_90;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

public class ql extends kf {
   private static int fd_9_1625;
   private lb fd_6o_1626;
   private double fd_6i_1627;
   private int fd_6g_1628;
   private int fd_6J_1629;
   private int fd_6x_1630;
   private int fd_6Q_1631;
   private long fd_6A_1632;
   private static boolean fd_6y_1633;
   private static int fd_6f_1634;
   public static boolean name;
   private long fd_6n_1635;
   private long fd_7_1636;
   private int fd_6C_1637;
   private long fd_6e_1638;
   private long fd_6u_1639;
   private int fd_8_1640;
   private Vector fd_6q_1641;
   private long fd_6w_1642;
   private Vector fd_3_1643;
   private static final long a = aq.a(-2055686683046394303L, 1717975126425764054L, MethodHandles.lookup().lookupClass()).a(67947824144671L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   public static boolean m_6_3349(@NotNull Player var0, @NotNull Location var1) {
      World var2 = var0.getWorld();
      long var3 = var2.getNearbyEntities(var1, 4.0, 5.0, 4.0).stream().filter(var0x -> var0x.getType() == C_1W_90.fd_6_274.m_2_827(new Object[0])).count();
      return var3 > 0L;
   }

   public void m_4_R0(Object[] var1) {
      uo var2 = (uo)var1[0];
      this.fd_6o_1626.m_2_R1(new Object[]{var2});
   }

   @Override
   public void z() {
      long var1 = a ^ 72195705948666L;
      fd_9_1625 = this.h().getInt(b(26029, 9076952914482542122L ^ var1), 5);
      fd_6f_1634 = this.h().getInt(b(19989, 8658159455202844062L ^ var1), d(28560, 4840784606625825878L ^ var1));
      fd_6y_1633 = this.h().getBoolean(b(12849, 8437570915012698536L ^ var1), true);
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 70064135588133L;
      long var6 = var4 ^ 47355911200076L;
      if (var1 == Client.ENTITY_ACTION) {
         Action var8 = ((WrapperPlayClientEntityAction)var3).getAction();
         if (var8 == Action.START_FLYING_WITH_ELYTRA) {
            if (rj.height) {
               Bukkit.getScheduler().runTask(Matrix.m_x_R0(), () -> {
                  long var1x = a ^ 110516970472573L;
                  long var3x = var1x ^ 140711155628887L;
                  Bukkit.broadcastMessage(m_5_3354(new Object[]{var3x, this.h().getName()}));
               });
            }

            long var9 = System.currentTimeMillis() - this.fd_6A_1632 < e(6629, 5764789250035382050L ^ var4)
               ? e(16230, 5364074849663078819L ^ var4)
               : e(15614, 1474582860030300730L ^ var4);
            if (nb.x() - this.fd_6u_1639 < var9) {
               this.fd_6n_1635 = nb.x();
               if (rj.height) {
                  Bukkit.getScheduler().runTask(Matrix.m_x_R0(), () -> {
                     long var1x = a ^ 19480965973052L;
                     long var3x = var1x ^ 62012673263619L;
                     Bukkit.broadcastMessage(m_6i_3351(new Object[]{var3x, this.h().getName()}));
                  });
               }
            }

            if (nb.x() - this.fd_6u_1639 < e(30243, 437180592767539435L ^ var4)) {
               if (++this.fd_8_1640 >= 5 && name) {
                  String var10001 = b(8851, 5191305149909037524L ^ var4);
                  long var10002 = System.currentTimeMillis() - this.fd_6u_1639;
                  Object[] var10006 = new Object[]{null, null, this.fd_8_1640};
                  var10006[1] = var6;
                  var10006[0] = var10002;
                  this.h(var10001, m_6A_3358(var10006), 3);
               }
            } else {
               this.fd_8_1640 = Math.max(0, this.fd_8_1640 - 1);
            }

            this.fd_6u_1639 = System.currentTimeMillis();
         }
      }

      if (var1 == Client.PLAYER_BLOCK_PLACEMENT && this.h().m_h_R17().ordinal() >= me.rerere.matrix._.n.depth.ordinal()) {
         this.fd_6g_1628++;
         if (this.fd_6g_1628 > 5) {
            this.fd_6g_1628 = d(26263, 4825683394623278479L ^ var4);
         }
      }

      return false;
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 126993947136334L;
      long var6 = var4 ^ 47043982904502L;
      long var8 = var4 ^ 57226584615223L;
      long var10 = var4 ^ 48611727050891L;
      long var12 = var4 ^ 51620886601384L;
      long var14 = var4 ^ 63105299734743L;
      long var16 = var4 ^ 135388078649266L;
      long var18 = var4 ^ 6042996250059L;
      long var20 = var4 ^ 59953982030645L;
      long var22 = var4 ^ 7060213160292L;
      long var24 = (var4 ^ 90568939530436L) >>> 8;
      int var26 = (int)((var4 ^ 90568939530436L) << 56 >>> 56);
      long var27 = var4 ^ 120058644455991L;
      long var29 = var4 ^ 83977571377380L;
      long var31 = var4 ^ 81939007301840L;
      if (this.fd_6J_1629 > 0) {
         this.fd_6J_1629--;
         var1.setTo(var2);
      } else {
         if (!this.fd_6o_1626.m_6_R5(new Object[0])) {
            uo var33 = uo.m_6_3631(var1.getTo());
            if (this.fd_6o_1626.m_h_R0(var33)) {
               this.fd_6o_1626.x(var33);
               return;
            }
         }

         Player var54 = var1.getPlayer();
         boolean var34 = this.h().y();
         if (var34
            && this.h().m_h_R10().h(var3)
            && rb.r(var3)
            && !ta.z(var3)
            && var3.getBlock().getRelative(BlockFace.DOWN).getType() == Material.AIR
            && this.fd_6C_1637 == 0
            && name) {
            var1.setTo(var2);
            this.h(b(30352, 3533781138434293129L ^ var4), m_6g_3340(new Object[]{var22, km.h(var3.toVector().subtract(var2.toVector()))}), 1);
         }

         boolean var35 = false;
         long var36 = nb.x();
         if (w.x(w.weight)) {
            var35 = var54.isRiptiding();
            if (var35) {
               this.fd_6w_1642 = var36;
            }
         }

         double var38 = var3.getY() - var2.getY();
         if (var34) {
            this.fd_6C_1637++;
         } else {
            this.fd_6C_1637 = d(21705, 3389798696873715640L ^ var4);
         }

         boolean var40 = false;
         boolean var41 = false;
         if (this.fd_7_1636 > 0L) {
            if (nb.x() - this.fd_7_1636 <= e(23775, 6252411743721646718L ^ var4)) {
               var1.setTo(var2);
            } else {
               this.fd_7_1636 = e(9090, 1114181617611380011L ^ var4);
            }
         } else {
            if (!var34 || oa.x(var54)) {
               this.fd_6Q_1631 = d(21705, 3389798696873715640L ^ var4);
            }

            if (this.h().m_h_R10().h(var2)) {
               this.fd_6A_1632 = var36;
            }

            if (var34 && !var35) {
               boolean var42 = m_6_3349(var54, var2);
               if (var42) {
                  this.fd_6e_1638 = var36;
               }

               double var43 = var3.distance(var2);
               double var45 = 0.5 * Math.pow(var43, 2.0);
               double var47 = var45 - this.fd_6i_1627;
               if (this.fd_6C_1637 < 5 && !var42) {
                  double var49 = qb.m_6_3308(var2, var3);
                  double var51 = this.h().m_h_R7().m_z_R1();
                  if (this.fd_6C_1637 > 1) {
                     if (var49 > 0.4 + var51 && var47 > 0.2 && name) {
                        String var10001 = b(11612, 861346442466567794L ^ var4);
                        double var10002 = cj.h(var49);
                        double var10003 = cj.h(var47);
                        int var10004 = this.fd_6C_1637;
                        Object[] var10007 = new Object[]{null, null, null, var14};
                        var10007[2] = var10004;
                        var10007[1] = var10003;
                        var10007[0] = var10002;
                        this.h(var10001, m_6y_3347(var10007), 5);
                        var40 = true;
                        var41 = true;
                     }
                  } else if (this.fd_6C_1637 == 1 && var49 > 0.4 + var51 && var47 > 0.5 && name) {
                     String var62 = b(31574, 1167200249569701952L ^ var4);
                     double var71 = cj.h(var49);
                     Object[] var10006 = new Object[]{null, null, cj.h(var47)};
                     var10006[1] = var31;
                     var10006[0] = var71;
                     this.h(var62, m_9_3350(var10006), 5);
                     var40 = true;
                     var41 = true;
                  }
               }

               if (this.fd_6C_1637 <= 5
                  || !(var43 > 0.5)
                  || !rb.m_7_3388(var54, var24, (byte)var26) && (!var3.getBlock().isLiquid() || !var2.getBlock().isLiquid())
                  || var42
                  || var36 - this.fd_6e_1638 <= e(23775, 6252411743721646718L ^ var4)
                  || var36 - this.h().m_h_R7().m_6_R3(new Object[0]) < e(20767, 9180655016991909821L ^ var4)
                  || var36 - this.fd_6w_1642 <= e(2396, 3955008138229301244L ^ var4)) {
                  this.fd_6x_1630 = d(21705, 3389798696873715640L ^ var4);
               } else if (var47 >= 0.0) {
                  boolean var56 = false;
                  if (w.x(w.weight) && var54.hasPotionEffect(PotionEffectType.DOLPHINS_GRACE)) {
                     var56 = true;
                  }

                  if (!var56 && (++this.fd_6x_1630 > 2 || var47 > 0.6) && this.m_2_R1(new Object[0]) && name) {
                     String var63 = b(1856, 3238471627659054160L ^ var4);
                     double var72 = cj.h(var45);
                     Object[] var86 = new Object[]{null, null, cj.h(var47)};
                     var86[1] = var29;
                     var86[0] = var72;
                     this.h(var63, m_4_R1(var86), 2);
                     var40 = true;
                  }
               } else {
                  this.fd_6x_1630 = d(21705, 3389798696873715640L ^ var4);
               }

               if (this.fd_6C_1637 > 5
                  && !var42
                  && var36 - this.h().m_h_R7().m_6_R3(new Object[0]) >= e(18146, 5162069733131251786L ^ var4)
                  && var36 - this.fd_6w_1642 > e(20767, 9180655016991909821L ^ var4)) {
                  if (qb.m_6_3308(var2, var3) < 0.02 && var38 > 0.43 && var2.getPitch() > -80.0F && this.m_2_R1(new Object[0]) && name) {
                     String var64 = b(23218, 9089085009250996643L ^ var4);
                     String var73 = km.h(var3.toVector().subtract(var2.toVector()));
                     Object[] var87 = new Object[]{null, null, var38};
                     var87[1] = var10;
                     var87[0] = var73;
                     this.h(var64, m_1_3356(var87), 2);
                     var40 = true;
                  }

                  if (var38 == 0.0 && var54.getVelocity().getY() < -1.0 && qb.m_6_3308(var2, var3) > 0.2 && ja.n(var2.getBlock().getType()) && name) {
                     String var65 = b(19066, 4594595618002846017L ^ var4);
                     String var74 = km.h(var3.toVector().subtract(var2.toVector()));
                     Object[] var88 = new Object[]{null, null, cj.h(var38)};
                     var88[1] = var12;
                     var88[0] = var74;
                     this.h(var65, m_0_3355(var88), 2);
                  }
               }

               if (var42) {
                  double var57 = qb.m_6_3308(var2, var3);
                  if (var57 > 2.0 && this.m_2_R1(new Object[0]) && name) {
                     String var66 = b(7325, 3582189391568934831L ^ var4);
                     Object[] var10005 = new Object[]{null, cj.h(var57)};
                     var10005[0] = var8;
                     this.h(var66, m_6C_3344(var10005), 3);
                     var40 = true;
                     if (var57 > 3.0) {
                        var41 = true;
                     }
                  }
               }

               if (!oa.x(var54) && var38 == 0.0 && rb.r(var2) && rb.z(var2) && !rb.h(var2, ja.x())) {
                  this.fd_6Q_1631++;
                  if (this.fd_6Q_1631 > 2 && name) {
                     boolean var58 = w.x(w.salt) && rb.h(var2, Material.SWEET_BERRY_BUSH);
                     if (!var58 && this.m_2_R1(new Object[0])) {
                        String var67 = b(26419, 6934922036180282407L ^ var4);
                        int var75 = this.fd_6Q_1631;
                        Object[] var83 = new Object[]{null, var16};
                        var83[0] = var75;
                        this.h(var67, m_3_3359(var83), 4);
                        var40 = true;
                     }
                  }
               }

               if (rj.height) {
                  Bukkit.broadcastMessage(
                     String.format(b(25277, 1416729949392791947L ^ var4), var54.getName(), var47, var38, var54.getVelocity().getY(), this.fd_6C_1637)
                  );
               }

               if (var47 >= 0.0
                  && var36 - this.fd_6w_1642 > e(28260, 2175735946955937998L ^ var4)
                  && !var42
                  && var36 - this.fd_6e_1638 > e(20767, 9180655016991909821L ^ var4)
                  && var36 - this.h().m_h_R7().m_6_R3(new Object[0]) >= e(20767, 9180655016991909821L ^ var4)
                  && !rb.m_5_3403(var54)) {
                  double var59 = qb.m_6_3308(var2, var3);
                  if (var59 > 3.2 && this.m_2_R1(new Object[0]) && name) {
                     String var68 = b(30075, 4086122602176511583L ^ var4);
                     double var76 = cj.h(var59);
                     int var79 = this.fd_6C_1637;
                     double var81 = cj.h(var38);
                     Object[] var89 = new Object[]{null, null, null, var6};
                     var89[2] = var81;
                     var89[1] = var79;
                     var89[0] = var76;
                     this.h(var68, m_6x_3342(var89), 2);
                     var40 = true;
                     var41 = true;
                     this.fd_7_1636 = nb.x();
                  }

                  if (var38 < 0.0) {
                     double var61 = var47 / -var38;
                     if ((var61 == 0.0 && Math.abs(var38 + 0.072) > 0.001 || var61 > 0.13) && (this.fd_6C_1637 > 5 || var47 > 1.0)) {
                        boolean var53 = false;
                        if (w.x(w.salt) && rb.h(var2, Material.SWEET_BERRY_BUSH)) {
                           var53 = true;
                        }

                        if (!var53 && Math.abs(var38) <= 0.1 && rb.h(var2, ja.x())) {
                           var53 = true;
                        }

                        if (!var53 && w.x(w.offset) && var38 < -0.09 && rb.h(var2, Material.HONEY_BLOCK)) {
                           var53 = true;
                        }

                        if (!var53 && w.x(w.width) && rb.h(var2, Material.POWDER_SNOW)) {
                           var53 = true;
                        }

                        if (!var53 && this.m_2_R1(new Object[0]) && name) {
                           String var70 = b(8149, 3621638013588444415L ^ var4);
                           double var78 = cj.h(var45);
                           double var80 = cj.h(var47);
                           double var85 = cj.h(var38);
                           Object[] var10008 = new Object[]{null, null, null, null, cj.h(var61)};
                           var10008[3] = var85;
                           var10008[2] = var20;
                           var10008[1] = var80;
                           var10008[0] = var78;
                           this.h(var70, m_8_3345(var10008), var61 > 1.0 ? 3 : 1);
                           var40 = true;
                           if (var61 > 1.0 && nb.x() - this.fd_6e_1638 >= e(5252, 2525123123366634031L ^ var4)) {
                              var41 = true;
                           }
                        }
                     }
                  } else if ((this.fd_6C_1637 > 4 || var54.getVelocity().getY() < -0.7 || var36 - this.fd_6n_1635 < e(20767, 9180655016991909821L ^ var4))
                     && !rb.m_8_3407(var2, var18)
                     && (!rb.z(var2) || var59 < 0.25 && var38 > 0.421 || var54.getVelocity().getY() < -1.0)
                     && !rb.h(var2, ja.x())
                     && this.m_2_R1(new Object[0])
                     && name) {
                     boolean var60 = this.h().m_h_R10().h(var2);
                     boolean var52 = this.h().m_h_R10().h(var3);
                     String var69 = b(19618, 4847190562451605381L ^ var4);
                     double var77 = cj.h(var45);
                     double var82 = cj.h(var47);
                     double var84 = cj.h(var38);
                     Object[] var10010 = new Object[]{null, null, null, null, this.fd_6C_1637, km.h(var60, var52), km.h(var54.getVelocity().getY())};
                     var10010[3] = var84;
                     var10010[2] = var82;
                     var10010[1] = var27;
                     var10010[0] = var77;
                     this.h(var69, m_7_3357(var10010), this.fd_6C_1637 <= 4 ? 4 : 2);
                     var40 = true;
                     var41 = true;
                     if (this.fd_6C_1637 <= 4) {
                        this.fd_6J_1629 = d(27911, 6138660487862771312L ^ var4);
                     }
                  }
               }

               this.fd_6i_1627 = var45;
               this.fd_3_1643 = var3.toVector().subtract(var2.toVector());
               this.fd_6q_1641 = var2.getDirection();
            }

            if (var40) {
               int var55 = this.h();
               if (fd_9_1625 != -1 && var55 >= fd_9_1625) {
                  var1.setTo(var2);
               }

               if (fd_6f_1634 != -1 && var55 >= fd_6f_1634) {
                  var54.setGliding(false);
               }

               if (var41 && fd_6y_1633 && fd_9_1625 != -1) {
                  var1.setTo(var2);
                  var54.setGliding(false);
                  this.fd_6i_1627 = 0.0;
               }
            }
         }
      }
   }

   public ql(mk var1) {
      long var2 = a ^ 123190019140094L;
      super(var1);
      this.fd_6g_1628 = d(3333, 5524004690152654533L ^ var2);
      this.fd_6o_1626 = new lb(5);
      this.fd_7_1636 = e(13130, 3017967389754408279L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.delay});
   }

   static {
      long var22 = a ^ 50090278528560L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[48];
      int var29 = 0;
      String var28 = "f¬í°h\u0018ÍðÒý@¥\bP\u009cÅ24\u009eb\u0002á\n¿È°\"$ÑÄ'ÂJé\tn\u0089\u0015|ÒR©\u0093Ìÿ\\\u0091\u001b\u0010b=w¼Ò2½Ì°\f®)6\u0015´Ý\u0010·\u008c\u0091Æ\u0014\\\"û´®¨TP\u008b\u0086\u008a àÓb;\u0012Öß\u000e\u0081P3æ\u0014\fEO¢÷\u0012\u000f=FKG\u0087}1PÝ\u008b¨\u009c8è\u0011\u000eT PWüÞ\u009cÈóÛÎÅj>W´\u00940y\t¾ Û\u0087 g&ã\u009a\u009c2ç\u000e%ô<-ÞZ\u0007»\u009a!L\u000bÜ´·xÜ°¡b(\u0086äÿb:ye\u0097\u0092\u0014Ì`\t³{Éz\u0004¾,4`\u0015ó\u0097\u001aS\u008aÙPªSb±÷Dç\u000b\u001c\u0099 \u0011¤½Æc\b(Oc\u0086mAú\u0085-\u0080åppªÜ3µ\tiËG¿mgÐ\fP\u001aÐ¨ÚÛY¬\u008f{hLG¸Éè0¿\u0090\u0010MÃþ!3óy\u007fÒéÃP\u0005\u0085½2¸¿\u0090AjLiä\u0005|¼¢æm9ç\u000f\u0010ã\u0005º\u0095\u0000}÷Ç¶\u0000\u009d\u008b/ú9Ö+\u001cV\u0019\u0017O xJ\u008dÎ8øÀÝ%8\u008b\\ï aÁÓ_O\u0018ü¯½M7ÿ¤\u0086¯zîZ{\u0080`¶\u008f0ÛT#«©Û\u0092\u008b\u0093\u0083¨\u0081)Ò\u008a\u0001\u009c?\u0001\u0089\u0014©.8Þ\u0014aö*Ï¬ñ:==íÇB\u0097\u000f\u0089\u00ad÷á¶T\tZÏu\u0090¢sà]}\u000b¼i¯=ïÇ\u0097``\u001d\u0086\u0098>c,\u0006 ¤3xÃD\u008c ¤¾ðè\u001a\u0011\u0001Ð:winP¶¤yK\u000b\u0004ÃÆÅ=é@¬@R;àµZ\u0010Û%Úà¨ VÌ\u0005ù\u0002.úm\\º\u0010\u0018õ\u0084¡E\u00ad\u0084\u001b×ZÏïu\u008d\u0013?\u0010ðª\u0004\u008e\u0099jz(.\u0013\u0092@Tçy\u00120\u0007Ì2 l}û\u0010û0Ëö÷s\u0000\u0084(>~óyO·\u001btÙ\t©Fº\u009a·RA\u0000bPL1\u008b&?\u0094µÔ\u0005\u001aY@\u001dx\u001a\u000evCÎ*Áô\u0090]ûØODÏ)\u0007c\u0080ePàæn\u001fò\rh\u0085Q¤¨ê°«\u0089\u00adeÀ²Ü\u009e_\u0017é³òôQ7A\u0093K;M±\u0091\u009a6\u000b£[\u0018Øx°\u000bCX\u0017\"ó@k\u00adú\u0099¡Òû¶YtQ\u0081<=\u00180b8ä\u000b4\u0002\u0007¥J¤å0èÉ\u009bP@(X.¿LsH\u0000O\u008e\u009bXwmºVÐ\b²nn¹Ä½Q@fÁÛ\u0018¨±\u0004\u009e²0u {£\u00120¹ºøÚ\u0010£#\u000bS¸}\u0086\u008e\u007fÆ{á\u0086«\u0085Ñ\u0099ÕF\u0006ò\u001b]W0\u0096¬õãD\u0017 \u0010¢\u0014-\u007f\u0019S@ÍpÞ¼ø\u001dß6À\u0018\u0001¦\u008dx×\u001a\u0089-îJãHH\t\u001d\u0017ª\u001fÅR»½õ²\u0010êZ±^=c\u0016µO.Ò(,Û µ \u0081k\u0003ü\u0014\u00ad?ú«\u0092[£\u008f³\u0091ÖÀ°a×:ê\u0087\u0099\u0011õùaaÓ·\u001c\u0010\u009f\bÛ$!~\u0096\u0099gkÎn\u000f3;U L8ºSÄ\u00870öR¢ÿ°Õ\u0093\rM¿äÜ\u001f[±Ö¤Ñ\u0015³\u001d\u00937\u0099\u008a\u0010åsÖ\u000fõn=\u009fRA@6ßÃËÄ\u0010ãÑ¤NWµtå=\u0000éÜÿ\u00ad\u0099>(\u001d\u0017ú×wWáÿ²ó\u000eTÀ(\u0001©!ÉHÖ¿A\u008aï9@¸T&\u0084ÛùqÔ;ïüB\u0091p k>\u0006Bz\u0005ïy\u0002¢ªW\u0080W<Ýé\u0087\u0085µÚ\u0084&¼L¤t\u0096õ\u001aw?\u0010ýÇRåð\u0017Ø\b\u000fUÔ\u0097*«©C\u0010ËæÕ^}`ô|\u009bsô\u0004\\\u009b ·8¶°Ñ¢½ô\u0004gSÿåó\u0012·HËA\u0016â]Nib\u0011Û\u0084|ØK\u0003\u0080\u0091\u0091aV)\u0091òÿÛ\u009f\u009eÝ#ôÓ\u0097&ð\u0011Ué'QÿÌ\u0010Û\u0091^\u009cô¤ûö\u001bî\tb\u0003YW\u0018@§\u0085¸6Â\u0011\u000e\n©\u00180[i£k\u0092\u001f¬Âx\u001d\f£\u007f«_Y\u0018\u0011\u0085Liý\u001eqy1A\u008aeÜ#\r\u0012L´\u0006\u001bU¡1Õ+B*D\u0082ÃÚ\u0085|\u00007h\u0018¡\u0018Ýÿ\u0095u;°M\u0092áÙvÆÇw\u009d5£\u001b:ò¿ö\u0010\u0083\u0096Ñ0ÚER¼[T?b\u00ad\u0000ß+\u0018\u0082ñ\u001c\u008fD\u001f\u001e\u0099ÝÙ\u0099\u0097(ë\u0099OÊ\u0098t\u000b\râ\u000fº\u0010\u0003\tôà\u008a\u0014¤Xò÷Ü)µ°O\u0092\u0018#_nmü\u000e`úY\u000fÝ\u0007\u00adèÄ\u0093*^\u0084:¬\u008fíè\u0010M\u0005P¿\u00ad±ÜTQµ\u0090\u009f\rJÅJ\u0010þ\u00924 '\u0011°ª\u0004M«\u0012~÷\u000fo\u0018\"\u0094|õ\u001b3\u009e9G,\u0092AÆ[°ç¾ú<>oÂ~ÊP5Ö\u0001¸é$\u000b»FA\u0016\u0093uQü\u0085°>\u0089¹{¡¨\t\u001at¨(ïþn\u008eá«zE¤¥º\u009bë¦!+\u0096*z\u0002\u0005B¹¾Ý\u0088íAÒ\"R`\u009d\u0088\u00966Ú\u0098§¨\u00ad_I4¦1j\u0084¼;®ô eN\u0098\u00140jOH\u0083s®)@¤Q\u0097WA±ð\u0085\u0097ju=4<§õ?Ô^\u0010¹z\u0019\u0013\u0089wðÓ\u008bï°Oz«0É\u0010×ø?\u0012¾ÝA¬±Ú,ílE8¢";
      int var30 = "f¬í°h\u0018ÍðÒý@¥\bP\u009cÅ24\u009eb\u0002á\n¿È°\"$ÑÄ'ÂJé\tn\u0089\u0015|ÒR©\u0093Ìÿ\\\u0091\u001b\u0010b=w¼Ò2½Ì°\f®)6\u0015´Ý\u0010·\u008c\u0091Æ\u0014\\\"û´®¨TP\u008b\u0086\u008a àÓb;\u0012Öß\u000e\u0081P3æ\u0014\fEO¢÷\u0012\u000f=FKG\u0087}1PÝ\u008b¨\u009c8è\u0011\u000eT PWüÞ\u009cÈóÛÎÅj>W´\u00940y\t¾ Û\u0087 g&ã\u009a\u009c2ç\u000e%ô<-ÞZ\u0007»\u009a!L\u000bÜ´·xÜ°¡b(\u0086äÿb:ye\u0097\u0092\u0014Ì`\t³{Éz\u0004¾,4`\u0015ó\u0097\u001aS\u008aÙPªSb±÷Dç\u000b\u001c\u0099 \u0011¤½Æc\b(Oc\u0086mAú\u0085-\u0080åppªÜ3µ\tiËG¿mgÐ\fP\u001aÐ¨ÚÛY¬\u008f{hLG¸Éè0¿\u0090\u0010MÃþ!3óy\u007fÒéÃP\u0005\u0085½2¸¿\u0090AjLiä\u0005|¼¢æm9ç\u000f\u0010ã\u0005º\u0095\u0000}÷Ç¶\u0000\u009d\u008b/ú9Ö+\u001cV\u0019\u0017O xJ\u008dÎ8øÀÝ%8\u008b\\ï aÁÓ_O\u0018ü¯½M7ÿ¤\u0086¯zîZ{\u0080`¶\u008f0ÛT#«©Û\u0092\u008b\u0093\u0083¨\u0081)Ò\u008a\u0001\u009c?\u0001\u0089\u0014©.8Þ\u0014aö*Ï¬ñ:==íÇB\u0097\u000f\u0089\u00ad÷á¶T\tZÏu\u0090¢sà]}\u000b¼i¯=ïÇ\u0097``\u001d\u0086\u0098>c,\u0006 ¤3xÃD\u008c ¤¾ðè\u001a\u0011\u0001Ð:winP¶¤yK\u000b\u0004ÃÆÅ=é@¬@R;àµZ\u0010Û%Úà¨ VÌ\u0005ù\u0002.úm\\º\u0010\u0018õ\u0084¡E\u00ad\u0084\u001b×ZÏïu\u008d\u0013?\u0010ðª\u0004\u008e\u0099jz(.\u0013\u0092@Tçy\u00120\u0007Ì2 l}û\u0010û0Ëö÷s\u0000\u0084(>~óyO·\u001btÙ\t©Fº\u009a·RA\u0000bPL1\u008b&?\u0094µÔ\u0005\u001aY@\u001dx\u001a\u000evCÎ*Áô\u0090]ûØODÏ)\u0007c\u0080ePàæn\u001fò\rh\u0085Q¤¨ê°«\u0089\u00adeÀ²Ü\u009e_\u0017é³òôQ7A\u0093K;M±\u0091\u009a6\u000b£[\u0018Øx°\u000bCX\u0017\"ó@k\u00adú\u0099¡Òû¶YtQ\u0081<=\u00180b8ä\u000b4\u0002\u0007¥J¤å0èÉ\u009bP@(X.¿LsH\u0000O\u008e\u009bXwmºVÐ\b²nn¹Ä½Q@fÁÛ\u0018¨±\u0004\u009e²0u {£\u00120¹ºøÚ\u0010£#\u000bS¸}\u0086\u008e\u007fÆ{á\u0086«\u0085Ñ\u0099ÕF\u0006ò\u001b]W0\u0096¬õãD\u0017 \u0010¢\u0014-\u007f\u0019S@ÍpÞ¼ø\u001dß6À\u0018\u0001¦\u008dx×\u001a\u0089-îJãHH\t\u001d\u0017ª\u001fÅR»½õ²\u0010êZ±^=c\u0016µO.Ò(,Û µ \u0081k\u0003ü\u0014\u00ad?ú«\u0092[£\u008f³\u0091ÖÀ°a×:ê\u0087\u0099\u0011õùaaÓ·\u001c\u0010\u009f\bÛ$!~\u0096\u0099gkÎn\u000f3;U L8ºSÄ\u00870öR¢ÿ°Õ\u0093\rM¿äÜ\u001f[±Ö¤Ñ\u0015³\u001d\u00937\u0099\u008a\u0010åsÖ\u000fõn=\u009fRA@6ßÃËÄ\u0010ãÑ¤NWµtå=\u0000éÜÿ\u00ad\u0099>(\u001d\u0017ú×wWáÿ²ó\u000eTÀ(\u0001©!ÉHÖ¿A\u008aï9@¸T&\u0084ÛùqÔ;ïüB\u0091p k>\u0006Bz\u0005ïy\u0002¢ªW\u0080W<Ýé\u0087\u0085µÚ\u0084&¼L¤t\u0096õ\u001aw?\u0010ýÇRåð\u0017Ø\b\u000fUÔ\u0097*«©C\u0010ËæÕ^}`ô|\u009bsô\u0004\\\u009b ·8¶°Ñ¢½ô\u0004gSÿåó\u0012·HËA\u0016â]Nib\u0011Û\u0084|ØK\u0003\u0080\u0091\u0091aV)\u0091òÿÛ\u009f\u009eÝ#ôÓ\u0097&ð\u0011Ué'QÿÌ\u0010Û\u0091^\u009cô¤ûö\u001bî\tb\u0003YW\u0018@§\u0085¸6Â\u0011\u000e\n©\u00180[i£k\u0092\u001f¬Âx\u001d\f£\u007f«_Y\u0018\u0011\u0085Liý\u001eqy1A\u008aeÜ#\r\u0012L´\u0006\u001bU¡1Õ+B*D\u0082ÃÚ\u0085|\u00007h\u0018¡\u0018Ýÿ\u0095u;°M\u0092áÙvÆÇw\u009d5£\u001b:ò¿ö\u0010\u0083\u0096Ñ0ÚER¼[T?b\u00ad\u0000ß+\u0018\u0082ñ\u001c\u008fD\u001f\u001e\u0099ÝÙ\u0099\u0097(ë\u0099OÊ\u0098t\u000b\râ\u000fº\u0010\u0003\tôà\u008a\u0014¤Xò÷Ü)µ°O\u0092\u0018#_nmü\u000e`úY\u000fÝ\u0007\u00adèÄ\u0093*^\u0084:¬\u008fíè\u0010M\u0005P¿\u00ad±ÜTQµ\u0090\u009f\rJÅJ\u0010þ\u00924 '\u0011°ª\u0004M«\u0012~÷\u000fo\u0018\"\u0094|õ\u001b3\u009e9G,\u0092AÆ[°ç¾ú<>oÂ~ÊP5Ö\u0001¸é$\u000b»FA\u0016\u0093uQü\u0085°>\u0089¹{¡¨\t\u001at¨(ïþn\u008eá«zE¤¥º\u009bë¦!+\u0096*z\u0002\u0005B¹¾Ý\u0088íAÒ\"R`\u009d\u0088\u00966Ú\u0098§¨\u00ad_I4¦1j\u0084¼;®ô eN\u0098\u00140jOH\u0083s®)@¤Q\u0097WA±ð\u0085\u0097ju=4<§õ?Ô^\u0010¹z\u0019\u0013\u0089wðÓ\u008bï°Oz«0É\u0010×ø?\u0012¾ÝA¬±Ú,ílE8¢"
         .length();
      char var27 = '0';
      int var36 = -1;

      label81:
      while (true) {
         String var37 = var28.substring(++var36, var36 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var37.getBytes("ISO-8859-1"));
            String var53 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var53;
                  if ((var36 += var27) >= var30) {
                     f = var31;
                     g = new String[48];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[5];
                     int var14 = 0;
                     String var15 = "b\u0010üð\\¶*7l\u0094ø§3\u009e\u001aKÒ\u0013¾L6 É\u0089";
                     int var16 = "b\u0010üð\\¶*7l\u0094ø§3\u009e\u001aKÒ\u0013¾L6 É\u0089".length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var57 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var19 = var57;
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
                           long var68 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var63) {
                              case 0:
                                 var40[var10001] = var68;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[5];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[12];
                                    int var3 = 0;
                                    String var4 = "×Æv@\u0011V\u0087¬\tYAw·\u00ad\u0001°\u0010^\u009b\u0090×úÈ\u008aC¸x]7`[a\u0000ã¬\u0092\u008f¦ñ\u008aÙú¤\u0015\u00ad|=\u0017?,R\u0096\u0080\u0002ºPÞÿ¡6ð\u0005ÊFx\u008e\na[WïÇ¼ô\f Ö:F\u009f";
                                    int var5 = "×Æv@\u0011V\u0087¬\tYAw·\u00ad\u0001°\u0010^\u009b\u0090×úÈ\u008aC¸x]7`[a\u0000ã¬\u0092\u008f¦ñ\u008aÙú¤\u0015\u00ad|=\u0017?,R\u0096\u0080\u0002ºPÞÿ¡6ð\u0005ÊFx\u008e\na[WïÇ¼ô\f Ö:F\u009f"
                                       .length();
                                    byte var2 = 0;

                                    label47:
                                    while (true) {
                                       int var49 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var49, var2).getBytes("ISO-8859-1");
                                       long[] var42 = var6;
                                       var49 = var3++;
                                       long var60 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var66 = -1;

                                       while (true) {
                                          long var8 = var60;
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
                                          var68 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var66) {
                                             case 0:
                                                var42[var49] = var68;
                                                if (var2 >= var5) {
                                                   p = var6;
                                                   q = new Long[12];
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "\u0016O¯P¤»s\r7ks\u0094½]m\u008a";
                                                var5 = "\u0016O¯P¤»s\r7ks\u0094½]m\u008a".length();
                                                var2 = 0;
                                          }

                                          byte var51 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var51, var2).getBytes("ISO-8859-1");
                                          var42 = var6;
                                          var49 = var3++;
                                          var60 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var40[var10001] = var68;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "\u009c]ª¡)à£Þ\u00054\u001c.jÍ^ ";
                                 var16 = "\u009c]ª¡)à£Þ\u00054\u001c.jÍ^ ".length();
                                 var13 = 0;
                           }

                           byte var48 = var13;
                           var13 += 8;
                           var18 = var15.substring(var48, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var57 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var36);
                  break;
               default:
                  var31[var29++] = var53;
                  if ((var36 += var27) < var30) {
                     var27 = var28.charAt(var36);
                     continue label81;
                  }

                  var28 = "F«\u0000ðh¤-\fQ\u0005ë\u0007¸Ee\u000eÂ{¥\u009eZY\t !NÕ\u0094{!Ëû\u0010îµ\u0084_d~\u0097D·\u008d*ÖAÄQ\u001aÊxú\t-1±ÂvL-XÞ43\u0010\u008a\u008e_V0BnM£>Tmn)k·";
                  var30 = "F«\u0000ðh¤-\fQ\u0005ë\u0007¸Ee\u000eÂ{¥\u009eZY\t !NÕ\u0094{!Ëû\u0010îµ\u0084_d~\u0097D·\u008d*ÖAÄQ\u001aÊxú\t-1±ÂvL-XÞ43\u0010\u008a\u008e_V0BnM£>Tmn)k·"
                     .length();
                  var27 = '@';
                  var36 = -1;
            }

            var37 = var28.substring(++var36, var36 + var27);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22979;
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
            throw new RuntimeException("me/rerere/matrix/_/ql", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ql" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24969;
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
            throw new RuntimeException("me/rerere/matrix/_/ql", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/ql" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25682;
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
            throw new RuntimeException("me/rerere/matrix/_/ql", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/ql" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
