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
import me.rerere.matrix._.w;
import me.rerere.matrix._.wm;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPlaceEvent;

public class C_4L_200 extends kf {
   private long fd_7_748;
   private static boolean fd_3_749;
   private static int fd_9_750;
   private int fd_8_751;
   private static int fd_6y_752;
   private static final long a = aq.a(-7451919769191213762L, 7526284084851132358L, MethodHandles.lookup().lookupClass()).a(281425323660871L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long p;

   @Override
   public void z() {
      long var1 = a ^ 56809345759551L;
      fd_3_749 = this.h().getBoolean(b(32252, 6435976025143414952L ^ var1), true);
      fd_9_750 = this.h().getInt(b(20671, 4319436593476582893L ^ var1));
      fd_6y_752 = this.h().getInt(b(31412, 3218903948680075235L ^ var1), d(24561, 5364909335457766305L ^ var1));
   }

   public C_4L_200(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.length});
   }

   public void m_6_1756(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 52167298076784L;
      if (!var3.isCancelled()) {
         if (fd_3_749) {
            if (var3.getBlockPlaced().getType().isBlock()) {
               if (var3.getBlockPlaced().getType() != Material.FIRE) {
                  if (w.x(w.salt)) {
                     Block var9 = var3.getBlockPlaced();
                     if (var9.getType() == Material.SCAFFOLDING) {
                        return;
                     }
                  }

                  if (!var3.getPlayer().isInsideVehicle()) {
                     this.fd_8_751++;
                     if (this.fd_8_751 > fd_6y_752 && !C_4I_197.m_6_R1(new Object[]{var7})) {
                        boolean var10 = this.h(
                           b(2671, 5441616224402637947L ^ var5),
                           b(30667, 5837071840889436636L ^ var5),
                           wm.h(
                              b(26128, 6570951371534002177L ^ var5),
                              String.valueOf(this.fd_8_751),
                              b(5245, 2724622603678227055L ^ var5),
                              String.valueOf(fd_6y_752)
                           ),
                           fd_9_750
                        );
                        if (var10) {
                           var3.setCancelled(true);
                        }
                     }

                     if (System.currentTimeMillis() - this.fd_7_748 > p) {
                        this.fd_8_751 = d(23426, 6478675727814458514L ^ var5);
                        this.fd_7_748 = System.currentTimeMillis();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      long var16 = a ^ 21281778323855L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[7];
      int var23 = 0;
      String var22 = "¾PAÎ\u001d\"=]\u00916\u000eÃ\u0081é\u001a\u0000óÜÃÎ `\u008a¸=¬&\u000bÝSß\u000bà\nºw)\u009e\u0019¥@XÃ\u0083\u009eê°\u0090\u001b\u0011\u0087Ê\u008e\u000fAÎfÊNk·J÷F\b\u0001°\u001eKJX\u0090\u001bZ\u0001{O8ª^¸\u0010c·á£ßw¨ÿ0\u001b\u009e[\u0010Bâ9ÆÜ»\u000báDº8Ú¤ÅÀ;\u0002ÿ´\u0004[0\u008cÂDÍ\u000b\u0000]Ý\u001f\u009bCPtc\u0093¶!Ål¥M\\»Òb,Nü`+\u008f§\u009at \u0094®Î\u0093\temóíä rþLÊ©\u0081#%\u009e,¯¯iÉ\u0012Æîn\u0005\u0083ß\u008a×èWZ\u0086W\b\u0083oS8Go\u0019è\f<\u0002¹(Öý\u001f\\*ñ\u008b\u008ar©ýâFÇ\b\u0004\u001cA\u008d\b¬\r\u0098/5BÖc¤Å\u001f\u001cË©\u009f6\u0090Ï\u0090WýÆ6(\u001a$\u007f";
      int var24 = "¾PAÎ\u001d\"=]\u00916\u000eÃ\u0081é\u001a\u0000óÜÃÎ `\u008a¸=¬&\u000bÝSß\u000bà\nºw)\u009e\u0019¥@XÃ\u0083\u009eê°\u0090\u001b\u0011\u0087Ê\u008e\u000fAÎfÊNk·J÷F\b\u0001°\u001eKJX\u0090\u001bZ\u0001{O8ª^¸\u0010c·á£ßw¨ÿ0\u001b\u009e[\u0010Bâ9ÆÜ»\u000báDº8Ú¤ÅÀ;\u0002ÿ´\u0004[0\u008cÂDÍ\u000b\u0000]Ý\u001f\u009bCPtc\u0093¶!Ål¥M\\»Òb,Nü`+\u008f§\u009at \u0094®Î\u0093\temóíä rþLÊ©\u0081#%\u009e,¯¯iÉ\u0012Æîn\u0005\u0083ß\u008a×èWZ\u0086W\b\u0083oS8Go\u0019è\f<\u0002¹(Öý\u001f\\*ñ\u008b\u008ar©ýâFÇ\b\u0004\u001cA\u008d\b¬\r\u0098/5BÖc¤Å\u001f\u001cË©\u009f6\u0090Ï\u0090WýÆ6(\u001a$\u007f"
         .length();
      char var21 = '(';
      int var28 = -1;

      label56:
      while (true) {
         String var29 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = b(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var40;
                  if ((var28 += var21) >= var24) {
                     f = var25;
                     g = new String[7];
                     n = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[2];
                     int var8 = 0;
                     String var9 = "\u007fh\u0090É7_&\u0012õ\\b0\u0091«µA";
                     int var10 = "\u007fh\u0090É7_&\u0012õ\\b0\u0091«µA".length();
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
                        byte var47 = -1;
                        var11[var10001] = var10004;
                     } while (var7 < var10);

                     l = var11;
                     m = new Integer[2];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -1322512224125629860L;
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
                     long var45 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var38 = -1;
                     p = var45;
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var40;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label56;
                  }

                  var22 = "\u0088ürsr¯Ì&=Â,ÎÍæ\u0086¾\u0010¤Lþ\"7kù¼j\u0004\u007f\u0082Òàzó";
                  var24 = "\u0088ürsr¯Ì&=Â,ÎÍæ\u0086¾\u0010¤Lþ\"7kù¼j\u0004\u007f\u0082Òàzó".length();
                  var21 = 16;
                  var28 = -1;
            }

            var29 = var22.substring(++var28, var28 + var21);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26392;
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
            throw new RuntimeException("me/rerere/matrix/_/4L", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4L" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19998;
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
            throw new RuntimeException("me/rerere/matrix/_/4L", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4L" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
