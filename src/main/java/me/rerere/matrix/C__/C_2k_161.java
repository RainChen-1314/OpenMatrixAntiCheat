package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jn;
import me.rerere.matrix._.la;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix._.ub;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.EntityPositionData;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.data.EntityDataTypes;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityTypes;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.item.ItemStack;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.Equipment;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.EquipmentSlot;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.GameMode;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.UserProfile;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.util.Vector3d;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerDestroyEntities;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityAnimation;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityEquipment;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityPositionSync;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityTeleport;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoRemove;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnEntity;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnPlayer;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityAnimation.EntityAnimationType;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.PlayerData;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate.Action;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate.PlayerInfo;
import me.rerere.matrix.thirdparty.net.kyori.adventure.text.Component;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.Vector;

public class C_2k_161 {
   private final int fd_0_545;
   private Location fd_6_546;
   private final UUID fd_1_547;
   public boolean fd_6C_548;
   private float fd_2_549;
   private int fd_8_550;
   private final ArrayList fd_3_551;
   private final List fd_7_552;
   private long fd_5_553;
   private final String fd_6x_554;
   private final Player fd_9_555;
   private int fd_4_556;
   private final Map fd_6y_557;
   public boolean fd_6g_558;
   private static String fd_6i_559;
   private static final long a = aq.a(4029488456429628535L, -8896693987088503875L, MethodHandles.lookup().lookupClass()).a(18358380848388L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long[] h;
   private static final Long[] i;
   private static final Map j;

   public void m_8_1453(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic me/rerere/matrix/C__/C_2k_161.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 95896051886479
      // 022: lxor
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w 84242811433038
      // 029: lxor
      // 02a: dup2
      // 02b: bipush 8
      // 02d: lushr
      // 02e: lstore 7
      // 030: dup2
      // 031: bipush 56
      // 033: lshl
      // 034: bipush 56
      // 036: lushr
      // 037: l2i
      // 038: istore 9
      // 03a: pop2
      // 03b: pop2
      // 03c: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 03f: istore 10
      // 041: fload 4
      // 043: fconst_0
      // 044: fcmpg
      // 045: iload 10
      // 047: ifne 05e
      // 04a: ifgt 057
      // 04d: goto 054
      // 050: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 053: athrow
      // 054: fconst_1
      // 055: fstore 4
      // 057: aload 0
      // 058: getfield me/rerere/matrix/C__/C_2k_161.fd_2_549 F
      // 05b: fload 4
      // 05d: fcmpl
      // 05e: iload 10
      // 060: lload 2
      // 061: lconst_0
      // 062: lcmp
      // 063: ifle 099
      // 066: ifne 097
      // 069: ifle 08b
      // 06c: goto 073
      // 06f: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 072: athrow
      // 073: aload 0
      // 074: sipush 17646
      // 077: ldc2_w 7552320840085638175
      // 07a: lload 2
      // 07b: lxor
      // 07c: invokedynamic f (IJ)I bsm=me/rerere/matrix/C__/C_2k_161.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: putfield me/rerere/matrix/C__/C_2k_161.fd_8_550 I
      // 084: goto 08b
      // 087: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08a: athrow
      // 08b: aload 0
      // 08c: fload 4
      // 08e: putfield me/rerere/matrix/C__/C_2k_161.fd_2_549 F
      // 091: getstatic me/rerere/matrix/_/w.width Lme/rerere/matrix/_/w;
      // 094: invokestatic me/rerere/matrix/_/w.x (Lme/rerere/matrix/_/w;)Z
      // 097: iload 10
      // 099: lload 2
      // 09a: lconst_0
      // 09b: lcmp
      // 09c: ifle 0f3
      // 09f: ifne 0eb
      // 0a2: ifeq 0de
      // 0a5: goto 0ac
      // 0a8: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: lload 7
      // 0af: sipush 28859
      // 0b2: ldc2_w 4120669779385202757
      // 0b5: lload 2
      // 0b6: lxor
      // 0b7: invokedynamic f (IJ)I bsm=me/rerere/matrix/C__/C_2k_161.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: aload 0
      // 0bd: getfield me/rerere/matrix/C__/C_2k_161.fd_2_549 F
      // 0c0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c3: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataTypes.FLOAT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;
      // 0c6: iload 9
      // 0c8: i2b
      // 0c9: invokevirtual me/rerere/matrix/C__/C_2k_161.m_6_1480 (JILjava/lang/Object;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;B)V
      // 0cc: lload 2
      // 0cd: lconst_0
      // 0ce: lcmp
      // 0cf: ifle 1b4
      // 0d2: iload 10
      // 0d4: ifeq 1a1
      // 0d7: goto 0de
      // 0da: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0dd: athrow
      // 0de: getstatic me/rerere/matrix/_/w.salt Lme/rerere/matrix/_/w;
      // 0e1: invokestatic me/rerere/matrix/_/w.x (Lme/rerere/matrix/_/w;)Z
      // 0e4: goto 0eb
      // 0e7: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ea: athrow
      // 0eb: lload 2
      // 0ec: lconst_0
      // 0ed: lcmp
      // 0ee: ifle 13f
      // 0f1: iload 10
      // 0f3: ifne 13f
      // 0f6: ifeq 132
      // 0f9: goto 100
      // 0fc: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ff: athrow
      // 100: aload 0
      // 101: lload 7
      // 103: sipush 31353
      // 106: ldc2_w 5467338955214107276
      // 109: lload 2
      // 10a: lxor
      // 10b: invokedynamic f (IJ)I bsm=me/rerere/matrix/C__/C_2k_161.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 0
      // 111: getfield me/rerere/matrix/C__/C_2k_161.fd_2_549 F
      // 114: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 117: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataTypes.FLOAT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;
      // 11a: iload 9
      // 11c: i2b
      // 11d: invokevirtual me/rerere/matrix/C__/C_2k_161.m_6_1480 (JILjava/lang/Object;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;B)V
      // 120: lload 2
      // 121: lconst_0
      // 122: lcmp
      // 123: ifle 1b4
      // 126: iload 10
      // 128: ifeq 1a1
      // 12b: goto 132
      // 12e: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 131: athrow
      // 132: getstatic me/rerere/matrix/_/w.pitch Lme/rerere/matrix/_/w;
      // 135: invokestatic me/rerere/matrix/_/w.x (Lme/rerere/matrix/_/w;)Z
      // 138: goto 13f
      // 13b: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13e: athrow
      // 13f: lload 2
      // 140: lconst_0
      // 141: lcmp
      // 142: iflt 170
      // 145: ifeq 17a
      // 148: aload 0
      // 149: lload 7
      // 14b: sipush 7602
      // 14e: ldc2_w 8567428941795611973
      // 151: lload 2
      // 152: lxor
      // 153: invokedynamic f (IJ)I bsm=me/rerere/matrix/C__/C_2k_161.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: aload 0
      // 159: getfield me/rerere/matrix/C__/C_2k_161.fd_2_549 F
      // 15c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 15f: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataTypes.FLOAT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;
      // 162: iload 9
      // 164: i2b
      // 165: invokevirtual me/rerere/matrix/C__/C_2k_161.m_6_1480 (JILjava/lang/Object;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;B)V
      // 168: lload 2
      // 169: lconst_0
      // 16a: lcmp
      // 16b: ifle 1b4
      // 16e: iload 10
      // 170: ifeq 1a1
      // 173: goto 17a
      // 176: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 179: athrow
      // 17a: aload 0
      // 17b: lload 7
      // 17d: sipush 21546
      // 180: ldc2_w 2718041682208005330
      // 183: lload 2
      // 184: lxor
      // 185: invokedynamic f (IJ)I bsm=me/rerere/matrix/C__/C_2k_161.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: aload 0
      // 18b: getfield me/rerere/matrix/C__/C_2k_161.fd_2_549 F
      // 18e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 191: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataTypes.FLOAT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;
      // 194: iload 9
      // 196: i2b
      // 197: invokevirtual me/rerere/matrix/C__/C_2k_161.m_6_1480 (JILjava/lang/Object;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;B)V
      // 19a: goto 1a1
      // 19d: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a0: athrow
      // 1a1: aload 0
      // 1a2: lload 5
      // 1a4: bipush 1
      // 1a5: anewarray 4
      // 1a8: dup_x2
      // 1a9: dup_x2
      // 1aa: pop
      // 1ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ae: bipush 0
      // 1af: swap
      // 1b0: aastore
      // 1b1: invokevirtual me/rerere/matrix/C__/C_2k_161.m_4_1478 ([Ljava/lang/Object;)V
      // 1b4: return
      // try (41 -> 47): 48 me/rerere/matrix/_/ls
      // try (56 -> 63): 64 me/rerere/matrix/_/ls
      // try (62 -> 73): 74 me/rerere/matrix/_/ls
      // try (81 -> 88): 89 me/rerere/matrix/_/ls
      // try (87 -> 111): 112 me/rerere/matrix/_/ls
      // try (91 -> 116): 117 me/rerere/matrix/_/ls
      // try (119 -> 126): 127 me/rerere/matrix/_/ls
      // try (125 -> 149): 150 me/rerere/matrix/_/ls
      // try (129 -> 154): 155 me/rerere/matrix/_/ls
      // try (157 -> 182): 183 me/rerere/matrix/_/ls
      // try (162 -> 199): 200 me/rerere/matrix/_/ls
   }

   public void m_6_1456(@NotNull PotionEffect param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_2k_161.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: lload 2
      // 07: dup2
      // 08: ldc2_w 27257483564247
      // 0b: lxor
      // 0c: dup2
      // 0d: bipush 8
      // 0f: lushr
      // 10: lstore 4
      // 12: dup2
      // 13: bipush 56
      // 15: lshl
      // 16: bipush 56
      // 18: lushr
      // 19: l2i
      // 1a: istore 6
      // 1c: pop2
      // 1d: pop2
      // 1e: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 21: istore 7
      // 23: aload 1
      // 24: invokevirtual org/bukkit/potion/PotionEffect.getType ()Lorg/bukkit/potion/PotionEffectType;
      // 27: getstatic org/bukkit/potion/PotionEffectType.INVISIBILITY Lorg/bukkit/potion/PotionEffectType;
      // 2a: iload 7
      // 2c: ifeq 4a
      // 2f: if_acmpne 43
      // 32: goto 39
      // 35: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38: athrow
      // 39: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionTypes.INVISIBILITY Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionType;
      // 3c: goto 5a
      // 3f: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 42: athrow
      // 43: aload 1
      // 44: invokevirtual org/bukkit/potion/PotionEffect.getType ()Lorg/bukkit/potion/PotionEffectType;
      // 47: getstatic org/bukkit/potion/PotionEffectType.SPEED Lorg/bukkit/potion/PotionEffectType;
      // 4a: if_acmpne 57
      // 4d: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionTypes.SPEED Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionType;
      // 50: goto 5a
      // 53: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 56: athrow
      // 57: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionTypes.INVISIBILITY Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionType;
      // 5a: astore 8
      // 5c: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityEffect
      // 5f: dup
      // 60: aload 0
      // 61: getfield me/rerere/matrix/C__/C_2k_161.fd_0_545 I
      // 64: aload 8
      // 66: aload 1
      // 67: invokevirtual org/bukkit/potion/PotionEffect.getAmplifier ()I
      // 6a: aload 1
      // 6b: invokevirtual org/bukkit/potion/PotionEffect.getDuration ()I
      // 6e: aload 1
      // 6f: invokevirtual org/bukkit/potion/PotionEffect.hasParticles ()Z
      // 72: ifeq 7d
      // 75: bipush 1
      // 76: goto 7e
      // 79: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7c: athrow
      // 7d: bipush 0
      // 7e: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityEffect.<init> (ILme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/potion/PotionType;IIB)V
      // 81: astore 9
      // 83: aload 0
      // 84: getfield me/rerere/matrix/C__/C_2k_161.fd_9_555 Lorg/bukkit/entity/Player;
      // 87: lload 4
      // 89: dup2_x1
      // 8a: pop2
      // 8b: iload 6
      // 8d: i2b
      // 8e: aload 9
      // 90: invokestatic me/rerere/matrix/_/la.m_2_3044 (JLorg/bukkit/entity/Player;BLme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper;)V
      // 93: return
      // try (23 -> 29): 30 me/rerere/matrix/_/ls
      // try (28 -> 34): 34 me/rerere/matrix/_/ls
      // try (39 -> 42): 42 me/rerere/matrix/_/ls
      // try (46 -> 60): 60 me/rerere/matrix/_/ls
   }

   public void m_6_1457(long var1, @NotNull EquipmentSlot var3, ItemStack var4) {
      var1 = a ^ var1;
      long var5 = (var1 ^ 34685249506065L) >>> 8;
      int var7 = (int)((var1 ^ 34685249506065L) << 56 >>> 56);
      WrapperPlayServerEntityEquipment var8 = new WrapperPlayServerEntityEquipment(this.fd_0_545, Arrays.asList(new Equipment(var3, var4)));
      la.m_2_3044(var5, this.fd_9_555, (byte)var7, var8);
   }

   public int m_2_R0(Object[] var1) {
      return this.fd_0_545;
   }

   public List m_6_R0(Object[] var1) {
      return this.fd_7_552;
   }

   public boolean m_6_R1(Object[] var1) {
      return this.fd_6g_558;
   }

   public void m_9_1476(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ 118183377577689L) >>> 8;
      int var6 = (int)((var2 ^ 118183377577689L) << 56 >>> 56);
      WrapperPlayServerEntityAnimation var7 = new WrapperPlayServerEntityAnimation(this.fd_0_545, EntityAnimationType.SWING_MAIN_ARM);
      la.m_2_3044(var4, this.fd_9_555, (byte)var6, var7);
   }

   public void m_5_1477(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 80555347821667L;
      long var6 = (var2 ^ 8416016830822L) >>> 8;
      int var8 = (int)((var2 ^ 8416016830822L) << 56 >>> 56);

      try {
         if (System.currentTimeMillis() - this.fd_5_553 < c(8565, 703723656237398384L ^ var2)) {
            return;
         }
      } catch (ls var10) {
         throw a(var10);
      }

      this.fd_5_553 = System.currentTimeMillis();
      float var10001 = this.fd_2_549 - 1.0F;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var10001;
      this.m_8_1453(var10004);
      WrapperPlayServerEntityAnimation var9 = new WrapperPlayServerEntityAnimation(this.fd_0_545, EntityAnimationType.HURT);
      la.m_2_3044(var6, this.fd_9_555, (byte)var8, var9);
   }

   public C_2k_161(Player var1, String var2, UUID var3, int var4, Location var5) {
      long var6 = a ^ 80340190397264L;
      super();
      this.fd_6C_548 = (boolean)b(9145, 956264771220395005L ^ var6);
      this.fd_6y_557 = new HashMap();
      this.fd_3_551 = new ArrayList();
      this.fd_7_552 = new ArrayList();
      this.fd_8_550 = b(24069, 8594699376633622094L ^ var6);
      this.fd_5_553 = c(6354, 5169105556226856622L ^ var6);
      this.fd_9_555 = var1;
      this.fd_6x_554 = var2;
      this.fd_1_547 = var3;
      this.fd_0_545 = var4;
      this.fd_6_546 = var5;
      this.fd_2_549 = 20.0F;
      this.fd_6g_558 = (boolean)b(24069, 8594699376633622094L ^ var6);
      this.fd_4_556 = b(17343, 3816804540782425085L ^ var6) + new Random().nextInt(b(7291, 7069290369452436530L ^ var6));
   }

   public void m_4_1478(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ 28397439712394L) >>> 8;
      int var6 = (int)((var2 ^ 28397439712394L) << 56 >>> 56);
      WrapperPlayServerEntityMetadata var7 = new WrapperPlayServerEntityMetadata(this.fd_0_545, this.fd_3_551);
      la.m_2_3044(var4, this.fd_9_555, (byte)var6, var7);
   }

   public ArrayList m_6_R2(Object[] var1) {
      return this.fd_3_551;
   }

   public void m_2_1479(long param1, byte param3, @NotNull Location param4, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: lload 1
      // 001: bipush 8
      // 003: lshl
      // 004: iload 3
      // 005: i2l
      // 006: bipush 56
      // 008: lshl
      // 009: bipush 56
      // 00b: lushr
      // 00c: lor
      // 00d: getstatic me/rerere/matrix/C__/C_2k_161.a J
      // 010: lxor
      // 011: lstore 6
      // 013: lload 6
      // 015: dup2
      // 016: ldc2_w 22709543775281
      // 019: lxor
      // 01a: lstore 8
      // 01c: dup2
      // 01d: ldc2_w 41852324594425
      // 020: lxor
      // 021: lstore 10
      // 023: dup2
      // 024: ldc2_w 20527904953010
      // 027: lxor
      // 028: lstore 12
      // 02a: dup2
      // 02b: ldc2_w 115400430131196
      // 02e: lxor
      // 02f: dup2
      // 030: bipush 8
      // 032: lushr
      // 033: lstore 14
      // 035: dup2
      // 036: bipush 56
      // 038: lshl
      // 039: bipush 56
      // 03b: lushr
      // 03c: l2i
      // 03d: istore 16
      // 03f: pop2
      // 040: pop2
      // 041: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 044: istore 17
      // 046: aload 0
      // 047: getfield me/rerere/matrix/C__/C_2k_161.fd_8_550 I
      // 04a: iload 17
      // 04c: ifeq 0ac
      // 04f: ifle 0a6
      // 052: goto 059
      // 055: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 058: athrow
      // 059: aload 0
      // 05a: dup
      // 05b: getfield me/rerere/matrix/C__/C_2k_161.fd_8_550 I
      // 05e: bipush 1
      // 05f: isub
      // 060: putfield me/rerere/matrix/C__/C_2k_161.fd_8_550 I
      // 063: aload 0
      // 064: getfield me/rerere/matrix/C__/C_2k_161.fd_8_550 I
      // 067: iload 3
      // 068: ifgt 0ac
      // 06b: iload 17
      // 06d: ifeq 0ac
      // 070: goto 077
      // 073: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 076: athrow
      // 077: ifgt 0a6
      // 07a: goto 081
      // 07d: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 080: athrow
      // 081: aload 0
      // 082: ldc_w 20.0
      // 085: lload 10
      // 087: bipush 2
      // 088: anewarray 4
      // 08b: dup_x2
      // 08c: dup_x2
      // 08d: pop
      // 08e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 091: bipush 1
      // 092: swap
      // 093: aastore
      // 094: dup_x1
      // 095: swap
      // 096: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 099: bipush 0
      // 09a: swap
      // 09b: aastore
      // 09c: invokevirtual me/rerere/matrix/C__/C_2k_161.m_8_1453 ([Ljava/lang/Object;)V
      // 09f: goto 0a6
      // 0a2: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a5: athrow
      // 0a6: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 0a9: invokestatic me/rerere/matrix/_/w.t (Lme/rerere/matrix/_/w;)Z
      // 0ac: ifeq 0b9
      // 0af: ldc2_w 8.0
      // 0b2: goto 0bc
      // 0b5: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b8: athrow
      // 0b9: ldc2_w 4.0
      // 0bc: dstore 18
      // 0be: aload 4
      // 0c0: invokevirtual org/bukkit/Location.getX ()D
      // 0c3: aload 0
      // 0c4: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 0c7: invokevirtual org/bukkit/Location.getX ()D
      // 0ca: dsub
      // 0cb: invokestatic java/lang/Math.abs (D)D
      // 0ce: aload 4
      // 0d0: invokevirtual org/bukkit/Location.getY ()D
      // 0d3: aload 0
      // 0d4: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 0d7: invokevirtual org/bukkit/Location.getY ()D
      // 0da: dsub
      // 0db: invokestatic java/lang/Math.abs (D)D
      // 0de: dadd
      // 0df: aload 4
      // 0e1: invokevirtual org/bukkit/Location.getZ ()D
      // 0e4: aload 0
      // 0e5: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 0e8: invokevirtual org/bukkit/Location.getZ ()D
      // 0eb: dsub
      // 0ec: invokestatic java/lang/Math.abs (D)D
      // 0ef: dadd
      // 0f0: dstore 20
      // 0f2: aload 4
      // 0f4: aload 0
      // 0f5: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 0f8: invokestatic me/rerere/matrix/_/qb.m_6_3308 (Lorg/bukkit/Location;Lorg/bukkit/Location;)D
      // 0fb: ldc2_w 0.62
      // 0fe: dcmpl
      // 0ff: iload 17
      // 101: lload 1
      // 102: lconst_0
      // 103: lcmp
      // 104: iflt 135
      // 107: ifeq 133
      // 10a: ifle 12e
      // 10d: goto 114
      // 110: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 113: athrow
      // 114: aload 0
      // 115: lload 8
      // 117: bipush 1
      // 118: anewarray 4
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121: bipush 0
      // 122: swap
      // 123: aastore
      // 124: invokevirtual me/rerere/matrix/C__/C_2k_161.m_5_1477 ([Ljava/lang/Object;)V
      // 127: goto 12e
      // 12a: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 12d: athrow
      // 12e: dload 20
      // 130: dload 18
      // 132: dcmpl
      // 133: iload 17
      // 135: iload 3
      // 136: ifgt 176
      // 139: ifeq 174
      // 13c: ifle 160
      // 13f: goto 146
      // 142: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 145: athrow
      // 146: aload 0
      // 147: aload 4
      // 149: iload 3
      // 14a: ifge 377
      // 14d: lload 12
      // 14f: iload 5
      // 151: invokevirtual me/rerere/matrix/C__/C_2k_161.m_6_1483 (Lorg/bukkit/Location;JZ)V
      // 154: iload 17
      // 156: ifne 371
      // 159: goto 160
      // 15c: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 15f: athrow
      // 160: aload 0
      // 161: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 164: invokevirtual org/bukkit/Location.getYaw ()F
      // 167: aload 4
      // 169: invokevirtual org/bukkit/Location.getYaw ()F
      // 16c: fcmpl
      // 16d: goto 174
      // 170: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 173: athrow
      // 174: iload 17
      // 176: ifeq 1a7
      // 179: ifne 1a6
      // 17c: goto 183
      // 17f: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 182: athrow
      // 183: aload 0
      // 184: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 187: invokevirtual org/bukkit/Location.getPitch ()F
      // 18a: aload 4
      // 18c: invokevirtual org/bukkit/Location.getPitch ()F
      // 18f: fcmpl
      // 190: iload 17
      // 192: ifeq 1a7
      // 195: goto 19c
      // 198: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 19b: athrow
      // 19c: ifeq 1aa
      // 19f: goto 1a6
      // 1a2: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a5: athrow
      // 1a6: bipush 1
      // 1a7: goto 1ab
      // 1aa: bipush 0
      // 1ab: istore 22
      // 1ad: aload 0
      // 1ae: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 1b1: invokevirtual org/bukkit/Location.getX ()D
      // 1b4: aload 4
      // 1b6: invokevirtual org/bukkit/Location.getX ()D
      // 1b9: dcmpl
      // 1ba: iload 17
      // 1bc: ifeq 210
      // 1bf: ifne 20f
      // 1c2: goto 1c9
      // 1c5: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1c8: athrow
      // 1c9: aload 0
      // 1ca: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 1cd: invokevirtual org/bukkit/Location.getY ()D
      // 1d0: aload 4
      // 1d2: invokevirtual org/bukkit/Location.getY ()D
      // 1d5: dcmpl
      // 1d6: iload 17
      // 1d8: ifeq 210
      // 1db: goto 1e2
      // 1de: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e1: athrow
      // 1e2: ifne 20f
      // 1e5: goto 1ec
      // 1e8: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1eb: athrow
      // 1ec: aload 0
      // 1ed: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 1f0: invokevirtual org/bukkit/Location.getZ ()D
      // 1f3: aload 4
      // 1f5: invokevirtual org/bukkit/Location.getZ ()D
      // 1f8: dcmpl
      // 1f9: iload 17
      // 1fb: ifeq 210
      // 1fe: goto 205
      // 201: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 204: athrow
      // 205: ifeq 213
      // 208: goto 20f
      // 20b: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 20e: athrow
      // 20f: bipush 1
      // 210: goto 214
      // 213: bipush 0
      // 214: istore 23
      // 216: iload 22
      // 218: iload 17
      // 21a: ifeq 229
      // 21d: ifne 22c
      // 220: goto 227
      // 223: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 226: athrow
      // 227: iload 23
      // 229: ifeq 371
      // 22c: aconst_null
      // 22d: astore 24
      // 22f: iload 23
      // 231: iload 17
      // 233: ifeq 242
      // 236: ifeq 27b
      // 239: goto 240
      // 23c: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23f: athrow
      // 240: iload 22
      // 242: ifne 27b
      // 245: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityRelativeMove
      // 248: dup
      // 249: aload 0
      // 24a: getfield me/rerere/matrix/C__/C_2k_161.fd_0_545 I
      // 24d: aload 4
      // 24f: invokevirtual org/bukkit/Location.getX ()D
      // 252: aload 0
      // 253: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 256: invokevirtual org/bukkit/Location.getX ()D
      // 259: dsub
      // 25a: aload 4
      // 25c: invokevirtual org/bukkit/Location.getY ()D
      // 25f: aload 0
      // 260: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 263: invokevirtual org/bukkit/Location.getY ()D
      // 266: dsub
      // 267: aload 4
      // 269: invokevirtual org/bukkit/Location.getZ ()D
      // 26c: aload 0
      // 26d: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 270: invokevirtual org/bukkit/Location.getZ ()D
      // 273: dsub
      // 274: iload 5
      // 276: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityRelativeMove.<init> (IDDDZ)V
      // 279: astore 24
      // 27b: iload 23
      // 27d: iload 17
      // 27f: ifeq 2ea
      // 282: ifeq 2e8
      // 285: goto 28c
      // 288: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 28b: athrow
      // 28c: iload 22
      // 28e: iload 17
      // 290: iload 3
      // 291: ifge 2ec
      // 294: ifeq 2ea
      // 297: goto 29e
      // 29a: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 29d: athrow
      // 29e: ifeq 2e8
      // 2a1: goto 2a8
      // 2a4: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2a7: athrow
      // 2a8: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityRelativeMoveAndRotation
      // 2ab: dup
      // 2ac: aload 0
      // 2ad: getfield me/rerere/matrix/C__/C_2k_161.fd_0_545 I
      // 2b0: aload 4
      // 2b2: invokevirtual org/bukkit/Location.getX ()D
      // 2b5: aload 0
      // 2b6: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 2b9: invokevirtual org/bukkit/Location.getX ()D
      // 2bc: dsub
      // 2bd: aload 4
      // 2bf: invokevirtual org/bukkit/Location.getY ()D
      // 2c2: aload 0
      // 2c3: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 2c6: invokevirtual org/bukkit/Location.getY ()D
      // 2c9: dsub
      // 2ca: aload 4
      // 2cc: invokevirtual org/bukkit/Location.getZ ()D
      // 2cf: aload 0
      // 2d0: getfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 2d3: invokevirtual org/bukkit/Location.getZ ()D
      // 2d6: dsub
      // 2d7: aload 4
      // 2d9: invokevirtual org/bukkit/Location.getYaw ()F
      // 2dc: aload 4
      // 2de: invokevirtual org/bukkit/Location.getPitch ()F
      // 2e1: iload 5
      // 2e3: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityRelativeMoveAndRotation.<init> (IDDDFFZ)V
      // 2e6: astore 24
      // 2e8: iload 23
      // 2ea: iload 17
      // 2ec: ifeq 34c
      // 2ef: ifne 32a
      // 2f2: goto 2f9
      // 2f5: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f8: athrow
      // 2f9: iload 22
      // 2fb: iload 17
      // 2fd: ifeq 34c
      // 300: goto 307
      // 303: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 306: athrow
      // 307: ifeq 32a
      // 30a: goto 311
      // 30d: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 310: athrow
      // 311: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityRotation
      // 314: dup
      // 315: aload 0
      // 316: getfield me/rerere/matrix/C__/C_2k_161.fd_0_545 I
      // 319: aload 4
      // 31b: invokevirtual org/bukkit/Location.getYaw ()F
      // 31e: aload 4
      // 320: invokevirtual org/bukkit/Location.getPitch ()F
      // 323: iload 5
      // 325: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityRotation.<init> (IFFZ)V
      // 328: astore 24
      // 32a: aload 0
      // 32b: getfield me/rerere/matrix/C__/C_2k_161.fd_9_555 Lorg/bukkit/entity/Player;
      // 32e: lload 14
      // 330: dup2_x1
      // 331: pop2
      // 332: iload 16
      // 334: i2b
      // 335: aload 24
      // 337: invokestatic me/rerere/matrix/_/la.m_2_3044 (JLorg/bukkit/entity/Player;BLme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper;)V
      // 33a: iload 17
      // 33c: iload 3
      // 33d: ifgt 345
      // 340: ifeq 37a
      // 343: iload 22
      // 345: goto 34c
      // 348: invokestatic me/rerere/matrix/C__/C_2k_161.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 34b: athrow
      // 34c: ifeq 371
      // 34f: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityHeadLook
      // 352: dup
      // 353: aload 0
      // 354: getfield me/rerere/matrix/C__/C_2k_161.fd_0_545 I
      // 357: aload 4
      // 359: invokevirtual org/bukkit/Location.getYaw ()F
      // 35c: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityHeadLook.<init> (IF)V
      // 35f: astore 25
      // 361: aload 0
      // 362: getfield me/rerere/matrix/C__/C_2k_161.fd_9_555 Lorg/bukkit/entity/Player;
      // 365: lload 14
      // 367: dup2_x1
      // 368: pop2
      // 369: iload 16
      // 36b: i2b
      // 36c: aload 25
      // 36e: invokestatic me/rerere/matrix/_/la.m_2_3044 (JLorg/bukkit/entity/Player;BLme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper;)V
      // 371: aload 0
      // 372: aload 4
      // 374: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 377: putfield me/rerere/matrix/C__/C_2k_161.fd_6_546 Lorg/bukkit/Location;
      // 37a: return
      // try (44 -> 49): 50 me/rerere/matrix/_/ls
      // try (48 -> 64): 65 me/rerere/matrix/_/ls
      // try (52 -> 68): 69 me/rerere/matrix/_/ls
      // try (67 -> 90): 91 me/rerere/matrix/_/ls
      // try (95 -> 98): 98 me/rerere/matrix/_/ls
      // try (126 -> 139): 140 me/rerere/matrix/_/ls
      // try (138 -> 154): 155 me/rerere/matrix/_/ls
      // try (160 -> 165): 166 me/rerere/matrix/_/ls
      // try (164 -> 177): 178 me/rerere/matrix/_/ls
      // try (168 -> 186): 187 me/rerere/matrix/_/ls
      // try (189 -> 192): 193 me/rerere/matrix/_/ls
      // try (191 -> 203): 204 me/rerere/matrix/_/ls
      // try (195 -> 207): 208 me/rerere/matrix/_/ls
      // try (214 -> 223): 224 me/rerere/matrix/_/ls
      // try (222 -> 234): 235 me/rerere/matrix/_/ls
      // try (226 -> 238): 239 me/rerere/matrix/_/ls
      // try (237 -> 249): 250 me/rerere/matrix/_/ls
      // try (241 -> 253): 254 me/rerere/matrix/_/ls
      // try (260 -> 264): 265 me/rerere/matrix/_/ls
      // try (271 -> 275): 276 me/rerere/matrix/_/ls
      // try (305 -> 309): 310 me/rerere/matrix/_/ls
      // try (308 -> 317): 318 me/rerere/matrix/_/ls
      // try (312 -> 321): 322 me/rerere/matrix/_/ls
      // try (354 -> 357): 358 me/rerere/matrix/_/ls
      // try (356 -> 363): 364 me/rerere/matrix/_/ls
      // try (360 -> 367): 368 me/rerere/matrix/_/ls
      // try (381 -> 395): 396 me/rerere/matrix/_/ls
   }

   public Location m_6_R3(Object[] var1) {
      return this.fd_6_546;
   }

   public long m_6_R4(Object[] var1) {
      return this.fd_5_553;
   }

   public float m_6_R5(Object[] var1) {
      return this.fd_2_549;
   }

   public void m_6y_1482(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 66497351391239L;
      this.m_6_1457(var4, EquipmentSlot.MAIN_HAND, C_1u_108.fd_1_319[new Random().nextInt(C_1u_108.fd_1_319.length)]);
      this.m_6_1457(var4, EquipmentSlot.BOOTS, C_1u_108.fd_2_321[new Random().nextInt(C_1u_108.fd_2_321.length)]);
      this.m_6_1457(var4, EquipmentSlot.LEGGINGS, C_1u_108.fd_9_320[new Random().nextInt(C_1u_108.fd_9_320.length)]);
      this.m_6_1457(var4, EquipmentSlot.CHEST_PLATE, C_1u_108.fd_6_324[new Random().nextInt(C_1u_108.fd_6_324.length)]);
      this.m_6_1457(var4, EquipmentSlot.HELMET, C_1u_108.fd_4_322[new Random().nextInt(C_1u_108.fd_4_322.length)]);
   }

   @NotNull
   public UserProfile m_6_R7(Object[] var1) {
      return new UserProfile(this.fd_1_547, this.fd_6x_554);
   }

   public boolean m_2_R2(Object[] var1) {
      return this.fd_6C_548;
   }

   public void m_2_R3(Object[] var1) {
      boolean var4 = (Boolean)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 37219863571909L;
      long var7 = (var2 ^ 64253390042116L) >>> 8;
      int var9 = (int)((var2 ^ 64253390042116L) << 56 >>> 56);
      long var10 = var2 ^ 4236629976488L;
      this.fd_6C_548 = var4;
      this.m_6_1480(var7, 0, this.m_6_R6(new Object[]{var10}), EntityDataTypes.BYTE, (byte)var9);
      this.m_4_1478(new Object[]{var5});
   }

   public void m_6_1483(@NotNull Location var1, long var2, boolean var4) {
      var2 = a ^ var2;
      long var5 = (var2 ^ 1836056588261L) >>> 8;
      int var7 = (int)((var2 ^ 1836056588261L) << 56 >>> 56);
      int var8 = sb.m_6_3533();
      if (w.z(w.padding)) {
         WrapperPlayServerEntityTeleport var9 = new WrapperPlayServerEntityTeleport(
            this.fd_0_545, new Vector3d(var1.getX(), var1.getY(), var1.getZ()), var1.getYaw(), var1.getPitch(), var4
         );
         la.m_2_3044(var5, this.fd_9_555, (byte)var7, var9);
         if (var8 == 0) {
            return;
         }
      }

      WrapperPlayServerEntityPositionSync var11 = new WrapperPlayServerEntityPositionSync(
         this.fd_0_545,
         new EntityPositionData(new Vector3d(var1.getX(), var1.getY(), var1.getZ()), new Vector3d(0.0, 0.0, 0.0), var1.getYaw(), var1.getPitch()),
         var4
      );
      la.m_2_3044(var5, this.fd_9_555, (byte)var7, var11);
   }

   public Map m_6_R8(Object[] var1) {
      return this.fd_6y_557;
   }

   public String m_6_R9(Object[] var1) {
      return this.fd_6x_554;
   }

   public UUID m_6_R10(Object[] var1) {
      return this.fd_1_547;
   }

   public void m_7_1484(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 92318058228343L;
      long var6 = var2 ^ 109802269874782L;
      long var8 = (var2 ^ 19309238896983L) >>> 8;
      int var10 = (int)((var2 ^ 19309238896983L) << 56 >>> 56);
      long var11 = var2 ^ 58340176833231L;
      long var13 = var2 ^ 35296019417642L;

      Object var10000;
      label31: {
         try {
            if (w.x(w.session)) {
               var10000 = new WrapperPlayServerPlayerInfoUpdate(
                  EnumSet.of(Action.ADD_PLAYER, Action.UPDATE_GAME_MODE, Action.UPDATE_LISTED, Action.UPDATE_LATENCY),
                  new PlayerInfo[]{new PlayerInfo(this.m_6_R7(new Object[0]), true, this.fd_4_556, GameMode.SURVIVAL, null, null)}
               );
               break label31;
            }
         } catch (ls var18) {
            throw a(var18);
         }

         var10000 = new WrapperPlayServerPlayerInfo(
            me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action.ADD_PLAYER,
            new PlayerData[]{new PlayerData(Component.text(this.fd_6x_554), this.m_6_R7(new Object[0]), GameMode.SURVIVAL, this.fd_4_556)}
         );
      }

      Object var15 = var10000;

      label23: {
         try {
            la.m_2_3044(var8, this.fd_9_555, (byte)var10, (PacketWrapper)var15);
            if (w.x(w.interval)) {
               var10000 = new WrapperPlayServerSpawnEntity(
                  this.fd_0_545,
                  this.fd_1_547,
                  EntityTypes.PLAYER,
                  new me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.world.Location(
                     this.fd_6_546.getX(), this.fd_6_546.getY(), this.fd_6_546.getZ(), this.fd_6_546.getYaw(), this.fd_6_546.getPitch()
                  ),
                  this.fd_6_546.getYaw(),
                  0,
                  new Vector3d()
               );
               break label23;
            }
         } catch (ls var17) {
            throw a(var17);
         }

         var10000 = new WrapperPlayServerSpawnPlayer(
            this.fd_0_545,
            this.fd_1_547,
            new me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.world.Location(
               this.fd_6_546.getX(), this.fd_6_546.getY(), this.fd_6_546.getZ(), this.fd_6_546.getYaw(), this.fd_6_546.getPitch()
            ),
            this.fd_3_551
         );
      }

      Object var16 = var10000;
      la.m_2_3044(var8, this.fd_9_555, (byte)var10, (PacketWrapper)var16);
      this.m_1_1481(new Object[]{var13});
      this.m_0_R0(new Object[]{var11});
      this.m_6_R13(new Object[]{var6});
      var10000 = this.fd_6x_554;
      int var10002 = this.fd_0_545;
      Object[] var10005 = new Object[]{null, null, null, String.valueOf(this.fd_1_547)};
      var10005[2] = var10002;
      var10005[1] = var4;
      var10005[0] = var10000;
      jn.h(m_2_R1(var10005));
   }

   public Player m_6_R11(Object[] var1) {
      return this.fd_9_555;
   }

   public int m_6_R12(Object[] var1) {
      return this.fd_4_556;
   }

   public int m_0_R1(Object[] var1) {
      return this.fd_8_550;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void m_6_1485(long var1, @NotNull Location var3, boolean var4, double var5) {
      var1 = a ^ var1;
      long var7 = (var1 ^ 30160771510115L) >>> 8;
      int var9 = (int)((var1 ^ 30160771510115L) << 56 >>> 56);
      int var10 = sb.m_6_3533();
      Vector var11 = var3.toVector().subtract(this.fd_6_546.toVector());
      double var12 = ub.m_6_3576(var11);

      label38: {
         label42: {
            label36: {
               try {
                  if (var10 != 0) {
                     break label36;
                  }

                  if (!(var12 > var5)) {
                     break label42;
                  }
               } catch (ls var18) {
                  throw a(var18);
               }

               var11 = var11.normalize().multiply(var5);
            }

            Location var14 = this.fd_6_546.clone().add(var11);

            try {
               var14.setY(var3.getY());
               var14.setYaw(var3.getYaw());
               var14.setPitch(var3.getPitch());
               this.m_2_1479(var7, (byte)var9, var14, var4);
               if (var1 < 0L || var10 == 0) {
                  break label38;
               }
            } catch (ls var17) {
               throw a(var17);
            }
         }

         try {
            this.m_2_1479(var7, (byte)var9, var3, var4);
         } catch (ls var16) {
            throw a(var16);
         }
      }

      try {
         ;
      } catch (ls var15) {
         throw a(var15);
      }
   }

   public void m_3_1486(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ 133677172983711L) >>> 8;
      int var6 = (int)((var2 ^ 133677172983711L) << 56 >>> 56);
      WrapperPlayServerDestroyEntities var8 = new WrapperPlayServerDestroyEntities(this.fd_0_545);
      int var10000 = sb.m_2_3534();
      la.m_2_3044(var4, this.fd_9_555, (byte)var6, var8);
      int var7 = var10000;
      if (w.h(w.damage)) {
         WrapperPlayServerPlayerInfo var9 = new WrapperPlayServerPlayerInfo(
            me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action.REMOVE_PLAYER,
            new PlayerData[]{new PlayerData(null, this.m_6_R7(new Object[0]), null, 0)}
         );
         la.m_2_3044(var4, this.fd_9_555, (byte)var6, var9);
         if (var7 != 0) {
            return;
         }
      }

      WrapperPlayServerPlayerInfoRemove var11 = new WrapperPlayServerPlayerInfoRemove(new UUID[]{this.fd_1_547});
      la.m_2_3044(var4, this.fd_9_555, (byte)var6, var11);
   }

   public static void m_6_1487(String var0) {
      fd_6i_559 = var0;
   }

   public static String m_2_1488() {
      return fd_6i_559;
   }

   static {
      long var22 = a ^ 113634428839087L;
      m_6_1487(null);
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[3];
      int var29 = 0;
      String var28 = "ÿe¿ì%Hegî\u001dÅsL\u009b9\u0015\u0010¾1]\u008bå-ø\u0015± µ\u001d:ùyÕ\u0018hOÏ%ä\rÎ\u0089©-\u008d#½\u008bó9x\u0018b\u0006K\u008cív";
      int var30 = "ÿe¿ì%Hegî\u001dÅsL\u009b9\u0015\u0010¾1]\u008bå-ø\u0015± µ\u001d:ùyÕ\u0018hOÏ%ä\rÎ\u0089©-\u008d#½\u008bó9x\u0018b\u0006K\u008cív".length();
      char var27 = 16;
      int var26 = -1;

      while (true) {
         byte[] var32 = var24.doFinal(var28.substring(++var26, var26 + var27).getBytes("ISO-8859-1"));
         String var44 = a(var32).intern();
         int var10001 = -1;
         var31[var29++] = var44;
         if ((var26 += var27) >= var30) {
            b = var31;
            c = new String[3];
            g = new HashMap(13);
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var17 = new long[14];
            int var14 = 0;
            String var15 = "ýâ\u0090Z:.=zÝ\u0005Uö\u0093\u0085·¾bÉ,àb÷Ô¦is¦Òq\u0099@~\rbk \u009e\u0000>ÀÏ'J¥n×\u00adµbHn¿s\u0001m.#\u0003\u008fÐ\u008f8\u0089\u001f¤\u008dd&ÃÈ\u0000\u0098®wÒ)à¦yKÓ\u0000ÄÒ¥ô´{COËW±\u0015Ü¶";
            int var16 = "ýâ\u0090Z:.=zÝ\u0005Uö\u0093\u0085·¾bÉ,àb÷Ô¦is¦Òq\u0099@~\rbk \u009e\u0000>ÀÏ'J¥n×\u00adµbHn¿s\u0001m.#\u0003\u008fÐ\u008f8\u0089\u001f¤\u008dd&ÃÈ\u0000\u0098®wÒ)à¦yKÓ\u0000ÄÒ¥ô´{COËW±\u0015Ü¶"
               .length();
            byte var13 = 0;

            label50:
            while (true) {
               var10001 = var13;
               var13 += 8;
               byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
               long[] var36 = var17;
               var10001 = var14++;
               long var47 = (var18[0] & 255L) << 56
                  | (var18[1] & 255L) << 48
                  | (var18[2] & 255L) << 40
                  | (var18[3] & 255L) << 32
                  | (var18[4] & 255L) << 24
                  | (var18[5] & 255L) << 16
                  | (var18[6] & 255L) << 8
                  | var18[7] & 255L;
               byte var51 = -1;

               while (true) {
                  long var19 = var47;
                  byte[] var21 = var11.doFinal(
                     new byte[]{
                        (byte)(var19 >>> 56),
                        (byte)(var19 >>> 48),
                        (byte)(var19 >>> 40),
                        (byte)(var19 >>> 32),
                        (byte)(var19 >>> 24),
                        (byte)(var19 >>> 16),
                        (byte)(var19 >>> 8),
                        (byte)var19
                     }
                  );
                  long var55 = (var21[0] & 255L) << 56
                     | (var21[1] & 255L) << 48
                     | (var21[2] & 255L) << 40
                     | (var21[3] & 255L) << 32
                     | (var21[4] & 255L) << 24
                     | (var21[5] & 255L) << 16
                     | (var21[6] & 255L) << 8
                     | var21[7] & 255L;
                  switch (var51) {
                     case 0:
                        var36[var10001] = var55;
                        if (var13 >= var16) {
                           e = var17;
                           f = new Integer[14];
                           j = new HashMap(13);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long[] var6 = new long[2];
                           int var3 = 0;
                           String var4 = "\u0017$pÀÒZ5¢=\u0083ç\u00861\u008dÓ|";
                           int var5 = "\u0017$pÀÒZ5¢=\u0083ç\u00861\u008dÓ|".length();
                           byte var2 = 0;

                           do {
                              int var42 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var42, var2).getBytes("ISO-8859-1");
                              var42 = var3++;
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
                              var55 = (var10[0] & 255L) << 56
                                 | (var10[1] & 255L) << 48
                                 | (var10[2] & 255L) << 40
                                 | (var10[3] & 255L) << 32
                                 | (var10[4] & 255L) << 24
                                 | (var10[5] & 255L) << 16
                                 | (var10[6] & 255L) << 8
                                 | var10[7] & 255L;
                              byte var54 = -1;
                              var6[var42] = var55;
                           } while (var2 < var5);

                           h = var6;
                           i = new Long[2];
                           return;
                        }
                        break;
                     default:
                        var36[var10001] = var55;
                        if (var13 < var16) {
                           continue label50;
                        }

                        var15 = "±#!±s\u0013óV\u0003c\u0088\u000eü\büp";
                        var16 = "±#!±s\u0013óV\u0003c\u0088\u000eü\büp".length();
                        var13 = 0;
                  }

                  byte var41 = var13;
                  var13 += 8;
                  var18 = var15.substring(var41, var13).getBytes("ISO-8859-1");
                  var36 = var17;
                  var10001 = var14++;
                  var47 = (var18[0] & 255L) << 56
                     | (var18[1] & 255L) << 48
                     | (var18[2] & 255L) << 40
                     | (var18[3] & 255L) << 32
                     | (var18[4] & 255L) << 24
                     | (var18[5] & 255L) << 16
                     | (var18[6] & 255L) << 8
                     | var18[7] & 255L;
                  var51 = 0;
               }
            }
         }

         var27 = var28.charAt(var26);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17098;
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
            throw new RuntimeException("me/rerere/matrix/_/2k", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22969;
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
            throw new RuntimeException("me/rerere/matrix/_/2k", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/2k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26503;
      if (i[var3] == null) {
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
         long var5 = h[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/2k", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         i[var3] = var15;
      }

      return i[var3];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/2k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
