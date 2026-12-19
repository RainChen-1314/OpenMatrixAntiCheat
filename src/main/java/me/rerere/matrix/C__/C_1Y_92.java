package me.rerere.matrix.C__;

import java.util.Comparator;
import java.util.Map.Entry;
import me.rerere.matrix._.dk;
import me.rerere.matrix.thirdparty.kotlin.comparisons.ComparisonsKt;

public final class C_1Y_92 implements Comparator {
   private static int[] fd_6_279;

   @Override
   public final int compare(Object var1, Object var2) {
      Entry var3 = (Entry)var2;
      boolean var4 = false;
      Comparable var10000 = ((dk)var3.getValue()).m_6_R3(new Object[0]);
      var3 = (Entry)var1;
      Comparable var5 = var10000;
      var4 = false;
      return ComparisonsKt.compareValues(var5, ((dk)var3.getValue()).m_6_R3(new Object[0]));
   }

   public static void m_6_836(int[] var0) {
      fd_6_279 = var0;
   }

   public static int[] m_6_837() {
      return fd_6_279;
   }

   static {
      if (m_6_837() != null) {
         m_6_836(new int[1]);
      }
   }
}
