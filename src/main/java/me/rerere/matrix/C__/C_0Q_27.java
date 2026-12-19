package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.al;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;

public class C_0Q_27 extends C_0n_51 {
   private static String fd_9_85;
   private static final long a = aq.a(3297826768787755448L, -6948505604393648238L, MethodHandles.lookup().lookupClass()).a(139758742511243L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public void m_6_301(@NotNull CommandSender param1, String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_0Q_27.a J
      // 003: ldc2_w 116181556252572
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 113255347787243
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 2600449723292
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 58424923575153
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 8188207703866
      // 022: lxor
      // 023: lstore 11
      // 025: pop2
      // 026: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 029: istore 13
      // 02b: aload 2
      // 02c: arraylength
      // 02d: bipush 2
      // 02e: if_icmpge 056
      // 031: aload 1
      // 032: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 035: lload 5
      // 037: bipush 2
      // 038: anewarray 17
      // 03b: dup_x2
      // 03c: dup_x2
      // 03d: pop
      // 03e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 041: bipush 1
      // 042: swap
      // 043: aastore
      // 044: dup_x1
      // 045: swap
      // 046: bipush 0
      // 047: swap
      // 048: aastore
      // 049: invokestatic me/rerere/matrix/C__/C_0Q_27.m_5_306 ([Ljava/lang/Object;)Ljava/lang/String;
      // 04c: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 051: return
      // 052: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 055: athrow
      // 056: new java/util/ArrayList
      // 059: dup
      // 05a: invokespecial java/util/ArrayList.<init> ()V
      // 05d: astore 14
      // 05f: bipush 1
      // 060: istore 15
      // 062: iload 15
      // 064: aload 2
      // 065: arraylength
      // 066: if_icmpge 0a9
      // 069: aload 2
      // 06a: iload 15
      // 06c: aaload
      // 06d: iload 13
      // 06f: ifne 0b0
      // 072: ldc "-"
      // 074: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 077: iload 13
      // 079: ifne 0a0
      // 07c: goto 083
      // 07f: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 082: athrow
      // 083: ifeq 090
      // 086: goto 08d
      // 089: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08c: athrow
      // 08d: goto 0a9
      // 090: aload 14
      // 092: aload 2
      // 093: iload 15
      // 095: aaload
      // 096: lload 7
      // 098: invokestatic me/rerere/matrix/C__/C_4c_218.m_6_1866 (Ljava/lang/String;J)Ljava/lang/String;
      // 09b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0a0: pop
      // 0a1: iinc 15 1
      // 0a4: iload 13
      // 0a6: ifeq 062
      // 0a9: ldc " "
      // 0ab: aload 14
      // 0ad: invokestatic java/lang/String.join (Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;
      // 0b0: astore 15
      // 0b2: aload 2
      // 0b3: lload 9
      // 0b5: invokestatic me/rerere/matrix/C__/C_68_252.m_6_2069 ([Ljava/lang/String;J)Ljava/util/Set;
      // 0b8: astore 16
      // 0ba: getstatic me/rerere/matrix/_/w.threadCount Lme/rerere/matrix/_/w;
      // 0bd: invokestatic me/rerere/matrix/_/w.x (Lme/rerere/matrix/_/w;)Z
      // 0c0: iload 13
      // 0c2: ifne 0f7
      // 0c5: ifeq 0ef
      // 0c8: goto 0cf
      // 0cb: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ce: athrow
      // 0cf: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 0d2: aload 15
      // 0d4: bipush 2
      // 0d5: anewarray 17
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: bipush 1
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x1
      // 0de: swap
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: invokestatic me/rerere/matrix/C__/C_0Q_27.m_1_302 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0e5: invokestatic net/md_5/bungee/api/chat/TextComponent.fromLegacyText (Ljava/lang/String;)[Lnet/md_5/bungee/api/chat/BaseComponent;
      // 0e8: astore 17
      // 0ea: iload 13
      // 0ec: ifeq 115
      // 0ef: bipush 2
      // 0f0: goto 0f7
      // 0f3: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f6: athrow
      // 0f7: anewarray 136
      // 0fa: dup
      // 0fb: bipush 0
      // 0fc: new net/md_5/bungee/api/chat/TextComponent
      // 0ff: dup
      // 100: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 103: invokespecial net/md_5/bungee/api/chat/TextComponent.<init> (Ljava/lang/String;)V
      // 106: aastore
      // 107: dup
      // 108: bipush 1
      // 109: new net/md_5/bungee/api/chat/TextComponent
      // 10c: dup
      // 10d: aload 15
      // 10f: invokespecial net/md_5/bungee/api/chat/TextComponent.<init> (Ljava/lang/String;)V
      // 112: aastore
      // 113: astore 17
      // 115: invokestatic org/bukkit/Bukkit.getOnlinePlayers ()Ljava/util/Collection;
      // 118: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 11d: astore 18
      // 11f: aload 18
      // 121: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 126: ifeq 30e
      // 129: aload 18
      // 12b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 130: checkcast org/bukkit/entity/Player
      // 133: astore 19
      // 135: iload 13
      // 137: ifne 32c
      // 13a: aload 19
      // 13c: aload 0
      // 13d: bipush 0
      // 13e: anewarray 17
      // 141: invokevirtual me/rerere/matrix/C__/C_0Q_27.2 ([Ljava/lang/Object;)Ljava/lang/String;
      // 144: invokestatic me/rerere/matrix/_/qn.m_2_3364 (Lorg/bukkit/entity/Player;Ljava/lang/String;)Z
      // 147: ifeq 309
      // 14a: goto 151
      // 14d: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 150: athrow
      // 151: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 154: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 157: aload 19
      // 159: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 15e: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 161: astore 20
      // 163: aload 20
      // 165: iload 13
      // 167: ifne 176
      // 16a: ifnull 309
      // 16d: goto 174
      // 170: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 173: athrow
      // 174: aload 20
      // 176: bipush 0
      // 177: anewarray 17
      // 17a: invokevirtual me/rerere/matrix/_/mk.m_0_R1 ([Ljava/lang/Object;)Z
      // 17d: iload 13
      // 17f: ifne 1a4
      // 182: ifeq 309
      // 185: goto 18c
      // 188: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 18b: athrow
      // 18c: aload 16
      // 18e: invokeinterface java/util/Set.stream ()Ljava/util/stream/Stream; 1
      // 193: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/C__/C_0Q_27.m_4_300 (Lme/rerere/matrix/C__/C_02_3;)Z, (Lme/rerere/matrix/C__/C_02_3;)Z ]
      // 198: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 19d: goto 1a4
      // 1a0: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a3: athrow
      // 1a4: iload 13
      // 1a6: ifne 285
      // 1a9: ifeq 268
      // 1ac: goto 1b3
      // 1af: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1b2: athrow
      // 1b3: aload 16
      // 1b5: invokeinterface java/util/Set.stream ()Ljava/util/stream/Stream; 1
      // 1ba: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/C__/C_0Q_27.m_0_303 (Lme/rerere/matrix/C__/C_02_3;)Z, (Lme/rerere/matrix/C__/C_02_3;)Z ]
      // 1bf: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 1c4: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, me/rerere/matrix/C__/C_02_3.m_6_R0 ()Ljava/lang/String;, (Lme/rerere/matrix/C__/C_02_3;)Ljava/lang/String; ]
      // 1c9: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 1ce: invokeinterface java/util/stream/Stream.findFirst ()Ljava/util/Optional; 1
      // 1d3: sipush 6958
      // 1d6: ldc2_w 2444634770529409119
      // 1d9: lload 3
      // 1da: lxor
      // 1db: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0Q_27.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 1e3: checkcast java/lang/String
      // 1e6: sipush 7077
      // 1e9: ldc2_w 5711195583714547927
      // 1ec: lload 3
      // 1ed: lxor
      // 1ee: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0Q_27.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc_w "\n"
      // 1f6: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1f9: astore 21
      // 1fb: new net/md_5/bungee/api/chat/HoverEvent
      // 1fe: dup
      // 1ff: getstatic net/md_5/bungee/api/chat/HoverEvent$Action.SHOW_TEXT Lnet/md_5/bungee/api/chat/HoverEvent$Action;
      // 202: bipush 1
      // 203: anewarray 136
      // 206: dup
      // 207: bipush 0
      // 208: new net/md_5/bungee/api/chat/TextComponent
      // 20b: dup
      // 20c: aload 21
      // 20e: lload 7
      // 210: invokestatic me/rerere/matrix/C__/C_4c_218.m_6_1866 (Ljava/lang/String;J)Ljava/lang/String;
      // 213: lload 11
      // 215: bipush 2
      // 216: anewarray 17
      // 219: dup_x2
      // 21a: dup_x2
      // 21b: pop
      // 21c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21f: bipush 1
      // 220: swap
      // 221: aastore
      // 222: dup_x1
      // 223: swap
      // 224: bipush 0
      // 225: swap
      // 226: aastore
      // 227: invokestatic me/rerere/matrix/C__/C_0Q_27.m_4_308 ([Ljava/lang/Object;)Ljava/lang/String;
      // 22a: invokespecial net/md_5/bungee/api/chat/TextComponent.<init> (Ljava/lang/String;)V
      // 22d: aastore
      // 22e: invokespecial net/md_5/bungee/api/chat/HoverEvent.<init> (Lnet/md_5/bungee/api/chat/HoverEvent$Action;[Lnet/md_5/bungee/api/chat/BaseComponent;)V
      // 231: astore 22
      // 233: aload 17
      // 235: astore 23
      // 237: aload 23
      // 239: arraylength
      // 23a: istore 24
      // 23c: bipush 0
      // 23d: istore 25
      // 23f: iload 25
      // 241: iload 24
      // 243: if_icmpge 268
      // 246: aload 23
      // 248: iload 25
      // 24a: aaload
      // 24b: astore 26
      // 24d: aload 26
      // 24f: aload 22
      // 251: invokevirtual net/md_5/bungee/api/chat/BaseComponent.setHoverEvent (Lnet/md_5/bungee/api/chat/HoverEvent;)V
      // 254: iinc 25 1
      // 257: iload 13
      // 259: ifne 2fd
      // 25c: iload 13
      // 25e: ifeq 23f
      // 261: goto 268
      // 264: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 267: athrow
      // 268: aload 16
      // 26a: invokeinterface java/util/Set.stream ()Ljava/util/stream/Stream; 1
      // 26f: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/C__/C_0Q_27.m_6_307 (Lme/rerere/matrix/C__/C_02_3;)Z, (Lme/rerere/matrix/C__/C_02_3;)Z ]
      // 274: iload 13
      // 276: ifne 29b
      // 279: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 27e: goto 285
      // 281: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 284: athrow
      // 285: ifeq 2fd
      // 288: aload 16
      // 28a: invokeinterface java/util/Set.stream ()Ljava/util/stream/Stream; 1
      // 28f: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/C__/C_0Q_27.m_2_304 (Lme/rerere/matrix/C__/C_02_3;)Z, (Lme/rerere/matrix/C__/C_02_3;)Z ]
      // 294: goto 29b
      // 297: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 29a: athrow
      // 29b: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 2a0: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, me/rerere/matrix/C__/C_02_3.m_6_R0 ()Ljava/lang/String;, (Lme/rerere/matrix/C__/C_02_3;)Ljava/lang/String; ]
      // 2a5: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 2aa: invokeinterface java/util/stream/Stream.findFirst ()Ljava/util/Optional; 1
      // 2af: ldc_w ""
      // 2b2: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 2b5: checkcast java/lang/String
      // 2b8: astore 21
      // 2ba: new net/md_5/bungee/api/chat/ClickEvent
      // 2bd: dup
      // 2be: getstatic net/md_5/bungee/api/chat/ClickEvent$Action.RUN_COMMAND Lnet/md_5/bungee/api/chat/ClickEvent$Action;
      // 2c1: aload 21
      // 2c3: invokespecial net/md_5/bungee/api/chat/ClickEvent.<init> (Lnet/md_5/bungee/api/chat/ClickEvent$Action;Ljava/lang/String;)V
      // 2c6: astore 22
      // 2c8: aload 17
      // 2ca: astore 23
      // 2cc: aload 23
      // 2ce: arraylength
      // 2cf: istore 24
      // 2d1: bipush 0
      // 2d2: istore 25
      // 2d4: iload 25
      // 2d6: iload 24
      // 2d8: if_icmpge 2fd
      // 2db: aload 23
      // 2dd: iload 25
      // 2df: aaload
      // 2e0: astore 26
      // 2e2: aload 26
      // 2e4: aload 22
      // 2e6: invokevirtual net/md_5/bungee/api/chat/BaseComponent.setClickEvent (Lnet/md_5/bungee/api/chat/ClickEvent;)V
      // 2e9: iinc 25 1
      // 2ec: iload 13
      // 2ee: ifne 309
      // 2f1: iload 13
      // 2f3: ifeq 2d4
      // 2f6: goto 2fd
      // 2f9: invokestatic me/rerere/matrix/C__/C_0Q_27.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2fc: athrow
      // 2fd: aload 19
      // 2ff: invokeinterface org/bukkit/entity/Player.spigot ()Lorg/bukkit/entity/Player$Spigot; 1
      // 304: aload 17
      // 306: invokevirtual org/bukkit/entity/Player$Spigot.sendMessage ([Lnet/md_5/bungee/api/chat/BaseComponent;)V
      // 309: iload 13
      // 30b: ifeq 11f
      // 30e: invokestatic org/bukkit/Bukkit.getConsoleSender ()Lorg/bukkit/command/ConsoleCommandSender;
      // 311: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 314: aload 15
      // 316: bipush 2
      // 317: anewarray 17
      // 31a: dup_x1
      // 31b: swap
      // 31c: bipush 1
      // 31d: swap
      // 31e: aastore
      // 31f: dup_x1
      // 320: swap
      // 321: bipush 0
      // 322: swap
      // 323: aastore
      // 324: invokestatic me/rerere/matrix/C__/C_0Q_27.m_1_302 ([Ljava/lang/Object;)Ljava/lang/String;
      // 327: invokeinterface org/bukkit/command/ConsoleCommandSender.sendMessage (Ljava/lang/String;)V 2
      // 32c: return
      // try (24 -> 48): 48 me/rerere/matrix/_/ls
      // try (60 -> 69): 70 me/rerere/matrix/_/ls
      // try (65 -> 73): 74 me/rerere/matrix/_/ls
      // try (96 -> 101): 102 me/rerere/matrix/_/ls
      // try (121 -> 124): 125 me/rerere/matrix/_/ls
      // try (153 -> 162): 163 me/rerere/matrix/_/ls
      // try (171 -> 175): 176 me/rerere/matrix/_/ls
      // try (179 -> 185): 186 me/rerere/matrix/_/ls
      // try (184 -> 192): 193 me/rerere/matrix/_/ls
      // try (195 -> 198): 199 me/rerere/matrix/_/ls
      // try (269 -> 277): 278 me/rerere/matrix/_/ls
      // try (280 -> 286): 287 me/rerere/matrix/_/ls
      // try (289 -> 293): 294 me/rerere/matrix/_/ls
      // try (324 -> 332): 333 me/rerere/matrix/_/ls
   }

   public C_0Q_27() {
      long var1 = a ^ 104062760212350L;
      long var3 = var1 ^ 24162260009285L;
      super(
         a(22097, 5308444066210418118L ^ var1),
         a(21675, 4899982160871395129L ^ var1),
         al.m_7_2479(a(2049, 1944997643705373588L ^ var1), var3),
         a(2867, 2467229696780751015L ^ var1)
      );
   }

   public List m_6_305(Object[] var1) {
      return null;
   }

   public static void m_6_309(String var0) {
      fd_9_85 = var0;
   }

   public static String m_1_310() {
      return fd_9_85;
   }

   static {
      m_6_309("ZVDF7");
      long var0 = a ^ 94875390215915L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "¦¼Ef¶F\u0015fú\u0010\u0014\u0003\f\u0004.\u00817Ó\u0006/[âÈ\u009eöáµ\u0005?-þó\u0010s\u009e'æÓ0\u008b6X\u0084Mv^\u001f\u0089°\u0010Å{ÉÒ£^SE\u009cýðL)9Vk@\u0003\u0097ùõ\u0095\u009ciàÒt\nuo\u0088\b\u0085\u001fßI\u001c\u001ew\u0093TÑ$ÕQ_÷÷/\u0093\u009e6«ÿ\u0006ïähð\u0094V\\Øà\\\u0080»=\u0006l©O¢¼»_ê\u0085ã\u0006$\u00106ô:GIGT\u0088CU\u001d_]!\u001dÖ\u0010Ë2\u009cHÁÕòÐµ\rS|\u001d@Ñ\u0099";
      int var8 = "¦¼Ef¶F\u0015fú\u0010\u0014\u0003\f\u0004.\u00817Ó\u0006/[âÈ\u009eöáµ\u0005?-þó\u0010s\u009e'æÓ0\u008b6X\u0084Mv^\u001f\u0089°\u0010Å{ÉÒ£^SE\u009cýðL)9Vk@\u0003\u0097ùõ\u0095\u009ciàÒt\nuo\u0088\b\u0085\u001fßI\u001c\u001ew\u0093TÑ$ÕQ_÷÷/\u0093\u009e6«ÿ\u0006ïähð\u0094V\\Øà\\\u0080»=\u0006l©O¢¼»_ê\u0085ã\u0006$\u00106ô:GIGT\u0088CU\u001d_]!\u001dÖ\u0010Ë2\u009cHÁÕòÐµ\rS|\u001d@Ñ\u0099"
         .length();
      char var5 = ' ';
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
                     c = new String[8];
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

                  var6 = "Å×¼\u0095@ÿ\u0004õ¶IÆ¿+«Ì¾!\u0097Jã\u001e\u001e³-\u0018c\u001aY3@\u0015ò\"å\u0019Ñ&\u0012oiD(\u0012\u0099eÙ<a\u0005";
                  var8 = "Å×¼\u0095@ÿ\u0004õ¶IÆ¿+«Ì¾!\u0097Jã\u001e\u001e³-\u0018c\u001aY3@\u0015ò\"å\u0019Ñ&\u0012oiD(\u0012\u0099eÙ<a\u0005".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26888;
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
            throw new RuntimeException("me/rerere/matrix/_/0Q", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0Q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
