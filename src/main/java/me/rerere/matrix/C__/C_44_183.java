package me.rerere.matrix.C__;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ja;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.nh;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.ub;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public final class C_44_183 extends kf {
   private static boolean fd_6C_614;
   private long fd_6y_615;
   @Nullable
   private PlayerMoveEvent fd_6g_616;
   private static boolean fd_3_617;
   private static final double fd_6A_618 = 0.3;
   private boolean fd_7_619;
   private final Cache fd_9_620;
   private long fd_6x_621;
   private long fd_8_622;
   private long fd_6i_623;
   private static final long a = aq.a(-2052915595258744675L, 5329277631355576629L, MethodHandles.lookup().lookupClass()).a(82680199152397L);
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
   public void h(@NotNull PlayerChangedWorldEvent var1) {
      this.fd_9_620.invalidateAll();
   }

   public void m_6_1623(long var1, @NotNull PlayerInteractEvent var3, byte var4) {
      if (var3.getAction() == Action.RIGHT_CLICK_BLOCK && var3.getClickedBlock() != null && ja.m_5_2889(new Object[]{var3.getClickedBlock().getType()})) {
         Block var5 = var3.getClickedBlock();
         Matrix.m_x_R0().m_h_R17().h(var3.getPlayer().getWorld(), var5.getX(), var5.getY(), var5.getZ());
      }
   }

   public C_44_183(mk var1) {
      long var2 = a ^ 25646282267972L;
      super(var1);
      this.fd_7_619 = (boolean)d(26686, 4908058238514638300L ^ var2);
      this.fd_9_620 = CacheBuilder.newBuilder()
         .maximumSize(e(5546, 6778726412318202051L ^ var2))
         .expireAfterWrite(e(20694, 7417515361577934264L ^ var2), TimeUnit.SECONDS)
         .build();
      this.fd_6g_616 = null;
      this._/* $VF was: 0 */(new Object[]{jv.chunkSize});
   }

   @Override
   public void h(@NotNull PlayerRespawnEvent var1) {
      nh var2 = this.h().m_h_R8();
      var2.damage = null;
   }

   @Override
   public void h(@NotNull PlayerTeleportEvent var1) {
      if (w.x() == w.token && var1.getCause() == TeleportCause.PLUGIN) {
         this.fd_6g_616 = null;
      }

      if (ub.h(var1.getFrom(), var1.getTo()) > 20.0) {
         this.fd_6y_615 = nb.x();
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 107910584328955L;
      fd_6C_614 = this.h().getBoolean(b(3331, 1000067251550995602L ^ var1), false);
      fd_3_617 = this.h().getBoolean(b(27377, 3188591270584165230L ^ var1), true);
   }

   public void m_6_1629(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      Block var7 = var3.getBlock();
      Player var8 = var3.getPlayer();
      if (!var7.getLocation().equals(var3.getBlockAgainst().getLocation())) {
         if (var3.isCancelled()) {
            Matrix.m_x_R0().m_h_R17().h(var3.getPlayer().getWorld(), var7.getX(), var7.getY(), var7.getZ());
         } else if (nb.x() - this.fd_6i_623 <= e(23752, 1201314912295701853L ^ var5) || !rb.r(var8.getLocation()) || rb.z(var8.getLocation())) {
            Matrix.m_x_R0().m_h_R17().h(var3.getPlayer().getWorld(), var7.getX(), var7.getY(), var7.getZ());
         }
      }
   }

   public void m_6_1631(@NotNull PlayerAnimationEvent var1, long var2) {
      this.fd_6i_623 = nb.x();
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 88019691911759L;
      if (this.fd_7_619) {
         this.fd_7_619 = (boolean)d(20210, 6966385639446506522L ^ var4);
         Player var6 = this.h().z();
         Location var7 = var6.getLocation().clone();
         if (C_4Q_205.m_2_1784(new Object[]{var7})) {
            this.m_6_1634(var6, var7);
         }
      }

      Player var8 = var1.getPlayer();
      if (var8.isFlying() || oa.m_t_R1(var8)) {
         this.fd_6g_616 = null;
      } else if (w.t(w.token) && var8.isGliding()) {
         this.fd_6g_616 = null;
         this.fd_6x_621 = nb.x();
      } else if (nb.x() - this.fd_6x_621 < e(22396, 80742946593144093L ^ var4)) {
         this.fd_6g_616 = null;
      } else if (var8.getGameMode() != GameMode.SURVIVAL && var8.getGameMode() != GameMode.ADVENTURE) {
         this.fd_6g_616 = null;
      } else if (var8.isDead()) {
         this.fd_6g_616 = null;
      } else if (w.x(w.weight) && var8.isSwimming()) {
         this.fd_6g_616 = null;
      } else {
         boolean var9 = oa.m_0_3247(var8);
         if (w.x() == w.token) {
            if (this.fd_6g_616 != null) {
               this.m_6_1628(var8, this.fd_6g_616, var9);
            }

            this.fd_6g_616 = new PlayerMoveEvent(var8, var1.getFrom(), var1.getTo().clone());
         } else {
            this.m_6_1628(var8, var1, var9);
         }
      }
   }

   public void m_6_1633(long var1, @NotNull BlockBreakEvent var3) {
      Block var4 = var3.getBlock();
      Matrix.m_x_R0().m_h_R17().h(var3.getPlayer().getWorld(), var4.getX(), var4.getY(), var4.getZ());
   }

   static {
      long var22 = a ^ 50329719817645L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[13];
      int var29 = 0;
      String var28 = "¸\u009cD÷\u0099¤7%Ô-WÎ\rP\u0005º XØíj\u008eñÇ½òØ\u001esV$\u001eèd0\u0003\f\u009e¦ã\u0096Uè§Õ?hKÎ(ÄK7¤\u009dI;Oû\u0017ªt¢z<\u0001Ý,\u0010°\u0080\u008c,¯2&\u000fêe_jo¶\u009aR\u0018.\u0006!¥\u0010\nº\u008dqÞçÛÔJ\u0003\u00ad?ÒÈ#L\u0010\u0081Ô¿×Ï\u0089?Þr\u0018ñ¹45\u009bÜ 1\u0019\u0012¥\u0086c\u009fTCÝnWöCû\r[-\\ÌÒôê¬D1\u0083\u0084p\u0092L\u0012\u0010=!¹Ý\u0098bO\u0000ÜG\u008f\u00021Æ\tÏ »²uÔKY»ÛB@3\u008d¥:¼¿2\"Ã8]\u0098·6\u0092L\u0099\u001f\u0003òM\u001c`\u009aÁ¬\u0090ê`5É\u0081\u008b\u0001¢Eô0?\u007f\u0095q<\u0006\u0012Y\u008f )Ð\u008a\u0087\rê\u000e²\u0084³ß×Ð\u0083\u009aLrËýw\u0015h*Ã\\\u00ady[å\u009d\u0001ã\u0007\u0094©8\u0018)êh\u0001<Ð¢PR¼þÍ\u0019\u0090\fÖ\u0088ÅH\u0092À\u0099±Uw \u0084§\bëæD\u0085µ(YÕ\u001eO\u0098F¼\u008c \u0099\u0015Ùì\u0080cÉ`wf÷Îôb\u009bxr4Uêº¢\u00ad6w\u0081H\bUÔ-\u0010U¡ \f§ü\u0003A8ýÄô¥\u0010\u0097\u008c";
      int var30 = "¸\u009cD÷\u0099¤7%Ô-WÎ\rP\u0005º XØíj\u008eñÇ½òØ\u001esV$\u001eèd0\u0003\f\u009e¦ã\u0096Uè§Õ?hKÎ(ÄK7¤\u009dI;Oû\u0017ªt¢z<\u0001Ý,\u0010°\u0080\u008c,¯2&\u000fêe_jo¶\u009aR\u0018.\u0006!¥\u0010\nº\u008dqÞçÛÔJ\u0003\u00ad?ÒÈ#L\u0010\u0081Ô¿×Ï\u0089?Þr\u0018ñ¹45\u009bÜ 1\u0019\u0012¥\u0086c\u009fTCÝnWöCû\r[-\\ÌÒôê¬D1\u0083\u0084p\u0092L\u0012\u0010=!¹Ý\u0098bO\u0000ÜG\u008f\u00021Æ\tÏ »²uÔKY»ÛB@3\u008d¥:¼¿2\"Ã8]\u0098·6\u0092L\u0099\u001f\u0003òM\u001c`\u009aÁ¬\u0090ê`5É\u0081\u008b\u0001¢Eô0?\u007f\u0095q<\u0006\u0012Y\u008f )Ð\u008a\u0087\rê\u000e²\u0084³ß×Ð\u0083\u009aLrËýw\u0015h*Ã\\\u00ady[å\u009d\u0001ã\u0007\u0094©8\u0018)êh\u0001<Ð¢PR¼þÍ\u0019\u0090\fÖ\u0088ÅH\u0092À\u0099±Uw \u0084§\bëæD\u0085µ(YÕ\u001eO\u0098F¼\u008c \u0099\u0015Ùì\u0080cÉ`wf÷Îôb\u009bxr4Uêº¢\u00ad6w\u0081H\bUÔ-\u0010U¡ \f§ü\u0003A8ýÄô¥\u0010\u0097\u008c"
         .length();
      char var27 = 16;
      int var36 = -1;

      label81:
      while (true) {
         String var37 = var28.substring(++var36, var36 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var37.getBytes("ISO-8859-1"));
            String var53 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var53;
                  if ((var36 += var27) >= var30) {
                     f = var31;
                     g = new String[13];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[4];
                     int var14 = 0;
                     String var15 = "ïî@\u0089\u008a2¹Ï\u000fSRÈ@îÔ¼";
                     int var16 = "ïî@\u0089\u008a2¹Ï\u000fSRÈ@îÔ¼".length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var57 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var19 = var57;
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
                           long var68 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var63) {
                              case 0:
                                 var40[var10001] = var68;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[4];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[8];
                                    int var3 = 0;
                                    String var4 = "=ËÌç\u008f\u008e\u0082é·h´\u009eÚV\u0019õ$îþ²í\u001f%\u000fQþ´Ï\u009e\rÒè\n^ ¤ôÉ{\u0092° Û~Å²ã~";
                                    int var5 = "=ËÌç\u008f\u008e\u0082é·h´\u009eÚV\u0019õ$îþ²í\u001f%\u000fQþ´Ï\u009e\rÒè\n^ ¤ôÉ{\u0092° Û~Å²ã~".length();
                                    byte var2 = 0;

                                    label47:
                                    while (true) {
                                       int var49 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var49, var2).getBytes("ISO-8859-1");
                                       long[] var42 = var6;
                                       var49 = var3++;
                                       long var60 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var66 = -1;

                                       while (true) {
                                          long var8 = var60;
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
                                          var68 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var66) {
                                             case 0:
                                                var42[var49] = var68;
                                                if (var2 >= var5) {
                                                   p = var6;
                                                   q = new Long[8];
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "Ê1\u009fÐ`\u008b¨³3\u009a\u0084\u000baàä'";
                                                var5 = "Ê1\u009fÐ`\u008b¨³3\u009a\u0084\u000baàä'".length();
                                                var2 = 0;
                                          }

                                          byte var51 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var51, var2).getBytes("ISO-8859-1");
                                          var42 = var6;
                                          var49 = var3++;
                                          var60 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var40[var10001] = var68;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "ÖA\"ú]Õ\u0006\u001cô!\u008f »±ÐZ";
                                 var16 = "ÖA\"ú]Õ\u0006\u001cô!\u008f »±ÐZ".length();
                                 var13 = 0;
                           }

                           byte var48 = var13;
                           var13 += 8;
                           var18 = var15.substring(var48, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var57 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var36);
                  break;
               default:
                  var31[var29++] = var53;
                  if ((var36 += var27) < var30) {
                     var27 = var28.charAt(var36);
                     continue label81;
                  }

                  var28 = "¬]ù\u000eÔ·,\u0089 \nslaöNB¦m\u0001\u0000ÒZÀÅU`\u008eÝA÷gÀÓ\u0002Å³Í\u00999G\u0018\u0003\u009dÀ`Åx)ÏÄÍ\u0090Ñ\u008d \u007fEIÊÍ×\u009e\u001bR\u00ad";
                  var30 = "¬]ù\u000eÔ·,\u0089 \nslaöNB¦m\u0001\u0000ÒZÀÅU`\u008eÝA÷gÀÓ\u0002Å³Í\u00999G\u0018\u0003\u009dÀ`Åx)ÏÄÍ\u0090Ñ\u008d \u007fEIÊÍ×\u009e\u001bR\u00ad"
                     .length();
                  var27 = '(';
                  var36 = -1;
            }

            var37 = var28.substring(++var36, var36 + var27);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17366;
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
            throw new RuntimeException("me/rerere/matrix/_/44", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/44" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28689;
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
            throw new RuntimeException("me/rerere/matrix/_/44", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/44" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30875;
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
            throw new RuntimeException("me/rerere/matrix/_/44", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/44" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
