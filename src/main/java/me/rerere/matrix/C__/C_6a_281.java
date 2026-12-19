package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_6a_281 {
   private static boolean fd_6_1088;
   private static final long a = aq.a(1129991192337759161L, -6810367194030605848L, MethodHandles.lookup().lookupClass()).a(62872067417545L);

   @NotNull
   public final C_0v_59 m_2_2282(long var1, @NotNull String var3, byte var4, @NotNull String var5) {
      long var6 = (var1 << 8 | (long)var4 << 56 >>> 56) ^ a;
      long var8 = var6 ^ 112441741195392L;
      long var10 = var6 ^ 70422933641720L;
      long var12 = var6 ^ 32651335957670L;
      String var14 = C_1N_82.fd_2_230.m_6_738(new Object[]{var12});
      String var15 = C_6w_303.fd_6_1132.m_6_2409(var10, var14, var5);
      String var16 = C_1N_82.fd_2_230.m_6_740(var8, var3, var14);
      return new C_0v_59(var15, var16);
   }

   @NotNull
   public final C_0v_59 m_6_2283(@NotNull String var1, long var2, @NotNull String var4) {
      var2 = a ^ var2;
      long var5 = var2 ^ 45516626123419L;
      long var7 = var2 ^ 90797539696317L;
      long var9 = (var2 ^ 11314578431123L) >>> 8;
      int var11 = (int)((var2 ^ 11314578431123L) << 56 >>> 56);
      String var12 = C_1N_82.fd_2_230.m_6_738(new Object[]{var7});
      String var13 = C_6w_303.fd_6_1132.m_2_2412(var9, (byte)var11, var12, var4);
      String var14 = C_1N_82.fd_2_230.m_6_740(var5, var1, var12);
      return new C_0v_59(var13, var14);
   }

   public static void m_6_2284(boolean var0) {
      fd_6_1088 = var0;
   }

   public static boolean m_6_2285() {
      return fd_6_1088;
   }

   public static boolean m_2_2286() {
      boolean var0 = m_6_2285();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (!m_6_2285()) {
         m_6_2284(true);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
