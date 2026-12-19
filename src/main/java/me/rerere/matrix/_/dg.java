package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_0E_15;
import me.rerere.matrix.C__.C_0N_24;
import me.rerere.matrix.C__.C_0b_39;
import me.rerere.matrix.misc.compatibility.Mainthread;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.pose.EntityPose;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityType;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.resources.ResourceLocation;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes;
import me.rerere.matrix.thirdparty.io.github.retrooper.packetevents.util.SpigotConversionUtil;
import me.rerere.matrix.thirdparty.kotlin.time.Duration;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public final class dg {
   @NotNull
   private final EntityType fd_6_1190;
   @NotNull
   private Vector fd_6y_1191;
   private long fd_4_1192;
   @Nullable
   private C_0E_15 fd_0_1193;
   @Nullable
   private Integer fd_6g_1194;
   private int fd_2_1195;
   private int fd_3_1196;
   private final int fd_5_1197;
   @NotNull
   private final mk fd_6x_1198;
   @NotNull
   private C_0E_15 fd_6C_1199;
   private long fd_7_1200;
   @NotNull
   private EntityPose fd_8_1201;
   @NotNull
   private final Map fd_9_1202;
   private static String fd_1_1203;
   private static final long a = aq.a(6683079925668267954L, 7277497163964402254L, MethodHandles.lookup().lookupClass()).a(125898341042544L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 75390640151023L;
      long var3 = var1 ^ 46374793380133L;
      int var10000 = this.fd_5_1197;
      ResourceLocation var10002 = this.fd_6_1190.getName();
      Integer var10003 = this.fd_6g_1194;
      Object[] var10006 = new Object[]{null, var3, var10002, var10003, this.m_6_R2(new Object[0]).name()};
      var10006[0] = var10000;
      return m_2_R1(var10006);
   }

   public final void m_6_R0(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic me/rerere/matrix/_/dg.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 83997056836574
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 129605057447283
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 91379708484796
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 25406714158241
      // 02c: lxor
      // 02d: lstore 10
      // 02f: pop2
      // 030: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 033: istore 12
      // 035: aload 0
      // 036: getfield me/rerere/matrix/_/dg.fd_6C_1199 Lme/rerere/matrix/C__/C_0E_15;
      // 039: aload 0
      // 03a: getfield me/rerere/matrix/_/dg.fd_0_1193 Lme/rerere/matrix/C__/C_0E_15;
      // 03d: ifnonnull 048
      // 040: bipush 1
      // 041: goto 049
      // 044: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 047: athrow
      // 048: bipush 0
      // 049: lload 6
      // 04b: bipush 2
      // 04c: anewarray 4
      // 04f: dup_x2
      // 050: dup_x2
      // 051: pop
      // 052: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 055: bipush 1
      // 056: swap
      // 057: aastore
      // 058: dup_x1
      // 059: swap
      // 05a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 05d: bipush 0
      // 05e: swap
      // 05f: aastore
      // 060: invokevirtual me/rerere/matrix/C__/C_0E_15.m_2_211 ([Ljava/lang/Object;)V
      // 063: iload 12
      // 065: ifne 0b9
      // 068: aload 0
      // 069: getfield me/rerere/matrix/_/dg.fd_0_1193 Lme/rerere/matrix/C__/C_0E_15;
      // 06c: dup
      // 06d: ifnull 0b8
      // 070: goto 077
      // 073: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 076: athrow
      // 077: astore 15
      // 079: bipush 0
      // 07a: istore 16
      // 07c: aload 15
      // 07e: bipush 1
      // 07f: lload 6
      // 081: bipush 2
      // 082: anewarray 4
      // 085: dup_x2
      // 086: dup_x2
      // 087: pop
      // 088: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08b: bipush 1
      // 08c: swap
      // 08d: aastore
      // 08e: dup_x1
      // 08f: swap
      // 090: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 093: bipush 0
      // 094: swap
      // 095: aastore
      // 096: invokevirtual me/rerere/matrix/C__/C_0E_15.m_2_211 ([Ljava/lang/Object;)V
      // 099: aload 0
      // 09a: getfield me/rerere/matrix/_/dg.fd_6C_1199 Lme/rerere/matrix/C__/C_0E_15;
      // 09d: aload 15
      // 09f: lload 10
      // 0a1: bipush 1
      // 0a2: anewarray 4
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ab: bipush 0
      // 0ac: swap
      // 0ad: aastore
      // 0ae: invokevirtual me/rerere/matrix/C__/C_0E_15.m_6_209 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 0b1: invokevirtual me/rerere/matrix/C__/C_0E_15.m_6_210 (Lme/rerere/matrix/_/sb;)V
      // 0b4: nop
      // 0b5: goto 0ba
      // 0b8: pop
      // 0b9: nop
      // 0ba: aload 0
      // 0bb: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 0be: iload 12
      // 0c0: lload 2
      // 0c1: lconst_0
      // 0c2: lcmp
      // 0c3: ifle 0ca
      // 0c6: ifne 0e5
      // 0c9: bipush 0
      // 0ca: anewarray 4
      // 0cd: invokevirtual me/rerere/matrix/_/mk.m_4_R0 ([Ljava/lang/Object;)Z
      // 0d0: ifeq 162
      // 0d3: goto 0da
      // 0d6: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0d9: athrow
      // 0da: aload 0
      // 0db: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 0de: goto 0e5
      // 0e1: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0e4: athrow
      // 0e5: invokevirtual me/rerere/matrix/_/mk.m_h_R15 ()Lme/rerere/matrix/_/lm;
      // 0e8: aload 0
      // 0e9: getfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 0ec: invokevirtual me/rerere/matrix/_/lm.m_6_3072 (Lorg/bukkit/util/Vector;)D
      // 0ef: dstore 13
      // 0f1: lload 2
      // 0f2: lconst_0
      // 0f3: lcmp
      // 0f4: ifle 15b
      // 0f7: dload 13
      // 0f9: ldc2_w 16.0
      // 0fc: dcmpg
      // 0fd: ifge 162
      // 100: aload 0
      // 101: lload 4
      // 103: bipush 1
      // 104: anewarray 4
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: invokevirtual me/rerere/matrix/_/dg.m_6_R4 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 113: aload 0
      // 114: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 117: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 11a: lload 8
      // 11c: dup2_x1
      // 11d: pop2
      // 11e: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/particle/type/ParticleTypes.COMPOSTER Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/particle/type/ParticleType;
      // 121: dconst_0
      // 122: bipush 4
      // 123: aconst_null
      // 124: bipush 7
      // 126: anewarray 4
      // 129: dup_x1
      // 12a: swap
      // 12b: bipush 6
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x1
      // 130: swap
      // 131: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 134: bipush 5
      // 135: swap
      // 136: aastore
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13d: bipush 4
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: bipush 3
      // 143: swap
      // 144: aastore
      // 145: dup_x1
      // 146: swap
      // 147: bipush 2
      // 148: swap
      // 149: aastore
      // 14a: dup_x2
      // 14b: dup_x2
      // 14c: pop
      // 14d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 150: bipush 1
      // 151: swap
      // 152: aastore
      // 153: dup_x1
      // 154: swap
      // 155: bipush 0
      // 156: swap
      // 157: aastore
      // 158: invokestatic me/rerere/matrix/C__/C_1v_109.m_6_R0 ([Ljava/lang/Object;)V
      // 15b: goto 162
      // 15e: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 161: athrow
      // 162: return
      // try (32 -> 39): 39 java/lang/IllegalArgumentException
      // try (42 -> 65): 66 java/lang/IllegalArgumentException
      // try (109 -> 121): 122 java/lang/IllegalArgumentException
      // try (117 -> 126): 127 java/lang/IllegalArgumentException
      // try (134 -> 207): 208 java/lang/IllegalArgumentException
   }

   @NotNull
   public final sb m_2_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 110594242752196L;
      long var6 = var2 ^ 113454782443757L;
      Vector var8 = this.fd_6y_1191;
      boolean var9 = false;
      float var10001 = C_0b_39.m_2_393(this.fd_6_1190, this.fd_8_1201, var4);
      Object[] var10004 = new Object[]{null, null, C_0b_39.m_6_392(this.fd_6_1190, var6, this.fd_8_1201)};
      var10004[1] = var10001;
      var10004[0] = var8;
      return sb.m_0_R1(var10004);
   }

   public final int z() {
      return this.fd_2_1195;
   }

   @NotNull
   public final Vector m_6_R1(Object[] var1) {
      return this.fd_6y_1191;
   }

   @NotNull
   public final EntityPose m_6_R2(Object[] var1) {
      return this.fd_8_1201;
   }

   public final int m_6_R3(Object[] var1) {
      return this.fd_3_1196;
   }

   public final void h(@NotNull WrapperPlayServerEntityMetadata param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/dg.a J
      // 003: ldc2_w 131458028588662
      // 006: lxor
      // 007: lstore 2
      // 008: aload 1
      // 009: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata.getEntityMetadata ()Ljava/util/List;
      // 00c: checkcast java/lang/Iterable
      // 00f: astore 5
      // 011: bipush 0
      // 012: istore 6
      // 014: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 017: aload 5
      // 019: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 01e: astore 7
      // 020: istore 4
      // 022: aload 7
      // 024: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 029: ifeq 104
      // 02c: aload 7
      // 02e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 033: astore 8
      // 035: aload 8
      // 037: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData
      // 03a: astore 9
      // 03c: bipush 0
      // 03d: istore 10
      // 03f: iload 4
      // 041: ifeq 105
      // 044: aload 9
      // 046: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.getIndex ()I
      // 049: iload 4
      // 04b: ifeq 093
      // 04e: goto 055
      // 051: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 054: athrow
      // 055: ifeq 087
      // 058: goto 05f
      // 05b: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 05e: athrow
      // 05f: aload 9
      // 061: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.getIndex ()I
      // 064: sipush 24284
      // 067: ldc2_w 8311013195863124447
      // 06a: lload 2
      // 06b: lxor
      // 06c: invokedynamic g (IJ)I bsm=me/rerere/matrix/_/dg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: iload 4
      // 073: ifeq 0ac
      // 076: goto 07d
      // 079: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 07c: athrow
      // 07d: if_icmpne 0fd
      // 080: goto 087
      // 083: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 086: athrow
      // 087: aload 9
      // 089: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.getIndex ()I
      // 08c: goto 093
      // 08f: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 092: athrow
      // 093: iload 4
      // 095: ifeq 0c5
      // 098: sipush 32634
      // 09b: ldc2_w 9003958718193453176
      // 09e: lload 2
      // 09f: lxor
      // 0a0: invokedynamic g (IJ)I bsm=me/rerere/matrix/_/dg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: goto 0ac
      // 0a8: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0ab: athrow
      // 0ac: if_icmpne 0ec
      // 0af: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 0b2: invokevirtual me/rerere/matrix/_/q.h ()Lme/rerere/matrix/_/w;
      // 0b5: getstatic me/rerere/matrix/_/w.salt Lme/rerere/matrix/_/w;
      // 0b8: checkcast java/lang/Enum
      // 0bb: invokevirtual me/rerere/matrix/_/w.compareTo (Ljava/lang/Enum;)I
      // 0be: goto 0c5
      // 0c1: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0c4: athrow
      // 0c5: iflt 0ec
      // 0c8: aload 0
      // 0c9: aload 9
      // 0cb: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.getValue ()Ljava/lang/Object;
      // 0ce: dup
      // 0cf: sipush 17422
      // 0d2: ldc2_w 6958316781871044267
      // 0d5: lload 2
      // 0d6: lxor
      // 0d7: invokedynamic v (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/dg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 0df: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/pose/EntityPose
      // 0e2: putfield me/rerere/matrix/_/dg.fd_8_1201 Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/pose/EntityPose;
      // 0e5: goto 0ec
      // 0e8: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 0f0: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 0f3: aload 0
      // 0f4: aload 1
      // 0f5: invokedynamic run (Lme/rerere/matrix/_/dg;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/rerere/matrix/_/dg.m_6_2587 (Lme/rerere/matrix/_/dg;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata;)V, ()V ]
      // 0fa: invokestatic me/rerere/matrix/misc/compatibility/Mainthread.executeOnEventLoop (Lorg/bukkit/entity/Player;Ljava/lang/Runnable;)V
      // 0fd: nop
      // 0fe: nop
      // 0ff: iload 4
      // 101: ifne 022
      // 104: nop
      // 105: return
      // try (26 -> 32): 33 java/lang/IllegalArgumentException
      // try (28 -> 36): 37 java/lang/IllegalArgumentException
      // try (35 -> 48): 49 java/lang/IllegalArgumentException
      // try (39 -> 52): 53 java/lang/IllegalArgumentException
      // try (51 -> 57): 58 java/lang/IllegalArgumentException
      // try (60 -> 67): 68 java/lang/IllegalArgumentException
      // try (70 -> 76): 77 java/lang/IllegalArgumentException
      // try (79 -> 92): 93 java/lang/IllegalArgumentException
   }

   public dg(int var1, @NotNull EntityType var2, @NotNull mk var3, @NotNull Vector var4) {
      long var5 = a ^ 135569463984318L;
      long var7 = var5 ^ 775553012756L;
      long var9 = var5 ^ 3362556938813L;
      super();
      this.fd_5_1197 = var1;
      this.fd_6_1190 = var2;
      this.fd_6x_1198 = var3;
      this.fd_7_1200 = Duration.Companion.getZERO_UwyO8pc/* $VF was: getZERO-UwyO8pc */();
      this.fd_4_1192 = Duration.Companion.getZERO_UwyO8pc/* $VF was: getZERO-UwyO8pc */();
      this.fd_8_1201 = EntityPose.STANDING;
      this.fd_9_1202 = new LinkedHashMap();
      this.fd_6y_1191 = var4;
      float var10002 = C_0b_39.m_2_393(this.fd_6_1190, this.fd_8_1201, var7);
      Object[] var10005 = new Object[]{null, null, C_0b_39.m_6_392(this.fd_6_1190, var9, this.fd_8_1201)};
      var10005[1] = var10002;
      var10005[0] = var4;
      sb var11 = sb.m_0_R1(var10005);
      EntityType var12 = this.fd_6_1190;
      Vector var10001 = this.fd_6y_1191;
      var10002 = C_0b_39.m_2_393(this.fd_6_1190, this.fd_8_1201, var7);
      var10005 = new Object[]{null, null, C_0b_39.m_6_392(this.fd_6_1190, var9, this.fd_8_1201)};
      var10005[1] = var10002;
      var10005[0] = var10001;
      sb var13 = sb.m_0_R1(var10005);
      this.fd_6C_1199 = new C_0E_15(var11, var13, var12);
      Mainthread.executeOnEventLoop(this.fd_6x_1198.z(), () -> {
         long var1x = a ^ 33416738641496L;
         long var3x = var1x ^ 34023474791309L;
         int var5x = sb.m_6_3533();
         Entity var6 = SpigotConversionUtil.getEntityById(this.fd_6x_1198.z().getWorld(), this.fd_5_1197);

         label35: {
            label39: {
               Entity var10000;
               label33: {
                  try {
                     var10000 = var6;
                     if (var5x != 0) {
                        break label33;
                     }

                     if (var6 == null) {
                        break label39;
                     }
                  } catch (IllegalArgumentException var12x) {
                     throw a(var12x);
                  }

                  var10000 = var6;
               }

               Entity var7x = var10000;
               boolean var8 = false;

               try {
                  C_0N_24.fd_2_77.m_6_274(var7x, var3x);
                  if (var5x == 0) {
                     break label35;
                  }
               } catch (IllegalArgumentException var11x) {
                  throw a(var11x);
               }
            }

            try {
               ;
            } catch (IllegalArgumentException var10) {
               throw a(var10);
            }
         }

         try {
            ;
         } catch (IllegalArgumentException var9x) {
            throw a(var9x);
         }
      });
   }

   public final void h(@NotNull WrapperPlayServerUpdateAttributes param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/dg.a J
      // 003: ldc2_w 46802709111829
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 106899921718158
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 60389363897689
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 01b: istore 8
      // 01d: aload 1
      // 01e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes.getEntityId ()I
      // 021: iload 8
      // 023: ifeq 03c
      // 026: aload 0
      // 027: getfield me/rerere/matrix/_/dg.fd_5_1197 I
      // 02a: if_icmpne 03f
      // 02d: goto 034
      // 030: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 033: athrow
      // 034: bipush 1
      // 035: goto 03c
      // 038: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 03b: athrow
      // 03c: goto 040
      // 03f: bipush 0
      // 040: ifne 081
      // 043: bipush 0
      // 044: istore 10
      // 046: aload 1
      // 047: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes.getEntityId ()I
      // 04a: lload 4
      // 04c: dup2_x1
      // 04d: pop2
      // 04e: aload 0
      // 04f: getfield me/rerere/matrix/_/dg.fd_5_1197 I
      // 052: bipush 3
      // 053: anewarray 4
      // 056: dup_x1
      // 057: swap
      // 058: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05b: bipush 2
      // 05c: swap
      // 05d: aastore
      // 05e: dup_x1
      // 05f: swap
      // 060: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 063: bipush 1
      // 064: swap
      // 065: aastore
      // 066: dup_x2
      // 067: dup_x2
      // 068: pop
      // 069: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06c: bipush 0
      // 06d: swap
      // 06e: aastore
      // 06f: invokestatic me/rerere/matrix/_/dg.m_6_R6 ([Ljava/lang/Object;)Ljava/lang/String;
      // 072: astore 10
      // 074: new java/lang/IllegalArgumentException
      // 077: dup
      // 078: aload 10
      // 07a: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 07d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 080: athrow
      // 081: aload 1
      // 082: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes.getProperties ()Ljava/util/List;
      // 085: checkcast java/lang/Iterable
      // 088: astore 9
      // 08a: bipush 0
      // 08b: istore 10
      // 08d: aload 9
      // 08f: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 094: astore 11
      // 096: aload 11
      // 098: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 09d: ifeq 1a9
      // 0a0: aload 11
      // 0a2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a7: astore 12
      // 0a9: aload 12
      // 0ab: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes$Property
      // 0ae: astore 13
      // 0b0: bipush 0
      // 0b1: istore 14
      // 0b3: aload 0
      // 0b4: getfield me/rerere/matrix/_/dg.fd_9_1202 Ljava/util/Map;
      // 0b7: astore 15
      // 0b9: aload 13
      // 0bb: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes$Property.getAttribute ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/attribute/Attribute;
      // 0be: astore 16
      // 0c0: bipush 0
      // 0c1: istore 17
      // 0c3: aload 15
      // 0c5: aload 16
      // 0c7: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0cc: astore 18
      // 0ce: iload 8
      // 0d0: ifeq 1aa
      // 0d3: aload 18
      // 0d5: ifnonnull 10d
      // 0d8: goto 0df
      // 0db: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0de: athrow
      // 0df: bipush 0
      // 0e0: istore 19
      // 0e2: new me/rerere/matrix/C__/C_4r_233
      // 0e5: dup
      // 0e6: aload 13
      // 0e8: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes$Property.getAttribute ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/attribute/Attribute;
      // 0eb: aload 13
      // 0ed: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes$Property.getValue ()D
      // 0f0: new java/util/ArrayList
      // 0f3: dup
      // 0f4: invokespecial java/util/ArrayList.<init> ()V
      // 0f7: invokespecial me/rerere/matrix/C__/C_4r_233.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/attribute/Attribute;DLjava/util/ArrayList;)V
      // 0fa: astore 19
      // 0fc: aload 15
      // 0fe: aload 16
      // 100: aload 19
      // 102: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 107: pop
      // 108: aload 19
      // 10a: goto 10f
      // 10d: aload 18
      // 10f: nop
      // 110: checkcast me/rerere/matrix/C__/C_4r_233
      // 113: astore 20
      // 115: aload 20
      // 117: aload 13
      // 119: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes$Property.getValue ()D
      // 11c: bipush 1
      // 11d: anewarray 4
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 126: bipush 0
      // 127: swap
      // 128: aastore
      // 129: invokevirtual me/rerere/matrix/C__/C_4r_233.m_6_R5 ([Ljava/lang/Object;)V
      // 12c: aload 20
      // 12e: bipush 0
      // 12f: anewarray 4
      // 132: invokevirtual me/rerere/matrix/C__/C_4r_233.m_6_R4 ([Ljava/lang/Object;)Ljava/util/ArrayList;
      // 135: invokevirtual java/util/ArrayList.clear ()V
      // 138: aload 13
      // 13a: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes$Property.getModifiers ()Ljava/util/List;
      // 13d: checkcast java/lang/Iterable
      // 140: astore 15
      // 142: bipush 0
      // 143: istore 16
      // 145: aload 15
      // 147: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 14c: astore 17
      // 14e: aload 17
      // 150: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 155: ifeq 18d
      // 158: aload 17
      // 15a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 15f: astore 18
      // 161: aload 18
      // 163: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerUpdateAttributes$PropertyModifier
      // 166: astore 19
      // 168: bipush 0
      // 169: istore 21
      // 16b: aload 20
      // 16d: bipush 0
      // 16e: anewarray 4
      // 171: invokevirtual me/rerere/matrix/C__/C_4r_233.m_6_R4 ([Ljava/lang/Object;)Ljava/util/ArrayList;
      // 174: aload 19
      // 176: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 179: pop
      // 17a: nop
      // 17b: nop
      // 17c: iload 8
      // 17e: ifeq 1a4
      // 181: iload 8
      // 183: ifne 14e
      // 186: goto 18d
      // 189: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 18c: athrow
      // 18d: nop
      // 18e: aload 20
      // 190: lload 6
      // 192: bipush 1
      // 193: anewarray 4
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19c: bipush 0
      // 19d: swap
      // 19e: aastore
      // 19f: invokevirtual me/rerere/matrix/C__/C_4r_233.m_2_R2 ([Ljava/lang/Object;)V
      // 1a2: nop
      // 1a3: nop
      // 1a4: iload 8
      // 1a6: ifne 096
      // 1a9: nop
      // 1aa: return
      // try (16 -> 23): 24 java/lang/IllegalArgumentException
      // try (20 -> 27): 28 java/lang/IllegalArgumentException
      // try (103 -> 107): 108 java/lang/IllegalArgumentException
      // try (172 -> 185): 186 java/lang/IllegalArgumentException
   }

   public final void h(@Nullable Integer var1) {
      this.fd_6g_1194 = var1;
   }

   public final void h(double param1, double param3, double param5, boolean param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/dg.a J
      // 003: ldc2_w 53110797008128
      // 006: lxor
      // 007: lstore 8
      // 009: lload 8
      // 00b: dup2
      // 00c: ldc2_w 125199265256791
      // 00f: lxor
      // 010: lstore 10
      // 012: dup2
      // 013: ldc2_w 23612783396702
      // 016: lxor
      // 017: lstore 12
      // 019: dup2
      // 01a: ldc2_w 83244938815914
      // 01d: lxor
      // 01e: lstore 14
      // 020: dup2
      // 021: ldc2_w 11025956829244
      // 024: lxor
      // 025: lstore 16
      // 027: dup2
      // 028: ldc2_w 85794773612577
      // 02b: lxor
      // 02c: lstore 18
      // 02e: dup2
      // 02f: ldc2_w 79231468779395
      // 032: lxor
      // 033: lstore 20
      // 035: pop2
      // 036: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 039: istore 22
      // 03b: aload 0
      // 03c: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 03f: invokevirtual me/rerere/matrix/_/mk.m_h_R15 ()Lme/rerere/matrix/_/lm;
      // 042: aload 0
      // 043: getfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 046: invokevirtual me/rerere/matrix/_/lm.m_6_3072 (Lorg/bukkit/util/Vector;)D
      // 049: dstore 23
      // 04b: iload 7
      // 04d: ifeq 08f
      // 050: aload 0
      // 051: getfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 054: astore 25
      // 056: aload 25
      // 058: aload 25
      // 05a: invokevirtual org/bukkit/util/Vector.getX ()D
      // 05d: dload 1
      // 05e: dadd
      // 05f: invokevirtual org/bukkit/util/Vector.setX (D)Lorg/bukkit/util/Vector;
      // 062: pop
      // 063: aload 0
      // 064: getfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 067: astore 25
      // 069: aload 25
      // 06b: aload 25
      // 06d: invokevirtual org/bukkit/util/Vector.getY ()D
      // 070: dload 3
      // 071: dadd
      // 072: invokevirtual org/bukkit/util/Vector.setY (D)Lorg/bukkit/util/Vector;
      // 075: pop
      // 076: aload 0
      // 077: getfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 07a: astore 25
      // 07c: aload 25
      // 07e: aload 25
      // 080: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 083: dload 5
      // 085: dadd
      // 086: invokevirtual org/bukkit/util/Vector.setZ (D)Lorg/bukkit/util/Vector;
      // 089: pop
      // 08a: iload 22
      // 08c: ifne 0a5
      // 08f: aload 0
      // 090: new org/bukkit/util/Vector
      // 093: dup
      // 094: dload 1
      // 095: dload 3
      // 096: dload 5
      // 098: invokespecial org/bukkit/util/Vector.<init> (DDD)V
      // 09b: putfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 09e: goto 0a5
      // 0a1: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0a4: athrow
      // 0a5: aload 0
      // 0a6: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 0a9: invokevirtual me/rerere/matrix/_/mk.m_h_R15 ()Lme/rerere/matrix/_/lm;
      // 0ac: aload 0
      // 0ad: getfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 0b0: invokevirtual me/rerere/matrix/_/lm.m_6_3072 (Lorg/bukkit/util/Vector;)D
      // 0b3: dstore 25
      // 0b5: iload 22
      // 0b7: ifeq 18e
      // 0ba: dload 25
      // 0bc: dload 23
      // 0be: dcmpl
      // 0bf: ifle 16f
      // 0c2: goto 0c9
      // 0c5: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 0cd: bipush 0
      // 0ce: anewarray 4
      // 0d1: invokevirtual me/rerere/matrix/_/mk.m_6_R6 ([Ljava/lang/Object;)J
      // 0d4: aload 0
      // 0d5: getfield me/rerere/matrix/_/dg.fd_7_1200 J
      // 0d8: invokestatic me/rerere/matrix/thirdparty/kotlin/time/Duration.minus-LRDsOJo (JJ)J
      // 0db: lstore 27
      // 0dd: iload 22
      // 0df: ifeq 18e
      // 0e2: lload 27
      // 0e4: getstatic me/rerere/matrix/thirdparty/kotlin/time/Duration.Companion Lme/rerere/matrix/thirdparty/kotlin/time/Duration$Companion;
      // 0e7: pop
      // 0e8: sipush 16972
      // 0eb: ldc2_w 3498674747395819066
      // 0ee: lload 8
      // 0f0: lxor
      // 0f1: invokedynamic g (IJ)I bsm=me/rerere/matrix/_/dg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: getstatic me/rerere/matrix/thirdparty/kotlin/time/DurationUnit.MILLISECONDS Lme/rerere/matrix/thirdparty/kotlin/time/DurationUnit;
      // 0f9: invokestatic me/rerere/matrix/thirdparty/kotlin/time/DurationKt.toDuration (ILme/rerere/matrix/thirdparty/kotlin/time/DurationUnit;)J
      // 0fc: invokestatic me/rerere/matrix/thirdparty/kotlin/time/Duration.compareTo-LRDsOJo (JJ)I
      // 0ff: ifle 16f
      // 102: goto 109
      // 105: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 108: athrow
      // 109: aload 0
      // 10a: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 10d: bipush 0
      // 10e: anewarray 4
      // 111: invokevirtual me/rerere/matrix/_/mk.m_6_R6 ([Ljava/lang/Object;)J
      // 114: aload 0
      // 115: getfield me/rerere/matrix/_/dg.fd_7_1200 J
      // 118: invokestatic me/rerere/matrix/thirdparty/kotlin/time/Duration.div-LRDsOJo (JJ)D
      // 11b: dstore 29
      // 11d: iload 22
      // 11f: ifeq 18e
      // 122: dload 29
      // 124: ldc2_w 3.0
      // 127: dcmpl
      // 128: ifle 16f
      // 12b: goto 132
      // 12e: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 131: athrow
      // 132: aload 0
      // 133: aload 0
      // 134: getfield me/rerere/matrix/_/dg.fd_3_1196 I
      // 137: lload 27
      // 139: getstatic me/rerere/matrix/thirdparty/kotlin/time/Duration.Companion Lme/rerere/matrix/thirdparty/kotlin/time/Duration$Companion;
      // 13c: pop
      // 13d: sipush 5326
      // 140: ldc2_w 8282032019558568121
      // 143: lload 8
      // 145: lxor
      // 146: invokedynamic g (IJ)I bsm=me/rerere/matrix/_/dg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: getstatic me/rerere/matrix/thirdparty/kotlin/time/DurationUnit.MILLISECONDS Lme/rerere/matrix/thirdparty/kotlin/time/DurationUnit;
      // 14e: invokestatic me/rerere/matrix/thirdparty/kotlin/time/DurationKt.toDuration (ILme/rerere/matrix/thirdparty/kotlin/time/DurationUnit;)J
      // 151: invokestatic me/rerere/matrix/thirdparty/kotlin/time/Duration.div-LRDsOJo (JJ)D
      // 154: invokestatic java/lang/Math.ceil (D)D
      // 157: d2i
      // 158: iadd
      // 159: putfield me/rerere/matrix/_/dg.fd_3_1196 I
      // 15c: aload 0
      // 15d: aload 0
      // 15e: getfield me/rerere/matrix/_/dg.fd_3_1196 I
      // 161: bipush 5
      // 162: invokestatic java/lang/Math.min (II)I
      // 165: putfield me/rerere/matrix/_/dg.fd_3_1196 I
      // 168: goto 16f
      // 16b: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 16e: athrow
      // 16f: aload 0
      // 170: aload 0
      // 171: getfield me/rerere/matrix/_/dg.fd_7_1200 J
      // 174: putfield me/rerere/matrix/_/dg.fd_4_1192 J
      // 177: aload 0
      // 178: aload 0
      // 179: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 17c: bipush 0
      // 17d: anewarray 4
      // 180: invokevirtual me/rerere/matrix/_/mk.m_6_R6 ([Ljava/lang/Object;)J
      // 183: putfield me/rerere/matrix/_/dg.fd_7_1200 J
      // 186: aload 0
      // 187: aload 0
      // 188: getfield me/rerere/matrix/_/dg.fd_6C_1199 Lme/rerere/matrix/C__/C_0E_15;
      // 18b: putfield me/rerere/matrix/_/dg.fd_0_1193 Lme/rerere/matrix/C__/C_0E_15;
      // 18e: aload 0
      // 18f: aload 0
      // 190: getfield me/rerere/matrix/_/dg.fd_0_1193 Lme/rerere/matrix/C__/C_0E_15;
      // 193: dup
      // 194: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 197: lload 18
      // 199: bipush 1
      // 19a: anewarray 4
      // 19d: dup_x2
      // 19e: dup_x2
      // 19f: pop
      // 1a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a3: bipush 0
      // 1a4: swap
      // 1a5: aastore
      // 1a6: invokevirtual me/rerere/matrix/C__/C_0E_15.m_6_209 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 1a9: astore 27
      // 1ab: aload 0
      // 1ac: getfield me/rerere/matrix/_/dg.fd_6_1190 Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;
      // 1af: astore 28
      // 1b1: aload 0
      // 1b2: getfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 1b5: aload 0
      // 1b6: getfield me/rerere/matrix/_/dg.fd_6_1190 Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;
      // 1b9: aload 0
      // 1ba: getfield me/rerere/matrix/_/dg.fd_8_1201 Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/pose/EntityPose;
      // 1bd: lload 14
      // 1bf: invokestatic me/rerere/matrix/C__/C_0b_39.m_2_393 (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/pose/EntityPose;J)F
      // 1c2: aload 0
      // 1c3: getfield me/rerere/matrix/_/dg.fd_6_1190 Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;
      // 1c6: aload 0
      // 1c7: getfield me/rerere/matrix/_/dg.fd_8_1201 Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/pose/EntityPose;
      // 1ca: lload 20
      // 1cc: dup2_x1
      // 1cd: pop2
      // 1ce: invokestatic me/rerere/matrix/C__/C_0b_39.m_6_392 (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;JLme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/pose/EntityPose;)F
      // 1d1: bipush 3
      // 1d2: anewarray 4
      // 1d5: dup_x1
      // 1d6: swap
      // 1d7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1da: bipush 2
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x1
      // 1de: swap
      // 1df: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1e2: bipush 1
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: bipush 0
      // 1e8: swap
      // 1e9: aastore
      // 1ea: invokestatic me/rerere/matrix/_/sb.m_0_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 1ed: astore 29
      // 1ef: new me/rerere/matrix/C__/C_0E_15
      // 1f2: dup
      // 1f3: aload 27
      // 1f5: aload 29
      // 1f7: aload 28
      // 1f9: invokespecial me/rerere/matrix/C__/C_0E_15.<init> (Lme/rerere/matrix/_/sb;Lme/rerere/matrix/_/sb;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;)V
      // 1fc: putfield me/rerere/matrix/_/dg.fd_6C_1199 Lme/rerere/matrix/C__/C_0E_15;
      // 1ff: aload 0
      // 200: getfield me/rerere/matrix/_/dg.fd_3_1196 I
      // 203: iload 22
      // 205: ifeq 230
      // 208: ifle 219
      // 20b: aload 0
      // 20c: getfield me/rerere/matrix/_/dg.fd_3_1196 I
      // 20f: istore 27
      // 211: aload 0
      // 212: iload 27
      // 214: bipush -1
      // 215: iadd
      // 216: putfield me/rerere/matrix/_/dg.fd_3_1196 I
      // 219: aload 0
      // 21a: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 21d: iload 22
      // 21f: ifeq 23e
      // 222: bipush 0
      // 223: anewarray 4
      // 226: invokevirtual me/rerere/matrix/_/mk.m_4_R0 ([Ljava/lang/Object;)Z
      // 229: goto 230
      // 22c: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 22f: athrow
      // 230: ifeq 31c
      // 233: aload 0
      // 234: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 237: goto 23e
      // 23a: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 23d: athrow
      // 23e: invokevirtual me/rerere/matrix/_/mk.m_h_R15 ()Lme/rerere/matrix/_/lm;
      // 241: aload 0
      // 242: getfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 245: invokevirtual me/rerere/matrix/_/lm.m_6_3072 (Lorg/bukkit/util/Vector;)D
      // 248: dstore 27
      // 24a: iload 22
      // 24c: ifeq 2c1
      // 24f: dload 27
      // 251: ldc2_w 16.0
      // 254: dcmpg
      // 255: ifge 31c
      // 258: goto 25f
      // 25b: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 25e: athrow
      // 25f: aload 0
      // 260: lload 10
      // 262: bipush 1
      // 263: anewarray 4
      // 266: dup_x2
      // 267: dup_x2
      // 268: pop
      // 269: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26c: bipush 0
      // 26d: swap
      // 26e: aastore
      // 26f: invokevirtual me/rerere/matrix/_/dg.m_2_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 272: aload 0
      // 273: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 276: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 279: lload 16
      // 27b: dup2_x1
      // 27c: pop2
      // 27d: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/particle/type/ParticleTypes.FLAME Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/particle/type/ParticleType;
      // 280: dconst_0
      // 281: bipush 4
      // 282: aconst_null
      // 283: bipush 7
      // 285: anewarray 4
      // 288: dup_x1
      // 289: swap
      // 28a: bipush 6
      // 28c: swap
      // 28d: aastore
      // 28e: dup_x1
      // 28f: swap
      // 290: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 293: bipush 5
      // 294: swap
      // 295: aastore
      // 296: dup_x2
      // 297: dup_x2
      // 298: pop
      // 299: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29c: bipush 4
      // 29d: swap
      // 29e: aastore
      // 29f: dup_x1
      // 2a0: swap
      // 2a1: bipush 3
      // 2a2: swap
      // 2a3: aastore
      // 2a4: dup_x1
      // 2a5: swap
      // 2a6: bipush 2
      // 2a7: swap
      // 2a8: aastore
      // 2a9: dup_x2
      // 2aa: dup_x2
      // 2ab: pop
      // 2ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2af: bipush 1
      // 2b0: swap
      // 2b1: aastore
      // 2b2: dup_x1
      // 2b3: swap
      // 2b4: bipush 0
      // 2b5: swap
      // 2b6: aastore
      // 2b7: invokestatic me/rerere/matrix/C__/C_1v_109.m_6_R0 ([Ljava/lang/Object;)V
      // 2ba: goto 2c1
      // 2bd: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2c0: athrow
      // 2c1: aload 0
      // 2c2: lload 12
      // 2c4: bipush 1
      // 2c5: anewarray 4
      // 2c8: dup_x2
      // 2c9: dup_x2
      // 2ca: pop
      // 2cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ce: bipush 0
      // 2cf: swap
      // 2d0: aastore
      // 2d1: invokevirtual me/rerere/matrix/_/dg.m_6_R4 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 2d4: aload 0
      // 2d5: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 2d8: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 2db: lload 16
      // 2dd: dup2_x1
      // 2de: pop2
      // 2df: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/particle/type/ParticleTypes.COMPOSTER Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/particle/type/ParticleType;
      // 2e2: dconst_0
      // 2e3: bipush 4
      // 2e4: aconst_null
      // 2e5: bipush 7
      // 2e7: anewarray 4
      // 2ea: dup_x1
      // 2eb: swap
      // 2ec: bipush 6
      // 2ee: swap
      // 2ef: aastore
      // 2f0: dup_x1
      // 2f1: swap
      // 2f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f5: bipush 5
      // 2f6: swap
      // 2f7: aastore
      // 2f8: dup_x2
      // 2f9: dup_x2
      // 2fa: pop
      // 2fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2fe: bipush 4
      // 2ff: swap
      // 300: aastore
      // 301: dup_x1
      // 302: swap
      // 303: bipush 3
      // 304: swap
      // 305: aastore
      // 306: dup_x1
      // 307: swap
      // 308: bipush 2
      // 309: swap
      // 30a: aastore
      // 30b: dup_x2
      // 30c: dup_x2
      // 30d: pop
      // 30e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 311: bipush 1
      // 312: swap
      // 313: aastore
      // 314: dup_x1
      // 315: swap
      // 316: bipush 0
      // 317: swap
      // 318: aastore
      // 319: invokestatic me/rerere/matrix/C__/C_1v_109.m_6_R0 ([Ljava/lang/Object;)V
      // 31c: return
      // try (64 -> 81): 82 java/lang/IllegalArgumentException
      // try (91 -> 97): 98 java/lang/IllegalArgumentException
      // try (109 -> 123): 124 java/lang/IllegalArgumentException
      // try (135 -> 141): 142 java/lang/IllegalArgumentException
      // try (137 -> 168): 169 java/lang/IllegalArgumentException
      // try (263 -> 270): 271 java/lang/IllegalArgumentException
      // try (273 -> 276): 277 java/lang/IllegalArgumentException
      // try (284 -> 290): 291 java/lang/IllegalArgumentException
      // try (286 -> 358): 359 java/lang/IllegalArgumentException
   }

   @NotNull
   public final sb m_6_R4(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic me/rerere/matrix/_/dg.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 6047761116486
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1e: istore 6
      // 20: aload 0
      // 21: getfield me/rerere/matrix/_/dg.fd_0_1193 Lme/rerere/matrix/C__/C_0E_15;
      // 24: iload 6
      // 26: ifeq 56
      // 29: ifnonnull 4e
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 32: athrow
      // 33: aload 0
      // 34: getfield me/rerere/matrix/_/dg.fd_6C_1199 Lme/rerere/matrix/C__/C_0E_15;
      // 37: lload 4
      // 39: bipush 1
      // 3a: anewarray 4
      // 3d: dup_x2
      // 3e: dup_x2
      // 3f: pop
      // 40: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43: bipush 0
      // 44: swap
      // 45: aastore
      // 46: invokevirtual me/rerere/matrix/C__/C_0E_15.m_6_209 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 49: areturn
      // 4a: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4d: athrow
      // 4e: aload 0
      // 4f: getfield me/rerere/matrix/_/dg.fd_0_1193 Lme/rerere/matrix/C__/C_0E_15;
      // 52: dup
      // 53: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 56: lload 4
      // 58: bipush 1
      // 59: anewarray 4
      // 5c: dup_x2
      // 5d: dup_x2
      // 5e: pop
      // 5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62: bipush 0
      // 63: swap
      // 64: aastore
      // 65: invokevirtual me/rerere/matrix/C__/C_0E_15.m_6_209 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 68: aload 0
      // 69: getfield me/rerere/matrix/_/dg.fd_6C_1199 Lme/rerere/matrix/C__/C_0E_15;
      // 6c: lload 4
      // 6e: bipush 1
      // 6f: anewarray 4
      // 72: dup_x2
      // 73: dup_x2
      // 74: pop
      // 75: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78: bipush 0
      // 79: swap
      // 7a: aastore
      // 7b: invokevirtual me/rerere/matrix/C__/C_0E_15.m_6_209 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 7e: invokevirtual me/rerere/matrix/_/sb.m_6_R0 (Lme/rerere/matrix/_/sb;)Lme/rerere/matrix/_/sb;
      // 81: areturn
      // try (20 -> 25): 26 java/lang/IllegalArgumentException
      // try (24 -> 42): 42 java/lang/IllegalArgumentException
   }

   @NotNull
   public final mk m_6_R5(Object[] var1) {
      return this.fd_6x_1198;
   }

   public final int m_h_R0() {
      return this.fd_5_1197;
   }

   public final void m_h_R1() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/dg.a J
      // 03: ldc2_w 29204063427305
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 70074747773111
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 36032189734869
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1a: istore 7
      // 1c: aload 0
      // 1d: aconst_null
      // 1e: putfield me/rerere/matrix/_/dg.fd_0_1193 Lme/rerere/matrix/C__/C_0E_15;
      // 21: aload 0
      // 22: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 25: iload 7
      // 27: ifeq 46
      // 2a: bipush 0
      // 2b: anewarray 4
      // 2e: invokevirtual me/rerere/matrix/_/mk.m_4_R0 ([Ljava/lang/Object;)Z
      // 31: ifeq bc
      // 34: goto 3b
      // 37: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3a: athrow
      // 3b: aload 0
      // 3c: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 3f: goto 46
      // 42: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 45: athrow
      // 46: invokevirtual me/rerere/matrix/_/mk.m_h_R15 ()Lme/rerere/matrix/_/lm;
      // 49: aload 0
      // 4a: getfield me/rerere/matrix/_/dg.fd_6y_1191 Lorg/bukkit/util/Vector;
      // 4d: invokevirtual me/rerere/matrix/_/lm.m_6_3072 (Lorg/bukkit/util/Vector;)D
      // 50: dstore 8
      // 52: dload 8
      // 54: ldc2_w 16.0
      // 57: dcmpg
      // 58: ifge bc
      // 5b: aload 0
      // 5c: lload 3
      // 5d: bipush 1
      // 5e: anewarray 4
      // 61: dup_x2
      // 62: dup_x2
      // 63: pop
      // 64: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 67: bipush 0
      // 68: swap
      // 69: aastore
      // 6a: invokevirtual me/rerere/matrix/_/dg.m_6_R4 ([Ljava/lang/Object;)Lme/rerere/matrix/_/sb;
      // 6d: aload 0
      // 6e: getfield me/rerere/matrix/_/dg.fd_6x_1198 Lme/rerere/matrix/_/mk;
      // 71: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 74: lload 5
      // 76: dup2_x1
      // 77: pop2
      // 78: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/particle/type/ParticleTypes.COMPOSTER Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/particle/type/ParticleType;
      // 7b: dconst_0
      // 7c: bipush 4
      // 7d: aconst_null
      // 7e: bipush 7
      // 80: anewarray 4
      // 83: dup_x1
      // 84: swap
      // 85: bipush 6
      // 87: swap
      // 88: aastore
      // 89: dup_x1
      // 8a: swap
      // 8b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8e: bipush 5
      // 8f: swap
      // 90: aastore
      // 91: dup_x2
      // 92: dup_x2
      // 93: pop
      // 94: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 97: bipush 4
      // 98: swap
      // 99: aastore
      // 9a: dup_x1
      // 9b: swap
      // 9c: bipush 3
      // 9d: swap
      // 9e: aastore
      // 9f: dup_x1
      // a0: swap
      // a1: bipush 2
      // a2: swap
      // a3: aastore
      // a4: dup_x2
      // a5: dup_x2
      // a6: pop
      // a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // aa: bipush 1
      // ab: swap
      // ac: aastore
      // ad: dup_x1
      // ae: swap
      // af: bipush 0
      // b0: swap
      // b1: aastore
      // b2: invokestatic me/rerere/matrix/C__/C_1v_109.m_6_R0 ([Ljava/lang/Object;)V
      // b5: goto bc
      // b8: invokestatic me/rerere/matrix/_/dg.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // bb: athrow
      // bc: return
      // try (16 -> 27): 28 java/lang/IllegalArgumentException
      // try (23 -> 32): 33 java/lang/IllegalArgumentException
      // try (40 -> 109): 110 java/lang/IllegalArgumentException
   }

   @NotNull
   public final EntityType m_6_R7(Object[] var1) {
      return this.fd_6_1190;
   }

   public final boolean m_6_R8(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 21992407412074L;
      long var6 = var2 ^ 123864701730659L;
      double var9 = this.m_2_R0(new Object[]{var4}).m_6_R0(new Object[0]);
      int var10000 = sb.m_6_3533();
      double var11 = this.m_6_R4(new Object[]{var6}).m_6_R0(new Object[0]);
      int var8 = var10000;

      try {
         double var16;
         var10000 = (var16 = Math.abs(var9 - var11) - 0.01) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
         if (var8 != 0) {
            return (boolean)var10000;
         }

         if (var10000 < 0) {
            return true;
         }
      } catch (IllegalArgumentException var13) {
         throw a(var13);
      }

      return false;
   }

   public final void h(int var1) {
      this.fd_2_1195 = var1;
   }

   @Nullable
   public final Integer m_h_R2() {
      return this.fd_6g_1194;
   }

   public static void m_6_2592(String var0) {
      fd_1_1203 = var0;
   }

   public static String m_6_2593() {
      return fd_1_1203;
   }

   static {
      long var11 = a ^ 55200864822920L;
      m_6_2592("iXfvjc");
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[7];
      int var18 = 0;
      String var17 = "/¦\u0016Ô\"\u0090\u001fZv»ß\u0004èÆ·}-\u001b\u0015\u0090`\u008bh-Nëæ\u008a\u00017`\u0091 \u0000ÿú|\u008f÷e\u009eÄ»I/\u0012\u009cU¦¸¸ô(N\u001bÇé\u0016 \u009a8V\nÑµÒ\u0097\u0091ðq½ÆÀÜ¸\u0000ýM3è\u0013\"°\u009a¹ÃòtÚ +Æ¡\u0085¢^®\u000f\u00175PÁmc\u009e3ï$\u0010tè\u0080ÎD\u009aA&% ì\u0000\u009cPÎ\u0007\u0089ºh¿HQªàôo³oÝ£oñ\u009að4\u001dÉ¯|&xVFÂeC\u0013\u008b¤ÈÚSÃ\u000eWN]û\u0004i¯£ ;\u000fL-h}\u001fzR\u008e\tû\u008a\u001b=\f\u0012qê\u000fd\u0010\u0097\u0090I;\u001b(¼Ñ&\u0095j\b¨îFÀ(Î-îH\u008cä÷ÔbÀ§y)Y#K:Z\u0011¯ÈÊQª\u0087¯\u00950ÂÈ©\u0083\u0092\r¦Þ\u000eA/¶\u0010à\u0094ìPmO#%Q\u0017\u008eÕ\fh^s";
      int var19 = "/¦\u0016Ô\"\u0090\u001fZv»ß\u0004èÆ·}-\u001b\u0015\u0090`\u008bh-Nëæ\u008a\u00017`\u0091 \u0000ÿú|\u008f÷e\u009eÄ»I/\u0012\u009cU¦¸¸ô(N\u001bÇé\u0016 \u009a8V\nÑµÒ\u0097\u0091ðq½ÆÀÜ¸\u0000ýM3è\u0013\"°\u009a¹ÃòtÚ +Æ¡\u0085¢^®\u000f\u00175PÁmc\u009e3ï$\u0010tè\u0080ÎD\u009aA&% ì\u0000\u009cPÎ\u0007\u0089ºh¿HQªàôo³oÝ£oñ\u009að4\u001dÉ¯|&xVFÂeC\u0013\u008b¤ÈÚSÃ\u000eWN]û\u0004i¯£ ;\u000fL-h}\u001fzR\u008e\tû\u008a\u001b=\f\u0012qê\u000fd\u0010\u0097\u0090I;\u001b(¼Ñ&\u0095j\b¨îFÀ(Î-îH\u008cä÷ÔbÀ§y)Y#K:Z\u0011¯ÈÊQª\u0087¯\u00950ÂÈ©\u0083\u0092\r¦Þ\u000eA/¶\u0010à\u0094ìPmO#%Q\u0017\u008eÕ\fh^s"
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
                     c = new String[7];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "¦b9;ìÝäPÎ´¹¶Ð¿Iï";
                     int var5 = "¦b9;ìÝäPÎ´¹¶Ð¿Iï".length();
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
                                    f = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Ð)õ\u0015\u0013\u009càÃuá\u0019u\u0019Rø\u0097";
                                 var5 = "Ð)õ\u0015\u0013\u009càÃuá\u0019u\u0019Rø\u0097".length();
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

                  var17 = "mi2\u0084\u001e(Zí\u0082âÆ®a_y\u0001(óªMÔñB\u009c\u0018\u0005Kj1\u00ad]\u0005L»\u0091]êÖÉ\t\u009dòYaÁ\u0084ÆôY\u008fëm«¨\u009b§Z";
                  var19 = "mi2\u0084\u001e(Zí\u0082âÆ®a_y\u0001(óªMÔñB\u009c\u0018\u0005Kj1\u00ad]\u0005L»\u0091]êÖÉ\t\u009dòYaÁ\u0084ÆôY\u008fëm«¨\u009b§Z"
                     .length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3819;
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
            throw new RuntimeException("me/rerere/matrix/_/dg", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/dg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27469;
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
            throw new RuntimeException("me/rerere/matrix/_/dg", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/dg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
