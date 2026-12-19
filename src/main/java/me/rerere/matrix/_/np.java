package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import java.util.logging.Logger;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public final class np {
   private static String[] fd_6_1593;
   private static final long a = aq.a(323064231618738372L, 1003486546367525379L, MethodHandles.lookup().lookupClass()).a(197611819241162L);

   @NotNull
   public static final Logger h() {
      return Matrix.damage.h().getLogger();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static final void m_6_3229(@NotNull String var0, long var1, byte var3) {
      long var4 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      Iterable var7 = Bukkit.getOnlinePlayers();
      boolean var8 = false;
      int var10000 = sb.m_2_3534();
      Iterator var9 = var7.iterator();
      int var6 = var10000;

      label38:
      while (var9.hasNext()) {
         Object var10 = var9.next();
         Player var11 = (Player)var10;
         boolean var12 = false;

         try {
            var11.sendMessage(var0);
         } catch (ls var13) {
            throw a(var13);
         }

         do {
            try {
               var10000 = var6;
               if (var1 > 0L) {
                  if (var6 == 0) {
                     return;
                  }

                  var10000 = var6;
               }

               if (var10000 != 0) {
                  continue label38;
               }
            } catch (ls var14) {
               throw a(var14);
            }
         } while (var3 >= 0);
         break;
      }

      Bukkit.getConsoleSender().sendMessage(var0);
   }

   public static final void m_6_3230(@NotNull Function0 var0) {
      Bukkit.getScheduler().runTask((Plugin)Matrix.damage.h(), () -> var0.invoke());
   }

   public static void m_6_3231(String[] var0) {
      fd_6_1593 = var0;
   }

   public static String[] m_6_3232() {
      return fd_6_1593;
   }

   static {
      if (m_6_3232() != null) {
         m_6_3231(new String[3]);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
