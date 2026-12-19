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
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.la;
import me.rerere.matrix._.mk;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPositionAndRotation;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;

public class C_4Q_205 extends kf {
   private boolean fd_9_768;
   private long fd_8_769;
   private static final long a = aq.a(4877325252022980564L, -9184102716093958921L, MethodHandles.lookup().lookupClass()).a(5472439816967L);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Long[] m;
   private static final Map n;

   public static boolean m_0_R0(Object[] var0) {
      double var1 = (Double)var0[0];
      return Double.NEGATIVE_INFINITY < var1 & var1 < Double.POSITIVE_INFINITY;
   }

   public C_4Q_205(mk var1) {
      long var2 = a ^ 40347813510996L;
      super(var1);
      this.fd_9_768 = (boolean)b(11825, 4671976023919623725L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.capacity});
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 130963806195652L;
      long var6 = var4 ^ 7854010901175L;
      long var8 = var4 ^ 135049989229567L;
      if (la.t(var1) && !la.m_0_3034(var1, var6)) {
         WrapperPlayClientPlayerPositionAndRotation var10 = (WrapperPlayClientPlayerPositionAndRotation)var3;
         double var10000 = var10.getPosition().x;
         double var10001 = var10.getPosition().y;
         Object[] var10004 = new Object[]{null, null, var10.getPosition().z};
         var10004[1] = var10001;
         var10004[0] = var10000;
         if (!m_4_R1(var10004)) {
            if (System.currentTimeMillis() - this.fd_8_769 > d(12304, 5627472852325300197L ^ var4)) {
               System.out.println("[Matrix] Received invalid pos packet!");
               this.fd_8_769 = System.currentTimeMillis();
            }

            this.h("net.crash", m_0_R1(new Object[]{var10.getPosition().toString()}), b(12413, 7908073880422420723L ^ var4));
            this.m_4_R0(new Object[]{var8});
            return true;
         }

         Object[] var10003 = new Object[]{null, var10.getPitch()};
         var10003[0] = var10.getYaw();
         if (!m_5_1782(var10003)) {
            ((WrapperPlayClientPlayerPositionAndRotation)var3).setYaw(0.0F);
            ((WrapperPlayClientPlayerPositionAndRotation)var3).setPitch(0.0F);
            if (System.currentTimeMillis() - this.fd_8_769 > d(6973, 6512281334394838217L ^ var4)) {
               System.out.println("[Matrix] Received invalid look packet!");
               this.fd_8_769 = System.currentTimeMillis();
            }

            this.h("net.crash", "(valid) illegal look packet", b(8156, 1951477781839855441L ^ var4));
            this.m_4_R0(new Object[]{var8});
            return true;
         }
      }

      if (la.h(var1)) {
         WrapperPlayClientPlayerPositionAndRotation var13 = (WrapperPlayClientPlayerPositionAndRotation)var3;
         float var11 = var13.getYaw();
         float var12 = var13.getPitch();
         if (var11 == Float.NEGATIVE_INFINITY) {
            var13.setYaw(0.0F);
            this.h("net.crash", "send illegal look packet: T1", 1);
         }

         if (var12 == Float.NEGATIVE_INFINITY) {
            var13.setPitch(0.0F);
            this.h("net.crash", "send illegal look packet: T2", 1);
         }

         if (var11 >= 100000.0F) {
            var13.setYaw(0.0F);
         }

         if (Math.abs(var12) > 90.0F) {
            var13.setPitch(0.0F);
         }
      }

      return false;
   }

   public static boolean m_5_1782(Object[] var0) {
      float var2 = (Float)var0[0];
      float var1 = (Float)var0[1];
      return m_1_1779(new Object[]{var2}) && m_1_1779(new Object[]{var1}) && !Float.isNaN(var2) && !Float.isNaN(var1);
   }

   public static boolean m_2_1784(Object[] var0) {
      Location var1 = (Location)var0[0];
      double var10000 = var1.getX();
      Object[] var10004 = new Object[]{null, null, var1.getZ()};
      var10004[1] = var1.getY();
      var10004[0] = var10000;
      return m_4_R1(var10004);
   }

   public static boolean m_4_R1(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      double var5 = (Double)var0[2];
      return m_0_R0(new Object[]{var1})
         && m_0_R0(new Object[]{var3})
         && m_0_R0(new Object[]{var5})
         && Math.abs(var1) < 3.0E7
         && Math.abs(var5) < 3.0E7
         && Math.abs(var3) < 3.0E7;
   }

   static {
      long var11 = a ^ 39544569597754L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[4];
      int var16 = 0;
      String var17 = "\u0083Áæ/\u00122Ë)\u009a6ÑÃ\u0095 Kâ";
      int var18 = "\u0083Áæ/\u00122Ë)\u009a6ÑÃ\u0095 Kâ".length();
      byte var15 = 0;

      label41:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var25 = var19;
         var10001 = var16++;
         long var31 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var21 = var31;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var38 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var15 >= var18) {
                     f = var19;
                     g = new Integer[4];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "FV®Ôæ\u0016.C9\u009b«\u0013\u0016©áO";
                     int var5 = "FV®Ôæ\u0016.C9\u009b«\u0013\u0016©áO".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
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
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     l = var6;
                     m = new Long[2];
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var15 < var18) {
                     continue label41;
                  }

                  var17 = "\u00073*Y>Y(\u00018l\u001a[\u00191úÉ";
                  var18 = "\u00073*Y>Y(\u00018l\u001a[\u00191úÉ".length();
                  var15 = 0;
            }

            byte var28 = var15;
            var15 += 8;
            var20 = var17.substring(var28, var15).getBytes("ISO-8859-1");
            var25 = var19;
            var10001 = var16++;
            var31 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10782;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/4Q", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/4Q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19813;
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
            throw new RuntimeException("me/rerere/matrix/_/4Q", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4Q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
