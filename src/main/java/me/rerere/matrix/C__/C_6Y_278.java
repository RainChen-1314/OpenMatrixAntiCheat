package me.rerere.matrix.C__;

import java.util.ArrayList;
import me.rerere.matrix.thirdparty.kotlin.collections.ArraysKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_6Y_278 {
   private static String fd_6_1071;

   @NotNull
   public final C_6i_289 m_6_2250(@NotNull Object... var1) {
      return new C_6i_289(new ArrayList(ArraysKt.toList(var1)));
   }

   public static void m_6_2251(String var0) {
      fd_6_1071 = var0;
   }

   public static String m_6_2252() {
      return fd_6_1071;
   }

   static {
      if (m_6_2252() == null) {
         m_6_2251("dZJDnb");
      }
   }
}
