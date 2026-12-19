package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class q {
   private static Matrix[] fd_6_1616;
   private static final long a = aq.a(-5285686419209715368L, -491817482776993028L, MethodHandles.lookup().lookupClass()).a(260330733943624L);

   public final boolean t(@NotNull w var1) {
      long var2 = a ^ 135643319834430L;

      try {
         if (this.h().ordinal() > var1.ordinal()) {
            return true;
         }
      } catch (ls var4) {
         throw a(var4);
      }

      return false;
   }

   public final boolean z(@NotNull w var1) {
      long var2 = a ^ 92797433600560L;

      try {
         if (this.h().ordinal() < var1.ordinal()) {
            return true;
         }
      } catch (ls var4) {
         throw a(var4);
      }

      return false;
   }

   @NotNull
   public final w h() {
      Lazy var1 = w.m_6_R2(new Object[0]);
      return (w)var1.getValue();
   }

   public final boolean m_6_3305(@NotNull w param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/q.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 09: istore 4
      // 0b: aload 0
      // 0c: invokevirtual me/rerere/matrix/_/q.h ()Lme/rerere/matrix/_/w;
      // 0f: invokevirtual me/rerere/matrix/_/w.ordinal ()I
      // 12: iload 4
      // 14: ifne 2d
      // 17: aload 1
      // 18: invokevirtual me/rerere/matrix/_/w.ordinal ()I
      // 1b: if_icmpgt 30
      // 1e: goto 25
      // 21: invokestatic me/rerere/matrix/_/q.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 24: athrow
      // 25: bipush 1
      // 26: goto 2d
      // 29: invokestatic me/rerere/matrix/_/q.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2c: athrow
      // 2d: goto 31
      // 30: bipush 0
      // 31: ireturn
      // try (6 -> 14): 15 me/rerere/matrix/_/ls
      // try (11 -> 18): 19 me/rerere/matrix/_/ls
   }

   public final boolean h(@NotNull w var1) {
      long var2 = a ^ 57194959736743L;

      try {
         if (this.h().ordinal() >= var1.ordinal()) {
            return true;
         }
      } catch (ls var4) {
         throw a(var4);
      }

      return false;
   }

   public static void m_6_3306(Matrix[] var0) {
      fd_6_1616 = var0;
   }

   public static Matrix[] m_6_3307() {
      return fd_6_1616;
   }

   static {
      if (m_6_3307() != null) {
         m_6_3306(new Matrix[4]);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
