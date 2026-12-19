package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;

public final class C_2S_142 extends C_2n_164 {
   private static boolean fd_4_467;
   private static final long a = aq.a(-26654202063173711L, -3672132889298013873L, MethodHandles.lookup().lookupClass()).a(128574910718923L);

   public boolean m_2_1248(Object[] param1) {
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
      // 04: checkcast java/lang/reflect/Method
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic me/rerere/matrix/C__/C_2S_142.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1d: istore 5
      // 1f: aload 4
      // 21: invokevirtual java/lang/reflect/Method.getParameterCount ()I
      // 24: iload 5
      // 26: ifeq 3f
      // 29: aload 0
      // 2a: getfield me/rerere/matrix/C__/C_2S_142.fd_0_466 I
      // 2d: if_icmpne 42
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_2S_142.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 1
      // 38: goto 3f
      // 3b: invokestatic me/rerere/matrix/C__/C_2S_142.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3e: athrow
      // 3f: goto 43
      // 42: bipush 0
      // 43: ireturn
      // try (19 -> 26): 27 me/rerere/matrix/_/ls
      // try (23 -> 30): 31 me/rerere/matrix/_/ls
   }

   public C_2S_142(int var1) {
      this.fd_0_466 = var1;
   }

   public static void m_6_1250(boolean var0) {
      fd_4_467 = var0;
   }

   public static boolean m_6_1251() {
      return fd_4_467;
   }

   public static boolean m_2_1252() {
      boolean var0 = m_6_1251();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (!m_2_1252()) {
         m_6_1250(true);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
