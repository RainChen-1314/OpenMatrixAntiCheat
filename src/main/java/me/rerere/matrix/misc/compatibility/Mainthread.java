package me.rerere.matrix.misc.compatibility;

import me.rerere.matrix.Matrix;
import me.rerere.matrix._.mk;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public final class Mainthread {
   /** @deprecated */
   public static final void executeOnEventLoop(@NotNull Player var0, @NotNull Runnable var1) {
      if (Matrix.damage.h().isEnabled()) {
         mk var10000 = Matrix.damage.h().m_h_R5().h(var0.getUniqueId());
         if (var10000 != null) {
            mk var2 = var10000;
            var2.h(var1);
         }
      }
   }
}
