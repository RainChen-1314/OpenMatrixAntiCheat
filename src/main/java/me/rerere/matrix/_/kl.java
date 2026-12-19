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
import me.rerere.matrix.C__.C_0n_51;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;

public final class kl extends C_0n_51 {
   @NotNull
   public static final te radius;
   @Nullable
   private final List fd_8_1469;
   private static boolean fd_7_1470;
   private static int fd_9_1471;
   private static final long a = aq.a(-8294233016754069243L, 307362499718324939L, MethodHandles.lookup().lookupClass()).a(76468184416865L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   static {
      m_6_3002(78);
      long var0 = a ^ 16132975223522L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "£³O®HÁ5\u0014<÷ð\u0012\u0094d5ÜvT£Õ|\u0086\u0088\u0083plzds\u0017\u0098êS\fER±OçÂv\u0096\u0018·\u009b\ra=ÿÞG>\u0081v]h\u001a\u0004\u000f}_ÏmmËìnJüeHî\u0095!\u0004°<ÿò31=\u0081f*æ[à\u0005½øÇ©-f=à;¶)\u0092\u0091Ñ·1)ëAyÄÇ»\u0014.ë)D¶¬ \u0017Ó\u0094\u0011so\u001d\u009c¿¤\u0011\u009eFÊÎæ¯ \u0003\u0093\u0095ô\u0095(\u001bã*)\u000bðR\u0017{ë\nGW±r\u008deÒ[Õ^G0ö¦å\u0010T\u0095\u000bêO8ö#£\u00ad\u009c\n\u001b&ö\u008d0Ç\u009fÎ?«11\u008fN\u001fÒ\u0017©\u0002åë\u008f*EJ/LöØFñ]\u000f¯\f\u0094É±\u0006\u0019à'\u009f=\u0092ïYå+\u0085[\u0005>";
      int var8 = "£³O®HÁ5\u0014<÷ð\u0012\u0094d5ÜvT£Õ|\u0086\u0088\u0083plzds\u0017\u0098êS\fER±OçÂv\u0096\u0018·\u009b\ra=ÿÞG>\u0081v]h\u001a\u0004\u000f}_ÏmmËìnJüeHî\u0095!\u0004°<ÿò31=\u0081f*æ[à\u0005½øÇ©-f=à;¶)\u0092\u0091Ñ·1)ëAyÄÇ»\u0014.ë)D¶¬ \u0017Ó\u0094\u0011so\u001d\u009c¿¤\u0011\u009eFÊÎæ¯ \u0003\u0093\u0095ô\u0095(\u001bã*)\u000bðR\u0017{ë\nGW±r\u008deÒ[Õ^G0ö¦å\u0010T\u0095\u000bêO8ö#£\u00ad\u009c\n\u001b&ö\u008d0Ç\u009fÎ?«11\u008fN\u001fÒ\u0017©\u0002åë\u008f*EJ/LöØFñ]\u000f¯\f\u0094É±\u0006\u0019à'\u009f=\u0092ïYå+\u0085[\u0005>"
         .length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[7];
                     radius = new te(null);
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0011<F\u0088ýx¸r5ì~\t:ÃWeO\u0087}-\u0090kç\u009e\u008a¦ºTÖ+\u0099þ\u0017òWc!YGYý\u0097JÊ¨Ï<·á\u0094ä\u0012>ùþ\u001c8X\u0095yÿb\u0004\u008c°LÒ\u0097\u0002K³¥Â1\u009e\u0012\u008fÂ£\u008fP±\n\u0003¼vZ3Lsb|U[X Ç \u001cë2£ú®\u0091\t4\u007fH´´\u0013Cé*8îâ\u0000îÀ£û\u0007@{«Ý¶\u00880R\u0088\u0081[Ç¬\u0096¼;ÐÕ\u0001TM7Fx\u0080ªç\u008d\u0091fÔ[iSì³é";
                  var8 = "\u0011<F\u0088ýx¸r5ì~\t:ÃWeO\u0087}-\u0090kç\u009e\u008a¦ºTÖ+\u0099þ\u0017òWc!YGYý\u0097JÊ¨Ï<·á\u0094ä\u0012>ùþ\u001c8X\u0095yÿb\u0004\u008c°LÒ\u0097\u0002K³¥Â1\u009e\u0012\u008fÂ£\u008fP±\n\u0003¼vZ3Lsb|U[X Ç \u001cë2£ú®\u0091\t4\u007fH´´\u0013Cé*8îâ\u0000îÀ£û\u0007@{«Ý¶\u00880R\u0088\u0081[Ç¬\u0096¼;ÐÕ\u0001TM7Fx\u0080ªç\u008d\u0091fÔ[iSì³é"
                     .length();
                  var5 = 'P';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   public kl() {
      long var1 = a ^ 19622261569415L;
      super(a(26141, 2984500469796992583L ^ var1), "", a(27203, 8361601228807174686L ^ var1), a(30110, 1581166962787968455L ^ var1));
   }

   public void m_6_3000(@NotNull CommandSender param1, @NotNull String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/kl.a J
      // 03: ldc2_w 48260007545143
      // 06: lxor
      // 07: lstore 3
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 5
      // 0d: aload 1
      // 0e: iload 5
      // 10: ifeq 28
      // 13: instanceof org/bukkit/command/ConsoleCommandSender
      // 16: ifne 3b
      // 19: goto 20
      // 1c: invokestatic me/rerere/matrix/_/kl.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1f: athrow
      // 20: aload 1
      // 21: goto 28
      // 24: invokestatic me/rerere/matrix/_/kl.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 27: athrow
      // 28: sipush 25936
      // 2b: ldc2_w 635489603210349503
      // 2e: lload 3
      // 2f: lxor
      // 30: invokedynamic q (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/kl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 3a: return
      // 3b: getstatic me/rerere/matrix/misc/compatibility/FoliaSupport.INSTANCE Lme/rerere/matrix/misc/compatibility/FoliaSupport;
      // 3e: invokedynamic invoke ()Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, me/rerere/matrix/_/kl.m_6_R0 ()Lme/rerere/matrix/thirdparty/kotlin/Unit;, ()Lme/rerere/matrix/thirdparty/kotlin/Unit; ]
      // 43: invokevirtual me/rerere/matrix/misc/compatibility/FoliaSupport.runTaskAsync (Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0;)V
      // 46: return
      // try (6 -> 11): 12 java/lang/RuntimeException
      // try (9 -> 15): 16 java/lang/RuntimeException
   }

   @Nullable
   public List m_6_3001(Object[] var1) {
      return this.fd_8_1469;
   }

   public static void m_6_3002(int var0) {
      fd_9_1471 = var0;
   }

   public static int m_2_3003() {
      return fd_9_1471;
   }

   public static int m_6_R1() {
      int var0 = m_2_3003();

      try {
         return var0 == 0 ? 43 : 0;
      } catch (RuntimeException var1) {
         throw a(var1);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17553;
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
            throw new RuntimeException("me/rerere/matrix/_/kl", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/kl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
