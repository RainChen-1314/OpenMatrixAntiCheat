package me.rerere.matrix.commands.condition.placeholders;

import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

/** @deprecated */
public class PlaceholderLagPoint extends AbstractStandardPlaceholder {
   public PlaceholderLagPoint() {
      super("lp");
   }

   @Override
   public double getStat(@NotNull Player var1) {
      Matrix.m_x_R0().getLogger().warning("%lp% was deprecated, please don't use it!");
      return 0.0;
   }
}
