package me.rerere.matrix.proxy.bungee;

import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import org.geysermc.api.Geyser;

public final class GeyserAccessor {
   @NotNull
   public static final GeyserAccessor INSTANCE = new GeyserAccessor();

   public static final boolean isBedrockPlayer(@NotNull ProxiedPlayer var0) {
      return StringsKt.startsWith$default(var0.getUniqueId().toString(), "00000000-0000-0000-", false, 2, null)
         ? true
         : Geyser.api().isBedrockPlayer(var0.getUniqueId());
   }
}
