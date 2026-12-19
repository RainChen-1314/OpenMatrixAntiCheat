package me.rerere.matrix.C__;

import me.rerere.matrix._.kf;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public abstract class C_1J_78 {
   @NotNull
   private final kf fd_2_220;
   @NotNull
   private final String fd_6_221;
   private static String[] fd_0_222;

   @NotNull
   public final kf m_6_R0(Object[] var1) {
      return this.fd_2_220;
   }

   public abstract void m_6_R0();

   @NotNull
   public final String m_6_R1(Object[] var1) {
      return this.fd_6_221;
   }

   public static void m_6_722(String[] var0) {
      fd_0_222 = var0;
   }

   public static String[] m_6_R1() {
      return fd_0_222;
   }

   static {
      if (m_6_R1() != null) {
         m_6_722(new String[1]);
      }
   }
}
