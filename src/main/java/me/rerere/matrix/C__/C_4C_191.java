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
import me.rerere.matrix._.cj;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.w;
import me.rerere.matrix._.xb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public class C_4C_191 extends kf {
   private boolean fd_9_682;
   private static int fd_6Q_683;
   private final xb fd_6i_684;
   private static double fd_6g_685;
   private static C_1C_74 fd_6f_686;
   private static int fd_6x_687;
   private static int fd_6w_688;
   private int fd_6A_689;
   private static int fd_6y_690;
   @Nullable
   private C_2a_151 fd_6q_691;
   private static int fd_6J_692;
   private static int fd_6n_693;
   private static int fd_7_694;
   private static int fd_6C_695;
   private final xb fd_6__696;
   private static boolean fd_6e_697;
   private static int fd_8_698;
   private int fd_6o_699;
   private final C_4K_199 fd_6u_700;
   private static final double[] fd_3_701;
   private static final long a = aq.a(1070653074116111208L, 9125922192821883813L, MethodHandles.lookup().lookupClass()).a(178856655191436L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   public C_4C_191(mk var1) {
      long var2 = a ^ 127961571011797L;
      super(var1);
      this.fd_6__696 = new xb(Double.class, d(2595, 8158816635042468450L ^ var2));
      this.fd_6o_699 = d(24421, 7102872482117044013L ^ var2);
      this.fd_6u_700 = new C_4K_199();
      this.fd_6i_684 = new xb(C_0y_62.class, d(14562, 5782282033381679278L ^ var2));
      this.fd_9_682 = (boolean)d(24421, 7102872482117044013L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.color});
   }

   public void m_2_1678(long var1, @NotNull EntityDamageByEntityEvent var3) {
      if (this.fd_9_682 && this.h() >= fd_6y_690) {
         this.fd_9_682 = (boolean)d(24421, 7102834513516384473L ^ var1);
         if (fd_6f_686 == C_1C_74.threshold) {
            var3.setDamage(0.0);
         }

         if (fd_6f_686 == C_1C_74.width) {
            var3.setCancelled(true);
         }
      }
   }

   public void m_6_1683(long var1, @NotNull EntityDamageByEntityEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 75001396273104L;
      if (w.t(w.token) && var3.getEntityType() == C_1W_90.fd_6_274.m_0_834(new Object[0])) {
         Player var9 = (Player)var3.getDamager();
         Entity var10 = var3.getEntity();
         double var11 = var9.getLocation().distance(var10.getLocation());
         if (var11 > 5.0 + (var9.getGameMode() == GameMode.CREATIVE ? 1.0 : 0.0)) {
            String var10001 = b(18289, 6802753797645137382L ^ var5);
            Object[] var10006 = new Object[]{null, var10.getType().name().toLowerCase(), cj.h(var11)};
            var10006[0] = var7;
            this.h(var10001, m_0_R0(var10006), 5);
            var3.setCancelled(true);
         }
      }
   }

   static {
      long var22 = a ^ 70300139767448L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[42];
      int var29 = 0;
      String var28 = "ú¸5'Lüþ®±ßFq\u001c¤\u0001q8\u0083\u0087\u0005°\u0014\u00aduµô\u0019\u0093\u000e|¯\u0085ðø\u0006NïH\u0086æ¯ljo;>\nÑ\u0090\nydT\u0003\u001e\u007f\u0088a 90w\u009d\u00adüò_%5¥¾^&(\u0090fzc)Üêqz}Â\u0007pgÜ\u0010ùËvt\u0002\u0086=Øò\u0012ø\bäÉÎd¿\u009a\u0092?¼%û\u0010 `í«\u001d¯ÐJQgXx\u009aøÏÛCÍn\u0084\u0095õ\u009dÞ\u001fæ\u0087\u0095}ûÜ.· ÷\u0086ê\u0012 ·\u008e\u0092a\u009b9\u0012¹¨\u008a«Æý]\u00ad3#E[ÑÏ¬\u0094iJ\u0018á\u0018\u009b\u0004Ô%ÿ±\u0093ì\u0090á^éÁ\u009fC\u0089\u009d²\u0017Gé\u000bE;\u0010²«x\u0095Ìp¬¼\u0093«;\u0017ÅðÝ´ \u009b hª\u0012Í1a0µ¹¬1\u008d\u009bf\u0016@8o\u0011N\u0094¨ÎÔ\u0089±q\u008b\u0080\u001e\u0010-¸Úó\u000f»µqß V^PÑIÑ0\u007f\u00adË§íi\u00ad°mì2ùµ\u001c\u000b\u0085D\båÔJ\u0019\u0096¾Ñ\u001d4ý\u008cCûI\fûx\u001c\u0011ß\u008bÊ\u001e\u009e4Ûl9Ãd\u0010QFé\u008aÛb\u0017°[\u0096\u0015w)Üal8è\u008d+\u0091«a\u008f\u0010\u008aé\u0010à\u0014pIÁ\u0096U\u001fNM\u0003ú \u0083\u0093\t]èh+:è\u0004I\u008b\u008cÞøV¼ÈÀ,[X\u008b\f\u000bç\u0002/\u0017½<.\u00106qÒõ3Tú*\u0093 l@ocÚY\u0010ó ò¢z#\u0001®¶0ªqt\u001bBê\u0010¾Æãý7\u008ez\u00117²^\u008eØ5\u0092@\u00108Yj½\u001f\u008eÌEJ.Ó\u0014û»\u00ad\u0004 FÑ\u0003\u0086\u0015\u0019\u0004\u0084Ã¡¹Ö£ñ\u0085coGË¾\u0091Øª\u00ad\r¾\u000fNÛXtÌ\u0010ö\u0091\u008aYîfvDócâ\u0007ñ¡Í` Ñ\u007fÚ8\u000e\u000f×Eò%zî¢c£nô\u0099ph\u0095}\u0082×\u0007fØÕF)ÇP(U\u0083ß\u0005;uov·>\u008d×½Òp[2^\u0089·÷PeæLóYRÒ)¥\u007f¦\u0080XÖÏ\u0095*\r(o\u001c+\u0018\u0097õ\u0017Þ\u009a\u001e\u0007o\u000bö×&Ä-K~Ù\u0096Ûpm=ØPz`\u001b£(´OvÇÆ&¼\u0010|n\u0098!kàcb{¤\u007f×\u0095\u0094.§\u0010Á\u001fw\u00ad\u0019\u001e^¦ÖÉG\u000bëú÷E\u0010WqiK÷ÓaaÛ\u000f.¼ÄvÁÈ %^(\u0007!\u0091èI\u0095\u0018\u0098\u009e\u0097\u0015AÛÉG¨\u0007¥¾\tÂû¹£¦Fî¨â ¼\b¡\u0015\u0018äÐù\u0095Ós\u008f\u0081²<\u008f%ø>×\u0000\u00905\u0018G¦ñ\b]pÊR\u0010DË\u0099Å3»\u001dX\u0017³6\fÖvX\r\u0010\u0018à?\u001b\u0003Ê\u0001Å\u001f\u001a\u0096½È_DT(\u001c8\u0082(ÊWâ´¥¸Ôx\u0003¼u\u0093>Nlã\u0082%\t\u0097¦ÂÔú\u0093ÚÀ\bxf8\u0016/±ï\u0013\u0010\u0095\u0017îw\u0018ãÆ\u009bÊ\u008f.\u009eÀH¥ (fì®\u007fû\u00ad\u0011\u000e°\u008cH\u0091Ý¬w\u001f¿\u000f¦\u0015%ÇÞöi:Xad\u0005Æ=\u009c\u0094«ü9}m\b Ý¡8\u008c\u0090L3\u001eP\r®OÀAñÓ\u009b\u0091Î\u008e\b\u0014\u0018\u001c\u001ch\u009c\u000b>\u0093ÎÚ ¬E\u0016)æ ï\u0081\u0084\u0004\fúj¥1;óæ\u0090üóHY¤VMç¸pÂM98\nÃ\u009bµãRy\\´cH\u009f1_WI¸ò\u0083\u0090ê\u0095\u0086\u0099oÛBÚÈb\u0089N4\u0003ï\u0090°vüOF\u0001êoZÍ#\t-~5\\\u0012pX>(¶:ç\u0084=b\u007f'`F\u0097£\tÔ,ì4@Î\f®ð\u0081àP\u0004åjCË\u0001®\u0095.\u001dÚ§Ï\u0010m\u0018\u0010_Ô*z\r\u008e\u0092\u001c(ÖZ¯4L,\u0080p^£\u0014¥¢x\u0018ú\u0081¤7f\u001fjSóz\u0003\u0084f\u009cMµ:ñtÉô-£r0\u000e&Ù#\u0010\u0094º¥Te_Y:i\u0018\u0098Z@s\u007fÃÏ(l\u0094x\u0085\u007fõßmÝ;¡¥ï\u0001þ\u009aòÿÍ\u0005\t®\u001bzR@\u009bM§'2¥±\u0007\u0019¢`21öíÿõ\u008c\u009dp-ì¿\u009e\u000f\u001f=à¬æÅ\f!\u0013gf¹\u0006\u0007\u0091xru\\r2òáÄ!YÚïQR$Ä¢\u0091«\u000b\u0005\u008aÕ8\u001eµó\u0090ÇK\u0093\u0081\u0006Jkq\u0088wXè©\u0081\u000f?Ö®+ÛT\u0093¾\\+7\u0097¢\u0001pôµ`åJh«¥\u0085\u000f\u0082·\u0000gp\u0086\u0003\u009c®\u000ee ";
      int var30 = "ú¸5'Lüþ®±ßFq\u001c¤\u0001q8\u0083\u0087\u0005°\u0014\u00aduµô\u0019\u0093\u000e|¯\u0085ðø\u0006NïH\u0086æ¯ljo;>\nÑ\u0090\nydT\u0003\u001e\u007f\u0088a 90w\u009d\u00adüò_%5¥¾^&(\u0090fzc)Üêqz}Â\u0007pgÜ\u0010ùËvt\u0002\u0086=Øò\u0012ø\bäÉÎd¿\u009a\u0092?¼%û\u0010 `í«\u001d¯ÐJQgXx\u009aøÏÛCÍn\u0084\u0095õ\u009dÞ\u001fæ\u0087\u0095}ûÜ.· ÷\u0086ê\u0012 ·\u008e\u0092a\u009b9\u0012¹¨\u008a«Æý]\u00ad3#E[ÑÏ¬\u0094iJ\u0018á\u0018\u009b\u0004Ô%ÿ±\u0093ì\u0090á^éÁ\u009fC\u0089\u009d²\u0017Gé\u000bE;\u0010²«x\u0095Ìp¬¼\u0093«;\u0017ÅðÝ´ \u009b hª\u0012Í1a0µ¹¬1\u008d\u009bf\u0016@8o\u0011N\u0094¨ÎÔ\u0089±q\u008b\u0080\u001e\u0010-¸Úó\u000f»µqß V^PÑIÑ0\u007f\u00adË§íi\u00ad°mì2ùµ\u001c\u000b\u0085D\båÔJ\u0019\u0096¾Ñ\u001d4ý\u008cCûI\fûx\u001c\u0011ß\u008bÊ\u001e\u009e4Ûl9Ãd\u0010QFé\u008aÛb\u0017°[\u0096\u0015w)Üal8è\u008d+\u0091«a\u008f\u0010\u008aé\u0010à\u0014pIÁ\u0096U\u001fNM\u0003ú \u0083\u0093\t]èh+:è\u0004I\u008b\u008cÞøV¼ÈÀ,[X\u008b\f\u000bç\u0002/\u0017½<.\u00106qÒõ3Tú*\u0093 l@ocÚY\u0010ó ò¢z#\u0001®¶0ªqt\u001bBê\u0010¾Æãý7\u008ez\u00117²^\u008eØ5\u0092@\u00108Yj½\u001f\u008eÌEJ.Ó\u0014û»\u00ad\u0004 FÑ\u0003\u0086\u0015\u0019\u0004\u0084Ã¡¹Ö£ñ\u0085coGË¾\u0091Øª\u00ad\r¾\u000fNÛXtÌ\u0010ö\u0091\u008aYîfvDócâ\u0007ñ¡Í` Ñ\u007fÚ8\u000e\u000f×Eò%zî¢c£nô\u0099ph\u0095}\u0082×\u0007fØÕF)ÇP(U\u0083ß\u0005;uov·>\u008d×½Òp[2^\u0089·÷PeæLóYRÒ)¥\u007f¦\u0080XÖÏ\u0095*\r(o\u001c+\u0018\u0097õ\u0017Þ\u009a\u001e\u0007o\u000bö×&Ä-K~Ù\u0096Ûpm=ØPz`\u001b£(´OvÇÆ&¼\u0010|n\u0098!kàcb{¤\u007f×\u0095\u0094.§\u0010Á\u001fw\u00ad\u0019\u001e^¦ÖÉG\u000bëú÷E\u0010WqiK÷ÓaaÛ\u000f.¼ÄvÁÈ %^(\u0007!\u0091èI\u0095\u0018\u0098\u009e\u0097\u0015AÛÉG¨\u0007¥¾\tÂû¹£¦Fî¨â ¼\b¡\u0015\u0018äÐù\u0095Ós\u008f\u0081²<\u008f%ø>×\u0000\u00905\u0018G¦ñ\b]pÊR\u0010DË\u0099Å3»\u001dX\u0017³6\fÖvX\r\u0010\u0018à?\u001b\u0003Ê\u0001Å\u001f\u001a\u0096½È_DT(\u001c8\u0082(ÊWâ´¥¸Ôx\u0003¼u\u0093>Nlã\u0082%\t\u0097¦ÂÔú\u0093ÚÀ\bxf8\u0016/±ï\u0013\u0010\u0095\u0017îw\u0018ãÆ\u009bÊ\u008f.\u009eÀH¥ (fì®\u007fû\u00ad\u0011\u000e°\u008cH\u0091Ý¬w\u001f¿\u000f¦\u0015%ÇÞöi:Xad\u0005Æ=\u009c\u0094«ü9}m\b Ý¡8\u008c\u0090L3\u001eP\r®OÀAñÓ\u009b\u0091Î\u008e\b\u0014\u0018\u001c\u001ch\u009c\u000b>\u0093ÎÚ ¬E\u0016)æ ï\u0081\u0084\u0004\fúj¥1;óæ\u0090üóHY¤VMç¸pÂM98\nÃ\u009bµãRy\\´cH\u009f1_WI¸ò\u0083\u0090ê\u0095\u0086\u0099oÛBÚÈb\u0089N4\u0003ï\u0090°vüOF\u0001êoZÍ#\t-~5\\\u0012pX>(¶:ç\u0084=b\u007f'`F\u0097£\tÔ,ì4@Î\f®ð\u0081àP\u0004åjCË\u0001®\u0095.\u001dÚ§Ï\u0010m\u0018\u0010_Ô*z\r\u008e\u0092\u001c(ÖZ¯4L,\u0080p^£\u0014¥¢x\u0018ú\u0081¤7f\u001fjSóz\u0003\u0084f\u009cMµ:ñtÉô-£r0\u000e&Ù#\u0010\u0094º¥Te_Y:i\u0018\u0098Z@s\u007fÃÏ(l\u0094x\u0085\u007fõßmÝ;¡¥ï\u0001þ\u009aòÿÍ\u0005\t®\u001bzR@\u009bM§'2¥±\u0007\u0019¢`21öíÿõ\u008c\u009dp-ì¿\u009e\u000f\u001f=à¬æÅ\f!\u0013gf¹\u0006\u0007\u0091xru\\r2òáÄ!YÚïQR$Ä¢\u0091«\u000b\u0005\u008aÕ8\u001eµó\u0090ÇK\u0093\u0081\u0006Jkq\u0088wXè©\u0081\u000f?Ö®+ÛT\u0093¾\\+7\u0097¢\u0001pôµ`åJh«¥\u0085\u000f\u0082·\u0000gp\u0086\u0003\u009c®\u000ee "
         .length();
      char var27 = 16;
      int var35 = -1;

      label72:
      while (true) {
         String var36 = var28.substring(++var35, var35 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var36.getBytes("ISO-8859-1"));
            String var50 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var50;
                  if ((var35 += var27) >= var30) {
                     f = var31;
                     g = new String[42];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[22];
                     int var14 = 0;
                     String var15 = "ØGwû¦\u0092\u0096g\u001aXyÐ\u00814\u0086\u0099â\u008aü\u001c\u0080h¨`\u009dþ¹\u0019ö\u0001Ø\nøÆ%%;3»¼T*n\u0082õýýuR¼\u0013\u0095®~ÝR\u008a./£±©óã'\u0095\u0098Ìû\u0007»p\tÀ\u001cÒî\u008f%2òÅCiýÔ!¶\u0016þÞuqî\u0013íä\u0081ò\u0092rñXS¼À`Tà½¯\u0006\u0015=ö\u008c0ÀÙ¥\u009dÇ½2¦³\u001aD\u0097]\u0085B\frßu\u0006\u0098ÞÎ9=6\u0090Ä¤ê¼Ï\u000bk·o\u0080TÖ±m\u0007\u009c";
                     int var16 = "ØGwû¦\u0092\u0096g\u001aXyÐ\u00814\u0086\u0099â\u008aü\u001c\u0080h¨`\u009dþ¹\u0019ö\u0001Ø\nøÆ%%;3»¼T*n\u0082õýýuR¼\u0013\u0095®~ÝR\u008a./£±©óã'\u0095\u0098Ìû\u0007»p\tÀ\u001cÒî\u008f%2òÅCiýÔ!¶\u0016þÞuqî\u0013íä\u0081ò\u0092rñXS¼À`Tà½¯\u0006\u0015=ö\u008c0ÀÙ¥\u009dÇ½2¦³\u001aD\u0097]\u0085B\frßu\u0006\u0098ÞÎ9=6\u0090Ä¤ê¼Ï\u000bk·o\u0080TÖ±m\u0007\u009c"
                        .length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var39 = var17;
                        var10001 = var14++;
                        long var54 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var19 = var54;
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
                           long var62 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var39[var10001] = var62;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[22];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[3];
                                    int var3 = 0;
                                    String var4 = "¾\u0097}\u000f Wy_××\u0095íKô±úSþúé>\u009aG¢";
                                    int var5 = "¾\u0097}\u000f Wy_××\u0095íKô±úSþúé>\u009aG¢".length();
                                    byte var2 = 0;

                                    do {
                                       int var47 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var47, var2).getBytes("ISO-8859-1");
                                       var47 = var3++;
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
                                       var62 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var61 = -1;
                                       var6[var47] = var62;
                                    } while (var2 < var5);

                                    p = var6;
                                    q = new Long[3];
                                    fd_3_701 = new double[]{1.62, 1.3, 1.54};
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "Ðû\u0018\u0086¯Y\u009d\u0013 `\u008eQ¸Y\u0095F";
                                 var16 = "Ðû\u0018\u0086¯Y\u009d\u0013 `\u008eQ¸Y\u0095F".length();
                                 var13 = 0;
                           }

                           byte var46 = var13;
                           var13 += 8;
                           var18 = var15.substring(var46, var13).getBytes("ISO-8859-1");
                           var39 = var17;
                           var10001 = var14++;
                           var54 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var50;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label72;
                  }

                  var28 = "²P\u0014b'6ë>LÞ\u00adÈ\u001a\u0094<\bE\u0091´S\u008dÐØ]\u008b'ìÕ\u0096Rn\u008bX)ñÛL©òVúâ®\u0000NS\u0017\u0094Òåñ\u0081ÙÜ®µoïáÂ\u0096°ý\u0012\u0088\u0082ÄùCSi©êuÝÂ»\u0000\u001cÞý³pE7ë\u0088\n\u0001EoÞ#Ë\u009fú:/ª\u001cwÐHwÕ\u008c\u0000òÿà\u00adWí¿Ç\u009c\u0002±#ô\u009d";
                  var30 = "²P\u0014b'6ë>LÞ\u00adÈ\u001a\u0094<\bE\u0091´S\u008dÐØ]\u008b'ìÕ\u0096Rn\u008bX)ñÛL©òVúâ®\u0000NS\u0017\u0094Òåñ\u0081ÙÜ®µoïáÂ\u0096°ý\u0012\u0088\u0082ÄùCSi©êuÝÂ»\u0000\u001cÞý³pE7ë\u0088\n\u0001EoÞ#Ë\u009fú:/ª\u001cwÐHwÕ\u008c\u0000òÿà\u00adWí¿Ç\u009c\u0002±#ô\u009d"
                     .length();
                  var27 = ' ';
                  var35 = -1;
            }

            var36 = var28.substring(++var35, var35 + var27);
            var10001 = 0;
         }
      }
   }

   @Override
   public void h(@NotNull Entity var1, @NotNull List var2) {
      long var3 = a ^ 40355775581210L;
      long var5 = var3 ^ 61044544766300L;
      this.m_4_R1(new Object[]{var5, var1, var2});
   }

   public xb m_6_R0(Object[] var1) {
      return this.fd_6__696;
   }

   @Override
   public void z() {
      long var1 = a ^ 41648377556504L;
      long var3 = var1 ^ 112548393994481L;
      fd_6g_685 = this.h().getDouble(b(17928, 6632391851137868942L ^ var1), 3.1);
      fd_7_694 = this.h().getInt(b(25257, 2588579273211707409L ^ var1), 3);
      fd_8_698 = this.h().getInt(b(29067, 9171422574814499622L ^ var1), 2);
      fd_6C_695 = this.h().getInt(b(31272, 607557373781547176L ^ var1), d(2595, 8158729224753172655L ^ var1));
      fd_6n_693 = this.h().getInt(b(4375, 1265980599970100144L ^ var1), 3);
      fd_6e_697 = this.h().getBoolean(b(8095, 5624641925833522474L ^ var1), true);
      fd_6Q_683 = this.h().getInt(b(16682, 7837586713356575657L ^ var1), d(2595, 8158729224753172655L ^ var1));
      fd_6w_688 = this.h().getInt(b(3689, 6641334875442769107L ^ var1), 3);
      fd_6x_687 = this.h().getInt(b(15248, 2612584363565209890L ^ var1), d(21737, 8290289726107258474L ^ var1));
      fd_6J_692 = this.h().getInt(b(31285, 8567039796944902320L ^ var1), d(5918, 703409629312929159L ^ var1));
      fd_6f_686 = C_1C_74.m_6_R2(new Object[]{var3, this.h().getString(b(23619, 234333961613000416L ^ var1), b(17912, 7835942064208095044L ^ var1))});
      fd_6y_690 = this.h().getInt(b(27517, 3329880302056278527L ^ var1), 5);
   }

   @Override
   public void x() {
      long var1 = a ^ 47922648630529L;
      long var3 = var1 ^ 41628973933772L;
      long var5 = var1 ^ 133341724349249L;
      long var7 = var1 ^ 99998206390392L;
      if (this.fd_6A_689 > 0) {
         this.fd_6A_689--;
         if (this.fd_6A_689 <= 0) {
            this.fd_6u_700.m_6_R0(new Object[]{var3});
         }
      }

      this.fd_6u_700.m_2_1753(new Object[]{var7});
      if (this.fd_6q_691 != null) {
         this.fd_6o_699++;
         if (this.fd_6o_699 >= 2) {
            try {
               this.m_6_1690(var5, this.fd_6q_691, this.fd_6q_691.m_2_R0(new Object[0]), false);
            } catch (Exception var10) {
               var10.printStackTrace();
            }

            this.fd_6q_691 = null;
            this.fd_6o_699 = d(15760, 8490777206164966400L ^ var1);
         }
      } else {
         this.fd_6o_699 = d(24421, 7102782543379115769L ^ var1);
      }
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 26149082904236L;
      long var6 = var4 ^ 75984827310316L;
      if (this.fd_6q_691 != null) {
         Location var8 = var2.clone();
         var8.setYaw(var3.getYaw());
         var8.setPitch(var3.getPitch());
         this.m_6_1690(var6, this.fd_6q_691, var8, true);
         this.fd_6q_691 = null;
         this.fd_6o_699 = d(24421, 7102769570654182740L ^ var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26856;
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
            throw new RuntimeException("me/rerere/matrix/_/4C", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20674;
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
            throw new RuntimeException("me/rerere/matrix/_/4C", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11838;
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
            throw new RuntimeException("me/rerere/matrix/_/4C", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
