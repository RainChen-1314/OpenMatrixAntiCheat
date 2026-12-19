package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_21_115;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class qc {
   private static boolean fd_6_1618;
   private static final long a = aq.a(252038090550552167L, -4410780542702280795L, MethodHandles.lookup().lookupClass()).a(17770154244330L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   @NotNull
   public static final MethodHandle m_6_3316(@NotNull Constructor var0) {
      return MethodHandles.lookup().unreflectConstructor(var0);
   }

   public static final Object m_6_3317(@NotNull Class param0, long param1, @NotNull String... param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/qc.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w 116381752015196
      // 0b: lxor
      // 0c: lstore 4
      // 0e: pop2
      // 0f: aload 0
      // 10: invokevirtual java/lang/Class.getDeclaredFields ()[Ljava/lang/reflect/Field;
      // 13: astore 7
      // 15: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 18: aload 7
      // 1a: astore 9
      // 1c: bipush 0
      // 1d: istore 10
      // 1f: aload 9
      // 21: arraylength
      // 22: istore 11
      // 24: istore 6
      // 26: iload 10
      // 28: iload 11
      // 2a: if_icmpge 6f
      // 2d: aload 9
      // 2f: iload 10
      // 31: aaload
      // 32: astore 12
      // 34: aload 12
      // 36: iload 6
      // 38: ifeq 70
      // 3b: astore 13
      // 3d: bipush 0
      // 3e: istore 14
      // 40: iload 6
      // 42: lload 1
      // 43: lconst_0
      // 44: lcmp
      // 45: ifle 6c
      // 48: ifeq 6a
      // 4b: aload 3
      // 4c: aload 13
      // 4e: invokevirtual java/lang/reflect/Field.getName ()Ljava/lang/String;
      // 51: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/ArraysKt.contains ([Ljava/lang/Object;Ljava/lang/Object;)Z
      // 54: ifeq 67
      // 57: goto 5e
      // 5a: invokestatic me/rerere/matrix/_/qc.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 5d: athrow
      // 5e: aload 12
      // 60: goto 70
      // 63: invokestatic me/rerere/matrix/_/qc.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 66: athrow
      // 67: iinc 10 1
      // 6a: iload 6
      // 6c: ifne 26
      // 6f: aconst_null
      // 70: astore 8
      // 72: iload 6
      // 74: ifeq 90
      // 77: aload 8
      // 79: dup
      // 7a: ifnull 8f
      // 7d: goto 84
      // 80: invokestatic me/rerere/matrix/_/qc.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 83: athrow
      // 84: aconst_null
      // 85: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 88: goto 91
      // 8b: invokestatic me/rerere/matrix/_/qc.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 8e: athrow
      // 8f: pop
      // 90: aconst_null
      // 91: dup
      // 92: ifnonnull df
      // 95: pop
      // 96: bipush 0
      // 97: istore 9
      // 99: aload 3
      // 9a: sipush 21234
      // 9d: ldc2_w 6224705124861867578
      // a0: lload 1
      // a1: lxor
      // a2: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/qc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: checkcast java/lang/CharSequence
      // aa: aconst_null
      // ab: aconst_null
      // ac: bipush 0
      // ad: aconst_null
      // ae: aconst_null
      // af: getstatic me/rerere/matrix/_/qc.e J
      // b2: l2i
      // b3: aconst_null
      // b4: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/ArraysKt.joinToString$default ([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
      // b7: lload 4
      // b9: dup2_x1
      // ba: pop2
      // bb: bipush 2
      // bc: anewarray 4
      // bf: dup_x1
      // c0: swap
      // c1: bipush 1
      // c2: swap
      // c3: aastore
      // c4: dup_x2
      // c5: dup_x2
      // c6: pop
      // c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ca: bipush 0
      // cb: swap
      // cc: aastore
      // cd: invokestatic me/rerere/matrix/_/qc.m_6_3321 ([Ljava/lang/Object;)Ljava/lang/String;
      // d0: astore 9
      // d2: new java/lang/IllegalStateException
      // d5: dup
      // d6: aload 9
      // d8: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // db: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // de: athrow
      // df: areturn
      // try (35 -> 46): 47 java/lang/IllegalStateException
      // try (41 -> 51): 51 java/lang/IllegalStateException
      // try (58 -> 63): 64 java/lang/IllegalStateException
      // try (60 -> 69): 69 java/lang/IllegalStateException
   }

   @NotNull
   public static final MethodHandle m_6_3318(long param0, @NotNull Field param2, byte param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 0
      // 01: bipush 8
      // 03: lshl
      // 04: iload 3
      // 05: i2l
      // 06: bipush 56
      // 08: lshl
      // 09: bipush 56
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic me/rerere/matrix/_/qc.a J
      // 10: lxor
      // 11: lstore 4
      // 13: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 16: istore 6
      // 18: aload 2
      // 19: iload 6
      // 1b: ifne 33
      // 1e: invokevirtual java/lang/reflect/Field.isAccessible ()Z
      // 21: ifne 37
      // 24: goto 2b
      // 27: invokestatic me/rerere/matrix/_/qc.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2a: athrow
      // 2b: aload 2
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/_/qc.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 32: athrow
      // 33: bipush 1
      // 34: invokevirtual java/lang/reflect/Field.setAccessible (Z)V
      // 37: invokestatic java/lang/invoke/MethodHandles.lookup ()Ljava/lang/invoke/MethodHandles$Lookup;
      // 3a: aload 2
      // 3b: invokevirtual java/lang/invoke/MethodHandles$Lookup.unreflectGetter (Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;
      // 3e: areturn
      // try (15 -> 20): 21 java/lang/IllegalStateException
      // try (18 -> 24): 25 java/lang/IllegalStateException
   }

   @NotNull
   public static final Class m_6_3319(@NotNull String var0, @NotNull String var1, long var2) {
      var2 = a ^ var2;
      long var4 = var2 ^ 61409883584785L;
      return Class.forName(a_.a(C_21_115.m_6_985(var0, var1, var4)));
   }

   @NotNull
   public static final Class m_6_3320(@NotNull String var0) {
      return Class.forName(a_.a(C_21_115.m_4_981(var0)));
   }

   @NotNull
   public static final MethodHandle h(@NotNull Method param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/qc.a J
      // 03: ldc2_w 118930549342052
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 3
      // 0c: aload 0
      // 0d: iload 3
      // 0e: ifeq 26
      // 11: invokevirtual java/lang/reflect/Method.isAccessible ()Z
      // 14: ifne 2a
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/_/qc.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1d: athrow
      // 1e: aload 0
      // 1f: goto 26
      // 22: invokestatic me/rerere/matrix/_/qc.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 25: athrow
      // 26: bipush 1
      // 27: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 2a: invokestatic java/lang/invoke/MethodHandles.lookup ()Ljava/lang/invoke/MethodHandles$Lookup;
      // 2d: aload 0
      // 2e: invokevirtual java/lang/invoke/MethodHandles$Lookup.unreflect (Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;
      // 31: areturn
      // try (6 -> 11): 12 java/lang/IllegalStateException
      // try (9 -> 15): 16 java/lang/IllegalStateException
   }

   @NotNull
   public static final Class m_2_3322(long var0, @NotNull String var2) {
      var0 = a ^ var0;
      long var3 = (var0 ^ 86286884475761L) >>> 8;
      int var5 = (int)((var0 ^ 86286884475761L) << 56 >>> 56);
      return Class.forName(a_.a(C_21_115.m_6_983(var2, var3, (byte)var5)));
   }

   public static void m_6_3323(boolean var0) {
      fd_6_1618 = var0;
   }

   public static boolean m_2_3324() {
      return fd_6_1618;
   }

   public static boolean m_6_3325() {
      boolean var0 = m_2_3324();

      try {
         return !var0;
      } catch (IllegalStateException var1) {
         throw a(var1);
      }
   }

   static {
      long var5 = a ^ 1189702790576L;
      m_6_3323(false);
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[2];
      int var12 = 0;
      String var11 = "ß®X¯¹\u0090jg ÿ\u00803ÐdÃßH\u0010\u0096lè\u0002p\u007fCÐÄìX[\u00ad~Iv\u0018 \u0088\u0006Ý§å^;\u009d¡o´/)O\u000b\u0082U\u000fÞ\"¢·¤\u008c§OL\u0097ìÝ¦~nï6\u001dé\u008e\u0080è8\u0099/\u0082\u0089zR\beVÝI\u0016";
      int var13 = "ß®X¯¹\u0090jg ÿ\u00803ÐdÃßH\u0010\u0096lè\u0002p\u007fCÐÄìX[\u00ad~Iv\u0018 \u0088\u0006Ý§å^;\u009d¡o´/)O\u000b\u0082U\u000fÞ\"¢·¤\u008c§OL\u0097ìÝ¦~nï6\u001dé\u008e\u0080è8\u0099/\u0082\u0089zR\beVÝI\u0016"
         .length();
      char var10 = 16;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new String[2];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -3762997879345500212L;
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
            long var23 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            e = var23;
            return;
         }

         var10 = var11.charAt(var9);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20454;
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
            throw new RuntimeException("me/rerere/matrix/_/qc", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/qc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
