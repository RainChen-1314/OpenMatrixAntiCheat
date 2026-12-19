package me.rerere.matrix.commands.condition.placeholders;

import me.rerere.matrix._.ha;
import org.bukkit.entity.Player;

public class PlaceholderPing extends AbstractStandardPlaceholder {
   @Override
   public double getStat(Player var1) {
      return ha.h(var1);
   }

   public PlaceholderPing() {
      super("ping");
   }
}
