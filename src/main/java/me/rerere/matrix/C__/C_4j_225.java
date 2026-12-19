package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.potion.PotionEffectType;

public class C_4j_225 extends kf {
   private int fd_6x_851;
   private static int fd_6C_852;
   private static boolean fd_6J_853;
   private int fd_6i_854;
   private double fd_7_855;
   private static int fd_6A_856;
   private final Queue fd_9_857;
   private static final int fd_6g_858;
   private long fd_6n_859;
   private int fd_8_860;
   private long fd_3_861 = nb.x();
   private static boolean fd_6y_862;
   private static final long a = aq.a(-4404888059856298033L, 1889531395044176976L, MethodHandles.lookup().lookupClass()).a(270618659689845L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   public void m_6_1906(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 75745921805886L;
      long var9 = var5 ^ 140280218036317L;
      if (!var3.isCancelled() && fd_6J_853) {
         Block var11 = var3.getBlockPlaced();
         Player var12 = var3.getPlayer();
         if (!var12.isFlying()) {
            if (!w.x(w.pitch) || !var12.hasPotionEffect(PotionEffectType.LEVITATION)) {
               if (!rb.m_8_3407(var12.getLocation(), var7)) {
                  if (!var12.hasPotionEffect(C_0F_16.fd_6_61.m_4_219(new Object[0]))) {
                     Block var13 = var3.getBlockAgainst();
                     if (var11.getY() == this.fd_8_860 + 1
                        && var11.getX() == this.fd_6i_854
                        && var11.getZ() == this.fd_6x_851
                        && var13.getX() == var11.getX()
                        && var13.getZ() == var11.getZ()
                        && var13.getY() == var11.getY() - 1) {
                        Pair var14 = this.m_6_1907(var12, var11);
                        if ((Double)var14.getSecond() < 1.13 && (Double)var14.getFirst() < 1.36) {
                           Location var15 = var12.getLocation();
                           if (var15.getY() > var11.getY() && var15.getY() <= var11.getY() + 2 && var15.getY() != this.fd_7_855) {
                              this.m_6_1908(var3, var11, var9, var13, var14);
                           }
                        }
                     }

                     if (var11.getY() == var13.getY()) {
                        this.fd_6n_859 = nb.x();
                     }

                     this.fd_6i_854 = var11.getX();
                     this.fd_8_860 = var11.getY();
                     this.fd_6x_851 = var11.getZ();
                     this.fd_7_855 = var12.getLocation().getY();
                  }
               }
            }
         }
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 55822942871941L;
      fd_6C_852 = this.h().getInt(b(25222, 7727351973307085748L ^ var1), d(15054, 50713388539749389L ^ var1));
      fd_6J_853 = this.h().getBoolean(b(19434, 7578541854247312089L ^ var1), true);
      fd_6A_856 = this.h().getInt(b(31956, 7615007542940298724L ^ var1));
   }

   public C_4j_225(mk var1) {
      super(var1);
      this.fd_9_857 = new ArrayDeque();
      this._/* $VF was: 0 */(new Object[]{jv.scale});
   }

   public static void m_6_1909(boolean var0) {
      fd_6y_862 = var0;
   }

   public static boolean m_2_1910() {
      return fd_6y_862;
   }

   public static boolean m_6_1911() {
      boolean var0 = m_2_1910();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var22 = a ^ 112637188506887L;
      m_6_1909(false);
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[9];
      int var29 = 0;
      String var28 = "sú[91\u00016\u001cuÆÐ@ñyÊî\u0010\t5\u0086R¶ÈÚ\u009eÊÈf\u008e \u0017ºô\u0010Î'3Ë/öÔÀ\u0004¨\u008dî\u008f© Ã\u0018\u0015%åe\u0005R\u0019O§[ë99\u0091\u0091B\u009cª\u0017uðr¶g\u0010¹\u0097DPVåhüîÍX\r4ú\u008fÉ(!\n@\f\u008aÊ'\têÒÀ¯\u0003\u0018«Ø#\u0017ÖgÂ(Kbý\u0000y^]O\u0018þZÍE<\tdÍO0Á¸7\t¹¢\u0094q\u001bëB\u00952òß\u008c\u0016%Î\u0096çágK¥Äß\ni¨\u0016hËÙV\u0090\t\u0089Ku\u0014H_êÝå=ç";
      int var30 = "sú[91\u00016\u001cuÆÐ@ñyÊî\u0010\t5\u0086R¶ÈÚ\u009eÊÈf\u008e \u0017ºô\u0010Î'3Ë/öÔÀ\u0004¨\u008dî\u008f© Ã\u0018\u0015%åe\u0005R\u0019O§[ë99\u0091\u0091B\u009cª\u0017uðr¶g\u0010¹\u0097DPVåhüîÍX\r4ú\u008fÉ(!\n@\f\u008aÊ'\têÒÀ¯\u0003\u0018«Ø#\u0017ÖgÂ(Kbý\u0000y^]O\u0018þZÍE<\tdÍO0Á¸7\t¹¢\u0094q\u001bëB\u00952òß\u008c\u0016%Î\u0096çágK¥Äß\ni¨\u0016hËÙV\u0090\t\u0089Ku\u0014H_êÝå=ç"
         .length();
      char var27 = 16;
      int var35 = -1;

      label73:
      while (true) {
         String var36 = var28.substring(++var35, var35 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var36.getBytes("ISO-8859-1"));
            String var50 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var50;
                  if ((var35 += var27) >= var30) {
                     f = var31;
                     g = new String[9];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[2];
                     int var14 = 0;
                     String var15 = "r\u000b9òSÍ\u0003êÓ¡ìì\n2d´";
                     int var16 = "r\u000b9òSÍ\u0003êÓ¡ìì\n2d´".length();
                     byte var13 = 0;

                     do {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        var10001 = var14++;
                        long var19 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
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
                        long var10004 = (var21[0] & 255L) << 56
                           | (var21[1] & 255L) << 48
                           | (var21[2] & 255L) << 40
                           | (var21[3] & 255L) << 32
                           | (var21[4] & 255L) << 24
                           | (var21[5] & 255L) << 16
                           | (var21[6] & 255L) << 8
                           | var21[7] & 255L;
                        byte var58 = -1;
                        var17[var10001] = var10004;
                     } while (var13 < var16);

                     l = var17;
                     m = new Integer[2];
                     fd_6g_858 = d(18209, var22 ^ 3099829239186423137L);
                     r = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "·GÝü\nÌvØÎÎ\u0013ß\u008f\u0091(é";
                     int var5 = "·GÝü\nÌvØÎÎ\u0013ß\u008f\u0091(é".length();
                     byte var2 = 0;

                     label44:
                     while (true) {
                        int var46 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var46, var2).getBytes("ISO-8859-1");
                        long[] var40 = var6;
                        var46 = var3++;
                        long var55 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var8 = var55;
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
                           long var63 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var60) {
                              case 0:
                                 var40[var46] = var63;
                                 if (var2 >= var5) {
                                    p = var6;
                                    q = new Long[4];
                                    return;
                                 }
                                 break;
                              default:
                                 var40[var46] = var63;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u00adã\u001d\u0014LJöm\u0018ÜCa\n\u0091Ñ\b";
                                 var5 = "\u00adã\u001d\u0014LJöm\u0018ÜCa\n\u0091Ñ\b".length();
                                 var2 = 0;
                           }

                           byte var48 = var2;
                           var2 += 8;
                           var7 = var4.substring(var48, var2).getBytes("ISO-8859-1");
                           var40 = var6;
                           var46 = var3++;
                           var55 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var60 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var50;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label73;
                  }

                  var28 = ":Í7(.\u0087\u000e\u0017Í8Ó\u0080\u0006Ø_ïâ\bÕÖuø]N\u0095@ ¸¤ë\u0006\fHDá\u0013ÿY!¸Ö:ý\u008a¥Y#\u0081sDQô,ñ\f¶°\u0018bp£ÐÑaí\u001bÊ ù\u009a`ÿ?¾\u0097Y\b\u0003®ÂýÆ\u0088\u0089)¸\u008e^¤âV\f\u0082\u008cnª\u0095\n\u00adæUèÊyu";
                  var30 = ":Í7(.\u0087\u000e\u0017Í8Ó\u0080\u0006Ø_ïâ\bÕÖuø]N\u0095@ ¸¤ë\u0006\fHDá\u0013ÿY!¸Ö:ý\u008a¥Y#\u0081sDQô,ñ\f¶°\u0018bp£ÐÑaí\u001bÊ ù\u009a`ÿ?¾\u0097Y\b\u0003®ÂýÆ\u0088\u0089)¸\u008e^¤âV\f\u0082\u008cnª\u0095\n\u00adæUèÊyu"
                     .length();
                  var27 = ' ';
                  var35 = -1;
            }

            var36 = var28.substring(++var35, var35 + var27);
            var10001 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7035;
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
            throw new RuntimeException("me/rerere/matrix/_/4j", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4j" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5260;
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
            throw new RuntimeException("me/rerere/matrix/_/4j", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4j" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13930;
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
            throw new RuntimeException("me/rerere/matrix/_/4j", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4j" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
