package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.util.ArrayList;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_2f_156 extends C_2n_164 {
   private static String[] fd_0_524;
   private static final long a = aq.a(1259538145765390194L, -5860325008799917073L, MethodHandles.lookup().lookupClass()).a(142035630100802L);

   public final void m_6_1417(@NotNull Function1 var1) {
      this._/* $VF was: 6 */(new Object[0]).add(new C_2C_126(var1));
   }

   public final void m_6_R1(Object[] var1) {
      int var2 = (Integer)var1[0];
      this._/* $VF was: 6 */(new Object[0]).add(new C_2S_142(var2));
   }

   public final void m_6_1418(@NotNull Function1... var1) {
      this._/* $VF was: 6 */(new Object[0]).add(new C_2V_145(var1));
   }

   public final void m_6_1419(int var1, boolean var2, @NotNull Function1 var3) {
      this._/* $VF was: 6 */(new Object[0]).add(new C_2h_158(var1, var2, var3));
   }

   public final void m_2_1420(@NotNull Function1 var1) {
      this._/* $VF was: 6 */(new Object[0]).add(new C_2v_172(var1));
   }

   public final void m_2_1421(Object[] var1) {
      int var2 = (Integer)var1[0];
      this._/* $VF was: 6 */(new Object[0]).add(new C_2R_141(var2));
   }

   public final void m_0_1422(@NotNull Function1 var1) {
      ArrayList var10000 = this._/* $VF was: 6 */(new Object[0]);
      C_2Q_140 var2 = new C_2Q_140();
      var1.invoke(var2);
      var10000.add(var2);
   }

   public boolean m_6_1423(long param1, @NotNull Method param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_2f_156.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w 129928046752298
      // 0b: lxor
      // 0c: lstore 4
      // 0e: pop2
      // 0f: aload 0
      // 10: bipush 0
      // 11: anewarray 12
      // 14: invokevirtual me/rerere/matrix/C__/C_2f_156.6 ([Ljava/lang/Object;)Ljava/util/ArrayList;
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
      // 34: invokestatic me/rerere/matrix/C__/C_2f_156.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 37: athrow
      // 38: aload 7
      // 3a: checkcast java/util/Collection
      // 3d: iload 6
      // 3f: ifne 62
      // 42: goto 49
      // 45: invokestatic me/rerere/matrix/C__/C_2f_156.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 48: athrow
      // 49: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 4e: ifeq 60
      // 51: goto 58
      // 54: invokestatic me/rerere/matrix/C__/C_2f_156.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 57: athrow
      // 58: bipush 1
      // 59: goto b3
      // 5c: invokestatic me/rerere/matrix/C__/C_2f_156.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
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
      // 88: aload 3
      // 89: lload 4
      // 8b: bipush 2
      // 8c: anewarray 12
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
      // a4: lload 1
      // a5: lconst_0
      // a6: lcmp
      // a7: ifle 84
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

   public static void m_6_1424(String[] var0) {
      fd_0_524 = var0;
   }

   public static String[] m_6_1425() {
      return fd_0_524;
   }

   static {
      if (m_6_1425() == null) {
         m_6_1424(new String[2]);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
