package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class C_23_117 extends C_2n_164 {
   private static String fd_4_373;
   private static final long a = aq.a(6474559517809246152L, 4224037192847259695L, MethodHandles.lookup().lookupClass()).a(152155927004098L);

   public C_23_117(Function1 var1) {
      this.fd_0_372 = var1;
   }

   public boolean m_2_1072(Object[] var1) {
      Field var4 = (Field)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 128309609547185L;
      C_2O_138 var7 = new C_2O_138();
      this.fd_0_372.invoke(var7);
      return var7.m_6_1219(var4.getType(), var5);
   }

   public static void m_6_1073(String var0) {
      fd_4_373 = var0;
   }

   public static String m_6_1074() {
      return fd_4_373;
   }

   static {
      if (m_6_1074() == null) {
         m_6_1073("Fi7L7b");
      }
   }
}
