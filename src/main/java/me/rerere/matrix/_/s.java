package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;

public class s {
   private static boolean fd_6_1675;
   private static int[] fd_2_1676;
   private static final long a = aq.a(560217274988159640L, -2702068055968179022L, MethodHandles.lookup().lookupClass()).a(82903350226125L);
   private static final String b;

   public static void m_6_3477(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic me/rerere/matrix/_/s.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 15: istore 3
      // 16: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/protocolsupport/ProtocolSupportUtil.isAvailable ()Z
      // 19: iload 3
      // 1a: ifne 40
      // 1d: ifne 3f
      // 20: goto 27
      // 23: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 26: athrow
      // 27: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/viaversion/ViaVersionUtil.isAvailable ()Z
      // 2a: iload 3
      // 2b: ifne 40
      // 2e: goto 35
      // 31: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 34: athrow
      // 35: ifeq 43
      // 38: goto 3f
      // 3b: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3e: athrow
      // 3f: bipush 1
      // 40: goto 44
      // 43: bipush 0
      // 44: putstatic me/rerere/matrix/_/s.fd_6_1675 Z
      // 47: return
      // try (14 -> 18): 19 me/rerere/matrix/_/ls
      // try (17 -> 24): 25 me/rerere/matrix/_/ls
      // try (21 -> 28): 29 me/rerere/matrix/_/ls
   }

   static {
      long var10 = a ^ 92758411275384L;
      if (m_6_3480() == null) {
         m_6_3479(new int[2]);
      }

      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var10 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("[¶\u001aÔ¾·¾ËÚß.\tR\u0096ª+M²D\\ÝKb\u0096u4¨\u0099Ô0}üK0¡ö\u009aÇÉëH>õ\u0086±A\u00adn".getBytes("ISO-8859-1"));
      String var14 = a(var9).intern();
      byte var10001 = -1;
      b = var14;
      Cipher var2;
      var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var10 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 3471887836829140989L;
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
      long var16 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      var10001 = -1;
      long var0 = var16;
      fd_6_1675 = (boolean)((int)var0);
   }

   public static boolean h() {
      return fd_6_1675;
   }

   public static int m_6_3478(long param0, @Nullable Player param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/s.a J
      // 003: lload 0
      // 004: lxor
      // 005: lstore 0
      // 006: lload 0
      // 007: dup2
      // 008: ldc2_w 64912098748208
      // 00b: lxor
      // 00c: lstore 3
      // 00d: pop2
      // 00e: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 011: istore 5
      // 013: aload 2
      // 014: ifnonnull 01d
      // 017: bipush -1
      // 018: ireturn
      // 019: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01c: athrow
      // 01d: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/protocolsupport/ProtocolSupportUtil.isAvailable ()Z
      // 020: iload 5
      // 022: ifne 0a8
      // 025: ifeq 09e
      // 028: goto 02f
      // 02b: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 02e: athrow
      // 02f: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/viaversion/ViaVersionUtil.isAvailable ()Z
      // 032: iload 5
      // 034: lload 0
      // 035: lconst_0
      // 036: lcmp
      // 037: ifle 0aa
      // 03a: ifne 0a8
      // 03d: goto 044
      // 040: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 043: athrow
      // 044: ifeq 09e
      // 047: goto 04e
      // 04a: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 04d: athrow
      // 04e: aload 2
      // 04f: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/viaversion/ViaVersionUtil.getProtocolVersion (Lorg/bukkit/entity/Player;)I
      // 052: istore 7
      // 054: aload 2
      // 055: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/protocolsupport/ProtocolSupportUtil.getProtocolVersion (Lorg/bukkit/entity/Player;)I
      // 058: istore 8
      // 05a: invokestatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/PacketEvents.getAPI ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/PacketEventsAPI;
      // 05d: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/PacketEventsAPI.getServerManager ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/server/ServerManager;
      // 060: invokeinterface me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/server/ServerManager.getVersion ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/server/ServerVersion; 1
      // 065: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/server/ServerVersion.getProtocolVersion ()I
      // 068: istore 9
      // 06a: iload 8
      // 06c: iload 5
      // 06e: lload 0
      // 06f: lconst_0
      // 070: lcmp
      // 071: iflt 079
      // 074: ifne 08c
      // 077: iload 9
      // 079: if_icmpeq 08f
      // 07c: goto 083
      // 07f: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 082: athrow
      // 083: iload 8
      // 085: goto 08c
      // 088: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08b: athrow
      // 08c: goto 091
      // 08f: iload 7
      // 091: istore 6
      // 093: iload 5
      // 095: lload 0
      // 096: lconst_0
      // 097: lcmp
      // 098: iflt 111
      // 09b: ifeq 10f
      // 09e: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/protocolsupport/ProtocolSupportUtil.isAvailable ()Z
      // 0a1: goto 0a8
      // 0a4: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a7: athrow
      // 0a8: iload 5
      // 0aa: lload 0
      // 0ab: lconst_0
      // 0ac: lcmp
      // 0ad: ifle 0da
      // 0b0: ifne 0d8
      // 0b3: ifeq 0ce
      // 0b6: goto 0bd
      // 0b9: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bc: athrow
      // 0bd: aload 2
      // 0be: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/protocolsupport/ProtocolSupportUtil.getProtocolVersion (Lorg/bukkit/entity/Player;)I
      // 0c1: istore 6
      // 0c3: iload 5
      // 0c5: lload 0
      // 0c6: lconst_0
      // 0c7: lcmp
      // 0c8: ifle 111
      // 0cb: ifeq 10f
      // 0ce: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/viaversion/ViaVersionUtil.isAvailable ()Z
      // 0d1: goto 0d8
      // 0d4: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d7: athrow
      // 0d8: iload 5
      // 0da: ifne 10d
      // 0dd: ifeq 0f8
      // 0e0: goto 0e7
      // 0e3: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e6: athrow
      // 0e7: aload 2
      // 0e8: invokestatic me/rerere/matrix/thirdparty/io/github/retrooper/packetevents/util/viaversion/ViaVersionUtil.getProtocolVersion (Lorg/bukkit/entity/Player;)I
      // 0eb: istore 6
      // 0ed: iload 5
      // 0ef: lload 0
      // 0f0: lconst_0
      // 0f1: lcmp
      // 0f2: iflt 111
      // 0f5: ifeq 10f
      // 0f8: invokestatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/PacketEvents.getAPI ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/PacketEventsAPI;
      // 0fb: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/PacketEventsAPI.getServerManager ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/server/ServerManager;
      // 0fe: invokeinterface me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/server/ServerManager.getVersion ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/server/ServerVersion; 1
      // 103: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/server/ServerVersion.getProtocolVersion ()I
      // 106: goto 10d
      // 109: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 10c: athrow
      // 10d: istore 6
      // 10f: iload 6
      // 111: iload 5
      // 113: lload 0
      // 114: lconst_0
      // 115: lcmp
      // 116: ifle 11d
      // 119: ifne 14f
      // 11c: bipush -1
      // 11d: if_icmpne 14d
      // 120: goto 127
      // 123: invokestatic me/rerere/matrix/_/s.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 126: athrow
      // 127: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 12a: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 12d: getstatic me/rerere/matrix/_/s.b Ljava/lang/String;
      // 130: invokevirtual java/util/logging/Logger.info (Ljava/lang/String;)V
      // 133: lload 3
      // 134: bipush 1
      // 135: anewarray 4
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13e: bipush 0
      // 13f: swap
      // 140: aastore
      // 141: invokestatic me/rerere/matrix/_/n.m_6_R5 ([Ljava/lang/Object;)Lme/rerere/matrix/_/n;
      // 144: bipush 0
      // 145: anewarray 4
      // 148: invokevirtual me/rerere/matrix/_/n.m_6_R4 ([Ljava/lang/Object;)I
      // 14b: istore 6
      // 14d: iload 6
      // 14f: ireturn
      // try (12 -> 16): 16 me/rerere/matrix/_/ls
      // try (18 -> 22): 23 me/rerere/matrix/_/ls
      // try (21 -> 32): 33 me/rerere/matrix/_/ls
      // try (25 -> 36): 37 me/rerere/matrix/_/ls
      // try (50 -> 59): 60 me/rerere/matrix/_/ls
      // try (57 -> 63): 64 me/rerere/matrix/_/ls
      // try (69 -> 76): 77 me/rerere/matrix/_/ls
      // try (79 -> 86): 87 me/rerere/matrix/_/ls
      // try (92 -> 99): 100 me/rerere/matrix/_/ls
      // try (102 -> 105): 106 me/rerere/matrix/_/ls
      // try (111 -> 121): 122 me/rerere/matrix/_/ls
      // try (125 -> 134): 135 me/rerere/matrix/_/ls
   }

   public static void m_6_3479(int[] var0) {
      fd_2_1676 = var0;
   }

   public static int[] m_6_3480() {
      return fd_2_1676;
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
