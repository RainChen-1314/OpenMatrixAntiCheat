package me.rerere.matrix.C__;

import me.rerere.matrix._.kf;
import me.rerere.matrix.thirdparty.kotlin.reflect.KProperty;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_1S_87 extends C_1J_78 {
   @Nullable
   private final Object fd_1_265;
   @Nullable
   private Object fd_4_266;
   private static String[] fd_5_267;

   @Nullable
   public final Object m_6_806(Object[] var1) {
      return this.fd_1_265;
   }

   public void m_6_807() {
      this.fd_4_266 = this._/* $VF was: 6 */(new Object[0]).m_h_R2().get(this._/* $VF was: 6 */(new Object[0]), this.fd_1_265);
   }

   @Nullable
   public final Object m_6_808(@NotNull kf var1, @NotNull KProperty var2) {
      return this.fd_4_266;
   }

   public C_1S_87(@NotNull String var1, @NotNull kf var2, @Nullable Object var3) {
      super(var1, var2, null);
      this.fd_1_265 = var3;
      this.fd_4_266 = this.fd_1_265;
   }

   public static void m_2_809(String[] var0) {
      fd_5_267 = var0;
   }

   public static String[] m_2_810() {
      return fd_5_267;
   }

   static {
      if (m_2_810() == null) {
         m_2_809(new String[4]);
      }
   }
}
