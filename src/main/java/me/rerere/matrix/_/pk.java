package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.kotlin.TuplesKt;
import me.rerere.matrix.thirdparty.kotlin.collections.MapsKt;
import me.rerere.matrix.thirdparty.kotlin.ranges.RangesKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.util.Vector;

public final class pk extends kf {
   @NotNull
   public static final ch width;
   @NotNull
   private Vector fd_7_1604 = new Vector(0.0, 1.0, 0.0);
   private int fd_9_1605;
   private static boolean fd_8_1606;
   private static String fd_3_1607;
   private static final String[] a;
   private static final String[] f;
   private static final Map g;
   private static final long h;

   public void m_6_3285(long var1, @NotNull BlockBreakEvent var3) {
      Vector var4 = var3.getPlayer().getLocation().getDirection().normalize();
      Vector var5 = var3.getBlock().getLocation().clone().add(0.5, 0.5, 0.5).subtract(this.h().getEyeLocation()).toVector().normalize();
      double var6 = Math.toDegrees(var4.angle(var5));
      double var8 = Math.toDegrees(var4.angle(this.fd_7_1604));
      this.fd_9_1605 = RangesKt.coerceIn(var6 < 1.5 && var8 > 20.0 ? this.fd_9_1605 + 1 : this.fd_9_1605 - 2, 0, (int)h);
      if (this.fd_9_1605 >= 3 && fd_8_1606) {
         pk var11 = this;
         pk var12 = var11;
         boolean var13 = false;
         String var10001 = b(26129, 3313124405157404147L ^ var1);
         String var10002 = b(11145, 3835564983643754602L ^ var1);
         Pair[] var14 = new Pair[]{
            TuplesKt.to(b(1176, 2241726560084950905L ^ var1), km.h(var6)), TuplesKt.to(b(6412, 6915499148614427372L ^ var1), km.h(var8))
         };
         pk var10 = this.h(var10001, var10002, MapsKt.mapOf(var14), 4) ? var11 : null;
         if (var10 != null) {
            var13 = false;
            var3.setCancelled(true);
         }
      }

      this.fd_7_1604 = var4;
   }

   public pk(@Nullable mk var1) {
      super(var1, jv.length);
   }

   static {
      long var10000 = aq.a(-6558286712319870142L, -5297135171869424499L, MethodHandles.lookup().lookupClass()).a(90503850026285L);
      if (m_6_3288() == null) {
         m_6_3287("udgTy");
      }

      g = new HashMap(13);
      long var5 = var10000 ^ 98015720747453L;
      Cipher var7;
      Cipher var18 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var18.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "üÝM+oþºÊ3>\u009bû\u0001&£\u00008\\Ó\u0001x\u0010Zgµ'ù\u009d¥\u001fnVÂº®í¿è+÷p\u008c)sýwxÛÔ\u0006!\\éiêj\u009b¿\u0094Ñ×\u008aá+\u008fô²BÒÉï,\u009f";
      int var13 = "üÝM+oþºÊ3>\u009bû\u0001&£\u00008\\Ó\u0001x\u0010Zgµ'ù\u009d¥\u001fnVÂº®í¿è+÷p\u008c)sýwxÛÔ\u0006!\\éiêj\u009b¿\u0094Ñ×\u008aá+\u008fô²BÒÉï,\u009f"
         .length();
      char var10 = 16;
      int var17 = -1;

      label41:
      while (true) {
         String var19 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var19.getBytes("ISO-8859-1"));
            String var27 = b(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var27;
                  if ((var17 += var10) >= var13) {
                     a = var14;
                     f = new String[4];
                     Cipher var0;
                     Cipher var21 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var21.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -2724802499653754092L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var31 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     h = var31;
                     width = new ch(null);
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var27;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label41;
                  }

                  var11 = "Úô\u0004Àj\u000fvFóS²×mh\u001d3\u0010H\u0016)á\u0005P\u009f9\\&K?1Jg`";
                  var13 = "Úô\u0004Àj\u000fvFóS²×mh\u001d3\u0010H\u0016)á\u0005P\u009f9\\&K?1Jg`".length();
                  var10 = 16;
                  var17 = -1;
            }

            var19 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   public static void m_6_3287(String var0) {
      fd_3_1607 = var0;
   }

   public static String m_6_3288() {
      return fd_3_1607;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12609;
      if (f[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/pk", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = a[var5].getBytes("ISO-8859-1");
         f[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return f[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/pk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
