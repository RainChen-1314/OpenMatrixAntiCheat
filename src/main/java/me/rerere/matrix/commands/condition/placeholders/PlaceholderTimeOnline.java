package me.rerere.matrix.commands.condition.placeholders;

import java.util.HashMap;
import java.util.Map;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;

public class PlaceholderTimeOnline extends AbstractStandardPlaceholder implements Listener {
   private final Map loginTime = new HashMap();

   public PlaceholderTimeOnline() {
      super("time_online");
   }

   @Override
   public void init(@NotNull Plugin var1) {
      var1.getServer().getPluginManager().registerEvents(this, var1);

      for (Player var3 : var1.getServer().getOnlinePlayers()) {
         this.loginTime.put(var3, System.currentTimeMillis());
      }
   }

   @EventHandler
   public void onPlayerQuit(@NotNull PlayerQuitEvent var1) {
      this.loginTime.remove(var1.getPlayer());
   }

   @EventHandler
   public void onPlayerJoin(@NotNull PlayerJoinEvent var1) {
      this.loginTime.put(var1.getPlayer(), System.currentTimeMillis());
   }

   @Override
   public double getStat(Player var1) {
      return System.currentTimeMillis() - (Long)this.loginTime.get(var1);
   }

   @EventHandler
   public void onPlayerKick(@NotNull PlayerKickEvent var1) {
      this.loginTime.remove(var1.getPlayer());
   }
}
