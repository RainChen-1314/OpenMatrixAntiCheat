package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class u {
   @NotNull
   public static final u fd_6_1704 = new u();
   private static String[] fd_2_1705;
   private static final long a = aq.a(2782474864402808123L, 6398606709533227845L, MethodHandles.lookup().lookupClass()).a(68855849250061L);

   @Nullable
   public static final PacketWrapper h(@NotNull PacketSendEvent param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/u.a J
      // 03: ldc2_w 106070884882950
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 3
      // 0c: aload 0
      // 0d: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 10: astore 4
      // 12: aload 4
      // 14: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.ENTITY_VELOCITY Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 17: iload 3
      // 18: ifne 3c
      // 1b: if_acmpne 37
      // 1e: goto 25
      // 21: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 24: athrow
      // 25: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityVelocity
      // 28: dup
      // 29: aload 0
      // 2a: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityVelocity.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 2d: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 30: goto 77
      // 33: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: aload 4
      // 39: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.EXPLOSION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 3c: iload 3
      // 3d: ifne 61
      // 40: if_acmpne 5c
      // 43: goto 4a
      // 46: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 49: athrow
      // 4a: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerExplosion
      // 4d: dup
      // 4e: aload 0
      // 4f: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerExplosion.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 52: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 55: goto 77
      // 58: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5b: athrow
      // 5c: aload 4
      // 5e: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.PLAYER_POSITION_AND_LOOK Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 61: if_acmpne 76
      // 64: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerPositionAndLook
      // 67: dup
      // 68: aload 0
      // 69: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerPositionAndLook.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 6c: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 6f: goto 77
      // 72: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 75: athrow
      // 76: aconst_null
      // 77: areturn
      // try (9 -> 14): 15 me/rerere/matrix/_/ls
      // try (13 -> 23): 23 me/rerere/matrix/_/ls
      // try (27 -> 30): 31 me/rerere/matrix/_/ls
      // try (29 -> 39): 39 me/rerere/matrix/_/ls
      // try (43 -> 50): 50 me/rerere/matrix/_/ls
   }

   @Nullable
   public static final PacketWrapper h(@NotNull PacketReceiveEvent param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/u.a J
      // 003: ldc2_w 57844994437360
      // 006: lxor
      // 007: lstore 1
      // 008: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 00b: istore 3
      // 00c: aload 0
      // 00d: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 010: astore 4
      // 012: aload 4
      // 014: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_FLYING Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 017: iload 3
      // 018: ifeq 031
      // 01b: if_acmpeq 073
      // 01e: goto 025
      // 021: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 024: athrow
      // 025: aload 4
      // 027: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 02a: goto 031
      // 02d: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 030: athrow
      // 031: iload 3
      // 032: ifeq 04b
      // 035: if_acmpeq 073
      // 038: goto 03f
      // 03b: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03e: athrow
      // 03f: aload 4
      // 041: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 044: goto 04b
      // 047: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 04a: athrow
      // 04b: iload 3
      // 04c: ifeq 065
      // 04f: if_acmpeq 073
      // 052: goto 059
      // 055: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 058: athrow
      // 059: aload 4
      // 05b: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION_AND_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 05e: goto 065
      // 061: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 064: athrow
      // 065: iload 3
      // 066: ifeq 08a
      // 069: if_acmpne 085
      // 06c: goto 073
      // 06f: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 072: athrow
      // 073: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 076: dup
      // 077: aload 0
      // 078: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 07b: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 07e: goto 281
      // 081: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 084: athrow
      // 085: aload 4
      // 087: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.VEHICLE_MOVE Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 08a: iload 3
      // 08b: ifeq 0af
      // 08e: if_acmpne 0aa
      // 091: goto 098
      // 094: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 097: athrow
      // 098: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientVehicleMove
      // 09b: dup
      // 09c: aload 0
      // 09d: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientVehicleMove.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 0a0: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 0a3: goto 281
      // 0a6: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a9: athrow
      // 0aa: aload 4
      // 0ac: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.ANIMATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 0af: iload 3
      // 0b0: ifeq 0d4
      // 0b3: if_acmpne 0cf
      // 0b6: goto 0bd
      // 0b9: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bc: athrow
      // 0bd: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientAnimation
      // 0c0: dup
      // 0c1: aload 0
      // 0c2: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientAnimation.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 0c5: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 0c8: goto 281
      // 0cb: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ce: athrow
      // 0cf: aload 4
      // 0d1: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.INTERACT_ENTITY Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 0d4: iload 3
      // 0d5: ifeq 0f9
      // 0d8: if_acmpne 0f4
      // 0db: goto 0e2
      // 0de: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e1: athrow
      // 0e2: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity
      // 0e5: dup
      // 0e6: aload 0
      // 0e7: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 0ea: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 0ed: goto 281
      // 0f0: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f3: athrow
      // 0f4: aload 4
      // 0f6: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.ATTACK Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 0f9: iload 3
      // 0fa: ifeq 11e
      // 0fd: if_acmpne 119
      // 100: goto 107
      // 103: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 106: athrow
      // 107: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientAttack
      // 10a: dup
      // 10b: aload 0
      // 10c: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientAttack.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 10f: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 112: goto 281
      // 115: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 118: athrow
      // 119: aload 4
      // 11b: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.HELD_ITEM_CHANGE Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 11e: iload 3
      // 11f: ifeq 143
      // 122: if_acmpne 13e
      // 125: goto 12c
      // 128: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 12b: athrow
      // 12c: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientHeldItemChange
      // 12f: dup
      // 130: aload 0
      // 131: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientHeldItemChange.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 134: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 137: goto 281
      // 13a: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13d: athrow
      // 13e: aload 4
      // 140: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.ENTITY_ACTION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 143: iload 3
      // 144: ifeq 168
      // 147: if_acmpne 163
      // 14a: goto 151
      // 14d: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 150: athrow
      // 151: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction
      // 154: dup
      // 155: aload 0
      // 156: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 159: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 15c: goto 281
      // 15f: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 162: athrow
      // 163: aload 4
      // 165: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.WINDOW_CONFIRMATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 168: iload 3
      // 169: ifeq 18d
      // 16c: if_acmpne 188
      // 16f: goto 176
      // 172: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 175: athrow
      // 176: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientWindowConfirmation
      // 179: dup
      // 17a: aload 0
      // 17b: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientWindowConfirmation.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 17e: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 181: goto 281
      // 184: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 187: athrow
      // 188: aload 4
      // 18a: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.CLICK_WINDOW Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 18d: iload 3
      // 18e: ifeq 1b2
      // 191: if_acmpne 1ad
      // 194: goto 19b
      // 197: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 19a: athrow
      // 19b: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientClickWindow
      // 19e: dup
      // 19f: aload 0
      // 1a0: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientClickWindow.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 1a3: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 1a6: goto 281
      // 1a9: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1ac: athrow
      // 1ad: aload 4
      // 1af: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PONG Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 1b2: iload 3
      // 1b3: ifeq 1d7
      // 1b6: if_acmpne 1d2
      // 1b9: goto 1c0
      // 1bc: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1bf: athrow
      // 1c0: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPong
      // 1c3: dup
      // 1c4: aload 0
      // 1c5: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPong.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 1c8: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 1cb: goto 281
      // 1ce: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d1: athrow
      // 1d2: aload 4
      // 1d4: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_BLOCK_PLACEMENT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 1d7: iload 3
      // 1d8: ifeq 1fc
      // 1db: if_acmpne 1f7
      // 1de: goto 1e5
      // 1e1: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e4: athrow
      // 1e5: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerBlockPlacement
      // 1e8: dup
      // 1e9: aload 0
      // 1ea: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerBlockPlacement.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 1ed: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 1f0: goto 281
      // 1f3: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f6: athrow
      // 1f7: aload 4
      // 1f9: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_DIGGING Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 1fc: iload 3
      // 1fd: ifeq 221
      // 200: if_acmpne 21c
      // 203: goto 20a
      // 206: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 209: athrow
      // 20a: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerDigging
      // 20d: dup
      // 20e: aload 0
      // 20f: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerDigging.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 212: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 215: goto 281
      // 218: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 21b: athrow
      // 21c: aload 4
      // 21e: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.USE_ITEM Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 221: iload 3
      // 222: ifeq 246
      // 225: if_acmpne 241
      // 228: goto 22f
      // 22b: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 22e: athrow
      // 22f: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientUseItem
      // 232: dup
      // 233: aload 0
      // 234: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientUseItem.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 237: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 23a: goto 281
      // 23d: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 240: athrow
      // 241: aload 4
      // 243: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.TELEPORT_CONFIRM Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 246: iload 3
      // 247: ifeq 26b
      // 24a: if_acmpne 266
      // 24d: goto 254
      // 250: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 253: athrow
      // 254: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientTeleportConfirm
      // 257: dup
      // 258: aload 0
      // 259: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientTeleportConfirm.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 25c: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 25f: goto 281
      // 262: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 265: athrow
      // 266: aload 4
      // 268: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_INPUT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 26b: if_acmpne 280
      // 26e: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerInput
      // 271: dup
      // 272: aload 0
      // 273: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerInput.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 276: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper
      // 279: goto 281
      // 27c: invokestatic me/rerere/matrix/_/u.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 27f: athrow
      // 280: aconst_null
      // 281: areturn
      // try (9 -> 14): 15 me/rerere/matrix/_/ls
      // try (13 -> 19): 20 me/rerere/matrix/_/ls
      // try (22 -> 25): 26 me/rerere/matrix/_/ls
      // try (24 -> 30): 31 me/rerere/matrix/_/ls
      // try (33 -> 36): 37 me/rerere/matrix/_/ls
      // try (35 -> 41): 42 me/rerere/matrix/_/ls
      // try (44 -> 47): 48 me/rerere/matrix/_/ls
      // try (46 -> 56): 56 me/rerere/matrix/_/ls
      // try (60 -> 63): 64 me/rerere/matrix/_/ls
      // try (62 -> 72): 72 me/rerere/matrix/_/ls
      // try (76 -> 79): 80 me/rerere/matrix/_/ls
      // try (78 -> 88): 88 me/rerere/matrix/_/ls
      // try (92 -> 95): 96 me/rerere/matrix/_/ls
      // try (94 -> 104): 104 me/rerere/matrix/_/ls
      // try (108 -> 111): 112 me/rerere/matrix/_/ls
      // try (110 -> 120): 120 me/rerere/matrix/_/ls
      // try (124 -> 127): 128 me/rerere/matrix/_/ls
      // try (126 -> 136): 136 me/rerere/matrix/_/ls
      // try (140 -> 143): 144 me/rerere/matrix/_/ls
      // try (142 -> 152): 152 me/rerere/matrix/_/ls
      // try (156 -> 159): 160 me/rerere/matrix/_/ls
      // try (158 -> 168): 168 me/rerere/matrix/_/ls
      // try (172 -> 175): 176 me/rerere/matrix/_/ls
      // try (174 -> 184): 184 me/rerere/matrix/_/ls
      // try (188 -> 191): 192 me/rerere/matrix/_/ls
      // try (190 -> 200): 200 me/rerere/matrix/_/ls
      // try (204 -> 207): 208 me/rerere/matrix/_/ls
      // try (206 -> 216): 216 me/rerere/matrix/_/ls
      // try (220 -> 223): 224 me/rerere/matrix/_/ls
      // try (222 -> 232): 232 me/rerere/matrix/_/ls
      // try (236 -> 239): 240 me/rerere/matrix/_/ls
      // try (238 -> 248): 248 me/rerere/matrix/_/ls
      // try (252 -> 255): 256 me/rerere/matrix/_/ls
      // try (254 -> 264): 264 me/rerere/matrix/_/ls
      // try (268 -> 275): 275 me/rerere/matrix/_/ls
   }

   static {
      String[] var10000 = new String[4];
      m_6_3570(var10000);
   }

   public static void m_6_3570(String[] var0) {
      fd_2_1705 = var0;
   }

   public static String[] m_6_3571() {
      return fd_2_1705;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
