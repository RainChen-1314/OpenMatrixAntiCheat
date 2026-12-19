package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix.C__.C_1q_104;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPositionAndRotation;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.util.Vector;

public final class lm {
   @NotNull
   private final C_1q_104 fd_1_1500;
   @NotNull
   private final C_1q_104 fd_9_1501 = new C_1q_104(0.0);
   @NotNull
   private final C_1q_104 fd_2_1502;
   @NotNull
   private final C_1q_104 fd_4_1503 = new C_1q_104(0.0);
   @NotNull
   private final C_1q_104 fd_0_1504 = new C_1q_104(0.0);
   @NotNull
   private final C_1q_104 fd_6_1505 = new C_1q_104(0.0F);
   private static int[] fd_5_1506;
   private static final long a = aq.a(26307908933397845L, -2477019005992011687L, MethodHandles.lookup().lookupClass()).a(180571792217314L);

   public final void h(@NotNull WrapperPlayClientPlayerPositionAndRotation param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/lm.a J
      // 003: ldc2_w 30234991206857
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 00b: istore 4
      // 00d: aload 1
      // 00e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.hasPositionChanged ()Z
      // 011: ifeq 06e
      // 014: aload 0
      // 015: getfield me/rerere/matrix/_/lm.fd_9_1501 Lme/rerere/matrix/C__/C_1q_104;
      // 018: aload 1
      // 019: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getPosition ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 01c: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.x D
      // 01f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 022: bipush 1
      // 023: anewarray 4
      // 026: dup_x1
      // 027: swap
      // 028: bipush 0
      // 029: swap
      // 02a: aastore
      // 02b: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 02e: aload 0
      // 02f: getfield me/rerere/matrix/_/lm.fd_4_1503 Lme/rerere/matrix/C__/C_1q_104;
      // 032: aload 1
      // 033: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getPosition ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 036: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.y D
      // 039: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 03c: bipush 1
      // 03d: anewarray 4
      // 040: dup_x1
      // 041: swap
      // 042: bipush 0
      // 043: swap
      // 044: aastore
      // 045: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 048: aload 0
      // 049: getfield me/rerere/matrix/_/lm.fd_0_1504 Lme/rerere/matrix/C__/C_1q_104;
      // 04c: aload 1
      // 04d: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getPosition ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 050: getfield me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d.z D
      // 053: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 056: bipush 1
      // 057: anewarray 4
      // 05a: dup_x1
      // 05b: swap
      // 05c: bipush 0
      // 05d: swap
      // 05e: aastore
      // 05f: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 062: iload 4
      // 064: ifne 0c6
      // 067: goto 06e
      // 06a: invokestatic me/rerere/matrix/_/lm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06d: athrow
      // 06e: aload 0
      // 06f: getfield me/rerere/matrix/_/lm.fd_9_1501 Lme/rerere/matrix/C__/C_1q_104;
      // 072: aload 0
      // 073: getfield me/rerere/matrix/_/lm.fd_9_1501 Lme/rerere/matrix/C__/C_1q_104;
      // 076: bipush 0
      // 077: anewarray 4
      // 07a: invokevirtual me/rerere/matrix/C__/C_1q_104.m_2_916 ([Ljava/lang/Object;)Ljava/lang/Object;
      // 07d: bipush 1
      // 07e: anewarray 4
      // 081: dup_x1
      // 082: swap
      // 083: bipush 0
      // 084: swap
      // 085: aastore
      // 086: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 089: aload 0
      // 08a: getfield me/rerere/matrix/_/lm.fd_4_1503 Lme/rerere/matrix/C__/C_1q_104;
      // 08d: aload 0
      // 08e: getfield me/rerere/matrix/_/lm.fd_4_1503 Lme/rerere/matrix/C__/C_1q_104;
      // 091: bipush 0
      // 092: anewarray 4
      // 095: invokevirtual me/rerere/matrix/C__/C_1q_104.m_2_916 ([Ljava/lang/Object;)Ljava/lang/Object;
      // 098: bipush 1
      // 099: anewarray 4
      // 09c: dup_x1
      // 09d: swap
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 0a4: aload 0
      // 0a5: getfield me/rerere/matrix/_/lm.fd_0_1504 Lme/rerere/matrix/C__/C_1q_104;
      // 0a8: aload 0
      // 0a9: getfield me/rerere/matrix/_/lm.fd_0_1504 Lme/rerere/matrix/C__/C_1q_104;
      // 0ac: bipush 0
      // 0ad: anewarray 4
      // 0b0: invokevirtual me/rerere/matrix/C__/C_1q_104.m_2_916 ([Ljava/lang/Object;)Ljava/lang/Object;
      // 0b3: bipush 1
      // 0b4: anewarray 4
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: bipush 0
      // 0ba: swap
      // 0bb: aastore
      // 0bc: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 0bf: goto 0c6
      // 0c2: invokestatic me/rerere/matrix/_/lm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c5: athrow
      // 0c6: aload 1
      // 0c7: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.hasRotationChanged ()Z
      // 0ca: ifeq 107
      // 0cd: aload 0
      // 0ce: getfield me/rerere/matrix/_/lm.fd_6_1505 Lme/rerere/matrix/C__/C_1q_104;
      // 0d1: aload 1
      // 0d2: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getYaw ()F
      // 0d5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d8: bipush 1
      // 0d9: anewarray 4
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: bipush 0
      // 0df: swap
      // 0e0: aastore
      // 0e1: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 0e4: aload 0
      // 0e5: getfield me/rerere/matrix/_/lm.fd_2_1502 Lme/rerere/matrix/C__/C_1q_104;
      // 0e8: aload 1
      // 0e9: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getPitch ()F
      // 0ec: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ef: bipush 1
      // 0f0: anewarray 4
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: bipush 0
      // 0f6: swap
      // 0f7: aastore
      // 0f8: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 0fb: iload 4
      // 0fd: ifne 144
      // 100: goto 107
      // 103: invokestatic me/rerere/matrix/_/lm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 106: athrow
      // 107: aload 0
      // 108: getfield me/rerere/matrix/_/lm.fd_6_1505 Lme/rerere/matrix/C__/C_1q_104;
      // 10b: aload 0
      // 10c: getfield me/rerere/matrix/_/lm.fd_6_1505 Lme/rerere/matrix/C__/C_1q_104;
      // 10f: bipush 0
      // 110: anewarray 4
      // 113: invokevirtual me/rerere/matrix/C__/C_1q_104.m_2_916 ([Ljava/lang/Object;)Ljava/lang/Object;
      // 116: bipush 1
      // 117: anewarray 4
      // 11a: dup_x1
      // 11b: swap
      // 11c: bipush 0
      // 11d: swap
      // 11e: aastore
      // 11f: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 122: aload 0
      // 123: getfield me/rerere/matrix/_/lm.fd_2_1502 Lme/rerere/matrix/C__/C_1q_104;
      // 126: aload 0
      // 127: getfield me/rerere/matrix/_/lm.fd_2_1502 Lme/rerere/matrix/C__/C_1q_104;
      // 12a: bipush 0
      // 12b: anewarray 4
      // 12e: invokevirtual me/rerere/matrix/C__/C_1q_104.m_2_916 ([Ljava/lang/Object;)Ljava/lang/Object;
      // 131: bipush 1
      // 132: anewarray 4
      // 135: dup_x1
      // 136: swap
      // 137: bipush 0
      // 138: swap
      // 139: aastore
      // 13a: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 13d: goto 144
      // 140: invokestatic me/rerere/matrix/_/lm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 143: athrow
      // 144: aload 0
      // 145: getfield me/rerere/matrix/_/lm.fd_1_1500 Lme/rerere/matrix/C__/C_1q_104;
      // 148: aload 1
      // 149: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.isOnGround ()Z
      // 14c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 14f: bipush 1
      // 150: anewarray 4
      // 153: dup_x1
      // 154: swap
      // 155: bipush 0
      // 156: swap
      // 157: aastore
      // 158: invokevirtual me/rerere/matrix/C__/C_1q_104.m_6_R0 ([Ljava/lang/Object;)V
      // 15b: return
      // try (6 -> 53): 54 me/rerere/matrix/_/ls
      // try (9 -> 101): 102 me/rerere/matrix/_/ls
      // try (104 -> 135): 136 me/rerere/matrix/_/ls
      // try (107 -> 168): 169 me/rerere/matrix/_/ls
   }

   public final double m_6_3072(@NotNull Vector var1) {
      double var2 = var1.getX() - ((Number)this.fd_9_1501.m_2_916(new Object[0])).doubleValue();
      double var4 = var1.getY() - ((Number)this.fd_4_1503.m_2_916(new Object[0])).doubleValue();
      double var6 = var1.getZ() - ((Number)this.fd_0_1504.m_2_916(new Object[0])).doubleValue();
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   @NotNull
   public final C_1q_104 m_6_3073(Object[] var1) {
      return this.fd_1_1500;
   }

   @NotNull
   public final C_1q_104 m_5_3074(Object[] var1) {
      return this.fd_6_1505;
   }

   @NotNull
   public final C_1q_104 m_2_3075(Object[] var1) {
      return this.fd_9_1501;
   }

   @NotNull
   public final C_1q_104 m_1_3076(Object[] var1) {
      return this.fd_2_1502;
   }

   @NotNull
   public final C_1q_104 m_0_3077(Object[] var1) {
      return this.fd_4_1503;
   }

   public lm() {
      this.fd_2_1502 = new C_1q_104(0.0F);
      this.fd_1_1500 = new C_1q_104(false);
   }

   @NotNull
   public final C_1q_104 m_4_3078(Object[] var1) {
      return this.fd_0_1504;
   }

   public static void m_6_3079(int[] var0) {
      fd_5_1506 = var0;
   }

   public static int[] m_6_3080() {
      return fd_5_1506;
   }

   static {
      if (m_6_3080() == null) {
         m_6_3079(new int[2]);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
