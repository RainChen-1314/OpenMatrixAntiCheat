package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.cj;
import me.rerere.matrix._.hi;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.rh;
import me.rerere.matrix._.va;
import me.rerere.matrix._.zt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public final class C_2W_146 {
   @NotNull
   private static String fd_2_486;
   @NotNull
   public static final C_2W_146 fd_6_487;
   public static boolean fd_0_488;
   private static final long a = aq.a(2703082966545359255L, 8048097461160172192L, MethodHandles.lookup().lookupClass()).a(215249102768401L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public final String m_0_1287(Object[] var1) {
      return fd_2_486;
   }

   @NotNull
   public final List m_6_R0(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic me/rerere/matrix/C__/C_2W_146.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 87249990554006
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 71009593961710
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 51876935264378
      // 025: lxor
      // 026: lstore 8
      // 028: pop2
      // 029: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 02c: istore 10
      // 02e: new java/util/ArrayList
      // 031: dup
      // 032: invokespecial java/util/ArrayList.<init> ()V
      // 035: checkcast java/util/List
      // 038: astore 11
      // 03a: aload 11
      // 03c: sipush 16057
      // 03f: ldc2_w 1830209737781575781
      // 042: lload 2
      // 043: lxor
      // 044: invokedynamic r (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2W_146.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: iload 10
      // 04b: ifne 07d
      // 04e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 053: pop
      // 054: aload 11
      // 056: getstatic me/rerere/matrix/C__/C_2W_146.fd_0_488 Z
      // 059: lload 2
      // 05a: lconst_0
      // 05b: lcmp
      // 05c: ifle 083
      // 05f: ifeq 080
      // 062: goto 069
      // 065: invokestatic me/rerere/matrix/C__/C_2W_146.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 068: athrow
      // 069: sipush 26946
      // 06c: ldc2_w 268236116952799140
      // 06f: lload 2
      // 070: lxor
      // 071: invokedynamic r (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2W_146.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: goto 07d
      // 079: invokestatic me/rerere/matrix/C__/C_2W_146.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07c: athrow
      // 07d: goto 08d
      // 080: sipush 6631
      // 083: ldc2_w 3192944322633541405
      // 086: lload 2
      // 087: lxor
      // 088: invokedynamic r (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2W_146.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: lload 6
      // 08f: dup2_x1
      // 090: pop2
      // 091: bipush 2
      // 092: anewarray 4
      // 095: dup_x1
      // 096: swap
      // 097: bipush 1
      // 098: swap
      // 099: aastore
      // 09a: dup_x2
      // 09b: dup_x2
      // 09c: pop
      // 09d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a0: bipush 0
      // 0a1: swap
      // 0a2: aastore
      // 0a3: invokestatic me/rerere/matrix/C__/C_2W_146.m_6f_1298 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0a6: iload 10
      // 0a8: ifne 0da
      // 0ab: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0b0: pop
      // 0b1: aload 11
      // 0b3: getstatic me/rerere/matrix/C__/C_2W_146.fd_0_488 Z
      // 0b6: lload 2
      // 0b7: lconst_0
      // 0b8: lcmp
      // 0b9: iflt 0e0
      // 0bc: ifeq 0dd
      // 0bf: goto 0c6
      // 0c2: invokestatic me/rerere/matrix/C__/C_2W_146.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c5: athrow
      // 0c6: sipush 12580
      // 0c9: ldc2_w 2736963315853627328
      // 0cc: lload 2
      // 0cd: lxor
      // 0ce: invokedynamic r (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2W_146.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: goto 0da
      // 0d6: invokestatic me/rerere/matrix/C__/C_2W_146.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d9: athrow
      // 0da: goto 0ea
      // 0dd: sipush 12157
      // 0e0: ldc2_w 7996747588743958942
      // 0e3: lload 2
      // 0e4: lxor
      // 0e5: invokedynamic r (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2W_146.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: lload 8
      // 0ec: dup2_x1
      // 0ed: pop2
      // 0ee: bipush 2
      // 0ef: anewarray 4
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 1
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x2
      // 0f8: dup_x2
      // 0f9: pop
      // 0fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fd: bipush 0
      // 0fe: swap
      // 0ff: aastore
      // 100: invokestatic me/rerere/matrix/C__/C_2W_146.m_6q_1297 ([Ljava/lang/Object;)Ljava/lang/String;
      // 103: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 108: pop
      // 109: lload 2
      // 10a: lconst_0
      // 10b: lcmp
      // 10c: iflt 136
      // 10f: aload 11
      // 111: iload 10
      // 113: ifne 180
      // 116: getstatic me/rerere/matrix/C__/C_2W_146.fd_2_486 Ljava/lang/String;
      // 119: lload 4
      // 11b: bipush 2
      // 11c: anewarray 4
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 1
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 0
      // 12b: swap
      // 12c: aastore
      // 12d: invokestatic me/rerere/matrix/C__/C_2W_146.m_6A_1290 ([Ljava/lang/Object;)Ljava/lang/String;
      // 130: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 135: pop
      // 136: getstatic me/rerere/matrix/C__/C_2W_146.fd_0_488 Z
      // 139: ifne 17e
      // 13c: goto 143
      // 13f: invokestatic me/rerere/matrix/C__/C_2W_146.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 142: athrow
      // 143: aload 11
      // 145: ldc ""
      // 147: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 14c: pop
      // 14d: aload 11
      // 14f: sipush 32418
      // 152: ldc2_w 2715820004965564495
      // 155: lload 2
      // 156: lxor
      // 157: invokedynamic r (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2W_146.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 161: pop
      // 162: aload 11
      // 164: sipush 24970
      // 167: ldc2_w 6265838677560975202
      // 16a: lload 2
      // 16b: lxor
      // 16c: invokedynamic r (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2W_146.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 176: pop
      // 177: goto 17e
      // 17a: invokestatic me/rerere/matrix/C__/C_2W_146.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 17d: athrow
      // 17e: aload 11
      // 180: areturn
      // try (33 -> 50): 51 me/rerere/matrix/_/ls
      // try (41 -> 58): 59 me/rerere/matrix/_/ls
      // try (67 -> 96): 97 me/rerere/matrix/_/ls
      // try (87 -> 104): 105 me/rerere/matrix/_/ls
      // try (113 -> 161): 162 me/rerere/matrix/_/ls
      // try (140 -> 184): 185 me/rerere/matrix/_/ls
   }

   static {
      long var9 = a ^ 118104922379889L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[39];
      int var5 = 0;
      String var4 = "'Ø\b\u008fM½t0\u0096ú«8y\u0005ú\u0002\u007f8\u0016W½ó\u0095¬¡\u0083\u0010B(ÀNï¨JËÑ\u0081\u0013\t¶ ýõ\u0095WqìøST~>¦&\u0007ÊÆ\u0019\u000bgn`µ\u008b\u008aw´ß\u0011\rµà\b \u0085é¨\u00adðü(ó?±Uã®oÌxV1#2«5}\u007f\\'ð>7Hn±(\u009f\u0014@qæ<\n\u0091xaáÊU7B§eÖ\u001aI¸Rw°üª:ûïßåc\u0085ÜªB,ð¨y\u0010-±B\u0018\u00ad|RD\u009eØ_Bú#\rm ÜÈûWéR¶\u008foýR\u0085\u001d!z¹¦Z\u008bJ4.X¾ É&É£\nfh(a\u0004&Iw×³rµßñ=.\u0090PàµvÐÅ\u008b=7LjÐ;Å-\u0081mÔQY_´±U\u0080\u0096\u0018Iây\u001c!3L\u0082 \u00adn5@ýëÇa\u0010½W\u0094ã\u0003/ j'~û\t;-Æ^óÈ\u009aÿ\u000b\u000f3\u0005ÈRÓ\u0007\bõRk&|\u009aØB·; \u0014al]ds\u0007üÀ\u007fS\u009ejGXY&çQ\ný¦\u009e±gºµF%áµé0 \u009f{´¢Ò\u001eÒÏ\u001bºQ¿ÊPÊ\u000e©\u001c,×1`df\u0092¢8¬Ê\u0000\u009c\u0094Z\u0005¶vÖ÷á,&é\u008foQÚò ´a¹\"ÔøÙ[ü6\u0004\u0017\u0091wåõ´ÿ6rÐEB\u008c\u0000CºW)=\u0002ö ÷-;K\u009d4Ê \u001e\u00064(T¤\u0093\u0000a¾uíà´ýO\u0013NnëØ\u0082=(\u0010«É)]\r\u001d_Ð\u0011ÎÊ\u0007\u001b#âë(\u008f\u0096\u009a^û·Á÷Ü\u0004.âã&ê_dYÉÎXù~\u0006¼å2\u001b}5òxï\u0086¼R<QÛì W\u0095ó°\u0089i\u0084\u0001HM\f¨]\u001bq\u0093ê\u009f\u001a¼p\u0018\u0003\u009eÐ%e¯\u0099Ø\u0085\u000f UÃ%«rÝG½\u0097Xú\u0097-4àù\u009eM¢þ«&V÷vÿ\u009b¨ç¢\u0014\u0002 ¹\u0016Æ\f\u0011\u007f\u000bÆ7\u001a4áù}£ù>\u007f£H¹êÓe\u0005\u0095\u009ah\u00adÍ,w\u0010\u000f\u0080%\u008cÃ¶ö7\f9\u008dM\u0002\u0095$Ù\u0080ÄSã½²>\u008eÌ\u0094+\u007f\u001d\u001d\u0011¸S'ã×È\u0011q¹\u001cä\u0082zPz^*è\u0097\u008b\u0098Åñb{³ªS\u000e,à41¥ìIä\u008b\u008bÂ¨«Ø\u0081\u0011H0®þõ\u0010mÑ'`§è\u000eV§q\u008cB;AU\u000bHµ#Ä«pEBM\u009d ¦âÃ.íÌÛåKVG\u0010j\u0014\u009d¦nº®G\u0094\\\u0098qî\u00adª\u0003\u008b\u008dÇ ¦]ÃÍ(\u0006X}\u0016y«\u001e\u0003í¿ËÜ»iá[gKÔþ\u009dÀ\u0005Úi\u0090\u0084µnqi¹ÃEídäu\u009c_(FãV©½êÓ¥â\u0087p\u0000\u0080(I ô<O®÷\u009e|=\u009c\"\u0086÷)\u0001©\u0093o¼V5@ì\u001dah£Zë\u0095Ç©è\u0085Ûm[µ\u0096\u0005f\u0012V=»Ý\u000f%\u0085\u0006lv(ª'Ù\u0010w´`\u001a \u007fÒ{ \u0011ûc\tÿ»·HZ\u00851»òP$ñ\u0097lÁ$ÔicR\u0091¾\u008agÀ\u007f,\u001f\u0013CeîD³2èPøôK©t K\u0012\rGÙ`Mlº!ØHÁ\u0000*\rg(7mS·\u00ad÷h-âujûüÑzÅ°ÃÊÓ\u009d+[JnX=\u0096Tc|{Ë{Å\u008a\u0082\u0081\u008fÉ\u0010\u0084ôyË\u0094\"ß¿Íw°\u0092\u0081þS\u009a(\tÍ\u0093'%x./f±Ö\nÎ3lÞ%êD%\u0092ªrò\u0015³\u0014Æ[j\u008f\u009fÅÃ\u0088ó\u0013y\u000b\u0087\u0018ñ{þ´\u000f0Á\\\u0017vI)´\u0015\u001e\u0082wG»Çç}\u0093Â(Ei\u0010\u0012Æ¤Ð\u009bV\u0087ì.dä\u0084ê\u009aúP\u00189?ºpö\u0004\u0081\u000bÄh/!n!\u0090ã°?¿\b(\u001a\"\u0094ê\u0094åÉ\u0088\u000faK8I\u0099\u0092\u008a\u0094ý¦\u001c¥z\u0001\u0014\u008b#\u001frMÖû\u008eð}]´]óÊ°\u0018*$.v&ìzX¢4»§¿EýÈºÐË%\u0088àO\u0093\u0018\u0098±\u0088hèv\u0012\u0097\u0084\b%\u0002F\fltâ\u0088\u00ad\u009c\u009a;¼\u0080\u0018\n©ä8¤\u0094\u008c$\u008bÛt¾\"n\u000b§,.\u0094d\u0002yEá g\u009b\u009fx\u0011Ob/\u0080Ò!ÿÿ\u0081µk`ÅÂö±\u0098\u0015\u0093â\u000eÅ \u009eíôç\u0010æ\u0001ý ã\nÌæ5\u00838[+Ö4=(mª®¤£\u001bLÓ½\u0087~öä¹.\u00ad)Ç\u0092³H!\u0099~6öâä>ã\"\u008b\u0096»w\u0098\u0011\u0019\u000bÙ ª«_ÕÐ\u008b\u00969Y\u0089±«\u0082\u0004\u0007\u0082Õ\u0019Û,\u008a{j\u0016dÒì\u0087\u001eF¸Á(b7yµèe÷Âþ'µ\t\u008efR¥¾n\u008a*ää0\u009f8\u0093\u008a\u009aG\fÑ»\u008cMª(MÂ_ú";
      int var6 = "'Ø\b\u008fM½t0\u0096ú«8y\u0005ú\u0002\u007f8\u0016W½ó\u0095¬¡\u0083\u0010B(ÀNï¨JËÑ\u0081\u0013\t¶ ýõ\u0095WqìøST~>¦&\u0007ÊÆ\u0019\u000bgn`µ\u008b\u008aw´ß\u0011\rµà\b \u0085é¨\u00adðü(ó?±Uã®oÌxV1#2«5}\u007f\\'ð>7Hn±(\u009f\u0014@qæ<\n\u0091xaáÊU7B§eÖ\u001aI¸Rw°üª:ûïßåc\u0085ÜªB,ð¨y\u0010-±B\u0018\u00ad|RD\u009eØ_Bú#\rm ÜÈûWéR¶\u008foýR\u0085\u001d!z¹¦Z\u008bJ4.X¾ É&É£\nfh(a\u0004&Iw×³rµßñ=.\u0090PàµvÐÅ\u008b=7LjÐ;Å-\u0081mÔQY_´±U\u0080\u0096\u0018Iây\u001c!3L\u0082 \u00adn5@ýëÇa\u0010½W\u0094ã\u0003/ j'~û\t;-Æ^óÈ\u009aÿ\u000b\u000f3\u0005ÈRÓ\u0007\bõRk&|\u009aØB·; \u0014al]ds\u0007üÀ\u007fS\u009ejGXY&çQ\ný¦\u009e±gºµF%áµé0 \u009f{´¢Ò\u001eÒÏ\u001bºQ¿ÊPÊ\u000e©\u001c,×1`df\u0092¢8¬Ê\u0000\u009c\u0094Z\u0005¶vÖ÷á,&é\u008foQÚò ´a¹\"ÔøÙ[ü6\u0004\u0017\u0091wåõ´ÿ6rÐEB\u008c\u0000CºW)=\u0002ö ÷-;K\u009d4Ê \u001e\u00064(T¤\u0093\u0000a¾uíà´ýO\u0013NnëØ\u0082=(\u0010«É)]\r\u001d_Ð\u0011ÎÊ\u0007\u001b#âë(\u008f\u0096\u009a^û·Á÷Ü\u0004.âã&ê_dYÉÎXù~\u0006¼å2\u001b}5òxï\u0086¼R<QÛì W\u0095ó°\u0089i\u0084\u0001HM\f¨]\u001bq\u0093ê\u009f\u001a¼p\u0018\u0003\u009eÐ%e¯\u0099Ø\u0085\u000f UÃ%«rÝG½\u0097Xú\u0097-4àù\u009eM¢þ«&V÷vÿ\u009b¨ç¢\u0014\u0002 ¹\u0016Æ\f\u0011\u007f\u000bÆ7\u001a4áù}£ù>\u007f£H¹êÓe\u0005\u0095\u009ah\u00adÍ,w\u0010\u000f\u0080%\u008cÃ¶ö7\f9\u008dM\u0002\u0095$Ù\u0080ÄSã½²>\u008eÌ\u0094+\u007f\u001d\u001d\u0011¸S'ã×È\u0011q¹\u001cä\u0082zPz^*è\u0097\u008b\u0098Åñb{³ªS\u000e,à41¥ìIä\u008b\u008bÂ¨«Ø\u0081\u0011H0®þõ\u0010mÑ'`§è\u000eV§q\u008cB;AU\u000bHµ#Ä«pEBM\u009d ¦âÃ.íÌÛåKVG\u0010j\u0014\u009d¦nº®G\u0094\\\u0098qî\u00adª\u0003\u008b\u008dÇ ¦]ÃÍ(\u0006X}\u0016y«\u001e\u0003í¿ËÜ»iá[gKÔþ\u009dÀ\u0005Úi\u0090\u0084µnqi¹ÃEídäu\u009c_(FãV©½êÓ¥â\u0087p\u0000\u0080(I ô<O®÷\u009e|=\u009c\"\u0086÷)\u0001©\u0093o¼V5@ì\u001dah£Zë\u0095Ç©è\u0085Ûm[µ\u0096\u0005f\u0012V=»Ý\u000f%\u0085\u0006lv(ª'Ù\u0010w´`\u001a \u007fÒ{ \u0011ûc\tÿ»·HZ\u00851»òP$ñ\u0097lÁ$ÔicR\u0091¾\u008agÀ\u007f,\u001f\u0013CeîD³2èPøôK©t K\u0012\rGÙ`Mlº!ØHÁ\u0000*\rg(7mS·\u00ad÷h-âujûüÑzÅ°ÃÊÓ\u009d+[JnX=\u0096Tc|{Ë{Å\u008a\u0082\u0081\u008fÉ\u0010\u0084ôyË\u0094\"ß¿Íw°\u0092\u0081þS\u009a(\tÍ\u0093'%x./f±Ö\nÎ3lÞ%êD%\u0092ªrò\u0015³\u0014Æ[j\u008f\u009fÅÃ\u0088ó\u0013y\u000b\u0087\u0018ñ{þ´\u000f0Á\\\u0017vI)´\u0015\u001e\u0082wG»Çç}\u0093Â(Ei\u0010\u0012Æ¤Ð\u009bV\u0087ì.dä\u0084ê\u009aúP\u00189?ºpö\u0004\u0081\u000bÄh/!n!\u0090ã°?¿\b(\u001a\"\u0094ê\u0094åÉ\u0088\u000faK8I\u0099\u0092\u008a\u0094ý¦\u001c¥z\u0001\u0014\u008b#\u001frMÖû\u008eð}]´]óÊ°\u0018*$.v&ìzX¢4»§¿EýÈºÐË%\u0088àO\u0093\u0018\u0098±\u0088hèv\u0012\u0097\u0084\b%\u0002F\fltâ\u0088\u00ad\u009c\u009a;¼\u0080\u0018\n©ä8¤\u0094\u008c$\u008bÛt¾\"n\u000b§,.\u0094d\u0002yEá g\u009b\u009fx\u0011Ob/\u0080Ò!ÿÿ\u0081µk`ÅÂö±\u0098\u0015\u0093â\u000eÅ \u009eíôç\u0010æ\u0001ý ã\nÌæ5\u00838[+Ö4=(mª®¤£\u001bLÓ½\u0087~öä¹.\u00ad)Ç\u0092³H!\u0099~6öâä>ã\"\u008b\u0096»w\u0098\u0011\u0019\u000bÙ ª«_ÕÐ\u008b\u00969Y\u0089±«\u0082\u0004\u0007\u0082Õ\u0019Û,\u008a{j\u0016dÒì\u0087\u001eF¸Á(b7yµèe÷Âþ'µ\t\u008efR¥¾n\u008a*ää0\u009f8\u0093\u008a\u009aG\fÑ»\u008cMª(MÂ_ú"
         .length();
      char var3 = '(';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[39];
                     fd_6_487 = new C_2W_146();
                     fd_2_486 = a(8982, 5861994638018273214L ^ var9);
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "A\u0088Õ\u0085þý1<\f_ò\u009eKX-û w\u001eT2xâ\u0017\fI\u009d+ÜbGáì\u0083æ\u0094\u00ad\u009eh\u000f\u008a\u009a\u000b~?lf\"\u009d";
                  var6 = "A\u0088Õ\u0085þý1<\f_ò\u009eKX-û w\u001eT2xâ\u0017\fI\u009d+ÜbGáì\u0083æ\u0094\u00ad\u009eh\u000f\u008a\u009a\u000b~?lf\"\u009d"
                     .length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   public final void m_6_1291(@NotNull String var1) {
      fd_2_486 = var1;
   }

   @NotNull
   public final List m_2_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 89231970004210L;
      long var6 = var2 ^ 126563228643272L;
      long var8 = var2 ^ 20377646155063L;
      long var10 = var2 ^ 75230824220248L;
      long var12 = var2 ^ 72030405910699L;
      long var14 = var2 ^ 131474786501432L;
      long var16 = var2 ^ 69546632888629L;
      long var18 = (var2 ^ 114693329059896L) >>> 8;
      int var20 = (int)((var2 ^ 114693329059896L) << 56 >>> 56);
      long var21 = var2 ^ 97057467461526L;
      long var23 = var2 ^ 132072635649438L;
      long var25 = var2 ^ 9821485805469L;
      long var27 = var2 ^ 130101856409140L;
      long var29 = var2 ^ 56149623463574L;
      long var31 = var2 ^ 82663081184800L;
      long var33 = var2 ^ 104951693899575L;
      long var35 = var2 ^ 31143438631999L;
      long var37 = var2 ^ 120826989931860L;
      long var39 = var2 ^ 120565450739116L;
      List var41 = new ArrayList();
      double var42 = 1.0737418E9F;
      double var44 = Runtime.getRuntime().totalMemory() / var42;
      double var46 = Runtime.getRuntime().freeMemory() / var42;
      double var48 = Runtime.getRuntime().maxMemory() / var42;
      var41.add(a(10115, 4059818790860636223L ^ var2));
      var41.add(m_6x_1286(new Object[]{var31, zt.h(a(21402, 1445849760887190542L ^ var2))}));
      var41.add(m_6o_1280(new Object[]{zt.h(a(17371, 8110776542418838628L ^ var2)), var21}));
      var41.add(m_6_R1(new Object[]{var12, zt.h(a(6118, 4456945029769523313L ^ var2))}));
      var41.add(m_6C_1294(new Object[]{var14, zt.h(a(9502, 6946235919336653455L ^ var2))}));
      Object[] var10004 = new Object[]{null, Runtime.getRuntime().availableProcessors()};
      var10004[0] = var29;
      var41.add(m_6J_1284(var10004));
      double var10001 = cj.h(var44);
      double var10002 = cj.h(var46);
      Object[] var10005 = new Object[]{null, null, var25};
      var10005[1] = var10002;
      var10005[0] = var10001;
      var41.add(m_4_1292(var10005));
      int var51 = ManagementFactory.getThreadMXBean().getThreadCount();
      var10004 = new Object[]{null, var4};
      var10004[0] = var51;
      var41.add(m_6y_1296(var10004));
      var41.add("");
      var41.add(a(16236, 6193368242646603977L ^ var2));
      var41.add(m_6g_1301(new Object[]{var37, C_21_115.m_6_982(new Object[0])}));
      var41.add(m_3_1279(new Object[]{var10, Bukkit.getServer().getVersion()}));
      var41.add(m_2_R1(new Object[]{Bukkit.getServer().getBukkitVersion(), var35}));
      var10001 = va.h();
      var10004 = new Object[]{null, var27};
      var10004[0] = var10001;
      var41.add(m_8_1282(var10004));
      var10004 = new Object[]{null, Bukkit.getServer().getWorlds().size()};
      var10004[0] = var23;
      var41.add(m_6i_1293(var10004));
      int var53 = Bukkit.getOnlinePlayers().size();
      var10004 = new Object[]{null, var6};
      var10004[0] = var53;
      var41.add(m_6Q_1302(var10004));
      boolean var54 = C_6W_276.fd_2_1068;
      var10005 = new Object[]{null, null, hi.fd_6Y_1390};
      var10005[1] = var8;
      var10005[0] = var54;
      var41.add(m_1_1295(var10005));
      var41.add("");
      var41.add(a(31307, 3586652271375097317L ^ var2));
      var41.add(m_7_1281(new Object[]{Matrix.damage.h().getDescription().getVersion(), var33}));
      Plugin var55 = Bukkit.getPluginManager().getPlugin(a(3079, 385476019336145849L ^ var2));
      Intrinsics.checkNotNull(var55);
      var41.add(m_9_1283(new Object[]{var39, var55.getDescription().getVersion()}));
      var41.add("");
      var41.add(a(25141, 2163441715240142236L ^ var2));
      var41.add(m_6n_1303(new Object[]{var16, rh.threshold.m_2_3567(new Object[0])}));
      var10005 = new Object[]{null, Matrix.damage.h().getDescription().getVersion(), Integer.valueOf((byte)var20)};
      var10005[0] = var18;
      var41.add(m_5_1285(var10005));
      return var41;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7524;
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
            throw new RuntimeException("me/rerere/matrix/_/2W", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2W" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
