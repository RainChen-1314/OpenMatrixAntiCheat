package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.a_;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.bb;
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;

public class C_2D_127 implements e {
   private static MethodHandle fd_6g_401;
   private static MethodHandle fd_6C_402;
   private static MethodHandle fd_7_403;
   private static MethodHandle fd_6i_404;
   private static MethodHandle fd_9_405;
   private static MethodHandle[] fd_8_406;
   private static MethodHandle fd_6_407;
   private static MethodHandle fd_2_408;
   private static MethodHandle fd_6J_409;
   private static MethodHandle fd_5_410;
   private static Method fd_6x_411;
   private static MethodHandle fd_1_412;
   private static MethodHandle fd_3_413;
   private static MethodHandle fd_0_414;
   private static MethodHandle fd_6n_415;
   private static MethodHandle fd_4_416;
   private static MethodHandle fd_6A_417;
   private static int[] fd_6y_418;
   private static final long a = aq.a(-8401930633243626666L, 2139916855026909654L, MethodHandles.lookup().lookupClass()).a(186608752096745L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   static {
      long var20 = a ^ 83560099361362L;
      long var22 = (var20 ^ 130912951395131L) >>> 8;
      int var24 = (int)((var20 ^ 130912951395131L) << 56 >>> 56);
      int[] var10000 = new int[1];
      m_6_1167(var10000);
      Cipher var11;
      Cipher var36 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var36.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[32];
      int var16 = 0;
      String var15 = "\u0080ö¼\u008c\u008aÅ§\u008f(\u008aéá¬GdL8*6\u0097Ø?àk H=\u0082×knäpèáMça¡/\u0098\u0018ÑoArMÇ\u0091\u0080¼\u001a'+Óªæ|°\u009d\t\u001f*ç\u001cL\u0007±;ðÆák Ò[°EVIh\u0099Ät{Ã^\u000eU\u001e¤\u0085löz\u0003¶¯L\u0091b^oü¥e\u0010\u001dò\u0083\u001brÙ>\u0086Ì@èn\\Ü\u009b] \rÃó\u009b=ô7ôÚÄêÝ{ä×3P\u0015\u0000\u001e²KoSg\r¶\"Ò\u0087\u001a°(]G/?´d\u008d{\u0001F\t\u0005\u0000J\fW\u0005j\u001a±â\u008a·Å\u001aÂÅÕ\u00107j\u00adÿþ.R^\u000f³ÿ\u00107Kùã®ë¼\u0014ðIÎ\u0091W.\u008c\u00178ì\rÙ\u0087ë®ICR\u000e\u001en\r\u009ci\u009c¬ÎmþÈÌZ\u0088\u0086÷KÕv¯\u00adô+H£\u0011à\u008di}«o3UË×\u00ad\u0006WB³x{\u0097÷\u008c ³j\u0098AH\u0082\u000b4\u0093À}\u0085ÁØ¦?Ù\u001ezí\u0099\u0091hö\u0006jÀ\u0019/ü\rH(å\u0096[°\u0083\u009eÉâ]¥ô\u001eÉH\u0096nÙ\u0094Ê`a7(X\u0004úñfßaJ\u0015£\u00010ä\u0096©\u0089\u0087(&4±¼ú,Ó:æLáÚ\u0086¿õN\\\u0011%ré\"\u007f\u009c\u008dÙPfï®\u0010\u0019%æX7\u0083\u0006Ìh(\u001e\r09Ç8¿\u0091ý\nÀï<5¦\u007f\u00917\u009fDÑjßXª\u0092Dè\u001b\u0087¯`ü¹\u000bP\"®\u0014C(\u000eO\b\u0016je\u0012¸Ææ\u0097©ëf>]<\u001e¿ç\u0007Ó\u0016µ\u001bÚ¹\u0098øe\u0091\u001a\u0096jJ+ \u0094À3\u0018Õo¹Y[\nè´(¸säA¿5\u000f\u0012\u009c>a\u008f^Ú](ðf¯³÷Û\u0015|´\u00020ë´@.#V\u001cVè\u0083®÷\u0083-ã\u0099¹m¥OaÓ\u0014?\r@¾\fz \u0016î\u0099/à\u000fË~Ç(H;2o\u0007\u0085ÞoøTwöL\u008dÉb¤\u00adÚp>ð(oi®½qL\u009asPBww{ôø@è\u0007KA\u0002Ú¯XIîé\u0000}Æ\nÔ;B£1Ãk\u0001O00ÑÕ\u0092\u0096L\u008c^Ü\u0007\u008a xì\u007f\u008f]×êCèG\\\u0088d÷\u0017\u0087Û-\u0089GÙÙ2\u00ad\u0000ç%$÷\u000bÍó2I×Ñ \u0085H¥ð\nÕ.\u0003¸\u0084ÿÿ\u0083Ô½Ëp¡Ã:³ON9\r\u000e02\\\u0099@5@Ã'\u0080\u0014Ê\u001d¡\u008a1ÐP.'ÀÝ³\u009fÌñ\u000f\u0015Y\u0094\u0011TJ\u001bl#¤2Sk`\u000e9¼±!T¬U\u0091\u007f^\u008b°Û2Øø\u0088Ð\u0093¦À9\u0006\u0003ÝG\n¤\t0,\u009dq\u0004íüÎªCy\u000bxvÂ^\u001bSÖ\u0088ù?ª\u0097öåÍr)&\u001f\u008fxhÔªíÈÝâÍÞ¹\u0083WÄø\u009fÉ ¿\rØLÌ\u0018ûô)ÜµÚmÿÑö´úüÆÙÚ\r\u0086FI!þmÝH08\u0090k¹[ë\u009bÅ\u0083¼\u0095ºº²Ñ´\u0098'¯\u007f²\"2Ò\u0091¼\u007f\u001c\u001dÝ1\u00ad\u009d\u0094âF\u009fâAË\u0081¤;3·k\u008e¸«\u0014+ \u0097=¡¢p0\"jFL³¸°Ï¥8¨×\u0092ë×\u008e\u008c[m\u009f¢»\u008f\u0087\u0015Ú\u0092\u0095¾\u0015\u0092D\u0097ûqlLÀJ\u0085\u0099s:Üî¼\u0080\u009c(}\u008a\u001e\u0007CsðLW¤\u0098x^\u0019Á\u008f,\u000e?\u000fí9ÎE]vÛXµ\u0012ÆÂîiK`\u0014ì\u0094Ø\u0018Boýq%¡;ðóôðX?>\bQ\u0094Ëo\u0087n`)§ ]JÝ[_(ì À=Àÿ~uÚ»H\u0083)Ò\u0003\u0014Tk~=J\bA÷¥I\u0018w\u0082r=xv<¸º*\b\u0096ræe\u0018\u0083\u0089\u0088<µ\u001bãI\u0010à4nÿ|ÓGWFÑÒ\u000f%SCE Â{ç\u0017d\\\u008e\u009c\u00853\u000e69iG²½\u008bKeû\u0019OYJ/ó¥YæA\u0005";
      int var17 = "\u0080ö¼\u008c\u008aÅ§\u008f(\u008aéá¬GdL8*6\u0097Ø?àk H=\u0082×knäpèáMça¡/\u0098\u0018ÑoArMÇ\u0091\u0080¼\u001a'+Óªæ|°\u009d\t\u001f*ç\u001cL\u0007±;ðÆák Ò[°EVIh\u0099Ät{Ã^\u000eU\u001e¤\u0085löz\u0003¶¯L\u0091b^oü¥e\u0010\u001dò\u0083\u001brÙ>\u0086Ì@èn\\Ü\u009b] \rÃó\u009b=ô7ôÚÄêÝ{ä×3P\u0015\u0000\u001e²KoSg\r¶\"Ò\u0087\u001a°(]G/?´d\u008d{\u0001F\t\u0005\u0000J\fW\u0005j\u001a±â\u008a·Å\u001aÂÅÕ\u00107j\u00adÿþ.R^\u000f³ÿ\u00107Kùã®ë¼\u0014ðIÎ\u0091W.\u008c\u00178ì\rÙ\u0087ë®ICR\u000e\u001en\r\u009ci\u009c¬ÎmþÈÌZ\u0088\u0086÷KÕv¯\u00adô+H£\u0011à\u008di}«o3UË×\u00ad\u0006WB³x{\u0097÷\u008c ³j\u0098AH\u0082\u000b4\u0093À}\u0085ÁØ¦?Ù\u001ezí\u0099\u0091hö\u0006jÀ\u0019/ü\rH(å\u0096[°\u0083\u009eÉâ]¥ô\u001eÉH\u0096nÙ\u0094Ê`a7(X\u0004úñfßaJ\u0015£\u00010ä\u0096©\u0089\u0087(&4±¼ú,Ó:æLáÚ\u0086¿õN\\\u0011%ré\"\u007f\u009c\u008dÙPfï®\u0010\u0019%æX7\u0083\u0006Ìh(\u001e\r09Ç8¿\u0091ý\nÀï<5¦\u007f\u00917\u009fDÑjßXª\u0092Dè\u001b\u0087¯`ü¹\u000bP\"®\u0014C(\u000eO\b\u0016je\u0012¸Ææ\u0097©ëf>]<\u001e¿ç\u0007Ó\u0016µ\u001bÚ¹\u0098øe\u0091\u001a\u0096jJ+ \u0094À3\u0018Õo¹Y[\nè´(¸säA¿5\u000f\u0012\u009c>a\u008f^Ú](ðf¯³÷Û\u0015|´\u00020ë´@.#V\u001cVè\u0083®÷\u0083-ã\u0099¹m¥OaÓ\u0014?\r@¾\fz \u0016î\u0099/à\u000fË~Ç(H;2o\u0007\u0085ÞoøTwöL\u008dÉb¤\u00adÚp>ð(oi®½qL\u009asPBww{ôø@è\u0007KA\u0002Ú¯XIîé\u0000}Æ\nÔ;B£1Ãk\u0001O00ÑÕ\u0092\u0096L\u008c^Ü\u0007\u008a xì\u007f\u008f]×êCèG\\\u0088d÷\u0017\u0087Û-\u0089GÙÙ2\u00ad\u0000ç%$÷\u000bÍó2I×Ñ \u0085H¥ð\nÕ.\u0003¸\u0084ÿÿ\u0083Ô½Ëp¡Ã:³ON9\r\u000e02\\\u0099@5@Ã'\u0080\u0014Ê\u001d¡\u008a1ÐP.'ÀÝ³\u009fÌñ\u000f\u0015Y\u0094\u0011TJ\u001bl#¤2Sk`\u000e9¼±!T¬U\u0091\u007f^\u008b°Û2Øø\u0088Ð\u0093¦À9\u0006\u0003ÝG\n¤\t0,\u009dq\u0004íüÎªCy\u000bxvÂ^\u001bSÖ\u0088ù?ª\u0097öåÍr)&\u001f\u008fxhÔªíÈÝâÍÞ¹\u0083WÄø\u009fÉ ¿\rØLÌ\u0018ûô)ÜµÚmÿÑö´úüÆÙÚ\r\u0086FI!þmÝH08\u0090k¹[ë\u009bÅ\u0083¼\u0095ºº²Ñ´\u0098'¯\u007f²\"2Ò\u0091¼\u007f\u001c\u001dÝ1\u00ad\u009d\u0094âF\u009fâAË\u0081¤;3·k\u008e¸«\u0014+ \u0097=¡¢p0\"jFL³¸°Ï¥8¨×\u0092ë×\u008e\u008c[m\u009f¢»\u008f\u0087\u0015Ú\u0092\u0095¾\u0015\u0092D\u0097ûqlLÀJ\u0085\u0099s:Üî¼\u0080\u009c(}\u008a\u001e\u0007CsðLW¤\u0098x^\u0019Á\u008f,\u000e?\u000fí9ÎE]vÛXµ\u0012ÆÂîiK`\u0014ì\u0094Ø\u0018Boýq%¡;ðóôðX?>\bQ\u0094Ëo\u0087n`)§ ]JÝ[_(ì À=Àÿ~uÚ»H\u0083)Ò\u0003\u0014Tk~=J\bA÷¥I\u0018w\u0082r=xv<¸º*\b\u0096ræe\u0018\u0083\u0089\u0088<µ\u001bãI\u0010à4nÿ|ÓGWFÑÒ\u000f%SCE Â{ç\u0017d\\\u008e\u009c\u00853\u000e69iG²½\u008bKeû\u0019OYJ/ó¥YæA\u0005"
         .length();
      char var14 = 16;
      int var35 = -1;

      label63:
      while (true) {
         String var37 = var15.substring(++var35, var35 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var37.getBytes("ISO-8859-1"));
            String var50 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var50;
                  if ((var35 += var14) >= var17) {
                     f = var18;
                     g = new String[32];
                     Cipher var1;
                     Cipher var39 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var39.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "ëêÂ_Ê~ªÏì\u001b½ y\u0001FÂ";
                     int var6 = "ëêÂ_Ê~ªÏì\u001b½ y\u0001FÂ".length();
                     byte var3 = 0;

                     do {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        var10001 = var4++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var56 = -1;
                        var0[var10001] = var10004;
                     } while (var3 < var6);

                     try {
                        Lookup var25 = MethodHandles.lookup();
                        fd_3_413 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_4_981(b(26478, 4710065760984646199L ^ var20)))).getDeclaredMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 38361671014358L;
                                 return var0x.getName().equals(b(19849, 7071423624045874521L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_6C_402 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_4_981(b(28982, 7312789849578361971L ^ var20)))).getDeclaredMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 70517796180767L;
                                 return var0x.getName().equals(b(22995, 966148292387954125L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_1_412 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_6_983(b(14856, 1681128396958277471L ^ var20), var22, (byte)var24))).getMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 69583945854946L;
                                 return var0x.getName().equals(b(6794, 4876987748063339106L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_5_410 = var25.unreflectConstructor(
                           Class.forName(a_.a(C_21_115.m_6_983(b(3576, 1603282305104914601L ^ var20), var22, (byte)var24)))
                              .getConstructor(int.class, int.class, int.class)
                        );
                        fd_6n_415 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_4_981(b(27234, 3667309032201834286L ^ var20)))).getDeclaredMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 102570773738612L;
                                 return var0x.getName().equals(b(19849, 7071427651738611451L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        Class var40 = Class.forName(a_.a(C_21_115.m_6_983(b(22758, 6191329761809366454L ^ var20), var22, (byte)var24)));
                        String var47 = b(10697, 131852628645055636L ^ var20);
                        Class[] var57 = new Class[]{Class.forName(a_.a(C_21_115.m_6_983(b(14866, 6390082985492946778L ^ var20), var22, (byte)var24)))};
                        fd_6x_411 = var40.getDeclaredMethod(a_.b(var47, var40, var57), var57);
                        Class var48 = Class.forName(a_.a(C_21_115.m_6_983(b(9544, 5812366956673859591L ^ var20), var22, (byte)var24)));
                        String var54 = b(16517, 6268842926168663490L ^ var20);
                        Class[] var58 = new Class[]{Class.forName(a_.a(C_21_115.m_6_983(b(14866, 6390082985492946778L ^ var20), var22, (byte)var24)))};
                        fd_6i_404 = var25.unreflect(var48.getDeclaredMethod(a_.b(var54, var48, var58), var58));
                        fd_6g_401 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_6_983(b(19943, 8938546201130264757L ^ var20), var22, (byte)var24))).getMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 39574650782415L;
                                 return var0x.getName().equals(b(11113, 8119333591345741480L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_6J_409 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_6_983(b(10116, 2850005302244967106L ^ var20), var22, (byte)var24))).getMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 109447108547635L;
                                 return var0x.getName().equals(b(8532, 6793887099776983658L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_6A_417 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_6_983(b(21936, 3239175984411603184L ^ var20), var22, (byte)var24))).getMethods())
                              .filter(var0x -> var0x.getReturnType() == List.class)
                              .findFirst()
                              .get()
                        );
                        String[] var41 = new String[(int)var0[0]];
                        var41[0] = "a";
                        var41[1] = "b";
                        var41[2] = "c";
                        var41[3] = "d";
                        var41[4] = "e";
                        var41[5] = "f";
                        String[] var26 = var41;
                        int var27 = 0;
                        MethodHandle[] var28 = new MethodHandle[(int)var0[1]];

                        for (String var32 : var26) {
                           var28[var27] = MethodHandles.lookup()
                              .unreflectGetter(
                                 Arrays.stream(
                                       Class.forName(a_.a(C_21_115.m_6_983(b(31036, 3427208013886119017L ^ var20), var22, (byte)var24)))
                                          .getDeclaredFields()
                                    )
                                    .filter(var1x -> var1x.getName().equals(var32))
                                    .findFirst()
                                    .get()
                              );
                           var27++;
                        }

                        fd_8_406 = var28;
                        fd_9_405 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_4_981(b(29721, 6302301290186035540L ^ var20)))).getDeclaredMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 115159536917690L;
                                 return var0x.getName().equals(b(6949, 3921323891777294476L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_7_403 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_6_983(b(10116, 2850005302244967106L ^ var20), var22, (byte)var24))).getMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 13527737178863L;
                                 return var0x.getName().equals(b(30902, 291823623332590929L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_0_414 = var25.unreflect(
                           Arrays.stream(
                                 Class.forName(a_.a(C_21_115.m_6_983(b(24525, 8639625751887575687L ^ var20), var22, (byte)var24))).getDeclaredMethods()
                              )
                              .filter(var0x -> {
                                 long var1x = a ^ 81156367997992L;
                                 return var0x.getName().equals(b(8717, 7229628930599250236L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_4_416 = var25.unreflect(
                           Arrays.stream(
                                 Class.forName(a_.a(C_21_115.m_6_983(b(6500, 6003696523737545760L ^ var20), var22, (byte)var24))).getDeclaredMethods()
                              )
                              .filter(var0x -> {
                                 long var1x = a ^ 63118328477386L;
                                 return var0x.getName().equals(b(3613, 233112366889054171L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_6_407 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_6_983(b(5140, 6473862609591808343L ^ var20), var22, (byte)var24))).getMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 78607972403377L;
                                 return var0x.getReturnType().getSimpleName().equals(b(25126, 618096490179755404L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                        fd_2_408 = var25.unreflect(
                           Arrays.stream(Class.forName(a_.a(C_21_115.m_4_981(b(8170, 8138717655754488508L ^ var20)))).getDeclaredMethods())
                              .filter(var0x -> {
                                 long var1x = a ^ 48222528943556L;
                                 return var0x.getName().equals(b(31542, 1044768677920430587L ^ var1x));
                              })
                              .findFirst()
                              .get()
                        );
                     } catch (IllegalAccessException | ClassNotFoundException | NoSuchMethodException var33) {
                        var33.printStackTrace();
                     }

                     return;
                  }

                  var14 = var15.charAt(var35);
                  break;
               default:
                  var18[var16++] = var50;
                  if ((var35 += var14) < var17) {
                     var14 = var15.charAt(var35);
                     continue label63;
                  }

                  var15 = "äv±m\u0097\u009bÙfP¾\u0088\u0086\b\u00ad\u0012c2°Pml\u009a4cié\u000eF/£\u009a\u008f9\u0082\u0080\u0099¸ËSI\u0010©\u0083\u0012Do\u001c\u0092Ç\u0087\u0006+\fÞÖÿé";
                  var17 = "äv±m\u0097\u009bÙfP¾\u0088\u0086\b\u00ad\u0012c2°Pml\u009a4cié\u000eF/£\u009a\u008f9\u0082\u0080\u0099¸ËSI\u0010©\u0083\u0012Do\u001c\u0092Ç\u0087\u0006+\fÞÖÿé"
                     .length();
                  var14 = '(';
                  var35 = -1;
            }

            var37 = var15.substring(++var35, var35 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 59059707288424L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      Object var7 = this.m_6_1163(var1, var4, (byte)var6);

      try {
         return (float)fd_0_414.invoke((Object)var7);
      } catch (Throwable var9) {
         var9.printStackTrace();
         return 0.6F;
      }
   }

   @NotNull
   public sb m_6_1147(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   public sb[] m_6_1149(long var1, @NotNull Block var3, @NotNull fb var4) {
      try {
         Object var5 = (Object)fd_6C_402.invoke((World)var3.getWorld());
         Object var28 = (Object)fd_5_410.invoke((int)var3.getX(), (int)var3.getY(), (int)var3.getZ());
         Object var29 = (Object)fd_6n_415.invoke((Chunk)var3.getChunk());
         Object var30 = (Object)fd_6i_404.invoke((Object)var29, (Object)var28);
         Object var31 = var4 == fb.radius
            ? (Object)fd_6g_401.invoke((Object)var30, (Object)var5, (Object)var28)
            : (Object)fd_6J_409.invoke((Object)var30, (Object)var5, (Object)var28);
         List var10 = (List)fd_6A_417.invoke((Object)var31);
         sb[] var11 = new sb[var10.size()];
         int var12 = 0;

         for (Object var14 : var10) {
            double var15 = (double)fd_8_406[0].invoke((Object)var14);
            double var17 = (double)fd_8_406[1].invoke((Object)var14);
            double var19 = (double)fd_8_406[2].invoke((Object)var14);
            double var21 = (double)fd_8_406[3].invoke((Object)var14);
            double var23 = (double)fd_8_406[4].invoke((Object)var14);
            double var25 = (double)fd_8_406[5].invoke((Object)var14);
            var11[var12++] = new sb(
               var3.getX() + var15, var3.getY() + var17, var3.getZ() + var19, var3.getX() + var21, var3.getY() + var23, var3.getZ() + var25
            );
         }

         return var11;
      } catch (Throwable var27) {
         var27.printStackTrace();
         System.out.println(fd_6x_411.getDeclaringClass().getName());
         System.out.println(fd_6x_411.getName());

         for (Class var9 : fd_6x_411.getParameterTypes()) {
            System.out.println(var9.getName());
         }

         return null;
      }
   }

   public void m_6_1153(@NotNull Entity var1, boolean var2, long var3) {
   }

   @NotNull
   public sb m_6_1154(long var1, @NotNull Entity var3) {
      BoundingBox var4 = var3.getBoundingBox();
      return new sb(var4.getMinX(), var4.getMinY(), var4.getMinZ(), var4.getMaxX(), var4.getMaxY(), var4.getMaxZ());
   }

   public int m_6_1156(@NotNull ItemStack var1, LivingEntity var2, long var3) {
      throw new RuntimeException(b(13812, 7566387608562818777L ^ var3));
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      long var2 = a ^ 5940955365573L;
      AttributeInstance var4 = var1.getAttribute(bb.radius.m_1_2526(new Object[0]));
      return (float)Objects.requireNonNull(var4, b(1035, 1928722576357905362L ^ var2)).getValue();
   }

   public void m_6_1158(long var1, byte var3, @NotNull Player var4) {
      try {
         Object var5 = (Object)fd_3_413.invoke((Player)var4);
         fd_1_412.invoke((Object)var5);
      } catch (Throwable var6) {
         var6.printStackTrace();
      }
   }

   public float m_6_1160(@NotNull Player var1, long var2, @NotNull Block var4) {
      return var4.getBreakSpeed(var1);
   }

   public boolean m_6_1162(@NotNull World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2, var3);
   }

   @Nullable
   public Object m_6_1163(@NotNull Block var1, long var2, byte var4) {
      try {
         Object var5 = (Object)fd_9_405.invoke((Block)var1);
         return (Object)fd_7_403.invoke((Object)var5);
      } catch (Throwable var6) {
         var6.printStackTrace();
         return null;
      }
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   public boolean m_6_1166(@NotNull Entity var1) {
      return var1.isOnGround();
   }

   public static void m_6_1167(int[] var0) {
      fd_6y_418 = var0;
   }

   public static int[] m_6_1168() {
      return fd_6y_418;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17751;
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
            throw new RuntimeException("me/rerere/matrix/_/2D", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
