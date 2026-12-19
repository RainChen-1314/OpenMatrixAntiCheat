package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.n;
import me.rerere.matrix._.s;
import me.rerere.matrix._.w;
import me.rerere.matrix._.wm;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.inventory.EquipmentSlot;

public class C_4S_207 extends kf {
   private boolean fd_7_770;
   private static List fd_3_771;
   private static boolean fd_9_772;
   private static int fd_8_773;
   private int fd_6y_774;
   private static final long a = aq.a(-1630532965795622368L, -695430474095760590L, MethodHandles.lookup().lookupClass()).a(137214202819139L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   public C_4S_207(mk var1) {
      long var2 = a ^ 21790455410510L;
      super(var1);
      this.fd_7_770 = (boolean)d(16785, 4655648048356801613L ^ var2);
      this.fd_6y_774 = d(16785, 4655648048356801613L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.length});
   }

   public void m_6_1794(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 52167298076784L;
      if (w.x() != w.token || !s.h() || this.h().m_h_R9() < d(6552, 2810707626736793753L ^ var5)) {
         if (this.h().m_h_R17().m_6_R3(new Object[0]) == null
            || this.h().m_h_R17().m_6_R3(new Object[0]).ordinal() >= w.x().ordinal()
            || !w.t(w.token)
            || var3.getHand() != EquipmentSlot.OFF_HAND) {
            if (var3.getBlockPlaced().getType().isSolid()) {
               if (!w.x(w.salt) || var3.getBlockPlaced().getType() != Material.SCAFFOLDING) {
                  if (!w.t(w.token) || this.h().m_h_R17().ordinal() < me.rerere.matrix._.n.health.ordinal() || var3.getHand() != EquipmentSlot.OFF_HAND) {
                     if (this.fd_7_770 && var3.getPlayer().getGameMode() == GameMode.SURVIVAL && this.fd_6y_774 > 5) {
                        if (fd_9_772
                           && !C_4I_197.m_6_R1(new Object[]{var7})
                           && this.h(
                              b(27045, 8868414457602774658L ^ var5),
                              b(25529, 8303218653873872017L ^ var5),
                              wm.h(b(2431, 2804155640350504533L ^ var5), var3.getBlockPlaced().getType().name()),
                              fd_8_773
                           )) {
                           var3.setCancelled(true);
                        }

                        this.fd_7_770 = (boolean)d(16785, 4655633640027250834L ^ var5);
                     }

                     if (var3.canBuild() && var3.getBlockPlaced().getType().isBlock() && !fd_3_771.contains(var3.getBlockPlaced().getType())) {
                        this.fd_7_770 = (boolean)d(17692, 3655329102898324504L ^ var5);
                     }
                  }
               }
            }
         }
      }
   }

   public void m_6_1795(@NotNull PlayerAnimationEvent var1, long var2) {
      this.fd_7_770 = (boolean)d(30061, 54162363505439126L ^ var2);
      this.fd_6y_774 = d(16785, 4655634651500397929L ^ var2);
   }

   @Override
   public void z() {
      long var1 = a ^ 120394642985168L;
      fd_9_772 = this.h().getBoolean(b(3071, 2565376539992397712L ^ var1), true);
      fd_8_773 = this.h().getInt(b(17249, 2351807422945419017L ^ var1), 1);
      fd_3_771 = new ArrayList();
      fd_3_771.add(Material.FIRE);
      if (w.z(w.weight)) {
         fd_3_771.add(Material.valueOf(b(19874, 3765661809986326981L ^ var1)));
      } else {
         fd_3_771.add(Material.LILY_PAD);
      }

      fd_3_771.add(Material.SAND);
      fd_3_771.add(Material.GRAVEL);
      fd_3_771.addAll(Stream.of(Material.values()).filter(var0 -> {
         long var1x = a ^ 75216149583076L;
         return !var0.name().startsWith(b(4466, 4891743846509742378L ^ var1x));
      }).filter(var0 -> {
         long var1x = a ^ 31343272785687L;
         return var0.name().contains(b(18533, 2023766034553648072L ^ var1x)) || var0.name().contains(b(13902, 1911895903827971559L ^ var1x));
      }).collect(Collectors.toSet()));
      if (w.x(w.pitch) && w.z(w.width)) {
         fd_3_771.add(Material.valueOf(b(2147, 1123025141929841678L ^ var1)));
      }

      if (w.x(w.width)) {
         fd_3_771.add(Material.DIRT_PATH);
      }
   }

   @Override
   public void x() {
      long var1 = a ^ 108900357553097L;
      if (this.fd_6y_774 < d(27852, 2437677778323211670L ^ var1)) {
         this.fd_6y_774++;
      }
   }

   static {
      long var11 = a ^ 37567211030357L;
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
      String var17 = "a\u008b\u000fZq\u0018\u0086Éê\u001a\u001d\u0003*I¥ym\t\u0089,I=íL\u0012Ò<\u008dþ{&l\u0018\u0084\u0095.S¦!j(\u0085\u0019Iã|\u009ej÷\u000f\u0093|ÈÛ\u0001y>ú¶¬\u001e<\u0001\u0093\u0014\u009aV\b¬\u001fúÉÖ!\u0004\"Ð\u001c\u001b±: äâõ%¥URWÉ½8Ë\u0082\u0004l\u0089q=m÷$\u001e\u001bP\u001d\u0017\u001b\u008f<\u0091Ö\u0013\u0010qs\u0017/+A\u009c\u0092æö\u0082iÓ#^\u0085\u0010øÞBo\b\u0012\u000b\u0015\u000eqjø ª¥!\u0010\rÔç\u008fÔ|\u0014\u000f¸\u0098\t@Ýmeo8\fc\u0000wÌ&å~\u0000@j|I*\u000bnxvbJ\u000fZ:Ê\u007f²À×\u001f\u009bÀÌz\u0012U\u0006\u0087ó\u001fi\u009e=G§\f¤FM=èQ\u0086ïÊ¨!8\u0001Õ\u0095Q÷\u0006ZÕ(\u009f\u001d%¶ÿp\u0088a\u0084_#ah\u0010xãÎTs\"\u008ccy\u009c?8s;÷vô\u008fXtT\u0012õ+Í]ô\u009a\u0010À\u0090\u0080h";
      int var19 = "a\u008b\u000fZq\u0018\u0086Éê\u001a\u001d\u0003*I¥ym\t\u0089,I=íL\u0012Ò<\u008dþ{&l\u0018\u0084\u0095.S¦!j(\u0085\u0019Iã|\u009ej÷\u000f\u0093|ÈÛ\u0001y>ú¶¬\u001e<\u0001\u0093\u0014\u009aV\b¬\u001fúÉÖ!\u0004\"Ð\u001c\u001b±: äâõ%¥URWÉ½8Ë\u0082\u0004l\u0089q=m÷$\u001e\u001bP\u001d\u0017\u001b\u008f<\u0091Ö\u0013\u0010qs\u0017/+A\u009c\u0092æö\u0082iÓ#^\u0085\u0010øÞBo\b\u0012\u000b\u0015\u000eqjø ª¥!\u0010\rÔç\u008fÔ|\u0014\u000f¸\u0098\t@Ýmeo8\fc\u0000wÌ&å~\u0000@j|I*\u000bnxvbJ\u000fZ:Ê\u007f²À×\u001f\u009bÀÌz\u0012U\u0006\u0087ó\u001fi\u009e=G§\f¤FM=èQ\u0086ïÊ¨!8\u0001Õ\u0095Q÷\u0006ZÕ(\u009f\u001d%¶ÿp\u0088a\u0084_#ah\u0010xãÎTs\"\u008ccy\u009c?8s;÷vô\u008fXtT\u0012õ+Í]ô\u009a\u0010À\u0090\u0080h"
         .length();
      char var16 = '(';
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
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "\u0095\u0083\u009aÖ±YM(OÚ¡à\u0085'u\\Ø\u0007oÜ0èx¹";
                     int var5 = "\u0095\u0083\u009aÖ±YM(OÚ¡à\u0085'u\\Ø\u0007oÜ0èx¹".length();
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
                                    m = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ì\"ñk\u0016Th\u0095ã`/z\u0001¥\u0016'";
                                 var5 = "ì\"ñk\u0016Th\u0095ã`/z\u0001¥\u0016'".length();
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

                  var17 = "\u0092½îfØ7Þ\u0083\u0002ÔW:ó\u0094µu\u008f°ú \t\u009e\u0090|4Ö§Ï\u0007óD¹\u0018N\u0093G®\u001aYktLÙÜ\u001b6\u000fq]\u009cü¯Öñí± ";
                  var19 = "\u0092½îfØ7Þ\u0083\u0002ÔW:ó\u0094µu\u008f°ú \t\u009e\u0090|4Ö§Ï\u0007óD¹\u0018N\u0093G®\u001aYktLÙÜ\u001b6\u000fq]\u009cü¯Öñí± "
                     .length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5665;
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
            throw new RuntimeException("me/rerere/matrix/_/4S", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4S" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18447;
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
            throw new RuntimeException("me/rerere/matrix/_/4S", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4S" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
