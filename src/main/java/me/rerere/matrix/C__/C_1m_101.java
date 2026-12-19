package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import java.util.Map.Entry;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.mk;
import me.rerere.matrix.thirdparty.kotlin.comparisons.ComparisonsKt;

public final class C_1m_101 implements Comparator {
   private static final long a = aq.a(7432379820424483130L, -1818638192541542666L, MethodHandles.lookup().lookupClass()).a(123250961418776L);

   @Override
   public final int compare(Object var1, Object var2) {
      long var3 = a ^ 61407840716207L;
      long var5 = var3 ^ 73503154674315L;
      Entry var7 = (Entry)var2;
      boolean var8 = false;
      Comparable var10000 = ((mk)var7.getValue()).m_h_R13().m_6_R1(new Object[]{var5});
      var7 = (Entry)var1;
      Comparable var9 = var10000;
      var8 = false;
      return ComparisonsKt.compareValues(var9, ((mk)var7.getValue()).m_h_R13().m_6_R1(new Object[]{var5}));
   }
}
