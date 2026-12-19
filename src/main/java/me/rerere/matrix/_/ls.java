package me.rerere.matrix._;

import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class ls extends IllegalStateException {
   private static Matrix[] fd_6_1507;

   public ls(@NotNull String var1) {
      super(var1);
   }

   @Override
   public void printStackTrace() {
      System.err.println(this.getMessage());
   }

   public static void m_6_3081(Matrix[] var0) {
      fd_6_1507 = var0;
   }

   public static Matrix[] m_6_3082() {
      return fd_6_1507;
   }

   static {
      if (m_6_3082() != null) {
         m_6_3081(new Matrix[3]);
      }
   }
}
