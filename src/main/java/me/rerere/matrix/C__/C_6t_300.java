package me.rerere.matrix.C__;

import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_6t_300 {
   private final long fd_2_1129;
   @NotNull
   private final PacketWrapper fd_6_1130;
   private static boolean fd_0_1131;

   public C_6t_300(@NotNull PacketWrapper var1, long var2) {
      this.fd_6_1130 = var1;
      this.fd_2_1129 = var2;
   }

   @NotNull
   public final PacketWrapper m_6_R0(Object[] var1) {
      return this.fd_6_1130;
   }

   public final long m_6_R1(Object[] var1) {
      return this.fd_2_1129;
   }

   public static void m_6_2404(boolean var0) {
      fd_0_1131 = var0;
   }

   public static boolean m_6_2405() {
      return fd_0_1131;
   }

   public static boolean m_2_2406() {
      boolean var0 = m_6_2405();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   static {
      if (!m_6_2405()) {
         m_6_2404(true);
      }
   }
}
