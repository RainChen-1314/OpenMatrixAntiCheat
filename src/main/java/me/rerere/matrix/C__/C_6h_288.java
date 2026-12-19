package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import me.rerere.matrix._.al;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.NoWhenBranchMatchedException;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.file.YamlFile;

public final class C_6h_288 {
   @NotNull
   public static final C_6h_288 fd_0_1097 = new C_6h_288();
   @NotNull
   private static final Map fd_6_1098 = new LinkedHashMap();
   @NotNull
   private static final Map fd_5_1099 = new LinkedHashMap();
   @Nullable
   private static YamlFile fd_4_1100;
   @Nullable
   private static al fd_1_1101;
   private static String[] fd_2_1102;
   private static final long a = aq.a(-5063580389673613695L, -1747159567111639769L, MethodHandles.lookup().lookupClass()).a(890916679043L);

   @NotNull
   public final String m_6_2319(long var1, @NotNull C_6f_286 var3) {
      var1 = a ^ var1;
      long var4 = var1 ^ 79692704588345L;
      int var6 = sb.m_2_3534();

      String var10000;
      label22: {
         label21: {
            try {
               var10000 = (String)fd_6_1098.get(var3._/* $VF was: 2 */(new Object[0]));
               if (var6 == 0) {
                  break label21;
               }

               if (var10000 != null) {
                  break label22;
               }
            } catch (NoWhenBranchMatchedException var10) {
               throw a(var10);
            }

            var10000 = this.m_2_R1(new Object[]{var4, var3});
         }

         String var7 = var10000;
         fd_6_1098.put(var3._/* $VF was: 2 */(new Object[0]), var7);
         return var7;
      }

      String var8 = var10000;
      boolean var9 = false;
      return var8;
   }

   static {
      m_6_2325(null);
   }

   public final synchronized void m_6_2322(@NotNull al var1, long var2) {
      var2 = a ^ var2;
      long var4 = var2 ^ 80451574184803L;
      fd_1_1101 = var1;
      fd_4_1100 = var1.h();
      fd_6_1098.clear();
      fd_5_1099.clear();
      this.m_6_2324(new Object[]{var4});
   }

   @NotNull
   public final List m_6_2323(@NotNull C_67_251 var1, long var2) {
      var2 = a ^ var2;
      long var4 = var2 ^ 36140084112493L;
      int var6 = sb.m_6_3533();

      List var10000;
      label22: {
         label21: {
            try {
               var10000 = (List)fd_5_1099.get(var1._/* $VF was: 2 */(new Object[0]));
               if (var6 != 0) {
                  break label21;
               }

               if (var10000 != null) {
                  break label22;
               }
            } catch (NoWhenBranchMatchedException var10) {
               throw a(var10);
            }

            var10000 = this.m_2_R0(new Object[]{var4, var1});
         }

         List var7 = var10000;
         fd_5_1099.put(var1._/* $VF was: 2 */(new Object[0]), var7);
         return var7;
      }

      List var8 = var10000;
      boolean var9 = false;
      return var8;
   }

   public static void m_6_2325(String[] var0) {
      fd_2_1102 = var0;
   }

   public static String[] m_6_2326() {
      return fd_2_1102;
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }
}
