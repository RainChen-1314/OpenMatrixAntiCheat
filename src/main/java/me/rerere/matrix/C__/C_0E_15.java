package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityType;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_0E_15 {
   @NotNull
   private final sb fd_0_55;
   private int fd_6_56;
   private final int fd_5_57;
   @NotNull
   private sb fd_4_58;
   private int fd_1_59;
   private static boolean fd_2_60;
   private static final long a = aq.a(9022596617314942815L, -9064067072148344673L, MethodHandles.lookup().lookupClass()).a(74755858171759L);
   private static final long b;

   @NotNull
   public final sb m_6_209(Object[] param1) {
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
      // 00c: getstatic me/rerere/matrix/C__/C_0E_15.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: aload 0
      // 013: getfield me/rerere/matrix/C__/C_0E_15.fd_0_55 Lme/rerere/matrix/_/sb;
      // 016: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 019: aload 0
      // 01a: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 01d: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 020: dsub
      // 021: aload 0
      // 022: getfield me/rerere/matrix/C__/C_0E_15.fd_5_57 I
      // 025: i2d
      // 026: ddiv
      // 027: dstore 5
      // 029: aload 0
      // 02a: getfield me/rerere/matrix/C__/C_0E_15.fd_0_55 Lme/rerere/matrix/_/sb;
      // 02d: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 030: aload 0
      // 031: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 034: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 037: dsub
      // 038: aload 0
      // 039: getfield me/rerere/matrix/C__/C_0E_15.fd_5_57 I
      // 03c: i2d
      // 03d: ddiv
      // 03e: dstore 7
      // 040: aload 0
      // 041: getfield me/rerere/matrix/C__/C_0E_15.fd_0_55 Lme/rerere/matrix/_/sb;
      // 044: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 047: aload 0
      // 048: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 04b: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 04e: dsub
      // 04f: aload 0
      // 050: getfield me/rerere/matrix/C__/C_0E_15.fd_5_57 I
      // 053: i2d
      // 054: ddiv
      // 055: dstore 9
      // 057: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 05a: aload 0
      // 05b: getfield me/rerere/matrix/C__/C_0E_15.fd_0_55 Lme/rerere/matrix/_/sb;
      // 05e: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 061: aload 0
      // 062: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 065: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 068: dsub
      // 069: aload 0
      // 06a: getfield me/rerere/matrix/C__/C_0E_15.fd_5_57 I
      // 06d: i2d
      // 06e: ddiv
      // 06f: dstore 11
      // 071: aload 0
      // 072: getfield me/rerere/matrix/C__/C_0E_15.fd_0_55 Lme/rerere/matrix/_/sb;
      // 075: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 078: aload 0
      // 079: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 07c: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 07f: dsub
      // 080: aload 0
      // 081: getfield me/rerere/matrix/C__/C_0E_15.fd_5_57 I
      // 084: i2d
      // 085: ddiv
      // 086: dstore 13
      // 088: aload 0
      // 089: getfield me/rerere/matrix/C__/C_0E_15.fd_0_55 Lme/rerere/matrix/_/sb;
      // 08c: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 08f: aload 0
      // 090: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 093: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 096: dsub
      // 097: aload 0
      // 098: getfield me/rerere/matrix/C__/C_0E_15.fd_5_57 I
      // 09b: i2d
      // 09c: ddiv
      // 09d: dstore 15
      // 09f: new me/rerere/matrix/_/sb
      // 0a2: dup
      // 0a3: aload 0
      // 0a4: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 0a7: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 0aa: dload 5
      // 0ac: aload 0
      // 0ad: getfield me/rerere/matrix/C__/C_0E_15.fd_6_56 I
      // 0b0: i2d
      // 0b1: dmul
      // 0b2: dadd
      // 0b3: aload 0
      // 0b4: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 0b7: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 0ba: dload 7
      // 0bc: aload 0
      // 0bd: getfield me/rerere/matrix/C__/C_0E_15.fd_6_56 I
      // 0c0: i2d
      // 0c1: dmul
      // 0c2: dadd
      // 0c3: aload 0
      // 0c4: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 0c7: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 0ca: dload 9
      // 0cc: aload 0
      // 0cd: getfield me/rerere/matrix/C__/C_0E_15.fd_6_56 I
      // 0d0: i2d
      // 0d1: dmul
      // 0d2: dadd
      // 0d3: aload 0
      // 0d4: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 0d7: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 0da: dload 11
      // 0dc: aload 0
      // 0dd: getfield me/rerere/matrix/C__/C_0E_15.fd_6_56 I
      // 0e0: i2d
      // 0e1: dmul
      // 0e2: dadd
      // 0e3: aload 0
      // 0e4: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 0e7: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 0ea: dload 13
      // 0ec: aload 0
      // 0ed: getfield me/rerere/matrix/C__/C_0E_15.fd_6_56 I
      // 0f0: i2d
      // 0f1: dmul
      // 0f2: dadd
      // 0f3: aload 0
      // 0f4: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 0f7: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 0fa: dload 15
      // 0fc: aload 0
      // 0fd: getfield me/rerere/matrix/C__/C_0E_15.fd_6_56 I
      // 100: i2d
      // 101: dmul
      // 102: dadd
      // 103: invokespecial me/rerere/matrix/_/sb.<init> (DDDDDD)V
      // 106: astore 17
      // 108: aload 0
      // 109: getfield me/rerere/matrix/C__/C_0E_15.fd_6_56 I
      // 10c: bipush 1
      // 10d: iadd
      // 10e: istore 18
      // 110: aload 0
      // 111: getfield me/rerere/matrix/C__/C_0E_15.fd_1_59 I
      // 114: istore 19
      // 116: istore 4
      // 118: iload 18
      // 11a: iload 19
      // 11c: iload 4
      // 11e: ifne 191
      // 121: if_icmpgt 1a9
      // 124: goto 12b
      // 127: invokestatic me/rerere/matrix/C__/C_0E_15.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 12a: athrow
      // 12b: aload 17
      // 12d: new me/rerere/matrix/_/sb
      // 130: dup
      // 131: aload 0
      // 132: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 135: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 138: dload 5
      // 13a: iload 18
      // 13c: i2d
      // 13d: dmul
      // 13e: dadd
      // 13f: aload 0
      // 140: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 143: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 146: dload 7
      // 148: iload 18
      // 14a: i2d
      // 14b: dmul
      // 14c: dadd
      // 14d: aload 0
      // 14e: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 151: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 154: dload 9
      // 156: iload 18
      // 158: i2d
      // 159: dmul
      // 15a: dadd
      // 15b: aload 0
      // 15c: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 15f: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 162: dload 11
      // 164: iload 18
      // 166: i2d
      // 167: dmul
      // 168: dadd
      // 169: aload 0
      // 16a: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 16d: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 170: dload 13
      // 172: iload 18
      // 174: i2d
      // 175: dmul
      // 176: dadd
      // 177: aload 0
      // 178: getfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 17b: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 17e: dload 15
      // 180: iload 18
      // 182: i2d
      // 183: dmul
      // 184: dadd
      // 185: invokespecial me/rerere/matrix/_/sb.<init> (DDDDDD)V
      // 188: invokevirtual me/rerere/matrix/_/sb.m_6_R0 (Lme/rerere/matrix/_/sb;)Lme/rerere/matrix/_/sb;
      // 18b: astore 17
      // 18d: iload 18
      // 18f: iload 19
      // 191: if_icmpeq 1a9
      // 194: iinc 18 1
      // 197: iload 4
      // 199: ifeq 12b
      // 19c: lload 2
      // 19d: lconst_0
      // 19e: lcmp
      // 19f: ifle 1a9
      // 1a2: goto 1a9
      // 1a5: invokestatic me/rerere/matrix/C__/C_0E_15.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a8: athrow
      // 1a9: aload 17
      // 1ab: areturn
      // try (152 -> 157): 158 me/rerere/matrix/_/ls
      // try (216 -> 220): 225 me/rerere/matrix/_/ls
   }

   public final void m_6_210(@NotNull sb var1) {
      this.fd_4_58 = this.fd_4_58.m_6_R0(var1);
   }

   public C_0E_15(@NotNull sb param1, @NotNull sb param2, @NotNull EntityType param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0E_15.a J
      // 03: ldc2_w 8273222691007
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: invokespecial java/lang/Object.<init> ()V
      // 0d: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 10: aload 0
      // 11: aload 1
      // 12: putfield me/rerere/matrix/C__/C_0E_15.fd_4_58 Lme/rerere/matrix/_/sb;
      // 15: istore 6
      // 17: aload 0
      // 18: aload 2
      // 19: putfield me/rerere/matrix/C__/C_0E_15.fd_0_55 Lme/rerere/matrix/_/sb;
      // 1c: aload 0
      // 1d: aload 3
      // 1e: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityTypes.BOAT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;
      // 21: invokestatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityTypes.isTypeInstanceOf (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;)Z
      // 24: iload 6
      // 26: ifne 45
      // 29: ifeq 3e
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/C__/C_0E_15.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 32: athrow
      // 33: getstatic me/rerere/matrix/C__/C_0E_15.b J
      // 36: l2i
      // 37: goto 95
      // 3a: invokestatic me/rerere/matrix/C__/C_0E_15.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3d: athrow
      // 3e: aload 3
      // 3f: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityTypes.MINECART_ABSTRACT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;
      // 42: invokestatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityTypes.isTypeInstanceOf (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;)Z
      // 45: iload 6
      // 47: ifne 63
      // 4a: ifeq 5c
      // 4d: goto 54
      // 50: invokestatic me/rerere/matrix/C__/C_0E_15.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 53: athrow
      // 54: bipush 5
      // 55: goto 95
      // 58: invokestatic me/rerere/matrix/C__/C_0E_15.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5b: athrow
      // 5c: aload 3
      // 5d: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityTypes.SHULKER Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;
      // 60: invokestatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityTypes.isTypeInstanceOf (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;)Z
      // 63: iload 6
      // 65: ifne 81
      // 68: ifeq 7a
      // 6b: goto 72
      // 6e: invokestatic me/rerere/matrix/C__/C_0E_15.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 71: athrow
      // 72: bipush 1
      // 73: goto 95
      // 76: invokestatic me/rerere/matrix/C__/C_0E_15.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 79: athrow
      // 7a: aload 3
      // 7b: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityTypes.LIVINGENTITY Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;
      // 7e: invokestatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityTypes.isTypeInstanceOf (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;)Z
      // 81: iload 6
      // 83: ifne 91
      // 86: ifeq 94
      // 89: goto 90
      // 8c: invokestatic me/rerere/matrix/C__/C_0E_15.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8f: athrow
      // 90: bipush 3
      // 91: goto 95
      // 94: bipush 1
      // 95: putfield me/rerere/matrix/C__/C_0E_15.fd_5_57 I
      // 98: aload 0
      // 99: aload 0
      // 9a: getfield me/rerere/matrix/C__/C_0E_15.fd_5_57 I
      // 9d: putfield me/rerere/matrix/C__/C_0E_15.fd_1_59 I
      // a0: return
      // try (11 -> 21): 22 me/rerere/matrix/_/ls
      // try (20 -> 27): 27 me/rerere/matrix/_/ls
      // try (32 -> 35): 36 me/rerere/matrix/_/ls
      // try (34 -> 40): 40 me/rerere/matrix/_/ls
      // try (45 -> 48): 49 me/rerere/matrix/_/ls
      // try (47 -> 53): 53 me/rerere/matrix/_/ls
      // try (58 -> 61): 62 me/rerere/matrix/_/ls
   }

   public final void m_2_211(Object[] var1) {
      boolean var4 = (Boolean)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;

      try {
         if (var4) {
            this.fd_6_56 = Math.min(this.fd_6_56 + 1, this.fd_5_57);
         }
      } catch (ls var5) {
         throw a(var5);
      }

      this.fd_1_59 = Math.min(this.fd_1_59 + 1, this.fd_5_57);
   }

   public static void m_6_212(boolean var0) {
      fd_2_60 = var0;
   }

   public static boolean m_6_213() {
      return fd_2_60;
   }

   public static boolean m_2_214() {
      boolean var0 = m_6_213();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 7826017307967L;
      m_6_212(false);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 7136532857876058691L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
