package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPositionAndRotation;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class sn extends kf {
   private long fd_3_1692;
   private long fd_6C_1693;
   @NotNull
   private static final Set fd_9_1694;
   private float fd_7_1695;
   private float fd_8_1696;
   public static boolean threshold;
   private static String fd_6y_1697;
   private static final long a = aq.a(-632430990506846706L, 2526031249632065116L, MethodHandles.lookup().lookupClass()).a(14777951070423L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Long[] m;
   private static final Map n;

   public sn(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.scale});
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 75425456025808L;
      if (var1 == Client.PLAYER_ROTATION || var1 == Client.PLAYER_POSITION_AND_ROTATION) {
         WrapperPlayClientPlayerPositionAndRotation var6 = (WrapperPlayClientPlayerPositionAndRotation)var3;
         float var7 = var6.getYaw();
         float var8 = var6.getPitch();
         if (var8 == this.fd_7_1695
            && var7 == this.fd_8_1696
            && System.currentTimeMillis() - this.fd_6C_1693 > d(10262, 27141832998825201L ^ var4) + this.h().m_9_R1(new Object[0])) {
            Player var9 = this.h().z();
            if (!var9.isInsideVehicle()) {
               this.fd_3_1692 = System.currentTimeMillis();
            }
         }

         this.fd_8_1696 = var7;
         this.fd_7_1695 = var8;
      }

      return false;
   }

   @Override
   public void h(@NotNull PlayerTeleportEvent var1) {
      this.fd_6C_1693 = System.currentTimeMillis();
   }

   public void m_6_3541(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 130361413386828L;
      if (System.currentTimeMillis() - this.fd_3_1692 < d(29398, 6092609458447127982L ^ var5)
         && this.h().m_h_R17().ordinal() < me.rerere.matrix._.n.depth.ordinal()) {
         Player var9 = var3.getPlayer();
         if (ja.n(var9.getLocation().getBlock().getType())
            && rb.m_8_3406(var9)
            && !rb.m_5_3403(var9)
            && !rb.m_0_3409(var9)
            && !fd_9_1694.contains(var9.getLocation().getBlock().getRelative(BlockFace.DOWN).getType())
            && threshold) {
            String var10001 = b(25336, 5246581595139979890L ^ var5);
            float var10002 = cj.h(this.fd_8_1696);
            Object[] var10006 = new Object[]{null, null, cj.h(this.fd_7_1695)};
            var10006[1] = var7;
            var10006[0] = var10002;
            this.h(var10001, m_0_3542(var10006), 5);
         }
      }
   }

   static {
      long var20 = a ^ 75546434649221L;
      m_6_3543(null);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[6];
      int var16 = 0;
      String var15 = "ï¨\u000ea\u0011FþOûÀÐúîúÔ\u0007(R\"[v\u0093¡õ\u0001À&+%ê\"ù3¡'«ÄBóð\u008cà\u0089<sÌÔ±@øðOûÒ>õ\f [.\u009f 7E~d\rVIÕuÝ\u0003GÁ§Í¯âÌàN\r,\nHO\u009d \u000e\u0010F\by¹Ø>\u0096é\r\u0096tè¸B\u009cý";
      int var17 = "ï¨\u000ea\u0011FþOûÀÐúîúÔ\u0007(R\"[v\u0093¡õ\u0001À&+%ê\"ù3¡'«ÄBóð\u008cà\u0089<sÌÔ±@øðOûÒ>õ\f [.\u009f 7E~d\rVIÕuÝ\u0003GÁ§Í¯âÌàN\r,\nHO\u009d \u000e\u0010F\by¹Ø>\u0096é\r\u0096tè¸B\u009cý"
         .length();
      char var14 = 16;
      int var23 = -1;

      label52:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var33;
                  if ((var23 += var14) >= var17) {
                     f = var18;
                     g = new String[6];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "ZÑ\u009cø}\u008d«C\u0088\u009c\u0094ÅJC'\u0090";
                     int var5 = "ZÑ\u009cø}\u008d«C\u0088\u009c\u0094ÅJC'\u0090".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)(var8 >>> 56),
                              (byte)(var8 >>> 48),
                              (byte)(var8 >>> 40),
                              (byte)(var8 >>> 32),
                              (byte)(var8 >>> 24),
                              (byte)(var8 >>> 16),
                              (byte)(var8 >>> 8),
                              (byte)var8
                           }
                        );
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     l = var6;
                     m = new Long[2];
                     if (w.x() == w.token) {
                        fd_9_1694 = Collections.unmodifiableSet(
                           EnumSet.of(
                              (Material)Objects.requireNonNull(Material.getMaterial(b(15033, 8914627701697138170L ^ var20))),
                              (Material)Objects.requireNonNull(Material.getMaterial(b(7475, 4500543731466529395L ^ var20))),
                              (Material)Objects.requireNonNull(Material.getMaterial(b(26213, 3084619531419881762L ^ var20))),
                              Material.CHEST,
                              Material.ANVIL
                           )
                        );
                     } else {
                        fd_9_1694 = Collections.emptySet();
                     }

                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var33;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label52;
                  }

                  var15 = "oªÞ\u0095¥\u008dâh\u009f¤¥Iî\b\"Û\u009fù\u001dG¢Ú\u0088dÎ\rÃhfê\u0018¤\u007f°\u0012n\u0094á}Ì ~Mû«\u00989EJ´}\u0017\u001a\u0011äù ý\u007f\u0098¯\u0082´Å÷V>É¼Æ\u0014\u009c\u0093";
                  var17 = "oªÞ\u0095¥\u008dâh\u009f¤¥Iî\b\"Û\u009fù\u001dG¢Ú\u0088dÎ\rÃhfê\u0018¤\u007f°\u0012n\u0094á}Ì ~Mû«\u00989EJ´}\u0017\u001a\u0011äù ý\u007f\u0098¯\u0082´Å÷V>É¼Æ\u0014\u009c\u0093"
                     .length();
                  var14 = '(';
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
   }

   public static void m_6_3543(String var0) {
      fd_6y_1697 = var0;
   }

   public static String m_6_3544() {
      return fd_6y_1697;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12678;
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
            throw new RuntimeException("me/rerere/matrix/_/sn", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/sn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3703;
      if (m[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = l[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = (Object[])n.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/sn", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         m[var3] = var15;
      }

      return m[var3];
   }

   private static long d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = d(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/sn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
