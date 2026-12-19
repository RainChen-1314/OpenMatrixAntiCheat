package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.cj;
import me.rerere.matrix._.ga;
import me.rerere.matrix._.ia;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.km;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.qb;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.ub;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.entity.Pose;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.util.Vector;

public class C_4u_236 extends kf {
   private long fd_6y_936;
   @Nullable
   private Vector fd_6g_937;
   private long fd_8_938;
   private boolean fd_3_939;
   private static int fd_7_940;
   private static long fd_9_941;
   @Nullable
   private Location fd_6C_942;
   private static final long a = aq.a(-7494421415997271868L, 4969059079559842166L, MethodHandles.lookup().lookupClass()).a(13391808448975L);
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
   public void h(@NotNull PlayerTeleportEvent var1) {
      if (var1.getTo() != null) {
         this.fd_6g_937 = var1.getTo().toVector();
         if (ub.h(var1.getFrom(), var1.getTo()) > 20.0) {
            this.fd_8_938 = System.currentTimeMillis();
         }
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 16306750359160L;
      fd_9_941 = this.h().getLong(b(9172, 1863402571992935012L ^ var1), e(3872, 982046029864844042L ^ var1));
      fd_7_940 = this.h().getInt(b(15157, 9193038259173667463L ^ var1), 5);
   }

   @Override
   public void h(@NotNull PlayerRespawnEvent var1) {
      this.fd_8_938 = System.currentTimeMillis();
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 67061558795980L;
      long var6 = var4 ^ 112764237789492L;
      long var8 = var4 ^ 86880436312634L;
      Player var10 = var1.getPlayer();
      World var11 = var1.getFrom().getWorld();
      if (!oa.m_t_R1(var10)) {
         if (!w.t(w.token) || !var10.isGliding()) {
            if (!w.x(w.weight) || !var10.isRiptiding() && !var10.isSwimming()) {
               if (!w.x(w.salt) || var10.getPose() == Pose.STANDING || var10.getPose() == Pose.SNEAKING) {
                  if (var10.getGameMode() != GameMode.SPECTATOR) {
                     if (System.currentTimeMillis() - this.fd_8_938 >= e(26492, 1033323671135849443L ^ var4)) {
                        if (!rb.m_h_R1(var2)) {
                           if (var2.getBlock().getType() != Material.LADDER && var3.getBlock().getType() != Material.LADDER) {
                              if (!(ub.h(var2, var3) > 16.0)) {
                                 if (System.currentTimeMillis() - this.fd_6y_936 < fd_9_941) {
                                    var1.setTo(var2);
                                 } else if (this.fd_6g_937 != null && this.fd_6g_937.equals(var1.getTo().toVector())) {
                                    this.fd_6g_937 = null;
                                 } else {
                                    boolean var12 = false;
                                    double var13 = qb.m_6_3308(var2, var3);
                                    if (!this.fd_3_939 && var13 > 0.4 && Matrix.m_x_R0().m_h_R13().h().h(var10) < 0.14 && var10.isSneaking()) {
                                       Vector var15 = var3.toVector().subtract(var2.toVector()).normalize().multiply(0.05);
                                       Location var16 = new Location(var2.getWorld(), var2.getX(), var2.getY(), var2.getZ()).add(var15);
                                       PlayerMoveEvent var17 = new PlayerMoveEvent(var10, var2, var16);
                                       this.fd_3_939 = (boolean)d(15738, 1037369385270731260L ^ var4);
                                       this.h(var17, var1.getFrom(), var16);
                                       this.fd_3_939 = (boolean)d(3175, 4101072192745066725L ^ var4);
                                       if (!var17.getTo().equals(var16)) {
                                          var1.setTo(var2);
                                          this.fd_6y_936 = System.currentTimeMillis();
                                          return;
                                       }
                                    }

                                    Vector var18 = var3.toVector().subtract(var2.toVector());
                                    ga var19 = ia.h(var10, var2.toVector(), var3.toVector(), var11, this.h());
                                    Optional var20 = var19.m_6_R0(new Object[0]);
                                    if (var19.m_6_R1(new Object[0])) {
                                       this.h().m_h_R8().length = (boolean)d(1038, 1261625270332086410L ^ var4);
                                    }

                                    if (var20.isPresent() && !this.m_6_1982(var10, var3)) {
                                       String var10001 = b(1241, 310838499560510937L ^ var4);
                                       String var10002 = ((Block)var20.get()).getType().name().toLowerCase();
                                       String var10003 = km.h(var18);
                                       String var10005 = km.m_6_3004(var3, var6);
                                       double var10006 = cj.h(var13);
                                       Object[] var10009 = new Object[]{null, null, null, null, null, this.fd_3_939};
                                       var10009[4] = var10006;
                                       var10009[3] = var10005;
                                       var10009[2] = var8;
                                       var10009[1] = var10003;
                                       var10009[0] = var10002;
                                       this.h(var10001, m_0_1981(var10009), var13 > 0.3 ? 4 : 2);
                                       if (var18.getY() >= 0.4
                                          || var18.getY() < -0.08
                                          || var13 > 0.4
                                          || var10.getFallDistance() > 4.0F
                                          || this.fd_3_939
                                          || this.h() > fd_7_940) {
                                          this.m_6_1980(var1, var10, this.fd_6C_942);
                                       }

                                       if (this.fd_3_939 && rb.z(var2)) {
                                          this.fd_6y_936 = System.currentTimeMillis();
                                       }

                                       if (this.h() > d(17108, 1383167004359859793L ^ var4)) {
                                          this.fd_6y_936 = System.currentTimeMillis();
                                       }

                                       var12 = true;
                                    }

                                    if (!var12) {
                                       this.fd_6C_942 = var3.clone();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void h(@NotNull PlayerChangedWorldEvent var1) {
      this.fd_6C_942 = null;
      this.fd_8_938 = System.currentTimeMillis();
   }

   public C_4u_236(mk var1) {
      long var2 = a ^ 132815377270695L;
      super(var1);
      this.fd_3_939 = (boolean)d(26495, 6068350431092171411L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.count});
      this.fd_8_938 = System.currentTimeMillis();
   }

   static {
      long var22 = a ^ 535756507480L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[8];
      int var29 = 0;
      String var28 = "]\u0085\u0085Ï\u00adéõïåç\u0012ðð\u0083V\u0002¶\u0089\u008cÆ<\u001fxñ}y+Æ»Ø\u0003O\u0018üèaæ\u001e\u0007®=H,\r\u0080êÀ%·Ìë,Å«ê\u007f½8ÆÃ\u0082\u009dNñe`Í\u001b\u0014uùf%ô\u001aå0+:\u0014;ÿÄü\u008aö\u009c\f\u009e\u008c\u0086ÛØ¸ë\u0004²\u008bwÆ\u0006e}ÊDþÍ=üò\u0097\u007f\u0095\u0002 ñ\bÒ¬\u0082T³Æs¢>´X\u0094ïù\u001fÍÐGÌi¶\u0090òÊV\u00175)\u0083\u0087 ð\u008fc,Ø\u0089T\u0087XÓ²\u00896àÜ#-î\u0017£\u0099\u009d\u0089\u0012ÛH$l\"ué)\u0018IN\u001b¬.¨ïº\u000e£Z\u0083°\u008c\u0013B\u0084U%aX\".Ì";
      int var30 = "]\u0085\u0085Ï\u00adéõïåç\u0012ðð\u0083V\u0002¶\u0089\u008cÆ<\u001fxñ}y+Æ»Ø\u0003O\u0018üèaæ\u001e\u0007®=H,\r\u0080êÀ%·Ìë,Å«ê\u007f½8ÆÃ\u0082\u009dNñe`Í\u001b\u0014uùf%ô\u001aå0+:\u0014;ÿÄü\u008aö\u009c\f\u009e\u008c\u0086ÛØ¸ë\u0004²\u008bwÆ\u0006e}ÊDþÍ=üò\u0097\u007f\u0095\u0002 ñ\bÒ¬\u0082T³Æs¢>´X\u0094ïù\u001fÍÐGÌi¶\u0090òÊV\u00175)\u0083\u0087 ð\u008fc,Ø\u0089T\u0087XÓ²\u00896àÜ#-î\u0017£\u0099\u009d\u0089\u0012ÛH$l\"ué)\u0018IN\u001b¬.¨ïº\u000e£Z\u0083°\u008c\u0013B\u0084U%aX\".Ì"
         .length();
      char var27 = ' ';
      int var35 = -1;

      label72:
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
                     g = new String[8];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[5];
                     int var14 = 0;
                     String var15 = "\u009b_;)Í6\nÞtåd\u0006}SÝ\u0098\u0010¤\u0000í¸_\u0083Ü";
                     int var16 = "\u009b_;)Í6\nÞtåd\u0006}SÝ\u0098\u0010¤\u0000í¸_\u0083Ü".length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var39 = var17;
                        var10001 = var14++;
                        long var54 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var19 = var54;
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
                           long var62 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var39[var10001] = var62;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[5];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "\u0010³\u0081\u001e\u007fÖÄUs_/\u0007$\u009e4y";
                                    int var5 = "\u0010³\u0081\u001e\u007fÖÄUs_/\u0007$\u009e4y".length();
                                    byte var2 = 0;

                                    do {
                                       int var47 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var47, var2).getBytes("ISO-8859-1");
                                       var47 = var3++;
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
                                       var62 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var61 = -1;
                                       var6[var47] = var62;
                                    } while (var2 < var5);

                                    p = var6;
                                    q = new Long[2];
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "(ï^\u0002<\u0005a1LÞ;ß\u0016æÆÐ";
                                 var16 = "(ï^\u0002<\u0005a1LÞ;ß\u0016æÆÐ".length();
                                 var13 = 0;
                           }

                           byte var46 = var13;
                           var13 += 8;
                           var18 = var15.substring(var46, var13).getBytes("ISO-8859-1");
                           var39 = var17;
                           var10001 = var14++;
                           var54 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var50;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label72;
                  }

                  var28 = "\u0080SËÏè\"¦=®\u0088\u008du½ÁÊÌ\u0018P\n\u0006\u0016\tXÁ\u0090\u0005BÌò\u008c~Zhój¾\u001aj\u009d2\u0015";
                  var30 = "\u0080SËÏè\"¦=®\u0088\u008du½ÁÊÌ\u0018P\n\u0006\u0016\tXÁ\u0090\u0005BÌò\u008c~Zhój¾\u001aj\u009d2\u0015".length();
                  var27 = 16;
                  var35 = -1;
            }

            var36 = var28.substring(++var35, var35 + var27);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1021;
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
            throw new RuntimeException("me/rerere/matrix/_/4u", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4u" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3708;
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
            throw new RuntimeException("me/rerere/matrix/_/4u", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4u" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15973;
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
            throw new RuntimeException("me/rerere/matrix/_/4u", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4u" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
