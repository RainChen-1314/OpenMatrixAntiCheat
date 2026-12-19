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

public class C_0Z_36 extends C_0n_51 {
   private static boolean fd_9_96;
   private static final long a = aq.a(-8672852528549718461L, 1297270658362302587L, MethodHandles.lookup().lookupClass()).a(52945534313811L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public C_0Z_36() {
      long var1 = a ^ 40025253094252L;
      long var3 = var1 ^ 89317092191177L;
      super(
         a(4929, 1723410591716700702L ^ var1),
         a(8465, 1076965025034485836L ^ var1),
         al.m_7_2479(a(18954, 2224382098274626385L ^ var1), var3),
         a(6914, 876316945160010334L ^ var1)
      );
   }

   public void m_6_380(@NotNull CommandSender param1, String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0Z_36.a J
      // 03: ldc2_w 96392792445186
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 67498282438992
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 14: istore 7
      // 16: aload 2
      // 17: iload 7
      // 19: ifeq 4e
      // 1c: arraylength
      // 1d: bipush 3
      // 1e: if_icmpge 4d
      // 21: goto 28
      // 24: invokestatic me/rerere/matrix/C__/C_0Z_36.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 27: athrow
      // 28: aload 1
      // 29: lload 5
      // 2b: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 2e: bipush 2
      // 2f: anewarray 99
      // 32: dup_x1
      // 33: swap
      // 34: bipush 1
      // 35: swap
      // 36: aastore
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: invokestatic me/rerere/matrix/C__/C_0Z_36.m_4_378 ([Ljava/lang/Object;)Ljava/lang/String;
      // 43: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 48: return
      // 49: invokestatic me/rerere/matrix/C__/C_0Z_36.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4c: athrow
      // 4d: aload 2
      // 4e: bipush 1
      // 4f: aaload
      // 50: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 53: astore 8
      // 55: aload 8
      // 57: iload 7
      // 59: ifeq 67
      // 5c: ifnonnull 7a
      // 5f: goto 66
      // 62: invokestatic me/rerere/matrix/C__/C_0Z_36.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 65: athrow
      // 66: aload 1
      // 67: sipush 13993
      // 6a: ldc2_w 1213836784398755229
      // 6d: lload 3
      // 6e: lxor
      // 6f: invokedynamic a (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0Z_36.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 79: return
      // 7a: new java/util/ArrayList
      // 7d: dup
      // 7e: invokespecial java/util/ArrayList.<init> ()V
      // 81: astore 9
      // 83: bipush 2
      // 84: istore 10
      // 86: iload 10
      // 88: aload 2
      // 89: arraylength
      // 8a: if_icmpge b4
      // 8d: aload 9
      // 8f: getstatic me/rerere/matrix/C__/C_0Z_36.e J
      // 92: l2i
      // 93: aload 2
      // 94: iload 10
      // 96: aaload
      // 97: invokestatic org/bukkit/ChatColor.translateAlternateColorCodes (CLjava/lang/String;)Ljava/lang/String;
      // 9a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 9f: pop
      // a0: iinc 10 1
      // a3: iload 7
      // a5: ifeq d6
      // a8: iload 7
      // aa: ifne 86
      // ad: goto b4
      // b0: invokestatic me/rerere/matrix/C__/C_0Z_36.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b3: athrow
      // b4: aload 8
      // b6: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // b9: ldc " "
      // bb: aload 9
      // bd: invokestatic java/lang/String.join (Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;
      // c0: bipush 2
      // c1: anewarray 99
      // c4: dup_x1
      // c5: swap
      // c6: bipush 1
      // c7: swap
      // c8: aastore
      // c9: dup_x1
      // ca: swap
      // cb: bipush 0
      // cc: swap
      // cd: aastore
      // ce: invokestatic me/rerere/matrix/C__/C_0Z_36.m_1_379 ([Ljava/lang/Object;)Ljava/lang/String;
      // d1: invokeinterface org/bukkit/entity/Player.sendMessage (Ljava/lang/String;)V 2
      // d6: return
      // try (12 -> 18): 19 me/rerere/matrix/_/ls
      // try (15 -> 41): 41 me/rerere/matrix/_/ls
      // try (48 -> 52): 53 me/rerere/matrix/_/ls
      // try (73 -> 87): 88 me/rerere/matrix/_/ls
   }

   public List m_6_381(Object[] var1) {
      return null;
   }

   public static void m_2_382(boolean var0) {
      fd_9_96 = var0;
   }

   public static boolean m_2_383() {
      return fd_9_96;
   }

   public static boolean m_0_384() {
      boolean var0 = m_2_383();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_2_382(false);
      long var5 = a ^ 110300805683789L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[6];
      int var12 = 0;
      String var11 = "×¥{_Nµ\u0001»ìOôTm\u0011\\Â8ZÌóØy\u001eÿL\u0089rkú¨ÆÉ\u000b6\u008có\u0092Å\b\u0005]\u0095cþçRsEo/[\fx±É3\u0084+÷¡\u0092$Ø\u0093u\u0004+=Û\u0095Tró(±\u0011\u0084¯\u009b¼í\u0087\u000b\u0006 |\r3\u0099\u000fº]\u001cwÀ\u0019¥\u0099XøÒs.\u0083\u000fÜ~\t¨\u0082V®\n\u0088\u0018\u0086éãÄ\u0010\u0003<ø×=·\u0006 \u0003ÄV\u0003\u0017À\u0015\u008e\u0080\u008c5";
      int var13 = "×¥{_Nµ\u0001»ìOôTm\u0011\\Â8ZÌóØy\u001eÿL\u0089rkú¨ÆÉ\u000b6\u008có\u0092Å\b\u0005]\u0095cþçRsEo/[\fx±É3\u0084+÷¡\u0092$Ø\u0093u\u0004+=Û\u0095Tró(±\u0011\u0084¯\u009b¼í\u0087\u000b\u0006 |\r3\u0099\u000fº]\u001cwÀ\u0019¥\u0099XøÒs.\u0083\u000fÜ~\t¨\u0082V®\n\u0088\u0018\u0086éãÄ\u0010\u0003<ø×=·\u0006 \u0003ÄV\u0003\u0017À\u0015\u008e\u0080\u008c5"
         .length();
      char var10 = 16;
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
                     c = new String[6];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -5809874244592787068L;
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

                  var11 = "ã\u0014\r9É\u009at\fÊ\u001fMYú\"dóO\u001cè>\u0004L\u009a\u00140h\u0094\u00919\u009c\u00ad{èõE)w«É\u0088ãù£±&¿\u001dt&<PùW\u0003Ø\u0088\u008b'\u0085v0\u0087\u0083i2xZ\u0000\u00ad\u001c\u0011¹\u0007";
                  var13 = "ã\u0014\r9É\u009at\fÊ\u001fMYú\"dóO\u001cè>\u0004L\u009a\u00140h\u0094\u00919\u009c\u00ad{èõE)w«É\u0088ãù£±&¿\u001dt&<PùW\u0003Ø\u0088\u008b'\u0085v0\u0087\u0083i2xZ\u0000\u00ad\u001c\u0011¹\u0007"
                     .length();
                  var10 = 24;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31049;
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
            throw new RuntimeException("me/rerere/matrix/_/0Z", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0Z" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
