package me.rerere.matrix.C__;

import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class C_2J_133 extends C_2n_164 {
   private static boolean fd_4_444;

   public boolean m_2_1196(Object[] var1) {
      Class var2 = (Class)var1[0];
      return (Boolean)this.fd_0_443.invoke(var2.getSimpleName());
   }

   public C_2J_133(Function1 var1) {
      this.fd_0_443 = var1;
   }

   public static void m_6_1198(boolean var0) {
      fd_4_444 = var0;
   }

   public static boolean m_6_1199() {
      return fd_4_444;
   }

   public static boolean m_2_1200() {
      boolean var0 = m_6_1199();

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
      if (m_6_1199()) {
         m_6_1198(true);
      }
   }
}
