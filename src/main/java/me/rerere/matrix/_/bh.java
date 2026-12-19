package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.HashMap;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class bh {
   @NotNull
   private final HashMap fd_2_1173;
   @NotNull
   private final mk fd_6_1174;
   private static String fd_0_1175;
   private static final long a = aq.a(-4214830236544649182L, -8239066846370805149L, MethodHandles.lookup().lookupClass()).a(71961689844308L);

   public final void h(@NotNull dg var1) {
      this.fd_2_1173.put(var1.m_h_R0(), var1);
   }

   @NotNull
   public final Collection m_h_R0() {
      return this.fd_2_1173.values();
   }

   public final void h(@NotNull int[] var1) {
      long var2 = a ^ 28544421997912L;
      int[] var5 = var1;
      int var10000 = sb.m_2_3534();
      boolean var6 = false;
      int var4 = var10000;
      int var7 = 0;
      int var8 = var5.length;

      while (var7 < var8) {
         int var9 = var5[var7];
         int var10 = var9;
         boolean var11 = false;

         try {
            this.fd_2_1173.remove(var10);
            var7++;
            if (var4 != 0 && var4 != 0) {
               continue;
            }
            break;
         } catch (ls var12) {
            throw a(var12);
         }
      }
   }

   public bh(@NotNull mk var1) {
      this.fd_6_1174 = var1;
      this.fd_2_1173 = new HashMap();
   }

   @Nullable
   public final dg h(int var1) {
      return (dg)this.fd_2_1173.get(var1);
   }

   public final void m_h_R1() {
      long var1 = a ^ 49122352776652L;
      long var3 = var1 ^ 71813408740707L;
      Iterable var6 = this.fd_2_1173.values();
      int var10000 = sb.m_2_3534();
      boolean var7 = false;
      int var5 = var10000;

      for (Object var9 : var6) {
         dg var10 = (dg)var9;
         boolean var11 = false;

         try {
            var10.m_6_R0(new Object[]{var3});
            if (var5 != 0 && var5 != 0) {
               continue;
            }
            break;
         } catch (ls var12) {
            throw a(var12);
         }
      }
   }

   public static void m_6_2541(String var0) {
      fd_0_1175 = var0;
   }

   public static String m_6_2542() {
      return fd_0_1175;
   }

   static {
      if (m_6_2542() != null) {
         m_6_2541("CPXuMb");
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
