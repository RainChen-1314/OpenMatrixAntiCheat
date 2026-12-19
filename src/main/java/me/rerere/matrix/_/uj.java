package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

/** @deprecated */
public final class uj {
   @NotNull
   private final Map fd_2_1710;
   @NotNull
   private final UUID fd_6_1711;
   private static String[] fd_0_1712;
   private static final long a = aq.a(-224452445321428493L, -2312080797615104223L, MethodHandles.lookup().lookupClass()).a(138407116310818L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public final void h(@NotNull mk param1, @NotNull jv param2, int param3, @Nullable String param4, @Nullable String param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/uj.a J
      // 003: ldc2_w 138242481072803
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 55969880601902
      // 00f: lxor
      // 010: lstore 8
      // 012: dup2
      // 013: ldc2_w 26116197327361
      // 016: lxor
      // 017: lstore 10
      // 019: dup2
      // 01a: ldc2_w 132698760539700
      // 01d: lxor
      // 01e: lstore 12
      // 020: dup2
      // 021: ldc2_w 81485624098836
      // 024: lxor
      // 025: dup2
      // 026: bipush 8
      // 028: lushr
      // 029: lstore 14
      // 02b: dup2
      // 02c: bipush 56
      // 02e: lshl
      // 02f: bipush 56
      // 031: lushr
      // 032: l2i
      // 033: istore 16
      // 035: pop2
      // 036: pop2
      // 037: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 03a: istore 17
      // 03c: iload 3
      // 03d: ifne 045
      // 040: return
      // 041: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 044: athrow
      // 045: aload 0
      // 046: getfield me/rerere/matrix/_/uj.fd_2_1710 Ljava/util/Map;
      // 049: aload 2
      // 04a: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 04f: checkcast me/rerere/matrix/_/dk
      // 052: dup
      // 053: ifnull 5da
      // 056: astore 18
      // 058: bipush 0
      // 059: istore 19
      // 05b: aload 18
      // 05d: bipush 0
      // 05e: anewarray 4
      // 061: invokevirtual me/rerere/matrix/_/dk.m_6_R3 ([Ljava/lang/Object;)I
      // 064: istore 20
      // 066: aload 18
      // 068: lload 10
      // 06a: iload 3
      // 06b: bipush 2
      // 06c: anewarray 4
      // 06f: dup_x1
      // 070: swap
      // 071: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 074: bipush 1
      // 075: swap
      // 076: aastore
      // 077: dup_x2
      // 078: dup_x2
      // 079: pop
      // 07a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07d: bipush 0
      // 07e: swap
      // 07f: aastore
      // 080: invokevirtual me/rerere/matrix/_/dk.m_0_2599 ([Ljava/lang/Object;)V
      // 083: aload 18
      // 085: bipush 0
      // 086: anewarray 4
      // 089: invokevirtual me/rerere/matrix/_/dk.m_6_R3 ([Ljava/lang/Object;)I
      // 08c: istore 21
      // 08e: getstatic me/rerere/matrix/_/al.fd_6i_1153 Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection;
      // 091: iload 17
      // 093: ifeq 0a3
      // 096: ifnull 0af
      // 099: goto 0a0
      // 09c: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09f: athrow
      // 0a0: getstatic me/rerere/matrix/_/al.fd_6i_1153 Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection;
      // 0a3: aload 4
      // 0a5: aload 4
      // 0a7: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 0ac: goto 0b1
      // 0af: aload 4
      // 0b1: astore 22
      // 0b3: aload 2
      // 0b4: bipush 0
      // 0b5: anewarray 4
      // 0b8: invokevirtual me/rerere/matrix/_/jv.m_6_R3 ([Ljava/lang/Object;)Ljava/util/Map;
      // 0bb: astore 23
      // 0bd: bipush 0
      // 0be: istore 24
      // 0c0: aload 23
      // 0c2: astore 25
      // 0c4: new java/util/LinkedHashMap
      // 0c7: dup
      // 0c8: invokespecial java/util/LinkedHashMap.<init> ()V
      // 0cb: checkcast java/util/Map
      // 0ce: astore 26
      // 0d0: bipush 0
      // 0d1: istore 27
      // 0d3: aload 25
      // 0d5: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 0da: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0df: astore 28
      // 0e1: aload 28
      // 0e3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0e8: ifeq 177
      // 0eb: aload 28
      // 0ed: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0f2: checkcast java/util/Map$Entry
      // 0f5: astore 29
      // 0f7: aload 29
      // 0f9: astore 30
      // 0fb: bipush 0
      // 0fc: istore 31
      // 0fe: iload 20
      // 100: bipush 1
      // 101: iadd
      // 102: istore 32
      // 104: aload 30
      // 106: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 10b: checkcast java/lang/Number
      // 10e: invokevirtual java/lang/Number.intValue ()I
      // 111: istore 33
      // 113: iload 32
      // 115: iload 17
      // 117: ifeq 17e
      // 11a: iload 33
      // 11c: iload 17
      // 11e: ifeq 149
      // 121: goto 128
      // 124: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 127: athrow
      // 128: if_icmpgt 158
      // 12b: goto 132
      // 12e: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 131: athrow
      // 132: iload 33
      // 134: iload 17
      // 136: ifeq 155
      // 139: goto 140
      // 13c: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13f: athrow
      // 140: iload 21
      // 142: goto 149
      // 145: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 148: athrow
      // 149: if_icmpgt 154
      // 14c: bipush 1
      // 14d: goto 159
      // 150: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 153: athrow
      // 154: bipush 0
      // 155: goto 159
      // 158: bipush 0
      // 159: ifeq 0e1
      // 15c: aload 26
      // 15e: aload 29
      // 160: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 165: aload 29
      // 167: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 16c: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 171: pop
      // 172: iload 17
      // 174: ifne 0e1
      // 177: aload 26
      // 179: nop
      // 17a: astore 23
      // 17c: nop
      // 17d: bipush 0
      // 17e: istore 24
      // 180: aload 23
      // 182: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 187: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 18c: astore 25
      // 18e: aload 25
      // 190: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 195: ifeq 5d5
      // 198: aload 25
      // 19a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 19f: checkcast java/util/Map$Entry
      // 1a2: astore 26
      // 1a4: aload 26
      // 1a6: astore 27
      // 1a8: bipush 0
      // 1a9: istore 28
      // 1ab: aload 27
      // 1ad: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 1b2: checkcast java/util/List
      // 1b5: astore 29
      // 1b7: aload 29
      // 1b9: checkcast java/lang/Iterable
      // 1bc: astore 30
      // 1be: bipush 0
      // 1bf: istore 31
      // 1c1: iload 17
      // 1c3: ifeq 5d7
      // 1c6: aload 30
      // 1c8: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 1cd: astore 32
      // 1cf: aload 32
      // 1d1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1d6: ifeq 5cd
      // 1d9: aload 32
      // 1db: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1e0: astore 33
      // 1e2: aload 33
      // 1e4: checkcast java/lang/String
      // 1e7: astore 34
      // 1e9: bipush 0
      // 1ea: istore 35
      // 1ec: aload 1
      // 1ed: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 1f0: astore 36
      // 1f2: new me/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef
      // 1f5: dup
      // 1f6: invokespecial me/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
      // 1f9: astore 37
      // 1fb: aload 37
      // 1fd: aload 34
      // 1ff: sipush 3389
      // 202: ldc2_w 7506329253270872763
      // 205: lload 6
      // 207: lxor
      // 208: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: aload 36
      // 20f: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 214: bipush 0
      // 215: bipush 4
      // 216: aconst_null
      // 217: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 21a: sipush 9046
      // 21d: ldc2_w 3208181996344855747
      // 220: lload 6
      // 222: lxor
      // 223: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: aload 36
      // 22a: invokestatic me/rerere/matrix/_/ha.h (Lorg/bukkit/entity/Player;)I
      // 22d: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 230: bipush 0
      // 231: bipush 4
      // 232: aconst_null
      // 233: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 236: sipush 21042
      // 239: ldc2_w 8889649611495226805
      // 23c: lload 6
      // 23e: lxor
      // 23f: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 36
      // 246: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 24b: invokeinterface org/bukkit/World.getName ()Ljava/lang/String; 1
      // 250: bipush 0
      // 251: bipush 4
      // 252: aconst_null
      // 253: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 256: sipush 29708
      // 259: ldc2_w 8819061585367374734
      // 25c: lload 6
      // 25e: lxor
      // 25f: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: invokestatic me/rerere/matrix/_/va.h ()D
      // 267: invokestatic java/lang/String.valueOf (D)Ljava/lang/String;
      // 26a: bipush 0
      // 26b: bipush 4
      // 26c: aconst_null
      // 26d: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 270: sipush 2710
      // 273: ldc2_w 9218689266547057951
      // 276: lload 6
      // 278: lxor
      // 279: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: aload 1
      // 27f: invokevirtual me/rerere/matrix/_/mk.m_h_R17 ()Lme/rerere/matrix/_/n;
      // 282: invokevirtual me/rerere/matrix/_/n.h ()Ljava/lang/String;
      // 285: bipush 0
      // 286: bipush 4
      // 287: aconst_null
      // 288: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 28b: sipush 1447
      // 28e: ldc2_w 2606478208368241194
      // 291: lload 6
      // 293: lxor
      // 294: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: aload 5
      // 29b: dup
      // 29c: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 29f: bipush 0
      // 2a0: bipush 4
      // 2a1: aconst_null
      // 2a2: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 2a5: sipush 8967
      // 2a8: ldc2_w 8761459158193851540
      // 2ab: lload 6
      // 2ad: lxor
      // 2ae: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: aload 4
      // 2b5: dup
      // 2b6: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 2b9: bipush 0
      // 2ba: bipush 4
      // 2bb: aconst_null
      // 2bc: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 2bf: sipush 4072
      // 2c2: ldc2_w 1705389483084931199
      // 2c5: lload 6
      // 2c7: lxor
      // 2c8: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: aload 22
      // 2cf: dup
      // 2d0: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 2d3: bipush 0
      // 2d4: bipush 4
      // 2d5: aconst_null
      // 2d6: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 2d9: sipush 29446
      // 2dc: ldc2_w 6783533291900476566
      // 2df: lload 6
      // 2e1: lxor
      // 2e2: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: iload 21
      // 2e9: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 2ec: bipush 0
      // 2ed: bipush 4
      // 2ee: aconst_null
      // 2ef: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 2f2: iload 17
      // 2f4: ifeq 329
      // 2f7: putfield me/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 2fa: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 2fd: bipush 0
      // 2fe: anewarray 4
      // 301: invokevirtual me/rerere/matrix/_/vx.m_6_R2 ([Ljava/lang/Object;)Z
      // 304: iload 17
      // 306: ifeq 195
      // 309: goto 310
      // 30c: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 30f: athrow
      // 310: ifeq 32c
      // 313: aload 37
      // 315: aload 36
      // 317: aload 37
      // 319: getfield me/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 31c: checkcast java/lang/String
      // 31f: invokestatic me/clip/placeholderapi/PlaceholderAPI.setPlaceholders (Lorg/bukkit/entity/Player;Ljava/lang/String;)Ljava/lang/String;
      // 322: goto 329
      // 325: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 328: athrow
      // 329: putfield me/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 32c: new me/rerere/matrix/api/events/PlayerViolationCommandEvent
      // 32f: dup
      // 330: aload 36
      // 332: aload 2
      // 333: invokevirtual me/rerere/matrix/_/jv.m_h_R0 ()Lme/rerere/matrix/api/HackType;
      // 336: aload 37
      // 338: getfield me/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 33b: checkcast java/lang/String
      // 33e: invokespecial me/rerere/matrix/api/events/PlayerViolationCommandEvent.<init> (Lorg/bukkit/entity/Player;Lme/rerere/matrix/api/HackType;Ljava/lang/String;)V
      // 341: astore 38
      // 343: invokestatic org/bukkit/Bukkit.getPluginManager ()Lorg/bukkit/plugin/PluginManager;
      // 346: aload 38
      // 348: checkcast org/bukkit/event/Event
      // 34b: invokeinterface org/bukkit/plugin/PluginManager.callEvent (Lorg/bukkit/event/Event;)V 2
      // 350: iload 17
      // 352: ifeq 5c8
      // 355: aload 38
      // 357: invokevirtual me/rerere/matrix/api/events/PlayerViolationCommandEvent.isCancelled ()Z
      // 35a: ifne 5c6
      // 35d: goto 364
      // 360: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 363: athrow
      // 364: getstatic me/rerere/matrix/misc/compatibility/FoliaSupport.INSTANCE Lme/rerere/matrix/misc/compatibility/FoliaSupport;
      // 367: aload 37
      // 369: invokedynamic invoke (Lme/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef;)Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, me/rerere/matrix/_/uj.m_6_3600 (Lme/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef;)Lme/rerere/matrix/thirdparty/kotlin/Unit;, ()Lme/rerere/matrix/thirdparty/kotlin/Unit; ]
      // 36e: invokevirtual me/rerere/matrix/misc/compatibility/FoliaSupport.runAtGlobalScheduler (Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0;)V
      // 371: aload 37
      // 373: getfield me/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 376: checkcast java/lang/String
      // 379: astore 39
      // 37b: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 37e: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 381: invokevirtual me/rerere/matrix/Matrix.m_h_R6 ()Lme/rerere/matrix/_/on;
      // 384: aload 39
      // 386: invokedynamic run (Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/rerere/matrix/_/uj.m_6_3607 (Ljava/lang/String;)V, ()V ]
      // 38b: invokevirtual me/rerere/matrix/_/on.h (Ljava/lang/Runnable;)V
      // 38e: iload 17
      // 390: ifeq 5c8
      // 393: aload 34
      // 395: sipush 16728
      // 398: ldc2_w 6680146417097223895
      // 39b: lload 6
      // 39d: lxor
      // 39e: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: bipush 0
      // 3a4: bipush 2
      // 3a5: aconst_null
      // 3a6: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
      // 3a9: ifeq 5c6
      // 3ac: goto 3b3
      // 3af: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3b2: athrow
      // 3b3: aload 37
      // 3b5: getfield me/rerere/matrix/thirdparty/kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 3b8: checkcast java/lang/CharSequence
      // 3bb: astore 40
      // 3bd: new me/rerere/matrix/thirdparty/kotlin/text/Regex
      // 3c0: dup
      // 3c1: sipush 8179
      // 3c4: ldc2_w 4284740904945217637
      // 3c7: lload 6
      // 3c9: lxor
      // 3ca: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: invokespecial me/rerere/matrix/thirdparty/kotlin/text/Regex.<init> (Ljava/lang/String;)V
      // 3d2: astore 41
      // 3d4: bipush 0
      // 3d5: istore 42
      // 3d7: aload 41
      // 3d9: aload 40
      // 3db: iload 42
      // 3dd: invokevirtual me/rerere/matrix/thirdparty/kotlin/text/Regex.split (Ljava/lang/CharSequence;I)Ljava/util/List;
      // 3e0: checkcast java/lang/Iterable
      // 3e3: bipush 2
      // 3e4: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.drop (Ljava/lang/Iterable;I)Ljava/util/List;
      // 3e7: checkcast java/lang/Iterable
      // 3ea: ldc_w " "
      // 3ed: checkcast java/lang/CharSequence
      // 3f0: aconst_null
      // 3f1: aconst_null
      // 3f2: bipush 0
      // 3f3: aconst_null
      // 3f4: aconst_null
      // 3f5: sipush 27276
      // 3f8: ldc2_w 1350968452845931522
      // 3fb: lload 6
      // 3fd: lxor
      // 3fe: invokedynamic r (IJ)I bsm=me/rerere/matrix/_/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: aconst_null
      // 404: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.joinToString$default (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
      // 407: astore 43
      // 409: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 40c: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 40f: bipush 0
      // 410: anewarray 4
      // 413: invokevirtual me/rerere/matrix/Matrix.m_6_R5 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_6K_264;
      // 416: new me/rerere/matrix/_/fn
      // 419: dup
      // 41a: aconst_null
      // 41b: new me/rerere/matrix/_/gd
      // 41e: dup
      // 41f: aload 36
      // 421: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 426: getstatic me/rerere/matrix/C__/C_6K_264.fd_2_1016 Lme/rerere/matrix/C__/C_0a_38;
      // 429: aload 36
      // 42b: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 430: lload 12
      // 432: dup2_x1
      // 433: pop2
      // 434: invokevirtual me/rerere/matrix/C__/C_0a_38.m_2_388 (JLjava/util/UUID;)Ljava/lang/String;
      // 437: invokespecial me/rerere/matrix/_/gd.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 43a: astore 40
      // 43c: sipush 8839
      // 43f: ldc2_w 6590114944590070798
      // 442: lload 6
      // 444: lxor
      // 445: invokedynamic r (IJ)I bsm=me/rerere/matrix/_/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: anewarray 395
      // 44d: astore 42
      // 44f: aload 42
      // 451: bipush 0
      // 452: new me/rerere/matrix/_/ko
      // 455: dup
      // 456: sipush 25941
      // 459: ldc2_w 4763678963253283536
      // 45c: lload 6
      // 45e: lxor
      // 45f: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 464: aload 2
      // 465: invokevirtual me/rerere/matrix/_/jv.m_h_R2 ()Ljava/lang/String;
      // 468: bipush 1
      // 469: invokespecial me/rerere/matrix/_/ko.<init> (Ljava/lang/String;Ljava/lang/String;Z)V
      // 46c: aastore
      // 46d: aload 42
      // 46f: bipush 1
      // 470: new me/rerere/matrix/_/ko
      // 473: dup
      // 474: sipush 10138
      // 477: ldc2_w 5467405069788792857
      // 47a: lload 6
      // 47c: lxor
      // 47d: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: aload 4
      // 484: bipush 1
      // 485: invokespecial me/rerere/matrix/_/ko.<init> (Ljava/lang/String;Ljava/lang/String;Z)V
      // 488: aastore
      // 489: aload 42
      // 48b: bipush 2
      // 48c: new me/rerere/matrix/_/ko
      // 48f: dup
      // 490: sipush 17699
      // 493: ldc2_w 708204404632103599
      // 496: lload 6
      // 498: lxor
      // 499: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: iload 20
      // 4a0: iload 21
      // 4a2: lload 8
      // 4a4: iload 3
      // 4a5: bipush 4
      // 4a6: anewarray 4
      // 4a9: dup_x1
      // 4aa: swap
      // 4ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4ae: bipush 3
      // 4af: swap
      // 4b0: aastore
      // 4b1: dup_x2
      // 4b2: dup_x2
      // 4b3: pop
      // 4b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b7: bipush 2
      // 4b8: swap
      // 4b9: aastore
      // 4ba: dup_x1
      // 4bb: swap
      // 4bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4bf: bipush 1
      // 4c0: swap
      // 4c1: aastore
      // 4c2: dup_x1
      // 4c3: swap
      // 4c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4c7: bipush 0
      // 4c8: swap
      // 4c9: aastore
      // 4ca: invokestatic me/rerere/matrix/_/uj.m_2_3601 ([Ljava/lang/Object;)Ljava/lang/String;
      // 4cd: bipush 1
      // 4ce: invokespecial me/rerere/matrix/_/ko.<init> (Ljava/lang/String;Ljava/lang/String;Z)V
      // 4d1: aastore
      // 4d2: aload 42
      // 4d4: bipush 3
      // 4d5: new me/rerere/matrix/_/ko
      // 4d8: dup
      // 4d9: sipush 14433
      // 4dc: ldc2_w 7290421762282543087
      // 4df: lload 6
      // 4e1: lxor
      // 4e2: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e7: aload 1
      // 4e8: invokevirtual me/rerere/matrix/_/mk.m_h_R17 ()Lme/rerere/matrix/_/n;
      // 4eb: invokevirtual me/rerere/matrix/_/n.h ()Ljava/lang/String;
      // 4ee: bipush 1
      // 4ef: invokespecial me/rerere/matrix/_/ko.<init> (Ljava/lang/String;Ljava/lang/String;Z)V
      // 4f2: aastore
      // 4f3: aload 42
      // 4f5: bipush 4
      // 4f6: new me/rerere/matrix/_/ko
      // 4f9: dup
      // 4fa: sipush 20450
      // 4fd: ldc2_w 6069744930322620521
      // 500: lload 6
      // 502: lxor
      // 503: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: aload 36
      // 50a: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 50f: invokeinterface org/bukkit/World.getName ()Ljava/lang/String; 1
      // 514: bipush 1
      // 515: invokespecial me/rerere/matrix/_/ko.<init> (Ljava/lang/String;Ljava/lang/String;Z)V
      // 518: aastore
      // 519: aload 42
      // 51b: bipush 5
      // 51c: new me/rerere/matrix/_/ko
      // 51f: dup
      // 520: sipush 1454
      // 523: ldc2_w 7678164710222785066
      // 526: lload 6
      // 528: lxor
      // 529: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52e: aload 36
      // 530: invokestatic me/rerere/matrix/_/ha.h (Lorg/bukkit/entity/Player;)I
      // 533: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 536: bipush 1
      // 537: invokespecial me/rerere/matrix/_/ko.<init> (Ljava/lang/String;Ljava/lang/String;Z)V
      // 53a: aastore
      // 53b: aload 42
      // 53d: sipush 7621
      // 540: ldc2_w 6150733066589829966
      // 543: lload 6
      // 545: lxor
      // 546: invokedynamic r (IJ)I bsm=me/rerere/matrix/_/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54b: new me/rerere/matrix/_/ko
      // 54e: dup
      // 54f: sipush 11460
      // 552: ldc2_w 8606796717868630862
      // 555: lload 6
      // 557: lxor
      // 558: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55d: invokestatic me/rerere/matrix/_/va.h ()D
      // 560: invokestatic java/lang/String.valueOf (D)Ljava/lang/String;
      // 563: bipush 1
      // 564: invokespecial me/rerere/matrix/_/ko.<init> (Ljava/lang/String;Ljava/lang/String;Z)V
      // 567: aastore
      // 568: aload 42
      // 56a: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
      // 56d: astore 41
      // 56f: new me/rerere/matrix/_/pi
      // 572: dup
      // 573: sipush 32346
      // 576: ldc2_w 509107042597966286
      // 579: lload 6
      // 57b: lxor
      // 57c: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: sipush 23844
      // 584: ldc2_w 6363040633032553132
      // 587: lload 6
      // 589: lxor
      // 58a: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/uj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58f: aload 43
      // 591: sipush 23992
      // 594: ldc2_w 4280105455818259248
      // 597: lload 6
      // 599: lxor
      // 59a: invokedynamic r (IJ)I bsm=me/rerere/matrix/_/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59f: aconst_null
      // 5a0: aload 40
      // 5a2: aload 41
      // 5a4: sipush 25696
      // 5a7: ldc2_w 4117661669328618218
      // 5aa: lload 6
      // 5ac: lxor
      // 5ad: invokedynamic r (IJ)I bsm=me/rerere/matrix/_/uj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b2: aconst_null
      // 5b3: invokespecial me/rerere/matrix/_/pi.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lme/rerere/matrix/_/gd;Ljava/util/List;ILme/rerere/matrix/thirdparty/kotlin/jvm/internal/DefaultConstructorMarker;)V
      // 5b6: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
      // 5b9: bipush 1
      // 5ba: aconst_null
      // 5bb: invokespecial me/rerere/matrix/_/fn.<init> (Ljava/lang/String;Ljava/util/List;ILme/rerere/matrix/thirdparty/kotlin/jvm/internal/DefaultConstructorMarker;)V
      // 5be: lload 14
      // 5c0: iload 16
      // 5c2: i2b
      // 5c3: invokevirtual me/rerere/matrix/C__/C_6K_264.m_6_2126 (Lme/rerere/matrix/_/fn;JB)V
      // 5c6: nop
      // 5c7: nop
      // 5c8: iload 17
      // 5ca: ifne 1cf
      // 5cd: nop
      // 5ce: nop
      // 5cf: nop
      // 5d0: iload 17
      // 5d2: ifne 18e
      // 5d5: nop
      // 5d6: nop
      // 5d7: goto 5dc
      // 5da: pop
      // 5db: nop
      // 5dc: return
      // try (35 -> 38): 38 me/rerere/matrix/_/ls
      // try (79 -> 83): 84 me/rerere/matrix/_/ls
      // try (133 -> 139): 140 me/rerere/matrix/_/ls
      // try (136 -> 143): 144 me/rerere/matrix/_/ls
      // try (142 -> 149): 150 me/rerere/matrix/_/ls
      // try (146 -> 153): 154 me/rerere/matrix/_/ls
      // try (156 -> 159): 159 me/rerere/matrix/_/ls
      // try (227 -> 343): 344 me/rerere/matrix/_/ls
      // try (346 -> 353): 354 me/rerere/matrix/_/ls
      // try (367 -> 376): 377 me/rerere/matrix/_/ls
      // try (387 -> 406): 407 me/rerere/matrix/_/ls
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public final void m_6_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 12709479222712L;
      Iterable var7 = this.fd_2_1710.values();
      int var10000 = sb.m_2_3534();
      boolean var8 = false;
      int var6 = var10000;

      label38:
      for (Object var10 : var7) {
         dk var11 = (dk)var10;
         boolean var12 = false;

         try {
            var11.m_6_R0(new Object[]{var4});
         } catch (ls var13) {
            throw a(var13);
         }

         do {
            try {
               var10000 = var6;
               if (var2 >= 0L) {
                  if (var6 == 0) {
                     return;
                  }

                  var10000 = var6;
               }

               if (var10000 != 0) {
                  continue label38;
               }
            } catch (ls var14) {
               throw a(var14);
            }
         } while (var2 <= 0L);

         return;
      }
   }

   public final int m_6_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      Iterable var5 = this.fd_2_1710.values();
      int var10000 = sb.m_6_3533();
      int var6 = 0;
      Iterator var7 = var5.iterator();
      int var4 = var10000;

      while (true) {
         if (var7.hasNext()) {
            Object var8 = var7.next();
            dk var9 = (dk)var8;
            int var11 = var6;
            boolean var10 = false;
            int var12 = var9.m_6_R3(new Object[0]);
            var10000 = var11 + var12;
            if (var2 > 0L) {
               if (var4 != 0) {
                  break;
               }

               var6 = var10000;
               var10000 = var4;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         var10000 = var6;
         break;
      }

      return var10000;
   }

   @NotNull
   public final UUID m_6_R2(Object[] var1) {
      return this.fd_6_1711;
   }

   public uj(@NotNull UUID var1) {
      long var2 = a ^ 79702451151493L;
      super();
      this.fd_6_1711 = var1;
      Map var5 = new LinkedHashMap();
      Map var6 = var5;
      uj var10 = this;
      int var10000 = sb.m_2_3534();
      boolean var7 = false;
      Iterator var8 = jv.m_6_R1(new Object[0]).iterator();
      int var4 = var10000;

      while (true) {
         if (var8.hasNext()) {
            jv var9 = (jv)var8.next();

            try {
               var6.put(var9, new dk(this.fd_6_1711, var9));
               if (var4 == 0) {
                  break;
               }

               if (var4 != 0) {
                  continue;
               }
            } catch (ls var11) {
               throw a(var11);
            }
         }

         var10.fd_2_1710 = var5;
         break;
      }
   }

   @NotNull
   public final Map m_6_R4(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/_/uj.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: new java/util/LinkedHashMap
      // 15: dup
      // 16: invokespecial java/util/LinkedHashMap.<init> ()V
      // 19: checkcast java/util/Map
      // 1c: astore 5
      // 1e: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 21: bipush 0
      // 22: anewarray 4
      // 25: invokestatic me/rerere/matrix/_/jv.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/enums/EnumEntries;
      // 28: invokeinterface me/rerere/matrix/thirdparty/kotlin/enums/EnumEntries.iterator ()Ljava/util/Iterator; 1
      // 2d: astore 6
      // 2f: istore 4
      // 31: aload 6
      // 33: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 38: ifeq 86
      // 3b: aload 6
      // 3d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 42: checkcast me/rerere/matrix/_/jv
      // 45: astore 7
      // 47: lload 2
      // 48: lconst_0
      // 49: lcmp
      // 4a: ifle 81
      // 4d: aload 0
      // 4e: iload 4
      // 50: ifne 80
      // 53: aload 7
      // 55: invokevirtual me/rerere/matrix/_/uj.h (Lme/rerere/matrix/_/jv;)I
      // 58: lload 2
      // 59: lconst_0
      // 5a: lcmp
      // 5b: ifle 38
      // 5e: ifle 31
      // 61: goto 68
      // 64: invokestatic me/rerere/matrix/_/uj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 67: athrow
      // 68: aload 5
      // 6a: aload 7
      // 6c: aload 0
      // 6d: getfield me/rerere/matrix/_/uj.fd_2_1710 Ljava/util/Map;
      // 70: aload 7
      // 72: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 77: dup
      // 78: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 7b: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 80: pop
      // 81: iload 4
      // 83: ifeq 31
      // 86: aload 5
      // 88: lload 2
      // 89: lconst_0
      // 8a: lcmp
      // 8b: iflt 42
      // 8e: areturn
      // try (31 -> 45): 46 me/rerere/matrix/_/ls
   }

   @NotNull
   public final Map h() {
      return this.fd_2_1710;
   }

   public final int h(@NotNull jv var1) {
      long var2 = a ^ 25219460785409L;

      try {
         dk var10000 = (dk)this.fd_2_1710.get(var1);
         if (var10000 != null) {
            return var10000.m_6_R3(new Object[0]);
         }
      } catch (ls var4) {
         throw a(var4);
      }

      return 0;
   }

   public static void m_6_3608(String[] var0) {
      fd_0_1712 = var0;
   }

   public static String[] m_6_3609() {
      return fd_0_1712;
   }

   static {
      String[] var10000 = new String[5];
      long var11 = a ^ 103441823446033L;
      m_6_3608(var10000);
      Cipher var13;
      Cipher var25 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var25.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[23];
      int var18 = 0;
      String var17 = "k\u0087\u0095PBQ)!Ý¢¤Íâ\u00853Y\u0010 Ó$¿yÚ\"Jëê~\u009a3l@q\u0010\"t\u0002¼¯ý\u0006Î\u001cð÷,´\u0087\u0084¾\u0018±ÍÈltË\u008bb\u009d\u0094ä\u009d\u001fê1!\u0099N\u0007à×J\u008eL\u0010½Y£éÎ\u0088ê\u0082\u00193Ô½\u0080XÂ\u0090\u0010ÂþØ]\u008aÐ²\r\u008eÿtÔ\u0092¨¯v \u0013@¶·ú\u0081\u0092å\u0086B\u001c3«zËü\fQ¦\u000e½À\u0091P\u0095l\u0089 ßM£\u0091\u0010|\u0019©¿aí\u0095HX\u0092\u0092n\u0094\u0007GÞ êØ5XAÙÎl\u0014K2Ûkß A\u0082*\u001f\"Ð\u0092³\u0017:îtKúV¶Ú ÇVýÇøÆÀéM|\u001døÉá\u0099\u000b³\u008a\u0099£\u0004ÿ\u009e\u0096.è¤\u008dî\u00805P k$¿\u008cn\u001ff\u001a|ãa{[EO(\u0013\u0006½\u0082j\t¦u\u00adË0\u008eÞúå\u0096 i©¨[¯.êíáÖÝÎV\rõ\u0002¢\u008eî$a\u0082í\u0092¸ØB\u0093\u001c\u008cÐ¹ [(Ø¼@ñ1\f\u0093ÓUN~;à[\u0087Yì\u0090Ù\u0089\u0097¤\u0091ðü\u001eã\u009e\u008cÂ\u00104î\u0017K®ÉI\u0006ZÀÏ~B÷ºt\u0010 Nü:ÀJ©ª\u0015\u001cïÊÆ\u001eS\u0091\u0010nõnñ|{Çísç·ô\u0005ï s\u0010Ýu\u000b¹!fy\u0085õ\u0012\u0091\u0007ìW\u008d\u009f\u0010ôF\u001c,y\u0016\u0080ÉÝ\u008b\r>Ì\u0007%'( Íy\u0000,]F¸\u0016\u0083QKª]N\u008cz%CÌ\u0013\u0010bEñ\fÎ\\üÎ£öö\u0087yë\u00adD\bW\u0010&Ö-Ï\u0096²*\u009e£zÉð<T\u008d\u009b(º|2ÒS)\u000eý\u0014\u0094ì\u0095\n\u0088\u00178s\fÆè\u0010_|¶\u0080+;ë8ÃK¡<Ù\u001a\u0000¥\u0013«\u001e";
      int var19 = "k\u0087\u0095PBQ)!Ý¢¤Íâ\u00853Y\u0010 Ó$¿yÚ\"Jëê~\u009a3l@q\u0010\"t\u0002¼¯ý\u0006Î\u001cð÷,´\u0087\u0084¾\u0018±ÍÈltË\u008bb\u009d\u0094ä\u009d\u001fê1!\u0099N\u0007à×J\u008eL\u0010½Y£éÎ\u0088ê\u0082\u00193Ô½\u0080XÂ\u0090\u0010ÂþØ]\u008aÐ²\r\u008eÿtÔ\u0092¨¯v \u0013@¶·ú\u0081\u0092å\u0086B\u001c3«zËü\fQ¦\u000e½À\u0091P\u0095l\u0089 ßM£\u0091\u0010|\u0019©¿aí\u0095HX\u0092\u0092n\u0094\u0007GÞ êØ5XAÙÎl\u0014K2Ûkß A\u0082*\u001f\"Ð\u0092³\u0017:îtKúV¶Ú ÇVýÇøÆÀéM|\u001døÉá\u0099\u000b³\u008a\u0099£\u0004ÿ\u009e\u0096.è¤\u008dî\u00805P k$¿\u008cn\u001ff\u001a|ãa{[EO(\u0013\u0006½\u0082j\t¦u\u00adË0\u008eÞúå\u0096 i©¨[¯.êíáÖÝÎV\rõ\u0002¢\u008eî$a\u0082í\u0092¸ØB\u0093\u001c\u008cÐ¹ [(Ø¼@ñ1\f\u0093ÓUN~;à[\u0087Yì\u0090Ù\u0089\u0097¤\u0091ðü\u001eã\u009e\u008cÂ\u00104î\u0017K®ÉI\u0006ZÀÏ~B÷ºt\u0010 Nü:ÀJ©ª\u0015\u001cïÊÆ\u001eS\u0091\u0010nõnñ|{Çísç·ô\u0005ï s\u0010Ýu\u000b¹!fy\u0085õ\u0012\u0091\u0007ìW\u008d\u009f\u0010ôF\u001c,y\u0016\u0080ÉÝ\u008b\r>Ì\u0007%'( Íy\u0000,]F¸\u0016\u0083QKª]N\u008cz%CÌ\u0013\u0010bEñ\fÎ\\üÎ£öö\u0087yë\u00adD\bW\u0010&Ö-Ï\u0096²*\u009e£zÉð<T\u008d\u009b(º|2ÒS)\u000eý\u0014\u0094ì\u0095\n\u0088\u00178s\fÆè\u0010_|¶\u0080+;ë8ÃK¡<Ù\u001a\u0000¥\u0013«\u001e"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var26 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var26.getBytes("ISO-8859-1"));
            String var37 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var37;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[23];
                     g = new HashMap(13);
                     Cipher var0;
                     Cipher var28 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var28.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "¼\u008d\u0013W\n\u0085c\r(\u001bw3 ,³\u0017PK\u0017\u0016÷~\u0002a";
                     int var5 = "¼\u008d\u0013W\n\u0085c\r(\u001bw3 ,³\u0017PK\u0017\u0016÷~\u0002a".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var29 = var6;
                        var10001 = var3++;
                        long var41 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var29[var10001] = var46;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 var29[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¾_q\u0010äù\u0083¤¨}ÇT\u0000aOÒ";
                                 var5 = "¾_q\u0010äù\u0083¤¨}ÇT\u0000aOÒ".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var29 = var6;
                           var10001 = var3++;
                           var41 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var37;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\"âó\u0004qmÃ\u000b¦æM\"Ñ'f> Úm\u001bàZ^ËTP\u0099I\u000b%O\n@í*I/®_ÐBf\u0002OÈ\u0090\u0086ÉÙ";
                  var19 = "\"âó\u0004qmÃ\u000b¦æM\"Ñ'f> Úm\u001bàZ^ËTP\u0099I\u000b%O\n@í*I/®_ÐBf\u0002OÈ\u0090\u0086ÉÙ".length();
                  var16 = 16;
                  var24 = -1;
            }

            var26 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14540;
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
            throw new RuntimeException("me/rerere/matrix/_/uj", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/uj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12739;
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
            throw new RuntimeException("me/rerere/matrix/_/uj", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/uj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
