package me.rerere.matrix._;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.file.YamlFile;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class ia {
   private static final double angle = 0.30000001192;
   private static Set threshold;

   public static Boolean h(Location var0) {
      sb var1 = new sb(var0.toVector(), 0.31F, 1.8F);
      int var2 = ub.x(var1.t());
      int var3 = ub.x(var1.x());
      int var4 = ub.x(var1.v());
      int var5 = ub.h(var1.y());
      int var6 = ub.h(var1.z());
      int var7 = ub.h(var1.o());

      for (int var8 = var2; var8 < var5; var8++) {
         for (int var9 = var4; var9 < var7; var9++) {
            for (int var10 = var3; var10 < var6; var10++) {
               Block var11 = rb.h(Objects.requireNonNull(var0.getWorld()), var8, var10, var9);
               sb[] var12 = jb.h(var11, fb.angle, var11.getType());
               if (var12.length > 0) {
                  double var13 = jb.h(var12);
                  if (var13 > var0.getY() && var13 <= var0.getY() + 2.8) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   @NotNull
   public static mb h(@NotNull Player var0, @NotNull World var1, @NotNull Location var2, @NotNull Location var3, @NotNull n var4) {
      if (ub.h(var2, var3) > 12.0) {
         mb var13 = h(var0, var1, var3, var3, var4);
         var13.h(h(var0, var1, var2, var2, var4));
         return var13;
      } else {
         double var5 = x(var0);
         boolean var7 = var4.ordinal() < n.threshold.ordinal();
         sb var8 = new sb(var2.toVector(), 0.30200001192, var5);
         sb var9 = new sb(var3.toVector(), 0.30200001192, var5);
         Pair var10 = h(var1, var8, var7);
         Pair var11 = h(var1, var9, var7);
         var8.o(var8.x() - 0.4376);
         Pair var12 = h(var1, var8, var7);
         ((Set)var10.getFirst()).addAll((Collection)var11.getFirst());
         return new mb(
            var2.toVector(),
            var3.toVector(),
            (Set)var10.getFirst(),
            (Boolean)var10.getSecond() || (Boolean)var11.getSecond(),
            (Boolean)var10.getSecond(),
            (Boolean)var11.getSecond(),
            (Set)var12.getFirst()
         );
      }
   }

   public static boolean h(@NotNull Location var0, @NotNull mk var1) {
      if (!FoliaSupport.isLocationOwnedByCurrentRegion(var0)) {
         return false;
      }

      sb var2 = new sb(var0.toVector(), 0.20000001191999997, 1.5);

      for (sb var4 : h(var0.getWorld(), var2, var1)) {
         if (var4.h(var2)) {
            return false;
         }
      }

      return true;
   }

   public static double x(@NotNull Player var0) {
      return h(var0, false);
   }

   public static void h() {
      EnumSet var0 = EnumSet.copyOf(
         Stream.of(Material.values())
            .filter(var0x -> !var0x.name().startsWith("LEGACY_"))
            .filter(
               var0x -> var0x.name().contains("STAIRS")
                  || var0x.name().contains("LILY")
                  || var0x.name().contains("ANVIL")
                  || var0x.name().contains("BREWING_STAND")
                  || var0x.name().contains("SLIME_BLOCK")
                  || var0x.name().contains("SWEET_BERRY_BUSH")
                  || var0x.name().contains("BAMBOO")
                  || var0x.name().contains("PISTON")
                  || var0x.name().contains("SHULKER")
                  || var0x.name().toLowerCase().contains("trap")
                  || var0x.name().contains("SCAFFOLDING")
                  || var0x.name().equals("CAULDRON")
            )
            .collect(Collectors.toSet())
      );
      if (w.z(w.weight)) {
         var0.add(Material.valueOf("THIN_GLASS"));
         var0.add(Material.valueOf("IRON_FENCE"));
         var0.add(Material.valueOf("STAINED_GLASS_PANE"));
      }

      YamlFile var1 = Matrix.m_x_R0().m_h_R12().h().h();
      List var2 = var1.getStringList("phase.exclude_types");
      Set var3 = var2.stream().map(ja::h).filter(Optional::isPresent).map(Optional::get).filter((var0::contains).negate()).collect(Collectors.toSet());
      var0.addAll(var3);
      threshold = var0;
      if (var3.size() > 0) {
         Matrix.h(h(var3.stream().map(Enum::name).collect(Collectors.joining(","))));
      }
   }

   @NotNull
   public static ga h(@NotNull Player var0, @NotNull Vector var1, @NotNull Vector var2, @NotNull World var3, @NotNull mk var4) {
      Optional var5 = Optional.empty();
      boolean var6 = false;
      double var7 = h(var0);
      Vector var9 = ub.h(var2).subtract(var1);
      sb var10 = new sb(var1, 0.30000001192, var7);
      var10.z(var9.getX(), var9.getY(), var9.getZ());
      sb var11 = new sb(var1, 0.30000001192, var7);
      sb var12 = new sb(var2, 0.30000001192, var7);

      for (int var13 = (int)var10.t() - 2; var13 <= var10.y() + 1.0; var13++) {
         for (int var14 = (int)var10.x() - 2; var14 <= var10.z() + 1.0; var14++) {
            for (int var15 = (int)var10.v() - 2; var15 <= var10.o() + 1.0; var15++) {
               Block var16 = rb.h(var3, var13, var14, var15);
               Material var17 = rb.h(var16);
               if (!ja.n(var17) && !threshold.contains(var17)) {
                  for (sb var21 : jb.h(var16, fb.angle, var4)) {
                     if (var21.h() != 0.0 && var21.h(var10) && var21.h(var12)) {
                        var6 = true;
                        if (!var21.h(var11)) {
                           var5 = Optional.of(var16);
                           return new ga(var5, var6);
                        }
                     }
                  }
               }
            }
         }
      }

      return new ga(var5, var6);
   }

   @NotNull
   public static List h(@NotNull World var0, @NotNull sb var1, @NotNull mk var2) {
      ArrayList var3 = new ArrayList();
      int var4 = qb.h(var1.t());
      int var5 = qb.h(var1.x());
      int var6 = qb.h(var1.v());
      int var7 = qb.h(var1.y() + 1.0);
      int var8 = qb.h(var1.z() + 1.0);
      int var9 = qb.h(var1.o() + 1.0);

      for (int var10 = var4; var10 <= var7; var10++) {
         for (int var11 = var6; var11 <= var9; var11++) {
            for (int var12 = var5; var12 <= var8; var12++) {
               Block var13 = rb.h(var0, var10, var12, var11);
               var3.addAll(Arrays.asList(jb.h(var13, fb.angle, var2)));
            }
         }
      }

      return var3;
   }

   public static boolean h(@NotNull Player var0, @NotNull Location var1, @NotNull mk var2) {
      sb var3 = new sb(var1.toVector(), 0.3F, 1.5);
      var3.z(0.0, -1.0, 0.0);

      for (sb var5 : h(var0.getWorld(), var3, var2)) {
         if (var5.z() == var1.getY()) {
            return true;
         }
      }

      return false;
   }

   public static EnumSet h(@NotNull Player var0, @NotNull Location var1, @NotNull Location var2) {
      double var3 = x(var0);
      HashSet var5 = new HashSet();
      Vector var6 = ub.h(var2.toVector()).subtract(var1.toVector());
      sb var7 = new sb(var1.toVector(), 0.30000001192, var3);
      var7.z(var6.getX(), var6.getY(), var6.getZ());
      World var8 = var0.getWorld();

      for (int var9 = qb.h(var7.t() + 0.001); var9 <= qb.h(var7.y() - 0.001); var9++) {
         for (int var10 = qb.h(var7.v() + 0.001); var10 <= qb.h(var7.o() - 0.001); var10++) {
            for (int var11 = qb.h(var7.x() + 0.001); var11 <= qb.h(var7.z() - 0.001); var11++) {
               var5.add(var8.getBlockAt(var9, var11, var10).getType());
            }
         }
      }

      return EnumSet.copyOf(var5);
   }

   public static double h(@NotNull Player var0, @NotNull mk var1, @NotNull World var2, @NotNull Vector var3, @NotNull Vector var4) {
      double var5 = x(var0);
      sb var7 = new sb(var3, 0.3F, var5);
      var7.z(var4.getX() - var3.getX(), var4.getY() - var3.getY(), var4.getZ() - var3.getZ());
      var7.z(0.0, -0.5, 0.0);
      if (!h(var1, var7)) {
         jn.h(h(var1.m_x_R0(), var7.n(), var7.w(), var7.h()));
         return var4.getY() - var3.getY();
      }

      sb var8 = new sb(var3, 0.30000001192, var5);
      double var9 = var4.getY();
      double var11 = var4.getY() - var3.getY();
      if (var11 > 0.0) {
         double var17 = var9 + var5;

         for (sb var19 : h(var2, var7, var1)) {
            if (var19.h(var7) && !var19.h(var8) && var19.x() >= var8.z()) {
               var17 = Math.min(var17, var19.x());
            }
         }

         return var17 - var5 - var3.getY();
      } else if (var11 < 0.0) {
         double var13 = var9;

         for (sb var16 : h(var2, var7, var1)) {
            if (var16.h(var7) && !var16.h(var8) && var16.z() <= var8.x()) {
               var13 = Math.max(var13, var16.z());
            }
         }

         return var13 - var3.getY();
      } else {
         return var4.getY() - var3.getY();
      }
   }

   @NotNull
   public static Pair h(@NotNull World var0, @NotNull sb var1, boolean var2) {
      sb var3 = var1.x(0.003);
      boolean var4 = false;
      HashSet var5 = new HashSet();
      int var6 = ub.x(var1.t());
      int var7 = ub.x(var1.x());
      int var8 = ub.x(var1.v());
      int var9 = ub.h(var1.y());
      int var10 = ub.h(var1.z());
      int var11 = ub.h(var1.o());
      boolean var12 = w.h(w.pitch);
      int var13 = ub.x(var1.x() + 0.4F - 0.001);
      int var14 = ub.h(var1.z() - 0.4F + 0.001);

      for (int var15 = var6; var15 < var9; var15++) {
         for (int var16 = var8; var16 < var11; var16++) {
            for (int var17 = var7; var17 < var10; var17++) {
               Block var18 = rb.h(var0, var15, var17, var16);
               Material var19 = var18.getType();
               if (var19 != Material.AIR) {
                  if (!var4 && ja.h(var18, var19)) {
                     int var20 = var12 ? var18.getData() : h(var18);
                     if (var20 >= 8) {
                        var20 = 0;
                     }

                     float var21 = var17 + 1 - (var20 + 1) / 9.0F;
                     if (!var2) {
                        if (var1.x() <= var21 && var1.z() >= var17 && var3.h(jb.h(var18))) {
                           var4 = true;
                        }
                     } else if (var17 >= var13 && var17 < var14 && var14 >= var21) {
                        var4 = true;
                     }
                  }

                  sb[] var22 = jb.h(var18, fb.angle, var19);
                  if (var22.length == 0 || var1.h(var22)) {
                     var5.add(rb.h(var18));
                  }
               }
            }
         }
      }

      return new Pair(var5, var4);
   }

   public static double h(@NotNull Player var0) {
      return h(var0, true);
   }
}
