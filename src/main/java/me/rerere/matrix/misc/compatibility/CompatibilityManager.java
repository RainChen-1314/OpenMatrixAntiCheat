package me.rerere.matrix.misc.compatibility;

import java.util.Objects;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.misc.compatibility.modules.crazyenchantments.CrazyEnchantmentsHooker;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;

public class CompatibilityManager {
   public void load() {
      PluginManager var1 = Bukkit.getPluginManager();
      if (var1.getPlugin("CrazyEnchantments") != null && Objects.requireNonNull(var1.getPlugin("CrazyEnchantments")).isEnabled()) {
         Bukkit.getPluginManager().registerEvents(new CrazyEnchantmentsHooker(), Matrix.m_x_R0());
         Matrix.h("(Compatibility) Hooked with CrazyEnchantments");
      }
   }
}
