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
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketListenerAbstract;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityToggleGlideEvent;

public final class go extends PacketListenerAbstract implements Listener {
   private static int[] fd_6_1311;
   private static final long a = aq.a(4589089271604625000L, 3070803319270170039L, MethodHandles.lookup().lookupClass()).a(234173944145595L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public void onPacketSend(@NotNull PacketSendEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/go.a J
      // 003: ldc2_w 22495285108343
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 00b: istore 4
      // 00d: aload 1
      // 00e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 011: iload 4
      // 013: ifeq 02c
      // 016: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.ENTITY_METADATA Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 019: if_acmpeq 028
      // 01c: goto 023
      // 01f: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 022: athrow
      // 023: return
      // 024: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 027: athrow
      // 028: aload 1
      // 029: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getPlayer ()Ljava/lang/Object;
      // 02c: iload 4
      // 02e: ifeq 058
      // 031: instanceof org/bukkit/entity/Player
      // 034: ifne 043
      // 037: goto 03e
      // 03a: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03d: athrow
      // 03e: return
      // 03f: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 042: athrow
      // 043: aload 1
      // 044: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getPlayer ()Ljava/lang/Object;
      // 047: dup
      // 048: sipush 20154
      // 04b: ldc2_w 9215520846165444430
      // 04e: lload 2
      // 04f: lxor
      // 050: invokedynamic x (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/go.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 058: checkcast org/bukkit/entity/Player
      // 05b: astore 5
      // 05d: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata
      // 060: dup
      // 061: aload 1
      // 062: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 065: astore 6
      // 067: aload 6
      // 069: iload 4
      // 06b: ifeq 08b
      // 06e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata.getEntityId ()I
      // 071: aload 5
      // 073: invokeinterface org/bukkit/entity/Player.getEntityId ()I 1
      // 078: if_icmpne 181
      // 07b: goto 082
      // 07e: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 081: athrow
      // 082: aload 6
      // 084: goto 08b
      // 087: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08a: athrow
      // 08b: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata.getEntityMetadata ()Ljava/util/List;
      // 08e: checkcast java/lang/Iterable
      // 091: astore 10
      // 093: aload 10
      // 095: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 09a: astore 11
      // 09c: aload 11
      // 09e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a3: ifeq 0d8
      // 0a6: aload 11
      // 0a8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ad: astore 12
      // 0af: aload 12
      // 0b1: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData
      // 0b4: astore 13
      // 0b6: bipush 0
      // 0b7: istore 14
      // 0b9: aload 13
      // 0bb: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.getIndex ()I
      // 0be: iload 4
      // 0c0: ifeq 0c7
      // 0c3: ifne 0ca
      // 0c6: bipush 1
      // 0c7: goto 0cb
      // 0ca: bipush 0
      // 0cb: ifeq 09c
      // 0ce: aload 12
      // 0d0: iload 4
      // 0d2: ifeq 0b1
      // 0d5: goto 0d9
      // 0d8: aconst_null
      // 0d9: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData
      // 0dc: dup
      // 0dd: ifnonnull 0e6
      // 0e0: pop
      // 0e1: return
      // 0e2: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e5: athrow
      // 0e6: astore 7
      // 0e8: aload 7
      // 0ea: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.getValue ()Ljava/lang/Object;
      // 0ed: astore 10
      // 0ef: aload 10
      // 0f1: iload 4
      // 0f3: ifeq 10c
      // 0f6: instanceof java/lang/Byte
      // 0f9: ifeq 112
      // 0fc: goto 103
      // 0ff: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 102: athrow
      // 103: aload 10
      // 105: goto 10c
      // 108: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 10b: athrow
      // 10c: checkcast java/lang/Byte
      // 10f: goto 113
      // 112: aconst_null
      // 113: dup
      // 114: ifnull 121
      // 117: invokevirtual java/lang/Byte.byteValue ()B
      // 11a: goto 123
      // 11d: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 120: athrow
      // 121: pop
      // 122: return
      // 123: istore 8
      // 125: iload 4
      // 127: ifeq 150
      // 12a: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 12d: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 130: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 133: aload 5
      // 135: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 13a: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 13d: dup
      // 13e: ifnonnull 151
      // 141: goto 148
      // 144: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 147: athrow
      // 148: pop
      // 149: goto 150
      // 14c: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 14f: athrow
      // 150: return
      // 151: astore 9
      // 153: iload 8
      // 155: getstatic me/rerere/matrix/_/go.e J
      // 158: l2i
      // 159: iand
      // 15a: i2b
      // 15b: iload 4
      // 15d: ifeq 16b
      // 160: ifeq 16e
      // 163: goto 16a
      // 166: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 169: athrow
      // 16a: bipush 1
      // 16b: goto 16f
      // 16e: bipush 0
      // 16f: istore 10
      // 171: aload 9
      // 173: aload 5
      // 175: aload 9
      // 177: iload 10
      // 179: invokedynamic invoke (Lorg/bukkit/entity/Player;Lme/rerere/matrix/_/mk;Z)Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, me/rerere/matrix/_/go.m_6_2785 (Lorg/bukkit/entity/Player;Lme/rerere/matrix/_/mk;Z)Lme/rerere/matrix/thirdparty/kotlin/Unit;, ()Lme/rerere/matrix/thirdparty/kotlin/Unit; ]
      // 17e: invokevirtual me/rerere/matrix/_/mk.m_6_3154 (Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0;)V
      // 181: return
      // try (6 -> 12): 13 me/rerere/matrix/_/ls
      // try (10 -> 16): 16 me/rerere/matrix/_/ls
      // try (20 -> 24): 25 me/rerere/matrix/_/ls
      // try (22 -> 28): 28 me/rerere/matrix/_/ls
      // try (46 -> 53): 54 me/rerere/matrix/_/ls
      // try (49 -> 57): 58 me/rerere/matrix/_/ls
      // try (91 -> 96): 96 me/rerere/matrix/_/ls
      // try (102 -> 107): 108 me/rerere/matrix/_/ls
      // try (105 -> 111): 112 me/rerere/matrix/_/ls
      // try (117 -> 121): 121 me/rerere/matrix/_/ls
      // try (126 -> 136): 137 me/rerere/matrix/_/ls
      // try (128 -> 140): 141 me/rerere/matrix/_/ls
      // try (145 -> 153): 154 me/rerere/matrix/_/ls
   }

   @EventHandler
   public final void m_6_2786(@NotNull EntityToggleGlideEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/go.a J
      // 003: ldc2_w 133616560761125
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00b: istore 4
      // 00d: aload 1
      // 00e: invokevirtual org/bukkit/event/entity/EntityToggleGlideEvent.getEntity ()Lorg/bukkit/entity/Entity;
      // 011: iload 4
      // 013: ifne 03f
      // 016: instanceof org/bukkit/entity/Player
      // 019: ifeq 112
      // 01c: goto 023
      // 01f: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 022: athrow
      // 023: aload 1
      // 024: invokevirtual org/bukkit/event/entity/EntityToggleGlideEvent.getEntity ()Lorg/bukkit/entity/Entity;
      // 027: dup
      // 028: sipush 20154
      // 02b: ldc2_w 9215621105455181852
      // 02e: lload 2
      // 02f: lxor
      // 030: invokedynamic x (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/go.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 038: goto 03f
      // 03b: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03e: athrow
      // 03f: checkcast org/bukkit/entity/Player
      // 042: astore 5
      // 044: iload 4
      // 046: ifne 06f
      // 049: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 04c: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 04f: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 052: aload 5
      // 054: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 059: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 05c: dup
      // 05d: ifnonnull 070
      // 060: goto 067
      // 063: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 066: athrow
      // 067: pop
      // 068: goto 06f
      // 06b: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06e: athrow
      // 06f: return
      // 070: astore 6
      // 072: aload 6
      // 074: invokevirtual me/rerere/matrix/_/mk.m_h_R5 ()Lme/rerere/matrix/_/py;
      // 077: invokevirtual me/rerere/matrix/_/py.h ()Ljava/util/List;
      // 07a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 07f: astore 7
      // 081: aload 7
      // 083: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 088: ifeq 112
      // 08b: aload 7
      // 08d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 092: checkcast me/rerere/matrix/_/kf
      // 095: astore 8
      // 097: aload 8
      // 099: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // 09c: invokevirtual me/rerere/matrix/_/jv.m_h_R1 ()Z
      // 09f: iload 4
      // 0a1: ifne 0bf
      // 0a4: ifeq 0d2
      // 0a7: goto 0ae
      // 0aa: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ad: athrow
      // 0ae: aload 6
      // 0b0: aload 8
      // 0b2: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // 0b5: invokevirtual me/rerere/matrix/_/mk.h (Lme/rerere/matrix/_/jv;)Z
      // 0b8: goto 0bf
      // 0bb: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0be: athrow
      // 0bf: iload 4
      // 0c1: ifne 0cf
      // 0c4: ifne 0d2
      // 0c7: goto 0ce
      // 0ca: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0cd: athrow
      // 0ce: bipush 1
      // 0cf: goto 0d3
      // 0d2: bipush 0
      // 0d3: istore 9
      // 0d5: iload 9
      // 0d7: iload 4
      // 0d9: ifne 101
      // 0dc: ifeq 081
      // 0df: goto 0e6
      // 0e2: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e5: athrow
      // 0e6: aload 8
      // 0e8: iload 4
      // 0ea: ifne 106
      // 0ed: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // 0f0: aload 5
      // 0f2: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 0f7: invokevirtual me/rerere/matrix/_/jv.h (Lorg/bukkit/World;)Z
      // 0fa: goto 101
      // 0fd: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 100: athrow
      // 101: ifeq 081
      // 104: aload 8
      // 106: aload 1
      // 107: invokevirtual org/bukkit/event/entity/EntityToggleGlideEvent.isGliding ()Z
      // 10a: invokevirtual me/rerere/matrix/_/kf.h (Z)V
      // 10d: iload 4
      // 10f: ifeq 081
      // 112: return
      // try (6 -> 12): 13 me/rerere/matrix/_/ls
      // try (10 -> 24): 25 me/rerere/matrix/_/ls
      // try (29 -> 39): 40 me/rerere/matrix/_/ls
      // try (31 -> 43): 44 me/rerere/matrix/_/ls
      // try (60 -> 66): 67 me/rerere/matrix/_/ls
      // try (65 -> 73): 74 me/rerere/matrix/_/ls
      // try (76 -> 79): 80 me/rerere/matrix/_/ls
      // try (86 -> 90): 91 me/rerere/matrix/_/ls
      // try (93 -> 100): 101 me/rerere/matrix/_/ls
   }

   public void onPacketReceive(@NotNull PacketReceiveEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/go.a J
      // 03: ldc2_w 129872980761950
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 11: iload 4
      // 13: ifeq 2c
      // 16: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.ENTITY_ACTION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 19: if_acmpeq 28
      // 1c: goto 23
      // 1f: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 22: athrow
      // 23: return
      // 24: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 27: athrow
      // 28: aload 1
      // 29: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPlayer ()Ljava/lang/Object;
      // 2c: instanceof org/bukkit/entity/Player
      // 2f: ifne 37
      // 32: return
      // 33: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction
      // 3a: dup
      // 3b: aload 1
      // 3c: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 3f: astore 5
      // 41: aload 1
      // 42: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPlayer ()Ljava/lang/Object;
      // 45: dup
      // 46: sipush 12509
      // 49: ldc2_w 4421393172988754433
      // 4c: lload 2
      // 4d: lxor
      // 4e: invokedynamic x (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/go.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 56: checkcast org/bukkit/entity/Player
      // 59: astore 6
      // 5b: aload 5
      // 5d: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction.getAction ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action;
      // 60: astore 7
      // 62: aload 7
      // 64: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action.START_FLYING_WITH_ELYTRA Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action;
      // 67: if_acmpne 7d
      // 6a: aload 6
      // 6c: aload 6
      // 6e: invokedynamic run (Lorg/bukkit/entity/Player;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/rerere/matrix/_/go.m_6_2784 (Lorg/bukkit/entity/Player;)V, ()V ]
      // 73: invokestatic me/rerere/matrix/misc/compatibility/Mainthread.executeOnEventLoop (Lorg/bukkit/entity/Player;Ljava/lang/Runnable;)V
      // 76: goto 7d
      // 79: invokestatic me/rerere/matrix/_/go.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7c: athrow
      // 7d: return
      // try (6 -> 12): 13 me/rerere/matrix/_/ls
      // try (10 -> 16): 16 me/rerere/matrix/_/ls
      // try (20 -> 23): 23 me/rerere/matrix/_/ls
      // try (44 -> 51): 52 me/rerere/matrix/_/ls
   }

   public static void m_6_2788(int[] var0) {
      fd_6_1311 = var0;
   }

   public static int[] m_6_2789() {
      return fd_6_1311;
   }

   static {
      int[] var10000 = new int[3];
      m_6_2788(var10000);
      long var5 = a ^ 78048256528010L;
      Cipher var7;
      Cipher var17 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var17.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[2];
      int var12 = 0;
      String var11 = "Å\u0006ANáÐ¢¶1\u009a\u0013k\u009d>Ç\u0015¼(ä\u0081:4wØG\u007fØ\n*&5×®ûÄSòë3©¤3¿\u007f\fyß½íiñ$Æðÿ\u008f\n\u0098rdåN|Áñ\u008e\u0010Á%\u008bng\u007f\u001bAsË\u0087Îøà^\u0006W:\u0002|\u007f~;NQ\u0004\u009bË¨&#æHäeÐ¤h\u0088\u0088{D£ö'Ï\nÂÝ,+b¬%Âü\u0005$ U8ïÊãa5è\u000e\u0084¤¶Ñ©3Ìý-YH´=¬ú\u0007ìÌÍt\u001bq0ô\u009d7¡g\u007fß\u007fáåúwSÄr\u0083+#ÛÄ5\u00ad¥ã'¶qa\u0005&U÷\u0007N\u0093.\u0010´\u009eHú0J\u0090\u0010¿CýrZ7";
      int var13 = "Å\u0006ANáÐ¢¶1\u009a\u0013k\u009d>Ç\u0015¼(ä\u0081:4wØG\u007fØ\n*&5×®ûÄSòë3©¤3¿\u007f\fyß½íiñ$Æðÿ\u008f\n\u0098rdåN|Áñ\u008e\u0010Á%\u008bng\u007f\u001bAsË\u0087Îøà^\u0006W:\u0002|\u007f~;NQ\u0004\u009bË¨&#æHäeÐ¤h\u0088\u0088{D£ö'Ï\nÂÝ,+b¬%Âü\u0005$ U8ïÊãa5è\u000e\u0084¤¶Ñ©3Ìý-YH´=¬ú\u0007ìÌÍt\u001bq0ô\u009d7¡g\u007fß\u007fáåúwSÄr\u0083+#ÛÄ5\u00ad¥ã'¶qa\u0005&U÷\u0007N\u0093.\u0010´\u009eHú0J\u0090\u0010¿CýrZ7"
         .length();
      char var10 = 'h';
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var21 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var21;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new String[2];
            Cipher var0;
            Cipher var18 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
            }

            var18.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = 5184039957104456125L;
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
            long var24 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            e = var24;
            return;
         }

         var10 = var11.charAt(var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7353;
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
            throw new RuntimeException("me/rerere/matrix/_/go", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/go" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
