package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.time.Duration;
import me.rerere.matrix.thirdparty.kotlin.time.TimeSource.Monotonic;
import me.rerere.matrix.thirdparty.kotlin.time.TimeSource.Monotonic.ValueTimeMark;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_1t_107 {
   private long fd_0_314 = ValueTimeMark.minus_LRDsOJo/* $VF was: minus-LRDsOJo */(
      Monotonic.INSTANCE.markNow_z9LOYto/* $VF was: markNow-z9LOYto */(), C_2U_144.m_0_1272(new Object[0])
   );
   private long fd_4_315 = this.fd_0_314;
   private long fd_6_316;
   private long fd_2_317 = this.fd_0_314;
   private static Matrix[] fd_1_318;
   private static final long a = aq.a(-8083983118439780431L, -3604501013502441220L, MethodHandles.lookup().lookupClass()).a(172988684594280L);

   public final void m_6_926(@NotNull mk var1) {
      var1.m_h_R0().h(() -> {
         long var2 = a ^ 119740461928121L;
         long var4 = var2 ^ 133963065440230L;
         long var10001 = this.fd_0_314;
         long var10002 = this.fd_2_317;
         Object[] var10005 = new Object[]{null, null, var4};
         var10005[1] = var10002;
         var10005[0] = var10001;
         this.fd_0_314 = C_0A_11.m_4_193(var10005);
         this.fd_4_315 = var1.m_1_R0(new Object[0]);
         this.fd_6_316 = Monotonic.INSTANCE.markNow_z9LOYto/* $VF was: markNow-z9LOYto */();
         return Unit.INSTANCE;
      }, () -> Unit.INSTANCE);
   }

   public final void m_2_R0(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic me/rerere/matrix/C__/C_1t_107.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 22: istore 6
      // 24: aload 0
      // 25: iload 6
      // 27: ifeq 43
      // 2a: getfield me/rerere/matrix/C__/C_1t_107.fd_0_314 J
      // 2d: lload 2
      // 2e: invokestatic me/rerere/matrix/thirdparty/kotlin/time/TimeSource$Monotonic$ValueTimeMark.compareTo-6eNON_k (JJ)I
      // 31: ifle 47
      // 34: goto 3b
      // 37: invokestatic me/rerere/matrix/C__/C_1t_107.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3a: athrow
      // 3b: aload 0
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/C__/C_1t_107.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 42: athrow
      // 43: lload 2
      // 44: putfield me/rerere/matrix/C__/C_1t_107.fd_0_314 J
      // 47: return
      // try (20 -> 27): 28 me/rerere/matrix/_/ls
      // try (23 -> 31): 32 me/rerere/matrix/_/ls
   }

   public C_1t_107() {
      this.fd_6_316 = this.fd_0_314;
   }

   public final void m_6_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      this.fd_0_314 = ValueTimeMark.minus_LRDsOJo/* $VF was: minus-LRDsOJo */(this.fd_0_314, var2);
   }

   public final boolean m_6_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      int var6 = sb.m_6_3533();

      try {
         int var10000 = Duration.compareTo_LRDsOJo/* $VF was: compareTo-LRDsOJo */(
            ValueTimeMark.minus_6eNON_k/* $VF was: minus-6eNON_k */(var2, this.fd_6_316), C_2U_144.m_6_1270(new Object[0])
         );
         if (var6 != 0) {
            return (boolean)var10000;
         }

         if (var10000 <= 0) {
            return true;
         }
      } catch (ls var7) {
         throw a(var7);
      }

      return false;
   }

   public final long m_2_R1(Object[] var1) {
      this.fd_0_314 = ValueTimeMark.plus_LRDsOJo/* $VF was: plus-LRDsOJo */(this.fd_0_314, C_2U_144.m_1_1271(new Object[0]));
      this.fd_2_317 = this.fd_4_315;
      return this.fd_0_314;
   }

   public final long m_6_R2(Object[] var1) {
      long var2 = (Long)var1[0];
      return ValueTimeMark.minus_6eNON_k/* $VF was: minus-6eNON_k */(this.fd_4_315, var2);
   }

   public static void m_6_934(Matrix[] var0) {
      fd_1_318 = var0;
   }

   public static Matrix[] m_6_R1() {
      return fd_1_318;
   }

   static {
      if (m_6_R1() == null) {
         m_6_934(new Matrix[4]);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
