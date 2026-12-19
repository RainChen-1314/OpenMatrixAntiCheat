package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.dk;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.sb;
import me.rerere.matrix._.uj;
import me.rerere.matrix._.uk;
import me.rerere.matrix.thirdparty.kotlin.ranges.RangesKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_0D_14 implements Runnable {
   @NotNull
   private final HashMap fd_2_52;
   @NotNull
   private final uk fd_6_53;
   private static int fd_0_54;
   private static final long a = aq.a(2476886903725416266L, 4565748948016993380L, MethodHandles.lookup().lookupClass()).a(254229857616264L);

   public C_0D_14(@NotNull uk var1) {
      this.fd_6_53 = var1;
      this.fd_2_52 = new HashMap();
   }

   @Override
   public void run() {
      long var1 = a ^ 54619383910177L;
      long var3 = var1 ^ 112708946584828L;
      int var5 = sb.m_2_3534();

      label70:
      for (Object var10000 : this.fd_6_53.h().values()) {
         while (true) {
            mk var7 = (mk)var10000;
            uj var8 = var7.m_h_R13();
            Iterator var9 = var8.h().entrySet().iterator();

            while (true) {
               if (!var9.hasNext()) {
                  continue label70;
               }

               Entry var10 = (Entry)var9.next();
               jv var11 = (jv)var10.getKey();
               dk var12 = (dk)var10.getValue();

               label63: {
                  label76: {
                     try {
                        if (var5 == 0) {
                           break label76;
                        }

                        var10000 = (Integer)this.fd_2_52.get(var11);
                        if (var5 == 0) {
                           break;
                        }
                     } catch (ls var16) {
                        throw a(var16);
                     }

                     if (var5 == 0) {
                        break;
                     }

                     try {
                        if (var10000 != null) {
                           var18 = var10000;
                           break label63;
                        }
                     } catch (ls var17) {
                        throw a(var17);
                     }
                  }

                  var18 = 0;
               }

               int var13 = var18 + 1;
               Integer var14 = var13;

               label47: {
                  try {
                     this.fd_2_52.put(var11, var14);
                     if (var5 == 0) {
                        break label47;
                     }

                     if (var13 < RangesKt.coerceAtLeast(var11.m_4_R1(new Object[0]), 1)) {
                        continue;
                     }
                  } catch (ls var15) {
                     throw a(var15);
                  }

                  this.fd_2_52.put(var11, 0);
                  Object[] var10004 = new Object[]{null, var11.m_0_R1(new Object[0])};
                  var10004[0] = var3;
                  var12.m_2_2600(var10004);
               }

               if (var5 == 0) {
                  return;
               }
            }
         }
      }
   }

   public static void m_6_206(int var0) {
      fd_0_54 = var0;
   }

   public static int m_6_207() {
      return fd_0_54;
   }

   public static int m_2_208() {
      int var0 = m_6_207();

      try {
         return var0 == 0 ? 72 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (m_2_208() != 0) {
         m_6_206(99);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
