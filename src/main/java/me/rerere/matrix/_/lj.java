package me.rerere.matrix._;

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
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class lj {
   private boolean fd_5_1490;
   private double fd_1_1491;
   @NotNull
   private final mk fd_9_1492;
   private float fd_4_1493;
   private boolean fd_3_1494;
   private double fd_0_1495;
   private float fd_6_1496;
   private double fd_8_1497;
   private boolean fd_2_1498;
   private static boolean fd_7_1499;
   private static final long a = aq.a(4579793483702660924L, -9143830623868141831L, MethodHandles.lookup().lookupClass()).a(135214660851202L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   public lj(@NotNull mk var1) {
      this.fd_9_1492 = var1;
   }

   public final boolean m_0_3068(Object[] var1) {
      return this.fd_3_1494;
   }

   public final void h(boolean var1) {
      this.fd_3_1494 = var1;
   }

   public final boolean h(@NotNull PacketReceiveEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/lj.a J
      // 003: ldc2_w 9544068999082
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 17044662208169
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: bipush 0
      // 012: istore 7
      // 014: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 017: aload 1
      // 018: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 01b: astore 8
      // 01d: istore 6
      // 01f: aload 8
      // 021: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 024: iload 6
      // 026: ifne 03f
      // 029: if_acmpeq 042
      // 02c: goto 033
      // 02f: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 032: athrow
      // 033: aload 8
      // 035: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION_AND_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 038: goto 03f
      // 03b: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03e: athrow
      // 03f: if_acmpne 04a
      // 042: bipush 1
      // 043: goto 04b
      // 046: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 049: athrow
      // 04a: bipush 0
      // 04b: istore 9
      // 04d: aload 8
      // 04f: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 052: iload 6
      // 054: ifne 06d
      // 057: if_acmpeq 070
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 060: athrow
      // 061: aload 8
      // 063: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION_AND_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 066: goto 06d
      // 069: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06c: athrow
      // 06d: if_acmpne 078
      // 070: bipush 1
      // 071: goto 079
      // 074: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 077: athrow
      // 078: bipush 0
      // 079: istore 10
      // 07b: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 07e: dup
      // 07f: aload 1
      // 080: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 083: astore 11
      // 085: iload 9
      // 087: ifeq 099
      // 08a: aload 11
      // 08c: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getLocation ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/world/Location;
      // 08f: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/world/Location.getX ()D
      // 092: goto 09d
      // 095: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 098: athrow
      // 099: aload 0
      // 09a: getfield me/rerere/matrix/_/lj.fd_0_1495 D
      // 09d: dstore 12
      // 09f: iload 9
      // 0a1: ifeq 0b3
      // 0a4: aload 11
      // 0a6: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getLocation ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/world/Location;
      // 0a9: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/world/Location.getY ()D
      // 0ac: goto 0b7
      // 0af: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: getfield me/rerere/matrix/_/lj.fd_1_1491 D
      // 0b7: dstore 14
      // 0b9: iload 9
      // 0bb: ifeq 0cd
      // 0be: aload 11
      // 0c0: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getLocation ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/world/Location;
      // 0c3: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/world/Location.getZ ()D
      // 0c6: goto 0d1
      // 0c9: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: getfield me/rerere/matrix/_/lj.fd_8_1497 D
      // 0d1: dstore 16
      // 0d3: iload 10
      // 0d5: ifeq 0e4
      // 0d8: aload 11
      // 0da: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getYaw ()F
      // 0dd: goto 0e8
      // 0e0: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e3: athrow
      // 0e4: aload 0
      // 0e5: getfield me/rerere/matrix/_/lj.fd_6_1496 F
      // 0e8: fstore 18
      // 0ea: iload 10
      // 0ec: ifeq 0fb
      // 0ef: aload 11
      // 0f1: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getPitch ()F
      // 0f4: goto 0ff
      // 0f7: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: getfield me/rerere/matrix/_/lj.fd_4_1493 F
      // 0ff: fstore 19
      // 101: aload 11
      // 103: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.isOnGround ()Z
      // 106: istore 20
      // 108: aload 0
      // 109: getfield me/rerere/matrix/_/lj.fd_2_1498 Z
      // 10c: iload 6
      // 10e: ifne 178
      // 111: ifne 171
      // 114: goto 11b
      // 117: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 11a: athrow
      // 11b: iload 9
      // 11d: iload 6
      // 11f: ifne 170
      // 122: goto 129
      // 125: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 128: athrow
      // 129: ifeq 16f
      // 12c: goto 133
      // 12f: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 132: athrow
      // 133: aload 0
      // 134: sipush 30747
      // 137: ldc2_w 8201000044309563836
      // 13a: lload 2
      // 13b: lxor
      // 13c: invokedynamic i (IJ)I bsm=me/rerere/matrix/_/lj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: putfield me/rerere/matrix/_/lj.fd_2_1498 Z
      // 144: aload 0
      // 145: dload 12
      // 147: putfield me/rerere/matrix/_/lj.fd_0_1495 D
      // 14a: aload 0
      // 14b: dload 14
      // 14d: putfield me/rerere/matrix/_/lj.fd_1_1491 D
      // 150: aload 0
      // 151: dload 16
      // 153: putfield me/rerere/matrix/_/lj.fd_8_1497 D
      // 156: aload 0
      // 157: fload 18
      // 159: putfield me/rerere/matrix/_/lj.fd_6_1496 F
      // 15c: aload 0
      // 15d: fload 19
      // 15f: putfield me/rerere/matrix/_/lj.fd_4_1493 F
      // 162: aload 0
      // 163: iload 20
      // 165: putfield me/rerere/matrix/_/lj.fd_5_1490 Z
      // 168: goto 16f
      // 16b: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 16e: athrow
      // 16f: bipush 0
      // 170: ireturn
      // 171: aload 0
      // 172: getfield me/rerere/matrix/_/lj.fd_0_1495 D
      // 175: dload 12
      // 177: dcmpg
      // 178: iload 6
      // 17a: ifne 188
      // 17d: ifne 18b
      // 180: goto 187
      // 183: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 186: athrow
      // 187: bipush 1
      // 188: goto 18c
      // 18b: bipush 0
      // 18c: ifeq 23f
      // 18f: aload 0
      // 190: getfield me/rerere/matrix/_/lj.fd_1_1491 D
      // 193: dload 14
      // 195: dcmpg
      // 196: iload 6
      // 198: ifne 1ad
      // 19b: goto 1a2
      // 19e: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a1: athrow
      // 1a2: ifne 1b0
      // 1a5: goto 1ac
      // 1a8: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1ab: athrow
      // 1ac: bipush 1
      // 1ad: goto 1b1
      // 1b0: bipush 0
      // 1b1: ifeq 23f
      // 1b4: aload 0
      // 1b5: getfield me/rerere/matrix/_/lj.fd_8_1497 D
      // 1b8: dload 16
      // 1ba: dcmpg
      // 1bb: iload 6
      // 1bd: ifne 1d2
      // 1c0: goto 1c7
      // 1c3: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1c6: athrow
      // 1c7: ifne 1d5
      // 1ca: goto 1d1
      // 1cd: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d0: athrow
      // 1d1: bipush 1
      // 1d2: goto 1d6
      // 1d5: bipush 0
      // 1d6: ifeq 23f
      // 1d9: aload 0
      // 1da: getfield me/rerere/matrix/_/lj.fd_6_1496 F
      // 1dd: fload 18
      // 1df: fcmpg
      // 1e0: iload 6
      // 1e2: ifne 1f7
      // 1e5: goto 1ec
      // 1e8: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1eb: athrow
      // 1ec: ifne 1fa
      // 1ef: goto 1f6
      // 1f2: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f5: athrow
      // 1f6: bipush 1
      // 1f7: goto 1fb
      // 1fa: bipush 0
      // 1fb: ifeq 23f
      // 1fe: aload 0
      // 1ff: getfield me/rerere/matrix/_/lj.fd_4_1493 F
      // 202: fload 19
      // 204: fcmpg
      // 205: iload 6
      // 207: ifne 21c
      // 20a: goto 211
      // 20d: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 210: athrow
      // 211: ifne 21f
      // 214: goto 21b
      // 217: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 21a: athrow
      // 21b: bipush 1
      // 21c: goto 220
      // 21f: bipush 0
      // 220: ifeq 23f
      // 223: aload 0
      // 224: getfield me/rerere/matrix/_/lj.fd_5_1490 Z
      // 227: iload 6
      // 229: ifne 247
      // 22c: goto 233
      // 22f: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 232: athrow
      // 233: iload 20
      // 235: if_icmpeq 24a
      // 238: goto 23f
      // 23b: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23e: athrow
      // 23f: bipush 1
      // 240: goto 247
      // 243: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 246: athrow
      // 247: goto 24b
      // 24a: bipush 0
      // 24b: istore 21
      // 24d: aload 0
      // 24e: getfield me/rerere/matrix/_/lj.fd_0_1495 D
      // 251: dload 12
      // 253: dcmpg
      // 254: iload 6
      // 256: ifne 264
      // 259: ifne 267
      // 25c: goto 263
      // 25f: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 262: athrow
      // 263: bipush 1
      // 264: goto 268
      // 267: bipush 0
      // 268: ifeq 2d1
      // 26b: aload 0
      // 26c: getfield me/rerere/matrix/_/lj.fd_1_1491 D
      // 26f: dload 14
      // 271: dcmpg
      // 272: iload 6
      // 274: ifne 289
      // 277: goto 27e
      // 27a: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 27d: athrow
      // 27e: ifne 28c
      // 281: goto 288
      // 284: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 287: athrow
      // 288: bipush 1
      // 289: goto 28d
      // 28c: bipush 0
      // 28d: ifeq 2d1
      // 290: aload 0
      // 291: getfield me/rerere/matrix/_/lj.fd_8_1497 D
      // 294: dload 16
      // 296: dcmpg
      // 297: iload 6
      // 299: ifne 2ae
      // 29c: goto 2a3
      // 29f: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2a2: athrow
      // 2a3: ifne 2b1
      // 2a6: goto 2ad
      // 2a9: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2ac: athrow
      // 2ad: bipush 1
      // 2ae: goto 2b2
      // 2b1: bipush 0
      // 2b2: ifeq 2d1
      // 2b5: aload 0
      // 2b6: getfield me/rerere/matrix/_/lj.fd_5_1490 Z
      // 2b9: iload 6
      // 2bb: ifne 2d9
      // 2be: goto 2c5
      // 2c1: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2c4: athrow
      // 2c5: iload 20
      // 2c7: if_icmpeq 2dc
      // 2ca: goto 2d1
      // 2cd: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2d0: athrow
      // 2d1: bipush 1
      // 2d2: goto 2d9
      // 2d5: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2d8: athrow
      // 2d9: goto 2dd
      // 2dc: bipush 0
      // 2dd: istore 22
      // 2df: iload 22
      // 2e1: iload 6
      // 2e3: ifne 3d7
      // 2e6: ifne 3d5
      // 2e9: goto 2f0
      // 2ec: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2ef: athrow
      // 2f0: aload 8
      // 2f2: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION_AND_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 2f5: if_acmpne 3d5
      // 2f8: goto 2ff
      // 2fb: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2fe: athrow
      // 2ff: aload 0
      // 300: getfield me/rerere/matrix/_/lj.fd_9_1492 Lme/rerere/matrix/_/mk;
      // 303: invokevirtual me/rerere/matrix/_/mk.m_h_R17 ()Lme/rerere/matrix/_/n;
      // 306: getstatic me/rerere/matrix/_/n.depth Lme/rerere/matrix/_/n;
      // 309: checkcast java/lang/Enum
      // 30c: invokevirtual me/rerere/matrix/_/n.compareTo (Ljava/lang/Enum;)I
      // 30f: iload 6
      // 311: ifne 3d7
      // 314: goto 31b
      // 317: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 31a: athrow
      // 31b: iflt 3d5
      // 31e: goto 325
      // 321: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 324: athrow
      // 325: aload 0
      // 326: getfield me/rerere/matrix/_/lj.fd_9_1492 Lme/rerere/matrix/_/mk;
      // 329: invokevirtual me/rerere/matrix/_/mk.m_h_R5 ()Lme/rerere/matrix/_/py;
      // 32c: ldc me/rerere/matrix/_/wh
      // 32e: lload 4
      // 330: bipush 2
      // 331: anewarray 4
      // 334: dup_x2
      // 335: dup_x2
      // 336: pop
      // 337: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33a: bipush 1
      // 33b: swap
      // 33c: aastore
      // 33d: dup_x1
      // 33e: swap
      // 33f: bipush 0
      // 340: swap
      // 341: aastore
      // 342: invokevirtual me/rerere/matrix/_/py.m_6_R2 ([Ljava/lang/Object;)Lme/rerere/matrix/_/kf;
      // 345: checkcast me/rerere/matrix/_/wh
      // 348: dup
      // 349: ifnull 37b
      // 34c: goto 353
      // 34f: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 352: athrow
      // 353: astore 23
      // 355: aload 23
      // 357: astore 24
      // 359: bipush 0
      // 35a: istore 25
      // 35c: new me/rerere/matrix/_/uo
      // 35f: dup
      // 360: dload 12
      // 362: dload 14
      // 364: dload 16
      // 366: invokespecial me/rerere/matrix/_/uo.<init> (DDD)V
      // 369: astore 26
      // 36b: aload 24
      // 36d: invokevirtual me/rerere/matrix/_/wh.o ()V
      // 370: aload 24
      // 372: aload 26
      // 374: invokevirtual me/rerere/matrix/_/wh.h (Lme/rerere/matrix/_/uo;)V
      // 377: nop
      // 378: goto 37d
      // 37b: pop
      // 37c: nop
      // 37d: aload 0
      // 37e: getfield me/rerere/matrix/_/lj.fd_9_1492 Lme/rerere/matrix/_/mk;
      // 381: invokevirtual me/rerere/matrix/_/mk.m_h_R5 ()Lme/rerere/matrix/_/py;
      // 384: ldc me/rerere/matrix/_/ql
      // 386: lload 4
      // 388: bipush 2
      // 389: anewarray 4
      // 38c: dup_x2
      // 38d: dup_x2
      // 38e: pop
      // 38f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 392: bipush 1
      // 393: swap
      // 394: aastore
      // 395: dup_x1
      // 396: swap
      // 397: bipush 0
      // 398: swap
      // 399: aastore
      // 39a: invokevirtual me/rerere/matrix/_/py.m_6_R2 ([Ljava/lang/Object;)Lme/rerere/matrix/_/kf;
      // 39d: checkcast me/rerere/matrix/_/ql
      // 3a0: dup
      // 3a1: ifnull 3d0
      // 3a4: astore 23
      // 3a6: aload 23
      // 3a8: astore 24
      // 3aa: bipush 0
      // 3ab: istore 25
      // 3ad: new me/rerere/matrix/_/uo
      // 3b0: dup
      // 3b1: dload 12
      // 3b3: dload 14
      // 3b5: dload 16
      // 3b7: invokespecial me/rerere/matrix/_/uo.<init> (DDD)V
      // 3ba: astore 26
      // 3bc: aload 24
      // 3be: aload 26
      // 3c0: bipush 1
      // 3c1: anewarray 4
      // 3c4: dup_x1
      // 3c5: swap
      // 3c6: bipush 0
      // 3c7: swap
      // 3c8: aastore
      // 3c9: invokevirtual me/rerere/matrix/_/ql.m_4_R0 ([Ljava/lang/Object;)V
      // 3cc: nop
      // 3cd: goto 3d2
      // 3d0: pop
      // 3d1: nop
      // 3d2: bipush 1
      // 3d3: istore 7
      // 3d5: iload 22
      // 3d7: iload 6
      // 3d9: ifne 481
      // 3dc: ifne 45b
      // 3df: goto 3e6
      // 3e2: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3e5: athrow
      // 3e6: aload 0
      // 3e7: getfield me/rerere/matrix/_/lj.fd_9_1492 Lme/rerere/matrix/_/mk;
      // 3ea: invokevirtual me/rerere/matrix/_/mk.m_h_R17 ()Lme/rerere/matrix/_/n;
      // 3ed: getstatic me/rerere/matrix/_/n.depth Lme/rerere/matrix/_/n;
      // 3f0: checkcast java/lang/Enum
      // 3f3: invokevirtual me/rerere/matrix/_/n.compareTo (Ljava/lang/Enum;)I
      // 3f6: iload 6
      // 3f8: ifne 481
      // 3fb: goto 402
      // 3fe: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 401: athrow
      // 402: iflt 45b
      // 405: goto 40c
      // 408: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 40b: athrow
      // 40c: aload 0
      // 40d: getfield me/rerere/matrix/_/lj.fd_9_1492 Lme/rerere/matrix/_/mk;
      // 410: bipush 0
      // 411: anewarray 4
      // 414: invokevirtual me/rerere/matrix/_/mk.m_6_R4 ([Ljava/lang/Object;)Z
      // 417: iload 6
      // 419: ifne 481
      // 41c: goto 423
      // 41f: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 422: athrow
      // 423: ifeq 45b
      // 426: goto 42d
      // 429: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 42c: athrow
      // 42d: aload 0
      // 42e: iload 6
      // 430: ifne 44b
      // 433: goto 43a
      // 436: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 439: athrow
      // 43a: getfield me/rerere/matrix/_/lj.fd_3_1494 Z
      // 43d: ifeq 44a
      // 440: goto 447
      // 443: invokestatic me/rerere/matrix/_/lj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 446: athrow
      // 447: bipush 1
      // 448: istore 7
      // 44a: aload 0
      // 44b: sipush 24842
      // 44e: ldc2_w 7814543486643654828
      // 451: lload 2
      // 452: lxor
      // 453: invokedynamic i (IJ)I bsm=me/rerere/matrix/_/lj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 458: putfield me/rerere/matrix/_/lj.fd_3_1494 Z
      // 45b: aload 0
      // 45c: dload 12
      // 45e: putfield me/rerere/matrix/_/lj.fd_0_1495 D
      // 461: aload 0
      // 462: dload 14
      // 464: putfield me/rerere/matrix/_/lj.fd_1_1491 D
      // 467: aload 0
      // 468: dload 16
      // 46a: putfield me/rerere/matrix/_/lj.fd_8_1497 D
      // 46d: aload 0
      // 46e: fload 18
      // 470: putfield me/rerere/matrix/_/lj.fd_6_1496 F
      // 473: aload 0
      // 474: fload 19
      // 476: putfield me/rerere/matrix/_/lj.fd_4_1493 F
      // 479: aload 0
      // 47a: iload 20
      // 47c: putfield me/rerere/matrix/_/lj.fd_5_1490 Z
      // 47f: iload 7
      // 481: ireturn
      // try (17 -> 22): 23 me/rerere/matrix/_/ls
      // try (21 -> 27): 28 me/rerere/matrix/_/ls
      // try (30 -> 33): 33 me/rerere/matrix/_/ls
      // try (37 -> 42): 43 me/rerere/matrix/_/ls
      // try (41 -> 47): 48 me/rerere/matrix/_/ls
      // try (50 -> 53): 53 me/rerere/matrix/_/ls
      // try (62 -> 68): 68 me/rerere/matrix/_/ls
      // try (73 -> 79): 79 me/rerere/matrix/_/ls
      // try (84 -> 90): 90 me/rerere/matrix/_/ls
      // try (95 -> 100): 100 me/rerere/matrix/_/ls
      // try (105 -> 110): 110 me/rerere/matrix/_/ls
      // try (118 -> 123): 124 me/rerere/matrix/_/ls
      // try (122 -> 129): 130 me/rerere/matrix/_/ls
      // try (126 -> 133): 134 me/rerere/matrix/_/ls
      // try (132 -> 161): 162 me/rerere/matrix/_/ls
      // try (170 -> 173): 174 me/rerere/matrix/_/ls
      // try (179 -> 186): 187 me/rerere/matrix/_/ls
      // try (180 -> 190): 191 me/rerere/matrix/_/ls
      // try (196 -> 203): 204 me/rerere/matrix/_/ls
      // try (197 -> 207): 208 me/rerere/matrix/_/ls
      // try (213 -> 220): 221 me/rerere/matrix/_/ls
      // try (214 -> 224): 225 me/rerere/matrix/_/ls
      // try (230 -> 237): 238 me/rerere/matrix/_/ls
      // try (231 -> 241): 242 me/rerere/matrix/_/ls
      // try (247 -> 252): 253 me/rerere/matrix/_/ls
      // try (248 -> 257): 258 me/rerere/matrix/_/ls
      // try (255 -> 261): 262 me/rerere/matrix/_/ls
      // try (267 -> 274): 275 me/rerere/matrix/_/ls
      // try (280 -> 287): 288 me/rerere/matrix/_/ls
      // try (281 -> 291): 292 me/rerere/matrix/_/ls
      // try (297 -> 304): 305 me/rerere/matrix/_/ls
      // try (298 -> 308): 309 me/rerere/matrix/_/ls
      // try (314 -> 319): 320 me/rerere/matrix/_/ls
      // try (315 -> 324): 325 me/rerere/matrix/_/ls
      // try (322 -> 328): 329 me/rerere/matrix/_/ls
      // try (334 -> 338): 339 me/rerere/matrix/_/ls
      // try (337 -> 344): 345 me/rerere/matrix/_/ls
      // try (341 -> 355): 356 me/rerere/matrix/_/ls
      // try (347 -> 359): 360 me/rerere/matrix/_/ls
      // try (358 -> 385): 386 me/rerere/matrix/_/ls
      // try (461 -> 464): 465 me/rerere/matrix/_/ls
      // try (463 -> 475): 476 me/rerere/matrix/_/ls
      // try (467 -> 479): 480 me/rerere/matrix/_/ls
      // try (478 -> 489): 490 me/rerere/matrix/_/ls
      // try (482 -> 493): 494 me/rerere/matrix/_/ls
      // try (492 -> 499): 500 me/rerere/matrix/_/ls
      // try (496 -> 504): 505 me/rerere/matrix/_/ls
   }

   public static void m_6_3069(boolean var0) {
      fd_7_1499 = var0;
   }

   public static boolean m_6_3070() {
      return fd_7_1499;
   }

   public static boolean m_2_3071() {
      boolean var0 = m_6_3070();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 40473140681647L;
      m_6_3069(false);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = ">Á\u0015¥\u001eïv_ml\u0005X¬\u001b\u008em";
      int var7 = ">Á\u0015¥\u001eïv_ml\u0005X¬\u001b\u008em".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new Integer[2];
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16275;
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
            throw new RuntimeException("me/rerere/matrix/_/lj", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/lj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
