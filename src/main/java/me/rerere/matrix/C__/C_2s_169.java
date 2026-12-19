package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;

public final class C_2s_169 extends C_2n_164 {
   private static final long a = aq.a(-4487832748343137928L, 4484629188444949493L, MethodHandles.lookup().lookupClass()).a(169104430761527L);

   public boolean m_2_1540(Object[] param1) {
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
      // 04: checkcast java/lang/reflect/Field
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic me/rerere/matrix/C__/C_2s_169.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1d: istore 5
      // 1f: aload 4
      // 21: invokevirtual java/lang/reflect/Field.getModifiers ()I
      // 24: aload 0
      // 25: getfield me/rerere/matrix/C__/C_2s_169.fd_0_577 I
      // 28: iand
      // 29: iload 5
      // 2b: ifne 44
      // 2e: aload 0
      // 2f: getfield me/rerere/matrix/C__/C_2s_169.fd_0_577 I
      // 32: if_icmpne 47
      // 35: goto 3c
      // 38: invokestatic me/rerere/matrix/C__/C_2s_169.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3b: athrow
      // 3c: bipush 1
      // 3d: goto 44
      // 40: invokestatic me/rerere/matrix/C__/C_2s_169.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 43: athrow
      // 44: goto 48
      // 47: bipush 0
      // 48: ireturn
      // try (19 -> 29): 30 me/rerere/matrix/_/ls
      // try (26 -> 33): 34 me/rerere/matrix/_/ls
   }

   public C_2s_169(int var1) {
      this.fd_0_577 = var1;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
