package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class C_2V_145 extends C_2n_164 {
   private static final long a = aq.a(-2036303535530568457L, 5928792448422943069L, MethodHandles.lookup().lookupClass()).a(237673568426821L);

   public boolean m_2_1277(Object[] param1) {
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
      // 0e: checkcast java/lang/reflect/Method
      // 11: astore 2
      // 12: pop
      // 13: getstatic me/rerere/matrix/C__/C_2V_145.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 54702866742874
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: aload 0
      // 23: getfield me/rerere/matrix/C__/C_2V_145.fd_0_485 [Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1;
      // 26: astore 8
      // 28: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 2b: bipush 0
      // 2c: istore 9
      // 2e: istore 7
      // 30: bipush 0
      // 31: istore 10
      // 33: aload 8
      // 35: arraylength
      // 36: istore 11
      // 38: iload 10
      // 3a: iload 11
      // 3c: if_icmpge 99
      // 3f: aload 8
      // 41: iload 10
      // 43: aaload
      // 44: astore 12
      // 46: aload 12
      // 48: astore 13
      // 4a: bipush 0
      // 4b: istore 14
      // 4d: new me/rerere/matrix/C__/C_2f_156
      // 50: dup
      // 51: invokespecial me/rerere/matrix/C__/C_2f_156.<init> ()V
      // 54: astore 15
      // 56: aload 13
      // 58: aload 15
      // 5a: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 5f: pop
      // 60: iload 7
      // 62: lload 3
      // 63: lconst_0
      // 64: lcmp
      // 65: ifle 96
      // 68: ifne 94
      // 6b: aload 15
      // 6d: lload 5
      // 6f: aload 2
      // 70: invokevirtual me/rerere/matrix/C__/C_2f_156.m_6_1423 (JLjava/lang/reflect/Method;)Z
      // 73: iload 7
      // 75: ifne 9a
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/C__/C_2V_145.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7e: athrow
      // 7f: ifeq 91
      // 82: goto 89
      // 85: invokestatic me/rerere/matrix/C__/C_2V_145.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 88: athrow
      // 89: bipush 1
      // 8a: goto 9a
      // 8d: invokestatic me/rerere/matrix/C__/C_2V_145.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 90: athrow
      // 91: iinc 10 1
      // 94: iload 7
      // 96: ifeq 38
      // 99: bipush 0
      // 9a: ireturn
      // try (50 -> 66): 67 me/rerere/matrix/_/ls
      // try (60 -> 70): 71 me/rerere/matrix/_/ls
      // try (69 -> 75): 75 me/rerere/matrix/_/ls
   }

   public C_2V_145(Function1[] var1) {
      this.fd_0_485 = var1;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
