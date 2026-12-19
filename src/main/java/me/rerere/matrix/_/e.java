package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_6E_258;
import me.rerere.matrix.thirdparty.kotlin.NotImplementedError;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public interface e {
   long b = aq.a(6854572087447022648L, -177255492383665139L, MethodHandles.lookup().lookupClass()).a(150293549814511L);
   Map e = new HashMap(13);

   default void m_6_2622(long var1, byte var3, @NotNull Player var4) {
      long var5 = var1 << 8 | (long)var3 << 56 >>> 56;
      throw new NotImplementedError(a(983, 2036274370049376834L ^ var5));
   }

   boolean m_6_2623(@NotNull World var1, int var2, int var3);

   @Nullable
   sb[] m_6_2624(long var1, @NotNull Block var3, @NotNull fb var4);

   float h(@NotNull Block var1);

   void m_6_2625(@NotNull Entity var1, boolean var2, long var3);

   int m_6_2626(@NotNull ItemStack var1, @NotNull LivingEntity var2, long var3);

   default float h(@NotNull Entity var1, boolean var2, @NotNull Vector var3) {
      long var4 = b ^ 28088194203036L;
      throw new NotImplementedError(a(4691, 8115570758011139879L ^ var4));
   }

   float m_6_2627(@NotNull Player var1, long var2, @NotNull Block var4);

   @Nullable
   Object m_6_2629(@NotNull Block var1, long var2, byte var4);

   /** @deprecated */
   @NotNull
   sb m_6_2630(@NotNull Block var1);

   @Nullable
   default C_6E_258 m_6_2631(@NotNull World var1, @NotNull Vector var2, @NotNull Vector var3, double var4) {
      RayTraceResult var6 = var1.rayTraceBlocks(new Location(var1, var2.getX(), var2.getY(), var2.getZ()), var3, var4);
      C_6E_258 var10000;
      if (var6 == null) {
         var10000 = null;
      } else {
         Vector var7 = var6.getHitPosition();
         Block var8 = var6.getHitBlock();
         BlockFace var9 = var6.getHitBlockFace();
         Entity var10 = var6.getHitEntity();
         var10000 = new C_6E_258(var7, var8, var10, var9);
      }

      return var10000;
   }

   float h(@NotNull LivingEntity var1);

   default int m_6_2632(long var1, @NotNull Player var3, @NotNull PotionEffectType var4) {
      PotionEffect var10000 = var3.getPotionEffect(var4);
      return var10000 != null ? var10000.getAmplifier() + 1 : 0;
   }

   @NotNull
   sb m_6_2633(long var1, @NotNull Entity var3);

   boolean h(@NotNull Player var1);

   boolean m_6_2634(@NotNull Entity var1);

   String[] c = _T.c;
   String[] d = _T.d;
   long i = _T.i;


   final class _T {
      static String[] c;
      static String[] d;
      static long i;
      static {
      long var5 = e.b ^ 124983717238207L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "¦w\u0095Ð\u0083\u0011\"ô¤<'T\u0094\u0016<7W\u0092\u0004ÆDÝ\u0005\u0096È\u0099MSýét«\u008eì\u0007ß\u0087\u008abÕ\u008cçéÂ\u008e(\u0089ú\u0090ÅF\u009c³\u0006g<Õ\u0092öIk'èûòhÇàä.I\u0000\u008d·\u008b\u000b+ëf(ÆG\u008f¨\u0003Þs\u00adL\u0086kèé\u000b1ÖÞæåÍs\u001b\u0087jÝÛzû\u0087\u0086çÒK\u001e3nyTÙ\t\u001d}C[néöìEt÷\t½(u,\u008aÅ\u0012\u008fÏ\u001dâBÏ#\u009f\u0017±ÀÀ;ÿ\u00906ªxd\u008cI\b\u0006Ç\u00ad>\u0000\u0005ª[p2z0\u001crh\\\u0081fI°íûmJ¨\u009a\u0081\u008dG°<©(æ>bÉl(\u0014\u0093\u008cè@xÓ\"¤Kñ\\Ï¯Sl¥å\u0095¨«\u009e\u001dãAä[\u0018²W\"ê\u0096Ü";
      int var13 = "¦w\u0095Ð\u0083\u0011\"ô¤<'T\u0094\u0016<7W\u0092\u0004ÆDÝ\u0005\u0096È\u0099MSýét«\u008eì\u0007ß\u0087\u008abÕ\u008cçéÂ\u008e(\u0089ú\u0090ÅF\u009c³\u0006g<Õ\u0092öIk'èûòhÇàä.I\u0000\u008d·\u008b\u000b+ëf(ÆG\u008f¨\u0003Þs\u00adL\u0086kèé\u000b1ÖÞæåÍs\u001b\u0087jÝÛzû\u0087\u0086çÒK\u001e3nyTÙ\t\u001d}C[néöìEt÷\t½(u,\u008aÅ\u0012\u008fÏ\u001dâBÏ#\u009f\u0017±ÀÀ;ÿ\u00906ªxd\u008cI\b\u0006Ç\u00ad>\u0000\u0005ª[p2z0\u001crh\\\u0081fI°íûmJ¨\u009a\u0081\u008dG°<©(æ>bÉl(\u0014\u0093\u008cè@xÓ\"¤Kñ\\Ï¯Sl¥å\u0095¨«\u009e\u001dãAä[\u0018²W\"ê\u0096Ü"
         .length();
      char var10 = '0';
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            c = var14;
            d = new String[3];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -7703378145835420641L;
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
            long var23 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            i = var23;
            return;
         }

         var10 = var11.charAt(var9);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26670;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/e", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/e" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
   }
}
