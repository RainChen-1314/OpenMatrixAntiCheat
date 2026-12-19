package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Ref.BooleanRef;

public final class C_28_122 extends C_2n_164 {
   private static final long a = aq.a(2937906040407759747L, 8690943463968125954L, MethodHandles.lookup().lookupClass()).a(124387702702915L);

   public C_28_122(int[] var1) {
      this.fd_0_388 = var1;
   }

   public boolean m_2_1116(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      Method var5 = (Method)var1[2];
      long var6 = (var3 << 8 | (long)var2 << 56 >>> 56) ^ a;
      long var8 = var6 ^ 116863094916892L;
      BooleanRef var10 = new BooleanRef();
      C_2X_147.m_6_1324(var8, var5, new C_6k_291(this.fd_0_388, var10));
      return var10.element;
   }
}
