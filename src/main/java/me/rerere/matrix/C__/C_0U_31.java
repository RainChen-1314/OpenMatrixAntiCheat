package me.rerere.matrix.C__;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.NumberConversions;
import org.bukkit.util.Vector;

public class C_0U_31 {
   public static boolean m_2_339(@NotNull World var0, double var1, double var3) {
      int var5 = m_6_345(new Object[]{var1}) >> 4;
      int var6 = m_6_345(new Object[]{var3}) >> 4;

      for (int var7 = var5 - 1; var7 <= var5 + 1; var7++) {
         for (int var8 = var6 - 1; var8 <= var6 + 1; var8++) {
            if (!var0.isChunkLoaded(var7, var8)) {
               return false;
            }
         }
      }

      return true;
   }

   public static List m_6_340(@NotNull Chunk var0, int var1) {
      int var2 = var0.getX();
      int var3 = var0.getZ();
      World var4 = var0.getWorld();
      return Stream.of(var4.getLoadedChunks())
         .filter(var3x -> Math.abs(var3x.getX() - var2) <= var1 && Math.abs(var3x.getZ() - var3) <= var1)
         .collect(Collectors.toList());
   }

   public static boolean m_6_341(@NotNull Location var0) {
      return m_6_346(Objects.requireNonNull(var0.getWorld()), var0.getX(), var0.getZ());
   }

   public static boolean m_6_342(@NotNull World var0, @NotNull Vector var1) {
      return m_6_346(var0, var1.getX(), var1.getZ());
   }

   public static boolean m_6_343(@NotNull World var0, @NotNull Location var1) {
      return m_6_346(var0, var1.getX(), var1.getZ());
   }

   public static int m_6_345(Object[] var0) {
      double var1 = (Double)var0[0];
      return NumberConversions.floor(var1);
   }

   public static boolean m_6_346(@NotNull World var0, double var1, double var3) {
      return var0.isChunkLoaded(m_6_345(new Object[]{var1}) >> 4, m_6_345(new Object[]{var3}) >> 4);
   }
}
