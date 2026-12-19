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
import me.rerere.matrix._.zd;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.okhttp3.Call;
import me.rerere.matrix.thirdparty.okhttp3.Callback;
import me.rerere.matrix.thirdparty.okhttp3.Response;

public final class C_2r_168 implements Callback {
   private static Matrix[] fd_0_576;
   private static final long a = aq.a(-6034087658223674114L, -15988650714329251L, MethodHandles.lookup().lookupClass()).a(134580481027617L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public void onResponse(Call param1, Response param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_2r_168.a J
      // 003: ldc2_w 52259134463966
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 85166932672018
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 51872565562691
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 01b: istore 9
      // 01d: aload 2
      // 01e: invokevirtual me/rerere/matrix/thirdparty/okhttp3/Response.body ()Lme/rerere/matrix/thirdparty/okhttp3/ResponseBody;
      // 021: dup
      // 022: ifnull 02f
      // 025: invokevirtual me/rerere/matrix/thirdparty/okhttp3/ResponseBody.string ()Ljava/lang/String;
      // 028: goto 031
      // 02b: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02e: athrow
      // 02f: pop
      // 030: aconst_null
      // 031: astore 10
      // 033: aload 0
      // 034: getfield me/rerere/matrix/C__/C_2r_168.fd_6_575 Lme/rerere/matrix/_/zd;
      // 037: astore 12
      // 039: nop
      // 03a: getstatic me/rerere/matrix/thirdparty/kotlin/Result.Companion Lme/rerere/matrix/thirdparty/kotlin/Result$Companion;
      // 03d: pop
      // 03e: bipush 0
      // 03f: istore 13
      // 041: aload 12
      // 043: bipush 1
      // 044: anewarray 4
      // 047: dup_x1
      // 048: swap
      // 049: bipush 0
      // 04a: swap
      // 04b: aastore
      // 04c: invokestatic me/rerere/matrix/_/zd.m_6_R5 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/com/google/gson/JsonParser;
      // 04f: aload 10
      // 051: invokevirtual me/rerere/matrix/thirdparty/com/google/gson/JsonParser.parse (Ljava/lang/String;)Lme/rerere/matrix/thirdparty/com/google/gson/JsonElement;
      // 054: invokevirtual me/rerere/matrix/thirdparty/com/google/gson/JsonElement.getAsJsonObject ()Lme/rerere/matrix/thirdparty/com/google/gson/JsonObject;
      // 057: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 05a: astore 13
      // 05c: goto 06f
      // 05f: astore 14
      // 061: getstatic me/rerere/matrix/thirdparty/kotlin/Result.Companion Lme/rerere/matrix/thirdparty/kotlin/Result$Companion;
      // 064: pop
      // 065: aload 14
      // 067: invokestatic me/rerere/matrix/thirdparty/kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 06a: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 06d: astore 13
      // 06f: aload 13
      // 071: astore 11
      // 073: aload 2
      // 074: invokevirtual me/rerere/matrix/thirdparty/okhttp3/Response.code ()I
      // 077: iload 9
      // 079: ifne 0cf
      // 07c: getstatic me/rerere/matrix/C__/C_2r_168.e J
      // 07f: l2i
      // 080: if_icmpne 0bf
      // 083: goto 08a
      // 086: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 089: athrow
      // 08a: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 08d: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 090: invokevirtual me/rerere/matrix/Matrix.m_h_R18 ()Lme/rerere/matrix/_/wy;
      // 093: lload 5
      // 095: bipush 1
      // 096: anewarray 4
      // 099: dup_x2
      // 09a: dup_x2
      // 09b: pop
      // 09c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: invokevirtual me/rerere/matrix/_/wy.m_6_R1 ([Ljava/lang/Object;)V
      // 0a5: invokestatic me/rerere/matrix/_/np.h ()Ljava/util/logging/Logger;
      // 0a8: sipush 18908
      // 0ab: ldc2_w 451262218587074548
      // 0ae: lload 3
      // 0af: lxor
      // 0b0: invokedynamic u (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 0b8: goto 0bf
      // 0bb: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0be: athrow
      // 0bf: aload 2
      // 0c0: iload 9
      // 0c2: ifne 17a
      // 0c5: invokevirtual me/rerere/matrix/thirdparty/okhttp3/Response.isSuccessful ()Z
      // 0c8: goto 0cf
      // 0cb: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ce: athrow
      // 0cf: ifne 163
      // 0d2: bipush 0
      // 0d3: istore 13
      // 0d5: aload 11
      // 0d7: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 0da: ifeq 0e5
      // 0dd: aconst_null
      // 0de: goto 0e7
      // 0e1: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e4: athrow
      // 0e5: aload 11
      // 0e7: checkcast me/rerere/matrix/thirdparty/com/google/gson/JsonObject
      // 0ea: dup
      // 0eb: iload 9
      // 0ed: ifne 112
      // 0f0: ifnull 12f
      // 0f3: goto 0fa
      // 0f6: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f9: athrow
      // 0fa: sipush 1628
      // 0fd: ldc2_w 3289369762701746294
      // 100: lload 3
      // 101: lxor
      // 102: invokedynamic u (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: invokevirtual me/rerere/matrix/thirdparty/com/google/gson/JsonObject.get (Ljava/lang/String;)Lme/rerere/matrix/thirdparty/com/google/gson/JsonElement;
      // 10a: dup
      // 10b: goto 112
      // 10e: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 111: athrow
      // 112: ifnull 12f
      // 115: invokevirtual me/rerere/matrix/thirdparty/com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 118: iload 9
      // 11a: ifne 139
      // 11d: goto 124
      // 120: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 123: athrow
      // 124: dup
      // 125: ifnonnull 150
      // 128: goto 12f
      // 12b: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12e: athrow
      // 12f: pop
      // 130: aload 10
      // 132: goto 139
      // 135: invokestatic me/rerere/matrix/C__/C_2r_168.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 138: athrow
      // 139: lload 7
      // 13b: bipush 2
      // 13c: anewarray 4
      // 13f: dup_x2
      // 140: dup_x2
      // 141: pop
      // 142: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 145: bipush 1
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 0
      // 14b: swap
      // 14c: aastore
      // 14d: invokestatic me/rerere/matrix/C__/C_2r_168.m_6_1535 ([Ljava/lang/Object;)Ljava/lang/String;
      // 150: astore 14
      // 152: aload 14
      // 154: astore 13
      // 156: new java/lang/IllegalArgumentException
      // 159: dup
      // 15a: aload 13
      // 15c: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 15f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 162: athrow
      // 163: aload 0
      // 164: getfield me/rerere/matrix/C__/C_2r_168.fd_6_575 Lme/rerere/matrix/_/zd;
      // 167: bipush 1
      // 168: anewarray 4
      // 16b: dup_x1
      // 16c: swap
      // 16d: bipush 0
      // 16e: swap
      // 16f: aastore
      // 170: invokestatic me/rerere/matrix/_/zd.m_6_R3 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/com/google/gson/Gson;
      // 173: aload 10
      // 175: ldc me/rerere/matrix/_/bt
      // 177: invokevirtual me/rerere/matrix/thirdparty/com/google/gson/Gson.fromJson (Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 17a: checkcast me/rerere/matrix/_/bt
      // 17d: astore 12
      // 17f: aload 0
      // 180: getfield me/rerere/matrix/C__/C_2r_168.fd_2_574 Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1;
      // 183: aload 12
      // 185: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 18a: pop
      // 18b: aload 2
      // 18c: checkcast java/io/Closeable
      // 18f: invokestatic me/rerere/matrix/thirdparty/okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 192: return
      // try (16 -> 22): 22 java/lang/Throwable
      // try (30 -> 49): 50 java/lang/Throwable
      // try (59 -> 66): 67 java/lang/Throwable
      // try (63 -> 90): 91 java/lang/Throwable
      // try (93 -> 97): 98 java/lang/Throwable
      // try (103 -> 108): 108 java/lang/Throwable
      // try (111 -> 116): 117 java/lang/Throwable
      // try (115 -> 126): 127 java/lang/Throwable
      // try (129 -> 133): 134 java/lang/Throwable
      // try (130 -> 138): 139 java/lang/Throwable
      // try (136 -> 143): 144 java/lang/Throwable
   }

   public void onFailure(Call var1, IOException var2) {
      long var3 = a ^ 140642797708258L;
      long var5 = var3 ^ 47157731224487L;
      long var7 = var3 ^ 118477756839715L;
      Matrix.damage.m_6_3680(var5, m_2_1536(new Object[]{var7, var2.getMessage()}));
   }

   public C_2r_168(zd var1, Function1 var2) {
      this.fd_6_575 = var1;
      this.fd_2_574 = var2;
   }

   public static void m_6_1537(Matrix[] var0) {
      fd_0_576 = var0;
   }

   public static Matrix[] m_6_1538() {
      return fd_0_576;
   }

   static {
      long var5 = a ^ 98037979316086L;
      m_6_1537(null);
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "°ô\u008b|p/¥\u0011\u0094\u0000\u0004R,¥Áè]Z&ia|i\u0095ç\u009cQÑ\u0096ü)[\u0094\u009d\u000e\u0082ê\b\"\u001f´\r\u001bç[õDéÀ^¯ë\u0082ªV):j\u0099Ç/©.t\u0005k\u009a\u0099\u0090'*\u0015Z½8d[ óZà\u00197`\u0013\u0003\u0082)ÿéD\füt\u008eR8\u000b!©1\u0089tv\u00126è\u0011Óå¢\u0002(\u0004p]CÝ\u0094\"<zçÑxÈ\u0098\u0094:geöÚ\u0001Íq\u00109Þ:ÀÖ\f\bØ3(K»9a-Ê";
      int var13 = "°ô\u008b|p/¥\u0011\u0094\u0000\u0004R,¥Áè]Z&ia|i\u0095ç\u009cQÑ\u0096ü)[\u0094\u009d\u000e\u0082ê\b\"\u001f´\r\u001bç[õDéÀ^¯ë\u0082ªV):j\u0099Ç/©.t\u0005k\u009a\u0099\u0090'*\u0015Z½8d[ óZà\u00197`\u0013\u0003\u0082)ÿéD\füt\u008eR8\u000b!©1\u0089tv\u00126è\u0011Óå¢\u0002(\u0004p]CÝ\u0094\"<zçÑxÈ\u0098\u0094:geöÚ\u0001Íq\u00109Þ:ÀÖ\f\bØ3(K»9a-Ê"
         .length();
      char var10 = 'p';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[4];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7337489780416881425L;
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
                     e = var30;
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

                  var11 = "å4ý5j\u0006\u0087\u0084¢O¿*uã\u00037\u0018jðgÁrU\u0099-\u000b\u0016½)±Ë\f¨dÅ¹¶Hu\u0088\u0014";
                  var13 = "å4ý5j\u0006\u0087\u0084¢O¿*uã\u00037\u0018jðgÁrU\u0099-\u000b\u0016½)±Ë\f¨dÅ¹¶Hu\u0088\u0014".length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29709;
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
            throw new RuntimeException("me/rerere/matrix/_/2r", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2r" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
