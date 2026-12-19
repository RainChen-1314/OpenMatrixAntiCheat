package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix.api.HackType;

// $VF: synthetic class
public final class C_60_244 {
   private static Matrix[] fd_2_972;

   static {
      long var11 = aq.a(-6635606366816944686L, -7600383925812561838L, MethodHandles.lookup().lookupClass()).a(229949052276221L) ^ 87259172049108L;
      if (m_6_2011() == null) {
         m_6_2010(new Matrix[5]);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[10];
      int var4 = 0;
      String var5 = "´ W\u0087\u008b²¿\u009e&ðä\u0081±Iá\u008e\t\u0017³ _IwA<ïxôRê0Æ\u008b\u0000\u0093®ØØàè²aÐ\u00890(c\u009dH\u0018q®\"OÍ^¦n]\u0019Í]=¦";
      int var6 = "´ W\u0087\u008b²¿\u009e&ðä\u0081±Iá\u008e\t\u0017³ _IwA<ïxôRê0Æ\u008b\u0000\u0093®ØØàè²aÐ\u00890(c\u009dH\u0018q®\"OÍ^¦n]\u0019Í]=¦".length();
      byte var3 = 0;

      label121:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var31 = var0;
         var10001 = var4++;
         long var34 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var8 = var34;
            byte[] var10 = var1.doFinal(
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
            long var38 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var36) {
               case 0:
                  var31[var10001] = var38;
                  if (var3 >= var6) {
                     int[] var13 = new int[HackType.values().length];

                     try {
                        var13[HackType.KILLAURA.ordinal()] = 1;
                     } catch (NoSuchFieldError var29) {
                     }

                     try {
                        var13[HackType.CLICK.ordinal()] = 2;
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        var13[HackType.HITBOX.ordinal()] = 3;
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        var13[HackType.MOVE.ordinal()] = 4;
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        var13[HackType.BADPACKETS.ordinal()] = 5;
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        var13[HackType.DELAY.ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        var13[HackType.BLOCK.ordinal()] = (int)var0[8];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        var13[HackType.SCAFFOLD.ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        var13[HackType.VELOCITY.ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        var13[HackType.CHAT.ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        var13[HackType.INTERACT.ordinal()] = (int)var0[9];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        var13[HackType.PHASE.ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        var13[HackType.AUTOBOT.ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        var13[HackType.ELYTRA.ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        var13[HackType.VEHICLE.ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var15) {
                     }

                     fd_6_971 = var13;
                     return;
                  }
                  break;
               default:
                  var31[var10001] = var38;
                  if (var3 < var6) {
                     continue label121;
                  }

                  var5 = "0\u009a\u0090\u0002!Åìâ\u008cÝJ\"ÍÚÉ×";
                  var6 = "0\u009a\u0090\u0002!Åìâ\u008cÝJ\"ÍÚÉ×".length();
                  var3 = 0;
            }

            byte var33 = var3;
            var3 += 8;
            var7 = var5.substring(var33, var3).getBytes("ISO-8859-1");
            var31 = var0;
            var10001 = var4++;
            var34 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var36 = 0;
         }
      }
   }

   public static void m_6_2010(Matrix[] var0) {
      fd_2_972 = var0;
   }

   public static Matrix[] m_6_2011() {
      return fd_2_972;
   }
}
