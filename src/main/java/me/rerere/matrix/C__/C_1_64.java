package me.rerere.matrix.C__;

import me.rerere.matrix._.ls;
import me.rerere.matrix._.uo;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;

public final class C_1_64 {
   private static int fd_6_172;

   @NotNull
   public final uo m_6_597(@NotNull Location var1) {
      return new uo(var1.getX(), var1.getY(), var1.getZ());
   }

   public static void m_6_598(int var0) {
      fd_6_172 = var0;
   }

   public static int m_6_599() {
      return fd_6_172;
   }

   public static int m_2_600() {
      int var0 = m_6_599();

      try {
         return var0 == 0 ? 68 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   static {
      if (m_2_600() == 0) {
         m_6_598(73);
      }
   }
}
