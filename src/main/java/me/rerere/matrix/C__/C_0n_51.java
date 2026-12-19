package me.rerere.matrix.C__;

import java.util.List;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;

public abstract class C_0n_51 {
   @NotNull
   private final String fd_0_124;
   @NotNull
   private final String fd_6_125;
   @NotNull
   private final String fd_5_126;
   private boolean fd_4_127;
   @NotNull
   private final String fd_1_128;
   private static int[] fd_2_129;

   @NotNull
   public final String m_6_R0(Object[] var1) {
      return this.fd_5_126;
   }

   @NotNull
   public final String m_0_469(Object[] var1) {
      return this.fd_0_124;
   }

   public abstract void m_6_470(@NotNull CommandSender var1, @NotNull String[] var2);

   @NotNull
   public final String m_4_471() {
      return this.fd_6_125;
   }

   public C_0n_51(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull String var4) {
      this.fd_6_125 = var1;
      this.fd_5_126 = var2;
      this.fd_0_124 = var3;
      this.fd_1_128 = var4;
   }

   public final void m_6_R1(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_4_127 = var2;
   }

   public final boolean m_6_R2(Object[] var1) {
      return this.fd_4_127;
   }

   @Nullable
   public abstract List m_6_R3(Object[] var1);

   @NotNull
   public final String m_2_472(Object[] var1) {
      return this.fd_1_128;
   }

   public static void m_6_473(int[] var0) {
      fd_2_129 = var0;
   }

   public static int[] m_6_474() {
      return fd_2_129;
   }

   static {
      if (m_6_474() == null) {
         m_6_473(new int[1]);
      }
   }
}
