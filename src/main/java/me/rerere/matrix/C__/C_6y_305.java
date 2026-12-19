package me.rerere.matrix.C__;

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
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;

public class C_6y_305 {
   public int fd_1_1135;
   public Location fd_9_1136;
   public Player fd_2_1137;
   public Block fd_4_1138;
   public PlayerInteractEvent fd_0_1139;
   public Material fd_6_1140;
   public Location fd_5_1141;
   private static final long a = aq.a(-4518872901292196256L, 4617424624293697447L, MethodHandles.lookup().lookupClass()).a(188720488470848L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   public boolean m_6_2425(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof C_6y_305;
   }

   public C_6y_305(Player var1, Block var2, Material var3, Location var4, Location var5, PlayerInteractEvent var6, int var7) {
      this.fd_2_1137 = var1;
      this.fd_4_1138 = var2;
      this.fd_6_1140 = var3;
      this.fd_9_1136 = var4;
      this.fd_5_1141 = var5;
      this.fd_0_1139 = var6;
      this.fd_1_1135 = var7;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_6y_305.a J
      // 003: ldc2_w 78489857101532
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 00b: istore 4
      // 00d: aload 1
      // 00e: iload 4
      // 010: ifeq 025
      // 013: aload 0
      // 014: if_acmpne 024
      // 017: goto 01e
      // 01a: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 023: athrow
      // 024: aload 1
      // 025: iload 4
      // 027: ifeq 03e
      // 02a: instanceof me/rerere/matrix/C__/C_6y_305
      // 02d: ifne 03d
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 036: athrow
      // 037: bipush 0
      // 038: ireturn
      // 039: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast me/rerere/matrix/C__/C_6y_305
      // 041: astore 5
      // 043: aload 5
      // 045: aload 0
      // 046: bipush 1
      // 047: anewarray 4
      // 04a: dup_x1
      // 04b: swap
      // 04c: bipush 0
      // 04d: swap
      // 04e: aastore
      // 04f: invokevirtual me/rerere/matrix/C__/C_6y_305.m_6_2425 ([Ljava/lang/Object;)Z
      // 052: iload 4
      // 054: ifeq 077
      // 057: ifne 067
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 060: athrow
      // 061: bipush 0
      // 062: ireturn
      // 063: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 066: athrow
      // 067: aload 0
      // 068: iload 4
      // 06a: ifeq 086
      // 06d: getfield me/rerere/matrix/C__/C_6y_305.fd_1_1135 I
      // 070: goto 077
      // 073: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 076: athrow
      // 077: aload 5
      // 079: getfield me/rerere/matrix/C__/C_6y_305.fd_1_1135 I
      // 07c: if_icmpeq 085
      // 07f: bipush 0
      // 080: ireturn
      // 081: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 084: athrow
      // 085: aload 0
      // 086: getfield me/rerere/matrix/C__/C_6y_305.fd_2_1137 Lorg/bukkit/entity/Player;
      // 089: astore 6
      // 08b: aload 5
      // 08d: getfield me/rerere/matrix/C__/C_6y_305.fd_2_1137 Lorg/bukkit/entity/Player;
      // 090: astore 7
      // 092: aload 6
      // 094: iload 4
      // 096: ifeq 0b8
      // 099: ifnonnull 0b6
      // 09c: goto 0a3
      // 09f: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a2: athrow
      // 0a3: aload 7
      // 0a5: ifnull 0ce
      // 0a8: goto 0af
      // 0ab: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ae: athrow
      // 0af: goto 0cc
      // 0b2: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b5: athrow
      // 0b6: aload 6
      // 0b8: aload 7
      // 0ba: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0bd: iload 4
      // 0bf: ifeq 0cd
      // 0c2: ifne 0ce
      // 0c5: goto 0cc
      // 0c8: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0cb: athrow
      // 0cc: bipush 0
      // 0cd: ireturn
      // 0ce: aload 0
      // 0cf: getfield me/rerere/matrix/C__/C_6y_305.fd_4_1138 Lorg/bukkit/block/Block;
      // 0d2: astore 8
      // 0d4: aload 5
      // 0d6: getfield me/rerere/matrix/C__/C_6y_305.fd_4_1138 Lorg/bukkit/block/Block;
      // 0d9: astore 9
      // 0db: aload 8
      // 0dd: iload 4
      // 0df: ifeq 101
      // 0e2: ifnonnull 0ff
      // 0e5: goto 0ec
      // 0e8: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0eb: athrow
      // 0ec: aload 9
      // 0ee: ifnull 117
      // 0f1: goto 0f8
      // 0f4: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f7: athrow
      // 0f8: goto 115
      // 0fb: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0fe: athrow
      // 0ff: aload 8
      // 101: aload 9
      // 103: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 106: iload 4
      // 108: ifeq 116
      // 10b: ifne 117
      // 10e: goto 115
      // 111: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 114: athrow
      // 115: bipush 0
      // 116: ireturn
      // 117: aload 0
      // 118: getfield me/rerere/matrix/C__/C_6y_305.fd_6_1140 Lorg/bukkit/Material;
      // 11b: astore 10
      // 11d: aload 5
      // 11f: getfield me/rerere/matrix/C__/C_6y_305.fd_6_1140 Lorg/bukkit/Material;
      // 122: astore 11
      // 124: aload 10
      // 126: iload 4
      // 128: ifeq 14a
      // 12b: ifnonnull 148
      // 12e: goto 135
      // 131: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 134: athrow
      // 135: aload 11
      // 137: ifnull 160
      // 13a: goto 141
      // 13d: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 140: athrow
      // 141: goto 15e
      // 144: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 147: athrow
      // 148: aload 10
      // 14a: aload 11
      // 14c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 14f: iload 4
      // 151: ifeq 15f
      // 154: ifne 160
      // 157: goto 15e
      // 15a: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 15d: athrow
      // 15e: bipush 0
      // 15f: ireturn
      // 160: aload 0
      // 161: getfield me/rerere/matrix/C__/C_6y_305.fd_9_1136 Lorg/bukkit/Location;
      // 164: astore 12
      // 166: aload 5
      // 168: getfield me/rerere/matrix/C__/C_6y_305.fd_9_1136 Lorg/bukkit/Location;
      // 16b: astore 13
      // 16d: aload 12
      // 16f: iload 4
      // 171: ifeq 19b
      // 174: ifnonnull 199
      // 177: goto 17e
      // 17a: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 17d: athrow
      // 17e: aload 13
      // 180: iload 4
      // 182: ifeq 1b9
      // 185: goto 18c
      // 188: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 18b: athrow
      // 18c: ifnull 1b5
      // 18f: goto 196
      // 192: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 195: athrow
      // 196: goto 1af
      // 199: aload 12
      // 19b: iload 4
      // 19d: ifeq 1b9
      // 1a0: aload 13
      // 1a2: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1a5: ifne 1b5
      // 1a8: goto 1af
      // 1ab: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1ae: athrow
      // 1af: bipush 0
      // 1b0: ireturn
      // 1b1: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1b4: athrow
      // 1b5: aload 0
      // 1b6: getfield me/rerere/matrix/C__/C_6y_305.fd_5_1141 Lorg/bukkit/Location;
      // 1b9: astore 14
      // 1bb: aload 5
      // 1bd: getfield me/rerere/matrix/C__/C_6y_305.fd_5_1141 Lorg/bukkit/Location;
      // 1c0: astore 15
      // 1c2: aload 14
      // 1c4: iload 4
      // 1c6: ifeq 1e8
      // 1c9: ifnonnull 1e6
      // 1cc: goto 1d3
      // 1cf: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d2: athrow
      // 1d3: aload 15
      // 1d5: ifnull 1fe
      // 1d8: goto 1df
      // 1db: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1de: athrow
      // 1df: goto 1fc
      // 1e2: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e5: athrow
      // 1e6: aload 14
      // 1e8: aload 15
      // 1ea: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1ed: iload 4
      // 1ef: ifeq 1fd
      // 1f2: ifne 1fe
      // 1f5: goto 1fc
      // 1f8: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1fb: athrow
      // 1fc: bipush 0
      // 1fd: ireturn
      // 1fe: aload 0
      // 1ff: getfield me/rerere/matrix/C__/C_6y_305.fd_0_1139 Lorg/bukkit/event/player/PlayerInteractEvent;
      // 202: astore 16
      // 204: aload 5
      // 206: getfield me/rerere/matrix/C__/C_6y_305.fd_0_1139 Lorg/bukkit/event/player/PlayerInteractEvent;
      // 209: astore 17
      // 20b: aload 16
      // 20d: iload 4
      // 20f: ifeq 231
      // 212: ifnonnull 22f
      // 215: goto 21c
      // 218: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 21b: athrow
      // 21c: aload 17
      // 21e: ifnull 24b
      // 221: goto 228
      // 224: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 227: athrow
      // 228: goto 245
      // 22b: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 22e: athrow
      // 22f: aload 16
      // 231: aload 17
      // 233: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 236: iload 4
      // 238: ifeq 24c
      // 23b: ifne 24b
      // 23e: goto 245
      // 241: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 244: athrow
      // 245: bipush 0
      // 246: ireturn
      // 247: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 24a: athrow
      // 24b: bipush 1
      // 24c: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (45 -> 51): 51 me/rerere/matrix/_/ls
      // try (53 -> 57): 58 me/rerere/matrix/_/ls
      // try (60 -> 65): 65 me/rerere/matrix/_/ls
      // try (73 -> 77): 78 me/rerere/matrix/_/ls
      // try (76 -> 82): 83 me/rerere/matrix/_/ls
      // try (80 -> 86): 86 me/rerere/matrix/_/ls
      // try (89 -> 94): 95 me/rerere/matrix/_/ls
      // try (105 -> 109): 110 me/rerere/matrix/_/ls
      // try (108 -> 114): 115 me/rerere/matrix/_/ls
      // try (112 -> 118): 118 me/rerere/matrix/_/ls
      // try (121 -> 126): 127 me/rerere/matrix/_/ls
      // try (137 -> 141): 142 me/rerere/matrix/_/ls
      // try (140 -> 146): 147 me/rerere/matrix/_/ls
      // try (144 -> 150): 150 me/rerere/matrix/_/ls
      // try (153 -> 158): 159 me/rerere/matrix/_/ls
      // try (169 -> 173): 174 me/rerere/matrix/_/ls
      // try (172 -> 179): 180 me/rerere/matrix/_/ls
      // try (176 -> 183): 184 me/rerere/matrix/_/ls
      // try (188 -> 193): 194 me/rerere/matrix/_/ls
      // try (190 -> 198): 198 me/rerere/matrix/_/ls
      // try (206 -> 210): 211 me/rerere/matrix/_/ls
      // try (209 -> 215): 216 me/rerere/matrix/_/ls
      // try (213 -> 219): 219 me/rerere/matrix/_/ls
      // try (222 -> 227): 228 me/rerere/matrix/_/ls
      // try (238 -> 242): 243 me/rerere/matrix/_/ls
      // try (241 -> 247): 248 me/rerere/matrix/_/ls
      // try (245 -> 251): 251 me/rerere/matrix/_/ls
      // try (254 -> 259): 260 me/rerere/matrix/_/ls
      // try (258 -> 264): 264 me/rerere/matrix/_/ls
   }

   @Override
   public int hashCode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_6y_305.a J
      // 003: ldc2_w 71981242531690
      // 006: lxor
      // 007: lstore 1
      // 008: sipush 19690
      // 00b: ldc2_w 62298924414520980
      // 00e: lload 1
      // 00f: lxor
      // 010: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: istore 4
      // 017: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 01a: bipush 1
      // 01b: istore 5
      // 01d: iload 5
      // 01f: sipush 18055
      // 022: ldc2_w 2278025180201534715
      // 025: lload 1
      // 026: lxor
      // 027: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: imul
      // 02d: aload 0
      // 02e: getfield me/rerere/matrix/C__/C_6y_305.fd_1_1135 I
      // 031: iadd
      // 032: istore 5
      // 034: aload 0
      // 035: getfield me/rerere/matrix/C__/C_6y_305.fd_2_1137 Lorg/bukkit/entity/Player;
      // 038: astore 6
      // 03a: istore 3
      // 03b: iload 5
      // 03d: sipush 18055
      // 040: ldc2_w 2278025180201534715
      // 043: lload 1
      // 044: lxor
      // 045: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: imul
      // 04b: aload 6
      // 04d: iload 3
      // 04e: ifeq 071
      // 051: ifnonnull 06f
      // 054: goto 05b
      // 057: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05a: athrow
      // 05b: sipush 3739
      // 05e: ldc2_w 6672391227718208742
      // 061: lload 1
      // 062: lxor
      // 063: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: goto 074
      // 06b: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06e: athrow
      // 06f: aload 6
      // 071: invokevirtual java/lang/Object.hashCode ()I
      // 074: iadd
      // 075: istore 5
      // 077: aload 0
      // 078: getfield me/rerere/matrix/C__/C_6y_305.fd_4_1138 Lorg/bukkit/block/Block;
      // 07b: astore 7
      // 07d: iload 5
      // 07f: sipush 18055
      // 082: ldc2_w 2278025180201534715
      // 085: lload 1
      // 086: lxor
      // 087: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: imul
      // 08d: aload 7
      // 08f: iload 3
      // 090: ifeq 0b3
      // 093: ifnonnull 0b1
      // 096: goto 09d
      // 099: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09c: athrow
      // 09d: sipush 4378
      // 0a0: ldc2_w 7653412240445936485
      // 0a3: lload 1
      // 0a4: lxor
      // 0a5: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: goto 0b6
      // 0ad: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b0: athrow
      // 0b1: aload 7
      // 0b3: invokevirtual java/lang/Object.hashCode ()I
      // 0b6: iadd
      // 0b7: istore 5
      // 0b9: aload 0
      // 0ba: getfield me/rerere/matrix/C__/C_6y_305.fd_6_1140 Lorg/bukkit/Material;
      // 0bd: astore 8
      // 0bf: iload 5
      // 0c1: sipush 18055
      // 0c4: ldc2_w 2278025180201534715
      // 0c7: lload 1
      // 0c8: lxor
      // 0c9: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: imul
      // 0cf: aload 8
      // 0d1: iload 3
      // 0d2: ifeq 0f5
      // 0d5: ifnonnull 0f3
      // 0d8: goto 0df
      // 0db: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0de: athrow
      // 0df: sipush 4378
      // 0e2: ldc2_w 7653412240445936485
      // 0e5: lload 1
      // 0e6: lxor
      // 0e7: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: goto 0f8
      // 0ef: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f2: athrow
      // 0f3: aload 8
      // 0f5: invokevirtual java/lang/Object.hashCode ()I
      // 0f8: iadd
      // 0f9: istore 5
      // 0fb: aload 0
      // 0fc: getfield me/rerere/matrix/C__/C_6y_305.fd_9_1136 Lorg/bukkit/Location;
      // 0ff: astore 9
      // 101: iload 5
      // 103: sipush 18055
      // 106: ldc2_w 2278025180201534715
      // 109: lload 1
      // 10a: lxor
      // 10b: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: imul
      // 111: aload 9
      // 113: iload 3
      // 114: ifeq 137
      // 117: ifnonnull 135
      // 11a: goto 121
      // 11d: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 120: athrow
      // 121: sipush 4378
      // 124: ldc2_w 7653412240445936485
      // 127: lload 1
      // 128: lxor
      // 129: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: goto 13a
      // 131: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 134: athrow
      // 135: aload 9
      // 137: invokevirtual java/lang/Object.hashCode ()I
      // 13a: iadd
      // 13b: istore 5
      // 13d: aload 0
      // 13e: getfield me/rerere/matrix/C__/C_6y_305.fd_5_1141 Lorg/bukkit/Location;
      // 141: astore 10
      // 143: iload 5
      // 145: sipush 18055
      // 148: ldc2_w 2278025180201534715
      // 14b: lload 1
      // 14c: lxor
      // 14d: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: imul
      // 153: aload 10
      // 155: iload 3
      // 156: ifeq 179
      // 159: ifnonnull 177
      // 15c: goto 163
      // 15f: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 162: athrow
      // 163: sipush 4378
      // 166: ldc2_w 7653412240445936485
      // 169: lload 1
      // 16a: lxor
      // 16b: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: goto 17c
      // 173: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 176: athrow
      // 177: aload 10
      // 179: invokevirtual java/lang/Object.hashCode ()I
      // 17c: iadd
      // 17d: istore 5
      // 17f: aload 0
      // 180: getfield me/rerere/matrix/C__/C_6y_305.fd_0_1139 Lorg/bukkit/event/player/PlayerInteractEvent;
      // 183: astore 11
      // 185: iload 5
      // 187: sipush 18055
      // 18a: ldc2_w 2278025180201534715
      // 18d: lload 1
      // 18e: lxor
      // 18f: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: imul
      // 195: aload 11
      // 197: iload 3
      // 198: ifeq 1bb
      // 19b: ifnonnull 1b9
      // 19e: goto 1a5
      // 1a1: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a4: athrow
      // 1a5: sipush 4378
      // 1a8: ldc2_w 7653412240445936485
      // 1ab: lload 1
      // 1ac: lxor
      // 1ad: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_6y_305.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: goto 1be
      // 1b5: invokestatic me/rerere/matrix/C__/C_6y_305.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1b8: athrow
      // 1b9: aload 11
      // 1bb: invokevirtual java/lang/Object.hashCode ()I
      // 1be: iadd
      // 1bf: istore 5
      // 1c1: iload 5
      // 1c3: ireturn
      // try (28 -> 39): 40 me/rerere/matrix/_/ls
      // try (38 -> 48): 48 me/rerere/matrix/_/ls
      // try (57 -> 68): 69 me/rerere/matrix/_/ls
      // try (67 -> 77): 77 me/rerere/matrix/_/ls
      // try (86 -> 97): 98 me/rerere/matrix/_/ls
      // try (96 -> 106): 106 me/rerere/matrix/_/ls
      // try (115 -> 126): 127 me/rerere/matrix/_/ls
      // try (125 -> 135): 135 me/rerere/matrix/_/ls
      // try (144 -> 155): 156 me/rerere/matrix/_/ls
      // try (154 -> 164): 164 me/rerere/matrix/_/ls
      // try (173 -> 184): 185 me/rerere/matrix/_/ls
      // try (183 -> 193): 193 me/rerere/matrix/_/ls
   }

   static {
      long var0 = a ^ 26981624518497L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "xÃ-+±¼q\u008cCR÷ùÌs.\u0097";
      int var7 = "xÃ-+±¼q\u008cCR÷ùÌs.\u0097".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new Integer[4];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "2»]´Ù¬s9\u000eº\u0086ìç¤©²";
                  var7 = "2»]´Ù¬s9\u000eº\u0086ìç¤©²".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13088;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/6y", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/6y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
