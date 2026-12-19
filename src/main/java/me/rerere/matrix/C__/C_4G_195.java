package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.bb;
import me.rerere.matrix._.cj;
import me.rerere.matrix._.ja;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.qb;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.ub;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.Camel;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Nautilus;
import org.bukkit.entity.Player;
import org.bukkit.entity.Vehicle;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerVelocityEvent;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionEffectType;

public class C_4G_195 extends kf {
   private long fd_3_729;
   private double fd_6y_730;
   private static boolean fd_8_731;
   private static int fd_6x_732;
   private long fd_7_733;
   private long fd_9_734;
   private boolean fd_6C_735;
   private int fd_6g_736;
   private static int fd_6i_737;
   private static final long a = aq.a(7593496278305470312L, 2068486380720289120L, MethodHandles.lookup().lookupClass()).a(212138167112623L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   public void m_6_1723(@NotNull PlayerVelocityEvent var1) {
      if (var1.getVelocity().getX() != 0.0 || var1.getVelocity().getZ() != 0.0) {
         this.fd_7_733 = System.currentTimeMillis();
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 74151303516723L;
      fd_8_731 = this.h().m_6_R2(new Object[0]).m_2_R0(new Object[0]).getBoolean(b(30730, 245574186364831485L ^ var1), true);
      fd_6x_732 = this.h().getInt(b(3070, 1155882905612514564L ^ var1), 3);
   }

   public C_4G_195(mk var1) {
      long var2 = a ^ 109482173185050L;
      super(var1);
      this.fd_6C_735 = (boolean)d(3328, 3217113310214920348L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.depth});
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 124631233645191L;
      long var6 = var4 ^ 51152633365989L;
      long var8 = var4 ^ 58515689606814L;
      long var10 = var4 ^ 122893282076237L;
      long var12 = var4 ^ 67854480737103L;
      long var14 = var4 ^ 6719571157916L;
      long var16 = var4 ^ 57281170863504L;
      long var18 = var4 ^ 14769695948283L;
      long var20 = var4 ^ 16196351894143L;
      long var22 = var4 ^ 135684782220917L;
      long var24 = var4 ^ 79723233709472L;
      long var26 = var4 ^ 36806950602667L;
      long var28 = var4 ^ 69934827673839L;
      long var30 = var4 ^ 29483928983415L;
      long var32 = var4 ^ 6042996250059L;
      long var34 = var4 ^ 137868373392624L;
      long var36 = var4 ^ 97343290284516L;
      long var38 = var4 ^ 7341195276805L;
      long var40 = var4 ^ 77986257224331L;
      Player var42 = var1.getPlayer();
      if (fd_8_731) {
         if (this.fd_6C_735) {
            this.fd_6C_735 = (boolean)d(30533, 2579268003169702979L ^ var4);
         } else {
            if (var42.isInsideVehicle()) {
               if (!(var42.getVehicle() instanceof Vehicle)) {
                  return;
               }

               if (!oa.m_6_3245(var42, (Vehicle)var42.getVehicle())) {
                  return;
               }

               this.fd_6g_736++;
               if (this.fd_6g_736 > d(29409, 969050498475495907L ^ var4)) {
                  this.fd_6g_736 = d(27062, 6084425604322658995L ^ var4);
               }

               double var43 = qb.m_6_3308(var2, var3);
               double var45 = var3.getY() - var2.getY();
               if (rb.m_0_3404(new Object[]{var42.getVehicle().getType()})
                  && var43 > this.fd_6y_730 + 0.2
                  && nb.x() - this.h().m_h_R7().m_6_R3(new Object[0]) > e(1368, 4352826347041998803L ^ var4)
                  && !rb.m_2_R1(var2)) {
                  String var10001 = b(32285, 8875783252099127373L ^ var4);
                  double var10002 = cj.h(var43 - this.fd_6y_730);
                  Object[] var10005 = new Object[]{null, var24};
                  var10005[0] = var10002;
                  this.h(var10001, m_6g_1737(var10005), 2);
                  if (fd_6x_732 > 0) {
                     var1.setTo(var2);
                  }
               }

               if (this.fd_6g_736 > 1 && System.currentTimeMillis() - this.fd_7_733 > e(29814, 1231529717684451066L ^ var4)) {
                  Vehicle var47 = (Vehicle)var42.getVehicle();
                  EntityType var48 = var47.getType();
                  boolean var49 = false;
                  double var50 = this.h().m_h_R7().m_z_R1();
                  boolean var52 = false;
                  if (rb.m_0_3404(new Object[]{var48})) {
                     var52 = true;
                     Block var53 = var2.getBlock().getRelative(BlockFace.DOWN);
                     if (rb.m_0_3408(var2)) {
                        double var66 = w.x(w.weight) ? (rb.m_4_3380(var42) ? 0.75 : 0.0) : 0.0;
                        if (var43 > 2.9 + var66) {
                           String var73 = b(17965, 515052556050718817L ^ var4);
                           double var87 = cj.h(var43);
                           Object[] var10006 = new Object[]{null, null, cj.h(var66)};
                           var10006[1] = var10;
                           var10006[0] = var87;
                           this.h(var73, m_5_1724(var10006), 1);
                           var49 = true;
                        }

                        this.fd_9_734 = System.currentTimeMillis();
                     } else {
                        if (var53.isLiquid() && System.currentTimeMillis() - this.fd_9_734 > e(8980, 5945042574878859674L ^ var4)) {
                           double var54 = 0.5;
                           if (System.currentTimeMillis() - this.fd_3_729 < e(6867, 7573676156818774107L ^ var4)) {
                              var54 += 0.5;
                           }

                           if (rb.q(var2)) {
                              var54 += 0.5;
                              this.fd_3_729 = System.currentTimeMillis();
                           }

                           if (var43 > var54) {
                              String var71 = b(6603, 5997896074174087043L ^ var4);
                              Object[] var91 = new Object[]{null, var36};
                              var91[0] = var43;
                              this.h(var71, m_6i_1728(var91), 1);
                              var49 = true;
                           }
                        }

                        if (!var53.isLiquid()
                           && var43 > 0.39 + var50
                           && var53.getType() != Material.AIR
                           && var53.getType().isSolid()
                           && var2.getBlock().getType() == Material.AIR
                           && System.currentTimeMillis() - this.fd_9_734 > e(8980, 5945042574878859674L ^ var4)) {
                           boolean var65 = false;

                           for (BlockFace var58 : rb.fd_1_1652) {
                              if (var53.getRelative(var58).isLiquid()) {
                                 var65 = true;
                              }
                           }

                           if (rb.m_8_3407(var2, var32) || rb.m_2_R1(var2)) {
                              var65 = true;
                           }

                           if (System.currentTimeMillis() - this.fd_3_729 < e(9791, 3785696180775707830L ^ var4)) {
                              var65 = true;
                           }

                           if (System.currentTimeMillis() - this.fd_9_734 < e(29634, 1796687146176983373L ^ var4)) {
                              var65 = true;
                           }

                           if (!var65) {
                              var49 = true;
                              String var72 = b(6603, 5997896074174087043L ^ var4);
                              Object[] var92 = new Object[]{null, var43};
                              var92[0] = var18;
                              this.h(var72, m_6n_1722(var92), 1);
                           }
                        }
                     }

                     if (var43 > 3.7) {
                        String var74 = b(6603, 5997896074174087043L ^ var4);
                        Object[] var93 = new Object[]{null, var43};
                        var93[0] = var6;
                        this.h(var74, m_9_1727(var93), d(31032, 2237897893145123388L ^ var4));
                        var42.leaveVehicle();
                        var49 = true;
                     }
                  }

                  if (var48 == EntityType.HORSE || var48 == EntityType.ZOMBIE_HORSE || var48 == EntityType.SKELETON_HORSE) {
                     var52 = true;
                     double var61 = Objects.requireNonNull(((AbstractHorse)var47).getAttribute(bb.radius.m_1_2526(new Object[0]))).getValue();
                     double var68 = var61 / 0.196;
                     InventoryHolder var69 = (InventoryHolder)var47;
                     Inventory var70 = var69.getInventory();
                     if ((var70.getItem(0) == null || var70.getItem(0).getType() == Material.AIR)
                        && var43 > 0.33 + (((AbstractHorse)var47).isLeashed() ? 1.0 : 0.0)) {
                        String var75 = b(11530, 8560584003056143189L ^ var4);
                        double var88 = cj.h(var43);
                        Object[] var94 = new Object[]{null, var20};
                        var94[0] = var88;
                        this.h(var75, m_1_1731(var94), 1);
                        var49 = true;
                     }

                     double var59 = 0.8 * var68
                        + (var3.getY() > var2.getY() + 0.25 ? 0.4 : 0.0)
                        + (this.fd_6g_736 <= d(17882, 3479786532529841881L ^ var4) && this.fd_6g_736 != 1 ? 0.0 : this.h().m_h_R7().m_z_R1())
                        + ub.m_6_3576(var47.getVelocity());
                     if (rb.m_3_3387(var2) && !rb.z(var2) && !var47.isOnGround()) {
                        var59 /= var48 == EntityType.HORSE ? 3.0 : 2.3;
                     }

                     if (var43 > var59) {
                        String var76 = b(6603, 5997896074174087043L ^ var4);
                        double var89 = cj.h(var43);
                        Object[] var104 = new Object[]{null, null, cj.h(var59)};
                        var104[1] = var30;
                        var104[0] = var89;
                        this.h(var76, m_6f_1734(var104), 1);
                        var49 = true;
                     }
                  }

                  if (w.x(w.pitch) && var48 == EntityType.DONKEY) {
                     var52 = true;
                     InventoryHolder var62 = (InventoryHolder)var47;
                     Inventory var67 = var62.getInventory();
                     if ((var67.getItem(0) == null || var67.getItem(0).getType() == Material.AIR)
                        && var43 > 0.33 + (((AbstractHorse)var47).isLeashed() ? 1.0 : 0.0)) {
                        String var77 = b(25983, 2313533016311055142L ^ var4);
                        double var90 = cj.h(var43);
                        Object[] var95 = new Object[]{null, var34};
                        var95[0] = var90;
                        this.h(var77, m_6A_1718(var95), 1);
                        var49 = true;
                     }

                     if (var3.getY() == var2.getY() && var43 > 0.8 && !((LivingEntity)var47).hasPotionEffect(PotionEffectType.SPEED)) {
                        String var78 = b(6603, 5997896074174087043L ^ var4);
                        Object[] var96 = new Object[]{null, var43};
                        var96[0] = var12;
                        this.h(var78, m_6x_1721(var96), 1);
                        var49 = true;
                     }
                  }

                  if (var48 == EntityType.PIG) {
                     var52 = true;
                     PlayerInventory var63 = var42.getInventory();
                     if (var63.getItemInMainHand().getType() != ja.fd_2_1426
                        && var63.getItemInOffHand().getType() != ja.fd_2_1426
                        && ja.fd_2_1426 != null
                        && var43 > 0.3
                        && !((LivingEntity)var47).hasPotionEffect(PotionEffectType.SPEED)) {
                        String var79 = b(6603, 5997896074174087043L ^ var4);
                        Object[] var97 = new Object[]{null, var16};
                        var97[0] = var43;
                        this.h(var79, m_8_1732(var97), 1);
                        var49 = true;
                     }

                     if (var3.getY() == var2.getY() && var43 > 0.5 && !((LivingEntity)var47).hasPotionEffect(PotionEffectType.SPEED)) {
                        String var80 = b(6603, 5997896074174087043L ^ var4);
                        Object[] var98 = new Object[]{null, var43};
                        var98[0] = var8;
                        this.h(var80, m_0_1730(var98), 1);
                        var49 = true;
                     }
                  }

                  if (w.x(w.threadCount) && var48 == EntityType.STRIDER) {
                     var52 = true;
                     if (var43 > 0.45 + this.h().m_h_R7().m_z_R1()) {
                        String var81 = b(6603, 5997896074174087043L ^ var4);
                        Object[] var99 = new Object[]{null, var22};
                        var99[0] = var43;
                        this.h(var81, m_6C_1719(var99), 1);
                        var49 = true;
                     }
                  }

                  if (w.x(w.pitch) && var47 instanceof Llama) {
                     var52 = true;
                     if (var43 > 0.4) {
                        String var82 = b(6603, 5997896074174087043L ^ var4);
                        Object[] var100 = new Object[]{null, var26};
                        var100[0] = var43;
                        this.h(var82, m_7_1736(var100), 1);
                        var49 = true;
                        var42.leaveVehicle();
                     }
                  }

                  if (w.x(w.interval) && var47 instanceof Camel) {
                     var52 = true;
                     if (var43 > 2.35) {
                        String var83 = b(6603, 5997896074174087043L ^ var4);
                        Object[] var101 = new Object[]{null, var43};
                        var101[0] = var28;
                        this.h(var83, m_6y_1720(var101), 1);
                        var49 = true;
                        var42.leaveVehicle();
                     }
                  }

                  if (w.x(w.color) && var47 instanceof Nautilus) {
                     var52 = true;
                     if (var43 > 1.55) {
                        String var84 = b(6603, 5997896074174087043L ^ var4);
                        Object[] var102 = new Object[]{null, var43};
                        var102[0] = var38;
                        this.h(var84, m_4_1733(var102), 1);
                        var49 = true;
                        var42.leaveVehicle();
                     }
                  }

                  if (!var52 && var43 > 1.0) {
                     var49 = true;
                     String var85 = b(6603, 5997896074174087043L ^ var4);
                     Object[] var105 = new Object[]{null, var47.getType().name().toLowerCase(), var43};
                     var105[0] = var14;
                     this.h(var85, m_3_1725(var105), 1);
                  }

                  if (var45 >= 1.95 && !rb.e(var2) && nb.x() - this.h().m_h_R7().m_6_R3(new Object[0]) >= e(298, 234520498211505056L ^ var4)) {
                     String var86 = b(6603, 5997896074174087043L ^ var4);
                     Object[] var103 = new Object[]{null, var45};
                     var103[0] = var40;
                     this.h(var86, m_6J_1726(var103), 5);
                     var49 = true;
                     var42.leaveVehicle();
                     var1.setTo(var2);
                  }

                  if (var49) {
                     int var64 = this.h();
                     if (fd_6x_732 != -1 && var64 >= fd_6x_732) {
                        var1.setTo(var2);
                     }
                  }
               }

               this.fd_6y_730 = var43;
            } else {
               this.fd_6g_736 = d(3328, 3217093273494023681L ^ var4);
            }
         }
      }
   }

   public void m_6_1729(@NotNull VehicleEnterEvent var1, long var2) {
      this.fd_6C_735 = (boolean)d(24764, 4835668702839963932L ^ var2);
   }

   public void m_0_1735(@NotNull EntityDamageByEntityEvent var1) {
      if (!var1.getDamager().getUniqueId().equals(this.h().getUniqueId())) {
         this.fd_7_733 = System.currentTimeMillis();
      }
   }

   public static void m_6_1738(int var0) {
      fd_6i_737 = var0;
   }

   public static int m_2_1739() {
      return fd_6i_737;
   }

   public static int m_6_1740() {
      int var0 = m_2_1739();

      try {
         return var0 == 0 ? 58 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var22 = a ^ 54192046984943L;
      m_6_1738(0);
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[26];
      int var29 = 0;
      String var28 = "\u0005N`ñ\u0089¼~\u001fªÚl¯¶*\u0087i4T\u0012){Û×\u0083\u0019 \\TåÇöCi\u008d C\u009dc\u0096RÐú2$è\u0013\u0081\u0089ó¡«\u0006\u0086¸c\ftaÃ¸Ó\u0091\u0019ÆgÿGL\u0081±°\u009a>I\u0092\u001a³7/<H ÄÃäGïdî\u0096i+dcÏ\bF\u0091\u001fåÔÅ\u0088Ü>ùOÈñ!\u001c\u007f{ñj].§\u008a?Á\u00170{³_ã©3¬\u0012o\u001bÌb\u0003)*º©F½è£\u0012\u0016\u008e±ß~~Â\\XM(pJ-a²ý\u001aÙG%ª<Dôì¨áI\u007f\u0010îÔxß;¶\u0002{nJlûf4Q½a~ÂL\u0018Z¯µS\u0014\u0086¬ÈêÆ\u000b/øåð\u00824û´QÂ\u001a»\u0087,1Z£TKU*o\u0098s\u008e\fê¶%\u009f\nÆ\u001c>\u0018Æ\u0007\u0017{I\u0013$.Ñ\u0013\u00820\u001e\u0013\u0006Î¹\u0090r\u009eìiàsXJ][G¥LiâZJ.H¼\u000b\u0095=[T\u009f\r\u009b\u0083±°y¨£\u0004\u001en>·êßÑÕÙ\u008a\u0082ÇqEÁ\u0096\u0010øQ=\u0017ÓÌ\u0012\u001fTñÛ\u0000!Ñè«8\u0086Gy\u001cÉ\u0086\u0017ÝÍ\u0002è\u008b\u0096Wx\u001a\u0002w\u0086Ô\u008eµ$¾Á4\u0018!9±\u009e%?sQQý[û;¦íÄºy\u0001ÀZ\u0010bç@v¡\u0099JEès2¿ò>¥Ýïº\u0000\u0083\u009c \u0085X\tNó\u009d³\u0001\u0014o}åH±Î©ç5àh\u000ezlÑir_3gIn\u009eî\u0093[\bq-\u009d\u0001è®\u0092J}Hj\u001d§|¹À'¾ZíZ\u0082\u0093Z\t¬\u001dVì\u0091ä\u0003\u0099\u009aÖ ÃN\u0093\fC\u0019µ\u0092\u0092\u001cX\u0087Âz\u00049\u009dÅýµìJríöÞS\u0004á\f®Rs\u0081\u009a$ O\u0091L\u0004Â¥)+è(¿\u0081\u001bÔ¯sb&5`ÓÈCeAA\u0097¿ú.Rþ\u0082À6.\u0012í¥ùÐô\nDL~(\u0014\u0014£\u0018* ÜF\u0014þõ\u0082O\u0006&\u0004Ö6\u009e\u008b}B¬¼õoÍ¨ ?§1Êê²\u00033xc4\u0082ªÓËÁ±\u001fàï¹j\u0002\u0011ý?CaIN\u0001ç0|\u008d÷d\u009b (\u0002=f\tÔ\u0083\u0086®Ö\u008f:\\¶Ä\u0093ÿ¹ó¼\u0082XpD9\u009d\u0081(§x\rVyÀ\u009a\u0014Ö@\u000e\u001fª\u0007H+Ñz\u008bé¶\u0011ìÐBGyO\u0080C÷õW¯T\u008f\u009fW\u0018\u0087\u000eÁ¼¤Ý|\u0018\u0098òÚQ\tFlØeí\u0002|ñ\u0010åË\u0001RZ3Õý4\u008d\u0084\\Aÿ\u009boÎ(úu!R\u008eªA^@\u009f\u008aMÞ)Oév}´ÿQ\u0080næò{¤\\*\u000f6ýýn^H\u0004\u008e'Ó©Õ½KV®Ám\u0003Wãv>\u008bÿú\u0004¢Ë9\u009eù\u0081[_³e1Í\u0015]°ÅP\u0090r\u0005\u0092\u008f=s_ó¦á\u0098Ø0\u0012Ð·0¬wHí¨÷5¦\n\u0010à¹\u001a\u008e;¶\u0088\u0081\u007fÒñ¾Kk\u0097e\u0002\u008eêd1«|Þ\u0019=\u0086;\f\u0097\u001d[.êDÄÕ\u0080ü24×\u0013L\u009cõ¦7\u009d\u0017µ\u001bX\u0096q\u001973Iº\u0091\u009b¼\\ù\u001d*&\u000bÚ¼1\u001d&c?o]Ñ;ÓÔm¨\u0098cÒ²E¹>eÏD®lþ\u00935ãÈ§NK§\u0082®¤\u001cTxXÖ)G\u00adâ\u009dº¤Ð\u001cm\u0017à±h+Ü\u001bOfÿo2%¼lË\u0094FH\u0014É\u00160ò\u0013ó¸µJ\u000b6\u000bØî°¡àÓä`\u009fêñM\u007fcX#Yªa\u0016M÷p\u001321\u00852çWlw¹\u0002R¾Å\u0012ýxïtÒ&\u009a«zÊë&\u001f\u008a\"wÝÀ+»eX§~àà&3Oÿþ»óA\u008f\u001ehCÎÙyWÖæìqu\u0097Ê\u0006kß\u0081_1\u009f\u009bÜü\u0000cÓh²k\u001eÀ¶·¹\u000e\u001fd\u0094+(|\u008ai!Ë÷\u0080\u0084\u0002ffÂ»ôUhiý\u008a=û(!}¶ñLÎ¨±\u0014ôûR ¹\u0086\u008f×-\u0019WYnî\u009aÚ\u0080x©n*\u009b@$Eá\u0005HûÅñ`ÿ\u001bî\u0088\u0010PsÆÅ)\u007f`óþ\u0081\u009eîÆµ |(v\u009c¤\u0019 \u001eaçª²6\"Ü\u0012\u009d X¾lðÐ\u0099\u0014²\u0087>x[9¾xÔÍ\u000fl±ô&Az@\u0093\u007f\u00adû\u0095XþI\u008ag\u0096sÔ#E\u001d(®ãé\u0083\u009cÇä\u00adj\u009e_T-Í\u0081Â{»\u0084+hë\u0095³Æ8¼\u008eþe\u008cM2m\u00adwqy¬ºÂä¼.÷Ñ¦ ¼oúy\u0097åÅõÅ\bV_Ù\u0094g\u009b>P\u009bZ\twC\u0086º\u0000\u0007$=¥ÅËX\u0015¼Ñ çªÓ@î]\u0011²\r¬8öuN%\u0017\u0010\u00ad\u0096\u0011!\u0016\u000eÄäùÜ¢U½b¼o\u0095öîr\u008fÿÍ\u009b¬k<\u0014\u008eÞÌÜ\tV(Zê`8'\u0099¼\u0016H&\u0095iÇk¡¥\u001e¤\u0007çqe\u00074«9\u008aëVSúá";
      int var30 = "\u0005N`ñ\u0089¼~\u001fªÚl¯¶*\u0087i4T\u0012){Û×\u0083\u0019 \\TåÇöCi\u008d C\u009dc\u0096RÐú2$è\u0013\u0081\u0089ó¡«\u0006\u0086¸c\ftaÃ¸Ó\u0091\u0019ÆgÿGL\u0081±°\u009a>I\u0092\u001a³7/<H ÄÃäGïdî\u0096i+dcÏ\bF\u0091\u001fåÔÅ\u0088Ü>ùOÈñ!\u001c\u007f{ñj].§\u008a?Á\u00170{³_ã©3¬\u0012o\u001bÌb\u0003)*º©F½è£\u0012\u0016\u008e±ß~~Â\\XM(pJ-a²ý\u001aÙG%ª<Dôì¨áI\u007f\u0010îÔxß;¶\u0002{nJlûf4Q½a~ÂL\u0018Z¯µS\u0014\u0086¬ÈêÆ\u000b/øåð\u00824û´QÂ\u001a»\u0087,1Z£TKU*o\u0098s\u008e\fê¶%\u009f\nÆ\u001c>\u0018Æ\u0007\u0017{I\u0013$.Ñ\u0013\u00820\u001e\u0013\u0006Î¹\u0090r\u009eìiàsXJ][G¥LiâZJ.H¼\u000b\u0095=[T\u009f\r\u009b\u0083±°y¨£\u0004\u001en>·êßÑÕÙ\u008a\u0082ÇqEÁ\u0096\u0010øQ=\u0017ÓÌ\u0012\u001fTñÛ\u0000!Ñè«8\u0086Gy\u001cÉ\u0086\u0017ÝÍ\u0002è\u008b\u0096Wx\u001a\u0002w\u0086Ô\u008eµ$¾Á4\u0018!9±\u009e%?sQQý[û;¦íÄºy\u0001ÀZ\u0010bç@v¡\u0099JEès2¿ò>¥Ýïº\u0000\u0083\u009c \u0085X\tNó\u009d³\u0001\u0014o}åH±Î©ç5àh\u000ezlÑir_3gIn\u009eî\u0093[\bq-\u009d\u0001è®\u0092J}Hj\u001d§|¹À'¾ZíZ\u0082\u0093Z\t¬\u001dVì\u0091ä\u0003\u0099\u009aÖ ÃN\u0093\fC\u0019µ\u0092\u0092\u001cX\u0087Âz\u00049\u009dÅýµìJríöÞS\u0004á\f®Rs\u0081\u009a$ O\u0091L\u0004Â¥)+è(¿\u0081\u001bÔ¯sb&5`ÓÈCeAA\u0097¿ú.Rþ\u0082À6.\u0012í¥ùÐô\nDL~(\u0014\u0014£\u0018* ÜF\u0014þõ\u0082O\u0006&\u0004Ö6\u009e\u008b}B¬¼õoÍ¨ ?§1Êê²\u00033xc4\u0082ªÓËÁ±\u001fàï¹j\u0002\u0011ý?CaIN\u0001ç0|\u008d÷d\u009b (\u0002=f\tÔ\u0083\u0086®Ö\u008f:\\¶Ä\u0093ÿ¹ó¼\u0082XpD9\u009d\u0081(§x\rVyÀ\u009a\u0014Ö@\u000e\u001fª\u0007H+Ñz\u008bé¶\u0011ìÐBGyO\u0080C÷õW¯T\u008f\u009fW\u0018\u0087\u000eÁ¼¤Ý|\u0018\u0098òÚQ\tFlØeí\u0002|ñ\u0010åË\u0001RZ3Õý4\u008d\u0084\\Aÿ\u009boÎ(úu!R\u008eªA^@\u009f\u008aMÞ)Oév}´ÿQ\u0080næò{¤\\*\u000f6ýýn^H\u0004\u008e'Ó©Õ½KV®Ám\u0003Wãv>\u008bÿú\u0004¢Ë9\u009eù\u0081[_³e1Í\u0015]°ÅP\u0090r\u0005\u0092\u008f=s_ó¦á\u0098Ø0\u0012Ð·0¬wHí¨÷5¦\n\u0010à¹\u001a\u008e;¶\u0088\u0081\u007fÒñ¾Kk\u0097e\u0002\u008eêd1«|Þ\u0019=\u0086;\f\u0097\u001d[.êDÄÕ\u0080ü24×\u0013L\u009cõ¦7\u009d\u0017µ\u001bX\u0096q\u001973Iº\u0091\u009b¼\\ù\u001d*&\u000bÚ¼1\u001d&c?o]Ñ;ÓÔm¨\u0098cÒ²E¹>eÏD®lþ\u00935ãÈ§NK§\u0082®¤\u001cTxXÖ)G\u00adâ\u009dº¤Ð\u001cm\u0017à±h+Ü\u001bOfÿo2%¼lË\u0094FH\u0014É\u00160ò\u0013ó¸µJ\u000b6\u000bØî°¡àÓä`\u009fêñM\u007fcX#Yªa\u0016M÷p\u001321\u00852çWlw¹\u0002R¾Å\u0012ýxïtÒ&\u009a«zÊë&\u001f\u008a\"wÝÀ+»eX§~àà&3Oÿþ»óA\u008f\u001ehCÎÙyWÖæìqu\u0097Ê\u0006kß\u0081_1\u009f\u009bÜü\u0000cÓh²k\u001eÀ¶·¹\u000e\u001fd\u0094+(|\u008ai!Ë÷\u0080\u0084\u0002ffÂ»ôUhiý\u008a=û(!}¶ñLÎ¨±\u0014ôûR ¹\u0086\u008f×-\u0019WYnî\u009aÚ\u0080x©n*\u009b@$Eá\u0005HûÅñ`ÿ\u001bî\u0088\u0010PsÆÅ)\u007f`óþ\u0081\u009eîÆµ |(v\u009c¤\u0019 \u001eaçª²6\"Ü\u0012\u009d X¾lðÐ\u0099\u0014²\u0087>x[9¾xÔÍ\u000fl±ô&Az@\u0093\u007f\u00adû\u0095XþI\u008ag\u0096sÔ#E\u001d(®ãé\u0083\u009cÇä\u00adj\u009e_T-Í\u0081Â{»\u0084+hë\u0095³Æ8¼\u008eþe\u008cM2m\u00adwqy¬ºÂä¼.÷Ñ¦ ¼oúy\u0097åÅõÅ\bV_Ù\u0094g\u009b>P\u009bZ\twC\u0086º\u0000\u0007$=¥ÅËX\u0015¼Ñ çªÓ@î]\u0011²\r¬8öuN%\u0017\u0010\u00ad\u0096\u0011!\u0016\u000eÄäùÜ¢U½b¼o\u0095öîr\u008fÿÍ\u009b¬k<\u0014\u008eÞÌÜ\tV(Zê`8'\u0099¼\u0016H&\u0095iÇk¡¥\u001e¤\u0007çqe\u00074«9\u008aëVSúá"
         .length();
      char var27 = 'P';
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
                     g = new String[26];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[7];
                     int var14 = 0;
                     String var15 = "£¼Í£\u0012ÞÄ^\u001fçÑ\u0089K^\u0082\u009d=}.\u0090t éOø\u009f^Ðwú>(fJ\u0007\u0088%K{¯";
                     int var16 = "£¼Í£\u0012ÞÄ^\u001fçÑ\u0089K^\u0082\u009d=}.\u0090t éOø\u009f^Ðwú>(fJ\u0007\u0088%K{¯".length();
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
                                    m = new Integer[7];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[7];
                                    int var3 = 0;
                                    String var4 = "\\×\u0089î\u0016¡\u0000FåTzÔèjj3ãßÕÒ²Ø\u008alK\bÅ\u000fïbÖ³{0bXÝ-Þh";
                                    int var5 = "\\×\u0089î\u0016¡\u0000FåTzÔèjj3ãßÕÒ²Ø\u008alK\bÅ\u000fïbÖ³{0bXÝ-Þh".length();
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
                                                   q = new Long[7];
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "ùAÍ\u0002Ä*M@Ïë\t\u0014¢/aF";
                                                var5 = "ùAÍ\u0002Ä*M@Ïë\t\u0014¢/aF".length();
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

                                 var15 = "¬ò©ù-i?Î_s¢\u009bh2H\f";
                                 var16 = "¬ò©ù-i?Î_s¢\u009bh2H\f".length();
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

                  var28 = "Ù\u008cû\u009f}\u0087|\u0012A\u001cÐb\u001dK\u0010\u0001_á{\u0099òLiÅ·Êú4¿u0g]É ×^Õ\u008bÛFó\u008emþy\u009c \u0007mfø\u0018Y\u001bjâL·YØcá\u0080\u0018\u0000c\u0016\n\u0080Àlg®\u0081\f\u0090Â\u0000\rçÓ¡{.`ëÆb";
                  var30 = "Ù\u008cû\u009f}\u0087|\u0012A\u001cÐb\u001dK\u0010\u0001_á{\u0099òLiÅ·Êú4¿u0g]É ×^Õ\u008bÛFó\u008emþy\u009c \u0007mfø\u0018Y\u001bjâL·YØcá\u0080\u0018\u0000c\u0016\n\u0080Àlg®\u0081\f\u0090Â\u0000\rçÓ¡{.`ëÆb"
                     .length();
                  var27 = '@';
                  var36 = -1;
            }

            var37 = var28.substring(++var36, var36 + var27);
            var10001 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29856;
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
            throw new RuntimeException("me/rerere/matrix/_/4G", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4G" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12797;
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
            throw new RuntimeException("me/rerere/matrix/_/4G", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4G" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4208;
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
            throw new RuntimeException("me/rerere/matrix/_/4G", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4G" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
