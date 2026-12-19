package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.w;

// $VF: synthetic class
public final class C_19_73 {
   static {
      long var11 = aq.a(-4877831513106262776L, -7555377111834281137L, MethodHandles.lookup().lookupClass()).a(222750825863747L) ^ 49947580807941L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[31];
      int var4 = 0;
      String var5 = "Ê\u001f§\u0083ýª\u0017ëÈêý:Ê\u0010\u008a¼nat\rÓ[_£\u00ado]÷\u0098ý\u0086gg&p×²\u0013\u001bwP:\u0019&\n\u0091(\u000eèf½\u0014)+a\f\u0017\u007f~\u009foE#\u00186ÿã¡Äá\u0001>Íî\u0098(Ø\u0086oÆJÃ6gµ\n\u0089ó\u0097\u007foÍ2Uä\bëð5\u0005ù+Ð\u0089Å\u0010\u0011=°ÓmºR§QK:SY®.Åó\u0095\u001a\u0001\u001e\u0011sx/ÚY\u0093æ$oÀ¯\u009d\\f}¨C\\\u009c£,ã\u0090\u001a\u0084\u00942ì\u0095\u0013\u0004h\u008f·\u0086Ý\u009a^Å\u0013Þ({¨îEÙÔ \u0084Ý\n/é\u001b\u008b\u0098ÆÖ¹§ÅêÞÌ^¶\u009d\t0Ú\u0006ò·ó¬pi\u009d\u0017¡ë\u001b]\u0089\u0018Ùßd\u001fHÐ¨\u007f,\u009büÂìu\u0006\u0013Nù";
      int var6 = "Ê\u001f§\u0083ýª\u0017ëÈêý:Ê\u0010\u008a¼nat\rÓ[_£\u00ado]÷\u0098ý\u0086gg&p×²\u0013\u001bwP:\u0019&\n\u0091(\u000eèf½\u0014)+a\f\u0017\u007f~\u009foE#\u00186ÿã¡Äá\u0001>Íî\u0098(Ø\u0086oÆJÃ6gµ\n\u0089ó\u0097\u007foÍ2Uä\bëð5\u0005ù+Ð\u0089Å\u0010\u0011=°ÓmºR§QK:SY®.Åó\u0095\u001a\u0001\u001e\u0011sx/ÚY\u0093æ$oÀ¯\u009d\\f}¨C\\\u009c£,ã\u0090\u001a\u0084\u00942ì\u0095\u0013\u0004h\u008f·\u0086Ý\u009a^Å\u0013Þ({¨îEÙÔ \u0084Ý\n/é\u001b\u008b\u0098ÆÖ¹§ÅêÞÌ^¶\u009d\t0Ú\u0006ò·ó¬pi\u009d\u0017¡ë\u001b]\u0089\u0018Ùßd\u001fHÐ¨\u007f,\u009büÂìu\u0006\u0013Nù"
         .length();
      byte var3 = 0;

      label243:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var52 = var0;
         var10001 = var4++;
         long var55 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var57 = -1;

         while (true) {
            long var8 = var55;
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
            long var59 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var57) {
               case 0:
                  var52[var10001] = var59;
                  if (var3 >= var6) {
                     int[] var13 = new int[w.values().length];

                     try {
                        var13[w.token.ordinal()] = 1;
                     } catch (NoSuchFieldError var50) {
                     }

                     try {
                        var13[w.pitch.ordinal()] = 2;
                     } catch (NoSuchFieldError var49) {
                     }

                     try {
                        var13[w.weight.ordinal()] = 3;
                     } catch (NoSuchFieldError var48) {
                     }

                     try {
                        var13[w.duration.ordinal()] = 4;
                     } catch (NoSuchFieldError var47) {
                     }

                     try {
                        var13[w.salt.ordinal()] = 5;
                     } catch (NoSuchFieldError var46) {
                     }

                     try {
                        var13[w.offset.ordinal()] = (int)var0[5];
                     } catch (NoSuchFieldError var45) {
                     }

                     try {
                        var13[w.threadCount.ordinal()] = (int)var0[16];
                     } catch (NoSuchFieldError var44) {
                     }

                     try {
                        var13[w.maxValue.ordinal()] = (int)var0[7];
                     } catch (NoSuchFieldError var43) {
                     }

                     try {
                        var13[w.volume.ordinal()] = (int)var0[9];
                     } catch (NoSuchFieldError var42) {
                     }

                     try {
                        var13[w.width.ordinal()] = (int)var0[1];
                     } catch (NoSuchFieldError var41) {
                     }

                     try {
                        var13[w.poolSize.ordinal()] = (int)var0[12];
                     } catch (NoSuchFieldError var40) {
                     }

                     try {
                        var13[w.nonce.ordinal()] = (int)var0[21];
                     } catch (NoSuchFieldError var39) {
                     }

                     try {
                        var13[w.height.ordinal()] = (int)var0[4];
                     } catch (NoSuchFieldError var38) {
                     }

                     try {
                        var13[w.name.ordinal()] = (int)var0[20];
                     } catch (NoSuchFieldError var37) {
                     }

                     try {
                        var13[w.damage.ordinal()] = (int)var0[14];
                     } catch (NoSuchFieldError var36) {
                     }

                     try {
                        var13[w.health.ordinal()] = (int)var0[28];
                     } catch (NoSuchFieldError var35) {
                     }

                     try {
                        var13[w.session.ordinal()] = (int)var0[24];
                     } catch (NoSuchFieldError var34) {
                     }

                     try {
                        var13[w.interval.ordinal()] = (int)var0[25];
                     } catch (NoSuchFieldError var33) {
                     }

                     try {
                        var13[w.threshold.ordinal()] = (int)var0[2];
                     } catch (NoSuchFieldError var32) {
                     }

                     try {
                        var13[w.angle.ordinal()] = (int)var0[15];
                     } catch (NoSuchFieldError var31) {
                     }

                     try {
                        var13[w.priority.ordinal()] = (int)var0[30];
                     } catch (NoSuchFieldError var30) {
                     }

                     try {
                        var13[w.delay.ordinal()] = (int)var0[17];
                     } catch (NoSuchFieldError var29) {
                     }

                     try {
                        var13[w.length.ordinal()] = (int)var0[0];
                     } catch (NoSuchFieldError var28) {
                     }

                     try {
                        var13[w.seed.ordinal()] = (int)var0[6];
                     } catch (NoSuchFieldError var27) {
                     }

                     try {
                        var13[w.count.ordinal()] = (int)var0[26];
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        var13[w.padding.ordinal()] = (int)var0[22];
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        var13[w.scale.ordinal()] = (int)var0[10];
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        var13[w.size.ordinal()] = (int)var0[11];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        var13[w.digest.ordinal()] = (int)var0[23];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        var13[w.speed.ordinal()] = (int)var0[19];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        var13[w.chunkSize.ordinal()] = (int)var0[18];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        var13[w.depth.ordinal()] = (int)var0[3];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        var13[w.margin.ordinal()] = (int)var0[29];
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        var13[w.yaw.ordinal()] = (int)var0[8];
                     } catch (NoSuchFieldError var17) {
                     }

                     try {
                        var13[w.color.ordinal()] = (int)var0[27];
                     } catch (NoSuchFieldError var16) {
                     }

                     try {
                        var13[w.capacity.ordinal()] = (int)var0[13];
                     } catch (NoSuchFieldError var15) {
                     }

                     fd_6_201 = var13;
                     return;
                  }
                  break;
               default:
                  var52[var10001] = var59;
                  if (var3 < var6) {
                     continue label243;
                  }

                  var5 = "8Æ`@\u0015Jo\u0000z\u0000ñ$\u001c\u0011ÒÞ";
                  var6 = "8Æ`@\u0015Jo\u0000z\u0000ñ$\u001c\u0011ÒÞ".length();
                  var3 = 0;
            }

            byte var54 = var3;
            var3 += 8;
            var7 = var5.substring(var54, var3).getBytes("ISO-8859-1");
            var52 = var0;
            var10001 = var4++;
            var55 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var57 = 0;
         }
      }
   }
}
