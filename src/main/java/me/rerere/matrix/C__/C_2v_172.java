package me.rerere.matrix.C__;

import java.lang.reflect.Method;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class C_2v_172 extends C_2n_164 {
   private static String fd_4_580;

   public C_2v_172(Function1 var1) {
      this.fd_0_579 = var1;
   }

   public boolean m_2_1546(Object[] var1) {
      Method var2 = (Method)var1[0];
      return (Boolean)this.fd_0_579.invoke(var2.getName());
   }

   public static void m_6_1547(String var0) {
      fd_4_580 = var0;
   }

   public static String m_6_1548() {
      return fd_4_580;
   }

   static {
      if (m_6_1548() != null) {
         m_6_1547("L0AKE");
      }
   }
}
