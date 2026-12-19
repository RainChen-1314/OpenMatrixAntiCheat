package me.rerere.matrix.proxy.velocity;

import com.velocitypowered.api.proxy.Player;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.geysermc.api.Geyser;

public final class GeyserAccessor {
   @NotNull
   public static final GeyserAccessor INSTANCE = new GeyserAccessor();

   public static final boolean isBedrockPlayer(@NotNull Player var0) {
      return Geyser.api().isBedrockPlayer(var0.getUniqueId());
   }
}
