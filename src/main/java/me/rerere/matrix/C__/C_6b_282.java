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
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.okhttp3.Call;
import me.rerere.matrix.thirdparty.okhttp3.Callback;
import me.rerere.matrix.thirdparty.okhttp3.Response;

public final class C_6b_282 implements Callback {
   private static final long a = aq.a(-1258701123991864035L, -8772952923725184534L, MethodHandles.lookup().lookupClass()).a(11636311191446L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public void onFailure(Call var1, IOException var2) {
      var2.printStackTrace();
   }

   public void onResponse(Call param1, Response param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_6b_282.a J
      // 03: ldc2_w 119935376513188
      // 06: lxor
      // 07: lstore 3
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 5
      // 0d: nop
      // 0e: aload 2
      // 0f: iload 5
      // 11: ifeq 3e
      // 14: invokevirtual me/rerere/matrix/thirdparty/okhttp3/Response.isSuccessful ()Z
      // 17: ifne 3a
      // 1a: goto 21
      // 1d: invokestatic me/rerere/matrix/C__/C_6b_282.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 20: athrow
      // 21: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 24: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 27: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 2a: aload 2
      // 2b: invokedynamic get (Lme/rerere/matrix/thirdparty/okhttp3/Response;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, me/rerere/matrix/C__/C_6b_282.m_6_2287 (Lme/rerere/matrix/thirdparty/okhttp3/Response;)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 30: invokevirtual java/util/logging/Logger.warning (Ljava/util/function/Supplier;)V
      // 33: goto 3a
      // 36: invokestatic me/rerere/matrix/C__/C_6b_282.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 39: athrow
      // 3a: aload 2
      // 3b: checkcast java/io/Closeable
      // 3e: invokestatic me/rerere/matrix/thirdparty/okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 41: goto 50
      // 44: astore 6
      // 46: aload 2
      // 47: checkcast java/io/Closeable
      // 4a: invokestatic me/rerere/matrix/thirdparty/okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 4d: aload 6
      // 4f: athrow
      // 50: return
      // try (10 -> 21): 22 me/rerere/matrix/_/ls
      // try (6 -> 12): 13 me/rerere/matrix/_/ls
      // try (6 -> 24): 28 null
      // try (28 -> 29): 28 null
   }

   static {
      long var0 = a ^ 30449448742070L;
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
      String var6 = "\u001dÎÓ¢\u0097äÙU\u0090\u0006WÏþÞ¤,WM\u000ffà¯\u000e\u0091\u0096°í\u0093à1¾Zl\u0013\u008c?ÿ\u009d\u001b½8n\u0000f\rk\u007fÒHÓ\\p°)\u0081\"k>T\u008a»<Æj ïôé¦¿mz\u008dg\u0007\u0085Ps\u0015bêiúAgaE¢Õ?á\u0001\u00adÞ\u009b¢ý";
      int var8 = "\u001dÎÓ¢\u0097äÙU\u0090\u0006WÏþÞ¤,WM\u000ffà¯\u000e\u0091\u0096°í\u0093à1¾Zl\u0013\u008c?ÿ\u009d\u001b½8n\u0000f\rk\u007fÒHÓ\\p°)\u0081\"k>T\u008a»<Æj ïôé¦¿mz\u008dg\u0007\u0085Ps\u0015bêiúAgaE¢Õ?á\u0001\u00adÞ\u009b¢ý"
         .length();
      char var5 = '@';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static ls a(ls var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 960;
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
            throw new RuntimeException("me/rerere/matrix/_/6b", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6b" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
