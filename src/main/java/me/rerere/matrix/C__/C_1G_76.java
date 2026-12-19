package me.rerere.matrix.C__;

import java.util.Comparator;
import me.rerere.matrix.thirdparty.kotlin.comparisons.ComparisonsKt;

public final class C_1G_76 implements Comparator {
   private static String fd_6_205;

   @Override
   public final int compare(Object var1, Object var2) {
      C_2z_176 var3 = (C_2z_176)var1;
      boolean var4 = false;
      Comparable var10000 = var3.m_2_R1(new Object[0]);
      var3 = (C_2z_176)var2;
      Comparable var5 = var10000;
      var4 = false;
      return ComparisonsKt.compareValues(var5, var3.m_2_R1(new Object[0]));
   }

   public static void m_6_676(String var0) {
      fd_6_205 = var0;
   }

   public static String m_6_677() {
      return fd_6_205;
   }

   static {
      if (m_6_677() != null) {
         m_6_676("KMXLP");
      }
   }
}
