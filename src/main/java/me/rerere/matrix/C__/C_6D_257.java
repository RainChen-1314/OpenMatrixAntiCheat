package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.collections.ArraysKt;
import me.rerere.matrix.thirdparty.org.objectweb.asm.MethodVisitor;

public final class C_6D_257 extends MethodVisitor {
   private static String[] fd_2_1000;
   private static final long a = aq.a(-7603307448835851120L, 3068796098638300640L, MethodHandles.lookup().lookupClass()).a(281145225932186L);
   private static final long b;

   public void visitInsn(int var1) {
      long var2 = a ^ 131839009272519L;

      try {
         if (!ArraysKt.contains(this.fd_6_999, var1)) {
            ;
         }
      } catch (ls var4) {
         throw a(var4);
      }
   }

   public C_6D_257(int[] var1) {
      long var2 = a ^ 129580220090678L;
      this.fd_6_999 = var1;
      super((int)b);
   }

   public static void m_6_2091(String[] var0) {
      fd_2_1000 = var0;
   }

   public static String[] m_6_2092() {
      return fd_2_1000;
   }

   static {
      long var0 = a ^ 61187013166273L;
      m_6_2091(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 4674189353081801552L;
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
