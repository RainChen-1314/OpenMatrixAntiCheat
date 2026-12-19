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

public class C_0L_22 extends C_0n_51 {
   private static final long a = aq.a(-3704942505883964431L, -4427476540958266709L, MethodHandles.lookup().lookupClass()).a(20277186383572L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public List m_6_267(Object[] var1) {
      return null;
   }

   public void m_6_268(@NotNull CommandSender param1, String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0L_22.a J
      // 03: ldc2_w 26547000082947
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 22004071651105
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 2600449723292
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1b: istore 9
      // 1d: aload 2
      // 1e: iload 9
      // 20: ifeq 55
      // 23: arraylength
      // 24: bipush 3
      // 25: if_icmpge 54
      // 28: goto 2f
      // 2b: invokestatic me/rerere/matrix/C__/C_0L_22.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2e: athrow
      // 2f: aload 1
      // 30: lload 5
      // 32: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 35: bipush 2
      // 36: anewarray 46
      // 39: dup_x1
      // 3a: swap
      // 3b: bipush 1
      // 3c: swap
      // 3d: aastore
      // 3e: dup_x2
      // 3f: dup_x2
      // 40: pop
      // 41: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44: bipush 0
      // 45: swap
      // 46: aastore
      // 47: invokestatic me/rerere/matrix/C__/C_0L_22.m_1_271 ([Ljava/lang/Object;)Ljava/lang/String;
      // 4a: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 4f: return
      // 50: invokestatic me/rerere/matrix/C__/C_0L_22.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 53: athrow
      // 54: aload 2
      // 55: bipush 1
      // 56: aaload
      // 57: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 5a: astore 10
      // 5c: aload 10
      // 5e: iload 9
      // 60: ifeq 6e
      // 63: ifnonnull 81
      // 66: goto 6d
      // 69: invokestatic me/rerere/matrix/C__/C_0L_22.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6c: athrow
      // 6d: aload 1
      // 6e: sipush 17481
      // 71: ldc2_w 4915563726479218416
      // 74: lload 3
      // 75: lxor
      // 76: invokedynamic d (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0L_22.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 80: return
      // 81: new java/util/ArrayList
      // 84: dup
      // 85: invokespecial java/util/ArrayList.<init> ()V
      // 88: astore 11
      // 8a: bipush 2
      // 8b: istore 12
      // 8d: iload 12
      // 8f: aload 2
      // 90: arraylength
      // 91: if_icmpge b9
      // 94: aload 11
      // 96: aload 2
      // 97: iload 12
      // 99: aaload
      // 9a: lload 7
      // 9c: invokestatic me/rerere/matrix/C__/C_4c_218.m_6_1866 (Ljava/lang/String;J)Ljava/lang/String;
      // 9f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // a4: pop
      // a5: iinc 12 1
      // a8: iload 9
      // aa: ifeq da
      // ad: iload 9
      // af: ifne 8d
      // b2: goto b9
      // b5: invokestatic me/rerere/matrix/C__/C_0L_22.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b8: athrow
      // b9: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // bc: invokevirtual me/rerere/matrix/Matrix.m_h_R11 ()Lme/rerere/matrix/_/bf;
      // bf: aload 10
      // c1: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // c6: invokevirtual me/rerere/matrix/_/bf.m_6_2529 (Ljava/util/UUID;)V
      // c9: getstatic me/rerere/matrix/misc/compatibility/FoliaSupport.INSTANCE Lme/rerere/matrix/misc/compatibility/FoliaSupport;
      // cc: aload 10
      // ce: aload 10
      // d0: aload 11
      // d2: invokedynamic invoke (Lorg/bukkit/entity/Player;Ljava/util/List;)Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, me/rerere/matrix/C__/C_0L_22.m_6_269 (Lorg/bukkit/entity/Player;Ljava/util/List;)Lme/rerere/matrix/thirdparty/kotlin/Unit;, ()Lme/rerere/matrix/thirdparty/kotlin/Unit; ]
      // d7: invokevirtual me/rerere/matrix/misc/compatibility/FoliaSupport.runSyncForPlayer (Lorg/bukkit/entity/Player;Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0;)V
      // da: return
      // try (16 -> 22): 23 me/rerere/matrix/_/ls
      // try (19 -> 45): 45 me/rerere/matrix/_/ls
      // try (52 -> 56): 57 me/rerere/matrix/_/ls
      // try (77 -> 90): 91 me/rerere/matrix/_/ls
   }

   public C_0L_22() {
      long var1 = a ^ 53457262313385L;
      long var3 = var1 ^ 11327455601677L;
      super(
         a(32524, 6497233666677575709L ^ var1),
         a(16876, 5252734884495535866L ^ var1),
         al.m_7_2479(a(1366, 6795346176474147395L ^ var1), var3),
         a(18093, 3683060995496716727L ^ var1)
      );
   }

   static {
      long var0 = a ^ 126252431178711L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[11];
      int var7 = 0;
      String var6 = "xÿä\u008d\u0091\u00996\u0099\u001b«÷\u0085\u0006xÈF\u007f`\\\u0096ä¾E(\u0087ì,îî:*Gê`ÊG\b\u000eqwé§¤\nóf±)\u0018ÚJºF>ÝX«{W Z\u0001\n[/{\u0014äõ\u0094(lJ\u0010l\u0016vÎ¿Î1ZÙ\u00adÅeÅ\u008123\u0010æÑ´<n\u008dÛ²Y[\u0017õñhØ%@ù¿\u00958äñ¤\u0006S\u0016?HJ\u0000m\u0012/\u0000\u0014(_Ãáâ]&ÿ\u0005\u00920×Ú_¹7WÆ\u0004\u00926Z¯$\u0091Ô\u008fÿÒ,\u0099§ign\u001c\u007f\u009eÃ\u001dwô\u001f\në(Æ\"ÙF\u008c®\u0017ìö'ày\t«ÈÃnVCò\u001eCâóuáø\u0088rË\u0084\u0096Ð\u0006G}1@hÛ\u0018¬2\u0097¤Ø¹\u0007 L\u0091\u0013Ê\u001e[\u0015Ys\u00adf%ÐlJL\u0018ÜRMo#¡\u00912\\þMâ¿¦8a\u0099\u001f\u0015ë\u0082\u00adSA À\u0091\u0080\u0013A\u0005nZÊ\u009dJY\u00ad\u0098u£h\u0081MEÎ\u009a{ý¢³ÔÄ\\\u000bÍp";
      int var8 = "xÿä\u008d\u0091\u00996\u0099\u001b«÷\u0085\u0006xÈF\u007f`\\\u0096ä¾E(\u0087ì,îî:*Gê`ÊG\b\u000eqwé§¤\nóf±)\u0018ÚJºF>ÝX«{W Z\u0001\n[/{\u0014äõ\u0094(lJ\u0010l\u0016vÎ¿Î1ZÙ\u00adÅeÅ\u008123\u0010æÑ´<n\u008dÛ²Y[\u0017õñhØ%@ù¿\u00958äñ¤\u0006S\u0016?HJ\u0000m\u0012/\u0000\u0014(_Ãáâ]&ÿ\u0005\u00920×Ú_¹7WÆ\u0004\u00926Z¯$\u0091Ô\u008fÿÒ,\u0099§ign\u001c\u007f\u009eÃ\u001dwô\u001f\në(Æ\"ÙF\u008c®\u0017ìö'ày\t«ÈÃnVCò\u001eCâóuáø\u0088rË\u0084\u0096Ð\u0006G}1@hÛ\u0018¬2\u0097¤Ø¹\u0007 L\u0091\u0013Ê\u001e[\u0015Ys\u00adf%ÐlJL\u0018ÜRMo#¡\u00912\\þMâ¿¦8a\u0099\u001f\u0015ë\u0082\u00adSA À\u0091\u0080\u0013A\u0005nZÊ\u009dJY\u00ad\u0098u£h\u0081MEÎ\u009a{ý¢³ÔÄ\\\u000bÍp"
         .length();
      char var5 = '0';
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
                     c = new String[11];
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

                  var6 = "\nä7o\\&\u008e§Ut$]\u0019|\u008b\u0090Ã×Þg!\u0005\fRR\u001aõaô\u0007Ù/\u0010@H\fÆrÑÌ\u0016»\u0017\u0081\u0099\u0095«\u0099\u0019";
                  var8 = "\nä7o\\&\u008e§Ut$]\u0019|\u008b\u0090Ã×Þg!\u0005\fRR\u001aõaô\u0007Ù/\u0010@H\fÆrÑÌ\u0016»\u0017\u0081\u0099\u0095«\u0099\u0019"
                     .length();
                  var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14529;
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
            throw new RuntimeException("me/rerere/matrix/_/0L", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0L" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
