package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;

public final class C_2Z_149 extends C_2n_164 {
   private static String[] fd_4_493;
   private static final long a = aq.a(8163041868985681406L, -3829192734904017007L, MethodHandles.lookup().lookupClass()).a(93198856183556L);

   public boolean m_2_1340(Object[] param1) {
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
      // 13: getstatic me/rerere/matrix/C__/C_2Z_149.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1c: istore 5
      // 1e: aload 2
      // 1f: invokevirtual java/lang/Class.getModifiers ()I
      // 22: aload 0
      // 23: getfield me/rerere/matrix/C__/C_2Z_149.fd_0_492 I
      // 26: iand
      // 27: iload 5
      // 29: ifeq 42
      // 2c: aload 0
      // 2d: getfield me/rerere/matrix/C__/C_2Z_149.fd_0_492 I
      // 30: if_icmpne 45
      // 33: goto 3a
      // 36: invokestatic me/rerere/matrix/C__/C_2Z_149.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 39: athrow
      // 3a: bipush 1
      // 3b: goto 42
      // 3e: invokestatic me/rerere/matrix/C__/C_2Z_149.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 41: athrow
      // 42: goto 46
      // 45: bipush 0
      // 46: ireturn
      // try (19 -> 29): 30 me/rerere/matrix/_/ls
      // try (26 -> 33): 34 me/rerere/matrix/_/ls
   }

   public C_2Z_149(int var1) {
      this.fd_0_492 = var1;
   }

   public static void m_6_1342(String[] var0) {
      fd_4_493 = var0;
   }

   public static String[] m_6_1343() {
      return fd_4_493;
   }

   static {
      if (m_6_1343() != null) {
         m_6_1342(new String[2]);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
