package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public class ga {
   @NotNull
   private final Optional fd_2_1266;
   private final boolean fd_6_1267;
   private static int fd_0_1268;
   private static final long a = aq.a(4173848927800458373L, 842072549563853511L, MethodHandles.lookup().lookupClass()).a(177915238133485L);
   private static final String b;

   @NotNull
   public Optional m_6_R0(Object[] var1) {
      return this.fd_2_1266;
   }

   public ga(@NotNull Optional var1, boolean var2) {
      long var3 = a ^ 138644452763886L;
      int var5 = sb.m_2_3534();
      super();
      if (var5 != 0) {
         try {
            if (var1 == null) {
               throw new NullPointerException(b);
            }
         } catch (NullPointerException var6) {
            throw a(var6);
         }

         this.fd_2_1266 = var1;
         this.fd_6_1267 = var2;
      }
   }

   public boolean m_6_R1(Object[] var1) {
      return this.fd_6_1267;
   }

   public static void m_6_2742(int var0) {
      fd_0_1268 = var0;
   }

   public static int m_6_2743() {
      return fd_0_1268;
   }

   public static int m_2_2744() {
      int var0 = m_6_2743();

      try {
         return var0 == 0 ? 46 : 0;
      } catch (NullPointerException var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 70196129312106L;
      m_6_2742(0);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(" ÖÙ\u0089¡GºA\fË -\u0016\u009d¼K>}ýlí¬7s^K#3)\u009dÛó6¯f\u00adÚ\u0090\u0083¢".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static NullPointerException a(NullPointerException var0) {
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
