package me.rerere.matrix._;

import java.util.OptionalInt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public class cj {
   private static boolean fd_6_1182;

   public static boolean m_6_R0(@NotNull String var0) {
      try {
         Integer.parseInt(var0);
         return true;
      } catch (Exception var2) {
         return false;
      }
   }

   public static double h(double var0, int var2) {
      return Math.round(var0 * Math.pow(10.0, var2)) / Math.pow(10.0, var2);
   }

   public static OptionalInt m_6_R1(@NotNull String var0) {
      try {
         int var1 = Integer.parseInt(var0);
         return OptionalInt.of(var1);
      } catch (Exception var2) {
         return OptionalInt.empty();
      }
   }

   public static float h(float var0) {
      return Math.round(var0 * 1000.0F) / 1000.0F;
   }

   public static double h(double var0) {
      return Math.round(var0 * 1000.0) / 1000.0;
   }

   public static void m_6_2564(boolean var0) {
      fd_6_1182 = var0;
   }

   public static boolean m_2_2565() {
      return fd_6_1182;
   }

   public static boolean m_6_2566() {
      boolean var0 = m_2_2565();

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
      if (m_6_2566()) {
         m_6_2564(true);
      }
   }
}
