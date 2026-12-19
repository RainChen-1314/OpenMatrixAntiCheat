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
import me.rerere.matrix._.al;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class C_4Z_214 extends kf {
   private static int fd_9_804;
   private String fd_7_805;
   private static int fd_3_806;
   private long fd_8_807;
   private static final long a = aq.a(-7882550488440389383L, -4891104478167903825L, MethodHandles.lookup().lookupClass()).a(264567561745544L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Long[] m;
   private static final Map n;

   public void m_6_1848(@NotNull AsyncPlayerChatEvent var1, long var2) {
      long var4 = var2 ^ 63151813613864L;
      boolean var6 = false;
      long var7 = System.currentTimeMillis() - this.fd_8_807;
      if (var7 < fd_3_806 * d(26122, 261106979463925526L ^ var2)) {
         var6 = true;
         String var10001 = b(29925, 3853164165163070465L ^ var2);
         Object[] var10005 = new Object[]{null, var4};
         var10005[0] = var7;
         this.h(var10001, m_0_1849(var10005), 1);
      }

      if (this.fd_7_805 != null && var1.getMessage().equalsIgnoreCase(this.fd_7_805) && var7 < d(28122, 4747850993975854279L ^ var2)) {
         var6 = true;
         this.h(b(1267, 4420175384621106198L ^ var2), b(17015, 4356052993904771732L ^ var2), 1);
      }

      this.fd_7_805 = var1.getMessage();
      this.fd_8_807 = System.currentTimeMillis();
      if (var6 && fd_9_804 != -1 && this.h().m_h_R13().h(this.h()) >= fd_9_804) {
         var1.setCancelled(true);
         var1.getPlayer().sendMessage(al.fd_7_1159);
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 104012530202179L;
      fd_3_806 = this.h().m_6_R2(new Object[0]).m_2_R0(new Object[0]).getInt(b(31027, 7334618529035839687L ^ var1), 3);
      fd_9_804 = this.h().m_6_R2(new Object[0]).m_2_R0(new Object[0]).getInt(b(17294, 1245935344324235899L ^ var1), 3);
   }

   public C_4Z_214(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.health});
   }

   static {
      long var11 = a ^ 83604078249705L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[6];
      int var18 = 0;
      String var17 = "Fþ\u0015\\7ÄÙS\u008cÖD\u0004nèÀá\u001cuÔré\u009fìE\u0084t_çG\u009cLh\u0018³.Ëá\u008bãqÉo\u0094áøÝ\f\u0094LÞ\u0091#V\u000e\bðå\u0018¹é`3¿3¿(Ì\u0003m\u0011ÕQú<<\u001bY¦\u001b\u001a\u0096;\u0018S\u009fÀ¾þ\u008c®S\u0093\u0007Ç©¸oBYm\u000b³\u000e\u0000nß$";
      int var19 = "Fþ\u0015\\7ÄÙS\u008cÖD\u0004nèÀá\u001cuÔré\u009fìE\u0084t_çG\u009cLh\u0018³.Ëá\u008bãqÉo\u0094áøÝ\f\u0094LÞ\u0091#V\u000e\bðå\u0018¹é`3¿3¿(Ì\u0003m\u0011ÕQú<<\u001bY¦\u001b\u001a\u0096;\u0018S\u009fÀ¾þ\u008c®S\u0093\u0007Ç©¸oBYm\u000b³\u000e\u0000nß$"
         .length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     f = var20;
                     g = new String[6];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "õ¦ÒÊûÙ\r@C[ñs¿@]¾";
                     int var5 = "õ¦ÒÊûÙ\r@C[ñs¿@]¾".length();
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

                     l = var6;
                     m = new Long[2];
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

                  var17 = "ÔQÂæç-I`8Ãéüê\u0088\u0002±\u0002ý§\u00ad¤!Ù\u0002\fÒQ\u0087n·\u001d¡\u000e+\u0002×5Öë)0või\u009f\u0091=ôº¦D\\\u0095*/`M\u0018¾Óú\nÔSúÊ\u001d\u0095/\u0016\u008c)\u009aO\u0093ad\u000f\u0087bcÁóéÿÈÀ:l";
                  var19 = "ÔQÂæç-I`8Ãéüê\u0088\u0002±\u0002ý§\u00ad¤!Ù\u0002\fÒQ\u0087n·\u001d¡\u000e+\u0002×5Öë)0või\u009f\u0091=ôº¦D\\\u0095*/`M\u0018¾Óú\nÔSúÊ\u001d\u0095/\u0016\u008c)\u009aO\u0093ad\u000f\u0087bcÁóéÿÈÀ:l"
                     .length();
                  var16 = '(';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7098;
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
            throw new RuntimeException("me/rerere/matrix/_/4Z", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4Z" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12864;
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
            throw new RuntimeException("me/rerere/matrix/_/4Z", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         m[var3] = var15;
      }

      return m[var3];
   }

   private static long d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = d(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/4Z" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
