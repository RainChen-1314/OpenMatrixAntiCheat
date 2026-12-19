package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_29_123 {
   @NotNull
   private final C_63_247 fd_6_389;
   private static Matrix[] fd_2_390;
   private static final long a = aq.a(-5829802247201081254L, -4831320864441325803L, MethodHandles.lookup().lookupClass()).a(159592648536298L);
   private static final String b;

   @NotNull
   public final C_63_247 m_6_R0(Object[] var1) {
      return this.fd_6_389;
   }

   public C_29_123(int var1) {
      this.fd_6_389 = new C_63_247(var1);
   }

   public final void m_6_R2(Object[] var1) {
      this.fd_6_389.m_1_2025(new Object[0]);
   }

   @NotNull
   public final String m_2_1120(Object[] param1) {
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
      // 00c: getstatic me/rerere/matrix/C__/C_29_123.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 30558965507098
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: aload 0
      // 01c: getfield me/rerere/matrix/C__/C_29_123.fd_6_389 Lme/rerere/matrix/C__/C_63_247;
      // 01f: checkcast java/lang/Iterable
      // 022: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.toList (Ljava/lang/Iterable;)Ljava/util/List;
      // 025: astore 7
      // 027: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 02a: new java/lang/StringBuilder
      // 02d: dup
      // 02e: invokespecial java/lang/StringBuilder.<init> ()V
      // 031: astore 8
      // 033: istore 6
      // 035: aload 7
      // 037: checkcast java/lang/Iterable
      // 03a: astore 9
      // 03c: bipush 0
      // 03d: istore 10
      // 03f: bipush 0
      // 040: istore 11
      // 042: aload 9
      // 044: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 049: astore 12
      // 04b: aload 12
      // 04d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 052: ifeq 117
      // 055: aload 12
      // 057: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05c: astore 13
      // 05e: iload 11
      // 060: iinc 11 1
      // 063: istore 14
      // 065: iload 6
      // 067: lload 2
      // 068: lconst_0
      // 069: lcmp
      // 06a: iflt 072
      // 06d: ifeq 11e
      // 070: iload 14
      // 072: iload 6
      // 074: ifeq 08d
      // 077: goto 07e
      // 07a: invokestatic me/rerere/matrix/C__/C_29_123.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07d: athrow
      // 07e: ifge 08b
      // 081: goto 088
      // 084: invokestatic me/rerere/matrix/C__/C_29_123.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 087: athrow
      // 088: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.throwIndexOverflow ()V
      // 08b: iload 14
      // 08d: aload 13
      // 08f: checkcast me/rerere/matrix/C__/C_6t_300
      // 092: astore 15
      // 094: istore 16
      // 096: bipush 0
      // 097: istore 17
      // 099: aload 7
      // 09b: iload 16
      // 09d: bipush 1
      // 09e: isub
      // 09f: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.getOrNull (Ljava/util/List;I)Ljava/lang/Object;
      // 0a2: checkcast me/rerere/matrix/C__/C_6t_300
      // 0a5: astore 18
      // 0a7: aload 18
      // 0a9: iload 6
      // 0ab: lload 2
      // 0ac: lconst_0
      // 0ad: lcmp
      // 0ae: ifle 0c1
      // 0b1: ifeq 0c0
      // 0b4: ifnull 0d4
      // 0b7: goto 0be
      // 0ba: invokestatic me/rerere/matrix/C__/C_29_123.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bd: athrow
      // 0be: aload 15
      // 0c0: bipush 0
      // 0c1: anewarray 4
      // 0c4: invokevirtual me/rerere/matrix/C__/C_6t_300.m_6_R1 ([Ljava/lang/Object;)J
      // 0c7: aload 18
      // 0c9: bipush 0
      // 0ca: anewarray 4
      // 0cd: invokevirtual me/rerere/matrix/C__/C_6t_300.m_6_R1 ([Ljava/lang/Object;)J
      // 0d0: lsub
      // 0d1: goto 0d5
      // 0d4: lconst_0
      // 0d5: lstore 19
      // 0d7: aload 8
      // 0d9: aload 15
      // 0db: bipush 0
      // 0dc: anewarray 4
      // 0df: invokevirtual me/rerere/matrix/C__/C_6t_300.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper;
      // 0e2: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0e5: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 0e8: lload 4
      // 0ea: dup2_x1
      // 0eb: pop2
      // 0ec: lload 19
      // 0ee: bipush 3
      // 0ef: anewarray 4
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f8: bipush 2
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: bipush 1
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: invokestatic me/rerere/matrix/C__/C_29_123.m_6_R1 ([Ljava/lang/Object;)Ljava/lang/String;
      // 10c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10f: pop
      // 110: nop
      // 111: nop
      // 112: iload 6
      // 114: ifne 04b
      // 117: lload 2
      // 118: lconst_0
      // 119: lcmp
      // 11a: iflt 11e
      // 11d: nop
      // 11e: aload 8
      // 120: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 123: areturn
      // try (48 -> 57): 58 me/rerere/matrix/_/ls
      // try (54 -> 61): 62 me/rerere/matrix/_/ls
      // try (79 -> 87): 88 me/rerere/matrix/_/ls
   }

   public final void m_6_1121(@NotNull PacketWrapper param1, @NotNull Function1 param2, @NotNull Function1 param3, long param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_29_123.a J
      // 03: lload 4
      // 05: lxor
      // 06: lstore 4
      // 08: lload 4
      // 0a: dup2
      // 0b: ldc2_w 102398411764495
      // 0e: lxor
      // 0f: lstore 6
      // 11: dup2
      // 12: ldc2_w 139475887054725
      // 15: lxor
      // 16: lstore 8
      // 18: pop2
      // 19: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1c: istore 10
      // 1e: bipush 0
      // 1f: istore 11
      // 21: aload 2
      // 22: aload 1
      // 23: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 28: checkcast java/lang/Boolean
      // 2b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2e: iload 10
      // 30: ifeq 94
      // 33: ifeq b3
      // 36: goto 3d
      // 39: invokestatic me/rerere/matrix/C__/C_29_123.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 0
      // 3e: bipush 0
      // 3f: anewarray 4
      // 42: invokevirtual me/rerere/matrix/C__/C_29_123.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_63_247;
      // 45: new me/rerere/matrix/C__/C_6t_300
      // 48: dup
      // 49: aload 1
      // 4a: invokestatic java/lang/System.currentTimeMillis ()J
      // 4d: invokespecial me/rerere/matrix/C__/C_6t_300.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/PacketWrapper;J)V
      // 50: lload 8
      // 52: bipush 2
      // 53: anewarray 4
      // 56: dup_x2
      // 57: dup_x2
      // 58: pop
      // 59: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c: bipush 1
      // 5d: swap
      // 5e: aastore
      // 5f: dup_x1
      // 60: swap
      // 61: bipush 0
      // 62: swap
      // 63: aastore
      // 64: invokevirtual me/rerere/matrix/C__/C_63_247.m_4_R1 ([Ljava/lang/Object;)V
      // 67: aload 0
      // 68: bipush 0
      // 69: anewarray 4
      // 6c: invokevirtual me/rerere/matrix/C__/C_29_123.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_63_247;
      // 6f: iload 10
      // 71: ifeq b2
      // 74: goto 7b
      // 77: invokestatic me/rerere/matrix/C__/C_29_123.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7a: athrow
      // 7b: lload 6
      // 7d: bipush 1
      // 7e: anewarray 4
      // 81: dup_x2
      // 82: dup_x2
      // 83: pop
      // 84: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 87: bipush 0
      // 88: swap
      // 89: aastore
      // 8a: invokevirtual me/rerere/matrix/C__/C_63_247.m_0_R0 ([Ljava/lang/Object;)Z
      // 8d: goto 94
      // 90: invokestatic me/rerere/matrix/C__/C_29_123.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 93: athrow
      // 94: ifeq b3
      // 97: aload 3
      // 98: aload 0
      // 99: bipush 0
      // 9a: anewarray 4
      // 9d: invokevirtual me/rerere/matrix/C__/C_29_123.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_63_247;
      // a0: checkcast java/lang/Iterable
      // a3: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.toList (Ljava/lang/Iterable;)Ljava/util/List;
      // a6: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // ab: goto b2
      // ae: invokestatic me/rerere/matrix/C__/C_29_123.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b1: athrow
      // b2: pop
      // b3: return
      // try (18 -> 26): 27 me/rerere/matrix/_/ls
      // try (25 -> 60): 61 me/rerere/matrix/_/ls
      // try (29 -> 74): 75 me/rerere/matrix/_/ls
      // try (77 -> 86): 87 me/rerere/matrix/_/ls
   }

   public static void m_6_1122(Matrix[] var0) {
      fd_2_390 = var0;
   }

   public static Matrix[] m_6_1123() {
      return fd_2_390;
   }

   static {
      long var0 = a ^ 19830311303656L;
      m_6_1122(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ç\u007f ·&\u0099à±".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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
}
