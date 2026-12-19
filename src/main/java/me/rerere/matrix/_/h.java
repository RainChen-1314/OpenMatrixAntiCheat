package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public interface h {

   String fd_2_1316 = _T.V[8];
   String fd_5_1320 = _T.V[11];
   String fd_6y_1324 = _T.V[12];
   String fd_9_1322 = _T.V[10];
   String fd_8_1317 = _T.V[3];
   String fd_4_1323 = _T.V[14];
   String fd_6g_1325 = _T.V[6];
   String fd_0_1312 = _T.V[4];
   String fd_7_1319 = _T.V[13];
   String fd_6_1313 = _T.V[0];
   String fd_6C_1315 = _T.V[1];
   String fd_3_1318 = _T.V[2];
   String fd_6i_1326 = _T.V[5];
   String fd_6x_1321 = _T.V[9];
   String fd_1_1314 = _T.V[7];

   final class _T {
      static String[] V;
      static {
      long var1 = aq.a(6624513928245678185L, -5706727082316257642L, MethodHandles.lookup().lookupClass()).a(120994159814879L) ^ 6257364838824L;
      Cipher var3;
      Cipher var10000 = var3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var4 = 1; var4 < 8; var4++) {
         var10003[var4] = (byte)(var1 << var4 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[15];
      int var8 = 0;
      String var7 = "é½h\u0002Â¡&d\bèÿ}è\u0019¤qq\u0010¼í·äÐC×%aM»\u009fx\u0091\u0006Y\bï<aYð~,a\u0010\u000b{(E\u0002íá\u009fò\u0013Q\u0082q\u001fñß\u0010ý=Ó\u0019\u001a\u0082\u0010änñÆ'\u0000Yµ \u0010\u0082#3\u001f·=\u0013±\u008a\u0019\u0094\u0083âóc]\bY½N\u0092R9D{\u0010Ï'=Zà0ÊRõ£%\u008fÔrÞ\u0011\bmhsÂ4`Ýû\u0010ÇG\u0088/ß\u0098>]ª\u0097\u0081V\u0083CÀ\u008e\u00105r\u0092r7!\u0014\u000b\f\u0080\u0088¹\u009cÖî\u009a\u00105r\u0092r7!\u0014\u000bBF\u001d\u0090âëí©";
      int var9 = "é½h\u0002Â¡&d\bèÿ}è\u0019¤qq\u0010¼í·äÐC×%aM»\u009fx\u0091\u0006Y\bï<aYð~,a\u0010\u000b{(E\u0002íá\u009fò\u0013Q\u0082q\u001fñß\u0010ý=Ó\u0019\u001a\u0082\u0010änñÆ'\u0000Yµ \u0010\u0082#3\u001f·=\u0013±\u008a\u0019\u0094\u0083âóc]\bY½N\u0092R9D{\u0010Ï'=Zà0ÊRõ£%\u008fÔrÞ\u0011\bmhsÂ4`Ýû\u0010ÇG\u0088/ß\u0098>]ª\u0097\u0081V\u0083CÀ\u008e\u00105r\u0092r7!\u0014\u000b\f\u0080\u0088¹\u009cÖî\u009a\u00105r\u0092r7!\u0014\u000bBF\u001d\u0090âëí©"
         .length();
      char var6 = '\b';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var7.substring(++var12, var12 + var6);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var3.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var0[var8++] = var19;
                  if ((var12 += var6) >= var9) {
                     V = var0;
                      return;
                  }

                  var6 = var7.charAt(var12);
                  break;
               default:
                  var0[var8++] = var19;
                  if ((var12 += var6) < var9) {
                     var6 = var7.charAt(var12);
                     continue label27;
                  }

                  var7 = "\u0090\u0000\u0090åÿ\u0015-QQ¿È³\u0018çÃ¤\u0010_¿º¸'\u0090\u0087\u0004qß¾\u0093C\u008d\u001eó";
                  var9 = "\u0090\u0000\u0090åÿ\u0015-QQ¿È³\u0018çÃ¤\u0010_¿º¸'\u0090\u0087\u0004qß¾\u0093C\u008d\u001eó".length();
                  var6 = 16;
                  var12 = -1;
            }

            var13 = var7.substring(++var12, var12 + var6);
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
}
