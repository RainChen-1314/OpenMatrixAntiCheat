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
import me.rerere.matrix._.mk;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.util.Vector3d;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityVelocity;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1Impl;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Reflection;
import me.rerere.matrix.thirdparty.kotlin.ranges.RangesKt;
import me.rerere.matrix.thirdparty.kotlin.reflect.KProperty;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public final class C_49_188 extends kf {
   private static final double fd_6J_643 = 0.03;
   private static final int fd_6y_644;
   private static final double fd_6x_645 = 0.18;
   private static final long fd_6O_646;
   private static final int fd_3_647;
   @NotNull
   private final C_1O_83 fd_6i_648;
   private static final double fd_6__649 = 1.5;
   private static final double fd_6u_650 = 0.6;
   private static final double fd_6n_651 = 0.1;
   private static final int fd_60_652;
   @Nullable
   private C_22_116 fd_7_653;
   @NotNull
   public static final C_6c_283 fd_6o_654;
   @NotNull
   private final C_1O_83 fd_6g_655;
   private static final double fd_6Q_656 = 0.62;
   private static final double fd_6l_657 = 0.2;
   private static final double fd_6f_658 = 0.1;
   private static final double fd_6C_659 = 0.04;
   private static final double fd_6A_660 = 0.09;
   private static final double fd_6q_661 = 0.12;
   private static final int fd_8_662;
   private static final double fd_6Y_663 = 0.005;
   private static final double fd_6e_664 = 0.75;
   private static final double fd_6w_666 = 0.03;
   private static final long a = aq.a(-3871953395360330393L, -8765819181433816284L, MethodHandles.lookup().lookupClass()).a(110595474623124L);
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
   public void h(@NotNull Entity var1, @NotNull List var2) {
      if (this.fd_7_653 != null) {
         C_22_116 var3 = this.fd_7_653;
         if (var1 instanceof Player && this.h().isSprinting()) {
            var3.m_6A_R1(new Object[]{RangesKt.coerceAtMost(var3.m_0_R4(new Object[0]) + 1, 3)});
         }
      }
   }

   public C_49_188(@NotNull mk var1) {
      long var2 = a ^ 127828457138055L;
      super(var1, jv.priority);
      this.fd_6g_655 = C_0T_30.m_6_R0(this, b(32012, 1067872163053935328L ^ var2), true);
      this.fd_6i_648 = C_0T_30.m_6_R0(this, b(3940, 212065540124010659L ^ var2), 3);
   }

   static {
      long var31 = a ^ 126807656472263L;
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[45];
      int var27 = 0;
      String var26 = "\u0015\u009fºúzø_\u0081å\u0019\u0080\u0086èÚû\u0003 \u008f${CðÒ\u001a\u0094\u0096~Y\u0014.zë·ª\u0088\u0016Î\u0005ìý\u0088\u0090ûÈ\u000431È\r\u0010|\fá±eÝÃKü]m¤êPÈ¦\u0010Ð\u0082p3°FÒ\u0001+\u0007\u0084¯¸%¥x\u0010\u008d&ªyB¨5Ta\u0091¥\u0083\u000f÷az\u0010ë¦ÍóÞåYëe\u0089,\u0095á69(\u0010tº\u001cw-y\tå#U\u0016\u0095¶d%T \u009c4ö³\n\u008a±CåkÔ\u009eø+sôºªâèç+pÄùR\u0018bê@:o\u0010H'\u0019i\u009d]}r)\u0093ªjßÚ@U\u0010\u0006n\u007fx\u0014\u00184tD¶x\u0014\u008d:\u0085Ý @©s\u008eºiï@í0¾\u0015*Qõ±OÆÚ\u009b\u009e®k_¦¬\u0095;+\u008eCl\u0010Õ\u000fub\füüM¥EÀ\u0089c\u0017\\\u0096\u0010÷'|pYI<\u0099\u0095\u0002\u000e[y\u0093ÅS\u0010P¨H]D¡ÆóÇ\u009f¤\u009bËÚùØ8\u0004\u001bW|N\u0089\u008aø\u0090ñ«\u001d\u0000ªuÞ½\u008em¸«Óë\u0003ÛA1\u0093\u000f7ë\u009bc\u0013\u0084·À(\u0090dGQìC~\u0012¤\u0006§$\u0000·d8ò`\u0010]ûe\u000fàÀ\u0003`\u00985q¿\u0091õ8'\u0010fÑ§ã¥~\u0002sñ7u\u009b\u008e·.M\u0010,Q&;Ö%\u0093°\u001c\u0003AÅ!ôik\u0010¡\u001e+ðlúè·|\u0081[6ë\u0095Fz ¯À/\u000f/ìÊF¡\u0094\u0095àpIE²\b\u0092Ìkï&~\u0093ýü}¯v\u0017oP\u0018í\u0086\u0099³íèJ\u0086/\u000bùiè^\u0005\u0092#UÓ³Ü\u008dmG \u009f+¬û\u008fQ\u008d\u009e\u009cd\u0004\n\n\u009b\u0092\u009b¬\u0011\u0001\u008aÇ\u008e»CªAB]$7Ò\b\u0010Ò\u001bôq\u0095;\u0082¤¦ò\u0099\u0091Ñá\u0004S\u0010!µ[BÌ\u0082\u0006Ï\u009c&b\u009d\u0002,_¨\u0010gA·[hÅy\\fHIcò\u008cÛá\u0018·g¶Ü\rU%o<ËKG¢>\n\u008aäÐ\u008c\u008b°³\u0011Ð\u0010\u0006ûlÀØv³\rå\u0088Tl\u0081\u0000\f\u0093\u00100Òÿ\u0080 $\u001a¶§\u0019Rã§¬ÒÕ gÌ&\u009f\u0000\u0012r\u0017ák¢mõÁü\rMsåºÁýÉ\u0017\u0005\u0012AE¶|Üj\u0010¢l\u0014\u0089\u0083\u0011ùÁÅÃ&ÞHÀ2ã\u0018â[\u0089÷1d\u009d+óÛ°N\u0012EZ\u009d£lBIÌ\u000e\u009cû\u0010\u0014\f¯\u001cÏ \u0098\u0007©ÿ4úz\u007fku\u0010Î\u0006Í\u0088OÞ@6Ù¦\u008b8\u001b\u001aSç0áNÒíÈñ^\u0095ÙBÌ µ\\\u009a/t\u0019-\u0007Xø\u009c:§ß\u001c\u0088÷*üD²\u009eî\u001alèÒ\u0014\u009es\u0016g\u0096s8\u009b\u0010èÛiæÓ¾\u008fxïNÂ5©-.¢\u0010èý-Ü©c\u0084¹\u0088ÇÀ[ó6\u009e¢\u0010\t\u008b\u0005·Öàtsu\u0088YÅ\u0016*4s\u0010Ðã)R7Ízê\u0013\u008báSÑ\u0002`õ\u0010ÀVÓê\u008c\u0098\u0000±¤ó\"E\u0083f\u001e\u0084\u0018¯ú\u0082|ò\u001f\u0004!Ô½\u001fx\u001fHÁ_Cç\u0082\bù>Jõ\u0010\u008bÒn\u008c¼\u0010Ê\u0013\u000fÛwýûx;\u0006 ûéã1p°WÐbö^¹aÃ\u0003;ý'è¥ßÕ\u00ad·G,\u0017òÔ\u0000|\u0096\u0010¿¹(Í21âÑà´\u0013\u0013'\u0006Aã";
      int var28 = "\u0015\u009fºúzø_\u0081å\u0019\u0080\u0086èÚû\u0003 \u008f${CðÒ\u001a\u0094\u0096~Y\u0014.zë·ª\u0088\u0016Î\u0005ìý\u0088\u0090ûÈ\u000431È\r\u0010|\fá±eÝÃKü]m¤êPÈ¦\u0010Ð\u0082p3°FÒ\u0001+\u0007\u0084¯¸%¥x\u0010\u008d&ªyB¨5Ta\u0091¥\u0083\u000f÷az\u0010ë¦ÍóÞåYëe\u0089,\u0095á69(\u0010tº\u001cw-y\tå#U\u0016\u0095¶d%T \u009c4ö³\n\u008a±CåkÔ\u009eø+sôºªâèç+pÄùR\u0018bê@:o\u0010H'\u0019i\u009d]}r)\u0093ªjßÚ@U\u0010\u0006n\u007fx\u0014\u00184tD¶x\u0014\u008d:\u0085Ý @©s\u008eºiï@í0¾\u0015*Qõ±OÆÚ\u009b\u009e®k_¦¬\u0095;+\u008eCl\u0010Õ\u000fub\füüM¥EÀ\u0089c\u0017\\\u0096\u0010÷'|pYI<\u0099\u0095\u0002\u000e[y\u0093ÅS\u0010P¨H]D¡ÆóÇ\u009f¤\u009bËÚùØ8\u0004\u001bW|N\u0089\u008aø\u0090ñ«\u001d\u0000ªuÞ½\u008em¸«Óë\u0003ÛA1\u0093\u000f7ë\u009bc\u0013\u0084·À(\u0090dGQìC~\u0012¤\u0006§$\u0000·d8ò`\u0010]ûe\u000fàÀ\u0003`\u00985q¿\u0091õ8'\u0010fÑ§ã¥~\u0002sñ7u\u009b\u008e·.M\u0010,Q&;Ö%\u0093°\u001c\u0003AÅ!ôik\u0010¡\u001e+ðlúè·|\u0081[6ë\u0095Fz ¯À/\u000f/ìÊF¡\u0094\u0095àpIE²\b\u0092Ìkï&~\u0093ýü}¯v\u0017oP\u0018í\u0086\u0099³íèJ\u0086/\u000bùiè^\u0005\u0092#UÓ³Ü\u008dmG \u009f+¬û\u008fQ\u008d\u009e\u009cd\u0004\n\n\u009b\u0092\u009b¬\u0011\u0001\u008aÇ\u008e»CªAB]$7Ò\b\u0010Ò\u001bôq\u0095;\u0082¤¦ò\u0099\u0091Ñá\u0004S\u0010!µ[BÌ\u0082\u0006Ï\u009c&b\u009d\u0002,_¨\u0010gA·[hÅy\\fHIcò\u008cÛá\u0018·g¶Ü\rU%o<ËKG¢>\n\u008aäÐ\u008c\u008b°³\u0011Ð\u0010\u0006ûlÀØv³\rå\u0088Tl\u0081\u0000\f\u0093\u00100Òÿ\u0080 $\u001a¶§\u0019Rã§¬ÒÕ gÌ&\u009f\u0000\u0012r\u0017ák¢mõÁü\rMsåºÁýÉ\u0017\u0005\u0012AE¶|Üj\u0010¢l\u0014\u0089\u0083\u0011ùÁÅÃ&ÞHÀ2ã\u0018â[\u0089÷1d\u009d+óÛ°N\u0012EZ\u009d£lBIÌ\u000e\u009cû\u0010\u0014\f¯\u001cÏ \u0098\u0007©ÿ4úz\u007fku\u0010Î\u0006Í\u0088OÞ@6Ù¦\u008b8\u001b\u001aSç0áNÒíÈñ^\u0095ÙBÌ µ\\\u009a/t\u0019-\u0007Xø\u009c:§ß\u001c\u0088÷*üD²\u009eî\u001alèÒ\u0014\u009es\u0016g\u0096s8\u009b\u0010èÛiæÓ¾\u008fxïNÂ5©-.¢\u0010èý-Ü©c\u0084¹\u0088ÇÀ[ó6\u009e¢\u0010\t\u008b\u0005·Öàtsu\u0088YÅ\u0016*4s\u0010Ðã)R7Ízê\u0013\u008báSÑ\u0002`õ\u0010ÀVÓê\u008c\u0098\u0000±¤ó\"E\u0083f\u001e\u0084\u0018¯ú\u0082|ò\u001f\u0004!Ô½\u001fx\u001fHÁ_Cç\u0082\bù>Jõ\u0010\u008bÒn\u008c¼\u0010Ê\u0013\u000fÛwýûx;\u0006 ûéã1p°WÐbö^¹aÃ\u0003;ý'è¥ßÕ\u00ad·G,\u0017òÔ\u0000|\u0096\u0010¿¹(Í21âÑà´\u0013\u0013'\u0006Aã"
         .length();
      char var25 = 16;
      int var36 = -1;

      label72:
      while (true) {
         String var37 = var26.substring(++var36, var36 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var37.getBytes("ISO-8859-1"));
            String var51 = b(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var51;
                  if ((var36 += var25) >= var28) {
                     f = var29;
                     g = new String[45];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[18];
                     int var14 = 0;
                     String var15 = "O\u008cr\u0086}\u001fì\tm\u001aE9È\u0006p\u0099ÆS´CEå$ýpJ#Í°$\u0016]ô$q¸\u001d{¹ÿÜ\u0083\u0017Èr÷Ñjõ#=\t9\u009f\u0088c¸\u008bD2eáNÕ6My\u0011/u3\u0002J±wý\u0011¢ \u0084ZÔËù¶ó\u0090N$t¶½5!\u0088§UÛ\u0007*}\u001b3uê=Jði\u0014ÑR@l©lDÌ¥\u0010\u0018\u001c¶\u0015\u0001\u008b§Å";
                     int var16 = "O\u008cr\u0086}\u001fì\tm\u001aE9È\u0006p\u0099ÆS´CEå$ýpJ#Í°$\u0016]ô$q¸\u001d{¹ÿÜ\u0083\u0017Èr÷Ñjõ#=\t9\u009f\u0088c¸\u008bD2eáNÕ6My\u0011/u3\u0002J±wý\u0011¢ \u0084ZÔËù¶ó\u0090N$t¶½5!\u0088§UÛ\u0007*}\u001b3uê=Jði\u0014ÑR@l©lDÌ¥\u0010\u0018\u001c¶\u0015\u0001\u008b§Å"
                        .length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var55 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var59 = -1;

                        while (true) {
                           long var19 = var55;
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
                           long var63 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var59) {
                              case 0:
                                 var40[var10001] = var63;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[18];
                                    fd_3_647 = d(15372, var31 ^ 3114316390836036882L);
                                    fd_60_652 = d(11444, var31 ^ 5942358707246790061L);
                                    fd_8_662 = d(1992, var31 ^ 3806604048102645468L);
                                    fd_6y_644 = d(29773, var31 ^ 2644214716278156629L);
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "\u008dÙ\u0095HØþÕ m]{b\u0087~n¢";
                                    int var5 = "\u008dÙ\u0095HØþÕ m]{b\u0087~n¢".length();
                                    byte var2 = 0;

                                    do {
                                       int var48 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var48, var2).getBytes("ISO-8859-1");
                                       var48 = var3++;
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
                                       var63 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var62 = -1;
                                       var6[var48] = var63;
                                    } while (var2 < var5);

                                    p = var6;
                                    q = new Long[2];
                                    fd_6O_646 = e(10701, var31 ^ 6442776915889279638L);
                                    KProperty[] var33 = new KProperty[]{
                                       Reflection.property1(
                                          (PropertyReference1)(
                                             new PropertyReference1Impl(
                                                C_49_188.class, b(28697, 7484701814672469665L ^ var31), b(18399, 1870337182507440485L ^ var31), 0
                                             )
                                          )
                                       ),
                                       Reflection.property1(
                                          (PropertyReference1)(
                                             new PropertyReference1Impl(
                                                C_49_188.class, b(5911, 1235872021777140135L ^ var31), b(11218, 1927272784339072371L ^ var31), 0
                                             )
                                          )
                                       )
                                    };
                                    fd_9_665 = var33;
                                    fd_6o_654 = new C_6c_283(null);
                                    return;
                                 }
                                 break;
                              default:
                                 var40[var10001] = var63;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "¢\u0081\r5í\rÜlNM´X\u00133\u0016-";
                                 var16 = "¢\u0081\r5í\rÜlNM´X\u00133\u0016-".length();
                                 var13 = 0;
                           }

                           byte var47 = var13;
                           var13 += 8;
                           var18 = var15.substring(var47, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var55 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var59 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var36);
                  break;
               default:
                  var29[var27++] = var51;
                  if ((var36 += var25) < var28) {
                     var25 = var26.charAt(var36);
                     continue label72;
                  }

                  var26 = "ÓÙ×;Nè\u0099©\u008d\u0006Ö\u0016ÎÃ\tn@\u0083!æìQÇ\t´uöå\u0012öÂ\u0093\u0018óªÏ\u009c\u0096eD \u001eE^A\u001fc¥ñ=°§W\u001d\u0088r÷";
                  var28 = "ÓÙ×;Nè\u0099©\u008d\u0006Ö\u0016ÎÃ\tn@\u0083!æìQÇ\t´uöå\u0012öÂ\u0093\u0018óªÏ\u009c\u0096eD \u001eE^A\u001fc¥ñ=°§W\u001d\u0088r÷"
                     .length();
                  var25 = ' ';
                  var36 = -1;
            }

            var37 = var26.substring(++var36, var36 + var25);
            var10001 = 0;
         }
      }
   }

   @Override
   public void h(@NotNull PlayerRespawnEvent var1) {
      this.m_9_1662(new Object[0]);
   }

   @Override
   public void h(@NotNull PlayerTeleportEvent var1) {
      this.m_9_1662(new Object[0]);
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketSendEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 89826412417849L;
      long var6 = var4 ^ 101879931931221L;
      if (var1 == Server.ENTITY_VELOCITY && !var2.isCancelled()) {
         WrapperPlayServerEntityVelocity var10000 = var3 instanceof WrapperPlayServerEntityVelocity ? (WrapperPlayServerEntityVelocity)var3 : null;
         if ((var3 instanceof WrapperPlayServerEntityVelocity ? (WrapperPlayServerEntityVelocity)var3 : null) == null) {
            return false;
         }

         WrapperPlayServerEntityVelocity var8 = var10000;
         Player var12 = (Player)var2.getPlayer();
         if (var12 == null) {
            return false;
         }

         Player var9 = var12;
         if (var8.getEntityId() != var9.getEntityId()) {
            return false;
         }

         Vector3d var10 = var8.getVelocity();
         double var10001 = var10.x;
         double var10002 = var10.y;
         Object[] var10005 = new Object[]{null, null, var10.z};
         var10005[1] = var10002;
         var10005[0] = var10001;
         if (this.m_4_R1(var10005)) {
            Location var13 = var9.getLocation();
            Object[] var10006 = new Object[]{null, null, null, var6};
            var10006[2] = true;
            var10006[1] = var9;
            var10006[0] = var13;
            if (this.m_2_1664(var10006)) {
               Location var11 = var9.getLocation();
               this.fd_7_653 = new C_22_116(
                  var10.x,
                  var10.y,
                  var10.z,
                  var10.x,
                  var10.y,
                  var10.z,
                  !this.h().m_h_R10().h(var11),
                  var11.clone(),
                  System.currentTimeMillis(),
                  false,
                  null,
                  0,
                  0,
                  0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  null,
                  d(3849, 943028047424134120L ^ var4),
                  null
               );
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public void x() {
      long var1 = a ^ 74976802270825L;
      long var3 = var1 ^ 16550980661709L;
      long var5 = var1 ^ 80446749292293L;
      if (this.fd_7_653 != null) {
         C_22_116 var7 = this.fd_7_653;
         Player var8 = this.h();
         Location var9 = var8.getLocation();
         Object[] var10006 = new Object[]{null, null, null, var5};
         var10006[2] = false;
         var10006[1] = var8;
         var10006[0] = var9;
         if (!this.m_2_1664(var10006)) {
            this.m_9_1662(new Object[0]);
         } else {
            int var10 = var7.m_2_R3(new Object[0]);
            var7.m_4_R0(new Object[]{var10 + 1});
            if (!var7.m_2_R6(new Object[0])) {
               if (var7.m_2_R3(new Object[0]) <= d(23084, 4054036878070379409L ^ var1)) {
                  return;
               }

               var7.m_6n_R1(new Object[]{true});
               var7.m_6_1065(var7.m_0_R0(new Object[0]) ? b(13880, 8374822037822806035L ^ var1) : b(9259, 4735592962157644327L ^ var1));
            }

            if (System.currentTimeMillis() - var7.m_6_R0(new Object[0]) >= e(24670, 2111137147137485738L ^ var1)) {
               this.m_4_R0(new Object[]{var7, var8, var3, var7.m_6_R1(new Object[0]), var9});
               var7.m_6_1063(var9.clone());
            }
         }
      }
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 132411544608196L;
      long var6 = var4 ^ 56418722660960L;
      long var8 = var4 ^ 129157809095848L;
      if (this.fd_7_653 != null) {
         C_22_116 var10 = this.fd_7_653;
         var10.m_3_R1(new Object[]{System.currentTimeMillis()});
         Player var11 = var1.getPlayer();
         Object[] var10006 = new Object[]{null, null, null, var8};
         var10006[2] = false;
         var10006[1] = var11;
         var10006[0] = var2;
         if (!this.m_2_1664(var10006)) {
            this.m_9_1662(new Object[0]);
         } else {
            if (!var10.m_2_R6(new Object[0])) {
               int var12 = var10.m_2_R3(new Object[0]);
               var10.m_4_R0(new Object[]{var12 + 1});
               double var18 = var3.getY() - var2.getY();
               Object[] var10003 = new Object[]{null, var10.m_6l_1062(new Object[0])};
               var10003[0] = var10.m_6_R3(new Object[0]);
               double var14 = C_6__280.m_2_R0(var10003);
               boolean var16 = Math.abs(var18 - var10.m_6Y_1040(new Object[0])) <= 0.005;
               Object[] var10004 = new Object[]{null, var14};
               var10004[0] = var18;
               boolean var17 = this.m_1_R0(var10004);
               if (!var16 && !var17) {
                  if (var10.m_2_R3(new Object[0]) <= d(3179, 6307480647947900532L ^ var4)) {
                     var10.m_6_1063(var3.clone());
                     return;
                  }

                  var10.m_6n_R1(new Object[]{true});
                  var10.m_6_1065(var10.m_0_R0(new Object[0]) ? b(21526, 6439422566892603816L ^ var4) : b(17759, 7768659363501775095L ^ var4));
               } else {
                  var10.m_6n_R1(new Object[]{true});
                  var10.m_6_1065(var17 && !var16 ? b(9311, 629927003070298613L ^ var4) : b(25566, 9148384744303935063L ^ var4));
               }
            }

            this.m_4_R0(new Object[]{var10, var11, var6, var2, var3});
            var10.m_6_1063(var3.clone());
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3935;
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
            throw new RuntimeException("me/rerere/matrix/_/49", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/49" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2273;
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
            throw new RuntimeException("me/rerere/matrix/_/49", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/49" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10915;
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
            throw new RuntimeException("me/rerere/matrix/_/49", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/49" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
