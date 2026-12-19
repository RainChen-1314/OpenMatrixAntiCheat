package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public class C_6W_276 {
   public static boolean fd_2_1068;
   public static boolean fd_6_1069;
   private static int[] fd_0_1070;
   private static final long a = aq.a(5513225516906768417L, 8198405509365927037L, MethodHandles.lookup().lookupClass()).a(130488159786468L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public static void m_6_2245(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic me/rerere/matrix/C__/C_6W_276.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 15: istore 3
      // 16: invokestatic org/bukkit/Bukkit.getPluginManager ()Lorg/bukkit/plugin/PluginManager;
      // 19: sipush 23193
      // 1c: ldc2_w 5599948451603350646
      // 1f: lload 1
      // 20: lxor
      // 21: invokedynamic m (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6W_276.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: invokeinterface org/bukkit/plugin/PluginManager.getPlugin (Ljava/lang/String;)Lorg/bukkit/plugin/Plugin; 2
      // 2b: astore 4
      // 2d: aload 4
      // 2f: iload 3
      // 30: ifeq 95
      // 33: ifnull 80
      // 36: goto 3d
      // 39: invokestatic me/rerere/matrix/C__/C_6W_276.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 4
      // 3f: iload 3
      // 40: ifeq 95
      // 43: goto 4a
      // 46: invokestatic me/rerere/matrix/C__/C_6W_276.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 49: athrow
      // 4a: invokeinterface org/bukkit/plugin/Plugin.isEnabled ()Z 1
      // 4f: ifeq 80
      // 52: goto 59
      // 55: invokestatic me/rerere/matrix/C__/C_6W_276.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 58: athrow
      // 59: sipush 24619
      // 5c: ldc2_w 7790140226290790780
      // 5f: lload 1
      // 60: lxor
      // 61: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_6W_276.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: putstatic me/rerere/matrix/C__/C_6W_276.fd_2_1068 Z
      // 69: sipush 1073
      // 6c: ldc2_w 4467335771909806812
      // 6f: lload 1
      // 70: lxor
      // 71: invokedynamic m (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6W_276.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: invokestatic me/rerere/matrix/Matrix.h (Ljava/lang/String;)V
      // 79: goto 80
      // 7c: invokestatic me/rerere/matrix/C__/C_6W_276.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7f: athrow
      // 80: invokestatic org/bukkit/Bukkit.getPluginManager ()Lorg/bukkit/plugin/PluginManager;
      // 83: sipush 1433
      // 86: ldc2_w 3463155270112533367
      // 89: lload 1
      // 8a: lxor
      // 8b: invokedynamic m (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6W_276.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: invokeinterface org/bukkit/plugin/PluginManager.getPlugin (Ljava/lang/String;)Lorg/bukkit/plugin/Plugin; 2
      // 95: astore 5
      // 97: aload 5
      // 99: lload 1
      // 9a: lconst_0
      // 9b: lcmp
      // 9c: ifle af
      // 9f: iload 3
      // a0: ifeq af
      // a3: ifnull f3
      // a6: goto ad
      // a9: invokestatic me/rerere/matrix/C__/C_6W_276.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ac: athrow
      // ad: aload 5
      // af: invokeinterface org/bukkit/plugin/Plugin.isEnabled ()Z 1
      // b4: lload 1
      // b5: lconst_0
      // b6: lcmp
      // b7: ifle e6
      // ba: iload 3
      // bb: ifeq e0
      // be: ifeq f3
      // c1: goto c8
      // c4: invokestatic me/rerere/matrix/C__/C_6W_276.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // c7: athrow
      // c8: sipush 29834
      // cb: ldc2_w 8903222327688439262
      // ce: lload 1
      // cf: lxor
      // d0: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_6W_276.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: putstatic me/rerere/matrix/C__/C_6W_276.fd_6_1069 Z
      // d8: bipush 1
      // d9: goto e0
      // dc: invokestatic me/rerere/matrix/C__/C_6W_276.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // df: athrow
      // e0: putstatic me/rerere/matrix/C__/C_6W_276.fd_2_1068 Z
      // e3: sipush 21563
      // e6: ldc2_w 7904203202750319319
      // e9: lload 1
      // ea: lxor
      // eb: invokedynamic m (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6W_276.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: invokestatic me/rerere/matrix/Matrix.h (Ljava/lang/String;)V
      // f3: return
      // try (22 -> 26): 27 me/rerere/matrix/_/ls
      // try (25 -> 32): 33 me/rerere/matrix/_/ls
      // try (29 -> 37): 38 me/rerere/matrix/_/ls
      // try (35 -> 52): 53 me/rerere/matrix/_/ls
      // try (63 -> 71): 72 me/rerere/matrix/_/ls
      // try (75 -> 83): 84 me/rerere/matrix/_/ls
      // try (82 -> 93): 94 me/rerere/matrix/_/ls
   }

   static {
      long var20 = a ^ 92632045440431L;
      int[] var10000 = new int[4];
      m_6_2247(var10000);
      Cipher var11;
      Cipher var25 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var25.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[4];
      int var16 = 0;
      String var15 = "bu¹Ñ;2§¨öl?D\u0086ÿgs\u008e¾À$\u0091kþ\u008b\u0016ß6\u00904\u0080¸w \n\u00840=\u009e\u009e\u0087êÉ¡\u009ds\u001bÈ\u0003¥\u007f0äß®D.Ç\u0013s\u0084\u0090\u0006êAç";
      int var17 = "bu¹Ñ;2§¨öl?D\u0086ÿgs\u008e¾À$\u0091kþ\u008b\u0016ß6\u00904\u0080¸w \n\u00840=\u009e\u009e\u0087êÉ¡\u009ds\u001bÈ\u0003¥\u007f0äß®D.Ç\u0013s\u0084\u0090\u0006êAç"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var26 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var26.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[4];
                     g = new HashMap(13);
                     Cipher var0;
                     Cipher var28 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var28.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\"Q\u0013Á\\ù\tn8v )QÆì(";
                     int var5 = "\"Q\u0013Á\\ù\tn8v )QÆì(".length();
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
                                    f = new Integer[4];
                                    fd_2_1068 = (boolean)b(9800, 2888512952342762452L ^ var20);
                                    fd_6_1069 = (boolean)b(29968, 3117789012577190031L ^ var20);
                                    return;
                                 }
                                 break;
                              default:
                                 var29[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "h_QMÜ4 |6µÆÖÇ$\u0006\u0082";
                                 var5 = "h_QMÜ4 |6µÆÖÇ$\u0006\u0082".length();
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

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "p\\B*\u0014}N\u0098\u0019\u0083®\u009b?%ÍPå\u008e}Æ\u0007ã\u0011¥1¿sòp<\u009b)\u00adû\u001c/jqô2©ùzÀ\u0099÷Ï[Ê\u000bKËÜ+Z×Ó@gÜ\u008f\u0011ºý8N\u008dèË\"Ï¦\u008cÈ¬N¦¦Ýì4ÑÜ=*ôTò)ÄÆÙsF6ú}Ið\u0093Jo\u0082\n\u0098\u000f çZ½\u0014#ª\u0097\u008f4\u0095k%\u0090N";
                  var17 = "p\\B*\u0014}N\u0098\u0019\u0083®\u009b?%ÍPå\u008e}Æ\u0007ã\u0011¥1¿sòp<\u009b)\u00adû\u001c/jqô2©ùzÀ\u0099÷Ï[Ê\u000bKËÜ+Z×Ó@gÜ\u008f\u0011ºý8N\u008dèË\"Ï¦\u008cÈ¬N¦¦Ýì4ÑÜ=*ôTò)ÄÆÙsF6ú}Ið\u0093Jo\u0082\n\u0098\u000f çZ½\u0014#ª\u0097\u008f4\u0095k%\u0090N"
                     .length();
                  var14 = '@';
                  var24 = -1;
            }

            var26 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   public static boolean m_6_2246(@NotNull Player param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_6W_276.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 09: istore 3
      // 0a: getstatic me/rerere/matrix/C__/C_6W_276.fd_6_1069 Z
      // 0d: iload 3
      // 0e: ifeq 32
      // 11: ifne 24
      // 14: goto 1b
      // 17: invokestatic me/rerere/matrix/C__/C_6W_276.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a: athrow
      // 1b: aload 0
      // 1c: invokestatic me/rerere/matrix/C__/C_2o_165.m_6_1518 (Lorg/bukkit/entity/Player;)Z
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_6W_276.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: invokestatic org/geysermc/floodgate/api/FloodgateApi.getInstance ()Lorg/geysermc/floodgate/api/FloodgateApi;
      // 27: aload 0
      // 28: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 2d: invokeinterface org/geysermc/floodgate/api/FloodgateApi.isFloodgatePlayer (Ljava/util/UUID;)Z 2
      // 32: ireturn
      // try (6 -> 10): 11 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
   }

   public static void m_6_2247(int[] var0) {
      fd_0_1070 = var0;
   }

   public static int[] m_6_2248() {
      return fd_0_1070;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17364;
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
            throw new RuntimeException("me/rerere/matrix/_/6W", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6W" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19565;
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
            throw new RuntimeException("me/rerere/matrix/_/6W", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/6W" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
