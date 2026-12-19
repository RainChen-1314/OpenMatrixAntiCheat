package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class C_27_121 extends C_2n_164 {
   private static int fd_4_387;
   private static final long a = aq.a(4424883008541618799L, 1233703875219859243L, MethodHandles.lookup().lookupClass()).a(230836959228884L);

   public C_27_121(Function1 var1) {
      this.fd_0_386 = var1;
   }

   public boolean m_2_1111(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Class
      // 11: astore 2
      // 12: pop
      // 13: getstatic me/rerere/matrix/C__/C_27_121.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 92022901629913
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: aload 2
      // 23: invokevirtual java/lang/Class.getDeclaredMethods ()[Ljava/lang/reflect/Method;
      // 26: astore 8
      // 28: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 2b: aload 0
      // 2c: getfield me/rerere/matrix/C__/C_27_121.fd_0_386 Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1;
      // 2f: astore 9
      // 31: istore 7
      // 33: bipush 0
      // 34: istore 10
      // 36: bipush 0
      // 37: istore 11
      // 39: aload 8
      // 3b: arraylength
      // 3c: istore 12
      // 3e: iload 11
      // 40: iload 12
      // 42: if_icmpge a0
      // 45: aload 8
      // 47: iload 11
      // 49: aaload
      // 4a: astore 13
      // 4c: aload 13
      // 4e: astore 14
      // 50: bipush 0
      // 51: istore 15
      // 53: new me/rerere/matrix/C__/C_2f_156
      // 56: dup
      // 57: invokespecial me/rerere/matrix/C__/C_2f_156.<init> ()V
      // 5a: astore 16
      // 5c: aload 9
      // 5e: aload 16
      // 60: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 65: pop
      // 66: iload 7
      // 68: lload 3
      // 69: lconst_0
      // 6a: lcmp
      // 6b: ifle 9d
      // 6e: ifne 9b
      // 71: aload 16
      // 73: lload 5
      // 75: aload 14
      // 77: invokevirtual me/rerere/matrix/C__/C_2f_156.m_6_1423 (JLjava/lang/reflect/Method;)Z
      // 7a: iload 7
      // 7c: ifne a1
      // 7f: goto 86
      // 82: invokestatic me/rerere/matrix/C__/C_27_121.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 85: athrow
      // 86: ifeq 98
      // 89: goto 90
      // 8c: invokestatic me/rerere/matrix/C__/C_27_121.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8f: athrow
      // 90: bipush 1
      // 91: goto a1
      // 94: invokestatic me/rerere/matrix/C__/C_27_121.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 97: athrow
      // 98: iinc 11 1
      // 9b: iload 7
      // 9d: ifeq 3e
      // a0: bipush 0
      // a1: ireturn
      // try (53 -> 69): 70 me/rerere/matrix/_/ls
      // try (63 -> 73): 74 me/rerere/matrix/_/ls
      // try (72 -> 78): 78 me/rerere/matrix/_/ls
   }

   public static void m_6_1112(int var0) {
      fd_4_387 = var0;
   }

   public static int m_6_1113() {
      return fd_4_387;
   }

   public static int m_2_1114() {
      int var0 = m_6_1113();

      try {
         return var0 == 0 ? 121 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (m_2_1114() == 0) {
         m_6_1112(69);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
