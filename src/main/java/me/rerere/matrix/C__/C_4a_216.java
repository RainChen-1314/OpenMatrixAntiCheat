package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ay;
import me.rerere.matrix._.dg;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.jz;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.km;
import me.rerere.matrix._.la;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.np;
import me.rerere.matrix._.rj;
import me.rerere.matrix._.rw;
import me.rerere.matrix._.ub;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityTypes;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPositionAndRotation;
import me.rerere.matrix.thirdparty.kotlin.TuplesKt;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.collections.MapsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;

public final class C_4a_216 extends kf {
   private double fd_6x_815;
   private double fd_6C_816;
   private double fd_6J_817;
   private float fd_6i_818;
   private boolean fd_7_819;
   @NotNull
   private rw fd_6A_820 = new rw(null, new ArrayList());
   private float fd_9_821;
   private double fd_6g_822;
   private float fd_6n_823;
   private double fd_8_824;
   private float fd_3_825;
   private static boolean fd_6y_826;
   private static final long a = aq.a(4003754428956348703L, -4592483779612328630L, MethodHandles.lookup().lookupClass()).a(50480110622620L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   public final void m_6_1853(long var1, byte var3, @NotNull jz var4) {
      long var5 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long var7 = var5 ^ 33185531385284L;
      long var9 = var5 ^ 35593590545993L;
      if (var4.m_x_R2() == 1) {
         this.h(
            b(24336, 8848523952995926277L ^ var5),
            b(23674, 1865531723263804009L ^ var5),
            MapsKt.mapOf(TuplesKt.to(b(16255, 5664686967925432675L ^ var5), km.h(var4.m_h_R0() * d(27245, 8636200966737119539L ^ var5)))),
            ub.x(var4.m_h_R0() * 20.0)
         );
      }

      if (rj.fd_8_1669) {
         double var12 = var4.m_h_R0();
         String var11 = (0.0 <= var12 ? var12 <= 0.25 : false)
            ? b(3147, 6177809460097438292L ^ var5)
            : (
               (0.25 <= var12 ? var12 <= 0.5 : false)
                  ? b(29060, 8675555622913945491L ^ var5)
                  : ((0.5 <= var12 ? var12 <= 0.75 : false) ? b(18499, 9003738068697126491L ^ var5) : b(21790, 1311429038841400074L ^ var5))
            );
         String var10000;
         switch (var4.m_x_R2()) {
            case 0:
               var10000 = b(11223, 2378223176992093638L ^ var5);
               break;
            case 1:
               var10000 = b(21826, 6874252750178880336L ^ var5);
               break;
            default:
               var10000 = b(10728, 462802187561105397L ^ var5);
         }

         String var14 = var10000;
         var10000 = m_0_1856(new Object[]{this.h().getName(), var11, var14, var9, var11, km.h(var4.m_h_R0())});
         Object[] var10006 = new Object[]{null, null, null, null, var7};
         var10006[2] = 1;
         var10006[1] = 0;
         var10006[0] = var10000;
         Bukkit.broadcastMessage(C_4c_218.m_6_R1(var10006));
      }
   }

   public C_4a_216(@Nullable mk var1) {
      super(var1, jv.angle);
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 63949255615310L;
      long var6 = (var4 ^ 77172331073328L) >>> 8;
      int var8 = (int)((var4 ^ 77172331073328L) << 56 >>> 56);
      long var9 = var4 ^ 17713277219691L;
      long var11 = (var4 ^ 110308412564932L) >>> 8;
      int var13 = (int)((var4 ^ 110308412564932L) << 56 >>> 56);
      long var14 = var4 ^ 86612097790754L;
      long var16 = var4 ^ 120048616733617L;
      if (!Matrix.damage.h().m_h_R18().m_6_R2(new Object[0])) {
         return false;
      }

      if (var3 != null) {
         PacketWrapper var19 = var3;
         boolean var20 = false;
         PacketWrapper var10000 = var19;
         if (!(var19 instanceof WrapperPlayClientPlayerPositionAndRotation)) {
            var10000 = null;
         }

         WrapperPlayClientPlayerPositionAndRotation var72 = (WrapperPlayClientPlayerPositionAndRotation)var10000;
         if ((WrapperPlayClientPlayerPositionAndRotation)var10000 != null) {
            WrapperPlayClientPlayerPositionAndRotation var63 = var72;
            boolean var21 = false;
            double var22 = this.fd_6x_815;
            double var24 = this.fd_6C_816;
            double var26 = this.fd_6J_817;
            float var28 = this.fd_9_821;
            float var29 = this.fd_6n_823;
            if (var63.hasPositionChanged()) {
               var22 = var63.getPosition().x;
               var24 = var63.getPosition().y;
               var26 = var63.getPosition().z;
            }

            if (var63.hasRotationChanged()) {
               var28 = var63.getYaw();
               var29 = var63.getPitch();
            }

            if (this.fd_6A_820.m_x_R1().size() >= d(17247, 3303648735341669163L ^ var4)) {
               var var30 = this.fd_6A_820.m_x_R1();
               boolean var31 = false;
               int var73;
               if (var30 instanceof Collection && ((Collection)var30).isEmpty()) {
                  var73 = 0;
               } else {
                  int var32 = 0;

                  for (Object var34 : var30) {
                     ay var35 = (ay)var34;
                     boolean var36 = false;
                     if (var35.m_x_R0()) {
                        if (++var32 < 0) {
                           CollectionsKt.throwCountOverflow();
                        }
                     }
                  }

                  var73 = var32;
               }

               int var37 = var73;
               Iterable var66 = this.fd_6A_820.m_x_R1();
               double var38 = 0.0;

               for (Object var69 : var66) {
                  ay var40 = (ay)var69;
                  double var41 = var38;
                  boolean var43 = false;
                  double var44 = Math.abs((double)var40.m_o_R0());
                  var38 = var41 + var44;
               }

               double var46 = var38;
               if (var37 > 3 && var46 > 3 * this.fd_6A_820.m_x_R1().size() && !this.h().m_6_R4(new Object[0]) && !this.h().y()) {
                  this.fd_6A_820.h(this.h().getUniqueId());
                  Matrix.damage.h().m_h_R18().m_6_3750(var16, this.fd_6A_820);
               } else if (rj.fd_8_1669) {
                  ChatColor var10001 = ChatColor.GRAY;
                  np.m_6_3229(m_1_1855(new Object[]{var14, var10001, this.h().getName()}), var6, (byte)var8);
               }

               this.fd_6A_820 = new rw(null, new ArrayList());
            }

            Object[] var10004 = new Object[]{null, this.fd_9_821};
            var10004[0] = var28;
            float var70 = this.m_6_1854(var10004);
            var10004 = new Object[]{null, this.fd_6n_823};
            var10004[0] = var29;
            float var64 = this.m_6_1854(var10004);
            float var65 = var70 - this.fd_3_825;
            float var67 = var64 - this.fd_6i_818;
            double var71 = var22 - this.fd_6x_815;
            double var48 = var24 - this.fd_6C_816;
            double var50 = var26 - this.fd_6J_817;
            double var52 = var71;
            double var54 = var50;
            if (var52 != 0.0 || var54 != 0.0) {
               double var56 = Math.toRadians(var28);
               double var58 = Math.cos(var56);
               double var60 = Math.sin(var56);
               var52 = -var60 * var71 + var58 * var50;
               var54 = -var58 * var71 - var60 * var50;
            }

            this.fd_6A_820.m_x_R1().add(new ay(var28, var29, var70, var64, var65, var67, var71, var48, var50, var52, var54, this.fd_7_819));
            this.fd_7_819 = (boolean)d(4067, 1042436780060321685L ^ var4);
            this.fd_6x_815 = var22;
            this.fd_6C_816 = var24;
            this.fd_6J_817 = var26;
            this.fd_6g_822 = var71;
            this.fd_8_824 = var50;
            this.fd_9_821 = var28;
            this.fd_6n_823 = var29;
            this.fd_3_825 = var70;
            this.fd_6i_818 = var64;
         }
      }

      if (var3 != null && la.m_2_3047(var11, var3, (byte)var13)) {
         int var18 = la.h(var3);
         dg var74 = this.h().m_h_R16().h(var18);
         if (var74 == null) {
            return false;
         }

         dg var62 = var74;
         if (EntityTypes.isTypeInstanceOf(var62.m_6_R7(new Object[0]), EntityTypes.LIVINGENTITY)
            && !C_4m_228.m_6_1923(new Object[0]).contains(var62.m_6_R7(new Object[0]))) {
            this.fd_7_819 = (boolean)d(23891, 6324813390695757094L ^ var4);
         } else if (C_4m_228.m_6_1923(new Object[0]).contains(var62.m_6_R7(new Object[0]))) {
            this.fd_6A_820 = new rw(null, new ArrayList());
            if (rj.fd_8_1669) {
               ChatColor var75 = ChatColor.GRAY;
               np.m_6_3229(m_4_1857(new Object[]{var9, var75, this.h().getName()}), var6, (byte)var8);
            }
         }
      }

      return false;
   }

   public static void m_6_1858(boolean var0) {
      fd_6y_826 = var0;
   }

   public static boolean m_6_1859() {
      return fd_6y_826;
   }

   public static boolean m_2_1860() {
      boolean var0 = m_6_1859();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_6_1858(true);
      long var11 = a ^ 88040134453213L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[16];
      int var18 = 0;
      String var17 = "A\fm\r$4\u008e\u00954P*\u0007\u0007+2A \u00882SÃ[\u0098T,\u0001ß¦\bmo\u009d\u008a\u0005Áè\u0096!ÜÀáÃ¸lV|H\f\u0084\u0010^H§¡eM\u0017\u0084:Ò\u009eW£#\u0010\u000b(Æx<Ûs\u0099\u001bð^¡¶¶\u0086¬i.!¦Ñ)¿è\u0086eo?1óO\u007f\u0087³{\u008ce}=ï\u007fÖP6\u0000-\u0018²jø\u001ePº}¦\u0002úÀ¤jxçÕ\u0015DYÓ\u009cÿ\u000b\u0016g·¦\u0013TÎ\u001c>Õä+W²\u0019\u001aºù1A_åï?µA¨â`v\u0086:\u0090?\u0010alìdçMÎ\u001fHlÍXï\\\u007f÷\u009dS\u0010ÐÐ\u00ad?Z-JÃ\u001dBWµÑnÊ60\u0017t\u009c\u0083]\u0096;5\u0007<\u0089\u0019JäY\u0085Ä\u009c^¡\u0003²ß\u0089\u001et\u008d-\u0092çi\\\u000bÞ2Uoõ?`õ\u0007N¶\u00adûbÄ\u0010Dq¶ã\u0085<ÉT\u0081Óv\u0090\u0087©Q@\u0010\u009d0@\u008f÷¿?xtÊúÒþ\u0014¢\u0090\u0010f[\u0081¾£'ô\u0016\u000ff!9ö\u0007³\u009f\u0010îf%\u0013§\u0088eX\u0017z\u0084È\u0013ýÁ2\u0010Ø` Î¬Á\u008aÊ\u001bâéÀ±\u0001ló\u0010\u0019\u000fß²ß#V\u008e¿¢õ\u008dU\u009f\u000bç ½(\u009a\u000b\u001aYOF!\u008c\u001eo\u009c*v¾LÁ;\f\u0000O\u009f+S\u0099Ý\u0001\u0005ª'\u0080";
      int var19 = "A\fm\r$4\u008e\u00954P*\u0007\u0007+2A \u00882SÃ[\u0098T,\u0001ß¦\bmo\u009d\u008a\u0005Áè\u0096!ÜÀáÃ¸lV|H\f\u0084\u0010^H§¡eM\u0017\u0084:Ò\u009eW£#\u0010\u000b(Æx<Ûs\u0099\u001bð^¡¶¶\u0086¬i.!¦Ñ)¿è\u0086eo?1óO\u007f\u0087³{\u008ce}=ï\u007fÖP6\u0000-\u0018²jø\u001ePº}¦\u0002úÀ¤jxçÕ\u0015DYÓ\u009cÿ\u000b\u0016g·¦\u0013TÎ\u001c>Õä+W²\u0019\u001aºù1A_åï?µA¨â`v\u0086:\u0090?\u0010alìdçMÎ\u001fHlÍXï\\\u007f÷\u009dS\u0010ÐÐ\u00ad?Z-JÃ\u001dBWµÑnÊ60\u0017t\u009c\u0083]\u0096;5\u0007<\u0089\u0019JäY\u0085Ä\u009c^¡\u0003²ß\u0089\u001et\u008d-\u0092çi\\\u000bÞ2Uoõ?`õ\u0007N¶\u00adûbÄ\u0010Dq¶ã\u0085<ÉT\u0081Óv\u0090\u0087©Q@\u0010\u009d0@\u008f÷¿?xtÊúÒþ\u0014¢\u0090\u0010f[\u0081¾£'ô\u0016\u000ff!9ö\u0007³\u009f\u0010îf%\u0013§\u0088eX\u0017z\u0084È\u0013ýÁ2\u0010Ø` Î¬Á\u008aÊ\u001bâéÀ±\u0001ló\u0010\u0019\u000fß²ß#V\u008e¿¢õ\u008dU\u009f\u000bç ½(\u009a\u000b\u001aYOF!\u008c\u001eo\u009c*v¾LÁ;\f\u0000O\u009f+S\u0099Ý\u0001\u0005ª'\u0080"
         .length();
      char var16 = 16;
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
                     g = new String[16];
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
                     String var4 = ".\u009ci\u001c)7C\u000fã\u001bÌSbÛ\t\u008b";
                     int var5 = ".\u009ci\u001c)7C\u000fã\u001bÌSbÛ\t\u008b".length();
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
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Ò\u0015\u001d]»¸á\u0080y\u000b\tX\u000fØvå";
                                 var5 = "Ò\u0015\u001d]»¸á\u0080y\u000b\tX\u000fØvå".length();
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

                  var17 = "òì\u00106\u0005q\u008fJ2C\u001f\u0010àãY8O=F¡ö\u008fIõçlÙÊ\u008a\u0095Á¾´ø\u001c\fû\u008d\u0084\u0005%Ú~\n\u0097å\u009d.9O\u001b³Úú\u007fí\u0010»^FÑÖ²ÆhAªïj\"P\u0015ë";
                  var19 = "òì\u00106\u0005q\u008fJ2C\u001f\u0010àãY8O=F¡ö\u008fIõçlÙÊ\u008a\u0095Á¾´ø\u001c\fû\u008d\u0084\u0005%Ú~\n\u0097å\u009d.9O\u001b³Úú\u007fí\u0010»^FÑÖ²ÆhAªïj\"P\u0015ë"
                     .length();
                  var16 = '8';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24485;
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
            throw new RuntimeException("me/rerere/matrix/_/4a", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4a" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8932;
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
            throw new RuntimeException("me/rerere/matrix/_/4a", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4a" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
