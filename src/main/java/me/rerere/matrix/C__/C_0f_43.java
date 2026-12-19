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
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;

public final class C_0f_43 extends C_0n_51 {
   @Nullable
   private final List fd_9_104;
   private static boolean fd_8_105;
   private static final long a = aq.a(-5095740235189556383L, -2335476097455186371L, MethodHandles.lookup().lookupClass()).a(57803273177006L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public void m_6_403(@NotNull CommandSender param1, @NotNull String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_0f_43.a J
      // 003: ldc2_w 2615399111018
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 31075450499246
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 140216462101520
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 124489937193533
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 56811414863499
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 75022091824970
      // 029: lxor
      // 02a: lstore 13
      // 02c: pop2
      // 02d: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 030: istore 15
      // 032: aload 2
      // 033: iload 15
      // 035: ifeq 06a
      // 038: arraylength
      // 039: bipush 2
      // 03a: if_icmpge 069
      // 03d: goto 044
      // 040: invokestatic me/rerere/matrix/C__/C_0f_43.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 043: athrow
      // 044: aload 1
      // 045: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 048: lload 11
      // 04a: bipush 2
      // 04b: anewarray 55
      // 04e: dup_x2
      // 04f: dup_x2
      // 050: pop
      // 051: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 054: bipush 1
      // 055: swap
      // 056: aastore
      // 057: dup_x1
      // 058: swap
      // 059: bipush 0
      // 05a: swap
      // 05b: aastore
      // 05c: invokestatic me/rerere/matrix/C__/C_0f_43.m_4_405 ([Ljava/lang/Object;)Ljava/lang/String;
      // 05f: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 064: return
      // 065: invokestatic me/rerere/matrix/C__/C_0f_43.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 068: athrow
      // 069: aload 2
      // 06a: bipush 1
      // 06b: aaload
      // 06c: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 06f: astore 16
      // 071: aload 16
      // 073: iload 15
      // 075: ifeq 083
      // 078: ifnonnull 0a3
      // 07b: goto 082
      // 07e: invokestatic me/rerere/matrix/C__/C_0f_43.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 081: athrow
      // 082: aload 1
      // 083: lload 13
      // 085: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 088: bipush 2
      // 089: anewarray 55
      // 08c: dup_x1
      // 08d: swap
      // 08e: bipush 1
      // 08f: swap
      // 090: aastore
      // 091: dup_x2
      // 092: dup_x2
      // 093: pop
      // 094: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 097: bipush 0
      // 098: swap
      // 099: aastore
      // 09a: invokestatic me/rerere/matrix/C__/C_0f_43.m_9_406 ([Ljava/lang/Object;)Ljava/lang/String;
      // 09d: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0a2: return
      // 0a3: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 0a6: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 0a9: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0ac: aload 16
      // 0ae: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 0b3: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 0b6: dup
      // 0b7: ifnonnull 0e5
      // 0ba: pop
      // 0bb: aload 0
      // 0bc: checkcast me/rerere/matrix/C__/C_0f_43
      // 0bf: astore 18
      // 0c1: bipush 0
      // 0c2: istore 19
      // 0c4: aload 1
      // 0c5: lload 7
      // 0c7: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 0ca: bipush 2
      // 0cb: anewarray 55
      // 0ce: dup_x1
      // 0cf: swap
      // 0d0: bipush 1
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9: bipush 0
      // 0da: swap
      // 0db: aastore
      // 0dc: invokestatic me/rerere/matrix/C__/C_0f_43.m_5_407 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0df: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0e4: return
      // 0e5: astore 17
      // 0e7: aload 17
      // 0e9: invokevirtual me/rerere/matrix/_/mk.m_h_R13 ()Lme/rerere/matrix/_/uj;
      // 0ec: lload 9
      // 0ee: bipush 1
      // 0ef: anewarray 55
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f8: bipush 0
      // 0f9: swap
      // 0fa: aastore
      // 0fb: invokevirtual me/rerere/matrix/_/uj.m_6_R0 ([Ljava/lang/Object;)V
      // 0fe: aload 1
      // 0ff: lload 5
      // 101: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 104: bipush 2
      // 105: anewarray 55
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 1
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: invokestatic me/rerere/matrix/C__/C_0f_43.m_1_404 ([Ljava/lang/Object;)Ljava/lang/String;
      // 119: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 11e: return
      // try (28 -> 34): 35 me/rerere/matrix/_/ls
      // try (31 -> 57): 57 me/rerere/matrix/_/ls
      // try (64 -> 68): 69 me/rerere/matrix/_/ls
   }

   public C_0f_43() {
      long var1 = a ^ 91552403570912L;
      super(
         a(5166, 3547453667867977639L ^ var1),
         a(2248, 3730344493615184709L ^ var1),
         a(11415, 2745660078914363163L ^ var1),
         a(13502, 1584731742932223796L ^ var1)
      );
   }

   @Nullable
   public List m_6_408(Object[] var1) {
      return this.fd_9_104;
   }

   public static void m_2_409(boolean var0) {
      fd_8_105 = var0;
   }

   public static boolean m_2_410() {
      return fd_8_105;
   }

   public static boolean m_0_411() {
      boolean var0 = m_2_410();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_2_409(false);
      long var0 = a ^ 104859171339659L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "Û\u0018Y£\u0085]\u0084G\u008clx¦<äh0\u0084ór¡`ä\u001a©Ú^\u001dç\u009c\u0006G¿0G\u009dp>:FK\u0095t\u0018É7\u0083\u0018Ü:*£^Ô\u0099¢\u008b¡T\u0012¡«äw\u008a\u0081ç§ÁLÂã\u0017%\u0016«¯}õ³`Ø k\u001cO\u009a\fí\u0093zcbt¼Î°ä·Í© ¶ÚÐ\u0080eÙ\buþ\u0081\u009f38\u0010F\u001aöÑhñqk\u008a\u001a<V\u0084\u0093\u00ad\u0004X¥çq>á\u0096\u00aduò|*®\u001b\u0087'\u0086\u0098(tÐÃ4<$\u009døÛlx\u0004È áÒ}\u0001Ã\u0097,\u0013\u0096ç²´\u0010í ¾\u0017êÅ+úÊ,D¾\u0093\u001b\u001b\u0002ÕÎë\u0096½ø\u009cçGæj®¾Z\u009eÛÆl´Tà?\u009d\u0096äÃw@¡\u0000¨%\u001eMøÑôò=\u0003Û\u0082£ÝÐ\u0089\u00858\u000b/\u0010ý¥è<É\u008a\u001b³ímp¼¡\nwá\nëÏ@t/%\u0013S\u0007M¹{a@µ``p\u009awc$y ";
      int var8 = "Û\u0018Y£\u0085]\u0084G\u008clx¦<äh0\u0084ór¡`ä\u001a©Ú^\u001dç\u009c\u0006G¿0G\u009dp>:FK\u0095t\u0018É7\u0083\u0018Ü:*£^Ô\u0099¢\u008b¡T\u0012¡«äw\u008a\u0081ç§ÁLÂã\u0017%\u0016«¯}õ³`Ø k\u001cO\u009a\fí\u0093zcbt¼Î°ä·Í© ¶ÚÐ\u0080eÙ\buþ\u0081\u009f38\u0010F\u001aöÑhñqk\u008a\u001a<V\u0084\u0093\u00ad\u0004X¥çq>á\u0096\u00aduò|*®\u001b\u0087'\u0086\u0098(tÐÃ4<$\u009døÛlx\u0004È áÒ}\u0001Ã\u0097,\u0013\u0096ç²´\u0010í ¾\u0017êÅ+úÊ,D¾\u0093\u001b\u001b\u0002ÕÎë\u0096½ø\u009cçGæj®¾Z\u009eÛÆl´Tà?\u009d\u0096äÃw@¡\u0000¨%\u001eMøÑôò=\u0003Û\u0082£ÝÐ\u0089\u00858\u000b/\u0010ý¥è<É\u008a\u001b³ímp¼¡\nwá\nëÏ@t/%\u0013S\u0007M¹{a@µ``p\u009awc$y "
         .length();
      char var5 = ' ';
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
                     c = new String[8];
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

                  var6 = "\u0093}%Ùµ42aj\u009bjëV\u0018øÓ\u0007¶\u008eîg\u0013>\u0010\u0006|È¥\u0014×\u0016ó9fj¯´,°tÄ\u0006t\u001c\u0091Oã\u0001\u007f[Hýo\u009d[\\\u001e\u0003ÉaüÄ\u001eÝ 8j´v¶>U\u008b#ez\u0018p±Î##\u0005 ¬.»\r\u000b\u000f ËÇ®Ñ8§";
                  var8 = "\u0093}%Ùµ42aj\u009bjëV\u0018øÓ\u0007¶\u008eîg\u0013>\u0010\u0006|È¥\u0014×\u0016ó9fj¯´,°tÄ\u0006t\u001c\u0091Oã\u0001\u007f[Hýo\u009d[\\\u001e\u0003ÉaüÄ\u001eÝ 8j´v¶>U\u008b#ez\u0018p±Î##\u0005 ¬.»\r\u000b\u000f ËÇ®Ñ8§"
                     .length();
                  var5 = '@';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16504;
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
            throw new RuntimeException("me/rerere/matrix/_/0f", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0f" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
