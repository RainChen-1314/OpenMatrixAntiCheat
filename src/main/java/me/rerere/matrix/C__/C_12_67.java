package me.rerere.matrix.C__;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.event.player.PlayerToggleSprintEvent;
import org.bukkit.event.player.PlayerVelocityEvent;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.event.vehicle.VehicleExitEvent;

public interface C_12_67 {
   default void m_6_609(@NotNull BlockDamageEvent var1) {
   }

   default void m_2_610(@NotNull PlayerFishEvent var1) {
   }

   default void m_6_611(@NotNull PlayerItemConsumeEvent var1, long var2) {
   }

   default void m_6_612(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
   }

   default void m_6_613(long var1, @NotNull EntityDamageByEntityEvent var3, byte var4) {
   }

   default void m_6_614(@NotNull AsyncPlayerChatEvent var1, long var2) {
   }

   default void m_6_615(long var1, @NotNull BlockBreakEvent var3) {
   }

   default void h(@NotNull PlayerToggleSprintEvent var1) {
   }

   default void m_2_616(long var1, @NotNull EntityDamageByEntityEvent var3) {
   }

   default void x() {
   }

   default void h(boolean var1) {
   }

   default void m_6_617(@NotNull PlayerDropItemEvent var1) {
   }

   default void h(@NotNull PlayerToggleFlightEvent var1) {
   }

   default void m_0_618(@NotNull EntityDamageByEntityEvent var1) {
   }

   default void m_6_619(@NotNull EntityRegainHealthEvent var1, long var2, byte var4) {
   }

   default void h(@NotNull PlayerTeleportEvent var1) {
   }

   default void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
   }

   default void h(@NotNull PlayerChangedWorldEvent var1) {
   }

   default void m_6_620(long var1, @NotNull PlayerInteractEvent var3, byte var4) {
   }

   default void h(@NotNull EntityDamageByEntityEvent var1) {
   }

   default void h(@NotNull PlayerRespawnEvent var1) {
   }

   default void m_6_621(@NotNull EntityDamageEvent var1) {
   }

   default void h(@NotNull VehicleExitEvent var1) {
   }

   default void m_6_622(long var1, @NotNull PlayerBedEnterEvent var3) {
   }

   default void m_6_623(@NotNull PlayerVelocityEvent var1) {
   }

   default void m_6_624(@NotNull EntityShootBowEvent var1, long var2) {
   }

   default void h() {
   }

   default void m_6_625(@NotNull PlayerAnimationEvent var1, long var2) {
   }

   default void h(@NotNull InventoryClickEvent var1) {
   }

   default void m_6_626(@NotNull PlayerFishEvent var1) {
   }

   default void m_6_627(@NotNull VehicleEnterEvent var1, long var2) {
   }

   default void m_6_628(long var1, @NotNull PlayerItemHeldEvent var3, byte var4) {
   }
}
