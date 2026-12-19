package me.rerere.matrix._;

import com.google.common.collect.Maps;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_0D_14;
import me.rerere.matrix.C__.C_62_246;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public final class uk implements Listener {
   @NotNull
   private final Map fd_2_1713;
   @NotNull
   private final C_0D_14 fd_6_1714;
   private static boolean fd_0_1715;
   private static final long a = aq.a(-1743888830586404496L, -7280977755588639281L, MethodHandles.lookup().lookupClass()).a(39667421712326L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long[] f;
   private static final Long[] g;
   private static final Map h;
   private static final Object[] i = new Object[31];
   private static final String[] j = new String[31];

   @EventHandler
   public final void m_6_3610(@NotNull PlayerJoinEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/uk.a J
      // 03: ldc2_w 60683772689494
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: invokevirtual org/bukkit/event/player/PlayerJoinEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 11: astore 5
      // 13: aload 5
      // 15: iload 4
      // 17: ifeq 38
      // 1a: invokeinterface org/bukkit/entity/Player.isOnline ()Z 1
      // 1f: ifne 2e
      // 22: goto 29
      // 25: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 28: athrow
      // 29: return
      // 2a: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2d: athrow
      // 2e: aload 5
      // 30: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 35: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/util/UUID;)Lorg/bukkit/entity/Player;
      // 38: ifnonnull 3c
      // 3b: return
      // 3c: aload 0
      // 3d: aload 5
      // 3f: invokevirtual me/rerere/matrix/_/uk.m_6_R0 (Lorg/bukkit/entity/Player;)V
      // 42: return
      // try (9 -> 14): 15 me/rerere/matrix/_/ls
      // try (12 -> 18): 18 me/rerere/matrix/_/ls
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
      // 001: pop
      // 002: getstatic me/rerere/matrix/_/uk.a J
      // 005: ldc2_w 24157908379983
      // 008: lxor
      // 009: lstore 2
      // 00a: lload 2
      // 00b: dup2
      // 00c: ldc2_w 49193920991628
      // 00f: lxor
      // 010: lstore 4
      // 012: dup2
      // 013: ldc2_w 71362196618418
      // 016: lxor
      // 017: lstore 6
      // 019: pop2
      // 01a: aload 0
      // 01b: getfield me/rerere/matrix/_/uk.fd_2_1713 Ljava/util/Map;
      // 01e: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 023: checkcast java/lang/Iterable
      // 026: astore 9
      // 028: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 02b: nop
      // 02c: bipush 0
      // 02d: istore 10
      // 02f: istore 8
      // 031: aload 9
      // 033: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 038: astore 11
      // 03a: aload 11
      // 03c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 041: ifeq 0c8
      // 044: aload 11
      // 046: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 04b: astore 12
      // 04d: aload 12
      // 04f: checkcast me/rerere/matrix/_/mk
      // 052: astore 13
      // 054: bipush 0
      // 055: istore 14
      // 057: iload 8
      // 059: ifne 0c9
      // 05c: iload 8
      // 05e: ifne 0ad
      // 061: goto 068
      // 064: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 067: athrow
      // 068: aload 13
      // 06a: invokevirtual me/rerere/matrix/_/mk.m_h_R5 ()Lme/rerere/matrix/_/py;
      // 06d: ldc me/rerere/matrix/C__/C_4k_226
      // 06f: lload 4
      // 071: bipush 2
      // 072: anewarray 4
      // 075: dup_x2
      // 076: dup_x2
      // 077: pop
      // 078: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07b: bipush 1
      // 07c: swap
      // 07d: aastore
      // 07e: dup_x1
      // 07f: swap
      // 080: bipush 0
      // 081: swap
      // 082: aastore
      // 083: invokevirtual me/rerere/matrix/_/py.m_6_R2 ([Ljava/lang/Object;)Lme/rerere/matrix/_/kf;
      // 086: checkcast me/rerere/matrix/C__/C_4k_226
      // 089: dup
      // 08a: ifnull 0b0
      // 08d: goto 094
      // 090: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 093: athrow
      // 094: lload 6
      // 096: bipush 1
      // 097: anewarray 4
      // 09a: dup_x2
      // 09b: dup_x2
      // 09c: pop
      // 09d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a0: bipush 0
      // 0a1: swap
      // 0a2: aastore
      // 0a3: invokevirtual me/rerere/matrix/C__/C_4k_226.m_4_1915 ([Ljava/lang/Object;)V
      // 0a6: goto 0ad
      // 0a9: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ac: athrow
      // 0ad: goto 0b1
      // 0b0: pop
      // 0b1: aload 13
      // 0b3: bipush 0
      // 0b4: anewarray 4
      // 0b7: invokevirtual me/rerere/matrix/_/mk.m_6_R13 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_2G_130;
      // 0ba: bipush 0
      // 0bb: anewarray 4
      // 0be: invokevirtual me/rerere/matrix/C__/C_2G_130.m_6_R1 ([Ljava/lang/Object;)V
      // 0c1: nop
      // 0c2: nop
      // 0c3: iload 8
      // 0c5: ifeq 03a
      // 0c8: nop
      // 0c9: aload 0
      // 0ca: getfield me/rerere/matrix/_/uk.fd_2_1713 Ljava/util/Map;
      // 0cd: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 0d2: checkcast java/lang/Iterable
      // 0d5: astore 10
      // 0d7: nop
      // 0d8: bipush 0
      // 0d9: istore 11
      // 0db: aload 10
      // 0dd: astore 12
      // 0df: new java/util/ArrayList
      // 0e2: dup
      // 0e3: invokespecial java/util/ArrayList.<init> ()V
      // 0e6: checkcast java/util/Collection
      // 0e9: astore 13
      // 0eb: bipush 0
      // 0ec: istore 14
      // 0ee: aload 12
      // 0f0: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 0f5: astore 15
      // 0f7: aload 15
      // 0f9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0fe: ifeq 143
      // 101: aload 15
      // 103: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 108: astore 16
      // 10a: aload 16
      // 10c: checkcast me/rerere/matrix/_/mk
      // 10f: astore 17
      // 111: bipush 0
      // 112: istore 18
      // 114: aload 17
      // 116: invokevirtual me/rerere/matrix/_/mk.m_h_R12 ()Z
      // 119: iload 8
      // 11b: ifne 16c
      // 11e: iload 8
      // 120: ifne 13d
      // 123: goto 12a
      // 126: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 129: athrow
      // 12a: ifeq 0f7
      // 12d: goto 134
      // 130: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 133: athrow
      // 134: aload 13
      // 136: aload 16
      // 138: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 13d: pop
      // 13e: iload 8
      // 140: ifeq 0f7
      // 143: aload 13
      // 145: checkcast java/util/List
      // 148: nop
      // 149: checkcast java/lang/Iterable
      // 14c: astore 10
      // 14e: nop
      // 14f: bipush 0
      // 150: istore 11
      // 152: aload 10
      // 154: astore 12
      // 156: new java/util/ArrayList
      // 159: dup
      // 15a: aload 10
      // 15c: getstatic me/rerere/matrix/_/uk.e J
      // 15f: l2i
      // 160: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
      // 163: invokespecial java/util/ArrayList.<init> (I)V
      // 166: checkcast java/util/Collection
      // 169: astore 13
      // 16b: bipush 0
      // 16c: istore 14
      // 16e: aload 12
      // 170: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 175: astore 15
      // 177: aload 15
      // 179: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 17e: ifeq 1b4
      // 181: aload 15
      // 183: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 188: astore 16
      // 18a: aload 13
      // 18c: aload 16
      // 18e: checkcast me/rerere/matrix/_/mk
      // 191: astore 17
      // 193: iload 8
      // 195: ifne 1b6
      // 198: astore 19
      // 19a: bipush 0
      // 19b: istore 18
      // 19d: aload 17
      // 19f: bipush 0
      // 1a0: anewarray 4
      // 1a3: invokevirtual me/rerere/matrix/_/mk.m_6_R2 ([Ljava/lang/Object;)Ljava/util/UUID;
      // 1a6: aload 19
      // 1a8: swap
      // 1a9: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 1ae: pop
      // 1af: iload 8
      // 1b1: ifeq 177
      // 1b4: aload 13
      // 1b6: checkcast java/util/List
      // 1b9: nop
      // 1ba: astore 9
      // 1bc: aload 0
      // 1bd: getfield me/rerere/matrix/_/uk.fd_2_1713 Ljava/util/Map;
      // 1c0: invokeinterface java/util/Map.clear ()V 1
      // 1c5: bipush 0
      // 1c6: anewarray 4
      // 1c9: invokestatic me/rerere/matrix/_/py.m_6_R1 ([Ljava/lang/Object;)V
      // 1cc: invokestatic org/bukkit/Bukkit.getOnlinePlayers ()Ljava/util/Collection;
      // 1cf: checkcast java/lang/Iterable
      // 1d2: astore 10
      // 1d4: bipush 0
      // 1d5: istore 11
      // 1d7: aload 10
      // 1d9: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 1de: astore 12
      // 1e0: aload 12
      // 1e2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1e7: ifeq 215
      // 1ea: aload 12
      // 1ec: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1f1: astore 13
      // 1f3: aload 13
      // 1f5: checkcast org/bukkit/entity/Player
      // 1f8: astore 14
      // 1fa: bipush 0
      // 1fb: istore 15
      // 1fd: aload 0
      // 1fe: aload 14
      // 200: invokevirtual me/rerere/matrix/_/uk.m_6_R0 (Lorg/bukkit/entity/Player;)V
      // 203: nop
      // 204: iload 8
      // 206: ifne 220
      // 209: iload 8
      // 20b: ifeq 1e0
      // 20e: goto 215
      // 211: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 214: athrow
      // 215: nop
      // 216: aload 9
      // 218: checkcast java/lang/Iterable
      // 21b: astore 10
      // 21d: bipush 0
      // 21e: istore 11
      // 220: aload 10
      // 222: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 227: astore 12
      // 229: aload 12
      // 22b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 230: ifeq 292
      // 233: aload 12
      // 235: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 23a: astore 13
      // 23c: aload 13
      // 23e: checkcast java/util/UUID
      // 241: astore 14
      // 243: bipush 0
      // 244: istore 15
      // 246: iload 8
      // 248: ifne 293
      // 24b: iload 8
      // 24d: ifne 287
      // 250: goto 257
      // 253: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 256: athrow
      // 257: aload 0
      // 258: getfield me/rerere/matrix/_/uk.fd_2_1713 Ljava/util/Map;
      // 25b: aload 14
      // 25d: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 262: checkcast me/rerere/matrix/_/mk
      // 265: dup
      // 266: ifnull 28a
      // 269: goto 270
      // 26c: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 26f: athrow
      // 270: bipush 1
      // 271: bipush 1
      // 272: anewarray 4
      // 275: dup_x1
      // 276: swap
      // 277: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 27a: bipush 0
      // 27b: swap
      // 27c: aastore
      // 27d: invokevirtual me/rerere/matrix/_/mk.m_6y_3148 ([Ljava/lang/Object;)V
      // 280: goto 287
      // 283: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 286: athrow
      // 287: goto 28b
      // 28a: pop
      // 28b: nop
      // 28c: nop
      // 28d: iload 8
      // 28f: ifeq 229
      // 292: nop
      // 293: return
      // try (40 -> 44): 45 me/rerere/matrix/_/ls
      // try (42 -> 69): 70 me/rerere/matrix/_/ls
      // try (47 -> 83): 84 me/rerere/matrix/_/ls
      // try (131 -> 137): 138 me/rerere/matrix/_/ls
      // try (135 -> 141): 142 me/rerere/matrix/_/ls
      // try (228 -> 236): 237 me/rerere/matrix/_/ls
      // try (259 -> 263): 264 me/rerere/matrix/_/ls
      // try (261 -> 273): 274 me/rerere/matrix/_/ls
      // try (266 -> 286): 287 me/rerere/matrix/_/ls
   }

   public final void m_6_R0(@NotNull Player param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/uk.a J
      // 03: ldc2_w 55663548644416
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 13: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/util/UUID;)Lorg/bukkit/entity/Player;
      // 16: iload 4
      // 18: ifne 3d
      // 1b: ifnonnull 3c
      // 1e: goto 25
      // 21: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 24: athrow
      // 25: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 28: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 2b: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 2e: aload 1
      // 2f: invokedynamic get (Lorg/bukkit/entity/Player;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, me/rerere/matrix/_/uk.m_6_R1 (Lorg/bukkit/entity/Player;)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 34: invokevirtual java/util/logging/Logger.warning (Ljava/util/function/Supplier;)V
      // 37: return
      // 38: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3b: athrow
      // 3c: aload 1
      // 3d: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 42: astore 5
      // 44: invokestatic me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/PacketEvents.getAPI ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/PacketEventsAPI;
      // 47: invokevirtual me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/PacketEventsAPI.getPlayerManager ()Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/player/PlayerManager;
      // 4a: aload 1
      // 4b: invokeinterface me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/manager/player/PlayerManager.getUser (Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User; 2
      // 50: astore 6
      // 52: aload 6
      // 54: ifnonnull 5c
      // 57: return
      // 58: invokestatic me/rerere/matrix/_/uk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5b: athrow
      // 5c: new me/rerere/matrix/_/mk
      // 5f: dup
      // 60: aload 5
      // 62: aload 1
      // 63: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 68: aload 6
      // 6a: invokespecial me/rerere/matrix/_/mk.<init> (Ljava/util/UUID;Ljava/lang/String;Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/player/User;)V
      // 6d: astore 7
      // 6f: aload 0
      // 70: getfield me/rerere/matrix/_/uk.fd_2_1713 Ljava/util/Map;
      // 73: aload 5
      // 75: aload 7
      // 77: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 7c: pop
      // 7d: return
      // try (6 -> 12): 13 me/rerere/matrix/_/ls
      // try (11 -> 22): 22 me/rerere/matrix/_/ls
      // try (32 -> 35): 35 me/rerere/matrix/_/ls
   }

   @Nullable
   public final mk h(@NotNull UUID var1) {
      return (mk)this.fd_2_1713.get(var1);
   }

   @EventHandler
   public final void m_6_3617(@NotNull PlayerQuitEvent var1) {
      Player var2 = var1.getPlayer();
      this.fd_2_1713.remove(var2.getUniqueId());
   }

   public final void m_6_3618(@NotNull UUID var1) {
      this.fd_2_1713.remove(var1);
   }

   public uk() {
      long var1 = a ^ 95153855084642L;
      super();
      this.fd_2_1713 = Maps.newConcurrentMap();
      this.fd_6_1714 = new C_0D_14(this);
      FoliaSupport.INSTANCE
         .runTaskTimerAsync(new C_62_246(this.fd_6_1714), b(14103, 8882880142747568910L ^ var1), b(7023, 4953462729211488119L ^ var1));
      FoliaSupport.INSTANCE.runTaskTimerAsync(() -> {
         long var1x = a ^ 79411070418340L;
         long var3 = var1x ^ 85314095218752L;
         Iterable var6 = this.fd_2_1713.values();
         int var10000 = sb.m_2_3534();
         boolean var7 = false;
         Iterator var8 = var6.iterator();
         int var5 = var10000;

         while (var8.hasNext()) {
            Object var9 = var8.next();
            mk var10 = (mk)var9;
            boolean var11 = false;

            try {
               var10.m_h_R0().m_8_R0(new Object[]{var3});
               if (var5 != 0 && var5 != 0) {
                  continue;
               }
               break;
            } catch (ls var12) {
               throw a(var12);
            }
         }

         return Unit.INSTANCE;
      }, 1L, 1L);
      this.m_2_3619(new Object[0]);
   }

   @NotNull
   public final Map h() {
      return this.fd_2_1713;
   }

   public static void m_6_3620(boolean var0) {
      fd_0_1715 = var0;
   }

   public static boolean m_6_3621() {
      return fd_0_1715;
   }

   public static boolean m_2_3622() {
      boolean var0 = m_6_3621();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      a();
      long var16 = a ^ 3675146742780L;
      m_6_3620(true);
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[4];
      int var23 = 0;
      String var22 = "\u0015Z\u0011¬×e\u008a\u001a2¡6E\u0090^*«0(P_å^£K}F\u0094`\u000e±'ÑòC\f_m®ÌõmT¤·7êX[\u0091Ìè;D\u0087Ôq\t\u008ca\u008fø\u00adõÀ\b";
      int var24 = "\u0015Z\u0011¬×e\u008a\u001a2¡6E\u0090^*«0(P_å^£K}F\u0094`\u000e±'ÑòC\f_m®ÌõmT¤·7êX[\u0091Ìè;D\u0087Ôq\t\u008ca\u008fø\u00adõÀ\b".length();
      char var21 = 16;
      int var28 = -1;

      label57:
      while (true) {
         String var29 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var40;
                  if ((var28 += var21) >= var24) {
                     b = var25;
                     c = new String[4];
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var16 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var13 = -8299311614168351736L;
                     byte[] var15 = var11.doFinal(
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
                     long var44 = (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L;
                     var10001 = (byte)-1;
                     e = var44;
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "NÑh°ç¼\u0095\u0087³£ßÙO<\u0003\u008f";
                     int var5 = "NÑh°ç¼\u0095\u0087³£ßÙO<\u0003\u008f".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var48 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Long[2];
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var40;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label57;
                  }

                  var22 = "\u0004°±)\n1É\u0098=  <b0ÞQ\f@\u000b¶\u001eî>Ú-Ü$æ\u000bÈ#\u009a@ô0à\u0099\u00ad\t\u0013þøkú\u0004g\u00861Cë¸¾)Rö}\u0091u\u0080í\u0090ð|+\u00149qÆ\u0090È\u0013\u0084Or¶1ò\u0094µà9\u0093\u0090\u000b{&k\u0083'Ñ/®ì\u0010~<Ø";
                  var24 = "\u0004°±)\n1É\u0098=  <b0ÞQ\f@\u000b¶\u001eî>Ú-Ü$æ\u000bÈ#\u009a@ô0à\u0099\u00ad\t\u0013þøkú\u0004g\u00861Cë¸¾)Rö}\u0091u\u0080í\u0090ð|+\u00149qÆ\u0090È\u0013\u0084Or¶1ò\u0094µà9\u0093\u0090\u000b{&k\u0083'Ñ/®ì\u0010~<Ø"
                     .length();
                  var21 = ' ';
                  var28 = -1;
            }

            var29 = var22.substring(++var28, var28 + var21);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17263;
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
            throw new RuntimeException("me/rerere/matrix/_/uk", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/uk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29732;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/uk", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/uk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;
      byte var10000;
      switch ((int)(var0 >>> 42 & 63L)) {
         case 0:
            var10000 = 49;
            break;
         case 1:
            var10000 = 58;
            break;
         case 2:
            var10000 = 17;
            break;
         case 3:
            var10000 = 61;
            break;
         case 4:
            var10000 = 45;
            break;
         case 5:
            var10000 = 21;
            break;
         case 6:
            var10000 = 11;
            break;
         case 7:
            var10000 = 5;
            break;
         case 8:
            var10000 = 2;
            break;
         case 9:
            var10000 = 1;
            break;
         case 10:
            var10000 = 41;
            break;
         case 11:
            var10000 = 28;
            break;
         case 12:
            var10000 = 57;
            break;
         case 13:
            var10000 = 27;
            break;
         case 14:
            var10000 = 12;
            break;
         case 15:
            var10000 = 26;
            break;
         case 16:
            var10000 = 10;
            break;
         case 17:
            var10000 = 22;
            break;
         case 18:
            var10000 = 40;
            break;
         case 19:
            var10000 = 18;
            break;
         case 20:
            var10000 = 25;
            break;
         case 21:
            var10000 = 13;
            break;
         case 22:
            var10000 = 7;
            break;
         case 23:
            var10000 = 35;
            break;
         case 24:
            var10000 = 9;
            break;
         case 25:
            var10000 = 63;
            break;
         case 26:
            var10000 = 60;
            break;
         case 27:
            var10000 = 42;
            break;
         case 28:
            var10000 = 36;
            break;
         case 29:
            var10000 = 0;
            break;
         case 30:
            var10000 = 47;
            break;
         case 31:
            var10000 = 44;
            break;
         case 32:
            var10000 = 46;
            break;
         case 33:
            var10000 = 43;
            break;
         case 34:
            var10000 = 16;
            break;
         case 35:
            var10000 = 8;
            break;
         case 36:
            var10000 = 30;
            break;
         case 37:
            var10000 = 19;
            break;
         case 38:
            var10000 = 32;
            break;
         case 39:
            var10000 = 34;
            break;
         case 40:
            var10000 = 48;
            break;
         case 41:
            var10000 = 50;
            break;
         case 42:
            var10000 = 33;
            break;
         case 43:
            var10000 = 20;
            break;
         case 44:
            var10000 = 24;
            break;
         case 45:
            var10000 = 23;
            break;
         case 46:
            var10000 = 3;
            break;
         case 47:
            var10000 = 29;
            break;
         case 48:
            var10000 = 31;
            break;
         case 49:
            var10000 = 59;
            break;
         case 50:
            var10000 = 56;
            break;
         case 51:
            var10000 = 54;
            break;
         case 52:
            var10000 = 6;
            break;
         case 53:
            var10000 = 38;
            break;
         case 54:
            var10000 = 4;
            break;
         case 55:
            var10000 = 52;
            break;
         case 56:
            var10000 = 55;
            break;
         case 57:
            var10000 = 53;
            break;
         case 58:
            var10000 = 39;
            break;
         case 59:
            var10000 = 15;
            break;
         case 60:
            var10000 = 14;
            break;
         case 61:
            var10000 = 37;
            break;
         case 62:
            var10000 = 62;
            break;
         default:
            var10000 = 51;
      }

      var6 = var10000;
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "p\n\u000b1#L{\u0005\u001a~DT\u007f\u0019\u001c2aE";
      i[1] = "ne3\n\bcpm)Eobav$\u001fId";
      i[2] = "`WQ|#f~_K3N|fZB~yzeX";
      i[3] = boolean.class;
      j[3] = "java/lang/Boolean";
      i[4] = "\u000ed\u000b*T^\n}\u0005p\u0018N\u000fb\u0005pO\u00051z\r}SY";
      i[5] = "*j[\u0006\u0011x!eJIl`2bC\u0000";
      i[6] = void.class;
      j[6] = "java/lang/Void";
      i[7] = ">:aSc@6-*\u000fkS'-&Y(m}*$";
      i[8] = "`&P\u00199\u0002d?^Cu\u0007c!P^5Y_8BP2\u0019B5YV<\u0012}";
      i[9] = "LY;\u0000#\u001cH@5Zo\fUN2Zo%JX(K/\fQ";
      i[10] = "n\u001f<\u0018m5j\u00062B!0m\u0018<_anQ\u0001.Qf.";
      i[11] = "ZB%f6t^[+<zC@[)! ";
      i[12] = "OGi/4nGP\"s<}VP.%\u007fC\fT?";
      i[13] = "\u0017.*~D!\u001f9a\"L2\u000e9mt\u000f\u001e\u001b?veY";
      i[14] = "\u001aREz\n;\u0011]T5k5\u001aVPo";
      i[15] = "\u001f\u0007\u0016\bzu\u0017\u0010]Trf\u0006\u0010Q\u00021X\\\u0012A";
      i[16] = " c_f97UCTi(x4M_b,\"@";
      i[17] = "\u001aI\u0013LrVUI\u000b#-LH\b\u0002_+J%\u000e\u0014\u0019&P\u0019\r\u0017@L";
      i[18] = "yuQj\"*!4G?H:8\u0001N,4*CvDm:7<vU>9[";
      i[19] = "=J*u_v7Ne*44k\u00176SY4}\u00185{4s?\u000b9/V#?\u001ef\u0016\b-`H7.E/i\u001eZ";
      i[20] = "RyC\u0007V&X}\fX=~\u0012\u0005Kd\u0007pP0_\u001b\u0007a\u000333";
      i[21] = "1\u000f:V~\\aU(\t\u0015\u000e\f\u0004xFv[5\u000e|\t)00]%\u000fx\b}_,Y\u0015";
      i[22] = "9:7d\u007fRu#9%\u001cMi6<b`Z~\u0014#tzK\u007fYcgvN8?&'eX\u0004f`y'V})%yb78;; q\u000fu92v\u001c";
      i[23] = "r\u001d\u0015\u0000\"]q\u001eLj\"\bu$B\u001a>a4\r\u0016\u0018.\u001e4\u001cE\u001bB";
      i[24] = "\\M\u001eSAeVIQ\f*<\u000e\r6]P9\u0006\r\u0015QM:gJWJIe\u0005\u001aW_\u0016\\]\u0019WBF#]\b\u0004A*";
      i[25] = "\u0011x\u001e\u0019+\u000eL7\u0018\u001a@\u0018L;#F$\u0016G*<D)\u0006L=\u001f zN[y\u000eQ\"\u000fM,d";
      i[26] = "JaxFB&\u0007|$A+?z.x\u0016H:\u0017/}AK_";
      i[27] = "@$~h1U\u0018eh=[M\u0016q\u0004?0J\npok*Z\u0007\u001d>9bV\u0016b>(1Uz";
      i[28] = "\u0017:Q\u0007h3Of@B\u0016<~=[Y/oB-\fZ'\u0002B5[\u0006{:\u000f7RP\u0016";
      i[29] = "\u0001xQ\u001e\u001a\u0017\u0002{\bt\u001cF\r{k\u001d\u0011E\rj\u0000I\u000bU\u0000\u0007";
      i[30] = "p\u0004T''.-KR$L8-Gvz18!]kw*>/VT\u001eq4*FM{=-$\u0007.";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = var13;
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(1050701048812506L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            i[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1050701048812506L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  i[var4] = var19;
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1050701048812506L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 163 && var8 != 217 && var8 != 'b') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 236) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/uk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
