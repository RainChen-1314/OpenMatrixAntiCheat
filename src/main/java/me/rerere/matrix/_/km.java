package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.kotlin.collections.ArraysKt;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.util.Vector;

public final class km {
   private static int fd_6_1472;
   private static final long a = aq.a(8769893588291607648L, -5770691967668694990L, MethodHandles.lookup().lookupClass()).a(62960645756751L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public static final String h(@NotNull Vector var0) {
      return m_6_3005(new Object[]{h(var0.getX()), h(var0.getY()), h(var0.getZ())});
   }

   @NotNull
   public static final String z(@NotNull Iterable var0) {
      long var1 = a ^ 65758528678423L;
      return CollectionsKt.joinToString$default(var0, ",", null, null, 0, null, var0x -> var0x.name(), b(4420, 467601952385293513L ^ var1), null);
   }

   @NotNull
   public static final String m_6_3004(@NotNull Location var0, long var1) {
      var1 = a ^ var1;

      try {
         if (hi.fd_6__1386) {
            return a(634, 3100316287582880812L ^ var1);
         }
      } catch (ls var3) {
         throw a(var3);
      }

      return m_6_3005(new Object[]{h(var0.getX()), h(var0.getY()), h(var0.getZ())});
   }

   @NotNull
   public static final String m_6_3007(long var0, @NotNull PlayerMoveEvent var2) {
      var0 = a ^ var0;

      String var10000;
      label29: {
         try {
            if (ta.z(var2.getFrom())) {
               var10000 = "+";
               break label29;
            }
         } catch (ls var4) {
            throw a(var4);
         }

         var10000 = "-";
      }

      try {
         Location var10001 = var2.getTo();
         Intrinsics.checkNotNull(var10001);
         if (ta.z(var10001)) {
            return m_0_3013(new Object[]{var10000, "+"});
         }
      } catch (ls var3) {
         throw a(var3);
      }

      return m_0_3013(new Object[]{var10000, "-"});
   }

   @NotNull
   public static final String m_6_3008(@NotNull Block var0, long var1, byte var3) {
      long var4 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long var6 = var4 ^ 57184773005608L;
      return m_4_3012(new Object[]{var0.getType().name(), m_6_3004(var0.getLocation(), var6)});
   }

   @NotNull
   public static final String m_6_3009(@NotNull Boolean[] var0, long var1) {
      var1 = a ^ var1;
      return ArraysKt.joinToString$default(var0, ",", null, null, 0, null, var0x -> h(var0x), b(14415, 6586156870737331687L ^ var1), null);
   }

   @NotNull
   public static final String h(boolean var0) {
      long var1 = a ^ 68610141696490L;

      try {
         if (var0) {
            return "+";
         }
      } catch (ls var3) {
         throw a(var3);
      }

      return "-";
   }

   @NotNull
   public static final String m_2_3014(Object[] var0) {
      float var3 = (Float)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      String var4 = a(28900, 84521649745475773L ^ var1);
      Object[] var5 = new Object[]{var3};
      var5 = var5;
      String var10000 = String.format(var4, Arrays.copyOf(var5, var5.length));
      Intrinsics.checkNotNullExpressionValue(var10000, a(25669, 2272073609048665119L ^ var1));
      return var10000;
   }

   @NotNull
   public static final String h(double var0) {
      long var2 = a ^ 43641816405151L;
      String var4 = a(20433, 2369427178036770515L ^ var2);
      Object[] var5 = new Object[]{var0};
      var5 = var5;
      String var10000 = String.format(var4, Arrays.copyOf(var5, var5.length));
      Intrinsics.checkNotNullExpressionValue(var10000, a(31212, 3161421111500275951L ^ var2));
      return var10000;
   }

   @NotNull
   public static final String x(@NotNull Iterable var0) {
      long var1 = a ^ 123684208613598L;
      return CollectionsKt.joinToString$default(var0, ",", null, null, 0, null, null, b(18412, 888843825051318441L ^ var1), null);
   }

   @NotNull
   public static final String h(@NotNull boolean... var0) {
      long var1 = a ^ 71106319709486L;
      long var3 = var1 ^ 114697615545201L;
      return m_6_3009(ArraysKt.toTypedArray(var0), var3);
   }

   @NotNull
   public static final String m_6_3017(@NotNull Iterable var0, long var1) {
      var1 = a ^ var1;
      return CollectionsKt.joinToString$default(var0, ",", null, null, 0, null, var0x -> h(var0x), b(4420, 467603701746634477L ^ var1), null);
   }

   @NotNull
   public static final String m_6_3018(@NotNull Map var0, long var1) {
      var1 = a ^ var1;
      return CollectionsKt.joinToString$default(var0.entrySet(), a(18180, 6887481349609585890L ^ var1), null, null, 0, null, var0x -> {
         long var1x = a ^ 100513719762650L;
         long var3x = var1x ^ 71510647696626L;
         return m_1_3015(new Object[]{var0x.getKey(), var3x, var0x.getValue()});
      }, b(4420, 467661919237464230L ^ var1), null);
   }

   public static void m_6_3019(int var0) {
      fd_6_1472 = var0;
   }

   public static int m_6_3020() {
      return fd_6_1472;
   }

   public static int m_2_3021() {
      int var0 = m_6_3020();

      try {
         return var0 == 0 ? 55 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_6_3019(99);
      long var11 = a ^ 132158446910240L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[7];
      int var18 = 0;
      String var17 = "\u009cä#ÓÚ(^L¿P\u0089\u009b\u008a\u0095\u0097Ê\u0010\u008c·m¿\u0007\u0098Øò3Q³ÜÉª = \u008d1\u0098qh\u009d}\u001c\f]Íc\u0004\u0014<OºÃ´z\nÊÅ\u0085_jOG\t\u001d\u001cJ\u0010\u0012]ø\u0081mý\u001c(±aÀ\u0090Ë\u0085[L ¾w¨\u0006\u00adùî\b\u0014\u0089ô\u0085\u0005^ÄúÞ5Ç\u0096\f@£\u009eáì8\u008f#æM\u001b";
      int var19 = "\u009cä#ÓÚ(^L¿P\u0089\u009b\u008a\u0095\u0097Ê\u0010\u008c·m¿\u0007\u0098Øò3Q³ÜÉª = \u008d1\u0098qh\u009d}\u001c\f]Íc\u0004\u0014<OºÃ´z\nÊÅ\u0085_jOG\t\u001d\u001cJ\u0010\u0012]ø\u0081mý\u001c(±aÀ\u0090Ë\u0085[L ¾w¨\u0006\u00adùî\b\u0014\u0089ô\u0085\u0005^ÄúÞ5Ç\u0096\f@£\u009eáì8\u008f#æM\u001b"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[7];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "ÙgÂôv\u0093\u0013\u0087SöÁ'äÆZUdíy\\æ\u0098~è";
                     int var5 = "ÙgÂôv\u0093\u0013\u0087SöÁ'äÆZUdíy\\æ\u0098~è".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)(var8 >>> 56),
                              (byte)(var8 >>> 48),
                              (byte)(var8 >>> 40),
                              (byte)(var8 >>> 32),
                              (byte)(var8 >>> 24),
                              (byte)(var8 >>> 16),
                              (byte)(var8 >>> 8),
                              (byte)var8
                           }
                        );
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "\u0086\u0019&£¦\tÖ\u0082÷Êø²\u0017\u007fC4\u0010\u009fM\u000f$þÍ?GO\u0017\u0002JUbOß";
                  var19 = "\u0086\u0019&£¦\tÖ\u0082÷Êø²\u0017\u007fC4\u0010\u009fM\u000f$þÍ?GO\u0017\u0002JUbOß".length();
                  var16 = 16;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4598;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/km", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/km" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23541;
      if (f[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = e[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/km", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/km" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
