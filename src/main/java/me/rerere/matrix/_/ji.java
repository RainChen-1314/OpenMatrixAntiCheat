package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_0q_54;
import me.rerere.matrix.C__.C_1K_79;
import me.rerere.matrix.C__.C_4I_197;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class ji extends kf {
   public static boolean damage;
   private static final Set fd_9_1440;
   private static String fd_6y_1441;
   private long fd_7_1442;
   private static boolean fd_3_1443;
   private static int[] fd_8_1444;
   private static final long a = aq.a(1778905459244619923L, -8310071959559147191L, MethodHandles.lookup().lookupClass()).a(85202179807472L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long l;
   private static final long m;

   public ji(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.damage});
   }

   @Override
   public void z() {
      long var1 = a ^ 12121387504952L;
      fd_3_1443 = this.h().getBoolean(b(31483, 3680152848773077566L ^ var1), true);
      fd_6y_1441 = this.h().getString(b(21586, 1275567704099812502L ^ var1), b(32743, 1795114481497202470L ^ var1));
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      if (var1 == Client.PLAYER_DIGGING) {
         WrapperPlayClientPlayerDigging var4 = (WrapperPlayClientPlayerDigging)var3;
         if (var4.getAction() == DiggingAction.FINISHED_DIGGING) {
            this.fd_7_1442 = System.currentTimeMillis();
         }
      }

      return false;
   }

   static {
      int[] var10000 = new int[3];
      m_6_2943(var10000);
      long var10 = a ^ 26510598650452L;
      Cipher var12;
      Cipher var23 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var10 << var13 * 8 >>> 56);
      }

      var23.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[12];
      int var17 = 0;
      String var16 = "P\u0017©\u0094ÿ2XÏ\u0097\u0005G\u0003\u0085Lh\r\u0018 Q¤\u008aéY~\u001fÒ\u0081oS\u0093D<KGÍ\u0091\u0001\f\u0002OÏ \u008c\u0015¼gT¤Æ/ÝzMþ\u0094e\u0086\u009c\u0088¦c\u000eÅÈc\u0084\u001dÑ\u0012õ©\u0018Õ\u0087P\u009a'Õ\u0005øåÁ\"iùA\u0093¦\u0016Ý¹\u0016\u008d\u0000MDXTyöMàÂª÷§\u0006´Q`7x¥oD\u0011©¹ã¶\u009e\u001aõðL\u0013ÍõCø3YÐ~7i§¨zp\u0092ÒKç\u008eiÐ£aï\u001f'íÝØ(²zÞ6MÔ·\u0080\u0085æ\u009fÜ;4íÇÛ\u0006Ð\t>ÛàÝ{$C_7?I%\u0091ü\u009dK\u0091\u009cXa\u0010Y2\u0017\u008daP*\u0092ÍH ¼\u0099W[t@ÒÛÚbÁ¦¤M\u0012&¢*\u001e¯I\u0092\u008e/ü(YÒÔ\u0003\n\u000eõ¥\u0014\u008bõ\u0095Ð¿3FÔõ>%o¼Î\bÕþ\u0099\u0090§¥oV\u0013ù!\u0088FJâ\u0093_®%Ï\u0010èËh`º\u0014éo\u0082îÆYWù\u008dh T)\u0002$ÖPlZ\u001c\u007f¶|}ìö\u0085{Î\u0097\u0001Y\u0095Øj`5¿oâ¤p@\u0010M-§\u0094ØdAfud6C\u0017Ój\u0090";
      int var18 = "P\u0017©\u0094ÿ2XÏ\u0097\u0005G\u0003\u0085Lh\r\u0018 Q¤\u008aéY~\u001fÒ\u0081oS\u0093D<KGÍ\u0091\u0001\f\u0002OÏ \u008c\u0015¼gT¤Æ/ÝzMþ\u0094e\u0086\u009c\u0088¦c\u000eÅÈc\u0084\u001dÑ\u0012õ©\u0018Õ\u0087P\u009a'Õ\u0005øåÁ\"iùA\u0093¦\u0016Ý¹\u0016\u008d\u0000MDXTyöMàÂª÷§\u0006´Q`7x¥oD\u0011©¹ã¶\u009e\u001aõðL\u0013ÍõCø3YÐ~7i§¨zp\u0092ÒKç\u008eiÐ£aï\u001f'íÝØ(²zÞ6MÔ·\u0080\u0085æ\u009fÜ;4íÇÛ\u0006Ð\t>ÛàÝ{$C_7?I%\u0091ü\u009dK\u0091\u009cXa\u0010Y2\u0017\u008daP*\u0092ÍH ¼\u0099W[t@ÒÛÚbÁ¦¤M\u0012&¢*\u001e¯I\u0092\u008e/ü(YÒÔ\u0003\n\u000eõ¥\u0014\u008bõ\u0095Ð¿3FÔõ>%o¼Î\bÕþ\u0099\u0090§¥oV\u0013ù!\u0088FJâ\u0093_®%Ï\u0010èËh`º\u0014éo\u0082îÆYWù\u008dh T)\u0002$ÖPlZ\u001c\u007f¶|}ìö\u0085{Î\u0097\u0001Y\u0095Øj`5¿oâ¤p@\u0010M-§\u0094ØdAfud6C\u0017Ój\u0090"
         .length();
      char var15 = 16;
      int var22 = -1;

      label49:
      while (true) {
         String var24 = var16.substring(++var22, var22 + var15);
         byte var10001 = -1;

         while (true) {
            byte[] var20 = var12.doFinal(var24.getBytes("ISO-8859-1"));
            String var34 = b(var20).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var34;
                  if ((var22 += var15) >= var18) {
                     f = var19;
                     g = new String[12];
                     Cipher var5;
                     Cipher var26 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var10 << var6 * 8 >>> 56);
                     }

                     var26.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var7 = 4123396777692881654L;
                     byte[] var9 = var5.doFinal(
                        new byte[]{
                           (byte)(var7 >>> 56),
                           (byte)(var7 >>> 48),
                           (byte)(var7 >>> 40),
                           (byte)(var7 >>> 32),
                           (byte)(var7 >>> 24),
                           (byte)(var7 >>> 16),
                           (byte)(var7 >>> 8),
                           (byte)var7
                        }
                     );
                     long var38 = (var9[0] & 255L) << 56
                        | (var9[1] & 255L) << 48
                        | (var9[2] & 255L) << 40
                        | (var9[3] & 255L) << 32
                        | (var9[4] & 255L) << 24
                        | (var9[5] & 255L) << 16
                        | (var9[6] & 255L) << 8
                        | var9[7] & 255L;
                     var10001 = -1;
                     l = var38;
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var10 << var1 * 8 >>> 56);
                     }

                     var27.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 8479303838423837399L;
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
                     long var40 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     m = var40;
                     fd_9_1440 = Stream.of(Material.values()).filter(var0x -> {
                        long var1x = a ^ 106258988865121L;
                        return !var0x.name().startsWith(b(13642, 4703562892942612185L ^ var1x));
                     }).collect(Collectors.toSet());
                     return;
                  }

                  var15 = var16.charAt(var22);
                  break;
               default:
                  var19[var17++] = var34;
                  if ((var22 += var15) < var18) {
                     var15 = var16.charAt(var22);
                     continue label49;
                  }

                  var16 = "Ó|\u008a\u008e§\u008bú!\u009e\u0093\u007f\u0095\u009b\u008c\u0091\u0086Þ\u0010×ÿ¸èëaÅ!¡\u0018¤¿\u000e#\u0010â\u008eÊ\u0015ç\u0012 _UÈlüVÓ.Õ";
                  var18 = "Ó|\u008a\u008e§\u008bú!\u009e\u0093\u007f\u0095\u009b\u008c\u0091\u0086Þ\u0010×ÿ¸èëaÅ!¡\u0018¤¿\u000e#\u0010â\u008eÊ\u0015ç\u0012 _UÈlüVÓ.Õ"
                     .length();
                  var15 = ' ';
                  var22 = -1;
            }

            var24 = var16.substring(++var22, var22 + var15);
            var10001 = 0;
         }
      }
   }

   public void m_6_2941(long var1, @NotNull BlockBreakEvent var3) {
      long var4 = var1 ^ 19408373898930L;
      long var6 = var1 ^ 39605170386369L;
      long var8 = var1 ^ 117414093966256L;
      long var10 = var1 ^ 58682595963868L;
      long var12 = var1 ^ 123185734348792L;
      long var14 = var1 ^ 35495495941651L;
      if (var3.getClass() == BlockBreakEvent.class) {
         if (fd_3_1443) {
            if (fd_6y_1441.equals(b(23541, 3110523474504825822L ^ var1))) {
               Block var16 = var3.getBlock();
               if (var16.getType() != Material.AIR) {
                  Player var17 = var3.getPlayer();
                  if (var17.getGameMode() != GameMode.CREATIVE) {
                     if (ja.m_7_2896(new Object[]{var16.getType()})) {
                        if (!var17.hasMetadata(b(31803, 7986325442906528799L ^ var1))) {
                           boolean var18 = false;
                           boolean var19 = false;
                           Material var20 = Material.AIR;

                           for (Block var22 : C_1K_79.m_6_723(var4, var17.getLocation(), C_1K_79.m_6_725(var17, var8, this.h()), fd_9_1440, (int)l)) {
                              if (var22.equals(var16)) {
                                 var19 = true;
                                 break;
                              }

                              sb[] var23 = jb.m_6_2899(var22, var12, fb.radius);
                              if (var23.length != 0
                                 && var23.length <= 1
                                 && (!w.x(w.salt) || var22.getType() != Material.SCAFFOLDING)
                                 && var22.getType() != Material.SAND
                                 && (!w.z(w.weight) || !ja.m_6J_2876(new Object[]{var22.getType()}))
                                 && var22.getType() != Material.FIRE
                                 && !ja.n(var22.getType())
                                 && !var22.isLiquid()
                                 && jb.m_6_R0(new Object[]{var23})) {
                                 boolean var24 = false;
                                 if (var22.getType() == Material.COBBLESTONE || var22.getType() == Material.STONE) {
                                    for (BlockFace var28 : rb.fd_1_1652) {
                                       if (var22.getRelative(var28).isLiquid()) {
                                          var24 = true;
                                          break;
                                       }
                                    }

                                    if (var22.getRelative(BlockFace.UP).isLiquid() || var22.getRelative(BlockFace.DOWN).isLiquid()) {
                                       var24 = true;
                                    }
                                 }

                                 if (!var24) {
                                    var18 = true;
                                    var20 = var22.getType();
                                 }
                              }
                           }

                           ItemStack var29 = var17.getItemInHand();
                           boolean var30 = var16.getType() == Material.NETHERRACK
                              && var29 != null
                              && var29.getType() != Material.AIR
                              && var29.getType().name().endsWith(b(5491, 2713109831892301142L ^ var1));
                           if (var29 != null && var29.hasItemMeta() && var29.getItemMeta().hasEnchant(C_0q_54.fd_6_135.m_6_481(new Object[0]))) {
                              int var31 = var29.getEnchantmentLevel(C_0q_54.fd_6_135.m_6_481(new Object[0]));
                              if (var31 > 3) {
                                 var30 = true;
                              }
                           }

                           if (var20 == Material.HOPPER) {
                              var30 = true;
                           }

                           if (System.currentTimeMillis() - this.fd_7_1442 > m) {
                              var30 = true;
                           }

                           if (var17.isInsideVehicle()) {
                              var30 = true;
                           }

                           if (!var19 && !var30 && !C_4I_197.m_6_R1(new Object[]{var10}) && damage) {
                              boolean var32 = this.h(
                                 b(19168, 8091670900120365766L ^ var1), m_0_2939(new Object[]{String.valueOf(var16.getType()), var14}), 0
                              );
                              if (var32) {
                                 var3.setCancelled(true);
                              }
                           }

                           if (var18 && !var30 && !C_4I_197.m_6_R1(new Object[]{var10}) && damage) {
                              if (var20 == var16.getType() && (var20 == Material.STONE || var20 == Material.COBBLESTONE)) {
                                 return;
                              }

                              boolean var33 = this.h(
                                 b(5395, 6001608426219271486L ^ var1),
                                 m_4_2940(new Object[]{var6, var20.name().toLowerCase(), var16.getType().name().toLowerCase()}),
                                 0
                              );
                              if (var33) {
                                 var3.setCancelled(true);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void m_6_2943(int[] var0) {
      fd_8_1444 = var0;
   }

   public static int[] m_6_2944() {
      return fd_8_1444;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10895;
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
            throw new RuntimeException("me/rerere/matrix/_/ji", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ji" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
