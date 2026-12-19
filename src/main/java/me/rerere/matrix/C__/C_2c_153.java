package me.rerere.matrix.C__;

import java.io.IOException;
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
import me.rerere.matrix._.np;
import me.rerere.matrix._.sb;
import me.rerere.matrix._.zd;
import me.rerere.matrix.thirdparty.com.google.gson.JsonObject;
import me.rerere.matrix.thirdparty.kotlin.Result;
import me.rerere.matrix.thirdparty.kotlin.ResultKt;
import me.rerere.matrix.thirdparty.okhttp3.Call;
import me.rerere.matrix.thirdparty.okhttp3.Callback;
import me.rerere.matrix.thirdparty.okhttp3.Response;
import me.rerere.matrix.thirdparty.okhttp3.ResponseBody;

public final class C_2c_153 implements Callback {
   private static final long a = aq.a(-2337287973107764622L, 6382088498071910285L, MethodHandles.lookup().lookupClass()).a(40421971643210L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public C_2c_153(zd var1) {
      this.fd_6_505 = var1;
   }

   public void onFailure(Call var1, IOException var2) {
      long var3 = a ^ 81380226252448L;
      long var5 = var3 ^ 47157731224487L;
      long var7 = var3 ^ 97201217766939L;
      Matrix.damage.m_6_3680(var5, m_6_1383(new Object[]{var2.getMessage(), var7}));
   }

   public void onResponse(Call var1, Response var2) {
      long var3 = a ^ 29058601583260L;
      long var5 = var3 ^ 102853556907533L;
      int var7 = sb.m_2_3534();

      String var23;
      label48: {
         try {
            ResponseBody var10000 = var2.body();
            if (var10000 != null) {
               var23 = var10000.string();
               break label48;
            }
         } catch (Throwable var15) {
            throw a(var15);
         }

         var23 = null;
      }

      String var8 = var23;
      Object var9 = this.fd_6_505;

      Object var10;
      try {
         var10 = false;
         var10 = (zd)Result.constructor_impl/* $VF was: constructor-impl */(zd.m_6_R5(new Object[]{var9}).parse(var8).getAsJsonObject());
      } catch (Throwable var13) {
         var10 = (zd)Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var13));
      }

      var9 = var10;
      var10 = this.fd_6_505;

      label40: {
         label39: {
            try {
               var24 = var9;
               if (var7 == 0) {
                  break label40;
               }

               if (!Result.isSuccess_impl/* $VF was: isSuccess-impl */(var9)) {
                  break label39;
               }
            } catch (Throwable var14) {
               throw a(var14);
            }

            JsonObject var11 = var9;
            boolean var12 = false;
            zd.m_6_R0(new Object[]{var10, var11.get(a(30097, 6164372350730608805L ^ var3)).getAsString()});
            np.h().info(m_2_1384(new Object[]{var5, var10.m_8_3842(new Object[0])}));
         }

         var9 = var9;
         var24 = var9;
      }

      Throwable var25 = Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var24);
      if (var25 != null) {
         Throwable var20 = var25;
         Throwable var21 = var20;
         boolean var22 = false;
         var21.printStackTrace();
      }
   }

   static {
      long var0 = a ^ 2054819005354L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "\u001cÌ§$Ê\u00159ÄêxõJ64Oø\u008c7ð\u009fÂ\tËlXÚDÓ>w\u0001\u0018ï\u0080«<3Ùé8ú.0G|ì\bÛµ\u0017IPe¶õ!8$JìïE35\u008f\u0091\n\u0084\u0019\u009c±M#\u0014\u009em\u0001\u0080tÛÑÊù\r\u009c0\u0011\n×èfc¹M\u001aEò\tJö\u00031\u0087=<\u0095:Ú3\u0004¢¿µ\u0010É$\b\u001a\u00192\u0003:¥I¥\u0095\u008f\u0011\u0089ì";
      int var8 = "\u001cÌ§$Ê\u00159ÄêxõJ64Oø\u008c7ð\u009fÂ\tËlXÚDÓ>w\u0001\u0018ï\u0080«<3Ùé8ú.0G|ì\bÛµ\u0017IPe¶õ!8$JìïE35\u008f\u0091\n\u0084\u0019\u009c±M#\u0014\u009em\u0001\u0080tÛÑÊù\r\u009c0\u0011\n×èfc¹M\u001aEò\tJö\u00031\u0087=<\u0095:Ú3\u0004¢¿µ\u0010É$\b\u001a\u00192\u0003:¥I¥\u0095\u008f\u0011\u0089ì"
         .length();
      char var5 = '8';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1811;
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
            throw new RuntimeException("me/rerere/matrix/_/2c", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2c" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
