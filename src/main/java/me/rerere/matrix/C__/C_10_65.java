package me.rerere.matrix.C__;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.io.CloseableKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.file.YamlFile;

public final class C_10_65 {
   private static String[] fd_6_173;
   private static final long a = aq.a(-1353780590666566885L, 4624284646284989780L, MethodHandles.lookup().lookupClass()).a(41640108613006L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @Nullable
   public final String m_2_601(@NotNull String var1, long var2, byte var4) {
      long var5 = (var2 << 8 | (long)var4 << 56 >>> 56) ^ a;
      long var7 = var5 ^ 124873469321930L;

      InputStream var10000;
      try {
         var10000 = Matrix.damage.h().getResource(m_6_R0(new Object[]{var7, var1}));
         if (var10000 == null) {
            return null;
         }
      } catch (Throwable var20) {
         throw a(var20);
      }

      InputStream var9 = var10000;
      var var10 = var9;
      Throwable var11 = null;

      try {
         InputStream var12 = var10;
         boolean var13 = false;
         YamlFile var14 = new YamlFile();
         var14.load(var12);
         return var14.getString(a(25901, 5726531331719378926L ^ var5));
      } catch (Throwable var18) {
         var11 = var18;
         throw var18;
      } finally {
         CloseableKt.closeFinally(var10, var11);
      }
   }

   @NotNull
   public final List m_6_R1(Object[] var1) {
      return C_2_113.m_6_R1(new Object[0]);
   }

   public static void m_6_604(String[] var0) {
      fd_6_173 = var0;
   }

   public static String[] m_6_605() {
      return fd_6_173;
   }

   static {
      String[] var10000 = new String[5];
      m_6_604(var10000);
      long var0 = a ^ 48203322141707L;
      Cipher var2;
      Cipher var12 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var12.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "³/\u0011Õ&])g\u009bÑ±ÚÞ\u001e½à\u0010jt\u0085Ì\u0088½AÍÈ\t¿2\"à\u008aþ\u0010\u0015ª`É\u009bQieÛ\u00161ï^¤Xç";
      int var8 = "³/\u0011Õ&])g\u009bÑ±ÚÞ\u001e½à\u0010jt\u0085Ì\u0088½AÍÈ\t¿2\"à\u008aþ\u0010\u0015ª`É\u009bQieÛ\u00161ï^¤Xç".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var14 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var14;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10694;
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
            throw new RuntimeException("me/rerere/matrix/_/10", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/10" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
