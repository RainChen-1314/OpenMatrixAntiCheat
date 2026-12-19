package me.rerere.matrix.C__;

import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_16_70 {
   private final int fd_0_194;
   private final double fd_6_195;
   private final double fd_5_196;
   @NotNull
   private final C_15_69 fd_4_197;
   private final double fd_1_198;
   private static Matrix[] fd_2_199;

   public final int m_6_R0(Object[] var1) {
      return this.fd_0_194;
   }

   @NotNull
   public final C_15_69 m_6_R1(Object[] var1) {
      return this.fd_4_197;
   }

   public final double m_0_649(Object[] var1) {
      return this.fd_6_195;
   }

   public C_16_70(@NotNull C_15_69 var1, double var2, double var4, double var6, int var8) {
      this.fd_4_197 = var1;
      this.fd_5_196 = var2;
      this.fd_6_195 = var4;
      this.fd_1_198 = var6;
      this.fd_0_194 = var8;
   }

   public final double m_2_650(Object[] var1) {
      return this.fd_5_196;
   }

   public final double m_6_R2(Object[] var1) {
      return this.fd_1_198;
   }

   public static void m_6_651(Matrix[] var0) {
      fd_2_199 = var0;
   }

   public static Matrix[] m_6_652() {
      return fd_2_199;
   }

   static {
      if (m_6_652() != null) {
         m_6_651(new Matrix[4]);
      }
   }
}
