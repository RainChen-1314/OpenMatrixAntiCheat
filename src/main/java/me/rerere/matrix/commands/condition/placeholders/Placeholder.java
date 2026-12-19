package me.rerere.matrix.commands.condition.placeholders;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public interface Placeholder {
   void init(Plugin var1);

   boolean shouldApply(String var1);

   @NotNull
   String doSubstitution(String var1, Player var2);
}
