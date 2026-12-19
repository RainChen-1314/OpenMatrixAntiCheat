package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.a_;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.io.github.retrooper.packetevents.util.SpigotReflectionUtil;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public final class C_4s_234 {
   @NotNull
   private static final Lazy fd_1_920;
   @NotNull
   private static final Lazy fd_9_921;
   @NotNull
   private static final Lazy fd_2_922;
   @NotNull
   private static final Lazy fd_4_923;
   @NotNull
   private static final Lazy fd_0_924;
   @NotNull
   public static final C_4s_234 fd_6_925;
   @NotNull
   private static final Lazy fd_5_926;
   private static final long a = aq.a(-7222467645139578100L, -6307819026705886029L, MethodHandles.lookup().lookupClass()).a(124081984346219L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   static {
      long var0 = a ^ 88186301096079L;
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
      String var6 = "O+/\u0005¶þV\u001a\u00123d0v \u0089(\u0002V\u0010ÚÕD|@ö\u001b\u000fCO\u008fÏéû\\\u00ad\u0097\u009då>õ\u0014\u001e^¼(:D\u008e\u0018däT£þw'\u001f1\u0085oíÛë\u0096ò¨P\u0097\u0092bPÕñ\u0018ÓØÆ;\u001a¤Ù\u0094ö3\u0099ß7\u0095\bê\u0082WED\u008f\n\u008d\u000b\u0010\u009b\u000bd}\t4\u008e\u0006\u0014K®\u0011+¦Pº(\u008cÖÁ¦¾gÿuß×ê[Ï(\u008d«º(»Ñ]²p\u0000¿üÁ¾V.)ËwFÅB\u0007æ9É";
      int var8 = "O+/\u0005¶þV\u001a\u00123d0v \u0089(\u0002V\u0010ÚÕD|@ö\u001b\u000fCO\u008fÏéû\\\u00ad\u0097\u009då>õ\u0014\u001e^¼(:D\u008e\u0018däT£þw'\u001f1\u0085oíÛë\u0096ò¨P\u0097\u0092bPÕñ\u0018ÓØÆ;\u001a¤Ù\u0094ö3\u0099ß7\u0095\bê\u0082WED\u008f\n\u008d\u000b\u0010\u009b\u000bd}\t4\u008e\u0006\u0014K®\u0011+¦Pº(\u008cÖÁ¦¾gÿuß×ê[Ï(\u008d«º(»Ñ]²p\u0000¿üÁ¾V.)ËwFÅB\u0007æ9É"
         .length();
      char var5 = '0';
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
                     fd_6_925 = new C_4s_234();
                     fd_0_924 = LazyKt.lazy(
                        () -> {
                           long var0x = a ^ 103049295042025L;
                           long var2x = var0x ^ 90319634140215L;
                           return Class.forName(
                              a_.a(C_21_115.m_6_985(a(25596, 5930289440129711923L ^ var0x), a(14330, 6741666534510668593L ^ var0x), var2x))
                           );
                        }
                     );
                     fd_5_926 = LazyKt.lazy(() -> {
                        long var0x = a ^ 110024832179693L;
                        Class var10000x = fd_6_925.m_2_1962(new Object[0]);
                        Field var2x = var10000x.getDeclaredField(a_.c(var10000x, a(28486, 743334283988614028L ^ var0x)));
                        Field var3x = var2x;
                        boolean var4 = false;
                        var3x.setAccessible(true);
                        return var2x;
                     });
                     fd_9_921 = LazyKt.lazy(() -> {
                        long var0x = a ^ 77352997535451L;
                        Class var10000x = fd_6_925.m_2_1962(new Object[0]);
                        Field var2x = var10000x.getDeclaredField(a_.c(var10000x, a(19887, 6989802746537704016L ^ var0x)));
                        Field var3x = var2x;
                        boolean var4 = false;
                        var3x.setAccessible(true);
                        return var2x;
                     });
                     fd_4_923 = LazyKt.lazy(() -> {
                        long var0x = a ^ 69394931572569L;
                        Class var10000x = fd_6_925.m_2_1962(new Object[0]);
                        Field var2x = var10000x.getDeclaredField(a_.c(var10000x, a(4176, 8556304377189647914L ^ var0x)));
                        Field var3x = var2x;
                        boolean var4 = false;
                        var3x.setAccessible(true);
                        return var2x;
                     });
                     fd_1_920 = LazyKt.lazy(() -> {
                        long var0x = a ^ 11920912104569L;
                        Class var10000x = fd_6_925.m_2_1962(new Object[0]);
                        Field var2x = var10000x.getDeclaredField(a_.c(var10000x, a(28777, 518014210792146225L ^ var0x)));
                        Field var3x = var2x;
                        boolean var4 = false;
                        var3x.setAccessible(true);
                        return var2x;
                     });
                     fd_2_922 = LazyKt.lazy(() -> {
                        long var0x = a ^ 86369462792236L;
                        Class var10000x = fd_6_925.m_2_1962(new Object[0]);
                        Field var2x = var10000x.getDeclaredField(a_.c(var10000x, a(5802, 5069401897226055590L ^ var0x)));
                        Field var3x = var2x;
                        boolean var4 = false;
                        var3x.setAccessible(true);
                        return var2x;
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

                  var6 = "Ô¹\u0010\u008fð¼ËÕ\u0017R;H\u009dm[YÄdÐe\u001b\u008cÌ3×Þ:Â\u008b#\u0017¹ °\u0005G¹óöL_¸_kâ®\u0095Q/ô\u009ceô\u0096\u0098ùm3x\u001fKõ\u009d .";
                  var8 = "Ô¹\u0010\u008fð¼ËÕ\u0017R;H\u009dm[YÄdÐe\u001b\u008cÌ3×Þ:Â\u008b#\u0017¹ °\u0005G¹óöL_¸_kâ®\u0095Q/ô\u009ceô\u0096\u0098ùm3x\u001fKõ\u009d ."
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   public final void m_6_1972(@NotNull Player var1, double var2, double var4, double var6, float var8, float var9) {
      Object var10 = SpigotReflectionUtil.getPlayerConnection(var1);
      this.m_9_1973(new Object[0]).set(var10, var2);
      this.m_1_1966(new Object[0]).set(var10, var4);
      this.m_5_1967(new Object[0]).set(var10, var6);
      this.m_8_1969(new Object[0]).set(var10, var8);
      this.m_4_1961(new Object[0]).set(var10, var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30763;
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
            throw new RuntimeException("me/rerere/matrix/_/4s", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4s" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
