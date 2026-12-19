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
import me.rerere.matrix._.n;
import me.rerere.matrix._.oa;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerMoveEvent;

public class C_47_186 extends kf {
   private int fd_3_634;
   private long fd_7_635;
   private boolean fd_6g_636;
   private long fd_6C_637;
   private static boolean fd_9_638;
   private int fd_6x_639;
   private int fd_8_640;
   private long fd_6y_641;
   private static final long a = aq.a(3738501630892214025L, 7696904568295312419L, MethodHandles.lookup().lookupClass()).a(150563434694229L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 58318197498370L;
      long var6 = var4 ^ 32511690965198L;
      long var8 = var4 ^ 89582773335190L;
      long var10 = (var4 ^ 39934026850558L) >>> 8;
      int var12 = (int)((var4 ^ 39934026850558L) << 56 >>> 56);
      long var13 = var4 ^ 104803471745381L;
      boolean var15 = false;
      if (la.m_6_3048(var3, var13)) {
         long var16 = System.currentTimeMillis() - this.fd_6C_637;
         if (fd_9_638 && var16 < e(8163, 8926511957740084294L ^ var4)) {
            if (++this.fd_8_640 >= 3) {
               String var10001 = b(3988, 7114146766399750829L ^ var4);
               Object[] var10005 = new Object[]{null, var6};
               var10005[0] = var16;
               this.h(var10001, m_0_1646(var10005), d(3712, 3423734231889517081L ^ var4));
               var15 = true;
            }
         } else {
            this.fd_8_640 = d(14665, 5317740978837302739L ^ var4);
         }

         this.fd_6C_637 = System.currentTimeMillis();
      }

      if (var1 == Client.PLAYER_DIGGING) {
         DiggingAction var19 = ((WrapperPlayClientPlayerDigging)var3).getAction();
         if (var19 == DiggingAction.RELEASE_USE_ITEM) {
            long var17 = System.currentTimeMillis() - this.fd_7_635;
            if (fd_9_638
               && var17 < e(492, 6180022068715242056L ^ var4)
               && this.h().z().getItemInHand().getType().name().endsWith(b(10369, 7471287347525379514L ^ var4))
               && this.h().m_h_R17().m_4_3211(me.rerere.matrix._.n.size, var10, (byte)var12)) {
               String var20 = b(25286, 6541141578356666364L ^ var4);
               Object[] var21 = new Object[]{null, var8};
               var21[0] = var17;
               this.h(var20, m_4_1645(var21), 2);
               this.fd_6g_636 = (boolean)d(7705, 1209188093433744007L ^ var4);
            }

            this.fd_7_635 = System.currentTimeMillis();
            this.fd_6x_639++;
         }
      }

      return var15;
   }

   public C_47_186(mk var1) {
      long var2 = a ^ 14128204983342L;
      super(var1);
      this.fd_8_640 = d(14665, 5317714242528551935L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.chunkSize});
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 133261116340841L;
      if (this.fd_6g_636) {
         this.fd_6g_636 = (boolean)d(811, 6555806241634701276L ^ var4);
         if (oa.x(var1.getPlayer())) {
            var1.setTo(var2);
         }
      }
   }

   @Override
   public void x() {
      long var1 = a ^ 76342359919044L;
      if (System.currentTimeMillis() - this.fd_6y_641 >= e(8384, 2459490051899967648L ^ var1)) {
         if (this.fd_3_634 > d(3793, 5526495389734252938L ^ var1) && this.fd_6x_639 > d(28246, 8856759420945387784L ^ var1)) {
            this.h(b(14363, 2238422385827274464L ^ var1), b(14064, 7161350993593290766L ^ var1), d(23720, 1926825760027370481L ^ var1));
         }

         this.fd_6y_641 = System.currentTimeMillis();
         this.fd_6x_639 = d(14665, 5317653136359163413L ^ var1);
         this.fd_3_634 = d(14665, 5317653136359163413L ^ var1);
      }
   }

   public void m_6_1647() {
      long var1 = a ^ 46140459495309L;
      fd_9_638 = this.h().getBoolean(b(4065, 3560826822951063376L ^ var1), true);
   }

   static {
      long var22 = a ^ 20746322643391L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[8];
      int var29 = 0;
      String var28 = "-aï\u0088#6vÐò\u0092\u0098*Äçà3jÓ\u0001GØ\u0081\u007frÃØùQ/E\u0014\u0015@\u008eéÜ°l$éf\u0013/ýIï¿n¥þ\u0014¿\u0013)ô*XÃ÷\n 6-¬çøIÝÉLpiPöÔ14¿k3H\u009f8ÜqDê\u0089â¤zÿP\u0010\b¼õX$\u0088ù\u008c±\u0082G8®ó§\u00048{y§Í\u0089)3\u0092*\u0006\u0012ÅÏ°\u009fÈ\u0007H\u000b{\u0090ï7ýë\"y\u0096hÍ6¨4-\rææhi^\u000bÆÀzü¤á0Èi_\u0091\u0080Þô¥W\u0090éGhd{x-\u0016W \u0000\u0081R\u0001ß\u009e\u0092\u0018ëÁómÏ\u0011'FÇG4\u001a\u0080\u009bè\u0085\u009eæ\u008dåS\u007f\u0097G \u0090þ \u009aÍäpD?\u0010k9§·Ø\u0096L$§Ç·Zw¸Ò|Kd\u0006\u008dJ\u0083H½ú¼\u0010åÃTK\t-Â\u0019æfºÂçÎ{ó÷Ç\u00ad\u000fL\f§ç~öÊ\\\u001b/»\u0018\u0085wj×\u0080VC³¨\nÃ!>Ô1«eÏK\u001b< h\bë K\u0096×}\"\u009d\u008bÆl\t";
      int var30 = "-aï\u0088#6vÐò\u0092\u0098*Äçà3jÓ\u0001GØ\u0081\u007frÃØùQ/E\u0014\u0015@\u008eéÜ°l$éf\u0013/ýIï¿n¥þ\u0014¿\u0013)ô*XÃ÷\n 6-¬çøIÝÉLpiPöÔ14¿k3H\u009f8ÜqDê\u0089â¤zÿP\u0010\b¼õX$\u0088ù\u008c±\u0082G8®ó§\u00048{y§Í\u0089)3\u0092*\u0006\u0012ÅÏ°\u009fÈ\u0007H\u000b{\u0090ï7ýë\"y\u0096hÍ6¨4-\rææhi^\u000bÆÀzü¤á0Èi_\u0091\u0080Þô¥W\u0090éGhd{x-\u0016W \u0000\u0081R\u0001ß\u009e\u0092\u0018ëÁómÏ\u0011'FÇG4\u001a\u0080\u009bè\u0085\u009eæ\u008dåS\u007f\u0097G \u0090þ \u009aÍäpD?\u0010k9§·Ø\u0096L$§Ç·Zw¸Ò|Kd\u0006\u008dJ\u0083H½ú¼\u0010åÃTK\t-Â\u0019æfºÂçÎ{ó÷Ç\u00ad\u000fL\f§ç~öÊ\\\u001b/»\u0018\u0085wj×\u0080VC³¨\nÃ!>Ô1«eÏK\u001b< h\bë K\u0096×}\"\u009d\u008bÆl\t"
         .length();
      char var27 = ' ';
      int var35 = -1;

      label72:
      while (true) {
         String var36 = var28.substring(++var35, var35 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var36.getBytes("ISO-8859-1"));
            String var50 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var50;
                  if ((var35 += var27) >= var30) {
                     f = var31;
                     g = new String[8];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[7];
                     int var14 = 0;
                     String var15 = "gi\nI\u0019\u0083*${Cj\u0096pÎ;\u0014\u0087¢\u0018S}\u009aW\u0017&çÔ\u0088ñ\u0087\u0097\u0083§\u0003È\u0082¶B[\\";
                     int var16 = "gi\nI\u0019\u0083*${Cj\u0096pÎ;\u0014\u0087¢\u0018S}\u009aW\u0017&çÔ\u0088ñ\u0087\u0097\u0083§\u0003È\u0082¶B[\\".length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var39 = var17;
                        var10001 = var14++;
                        long var54 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var19 = var54;
                           byte[] var21 = var11.doFinal(
                              new byte[]{
                                 (byte)(var19 >>> 56),
                                 (byte)(var19 >>> 48),
                                 (byte)(var19 >>> 40),
                                 (byte)(var19 >>> 32),
                                 (byte)(var19 >>> 24),
                                 (byte)(var19 >>> 16),
                                 (byte)(var19 >>> 8),
                                 (byte)var19
                              }
                           );
                           long var62 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var39[var10001] = var62;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[7];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[3];
                                    int var3 = 0;
                                    String var4 = "c\u001e\u0082|²-\u0013v6¥ðÿ)³Í¢Ç\u0002Ð\u000b\u0087È¾v";
                                    int var5 = "c\u001e\u0082|²-\u0013v6¥ðÿ)³Í¢Ç\u0002Ð\u000b\u0087È¾v".length();
                                    byte var2 = 0;

                                    do {
                                       int var47 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var47, var2).getBytes("ISO-8859-1");
                                       var47 = var3++;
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
                                       var62 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var61 = -1;
                                       var6[var47] = var62;
                                    } while (var2 < var5);

                                    p = var6;
                                    q = new Long[3];
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "`\u0098_\u008c ¾Iÿk÷þüÚ²ls";
                                 var16 = "`\u0098_\u008c ¾Iÿk÷þüÚ²ls".length();
                                 var13 = 0;
                           }

                           byte var46 = var13;
                           var13 += 8;
                           var18 = var15.substring(var46, var13).getBytes("ISO-8859-1");
                           var39 = var17;
                           var10001 = var14++;
                           var54 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var50;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label72;
                  }

                  var28 = "ïP'>\u0087UíhÓ³ù;\u0006®}\u0099 +'}\u0095È\u0084MõÓ^GàÊ¯i2ÕÝ\u0086ÿ°ù\u0000+i~};\u0003dQ\u0011";
                  var30 = "ïP'>\u0087UíhÓ³ù;\u0006®}\u0099 +'}\u0095È\u0084MõÓ^GàÊ¯i2ÕÝ\u0086ÿ°ù\u0000+i~};\u0003dQ\u0011".length();
                  var27 = 16;
                  var35 = -1;
            }

            var36 = var28.substring(++var35, var35 + var27);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18348;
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
            throw new RuntimeException("me/rerere/matrix/_/47", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/47" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7693;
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
            throw new RuntimeException("me/rerere/matrix/_/47", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/47" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18741;
      if (q[var3] == null) {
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
         long var5 = p[var3];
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
         Object[] var9 = (Object[])r.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/47", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         q[var3] = var15;
      }

      return q[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/47" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
