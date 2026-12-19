package me.rerere.matrix.C__;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.util.Vector;

public final class C_6g_287 {
   public static final double m_2_2312(@NotNull Vector var0) {
      return var0.getX();
   }

   @NotNull
   public static final Vector m_6_2313(@NotNull Vector var0, int var1) {
      return var0.clone().multiply(var1);
   }

   public static final double m_6_2314(@NotNull Vector var0) {
      return var0.getZ();
   }

   public static final double m_0_2315(@NotNull Vector var0) {
      return var0.getY();
   }

   @NotNull
   public static final Vector m_2_2316(@NotNull Vector var0, @NotNull Vector var1) {
      return var0.clone().add(var1);
   }

   @NotNull
   public static final Vector m_6_2317(@NotNull Vector var0, double var1) {
      return var0.clone().multiply(var1);
   }

   @NotNull
   public static final Vector m_6_2318(@NotNull Vector var0, @NotNull Vector var1) {
      return var0.clone().subtract(var1);
   }
}
