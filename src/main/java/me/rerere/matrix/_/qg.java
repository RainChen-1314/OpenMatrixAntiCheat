package me.rerere.matrix._;

public final class qg {
   private static int fd_6_1619;

   public final void h(boolean var1) {
      gg.m_4_2767(new Object[]{var1});
   }

   public final boolean m_6_3326(Object[] var1) {
      return gg.m_2_2765(new Object[0]);
   }

   public static void m_6_3327(int var0) {
      fd_6_1619 = var0;
   }

   public static int m_6_3328() {
      return fd_6_1619;
   }

   public static int m_2_3329() {
      int var0 = m_6_3328();

      try {
         return var0 == 0 ? 92 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   static {
      if (m_2_3329() == 0) {
         m_6_3327(80);
      }
   }
}
