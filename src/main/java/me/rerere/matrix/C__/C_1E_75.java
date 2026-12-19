package me.rerere.matrix.C__;

import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public final class C_1E_75 {
   private static int[] fd_6_204;

   public final boolean m_6_673(@NotNull Player var1, @NotNull String var2) {
      return Matrix.damage.h().m_h_R4().m_6_3366(var1, var2);
   }

   public static void m_6_674(int[] var0) {
      fd_6_204 = var0;
   }

   public static int[] m_6_675() {
      return fd_6_204;
   }

   static {
      if (m_6_675() == null) {
         m_6_674(new int[2]);
      }
   }
}
