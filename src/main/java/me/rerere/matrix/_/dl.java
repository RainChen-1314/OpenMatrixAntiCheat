package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_6i_289;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.util.Vector;

public final class dl {
   @NotNull
   private List fd_6_1208;
   @NotNull
   private final List fd_0_1209;
   @NotNull
   private final mk fd_4_1210;
   private static String fd_2_1211;
   private static final long a = aq.a(-251238188091788294L, 7340636295167523163L, MethodHandles.lookup().lookupClass()).a(80789323410742L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;
   private static final long f;

   public final void m_h_R0() {
      long var1 = a ^ 126687854272603L;
      int var3 = sb.m_6_3533();

      try {
         boolean var10000 = this.fd_0_1209.isEmpty();
         if (var3 != 0) {
            return;
         }

         if (var10000) {
            return;
         }
      } catch (IllegalStateException var4) {
         throw a(var4);
      }

      this.fd_0_1209.removeIf(var1x -> (Boolean)var0.invoke(var1x));
   }

   @NotNull
   public final Set h(@NotNull Vector param1, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/dl.a J
      // 003: ldc2_w 4115453410430
      // 006: lxor
      // 007: lstore 4
      // 009: new java/util/HashSet
      // 00c: dup
      // 00d: invokespecial java/util/HashSet.<init> ()V
      // 010: astore 7
      // 012: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 015: aload 0
      // 016: bipush 0
      // 017: anewarray 4
      // 01a: invokevirtual me/rerere/matrix/_/dl.m_6_R2 ([Ljava/lang/Object;)Ljava/util/List;
      // 01d: checkcast java/lang/Iterable
      // 020: astore 9
      // 022: bipush 0
      // 023: istore 10
      // 025: istore 6
      // 027: aload 9
      // 029: iload 6
      // 02b: ifne 065
      // 02e: instanceof java/util/Collection
      // 031: ifeq 063
      // 034: goto 03b
      // 037: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 03a: athrow
      // 03b: aload 9
      // 03d: checkcast java/util/Collection
      // 040: iload 6
      // 042: ifne 065
      // 045: goto 04c
      // 048: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 04b: athrow
      // 04c: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 051: ifeq 063
      // 054: goto 05b
      // 057: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 05a: athrow
      // 05b: bipush 0
      // 05c: goto 0aa
      // 05f: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 062: athrow
      // 063: aload 9
      // 065: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 06a: astore 11
      // 06c: aload 11
      // 06e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 073: ifeq 0a9
      // 076: aload 11
      // 078: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 07d: astore 12
      // 07f: aload 12
      // 081: checkcast me/rerere/matrix/C__/C_26_120
      // 084: astore 13
      // 086: bipush 0
      // 087: istore 14
      // 089: aload 13
      // 08b: bipush 0
      // 08c: anewarray 4
      // 08f: invokevirtual me/rerere/matrix/C__/C_26_120.m_6_R7 ([Ljava/lang/Object;)Lme/rerere/matrix/_/aj;
      // 092: getstatic me/rerere/matrix/_/aj.threshold Lme/rerere/matrix/_/aj;
      // 095: if_acmpne 09c
      // 098: bipush 1
      // 099: goto 09d
      // 09c: bipush 0
      // 09d: ifeq 06c
      // 0a0: bipush 1
      // 0a1: iload 6
      // 0a3: ifne 087
      // 0a6: goto 0aa
      // 0a9: bipush 0
      // 0aa: istore 8
      // 0ac: aload 0
      // 0ad: bipush 0
      // 0ae: anewarray 4
      // 0b1: invokevirtual me/rerere/matrix/_/dl.m_6_R2 ([Ljava/lang/Object;)Ljava/util/List;
      // 0b4: checkcast java/lang/Iterable
      // 0b7: astore 10
      // 0b9: bipush 0
      // 0ba: istore 11
      // 0bc: aload 10
      // 0be: iload 6
      // 0c0: ifne 0fa
      // 0c3: instanceof java/util/Collection
      // 0c6: ifeq 0f8
      // 0c9: goto 0d0
      // 0cc: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0cf: athrow
      // 0d0: aload 10
      // 0d2: checkcast java/util/Collection
      // 0d5: iload 6
      // 0d7: ifne 0fa
      // 0da: goto 0e1
      // 0dd: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e0: athrow
      // 0e1: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 0e6: ifeq 0f8
      // 0e9: goto 0f0
      // 0ec: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ef: athrow
      // 0f0: bipush 0
      // 0f1: goto 13f
      // 0f4: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0f7: athrow
      // 0f8: aload 10
      // 0fa: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 0ff: astore 12
      // 101: aload 12
      // 103: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 108: ifeq 13e
      // 10b: aload 12
      // 10d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 112: astore 13
      // 114: aload 13
      // 116: checkcast me/rerere/matrix/C__/C_26_120
      // 119: astore 14
      // 11b: bipush 0
      // 11c: istore 15
      // 11e: aload 14
      // 120: bipush 0
      // 121: anewarray 4
      // 124: invokevirtual me/rerere/matrix/C__/C_26_120.m_6_R7 ([Ljava/lang/Object;)Lme/rerere/matrix/_/aj;
      // 127: getstatic me/rerere/matrix/_/aj.angle Lme/rerere/matrix/_/aj;
      // 12a: if_acmpne 131
      // 12d: bipush 1
      // 12e: goto 132
      // 131: bipush 0
      // 132: ifeq 101
      // 135: bipush 1
      // 136: iload 6
      // 138: ifne 11c
      // 13b: goto 13f
      // 13e: bipush 0
      // 13f: istore 9
      // 141: iload 8
      // 143: iload 6
      // 145: ifne 186
      // 148: ifeq 184
      // 14b: goto 152
      // 14e: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 151: athrow
      // 152: iload 9
      // 154: iload 6
      // 156: ifne 186
      // 159: goto 160
      // 15c: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 15f: athrow
      // 160: ifeq 184
      // 163: goto 16a
      // 166: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 169: athrow
      // 16a: bipush 2
      // 16b: anewarray 182
      // 16e: astore 10
      // 170: aload 10
      // 172: bipush 0
      // 173: getstatic me/rerere/matrix/_/aj.threshold Lme/rerere/matrix/_/aj;
      // 176: aastore
      // 177: aload 10
      // 179: bipush 1
      // 17a: getstatic me/rerere/matrix/_/aj.angle Lme/rerere/matrix/_/aj;
      // 17d: aastore
      // 17e: aload 10
      // 180: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/SetsKt.setOf ([Ljava/lang/Object;)Ljava/util/Set;
      // 183: areturn
      // 184: iload 8
      // 186: iload 6
      // 188: ifne 34b
      // 18b: ifeq 349
      // 18e: goto 195
      // 191: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 194: athrow
      // 195: aload 0
      // 196: bipush 0
      // 197: anewarray 4
      // 19a: invokevirtual me/rerere/matrix/_/dl.m_6_R2 ([Ljava/lang/Object;)Ljava/util/List;
      // 19d: checkcast java/lang/Iterable
      // 1a0: astore 11
      // 1a2: nop
      // 1a3: bipush 0
      // 1a4: istore 12
      // 1a6: aload 11
      // 1a8: astore 13
      // 1aa: new java/util/ArrayList
      // 1ad: dup
      // 1ae: invokespecial java/util/ArrayList.<init> ()V
      // 1b1: checkcast java/util/Collection
      // 1b4: astore 14
      // 1b6: bipush 0
      // 1b7: istore 15
      // 1b9: aload 13
      // 1bb: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 1c0: astore 16
      // 1c2: aload 16
      // 1c4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1c9: ifeq 215
      // 1cc: aload 16
      // 1ce: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1d3: astore 17
      // 1d5: aload 17
      // 1d7: checkcast me/rerere/matrix/C__/C_26_120
      // 1da: astore 18
      // 1dc: bipush 0
      // 1dd: istore 19
      // 1df: iload 6
      // 1e1: ifne 224
      // 1e4: aload 18
      // 1e6: bipush 0
      // 1e7: anewarray 4
      // 1ea: invokevirtual me/rerere/matrix/C__/C_26_120.m_6_R7 ([Ljava/lang/Object;)Lme/rerere/matrix/_/aj;
      // 1ed: getstatic me/rerere/matrix/_/aj.threshold Lme/rerere/matrix/_/aj;
      // 1f0: if_acmpne 202
      // 1f3: goto 1fa
      // 1f6: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1f9: athrow
      // 1fa: bipush 1
      // 1fb: goto 203
      // 1fe: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 201: athrow
      // 202: bipush 0
      // 203: ifeq 1c2
      // 206: aload 14
      // 208: aload 17
      // 20a: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 20f: pop
      // 210: iload 6
      // 212: ifeq 1c2
      // 215: aload 14
      // 217: checkcast java/util/List
      // 21a: nop
      // 21b: checkcast java/lang/Iterable
      // 21e: astore 11
      // 220: nop
      // 221: bipush 0
      // 222: istore 12
      // 224: aload 11
      // 226: iload 6
      // 228: ifne 262
      // 22b: instanceof java/util/Collection
      // 22e: ifeq 260
      // 231: goto 238
      // 234: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 237: athrow
      // 238: aload 11
      // 23a: checkcast java/util/Collection
      // 23d: iload 6
      // 23f: ifne 262
      // 242: goto 249
      // 245: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 248: athrow
      // 249: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 24e: ifeq 260
      // 251: goto 258
      // 254: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 257: athrow
      // 258: bipush 0
      // 259: goto 326
      // 25c: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 25f: athrow
      // 260: aload 11
      // 262: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 267: astore 13
      // 269: aload 13
      // 26b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 270: ifeq 325
      // 273: aload 13
      // 275: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 27a: astore 14
      // 27c: aload 14
      // 27e: checkcast me/rerere/matrix/C__/C_26_120
      // 281: astore 15
      // 283: bipush 0
      // 284: istore 16
      // 286: aload 15
      // 288: bipush 0
      // 289: anewarray 4
      // 28c: invokevirtual me/rerere/matrix/C__/C_26_120.m_1_1095 ([Ljava/lang/Object;)D
      // 28f: aload 1
      // 290: invokevirtual org/bukkit/util/Vector.getY ()D
      // 293: dsub
      // 294: invokestatic java/lang/Math.abs (D)D
      // 297: ldc2_w 0.001
      // 29a: dcmpg
      // 29b: iload 6
      // 29d: ifne 315
      // 2a0: ifle 314
      // 2a3: aload 15
      // 2a5: bipush 0
      // 2a6: anewarray 4
      // 2a9: invokevirtual me/rerere/matrix/C__/C_26_120.m_1_1095 ([Ljava/lang/Object;)D
      // 2ac: dconst_0
      // 2ad: dcmpg
      // 2ae: iload 6
      // 2b0: ifne 305
      // 2b3: goto 2ba
      // 2b6: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2b9: athrow
      // 2ba: ifge 2e5
      // 2bd: goto 2c4
      // 2c0: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2c3: athrow
      // 2c4: aload 1
      // 2c5: invokevirtual org/bukkit/util/Vector.getY ()D
      // 2c8: invokestatic java/lang/Math.abs (D)D
      // 2cb: ldc2_w 0.001
      // 2ce: dcmpg
      // 2cf: iload 6
      // 2d1: ifne 315
      // 2d4: goto 2db
      // 2d7: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2da: athrow
      // 2db: ifle 314
      // 2de: goto 2e5
      // 2e1: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2e4: athrow
      // 2e5: aload 15
      // 2e7: bipush 0
      // 2e8: anewarray 4
      // 2eb: invokevirtual me/rerere/matrix/C__/C_26_120.m_1_1095 ([Ljava/lang/Object;)D
      // 2ee: aload 1
      // 2ef: invokevirtual org/bukkit/util/Vector.getY ()D
      // 2f2: dsub
      // 2f3: ldc2_w 0.078
      // 2f6: dsub
      // 2f7: invokestatic java/lang/Math.abs (D)D
      // 2fa: ldc2_w 0.001
      // 2fd: dcmpg
      // 2fe: goto 305
      // 301: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 304: athrow
      // 305: iload 6
      // 307: ifne 315
      // 30a: ifgt 318
      // 30d: goto 314
      // 310: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 313: athrow
      // 314: bipush 1
      // 315: goto 319
      // 318: bipush 0
      // 319: ifeq 269
      // 31c: bipush 1
      // 31d: iload 6
      // 31f: ifne 29b
      // 322: goto 326
      // 325: bipush 0
      // 326: istore 10
      // 328: iload 10
      // 32a: iload 6
      // 32c: ifne 34b
      // 32f: ifeq 349
      // 332: goto 339
      // 335: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 338: athrow
      // 339: aload 7
      // 33b: getstatic me/rerere/matrix/_/aj.threshold Lme/rerere/matrix/_/aj;
      // 33e: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // 341: pop
      // 342: goto 349
      // 345: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 348: athrow
      // 349: iload 9
      // 34b: ifeq 481
      // 34e: dconst_0
      // 34f: dstore 22
      // 351: dconst_0
      // 352: dstore 24
      // 354: dconst_0
      // 355: dstore 26
      // 357: aload 0
      // 358: bipush 0
      // 359: anewarray 4
      // 35c: invokevirtual me/rerere/matrix/_/dl.m_6_R2 ([Ljava/lang/Object;)Ljava/util/List;
      // 35f: checkcast java/lang/Iterable
      // 362: astore 13
      // 364: bipush 0
      // 365: istore 14
      // 367: aload 13
      // 369: astore 15
      // 36b: new java/util/ArrayList
      // 36e: dup
      // 36f: invokespecial java/util/ArrayList.<init> ()V
      // 372: checkcast java/util/Collection
      // 375: astore 16
      // 377: bipush 0
      // 378: istore 17
      // 37a: aload 15
      // 37c: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 381: astore 18
      // 383: aload 18
      // 385: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 38a: ifeq 3d6
      // 38d: aload 18
      // 38f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 394: astore 19
      // 396: aload 19
      // 398: checkcast me/rerere/matrix/C__/C_26_120
      // 39b: astore 20
      // 39d: bipush 0
      // 39e: istore 21
      // 3a0: iload 6
      // 3a2: ifne 3e5
      // 3a5: aload 20
      // 3a7: bipush 0
      // 3a8: anewarray 4
      // 3ab: invokevirtual me/rerere/matrix/C__/C_26_120.m_6_R7 ([Ljava/lang/Object;)Lme/rerere/matrix/_/aj;
      // 3ae: getstatic me/rerere/matrix/_/aj.angle Lme/rerere/matrix/_/aj;
      // 3b1: if_acmpne 3c3
      // 3b4: goto 3bb
      // 3b7: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3ba: athrow
      // 3bb: bipush 1
      // 3bc: goto 3c4
      // 3bf: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3c2: athrow
      // 3c3: bipush 0
      // 3c4: ifeq 383
      // 3c7: aload 16
      // 3c9: aload 19
      // 3cb: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 3d0: pop
      // 3d1: iload 6
      // 3d3: ifeq 383
      // 3d6: aload 16
      // 3d8: checkcast java/util/List
      // 3db: nop
      // 3dc: checkcast java/lang/Iterable
      // 3df: astore 13
      // 3e1: nop
      // 3e2: bipush 0
      // 3e3: istore 14
      // 3e5: aload 13
      // 3e7: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 3ec: astore 15
      // 3ee: aload 15
      // 3f0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3f5: ifeq 451
      // 3f8: aload 15
      // 3fa: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3ff: astore 16
      // 401: aload 16
      // 403: checkcast me/rerere/matrix/C__/C_26_120
      // 406: astore 17
      // 408: bipush 0
      // 409: istore 18
      // 40b: dload 22
      // 40d: aload 17
      // 40f: bipush 0
      // 410: anewarray 4
      // 413: invokevirtual me/rerere/matrix/C__/C_26_120.m_2_R2 ([Ljava/lang/Object;)D
      // 416: invokestatic java/lang/Math.abs (D)D
      // 419: dadd
      // 41a: dstore 22
      // 41c: dload 24
      // 41e: aload 17
      // 420: bipush 0
      // 421: anewarray 4
      // 424: invokevirtual me/rerere/matrix/C__/C_26_120.m_1_1095 ([Ljava/lang/Object;)D
      // 427: invokestatic java/lang/Math.abs (D)D
      // 42a: dadd
      // 42b: dstore 24
      // 42d: dload 26
      // 42f: aload 17
      // 431: bipush 0
      // 432: anewarray 4
      // 435: invokevirtual me/rerere/matrix/C__/C_26_120.m_5_1104 ([Ljava/lang/Object;)D
      // 438: invokestatic java/lang/Math.abs (D)D
      // 43b: dadd
      // 43c: dstore 26
      // 43e: nop
      // 43f: nop
      // 440: iload 6
      // 442: ifne 452
      // 445: iload 6
      // 447: ifeq 3ee
      // 44a: goto 451
      // 44d: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 450: athrow
      // 451: nop
      // 452: aload 1
      // 453: invokevirtual org/bukkit/util/Vector.getY ()D
      // 456: dload 2
      // 457: dsub
      // 458: invokestatic java/lang/Math.abs (D)D
      // 45b: dload 24
      // 45d: ldc2_w 0.001
      // 460: dadd
      // 461: dcmpg
      // 462: iload 6
      // 464: ifne 480
      // 467: ifgt 481
      // 46a: goto 471
      // 46d: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 470: athrow
      // 471: aload 7
      // 473: getstatic me/rerere/matrix/_/aj.angle Lme/rerere/matrix/_/aj;
      // 476: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // 479: goto 480
      // 47c: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 47f: athrow
      // 480: pop
      // 481: aload 7
      // 483: checkcast java/util/Set
      // 486: areturn
      // try (18 -> 23): 24 java/lang/IllegalStateException
      // try (21 -> 30): 31 java/lang/IllegalStateException
      // try (26 -> 35): 36 java/lang/IllegalStateException
      // try (33 -> 40): 40 java/lang/IllegalStateException
      // try (80 -> 85): 86 java/lang/IllegalStateException
      // try (83 -> 92): 93 java/lang/IllegalStateException
      // try (88 -> 97): 98 java/lang/IllegalStateException
      // try (95 -> 102): 102 java/lang/IllegalStateException
      // try (134 -> 138): 139 java/lang/IllegalStateException
      // try (137 -> 144): 145 java/lang/IllegalStateException
      // try (141 -> 148): 149 java/lang/IllegalStateException
      // try (166 -> 169): 170 java/lang/IllegalStateException
      // try (204 -> 212): 213 java/lang/IllegalStateException
      // try (206 -> 217): 217 java/lang/IllegalStateException
      // try (235 -> 240): 241 java/lang/IllegalStateException
      // try (238 -> 247): 248 java/lang/IllegalStateException
      // try (243 -> 252): 253 java/lang/IllegalStateException
      // try (250 -> 257): 257 java/lang/IllegalStateException
      // try (285 -> 294): 295 java/lang/IllegalStateException
      // try (286 -> 298): 299 java/lang/IllegalStateException
      // try (297 -> 308): 309 java/lang/IllegalStateException
      // try (301 -> 312): 313 java/lang/IllegalStateException
      // try (311 -> 327): 328 java/lang/IllegalStateException
      // try (330 -> 333): 334 java/lang/IllegalStateException
      // try (346 -> 350): 351 java/lang/IllegalStateException
      // try (349 -> 357): 358 java/lang/IllegalStateException
      // try (399 -> 407): 408 java/lang/IllegalStateException
      // try (401 -> 412): 412 java/lang/IllegalStateException
      // try (468 -> 474): 475 java/lang/IllegalStateException
      // try (478 -> 490): 491 java/lang/IllegalStateException
      // try (489 -> 496): 497 java/lang/IllegalStateException
   }

   public final void h(@NotNull PacketSendEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/dl.a J
      // 003: ldc2_w 44256348017306
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 116373609441178
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 48834377398995
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 01b: istore 8
      // 01d: aload 1
      // 01e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 021: astore 10
      // 023: aload 10
      // 025: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.ENTITY_VELOCITY Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 028: iload 8
      // 02a: ifne 07c
      // 02d: if_acmpne 077
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 036: athrow
      // 037: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityVelocity
      // 03a: dup
      // 03b: aload 1
      // 03c: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityVelocity.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 03f: astore 11
      // 041: new me/rerere/matrix/C__/C_26_120
      // 044: dup
      // 045: aload 11
      // 047: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityVelocity.getVelocity ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 04a: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.x D
      // 04d: aload 11
      // 04f: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityVelocity.getVelocity ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 052: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.y D
      // 055: aload 11
      // 057: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityVelocity.getVelocity ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 05a: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.z D
      // 05d: getstatic me/rerere/matrix/_/aj.threshold Lme/rerere/matrix/_/aj;
      // 060: lconst_0
      // 061: aconst_null
      // 062: bipush 0
      // 063: sipush 11506
      // 066: ldc2_w 2606410489927407742
      // 069: lload 2
      // 06a: lxor
      // 06b: invokedynamic m (IJ)I bsm=me/rerere/matrix/_/dl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: aconst_null
      // 071: invokespecial me/rerere/matrix/C__/C_26_120.<init> (DDDLme/rerere/matrix/_/aj;JLjava/util/UUID;ZILme/rerere/matrix/thirdparty/kotlin/jvm/internal/DefaultConstructorMarker;)V
      // 074: goto 0fc
      // 077: aload 10
      // 079: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.EXPLOSION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 07c: if_acmpne 0d6
      // 07f: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerExplosion
      // 082: dup
      // 083: aload 1
      // 084: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerExplosion.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 087: astore 11
      // 089: iload 8
      // 08b: ifne 0d2
      // 08e: aload 11
      // 090: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerExplosion.getKnockback ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 093: dup
      // 094: ifnull 0d1
      // 097: goto 09e
      // 09a: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 09d: athrow
      // 09e: astore 12
      // 0a0: bipush 0
      // 0a1: istore 13
      // 0a3: new me/rerere/matrix/C__/C_26_120
      // 0a6: dup
      // 0a7: aload 12
      // 0a9: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.x D
      // 0ac: aload 12
      // 0ae: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.y D
      // 0b1: aload 12
      // 0b3: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.z D
      // 0b6: getstatic me/rerere/matrix/_/aj.angle Lme/rerere/matrix/_/aj;
      // 0b9: lconst_0
      // 0ba: aconst_null
      // 0bb: bipush 0
      // 0bc: sipush 5906
      // 0bf: ldc2_w 3138909831025566623
      // 0c2: lload 2
      // 0c3: lxor
      // 0c4: invokedynamic m (IJ)I bsm=me/rerere/matrix/_/dl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aconst_null
      // 0ca: invokespecial me/rerere/matrix/C__/C_26_120.<init> (DDDLme/rerere/matrix/_/aj;JLjava/util/UUID;ZILme/rerere/matrix/thirdparty/kotlin/jvm/internal/DefaultConstructorMarker;)V
      // 0cd: nop
      // 0ce: goto 0fc
      // 0d1: pop
      // 0d2: aconst_null
      // 0d3: goto 0fc
      // 0d6: new java/lang/IllegalStateException
      // 0d9: dup
      // 0da: aload 1
      // 0db: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 0de: lload 6
      // 0e0: bipush 2
      // 0e1: anewarray 4
      // 0e4: dup_x2
      // 0e5: dup_x2
      // 0e6: pop
      // 0e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ea: bipush 1
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: bipush 0
      // 0f0: swap
      // 0f1: aastore
      // 0f2: invokestatic me/rerere/matrix/_/dl.m_6_R1 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0f5: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0f8: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0fb: athrow
      // 0fc: astore 9
      // 0fe: iload 8
      // 100: ifne 15f
      // 103: aload 9
      // 105: ifnonnull 114
      // 108: goto 10f
      // 10b: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 10e: athrow
      // 10f: return
      // 110: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 113: athrow
      // 114: aload 0
      // 115: getfield me/rerere/matrix/_/dl.fd_4_1210 Lme/rerere/matrix/_/mk;
      // 118: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 11b: aload 0
      // 11c: aload 9
      // 11e: invokedynamic invoke (Lme/rerere/matrix/_/dl;Lme/rerere/matrix/C__/C_26_120;)Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, me/rerere/matrix/_/dl.m_6_2611 (Lme/rerere/matrix/_/dl;Lme/rerere/matrix/C__/C_26_120;)Lme/rerere/matrix/thirdparty/kotlin/Unit;, ()Lme/rerere/matrix/thirdparty/kotlin/Unit; ]
      // 123: aload 9
      // 125: invokedynamic invoke (Lme/rerere/matrix/C__/C_26_120;)Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, me/rerere/matrix/_/dl.m_6_R0 (Lme/rerere/matrix/C__/C_26_120;)Lme/rerere/matrix/thirdparty/kotlin/Unit;, ()Lme/rerere/matrix/thirdparty/kotlin/Unit; ]
      // 12a: invokevirtual me/rerere/matrix/_/xe.h (Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0;Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0;)Lme/rerere/matrix/_/hl;
      // 12d: pop
      // 12e: aload 0
      // 12f: lconst_0
      // 130: bipush 1
      // 131: lload 4
      // 133: aconst_null
      // 134: bipush 5
      // 135: anewarray 4
      // 138: dup_x1
      // 139: swap
      // 13a: bipush 4
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 143: bipush 3
      // 144: swap
      // 145: aastore
      // 146: dup_x1
      // 147: swap
      // 148: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14b: bipush 2
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x2
      // 14f: dup_x2
      // 150: pop
      // 151: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 154: bipush 1
      // 155: swap
      // 156: aastore
      // 157: dup_x1
      // 158: swap
      // 159: bipush 0
      // 15a: swap
      // 15b: aastore
      // 15c: invokestatic me/rerere/matrix/_/dl.m_6_R0 ([Ljava/lang/Object;)V
      // 15f: return
      // try (19 -> 24): 25 java/lang/IllegalStateException
      // try (63 -> 69): 70 java/lang/IllegalStateException
      // try (123 -> 127): 128 java/lang/IllegalStateException
      // try (125 -> 131): 131 java/lang/IllegalStateException
   }

   /** @deprecated */
   @NotNull
   public final C_6i_289 m_6_2614(long param1, @NotNull Vector param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/dl.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: new java/util/ArrayList
      // 009: dup
      // 00a: invokespecial java/util/ArrayList.<init> ()V
      // 00d: astore 5
      // 00f: aload 5
      // 011: aload 3
      // 012: invokevirtual org/bukkit/util/Vector.clone ()Lorg/bukkit/util/Vector;
      // 015: aconst_null
      // 016: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 019: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 01c: pop
      // 01d: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 020: aload 0
      // 021: getfield me/rerere/matrix/_/dl.fd_0_1209 Ljava/util/List;
      // 024: checkcast java/lang/Iterable
      // 027: astore 6
      // 029: istore 4
      // 02b: bipush 0
      // 02c: istore 7
      // 02e: aload 6
      // 030: astore 8
      // 032: new java/util/ArrayList
      // 035: dup
      // 036: invokespecial java/util/ArrayList.<init> ()V
      // 039: checkcast java/util/Collection
      // 03c: astore 9
      // 03e: bipush 0
      // 03f: istore 10
      // 041: aload 8
      // 043: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 048: astore 11
      // 04a: aload 11
      // 04c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 051: ifeq 0a3
      // 054: aload 11
      // 056: lload 1
      // 057: lconst_0
      // 058: lcmp
      // 059: ifle 0bf
      // 05c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 061: astore 12
      // 063: aload 12
      // 065: checkcast me/rerere/matrix/C__/C_26_120
      // 068: astore 13
      // 06a: bipush 0
      // 06b: istore 14
      // 06d: iload 4
      // 06f: ifeq 0b8
      // 072: aload 13
      // 074: bipush 0
      // 075: anewarray 4
      // 078: invokevirtual me/rerere/matrix/C__/C_26_120.m_6_R7 ([Ljava/lang/Object;)Lme/rerere/matrix/_/aj;
      // 07b: getstatic me/rerere/matrix/_/aj.threshold Lme/rerere/matrix/_/aj;
      // 07e: if_acmpne 090
      // 081: goto 088
      // 084: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 087: athrow
      // 088: bipush 1
      // 089: goto 091
      // 08c: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 08f: athrow
      // 090: bipush 0
      // 091: ifeq 04a
      // 094: aload 9
      // 096: aload 12
      // 098: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 09d: pop
      // 09e: iload 4
      // 0a0: ifne 04a
      // 0a3: aload 9
      // 0a5: checkcast java/util/List
      // 0a8: nop
      // 0a9: checkcast java/lang/Iterable
      // 0ac: astore 6
      // 0ae: nop
      // 0af: bipush 0
      // 0b0: lload 1
      // 0b1: lconst_0
      // 0b2: lcmp
      // 0b3: ifle 051
      // 0b6: istore 7
      // 0b8: aload 6
      // 0ba: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 0bf: astore 8
      // 0c1: aload 8
      // 0c3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c8: ifeq 12a
      // 0cb: aload 8
      // 0cd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d2: astore 9
      // 0d4: aload 9
      // 0d6: checkcast me/rerere/matrix/C__/C_26_120
      // 0d9: astore 10
      // 0db: bipush 0
      // 0dc: istore 11
      // 0de: aload 5
      // 0e0: new org/bukkit/util/Vector
      // 0e3: dup
      // 0e4: aload 10
      // 0e6: bipush 0
      // 0e7: anewarray 4
      // 0ea: invokevirtual me/rerere/matrix/C__/C_26_120.m_2_R2 ([Ljava/lang/Object;)D
      // 0ed: aload 10
      // 0ef: bipush 0
      // 0f0: anewarray 4
      // 0f3: invokevirtual me/rerere/matrix/C__/C_26_120.m_1_1095 ([Ljava/lang/Object;)D
      // 0f6: aload 10
      // 0f8: bipush 0
      // 0f9: anewarray 4
      // 0fc: invokevirtual me/rerere/matrix/C__/C_26_120.m_5_1104 ([Ljava/lang/Object;)D
      // 0ff: invokespecial org/bukkit/util/Vector.<init> (DDD)V
      // 102: aload 10
      // 104: invokestatic me/rerere/matrix/thirdparty/kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/Pair;
      // 107: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 10a: pop
      // 10b: nop
      // 10c: nop
      // 10d: iload 4
      // 10f: lload 1
      // 110: lconst_0
      // 111: lcmp
      // 112: ifle 11a
      // 115: ifeq 12b
      // 118: iload 4
      // 11a: ifne 0c1
      // 11d: lload 1
      // 11e: lconst_0
      // 11f: lcmp
      // 120: ifle 10d
      // 123: goto 12a
      // 126: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 129: athrow
      // 12a: nop
      // 12b: new me/rerere/matrix/C__/C_6i_289
      // 12e: dup
      // 12f: aload 5
      // 131: checkcast java/util/List
      // 134: invokespecial me/rerere/matrix/C__/C_6i_289.<init> (Ljava/util/List;)V
      // 137: areturn
      // try (50 -> 58): 59 java/lang/IllegalStateException
      // try (52 -> 63): 63 java/lang/IllegalStateException
      // try (99 -> 129): 134 java/lang/IllegalStateException
   }

   public final void h(@NotNull List var1) {
      this.fd_6_1208 = var1;
   }

   @NotNull
   public final List m_6_R2(Object[] var1) {
      return this.fd_6_1208;
   }

   @NotNull
   public final List m_h_R1() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/dl.a J
      // 03: ldc2_w 37238295875235
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 3
      // 0c: aload 0
      // 0d: getfield me/rerere/matrix/_/dl.fd_0_1209 Ljava/util/List;
      // 10: iload 3
      // 11: ifne 2d
      // 14: invokeinterface java/util/List.isEmpty ()Z 1
      // 19: ifeq 30
      // 1c: goto 23
      // 1f: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 22: athrow
      // 23: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
      // 26: goto 2d
      // 29: invokestatic me/rerere/matrix/_/dl.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2c: athrow
      // 2d: goto 41
      // 30: new java/util/ArrayList
      // 33: dup
      // 34: aload 0
      // 35: getfield me/rerere/matrix/_/dl.fd_0_1209 Ljava/util/List;
      // 38: checkcast java/util/Collection
      // 3b: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 3e: checkcast java/util/List
      // 41: areturn
      // try (6 -> 12): 13 java/lang/IllegalStateException
      // try (10 -> 16): 17 java/lang/IllegalStateException
   }

   public dl(@NotNull mk var1) {
      this.fd_4_1210 = var1;
      this.fd_0_1209 = new ArrayList();
      this.fd_6_1208 = new ArrayList();
   }

   public static void m_6_2616(String var0) {
      fd_2_1211 = var0;
   }

   public static String m_6_2617() {
      return fd_2_1211;
   }

   static {
      long var16 = a ^ 30221929445427L;
      m_6_2616("lkxuic");
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var20 = var18.doFinal("H³9\u0001tXÊ1;¾ èÄ,°R4ñ\u000f×\u0081¢÷5".getBytes("ISO-8859-1"));
      String var26 = a(var20).intern();
      int var10001 = -1;
      b = var26;
      e = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[2];
      int var8 = 0;
      String var9 = "æÕ\u008bg\u001eÑ«\u009e\u001bÌÖ\u0093ú$Â\u007f";
      int var10 = "æÕ\u008bg\u001eÑ«\u009e\u001bÌÖ\u0093ú$Â\u007f".length();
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
         byte var31 = -1;
         var11[var10001] = var10004;
      } while (var7 < var10);

      c = var11;
      d = new Integer[2];
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7953910165293160053L;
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
      long var29 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var25 = -1;
      f = var29;
   }

   private static IllegalStateException a(IllegalStateException var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7456;
      if (d[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/dl", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         d[var3] = var15;
      }

      return d[var3];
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
         throw new RuntimeException("me/rerere/matrix/_/dl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
