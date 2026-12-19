package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import me.rerere.matrix.Matrix;

public final class wt implements Runnable {
   private static String[] fd_2_1765;
   private static final long a = aq.a(-7360256918063220430L, 7398266567857680974L, MethodHandles.lookup().lookupClass()).a(74671199561977L);

   @Override
   public final void run() {
      long var1 = a ^ 42670192425297L;
      Map var4 = this.fd_6_1764.m_h_R5().h();
      boolean var5 = false;
      int var10000 = sb.m_6_3533();
      Iterator var6 = var4.entrySet().iterator();
      int var3 = var10000;

      while (var6.hasNext()) {
         Entry var7 = (Entry)var6.next();
         Entry var8 = var7;
         boolean var9 = false;
         UUID var10 = (UUID)var8.getKey();
         mk var11 = (mk)var8.getValue();

         try {
            var11.m_h_R0().t();
            if (var3 == 0 && var3 == 0) {
               continue;
            }
            break;
         } catch (ls var12) {
            throw a(var12);
         }
      }
   }

   public wt(Matrix var1) {
      this.fd_6_1764 = var1;
   }

   public static void m_6_3742(String[] var0) {
      fd_2_1765 = var0;
   }

   public static String[] m_6_3743() {
      return fd_2_1765;
   }

   static {
      if (m_6_3743() != null) {
         m_6_3742(new String[3]);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
