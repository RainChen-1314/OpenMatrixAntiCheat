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

public final class C_0l_49 extends C_0n_51 {
   @Nullable
   private final List fd_9_121;
   private static String[] fd_8_122;
   private static final long a = aq.a(3190902123606988992L, -5299409692620089384L, MethodHandles.lookup().lookupClass()).a(232866406340865L);
   private static final String[] c;
   private static final String[] d;
   private static final Map b = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public void m_6_452(@NotNull CommandSender param1, @NotNull String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0l_49.a J
      // 03: ldc2_w 38465349584397
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 67623184531160
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 38164538670594
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1b: istore 9
      // 1d: aload 2
      // 1e: iload 9
      // 20: ifeq 35
      // 23: arraylength
      // 24: bipush 4
      // 25: if_icmpeq 34
      // 28: goto 2f
      // 2b: invokestatic me/rerere/matrix/C__/C_0l_49.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2e: athrow
      // 2f: return
      // 30: invokestatic me/rerere/matrix/C__/C_0l_49.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 33: athrow
      // 34: aload 2
      // 35: bipush 1
      // 36: aaload
      // 37: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 3a: astore 10
      // 3c: aload 10
      // 3e: iload 9
      // 40: ifeq 4e
      // 43: ifnonnull 70
      // 46: goto 4d
      // 49: invokestatic me/rerere/matrix/C__/C_0l_49.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4c: athrow
      // 4d: aload 1
      // 4e: aload 2
      // 4f: bipush 1
      // 50: aaload
      // 51: lload 5
      // 53: dup2_x1
      // 54: pop2
      // 55: bipush 2
      // 56: anewarray 118
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokestatic me/rerere/matrix/C__/C_0l_49.m_4_455 ([Ljava/lang/Object;)Ljava/lang/String;
      // 6a: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 6f: return
      // 70: getstatic me/rerere/matrix/_/jv.yaw Lme/rerere/matrix/C__/C_1j_99;
      // 73: aload 2
      // 74: bipush 2
      // 75: aaload
      // 76: lload 7
      // 78: dup2_x1
      // 79: pop2
      // 7a: invokevirtual me/rerere/matrix/C__/C_1j_99.m_6_896 (JLjava/lang/String;)Lme/rerere/matrix/_/jv;
      // 7d: dup
      // 7e: ifnonnull 87
      // 81: pop
      // 82: return
      // 83: invokestatic me/rerere/matrix/C__/C_0l_49.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 86: athrow
      // 87: astore 11
      // 89: aload 2
      // 8a: bipush 3
      // 8b: aaload
      // 8c: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 8f: istore 12
      // 91: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 94: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 97: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 9a: astore 13
      // 9c: aload 13
      // 9e: aload 10
      // a0: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // a5: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // a8: astore 14
      // aa: aload 14
      // ac: dup
      // ad: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // b0: invokevirtual me/rerere/matrix/_/mk.m_h_R13 ()Lme/rerere/matrix/_/uj;
      // b3: astore 15
      // b5: aload 13
      // b7: aload 10
      // b9: aload 11
      // bb: iload 12
      // bd: aload 15
      // bf: invokedynamic run (Lme/rerere/matrix/_/uk;Lorg/bukkit/entity/Player;Lme/rerere/matrix/_/jv;ILme/rerere/matrix/_/uj;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/rerere/matrix/C__/C_0l_49.m_6_451 (Lme/rerere/matrix/_/uk;Lorg/bukkit/entity/Player;Lme/rerere/matrix/_/jv;ILme/rerere/matrix/_/uj;)V, ()V ]
      // c4: astore 16
      // c6: invokestatic org/bukkit/Bukkit.getScheduler ()Lorg/bukkit/scheduler/BukkitScheduler;
      // c9: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // cc: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // cf: checkcast org/bukkit/plugin/Plugin
      // d2: aload 16
      // d4: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask (Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask; 3
      // d9: pop
      // da: aload 15
      // dc: aload 14
      // de: aload 11
      // e0: iload 12
      // e2: sipush 23957
      // e5: ldc2_w 2171430114405834963
      // e8: lload 3
      // e9: lxor
      // ea: invokedynamic c (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0l_49.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef: sipush 25792
      // f2: ldc2_w 8603766334830172556
      // f5: lload 3
      // f6: lxor
      // f7: invokedynamic c (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0l_49.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fc: invokevirtual me/rerere/matrix/_/uj.h (Lme/rerere/matrix/_/mk;Lme/rerere/matrix/_/jv;ILjava/lang/String;Ljava/lang/String;)V
      // ff: return
      // try (16 -> 22): 23 me/rerere/matrix/_/ls
      // try (19 -> 26): 26 me/rerere/matrix/_/ls
      // try (33 -> 37): 38 me/rerere/matrix/_/ls
      // try (64 -> 76): 76 me/rerere/matrix/_/ls
   }

   @Nullable
   public List m_6_453(Object[] var1) {
      return this.fd_9_121;
   }

   public C_0l_49() {
      long var1 = a ^ 125784392252923L;
      super(
         a(16238, 8700764838107167196L ^ var1),
         a(30230, 2558936140068450474L ^ var1),
         a(12195, 7900666112310651152L ^ var1),
         a(1649, 1994129783329456330L ^ var1)
      );
      this._/* $VF was: 6 */(new Object[]{true});
   }

   public static void m_6_457(String[] var0) {
      fd_8_122 = var0;
   }

   public static String[] m_6_458() {
      return fd_8_122;
   }

   static {
      String[] var10000 = new String[5];
      m_6_457(var10000);
      long var11 = a ^ 77758284475123L;
      Cipher var13;
      Cipher var24 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[11];
      int var18 = 0;
      String var17 = "×ÿ\u0090øÁÜ\u0096tÛß\u0004ð\u0092Gì®@\u00adç!6Û\u0087OIÒá,\u0097 ÔbÎ9SÂÜ\u0093\u0092óñNÄ\u0084m´*\u0017\u0018\u0016g\u0097ÍN{\u0002.ÌÉ\u000bQõ\u0016\u0097°,«à6×}}\u0087\u0018}Úñ\u0082\u009bè<D\n¿*\u0085mäú\u0091Qäg\u009aw§\u0096\u0013 )\u0093,\u0015\u001fË'\u0005=EZ\u0016Ye\u001aw\u0017\u0099Ç\u0086^ä\u001cQJ\u001f\f\u009eÀ\u0084ÈG\u0010Q\u00067êO¯\u00adVø\u001cnM\u001dì\u0083s8Ká=\u001b^ty\u009aÇ-aÐ[áLÿ<w\u00056]\u009c\u001b\u0016\u008bÿ\\\u0092;\u0010BK{c\u0017ñ\u009fvØ\u0014ë&\u009di\u0095¶\u001e\u0087\u008a¯\u0085\u0015\f^\u0088E@±êI5\u0019D «ÕZÀ¤i\u001bzô®\u0098õ4ía\u0096ùï\u0003\u0085ÐJÓ\u0011\u0095\u0018HK·×÷\u008bðU¥ãg\u0097hnööÑð3êk/Æp\u008azì\u0015Í¹Å\u0080\u0098ÅÍ\u009e\u0003Fõè'\u0001\u0080\u0012®»ÝL£Ùl@¶ö8À³\u000e¦\u009ddú5Ç¬ßñ¸´MÕÙÄrô\u0087\u0096\u000e´¿¾Õ\u0007j\r.Þý[;ìsâ\u0097cPÊ\u0090N\u001d1ô\u009e\u0095z\u009f\u0090\u0013v§Ðè|W.ÉE±\u001a!T\u0002\u0090q\u009f\u0015MÏÅ³Ä\u0003íðTVi¯Eò½äã3\u0012qk2\u008fD»ãÊRÂÉT\u0091\u001d5\u0010dK\u001b'¬¸\u0014\u009b)-8zé\u0003ÌÝ";
      int var19 = "×ÿ\u0090øÁÜ\u0096tÛß\u0004ð\u0092Gì®@\u00adç!6Û\u0087OIÒá,\u0097 ÔbÎ9SÂÜ\u0093\u0092óñNÄ\u0084m´*\u0017\u0018\u0016g\u0097ÍN{\u0002.ÌÉ\u000bQõ\u0016\u0097°,«à6×}}\u0087\u0018}Úñ\u0082\u009bè<D\n¿*\u0085mäú\u0091Qäg\u009aw§\u0096\u0013 )\u0093,\u0015\u001fË'\u0005=EZ\u0016Ye\u001aw\u0017\u0099Ç\u0086^ä\u001cQJ\u001f\f\u009eÀ\u0084ÈG\u0010Q\u00067êO¯\u00adVø\u001cnM\u001dì\u0083s8Ká=\u001b^ty\u009aÇ-aÐ[áLÿ<w\u00056]\u009c\u001b\u0016\u008bÿ\\\u0092;\u0010BK{c\u0017ñ\u009fvØ\u0014ë&\u009di\u0095¶\u001e\u0087\u008a¯\u0085\u0015\f^\u0088E@±êI5\u0019D «ÕZÀ¤i\u001bzô®\u0098õ4ía\u0096ùï\u0003\u0085ÐJÓ\u0011\u0095\u0018HK·×÷\u008bðU¥ãg\u0097hnööÑð3êk/Æp\u008azì\u0015Í¹Å\u0080\u0098ÅÍ\u009e\u0003Fõè'\u0001\u0080\u0012®»ÝL£Ùl@¶ö8À³\u000e¦\u009ddú5Ç¬ßñ¸´MÕÙÄrô\u0087\u0096\u000e´¿¾Õ\u0007j\r.Þý[;ìsâ\u0097cPÊ\u0090N\u001d1ô\u009e\u0095z\u009f\u0090\u0013v§Ðè|W.ÉE±\u001a!T\u0002\u0090q\u009f\u0015MÏÅ³Ä\u0003íðTVi¯Eò½äã3\u0012qk2\u008fD»ãÊRÂÉT\u0091\u001d5\u0010dK\u001b'¬¸\u0014\u009b)-8zé\u0003ÌÝ"
         .length();
      char var16 = '0';
      int var23 = -1;

      label45:
      while (true) {
         String var25 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var34 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var34;
                  if ((var23 += var16) >= var19) {
                     c = var20;
                     d = new String[11];
                     g = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var27.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "Tÿé\u008f¼\u0014\u001eè\u009c\u0091Î|\u000fôoÿ";
                     int var5 = "Tÿé\u008f¼\u0014\u001eè\u009c\u0091Î|\u000fôoÿ".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var39 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var34;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "\f7*\u0081\u0084\u000b#4ï\u0083×Í\u0094´úÄ¬\u0011L³)\u0003\u0007\t¿®jRÄí÷â²N»Ò³ÅÈÊ\u0010$T¥\u007f\u007fXcZ\u008e^}\u009fÍ\u007fOò";
                  var19 = "\f7*\u0081\u0084\u000b#4ï\u0083×Í\u0094´úÄ¬\u0011L³)\u0003\u0007\t¿®jRÄí÷â²N»Ò³ÅÈÊ\u0010$T¥\u007f\u007fXcZ\u008e^}\u009fÍ\u007fOò"
                     .length();
                  var16 = '(';
                  var23 = -1;
            }

            var25 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5940;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])b.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               b.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/0l", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("me/rerere/matrix/_/0l" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30445;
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
            throw new RuntimeException("me/rerere/matrix/_/0l", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/0l" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
