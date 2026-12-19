package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.kotlin.jvm.JvmOverloads;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class pb {
   private long fd_6_1600;
   private final int fd_0_1601;
   private int fd_4_1602;
   private static Matrix[] fd_2_1603;
   private static final long a = aq.a(3855985083205421194L, 562465686390635740L, MethodHandles.lookup().lookupClass()).a(6353207884702L);
   private static final long b;
   private static final long c;

   @JvmOverloads
   public final void m_6_3269(@NotNull Function0 param1, long param2, @NotNull Function1 param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/pb.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 09: istore 5
      // 0b: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e: lstore 6
      // 10: lload 6
      // 12: aload 0
      // 13: getfield me/rerere/matrix/_/pb.fd_6_1600 J
      // 16: lsub
      // 17: getstatic me/rerere/matrix/_/pb.c J
      // 1a: lcmp
      // 1b: iload 5
      // 1d: ifne 43
      // 20: ifle 3f
      // 23: goto 2a
      // 26: invokestatic me/rerere/matrix/_/pb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 29: athrow
      // 2a: aload 0
      // 2b: lload 6
      // 2d: putfield me/rerere/matrix/_/pb.fd_6_1600 J
      // 30: aload 0
      // 31: getstatic me/rerere/matrix/_/pb.b J
      // 34: l2i
      // 35: putfield me/rerere/matrix/_/pb.fd_4_1602 I
      // 38: goto 3f
      // 3b: invokestatic me/rerere/matrix/_/pb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3e: athrow
      // 3f: aload 0
      // 40: getfield me/rerere/matrix/_/pb.fd_4_1602 I
      // 43: iload 5
      // 45: lload 2
      // 46: lconst_0
      // 47: lcmp
      // 48: iflt 52
      // 4b: ifne 74
      // 4e: aload 0
      // 4f: getfield me/rerere/matrix/_/pb.fd_0_1601 I
      // 52: if_icmplt 70
      // 55: goto 5c
      // 58: invokestatic me/rerere/matrix/_/pb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5b: athrow
      // 5c: aload 4
      // 5e: aload 0
      // 5f: getfield me/rerere/matrix/_/pb.fd_4_1602 I
      // 62: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 65: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 6a: pop
      // 6b: return
      // 6c: invokestatic me/rerere/matrix/_/pb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6f: athrow
      // 70: aload 0
      // 71: getfield me/rerere/matrix/_/pb.fd_4_1602 I
      // 74: istore 8
      // 76: aload 0
      // 77: iload 8
      // 79: bipush 1
      // 7a: iadd
      // 7b: putfield me/rerere/matrix/_/pb.fd_4_1602 I
      // 7e: aload 1
      // 7f: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
      // 84: pop
      // 85: return
      // try (8 -> 17): 18 me/rerere/matrix/_/ls
      // try (16 -> 27): 28 me/rerere/matrix/_/ls
      // try (32 -> 41): 42 me/rerere/matrix/_/ls
      // try (38 -> 51): 51 me/rerere/matrix/_/ls
   }

   @JvmOverloads
   public final void m_6_3270(@NotNull Function0 var1) {
      h(this, var1, null, 2, null);
   }

   public pb(int var1) {
      this.fd_0_1601 = var1;
   }

   public static void m_6_3272(Matrix[] var0) {
      fd_2_1603 = var0;
   }

   public static Matrix[] m_6_3273() {
      return fd_2_1603;
   }

   static {
      long var5 = a ^ 105578767221988L;
      m_6_3272(null);
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = 4100473415481167974L;
      byte[] var11 = var7.doFinal(
         new byte[]{
            (byte)(var9 >>> 56),
            (byte)(var9 >>> 48),
            (byte)(var9 >>> 40),
            (byte)(var9 >>> 32),
            (byte)(var9 >>> 24),
            (byte)(var9 >>> 16),
            (byte)(var9 >>> 8),
            (byte)var9
         }
      );
      long var14 = (var11[0] & 255L) << 56
         | (var11[1] & 255L) << 48
         | (var11[2] & 255L) << 40
         | (var11[3] & 255L) << 32
         | (var11[4] & 255L) << 24
         | (var11[5] & 255L) << 16
         | (var11[6] & 255L) << 8
         | var11[7] & 255L;
      byte var10001 = -1;
      b = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -1712423119005369556L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var16 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var16;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
