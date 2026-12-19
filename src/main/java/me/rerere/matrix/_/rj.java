package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_0n_51;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import org.bukkit.scheduler.BukkitTask;

public class rj extends C_0n_51 {
   public static boolean fd_6J_1656;
   public static boolean fd_6x_1657;
   public static boolean fd_3_1658;
   public static boolean fd_6i_1659;
   public static boolean padding;
   public static boolean fd_9_1660;
   public static boolean height;
   public static boolean fd_6f_1661;
   public static boolean fd_6C_1662;
   public static boolean fd_7_1664;
   public static boolean delay;
   public static boolean fd_6A_1665;
   public static boolean fd_6q_1666;
   public static boolean width;
   @Nullable
   public static BukkitTask fd_6g_1667;
   @Nullable
   public static String fd_6o_1668;
   public static boolean fd_8_1669;
   private static String fd_6y_1670;
   private static final long a = aq.a(-6368413342466638656L, 281732419022669329L, MethodHandles.lookup().lookupClass()).a(74203710360852L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long[] h;
   private static final Long[] i;
   private static final Map j;

   static {
      long var31 = a ^ 40146360464038L;
      m_6_3457(null);
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[105];
      int var27 = 0;
      String var26 = "Ë\u007f*\"\u001c\u0087Í\u0019\u000e'Gü\u008f\u001cÞ\u0012\u0010\tæ4·¿Þdé\rö\u008a\u000b `ªQ\u0010=\u001eJö¦¥\u0015ÖSjK=¿ÐMâ\u0010Z\u0001\u001f¥Övü\u000e£û\u0088^\n\u0095|È\u0018}\u0001i\\k6å½âx£|\u008b\u000b\u0091õ\u0099)J\u0098ý\u008c\u0005$(ø¡xhH?0u«í\rÒÕ\u0016M\u008b\u00890½8ÔÕ\u0080\u0085\u001c\u001c\u001eî\bø.\u0090RpÁ\u0010H\u0012_P\u0010\u000f|\u0006t\u0089\u0000C¦±k\u0098Ò\u0013\u0091\u0092¯\u0010¼Lh\u000b(t xÌ¦\u0018uc\u0001l¼\u0010fàõ±wX\b¿Dñªz\u008bé\u0014r\u0010\u0012ó|Ö;\u0081ÛÏ6\u008fÌ}ú\u0096ý\b(!ï~5\u0094Â°bt~QÉæÂÞ±\u0080ÉÔ\u009a\u0095mOØRÓAµ\u001eÁ\u009bÓ¬\u0015ê\u0081òÚj`\u0010â©\f\u009c\u0017fi\u0081\u001c³*2ßðúd\u0010\u001bê6\u0086µîóðçì]\"j\u0002\u000eÛ khuÄý\u0011pH'\u0095^ó¡êo\u009aëá²ÓÖ\u0007:&\u0097pÛ\u0015Ñy\u0004y\u0010<ë#\táÅØ\u008bï\u0015¯ß\u00011Zü \u0082õ:ãÂ±~\u007fÕS°¢\u0005ñ£Ó\u0015U\u009c\u0016*\\\bÚ\"\u0018rPn»ß\u00800\bÞ\u000ecâYsí¦ðeÌíð\u009eAá1º\u008715\u000flÏ\u007fNé\u001fåÈ¾bÅrÓüÓôy\u008d\u009c½\u009a0Ë§1(Ê\u0081Üöä6\u001b¾Ý\u0002'#£à>6\u0086\b|YÐz¸ö+>\r¼Ä@[\u0088ðTÝ\u001aðÈ\u009f\f\u0010n\u0012\u0090ÇJ\\+Òí[v\u0086\u0090\u0012\u0088Ý(VØwþãóXÖ!Ëc(\u0096º<q\u0099\u0005Ö\\¶NÉúJ\u0002\u0098âu\u0098\u0014#Ü^A\u0092ÓÙË\u009c \u0000{¡ÖU8º°\u009aoø\u0012KIÑx=Àòl\u0001aÄæ\u008d®W 0)(+ ×:Ù#'K$¡Þ&(\u0088¿p\u0015>ÈkÌ\u001a×\u001bSÙ¦^}¡ýöÐÂ\u0010.z\u0012\u008f~u:1\u0004·Ç\u00042ß\u0095ø\u0010;Éò\u008b®\r\\³Â)\u0013R\u0005ë¿Q\u0010Z\u0000Ó}\u0097å\u0094\u0095ÞfK.$\u0083K\f\u0010]úpçF\u00833ïØaMdY!\\R\u00182ùm\u0088@-ÐéH\rC\u000b0N¸^\u0006êM\r\u0001\u008d\"\u0010\u0018¿Àú\u0007Ü\u0002\u0001£ë\u001eçîyUÍÇÓß¡;jA\u0018å\u0010L4Ýfwq\fUì\u0091\u0085=OÆd÷(\u0019¢Ù\u00831Á_|7r¶²\u0096á)9|\u0087ÅKr6\u0084\u009f¹\u0080\u001en6ò<\u0097\u0086\u0084ÿ\u0088Ý\u001eM\u000b\u0010\u009bÑÇMU;E\u0083+HÔò ¥@\u0005\u0010;\u0099<O\u008cSö±=\u0099Ù6¿âÑ+\u0010;M½O\u0004¼Ùu³T=+T(\u0012·(×2\u0003õÏ\u001c\u0004\u008f20\u0018µ7%Ï!t¢I^j\u0002×uÌ\u001c\u008c\f&\u0019I6Ç÷°Üãß\u008dU\u0010uí÷ý*ã\u001f¾\u0017?\u0087G\u009f\u0001v8\u0018ùOá\u0006\u008aÝHmÄY\u0002ÌI@@\u008fóÔG¦ênÙm\u0018Q%µ\u0007x\\\u0082ê<Æ¦Ã£]¥¯`§\u009a+\u0006ÿe« 8Ø\u0080\u0012y[m\u000bÜ^\u008d²î\u0092g\u009f\u009f\u0090ÕEÄ=Óñ\u0091\u009bæûø\u009fëç\u0010\u0084në±\u001aTíøc\u0087¨ÁzXÌ\u009f\u0010ù4un$ÃcÛ ¡õNK\u0092zU\u0010±||Ø¡mvmAc\u0080hJÇëd\u0010\bï\t\u0088\u0089ój\u0094H¶6\u0006G\u0090\u0005º\u0010\f\u0084Éª\u001aÔ\u007f<l®\u0088V\u0091\u0098\u001fà\u0010@Ç\u0087\u008f,ÄêÊMÁ¨uûä1_\u0010¢\u008b\u0014&%0êTÍi\u0091ì]&&D\u00104\u0082It\u0000\\\u0002þ2vp\u0011æÃG\u0082\u0018\u0085`¶\\ÒVé\bª\u0013Ý§ [ÿ6ÒY\u009c\u001aã²]/ ~\u008dJq\bTïú\u00841ñÁ¥¼Ø\u0016\u009fb\n\\Ü)Më\b\u0002ÃG<·\u0088^\u0010Wý4\u0000\u0093á¢¼\u008a²é¶PÄv|\u0010ß\u0092Ð\u0087È\u0006º&\u008c×\u008c¬0º>Ù\u0010\u0093åì\u0099©w\u008cµÃI\u008eõ\u0016ÀXh(*ybJ\u0004\u00ad\u008eÔÓõ¥\u0014Mc\u0099?\u009a-ë]ß?×<Ñ4øªº\u0019F\u0002YkÁ\u009aæ\u0098[\u0094 ïü\u008a¡u K\u0000Ð\u001bëh¦Àc\u0015ùÜà]Ù¯%SG;\u0010Ø\u008a~[¾\u0010ª©\u001b\u0083\u00064þßVº\u0096\u009b\u0000F¼º\u0010x.vÄ\u0004ÇÇ^¯\u0001q:c»Z\u0092\u0010\u008b\bÎ\u0099\u0082\u0094¬ñ}\u0094<÷\u0087=Á\u008a »ú£å9\u0000\u0003(\u0089\u000fgô\"\u0010bN$³¢\\l\u009eËm¨2=öåß*F0wðF\u008b\u0001J;\u0085´4?/[\u007fß\u000eîn\u0015@ï$Mwüv\u001e¨£ätÿ\u0088\fçÄ\u0007Âé±ËU¡H3 Â@\u0018ý\u0019ói.e\u000e\u0000Çøê[\u0011Î\u0097\u000eÂ\u0089\u0092\u00000\u009eí\u0082\u0010µ°RIY`\u008d\u00adú9Ò\u009bÀægæ\u0018èÆp\u0080×\u00994\rÇfü_äÿË\u0083lqGj\f÷dß\u0010\twøÊ¥mâ\u0090¨\r\u000fö\u008b\u0095tI(/Û\tqùCÁÂ L4\u008e\u0004ÖÇ}Æ_h\u0005B\u009c¿ÞË\u009cz~Y.:yâ\u009bweú=\u0092À\u0010¨\u0092\u008dnaâqý\u0085ÉÜt\u0012ýáè\u0010\u0087'|Zû2ìoG4I\u0089\u007f\u0015T\u009c ¥Ó§¶s\u0086Ø\tðÊôH\u001eHh%4\u0017.ºê\u008d\r\u0084¼\u007fòß\u00073¸V\u0018ÕÜ¨Ê|Ä\u0002ÙqÜ\u007fß\u0013Fÿ\u0099Tú1\u0005d\u0085Âú\u0010ØNG½hLd;<×Ç'¹6A\u009d@á\u0081Þ\"×§/êò¸æH]s\u009b\u009béÁ\u0013ØuÿId<,\"aW\"2«\u0098ô\u0095S\u009f)þ°ú\u0007µ<\u00167Äî{\u001a\u00adÝÃ¤\u0019ï\u0007_ÁÂóe\u009f\u009c\u0010l»ÙAp7õ÷î½ÓÐþðK8 #exS5\u0095p&þ\u0087\u0006Th¯Àic¢\u009eþÁ\u009fShÈ¿¡Ý4*;# \u0017¼Y\u0084ÄH®\u0003\u0015q£]Ñ\t\b:\u001d\u00ad\u001f?²%iÉ\u001b´\u000b«ER\u001bú(î¬ÉóÌ¥,\u0096þ\u000eü\u0019\u0098÷ÄQ\u001b\b\u008c\u0090\u0090±À\nê\f\u0087\u008eey\u0088¼¡\u0085ÊV\u0083yÄ<\u0010\u0083\u0006Ú \u0083|É0Ôé\u0012ðâÅPL\u0010\u0006ªM\u009eÓeB½]¾\u0019mO\u0004Ýv O»\u001b\u00163Wiî·s,M?o\u0012ïÎ[\u001f2rk\u008d¤Ðll º'\u0019_ _J\u0086o2\u0019\u009bH\u009bË\u0000:\u009et\u00804\r\u00957ûdiì\u001eßv¨×ø\u0096Ü\n\u0010Êãk\u000f\u0099e\u0005LUë¿W\u0093D$ó(@\u0088@6ãºývàPÑFªr[M\u0002Æä\u0083¶\u0010\u0011äU\u000ftÝ$]7@\u0011Êu¡\u0080g\u001b/(´Ñªðê\"Ên\u0005ÏàC\u001bi\u0017\u0095,G|\u0085\u001f}ÿ\u001e9\u008a\u000f°å±pF\u0083\u0085ÿ#²\u000b®7\u0010\u007fè¥À/PÂEs£O}ÛÀ\u009cÚ \u007f\u0096ó³\u0087Vä\u0014\u001a\tÒ\u008dQr\u009b9K\u0082K9Ôçd\u0001Û{c¨C\t\u009a\u001c(k£\u0092ÆÝ\u0084Hf·\u008d§\u0083l\u008bqN\u008cnKKbåI@ÍqÎPSj\u0086ógg(þo±\u009b\u0097\u0010Ìqàö\u001aUÝè\u0099è\u001f{Ý?\u0006o\u0010\u00adYÿÈLù1Æß!Á=?|½\u0014\u0010¾ì§g \u0016\u001c\u00810é\u008aÅî\u009c\u0097\u009a\u0010\u0080Àõ\u0092\u0010Õã&jÚ~(£q7G\u0010êe]VØ_]úæþO,*ôFÄ \u008d\u009e?^\u0082£e)N*a3Å©Ñ\u0001kItØ\u0083Ì°â °nÏtÝÚ\u001e\u0010\u001c\u0098£A\u008d/TYë1\f{6Õ\u0088¸(^\u0080;\u0084á\u0083\u009d\u001eÈ¿Ó$Oâì\u009c·\u0015\u0018GÔ\u0013TÑSKU\u0080Ñüx·ïØB^ë\u00adj¦(çPj~\u0081ñ¤_;XØ|º\u008e³Û\u0002ü9\t÷\u0096N\u0004Î¾'~Kø`Býr\u001dÿ\u008fYhW rô<¸TüA\u008d¶\u0095T\"Òñ\u00105\u001e\u0083NizS\u001e¿ÛÖ¾Îc×·p(`\u0007ÐS¾d\\\b&ÅØ©#\u001eÌE×ZRÏø\u0082´\u0012b\u0099\u0087e%çÎQ\u0012\u009e\"ëñöx\u0002\u0010\u0097\u0095\u0014\u009d°¡ãW\u001b\u001d1`\u0098\u0080×\u008a\u0018úó_é?éòÁ\u001b9Ð½<I\u000b<ÖÙô°sÈG\u007f\u0010µ\t\u0084N\u001b\u009dÿ_ì[«Õ¹¬ß¿0÷Ê¥£\u0004<É\u0099ä~¼ÜL«ÓpèÃ)\u0003Ó8\u001c¹S\u000fãâ<\u0095\u000e\u0012\u0080D\u00829]\u0094\u008a+6\u009e7·9*óé\u0010\u0099Og)\u0080²-ëEq-7¿pìú\u0018H\u0087s²qd[G\u0088\u0082\u009cM\u0091ÿí¬\u0006ÉyaS\u0017Ã)(èFG}!\u0084f*¹ì\u0084P£<äÒýîè\bM\u000e¯p·\u00021ú¹u²äZDmþ¼²¿\u000b(\t\u0092 xCüXÆKG©²\u001bØá\u0011q¿©!è\u00836=Ä\u009dMÈÈ9É*Ì\u0017\u0089\u001aä\b»é\u0018\u008a=-)\u0000\u0005U\u009fQ¿Px\u008b#ºáçv\u0082JÜ´\u0016O";
      int var28 = "Ë\u007f*\"\u001c\u0087Í\u0019\u000e'Gü\u008f\u001cÞ\u0012\u0010\tæ4·¿Þdé\rö\u008a\u000b `ªQ\u0010=\u001eJö¦¥\u0015ÖSjK=¿ÐMâ\u0010Z\u0001\u001f¥Övü\u000e£û\u0088^\n\u0095|È\u0018}\u0001i\\k6å½âx£|\u008b\u000b\u0091õ\u0099)J\u0098ý\u008c\u0005$(ø¡xhH?0u«í\rÒÕ\u0016M\u008b\u00890½8ÔÕ\u0080\u0085\u001c\u001c\u001eî\bø.\u0090RpÁ\u0010H\u0012_P\u0010\u000f|\u0006t\u0089\u0000C¦±k\u0098Ò\u0013\u0091\u0092¯\u0010¼Lh\u000b(t xÌ¦\u0018uc\u0001l¼\u0010fàõ±wX\b¿Dñªz\u008bé\u0014r\u0010\u0012ó|Ö;\u0081ÛÏ6\u008fÌ}ú\u0096ý\b(!ï~5\u0094Â°bt~QÉæÂÞ±\u0080ÉÔ\u009a\u0095mOØRÓAµ\u001eÁ\u009bÓ¬\u0015ê\u0081òÚj`\u0010â©\f\u009c\u0017fi\u0081\u001c³*2ßðúd\u0010\u001bê6\u0086µîóðçì]\"j\u0002\u000eÛ khuÄý\u0011pH'\u0095^ó¡êo\u009aëá²ÓÖ\u0007:&\u0097pÛ\u0015Ñy\u0004y\u0010<ë#\táÅØ\u008bï\u0015¯ß\u00011Zü \u0082õ:ãÂ±~\u007fÕS°¢\u0005ñ£Ó\u0015U\u009c\u0016*\\\bÚ\"\u0018rPn»ß\u00800\bÞ\u000ecâYsí¦ðeÌíð\u009eAá1º\u008715\u000flÏ\u007fNé\u001fåÈ¾bÅrÓüÓôy\u008d\u009c½\u009a0Ë§1(Ê\u0081Üöä6\u001b¾Ý\u0002'#£à>6\u0086\b|YÐz¸ö+>\r¼Ä@[\u0088ðTÝ\u001aðÈ\u009f\f\u0010n\u0012\u0090ÇJ\\+Òí[v\u0086\u0090\u0012\u0088Ý(VØwþãóXÖ!Ëc(\u0096º<q\u0099\u0005Ö\\¶NÉúJ\u0002\u0098âu\u0098\u0014#Ü^A\u0092ÓÙË\u009c \u0000{¡ÖU8º°\u009aoø\u0012KIÑx=Àòl\u0001aÄæ\u008d®W 0)(+ ×:Ù#'K$¡Þ&(\u0088¿p\u0015>ÈkÌ\u001a×\u001bSÙ¦^}¡ýöÐÂ\u0010.z\u0012\u008f~u:1\u0004·Ç\u00042ß\u0095ø\u0010;Éò\u008b®\r\\³Â)\u0013R\u0005ë¿Q\u0010Z\u0000Ó}\u0097å\u0094\u0095ÞfK.$\u0083K\f\u0010]úpçF\u00833ïØaMdY!\\R\u00182ùm\u0088@-ÐéH\rC\u000b0N¸^\u0006êM\r\u0001\u008d\"\u0010\u0018¿Àú\u0007Ü\u0002\u0001£ë\u001eçîyUÍÇÓß¡;jA\u0018å\u0010L4Ýfwq\fUì\u0091\u0085=OÆd÷(\u0019¢Ù\u00831Á_|7r¶²\u0096á)9|\u0087ÅKr6\u0084\u009f¹\u0080\u001en6ò<\u0097\u0086\u0084ÿ\u0088Ý\u001eM\u000b\u0010\u009bÑÇMU;E\u0083+HÔò ¥@\u0005\u0010;\u0099<O\u008cSö±=\u0099Ù6¿âÑ+\u0010;M½O\u0004¼Ùu³T=+T(\u0012·(×2\u0003õÏ\u001c\u0004\u008f20\u0018µ7%Ï!t¢I^j\u0002×uÌ\u001c\u008c\f&\u0019I6Ç÷°Üãß\u008dU\u0010uí÷ý*ã\u001f¾\u0017?\u0087G\u009f\u0001v8\u0018ùOá\u0006\u008aÝHmÄY\u0002ÌI@@\u008fóÔG¦ênÙm\u0018Q%µ\u0007x\\\u0082ê<Æ¦Ã£]¥¯`§\u009a+\u0006ÿe« 8Ø\u0080\u0012y[m\u000bÜ^\u008d²î\u0092g\u009f\u009f\u0090ÕEÄ=Óñ\u0091\u009bæûø\u009fëç\u0010\u0084në±\u001aTíøc\u0087¨ÁzXÌ\u009f\u0010ù4un$ÃcÛ ¡õNK\u0092zU\u0010±||Ø¡mvmAc\u0080hJÇëd\u0010\bï\t\u0088\u0089ój\u0094H¶6\u0006G\u0090\u0005º\u0010\f\u0084Éª\u001aÔ\u007f<l®\u0088V\u0091\u0098\u001fà\u0010@Ç\u0087\u008f,ÄêÊMÁ¨uûä1_\u0010¢\u008b\u0014&%0êTÍi\u0091ì]&&D\u00104\u0082It\u0000\\\u0002þ2vp\u0011æÃG\u0082\u0018\u0085`¶\\ÒVé\bª\u0013Ý§ [ÿ6ÒY\u009c\u001aã²]/ ~\u008dJq\bTïú\u00841ñÁ¥¼Ø\u0016\u009fb\n\\Ü)Më\b\u0002ÃG<·\u0088^\u0010Wý4\u0000\u0093á¢¼\u008a²é¶PÄv|\u0010ß\u0092Ð\u0087È\u0006º&\u008c×\u008c¬0º>Ù\u0010\u0093åì\u0099©w\u008cµÃI\u008eõ\u0016ÀXh(*ybJ\u0004\u00ad\u008eÔÓõ¥\u0014Mc\u0099?\u009a-ë]ß?×<Ñ4øªº\u0019F\u0002YkÁ\u009aæ\u0098[\u0094 ïü\u008a¡u K\u0000Ð\u001bëh¦Àc\u0015ùÜà]Ù¯%SG;\u0010Ø\u008a~[¾\u0010ª©\u001b\u0083\u00064þßVº\u0096\u009b\u0000F¼º\u0010x.vÄ\u0004ÇÇ^¯\u0001q:c»Z\u0092\u0010\u008b\bÎ\u0099\u0082\u0094¬ñ}\u0094<÷\u0087=Á\u008a »ú£å9\u0000\u0003(\u0089\u000fgô\"\u0010bN$³¢\\l\u009eËm¨2=öåß*F0wðF\u008b\u0001J;\u0085´4?/[\u007fß\u000eîn\u0015@ï$Mwüv\u001e¨£ätÿ\u0088\fçÄ\u0007Âé±ËU¡H3 Â@\u0018ý\u0019ói.e\u000e\u0000Çøê[\u0011Î\u0097\u000eÂ\u0089\u0092\u00000\u009eí\u0082\u0010µ°RIY`\u008d\u00adú9Ò\u009bÀægæ\u0018èÆp\u0080×\u00994\rÇfü_äÿË\u0083lqGj\f÷dß\u0010\twøÊ¥mâ\u0090¨\r\u000fö\u008b\u0095tI(/Û\tqùCÁÂ L4\u008e\u0004ÖÇ}Æ_h\u0005B\u009c¿ÞË\u009cz~Y.:yâ\u009bweú=\u0092À\u0010¨\u0092\u008dnaâqý\u0085ÉÜt\u0012ýáè\u0010\u0087'|Zû2ìoG4I\u0089\u007f\u0015T\u009c ¥Ó§¶s\u0086Ø\tðÊôH\u001eHh%4\u0017.ºê\u008d\r\u0084¼\u007fòß\u00073¸V\u0018ÕÜ¨Ê|Ä\u0002ÙqÜ\u007fß\u0013Fÿ\u0099Tú1\u0005d\u0085Âú\u0010ØNG½hLd;<×Ç'¹6A\u009d@á\u0081Þ\"×§/êò¸æH]s\u009b\u009béÁ\u0013ØuÿId<,\"aW\"2«\u0098ô\u0095S\u009f)þ°ú\u0007µ<\u00167Äî{\u001a\u00adÝÃ¤\u0019ï\u0007_ÁÂóe\u009f\u009c\u0010l»ÙAp7õ÷î½ÓÐþðK8 #exS5\u0095p&þ\u0087\u0006Th¯Àic¢\u009eþÁ\u009fShÈ¿¡Ý4*;# \u0017¼Y\u0084ÄH®\u0003\u0015q£]Ñ\t\b:\u001d\u00ad\u001f?²%iÉ\u001b´\u000b«ER\u001bú(î¬ÉóÌ¥,\u0096þ\u000eü\u0019\u0098÷ÄQ\u001b\b\u008c\u0090\u0090±À\nê\f\u0087\u008eey\u0088¼¡\u0085ÊV\u0083yÄ<\u0010\u0083\u0006Ú \u0083|É0Ôé\u0012ðâÅPL\u0010\u0006ªM\u009eÓeB½]¾\u0019mO\u0004Ýv O»\u001b\u00163Wiî·s,M?o\u0012ïÎ[\u001f2rk\u008d¤Ðll º'\u0019_ _J\u0086o2\u0019\u009bH\u009bË\u0000:\u009et\u00804\r\u00957ûdiì\u001eßv¨×ø\u0096Ü\n\u0010Êãk\u000f\u0099e\u0005LUë¿W\u0093D$ó(@\u0088@6ãºývàPÑFªr[M\u0002Æä\u0083¶\u0010\u0011äU\u000ftÝ$]7@\u0011Êu¡\u0080g\u001b/(´Ñªðê\"Ên\u0005ÏàC\u001bi\u0017\u0095,G|\u0085\u001f}ÿ\u001e9\u008a\u000f°å±pF\u0083\u0085ÿ#²\u000b®7\u0010\u007fè¥À/PÂEs£O}ÛÀ\u009cÚ \u007f\u0096ó³\u0087Vä\u0014\u001a\tÒ\u008dQr\u009b9K\u0082K9Ôçd\u0001Û{c¨C\t\u009a\u001c(k£\u0092ÆÝ\u0084Hf·\u008d§\u0083l\u008bqN\u008cnKKbåI@ÍqÎPSj\u0086ógg(þo±\u009b\u0097\u0010Ìqàö\u001aUÝè\u0099è\u001f{Ý?\u0006o\u0010\u00adYÿÈLù1Æß!Á=?|½\u0014\u0010¾ì§g \u0016\u001c\u00810é\u008aÅî\u009c\u0097\u009a\u0010\u0080Àõ\u0092\u0010Õã&jÚ~(£q7G\u0010êe]VØ_]úæþO,*ôFÄ \u008d\u009e?^\u0082£e)N*a3Å©Ñ\u0001kItØ\u0083Ì°â °nÏtÝÚ\u001e\u0010\u001c\u0098£A\u008d/TYë1\f{6Õ\u0088¸(^\u0080;\u0084á\u0083\u009d\u001eÈ¿Ó$Oâì\u009c·\u0015\u0018GÔ\u0013TÑSKU\u0080Ñüx·ïØB^ë\u00adj¦(çPj~\u0081ñ¤_;XØ|º\u008e³Û\u0002ü9\t÷\u0096N\u0004Î¾'~Kø`Býr\u001dÿ\u008fYhW rô<¸TüA\u008d¶\u0095T\"Òñ\u00105\u001e\u0083NizS\u001e¿ÛÖ¾Îc×·p(`\u0007ÐS¾d\\\b&ÅØ©#\u001eÌE×ZRÏø\u0082´\u0012b\u0099\u0087e%çÎQ\u0012\u009e\"ëñöx\u0002\u0010\u0097\u0095\u0014\u009d°¡ãW\u001b\u001d1`\u0098\u0080×\u008a\u0018úó_é?éòÁ\u001b9Ð½<I\u000b<ÖÙô°sÈG\u007f\u0010µ\t\u0084N\u001b\u009dÿ_ì[«Õ¹¬ß¿0÷Ê¥£\u0004<É\u0099ä~¼ÜL«ÓpèÃ)\u0003Ó8\u001c¹S\u000fãâ<\u0095\u000e\u0012\u0080D\u00829]\u0094\u008a+6\u009e7·9*óé\u0010\u0099Og)\u0080²-ëEq-7¿pìú\u0018H\u0087s²qd[G\u0088\u0082\u009cM\u0091ÿí¬\u0006ÉyaS\u0017Ã)(èFG}!\u0084f*¹ì\u0084P£<äÒýîè\bM\u000e¯p·\u00021ú¹u²äZDmþ¼²¿\u000b(\t\u0092 xCüXÆKG©²\u001bØá\u0011q¿©!è\u00836=Ä\u009dMÈÈ9É*Ì\u0017\u0089\u001aä\b»é\u0018\u008a=-)\u0000\u0005U\u009fQ¿Px\u008b#ºáçv\u0082JÜ´\u0016O"
         .length();
      char var25 = 16;
      int var36 = -1;

      label88:
      while (true) {
         String var37 = var26.substring(++var36, var36 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var37.getBytes("ISO-8859-1"));
            String var52 = a(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var52;
                  if ((var36 += var25) >= var28) {
                     b = var29;
                     c = new String[105];
                     g = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[21];
                     int var14 = 0;
                     String var15 = "Æ\u00121[\u0010\u0082\u0095V5ÊÉ\u008bÁöÖù\u009aÓ5óú\u0014c\f\u0093þ¥É\u0018&\u001b´\u0096D±pö¶\u000bÊ4]W\u008bl%Üò\u0006\u008e¦c\r4ÌøýU¸kä.\u0006zi\u0019Ì&W\u0092D\u0087¤w\u001d¸x2\u0083\u0016\u0080\u0002É¹xð\u0015\u0007\u0005À³\u0080Ø\u0091}M²}2wØJoè?\u0082[\u0094\u0098xNÇ\u0096\u0016â O*¶m¤\\ÐpNX2`wu\u009d\u008aÎàÃjé/\u0011\\0-Üôï¬~êª÷\rÒ";
                     int var16 = "Æ\u00121[\u0010\u0082\u0095V5ÊÉ\u008bÁöÖù\u009aÓ5óú\u0014c\f\u0093þ¥É\u0018&\u001b´\u0096D±pö¶\u000bÊ4]W\u008bl%Üò\u0006\u008e¦c\r4ÌøýU¸kä.\u0006zi\u0019Ì&W\u0092D\u0087¤w\u001d¸x2\u0083\u0016\u0080\u0002É¹xð\u0015\u0007\u0005À³\u0080Ø\u0091}M²}2wØJoè?\u0082[\u0094\u0098xNÇ\u0096\u0016â O*¶m¤\\ÐpNX2`wu\u009d\u008aÎàÃjé/\u0011\\0-Üôï¬~êª÷\rÒ"
                        .length();
                     byte var13 = 0;

                     label70:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var56 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var19 = var56;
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
                           long var64 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var60) {
                              case 0:
                                 var40[var10001] = var64;
                                 if (var13 >= var16) {
                                    e = var17;
                                    f = new Integer[21];
                                    j = new HashMap(13);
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
                                    String var4 = "\u008a\u0007\r²Ù³«²aòø\u001a¹A=\u0084";
                                    int var5 = "\u008a\u0007\r²Ù³«²aòø\u001a¹A=\u0084".length();
                                    byte var2 = 0;

                                    do {
                                       int var49 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var49, var2).getBytes("ISO-8859-1");
                                       var49 = var3++;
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
                                       var64 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var63 = -1;
                                       var6[var49] = var64;
                                    } while (var2 < var5);

                                    h = var6;
                                    i = new Long[2];

                                    label48: {
                                       try {
                                          if (!rj.class.desiredAssertionStatus()) {
                                             var42 = true;
                                             break label48;
                                          }
                                       } catch (ls var33) {
                                          throw a(var33);
                                       }

                                       var42 = false;
                                    }

                                    fd_6n_1663 = var42;
                                    height = (boolean)b(12206, 7061196189564274857L ^ var31);
                                    delay = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_9_1660 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_6i_1659 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_6J_1656 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_6q_1666 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    padding = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_6x_1657 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_7_1664 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_8_1669 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    width = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_3_1658 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_6o_1668 = null;
                                    fd_6C_1662 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_6f_1661 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    fd_6A_1665 = (boolean)b(26778, 8743811196075724683L ^ var31);
                                    return;
                                 }
                                 break;
                              default:
                                 var40[var10001] = var64;
                                 if (var13 < var16) {
                                    continue label70;
                                 }

                                 var15 = ",\u000b?$&ÒRØ8u´Ofd\u0095¬";
                                 var16 = ",\u000b?$&ÒRØ8u´Ofd\u0095¬".length();
                                 var13 = 0;
                           }

                           byte var48 = var13;
                           var13 += 8;
                           var18 = var15.substring(var48, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var56 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var60 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var36);
                  break;
               default:
                  var29[var27++] = var52;
                  if ((var36 += var25) < var28) {
                     var25 = var26.charAt(var36);
                     continue label88;
                  }

                  var26 = "GÐÔû9â¾\u0092aL3¡óA\u0004/\u0005\u0013!G\u0098w\u0013S9J{¡\u0085SÂWXE0c%ÁÊ;\u0010\u0081\u0085-a^\u001c½»Ó\b\u000eØf*Lµ";
                  var28 = "GÐÔû9â¾\u0092aL3¡óA\u0004/\u0005\u0013!G\u0098w\u0013S9J{¡\u0085SÂWXE0c%ÁÊ;\u0010\u0081\u0085-a^\u001c½»Ó\b\u000eØf*Lµ".length();
                  var25 = '(';
                  var36 = -1;
            }

            var37 = var26.substring(++var36, var36 + var25);
            var10001 = 0;
         }
      }
   }

   public void m_6_3429(@NotNull CommandSender param1, String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 0000: getstatic me/rerere/matrix/_/rj.a J
      // 0003: ldc2_w 30896824478017
      // 0006: lxor
      // 0007: lstore 3
      // 0008: lload 3
      // 0009: dup2
      // 000a: ldc2_w 55962794854466
      // 000d: lxor
      // 000e: lstore 5
      // 0010: dup2
      // 0011: ldc2_w 130452765246537
      // 0014: lxor
      // 0015: lstore 7
      // 0017: dup2
      // 0018: ldc2_w 84552221799883
      // 001b: lxor
      // 001c: lstore 9
      // 001e: dup2
      // 001f: ldc2_w 95761373472063
      // 0022: lxor
      // 0023: lstore 11
      // 0025: dup2
      // 0026: ldc2_w 4518246159902
      // 0029: lxor
      // 002a: lstore 13
      // 002c: dup2
      // 002d: ldc2_w 46314988946961
      // 0030: lxor
      // 0031: lstore 15
      // 0033: dup2
      // 0034: ldc2_w 98998169771550
      // 0037: lxor
      // 0038: lstore 17
      // 003a: dup2
      // 003b: ldc2_w 52839418938518
      // 003e: lxor
      // 003f: lstore 19
      // 0041: dup2
      // 0042: ldc2_w 74162251348672
      // 0045: lxor
      // 0046: lstore 21
      // 0048: dup2
      // 0049: ldc2_w 45385232698908
      // 004c: lxor
      // 004d: lstore 23
      // 004f: dup2
      // 0050: ldc2_w 34193337548684
      // 0053: lxor
      // 0054: lstore 25
      // 0056: dup2
      // 0057: ldc2_w 1521872518158
      // 005a: lxor
      // 005b: lstore 27
      // 005d: dup2
      // 005e: ldc2_w 81777201026593
      // 0061: lxor
      // 0062: lstore 29
      // 0064: dup2
      // 0065: ldc2_w 8791927707424
      // 0068: lxor
      // 0069: lstore 31
      // 006b: dup2
      // 006c: ldc2_w 109825161114853
      // 006f: lxor
      // 0070: lstore 33
      // 0072: dup2
      // 0073: ldc2_w 128494056578257
      // 0076: lxor
      // 0077: dup2
      // 0078: bipush 8
      // 007a: lushr
      // 007b: lstore 35
      // 007d: dup2
      // 007e: bipush 56
      // 0080: lshl
      // 0081: bipush 56
      // 0083: lushr
      // 0084: l2i
      // 0085: istore 37
      // 0087: pop2
      // 0088: dup2
      // 0089: ldc2_w 35422262991789
      // 008c: lxor
      // 008d: lstore 38
      // 008f: dup2
      // 0090: ldc2_w 14458166667687
      // 0093: lxor
      // 0094: lstore 40
      // 0096: dup2
      // 0097: ldc2_w 127674096759050
      // 009a: lxor
      // 009b: lstore 42
      // 009d: dup2
      // 009e: ldc2_w 127228497622140
      // 00a1: lxor
      // 00a2: lstore 44
      // 00a4: dup2
      // 00a5: ldc2_w 38265051228374
      // 00a8: lxor
      // 00a9: lstore 46
      // 00ab: dup2
      // 00ac: ldc2_w 137537010419617
      // 00af: lxor
      // 00b0: lstore 48
      // 00b2: dup2
      // 00b3: ldc2_w 46515483358336
      // 00b6: lxor
      // 00b7: lstore 50
      // 00b9: dup2
      // 00ba: ldc2_w 6273994626029
      // 00bd: lxor
      // 00be: lstore 52
      // 00c0: dup2
      // 00c1: ldc2_w 17996658585980
      // 00c4: lxor
      // 00c5: lstore 54
      // 00c7: dup2
      // 00c8: ldc2_w 32974738074836
      // 00cb: lxor
      // 00cc: lstore 56
      // 00ce: dup2
      // 00cf: ldc2_w 13149368198289
      // 00d2: lxor
      // 00d3: lstore 58
      // 00d5: dup2
      // 00d6: ldc2_w 16409328044618
      // 00d9: lxor
      // 00da: lstore 60
      // 00dc: dup2
      // 00dd: ldc2_w 50259341001406
      // 00e0: lxor
      // 00e1: lstore 62
      // 00e3: dup2
      // 00e4: ldc2_w 136519865323612
      // 00e7: lxor
      // 00e8: lstore 64
      // 00ea: pop2
      // 00eb: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00ee: istore 66
      // 00f0: aload 2
      // 00f1: arraylength
      // 00f2: bipush 1
      // 00f3: iload 66
      // 00f5: ifne 01d1
      // 00f8: if_icmpne 01bb
      // 00fb: goto 0102
      // 00fe: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0101: athrow
      // 0102: getstatic me/rerere/matrix/_/rj.height Z
      // 0105: iload 66
      // 0107: ifne 011c
      // 010a: goto 0111
      // 010d: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0110: athrow
      // 0111: ifne 011f
      // 0114: goto 011b
      // 0117: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 011a: athrow
      // 011b: bipush 1
      // 011c: goto 0120
      // 011f: bipush 0
      // 0120: putstatic me/rerere/matrix/_/rj.height Z
      // 0123: aload 1
      // 0124: getstatic me/rerere/matrix/_/rj.height Z
      // 0127: ifeq 0150
      // 012a: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 012d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0130: lload 60
      // 0132: dup2_x1
      // 0133: pop2
      // 0134: bipush 2
      // 0135: anewarray 427
      // 0138: dup_x1
      // 0139: swap
      // 013a: bipush 1
      // 013b: swap
      // 013c: aastore
      // 013d: dup_x2
      // 013e: dup_x2
      // 013f: pop
      // 0140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0143: bipush 0
      // 0144: swap
      // 0145: aastore
      // 0146: invokestatic me/rerere/matrix/_/rj.m_6x_3441 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0149: goto 016f
      // 014c: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 014f: athrow
      // 0150: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 0153: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0156: lload 5
      // 0158: dup2_x1
      // 0159: pop2
      // 015a: bipush 2
      // 015b: anewarray 427
      // 015e: dup_x1
      // 015f: swap
      // 0160: bipush 1
      // 0161: swap
      // 0162: aastore
      // 0163: dup_x2
      // 0164: dup_x2
      // 0165: pop
      // 0166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0169: bipush 0
      // 016a: swap
      // 016b: aastore
      // 016c: invokestatic me/rerere/matrix/_/rj.m_6O_3428 ([Ljava/lang/Object;)Ljava/lang/String;
      // 016f: lload 52
      // 0171: dup2_x1
      // 0172: pop2
      // 0173: bipush 2
      // 0174: anewarray 427
      // 0177: dup_x1
      // 0178: swap
      // 0179: bipush 1
      // 017a: swap
      // 017b: aastore
      // 017c: dup_x2
      // 017d: dup_x2
      // 017e: pop
      // 017f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0182: bipush 0
      // 0183: swap
      // 0184: aastore
      // 0185: invokestatic me/rerere/matrix/_/rj.m_8_3427 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0188: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 018d: iload 66
      // 018f: ifne 01b6
      // 0192: getstatic me/rerere/matrix/_/rj.height Z
      // 0195: ifeq 14d5
      // 0198: goto 019f
      // 019b: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 019e: athrow
      // 019f: sipush 12889
      // 01a2: ldc2_w 2747878344075702179
      // 01a5: lload 3
      // 01a6: lxor
      // 01a7: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ac: invokestatic me/rerere/matrix/_/jn.h (Ljava/lang/String;)V
      // 01af: goto 01b6
      // 01b2: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01b5: athrow
      // 01b6: iload 66
      // 01b8: ifeq 14d5
      // 01bb: aload 2
      // 01bc: arraylength
      // 01bd: iload 66
      // 01bf: ifne 01ee
      // 01c2: goto 01c9
      // 01c5: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01c8: athrow
      // 01c9: bipush 1
      // 01ca: goto 01d1
      // 01cd: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01d0: athrow
      // 01d1: if_icmple 14d5
      // 01d4: aload 2
      // 01d5: bipush 1
      // 01d6: aaload
      // 01d7: sipush 18255
      // 01da: ldc2_w 228458993398815365
      // 01dd: lload 3
      // 01de: lxor
      // 01df: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 01e7: goto 01ee
      // 01ea: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01ed: athrow
      // 01ee: iload 66
      // 01f0: ifne 0299
      // 01f3: ifeq 0286
      // 01f6: goto 01fd
      // 01f9: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01fc: athrow
      // 01fd: getstatic me/rerere/matrix/_/fg.fd_2_1262 Z
      // 0200: iload 66
      // 0202: ifne 0217
      // 0205: goto 020c
      // 0208: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 020b: athrow
      // 020c: ifne 021a
      // 020f: goto 0216
      // 0212: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0215: athrow
      // 0216: bipush 1
      // 0217: goto 021b
      // 021a: bipush 0
      // 021b: putstatic me/rerere/matrix/_/fg.fd_2_1262 Z
      // 021e: aload 1
      // 021f: getstatic me/rerere/matrix/_/fg.fd_2_1262 Z
      // 0222: ifeq 024b
      // 0225: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 0228: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 022b: lload 60
      // 022d: dup2_x1
      // 022e: pop2
      // 022f: bipush 2
      // 0230: anewarray 427
      // 0233: dup_x1
      // 0234: swap
      // 0235: bipush 1
      // 0236: swap
      // 0237: aastore
      // 0238: dup_x2
      // 0239: dup_x2
      // 023a: pop
      // 023b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 023e: bipush 0
      // 023f: swap
      // 0240: aastore
      // 0241: invokestatic me/rerere/matrix/_/rj.m_6x_3441 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0244: goto 026a
      // 0247: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 024a: athrow
      // 024b: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 024e: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0251: lload 5
      // 0253: dup2_x1
      // 0254: pop2
      // 0255: bipush 2
      // 0256: anewarray 427
      // 0259: dup_x1
      // 025a: swap
      // 025b: bipush 1
      // 025c: swap
      // 025d: aastore
      // 025e: dup_x2
      // 025f: dup_x2
      // 0260: pop
      // 0261: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0264: bipush 0
      // 0265: swap
      // 0266: aastore
      // 0267: invokestatic me/rerere/matrix/_/rj.m_6O_3428 ([Ljava/lang/Object;)Ljava/lang/String;
      // 026a: lload 7
      // 026c: bipush 2
      // 026d: anewarray 427
      // 0270: dup_x2
      // 0271: dup_x2
      // 0272: pop
      // 0273: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0276: bipush 1
      // 0277: swap
      // 0278: aastore
      // 0279: dup_x1
      // 027a: swap
      // 027b: bipush 0
      // 027c: swap
      // 027d: aastore
      // 027e: invokestatic me/rerere/matrix/_/rj.m_3_3453 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0281: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0286: aload 2
      // 0287: bipush 1
      // 0288: aaload
      // 0289: sipush 22898
      // 028c: ldc2_w 4303950766042481886
      // 028f: lload 3
      // 0290: lxor
      // 0291: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0296: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0299: iload 66
      // 029b: ifne 0346
      // 029e: ifeq 0333
      // 02a1: goto 02a8
      // 02a4: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 02a7: athrow
      // 02a8: getstatic me/rerere/matrix/_/rj.fd_3_1658 Z
      // 02ab: iload 66
      // 02ad: ifne 02c2
      // 02b0: goto 02b7
      // 02b3: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 02b6: athrow
      // 02b7: ifne 02c5
      // 02ba: goto 02c1
      // 02bd: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 02c0: athrow
      // 02c1: bipush 1
      // 02c2: goto 02c6
      // 02c5: bipush 0
      // 02c6: putstatic me/rerere/matrix/_/rj.fd_3_1658 Z
      // 02c9: aload 1
      // 02ca: getstatic me/rerere/matrix/_/rj.fd_3_1658 Z
      // 02cd: ifeq 02f6
      // 02d0: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 02d3: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 02d6: lload 60
      // 02d8: dup2_x1
      // 02d9: pop2
      // 02da: bipush 2
      // 02db: anewarray 427
      // 02de: dup_x1
      // 02df: swap
      // 02e0: bipush 1
      // 02e1: swap
      // 02e2: aastore
      // 02e3: dup_x2
      // 02e4: dup_x2
      // 02e5: pop
      // 02e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02e9: bipush 0
      // 02ea: swap
      // 02eb: aastore
      // 02ec: invokestatic me/rerere/matrix/_/rj.m_6x_3441 ([Ljava/lang/Object;)Ljava/lang/String;
      // 02ef: goto 0315
      // 02f2: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 02f5: athrow
      // 02f6: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 02f9: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 02fc: lload 5
      // 02fe: dup2_x1
      // 02ff: pop2
      // 0300: bipush 2
      // 0301: anewarray 427
      // 0304: dup_x1
      // 0305: swap
      // 0306: bipush 1
      // 0307: swap
      // 0308: aastore
      // 0309: dup_x2
      // 030a: dup_x2
      // 030b: pop
      // 030c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 030f: bipush 0
      // 0310: swap
      // 0311: aastore
      // 0312: invokestatic me/rerere/matrix/_/rj.m_6O_3428 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0315: lload 13
      // 0317: dup2_x1
      // 0318: pop2
      // 0319: bipush 2
      // 031a: anewarray 427
      // 031d: dup_x1
      // 031e: swap
      // 031f: bipush 1
      // 0320: swap
      // 0321: aastore
      // 0322: dup_x2
      // 0323: dup_x2
      // 0324: pop
      // 0325: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0328: bipush 0
      // 0329: swap
      // 032a: aastore
      // 032b: invokestatic me/rerere/matrix/_/rj.m_6i_3442 ([Ljava/lang/Object;)Ljava/lang/String;
      // 032e: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0333: aload 2
      // 0334: bipush 1
      // 0335: aaload
      // 0336: sipush 11349
      // 0339: ldc2_w 2422891543574213012
      // 033c: lload 3
      // 033d: lxor
      // 033e: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0343: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0346: iload 66
      // 0348: ifne 03af
      // 034b: ifeq 039c
      // 034e: goto 0355
      // 0351: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0354: athrow
      // 0355: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 0358: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 035b: invokevirtual me/rerere/matrix/_/uk.h ()Ljava/util/Map;
      // 035e: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 0363: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 0368: astore 67
      // 036a: aload 67
      // 036c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0371: ifeq 039c
      // 0374: aload 67
      // 0376: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 037b: checkcast me/rerere/matrix/_/mk
      // 037e: astore 68
      // 0380: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 0383: aload 68
      // 0385: invokevirtual me/rerere/matrix/_/mk.m_x_R0 ()Ljava/lang/String;
      // 0388: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 038b: iload 66
      // 038d: ifne 04c1
      // 0390: iload 66
      // 0392: ifeq 036a
      // 0395: goto 039c
      // 0398: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 039b: athrow
      // 039c: aload 2
      // 039d: bipush 1
      // 039e: aaload
      // 039f: sipush 6788
      // 03a2: ldc2_w 7272610092177213257
      // 03a5: lload 3
      // 03a6: lxor
      // 03a7: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03ac: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 03af: iload 66
      // 03b1: ifne 04d4
      // 03b4: ifeq 04c1
      // 03b7: goto 03be
      // 03ba: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03bd: athrow
      // 03be: aload 1
      // 03bf: checkcast org/bukkit/entity/Player
      // 03c2: astore 67
      // 03c4: iload 66
      // 03c6: ifne 0421
      // 03c9: getstatic me/rerere/matrix/_/rj.fd_6n_1663 Z
      // 03cc: ifne 0404
      // 03cf: goto 03d6
      // 03d2: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03d5: athrow
      // 03d6: aload 67
      // 03d8: iload 66
      // 03da: ifne 0406
      // 03dd: goto 03e4
      // 03e0: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03e3: athrow
      // 03e4: aload 67
      // 03e6: invokeinterface org/bukkit/entity/Player.getEntityId ()I 1
      // 03eb: invokestatic me/rerere/matrix/misc/compatibility/FoliaSupport.getNearbyEntityById (Lorg/bukkit/entity/Player;I)Lorg/bukkit/entity/Entity;
      // 03ee: ifnonnull 0404
      // 03f1: goto 03f8
      // 03f4: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03f7: athrow
      // 03f8: new java/lang/AssertionError
      // 03fb: dup
      // 03fc: invokespecial java/lang/AssertionError.<init> ()V
      // 03ff: athrow
      // 0400: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0403: athrow
      // 0404: aload 67
      // 0406: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 040b: aload 67
      // 040d: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0412: ldc2_w 10.0
      // 0415: ldc2_w 10.0
      // 0418: ldc2_w 10.0
      // 041b: invokeinterface org/bukkit/World.getNearbyEntities (Lorg/bukkit/Location;DDD)Ljava/util/Collection; 8
      // 0420: pop
      // 0421: invokestatic org/bukkit/Bukkit.getOnlinePlayers ()Ljava/util/Collection;
      // 0424: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 0429: astore 68
      // 042b: aload 68
      // 042d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0432: ifeq 049b
      // 0435: aload 68
      // 0437: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 043c: checkcast org/bukkit/entity/Player
      // 043f: astore 69
      // 0441: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 0444: aload 69
      // 0446: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 044b: lload 15
      // 044d: dup2_x1
      // 044e: pop2
      // 044f: aload 69
      // 0451: invokeinterface org/bukkit/entity/Player.getEntityId ()I 1
      // 0456: aload 67
      // 0458: aload 69
      // 045a: invokeinterface org/bukkit/entity/Player.getEntityId ()I 1
      // 045f: invokestatic me/rerere/matrix/misc/compatibility/FoliaSupport.getNearbyEntityById (Lorg/bukkit/entity/Player;I)Lorg/bukkit/entity/Entity;
      // 0462: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0465: bipush 4
      // 0466: anewarray 427
      // 0469: dup_x1
      // 046a: swap
      // 046b: bipush 3
      // 046c: swap
      // 046d: aastore
      // 046e: dup_x1
      // 046f: swap
      // 0470: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0473: bipush 2
      // 0474: swap
      // 0475: aastore
      // 0476: dup_x1
      // 0477: swap
      // 0478: bipush 1
      // 0479: swap
      // 047a: aastore
      // 047b: dup_x2
      // 047c: dup_x2
      // 047d: pop
      // 047e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0481: bipush 0
      // 0482: swap
      // 0483: aastore
      // 0484: invokestatic me/rerere/matrix/_/rj.m_6q_3425 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0487: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 048a: iload 66
      // 048c: ifne 04c1
      // 048f: iload 66
      // 0491: ifeq 042b
      // 0494: goto 049b
      // 0497: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 049a: athrow
      // 049b: aload 67
      // 049d: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 04a0: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 04a3: lload 19
      // 04a5: dup2_x1
      // 04a6: pop2
      // 04a7: bipush 2
      // 04a8: anewarray 427
      // 04ab: dup_x1
      // 04ac: swap
      // 04ad: bipush 1
      // 04ae: swap
      // 04af: aastore
      // 04b0: dup_x2
      // 04b1: dup_x2
      // 04b2: pop
      // 04b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04b6: bipush 0
      // 04b7: swap
      // 04b8: aastore
      // 04b9: invokestatic me/rerere/matrix/_/rj.m_6v_3454 ([Ljava/lang/Object;)Ljava/lang/String;
      // 04bc: invokeinterface org/bukkit/entity/Player.sendMessage (Ljava/lang/String;)V 2
      // 04c1: aload 2
      // 04c2: bipush 1
      // 04c3: aaload
      // 04c4: sipush 17533
      // 04c7: ldc2_w 7507489019600673154
      // 04ca: lload 3
      // 04cb: lxor
      // 04cc: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 04d4: iload 66
      // 04d6: ifne 053a
      // 04d9: ifeq 0527
      // 04dc: goto 04e3
      // 04df: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 04e2: athrow
      // 04e3: getstatic me/rerere/matrix/_/rj.fd_6C_1662 Z
      // 04e6: iload 66
      // 04e8: ifne 04fd
      // 04eb: goto 04f2
      // 04ee: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 04f1: athrow
      // 04f2: ifne 0500
      // 04f5: goto 04fc
      // 04f8: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 04fb: athrow
      // 04fc: bipush 1
      // 04fd: goto 0501
      // 0500: bipush 0
      // 0501: putstatic me/rerere/matrix/_/rj.fd_6C_1662 Z
      // 0504: aload 1
      // 0505: getstatic me/rerere/matrix/_/rj.fd_6C_1662 Z
      // 0508: lload 33
      // 050a: bipush 2
      // 050b: anewarray 427
      // 050e: dup_x2
      // 050f: dup_x2
      // 0510: pop
      // 0511: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0514: bipush 1
      // 0515: swap
      // 0516: aastore
      // 0517: dup_x1
      // 0518: swap
      // 0519: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 051c: bipush 0
      // 051d: swap
      // 051e: aastore
      // 051f: invokestatic me/rerere/matrix/_/rj.m_9_3456 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0522: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0527: aload 2
      // 0528: bipush 1
      // 0529: aaload
      // 052a: sipush 13587
      // 052d: ldc2_w 2075274424405551274
      // 0530: lload 3
      // 0531: lxor
      // 0532: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0537: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 053a: iload 66
      // 053c: ifne 05a0
      // 053f: ifeq 058d
      // 0542: goto 0549
      // 0545: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0548: athrow
      // 0549: getstatic me/rerere/matrix/_/rj.fd_7_1664 Z
      // 054c: iload 66
      // 054e: ifne 0563
      // 0551: goto 0558
      // 0554: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0557: athrow
      // 0558: ifne 0566
      // 055b: goto 0562
      // 055e: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0561: athrow
      // 0562: bipush 1
      // 0563: goto 0567
      // 0566: bipush 0
      // 0567: putstatic me/rerere/matrix/_/rj.fd_7_1664 Z
      // 056a: aload 1
      // 056b: getstatic me/rerere/matrix/_/rj.fd_7_1664 Z
      // 056e: lload 42
      // 0570: bipush 2
      // 0571: anewarray 427
      // 0574: dup_x2
      // 0575: dup_x2
      // 0576: pop
      // 0577: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057a: bipush 1
      // 057b: swap
      // 057c: aastore
      // 057d: dup_x1
      // 057e: swap
      // 057f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0582: bipush 0
      // 0583: swap
      // 0584: aastore
      // 0585: invokestatic me/rerere/matrix/_/rj.m_6__3440 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0588: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 058d: aload 2
      // 058e: bipush 1
      // 058f: aaload
      // 0590: sipush 25493
      // 0593: ldc2_w 6101195244025921067
      // 0596: lload 3
      // 0597: lxor
      // 0598: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 05a0: iload 66
      // 05a2: ifne 0694
      // 05a5: ifeq 0681
      // 05a8: goto 05af
      // 05ab: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05ae: athrow
      // 05af: aload 2
      // 05b0: iload 66
      // 05b2: ifne 062b
      // 05b5: goto 05bc
      // 05b8: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05bb: athrow
      // 05bc: arraylength
      // 05bd: bipush 2
      // 05be: if_icmpne 0623
      // 05c1: goto 05c8
      // 05c4: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05c7: athrow
      // 05c8: aload 1
      // 05c9: checkcast org/bukkit/entity/Player
      // 05cc: astore 67
      // 05ce: aload 67
      // 05d0: getstatic org/bukkit/attribute/Attribute.SCALE Lorg/bukkit/attribute/Attribute;
      // 05d3: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 05d8: aload 67
      // 05da: getstatic org/bukkit/attribute/Attribute.SCALE Lorg/bukkit/attribute/Attribute;
      // 05dd: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 05e2: invokeinterface org/bukkit/attribute/AttributeInstance.getDefaultValue ()D 1
      // 05e7: invokeinterface org/bukkit/attribute/AttributeInstance.setBaseValue (D)V 3
      // 05ec: aload 1
      // 05ed: aload 67
      // 05ef: getstatic org/bukkit/attribute/Attribute.SCALE Lorg/bukkit/attribute/Attribute;
      // 05f2: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 05f7: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue ()D 1
      // 05fc: lload 21
      // 05fe: dup2_x2
      // 05ff: pop2
      // 0600: bipush 2
      // 0601: anewarray 427
      // 0604: dup_x2
      // 0605: dup_x2
      // 0606: pop
      // 0607: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 060a: bipush 1
      // 060b: swap
      // 060c: aastore
      // 060d: dup_x2
      // 060e: dup_x2
      // 060f: pop
      // 0610: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0613: bipush 0
      // 0614: swap
      // 0615: aastore
      // 0616: invokestatic me/rerere/matrix/_/rj.m_6u_3438 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0619: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 061e: iload 66
      // 0620: ifeq 0681
      // 0623: aload 2
      // 0624: goto 062b
      // 0627: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 062a: athrow
      // 062b: bipush 2
      // 062c: aaload
      // 062d: invokestatic java/lang/Double.parseDouble (Ljava/lang/String;)D
      // 0630: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0633: astore 67
      // 0635: aload 1
      // 0636: checkcast org/bukkit/entity/Player
      // 0639: astore 68
      // 063b: aload 68
      // 063d: getstatic org/bukkit/attribute/Attribute.SCALE Lorg/bukkit/attribute/Attribute;
      // 0640: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 0645: aload 67
      // 0647: invokevirtual java/lang/Double.doubleValue ()D
      // 064a: invokeinterface org/bukkit/attribute/AttributeInstance.setBaseValue (D)V 3
      // 064f: aload 1
      // 0650: aload 68
      // 0652: getstatic org/bukkit/attribute/Attribute.SCALE Lorg/bukkit/attribute/Attribute;
      // 0655: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 065a: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue ()D 1
      // 065f: lload 21
      // 0661: dup2_x2
      // 0662: pop2
      // 0663: bipush 2
      // 0664: anewarray 427
      // 0667: dup_x2
      // 0668: dup_x2
      // 0669: pop
      // 066a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 066d: bipush 1
      // 066e: swap
      // 066f: aastore
      // 0670: dup_x2
      // 0671: dup_x2
      // 0672: pop
      // 0673: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0676: bipush 0
      // 0677: swap
      // 0678: aastore
      // 0679: invokestatic me/rerere/matrix/_/rj.m_6u_3438 ([Ljava/lang/Object;)Ljava/lang/String;
      // 067c: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0681: aload 2
      // 0682: bipush 1
      // 0683: aaload
      // 0684: sipush 15830
      // 0687: ldc2_w 5131058088986402856
      // 068a: lload 3
      // 068b: lxor
      // 068c: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0691: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0694: iload 66
      // 0696: ifne 0788
      // 0699: ifeq 0775
      // 069c: goto 06a3
      // 069f: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06a2: athrow
      // 06a3: aload 2
      // 06a4: iload 66
      // 06a6: ifne 071f
      // 06a9: goto 06b0
      // 06ac: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06af: athrow
      // 06b0: arraylength
      // 06b1: bipush 2
      // 06b2: if_icmpne 0717
      // 06b5: goto 06bc
      // 06b8: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06bb: athrow
      // 06bc: aload 1
      // 06bd: checkcast org/bukkit/entity/Player
      // 06c0: astore 67
      // 06c2: aload 67
      // 06c4: getstatic org/bukkit/attribute/Attribute.STEP_HEIGHT Lorg/bukkit/attribute/Attribute;
      // 06c7: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 06cc: aload 67
      // 06ce: getstatic org/bukkit/attribute/Attribute.STEP_HEIGHT Lorg/bukkit/attribute/Attribute;
      // 06d1: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 06d6: invokeinterface org/bukkit/attribute/AttributeInstance.getDefaultValue ()D 1
      // 06db: invokeinterface org/bukkit/attribute/AttributeInstance.setBaseValue (D)V 3
      // 06e0: aload 1
      // 06e1: aload 67
      // 06e3: getstatic org/bukkit/attribute/Attribute.STEP_HEIGHT Lorg/bukkit/attribute/Attribute;
      // 06e6: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 06eb: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue ()D 1
      // 06f0: lload 31
      // 06f2: dup2_x2
      // 06f3: pop2
      // 06f4: bipush 2
      // 06f5: anewarray 427
      // 06f8: dup_x2
      // 06f9: dup_x2
      // 06fa: pop
      // 06fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 06fe: bipush 1
      // 06ff: swap
      // 0700: aastore
      // 0701: dup_x2
      // 0702: dup_x2
      // 0703: pop
      // 0704: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0707: bipush 0
      // 0708: swap
      // 0709: aastore
      // 070a: invokestatic me/rerere/matrix/_/rj.m_6l_3447 ([Ljava/lang/Object;)Ljava/lang/String;
      // 070d: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0712: iload 66
      // 0714: ifeq 0775
      // 0717: aload 2
      // 0718: goto 071f
      // 071b: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 071e: athrow
      // 071f: bipush 2
      // 0720: aaload
      // 0721: invokestatic java/lang/Double.parseDouble (Ljava/lang/String;)D
      // 0724: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0727: astore 67
      // 0729: aload 1
      // 072a: checkcast org/bukkit/entity/Player
      // 072d: astore 68
      // 072f: aload 68
      // 0731: getstatic org/bukkit/attribute/Attribute.STEP_HEIGHT Lorg/bukkit/attribute/Attribute;
      // 0734: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 0739: aload 67
      // 073b: invokevirtual java/lang/Double.doubleValue ()D
      // 073e: invokeinterface org/bukkit/attribute/AttributeInstance.setBaseValue (D)V 3
      // 0743: aload 1
      // 0744: aload 68
      // 0746: getstatic org/bukkit/attribute/Attribute.STEP_HEIGHT Lorg/bukkit/attribute/Attribute;
      // 0749: invokeinterface org/bukkit/entity/Player.getAttribute (Lorg/bukkit/attribute/Attribute;)Lorg/bukkit/attribute/AttributeInstance; 2
      // 074e: invokeinterface org/bukkit/attribute/AttributeInstance.getBaseValue ()D 1
      // 0753: lload 31
      // 0755: dup2_x2
      // 0756: pop2
      // 0757: bipush 2
      // 0758: anewarray 427
      // 075b: dup_x2
      // 075c: dup_x2
      // 075d: pop
      // 075e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0761: bipush 1
      // 0762: swap
      // 0763: aastore
      // 0764: dup_x2
      // 0765: dup_x2
      // 0766: pop
      // 0767: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 076a: bipush 0
      // 076b: swap
      // 076c: aastore
      // 076d: invokestatic me/rerere/matrix/_/rj.m_6l_3447 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0770: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0775: aload 2
      // 0776: bipush 1
      // 0777: aaload
      // 0778: sipush 3097
      // 077b: ldc2_w 4146376524962025953
      // 077e: lload 3
      // 077f: lxor
      // 0780: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0785: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0788: iload 66
      // 078a: ifne 07ee
      // 078d: ifeq 07db
      // 0790: goto 0797
      // 0793: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0796: athrow
      // 0797: getstatic me/rerere/matrix/_/rj.fd_6f_1661 Z
      // 079a: iload 66
      // 079c: ifne 07b1
      // 079f: goto 07a6
      // 07a2: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07a5: athrow
      // 07a6: ifne 07b4
      // 07a9: goto 07b0
      // 07ac: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07af: athrow
      // 07b0: bipush 1
      // 07b1: goto 07b5
      // 07b4: bipush 0
      // 07b5: putstatic me/rerere/matrix/_/rj.fd_6f_1661 Z
      // 07b8: aload 1
      // 07b9: getstatic me/rerere/matrix/_/rj.fd_6f_1661 Z
      // 07bc: lload 23
      // 07be: bipush 2
      // 07bf: anewarray 427
      // 07c2: dup_x2
      // 07c3: dup_x2
      // 07c4: pop
      // 07c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07c8: bipush 1
      // 07c9: swap
      // 07ca: aastore
      // 07cb: dup_x1
      // 07cc: swap
      // 07cd: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 07d0: bipush 0
      // 07d1: swap
      // 07d2: aastore
      // 07d3: invokestatic me/rerere/matrix/_/rj.m_6n_3432 ([Ljava/lang/Object;)Ljava/lang/String;
      // 07d6: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 07db: aload 2
      // 07dc: bipush 1
      // 07dd: aaload
      // 07de: sipush 17742
      // 07e1: ldc2_w 2868297948768606436
      // 07e4: lload 3
      // 07e5: lxor
      // 07e6: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07eb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 07ee: iload 66
      // 07f0: ifne 082c
      // 07f3: ifeq 0819
      // 07f6: goto 07fd
      // 07f9: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07fc: athrow
      // 07fd: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 0800: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0803: aload 1
      // 0804: checkcast org/bukkit/entity/Player
      // 0807: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 080c: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 080f: invokevirtual me/rerere/matrix/_/mk.m_t_R1 ()V
      // 0812: goto 0819
      // 0815: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0818: athrow
      // 0819: aload 2
      // 081a: bipush 1
      // 081b: aaload
      // 081c: sipush 17829
      // 081f: ldc2_w 745131409289746450
      // 0822: lload 3
      // 0823: lxor
      // 0824: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0829: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 082c: iload 66
      // 082e: ifne 0881
      // 0831: ifeq 086e
      // 0834: goto 083b
      // 0837: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 083a: athrow
      // 083b: aload 1
      // 083c: checkcast org/bukkit/entity/Player
      // 083f: new org/bukkit/util/Vector
      // 0842: dup
      // 0843: ldc2_w -0.125625
      // 0846: ldc2_w 0.46075
      // 0849: ldc2_w -2.396625
      // 084c: invokespecial org/bukkit/util/Vector.<init> (DDD)V
      // 084f: invokeinterface org/bukkit/entity/Player.setVelocity (Lorg/bukkit/util/Vector;)V 2
      // 0854: aload 1
      // 0855: sipush 8200
      // 0858: ldc2_w 817880960337509835
      // 085b: lload 3
      // 085c: lxor
      // 085d: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0862: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0867: goto 086e
      // 086a: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 086d: athrow
      // 086e: aload 2
      // 086f: bipush 1
      // 0870: aaload
      // 0871: sipush 15600
      // 0874: ldc2_w 7866510868695998753
      // 0877: lload 3
      // 0878: lxor
      // 0879: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0881: iload 66
      // 0883: ifne 08b4
      // 0886: ifeq 08a1
      // 0889: goto 0890
      // 088c: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 088f: athrow
      // 0890: aload 0
      // 0891: aload 1
      // 0892: lload 35
      // 0894: iload 37
      // 0896: i2b
      // 0897: invokevirtual me/rerere/matrix/_/rj.m_6_3449 (Lorg/bukkit/command/CommandSender;JB)V
      // 089a: goto 08a1
      // 089d: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08a0: athrow
      // 08a1: aload 2
      // 08a2: bipush 1
      // 08a3: aaload
      // 08a4: sipush 23093
      // 08a7: ldc2_w 8586572052564576177
      // 08aa: lload 3
      // 08ab: lxor
      // 08ac: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 08b4: iload 66
      // 08b6: ifne 091a
      // 08b9: ifeq 0907
      // 08bc: goto 08c3
      // 08bf: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08c2: athrow
      // 08c3: getstatic me/rerere/matrix/_/rj.fd_8_1669 Z
      // 08c6: iload 66
      // 08c8: ifne 08dd
      // 08cb: goto 08d2
      // 08ce: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08d1: athrow
      // 08d2: ifne 08e0
      // 08d5: goto 08dc
      // 08d8: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08db: athrow
      // 08dc: bipush 1
      // 08dd: goto 08e1
      // 08e0: bipush 0
      // 08e1: putstatic me/rerere/matrix/_/rj.fd_8_1669 Z
      // 08e4: aload 1
      // 08e5: getstatic me/rerere/matrix/_/rj.fd_8_1669 Z
      // 08e8: lload 38
      // 08ea: bipush 2
      // 08eb: anewarray 427
      // 08ee: dup_x2
      // 08ef: dup_x2
      // 08f0: pop
      // 08f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f4: bipush 1
      // 08f5: swap
      // 08f6: aastore
      // 08f7: dup_x1
      // 08f8: swap
      // 08f9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 08fc: bipush 0
      // 08fd: swap
      // 08fe: aastore
      // 08ff: invokestatic me/rerere/matrix/_/rj.m_7_3455 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0902: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0907: aload 2
      // 0908: bipush 1
      // 0909: aaload
      // 090a: sipush 3954
      // 090d: ldc2_w 2316992221380399808
      // 0910: lload 3
      // 0911: lxor
      // 0912: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0917: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 091a: iload 66
      // 091c: ifne 0980
      // 091f: ifeq 096d
      // 0922: goto 0929
      // 0925: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0928: athrow
      // 0929: getstatic me/rerere/matrix/_/rj.width Z
      // 092c: iload 66
      // 092e: ifne 0943
      // 0931: goto 0938
      // 0934: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0937: athrow
      // 0938: ifne 0946
      // 093b: goto 0942
      // 093e: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0941: athrow
      // 0942: bipush 1
      // 0943: goto 0947
      // 0946: bipush 0
      // 0947: putstatic me/rerere/matrix/_/rj.width Z
      // 094a: aload 1
      // 094b: getstatic me/rerere/matrix/_/rj.width Z
      // 094e: lload 17
      // 0950: bipush 2
      // 0951: anewarray 427
      // 0954: dup_x2
      // 0955: dup_x2
      // 0956: pop
      // 0957: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095a: bipush 1
      // 095b: swap
      // 095c: aastore
      // 095d: dup_x1
      // 095e: swap
      // 095f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0962: bipush 0
      // 0963: swap
      // 0964: aastore
      // 0965: invokestatic me/rerere/matrix/_/rj.m_6w_3430 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0968: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 096d: aload 2
      // 096e: bipush 1
      // 096f: aaload
      // 0970: sipush 28327
      // 0973: ldc2_w 6503135984530109218
      // 0976: lload 3
      // 0977: lxor
      // 0978: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0980: iload 66
      // 0982: ifne 0a0a
      // 0985: ifeq 09f7
      // 0988: goto 098f
      // 098b: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 098e: athrow
      // 098f: aload 1
      // 0990: checkcast org/bukkit/entity/Player
      // 0993: astore 67
      // 0995: aload 67
      // 0997: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 099c: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 099f: astore 68
      // 09a1: aload 68
      // 09a3: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 09a6: aload 68
      // 09a8: getstatic org/bukkit/entity/EntityType.HORSE Lorg/bukkit/entity/EntityType;
      // 09ab: invokeinterface org/bukkit/World.spawnEntity (Lorg/bukkit/Location;Lorg/bukkit/entity/EntityType;)Lorg/bukkit/entity/Entity; 3
      // 09b0: checkcast org/bukkit/entity/Horse
      // 09b3: astore 69
      // 09b5: aload 69
      // 09b7: bipush 1
      // 09b8: invokeinterface org/bukkit/entity/Horse.setTamed (Z)V 2
      // 09bd: aload 69
      // 09bf: aload 67
      // 09c1: invokeinterface org/bukkit/entity/Horse.setOwner (Lorg/bukkit/entity/AnimalTamer;)V 2
      // 09c6: aload 69
      // 09c8: invokeinterface org/bukkit/entity/Horse.setAdult ()V 1
      // 09cd: aload 69
      // 09cf: invokeinterface org/bukkit/entity/Horse.getInventory ()Lorg/bukkit/inventory/HorseInventory; 1
      // 09d4: new org/bukkit/inventory/ItemStack
      // 09d7: dup
      // 09d8: getstatic org/bukkit/Material.SADDLE Lorg/bukkit/Material;
      // 09db: invokespecial org/bukkit/inventory/ItemStack.<init> (Lorg/bukkit/Material;)V
      // 09de: invokeinterface org/bukkit/inventory/HorseInventory.setSaddle (Lorg/bukkit/inventory/ItemStack;)V 2
      // 09e3: aload 67
      // 09e5: sipush 11557
      // 09e8: ldc2_w 2801636038290010360
      // 09eb: lload 3
      // 09ec: lxor
      // 09ed: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f2: invokeinterface org/bukkit/entity/Player.sendMessage (Ljava/lang/String;)V 2
      // 09f7: aload 2
      // 09f8: bipush 1
      // 09f9: aaload
      // 09fa: sipush 13634
      // 09fd: ldc2_w 3158276949446256792
      // 0a00: lload 3
      // 0a01: lxor
      // 0a02: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a07: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0a0a: iload 66
      // 0a0c: ifne 0a76
      // 0a0f: ifeq 0a63
      // 0a12: goto 0a19
      // 0a15: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a18: athrow
      // 0a19: aload 1
      // 0a1a: checkcast org/bukkit/entity/Player
      // 0a1d: astore 67
      // 0a1f: aload 67
      // 0a21: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 0a26: astore 68
      // 0a28: aload 67
      // 0a2a: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0a2f: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 0a32: ldc2_w -0.5
      // 0a35: ldc2_w -0.1
      // 0a38: ldc2_w -0.5
      // 0a3b: invokevirtual org/bukkit/Location.add (DDD)Lorg/bukkit/Location;
      // 0a3e: astore 69
      // 0a40: invokestatic org/bukkit/Bukkit.getScheduler ()Lorg/bukkit/scheduler/BukkitScheduler;
      // 0a43: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 0a46: aload 68
      // 0a48: aload 69
      // 0a4a: aload 1
      // 0a4b: invokedynamic run (Lorg/bukkit/World;Lorg/bukkit/Location;Lorg/bukkit/command/CommandSender;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/rerere/matrix/_/rj.m_6_3426 (Lorg/bukkit/World;Lorg/bukkit/Location;Lorg/bukkit/command/CommandSender;)V, ()V ]
      // 0a50: sipush 3595
      // 0a53: ldc2_w 968066295772543518
      // 0a56: lload 3
      // 0a57: lxor
      // 0a58: invokedynamic a (IJ)J bsm=me/rerere/matrix/_/rj.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5d: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTaskLater (Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;J)Lorg/bukkit/scheduler/BukkitTask; 5
      // 0a62: pop
      // 0a63: aload 2
      // 0a64: bipush 1
      // 0a65: aaload
      // 0a66: sipush 307
      // 0a69: ldc2_w 7249392384595811572
      // 0a6c: lload 3
      // 0a6d: lxor
      // 0a6e: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a73: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0a76: iload 66
      // 0a78: ifne 0ad3
      // 0a7b: ifeq 0ac0
      // 0a7e: goto 0a85
      // 0a81: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a84: athrow
      // 0a85: aload 1
      // 0a86: checkcast org/bukkit/entity/Player
      // 0a89: astore 67
      // 0a8b: aload 67
      // 0a8d: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0a92: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 0a95: astore 68
      // 0a97: aload 68
      // 0a99: fconst_0
      // 0a9a: invokevirtual org/bukkit/Location.setYaw (F)V
      // 0a9d: aload 68
      // 0a9f: fconst_0
      // 0aa0: invokevirtual org/bukkit/Location.setPitch (F)V
      // 0aa3: aload 67
      // 0aa5: aload 68
      // 0aa7: invokeinterface org/bukkit/entity/Player.teleport (Lorg/bukkit/Location;)Z 2
      // 0aac: pop
      // 0aad: aload 1
      // 0aae: sipush 17659
      // 0ab1: ldc2_w 3488293269317654864
      // 0ab4: lload 3
      // 0ab5: lxor
      // 0ab6: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0abb: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0ac0: aload 2
      // 0ac1: bipush 1
      // 0ac2: aaload
      // 0ac3: sipush 9414
      // 0ac6: ldc2_w 42747353159432555
      // 0ac9: lload 3
      // 0aca: lxor
      // 0acb: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ad3: iload 66
      // 0ad5: ifne 0b39
      // 0ad8: ifeq 0b26
      // 0adb: goto 0ae2
      // 0ade: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ae1: athrow
      // 0ae2: getstatic me/rerere/matrix/_/rj.fd_6A_1665 Z
      // 0ae5: iload 66
      // 0ae7: ifne 0afc
      // 0aea: goto 0af1
      // 0aed: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0af0: athrow
      // 0af1: ifne 0aff
      // 0af4: goto 0afb
      // 0af7: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0afa: athrow
      // 0afb: bipush 1
      // 0afc: goto 0b00
      // 0aff: bipush 0
      // 0b00: putstatic me/rerere/matrix/_/rj.fd_6A_1665 Z
      // 0b03: aload 1
      // 0b04: lload 9
      // 0b06: getstatic me/rerere/matrix/_/rj.fd_6A_1665 Z
      // 0b09: bipush 2
      // 0b0a: anewarray 427
      // 0b0d: dup_x1
      // 0b0e: swap
      // 0b0f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0b12: bipush 1
      // 0b13: swap
      // 0b14: aastore
      // 0b15: dup_x2
      // 0b16: dup_x2
      // 0b17: pop
      // 0b18: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1b: bipush 0
      // 0b1c: swap
      // 0b1d: aastore
      // 0b1e: invokestatic me/rerere/matrix/_/rj.m_6y_3450 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0b21: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0b26: aload 2
      // 0b27: bipush 1
      // 0b28: aaload
      // 0b29: sipush 6775
      // 0b2c: ldc2_w 1030761040786638747
      // 0b2f: lload 3
      // 0b30: lxor
      // 0b31: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b36: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b39: iload 66
      // 0b3b: ifne 0bc8
      // 0b3e: ifeq 0bb5
      // 0b41: goto 0b48
      // 0b44: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b47: athrow
      // 0b48: aload 1
      // 0b49: checkcast org/bukkit/entity/Player
      // 0b4c: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 0b51: invokeinterface org/bukkit/World.getLivingEntities ()Ljava/util/List; 1
      // 0b56: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0b5b: astore 67
      // 0b5d: aload 67
      // 0b5f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b64: ifeq 0ba2
      // 0b67: aload 67
      // 0b69: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b6e: checkcast org/bukkit/entity/LivingEntity
      // 0b71: astore 68
      // 0b73: aload 68
      // 0b75: iload 66
      // 0b77: ifne 0b98
      // 0b7a: instanceof org/bukkit/entity/Player
      // 0b7d: iload 66
      // 0b7f: ifne 0bc8
      // 0b82: goto 0b89
      // 0b85: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b88: athrow
      // 0b89: ifeq 0b96
      // 0b8c: goto 0b93
      // 0b8f: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b92: athrow
      // 0b93: goto 0b5d
      // 0b96: aload 68
      // 0b98: invokeinterface org/bukkit/entity/LivingEntity.remove ()V 1
      // 0b9d: iload 66
      // 0b9f: ifeq 0b5d
      // 0ba2: aload 1
      // 0ba3: sipush 20175
      // 0ba6: ldc2_w 8077233880117646159
      // 0ba9: lload 3
      // 0baa: lxor
      // 0bab: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb0: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0bb5: aload 2
      // 0bb6: bipush 1
      // 0bb7: aaload
      // 0bb8: sipush 12014
      // 0bbb: ldc2_w 7276236416262173446
      // 0bbe: lload 3
      // 0bbf: lxor
      // 0bc0: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0bc8: iload 66
      // 0bca: ifne 0c70
      // 0bcd: ifeq 0c5d
      // 0bd0: goto 0bd7
      // 0bd3: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bd6: athrow
      // 0bd7: aload 1
      // 0bd8: checkcast org/bukkit/entity/Player
      // 0bdb: astore 67
      // 0bdd: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 0be0: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0be3: aload 67
      // 0be5: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 0bea: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 0bed: astore 68
      // 0bef: aload 68
      // 0bf1: invokevirtual me/rerere/matrix/_/mk.m_h_R5 ()Lme/rerere/matrix/_/py;
      // 0bf4: bipush 0
      // 0bf5: anewarray 427
      // 0bf8: invokevirtual me/rerere/matrix/_/py.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/_/mk;
      // 0bfb: invokevirtual me/rerere/matrix/_/mk.m_h_R8 ()Lme/rerere/matrix/_/nh;
      // 0bfe: new org/bukkit/Location
      // 0c01: dup
      // 0c02: aload 67
      // 0c04: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 0c09: aload 67
      // 0c0b: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0c10: invokevirtual org/bukkit/Location.getX ()D
      // 0c13: ldc2_w 100.0
      // 0c16: dadd
      // 0c17: aload 67
      // 0c19: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0c1e: invokevirtual org/bukkit/Location.getY ()D
      // 0c21: aload 67
      // 0c23: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0c28: invokevirtual org/bukkit/Location.getZ ()D
      // 0c2b: ldc2_w 10000.0
      // 0c2e: dadd
      // 0c2f: aload 67
      // 0c31: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0c36: invokevirtual org/bukkit/Location.getYaw ()F
      // 0c39: aload 67
      // 0c3b: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0c40: invokevirtual org/bukkit/Location.getPitch ()F
      // 0c43: invokespecial org/bukkit/Location.<init> (Lorg/bukkit/World;DDDFF)V
      // 0c46: putfield me/rerere/matrix/_/nh.damage Lorg/bukkit/Location;
      // 0c49: aload 67
      // 0c4b: sipush 16252
      // 0c4e: ldc2_w 3633299124083516159
      // 0c51: lload 3
      // 0c52: lxor
      // 0c53: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c58: invokeinterface org/bukkit/entity/Player.sendMessage (Ljava/lang/String;)V 2
      // 0c5d: aload 2
      // 0c5e: bipush 1
      // 0c5f: aaload
      // 0c60: sipush 20589
      // 0c63: ldc2_w 4762611207948701060
      // 0c66: lload 3
      // 0c67: lxor
      // 0c68: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c70: iload 66
      // 0c72: ifne 0cd2
      // 0c75: ifeq 0cbf
      // 0c78: goto 0c7f
      // 0c7b: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c7e: athrow
      // 0c7f: aload 1
      // 0c80: checkcast org/bukkit/entity/Player
      // 0c83: astore 67
      // 0c85: aload 67
      // 0c87: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0c8c: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 0c8f: astore 68
      // 0c91: aload 68
      // 0c93: aload 68
      // 0c95: invokevirtual org/bukkit/Location.getY ()D
      // 0c98: ldc2_w 3.0
      // 0c9b: dadd
      // 0c9c: invokevirtual org/bukkit/Location.setY (D)V
      // 0c9f: aload 67
      // 0ca1: aload 68
      // 0ca3: lload 27
      // 0ca5: bipush 3
      // 0ca6: anewarray 427
      // 0ca9: dup_x2
      // 0caa: dup_x2
      // 0cab: pop
      // 0cac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0caf: bipush 2
      // 0cb0: swap
      // 0cb1: aastore
      // 0cb2: dup_x1
      // 0cb3: swap
      // 0cb4: bipush 1
      // 0cb5: swap
      // 0cb6: aastore
      // 0cb7: dup_x1
      // 0cb8: swap
      // 0cb9: bipush 0
      // 0cba: swap
      // 0cbb: aastore
      // 0cbc: invokestatic me/rerere/matrix/_/oa.m_6_R0 ([Ljava/lang/Object;)V
      // 0cbf: aload 2
      // 0cc0: bipush 1
      // 0cc1: aaload
      // 0cc2: sipush 27367
      // 0cc5: ldc2_w 2882057736435349250
      // 0cc8: lload 3
      // 0cc9: lxor
      // 0cca: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ccf: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0cd2: iload 66
      // 0cd4: ifne 0d43
      // 0cd7: ifeq 0d30
      // 0cda: goto 0ce1
      // 0cdd: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ce0: athrow
      // 0ce1: getstatic me/rerere/matrix/_/rj.delay Z
      // 0ce4: iload 66
      // 0ce6: ifne 0cfb
      // 0ce9: goto 0cf0
      // 0cec: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0cef: athrow
      // 0cf0: ifne 0cfe
      // 0cf3: goto 0cfa
      // 0cf6: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0cf9: athrow
      // 0cfa: bipush 1
      // 0cfb: goto 0cff
      // 0cfe: bipush 0
      // 0cff: putstatic me/rerere/matrix/_/rj.delay Z
      // 0d02: aload 1
      // 0d03: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 0d06: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0d09: getstatic me/rerere/matrix/_/rj.delay Z
      // 0d0c: lload 50
      // 0d0e: bipush 3
      // 0d0f: anewarray 427
      // 0d12: dup_x2
      // 0d13: dup_x2
      // 0d14: pop
      // 0d15: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d18: bipush 2
      // 0d19: swap
      // 0d1a: aastore
      // 0d1b: dup_x1
      // 0d1c: swap
      // 0d1d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0d20: bipush 1
      // 0d21: swap
      // 0d22: aastore
      // 0d23: dup_x1
      // 0d24: swap
      // 0d25: bipush 0
      // 0d26: swap
      // 0d27: aastore
      // 0d28: invokestatic me/rerere/matrix/_/rj.m_60_3443 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0d2b: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0d30: aload 2
      // 0d31: bipush 1
      // 0d32: aaload
      // 0d33: sipush 1150
      // 0d36: ldc2_w 1301066926787484085
      // 0d39: lload 3
      // 0d3a: lxor
      // 0d3b: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d40: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d43: iload 66
      // 0d45: ifne 0e67
      // 0d48: ifeq 0e54
      // 0d4b: goto 0d52
      // 0d4e: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d51: athrow
      // 0d52: aload 2
      // 0d53: iload 66
      // 0d55: ifne 0d94
      // 0d58: goto 0d5f
      // 0d5b: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d5e: athrow
      // 0d5f: arraylength
      // 0d60: bipush 2
      // 0d61: if_icmpne 0d93
      // 0d64: goto 0d6b
      // 0d67: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d6a: athrow
      // 0d6b: aload 1
      // 0d6c: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 0d6f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0d72: lload 58
      // 0d74: bipush 2
      // 0d75: anewarray 427
      // 0d78: dup_x2
      // 0d79: dup_x2
      // 0d7a: pop
      // 0d7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d7e: bipush 1
      // 0d7f: swap
      // 0d80: aastore
      // 0d81: dup_x1
      // 0d82: swap
      // 0d83: bipush 0
      // 0d84: swap
      // 0d85: aastore
      // 0d86: invokestatic me/rerere/matrix/_/rj.m_6A_3431 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0d89: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0d8e: return
      // 0d8f: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d92: athrow
      // 0d93: aload 2
      // 0d94: bipush 2
      // 0d95: aaload
      // 0d96: astore 67
      // 0d98: aload 67
      // 0d9a: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 0d9d: astore 68
      // 0d9f: aload 68
      // 0da1: iload 66
      // 0da3: ifne 0db1
      // 0da6: ifnonnull 0dd6
      // 0da9: goto 0db0
      // 0dac: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0daf: athrow
      // 0db0: aload 1
      // 0db1: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 0db4: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0db7: lload 48
      // 0db9: dup2_x1
      // 0dba: pop2
      // 0dbb: bipush 2
      // 0dbc: anewarray 427
      // 0dbf: dup_x1
      // 0dc0: swap
      // 0dc1: bipush 1
      // 0dc2: swap
      // 0dc3: aastore
      // 0dc4: dup_x2
      // 0dc5: dup_x2
      // 0dc6: pop
      // 0dc7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dca: bipush 0
      // 0dcb: swap
      // 0dcc: aastore
      // 0dcd: invokestatic me/rerere/matrix/_/rj.m_5_3435 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0dd0: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0dd5: return
      // 0dd6: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 0dd9: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0ddc: aload 68
      // 0dde: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 0de3: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 0de6: astore 69
      // 0de8: aload 69
      // 0dea: aload 69
      // 0dec: bipush 0
      // 0ded: anewarray 427
      // 0df0: invokevirtual me/rerere/matrix/_/mk.m_4_R0 ([Ljava/lang/Object;)Z
      // 0df3: iload 66
      // 0df5: ifne 0e03
      // 0df8: ifne 0e06
      // 0dfb: goto 0e02
      // 0dfe: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e01: athrow
      // 0e02: bipush 1
      // 0e03: goto 0e07
      // 0e06: bipush 0
      // 0e07: bipush 1
      // 0e08: anewarray 427
      // 0e0b: dup_x1
      // 0e0c: swap
      // 0e0d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e10: bipush 0
      // 0e11: swap
      // 0e12: aastore
      // 0e13: invokevirtual me/rerere/matrix/_/mk.m_6_R7 ([Ljava/lang/Object;)V
      // 0e16: aload 1
      // 0e17: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 0e1a: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0e1d: aload 69
      // 0e1f: invokevirtual me/rerere/matrix/_/mk.m_x_R0 ()Ljava/lang/String;
      // 0e22: aload 69
      // 0e24: bipush 0
      // 0e25: anewarray 427
      // 0e28: invokevirtual me/rerere/matrix/_/mk.m_4_R0 ([Ljava/lang/Object;)Z
      // 0e2b: lload 44
      // 0e2d: bipush 4
      // 0e2e: anewarray 427
      // 0e31: dup_x2
      // 0e32: dup_x2
      // 0e33: pop
      // 0e34: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e37: bipush 3
      // 0e38: swap
      // 0e39: aastore
      // 0e3a: dup_x1
      // 0e3b: swap
      // 0e3c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e3f: bipush 2
      // 0e40: swap
      // 0e41: aastore
      // 0e42: dup_x1
      // 0e43: swap
      // 0e44: bipush 1
      // 0e45: swap
      // 0e46: aastore
      // 0e47: dup_x1
      // 0e48: swap
      // 0e49: bipush 0
      // 0e4a: swap
      // 0e4b: aastore
      // 0e4c: invokestatic me/rerere/matrix/_/rj.m_4_3444 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0e4f: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0e54: aload 2
      // 0e55: bipush 1
      // 0e56: aaload
      // 0e57: sipush 17358
      // 0e5a: ldc2_w 4103013811266035259
      // 0e5d: lload 3
      // 0e5e: lxor
      // 0e5f: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e64: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0e67: iload 66
      // 0e69: ifne 0ef7
      // 0e6c: ifeq 0ee4
      // 0e6f: goto 0e76
      // 0e72: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e75: athrow
      // 0e76: aload 1
      // 0e77: checkcast org/bukkit/entity/Player
      // 0e7a: astore 67
      // 0e7c: aload 67
      // 0e7e: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0e83: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 0e86: astore 68
      // 0e88: bipush 0
      // 0e89: istore 69
      // 0e8b: iload 69
      // 0e8d: sipush 22838
      // 0e90: ldc2_w 1762467352425850333
      // 0e93: lload 3
      // 0e94: lxor
      // 0e95: invokedynamic c (IJ)I bsm=me/rerere/matrix/_/rj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9a: if_icmpge 0ed1
      // 0e9d: aload 67
      // 0e9f: aload 68
      // 0ea1: lload 27
      // 0ea3: bipush 3
      // 0ea4: anewarray 427
      // 0ea7: dup_x2
      // 0ea8: dup_x2
      // 0ea9: pop
      // 0eaa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ead: bipush 2
      // 0eae: swap
      // 0eaf: aastore
      // 0eb0: dup_x1
      // 0eb1: swap
      // 0eb2: bipush 1
      // 0eb3: swap
      // 0eb4: aastore
      // 0eb5: dup_x1
      // 0eb6: swap
      // 0eb7: bipush 0
      // 0eb8: swap
      // 0eb9: aastore
      // 0eba: invokestatic me/rerere/matrix/_/oa.m_6_R0 ([Ljava/lang/Object;)V
      // 0ebd: iinc 69 1
      // 0ec0: iload 66
      // 0ec2: ifne 0ee4
      // 0ec5: iload 66
      // 0ec7: ifeq 0e8b
      // 0eca: goto 0ed1
      // 0ecd: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ed0: athrow
      // 0ed1: aload 1
      // 0ed2: sipush 10728
      // 0ed5: ldc2_w 5457486470442775579
      // 0ed8: lload 3
      // 0ed9: lxor
      // 0eda: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0edf: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0ee4: aload 2
      // 0ee5: bipush 1
      // 0ee6: aaload
      // 0ee7: sipush 14916
      // 0eea: ldc2_w 3310697529464973203
      // 0eed: lload 3
      // 0eee: lxor
      // 0eef: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef4: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0ef7: iload 66
      // 0ef9: ifne 0f4e
      // 0efc: ifeq 0f3b
      // 0eff: goto 0f06
      // 0f02: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f05: athrow
      // 0f06: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 0f09: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0f0c: aload 1
      // 0f0d: checkcast org/bukkit/entity/Player
      // 0f10: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 0f15: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 0f18: aload 1
      // 0f19: invokedynamic invoke (Lorg/bukkit/command/CommandSender;)Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, me/rerere/matrix/_/rj.m_6_3448 (Lorg/bukkit/command/CommandSender;)Lme/rerere/matrix/thirdparty/kotlin/Unit;, ()Lme/rerere/matrix/thirdparty/kotlin/Unit; ]
      // 0f1e: invokevirtual me/rerere/matrix/_/mk.m_6_3154 (Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0;)V
      // 0f21: aload 1
      // 0f22: sipush 22410
      // 0f25: ldc2_w 6018163194748996130
      // 0f28: lload 3
      // 0f29: lxor
      // 0f2a: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2f: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0f34: goto 0f3b
      // 0f37: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f3a: athrow
      // 0f3b: aload 2
      // 0f3c: bipush 1
      // 0f3d: aaload
      // 0f3e: sipush 30947
      // 0f41: ldc2_w 1563196141619127660
      // 0f44: lload 3
      // 0f45: lxor
      // 0f46: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0f4e: iload 66
      // 0f50: ifne 0ff8
      // 0f53: ifeq 0fe5
      // 0f56: goto 0f5d
      // 0f59: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f5c: athrow
      // 0f5d: aload 2
      // 0f5e: iload 66
      // 0f60: ifne 0fb3
      // 0f63: goto 0f6a
      // 0f66: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f69: athrow
      // 0f6a: arraylength
      // 0f6b: bipush 2
      // 0f6c: if_icmpne 0fab
      // 0f6f: goto 0f76
      // 0f72: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f75: athrow
      // 0f76: aconst_null
      // 0f77: putstatic me/rerere/matrix/_/rj.fd_6o_1668 Ljava/lang/String;
      // 0f7a: aload 1
      // 0f7b: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 0f7e: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0f81: lload 40
      // 0f83: dup2_x1
      // 0f84: pop2
      // 0f85: bipush 2
      // 0f86: anewarray 427
      // 0f89: dup_x1
      // 0f8a: swap
      // 0f8b: bipush 1
      // 0f8c: swap
      // 0f8d: aastore
      // 0f8e: dup_x2
      // 0f8f: dup_x2
      // 0f90: pop
      // 0f91: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f94: bipush 0
      // 0f95: swap
      // 0f96: aastore
      // 0f97: invokestatic me/rerere/matrix/_/rj.m_6Q_3437 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0f9a: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0f9f: iload 66
      // 0fa1: ifeq 0fe5
      // 0fa4: goto 0fab
      // 0fa7: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0faa: athrow
      // 0fab: aload 2
      // 0fac: goto 0fb3
      // 0faf: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0fb2: athrow
      // 0fb3: bipush 2
      // 0fb4: aaload
      // 0fb5: putstatic me/rerere/matrix/_/rj.fd_6o_1668 Ljava/lang/String;
      // 0fb8: aload 1
      // 0fb9: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 0fbc: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0fbf: lload 11
      // 0fc1: dup2_x1
      // 0fc2: pop2
      // 0fc3: getstatic me/rerere/matrix/_/rj.fd_6o_1668 Ljava/lang/String;
      // 0fc6: bipush 3
      // 0fc7: anewarray 427
      // 0fca: dup_x1
      // 0fcb: swap
      // 0fcc: bipush 2
      // 0fcd: swap
      // 0fce: aastore
      // 0fcf: dup_x1
      // 0fd0: swap
      // 0fd1: bipush 1
      // 0fd2: swap
      // 0fd3: aastore
      // 0fd4: dup_x2
      // 0fd5: dup_x2
      // 0fd6: pop
      // 0fd7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fda: bipush 0
      // 0fdb: swap
      // 0fdc: aastore
      // 0fdd: invokestatic me/rerere/matrix/_/rj.m_6g_3436 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0fe0: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0fe5: aload 2
      // 0fe6: bipush 1
      // 0fe7: aaload
      // 0fe8: sipush 31268
      // 0feb: ldc2_w 7056943172513048566
      // 0fee: lload 3
      // 0fef: lxor
      // 0ff0: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ff8: iload 66
      // 0ffa: ifne 1073
      // 0ffd: ifeq 1060
      // 1000: goto 1007
      // 1003: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1006: athrow
      // 1007: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 100a: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 100d: aload 1
      // 100e: checkcast org/bukkit/entity/Player
      // 1011: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 1016: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 1019: astore 67
      // 101b: aload 67
      // 101d: aload 67
      // 101f: invokevirtual me/rerere/matrix/_/mk.y ()Z
      // 1022: iload 66
      // 1024: ifne 1032
      // 1027: ifne 1035
      // 102a: goto 1031
      // 102d: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1030: athrow
      // 1031: bipush 1
      // 1032: goto 1036
      // 1035: bipush 0
      // 1036: invokevirtual me/rerere/matrix/_/mk.y (Z)V
      // 1039: aload 1
      // 103a: aload 67
      // 103c: invokevirtual me/rerere/matrix/_/mk.y ()Z
      // 103f: lload 46
      // 1041: dup2_x1
      // 1042: pop2
      // 1043: bipush 2
      // 1044: anewarray 427
      // 1047: dup_x1
      // 1048: swap
      // 1049: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 104c: bipush 1
      // 104d: swap
      // 104e: aastore
      // 104f: dup_x2
      // 1050: dup_x2
      // 1051: pop
      // 1052: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1055: bipush 0
      // 1056: swap
      // 1057: aastore
      // 1058: invokestatic me/rerere/matrix/_/rj.m_6J_3434 ([Ljava/lang/Object;)Ljava/lang/String;
      // 105b: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 1060: aload 2
      // 1061: bipush 1
      // 1062: aaload
      // 1063: sipush 11915
      // 1066: ldc2_w 4101373519341843309
      // 1069: lload 3
      // 106a: lxor
      // 106b: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1070: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1073: iload 66
      // 1075: ifne 10e6
      // 1078: ifeq 10d3
      // 107b: goto 1082
      // 107e: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1081: athrow
      // 1082: getstatic me/rerere/matrix/_/rj.fd_6x_1657 Z
      // 1085: iload 66
      // 1087: ifne 109c
      // 108a: goto 1091
      // 108d: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1090: athrow
      // 1091: ifne 109f
      // 1094: goto 109b
      // 1097: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 109a: athrow
      // 109b: bipush 1
      // 109c: goto 10a0
      // 109f: bipush 0
      // 10a0: putstatic me/rerere/matrix/_/rj.fd_6x_1657 Z
      // 10a3: aload 1
      // 10a4: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 10a7: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 10aa: lload 56
      // 10ac: dup2_x1
      // 10ad: pop2
      // 10ae: getstatic me/rerere/matrix/_/rj.fd_6x_1657 Z
      // 10b1: bipush 3
      // 10b2: anewarray 427
      // 10b5: dup_x1
      // 10b6: swap
      // 10b7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 10ba: bipush 2
      // 10bb: swap
      // 10bc: aastore
      // 10bd: dup_x1
      // 10be: swap
      // 10bf: bipush 1
      // 10c0: swap
      // 10c1: aastore
      // 10c2: dup_x2
      // 10c3: dup_x2
      // 10c4: pop
      // 10c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10c8: bipush 0
      // 10c9: swap
      // 10ca: aastore
      // 10cb: invokestatic me/rerere/matrix/_/rj.m_6o_3445 ([Ljava/lang/Object;)Ljava/lang/String;
      // 10ce: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 10d3: aload 2
      // 10d4: bipush 1
      // 10d5: aaload
      // 10d6: sipush 15365
      // 10d9: ldc2_w 247218139888542133
      // 10dc: lload 3
      // 10dd: lxor
      // 10de: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 10e6: iload 66
      // 10e8: ifne 1157
      // 10eb: ifeq 1144
      // 10ee: goto 10f5
      // 10f1: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 10f4: athrow
      // 10f5: getstatic me/rerere/matrix/_/rj.fd_6i_1659 Z
      // 10f8: iload 66
      // 10fa: ifne 110f
      // 10fd: goto 1104
      // 1100: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1103: athrow
      // 1104: ifne 1112
      // 1107: goto 110e
      // 110a: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 110d: athrow
      // 110e: bipush 1
      // 110f: goto 1113
      // 1112: bipush 0
      // 1113: putstatic me/rerere/matrix/_/rj.fd_6i_1659 Z
      // 1116: aload 1
      // 1117: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 111a: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 111d: getstatic me/rerere/matrix/_/rj.fd_6i_1659 Z
      // 1120: lload 25
      // 1122: bipush 3
      // 1123: anewarray 427
      // 1126: dup_x2
      // 1127: dup_x2
      // 1128: pop
      // 1129: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112c: bipush 2
      // 112d: swap
      // 112e: aastore
      // 112f: dup_x1
      // 1130: swap
      // 1131: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1134: bipush 1
      // 1135: swap
      // 1136: aastore
      // 1137: dup_x1
      // 1138: swap
      // 1139: bipush 0
      // 113a: swap
      // 113b: aastore
      // 113c: invokestatic me/rerere/matrix/_/rj.m_1_3452 ([Ljava/lang/Object;)Ljava/lang/String;
      // 113f: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 1144: aload 2
      // 1145: bipush 1
      // 1146: aaload
      // 1147: sipush 2622
      // 114a: ldc2_w 5736826242458638331
      // 114d: lload 3
      // 114e: lxor
      // 114f: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1154: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1157: iload 66
      // 1159: ifne 11c8
      // 115c: ifeq 11b5
      // 115f: goto 1166
      // 1162: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1165: athrow
      // 1166: getstatic me/rerere/matrix/_/rj.fd_6J_1656 Z
      // 1169: iload 66
      // 116b: ifne 1180
      // 116e: goto 1175
      // 1171: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1174: athrow
      // 1175: ifne 1183
      // 1178: goto 117f
      // 117b: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 117e: athrow
      // 117f: bipush 1
      // 1180: goto 1184
      // 1183: bipush 0
      // 1184: putstatic me/rerere/matrix/_/rj.fd_6J_1656 Z
      // 1187: aload 1
      // 1188: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 118b: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 118e: lload 64
      // 1190: getstatic me/rerere/matrix/_/rj.fd_6J_1656 Z
      // 1193: bipush 3
      // 1194: anewarray 427
      // 1197: dup_x1
      // 1198: swap
      // 1199: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 119c: bipush 2
      // 119d: swap
      // 119e: aastore
      // 119f: dup_x2
      // 11a0: dup_x2
      // 11a1: pop
      // 11a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11a5: bipush 1
      // 11a6: swap
      // 11a7: aastore
      // 11a8: dup_x1
      // 11a9: swap
      // 11aa: bipush 0
      // 11ab: swap
      // 11ac: aastore
      // 11ad: invokestatic me/rerere/matrix/_/rj.m_6Y_3451 ([Ljava/lang/Object;)Ljava/lang/String;
      // 11b0: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 11b5: aload 2
      // 11b6: bipush 1
      // 11b7: aaload
      // 11b8: sipush 25691
      // 11bb: ldc2_w 1002798977282259366
      // 11be: lload 3
      // 11bf: lxor
      // 11c0: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 11c8: iload 66
      // 11ca: ifne 123b
      // 11cd: ifeq 1228
      // 11d0: goto 11d7
      // 11d3: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 11d6: athrow
      // 11d7: getstatic me/rerere/matrix/_/rj.fd_6q_1666 Z
      // 11da: iload 66
      // 11dc: ifne 11f1
      // 11df: goto 11e6
      // 11e2: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 11e5: athrow
      // 11e6: ifne 11f4
      // 11e9: goto 11f0
      // 11ec: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 11ef: athrow
      // 11f0: bipush 1
      // 11f1: goto 11f5
      // 11f4: bipush 0
      // 11f5: putstatic me/rerere/matrix/_/rj.fd_6q_1666 Z
      // 11f8: aload 1
      // 11f9: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 11fc: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 11ff: lload 62
      // 1201: dup2_x1
      // 1202: pop2
      // 1203: getstatic me/rerere/matrix/_/rj.fd_6q_1666 Z
      // 1206: bipush 3
      // 1207: anewarray 427
      // 120a: dup_x1
      // 120b: swap
      // 120c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 120f: bipush 2
      // 1210: swap
      // 1211: aastore
      // 1212: dup_x1
      // 1213: swap
      // 1214: bipush 1
      // 1215: swap
      // 1216: aastore
      // 1217: dup_x2
      // 1218: dup_x2
      // 1219: pop
      // 121a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121d: bipush 0
      // 121e: swap
      // 121f: aastore
      // 1220: invokestatic me/rerere/matrix/_/rj.m_6C_3424 ([Ljava/lang/Object;)Ljava/lang/String;
      // 1223: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 1228: aload 2
      // 1229: bipush 1
      // 122a: aaload
      // 122b: sipush 27149
      // 122e: ldc2_w 8551929093907134452
      // 1231: lload 3
      // 1232: lxor
      // 1233: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1238: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 123b: iload 66
      // 123d: ifne 12ac
      // 1240: ifeq 1299
      // 1243: goto 124a
      // 1246: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1249: athrow
      // 124a: getstatic me/rerere/matrix/_/rj.padding Z
      // 124d: iload 66
      // 124f: ifne 1264
      // 1252: goto 1259
      // 1255: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1258: athrow
      // 1259: ifne 1267
      // 125c: goto 1263
      // 125f: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1262: athrow
      // 1263: bipush 1
      // 1264: goto 1268
      // 1267: bipush 0
      // 1268: putstatic me/rerere/matrix/_/rj.padding Z
      // 126b: aload 1
      // 126c: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 126f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1272: getstatic me/rerere/matrix/_/rj.padding Z
      // 1275: lload 54
      // 1277: bipush 3
      // 1278: anewarray 427
      // 127b: dup_x2
      // 127c: dup_x2
      // 127d: pop
      // 127e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1281: bipush 2
      // 1282: swap
      // 1283: aastore
      // 1284: dup_x1
      // 1285: swap
      // 1286: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1289: bipush 1
      // 128a: swap
      // 128b: aastore
      // 128c: dup_x1
      // 128d: swap
      // 128e: bipush 0
      // 128f: swap
      // 1290: aastore
      // 1291: invokestatic me/rerere/matrix/_/rj.m_6e_3433 ([Ljava/lang/Object;)Ljava/lang/String;
      // 1294: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 1299: aload 2
      // 129a: bipush 1
      // 129b: aaload
      // 129c: sipush 24291
      // 129f: ldc2_w 7966925835590861660
      // 12a2: lload 3
      // 12a3: lxor
      // 12a4: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 12ac: iload 66
      // 12ae: ifne 1300
      // 12b1: ifeq 12ed
      // 12b4: goto 12bb
      // 12b7: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 12ba: athrow
      // 12bb: aload 1
      // 12bc: checkcast org/bukkit/entity/Player
      // 12bf: astore 67
      // 12c1: aload 67
      // 12c3: new org/bukkit/potion/PotionEffect
      // 12c6: dup
      // 12c7: getstatic org/bukkit/potion/PotionEffectType.LEVITATION Lorg/bukkit/potion/PotionEffectType;
      // 12ca: sipush 10967
      // 12cd: ldc2_w 4893340385127110207
      // 12d0: lload 3
      // 12d1: lxor
      // 12d2: invokedynamic c (IJ)I bsm=me/rerere/matrix/_/rj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d7: sipush 8505
      // 12da: ldc2_w 639665764862303692
      // 12dd: lload 3
      // 12de: lxor
      // 12df: invokedynamic c (IJ)I bsm=me/rerere/matrix/_/rj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e4: invokespecial org/bukkit/potion/PotionEffect.<init> (Lorg/bukkit/potion/PotionEffectType;II)V
      // 12e7: invokeinterface org/bukkit/entity/Player.addPotionEffect (Lorg/bukkit/potion/PotionEffect;)Z 2
      // 12ec: pop
      // 12ed: aload 2
      // 12ee: bipush 1
      // 12ef: aaload
      // 12f0: sipush 13706
      // 12f3: ldc2_w 1027640809551980610
      // 12f6: lload 3
      // 12f7: lxor
      // 12f8: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12fd: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1300: iload 66
      // 1302: ifne 1394
      // 1305: ifeq 1381
      // 1308: goto 130f
      // 130b: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 130e: athrow
      // 130f: bipush 0
      // 1310: istore 67
      // 1312: iload 67
      // 1314: sipush 9952
      // 1317: ldc2_w 6717656526040603146
      // 131a: lload 3
      // 131b: lxor
      // 131c: invokedynamic c (IJ)I bsm=me/rerere/matrix/_/rj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1321: if_icmpge 136e
      // 1324: sipush 23053
      // 1327: ldc2_w 3674479963031111562
      // 132a: lload 3
      // 132b: lxor
      // 132c: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1331: invokestatic org/bukkit/Bukkit.getWorld (Ljava/lang/String;)Lorg/bukkit/World;
      // 1334: aload 1
      // 1335: checkcast org/bukkit/entity/Player
      // 1338: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 133d: getstatic org/bukkit/entity/EntityType.ZOMBIE Lorg/bukkit/entity/EntityType;
      // 1340: invokeinterface org/bukkit/World.spawnEntity (Lorg/bukkit/Location;Lorg/bukkit/entity/EntityType;)Lorg/bukkit/entity/Entity; 3
      // 1345: checkcast org/bukkit/entity/LivingEntity
      // 1348: astore 68
      // 134a: aload 68
      // 134c: bipush 0
      // 134d: invokeinterface org/bukkit/entity/LivingEntity.setCollidable (Z)V 2
      // 1352: aload 68
      // 1354: bipush 0
      // 1355: invokeinterface org/bukkit/entity/LivingEntity.setAI (Z)V 2
      // 135a: iinc 67 1
      // 135d: iload 66
      // 135f: ifne 1381
      // 1362: iload 66
      // 1364: ifeq 1312
      // 1367: goto 136e
      // 136a: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 136d: athrow
      // 136e: aload 1
      // 136f: sipush 6895
      // 1372: ldc2_w 3794371297233651520
      // 1375: lload 3
      // 1376: lxor
      // 1377: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137c: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 1381: aload 2
      // 1382: bipush 1
      // 1383: aaload
      // 1384: sipush 16653
      // 1387: ldc2_w 6748699396545617101
      // 138a: lload 3
      // 138b: lxor
      // 138c: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1391: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1394: iload 66
      // 1396: ifne 1435
      // 1399: ifeq 1416
      // 139c: goto 13a3
      // 139f: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13a2: athrow
      // 13a3: getstatic me/rerere/matrix/_/rj.fd_6g_1667 Lorg/bukkit/scheduler/BukkitTask;
      // 13a6: iload 66
      // 13a8: ifne 13fa
      // 13ab: goto 13b2
      // 13ae: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13b1: athrow
      // 13b2: ifnonnull 13f0
      // 13b5: goto 13bc
      // 13b8: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13bb: athrow
      // 13bc: aload 1
      // 13bd: sipush 1883
      // 13c0: ldc2_w 1057132203054455468
      // 13c3: lload 3
      // 13c4: lxor
      // 13c5: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13ca: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 13cf: invokestatic org/bukkit/Bukkit.getScheduler ()Lorg/bukkit/scheduler/BukkitScheduler;
      // 13d2: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 13d5: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/rerere/matrix/_/rj.m_6_3423 ()V, ()V ]
      // 13da: lconst_0
      // 13db: lconst_1
      // 13dc: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTaskTimer (Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;JJ)Lorg/bukkit/scheduler/BukkitTask; 7
      // 13e1: putstatic me/rerere/matrix/_/rj.fd_6g_1667 Lorg/bukkit/scheduler/BukkitTask;
      // 13e4: iload 66
      // 13e6: ifeq 1416
      // 13e9: goto 13f0
      // 13ec: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13ef: athrow
      // 13f0: getstatic me/rerere/matrix/_/rj.fd_6g_1667 Lorg/bukkit/scheduler/BukkitTask;
      // 13f3: goto 13fa
      // 13f6: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13f9: athrow
      // 13fa: invokeinterface org/bukkit/scheduler/BukkitTask.cancel ()V 1
      // 13ff: aconst_null
      // 1400: putstatic me/rerere/matrix/_/rj.fd_6g_1667 Lorg/bukkit/scheduler/BukkitTask;
      // 1403: aload 1
      // 1404: sipush 32434
      // 1407: ldc2_w 5073050988346483536
      // 140a: lload 3
      // 140b: lxor
      // 140c: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1411: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 1416: aload 2
      // 1417: bipush 1
      // 1418: aaload
      // 1419: iload 66
      // 141b: ifne 1442
      // 141e: sipush 15701
      // 1421: ldc2_w 310322526653276327
      // 1424: lload 3
      // 1425: lxor
      // 1426: invokedynamic f (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 142e: goto 1435
      // 1431: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1434: athrow
      // 1435: ifeq 14d5
      // 1438: aload 2
      // 1439: bipush 2
      // 143a: aaload
      // 143b: goto 1442
      // 143e: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1441: athrow
      // 1442: astore 67
      // 1444: aload 67
      // 1446: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 1449: astore 68
      // 144b: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 144e: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 1451: aload 68
      // 1453: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 1458: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 145b: astore 69
      // 145d: aload 69
      // 145f: iload 66
      // 1461: ifne 1470
      // 1464: ifnull 14d5
      // 1467: goto 146e
      // 146a: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 146d: athrow
      // 146e: aload 69
      // 1470: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 1473: aload 69
      // 1475: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 1478: bipush 0
      // 1479: anewarray 427
      // 147c: invokevirtual me/rerere/matrix/_/xe.m_0_R1 ([Ljava/lang/Object;)Z
      // 147f: iload 66
      // 1481: ifne 148f
      // 1484: ifne 1492
      // 1487: goto 148e
      // 148a: invokestatic me/rerere/matrix/_/rj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 148d: athrow
      // 148e: bipush 1
      // 148f: goto 1493
      // 1492: bipush 0
      // 1493: bipush 1
      // 1494: anewarray 427
      // 1497: dup_x1
      // 1498: swap
      // 1499: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 149c: bipush 0
      // 149d: swap
      // 149e: aastore
      // 149f: invokevirtual me/rerere/matrix/_/xe.m_5_R1 ([Ljava/lang/Object;)V
      // 14a2: aload 1
      // 14a3: aload 69
      // 14a5: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 14a8: bipush 0
      // 14a9: anewarray 427
      // 14ac: invokevirtual me/rerere/matrix/_/xe.m_0_R1 ([Ljava/lang/Object;)Z
      // 14af: lload 29
      // 14b1: aload 67
      // 14b3: bipush 3
      // 14b4: anewarray 427
      // 14b7: dup_x1
      // 14b8: swap
      // 14b9: bipush 2
      // 14ba: swap
      // 14bb: aastore
      // 14bc: dup_x2
      // 14bd: dup_x2
      // 14be: pop
      // 14bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c2: bipush 1
      // 14c3: swap
      // 14c4: aastore
      // 14c5: dup_x1
      // 14c6: swap
      // 14c7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 14ca: bipush 0
      // 14cb: swap
      // 14cc: aastore
      // 14cd: invokestatic me/rerere/matrix/_/rj.m_6f_3446 ([Ljava/lang/Object;)Ljava/lang/String;
      // 14d0: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 14d5: return
      // try (139 -> 145): 146 me/rerere/matrix/_/ls
      // try (144 -> 151): 152 me/rerere/matrix/_/ls
      // try (148 -> 155): 156 me/rerere/matrix/_/ls
      // try (161 -> 186): 186 me/rerere/matrix/_/ls
      // try (208 -> 231): 232 me/rerere/matrix/_/ls
      // try (229 -> 240): 241 me/rerere/matrix/_/ls
      // try (243 -> 249): 250 me/rerere/matrix/_/ls
      // try (245 -> 253): 254 me/rerere/matrix/_/ls
      // try (256 -> 266): 267 me/rerere/matrix/_/ls
      // try (269 -> 272): 273 me/rerere/matrix/_/ls
      // try (271 -> 278): 279 me/rerere/matrix/_/ls
      // try (275 -> 282): 283 me/rerere/matrix/_/ls
      // try (288 -> 313): 313 me/rerere/matrix/_/ls
      // try (361 -> 364): 365 me/rerere/matrix/_/ls
      // try (363 -> 370): 371 me/rerere/matrix/_/ls
      // try (367 -> 374): 375 me/rerere/matrix/_/ls
      // try (380 -> 405): 405 me/rerere/matrix/_/ls
      // try (455 -> 458): 459 me/rerere/matrix/_/ls
      // try (474 -> 482): 483 me/rerere/matrix/_/ls
      // try (494 -> 497): 498 me/rerere/matrix/_/ls
      // try (503 -> 507): 508 me/rerere/matrix/_/ls
      // try (505 -> 513): 514 me/rerere/matrix/_/ls
      // try (510 -> 520): 521 me/rerere/matrix/_/ls
      // try (516 -> 527): 527 me/rerere/matrix/_/ls
      // try (548 -> 592): 593 me/rerere/matrix/_/ls
      // try (626 -> 629): 630 me/rerere/matrix/_/ls
      // try (628 -> 635): 636 me/rerere/matrix/_/ls
      // try (632 -> 639): 640 me/rerere/matrix/_/ls
      // try (675 -> 678): 679 me/rerere/matrix/_/ls
      // try (677 -> 684): 685 me/rerere/matrix/_/ls
      // try (681 -> 688): 689 me/rerere/matrix/_/ls
      // try (724 -> 727): 728 me/rerere/matrix/_/ls
      // try (726 -> 733): 734 me/rerere/matrix/_/ls
      // try (730 -> 739): 740 me/rerere/matrix/_/ls
      // try (745 -> 782): 783 me/rerere/matrix/_/ls
      // try (834 -> 837): 838 me/rerere/matrix/_/ls
      // try (836 -> 843): 844 me/rerere/matrix/_/ls
      // try (840 -> 849): 850 me/rerere/matrix/_/ls
      // try (855 -> 892): 893 me/rerere/matrix/_/ls
      // try (944 -> 947): 948 me/rerere/matrix/_/ls
      // try (946 -> 953): 954 me/rerere/matrix/_/ls
      // try (950 -> 957): 958 me/rerere/matrix/_/ls
      // try (993 -> 996): 997 me/rerere/matrix/_/ls
      // try (995 -> 1006): 1007 me/rerere/matrix/_/ls
      // try (1018 -> 1021): 1022 me/rerere/matrix/_/ls
      // try (1020 -> 1040): 1041 me/rerere/matrix/_/ls
      // try (1052 -> 1055): 1056 me/rerere/matrix/_/ls
      // try (1054 -> 1064): 1065 me/rerere/matrix/_/ls
      // try (1076 -> 1079): 1080 me/rerere/matrix/_/ls
      // try (1078 -> 1085): 1086 me/rerere/matrix/_/ls
      // try (1082 -> 1089): 1090 me/rerere/matrix/_/ls
      // try (1125 -> 1128): 1129 me/rerere/matrix/_/ls
      // try (1127 -> 1134): 1135 me/rerere/matrix/_/ls
      // try (1131 -> 1138): 1139 me/rerere/matrix/_/ls
      // try (1174 -> 1177): 1178 me/rerere/matrix/_/ls
      // try (1225 -> 1228): 1229 me/rerere/matrix/_/ls
      // try (1267 -> 1270): 1271 me/rerere/matrix/_/ls
      // try (1306 -> 1309): 1310 me/rerere/matrix/_/ls
      // try (1308 -> 1315): 1316 me/rerere/matrix/_/ls
      // try (1312 -> 1319): 1320 me/rerere/matrix/_/ls
      // try (1355 -> 1358): 1359 me/rerere/matrix/_/ls
      // try (1374 -> 1380): 1381 me/rerere/matrix/_/ls
      // try (1377 -> 1384): 1385 me/rerere/matrix/_/ls
      // try (1408 -> 1411): 1412 me/rerere/matrix/_/ls
      // try (1470 -> 1473): 1474 me/rerere/matrix/_/ls
      // try (1521 -> 1524): 1525 me/rerere/matrix/_/ls
      // try (1523 -> 1530): 1531 me/rerere/matrix/_/ls
      // try (1527 -> 1534): 1535 me/rerere/matrix/_/ls
      // try (1577 -> 1580): 1581 me/rerere/matrix/_/ls
      // try (1579 -> 1586): 1587 me/rerere/matrix/_/ls
      // try (1583 -> 1592): 1593 me/rerere/matrix/_/ls
      // try (1589 -> 1616): 1616 me/rerere/matrix/_/ls
      // try (1625 -> 1629): 1630 me/rerere/matrix/_/ls
      // try (1661 -> 1669): 1670 me/rerere/matrix/_/ls
      // try (1730 -> 1733): 1734 me/rerere/matrix/_/ls
      // try (1752 -> 1780): 1781 me/rerere/matrix/_/ls
      // try (1799 -> 1802): 1803 me/rerere/matrix/_/ls
      // try (1801 -> 1821): 1822 me/rerere/matrix/_/ls
      // try (1833 -> 1836): 1837 me/rerere/matrix/_/ls
      // try (1835 -> 1842): 1843 me/rerere/matrix/_/ls
      // try (1839 -> 1848): 1849 me/rerere/matrix/_/ls
      // try (1845 -> 1877): 1878 me/rerere/matrix/_/ls
      // try (1851 -> 1881): 1882 me/rerere/matrix/_/ls
      // try (1924 -> 1927): 1928 me/rerere/matrix/_/ls
      // try (1937 -> 1943): 1944 me/rerere/matrix/_/ls
      // try (1982 -> 1985): 1986 me/rerere/matrix/_/ls
      // try (1984 -> 1991): 1992 me/rerere/matrix/_/ls
      // try (1988 -> 1995): 1996 me/rerere/matrix/_/ls
      // try (2040 -> 2043): 2044 me/rerere/matrix/_/ls
      // try (2042 -> 2049): 2050 me/rerere/matrix/_/ls
      // try (2046 -> 2053): 2054 me/rerere/matrix/_/ls
      // try (2096 -> 2099): 2100 me/rerere/matrix/_/ls
      // try (2098 -> 2105): 2106 me/rerere/matrix/_/ls
      // try (2102 -> 2109): 2110 me/rerere/matrix/_/ls
      // try (2152 -> 2155): 2156 me/rerere/matrix/_/ls
      // try (2154 -> 2161): 2162 me/rerere/matrix/_/ls
      // try (2158 -> 2165): 2166 me/rerere/matrix/_/ls
      // try (2210 -> 2213): 2214 me/rerere/matrix/_/ls
      // try (2212 -> 2219): 2220 me/rerere/matrix/_/ls
      // try (2216 -> 2223): 2224 me/rerere/matrix/_/ls
      // try (2266 -> 2269): 2270 me/rerere/matrix/_/ls
      // try (2301 -> 2304): 2305 me/rerere/matrix/_/ls
      // try (2329 -> 2340): 2341 me/rerere/matrix/_/ls
      // try (2359 -> 2362): 2363 me/rerere/matrix/_/ls
      // try (2361 -> 2368): 2369 me/rerere/matrix/_/ls
      // try (2365 -> 2372): 2373 me/rerere/matrix/_/ls
      // try (2371 -> 2391): 2392 me/rerere/matrix/_/ls
      // try (2375 -> 2395): 2396 me/rerere/matrix/_/ls
      // try (2408 -> 2419): 2420 me/rerere/matrix/_/ls
      // try (2422 -> 2426): 2427 me/rerere/matrix/_/ls
      // try (2439 -> 2443): 2444 me/rerere/matrix/_/ls
      // try (2447 -> 2456): 2457 me/rerere/matrix/_/ls
   }

   public rj() {
      long var1 = a ^ 102106269819021L;
      super(a(27965, 7429526360282167618L ^ var1), "", a(24455, 1605990845762063293L ^ var1), a(31080, 3972704418941857120L ^ var1));
      this._/* $VF was: 6 */(new Object[]{true});
   }

   public List m_6_3439(Object[] var1) {
      long var2 = a ^ 78821153467601L;
      String[] var10000 = new String[b(14428, 1540293871442493728L ^ var2)];
      var10000[0] = a(7734, 7257172900801136221L ^ var2);
      var10000[1] = a(14625, 864468958492254554L ^ var2);
      var10000[2] = a(15587, 2491139233506649330L ^ var2);
      var10000[3] = a(18368, 3984088653006544800L ^ var2);
      var10000[4] = a(27146, 4633508445880398462L ^ var2);
      var10000[5] = a(27246, 3040328097806856742L ^ var2);
      var10000[b(16153, 3459543784716437088L ^ var2)] = a(24346, 2297156368848389957L ^ var2);
      var10000[b(8034, 3681674890520700437L ^ var2)] = a(1231, 386210729291767019L ^ var2);
      var10000[b(27110, 7965968532546343058L ^ var2)] = a(18295, 487412425176817421L ^ var2);
      var10000[b(13311, 6914269832421771905L ^ var2)] = a(30424, 8103366041515077295L ^ var2);
      var10000[b(10910, 8716496728092054497L ^ var2)] = a(16352, 6347088064903145375L ^ var2);
      var10000[b(28256, 7066188914122020625L ^ var2)] = a(641, 624245996057483967L ^ var2);
      var10000[b(21850, 3600539668702686249L ^ var2)] = a(3421, 1532707610387731736L ^ var2);
      var10000[b(24597, 6357559070801353073L ^ var2)] = a(2925, 5604461903229539121L ^ var2);
      var10000[b(23274, 6830548528126124959L ^ var2)] = a(9818, 5031157725459250714L ^ var2);
      var10000[b(20637, 8588095687412509178L ^ var2)] = a(1752, 5024189246207647481L ^ var2);
      var10000[b(11602, 9178808305222685743L ^ var2)] = a(32313, 1190177016528250456L ^ var2);
      var10000[b(30879, 487156829732553193L ^ var2)] = a(10715, 9186149629207048618L ^ var2);
      var10000[b(10848, 6243757450421375747L ^ var2)] = a(22738, 4499586648545656980L ^ var2);
      var10000[b(466, 9071123972811503776L ^ var2)] = a(27508, 6062281138871841606L ^ var2);
      return Arrays.asList(var10000);
   }

   public static void m_6_3457(String var0) {
      fd_6y_1670 = var0;
   }

   public static String m_1_3458() {
      return fd_6y_1670;
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30623;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/rj", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/rj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5791;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/rj", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/rj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24173;
      if (i[var3] == null) {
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
         long var5 = h[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/rj", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         i[var3] = var15;
      }

      return i[var3];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/rj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
