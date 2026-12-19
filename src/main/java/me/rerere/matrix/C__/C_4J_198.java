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
import me.rerere.matrix._.mk;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientChatMessage;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPluginMessage;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class C_4J_198 extends kf {
   private long fd_9_743;
   private static final long a = aq.a(-3726254813538746756L, 7761841233941258005L, MethodHandles.lookup().lookupClass()).a(215569718944960L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long l;
   private static final long m;

   public C_4J_198(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.capacity});
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 112825298869687L;
      boolean var6 = false;
      if (var1 == Client.PLUGIN_MESSAGE && w.z(w.weight)) {
         WrapperPlayClientPluginMessage var8 = new WrapperPlayClientPluginMessage(var2);
         String var7 = var8.getChannelName();
         if (var7.equalsIgnoreCase(b(25121, 5475445887747776702L ^ var4)) || var7.equalsIgnoreCase(b(31743, 6371955267166042469L ^ var4))) {
            if (System.currentTimeMillis() - this.fd_9_743 < m) {
               var6 = true;
            }

            this.fd_9_743 = System.currentTimeMillis();
         }
      }

      if (var1 == Client.CHAT_MESSAGE) {
         String var9 = new WrapperPlayClientChatMessage(var2).getMessage();
         if ((var9.startsWith(b(30968, 2751231541744400996L ^ var4)) || var9.startsWith(b(28581, 2383956425516019004L ^ var4)))
            && var9.contains(b(30988, 8785706190823750548L ^ var4))) {
            var6 = true;
            this.h(b(16692, 3244905607306036143L ^ var4), b(21636, 3821029582521947674L ^ var4), (int)l);
         }
      }

      return var6;
   }

   static {
      long var10 = a ^ 13469260558340L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var10 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[7];
      int var17 = 0;
      String var16 = "Ýaå+¯[Gq¾\fº£;í4Ê\u009bÒ%dÀ¦\u001auðÇõàóeP\u0084\u0018\u00193±\u009at÷f¡)\u001dciWÊ\u0085Ø!©\u00adÓV\u0093\u001a%\u0010)\u0006« Të¢GK÷-àp9\u000fL\u0010ðù¬\"\u001b\u0002{%Cû\u0083\u0084\u0019_w,(³WÄÂ¤ËÛ\u0088ñ\u0018Í\fý0}Ù]í\rDB¥I#ÄX\u0081\n¸Ù\u0013ED\u0099ü\u000f x\u001e½";
      int var18 = "Ýaå+¯[Gq¾\fº£;í4Ê\u009bÒ%dÀ¦\u001auðÇõàóeP\u0084\u0018\u00193±\u009at÷f¡)\u001dciWÊ\u0085Ø!©\u00adÓV\u0093\u001a%\u0010)\u0006« Të¢GK÷-àp9\u000fL\u0010ðù¬\"\u001b\u0002{%Cû\u0083\u0084\u0019_w,(³WÄÂ¤ËÛ\u0088ñ\u0018Í\fý0}Ù]í\rDB¥I#ÄX\u0081\n¸Ù\u0013ED\u0099ü\u000f x\u001e½"
         .length();
      char var15 = ' ';
      int var22 = -1;

      label49:
      while (true) {
         String var23 = var16.substring(++var22, var22 + var15);
         byte var10001 = -1;

         while (true) {
            byte[] var20 = var12.doFinal(var23.getBytes("ISO-8859-1"));
            String var33 = b(var20).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var33;
                  if ((var22 += var15) >= var18) {
                     f = var19;
                     g = new String[7];
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var10 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var7 = 1426381361309195373L;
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
                     long var37 = (var9[0] & 255L) << 56
                        | (var9[1] & 255L) << 48
                        | (var9[2] & 255L) << 40
                        | (var9[3] & 255L) << 32
                        | (var9[4] & 255L) << 24
                        | (var9[5] & 255L) << 16
                        | (var9[6] & 255L) << 8
                        | var9[7] & 255L;
                     var10001 = -1;
                     l = var37;
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var10 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 610903527829536573L;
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
                     long var39 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     m = var39;
                     return;
                  }

                  var15 = var16.charAt(var22);
                  break;
               default:
                  var19[var17++] = var33;
                  if ((var22 += var15) < var18) {
                     var15 = var16.charAt(var22);
                     continue label49;
                  }

                  var16 = "q©ùÃÜ\u0089^Ñu\u0017õs}U\u001btø\u0087¯ü!ÃÎ\u0014RE\u001ds¯0m×\u0010â\u007f\u0017ÎP\u009bD*Î¬\u008f(QHPÐ";
                  var18 = "q©ùÃÜ\u0089^Ñu\u0017õs}U\u001btø\u0087¯ü!ÃÎ\u0014RE\u001ds¯0m×\u0010â\u007f\u0017ÎP\u009bD*Î¬\u008f(QHPÐ".length();
                  var15 = ' ';
                  var22 = -1;
            }

            var23 = var16.substring(++var22, var22 + var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2059;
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
            throw new RuntimeException("me/rerere/matrix/_/4J", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4J" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
