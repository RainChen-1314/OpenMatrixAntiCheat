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
import me.rerere.matrix._.al;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;

public class C_0O_25 extends C_0n_51 {
   private static boolean fd_9_80;
   private static final long a = aq.a(-896953023715063266L, 108873194627936201L, MethodHandles.lookup().lookupClass()).a(223050168375811L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public C_0O_25() {
      long var1 = a ^ 17732183296230L;
      long var3 = var1 ^ 135778941630428L;
      super(
         a(16047, 4413126579848426399L ^ var1),
         "",
         al.m_7_2479(a(4600, 7547739837383875790L ^ var1), var3),
         a(21979, 5780903037795555560L ^ var1)
      );
   }

   public List m_6_283(Object[] var1) {
      return null;
   }

   public void m_6_284(@NotNull CommandSender param1, String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0O_25.a J
      // 03: ldc2_w 80994740577949
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 105368892057356
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 63904630801601
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1b: istore 9
      // 1d: aload 1
      // 1e: iload 9
      // 20: ifeq 49
      // 23: instanceof org/bukkit/entity/Player
      // 26: ifne 48
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/C__/C_0O_25.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f: athrow
      // 30: aload 1
      // 31: sipush 14586
      // 34: ldc2_w 8844984794203954096
      // 37: lload 3
      // 38: lxor
      // 39: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0O_25.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 43: return
      // 44: invokestatic me/rerere/matrix/C__/C_0O_25.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 47: athrow
      // 48: aload 1
      // 49: checkcast org/bukkit/entity/Player
      // 4c: astore 10
      // 4e: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 51: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 54: aload 10
      // 56: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 5b: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 5e: astore 11
      // 60: aload 11
      // 62: aload 11
      // 64: bipush 0
      // 65: anewarray 125
      // 68: invokevirtual me/rerere/matrix/_/mk.m_0_R1 ([Ljava/lang/Object;)Z
      // 6b: iload 9
      // 6d: ifeq 7b
      // 70: ifne 7e
      // 73: goto 7a
      // 76: invokestatic me/rerere/matrix/C__/C_0O_25.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 79: athrow
      // 7a: bipush 1
      // 7b: goto 7f
      // 7e: bipush 0
      // 7f: bipush 1
      // 80: anewarray 125
      // 83: dup_x1
      // 84: swap
      // 85: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: invokevirtual me/rerere/matrix/_/mk.m_5_R2 ([Ljava/lang/Object;)V
      // 8e: iload 9
      // 90: ifeq ce
      // 93: aload 11
      // 95: bipush 0
      // 96: anewarray 125
      // 99: invokevirtual me/rerere/matrix/_/mk.m_0_R1 ([Ljava/lang/Object;)Z
      // 9c: ifeq d3
      // 9f: goto a6
      // a2: invokestatic me/rerere/matrix/C__/C_0O_25.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a5: athrow
      // a6: aload 10
      // a8: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // ab: lload 5
      // ad: bipush 2
      // ae: anewarray 125
      // b1: dup_x2
      // b2: dup_x2
      // b3: pop
      // b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b7: bipush 1
      // b8: swap
      // b9: aastore
      // ba: dup_x1
      // bb: swap
      // bc: bipush 0
      // bd: swap
      // be: aastore
      // bf: invokestatic me/rerere/matrix/C__/C_0O_25.m_1_285 ([Ljava/lang/Object;)Ljava/lang/String;
      // c2: invokeinterface org/bukkit/entity/Player.sendMessage (Ljava/lang/String;)V 2
      // c7: goto ce
      // ca: invokestatic me/rerere/matrix/C__/C_0O_25.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // cd: athrow
      // ce: iload 9
      // d0: ifne fb
      // d3: aload 10
      // d5: lload 7
      // d7: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // da: bipush 2
      // db: anewarray 125
      // de: dup_x1
      // df: swap
      // e0: bipush 1
      // e1: swap
      // e2: aastore
      // e3: dup_x2
      // e4: dup_x2
      // e5: pop
      // e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e9: bipush 0
      // ea: swap
      // eb: aastore
      // ec: invokestatic me/rerere/matrix/C__/C_0O_25.m_4_282 ([Ljava/lang/Object;)Ljava/lang/String;
      // ef: invokeinterface org/bukkit/entity/Player.sendMessage (Ljava/lang/String;)V 2
      // f4: goto fb
      // f7: invokestatic me/rerere/matrix/C__/C_0O_25.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // fa: athrow
      // fb: return
      // try (16 -> 21): 22 me/rerere/matrix/_/ls
      // try (19 -> 32): 32 me/rerere/matrix/_/ls
      // try (43 -> 51): 52 me/rerere/matrix/_/ls
      // try (57 -> 73): 74 me/rerere/matrix/_/ls
      // try (68 -> 95): 96 me/rerere/matrix/_/ls
      // try (98 -> 119): 120 me/rerere/matrix/_/ls
   }

   public static void m_2_286(boolean var0) {
      fd_9_80 = var0;
   }

   public static boolean m_2_287() {
      return fd_9_80;
   }

   public static boolean m_0_288() {
      boolean var0 = m_2_287();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 55827474887746L;
      m_2_286(true);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "·Ë\u0094\fÚ\u0006<\u0096l¯¥\u0088\u0016î\u0006\u0001e\\snl-\u0018x7\u0012\u007fµ\u0096õ\u0082j»nj½m£\u008cdP~íI\u001c\u008bÌ!\u0093HÊ¿\u0099½\bwx\u001d\u0006/\u008b¯\u000få8°£ÿ?<Þ\u008f¨\u007f\tÕÉ³z\u0088 g\u009c\u0082|\u00adÏ_<é_\u009b7øHrc+53g½cÔÝ\u0017É¹ªS[_Ò\u0018è¸Õº×^Ä-4°ü¾ö\u0092§Ïj\u0096Í'p\u0007\u00ad\rP°×&vp\u009c\u001c\u008er3/\u0014\u0086i\u0094c,û5U\u007f{(®LÎiË\u0086/\u0095\u0098aÔøqöÄ¶\r\u008e\u009bt\u0097\u000fÆkxè-^¯'N*`Ö\u0090\u001dèb£\b\u000fY\u001fÎ\u0091©\u008cÙh_¾¿uÖaãÔ";
      int var8 = "·Ë\u0094\fÚ\u0006<\u0096l¯¥\u0088\u0016î\u0006\u0001e\\snl-\u0018x7\u0012\u007fµ\u0096õ\u0082j»nj½m£\u008cdP~íI\u001c\u008bÌ!\u0093HÊ¿\u0099½\bwx\u001d\u0006/\u008b¯\u000få8°£ÿ?<Þ\u008f¨\u007f\tÕÉ³z\u0088 g\u009c\u0082|\u00adÏ_<é_\u009b7øHrc+53g½cÔÝ\u0017É¹ªS[_Ò\u0018è¸Õº×^Ä-4°ü¾ö\u0092§Ïj\u0096Í'p\u0007\u00ad\rP°×&vp\u009c\u001c\u008er3/\u0014\u0086i\u0094c,û5U\u007f{(®LÎiË\u0086/\u0095\u0098aÔøqöÄ¶\r\u008e\u009bt\u0097\u000fÆkxè-^¯'N*`Ö\u0090\u001dèb£\b\u000fY\u001fÎ\u0091©\u008cÙh_¾¿uÖaãÔ"
         .length();
      char var5 = 'P';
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
                     c = new String[6];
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

                  var6 = "Ã\u00188U\u00ad¸Y\u0015l¼hY¯M\u0082Âé5X¹Ôã\u008eÄ\u000b\u0095\u001bæX\"Ó-£:FÚ¼\u0010\u008d.P\u0013\u0006Å¯B³DjBöuÅî\u0016át9,\u0085Üó¤\u0090r¾wy<Â\u0094¯Õ¼\u0098-dÅ\u0016¢\u009bÌ~¬3jÀ\u0086Ë\u0099\u0017¾¿qæSfòF®·\u0006C×q>\u0017\u009cJK\u0001zjêÜ\u0006#/ò\t{";
                  var8 = "Ã\u00188U\u00ad¸Y\u0015l¼hY¯M\u0082Âé5X¹Ôã\u008eÄ\u000b\u0095\u001bæX\"Ó-£:FÚ¼\u0010\u008d.P\u0013\u0006Å¯B³DjBöuÅî\u0016át9,\u0085Üó¤\u0090r¾wy<Â\u0094¯Õ¼\u0098-dÅ\u0016¢\u009bÌ~¬3jÀ\u0086Ë\u0099\u0017¾¿qæSfòF®·\u0006C×q>\u0017\u009cJK\u0001zjêÜ\u0006#/ò\t{"
                     .length();
                  var5 = '(';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2353;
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
            throw new RuntimeException("me/rerere/matrix/_/0O", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0O" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
