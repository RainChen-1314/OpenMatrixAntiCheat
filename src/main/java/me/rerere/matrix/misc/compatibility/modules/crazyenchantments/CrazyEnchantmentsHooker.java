package me.rerere.matrix.misc.compatibility.modules.crazyenchantments;

import com.badbones69.crazyenchantments.paper.api.utils.EventUtils;
import java.util.HashMap;
import java.util.Map;
import me.rerere.matrix.api.HackType;
import me.rerere.matrix.api.events.PlayerViolationEvent;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public final class CrazyEnchantmentsHooker implements Listener {
   @NotNull
   private final Map exemptPlayers = new HashMap();

   @EventHandler
   public final void onUseEnchant(@NotNull BlockBreakEvent var1) {
      if (EventUtils.isIgnoredEvent((Event)var1)) {
         this.exemptPlayers.put(var1.getPlayer().getUniqueId(), System.currentTimeMillis());
      }
   }

   @EventHandler
   public final void onQuit(@NotNull PlayerQuitEvent var1) {
      Player var2 = var1.getPlayer();
      this.exemptPlayers.remove(var2.getUniqueId());
   }

   @EventHandler
   public final void onFlag(@NotNull PlayerViolationEvent var1) {
      Player var2 = var1.getPlayer();
      if ((var1.getHackType() == HackType.INTERACT || var1.getHackType() == HackType.BLOCK) && this.exemptPlayers.containsKey(var2.getUniqueId())) {
         long var10000 = System.currentTimeMillis();
         Object var10001 = this.exemptPlayers.get(var2.getUniqueId());
         Intrinsics.checkNotNull(var10001);
         long var3 = var10000 - ((Number)var10001).longValue();
         if (var3 <= 150L) {
            var1.setCancelled(true);
         }
      }
   }
}
