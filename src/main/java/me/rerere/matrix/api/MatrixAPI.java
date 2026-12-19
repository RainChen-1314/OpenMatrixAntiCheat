package me.rerere.matrix.api;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public interface MatrixAPI {
   double getTPS();

   int getViolations(Player var1, HackType var2);

   void setEnable(HackType var1, boolean var2);

   void setVerbose(Player var1, boolean var2, Player var3);

   void setVerbose(Player var1, boolean var2);

   void tempBypass(Player var1, HackType var2, Long var3);

   int getLatency(Player var1);

   boolean isBypass(@NotNull Player var1, @NotNull HackType var2);

   void setViolations(Player var1, HackType var2, int var3);

   void flag(Player var1, HackType var2, String var3, String var4, int var5);

   void reloadPermissionCache(Player var1);

   boolean hasVerbose(Player var1);

   boolean isEnable(HackType var1);

   void markAsBedrockPlayer(Player var1);

   boolean isBypass(Player var1);

   void registerClientBlock(Block var1);
}
