package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_05_6 {
   @NotNull
   private final Queue fd_2_41;
   private final int fd_6_42;
   private final int fd_0_43;
   private static final long a = aq.a(4214182940678711054L, 517185138717654108L, MethodHandles.lookup().lookupClass()).a(88387974363605L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;

   public final int m_6_R0(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic me/rerere/matrix/C__/C_05_6.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 125198644609887
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1e: istore 6
      // 20: aload 0
      // 21: getfield me/rerere/matrix/C__/C_05_6.fd_2_41 Ljava/util/Queue;
      // 24: iload 6
      // 26: ifeq 5b
      // 29: invokeinterface java/util/Queue.isEmpty ()Z 1
      // 2e: ifeq 52
      // 31: goto 38
      // 34: invokestatic me/rerere/matrix/C__/C_05_6.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 37: athrow
      // 38: aload 0
      // 39: lload 4
      // 3b: bipush 1
      // 3c: anewarray 4
      // 3f: dup_x2
      // 40: dup_x2
      // 41: pop
      // 42: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45: bipush 0
      // 46: swap
      // 47: aastore
      // 48: invokespecial me/rerere/matrix/C__/C_05_6.m_6_R1 ([Ljava/lang/Object;)V
      // 4b: goto 52
      // 4e: invokestatic me/rerere/matrix/C__/C_05_6.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 51: athrow
      // 52: aload 0
      // 53: getfield me/rerere/matrix/C__/C_05_6.fd_2_41 Ljava/util/Queue;
      // 56: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 5b: checkcast java/lang/Integer
      // 5e: dup
      // 5f: ifnull 6c
      // 62: invokevirtual java/lang/Integer.intValue ()I
      // 65: goto 7b
      // 68: invokestatic me/rerere/matrix/C__/C_05_6.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 6b: athrow
      // 6c: pop
      // 6d: new java/lang/IllegalStateException
      // 70: dup
      // 71: getstatic me/rerere/matrix/C__/C_05_6.b Ljava/lang/String;
      // 74: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 77: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 7a: athrow
      // 7b: ireturn
      // try (20 -> 26): 27 java/lang/IllegalStateException
      // try (24 -> 41): 42 java/lang/IllegalStateException
      // try (47 -> 52): 52 java/lang/IllegalStateException
   }

   public final int m_2_150(Object[] var1) {
      return this.fd_2_41.size();
   }

   public C_05_6() {
      long var1 = a ^ 72389084939665L;
      long var3 = var1 ^ 116264403233275L;
      super();
      this.fd_2_41 = new ConcurrentLinkedQueue();
      this.fd_6_42 = a(31456, 711912428194688437L ^ var1);
      this.fd_0_43 = a(31899, 6986960942797646799L ^ var1);
      this.m_6_R1(new Object[]{var3});
   }

   static {
      long var11 = a ^ 84110790529646L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal(
         "Èâ¨\u0015<\u0015gÎë$708ÜÇ\u0098ADê¼_q¬:Õ/¾L*cG\u0018Z\u0085ÏòÅä]\u0001\r\u0012È\u0094éÁó÷\u008aRîT{J_³Ã«Pv\u0090ö\u0014\u007fbg\u0085¿µõ\u001c\u0002\u001e¸\u0001\u0085ÿ\r\r5ä°\u0088\u009e\u000e/Sæ\u0015\u0005\u000196\u008eÂª\"ÕZÍ$\u0000þ;"
            .getBytes("ISO-8859-1")
      );
      String var19 = a(var15).intern();
      int var10001 = -1;
      b = var19;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "üçðî\u001f\u0087FÓ¦îL#8\u001aÁ\u001b";
      int var5 = "üçðî\u001f\u0087FÓ¦îL#8\u001aÁ\u001b".length();
      byte var2 = 0;

      do {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte[] var10 = var0.doFinal(
            new byte[]{
               (byte)(var8 >>> 56),
               (byte)(var8 >>> 48),
               (byte)(var8 >>> 40),
               (byte)(var8 >>> 32),
               (byte)(var8 >>> 24),
               (byte)(var8 >>> 16),
               (byte)(var8 >>> 8),
               (byte)var8
            }
         );
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new Integer[2];
   }

   private static IllegalStateException a(IllegalStateException var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 210;
      if (d[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = c[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/05", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         d[var3] = var15;
      }

      return d[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/05" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
