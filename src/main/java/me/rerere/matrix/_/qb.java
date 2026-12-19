package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.List;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.util.Vector;

/** @deprecated */
public class qb {
   private static boolean fd_6_1617;
   private static final long a = aq.a(-5866169388262868218L, 3094284137315629204L, MethodHandles.lookup().lookupClass()).a(95476808422224L);

   public static double m_6_3308(@NotNull Location var0, @NotNull Location var1) {
      return ub.m_6_3579(var0, var1);
   }

   public static double m_6_3309(@NotNull Vector var0, @NotNull Vector var1) {
      double var2 = var1.getX() - var0.getX();
      double var4 = var1.getZ() - var0.getZ();
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   public static int h(double var0) {
      return ub.x(var0);
   }

   public static double m_6_R0(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      return Math.sqrt(var1 * var1 + var3 * var3);
   }

   public static float m_6_R1(Object[] var0) {
      float var2 = (Float)var0[0];
      float var1 = (Float)var0[1];
      return (float)Math.sqrt(var2 * var2 + var1 * var1);
   }

   public static int m_6_3312(@NotNull List param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/qb.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 09: istore 3
      // 0a: aload 0
      // 0b: invokeinterface java/util/List.size ()I 1
      // 10: iload 3
      // 11: ifne 25
      // 14: ifne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/_/qb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 0
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/_/qb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: bipush 0
      // 25: istore 4
      // 27: aload 0
      // 28: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2d: astore 5
      // 2f: aload 5
      // 31: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 36: ifeq 5d
      // 39: aload 5
      // 3b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 40: checkcast java/lang/Integer
      // 43: astore 6
      // 45: iload 4
      // 47: aload 6
      // 49: invokevirtual java/lang/Integer.intValue ()I
      // 4c: iadd
      // 4d: lload 1
      // 4e: lconst_0
      // 4f: lcmp
      // 50: iflt 5a
      // 53: iload 3
      // 54: ifne 6c
      // 57: istore 4
      // 59: iload 3
      // 5a: ifeq 2f
      // 5d: iload 4
      // 5f: lload 1
      // 60: lconst_0
      // 61: lcmp
      // 62: iflt 6c
      // 65: aload 0
      // 66: invokeinterface java/util/List.size ()I 1
      // 6b: idiv
      // 6c: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (10 -> 16): 16 me/rerere/matrix/_/ls
   }

   public static void m_6_3313(boolean var0) {
      fd_6_1617 = var0;
   }

   public static boolean m_6_3314() {
      return fd_6_1617;
   }

   public static boolean m_2_3315() {
      boolean var0 = m_6_3314();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (!m_6_3314()) {
         m_6_3313(true);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
