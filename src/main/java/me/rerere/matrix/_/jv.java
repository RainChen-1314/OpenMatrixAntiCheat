package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_1j_99;
import me.rerere.matrix.C__.C_4d_219;
import me.rerere.matrix.C__.C_6m_293;
import me.rerere.matrix.api.HackType;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntries;
import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntriesKt;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.World;

public enum jv {
   chunkSize,
   count,
   margin,
   size,
   depth,
   capacity,
   priority,
   color,
   scale,
   health,
   delay,
   length,
   damage,
   radius,
   angle;

   @NotNull
   public static final C_1j_99 yaw;
   @NotNull
   private final String fd_8_1447;
   private int fd_6g_1448;
   @Nullable
   private C_6m_293 fd_4_1449;
   private int fd_6_1450;
   @Nullable
   private Set fd_7_1451;
   private int fd_2_1452;
   @NotNull
   private String fd_6y_1454;
   @NotNull
   private static final List fd_9_1455;
   private boolean fd_6C_1456;
   private int fd_0_1457;
   @NotNull
   private Map fd_5_1459;
   private static final long a = aq.a(6129663879493115326L, 3880802101383038338L, MethodHandles.lookup().lookupClass()).a(211600010401115L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public final void m_6_2948(@Nullable C_6m_293 var1) {
      this.fd_4_1449 = var1;
   }

   public final int m_2_R0(Object[] var1) {
      return this.fd_6_1450;
   }

   @NotNull
   public final HackType m_h_R0() {
      long var1 = a ^ 38302136027118L;
      Iterable var3 = (Iterable)C_4d_219.fd_6_835;
      boolean var4 = false;
      Iterator var5 = var3.iterator();

      Object var10000;
      while (true) {
         if (var5.hasNext()) {
            Object var6 = var5.next();
            HackType var7 = (HackType)var6;
            boolean var8 = false;
            if (!StringsKt.equals(var7.name(), this.fd_6y_1454, true)) {
               continue;
            }

            var10000 = (HackType)var6;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = var10000;
      if (var10000 == null) {
         throw new IllegalStateException(a(25211, 8282052160151060084L ^ var1).toString());
      } else {
         return var10000;
      }
   }

   public final void m_4_R0(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.fd_0_1457 = var2;
   }

   public final void m_6_2956(@NotNull String var1) {
      this.fd_6y_1454 = var1;
   }

   @NotNull
   public static EnumEntries m_6_R1(Object[] var0) {
      return fd_1_1453;
   }

   public final void m_0_R0(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.fd_6_1450 = var2;
   }

   public final void h(boolean var1) {
      this.fd_6C_1456 = var1;
   }

   @Nullable
   public final C_6m_293 m_6_R2(Object[] var1) {
      return this.fd_4_1449;
   }

   public final void m_6_2967(@NotNull Map var1) {
      this.fd_5_1459 = var1;
   }

   public final boolean m_h_R1() {
      if (hi.fd_6l_1393 && va.h() < hi.fd_6C_1383 && fd_9_1455.contains(this)) {
         return false;
      } else {
         return this.fd_6_1450 < this.fd_6_1450 ? false : this.fd_6C_1456;
      }
   }

   @Nullable
   public static final jv h(@Nullable String var0) {
      long var1 = a ^ 1425855634574L;
      long var3 = var1 ^ 95411006239413L;
      return yaw.m_6_896(var3, var0);
   }

   public final int m_0_R1(Object[] var1) {
      return this.fd_2_1452;
   }

   public final void m_2_R1(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.fd_6g_1448 = var2;
   }

   public final void m_6_2968(@Nullable Set var1) {
      this.fd_7_1451 = var1;
   }

   @NotNull
   public final Map m_6_R3(Object[] var1) {
      return this.fd_5_1459;
   }

   @Nullable
   public final Set m_6_R4(Object[] var1) {
      return this.fd_7_1451;
   }

   public final boolean h(@NotNull World var1) {
      if (this.fd_7_1451 == null) {
         return true;
      }

      boolean var10000;
      if (this.fd_7_1451 != null) {
         Set var2 = this.fd_7_1451;
         boolean var3 = false;
         var10000 = !var2.contains(var1.getName());
      } else {
         var10000 = false;
      }

      return var10000;
   }

   public final void m_6_R5(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.fd_2_1452 = var2;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 49238087462148L;
      long var22 = var20 ^ 88797847833976L;
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[46];
      int var16 = 0;
      String var15 = "aÿ<N\u0099©\rþ´i\u0095HlÏ¡\"\u0010ºÜ\u009c\u009e{ÞÊ\u0017\u000bb8ûBÇ«_p\tøP\u008e \t¦ùªÁ@¹\u0086}[Ùíf®ªÔâÓQ\u0082 \u008dú\u0096ß3\t\"\u0095\u00061\u008aç\u0089±\u008eÿ\u008e\u009d\">ðû\u0090\\\u001d\u0013\u0016øÌ9ú¯Î\u0096Jò'wr\u009f4>(¤/Ö&\\e³Ì\u00142\u0092²J-#\u001bã\u001báìëÔéß\u0095\u008féå8 mÝå\u001a2\u0095£UX°~Þº\u0018LÔ\u001b6#ufÐ\u0086ôY²ºæD\u0001 ÷\u0004»\"·\u009c9\u00103\u0087á\u0011\u0080\u000f5\u000b\u009d¤\b\u008aE \u0080LpOä^¤¨íK5Of\u001eû\u0083\u0097%GCf\u009fÍIJÁ^µØû\u00107v\u0004g:\u0005¯¿ñ\f=ð\u001fâ\u009c\u008cÊ\u0006W¥\u009aqy\u009d\u0007ãtÄ^ñ¥dTæ\u008fQ\u009bTpù»¦\u0081Qô\u0011YÙÎG\u0014¹+í\u0083¦\\É¦â¶%à^çÌüªµþ÷~IôÿRiÖ<Ø½¹*\u008a ÁÉ\\ð¥À\u0094\u0088£^\u0096!6Ã\u0092×\u0091åOËÝ\u0017\u001cíúê\u008c\u0019lõ|*\u0010|\u0019÷\u0002æ\u0098BcNìaù$`¡\u0007\u0080\u008b0·øô¼$í·\u008fË1u\u008a\u0091&¡ð<1í\u0001·Úâ$#ç£ÛJ\u0091ÝÛ,zÎ0ÿnì-Ù{ÝÂÅ*úD¯èW§½ä\u009f¦'\u0006c£p?·KW÷rÅ\u0002\n©x\u008e\u0016n*ÃA\u0088°\tÛ\u000b>£Âî´Pmù\u0010,\u0003j«Ó\u0017½àíV¿åØÿG\u0084\u0080[C¾RÙkM¢3\u001e9\u0080£\u0086\u009d\u008bç(CÇU`rw\r\u0015\u0091ýÖ\u0015¦¢\u001b[MÒ3Qõý¤\u0005L~\u0097XÔ\u000b\u001cëÛ!:´\u0001t;â\u0010\u0017%IEã`Q\u00049èÎ\u0083\u008dÿKö\u0018\u0004\\>,\u001a°m;²\u0019\tWêÁÆ¿J\u0090\u0006ÏÑÛm\u009cXÿò\u000b'\u009eÔO©É\u000f©8ÓÅÄL2®úí+Ád\u0013\u00adJ=ÞHã\u008b\u0087ÙÙbA\u0089\füªð°ë\u0085\u0018Ìáý\u0098\u009a\u0012±væqãpd^;\u0095(\u009ckX¿¤\u000eEº\u0018#Úûìi¬b©'Í\u0086ú¶Xô\u0014Å X w=|?\u0095>Z9ª\u0003\u001c\u0006\u0001¡\u0082\u0018Cæk\u0018\nÑN\u0099\u0097s¶`Ö\u0004°T\u0092\"\u0014þ\u008b\u0080x\u0099\"¶R\u0002d\u0015\u001a\u0090\u000b\u001f\u0012\bN\u008cEÄÁ÷\u009d/HqØ~ôbL\u001b\u0096¡\u009cì·=þ\u0006CãHú\u0001îEù\u0099\u00ad^ª\u0080Ç³+_y\u0089R°\u000eL·l2\r\b\u0003\u00885\t\"\u0088ú\u0089®×îSµÐ\u000fWægÙ\r)tr÷³L¤h\u0085]\u0080\"\u0090-\u008dº*\u009ee;¨\u0097\u0083Ì Òº\u0006²íÂ\u008eÛp\u0018ùz¤Ký\u0081\u0091\u0095¹¸IM\u0010\u0011\u008a\u0002F\u0082ßÇ^$\u008a±û`Ñ\u0006Ì\u0001T-Ç\u00951\u00119à\u009d¬\u0084ow\u0006éy\u0010Ø\u0010¼êLñ¹xQq\u0011RNvTÎk¼\u0018\u007f,\u008aZ<\u0002\u001a\u001a$¾²\u0087zU«\u0094»¡m2<\u008d4\u0015\u0010ÿ\u0000Ì²w\u001f\u0004\u0096ÙZY\u0016\u009e\u009dÊ»\u0010lÇwFÌD\u0081eõaÊo\u001b\u0095Þ\u0084\u0010ò{ÆO ÒKùEVn\u0085o8\u0080Eh\u0089\u0007m@ØÄÂ*¾\u0012ÈLyôÛ\u001fgy,nñ£x«¸£(S\u009d\u0012°\f\u0007©\"sÁÒã'\u0005ì \u001cÔyã\u0094pé/ìN\u008f´©SÈ\u000bmÆTØð\u0017E\u0004\u0017\u0086%\u0084Ö\u008b¤Vdæ×Û\\\u0081~{`Z\u008c\u008f\u0018½nü\u0083\u000fÂu\u0001>\f\u0017â\u0011#´\u0019\u0010.v=å¹a\u009cJ\\ð:cG¤Þ×x\u009cu\u0083Ð]\u0083\u001bO«Ý:7«\u0091Ä{\u0019eûú}¼E\u001bd\\\u009c¯.à`*æ~\u008dÞ\u009dx+¥\u0017¯\u0006a)gü:\u0089\u001dE°ÒÛâ\fÑßªÞX}\u008b£<Ü2ò>ì>XÎ)nRô²Ôçyê\u0099\u009a\u0017P\u0010\u0019þâMôÌé-\u0082Ûÿ¤\u009eúÅ^;ñO¨\u008cì¾øÄ\u007f\"\u0007I\u007f[\u0003{ ÓÛý\u0019ß\"ñÌÕ^\u009b9\u0087\u009a'Ï\u001d ´ïæ\u0012|+d´\b?\u007f=)\u0002hð8à1\u0093\u0019Ù·Õ>d8nÑC\u0015\u009f§'Z\"`¿lÅ8ò\u0091ä¿Ü6sc\t\",\u008a\u0013¬j 0\t¾#\u0093¸ÞÅÁKÌ+Ñ¨ò_>vò>ùR|Zì\u00818©Ò¢\u009eí÷a\u0099\u0019»Þ\u00880¾T\u0098\u0087\u0087R·¼PH&¤Z]¢\fZK\u0015\u0085¬<pzÄSt\u00adüo \u001fð³t®×¡,B¸\u001bBw¡\u0082{\u001cò\u0004Ã\u0015Ïw\u00173\t¿§Û\u0094P²À¼-é±Q/ÔtcD²\u0014\u0089£þà\u008c\u0090\u009e÷²\u0011¤\u0016iÙ\u0099Þ\u0016\u008e\u0007'iUÖÕò\u0011\u001e\u009e&Ø~\u009eXÒ\f\u009a¾§¯ºJÐ\u001dÀ\u0005Æ\u009b\u0015vFhµLÍ\u00adÎì)\u0010Xl'\u000eÓO\u000bÔ²§@|²¦Ð«a\u009aû\u00955~\u0015øGç\u008cmh<\u0090¨,\u0016)Û3\u0097uØO´8\u008e{0\u00ad\t21\u0005¹×ºy2\u001cº\u001aµï¢YøÄ\"æ¯#÷¥úòbnÍsÃ÷ÄÜwFÊ!\u0082\u0087`Ø\u0010\tqµ\u009f=ÏÛ\u0084\u008c·Û\u0011\u0084\u0006nÛ\u0010\u000e\"{\u0013ö\u008chOsk\u001eÃR´_×\u0010©L:3^KüJU\" x\u0002\u008e\u009dü\u0010\u0006\u009e\u00ad#ÌÜ\u0017$\u008ev\u0004ª&H½\u009f\u0010Øé\u009cÌ'ºz(\u0085QE527-zX»\u0087ýÂÂÉWõ\u008b\u001fÙ©Z\u001bí\u0017£»êõÚÏ#\u008b+0¶©\u0080p\u0094;\u0096$\u0083!\n^9ü\t\u0081Q?Ô]ûyñ®R¥\u008fPþÉ1\u0082÷ù@\n.¶\u009c\"«lywÇø:uäe~\u008cë3`ì¼¤\u0016ÓïÌ\u0018n3}û#T8\u0012Ï0ý\u0010ØKè50D«Û§UÉ¨\u0010È\u001a1ÿ\b¯ø\u009d\u009cvi'\u0083Ã÷\u000bp\u008f<\u0010ouý]vDT\u0093\u0097FÂ° \rÓ])¨Ùî;JÔ\u009b\u009cç1Òÿ¹L¨\u0015$¯\ti-?\u0086¢½¥·Í)=>¤ ú\u0000A\u008f'ÑÑs\u001a<=C\u0098dw>ysÓh\bÁ\u0091o3´ëk$op!H\u0097T\u0097¹,»)H\u0094#æÖC\u0089\u0099\u007fs\u008aZe¤\u0017\"¾\u0093åp\u009fµ£P^#Í\u0010MØlÅ\u0080Üuù\u008bé\u000e=t¯vâÌ5V \rà\u0017V4¦\u0099°X]\u001d\u0098\u007f\u001c²\u0017d\u0012JÏ½¨ÃA\u0016·é¼òá\u008bA\u0001ü\u0098®Ã\u001d\u0080Â\u009b\u009fvU\u001féõíÌB\u0092\f6\u000f1\u0011äL@ã\u0089\u0083LK\u0094«\u0004ú£3Á,\u0098\u0018ÆÝã\u0080hn\u001eí%? lÑH¨\u0099\u0017O Ò{\u000e\u0083¨&^\\ZBýg\u0091Ù%uü\u0090#Àü\u0087\u009e8\u0088ÿ\u008f\u0002D|1\u0007RË¿4ûx~¶<J<\u0093\t`Õ\u0002,5)¼\u0091\u001dNÆÔÃ\"CÃbc(.J\u0085)óÍ?C\u0092\u008byú±ç©ý\u0005+\tI§ñ/\u0006ç)\\u¥\u0087Ë¸x¶¿Î½Ï8ÄóEÙú?£°\u0091ßÑdú\u0097=P£Vwß¸>¯ïùéjdåèÃõÙ\u0013ð@è)FÈù¤ÐjDÐa\u001b\u00878DVI4x/\u0015Ç\u0018`¼Û®>¢Y[] ÌÚo²M3¬áµI\u0092Â\u0083\u0092\u0010¶nQÂ\u007f\u00107Büåöiñ0º\u001dp9QUÃ4\u0004fÑ\u0088Ì6§,\u000fÍ{\u0099\u0013»\u0012\u0090ï&OO5vÒ:\"v¹\u0098)¿\u000fsÇ}#¢\u0085!\u0097$z\u001dg\u0006¨Ï!\u0013Ô|x\u008c¦\u009eÈ\u000bÎ\"Èm§¶·\u009etU\u0094Þ½\t\u008dwñ\u008e¾I¦'\u0085i5XbÞmºl\u0082£*¾[2\u0094èÑ\u0001_\u008a^º\u00882\u0082\u0096·\u009e\u0010\u0003Cî\u0011\u0094\u0084%d\u0096C^´\u0094\u0088â\u0004\u0010Ï\u0094Z»²Ì\rP\u000b\u0005\u0002I½'lø";
      int var17 = "aÿ<N\u0099©\rþ´i\u0095HlÏ¡\"\u0010ºÜ\u009c\u009e{ÞÊ\u0017\u000bb8ûBÇ«_p\tøP\u008e \t¦ùªÁ@¹\u0086}[Ùíf®ªÔâÓQ\u0082 \u008dú\u0096ß3\t\"\u0095\u00061\u008aç\u0089±\u008eÿ\u008e\u009d\">ðû\u0090\\\u001d\u0013\u0016øÌ9ú¯Î\u0096Jò'wr\u009f4>(¤/Ö&\\e³Ì\u00142\u0092²J-#\u001bã\u001báìëÔéß\u0095\u008féå8 mÝå\u001a2\u0095£UX°~Þº\u0018LÔ\u001b6#ufÐ\u0086ôY²ºæD\u0001 ÷\u0004»\"·\u009c9\u00103\u0087á\u0011\u0080\u000f5\u000b\u009d¤\b\u008aE \u0080LpOä^¤¨íK5Of\u001eû\u0083\u0097%GCf\u009fÍIJÁ^µØû\u00107v\u0004g:\u0005¯¿ñ\f=ð\u001fâ\u009c\u008cÊ\u0006W¥\u009aqy\u009d\u0007ãtÄ^ñ¥dTæ\u008fQ\u009bTpù»¦\u0081Qô\u0011YÙÎG\u0014¹+í\u0083¦\\É¦â¶%à^çÌüªµþ÷~IôÿRiÖ<Ø½¹*\u008a ÁÉ\\ð¥À\u0094\u0088£^\u0096!6Ã\u0092×\u0091åOËÝ\u0017\u001cíúê\u008c\u0019lõ|*\u0010|\u0019÷\u0002æ\u0098BcNìaù$`¡\u0007\u0080\u008b0·øô¼$í·\u008fË1u\u008a\u0091&¡ð<1í\u0001·Úâ$#ç£ÛJ\u0091ÝÛ,zÎ0ÿnì-Ù{ÝÂÅ*úD¯èW§½ä\u009f¦'\u0006c£p?·KW÷rÅ\u0002\n©x\u008e\u0016n*ÃA\u0088°\tÛ\u000b>£Âî´Pmù\u0010,\u0003j«Ó\u0017½àíV¿åØÿG\u0084\u0080[C¾RÙkM¢3\u001e9\u0080£\u0086\u009d\u008bç(CÇU`rw\r\u0015\u0091ýÖ\u0015¦¢\u001b[MÒ3Qõý¤\u0005L~\u0097XÔ\u000b\u001cëÛ!:´\u0001t;â\u0010\u0017%IEã`Q\u00049èÎ\u0083\u008dÿKö\u0018\u0004\\>,\u001a°m;²\u0019\tWêÁÆ¿J\u0090\u0006ÏÑÛm\u009cXÿò\u000b'\u009eÔO©É\u000f©8ÓÅÄL2®úí+Ád\u0013\u00adJ=ÞHã\u008b\u0087ÙÙbA\u0089\füªð°ë\u0085\u0018Ìáý\u0098\u009a\u0012±væqãpd^;\u0095(\u009ckX¿¤\u000eEº\u0018#Úûìi¬b©'Í\u0086ú¶Xô\u0014Å X w=|?\u0095>Z9ª\u0003\u001c\u0006\u0001¡\u0082\u0018Cæk\u0018\nÑN\u0099\u0097s¶`Ö\u0004°T\u0092\"\u0014þ\u008b\u0080x\u0099\"¶R\u0002d\u0015\u001a\u0090\u000b\u001f\u0012\bN\u008cEÄÁ÷\u009d/HqØ~ôbL\u001b\u0096¡\u009cì·=þ\u0006CãHú\u0001îEù\u0099\u00ad^ª\u0080Ç³+_y\u0089R°\u000eL·l2\r\b\u0003\u00885\t\"\u0088ú\u0089®×îSµÐ\u000fWægÙ\r)tr÷³L¤h\u0085]\u0080\"\u0090-\u008dº*\u009ee;¨\u0097\u0083Ì Òº\u0006²íÂ\u008eÛp\u0018ùz¤Ký\u0081\u0091\u0095¹¸IM\u0010\u0011\u008a\u0002F\u0082ßÇ^$\u008a±û`Ñ\u0006Ì\u0001T-Ç\u00951\u00119à\u009d¬\u0084ow\u0006éy\u0010Ø\u0010¼êLñ¹xQq\u0011RNvTÎk¼\u0018\u007f,\u008aZ<\u0002\u001a\u001a$¾²\u0087zU«\u0094»¡m2<\u008d4\u0015\u0010ÿ\u0000Ì²w\u001f\u0004\u0096ÙZY\u0016\u009e\u009dÊ»\u0010lÇwFÌD\u0081eõaÊo\u001b\u0095Þ\u0084\u0010ò{ÆO ÒKùEVn\u0085o8\u0080Eh\u0089\u0007m@ØÄÂ*¾\u0012ÈLyôÛ\u001fgy,nñ£x«¸£(S\u009d\u0012°\f\u0007©\"sÁÒã'\u0005ì \u001cÔyã\u0094pé/ìN\u008f´©SÈ\u000bmÆTØð\u0017E\u0004\u0017\u0086%\u0084Ö\u008b¤Vdæ×Û\\\u0081~{`Z\u008c\u008f\u0018½nü\u0083\u000fÂu\u0001>\f\u0017â\u0011#´\u0019\u0010.v=å¹a\u009cJ\\ð:cG¤Þ×x\u009cu\u0083Ð]\u0083\u001bO«Ý:7«\u0091Ä{\u0019eûú}¼E\u001bd\\\u009c¯.à`*æ~\u008dÞ\u009dx+¥\u0017¯\u0006a)gü:\u0089\u001dE°ÒÛâ\fÑßªÞX}\u008b£<Ü2ò>ì>XÎ)nRô²Ôçyê\u0099\u009a\u0017P\u0010\u0019þâMôÌé-\u0082Ûÿ¤\u009eúÅ^;ñO¨\u008cì¾øÄ\u007f\"\u0007I\u007f[\u0003{ ÓÛý\u0019ß\"ñÌÕ^\u009b9\u0087\u009a'Ï\u001d ´ïæ\u0012|+d´\b?\u007f=)\u0002hð8à1\u0093\u0019Ù·Õ>d8nÑC\u0015\u009f§'Z\"`¿lÅ8ò\u0091ä¿Ü6sc\t\",\u008a\u0013¬j 0\t¾#\u0093¸ÞÅÁKÌ+Ñ¨ò_>vò>ùR|Zì\u00818©Ò¢\u009eí÷a\u0099\u0019»Þ\u00880¾T\u0098\u0087\u0087R·¼PH&¤Z]¢\fZK\u0015\u0085¬<pzÄSt\u00adüo \u001fð³t®×¡,B¸\u001bBw¡\u0082{\u001cò\u0004Ã\u0015Ïw\u00173\t¿§Û\u0094P²À¼-é±Q/ÔtcD²\u0014\u0089£þà\u008c\u0090\u009e÷²\u0011¤\u0016iÙ\u0099Þ\u0016\u008e\u0007'iUÖÕò\u0011\u001e\u009e&Ø~\u009eXÒ\f\u009a¾§¯ºJÐ\u001dÀ\u0005Æ\u009b\u0015vFhµLÍ\u00adÎì)\u0010Xl'\u000eÓO\u000bÔ²§@|²¦Ð«a\u009aû\u00955~\u0015øGç\u008cmh<\u0090¨,\u0016)Û3\u0097uØO´8\u008e{0\u00ad\t21\u0005¹×ºy2\u001cº\u001aµï¢YøÄ\"æ¯#÷¥úòbnÍsÃ÷ÄÜwFÊ!\u0082\u0087`Ø\u0010\tqµ\u009f=ÏÛ\u0084\u008c·Û\u0011\u0084\u0006nÛ\u0010\u000e\"{\u0013ö\u008chOsk\u001eÃR´_×\u0010©L:3^KüJU\" x\u0002\u008e\u009dü\u0010\u0006\u009e\u00ad#ÌÜ\u0017$\u008ev\u0004ª&H½\u009f\u0010Øé\u009cÌ'ºz(\u0085QE527-zX»\u0087ýÂÂÉWõ\u008b\u001fÙ©Z\u001bí\u0017£»êõÚÏ#\u008b+0¶©\u0080p\u0094;\u0096$\u0083!\n^9ü\t\u0081Q?Ô]ûyñ®R¥\u008fPþÉ1\u0082÷ù@\n.¶\u009c\"«lywÇø:uäe~\u008cë3`ì¼¤\u0016ÓïÌ\u0018n3}û#T8\u0012Ï0ý\u0010ØKè50D«Û§UÉ¨\u0010È\u001a1ÿ\b¯ø\u009d\u009cvi'\u0083Ã÷\u000bp\u008f<\u0010ouý]vDT\u0093\u0097FÂ° \rÓ])¨Ùî;JÔ\u009b\u009cç1Òÿ¹L¨\u0015$¯\ti-?\u0086¢½¥·Í)=>¤ ú\u0000A\u008f'ÑÑs\u001a<=C\u0098dw>ysÓh\bÁ\u0091o3´ëk$op!H\u0097T\u0097¹,»)H\u0094#æÖC\u0089\u0099\u007fs\u008aZe¤\u0017\"¾\u0093åp\u009fµ£P^#Í\u0010MØlÅ\u0080Üuù\u008bé\u000e=t¯vâÌ5V \rà\u0017V4¦\u0099°X]\u001d\u0098\u007f\u001c²\u0017d\u0012JÏ½¨ÃA\u0016·é¼òá\u008bA\u0001ü\u0098®Ã\u001d\u0080Â\u009b\u009fvU\u001féõíÌB\u0092\f6\u000f1\u0011äL@ã\u0089\u0083LK\u0094«\u0004ú£3Á,\u0098\u0018ÆÝã\u0080hn\u001eí%? lÑH¨\u0099\u0017O Ò{\u000e\u0083¨&^\\ZBýg\u0091Ù%uü\u0090#Àü\u0087\u009e8\u0088ÿ\u008f\u0002D|1\u0007RË¿4ûx~¶<J<\u0093\t`Õ\u0002,5)¼\u0091\u001dNÆÔÃ\"CÃbc(.J\u0085)óÍ?C\u0092\u008byú±ç©ý\u0005+\tI§ñ/\u0006ç)\\u¥\u0087Ë¸x¶¿Î½Ï8ÄóEÙú?£°\u0091ßÑdú\u0097=P£Vwß¸>¯ïùéjdåèÃõÙ\u0013ð@è)FÈù¤ÐjDÐa\u001b\u00878DVI4x/\u0015Ç\u0018`¼Û®>¢Y[] ÌÚo²M3¬áµI\u0092Â\u0083\u0092\u0010¶nQÂ\u007f\u00107Büåöiñ0º\u001dp9QUÃ4\u0004fÑ\u0088Ì6§,\u000fÍ{\u0099\u0013»\u0012\u0090ï&OO5vÒ:\"v¹\u0098)¿\u000fsÇ}#¢\u0085!\u0097$z\u001dg\u0006¨Ï!\u0013Ô|x\u008c¦\u009eÈ\u000bÎ\"Èm§¶·\u009etU\u0094Þ½\t\u008dwñ\u008e¾I¦'\u0085i5XbÞmºl\u0082£*¾[2\u0094èÑ\u0001_\u008a^º\u00882\u0082\u0096·\u009e\u0010\u0003Cî\u0011\u0094\u0084%d\u0096C^´\u0094\u0088â\u0004\u0010Ï\u0094Z»²Ì\rP\u000b\u0005\u0002I½'lø"
         .length();
      char var14 = 16;
      int var27 = -1;

      label54:
      while (true) {
         String var28 = var15.substring(++var27, var27 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var28.getBytes("ISO-8859-1"));
            String var39 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var39;
                  if ((var27 += var14) >= var17) {
                     b = var18;
                     c = new String[46];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[25];
                     int var3 = 0;
                     String var4 = "zô¢B\u001f/f$+}ºEÔÒSLíX4ëä]î8Gý`\u0088~_Ñ\th\u0017\u0089^Z©~?ì\u0083\u001bd\u0096øæx$\u0098ÒVâ\u0096\b\u0014`_\u0003T<i8\u001f^ýVC.¼%\u0013¾ºÂ~4'§P\u0098à\u009d;\u00adyNÁô;©la\u0017¸\u001a\u0019yÇ¾dm\u0005©\u0082Ð9 È*+R\u0019R\u0094\u0006\u001a\u000b\u0091.U¨ù\fÈ[ç\rïên\u007f=õ&j?Ë\u0016~p:Ä\u001bâ÷9\u00811bæ\tªa\u0012\u008báð\u000f®\u0014\u0019o\u009bú}eÌrÚÔ;VÓKF\u0082¹\u008dDv9\u007fÃ";
                     int var5 = "zô¢B\u001f/f$+}ºEÔÒSLíX4ëä]î8Gý`\u0088~_Ñ\th\u0017\u0089^Z©~?ì\u0083\u001bd\u0096øæx$\u0098ÒVâ\u0096\b\u0014`_\u0003T<i8\u001f^ýVC.¼%\u0013¾ºÂ~4'§P\u0098à\u009d;\u00adyNÁô;©la\u0017¸\u001a\u0019yÇ¾dm\u0005©\u0082Ð9 È*+R\u0019R\u0094\u0006\u001a\u000b\u0091.U¨ù\fÈ[ç\rïên\u007f=õ&j?Ë\u0016~p:Ä\u001bâ÷9\u00811bæ\tªa\u0012\u008báð\u000f®\u0014\u0019o\u009bú}eÌrÚÔ;VÓKF\u0082¹\u008dDv9\u007fÃ"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var31 = var6;
                        var10001 = var3++;
                        long var43 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var46 = -1;

                        while (true) {
                           long var8 = var43;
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
                           long var48 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var46) {
                              case 0:
                                 var31[var10001] = var48;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[25];
                                    angle = new jv(
                                       a(27180, 4795404602488216798L ^ var20),
                                       b(28386, 8271674195460353155L ^ var20),
                                       a(30004, 5880318839856153549L ^ var20)
                                    );
                                    radius = new jv(
                                       a(22430, 7014805443851608436L ^ var20),
                                       b(30597, 3822917229600830952L ^ var20),
                                       a(3126, 7760903667006782177L ^ var20)
                                    );
                                    color = new jv(
                                       a(10973, 8845358691929824263L ^ var20),
                                       b(14351, 6778686837371583095L ^ var20),
                                       a(14578, 8256792625101803021L ^ var20)
                                    );
                                    chunkSize = new jv(
                                       a(15840, 4908117331059116822L ^ var20),
                                       b(12755, 8271735995924984760L ^ var20),
                                       a(7808, 9217014637426059352L ^ var20)
                                    );
                                    capacity = new jv(
                                       a(2074, 1852668773612109514L ^ var20),
                                       b(13046, 4505240386129080463L ^ var20),
                                       a(5830, 2163656279622885429L ^ var20)
                                    );
                                    margin = new jv(a(18785, 387804445622534017L ^ var20), 3, a(16738, 4895555326818056086L ^ var20));
                                    length = new jv(
                                       a(718, 3457567462438581296L ^ var20),
                                       b(11543, 9178421854995951475L ^ var20),
                                       a(7409, 4554532674690624012L ^ var20)
                                    );
                                    scale = new jv(
                                       a(28804, 295773090939520613L ^ var20),
                                       b(11095, 5553956581260634425L ^ var20),
                                       a(11698, 7976002709955451747L ^ var20)
                                    );
                                    priority = new jv(
                                       a(22905, 9185273235959672741L ^ var20),
                                       b(662, 7862029483601363172L ^ var20),
                                       a(26955, 2268244502844006302L ^ var20)
                                    );
                                    health = new jv(a(16377, 8553307933848570114L ^ var20), 5, a(28025, 2799997232105380737L ^ var20));
                                    damage = new jv(
                                       a(3645, 4009714101465462983L ^ var20),
                                       b(26850, 5655766368759605892L ^ var20),
                                       a(28924, 1369881408906675732L ^ var20)
                                    );
                                    count = new jv(
                                       a(31946, 432809336604150313L ^ var20),
                                       b(11095, 5553956581260634425L ^ var20),
                                       a(8690, 346741881602905881L ^ var20)
                                    );
                                    size = new jv(a(23025, 7794305476232244992L ^ var20), 5, a(28467, 5811635478415563233L ^ var20));
                                    delay = new jv(
                                       a(1216, 5819430361959936557L ^ var20),
                                       b(11095, 5553956581260634425L ^ var20),
                                       a(15923, 8666729178308020442L ^ var20)
                                    );
                                    depth = new jv(
                                       a(3908, 5748322498345548202L ^ var20),
                                       b(3920, 673491731578981683L ^ var20),
                                       a(6707, 5870953497243528404L ^ var20)
                                    );
                                    fd_1_1453 = EnumEntriesKt.enumEntries(fd_3_1458);
                                    yaw = new C_1j_99(null);
                                    jv[] var24 = new jv[]{damage, length, priority, size};
                                    fd_9_1455 = CollectionsKt.listOf(var24);
                                    return;
                                 }
                                 break;
                              default:
                                 var31[var10001] = var48;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "`\u001eÉí$¢ù×ù\u00ad \u009c\u001f\u0099Y\u0003";
                                 var5 = "`\u001eÉí$¢ù×ù\u00ad \u009c\u001f\u0099Y\u0003".length();
                                 var2 = 0;
                           }

                           byte var37 = var2;
                           var2 += 8;
                           var7 = var4.substring(var37, var2).getBytes("ISO-8859-1");
                           var31 = var6;
                           var10001 = var3++;
                           var43 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var46 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var27);
                  break;
               default:
                  var18[var16++] = var39;
                  if ((var27 += var14) < var17) {
                     var14 = var15.charAt(var27);
                     continue label54;
                  }

                  var15 = "\u0096\u0002Ý¿zX;¸¨Ún\u0097óOè: \u0091gé¤B\u0095\u0081N¿b´\u00078¨KÓµ2\u0004\u007fqÈdú?Ô,ë ï\u0001Å";
                  var17 = "\u0096\u0002Ý¿zX;¸¨Ún\u0097óOè: \u0091gé¤B\u0095\u0081N¿b´\u00078¨KÓµ2\u0004\u007fqÈdú?Ô,ë ï\u0001Å".length();
                  var14 = 16;
                  var27 = -1;
            }

            var28 = var15.substring(++var27, var27 + var14);
            var10001 = 0;
         }
      }
   }

   public final int m_4_R1(Object[] var1) {
      return this.fd_6g_1448;
   }

   @NotNull
   public final String m_6_R6(Object[] var1) {
      return this.fd_8_1447;
   }

   @NotNull
   public final String m_h_R2() {
      return this.fd_6y_1454;
   }

   public final int m_6_R7(Object[] var1) {
      return this.fd_0_1457;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25012;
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
            throw new RuntimeException("me/rerere/matrix/_/jv", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/jv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21807;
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
            throw new RuntimeException("me/rerere/matrix/_/jv", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/jv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
