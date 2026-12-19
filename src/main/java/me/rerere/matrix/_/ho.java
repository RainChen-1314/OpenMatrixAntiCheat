package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_1P_84;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.util.Vector3i;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerBlockPlacement;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.util.Vector;

public class ho extends kf {
   @Nullable
   private C_1P_84 fd_3_1398;
   private boolean fd_7_1399;
   private static boolean fd_6C_1400;
   public static boolean width;
   private int fd_9_1401;
   private static int fd_6g_1402;
   private boolean fd_8_1403;
   private static boolean fd_6y_1404;
   private static final long a = aq.a(1292990243288232899L, -1311718453995882826L, MethodHandles.lookup().lookupClass()).a(176456306954994L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   public ho(mk var1) {
      long var2 = a ^ 127828787008115L;
      super(var1);
      this.fd_7_1399 = (boolean)d(299, 6545810738428156177L ^ var2);
      this.fd_8_1403 = (boolean)d(299, 6545810738428156177L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.scale});
   }

   @Override
   public void x() {
      long var1 = a ^ 19753466467944L;
      long var3 = var1 ^ 101739318053701L;
      if (this.fd_3_1398 != null && this.fd_3_1398.fd_9_237 != null) {
         try {
            this.m_4_R0(new Object[]{var3});
         } catch (Exception var6) {
            Matrix.m_x_R0().getLogger().log(Level.SEVERE, b(12422, 1622894086850383133L ^ var1), var6);
         }

         this.fd_3_1398 = null;
      }
   }

   @Override
   public void h(@NotNull PlayerChangedWorldEvent var1) {
      this.fd_3_1398 = null;
   }

   @Override
   public void z() {
      long var1 = a ^ 34651504065905L;
      fd_6C_1400 = this.h().getBoolean(b(6218, 2211131353620287168L ^ var1), true);
      fd_6g_1402 = this.h().getInt(b(6520, 1459348185636311025L ^ var1), 5);
   }

   public void m_6_2845(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      if (this.fd_7_1399) {
         this.fd_7_1399 = (boolean)d(299, 6545837312096425298L ^ var5);
         var3.setCancelled(true);
      }
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 107286707486126L;
      long var6 = (var4 ^ 93878691450759L) >>> 8;
      int var8 = (int)((var4 ^ 93878691450759L) << 56 >>> 56);
      long var9 = (var4 ^ 121095168373922L) >>> 8;
      int var11 = (int)((var4 ^ 121095168373922L) << 56 >>> 56);
      if (var1 == Client.ENTITY_ACTION) {
         Action var12 = la.m_6_3039(var3, var9, (byte)var11);
         if (var12 == Action.START_SNEAKING) {
            this.fd_8_1403 = (boolean)d(17709, 1116873945641448139L ^ var4);
         }

         if (var12 == Action.STOP_SNEAKING) {
            this.fd_8_1403 = (boolean)d(13059, 6661732977061266657L ^ var4);
         }
      }

      if (la.m_6_3043(var6, var1, (byte)var8)) {
         WrapperPlayClientPlayerBlockPlacement var20 = (WrapperPlayClientPlayerBlockPlacement)var3;
         float var13 = var20.getCursorPosition().x;
         float var14 = var20.getCursorPosition().y;
         float var15 = var20.getCursorPosition().z;
         Vector3i var16 = var20.getBlockPosition();
         Vector var17 = new Vector(var16.getX() + var13, var16.getY() + var14, var16.getZ() + var15);
         boolean var18 = var20.getFace().getModY() == 0;
         if (var18 && var16.getY() != -1 && fd_6C_1400) {
            Player var19 = this.h();
            this.fd_3_1398 = new C_1P_84(var19, this.m_6_2842(new Object[]{var16}), var19.getLocation().clone(), null, var17, this.fd_8_1403);
         }
      }

      return false;
   }

   public void m_6_2847(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3, boolean var4, boolean var5) {
      if (this.fd_3_1398 != null && this.fd_3_1398.fd_9_237 == null) {
         Location var6 = var2.clone();
         var6.setYaw(var3.getYaw());
         var6.setPitch(var3.getPitch());
         this.fd_3_1398.fd_9_237 = var6;
      }
   }

   public static void m_6_2848(boolean var0) {
      fd_6y_1404 = var0;
   }

   public static boolean m_6_2849() {
      return fd_6y_1404;
   }

   public static boolean m_2_2850() {
      boolean var0 = m_6_2849();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_6_2848(true);
      long var11 = a ^ 126749526174693L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "Ïéû)ùIÚ\u0003\u0099,\u009b\u001d\u009fYBU\u0019Â\u008b\u0097\u008c\u0014 F,ÎÐu5HrÚ0!7¶ñF|z\u0003\u0014\u001dTf+Ç\u007fµ\u0091\u0099\u000f\u0000o;I\u000eý\nºÌ\u0091£¿\u001eïìU\u0091\u00ad\u0087\u0091ÛO¶\u007f¶fn=¥ ¦\u008dTþÃ_õÖ\t²\u0081ÂPÐhRåÚø\u0097BÚ0\u008d\u0083dZ\u0012ø\u0012\\? \u0012\u0010vú1\u009c6\u0005ÕäÖIj\bd[\u000b*h!Ü\u0007Ì,êðynaþO\u0090HäÔ\u0012çÛ \u001dä'\f0;â\u0004\nÆ\u0018þ¡rkPWoGî*\u0018Ð\u0018\u0004tï\u009aÆËÎ§\u0080dv\u0084ïS\u0098\rqî\u008añ\u008cÁ²@Ð\u009cM\b}÷jóþeC\u009døÎ\u009d|\tß\u0018÷ß\u00198\u0083AYÕ2\u0004\u001a\u0007\u0098BM_øcÝ\u001a\u0004?Èl\u0018>W\u0014`Ú\u008fð\u0087²\u001cÁå\u0083\u001c{\u009dì`Øì\u0014Ä\u0010r !wéL*M#§»;¡\u0081N\u0010\u009e\u008a\u000f\u0089_<\u001cå\u0014±Í\u0081ç8?\u0096u5";
      int var19 = "Ïéû)ùIÚ\u0003\u0099,\u009b\u001d\u009fYBU\u0019Â\u008b\u0097\u008c\u0014 F,ÎÐu5HrÚ0!7¶ñF|z\u0003\u0014\u001dTf+Ç\u007fµ\u0091\u0099\u000f\u0000o;I\u000eý\nºÌ\u0091£¿\u001eïìU\u0091\u00ad\u0087\u0091ÛO¶\u007f¶fn=¥ ¦\u008dTþÃ_õÖ\t²\u0081ÂPÐhRåÚø\u0097BÚ0\u008d\u0083dZ\u0012ø\u0012\\? \u0012\u0010vú1\u009c6\u0005ÕäÖIj\bd[\u000b*h!Ü\u0007Ì,êðynaþO\u0090HäÔ\u0012çÛ \u001dä'\f0;â\u0004\nÆ\u0018þ¡rkPWoGî*\u0018Ð\u0018\u0004tï\u009aÆËÎ§\u0080dv\u0084ïS\u0098\rqî\u008añ\u008cÁ²@Ð\u009cM\b}÷jóþeC\u009døÎ\u009d|\tß\u0018÷ß\u00198\u0083AYÕ2\u0004\u001a\u0007\u0098BM_øcÝ\u001a\u0004?Èl\u0018>W\u0014`Ú\u008fð\u0087²\u001cÁå\u0083\u001c{\u009dì`Øì\u0014Ä\u0010r !wéL*M#§»;¡\u0081N\u0010\u009e\u008a\u000f\u0089_<\u001cå\u0014±Í\u0081ç8?\u0096u5"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     f = var20;
                     g = new String[10];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "c\u001d\u0080¸ÿ´]$\u001eò+Ù\u0097¶`j9Ô/\u000f\u0012\u0081\u0089|\u000e\\(\u008a\bJ2ø";
                     int var5 = "c\u001d\u0080¸ÿ´]$\u001eò+Ù\u0097¶`j9Ô/\u000f\u0012\u0081\u0089|\u000e\\(\u008a\bJ2ø".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    l = var6;
                                    m = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ò&v¨Øae½«ýK:Ú\"°\r";
                                 var5 = "ò&v¨Øae½«ýK:Ú\"°\r".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "ûf\u009d\u0095CÓ\u0084=Î\u0099\u0001\u0082\u0080õ¬\b\u001cÇÂfÐ1¹·0Ù±zá\u0096jòí\bP¬\u0092-1Î\u0080\u009a!ÊQñM)àß\\Ù¶\u0012I}c\u0015Ú÷m\u008cÈ\u001f\u0080Ñ1áý\u0091 5L";
                  var19 = "ûf\u009d\u0095CÓ\u0084=Î\u0099\u0001\u0082\u0080õ¬\b\u001cÇÂfÐ1¹·0Ù±zá\u0096jòí\bP¬\u0092-1Î\u0080\u009a!ÊQñM)àß\\Ù¶\u0012I}c\u0015Ú÷m\u008cÈ\u001f\u0080Ñ1áý\u0091 5L"
                     .length();
                  var16 = 24;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7365;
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
            throw new RuntimeException("me/rerere/matrix/_/ho", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ho" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15731;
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
            throw new RuntimeException("me/rerere/matrix/_/ho", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/ho" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
