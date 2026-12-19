package me.rerere.matrix.commands.condition.placeholders;

import me.rerere.matrix._.va;
import org.bukkit.entity.Player;

public class PlaceholderTPS extends AbstractStandardPlaceholder {
   public PlaceholderTPS() {
      super("tps");
   }

   @Override
   public double getStat(Player var1) {
      return va.h();
   }
}
