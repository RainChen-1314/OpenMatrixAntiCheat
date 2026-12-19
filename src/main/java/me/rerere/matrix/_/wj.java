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
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Pose;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class wj extends kf {
   public static boolean offset;
   private long fd_3_1750;
   private float fd_8_1751;
   private float fd_6g_1752;
   private long fd_7_1753;
   private long fd_9_1754;
   private int fd_6y_1755;
   private static final Material fd_6C_1756;
   private static String[] fd_6x_1757;
   private static final long a = aq.a(-1564188913988966035L, -3674488535527136683L, MethodHandles.lookup().lookupClass()).a(118912566000447L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   public void m_6_3714(long var1, @NotNull BlockBreakEvent var3) {
      if (System.currentTimeMillis() - this.fd_9_1754 < e(27703, 9167540804177255094L ^ var1)
         && nb.x() - this.fd_7_1753 > e(27703, 9167540804177255094L ^ var1)) {
         boolean var4 = false;
         if (w.x(w.salt) && var3.getPlayer().getPose() != Pose.STANDING) {
            var4 = true;
         }

         if (!var4 && offset) {
            this.h(b(2399, 4682288499906600725L ^ var1), b(31447, 1022737400662568091L ^ var1), 4);
            this.fd_7_1753 = nb.x();
         }
      }
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 35716122543299L;
      if (var3.getPitch() != var2.getPitch()) {
         float var6 = Math.abs(var3.getPitch() - var2.getPitch());
         if (var6 > 0.0F && var6 < 0.001) {
            double var7 = qb.m_6_3308(var2, var3);
            if (var7 > 0.0 && var7 < 0.1 && nb.x() - this.fd_3_1750 > e(24334, 1398377236969615831L ^ var4)) {
               float var9 = Math.abs(var3.getYaw() - var2.getYaw());
               if (var9 <= 0.01) {
                  this.fd_9_1754 = nb.x();
               }
            }
         }
      }

      if (var3.getYaw() != var2.getYaw() && ub.h(var2.getYaw(), var3.getYaw()) > 0.01) {
         this.fd_6y_1755++;
         if (this.fd_6y_1755 > d(13902, 3052681015228305486L ^ var4)) {
            this.fd_6y_1755 = d(2482, 3087930513661341617L ^ var4);
         }
      }
   }

   public void m_6_3715(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 134937187075739L;
      if (var3.getBlockAgainst().getType() == fd_6C_1756 && var3.getBlockPlaced().getY() == var3.getBlockAgainst().getY() + 1) {
         if (this.fd_6y_1755 <= 2 && !var3.getPlayer().isInsideVehicle()) {
            float var9 = ub.h(this.fd_6g_1752, var3.getPlayer().getLocation().getYaw());
            float var10 = Math.abs(this.fd_8_1751 - var3.getPlayer().getLocation().getPitch());
            if (var9 > 30.0F || var10 > 30.0F) {
               String var10001 = b(9436, 1319082581748633918L ^ var5);
               Object[] var10006 = new Object[]{null, null, var10};
               var10006[1] = var9;
               var10006[0] = var7;
               this.h(var10001, m_0_3713(var10006), 4);
            }
         }

         this.fd_6y_1755 = d(32580, 4607757905790263984L ^ var5);
         this.fd_6g_1752 = var3.getPlayer().getLocation().getYaw();
         this.fd_8_1751 = var3.getPlayer().getLocation().getPitch();
      }
   }

   public wj(mk var1) {
      long var2 = a ^ 122105784723706L;
      super(var1);
      this.fd_6y_1755 = d(12607, 6326225805821344516L ^ var2);
      this.fd_6g_1752 = 0.0F;
      this.fd_8_1751 = 0.0F;
      this._/* $VF was: 0 */(new Object[]{jv.h(b(17863, 4266000756932077551L ^ var2))});
   }

   static {
      long var31 = a ^ 846815007921L;
      String[] var10000 = new String[4];
      m_6_3716(var10000);
      Cipher var22;
      Cipher var36 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var36.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[8];
      int var27 = 0;
      String var26 = "I7È¹\u0013¶7ÈRBâ\u001b\u0082(ÑaÉsa\u0002&%¦9\u0018\t$¾\u0013Vò\u0011\u0003'á-ôïïh\u0013\u0013@~WhËiå8\u001a¥+j\u008am¢\bø\u0006¯#8×Ã\u008aUGêà^3É\u0014®rn¢ß\u001f\u001cÊØ\u001b_\rµùðÚ6r>ç\f[\u0082\u009d\u0094@\u0087\u0092\u007f\u0097Î=\u0010ô¶z\u0014©qN368\u0081\u0094Z±Û¸ ý\u0090\u008a2ú!áø¿\u0005\u008d\u0098½\u009e}A¹\u0081\u001d¼\u0001ì\u0090j\u0092¢\u001d¾ø1:\u00970\u000b`¨i3\u0087\u009b|Uô?b\u009eôÁà\u0095á\u0089\u001c\u0016Ü\u009b\"\u0085\u001d©lIðbÚ]¯voW&!ª\u0086þ\u009f\u008e]IÀ\u0014";
      int var28 = "I7È¹\u0013¶7ÈRBâ\u001b\u0082(ÑaÉsa\u0002&%¦9\u0018\t$¾\u0013Vò\u0011\u0003'á-ôïïh\u0013\u0013@~WhËiå8\u001a¥+j\u008am¢\bø\u0006¯#8×Ã\u008aUGêà^3É\u0014®rn¢ß\u001f\u001cÊØ\u001b_\rµùðÚ6r>ç\f[\u0082\u009d\u0094@\u0087\u0092\u007f\u0097Î=\u0010ô¶z\u0014©qN368\u0081\u0094Z±Û¸ ý\u0090\u008a2ú!áø¿\u0005\u008d\u0098½\u009e}A¹\u0081\u001d¼\u0001ì\u0090j\u0092¢\u001d¾ø1:\u00970\u000b`¨i3\u0087\u009b|Uô?b\u009eôÁà\u0095á\u0089\u001c\u0016Ü\u009b\"\u0085\u001d©lIðbÚ]¯voW&!ª\u0086þ\u009f\u008e]IÀ\u0014"
         .length();
      char var25 = 24;
      int var35 = -1;

      label72:
      while (true) {
         String var37 = var26.substring(++var35, var35 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var37.getBytes("ISO-8859-1"));
            String var51 = b(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var51;
                  if ((var35 += var25) >= var28) {
                     f = var29;
                     g = new String[8];
                     n = new HashMap(13);
                     Cipher var11;
                     Cipher var39 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var39.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[4];
                     int var14 = 0;
                     String var15 = "ÅùM\u0000\u0004\u001f\u000b|«î'Ä[ZaÉ";
                     int var16 = "ÅùM\u0000\u0004\u001f\u000b|«î'Ä[ZaÉ".length();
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
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var41.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "\u0092\u0090Ãç«¤ÒÙp\u00856#·í\u0007\u000b";
                                    int var5 = "\u0092\u0090Ãç«¤ÒÙp\u00856#·í\u0007\u000b".length();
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
                                    fd_6C_1756 = ja.m_6_R0(
                                       new Object[]{b(13986, 3971664770577918148L ^ var31), b(29171, 2561991539369586583L ^ var31)}
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var40[var10001] = var63;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "8v¾ÕT\u0004qi~Þ?\u0019\u0090¿Yò";
                                 var16 = "8v¾ÕT\u0004qi~Þ?\u0019\u0090¿Yò".length();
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

                  var25 = var26.charAt(var35);
                  break;
               default:
                  var29[var27++] = var51;
                  if ((var35 += var25) < var28) {
                     var25 = var26.charAt(var35);
                     continue label72;
                  }

                  var26 = "\\\u0010ÚÂ¬]ulrQ²?gX+®\u0010Ä\u0081Ø\u0001Æ\u001eÍ%\u0005®W\u001d¥(+,";
                  var28 = "\\\u0010ÚÂ¬]ulrQ²?gX+®\u0010Ä\u0081Ø\u0001Æ\u001eÍ%\u0005®W\u001d¥(+,".length();
                  var25 = 16;
                  var35 = -1;
            }

            var37 = var26.substring(++var35, var35 + var25);
            var10001 = 0;
         }
      }
   }

   @Override
   public void h(@NotNull PlayerTeleportEvent var1) {
      this.fd_3_1750 = System.currentTimeMillis();
   }

   public static void m_6_3716(String[] var0) {
      fd_6x_1757 = var0;
   }

   public static String[] m_6_3717() {
      return fd_6x_1757;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7405;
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
            throw new RuntimeException("me/rerere/matrix/_/wj", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/wj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29946;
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
            throw new RuntimeException("me/rerere/matrix/_/wj", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/wj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31778;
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
            throw new RuntimeException("me/rerere/matrix/_/wj", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/wj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
