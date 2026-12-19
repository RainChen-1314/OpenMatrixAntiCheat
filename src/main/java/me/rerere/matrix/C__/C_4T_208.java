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
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class C_4T_208 extends kf {
   private int fd_7_775;
   private static int fd_9_776;
   private long fd_6C_777;
   private static boolean fd_3_778;
   private static int fd_6y_779;
   private static String[] fd_8_780;
   private static final long a = aq.a(-1015004393557968375L, -2539186579730174387L, MethodHandles.lookup().lookupClass()).a(278259084740164L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long p;

   public C_4T_208(mk var1) {
      long var2 = a ^ 114733813528529L;
      super(var1);
      this.fd_7_775 = d(3019, 8301322830721273910L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.scale});
   }

   @Override
   public void z() {
      long var1 = a ^ 100876893464144L;
      fd_3_778 = this.h().getBoolean(b(25817, 8927145459645846225L ^ var1), true);
      fd_6y_779 = this.h().getInt(b(1395, 130115880911336317L ^ var1), 2);
      fd_9_776 = this.h().getInt(b(23470, 8758751831352323491L ^ var1), d(10867, 8185066543982780430L ^ var1));
   }

   public void m_6_1796(long var1, @NotNull PlayerInteractEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 66339553275708L;
      if (fd_3_778) {
         if (var3.getAction() == Action.RIGHT_CLICK_AIR || var3.getAction() == Action.RIGHT_CLICK_BLOCK) {
            this.fd_7_775++;
            if (nb.x() - this.fd_6C_777 >= p) {
               if (this.fd_7_775 > fd_9_776) {
                  String var10001 = b(18451, 970868779894635206L ^ var5);
                  int var10003 = this.fd_7_775;
                  Object[] var10006 = new Object[]{null, null, nb.x() - this.fd_6C_777};
                  var10006[1] = var10003;
                  var10006[0] = var7;
                  this.h(var10001, m_0_1797(var10006), fd_6y_779);
               }

               this.fd_6C_777 = nb.x();
               this.fd_7_775 = d(3738, 8059075065421578296L ^ var5);
            }
         }
      }
   }

   public static void m_6_1798(String[] var0) {
      fd_8_780 = var0;
   }

   public static String[] m_6_1799() {
      return fd_8_780;
   }

   static {
      String[] var10000 = new String[1];
      m_6_1798(var10000);
      long var16 = a ^ 16527261214390L;
      Cipher var18;
      Cipher var29 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var29.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[6];
      int var23 = 0;
      String var22 = "aµý5\u0087\u008eê$\u0090Ó\u0086y!«ðL\u009f\u009b¿\u007fÊ\u0001,¢ï8\u007f\u0094ÕL\u0090\u0097ÖÐ,0\u0081a\u007fõ\u0007e\u000bnO\u008eYù G-Fî\u0005ªqÎoTöÚÂ\u0093=\u0003²å[\u008fdWØ\u0002V.Aj¢\u0094ù£8,x\u0005\u0096oaÕ\u0014Å °L~hÉï\u008c\u0080\u0013ÒÏg\u008cSs¯\u001a\u0007î·\u0004ç\u0011JC1!\u008d¸Àúä\u001b·ýÈEèu\u008eÿ.\u0087\u008a«ñ0Ö\u0017\u0083Xúñ\u0015\u0001\u0097¶\u00901ºÕ\u0014Ï\u0013?Ó3\u0002Ló\u0006nùAx\u0095\rü\u001d>Bz¿¿w\u0083¬Bã\f\u0000\u0095k½X";
      int var24 = "aµý5\u0087\u008eê$\u0090Ó\u0086y!«ðL\u009f\u009b¿\u007fÊ\u0001,¢ï8\u007f\u0094ÕL\u0090\u0097ÖÐ,0\u0081a\u007fõ\u0007e\u000bnO\u008eYù G-Fî\u0005ªqÎoTöÚÂ\u0093=\u0003²å[\u008fdWØ\u0002V.Aj¢\u0094ù£8,x\u0005\u0096oaÕ\u0014Å °L~hÉï\u008c\u0080\u0013ÒÏg\u008cSs¯\u001a\u0007î·\u0004ç\u0011JC1!\u008d¸Àúä\u001b·ýÈEèu\u008eÿ.\u0087\u008a«ñ0Ö\u0017\u0083Xúñ\u0015\u0001\u0097¶\u00901ºÕ\u0014Ï\u0013?Ó3\u0002Ló\u0006nùAx\u0095\rü\u001d>Bz¿¿w\u0083¬Bã\f\u0000\u0095k½X"
         .length();
      char var21 = '0';
      int var28 = -1;

      label56:
      while (true) {
         String var30 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var41 = b(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var41;
                  if ((var28 += var21) >= var24) {
                     f = var25;
                     g = new String[6];
                     n = new HashMap(13);
                     Cipher var5;
                     Cipher var32 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var32.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[3];
                     int var8 = 0;
                     String var9 = "\u0087ñ\u008bá¶H½¡¡¶\u0016Pö¨I\u0093\u009dX\u009c\u001deôþå";
                     int var10 = "\u0087ñ\u008bá¶H½¡¡¶\u0016Pö¨I\u0093\u009dX\u009c\u001deôþå".length();
                     byte var7 = 0;

                     do {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        var10001 = var8++;
                        long var13 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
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
                        long var10004 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var48 = -1;
                        var11[var10001] = var10004;
                     } while (var7 < var10);

                     l = var11;
                     m = new Integer[3];
                     Cipher var0;
                     Cipher var33 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var33.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4429409732263895308L;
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
                     long var46 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var39 = -1;
                     p = var46;
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var41;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label56;
                  }

                  var22 = "\u0089°\u0000\u0092s©\u0006e0Ê\u0096\u008c\u00023d90Þw¸pL\u0085\u001fæ%Áéûº\u0083ìçÑ(¢Àõ2°u®öM\u0086¼±\u009a\u009fñ\u0095òÂj,d\u00166ÔÅ×¼F\u0084\u0093";
                  var24 = "\u0089°\u0000\u0092s©\u0006e0Ê\u0096\u008c\u00023d90Þw¸pL\u0085\u001fæ%Áéûº\u0083ìçÑ(¢Àõ2°u®öM\u0086¼±\u009a\u009fñ\u0095òÂj,d\u00166ÔÅ×¼F\u0084\u0093"
                     .length();
                  var21 = 16;
                  var28 = -1;
            }

            var30 = var22.substring(++var28, var28 + var21);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31811;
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
            throw new RuntimeException("me/rerere/matrix/_/4T", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4T" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 50;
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
            throw new RuntimeException("me/rerere/matrix/_/4T", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4T" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
