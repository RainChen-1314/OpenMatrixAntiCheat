package me.rerere.matrix.C__;

import me.rerere.matrix.Matrix;
import me.rerere.matrix._.ub;
import me.rerere.matrix.thirdparty.kotlin.TuplesKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.util.Vector;

public final class C_1n_102 {
   @NotNull
   private final Vector fd_1_301;
   private final float fd_9_302;
   private final float fd_2_303;
   private final double fd_4_304;
   private final double fd_0_305;
   private final double fd_6_306;
   private static Matrix[] fd_5_307;

   public C_1n_102(double var1, double var3, double var5, float var7, float var8) {
      this.fd_6_306 = var1;
      this.fd_4_304 = var3;
      this.fd_0_305 = var5;
      this.fd_9_302 = var7;
      this.fd_2_303 = var8;
      this.fd_1_301 = new Vector(this.fd_6_306, this.fd_4_304, this.fd_0_305);
   }

   public final double m_2_R0(Object[] var1) {
      return this.fd_6_306;
   }

   @NotNull
   public final Vector m_6_R0(Object[] var1) {
      return this.fd_1_301;
   }

   public final float m_6_R1(Object[] var1) {
      return this.fd_2_303;
   }

   public final float m_2_R1(Object[] var1) {
      return this.fd_9_302;
   }

   @NotNull
   public final Vector m_2_R2(Object[] var1) {
      return ub.m_6_3581(TuplesKt.to(this.fd_9_302, this.fd_2_303));
   }

   public final double m_6_R2(Object[] var1) {
      return this.fd_0_305;
   }

   public final double m_0_908(Object[] var1) {
      return this.fd_4_304;
   }

   public static void m_6_909(Matrix[] var0) {
      fd_5_307 = var0;
   }

   public static Matrix[] m_6_910() {
      return fd_5_307;
   }

   static {
      if (m_6_910() == null) {
         m_6_909(new Matrix[5]);
      }
   }
}
