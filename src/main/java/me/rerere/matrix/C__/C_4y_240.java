package me.rerere.matrix.C__;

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
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.la;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.oa;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.time.Duration;
import me.rerere.matrix.thirdparty.kotlin.time.DurationKt;
import me.rerere.matrix.thirdparty.kotlin.time.DurationUnit;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.player.PlayerItemConsumeEvent;

public final class C_4y_240 extends kf {
   private static boolean fd_3_954;
   private static int fd_7_955;
   private long fd_6g_956;
   @NotNull
   public static final C_01_2 fd_6C_957;
   private int fd_9_958;
   private long fd_6x_959;
   private long fd_8_960;
   private static String[] fd_6y_961;
   private static final long a = aq.a(5962334284005294399L, 1920576606243917941L, MethodHandles.lookup().lookupClass()).a(167365153051938L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   @Override
   public void z() {
      long var1 = a ^ 116889165845533L;
      C_6m_293 var10000 = this.h().m_6_R2(new Object[0]);
      Intrinsics.checkNotNull(var10000);
      fd_3_954 = var10000.m_2_R0(new Object[0]).getBoolean(b(17917, 1455029185128745937L ^ var1), true);
      fd_7_955 = this.h().getInt(b(15926, 2484000598505795609L ^ var1), 1);
   }

   public C_4y_240(@Nullable mk var1) {
      super(var1, jv.margin);
   }

   public void m_6_1992(@NotNull PlayerItemConsumeEvent var1, long var2) {
      long var4 = var2 ^ 130219512782162L;
      long var6 = var2 ^ 29117763115561L;
      int var8 = Matrix.damage.h().m_h_R13().h().m_6_2626(var1.getItem(), (LivingEntity)var1.getPlayer(), var4);
      double var9 = (nb.x() - this.fd_6x_959) / (var8 * 50.0);
      int var11 = (int)((1 - var9) * d(23979, 8547035592844896083L ^ var2));
      if (fd_7_955 > 0
         && var9 <= 0.82
         && this.fd_9_958 >= d(8293, 3334979013201009310L ^ var2)
         && nb.x() - this.fd_8_960 <= e(2253, 4762570148880732529L ^ var2)
         && Duration.compareTo_LRDsOJo/* $VF was: compareTo-LRDsOJo */(
               this.h().m_5_R1(new Object[0]), DurationKt.toDuration(d(22385, 6669479885927509387L ^ var2), DurationUnit.MILLISECONDS)
            )
            < 0) {
         String var10001 = b(8827, 7757667162993710384L ^ var2);
         Object[] var10005 = new Object[]{null, var11};
         var10005[0] = var6;
         this.h(var10001, m_0_1991(var10005), fd_7_955);
         if (fd_3_954) {
            var1.setCancelled(true);
            oa.m_6_R2(var1.getPlayer());
         }
      }
   }

   static {
      String[] var10000 = new String[5];
      m_6_1993(var10000);
      long var22 = a ^ 62706267848706L;
      Cipher var24;
      Cipher var36 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var36.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[5];
      int var29 = 0;
      String var28 = "È¼åç\u008aÊn«³:t\u0019z¤×¹Ô\u007f¯\u0089ñ\u0017\u0099\u0010\u0081¾ìËã, Ñ%,ý\u000eüð÷c ¡> Á\u0011©{\u0001T)\u001e>_o·\u0010\u009f\tøHC\u0090)¤éýYpÌ\u0093øÅ(\u009a2\u0012\u008b<ð \u0004\u007fáÁ\u009a2ÊE_m\u008epK?ò\b\u0091ÑëqXeØ/Ó\u0080\u000b7ú\u0017àú\u0090";
      int var30 = "È¼åç\u008aÊn«³:t\u0019z¤×¹Ô\u007f¯\u0089ñ\u0017\u0099\u0010\u0081¾ìËã, Ñ%,ý\u000eüð÷c ¡> Á\u0011©{\u0001T)\u001e>_o·\u0010\u009f\tøHC\u0090)¤éýYpÌ\u0093øÅ(\u009a2\u0012\u008b<ð \u0004\u007fáÁ\u009a2ÊE_m\u008epK?ò\b\u0091ÑëqXeØ/Ó\u0080\u000b7ú\u0017àú\u0090"
         .length();
      char var27 = '(';
      int var35 = -1;

      label72:
      while (true) {
         String var37 = var28.substring(++var35, var35 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var37.getBytes("ISO-8859-1"));
            String var51 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var51;
                  if ((var35 += var27) >= var30) {
                     f = var31;
                     g = new String[5];
                     n = new HashMap(13);
                     Cipher var11;
                     Cipher var39 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var39.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[4];
                     int var14 = 0;
                     String var15 = "Ï\u008eëêgY½äPë+{$#®\u008f";
                     int var16 = "Ï\u008eëêgY½äPë+{$#®\u008f".length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var55 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var59 = -1;

                        while (true) {
                           long var19 = var55;
                           byte[] var21 = var11.doFinal(
                              new byte[]{
                                 (byte)(var19 >>> 56),
                                 (byte)(var19 >>> 48),
                                 (byte)(var19 >>> 40),
                                 (byte)(var19 >>> 32),
                                 (byte)(var19 >>> 24),
                                 (byte)(var19 >>> 16),
                                 (byte)(var19 >>> 8),
                                 (byte)var19
                              }
                           );
                           long var63 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var59) {
                              case 0:
                                 var40[var10001] = var63;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[4];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    Cipher var41 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var41.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "¨ª%%ý\u0092:s÷8³À\"\u008e×Ù";
                                    int var5 = "¨ª%%ý\u0092:s÷8³À\"\u008e×Ù".length();
                                    byte var2 = 0;

                                    do {
                                       int var48 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var48, var2).getBytes("ISO-8859-1");
                                       var48 = var3++;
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
                                       var63 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var62 = -1;
                                       var6[var48] = var63;
                                    } while (var2 < var5);

                                    p = var6;
                                    q = new Long[2];
                                    fd_6C_957 = new C_01_2(null);
                                    return;
                                 }
                                 break;
                              default:
                                 var40[var10001] = var63;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "\u0000å$Ï-RçWt`¯Dú;dÛ";
                                 var16 = "\u0000å$Ï-RçWt`¯Dú;dÛ".length();
                                 var13 = 0;
                           }

                           byte var47 = var13;
                           var13 += 8;
                           var18 = var15.substring(var47, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var55 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var59 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var51;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label72;
                  }

                  var28 = "MD¡a9dF¿qõ¹4T\u0016ñ\u0083³\u0000Ù¨\u0091,!*úzüúS\u0091s²XÅ\u0097\u0017«\u0086Ë+[¹\u0087ÛóO\u001dü\u008f¯ÿ\u0003FNç¦õ\u00122,\u0093Ëybº\\\u0014¶pÜ z\u009e\u008fVÖ°.\u001aÿ\u009c}z£r\f\u009c¤\rBCa\u0086©fð0il\u008edÝpê¼\u009bôG·Ý}\u0084×¥O',\u0002g({";
                  var30 = "MD¡a9dF¿qõ¹4T\u0016ñ\u0083³\u0000Ù¨\u0091,!*úzüúS\u0091s²XÅ\u0097\u0017«\u0086Ë+[¹\u0087ÛóO\u001dü\u008f¯ÿ\u0003FNç¦õ\u00122,\u0093Ëybº\\\u0014¶pÜ z\u009e\u008fVÖ°.\u001aÿ\u009c}z£r\f\u009c¤\rBCa\u0086©fð0il\u008edÝpê¼\u009bôG·Ý}\u0084×¥O',\u0002g({"
                     .length();
                  var27 = ' ';
                  var35 = -1;
            }

            var37 = var28.substring(++var35, var35 + var27);
            var10001 = 0;
         }
      }
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 22399021274306L;
      long var6 = (var4 ^ 93878691450759L) >>> 8;
      int var8 = (int)((var4 ^ 93878691450759L) << 56 >>> 56);
      if (la.t(var1)) {
         long var9 = nb.x();
         long var11 = var9 - this.fd_6g_956;
         this.fd_6g_956 = var9;
         if (var11 <= e(32466, 3070125199525535445L ^ var4)) {
            int var13 = this.fd_9_958++;
            this.fd_8_960 = var9;
         } else {
            this.fd_9_958 = d(11555, 1012332781734424160L ^ var4);
         }
      }

      if (la.m_6_3043(var6, var1, (byte)var8)) {
         this.fd_6x_959 = nb.x();
      }

      return false;
   }

   public static void m_6_1993(String[] var0) {
      fd_6y_961 = var0;
   }

   public static String[] m_6_1994() {
      return fd_6y_961;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1121;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/4y", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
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
         throw new RuntimeException("me/rerere/matrix/_/4y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18898;
      if (m[var3] == null) {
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
         long var5 = l[var3];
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
         Object[] var9 = (Object[])n.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/4y", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         m[var3] = var15;
      }

      return m[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/4y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10903;
      if (q[var3] == null) {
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
         long var5 = p[var3];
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
         Object[] var9 = (Object[])r.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/4y", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         q[var3] = var15;
      }

      return q[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/4y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
