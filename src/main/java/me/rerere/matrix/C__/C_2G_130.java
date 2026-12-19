package me.rerere.matrix.C__;

import me.rerere.matrix.Matrix;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.py;
import me.rerere.matrix.misc.compatibility.Cancelable;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_2G_130 implements Function0 {
   private Cancelable fd_6_424;
   @NotNull
   private final mk fd_2_425;

   public void m_0_1177(Object[] var1) {
      this.fd_2_425.m_3_3180(new Object[0]);
      this.fd_2_425.m_2_R5(new Object[0]);
      py var2 = this.fd_2_425.m_h_R5();

      for (kf var4 : var2.h()) {
         if (var4.m_h_R1().m_h_R1() && !this.fd_2_425.h(var4.m_h_R1()) && var4.m_h_R1().h(this.fd_2_425.z().getWorld())) {
            try {
               var4.x();
            } catch (Exception var6) {
               var6.printStackTrace();
               Matrix.damage.h().getLogger().warning(m_6_R0(new Object[]{var4.m_h_R1().name(), var6.getClass().getName()}));
            }
         }
      }
   }

   public C_2G_130(@NotNull mk var1) {
      this.fd_2_425 = var1;
   }

   public final void m_6_R1(Object[] var1) {
      Cancelable var10000 = this.fd_6_424;
      if (this.fd_6_424 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("task");
         var10000 = null;
      }

      var10000.cancel();
   }

   public final void m_2_1180(Object[] var1) {
      this.fd_6_424 = FoliaSupport.runAtFixedRateSyncForPlayer$default(FoliaSupport.INSTANCE, this.fd_2_425.z(), this, null, 1L, 1L, 4, null);
   }
}
