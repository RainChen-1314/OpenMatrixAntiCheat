package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;

public class gl {
   private final Map fd_6_1309 = new HashMap();
   private static boolean fd_2_1310;
   private static final long a = aq.a(-81526210520537563L, -7384399301064459701L, MethodHandles.lookup().lookupClass()).a(261018247656309L);
   private static final long b;

   public void x() {
      synchronized (this) {
         long var2 = nb.x();
         this.fd_6_1309.keySet().stream().filter(var2x -> {
            long var3 = a ^ 50381414522926L;
            int var5 = sb.m_6_3533();

            try {
               long var7;
               int var10000 = (var7 = var2x.fd_2_1623 - (var2 - b)) == 0L ? 0 : (var7 < 0L ? -1 : 1);
               if (var5 != 0) {
                  return (boolean)var10000;
               }

               if (var10000 < 0) {
                  return true;
               }
            } catch (ls var6) {
               throw a(var6);
            }

            return false;
         }).collect(Collectors.toList()).forEach(this.fd_6_1309::remove);
      }
   }

   public void h() {
      synchronized (this) {
         this.fd_6_1309.clear();
      }
   }

   public boolean h(@NotNull Location var1) {
      long var2 = a ^ 124612637248716L;
      int var4 = sb.m_2_3534();
      synchronized (this) {
         Boolean var6 = (Boolean)this.fd_6_1309.get(new qi(var1));
         Boolean var10000 = var6;
         if (var4 != 0) {
            if (var6 == null) {
               return ta.z(var1);
            }

            var10000 = var6;
         }

         return var10000;
      }
   }

   public void h(qi var1, boolean var2) {
      synchronized (this) {
         this.fd_6_1309.put(var1, var2);
      }
   }

   public static void m_6_2781(boolean var0) {
      fd_2_1310 = var0;
   }

   public static boolean m_2_2782() {
      return fd_2_1310;
   }

   public static boolean m_6_2783() {
      boolean var0 = m_2_2782();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 112185027332758L;
      m_6_2781(true);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 1895997760509789025L;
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
