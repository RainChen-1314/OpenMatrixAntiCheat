package me.rerere.matrix.api.events;

import me.rerere.matrix.api.HackType;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class PlayerViolationCommandEvent extends Event implements Cancellable {
   private final HackType hackType;
   private static final HandlerList handlers = new HandlerList();
   private final Player player;
   private final String command;
   private boolean cancel = false;

   @NotNull
   public static HandlerList getHandlerList() {
      return handlers;
   }

   public boolean isCancelled() {
      return this.cancel;
   }

   public Player getPlayer() {
      return this.player;
   }

   @NotNull
   public HandlerList getHandlers() {
      return handlers;
   }

   public HackType getHackType() {
      return this.hackType;
   }

   public void setCancelled(boolean var1) {
      this.cancel = var1;
   }

   public PlayerViolationCommandEvent(Player var1, HackType var2, String var3) {
      super(!Bukkit.isPrimaryThread());
      this.player = var1;
      this.hackType = var2;
      this.command = var3;
   }

   public String getCommand() {
      return this.command;
   }
}
