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
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketListenerAbstract;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class zq extends PacketListenerAbstract {
   private static boolean fd_2_1814;
   private final boolean fd_0_1815 = hi.fd_6g_1379;
   @NotNull
   public static final rt angle;
   private final boolean fd_6_1816 = hi.fd_6e_1392;
   private static Matrix[] fd_4_1817;
   private static final long a = aq.a(2302206579714594429L, -1521969715273124455L, MethodHandles.lookup().lookupClass()).a(23848896542565L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   static {
      Matrix[] var10000 = new Matrix[1];
      long var0 = a ^ 3682629695293L;
      m_6_3865(var10000);
      Cipher var2;
      Cipher var12 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var12.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "¥\u0016F»³ïX\u0004>\b°\u001eöí}\u0082ÔN7\u0002\u00135\r\\ºàZ\u0094ä×}Êª,lÉ8\u001e©Ä\t\u009aGâR\u0090àª\u000bhgðwê¼¿Á\u0014\rø\u000b\u007f]>v\"8ú\u008eL\u0080[\u0083Â\u0007\u0088©Ó\u0089\u009a7\u0002Ó0x\f«iÀ\u0083_\u0000ÎË_²¶èêcÏsÿx\u0084P©\"ØÌÒ\u0082Û\u0082µeDnú\u0085æ¹uò JÓk1Cáé\u0094¥L\u0084â\u008fÛ\u0093ëý\u0085\t9¡(÷}\u0019\u0007\u009fÿ\u0085\u001d\u0017iö\u009e\u001cU\u001e\u0010¼\u0083é\u0005p÷8\u0083\u00986ÃÑh¸mòG¹\u0092w\u00967\u009a\\*\n*\u008b\u0004\u0095÷ç\u0084T\u0096/\u0001\u0010\u009f\u0012<\u009fPü&%Mí\tÈøð\u001fþÊ<\u008eôiÂF\u0011ªçÊ\u009d\u0084\u007f®>\u0014\u0010Óyì®·+Ë½\u0083ù\u0016~sÊmf´]\u0087\u0081nÉCëM\u0010í ª\u008bñn*#uY\u000bg\u0092Ò\u008f\u008d\u0006øíA";
      int var8 = "¥\u0016F»³ïX\u0004>\b°\u001eöí}\u0082ÔN7\u0002\u00135\r\\ºàZ\u0094ä×}Êª,lÉ8\u001e©Ä\t\u009aGâR\u0090àª\u000bhgðwê¼¿Á\u0014\rø\u000b\u007f]>v\"8ú\u008eL\u0080[\u0083Â\u0007\u0088©Ó\u0089\u009a7\u0002Ó0x\f«iÀ\u0083_\u0000ÎË_²¶èêcÏsÿx\u0084P©\"ØÌÒ\u0082Û\u0082µeDnú\u0085æ¹uò JÓk1Cáé\u0094¥L\u0084â\u008fÛ\u0093ëý\u0085\t9¡(÷}\u0019\u0007\u009fÿ\u0085\u001d\u0017iö\u009e\u001cU\u001e\u0010¼\u0083é\u0005p÷8\u0083\u00986ÃÑh¸mòG¹\u0092w\u00967\u009a\\*\n*\u008b\u0004\u0095÷ç\u0084T\u0096/\u0001\u0010\u009f\u0012<\u009fPü&%Mí\tÈøð\u001fþÊ<\u008eôiÂF\u0011ªçÊ\u009d\u0084\u007f®>\u0014\u0010Óyì®·+Ë½\u0083ù\u0016~sÊmf´]\u0087\u0081nÉCëM\u0010í ª\u008bñn*#uY\u000bg\u0092Ò\u008f\u008d\u0006øíA"
         .length();
      char var5 = 'X';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var14 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var14;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            angle = new rt(null);
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   public void onPacketSend(@NotNull PacketSendEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/zq.a J
      // 003: ldc2_w 5696111270056
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00b: istore 4
      // 00d: getstatic me/rerere/matrix/_/zq.fd_2_1814 Z
      // 010: ifne 018
      // 013: return
      // 014: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 017: athrow
      // 018: aload 1
      // 019: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getPacketType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 01c: astore 5
      // 01e: aload 5
      // 020: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.ENTITY_METADATA Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 023: iload 4
      // 025: ifne 25f
      // 028: if_acmpne 253
      // 02b: goto 032
      // 02e: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 031: athrow
      // 032: aload 0
      // 033: getfield me/rerere/matrix/_/zq.fd_0_1815 Z
      // 036: ifne 045
      // 039: goto 040
      // 03c: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03f: athrow
      // 040: return
      // 041: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 044: athrow
      // 045: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata
      // 048: dup
      // 049: aload 1
      // 04a: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 04d: astore 6
      // 04f: aload 6
      // 051: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata.getEntityId ()I
      // 054: istore 7
      // 056: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 059: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 05c: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 05f: aload 1
      // 060: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getUser ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User;
      // 063: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User.getUUID ()Ljava/util/UUID;
      // 066: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 069: astore 8
      // 06b: iload 4
      // 06d: ifne 0b5
      // 070: aload 8
      // 072: dup
      // 073: ifnull 0b4
      // 076: goto 07d
      // 079: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07c: athrow
      // 07d: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 080: dup
      // 081: ifnull 0b4
      // 084: goto 08b
      // 087: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08a: athrow
      // 08b: invokeinterface org/bukkit/entity/Player.getEntityId ()I 1
      // 090: iload 4
      // 092: ifne 0b1
      // 095: goto 09c
      // 098: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09b: athrow
      // 09c: iload 7
      // 09e: if_icmpne 0b0
      // 0a1: goto 0a8
      // 0a4: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a7: athrow
      // 0a8: bipush 1
      // 0a9: goto 0b6
      // 0ac: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0af: athrow
      // 0b0: bipush 0
      // 0b1: goto 0b6
      // 0b4: pop
      // 0b5: bipush 0
      // 0b6: ifeq 0ba
      // 0b9: return
      // 0ba: aload 8
      // 0bc: dup
      // 0bd: ifnull 0de
      // 0c0: invokevirtual me/rerere/matrix/_/mk.m_h_R16 ()Lme/rerere/matrix/_/bh;
      // 0c3: dup
      // 0c4: ifnull 0de
      // 0c7: goto 0ce
      // 0ca: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0cd: athrow
      // 0ce: iload 7
      // 0d0: invokevirtual me/rerere/matrix/_/bh.h (I)Lme/rerere/matrix/_/dg;
      // 0d3: dup
      // 0d4: ifnonnull 0e4
      // 0d7: goto 0de
      // 0da: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0dd: athrow
      // 0de: pop
      // 0df: return
      // 0e0: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e3: athrow
      // 0e4: astore 9
      // 0e6: aload 9
      // 0e8: bipush 0
      // 0e9: anewarray 247
      // 0ec: invokevirtual me/rerere/matrix/_/dg.m_6_R7 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;
      // 0ef: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityTypes.PLAYER Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/type/EntityType;
      // 0f2: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0f5: ifeq 4db
      // 0f8: aload 6
      // 0fa: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerEntityMetadata.getEntityMetadata ()Ljava/util/List;
      // 0fd: checkcast java/lang/Iterable
      // 100: astore 10
      // 102: nop
      // 103: bipush 0
      // 104: istore 11
      // 106: aload 10
      // 108: astore 12
      // 10a: new java/util/ArrayList
      // 10d: dup
      // 10e: invokespecial java/util/ArrayList.<init> ()V
      // 111: checkcast java/util/Collection
      // 114: astore 13
      // 116: bipush 0
      // 117: istore 14
      // 119: aload 12
      // 11b: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 120: astore 15
      // 122: aload 15
      // 124: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 129: ifeq 187
      // 12c: aload 15
      // 12e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 133: astore 16
      // 135: aload 16
      // 137: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData
      // 13a: astore 17
      // 13c: bipush 0
      // 13d: istore 18
      // 13f: aload 17
      // 141: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.getIndex ()I
      // 144: iload 4
      // 146: ifne 194
      // 149: iload 4
      // 14b: ifne 171
      // 14e: goto 155
      // 151: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 154: athrow
      // 155: getstatic me/rerere/matrix/C__/C_0k_48.fd_6_119 Lme/rerere/matrix/C__/C_0k_48;
      // 158: bipush 0
      // 159: anewarray 247
      // 15c: invokevirtual me/rerere/matrix/C__/C_0k_48.m_2_450 ([Ljava/lang/Object;)I
      // 15f: if_icmpne 174
      // 162: goto 169
      // 165: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 168: athrow
      // 169: bipush 1
      // 16a: goto 171
      // 16d: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 170: athrow
      // 171: goto 175
      // 174: bipush 0
      // 175: ifeq 122
      // 178: aload 13
      // 17a: aload 16
      // 17c: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 181: pop
      // 182: iload 4
      // 184: ifeq 122
      // 187: aload 13
      // 189: checkcast java/util/List
      // 18c: nop
      // 18d: checkcast java/lang/Iterable
      // 190: astore 10
      // 192: nop
      // 193: bipush 0
      // 194: istore 11
      // 196: aload 10
      // 198: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 19d: astore 12
      // 19f: aload 12
      // 1a1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1a6: ifeq 24d
      // 1a9: aload 12
      // 1ab: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1b0: astore 13
      // 1b2: aload 13
      // 1b4: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData
      // 1b7: astore 14
      // 1b9: bipush 0
      // 1ba: istore 15
      // 1bc: iload 4
      // 1be: ifne 24e
      // 1c1: iload 4
      // 1c3: ifne 248
      // 1c6: goto 1cd
      // 1c9: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1cc: athrow
      // 1cd: aload 14
      // 1cf: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.getType ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;
      // 1d2: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataTypes.FLOAT Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityDataType;
      // 1d5: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1d8: ifeq 246
      // 1db: goto 1e2
      // 1de: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e1: athrow
      // 1e2: aload 14
      // 1e4: iload 4
      // 1e6: ifne 231
      // 1e9: goto 1f0
      // 1ec: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1ef: athrow
      // 1f0: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.getValue ()Ljava/lang/Object;
      // 1f3: dup
      // 1f4: sipush 12166
      // 1f7: ldc2_w 4500104969951924641
      // 1fa: lload 2
      // 1fb: lxor
      // 1fc: invokedynamic j (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/zq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 204: checkcast java/lang/Float
      // 207: invokevirtual java/lang/Float.floatValue ()F
      // 20a: fconst_0
      // 20b: fcmpl
      // 20c: ifle 246
      // 20f: goto 216
      // 212: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 215: athrow
      // 216: aload 14
      // 218: sipush 8763
      // 21b: ldc2_w 1725306844081544221
      // 21e: lload 2
      // 21f: lxor
      // 220: invokedynamic j (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/zq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 228: aload 14
      // 22a: goto 231
      // 22d: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 230: athrow
      // 231: invokestatic java/lang/Math.random ()D
      // 234: ldc_w 20.0
      // 237: f2d
      // 238: dmul
      // 239: d2f
      // 23a: ldc_w 0.1
      // 23d: invokestatic me/rerere/matrix/thirdparty/kotlin/ranges/RangesKt.coerceAtLeast (FF)F
      // 240: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 243: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/entity/data/EntityData.setValue (Ljava/lang/Object;)V
      // 246: nop
      // 247: nop
      // 248: iload 4
      // 24a: ifeq 19f
      // 24d: nop
      // 24e: iload 4
      // 250: ifeq 4db
      // 253: aload 5
      // 255: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.PLAYER_INFO Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 258: goto 25f
      // 25b: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 25e: athrow
      // 25f: iload 4
      // 261: ifne 3b9
      // 264: if_acmpne 3ad
      // 267: goto 26e
      // 26a: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 26d: athrow
      // 26e: aload 0
      // 26f: getfield me/rerere/matrix/_/zq.fd_6_1816 Z
      // 272: ifne 281
      // 275: goto 27c
      // 278: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 27b: athrow
      // 27c: return
      // 27d: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 280: athrow
      // 281: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 284: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 287: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 28a: aload 1
      // 28b: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getUser ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User;
      // 28e: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User.getUUID ()Ljava/util/UUID;
      // 291: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 294: astore 6
      // 296: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo
      // 299: dup
      // 29a: aload 1
      // 29b: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 29e: astore 7
      // 2a0: aload 7
      // 2a2: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo.getPlayerDataList ()Ljava/util/List;
      // 2a5: checkcast java/lang/Iterable
      // 2a8: astore 9
      // 2aa: bipush 0
      // 2ab: istore 10
      // 2ad: aload 9
      // 2af: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 2b4: astore 11
      // 2b6: aload 11
      // 2b8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2bd: ifeq 30a
      // 2c0: aload 11
      // 2c2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2c7: astore 12
      // 2c9: aload 12
      // 2cb: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo$PlayerData
      // 2ce: astore 13
      // 2d0: bipush 0
      // 2d1: istore 14
      // 2d3: iload 4
      // 2d5: ifne 30b
      // 2d8: iload 4
      // 2da: ifne 2ff
      // 2dd: goto 2e4
      // 2e0: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2e3: athrow
      // 2e4: aload 13
      // 2e6: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo$PlayerData.getUser ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/UserProfile;
      // 2e9: dup
      // 2ea: ifnull 302
      // 2ed: goto 2f4
      // 2f0: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f3: athrow
      // 2f4: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/UserProfile.getUUID ()Ljava/util/UUID;
      // 2f7: pop
      // 2f8: goto 2ff
      // 2fb: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2fe: athrow
      // 2ff: goto 303
      // 302: pop
      // 303: nop
      // 304: nop
      // 305: iload 4
      // 307: ifeq 2b6
      // 30a: nop
      // 30b: getstatic me/rerere/matrix/thirdparty/kotlin/Unit.INSTANCE Lme/rerere/matrix/thirdparty/kotlin/Unit;
      // 30e: astore 8
      // 310: aload 7
      // 312: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo.getPlayerDataList ()Ljava/util/List;
      // 315: checkcast java/lang/Iterable
      // 318: astore 9
      // 31a: bipush 0
      // 31b: istore 10
      // 31d: aload 9
      // 31f: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 324: astore 11
      // 326: aload 11
      // 328: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 32d: ifeq 3a7
      // 330: aload 11
      // 332: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 337: astore 12
      // 339: aload 12
      // 33b: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo$PlayerData
      // 33e: astore 13
      // 340: bipush 0
      // 341: istore 14
      // 343: aload 13
      // 345: bipush 0
      // 346: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo$PlayerData.setPing (I)V
      // 349: iload 4
      // 34b: ifne 3a8
      // 34e: iload 4
      // 350: ifne 3a2
      // 353: goto 35a
      // 356: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 359: athrow
      // 35a: aload 13
      // 35c: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo$PlayerData.getGameMode ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode;
      // 35f: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode.SPECTATOR Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode;
      // 362: if_acmpeq 3a0
      // 365: goto 36c
      // 368: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36b: athrow
      // 36c: aload 6
      // 36e: dup
      // 36f: ifnull 387
      // 372: goto 379
      // 375: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 378: athrow
      // 379: bipush 0
      // 37a: anewarray 247
      // 37d: invokevirtual me/rerere/matrix/_/mk.m_6_R2 ([Ljava/lang/Object;)Ljava/util/UUID;
      // 380: goto 389
      // 383: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 386: athrow
      // 387: pop
      // 388: aconst_null
      // 389: aload 8
      // 38b: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 38e: ifne 3a0
      // 391: aload 13
      // 393: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode.SURVIVAL Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode;
      // 396: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfo$PlayerData.setGameMode (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode;)V
      // 399: goto 3a0
      // 39c: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 39f: athrow
      // 3a0: nop
      // 3a1: nop
      // 3a2: iload 4
      // 3a4: ifeq 326
      // 3a7: nop
      // 3a8: iload 4
      // 3aa: ifeq 4db
      // 3ad: aload 5
      // 3af: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server.PLAYER_INFO_UPDATE Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketType$Play$Server;
      // 3b2: goto 3b9
      // 3b5: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3b8: athrow
      // 3b9: if_acmpne 4db
      // 3bc: aload 0
      // 3bd: getfield me/rerere/matrix/_/zq.fd_6_1816 Z
      // 3c0: ifne 3cf
      // 3c3: goto 3ca
      // 3c6: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c9: athrow
      // 3ca: return
      // 3cb: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3ce: athrow
      // 3cf: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 3d2: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 3d5: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 3d8: aload 1
      // 3d9: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent.getUser ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User;
      // 3dc: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User.getUUID ()Ljava/util/UUID;
      // 3df: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 3e2: astore 6
      // 3e4: new me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate
      // 3e7: dup
      // 3e8: aload 1
      // 3e9: invokespecial me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/event/PacketSendEvent;)V
      // 3ec: astore 7
      // 3ee: aload 7
      // 3f0: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate.getEntries ()Ljava/util/List;
      // 3f3: checkcast java/lang/Iterable
      // 3f6: astore 9
      // 3f8: bipush 0
      // 3f9: istore 10
      // 3fb: aload 9
      // 3fd: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 402: astore 11
      // 404: aload 11
      // 406: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 40b: ifeq 43d
      // 40e: aload 11
      // 410: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 415: astore 12
      // 417: aload 12
      // 419: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate$PlayerInfo
      // 41c: astore 13
      // 41e: bipush 0
      // 41f: istore 14
      // 421: aload 13
      // 423: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate$PlayerInfo.getGameProfile ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/UserProfile;
      // 426: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/UserProfile.getUUID ()Ljava/util/UUID;
      // 429: pop
      // 42a: nop
      // 42b: nop
      // 42c: iload 4
      // 42e: ifne 43e
      // 431: iload 4
      // 433: ifeq 404
      // 436: goto 43d
      // 439: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 43c: athrow
      // 43d: nop
      // 43e: getstatic me/rerere/matrix/thirdparty/kotlin/Unit.INSTANCE Lme/rerere/matrix/thirdparty/kotlin/Unit;
      // 441: astore 8
      // 443: aload 7
      // 445: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate.getEntries ()Ljava/util/List;
      // 448: checkcast java/lang/Iterable
      // 44b: astore 9
      // 44d: bipush 0
      // 44e: istore 10
      // 450: aload 9
      // 452: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 457: astore 11
      // 459: aload 11
      // 45b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 460: ifeq 4da
      // 463: aload 11
      // 465: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 46a: astore 12
      // 46c: aload 12
      // 46e: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate$PlayerInfo
      // 471: astore 13
      // 473: bipush 0
      // 474: istore 14
      // 476: aload 13
      // 478: bipush 0
      // 479: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate$PlayerInfo.setLatency (I)V
      // 47c: iload 4
      // 47e: ifne 4db
      // 481: iload 4
      // 483: ifne 4d5
      // 486: goto 48d
      // 489: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 48c: athrow
      // 48d: aload 13
      // 48f: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate$PlayerInfo.getGameMode ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode;
      // 492: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode.SPECTATOR Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode;
      // 495: if_acmpeq 4d3
      // 498: goto 49f
      // 49b: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 49e: athrow
      // 49f: aload 6
      // 4a1: dup
      // 4a2: ifnull 4ba
      // 4a5: goto 4ac
      // 4a8: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4ab: athrow
      // 4ac: bipush 0
      // 4ad: anewarray 247
      // 4b0: invokevirtual me/rerere/matrix/_/mk.m_6_R2 ([Ljava/lang/Object;)Ljava/util/UUID;
      // 4b3: goto 4bc
      // 4b6: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4b9: athrow
      // 4ba: pop
      // 4bb: aconst_null
      // 4bc: aload 8
      // 4be: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 4c1: ifne 4d3
      // 4c4: aload 13
      // 4c6: getstatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode.SURVIVAL Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode;
      // 4c9: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/wrapper/play/server/WrapperPlayServerPlayerInfoUpdate$PlayerInfo.setGameMode (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/GameMode;)V
      // 4cc: goto 4d3
      // 4cf: invokestatic me/rerere/matrix/_/zq.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4d2: athrow
      // 4d3: nop
      // 4d4: nop
      // 4d5: iload 4
      // 4d7: ifeq 459
      // 4da: nop
      // 4db: return
      // try (6 -> 9): 9 me/rerere/matrix/_/ls
      // try (14 -> 19): 20 me/rerere/matrix/_/ls
      // try (18 -> 25): 26 me/rerere/matrix/_/ls
      // try (22 -> 29): 29 me/rerere/matrix/_/ls
      // try (47 -> 52): 53 me/rerere/matrix/_/ls
      // try (49 -> 58): 59 me/rerere/matrix/_/ls
      // try (55 -> 64): 65 me/rerere/matrix/_/ls
      // try (61 -> 69): 70 me/rerere/matrix/_/ls
      // try (67 -> 74): 74 me/rerere/matrix/_/ls
      // try (82 -> 88): 89 me/rerere/matrix/_/ls
      // try (85 -> 95): 96 me/rerere/matrix/_/ls
      // try (91 -> 100): 100 me/rerere/matrix/_/ls
      // try (140 -> 146): 147 me/rerere/matrix/_/ls
      // try (144 -> 154): 155 me/rerere/matrix/_/ls
      // try (149 -> 158): 159 me/rerere/matrix/_/ls
      // try (192 -> 196): 197 me/rerere/matrix/_/ls
      // try (194 -> 204): 205 me/rerere/matrix/_/ls
      // try (199 -> 210): 211 me/rerere/matrix/_/ls
      // try (207 -> 226): 227 me/rerere/matrix/_/ls
      // try (213 -> 237): 238 me/rerere/matrix/_/ls
      // try (254 -> 258): 259 me/rerere/matrix/_/ls
      // try (261 -> 264): 265 me/rerere/matrix/_/ls
      // try (263 -> 270): 271 me/rerere/matrix/_/ls
      // try (267 -> 274): 274 me/rerere/matrix/_/ls
      // try (309 -> 313): 314 me/rerere/matrix/_/ls
      // try (311 -> 320): 321 me/rerere/matrix/_/ls
      // try (316 -> 325): 326 me/rerere/matrix/_/ls
      // try (357 -> 364): 365 me/rerere/matrix/_/ls
      // try (362 -> 371): 372 me/rerere/matrix/_/ls
      // try (367 -> 377): 378 me/rerere/matrix/_/ls
      // try (374 -> 384): 384 me/rerere/matrix/_/ls
      // try (388 -> 394): 395 me/rerere/matrix/_/ls
      // try (402 -> 406): 407 me/rerere/matrix/_/ls
      // try (409 -> 413): 414 me/rerere/matrix/_/ls
      // try (410 -> 417): 417 me/rerere/matrix/_/ls
      // try (452 -> 462): 463 me/rerere/matrix/_/ls
      // try (488 -> 495): 496 me/rerere/matrix/_/ls
      // try (493 -> 502): 503 me/rerere/matrix/_/ls
      // try (498 -> 508): 509 me/rerere/matrix/_/ls
      // try (505 -> 515): 515 me/rerere/matrix/_/ls
      // try (519 -> 525): 526 me/rerere/matrix/_/ls
   }

   public static void m_6_3865(Matrix[] var0) {
      fd_4_1817 = var0;
   }

   public static Matrix[] m_6_3866() {
      return fd_4_1817;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11115;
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
            throw new RuntimeException("me/rerere/matrix/_/zq", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/zq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
