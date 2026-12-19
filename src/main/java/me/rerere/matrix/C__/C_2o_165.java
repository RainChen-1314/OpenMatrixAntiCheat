package me.rerere.matrix.C__;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.geysermc.api.Geyser;

public final class C_2o_165 {
   @NotNull
   public static final C_2o_165 fd_6_570 = new C_2o_165();

   public static final boolean m_6_1518(@NotNull Player var0) {
      return Geyser.api().isBedrockPlayer(var0.getUniqueId());
   }
}
