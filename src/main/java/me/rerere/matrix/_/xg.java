package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketListenerAbstract;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class xg extends PacketListenerAbstract {
   private static String[] fd_6_1787;
   private static final long a = aq.a(5236652714086380827L, -9188664846275526271L, MethodHandles.lookup().lookupClass()).a(252611587376490L);

   public void onPacketReceive(@NotNull PacketReceiveEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/xg.a J
      // 003: ldc2_w 3601647203543
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 10937219384345
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 014: istore 6
      // 016: aload 1
      // 017: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 01a: astore 7
      // 01c: aload 7
      // 01e: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.WINDOW_CONFIRMATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 021: iload 6
      // 023: ifne 0b9
      // 026: if_acmpne 0ad
      // 029: goto 030
      // 02c: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 02f: athrow
      // 030: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientWindowConfirmation
      // 033: dup
      // 034: aload 1
      // 035: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientWindowConfirmation.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 038: astore 8
      // 03a: iload 6
      // 03c: ifne 065
      // 03f: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 042: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 045: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 048: aload 1
      // 049: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getUser ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User;
      // 04c: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User.getUUID ()Ljava/util/UUID;
      // 04f: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 052: dup
      // 053: ifnonnull 066
      // 056: goto 05d
      // 059: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05c: athrow
      // 05d: pop
      // 05e: goto 065
      // 061: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 064: athrow
      // 065: return
      // 066: astore 9
      // 068: aload 8
      // 06a: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientWindowConfirmation.getActionId ()S
      // 06d: istore 10
      // 06f: iload 6
      // 071: ifne 0a8
      // 074: iload 10
      // 076: ifge 128
      // 079: goto 080
      // 07c: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07f: athrow
      // 080: aload 9
      // 082: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 085: iload 10
      // 087: lload 4
      // 089: bipush 2
      // 08a: anewarray 93
      // 08d: dup_x2
      // 08e: dup_x2
      // 08f: pop
      // 090: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 093: bipush 1
      // 094: swap
      // 095: aastore
      // 096: dup_x1
      // 097: swap
      // 098: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: invokevirtual me/rerere/matrix/_/xe.m_4_R1 ([Ljava/lang/Object;)V
      // 0a1: goto 0a8
      // 0a4: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a7: athrow
      // 0a8: iload 6
      // 0aa: ifeq 128
      // 0ad: aload 7
      // 0af: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PONG Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 0b2: goto 0b9
      // 0b5: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b8: athrow
      // 0b9: if_acmpne 128
      // 0bc: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPong
      // 0bf: dup
      // 0c0: aload 1
      // 0c1: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPong.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 0c4: astore 8
      // 0c6: iload 6
      // 0c8: ifne 0f1
      // 0cb: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 0ce: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 0d1: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0d4: aload 1
      // 0d5: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getUser ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User;
      // 0d8: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User.getUUID ()Ljava/util/UUID;
      // 0db: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 0de: dup
      // 0df: ifnonnull 0f2
      // 0e2: goto 0e9
      // 0e5: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e8: athrow
      // 0e9: pop
      // 0ea: goto 0f1
      // 0ed: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f0: athrow
      // 0f1: return
      // 0f2: astore 9
      // 0f4: aload 8
      // 0f6: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPong.getId ()I
      // 0f9: istore 10
      // 0fb: iload 10
      // 0fd: ifge 128
      // 100: aload 9
      // 102: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 105: iload 10
      // 107: lload 4
      // 109: bipush 2
      // 10a: anewarray 93
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 113: bipush 1
      // 114: swap
      // 115: aastore
      // 116: dup_x1
      // 117: swap
      // 118: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: invokevirtual me/rerere/matrix/_/xe.m_4_R1 ([Ljava/lang/Object;)V
      // 121: goto 128
      // 124: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 127: athrow
      // 128: return
      // try (15 -> 20): 21 me/rerere/matrix/_/ls
      // try (28 -> 39): 40 me/rerere/matrix/_/ls
      // try (30 -> 43): 44 me/rerere/matrix/_/ls
      // try (51 -> 55): 56 me/rerere/matrix/_/ls
      // try (53 -> 78): 79 me/rerere/matrix/_/ls
      // try (81 -> 85): 86 me/rerere/matrix/_/ls
      // try (94 -> 105): 106 me/rerere/matrix/_/ls
      // try (96 -> 109): 110 me/rerere/matrix/_/ls
      // try (117 -> 139): 140 me/rerere/matrix/_/ls
   }

   public void onPacketSend(@NotNull PacketSendEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/xg.a J
      // 003: ldc2_w 106847738460158
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 104796011369593
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 103394524020753
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 01b: istore 8
      // 01d: aload 1
      // 01e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 021: astore 9
      // 023: aload 9
      // 025: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.WINDOW_CONFIRMATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 028: iload 8
      // 02a: ifne 0a6
      // 02d: if_acmpne 09a
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 036: athrow
      // 037: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerWindowConfirmation
      // 03a: dup
      // 03b: aload 1
      // 03c: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerWindowConfirmation.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 03f: astore 10
      // 041: aload 10
      // 043: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerWindowConfirmation.getActionId ()S
      // 046: ifge 13e
      // 049: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 04c: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 04f: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 052: aload 1
      // 053: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getUser ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User;
      // 056: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User.getUUID ()Ljava/util/UUID;
      // 059: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 05c: dup
      // 05d: ifnonnull 06d
      // 060: goto 067
      // 063: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 066: athrow
      // 067: pop
      // 068: return
      // 069: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06c: athrow
      // 06d: astore 11
      // 06f: aload 11
      // 071: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 074: aload 10
      // 076: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerWindowConfirmation.getActionId ()S
      // 079: lload 4
      // 07b: dup2_x1
      // 07c: pop2
      // 07d: bipush 2
      // 07e: anewarray 93
      // 081: dup_x1
      // 082: swap
      // 083: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 086: bipush 1
      // 087: swap
      // 088: aastore
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: invokevirtual me/rerere/matrix/_/xe.m_2_R0 ([Ljava/lang/Object;)V
      // 095: iload 8
      // 097: ifeq 13e
      // 09a: aload 9
      // 09c: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.PING Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 09f: goto 0a6
      // 0a2: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a5: athrow
      // 0a6: if_acmpne 13e
      // 0a9: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPing
      // 0ac: dup
      // 0ad: aload 1
      // 0ae: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPing.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 0b1: astore 10
      // 0b3: aload 10
      // 0b5: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPing.getId ()I
      // 0b8: iload 8
      // 0ba: ifne 0ef
      // 0bd: ifge 13e
      // 0c0: goto 0c7
      // 0c3: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c6: athrow
      // 0c7: aload 10
      // 0c9: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPing.getId ()I
      // 0cc: lload 6
      // 0ce: dup2_x1
      // 0cf: pop2
      // 0d0: bipush 2
      // 0d1: anewarray 93
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d9: bipush 1
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: invokestatic me/rerere/matrix/_/xg.m_6_3789 ([Ljava/lang/Object;)Z
      // 0e8: goto 0ef
      // 0eb: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ee: athrow
      // 0ef: ifeq 13e
      // 0f2: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 0f5: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 0f8: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0fb: aload 1
      // 0fc: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getUser ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User;
      // 0ff: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User.getUUID ()Ljava/util/UUID;
      // 102: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 105: dup
      // 106: ifnonnull 116
      // 109: goto 110
      // 10c: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 10f: athrow
      // 110: pop
      // 111: return
      // 112: invokestatic me/rerere/matrix/_/xg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 115: athrow
      // 116: astore 11
      // 118: aload 11
      // 11a: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 11d: aload 10
      // 11f: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPing.getId ()I
      // 122: lload 4
      // 124: dup2_x1
      // 125: pop2
      // 126: bipush 2
      // 127: anewarray 93
      // 12a: dup_x1
      // 12b: swap
      // 12c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12f: bipush 1
      // 130: swap
      // 131: aastore
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 0
      // 139: swap
      // 13a: aastore
      // 13b: invokevirtual me/rerere/matrix/_/xe.m_2_R0 ([Ljava/lang/Object;)V
      // 13e: return
      // try (19 -> 24): 25 me/rerere/matrix/_/ls
      // try (32 -> 44): 45 me/rerere/matrix/_/ls
      // try (35 -> 49): 49 me/rerere/matrix/_/ls
      // try (52 -> 79): 80 me/rerere/matrix/_/ls
      // try (88 -> 93): 94 me/rerere/matrix/_/ls
      // try (92 -> 117): 118 me/rerere/matrix/_/ls
      // try (120 -> 130): 131 me/rerere/matrix/_/ls
      // try (121 -> 135): 135 me/rerere/matrix/_/ls
   }

   public static void m_6_3790(String[] var0) {
      fd_6_1787 = var0;
   }

   public static String[] m_6_3791() {
      return fd_6_1787;
   }

   static {
      if (m_6_3791() == null) {
         m_6_3790(new String[5]);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
