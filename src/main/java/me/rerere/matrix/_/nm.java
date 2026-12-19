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
import me.rerere.matrix.thirdparty.kotlin.NoWhenBranchMatchedException;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class nm {
   public e fd_6_1591;
   private static boolean fd_2_1592;
   private static final long a = aq.a(8474222477077810209L, 8099650238885588794L, MethodHandles.lookup().lookupClass()).a(173563360843052L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public final void m_6_3223(@NotNull e var1) {
      this.fd_6_1591 = var1;
   }

   public final void m_6_3224(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic me/rerere/matrix/_/nm.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 015: istore 4
      // 017: aload 0
      // 018: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 01b: invokevirtual me/rerere/matrix/_/q.h ()Lme/rerere/matrix/_/w;
      // 01e: getstatic me/rerere/matrix/C__/C_19_73.fd_6_201 [I
      // 021: swap
      // 022: invokevirtual me/rerere/matrix/_/w.ordinal ()I
      // 025: iaload
      // 026: tableswitch 448 1 36 158 175 188 201 214 227 240 253 266 279 279 279 292 305 318 331 344 357 370 383 396 409 409 422 422 422 422 422 422 422 422 422 422 422 422 435
      // 0c4: new me/rerere/matrix/C__/C_2d_154
      // 0c7: dup
      // 0c8: invokespecial me/rerere/matrix/C__/C_2d_154.<init> ()V
      // 0cb: checkcast me/rerere/matrix/_/e
      // 0ce: goto 1ee
      // 0d1: invokestatic me/rerere/matrix/_/nm.a (Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;)Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;
      // 0d4: athrow
      // 0d5: new me/rerere/matrix/C__/C_7_307
      // 0d8: dup
      // 0d9: invokespecial me/rerere/matrix/C__/C_7_307.<init> ()V
      // 0dc: checkcast me/rerere/matrix/_/e
      // 0df: goto 1ee
      // 0e2: new me/rerere/matrix/C__/C_2__150
      // 0e5: dup
      // 0e6: invokespecial me/rerere/matrix/C__/C_2__150.<init> ()V
      // 0e9: checkcast me/rerere/matrix/_/e
      // 0ec: goto 1ee
      // 0ef: new me/rerere/matrix/C__/C_6Z_279
      // 0f2: dup
      // 0f3: invokespecial me/rerere/matrix/C__/C_6Z_279.<init> ()V
      // 0f6: checkcast me/rerere/matrix/_/e
      // 0f9: goto 1ee
      // 0fc: new me/rerere/matrix/C__/C_6B_255
      // 0ff: dup
      // 100: invokespecial me/rerere/matrix/C__/C_6B_255.<init> ()V
      // 103: checkcast me/rerere/matrix/_/e
      // 106: goto 1ee
      // 109: new me/rerere/matrix/C__/C_6O_268
      // 10c: dup
      // 10d: invokespecial me/rerere/matrix/C__/C_6O_268.<init> ()V
      // 110: checkcast me/rerere/matrix/_/e
      // 113: goto 1ee
      // 116: new me/rerere/matrix/C__/C_1V_89
      // 119: dup
      // 11a: invokespecial me/rerere/matrix/C__/C_1V_89.<init> ()V
      // 11d: checkcast me/rerere/matrix/_/e
      // 120: goto 1ee
      // 123: new me/rerere/matrix/C__/C_0z_63
      // 126: dup
      // 127: invokespecial me/rerere/matrix/C__/C_0z_63.<init> ()V
      // 12a: checkcast me/rerere/matrix/_/e
      // 12d: goto 1ee
      // 130: new me/rerere/matrix/C__/C_04_5
      // 133: dup
      // 134: invokespecial me/rerere/matrix/C__/C_04_5.<init> ()V
      // 137: checkcast me/rerere/matrix/_/e
      // 13a: goto 1ee
      // 13d: new me/rerere/matrix/C__/C_2D_127
      // 140: dup
      // 141: invokespecial me/rerere/matrix/C__/C_2D_127.<init> ()V
      // 144: checkcast me/rerere/matrix/_/e
      // 147: goto 1ee
      // 14a: new me/rerere/matrix/C__/C_0W_33
      // 14d: dup
      // 14e: invokespecial me/rerere/matrix/C__/C_0W_33.<init> ()V
      // 151: checkcast me/rerere/matrix/_/e
      // 154: goto 1ee
      // 157: new me/rerere/matrix/C__/C_6R_271
      // 15a: dup
      // 15b: invokespecial me/rerere/matrix/C__/C_6R_271.<init> ()V
      // 15e: checkcast me/rerere/matrix/_/e
      // 161: goto 1ee
      // 164: new me/rerere/matrix/C__/C_2g_157
      // 167: dup
      // 168: invokespecial me/rerere/matrix/C__/C_2g_157.<init> ()V
      // 16b: checkcast me/rerere/matrix/_/e
      // 16e: goto 1ee
      // 171: new me/rerere/matrix/C__/C_6P_269
      // 174: dup
      // 175: invokespecial me/rerere/matrix/C__/C_6P_269.<init> ()V
      // 178: checkcast me/rerere/matrix/_/e
      // 17b: goto 1ee
      // 17e: new me/rerere/matrix/C__/C_4W_211
      // 181: dup
      // 182: invokespecial me/rerere/matrix/C__/C_4W_211.<init> ()V
      // 185: checkcast me/rerere/matrix/_/e
      // 188: goto 1ee
      // 18b: new me/rerere/matrix/C__/C_0w_60
      // 18e: dup
      // 18f: invokespecial me/rerere/matrix/C__/C_0w_60.<init> ()V
      // 192: checkcast me/rerere/matrix/_/e
      // 195: goto 1ee
      // 198: new me/rerere/matrix/C__/C_2e_155
      // 19b: dup
      // 19c: invokespecial me/rerere/matrix/C__/C_2e_155.<init> ()V
      // 19f: checkcast me/rerere/matrix/_/e
      // 1a2: goto 1ee
      // 1a5: new me/rerere/matrix/C__/C_2P_139
      // 1a8: dup
      // 1a9: invokespecial me/rerere/matrix/C__/C_2P_139.<init> ()V
      // 1ac: checkcast me/rerere/matrix/_/e
      // 1af: goto 1ee
      // 1b2: new me/rerere/matrix/C__/C_2I_132
      // 1b5: dup
      // 1b6: invokespecial me/rerere/matrix/C__/C_2I_132.<init> ()V
      // 1b9: checkcast me/rerere/matrix/_/e
      // 1bc: goto 1ee
      // 1bf: new me/rerere/matrix/C__/C_1f_96
      // 1c2: dup
      // 1c3: invokespecial me/rerere/matrix/C__/C_1f_96.<init> ()V
      // 1c6: checkcast me/rerere/matrix/_/e
      // 1c9: goto 1ee
      // 1cc: new me/rerere/matrix/C__/C_1H_77
      // 1cf: dup
      // 1d0: invokespecial me/rerere/matrix/C__/C_1H_77.<init> ()V
      // 1d3: checkcast me/rerere/matrix/_/e
      // 1d6: goto 1ee
      // 1d9: new me/rerere/matrix/C__/C_1Q_85
      // 1dc: dup
      // 1dd: invokespecial me/rerere/matrix/C__/C_1Q_85.<init> ()V
      // 1e0: checkcast me/rerere/matrix/_/e
      // 1e3: goto 1ee
      // 1e6: new me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException
      // 1e9: dup
      // 1ea: invokespecial me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException.<init> ()V
      // 1ed: athrow
      // 1ee: invokevirtual me/rerere/matrix/_/nm.m_6_3223 (Lme/rerere/matrix/_/e;)V
      // 1f1: bipush 5
      // 1f2: anewarray 44
      // 1f5: astore 5
      // 1f7: aload 5
      // 1f9: bipush 0
      // 1fa: getstatic me/rerere/matrix/_/w.weight Lme/rerere/matrix/_/w;
      // 1fd: aastore
      // 1fe: aload 5
      // 200: bipush 1
      // 201: getstatic me/rerere/matrix/_/w.duration Lme/rerere/matrix/_/w;
      // 204: aastore
      // 205: aload 5
      // 207: bipush 2
      // 208: getstatic me/rerere/matrix/_/w.salt Lme/rerere/matrix/_/w;
      // 20b: aastore
      // 20c: aload 5
      // 20e: bipush 3
      // 20f: getstatic me/rerere/matrix/_/w.offset Lme/rerere/matrix/_/w;
      // 212: aastore
      // 213: aload 5
      // 215: bipush 4
      // 216: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 219: aastore
      // 21a: iload 4
      // 21c: lload 2
      // 21d: lconst_0
      // 21e: lcmp
      // 21f: iflt 230
      // 222: ifne 273
      // 225: aload 5
      // 227: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 22a: invokevirtual me/rerere/matrix/_/q.h ()Lme/rerere/matrix/_/w;
      // 22d: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/ArraysKt.contains ([Ljava/lang/Object;Ljava/lang/Object;)Z
      // 230: ifeq 28c
      // 233: goto 23a
      // 236: invokestatic me/rerere/matrix/_/nm.a (Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;)Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;
      // 239: athrow
      // 23a: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 23d: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 240: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 243: sipush 13417
      // 246: ldc2_w 8413931044771096245
      // 249: lload 2
      // 24a: lxor
      // 24b: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/nm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 253: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 256: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 259: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 25c: sipush 18360
      // 25f: ldc2_w 448038950452401510
      // 262: lload 2
      // 263: lxor
      // 264: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/nm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 26c: goto 273
      // 26f: invokestatic me/rerere/matrix/_/nm.a (Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;)Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;
      // 272: athrow
      // 273: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 276: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 279: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 27c: sipush 2588
      // 27f: ldc2_w 1319070368983177409
      // 282: lload 2
      // 283: lxor
      // 284: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/nm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 28c: return
      // try (14 -> 27): 27 me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException
      // try (142 -> 173): 174 me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException
      // try (168 -> 194): 195 me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException
   }

   @NotNull
   public final e h() {
      long var1 = a ^ 59401890061548L;

      try {
         if (this.fd_6_1591 != null) {
            return this.fd_6_1591;
         }
      } catch (NoWhenBranchMatchedException var3) {
         throw a(var3);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a(30251, 4445410638243217050L ^ var1));
      return null;
   }

   public static void m_6_3225(boolean var0) {
      fd_2_1592 = var0;
   }

   public static boolean m_6_3226() {
      return fd_2_1592;
   }

   public static boolean m_2_3227() {
      boolean var0 = m_6_3226();

      try {
         return !var0;
      } catch (NoWhenBranchMatchedException var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 102283805022814L;
      m_6_3225(true);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "¿f#õ\u0013J°nçE¦(¥\bU·E\bÆ\u0011µÔ« Aã\u0087iP\u0094£\u0019wN\u0094³\u0096ÅÖÒU}¢yÊÐ¢¸$uD\u0089ý\u0015{Á±0NÒ\u0010wÆæ'©ëê<ÐðIÐÍ\"¹À.Æ8é\t\f#tÀ\u001bìïÍy¹\u008e\u0012'zSNâe\u0016=\u0005ôÁ\ne\u0086\u0097Ðæ6\u0000]ÿL#K\u0013äPßÝ\bÁÏaGg¡\u001dæã§¬¸¶ÕÄ´¬4\u0092\u0083Oè_\u0015Ù\u008aÞ\u0094\u008cÉ³\u0085è\u0007h_Õ#ÎUÏ*´Ü\u009f}u@\u0003ÍÆ|·Å9\u008b\u00ad 3\nâxÌ\u001dD\u0090F¢\u001eÅ\u0014|PÒß]÷";
      int var8 = "¿f#õ\u0013J°nçE¦(¥\bU·E\bÆ\u0011µÔ« Aã\u0087iP\u0094£\u0019wN\u0094³\u0096ÅÖÒU}¢yÊÐ¢¸$uD\u0089ý\u0015{Á±0NÒ\u0010wÆæ'©ëê<ÐðIÐÍ\"¹À.Æ8é\t\f#tÀ\u001bìïÍy¹\u008e\u0012'zSNâe\u0016=\u0005ôÁ\ne\u0086\u0097Ðæ6\u0000]ÿL#K\u0013äPßÝ\bÁÏaGg¡\u001dæã§¬¸¶ÕÄ´¬4\u0092\u0083Oè_\u0015Ù\u008aÞ\u0094\u008cÉ³\u0085è\u0007h_Õ#ÎUÏ*´Ü\u009f}u@\u0003ÍÆ|·Å9\u008b\u00ad 3\nâxÌ\u001dD\u0090F¢\u001eÅ\u0014|PÒß]÷"
         .length();
      char var5 = 'x';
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
                     c = new String[4];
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

                  var6 = "*Á\u000eüP\f\u008b\u008e\u001dÅ\u0005Ç®òóÎ±\u0013+ûÆ6Ñ\u0096\u0094ÁdPl7ÇVg\u009d\u0083ë\u0080Ó\u0004ãD¯®\u0090¾Mê\u000f²LÝ\u009c\u009e\u001dÁ¶Ñ\u0000\u001f\u007f\u0084\u0001øºÝAp¹ýö¢ål\rúZôîE\u0087Ñ\u001au\u000fÑ\u0093\u000eà\u001569§¯9U`o/\u0088äÆ\u0016\u0094T\u0010\u0086e\u0096Ç\u0016\u000eÄ:\u0085\u000b¨\u001cS\u0098\u0082Î";
                  var8 = "*Á\u000eüP\f\u008b\u008e\u001dÅ\u0005Ç®òóÎ±\u0013+ûÆ6Ñ\u0096\u0094ÁdPl7ÇVg\u009d\u0083ë\u0080Ó\u0004ãD¯®\u0090¾Mê\u000f²LÝ\u009c\u009e\u001dÁ¶Ñ\u0000\u001f\u007f\u0084\u0001øºÝAp¹ýö¢ål\rúZôîE\u0087Ñ\u001au\u000fÑ\u0093\u000eà\u001569§¯9U`o/\u0088äÆ\u0016\u0094T\u0010\u0086e\u0096Ç\u0016\u000eÄ:\u0085\u000b¨\u001cS\u0098\u0082Î"
                     .length();
                  var5 = 'h';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8229;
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
            throw new RuntimeException("me/rerere/matrix/_/nm", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/nm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
