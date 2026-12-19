package me.rerere.matrix._;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Boat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.event.player.PlayerToggleSprintEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.event.vehicle.VehicleExitEvent;
import org.bukkit.util.Vector;

public class wh extends kf {
   private static final Set checksum = wm.h("elytra");
   private long bufferSize;
   private long token;
   private boolean pitch;
   private int maxValue;
   private long seed;
   private int digest;
   private int session;
   private int nonce;
   private static boolean salt;
   private long poolSize;
   private static boolean threadCount;
   private long duration;
   private int loadFactor;
   private double yaw;
   private double chunkSize;
   private boolean interval;
   private int index;
   private static boolean speed;
   private int count;
   private int margin;
   private boolean weight;
   private static boolean size;
   private long depth;
   private long capacity;
   private long priority;
   private int color;
   private static boolean volume;
   private long opacity;
   private static boolean padding;
   @Nullable
   private Vector timeout;
   private long height;
   private int scale;
   private long name;
   private boolean health;
   private boolean offset;
   private int delay;
   private static int length = 30;
   private final xb damage = new xb(Long.class, 5);
   private static final Set width = wm.h("riptide");
   private final lb radius;
   private Vector angle;
   private final gk threshold;

   @Override
   public void x() {
      if (++this.margin >= 23) {
         this.margin = 0;
         this.h().m_h_R10().x();
      }

      if (oa.m_t_R1(this.h())) {
         this.nonce = 0;
         this.h().u(true);
         Entity var1 = this.h().getVehicle();
         this.pitch = var1 != null && !(var1 instanceof Boat) && !(var1 instanceof Horse);
      } else {
         this.h().u(false);
      }
   }

   @Override
   public void h(InventoryClickEvent var1) {
      if (var1.getClickedInventory() != null && var1.getClickedInventory().getType() == InventoryType.PLAYER) {
         this.height = nb.x();
      }
   }

   public void x(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3, boolean var4, boolean var5) {
      Player var6 = var1.getPlayer();
      kk var7 = this.h().m_h_R1();
      if (this.count > 0 && var4 == var5 && var2.distanceSquared(var3) == 0.0) {
         uo var8 = new uo(var3.getX(), var3.getY(), var3.getZ());
         if (this.radius.m_h_R0(var8)) {
            this.radius.x(var8);
            this.count--;
            return;
         }
      }

      if (!var2.equals(var3)) {
         if (this.nonce < 20) {
            this.nonce++;
         }

         nh var26 = this.h().m_h_R8();
         sa var9 = var26.height;
         GameMode var10 = var6.getGameMode();
         mb var11 = var9.m_h_R0();
         e var12 = Matrix.m_x_R0().m_h_R13().h();
         if (rj.padding) {
            Bukkit.broadcastMessage(h(var11.toString()));
         }

         boolean var13 = var6.isFlying()
            || this.color > 0
            || var6.isDead()
            || var6.isSleeping()
            || this.scale > 0
            || var10 != GameMode.SURVIVAL && var10 != GameMode.ADVENTURE
            || oa.m_t_R1(var6)
            || var11.x(ja.x())
            || this.pitch && this.nonce <= 1;
         if (this.scale > 0) {
            this.scale--;
         }

         if (this.color > 0) {
            this.color--;
         }

         if (var11.m_x_R1()) {
            this.loadFactor = 20;
            this.maxValue = 0;
         } else if (this.loadFactor > 0) {
            this.loadFactor--;
         }

         ee var14 = ee.h(var1, var4, var5, var13, var12.h(var6), var6.isSneaking(), var6.isSprinting(), oa.h(this.h().m_h_R6()));
         var26.width = var14.m_h_R5();
         if (var13 && oa.m_t_R1(var6)) {
            var14.m_h_R4().add("vehicle");
         }

         if (var11.m_x_R1()) {
            var14.m_h_R4().add("water");
         }

         if (var13 && var11.x(ja.x())) {
            var14.m_h_R4().add("web_ignore");
         }

         if (var14.m_h_R1() > 1.0F) {
            var13 = true;
         }

         if (w.t(w.token)) {
            if (!var13 && this.h().y()) {
               var13 = true;
               var14.h(checksum);
            }

            if (!var6.hasGravity()) {
               var13 = true;
            }
         }

         if (w.x(w.weight) && var6.isRiptiding()) {
            var13 = true;
            var14.h(width);
            ee var15 = var7.m_h_R0();
            if (var15 != null) {
               double var16 = var3.distance(var2);
               double var18 = var15.m_h_R2().distance(var15.m_x_R0());
               double var20 = var16 - var18;
               long var22 = System.currentTimeMillis() - this.depth;
               double var24 = 1.95 + oa.h(var6, Enchantment.RIPTIDE) * 0.75;
               if (var20 > var24 && var22 < 65L) {
                  var1.setTo(var2);
                  this.h("move.riptide", h(cj.h(var20), cj.h(var24), var22), 20);
               }
            }
         }

         var14.h(var13);
         if (!var13) {
            boolean var27 = this.h(var1, var2, var3, var14);
            if (var27) {
               var14.z(true);
            }
         }

         ee var28 = var7.m_h_R0();
         if (this.health) {
            var14.m_h_R4().add("force_setback");
         }

         if (var26.delay) {
            this.weight = true;
            if (!ta.z(var3)) {
               if (!rb.z(var3)) {
                  this.health = true;
               }

               if (!rb.h(var3.getWorld(), jb.h(var6).x(0.3, 0.345, 0.3), var3).isPresent()) {
                  this.health = true;
               }
            }

            if (var26.scale) {
               this.health = true;
            }
         }

         if (var26.offset) {
            var26.offset = false;
            this.weight = true;
            this.health = true;
         }

         double var29 = Math.max(8.0 * var14.m_h_R1() * 10.0, 8.0);
         if (var14.m_h_R5() >= var29 && var6.getGameMode() != GameMode.SPECTATOR && !oa.m_t_R1(var6) && this.nonce > 1) {
            this.h("move.tp", h(cj.h(var14.m_h_R5())), 35);
            var1.setTo(var2);
            var14.z(true);
            this.weight = false;
            this.health = false;
            var26.delay = false;
         } else {
            if (Math.abs(var3.getPitch()) > 90.0F) {
               this.h("move.derp", "pitch derp", wm.h("val", String.valueOf(var3.getPitch())), 10);
               Location var30 = var1.getTo().clone();
               var30.setPitch(0.0F);
               var1.setTo(var30);
            }

            if (var28 != null) {
               boolean var31 = var13 && var11.x(ja.x()) && !this.h().m_h_R7().m_h_R1();
               boolean var19 = !var13 && var28.m_t_R1() && var28.m_h_R4().contains("web_ignore") && !this.h().m_h_R7().m_h_R1();
               boolean var32 = oa.m_h_R2(var6);
               if (!var32 && (var31 || var19)) {
                  double var21 = ub.t(var2, var3) - var28.m_h_R2().distance(var28.m_x_R0());
                  if (var21 > 0.6) {
                     this.h("move.webacel", z(var21), 20);
                     var1.setTo(var2);
                     var14.z(true);
                     this.weight = false;
                     this.health = false;
                     var26.delay = false;
                     return;
                  }
               }
            }

            if (this.index > 0) {
               this.index--;
               this.weight = true;
               this.health = true;
            }

            if (this.weight && length >= 0) {
               if (this.h() >= length || this.health) {
                  if (padding && oa.h(var2) && !ta.z(var2) && !rb.m_h_R0(var2).isPresent()) {
                     if (size) {
                        var6.damage(5.0);
                     }

                     if (var3.getY() >= 0.0) {
                        oa.m_t_R0(var6);
                     } else {
                        var1.setTo(var2);
                     }
                  } else if (var26.damage != null) {
                     if (ia.h(var26.damage, this.h())) {
                        if (ub.h(var26.damage, var2) <= 32.0) {
                           var1.setTo(var26.damage.clone());
                        } else {
                           var1.setTo(var2);
                        }
                     } else {
                        var1.setTo(var2);
                     }
                  } else {
                     oa.x(var6, size);
                  }
               }
            } else if (!var14.m_h_R3()) {
               if (var14.m_x_R1() && !var26.delay && ta.x(var3, 0.3F)) {
                  var26.damage = var3.clone();
               }

               if (var13) {
                  var26.damage = var3.clone();
               }
            }

            this.weight = false;
            this.health = false;
            var26.delay = false;
            if (!var14.m_x_R0().equals(var1.getTo().toVector())) {
               var14.h(var3.toVector());
               var14.x(ub.h(var14.m_h_R2(), var1.getTo().toVector()));
            }

            var7.h(var14);
         }
      }
   }

   @Override
   public void h(@NotNull PlayerRespawnEvent var1) {
      this.h().m_h_R1().m_h_R1();
      this.h().m_h_R8().damage = null;
   }

   @Override
   public void z() {
      length = this.h().getInt("cancel_vl", 30);
      size = this.h().getBoolean("apply_damage", true);
      speed = this.h().getBoolean("check_noslow", true);
      padding = this.h().getBoolean("allow_setback_to_void", true);
      volume = this.h().getBoolean("strict_kb_handling", false);
      threadCount = this.h().getBoolean("allow_bpe_bridge", false);
      salt = this.h().getBoolean("check_inventory_move", true);
   }

   @Override
   public void h(@NotNull PlayerChangedWorldEvent var1) {
      this.h().m_h_R8().damage = null;
      this.h().m_h_R1().m_h_R1();
      this.h().m_h_R10().h();
      this.h().m_h_R8().angle.h().clear();
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      Player var4 = var1.getPlayer();
      boolean var5 = oa.x(var4);
      boolean var6 = this.h().m_h_R10().h(var3);
      this.x(var1, var2, var3, var5, var6);
   }

   @Override
   public void h(boolean var1) {
      if (var1 != this.interval && !var1) {
         this.poolSize = nb.x();
      }

      this.interval = var1;
   }

   @Override
   public void h(@NotNull PlayerTeleportEvent var1) {
      if (!var1.getTo().equals(var1.getFrom())) {
         this.bufferSize = nb.x();
         this.timeout = Objects.requireNonNull(var1.getTo()).toVector();
         this.h().m_h_R8().damage = var1.getTo().clone();
         if (var1.getCause() == TeleportCause.ENDER_PEARL) {
            this.capacity = nb.x();
         }

         if (w.x(w.pitch) && var1.getCause() == TeleportCause.CHORUS_FRUIT) {
            this.angle = var1.getTo().toVector();
         }

         if (rj.height) {
            jn.h(t(this.timeout.toString(), var1.getCause().name()));
         }
      }
   }

   public void h(uo var1) {
      this.radius.m_h_R1(var1);
   }

   @Override
   public void h(@NotNull PlayerToggleFlightEvent var1) {
      if (var1.isFlying()) {
         this.scale = 4;
      }
   }

   @Override
   public void h(@NotNull VehicleExitEvent var1) {
      this.nonce = 0;
      this.pitch = !(var1.getVehicle() instanceof Boat) && !(var1.getVehicle() instanceof Horse);
      if (w.t(w.token)) {
         List var2 = var1.getVehicle().getPassengers();
         if (var2.size() > 1 && ((Entity)var2.get(1)).equals(var1.getExited())) {
            this.pitch = true;
         }
      }
   }

   public wh(mk var1) {
      super(var1, jv.chunkSize);
      this.index = 0;
      this.loadFactor = 0;
      this.maxValue = 0;
      this.color = 0;
      this.yaw = 0.0;
      this.angle = null;
      this.weight = false;
      this.health = false;
      this.count = 0;
      this.priority = 0L;
      this.depth = 0L;
      this.token = 0L;
      this.threshold = new gk();
      this.radius = new lb(25);
      this.interval = false;
      this.poolSize = 0L;
      this.offset = false;
      this.nonce = 20;
      this.pitch = false;
      if (this.h() != null) {
         Player var2 = this.h();
         nh var3 = this.h().m_h_R8();
         if (var2 != null && var3 != null) {
            var3.damage = var2.getLocation().clone();
         }
      }
   }

   public void x(int var1) {
      this.count = var1;
   }

   @Override
   public void h(@NotNull PlayerToggleSprintEvent var1) {
      this.offset = var1.isSprinting();
   }

   @Override
   public void h(@NotNull EntityDamageByEntityEvent var1) {
      this.opacity = nb.x();
   }

   public void m_h_R1() {
      this.depth = System.currentTimeMillis();
   }

   public void o() {
      this.count++;
      if (this.count > 15) {
         this.count = 15;
      }
   }
}
