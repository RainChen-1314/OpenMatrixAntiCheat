package me.rerere.matrix.C__;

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
import me.rerere.matrix._.aq;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.jb;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.km;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.ta;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerMoveEvent;

public class C_4O_203 extends kf {
   private static final long a = aq.a(-8078294927288980684L, 8570818901403558819L, MethodHandles.lookup().lookupClass()).a(271992532730999L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long l;

   public C_4O_203(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.chunkSize});
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 57475648010224L;
      long var6 = var4 ^ 48074936678305L;
      long var8 = (var4 ^ 118647976940458L) >>> 8;
      int var10 = (int)((var4 ^ 118647976940458L) << 56 >>> 56);
      long var11 = var4 ^ 112764237789492L;
      long var13 = var4 ^ 133497396318403L;
      boolean var15 = oa.x(var1.getPlayer());
      Player var16 = var1.getPlayer();
      if (var16.getGameMode() == GameMode.SURVIVAL || var16.getGameMode() == GameMode.ADVENTURE) {
         if (var15
            && var2.getY() % 1.0 == 0.0
            && var3.getY() % 1.0 == 0.0
            && var3.getY() == var2.getY()
            && (
               var2.getBlock().getRelative(BlockFace.DOWN).getType() == Material.CACTUS
                  || var3.getBlock().getRelative(BlockFace.DOWN).getType() == Material.CACTUS
            )) {
            Block var17 = var3.getBlock().getRelative(BlockFace.DOWN);
            boolean var18 = false;

            for (BlockFace var22 : rb.fd_1_1652) {
               if (jb.h(jb.m_6_2899(var17.getRelative(var22), var6, fb.angle)) == var3.getY()) {
                  var18 = true;
                  break;
               }
            }

            if (!var18 && var16.getVelocity().getY() < 0.0) {
               this.h(b(8975, 2948427479648672695L ^ var4), b(20926, 3996455432734566661L ^ var4), (int)l);
               var16.damage(2.0);
            }
         }

         if (w.x(w.salt) && var15 && var3.getY() >= var2.getY() && var2.getBlock().getRelative(BlockFace.DOWN).getType() == Material.SWEET_BERRY_BUSH) {
            boolean var23 = false;

            for (Block var25 : ta.m_6_3548(var2, var8, (byte)var10)) {
               if (var25.getType() != Material.AIR && var25.getType() != Material.SWEET_BERRY_BUSH) {
                  var23 = true;
                  break;
               }
            }

            if (!var23) {
               this.h(b(10192, 3443776716711698282L ^ var4), m_0_1772(new Object[]{km.m_6_3004(var2, var11), var13}), 5);
               var1.setTo(var1.getFrom().clone());
            }
         }
      }
   }

   static {
      long var5 = a ^ 53358158977055L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "0äyéãÕ¶±\u00190+\u001aµ;¸Bþ\u007f~¶\u008ab\u007f\u001f\u009f\u0012YP 9\u0083\u008a ½h;~\u008bò\\ð»\u001e\nÔöÿP\ry´¨Ài!¦\u0090o»6¬Ô\u008fwÍ";
      int var13 = "0äyéãÕ¶±\u00190+\u001aµ;¸Bþ\u007f~¶\u008ab\u007f\u001f\u009f\u0012YP 9\u0083\u008a ½h;~\u008bò\\ð»\u001e\nÔöÿP\ry´¨Ài!¦\u0090o»6¬Ô\u008fwÍ"
         .length();
      char var10 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = b(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     f = var14;
                     g = new String[4];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 171809857542037642L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     l = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "\u0095¶îdA\u00982\u0096\u0007ûøH\u0092!\u0010¯ªû]ÀÊeqç\u00835¶ÇáE\u001e\u0018\u000f\u001eû&Oh`m )º\u0099-öÇ\u0012K¿û¢q\u0007o¡ÎA¥ûd\u001eÉ\u0010ý\u008eF\u0084\u0016¤û\u0096¥";
                  var13 = "\u0095¶îdA\u00982\u0096\u0007ûøH\u0092!\u0010¯ªû]ÀÊeqç\u00835¶ÇáE\u001e\u0018\u000f\u001eû&Oh`m )º\u0099-öÇ\u0012K¿û¢q\u0007o¡ÎA¥ûd\u001eÉ\u0010ý\u008eF\u0084\u0016¤û\u0096¥"
                     .length();
                  var10 = '(';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27201;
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
            throw new RuntimeException("me/rerere/matrix/_/4O", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4O" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
