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
import me.rerere.matrix._.mk;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.kotlin.TuplesKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public final class C_6__280 {
   private static final double fd_0_1073 = 0.003;
   private static final float fd_6_1074 = 1.3F;
   private static final double fd_1_1075 = 0.135;
   private static final double fd_6C_1076 = 5.0;
   private static final double fd_2_1077 = 0.0265;
   private static final float fd_8_1078 = 0.16277136F;
   private static final double fd_3_1079 = 1.0;
   private static final float fd_7_1080 = 0.98F;
   private static final float fd_5_1081 = 0.2F;
   @NotNull
   public static final C_6__280 fd_6x_1082;
   private static final double fd_9_1083 = 0.005;
   private static final double fd_4_1084 = 0.5000001;
   @NotNull
   private static final Pair[] fd_6y_1085;
   private static final float fd_6g_1086 = 0.02F;
   private static final float fd_6i_1087 = 0.16277137F;
   private static final long a = aq.a(7168461455261623247L, 798362779411464999L, MethodHandles.lookup().lookupClass()).a(80059020998333L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public static final double m_2_R0(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      return Math.hypot(var1, var3);
   }

   @NotNull
   public static final C_16_70 m_6_2274(
      @NotNull mk param0,
      @NotNull Location param1,
      float param2,
      double param3,
      double param5,
      double param7,
      double param9,
      double param11,
      double param13,
      double param15,
      long param17,
      double param19,
      int param21,
      int param22,
      double param23,
      boolean param25,
      double param26
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_6__280.a J
      // 003: lload 17
      // 005: lxor
      // 006: lstore 17
      // 008: lload 17
      // 00a: dup2
      // 00b: ldc2_w 29834671150079
      // 00e: lxor
      // 00f: lstore 28
      // 011: dup2
      // 012: ldc2_w 124372841422684
      // 015: lxor
      // 016: lstore 30
      // 018: dup2
      // 019: ldc2_w 86605041048283
      // 01c: lxor
      // 01d: lstore 32
      // 01f: dup2
      // 020: ldc2_w 132658365078047
      // 023: lxor
      // 024: lstore 34
      // 026: dup2
      // 027: ldc2_w 26165872860888
      // 02a: lxor
      // 02b: lstore 36
      // 02d: dup2
      // 02e: ldc2_w 99305771324228
      // 031: lxor
      // 032: lstore 38
      // 034: pop2
      // 035: aload 0
      // 036: invokevirtual me/rerere/matrix/_/mk.m_h_R10 ()Lme/rerere/matrix/_/gl;
      // 039: aload 1
      // 03a: invokevirtual me/rerere/matrix/_/gl.h (Lorg/bukkit/Location;)Z
      // 03d: istore 41
      // 03f: fload 2
      // 040: ldc 3.1415927
      // 042: fmul
      // 043: ldc 180.0
      // 045: fdiv
      // 046: f2d
      // 047: invokestatic java/lang/Math.sin (D)D
      // 04a: d2f
      // 04b: fstore 42
      // 04d: fload 2
      // 04e: ldc 3.1415927
      // 050: fmul
      // 051: ldc 180.0
      // 053: fdiv
      // 054: f2d
      // 055: invokestatic java/lang/Math.cos (D)D
      // 058: d2f
      // 059: fstore 43
      // 05b: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 05e: lload 32
      // 060: aload 0
      // 061: bipush 2
      // 062: anewarray 4
      // 065: dup_x1
      // 066: swap
      // 067: bipush 1
      // 068: swap
      // 069: aastore
      // 06a: dup_x2
      // 06b: dup_x2
      // 06c: pop
      // 06d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 070: bipush 0
      // 071: swap
      // 072: aastore
      // 073: invokespecial me/rerere/matrix/C__/C_6__280.m_1_2281 ([Ljava/lang/Object;)D
      // 076: dstore 44
      // 078: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 07b: dload 3
      // 07c: dload 44
      // 07e: lload 38
      // 080: bipush 3
      // 081: anewarray 4
      // 084: dup_x2
      // 085: dup_x2
      // 086: pop
      // 087: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08a: bipush 2
      // 08b: swap
      // 08c: aastore
      // 08d: dup_x2
      // 08e: dup_x2
      // 08f: pop
      // 090: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 093: bipush 1
      // 094: swap
      // 095: aastore
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09c: bipush 0
      // 09d: swap
      // 09e: aastore
      // 09f: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R1 ([Ljava/lang/Object;)D
      // 0a2: dstore 46
      // 0a4: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 0a7: dload 5
      // 0a9: dload 44
      // 0ab: lload 38
      // 0ad: bipush 3
      // 0ae: anewarray 4
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: bipush 2
      // 0b8: swap
      // 0b9: aastore
      // 0ba: dup_x2
      // 0bb: dup_x2
      // 0bc: pop
      // 0bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c0: bipush 1
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x2
      // 0c4: dup_x2
      // 0c5: pop
      // 0c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c9: bipush 0
      // 0ca: swap
      // 0cb: aastore
      // 0cc: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R1 ([Ljava/lang/Object;)D
      // 0cf: dstore 48
      // 0d1: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0d4: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 0d7: dload 7
      // 0d9: dload 44
      // 0db: lload 38
      // 0dd: bipush 3
      // 0de: anewarray 4
      // 0e1: dup_x2
      // 0e2: dup_x2
      // 0e3: pop
      // 0e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e7: bipush 2
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x2
      // 0eb: dup_x2
      // 0ec: pop
      // 0ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f0: bipush 1
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R1 ([Ljava/lang/Object;)D
      // 0ff: dstore 50
      // 101: iload 21
      // 103: bipush 0
      // 104: iload 22
      // 106: bipush 0
      // 107: invokestatic me/rerere/matrix/thirdparty/kotlin/ranges/RangesKt.coerceAtLeast (II)I
      // 10a: invokestatic me/rerere/matrix/thirdparty/kotlin/ranges/RangesKt.coerceIn (III)I
      // 10d: istore 52
      // 10f: new me/rerere/matrix/thirdparty/kotlin/ranges/IntRange
      // 112: dup
      // 113: bipush 0
      // 114: iload 52
      // 116: invokespecial me/rerere/matrix/thirdparty/kotlin/ranges/IntRange.<init> (II)V
      // 119: astore 53
      // 11b: aload 0
      // 11c: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 11f: astore 54
      // 121: istore 40
      // 123: aconst_null
      // 124: astore 55
      // 126: ldc2_w 1.7976931348623157E308
      // 129: dstore 56
      // 12b: ldc2_w Infinity
      // 12e: dstore 58
      // 130: ldc2_w -Infinity
      // 133: dstore 60
      // 135: bipush 0
      // 136: istore 62
      // 138: bipush 2
      // 139: newarray 4
      // 13b: astore 64
      // 13d: aload 64
      // 13f: bipush 0
      // 140: bipush 0
      // 141: bastore
      // 142: aload 64
      // 144: bipush 1
      // 145: bipush 1
      // 146: bastore
      // 147: aload 64
      // 149: astore 63
      // 14b: bipush 0
      // 14c: istore 64
      // 14e: aload 63
      // 150: arraylength
      // 151: istore 65
      // 153: iload 64
      // 155: iload 65
      // 157: if_icmpge 696
      // 15a: aload 63
      // 15c: iload 64
      // 15e: baload
      // 15f: istore 66
      // 161: iload 40
      // 163: lload 17
      // 165: lconst_0
      // 166: lcmp
      // 167: iflt 16f
      // 16a: ifeq 6b2
      // 16d: iload 66
      // 16f: iload 40
      // 171: lload 17
      // 173: lconst_0
      // 174: lcmp
      // 175: ifle 1a8
      // 178: ifeq 19a
      // 17b: goto 182
      // 17e: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 181: athrow
      // 182: ifeq 1b2
      // 185: goto 18c
      // 188: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 18b: athrow
      // 18c: aload 54
      // 18e: invokeinterface org/bukkit/entity/Player.getFoodLevel ()I 1
      // 193: goto 19a
      // 196: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 199: athrow
      // 19a: sipush 6713
      // 19d: ldc2_w 655788657793410444
      // 1a0: lload 17
      // 1a2: lxor
      // 1a3: invokedynamic x (IJ)I bsm=me/rerere/matrix/C__/C_6__280.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: if_icmpge 1b2
      // 1ab: goto 68e
      // 1ae: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1b1: athrow
      // 1b2: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 1b5: aload 0
      // 1b6: aload 1
      // 1b7: iload 41
      // 1b9: iload 66
      // 1bb: lload 34
      // 1bd: bipush 5
      // 1be: anewarray 4
      // 1c1: dup_x2
      // 1c2: dup_x2
      // 1c3: pop
      // 1c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c7: bipush 4
      // 1c8: swap
      // 1c9: aastore
      // 1ca: dup_x1
      // 1cb: swap
      // 1cc: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1cf: bipush 3
      // 1d0: swap
      // 1d1: aastore
      // 1d2: dup_x1
      // 1d3: swap
      // 1d4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1d7: bipush 2
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x1
      // 1db: swap
      // 1dc: bipush 1
      // 1dd: swap
      // 1de: aastore
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: bipush 0
      // 1e2: swap
      // 1e3: aastore
      // 1e4: invokespecial me/rerere/matrix/C__/C_6__280.m_2_R2 ([Ljava/lang/Object;)F
      // 1e7: fstore 67
      // 1e9: aload 53
      // 1eb: invokevirtual me/rerere/matrix/thirdparty/kotlin/ranges/IntRange.getFirst ()I
      // 1ee: istore 68
      // 1f0: aload 53
      // 1f2: invokevirtual me/rerere/matrix/thirdparty/kotlin/ranges/IntRange.getLast ()I
      // 1f5: istore 69
      // 1f7: iload 40
      // 1f9: lload 17
      // 1fb: lconst_0
      // 1fc: lcmp
      // 1fd: iflt 693
      // 200: ifeq 691
      // 203: iload 68
      // 205: iload 69
      // 207: if_icmpgt 68e
      // 20a: goto 211
      // 20d: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 210: athrow
      // 211: iload 68
      // 213: ifle 241
      // 216: goto 21d
      // 219: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 21c: athrow
      // 21d: bipush 2
      // 21e: newarray 4
      // 220: astore 71
      // 222: aload 71
      // 224: bipush 0
      // 225: bipush 0
      // 226: bastore
      // 227: aload 71
      // 229: bipush 1
      // 22a: bipush 1
      // 22b: bastore
      // 22c: aload 71
      // 22e: iload 40
      // 230: lload 17
      // 232: lconst_0
      // 233: lcmp
      // 234: iflt 249
      // 237: ifeq 248
      // 23a: goto 24d
      // 23d: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 240: athrow
      // 241: bipush 1
      // 242: newarray 4
      // 244: astore 71
      // 246: aload 71
      // 248: bipush 0
      // 249: bipush 0
      // 24a: bastore
      // 24b: aload 71
      // 24d: astore 70
      // 24f: bipush 0
      // 250: istore 71
      // 252: aload 70
      // 254: arraylength
      // 255: istore 72
      // 257: iload 71
      // 259: iload 72
      // 25b: if_icmpge 663
      // 25e: aload 70
      // 260: iload 71
      // 262: baload
      // 263: istore 73
      // 265: dconst_0
      // 266: dstore 115
      // 268: dload 46
      // 26a: dstore 115
      // 26c: dload 48
      // 26e: dstore 74
      // 270: dconst_0
      // 271: dstore 117
      // 273: dload 50
      // 275: dstore 117
      // 277: iload 73
      // 279: iload 40
      // 27b: lload 17
      // 27d: lconst_0
      // 27e: lcmp
      // 27f: iflt 675
      // 282: ifeq 66c
      // 285: iload 40
      // 287: ifeq 376
      // 28a: goto 291
      // 28d: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 290: athrow
      // 291: ifeq 375
      // 294: goto 29b
      // 297: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 29a: athrow
      // 29b: bipush 0
      // 29c: istore 76
      // 29e: iload 76
      // 2a0: iload 68
      // 2a2: if_icmpge 2dd
      // 2a5: iload 76
      // 2a7: istore 77
      // 2a9: bipush 0
      // 2aa: istore 78
      // 2ac: dload 115
      // 2ae: dload 23
      // 2b0: dmul
      // 2b1: dstore 115
      // 2b3: dload 117
      // 2b5: dload 23
      // 2b7: dmul
      // 2b8: dstore 117
      // 2ba: nop
      // 2bb: iinc 76 1
      // 2be: iload 40
      // 2c0: lload 17
      // 2c2: lconst_0
      // 2c3: lcmp
      // 2c4: ifle 2cc
      // 2c7: ifeq 375
      // 2ca: iload 40
      // 2cc: ifne 29e
      // 2cf: lload 17
      // 2d1: lconst_0
      // 2d2: lcmp
      // 2d3: iflt 2be
      // 2d6: goto 2dd
      // 2d9: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2dc: athrow
      // 2dd: iload 68
      // 2df: iload 40
      // 2e1: ifeq 376
      // 2e4: ifle 375
      // 2e7: goto 2ee
      // 2ea: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2ed: athrow
      // 2ee: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 2f1: dload 115
      // 2f3: dload 44
      // 2f5: lload 38
      // 2f7: bipush 3
      // 2f8: anewarray 4
      // 2fb: dup_x2
      // 2fc: dup_x2
      // 2fd: pop
      // 2fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 301: bipush 2
      // 302: swap
      // 303: aastore
      // 304: dup_x2
      // 305: dup_x2
      // 306: pop
      // 307: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30a: bipush 1
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x2
      // 30e: dup_x2
      // 30f: pop
      // 310: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 313: bipush 0
      // 314: swap
      // 315: aastore
      // 316: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R1 ([Ljava/lang/Object;)D
      // 319: dstore 115
      // 31b: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 31e: dload 74
      // 320: dload 44
      // 322: lload 38
      // 324: bipush 3
      // 325: anewarray 4
      // 328: dup_x2
      // 329: dup_x2
      // 32a: pop
      // 32b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32e: bipush 2
      // 32f: swap
      // 330: aastore
      // 331: dup_x2
      // 332: dup_x2
      // 333: pop
      // 334: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 337: bipush 1
      // 338: swap
      // 339: aastore
      // 33a: dup_x2
      // 33b: dup_x2
      // 33c: pop
      // 33d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 340: bipush 0
      // 341: swap
      // 342: aastore
      // 343: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R1 ([Ljava/lang/Object;)D
      // 346: dstore 74
      // 348: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 34b: dload 117
      // 34d: dload 44
      // 34f: lload 38
      // 351: bipush 3
      // 352: anewarray 4
      // 355: dup_x2
      // 356: dup_x2
      // 357: pop
      // 358: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35b: bipush 2
      // 35c: swap
      // 35d: aastore
      // 35e: dup_x2
      // 35f: dup_x2
      // 360: pop
      // 361: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 364: bipush 1
      // 365: swap
      // 366: aastore
      // 367: dup_x2
      // 368: dup_x2
      // 369: pop
      // 36a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 36d: bipush 0
      // 36e: swap
      // 36f: aastore
      // 370: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R1 ([Ljava/lang/Object;)D
      // 373: dstore 117
      // 375: bipush 2
      // 376: newarray 4
      // 378: astore 77
      // 37a: aload 77
      // 37c: bipush 0
      // 37d: bipush 0
      // 37e: bastore
      // 37f: aload 77
      // 381: bipush 1
      // 382: bipush 1
      // 383: bastore
      // 384: aload 77
      // 386: astore 76
      // 388: bipush 0
      // 389: istore 77
      // 38b: aload 76
      // 38d: arraylength
      // 38e: istore 78
      // 390: iload 77
      // 392: iload 78
      // 394: if_icmpge 654
      // 397: aload 76
      // 399: iload 77
      // 39b: baload
      // 39c: istore 79
      // 39e: iload 79
      // 3a0: iload 40
      // 3a2: ifeq 259
      // 3a5: iload 40
      // 3a7: lload 17
      // 3a9: lconst_0
      // 3aa: lcmp
      // 3ab: ifle 27b
      // 3ae: ifeq 3bd
      // 3b1: ifeq 3c3
      // 3b4: goto 3bb
      // 3b7: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3ba: athrow
      // 3bb: iload 25
      // 3bd: ifne 3c3
      // 3c0: goto 645
      // 3c3: dload 115
      // 3c5: dstore 80
      // 3c7: dload 74
      // 3c9: dstore 82
      // 3cb: dload 117
      // 3cd: dstore 84
      // 3cf: iload 79
      // 3d1: iload 40
      // 3d3: ifeq 3f9
      // 3d6: ifeq 412
      // 3d9: goto 3e0
      // 3dc: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3df: athrow
      // 3e0: dload 26
      // 3e2: lload 17
      // 3e4: lconst_0
      // 3e5: lcmp
      // 3e6: ifle 410
      // 3e9: dstore 82
      // 3eb: iload 40
      // 3ed: ifeq 407
      // 3f0: iload 66
      // 3f2: goto 3f9
      // 3f5: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3f8: athrow
      // 3f9: ifeq 412
      // 3fc: dload 80
      // 3fe: fload 42
      // 400: ldc 0.2
      // 402: fmul
      // 403: f2d
      // 404: dsub
      // 405: dstore 80
      // 407: dload 84
      // 409: fload 43
      // 40b: ldc 0.2
      // 40d: fmul
      // 40e: f2d
      // 40f: dadd
      // 410: dstore 84
      // 412: getstatic me/rerere/matrix/C__/C_6__280.fd_6y_1085 [Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 415: astore 86
      // 417: bipush 0
      // 418: istore 87
      // 41a: aload 86
      // 41c: arraylength
      // 41d: istore 88
      // 41f: iload 87
      // 421: iload 88
      // 423: if_icmpge 645
      // 426: aload 86
      // 428: iload 87
      // 42a: aaload
      // 42b: astore 89
      // 42d: aload 89
      // 42f: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // 432: checkcast java/lang/Number
      // 435: invokevirtual java/lang/Number.floatValue ()F
      // 438: fstore 90
      // 43a: aload 89
      // 43c: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component2 ()Ljava/lang/Object;
      // 43f: checkcast java/lang/Number
      // 442: invokevirtual java/lang/Number.floatValue ()F
      // 445: fstore 91
      // 447: iload 66
      // 449: iload 40
      // 44b: ifeq 392
      // 44e: iload 40
      // 450: lload 17
      // 452: lconst_0
      // 453: lcmp
      // 454: iflt 3a2
      // 457: lload 17
      // 459: lconst_0
      // 45a: lcmp
      // 45b: iflt 478
      // 45e: ifeq 476
      // 461: ifeq 490
      // 464: goto 46b
      // 467: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 46a: athrow
      // 46b: fload 90
      // 46d: fconst_1
      // 46e: fcmpg
      // 46f: goto 476
      // 472: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 475: athrow
      // 476: iload 40
      // 478: ifeq 486
      // 47b: ifne 489
      // 47e: goto 485
      // 481: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 484: athrow
      // 485: bipush 1
      // 486: goto 48a
      // 489: bipush 0
      // 48a: ifne 490
      // 48d: goto 63d
      // 490: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 493: fload 91
      // 495: ldc 0.98
      // 497: fmul
      // 498: lload 36
      // 49a: dup2_x1
      // 49b: pop2
      // 49c: fload 90
      // 49e: ldc 0.98
      // 4a0: fmul
      // 4a1: fload 67
      // 4a3: fload 42
      // 4a5: fload 43
      // 4a7: bipush 6
      // 4a9: anewarray 4
      // 4ac: dup_x1
      // 4ad: swap
      // 4ae: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b1: bipush 5
      // 4b2: swap
      // 4b3: aastore
      // 4b4: dup_x1
      // 4b5: swap
      // 4b6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b9: bipush 4
      // 4ba: swap
      // 4bb: aastore
      // 4bc: dup_x1
      // 4bd: swap
      // 4be: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c1: bipush 3
      // 4c2: swap
      // 4c3: aastore
      // 4c4: dup_x1
      // 4c5: swap
      // 4c6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c9: bipush 2
      // 4ca: swap
      // 4cb: aastore
      // 4cc: dup_x1
      // 4cd: swap
      // 4ce: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4d1: bipush 1
      // 4d2: swap
      // 4d3: aastore
      // 4d4: dup_x2
      // 4d5: dup_x2
      // 4d6: pop
      // 4d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4da: bipush 0
      // 4db: swap
      // 4dc: aastore
      // 4dd: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R3 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 4e0: astore 92
      // 4e2: dload 80
      // 4e4: aload 92
      // 4e6: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 4e9: checkcast java/lang/Number
      // 4ec: invokevirtual java/lang/Number.doubleValue ()D
      // 4ef: dadd
      // 4f0: dstore 93
      // 4f2: dload 82
      // 4f4: dstore 95
      // 4f6: dload 84
      // 4f8: aload 92
      // 4fa: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // 4fd: checkcast java/lang/Number
      // 500: invokevirtual java/lang/Number.doubleValue ()D
      // 503: dadd
      // 504: dstore 97
      // 506: iload 41
      // 508: ifeq 533
      // 50b: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 50e: lload 28
      // 510: aload 0
      // 511: aload 1
      // 512: bipush 3
      // 513: anewarray 4
      // 516: dup_x1
      // 517: swap
      // 518: bipush 2
      // 519: swap
      // 51a: aastore
      // 51b: dup_x1
      // 51c: swap
      // 51d: bipush 1
      // 51e: swap
      // 51f: aastore
      // 520: dup_x2
      // 521: dup_x2
      // 522: pop
      // 523: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 526: bipush 0
      // 527: swap
      // 528: aastore
      // 529: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R2 ([Ljava/lang/Object;)F
      // 52c: goto 536
      // 52f: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 532: athrow
      // 533: ldc_w 0.91
      // 536: fstore 99
      // 538: dload 93
      // 53a: fload 99
      // 53c: f2d
      // 53d: dmul
      // 53e: dstore 100
      // 540: dload 95
      // 542: ldc2_w 0.08
      // 545: dsub
      // 546: ldc 0.98
      // 548: f2d
      // 549: dmul
      // 54a: dstore 102
      // 54c: dload 97
      // 54e: fload 99
      // 550: f2d
      // 551: dmul
      // 552: dstore 104
      // 554: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 557: pop
      // 558: lload 30
      // 55a: dload 93
      // 55c: dload 97
      // 55e: dload 15
      // 560: dload 19
      // 562: bipush 5
      // 563: anewarray 4
      // 566: dup_x2
      // 567: dup_x2
      // 568: pop
      // 569: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 56c: bipush 4
      // 56d: swap
      // 56e: aastore
      // 56f: dup_x2
      // 570: dup_x2
      // 571: pop
      // 572: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 575: bipush 3
      // 576: swap
      // 577: aastore
      // 578: dup_x2
      // 579: dup_x2
      // 57a: pop
      // 57b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 57e: bipush 2
      // 57f: swap
      // 580: aastore
      // 581: dup_x2
      // 582: dup_x2
      // 583: pop
      // 584: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 587: bipush 1
      // 588: swap
      // 589: aastore
      // 58a: dup_x2
      // 58b: dup_x2
      // 58c: pop
      // 58d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 590: bipush 0
      // 591: swap
      // 592: aastore
      // 593: invokestatic me/rerere/matrix/C__/C_6__280.m_5_2279 ([Ljava/lang/Object;)D
      // 596: dstore 106
      // 598: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 59b: pop
      // 59c: dload 9
      // 59e: dload 93
      // 5a0: dsub
      // 5a1: dload 13
      // 5a3: dload 97
      // 5a5: dsub
      // 5a6: bipush 2
      // 5a7: anewarray 4
      // 5aa: dup_x2
      // 5ab: dup_x2
      // 5ac: pop
      // 5ad: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b0: bipush 1
      // 5b1: swap
      // 5b2: aastore
      // 5b3: dup_x2
      // 5b4: dup_x2
      // 5b5: pop
      // 5b6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b9: bipush 0
      // 5ba: swap
      // 5bb: aastore
      // 5bc: invokestatic me/rerere/matrix/C__/C_6__280.m_2_R0 ([Ljava/lang/Object;)D
      // 5bf: dstore 108
      // 5c1: dload 11
      // 5c3: dload 95
      // 5c5: dsub
      // 5c6: invokestatic java/lang/Math.abs (D)D
      // 5c9: dstore 110
      // 5cb: dload 108
      // 5cd: dload 108
      // 5cf: dmul
      // 5d0: dload 110
      // 5d2: dload 110
      // 5d4: dmul
      // 5d5: ldc2_w 0.25
      // 5d8: dmul
      // 5d9: dadd
      // 5da: dstore 112
      // 5dc: new me/rerere/matrix/C__/C_15_69
      // 5df: dup
      // 5e0: dload 93
      // 5e2: dload 95
      // 5e4: dload 97
      // 5e6: dload 100
      // 5e8: dload 102
      // 5ea: dload 104
      // 5ec: dload 106
      // 5ee: dload 108
      // 5f0: dload 110
      // 5f2: fload 90
      // 5f4: f2i
      // 5f5: fload 91
      // 5f7: f2i
      // 5f8: iload 68
      // 5fa: iload 73
      // 5fc: iload 66
      // 5fe: iload 79
      // 600: invokespecial me/rerere/matrix/C__/C_15_69.<init> (DDDDDDDDDIIIZZZ)V
      // 603: astore 114
      // 605: iinc 62 1
      // 608: dload 58
      // 60a: dload 106
      // 60c: invokestatic java/lang/Math.min (DD)D
      // 60f: dstore 58
      // 611: dload 60
      // 613: dload 106
      // 615: invokestatic java/lang/Math.max (DD)D
      // 618: dstore 60
      // 61a: iload 40
      // 61c: lload 17
      // 61e: lconst_0
      // 61f: lcmp
      // 620: ifle 642
      // 623: ifeq 640
      // 626: dload 112
      // 628: dload 56
      // 62a: dcmpg
      // 62b: ifge 63d
      // 62e: goto 635
      // 631: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 634: athrow
      // 635: dload 112
      // 637: dstore 56
      // 639: aload 114
      // 63b: astore 55
      // 63d: iinc 87 1
      // 640: iload 40
      // 642: ifne 41f
      // 645: iinc 77 1
      // 648: iload 40
      // 64a: lload 17
      // 64c: lconst_0
      // 64d: lcmp
      // 64e: iflt 392
      // 651: ifne 390
      // 654: iinc 71 1
      // 657: iload 40
      // 659: lload 17
      // 65b: lconst_0
      // 65c: lcmp
      // 65d: iflt 39c
      // 660: ifne 257
      // 663: lload 17
      // 665: lconst_0
      // 666: lcmp
      // 667: iflt 68e
      // 66a: iload 68
      // 66c: lload 17
      // 66e: lconst_0
      // 66f: lcmp
      // 670: iflt 67d
      // 673: iload 69
      // 675: if_icmpeq 68e
      // 678: iinc 68 1
      // 67b: iload 40
      // 67d: ifne 211
      // 680: lload 17
      // 682: lconst_0
      // 683: lcmp
      // 684: iflt 21d
      // 687: goto 68e
      // 68a: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 68d: athrow
      // 68e: iinc 64 1
      // 691: iload 40
      // 693: ifne 153
      // 696: lload 17
      // 698: lconst_0
      // 699: lcmp
      // 69a: ifle 6ab
      // 69d: aload 55
      // 69f: lload 17
      // 6a1: lconst_0
      // 6a2: lcmp
      // 6a3: ifle 74e
      // 6a6: dup
      // 6a7: ifnonnull 74e
      // 6aa: pop
      // 6ab: goto 6b2
      // 6ae: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6b1: athrow
      // 6b2: new me/rerere/matrix/C__/C_15_69
      // 6b5: dup
      // 6b6: dload 46
      // 6b8: dload 48
      // 6ba: dload 50
      // 6bc: dload 46
      // 6be: ldc_w 0.91
      // 6c1: f2d
      // 6c2: dmul
      // 6c3: dload 48
      // 6c5: ldc2_w 0.08
      // 6c8: dsub
      // 6c9: ldc 0.98
      // 6cb: f2d
      // 6cc: dmul
      // 6cd: dload 50
      // 6cf: ldc_w 0.91
      // 6d2: f2d
      // 6d3: dmul
      // 6d4: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 6d7: pop
      // 6d8: lload 30
      // 6da: dload 46
      // 6dc: dload 50
      // 6de: dload 15
      // 6e0: dload 19
      // 6e2: bipush 5
      // 6e3: anewarray 4
      // 6e6: dup_x2
      // 6e7: dup_x2
      // 6e8: pop
      // 6e9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6ec: bipush 4
      // 6ed: swap
      // 6ee: aastore
      // 6ef: dup_x2
      // 6f0: dup_x2
      // 6f1: pop
      // 6f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6f5: bipush 3
      // 6f6: swap
      // 6f7: aastore
      // 6f8: dup_x2
      // 6f9: dup_x2
      // 6fa: pop
      // 6fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6fe: bipush 2
      // 6ff: swap
      // 700: aastore
      // 701: dup_x2
      // 702: dup_x2
      // 703: pop
      // 704: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 707: bipush 1
      // 708: swap
      // 709: aastore
      // 70a: dup_x2
      // 70b: dup_x2
      // 70c: pop
      // 70d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 710: bipush 0
      // 711: swap
      // 712: aastore
      // 713: invokestatic me/rerere/matrix/C__/C_6__280.m_5_2279 ([Ljava/lang/Object;)D
      // 716: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 719: pop
      // 71a: dload 9
      // 71c: dload 46
      // 71e: dsub
      // 71f: dload 13
      // 721: dload 50
      // 723: dsub
      // 724: bipush 2
      // 725: anewarray 4
      // 728: dup_x2
      // 729: dup_x2
      // 72a: pop
      // 72b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 72e: bipush 1
      // 72f: swap
      // 730: aastore
      // 731: dup_x2
      // 732: dup_x2
      // 733: pop
      // 734: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 737: bipush 0
      // 738: swap
      // 739: aastore
      // 73a: invokestatic me/rerere/matrix/C__/C_6__280.m_2_R0 ([Ljava/lang/Object;)D
      // 73d: dload 11
      // 73f: dload 48
      // 741: dsub
      // 742: invokestatic java/lang/Math.abs (D)D
      // 745: bipush 0
      // 746: bipush 0
      // 747: bipush 0
      // 748: bipush 0
      // 749: bipush 0
      // 74a: bipush 0
      // 74b: invokespecial me/rerere/matrix/C__/C_15_69.<init> (DDDDDDDDDIIIZZZ)V
      // 74e: astore 63
      // 750: new me/rerere/matrix/C__/C_16_70
      // 753: dup
      // 754: aload 63
      // 756: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 759: pop
      // 75a: lload 30
      // 75c: dload 9
      // 75e: dload 13
      // 760: dload 15
      // 762: dload 19
      // 764: bipush 5
      // 765: anewarray 4
      // 768: dup_x2
      // 769: dup_x2
      // 76a: pop
      // 76b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 76e: bipush 4
      // 76f: swap
      // 770: aastore
      // 771: dup_x2
      // 772: dup_x2
      // 773: pop
      // 774: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 777: bipush 3
      // 778: swap
      // 779: aastore
      // 77a: dup_x2
      // 77b: dup_x2
      // 77c: pop
      // 77d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 780: bipush 2
      // 781: swap
      // 782: aastore
      // 783: dup_x2
      // 784: dup_x2
      // 785: pop
      // 786: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 789: bipush 1
      // 78a: swap
      // 78b: aastore
      // 78c: dup_x2
      // 78d: dup_x2
      // 78e: pop
      // 78f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 792: bipush 0
      // 793: swap
      // 794: aastore
      // 795: invokestatic me/rerere/matrix/C__/C_6__280.m_5_2279 ([Ljava/lang/Object;)D
      // 798: dload 58
      // 79a: dstore 64
      // 79c: dload 64
      // 79e: invokestatic java/lang/Double.isInfinite (D)Z
      // 7a1: ifne 7b0
      // 7a4: dload 64
      // 7a6: invokestatic java/lang/Double.isNaN (D)Z
      // 7a9: ifne 7b0
      // 7ac: bipush 1
      // 7ad: goto 7b1
      // 7b0: bipush 0
      // 7b1: ifeq 7b9
      // 7b4: dload 58
      // 7b6: goto 7c2
      // 7b9: aload 63
      // 7bb: bipush 0
      // 7bc: anewarray 4
      // 7bf: invokevirtual me/rerere/matrix/C__/C_15_69.m_4_635 ([Ljava/lang/Object;)D
      // 7c2: dload 60
      // 7c4: dstore 64
      // 7c6: dload 64
      // 7c8: invokestatic java/lang/Double.isInfinite (D)Z
      // 7cb: ifne 7da
      // 7ce: dload 64
      // 7d0: invokestatic java/lang/Double.isNaN (D)Z
      // 7d3: ifne 7da
      // 7d6: bipush 1
      // 7d7: goto 7db
      // 7da: bipush 0
      // 7db: ifeq 7e3
      // 7de: dload 60
      // 7e0: goto 7ec
      // 7e3: aload 63
      // 7e5: bipush 0
      // 7e6: anewarray 4
      // 7e9: invokevirtual me/rerere/matrix/C__/C_15_69.m_4_635 ([Ljava/lang/Object;)D
      // 7ec: iload 62
      // 7ee: invokespecial me/rerere/matrix/C__/C_16_70.<init> (Lme/rerere/matrix/C__/C_15_69;DDDI)V
      // 7f1: areturn
      // try (212 -> 225): 226 me/rerere/matrix/_/ls
      // try (218 -> 229): 230 me/rerere/matrix/_/ls
      // try (228 -> 234): 235 me/rerere/matrix/_/ls
      // try (237 -> 244): 244 me/rerere/matrix/_/ls
      // try (291 -> 300): 301 me/rerere/matrix/_/ls
      // try (297 -> 305): 306 me/rerere/matrix/_/ls
      // try (311 -> 327): 327 me/rerere/matrix/_/ls
      // try (360 -> 369): 370 me/rerere/matrix/_/ls
      // try (367 -> 373): 374 me/rerere/matrix/_/ls
      // try (393 -> 403): 408 me/rerere/matrix/_/ls
      // try (410 -> 414): 415 me/rerere/matrix/_/ls
      // try (532 -> 539): 540 me/rerere/matrix/_/ls
      // try (551 -> 555): 556 me/rerere/matrix/_/ls
      // try (564 -> 567): 568 me/rerere/matrix/_/ls
      // try (612 -> 623): 624 me/rerere/matrix/_/ls
      // try (622 -> 629): 630 me/rerere/matrix/_/ls
      // try (632 -> 635): 636 me/rerere/matrix/_/ls
      // try (713 -> 740): 740 me/rerere/matrix/_/ls
      // try (878 -> 888): 889 me/rerere/matrix/_/ls
      // try (917 -> 926): 931 me/rerere/matrix/_/ls
      // try (936 -> 948): 949 me/rerere/matrix/_/ls
   }

   public static final double m_0_R1(Object[] param0) {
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
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 3
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Double
      // 1b: invokevirtual java/lang/Double.doubleValue ()D
      // 1e: dstore 5
      // 20: dup
      // 21: bipush 3
      // 22: aaload
      // 23: checkcast java/lang/Long
      // 26: invokevirtual java/lang/Long.longValue ()J
      // 29: lstore 7
      // 2b: dup
      // 2c: bipush 4
      // 2d: aaload
      // 2e: checkcast java/lang/Double
      // 31: invokevirtual java/lang/Double.doubleValue ()D
      // 34: dstore 9
      // 36: pop
      // 37: getstatic me/rerere/matrix/C__/C_6__280.a J
      // 3a: lload 7
      // 3c: lxor
      // 3d: lstore 7
      // 3f: lload 7
      // 41: dup2
      // 42: ldc2_w 75812915815149
      // 45: lxor
      // 46: lstore 11
      // 48: pop2
      // 49: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 4c: pop
      // 4d: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 50: dload 5
      // 52: dload 9
      // 54: bipush 2
      // 55: anewarray 4
      // 58: dup_x2
      // 59: dup_x2
      // 5a: pop
      // 5b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5e: bipush 1
      // 5f: swap
      // 60: aastore
      // 61: dup_x2
      // 62: dup_x2
      // 63: pop
      // 64: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 67: bipush 0
      // 68: swap
      // 69: aastore
      // 6a: invokestatic me/rerere/matrix/C__/C_6__280.m_2_R0 ([Ljava/lang/Object;)D
      // 6d: dstore 14
      // 6f: istore 13
      // 71: dload 14
      // 73: ldc2_w 1.0E-6
      // 76: iload 13
      // 78: ifeq d2
      // 7b: dcmpg
      // 7c: ifgt 8c
      // 7f: goto 86
      // 82: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 85: athrow
      // 86: dconst_1
      // 87: dreturn
      // 88: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8b: athrow
      // 8c: dconst_0
      // 8d: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 90: pop
      // 91: lload 11
      // 93: dload 1
      // 94: dload 3
      // 95: dload 5
      // 97: dload 9
      // 99: bipush 5
      // 9a: anewarray 4
      // 9d: dup_x2
      // 9e: dup_x2
      // 9f: pop
      // a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a3: bipush 4
      // a4: swap
      // a5: aastore
      // a6: dup_x2
      // a7: dup_x2
      // a8: pop
      // a9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ac: bipush 3
      // ad: swap
      // ae: aastore
      // af: dup_x2
      // b0: dup_x2
      // b1: pop
      // b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b5: bipush 2
      // b6: swap
      // b7: aastore
      // b8: dup_x2
      // b9: dup_x2
      // ba: pop
      // bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // be: bipush 1
      // bf: swap
      // c0: aastore
      // c1: dup_x2
      // c2: dup_x2
      // c3: pop
      // c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c7: bipush 0
      // c8: swap
      // c9: aastore
      // ca: invokestatic me/rerere/matrix/C__/C_6__280.m_5_2279 ([Ljava/lang/Object;)D
      // cd: invokestatic java/lang/Math.max (DD)D
      // d0: dload 14
      // d2: ddiv
      // d3: dreturn
      // try (66 -> 72): 73 me/rerere/matrix/_/ls
      // try (70 -> 77): 77 me/rerere/matrix/_/ls
   }

   public static final boolean m_6_2278(@NotNull mk param0, @NotNull Location param1, long param2, @NotNull Player param4, boolean param5, boolean param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_6__280.a J
      // 003: lload 2
      // 004: lxor
      // 005: lstore 2
      // 006: lload 2
      // 007: dup2
      // 008: ldc2_w 46121091439237
      // 00b: lxor
      // 00c: lstore 7
      // 00e: dup2
      // 00f: ldc2_w 69514858589521
      // 012: lxor
      // 013: lstore 9
      // 015: dup2
      // 016: ldc2_w 38434486091807
      // 019: lxor
      // 01a: lstore 11
      // 01c: pop2
      // 01d: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 020: istore 13
      // 022: aload 4
      // 024: invokeinterface org/bukkit/entity/Player.isDead ()Z 1
      // 029: iload 13
      // 02b: ifne 11e
      // 02e: ifne 11d
      // 031: goto 038
      // 034: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 037: athrow
      // 038: aload 0
      // 039: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionTypes.JUMP_BOOST Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionType;
      // 03c: invokevirtual me/rerere/matrix/_/mk.h (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionType;)Z
      // 03f: iload 13
      // 041: ifne 11e
      // 044: goto 04b
      // 047: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 04a: athrow
      // 04b: ifne 11d
      // 04e: goto 055
      // 051: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 054: athrow
      // 055: aload 4
      // 057: invokeinterface org/bukkit/entity/Player.isFlying ()Z 1
      // 05c: iload 13
      // 05e: ifne 11e
      // 061: goto 068
      // 064: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 067: athrow
      // 068: ifne 11d
      // 06b: goto 072
      // 06e: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 071: athrow
      // 072: aload 4
      // 074: invokeinterface org/bukkit/entity/Player.isInsideVehicle ()Z 1
      // 079: iload 13
      // 07b: ifne 11e
      // 07e: goto 085
      // 081: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 084: athrow
      // 085: ifne 11d
      // 088: goto 08f
      // 08b: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08e: athrow
      // 08f: aload 4
      // 091: invokeinterface org/bukkit/entity/Player.isSleeping ()Z 1
      // 096: iload 13
      // 098: ifne 11e
      // 09b: goto 0a2
      // 09e: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a1: athrow
      // 0a2: ifne 11d
      // 0a5: goto 0ac
      // 0a8: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ab: athrow
      // 0ac: aload 1
      // 0ad: invokestatic me/rerere/matrix/_/rb.r (Lorg/bukkit/Location;)Z
      // 0b0: iload 13
      // 0b2: ifne 11e
      // 0b5: goto 0bc
      // 0b8: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bb: athrow
      // 0bc: ifeq 11d
      // 0bf: goto 0c6
      // 0c2: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c5: athrow
      // 0c6: aload 4
      // 0c8: invokestatic me/rerere/matrix/_/rb.t (Lorg/bukkit/entity/Player;)Z
      // 0cb: iload 13
      // 0cd: ifne 11e
      // 0d0: goto 0d7
      // 0d3: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d6: athrow
      // 0d7: ifne 11d
      // 0da: goto 0e1
      // 0dd: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e0: athrow
      // 0e1: aload 4
      // 0e3: invokestatic me/rerere/matrix/_/rb.m_1_3371 (Lorg/bukkit/entity/Player;)Z
      // 0e6: iload 13
      // 0e8: ifne 11e
      // 0eb: goto 0f2
      // 0ee: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f1: athrow
      // 0f2: ifne 11d
      // 0f5: goto 0fc
      // 0f8: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0fb: athrow
      // 0fc: aload 4
      // 0fe: invokestatic me/rerere/matrix/_/rb.m_9_3414 (Lorg/bukkit/entity/Player;)Z
      // 101: iload 13
      // 103: lload 2
      // 104: lconst_0
      // 105: lcmp
      // 106: iflt 123
      // 109: ifne 121
      // 10c: goto 113
      // 10f: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 112: athrow
      // 113: ifeq 11f
      // 116: goto 11d
      // 119: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 11c: athrow
      // 11d: bipush 0
      // 11e: ireturn
      // 11f: iload 5
      // 121: iload 13
      // 123: ifne 16b
      // 126: ifeq 162
      // 129: goto 130
      // 12c: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 12f: athrow
      // 130: invokestatic java/lang/System.currentTimeMillis ()J
      // 133: aload 0
      // 134: bipush 0
      // 135: anewarray 4
      // 138: invokevirtual me/rerere/matrix/_/mk.m_4_R1 ([Ljava/lang/Object;)J
      // 13b: lsub
      // 13c: getstatic me/rerere/matrix/C__/C_6__280.e J
      // 13f: lcmp
      // 140: iload 13
      // 142: lload 2
      // 143: lconst_0
      // 144: lcmp
      // 145: ifle 16d
      // 148: ifne 16b
      // 14b: goto 152
      // 14e: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 151: athrow
      // 152: ifle 162
      // 155: goto 15c
      // 158: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 15b: athrow
      // 15c: bipush 0
      // 15d: ireturn
      // 15e: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 161: athrow
      // 162: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 165: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 168: invokevirtual me/rerere/matrix/_/q.t (Lme/rerere/matrix/_/w;)Z
      // 16b: iload 13
      // 16d: ifne 1c5
      // 170: ifeq 1bc
      // 173: goto 17a
      // 176: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 179: athrow
      // 17a: aload 4
      // 17c: invokeinterface org/bukkit/entity/Player.isGliding ()Z 1
      // 181: iload 13
      // 183: ifne 1bb
      // 186: goto 18d
      // 189: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 18c: athrow
      // 18d: ifne 1ba
      // 190: goto 197
      // 193: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 196: athrow
      // 197: aload 0
      // 198: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionTypes.LEVITATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionType;
      // 19b: invokevirtual me/rerere/matrix/_/mk.h (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionType;)Z
      // 19e: iload 13
      // 1a0: lload 2
      // 1a1: lconst_0
      // 1a2: lcmp
      // 1a3: iflt 1c7
      // 1a6: ifne 1c5
      // 1a9: goto 1b0
      // 1ac: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1af: athrow
      // 1b0: ifeq 1bc
      // 1b3: goto 1ba
      // 1b6: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1b9: athrow
      // 1ba: bipush 0
      // 1bb: ireturn
      // 1bc: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 1bf: getstatic me/rerere/matrix/_/w.weight Lme/rerere/matrix/_/w;
      // 1c2: invokevirtual me/rerere/matrix/_/q.h (Lme/rerere/matrix/_/w;)Z
      // 1c5: iload 13
      // 1c7: ifne 226
      // 1ca: ifeq 216
      // 1cd: goto 1d4
      // 1d0: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d3: athrow
      // 1d4: aload 4
      // 1d6: invokeinterface org/bukkit/entity/Player.isSwimming ()Z 1
      // 1db: iload 13
      // 1dd: ifne 215
      // 1e0: goto 1e7
      // 1e3: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e6: athrow
      // 1e7: ifne 214
      // 1ea: goto 1f1
      // 1ed: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f0: athrow
      // 1f1: aload 4
      // 1f3: invokeinterface org/bukkit/entity/Player.isRiptiding ()Z 1
      // 1f8: iload 13
      // 1fa: lload 2
      // 1fb: lconst_0
      // 1fc: lcmp
      // 1fd: ifle 228
      // 200: ifne 226
      // 203: goto 20a
      // 206: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 209: athrow
      // 20a: ifeq 216
      // 20d: goto 214
      // 210: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 213: athrow
      // 214: bipush 0
      // 215: ireturn
      // 216: aload 4
      // 218: invokeinterface org/bukkit/entity/Player.getWalkSpeed ()F 1
      // 21d: ldc 0.2
      // 21f: fsub
      // 220: invokestatic java/lang/Math.abs (F)F
      // 223: ldc 0.02
      // 225: fcmpl
      // 226: iload 13
      // 228: ifne 26d
      // 22b: ifgt 265
      // 22e: goto 235
      // 231: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 234: athrow
      // 235: aload 4
      // 237: invokeinterface org/bukkit/entity/Player.getMaximumNoDamageTicks ()I 1
      // 23c: iload 13
      // 23e: lload 2
      // 23f: lconst_0
      // 240: lcmp
      // 241: ifle 299
      // 244: ifne 297
      // 247: goto 24e
      // 24a: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 24d: athrow
      // 24e: sipush 16390
      // 251: ldc2_w 5785871678467972066
      // 254: lload 2
      // 255: lxor
      // 256: invokedynamic x (IJ)I bsm=me/rerere/matrix/C__/C_6__280.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: if_icmpge 26e
      // 25e: goto 265
      // 261: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 264: athrow
      // 265: bipush 0
      // 266: goto 26d
      // 269: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 26c: athrow
      // 26d: ireturn
      // 26e: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 271: aload 4
      // 273: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 278: lload 11
      // 27a: dup2_x1
      // 27b: pop2
      // 27c: aload 1
      // 27d: bipush 3
      // 27e: anewarray 4
      // 281: dup_x1
      // 282: swap
      // 283: bipush 2
      // 284: swap
      // 285: aastore
      // 286: dup_x1
      // 287: swap
      // 288: bipush 1
      // 289: swap
      // 28a: aastore
      // 28b: dup_x2
      // 28c: dup_x2
      // 28d: pop
      // 28e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 291: bipush 0
      // 292: swap
      // 293: aastore
      // 294: invokespecial me/rerere/matrix/C__/C_6__280.m_2_R1 ([Ljava/lang/Object;)Z
      // 297: iload 13
      // 299: lload 2
      // 29a: lconst_0
      // 29b: lcmp
      // 29c: ifle 2bd
      // 29f: ifne 2bb
      // 2a2: ifeq 2b2
      // 2a5: goto 2ac
      // 2a8: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2ab: athrow
      // 2ac: bipush 0
      // 2ad: ireturn
      // 2ae: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2b1: athrow
      // 2b2: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 2b5: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 2b8: invokevirtual me/rerere/matrix/_/q.t (Lme/rerere/matrix/_/w;)Z
      // 2bb: iload 13
      // 2bd: ifne 310
      // 2c0: ifeq 30e
      // 2c3: goto 2ca
      // 2c6: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2c9: athrow
      // 2ca: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 2cd: aload 0
      // 2ce: lload 9
      // 2d0: aload 4
      // 2d2: bipush 3
      // 2d3: anewarray 4
      // 2d6: dup_x1
      // 2d7: swap
      // 2d8: bipush 2
      // 2d9: swap
      // 2da: aastore
      // 2db: dup_x2
      // 2dc: dup_x2
      // 2dd: pop
      // 2de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e1: bipush 1
      // 2e2: swap
      // 2e3: aastore
      // 2e4: dup_x1
      // 2e5: swap
      // 2e6: bipush 0
      // 2e7: swap
      // 2e8: aastore
      // 2e9: invokespecial me/rerere/matrix/C__/C_6__280.m_0_R0 ([Ljava/lang/Object;)Z
      // 2ec: iload 13
      // 2ee: lload 2
      // 2ef: lconst_0
      // 2f0: lcmp
      // 2f1: iflt 312
      // 2f4: ifne 310
      // 2f7: goto 2fe
      // 2fa: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2fd: athrow
      // 2fe: ifeq 30e
      // 301: goto 308
      // 304: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 307: athrow
      // 308: bipush 0
      // 309: ireturn
      // 30a: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 30d: athrow
      // 30e: iload 6
      // 310: iload 13
      // 312: ifne 35b
      // 315: ifeq 35a
      // 318: goto 31f
      // 31b: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 31e: athrow
      // 31f: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 322: aload 1
      // 323: lload 7
      // 325: dconst_1
      // 326: bipush 3
      // 327: anewarray 4
      // 32a: dup_x2
      // 32b: dup_x2
      // 32c: pop
      // 32d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 330: bipush 2
      // 331: swap
      // 332: aastore
      // 333: dup_x2
      // 334: dup_x2
      // 335: pop
      // 336: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 339: bipush 1
      // 33a: swap
      // 33b: aastore
      // 33c: dup_x1
      // 33d: swap
      // 33e: bipush 0
      // 33f: swap
      // 340: aastore
      // 341: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R0 ([Ljava/lang/Object;)Z
      // 344: iload 13
      // 346: ifne 35b
      // 349: goto 350
      // 34c: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 34f: athrow
      // 350: ifeq 35e
      // 353: goto 35a
      // 356: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 359: athrow
      // 35a: bipush 1
      // 35b: goto 35f
      // 35e: bipush 0
      // 35f: ireturn
      // try (20 -> 25): 26 me/rerere/matrix/_/ls
      // try (24 -> 33): 34 me/rerere/matrix/_/ls
      // try (28 -> 37): 38 me/rerere/matrix/_/ls
      // try (36 -> 44): 45 me/rerere/matrix/_/ls
      // try (40 -> 48): 49 me/rerere/matrix/_/ls
      // try (47 -> 55): 56 me/rerere/matrix/_/ls
      // try (51 -> 59): 60 me/rerere/matrix/_/ls
      // try (58 -> 66): 67 me/rerere/matrix/_/ls
      // try (62 -> 70): 71 me/rerere/matrix/_/ls
      // try (69 -> 77): 78 me/rerere/matrix/_/ls
      // try (73 -> 81): 82 me/rerere/matrix/_/ls
      // try (80 -> 88): 89 me/rerere/matrix/_/ls
      // try (84 -> 92): 93 me/rerere/matrix/_/ls
      // try (91 -> 99): 100 me/rerere/matrix/_/ls
      // try (95 -> 103): 104 me/rerere/matrix/_/ls
      // try (102 -> 114): 115 me/rerere/matrix/_/ls
      // try (106 -> 118): 119 me/rerere/matrix/_/ls
      // try (124 -> 127): 128 me/rerere/matrix/_/ls
      // try (126 -> 144): 145 me/rerere/matrix/_/ls
      // try (130 -> 148): 149 me/rerere/matrix/_/ls
      // try (147 -> 153): 153 me/rerere/matrix/_/ls
      // try (158 -> 161): 162 me/rerere/matrix/_/ls
      // try (160 -> 168): 169 me/rerere/matrix/_/ls
      // try (164 -> 172): 173 me/rerere/matrix/_/ls
      // try (171 -> 184): 185 me/rerere/matrix/_/ls
      // try (175 -> 188): 189 me/rerere/matrix/_/ls
      // try (196 -> 199): 200 me/rerere/matrix/_/ls
      // try (198 -> 206): 207 me/rerere/matrix/_/ls
      // try (202 -> 210): 211 me/rerere/matrix/_/ls
      // try (209 -> 221): 222 me/rerere/matrix/_/ls
      // try (213 -> 225): 226 me/rerere/matrix/_/ls
      // try (237 -> 240): 241 me/rerere/matrix/_/ls
      // try (239 -> 251): 252 me/rerere/matrix/_/ls
      // try (243 -> 260): 261 me/rerere/matrix/_/ls
      // try (254 -> 264): 265 me/rerere/matrix/_/ls
      // try (295 -> 302): 303 me/rerere/matrix/_/ls
      // try (301 -> 307): 307 me/rerere/matrix/_/ls
      // try (312 -> 315): 316 me/rerere/matrix/_/ls
      // try (314 -> 348): 349 me/rerere/matrix/_/ls
      // try (318 -> 352): 353 me/rerere/matrix/_/ls
      // try (351 -> 357): 357 me/rerere/matrix/_/ls
      // try (360 -> 363): 364 me/rerere/matrix/_/ls
      // try (362 -> 394): 395 me/rerere/matrix/_/ls
      // try (366 -> 398): 399 me/rerere/matrix/_/ls
   }

   public static final double m_5_2279(Object[] param0) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 3
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Double
      // 1b: invokevirtual java/lang/Double.doubleValue ()D
      // 1e: dstore 5
      // 20: dup
      // 21: bipush 3
      // 22: aaload
      // 23: checkcast java/lang/Double
      // 26: invokevirtual java/lang/Double.doubleValue ()D
      // 29: dstore 7
      // 2b: dup
      // 2c: bipush 4
      // 2d: aaload
      // 2e: checkcast java/lang/Double
      // 31: invokevirtual java/lang/Double.doubleValue ()D
      // 34: dstore 9
      // 36: pop
      // 37: getstatic me/rerere/matrix/C__/C_6__280.a J
      // 3a: lload 1
      // 3b: lxor
      // 3c: lstore 1
      // 3d: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 40: pop
      // 41: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 44: dload 7
      // 46: dload 9
      // 48: bipush 2
      // 49: anewarray 4
      // 4c: dup_x2
      // 4d: dup_x2
      // 4e: pop
      // 4f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 52: bipush 1
      // 53: swap
      // 54: aastore
      // 55: dup_x2
      // 56: dup_x2
      // 57: pop
      // 58: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b: bipush 0
      // 5c: swap
      // 5d: aastore
      // 5e: invokestatic me/rerere/matrix/C__/C_6__280.m_2_R0 ([Ljava/lang/Object;)D
      // 61: dstore 12
      // 63: istore 11
      // 65: dload 12
      // 67: ldc2_w 1.0E-6
      // 6a: iload 11
      // 6c: ifeq ab
      // 6f: dcmpg
      // 70: ifgt 9f
      // 73: goto 7a
      // 76: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 79: athrow
      // 7a: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 7d: pop
      // 7e: dload 3
      // 7f: dload 5
      // 81: bipush 2
      // 82: anewarray 4
      // 85: dup_x2
      // 86: dup_x2
      // 87: pop
      // 88: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8b: bipush 1
      // 8c: swap
      // 8d: aastore
      // 8e: dup_x2
      // 8f: dup_x2
      // 90: pop
      // 91: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 94: bipush 0
      // 95: swap
      // 96: aastore
      // 97: invokestatic me/rerere/matrix/C__/C_6__280.m_2_R0 ([Ljava/lang/Object;)D
      // 9a: dreturn
      // 9b: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9e: athrow
      // 9f: dload 3
      // a0: dload 7
      // a2: dmul
      // a3: dload 5
      // a5: dload 9
      // a7: dmul
      // a8: dadd
      // a9: dload 12
      // ab: ddiv
      // ac: dreturn
      // try (60 -> 66): 67 me/rerere/matrix/_/ls
      // try (64 -> 91): 91 me/rerere/matrix/_/ls
   }

   public static final double m_6_2280(
      @NotNull mk param0,
      long param1,
      @NotNull Location param3,
      float param4,
      double param5,
      double param7,
      double param9,
      double param11,
      int param13,
      int param14,
      double param15
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_6__280.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 97716457882175
      // 00b: lxor
      // 00c: lstore 17
      // 00e: dup2
      // 00f: ldc2_w 113279284250552
      // 012: lxor
      // 013: lstore 19
      // 015: dup2
      // 016: ldc2_w 89491070027644
      // 019: lxor
      // 01a: lstore 21
      // 01c: dup2
      // 01d: ldc2_w 68232438612923
      // 020: lxor
      // 021: lstore 23
      // 023: pop2
      // 024: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 027: pop
      // 028: dload 9
      // 02a: dload 11
      // 02c: bipush 2
      // 02d: anewarray 4
      // 030: dup_x2
      // 031: dup_x2
      // 032: pop
      // 033: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 036: bipush 1
      // 037: swap
      // 038: aastore
      // 039: dup_x2
      // 03a: dup_x2
      // 03b: pop
      // 03c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 03f: bipush 0
      // 040: swap
      // 041: aastore
      // 042: invokestatic me/rerere/matrix/C__/C_6__280.m_2_R0 ([Ljava/lang/Object;)D
      // 045: dstore 26
      // 047: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 04a: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 04d: pop
      // 04e: dload 5
      // 050: dload 7
      // 052: bipush 2
      // 053: anewarray 4
      // 056: dup_x2
      // 057: dup_x2
      // 058: pop
      // 059: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 05c: bipush 1
      // 05d: swap
      // 05e: aastore
      // 05f: dup_x2
      // 060: dup_x2
      // 061: pop
      // 062: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 065: bipush 0
      // 066: swap
      // 067: aastore
      // 068: invokestatic me/rerere/matrix/C__/C_6__280.m_2_R0 ([Ljava/lang/Object;)D
      // 06b: dstore 28
      // 06d: istore 25
      // 06f: dload 26
      // 071: iload 25
      // 073: ifeq 0a1
      // 076: ldc2_w 1.0E-6
      // 079: dcmpg
      // 07a: ifle 0a0
      // 07d: goto 084
      // 080: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 083: athrow
      // 084: dload 28
      // 086: ldc2_w 1.0E-6
      // 089: dcmpg
      // 08a: iload 25
      // 08c: ifeq 0aa
      // 08f: goto 096
      // 092: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 095: athrow
      // 096: ifgt 0a2
      // 099: goto 0a0
      // 09c: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09f: athrow
      // 0a0: dconst_0
      // 0a1: dreturn
      // 0a2: aload 0
      // 0a3: invokevirtual me/rerere/matrix/_/mk.m_h_R10 ()Lme/rerere/matrix/_/gl;
      // 0a6: aload 3
      // 0a7: invokevirtual me/rerere/matrix/_/gl.h (Lorg/bukkit/Location;)Z
      // 0aa: istore 30
      // 0ac: fload 4
      // 0ae: ldc 3.1415927
      // 0b0: fmul
      // 0b1: ldc 180.0
      // 0b3: fdiv
      // 0b4: f2d
      // 0b5: invokestatic java/lang/Math.sin (D)D
      // 0b8: d2f
      // 0b9: fstore 31
      // 0bb: fload 4
      // 0bd: ldc 3.1415927
      // 0bf: fmul
      // 0c0: ldc 180.0
      // 0c2: fdiv
      // 0c3: f2d
      // 0c4: invokestatic java/lang/Math.cos (D)D
      // 0c7: d2f
      // 0c8: fstore 32
      // 0ca: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 0cd: lload 19
      // 0cf: aload 0
      // 0d0: bipush 2
      // 0d1: anewarray 4
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 1
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: invokespecial me/rerere/matrix/C__/C_6__280.m_1_2281 ([Ljava/lang/Object;)D
      // 0e5: dstore 33
      // 0e7: dconst_0
      // 0e8: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 0eb: pop
      // 0ec: lload 17
      // 0ee: dload 5
      // 0f0: dload 7
      // 0f2: dload 9
      // 0f4: dload 11
      // 0f6: bipush 5
      // 0f7: anewarray 4
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 100: bipush 4
      // 101: swap
      // 102: aastore
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 109: bipush 3
      // 10a: swap
      // 10b: aastore
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 112: bipush 2
      // 113: swap
      // 114: aastore
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11b: bipush 1
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x2
      // 11f: dup_x2
      // 120: pop
      // 121: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 124: bipush 0
      // 125: swap
      // 126: aastore
      // 127: invokestatic me/rerere/matrix/C__/C_6__280.m_5_2279 ([Ljava/lang/Object;)D
      // 12a: invokestatic java/lang/Math.max (DD)D
      // 12d: dstore 35
      // 12f: dconst_0
      // 130: dstore 37
      // 132: iload 13
      // 134: bipush 0
      // 135: iload 14
      // 137: bipush 0
      // 138: invokestatic me/rerere/matrix/thirdparty/kotlin/ranges/RangesKt.coerceAtLeast (II)I
      // 13b: invokestatic me/rerere/matrix/thirdparty/kotlin/ranges/RangesKt.coerceIn (III)I
      // 13e: istore 39
      // 140: iload 39
      // 142: ifle 156
      // 145: new me/rerere/matrix/thirdparty/kotlin/ranges/IntRange
      // 148: dup
      // 149: bipush 0
      // 14a: iload 39
      // 14c: invokespecial me/rerere/matrix/thirdparty/kotlin/ranges/IntRange.<init> (II)V
      // 14f: goto 15f
      // 152: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 155: athrow
      // 156: new me/rerere/matrix/thirdparty/kotlin/ranges/IntRange
      // 159: dup
      // 15a: bipush 0
      // 15b: bipush 0
      // 15c: invokespecial me/rerere/matrix/thirdparty/kotlin/ranges/IntRange.<init> (II)V
      // 15f: astore 40
      // 161: bipush 2
      // 162: newarray 4
      // 164: astore 42
      // 166: aload 42
      // 168: bipush 0
      // 169: bipush 0
      // 16a: bastore
      // 16b: aload 42
      // 16d: bipush 1
      // 16e: bipush 1
      // 16f: bastore
      // 170: aload 42
      // 172: astore 41
      // 174: bipush 0
      // 175: istore 42
      // 177: aload 41
      // 179: arraylength
      // 17a: istore 43
      // 17c: iload 42
      // 17e: iload 43
      // 180: if_icmpge 4d9
      // 183: aload 41
      // 185: iload 42
      // 187: baload
      // 188: istore 44
      // 18a: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 18d: aload 0
      // 18e: aload 3
      // 18f: iload 30
      // 191: iload 44
      // 193: lload 21
      // 195: bipush 5
      // 196: anewarray 4
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19f: bipush 4
      // 1a0: swap
      // 1a1: aastore
      // 1a2: dup_x1
      // 1a3: swap
      // 1a4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1a7: bipush 3
      // 1a8: swap
      // 1a9: aastore
      // 1aa: dup_x1
      // 1ab: swap
      // 1ac: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1af: bipush 2
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x1
      // 1b3: swap
      // 1b4: bipush 1
      // 1b5: swap
      // 1b6: aastore
      // 1b7: dup_x1
      // 1b8: swap
      // 1b9: bipush 0
      // 1ba: swap
      // 1bb: aastore
      // 1bc: invokespecial me/rerere/matrix/C__/C_6__280.m_2_R2 ([Ljava/lang/Object;)F
      // 1bf: fstore 45
      // 1c1: aload 40
      // 1c3: invokevirtual me/rerere/matrix/thirdparty/kotlin/ranges/IntRange.getFirst ()I
      // 1c6: istore 46
      // 1c8: aload 40
      // 1ca: invokevirtual me/rerere/matrix/thirdparty/kotlin/ranges/IntRange.getLast ()I
      // 1cd: istore 47
      // 1cf: iload 25
      // 1d1: lload 1
      // 1d2: lconst_0
      // 1d3: lcmp
      // 1d4: ifle 4d6
      // 1d7: ifeq 4d4
      // 1da: iload 46
      // 1dc: iload 47
      // 1de: if_icmpgt 4d1
      // 1e1: goto 1e8
      // 1e4: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e7: athrow
      // 1e8: dconst_0
      // 1e9: dstore 63
      // 1eb: dload 5
      // 1ed: dstore 63
      // 1ef: dconst_0
      // 1f0: dstore 65
      // 1f2: dload 7
      // 1f4: dstore 65
      // 1f6: bipush 0
      // 1f7: istore 48
      // 1f9: iload 48
      // 1fb: iload 46
      // 1fd: if_icmpge 236
      // 200: iload 48
      // 202: istore 49
      // 204: bipush 0
      // 205: istore 50
      // 207: dload 63
      // 209: dload 15
      // 20b: dmul
      // 20c: dstore 63
      // 20e: dload 65
      // 210: dload 15
      // 212: dmul
      // 213: dstore 65
      // 215: nop
      // 216: iinc 48 1
      // 219: iload 25
      // 21b: lload 1
      // 21c: lconst_0
      // 21d: lcmp
      // 21e: iflt 226
      // 221: ifeq 288
      // 224: iload 25
      // 226: ifne 1f9
      // 229: lload 1
      // 22a: lconst_0
      // 22b: lcmp
      // 22c: ifle 219
      // 22f: goto 236
      // 232: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 235: athrow
      // 236: iload 46
      // 238: iload 25
      // 23a: ifeq 289
      // 23d: ifle 288
      // 240: goto 247
      // 243: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 246: athrow
      // 247: dload 63
      // 249: invokestatic java/lang/Math.abs (D)D
      // 24c: dload 33
      // 24e: dcmpg
      // 24f: iload 25
      // 251: lload 1
      // 252: lconst_0
      // 253: lcmp
      // 254: iflt 278
      // 257: ifeq 276
      // 25a: goto 261
      // 25d: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 260: athrow
      // 261: ifge 26e
      // 264: goto 26b
      // 267: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 26a: athrow
      // 26b: dconst_0
      // 26c: dstore 63
      // 26e: dload 65
      // 270: invokestatic java/lang/Math.abs (D)D
      // 273: dload 33
      // 275: dcmpg
      // 276: iload 25
      // 278: ifeq 289
      // 27b: ifge 288
      // 27e: goto 285
      // 281: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 284: athrow
      // 285: dconst_0
      // 286: dstore 65
      // 288: bipush 2
      // 289: newarray 4
      // 28b: astore 49
      // 28d: aload 49
      // 28f: bipush 0
      // 290: bipush 0
      // 291: bastore
      // 292: aload 49
      // 294: bipush 1
      // 295: bipush 1
      // 296: bastore
      // 297: aload 49
      // 299: astore 48
      // 29b: bipush 0
      // 29c: istore 49
      // 29e: aload 48
      // 2a0: arraylength
      // 2a1: istore 50
      // 2a3: iload 49
      // 2a5: iload 50
      // 2a7: if_icmpge 4a9
      // 2aa: aload 48
      // 2ac: iload 49
      // 2ae: baload
      // 2af: istore 51
      // 2b1: iload 51
      // 2b3: iload 25
      // 2b5: lload 1
      // 2b6: lconst_0
      // 2b7: lcmp
      // 2b8: iflt 4b9
      // 2bb: ifeq 4b1
      // 2be: iload 25
      // 2c0: ifeq 2fa
      // 2c3: goto 2ca
      // 2c6: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2c9: athrow
      // 2ca: ifeq 2f8
      // 2cd: goto 2d4
      // 2d0: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2d3: athrow
      // 2d4: iload 30
      // 2d6: iload 25
      // 2d8: lload 1
      // 2d9: lconst_0
      // 2da: lcmp
      // 2db: ifle 302
      // 2de: ifeq 2fa
      // 2e1: goto 2e8
      // 2e4: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2e7: athrow
      // 2e8: ifne 2f8
      // 2eb: goto 2f2
      // 2ee: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f1: athrow
      // 2f2: lload 1
      // 2f3: lconst_0
      // 2f4: lcmp
      // 2f5: ifgt 49b
      // 2f8: iload 51
      // 2fa: lload 1
      // 2fb: lconst_0
      // 2fc: lcmp
      // 2fd: iflt 311
      // 300: iload 25
      // 302: ifeq 311
      // 305: ifeq 321
      // 308: goto 30f
      // 30b: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 30e: athrow
      // 30f: iload 44
      // 311: ifeq 321
      // 314: fload 31
      // 316: fneg
      // 317: ldc 0.2
      // 319: fmul
      // 31a: goto 322
      // 31d: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 320: athrow
      // 321: fconst_0
      // 322: fstore 52
      // 324: iload 51
      // 326: lload 1
      // 327: lconst_0
      // 328: lcmp
      // 329: iflt 33d
      // 32c: iload 25
      // 32e: ifeq 33d
      // 331: ifeq 34c
      // 334: goto 33b
      // 337: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 33a: athrow
      // 33b: iload 44
      // 33d: ifeq 34c
      // 340: fload 32
      // 342: ldc 0.2
      // 344: fmul
      // 345: goto 34d
      // 348: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 34b: athrow
      // 34c: fconst_0
      // 34d: fstore 53
      // 34f: getstatic me/rerere/matrix/C__/C_6__280.fd_6y_1085 [Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 352: astore 54
      // 354: bipush 0
      // 355: istore 55
      // 357: aload 54
      // 359: arraylength
      // 35a: istore 56
      // 35c: iload 55
      // 35e: iload 56
      // 360: if_icmpge 49b
      // 363: aload 54
      // 365: iload 55
      // 367: aaload
      // 368: astore 57
      // 36a: aload 57
      // 36c: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component1 ()Ljava/lang/Object;
      // 36f: checkcast java/lang/Number
      // 372: invokevirtual java/lang/Number.floatValue ()F
      // 375: fstore 58
      // 377: aload 57
      // 379: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.component2 ()Ljava/lang/Object;
      // 37c: checkcast java/lang/Number
      // 37f: invokevirtual java/lang/Number.floatValue ()F
      // 382: fstore 59
      // 384: iload 44
      // 386: iload 25
      // 388: ifeq 2a5
      // 38b: iload 25
      // 38d: lload 1
      // 38e: lconst_0
      // 38f: lcmp
      // 390: iflt 2b5
      // 393: lload 1
      // 394: lconst_0
      // 395: lcmp
      // 396: iflt 3b3
      // 399: ifeq 3b1
      // 39c: ifeq 3cb
      // 39f: goto 3a6
      // 3a2: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3a5: athrow
      // 3a6: fload 58
      // 3a8: fconst_1
      // 3a9: fcmpg
      // 3aa: goto 3b1
      // 3ad: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3b0: athrow
      // 3b1: iload 25
      // 3b3: ifeq 3c1
      // 3b6: ifne 3c4
      // 3b9: goto 3c0
      // 3bc: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3bf: athrow
      // 3c0: bipush 1
      // 3c1: goto 3c5
      // 3c4: bipush 0
      // 3c5: ifne 3cb
      // 3c8: goto 493
      // 3cb: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 3ce: fload 59
      // 3d0: ldc 0.98
      // 3d2: fmul
      // 3d3: lload 23
      // 3d5: dup2_x1
      // 3d6: pop2
      // 3d7: fload 58
      // 3d9: ldc 0.98
      // 3db: fmul
      // 3dc: fload 45
      // 3de: fload 31
      // 3e0: fload 32
      // 3e2: bipush 6
      // 3e4: anewarray 4
      // 3e7: dup_x1
      // 3e8: swap
      // 3e9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3ec: bipush 5
      // 3ed: swap
      // 3ee: aastore
      // 3ef: dup_x1
      // 3f0: swap
      // 3f1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3f4: bipush 4
      // 3f5: swap
      // 3f6: aastore
      // 3f7: dup_x1
      // 3f8: swap
      // 3f9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3fc: bipush 3
      // 3fd: swap
      // 3fe: aastore
      // 3ff: dup_x1
      // 400: swap
      // 401: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 404: bipush 2
      // 405: swap
      // 406: aastore
      // 407: dup_x1
      // 408: swap
      // 409: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 40c: bipush 1
      // 40d: swap
      // 40e: aastore
      // 40f: dup_x2
      // 410: dup_x2
      // 411: pop
      // 412: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 415: bipush 0
      // 416: swap
      // 417: aastore
      // 418: invokespecial me/rerere/matrix/C__/C_6__280.m_6_R3 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 41b: astore 60
      // 41d: getstatic me/rerere/matrix/C__/C_6__280.fd_6x_1082 Lme/rerere/matrix/C__/C_6__280;
      // 420: pop
      // 421: dload 63
      // 423: fload 52
      // 425: f2d
      // 426: dadd
      // 427: aload 60
      // 429: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 42c: checkcast java/lang/Number
      // 42f: invokevirtual java/lang/Number.doubleValue ()D
      // 432: dadd
      // 433: lload 17
      // 435: dup2_x2
      // 436: pop2
      // 437: dload 65
      // 439: fload 53
      // 43b: f2d
      // 43c: dadd
      // 43d: aload 60
      // 43f: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // 442: checkcast java/lang/Number
      // 445: invokevirtual java/lang/Number.doubleValue ()D
      // 448: dadd
      // 449: dload 9
      // 44b: dload 11
      // 44d: bipush 5
      // 44e: anewarray 4
      // 451: dup_x2
      // 452: dup_x2
      // 453: pop
      // 454: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 457: bipush 4
      // 458: swap
      // 459: aastore
      // 45a: dup_x2
      // 45b: dup_x2
      // 45c: pop
      // 45d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 460: bipush 3
      // 461: swap
      // 462: aastore
      // 463: dup_x2
      // 464: dup_x2
      // 465: pop
      // 466: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 469: bipush 2
      // 46a: swap
      // 46b: aastore
      // 46c: dup_x2
      // 46d: dup_x2
      // 46e: pop
      // 46f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 472: bipush 1
      // 473: swap
      // 474: aastore
      // 475: dup_x2
      // 476: dup_x2
      // 477: pop
      // 478: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 47b: bipush 0
      // 47c: swap
      // 47d: aastore
      // 47e: invokestatic me/rerere/matrix/C__/C_6__280.m_5_2279 ([Ljava/lang/Object;)D
      // 481: dstore 61
      // 483: dload 37
      // 485: dload 35
      // 487: dconst_0
      // 488: dload 61
      // 48a: invokestatic java/lang/Math.max (DD)D
      // 48d: dsub
      // 48e: invokestatic java/lang/Math.max (DD)D
      // 491: dstore 37
      // 493: iinc 55 1
      // 496: iload 25
      // 498: ifne 35c
      // 49b: iinc 49 1
      // 49e: iload 25
      // 4a0: lload 1
      // 4a1: lconst_0
      // 4a2: lcmp
      // 4a3: iflt 2a5
      // 4a6: ifne 2a3
      // 4a9: lload 1
      // 4aa: lconst_0
      // 4ab: lcmp
      // 4ac: ifle 4d1
      // 4af: iload 46
      // 4b1: lload 1
      // 4b2: lconst_0
      // 4b3: lcmp
      // 4b4: ifle 4c1
      // 4b7: iload 47
      // 4b9: if_icmpeq 4d1
      // 4bc: iinc 46 1
      // 4bf: iload 25
      // 4c1: ifne 1e8
      // 4c4: lload 1
      // 4c5: lconst_0
      // 4c6: lcmp
      // 4c7: iflt 29e
      // 4ca: goto 4d1
      // 4cd: invokestatic me/rerere/matrix/C__/C_6__280.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4d0: athrow
      // 4d1: iinc 42 1
      // 4d4: iload 25
      // 4d6: ifne 17c
      // 4d9: dload 37
      // 4db: dreturn
      // try (68 -> 74): 75 me/rerere/matrix/_/ls
      // try (71 -> 82): 83 me/rerere/matrix/_/ls
      // try (77 -> 86): 87 me/rerere/matrix/_/ls
      // try (190 -> 198): 198 me/rerere/matrix/_/ls
      // try (276 -> 285): 286 me/rerere/matrix/_/ls
      // try (313 -> 323): 328 me/rerere/matrix/_/ls
      // try (330 -> 334): 335 me/rerere/matrix/_/ls
      // try (333 -> 347): 348 me/rerere/matrix/_/ls
      // try (337 -> 351): 352 me/rerere/matrix/_/ls
      // try (360 -> 363): 364 me/rerere/matrix/_/ls
      // try (393 -> 402): 403 me/rerere/matrix/_/ls
      // try (400 -> 406): 407 me/rerere/matrix/_/ls
      // try (405 -> 416): 417 me/rerere/matrix/_/ls
      // try (409 -> 420): 421 me/rerere/matrix/_/ls
      // try (428 -> 435): 436 me/rerere/matrix/_/ls
      // try (439 -> 445): 445 me/rerere/matrix/_/ls
      // try (449 -> 457): 458 me/rerere/matrix/_/ls
      // try (461 -> 466): 466 me/rerere/matrix/_/ls
      // try (497 -> 508): 509 me/rerere/matrix/_/ls
      // try (507 -> 514): 515 me/rerere/matrix/_/ls
      // try (517 -> 520): 521 me/rerere/matrix/_/ls
      // try (669 -> 678): 683 me/rerere/matrix/_/ls
   }

   static {
      long var16 = a ^ 62153816248902L;
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[6];
      int var8 = 0;
      String var9 = "p»\u009fß#\u008b\u0007\u000b\u0080W®0ÐO\u009fè-j\u0086@³QröT\nÿg½oç\u0083";
      int var10 = "p»\u009fß#\u008b\u0007\u000b\u0080W®0ÐO\u009fè-j\u0086@³QröT\nÿg½oç\u0083".length();
      byte var7 = 0;

      label33:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var20 = var11;
         var10001 = var8++;
         long var25 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var29 = -1;

         while (true) {
            long var13 = var25;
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
            long var32 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var29) {
               case 0:
                  var20[var10001] = var32;
                  if (var7 >= var10) {
                     b = var11;
                     c = new Integer[6];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 6548981115881129703L;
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
                     long var28 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var24 = -1;
                     e = var28;
                     fd_6x_1082 = new C_6__280();
                     Pair[] var18 = new Pair[a(14429, 5903217215631539961L ^ var16)];
                     var18[0] = TuplesKt.to(0.0F, 0.0F);
                     var18[1] = TuplesKt.to(1.0F, 0.0F);
                     var18[2] = TuplesKt.to(-1.0F, 0.0F);
                     var18[3] = TuplesKt.to(0.0F, 1.0F);
                     var18[4] = TuplesKt.to(0.0F, -1.0F);
                     var18[5] = TuplesKt.to(1.0F, 1.0F);
                     var18[a(24390, 7063369158893296096L ^ var16)] = TuplesKt.to(-1.0F, 1.0F);
                     var18[a(11046, 7471462244153240963L ^ var16)] = TuplesKt.to(1.0F, -1.0F);
                     var18[a(7272, 1560942570681014987L ^ var16)] = TuplesKt.to(-1.0F, -1.0F);
                     fd_6y_1085 = var18;
                     return;
                  }
                  break;
               default:
                  var20[var10001] = var32;
                  if (var7 < var10) {
                     continue label33;
                  }

                  var9 = "¤\u0010Æ\u0010\u0093%L\u0012^q\"É\u0012\u0006\u009e\u0002";
                  var10 = "¤\u0010Æ\u0010\u0093%L\u0012^q\"É\u0012\u0006\u009e\u0002".length();
                  var7 = 0;
            }

            byte var23 = var7;
            var7 += 8;
            var12 = var9.substring(var23, var7).getBytes("ISO-8859-1");
            var20 = var11;
            var10001 = var8++;
            var25 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var29 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18728;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/6_", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/6_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
