package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.a_;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public class C_1L_80 {
   private static Field fd_2_224;
   private static final String[] fd_6_225;
   private static Matrix[] fd_0_226;
   private static final long a = aq.a(-4872196846657847394L, 7748879272674514751L, MethodHandles.lookup().lookupClass()).a(65408113679305L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public static String m_6_729(@NotNull Set var0, Player var1) {
      ArrayList var2 = new ArrayList(var0);
      var2.remove(var1);
      return ((Player)var2.get(new Random().nextInt(var2.size()))).getName();
   }

   public static int m_6_R0(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 1
      // 015: pop
      // 016: getstatic me/rerere/matrix/C__/C_1L_80.a J
      // 019: lload 1
      // 01a: lxor
      // 01b: lstore 1
      // 01c: lload 1
      // 01d: dup2
      // 01e: ldc2_w 51423925473315
      // 021: lxor
      // 022: lstore 4
      // 024: dup2
      // 025: ldc2_w 98300224867477
      // 028: lxor
      // 029: lstore 6
      // 02b: dup2
      // 02c: ldc2_w 65097242137115
      // 02f: lxor
      // 030: lstore 8
      // 032: dup2
      // 033: ldc2_w 19703840357071
      // 036: lxor
      // 037: lstore 10
      // 039: pop2
      // 03a: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 03d: istore 12
      // 03f: invokestatic org/bukkit/Bukkit.isPrimaryThread ()Z
      // 042: iload 12
      // 044: ifne 094
      // 047: ifeq 068
      // 04a: goto 051
      // 04d: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 050: athrow
      // 051: iload 3
      // 052: iload 12
      // 054: ifne 096
      // 057: goto 05e
      // 05a: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05d: athrow
      // 05e: ifeq 095
      // 061: goto 068
      // 064: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 067: athrow
      // 068: sipush 10700
      // 06b: ldc2_w 9114599977006021771
      // 06e: lload 1
      // 06f: lxor
      // 070: invokedynamic f (IJ)I bsm=me/rerere/matrix/C__/C_1L_80.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: new java/util/Random
      // 078: dup
      // 079: invokespecial java/util/Random.<init> ()V
      // 07c: sipush 15277
      // 07f: ldc2_w 9016740934685372131
      // 082: lload 1
      // 083: lxor
      // 084: invokedynamic f (IJ)I bsm=me/rerere/matrix/C__/C_1L_80.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: invokevirtual java/util/Random.nextInt (I)I
      // 08c: iadd
      // 08d: goto 094
      // 090: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 093: athrow
      // 094: ireturn
      // 095: bipush -1
      // 096: istore 13
      // 098: getstatic me/rerere/matrix/C__/C_1L_80.fd_2_224 Ljava/lang/reflect/Field;
      // 09b: invokevirtual java/lang/reflect/Field.getType ()Ljava/lang/Class;
      // 09e: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 0a1: iload 12
      // 0a3: ifne 151
      // 0a6: if_acmpne 136
      // 0a9: goto 0b0
      // 0ac: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0af: athrow
      // 0b0: getstatic me/rerere/matrix/C__/C_1L_80.fd_2_224 Ljava/lang/reflect/Field;
      // 0b3: aconst_null
      // 0b4: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0b7: checkcast java/lang/Integer
      // 0ba: invokevirtual java/lang/Integer.intValue ()I
      // 0bd: istore 13
      // 0bf: iload 12
      // 0c1: lload 1
      // 0c2: lconst_0
      // 0c3: lcmp
      // 0c4: iflt 0cc
      // 0c7: ifne 121
      // 0ca: iload 13
      // 0cc: bipush -1
      // 0cd: if_icmpne 113
      // 0d0: goto 0d7
      // 0d3: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d6: athrow
      // 0d7: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 0da: invokestatic org/bukkit/Bukkit.getVersion ()Ljava/lang/String;
      // 0dd: lload 4
      // 0df: bipush 2
      // 0e0: anewarray 4
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 1
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: bipush 0
      // 0ef: swap
      // 0f0: aastore
      // 0f1: invokestatic me/rerere/matrix/C__/C_1L_80.m_1_734 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0f4: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 0f7: bipush 1
      // 0f8: lload 8
      // 0fa: bipush 2
      // 0fb: anewarray 4
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 1
      // 105: swap
      // 106: aastore
      // 107: dup_x1
      // 108: swap
      // 109: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: invokestatic me/rerere/matrix/C__/C_1L_80.m_6_R0 ([Ljava/lang/Object;)I
      // 112: ireturn
      // 113: getstatic me/rerere/matrix/C__/C_1L_80.fd_2_224 Ljava/lang/reflect/Field;
      // 116: aconst_null
      // 117: iload 13
      // 119: bipush 1
      // 11a: iadd
      // 11b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11e: invokevirtual java/lang/reflect/Field.set (Ljava/lang/Object;Ljava/lang/Object;)V
      // 121: goto 1ab
      // 124: astore 14
      // 126: aload 14
      // 128: invokevirtual java/lang/IllegalAccessException.printStackTrace ()V
      // 12b: iload 12
      // 12d: lload 1
      // 12e: lconst_0
      // 12f: lcmp
      // 130: iflt 1ad
      // 133: ifeq 1ab
      // 136: getstatic me/rerere/matrix/C__/C_1L_80.fd_2_224 Ljava/lang/reflect/Field;
      // 139: invokevirtual java/lang/reflect/Field.getType ()Ljava/lang/Class;
      // 13c: iload 12
      // 13e: ifne 15b
      // 141: goto 148
      // 144: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 147: athrow
      // 148: ldc java/util/concurrent/atomic/AtomicInteger
      // 14a: goto 151
      // 14d: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 150: athrow
      // 151: if_acmpne 17c
      // 154: getstatic me/rerere/matrix/C__/C_1L_80.fd_2_224 Ljava/lang/reflect/Field;
      // 157: aconst_null
      // 158: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 15b: checkcast java/util/concurrent/atomic/AtomicInteger
      // 15e: astore 14
      // 160: aload 14
      // 162: invokevirtual java/util/concurrent/atomic/AtomicInteger.incrementAndGet ()I
      // 165: istore 13
      // 167: goto 1ab
      // 16a: astore 14
      // 16c: aload 14
      // 16e: invokevirtual java/lang/IllegalAccessException.printStackTrace ()V
      // 171: iload 12
      // 173: lload 1
      // 174: lconst_0
      // 175: lcmp
      // 176: iflt 1ad
      // 179: ifeq 1ab
      // 17c: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 17f: getstatic me/rerere/matrix/C__/C_1L_80.fd_2_224 Ljava/lang/reflect/Field;
      // 182: invokevirtual java/lang/reflect/Field.getType ()Ljava/lang/Class;
      // 185: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 188: lload 6
      // 18a: dup2_x1
      // 18b: pop2
      // 18c: bipush 2
      // 18d: anewarray 4
      // 190: dup_x1
      // 191: swap
      // 192: bipush 1
      // 193: swap
      // 194: aastore
      // 195: dup_x2
      // 196: dup_x2
      // 197: pop
      // 198: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19b: bipush 0
      // 19c: swap
      // 19d: aastore
      // 19e: invokestatic me/rerere/matrix/C__/C_1L_80.m_0_730 ([Ljava/lang/Object;)Ljava/lang/String;
      // 1a1: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 1a4: goto 1ab
      // 1a7: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1aa: athrow
      // 1ab: iload 13
      // 1ad: iload 12
      // 1af: lload 1
      // 1b0: lconst_0
      // 1b1: lcmp
      // 1b2: ifle 1b9
      // 1b5: ifne 205
      // 1b8: bipush -1
      // 1b9: if_icmpne 203
      // 1bc: goto 1c3
      // 1bf: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c2: athrow
      // 1c3: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 1c6: invokestatic org/bukkit/Bukkit.getVersion ()Ljava/lang/String;
      // 1c9: lload 10
      // 1cb: bipush 2
      // 1cc: anewarray 4
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 0
      // 1db: swap
      // 1dc: aastore
      // 1dd: invokestatic me/rerere/matrix/C__/C_1L_80.m_4_728 ([Ljava/lang/Object;)Ljava/lang/String;
      // 1e0: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 1e3: bipush 1
      // 1e4: lload 8
      // 1e6: bipush 2
      // 1e7: anewarray 4
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f0: bipush 1
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1f8: bipush 0
      // 1f9: swap
      // 1fa: aastore
      // 1fb: invokestatic me/rerere/matrix/C__/C_1L_80.m_6_R0 ([Ljava/lang/Object;)I
      // 1fe: ireturn
      // 1ff: invokestatic me/rerere/matrix/C__/C_1L_80.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 202: athrow
      // 203: iload 13
      // 205: ireturn
      // try (91 -> 100): 101 java/lang/IllegalAccessException
      // try (76 -> 82): 83 java/lang/IllegalAccessException
      // try (51 -> 70): 71 java/lang/IllegalAccessException
      // try (45 -> 52): 53 java/lang/IllegalAccessException
      // try (41 -> 48): 49 java/lang/IllegalAccessException
      // try (38 -> 42): 43 java/lang/IllegalAccessException
      // try (85 -> 140): 149 java/lang/IllegalAccessException
      // try (141 -> 148): 149 java/lang/IllegalAccessException
      // try (158 -> 166): 167 java/lang/IllegalAccessException
      // try (150 -> 162): 163 java/lang/IllegalAccessException
      // try (170 -> 178): 179 java/lang/IllegalAccessException
      // try (180 -> 211): 212 java/lang/IllegalAccessException
      // try (214 -> 223): 224 java/lang/IllegalAccessException
      // try (221 -> 264): 264 java/lang/IllegalAccessException
   }

   public static UUID m_6_R1(Object[] var0) {
      String var3 = (String)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      long var4 = var1 ^ 70651617599543L;
      return UUID.nameUUIDFromBytes(m_2_735(new Object[]{var3, var4}).getBytes());
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @NotNull
   public static String m_6_R2(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      int var4 = 5 + new Random().nextInt(b(10505, 2508272142552345828L ^ var1));
      int var10000 = sb.m_2_3534();
      StringBuilder var5 = new StringBuilder();
      int var6 = 0;
      int var3 = var10000;

      label30:
      while (true) {
         if (var6 < var4) {
            try {
               var10 = var5.append(fd_6_225[new Random().nextInt(fd_6_225.length)]);
               if (var3 == 0) {
                  break;
               }

               var6++;
            } catch (ls var8) {
               throw a(var8);
            }

            do {
               try {
                  if (var3 != 0) {
                     continue label30;
                  }
               } catch (ls var7) {
                  throw a(var7);
               }
            } while (var1 < 0L);
         }

         var10 = var5;
         break;
      }

      return var10.toString();
   }

   static {
      long var20 = a ^ 86190291285733L;
      long var22 = (var20 ^ 23877091764179L) >>> 8;
      int var24 = (int)((var20 ^ 23877091764179L) << 56 >>> 56);
      m_6_736(null);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[9];
      int var16 = 0;
      String var15 = "µ¯¯ß\u0086-v\u0080äõ\u0095yæ.ÑÕH\u001b3\u0096`Î8ô S.´]Y\u008cpü\u0000ÙÄ²\u008fä^Í\u0081oã\u0091\u008aù\u0097\u0006\u0084_Ó·\u0014Z'¤HÂ\u0001\u0006X¼\u009c&\u0085d\u009e¡tð¬a\u008báïü\u009fC§º\u008d\u000bi{Ï=èc\u000b\u009fÓðreÃ\\\u0015)O¡ª\u0012»\u007fÍº\u001cÊù\u001ddó¶='¿æ\u008båw~\u0094{\u0017í)\u007f{Ï\u0018\u009eg\u008dN\u0006¶GH\u001aÔ\u000b=Ý\u0090\u001e\u0098Ó6\fw\u0012¦\u0016\u0095H÷\u009a\u0013¡>Â\u0097á\u0098\u009aA4¦\u0084x\u0013\u008c\u0090S»è]üü[\u0007=î\u0013\u009dâêLÏ\u0017îÈî\n\u0097\r%\u001d ¿\u0016{Ù¬U (gÖ&\u0004Ö\b\u0019hú\u0018~Ñcn\u001fa-8j£(\u0010TÕ#C\u001eàKÕ)$6$¾\u001f~\u0005\u009cÃ\båetqÍ\u000e\u007f@òï½\u001b>m\u0089·º\u00ad\u009cY\u0010ÿ#º¦:³\u0093N^Ý6\u0015^_\u0097\u0017";
      int var17 = "µ¯¯ß\u0086-v\u0080äõ\u0095yæ.ÑÕH\u001b3\u0096`Î8ô S.´]Y\u008cpü\u0000ÙÄ²\u008fä^Í\u0081oã\u0091\u008aù\u0097\u0006\u0084_Ó·\u0014Z'¤HÂ\u0001\u0006X¼\u009c&\u0085d\u009e¡tð¬a\u008báïü\u009fC§º\u008d\u000bi{Ï=èc\u000b\u009fÓðreÃ\\\u0015)O¡ª\u0012»\u007fÍº\u001cÊù\u001ddó¶='¿æ\u008båw~\u0094{\u0017í)\u007f{Ï\u0018\u009eg\u008dN\u0006¶GH\u001aÔ\u000b=Ý\u0090\u001e\u0098Ó6\fw\u0012¦\u0016\u0095H÷\u009a\u0013¡>Â\u0097á\u0098\u009aA4¦\u0084x\u0013\u008c\u0090S»è]üü[\u0007=î\u0013\u009dâêLÏ\u0017îÈî\n\u0097\r%\u001d ¿\u0016{Ù¬U (gÖ&\u0004Ö\b\u0019hú\u0018~Ñcn\u001fa-8j£(\u0010TÕ#C\u001eàKÕ)$6$¾\u001f~\u0005\u009cÃ\båetqÍ\u000e\u007f@òï½\u001b>m\u0089·º\u00ad\u009cY\u0010ÿ#º¦:³\u0093N^Ý6\u0015^_\u0097\u0017"
         .length();
      char var14 = 24;
      int var34 = -1;

      label92:
      while (true) {
         String var36 = var15.substring(++var34, var34 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var36.getBytes("ISO-8859-1"));
            String var48 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var48;
                  if ((var34 += var14) >= var17) {
                     b = var18;
                     c = new String[9];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[24];
                     int var3 = 0;
                     String var4 = "8^?ØÓõ«QÑ\u00ad|rO,ì\u001ba>Î\u0007H\u008cdv\u001e®ÌKZôuqBE\u001aèÑHN3Ø\u0088nj\u0085\u0095<ô\u0083@B\rÜÎ\u008e\u0099Ø\u008f\u0004\u008e'Å\u0094ÔwÛá^ÖÖÛK\r°F\u0098xö\u0081>«Àæ\u0092$×\u0099zps÷Øh\u001c§¹§~J:ÒÞ«²\u009d\u0094ñ*Jþ\u0091iíÃÔgÂ6\u0015\u0015ÜÀCÏ×\u0097z\u008d\t`;gÈ^ÕfÑ6ÖKÕk8ÂâJhë}%\u001b\u009aÚA\u0005Â»ð\u0098;|¨$\u0087º¯GÎ2AÅìa\u007f\u0088e";
                     int var5 = "8^?ØÓõ«QÑ\u00ad|rO,ì\u001ba>Î\u0007H\u008cdv\u001e®ÌKZôuqBE\u001aèÑHN3Ø\u0088nj\u0085\u0095<ô\u0083@B\rÜÎ\u008e\u0099Ø\u008f\u0004\u008e'Å\u0094ÔwÛá^ÖÖÛK\r°F\u0098xö\u0081>«Àæ\u0092$×\u0099zps÷Øh\u001c§¹§~J:ÒÞ«²\u009d\u0094ñ*Jþ\u0091iíÃÔgÂ6\u0015\u0015ÜÀCÏ×\u0097z\u008d\t`;gÈ^ÕfÑ6ÖKÕk8ÂâJhë}%\u001b\u009aÚA\u0005Â»ð\u0098;|¨$\u0087º¯GÎ2AÅìa\u007f\u0088e"
                        .length();
                     byte var2 = 0;

                     label74:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var39 = var6;
                        var10001 = var3++;
                        long var52 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var8 = var52;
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
                           long var57 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var55) {
                              case 0:
                                 var39[var10001] = var57;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[24];
                                    String[] var40 = new String[b(18607, 7996461093175877775L ^ var20)];
                                    var40[0] = "a";
                                    var40[1] = "b";
                                    var40[2] = "c";
                                    var40[3] = "d";
                                    var40[4] = "e";
                                    var40[5] = "f";
                                    var40[b(634, 5414959731810904671L ^ var20)] = "g";
                                    var40[b(24881, 5718875464729315594L ^ var20)] = "h";
                                    var40[b(15666, 3342714796378526995L ^ var20)] = "i";
                                    var40[b(86, 3301844312530692201L ^ var20)] = "j";
                                    var40[b(1063, 8113395170084465668L ^ var20)] = "k";
                                    var40[b(25386, 8889621627909753622L ^ var20)] = "l";
                                    var40[b(11833, 7251870279697139227L ^ var20)] = "m";
                                    var40[b(2088, 4005328226174214147L ^ var20)] = "n";
                                    var40[b(16030, 8879799350335084214L ^ var20)] = "o";
                                    var40[b(28887, 5764108232423856366L ^ var20)] = "p";
                                    var40[b(10445, 5395389567066931427L ^ var20)] = "q";
                                    var40[b(10573, 7709417410062516585L ^ var20)] = "r";
                                    var40[b(16338, 3376546182948853758L ^ var20)] = "s";
                                    var40[b(26745, 5467492760446746689L ^ var20)] = "t";
                                    var40[b(2192, 8271323881967231159L ^ var20)] = "u";
                                    var40[b(15365, 7993817884707263544L ^ var20)] = "v";
                                    var40[b(12507, 7634222934333626593L ^ var20)] = "w";
                                    var40[b(7106, 8721510646142153711L ^ var20)] = "x";
                                    var40[b(21881, 7017346678291070279L ^ var20)] = "y";
                                    var40[b(4401, 5819625867603720472L ^ var20)] = "z";
                                    fd_6_225 = var40;

                                    try {
                                       Class var25 = Class.forName(
                                          a_.a(
                                             w.z(w.width)
                                                ? C_21_115.m_6_983(a(26492, 4108090096067279385L ^ var20), var22, (byte)var24)
                                                : C_21_115.m_6_983(a(891, 3779722214302031389L ^ var20), var22, (byte)var24)
                                          )
                                       );
                                       if (w.z(w.width)) {
                                          Field var26 = var25.getDeclaredField(a_.c(var25, a(19355, 2465957464205416185L ^ var20)));
                                          var26.setAccessible(true);
                                          fd_2_224 = var26;
                                       } else {
                                          for (Field var29 : var25.getDeclaredFields()) {
                                             try {
                                                if (var29.getType().equals(AtomicInteger.class)) {
                                                   var29.setAccessible(true);
                                                   fd_2_224 = var29;
                                                   break;
                                                }
                                             } catch (ClassNotFoundException var30) {
                                                throw a(var30);
                                             }
                                          }
                                       }
                                    } catch (ClassNotFoundException | NoSuchFieldException var31) {
                                       var31.printStackTrace();
                                    }

                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var57;
                                 if (var2 < var5) {
                                    continue label74;
                                 }

                                 var4 = "y9pÙA:\u0011s¤\u0080ÄØ³\u0091NÞ";
                                 var5 = "y9pÙA:\u0011s¤\u0080ÄØ³\u0091NÞ".length();
                                 var2 = 0;
                           }

                           byte var46 = var2;
                           var2 += 8;
                           var7 = var4.substring(var46, var2).getBytes("ISO-8859-1");
                           var39 = var6;
                           var10001 = var3++;
                           var52 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var34);
                  break;
               default:
                  var18[var16++] = var48;
                  if ((var34 += var14) < var17) {
                     var14 = var15.charAt(var34);
                     continue label92;
                  }

                  var15 = "\u0082\u008c-°\u00905\u0018ºÊÊ7`÷B«5dg ]YF¡Ä\u0012oe! \u00adYp'ý³\b3mm\u0080¨~\u0004\u001a\u00ad\u0010\u0016¹ \u0002¤\u0000á\u001bþN(\u009f»\u0081:©å\u008fEÔyäcÎÈ&\u0014Ù\u007fä`dÿ|\u0018";
                  var17 = "\u0082\u008c-°\u00905\u0018ºÊÊ7`÷B«5dg ]YF¡Ä\u0012oe! \u00adYp'ý³\b3mm\u0080¨~\u0004\u001a\u00ad\u0010\u0016¹ \u0002¤\u0000á\u001bþN(\u009f»\u0081:©å\u008fEÔyäcÎÈ&\u0014Ù\u007fä`dÿ|\u0018"
                     .length();
                  var14 = '0';
                  var34 = -1;
            }

            var36 = var15.substring(++var34, var34 + var14);
            var10001 = 0;
         }
      }
   }

   public static void m_6_736(Matrix[] var0) {
      fd_0_226 = var0;
   }

   public static Matrix[] m_6_737() {
      return fd_0_226;
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14749;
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
            throw new RuntimeException("me/rerere/matrix/_/1L", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/1L" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3287;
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
            throw new RuntimeException("me/rerere/matrix/_/1L", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/1L" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
