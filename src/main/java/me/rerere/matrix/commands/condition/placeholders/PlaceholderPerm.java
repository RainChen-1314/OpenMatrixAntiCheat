package me.rerere.matrix.commands.condition.placeholders;

import java.util.regex.Pattern;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public class PlaceholderPerm extends AbstractParameteredPlaceholder {
   private static final Pattern PERM_PATTERN = Pattern.compile("-perm:([A-Za-z0-9.]*)-");

   @NotNull
   @Override
   public String getSub(@NotNull Player var1, @NotNull String var2) {
      return var1.hasPermission(var2) ? "1.0" : "0.0";
   }

   public PlaceholderPerm() {
      super("perm");
   }
}
