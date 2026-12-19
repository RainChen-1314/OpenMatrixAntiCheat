package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.List;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_67_251 extends C_6L_265 {
   @NotNull
   private final List fd_0_990;
   private static boolean fd_4_991;
   private static final long b = aq.a(5876473797621440696L, 7632776347089522101L, MethodHandles.lookup().lookupClass()).a(227657997902749L);

   @NotNull
   public final List m_6_2064(Object[] var1) {
      return this.fd_0_990;
   }

   public C_67_251(@NotNull String var1, @NotNull List var2) {
      super(var1, null);
      this.fd_0_990 = var2;
   }

   @NotNull
   public final List m_6_2065(@Nullable Object var1, @Nullable Object var2, long var3) {
      var3 = b ^ var3;
      long var5 = var3 ^ 80426424085061L;
      return C_6h_288.fd_0_1097.m_6_2323(this, var5);
   }

   public static void m_6_2066(boolean var0) {
      fd_4_991 = var0;
   }

   public static boolean m_6_2067() {
      return fd_4_991;
   }

   public static boolean m_2_2068() {
      boolean var0 = m_6_2067();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (m_6_2067()) {
         m_6_2066(true);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
