package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.text.Charsets;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_6l_292 {
   @NotNull
   public static final C_6l_292 fd_6_1111;
   @NotNull
   public static final String fd_2_1112;
   private static final long a = aq.a(5487702055343257290L, 1293177828242274923L, MethodHandles.lookup().lookupClass()).a(121836841677889L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   static {
      long var5 = a ^ 28531776766673L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[11];
      int var12 = 0;
      String var11 = "Þ¢õ\u008f¹)ÿ\"\nÉ\u0088L+\u0019Ê\u0091\u0098Ih\u001b½\u0013ZV,®yâ \u001d-¸\u001då\u008c\u0019Ç\u009f²À\u0010ñZ±ÖCãÇr\u0010æ\u0002QglÜåø¼`à\u0081\u008a®°\u0002õ¥ò>¾\u0089=\u0007\u0099úZ/\\08ÄeP\u0099$\u001b\u0094l\fü3HhÝäh|]\u0018É\u0089\u00ad\u0010já\u0092\u009eDØv\u0088Ð¨ú\u000e\u008dòÀYò\u007fçN?\\*Yx4\u0091\f_$ËûDî¿Î\u009fCT¾úZ\b®A\u0015h¥\u0081sºw:\u0097\u007f9\u0092àð=czþk\u0091&`Éï\u0004pu\u009eª\u0005¬\u009bg\u0087îÂ\u0088/\u009c\u0013@9(µt´ç5\u0090[\u001b\u0085QògÛD¢ESïiàÿ²\u0004\u0090\u0084\u0015ýÅ\u0014\u009aûò1\u0084[¬\u0080G\u0085¾ÿá/\u0010æ\u008dr\u0007a\u000bÛ\u0093\u0018|\u0010÷V \u009d\b\u009d\u0096lP\r#Q¬\u0089çk5\u008e%Pò\u009eæâ`Î\u001cÌË\u001d\u00ad\u0094\u0097&ôŘ_.Ú8%Üþ\u0096{Cï )Rn½ø{\u0099\r©n©u\u0092Äå³ E\u0093â°\u0092â¹¤\\*%\u0095X©\u007f|\u0084zv¬-eÿ`X\u0095úÃäw·_Ñ&_E2\u009eQ\u000bÀ\rÿ\u0080'â³ÞThc\"{\"6\u000bG\u0017ÊAÛÈBGÁjÉ\u009d«9?tY\u009a&\u009eÒÜ¶ð-9VC}\u008e\u009enÍ\u0089\u001bý\u008a\u0017kê\u0093\u0087N\u000eà\u0017à®·E\\Ò\u0002ÝW6ýâ\u0092r\u0002Ð\u0013\u008e\u0017U\u001b7è\u009eâç¤à\u001c\u0092~\u0012A2O$©õo\u0097\u0094\u008bÂ\u009e\u0010íì%\u001eñg\u001amI-\u0085½\u0014£\u008fÄ\u0001e\u0006Ìí+Éªnç9Y2:Þ·Ãß:oDPr\u0011\u009d\u0088{ü\u008b9¡\u000eSz£vº¼Å\u0096>\u001e\u009e'q\u001a«E×±7i\\@aôb,\u008aô£ø\u008c*\\$$\u0087Ú_?»°\f=»Â*ö\tg\u0081\u0010*\u0000|F/Ëµ|ô\u0092l÷Ü\u000bß]æB*ÍâÍ1*ì\u0013\f\u0019E´ý\u0087ºdF\u0013\fý\u007f\u0093D§!baû*d??v\u009b/\u001eW\u001eväCäå¡¶\u0011ñ¯_\u009cá\u0010ºÓ!ÄO\n\u0006\u0084æË\u0088Q\u009f²¢n ½FQVo0}º\u0088\t\u001aKà\u0013\u000bdúðÒ_õ\u00899\u001b\u0098®ù\u001e.`%b\u0018Ú\u009bwÍ\f\nÜùîX5YÃò\u0010õìà.ç$0÷ë\u0018\u001e\fÚ:3\u007fTÇí\u000bÎøô\u000f\u0003+7Ñ|:p[ÍÊ\u0080O+z\u008dwrîPêPHäã)Üe\u000eE\u0019§=C\u0096\u009d^\rªh \u0006JàK¯\u0083\u0014\u0091No\u009d,es&j#¶\u0012\"\te}\u009fì\u0001ß\u0098Pf´&\u0000ô¡\u0081³8\u000ewÓKË\u0014L{\u0088\u0096DòÂ\u0091Ù\u0090\u008e³W`\u0085S¿!î2*\u0087ôÌ\\\u0083~´ÎR\u0092%·çºXIdìM\u0003¸4VÅx9\u0001!T$w\u0085y\u001e";
      int var13 = "Þ¢õ\u008f¹)ÿ\"\nÉ\u0088L+\u0019Ê\u0091\u0098Ih\u001b½\u0013ZV,®yâ \u001d-¸\u001då\u008c\u0019Ç\u009f²À\u0010ñZ±ÖCãÇr\u0010æ\u0002QglÜåø¼`à\u0081\u008a®°\u0002õ¥ò>¾\u0089=\u0007\u0099úZ/\\08ÄeP\u0099$\u001b\u0094l\fü3HhÝäh|]\u0018É\u0089\u00ad\u0010já\u0092\u009eDØv\u0088Ð¨ú\u000e\u008dòÀYò\u007fçN?\\*Yx4\u0091\f_$ËûDî¿Î\u009fCT¾úZ\b®A\u0015h¥\u0081sºw:\u0097\u007f9\u0092àð=czþk\u0091&`Éï\u0004pu\u009eª\u0005¬\u009bg\u0087îÂ\u0088/\u009c\u0013@9(µt´ç5\u0090[\u001b\u0085QògÛD¢ESïiàÿ²\u0004\u0090\u0084\u0015ýÅ\u0014\u009aûò1\u0084[¬\u0080G\u0085¾ÿá/\u0010æ\u008dr\u0007a\u000bÛ\u0093\u0018|\u0010÷V \u009d\b\u009d\u0096lP\r#Q¬\u0089çk5\u008e%Pò\u009eæâ`Î\u001cÌË\u001d\u00ad\u0094\u0097&ôŘ_.Ú8%Üþ\u0096{Cï )Rn½ø{\u0099\r©n©u\u0092Äå³ E\u0093â°\u0092â¹¤\\*%\u0095X©\u007f|\u0084zv¬-eÿ`X\u0095úÃäw·_Ñ&_E2\u009eQ\u000bÀ\rÿ\u0080'â³ÞThc\"{\"6\u000bG\u0017ÊAÛÈBGÁjÉ\u009d«9?tY\u009a&\u009eÒÜ¶ð-9VC}\u008e\u009enÍ\u0089\u001bý\u008a\u0017kê\u0093\u0087N\u000eà\u0017à®·E\\Ò\u0002ÝW6ýâ\u0092r\u0002Ð\u0013\u008e\u0017U\u001b7è\u009eâç¤à\u001c\u0092~\u0012A2O$©õo\u0097\u0094\u008bÂ\u009e\u0010íì%\u001eñg\u001amI-\u0085½\u0014£\u008fÄ\u0001e\u0006Ìí+Éªnç9Y2:Þ·Ãß:oDPr\u0011\u009d\u0088{ü\u008b9¡\u000eSz£vº¼Å\u0096>\u001e\u009e'q\u001a«E×±7i\\@aôb,\u008aô£ø\u008c*\\$$\u0087Ú_?»°\f=»Â*ö\tg\u0081\u0010*\u0000|F/Ëµ|ô\u0092l÷Ü\u000bß]æB*ÍâÍ1*ì\u0013\f\u0019E´ý\u0087ºdF\u0013\fý\u007f\u0093D§!baû*d??v\u009b/\u001eW\u001eväCäå¡¶\u0011ñ¯_\u009cá\u0010ºÓ!ÄO\n\u0006\u0084æË\u0088Q\u009f²¢n ½FQVo0}º\u0088\t\u001aKà\u0013\u000bdúðÒ_õ\u00899\u001b\u0098®ù\u001e.`%b\u0018Ú\u009bwÍ\f\nÜùîX5YÃò\u0010õìà.ç$0÷ë\u0018\u001e\fÚ:3\u007fTÇí\u000bÎøô\u000f\u0003+7Ñ|:p[ÍÊ\u0080O+z\u008dwrîPêPHäã)Üe\u000eE\u0019§=C\u0096\u009d^\rªh \u0006JàK¯\u0083\u0014\u0091No\u009d,es&j#¶\u0012\"\te}\u009fì\u0001ß\u0098Pf´&\u0000ô¡\u0081³8\u000ewÓKË\u0014L{\u0088\u0096DòÂ\u0091Ù\u0090\u008e³W`\u0085S¿!î2*\u0087ôÌ\\\u0083~´ÎR\u0092%·çºXIdìM\u0003¸4VÅx9\u0001!T$w\u0085y\u001e"
         .length();
      char var10 = 128;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[11];
                     fd_2_1112 = a(24498, 6669712989691220025L ^ var5);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7405409905555189138L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     fd_6_1111 = new C_6l_292();
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "\u0006ù\u000e.]³õú¦\u0092uðd\u007f)\u000ex²>\u0089tù\u008dã\u000bÐ\u0097Béð#Z\u0001\u008aÝ5¯\u008bïù\u0092E\u000bg\u0097zß\u0013\u0091ÐÀ«\u009e\u001bþ©IE\u008c¨\u001a&º\u0088\u0015í\bél\bqwu\u0095\u0007Myi\u000e\u0011ÝW=4#ì\u0007L\u0087ù|´ÍÂY¶!wo7\u000b<\u008eB$\u008cqß\ra\u0018*\u0091MüGcZå²ÐA\fFÑ\u009d!Tm\u0091Jh\u0084ÈVx§";
                  var13 = "\u0006ù\u000e.]³õú¦\u0092uðd\u007f)\u000ex²>\u0089tù\u008dã\u000bÐ\u0097Béð#Z\u0001\u008aÝ5¯\u008bïù\u0092E\u000bg\u0097zß\u0013\u0091ÐÀ«\u009e\u001bþ©IE\u008c¨\u001a&º\u0088\u0015í\bél\bqwu\u0095\u0007Myi\u000e\u0011ÝW=4#ì\u0007L\u0087ù|´ÍÂY¶!wo7\u000b<\u008eB$\u008cqß\ra\u0018*\u0091MüGcZå²ÐA\fFÑ\u009d!Tm\u0091Jh\u0084ÈVx§"
                     .length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   @NotNull
   public static final String m_6_2338(@NotNull String var0, @NotNull String var1, long var2) {
      var2 = a ^ var2;
      Decoder var4 = Base64.getDecoder();
      Encoder var5 = Base64.getEncoder();
      byte[] var6 = var4.decode(var1);
      PrivateKey var10000 = KeyFactory.getInstance(a(6737, 8033877046659366102L ^ var2)).generatePrivate(new PKCS8EncodedKeySpec(var6));
      Intrinsics.checkNotNull(var10000, a(4985, 4658462443669829117L ^ var2));
      RSAPrivateKey var7 = (RSAPrivateKey)var10000;
      Cipher var8 = Cipher.getInstance(a(29677, 390999328595498343L ^ var2));
      var8.init(1, var7);
      byte[] var10002 = var0.getBytes(StandardCharsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10002, a(1645, 575287743071101153L ^ var2));
      return var5.encodeToString(var8.doFinal(var10002));
   }

   @NotNull
   public final String[] m_6_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 126062166492922L;
      long var6 = var2 ^ 20119779593838L;
      Encoder var8 = Base64.getEncoder();
      KeyPairGenerator var9 = KeyPairGenerator.getInstance(a(29677, 391048651797255333L ^ var2));
      var9.initialize((int)e, new SecureRandom());
      KeyPair var10 = var9.generateKeyPair();
      PrivateKey var10000 = var10.getPrivate();
      Intrinsics.checkNotNull(var10000, a(19976, 5473455463065643340L ^ var2));
      RSAPrivateKey var11 = (RSAPrivateKey)var10000;
      PublicKey var17 = var10.getPublic();
      Intrinsics.checkNotNull(var17, a(21726, 4723666854131069843L ^ var2));
      RSAPublicKey var12 = (RSAPublicKey)var17;
      String var13 = new String(var8.encode(var12.getEncoded()), Charsets.UTF_8);
      String var14 = new String(var8.encode(var11.getEncoded()), Charsets.UTF_8);
      System.out.println((Object)m_6_R1(new Object[]{var4, var13}));
      System.out.println((Object)m_2_2341(new Object[]{var6, var14}));
      return new String[]{var13, var14};
   }

   @NotNull
   public static final String m_0_2342(@NotNull String var0, @NotNull String var1, long var2, byte var4) {
      long var5 = (var2 << 8 | (long)var4 << 56 >>> 56) ^ a;
      Decoder var7 = Base64.getDecoder();
      Encoder var8 = Base64.getEncoder();
      byte[] var9 = var7.decode(var1);
      PublicKey var10000 = KeyFactory.getInstance(a(29677, 391013152748599529L ^ var5)).generatePublic(new X509EncodedKeySpec(var9));
      Intrinsics.checkNotNull(var10000, a(25356, 2931057834124568588L ^ var5));
      RSAPublicKey var10 = (RSAPublicKey)var10000;
      Cipher var11 = Cipher.getInstance(a(29677, 391013152748599529L ^ var5));
      var11.init(1, var10);
      byte[] var10002 = var0.getBytes(StandardCharsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10002, a(14647, 7209295238618853936L ^ var5));
      return var8.encodeToString(var11.doFinal(var10002));
   }

   @NotNull
   public static final String m_4_2343(@NotNull String var0, @NotNull String var1, long var2) {
      var2 = a ^ var2;
      Decoder var4 = Base64.getDecoder();
      Encoder var5 = Base64.getEncoder();
      byte[] var10001 = var0.getBytes(StandardCharsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10001, a(14647, 7209369397041347528L ^ var2));
      byte[] var6 = var4.decode(var10001);
      byte[] var7 = var4.decode(var1);
      PublicKey var10000 = KeyFactory.getInstance(a(29677, 391097332762407185L ^ var2)).generatePublic(new X509EncodedKeySpec(var7));
      Intrinsics.checkNotNull(var10000, a(25356, 2931114405450801652L ^ var2));
      RSAPublicKey var8 = (RSAPublicKey)var10000;
      Cipher var9 = Cipher.getInstance(a(29677, 391097332762407185L ^ var2));
      var9.init(2, var8);
      return new String(var9.doFinal(var6), Charsets.UTF_8);
   }

   @NotNull
   public final String m_2_2344(@NotNull String var1, @Nullable String var2, long var3) {
      var3 = a ^ var3;
      Decoder var5 = Base64.getDecoder();
      Encoder var6 = Base64.getEncoder();
      byte[] var10001 = var1.getBytes(StandardCharsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10001, a(14647, 7209387462608564278L ^ var3));
      byte[] var7 = var5.decode(var10001);
      byte[] var8 = var5.decode(var2);
      PrivateKey var10 = KeyFactory.getInstance(a(29677, 391043535181150959L ^ var3)).generatePrivate(new PKCS8EncodedKeySpec(var8));
      Intrinsics.checkNotNull(var10, a(19976, 5473441548741428998L ^ var3));
      RSAPrivateKey var9 = (RSAPrivateKey)var10;
      Cipher var12 = Cipher.getInstance(a(29677, 391043535181150959L ^ var3));
      var12.init(2, var9);
      return new String(var12.doFinal(var7), Charsets.UTF_8);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7521;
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
            throw new RuntimeException("me/rerere/matrix/_/6l", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6l" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
