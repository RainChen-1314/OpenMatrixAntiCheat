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
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.attribute.Attribute;

public final class bb {
   @NotNull
   private static final Lazy fd_0_1165;
   @NotNull
   public static final bb radius;
   @NotNull
   private static final Lazy fd_6_1166;
   @NotNull
   private static final Lazy fd_2_1167;
   private static String fd_4_1168;
   private static final long a = aq.a(-1569052279197469495L, 3577340732900953461L, MethodHandles.lookup().lookupClass()).a(61217895159538L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public final Attribute m_0_2522(Object[] var1) {
      Lazy var2 = fd_6_1166;
      return (Attribute)var2.getValue();
   }

   static {
      long var0 = a ^ 70565125423664L;
      m_6_2528(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "JPÅæw\u0006£@+Ã»°h%u2×X\u009a\u008ez\u0081ß\u0005u*&z\u001a\u009cý!ë´ú\u0004\u0094dØt7J\u001d9Mõ8\u0017\u008f©©ðÍûm@(,mA¢äK5S\u0005¤Ä\u0090\u0093\u0006Èû\u0081W\u0083\u0006÷\u0094þ¨½o¬³Ì¤^\u0002N\u0000ûûèXñç ÖÖÔÅy9+LU\u0011õc¦ö\u000e\u001b\u0018©qr\u00ad\u008câK\u009cÈ\u0096^O\u0005§\u0012\u0018¢\u0090\u0019\u0019;K&Ü3ó\u001a3´ò\u0000f\u001c£ÎKTú\u0004*(W¥F û\u0085=²Àb_Ó-õ\u0082ó\u0001\n\u0096ÿ±Q\r´\u0010×\u0094ÁR\u0085\u009cvùe\u0092\u0011<Åpó";
      int var8 = "JPÅæw\u0006£@+Ã»°h%u2×X\u009a\u008ez\u0081ß\u0005u*&z\u001a\u009cý!ë´ú\u0004\u0094dØt7J\u001d9Mõ8\u0017\u008f©©ðÍûm@(,mA¢äK5S\u0005¤Ä\u0090\u0093\u0006Èû\u0081W\u0083\u0006÷\u0094þ¨½o¬³Ì¤^\u0002N\u0000ûûèXñç ÖÖÔÅy9+LU\u0011õc¦ö\u000e\u001b\u0018©qr\u00ad\u008câK\u009cÈ\u0096^O\u0005§\u0012\u0018¢\u0090\u0019\u0019;K&Ü3ó\u001a3´ò\u0000f\u001c£ÎKTú\u0004*(W¥F û\u0085=²Àb_Ó-õ\u0082ó\u0001\n\u0096ÿ±Q\r´\u0010×\u0094ÁR\u0085\u009cvùe\u0092\u0011<Åpó"
         .length();
      char var5 = '8';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[7];
                     radius = new bb();
                     fd_2_1167 = LazyKt.lazy(
                        () -> {
                           long var0x = a ^ 120560926860563L;
                           long var2x = var0x ^ 62043122506255L;
                           String[] var4 = new String[]{
                              a(11414, 8468267257608796510L ^ var0x),
                              a(7001, 5309541884692975251L ^ var0x),
                              a(28524, 207051446104537761L ^ var0x)
                           };
                           return (Attribute)qc.m_6_3317(Attribute.class, var2x, var4);
                        }
                     );
                     fd_0_1165 = LazyKt.lazy(() -> {
                        long var0x = a ^ 46091948316214L;
                        long var2x = var0x ^ 136478278281514L;
                        String[] var4 = new String[]{a(24575, 4249095973350865169L ^ var0x), a(21982, 3883520992357937975L ^ var0x)};
                        return (Attribute)qc.m_6_3317(Attribute.class, var2x, var4);
                     });
                     fd_6_1166 = LazyKt.lazy(() -> {
                        long var0x = a ^ 6683710674885L;
                        long var2x = var0x ^ 92221022693593L;
                        String[] var4 = new String[]{a(11921, 6502430447184382344L ^ var0x), a(28350, 8487316177770858913L ^ var0x)};
                        return (Attribute)qc.m_6_3317(Attribute.class, var2x, var4);
                     });
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "=ð\u0005uØ\u000b\u0016\u0096?\u008b\u0005%«F8½o¿;OÈqv::¨\u0019òï^\u007f`\u0084\u0085Rßq¹\u009bÊ8-5Y¯\u0082 2kä\u0019¯X6Z0_Ë¾*i}Ë;C/mh\u0012\u0013+1\u0091Â\u0012Cï\u0013A\u001fRÞ\u0007dJ\u008f\\Æ.ú0\u0015\u0098Â1K2";
                  var8 = "=ð\u0005uØ\u000b\u0016\u0096?\u008b\u0005%«F8½o¿;OÈqv::¨\u0019òï^\u007f`\u0084\u0085Rßq¹\u009bÊ8-5Y¯\u0082 2kä\u0019¯X6Z0_Ë¾*i}Ë;C/mh\u0012\u0013+1\u0091Â\u0012Cï\u0013A\u001fRÞ\u0007dJ\u008f\\Æ.ú0\u0015\u0098Â1K2"
                     .length();
                  var5 = '(';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   @NotNull
   public final Attribute m_1_2526(Object[] var1) {
      Lazy var2 = fd_0_1165;
      return (Attribute)var2.getValue();
   }

   @NotNull
   public final Attribute h() {
      Lazy var1 = fd_2_1167;
      return (Attribute)var1.getValue();
   }

   public static void m_6_2528(String var0) {
      fd_4_1168 = var0;
   }

   public static String m_6_R1() {
      return fd_4_1168;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13553;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/bb", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/bb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
