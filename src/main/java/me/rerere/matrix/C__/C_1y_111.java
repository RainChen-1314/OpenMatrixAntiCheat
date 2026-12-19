package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference0;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference0Impl;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Reflection;
import me.rerere.matrix.thirdparty.kotlin.reflect.KProperty;

public final class C_1y_111 {
   private static final long a = aq.a(971329016465983259L, -161521033292617292L, MethodHandles.lookup().lookupClass()).a(208360977819831L);

   public static final void m_6_R3(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 1159219843087L;
      long var5 = var1 ^ 58241930778508L;
      System.out.println(C_0g_44.fd_1_106.m_2_R0(new Object[0]));
      C_6f_286 var7 = C_0g_44.fd_1_106.m_2_R0(new Object[0]);
      System.out.println((Object)m_6_R4(new Object[]{var3, var7}));
      C_67_251 var8 = C_0g_44.fd_1_106.m_2_R1(new Object[0]);
      System.out.println(m_6_R1(new Object[]{var8, var5}));
      System.out.println(C_0g_44.fd_1_106.m_6_R2(new Object[0]));
   }

   static {
      long var9 = a ^ 87782544638688L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[4];
      int var6 = 0;
      String var5 = "kZÅ»Û\u009d¯¹\bE\u008ePRg\u0013Ï\u000b";
      int var7 = "kZÅ»Û\u009d¯¹\bE\u008ePRg\u0013Ï\u000b".length();
      char var4 = '\b';
      int var13 = -1;

      label28:
      while (true) {
         String var14 = var5.substring(++var13, var13 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var20;
                  if ((var13 += var4) >= var7) {
                     KProperty[] var11 = new KProperty[]{
                        Reflection.property0((PropertyReference0)(new PropertyReference0Impl(C_1y_111.class, var0[0], var0[1], 1))),
                        Reflection.property0((PropertyReference0)(new PropertyReference0Impl(C_1y_111.class, var0[3], var0[2], 1)))
                     };
                     fd_6_330 = var11;
                     return;
                  }

                  var4 = var5.charAt(var13);
                  break;
               default:
                  var0[var6++] = var20;
                  if ((var13 += var4) < var7) {
                     var4 = var5.charAt(var13);
                     continue label28;
                  }

                  var5 = "\u0082²k®\u0091xH\u007f\bMGáÚù$l´";
                  var7 = "\u0082²k®\u0091xH\u007f\bMGáÚù$l´".length();
                  var4 = '\b';
                  var13 = -1;
            }

            var14 = var5.substring(++var13, var13 + var4);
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
}
