package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.security.Key;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.text.Charsets;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_6j_290 {
   @NotNull
   public static final C_6j_290 fd_2_1106;
   private static final Decoder fd_6_1107;
   private static final Encoder fd_0_1108;
   private static final long a = aq.a(7647784209384753896L, -4056639266783483592L, MethodHandles.lookup().lookupClass()).a(185861285308701L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public static final String m_2_2335(long var0, @NotNull String var2, @Nullable String var3) {
      var0 = a ^ var0;
      Key var4 = new SecretKeySpec(fd_6_1107.decode(var3), a(23287, 6924052434438193483L ^ var0));
      Cipher var5 = Cipher.getInstance(a(19956, 5330040392384190027L ^ var0));
      var5.init(1, var4);
      String var7 = var2;
      byte[] var10001 = var7.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10001, a(27892, 2177631024101865290L ^ var0));
      byte[] var6 = var5.doFinal(var10001);
      return fd_0_1108.encodeToString(var6);
   }

   @NotNull
   public final String m_6_2336(@Nullable String var1, @Nullable String var2, long var3) {
      var3 = a ^ var3;
      Key var5 = new SecretKeySpec(fd_6_1107.decode(var2), a(30756, 8023476500161974246L ^ var3));
      Cipher var6 = Cipher.getInstance(a(10653, 891020311530151514L ^ var3));
      var6.init(2, var5);
      byte[] var7 = fd_6_1107.decode(var1);
      byte[] var8 = var6.doFinal(var7);
      return new String(var8, Charsets.UTF_8);
   }

   @NotNull
   public static final String m_6_2337(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      KeyGenerator var3 = KeyGenerator.getInstance(a(23287, 6924009338914054124L ^ var1));
      var3.init(new SecureRandom());
      SecretKey var4 = var3.generateKey();
      byte[] var5 = var4.getEncoded();
      return fd_0_1108.encodeToString(var5);
   }

   static {
      long var0 = a ^ 6700466049727L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "?ºyÁWBí+¢V\u0097»\u0092àµ\u008b\u0010ÌÀ\u0011\\6;\u0089ù£\u0006Ã\u001d\u0091{J} ÝºÖâ^\u009e\u009cO¬òø®ä=g\u0003e?ô*Øì×L§tV®*Ø²*";
      int var8 = "?ºyÁWBí+¢V\u0097»\u0092àµ\u008b\u0010ÌÀ\u0011\\6;\u0089ù£\u0006Ã\u001d\u0091{J} ÝºÖâ^\u009e\u009cO¬òø®ä=g\u0003e?ô*Øì×L§tV®*Ø²*".length();
      char var5 = 16;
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
                     c = new String[5];
                     fd_2_1106 = new C_6j_290();
                     fd_0_1108 = Base64.getEncoder();
                     fd_6_1107 = Base64.getDecoder();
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

                  var6 = "3B¦\u007fgË¦9¤5\u0085®=ÕCÕ3ô\u0014;@7Ü\u0006eHm ~`7\u0000\u001cUÑtÐM2ê(¹\u000b1\u0003º!Ä\u001cL\u001dûGG:çÕÄ\u0012±ÿ\u0091\u0002\u0089^q\u009d+®þ\u0096N\u0019\u001c\u0092N\r\u001dxÆõ";
                  var8 = "3B¦\u007fgË¦9¤5\u0085®=ÕCÕ3ô\u0014;@7Ü\u0006eHm ~`7\u0000\u001cUÑtÐM2ê(¹\u000b1\u0003º!Ä\u001cL\u001dûGG:çÕÄ\u0012±ÿ\u0091\u0002\u0089^q\u009d+®þ\u0096N\u0019\u001c\u0092N\r\u001dxÆõ"
                     .length();
                  var5 = '(';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19866;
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
            throw new RuntimeException("me/rerere/matrix/_/6j", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6j" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
