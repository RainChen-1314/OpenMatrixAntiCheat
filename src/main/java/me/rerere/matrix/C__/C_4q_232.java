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
import me.rerere.matrix._.e;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.km;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.qb;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.ta;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.util.Vector;

public class C_4q_232 extends kf {
   private static boolean fd_6y_907;
   private int fd_6g_908;
   private static int fd_8_909;
   private static boolean fd_3_910;
   private int fd_7_911;
   @Nullable
   private Vector fd_9_912;
   private static int fd_6C_913;
   private static final long a = aq.a(-1656239946002776142L, -7794083271575042330L, MethodHandles.lookup().lookupClass()).a(276209460565936L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 112987878314406L;
      long var6 = (var4 ^ 51011813931766L) >>> 8;
      int var8 = (int)((var4 ^ 51011813931766L) << 56 >>> 56);
      long var9 = var4 ^ 18391743072473L;
      if (this.fd_6g_908 > 0) {
         Player var11 = var1.getPlayer();
         if (!var11.isFlying()) {
            if (!w.t(w.token) || !var11.isGliding()) {
               World var12 = var2.getWorld();
               e var13 = Matrix.m_x_R0().m_h_R13().h();
               Block var14 = var12.getBlockAt(qb.h(var2.getX()), qb.h(var2.getY()) - 1, qb.h(var2.getZ()));
               float var15 = var13.h(var14);
               float var16 = var3.getYaw();
               float var17 = 0.91F;
               if (oa.x(var11)) {
                  var17 = var15 * 0.91F;
               }

               double var18 = var3.getX() - var2.getX();
               double var20 = var3.getZ() - var2.getZ();
               if (this.fd_9_912 == null) {
                  this.fd_9_912 = new Vector(var18 * var17, 0.0, var20 * var17);
               } else {
                  double var22 = var18 - this.fd_9_912.getX();
                  double var24 = var20 - this.fd_9_912.getZ();
                  Vector var26 = new Vector(var22, 0.0, var24);
                  if (oa.x(var11) && var3.getY() == var2.getY() && var26.length() >= 0.1 && var26.dot(this.fd_9_912) > 0.0 && var3.getY() % 1.0 == 0.0) {
                     double var27 = Math.toDegrees(var26.angle(var3.getDirection().setY(0))) % 45.0;
                     if (!(var27 > 5.0)
                        || !(Math.abs(var27 - 45.0) > 5.0)
                        || !rb.r(var2)
                        || this.m_6_1940(var11, var2)
                        || !this.m_6_1939(var2, 0.1, var6, (byte)var8)) {
                        this.fd_7_911 = Math.max(0, this.fd_7_911 - 2);
                     } else if (++this.fd_7_911 >= d(26394, 905625446778201427L ^ var4)) {
                        this.h(b(9956, 3282900784136834891L ^ var4), m_0_1942(new Object[]{var9, km.h(var26.length())}), fd_8_909);
                        this.fd_7_911 = d(10230, 4884035214421403070L ^ var4);
                        if (fd_3_910 && ta.z(var2)) {
                           var1.setTo(var2);
                        }
                     }
                  }

                  this.fd_9_912 = new Vector(var18 * var17, 0.0, var20 * var17);
               }
            }
         }
      }
   }

   public C_4q_232(mk var1) {
      long var2 = a ^ 96877098579416L;
      super(var1);
      this.fd_6g_908 = d(20837, 2658935539000063825L ^ var2);
      this.fd_7_911 = d(3358, 2401397688781138731L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.angle});
   }

   @Override
   public void z() {
      long var1 = a ^ 93365075577106L;
      fd_6y_907 = this.h().getBoolean(b(4774, 9188237169026048956L ^ var1), true);
      fd_8_909 = this.h().getInt(b(15114, 2989833701135288851L ^ var1), 3);
      fd_3_910 = this.h().getBoolean(b(8676, 3859757704391921916L ^ var1), true);
   }

   public void m_2_1941(long var1, @NotNull EntityDamageByEntityEvent var3) {
      if (fd_6y_907) {
         if (this.fd_6g_908 == 0) {
            this.fd_9_912 = null;
         }

         this.fd_6g_908 = d(6968, 275160843984770298L ^ var1);
      }
   }

   @Override
   public void x() {
      if (this.fd_6g_908 > 0) {
         this.fd_6g_908--;
         if (this.fd_6g_908 == 0) {
            this.fd_9_912 = null;
         }
      }
   }

   public static void m_6_1943(int var0) {
      fd_6C_913 = var0;
   }

   public static int m_2_1944() {
      return fd_6C_913;
   }

   public static int m_6_1945() {
      int var0 = m_2_1944();

      try {
         return var0 == 0 ? 36 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_6_1943(0);
      long var11 = a ^ 38245942941143L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "è1ÕÅ\u0017\u001e\u0004\u001bÄVü\u001f\u0015¦\u0000çe\u0005¦ÓLÂ\u0002\n\u001cÅ\u0090&V/ì\u009e0ClÓxêx\u0099M~×Ïÿ±£ þ?jÆkA\u008aÓ»%_Ú©ñK\u0088`e\u0003\u000bÆÙ³ý\u001fe÷i2A£ÝÑ82\u0092\fåMñÿðú¨\u0016Üé½ÕgÏ¶òº,x\u008apÊ0õaEÐVKRÖðB¬g´.*¦ÿtVökø½É\u0086>,7\u00926";
      int var19 = "è1ÕÅ\u0017\u001e\u0004\u001bÄVü\u001f\u0015¦\u0000çe\u0005¦ÓLÂ\u0002\n\u001cÅ\u0090&V/ì\u009e0ClÓxêx\u0099M~×Ïÿ±£ þ?jÆkA\u008aÓ»%_Ú©ñK\u0088`e\u0003\u000bÆÙ³ý\u001fe÷i2A£ÝÑ82\u0092\fåMñÿðú¨\u0016Üé½ÕgÏ¶òº,x\u008apÊ0õaEÐVKRÖðB¬g´.*¦ÿtVökø½É\u0086>,7\u00926"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     f = var20;
                     g = new String[5];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "/^e;Øö\u0082ÛpL\\*B£¦=óÀæ4X\u0006T¶";
                     int var5 = "/^e;Øö\u0082ÛpL\\*B£¦=óÀæ4X\u0006T¶".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    l = var6;
                                    m = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u001d6ýwÇ ïV \u0087-\u0088zµ1é";
                                 var5 = "\u001d6ýwÇ ïV \u0087-\u0088zµ1é".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u0098\u0004\u0002xjy§\u0002ü-÷ë\u00ad¸Á»-MÛ\u009dã\u0093«ßÔÜ\u0087t\u008d¾\u0017LµÝ\u0018ÞÝ\u0015aOñ\u009fYAuV¨\u0085ë\u0083\u009cÀ.ªèoHOñ¨Þ{¾\u009f£LïÇ\u0004\u000e\u001aóô¤É©gÕye\u0085»CÍ\u0088\u0099\u0086#\u0089TÌò\u0011ÑªMð,Å\u0094\u000fó\u0097Þ8Fõ\u0002øst\u000fn5 \u001a)\u0019ÌðR\u001e+§\u0003\rQ6õ";
                  var19 = "\u0098\u0004\u0002xjy§\u0002ü-÷ë\u00ad¸Á»-MÛ\u009dã\u0093«ßÔÜ\u0087t\u008d¾\u0017LµÝ\u0018ÞÝ\u0015aOñ\u009fYAuV¨\u0085ë\u0083\u009cÀ.ªèoHOñ¨Þ{¾\u009f£LïÇ\u0004\u000e\u001aóô¤É©gÕye\u0085»CÍ\u0088\u0099\u0086#\u0089TÌò\u0011ÑªMð,Å\u0094\u000fó\u0097Þ8Fõ\u0002øst\u000fn5 \u001a)\u0019ÌðR\u001e+§\u0003\rQ6õ"
                     .length();
                  var16 = '8';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15189;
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
            throw new RuntimeException("me/rerere/matrix/_/4q", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20657;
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
            throw new RuntimeException("me/rerere/matrix/_/4q", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
