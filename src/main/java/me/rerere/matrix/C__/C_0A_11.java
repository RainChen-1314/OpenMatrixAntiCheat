package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.time.TimeSource.Monotonic;

public final class C_0A_11 {
   private static boolean fd_6_50;
   private static final long a = aq.a(-547519078089308208L, 6756170626935596442L, MethodHandles.lookup().lookupClass()).a(169700303752521L);

   public static final long m_6_191(Object[] var0) {
      long var1 = (Long)var0[0];
      long var3 = (Long)var0[1];
      return var1 - var3;
   }

   public static final long m_2_192(Object[] var0) {
      return System.currentTimeMillis();
   }

   public static final long m_4_193(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Long
      // 1b: invokevirtual java/lang/Long.longValue ()J
      // 1e: lstore 5
      // 20: pop
      // 21: getstatic me/rerere/matrix/C__/C_0A_11.a J
      // 24: lload 5
      // 26: lxor
      // 27: lstore 5
      // 29: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 2c: istore 7
      // 2e: lload 1
      // 2f: iload 7
      // 31: ifne 4a
      // 34: lload 3
      // 35: invokestatic me/rerere/matrix/thirdparty/kotlin/time/TimeSource$Monotonic$ValueTimeMark.compareTo-6eNON_k (JJ)I
      // 38: ifle 4d
      // 3b: goto 42
      // 3e: invokestatic me/rerere/matrix/C__/C_0A_11.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 41: athrow
      // 42: lload 1
      // 43: goto 4a
      // 46: invokestatic me/rerere/matrix/C__/C_0A_11.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 49: athrow
      // 4a: goto 4e
      // 4d: lload 3
      // 4e: lreturn
      // try (26 -> 32): 33 me/rerere/matrix/_/ls
      // try (29 -> 36): 37 me/rerere/matrix/_/ls
   }

   public static final long m_1_194(Object[] var0) {
      long var1 = (Long)var0[0];
      return m_2_192(new Object[0]) - var1;
   }

   public static final long m_0_195(Object[] var0) {
      return Monotonic.INSTANCE.markNow_z9LOYto/* $VF was: markNow-z9LOYto */();
   }

   public static void m_6_196(boolean var0) {
      fd_6_50 = var0;
   }

   public static boolean m_6_197() {
      return fd_6_50;
   }

   public static boolean m_2_198() {
      boolean var0 = m_6_197();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (!m_6_197()) {
         m_6_196(true);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
