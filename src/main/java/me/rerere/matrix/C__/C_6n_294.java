package me.rerere.matrix.C__;

import me.rerere.matrix._.ls;

public abstract class C_6n_294 {
   private static boolean fd_6_1116;

   public static void m_6_2354(boolean var0) {
      fd_6_1116 = var0;
   }

   public static boolean m_6_2355() {
      return fd_6_1116;
   }

   public static boolean m_2_2356() {
      boolean var0 = m_6_2355();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   static {
      if (m_6_2355()) {
         m_6_2354(true);
      }
   }
}
