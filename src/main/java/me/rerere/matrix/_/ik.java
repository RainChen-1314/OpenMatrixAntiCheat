package me.rerere.matrix._;

public final class ik {
   private static int fd_6_1412;

   public final void h(boolean var1) {
      wf.m_9_3706(new Object[]{var1});
   }

   public final boolean m_6_2864(Object[] var1) {
      return wf.m_2_R1(new Object[0]);
   }

   public static void m_6_2865(int var0) {
      fd_6_1412 = var0;
   }

   public static int m_6_2866() {
      return fd_6_1412;
   }

   public static int m_2_2867() {
      int var0 = m_6_2866();

      try {
         return var0 == 0 ? 123 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   static {
      if (m_2_2867() == 0) {
         m_6_2865(9);
      }
   }
}
