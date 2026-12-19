package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

/** @deprecated */
public final class jn {
   @NotNull
   public static final jn fd_6_1445;
   private static String[] fd_2_1446;
   private static final long a = aq.a(4771047190824633479L, -5318895470184627645L, MethodHandles.lookup().lookupClass()).a(27424228238145L);
   private static final String b;

   public static final void h(@NotNull String var0) {
      long var1 = a ^ 94779452024138L;
      long var3 = var1 ^ 33617930782337L;

      try {
         if (!rj.height) {
            return;
         }
      } catch (ls var5) {
         throw a(var5);
      }

      System.out.println((Object)m_6_2945(new Object[]{var0, var3}));
   }

   static {
      long var0 = a ^ 34329003237801L;
      m_6_2946(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("È\u0018í¢J\u008bà²¿ô¿å\u009e\u009bªµ".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      fd_6_1445 = new jn();
   }

   public static void m_6_2946(String[] var0) {
      fd_2_1446 = var0;
   }

   public static String[] m_6_2947() {
      return fd_2_1446;
   }

   private static ls a(ls var0) {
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
