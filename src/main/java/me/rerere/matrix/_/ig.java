package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_17_71;
import me.rerere.matrix.C__.C_6d_284;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class ig {
   private final Set fd_1_1405;
   @Nullable
   private Location fd_9_1406;
   private boolean fd_2_1407;
   private int fd_4_1408;
   private final mk fd_0_1409;
   private long fd_6_1410;
   private static int[] fd_5_1411;
   private static final long a = aq.a(-1268989743384179289L, -8119308429944121358L, MethodHandles.lookup().lookupClass()).a(170182512204554L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;

   public long m_6_R0(Object[] var1) {
      return this.fd_6_1410;
   }

   public void h(@NotNull Location var1, int var2) {
      this.fd_1_1405.add(new C_6d_284(var1.toVector(), var2));
   }

   public void x(@NotNull Location var1) {
      this.fd_1_1405.add(new C_6d_284(var1.toVector(), -1));
   }

   public void m_6_2856(@Nullable Location var1) {
      this.fd_9_1406 = var1;
   }

   public mk m_6_R1(Object[] var1) {
      return this.fd_0_1409;
   }

   public Set m_6_R3(Object[] var1) {
      return this.fd_1_1405;
   }

   public int m_6_R4(Object[] var1) {
      return this.fd_4_1408;
   }

   public boolean m_6_2857(@NotNull Location param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/ig.a J
      // 003: lload 2
      // 004: lxor
      // 005: lstore 2
      // 006: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 009: istore 4
      // 00b: aload 0
      // 00c: getfield me/rerere/matrix/_/ig.fd_1_1405 Ljava/util/Set;
      // 00f: invokeinterface java/util/Set.size ()I 1
      // 014: iload 4
      // 016: ifne 02a
      // 019: ifne 029
      // 01c: goto 023
      // 01f: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 022: athrow
      // 023: bipush 0
      // 024: ireturn
      // 025: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 028: athrow
      // 029: bipush 0
      // 02a: istore 5
      // 02c: aload 0
      // 02d: getfield me/rerere/matrix/_/ig.fd_4_1408 I
      // 030: iload 4
      // 032: lload 2
      // 033: lconst_0
      // 034: lcmp
      // 035: ifle 0bc
      // 038: ifne 0ba
      // 03b: ifle 0b8
      // 03e: goto 045
      // 041: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 044: athrow
      // 045: aload 0
      // 046: getfield me/rerere/matrix/_/ig.fd_1_1405 Ljava/util/Set;
      // 049: invokeinterface java/util/Set.stream ()Ljava/util/stream/Stream; 1
      // 04e: aload 0
      // 04f: invokedynamic test (Lme/rerere/matrix/_/ig;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/_/ig.m_6_2861 (Lme/rerere/matrix/C__/C_6d_284;)Z, (Lme/rerere/matrix/C__/C_6d_284;)Z ]
      // 054: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 059: invokeinterface java/util/stream/Stream.findFirst ()Ljava/util/Optional; 1
      // 05e: aconst_null
      // 05f: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 062: checkcast me/rerere/matrix/C__/C_6d_284
      // 065: astore 6
      // 067: aload 0
      // 068: sipush 23874
      // 06b: ldc2_w 5253938610499653883
      // 06e: lload 2
      // 06f: lxor
      // 070: invokedynamic r (IJ)I bsm=me/rerere/matrix/_/ig.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: putfield me/rerere/matrix/_/ig.fd_4_1408 I
      // 078: aload 6
      // 07a: lload 2
      // 07b: lconst_0
      // 07c: lcmp
      // 07d: iflt 0aa
      // 080: iload 4
      // 082: ifne 0aa
      // 085: ifnull 0a8
      // 088: goto 08f
      // 08b: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08e: athrow
      // 08f: aload 6
      // 091: bipush 1
      // 092: bipush 1
      // 093: anewarray 4
      // 096: dup_x1
      // 097: swap
      // 098: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: invokevirtual me/rerere/matrix/C__/C_6d_284.m_1_2300 ([Ljava/lang/Object;)V
      // 0a1: goto 0a8
      // 0a4: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a7: athrow
      // 0a8: aload 6
      // 0aa: ifnull 0b5
      // 0ad: bipush 1
      // 0ae: goto 0b6
      // 0b1: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b4: athrow
      // 0b5: bipush 0
      // 0b6: istore 5
      // 0b8: iload 5
      // 0ba: iload 4
      // 0bc: ifne 15e
      // 0bf: ifne 14d
      // 0c2: goto 0c9
      // 0c5: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: getfield me/rerere/matrix/_/ig.fd_1_1405 Ljava/util/Set;
      // 0cd: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0d2: astore 6
      // 0d4: aload 6
      // 0d6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0db: ifeq 14d
      // 0de: aload 6
      // 0e0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e5: checkcast me/rerere/matrix/C__/C_6d_284
      // 0e8: astore 7
      // 0ea: aload 7
      // 0ec: bipush 0
      // 0ed: anewarray 4
      // 0f0: invokevirtual me/rerere/matrix/C__/C_6d_284.m_2_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0f3: aload 1
      // 0f4: invokevirtual org/bukkit/Location.toVector ()Lorg/bukkit/util/Vector;
      // 0f7: invokevirtual org/bukkit/util/Vector.equals (Ljava/lang/Object;)Z
      // 0fa: iload 4
      // 0fc: lload 2
      // 0fd: lconst_0
      // 0fe: lcmp
      // 0ff: ifle 107
      // 102: ifne 15e
      // 105: iload 4
      // 107: ifne 11c
      // 10a: goto 111
      // 10d: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 110: athrow
      // 111: ifeq 13b
      // 114: goto 11b
      // 117: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 11a: athrow
      // 11b: bipush 1
      // 11c: istore 5
      // 11e: aload 7
      // 120: bipush 1
      // 121: bipush 1
      // 122: anewarray 4
      // 125: dup_x1
      // 126: swap
      // 127: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 12a: bipush 0
      // 12b: swap
      // 12c: aastore
      // 12d: invokevirtual me/rerere/matrix/C__/C_6d_284.m_1_2300 ([Ljava/lang/Object;)V
      // 130: iload 4
      // 132: lload 2
      // 133: lconst_0
      // 134: lcmp
      // 135: iflt 15b
      // 138: ifeq 14d
      // 13b: iload 4
      // 13d: ifeq 0d4
      // 140: lload 2
      // 141: lconst_0
      // 142: lcmp
      // 143: ifle 0ea
      // 146: goto 14d
      // 149: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 14c: athrow
      // 14d: aload 0
      // 14e: getfield me/rerere/matrix/_/ig.fd_1_1405 Ljava/util/Set;
      // 151: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/_/ig.m_2_2858 (Lme/rerere/matrix/C__/C_6d_284;)Z, (Lme/rerere/matrix/C__/C_6d_284;)Z ]
      // 156: invokeinterface java/util/Set.removeIf (Ljava/util/function/Predicate;)Z 2
      // 15b: pop
      // 15c: iload 5
      // 15e: ireturn
      // try (6 -> 12): 13 me/rerere/matrix/_/ls
      // try (11 -> 17): 17 me/rerere/matrix/_/ls
      // try (21 -> 30): 31 me/rerere/matrix/_/ls
      // try (44 -> 59): 60 me/rerere/matrix/_/ls
      // try (58 -> 73): 74 me/rerere/matrix/_/ls
      // try (77 -> 80): 80 me/rerere/matrix/_/ls
      // try (85 -> 88): 89 me/rerere/matrix/_/ls
      // try (102 -> 117): 118 me/rerere/matrix/_/ls
      // try (115 -> 121): 122 me/rerere/matrix/_/ls
      // try (126 -> 145): 150 me/rerere/matrix/_/ls
   }

   @Nullable
   public Location m_h_R0() {
      return this.fd_9_1406;
   }

   public ig(mk var1) {
      long var2 = a ^ 90983672329423L;
      super();
      this.fd_1_1405 = C_17_71.m_2_659(new Object[0]);
      this.fd_4_1408 = b(27221, 1399286909976168819L ^ var2);
      this.fd_0_1409 = var1;
   }

   public void h(int var1) {
      this.fd_4_1408 = var1;
   }

   public boolean m_h_R1() {
      return this.fd_2_1407;
   }

   public void h(@NotNull PacketReceiveEvent param1, @NotNull Player param2, @NotNull PacketWrapper param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/ig.a J
      // 003: ldc2_w 139956942215077
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 126350512886359
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 943873330960
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 69202979470058
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 27022492950560
      // 024: lxor
      // 025: lstore 12
      // 027: pop2
      // 028: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 02b: istore 14
      // 02d: aload 1
      // 02e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 031: astore 15
      // 033: aload 15
      // 035: lload 6
      // 037: invokestatic me/rerere/matrix/_/la.m_0_3034 (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;J)Z
      // 03a: iload 14
      // 03c: ifeq 05d
      // 03f: ifeq 059
      // 042: goto 049
      // 045: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 048: athrow
      // 049: aload 0
      // 04a: aload 3
      // 04b: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 04e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.isOnGround ()Z
      // 051: putfield me/rerere/matrix/_/ig.fd_2_1407 Z
      // 054: return
      // 055: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 058: athrow
      // 059: aload 3
      // 05a: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 05d: iload 14
      // 05f: ifeq 10d
      // 062: ifeq 0f6
      // 065: goto 06c
      // 068: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06b: athrow
      // 06c: aload 3
      // 06d: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 070: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getPosition ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 073: astore 16
      // 075: aload 16
      // 077: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.x D
      // 07a: aload 16
      // 07c: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.y D
      // 07f: aload 16
      // 081: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.z D
      // 084: bipush 3
      // 085: anewarray 4
      // 088: dup_x2
      // 089: dup_x2
      // 08a: pop
      // 08b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 08e: bipush 2
      // 08f: swap
      // 090: aastore
      // 091: dup_x2
      // 092: dup_x2
      // 093: pop
      // 094: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 097: bipush 1
      // 098: swap
      // 099: aastore
      // 09a: dup_x2
      // 09b: dup_x2
      // 09c: pop
      // 09d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a0: bipush 0
      // 0a1: swap
      // 0a2: aastore
      // 0a3: invokestatic me/rerere/matrix/C__/C_4Q_205.m_4_R1 ([Ljava/lang/Object;)Z
      // 0a6: ifne 0b5
      // 0a9: aload 1
      // 0aa: bipush 1
      // 0ab: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.setCancelled (Z)V
      // 0ae: goto 0b5
      // 0b1: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b4: athrow
      // 0b5: aload 3
      // 0b6: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 0b9: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getYaw ()F
      // 0bc: fstore 17
      // 0be: aload 3
      // 0bf: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 0c2: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getPitch ()F
      // 0c5: fstore 18
      // 0c7: fload 17
      // 0c9: fload 18
      // 0cb: bipush 2
      // 0cc: anewarray 4
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d4: bipush 1
      // 0d5: swap
      // 0d6: aastore
      // 0d7: dup_x1
      // 0d8: swap
      // 0d9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: invokestatic me/rerere/matrix/C__/C_4Q_205.m_5_1782 ([Ljava/lang/Object;)Z
      // 0e2: ifne 0f1
      // 0e5: aload 1
      // 0e6: bipush 1
      // 0e7: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.setCancelled (Z)V
      // 0ea: goto 0f1
      // 0ed: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f0: athrow
      // 0f1: iload 14
      // 0f3: ifne 159
      // 0f6: aload 3
      // 0f7: iload 14
      // 0f9: ifeq 111
      // 0fc: goto 103
      // 0ff: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 102: athrow
      // 103: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientVehicleMove
      // 106: goto 10d
      // 109: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 10c: athrow
      // 10d: ifeq 159
      // 110: aload 3
      // 111: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientVehicleMove
      // 114: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientVehicleMove.getPosition ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 117: astore 16
      // 119: aload 16
      // 11b: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.x D
      // 11e: aload 16
      // 120: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.y D
      // 123: aload 16
      // 125: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.z D
      // 128: bipush 3
      // 129: anewarray 4
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 132: bipush 2
      // 133: swap
      // 134: aastore
      // 135: dup_x2
      // 136: dup_x2
      // 137: pop
      // 138: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13b: bipush 1
      // 13c: swap
      // 13d: aastore
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 144: bipush 0
      // 145: swap
      // 146: aastore
      // 147: invokestatic me/rerere/matrix/C__/C_4Q_205.m_4_R1 ([Ljava/lang/Object;)Z
      // 14a: ifne 159
      // 14d: aload 1
      // 14e: bipush 1
      // 14f: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.setCancelled (Z)V
      // 152: goto 159
      // 155: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 158: athrow
      // 159: aload 0
      // 15a: getfield me/rerere/matrix/_/ig.fd_9_1406 Lorg/bukkit/Location;
      // 15d: iload 14
      // 15f: ifeq 199
      // 162: ifnull 17a
      // 165: goto 16c
      // 168: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 16b: athrow
      // 16c: aload 0
      // 16d: getfield me/rerere/matrix/_/ig.fd_9_1406 Lorg/bukkit/Location;
      // 170: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 173: astore 16
      // 175: iload 14
      // 177: ifne 19b
      // 17a: new org/bukkit/Location
      // 17d: dup
      // 17e: aload 2
      // 17f: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 184: ldc2_w -1.0
      // 187: ldc2_w -1.0
      // 18a: ldc2_w -1.0
      // 18d: fconst_0
      // 18e: fconst_0
      // 18f: invokespecial org/bukkit/Location.<init> (Lorg/bukkit/World;DDDFF)V
      // 192: goto 199
      // 195: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 198: athrow
      // 199: astore 16
      // 19b: aload 15
      // 19d: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 1a0: iload 14
      // 1a2: ifeq 1bb
      // 1a5: if_acmpeq 1e5
      // 1a8: goto 1af
      // 1ab: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1ae: athrow
      // 1af: aload 15
      // 1b1: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION_AND_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 1b4: goto 1bb
      // 1b7: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1ba: athrow
      // 1bb: iload 14
      // 1bd: ifeq 1d6
      // 1c0: if_acmpeq 1e5
      // 1c3: goto 1ca
      // 1c6: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1c9: athrow
      // 1ca: aload 15
      // 1cc: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.VEHICLE_MOVE Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 1cf: goto 1d6
      // 1d2: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d5: athrow
      // 1d6: iload 14
      // 1d8: ifeq 244
      // 1db: if_acmpne 23f
      // 1de: goto 1e5
      // 1e1: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e4: athrow
      // 1e5: lload 8
      // 1e7: aload 3
      // 1e8: invokestatic me/rerere/matrix/_/la.m_6_3042 (JLme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper;)Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 1eb: astore 17
      // 1ed: aload 17
      // 1ef: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.x D
      // 1f2: dstore 18
      // 1f4: aload 17
      // 1f6: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.y D
      // 1f9: dstore 20
      // 1fb: aload 17
      // 1fd: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.z D
      // 200: dstore 22
      // 202: aload 16
      // 204: dload 18
      // 206: invokevirtual org/bukkit/Location.setX (D)V
      // 209: aload 16
      // 20b: dload 20
      // 20d: invokevirtual org/bukkit/Location.setY (D)V
      // 210: aload 16
      // 212: dload 22
      // 214: invokevirtual org/bukkit/Location.setZ (D)V
      // 217: aload 0
      // 218: aload 16
      // 21a: iload 14
      // 21c: ifeq 23b
      // 21f: lload 12
      // 221: invokevirtual me/rerere/matrix/_/ig.m_6_2857 (Lorg/bukkit/Location;J)Z
      // 224: ifeq 23f
      // 227: goto 22e
      // 22a: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 22d: athrow
      // 22e: aload 0
      // 22f: aload 16
      // 231: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 234: goto 23b
      // 237: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23a: athrow
      // 23b: putfield me/rerere/matrix/_/ig.fd_9_1406 Lorg/bukkit/Location;
      // 23e: return
      // 23f: aload 15
      // 241: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 244: iload 14
      // 246: ifeq 25f
      // 249: if_acmpeq 262
      // 24c: goto 253
      // 24f: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 252: athrow
      // 253: aload 15
      // 255: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION_AND_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 258: goto 25f
      // 25b: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 25e: athrow
      // 25f: if_acmpne 27c
      // 262: aload 3
      // 263: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 266: astore 17
      // 268: aload 16
      // 26a: aload 17
      // 26c: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getYaw ()F
      // 26f: invokevirtual org/bukkit/Location.setYaw (F)V
      // 272: aload 16
      // 274: aload 17
      // 276: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getPitch ()F
      // 279: invokevirtual org/bukkit/Location.setPitch (F)V
      // 27c: bipush 1
      // 27d: istore 17
      // 27f: aload 15
      // 281: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.VEHICLE_MOVE Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 284: if_acmpeq 294
      // 287: aload 3
      // 288: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 28b: astore 18
      // 28d: aload 18
      // 28f: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.isOnGround ()Z
      // 292: istore 17
      // 294: aload 0
      // 295: getfield me/rerere/matrix/_/ig.fd_9_1406 Lorg/bukkit/Location;
      // 298: ifnull 353
      // 29b: new org/bukkit/event/player/PlayerMoveEvent
      // 29e: dup
      // 29f: aload 2
      // 2a0: aload 0
      // 2a1: getfield me/rerere/matrix/_/ig.fd_9_1406 Lorg/bukkit/Location;
      // 2a4: aload 16
      // 2a6: invokespecial org/bukkit/event/player/PlayerMoveEvent.<init> (Lorg/bukkit/entity/Player;Lorg/bukkit/Location;Lorg/bukkit/Location;)V
      // 2a9: astore 18
      // 2ab: aload 0
      // 2ac: getfield me/rerere/matrix/_/ig.fd_0_1409 Lme/rerere/matrix/_/mk;
      // 2af: invokevirtual me/rerere/matrix/_/mk.m_h_R5 ()Lme/rerere/matrix/_/py;
      // 2b2: invokevirtual me/rerere/matrix/_/py.h ()Ljava/util/List;
      // 2b5: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2ba: astore 19
      // 2bc: aload 19
      // 2be: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2c3: ifeq 353
      // 2c6: aload 19
      // 2c8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2cd: checkcast me/rerere/matrix/_/kf
      // 2d0: astore 20
      // 2d2: aload 20
      // 2d4: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // 2d7: invokevirtual me/rerere/matrix/_/jv.m_h_R1 ()Z
      // 2da: iload 14
      // 2dc: ifeq 378
      // 2df: iload 14
      // 2e1: ifeq 308
      // 2e4: goto 2eb
      // 2e7: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2ea: athrow
      // 2eb: ifeq 34e
      // 2ee: goto 2f5
      // 2f1: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f4: athrow
      // 2f5: aload 0
      // 2f6: getfield me/rerere/matrix/_/ig.fd_0_1409 Lme/rerere/matrix/_/mk;
      // 2f9: aload 20
      // 2fb: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // 2fe: invokevirtual me/rerere/matrix/_/mk.h (Lme/rerere/matrix/_/jv;)Z
      // 301: goto 308
      // 304: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 307: athrow
      // 308: iload 14
      // 30a: ifeq 338
      // 30d: ifne 34e
      // 310: goto 317
      // 313: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 316: athrow
      // 317: aload 20
      // 319: iload 14
      // 31b: ifeq 33d
      // 31e: goto 325
      // 321: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 324: athrow
      // 325: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // 328: aload 2
      // 329: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 32e: invokevirtual me/rerere/matrix/_/jv.h (Lorg/bukkit/World;)Z
      // 331: goto 338
      // 334: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 337: athrow
      // 338: ifeq 34e
      // 33b: aload 20
      // 33d: aload 18
      // 33f: aload 0
      // 340: getfield me/rerere/matrix/_/ig.fd_9_1406 Lorg/bukkit/Location;
      // 343: aload 16
      // 345: aload 0
      // 346: getfield me/rerere/matrix/_/ig.fd_2_1407 Z
      // 349: iload 17
      // 34b: invokevirtual me/rerere/matrix/_/kf.6 (Lorg/bukkit/event/player/PlayerMoveEvent;Lorg/bukkit/Location;Lorg/bukkit/Location;ZZ)V
      // 34e: iload 14
      // 350: ifne 2bc
      // 353: getstatic me/rerere/matrix/_/rj.fd_6o_1668 Ljava/lang/String;
      // 356: iload 14
      // 358: ifeq 372
      // 35b: ifnull 41b
      // 35e: goto 365
      // 361: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 364: athrow
      // 365: aload 2
      // 366: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 36b: goto 372
      // 36e: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 371: athrow
      // 372: getstatic me/rerere/matrix/_/rj.fd_6o_1668 Ljava/lang/String;
      // 375: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 378: ifeq 41b
      // 37b: invokestatic me/rerere/matrix/_/nb.x ()J
      // 37e: aload 0
      // 37f: getfield me/rerere/matrix/_/ig.fd_6_1410 J
      // 382: lsub
      // 383: lstore 18
      // 385: invokestatic org/bukkit/Bukkit.getOnlinePlayers ()Ljava/util/Collection;
      // 388: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 38d: astore 20
      // 38f: aload 20
      // 391: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 396: ifeq 414
      // 399: aload 20
      // 39b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3a0: checkcast org/bukkit/entity/Player
      // 3a3: astore 21
      // 3a5: iload 14
      // 3a7: ifeq 42a
      // 3aa: aload 21
      // 3ac: iload 14
      // 3ae: ifeq 3d0
      // 3b1: goto 3b8
      // 3b4: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3b7: athrow
      // 3b8: invokeinterface org/bukkit/entity/Player.isOp ()Z 1
      // 3bd: ifeq 40f
      // 3c0: goto 3c7
      // 3c3: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c6: athrow
      // 3c7: aload 21
      // 3c9: goto 3d0
      // 3cc: invokestatic me/rerere/matrix/_/ig.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3cf: athrow
      // 3d0: aload 2
      // 3d1: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 3d6: lload 18
      // 3d8: aload 15
      // 3da: invokeinterface me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon.getName ()Ljava/lang/String; 1
      // 3df: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 3e2: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 3e5: lload 10
      // 3e7: bipush 4
      // 3e8: anewarray 4
      // 3eb: dup_x2
      // 3ec: dup_x2
      // 3ed: pop
      // 3ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f1: bipush 3
      // 3f2: swap
      // 3f3: aastore
      // 3f4: dup_x1
      // 3f5: swap
      // 3f6: bipush 2
      // 3f7: swap
      // 3f8: aastore
      // 3f9: dup_x2
      // 3fa: dup_x2
      // 3fb: pop
      // 3fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ff: bipush 1
      // 400: swap
      // 401: aastore
      // 402: dup_x1
      // 403: swap
      // 404: bipush 0
      // 405: swap
      // 406: aastore
      // 407: invokestatic me/rerere/matrix/_/ig.m_6_R2 ([Ljava/lang/Object;)Ljava/lang/String;
      // 40a: invokeinterface org/bukkit/entity/Player.sendMessage (Ljava/lang/String;)V 2
      // 40f: iload 14
      // 411: ifne 38f
      // 414: aload 0
      // 415: invokestatic me/rerere/matrix/_/nb.x ()J
      // 418: putfield me/rerere/matrix/_/ig.fd_6_1410 J
      // 41b: aload 0
      // 41c: aload 16
      // 41e: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 421: putfield me/rerere/matrix/_/ig.fd_9_1406 Lorg/bukkit/Location;
      // 424: aload 0
      // 425: iload 17
      // 427: putfield me/rerere/matrix/_/ig.fd_2_1407 Z
      // 42a: return
      // try (27 -> 33): 34 me/rerere/matrix/_/ls
      // try (32 -> 42): 42 me/rerere/matrix/_/ls
      // try (46 -> 49): 50 me/rerere/matrix/_/ls
      // try (56 -> 90): 91 me/rerere/matrix/_/ls
      // try (101 -> 122): 123 me/rerere/matrix/_/ls
      // try (125 -> 130): 131 me/rerere/matrix/_/ls
      // try (127 -> 134): 135 me/rerere/matrix/_/ls
      // try (142 -> 176): 177 me/rerere/matrix/_/ls
      // try (179 -> 184): 185 me/rerere/matrix/_/ls
      // try (191 -> 203): 204 me/rerere/matrix/_/ls
      // try (207 -> 212): 213 me/rerere/matrix/_/ls
      // try (211 -> 217): 218 me/rerere/matrix/_/ls
      // try (220 -> 223): 224 me/rerere/matrix/_/ls
      // try (222 -> 228): 229 me/rerere/matrix/_/ls
      // try (231 -> 234): 235 me/rerere/matrix/_/ls
      // try (250 -> 266): 267 me/rerere/matrix/_/ls
      // try (263 -> 272): 273 me/rerere/matrix/_/ls
      // try (279 -> 282): 283 me/rerere/matrix/_/ls
      // try (281 -> 287): 288 me/rerere/matrix/_/ls
      // try (337 -> 344): 345 me/rerere/matrix/_/ls
      // try (342 -> 348): 349 me/rerere/matrix/_/ls
      // try (347 -> 356): 357 me/rerere/matrix/_/ls
      // try (359 -> 362): 363 me/rerere/matrix/_/ls
      // try (361 -> 368): 369 me/rerere/matrix/_/ls
      // try (365 -> 375): 376 me/rerere/matrix/_/ls
      // try (390 -> 394): 395 me/rerere/matrix/_/ls
      // try (393 -> 399): 400 me/rerere/matrix/_/ls
      // try (420 -> 425): 426 me/rerere/matrix/_/ls
      // try (422 -> 430): 431 me/rerere/matrix/_/ls
      // try (428 -> 434): 435 me/rerere/matrix/_/ls
   }

   public static void m_6_2862(int[] var0) {
      fd_5_1411 = var0;
   }

   public static int[] m_6_2863() {
      return fd_5_1411;
   }

   static {
      int[] var10000 = new int[5];
      long var16 = a ^ 24628868357043L;
      m_6_2862(var10000);
      Cipher var18;
      Cipher var28 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var28.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[3];
      int var23 = 0;
      String var22 = "d\u008b\"\u0094\u0018ê^Ô\u0087\u009d»^Å\u0018ÝJ¡²\u0085ð=§\u0099N&8-\u0007L\u0090¶}\u0018\u009fJ½\u0082=÷½Jf×\u0006,\u009dU¸jè\u008a\u0019ê\u000b+òh\u0018ËC¶\u009e£\u009a\u008bÂ u£@Qóß\nÙ;¶\u0086½ôg\u0004";
      int var24 = "d\u008b\"\u0094\u0018ê^Ô\u0087\u009d»^Å\u0018ÝJ¡²\u0085ð=§\u0099N&8-\u0007L\u0090¶}\u0018\u009fJ½\u0082=÷½Jf×\u0006,\u009dU¸jè\u008a\u0019ê\u000b+òh\u0018ËC¶\u009e£\u009a\u008bÂ u£@Qóß\nÙ;¶\u0086½ôg\u0004"
         .length();
      char var21 = ' ';
      int var20 = -1;

      while (true) {
         byte[] var26 = var18.doFinal(var22.substring(++var20, var20 + var21).getBytes("ISO-8859-1"));
         String var35 = a(var26).intern();
         int var10001 = -1;
         var25[var23++] = var35;
         if ((var20 += var21) >= var24) {
            b = var25;
            c = new String[3];
            g = new HashMap(13);
            Cipher var5;
            Cipher var29 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
            }

            var29.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[2];
            int var8 = 0;
            String var9 = "\rÔ\u0083\n?ãÌ\u00891OØ¿\u0015¡rö";
            int var10 = "\rÔ\u0083\n?ãÌ\u00891OØ¿\u0015¡rö".length();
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
               byte var41 = -1;
               var11[var10001] = var10004;
            } while (var7 < var10);

            e = var11;
            f = new Integer[2];
            Cipher var0;
            Cipher var30 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
            }

            var30.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -3143696683308317892L;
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
            long var39 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            byte var34 = -1;
            h = var39;
            return;
         }

         var21 = var22.charAt(var20);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10173;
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
            throw new RuntimeException("me/rerere/matrix/_/ig", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ig" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14908;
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
            throw new RuntimeException("me/rerere/matrix/_/ig", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/ig" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
