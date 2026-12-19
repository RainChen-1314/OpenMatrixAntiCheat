package me.rerere.matrix._;

import javax.net.ssl.HttpsURLConnection;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class oo implements Function1 {
   public static final oo threshold;
   private static boolean fd_6_1599;

   public final void m_6_3265(Object[] var1) {
      HttpsURLConnection var2 = (HttpsURLConnection)var1[0];
   }

   static {
      if (!m_2_3268()) {
         m_6_3266(true);
      }

      threshold = new oo();
   }

   public static void m_6_3266(boolean var0) {
      fd_6_1599 = var0;
   }

   public static boolean m_6_3267() {
      return fd_6_1599;
   }

   public static boolean m_2_3268() {
      boolean var0 = m_6_3267();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
