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

public final class C_08_9 extends C_0n_51 {
   @Nullable
   private final List fd_9_46;
   private static final long a = aq.a(5593059833678548793L, -985005447295532681L, MethodHandles.lookup().lookupClass()).a(144565412890354L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public C_08_9() {
      long var1 = a ^ 109483914346802L;
      super(a(11788, 9033166139267582224L ^ var1), "", a(5985, 27231548770136191L ^ var1), a(17991, 39090725400043852L ^ var1));
      this._/* $VF was: 6 */(new Object[]{true});
   }

   public void m_6_164(@NotNull CommandSender param1, @NotNull String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_08_9.a J
      // 003: ldc2_w 54456628921927
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 11449253258566
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 55009771021358
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 40417748605103
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 117086362762264
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 126473937873899
      // 029: lxor
      // 02a: lstore 13
      // 02c: dup2
      // 02d: ldc2_w 27818194243365
      // 030: lxor
      // 031: lstore 15
      // 033: dup2
      // 034: ldc2_w 5310704000986
      // 037: lxor
      // 038: lstore 17
      // 03a: dup2
      // 03b: ldc2_w 135650228275156
      // 03e: lxor
      // 03f: lstore 19
      // 041: dup2
      // 042: ldc2_w 106420211649086
      // 045: lxor
      // 046: lstore 21
      // 048: dup2
      // 049: ldc2_w 97190527414895
      // 04c: lxor
      // 04d: lstore 23
      // 04f: dup2
      // 050: ldc2_w 61785020952840
      // 053: lxor
      // 054: lstore 25
      // 056: dup2
      // 057: ldc2_w 130539346205200
      // 05a: lxor
      // 05b: lstore 27
      // 05d: dup2
      // 05e: ldc2_w 53100191572890
      // 061: lxor
      // 062: lstore 29
      // 064: dup2
      // 065: ldc2_w 69947816809433
      // 068: lxor
      // 069: lstore 31
      // 06b: dup2
      // 06c: ldc2_w 70900447879126
      // 06f: lxor
      // 070: lstore 33
      // 072: dup2
      // 073: ldc2_w 8411888624781
      // 076: lxor
      // 077: lstore 35
      // 079: dup2
      // 07a: ldc2_w 138459618938863
      // 07d: lxor
      // 07e: lstore 37
      // 080: dup2
      // 081: ldc2_w 64178029283923
      // 084: lxor
      // 085: lstore 39
      // 087: pop2
      // 088: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 08b: istore 41
      // 08d: aload 1
      // 08e: iload 41
      // 090: ifeq 0a8
      // 093: instanceof org/bukkit/command/ConsoleCommandSender
      // 096: ifne 0bb
      // 099: goto 0a0
      // 09c: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09f: athrow
      // 0a0: aload 1
      // 0a1: goto 0a8
      // 0a4: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a7: athrow
      // 0a8: sipush 1327
      // 0ab: ldc2_w 1631944285652264308
      // 0ae: lload 3
      // 0af: lxor
      // 0b0: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0ba: return
      // 0bb: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 0be: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 0c1: invokevirtual me/rerere/matrix/Matrix.getDataFolder ()Ljava/io/File;
      // 0c4: sipush 20011
      // 0c7: ldc2_w 5260020230615625329
      // 0ca: lload 3
      // 0cb: lxor
      // 0cc: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.resolve (Ljava/io/File;Ljava/lang/String;)Ljava/io/File;
      // 0d4: astore 42
      // 0d6: aload 42
      // 0d8: invokevirtual java/io/File.exists ()Z
      // 0db: iload 41
      // 0dd: ifeq 0fc
      // 0e0: ifeq 0f7
      // 0e3: goto 0ea
      // 0e6: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e9: athrow
      // 0ea: aload 42
      // 0ec: invokevirtual java/io/File.delete ()Z
      // 0ef: pop
      // 0f0: goto 0f7
      // 0f3: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f6: athrow
      // 0f7: aload 42
      // 0f9: invokevirtual java/io/File.createNewFile ()Z
      // 0fc: pop
      // 0fd: aload 42
      // 0ff: sipush 30094
      // 102: ldc2_w 2260986171511756285
      // 105: lload 3
      // 106: lxor
      // 107: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aconst_null
      // 10d: bipush 2
      // 10e: aconst_null
      // 10f: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.writeText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 112: aload 42
      // 114: sipush 13109
      // 117: ldc2_w 1574504255844422465
      // 11a: lload 3
      // 11b: lxor
      // 11c: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aconst_null
      // 122: bipush 2
      // 123: aconst_null
      // 124: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 127: aload 42
      // 129: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 12c: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 12f: invokevirtual me/rerere/matrix/Matrix.getDescription ()Lorg/bukkit/plugin/PluginDescriptionFile;
      // 132: invokevirtual org/bukkit/plugin/PluginDescriptionFile.getVersion ()Ljava/lang/String;
      // 135: lload 17
      // 137: dup2_x1
      // 138: pop2
      // 139: bipush 2
      // 13a: anewarray 46
      // 13d: dup_x1
      // 13e: swap
      // 13f: bipush 1
      // 140: swap
      // 141: aastore
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: invokestatic me/rerere/matrix/C__/C_08_9.m_6J_168 ([Ljava/lang/Object;)Ljava/lang/String;
      // 14e: aconst_null
      // 14f: bipush 2
      // 150: aconst_null
      // 151: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 154: aload 42
      // 156: invokestatic org/bukkit/Bukkit.getBukkitVersion ()Ljava/lang/String;
      // 159: lload 23
      // 15b: dup2_x1
      // 15c: pop2
      // 15d: bipush 2
      // 15e: anewarray 46
      // 161: dup_x1
      // 162: swap
      // 163: bipush 1
      // 164: swap
      // 165: aastore
      // 166: dup_x2
      // 167: dup_x2
      // 168: pop
      // 169: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16c: bipush 0
      // 16d: swap
      // 16e: aastore
      // 16f: invokestatic me/rerere/matrix/C__/C_08_9.m_6A_169 ([Ljava/lang/Object;)Ljava/lang/String;
      // 172: aconst_null
      // 173: bipush 2
      // 174: aconst_null
      // 175: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 178: aload 42
      // 17a: invokestatic org/bukkit/Bukkit.getVersion ()Ljava/lang/String;
      // 17d: lload 5
      // 17f: bipush 2
      // 180: anewarray 46
      // 183: dup_x2
      // 184: dup_x2
      // 185: pop
      // 186: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 189: bipush 1
      // 18a: swap
      // 18b: aastore
      // 18c: dup_x1
      // 18d: swap
      // 18e: bipush 0
      // 18f: swap
      // 190: aastore
      // 191: invokestatic me/rerere/matrix/C__/C_08_9.m_6g_163 ([Ljava/lang/Object;)Ljava/lang/String;
      // 194: aconst_null
      // 195: bipush 2
      // 196: aconst_null
      // 197: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 19a: aload 42
      // 19c: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 19f: invokevirtual me/rerere/matrix/_/q.h ()Lme/rerere/matrix/_/w;
      // 1a2: invokevirtual me/rerere/matrix/_/w.name ()Ljava/lang/String;
      // 1a5: lload 11
      // 1a7: dup2_x1
      // 1a8: pop2
      // 1a9: bipush 2
      // 1aa: anewarray 46
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: bipush 1
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x2
      // 1b3: dup_x2
      // 1b4: pop
      // 1b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b8: bipush 0
      // 1b9: swap
      // 1ba: aastore
      // 1bb: invokestatic me/rerere/matrix/C__/C_08_9.m_6y_165 ([Ljava/lang/Object;)Ljava/lang/String;
      // 1be: aconst_null
      // 1bf: bipush 2
      // 1c0: aconst_null
      // 1c1: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 1c4: aload 42
      // 1c6: sipush 26198
      // 1c9: ldc2_w 2352755021074974256
      // 1cc: lload 3
      // 1cd: lxor
      // 1ce: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: invokestatic me/rerere/matrix/_/zt.h (Ljava/lang/String;)Ljava/lang/String;
      // 1d6: lload 9
      // 1d8: bipush 2
      // 1d9: anewarray 46
      // 1dc: dup_x2
      // 1dd: dup_x2
      // 1de: pop
      // 1df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e2: bipush 1
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: bipush 0
      // 1e8: swap
      // 1e9: aastore
      // 1ea: invokestatic me/rerere/matrix/C__/C_08_9.m_5_175 ([Ljava/lang/Object;)Ljava/lang/String;
      // 1ed: aconst_null
      // 1ee: bipush 2
      // 1ef: aconst_null
      // 1f0: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 1f3: aload 42
      // 1f5: sipush 17921
      // 1f8: ldc2_w 7769304448908289646
      // 1fb: lload 3
      // 1fc: lxor
      // 1fd: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: invokestatic me/rerere/matrix/_/zt.h (Ljava/lang/String;)Ljava/lang/String;
      // 205: sipush 6256
      // 208: ldc2_w 4832667473556584454
      // 20b: lload 3
      // 20c: lxor
      // 20d: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: invokestatic me/rerere/matrix/_/zt.h (Ljava/lang/String;)Ljava/lang/String;
      // 215: sipush 21695
      // 218: ldc2_w 3937174113060287704
      // 21b: lload 3
      // 21c: lxor
      // 21d: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: invokestatic me/rerere/matrix/_/zt.h (Ljava/lang/String;)Ljava/lang/String;
      // 225: lload 19
      // 227: bipush 4
      // 228: anewarray 46
      // 22b: dup_x2
      // 22c: dup_x2
      // 22d: pop
      // 22e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 231: bipush 3
      // 232: swap
      // 233: aastore
      // 234: dup_x1
      // 235: swap
      // 236: bipush 2
      // 237: swap
      // 238: aastore
      // 239: dup_x1
      // 23a: swap
      // 23b: bipush 1
      // 23c: swap
      // 23d: aastore
      // 23e: dup_x1
      // 23f: swap
      // 240: bipush 0
      // 241: swap
      // 242: aastore
      // 243: invokestatic me/rerere/matrix/C__/C_08_9.m_6x_174 ([Ljava/lang/Object;)Ljava/lang/String;
      // 246: aconst_null
      // 247: bipush 2
      // 248: aconst_null
      // 249: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 24c: aload 42
      // 24e: invokestatic java/lang/Runtime.getRuntime ()Ljava/lang/Runtime;
      // 251: invokevirtual java/lang/Runtime.maxMemory ()J
      // 254: sipush 16823
      // 257: ldc2_w 3539771056757661880
      // 25a: lload 3
      // 25b: lxor
      // 25c: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_08_9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: i2l
      // 262: ldiv
      // 263: sipush 32730
      // 266: ldc2_w 8354533032022138580
      // 269: lload 3
      // 26a: lxor
      // 26b: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_08_9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: i2l
      // 271: ldiv
      // 272: lload 25
      // 274: bipush 2
      // 275: anewarray 46
      // 278: dup_x2
      // 279: dup_x2
      // 27a: pop
      // 27b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27e: bipush 1
      // 27f: swap
      // 280: aastore
      // 281: dup_x2
      // 282: dup_x2
      // 283: pop
      // 284: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 287: bipush 0
      // 288: swap
      // 289: aastore
      // 28a: invokestatic me/rerere/matrix/C__/C_08_9.m_8_179 ([Ljava/lang/Object;)Ljava/lang/String;
      // 28d: aconst_null
      // 28e: bipush 2
      // 28f: aconst_null
      // 290: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 293: aload 42
      // 295: invokestatic java/lang/Runtime.getRuntime ()Ljava/lang/Runtime;
      // 298: invokevirtual java/lang/Runtime.totalMemory ()J
      // 29b: sipush 32730
      // 29e: ldc2_w 8354533032022138580
      // 2a1: lload 3
      // 2a2: lxor
      // 2a3: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_08_9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: i2l
      // 2a9: ldiv
      // 2aa: sipush 32730
      // 2ad: ldc2_w 8354533032022138580
      // 2b0: lload 3
      // 2b1: lxor
      // 2b2: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_08_9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: i2l
      // 2b8: ldiv
      // 2b9: lload 27
      // 2bb: bipush 2
      // 2bc: anewarray 46
      // 2bf: dup_x2
      // 2c0: dup_x2
      // 2c1: pop
      // 2c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c5: bipush 1
      // 2c6: swap
      // 2c7: aastore
      // 2c8: dup_x2
      // 2c9: dup_x2
      // 2ca: pop
      // 2cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ce: bipush 0
      // 2cf: swap
      // 2d0: aastore
      // 2d1: invokestatic me/rerere/matrix/C__/C_08_9.m_3_173 ([Ljava/lang/Object;)Ljava/lang/String;
      // 2d4: aconst_null
      // 2d5: bipush 2
      // 2d6: aconst_null
      // 2d7: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 2da: aload 42
      // 2dc: invokestatic java/lang/Runtime.getRuntime ()Ljava/lang/Runtime;
      // 2df: invokevirtual java/lang/Runtime.freeMemory ()J
      // 2e2: sipush 32730
      // 2e5: ldc2_w 8354533032022138580
      // 2e8: lload 3
      // 2e9: lxor
      // 2ea: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_08_9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: i2l
      // 2f0: ldiv
      // 2f1: sipush 32730
      // 2f4: ldc2_w 8354533032022138580
      // 2f7: lload 3
      // 2f8: lxor
      // 2f9: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_08_9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: i2l
      // 2ff: ldiv
      // 300: lload 13
      // 302: bipush 2
      // 303: anewarray 46
      // 306: dup_x2
      // 307: dup_x2
      // 308: pop
      // 309: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30c: bipush 1
      // 30d: swap
      // 30e: aastore
      // 30f: dup_x2
      // 310: dup_x2
      // 311: pop
      // 312: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 315: bipush 0
      // 316: swap
      // 317: aastore
      // 318: invokestatic me/rerere/matrix/C__/C_08_9.m_1_182 ([Ljava/lang/Object;)Ljava/lang/String;
      // 31b: aconst_null
      // 31c: bipush 2
      // 31d: aconst_null
      // 31e: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 321: aload 42
      // 323: invokestatic java/lang/Runtime.getRuntime ()Ljava/lang/Runtime;
      // 326: invokevirtual java/lang/Runtime.availableProcessors ()I
      // 329: lload 35
      // 32b: bipush 2
      // 32c: anewarray 46
      // 32f: dup_x2
      // 330: dup_x2
      // 331: pop
      // 332: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 335: bipush 1
      // 336: swap
      // 337: aastore
      // 338: dup_x1
      // 339: swap
      // 33a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 33d: bipush 0
      // 33e: swap
      // 33f: aastore
      // 340: invokestatic me/rerere/matrix/C__/C_08_9.m_9_171 ([Ljava/lang/Object;)Ljava/lang/String;
      // 343: aconst_null
      // 344: bipush 2
      // 345: aconst_null
      // 346: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 349: aload 42
      // 34b: invokestatic org/bukkit/Bukkit.getOnlinePlayers ()Ljava/util/Collection;
      // 34e: invokeinterface java/util/Collection.size ()I 1
      // 353: lload 29
      // 355: dup2_x1
      // 356: pop2
      // 357: bipush 2
      // 358: anewarray 46
      // 35b: dup_x1
      // 35c: swap
      // 35d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 360: bipush 1
      // 361: swap
      // 362: aastore
      // 363: dup_x2
      // 364: dup_x2
      // 365: pop
      // 366: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 369: bipush 0
      // 36a: swap
      // 36b: aastore
      // 36c: invokestatic me/rerere/matrix/C__/C_08_9.m_6q_178 ([Ljava/lang/Object;)Ljava/lang/String;
      // 36f: aconst_null
      // 370: bipush 2
      // 371: aconst_null
      // 372: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 375: aload 42
      // 377: invokestatic org/bukkit/Bukkit.getOnlineMode ()Z
      // 37a: lload 7
      // 37c: bipush 2
      // 37d: anewarray 46
      // 380: dup_x2
      // 381: dup_x2
      // 382: pop
      // 383: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 386: bipush 1
      // 387: swap
      // 388: aastore
      // 389: dup_x1
      // 38a: swap
      // 38b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 38e: bipush 0
      // 38f: swap
      // 390: aastore
      // 391: invokestatic me/rerere/matrix/C__/C_08_9.m_6i_167 ([Ljava/lang/Object;)Ljava/lang/String;
      // 394: aconst_null
      // 395: bipush 2
      // 396: aconst_null
      // 397: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 39a: aload 42
      // 39c: sipush 31529
      // 39f: ldc2_w 6209784500675402612
      // 3a2: lload 3
      // 3a3: lxor
      // 3a4: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: aconst_null
      // 3aa: bipush 2
      // 3ab: aconst_null
      // 3ac: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 3af: bipush 0
      // 3b0: anewarray 46
      // 3b3: invokestatic me/rerere/matrix/_/jv.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/enums/EnumEntries;
      // 3b6: checkcast java/lang/Iterable
      // 3b9: astore 43
      // 3bb: bipush 0
      // 3bc: istore 44
      // 3be: aload 43
      // 3c0: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 3c5: astore 45
      // 3c7: aload 45
      // 3c9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3ce: ifeq 4c5
      // 3d1: aload 45
      // 3d3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3d8: astore 46
      // 3da: aload 46
      // 3dc: checkcast me/rerere/matrix/_/jv
      // 3df: astore 47
      // 3e1: bipush 0
      // 3e2: istore 48
      // 3e4: aload 42
      // 3e6: aload 47
      // 3e8: invokevirtual me/rerere/matrix/_/jv.m_h_R2 ()Ljava/lang/String;
      // 3eb: lload 15
      // 3ed: dup2_x1
      // 3ee: pop2
      // 3ef: aload 47
      // 3f1: invokevirtual me/rerere/matrix/_/jv.m_h_R1 ()Z
      // 3f4: bipush 3
      // 3f5: anewarray 46
      // 3f8: dup_x1
      // 3f9: swap
      // 3fa: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3fd: bipush 2
      // 3fe: swap
      // 3ff: aastore
      // 400: dup_x1
      // 401: swap
      // 402: bipush 1
      // 403: swap
      // 404: aastore
      // 405: dup_x2
      // 406: dup_x2
      // 407: pop
      // 408: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40b: bipush 0
      // 40c: swap
      // 40d: aastore
      // 40e: invokestatic me/rerere/matrix/C__/C_08_9.m_6o_180 ([Ljava/lang/Object;)Ljava/lang/String;
      // 411: aconst_null
      // 412: bipush 2
      // 413: aconst_null
      // 414: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 417: iload 41
      // 419: ifeq 449
      // 41c: aload 47
      // 41e: bipush 0
      // 41f: anewarray 46
      // 422: invokevirtual me/rerere/matrix/_/jv.m_6_R4 ([Ljava/lang/Object;)Ljava/util/Set;
      // 425: iload 41
      // 427: ifeq 613
      // 42a: goto 431
      // 42d: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 430: athrow
      // 431: dup
      // 432: ifnull 448
      // 435: goto 43c
      // 438: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 43b: athrow
      // 43c: invokeinterface java/util/Set.size ()I 1
      // 441: goto 44a
      // 444: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 447: athrow
      // 448: pop
      // 449: bipush 0
      // 44a: ifle 4b4
      // 44d: aload 42
      // 44f: iload 41
      // 451: ifeq 496
      // 454: goto 45b
      // 457: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 45a: athrow
      // 45b: aload 47
      // 45d: bipush 0
      // 45e: anewarray 46
      // 461: invokevirtual me/rerere/matrix/_/jv.m_6_R4 ([Ljava/lang/Object;)Ljava/util/Set;
      // 464: dup
      // 465: ifnull 495
      // 468: goto 46f
      // 46b: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 46e: athrow
      // 46f: checkcast java/lang/Iterable
      // 472: ldc_w ","
      // 475: checkcast java/lang/CharSequence
      // 478: aconst_null
      // 479: aconst_null
      // 47a: bipush 0
      // 47b: aconst_null
      // 47c: aconst_null
      // 47d: sipush 9902
      // 480: ldc2_w 314154470763759522
      // 483: lload 3
      // 484: lxor
      // 485: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_08_9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: aconst_null
      // 48b: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.joinToString$default (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
      // 48e: goto 497
      // 491: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 494: athrow
      // 495: pop
      // 496: aconst_null
      // 497: lload 21
      // 499: bipush 2
      // 49a: anewarray 46
      // 49d: dup_x2
      // 49e: dup_x2
      // 49f: pop
      // 4a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a3: bipush 1
      // 4a4: swap
      // 4a5: aastore
      // 4a6: dup_x1
      // 4a7: swap
      // 4a8: bipush 0
      // 4a9: swap
      // 4aa: aastore
      // 4ab: invokestatic me/rerere/matrix/C__/C_08_9.m_6Q_181 ([Ljava/lang/Object;)Ljava/lang/String;
      // 4ae: aconst_null
      // 4af: bipush 2
      // 4b0: aconst_null
      // 4b1: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 4b4: aload 42
      // 4b6: ldc "\n"
      // 4b8: aconst_null
      // 4b9: bipush 2
      // 4ba: aconst_null
      // 4bb: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 4be: nop
      // 4bf: nop
      // 4c0: iload 41
      // 4c2: ifne 3c7
      // 4c5: nop
      // 4c6: aload 42
      // 4c8: sipush 16601
      // 4cb: ldc2_w 8875156290672418988
      // 4ce: lload 3
      // 4cf: lxor
      // 4d0: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: aconst_null
      // 4d6: bipush 2
      // 4d7: aconst_null
      // 4d8: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 4db: invokestatic org/bukkit/Bukkit.getPluginManager ()Lorg/bukkit/plugin/PluginManager;
      // 4de: invokeinterface org/bukkit/plugin/PluginManager.getPlugins ()[Lorg/bukkit/plugin/Plugin; 1
      // 4e3: astore 43
      // 4e5: bipush 0
      // 4e6: istore 44
      // 4e8: bipush 0
      // 4e9: istore 45
      // 4eb: aload 43
      // 4ed: arraylength
      // 4ee: istore 46
      // 4f0: iload 45
      // 4f2: iload 46
      // 4f4: if_icmpge 561
      // 4f7: aload 43
      // 4f9: iload 45
      // 4fb: aaload
      // 4fc: astore 47
      // 4fe: aload 47
      // 500: astore 48
      // 502: bipush 0
      // 503: istore 49
      // 505: aload 42
      // 507: aload 48
      // 509: invokeinterface org/bukkit/plugin/Plugin.getName ()Ljava/lang/String; 1
      // 50e: lload 33
      // 510: dup2_x1
      // 511: pop2
      // 512: aload 48
      // 514: invokeinterface org/bukkit/plugin/Plugin.getDescription ()Lorg/bukkit/plugin/PluginDescriptionFile; 1
      // 519: invokevirtual org/bukkit/plugin/PluginDescriptionFile.getVersion ()Ljava/lang/String;
      // 51c: aload 48
      // 51e: invokeinterface org/bukkit/plugin/Plugin.isEnabled ()Z 1
      // 523: bipush 4
      // 524: anewarray 46
      // 527: dup_x1
      // 528: swap
      // 529: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 52c: bipush 3
      // 52d: swap
      // 52e: aastore
      // 52f: dup_x1
      // 530: swap
      // 531: bipush 2
      // 532: swap
      // 533: aastore
      // 534: dup_x1
      // 535: swap
      // 536: bipush 1
      // 537: swap
      // 538: aastore
      // 539: dup_x2
      // 53a: dup_x2
      // 53b: pop
      // 53c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53f: bipush 0
      // 540: swap
      // 541: aastore
      // 542: invokestatic me/rerere/matrix/C__/C_08_9.m_6f_172 ([Ljava/lang/Object;)Ljava/lang/String;
      // 545: aconst_null
      // 546: bipush 2
      // 547: aconst_null
      // 548: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 54b: nop
      // 54c: nop
      // 54d: iinc 45 1
      // 550: iload 41
      // 552: ifeq 577
      // 555: iload 41
      // 557: ifne 4f0
      // 55a: goto 561
      // 55d: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 560: athrow
      // 561: nop
      // 562: aload 42
      // 564: sipush 15164
      // 567: ldc2_w 169226073468771137
      // 56a: lload 3
      // 56b: lxor
      // 56c: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 571: aconst_null
      // 572: bipush 2
      // 573: aconst_null
      // 574: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 577: invokestatic org/bukkit/Bukkit.getWorlds ()Ljava/util/List;
      // 57a: checkcast java/lang/Iterable
      // 57d: astore 43
      // 57f: bipush 0
      // 580: istore 44
      // 582: aload 43
      // 584: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 589: astore 45
      // 58b: aload 45
      // 58d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 592: ifeq 5f0
      // 595: aload 45
      // 597: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 59c: astore 46
      // 59e: aload 46
      // 5a0: checkcast org/bukkit/World
      // 5a3: astore 47
      // 5a5: bipush 0
      // 5a6: istore 48
      // 5a8: aload 42
      // 5aa: aload 47
      // 5ac: invokeinterface org/bukkit/World.getName ()Ljava/lang/String; 1
      // 5b1: aload 47
      // 5b3: invokeinterface org/bukkit/World.getEnvironment ()Lorg/bukkit/World$Environment; 1
      // 5b8: invokevirtual org/bukkit/World$Environment.name ()Ljava/lang/String;
      // 5bb: lload 37
      // 5bd: bipush 3
      // 5be: anewarray 46
      // 5c1: dup_x2
      // 5c2: dup_x2
      // 5c3: pop
      // 5c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c7: bipush 2
      // 5c8: swap
      // 5c9: aastore
      // 5ca: dup_x1
      // 5cb: swap
      // 5cc: bipush 1
      // 5cd: swap
      // 5ce: aastore
      // 5cf: dup_x1
      // 5d0: swap
      // 5d1: bipush 0
      // 5d2: swap
      // 5d3: aastore
      // 5d4: invokestatic me/rerere/matrix/C__/C_08_9.m_6C_162 ([Ljava/lang/Object;)Ljava/lang/String;
      // 5d7: aconst_null
      // 5d8: bipush 2
      // 5d9: aconst_null
      // 5da: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 5dd: nop
      // 5de: nop
      // 5df: iload 41
      // 5e1: ifeq 611
      // 5e4: iload 41
      // 5e6: ifne 58b
      // 5e9: goto 5f0
      // 5ec: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5ef: athrow
      // 5f0: nop
      // 5f1: aload 42
      // 5f3: sipush 3835
      // 5f6: ldc2_w 7869759596872609445
      // 5f9: lload 3
      // 5fa: lxor
      // 5fb: invokedynamic n (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_08_9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 600: aconst_null
      // 601: bipush 2
      // 602: aconst_null
      // 603: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 606: invokestatic org/bukkit/Bukkit.getOnlinePlayers ()Ljava/util/Collection;
      // 609: checkcast java/lang/Iterable
      // 60c: astore 43
      // 60e: bipush 0
      // 60f: istore 44
      // 611: aload 43
      // 613: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 618: astore 45
      // 61a: aload 45
      // 61c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 621: ifeq 72e
      // 624: aload 45
      // 626: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 62b: astore 46
      // 62d: aload 46
      // 62f: checkcast org/bukkit/entity/Player
      // 632: astore 47
      // 634: bipush 0
      // 635: istore 48
      // 637: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 63a: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 63d: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 640: aload 47
      // 642: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 647: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 64a: astore 49
      // 64c: iload 41
      // 64e: ifeq 753
      // 651: iload 41
      // 653: ifeq 678
      // 656: goto 65d
      // 659: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 65c: athrow
      // 65d: aload 49
      // 65f: dup
      // 660: ifnull 677
      // 663: goto 66a
      // 666: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 669: athrow
      // 66a: invokevirtual me/rerere/matrix/_/mk.m_x_R1 ()Z
      // 66d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 670: goto 679
      // 673: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 676: athrow
      // 677: pop
      // 678: aconst_null
      // 679: aload 49
      // 67b: dup
      // 67c: ifnull 68c
      // 67f: invokevirtual me/rerere/matrix/_/mk.m_h_R9 ()I
      // 682: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 685: goto 68e
      // 688: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 68b: athrow
      // 68c: pop
      // 68d: aconst_null
      // 68e: aload 49
      // 690: dup
      // 691: ifnull 6b1
      // 694: invokevirtual me/rerere/matrix/_/mk.m_h_R17 ()Lme/rerere/matrix/_/n;
      // 697: dup
      // 698: ifnull 6b1
      // 69b: goto 6a2
      // 69e: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6a1: athrow
      // 6a2: invokevirtual me/rerere/matrix/_/n.h ()Ljava/lang/String;
      // 6a5: iload 41
      // 6a7: ifne 6ba
      // 6aa: goto 6b1
      // 6ad: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6b0: athrow
      // 6b1: pop
      // 6b2: aconst_null
      // 6b3: goto 6ba
      // 6b6: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6b9: athrow
      // 6ba: aload 49
      // 6bc: dup
      // 6bd: ifnull 6cd
      // 6c0: invokevirtual me/rerere/matrix/_/mk.m_h_R12 ()Z
      // 6c3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6c6: goto 6cf
      // 6c9: invokestatic me/rerere/matrix/C__/C_08_9.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6cc: athrow
      // 6cd: pop
      // 6ce: aconst_null
      // 6cf: bipush 4
      // 6d0: anewarray 46
      // 6d3: dup_x1
      // 6d4: swap
      // 6d5: bipush 3
      // 6d6: swap
      // 6d7: aastore
      // 6d8: dup_x1
      // 6d9: swap
      // 6da: bipush 2
      // 6db: swap
      // 6dc: aastore
      // 6dd: dup_x1
      // 6de: swap
      // 6df: bipush 1
      // 6e0: swap
      // 6e1: aastore
      // 6e2: dup_x1
      // 6e3: swap
      // 6e4: bipush 0
      // 6e5: swap
      // 6e6: aastore
      // 6e7: invokestatic me/rerere/matrix/C__/C_08_9.m_4_170 ([Ljava/lang/Object;)Ljava/lang/String;
      // 6ea: astore 50
      // 6ec: aload 42
      // 6ee: aload 47
      // 6f0: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 6f5: aload 47
      // 6f7: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 6fc: lload 31
      // 6fe: dup2_x1
      // 6ff: pop2
      // 700: aload 50
      // 702: bipush 4
      // 703: anewarray 46
      // 706: dup_x1
      // 707: swap
      // 708: bipush 3
      // 709: swap
      // 70a: aastore
      // 70b: dup_x1
      // 70c: swap
      // 70d: bipush 2
      // 70e: swap
      // 70f: aastore
      // 710: dup_x2
      // 711: dup_x2
      // 712: pop
      // 713: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 716: bipush 1
      // 717: swap
      // 718: aastore
      // 719: dup_x1
      // 71a: swap
      // 71b: bipush 0
      // 71c: swap
      // 71d: aastore
      // 71e: invokestatic me/rerere/matrix/C__/C_08_9.m_7_176 ([Ljava/lang/Object;)Ljava/lang/String;
      // 721: aconst_null
      // 722: bipush 2
      // 723: aconst_null
      // 724: invokestatic me/rerere/matrix/thirdparty/kotlin/io/FilesKt.appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
      // 727: nop
      // 728: nop
      // 729: iload 41
      // 72b: ifne 61a
      // 72e: nop
      // 72f: aload 1
      // 730: aload 42
      // 732: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 735: lload 39
      // 737: dup2_x1
      // 738: pop2
      // 739: bipush 2
      // 73a: anewarray 46
      // 73d: dup_x1
      // 73e: swap
      // 73f: bipush 1
      // 740: swap
      // 741: aastore
      // 742: dup_x2
      // 743: dup_x2
      // 744: pop
      // 745: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 748: bipush 0
      // 749: swap
      // 74a: aastore
      // 74b: invokestatic me/rerere/matrix/C__/C_08_9.m_6n_166 ([Ljava/lang/Object;)Ljava/lang/String;
      // 74e: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 753: return
      // try (80 -> 85): 86 me/rerere/matrix/_/ls
      // try (83 -> 89): 90 me/rerere/matrix/_/ls
      // try (109 -> 114): 115 me/rerere/matrix/_/ls
      // try (113 -> 120): 121 me/rerere/matrix/_/ls
      // try (542 -> 583): 584 me/rerere/matrix/_/ls
      // try (577 -> 588): 589 me/rerere/matrix/_/ls
      // try (586 -> 593): 593 me/rerere/matrix/_/ls
      // try (597 -> 601): 602 me/rerere/matrix/_/ls
      // try (598 -> 610): 611 me/rerere/matrix/_/ls
      // try (604 -> 629): 629 me/rerere/matrix/_/ls
      // try (695 -> 743): 744 me/rerere/matrix/_/ls
      // try (776 -> 813): 814 me/rerere/matrix/_/ls
      // try (853 -> 857): 858 me/rerere/matrix/_/ls
      // try (855 -> 863): 864 me/rerere/matrix/_/ls
      // try (860 -> 869): 869 me/rerere/matrix/_/ls
      // try (873 -> 879): 879 me/rerere/matrix/_/ls
      // try (883 -> 889): 890 me/rerere/matrix/_/ls
      // try (886 -> 895): 896 me/rerere/matrix/_/ls
      // try (892 -> 900): 901 me/rerere/matrix/_/ls
      // try (903 -> 909): 909 me/rerere/matrix/_/ls
   }

   @Nullable
   public List m_6_177(Object[] var1) {
      return this.fd_9_46;
   }

   static {
      long var11 = a ^ 112174465245553L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[40];
      int var18 = 0;
      String var17 = "\u0088\u0013GÉâ\u0003-=Ã¨c¥Øx&Ø\u0010\u00ad\u008b A2\u0090<\u009c0ý\u0004\t\u0080ðA«\u0010§Ý\u00adP\u001f\u0096\u0092ÌåÅÁÄ\f\u009aÉ\u0018\u0010`Ü6Q0ðtRÄ\u000brmJ3â\u0091\u0010J\bò¾O\u0005 5/|EÂà\u0093\u0002z [)-\u0003\u001d\u0011¦çïV\f>¬\u0015¶\u0092\u0099Øàrõ¿Ó©5\u009dÉ¢I\u0007=x\u0018Ew\u001b/·÷/Á:Os%ÀT9\u0084ºå$ê\u0001\u009f8W\u0010l\u0093´í\u0000~EðÀ\u008fI\u000eÇ\u0081\u001a\u009b ù\u0017¼\u0014y-6\u0013\u001bÌ½ÿ\u008dø\u0094OÄ³æ;\u00869ß\u001c\u0010-\u008dlÍh\r\u009e\u0018Ý\u0088à½óæ\u0081¡\u009dªxà\u009b|×¬\u0012T\u0089\u0015`¶lâ8\u0017T!\u0087¹\u008csö\u008c\u0004^Ù\u009c°m7\u009b Ç\u0006æ©µ\n÷o¶\u000fÝ\u000e=\u0001Rª:ñ.·Ý\u0018{eS¨\u0085ÛK[\r\u0087\u008c\u0006µÇ0\u008c(\nÙ.ç÷\u0086U)5\u0093£Qísï2\u0019®\u0092?<\u0006\r\u000b\ba\u000eÇBIãÜ¿Í7Í\u0019\u008cá`8\u001elÄ\u0097\u001cR¦J\u00adf\u0001!P°B¾\u000eYKóöÀV\u0019¨âg\u0013¦tàlG\u008a\u0084\u0097\u0082\u008c¬ø<O»=\u0097Cs$\u00ad\u00894®\u0007ñ·\u0093 ÁÈ\u009f\u000fÎý;B\u0006.Þ\u0091ÂO\u0002}\u0089ÿá\u0085²Òßp\u0010\u000feè1ä!I +\"õ\u0012\u000bF\u0017!(\u0087\tÎä¶Q\u008c%\u0080\u009dA°Ææ\u0019\u009a=/\u0016ð¾§9(G]Þþ@hPh`\u008bm©H\u0093Ñ^.f±C-IÌ/¥\u0015ÿÔ8Ø ¤Ò\u0012\u001d8qçG,(Àë\u0098ðVç|-`ºs£ï{\u0003\u0011öZ¥Î\u009aáÝü j\u0005ÉËh\u00823ñpîÿ·DØS(¸Ãk\u009aÍn\"ô.I·¼©\u008d±2\\H\u000b\u0005¹Ã\u0004\u0092ÁèØï+S\u0085p÷°N)\u008eÇd¾\u0010Ú\": ¯\u008cIì·£\u0018j¶æ§¯(Õs$üg\u000f\u008fX¬\u00109\u001c\u0011ß\u0005xI\u0086P}¢Ó»[0\u009e'y\u0014\u009f\u0094Â³²?á\u009b\u001cØ$\u0010Ã\u0001n\u0013ýc\"\"yG<\u0018¥\u0013£)\u0010ä1\u000f\u0018\u0005\u0001Ó|T¼\u008e¥\u0089$'9 \b·\u0090å\u008a¥»\u0010\u001cÙµz4\u0088\u0006640ÌÚ\u0012\u008f6Æ«êLn·\u001eï¨(ÏÀù\u008e+ë+7`ÒL'\u0095®\u0007â,áv¯1\u0018\u000e\u008fµ®\u0005\u008eõ\u008b\u0083\u00ad?\u001a³\u0091ã·Áý\u0010\b\u007f8I0'\u0094ì\u008d\u007fªÊh\u0016yð(S\u0090A£\u0086b©YÇ+Ös±%mÛÒ\nq¹I¦If\"Â_Í¢Ô`\u000f¦©\u0015\u0082ÓJ\u009c0\u0010UÂÒ?\u0082£õ\u000eDÈ\u0007C\u0087¨³û\u0018\nÁ>\u009eó\u00189<Æ(¨ùÜ\u001a´Q\u0001\u0084I¾j\u0012\u008a¤\u0010I~V\u0095\"\u0012ûÏ¦xFm\\\u0012\u001b\u0093 <z\\\u0092Çn\t\u0018ëF\u008foq6\u0014O¨2{Ó¸C\u009fÇ\u009c¯ë\u008e_Å{n\u0010G\u0015\u0094ù«°ä»ÜX\u009c\u008c¦t*%\u0010dY9»êE+ø/\u0081ÖÜÞ&\u0001BHÏá[\u000f\u0012³&Ï§\u0094£ À\u0089Ôs\u0019#Ê#á*`NfUþ5:È\u00adË\u0005tøaL\u001cß\u0080hÌ8ÉHÔî}\u001d§?\u0006l\tN\u009e\u008a\u008eí5Íçoî°ZgÀA\u0094\u0080q\u0010Íµ\u000eíR\u0012\u0003,\u000bïÁç\u001fÞR\b(\u0080\fs\nM²\u0019\u0084Ûf\u0088OUý\u0012Óq\nZë\u0018\u0081\u0094èX\u0085\u0015¢\u0016z.\u0090>ØÈÌë\u0082\u009fÆ(¯Ë\u009fµòA\u0099Q X_3®¹\u0097\\Û§\u001d\u008d\u000eé\u001aÝ\u0014.\u0089DõÄd1\u001e1æÎ¥¦ÔG\u0010ZOFæd@1ÌTÂu)Å¦\u0099J\u0018\u0013÷\u001c³8¢\u0003=_\u001a\t\n9\u00999ìÍ\u0089\u0084S\u0090\u0000ºÓ";
      int var19 = "\u0088\u0013GÉâ\u0003-=Ã¨c¥Øx&Ø\u0010\u00ad\u008b A2\u0090<\u009c0ý\u0004\t\u0080ðA«\u0010§Ý\u00adP\u001f\u0096\u0092ÌåÅÁÄ\f\u009aÉ\u0018\u0010`Ü6Q0ðtRÄ\u000brmJ3â\u0091\u0010J\bò¾O\u0005 5/|EÂà\u0093\u0002z [)-\u0003\u001d\u0011¦çïV\f>¬\u0015¶\u0092\u0099Øàrõ¿Ó©5\u009dÉ¢I\u0007=x\u0018Ew\u001b/·÷/Á:Os%ÀT9\u0084ºå$ê\u0001\u009f8W\u0010l\u0093´í\u0000~EðÀ\u008fI\u000eÇ\u0081\u001a\u009b ù\u0017¼\u0014y-6\u0013\u001bÌ½ÿ\u008dø\u0094OÄ³æ;\u00869ß\u001c\u0010-\u008dlÍh\r\u009e\u0018Ý\u0088à½óæ\u0081¡\u009dªxà\u009b|×¬\u0012T\u0089\u0015`¶lâ8\u0017T!\u0087¹\u008csö\u008c\u0004^Ù\u009c°m7\u009b Ç\u0006æ©µ\n÷o¶\u000fÝ\u000e=\u0001Rª:ñ.·Ý\u0018{eS¨\u0085ÛK[\r\u0087\u008c\u0006µÇ0\u008c(\nÙ.ç÷\u0086U)5\u0093£Qísï2\u0019®\u0092?<\u0006\r\u000b\ba\u000eÇBIãÜ¿Í7Í\u0019\u008cá`8\u001elÄ\u0097\u001cR¦J\u00adf\u0001!P°B¾\u000eYKóöÀV\u0019¨âg\u0013¦tàlG\u008a\u0084\u0097\u0082\u008c¬ø<O»=\u0097Cs$\u00ad\u00894®\u0007ñ·\u0093 ÁÈ\u009f\u000fÎý;B\u0006.Þ\u0091ÂO\u0002}\u0089ÿá\u0085²Òßp\u0010\u000feè1ä!I +\"õ\u0012\u000bF\u0017!(\u0087\tÎä¶Q\u008c%\u0080\u009dA°Ææ\u0019\u009a=/\u0016ð¾§9(G]Þþ@hPh`\u008bm©H\u0093Ñ^.f±C-IÌ/¥\u0015ÿÔ8Ø ¤Ò\u0012\u001d8qçG,(Àë\u0098ðVç|-`ºs£ï{\u0003\u0011öZ¥Î\u009aáÝü j\u0005ÉËh\u00823ñpîÿ·DØS(¸Ãk\u009aÍn\"ô.I·¼©\u008d±2\\H\u000b\u0005¹Ã\u0004\u0092ÁèØï+S\u0085p÷°N)\u008eÇd¾\u0010Ú\": ¯\u008cIì·£\u0018j¶æ§¯(Õs$üg\u000f\u008fX¬\u00109\u001c\u0011ß\u0005xI\u0086P}¢Ó»[0\u009e'y\u0014\u009f\u0094Â³²?á\u009b\u001cØ$\u0010Ã\u0001n\u0013ýc\"\"yG<\u0018¥\u0013£)\u0010ä1\u000f\u0018\u0005\u0001Ó|T¼\u008e¥\u0089$'9 \b·\u0090å\u008a¥»\u0010\u001cÙµz4\u0088\u0006640ÌÚ\u0012\u008f6Æ«êLn·\u001eï¨(ÏÀù\u008e+ë+7`ÒL'\u0095®\u0007â,áv¯1\u0018\u000e\u008fµ®\u0005\u008eõ\u008b\u0083\u00ad?\u001a³\u0091ã·Áý\u0010\b\u007f8I0'\u0094ì\u008d\u007fªÊh\u0016yð(S\u0090A£\u0086b©YÇ+Ös±%mÛÒ\nq¹I¦If\"Â_Í¢Ô`\u000f¦©\u0015\u0082ÓJ\u009c0\u0010UÂÒ?\u0082£õ\u000eDÈ\u0007C\u0087¨³û\u0018\nÁ>\u009eó\u00189<Æ(¨ùÜ\u001a´Q\u0001\u0084I¾j\u0012\u008a¤\u0010I~V\u0095\"\u0012ûÏ¦xFm\\\u0012\u001b\u0093 <z\\\u0092Çn\t\u0018ëF\u008foq6\u0014O¨2{Ó¸C\u009fÇ\u009c¯ë\u008e_Å{n\u0010G\u0015\u0094ù«°ä»ÜX\u009c\u008c¦t*%\u0010dY9»êE+ø/\u0081ÖÜÞ&\u0001BHÏá[\u000f\u0012³&Ï§\u0094£ À\u0089Ôs\u0019#Ê#á*`NfUþ5:È\u00adË\u0005tøaL\u001cß\u0080hÌ8ÉHÔî}\u001d§?\u0006l\tN\u009e\u008a\u008eí5Íçoî°ZgÀA\u0094\u0080q\u0010Íµ\u000eíR\u0012\u0003,\u000bïÁç\u001fÞR\b(\u0080\fs\nM²\u0019\u0084Ûf\u0088OUý\u0012Óq\nZë\u0018\u0081\u0094èX\u0085\u0015¢\u0016z.\u0090>ØÈÌë\u0082\u009fÆ(¯Ë\u009fµòA\u0099Q X_3®¹\u0097\\Û§\u001d\u008d\u000eé\u001aÝ\u0014.\u0089DõÄd1\u001e1æÎ¥¦ÔG\u0010ZOFæd@1ÌTÂu)Å¦\u0099J\u0018\u0013÷\u001c³8¢\u0003=_\u001a\t\n9\u00999ìÍ\u0089\u0084S\u0090\u0000ºÓ"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[40];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "4\u0017\u001fõ.¸òêß\u00adI´ÌI\u0088z\u001e\u0002\u008d\u001e&a\\&";
                     int var5 = "4\u0017\u001fõ.¸òêß\u00adI´ÌI\u0088z\u001e\u0002\u008d\u001e&a\\&".length();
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "¶ÑÄ\u0007\u001a\u0005¨0é\">@2Kí\u0090¸nûx\u0096Gh\u00ad\u0083Kø\u0097\u0091;Ãï(ÙS3\u0098\u001b ;\u0005Qå\u009d«ÑTé\u009aA'\u0092äê3Q=Ö\u000eF\u008bù\u009dúj*\u001c<ëÛë\fï";
                  var19 = "¶ÑÄ\u0007\u001a\u0005¨0é\">@2Kí\u0090¸nûx\u0096Gh\u00ad\u0083Kø\u0097\u0091;Ãï(ÙS3\u0098\u001b ;\u0005Qå\u009d«ÑTé\u009aA'\u0092äê3Q=Ö\u000eF\u008bù\u009dúj*\u001c<ëÛë\fï"
                     .length();
                  var16 = ' ';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2563;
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
            throw new RuntimeException("me/rerere/matrix/_/08", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/08" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2934;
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
            throw new RuntimeException("me/rerere/matrix/_/08", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/08" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
