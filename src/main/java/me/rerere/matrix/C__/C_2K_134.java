package me.rerere.matrix.C__;

import java.util.List;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.event.player.PlayerMoveEvent;

public interface C_2K_134 {
   default void h(@NotNull Entity var1, @NotNull List var2) {
   }

   default boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketSendEvent var2, @Nullable PacketWrapper var3) {
      return false;
   }

   default boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      return false;
   }

   default void h(int var1) {
   }

   default void m_6_1201(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3, boolean var4, boolean var5) {
   }

   default void h(@NotNull PacketTypeCommon var1, float var2, float var3) {
   }
}
