package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_0U_31;
import me.rerere.matrix.C__.C_0e_42;
import me.rerere.matrix.C__.C_0r_55;
import me.rerere.matrix.C__.C_1W_90;
import me.rerere.matrix.C__.C_2y_175;
import me.rerere.matrix.C__.C_4Q_205;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ClickEvent.Action;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Vehicle;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.block.BlockPhysicsEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.player.PlayerAnimationType;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.event.player.PlayerToggleSprintEvent;
import org.bukkit.event.player.PlayerVelocityEvent;
import org.bukkit.event.player.PlayerFishEvent.State;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.event.vehicle.VehicleExitEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.util.Vector;

public class fg implements Listener {
   public static boolean fd_2_1262;
   private static final Set fd_6_1263;
   private static final Set fd_0_1264;
   private static final long a = aq.a(-8670310873286380570L, -7043375521057943416L, MethodHandles.lookup().lookupClass()).a(129190509753758L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;
   private static final Object[] i = new Object[74];
   private static final String[] j = new String[74];

   public fg() {
      long var1 = a ^ 117473972322198L;
      super();
      if (hi.fd_6v_1371.size() != 0) {
         Matrix.m_x_R0().getLogger().warning(a(26906, 2889599342906052853L ^ var1));

         for (Method var6 : this.getClass().getDeclaredMethods()) {
            if (var6.getParameterCount() == 1 && hi.fd_6v_1371.containsKey(var6.getParameterTypes()[0].getSimpleName())) {
               EventHandler var7 = var6.getAnnotation(EventHandler.class);
               InvocationHandler var8 = Proxy.getInvocationHandler(var7);

               try {
                  Class var10000 = var8.getClass();
                  Field var9 = var10000.getDeclaredField(a_.c(var10000, a(19680, 6453814671471719743L ^ var1)));
                  var9.setAccessible(true);
                  Map var10 = (Map)var9.get(var8);
                  EventPriority var11 = (EventPriority)hi.fd_6v_1371.get(var6.getParameterTypes()[0].getSimpleName());
                  var10.put(a(12071, 6868739106884638441L ^ var1), var11);
                  Matrix.h(m_5_2679(new Object[]{var6.getParameterTypes()[0].getSimpleName(), var11.name()}));
               } catch (NoSuchFieldException | IllegalAccessException var12) {
                  var12.printStackTrace();
               }
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
   public void m_6_2682(@NotNull EntityShootBowEvent var1) {
      long var2 = a ^ 43027491172473L;
      long var4 = var2 ^ 119646317663483L;
      if (var1.getEntity() instanceof Player) {
         Player var6 = (Player)var1.getEntity();
         mk var7 = Matrix.m_x_R0().m_h_R5().h(var6.getUniqueId());
         if (var7 == null) {
            return;
         }

         for (kf var9 : var7.m_h_R5().h()) {
            if (var9.m_h_R1().m_h_R1() && !var7.h(var9.m_h_R1()) && var9.m_h_R1().h(var6.getWorld())) {
               var9._/* $VF was: 6 */(var1, var4);
            }
         }
      }
   }

   @EventHandler
   public void m_6_2683(@NotNull EntityDamageByEntityEvent var1) {
      if (var1.getEntity() instanceof Player) {
         Player var2 = (Player)var1.getEntity();
         if (var1.getDamager() instanceof LivingEntity) {
            mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
            if (var3 != null) {
               for (kf var5 : var3.m_h_R5().h()) {
                  if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
                     try {
                        var5.h(var1);
                     } catch (Exception var7) {
                        var7.printStackTrace();
                        System.out.println(m_0_2692(new Object[]{var5.m_h_R1().m_h_R2()}));
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
   public void m_6_2684(@NotNull BlockDamageEvent var1) {
      Player var2 = var1.getPlayer();
      mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
      if (var3 != null) {
         for (kf var5 : var3.m_h_R5().h()) {
            if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
               var5._/* $VF was: 6 */(var1);
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.LOW)
   public void m_0_2685(@NotNull EntityDamageByEntityEvent var1) {
      long var2 = a ^ 81580094931467L;
      long var4 = var2 ^ 106868037038950L;
      long var6 = (var2 ^ 102214826440288L) >>> 8;
      int var8 = (int)((var2 ^ 102214826440288L) << 56 >>> 56);
      if (var1.getDamager() instanceof Player) {
         Player var9 = (Player)var1.getDamager();
         mk var10 = Matrix.m_x_R0().m_h_R5().h(var9.getUniqueId());
         if (var10 != null) {
            var10.m_3_3180(new Object[0]);
            if (!var9.hasMetadata(a(20511, 6129684936595903560L ^ var2))) {
               for (kf var12 : var10.m_h_R5().h()) {
                  if (var12.m_h_R1().m_h_R1() && !var10.h(var12.m_h_R1()) && var12.m_h_R1().h(var9.getWorld())) {
                     try {
                        if (var1.getEntity() instanceof LivingEntity) {
                           var12._/* $VF was: 2 */(var4, var1);
                        }

                        var12._/* $VF was: 6 */(var6, var1, (byte)var8);
                     } catch (Exception var14) {
                        var14.printStackTrace();
                        System.out.println(m_6_R0(new Object[]{var12.m_h_R1().m_h_R2()}));
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void m_6_2686(@NotNull PlayerRespawnEvent var1) {
      Player var2 = var1.getPlayer();
      mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
      if (var3 != null) {
         for (kf var5 : var3.m_h_R5().h()) {
            if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
               var5.h(var1);
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
   public void m_6_2687(@NotNull EntityRegainHealthEvent var1) {
      long var2 = a ^ 94217349760201L;
      long var4 = (var2 ^ 44701507933093L) >>> 8;
      int var6 = (int)((var2 ^ 44701507933093L) << 56 >>> 56);
      if (var1.getEntityType() == EntityType.PLAYER) {
         Player var7 = (Player)var1.getEntity();
         mk var8 = Matrix.m_x_R0().m_h_R5().h(var7.getUniqueId());
         if (var8 == null) {
            return;
         }

         for (kf var10 : var8.m_h_R5().h()) {
            if (var10.m_h_R1().m_h_R1() && !var8.h(var10.m_h_R1()) && var10.m_h_R1().h(var7.getWorld())) {
               var10._/* $VF was: 6 */(var1, var4, (byte)var6);
            }
         }
      }
   }

   @EventHandler
   public void m_2_2689(PlayerFishEvent var1) {
      long var2 = a ^ 106303171666999L;
      long var4 = var2 ^ 100862099134588L;
      if (var1.getState() == State.CAUGHT_ENTITY && var1.getCaught() != null && var1.getCaught() instanceof Player) {
         Player var6 = (Player)var1.getCaught();
         mk var7 = Matrix.m_x_R0().m_h_R5().h(var6.getUniqueId());
         if (var7 == null) {
            return;
         }

         Vector var8 = var1.getPlayer().getLocation().toVector().subtract(var1.getCaught().getLocation().toVector()).multiply(0.1).multiply(1.2);
         var7.m_h_R7().m_2_R0(new Object[]{var8, var4});

         for (kf var10 : var7.m_h_R5().h()) {
            if (var10.m_h_R1().m_h_R1() && !var7.h(var10.m_h_R1()) && var10.m_h_R1().h(var6.getWorld())) {
               var10._/* $VF was: 6 */(var1);
            }
         }
      }
   }

   @EventHandler
   public void m_6_2690(@NotNull VehicleEnterEvent var1) {
      long var2 = a ^ 22303857649800L;
      long var4 = var2 ^ 32424453691087L;
      if (var1.getEntered() instanceof Player) {
         Player var6 = (Player)var1.getEntered();
         mk var7 = Matrix.m_x_R0().m_h_R5().h(var6.getUniqueId());
         if (var7 != null) {
            for (kf var9 : var7.m_h_R5().h()) {
               if (var9.m_h_R1().m_h_R1() && !var7.h(var9.m_h_R1()) && var9.m_h_R1().h(var6.getWorld())) {
                  var9._/* $VF was: 6 */(var1, var4);
               }
            }
         }
      }
   }

   @EventHandler
   public void m_6_2691(BlockFromToEvent var1) {
      Matrix.m_x_R0().m_h_R17().m_6_3662(var1.getBlock());
   }

   @EventHandler(priority = EventPriority.LOW)
   public void m_6_2693(@NotNull PlayerMoveEvent var1) {
      long var2 = a ^ 71269569633470L;
      long var4 = var2 ^ 54894363072460L;
      long var6 = (var2 ^ 8980444577133L) >>> 8;
      int var8 = (int)((var2 ^ 8980444577133L) << 56 >>> 56);
      Player var9 = var1.getPlayer();
      Location var10 = var1.getFrom();
      Location var11 = var1.getTo();
      if (C_4Q_205.m_2_1784(new Object[]{var10}) && C_4Q_205.m_2_1784(new Object[]{var11})) {
         if (!m_6_R1(new Object[]{var1.getFrom().getYaw()}) || !m_6_R1(new Object[]{var1.getTo().getYaw()})) {
            var1.setCancelled(true);
            var1.setTo(var10);
         } else if (var11.getWorld().equals(var10.getWorld())) {
            if (!var9.isDead()) {
               if (C_0U_31.m_2_339(var11.getWorld(), var11.getX(), var11.getZ())) {
                  if (C_0U_31.m_2_339(var10.getWorld(), var10.getX(), var10.getZ())) {
                     mk var12 = Matrix.m_x_R0().m_h_R5().h(var9.getUniqueId());
                     if (var12 != null) {
                        var12.m_3_3180(new Object[0]);
                        if (jv.chunkSize.m_h_R1()) {
                           var12.m_h_R8().height = C_0e_42.m_6_402(var10, var11, var6, (byte)var8, var9, var12);
                        } else {
                           var12.m_h_R8().height = new sa(
                              false, false, false, new mb(var10.toVector(), var11.toVector(), fd_0_1264, false, false, false, fd_0_1264)
                           );
                        }

                        var12.m_h_R8().length = (boolean)b(18302, 5762480424304162223L ^ var2);
                        if (fd_2_1262) {
                           Vector var13 = var11.toVector().subtract(var10.toVector());
                           C_2y_175 var14 = var12.m_6_R11(new Object[0])
                              .m_6_199(new C_0r_55(var12, var13, var12.m_h_R8().fd_0_1588, var1.getFrom(), var1.getTo(), var11.getYaw()), var4);
                           var12.m_h_R8().fd_0_1588 = var14.m_2_R2(new Object[0]);
                        }

                        try {
                           for (kf var17 : var12.m_h_R5().h()) {
                              if (var17.m_h_R1().m_h_R1() && !var12.h(var17.m_h_R1()) && var17.m_h_R1().h(var9.getWorld())) {
                                 var17.h(var1, var10, var11);
                              }
                           }
                        } catch (Exception var15) {
                           var15.printStackTrace();
                        }

                        var12.m_1_R2(new Object[]{oa.m_0_3247(var9)});
                     }
                  }
               }
            }
         }
      } else {
         var1.setCancelled(true);
         var1.setTo(var10);
      }
   }

   @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
   public void m_6_2695(@NotNull InventoryClickEvent var1) {
      if (var1.getWhoClicked() instanceof Player) {
         Player var2 = (Player)var1.getWhoClicked();
         mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
         if (var3 == null) {
            return;
         }

         for (kf var5 : var3.m_h_R5().h()) {
            if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
               var5.h(var1);
            }
         }
      }
   }

   @EventHandler
   public void m_0_2696(PlayerJoinEvent var1) {
      long var2 = a ^ 127969372889505L;
      long var4 = var2 ^ 91727383650448L;
      if (sl.threshold.m_2_R1(new Object[]{var4}) && Bukkit.getOnlinePlayers().size() > b(5889, 3204386206036564174L ^ var2)) {
         Matrix.m_x_R0().getLogger().warning(m_3_2694(new Object[]{var1.getPlayer().getName()}));
         Matrix.m_x_R0().getLogger().warning(a(25833, 6283185256164721426L ^ var2));
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void m_6_2697(@NotNull PlayerAnimationEvent var1) {
      long var2 = a ^ 120238929338380L;
      long var4 = var2 ^ 83540997243618L;
      Player var6 = var1.getPlayer();
      if (var1.getAnimationType() == PlayerAnimationType.ARM_SWING) {
         mk var7 = Matrix.m_x_R0().m_h_R5().h(var6.getUniqueId());
         if (var7 != null) {
            var7.m_3_3180(new Object[0]);

            for (kf var9 : var7.m_h_R5().h()) {
               if (var9.m_h_R1().m_h_R1() && !var7.h(var9.m_h_R1()) && var9.m_h_R1().h(var6.getWorld())) {
                  var9._/* $VF was: 6 */(var1, var4);
               }
            }
         }
      }
   }

   public void m_2_2698(@NotNull VehicleEnterEvent var1) {
      if (var1.getEntered() instanceof Player) {
         Player var2 = (Player)var1.getEntered();
         mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
         if (var3 != null) {
            var3.m_h_R7().h(1.0, 1.0, 1.0);
         }
      }
   }

   @EventHandler
   public void m_6_2699(BlockPhysicsEvent var1) {
      Matrix.m_x_R0().m_h_R17().m_6_3662(var1.getBlock());
   }

   @EventHandler
   public void m_6_2701(@NotNull VehicleExitEvent var1) {
      if (var1.getExited() instanceof Player) {
         Player var2 = (Player)var1.getExited();
         mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
         if (var3 != null) {
            for (kf var5 : var3.m_h_R5().h()) {
               if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
                  var5.h(var1);
               }
            }
         }
      }
   }

   @EventHandler
   public void m_2_2702(@NotNull EntityDamageByEntityEvent var1) {
      if (var1.getEntityType() == EntityType.PLAYER && var1.getDamager().getType() == C_1W_90.fd_6_274.m_0_834(new Object[0])) {
         Player var2 = (Player)var1.getEntity();
         mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
         if (var3 != null) {
            var3.m_h_R7().h(0.5, 1.0, 0.5);
         }
      }
   }

   @EventHandler
   public void m_6_2703(@NotNull BlockPistonRetractEvent var1) {
      long var2 = a ^ 39260159823736L;
      long var4 = (var2 ^ 91672003893456L) >>> 8;
      int var6 = (int)((var2 ^ 91672003893456L) << 56 >>> 56);

      for (Block var8 : var1.getBlocks()) {
         for (Player var10 : oa.m_6_3250(var4, var8.getLocation(), (byte)var6)) {
            mk var11 = Matrix.m_x_R0().m_h_R5().h(var10.getUniqueId());
            if (var11 != null) {
               var11.m_h_R8().angle.m_6_3653(var8);
            }
         }
      }

      for (Player var13 : oa.m_6_3250(var4, var1.getBlock().getLocation(), (byte)var6)) {
         mk var14 = Matrix.m_x_R0().m_h_R5().h(var13.getUniqueId());
         if (var14 != null) {
            var14.m_h_R8().angle.m_6_3653(var1.getBlock());
         }
      }
   }

   @EventHandler
   public void m_6_2704(@NotNull PlayerItemHeldEvent var1) {
      long var2 = a ^ 108365458172700L;
      long var4 = (var2 ^ 85822671563151L) >>> 8;
      int var6 = (int)((var2 ^ 85822671563151L) << 56 >>> 56);
      Player var7 = var1.getPlayer();
      mk var8 = Matrix.m_x_R0().m_h_R5().h(var7.getUniqueId());
      if (var8 != null) {
         for (kf var10 : var8.m_h_R5().h()) {
            if (var10.m_h_R1().m_h_R1() && !var8.h(var10.m_h_R1()) && var10.m_h_R1().h(var7.getWorld())) {
               var10._/* $VF was: 6 */(var4, var1, (byte)var6);
            }
         }
      }
   }

   @EventHandler
   public void m_4_2705(@NotNull EntityDamageByEntityEvent var1) {
      if (var1.getEntity() instanceof Vehicle) {
         Vehicle var2 = (Vehicle)var1.getEntity();
         Player var3 = null;
         if (w.x(w.pitch)) {
            for (Entity var5 : var2.getPassengers()) {
               if (var5.getType() == EntityType.PLAYER) {
                  var3 = (Player)var5;
               }
            }
         } else {
            Entity var7 = var2.getPassenger();
            if (var7 != null && var7.getType() == EntityType.PLAYER) {
               var3 = (Player)var7;
            }
         }

         if (var3 != null) {
            mk var8 = Matrix.m_x_R0().m_h_R5().h(var3.getUniqueId());
            if (var8 == null) {
               return;
            }

            for (kf var6 : var8.m_h_R5().h()) {
               if (var6.m_h_R1().m_h_R1() && !var8.h(var6.m_h_R1()) && var6.m_h_R1().h(var3.getWorld())) {
                  var6._/* $VF was: 0 */(var1);
               }
            }
         }
      }
   }

   @EventHandler
   public void m_6_2706(@NotNull BlockExplodeEvent var1) {
      var1.blockList().forEach(Matrix.m_x_R0().m_h_R17()::m_6_3662);
   }

   static {
      long var25 = a ^ 102873690745032L;
      a();
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var25 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[36];
      int var21 = 0;
      String var20 = ":\u0089¼Î,Ä\u001e\u0016\u0095!{C¹¤±Úõ¥àÛ$uÀ´£nÂt\u0082¿ºWh\u0017\u0090]û}\u0086\u0095\u0019ÕVBãH\u00163\u0010\u007fc[\u0096\u0012\u0018pû\u0099õ\b\\©\u001a\u009cè\u0097>Í\u0082Æ\u009b \u0085]\u0019Ü\u001aWÓ®\bÆR\f\biÁ\u0098û\u0095RùW\u001bC áÇf«ç^\u008eÝò*þºÕ¼\u001e.{µ\"àg\u0019\u008c¸õ½\f\u0085ø6éA~ ô\u009aµ¶\u0004În\u0010D·\u0018Uçj«J\nÖ/\u000fgã\u001e\u009f ®Ú®°L\rN\u0007)M\u0090]\u0089}\u0012ª\u000eöà\u0013\u008dU1é\u001b\u001aiì£ñ%æ ùS\u0005åõÑÐ÷Íaþ@°\u0000\u0013\u009f8\u0019o@\u000fMa«fÍâ´\t\u009dsA(À4â}\u0085ÏT\u0088\u008dxã^jÎ:\u0087K\u009eÇòÎ\u0097Q xzPR>xPíìÝíiDqe~(Ïº\u001blfÁ\u008fDá\u000eFAî`\u000e¿ýnÛG(\u001fº6a.\u0001o\u0004¶8\fÿgEãÛ\u0004åò\u0018|2\u0083 \u009d\u0001\u0090êV\u001d¥0Ô²æK(îUì\u0083ÝËÍ(- ¥ðÈ\u0013Ä×í!\u0091¡U¾\u0016¿t®Q\u0088s\u009f\u0097\u009fmD\u0098*×\u0014o\u008d°\u009a±ùL÷6\u0007 ÷'5\u0002m®vöT\u008dkë\u0010\u009bUã¢Ñ\u001fm²LÄýºËCÕ7ü\b \u0010s§7þeB|Ñ\u001bN`¹/\u0006\u0097{0\u008fµcXµ\n¨u\u0017¤6ñ´äµ\u001f\u0097\u009e6×(×N\u0000\u0091üÃ©\u0097ãD\u00adùS \u0018 \u009e\fÂ\u0089*¨c¢\n\u0094j C\u0001«\u008e±\u0081gÈÊ~¥\u008d\u0004È cúY\"\rkÇÒæ¼\u0014\u008ae\u008d?ëØ Ð=\u0000\\ñg»´ØÐa°\u0087\u0011Üú\u0016î\u0013«ÎáBnÀåýAÑA\u008dª\u0010ÛH,\\v$,®òÞé\u009atñXÔ\u0010?\u00899Ö\f>\u0018\u0088\bVñ\u0090ñÙì, rÌ)?S\u00ad¶ G~\u00027(e#\u00173KÀ}²èc\u0017w¿æÌ\u0015&áx \t \u0094¦øk¥)Ny@»¨¾3Ä·£í\u0015\u0010\u0011ÀØÃ2@M\"(^³ ²@,gQäHá\u001c\u0086*\u0091\u001få×\u00141\u0007¹L¤wÂLì<\u0080º\u0011<\u0099\u0007\u0010ý{ØbU8Q£hÆ\tú\u009d\u0084o\u009a\u00101âR|\u001b\"1\u008eF\u0002ò\"\u0092^w®Xe\u0013É|@ÇcN\u008d\u0095¦K\u0096\u0097þq3\u0002SaÅ\u0001\u0092§b¾\u008f'¿\u009bB\u0098òa\u0019vÇ§¥È\u0000,å\u0085²¨j\fÊ?\u0001-ç)\u0084¼Þâ_UAEbÆ§\u008d« SA\u0097\u0089\u009ak>Ýó\u0095\u0098ô\rº=GÖÉ<\u0084\u00108\u0001C\u0091\u0095Ø¨E&æë¨Z2»\u009b\u0010g<xþÃ ÑôÏèæBÄõ\u0084\r@\u0091ïdUð\u0081Ã\u008a*Ê\u008f¥j\u008aZú[.ÿFåñ`àR\u009d\u0083Qu´àhÞ;Ìµ±è\u008a%\u009dp\u008d0³\u0099åÏ\r8Ü|\u0013ó\u001b²¥¯e_l\u001a½\u008e ¢Áv¾Q=\u0010\u0083\u0092ô\u0097\u0003=\u0007*j¤\u001bù\u0090\u0090Ø(v3v\u0019\u0097×\u009ce0 1v\u008dÎl\\}ìg,m«Góù\u0080\u008bXth<o´=Ç!åSfÙÓ\u000f0\u008d[\u009f7¯cT\u0015}£1\u0015¤K¯\u0094ñ\fï\u0010\u0084Ãm!Ä7-¹\u0097xkù:\u0005\u0010A\u000e°0¿\tö-ä\u008dÉÜ\u009c(Ý\u001cíËËLP\u0001çsäV\u008d\u0007ª&\u0012ê?\u001eÃ/X~Ç|\u0016ßSjqÆyË\u009aH\u000eÃ/\u0087 !J\tGMWm¨\u007f\u0087o\u00024\u0006aä½þ\u0017Ùñ@áx1t7,¡ù\u001f9\u0018\u0083\n%¼\u001bÓT·Ï\u0082\u0004©Q«QN;2\u0004d¿*m2\u0088ûO\rö#ô@\u0098\u0000\u001b²=\u001b¹U\u0087ðmÕ<rtìkÌ¤¶2\u0095\nAÄb\u008b\u0007cÇÁ>É\u0090n|\u0006§ú\br\u0016ÈH.Û\"Õ×\u001bù`rb\\Îø\u0086ßmÚî/;Öçh\u001a×áÍ\f\u00ad\u001cOÂê\u009aØ;ùÒnþ\u0085#\u0000n¥\u0001'\u001d!øQ®g\u0002\u0099¤Àk\u009bÝK±¾ÇÕ\u0098ÝZôôñ\u008c´\rIµ\rÞ;\u008d\u001f\u0089ÜX±(\nV,\u001a6*º\u0091wR?+>ò\u0007\u001b\u0093£¼Í\u0094ã\u001bä\u0096CUWØé:|¤ÁÓ.¥\u0005xÈ ,\u0004ø«\u008aR²°ÃÏ#ufÁio_±×ð\u0011?tM[\u0096Ï\u0090É@«¸";
      int var22 = ":\u0089¼Î,Ä\u001e\u0016\u0095!{C¹¤±Úõ¥àÛ$uÀ´£nÂt\u0082¿ºWh\u0017\u0090]û}\u0086\u0095\u0019ÕVBãH\u00163\u0010\u007fc[\u0096\u0012\u0018pû\u0099õ\b\\©\u001a\u009cè\u0097>Í\u0082Æ\u009b \u0085]\u0019Ü\u001aWÓ®\bÆR\f\biÁ\u0098û\u0095RùW\u001bC áÇf«ç^\u008eÝò*þºÕ¼\u001e.{µ\"àg\u0019\u008c¸õ½\f\u0085ø6éA~ ô\u009aµ¶\u0004În\u0010D·\u0018Uçj«J\nÖ/\u000fgã\u001e\u009f ®Ú®°L\rN\u0007)M\u0090]\u0089}\u0012ª\u000eöà\u0013\u008dU1é\u001b\u001aiì£ñ%æ ùS\u0005åõÑÐ÷Íaþ@°\u0000\u0013\u009f8\u0019o@\u000fMa«fÍâ´\t\u009dsA(À4â}\u0085ÏT\u0088\u008dxã^jÎ:\u0087K\u009eÇòÎ\u0097Q xzPR>xPíìÝíiDqe~(Ïº\u001blfÁ\u008fDá\u000eFAî`\u000e¿ýnÛG(\u001fº6a.\u0001o\u0004¶8\fÿgEãÛ\u0004åò\u0018|2\u0083 \u009d\u0001\u0090êV\u001d¥0Ô²æK(îUì\u0083ÝËÍ(- ¥ðÈ\u0013Ä×í!\u0091¡U¾\u0016¿t®Q\u0088s\u009f\u0097\u009fmD\u0098*×\u0014o\u008d°\u009a±ùL÷6\u0007 ÷'5\u0002m®vöT\u008dkë\u0010\u009bUã¢Ñ\u001fm²LÄýºËCÕ7ü\b \u0010s§7þeB|Ñ\u001bN`¹/\u0006\u0097{0\u008fµcXµ\n¨u\u0017¤6ñ´äµ\u001f\u0097\u009e6×(×N\u0000\u0091üÃ©\u0097ãD\u00adùS \u0018 \u009e\fÂ\u0089*¨c¢\n\u0094j C\u0001«\u008e±\u0081gÈÊ~¥\u008d\u0004È cúY\"\rkÇÒæ¼\u0014\u008ae\u008d?ëØ Ð=\u0000\\ñg»´ØÐa°\u0087\u0011Üú\u0016î\u0013«ÎáBnÀåýAÑA\u008dª\u0010ÛH,\\v$,®òÞé\u009atñXÔ\u0010?\u00899Ö\f>\u0018\u0088\bVñ\u0090ñÙì, rÌ)?S\u00ad¶ G~\u00027(e#\u00173KÀ}²èc\u0017w¿æÌ\u0015&áx \t \u0094¦øk¥)Ny@»¨¾3Ä·£í\u0015\u0010\u0011ÀØÃ2@M\"(^³ ²@,gQäHá\u001c\u0086*\u0091\u001få×\u00141\u0007¹L¤wÂLì<\u0080º\u0011<\u0099\u0007\u0010ý{ØbU8Q£hÆ\tú\u009d\u0084o\u009a\u00101âR|\u001b\"1\u008eF\u0002ò\"\u0092^w®Xe\u0013É|@ÇcN\u008d\u0095¦K\u0096\u0097þq3\u0002SaÅ\u0001\u0092§b¾\u008f'¿\u009bB\u0098òa\u0019vÇ§¥È\u0000,å\u0085²¨j\fÊ?\u0001-ç)\u0084¼Þâ_UAEbÆ§\u008d« SA\u0097\u0089\u009ak>Ýó\u0095\u0098ô\rº=GÖÉ<\u0084\u00108\u0001C\u0091\u0095Ø¨E&æë¨Z2»\u009b\u0010g<xþÃ ÑôÏèæBÄõ\u0084\r@\u0091ïdUð\u0081Ã\u008a*Ê\u008f¥j\u008aZú[.ÿFåñ`àR\u009d\u0083Qu´àhÞ;Ìµ±è\u008a%\u009dp\u008d0³\u0099åÏ\r8Ü|\u0013ó\u001b²¥¯e_l\u001a½\u008e ¢Áv¾Q=\u0010\u0083\u0092ô\u0097\u0003=\u0007*j¤\u001bù\u0090\u0090Ø(v3v\u0019\u0097×\u009ce0 1v\u008dÎl\\}ìg,m«Góù\u0080\u008bXth<o´=Ç!åSfÙÓ\u000f0\u008d[\u009f7¯cT\u0015}£1\u0015¤K¯\u0094ñ\fï\u0010\u0084Ãm!Ä7-¹\u0097xkù:\u0005\u0010A\u000e°0¿\tö-ä\u008dÉÜ\u009c(Ý\u001cíËËLP\u0001çsäV\u008d\u0007ª&\u0012ê?\u001eÃ/X~Ç|\u0016ßSjqÆyË\u009aH\u000eÃ/\u0087 !J\tGMWm¨\u007f\u0087o\u00024\u0006aä½þ\u0017Ùñ@áx1t7,¡ù\u001f9\u0018\u0083\n%¼\u001bÓT·Ï\u0082\u0004©Q«QN;2\u0004d¿*m2\u0088ûO\rö#ô@\u0098\u0000\u001b²=\u001b¹U\u0087ðmÕ<rtìkÌ¤¶2\u0095\nAÄb\u008b\u0007cÇÁ>É\u0090n|\u0006§ú\br\u0016ÈH.Û\"Õ×\u001bù`rb\\Îø\u0086ßmÚî/;Öçh\u001a×áÍ\f\u00ad\u001cOÂê\u009aØ;ùÒnþ\u0085#\u0000n¥\u0001'\u001d!øQ®g\u0002\u0099¤Àk\u009bÝK±¾ÇÕ\u0098ÝZôôñ\u008c´\rIµ\rÞ;\u008d\u001f\u0089ÜX±(\nV,\u001a6*º\u0091wR?+>ò\u0007\u001b\u0093£¼Í\u0094ã\u001bä\u0096CUWØé:|¤ÁÓ.¥\u0005xÈ ,\u0004ø«\u008aR²°ÃÏ#ufÁio_±×ð\u0011?tM[\u0096Ï\u0090É@«¸"
         .length();
      char var19 = ' ';
      int var28 = -1;

      label56:
      while (true) {
         String var29 = var20.substring(++var28, var28 + var19);
         int var10001 = -1;

         while (true) {
            byte[] var24 = var16.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = a(var24).intern();
            switch (var10001) {
               case 0:
                  var23[var21++] = var40;
                  if ((var28 += var19) >= var22) {
                     b = var23;
                     c = new String[36];
                     g = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[3];
                     int var8 = 0;
                     String var9 = "±A3B»¤\u0099ôæô\u0094YkX\u001bs\u0003H\u001eÞb\u001dô\u0087";
                     int var10 = "±A3B»¤\u0099ôæô\u0094YkX\u001bs\u0003H\u001eÞb\u001dô\u0087".length();
                     byte var7 = 0;

                     do {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        var10001 = var8++;
                        long var13 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte[] var15 = var5.doFinal(
                           new byte[]{
                              (byte)(var13 >>> 56),
                              (byte)(var13 >>> 48),
                              (byte)(var13 >>> 40),
                              (byte)(var13 >>> 32),
                              (byte)(var13 >>> 24),
                              (byte)(var13 >>> 16),
                              (byte)(var13 >>> 8),
                              (byte)var13
                           }
                        );
                        long var10004 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var47 = -1;
                        var11[var10001] = var10004;
                     } while (var7 < var10);

                     e = var11;
                     f = new Integer[3];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 5925649687669119472L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var45 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var38 = -1;
                     h = var45;
                     fd_0_1264 = new HashSet();
                     fd_2_1262 = (boolean)b(5201, 6323220796310049525L ^ var25);
                     fd_6_1263 = new HashSet();
                     fd_6_1263.add(a(19470, 4363301355328266891L ^ var25));
                     fd_6_1263.add(a(17792, 4355264798883965719L ^ var25));
                     fd_6_1263.add(a(12960, 1166541960332614695L ^ var25));
                     return;
                  }

                  var19 = var20.charAt(var28);
                  break;
               default:
                  var23[var21++] = var40;
                  if ((var28 += var19) < var22) {
                     var19 = var20.charAt(var28);
                     continue label56;
                  }

                  var20 = "\u0089Ä:dkp\u009aiÅ9\u008c\u0092Î];\u0096ÖÖ\u008enëû?\u0094µ\u001e\n\u0019c\u00ad@ÓææíMÿÝ\u009a`Ä\u0007zë¯«ô²Ó|ÃÞ¸v±Õ\u0085Oõw7\"±ÖR\u008dR1\u0005ÄºbJXu(\u0003ñh\u0086Ò\b\u00967\u0000\rÅý´\u000fø\u0016¼øÊv,ûPÙçu\u0018³¦~\u008eúÈÒub\u0097jÏÑÐÜ\u009cV\u0080Àirr¢C\u0016»è\u0002ÐQHIµ\\Ù\u0093\u0012¡¹\u0090v\u008cc\u0090%¬ºrõ\u0010Ë\u008bN\u0017¬p\u0000\u009a«¹@¶\u008cE|\u0006";
                  var22 = "\u0089Ä:dkp\u009aiÅ9\u008c\u0092Î];\u0096ÖÖ\u008enëû?\u0094µ\u001e\n\u0019c\u00ad@ÓææíMÿÝ\u009a`Ä\u0007zë¯«ô²Ó|ÃÞ¸v±Õ\u0085Oõw7\"±ÖR\u008dR1\u0005ÄºbJXu(\u0003ñh\u0086Ò\b\u00967\u0000\rÅý´\u000fø\u0016¼øÊv,ûPÙçu\u0018³¦~\u008eúÈÒub\u0097jÏÑÐÜ\u009cV\u0080Àirr¢C\u0016»è\u0002ÐQHIµ\\Ù\u0093\u0012¡¹\u0090v\u008cc\u0090%¬ºrõ\u0010Ë\u008bN\u0017¬p\u0000\u009a«¹@¶\u008cE|\u0006"
                     .length();
                  var19 = 152;
                  var28 = -1;
            }

            var29 = var20.substring(++var28, var28 + var19);
            var10001 = 0;
         }
      }
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void m_6_2710(@NotNull PlayerVelocityEvent var1) {
      Player var2 = var1.getPlayer();
      mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
      if (var3 != null) {
         for (kf var5 : var3.m_h_R5().h()) {
            if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
               var5._/* $VF was: 6 */(var1);
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void m_6_2711(@NotNull PlayerItemConsumeEvent var1) {
      long var2 = a ^ 72686224498873L;
      long var4 = var2 ^ 40761224773000L;
      Player var6 = var1.getPlayer();
      mk var7 = Matrix.m_x_R0().m_h_R5().h(var6.getUniqueId());
      if (var7 != null) {
         for (kf var9 : var7.m_h_R5().h()) {
            if (var9.m_h_R1().m_h_R1() && !var7.h(var9.m_h_R1()) && var9.m_h_R1().h(var6.getWorld())) {
               var9._/* $VF was: 6 */(var1, var4);
            }
         }
      }
   }

   @EventHandler
   public void m_6_2712(@NotNull ChunkLoadEvent var1) {
      Chunk var2 = var1.getChunk();
      Matrix.m_x_R0().m_h_R0().m_6_2535(var2);
   }

   @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
   public void m_6_2714(@NotNull PlayerBedEnterEvent var1) {
      long var2 = a ^ 53791616210313L;
      long var4 = var2 ^ 79718248364801L;
      Player var6 = var1.getPlayer();
      mk var7 = Matrix.m_x_R0().m_h_R5().h(var6.getUniqueId());
      if (var7 != null) {
         for (kf var9 : var7.m_h_R5().h()) {
            if (var9.m_h_R1().m_h_R1() && !var7.h(var9.m_h_R1()) && var9.m_h_R1().h(var6.getWorld())) {
               var9._/* $VF was: 6 */(var4, var1);
            }
         }
      }
   }

   @EventHandler
   public void m_6_2718(@NotNull PlayerToggleSprintEvent var1) {
      Player var2 = var1.getPlayer();
      mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
      if (var3 != null) {
         for (kf var5 : var3.m_h_R5().h()) {
            if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
               var5.h(var1);
            }
         }
      }
   }

   public void m_2_2719(@NotNull AsyncPlayerChatEvent var1) {
      long var2 = a ^ 47067513594979L;
      long var4 = var2 ^ 76235936257096L;
      long var6 = var2 ^ 67817912849010L;
      if (c(c(var1, 753870580662711368L, var2), a(29229, 7028114645843660825L ^ var2), 753569645913048821L, var2)
         && c(
            c(c(var1, 750209116804675983L, var2), 754316344584978223L, var2), a(6287, 7080483617971124896L ^ var2), 753569645913048821L, var2
         )) {
         c(var1, true, 753585689770594420L, var2);
         c(var1, a(25378, 7151465425638506809L ^ var2), 750803824253072947L, var2);
         Player var8 = c(var1, 750209116804675983L, var2);
         c(var8, c(new Object[]{c(ChatColor.GREEN, 750729519669507950L, var2)}, 750170513703938353L, var2), 753022220562017602L, var2);
         TextComponent var9 = new TextComponent(c(new Object[]{c(new Object[]{var4}, 754012344315905412L, var2)}, 753442833592196893L, var2));
         c(var9, new ClickEvent(Action.SUGGEST_COMMAND, c(new Object[]{var4}, 754012344315905412L, var2)), 753682037480370899L, var2);
         c(c(var8, 753812151366062231L, var2), var9, 752846511840454539L, var2);
         TextComponent var10 = new TextComponent(c(new Object[]{c(new Object[]{var6}, 753331979571657831L, var2)}, 752876566550249920L, var2));
         c(var10, new ClickEvent(Action.SUGGEST_COMMAND, c(new Object[]{var6}, 753331979571657831L, var2)), 753682037480370899L, var2);
         c(c(var8, 753812151366062231L, var2), var10, 752846511840454539L, var2);
         c(var8, "", 753022220562017602L, var2);
         c(
            var8,
            c(
               new Object[]{
                  c(c(c(754278019018502195L, var2), 750408582139663781L, var2), 749887010019294035L, var2), c(752733104929294110L, var2)
               },
               752739207742900460L,
               var2
            ),
            753022220562017602L,
            var2
         );
         c(
            var8,
            c(
               new Object[]{
                  (String)c(
                     c(
                        c(
                           c(c(754155920917160728L, var2), 753295115600902070L, var2),
                           (Predicate<jv>)var0 -> !var0.m_h_R1(),
                           750097856946204825L,
                           var2
                        ),
                        jv::m_h_R2,
                        753728798291701545L,
                        var2
                     ),
                     c(",", 750295556210254981L, var2),
                     753433692322377937L,
                     var2
                  )
               },
               753957823328342118L,
               var2
            ),
            753022220562017602L,
            var2
         );
         boolean var10001 = c(c(754086138411248855L, var2), a(28669, 7361925375022747082L ^ var2), 753095403952680575L, var2) != null;
         Object[] var10004 = new Object[]{
            null, c(c(754086138411248855L, var2), a(23308, 2923250935296391482L ^ var2), 753095403952680575L, var2) != null
         };
         var10004[0] = var10001;
         c(var8, c(var10004, 749985147751442024L, var2), 753022220562017602L, var2);
      }
   }

   @EventHandler
   public void m_6_2720(@NotNull PlayerToggleFlightEvent var1) {
      Player var2 = var1.getPlayer();
      mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
      if (var3 != null) {
         for (kf var5 : var3.m_h_R5().h()) {
            if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
               var5.h(var1);
            }
         }

         var3.m_h_R7().h(0.0, 1.0, 0.0);
      }
   }

   @EventHandler
   public void m_6_2721(@NotNull PlayerFishEvent var1) {
      Player var2 = var1.getPlayer();
      mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
      if (var3 != null) {
         for (kf var5 : var3.m_h_R5().h()) {
            if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
               var5._/* $VF was: 2 */(var1);
            }
         }
      }
   }

   @EventHandler
   public void m_6_2723(@NotNull PlayerChangedWorldEvent var1) {
      Player var2 = var1.getPlayer();
      mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
      if (var3 != null) {
         if (var3.m_h_R8() != null) {
            var3.m_h_R8().damage = null;
            var3.m_h_R4().m_6_2856(null);
         }

         for (kf var5 : var3.m_h_R5().h()) {
            if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1())) {
               var5.h(var1);
            }
         }
      }
   }

   @EventHandler
   public void m_6_2724(@NotNull BlockPistonExtendEvent var1) {
      long var2 = a ^ 71706775406955L;
      long var4 = (var2 ^ 54852943830723L) >>> 8;
      int var6 = (int)((var2 ^ 54852943830723L) << 56 >>> 56);

      for (Block var8 : var1.getBlocks()) {
         for (Player var10 : oa.m_6_3250(var4, var8.getLocation(), (byte)var6)) {
            mk var11 = Matrix.m_x_R0().m_h_R5().h(var10.getUniqueId());
            if (var11 != null) {
               var11.m_h_R8().angle.m_6_3653(var8);
            }
         }
      }

      for (Player var13 : oa.m_6_3250(var4, var1.getBlock().getLocation(), (byte)var6)) {
         mk var14 = Matrix.m_x_R0().m_h_R5().h(var13.getUniqueId());
         if (var14 != null) {
            var14.m_h_R8().angle.m_6_3653(var1.getBlock());
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void m_6_2725(@NotNull BlockPlaceEvent var1) {
      long var2 = a ^ 107872891625913L;
      long var4 = (var2 ^ 76485654128300L) >>> 8;
      int var6 = (int)((var2 ^ 76485654128300L) << 56 >>> 56);
      if (var1.getClass() == BlockPlaceEvent.class) {
         if (rj.fd_6f_1661) {
            var1.setCancelled(true);
         }

         Player var7 = var1.getPlayer();
         mk var8 = Matrix.m_x_R0().m_h_R5().h(var7.getUniqueId());
         if (var8 != null) {
            var8.m_3_3180(new Object[0]);

            for (kf var10 : var8.m_h_R5().h()) {
               if (var10.m_h_R1().m_h_R1() && !var8.h(var10.m_h_R1()) && var10.m_h_R1().h(var7.getWorld())) {
                  var10._/* $VF was: 6 */(var4, var1, (byte)var6);
               }
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
   public void m_6_2726(@NotNull AsyncPlayerChatEvent var1) {
      long var2 = a ^ 129860608468807L;
      long var4 = var2 ^ 126370101023233L;
      Player var6 = var1.getPlayer();
      mk var7 = Matrix.m_x_R0().m_h_R5().h(var6.getUniqueId());
      if (var7 != null) {
         for (kf var9 : var7.m_h_R5().h()) {
            if (var9.m_h_R1().m_h_R1() && !var7.h(var9.m_h_R1()) && var9.m_h_R1().h(var6.getWorld())) {
               var9._/* $VF was: 6 */(var1, var4);
            }
         }
      }
   }

   @EventHandler
   public void m_6_2727(@NotNull PlayerDropItemEvent var1) {
      Player var2 = var1.getPlayer();
      mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
      if (var3 != null) {
         for (kf var5 : var3.m_h_R5().h()) {
            if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
               var5._/* $VF was: 6 */(var1);
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void m_6_2728(@NotNull BlockBreakEvent var1) {
      long var2 = a ^ 104713697207434L;
      long var4 = var2 ^ 108429031620659L;
      if (rj.fd_6C_1662) {
         var1.setCancelled(true);
      }

      Player var6 = var1.getPlayer();
      mk var7 = Matrix.m_x_R0().m_h_R5().h(var6.getUniqueId());
      if (var7 != null) {
         if (!var1.getBlock().hasMetadata(a(4728, 29556688769888392L ^ var2))) {
            if (var1.getClass() == BlockBreakEvent.class) {
               var7.m_3_3180(new Object[0]);

               for (kf var9 : var7.m_h_R5().h()) {
                  if (var9.m_h_R1().m_h_R1() && !var7.h(var9.m_h_R1()) && var9.m_h_R1().h(var6.getWorld())) {
                     var9._/* $VF was: 6 */(var4, var1);
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void m_6_2729(@NotNull PlayerTeleportEvent var1) {
      Player var2 = var1.getPlayer();
      mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
      if (var3 != null) {
         if (var1.getTo() != null) {
            for (kf var5 : var3.m_h_R5().h()) {
               if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
                  var5.h(var1);
               }
            }
         }
      }
   }

   @EventHandler
   public void m_6_2730(@NotNull PlayerJoinEvent var1) {
      m_2_2707(var1);
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void m_6_2731(@NotNull PlayerInteractEvent var1) {
      long var2 = a ^ 125009434248009L;
      long var4 = (var2 ^ 62168003994561L) >>> 8;
      int var6 = (int)((var2 ^ 62168003994561L) << 56 >>> 56);
      if (var1.getClass() == PlayerInteractEvent.class) {
         Player var7 = var1.getPlayer();
         mk var8 = Matrix.m_x_R0().m_h_R5().h(var7.getUniqueId());
         if (var8 != null) {
            var8.m_3_3180(new Object[0]);

            for (kf var10 : var8.m_h_R5().h()) {
               if (var10.m_h_R1().m_h_R1() && !var8.h(var10.m_h_R1()) && var10.m_h_R1().h(var7.getWorld())) {
                  var10._/* $VF was: 6 */(var4, var1, (byte)var6);
               }
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void m_6_2732(@NotNull EntityDamageEvent var1) {
      if (var1.getEntity() instanceof Player) {
         Player var2 = (Player)var1.getEntity();
         mk var3 = Matrix.m_x_R0().m_h_R5().h(var2.getUniqueId());
         if (var3 != null) {
            for (kf var5 : var3.m_h_R5().h()) {
               if (var5.m_h_R1().m_h_R1() && !var3.h(var5.m_h_R1()) && var5.m_h_R1().h(var2.getWorld())) {
                  var5._/* $VF was: 6 */(var1);
               }
            }
         }
      }
   }

   @EventHandler
   public void m_6_2733(@NotNull EntityExplodeEvent var1) {
      var1.blockList().forEach(Matrix.m_x_R0().m_h_R17()::m_6_3662);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10305;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/fg", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/fg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16500;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/fg", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/fg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;
      byte var10000;
      switch ((int)(var0 >>> 42 & 63L)) {
         case 0:
            var10000 = 61;
            break;
         case 1:
            var10000 = 63;
            break;
         case 2:
            var10000 = 1;
            break;
         case 3:
            var10000 = 38;
            break;
         case 4:
            var10000 = 45;
            break;
         case 5:
            var10000 = 43;
            break;
         case 6:
            var10000 = 11;
            break;
         case 7:
            var10000 = 33;
            break;
         case 8:
            var10000 = 55;
            break;
         case 9:
            var10000 = 27;
            break;
         case 10:
            var10000 = 53;
            break;
         case 11:
            var10000 = 10;
            break;
         case 12:
            var10000 = 48;
            break;
         case 13:
            var10000 = 23;
            break;
         case 14:
            var10000 = 52;
            break;
         case 15:
            var10000 = 30;
            break;
         case 16:
            var10000 = 49;
            break;
         case 17:
            var10000 = 56;
            break;
         case 18:
            var10000 = 20;
            break;
         case 19:
            var10000 = 9;
            break;
         case 20:
            var10000 = 8;
            break;
         case 21:
            var10000 = 41;
            break;
         case 22:
            var10000 = 17;
            break;
         case 23:
            var10000 = 58;
            break;
         case 24:
            var10000 = 5;
            break;
         case 25:
            var10000 = 31;
            break;
         case 26:
            var10000 = 26;
            break;
         case 27:
            var10000 = 57;
            break;
         case 28:
            var10000 = 29;
            break;
         case 29:
            var10000 = 15;
            break;
         case 30:
            var10000 = 62;
            break;
         case 31:
            var10000 = 19;
            break;
         case 32:
            var10000 = 28;
            break;
         case 33:
            var10000 = 37;
            break;
         case 34:
            var10000 = 14;
            break;
         case 35:
            var10000 = 51;
            break;
         case 36:
            var10000 = 18;
            break;
         case 37:
            var10000 = 46;
            break;
         case 38:
            var10000 = 13;
            break;
         case 39:
            var10000 = 59;
            break;
         case 40:
            var10000 = 47;
            break;
         case 41:
            var10000 = 54;
            break;
         case 42:
            var10000 = 4;
            break;
         case 43:
            var10000 = 50;
            break;
         case 44:
            var10000 = 34;
            break;
         case 45:
            var10000 = 39;
            break;
         case 46:
            var10000 = 6;
            break;
         case 47:
            var10000 = 22;
            break;
         case 48:
            var10000 = 2;
            break;
         case 49:
            var10000 = 60;
            break;
         case 50:
            var10000 = 42;
            break;
         case 51:
            var10000 = 16;
            break;
         case 52:
            var10000 = 0;
            break;
         case 53:
            var10000 = 7;
            break;
         case 54:
            var10000 = 44;
            break;
         case 55:
            var10000 = 35;
            break;
         case 56:
            var10000 = 25;
            break;
         case 57:
            var10000 = 21;
            break;
         case 58:
            var10000 = 40;
            break;
         case 59:
            var10000 = 12;
            break;
         case 60:
            var10000 = 3;
            break;
         case 61:
            var10000 = 32;
            break;
         case 62:
            var10000 = 24;
            break;
         default:
            var10000 = 36;
      }

      var6 = var10000;
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "s\u0003c&lFw\u001am| Vr\u0005m|w\u001dL\u001deqkA";
      i[1] = "\u0012zk:G]\u0019uzu:E\nrs<";
      i[2] = "<=\nXi14*A\u0004a\"%*MR\".8+G\u0004o,<(E^e!84M^um\u00177HCm\u0010$(TE~7";
      i[3] = ".%z5O\u000f&21iG\u001c72=?\u0004\t+)&#Z\u001c14-iA\u00127,=)\u0004\u00175-z!_\u0013 4=(D\u000em\u0006!)I\t*/:w";
      i[4] = long.class;
      j[4] = "java/lang/Long";
      i[5] = void.class;
      j[5] = "java/lang/Void";
      i[6] = "oU3G\rIq])\bpYq";
      i[7] = "A\\)N\u001eJJS8\u0001\u007fDAX<[";
      i[8] = boolean.class;
      j[8] = "java/lang/Boolean";
      i[9] = "EMU0RKAT[j\u001e[\\Z\\j\u001eNF^K{B\u0010zSSgUL`P[puHOQF";
      i[10] = "\tZ\u0012G\u0016]\rC\u001c\u001dZX\n]\u0012\u0000\u001a\u00066D\u0000\u000e\u001dF+I\u001b\b\u0013M\u0014";
      i[11] = ",3F\u000e]d(*HT\u0011a/4FIQ?\u0013-TGV\u007f";
      i[12] = "tR\b3]CpK\u0006i\u0011tnK\u0004tK";
      i[13] = "Es${H\u0014Mdo'@\u0007\\dcq\u00039\u0006pm";
      i[14] = "{6D?\u0011i\u000e\u0016O0\u0000&o\u0018D;\u0004|\u001b";
      i[15] = "\u00197TG\u000e+\u001d.Z\u001dB;\u00181Z\u001d\u0015p&)R\u0010\t,R\u0016C\u0000\u000b1\u0002";
      i[16] = "\u0003p[VvG2 \u0001\u001anM\npJVzS\u0004;L\u0010zWCWN\u000b~`\u0002x_\u0017uF\u0003a";
      i[17] = "rT ve\u0012\u0007t+yt]fz rp\u0007\u0012";
      i[18] = "Uck/n\u0003^lz`\u0003\u0007^pN+1\u001aZl~+";
      i[19] = "\f$\u0000e&\u0015\b=\u000e?j\u0005\u00153\t?j\u0010\u000f7\u001e.6N\"%\u001e%'0\u000f7\u001e.6#\u000b7\u0013\u000e2\u0005\r\"";
      i[20] = "1`H:8m\u00000\u0012v g8`Y:4y6+_|4}qQYl!J0hL{;l1q";
      i[21] = "hr\u0014\u0019\u001c\u001eY\"NU\u0004\u0014ar\u0005\u0019\u0010\no9\u0003_\u0010\u000e(T\f^\u0012\u0011Ca\u0005Y\u0005";
      i[22] = "\u0013\u000e_pXk\r\u0006E?\u0005j\u000b\nH|XM\r\u001dLp\u001b";
      i[23] = "q\u0017\\i#bo\u001fF&kbu\u0015^aby50_fncr\u0019D";
      i[24] = "\u0005\u0012'<AFp2,3P\t\u0011<'8TSe";
      i[25] = "NlVE\u0013$F{\u001d\u0019\u001b7W{\u0011OX\t\r;L";
      i[26] = "r\u0010\u0016SR=\u00070\u001d\\Crf>\u0016WG(\u0012";
      i[27] = "M@+s?oSH1<bnUD<\u007f?YHM1wrnHS";
      i[28] = "W\u0012\u0003O\u000f\u0014\"2\b@\u001e[C<\u0003K\u001a\u00017";
      i[29] = " \u001cp\u0002\u001be(\u000b;^\u0013v9\u000b7\bPHc\u0013(";
      i[30] = "Ej\u00166\u0005n{T\u001e!N2sG\u000f!Bd0yU9]'";
      i[31] = "\u0015EC\n.E\u001dR\bV&V\fR\u0004\u0000ez\u0019T\u001f\u00113";
      i[32] = "wt5LHn\u0002T>CY!cZ5H]{\u0017";
      i[33] = "t\u000bZ\u0011\u0017!|\u001c\u0011M\u001f2m\u001c\u001d\u001b\\\f7[";
      i[34] = "*E\u001fw41_e\u0014x%~>k\u001fs!$J";
      i[35] = "P=r][&%\u001dyRJiD\u0013rYN30";
      i[36] = "KuC=\u0016\u000eU}YrK\u000fSqT1\u00168NxY9[\u000fNfF";
      i[37] = "<l=D'W8u3\u001ekR?k=\u0003+\f\u0003r/\r,L\u0017{)\t7K#j3\u0005+d:r?";
      i[38] = "o)0ug\u007f\u001a\t;zv0{\u00070qrj\u000f";
      i[39] = "@\b\u000eW\u0016n^\u0000\u0014\u0018^nD\n\f_Wu\u00049\nS\\rI\b\fS";
      i[40] = "\u001c\u000f\u001bzuG^H\u000fj\u001fBX\u0010,bd[l\r\u0001mt|L\n\u001dq\u001f\u0002\u0018\u0007M: ^XJA\u000b%DA\u001b\u001aetXH\bp0mEZ\u001f@bs@\u001av";
      i[41] = ")r&\tOt(,!sVwp\"\u0007\u001eVa\u007f!/s\u0014&l'z\u0011\u001ccu4BH_gi'r\u001aAb)N";
      i[42] = "\\e@\u001c\u0002\u0015\n6GA3\u001e\u000ep&GN\u001e\u0002j~\u001a\u000f\u000b\n4\u001c\u0012J\u0012\u0019\fN\u001fS\u0001\u001f2A[\u0002@c";
      i[43] = "\u0003\u0002$fc\n\u0003\u0005haS\u000bX\u000ffi2\u0006Di'1=Q\u0006\u0002q<4\u001a?T}f7\u001c_\u0017+p.`";
      i[44] = "&Wkz 3|Noc\u0018:{@Xtb.w[`\u0019!ilU>{),uF\u0006";
      i[45] = "h,\u000e{)\u0018i*Y-T^YnFp:\u00184iP<md`+L)l\u0006hnU:T";
      i[46] = "G7(1Q?R8\u007f*<8C /\u001fQ8U/,7<)W#/!\\?\u0017/rZ\u00071S9*jU/VyC";
      i[47] = "n!\u0000\u001dbMo'WK\u001f\u0000_cH\u0016qM2d^Z&1f&BO'Snc[\\\u001f";
      i[48] = "Ya\u0019DN\u001bQ$\u0000Wv\u0012\u0007;\u001fD\u0017\u001f\u001b]\b]\u001bB\u001e>]FO\u0017``\u0004K\u0012\u0005\u0000#R]\u000by";
      i[49] = "i,j3o\u0002`vh0\u0003\u0017h;\u0019>e\u0007h#6:ol8 43\u007f\f{v\"*\u0003Ww:->3\u0005i?mW";
      i[50] = "s4?\u001d\\\u001b~)`\u001c6\u0004r6K\tW\u0014|\u0007~\u0000P\u0003\u001f$>\r\u0006G\"re\u000bM\u007f$8}\u0012_Ov&xR6";
      i[51] = ")<4mpK;=sk\u0016I.<JywK9#6gyP5D$nhW!#6o/QG";
      i[52] = "%G|'\u001f*7F;!y*%?{,I#7R|:\u0005tKQz\"\u0002+,C{e\u0004M";
      i[53] = "}\u0016j+\nc,\u000e8yk#\u001d\u0016tt\u0005ap\u0011b8R\u001d$S~-S\u007f,\u0016g>k";
      i[54] = "l?8!\u001fK~>\u007f'yGe#\"7\u0012P\u0002%|#\u0016Ud8\" \u001f,?v(k@Gi{! y";
      i[55] = "H}*,V)I{}z+k\bFkg\u001b;\u0005+lqWly\u007f.mBm\u001bwktQU";
      i[56] = "\u0002 CS\u001ccX9GJ$j_7vTYjS-kYBl]&T0\u001bl\ft\u001fTM?\u000b).";
      i[57] = "[\u000b\"\u000flN\u0000\u0007dX\u0010QQ^dRk/[JkUqRHZk]\u0010";
      i[58] = "ki s\u0017qe)?ex>\u000fq,z\u0001!0\u007fle\u0017N";
      i[59] = " oq\"0 !1vX=#c\u0015|=?N&oo1j,.*v\"R";
      i[60] = "\u0001\u001a\u0010k\u001cI\u0000D\u0017\u0011\u0005__I\u0013m~NOM\u001f|\u0002[@\u001a\u0004\u0011";
      i[61] = ",q.\u0005\u000fF%+,\u0006cG-fS\f\u0018S)u{aZ\u0014:s.\u0003RQ#`\u0016";
      i[62] = "o\u0002q>Sen\u0004&h.%^@95@e3G/y\u0017\u0019g\u00053l\u0016{o@*\u007f.";
      i[63] = "eV\u0015~\n>cQ\u0011{{g\u0003A\u001a*\u0015%nF\ffBY:\u0004\u0010sC;2A\t`{";
      i[64] = "e\u000f~\u001cZEd\t)J'\tTM6\u0017IE9J [\u001e9m\b<N\u001f[eM%]'";
      i[65] = "\t\t+&Z+\u0000S)%6*\b\u001eK&_4\b\u0018\u0013}\n!\u001f\u0000}|T&e";
      i[66] = "J`\u001bw\u0000`Kn\u0017(0=JsAyV0-yWu\u000b!N,L!^_O(^wI9Rv]~0";
      i[67] = "4\u0019-VTg:Y2@;7=\u0019\u0011B@3*\u0004%SZ?6e%H^fh\u0006,\u0013V)P";
      i[68] = "xGe\n\u0002\u0011q\u001cmE:\u001dm\\^Y@\taGf4\u0003NzI8V\u000b\u000bcZ\u0000";
      i[69] = "_4y\u0019K\u0003^2.O6@nv1\u0012X\u0003\u0003q'^\u000f\u007fW3;K\u000e\u001d_v\"X6";
      i[70] = "]\u0014DA'c_EL\u0000_<\u000e\u0002-\u00156\"\u000e\u0004uNc7\u0019\u001c\u001bO=0c";
      i[71] = "KsR!\u001c2Yr\u0015'z;DoP7\u0000U_0H'\u00105XsJ0z;]uW<\u001d)\\2QZ";
      i[72] = "\u0001;\u0007Jz\r\t~\u001eYB\u0011Qc\u0000N\u0005\u00018:LMsVSlAD8o\u0001;\u0007Jz\r\t~\u001eYB";
      i[73] = "\u0000\u0001t\u0014\r]\t[v\u0017aH\u0001\u0016\t\u001d\u001aH\u0005\u0005!pX\u000f\u0016\u0003t\u0012PJ\u000f\u0010LK\u0013N\u0013\u0003|\u0019\rKSj";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = var13;
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(534384907199163L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            i[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(534384907199163L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  i[var4] = var19;
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(534384907199163L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 'W' && var8 != 'L' && var8 != 218) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 250) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/fg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
