package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_6f_286 extends C_6L_265 {
   @NotNull
   private final String fd_0_1095;
   private static int[] fd_4_1096;
   private static final long b = aq.a(1760689370662823216L, -5563682995723805879L, MethodHandles.lookup().lookupClass()).a(85334496930551L);

   @NotNull
   public final String m_0_2308(Object[] var1) {
      return this.fd_0_1095;
   }

   public C_6f_286(@NotNull String var1, @NotNull String var2) {
      super(var1, null);
      this.fd_0_1095 = var2;
   }

   @NotNull
   public final String m_6_2309(@Nullable Object var1, @Nullable Object var2, long var3) {
      var3 = b ^ var3;
      long var5 = var3 ^ 71553013390107L;
      return C_6h_288.fd_0_1097.m_6_2319(var5, this);
   }

   public static void m_6_2310(int[] var0) {
      fd_4_1096 = var0;
   }

   public static int[] m_6_2311() {
      return fd_4_1096;
   }

   static {
      if (m_6_2311() == null) {
         m_6_2310(new int[3]);
      }
   }
}
