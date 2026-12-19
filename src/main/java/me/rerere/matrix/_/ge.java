package me.rerere.matrix._;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_0X_34;
import me.rerere.matrix.C__.C_17_71;
import me.rerere.matrix.C__.C_24_118;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientHeldItemChange;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerBlockPlacement;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

public class ge extends kf {
   public static boolean fd_6E_1269;
   private long fd_6l_1270;
   private PacketTypeCommon fd_6f_1271;
   private long fd_63_1272;
   private static int fd_6i_1273;
   private static int fd_8_1274;
   private long fd_6t_1275;
   private long fd_6w_1276;
   private static boolean fd_6Q_1277;
   private static int fd_66_1278;
   private static boolean fd_60_1279;
   private long fd_6o_1280;
   private long fd_6y_1281;
   private long fd_6n_1282;
   public static boolean capacity;
   private PacketTypeCommon fd_6q_1283;
   private static final Set fd_6A_1284;
   private final Queue fd_6e_1285;
   private static boolean fd_6x_1286;
   private long fd_6k_1287;
   private int fd_6J_1288;
   private PacketTypeCommon fd_6__1289;
   private final C_24_118 fd_6W_1290;
   private long fd_6C_1291;
   private Vector fd_7_1292;
   private long fd_3_1293;
   private long fd_6g_1294;
   private BlockFace fd_6O_1295;
   private static int fd_6m_1296;
   private final Queue fd_6M_1297;
   private long fd_6u_1298;
   private static int fd_9_1299;
   private int fd_6Y_1300;
   private static int fd_6v_1301;
   private static final long a = aq.a(-8120081723423745769L, -5030936845935121728L, MethodHandles.lookup().lookupClass()).a(89099956853463L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   @Override
   public void h(@NotNull PlayerTeleportEvent var1) {
      this.fd_6l_1270 = nb.x();
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 52053367891310L;
      long var6 = (var4 ^ 93878691450759L) >>> 8;
      int var8 = (int)((var4 ^ 93878691450759L) << 56 >>> 56);
      long var9 = var4 ^ 18832653158528L;
      long var11 = (var4 ^ 103539610722391L) >>> 8;
      int var13 = (int)((var4 ^ 103539610722391L) << 56 >>> 56);
      long var14 = (var4 ^ 121095168373922L) >>> 8;
      int var16 = (int)((var4 ^ 121095168373922L) << 56 >>> 56);
      long var17 = var4 ^ 130445837818994L;
      long var19 = var4 ^ 124557116109821L;
      if (la.t(var1) && this.fd_6Y_1300 < d(19151, 2631134477914981246L ^ var4)) {
         this.fd_6Y_1300++;
      }

      if (var1 == Client.HELD_ITEM_CHANGE) {
         int var21 = ((WrapperPlayClientHeldItemChange)var3).getSlot();
         if (var21 == this.fd_6J_1288) {
            if (nb.x() - this.fd_6C_1291 <= e(25364, 7808097719955240092L ^ var4) && nb.x() - this.fd_6g_1294 <= e(4818, 9056235087028405595L ^ var4)
               )
             {
               this.h(b(9215, 8474550551886319124L ^ var4), b(7210, 4876562262768415168L ^ var4), fd_66_1278);
            }

            this.fd_6g_1294 = nb.x();
         }

         this.fd_6J_1288 = var21;
      }

      if (la.m_6_3043(var6, var1, (byte)var8)) {
         WrapperPlayClientPlayerBlockPlacement var25 = (WrapperPlayClientPlayerBlockPlacement)var3;
         float var22 = var25.getCursorPosition().x;
         float var23 = var25.getCursorPosition().y;
         float var24 = var25.getCursorPosition().z;
         if (var22 < 0.0F || var22 > 1.0F || var23 < 0.0F || var23 > 1.0F || var24 < 0.0F || var24 > 1.0F) {
            this.fd_6y_1281 = nb.x();
         }
      }

      if (la.t(var1) || var1 == Client.HELD_ITEM_CHANGE || la.m_6_3043(var6, var1, (byte)var8) || var1 == Client.ENTITY_ACTION) {
         C_0X_34 var26 = new C_0X_34();
         C_24_118 var10000 = this.fd_6W_1290;
         long var10002 = nb.x() - this.fd_6u_1298;
         Object[] var10006 = new Object[]{null, null, var26, var9};
         var10006[1] = var10002;
         var10006[0] = var1;
         var10000.m_0_1079(var10006);
         this.fd_6u_1298 = nb.x();
         if (var1 == Client.ENTITY_ACTION) {
            var26.m_6_R0(new Object[]{la.m_6_3039(var3, var14, (byte)var16)});
         }

         if (var1 == Client.HELD_ITEM_CHANGE) {
            var26.m_6_R0(new Object[]{la.m_6_3038(var11, var3, (byte)var13)});
         }

         if (this.fd_6W_1290.m_2_R1(new Object[]{var17})) {
            var10000 = this.fd_6W_1290;
            Object[] var10004 = new Object[]{null, 3};
            var10004[0] = var19;
            if (la.m_6_3043(var6, var10000.m_6_R1(var10004).m_6_R4(new Object[0]), (byte)var8)) {
               var10000 = this.fd_6W_1290;
               var10004 = new Object[]{null, 3};
               var10004[0] = var19;
               if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) < e(2415, 7370906885402124022L ^ var4)) {
                  var10000 = this.fd_6W_1290;
                  var10004 = new Object[]{null, 2};
                  var10004[0] = var19;
                  if (la.t(var10000.m_6_R1(var10004).m_6_R4(new Object[0]))) {
                     var10000 = this.fd_6W_1290;
                     var10004 = new Object[]{null, 2};
                     var10004[0] = var19;
                     if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) > e(16830, 6117143741362050612L ^ var4)
                        && nb.x() - this.fd_6C_1291 < e(4818, 9056235087028405595L ^ var4)) {
                        if (nb.x() - this.fd_6t_1275 <= e(4818, 9056235087028405595L ^ var4)) {
                           this.fd_6n_1282 = nb.x();
                        }

                        this.fd_6t_1275 = nb.x();
                     }
                  }
               }
            }

            var10000 = this.fd_6W_1290;
            var10004 = new Object[]{null, 0};
            var10004[0] = var19;
            if (la.m_6_3043(var6, var10000.m_6_R1(var10004).m_6_R4(new Object[0]), (byte)var8)) {
               var10000 = this.fd_6W_1290;
               var10004 = new Object[]{null, 1};
               var10004[0] = var19;
               if (var10000.m_6_R1(var10004).m_6_R4(new Object[0]) == Client.ENTITY_ACTION) {
                  var10000 = this.fd_6W_1290;
                  var10004 = new Object[]{null, 1};
                  var10004[0] = var19;
                  if (var10000.m_6_R1(var10004).m_6_R0(new Object[0]).m_6_368(Action.class) == Action.START_SNEAKING) {
                     var10000 = this.fd_6W_1290;
                     var10004 = new Object[]{null, 1};
                     var10004[0] = var19;
                     if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) < e(31014, 2009558079984774821L ^ var4)) {
                        var10000 = this.fd_6W_1290;
                        var10004 = new Object[]{null, 2};
                        var10004[0] = var19;
                        if (la.h(var10000.m_6_R1(var10004).m_6_R4(new Object[0]))) {
                           var10000 = this.fd_6W_1290;
                           var10004 = new Object[]{null, 2};
                           var10004[0] = var19;
                           if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) < e(31014, 2009558079984774821L ^ var4)) {
                              var10000 = this.fd_6W_1290;
                              var10004 = new Object[]{null, 3};
                              var10004[0] = var19;
                              if (var10000.m_6_R1(var10004).m_6_R4(new Object[0]) == Client.ENTITY_ACTION) {
                                 var10000 = this.fd_6W_1290;
                                 var10004 = new Object[]{null, 3};
                                 var10004[0] = var19;
                                 if (var10000.m_6_R1(var10004).m_6_R0(new Object[0]).m_6_368(Action.class) == Action.STOP_SNEAKING) {
                                    var10000 = this.fd_6W_1290;
                                    var10004 = new Object[]{null, 3};
                                    var10004[0] = var19;
                                    if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) > e(6984, 6946354706884283589L ^ var4)
                                       && nb.x() - this.fd_6C_1291 < e(4818, 9056235087028405595L ^ var4)
                                       && capacity) {
                                       this.h(b(513, 5074206107249536984L ^ var4), b(11464, 2597812615839924503L ^ var4), fd_66_1278);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            var10000 = this.fd_6W_1290;
            var10004 = new Object[]{null, 0};
            var10004[0] = var19;
            if (var10000.m_6_R1(var10004).m_6_R4(new Object[0]) == Client.ENTITY_ACTION) {
               var10000 = this.fd_6W_1290;
               var10004 = new Object[]{null, 0};
               var10004[0] = var19;
               if (var10000.m_6_R1(var10004).m_6_R0(new Object[0]).m_6_368(Action.class) == Action.START_SNEAKING) {
                  var10000 = this.fd_6W_1290;
                  var10004 = new Object[]{null, 1};
                  var10004[0] = var19;
                  if (la.m_6_3043(var6, var10000.m_6_R1(var10004).m_6_R4(new Object[0]), (byte)var8)) {
                     var10000 = this.fd_6W_1290;
                     var10004 = new Object[]{null, 1};
                     var10004[0] = var19;
                     if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) < e(31014, 2009558079984774821L ^ var4)) {
                        var10000 = this.fd_6W_1290;
                        var10004 = new Object[]{null, 2};
                        var10004[0] = var19;
                        if (la.h(var10000.m_6_R1(var10004).m_6_R4(new Object[0]))) {
                           var10000 = this.fd_6W_1290;
                           var10004 = new Object[]{null, 2};
                           var10004[0] = var19;
                           if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) < e(31014, 2009558079984774821L ^ var4)) {
                              var10000 = this.fd_6W_1290;
                              var10004 = new Object[]{null, 3};
                              var10004[0] = var19;
                              if (var10000.m_6_R1(var10004).m_6_R4(new Object[0]) == Client.ENTITY_ACTION) {
                                 var10000 = this.fd_6W_1290;
                                 var10004 = new Object[]{null, 3};
                                 var10004[0] = var19;
                                 if (var10000.m_6_R1(var10004).m_6_R0(new Object[0]).m_6_368(Action.class) == Action.STOP_SNEAKING) {
                                    var10000 = this.fd_6W_1290;
                                    var10004 = new Object[]{null, 3};
                                    var10004[0] = var19;
                                    if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) > e(6984, 6946354706884283589L ^ var4)
                                       && nb.x() - this.fd_6C_1291 < e(4818, 9056235087028405595L ^ var4)
                                       && capacity) {
                                       this.h(b(24929, 8879320249084054669L ^ var4), b(8854, 1773995537350414158L ^ var4), fd_66_1278);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            var10000 = this.fd_6W_1290;
            var10004 = new Object[]{null, 3};
            var10004[0] = var19;
            if (la.m_6_3043(var6, var10000.m_6_R1(var10004).m_6_R4(new Object[0]), (byte)var8)) {
               var10000 = this.fd_6W_1290;
               var10004 = new Object[]{null, 3};
               var10004[0] = var19;
               if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) < e(31014, 2009558079984774821L ^ var4)) {
                  var10000 = this.fd_6W_1290;
                  var10004 = new Object[]{null, 2};
                  var10004[0] = var19;
                  if (var10000.m_6_R1(var10004).m_6_R4(new Object[0]) == Client.HELD_ITEM_CHANGE) {
                     var10000 = this.fd_6W_1290;
                     var10004 = new Object[]{null, 2};
                     var10004[0] = var19;
                     if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) < e(31014, 2009558079984774821L ^ var4)) {
                        var10000 = this.fd_6W_1290;
                        var10004 = new Object[]{null, 1};
                        var10004[0] = var19;
                        if (la.t(var10000.m_6_R1(var10004).m_6_R4(new Object[0]))) {
                           var10000 = this.fd_6W_1290;
                           var10004 = new Object[]{null, 1};
                           var10004[0] = var19;
                           if (var10000.m_6_R1(var10004).m_6_R2(new Object[0]) > e(6984, 6946354706884283589L ^ var4)
                              && nb.x() - this.fd_6C_1291 < e(313, 4279127212842145462L ^ var4)) {
                              this.h(b(21488, 8335536174048067125L ^ var4), b(14151, 788343302632495761L ^ var4), fd_66_1278);
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var1 == Client.ENTITY_ACTION) {
            Action var27 = la.m_6_3039(var3, var14, (byte)var16);
            if (var27 != Action.START_SNEAKING && var27 != Action.STOP_SNEAKING) {
               return false;
            }
         }

         if (fd_6x_1286
            && !la.t(var1)
            && this.fd_6f_1271 != null
            && this.fd_6q_1283 != null
            && this.fd_6__1289 != null
            && var1 == Client.HELD_ITEM_CHANGE
            && la.m_6_3043(var6, this.fd_6q_1283, (byte)var8)
            && this.fd_6f_1271 == Client.HELD_ITEM_CHANGE
            && nb.x() - this.fd_6C_1291 < e(417, 6662719763161896507L ^ var4)
            && capacity) {
            this.h(b(9728, 303073422222707667L ^ var4), b(7049, 7492642359714477662L ^ var4), fd_66_1278);
         }

         this.fd_6__1289 = this.fd_6f_1271;
         this.fd_6f_1271 = this.fd_6q_1283;
         this.fd_6q_1283 = var1;
      }

      return false;
   }

   @Override
   public void z() {
      long var1 = a ^ 89368907818417L;
      fd_6x_1286 = this.h().getBoolean(b(9741, 6264797924817160978L ^ var1), true);
      fd_66_1278 = this.h().getInt(b(31217, 3940241514813068517L ^ var1), 5);
      fd_6m_1296 = this.h().getInt(b(22988, 3261968631878792434L ^ var1), d(9602, 6825417858595400936L ^ var1));
      fd_6Q_1277 = this.h().getBoolean(b(9525, 6857110220896258080L ^ var1), true);
      fd_6i_1273 = this.h().getInt(b(32396, 851466679094055839L ^ var1), 5);
      fd_60_1279 = this.h().getBoolean(b(11518, 5671675791790195168L ^ var1), true);
      fd_8_1274 = this.h().getInt(b(27840, 8213431818767598065L ^ var1), d(17514, 3290923270463835394L ^ var1));
      fd_9_1299 = this.h().getInt(b(19887, 6278787352970338483L ^ var1), 3);
   }

   public void m_6_2751(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 6888229716480L;
      long var9 = var5 ^ 19518585002528L;
      long var11 = var5 ^ 60585497494011L;
      long var13 = var5 ^ 129460631318052L;
      long var15 = var5 ^ 116704325913684L;
      long var17 = var5 ^ 65780360266668L;
      long var19 = var5 ^ 63474059743971L;
      long var21 = var5 ^ 67620051269944L;
      Player var23 = var3.getPlayer();
      Block var24 = var3.getBlockPlaced();
      Block var25 = var3.getBlockAgainst();
      Location var26 = var23.getLocation();
      boolean var27 = false;
      if (!var25.getLocation().equals(var24.getLocation())) {
         if (fd_6x_1286 && !var3.isCancelled()) {
            Object[] var10003 = new Object[]{null, var26.getPitch()};
            var10003[0] = var26.getYaw();
            if (m_0_R1(var10003)) {
               this.h(b(27263, 8540158430920401960L ^ var5), b(31104, 5768025184805681146L ^ var5), 1);
               var27 = true;
            }

            if (this.m_6_2749(var23, var24, var19, var25)) {
               var27 = true;
            }

            if (this.m_6_2756(var24, var25, var23, var9)) {
               var27 = true;
            }

            if (this.m_2_2753(var23, var21, var24, var25)) {
               var27 = true;
            }

            if (nb.x() - this.fd_3_1293 <= e(26883, 8238471231243050268L ^ var5)
               && nb.x() - this.fd_6l_1270 > e(26883, 8238471231243050268L ^ var5)
               && var24.getType().isSolid()
               && fd_6E_1269
               && var24.getY() == var25.getY()
               && var24.getRelative(BlockFace.DOWN).getType() == Material.AIR
               && var23.getLocation().getY() >= var24.getY() + 1) {
               this.h(b(26948, 8543907122106263352L ^ var5), b(32367, 1000206261132849169L ^ var5), fd_66_1278);
               var27 = true;
               var3.setCancelled(true);
            }

            if (nb.x() - this.fd_63_1272 < e(29688, 9036442584159176672L ^ var5)
               && nb.x() - this.fd_6l_1270 > e(26883, 8238471231243050268L ^ var5)
               && var24.getType().isSolid()
               && capacity
               && var24.getY() == var25.getY()
               && var24.getRelative(BlockFace.DOWN).getType() == Material.AIR
               && var23.getLocation().getY() >= var24.getY() + 1) {
               this.h(b(15130, 1161384661797123418L ^ var5), b(15651, 3115630336740438907L ^ var5), fd_66_1278);
               var27 = true;
               var3.setCancelled(true);
               this.fd_6k_1287 = nb.x();
            }

            if (nb.x() - this.fd_6k_1287 <= e(10326, 5790720528477756484L ^ var5)
               && var24.getY() == var25.getY()
               && var24.getRelative(BlockFace.DOWN).getType() == Material.AIR
               && var23.getLocation().getY() >= var24.getY() + 1) {
               var27 = true;
               var3.setCancelled(true);
            }

            if (nb.x() - this.fd_6n_1282 <= e(6424, 2349740811174030595L ^ var5)
               && var24.getY() == var25.getY()
               && var24.getRelative(BlockFace.DOWN).getType() == Material.AIR
               && var23.getLocation().getY() >= var24.getY() + 1
               && va.h() > 18.0) {
               this.h(b(23827, 1826042655866049380L ^ var5), b(2037, 8058002713302108601L ^ var5), 2);
               var27 = true;
            }

            if (this.fd_7_1292 != null
               && var23.getLocation().getY() == this.fd_7_1292.getY()
               && m_6_2752(var24, var23.getLocation().toVector())
               && m_6_2752(var25, this.fd_7_1292)
               && nb.x() - this.fd_6w_1276 <= e(8142, 3593150410469813211L ^ var5)
               && var24.getY() == var25.getY()
               && var24.getRelative(BlockFace.DOWN).getType() == Material.AIR
               && var23.getLocation().getY() >= var24.getY() + 1
               && jb.m_6_R0(new Object[]{jb.m_6_2899(var25, var15, fb.radius)})
               && va.h() > 19.0
               && capacity) {
               long var28 = nb.x() - this.fd_6o_1280;
               this.fd_6o_1280 = nb.x();
               if (var28 <= e(24670, 8320656568217162820L ^ var5)) {
                  this.h(b(8774, 7847175310671621179L ^ var5), b(23167, 1445503574533526569L ^ var5), fd_66_1278);
               }
            }

            if (ja.m_9_2879(new Object[]{var25.getRelative(BlockFace.DOWN)})
               && ja.m_9_2879(new Object[]{var24.getRelative(BlockFace.DOWN)})
               && var25.getType() == var24.getType()
               && var25.getY() == var24.getY()
               && var23.getLocation().getY() >= var24.getY() + 1
               && var24.getType().isSolid()
               && capacity
               && nb.x() - this.fd_6y_1281 <= e(7901, 4856632447352777421L ^ var5)) {
               this.fd_6y_1281 = e(7447, 1328690571959970059L ^ var5);
               this.h(b(8, 26113415198051928L ^ var5), b(8632, 1036042105564639223L ^ var5), fd_66_1278);
               var27 = true;
               var3.setCancelled(true);
            }

            if (var24.getY() == var25.getY() + 1
               && var24.getX() == var25.getX()
               && var24.getZ() == var25.getZ()
               && var24.getType().isSolid()
               && var23.getLocation().getY() >= var24.getY() + 1
               && nb.x() - this.fd_6y_1281 <= e(1792, 1167019865070416670L ^ var5)
               && jb.m_6_R0(new Object[]{jb.m_6_2899(var3.getBlockPlaced(), var15, fb.radius)})
               && capacity) {
               this.fd_6y_1281 = e(21142, 955529003885913743L ^ var5);
               this.h(b(10808, 8079727571552314473L ^ var5), b(26270, 8979342015764097223L ^ var5), fd_66_1278);
               var27 = true;
               var3.setCancelled(true);
            }
         }

         if (fd_6Q_1277
            && ja.m_9_2879(new Object[]{var25.getRelative(BlockFace.DOWN)})
            && ja.m_9_2879(new Object[]{var24.getRelative(BlockFace.DOWN)})
            && var25.getType() == var24.getType()
            && var25.getY() == var24.getY()
            && var23.getLocation().getY() >= var24.getY() + 1
            && ub.m_2_3573(var23.getLocation(), var25.getLocation(), var11) < 1.23
            && ub.m_2_3573(var23.getLocation(), var24.getLocation(), var11) < 1.23
            && var24.getType().isSolid()
            && jb.m_6_R0(new Object[]{jb.m_6_2899(var25, var15, fb.radius)})
            && !var23.hasPotionEffect(PotionEffectType.SPEED)
            && m_6_2759(var24) <= 1
            && rb.m_8_3406(var23)
            && !oa.u(var23)
            && capacity) {
            BlockFace var30 = rb.m_6_3413(var25, var24);
            if (var30 == this.fd_6O_1295 && capacity) {
               this.fd_6M_1297.add(this.fd_6Y_1300);
               if (this.fd_6M_1297.size() >= 5) {
                  int var31 = qb.m_6_3312(new ArrayList(this.fd_6M_1297), var13);
                  if (var31 < fd_8_1274 && this.fd_6Y_1300 < fd_8_1274) {
                     String var32 = b(25633, 5105396401571261039L ^ var5);
                     int var10002 = this.fd_6Y_1300;
                     Object[] var34 = new Object[]{null, null, var7};
                     var34[1] = var31;
                     var34[0] = var10002;
                     this.h(var32, m_4_2760(var34), fd_6i_1273);
                     if (fd_60_1279) {
                        var27 = true;
                     }
                  }

                  this.fd_6M_1297.poll();
               }
            } else {
               this.fd_6e_1285.add(this.fd_6Y_1300);
               if (this.fd_6e_1285.size() >= 5 && capacity) {
                  int var29 = qb.m_6_3312(new ArrayList(this.fd_6e_1285), var13);
                  if (var29 < fd_9_1299 && this.fd_6Y_1300 < fd_9_1299) {
                     String var10001 = b(17092, 4882687053338922127L ^ var5);
                     int var33 = this.fd_6Y_1300;
                     Object[] var10006 = new Object[]{null, null, var29};
                     var10006[1] = var33;
                     var10006[0] = var17;
                     this.h(var10001, m_1_2750(var10006), fd_6i_1273);
                     if (fd_60_1279) {
                        var27 = true;
                     }
                  }

                  this.fd_6e_1285.poll();
               }
            }

            this.fd_6Y_1300 = d(19148, 6982181587450601696L ^ var5);
            this.fd_6O_1295 = var30;
         }

         if (var27 && this.h() >= fd_6m_1296 && fd_6m_1296 != -1) {
            var3.setCancelled(true);
         }
      }
   }

   @NotNull
   public static String m_6_R0(long var0, @NotNull File var2) {
      var0 = a ^ var0;
      long var3 = var0 ^ 128026150648390L;
      byte[] var5 = m_6_R1(var3, var2);
      StringBuilder var6 = new StringBuilder();

      for (byte var10 : var5) {
         var6.append(
            Integer.toString(
                  (var10 & d(10727, 6681708953919071167L ^ var0)) + d(31058, 8623140561051808521L ^ var0), d(30444, 6647350352432037048L ^ var0)
               )
               .substring(1)
         );
      }

      return var6.toString();
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      float var4 = ub.h(var3.getYaw(), var2.getYaw());
      if (var4 >= 178.0F && var4 <= 180.0F) {
         this.fd_3_1293 = nb.x();
      }

      if (var4 > 83.0F && var3.getPitch() > 70.0F && qb.m_6_3308(var2, var3) > 0.2) {
         this.fd_63_1272 = nb.x();
      }

      this.fd_7_1292 = var2.toVector();
      this.fd_6w_1276 = nb.x();
   }

   public ge(mk var1) {
      long var2 = a ^ 40334164215874L;
      super(var1);
      this.fd_6W_1290 = new C_24_118(4);
      this.fd_6Y_1300 = d(12445, 2277866613827621895L ^ var2);
      this.fd_6M_1297 = new ArrayDeque();
      this.fd_6e_1285 = new ArrayDeque();
      this._/* $VF was: 0 */(new Object[]{jv.scale});
   }

   @NotNull
   public static String m_0_R0(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 17321436763612L;

      try {
         Class var5 = Class.forName(b(2950, 2960654111723331482L ^ var1));
         Field var6 = var5.getDeclaredField(b(31022, 7480678895889149210L ^ var1));
         var6.setAccessible(true);
         File var7 = (File)var6.get(Matrix.fd_7_12);
         return m_6_R0(var3, var7);
      } catch (Exception var8) {
         var8.printStackTrace();
         return b(27297, 8152618799971729039L ^ var1);
      }
   }

   static {
      m_6_2762(67);
      long var22 = a ^ 125355720554600L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[49];
      int var29 = 0;
      String var28 = "ÌÍ#\u0018Ø~oê\u009e¦\u008a>ÉßúàçEêj\u0006Èêí\u001852SØÏë/v¨\u0005Ä\u0092u\u001f5@ÝÐöÐæex¦ªèÄ½\u0084!\u0007\u0099\u0093\u007f&aÖ\u0015JoÒª\u009aé}\u0001<Ó\u0095\u000fw\u0094ÛÓw«\u0012\u0013OÞ\u0094\u0000{`SË*ÿÚïÔQG\t\u0007\u0010ß9Í  J\u0089ùÁû¹Ùú+áHÞkHbH§ü7\u008fêÒ×\u007f\u0001J\u009fÍ\u008aó·é ÛN\u000eÏ\u0007¶ê\u001b³\u008d,áÐ\\X&\u0005)½Qâ\u0091zVdÜ\u0010ÃUÔãS@\u000f¾úz\u0014Ócoò¨ÀùÚø\u0097\u0081`ç·i·áwü\u0088¥Þ*\u0016\u0017Ê¯m[OdÖÑpIð!Û-å¸ÀN¦\u009f/\u0015\u0004\u0082÷-tÚÓý\u009dÁ\u0018¯ \u009a÷dßI\u0094\rÜd¹\u001d\u0082ÜrÄÝÐ\u0002Æ5¸å)|\u0094è\u008bÉÍ'\u0017Ð(²Wf\u0019õH§@ìã\u008eð\u001a@+á\u0089né¢Âçï\u008eÄUf\u008ejâ\u008aYK\u0084\u0019ðÞDñJ(\u0001nô:Iyf3áï¦\"X\u0013à¤.d^ý\u008a|øèñ61/\u008b5\u0082~îì\u0089?C5Ã¬\u0010À£sÈO\b\u0018ÅÑÇ3P\u0093¥â| òÏÐ65\bÕ\u0097W\u0004©\u001c\u0086 \u0001K\u008b_&&\"5\u001f\u001d\u0006\u00ad³ú!çg;@\u008aUÎ\u0088f°µô\u0002Þ\u0019zº \u008bzChF\u0010t\u0086/ÒÓSB²ùëÇóÕmq\u000bÜä\u0016\tt\f.¼3Ë\u009b²Y\u0018~Á(\u0085«äÖ\u0088®å\u008bZ)å@®k\nEF\u008fzie\u00139\u00adV´}ÚX\u0092Ñ¬#\u009e\u0098KÊW\u001cxÁ\u0017\u0018_«\u000b\u0081@\u0017¯ÎQËßU\u0012\"ªEmq°\u0018\u0087\tâ\u0011\"oÉ4N\u0084¹qÅ(H\u008d-L>¨µ\u0099°\u0017¦,\u0016\"1è\u000e\u0013\u009bÁ7¦ôð\"\u000f\u0082Þ\u0005O\u0089A\u001a\u0096\u0084\u009cÿÉ|Ö0 Ö b£,\u0095þÉó.~eê\u0095-I\u000fê#|\f\u0097*¯øþ\u0080Þ«£Þ\u0012<\\8÷·ïuM°ÉAáx:n@*@BjPØÔ,\u001ao·\u0082\u008aóR\u0014éµâ\u0002uÔ.\u0002$\u000fîx÷Y·û\u0082J·/Ñ}uOE®\u0098Æ\u0019Nô\n\u008eb^>ú\u0005\u0096+ÿ\u0096a-ãw\u0005+@>Zúy!3`ÃÙñ\u0093M-\u0093\u0007\rsô6ß\"\t\u0088±\u0093ô§'\u00ad\u0002¿êó;XcY\u009dJæf\u0088àâ\u000fK5Ëg=\u0014§\u0013½Ù2)\u0019y\u0087q\u0000¤Æ Ñ_S1&\u008f´\u000b\r`)Êì\u009c\u000eD\u00973T*[wb{\u008b\u000flFb\u0094?ï@»tj0\u0012V\u0081@\u001a5râö\u0085é\u0014\u0005\u0085ÖJü6HA¶w\u0084\u0082mÚ0P\u0087I£6\u0016õB¶ö\u0094W±ç\u0088ø×À®\u0017¦Çxõ.\u00163ìo\u0002Õg= e©b\u007fñ³\u0004Õ\u0017vÙ]ü¦G\u009e$\u001eñp{\u001ciê\u0084ôPÔ»,*â@rG\u0086\u0004{^\u0090µé\u0090Yí+1\u008fØ\u0098\u0097\u0017ÆÝS¿½½ã\u001a¸Ü\u0001\b\u00904²ôý\u0017wðF\u001d\u0081 5\u008e¦ù\u0005â+5ãÊD\u009csð:eJÓ\u0003ÕN@Þ\"Ä¨\u008có\u0006¹´\u0000ËN¬\u0006\nÅNhhÜVoK«EZÏyÓ`ß\u001dÍÉh\bu\u0091Û\u00834\u0088ï#$ÿZj\u000fyûy\u0095Ö\u0088\u009cx;{k`Íµ<\u0018\u0084\u00066aN)\u001e¡§®>qjïo4Èt\u008f$¡Æ\u001d\u0013@¶\\®\u0091kT\u0082È-\u0087\f\u0096Y<tá2ØýLR&rÂ&'£6ù\u001c?\u0007æÅiÏ\u0091Õ\u000fÁHâÎ¹ã\u0092\u0000¶ÍpÍð`\u0001ù<ïùq\u0095\u008ak#\u0098 \u0000\u0013\u0092>Ü¤©\u0001-^\u0004æ\u0010M\\\u0092\u0016\u001aÒI¤Ô\u0013Lo\u00adÀ\u0002\u001agL´H\u001f\u0002WÄ0)ZÔØøe\u0081è_K\bclÁ÷À(\u0087{õM\u0094BIÍ\u0092~']\u001e\u001dôÂ5\tO_)+iR\u0004\n\u0094\u001dø³ðKi\u0017{ÞÄVºQ/ip\u001fºEi?·\u009d\u0010yAcPsx]\f¬A\u001a¹´]I\u0015@x¥\u001cîÁDG\u0098ÖÅHgÇª¸®ÙFë.á\u0015H$\u0098×{{æQ\u0004§±d+^AÇs0\rF¡/\u0010qc;2ÿK\u0088\u0083ê\u009d\u009fX\u008b¶:\t¿\u009c.H\u0001\u009dPÎ³¾Ù\u0093\u009c«©Ä\u008c\u0099Æ\"\u0001·Lµ\u0080á\u009cÑ~ÈÐ*\u001c×\u000f¯61#iõY\u0083\tXJ\u0007\u009d.\u0011ur\u001aø\"sX\u0081Y\"¼q\u009aE1O,1JJõ½\u0080\u0097\u000f\u009f\u0010»ZO»dÑpèNù\u0012o!èòWHÄuæñ¤Ð\u001b[L\u0084áâ\u009dl\u0080ë°=\u008e»\u0098\u0016OÖÌ¿\u0011¼\u008fvÃv\u0096·`QæP\u0086õ¥Ï©;Íá.×õ\u000e5\u0014Øðj\u0089\u0083\u0080e\u009c³Ê\u0097r\u0084E\u001d\u0091\u0094\u0016LÃ@³X'.â¬\u007fÒ1\u001eÿ¦r£\u0098C\u0082·W\u0003³ô¬è\u0006\u008b@Û¸\u0087·Î4\u000b9\u008b¢4ßzÔ5\u001a#á\u008f{øp.b7çÐC%Ü.ñ\u008a6ÎêY\u0018Su\r³¦ÙÇÂeÁ÷¯¶\u0005\u000bØk\u001dÅb[\u000eüj \u0091&\u0005«ÍÚû\u0007Ð$¢ð1Ç¾p\u0094O)\u001c\u0080e,Q¦úK\u0096}²\u0012\u0083P\u001bô(Ù7\u009c\u0082ÉÛÏÍæ¤fyÌï¦X,\u001c\u0099.¾Äm¯V\u008b\u0005LØ\u009e^_¦F®\u0012\u001d\u0084`\u0002È\u0091\u001dk\"Ì\u0097\bõ\u001eMú¾\u001eûkù4±æRHm\u0094ó±E\u0000\u0082ò%¡Á\u009cÉ×\u0082(3['ùs\u0019V÷[1ädPmýbU¼<>¼E]ÉÄ\u001e\u0099\u001cËÜ]=·\u001ds¸M\u00ad8\u0096\u0018:Ìº\rSß\u0018Qý\\\u008cÉ\u0084LBøT«í4DV\u001dÖ &&ª*\u0016*¯böÓÍ~1\u001fLn\u0005xû\u008aQ\u0083+t\u008c,¢\u0007V¢\u0096Ï ÉÀµ\u001e\u0003Ü\r(×h¥A\u0089\u0084\u0094\u0082¦\u009dæÜÝõ\u008dZ§\u0097¼ë\u001el\u0000Á@£\u0087\u0016´©}ïZ\u0006 \u0098Y\u000f\f@\\^2ÚR\u0088£|;éWÀP\u009e\u0017GgzÉü»R\u001fEI¹Ñ´¦Í»\u0011\u0090d\u009av~[\u000e´\fãõY\u0093\u008aÞ\u009bR \u0096'_}\u008c\u009a\u0091:m;\u009bX±Ú¥/Z\u0018²zê{ïwÏÄuEtoÑÌ@i¾\n³n\u001b8úÅ~ýFlÀ]´§\u008b\u001f-\u009d\u0003\u0091G\u009fÓ÷sJjH3ÕÈ«+¡/+µ\u0086\u0096\u0006P¹#R\u008fQP0\u0091Ë\u008edY\u001bÂV*èÛP`0.Í\u008aÛÒÜ¶\u0019\u009ba²Â$\u0015<[¬k\u0010%¤\u0006#÷ÓÂoâ\u008d\rd\t£\u009aä¶Y»,@\tFªÅNîOò\u0010Ú¥\u0087£õ\u0014\u0018í\u0085¨@uE>ÛU\u0018³+Ø\u0017¬Tî|Ð\u0012m\u001cp\u001a \u0016E´²\u0095EY¢q@úZà7\rS\nM\rA¢Ü\u008eúµ\"k\fªL÷\u0098V\u0013\u009cúÐË¯\u0014sz\u0010\u0013V2v\u008fãW<S\u001c9ú\u0012WØ4\u0097\u001dêÓG.×y¼Ý°ýè\u001cÕ(\u0005ýÖa\u001fK\u0007±\u0096,Õù`\u009e¡\u008b\u0097äì\u00995\u0006Ëc\u0019\u009ci\u008e²á\u0089m\u0081\u001cE¶´Òï¸ D\u0096µ\u0013¬\u001aI\"d\u0006\u008cÖa\u001aízÛ1óØ;\u000bhÊÇCõ\rvøe\u007f";
      int var30 = "ÌÍ#\u0018Ø~oê\u009e¦\u008a>ÉßúàçEêj\u0006Èêí\u001852SØÏë/v¨\u0005Ä\u0092u\u001f5@ÝÐöÐæex¦ªèÄ½\u0084!\u0007\u0099\u0093\u007f&aÖ\u0015JoÒª\u009aé}\u0001<Ó\u0095\u000fw\u0094ÛÓw«\u0012\u0013OÞ\u0094\u0000{`SË*ÿÚïÔQG\t\u0007\u0010ß9Í  J\u0089ùÁû¹Ùú+áHÞkHbH§ü7\u008fêÒ×\u007f\u0001J\u009fÍ\u008aó·é ÛN\u000eÏ\u0007¶ê\u001b³\u008d,áÐ\\X&\u0005)½Qâ\u0091zVdÜ\u0010ÃUÔãS@\u000f¾úz\u0014Ócoò¨ÀùÚø\u0097\u0081`ç·i·áwü\u0088¥Þ*\u0016\u0017Ê¯m[OdÖÑpIð!Û-å¸ÀN¦\u009f/\u0015\u0004\u0082÷-tÚÓý\u009dÁ\u0018¯ \u009a÷dßI\u0094\rÜd¹\u001d\u0082ÜrÄÝÐ\u0002Æ5¸å)|\u0094è\u008bÉÍ'\u0017Ð(²Wf\u0019õH§@ìã\u008eð\u001a@+á\u0089né¢Âçï\u008eÄUf\u008ejâ\u008aYK\u0084\u0019ðÞDñJ(\u0001nô:Iyf3áï¦\"X\u0013à¤.d^ý\u008a|øèñ61/\u008b5\u0082~îì\u0089?C5Ã¬\u0010À£sÈO\b\u0018ÅÑÇ3P\u0093¥â| òÏÐ65\bÕ\u0097W\u0004©\u001c\u0086 \u0001K\u008b_&&\"5\u001f\u001d\u0006\u00ad³ú!çg;@\u008aUÎ\u0088f°µô\u0002Þ\u0019zº \u008bzChF\u0010t\u0086/ÒÓSB²ùëÇóÕmq\u000bÜä\u0016\tt\f.¼3Ë\u009b²Y\u0018~Á(\u0085«äÖ\u0088®å\u008bZ)å@®k\nEF\u008fzie\u00139\u00adV´}ÚX\u0092Ñ¬#\u009e\u0098KÊW\u001cxÁ\u0017\u0018_«\u000b\u0081@\u0017¯ÎQËßU\u0012\"ªEmq°\u0018\u0087\tâ\u0011\"oÉ4N\u0084¹qÅ(H\u008d-L>¨µ\u0099°\u0017¦,\u0016\"1è\u000e\u0013\u009bÁ7¦ôð\"\u000f\u0082Þ\u0005O\u0089A\u001a\u0096\u0084\u009cÿÉ|Ö0 Ö b£,\u0095þÉó.~eê\u0095-I\u000fê#|\f\u0097*¯øþ\u0080Þ«£Þ\u0012<\\8÷·ïuM°ÉAáx:n@*@BjPØÔ,\u001ao·\u0082\u008aóR\u0014éµâ\u0002uÔ.\u0002$\u000fîx÷Y·û\u0082J·/Ñ}uOE®\u0098Æ\u0019Nô\n\u008eb^>ú\u0005\u0096+ÿ\u0096a-ãw\u0005+@>Zúy!3`ÃÙñ\u0093M-\u0093\u0007\rsô6ß\"\t\u0088±\u0093ô§'\u00ad\u0002¿êó;XcY\u009dJæf\u0088àâ\u000fK5Ëg=\u0014§\u0013½Ù2)\u0019y\u0087q\u0000¤Æ Ñ_S1&\u008f´\u000b\r`)Êì\u009c\u000eD\u00973T*[wb{\u008b\u000flFb\u0094?ï@»tj0\u0012V\u0081@\u001a5râö\u0085é\u0014\u0005\u0085ÖJü6HA¶w\u0084\u0082mÚ0P\u0087I£6\u0016õB¶ö\u0094W±ç\u0088ø×À®\u0017¦Çxõ.\u00163ìo\u0002Õg= e©b\u007fñ³\u0004Õ\u0017vÙ]ü¦G\u009e$\u001eñp{\u001ciê\u0084ôPÔ»,*â@rG\u0086\u0004{^\u0090µé\u0090Yí+1\u008fØ\u0098\u0097\u0017ÆÝS¿½½ã\u001a¸Ü\u0001\b\u00904²ôý\u0017wðF\u001d\u0081 5\u008e¦ù\u0005â+5ãÊD\u009csð:eJÓ\u0003ÕN@Þ\"Ä¨\u008có\u0006¹´\u0000ËN¬\u0006\nÅNhhÜVoK«EZÏyÓ`ß\u001dÍÉh\bu\u0091Û\u00834\u0088ï#$ÿZj\u000fyûy\u0095Ö\u0088\u009cx;{k`Íµ<\u0018\u0084\u00066aN)\u001e¡§®>qjïo4Èt\u008f$¡Æ\u001d\u0013@¶\\®\u0091kT\u0082È-\u0087\f\u0096Y<tá2ØýLR&rÂ&'£6ù\u001c?\u0007æÅiÏ\u0091Õ\u000fÁHâÎ¹ã\u0092\u0000¶ÍpÍð`\u0001ù<ïùq\u0095\u008ak#\u0098 \u0000\u0013\u0092>Ü¤©\u0001-^\u0004æ\u0010M\\\u0092\u0016\u001aÒI¤Ô\u0013Lo\u00adÀ\u0002\u001agL´H\u001f\u0002WÄ0)ZÔØøe\u0081è_K\bclÁ÷À(\u0087{õM\u0094BIÍ\u0092~']\u001e\u001dôÂ5\tO_)+iR\u0004\n\u0094\u001dø³ðKi\u0017{ÞÄVºQ/ip\u001fºEi?·\u009d\u0010yAcPsx]\f¬A\u001a¹´]I\u0015@x¥\u001cîÁDG\u0098ÖÅHgÇª¸®ÙFë.á\u0015H$\u0098×{{æQ\u0004§±d+^AÇs0\rF¡/\u0010qc;2ÿK\u0088\u0083ê\u009d\u009fX\u008b¶:\t¿\u009c.H\u0001\u009dPÎ³¾Ù\u0093\u009c«©Ä\u008c\u0099Æ\"\u0001·Lµ\u0080á\u009cÑ~ÈÐ*\u001c×\u000f¯61#iõY\u0083\tXJ\u0007\u009d.\u0011ur\u001aø\"sX\u0081Y\"¼q\u009aE1O,1JJõ½\u0080\u0097\u000f\u009f\u0010»ZO»dÑpèNù\u0012o!èòWHÄuæñ¤Ð\u001b[L\u0084áâ\u009dl\u0080ë°=\u008e»\u0098\u0016OÖÌ¿\u0011¼\u008fvÃv\u0096·`QæP\u0086õ¥Ï©;Íá.×õ\u000e5\u0014Øðj\u0089\u0083\u0080e\u009c³Ê\u0097r\u0084E\u001d\u0091\u0094\u0016LÃ@³X'.â¬\u007fÒ1\u001eÿ¦r£\u0098C\u0082·W\u0003³ô¬è\u0006\u008b@Û¸\u0087·Î4\u000b9\u008b¢4ßzÔ5\u001a#á\u008f{øp.b7çÐC%Ü.ñ\u008a6ÎêY\u0018Su\r³¦ÙÇÂeÁ÷¯¶\u0005\u000bØk\u001dÅb[\u000eüj \u0091&\u0005«ÍÚû\u0007Ð$¢ð1Ç¾p\u0094O)\u001c\u0080e,Q¦úK\u0096}²\u0012\u0083P\u001bô(Ù7\u009c\u0082ÉÛÏÍæ¤fyÌï¦X,\u001c\u0099.¾Äm¯V\u008b\u0005LØ\u009e^_¦F®\u0012\u001d\u0084`\u0002È\u0091\u001dk\"Ì\u0097\bõ\u001eMú¾\u001eûkù4±æRHm\u0094ó±E\u0000\u0082ò%¡Á\u009cÉ×\u0082(3['ùs\u0019V÷[1ädPmýbU¼<>¼E]ÉÄ\u001e\u0099\u001cËÜ]=·\u001ds¸M\u00ad8\u0096\u0018:Ìº\rSß\u0018Qý\\\u008cÉ\u0084LBøT«í4DV\u001dÖ &&ª*\u0016*¯böÓÍ~1\u001fLn\u0005xû\u008aQ\u0083+t\u008c,¢\u0007V¢\u0096Ï ÉÀµ\u001e\u0003Ü\r(×h¥A\u0089\u0084\u0094\u0082¦\u009dæÜÝõ\u008dZ§\u0097¼ë\u001el\u0000Á@£\u0087\u0016´©}ïZ\u0006 \u0098Y\u000f\f@\\^2ÚR\u0088£|;éWÀP\u009e\u0017GgzÉü»R\u001fEI¹Ñ´¦Í»\u0011\u0090d\u009av~[\u000e´\fãõY\u0093\u008aÞ\u009bR \u0096'_}\u008c\u009a\u0091:m;\u009bX±Ú¥/Z\u0018²zê{ïwÏÄuEtoÑÌ@i¾\n³n\u001b8úÅ~ýFlÀ]´§\u008b\u001f-\u009d\u0003\u0091G\u009fÓ÷sJjH3ÕÈ«+¡/+µ\u0086\u0096\u0006P¹#R\u008fQP0\u0091Ë\u008edY\u001bÂV*èÛP`0.Í\u008aÛÒÜ¶\u0019\u009ba²Â$\u0015<[¬k\u0010%¤\u0006#÷ÓÂoâ\u008d\rd\t£\u009aä¶Y»,@\tFªÅNîOò\u0010Ú¥\u0087£õ\u0014\u0018í\u0085¨@uE>ÛU\u0018³+Ø\u0017¬Tî|Ð\u0012m\u001cp\u001a \u0016E´²\u0095EY¢q@úZà7\rS\nM\rA¢Ü\u008eúµ\"k\fªL÷\u0098V\u0013\u009cúÐË¯\u0014sz\u0010\u0013V2v\u008fãW<S\u001c9ú\u0012WØ4\u0097\u001dêÓG.×y¼Ý°ýè\u001cÕ(\u0005ýÖa\u001fK\u0007±\u0096,Õù`\u009e¡\u008b\u0097äì\u00995\u0006Ëc\u0019\u009ci\u008e²á\u0089m\u0081\u001cE¶´Òï¸ D\u0096µ\u0013¬\u001aI\"d\u0006\u008cÖa\u001aízÛ1óØ;\u000bhÊÇCõ\rvøe\u007f"
         .length();
      char var27 = '(';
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
                     g = new String[49];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[9];
                     int var14 = 0;
                     String var15 = "\u009dÚt\u0011åð{\u009aæ5 ¢¦\u000f\u0006T\u0085dèTÑ«F\"`î«EJ\u0085\u0000\u0000Q°^rZJôùð8u¾X\u009bVúìS·\u0081Ôr\u0089K";
                     int var16 = "\u009dÚt\u0011åð{\u009aæ5 ¢¦\u000f\u0006T\u0085dèTÑ«F\"`î«EJ\u0085\u0000\u0000Q°^rZJôùð8u¾X\u009bVúìS·\u0081Ôr\u0089K"
                        .length();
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
                                    m = new Integer[9];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[19];
                                    int var3 = 0;
                                    String var4 = "Ä\u0005z\u001bî½Àã°þ\u0013\r¯\f\u0088\u0087ÿ£[ÔØ \u0004\u0098ÚhXþ\f´_´E\u0091m\u001f\u0086·{$Q£r½C6s½\u0003Óqp\u0089}al(\u0012iÑq\\&q\u0012\u0002Nh\u0096?ºW-Z\n½Wð\u008e¿\u001bÉòÞ_½B\u0000\u0099Tm\u0094-\f§\u009a\u008fQe0VéÌ\u0094ÂP8ÂA2RÊjS½Á\u0011Ñ\u001d&O>.ºÛý;;\u0087\u0010Æ'ñ\u008d\u0086\f";
                                    int var5 = "Ä\u0005z\u001bî½Àã°þ\u0013\r¯\f\u0088\u0087ÿ£[ÔØ \u0004\u0098ÚhXþ\f´_´E\u0091m\u001f\u0086·{$Q£r½C6s½\u0003Óqp\u0089}al(\u0012iÑq\\&q\u0012\u0002Nh\u0096?ºW-Z\n½Wð\u008e¿\u001bÉòÞ_½B\u0000\u0099Tm\u0094-\f§\u009a\u008fQe0VéÌ\u0094ÂP8ÂA2RÊjS½Á\u0011Ñ\u001d&O>.ºÛý;;\u0087\u0010Æ'ñ\u008d\u0086\f"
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
                                                   q = new Long[19];
                                                   fd_6A_1284 = C_17_71.m_6_R1(
                                                      new BlockFace[]{BlockFace.NORTH, BlockFace.EAST, BlockFace.WEST, BlockFace.SOUTH}
                                                   );
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "]È\u009flmâw\u0085ãh¶hG8-\u0095";
                                                var5 = "]È\u009flmâw\u0085ãh¶hG8-\u0095".length();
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

                                 var15 = "è\u0015ºÞH\u0004·nuU.¤J.Ú\u008e";
                                 var16 = "è\u0015ºÞH\u0004·nuU.¤J.Ú\u008e".length();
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

                  var28 = ";\\ÎvËæ1Ø\u0080\u000f~y¼ó\u0006±7|\u009co\n\u0019?¯\u0010\u0092\u0097Bï+I¹å°ÞNA\u009cÿÍ§";
                  var30 = ";\\ÎvËæ1Ø\u0080\u000f~y¼ó\u0006±7|\u009co\n\u0019?¯\u0010\u0092\u0097Bï+I¹å°ÞNA\u009cÿÍ§".length();
                  var27 = 24;
                  var36 = -1;
            }

            var37 = var28.substring(++var36, var36 + var27);
            var10001 = 0;
         }
      }
   }

   public static void m_6_2762(int var0) {
      fd_6v_1301 = var0;
   }

   public static int m_6_2763() {
      return fd_6v_1301;
   }

   public static int m_2_2764() {
      int var0 = m_6_2763();

      try {
         return var0 == 0 ? 21 : 0;
      } catch (ls var1) {
         throw a(var1);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26461;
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
            throw new RuntimeException("me/rerere/matrix/_/ge", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ge" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 806;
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
            throw new RuntimeException("me/rerere/matrix/_/ge", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/ge" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23834;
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
            throw new RuntimeException("me/rerere/matrix/_/ge", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/ge" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
