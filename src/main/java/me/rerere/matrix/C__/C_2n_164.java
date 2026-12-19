package me.rerere.matrix.C__;

import java.util.ArrayList;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public abstract class C_2n_164 {
   @NotNull
   private final ArrayList fd_6_568 = new ArrayList();
   private static int[] fd_2_569;

   public abstract boolean m_6_R0(Object[] var1);

   @NotNull
   public final ArrayList m_6_R1(Object[] var1) {
      return this.fd_6_568;
   }

   public static void m_6_1516(int[] var0) {
      fd_2_569 = var0;
   }

   public static int[] m_6_1517() {
      return fd_2_569;
   }

   static {
      if (m_6_1517() == null) {
         m_6_1516(new int[5]);
      }
   }
}
