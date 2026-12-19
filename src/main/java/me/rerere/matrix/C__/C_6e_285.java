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
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1Impl;

// $VF: synthetic class
public final class C_6e_285 extends PropertyReference1Impl {
   public static final C_6e_285 fd_6_1094;
   private static final long a = aq.a(4669788457229801109L, 4252515532179274965L, MethodHandles.lookup().lookupClass()).a(86652272344878L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public C_6e_285() {
      long var1 = a ^ 114856561756603L;
      super(C_6o_295.class, a(24218, 5233784451875325640L ^ var1), a(2747, 32443368179012328L ^ var1), 0);
   }

   static {
      long var0 = a ^ 28148468978279L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "ºòõsè!î#8?Ç\u001a¨^9\u001e\u009fÎ\u0097\u0099Re8\u0017\u0094\u0096Z-ßì\u009aÌ\"¤±K¼\u0085í\u009dM\u009f»Xxûûâ²yk\u0088+ZC3\tDø|Á$>c\u008aÀ¶\u0098,·¨d\u0010\u007f\u0084\u001asóVyæ\u0082\u001cõU~þág";
      int var8 = "ºòõsè!î#8?Ç\u001a¨^9\u001e\u009fÎ\u0097\u0099Re8\u0017\u0094\u0096Z-ßì\u009aÌ\"¤±K¼\u0085í\u009dM\u009f»Xxûûâ²yk\u0088+ZC3\tDø|Á$>c\u008aÀ¶\u0098,·¨d\u0010\u007f\u0084\u001asóVyæ\u0082\u001cõU~þág"
         .length();
      char var5 = 'H';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            fd_6_1094 = new C_6e_285();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   public Object get(Object var1) {
      long var2 = a ^ 66388089561430L;
      long var4 = (var2 ^ 125747370437251L) >>> 8;
      int var6 = (int)((var2 ^ 125747370437251L) << 56 >>> 56);
      String var10000 = ((C_6o_295)var1).m_1_2370(new Object[0]);
      Object[] var10004 = new Object[]{null, null, Integer.valueOf((byte)var6)};
      var10004[1] = var4;
      var10004[0] = var10000;
      return C_6o_295.m_6_R1(var10004);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2163;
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
            throw new RuntimeException("me/rerere/matrix/_/6e", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6e" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
