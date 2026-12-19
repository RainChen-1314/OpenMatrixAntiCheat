package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.objectweb.asm.ClassVisitor;
import me.rerere.matrix.thirdparty.org.objectweb.asm.MethodVisitor;

public final class C_1X_91 extends ClassVisitor {
   private static final long a = aq.a(7448116681027248472L, -5809423071324738099L, MethodHandles.lookup().lookupClass()).a(203910410854467L);
   private static final long b;

   public MethodVisitor visitMethod(int param1, String param2, String param3, String param4, String[] param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_1X_91.a J
      // 03: ldc2_w 49093376987057
      // 06: lxor
      // 07: lstore 6
      // 09: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0c: istore 8
      // 0e: aload 2
      // 0f: aload 0
      // 10: getfield me/rerere/matrix/C__/C_1X_91.fd_6_277 Ljava/lang/reflect/Method;
      // 13: invokevirtual java/lang/reflect/Method.getName ()Ljava/lang/String;
      // 16: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 19: iload 8
      // 1b: ifeq 3a
      // 1e: ifeq 5d
      // 21: goto 28
      // 24: invokestatic me/rerere/matrix/C__/C_1X_91.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 27: athrow
      // 28: aload 3
      // 29: aload 0
      // 2a: getfield me/rerere/matrix/C__/C_1X_91.fd_6_277 Ljava/lang/reflect/Method;
      // 2d: invokestatic me/rerere/matrix/thirdparty/org/objectweb/asm/Type.getMethodDescriptor (Ljava/lang/reflect/Method;)Ljava/lang/String;
      // 30: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 33: goto 3a
      // 36: invokestatic me/rerere/matrix/C__/C_1X_91.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 39: athrow
      // 3a: iload 8
      // 3c: ifeq 4a
      // 3f: ifeq 5d
      // 42: goto 49
      // 45: invokestatic me/rerere/matrix/C__/C_1X_91.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 48: athrow
      // 49: iload 1
      // 4a: aload 0
      // 4b: getfield me/rerere/matrix/C__/C_1X_91.fd_6_277 Ljava/lang/reflect/Method;
      // 4e: invokevirtual java/lang/reflect/Method.getModifiers ()I
      // 51: if_icmpne 5d
      // 54: aload 0
      // 55: getfield me/rerere/matrix/C__/C_1X_91.fd_2_278 Lme/rerere/matrix/thirdparty/org/objectweb/asm/MethodVisitor;
      // 58: areturn
      // 59: invokestatic me/rerere/matrix/C__/C_1X_91.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5c: athrow
      // 5d: aconst_null
      // 5e: areturn
      // try (6 -> 14): 15 me/rerere/matrix/_/ls
      // try (13 -> 22): 23 me/rerere/matrix/_/ls
      // try (25 -> 28): 29 me/rerere/matrix/_/ls
      // try (32 -> 39): 39 me/rerere/matrix/_/ls
   }

   public C_1X_91(Method var1, MethodVisitor var2) {
      long var3 = a ^ 128712782012834L;
      this.fd_6_277 = var1;
      this.fd_2_278 = var2;
      super((int)b);
   }

   static {
      long var0 = a ^ 100895967306190L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 270894983806921493L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
