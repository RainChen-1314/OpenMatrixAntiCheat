package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.okhttp3.MediaType;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_3_177 {
   @NotNull
   private static final String fd_2_592;
   @NotNull
   private static final MediaType fd_6_593;
   @NotNull
   private static final String fd_0_594;

   static {
      long var9 = aq.a(-7509730359491787425L, -7343311671071277267L, MethodHandles.lookup().lookupClass()).a(192068040486783L) ^ 27572930569108L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[3];
      int var6 = 0;
      String var5 = "T\u0084·æâ\u00167¬\u0086ô\u0093\\Íh\u0007Äjjs´¶ãêuƐ\u0086»x\u001a¬Iõs\u0011Í>\u000bú\u0088.vp\u0012\\W\u0091rÀ\u0082%¸¿#\u0086\u001f\u001dÙ0Ù\u0014Èq<:îy\\\u008aVm\u0087Î÷\u0016òÌ$Ë6jIÌW0´G$\u0083,?>Ï^\u009aº\u0081ëý\u0099)\u009dñ\u0085\u0083\\÷q2*>Óê?\u009e\u0012\u008dRjîýuÔ7L\u0004×K)«S\u0013\u0013ö?\u0015úo_Ø'2fC\u000eÅçp\"Â±Ð\f\u0014l\u00ad\u0014\u008aæ§bÎÆ7ö\u0096\u009bÿÀâStô7cAÎ\u0006¹\u0081O\u0010¡0Þ¬/G\u0003z\u0093\u0080c÷(û_Î¸|* pÂ\u0096\u0006E[â;·Û_\u0015Ý-\u009aî\u009bþ&\u0018ÿôbË¢í>jMÅäagz\u000bÂê\u0092\u000e\u008dw\u0007?\u008bÉtrm\u008bp\u0089Ã\u009d%åü\u0091·ø\u0097EMPD3\u001fð¾-\u0084`:`çpS{Qºã\u009d}§½)ÆM\u0082\u007fÎæônE.êëî,lcNß¥ãÈ\u000b\u0086\u0016ÈÉ¸×{UÀ\u0080+Jñ.Et={\u008f\u008d´\u0096å]8`Ì\u0005^MG*pô\u008a\u0012\u0090¸õßä\u000bB\f\u0006·×\u008e;bZ`7%\u0085ÛÜ\u0082®C¬²c¸¼\u008c\u0016VèÉgà\u008e\u001f\u0019ãþA·\u0082sâX\u0083JP\u0095¹z\u00ad\u009fÔ\u00adøþÔÒß~ß\u0085û\u0014¼\tp¼Ï\n¤Ö\u0081ê}\u0083yÝ\u0018ÑW\u0016¶¥É\u0085+=+b§º\u0094¸]ø1çÝ1u\u0093r";
      int var7 = "T\u0084·æâ\u00167¬\u0086ô\u0093\\Íh\u0007Äjjs´¶ãêuƐ\u0086»x\u001a¬Iõs\u0011Í>\u000bú\u0088.vp\u0012\\W\u0091rÀ\u0082%¸¿#\u0086\u001f\u001dÙ0Ù\u0014Èq<:îy\\\u008aVm\u0087Î÷\u0016òÌ$Ë6jIÌW0´G$\u0083,?>Ï^\u009aº\u0081ëý\u0099)\u009dñ\u0085\u0083\\÷q2*>Óê?\u009e\u0012\u008dRjîýuÔ7L\u0004×K)«S\u0013\u0013ö?\u0015úo_Ø'2fC\u000eÅçp\"Â±Ð\f\u0014l\u00ad\u0014\u008aæ§bÎÆ7ö\u0096\u009bÿÀâStô7cAÎ\u0006¹\u0081O\u0010¡0Þ¬/G\u0003z\u0093\u0080c÷(û_Î¸|* pÂ\u0096\u0006E[â;·Û_\u0015Ý-\u009aî\u009bþ&\u0018ÿôbË¢í>jMÅäagz\u000bÂê\u0092\u000e\u008dw\u0007?\u008bÉtrm\u008bp\u0089Ã\u009d%åü\u0091·ø\u0097EMPD3\u001fð¾-\u0084`:`çpS{Qºã\u009d}§½)ÆM\u0082\u007fÎæônE.êëî,lcNß¥ãÈ\u000b\u0086\u0016ÈÉ¸×{UÀ\u0080+Jñ.Et={\u008f\u008d´\u0096å]8`Ì\u0005^MG*pô\u008a\u0012\u0090¸õßä\u000bB\f\u0006·×\u008e;bZ`7%\u0085ÛÜ\u0082®C¬²c¸¼\u008c\u0016VèÉgà\u008e\u001f\u0019ãþA·\u0082sâX\u0083JP\u0095¹z\u00ad\u009fÔ\u00adøþÔÒß~ß\u0085û\u0014¼\tp¼Ï\n¤Ö\u0081ê}\u0083yÝ\u0018ÑW\u0016¶¥É\u0085+=+b§º\u0094¸]ø1çÝ1u\u0093r"
         .length();
      char var4 = 24;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var13 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var13;
         if ((var3 += var4) >= var7) {
            fd_2_592 = var0[2];
            fd_0_594 = var0[1];
            fd_6_593 = MediaType.Companion.get(var0[0]);
            return;
         }

         var4 = var5.charAt(var3);
      }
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
}
