package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.text.Regex;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_0Y_35 {
   @NotNull
   private static final List fd_6_95;
   private static final long a = aq.a(-2764610805943177655L, -7116845435535980930L, MethodHandles.lookup().lookupClass()).a(44407251206674L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   static {
      long var20 = a ^ 92148610457799L;
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[19];
      int var16 = 0;
      String var15 = "³\u0081a\u0097bØQMn\u000b5\u0092:0\u008bÅÅº9n\u0013\u008eÒ\u001fedñn\u0092\u009b\u0010(¬gn\u0005ñ¤d3Å½Ó796+Ð\u0005È§À}þi\u008aWBÛ!y°\u001dr\u008eÀ?\u001a\u0092!4X\u008e\u0018P\u0096\u0003µ_ý@\u009d\u000bø\u001bs÷\u008eú.\u001f\u008dz\u0091\u008be8ä1í;n\u0099\u0080Y¹¢T'`\u0005\u0011\u001duê+/pxAgUÚðã=\u00973\u0084&÷´3\u007f¿â; wox\nõ&+\u0088¼·\u0013\u0086X\u0018\u0017êèT\u009d\u001a\u0007\u0006ý\u0082îû\f\u008f\u0014w\u008a\u009c\u0003ã\"C3£\\¤j9¨\u009a-Î\u001fÿ\bÆ\u0099{Æ°Î\u00adkÐWÕ\u0094ÓÃ\f\u008bQåÕó\u0087x³³=¯{ÌûÏlò\u0018\u0086äÉôÚ¦\u0083°õ\u008bÁ4äµª\u0099tF\u0083=Ü-é°³\u0015c<+ÄÖI\u0010\u0095ú+ë\u0090Ý\f¡»ò+\nV¨G\tUÀzÚ\u0080ÇÇ\u0082LØ\u009d\u0018Û\u0018ýõD¢ê=fW\u0007×Ny\u0099\u0007\u0000É\u001c5·ÔôI\u0011\u000e(û\u0091Þÿw\\-\u008eS\u00ad\u0092åÑÔ¦\u009f\u0015\u0002·§r_Uý\u0002=û\u0092(\u009eü,IöE\u008aÐy\u0093Ô iö\u009a*ùÂ\u001f\u00adÂ0ûâ¬KQ¬º\u0006Ñ0üUö1Ïô\b\u000eKø{\u00988\u0092\u0004\u0007M\u008dÈãb\u008d_iqv\u001b`x\u0003ú!\u001f\u009a\u000b[ÙQ*Í\u008cõ6vs'\u0012ÃZTX#1Îå\u009a/\u0099Ò JT¹´SEoaµ`U\u0095Â!\u0017µßL©o<\u00adë\u0092¶\"\u0086\u0019*\u0019\u0099,ø±àRæ*ÙÞ\u0015Å\u001fY\u00ad8¡ÎvúÐ×`jÔsSW|5X\u0080.\u008a=ÄF\u007fÜø\u0006\u0084¤\u001añHÇ=\u0086\u0001`Ñp\u0015\u00007R<Ié\u008cD\u0002kuú(¦)\brXW»¹1 \u0018?\u008c´\u0080\u0011TÏ\u0016þ\u009e\u0001!Óº\u0005¼Dý\u009fÑU\u007f\u000e?¸3È\u0091dwWP\fTÈ\u0001n\u009dìq\u00ad\u0091¨È(ÍV+éÿÕ5ýÃ_Ã0 1\u0015ix\bãÖ\u0003Åó\u0016\u0015\u0093\u0014S\u0006k1\u00954p}\u009f+\n.a«\u0014\u0085\u008a\u0007#@\u0095:C:\u0082w,ã\r#Qä$QÆØ\u0015H_5èK÷\u001eË¦Ð¯©Ð§£·\u008fýÌ\u001bídïù7\nl=è\u0003yêÓ¸_H\tB\u001e#¯~O¹Ö\b\u0099K¾A¦ó\u0097MG>ÿ¢\u007f\u0011]\u001a~çôQ®A&\u0001e \u0099kEÂB5Ö-o\u0095Âk¼ù\u0082®¼®Úèý'pë\u001b°V(®·%1\u0013VËÃØ~Ø¤×ÊËàõz\u0014Ý6Ïý¥?±Y\u009f$\u009cG¯ä\u0013\">§AJ32>ñÑ²b\u0007r\u0084L\u000blíá\u0096Që\u0014\u008c\\ÚÖî°È\u009d÷B\u009eGá\u009f\u001bz\f¼\u009b Á \u000f¦¨l©ðªºs\u0088ó-8\u0003ôaQøvUq£%EGäµ\u0090Sò\u0012Ì`±\u009fTGÛ?þýÆ©q©\u00ad8á6°äfâ\"º¯\u0018YvÀx\u0087¬C+\u0014(Ó½\f-`íãÉ[\u0000\u009eñÝ\u0013\u0018íÊ\u008c\u0081 µ½\u00988°5T\u009dI\u008edqÏÔ/\u008c³\u009bÖ\u0018gå\r ñâFn\u0019èÙLø\u0010¬|\b(sX¨lýT@õ\u009cä\u000fÜ2R9ºëQ¤Ã\\Ñ\bØ]ô\u0095\u0011hð®P#ô]'¤øÙ2\u0010\r)\u0000\u0099-q\u008e*o\u0097ýUNÙÙ\u008bø@\u0018\u001aÂ]\u008bì\u0004+\u00ad¢¹þ\u0080ÑäB=>9ëI{\rí¯Zc\u007fÏ5AýéÛe\u0012;íj_\u0088ec} ¬¦[\u0091D?8*\u00121\u001bCÕ¾¸$v\u0014f¢×Q\u008fIá.ó¡\u0083\u0013ð2©!ºò\u001eY?¥ÿ|`b§?ä\u0098ÿÅ'#\u000e\u009eÞI\u001dµ>7(Úöv°HIBcü>\u00adFD\u0081\u009cðÝ\u0001>è|«\rR\u008aZ#4m©Ð\u008cÏÌþH\b\u0095¢°\u0011z\u009f²c9Ë\u00803\u0011\u000eèün\u0097º-u\u008b\u001d?8»\u0004ô\u0084¤áyv.ÊY\u008b\u008dK%q]T¤Ó\u008abcýuT\u0014O`Ð\u008a\u0084qCf\u0095ï\u0001i·{\u0001.mT^";
      int var17 = "³\u0081a\u0097bØQMn\u000b5\u0092:0\u008bÅÅº9n\u0013\u008eÒ\u001fedñn\u0092\u009b\u0010(¬gn\u0005ñ¤d3Å½Ó796+Ð\u0005È§À}þi\u008aWBÛ!y°\u001dr\u008eÀ?\u001a\u0092!4X\u008e\u0018P\u0096\u0003µ_ý@\u009d\u000bø\u001bs÷\u008eú.\u001f\u008dz\u0091\u008be8ä1í;n\u0099\u0080Y¹¢T'`\u0005\u0011\u001duê+/pxAgUÚðã=\u00973\u0084&÷´3\u007f¿â; wox\nõ&+\u0088¼·\u0013\u0086X\u0018\u0017êèT\u009d\u001a\u0007\u0006ý\u0082îû\f\u008f\u0014w\u008a\u009c\u0003ã\"C3£\\¤j9¨\u009a-Î\u001fÿ\bÆ\u0099{Æ°Î\u00adkÐWÕ\u0094ÓÃ\f\u008bQåÕó\u0087x³³=¯{ÌûÏlò\u0018\u0086äÉôÚ¦\u0083°õ\u008bÁ4äµª\u0099tF\u0083=Ü-é°³\u0015c<+ÄÖI\u0010\u0095ú+ë\u0090Ý\f¡»ò+\nV¨G\tUÀzÚ\u0080ÇÇ\u0082LØ\u009d\u0018Û\u0018ýõD¢ê=fW\u0007×Ny\u0099\u0007\u0000É\u001c5·ÔôI\u0011\u000e(û\u0091Þÿw\\-\u008eS\u00ad\u0092åÑÔ¦\u009f\u0015\u0002·§r_Uý\u0002=û\u0092(\u009eü,IöE\u008aÐy\u0093Ô iö\u009a*ùÂ\u001f\u00adÂ0ûâ¬KQ¬º\u0006Ñ0üUö1Ïô\b\u000eKø{\u00988\u0092\u0004\u0007M\u008dÈãb\u008d_iqv\u001b`x\u0003ú!\u001f\u009a\u000b[ÙQ*Í\u008cõ6vs'\u0012ÃZTX#1Îå\u009a/\u0099Ò JT¹´SEoaµ`U\u0095Â!\u0017µßL©o<\u00adë\u0092¶\"\u0086\u0019*\u0019\u0099,ø±àRæ*ÙÞ\u0015Å\u001fY\u00ad8¡ÎvúÐ×`jÔsSW|5X\u0080.\u008a=ÄF\u007fÜø\u0006\u0084¤\u001añHÇ=\u0086\u0001`Ñp\u0015\u00007R<Ié\u008cD\u0002kuú(¦)\brXW»¹1 \u0018?\u008c´\u0080\u0011TÏ\u0016þ\u009e\u0001!Óº\u0005¼Dý\u009fÑU\u007f\u000e?¸3È\u0091dwWP\fTÈ\u0001n\u009dìq\u00ad\u0091¨È(ÍV+éÿÕ5ýÃ_Ã0 1\u0015ix\bãÖ\u0003Åó\u0016\u0015\u0093\u0014S\u0006k1\u00954p}\u009f+\n.a«\u0014\u0085\u008a\u0007#@\u0095:C:\u0082w,ã\r#Qä$QÆØ\u0015H_5èK÷\u001eË¦Ð¯©Ð§£·\u008fýÌ\u001bídïù7\nl=è\u0003yêÓ¸_H\tB\u001e#¯~O¹Ö\b\u0099K¾A¦ó\u0097MG>ÿ¢\u007f\u0011]\u001a~çôQ®A&\u0001e \u0099kEÂB5Ö-o\u0095Âk¼ù\u0082®¼®Úèý'pë\u001b°V(®·%1\u0013VËÃØ~Ø¤×ÊËàõz\u0014Ý6Ïý¥?±Y\u009f$\u009cG¯ä\u0013\">§AJ32>ñÑ²b\u0007r\u0084L\u000blíá\u0096Që\u0014\u008c\\ÚÖî°È\u009d÷B\u009eGá\u009f\u001bz\f¼\u009b Á \u000f¦¨l©ðªºs\u0088ó-8\u0003ôaQøvUq£%EGäµ\u0090Sò\u0012Ì`±\u009fTGÛ?þýÆ©q©\u00ad8á6°äfâ\"º¯\u0018YvÀx\u0087¬C+\u0014(Ó½\f-`íãÉ[\u0000\u009eñÝ\u0013\u0018íÊ\u008c\u0081 µ½\u00988°5T\u009dI\u008edqÏÔ/\u008c³\u009bÖ\u0018gå\r ñâFn\u0019èÙLø\u0010¬|\b(sX¨lýT@õ\u009cä\u000fÜ2R9ºëQ¤Ã\\Ñ\bØ]ô\u0095\u0011hð®P#ô]'¤øÙ2\u0010\r)\u0000\u0099-q\u008e*o\u0097ýUNÙÙ\u008bø@\u0018\u001aÂ]\u008bì\u0004+\u00ad¢¹þ\u0080ÑäB=>9ëI{\rí¯Zc\u007fÏ5AýéÛe\u0012;íj_\u0088ec} ¬¦[\u0091D?8*\u00121\u001bCÕ¾¸$v\u0014f¢×Q\u008fIá.ó¡\u0083\u0013ð2©!ºò\u001eY?¥ÿ|`b§?ä\u0098ÿÅ'#\u000e\u009eÞI\u001dµ>7(Úöv°HIBcü>\u00adFD\u0081\u009cðÝ\u0001>è|«\rR\u008aZ#4m©Ð\u008cÏÌþH\b\u0095¢°\u0011z\u009f²c9Ë\u00803\u0011\u000eèün\u0097º-u\u008b\u001d?8»\u0004ô\u0084¤áyv.ÊY\u008b\u008dK%q]T¤Ó\u008abcýuT\u0014O`Ð\u008a\u0084qCf\u0095ï\u0001i·{\u0001.mT^"
         .length();
      char var14 = 'P';
      int var25 = -1;

      label54:
      while (true) {
         String var26 = var15.substring(++var25, var25 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var26.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var25 += var14) >= var17) {
                     b = var18;
                     c = new String[19];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[9];
                     int var3 = 0;
                     String var4 = "øª±âà§t\u0092+³L\bu\u0000ox\u0087IÁÒÑL\u008a¹Ìím}\u0088°\u0018\u0014+¹jË«â\u001b\u0096ÄÀØ\b\u0018\u0017õ$rRxæ°ï¢\u0005";
                     int var5 = "øª±âà§t\u0092+³L\bu\u0000ox\u0087IÁÒÑL\u008a¹Ìím}\u0088°\u0018\u0014+¹jË«â\u001b\u0096ÄÀØ\b\u0018\u0017õ$rRxæ°ï¢\u0005"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var29 = var6;
                        var10001 = var3++;
                        long var41 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var29[var10001] = var46;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[9];
                                    String[] var22 = new String[b(17777, 7906690056158948783L ^ var20)];
                                    var22[0] = a(25757, 8768309823588901130L ^ var20);
                                    var22[1] = a(30734, 9177338724848188830L ^ var20);
                                    var22[2] = a(14174, 5715610893324219078L ^ var20);
                                    var22[3] = a(2844, 6802524328442121862L ^ var20);
                                    var22[4] = a(18122, 786295015019217752L ^ var20);
                                    var22[5] = a(19237, 7768246381178162856L ^ var20);
                                    var22[b(10611, 7750557705574859180L ^ var20)] = a(27145, 4902853939708080023L ^ var20);
                                    var22[b(21340, 8361728809629236097L ^ var20)] = a(19878, 1479620815103887408L ^ var20);
                                    var22[b(23811, 7872631806919685599L ^ var20)] = a(10956, 5872873951224590175L ^ var20);
                                    fd_6_95 = CollectionsKt.listOf(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var29[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u008b!3W9=\u009e%\u009eWKA U\f ";
                                 var5 = "\u008b!3W9=\u009e%\u009eWKA U\f ".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var29 = var6;
                           var10001 = var3++;
                           var41 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var25);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var25 += var14) < var17) {
                     var14 = var15.charAt(var25);
                     continue label54;
                  }

                  var15 = "¯\u008fº\u0019%\u009c1\u0090®ó\u001döµÁ\u0012^º\u0089\u001az¸ÁÎ#Î²*3Ã\u0086ÆeÎ\u0080Ö¶\u008d\u0097¡\\3wü\u000bÿL\u0019¼d\u0096\u0086ÞQ`,DøµECõSZ@(\u008f;iÃ\u008a\u0017õQ}$\u001c³Ú\u001cÄPþ\u008aÖ\u000eòUiKÒÁ4àâ\u0013Et+z\u0014\té²Jã";
                  var17 = "¯\u008fº\u0019%\u009c1\u0090®ó\u001döµÁ\u0012^º\u0089\u001az¸ÁÎ#Î²*3Ã\u0086ÆeÎ\u0080Ö¶\u008d\u0097¡\\3wü\u000bÿL\u0019¼d\u0096\u0086ÞQ`,DøµECõSZ@(\u008f;iÃ\u008a\u0017õQ}$\u001c³Ú\u001cÄPþ\u008aÖ\u000eòUiKÒÁ4àâ\u0013Et+z\u0014\té²Jã"
                     .length();
                  var14 = '@';
                  var25 = -1;
            }

            var26 = var15.substring(++var25, var25 + var14);
            var10001 = 0;
         }
      }
   }

   @NotNull
   public static final C_2w_173 m_6_373(@NotNull String var0, long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 2603793289223L;
      long var5 = var1 ^ 68791982170598L;
      long var7 = var1 ^ 11916865983907L;
      String var10 = StringsKt.trim(m_6_R0(new Object[]{var0, var5})).toString();
      int var10000 = sb.m_6_3533();
      List var11 = m_2_377(new Object[]{var3, var10});
      String var12 = ((C_4X_212)var11.get(0)).m_2_R0(new Object[0]);
      int var9 = var10000;
      List var13 = m_6_R2(new Object[]{var11, var7});
      List var14 = new ArrayList();
      Map var15 = new LinkedHashMap();
      Iterable var16 = var13;
      boolean var17 = false;
      Iterator var18 = var16.iterator();

      while (true) {
         if (var18.hasNext()) {
            Object var19 = var18.next();
            String var20 = (String)var19;
            boolean var21 = false;
            CharSequence var22 = var20;

            label47: {
               try {
                  var10000 = var9;
                  if (var1 > 0L) {
                     if (var9 != 0) {
                        break;
                     }

                     var10000 = new Regex(a(15679, 8906790928040721770L ^ var1)).matches(var22);
                  }

                  if (var9 != 0) {
                     break label47;
                  }
               } catch (IllegalStateException var25) {
                  throw a(var25);
               }

               if (var10000 != 0) {
                  int var27 = StringsKt.indexOf$default(
                     var20, (char)b(25874, 3385116362407184392L ^ var1), 0, false, b(4417, 633392779175427160L ^ var1), null
                  );
                  String var29 = var20.substring(0, var27);
                  Intrinsics.checkNotNullExpressionValue(var29, a(5246, 6024109513283261478L ^ var1));
                  String var23 = StringsKt.trim(var29).toString();
                  String var30 = var20.substring(var27 + 1);
                  Intrinsics.checkNotNullExpressionValue(var30, a(5246, 6024109513283261478L ^ var1));
                  String var24 = StringsKt.trim(var30).toString();
                  var15.put(var23, var24);
               } else {
                  var14.add(var20);
               }
            }

            if (var9 == 0) {
               continue;
            }
         }

         if (var1 > 0L) {
            ;
         }
         break;
      }

      return new C_2w_173(var12, var13, var14, var15);
   }

   public static final void m_6_R1(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 54935026472147L;
      long var5 = var1 ^ 54235260214705L;
      String var7 = a(27658, 3966536524589617867L ^ var1);
      C_2w_173 var8 = m_6_373(var7, var3);
      System.out.println(var8);
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = 0;
      System.out.println(var8.m_2_R3(var10004));
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20245;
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
            throw new RuntimeException("me/rerere/matrix/_/0Y", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0Y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25172;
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
            throw new RuntimeException("me/rerere/matrix/_/0Y", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/0Y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
