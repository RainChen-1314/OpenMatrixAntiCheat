package me.rerere.matrix.C__;

import java.util.ArrayList;

public final class C_11_66 implements C_6Q_270 {
   private static int[] fd_2_175;

   public C_11_66(ArrayList var1) {
      this.fd_6_174 = var1;
   }

   public void m_6_606(Object[] var1) {
      Object var2 = var1[0];
      this.fd_6_174.add(var2);
   }

   public static void m_6_607(int[] var0) {
      fd_2_175 = var0;
   }

   public static int[] m_6_608() {
      return fd_2_175;
   }

   static {
      if (m_6_608() == null) {
         m_6_607(new int[2]);
      }
   }
}
