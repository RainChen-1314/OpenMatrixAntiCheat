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
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.world.BlockFace;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientHeldItemChange;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerMoveEvent;

public final class uy extends kf {
   private int fd_7_1721;
   @NotNull
   public static final kp radius;
   private boolean fd_9_1722;
   private static boolean fd_8_1723;
   private static int[] fd_3_1724;
   private static final long a = aq.a(6619519639845713387L, -635281552051213505L, MethodHandles.lookup().lookupClass()).a(260699346139510L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   public final void m_5_3635(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_9_1722 = var2;
   }

   public uy(@Nullable mk var1) {
      long var2 = a ^ 20414588034027L;
      super(var1, jv.capacity);
      this.fd_7_1721 = d(27749, 8723040301085180591L ^ var2);
   }

   public final int m_6_3636(Object[] var1) {
      return this.fd_7_1721;
   }

   public final void m_1_3637(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.fd_7_1721 = var2;
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 44643703402403L;
      if (this.fd_9_1722) {
         this.fd_9_1722 = (boolean)d(9614, 4146176431310389005L ^ var4);
         if (oa.x(var1.getPlayer())) {
            var1.setTo(var2);
         }
      }
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 110653036001224L;
      if (!fd_8_1723) {
         return false;
      }

      boolean var6 = false;
      if (var1 == Client.PLAYER_DIGGING) {
         WrapperPlayClientPlayerDigging var7 = new WrapperPlayClientPlayerDigging(var2);
         DiggingAction var8 = var7.getAction();
         if (var8 == DiggingAction.RELEASE_USE_ITEM
            && (
               var7.getBlockFace() != BlockFace.DOWN
                  || var7.getBlockPosition().getX() != 0
                  || var7.getBlockPosition().getY() != 0
                  || var7.getBlockPosition().getZ() != 0
            )) {
            this.h(b(13142, 2997737544739224027L ^ var4), b(5910, 6601783051847228828L ^ var4), 2);
            var2.setCancelled(true);
         }
      }

      if (var1 == Client.HELD_ITEM_CHANGE) {
         WrapperPlayClientHeldItemChange var9 = new WrapperPlayClientHeldItemChange(var2);
         int var11 = var9.getSlot();
         if (var11 == this.fd_7_1721) {
            this.h(b(4993, 495525353213974794L ^ var4), b(25935, 2320432555973029831L ^ var4), 2);
            var2.setCancelled(true);
         }

         this.fd_7_1721 = var11;
      }

      if (la.t(var1)) {
         WrapperPlayClientPlayerFlying var10 = new WrapperPlayClientPlayerFlying(var2);
         if (var10.hasRotationChanged()) {
            float var12 = var10.getLocation().getPitch();
            if (Math.abs(var12) > 90.0F) {
               this.h(b(27059, 5588037110521242426L ^ var4), b(182, 8282359847380994618L ^ var4), d(31176, 38569615372008227L ^ var4));
               var10.getLocation().setPitch(90.0F);
            }
         }
      }

      return var6;
   }

   public final boolean m_0_3639(Object[] var1) {
      return this.fd_9_1722;
   }

   static {
      m_6_3641(null);
      long var11 = a ^ 60687140906005L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[6];
      int var18 = 0;
      String var17 = ";\t¿iY)&àe¤&/\u001däæêõå±7Ê\u00848Y@Æëmc\u0010v\t\u0013Õ\u0091µ´P\u0081`;\u0004åOAR\u0090Kú\u008ba¶\u0002\u001f\nF\u001dº5ï\u001eb½÷\u0087É?\u001c\u0095\u0001\n\f\u0007N\u0006r\u008b©\u0015r÷\u0007µT\u009b\u0016\u001eEx\u0018³ÿµ\u0001µëV¢\u009as¥xANrßÙ½¼\u009di7Z\u0011@ö\u009fÖ¦ñ\u009f\tsJ_\u0083}ÏË$n&µ`ÚÐÛÖ\u0094t±<\u008bu\u008eÜêÀã®\u001e ]\u0012ä\u0099Zí8\u009f\u001aé\u0092©\u0000Áy<\u001bG»ãÈdÒl?î¨";
      int var19 = ";\t¿iY)&àe¤&/\u001däæêõå±7Ê\u00848Y@Æëmc\u0010v\t\u0013Õ\u0091µ´P\u0081`;\u0004åOAR\u0090Kú\u008ba¶\u0002\u001f\nF\u001dº5ï\u001eb½÷\u0087É?\u001c\u0095\u0001\n\f\u0007N\u0006r\u008b©\u0015r÷\u0007µT\u009b\u0016\u001eEx\u0018³ÿµ\u0001µëV¢\u009as¥xANrßÙ½¼\u009di7Z\u0011@ö\u009fÖ¦ñ\u009f\tsJ_\u0083}ÏË$n&µ`ÚÐÛÖ\u0094t±<\u008bu\u008eÜêÀã®\u001e ]\u0012ä\u0099Zí8\u009f\u001aé\u0092©\u0000Áy<\u001bG»ãÈdÒl?î¨"
         .length();
      char var16 = 24;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     f = var20;
                     g = new String[6];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "Æ-kÌQ\u009e4\u0084¼Ò\u0003ÿÓ·\u0099<3óóV\u008aÇ\u001f\f";
                     int var5 = "Æ-kÌQ\u009e4\u0084¼Ò\u0003ÿÓ·\u0099<3óóV\u008aÇ\u001f\f".length();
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
                     m = new Integer[3];
                     radius = new kp(null);
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "Ö© \u0018pf¹0\u000bvÈÞ£,êÔ\u009a¡|e\u00171´'t¹\u000fùG\u000b\u009a´@l£É\u009cÍ79Â\u0010%=+\"kÎv³LÜÿ\u000eºº×¿úM¯¦\u0085\u009e9\u008eON:\u0013À¢ï\u001bÍj!\u00046Ê\u008eñÒ3Æ\u0007£6*Õ\u009c:\u0094\u0092Ê\u000f\u0083";
                  var19 = "Ö© \u0018pf¹0\u000bvÈÞ£,êÔ\u009a¡|e\u00171´'t¹\u000fùG\u000b\u009a´@l£É\u009cÍ79Â\u0010%=+\"kÎv³LÜÿ\u000eºº×¿úM¯¦\u0085\u009e9\u008eON:\u0013À¢ï\u001bÍj!\u00046Ê\u008eñÒ3Æ\u0007£6*Õ\u009c:\u0094\u0092Ê\u000f\u0083"
                     .length();
                  var16 = ' ';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   public static void m_6_3641(int[] var0) {
      fd_3_1724 = var0;
   }

   public static int[] m_6_3642() {
      return fd_3_1724;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16408;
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
            throw new RuntimeException("me/rerere/matrix/_/uy", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/uy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18552;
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
            throw new RuntimeException("me/rerere/matrix/_/uy", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         m[var3] = var15;
      }

      return m[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/uy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
