package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.pose.EntityPose;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityType;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_0b_39 {
   private static boolean fd_6_100;
   private static final long a = aq.a(1814440300774096475L, -6919331273478446067L, MethodHandles.lookup().lookupClass()).a(164611930909305L);

   public static final float m_6_392(@NotNull EntityType var0, long var1, @NotNull EntityPose var3) {
      var1 = a ^ var1;
      long var4 = var1 ^ 116280754916391L;
      return C_0N_24.fd_2_77.m_2_275(var0, var4, var3);
   }

   public static final float m_2_393(@NotNull EntityType var0, @NotNull EntityPose var1, long var2) {
      var2 = a ^ var2;
      long var4 = (var2 ^ 113809328011384L) >>> 8;
      int var6 = (int)((var2 ^ 113809328011384L) << 56 >>> 56);
      return C_0N_24.fd_2_77.m_6_276(var0, var1, var4, (byte)var6);
   }

   public static void m_6_394(boolean var0) {
      fd_6_100 = var0;
   }

   public static boolean m_6_395() {
      return fd_6_100;
   }

   public static boolean m_2_396() {
      boolean var0 = m_6_395();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (m_2_396()) {
         m_6_394(true);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
