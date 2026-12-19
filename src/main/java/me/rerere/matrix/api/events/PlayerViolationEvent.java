package me.rerere.matrix.api.events;

import java.util.Map;
import me.rerere.matrix.api.HackType;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class PlayerViolationEvent extends Event implements Cancellable {
   private boolean cancel = false;
   private int violations;
   private final String message;
   private final Map tooltips;
   private final Player player;
   private static final HandlerList handlers = new HandlerList();
   private final String component;
   private final HackType hackType;

   public HackType getHackType() {
      return this.hackType;
   }

   public boolean isCancelled() {
      return this.cancel;
   }

   public void setViolations(int var1) {
      this.violations = var1;
   }

   @NotNull
   public HandlerList getHandlers() {
      return handlers;
   }

   public Map getTooltips() {
      return this.tooltips;
   }

   public int getViolations() {
      return this.violations;
   }

   public PlayerViolationEvent(Player var1, String var2, HackType var3, String var4, Map var5, int var6) {
      super(!Bukkit.isPrimaryThread());
      this.player = var1;
      this.hackType = var3;
      this.component = var2;
      this.message = var4;
      this.tooltips = var5;
      this.violations = var6;
   }

   public void setCancelled(boolean var1) {
      this.cancel = var1;
   }

   public String getComponent() {
      return this.component;
   }

   @NotNull
   public static HandlerList getHandlerList() {
      return handlers;
   }

   public Player getPlayer() {
      return this.player;
   }

   public String getMessage() {
      return this.message;
   }
}
