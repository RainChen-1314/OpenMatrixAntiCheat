package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;

public final class C_2l_162 extends C_2n_164 {
   private static int fd_4_561;
   private static final long a = aq.a(-5304701944674987348L, 2607323560978433605L, MethodHandles.lookup().lookupClass()).a(62279492983272L);

   public C_2l_162(Class[] var1) {
      this.fd_0_560 = var1;
   }

   public boolean m_2_1490(Object[] param1) {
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
      // 13: getstatic me/rerere/matrix/C__/C_2l_162.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: aload 0
      // 1a: getfield me/rerere/matrix/C__/C_2l_162.fd_0_560 [Ljava/lang/Class;
      // 1d: astore 6
      // 1f: bipush 0
      // 20: istore 7
      // 22: bipush 0
      // 23: istore 8
      // 25: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 28: aload 6
      // 2a: arraylength
      // 2b: istore 9
      // 2d: istore 5
      // 2f: iload 8
      // 31: iload 9
      // 33: if_icmpge 7b
      // 36: aload 6
      // 38: iload 8
      // 3a: aaload
      // 3b: astore 10
      // 3d: aload 10
      // 3f: astore 11
      // 41: bipush 0
      // 42: istore 12
      // 44: iload 5
      // 46: lload 3
      // 47: lconst_0
      // 48: lcmp
      // 49: ifle 78
      // 4c: ifeq 76
      // 4f: aload 11
      // 51: aload 2
      // 52: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 55: iload 5
      // 57: ifeq 7c
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/C__/C_2l_162.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: ifeq 73
      // 64: goto 6b
      // 67: invokestatic me/rerere/matrix/C__/C_2l_162.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6a: athrow
      // 6b: bipush 1
      // 6c: goto 7c
      // 6f: invokestatic me/rerere/matrix/C__/C_2l_162.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 72: athrow
      // 73: iinc 8 1
      // 76: iload 5
      // 78: ifne 2f
      // 7b: bipush 0
      // 7c: ireturn
      // try (40 -> 51): 52 me/rerere/matrix/_/ls
      // try (46 -> 55): 56 me/rerere/matrix/_/ls
      // try (54 -> 60): 60 me/rerere/matrix/_/ls
   }

   public static void m_6_1491(int var0) {
      fd_4_561 = var0;
   }

   public static int m_6_1492() {
      return fd_4_561;
   }

   public static int m_2_1493() {
      int var0 = m_6_1492();

      try {
         return var0 == 0 ? 5 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (m_2_1493() == 0) {
         m_6_1491(104);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
