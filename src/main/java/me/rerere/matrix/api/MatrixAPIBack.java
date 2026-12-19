package me.rerere.matrix.api;

import java.util.Objects;
import java.util.UUID;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.al;
import me.rerere.matrix._.cj;
import me.rerere.matrix._.dk;
import me.rerere.matrix._.ha;
import me.rerere.matrix._.hi;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.uj;
import me.rerere.matrix._.uk;
import me.rerere.matrix._.va;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class MatrixAPIBack implements MatrixAPI {
   @Override
   public double getTPS() {
      return va.h();
   }

   @Override
   public boolean isBypass(@NotNull Player var1, @NotNull HackType var2) {
      uk var3 = Matrix.m_x_R0().m_h_R5();
      mk var4 = var3.h(var1.getUniqueId());
      return var4 != null && var4.h(getCheckTypeByHackType(var2));
   }

   @Override
   public boolean isEnable(@NotNull HackType var1) {
      return getCheckTypeByHackType(var1).m_h_R1();
   }

   @Override
   public void tempBypass(@NotNull Player var1, @NotNull HackType var2, Long var3) {
      Objects.requireNonNull(var1, "null player!");
      if (var3 > 0L) {
         uk var4 = Matrix.m_x_R0().m_h_R5();
         mk var5 = var4.h(var1.getUniqueId());
         if (var5 == null) {
            throw new IllegalArgumentException("No statistics found for this player");
         }

         var5.h(getCheckTypeByHackType(var2), nb.x() + var3);
      }
   }

   @Override
   public void setVerbose(@NotNull Player var1, boolean var2, @Nullable Player var3) {
      Matrix.m_x_R0().m_h_R5().h(var1.getUniqueId()).x(var2);
      if (var2 && var3 != null) {
         Matrix.m_x_R0().m_h_R5().h(var1.getUniqueId()).h(var3.getUniqueId());
      } else {
         Matrix.m_x_R0().m_h_R5().h(var1.getUniqueId()).h((UUID)null);
      }
   }

   @Override
   public void setViolations(@NotNull Player var1, @NotNull HackType var2, int var3) {
      uk var4 = Matrix.m_x_R0().m_h_R5();
      uj var5 = var4.h(var1.getUniqueId()).m_h_R13();
      dk var6 = (dk)var5.h().get(getCheckTypeByHackType(var2));
      var6.h(var3);
   }

   @Override
   public void flag(@Nullable Player var1, @NotNull HackType var2, @Nullable String var3, @Nullable String var4, int var5) {
      if (var1 == null) {
         throw new IllegalArgumentException("null player");
      }

      if (var3 == null) {
         throw new IllegalArgumentException("null message");
      }

      if (var4 == null) {
         throw new IllegalArgumentException("null component");
      }

      if (var5 < 0) {
         throw new IllegalArgumentException("Negative VL");
      }

      if (!Bukkit.isPrimaryThread()) {
         throw new IllegalStateException("You cannot call this method asynchronously!");
      }

      uk var6 = Matrix.m_x_R0().m_h_R5();
      mk var7 = var6.h(var1.getUniqueId());
      if (var7 == null) {
         throw new IllegalArgumentException("No statistics found for this player");
      }

      uj var8 = var7.m_h_R13();
      String var9 = var1.getName();
      jv var10 = getCheckTypeByHackType(var2);
      String var11 = var10.m_h_R2();
      int var12 = ha.h(var1);
      double var13 = cj.h(va.h(), 2);
      int var15 = var8.h(var10) + var5;
      String var16 = al.health
         .replace("%player%", var9)
         .replace("%check%", var11)
         .replace("%message%", var3)
         .replace("%add_vl%", String.valueOf(var5))
         .replace("%vl%", String.valueOf(var15))
         .replace("%ping%", String.valueOf(var12))
         .replace("%tps%", String.valueOf(var13))
         .replace("%component%", var4)
         .replace("%version%", var7.m_h_R17().h());
      if (Matrix.m_x_R1()) {
         Matrix.h(var16);
      }

      for (mk var18 : var6.h().values()) {
         if (var18.m_t_R0() && (var18.m_h_R3() == null || var18.m_h_R3() != null && var1.getUniqueId().equals(var18.m_h_R3()))) {
            var18.z().sendMessage(jvmdowngrader$concat$flag$1(al.name, var16));
         }
      }

      if (hi.priority) {
         Matrix.m_x_R0().m_h_R6().h(() -> Matrix.m_x_R0().m_h_R16().h(var16));
      }

      var8.h(var7, var10, var5, var4, var3);
   }

   @Override
   public void reloadPermissionCache(@NotNull Player var1) {
      Matrix.m_x_R0().m_h_R4().h(var1);
   }

   @Override
   public void registerClientBlock(@NotNull Block var1) {
      Matrix.m_x_R0().m_h_R17().h(var1.getWorld(), var1.getX(), var1.getY(), var1.getZ());
   }

   @Override
   public boolean hasVerbose(@NotNull Player var1) {
      return Matrix.m_x_R0().m_h_R5().h(var1.getUniqueId()).m_t_R0();
   }

   @Override
   public void markAsBedrockPlayer(@NotNull Player var1) {
      Matrix.m_x_R0().m_h_R5().h(var1.getUniqueId()).m_t_R1();
   }

   @Override
   public int getLatency(Player var1) {
      return ha.h(var1);
   }

   @Override
   public boolean isBypass(@NotNull Player var1) {
      uk var2 = Matrix.m_x_R0().m_h_R5();
      mk var3 = var2.h(var1.getUniqueId());
      return var3 != null ? var3.m_x_R1() : false;
   }

   @Override
   public void setEnable(@NotNull HackType var1, boolean var2) {
      getCheckTypeByHackType(var1).h(var2);
   }

   @Override
   public void setVerbose(@NotNull Player var1, boolean var2) {
      Matrix.m_x_R0().m_h_R5().h(var1.getUniqueId()).x(var2);
      if (!var2) {
         Matrix.m_x_R0().m_h_R5().h(var1.getUniqueId()).h((UUID)null);
      }
   }

   @Override
   public int getViolations(@NotNull Player var1, @NotNull HackType var2) {
      uk var3 = Matrix.m_x_R0().m_h_R5();
      if (var3 == null) {
         return 0;
      }

      mk var4 = var3.h(var1.getUniqueId());
      if (var4 == null) {
         return 0;
      }

      uj var5 = var4.m_h_R13();
      return var5 == null ? 0 : var5.h(getCheckTypeByHackType(var2));
   }
}
