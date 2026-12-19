package me.rerere.matrix.C__;

public final class C_1q_104 {
   private Object fd_2_310;
   private Object fd_6_311;
   private static int[] fd_0_312;

   public final Object m_2_916(Object[] var1) {
      return this.fd_6_311;
   }

   public final void m_6_R0(Object[] var1) {
      Object var2 = var1[0];
      this.fd_2_310 = this.fd_6_311;
      this.fd_6_311 = var2;
   }

   public final Object m_6_R1(Object[] var1) {
      return this.fd_2_310;
   }

   public C_1q_104(Object var1) {
      this.fd_6_311 = var1;
      this.fd_2_310 = var1;
   }

   public static void m_6_919(int[] var0) {
      fd_0_312 = var0;
   }

   public static int[] m_6_920() {
      return fd_0_312;
   }

   static {
      if (m_6_920() != null) {
         m_6_919(new int[5]);
      }
   }
}
