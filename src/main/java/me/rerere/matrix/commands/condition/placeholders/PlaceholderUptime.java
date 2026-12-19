package me.rerere.matrix.commands.condition.placeholders;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class PlaceholderUptime extends AbstractStandardPlaceholder {
   private long startupTimeMS;

   @Override
   public double getStat(Player var1) {
      return (System.currentTimeMillis() - this.startupTimeMS) / 50L;
   }

   @Override
   public void init(Plugin var1) {
      this.startupTimeMS = System.currentTimeMillis();
   }

   public PlaceholderUptime() {
      super("uptime");
   }
}
