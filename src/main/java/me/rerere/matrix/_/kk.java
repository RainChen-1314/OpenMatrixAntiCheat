package me.rerere.matrix._;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class kk {
   private final xb fd_2_1466 = new xb(ee.class, 5);
   @Nullable
   private ee fd_6_1467;
   private static int[] fd_0_1468;

   @Nullable
   public ee m_h_R0() {
      return this.fd_6_1467;
   }

   public ee h(int var1) {
      return ((ee[])this.fd_2_1466.m_h_R1())[4 - var1];
   }

   public void h(ee var1) {
      this.fd_2_1466.h(var1);
      this.fd_6_1467 = var1;
   }

   public void m_h_R1() {
      this.fd_6_1467 = null;
      this.fd_2_1466.m_2_3757(new Object[0]);
   }

   public static void m_6_2992(int[] var0) {
      fd_0_1468 = var0;
   }

   public static int[] m_6_2993() {
      return fd_0_1468;
   }

   static {
      if (m_6_2993() != null) {
         m_6_2992(new int[3]);
      }
   }
}
