package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_2Q_140 extends C_2n_164 {
   private static boolean fd_0_463;
   private static final long a = aq.a(8731911585545242151L, 7723577071722858900L, MethodHandles.lookup().lookupClass()).a(222561048082082L);

   public final void m_2_1236(@NotNull int... var1) {
      this._/* $VF was: 6 */(new Object[0]).add(new C_2H_131(var1));
   }

   public final void m_0_1238(@NotNull int... var1) {
      this._/* $VF was: 6 */(new Object[0]).add(new C_28_122(var1));
   }

   public boolean m_6_1239(@NotNull Method param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_2Q_140.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: lload 2
      // 07: dup2
      // 08: ldc2_w 4675880251951
      // 0b: lxor
      // 0c: lstore 4
      // 0e: pop2
      // 0f: aload 0
      // 10: bipush 0
      // 11: anewarray 13
      // 14: invokevirtual me/rerere/matrix/C__/C_2Q_140.6 ([Ljava/lang/Object;)Ljava/util/ArrayList;
      // 17: checkcast java/lang/Iterable
      // 1a: astore 7
      // 1c: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1f: bipush 0
      // 20: istore 8
      // 22: istore 6
      // 24: aload 7
      // 26: iload 6
      // 28: ifne 62
      // 2b: instanceof java/util/Collection
      // 2e: ifeq 60
      // 31: goto 38
      // 34: invokestatic me/rerere/matrix/C__/C_2Q_140.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 37: athrow
      // 38: aload 7
      // 3a: checkcast java/util/Collection
      // 3d: iload 6
      // 3f: ifne 62
      // 42: goto 49
      // 45: invokestatic me/rerere/matrix/C__/C_2Q_140.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 48: athrow
      // 49: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 4e: ifeq 60
      // 51: goto 58
      // 54: invokestatic me/rerere/matrix/C__/C_2Q_140.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 57: athrow
      // 58: bipush 1
      // 59: goto b3
      // 5c: invokestatic me/rerere/matrix/C__/C_2Q_140.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5f: athrow
      // 60: aload 7
      // 62: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 67: astore 9
      // 69: aload 9
      // 6b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 70: ifeq b2
      // 73: aload 9
      // 75: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 7a: astore 10
      // 7c: aload 10
      // 7e: checkcast me/rerere/matrix/C__/C_2n_164
      // 81: astore 11
      // 83: bipush 0
      // 84: istore 12
      // 86: aload 11
      // 88: aload 1
      // 89: lload 4
      // 8b: bipush 2
      // 8c: anewarray 13
      // 8f: dup_x2
      // 90: dup_x2
      // 91: pop
      // 92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 95: bipush 1
      // 96: swap
      // 97: aastore
      // 98: dup_x1
      // 99: swap
      // 9a: bipush 0
      // 9b: swap
      // 9c: aastore
      // 9d: invokevirtual me/rerere/matrix/C__/C_2n_164.m_6_R0 ([Ljava/lang/Object;)Z
      // a0: ifne 69
      // a3: bipush 0
      // a4: lload 2
      // a5: lconst_0
      // a6: lcmp
      // a7: iflt 84
      // aa: iload 6
      // ac: ifne a0
      // af: goto b3
      // b2: bipush 1
      // b3: ireturn
      // try (20 -> 25): 26 me/rerere/matrix/_/ls
      // try (23 -> 32): 33 me/rerere/matrix/_/ls
      // try (28 -> 37): 38 me/rerere/matrix/_/ls
      // try (35 -> 42): 42 me/rerere/matrix/_/ls
   }

   public static void m_6_1240(boolean var0) {
      fd_0_463 = var0;
   }

   public static boolean m_6_1241() {
      return fd_0_463;
   }

   public static boolean m_2_1242() {
      boolean var0 = m_6_1241();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (!m_6_1241()) {
         m_6_1240(true);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
