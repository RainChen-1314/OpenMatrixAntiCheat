package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class C_4D_192 extends kf {
   private int fd_7_702;
   private long fd_9_703;
   private static final Set fd_6C_704;
   private static boolean fd_3_705;
   private static int fd_6y_706;
   private static String[] fd_8_707;
   private static final long a = aq.a(-4784665442074755218L, -3532221987274204119L, MethodHandles.lookup().lookupClass()).a(186204049136329L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long l;

   public void m_6_1701(long var1, @NotNull PlayerInteractEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = (var5 ^ 123422676976843L) >>> 8;
      int var9 = (int)((var5 ^ 123422676976843L) << 56 >>> 56);
      if (fd_6y_706 >= 0) {
         if ((var3.getAction() == Action.RIGHT_CLICK_AIR || var3.getAction() == Action.RIGHT_CLICK_BLOCK) && var3.getItem() != null) {
            this.m_6_1702(var3.getPlayer(), var7, var3.getItem(), (byte)var9, var3);
         }
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 127456521692399L;
      fd_3_705 = this.h().getBoolean(b(14476, 577344410631873856L ^ var1), true);
      fd_6y_706 = this.h().getInt(b(11681, 4844298126179283055L ^ var1), 1);
   }

   static {
      long var14 = a ^ 20926571551434L;
      String[] var10000 = new String[5];
      m_6_1704(var10000);
      Cipher var5;
      Cipher var19 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var14 << var6 * 8 >>> 56);
      }

      var19.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[7];
      int var10 = 0;
      String var9 = "P-ÿdr&Ù§î³d\u0095\u00adfÚ¼[\u0014\u000e\u001aóÓ\u0088ù·K\u0098øÓÅ\u0085) KÖ´¯ò\u009a\u000b8Ì)¥fíî\u0083&\n^\u0017\u008er,(m{\u008eÉè *2$\u0018\u001c\u0006\n\u008e\u001aÂ':²£RåwÏa\u0082\u0000u\u0087¿PØè\f\u0018/\u0096;s¶ÄU\u0086Â\u000et²d \u0085\u0007\u00ad7k\n\\Ñ\u0015\u0093\u0010ßño=\"\u0019ç´Æ\u0013©Y\u0010åÀ¬";
      int var11 = "P-ÿdr&Ù§î³d\u0095\u00adfÚ¼[\u0014\u000e\u001aóÓ\u0088ù·K\u0098øÓÅ\u0085) KÖ´¯ò\u009a\u000b8Ì)¥fíî\u0083&\n^\u0017\u008er,(m{\u008eÉè *2$\u0018\u001c\u0006\n\u008e\u001aÂ':²£RåwÏa\u0082\u0000u\u0087¿PØè\f\u0018/\u0096;s¶ÄU\u0086Â\u000et²d \u0085\u0007\u00ad7k\n\\Ñ\u0015\u0093\u0010ßño=\"\u0019ç´Æ\u0013©Y\u0010åÀ¬"
         .length();
      char var8 = ' ';
      int var18 = -1;

      label45:
      while (true) {
         String var20 = var9.substring(++var18, var18 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var20.getBytes("ISO-8859-1"));
            String var28 = b(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var28;
                  if ((var18 += var8) >= var11) {
                     f = var12;
                     g = new String[7];
                     Cipher var0;
                     Cipher var22 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var22.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 2883958704909121560L;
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
                     long var32 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     l = var32;
                     HashSet var16 = new HashSet();
                     var16.add(Material.EGG);
                     var16.add(Material.ENDER_PEARL);
                     if (w.z(w.weight)) {
                        var16.add(Material.valueOf(b(2825, 7076218949969389793L ^ var14)));
                        var16.add(Material.valueOf(b(5899, 603402451927676134L ^ var14)));
                     } else {
                        var16.add(Material.SNOWBALL);
                        var16.add(Material.ENDER_EYE);
                     }

                     fd_6C_704 = EnumSet.copyOf(var16);
                     return;
                  }

                  var8 = var9.charAt(var18);
                  break;
               default:
                  var12[var10++] = var28;
                  if ((var18 += var8) < var11) {
                     var8 = var9.charAt(var18);
                     continue label45;
                  }

                  var9 = "\u0096\u0083êVp«R\u008e5\u001aI\u00adÙÔ\u0004$½ì\bÐ\u0093\u0095Ì\u009e kÉÇ\u0088¢\u009e\u008f\u0003²ºÅñìb#\u0086Ð¸à¥°×OÄQ\u0088r f\u001fÖ\u0087\u0087q\u0013Æ\u0005H^jü±ÊA¹\u007f yßôõ¿\u0002\u001c~\u0010\rùÐÿtLL \u00063°'¬\u008cßÕf#$ì2Ø«ÄE¬y%\u009chXTô}.\t¨iö@";
                  var11 = "\u0096\u0083êVp«R\u008e5\u001aI\u00adÙÔ\u0004$½ì\bÐ\u0093\u0095Ì\u009e kÉÇ\u0088¢\u009e\u008f\u0003²ºÅñìb#\u0086Ð¸à¥°×OÄQ\u0088r f\u001fÖ\u0087\u0087q\u0013Æ\u0005H^jü±ÊA¹\u007f yßôõ¿\u0002\u001c~\u0010\rùÐÿtLL \u00063°'¬\u008cßÕf#$ì2Ø«ÄE¬y%\u009chXTô}.\t¨iö@"
                     .length();
                  var8 = 'X';
                  var18 = -1;
            }

            var20 = var9.substring(++var18, var18 + var8);
            var10001 = 0;
         }
      }
   }

   public C_4D_192(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.margin});
   }

   public static void m_6_1704(String[] var0) {
      fd_8_707 = var0;
   }

   public static String[] m_6_1705() {
      return fd_8_707;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6016;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/4D", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/4D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
