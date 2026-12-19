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
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;

public final class C_0R_28 extends C_0n_51 {
   @NotNull
   public static final C_6x_304 fd_8_86;
   @Nullable
   private final List fd_9_87;
   private static int[] fd_7_88;
   private static final long a = aq.a(-3893566869635013040L, -6478894312532957699L, MethodHandles.lookup().lookupClass()).a(154365286252054L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public C_0R_28() {
      long var1 = a ^ 75179185519343L;
      super(
         a(22121, 6705748405947210977L ^ var1),
         a(25055, 3975764566752144208L ^ var1),
         a(20856, 8654335873657019391L ^ var1),
         a(14308, 8990856459913035111L ^ var1)
      );
   }

   public void m_6_314(@NotNull CommandSender param1, @NotNull String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_0R_28.a J
      // 003: ldc2_w 10074976135155
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 126254916762299
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 12430154677638
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 62784965155990
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 11897202148614
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 86967276102581
      // 029: lxor
      // 02a: lstore 13
      // 02c: dup2
      // 02d: ldc2_w 30949082258205
      // 030: lxor
      // 031: lstore 15
      // 033: dup2
      // 034: ldc2_w 93663827733895
      // 037: lxor
      // 038: lstore 17
      // 03a: dup2
      // 03b: ldc2_w 43212434914304
      // 03e: lxor
      // 03f: lstore 19
      // 041: dup2
      // 042: ldc2_w 133303594045708
      // 045: lxor
      // 046: lstore 21
      // 048: dup2
      // 049: ldc2_w 85565732486390
      // 04c: lxor
      // 04d: lstore 23
      // 04f: dup2
      // 050: ldc2_w 69681722157297
      // 053: lxor
      // 054: lstore 25
      // 056: dup2
      // 057: ldc2_w 98752444359396
      // 05a: lxor
      // 05b: lstore 27
      // 05d: dup2
      // 05e: ldc2_w 25893262506026
      // 061: lxor
      // 062: lstore 29
      // 064: dup2
      // 065: ldc2_w 48833692926900
      // 068: lxor
      // 069: dup2
      // 06a: bipush 8
      // 06c: lushr
      // 06d: lstore 31
      // 06f: dup2
      // 070: bipush 56
      // 072: lshl
      // 073: bipush 56
      // 075: lushr
      // 076: l2i
      // 077: istore 33
      // 079: pop2
      // 07a: pop2
      // 07b: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 07e: istore 34
      // 080: aload 2
      // 081: iload 34
      // 083: ifne 0a2
      // 086: arraylength
      // 087: bipush 1
      // 088: if_icmpgt 0a1
      // 08b: goto 092
      // 08e: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 091: athrow
      // 092: getstatic me/rerere/matrix/C__/C_0R_28.fd_8_86 Lme/rerere/matrix/C__/C_6x_304;
      // 095: lload 5
      // 097: aload 1
      // 098: aload 2
      // 099: invokevirtual me/rerere/matrix/C__/C_6x_304.m_6_2416 (JLorg/bukkit/command/CommandSender;[Ljava/lang/String;)V
      // 09c: return
      // 09d: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a0: athrow
      // 0a1: aload 2
      // 0a2: bipush 1
      // 0a3: aaload
      // 0a4: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 0a7: dup
      // 0a8: ifnonnull 0d6
      // 0ab: pop
      // 0ac: aload 0
      // 0ad: checkcast me/rerere/matrix/C__/C_0R_28
      // 0b0: astore 38
      // 0b2: bipush 0
      // 0b3: istore 39
      // 0b5: aload 1
      // 0b6: aload 2
      // 0b7: bipush 1
      // 0b8: aaload
      // 0b9: lload 9
      // 0bb: bipush 2
      // 0bc: anewarray 167
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c5: bipush 1
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: invokestatic me/rerere/matrix/C__/C_0R_28.m_1_312 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0d0: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0d5: return
      // 0d6: astore 35
      // 0d8: iload 34
      // 0da: ifne 103
      // 0dd: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 0e0: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 0e3: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0e6: aload 35
      // 0e8: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 0ed: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 0f0: dup
      // 0f1: ifnonnull 127
      // 0f4: goto 0fb
      // 0f7: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0fa: athrow
      // 0fb: pop
      // 0fc: goto 103
      // 0ff: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 102: athrow
      // 103: bipush 0
      // 104: istore 38
      // 106: aload 1
      // 107: aload 2
      // 108: bipush 1
      // 109: aaload
      // 10a: lload 15
      // 10c: bipush 2
      // 10d: anewarray 167
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 1
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: invokestatic me/rerere/matrix/C__/C_0R_28.m_7_318 ([Ljava/lang/Object;)Ljava/lang/String;
      // 121: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 126: return
      // 127: astore 36
      // 129: aload 1
      // 12a: aload 35
      // 12c: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 131: lload 11
      // 133: bipush 2
      // 134: anewarray 167
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13d: bipush 1
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: invokestatic me/rerere/matrix/C__/C_0R_28.m_8_317 ([Ljava/lang/Object;)Ljava/lang/String;
      // 148: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 14d: aload 1
      // 14e: aload 36
      // 150: invokevirtual me/rerere/matrix/_/mk.m_h_R17 ()Lme/rerere/matrix/_/n;
      // 153: invokevirtual me/rerere/matrix/_/n.h ()Ljava/lang/String;
      // 156: lload 21
      // 158: dup2_x1
      // 159: pop2
      // 15a: bipush 2
      // 15b: anewarray 167
      // 15e: dup_x1
      // 15f: swap
      // 160: bipush 1
      // 161: swap
      // 162: aastore
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 169: bipush 0
      // 16a: swap
      // 16b: aastore
      // 16c: invokestatic me/rerere/matrix/C__/C_0R_28.m_6C_321 ([Ljava/lang/Object;)Ljava/lang/String;
      // 16f: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 174: aload 1
      // 175: aload 36
      // 177: bipush 0
      // 178: anewarray 167
      // 17b: invokevirtual me/rerere/matrix/_/mk.m_5_R1 ([Ljava/lang/Object;)J
      // 17e: invokestatic me/rerere/matrix/thirdparty/kotlin/time/Duration.toString-impl (J)Ljava/lang/String;
      // 181: lload 23
      // 183: bipush 2
      // 184: anewarray 167
      // 187: dup_x2
      // 188: dup_x2
      // 189: pop
      // 18a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18d: bipush 1
      // 18e: swap
      // 18f: aastore
      // 190: dup_x1
      // 191: swap
      // 192: bipush 0
      // 193: swap
      // 194: aastore
      // 195: invokestatic me/rerere/matrix/C__/C_0R_28.m_6y_320 ([Ljava/lang/Object;)Ljava/lang/String;
      // 198: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 19d: aload 1
      // 19e: aload 36
      // 1a0: invokevirtual me/rerere/matrix/_/mk.m_h_R12 ()Z
      // 1a3: lload 25
      // 1a5: bipush 2
      // 1a6: anewarray 167
      // 1a9: dup_x2
      // 1aa: dup_x2
      // 1ab: pop
      // 1ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1af: bipush 1
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x1
      // 1b3: swap
      // 1b4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b7: bipush 0
      // 1b8: swap
      // 1b9: aastore
      // 1ba: invokestatic me/rerere/matrix/C__/C_0R_28.m_9_313 ([Ljava/lang/Object;)Ljava/lang/String;
      // 1bd: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 1c2: iload 34
      // 1c4: ifne 281
      // 1c7: aload 36
      // 1c9: invokevirtual me/rerere/matrix/_/mk.m_h_R5 ()Lme/rerere/matrix/_/py;
      // 1cc: ldc me/rerere/matrix/C__/C_4o_230
      // 1ce: lload 27
      // 1d0: bipush 2
      // 1d1: anewarray 167
      // 1d4: dup_x2
      // 1d5: dup_x2
      // 1d6: pop
      // 1d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1da: bipush 1
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x1
      // 1de: swap
      // 1df: bipush 0
      // 1e0: swap
      // 1e1: aastore
      // 1e2: invokevirtual me/rerere/matrix/_/py.m_6_R2 ([Ljava/lang/Object;)Lme/rerere/matrix/_/kf;
      // 1e5: checkcast me/rerere/matrix/C__/C_4o_230
      // 1e8: dup
      // 1e9: ifnull 280
      // 1ec: goto 1f3
      // 1ef: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f2: athrow
      // 1f3: astore 39
      // 1f5: bipush 0
      // 1f6: istore 40
      // 1f8: aload 1
      // 1f9: aload 39
      // 1fb: bipush 0
      // 1fc: anewarray 167
      // 1ff: invokevirtual me/rerere/matrix/C__/C_4o_230.m_6_1926 ([Ljava/lang/Object;)D
      // 202: invokestatic me/rerere/matrix/_/cj.h (D)D
      // 205: lload 31
      // 207: dup2_x2
      // 208: pop2
      // 209: aload 39
      // 20b: bipush 0
      // 20c: anewarray 167
      // 20f: invokevirtual me/rerere/matrix/C__/C_4o_230.m_2_1927 ([Ljava/lang/Object;)I
      // 212: iload 33
      // 214: i2b
      // 215: bipush 4
      // 216: anewarray 167
      // 219: dup_x1
      // 21a: swap
      // 21b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21e: bipush 3
      // 21f: swap
      // 220: aastore
      // 221: dup_x1
      // 222: swap
      // 223: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 226: bipush 2
      // 227: swap
      // 228: aastore
      // 229: dup_x2
      // 22a: dup_x2
      // 22b: pop
      // 22c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22f: bipush 1
      // 230: swap
      // 231: aastore
      // 232: dup_x2
      // 233: dup_x2
      // 234: pop
      // 235: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 238: bipush 0
      // 239: swap
      // 23a: aastore
      // 23b: invokestatic me/rerere/matrix/C__/C_0R_28.m_3_311 ([Ljava/lang/Object;)Ljava/lang/String;
      // 23e: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 243: aload 1
      // 244: aload 36
      // 246: invokevirtual me/rerere/matrix/_/mk.m_h_R13 ()Lme/rerere/matrix/_/uj;
      // 249: lload 17
      // 24b: bipush 1
      // 24c: anewarray 167
      // 24f: dup_x2
      // 250: dup_x2
      // 251: pop
      // 252: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 255: bipush 0
      // 256: swap
      // 257: aastore
      // 258: invokevirtual me/rerere/matrix/_/uj.m_6_R1 ([Ljava/lang/Object;)I
      // 25b: lload 29
      // 25d: dup2_x1
      // 25e: pop2
      // 25f: bipush 2
      // 260: anewarray 167
      // 263: dup_x1
      // 264: swap
      // 265: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 268: bipush 1
      // 269: swap
      // 26a: aastore
      // 26b: dup_x2
      // 26c: dup_x2
      // 26d: pop
      // 26e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 271: bipush 0
      // 272: swap
      // 273: aastore
      // 274: invokestatic me/rerere/matrix/C__/C_0R_28.m_5_315 ([Ljava/lang/Object;)Ljava/lang/String;
      // 277: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 27c: nop
      // 27d: goto 282
      // 280: pop
      // 281: nop
      // 282: aload 36
      // 284: invokevirtual me/rerere/matrix/_/mk.m_h_R13 ()Lme/rerere/matrix/_/uj;
      // 287: astore 37
      // 289: bipush 0
      // 28a: istore 38
      // 28c: bipush 0
      // 28d: anewarray 167
      // 290: invokestatic me/rerere/matrix/_/jv.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/enums/EnumEntries;
      // 293: invokeinterface me/rerere/matrix/thirdparty/kotlin/enums/EnumEntries.iterator ()Ljava/util/Iterator; 1
      // 298: astore 39
      // 29a: aload 39
      // 29c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2a1: ifeq 320
      // 2a4: aload 39
      // 2a6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2ab: checkcast me/rerere/matrix/_/jv
      // 2ae: astore 40
      // 2b0: aload 40
      // 2b2: invokevirtual me/rerere/matrix/_/jv.m_h_R1 ()Z
      // 2b5: iload 34
      // 2b7: ifne 322
      // 2ba: iload 34
      // 2bc: ifne 2d7
      // 2bf: goto 2c6
      // 2c2: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2c5: athrow
      // 2c6: ifeq 29a
      // 2c9: goto 2d0
      // 2cc: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2cf: athrow
      // 2d0: aload 37
      // 2d2: aload 40
      // 2d4: invokevirtual me/rerere/matrix/_/uj.h (Lme/rerere/matrix/_/jv;)I
      // 2d7: istore 41
      // 2d9: iload 41
      // 2db: iload 34
      // 2dd: ifne 319
      // 2e0: ifle 29a
      // 2e3: goto 2ea
      // 2e6: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2e9: athrow
      // 2ea: aload 1
      // 2eb: aload 40
      // 2ed: invokevirtual me/rerere/matrix/_/jv.m_h_R2 ()Ljava/lang/String;
      // 2f0: lload 13
      // 2f2: dup2_x1
      // 2f3: pop2
      // 2f4: iload 41
      // 2f6: bipush 3
      // 2f7: anewarray 167
      // 2fa: dup_x1
      // 2fb: swap
      // 2fc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ff: bipush 2
      // 300: swap
      // 301: aastore
      // 302: dup_x1
      // 303: swap
      // 304: bipush 1
      // 305: swap
      // 306: aastore
      // 307: dup_x2
      // 308: dup_x2
      // 309: pop
      // 30a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30d: bipush 0
      // 30e: swap
      // 30f: aastore
      // 310: invokestatic me/rerere/matrix/C__/C_0R_28.m_4_322 ([Ljava/lang/Object;)Ljava/lang/String;
      // 313: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 318: bipush 1
      // 319: istore 38
      // 31b: iload 34
      // 31d: ifeq 29a
      // 320: iload 38
      // 322: ifne 33f
      // 325: aload 1
      // 326: sipush 4471
      // 329: ldc2_w 7441757353047312118
      // 32c: lload 3
      // 32d: lxor
      // 32e: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0R_28.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 338: goto 33f
      // 33b: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 33e: athrow
      // 33f: aload 1
      // 340: sipush 7124
      // 343: ldc2_w 952922939402013762
      // 346: lload 3
      // 347: lxor
      // 348: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0R_28.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 352: aload 36
      // 354: bipush 0
      // 355: anewarray 167
      // 358: invokevirtual me/rerere/matrix/_/mk.m_6_R3 ([Ljava/lang/Object;)Lme/rerere/matrix/_/xb;
      // 35b: invokevirtual me/rerere/matrix/_/xb.m_h_R1 ()[Ljava/lang/Object;
      // 35e: checkcast [Lme/rerere/matrix/C__/C_0I_19;
      // 361: astore 39
      // 363: bipush 0
      // 364: istore 40
      // 366: aload 39
      // 368: arraylength
      // 369: bipush -1
      // 36a: iadd
      // 36b: istore 41
      // 36d: bipush 0
      // 36e: iload 34
      // 370: ifne 3d8
      // 373: iload 41
      // 375: if_icmpgt 3d6
      // 378: goto 37f
      // 37b: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 37e: athrow
      // 37f: iload 41
      // 381: istore 42
      // 383: iinc 41 -1
      // 386: aload 39
      // 388: iload 42
      // 38a: aaload
      // 38b: astore 43
      // 38d: aload 43
      // 38f: ifnull 3d0
      // 392: aload 1
      // 393: aload 43
      // 395: bipush 0
      // 396: anewarray 167
      // 399: invokevirtual me/rerere/matrix/C__/C_0I_19.m_4_245 ([Ljava/lang/Object;)Ljava/lang/String;
      // 39c: aload 43
      // 39e: bipush 0
      // 39f: anewarray 167
      // 3a2: invokevirtual me/rerere/matrix/C__/C_0I_19.m_2_R1 ([Ljava/lang/Object;)Ljava/util/Map;
      // 3a5: lload 19
      // 3a7: invokestatic me/rerere/matrix/_/km.m_6_3018 (Ljava/util/Map;J)Ljava/lang/String;
      // 3aa: lload 7
      // 3ac: dup2_x1
      // 3ad: pop2
      // 3ae: bipush 3
      // 3af: anewarray 167
      // 3b2: dup_x1
      // 3b3: swap
      // 3b4: bipush 2
      // 3b5: swap
      // 3b6: aastore
      // 3b7: dup_x2
      // 3b8: dup_x2
      // 3b9: pop
      // 3ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bd: bipush 1
      // 3be: swap
      // 3bf: aastore
      // 3c0: dup_x1
      // 3c1: swap
      // 3c2: bipush 0
      // 3c3: swap
      // 3c4: aastore
      // 3c5: invokestatic me/rerere/matrix/C__/C_0R_28.m_6g_316 ([Ljava/lang/Object;)Ljava/lang/String;
      // 3c8: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 3cd: bipush 1
      // 3ce: istore 40
      // 3d0: bipush 0
      // 3d1: iload 41
      // 3d3: if_icmple 37f
      // 3d6: iload 40
      // 3d8: ifne 3f5
      // 3db: aload 1
      // 3dc: sipush 18007
      // 3df: ldc2_w 2460076059847692738
      // 3e2: lload 3
      // 3e3: lxor
      // 3e4: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0R_28.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 3ee: goto 3f5
      // 3f1: invokestatic me/rerere/matrix/C__/C_0R_28.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3f4: athrow
      // 3f5: return
      // try (75 -> 81): 82 me/rerere/matrix/_/ls
      // try (78 -> 90): 90 me/rerere/matrix/_/ls
      // try (127 -> 137): 138 me/rerere/matrix/_/ls
      // try (129 -> 141): 142 me/rerere/matrix/_/ls
      // try (169 -> 280): 281 me/rerere/matrix/_/ls
      // try (386 -> 392): 393 me/rerere/matrix/_/ls
      // try (390 -> 396): 397 me/rerere/matrix/_/ls
      // try (403 -> 407): 408 me/rerere/matrix/_/ls
      // try (444 -> 452): 453 me/rerere/matrix/_/ls
      // try (476 -> 481): 482 me/rerere/matrix/_/ls
      // try (534 -> 542): 543 me/rerere/matrix/_/ls
   }

   static {
      int[] var10000 = new int[5];
      m_2_323(var10000);
      long var0 = a ^ 116564371104351L;
      Cipher var2;
      Cipher var13 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[23];
      int var7 = 0;
      String var6 = "\u008eÅbNek9>à2fä\u0098ú\u0087\u000b°\tÖ\u008f\u0099U9_fóÐ\u008e·$Ê»º[NyÃ\u001dãü¨\u009fB}\u008b\\\u007f\u009d>\u0002\u0080\u001e\u008e\u009e0\u0093$'°àÚGUSê4æq¼«ÕÂý\u009aI\u0019õ§yø\u0010¼¹R\u0001)\u0099Æ\u0000\u0011H\u0013ôÒó¿³\u0018³3Ö:\u001aix\u0082K`\u008d^Öv\u008f\u0085\u001a{°8ì´k½0|\u0092\tÓXiâ¤à*tý\u0091\u001b\u009bI=\u001b\b\u0001áêMõÓì\u0019\u0087ÞY ¤L\u0000\u0007+~q.à\u008c\u009bz¨Ív×\n@ÜÄ\u0017+\u009fÔ\u0011E \u009b}\u0089qnÜ\u0015\u001aExÿÛ\u001c\u009f\u0018²1;GM\u0011K\u0082\u0087ý`\u001f>\"*UÕôÉA*Þp0\u0001\u008eÂ\u001cy\"á\u008a¡\u009dI\u00110GáÖ(\u0007jÌäÌÙcãÄJ©\u001efÈÜ\u008cï\u0099\u001e\u008cq\u0012:ðh°4+i¥ù\u0092¿àå\u0087ËÇîg\u0018\u0001$;\u0092?>81¢\u0090\u0000»À_LýëÍÿFäÉ\u0010\u0011(ê\u00058R*qçv\u008a\u0090\u0096¡\t_\u000eÁ\r¶õu\u0088Ão[iY\u009eo\u001f¡\u0092/d\u0084ê\u0004.\u0087»ß â7/x¾Â#þ5®{ÚñkÑ@X«\u0013¯Þì(\u0010Ê\u001f>\u0099×Å%\u0004(2\bhE¼k¥!øÿ¸>\u009d\u001a\u0001M2|\u0018öt-Â\tvo(}?âe>Þ6\u0083h½' U\u0018³ÀËÛv(2¬ÅzYù(\u0093_Ý¦ÞàgÏ CE {3eÈÕ\u0084ä\u0082!}hBÛ/\u000b¼\u0091E\u00101\u0018ç\u008c\u001f\u0083\\@s\u0016_\u0084J\u0018È·ädjã\u001a\u0080ÆÂßuÇ\u0011zë®\u008e²\u000bµÎÿú HÐA¸²\u0014Ô'|à`´ã\u0091\u001e5\nà\u009bÑmì\u008cÀ³\u0093=òÿ\u009e±J8ÆºK¼\u008cCÜ\u0098`ªjézY\u0013¥\u0086¾äeð\u0000±\u0092\u0082ÙN\u0013IÕ¢Z\u0091õ{\u0082¹l\u0083D@][ÐS\u0085\u0016êsà©aõ\u008e«Ö\u0010\u001e\\!fOÃ\u0097pÉ(\u008dñ®m'\u0011Ph\"ÜõnË\u0094\\\u0081\u008e©£\u009cÇÈ\u0004\u0090|K\u0087\t>~p\u0005\u009a)¥_»F÷(\u0098W|\u008c\u0092KDì'\u00adã§ç\u001c´äôê¾¶\u0082\u009dÂp÷*;|´\u00830\u0083\u0086°FGømL\nR\u007f xí\u0097*0Æ\u0092öì\u009e\t=þØç»\u009cÜ'¬»\u00adEûS¾-Æ~nTvþ=_¡<\u008fÙ\u0019µ3MP\r\u009dÌÔ\u0002µwrû\u0018\u001c\u0099_\r\u0083:¿\u008a¾½×^Ó\u00157zH©£\u000eÁµ¤î\u0010\u00ad¯\u0098D\u0003\u0082\u0080\u001dÏV~\u001c\u0080a\u001c\u009bH4\u0085wWúíé\u000b¥úxlÁ\u008e\u00ad\u0014T\u001eÁÐtÏ=ÔíI%Øâ\u00ad¾þ\\í¥ØÈ!\u0019m6½¯\"\u008f\u0095ÕÏL\u008cÄy\u001aGHsÊÕ¾(öZÊ\u0019\u0014{A\nôR~ê";
      int var8 = "\u008eÅbNek9>à2fä\u0098ú\u0087\u000b°\tÖ\u008f\u0099U9_fóÐ\u008e·$Ê»º[NyÃ\u001dãü¨\u009fB}\u008b\\\u007f\u009d>\u0002\u0080\u001e\u008e\u009e0\u0093$'°àÚGUSê4æq¼«ÕÂý\u009aI\u0019õ§yø\u0010¼¹R\u0001)\u0099Æ\u0000\u0011H\u0013ôÒó¿³\u0018³3Ö:\u001aix\u0082K`\u008d^Öv\u008f\u0085\u001a{°8ì´k½0|\u0092\tÓXiâ¤à*tý\u0091\u001b\u009bI=\u001b\b\u0001áêMõÓì\u0019\u0087ÞY ¤L\u0000\u0007+~q.à\u008c\u009bz¨Ív×\n@ÜÄ\u0017+\u009fÔ\u0011E \u009b}\u0089qnÜ\u0015\u001aExÿÛ\u001c\u009f\u0018²1;GM\u0011K\u0082\u0087ý`\u001f>\"*UÕôÉA*Þp0\u0001\u008eÂ\u001cy\"á\u008a¡\u009dI\u00110GáÖ(\u0007jÌäÌÙcãÄJ©\u001efÈÜ\u008cï\u0099\u001e\u008cq\u0012:ðh°4+i¥ù\u0092¿àå\u0087ËÇîg\u0018\u0001$;\u0092?>81¢\u0090\u0000»À_LýëÍÿFäÉ\u0010\u0011(ê\u00058R*qçv\u008a\u0090\u0096¡\t_\u000eÁ\r¶õu\u0088Ão[iY\u009eo\u001f¡\u0092/d\u0084ê\u0004.\u0087»ß â7/x¾Â#þ5®{ÚñkÑ@X«\u0013¯Þì(\u0010Ê\u001f>\u0099×Å%\u0004(2\bhE¼k¥!øÿ¸>\u009d\u001a\u0001M2|\u0018öt-Â\tvo(}?âe>Þ6\u0083h½' U\u0018³ÀËÛv(2¬ÅzYù(\u0093_Ý¦ÞàgÏ CE {3eÈÕ\u0084ä\u0082!}hBÛ/\u000b¼\u0091E\u00101\u0018ç\u008c\u001f\u0083\\@s\u0016_\u0084J\u0018È·ädjã\u001a\u0080ÆÂßuÇ\u0011zë®\u008e²\u000bµÎÿú HÐA¸²\u0014Ô'|à`´ã\u0091\u001e5\nà\u009bÑmì\u008cÀ³\u0093=òÿ\u009e±J8ÆºK¼\u008cCÜ\u0098`ªjézY\u0013¥\u0086¾äeð\u0000±\u0092\u0082ÙN\u0013IÕ¢Z\u0091õ{\u0082¹l\u0083D@][ÐS\u0085\u0016êsà©aõ\u008e«Ö\u0010\u001e\\!fOÃ\u0097pÉ(\u008dñ®m'\u0011Ph\"ÜõnË\u0094\\\u0081\u008e©£\u009cÇÈ\u0004\u0090|K\u0087\t>~p\u0005\u009a)¥_»F÷(\u0098W|\u008c\u0092KDì'\u00adã§ç\u001c´äôê¾¶\u0082\u009dÂp÷*;|´\u00830\u0083\u0086°FGømL\nR\u007f xí\u0097*0Æ\u0092öì\u009e\t=þØç»\u009cÜ'¬»\u00adEûS¾-Æ~nTvþ=_¡<\u008fÙ\u0019µ3MP\r\u009dÌÔ\u0002µwrû\u0018\u001c\u0099_\r\u0083:¿\u008a¾½×^Ó\u00157zH©£\u000eÁµ¤î\u0010\u00ad¯\u0098D\u0003\u0082\u0080\u001dÏV~\u001c\u0080a\u001c\u009bH4\u0085wWúíé\u000b¥úxlÁ\u008e\u00ad\u0014T\u001eÁÐtÏ=ÔíI%Øâ\u00ad¾þ\\í¥ØÈ!\u0019m6½¯\"\u008f\u0095ÕÏL\u008cÄy\u001aGHsÊÕ¾(öZÊ\u0019\u0014{A\nôR~ê"
         .length();
      char var5 = 'P';
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var20;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[23];
                     fd_8_86 = new C_6x_304(null);
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var20;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "Bg_Á##Hm¿.å3nÀb-(IWi¡\u009bx\u009aÎ©Æìv«ÄÑW.\u0095¯B¯>^!\u0093.ù\u009b\u008dCSEªå«o5#[\u007f";
                  var8 = "Bg_Á##Hm¿.å3nÀb-(IWi¡\u009bx\u009aÎ©Æìv«ÄÑW.\u0095¯B¯>^!\u0093.ù\u009b\u008dCSEªå«o5#[\u007f".length();
                  var5 = 16;
                  var12 = -1;
            }

            var14 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   @Nullable
   public List m_6_319(Object[] var1) {
      return this.fd_9_87;
   }

   public static void m_2_323(int[] var0) {
      fd_7_88 = var0;
   }

   public static int[] m_2_324() {
      return fd_7_88;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32237;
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
            throw new RuntimeException("me/rerere/matrix/_/0R", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0R" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
