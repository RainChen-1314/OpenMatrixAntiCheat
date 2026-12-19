package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_6y_305;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public class ym extends kf {
   private double fd_3_1792 = 0.0;
   private static String fd_6C_1793;
   private static boolean fd_8_1794;
   public static boolean width;
   private boolean fd_7_1795;
   private static final Set fd_9_1796;
   @Nullable
   private C_6y_305 fd_6y_1797;
   private static final long a = aq.a(8530949677134952780L, 6922756120118866381L, MethodHandles.lookup().lookupClass()).a(64933031515975L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   public void m_6_3820(long var1, @NotNull PlayerInteractEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 124361653004365L;
      long var9 = var5 ^ 40893834445784L;
      long var11 = var5 ^ 5020373806025L;
      long var13 = var5 ^ 127397764510617L;
      long var15 = var5 ^ 14469322087749L;
      if (fd_8_1794) {
         if (fd_6C_1793.equals(b(22683, 5138375946406726589L ^ var5))) {
            if (this.fd_7_1795) {
               this.fd_7_1795 = (boolean)d(27135, 7707718616349881719L ^ var5);
               var3.setCancelled(true);
            }

            Block var17 = var3.getClickedBlock();
            if (var17 != null && var3.getAction() == Action.RIGHT_CLICK_BLOCK) {
               this.m_6_3823(var3.getPlayer(), var17, var3);
            }

            if (rj.fd_6q_1666 && var17 != null) {
               sb[] var18 = jb.m_6_2899(var17, var11, fb.angle);
               sb[] var19 = jb.m_6_2899(var17, var11, fb.radius);
               Object[] var10004 = new Object[]{null, var17.getType().name().toLowerCase(Locale.ROOT), Integer.valueOf(var17.getData())};
               var10004[0] = var9;
               Bukkit.broadcastMessage(m_1_3825(var10004));

               for (sb var23 : var18) {
                  Bukkit.broadcastMessage(m_5_3819(new Object[]{var7, var23.toString()}));
               }

               for (sb var27 : var19) {
                  Bukkit.broadcastMessage(m_0_3821(new Object[]{var27.toString(), var13}));
               }

               if (w.x(w.width)) {
                  Bukkit.broadcastMessage(m_4_3826(new Object[]{String.valueOf(var17.getBoundingBox()), var15}));
               }
            }
         }
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 134859157453237L;
      fd_8_1794 = this.h().getBoolean(b(4480, 4698974829245957758L ^ var1), true);
      fd_6C_1793 = this.h().getString(b(27941, 7880721144131779282L ^ var1), b(27505, 7670438369777286277L ^ var1));
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 79775030796545L;
      long var6 = var4 ^ 18545949731745L;
      if (this.fd_6y_1797 != null) {
         this.fd_6y_1797.fd_5_1141 = var2.clone();
         this.fd_6y_1797.fd_5_1141.setYaw(var3.getYaw());
         this.fd_6y_1797.fd_5_1141.setPitch(var3.getPitch());

         try {
            this.m_6_3822(var6, this.fd_6y_1797);
         } catch (Exception var9) {
            var9.printStackTrace();
         }

         this.fd_6y_1797 = null;
      }
   }

   static {
      long var11 = a ^ 122929068947936L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[15];
      int var18 = 0;
      String var17 = "¿\u0082á¥¤ë=\u0003\u0088\u001c\u0002\u008c\u0084x\"j\u008c÷þ´\u008d\u0016ñ\u000fÕ* \u0089@ÃÒ~G\u0088\u0090\u0088×s\u001fõ n¿:5ÚnÁ6\u0098m1Cvß`&\u0088Ã\u0082 êÝs<<åS)\u0096ê\u0082\u008c\u0018»\u0013%C\u0098£\u0013\u00adlº\u001eúéê\u008aa)c\u001e],x6\u0084\u0010\u0014\u0081í*\u000f¥\u0090ê^ÌH\u000b5\u0017É\u008a\u0010J\u0001\u0096]Ø&¯ÆÝÿÑÛ¢{ôÕ\u0010\u0004lý%CX\u0091 \u008a\u000elc8áÒi\u0018Ô>ð¢À\u0010\u0019z\u0087ýJ\u001dtÑãÌf\u0092\u001aù°H\u0019ÖxDS6\u0013¤²¡·|\u008eXE)ÐÞ¨2$(\u007f\u009cEk\u0098_\u008cà\\8\\*\u0088£K\u0012\u0094?\bh\u0091ãËÍÏEÿuV\u008d\u0093ªÀ*Võ¹?v,_4¿\f¨l\u0085ü}å1\u0082½jxèÌS2N'\u0098=àæW\u0080JTÁÁ®¹jdÁåJ÷\u0006Çÿ\u0004|\u008c\u0005¡\rÈ7¬î\u0094\u0011iÚ¬\u001f=5L\u0010@R\u0015_\u0094ÇÛ\u0082rÛ\b£Zü²¼\u0010q\u008b6\u000bÀD\u0096\u0003×3\u0014f^²¬(\u0010\u009b9Ædw[T·â¼\u0081ÇË\u0088g{\u0018Ë:j½(Ð^Ø(8\u009dãV`f÷ü¸~ó]ÊX\u0088 ïû\u0014Û\bÊ~º|\u008d\u0094!où\"¼º\u0080PqBDæ6\u008cx5£(\u009eÀ\u0089";
      int var19 = "¿\u0082á¥¤ë=\u0003\u0088\u001c\u0002\u008c\u0084x\"j\u008c÷þ´\u008d\u0016ñ\u000fÕ* \u0089@ÃÒ~G\u0088\u0090\u0088×s\u001fõ n¿:5ÚnÁ6\u0098m1Cvß`&\u0088Ã\u0082 êÝs<<åS)\u0096ê\u0082\u008c\u0018»\u0013%C\u0098£\u0013\u00adlº\u001eúéê\u008aa)c\u001e],x6\u0084\u0010\u0014\u0081í*\u000f¥\u0090ê^ÌH\u000b5\u0017É\u008a\u0010J\u0001\u0096]Ø&¯ÆÝÿÑÛ¢{ôÕ\u0010\u0004lý%CX\u0091 \u008a\u000elc8áÒi\u0018Ô>ð¢À\u0010\u0019z\u0087ýJ\u001dtÑãÌf\u0092\u001aù°H\u0019ÖxDS6\u0013¤²¡·|\u008eXE)ÐÞ¨2$(\u007f\u009cEk\u0098_\u008cà\\8\\*\u0088£K\u0012\u0094?\bh\u0091ãËÍÏEÿuV\u008d\u0093ªÀ*Võ¹?v,_4¿\f¨l\u0085ü}å1\u0082½jxèÌS2N'\u0098=àæW\u0080JTÁÁ®¹jdÁåJ÷\u0006Çÿ\u0004|\u008c\u0005¡\rÈ7¬î\u0094\u0011iÚ¬\u001f=5L\u0010@R\u0015_\u0094ÇÛ\u0082rÛ\b£Zü²¼\u0010q\u008b6\u000bÀD\u0096\u0003×3\u0014f^²¬(\u0010\u009b9Ædw[T·â¼\u0081ÇË\u0088g{\u0018Ë:j½(Ð^Ø(8\u009dãV`f÷ü¸~ó]ÊX\u0088 ïû\u0014Û\bÊ~º|\u008d\u0094!où\"¼º\u0080PqBDæ6\u008cx5£(\u009eÀ\u0089"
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
                     g = new String[15];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "/\u0093?!).x\u009aø{%\u0099r8 `";
                     int var5 = "/\u0093?!).x\u009aø{%\u0099r8 `".length();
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
                                    m = new Integer[4];
                                    fd_9_1796 = Stream.of(Material.values()).filter(var0x -> {
                                       long var1x = a ^ 102529339346926L;
                                       return !var0x.name().startsWith(b(19636, 1553158297358085396L ^ var1x));
                                    }).collect(Collectors.toSet());
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "]]ö\u0088\u0082\u009c1 \u0092r\u0012h\u0099¼¦\u0099";
                                 var5 = "]]ö\u0088\u0082\u009c1 \u0092r\u0012h\u0099¼¦\u0099".length();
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

                  var17 = "¢\u008a\\iÀ \u0081aÝØÏ(\u001aû-O0\u0095nÑ\u0004i\u0018©ÜS\u0081Òh^\u0088|\u000fîM\u0094\u001c\u00862ó!\u0011#\u0001P\u009c~°ô\n¥Ê?fZAS7\u0088$]Nu6ê\u001a\u0001ú®\u008a\u0096X\u000bÐPü3Û¯\u009c\u0015¡ó`L\u008b\u009a'.%4AÜ\u0084è| \u0089\u00ad\u0098Gù\u001d\u001a`bï\feþ\u0004\u001b<½·ìFÜ\u008bD¹\u0095AF°\u0084,\u008bk";
                  var19 = "¢\u008a\\iÀ \u0081aÝØÏ(\u001aû-O0\u0095nÑ\u0004i\u0018©ÜS\u0081Òh^\u0088|\u000fîM\u0094\u001c\u00862ó!\u0011#\u0001P\u009c~°ô\n¥Ê?fZAS7\u0088$]Nu6ê\u001a\u0001ú®\u008a\u0096X\u000bÐPü3Û¯\u009c\u0015¡ó`L\u008b\u009a'.%4AÜ\u0084è| \u0089\u00ad\u0098Gù\u001d\u001a`bï\feþ\u0004\u001b<½·ìFÜ\u008bD¹\u0095AF°\u0084,\u008bk"
                     .length();
                  var16 = '`';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   @Override
   public void x() {
      long var1 = a ^ 128451749188268L;
      long var3 = var1 ^ 48943333382156L;
      if (this.fd_6y_1797 != null) {
         this.fd_6y_1797.fd_1_1135++;
         if (this.fd_6y_1797.fd_1_1135 > 2) {
            this.fd_6y_1797.fd_5_1141 = this.fd_6y_1797.fd_9_1136;

            try {
               this.m_6_3822(var3, this.fd_6y_1797);
            } catch (Exception var6) {
               var6.printStackTrace();
            }

            this.fd_6y_1797 = null;
         }
      }
   }

   public ym(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.damage});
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7600;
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
            throw new RuntimeException("me/rerere/matrix/_/ym", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ym" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4635;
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
            throw new RuntimeException("me/rerere/matrix/_/ym", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/ym" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
