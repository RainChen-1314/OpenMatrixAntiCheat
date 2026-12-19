package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class C_09_10 {
   private final String fd_2_47;
   private long fd_6_48;
   private static int fd_0_49;
   private static final long a = aq.a(9149195859731080406L, -5101333131199866024L, MethodHandles.lookup().lookupClass()).a(148935558071317L);
   private static final long b;

   public C_09_10(String var1, long var2) {
      this.fd_2_47 = var1;
      this.fd_6_48 = var2;
   }

   @NotNull
   @Override
   public String toString() {
      return m_2_186(new Object[]{this.fd_2_47, this.fd_6_48});
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_09_10.a J
      // 03: ldc2_w 132669165300184
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: iload 4
      // 10: ifne 25
      // 13: aload 1
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/C__/C_09_10.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_09_10.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: ifnull 46
      // 28: aload 0
      // 29: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 2c: iload 4
      // 2e: ifne 4d
      // 31: goto 38
      // 34: invokestatic me/rerere/matrix/C__/C_09_10.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 37: athrow
      // 38: aload 1
      // 39: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 3c: if_acmpeq 4c
      // 3f: goto 46
      // 42: invokestatic me/rerere/matrix/C__/C_09_10.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 45: athrow
      // 46: bipush 0
      // 47: ireturn
      // 48: invokestatic me/rerere/matrix/C__/C_09_10.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4b: athrow
      // 4c: aload 1
      // 4d: checkcast me/rerere/matrix/C__/C_09_10
      // 50: astore 5
      // 52: aload 0
      // 53: getfield me/rerere/matrix/C__/C_09_10.fd_6_48 J
      // 56: aload 5
      // 58: getfield me/rerere/matrix/C__/C_09_10.fd_6_48 J
      // 5b: lcmp
      // 5c: iload 4
      // 5e: ifne 7e
      // 61: ifne 91
      // 64: goto 6b
      // 67: invokestatic me/rerere/matrix/C__/C_09_10.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6a: athrow
      // 6b: aload 0
      // 6c: getfield me/rerere/matrix/C__/C_09_10.fd_2_47 Ljava/lang/String;
      // 6f: aload 5
      // 71: getfield me/rerere/matrix/C__/C_09_10.fd_2_47 Ljava/lang/String;
      // 74: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 77: goto 7e
      // 7a: invokestatic me/rerere/matrix/C__/C_09_10.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7d: athrow
      // 7e: iload 4
      // 80: ifne 8e
      // 83: ifeq 91
      // 86: goto 8d
      // 89: invokestatic me/rerere/matrix/C__/C_09_10.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8c: athrow
      // 8d: bipush 1
      // 8e: goto 92
      // 91: bipush 0
      // 92: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 24): 25 me/rerere/matrix/_/ls
      // try (20 -> 30): 31 me/rerere/matrix/_/ls
      // try (27 -> 35): 35 me/rerere/matrix/_/ls
      // try (40 -> 48): 49 me/rerere/matrix/_/ls
      // try (47 -> 56): 57 me/rerere/matrix/_/ls
      // try (59 -> 62): 63 me/rerere/matrix/_/ls
   }

   public long m_6_R0(Object[] var1) {
      return this.fd_6_48;
   }

   public String m_6_R1(Object[] var1) {
      return this.fd_2_47;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.fd_2_47, this.fd_6_48);
   }

   public void m_6_R2(Object[] var1) {
      long var2 = (Long)var1[0];
      this.fd_6_48 = var2;
   }

   public void m_6_R0() {
      long var1 = a ^ 78789467910548L;
      this.fd_6_48 = b;
   }

   public static void m_6_189(int var0) {
      fd_0_49 = var0;
   }

   public static int m_2_190() {
      return fd_0_49;
   }

   public static int m_6_R1() {
      int var0 = m_2_190();

      try {
         return var0 == 0 ? 121 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 18408256271431L;
      m_6_189(2);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -4719555136691206495L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
