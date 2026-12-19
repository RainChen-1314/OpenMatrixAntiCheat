package me.rerere.matrix._;

public final class ds {
   private static boolean fd_6_1212;

   public final void h(boolean var1) {
      pw.m_4_3292(new Object[]{var1});
   }

   public final boolean m_2_2618(Object[] var1) {
      return pw.m_2_3291(new Object[0]);
   }

   public static void m_6_2619(boolean var0) {
      fd_6_1212 = var0;
   }

   public static boolean m_6_2620() {
      return fd_6_1212;
   }

   public static boolean m_0_2621() {
      boolean var0 = m_6_2620();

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
      if (!m_0_2621()) {
         m_6_2619(true);
      }
   }
}
