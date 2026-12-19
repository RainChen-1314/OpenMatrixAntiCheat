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
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.PacketEvents;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.util.Vector3d;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;

public final class la {
   @NotNull
   public static final la fd_6_1477;
   private static String fd_2_1478;
   private static final long a = aq.a(2049678593869673813L, -1902854802427806661L, MethodHandles.lookup().lookupClass()).a(133641341146680L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public static final boolean m_0_3034(@NotNull PacketTypeCommon param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/la.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 09: getstatic me/rerere/matrix/_/w.width Lme/rerere/matrix/_/w;
      // 0c: invokevirtual me/rerere/matrix/_/q.h (Lme/rerere/matrix/_/w;)Z
      // 0f: ifeq 2c
      // 12: aload 0
      // 13: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_FLYING Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 16: if_acmpne 28
      // 19: goto 20
      // 1c: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1f: athrow
      // 20: bipush 1
      // 21: goto 3c
      // 24: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 27: athrow
      // 28: bipush 0
      // 29: goto 3c
      // 2c: aload 0
      // 2d: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_FLYING Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 30: if_acmpne 3b
      // 33: bipush 1
      // 34: goto 3c
      // 37: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3a: athrow
      // 3b: bipush 0
      // 3c: ireturn
      // try (4 -> 11): 12 java/lang/IllegalArgumentException
      // try (8 -> 16): 16 java/lang/IllegalArgumentException
      // try (20 -> 25): 25 java/lang/IllegalArgumentException
   }

   public static final void m_6_3036(long var0, @NotNull Player var2, @NotNull PacketWrapper var3) {
      var0 = a ^ var0;

      try {
         PacketEvents.getAPI().getPlayerManager().receivePacket(var2, var3);
      } catch (IllegalArgumentException var5) {
         System.out.println((Object)a(19373, 7729369018555034007L ^ var0));
      }
   }

   public static final boolean m_0_3037(@Nullable PacketWrapper param0, long param1, byte param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 1
      // 01: bipush 8
      // 03: lshl
      // 04: iload 3
      // 05: i2l
      // 06: bipush 56
      // 08: lshl
      // 09: bipush 56
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic me/rerere/matrix/_/la.a J
      // 10: lxor
      // 11: lstore 4
      // 13: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 16: istore 6
      // 18: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 1b: invokevirtual me/rerere/matrix/_/q.h ()Lme/rerere/matrix/_/w;
      // 1e: getstatic me/rerere/matrix/_/w.speed Lme/rerere/matrix/_/w;
      // 21: checkcast java/lang/Enum
      // 24: invokevirtual me/rerere/matrix/_/w.compareTo (Ljava/lang/Enum;)I
      // 27: iflt 90
      // 2a: aload 0
      // 2b: dup
      // 2c: ifnull 8b
      // 2f: goto 36
      // 32: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 35: athrow
      // 36: astore 7
      // 38: bipush 0
      // 39: istore 8
      // 3b: iload 6
      // 3d: ifeq 5e
      // 40: aload 7
      // 42: lload 1
      // 43: lconst_0
      // 44: lcmp
      // 45: iflt 5f
      // 48: dup
      // 49: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerInput
      // 4c: ifne 5f
      // 4f: goto 56
      // 52: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 55: athrow
      // 56: pop
      // 57: goto 5e
      // 5a: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 5d: athrow
      // 5e: aconst_null
      // 5f: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerInput
      // 62: dup
      // 63: ifnull 8b
      // 66: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerInput.isShift ()Z
      // 69: iload 6
      // 6b: ifeq 88
      // 6e: goto 75
      // 71: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 74: athrow
      // 75: ifne 87
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 7e: athrow
      // 7f: bipush 1
      // 80: goto e0
      // 83: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 86: athrow
      // 87: bipush 0
      // 88: goto e0
      // 8b: pop
      // 8c: bipush 0
      // 8d: goto e0
      // 90: aload 0
      // 91: dup
      // 92: ifnull cf
      // 95: astore 7
      // 97: bipush 0
      // 98: istore 8
      // 9a: iload 6
      // 9c: ifeq bd
      // 9f: aload 7
      // a1: lload 1
      // a2: lconst_0
      // a3: lcmp
      // a4: iflt be
      // a7: dup
      // a8: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction
      // ab: ifne be
      // ae: goto b5
      // b1: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // b4: athrow
      // b5: pop
      // b6: goto bd
      // b9: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // bc: athrow
      // bd: aconst_null
      // be: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction
      // c1: dup
      // c2: ifnull cf
      // c5: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction.getAction ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action;
      // c8: goto d1
      // cb: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // ce: athrow
      // cf: pop
      // d0: aconst_null
      // d1: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action.STOP_SNEAKING Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action;
      // d4: if_acmpne df
      // d7: bipush 1
      // d8: goto e0
      // db: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // de: athrow
      // df: bipush 0
      // e0: ireturn
      // try (15 -> 24): 25 java/lang/IllegalArgumentException
      // try (30 -> 40): 41 java/lang/IllegalArgumentException
      // try (32 -> 44): 45 java/lang/IllegalArgumentException
      // try (48 -> 54): 55 java/lang/IllegalArgumentException
      // try (51 -> 58): 59 java/lang/IllegalArgumentException
      // try (57 -> 63): 63 java/lang/IllegalArgumentException
      // try (76 -> 86): 87 java/lang/IllegalArgumentException
      // try (78 -> 90): 91 java/lang/IllegalArgumentException
      // try (94 -> 99): 99 java/lang/IllegalArgumentException
      // try (103 -> 107): 107 java/lang/IllegalArgumentException
   }

   public static final int m_6_3038(long param0, @NotNull PacketWrapper param2, byte param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 0
      // 01: bipush 8
      // 03: lshl
      // 04: iload 3
      // 05: i2l
      // 06: bipush 56
      // 08: lshl
      // 09: bipush 56
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic me/rerere/matrix/_/la.a J
      // 10: lxor
      // 11: lstore 4
      // 13: lload 4
      // 15: dup2
      // 16: ldc2_w 114962438947471
      // 19: lxor
      // 1a: lstore 6
      // 1c: pop2
      // 1d: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 20: istore 8
      // 22: aload 2
      // 23: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientHeldItemChange
      // 26: iload 8
      // 28: ifeq 43
      // 2b: ifeq 46
      // 2e: goto 35
      // 31: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 34: athrow
      // 35: aload 2
      // 36: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientHeldItemChange
      // 39: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientHeldItemChange.getSlot ()I
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 42: athrow
      // 43: goto 71
      // 46: new java/lang/IllegalStateException
      // 49: dup
      // 4a: aload 2
      // 4b: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 4e: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 51: lload 6
      // 53: dup2_x1
      // 54: pop2
      // 55: bipush 2
      // 56: anewarray 4
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokestatic me/rerere/matrix/_/la.m_2_3035 ([Ljava/lang/Object;)Ljava/lang/String;
      // 6a: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 6d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 70: athrow
      // 71: ireturn
      // try (21 -> 26): 27 java/lang/IllegalArgumentException
      // try (25 -> 32): 33 java/lang/IllegalArgumentException
   }

   @NotNull
   public static final Action m_6_3039(@NotNull PacketWrapper param0, long param1, byte param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 1
      // 01: bipush 8
      // 03: lshl
      // 04: iload 3
      // 05: i2l
      // 06: bipush 56
      // 08: lshl
      // 09: bipush 56
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic me/rerere/matrix/_/la.a J
      // 10: lxor
      // 11: lstore 4
      // 13: lload 4
      // 15: dup2
      // 16: ldc2_w 97338397759098
      // 19: lxor
      // 1a: lstore 6
      // 1c: pop2
      // 1d: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 20: istore 8
      // 22: aload 0
      // 23: iload 8
      // 25: ifeq 3d
      // 28: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction
      // 2b: ifeq 46
      // 2e: goto 35
      // 31: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 34: athrow
      // 35: aload 0
      // 36: goto 3d
      // 39: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3c: athrow
      // 3d: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction
      // 40: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction.getAction ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action;
      // 43: goto 71
      // 46: new java/lang/IllegalStateException
      // 49: dup
      // 4a: aload 0
      // 4b: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 4e: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 51: lload 6
      // 53: dup2_x1
      // 54: pop2
      // 55: bipush 2
      // 56: anewarray 4
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokestatic me/rerere/matrix/_/la.m_2_3035 ([Ljava/lang/Object;)Ljava/lang/String;
      // 6a: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 6d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 70: athrow
      // 71: areturn
      // try (21 -> 26): 27 java/lang/IllegalArgumentException
      // try (24 -> 30): 31 java/lang/IllegalArgumentException
   }

   static {
      m_6_3049("sK8Iwc");
      long var0 = a ^ 101761263359301L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u0003l\f\u0096b'¼@\u0000¬\u0085÷\u001b¢u/m¬\u0083TÐú¦tÃ¬¬\u001bp\u008díÉ[E\u0097T(}à4RÔv\b}¶øðE-\u001bjé¿«JËjxÉ¥-\u0099Å«äºà\u0014zl\u008f0Éå\u0090*b#\u0013Fwð³ðG5j(¢y±i]n7\b\u0087i\u0099å\u0084\bßæl\u0093ó\u0092\u0095ÿ\u009fRgß\u0003HH¤\u001bê|åðÓ\u0013\u0081¼a";
      int var8 = "\u0003l\f\u0096b'¼@\u0000¬\u0085÷\u001b¢u/m¬\u0083TÐú¦tÃ¬¬\u001bp\u008díÉ[E\u0097T(}à4RÔv\b}¶øðE-\u001bjé¿«JËjxÉ¥-\u0099Å«äºà\u0014zl\u008f0Éå\u0090*b#\u0013Fwð³ðG5j(¢y±i]n7\b\u0087i\u0099å\u0084\bßæl\u0093ó\u0092\u0095ÿ\u009fRgß\u0003HH¤\u001bê|åðÓ\u0013\u0081¼a"
         .length();
      char var5 = 'X';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[4];
                     fd_6_1477 = new la();
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "QJýø\u0089Âhks\u008e\u0004{ý\nvó¢¹o\rÇ²Ü©|Ìµp¾A\u0017&Û³r)E\u0085S\u008aX°~}p Wõ×¶°\u001c\u0000\u0099X¬\u008f\u0097·¦ìÊ\u0097 >ïqB³$\u008c\u0089¶÷n\u0004\u0004\f$üQ»\u0015\u0001\"\u0011}ý¿\u008dÙB\béè«Uì3´Y\u0099\u0003\u0085ÂÍ\u0087ØOñ\u0094Z:ðbä\"{\b \u0002aì¦Ínl0\u0088";
                  var8 = "QJýø\u0089Âhks\u008e\u0004{ý\nvó¢¹o\rÇ²Ü©|Ìµp¾A\u0017&Û³r)E\u0085S\u008aX°~}p Wõ×¶°\u001c\u0000\u0099X¬\u008f\u0097·¦ìÊ\u0097 >ïqB³$\u008c\u0089¶÷n\u0004\u0004\f$üQ»\u0015\u0001\"\u0011}ý¿\u008dÙB\béè«Uì3´Y\u0099\u0003\u0085ÂÍ\u0087ØOñ\u0094Z:ðbä\"{\b \u0002aì¦Ínl0\u0088"
                     .length();
                  var5 = '(';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   public static final boolean t(@NotNull PacketTypeCommon var0) {
      return WrapperPlayClientPlayerFlying.isFlying(var0);
   }

   public static final boolean m_2_3040(long param0, @NotNull PacketTypeCommon param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/la.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 09: getstatic me/rerere/matrix/_/w.width Lme/rerere/matrix/_/w;
      // 0c: invokevirtual me/rerere/matrix/_/q.z (Lme/rerere/matrix/_/w;)Z
      // 0f: ifeq 2c
      // 12: aload 2
      // 13: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.WINDOW_CONFIRMATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 16: if_acmpne 28
      // 19: goto 20
      // 1c: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1f: athrow
      // 20: bipush 1
      // 21: goto 3c
      // 24: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 27: athrow
      // 28: bipush 0
      // 29: goto 3c
      // 2c: aload 2
      // 2d: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PONG Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 30: if_acmpne 3b
      // 33: bipush 1
      // 34: goto 3c
      // 37: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3a: athrow
      // 3b: bipush 0
      // 3c: ireturn
      // try (4 -> 11): 12 java/lang/IllegalArgumentException
      // try (8 -> 16): 16 java/lang/IllegalArgumentException
      // try (20 -> 25): 25 java/lang/IllegalArgumentException
   }

   public static final int h(@NotNull PacketWrapper param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/la.a J
      // 03: ldc2_w 82759171739029
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 22721733450419
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 13: istore 5
      // 15: aload 0
      // 16: astore 6
      // 18: aload 6
      // 1a: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientAttack
      // 1d: iload 5
      // 1f: ifne 3f
      // 22: ifeq 3a
      // 25: goto 2c
      // 28: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2b: athrow
      // 2c: aload 0
      // 2d: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientAttack
      // 30: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientAttack.getEntityId ()I
      // 33: goto 87
      // 36: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 39: athrow
      // 3a: aload 6
      // 3c: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity
      // 3f: iload 5
      // 41: ifne 5c
      // 44: ifeq 5f
      // 47: goto 4e
      // 4a: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4d: athrow
      // 4e: aload 0
      // 4f: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity
      // 52: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity.getEntityId ()I
      // 55: goto 5c
      // 58: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 5b: athrow
      // 5c: goto 87
      // 5f: new java/lang/IllegalStateException
      // 62: dup
      // 63: aload 0
      // 64: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 67: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 6a: lload 3
      // 6b: bipush 2
      // 6c: anewarray 4
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 0
      // 7b: swap
      // 7c: aastore
      // 7d: invokestatic me/rerere/matrix/_/la.m_6_3046 ([Ljava/lang/Object;)Ljava/lang/String;
      // 80: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 83: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 86: athrow
      // 87: ireturn
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (18 -> 26): 26 java/lang/IllegalArgumentException
      // try (30 -> 33): 34 java/lang/IllegalArgumentException
      // try (32 -> 39): 40 java/lang/IllegalArgumentException
   }

   public static final boolean m_6_3041(long param0, @NotNull PacketReceiveEvent param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/la.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 09: invokevirtual me/rerere/matrix/_/q.h ()Lme/rerere/matrix/_/w;
      // 0c: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 0f: if_acmpne 43
      // 12: aload 2
      // 13: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 16: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.CLIENT_STATUS Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 19: if_acmpne 3f
      // 1c: goto 23
      // 1f: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 22: athrow
      // 23: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientClientStatus
      // 26: dup
      // 27: aload 2
      // 28: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientClientStatus.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 2b: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientClientStatus.getAction ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientClientStatus$Action;
      // 2e: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientClientStatus$Action.OPEN_INVENTORY_ACHIEVEMENT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientClientStatus$Action;
      // 31: if_acmpne 3f
      // 34: goto 3b
      // 37: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3a: athrow
      // 3b: bipush 1
      // 3c: goto 44
      // 3f: bipush 0
      // 40: goto 44
      // 43: bipush 0
      // 44: ireturn
      // try (4 -> 12): 13 java/lang/IllegalArgumentException
      // try (8 -> 22): 23 java/lang/IllegalArgumentException
   }

   public static final boolean h(@NotNull PacketReceiveEvent param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/la.a J
      // 03: ldc2_w 112016267653507
      // 06: lxor
      // 07: lstore 1
      // 08: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 0b: getstatic me/rerere/matrix/_/w.capacity Lme/rerere/matrix/_/w;
      // 0e: invokevirtual me/rerere/matrix/_/q.h (Lme/rerere/matrix/_/w;)Z
      // 11: ifeq 2f
      // 14: aload 0
      // 15: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 18: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.ATTACK Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 1b: if_acmpne 2d
      // 1e: goto 25
      // 21: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 24: athrow
      // 25: bipush 1
      // 26: goto 2e
      // 29: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2c: athrow
      // 2d: bipush 0
      // 2e: ireturn
      // 2f: aload 0
      // 30: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 33: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.INTERACT_ENTITY Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 36: if_acmpeq 3f
      // 39: bipush 0
      // 3a: ireturn
      // 3b: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3e: athrow
      // 3f: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity
      // 42: dup
      // 43: aload 0
      // 44: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketReceiveEvent;)V
      // 47: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity.getAction ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity$InteractAction;
      // 4a: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity$InteractAction.ATTACK Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity$InteractAction;
      // 4d: if_acmpne 58
      // 50: bipush 1
      // 51: goto 59
      // 54: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 57: athrow
      // 58: bipush 0
      // 59: ireturn
      // try (4 -> 12): 13 java/lang/IllegalArgumentException
      // try (8 -> 17): 17 java/lang/IllegalArgumentException
      // try (21 -> 27): 27 java/lang/IllegalArgumentException
      // try (29 -> 38): 38 java/lang/IllegalArgumentException
   }

   @NotNull
   public static final Vector3d m_6_3042(long param0, @NotNull PacketWrapper param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/la.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: lload 0
      // 07: dup2
      // 08: ldc2_w 74426803166504
      // 0b: lxor
      // 0c: lstore 3
      // 0d: pop2
      // 0e: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 11: istore 5
      // 13: aload 2
      // 14: astore 6
      // 16: aload 6
      // 18: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 1b: iload 5
      // 1d: ifeq 49
      // 20: ifeq 38
      // 23: goto 2a
      // 26: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 29: athrow
      // 2a: aload 2
      // 2b: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation
      // 2e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerPositionAndRotation.getPosition ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 31: goto 80
      // 34: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 37: athrow
      // 38: aload 6
      // 3a: iload 5
      // 3c: ifeq 4d
      // 3f: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientVehicleMove
      // 42: goto 49
      // 45: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 48: athrow
      // 49: ifeq 56
      // 4c: aload 2
      // 4d: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientVehicleMove
      // 50: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientVehicleMove.getPosition ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/util/Vector3d;
      // 53: goto 80
      // 56: new java/lang/IllegalStateException
      // 59: dup
      // 5a: aload 2
      // 5b: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 5e: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 61: lload 3
      // 62: dup2_x1
      // 63: pop2
      // 64: bipush 2
      // 65: anewarray 4
      // 68: dup_x1
      // 69: swap
      // 6a: bipush 1
      // 6b: swap
      // 6c: aastore
      // 6d: dup_x2
      // 6e: dup_x2
      // 6f: pop
      // 70: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73: bipush 0
      // 74: swap
      // 75: aastore
      // 76: invokestatic me/rerere/matrix/_/la.m_2_3035 ([Ljava/lang/Object;)Ljava/lang/String;
      // 79: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 7c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 7f: athrow
      // 80: areturn
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (18 -> 26): 26 java/lang/IllegalArgumentException
      // try (28 -> 32): 33 java/lang/IllegalArgumentException
   }

   public static final boolean m_6_3043(long var0, @NotNull PacketTypeCommon var2, byte var3) {
      long var4 = (var0 << 8 | (long)var3 << 56 >>> 56) ^ a;

      try {
         if (var2 == Client.PLAYER_BLOCK_PLACEMENT) {
            return true;
         }
      } catch (IllegalArgumentException var6) {
         throw a(var6);
      }

      return false;
   }

   public static final boolean h(@NotNull PacketTypeCommon param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/la.a J
      // 03: ldc2_w 87787723099891
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 3
      // 0c: aload 0
      // 0d: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 10: iload 3
      // 11: ifeq 29
      // 14: if_acmpeq 2c
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1d: athrow
      // 1e: aload 0
      // 1f: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client.PLAYER_POSITION_AND_ROTATION Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Client;
      // 22: goto 29
      // 25: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 28: athrow
      // 29: if_acmpne 34
      // 2c: bipush 1
      // 2d: goto 35
      // 30: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 33: athrow
      // 34: bipush 0
      // 35: ireturn
      // try (6 -> 11): 12 java/lang/IllegalArgumentException
      // try (10 -> 16): 17 java/lang/IllegalArgumentException
      // try (19 -> 22): 22 java/lang/IllegalArgumentException
   }

   public static final void m_2_3044(long var0, @Nullable Player var2, byte var3, @NotNull PacketWrapper var4) {
      long var5 = (var0 << 8 | (long)var3 << 56 >>> 56) ^ a;

      try {
         if (var2 == null) {
            return;
         }
      } catch (IllegalArgumentException var9) {
         throw a(var9);
      }

      try {
         PacketEvents.getAPI().getPlayerManager().writePacket(var2, var4);
      } catch (IllegalArgumentException var8) {
         System.out.println((Object)a(10738, 684672560569941262L ^ var5));
      }
   }

   public static final void m_0_3045(long var0, @NotNull Player var2, @NotNull PacketWrapper var3) {
      var0 = a ^ var0;

      try {
         PacketEvents.getAPI().getPlayerManager().receivePacketSilently(var2, var3);
      } catch (IllegalArgumentException var5) {
         System.out.println((Object)a(10738, 684627545437354731L ^ var0));
      }
   }

   public static final boolean m_2_3047(long param0, @NotNull PacketWrapper param2, byte param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 0
      // 01: bipush 8
      // 03: lshl
      // 04: iload 3
      // 05: i2l
      // 06: bipush 56
      // 08: lshl
      // 09: bipush 56
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic me/rerere/matrix/_/la.a J
      // 10: lxor
      // 11: lstore 4
      // 13: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 16: istore 6
      // 18: aload 2
      // 19: astore 7
      // 1b: aload 7
      // 1d: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientAttack
      // 20: iload 6
      // 22: ifeq 4c
      // 25: ifeq 37
      // 28: goto 2f
      // 2b: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2e: athrow
      // 2f: bipush 1
      // 30: goto 69
      // 33: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 36: athrow
      // 37: aload 7
      // 39: iload 3
      // 3a: iflt 50
      // 3d: iload 6
      // 3f: ifeq 50
      // 42: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity
      // 45: goto 4c
      // 48: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4b: athrow
      // 4c: ifeq 68
      // 4f: aload 2
      // 50: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity
      // 53: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity.getAction ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity$InteractAction;
      // 56: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity$InteractAction.ATTACK Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientInteractEntity$InteractAction;
      // 59: if_acmpne 64
      // 5c: bipush 1
      // 5d: goto 69
      // 60: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 63: athrow
      // 64: bipush 0
      // 65: goto 69
      // 68: bipush 0
      // 69: ireturn
      // try (17 -> 22): 23 java/lang/IllegalArgumentException
      // try (21 -> 27): 27 java/lang/IllegalArgumentException
      // try (29 -> 35): 36 java/lang/IllegalArgumentException
      // try (40 -> 46): 46 java/lang/IllegalArgumentException
   }

   public static final boolean m_6_3048(@Nullable PacketWrapper param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/la.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 09: istore 3
      // 0a: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 0d: invokevirtual me/rerere/matrix/_/q.h ()Lme/rerere/matrix/_/w;
      // 10: getstatic me/rerere/matrix/_/w.speed Lme/rerere/matrix/_/w;
      // 13: checkcast java/lang/Enum
      // 16: invokevirtual me/rerere/matrix/_/w.compareTo (Ljava/lang/Enum;)I
      // 19: iflt 66
      // 1c: aload 0
      // 1d: dup
      // 1e: ifnull 61
      // 21: goto 28
      // 24: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 27: athrow
      // 28: astore 4
      // 2a: bipush 0
      // 2b: istore 5
      // 2d: iload 3
      // 2e: ifne 4f
      // 31: aload 4
      // 33: lload 1
      // 34: lconst_0
      // 35: lcmp
      // 36: iflt 50
      // 39: dup
      // 3a: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerInput
      // 3d: ifne 50
      // 40: goto 47
      // 43: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 46: athrow
      // 47: pop
      // 48: goto 4f
      // 4b: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4e: athrow
      // 4f: aconst_null
      // 50: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerInput
      // 53: dup
      // 54: ifnull 61
      // 57: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientPlayerInput.isShift ()Z
      // 5a: goto b5
      // 5d: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 60: athrow
      // 61: pop
      // 62: bipush 0
      // 63: goto b5
      // 66: aload 0
      // 67: dup
      // 68: ifnull a4
      // 6b: astore 4
      // 6d: bipush 0
      // 6e: istore 5
      // 70: iload 3
      // 71: ifne 92
      // 74: aload 4
      // 76: lload 1
      // 77: lconst_0
      // 78: lcmp
      // 79: ifle 93
      // 7c: dup
      // 7d: instanceof me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction
      // 80: ifne 93
      // 83: goto 8a
      // 86: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 89: athrow
      // 8a: pop
      // 8b: goto 92
      // 8e: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 91: athrow
      // 92: aconst_null
      // 93: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction
      // 96: dup
      // 97: ifnull a4
      // 9a: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction.getAction ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action;
      // 9d: goto a6
      // a0: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // a3: athrow
      // a4: pop
      // a5: aconst_null
      // a6: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action.START_SNEAKING Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/client/WrapperPlayClientEntityAction$Action;
      // a9: if_acmpne b4
      // ac: bipush 1
      // ad: goto b5
      // b0: invokestatic me/rerere/matrix/_/la.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // b3: athrow
      // b4: bipush 0
      // b5: ireturn
      // try (6 -> 15): 16 java/lang/IllegalArgumentException
      // try (21 -> 31): 32 java/lang/IllegalArgumentException
      // try (23 -> 35): 36 java/lang/IllegalArgumentException
      // try (39 -> 44): 44 java/lang/IllegalArgumentException
      // try (55 -> 65): 66 java/lang/IllegalArgumentException
      // try (57 -> 69): 70 java/lang/IllegalArgumentException
      // try (73 -> 78): 78 java/lang/IllegalArgumentException
      // try (82 -> 86): 86 java/lang/IllegalArgumentException
   }

   public static void m_6_3049(String var0) {
      fd_2_1478 = var0;
   }

   public static String m_6_3050() {
      return fd_2_1478;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9871;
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
            throw new RuntimeException("me/rerere/matrix/_/la", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/la" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
