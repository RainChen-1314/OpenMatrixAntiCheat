package me.rerere.matrix.commands.condition.placeholders;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class PlaceholderPlayerCount extends AbstractStandardPlaceholder {
   @Override
   public double getStat(Player var1) {
      return Bukkit.getOnlinePlayers().size();
   }

   public PlaceholderPlayerCount() {
      super("player_count");
   }
}
