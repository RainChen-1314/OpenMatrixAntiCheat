package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import org.bukkit.util.Vector;

public class mb {
   @NotNull
   private final Vector fd_4_1508;
   @NotNull
   private final Set fd_0_1509;
   @NotNull
   private final Set fd_9_1510;
   @NotNull
   private final Vector fd_5_1511;
   private final boolean fd_6_1512;
   private final boolean fd_8_1513;
   private final boolean fd_2_1514;
   private static boolean fd_1_1515;
   private static final long a = aq.a(8632964857074603087L, 9103454286857666491L, MethodHandles.lookup().lookupClass()).a(29635739100601L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public boolean m_4_3083(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof mb;
   }

   public boolean m_0_3084(Object[] var1) {
      return this.fd_6_1512;
   }

   @NotNull
   public Set m_x_R0() {
      return this.fd_0_1509;
   }

   public boolean m_6_R0(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/util/Set
      // 11: astore 2
      // 12: pop
      // 13: getstatic me/rerere/matrix/_/mb.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1c: istore 5
      // 1e: aload 2
      // 1f: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 24: astore 6
      // 26: aload 6
      // 28: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2d: ifeq 6f
      // 30: aload 6
      // 32: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 37: checkcast org/bukkit/Material
      // 3a: astore 7
      // 3c: aload 0
      // 3d: getfield me/rerere/matrix/_/mb.fd_0_1509 Ljava/util/Set;
      // 40: aload 7
      // 42: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 47: iload 5
      // 49: lload 3
      // 4a: lconst_0
      // 4b: lcmp
      // 4c: iflt 54
      // 4f: ifeq 70
      // 52: iload 5
      // 54: ifeq 69
      // 57: goto 5e
      // 5a: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 5d: athrow
      // 5e: ifeq 6a
      // 61: goto 68
      // 64: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 67: athrow
      // 68: bipush 1
      // 69: ireturn
      // 6a: iload 5
      // 6c: ifne 26
      // 6f: bipush 0
      // 70: ireturn
      // try (29 -> 41): 42 java/lang/NullPointerException
      // try (39 -> 45): 46 java/lang/NullPointerException
   }

   @NotNull
   public Vector m_2_R0(Object[] var1) {
      return this.fd_5_1511;
   }

   public boolean x(Material... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/mb.a J
      // 03: ldc2_w 36136777210563
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: astore 5
      // 0b: aload 5
      // 0d: arraylength
      // 0e: istore 6
      // 10: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 13: bipush 0
      // 14: istore 7
      // 16: istore 4
      // 18: iload 7
      // 1a: iload 6
      // 1c: if_icmpge 5a
      // 1f: aload 5
      // 21: iload 7
      // 23: aaload
      // 24: astore 8
      // 26: iload 4
      // 28: ifeq 55
      // 2b: aload 0
      // 2c: getfield me/rerere/matrix/_/mb.fd_9_1510 Ljava/util/Set;
      // 2f: aload 8
      // 31: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 36: iload 4
      // 38: ifeq 5b
      // 3b: goto 42
      // 3e: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 41: athrow
      // 42: ifeq 52
      // 45: goto 4c
      // 48: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 4b: athrow
      // 4c: bipush 1
      // 4d: ireturn
      // 4e: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 51: athrow
      // 52: iinc 7 1
      // 55: iload 4
      // 57: ifne 18
      // 5a: bipush 0
      // 5b: ireturn
      // try (20 -> 28): 29 java/lang/NullPointerException
      // try (22 -> 32): 33 java/lang/NullPointerException
      // try (31 -> 37): 37 java/lang/NullPointerException
   }

   public void h(mb var1) {
      this.fd_9_1510.addAll(var1.fd_9_1510);
      this.fd_0_1509.addAll(var1.fd_0_1509);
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
      // 000: getstatic me/rerere/matrix/_/mb.a J
      // 003: ldc2_w 121638044142514
      // 006: lxor
      // 007: lstore 1
      // 008: sipush 18690
      // 00b: ldc2_w 7588177553656458665
      // 00e: lload 1
      // 00f: lxor
      // 010: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: istore 4
      // 017: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 01a: bipush 1
      // 01b: istore 5
      // 01d: istore 3
      // 01e: iload 5
      // 020: sipush 11848
      // 023: ldc2_w 7544355744773262050
      // 026: lload 1
      // 027: lxor
      // 028: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: imul
      // 02e: aload 0
      // 02f: invokevirtual me/rerere/matrix/_/mb.m_x_R1 ()Z
      // 032: iload 3
      // 033: ifne 04d
      // 036: ifeq 050
      // 039: goto 040
      // 03c: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 03f: athrow
      // 040: sipush 18713
      // 043: ldc2_w 1411685395300265396
      // 046: lload 1
      // 047: lxor
      // 048: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: goto 05d
      // 050: sipush 30317
      // 053: ldc2_w 72190977036128963
      // 056: lload 1
      // 057: lxor
      // 058: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: iadd
      // 05e: istore 5
      // 060: iload 5
      // 062: sipush 11848
      // 065: ldc2_w 7544355744773262050
      // 068: lload 1
      // 069: lxor
      // 06a: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: imul
      // 070: aload 0
      // 071: invokevirtual me/rerere/matrix/_/mb.m_h_R0 ()Z
      // 074: iload 3
      // 075: ifne 08f
      // 078: ifeq 092
      // 07b: goto 082
      // 07e: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 081: athrow
      // 082: sipush 27527
      // 085: ldc2_w 8985847761978101550
      // 088: lload 1
      // 089: lxor
      // 08a: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: goto 09f
      // 092: sipush 28712
      // 095: ldc2_w 6511818458121999495
      // 098: lload 1
      // 099: lxor
      // 09a: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: iadd
      // 0a0: istore 5
      // 0a2: iload 5
      // 0a4: sipush 11848
      // 0a7: ldc2_w 7544355744773262050
      // 0aa: lload 1
      // 0ab: lxor
      // 0ac: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: imul
      // 0b2: aload 0
      // 0b3: bipush 0
      // 0b4: anewarray 4
      // 0b7: invokevirtual me/rerere/matrix/_/mb.m_0_3084 ([Ljava/lang/Object;)Z
      // 0ba: iload 3
      // 0bb: ifne 0d5
      // 0be: ifeq 0d8
      // 0c1: goto 0c8
      // 0c4: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0c7: athrow
      // 0c8: sipush 27527
      // 0cb: ldc2_w 8985847761978101550
      // 0ce: lload 1
      // 0cf: lxor
      // 0d0: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: goto 0e5
      // 0d8: sipush 28712
      // 0db: ldc2_w 6511818458121999495
      // 0de: lload 1
      // 0df: lxor
      // 0e0: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: iadd
      // 0e6: istore 5
      // 0e8: aload 0
      // 0e9: bipush 0
      // 0ea: anewarray 4
      // 0ed: invokevirtual me/rerere/matrix/_/mb.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0f0: astore 6
      // 0f2: iload 5
      // 0f4: sipush 11848
      // 0f7: ldc2_w 7544355744773262050
      // 0fa: lload 1
      // 0fb: lxor
      // 0fc: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: imul
      // 102: aload 6
      // 104: iload 3
      // 105: ifne 128
      // 108: ifnonnull 126
      // 10b: goto 112
      // 10e: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 111: athrow
      // 112: sipush 5682
      // 115: ldc2_w 4925006213718373018
      // 118: lload 1
      // 119: lxor
      // 11a: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: goto 12b
      // 122: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 125: athrow
      // 126: aload 6
      // 128: invokevirtual java/lang/Object.hashCode ()I
      // 12b: iadd
      // 12c: istore 5
      // 12e: aload 0
      // 12f: bipush 0
      // 130: anewarray 4
      // 133: invokevirtual me/rerere/matrix/_/mb.m_2_R0 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 136: astore 7
      // 138: iload 5
      // 13a: sipush 11848
      // 13d: ldc2_w 7544355744773262050
      // 140: lload 1
      // 141: lxor
      // 142: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: imul
      // 148: aload 7
      // 14a: iload 3
      // 14b: ifne 16e
      // 14e: ifnonnull 16c
      // 151: goto 158
      // 154: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 157: athrow
      // 158: sipush 19795
      // 15b: ldc2_w 6644138968682670591
      // 15e: lload 1
      // 15f: lxor
      // 160: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: goto 171
      // 168: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 16b: athrow
      // 16c: aload 7
      // 16e: invokevirtual java/lang/Object.hashCode ()I
      // 171: iadd
      // 172: istore 5
      // 174: aload 0
      // 175: invokevirtual me/rerere/matrix/_/mb.m_h_R1 ()Ljava/util/Set;
      // 178: astore 8
      // 17a: iload 5
      // 17c: sipush 11848
      // 17f: ldc2_w 7544355744773262050
      // 182: lload 1
      // 183: lxor
      // 184: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: imul
      // 18a: aload 8
      // 18c: iload 3
      // 18d: ifne 1b0
      // 190: ifnonnull 1ae
      // 193: goto 19a
      // 196: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 199: athrow
      // 19a: sipush 19795
      // 19d: ldc2_w 6644138968682670591
      // 1a0: lload 1
      // 1a1: lxor
      // 1a2: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: goto 1b3
      // 1aa: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1ad: athrow
      // 1ae: aload 8
      // 1b0: invokevirtual java/lang/Object.hashCode ()I
      // 1b3: iadd
      // 1b4: istore 5
      // 1b6: aload 0
      // 1b7: invokevirtual me/rerere/matrix/_/mb.m_x_R0 ()Ljava/util/Set;
      // 1ba: astore 9
      // 1bc: iload 5
      // 1be: sipush 11848
      // 1c1: ldc2_w 7544355744773262050
      // 1c4: lload 1
      // 1c5: lxor
      // 1c6: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: imul
      // 1cc: aload 9
      // 1ce: iload 3
      // 1cf: ifne 1f2
      // 1d2: ifnonnull 1f0
      // 1d5: goto 1dc
      // 1d8: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1db: athrow
      // 1dc: sipush 19795
      // 1df: ldc2_w 6644138968682670591
      // 1e2: lload 1
      // 1e3: lxor
      // 1e4: invokedynamic x (IJ)I bsm=me/rerere/matrix/_/mb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: goto 1f5
      // 1ec: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1ef: athrow
      // 1f0: aload 9
      // 1f2: invokevirtual java/lang/Object.hashCode ()I
      // 1f5: iadd
      // 1f6: istore 5
      // 1f8: iload 5
      // 1fa: ireturn
      // try (14 -> 26): 27 java/lang/NullPointerException
      // try (42 -> 54): 55 java/lang/NullPointerException
      // try (70 -> 84): 85 java/lang/NullPointerException
      // try (105 -> 116): 117 java/lang/NullPointerException
      // try (115 -> 125): 125 java/lang/NullPointerException
      // try (136 -> 147): 148 java/lang/NullPointerException
      // try (146 -> 156): 156 java/lang/NullPointerException
      // try (165 -> 176): 177 java/lang/NullPointerException
      // try (175 -> 185): 185 java/lang/NullPointerException
      // try (194 -> 205): 206 java/lang/NullPointerException
      // try (204 -> 214): 214 java/lang/NullPointerException
   }

   public mb(@NotNull Vector param1, @NotNull Vector param2, @NotNull Set param3, boolean param4, boolean param5, boolean param6, @NotNull Set param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/mb.a J
      // 03: ldc2_w 73021907383509
      // 06: lxor
      // 07: lstore 8
      // 09: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0c: istore 10
      // 0e: aload 0
      // 0f: invokespecial java/lang/Object.<init> ()V
      // 12: aload 1
      // 13: iload 10
      // 15: ifne 36
      // 18: ifnonnull 35
      // 1b: new java/lang/NullPointerException
      // 1e: dup
      // 1f: sipush 5323
      // 22: ldc2_w 7539170780686661985
      // 25: lload 8
      // 27: lxor
      // 28: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 30: athrow
      // 31: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 34: athrow
      // 35: aload 2
      // 36: ifnonnull 53
      // 39: new java/lang/NullPointerException
      // 3c: dup
      // 3d: sipush 13195
      // 40: ldc2_w 2630542071521025570
      // 43: lload 8
      // 45: lxor
      // 46: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 4e: athrow
      // 4f: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 52: athrow
      // 53: aload 3
      // 54: iload 10
      // 56: ifne 7f
      // 59: ifnonnull 7d
      // 5c: goto 63
      // 5f: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 62: athrow
      // 63: new java/lang/NullPointerException
      // 66: dup
      // 67: sipush 14658
      // 6a: ldc2_w 7368409461442581743
      // 6d: lload 8
      // 6f: lxor
      // 70: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 78: athrow
      // 79: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 7c: athrow
      // 7d: aload 7
      // 7f: ifnonnull 9c
      // 82: new java/lang/NullPointerException
      // 85: dup
      // 86: sipush 2659
      // 89: ldc2_w 3740688697851094989
      // 8c: lload 8
      // 8e: lxor
      // 8f: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/mb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 97: athrow
      // 98: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 9b: athrow
      // 9c: aload 0
      // 9d: aload 1
      // 9e: putfield me/rerere/matrix/_/mb.fd_4_1508 Lorg/bukkit/util/Vector;
      // a1: aload 0
      // a2: aload 2
      // a3: putfield me/rerere/matrix/_/mb.fd_5_1511 Lorg/bukkit/util/Vector;
      // a6: aload 0
      // a7: aload 3
      // a8: putfield me/rerere/matrix/_/mb.fd_9_1510 Ljava/util/Set;
      // ab: aload 0
      // ac: iload 4
      // ae: putfield me/rerere/matrix/_/mb.fd_8_1513 Z
      // b1: aload 0
      // b2: iload 5
      // b4: putfield me/rerere/matrix/_/mb.fd_2_1514 Z
      // b7: aload 0
      // b8: iload 6
      // ba: putfield me/rerere/matrix/_/mb.fd_6_1512 Z
      // bd: aload 0
      // be: aload 7
      // c0: putfield me/rerere/matrix/_/mb.fd_0_1509 Ljava/util/Set;
      // c3: return
      // try (11 -> 21): 21 java/lang/NullPointerException
      // try (24 -> 34): 34 java/lang/NullPointerException
      // try (36 -> 40): 41 java/lang/NullPointerException
      // try (39 -> 52): 52 java/lang/NullPointerException
      // try (55 -> 65): 65 java/lang/NullPointerException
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
      // 000: getstatic me/rerere/matrix/_/mb.a J
      // 003: ldc2_w 118867832105565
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
      // 01a: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 023: athrow
      // 024: aload 1
      // 025: iload 4
      // 027: ifeq 03e
      // 02a: instanceof me/rerere/matrix/_/mb
      // 02d: ifne 03d
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 036: athrow
      // 037: bipush 0
      // 038: ireturn
      // 039: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast me/rerere/matrix/_/mb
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
      // 04f: invokevirtual me/rerere/matrix/_/mb.m_4_3083 ([Ljava/lang/Object;)Z
      // 052: iload 4
      // 054: ifeq 06b
      // 057: ifne 067
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 060: athrow
      // 061: bipush 0
      // 062: ireturn
      // 063: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 066: athrow
      // 067: aload 0
      // 068: invokevirtual me/rerere/matrix/_/mb.m_x_R1 ()Z
      // 06b: aload 5
      // 06d: invokevirtual me/rerere/matrix/_/mb.m_x_R1 ()Z
      // 070: iload 4
      // 072: ifeq 08e
      // 075: if_icmpeq 085
      // 078: goto 07f
      // 07b: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 07e: athrow
      // 07f: bipush 0
      // 080: ireturn
      // 081: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 084: athrow
      // 085: aload 0
      // 086: invokevirtual me/rerere/matrix/_/mb.m_h_R0 ()Z
      // 089: aload 5
      // 08b: invokevirtual me/rerere/matrix/_/mb.m_h_R0 ()Z
      // 08e: iload 4
      // 090: ifeq 0c0
      // 093: if_icmpeq 0a3
      // 096: goto 09d
      // 099: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 09c: athrow
      // 09d: bipush 0
      // 09e: ireturn
      // 09f: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: iload 4
      // 0a6: ifeq 0ca
      // 0a9: bipush 0
      // 0aa: anewarray 4
      // 0ad: invokevirtual me/rerere/matrix/_/mb.m_0_3084 ([Ljava/lang/Object;)Z
      // 0b0: aload 5
      // 0b2: bipush 0
      // 0b3: anewarray 4
      // 0b6: invokevirtual me/rerere/matrix/_/mb.m_0_3084 ([Ljava/lang/Object;)Z
      // 0b9: goto 0c0
      // 0bc: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0bf: athrow
      // 0c0: if_icmpeq 0c9
      // 0c3: bipush 0
      // 0c4: ireturn
      // 0c5: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: bipush 0
      // 0cb: anewarray 4
      // 0ce: invokevirtual me/rerere/matrix/_/mb.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0d1: astore 6
      // 0d3: aload 5
      // 0d5: bipush 0
      // 0d6: anewarray 4
      // 0d9: invokevirtual me/rerere/matrix/_/mb.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0dc: astore 7
      // 0de: aload 6
      // 0e0: iload 4
      // 0e2: ifeq 10c
      // 0e5: ifnonnull 10a
      // 0e8: goto 0ef
      // 0eb: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0ee: athrow
      // 0ef: aload 7
      // 0f1: iload 4
      // 0f3: ifeq 12e
      // 0f6: goto 0fd
      // 0f9: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0fc: athrow
      // 0fd: ifnull 126
      // 100: goto 107
      // 103: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 106: athrow
      // 107: goto 120
      // 10a: aload 6
      // 10c: iload 4
      // 10e: ifeq 12e
      // 111: aload 7
      // 113: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 116: ifne 126
      // 119: goto 120
      // 11c: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 11f: athrow
      // 120: bipush 0
      // 121: ireturn
      // 122: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 125: athrow
      // 126: aload 0
      // 127: bipush 0
      // 128: anewarray 4
      // 12b: invokevirtual me/rerere/matrix/_/mb.m_2_R0 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 12e: astore 8
      // 130: aload 5
      // 132: bipush 0
      // 133: anewarray 4
      // 136: invokevirtual me/rerere/matrix/_/mb.m_2_R0 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 139: astore 9
      // 13b: aload 8
      // 13d: iload 4
      // 13f: ifeq 161
      // 142: ifnonnull 15f
      // 145: goto 14c
      // 148: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 14b: athrow
      // 14c: aload 9
      // 14e: ifnull 177
      // 151: goto 158
      // 154: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 157: athrow
      // 158: goto 175
      // 15b: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 15e: athrow
      // 15f: aload 8
      // 161: aload 9
      // 163: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 166: iload 4
      // 168: ifeq 176
      // 16b: ifne 177
      // 16e: goto 175
      // 171: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 174: athrow
      // 175: bipush 0
      // 176: ireturn
      // 177: aload 0
      // 178: invokevirtual me/rerere/matrix/_/mb.m_h_R1 ()Ljava/util/Set;
      // 17b: astore 10
      // 17d: aload 5
      // 17f: invokevirtual me/rerere/matrix/_/mb.m_h_R1 ()Ljava/util/Set;
      // 182: astore 11
      // 184: aload 10
      // 186: iload 4
      // 188: ifeq 1b2
      // 18b: ifnonnull 1b0
      // 18e: goto 195
      // 191: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 194: athrow
      // 195: aload 11
      // 197: iload 4
      // 199: ifeq 1d0
      // 19c: goto 1a3
      // 19f: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1a2: athrow
      // 1a3: ifnull 1cc
      // 1a6: goto 1ad
      // 1a9: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1ac: athrow
      // 1ad: goto 1c6
      // 1b0: aload 10
      // 1b2: iload 4
      // 1b4: ifeq 1d0
      // 1b7: aload 11
      // 1b9: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1bc: ifne 1cc
      // 1bf: goto 1c6
      // 1c2: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1c5: athrow
      // 1c6: bipush 0
      // 1c7: ireturn
      // 1c8: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1cb: athrow
      // 1cc: aload 0
      // 1cd: invokevirtual me/rerere/matrix/_/mb.m_x_R0 ()Ljava/util/Set;
      // 1d0: astore 12
      // 1d2: aload 5
      // 1d4: invokevirtual me/rerere/matrix/_/mb.m_x_R0 ()Ljava/util/Set;
      // 1d7: astore 13
      // 1d9: aload 12
      // 1db: iload 4
      // 1dd: ifeq 1ff
      // 1e0: ifnonnull 1fd
      // 1e3: goto 1ea
      // 1e6: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1e9: athrow
      // 1ea: aload 13
      // 1ec: ifnull 219
      // 1ef: goto 1f6
      // 1f2: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1f5: athrow
      // 1f6: goto 213
      // 1f9: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1fc: athrow
      // 1fd: aload 12
      // 1ff: aload 13
      // 201: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 204: iload 4
      // 206: ifeq 21a
      // 209: ifne 219
      // 20c: goto 213
      // 20f: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 212: athrow
      // 213: bipush 0
      // 214: ireturn
      // 215: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 218: athrow
      // 219: bipush 1
      // 21a: ireturn
      // try (6 -> 11): 12 java/lang/NullPointerException
      // try (9 -> 16): 16 java/lang/NullPointerException
      // try (19 -> 23): 24 java/lang/NullPointerException
      // try (21 -> 28): 28 java/lang/NullPointerException
      // try (33 -> 46): 47 java/lang/NullPointerException
      // try (45 -> 51): 51 java/lang/NullPointerException
      // try (55 -> 60): 61 java/lang/NullPointerException
      // try (59 -> 65): 65 java/lang/NullPointerException
      // try (71 -> 74): 75 java/lang/NullPointerException
      // try (73 -> 79): 79 java/lang/NullPointerException
      // try (81 -> 91): 92 java/lang/NullPointerException
      // try (94 -> 97): 97 java/lang/NullPointerException
      // try (109 -> 113): 114 java/lang/NullPointerException
      // try (112 -> 119): 120 java/lang/NullPointerException
      // try (116 -> 123): 124 java/lang/NullPointerException
      // try (128 -> 133): 134 java/lang/NullPointerException
      // try (130 -> 138): 138 java/lang/NullPointerException
      // try (150 -> 154): 155 java/lang/NullPointerException
      // try (153 -> 159): 160 java/lang/NullPointerException
      // try (157 -> 163): 163 java/lang/NullPointerException
      // try (166 -> 171): 172 java/lang/NullPointerException
      // try (182 -> 186): 187 java/lang/NullPointerException
      // try (185 -> 192): 193 java/lang/NullPointerException
      // try (189 -> 196): 197 java/lang/NullPointerException
      // try (201 -> 206): 207 java/lang/NullPointerException
      // try (203 -> 211): 211 java/lang/NullPointerException
      // try (219 -> 223): 224 java/lang/NullPointerException
      // try (222 -> 228): 229 java/lang/NullPointerException
      // try (226 -> 232): 232 java/lang/NullPointerException
      // try (235 -> 240): 241 java/lang/NullPointerException
      // try (239 -> 245): 245 java/lang/NullPointerException
   }

   public boolean m_x_R1() {
      return this.fd_8_1513;
   }

   public boolean m_h_R0() {
      return this.fd_2_1514;
   }

   @NotNull
   public Vector m_6_R1(Object[] var1) {
      return this.fd_4_1508;
   }

   public boolean h(Material... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/mb.a J
      // 03: ldc2_w 35989364683840
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: astore 5
      // 0b: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0e: aload 5
      // 10: arraylength
      // 11: istore 6
      // 13: bipush 0
      // 14: istore 7
      // 16: istore 4
      // 18: iload 7
      // 1a: iload 6
      // 1c: if_icmpge 5a
      // 1f: aload 5
      // 21: iload 7
      // 23: aaload
      // 24: astore 8
      // 26: iload 4
      // 28: ifne 55
      // 2b: aload 0
      // 2c: getfield me/rerere/matrix/_/mb.fd_0_1509 Ljava/util/Set;
      // 2f: aload 8
      // 31: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 36: iload 4
      // 38: ifne 5b
      // 3b: goto 42
      // 3e: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 41: athrow
      // 42: ifeq 52
      // 45: goto 4c
      // 48: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 4b: athrow
      // 4c: bipush 1
      // 4d: ireturn
      // 4e: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 51: athrow
      // 52: iinc 7 1
      // 55: iload 4
      // 57: ifeq 18
      // 5a: bipush 0
      // 5b: ireturn
      // try (20 -> 28): 29 java/lang/NullPointerException
      // try (22 -> 32): 33 java/lang/NullPointerException
      // try (31 -> 37): 37 java/lang/NullPointerException
   }

   @NotNull
   public Set m_h_R1() {
      return this.fd_9_1510;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 83106336582968L;
      long var3 = var1 ^ 79483897427919L;
      boolean var10000 = this.fd_8_1513;
      Object[] var10005 = new Object[]{
         null,
         this.fd_9_1510.stream().map(Enum::name).collect(Collectors.joining(",")),
         var3,
         this.fd_0_1509.stream().map(Enum::name).collect(Collectors.joining(","))
      };
      var10005[0] = var10000;
      return m_6_R2(var10005);
   }

   public boolean m_2_R1(Object[] param1) {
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
      // 04: checkcast java/util/Set
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic me/rerere/matrix/_/mb.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1d: istore 5
      // 1f: aload 4
      // 21: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 26: astore 6
      // 28: aload 6
      // 2a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2f: ifeq 71
      // 32: aload 6
      // 34: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 39: checkcast org/bukkit/Material
      // 3c: astore 7
      // 3e: aload 0
      // 3f: getfield me/rerere/matrix/_/mb.fd_9_1510 Ljava/util/Set;
      // 42: aload 7
      // 44: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 49: iload 5
      // 4b: lload 2
      // 4c: lconst_0
      // 4d: lcmp
      // 4e: iflt 56
      // 51: ifeq 72
      // 54: iload 5
      // 56: ifeq 6b
      // 59: goto 60
      // 5c: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 5f: athrow
      // 60: ifeq 6c
      // 63: goto 6a
      // 66: invokestatic me/rerere/matrix/_/mb.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 69: athrow
      // 6a: bipush 1
      // 6b: ireturn
      // 6c: iload 5
      // 6e: ifne 28
      // 71: bipush 0
      // 72: ireturn
      // try (29 -> 41): 42 java/lang/NullPointerException
      // try (39 -> 45): 46 java/lang/NullPointerException
   }

   public static void m_6_3094(boolean var0) {
      fd_1_1515 = var0;
   }

   public static boolean m_4_3095() {
      return fd_1_1515;
   }

   public static boolean m_1_3096() {
      boolean var0 = m_4_3095();

      try {
         return !var0;
      } catch (NullPointerException var1) {
         throw a(var1);
      }
   }

   static {
      m_6_3094(true);
      long var11 = a ^ 57910751276316L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[7];
      int var18 = 0;
      String var17 = "W¥ý\u0098xþë°xl\u0099[äQ\u009fOPJ°Tw;¨@¨\b2¡JR\u000bòíM|ß-U\u0093Õñ%r=e÷ö)ìýK\u001fÓ\"ÕlÞßUÌ\u0015\u0003<bY <\u009f»yÎ\r¡ôï \u009ab L(¢\u008b9\n\u0084Á$¡·\u0012\u000bc°\u009e\u0096-XÔ\u008e\u009fOLÑI#¬?yýI$,6\u001fÁ\u0089Ò\u008fæÆÛ?©\u0093\u0086×F\u008d$89J\u0012,\u0092æßÞ\u0013\u0080¯\u0085aÄ×¿Gc#5\u0014\bò¶èù\n}æ\u0014_¨Lóxì\u000b¦¦I\u00ad*r\u009d\u000b\u008b©\u009e C²-Æt¶ à^F¼WsÕ\rH\u000f\u009bå:.ìkOí:BïM-×\u001e\u0006/\u0010ß4\u008bç\u0018c0W\"W\u0089·ï3m8uô¿Zóý¯ñÅrã¶Õ";
      int var19 = "W¥ý\u0098xþë°xl\u0099[äQ\u009fOPJ°Tw;¨@¨\b2¡JR\u000bòíM|ß-U\u0093Õñ%r=e÷ö)ìýK\u001fÓ\"ÕlÞßUÌ\u0015\u0003<bY <\u009f»yÎ\r¡ôï \u009ab L(¢\u008b9\n\u0084Á$¡·\u0012\u000bc°\u009e\u0096-XÔ\u008e\u009fOLÑI#¬?yýI$,6\u001fÁ\u0089Ò\u008fæÆÛ?©\u0093\u0086×F\u008d$89J\u0012,\u0092æßÞ\u0013\u0080¯\u0085aÄ×¿Gc#5\u0014\bò¶èù\n}æ\u0014_¨Lóxì\u000b¦¦I\u00ad*r\u009d\u000b\u008b©\u009e C²-Æt¶ à^F¼WsÕ\rH\u000f\u009bå:.ìkOí:BïM-×\u001e\u0006/\u0010ß4\u008bç\u0018c0W\"W\u0089·ï3m8uô¿Zóý¯ñÅrã¶Õ"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[7];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "Ê[d~ó\u0096\u001a\u0084»2k¨E\u0004±±0\u001e\t\u009b,ë¶û\u001dòX ÀÕ8`þ¿Ìt¨\u001dÿ\u0019W¾vð\u001cÖ²´";
                     int var5 = "Ê[d~ó\u0096\u001a\u0084»2k¨E\u0004±±0\u001e\t\u009b,ë¶û\u001dòX ÀÕ8`þ¿Ìt¨\u001dÿ\u0019W¾vð\u001cÖ²´".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[8];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0080ÑÖo.w²\u001e-oÜÑ;_j\n";
                                 var5 = "\u0080ÑÖo.w²\u001e-oÜÑ;_j\n".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "n$6á\u009f&»\u0094Ê\\Y\u001a·Yü¿\u001cÈm\u0099a\u008a¢\t<gl3NP¬ÍàÂq\u008b_sÌV2\u0090\u009aÕºI¢\u0004k5ÈøK\u0080fÒ\u0019\u0083¦ð÷A~ð@°\u0086\u00adÒ]\u000fiå¼3rï\u00020É<\u0099ad'\\¿¼W\u0094vø\u0093\u0088ªQ¶0ò\nü~nKT}Gï\u000e#\u0002\u0015¦>§\u0001\u0007°ÉÅ\u0015I%/%¬·\u001d\u0083";
                  var19 = "n$6á\u009f&»\u0094Ê\\Y\u001a·Yü¿\u001cÈm\u0099a\u008a¢\t<gl3NP¬ÍàÂq\u008b_sÌV2\u0090\u009aÕºI¢\u0004k5ÈøK\u0080fÒ\u0019\u0083¦ð÷A~ð@°\u0086\u00adÒ]\u000fiå¼3rï\u00020É<\u0099ad'\\¿¼W\u0094vø\u0093\u0088ªQ¶0ò\nü~nKT}Gï\u000e#\u0002\u0015¦>§\u0001\u0007°ÉÅ\u0015I%/%¬·\u001d\u0083"
                     .length();
                  var16 = '@';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static NullPointerException a(NullPointerException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11148;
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
            throw new RuntimeException("me/rerere/matrix/_/mb", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/mb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24043;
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
            throw new RuntimeException("me/rerere/matrix/_/mb", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/mb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
