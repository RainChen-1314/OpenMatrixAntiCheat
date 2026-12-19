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
import me.rerere.matrix._.nb;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.wh;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class C_4F_194 extends kf {
   private static int fd_9_709;
   private int fd_6Q_710;
   private boolean fd_6i_711;
   private long fd_6g_712;
   private static final int fd_6f_713;
   private long fd_6x_714;
   private boolean fd_6w_715;
   private int fd_6A_716;
   private final long fd_6y_717;
   private int fd_6q_718;
   private static int fd_6J_719;
   private static int fd_6n_720;
   private double fd_7_721;
   private long fd_6C_722;
   private long fd_6__723;
   private static int fd_6e_724;
   private long fd_8_725;
   private int fd_6o_726;
   private static int fd_6u_727;
   private static int[] fd_3_728;
   private static final long a = aq.a(-5972460206841290281L, 443324479345588826L, MethodHandles.lookup().lookupClass()).a(103126906165875L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   static {
      long var31 = a ^ 60322900778099L;
      int[] var10000 = new int[4];
      m_6_1716(var10000);
      Cipher var22;
      Cipher var37 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var37.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[14];
      int var27 = 0;
      String var26 = ".\u008d\u0001z\u001eè]\n1èz\u0087¸\u0003\u0093§\\\u0005{\u009flm×Ê\u0018ýA\u0082jC¶ö\u0016^(ðÉ\u001dQ&À\u0006S\u0013ì°S\u00848 \u009a\u009a\u0007o\u008c\u0081:MzÓÑ£\b\u0099ÿÉM©tò%÷¼Àä\u0007þ\u0013\\=\u0093p( j\u0014°¢º£¾AÎ}¥cz¨\u000e\u0002U}éW\u0090àVÁùfØ\u0084\u0080j\u0001\u0016\u009eBýT\u001bds\u0018Ù\f`MÛ\u0097â\u001aºÃ\u001dVÞlH2+T¯ÆæÞkª(òID\u009a¼p\t<\u009b¾Êr¾7EàL~/\u009c\u0091b[\u001bâ\u0080M¸\u001dù\u008aÅmÿ¹!\u0083ä[³\u0010ü¬9¦(|\u0089\u0099óçW\u0092áä¡  È\u008a\u000f¿\u007fI\u008d¬^=\u0097hÔEâE@Øu\u001fÓ=f\u0099\u008fè\u0007÷\u0096\u0089\u0019´\u0018M-É/F\u0098ö¬2\u0084 \u009díÉVL¹¬y\bn¢@º(@fK\u0003Cû{Þ\u000báj«G\u0016ü4©ù\u0082Vã\u0011EJþvÓp\u0007øP\u0090\u0019Ý0\u0000â<á\u0003@\u0087Ê(¸\u0012\u008fED\u0084\u0088\u0097:¹\u0098t%M\u0010}\u0005ËÛ\u0093ö\u0000õ³21ÚÉ:ÃÃ«¢\n\u0083\u001aá©<\u0099S\u0018\u008f3\u0080(\u009aUç_Ó\n¦dä\u0003Þ^\u00adå¸\u0018r\u009e²4ÍkIµå\u0099\u008f'\u0084!~C9\u0000L\u009fÌ\u0082¾&";
      int var28 = ".\u008d\u0001z\u001eè]\n1èz\u0087¸\u0003\u0093§\\\u0005{\u009flm×Ê\u0018ýA\u0082jC¶ö\u0016^(ðÉ\u001dQ&À\u0006S\u0013ì°S\u00848 \u009a\u009a\u0007o\u008c\u0081:MzÓÑ£\b\u0099ÿÉM©tò%÷¼Àä\u0007þ\u0013\\=\u0093p( j\u0014°¢º£¾AÎ}¥cz¨\u000e\u0002U}éW\u0090àVÁùfØ\u0084\u0080j\u0001\u0016\u009eBýT\u001bds\u0018Ù\f`MÛ\u0097â\u001aºÃ\u001dVÞlH2+T¯ÆæÞkª(òID\u009a¼p\t<\u009b¾Êr¾7EàL~/\u009c\u0091b[\u001bâ\u0080M¸\u001dù\u008aÅmÿ¹!\u0083ä[³\u0010ü¬9¦(|\u0089\u0099óçW\u0092áä¡  È\u008a\u000f¿\u007fI\u008d¬^=\u0097hÔEâE@Øu\u001fÓ=f\u0099\u008fè\u0007÷\u0096\u0089\u0019´\u0018M-É/F\u0098ö¬2\u0084 \u009díÉVL¹¬y\bn¢@º(@fK\u0003Cû{Þ\u000báj«G\u0016ü4©ù\u0082Vã\u0011EJþvÓp\u0007øP\u0090\u0019Ý0\u0000â<á\u0003@\u0087Ê(¸\u0012\u008fED\u0084\u0088\u0097:¹\u0098t%M\u0010}\u0005ËÛ\u0093ö\u0000õ³21ÚÉ:ÃÃ«¢\n\u0083\u001aá©<\u0099S\u0018\u008f3\u0080(\u009aUç_Ó\n¦dä\u0003Þ^\u00adå¸\u0018r\u009e²4ÍkIµå\u0099\u008f'\u0084!~C9\u0000L\u009fÌ\u0082¾&"
         .length();
      char var25 = 24;
      int var36 = -1;

      label81:
      while (true) {
         String var38 = var26.substring(++var36, var36 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var38.getBytes("ISO-8859-1"));
            String var54 = b(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var54;
                  if ((var36 += var25) >= var28) {
                     f = var29;
                     g = new String[14];
                     n = new HashMap(13);
                     Cipher var11;
                     Cipher var40 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var40.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[15];
                     int var14 = 0;
                     String var15 = "Þ\u009fè\rÈ>©+\u0083¤°1¨c{ÐÉº\u0003\u000fõ\u000f&w \\Q2ºF X³¡+\u008a?g8¯\\\u0081\u009d?»Æ|òã¾V]t}çú¤J\n\nç»DÄÑ\u0007\u009dø'\tþ*ì\u000f½P±µ\u001bl¬Ã]Í©mÿ:Ê¢U\u0081\u0013w-æéN\u0083:ËzY¾";
                     int var16 = "Þ\u009fè\rÈ>©+\u0083¤°1¨c{ÐÉº\u0003\u000fõ\u000f&w \\Q2ºF X³¡+\u008a?g8¯\\\u0081\u009d?»Æ|òã¾V]t}çú¤J\n\nç»DÄÑ\u0007\u009dø'\tþ*ì\u000f½P±µ\u001bl¬Ã]Í©mÿ:Ê¢U\u0081\u0013w-æéN\u0083:ËzY¾"
                        .length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var41 = var17;
                        var10001 = var14++;
                        long var58 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var64 = -1;

                        while (true) {
                           long var19 = var58;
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
                           long var69 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var64) {
                              case 0:
                                 var41[var10001] = var69;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[15];
                                    fd_6f_713 = d(1691, var31 ^ 7350529101043857077L);
                                    r = new HashMap(13);
                                    Cipher var0;
                                    Cipher var42 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var42.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[7];
                                    int var3 = 0;
                                    String var4 = "ÜgeX\u0086ñ\u0007\u001a{ê4H4CÝ\u0093]Å:êåÊú|¦ÙBwúîAòö[\u0095ì\u00adõìä";
                                    int var5 = "ÜgeX\u0086ñ\u0007\u001a{ê4H4CÝ\u0093]Å:êåÊú|¦ÙBwúîAòö[\u0095ì\u00adõìä".length();
                                    byte var2 = 0;

                                    label47:
                                    while (true) {
                                       int var50 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var50, var2).getBytes("ISO-8859-1");
                                       long[] var43 = var6;
                                       var50 = var3++;
                                       long var61 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var67 = -1;

                                       while (true) {
                                          long var8 = var61;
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
                                          var69 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var67) {
                                             case 0:
                                                var43[var50] = var69;
                                                if (var2 >= var5) {
                                                   p = var6;
                                                   q = new Long[7];
                                                   fd_6e_724 = d(20414, 25043834061275029L ^ var31);
                                                   fd_6J_719 = d(5628, 881706886401877460L ^ var31);
                                                   fd_6u_727 = d(1984, 2687030592547321836L ^ var31);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var43[var50] = var69;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "Ã\u0003Ôö&ö\u008bæ²²KR\u008f\t\u000bù";
                                                var5 = "Ã\u0003Ôö&ö\u008bæ²²KR\u008f\t\u000bù".length();
                                                var2 = 0;
                                          }

                                          byte var52 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var52, var2).getBytes("ISO-8859-1");
                                          var43 = var6;
                                          var50 = var3++;
                                          var61 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var67 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var41[var10001] = var69;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "\u0088\u0012£\u0012Ø\u001e\u0097\u0011m\u0007lâ5\u0090ôÐ";
                                 var16 = "\u0088\u0012£\u0012Ø\u001e\u0097\u0011m\u0007lâ5\u0090ôÐ".length();
                                 var13 = 0;
                           }

                           byte var49 = var13;
                           var13 += 8;
                           var18 = var15.substring(var49, var13).getBytes("ISO-8859-1");
                           var41 = var17;
                           var10001 = var14++;
                           var58 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var64 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var36);
                  break;
               default:
                  var29[var27++] = var54;
                  if ((var36 += var25) < var28) {
                     var25 = var26.charAt(var36);
                     continue label81;
                  }

                  var26 = "~x\u0081ÀÛPî 2¼.H«Óº\u0081 Þ\u0015B¬\\Òò(\fÅ\u009eß2?×kv\u0092\u0002ë\tP\u0006@\u0094W£ }\u00adã4u%Å¸b> 8\u0016'N\u0095\u0090üæ\u0005";
                  var28 = "~x\u0081ÀÛPî 2¼.H«Óº\u0081 Þ\u0015B¬\\Òò(\fÅ\u009eß2?×kv\u0092\u0002ë\tP\u0006@\u0094W£ }\u00adã4u%Å¸b> 8\u0016'N\u0095\u0090üæ\u0005"
                     .length();
                  var25 = 24;
                  var36 = -1;
            }

            var38 = var26.substring(++var36, var36 + var25);
            var10001 = 0;
         }
      }
   }

   @Override
   public void h(@NotNull PlayerChangedWorldEvent var1) {
      long var2 = a ^ 75148804871294L;
      this.fd_6o_726 = this.fd_6o_726 + d(14333, 4697702722436665303L ^ var2);
   }

   @Override
   public void h(@NotNull PlayerTeleportEvent var1) {
      long var2 = a ^ 122621361134062L;
      Location var4 = var1.getTo();
      Location var5 = var1.getFrom();
      if (var4 != null && var1.getCause() != TeleportCause.UNKNOWN) {
         double var6 = Math.abs(var4.getX() - var5.getX());
         double var8 = Math.abs(var4.getZ() - var5.getZ());
         if (var6 + var8 > 80.0) {
            this.fd_6o_726 = this.fd_6o_726 + d(20414, 24946162305317384L ^ var2);
         }
      }
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketSendEvent var2, @Nullable PacketWrapper var3) {
      if (var1 == Server.PLAYER_POSITION_AND_LOOK) {
         this.fd_6o_726 += 2;
      }

      return false;
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 11890619513759L;
      Player var6 = var1.getPlayer();
      if (this.fd_6i_711) {
         this.fd_6i_711 = (boolean)d(14474, 4629826397108186955L ^ var4);
         if (oa.x(var6)) {
            var1.setTo(var2);
         }
      }

      if (System.currentTimeMillis() - this.fd_6C_722 < fd_6u_727) {
         var1.setTo(var2);
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 62645492589355L;
      fd_6e_724 = this.h().getInt(b(23960, 3284616844382012700L ^ var1), d(20414, 25041483863064781L ^ var1));
      fd_6J_719 = this.h().getInt(b(9784, 360229188003954357L ^ var1), d(19333, 1149197235447465212L ^ var1));
      if (fd_6J_719 < d(14091, 7879230071764187251L ^ var1)) {
         fd_6J_719 = d(19660, 5703969636757963710L ^ var1);
      }

      fd_6u_727 = this.h().getInt(b(13608, 3075848068168150433L ^ var1), d(8791, 5894312517708442925L ^ var1));
      fd_9_709 = this.h().getInt(b(24208, 6762413861440128536L ^ var1), d(38, 789477572037562202L ^ var1));
      fd_6n_720 = this.h().getInt(b(29941, 5612922300000447605L ^ var1), 4);
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 77968803406836L;
      long var6 = var4 ^ 7854010901175L;
      long var8 = var4 ^ 28115531492388L;
      long var10 = (var4 ^ 52992648831434L) >>> 8;
      int var12 = (int)((var4 ^ 52992648831434L) << 56 >>> 56);
      long var13 = var4 ^ 122343527367181L;
      boolean var15 = false;
      if (la.t(var1)) {
         Object[] var10004 = new Object[]{null, la.m_0_3034(var1, var6)};
         var10004[0] = var8;
         var15 = this.m_2_1715(var10004);
      }

      if (var1 == Client.PLAYER_BLOCK_PLACEMENT && oa.m_6_R0(var10, this.h(), (byte)var12).ordinal() >= me.rerere.matrix._.n.depth.ordinal()) {
         this.fd_6o_726++;
         ((wh)this.h().m_h_R5().m_6_R2(new Object[]{wh.class, var13})).o();
      }

      return var15;
   }

   public C_4F_194(mk var1) {
      long var2 = a ^ 24653798274382L;
      super(var1);
      this.fd_6w_715 = (boolean)d(14474, 4629821537759371674L ^ var2);
      this.fd_6o_726 = d(14474, 4629821537759371674L ^ var2);
      this.fd_7_721 = 0.0;
      this.fd_6i_711 = (boolean)d(14474, 4629821537759371674L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.capacity});
      this.fd_6y_717 = nb.x();
   }

   public static void m_6_1716(int[] var0) {
      fd_3_728 = var0;
   }

   public static int[] m_6_1717() {
      return fd_3_728;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21187;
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
            throw new RuntimeException("me/rerere/matrix/_/4F", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17722;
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
            throw new RuntimeException("me/rerere/matrix/_/4F", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20171;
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
            throw new RuntimeException("me/rerere/matrix/_/4F", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
