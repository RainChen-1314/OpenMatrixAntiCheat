package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

/** @deprecated */
public class on implements Function0 {
   @NotNull
   private final Queue fd_6_1597 = new LinkedBlockingQueue();
   private static Matrix[] fd_2_1598;
   private static final long a = aq.a(-3423921147967912577L, -1665215317367142903L, MethodHandles.lookup().lookupClass()).a(24642590405700L);
   private static final String b;

   public on() {
      FoliaSupport.INSTANCE.runTaskTimerAsync(this, 1L, 1L);
   }

   public Object invoke() {
      long var1 = a ^ 86499128276312L;
      long var3 = var1 ^ 110832730385970L;
      int var5 = sb.m_6_3533();

      while (this.fd_6_1597.size() > 0) {
         try {
            Runnable var6 = (Runnable)this.fd_6_1597.poll();

            Runnable var10000;
            label27: {
               try {
                  var10000 = var6;
                  if (var5 != 0) {
                     break label27;
                  }

                  if (var6 == null) {
                     continue;
                  }
               } catch (Exception var7) {
                  throw a(var7);
               }

               var10000 = var6;
            }

            var10000.run();
         } catch (Exception var8) {
            Matrix.h(m_6_R0(new Object[]{var8.getClass().getName(), var3}));
            var8.printStackTrace();
            if (var5 != 0) {
               break;
            }
         }
      }

      return Unit.INSTANCE;
   }

   public void h(Runnable var1) {
      this.fd_6_1597.add(var1);
   }

   public int m_6_R1(Object[] var1) {
      return this.fd_6_1597.size();
   }

   public static void m_6_3263(Matrix[] var0) {
      fd_2_1598 = var0;
   }

   public static Matrix[] m_6_3264() {
      return fd_2_1598;
   }

   static {
      Matrix[] var10000 = new Matrix[5];
      long var0 = a ^ 90827185739478L;
      m_6_3263(var10000);
      Cipher var2;
      Cipher var5 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(
         "ËC9(\u0094\r\u0097¸µ¢P:ýæ\u0085`ÝÚ\u00195ÜÊÌ\u008fõ\u0006>Ë~È8hF~ÂÿQÉ\u0099\u0003*\u0085çZÿë\u0012\u0016\u0093¤\u0090y¼^\u000e\u0090\u0097ñd¨BF/\u0084\u0080Î«µá\u0011°@"
            .getBytes("ISO-8859-1")
      );
      String var6 = a(var4).intern();
      byte var10001 = -1;
      b = var6;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
