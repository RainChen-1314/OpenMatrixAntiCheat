package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.sb;
import me.rerere.matrix.api.HackType;
import me.rerere.matrix.thirdparty.kotlin.NoWhenBranchMatchedException;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_1j_99 {
   private static String[] fd_6_300;
   private static final long a = aq.a(-7633550940314206353L, -5850839207067062839L, MethodHandles.lookup().lookupClass()).a(198390037618440L);

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @NotNull
   public final jv m_6_895(long var1, @NotNull HackType var3) {
      var1 = a ^ var1;

      try {
         switch (C_60_244.fd_6_971[var3.ordinal()]) {
            case 1:
               return jv.angle;
            case 2:
               return jv.radius;
            case 3:
               return jv.color;
            case 4:
               return jv.chunkSize;
            case 5:
               return jv.capacity;
            case 6:
               return jv.margin;
            case 7:
               return jv.length;
            case 8:
               return jv.scale;
            case 9:
               return jv.priority;
            case 10:
               return jv.health;
            case 11:
               return jv.damage;
            case 12:
               return jv.count;
            case 13:
               return jv.size;
            case 14:
               return jv.delay;
            case 15:
               return jv.depth;
            default:
               throw new NoWhenBranchMatchedException();
         }
      } catch (NoWhenBranchMatchedException var4) {
         throw a(var4);
      }
   }

   @Nullable
   public final jv m_6_896(long var1, @Nullable String var3) {
      var1 = a ^ var1;
      Iterable var5 = (Iterable)jv.m_6_R1(new Object[0]);
      int var10000 = sb.m_2_3534();
      boolean var6 = false;
      int var4 = var10000;

      label27:
      for (Object var12 : var5) {
         label25:
         while (true) {
            Object var8 = var12;
            var12 = var8;

            do {
               jv var9 = (jv)var12;
               boolean var10 = false;
               if (!StringsKt.equals(var9.m_h_R2(), var3, true)) {
                  continue label27;
               }

               var12 = var8;
               if (var1 <= 0L) {
                  continue label25;
               }
            } while (var4 == 0);

            return (jv)var8;
         }
      }

      return (jv)null;
   }

   public static void m_6_897(String[] var0) {
      fd_6_300 = var0;
   }

   public static String[] m_6_898() {
      return fd_6_300;
   }

   static {
      if (m_6_898() != null) {
         m_6_897(new String[1]);
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }
}
