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
import me.rerere.matrix._.cj;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.n;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.va;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Difficulty;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent.RegainReason;
import org.bukkit.potion.PotionEffectType;

public class C_4h_223 extends kf {
   private long fd_9_845;
   private static int fd_7_846;
   private long fd_3_847;
   private static boolean fd_8_848;
   private static final long a = aq.a(1556348487550538426L, -7924664926206276288L, MethodHandles.lookup().lookupClass()).a(226821681808275L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long l;

   @Override
   public void z() {
      long var1 = a ^ 78948002196420L;
      fd_7_846 = this.h().getInt(b(3529, 8445986684397883310L ^ var1), 1);
      fd_8_848 = this.h().getBoolean(b(16261, 5372217834944380385L ^ var1), true);
   }

   public void m_6_1899(@NotNull EntityRegainHealthEvent var1, long var2, byte var4) {
      long var5 = var2 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 49858581964195L;
      long var9 = var5 ^ 98167503513048L;
      long var11 = System.currentTimeMillis() - this.fd_9_845;
      Player var13 = (Player)var1.getEntity();
      Difficulty var14 = var13.getWorld().getDifficulty();
      if (var1.getRegainReason() == RegainReason.SATIATED) {
         if (!var13.hasPotionEffect(PotionEffectType.REGENERATION)) {
            if (!(va.h() < 19.5)) {
               double var15 = 495.0;
               if (var14 == Difficulty.PEACEFUL) {
                  var15 = 450.0;
               }

               if (var14 == Difficulty.EASY || var14 == Difficulty.NORMAL || var14 == Difficulty.HARD) {
                  var15 = 3800.0;
               }

               if (w.t(w.token)) {
                  var15 = 420.0;
               }

               if (System.currentTimeMillis() - this.fd_3_847 < l) {
                  var15 -= 100.0;
               }

               if (var11 < var15 && fd_7_846 >= 0) {
                  String var17 = Double.toString(cj.h(nb.m_6_R1(new Object[]{var11})));
                  this.h(
                     b(15653, 4111825191636749435L ^ var5),
                     m_0_1898(new Object[]{var14.name().toLowerCase(), var17, var7, String.valueOf(n.m_6_R5(new Object[]{var9})), this.h().m_h_R17().h()}),
                     fd_7_846
                  );
                  if (fd_8_848) {
                     var1.setAmount(var1.getAmount() / 2.0);
                  }
               }

               this.fd_9_845 = System.currentTimeMillis();
            }
         }
      }
   }

   public void m_6_1900(@NotNull EntityDamageEvent var1) {
      this.fd_3_847 = System.currentTimeMillis();
   }

   public C_4h_223(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.margin});
   }

   static {
      long var5 = a ^ 138869248998446L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[7];
      int var12 = 0;
      String var11 = "\u0007\u0087¨Cnþj\u0004z5\u0099 \u001f»ã\u0088Û\\\u00194z\u008d´¬}¤ú£ þ\u0016\u009b\u0010\\g'ÓóQ%\u0097K¿\u001cG·\u0013Ýz \u0092qü\u009a<ÄiA\u0093Ü\u000b\u009eB\u0010Äp)\u0012T\u008btHk\u0081\u0094XºqD0T\u0018hàú\u00071\u0088º¶¨ç¿-!\"Úð\u0082dl\u0006ì\u0002`\u0001\u008c4£}D\u001dà?^u\u007fþ\u0089\u008e\u008c¾EUIÌ+\u008d·4*ª·\u0007\u0096miÈU-\u001e¢\u001f\u009cN\u009aÜ\u009d\u0002LÏ\u0086\u008f\u0001H\u0094»-§'\u008c\"%tL=\u009b¿\u0099ä\r\u008cÌ\u0011fRe»\u0000É\u0018=¢69ê$ fÈGo\u0010û¼S\u0017I,\u0017-¬\u009fù\u0087\u009a²p\u008by\u007f½Ðtm\u000f9\u008e´X";
      int var13 = "\u0007\u0087¨Cnþj\u0004z5\u0099 \u001f»ã\u0088Û\\\u00194z\u008d´¬}¤ú£ þ\u0016\u009b\u0010\\g'ÓóQ%\u0097K¿\u001cG·\u0013Ýz \u0092qü\u009a<ÄiA\u0093Ü\u000b\u009eB\u0010Äp)\u0012T\u008btHk\u0081\u0094XºqD0T\u0018hàú\u00071\u0088º¶¨ç¿-!\"Úð\u0082dl\u0006ì\u0002`\u0001\u008c4£}D\u001dà?^u\u007fþ\u0089\u008e\u008c¾EUIÌ+\u008d·4*ª·\u0007\u0096miÈU-\u001e¢\u001f\u009cN\u009aÜ\u009d\u0002LÏ\u0086\u008f\u0001H\u0094»-§'\u008c\"%tL=\u009b¿\u0099ä\r\u008cÌ\u0011fRe»\u0000É\u0018=¢69ê$ fÈGo\u0010û¼S\u0017I,\u0017-¬\u009fù\u0087\u009a²p\u008by\u007f½Ðtm\u000f9\u008e´X"
         .length();
      char var10 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = b(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     f = var14;
                     g = new String[7];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -9155643268147957048L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     l = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "\u001d8l\u0088\u001dØ\u0089)ý'4÷\u0002áº©\u0087\u001e\u0090P\u0015jî\u001a\u0081\u008d\u0011[Ó\u009fM¤ OË/TGÜ¦ýYNâ\u0081V=òBíuØê6R¯#U]\b\u000eÀ|\u0097è";
                  var13 = "\u001d8l\u0088\u001dØ\u0089)ý'4÷\u0002áº©\u0087\u001e\u0090P\u0015jî\u001a\u0081\u008d\u0011[Ó\u009fM¤ OË/TGÜ¦ýYNâ\u0081V=òBíuØê6R¯#U]\b\u000eÀ|\u0097è"
                     .length();
                  var10 = ' ';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2092;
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
            throw new RuntimeException("me/rerere/matrix/_/4h", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4h" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
