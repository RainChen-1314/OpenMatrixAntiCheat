package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.util.NumberConversions;
import org.bukkit.util.Vector;

public class ta {
   private static final Vector[] fd_2_1698;
   private static final double fd_6_1699 = 0.45;
   private static Matrix[] fd_0_1700;
   private static final long a = aq.a(-4134737757281290499L, 8982309800146556496L, MethodHandles.lookup().lookupClass()).a(179031248291947L);

   public static boolean z(@NotNull Location param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/ta.a J
      // 003: ldc2_w 90577979402857
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 111363069199439
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: aload 0
      // 011: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 014: astore 6
      // 016: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 019: aload 6
      // 01b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 01e: pop
      // 01f: istore 5
      // 021: new me/rerere/matrix/_/sb
      // 024: dup
      // 025: aload 0
      // 026: invokevirtual org/bukkit/Location.toVector ()Lorg/bukkit/util/Vector;
      // 029: ldc2_w 0.30000001192092896
      // 02c: ldc2_w 1.5
      // 02f: invokespecial me/rerere/matrix/_/sb.<init> (Lorg/bukkit/util/Vector;DD)V
      // 032: astore 7
      // 034: new me/rerere/matrix/_/sb
      // 037: dup
      // 038: aload 0
      // 039: invokevirtual org/bukkit/Location.toVector ()Lorg/bukkit/util/Vector;
      // 03c: new org/bukkit/util/Vector
      // 03f: dup
      // 040: bipush 0
      // 041: bipush -1
      // 042: bipush 0
      // 043: invokespecial org/bukkit/util/Vector.<init> (III)V
      // 046: invokevirtual org/bukkit/util/Vector.add (Lorg/bukkit/util/Vector;)Lorg/bukkit/util/Vector;
      // 049: ldc2_w 0.30000001192092896
      // 04c: ldc2_w 2.799999952316284
      // 04f: invokespecial me/rerere/matrix/_/sb.<init> (Lorg/bukkit/util/Vector;DD)V
      // 052: astore 8
      // 054: aload 8
      // 056: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 059: d2i
      // 05a: bipush 1
      // 05b: isub
      // 05c: istore 9
      // 05e: iload 9
      // 060: aload 8
      // 062: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 065: d2i
      // 066: bipush 1
      // 067: iadd
      // 068: if_icmpgt 27f
      // 06b: aload 8
      // 06d: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 070: d2i
      // 071: bipush 1
      // 072: isub
      // 073: iload 5
      // 075: ifne 280
      // 078: istore 10
      // 07a: iload 10
      // 07c: aload 8
      // 07e: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 081: d2i
      // 082: bipush 1
      // 083: iadd
      // 084: if_icmpgt 277
      // 087: aload 8
      // 089: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 08c: d2i
      // 08d: bipush 1
      // 08e: isub
      // 08f: iload 5
      // 091: ifne 060
      // 094: istore 11
      // 096: iload 11
      // 098: aload 8
      // 09a: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 09d: d2i
      // 09e: bipush 1
      // 09f: iadd
      // 0a0: if_icmpgt 26f
      // 0a3: aload 6
      // 0a5: iload 9
      // 0a7: iload 10
      // 0a9: iload 11
      // 0ab: invokestatic me/rerere/matrix/_/rb.h (Lorg/bukkit/World;III)Lorg/bukkit/block/Block;
      // 0ae: astore 12
      // 0b0: aload 12
      // 0b2: iload 5
      // 0b4: ifne 0d7
      // 0b7: bipush 1
      // 0b8: anewarray 4
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: bipush 0
      // 0be: swap
      // 0bf: aastore
      // 0c0: invokestatic me/rerere/matrix/_/ja.m_9_2879 ([Ljava/lang/Object;)Z
      // 0c3: iload 5
      // 0c5: ifne 07c
      // 0c8: goto 0cf
      // 0cb: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ce: athrow
      // 0cf: ifeq 0d5
      // 0d2: goto 267
      // 0d5: aload 12
      // 0d7: lload 3
      // 0d8: getstatic me/rerere/matrix/_/fb.angle Lme/rerere/matrix/_/fb;
      // 0db: invokestatic me/rerere/matrix/_/jb.m_6_2899 (Lorg/bukkit/block/Block;JLme/rerere/matrix/_/fb;)[Lme/rerere/matrix/_/sb;
      // 0de: astore 13
      // 0e0: aload 13
      // 0e2: arraylength
      // 0e3: istore 14
      // 0e5: bipush 0
      // 0e6: istore 15
      // 0e8: iload 15
      // 0ea: iload 14
      // 0ec: if_icmpge 267
      // 0ef: aload 13
      // 0f1: iload 15
      // 0f3: aaload
      // 0f4: astore 16
      // 0f6: aload 16
      // 0f8: aload 7
      // 0fa: invokevirtual me/rerere/matrix/_/sb.h (Lme/rerere/matrix/_/sb;)Z
      // 0fd: iload 5
      // 0ff: ifne 098
      // 102: iload 5
      // 104: ifne 11b
      // 107: ifeq 114
      // 10a: goto 111
      // 10d: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 110: athrow
      // 111: goto 25f
      // 114: aload 16
      // 116: aload 8
      // 118: invokevirtual me/rerere/matrix/_/sb.h (Lme/rerere/matrix/_/sb;)Z
      // 11b: iload 5
      // 11d: ifne 138
      // 120: ifne 12d
      // 123: goto 12a
      // 126: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 129: athrow
      // 12a: goto 25f
      // 12d: aload 16
      // 12f: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 132: aload 7
      // 134: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 137: dcmpg
      // 138: iload 5
      // 13a: ifne 15d
      // 13d: ifgt 25f
      // 140: goto 147
      // 143: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 146: athrow
      // 147: aload 16
      // 149: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 14c: aload 7
      // 14e: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 151: ldc2_w 0.001
      // 154: dsub
      // 155: dcmpl
      // 156: goto 15d
      // 159: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 15c: athrow
      // 15d: iflt 25f
      // 160: aload 12
      // 162: getstatic org/bukkit/block/BlockFace.UP Lorg/bukkit/block/BlockFace;
      // 165: invokeinterface org/bukkit/block/Block.getRelative (Lorg/bukkit/block/BlockFace;)Lorg/bukkit/block/Block; 2
      // 16a: lload 3
      // 16b: getstatic me/rerere/matrix/_/fb.angle Lme/rerere/matrix/_/fb;
      // 16e: invokestatic me/rerere/matrix/_/jb.m_6_2899 (Lorg/bukkit/block/Block;JLme/rerere/matrix/_/fb;)[Lme/rerere/matrix/_/sb;
      // 171: astore 17
      // 173: aload 17
      // 175: arraylength
      // 176: iload 5
      // 178: ifne 25e
      // 17b: ifeq 25d
      // 17e: goto 185
      // 181: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 184: athrow
      // 185: aload 7
      // 187: aload 17
      // 189: invokevirtual me/rerere/matrix/_/sb.h ([Lme/rerere/matrix/_/sb;)Z
      // 18c: iload 5
      // 18e: ifne 25e
      // 191: goto 198
      // 194: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 197: athrow
      // 198: ifne 25d
      // 19b: goto 1a2
      // 19e: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a1: athrow
      // 1a2: aload 17
      // 1a4: arraylength
      // 1a5: bipush 1
      // 1a6: iload 5
      // 1a8: ifne 20d
      // 1ab: goto 1b2
      // 1ae: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1b1: athrow
      // 1b2: if_icmpne 202
      // 1b5: goto 1bc
      // 1b8: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1bb: athrow
      // 1bc: aload 17
      // 1be: bipush 0
      // 1bf: aaload
      // 1c0: invokevirtual me/rerere/matrix/_/sb.n ()D
      // 1c3: aload 16
      // 1c5: invokevirtual me/rerere/matrix/_/sb.n ()D
      // 1c8: dcmpg
      // 1c9: iload 5
      // 1cb: ifne 25e
      // 1ce: goto 1d5
      // 1d1: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d4: athrow
      // 1d5: iflt 25d
      // 1d8: goto 1df
      // 1db: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1de: athrow
      // 1df: aload 17
      // 1e1: bipush 0
      // 1e2: aaload
      // 1e3: invokevirtual me/rerere/matrix/_/sb.w ()D
      // 1e6: aload 16
      // 1e8: invokevirtual me/rerere/matrix/_/sb.w ()D
      // 1eb: dcmpg
      // 1ec: iload 5
      // 1ee: ifne 25e
      // 1f1: goto 1f8
      // 1f4: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f7: athrow
      // 1f8: iflt 25d
      // 1fb: goto 202
      // 1fe: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 201: athrow
      // 202: aload 17
      // 204: arraylength
      // 205: bipush 1
      // 206: goto 20d
      // 209: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 20c: athrow
      // 20d: iload 5
      // 20f: ifne 25a
      // 212: if_icmpne 243
      // 215: goto 21c
      // 218: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 21b: athrow
      // 21c: aload 17
      // 21e: bipush 0
      // 21f: aaload
      // 220: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 223: aload 16
      // 225: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 228: dsub
      // 229: ldc2_w 1.5
      // 22c: dcmpl
      // 22d: iload 5
      // 22f: ifne 25e
      // 232: goto 239
      // 235: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 238: athrow
      // 239: ifge 25d
      // 23c: goto 243
      // 23f: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 242: athrow
      // 243: aload 17
      // 245: arraylength
      // 246: iload 5
      // 248: ifne 25e
      // 24b: goto 252
      // 24e: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 251: athrow
      // 252: bipush 1
      // 253: goto 25a
      // 256: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 259: athrow
      // 25a: if_icmple 25f
      // 25d: bipush 1
      // 25e: ireturn
      // 25f: iinc 15 1
      // 262: iload 5
      // 264: ifeq 0e8
      // 267: iinc 11 1
      // 26a: iload 5
      // 26c: ifeq 096
      // 26f: iinc 10 1
      // 272: iload 5
      // 274: ifeq 07a
      // 277: iinc 9 1
      // 27a: iload 5
      // 27c: ifeq 05e
      // 27f: bipush 0
      // 280: ireturn
      // try (90 -> 103): 104 me/rerere/matrix/_/ls
      // try (130 -> 133): 134 me/rerere/matrix/_/ls
      // try (140 -> 143): 144 me/rerere/matrix/_/ls
      // try (152 -> 155): 156 me/rerere/matrix/_/ls
      // try (154 -> 165): 166 me/rerere/matrix/_/ls
      // try (176 -> 181): 182 me/rerere/matrix/_/ls
      // try (180 -> 189): 190 me/rerere/matrix/_/ls
      // try (184 -> 193): 194 me/rerere/matrix/_/ls
      // try (192 -> 201): 202 me/rerere/matrix/_/ls
      // try (196 -> 205): 206 me/rerere/matrix/_/ls
      // try (204 -> 217): 218 me/rerere/matrix/_/ls
      // try (208 -> 221): 222 me/rerere/matrix/_/ls
      // try (220 -> 233): 234 me/rerere/matrix/_/ls
      // try (224 -> 237): 238 me/rerere/matrix/_/ls
      // try (236 -> 243): 244 me/rerere/matrix/_/ls
      // try (246 -> 249): 250 me/rerere/matrix/_/ls
      // try (248 -> 263): 264 me/rerere/matrix/_/ls
      // try (252 -> 267): 268 me/rerere/matrix/_/ls
      // try (266 -> 274): 275 me/rerere/matrix/_/ls
      // try (270 -> 278): 279 me/rerere/matrix/_/ls
   }

   public static boolean x(@NotNull Location param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ta.a J
      // 03: ldc2_w 6775342476571
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: invokevirtual org/bukkit/Location.getBlock ()Lorg/bukkit/block/Block;
      // 0c: astore 4
      // 0e: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 11: aload 4
      // 13: getstatic org/bukkit/block/BlockFace.DOWN Lorg/bukkit/block/BlockFace;
      // 16: invokeinterface org/bukkit/block/Block.getRelative (Lorg/bukkit/block/BlockFace;)Lorg/bukkit/block/Block; 2
      // 1b: astore 5
      // 1d: istore 3
      // 1e: aload 4
      // 20: invokeinterface org/bukkit/block/Block.getType ()Lorg/bukkit/Material; 1
      // 25: invokestatic me/rerere/matrix/_/ja.n (Lorg/bukkit/Material;)Z
      // 28: iload 3
      // 29: ifeq 56
      // 2c: ifeq 55
      // 2f: goto 36
      // 32: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 35: athrow
      // 36: aload 5
      // 38: invokeinterface org/bukkit/block/Block.getType ()Lorg/bukkit/Material; 1
      // 3d: invokestatic me/rerere/matrix/_/ja.n (Lorg/bukkit/Material;)Z
      // 40: iload 3
      // 41: ifeq 56
      // 44: goto 4b
      // 47: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4a: athrow
      // 4b: ifne 57
      // 4e: goto 55
      // 51: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 54: athrow
      // 55: bipush 1
      // 56: ireturn
      // 57: getstatic me/rerere/matrix/_/rb.fd_1_1652 [Lorg/bukkit/block/BlockFace;
      // 5a: astore 6
      // 5c: aload 6
      // 5e: arraylength
      // 5f: istore 7
      // 61: bipush 0
      // 62: istore 8
      // 64: iload 8
      // 66: iload 7
      // 68: if_icmpge ca
      // 6b: aload 6
      // 6d: iload 8
      // 6f: aaload
      // 70: astore 9
      // 72: aload 4
      // 74: aload 9
      // 76: invokeinterface org/bukkit/block/Block.getRelative (Lorg/bukkit/block/BlockFace;)Lorg/bukkit/block/Block; 2
      // 7b: invokeinterface org/bukkit/block/Block.getType ()Lorg/bukkit/Material; 1
      // 80: invokestatic me/rerere/matrix/_/ja.n (Lorg/bukkit/Material;)Z
      // 83: iload 3
      // 84: ifeq cb
      // 87: iload 3
      // 88: ifeq b3
      // 8b: goto 92
      // 8e: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 91: athrow
      // 92: ifne a2
      // 95: goto 9c
      // 98: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9b: athrow
      // 9c: bipush 1
      // 9d: ireturn
      // 9e: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a1: athrow
      // a2: aload 5
      // a4: aload 9
      // a6: invokeinterface org/bukkit/block/Block.getRelative (Lorg/bukkit/block/BlockFace;)Lorg/bukkit/block/Block; 2
      // ab: invokeinterface org/bukkit/block/Block.getType ()Lorg/bukkit/Material; 1
      // b0: invokestatic me/rerere/matrix/_/ja.n (Lorg/bukkit/Material;)Z
      // b3: iload 3
      // b4: ifeq c2
      // b7: ifne c3
      // ba: goto c1
      // bd: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // c0: athrow
      // c1: bipush 1
      // c2: ireturn
      // c3: iinc 8 1
      // c6: iload 3
      // c7: ifne 64
      // ca: bipush 0
      // cb: ireturn
      // try (13 -> 19): 20 me/rerere/matrix/_/ls
      // try (18 -> 27): 28 me/rerere/matrix/_/ls
      // try (22 -> 31): 32 me/rerere/matrix/_/ls
      // try (50 -> 59): 60 me/rerere/matrix/_/ls
      // try (57 -> 63): 64 me/rerere/matrix/_/ls
      // try (62 -> 68): 68 me/rerere/matrix/_/ls
      // try (75 -> 78): 79 me/rerere/matrix/_/ls
   }

   public static int m_6_3545(Object[] var0) {
      double var1 = (Double)var0[0];
      return NumberConversions.floor(var1);
   }

   @NotNull
   public static Block m_6_3546(@NotNull Location var0, @NotNull Vector var1) {
      return var0.getWorld()
         .getBlockAt(
            m_6_3545(new Object[]{var0.getX() + var1.getX()}),
            m_6_3545(new Object[]{var0.getY() + var1.getY()}),
            m_6_3545(new Object[]{var0.getZ() + var1.getZ()})
         );
   }

   public static boolean m_6_3547(long param0, @NotNull Location param2, @NotNull mk param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/ta.a J
      // 003: lload 0
      // 004: lxor
      // 005: lstore 0
      // 006: lload 0
      // 007: dup2
      // 008: ldc2_w 91078313956916
      // 00b: lxor
      // 00c: lstore 4
      // 00e: pop2
      // 00f: aload 2
      // 010: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 013: astore 7
      // 015: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 018: aload 7
      // 01a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 01d: pop
      // 01e: new me/rerere/matrix/_/sb
      // 021: dup
      // 022: aload 2
      // 023: invokevirtual org/bukkit/Location.toVector ()Lorg/bukkit/util/Vector;
      // 026: ldc2_w 0.30000001192092896
      // 029: ldc2_w 1.5
      // 02c: invokespecial me/rerere/matrix/_/sb.<init> (Lorg/bukkit/util/Vector;DD)V
      // 02f: astore 8
      // 031: istore 6
      // 033: new me/rerere/matrix/_/sb
      // 036: dup
      // 037: aload 2
      // 038: invokevirtual org/bukkit/Location.toVector ()Lorg/bukkit/util/Vector;
      // 03b: new org/bukkit/util/Vector
      // 03e: dup
      // 03f: bipush 0
      // 040: bipush -1
      // 041: bipush 0
      // 042: invokespecial org/bukkit/util/Vector.<init> (III)V
      // 045: invokevirtual org/bukkit/util/Vector.add (Lorg/bukkit/util/Vector;)Lorg/bukkit/util/Vector;
      // 048: ldc2_w 0.30000001192092896
      // 04b: ldc2_w 2.799999952316284
      // 04e: invokespecial me/rerere/matrix/_/sb.<init> (Lorg/bukkit/util/Vector;DD)V
      // 051: astore 9
      // 053: aload 9
      // 055: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 058: d2i
      // 059: bipush 1
      // 05a: isub
      // 05b: istore 10
      // 05d: iload 10
      // 05f: aload 9
      // 061: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 064: d2i
      // 065: bipush 1
      // 066: iadd
      // 067: if_icmpgt 2c1
      // 06a: aload 9
      // 06c: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 06f: d2i
      // 070: bipush 1
      // 071: isub
      // 072: iload 6
      // 074: ifne 2c2
      // 077: istore 11
      // 079: iload 11
      // 07b: aload 9
      // 07d: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 080: d2i
      // 081: bipush 1
      // 082: iadd
      // 083: if_icmpgt 2b3
      // 086: aload 9
      // 088: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 08b: d2i
      // 08c: bipush 1
      // 08d: isub
      // 08e: iload 6
      // 090: ifne 05f
      // 093: istore 12
      // 095: iload 12
      // 097: aload 9
      // 099: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 09c: d2i
      // 09d: bipush 1
      // 09e: iadd
      // 09f: if_icmpgt 2a5
      // 0a2: aload 7
      // 0a4: iload 10
      // 0a6: iload 11
      // 0a8: iload 12
      // 0aa: invokestatic me/rerere/matrix/_/rb.h (Lorg/bukkit/World;III)Lorg/bukkit/block/Block;
      // 0ad: astore 13
      // 0af: aload 13
      // 0b1: iload 6
      // 0b3: lload 0
      // 0b4: lconst_0
      // 0b5: lcmp
      // 0b6: ifle 0bd
      // 0b9: ifne 0e2
      // 0bc: bipush 1
      // 0bd: anewarray 4
      // 0c0: dup_x1
      // 0c1: swap
      // 0c2: bipush 0
      // 0c3: swap
      // 0c4: aastore
      // 0c5: invokestatic me/rerere/matrix/_/ja.m_9_2879 ([Ljava/lang/Object;)Z
      // 0c8: iload 6
      // 0ca: ifne 07b
      // 0cd: lload 0
      // 0ce: lconst_0
      // 0cf: lcmp
      // 0d0: iflt 08e
      // 0d3: goto 0da
      // 0d6: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d9: athrow
      // 0da: ifeq 0e0
      // 0dd: goto 297
      // 0e0: aload 13
      // 0e2: getstatic me/rerere/matrix/_/fb.angle Lme/rerere/matrix/_/fb;
      // 0e5: aload 3
      // 0e6: invokestatic me/rerere/matrix/_/jb.h (Lorg/bukkit/block/Block;Lme/rerere/matrix/_/fb;Lme/rerere/matrix/_/mk;)[Lme/rerere/matrix/_/sb;
      // 0e9: astore 14
      // 0eb: aload 14
      // 0ed: arraylength
      // 0ee: istore 15
      // 0f0: bipush 0
      // 0f1: istore 16
      // 0f3: iload 16
      // 0f5: iload 15
      // 0f7: if_icmpge 297
      // 0fa: aload 14
      // 0fc: iload 16
      // 0fe: aaload
      // 0ff: astore 17
      // 101: aload 17
      // 103: aload 8
      // 105: invokevirtual me/rerere/matrix/_/sb.h (Lme/rerere/matrix/_/sb;)Z
      // 108: iload 6
      // 10a: ifne 097
      // 10d: iload 6
      // 10f: lload 0
      // 110: lconst_0
      // 111: lcmp
      // 112: iflt 0f7
      // 115: lload 0
      // 116: lconst_0
      // 117: lcmp
      // 118: iflt 137
      // 11b: ifne 135
      // 11e: ifeq 12e
      // 121: goto 128
      // 124: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 127: athrow
      // 128: lload 0
      // 129: lconst_0
      // 12a: lcmp
      // 12b: ifge 28f
      // 12e: aload 17
      // 130: aload 9
      // 132: invokevirtual me/rerere/matrix/_/sb.h (Lme/rerere/matrix/_/sb;)Z
      // 135: iload 6
      // 137: lload 0
      // 138: lconst_0
      // 139: lcmp
      // 13a: ifle 15d
      // 13d: ifne 15b
      // 140: ifne 150
      // 143: goto 14a
      // 146: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 149: athrow
      // 14a: lload 0
      // 14b: lconst_0
      // 14c: lcmp
      // 14d: ifge 28f
      // 150: aload 17
      // 152: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 155: aload 8
      // 157: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 15a: dcmpg
      // 15b: iload 6
      // 15d: ifne 180
      // 160: ifgt 28f
      // 163: goto 16a
      // 166: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 169: athrow
      // 16a: aload 17
      // 16c: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 16f: aload 8
      // 171: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 174: ldc2_w 0.001
      // 177: dsub
      // 178: dcmpl
      // 179: goto 180
      // 17c: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 17f: athrow
      // 180: iflt 28f
      // 183: aload 13
      // 185: getstatic org/bukkit/block/BlockFace.UP Lorg/bukkit/block/BlockFace;
      // 188: invokeinterface org/bukkit/block/Block.getRelative (Lorg/bukkit/block/BlockFace;)Lorg/bukkit/block/Block; 2
      // 18d: lload 4
      // 18f: getstatic me/rerere/matrix/_/fb.angle Lme/rerere/matrix/_/fb;
      // 192: invokestatic me/rerere/matrix/_/jb.m_6_2899 (Lorg/bukkit/block/Block;JLme/rerere/matrix/_/fb;)[Lme/rerere/matrix/_/sb;
      // 195: astore 18
      // 197: aload 18
      // 199: arraylength
      // 19a: iload 6
      // 19c: ifne 28e
      // 19f: ifeq 28d
      // 1a2: goto 1a9
      // 1a5: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a8: athrow
      // 1a9: aload 8
      // 1ab: aload 18
      // 1ad: invokevirtual me/rerere/matrix/_/sb.h ([Lme/rerere/matrix/_/sb;)Z
      // 1b0: iload 6
      // 1b2: ifne 28e
      // 1b5: goto 1bc
      // 1b8: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1bb: athrow
      // 1bc: ifne 28d
      // 1bf: goto 1c6
      // 1c2: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1c5: athrow
      // 1c6: aload 18
      // 1c8: arraylength
      // 1c9: bipush 1
      // 1ca: iload 6
      // 1cc: lload 0
      // 1cd: lconst_0
      // 1ce: lcmp
      // 1cf: ifle 23f
      // 1d2: ifne 23d
      // 1d5: goto 1dc
      // 1d8: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1db: athrow
      // 1dc: lload 0
      // 1dd: lconst_0
      // 1de: lcmp
      // 1df: ifle 236
      // 1e2: if_icmpne 232
      // 1e5: goto 1ec
      // 1e8: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1eb: athrow
      // 1ec: aload 18
      // 1ee: bipush 0
      // 1ef: aaload
      // 1f0: invokevirtual me/rerere/matrix/_/sb.n ()D
      // 1f3: aload 17
      // 1f5: invokevirtual me/rerere/matrix/_/sb.n ()D
      // 1f8: dcmpg
      // 1f9: iload 6
      // 1fb: ifne 28e
      // 1fe: goto 205
      // 201: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 204: athrow
      // 205: iflt 28d
      // 208: goto 20f
      // 20b: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 20e: athrow
      // 20f: aload 18
      // 211: bipush 0
      // 212: aaload
      // 213: invokevirtual me/rerere/matrix/_/sb.w ()D
      // 216: aload 17
      // 218: invokevirtual me/rerere/matrix/_/sb.w ()D
      // 21b: dcmpg
      // 21c: iload 6
      // 21e: ifne 28e
      // 221: goto 228
      // 224: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 227: athrow
      // 228: iflt 28d
      // 22b: goto 232
      // 22e: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 231: athrow
      // 232: aload 18
      // 234: arraylength
      // 235: bipush 1
      // 236: goto 23d
      // 239: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23c: athrow
      // 23d: iload 6
      // 23f: ifne 28a
      // 242: if_icmpne 273
      // 245: goto 24c
      // 248: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 24b: athrow
      // 24c: aload 18
      // 24e: bipush 0
      // 24f: aaload
      // 250: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 253: aload 17
      // 255: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 258: dsub
      // 259: ldc2_w 1.5
      // 25c: dcmpl
      // 25d: iload 6
      // 25f: ifne 28e
      // 262: goto 269
      // 265: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 268: athrow
      // 269: ifge 28d
      // 26c: goto 273
      // 26f: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 272: athrow
      // 273: aload 18
      // 275: arraylength
      // 276: iload 6
      // 278: ifne 28e
      // 27b: goto 282
      // 27e: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 281: athrow
      // 282: bipush 1
      // 283: goto 28a
      // 286: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 289: athrow
      // 28a: if_icmple 28f
      // 28d: bipush 1
      // 28e: ireturn
      // 28f: iinc 16 1
      // 292: iload 6
      // 294: ifeq 0f3
      // 297: iinc 12 1
      // 29a: iload 6
      // 29c: lload 0
      // 29d: lconst_0
      // 29e: lcmp
      // 29f: iflt 097
      // 2a2: ifeq 095
      // 2a5: iinc 11 1
      // 2a8: iload 6
      // 2aa: lload 0
      // 2ab: lconst_0
      // 2ac: lcmp
      // 2ad: iflt 07b
      // 2b0: ifeq 079
      // 2b3: iinc 10 1
      // 2b6: iload 6
      // 2b8: lload 0
      // 2b9: lconst_0
      // 2ba: lcmp
      // 2bb: iflt 08e
      // 2be: ifeq 05d
      // 2c1: bipush 0
      // 2c2: ireturn
      // try (90 -> 107): 112 me/rerere/matrix/_/ls
      // try (138 -> 149): 150 me/rerere/matrix/_/ls
      // try (159 -> 166): 167 me/rerere/matrix/_/ls
      // try (178 -> 181): 182 me/rerere/matrix/_/ls
      // try (180 -> 191): 192 me/rerere/matrix/_/ls
      // try (202 -> 207): 208 me/rerere/matrix/_/ls
      // try (206 -> 215): 216 me/rerere/matrix/_/ls
      // try (210 -> 219): 220 me/rerere/matrix/_/ls
      // try (218 -> 231): 232 me/rerere/matrix/_/ls
      // try (222 -> 239): 240 me/rerere/matrix/_/ls
      // try (234 -> 251): 252 me/rerere/matrix/_/ls
      // try (242 -> 255): 256 me/rerere/matrix/_/ls
      // try (254 -> 267): 268 me/rerere/matrix/_/ls
      // try (258 -> 271): 272 me/rerere/matrix/_/ls
      // try (270 -> 277): 278 me/rerere/matrix/_/ls
      // try (280 -> 283): 284 me/rerere/matrix/_/ls
      // try (282 -> 297): 298 me/rerere/matrix/_/ls
      // try (286 -> 301): 302 me/rerere/matrix/_/ls
      // try (300 -> 308): 309 me/rerere/matrix/_/ls
      // try (304 -> 312): 313 me/rerere/matrix/_/ls
   }

   /** @deprecated */
   @NotNull
   public static List m_6_3548(@NotNull Location param0, long param1, byte param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: lload 1
      // 001: bipush 8
      // 003: lshl
      // 004: iload 3
      // 005: i2l
      // 006: bipush 56
      // 008: lshl
      // 009: bipush 56
      // 00b: lushr
      // 00c: lor
      // 00d: getstatic me/rerere/matrix/_/ta.a J
      // 010: lxor
      // 011: lstore 4
      // 013: new java/util/ArrayList
      // 016: dup
      // 017: invokespecial java/util/ArrayList.<init> ()V
      // 01a: astore 7
      // 01c: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 01f: aload 0
      // 020: invokevirtual org/bukkit/Location.getY ()D
      // 023: dstore 8
      // 025: istore 6
      // 027: aload 0
      // 028: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 02b: astore 10
      // 02d: dload 8
      // 02f: dconst_1
      // 030: drem
      // 031: dconst_0
      // 032: dcmpl
      // 033: ifne 08f
      // 036: aload 0
      // 037: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 03a: dconst_0
      // 03b: ldc2_w -1.0
      // 03e: dconst_0
      // 03f: invokevirtual org/bukkit/Location.add (DDD)Lorg/bukkit/Location;
      // 042: astore 11
      // 044: getstatic me/rerere/matrix/_/ta.fd_2_1698 [Lorg/bukkit/util/Vector;
      // 047: astore 12
      // 049: aload 12
      // 04b: arraylength
      // 04c: istore 13
      // 04e: bipush 0
      // 04f: istore 14
      // 051: iload 14
      // 053: iload 13
      // 055: if_icmpge 08a
      // 058: aload 12
      // 05a: iload 14
      // 05c: aaload
      // 05d: astore 15
      // 05f: aload 7
      // 061: iload 3
      // 062: iflt 1af
      // 065: aload 11
      // 067: aload 15
      // 069: invokestatic me/rerere/matrix/_/ta.m_6_3546 (Lorg/bukkit/Location;Lorg/bukkit/util/Vector;)Lorg/bukkit/block/Block;
      // 06c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 071: pop
      // 072: iinc 14 1
      // 075: iload 6
      // 077: ifne 1ad
      // 07a: iload 6
      // 07c: ifeq 051
      // 07f: iload 3
      // 080: iflt 075
      // 083: goto 08a
      // 086: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 089: athrow
      // 08a: iload 6
      // 08c: ifeq 1ad
      // 08f: aload 0
      // 090: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 093: astore 11
      // 095: aload 11
      // 097: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 09a: dconst_0
      // 09b: ldc2_w -1.0
      // 09e: dconst_0
      // 09f: invokevirtual org/bukkit/Location.add (DDD)Lorg/bukkit/Location;
      // 0a2: astore 12
      // 0a4: bipush 0
      // 0a5: istore 13
      // 0a7: aload 11
      // 0a9: invokevirtual org/bukkit/Location.getY ()D
      // 0ac: aload 11
      // 0ae: invokevirtual org/bukkit/Location.getBlockY ()I
      // 0b1: i2d
      // 0b2: dsub
      // 0b3: ldc2_w 0.5
      // 0b6: dcmpg
      // 0b7: iload 6
      // 0b9: ifne 0da
      // 0bc: ifgt 13e
      // 0bf: goto 0c6
      // 0c2: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c5: athrow
      // 0c6: aload 11
      // 0c8: invokevirtual org/bukkit/Location.getBlock ()Lorg/bukkit/block/Block;
      // 0cb: invokeinterface org/bukkit/block/Block.getType ()Lorg/bukkit/Material; 1
      // 0d0: invokestatic me/rerere/matrix/_/ja.n (Lorg/bukkit/Material;)Z
      // 0d3: goto 0da
      // 0d6: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d9: athrow
      // 0da: ifeq 13e
      // 0dd: getstatic me/rerere/matrix/_/ta.fd_2_1698 [Lorg/bukkit/util/Vector;
      // 0e0: astore 14
      // 0e2: aload 14
      // 0e4: arraylength
      // 0e5: istore 15
      // 0e7: bipush 0
      // 0e8: istore 16
      // 0ea: iload 16
      // 0ec: iload 15
      // 0ee: if_icmpge 13e
      // 0f1: aload 14
      // 0f3: iload 16
      // 0f5: aaload
      // 0f6: astore 17
      // 0f8: aload 12
      // 0fa: aload 17
      // 0fc: invokestatic me/rerere/matrix/_/ta.m_6_3546 (Lorg/bukkit/Location;Lorg/bukkit/util/Vector;)Lorg/bukkit/block/Block;
      // 0ff: astore 18
      // 101: iload 6
      // 103: iload 3
      // 104: ifle 13b
      // 107: ifne 139
      // 10a: aload 18
      // 10c: invokeinterface org/bukkit/block/Block.getType ()Lorg/bukkit/Material; 1
      // 111: bipush 1
      // 112: anewarray 4
      // 115: dup_x1
      // 116: swap
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: invokestatic me/rerere/matrix/_/ja.m_6A_2888 ([Ljava/lang/Object;)Z
      // 11d: iload 6
      // 11f: ifne 14f
      // 122: goto 129
      // 125: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 128: athrow
      // 129: ifeq 136
      // 12c: goto 133
      // 12f: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 132: athrow
      // 133: bipush 1
      // 134: istore 13
      // 136: iinc 16 1
      // 139: iload 6
      // 13b: ifeq 0ea
      // 13e: getstatic me/rerere/matrix/_/ta.fd_2_1698 [Lorg/bukkit/util/Vector;
      // 141: astore 14
      // 143: aload 14
      // 145: arraylength
      // 146: istore 15
      // 148: lload 1
      // 149: lconst_0
      // 14a: lcmp
      // 14b: iflt 1ad
      // 14e: bipush 0
      // 14f: istore 16
      // 151: iload 16
      // 153: iload 15
      // 155: if_icmpge 1ad
      // 158: aload 14
      // 15a: iload 16
      // 15c: aaload
      // 15d: astore 17
      // 15f: iload 13
      // 161: iload 6
      // 163: ifne 1a4
      // 166: ifeq 18f
      // 169: goto 170
      // 16c: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 16f: athrow
      // 170: aload 7
      // 172: aload 12
      // 174: aload 17
      // 176: invokestatic me/rerere/matrix/_/ta.m_6_3546 (Lorg/bukkit/Location;Lorg/bukkit/util/Vector;)Lorg/bukkit/block/Block;
      // 179: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 17e: pop
      // 17f: iload 6
      // 181: iload 3
      // 182: ifle 1aa
      // 185: ifeq 1a5
      // 188: goto 18f
      // 18b: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 18e: athrow
      // 18f: aload 7
      // 191: aload 11
      // 193: aload 17
      // 195: invokestatic me/rerere/matrix/_/ta.m_6_3546 (Lorg/bukkit/Location;Lorg/bukkit/util/Vector;)Lorg/bukkit/block/Block;
      // 198: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 19d: goto 1a4
      // 1a0: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a3: athrow
      // 1a4: pop
      // 1a5: iinc 16 1
      // 1a8: iload 6
      // 1aa: ifeq 151
      // 1ad: aload 7
      // 1af: areturn
      // try (52 -> 65): 68 me/rerere/matrix/_/ls
      // try (84 -> 95): 96 me/rerere/matrix/_/ls
      // try (94 -> 102): 103 me/rerere/matrix/_/ls
      // try (124 -> 140): 141 me/rerere/matrix/_/ls
      // try (128 -> 144): 145 me/rerere/matrix/_/ls
      // try (170 -> 174): 175 me/rerere/matrix/_/ls
      // try (173 -> 187): 188 me/rerere/matrix/_/ls
      // try (177 -> 195): 196 me/rerere/matrix/_/ls
   }

   public static boolean m_6_3549(long param0, @NotNull Location param2, byte param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: lload 0
      // 001: bipush 8
      // 003: lshl
      // 004: iload 3
      // 005: i2l
      // 006: bipush 56
      // 008: lshl
      // 009: bipush 56
      // 00b: lushr
      // 00c: lor
      // 00d: getstatic me/rerere/matrix/_/ta.a J
      // 010: lxor
      // 011: lstore 4
      // 013: aload 2
      // 014: invokevirtual org/bukkit/Location.getBlock ()Lorg/bukkit/block/Block;
      // 017: astore 7
      // 019: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 01c: aload 7
      // 01e: getstatic org/bukkit/block/BlockFace.DOWN Lorg/bukkit/block/BlockFace;
      // 021: invokeinterface org/bukkit/block/Block.getRelative (Lorg/bukkit/block/BlockFace;)Lorg/bukkit/block/Block; 2
      // 026: astore 8
      // 028: istore 6
      // 02a: aload 7
      // 02c: invokeinterface org/bukkit/block/Block.isLiquid ()Z 1
      // 031: iload 6
      // 033: ifne 07c
      // 036: ifne 05d
      // 039: goto 040
      // 03c: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03f: athrow
      // 040: aload 8
      // 042: invokeinterface org/bukkit/block/Block.isLiquid ()Z 1
      // 047: iload 6
      // 049: ifne 105
      // 04c: goto 053
      // 04f: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 052: athrow
      // 053: ifeq 104
      // 056: goto 05d
      // 059: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05c: athrow
      // 05d: aload 2
      // 05e: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 061: ldc2_w 0.45
      // 064: ldc2_w -0.5
      // 067: ldc2_w 0.45
      // 06a: invokevirtual org/bukkit/Location.add (DDD)Lorg/bukkit/Location;
      // 06d: invokevirtual org/bukkit/Location.getBlock ()Lorg/bukkit/block/Block;
      // 070: invokeinterface org/bukkit/block/Block.isLiquid ()Z 1
      // 075: goto 07c
      // 078: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07b: athrow
      // 07c: iload 6
      // 07e: ifne 105
      // 081: ifeq 104
      // 084: goto 08b
      // 087: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08a: athrow
      // 08b: aload 2
      // 08c: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 08f: ldc2_w 0.45
      // 092: ldc2_w -0.5
      // 095: ldc2_w -0.45
      // 098: invokevirtual org/bukkit/Location.add (DDD)Lorg/bukkit/Location;
      // 09b: invokevirtual org/bukkit/Location.getBlock ()Lorg/bukkit/block/Block;
      // 09e: invokeinterface org/bukkit/block/Block.isLiquid ()Z 1
      // 0a3: iload 6
      // 0a5: ifne 105
      // 0a8: goto 0af
      // 0ab: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ae: athrow
      // 0af: ifeq 104
      // 0b2: goto 0b9
      // 0b5: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b8: athrow
      // 0b9: aload 2
      // 0ba: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 0bd: ldc2_w -0.45
      // 0c0: ldc2_w -0.5
      // 0c3: ldc2_w 0.45
      // 0c6: invokevirtual org/bukkit/Location.add (DDD)Lorg/bukkit/Location;
      // 0c9: invokevirtual org/bukkit/Location.getBlock ()Lorg/bukkit/block/Block;
      // 0cc: invokeinterface org/bukkit/block/Block.isLiquid ()Z 1
      // 0d1: iload 6
      // 0d3: ifne 105
      // 0d6: goto 0dd
      // 0d9: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0dc: athrow
      // 0dd: ifeq 104
      // 0e0: goto 0e7
      // 0e3: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e6: athrow
      // 0e7: aload 2
      // 0e8: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 0eb: ldc2_w -0.45
      // 0ee: ldc2_w -0.5
      // 0f1: ldc2_w -0.45
      // 0f4: invokevirtual org/bukkit/Location.add (DDD)Lorg/bukkit/Location;
      // 0f7: invokevirtual org/bukkit/Location.getBlock ()Lorg/bukkit/block/Block;
      // 0fa: invokeinterface org/bukkit/block/Block.isLiquid ()Z 1
      // 0ff: ireturn
      // 100: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 103: athrow
      // 104: bipush 0
      // 105: ireturn
      // try (22 -> 27): 28 me/rerere/matrix/_/ls
      // try (26 -> 34): 35 me/rerere/matrix/_/ls
      // try (30 -> 38): 39 me/rerere/matrix/_/ls
      // try (37 -> 49): 50 me/rerere/matrix/_/ls
      // try (52 -> 55): 56 me/rerere/matrix/_/ls
      // try (54 -> 68): 69 me/rerere/matrix/_/ls
      // try (58 -> 72): 73 me/rerere/matrix/_/ls
      // try (71 -> 85): 86 me/rerere/matrix/_/ls
      // try (75 -> 89): 90 me/rerere/matrix/_/ls
      // try (88 -> 101): 101 me/rerere/matrix/_/ls
   }

   public static boolean x(@NotNull Location param0, double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ta.a J
      // 03: ldc2_w 29934883282608
      // 06: lxor
      // 07: lstore 3
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 5
      // 0d: aload 0
      // 0e: iload 5
      // 10: ifeq 52
      // 13: invokestatic me/rerere/matrix/_/rb.m_h_R2 (Lorg/bukkit/Location;)Lorg/bukkit/Material;
      // 16: getstatic org/bukkit/Material.AIR Lorg/bukkit/Material;
      // 19: if_acmpne 51
      // 1c: goto 23
      // 1f: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 22: athrow
      // 23: aload 0
      // 24: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 27: dconst_0
      // 28: ldc2_w -1.0
      // 2b: dconst_0
      // 2c: invokevirtual org/bukkit/Location.add (DDD)Lorg/bukkit/Location;
      // 2f: iload 5
      // 31: ifeq 52
      // 34: goto 3b
      // 37: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3a: athrow
      // 3b: invokestatic me/rerere/matrix/_/rb.m_h_R2 (Lorg/bukkit/Location;)Lorg/bukkit/Material;
      // 3e: getstatic org/bukkit/Material.AIR Lorg/bukkit/Material;
      // 41: if_acmpeq 51
      // 44: goto 4b
      // 47: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4a: athrow
      // 4b: bipush 1
      // 4c: ireturn
      // 4d: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: aload 0
      // 52: dload 1
      // 53: invokestatic me/rerere/matrix/_/ta.h (Lorg/bukkit/Location;D)Z
      // 56: ireturn
      // try (6 -> 12): 13 me/rerere/matrix/_/ls
      // try (9 -> 23): 24 me/rerere/matrix/_/ls
      // try (15 -> 29): 30 me/rerere/matrix/_/ls
      // try (26 -> 34): 34 me/rerere/matrix/_/ls
   }

   static {
      long var11 = a ^ 43645871350813L;
      if (m_6_3551() != null) {
         m_6_3550(new Matrix[1]);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[4];
      int var4 = 0;
      String var5 = "í¥]Õ1\u0080Ï¦M\u0000Æ¡½¢\u0095\u0004";
      int var6 = "í¥]Õ1\u0080Ï¦M\u0000Æ¡½¢\u0095\u0004".length();
      byte var3 = 0;

      label28:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var14 = var0;
         var10001 = var4++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
            byte[] var10 = var1.doFinal(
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var14[var10001] = var22;
                  if (var3 >= var6) {
                     Vector[] var15 = new Vector[(int)var0[0]];
                     var15[0] = new Vector(0, 0, 0);
                     var15[1] = new Vector(0.45, 0.0, 0.45);
                     var15[2] = new Vector(0.45, 0.0, -0.45);
                     var15[3] = new Vector(-0.45, 0.0, 0.45);
                     var15[4] = new Vector(-0.45, 0.0, -0.45);
                     var15[5] = new Vector(0.45, 0.0, 0.0);
                     var15[(int)var0[2]] = new Vector(0.0, 0.0, 0.45);
                     var15[(int)var0[3]] = new Vector(-0.45, 0.0, 0.0);
                     var15[(int)var0[1]] = new Vector(0.0, 0.0, -0.45);
                     fd_2_1698 = var15;
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var22;
                  if (var3 < var6) {
                     continue label28;
                  }

                  var5 = "K4;¨Cê´b\u0086àô¯g]D{";
                  var6 = "K4;¨Cê´b\u0086àô¯g]D{".length();
                  var3 = 0;
            }

            byte var17 = var3;
            var3 += 8;
            var7 = var5.substring(var17, var3).getBytes("ISO-8859-1");
            var14 = var0;
            var10001 = var4++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   public static boolean h(@NotNull Location param0, double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/ta.a J
      // 003: ldc2_w 794924592652
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 61095865057322
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: aload 0
      // 012: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 015: astore 8
      // 017: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 01a: aload 8
      // 01c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 01f: pop
      // 020: istore 7
      // 022: new me/rerere/matrix/_/sb
      // 025: dup
      // 026: aload 0
      // 027: invokevirtual org/bukkit/Location.toVector ()Lorg/bukkit/util/Vector;
      // 02a: dload 1
      // 02b: ldc2_w 1.5
      // 02e: invokespecial me/rerere/matrix/_/sb.<init> (Lorg/bukkit/util/Vector;DD)V
      // 031: astore 9
      // 033: new me/rerere/matrix/_/sb
      // 036: dup
      // 037: aload 0
      // 038: invokevirtual org/bukkit/Location.toVector ()Lorg/bukkit/util/Vector;
      // 03b: new org/bukkit/util/Vector
      // 03e: dup
      // 03f: bipush 0
      // 040: bipush -1
      // 041: bipush 0
      // 042: invokespecial org/bukkit/util/Vector.<init> (III)V
      // 045: invokevirtual org/bukkit/util/Vector.add (Lorg/bukkit/util/Vector;)Lorg/bukkit/util/Vector;
      // 048: dload 1
      // 049: ldc2_w 2.799999952316284
      // 04c: invokespecial me/rerere/matrix/_/sb.<init> (Lorg/bukkit/util/Vector;DD)V
      // 04f: astore 10
      // 051: bipush 0
      // 052: istore 11
      // 054: aload 10
      // 056: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 059: d2i
      // 05a: bipush 1
      // 05b: isub
      // 05c: istore 12
      // 05e: iload 12
      // 060: i2d
      // 061: aload 10
      // 063: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 066: dconst_1
      // 067: dadd
      // 068: dcmpg
      // 069: ifgt 19a
      // 06c: aload 10
      // 06e: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 071: d2i
      // 072: bipush 1
      // 073: isub
      // 074: iload 7
      // 076: ifeq 19c
      // 079: istore 13
      // 07b: iload 13
      // 07d: i2d
      // 07e: aload 10
      // 080: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 083: dconst_1
      // 084: dadd
      // 085: dcmpg
      // 086: ifgt 192
      // 089: aload 10
      // 08b: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 08e: d2i
      // 08f: bipush 1
      // 090: isub
      // 091: iload 7
      // 093: ifeq 069
      // 096: istore 14
      // 098: iload 14
      // 09a: i2d
      // 09b: aload 10
      // 09d: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 0a0: dconst_1
      // 0a1: dadd
      // 0a2: dcmpg
      // 0a3: ifgt 18a
      // 0a6: aload 8
      // 0a8: iload 12
      // 0aa: iload 13
      // 0ac: iload 14
      // 0ae: invokestatic me/rerere/matrix/_/rb.h (Lorg/bukkit/World;III)Lorg/bukkit/block/Block;
      // 0b1: astore 15
      // 0b3: aload 15
      // 0b5: iload 7
      // 0b7: ifeq 0da
      // 0ba: bipush 1
      // 0bb: anewarray 4
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: bipush 0
      // 0c1: swap
      // 0c2: aastore
      // 0c3: invokestatic me/rerere/matrix/_/ja.m_9_2879 ([Ljava/lang/Object;)Z
      // 0c6: iload 7
      // 0c8: ifeq 086
      // 0cb: goto 0d2
      // 0ce: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d1: athrow
      // 0d2: ifeq 0d8
      // 0d5: goto 182
      // 0d8: aload 15
      // 0da: lload 5
      // 0dc: getstatic me/rerere/matrix/_/fb.angle Lme/rerere/matrix/_/fb;
      // 0df: invokestatic me/rerere/matrix/_/jb.m_6_2899 (Lorg/bukkit/block/Block;JLme/rerere/matrix/_/fb;)[Lme/rerere/matrix/_/sb;
      // 0e2: astore 16
      // 0e4: aload 16
      // 0e6: arraylength
      // 0e7: istore 17
      // 0e9: bipush 0
      // 0ea: istore 18
      // 0ec: iload 18
      // 0ee: iload 17
      // 0f0: if_icmpge 182
      // 0f3: aload 16
      // 0f5: iload 18
      // 0f7: aaload
      // 0f8: astore 19
      // 0fa: aload 19
      // 0fc: aload 9
      // 0fe: invokevirtual me/rerere/matrix/_/sb.h (Lme/rerere/matrix/_/sb;)Z
      // 101: iload 7
      // 103: ifeq 0a3
      // 106: iload 7
      // 108: ifeq 11f
      // 10b: ifeq 118
      // 10e: goto 115
      // 111: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 114: athrow
      // 115: goto 173
      // 118: aload 19
      // 11a: aload 10
      // 11c: invokevirtual me/rerere/matrix/_/sb.h (Lme/rerere/matrix/_/sb;)Z
      // 11f: iload 7
      // 121: ifeq 13c
      // 124: ifne 131
      // 127: goto 12e
      // 12a: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 12d: athrow
      // 12e: goto 173
      // 131: aload 19
      // 133: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 136: aload 9
      // 138: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 13b: dcmpg
      // 13c: iload 7
      // 13e: ifeq 161
      // 141: ifgt 173
      // 144: goto 14b
      // 147: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 14a: athrow
      // 14b: aload 19
      // 14d: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 150: aload 9
      // 152: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 155: ldc2_w 0.001
      // 158: dsub
      // 159: dcmpl
      // 15a: goto 161
      // 15d: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 160: athrow
      // 161: iflt 173
      // 164: iinc 11 1
      // 167: iload 7
      // 169: ifne 182
      // 16c: goto 173
      // 16f: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 172: athrow
      // 173: iinc 18 1
      // 176: iload 7
      // 178: ifne 0ec
      // 17b: goto 182
      // 17e: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 181: athrow
      // 182: iinc 14 1
      // 185: iload 7
      // 187: ifne 098
      // 18a: iinc 13 1
      // 18d: iload 7
      // 18f: ifne 07b
      // 192: iinc 12 1
      // 195: iload 7
      // 197: ifne 05e
      // 19a: iload 11
      // 19c: iload 7
      // 19e: ifeq 1ac
      // 1a1: ifle 1af
      // 1a4: goto 1ab
      // 1a7: invokestatic me/rerere/matrix/_/ta.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1aa: athrow
      // 1ab: bipush 1
      // 1ac: goto 1b0
      // 1af: bipush 0
      // 1b0: ireturn
      // try (95 -> 108): 109 me/rerere/matrix/_/ls
      // try (135 -> 138): 139 me/rerere/matrix/_/ls
      // try (145 -> 148): 149 me/rerere/matrix/_/ls
      // try (157 -> 160): 161 me/rerere/matrix/_/ls
      // try (159 -> 170): 171 me/rerere/matrix/_/ls
      // try (173 -> 177): 178 me/rerere/matrix/_/ls
      // try (174 -> 183): 184 me/rerere/matrix/_/ls
      // try (196 -> 199): 200 me/rerere/matrix/_/ls
   }

   public static void m_6_3550(Matrix[] var0) {
      fd_0_1700 = var0;
   }

   public static Matrix[] m_6_3551() {
      return fd_0_1700;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
