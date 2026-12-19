package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.kotlin.TuplesKt;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_2q_167 implements C_0B_12 {
   @NotNull
   private final ArrayList fd_6_572;
   private static int fd_2_573;
   private static final long a = aq.a(-9055014282517936587L, -8436049665022197632L, MethodHandles.lookup().lookupClass()).a(230607988580597L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public C_2y_175 m_6_1530(@NotNull C_0r_55 param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: lload 2
      // 001: dup2
      // 002: ldc2_w 118658972221608
      // 005: lxor
      // 006: lstore 4
      // 008: dup2
      // 009: ldc2_w 114546206082920
      // 00c: lxor
      // 00d: lstore 6
      // 00f: dup2
      // 010: ldc2_w 26574937609824
      // 013: lxor
      // 014: lstore 8
      // 016: dup2
      // 017: ldc2_w 8928501397642
      // 01a: lxor
      // 01b: lstore 10
      // 01d: dup2
      // 01e: ldc2_w 112126436958713
      // 021: lxor
      // 022: lstore 12
      // 024: dup2
      // 025: ldc2_w 101735487201679
      // 028: lxor
      // 029: lstore 14
      // 02b: dup2
      // 02c: ldc2_w 95678089245660
      // 02f: lxor
      // 030: lstore 16
      // 032: pop2
      // 033: aload 1
      // 034: bipush 0
      // 035: anewarray 4
      // 038: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/_/mk;
      // 03b: invokevirtual me/rerere/matrix/_/mk.m_h_R10 ()Lme/rerere/matrix/_/gl;
      // 03e: aload 1
      // 03f: bipush 0
      // 040: anewarray 4
      // 043: invokevirtual me/rerere/matrix/C__/C_0r_55.m_0_R0 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 046: invokevirtual me/rerere/matrix/_/gl.h (Lorg/bukkit/Location;)Z
      // 049: istore 19
      // 04b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 04e: aload 1
      // 04f: bipush 0
      // 050: anewarray 4
      // 053: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/_/mk;
      // 056: invokevirtual me/rerere/matrix/_/mk.m_h_R10 ()Lme/rerere/matrix/_/gl;
      // 059: aload 1
      // 05a: bipush 0
      // 05b: anewarray 4
      // 05e: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 061: invokevirtual me/rerere/matrix/_/gl.h (Lorg/bukkit/Location;)Z
      // 064: istore 20
      // 066: istore 18
      // 068: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 06b: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 06e: invokevirtual me/rerere/matrix/Matrix.m_h_R13 ()Lme/rerere/matrix/_/nm;
      // 071: invokevirtual me/rerere/matrix/_/nm.h ()Lme/rerere/matrix/_/e;
      // 074: aload 1
      // 075: bipush 0
      // 076: anewarray 4
      // 079: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/_/mk;
      // 07c: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 07f: checkcast org/bukkit/entity/LivingEntity
      // 082: invokeinterface me/rerere/matrix/_/e.h (Lorg/bukkit/entity/LivingEntity;)F 2
      // 087: fstore 21
      // 089: iload 19
      // 08b: iload 18
      // 08d: ifeq 09c
      // 090: ifeq 0af
      // 093: goto 09a
      // 096: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 099: athrow
      // 09a: iload 20
      // 09c: iload 18
      // 09e: ifeq 0ac
      // 0a1: ifne 0af
      // 0a4: goto 0ab
      // 0a7: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 0aa: athrow
      // 0ab: bipush 1
      // 0ac: goto 0b0
      // 0af: bipush 0
      // 0b0: istore 22
      // 0b2: aload 1
      // 0b3: bipush 0
      // 0b4: anewarray 4
      // 0b7: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/_/mk;
      // 0ba: invokevirtual me/rerere/matrix/_/mk.m_h_R2 ()Lme/rerere/matrix/_/dl;
      // 0bd: aload 1
      // 0be: bipush 0
      // 0bf: anewarray 4
      // 0c2: invokevirtual me/rerere/matrix/C__/C_0r_55.m_2_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0c5: lload 8
      // 0c7: dup2_x1
      // 0c8: pop2
      // 0c9: invokevirtual me/rerere/matrix/_/dl.m_6_2614 (JLorg/bukkit/util/Vector;)Lme/rerere/matrix/C__/C_6i_289;
      // 0cc: astore 23
      // 0ce: aload 1
      // 0cf: bipush 0
      // 0d0: anewarray 4
      // 0d3: invokevirtual me/rerere/matrix/C__/C_0r_55.m_2_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0d6: invokevirtual org/bukkit/util/Vector.lengthSquared ()D
      // 0d9: dstore 24
      // 0db: dload 24
      // 0dd: dconst_0
      // 0de: dcmpl
      // 0df: iload 18
      // 0e1: lload 2
      // 0e2: lconst_0
      // 0e3: lcmp
      // 0e4: iflt 103
      // 0e7: ifeq 101
      // 0ea: ifle 12b
      // 0ed: goto 0f4
      // 0f0: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 0f3: athrow
      // 0f4: dload 24
      // 0f6: ldc2_w 0.03
      // 0f9: dcmpg
      // 0fa: goto 101
      // 0fd: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 100: athrow
      // 101: iload 18
      // 103: ifeq 12a
      // 106: ifge 12b
      // 109: goto 110
      // 10c: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 10f: athrow
      // 110: aload 23
      // 112: new org/bukkit/util/Vector
      // 115: dup
      // 116: dconst_0
      // 117: dconst_0
      // 118: dconst_0
      // 119: invokespecial org/bukkit/util/Vector.<init> (DDD)V
      // 11c: aconst_null
      // 11d: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 120: invokevirtual me/rerere/matrix/C__/C_6i_289.add (Ljava/lang/Object;)Z
      // 123: goto 12a
      // 126: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 129: athrow
      // 12a: pop
      // 12b: aload 0
      // 12c: aload 1
      // 12d: bipush 1
      // 12e: anewarray 4
      // 131: dup_x1
      // 132: swap
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: invokespecial me/rerere/matrix/C__/C_2q_167.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_6i_289;
      // 139: astore 26
      // 13b: iload 19
      // 13d: ifeq 191
      // 140: ldc 0.91
      // 142: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 145: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 148: invokevirtual me/rerere/matrix/Matrix.m_h_R13 ()Lme/rerere/matrix/_/nm;
      // 14b: invokevirtual me/rerere/matrix/_/nm.h ()Lme/rerere/matrix/_/e;
      // 14e: aload 1
      // 14f: bipush 0
      // 150: anewarray 4
      // 153: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/_/mk;
      // 156: aload 1
      // 157: bipush 0
      // 158: anewarray 4
      // 15b: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/_/mk;
      // 15e: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 161: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 166: aload 1
      // 167: bipush 0
      // 168: anewarray 4
      // 16b: invokevirtual me/rerere/matrix/C__/C_0r_55.m_0_R0 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 16e: bipush 4
      // 16f: anewarray 4
      // 172: dup_x1
      // 173: swap
      // 174: bipush 3
      // 175: swap
      // 176: aastore
      // 177: dup_x1
      // 178: swap
      // 179: bipush 2
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x1
      // 17d: swap
      // 17e: bipush 1
      // 17f: swap
      // 180: aastore
      // 181: dup_x1
      // 182: swap
      // 183: bipush 0
      // 184: swap
      // 185: aastore
      // 186: invokestatic me/rerere/matrix/_/rb.m_2_R1 ([Ljava/lang/Object;)F
      // 189: fmul
      // 18a: goto 193
      // 18d: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 190: athrow
      // 191: ldc 0.91
      // 193: fstore 27
      // 195: ldc_w 0.16277136
      // 198: fload 27
      // 19a: fload 27
      // 19c: fmul
      // 19d: fload 27
      // 19f: fmul
      // 1a0: fdiv
      // 1a1: fstore 28
      // 1a3: bipush 0
      // 1a4: anewarray 4
      // 1a7: invokestatic me/rerere/matrix/C__/C_06_7.m_6_151 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_6i_289;
      // 1aa: astore 30
      // 1ac: bipush 0
      // 1ad: istore 31
      // 1af: new java/util/ArrayList
      // 1b2: dup
      // 1b3: invokespecial java/util/ArrayList.<init> ()V
      // 1b6: astore 32
      // 1b8: new me/rerere/matrix/C__/C_11_66
      // 1bb: dup
      // 1bc: aload 32
      // 1be: invokespecial me/rerere/matrix/C__/C_11_66.<init> (Ljava/util/ArrayList;)V
      // 1c1: astore 33
      // 1c3: aload 30
      // 1c5: bipush 0
      // 1c6: anewarray 4
      // 1c9: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // 1cc: checkcast java/lang/Iterable
      // 1cf: astore 34
      // 1d1: bipush 0
      // 1d2: istore 35
      // 1d4: aload 34
      // 1d6: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 1db: astore 36
      // 1dd: aload 36
      // 1df: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1e4: ifeq 2a7
      // 1e7: aload 36
      // 1e9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1ee: astore 37
      // 1f0: aload 37
      // 1f2: astore 38
      // 1f4: bipush 0
      // 1f5: istore 39
      // 1f7: aload 33
      // 1f9: aload 38
      // 1fb: checkcast java/lang/Boolean
      // 1fe: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 201: istore 40
      // 203: checkcast me/rerere/matrix/C__/C_6Q_270
      // 206: astore 42
      // 208: bipush 0
      // 209: istore 43
      // 20b: iload 18
      // 20d: lload 2
      // 20e: lconst_0
      // 20f: lcmp
      // 210: iflt 218
      // 213: ifeq 2ae
      // 216: iload 19
      // 218: lload 2
      // 219: lconst_0
      // 21a: lcmp
      // 21b: iflt 236
      // 21e: iload 18
      // 220: ifeq 236
      // 223: goto 22a
      // 226: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 229: athrow
      // 22a: ifeq 27a
      // 22d: goto 234
      // 230: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 233: athrow
      // 234: iload 40
      // 236: ifeq 246
      // 239: fload 21
      // 23b: ldc_w 1.3
      // 23e: fmul
      // 23f: goto 248
      // 242: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 245: athrow
      // 246: fload 21
      // 248: fstore 45
      // 24a: aload 42
      // 24c: fload 45
      // 24e: fload 28
      // 250: fmul
      // 251: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 254: bipush 1
      // 255: anewarray 4
      // 258: dup_x1
      // 259: swap
      // 25a: bipush 0
      // 25b: swap
      // 25c: aastore
      // 25d: invokeinterface me/rerere/matrix/C__/C_6Q_270.m_6_2169 ([Ljava/lang/Object;)V 2
      // 262: iload 18
      // 264: lload 2
      // 265: lconst_0
      // 266: lcmp
      // 267: ifle 2a4
      // 26a: ifne 29f
      // 26d: ldc_w "FhlW1b"
      // 270: invokestatic me/rerere/matrix/Matrix.m_6_50 (Ljava/lang/String;)V
      // 273: goto 27a
      // 276: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 279: athrow
      // 27a: aload 42
      // 27c: iload 40
      // 27e: ifeq 28b
      // 281: ldc_w 0.02
      // 284: goto 28e
      // 287: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 28a: athrow
      // 28b: ldc_w 0.025999999
      // 28e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 291: bipush 1
      // 292: anewarray 4
      // 295: dup_x1
      // 296: swap
      // 297: bipush 0
      // 298: swap
      // 299: aastore
      // 29a: invokeinterface me/rerere/matrix/C__/C_6Q_270.m_6_2169 ([Ljava/lang/Object;)V 2
      // 29f: nop
      // 2a0: nop
      // 2a1: nop
      // 2a2: iload 18
      // 2a4: ifne 1dd
      // 2a7: lload 2
      // 2a8: lconst_0
      // 2a9: lcmp
      // 2aa: iflt 2ae
      // 2ad: nop
      // 2ae: new me/rerere/matrix/C__/C_6i_289
      // 2b1: dup
      // 2b2: aload 32
      // 2b4: checkcast java/util/List
      // 2b7: invokespecial me/rerere/matrix/C__/C_6i_289.<init> (Ljava/util/List;)V
      // 2ba: astore 29
      // 2bc: iload 22
      // 2be: lload 2
      // 2bf: lconst_0
      // 2c0: lcmp
      // 2c1: ifle 2c8
      // 2c4: ifeq 3cd
      // 2c7: bipush 0
      // 2c8: anewarray 4
      // 2cb: invokestatic me/rerere/matrix/C__/C_06_7.m_6_151 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_6i_289;
      // 2ce: astore 31
      // 2d0: bipush 0
      // 2d1: istore 32
      // 2d3: aload 31
      // 2d5: bipush 0
      // 2d6: anewarray 4
      // 2d9: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // 2dc: checkcast java/lang/Iterable
      // 2df: astore 33
      // 2e1: bipush 0
      // 2e2: istore 38
      // 2e4: aload 33
      // 2e6: astore 39
      // 2e8: new java/util/ArrayList
      // 2eb: dup
      // 2ec: aload 33
      // 2ee: sipush 1181
      // 2f1: ldc2_w 4049495600371317719
      // 2f4: lload 2
      // 2f5: lxor
      // 2f6: invokedynamic z (IJ)I bsm=me/rerere/matrix/C__/C_2q_167.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
      // 2fe: invokespecial java/util/ArrayList.<init> (I)V
      // 301: checkcast java/util/Collection
      // 304: astore 40
      // 306: bipush 0
      // 307: istore 42
      // 309: aload 39
      // 30b: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 310: astore 43
      // 312: aload 43
      // 314: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 319: ifeq 3a2
      // 31c: aload 43
      // 31e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 323: astore 45
      // 325: aload 40
      // 327: aload 45
      // 329: checkcast java/lang/Boolean
      // 32c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 32f: istore 46
      // 331: astore 62
      // 333: bipush 0
      // 334: istore 47
      // 336: iload 18
      // 338: lload 2
      // 339: lconst_0
      // 33a: lcmp
      // 33b: iflt 343
      // 33e: ifeq 3ec
      // 341: iload 46
      // 343: ifeq 388
      // 346: goto 34d
      // 349: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 34c: athrow
      // 34d: ldc_w 0.017453292
      // 350: aload 1
      // 351: bipush 0
      // 352: anewarray 4
      // 355: invokevirtual me/rerere/matrix/C__/C_0r_55.m_2_R3 ([Ljava/lang/Object;)F
      // 358: fmul
      // 359: fstore 48
      // 35b: fload 48
      // 35d: f2d
      // 35e: invokestatic java/lang/Math.sin (D)D
      // 361: d2f
      // 362: fneg
      // 363: ldc_w 0.2
      // 366: fmul
      // 367: fstore 49
      // 369: fload 48
      // 36b: f2d
      // 36c: invokestatic java/lang/Math.cos (D)D
      // 36f: d2f
      // 370: ldc_w 0.2
      // 373: fmul
      // 374: fstore 50
      // 376: fload 49
      // 378: f2d
      // 379: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37c: fload 50
      // 37e: f2d
      // 37f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 382: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 385: goto 393
      // 388: dconst_0
      // 389: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 38c: dconst_0
      // 38d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 390: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 393: nop
      // 394: aload 62
      // 396: swap
      // 397: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 39c: pop
      // 39d: iload 18
      // 39f: ifne 312
      // 3a2: aload 40
      // 3a4: checkcast java/util/List
      // 3a7: nop
      // 3a8: checkcast java/util/Collection
      // 3ab: astore 64
      // 3ad: new java/util/ArrayList
      // 3b0: dup
      // 3b1: aload 64
      // 3b3: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 3b6: checkcast java/util/List
      // 3b9: astore 65
      // 3bb: new me/rerere/matrix/C__/C_6i_289
      // 3be: dup
      // 3bf: aload 65
      // 3c1: invokespecial me/rerere/matrix/C__/C_6i_289.<init> (Ljava/util/List;)V
      // 3c4: lload 2
      // 3c5: lconst_0
      // 3c6: lcmp
      // 3c7: ifle 323
      // 3ca: goto 3ea
      // 3cd: getstatic me/rerere/matrix/C__/C_6i_289.fd_2_1103 Lme/rerere/matrix/C__/C_6Y_278;
      // 3d0: bipush 1
      // 3d1: anewarray 339
      // 3d4: astore 31
      // 3d6: aload 31
      // 3d8: bipush 0
      // 3d9: dconst_0
      // 3da: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3dd: dconst_0
      // 3de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e1: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 3e4: aastore
      // 3e5: aload 31
      // 3e7: invokevirtual me/rerere/matrix/C__/C_6Y_278.m_6_2250 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_6i_289;
      // 3ea: astore 30
      // 3ec: aload 29
      // 3ee: astore 32
      // 3f0: bipush 0
      // 3f1: istore 33
      // 3f3: new java/util/ArrayList
      // 3f6: dup
      // 3f7: invokespecial java/util/ArrayList.<init> ()V
      // 3fa: astore 34
      // 3fc: aload 32
      // 3fe: bipush 0
      // 3ff: anewarray 4
      // 402: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // 405: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 40a: astore 35
      // 40c: aload 35
      // 40e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 413: ifeq 504
      // 416: aload 35
      // 418: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 41d: astore 36
      // 41f: aload 26
      // 421: bipush 0
      // 422: anewarray 4
      // 425: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // 428: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 42d: astore 37
      // 42f: aload 37
      // 431: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 436: ifeq 40c
      // 439: aload 37
      // 43b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 440: astore 38
      // 442: aload 34
      // 444: aload 36
      // 446: aload 38
      // 448: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 44b: astore 39
      // 44d: checkcast java/lang/Number
      // 450: invokevirtual java/lang/Number.floatValue ()F
      // 453: fstore 40
      // 455: astore 62
      // 457: bipush 0
      // 458: istore 42
      // 45a: aload 39
      // 45c: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // 45f: checkcast java/lang/Number
      // 462: invokevirtual java/lang/Number.floatValue ()F
      // 465: fstore 43
      // 467: aload 39
      // 469: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component2 ()Ljava/lang/Object;
      // 46c: checkcast java/lang/Number
      // 46f: invokevirtual java/lang/Number.floatValue ()F
      // 472: fstore 45
      // 474: aload 0
      // 475: fload 45
      // 477: ldc_w 0.98
      // 47a: fmul
      // 47b: fload 43
      // 47d: ldc_w 0.98
      // 480: fmul
      // 481: fload 40
      // 483: aload 1
      // 484: bipush 0
      // 485: anewarray 4
      // 488: invokevirtual me/rerere/matrix/C__/C_0r_55.m_2_R3 ([Ljava/lang/Object;)F
      // 48b: lload 14
      // 48d: dup2_x1
      // 48e: pop2
      // 48f: bipush 5
      // 490: anewarray 4
      // 493: dup_x1
      // 494: swap
      // 495: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 498: bipush 4
      // 499: swap
      // 49a: aastore
      // 49b: dup_x2
      // 49c: dup_x2
      // 49d: pop
      // 49e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a1: bipush 3
      // 4a2: swap
      // 4a3: aastore
      // 4a4: dup_x1
      // 4a5: swap
      // 4a6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4a9: bipush 2
      // 4aa: swap
      // 4ab: aastore
      // 4ac: dup_x1
      // 4ad: swap
      // 4ae: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b1: bipush 1
      // 4b2: swap
      // 4b3: aastore
      // 4b4: dup_x1
      // 4b5: swap
      // 4b6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b9: bipush 0
      // 4ba: swap
      // 4bb: aastore
      // 4bc: invokespecial me/rerere/matrix/C__/C_2q_167.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 4bf: fload 43
      // 4c1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c4: fload 45
      // 4c6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c9: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 4cc: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 4cf: aload 62
      // 4d1: swap
      // 4d2: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 4d5: pop
      // 4d6: iload 18
      // 4d8: lload 2
      // 4d9: lconst_0
      // 4da: lcmp
      // 4db: ifle 436
      // 4de: ifeq 41f
      // 4e1: iload 18
      // 4e3: lload 2
      // 4e4: lconst_0
      // 4e5: lcmp
      // 4e6: ifle 436
      // 4e9: lload 2
      // 4ea: lconst_0
      // 4eb: lcmp
      // 4ec: iflt 4f4
      // 4ef: ifeq 504
      // 4f2: iload 18
      // 4f4: ifne 42f
      // 4f7: lload 2
      // 4f8: lconst_0
      // 4f9: lcmp
      // 4fa: iflt 4d6
      // 4fd: goto 504
      // 500: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 503: athrow
      // 504: new me/rerere/matrix/C__/C_6i_289
      // 507: dup
      // 508: aload 34
      // 50a: checkcast java/util/List
      // 50d: invokespecial me/rerere/matrix/C__/C_6i_289.<init> (Ljava/util/List;)V
      // 510: astore 31
      // 512: aload 30
      // 514: astore 33
      // 516: bipush 0
      // 517: istore 34
      // 519: new java/util/ArrayList
      // 51c: dup
      // 51d: invokespecial java/util/ArrayList.<init> ()V
      // 520: astore 35
      // 522: aload 33
      // 524: bipush 0
      // 525: anewarray 4
      // 528: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // 52b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 530: astore 36
      // 532: aload 36
      // 534: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 539: ifeq 60a
      // 53c: aload 36
      // 53e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 543: astore 37
      // 545: aload 31
      // 547: bipush 0
      // 548: anewarray 4
      // 54b: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // 54e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 553: astore 38
      // 555: aload 38
      // 557: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 55c: ifeq 532
      // 55f: aload 38
      // 561: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 566: astore 39
      // 568: aload 35
      // 56a: aload 37
      // 56c: aload 39
      // 56e: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 571: astore 40
      // 573: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 576: astore 42
      // 578: astore 62
      // 57a: bipush 0
      // 57b: istore 43
      // 57d: aload 40
      // 57f: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // 582: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 585: astore 45
      // 587: aload 40
      // 589: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component2 ()Ljava/lang/Object;
      // 58c: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 58f: astore 46
      // 591: aload 42
      // 593: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 596: checkcast java/lang/Number
      // 599: invokevirtual java/lang/Number.doubleValue ()D
      // 59c: aload 45
      // 59e: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 5a1: checkcast java/lang/Number
      // 5a4: invokevirtual java/lang/Number.doubleValue ()D
      // 5a7: dadd
      // 5a8: dstore 47
      // 5aa: aload 42
      // 5ac: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // 5af: checkcast java/lang/Number
      // 5b2: invokevirtual java/lang/Number.doubleValue ()D
      // 5b5: aload 45
      // 5b7: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // 5ba: checkcast java/lang/Number
      // 5bd: invokevirtual java/lang/Number.doubleValue ()D
      // 5c0: dadd
      // 5c1: dstore 49
      // 5c3: dload 47
      // 5c5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5c8: dload 49
      // 5ca: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5cd: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 5d0: aload 46
      // 5d2: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 5d5: aload 62
      // 5d7: swap
      // 5d8: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 5db: pop
      // 5dc: iload 18
      // 5de: lload 2
      // 5df: lconst_0
      // 5e0: lcmp
      // 5e1: iflt 55c
      // 5e4: ifeq 545
      // 5e7: iload 18
      // 5e9: lload 2
      // 5ea: lconst_0
      // 5eb: lcmp
      // 5ec: iflt 55c
      // 5ef: lload 2
      // 5f0: lconst_0
      // 5f1: lcmp
      // 5f2: iflt 5fa
      // 5f5: ifeq 618
      // 5f8: iload 18
      // 5fa: ifne 555
      // 5fd: lload 2
      // 5fe: lconst_0
      // 5ff: lcmp
      // 600: iflt 5dc
      // 603: goto 60a
      // 606: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 609: athrow
      // 60a: new me/rerere/matrix/C__/C_6i_289
      // 60d: dup
      // 60e: aload 35
      // 610: checkcast java/util/List
      // 613: invokespecial me/rerere/matrix/C__/C_6i_289.<init> (Ljava/util/List;)V
      // 616: astore 32
      // 618: aload 23
      // 61a: astore 34
      // 61c: bipush 0
      // 61d: istore 35
      // 61f: new java/util/ArrayList
      // 622: dup
      // 623: invokespecial java/util/ArrayList.<init> ()V
      // 626: astore 36
      // 628: aload 34
      // 62a: bipush 0
      // 62b: anewarray 4
      // 62e: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // 631: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 636: astore 37
      // 638: aload 37
      // 63a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 63f: ifeq 710
      // 642: aload 37
      // 644: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 649: astore 38
      // 64b: aload 32
      // 64d: bipush 0
      // 64e: anewarray 4
      // 651: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // 654: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 659: astore 39
      // 65b: aload 39
      // 65d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 662: ifeq 638
      // 665: aload 39
      // 667: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 66c: astore 40
      // 66e: aload 36
      // 670: aload 38
      // 672: aload 40
      // 674: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 677: astore 42
      // 679: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 67c: astore 43
      // 67e: astore 62
      // 680: bipush 0
      // 681: istore 45
      // 683: aload 42
      // 685: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // 688: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 68b: astore 46
      // 68d: aload 42
      // 68f: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component2 ()Ljava/lang/Object;
      // 692: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 695: astore 47
      // 697: aload 43
      // 699: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 69c: checkcast org/bukkit/util/Vector
      // 69f: invokevirtual org/bukkit/util/Vector.getX ()D
      // 6a2: aload 46
      // 6a4: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 6a7: checkcast java/lang/Number
      // 6aa: invokevirtual java/lang/Number.doubleValue ()D
      // 6ad: dadd
      // 6ae: dstore 48
      // 6b0: aload 43
      // 6b2: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 6b5: checkcast org/bukkit/util/Vector
      // 6b8: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 6bb: aload 46
      // 6bd: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // 6c0: checkcast java/lang/Number
      // 6c3: invokevirtual java/lang/Number.doubleValue ()D
      // 6c6: dadd
      // 6c7: dstore 50
      // 6c9: dload 48
      // 6cb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6ce: dload 50
      // 6d0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6d3: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 6d6: aload 47
      // 6d8: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 6db: aload 62
      // 6dd: swap
      // 6de: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 6e1: pop
      // 6e2: iload 18
      // 6e4: lload 2
      // 6e5: lconst_0
      // 6e6: lcmp
      // 6e7: ifle 662
      // 6ea: ifeq 64b
      // 6ed: iload 18
      // 6ef: lload 2
      // 6f0: lconst_0
      // 6f1: lcmp
      // 6f2: iflt 662
      // 6f5: lload 2
      // 6f6: lconst_0
      // 6f7: lcmp
      // 6f8: iflt 700
      // 6fb: ifeq 71e
      // 6fe: iload 18
      // 700: ifne 65b
      // 703: lload 2
      // 704: lconst_0
      // 705: lcmp
      // 706: iflt 6e2
      // 709: goto 710
      // 70c: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 70f: athrow
      // 710: new me/rerere/matrix/C__/C_6i_289
      // 713: dup
      // 714: aload 36
      // 716: checkcast java/util/List
      // 719: invokespecial me/rerere/matrix/C__/C_6i_289.<init> (Ljava/util/List;)V
      // 71c: astore 33
      // 71e: aload 33
      // 720: astore 35
      // 722: bipush 0
      // 723: istore 36
      // 725: aload 35
      // 727: bipush 0
      // 728: anewarray 4
      // 72b: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // 72e: checkcast java/lang/Iterable
      // 731: astore 37
      // 733: bipush 0
      // 734: istore 43
      // 736: aload 37
      // 738: astore 45
      // 73a: new java/util/ArrayList
      // 73d: dup
      // 73e: aload 37
      // 740: sipush 20494
      // 743: ldc2_w 978706348479409990
      // 746: lload 2
      // 747: lxor
      // 748: invokedynamic z (IJ)I bsm=me/rerere/matrix/C__/C_2q_167.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74d: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
      // 750: invokespecial java/util/ArrayList.<init> (I)V
      // 753: checkcast java/util/Collection
      // 756: astore 46
      // 758: bipush 0
      // 759: istore 47
      // 75b: aload 45
      // 75d: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 762: astore 48
      // 764: aload 48
      // 766: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 76b: ifeq 7f2
      // 76e: aload 48
      // 770: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 775: astore 49
      // 777: aload 46
      // 779: aload 49
      // 77b: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 77e: astore 50
      // 780: iload 18
      // 782: ifeq 801
      // 785: astore 62
      // 787: bipush 0
      // 788: istore 51
      // 78a: aload 50
      // 78c: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // 78f: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 792: astore 52
      // 794: aload 50
      // 796: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component2 ()Ljava/lang/Object;
      // 799: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 79c: astore 53
      // 79e: new org/bukkit/util/Vector
      // 7a1: dup
      // 7a2: aload 1
      // 7a3: bipush 0
      // 7a4: anewarray 4
      // 7a7: invokevirtual me/rerere/matrix/C__/C_0r_55.m_0_R0 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 7aa: invokevirtual org/bukkit/Location.getX ()D
      // 7ad: aload 52
      // 7af: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 7b2: checkcast java/lang/Number
      // 7b5: invokevirtual java/lang/Number.doubleValue ()D
      // 7b8: dadd
      // 7b9: aload 1
      // 7ba: bipush 0
      // 7bb: anewarray 4
      // 7be: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 7c1: invokevirtual org/bukkit/Location.getY ()D
      // 7c4: aload 1
      // 7c5: bipush 0
      // 7c6: anewarray 4
      // 7c9: invokevirtual me/rerere/matrix/C__/C_0r_55.m_0_R0 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 7cc: invokevirtual org/bukkit/Location.getZ ()D
      // 7cf: aload 52
      // 7d1: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // 7d4: checkcast java/lang/Number
      // 7d7: invokevirtual java/lang/Number.doubleValue ()D
      // 7da: dadd
      // 7db: invokespecial org/bukkit/util/Vector.<init> (DDD)V
      // 7de: aload 53
      // 7e0: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 7e3: nop
      // 7e4: aload 62
      // 7e6: swap
      // 7e7: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 7ec: pop
      // 7ed: iload 18
      // 7ef: ifne 764
      // 7f2: aload 46
      // 7f4: checkcast java/util/List
      // 7f7: nop
      // 7f8: lload 2
      // 7f9: lconst_0
      // 7fa: lcmp
      // 7fb: ifle 775
      // 7fe: checkcast java/util/Collection
      // 801: astore 66
      // 803: new java/util/ArrayList
      // 806: dup
      // 807: aload 66
      // 809: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 80c: checkcast java/util/List
      // 80f: astore 67
      // 811: new me/rerere/matrix/C__/C_6i_289
      // 814: dup
      // 815: aload 67
      // 817: invokespecial me/rerere/matrix/C__/C_6i_289.<init> (Ljava/util/List;)V
      // 81a: astore 34
      // 81c: aload 34
      // 81e: checkcast java/lang/Iterable
      // 821: astore 36
      // 823: bipush 0
      // 824: istore 37
      // 826: aload 36
      // 828: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 82d: astore 38
      // 82f: aload 38
      // 831: iload 18
      // 833: ifeq 858
      // 836: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 83b: ifne 851
      // 83e: goto 845
      // 841: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 844: athrow
      // 845: new java/util/NoSuchElementException
      // 848: dup
      // 849: invokespecial java/util/NoSuchElementException.<init> ()V
      // 84c: athrow
      // 84d: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 850: athrow
      // 851: aload 38
      // 853: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 858: astore 39
      // 85a: aload 38
      // 85c: iload 18
      // 85e: ifeq 87b
      // 861: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 866: ifne 879
      // 869: goto 870
      // 86c: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 86f: athrow
      // 870: aload 39
      // 872: goto 93c
      // 875: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 878: athrow
      // 879: aload 39
      // 87b: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 87e: astore 40
      // 880: bipush 0
      // 881: istore 42
      // 883: aload 40
      // 885: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // 888: checkcast org/bukkit/util/Vector
      // 88b: astore 43
      // 88d: aload 43
      // 88f: invokevirtual org/bukkit/util/Vector.getX ()D
      // 892: aload 1
      // 893: bipush 0
      // 894: anewarray 4
      // 897: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 89a: invokevirtual org/bukkit/Location.getX ()D
      // 89d: dsub
      // 89e: dstore 45
      // 8a0: aload 43
      // 8a2: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 8a5: aload 1
      // 8a6: bipush 0
      // 8a7: anewarray 4
      // 8aa: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 8ad: invokevirtual org/bukkit/Location.getZ ()D
      // 8b0: dsub
      // 8b1: dstore 47
      // 8b3: dload 45
      // 8b5: dload 45
      // 8b7: dmul
      // 8b8: dload 47
      // 8ba: dload 47
      // 8bc: dmul
      // 8bd: dadd
      // 8be: invokestatic java/lang/Math.sqrt (D)D
      // 8c1: dstore 49
      // 8c3: dload 49
      // 8c5: dstore 40
      // 8c7: aload 38
      // 8c9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 8ce: astore 42
      // 8d0: aload 42
      // 8d2: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 8d5: astore 43
      // 8d7: bipush 0
      // 8d8: istore 51
      // 8da: aload 43
      // 8dc: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // 8df: checkcast org/bukkit/util/Vector
      // 8e2: astore 52
      // 8e4: aload 52
      // 8e6: invokevirtual org/bukkit/util/Vector.getX ()D
      // 8e9: aload 1
      // 8ea: bipush 0
      // 8eb: anewarray 4
      // 8ee: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 8f1: invokevirtual org/bukkit/Location.getX ()D
      // 8f4: dsub
      // 8f5: dstore 47
      // 8f7: aload 52
      // 8f9: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 8fc: aload 1
      // 8fd: bipush 0
      // 8fe: anewarray 4
      // 901: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 904: invokevirtual org/bukkit/Location.getZ ()D
      // 907: dsub
      // 908: dstore 49
      // 90a: dload 47
      // 90c: dload 47
      // 90e: dmul
      // 90f: dload 49
      // 911: dload 49
      // 913: dmul
      // 914: dadd
      // 915: invokestatic java/lang/Math.sqrt (D)D
      // 918: dstore 53
      // 91a: dload 53
      // 91c: dstore 43
      // 91e: dload 40
      // 920: dload 43
      // 922: invokestatic java/lang/Double.compare (DD)I
      // 925: ifle 930
      // 928: aload 42
      // 92a: astore 39
      // 92c: dload 43
      // 92e: dstore 40
      // 930: aload 38
      // 932: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 937: ifne 8c7
      // 93a: aload 39
      // 93c: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 93f: astore 35
      // 941: aload 35
      // 943: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 946: checkcast org/bukkit/util/Vector
      // 949: aload 1
      // 94a: bipush 0
      // 94b: anewarray 4
      // 94e: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 951: invokevirtual org/bukkit/Location.toVector ()Lorg/bukkit/util/Vector;
      // 954: invokevirtual org/bukkit/util/Vector.distance (Lorg/bukkit/util/Vector;)D
      // 957: dstore 36
      // 959: dload 36
      // 95b: ldc2_w 0.01
      // 95e: dcmpl
      // 95f: ifle 96c
      // 962: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 965: goto 96f
      // 968: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 96b: athrow
      // 96c: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 96f: astore 38
      // 971: aload 1
      // 972: bipush 0
      // 973: anewarray 4
      // 976: invokevirtual me/rerere/matrix/C__/C_0r_55.m_4_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 979: invokevirtual org/bukkit/util/Vector.length ()D
      // 97c: dstore 39
      // 97e: aload 35
      // 980: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // 983: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // 986: astore 42
      // 988: aload 42
      // 98a: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // 98d: checkcast java/lang/Number
      // 990: invokevirtual java/lang/Number.floatValue ()F
      // 993: fstore 43
      // 995: aload 42
      // 997: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component2 ()Ljava/lang/Object;
      // 99a: checkcast java/lang/Number
      // 99d: invokevirtual java/lang/Number.floatValue ()F
      // 9a0: fstore 45
      // 9a2: new java/lang/StringBuilder
      // 9a5: dup
      // 9a6: invokespecial java/lang/StringBuilder.<init> ()V
      // 9a9: astore 47
      // 9ab: aload 47
      // 9ad: astore 48
      // 9af: bipush 0
      // 9b0: istore 49
      // 9b2: aload 48
      // 9b4: fload 43
      // 9b6: ldc_w 0.5
      // 9b9: fcmpl
      // 9ba: lload 2
      // 9bb: lconst_0
      // 9bc: lcmp
      // 9bd: iflt 9df
      // 9c0: iload 18
      // 9c2: ifeq 9df
      // 9c5: ifle 9d9
      // 9c8: goto 9cf
      // 9cb: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 9ce: athrow
      // 9cf: ldc_w "W"
      // 9d2: goto 9ef
      // 9d5: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 9d8: athrow
      // 9d9: fload 43
      // 9db: ldc_w -0.5
      // 9de: fcmpg
      // 9df: ifge 9ec
      // 9e2: ldc_w "S"
      // 9e5: goto 9ef
      // 9e8: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // 9eb: athrow
      // 9ec: ldc_w "#"
      // 9ef: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 9f2: pop
      // 9f3: aload 48
      // 9f5: fload 45
      // 9f7: ldc_w 0.5
      // 9fa: fcmpl
      // 9fb: lload 2
      // 9fc: lconst_0
      // 9fd: lcmp
      // 9fe: ifle a20
      // a01: iload 18
      // a03: ifeq a20
      // a06: ifle a1a
      // a09: goto a10
      // a0c: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // a0f: athrow
      // a10: ldc_w "A"
      // a13: goto a30
      // a16: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // a19: athrow
      // a1a: fload 45
      // a1c: ldc_w -0.5
      // a1f: fcmpg
      // a20: ifge a2d
      // a23: ldc_w "D"
      // a26: goto a30
      // a29: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // a2c: athrow
      // a2d: ldc_w "#"
      // a30: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // a33: pop
      // a34: nop
      // a35: aload 47
      // a37: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // a3a: astore 46
      // a3c: getstatic org/bukkit/ChatColor.GRAY Lorg/bukkit/ChatColor;
      // a3f: aload 46
      // a41: iload 22
      // a43: dload 39
      // a45: invokestatic me/rerere/matrix/_/km.h (D)Ljava/lang/String;
      // a48: aload 1
      // a49: bipush 0
      // a4a: anewarray 4
      // a4d: invokevirtual me/rerere/matrix/C__/C_0r_55.m_2_R3 ([Ljava/lang/Object;)F
      // a50: lload 4
      // a52: bipush 2
      // a53: anewarray 4
      // a56: dup_x2
      // a57: dup_x2
      // a58: pop
      // a59: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a5c: bipush 1
      // a5d: swap
      // a5e: aastore
      // a5f: dup_x1
      // a60: swap
      // a61: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // a64: bipush 0
      // a65: swap
      // a66: aastore
      // a67: invokestatic me/rerere/matrix/_/km.m_2_3014 ([Ljava/lang/Object;)Ljava/lang/String;
      // a6a: aload 38
      // a6c: dload 36
      // a6e: invokestatic me/rerere/matrix/_/km.h (D)Ljava/lang/String;
      // a71: lload 10
      // a73: bipush 8
      // a75: anewarray 4
      // a78: dup_x2
      // a79: dup_x2
      // a7a: pop
      // a7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a7e: bipush 7
      // a80: swap
      // a81: aastore
      // a82: dup_x1
      // a83: swap
      // a84: bipush 6
      // a86: swap
      // a87: aastore
      // a88: dup_x1
      // a89: swap
      // a8a: bipush 5
      // a8b: swap
      // a8c: aastore
      // a8d: dup_x1
      // a8e: swap
      // a8f: bipush 4
      // a90: swap
      // a91: aastore
      // a92: dup_x1
      // a93: swap
      // a94: bipush 3
      // a95: swap
      // a96: aastore
      // a97: dup_x1
      // a98: swap
      // a99: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a9c: bipush 2
      // a9d: swap
      // a9e: aastore
      // a9f: dup_x1
      // aa0: swap
      // aa1: bipush 1
      // aa2: swap
      // aa3: aastore
      // aa4: dup_x1
      // aa5: swap
      // aa6: bipush 0
      // aa7: swap
      // aa8: aastore
      // aa9: invokestatic me/rerere/matrix/C__/C_2q_167.m_4_1524 ([Ljava/lang/Object;)Ljava/lang/String;
      // aac: invokestatic org/bukkit/Bukkit.broadcastMessage (Ljava/lang/String;)I
      // aaf: pop
      // ab0: dload 36
      // ab2: ldc2_w 0.01
      // ab5: dcmpl
      // ab6: iload 18
      // ab8: lload 2
      // ab9: lconst_0
      // aba: lcmp
      // abb: iflt acf
      // abe: ifeq acd
      // ac1: ifle d9c
      // ac4: goto acb
      // ac7: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // aca: athrow
      // acb: iload 19
      // acd: iload 18
      // acf: lload 2
      // ad0: lconst_0
      // ad1: lcmp
      // ad2: iflt ae6
      // ad5: ifeq ae4
      // ad8: ifne d9c
      // adb: goto ae2
      // ade: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // ae1: athrow
      // ae2: iload 20
      // ae4: iload 18
      // ae6: ifeq b01
      // ae9: ifne d9c
      // aec: goto af3
      // aef: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // af2: athrow
      // af3: new java/lang/StringBuilder
      // af6: dup
      // af7: invokespecial java/lang/StringBuilder.<init> ()V
      // afa: astore 47
      // afc: aload 47
      // afe: astore 48
      // b00: bipush 0
      // b01: istore 49
      // b03: aload 48
      // b05: aload 1
      // b06: bipush 0
      // b07: anewarray 4
      // b0a: invokevirtual me/rerere/matrix/C__/C_0r_55.m_4_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // b0d: invokevirtual org/bukkit/util/Vector.getX ()D
      // b10: invokestatic me/rerere/matrix/_/km.h (D)Ljava/lang/String;
      // b13: aload 1
      // b14: bipush 0
      // b15: anewarray 4
      // b18: invokevirtual me/rerere/matrix/C__/C_0r_55.m_4_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // b1b: invokevirtual org/bukkit/util/Vector.getZ ()D
      // b1e: invokestatic me/rerere/matrix/_/km.h (D)Ljava/lang/String;
      // b21: lload 6
      // b23: dup2_x1
      // b24: pop2
      // b25: aload 1
      // b26: bipush 0
      // b27: anewarray 4
      // b2a: invokevirtual me/rerere/matrix/C__/C_0r_55.m_2_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // b2d: invokevirtual org/bukkit/util/Vector.getX ()D
      // b30: invokestatic me/rerere/matrix/_/km.h (D)Ljava/lang/String;
      // b33: aload 1
      // b34: bipush 0
      // b35: anewarray 4
      // b38: invokevirtual me/rerere/matrix/C__/C_0r_55.m_2_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // b3b: invokevirtual org/bukkit/util/Vector.getZ ()D
      // b3e: invokestatic me/rerere/matrix/_/km.h (D)Ljava/lang/String;
      // b41: bipush 5
      // b42: anewarray 4
      // b45: dup_x1
      // b46: swap
      // b47: bipush 4
      // b48: swap
      // b49: aastore
      // b4a: dup_x1
      // b4b: swap
      // b4c: bipush 3
      // b4d: swap
      // b4e: aastore
      // b4f: dup_x1
      // b50: swap
      // b51: bipush 2
      // b52: swap
      // b53: aastore
      // b54: dup_x2
      // b55: dup_x2
      // b56: pop
      // b57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b5a: bipush 1
      // b5b: swap
      // b5c: aastore
      // b5d: dup_x1
      // b5e: swap
      // b5f: bipush 0
      // b60: swap
      // b61: aastore
      // b62: invokestatic me/rerere/matrix/C__/C_2q_167.m_1_1531 ([Ljava/lang/Object;)Ljava/lang/String;
      // b65: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b68: pop
      // b69: aload 35
      // b6b: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // b6e: checkcast org/bukkit/util/Vector
      // b71: invokevirtual org/bukkit/util/Vector.getX ()D
      // b74: aload 1
      // b75: bipush 0
      // b76: anewarray 4
      // b79: invokevirtual me/rerere/matrix/C__/C_0r_55.m_0_R0 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // b7c: invokevirtual org/bukkit/Location.getX ()D
      // b7f: dsub
      // b80: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b83: aload 35
      // b85: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // b88: checkcast org/bukkit/util/Vector
      // b8b: invokevirtual org/bukkit/util/Vector.getZ ()D
      // b8e: aload 1
      // b8f: bipush 0
      // b90: anewarray 4
      // b93: invokevirtual me/rerere/matrix/C__/C_0r_55.m_0_R0 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // b96: invokevirtual org/bukkit/Location.getZ ()D
      // b99: dsub
      // b9a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b9d: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // ba0: astore 50
      // ba2: aload 48
      // ba4: aload 50
      // ba6: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // ba9: checkcast java/lang/Number
      // bac: invokevirtual java/lang/Number.doubleValue ()D
      // baf: invokestatic me/rerere/matrix/_/km.h (D)Ljava/lang/String;
      // bb2: lload 16
      // bb4: dup2_x1
      // bb5: pop2
      // bb6: aload 50
      // bb8: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // bbb: checkcast java/lang/Number
      // bbe: invokevirtual java/lang/Number.doubleValue ()D
      // bc1: invokestatic me/rerere/matrix/_/km.h (D)Ljava/lang/String;
      // bc4: bipush 3
      // bc5: anewarray 4
      // bc8: dup_x1
      // bc9: swap
      // bca: bipush 2
      // bcb: swap
      // bcc: aastore
      // bcd: dup_x1
      // bce: swap
      // bcf: bipush 1
      // bd0: swap
      // bd1: aastore
      // bd2: dup_x2
      // bd3: dup_x2
      // bd4: pop
      // bd5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bd8: bipush 0
      // bd9: swap
      // bda: aastore
      // bdb: invokestatic me/rerere/matrix/C__/C_2q_167.m_2_1529 ([Ljava/lang/Object;)Ljava/lang/String;
      // bde: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // be1: pop
      // be2: aload 48
      // be4: sipush 12582
      // be7: ldc2_w 494618009313400967
      // bea: lload 2
      // beb: lxor
      // bec: invokedynamic c (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2q_167.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // bf4: pop
      // bf5: aload 31
      // bf7: checkcast java/lang/Iterable
      // bfa: astore 51
      // bfc: bipush 0
      // bfd: istore 52
      // bff: aload 51
      // c01: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // c06: astore 53
      // c08: aload 53
      // c0a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // c0f: ifeq c6f
      // c12: aload 53
      // c14: lload 2
      // c15: lconst_0
      // c16: lcmp
      // c17: iflt c94
      // c1a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // c1f: astore 54
      // c21: aload 54
      // c23: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // c26: astore 55
      // c28: bipush 0
      // c29: istore 56
      // c2b: aload 55
      // c2d: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // c30: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // c33: astore 57
      // c35: aload 48
      // c37: aload 57
      // c39: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // c3c: aload 57
      // c3e: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // c41: bipush 2
      // c42: anewarray 4
      // c45: dup_x1
      // c46: swap
      // c47: bipush 1
      // c48: swap
      // c49: aastore
      // c4a: dup_x1
      // c4b: swap
      // c4c: bipush 0
      // c4d: swap
      // c4e: aastore
      // c4f: invokestatic me/rerere/matrix/C__/C_2q_167.m_0_1528 ([Ljava/lang/Object;)Ljava/lang/String;
      // c52: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // c55: pop
      // c56: nop
      // c57: nop
      // c58: iload 18
      // c5a: ifeq c8d
      // c5d: iload 18
      // c5f: ifne c08
      // c62: lload 2
      // c63: lconst_0
      // c64: lcmp
      // c65: ifle c58
      // c68: goto c6f
      // c6b: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // c6e: athrow
      // c6f: nop
      // c70: aload 48
      // c72: sipush 14896
      // c75: ldc2_w 1429307076835464083
      // c78: lload 2
      // c79: lxor
      // c7a: invokedynamic c (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2q_167.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // c82: pop
      // c83: aload 30
      // c85: checkcast java/lang/Iterable
      // c88: astore 51
      // c8a: bipush 0
      // c8b: istore 52
      // c8d: aload 51
      // c8f: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // c94: astore 53
      // c96: aload 53
      // c98: invokeinterface java/util/Iterator.hasNext ()Z 1
      // c9d: ifeq cf3
      // ca0: aload 53
      // ca2: lload 2
      // ca3: lconst_0
      // ca4: lcmp
      // ca5: ifle d1d
      // ca8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // cad: astore 54
      // caf: aload 54
      // cb1: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // cb4: astore 55
      // cb6: bipush 0
      // cb7: istore 56
      // cb9: aload 48
      // cbb: aload 55
      // cbd: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // cc0: aload 55
      // cc2: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // cc5: bipush 2
      // cc6: anewarray 4
      // cc9: dup_x1
      // cca: swap
      // ccb: bipush 1
      // ccc: swap
      // ccd: aastore
      // cce: dup_x1
      // ccf: swap
      // cd0: bipush 0
      // cd1: swap
      // cd2: aastore
      // cd3: invokestatic me/rerere/matrix/C__/C_2q_167.m_0_1528 ([Ljava/lang/Object;)Ljava/lang/String;
      // cd6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // cd9: pop
      // cda: nop
      // cdb: nop
      // cdc: iload 18
      // cde: ifeq d16
      // ce1: iload 18
      // ce3: ifne c96
      // ce6: lload 2
      // ce7: lconst_0
      // ce8: lcmp
      // ce9: ifle cdc
      // cec: goto cf3
      // cef: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // cf2: athrow
      // cf3: nop
      // cf4: aload 1
      // cf5: bipush 0
      // cf6: anewarray 4
      // cf9: invokevirtual me/rerere/matrix/C__/C_0r_55.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/_/mk;
      // cfc: invokevirtual me/rerere/matrix/_/mk.m_h_R2 ()Lme/rerere/matrix/_/dl;
      // cff: aload 1
      // d00: bipush 0
      // d01: anewarray 4
      // d04: invokevirtual me/rerere/matrix/C__/C_0r_55.m_2_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // d07: lload 8
      // d09: dup2_x1
      // d0a: pop2
      // d0b: invokevirtual me/rerere/matrix/_/dl.m_6_2614 (JLorg/bukkit/util/Vector;)Lme/rerere/matrix/C__/C_6i_289;
      // d0e: checkcast java/lang/Iterable
      // d11: astore 51
      // d13: bipush 0
      // d14: istore 52
      // d16: aload 51
      // d18: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // d1d: astore 53
      // d1f: aload 53
      // d21: invokeinterface java/util/Iterator.hasNext ()Z 1
      // d26: ifeq d91
      // d29: aload 53
      // d2b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // d30: astore 54
      // d32: aload 54
      // d34: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // d37: astore 55
      // d39: bipush 0
      // d3a: istore 56
      // d3c: aload 55
      // d3e: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // d41: checkcast org/bukkit/util/Vector
      // d44: astore 57
      // d46: aload 55
      // d48: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component2 ()Ljava/lang/Object;
      // d4b: checkcast me/rerere/matrix/C__/C_26_120
      // d4e: astore 58
      // d50: aload 48
      // d52: aload 57
      // d54: invokestatic me/rerere/matrix/_/km.h (Lorg/bukkit/util/Vector;)Ljava/lang/String;
      // d57: lload 12
      // d59: bipush 2
      // d5a: anewarray 4
      // d5d: dup_x2
      // d5e: dup_x2
      // d5f: pop
      // d60: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d63: bipush 1
      // d64: swap
      // d65: aastore
      // d66: dup_x1
      // d67: swap
      // d68: bipush 0
      // d69: swap
      // d6a: aastore
      // d6b: invokestatic me/rerere/matrix/C__/C_2q_167.m_6_R2 ([Ljava/lang/Object;)Ljava/lang/String;
      // d6e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // d71: pop
      // d72: nop
      // d73: nop
      // d74: iload 18
      // d76: lload 2
      // d77: lconst_0
      // d78: lcmp
      // d79: ifle d9b
      // d7c: ifeq d93
      // d7f: iload 18
      // d81: ifne d1f
      // d84: lload 2
      // d85: lconst_0
      // d86: lcmp
      // d87: ifle d74
      // d8a: goto d91
      // d8d: invokestatic me/rerere/matrix/C__/C_2q_167.a (Ljava/util/NoSuchElementException;)Ljava/util/NoSuchElementException;
      // d90: athrow
      // d91: nop
      // d92: nop
      // d93: aload 47
      // d95: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // d98: invokestatic org/bukkit/Bukkit.broadcastMessage (Ljava/lang/String;)I
      // d9b: pop
      // d9c: aload 34
      // d9e: astore 47
      // da0: bipush 0
      // da1: istore 48
      // da3: aload 47
      // da5: bipush 0
      // da6: anewarray 4
      // da9: invokevirtual me/rerere/matrix/C__/C_6i_289.m_6_R1 ([Ljava/lang/Object;)Ljava/util/List;
      // dac: checkcast java/lang/Iterable
      // daf: astore 49
      // db1: bipush 0
      // db2: istore 54
      // db4: aload 49
      // db6: astore 55
      // db8: new java/util/ArrayList
      // dbb: dup
      // dbc: aload 49
      // dbe: sipush 20494
      // dc1: ldc2_w 978706348479409990
      // dc4: lload 2
      // dc5: lxor
      // dc6: invokedynamic z (IJ)I bsm=me/rerere/matrix/C__/C_2q_167.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dcb: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
      // dce: invokespecial java/util/ArrayList.<init> (I)V
      // dd1: checkcast java/util/Collection
      // dd4: astore 56
      // dd6: bipush 0
      // dd7: istore 57
      // dd9: aload 55
      // ddb: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // de0: astore 58
      // de2: aload 58
      // de4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // de9: ifeq e1e
      // dec: aload 58
      // dee: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // df3: astore 59
      // df5: aload 56
      // df7: aload 59
      // df9: checkcast me/rerere/matrix/thirdparty/kotlin/Pair
      // dfc: astore 60
      // dfe: iload 18
      // e00: ifeq e2d
      // e03: astore 63
      // e05: bipush 0
      // e06: istore 61
      // e08: aload 60
      // e0a: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // e0d: checkcast org/bukkit/util/Vector
      // e10: aload 63
      // e12: swap
      // e13: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // e18: pop
      // e19: iload 18
      // e1b: ifne de2
      // e1e: aload 56
      // e20: checkcast java/util/List
      // e23: nop
      // e24: lload 2
      // e25: lconst_0
      // e26: lcmp
      // e27: ifle df3
      // e2a: checkcast java/util/Collection
      // e2d: astore 68
      // e2f: new java/util/ArrayList
      // e32: dup
      // e33: aload 68
      // e35: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // e38: checkcast java/util/List
      // e3b: astore 69
      // e3d: new me/rerere/matrix/C__/C_6i_289
      // e40: dup
      // e41: aload 69
      // e43: invokespecial me/rerere/matrix/C__/C_6i_289.<init> (Ljava/util/List;)V
      // e46: checkcast java/util/List
      // e49: bipush 1
      // e4a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // e4d: bipush 1
      // e4e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // e51: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // e54: new org/bukkit/util/Vector
      // e57: dup
      // e58: aload 1
      // e59: bipush 0
      // e5a: anewarray 4
      // e5d: invokevirtual me/rerere/matrix/C__/C_0r_55.m_4_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // e60: invokevirtual org/bukkit/util/Vector.getX ()D
      // e63: fload 27
      // e65: f2d
      // e66: dmul
      // e67: aload 1
      // e68: bipush 0
      // e69: anewarray 4
      // e6c: invokevirtual me/rerere/matrix/C__/C_0r_55.m_4_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // e6f: invokevirtual org/bukkit/util/Vector.getY ()D
      // e72: aload 1
      // e73: bipush 0
      // e74: anewarray 4
      // e77: invokevirtual me/rerere/matrix/C__/C_0r_55.m_4_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // e7a: invokevirtual org/bukkit/util/Vector.getZ ()D
      // e7d: fload 27
      // e7f: f2d
      // e80: dmul
      // e81: invokespecial org/bukkit/util/Vector.<init> (DDD)V
      // e84: astore 70
      // e86: astore 71
      // e88: astore 72
      // e8a: new me/rerere/matrix/C__/C_2y_175
      // e8d: dup
      // e8e: aload 72
      // e90: aload 71
      // e92: aload 70
      // e94: invokespecial me/rerere/matrix/C__/C_2y_175.<init> (Ljava/util/List;Lme/rerere/matrix/thirdparty/kotlin/Pair;Lorg/bukkit/util/Vector;)V
      // e97: areturn
      // try (66 -> 70): 71 java/util/NoSuchElementException
      // try (74 -> 77): 78 java/util/NoSuchElementException
      // try (104 -> 114): 115 java/util/NoSuchElementException
      // try (113 -> 120): 121 java/util/NoSuchElementException
      // try (123 -> 126): 127 java/util/NoSuchElementException
      // try (125 -> 139): 140 java/util/NoSuchElementException
      // try (154 -> 200): 200 java/util/NoSuchElementException
      // try (257 -> 270): 271 java/util/NoSuchElementException
      // try (263 -> 274): 275 java/util/NoSuchElementException
      // try (278 -> 283): 283 java/util/NoSuchElementException
      // try (287 -> 308): 309 java/util/NoSuchElementException
      // try (311 -> 316): 316 java/util/NoSuchElementException
      // try (397 -> 405): 406 java/util/NoSuchElementException
      // try (603 -> 615): 620 java/util/NoSuchElementException
      // try (715 -> 727): 732 java/util/NoSuchElementException
      // try (827 -> 839): 844 java/util/NoSuchElementException
      // try (971 -> 976): 977 java/util/NoSuchElementException
      // try (974 -> 983): 983 java/util/NoSuchElementException
      // try (988 -> 993): 994 java/util/NoSuchElementException
      // try (991 -> 998): 998 java/util/NoSuchElementException
      // try (1103 -> 1109): 1109 java/util/NoSuchElementException
      // try (1141 -> 1152): 1153 java/util/NoSuchElementException
      // try (1151 -> 1157): 1157 java/util/NoSuchElementException
      // try (1162 -> 1165): 1165 java/util/NoSuchElementException
      // try (1168 -> 1181): 1182 java/util/NoSuchElementException
      // try (1180 -> 1186): 1186 java/util/NoSuchElementException
      // try (1191 -> 1194): 1194 java/util/NoSuchElementException
      // try (1203 -> 1291): 1292 java/util/NoSuchElementException
      // try (1295 -> 1302): 1303 java/util/NoSuchElementException
      // try (1306 -> 1309): 1310 java/util/NoSuchElementException
      // try (1475 -> 1501): 1506 java/util/NoSuchElementException
      // try (1540 -> 1566): 1571 java/util/NoSuchElementException
      // try (1613 -> 1644): 1649 java/util/NoSuchElementException
   }

   public C_2q_167() {
      long var1 = a ^ 9728021608297L;
      super();
      Pair[] var3 = new Pair[b(3143, 373044320148158571L ^ var1)];
      var3[0] = TuplesKt.to(0.0F, 0.0F);
      var3[1] = TuplesKt.to(1.0F, 0.0F);
      var3[2] = TuplesKt.to(-1.0F, 0.0F);
      var3[3] = TuplesKt.to(0.0F, 1.0F);
      var3[4] = TuplesKt.to(0.0F, -1.0F);
      var3[5] = TuplesKt.to(1.0F, 1.0F);
      var3[b(22496, 3597540862578729928L ^ var1)] = TuplesKt.to(-1.0F, 1.0F);
      var3[b(28064, 3708634650989631886L ^ var1)] = TuplesKt.to(1.0F, -1.0F);
      var3[b(20622, 8514304038945072295L ^ var1)] = TuplesKt.to(-1.0F, -1.0F);
      this.fd_6_572 = CollectionsKt.arrayListOf(var3);
   }

   public static void m_6_1532(int var0) {
      fd_2_573 = var0;
   }

   public static int m_2_1533() {
      return fd_2_573;
   }

   public static int m_6_1534() {
      int var0 = m_2_1533();

      try {
         return var0 == 0 ? 9 : 0;
      } catch (NoSuchElementException var1) {
         throw a(var1);
      }
   }

   static {
      m_6_1532(17);
      long var11 = a ^ 41884889012282L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[12];
      int var18 = 0;
      String var17 = "n¡¿CÅÀ\u009ey*öV\u0098x0|ð\u000f¾È_\u001eÀ\bö_ËÚÜÒË\u009bY\u0018\u0003×ÇL\u0013\u007f(áì\u0007¬ËÜ\u0080\u00163ã½\u0000\u0091×u\u009c\u000b\u0010¢1½\u0014ò\u001bý\"\u0090¸\u001c\tAR1A\u0010=Ü¨Ö\u00917O\u008b\u007fgV\u001d\u008a\u0098[R\u0010¡ýß§½´QÛÞ$?úå¹\u0006!\u0010³,Æ)\u0091qÙ\u0085¬\u001f\nÄQÂSæ\u0018T9\u0019M«¦sÕÁg\u0080ÖoÎ&ýÊî\u0094BkÙþ4 \u0001ôb5MÊ3ñ¤\u0080ËÂjüeô\u008c\u00892\u001d\u001cbËñ\u0003\u000eªkÍfÓ\u0007\u0018p5\u0014\u0014Ö\u0085\u0084\u0096\u008a\u0015\u0011H\":Z*Ù\u0011o¡B4Ô\u0089 \u0091xNÒ\u009büu¢\fS\u00014\u001bò\r^ó\u0081±\u001b=[:w\u009aø¹Ó¡NÅ\u009c";
      int var19 = "n¡¿CÅÀ\u009ey*öV\u0098x0|ð\u000f¾È_\u001eÀ\bö_ËÚÜÒË\u009bY\u0018\u0003×ÇL\u0013\u007f(áì\u0007¬ËÜ\u0080\u00163ã½\u0000\u0091×u\u009c\u000b\u0010¢1½\u0014ò\u001bý\"\u0090¸\u001c\tAR1A\u0010=Ü¨Ö\u00917O\u008b\u007fgV\u001d\u008a\u0098[R\u0010¡ýß§½´QÛÞ$?úå¹\u0006!\u0010³,Æ)\u0091qÙ\u0085¬\u001f\nÄQÂSæ\u0018T9\u0019M«¦sÕÁg\u0080ÖoÎ&ýÊî\u0094BkÙþ4 \u0001ôb5MÊ3ñ¤\u0080ËÂjüeô\u008c\u00892\u001d\u001cbËñ\u0003\u000eªkÍfÓ\u0007\u0018p5\u0014\u0014Ö\u0085\u0084\u0096\u008a\u0015\u0011H\":Z*Ù\u0011o¡B4Ô\u0089 \u0091xNÒ\u009büu¢\fS\u00014\u001bò\r^ó\u0081±\u001b=[:w\u009aø¹Ó¡NÅ\u009c"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[12];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "\f\u008c¬ßÚõf¯T\r/Nús\u008cÿmÍ\u0011\u009cdq\u008f«\u009f\u008e¨t`\u0019\u001a\u000b";
                     int var5 = "\f\u008c¬ßÚõf¯T\r/Nús\u008cÿmÍ\u0011\u009cdq\u008f«\u009f\u008e¨t`\u0019\u001a\u000b".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¹\u00892\u0092\u0012@t\f\u0089cHêeéÑz";
                                 var5 = "¹\u00892\u0092\u0012@t\f\u0089cHêeéÑz".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "BG'}Ý\u008dR+ï\u009dN\u001b\f\u0019\u000b\u0082|S\b;]ñ¤\u0095(5^5µ¢9]ê\u0002&\u0004g\u000e0à{O\fnRè\u0088¹ù\u0094¦ÀQ\u008bK\u008e\u0005\u008eü\u0084==Âl)";
                  var19 = "BG'}Ý\u008dR+ï\u009dN\u001b\f\u0019\u000b\u0082|S\b;]ñ¤\u0095(5^5µ¢9]ê\u0002&\u0004g\u000e0à{O\fnRè\u0088¹ù\u0094¦ÀQ\u008bK\u008e\u0005\u008eü\u0084==Âl)"
                     .length();
                  var16 = 24;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static NoSuchElementException a(NoSuchElementException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3266;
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
            throw new RuntimeException("me/rerere/matrix/_/2q", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23075;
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
            throw new RuntimeException("me/rerere/matrix/_/2q", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/2q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
