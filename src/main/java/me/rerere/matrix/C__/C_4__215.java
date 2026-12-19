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
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.qb;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.util.Vector;

public class C_4__215 extends kf {
   private static boolean fd_6y_808;
   private int fd_6g_809;
   @Nullable
   private Vector fd_8_810;
   private static int fd_3_811;
   private long fd_7_812;
   private int fd_9_813;
   private static String fd_6C_814;
   private static final long a = aq.a(4493944924212012093L, 3460213544026570446L, MethodHandles.lookup().lookupClass()).a(148613890716361L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long p;

   @Override
   public void z() {
      long var1 = a ^ 139970577536943L;
      fd_6y_808 = this.h().getBoolean(b(8789, 1546500916473944368L ^ var1), true);
      fd_3_811 = this.h().getInt(b(23837, 2231745021116687993L ^ var1), 5);
   }

   public C_4__215(mk var1) {
      long var2 = a ^ 64282383770472L;
      super(var1);
      this.fd_9_813 = d(7793, 3640394131595418801L ^ var2);
      this.fd_6g_809 = d(27596, 1772739035939645710L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.scale});
   }

   @Override
   public void x() {
      if (this.fd_9_813 > 0) {
         this.fd_9_813--;
         if (this.fd_9_813 == 0) {
            this.fd_8_810 = null;
         }
      }
   }

   public void m_6_1850(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      if (fd_6y_808) {
         if (this.fd_9_813 == 0) {
            this.fd_8_810 = null;
         }

         this.fd_9_813 = d(27248, 1737398342981566257L ^ var5);
         Block var7 = var3.getBlockPlaced();
         Block var8 = var3.getBlockAgainst();
         if (var7.getY() == var8.getY()
            && var3.getPlayer().getLocation().getY() >= var7.getY() + 1
            && var7.getRelative(BlockFace.DOWN).getType() == Material.AIR
            && !oa.u(var3.getPlayer())
            && nb.x() - this.fd_7_812 <= p) {
            this.h(b(21466, 6028990119222955005L ^ var5), b(13761, 7016751484593253863L ^ var5), fd_3_811 / 2);
            var3.setCancelled(true);
         }
      }
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 85092881813275L;
      if (this.fd_9_813 > 0) {
         Player var6 = var1.getPlayer();
         if (!var6.isFlying()) {
            if (!w.t(w.token) || !var6.isGliding()) {
               World var7 = var2.getWorld();
               e var8 = Matrix.m_x_R0().m_h_R13().h();
               Block var9 = var7.getBlockAt(qb.h(var2.getX()), qb.h(var2.getY()) - 1, qb.h(var2.getZ()));
               float var10 = var8.h(var9);
               float var11 = 0.91F;
               if (oa.x(var6)) {
                  var11 = var10 * 0.91F;
               }

               double var12 = var3.getX() - var2.getX();
               double var14 = var3.getZ() - var2.getZ();
               if (this.fd_8_810 == null) {
                  this.fd_8_810 = new Vector(var12 * var11, 0.0, var14 * var11);
               } else {
                  double var16 = var12 - this.fd_8_810.getX();
                  double var18 = var14 - this.fd_8_810.getZ();
                  Vector var20 = new Vector(var16, 0.0, var18);
                  if (oa.x(var6) && var3.getY() == var2.getY() && var20.length() > 0.08 && var20.dot(this.fd_8_810) > 0.0 && var3.getY() % 1.0 == 0.0) {
                     double var21 = Math.toDegrees(var20.angle(var3.getDirection().setY(0))) % 45.0;
                     if (!(var21 > 5.0) || !(Math.abs(var21 - 45.0) > 5.0) || !rb.r(var2)) {
                        this.fd_6g_809 = Math.max(0, this.fd_6g_809 - 2);
                     } else if (++this.fd_6g_809 >= d(13387, 8562565434805771003L ^ var4)) {
                        this.fd_7_812 = nb.x();
                        this.fd_6g_809 = d(16425, 2719415208740204187L ^ var4);
                     }
                  }

                  this.fd_8_810 = new Vector(var12 * var11, 0.0, var14 * var11);
               }
            }
         }
      }
   }

   public static void m_6_1851(String var0) {
      fd_6C_814 = var0;
   }

   public static String m_6_1852() {
      return fd_6C_814;
   }

   static {
      m_6_1851("czXlj");
      long var16 = a ^ 9361304192391L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[4];
      int var23 = 0;
      String var22 = "5\u0089\u0017©v\u001fÍP«\u0097Å\\Õ +ÌÁÇ\u0096«\u0085Ù¡f\u0019 miì)CE]\"÷>lL¨u(Õ\u0003\u0098' ã\u000bºa|\u0097\u0003pÍÓ\u0012V\u0088K\u0005(\u0080þT\\\u008f*<g\u0084\u0099Cf¤©z\u009e#]\u0093";
      int var24 = "5\u0089\u0017©v\u001fÍP«\u0097Å\\Õ +ÌÁÇ\u0096«\u0085Ù¡f\u0019 miì)CE]\"÷>lL¨u(Õ\u0003\u0098' ã\u000bºa|\u0097\u0003pÍÓ\u0012V\u0088K\u0005(\u0080þT\\\u008f*<g\u0084\u0099Cf¤©z\u009e#]\u0093"
         .length();
      char var21 = '(';
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = b(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     f = var25;
                     g = new String[4];
                     n = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[5];
                     int var8 = 0;
                     String var9 = ":È\u0003\u0001¹ÎkF¤\u0006ÞôG\u008b\b¹¢\u0018â\"\\µÀJ";
                     int var10 = ":È\u0003\u0001¹ÎkF¤\u0006ÞôG\u008b\b¹¢\u0018â\"\\µÀJ".length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)(var13 >>> 56),
                                 (byte)(var13 >>> 48),
                                 (byte)(var13 >>> 40),
                                 (byte)(var13 >>> 32),
                                 (byte)(var13 >>> 24),
                                 (byte)(var13 >>> 16),
                                 (byte)(var13 >>> 8),
                                 (byte)var13
                              }
                           );
                           long var55 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    l = var11;
                                    m = new Integer[5];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = 7536640399765250454L;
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
                                    long var50 = (var4[0] & 255L) << 56
                                       | (var4[1] & 255L) << 48
                                       | (var4[2] & 255L) << 40
                                       | (var4[3] & 255L) << 32
                                       | (var4[4] & 255L) << 24
                                       | (var4[5] & 255L) << 16
                                       | (var4[6] & 255L) << 8
                                       | var4[7] & 255L;
                                    byte var41 = -1;
                                    p = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "\"\u008e\\L¡f\u0018\u0001'Û\u008eèF£\u008bÌ";
                                 var10 = "\"\u008e\\L¡f\u0018\u0001'Û\u008eèF£\u008bÌ".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = (var12[0] & 255L) << 56
                              | (var12[1] & 255L) << 48
                              | (var12[2] & 255L) << 40
                              | (var12[3] & 255L) << 32
                              | (var12[4] & 255L) << 24
                              | (var12[5] & 255L) << 16
                              | (var12[6] & 255L) << 8
                              | var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "\u0090Ú¨âátÏãÙÓñ\u000f?\r»ü`\u008f,`h.\n¹*\u0000Ïà¡ù_\u008f@¤÷co:Ä\u00848\u0095Fß:®ùQµÌ.\u001a.P{q\u001fÓ/Ï\u001dFïí\u0095Yï\u00ad¸¶AçL¹\u0004%û_wo\u009dÞ7\u009bT\u009aåÂ3\u0003| &ò\u009fZ\"";
                  var24 = "\u0090Ú¨âátÏãÙÓñ\u000f?\r»ü`\u008f,`h.\n¹*\u0000Ïà¡ù_\u008f@¤÷co:Ä\u00848\u0095Fß:®ùQµÌ.\u001a.P{q\u001fÓ/Ï\u001dFïí\u0095Yï\u00ad¸¶AçL¹\u0004%û_wo\u009dÞ7\u009bT\u009aåÂ3\u0003| &ò\u009fZ\""
                     .length();
                  var21 = ' ';
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28970;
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
            throw new RuntimeException("me/rerere/matrix/_/4_", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15434;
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
            throw new RuntimeException("me/rerere/matrix/_/4_", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
