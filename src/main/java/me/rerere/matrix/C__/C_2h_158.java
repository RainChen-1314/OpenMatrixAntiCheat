package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.collections.ArraysKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class C_2h_158 extends C_2n_164 {
   private static boolean fd_4_537;
   private static final long a = aq.a(-8503376463571555437L, 6043719964758570241L, MethodHandles.lookup().lookupClass()).a(97551721148767L);

   public boolean m_2_1440(Object[] var1) {
      Method var4 = (Method)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 121556809589536L;

      Class var10000;
      try {
         var10000 = (Class)ArraysKt.getOrNull(var4.getParameterTypes(), this.fd_5_536);
         if (var10000 == null) {
            return this.fd_1_535;
         }
      } catch (ls var9) {
         throw a(var9);
      }

      Class var7 = var10000;
      C_2O_138 var8 = new C_2O_138();
      this.fd_0_534.invoke(var8);
      return var8.m_6_1219(var7, var5);
   }

   public C_2h_158(int var1, boolean var2, Function1 var3) {
      this.fd_5_536 = var1;
      this.fd_1_535 = var2;
      this.fd_0_534 = var3;
   }

   public static void m_6_1441(boolean var0) {
      fd_4_537 = var0;
   }

   public static boolean m_6_1442() {
      return fd_4_537;
   }

   public static boolean m_2_1443() {
      boolean var0 = m_6_1442();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (!m_2_1443()) {
         m_6_1441(true);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
