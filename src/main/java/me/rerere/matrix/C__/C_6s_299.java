package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_6s_299 extends C_6n_294 {
   @NotNull
   private String fd_2_1127;
   private static boolean fd_0_1128;
   private static final long a = aq.a(4872307548530958180L, -925996622092634200L, MethodHandles.lookup().lookupClass()).a(141679465344208L);

   public final void m_6_2393(@NotNull String var1) {
      this.fd_2_1127 = var1;
   }

   @NotNull
   public final String m_2_2394(Object[] var1) {
      return this.fd_2_1127;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @NotNull
   public final C_6s_299 m_6_2395(long var1, @NotNull Pair... var3) {
      var1 = a ^ var1;
      Pair[] var5 = var3;
      boolean var6 = false;
      int var7 = 0;
      int var10000 = sb.m_2_3534();
      int var8 = var5.length;
      int var4 = var10000;

      label37:
      while (var7 < var8) {
         Pair var9 = var5[var7];
         Pair var10 = var9;
         boolean var11 = false;

         try {
            if (var1 < 0L) {
               return this;
            }

            this.fd_2_1127 = StringsKt.replace$default(this.fd_2_1127, m_6_R0(new Object[]{var10.getFirst()}), (String)var10.getSecond(), false, 4, null);
            var7++;
         } catch (ls var12) {
            throw b(var12);
         }

         do {
            try {
               if (var4 == 0) {
                  return this;
               }

               if (var4 != 0) {
                  continue label37;
               }
            } catch (ls var13) {
               throw b(var13);
            }
         } while (var1 <= 0L);

         return this;
      }

      return this;
   }

   @NotNull
   public final C_6s_299 m_6_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 53999194632407L;
      String var10001 = this.fd_2_1127;
      Object[] var10007 = new Object[]{null, null, null, null, var4};
      var10007[2] = 1;
      var10007[1] = 0;
      var10007[0] = var10001;
      this.fd_2_1127 = C_4c_218.m_6_R1(var10007);
      return this;
   }

   @NotNull
   public final String m_6_2398(@Nullable Object var1, @Nullable Object var2) {
      return this.fd_2_1127;
   }

   public C_6s_299(@NotNull C_6f_286 var1) {
      long var2 = a ^ 136186950009031L;
      long var4 = var2 ^ 131386864075444L;
      super(null);
      this.fd_2_1127 = var1.m_6_2309(var1, null, var4);
   }

   public static void m_2_2399(boolean var0) {
      fd_0_1128 = var0;
   }

   public static boolean m_0_2400() {
      return fd_0_1128;
   }

   public static boolean m_4_2401() {
      boolean var0 = m_0_2400();

      try {
         return !var0;
      } catch (ls var1) {
         throw b(var1);
      }
   }

   static {
      if (m_0_2400()) {
         m_2_2399(true);
      }
   }

   private static ls b(ls var0) {
      return var0;
   }
}
