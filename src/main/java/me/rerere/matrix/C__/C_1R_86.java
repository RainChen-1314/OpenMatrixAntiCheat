package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.coroutines.Continuation;
import me.rerere.matrix.thirdparty.kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function2;
import me.rerere.matrix.thirdparty.kotlin.ranges.ClosedRange;
import me.rerere.matrix.thirdparty.kotlin.sequences.SequenceScope;

public final class C_1R_86 extends RestrictedSuspendLambda implements Function2 {
   public double fd_0_259;
   public int fd_5_261;
   private static int[] fd_2_264;
   private static final long a = aq.a(-657766928720937662L, 4582984618010360619L, MethodHandles.lookup().lookupClass()).a(243092440342904L);
   private static final String b;
   private static final long c;

   public final Continuation create(Object var1, Continuation var2) {
      C_1R_86 var3 = new C_1R_86(this.fd_6_260, this.fd_1_263, var2);
      var3.fd_4_262 = var1;
      return (Continuation)var3;
   }

   public C_1R_86(ClosedRange var1, double var2, Continuation var4) {
      super(2, var4);
      this.fd_6_260 = var1;
      this.fd_1_263 = var2;
   }

   public final Object m_6_803(Object[] var1) {
      SequenceScope var3 = (SequenceScope)var1[0];
      Continuation var2 = (Continuation)var1[1];
      return ((C_1R_86)this.create(var3, var2)).invokeSuspend(Unit.INSTANCE);
   }

   public final Object invokeSuspend(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_1R_86.a J
      // 03: ldc2_w 77596746656772
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: invokestatic me/rerere/matrix/thirdparty/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 10: astore 8
      // 12: aload 0
      // 13: iload 4
      // 15: ifne 43
      // 18: getfield me/rerere/matrix/C__/C_1R_86.fd_5_261 I
      // 1b: tableswitch 184 0 1 25 145
      // 30: invokestatic me/rerere/matrix/C__/C_1R_86.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 33: athrow
      // 34: aload 1
      // 35: invokestatic me/rerere/matrix/thirdparty/kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 38: aload 0
      // 39: getfield me/rerere/matrix/C__/C_1R_86.fd_4_262 Ljava/lang/Object;
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/C__/C_1R_86.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 42: athrow
      // 43: checkcast me/rerere/matrix/thirdparty/kotlin/sequences/SequenceScope
      // 46: astore 5
      // 48: aload 0
      // 49: getfield me/rerere/matrix/C__/C_1R_86.fd_6_260 Lme/rerere/matrix/thirdparty/kotlin/ranges/ClosedRange;
      // 4c: invokeinterface me/rerere/matrix/thirdparty/kotlin/ranges/ClosedRange.getStart ()Ljava/lang/Comparable; 1
      // 51: checkcast java/lang/Number
      // 54: invokevirtual java/lang/Number.doubleValue ()D
      // 57: dstore 6
      // 59: dload 6
      // 5b: aload 0
      // 5c: getfield me/rerere/matrix/C__/C_1R_86.fd_6_260 Lme/rerere/matrix/thirdparty/kotlin/ranges/ClosedRange;
      // 5f: invokeinterface me/rerere/matrix/thirdparty/kotlin/ranges/ClosedRange.getEndInclusive ()Ljava/lang/Comparable; 1
      // 64: checkcast java/lang/Number
      // 67: invokevirtual java/lang/Number.doubleValue ()D
      // 6a: dcmpg
      // 6b: ifgt cf
      // 6e: aload 5
      // 70: dload 6
      // 72: invokestatic me/rerere/matrix/thirdparty/kotlin/coroutines/jvm/internal/Boxing.boxDouble (D)Ljava/lang/Double;
      // 75: aload 0
      // 76: checkcast me/rerere/matrix/thirdparty/kotlin/coroutines/Continuation
      // 79: aload 0
      // 7a: aload 5
      // 7c: putfield me/rerere/matrix/C__/C_1R_86.fd_4_262 Ljava/lang/Object;
      // 7f: aload 0
      // 80: dload 6
      // 82: putfield me/rerere/matrix/C__/C_1R_86.fd_0_259 D
      // 85: aload 0
      // 86: getstatic me/rerere/matrix/C__/C_1R_86.c J
      // 89: l2i
      // 8a: putfield me/rerere/matrix/C__/C_1R_86.fd_5_261 I
      // 8d: invokevirtual me/rerere/matrix/thirdparty/kotlin/sequences/SequenceScope.yield (Ljava/lang/Object;Lme/rerere/matrix/thirdparty/kotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 90: dup
      // 91: iload 4
      // 93: ifne ab
      // 96: aload 8
      // 98: if_acmpne c0
      // 9b: goto a2
      // 9e: invokestatic me/rerere/matrix/C__/C_1R_86.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a1: athrow
      // a2: aload 8
      // a4: goto ab
      // a7: invokestatic me/rerere/matrix/C__/C_1R_86.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // aa: athrow
      // ab: areturn
      // ac: aload 0
      // ad: getfield me/rerere/matrix/C__/C_1R_86.fd_0_259 D
      // b0: dstore 6
      // b2: aload 0
      // b3: getfield me/rerere/matrix/C__/C_1R_86.fd_4_262 Ljava/lang/Object;
      // b6: checkcast me/rerere/matrix/thirdparty/kotlin/sequences/SequenceScope
      // b9: astore 5
      // bb: aload 1
      // bc: invokestatic me/rerere/matrix/thirdparty/kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // bf: aload 1
      // c0: pop
      // c1: dload 6
      // c3: aload 0
      // c4: getfield me/rerere/matrix/C__/C_1R_86.fd_1_263 D
      // c7: dadd
      // c8: dstore 6
      // ca: iload 4
      // cc: ifeq 59
      // cf: getstatic me/rerere/matrix/thirdparty/kotlin/Unit.INSTANCE Lme/rerere/matrix/thirdparty/kotlin/Unit;
      // d2: areturn
      // d3: new java/lang/IllegalStateException
      // d6: dup
      // d7: getstatic me/rerere/matrix/C__/C_1R_86.b Ljava/lang/String;
      // da: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // dd: athrow
      // try (8 -> 13): 13 java/lang/IllegalStateException
      // try (11 -> 19): 20 java/lang/IllegalStateException
      // try (38 -> 59): 60 java/lang/IllegalStateException
      // try (57 -> 63): 64 java/lang/IllegalStateException
   }

   public static void m_6_804(int[] var0) {
      fd_2_264 = var0;
   }

   public static int[] m_6_805() {
      return fd_2_264;
   }

   static {
      int[] var10000 = new int[1];
      long var5 = a ^ 129922107987752L;
      m_6_804(var10000);
      Cipher var7;
      Cipher var10 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("Ù\u001cS$»Ç\u0099\u00969ûL÷\u009dÚYÀ\u0011¤âlÒ\u009f lÜ·£<¥\u001f4\u00075Tò_|ølËácqi\u0091±}{".getBytes("ISO-8859-1"));
      String var13 = a(var9).intern();
      byte var10001 = -1;
      b = var13;
      Cipher var0;
      Cipher var11 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var11.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 371585407883763109L;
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
      long var15 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var15;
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
}
