package me.rerere.matrix._;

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
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_0A_11;
import me.rerere.matrix.C__.C_0T_30;
import me.rerere.matrix.C__.C_1O_83;
import me.rerere.matrix.C__.C_29_123;
import me.rerere.matrix.C__.C_6t_300;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientAnimation;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPositionAndRotation;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.kotlin.TuplesKt;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.collections.MapsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1Impl;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Reflection;
import me.rerere.matrix.thirdparty.kotlin.ranges.RangesKt;
import me.rerere.matrix.thirdparty.kotlin.reflect.KProperty;
import me.rerere.matrix.thirdparty.kotlin.time.Duration;
import me.rerere.matrix.thirdparty.kotlin.time.DurationKt;
import me.rerere.matrix.thirdparty.kotlin.time.DurationUnit;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.player.PlayerItemConsumeEvent;

public final class eh extends kf {
   private boolean fd_8_1233;
   private double fd_6O_1234;
   @NotNull
   private final C_29_123 fd_6w_1235;
   @NotNull
   private final C_29_123 fd_6n_1236;
   private double fd_6M_1237;
   @NotNull
   private final C_1O_83 fd_6q_1238;
   private int fd_6Y_1239;
   private int fd_9_1240;
   @NotNull
   private final C_1O_83 fd_6f_1241;
   @NotNull
   private final C_1O_83 fd_6v_1242;
   @NotNull
   private final C_1O_83 fd_6__1243;
   @NotNull
   private final C_1O_83 fd_6y_1244;
   private int fd_6i_1245;
   @NotNull
   private final C_1O_83 fd_6u_1246;
   private double fd_6J_1247;
   private int fd_6x_1248;
   private static boolean fd_3_1249;
   @NotNull
   public static final in name;
   private double fd_60_1250;
   @NotNull
   private final C_1O_83 fd_6Q_1251;
   private double fd_6g_1252;
   private long fd_66_1254;
   private double fd_6l_1255;
   @NotNull
   private final C_1O_83 fd_6A_1256;
   @NotNull
   private final C_1O_83 fd_6C_1257;
   @NotNull
   private final C_1O_83 fd_6e_1258;
   private static Matrix[] fd_6o_1259;
   private static final long a = aq.a(-2203682177018031910L, -8524971171778520497L, MethodHandles.lookup().lookupClass()).a(190789778142494L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   public void m_6_2663(@NotNull PlayerItemConsumeEvent var1, long var2) {
      if (this.fd_8_1233) {
         this.fd_8_1233 = (boolean)d(16818, 4063624845399887259L ^ var2);
         var1.setCancelled(true);
      }
   }

   static {
      long var31 = a ^ 87477080825824L;
      Matrix[] var10000 = new Matrix[3];
      m_6_2673(var10000);
      Cipher var22;
      Cipher var38 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var38.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[51];
      int var27 = 0;
      String var26 = "\u0001^`Sâ\u009e)Ê;\u0007é K\u000bT:î²X\u0085í\u0088&VêÛz_|ÿõ\u00190\u001aNö\u001f\u00adt6\u008e\u001dÌÞfÂG4\u009c1°tpÌA\u0006¹lZ`¥\u009cuºÓ¥(!Zê§\u0019Ðª2»9ì\b\u001e\u008c i\u00841Iw»åÝDÀör<ùàë7\u0088ßNrÈ1²È\u000eñ»4\t\u0091j8\u008dN\u0086\u00016ÂÎ\u00157\u0010u\u0092ý{\u0001¶Ì@\u000e\u009e2@&\u0098\u001e8klÊ\u0016 UK÷U·SµÇK{¦\u001e\u0005\u0099?hI³°û·V\u0012õn(\u008enpû¡ÅÙ[°Á\u0082J24\u0098\u009a\u008f§\u009e¿Dà¶;J6\u0002\u0090~\u0010\fWe\u001f\u001bë'ÀJ3 ÇF\u0096Ï'A6Âaù(Éÿ\u0099\u0011Å\t¦0¨\u009c i}\u0097û\u0093þ\u00ad\u0018\u0094F\u0010\"\u0092\u0088È6\u0082ëDãií\u000fÆÈ\u001c\u009e8y\u0016Ü¶\u0011µ÷=1\u00064Ýé\u0082\u009cN\\O§A\u008f\u0090~e;ã\rê]\\d\u00ad)ÓÑ\\\u001e\u0001E\u0081\u0095\u0000McTz\u0018\u000bòóé\u0092ëò\u0018ò(\u0095Ör`«Dxw\u0016\u008e.*\u0087ð\u0014~úh§Ò«% j«}ü\u0016û\u001e\u0095|Ò\b!BÅ\u00133$ v\u0087¼+ÛÈ\u0087\u009f\u000fÈ:¾ Ï·R°Z\u001a\u0085ÃÉmÜ½µp\u001cF\u0007\u0089¿(gbV\u0013æ\u008cR\f#\u0018Ü\u008eÍ\u008a\u0085GÛu\u0005\u0088Ò]gubhÓÜ\u0014YÒ\u0080g¨#Ð\u0017ÍÀQ\u0010¦ûgCYÎ\u0004X\u001eC\u0003ú~q\nÐ âe÷Ði\u0098\u0019þ@:\u0001NâÏk\u001bã¬\u0090{{o\u0000\u009e .\u0018Åí\fÜv(Ö\u0088rÄÊ_¼âRDê\u0014²Qü?\u0000fä\fX\u0089m@|o\u0084ÙuaF¦L!,ÙûoS\u0082\u0018\u0018\u0090\bU3¬æ4\u0097£\u0013AÈ`\u0006R¨\u0005J¹\u00194w\u001d(»W%\u0000i\u0090F\u0019<»\u0002Î(å\u0087\u0094GyGô\u0012fwãÆJÔI\\\u0010\u009dUÜyÝ%\u0082\u001c\u0012!\u0010fVi:\t\u008c !®²®¯^Þ>A\u0010TEè\u0089híÆpH\u0090g\u007f7sY\u0004\u0018)\u00adè\u009e;Mk¡óïYoô\u0083¹¥wd(é\noË\u0084 h¨\u0089\u001b÷ÄåèCdNI¾ÇNß\u0018\u0013CËI\u0003+|\u0086¿\u001d\u009dÞá\u0086ñ@Ê»¤<\u001946¨Èäõ\u0082\"\u0002É¿\u0087Ç¥Ó\u0091Ë6§@¢Ð\u0019\u009fMY\u0015åô\u0098Çój\u0019¨\u008añ\u0013ÎÄ\u001cHà¿ü\u0089öì\u0003Mþöß$ÞéO\u0010\u007f\u0018x\u009fw-u-\u001bWB¥P.Ó\u0018ê\u0092ù>#\u001b\u0083h\u0080\u0083\u0010\u009b@¶\u0010Ñ\u0081G\u0019¿R+¾\u000e-ÍÇ(\u009b\u0090XøKóÆøµ\u008aéÃ\u0080\u0093³ÔT*ù6¤¢k.ú>\u0087I6\u0089\u009fû\u0002#\"\u0081r\u000e¾Ç@\u0090¿T®\u0095&\u008bÄ5~\u001c´Û\u0090Lª\u0000p\u008bÁ5-àç¬íHòîâ\u000e~}\u0003_öë\u0015\u0012a¾\u008d ^\u0001.\u0013¶\u001c@¼¾0U\u008fè\u0085ð^Lo\u0088Æ¯(\u0084ai\u0098LZU\u0085c\u008f\u008c\u0017\u001d9ñR}-¬öy\u0095µ\u0090¢\u001cÛ\u0092Ð\u0000»iaz··ûlÐd(¥<\nCØ¬A\u001b³¥û\u000fØð\u0004ÿ\u0088\u0007\u009d8\u008b\u0010§^2Gñ£\u008eÐª\u007f\u0017ÈGé×»\u0097È ðÏÈ\u0094îÀý\u0098²\u0080$5\u001fä\u0012îHZÐ\u0015\u0094\u0088§Qûa\u000e\u001c\u0096%\u001e÷0ºg\u0099%\u001eE÷\b/=Ç\r\u009crùáçe§\"Ò¸\u009aRÖ%\u009b×¬\u0002j\u0080¯ià\b[Â\u0001ÊêÑ\u0017éæìNe8\u00153\nÈºâMIe¸&h\u0090¦n\u008d*Y¨]\u0093'©AèßF³åþm¬f(Rp\u007f?{þr\u00935\tÓrò^\reê\u00883\"9s(Þ\u0098YØ\u0017s\r'Íyvû¤2Þ\u0000*Øm¶\u009d\u0092\u0003V7:UãB`5\"ýíù\u0004±?»Ü\u0018Ð\u0015r\u0084Y\u009a\u0083¥vþ¸\u000f¢(àÜ\u008c^\u008e\u008f°\u009fô\u0085(d 0â7<\t¦¡º\u000f'Ö^¶\u009fâÙù\u0097û\u008e\baP%ÒÍxÖYPDÒ;Éw¼\u008d¼\u0010ËürÃ°\u0005j\u009dP_'´\u0002tÌ¡H'Î11\u007f\u0016*=xBí\u0002½·}{óUlÙ¼VAßï×ÀgC\u0005\u008a\u0083\u0007\u0014IRO\u008foÀüx£¼\u009eòBþ+·ó#8tA\u008dä©\u00184^\u001eÒU)8³`\u001cú\u0093K\u0018·ùº@\u0092g\u0015õ¸/qSW×\u000bäÝ\u0081\u009f\u0019¦ßáP8\u0004Y6+\rB\u0011\\e¤Ð\u0010àaÝ,\u0017Ç.¸\u0011ÖiY2KiÎ\u001e!¤\u000bÿ\u008dGà\u0000 K;³À\u007f\u00842Tm`è\u009dÃr~#\u0015o0\u0000M\u0014\u0001nðÝ\u000eé& n\u0091\u0014\u0088'Ã\rÈµ\u0010+ÜÆA°\u008b'aya;Gé#¸ð\u001c\u008b\u0080\u0000yH\u0091\fÇ6\u001f\u0010\u0015h\f\u0015ÑQ{òÝ¢H/\u0015_\u0080\u008e Ë=. îdµµË)D\u000b@\b¬¿)\u0004^u\u0018Þ\u00980iDø\f\u000eÿÐæ\u0010è\u000f\u0019ÉºDe[\u0000J)\u0010\rXGa\u0018 \u00adò%è½\u008a=ï«\u009e\u0082¸¼\u0081ð\u001f\u0094\u0095ÇF\u008b©u á8¤l¼®\u0096t\u0091\u0082æ¯ÐCËLcCZ²Î!ò/F:)¯\u0002¸j«(\u0091\nÎ¶Æáõ»Á·\u0081\u0082¹\u009b\u0014PÑ×\u0087ÃÓñÅ\u0093SFj§0ñÐ\u0084\u000bIÿ¾¿  Ú\u0018='\u008d\u009c\u008e\u0013ûÙ\u009aÃ°1¶9\u009f¨\u0097·í\t@Øú\u0004(ì\u0013ñ=K7Mo\u009fÏ/\ry0=È\u0013\u00060n\u00961_þ\u001f\u0098´è«uÿª¦£$?\u0097Ïhà\u0018}tÑ\u0010OûêJïò2\u0001¼wk6*\u0081\u008fÐ¾t\u0089» ÊâR\u0088\u000e\u008eÄ\u0086\u0000àXèóY,^E®\fç¡ïz=\u001dQ`\u0018Än´((KÀÚI½T¼kd¬\"Q\r´\u0017 \u0098E9\u001c\u00adZ(\u008arò9Ï¤²êD\r¿\u0007Û\u001d°\\³";
      int var28 = "\u0001^`Sâ\u009e)Ê;\u0007é K\u000bT:î²X\u0085í\u0088&VêÛz_|ÿõ\u00190\u001aNö\u001f\u00adt6\u008e\u001dÌÞfÂG4\u009c1°tpÌA\u0006¹lZ`¥\u009cuºÓ¥(!Zê§\u0019Ðª2»9ì\b\u001e\u008c i\u00841Iw»åÝDÀör<ùàë7\u0088ßNrÈ1²È\u000eñ»4\t\u0091j8\u008dN\u0086\u00016ÂÎ\u00157\u0010u\u0092ý{\u0001¶Ì@\u000e\u009e2@&\u0098\u001e8klÊ\u0016 UK÷U·SµÇK{¦\u001e\u0005\u0099?hI³°û·V\u0012õn(\u008enpû¡ÅÙ[°Á\u0082J24\u0098\u009a\u008f§\u009e¿Dà¶;J6\u0002\u0090~\u0010\fWe\u001f\u001bë'ÀJ3 ÇF\u0096Ï'A6Âaù(Éÿ\u0099\u0011Å\t¦0¨\u009c i}\u0097û\u0093þ\u00ad\u0018\u0094F\u0010\"\u0092\u0088È6\u0082ëDãií\u000fÆÈ\u001c\u009e8y\u0016Ü¶\u0011µ÷=1\u00064Ýé\u0082\u009cN\\O§A\u008f\u0090~e;ã\rê]\\d\u00ad)ÓÑ\\\u001e\u0001E\u0081\u0095\u0000McTz\u0018\u000bòóé\u0092ëò\u0018ò(\u0095Ör`«Dxw\u0016\u008e.*\u0087ð\u0014~úh§Ò«% j«}ü\u0016û\u001e\u0095|Ò\b!BÅ\u00133$ v\u0087¼+ÛÈ\u0087\u009f\u000fÈ:¾ Ï·R°Z\u001a\u0085ÃÉmÜ½µp\u001cF\u0007\u0089¿(gbV\u0013æ\u008cR\f#\u0018Ü\u008eÍ\u008a\u0085GÛu\u0005\u0088Ò]gubhÓÜ\u0014YÒ\u0080g¨#Ð\u0017ÍÀQ\u0010¦ûgCYÎ\u0004X\u001eC\u0003ú~q\nÐ âe÷Ði\u0098\u0019þ@:\u0001NâÏk\u001bã¬\u0090{{o\u0000\u009e .\u0018Åí\fÜv(Ö\u0088rÄÊ_¼âRDê\u0014²Qü?\u0000fä\fX\u0089m@|o\u0084ÙuaF¦L!,ÙûoS\u0082\u0018\u0018\u0090\bU3¬æ4\u0097£\u0013AÈ`\u0006R¨\u0005J¹\u00194w\u001d(»W%\u0000i\u0090F\u0019<»\u0002Î(å\u0087\u0094GyGô\u0012fwãÆJÔI\\\u0010\u009dUÜyÝ%\u0082\u001c\u0012!\u0010fVi:\t\u008c !®²®¯^Þ>A\u0010TEè\u0089híÆpH\u0090g\u007f7sY\u0004\u0018)\u00adè\u009e;Mk¡óïYoô\u0083¹¥wd(é\noË\u0084 h¨\u0089\u001b÷ÄåèCdNI¾ÇNß\u0018\u0013CËI\u0003+|\u0086¿\u001d\u009dÞá\u0086ñ@Ê»¤<\u001946¨Èäõ\u0082\"\u0002É¿\u0087Ç¥Ó\u0091Ë6§@¢Ð\u0019\u009fMY\u0015åô\u0098Çój\u0019¨\u008añ\u0013ÎÄ\u001cHà¿ü\u0089öì\u0003Mþöß$ÞéO\u0010\u007f\u0018x\u009fw-u-\u001bWB¥P.Ó\u0018ê\u0092ù>#\u001b\u0083h\u0080\u0083\u0010\u009b@¶\u0010Ñ\u0081G\u0019¿R+¾\u000e-ÍÇ(\u009b\u0090XøKóÆøµ\u008aéÃ\u0080\u0093³ÔT*ù6¤¢k.ú>\u0087I6\u0089\u009fû\u0002#\"\u0081r\u000e¾Ç@\u0090¿T®\u0095&\u008bÄ5~\u001c´Û\u0090Lª\u0000p\u008bÁ5-àç¬íHòîâ\u000e~}\u0003_öë\u0015\u0012a¾\u008d ^\u0001.\u0013¶\u001c@¼¾0U\u008fè\u0085ð^Lo\u0088Æ¯(\u0084ai\u0098LZU\u0085c\u008f\u008c\u0017\u001d9ñR}-¬öy\u0095µ\u0090¢\u001cÛ\u0092Ð\u0000»iaz··ûlÐd(¥<\nCØ¬A\u001b³¥û\u000fØð\u0004ÿ\u0088\u0007\u009d8\u008b\u0010§^2Gñ£\u008eÐª\u007f\u0017ÈGé×»\u0097È ðÏÈ\u0094îÀý\u0098²\u0080$5\u001fä\u0012îHZÐ\u0015\u0094\u0088§Qûa\u000e\u001c\u0096%\u001e÷0ºg\u0099%\u001eE÷\b/=Ç\r\u009crùáçe§\"Ò¸\u009aRÖ%\u009b×¬\u0002j\u0080¯ià\b[Â\u0001ÊêÑ\u0017éæìNe8\u00153\nÈºâMIe¸&h\u0090¦n\u008d*Y¨]\u0093'©AèßF³åþm¬f(Rp\u007f?{þr\u00935\tÓrò^\reê\u00883\"9s(Þ\u0098YØ\u0017s\r'Íyvû¤2Þ\u0000*Øm¶\u009d\u0092\u0003V7:UãB`5\"ýíù\u0004±?»Ü\u0018Ð\u0015r\u0084Y\u009a\u0083¥vþ¸\u000f¢(àÜ\u008c^\u008e\u008f°\u009fô\u0085(d 0â7<\t¦¡º\u000f'Ö^¶\u009fâÙù\u0097û\u008e\baP%ÒÍxÖYPDÒ;Éw¼\u008d¼\u0010ËürÃ°\u0005j\u009dP_'´\u0002tÌ¡H'Î11\u007f\u0016*=xBí\u0002½·}{óUlÙ¼VAßï×ÀgC\u0005\u008a\u0083\u0007\u0014IRO\u008foÀüx£¼\u009eòBþ+·ó#8tA\u008dä©\u00184^\u001eÒU)8³`\u001cú\u0093K\u0018·ùº@\u0092g\u0015õ¸/qSW×\u000bäÝ\u0081\u009f\u0019¦ßáP8\u0004Y6+\rB\u0011\\e¤Ð\u0010àaÝ,\u0017Ç.¸\u0011ÖiY2KiÎ\u001e!¤\u000bÿ\u008dGà\u0000 K;³À\u007f\u00842Tm`è\u009dÃr~#\u0015o0\u0000M\u0014\u0001nðÝ\u000eé& n\u0091\u0014\u0088'Ã\rÈµ\u0010+ÜÆA°\u008b'aya;Gé#¸ð\u001c\u008b\u0080\u0000yH\u0091\fÇ6\u001f\u0010\u0015h\f\u0015ÑQ{òÝ¢H/\u0015_\u0080\u008e Ë=. îdµµË)D\u000b@\b¬¿)\u0004^u\u0018Þ\u00980iDø\f\u000eÿÐæ\u0010è\u000f\u0019ÉºDe[\u0000J)\u0010\rXGa\u0018 \u00adò%è½\u008a=ï«\u009e\u0082¸¼\u0081ð\u001f\u0094\u0095ÇF\u008b©u á8¤l¼®\u0096t\u0091\u0082æ¯ÐCËLcCZ²Î!ò/F:)¯\u0002¸j«(\u0091\nÎ¶Æáõ»Á·\u0081\u0082¹\u009b\u0014PÑ×\u0087ÃÓñÅ\u0093SFj§0ñÐ\u0084\u000bIÿ¾¿  Ú\u0018='\u008d\u009c\u008e\u0013ûÙ\u009aÃ°1¶9\u009f¨\u0097·í\t@Øú\u0004(ì\u0013ñ=K7Mo\u009fÏ/\ry0=È\u0013\u00060n\u00961_þ\u001f\u0098´è«uÿª¦£$?\u0097Ïhà\u0018}tÑ\u0010OûêJïò2\u0001¼wk6*\u0081\u008fÐ¾t\u0089» ÊâR\u0088\u000e\u008eÄ\u0086\u0000àXèóY,^E®\fç¡ïz=\u001dQ`\u0018Än´((KÀÚI½T¼kd¬\"Q\r´\u0017 \u0098E9\u001c\u00adZ(\u008arò9Ï¤²êD\r¿\u0007Û\u001d°\\³"
         .length();
      char var25 = ' ';
      int var37 = -1;

      label81:
      while (true) {
         String var39 = var26.substring(++var37, var37 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var39.getBytes("ISO-8859-1"));
            String var55 = b(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var55;
                  if ((var37 += var25) >= var28) {
                     f = var29;
                     g = new String[51];
                     n = new HashMap(13);
                     Cipher var11;
                     Cipher var41 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var41.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[15];
                     int var14 = 0;
                     String var15 = "\u0095£_\u001e)\u0081½\u001aeÞ\u0095@6L\u0019$×H¿\u0085~\u0012z·N×Q4CÝ1õäUÞÑfX`[CÀ¶^\u008c\u009f\u008e\u0013·}Ü§?!¢àØg\u008d\u001fÀÊb´\\\u009b\u009a\\û\u0018/Ú\u0082ä\u0085å\u008b)ä\u001f#\u0095\u0090Û4¤\tßt[@af.ÊäòßT^`½ª\u0001";
                     int var16 = "\u0095£_\u001e)\u0081½\u001aeÞ\u0095@6L\u0019$×H¿\u0085~\u0012z·N×Q4CÝ1õäUÞÑfX`[CÀ¶^\u008c\u009f\u008e\u0013·}Ü§?!¢àØg\u008d\u001fÀÊb´\\\u009b\u009a\\û\u0018/Ú\u0082ä\u0085å\u008b)ä\u001f#\u0095\u0090Û4¤\tßt[@af.ÊäòßT^`½ª\u0001"
                        .length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var42 = var17;
                        var10001 = var14++;
                        long var59 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var65 = -1;

                        while (true) {
                           long var19 = var59;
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
                           long var70 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var65) {
                              case 0:
                                 var42[var10001] = var70;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[15];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    Cipher var43 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var43.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[7];
                                    int var3 = 0;
                                    String var4 = "mû@g\u0097~ÔÕz\u000b>Ì\u009cS> [?·ªt\u00176Oí\u000eÉ\u0080Ì\n\bü}.2Jï¨þÌ";
                                    int var5 = "mû@g\u0097~ÔÕz\u000b>Ì\u009cS> [?·ªt\u00176Oí\u000eÉ\u0080Ì\n\bü}.2Jï¨þÌ".length();
                                    byte var2 = 0;

                                    label47:
                                    while (true) {
                                       int var51 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var51, var2).getBytes("ISO-8859-1");
                                       long[] var44 = var6;
                                       var51 = var3++;
                                       long var62 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var68 = -1;

                                       while (true) {
                                          long var8 = var62;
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
                                          var70 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var68) {
                                             case 0:
                                                var44[var51] = var70;
                                                if (var2 >= var5) {
                                                   p = var6;
                                                   q = new Long[7];
                                                   KProperty[] var33 = new KProperty[d(6348, 5261286332156579579L ^ var31)];
                                                   var33[0] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class,
                                                            b(5472, 1171356621411276460L ^ var31),
                                                            b(27580, 2361437465304279125L ^ var31),
                                                            0
                                                         )
                                                      )
                                                   );
                                                   var33[1] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class,
                                                            b(4779, 5947277133460492658L ^ var31),
                                                            b(31922, 1529685864137801585L ^ var31),
                                                            0
                                                         )
                                                      )
                                                   );
                                                   var33[2] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class, b(662, 8977646015764578634L ^ var31), b(16311, 3041649927867694177L ^ var31), 0
                                                         )
                                                      )
                                                   );
                                                   var33[3] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class,
                                                            b(27477, 6551492553247369367L ^ var31),
                                                            b(19250, 7386595744852969699L ^ var31),
                                                            0
                                                         )
                                                      )
                                                   );
                                                   var33[4] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class,
                                                            b(4217, 2805606155392766892L ^ var31),
                                                            b(29244, 3389557938087735804L ^ var31),
                                                            0
                                                         )
                                                      )
                                                   );
                                                   var33[5] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class,
                                                            b(25985, 2421457996328445526L ^ var31),
                                                            b(30708, 1943434576007869476L ^ var31),
                                                            0
                                                         )
                                                      )
                                                   );
                                                   var33[d(6148, 6617220780630314551L ^ var31)] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class, b(659, 8671073765455446371L ^ var31), b(17527, 6486939904180127621L ^ var31), 0
                                                         )
                                                      )
                                                   );
                                                   var33[d(1422, 1119142628793029560L ^ var31)] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class,
                                                            b(26045, 4086837939936110147L ^ var31),
                                                            b(2895, 4500296607422990472L ^ var31),
                                                            0
                                                         )
                                                      )
                                                   );
                                                   var33[d(27353, 4132808619582061803L ^ var31)] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class,
                                                            b(20435, 2717767621621746726L ^ var31),
                                                            b(25113, 1063923551058239981L ^ var31),
                                                            0
                                                         )
                                                      )
                                                   );
                                                   var33[d(3288, 4141581335415659232L ^ var31)] = Reflection.property1(
                                                      (PropertyReference1)(
                                                         new PropertyReference1Impl(
                                                            eh.class,
                                                            b(13332, 1303644687373596638L ^ var31),
                                                            b(26133, 8314441200110675393L ^ var31),
                                                            0
                                                         )
                                                      )
                                                   );
                                                   fd_7_1253 = var33;
                                                   name = new in(null);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var44[var51] = var70;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "s\u0085sâ±Á\u001fõ\u008aòEJOTCª";
                                                var5 = "s\u0085sâ±Á\u001fõ\u008aòEJOTCª".length();
                                                var2 = 0;
                                          }

                                          byte var53 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var53, var2).getBytes("ISO-8859-1");
                                          var44 = var6;
                                          var51 = var3++;
                                          var62 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var68 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var42[var10001] = var70;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "Ä\\·(¨KÒÒÃ\u0080¯\u0094\u0014!bq";
                                 var16 = "Ä\\·(¨KÒÒÃ\u0080¯\u0094\u0014!bq".length();
                                 var13 = 0;
                           }

                           byte var50 = var13;
                           var13 += 8;
                           var18 = var15.substring(var50, var13).getBytes("ISO-8859-1");
                           var42 = var17;
                           var10001 = var14++;
                           var59 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var65 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var37);
                  break;
               default:
                  var29[var27++] = var55;
                  if ((var37 += var25) < var28) {
                     var25 = var26.charAt(var37);
                     continue label81;
                  }

                  var26 = "ßSÇç\u0097\u0007\u0014v\u0090\u008c:æ>\u008dt©\u0010$ù\u008a÷¡ûIä\u008e#ñRËª\u0005Ã";
                  var28 = "ßSÇç\u0097\u0007\u0014v\u0090\u008c:æ>\u008dt©\u0010$ù\u008a÷¡ûIä\u008e#ñRËª\u0005Ã".length();
                  var25 = 16;
                  var37 = -1;
            }

            var39 = var26.substring(++var37, var37 + var25);
            var10001 = 0;
         }
      }
   }

   @Override
   public void h(@NotNull Entity var1, @NotNull List var2) {
      long var3 = a ^ 108371911204507L;
      long var5 = (var3 ^ 100144056451619L) >>> 8;
      int var7 = (int)((var3 ^ 100144056451619L) << 56 >>> 56);
      long var8 = (var3 ^ 76407565533996L) >>> 8;
      int var10 = (int)((var3 ^ 76407565533996L) << 56 >>> 56);
      if (Matrix.damage.h().m_h_R13().h().h(this.h())
         && this.h().m_h_R17().m_2_3203(var8, (byte)var10, me.rerere.matrix._.n.timeout)
         && this.h().m_h_R17().m_4_3211(me.rerere.matrix._.n.size, var5, (byte)var7)
         && this.h(
            b(12772, 260262062778332009L ^ var3),
            b(12476, 5938398326422319641L ^ var3),
            MapsKt.mapOf(TuplesKt.to(b(28650, 3735307983732305246L ^ var3), b(20693, 1607547902546006630L ^ var3))),
            5
         )) {
         this.fd_8_1233 = (boolean)d(13572, 7354806731787952719L ^ var3);
      }
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 32800846658630L;
      long var6 = var4 ^ 66901995938938L;
      long var8 = (var4 ^ 110308412564932L) >>> 8;
      int var10 = (int)((var4 ^ 110308412564932L) << 56 >>> 56);
      long var11 = var4 ^ 111133669264233L;
      long var13 = var4 ^ 95726743980675L;
      long var15 = var4 ^ 57104676919191L;
      long var17 = var4 ^ 34239143037168L;
      if (var3 == null) {
         return false;
      }

      C_29_123 var19;
      boolean var54;
      label174: {
         var19 = this.fd_6w_1235;
         boolean var20 = false;
         PacketWrapper var21 = var3;
         boolean var22 = false;
         label173:
         if (!la.t(var1) && var1 != Client.INTERACT_ENTITY && var1 != Client.ATTACK) {
            if (var1 == Client.PLAYER_DIGGING) {
               PacketWrapper var23 = var21;
               boolean var24 = false;
               PacketWrapper var10000 = var23;
               if (!(var23 instanceof WrapperPlayClientPlayerDigging)) {
                  var10000 = null;
               }

               if (((WrapperPlayClientPlayerDigging)var10000 != null ? ((WrapperPlayClientPlayerDigging)var10000).getAction() : null)
                  == DiggingAction.RELEASE_USE_ITEM) {
                  break label173;
               }
            }

            if (var1 != Client.ANIMATION) {
               var54 = false;
               break label174;
            }
         }

         var54 = true;
      }

      if (var54) {
         var19.m_6_R0(new Object[0]).m_4_R1(new Object[]{new C_6t_300(var3, System.currentTimeMillis()), var17});
         if (var19.m_6_R0(new Object[0]).m_0_R0(new Object[]{var6})) {
            List var42 = CollectionsKt.toList(var19.m_6_R0(new Object[0]));
            boolean var46 = false;
            if (this.m_1_R0(new Object[0])
               && la.m_2_3047(var8, ((C_6t_300)var42.get(0)).m_6_R0(new Object[0]), (byte)var10)
               && ((C_6t_300)var42.get(1)).m_6_R0(new Object[0]) instanceof WrapperPlayClientPlayerDigging
               && Duration.compareTo_LRDsOJo/* $VF was: compareTo-LRDsOJo */(
                     this.h().m_5_R1(new Object[0]), DurationKt.toDuration(d(29004, 8087398156420891870L ^ var4), DurationUnit.MILLISECONDS)
                  )
                  < 0) {
               long var55 = ((C_6t_300)var42.get(1)).m_6_R1(new Object[0]);
               Object[] var10003 = new Object[]{null, ((C_6t_300)var42.get(0)).m_6_R1(new Object[0])};
               var10003[0] = var55;
               long var25 = C_0A_11.m_6_191(var10003);
               if ((e(8051, 7827369821089251119L ^ var4) <= var25 ? var25 < e(25568, 8371036161112196025L ^ var4) : false) && fd_3_1249) {
                  String var10001 = b(25797, 75684750657291408L ^ var4);
                  String var10002 = b(7670, 2784195864518622621L ^ var4);
                  Pair[] var27 = new Pair[]{
                     TuplesKt.to(b(6998, 5684439459203611400L ^ var4), "B"),
                     TuplesKt.to(b(692, 5977381301282398925L ^ var4), b(2818, 4294608813178612589L ^ var4))
                  };
                  this.h(var10001, var10002, MapsKt.mapOf(var27), this.m_1_R1(new Object[0]));
               }
            }

            if (this.m_9_2672(new Object[0])
               && ((C_6t_300)var42.get(0)).m_6_R0(new Object[0]) instanceof WrapperPlayClientPlayerFlying
               && ((C_6t_300)var42.get(1)).m_6_R0(new Object[0]) instanceof WrapperPlayClientPlayerDigging
               && ((C_6t_300)var42.get(2)).m_6_R0(new Object[0]) instanceof WrapperPlayClientAnimation
               && la.m_2_3047(var8, ((C_6t_300)var42.get(3)).m_6_R0(new Object[0]), (byte)var10)) {
               long var56 = ((C_6t_300)var42.get(3)).m_6_R1(new Object[0]);
               Object[] var63 = new Object[]{null, ((C_6t_300)var42.get(2)).m_6_R1(new Object[0])};
               var63[0] = var56;
               if (C_0A_11.m_6_191(var63) <= e(30595, 2506463302636459996L ^ var4)) {
                  long var57 = ((C_6t_300)var42.get(2)).m_6_R1(new Object[0]);
                  var63 = new Object[]{null, ((C_6t_300)var42.get(1)).m_6_R1(new Object[0])};
                  var63[0] = var57;
                  if (C_0A_11.m_6_191(var63) <= e(7951, 3770731911798013780L ^ var4)) {
                     long var58 = ((C_6t_300)var42.get(1)).m_6_R1(new Object[0]);
                     var63 = new Object[]{null, ((C_6t_300)var42.get(0)).m_6_R1(new Object[0])};
                     var63[0] = var58;
                     if (C_0A_11.m_6_191(var63) > e(17159, 2621395429335360345L ^ var4) && fd_3_1249) {
                        String var59 = b(17492, 1691318914751046708L ^ var4);
                        String var61 = b(11956, 1150294958173703891L ^ var4);
                        Pair[] var49 = new Pair[]{
                           TuplesKt.to(b(9087, 5766580408026710795L ^ var4), "C"),
                           TuplesKt.to(b(7040, 7948322045797071831L ^ var4), b(3867, 5711781862871986005L ^ var4))
                        };
                        this.h(var59, var61, MapsKt.mapOf(var49), this.m_2_R0(new Object[0]));
                     }
                  }
               }
            }

            if (this.m_1_R0(new Object[0])) {
               C_6t_300 var50 = (C_6t_300)var42.get(3);
               C_6t_300 var28 = (C_6t_300)var42.get(2);
               C_6t_300 var29 = (C_6t_300)var42.get(1);
               if (var50.m_6_R0(new Object[0]) instanceof WrapperPlayClientPlayerFlying
                  && var28.m_6_R0(new Object[0]) instanceof WrapperPlayClientPlayerDigging
                  && var29.m_6_R0(new Object[0]) instanceof WrapperPlayClientPlayerFlying
                  && var28.m_6_R1(new Object[0]) - var29.m_6_R1(new Object[0]) < e(17425, 8672120967602857036L ^ var4)
                  && var50.m_6_R1(new Object[0]) - var28.m_6_R1(new Object[0]) > e(3188, 8932762583863897134L ^ var4)
                  && fd_3_1249) {
                  String var60 = b(30399, 5500174851740997330L ^ var4);
                  String var62 = b(11956, 1150294958173703891L ^ var4);
                  Pair[] var30 = new Pair[]{
                     TuplesKt.to(b(9087, 5766580408026710795L ^ var4), "B"),
                     TuplesKt.to(b(7040, 7948322045797071831L ^ var4), b(29091, 7436103315500437998L ^ var4))
                  };
                  this.h(var60, var62, MapsKt.mapOf(var30), this.m_1_R1(new Object[0]));
               }
            }
         }
      }

      if (var1 == Client.ENTITY_ACTION) {
         PacketWrapper var39 = var3;
         boolean var43 = false;
         if (!(var39 instanceof WrapperPlayClientEntityAction)) {
            throw new ClassCastException(m_0_R0(new Object[]{var11, var39.getClass(), WrapperPlayClientEntityAction.class}));
         }

         WrapperPlayClientEntityAction var37 = (WrapperPlayClientEntityAction)var39;
         if (var37.getAction() == Action.START_SPRINTING) {
            this.fd_66_1254 = C_0A_11.m_2_192(new Object[0]);
         }
      }

      if (la.h(var2)) {
         this.fd_6i_1245 = C_0A_11.m_1_194(new Object[]{this.fd_66_1254}) <= e(7951, 3770731911798013780L ^ var4)
            ? RangesKt.coerceAtMost(this.fd_6i_1245 + 1, 5)
            : RangesKt.coerceAtLeast(this.fd_6i_1245 - 1, 0);
         if (this.fd_6i_1245 >= 3 && fd_3_1249 && this.m_4_R0(new Object[]{var15})) {
            this.h(b(22849, 2101792484432886045L ^ var4), b(26860, 643355792623667377L ^ var4), this.m_4_R2(new Object[]{var13}));
         }
      }

      if (la.t(var1)) {
         PacketWrapper var40 = var3;
         boolean var44 = false;
         if (!(var40 instanceof WrapperPlayClientPlayerPositionAndRotation)) {
            throw new ClassCastException(m_0_R0(new Object[]{var11, var40.getClass(), WrapperPlayClientPlayerPositionAndRotation.class}));
         }

         WrapperPlayClientPlayerPositionAndRotation var38 = (WrapperPlayClientPlayerPositionAndRotation)var40;
         boolean var41 = var38.hasPositionChanged();
         double var45 = var41 ? var38.getPosition().x : this.fd_6J_1247;
         double var47 = var41 ? var38.getPosition().y : this.fd_6l_1255;
         double var48 = var41 ? var38.getPosition().z : this.fd_6O_1234;
         double var51 = var45 - this.fd_6J_1247;
         double var52 = var47 - this.fd_6l_1255;
         double var31 = var48 - this.fd_6O_1234;
         if (this.fd_6Y_1239 > 0) {
            double var33 = Math.sqrt(var51 * var51 + var52 * var52 + var31 * var31);
            double var35 = Math.sqrt(this.fd_6M_1237 * this.fd_6M_1237 + this.fd_60_1250 * this.fd_60_1250 + this.fd_6g_1252 * this.fd_6g_1252);
            if (this.fd_6Y_1239 == 3 && Math.abs(var33 - var35) < 0.001 && (0.28 <= var33 ? var33 <= 0.281 : false) && this.fd_9_1240 > 0) {
               this.fd_6x_1248 = this.fd_9_1240;
            }
         }

         this.fd_6J_1247 = var45;
         this.fd_6l_1255 = var47;
         this.fd_6O_1234 = var48;
         this.fd_6M_1237 = var51;
         this.fd_60_1250 = var52;
         this.fd_6g_1252 = var31;
         if (this.fd_6Y_1239 > 0) {
            int var53 = this.fd_6Y_1239;
            this.fd_6Y_1239 = var53 + -1;
         }
      }

      if (la.h(var2)) {
         this.fd_6Y_1239 = d(1661, 4837867275055805414L ^ var4);
         this.fd_9_1240 = la.h(var3);
      }

      return false;
   }

   @Override
   public void x() {
      long var1 = a ^ 120609637701504L;
      long var3 = var1 ^ 131733961934981L;
      long var5 = var1 ^ 4472079660785L;
      if (this.m_5_2671(new Object[]{var5}) && this.fd_6x_1248 > 0) {
         Entity var7 = FoliaSupport.getNearbyEntityById(this.h(), this.fd_6x_1248);
         if (var7 != null && var7.getType() == EntityType.PLAYER && !this.h().isFlying() && fd_3_1249) {
            this.h(
               b(17946, 6886643522947288461L ^ var1),
               b(11956, 1150347887533712661L ^ var1),
               MapsKt.mapOf(TuplesKt.to(b(9087, 5766703400526047437L ^ var1), "E")),
               this.m_6_2664(new Object[]{var3})
            );
         }

         this.fd_6x_1248 = d(31791, 6875147018315850352L ^ var1);
      }
   }

   public eh(@NotNull mk var1) {
      long var2 = a ^ 127953467619289L;
      super(var1, jv.angle);
      this.fd_6A_1256 = C_0T_30.m_6_R0(this, b(27965, 7422116313205212894L ^ var2), true);
      this.fd_6e_1258 = C_0T_30.m_6_R0(this, b(23203, 4484155934135988579L ^ var2), 3);
      this.fd_6u_1246 = C_0T_30.m_6_R0(this, b(16328, 9073311401414251572L ^ var2), true);
      this.fd_6v_1242 = C_0T_30.m_6_R0(this, b(8942, 1875608171075815705L ^ var2), d(20839, 8549307191664242535L ^ var2));
      this.fd_6C_1257 = C_0T_30.m_6_R0(this, b(8500, 3390763373552585457L ^ var2), true);
      this.fd_6f_1241 = C_0T_30.m_6_R0(this, b(15057, 4394613675161243952L ^ var2), d(6348, 5261299319661110978L ^ var2));
      this.fd_6q_1238 = C_0T_30.m_6_R0(this, b(9309, 7850002914567475097L ^ var2), true);
      this.fd_6__1243 = C_0T_30.m_6_R0(this, b(29626, 6524859025579972688L ^ var2), d(6348, 5261299319661110978L ^ var2));
      this.fd_6Q_1251 = C_0T_30.m_6_R0(this, b(16887, 2511979324818303498L ^ var2), true);
      this.fd_6y_1244 = C_0T_30.m_6_R0(this, b(28990, 8809070975996041946L ^ var2), 5);
      this.fd_6n_1236 = new C_29_123(3);
      this.fd_6w_1235 = new C_29_123(4);
   }

   public static void m_6_2673(Matrix[] var0) {
      fd_6o_1259 = var0;
   }

   public static Matrix[] m_6_2674() {
      return fd_6o_1259;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27374;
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
            throw new RuntimeException("me/rerere/matrix/_/eh", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/eh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16137;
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
            throw new RuntimeException("me/rerere/matrix/_/eh", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/eh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10958;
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
            throw new RuntimeException("me/rerere/matrix/_/eh", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/eh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
