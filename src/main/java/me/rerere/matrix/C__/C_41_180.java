package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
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
import me.rerere.matrix._.wm;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.event.block.BlockBreakEvent;

public final class C_41_180 extends kf {
   @NotNull
   private final C_29_123 fd_7_599;
   @NotNull
   public static final C_1r_105 fd_3_600;
   private boolean fd_9_601;
   private static boolean fd_8_602;
   private static int fd_6y_603;
   private static final long a = aq.a(4986436118714535126L, 78466574213848413L, MethodHandles.lookup().lookupClass()).a(36889842635208L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long p;

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 8967067706395L;
      long var6 = var4 ^ 66901995938938L;
      long var8 = var4 ^ 34239143037168L;
      if (la.t(var1) || var1 == Client.PLAYER_DIGGING) {
         if (var3 == null) {
            String var18 = b(30293, 3268166712595622759L ^ var4);
            throw new IllegalStateException(var18.toString());
         }

         C_29_123 var10 = this.fd_7_599;
         boolean var11 = false;
         boolean var13 = false;
         if (fd_8_602) {
            var10.m_6_R0(new Object[0]).m_4_R1(new Object[]{new C_6t_300(var3, System.currentTimeMillis()), var8});
            if (var10.m_6_R0(new Object[0]).m_0_R0(new Object[]{var6})) {
               List var12 = CollectionsKt.toList(var10.m_6_R0(new Object[0]));
               var13 = false;
               int var14 = 1;
               int var15 = CollectionsKt.getLastIndex(var12);
               if (var14 <= var15) {
                  while (true) {
                     label67:
                     if (((C_6t_300)var12.get(var14)).m_6_R1(new Object[0]) - ((C_6t_300)var12.get(var14 - 1)).m_6_R1(new Object[0]) < p
                        && ((C_6t_300)var12.get(var14)).m_6_R0(new Object[0]) instanceof WrapperPlayClientPlayerDigging) {
                        PacketWrapper var16 = ((C_6t_300)var12.get(var14)).m_6_R0(new Object[0]);
                        boolean var17 = false;
                        PacketWrapper var10000 = var16;
                        if (!(var16 instanceof WrapperPlayClientPlayerDigging)) {
                           var10000 = null;
                        }

                        if (((WrapperPlayClientPlayerDigging)var10000 != null ? ((WrapperPlayClientPlayerDigging)var10000).getAction() : null)
                           != DiggingAction.START_DIGGING) {
                           var16 = ((C_6t_300)var12.get(var14)).m_6_R0(new Object[0]);
                           var17 = false;
                           var10000 = var16;
                           if (!(var16 instanceof WrapperPlayClientPlayerDigging)) {
                              var10000 = null;
                           }

                           if (((WrapperPlayClientPlayerDigging)var10000 != null ? ((WrapperPlayClientPlayerDigging)var10000).getAction() : null)
                              != DiggingAction.FINISHED_DIGGING) {
                              break label67;
                           }
                        }

                        if (((C_6t_300)var12.get(var14 - 1)).m_6_R0(new Object[0]) instanceof WrapperPlayClientPlayerDigging) {
                           var16 = ((C_6t_300)var12.get(var14 - 1)).m_6_R0(new Object[0]);
                           var17 = false;
                           var10000 = var16;
                           if (!(var16 instanceof WrapperPlayClientPlayerDigging)) {
                              var10000 = null;
                           }

                           if (((WrapperPlayClientPlayerDigging)var10000 != null ? ((WrapperPlayClientPlayerDigging)var10000).getAction() : null)
                              == DiggingAction.START_DIGGING) {
                              this.fd_9_601 = (boolean)d(2417, 2009214779767268373L ^ var4);
                           }
                        }
                     }

                     if (var14 == var15) {
                        break;
                     }

                     var14++;
                  }
               }
            }
         }
      }

      return false;
   }

   public void m_6_1609(long var1, @NotNull BlockBreakEvent var3) {
      if (this.fd_9_601) {
         this.fd_9_601 = (boolean)d(5629, 8718652102733461674L ^ var1);
         if (var3.getBlock().getType().isSolid()) {
            C_41_180 var5 = this;
            C_41_180 var6 = var5;
            boolean var7 = false;
            C_41_180 var4 = this.h(b(18065, 5860591421663861650L ^ var1), b(4182, 6009201110136130900L ^ var1), wm.h(), 0) ? var5 : null;
            if (var4 != null) {
               var7 = false;
               var3.setCancelled(true);
            }
         }
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 129980782814404L;
      fd_8_602 = this.h().getBoolean(b(11698, 6452258767942742110L ^ var1), true);
   }

   public C_41_180(@NotNull mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.length});
      this.fd_7_599 = new C_29_123(4);
   }

   static {
      long var16 = a ^ 115283083612719L;
      m_6_1610(81);
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[4];
      int var23 = 0;
      String var22 = "«\u000e\u009b\u0087ñjù;èM$÷} RÖ0\u0098É\u001cUi\ráð\u009bt9£îÓx\u0095¤³+)-\u0015Úèks\u0094\u0017ü¯\u0003Ûè\u0011N\t\u001bE®Ü\u0018_MËì<V.'-\u0015½Ù0t-§\u0085q{k\u0082H 8x\u001bN\u00ad?z¹YN\u0000\u0098F\u0094Ë\r¶º`\u0099#Î¹Jfpßt«\u008cÕç";
      int var24 = "«\u000e\u009b\u0087ñjù;èM$÷} RÖ0\u0098É\u001cUi\ráð\u009bt9£îÓx\u0095¤³+)-\u0015Úèks\u0094\u0017ü¯\u0003Ûè\u0011N\t\u001bE®Ü\u0018_MËì<V.'-\u0015½Ù0t-§\u0085q{k\u0082H 8x\u001bN\u00ad?z¹YN\u0000\u0098F\u0094Ë\r¶º`\u0099#Î¹Jfpßt«\u008cÕç"
         .length();
      char var21 = 'P';
      int var28 = -1;

      label56:
      while (true) {
         String var29 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = b(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var40;
                  if ((var28 += var21) >= var24) {
                     f = var25;
                     g = new String[4];
                     n = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[2];
                     int var8 = 0;
                     String var9 = "ûÑ§kÖ\u0004¤\u0082\u0002¾ü*§ÿ{\u0006";
                     int var10 = "ûÑ§kÖ\u0004¤\u0082\u0002¾ü*§ÿ{\u0006".length();
                     byte var7 = 0;

                     do {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        var10001 = var8++;
                        long var13 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte[] var15 = var5.doFinal(
                           new byte[]{
                              (byte)(var13 >>> 56),
                              (byte)(var13 >>> 48),
                              (byte)(var13 >>> 40),
                              (byte)(var13 >>> 32),
                              (byte)(var13 >>> 24),
                              (byte)(var13 >>> 16),
                              (byte)(var13 >>> 8),
                              (byte)var13
                           }
                        );
                        long var10004 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var47 = -1;
                        var11[var10001] = var10004;
                     } while (var7 < var10);

                     l = var11;
                     m = new Integer[2];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4617100119869727868L;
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
                     long var45 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var38 = -1;
                     p = var45;
                     fd_3_600 = new C_1r_105(null);
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var40;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label56;
                  }

                  var22 = "À\u009aâÿU¼Ú\u0017\u0013øóè\u009aDnìÕ\u009dn7î½\u0019O\u001b\u0003-0þ\u0094±N|\u0000âÊ|0Üx\n\u009a[úÏ¿PO¸\f\f®`Ú+\u00958\u0007ôó=\u0097à2µ\u0019±öe\u0089 \u0006\u008fx#I\u000bàª0-ï\u009f¹¢\t\u000fcº\u0001Qx¦Ó¶-î÷ÚÉ\u0092\u0003C\u0095Dí\u0015\u0092@w!'Å";
                  var24 = "À\u009aâÿU¼Ú\u0017\u0013øóè\u009aDnìÕ\u009dn7î½\u0019O\u001b\u0003-0þ\u0094±N|\u0000âÊ|0Üx\n\u009a[úÏ¿PO¸\f\f®`Ú+\u00958\u0007ôó=\u0097à2µ\u0019±öe\u0089 \u0006\u008fx#I\u000bàª0-ï\u009f¹¢\t\u000fcº\u0001Qx¦Ó¶-î÷ÚÉ\u0092\u0003C\u0095Dí\u0015\u0092@w!'Å"
                     .length();
                  var21 = '8';
                  var28 = -1;
            }

            var29 = var22.substring(++var28, var28 + var21);
            var10001 = 0;
         }
      }
   }

   public static void m_6_1610(int var0) {
      fd_6y_603 = var0;
   }

   public static int m_6_1611() {
      return fd_6y_603;
   }

   public static int m_2_1612() {
      int var0 = m_6_1611();

      try {
         return var0 == 0 ? 10 : 0;
      } catch (IllegalStateException var1) {
         throw a(var1);
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22433;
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
            throw new RuntimeException("me/rerere/matrix/_/41", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/41" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10229;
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
            throw new RuntimeException("me/rerere/matrix/_/41", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/41" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
