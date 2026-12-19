package me.rerere.matrix.C__;

import me.rerere.matrix._.kf;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.reflect.KProperty;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_1O_83 extends C_1J_78 {
   private Object fd_1_233;
   private final Object fd_4_234;
   private static int fd_5_235;

   @Override
   public void m_6_R0() {
      this.fd_1_233 = this._/* $VF was: 6 */(new Object[0]).m_h_R2().get(this._/* $VF was: 6 */(new Object[0]), this.fd_4_234);
   }

   public final Object m_6_745(@NotNull kf var1, @NotNull KProperty var2) {
      return this.fd_1_233;
   }

   public final Object m_6_746(Object[] var1) {
      return this.fd_4_234;
   }

   public C_1O_83(@NotNull String var1, @NotNull kf var2, Object var3) {
      super(var1, var2, null);
      this.fd_4_234 = var3;
      this.fd_1_233 = this.fd_4_234;
   }

   public static void m_6_747(int var0) {
      fd_5_235 = var0;
   }

   public static int m_6_R1() {
      return fd_5_235;
   }

   public static int m_2_748() {
      int var0 = m_6_R1();

      try {
         return var0 == 0 ? 1 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   static {
      if (m_2_748() == 0) {
         m_6_747(13);
      }
   }
}
