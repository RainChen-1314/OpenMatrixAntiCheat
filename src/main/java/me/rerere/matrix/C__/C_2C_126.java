package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class C_2C_126 extends C_2n_164 {
   private static Matrix[] fd_4_400;
   private static final long a = aq.a(1358856022753165591L, 4875740035630026114L, MethodHandles.lookup().lookupClass()).a(96462764944029L);

   public boolean m_2_1139(Object[] var1) {
      long var3 = (Long)var1[0];
      Method var2 = (Method)var1[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 43183518630752L;
      C_2O_138 var7 = new C_2O_138();
      this.fd_0_399.invoke(var7);
      return var7.m_6_1219(var2.getReturnType(), var5);
   }

   public C_2C_126(Function1 var1) {
      this.fd_0_399 = var1;
   }

   public static void m_6_1141(Matrix[] var0) {
      fd_4_400 = var0;
   }

   public static Matrix[] m_6_1142() {
      return fd_4_400;
   }

   static {
      if (m_6_1142() == null) {
         m_6_1141(new Matrix[5]);
      }
   }
}
