package me.rerere.matrix.C__;

import java.lang.reflect.Field;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class C_20_114 extends C_2n_164 {
   private static int fd_4_341;

   public C_20_114(Function1 var1) {
      this.fd_0_340 = var1;
   }

   public boolean m_2_977(Object[] var1) {
      Field var2 = (Field)var1[0];
      return (Boolean)this.fd_0_340.invoke(var2.getName());
   }

   public static void m_6_978(int var0) {
      fd_4_341 = var0;
   }

   public static int m_6_979() {
      return fd_4_341;
   }

   public static int m_2_980() {
      int var0 = m_6_979();

      try {
         return var0 == 0 ? 29 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   static {
      if (m_6_979() != 0) {
         m_6_978(37);
      }
   }
}
