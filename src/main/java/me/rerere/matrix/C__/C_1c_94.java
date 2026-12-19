package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public final class C_1c_94 {
   @NotNull
   private final List fd_6_282 = new ArrayList();
   private static final long a = aq.a(-3494073806652931500L, -6946690496567929081L, MethodHandles.lookup().lookupClass()).a(88598957382783L);

   public final void m_6_840(@NotNull C_1s_106 var1) {
      this.fd_6_282.remove(var1);
   }

   @NotNull
   public final Collection m_6_841(@NotNull Player var1, long var2) {
      var2 = a ^ var2;
      Iterable var5 = this.fd_6_282;
      boolean var6 = false;
      int var10000 = sb.m_6_3533();
      Iterable var7 = var5;
      var var8 = new ArrayList();
      int var4 = var10000;
      boolean var9 = false;

      label34:
      for (Object var11 : var7) {
         C_1s_106 var12 = (C_1s_106)var11;
         boolean var13 = false;
         Iterable var16 = var12.m_6_924(var1);

         do {
            try {
               if (var2 > 0L) {
                  if (var4 != 0) {
                     return var8;
                  }

                  CollectionsKt.addAll(var8, var16);
               }

               if (var4 == 0) {
                  continue label34;
               }
            } catch (ls var14) {
               throw a(var14);
            }
         } while (var2 <= 0L);
         break;
      }

      return var8;
   }

   public final void m_2_842(@NotNull C_1s_106 var1) {
      this.fd_6_282.add(var1);
   }

   private static ls a(ls var0) {
      return var0;
   }
}
