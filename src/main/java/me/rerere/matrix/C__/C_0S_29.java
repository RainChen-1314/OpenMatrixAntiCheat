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
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;

public final class C_0S_29 extends C_0n_51 {
   @Nullable
   private final List fd_9_89;
   private static Matrix[] fd_8_90;
   private static final long a = aq.a(-7419193697512703241L, -708000228149107545L, MethodHandles.lookup().lookupClass()).a(234309973993620L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;

   public void m_6_326(@NotNull CommandSender param1, @NotNull String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_0S_29.a J
      // 003: ldc2_w 90864825086476
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 64459753841349
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 27573994599045
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 28437913093146
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 33181893396738
      // 022: lxor
      // 023: lstore 11
      // 025: pop2
      // 026: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 029: istore 13
      // 02b: aload 2
      // 02c: iload 13
      // 02e: ifeq 063
      // 031: arraylength
      // 032: bipush 3
      // 033: if_icmpge 062
      // 036: goto 03d
      // 039: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03c: athrow
      // 03d: aload 1
      // 03e: lload 11
      // 040: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 043: bipush 2
      // 044: anewarray 96
      // 047: dup_x1
      // 048: swap
      // 049: bipush 1
      // 04a: swap
      // 04b: aastore
      // 04c: dup_x2
      // 04d: dup_x2
      // 04e: pop
      // 04f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 052: bipush 0
      // 053: swap
      // 054: aastore
      // 055: invokestatic me/rerere/matrix/C__/C_0S_29.m_9_328 ([Ljava/lang/Object;)Ljava/lang/String;
      // 058: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 05d: return
      // 05e: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 061: athrow
      // 062: aload 2
      // 063: bipush 1
      // 064: aaload
      // 065: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.toIntOrNull (Ljava/lang/String;)Ljava/lang/Integer;
      // 068: dup
      // 069: ifnull 076
      // 06c: invokevirtual java/lang/Integer.intValue ()I
      // 06f: goto 0b1
      // 072: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 075: athrow
      // 076: pop
      // 077: aload 0
      // 078: checkcast me/rerere/matrix/C__/C_0S_29
      // 07b: astore 17
      // 07d: bipush 0
      // 07e: istore 18
      // 080: aload 1
      // 081: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 084: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 087: aload 2
      // 088: bipush 1
      // 089: aaload
      // 08a: lload 5
      // 08c: bipush 4
      // 08d: anewarray 96
      // 090: dup_x2
      // 091: dup_x2
      // 092: pop
      // 093: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 096: bipush 3
      // 097: swap
      // 098: aastore
      // 099: dup_x1
      // 09a: swap
      // 09b: bipush 2
      // 09c: swap
      // 09d: aastore
      // 09e: dup_x1
      // 09f: swap
      // 0a0: bipush 1
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: invokestatic me/rerere/matrix/C__/C_0S_29.m_1_325 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0ab: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0b0: return
      // 0b1: istore 14
      // 0b3: aload 2
      // 0b4: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/ArraysKt.asSequence ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/sequences/Sequence;
      // 0b7: bipush 2
      // 0b8: invokestatic me/rerere/matrix/thirdparty/kotlin/sequences/SequencesKt.drop (Lme/rerere/matrix/thirdparty/kotlin/sequences/Sequence;I)Lme/rerere/matrix/thirdparty/kotlin/sequences/Sequence;
      // 0bb: ldc " "
      // 0bd: checkcast java/lang/CharSequence
      // 0c0: aconst_null
      // 0c1: ldc " "
      // 0c3: checkcast java/lang/CharSequence
      // 0c6: bipush 0
      // 0c7: aconst_null
      // 0c8: aconst_null
      // 0c9: sipush 4828
      // 0cc: ldc2_w 4893933729277583611
      // 0cf: lload 3
      // 0d0: lxor
      // 0d1: invokedynamic b (IJ)I bsm=me/rerere/matrix/C__/C_0S_29.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aconst_null
      // 0d7: invokestatic me/rerere/matrix/thirdparty/kotlin/sequences/SequencesKt.joinToString$default (Lme/rerere/matrix/thirdparty/kotlin/sequences/Sequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
      // 0da: astore 16
      // 0dc: nop
      // 0dd: bipush 0
      // 0de: istore 17
      // 0e0: aload 16
      // 0e2: checkcast java/lang/CharSequence
      // 0e5: astore 18
      // 0e7: bipush 0
      // 0e8: istore 19
      // 0ea: bipush 0
      // 0eb: istore 20
      // 0ed: aload 18
      // 0ef: invokeinterface java/lang/CharSequence.length ()I 1
      // 0f4: bipush 1
      // 0f5: isub
      // 0f6: istore 21
      // 0f8: bipush 0
      // 0f9: istore 22
      // 0fb: iload 20
      // 0fd: iload 21
      // 0ff: if_icmpgt 19b
      // 102: iload 22
      // 104: iload 13
      // 106: ifeq 115
      // 109: ifne 118
      // 10c: goto 113
      // 10f: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 112: athrow
      // 113: iload 20
      // 115: goto 11a
      // 118: iload 21
      // 11a: istore 23
      // 11c: aload 18
      // 11e: iload 23
      // 120: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 125: istore 24
      // 127: bipush 0
      // 128: istore 25
      // 12a: iload 24
      // 12c: sipush 7209
      // 12f: ldc2_w 7575429414969290255
      // 132: lload 3
      // 133: lxor
      // 134: invokedynamic b (IJ)I bsm=me/rerere/matrix/C__/C_0S_29.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.compare (II)I
      // 13c: iload 13
      // 13e: ifeq 14c
      // 141: ifgt 14f
      // 144: goto 14b
      // 147: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 14a: athrow
      // 14b: bipush 1
      // 14c: goto 150
      // 14f: bipush 0
      // 150: istore 24
      // 152: iload 22
      // 154: iload 13
      // 156: ifeq 18d
      // 159: ifne 18b
      // 15c: goto 163
      // 15f: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 162: athrow
      // 163: iload 24
      // 165: iload 13
      // 167: ifeq 17c
      // 16a: goto 171
      // 16d: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 170: athrow
      // 171: ifne 183
      // 174: goto 17b
      // 177: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 17a: athrow
      // 17b: bipush 1
      // 17c: istore 22
      // 17e: iload 13
      // 180: ifne 0fb
      // 183: iinc 20 1
      // 186: iload 13
      // 188: ifne 0fb
      // 18b: iload 24
      // 18d: ifne 193
      // 190: goto 19b
      // 193: iinc 21 -1
      // 196: iload 13
      // 198: ifne 0fb
      // 19b: aload 18
      // 19d: iload 20
      // 19f: iload 21
      // 1a1: bipush 1
      // 1a2: iadd
      // 1a3: invokeinterface java/lang/CharSequence.subSequence (II)Ljava/lang/CharSequence; 3
      // 1a8: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 1ab: astore 15
      // 1ad: aload 1
      // 1ae: aload 15
      // 1b0: invokedynamic run (Lorg/bukkit/command/CommandSender;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/rerere/matrix/C__/C_0S_29.m_6_329 (Lorg/bukkit/command/CommandSender;Ljava/lang/String;)V, ()V ]
      // 1b5: astore 16
      // 1b7: iload 13
      // 1b9: ifeq 30c
      // 1bc: getstatic me/rerere/matrix/misc/compatibility/FoliaSupport.INSTANCE Lme/rerere/matrix/misc/compatibility/FoliaSupport;
      // 1bf: invokevirtual me/rerere/matrix/misc/compatibility/FoliaSupport.isUsingFolia ()Z
      // 1c2: ifeq 2f1
      // 1c5: goto 1cc
      // 1c8: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1cb: athrow
      // 1cc: aload 16
      // 1ce: invokeinterface java/lang/Runnable.run ()V 1
      // 1d3: aload 1
      // 1d4: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 1d7: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 1da: getstatic org/bukkit/ChatColor.WHITE Lorg/bukkit/ChatColor;
      // 1dd: aload 15
      // 1df: astore 17
      // 1e1: astore 30
      // 1e3: astore 29
      // 1e5: astore 28
      // 1e7: astore 27
      // 1e9: bipush 0
      // 1ea: istore 18
      // 1ec: aload 17
      // 1ee: checkcast java/lang/CharSequence
      // 1f1: astore 19
      // 1f3: bipush 0
      // 1f4: istore 20
      // 1f6: bipush 0
      // 1f7: istore 21
      // 1f9: aload 19
      // 1fb: invokeinterface java/lang/CharSequence.length ()I 1
      // 200: bipush 1
      // 201: isub
      // 202: istore 22
      // 204: bipush 0
      // 205: istore 23
      // 207: iload 21
      // 209: iload 22
      // 20b: if_icmpgt 2a7
      // 20e: iload 23
      // 210: iload 13
      // 212: ifeq 221
      // 215: ifne 224
      // 218: goto 21f
      // 21b: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 21e: athrow
      // 21f: iload 21
      // 221: goto 226
      // 224: iload 22
      // 226: istore 24
      // 228: aload 19
      // 22a: iload 24
      // 22c: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 231: istore 25
      // 233: bipush 0
      // 234: istore 26
      // 236: iload 25
      // 238: sipush 6663
      // 23b: ldc2_w 8962640425601640482
      // 23e: lload 3
      // 23f: lxor
      // 240: invokedynamic b (IJ)I bsm=me/rerere/matrix/C__/C_0S_29.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.compare (II)I
      // 248: iload 13
      // 24a: ifeq 258
      // 24d: ifgt 25b
      // 250: goto 257
      // 253: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 256: athrow
      // 257: bipush 1
      // 258: goto 25c
      // 25b: bipush 0
      // 25c: istore 25
      // 25e: iload 23
      // 260: iload 13
      // 262: ifeq 299
      // 265: ifne 297
      // 268: goto 26f
      // 26b: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 26e: athrow
      // 26f: iload 25
      // 271: iload 13
      // 273: ifeq 288
      // 276: goto 27d
      // 279: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 27c: athrow
      // 27d: ifne 28f
      // 280: goto 287
      // 283: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 286: athrow
      // 287: bipush 1
      // 288: istore 23
      // 28a: iload 13
      // 28c: ifne 207
      // 28f: iinc 21 1
      // 292: iload 13
      // 294: ifne 207
      // 297: iload 25
      // 299: ifne 29f
      // 29c: goto 2a7
      // 29f: iinc 22 -1
      // 2a2: iload 13
      // 2a4: ifne 207
      // 2a7: aload 19
      // 2a9: iload 21
      // 2ab: iload 22
      // 2ad: bipush 1
      // 2ae: iadd
      // 2af: invokeinterface java/lang/CharSequence.subSequence (II)Ljava/lang/CharSequence; 3
      // 2b4: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 2b7: astore 31
      // 2b9: aload 27
      // 2bb: lload 7
      // 2bd: aload 28
      // 2bf: aload 29
      // 2c1: aload 30
      // 2c3: aload 31
      // 2c5: bipush 5
      // 2c6: anewarray 96
      // 2c9: dup_x1
      // 2ca: swap
      // 2cb: bipush 4
      // 2cc: swap
      // 2cd: aastore
      // 2ce: dup_x1
      // 2cf: swap
      // 2d0: bipush 3
      // 2d1: swap
      // 2d2: aastore
      // 2d3: dup_x1
      // 2d4: swap
      // 2d5: bipush 2
      // 2d6: swap
      // 2d7: aastore
      // 2d8: dup_x1
      // 2d9: swap
      // 2da: bipush 1
      // 2db: swap
      // 2dc: aastore
      // 2dd: dup_x2
      // 2de: dup_x2
      // 2df: pop
      // 2e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e3: bipush 0
      // 2e4: swap
      // 2e5: aastore
      // 2e6: invokestatic me/rerere/matrix/C__/C_0S_29.m_4_330 ([Ljava/lang/Object;)Ljava/lang/String;
      // 2e9: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 2ee: goto 436
      // 2f1: invokestatic org/bukkit/Bukkit.getScheduler ()Lorg/bukkit/scheduler/BukkitScheduler;
      // 2f4: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 2f7: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 2fa: checkcast org/bukkit/plugin/Plugin
      // 2fd: aload 16
      // 2ff: iload 14
      // 301: i2l
      // 302: getstatic me/rerere/matrix/C__/C_0S_29.h J
      // 305: lmul
      // 306: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTaskLater (Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;J)Lorg/bukkit/scheduler/BukkitTask; 5
      // 30b: pop
      // 30c: aload 1
      // 30d: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 310: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 313: iload 14
      // 315: getstatic org/bukkit/ChatColor.WHITE Lorg/bukkit/ChatColor;
      // 318: aload 15
      // 31a: astore 17
      // 31c: astore 31
      // 31e: istore 30
      // 320: astore 29
      // 322: astore 28
      // 324: astore 27
      // 326: bipush 0
      // 327: istore 18
      // 329: aload 17
      // 32b: checkcast java/lang/CharSequence
      // 32e: astore 19
      // 330: bipush 0
      // 331: istore 20
      // 333: bipush 0
      // 334: istore 21
      // 336: aload 19
      // 338: invokeinterface java/lang/CharSequence.length ()I 1
      // 33d: bipush 1
      // 33e: isub
      // 33f: istore 22
      // 341: bipush 0
      // 342: istore 23
      // 344: iload 21
      // 346: iload 22
      // 348: if_icmpgt 3e4
      // 34b: iload 23
      // 34d: iload 13
      // 34f: ifeq 35e
      // 352: ifne 361
      // 355: goto 35c
      // 358: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 35b: athrow
      // 35c: iload 21
      // 35e: goto 363
      // 361: iload 22
      // 363: istore 24
      // 365: aload 19
      // 367: iload 24
      // 369: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 36e: istore 25
      // 370: bipush 0
      // 371: istore 26
      // 373: iload 25
      // 375: sipush 6663
      // 378: ldc2_w 8962640425601640482
      // 37b: lload 3
      // 37c: lxor
      // 37d: invokedynamic b (IJ)I bsm=me/rerere/matrix/C__/C_0S_29.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.compare (II)I
      // 385: iload 13
      // 387: ifeq 395
      // 38a: ifgt 398
      // 38d: goto 394
      // 390: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 393: athrow
      // 394: bipush 1
      // 395: goto 399
      // 398: bipush 0
      // 399: istore 25
      // 39b: iload 23
      // 39d: iload 13
      // 39f: ifeq 3d6
      // 3a2: ifne 3d4
      // 3a5: goto 3ac
      // 3a8: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3ab: athrow
      // 3ac: iload 25
      // 3ae: iload 13
      // 3b0: ifeq 3c5
      // 3b3: goto 3ba
      // 3b6: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3b9: athrow
      // 3ba: ifne 3cc
      // 3bd: goto 3c4
      // 3c0: invokestatic me/rerere/matrix/C__/C_0S_29.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c3: athrow
      // 3c4: bipush 1
      // 3c5: istore 23
      // 3c7: iload 13
      // 3c9: ifne 344
      // 3cc: iinc 21 1
      // 3cf: iload 13
      // 3d1: ifne 344
      // 3d4: iload 25
      // 3d6: ifne 3dc
      // 3d9: goto 3e4
      // 3dc: iinc 22 -1
      // 3df: iload 13
      // 3e1: ifne 344
      // 3e4: aload 19
      // 3e6: iload 21
      // 3e8: iload 22
      // 3ea: bipush 1
      // 3eb: iadd
      // 3ec: invokeinterface java/lang/CharSequence.subSequence (II)Ljava/lang/CharSequence; 3
      // 3f1: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 3f4: astore 32
      // 3f6: aload 27
      // 3f8: aload 28
      // 3fa: aload 29
      // 3fc: iload 30
      // 3fe: aload 31
      // 400: lload 9
      // 402: aload 32
      // 404: bipush 6
      // 406: anewarray 96
      // 409: dup_x1
      // 40a: swap
      // 40b: bipush 5
      // 40c: swap
      // 40d: aastore
      // 40e: dup_x2
      // 40f: dup_x2
      // 410: pop
      // 411: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 414: bipush 4
      // 415: swap
      // 416: aastore
      // 417: dup_x1
      // 418: swap
      // 419: bipush 3
      // 41a: swap
      // 41b: aastore
      // 41c: dup_x1
      // 41d: swap
      // 41e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 421: bipush 2
      // 422: swap
      // 423: aastore
      // 424: dup_x1
      // 425: swap
      // 426: bipush 1
      // 427: swap
      // 428: aastore
      // 429: dup_x1
      // 42a: swap
      // 42b: bipush 0
      // 42c: swap
      // 42d: aastore
      // 42e: invokestatic me/rerere/matrix/C__/C_0S_29.m_5_331 ([Ljava/lang/Object;)Ljava/lang/String;
      // 431: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 436: return
      // try (24 -> 30): 31 me/rerere/matrix/_/ls
      // try (27 -> 53): 53 me/rerere/matrix/_/ls
      // try (56 -> 63): 63 me/rerere/matrix/_/ls
      // try (146 -> 150): 151 me/rerere/matrix/_/ls
      // try (163 -> 173): 174 me/rerere/matrix/_/ls
      // try (180 -> 184): 185 me/rerere/matrix/_/ls
      // try (183 -> 190): 191 me/rerere/matrix/_/ls
      // try (187 -> 194): 195 me/rerere/matrix/_/ls
      // try (222 -> 227): 228 me/rerere/matrix/_/ls
      // try (261 -> 265): 266 me/rerere/matrix/_/ls
      // try (278 -> 288): 289 me/rerere/matrix/_/ls
      // try (295 -> 299): 300 me/rerere/matrix/_/ls
      // try (298 -> 305): 306 me/rerere/matrix/_/ls
      // try (302 -> 309): 310 me/rerere/matrix/_/ls
      // try (413 -> 417): 418 me/rerere/matrix/_/ls
      // try (430 -> 440): 441 me/rerere/matrix/_/ls
      // try (447 -> 451): 452 me/rerere/matrix/_/ls
      // try (450 -> 457): 458 me/rerere/matrix/_/ls
      // try (454 -> 461): 462 me/rerere/matrix/_/ls
   }

   @Nullable
   public List m_6_327(Object[] var1) {
      return this.fd_9_89;
   }

   public C_0S_29() {
      long var1 = a ^ 81320357880512L;
      super(
         a(16257, 274658709424330120L ^ var1),
         a(54, 236750088120691254L ^ var1),
         a(12467, 1147141927314447031L ^ var1),
         a(17222, 979911008974678339L ^ var1)
      );
   }

   public static void m_6_332(Matrix[] var0) {
      fd_8_90 = var0;
   }

   public static Matrix[] m_6_333() {
      return fd_8_90;
   }

   static {
      long var16 = a ^ 62627491839916L;
      m_6_332(null);
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[9];
      int var23 = 0;
      String var22 = " k\u008c1n³É«\r\tRÏ`\u000f]\u007f\u001f\r\u001cÎ\u009aX[D(3® x½Ò\t°§{d\u0091y<°&\u008a\u0007~+ß:í¨È\r¿¹P÷Ý!wK®\u0010VulÝh!Û|\u008aM³\u0090&Ò\u00adc!ÞÀäK~!\u0095ØÅI\u0091w\u001dHé÷u\u0089Þ\u000fmsG\u0086°\u0084Ç\fÍ\u0084U/Usµ\u000bS+=!°\n\u0099\u0003£gÎÜB\";\u0091Ãú½<^6rz¼\u0083v\u008c=¯é\u0082\u0091%\u001fDfÈAñ\u00838rDG\r\rC×.¥¡\u0016Ú{â(ÚaF¤Ö\u001aOø\u0084\"¤~¯S\u001dÿ\u0003\u0098\t3ã?36Ò/üvþ2\u0090×Ò\u00ad}ý\u0006»\fV\u0018¦\u0096år\u0005«Ú\u0092<Ô\u0007\u0018À\u0013|\u008a\u0001\u001f¥²Ø÷4\u00960ö\u0093Ì\"Ío3Ù\u0000\bÔÿ\u0085\u0093OÏð7/aÌáHòJ2Ì¦L0Z-6j\u001dìrÒÜiÝ3 \u0098\u0085J=b@\u0098Q\u000f,£\u0086ê\u001a$mâQRFQ&\r\u000e\u0019%¦Ë\u001e\u001bØ\u0089äLñ4\u0011(WPm\u0014·\u0003\u008f\u0010\u001cîF\u0007k]r\u0092Ðm7Îoü\u0010Y¸\u007fÑ\u0018\u009bæN½";
      int var24 = " k\u008c1n³É«\r\tRÏ`\u000f]\u007f\u001f\r\u001cÎ\u009aX[D(3® x½Ò\t°§{d\u0091y<°&\u008a\u0007~+ß:í¨È\r¿¹P÷Ý!wK®\u0010VulÝh!Û|\u008aM³\u0090&Ò\u00adc!ÞÀäK~!\u0095ØÅI\u0091w\u001dHé÷u\u0089Þ\u000fmsG\u0086°\u0084Ç\fÍ\u0084U/Usµ\u000bS+=!°\n\u0099\u0003£gÎÜB\";\u0091Ãú½<^6rz¼\u0083v\u008c=¯é\u0082\u0091%\u001fDfÈAñ\u00838rDG\r\rC×.¥¡\u0016Ú{â(ÚaF¤Ö\u001aOø\u0084\"¤~¯S\u001dÿ\u0003\u0098\t3ã?36Ò/üvþ2\u0090×Ò\u00ad}ý\u0006»\fV\u0018¦\u0096år\u0005«Ú\u0092<Ô\u0007\u0018À\u0013|\u008a\u0001\u001f¥²Ø÷4\u00960ö\u0093Ì\"Ío3Ù\u0000\bÔÿ\u0085\u0093OÏð7/aÌáHòJ2Ì¦L0Z-6j\u001dìrÒÜiÝ3 \u0098\u0085J=b@\u0098Q\u000f,£\u0086ê\u001a$mâQRFQ&\r\u000e\u0019%¦Ë\u001e\u001bØ\u0089äLñ4\u0011(WPm\u0014·\u0003\u008f\u0010\u001cîF\u0007k]r\u0092Ðm7Îoü\u0010Y¸\u007fÑ\u0018\u009bæN½"
         .length();
      char var21 = 24;
      int var28 = -1;

      label56:
      while (true) {
         String var29 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var40;
                  if ((var28 += var21) >= var24) {
                     b = var25;
                     c = new String[9];
                     g = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[3];
                     int var8 = 0;
                     String var9 = "ëu×n(7ëçùÚaç'§\u001dÑþ<+?Ó[\u0019Ò";
                     int var10 = "ëu×n(7ëçùÚaç'§\u001dÑþ<+?Ó[\u0019Ò".length();
                     byte var7 = 0;

                     do {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        var10001 = var8++;
                        long var13 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte[] var15 = var5.doFinal(
                           new byte[]{
                              (byte)(var13 >>> 56),
                              (byte)(var13 >>> 48),
                              (byte)(var13 >>> 40),
                              (byte)(var13 >>> 32),
                              (byte)(var13 >>> 24),
                              (byte)(var13 >>> 16),
                              (byte)(var13 >>> 8),
                              (byte)var13
                           }
                        );
                        long var10004 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var47 = -1;
                        var11[var10001] = var10004;
                     } while (var7 < var10);

                     e = var11;
                     f = new Integer[3];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 57347314399362161L;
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
                     long var45 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var38 = -1;
                     h = var45;
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var40;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label56;
                  }

                  var22 = "\u009d\u0007\u009a¹\u0019lb³CÌ6º úNV\u009fT\u008bLüË$\u0081FÆ\u008d&@\u00ad\u0097¬ñýjØ\u0080m¤å#!õ\u0007^}Y¡\u0010°ûz\\ôñÃS»ô\u0004\u008d\u009a·\u0011Õ";
                  var24 = "\u009d\u0007\u009a¹\u0019lb³CÌ6º úNV\u009fT\u008bLüË$\u0081FÆ\u008d&@\u00ad\u0097¬ñýjØ\u0080m¤å#!õ\u0007^}Y¡\u0010°ûz\\ôñÃS»ô\u0004\u008d\u009a·\u0011Õ"
                     .length();
                  var21 = '0';
                  var28 = -1;
            }

            var29 = var22.substring(++var28, var28 + var21);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4277;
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
            throw new RuntimeException("me/rerere/matrix/_/0S", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0S" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6239;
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
            throw new RuntimeException("me/rerere/matrix/_/0S", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/0S" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
