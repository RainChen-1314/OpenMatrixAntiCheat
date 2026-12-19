package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.gh;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public final class C_4U_209 {
   @NotNull
   private Map fd_1_781;
   private Inventory fd_9_782;
   @NotNull
   private Map fd_2_783;
   @NotNull
   private Map fd_4_784;
   @NotNull
   private Function0 fd_0_785;
   @NotNull
   private String[] fd_6_786 = new String[0];
   private static int[] fd_5_787;
   private static final long a = aq.a(8275288613827954554L, 3359441011918781108L, MethodHandles.lookup().lookupClass()).a(62953786353423L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public final void m_6_1800(char var1, @NotNull Function1 var2) {
      Map var3 = this.fd_2_783;
      Character var4 = var1;
      C_6C_256 var5 = new C_6C_256();
      var2.invoke(var5);
      var5 = var5;
      var3.put(var4, var5);
   }

   public final void m_6_1804(@NotNull InventoryClickEvent param1, long param2, byte param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: lload 2
      // 001: bipush 8
      // 003: lshl
      // 004: iload 4
      // 006: i2l
      // 007: bipush 56
      // 009: lshl
      // 00a: bipush 56
      // 00c: lushr
      // 00d: lor
      // 00e: getstatic me/rerere/matrix/C__/C_4U_209.a J
      // 011: lxor
      // 012: lstore 5
      // 014: lload 5
      // 016: dup2
      // 017: ldc2_w 6151071716236
      // 01a: lxor
      // 01b: dup2
      // 01c: bipush 8
      // 01e: lushr
      // 01f: lstore 7
      // 021: dup2
      // 022: bipush 56
      // 024: lshl
      // 025: bipush 56
      // 027: lushr
      // 028: l2i
      // 029: istore 9
      // 02b: pop2
      // 02c: dup2
      // 02d: ldc2_w 113068868504557
      // 030: lxor
      // 031: lstore 10
      // 033: pop2
      // 034: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 037: istore 12
      // 039: aload 1
      // 03a: invokevirtual org/bukkit/event/inventory/InventoryClickEvent.getSlot ()I
      // 03d: sipush 21145
      // 040: ldc2_w 4910313710390349178
      // 043: lload 5
      // 045: lxor
      // 046: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_4U_209.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: idiv
      // 04c: istore 13
      // 04e: iload 13
      // 050: iload 12
      // 052: ifne 086
      // 055: aload 0
      // 056: getfield me/rerere/matrix/C__/C_4U_209.fd_6_786 [Ljava/lang/String;
      // 059: arraylength
      // 05a: if_icmplt 069
      // 05d: goto 064
      // 060: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 063: athrow
      // 064: return
      // 065: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 068: athrow
      // 069: aload 0
      // 06a: getfield me/rerere/matrix/C__/C_4U_209.fd_6_786 [Ljava/lang/String;
      // 06d: iload 13
      // 06f: aaload
      // 070: aload 1
      // 071: invokevirtual org/bukkit/event/inventory/InventoryClickEvent.getSlot ()I
      // 074: sipush 21145
      // 077: ldc2_w 4910313710390349178
      // 07a: lload 5
      // 07c: lxor
      // 07d: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_4U_209.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: irem
      // 083: invokevirtual java/lang/String.charAt (I)C
      // 086: istore 14
      // 088: iload 12
      // 08a: ifne 0b9
      // 08d: aload 0
      // 08e: getfield me/rerere/matrix/C__/C_4U_209.fd_2_783 Ljava/util/Map;
      // 091: iload 14
      // 093: invokestatic java/lang/Character.valueOf (C)Ljava/lang/Character;
      // 096: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 09b: checkcast me/rerere/matrix/C__/C_6C_256
      // 09e: dup
      // 09f: ifnull 0bc
      // 0a2: goto 0a9
      // 0a5: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0a8: athrow
      // 0a9: aload 1
      // 0aa: lload 7
      // 0ac: iload 9
      // 0ae: i2b
      // 0af: invokevirtual me/rerere/matrix/C__/C_6C_256.m_6_2088 (Lorg/bukkit/event/inventory/InventoryClickEvent;JB)V
      // 0b2: goto 0b9
      // 0b5: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0b8: athrow
      // 0b9: goto 0bd
      // 0bc: pop
      // 0bd: aload 0
      // 0be: getfield me/rerere/matrix/C__/C_4U_209.fd_1_781 Ljava/util/Map;
      // 0c1: iload 14
      // 0c3: invokestatic java/lang/Character.valueOf (C)Ljava/lang/Character;
      // 0c6: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0cb: checkcast java/util/List
      // 0ce: iload 4
      // 0d0: iflt 118
      // 0d3: iload 12
      // 0d5: ifne 118
      // 0d8: dup
      // 0d9: ifnull 12f
      // 0dc: goto 0e3
      // 0df: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0e2: athrow
      // 0e3: aload 0
      // 0e4: iload 14
      // 0e6: aload 1
      // 0e7: invokevirtual org/bukkit/event/inventory/InventoryClickEvent.getSlot ()I
      // 0ea: lload 10
      // 0ec: dup2_x1
      // 0ed: pop2
      // 0ee: bipush 3
      // 0ef: anewarray 4
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f7: bipush 2
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 1
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 108: bipush 0
      // 109: swap
      // 10a: aastore
      // 10b: invokespecial me/rerere/matrix/C__/C_4U_209.m_2_R1 ([Ljava/lang/Object;)I
      // 10e: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.getOrNull (Ljava/util/List;I)Ljava/lang/Object;
      // 111: goto 118
      // 114: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 117: athrow
      // 118: checkcast me/rerere/matrix/C__/C_6C_256
      // 11b: dup
      // 11c: ifnull 12f
      // 11f: aload 1
      // 120: lload 7
      // 122: iload 9
      // 124: i2b
      // 125: invokevirtual me/rerere/matrix/C__/C_6C_256.m_6_2088 (Lorg/bukkit/event/inventory/InventoryClickEvent;JB)V
      // 128: goto 130
      // 12b: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 12e: athrow
      // 12f: pop
      // 130: return
      // try (45 -> 52): 53 java/lang/IllegalArgumentException
      // try (48 -> 56): 56 java/lang/IllegalArgumentException
      // try (72 -> 82): 83 java/lang/IllegalArgumentException
      // try (74 -> 90): 91 java/lang/IllegalArgumentException
      // try (95 -> 107): 108 java/lang/IllegalArgumentException
      // try (105 -> 140): 141 java/lang/IllegalArgumentException
      // try (143 -> 152): 152 java/lang/IllegalArgumentException
   }

   public C_4U_209() {
      this.fd_0_785 = () -> "";
      this.fd_2_783 = new LinkedHashMap();
      this.fd_1_781 = new LinkedHashMap();
      this.fd_4_784 = new LinkedHashMap();
   }

   public final void m_6_1810(long param1, byte param3, @NotNull String... param4) {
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
      // 00d: getstatic me/rerere/matrix/C__/C_4U_209.a J
      // 010: lxor
      // 011: lstore 5
      // 013: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 016: istore 7
      // 018: aload 4
      // 01a: arraylength
      // 01b: iload 7
      // 01d: ifne 02b
      // 020: ifne 02e
      // 023: goto 02a
      // 026: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 029: athrow
      // 02a: bipush 1
      // 02b: goto 02f
      // 02e: bipush 0
      // 02f: iload 3
      // 030: ifle 037
      // 033: ifne 03e
      // 036: bipush 1
      // 037: goto 03f
      // 03a: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 03d: athrow
      // 03e: bipush 0
      // 03f: ifne 062
      // 042: bipush 0
      // 043: istore 9
      // 045: sipush 19198
      // 048: ldc2_w 3100830751957347695
      // 04b: lload 5
      // 04d: lxor
      // 04e: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: astore 9
      // 055: new java/lang/IllegalArgumentException
      // 058: dup
      // 059: aload 9
      // 05b: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 05e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 061: athrow
      // 062: aload 4
      // 064: astore 8
      // 066: bipush 0
      // 067: istore 9
      // 069: bipush 0
      // 06a: istore 10
      // 06c: aload 8
      // 06e: arraylength
      // 06f: istore 11
      // 071: iload 10
      // 073: iload 11
      // 075: if_icmpge 0d6
      // 078: aload 8
      // 07a: iload 10
      // 07c: aaload
      // 07d: astore 12
      // 07f: aload 12
      // 081: astore 13
      // 083: bipush 0
      // 084: istore 14
      // 086: aload 13
      // 088: invokevirtual java/lang/String.length ()I
      // 08b: iload 7
      // 08d: iload 3
      // 08e: ifle 0a2
      // 091: ifne 0b9
      // 094: sipush 21145
      // 097: ldc2_w 4910235921812194930
      // 09a: lload 5
      // 09c: lxor
      // 09d: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_4U_209.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: iload 7
      // 0a4: ifne 121
      // 0a7: goto 0ae
      // 0aa: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0ad: athrow
      // 0ae: if_icmpne 0bc
      // 0b1: goto 0b8
      // 0b4: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0b7: athrow
      // 0b8: bipush 1
      // 0b9: goto 0bd
      // 0bc: bipush 0
      // 0bd: lload 1
      // 0be: lconst_0
      // 0bf: lcmp
      // 0c0: ifle 0d3
      // 0c3: ifne 0ce
      // 0c6: bipush 0
      // 0c7: goto 0db
      // 0ca: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0cd: athrow
      // 0ce: iinc 10 1
      // 0d1: iload 7
      // 0d3: ifeq 071
      // 0d6: iload 3
      // 0d7: ifle 0fe
      // 0da: bipush 1
      // 0db: ifne 0fe
      // 0de: bipush 0
      // 0df: istore 9
      // 0e1: sipush 31846
      // 0e4: ldc2_w 4686371429289974768
      // 0e7: lload 5
      // 0e9: lxor
      // 0ea: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: astore 9
      // 0f1: new java/lang/IllegalArgumentException
      // 0f4: dup
      // 0f5: aload 9
      // 0f7: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0fa: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0fd: athrow
      // 0fe: aload 4
      // 100: arraylength
      // 101: iload 7
      // 103: lload 1
      // 104: lconst_0
      // 105: lcmp
      // 106: ifle 11a
      // 109: ifne 125
      // 10c: sipush 6282
      // 10f: ldc2_w 8952152936034978912
      // 112: lload 5
      // 114: lxor
      // 115: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_4U_209.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: goto 121
      // 11d: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 120: athrow
      // 121: if_icmpgt 128
      // 124: bipush 1
      // 125: goto 129
      // 128: bipush 0
      // 129: ifne 14c
      // 12c: bipush 0
      // 12d: istore 9
      // 12f: sipush 12491
      // 132: ldc2_w 1400489136530823001
      // 135: lload 5
      // 137: lxor
      // 138: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: astore 9
      // 13f: new java/lang/IllegalArgumentException
      // 142: dup
      // 143: aload 9
      // 145: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 148: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 14b: athrow
      // 14c: aload 0
      // 14d: aload 4
      // 14f: aload 4
      // 151: arraylength
      // 152: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 155: checkcast [Ljava/lang/String;
      // 158: putfield me/rerere/matrix/C__/C_4U_209.fd_6_786 [Ljava/lang/String;
      // 15b: return
      // try (15 -> 20): 21 java/lang/IllegalArgumentException
      // try (26 -> 31): 31 java/lang/IllegalArgumentException
      // try (69 -> 82): 83 java/lang/IllegalArgumentException
      // try (75 -> 86): 87 java/lang/IllegalArgumentException
      // try (92 -> 99): 99 java/lang/IllegalArgumentException
      // try (122 -> 135): 136 java/lang/IllegalArgumentException
   }

   public final void m_2_1811(@NotNull Player var1) {
      gh.angle.m_6_2773(var1.getUniqueId());
      var1.closeInventory();
   }

   public final boolean m_6_1812(long param1, @Nullable Inventory param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_4U_209.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 09: istore 4
      // 0b: aload 3
      // 0c: iload 4
      // 0e: ifeq 38
      // 11: aload 0
      // 12: getfield me/rerere/matrix/C__/C_4U_209.fd_9_782 Lorg/bukkit/inventory/Inventory;
      // 15: dup
      // 16: ifnonnull 39
      // 19: goto 20
      // 1c: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1f: athrow
      // 20: pop
      // 21: sipush 717
      // 24: ldc2_w 2372861376698731161
      // 27: lload 1
      // 28: lxor
      // 29: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException (Ljava/lang/String;)V
      // 31: goto 38
      // 34: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 37: athrow
      // 38: aconst_null
      // 39: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 3c: ireturn
      // try (6 -> 13): 14 java/lang/IllegalArgumentException
      // try (9 -> 23): 24 java/lang/IllegalArgumentException
   }

   public final void m_6_1813(@NotNull Function0 var1) {
      this.fd_0_785 = var1;
   }

   public final void m_6_1814(long param1, @NotNull Player param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_4U_209.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w 51413203248903
      // 0b: lxor
      // 0c: lstore 4
      // 0e: pop2
      // 0f: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 12: istore 6
      // 14: aload 0
      // 15: getfield me/rerere/matrix/C__/C_4U_209.fd_9_782 Lorg/bukkit/inventory/Inventory;
      // 18: iload 6
      // 1a: ifne 41
      // 1d: ifnonnull 42
      // 20: goto 27
      // 23: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 26: athrow
      // 27: aload 0
      // 28: lload 4
      // 2a: bipush 1
      // 2b: anewarray 4
      // 2e: dup_x2
      // 2f: dup_x2
      // 30: pop
      // 31: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34: bipush 0
      // 35: swap
      // 36: aastore
      // 37: invokespecial me/rerere/matrix/C__/C_4U_209.m_2_R0 ([Ljava/lang/Object;)Lorg/bukkit/inventory/Inventory;
      // 3a: goto 41
      // 3d: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 40: athrow
      // 41: pop
      // 42: getstatic me/rerere/matrix/_/gh.angle Lme/rerere/matrix/_/gh;
      // 45: aload 3
      // 46: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 4b: aload 0
      // 4c: invokevirtual me/rerere/matrix/_/gh.m_6_2775 (Ljava/util/UUID;Lme/rerere/matrix/C__/C_4U_209;)V
      // 4f: iload 6
      // 51: ifne 83
      // 54: aload 3
      // 55: aload 0
      // 56: getfield me/rerere/matrix/C__/C_4U_209.fd_9_782 Lorg/bukkit/inventory/Inventory;
      // 59: dup
      // 5a: ifnonnull 7d
      // 5d: goto 64
      // 60: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 63: athrow
      // 64: pop
      // 65: sipush 717
      // 68: ldc2_w 2372883652382192956
      // 6b: lload 1
      // 6c: lxor
      // 6d: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException (Ljava/lang/String;)V
      // 75: aconst_null
      // 76: goto 7d
      // 79: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 7c: athrow
      // 7d: invokeinterface org/bukkit/entity/Player.openInventory (Lorg/bukkit/inventory/Inventory;)Lorg/bukkit/inventory/InventoryView; 2
      // 82: pop
      // 83: return
      // try (12 -> 17): 18 java/lang/IllegalArgumentException
      // try (16 -> 32): 33 java/lang/IllegalArgumentException
      // try (36 -> 48): 49 java/lang/IllegalArgumentException
      // try (43 -> 59): 60 java/lang/IllegalArgumentException
   }

   public final void m_6_1815(char var1, @NotNull Function0 var2) {
      Character var3 = var1;
      this.fd_4_784.put(var3, var2);
   }

   public final void m_6_R2(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/C__/C_4U_209.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 131312258741726
      // 17: lxor
      // 18: lstore 4
      // 1a: dup2
      // 1b: ldc2_w 55101838669791
      // 1e: lxor
      // 1f: lstore 6
      // 21: pop2
      // 22: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 25: istore 8
      // 27: aload 0
      // 28: iload 8
      // 2a: ifeq 56
      // 2d: getfield me/rerere/matrix/C__/C_4U_209.fd_9_782 Lorg/bukkit/inventory/Inventory;
      // 30: ifnonnull 55
      // 33: goto 3a
      // 36: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 39: athrow
      // 3a: aload 0
      // 3b: lload 6
      // 3d: bipush 1
      // 3e: anewarray 4
      // 41: dup_x2
      // 42: dup_x2
      // 43: pop
      // 44: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 47: bipush 0
      // 48: swap
      // 49: aastore
      // 4a: invokespecial me/rerere/matrix/C__/C_4U_209.m_2_R0 ([Ljava/lang/Object;)Lorg/bukkit/inventory/Inventory;
      // 4d: pop
      // 4e: goto 55
      // 51: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 54: athrow
      // 55: aload 0
      // 56: iload 8
      // 58: ifeq 82
      // 5b: aload 0
      // 5c: getfield me/rerere/matrix/C__/C_4U_209.fd_9_782 Lorg/bukkit/inventory/Inventory;
      // 5f: dup
      // 60: ifnonnull 83
      // 63: goto 6a
      // 66: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 69: athrow
      // 6a: pop
      // 6b: sipush 717
      // 6e: ldc2_w 2372888771245909476
      // 71: lload 2
      // 72: lxor
      // 73: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException (Ljava/lang/String;)V
      // 7b: goto 82
      // 7e: invokestatic me/rerere/matrix/C__/C_4U_209.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 81: athrow
      // 82: aconst_null
      // 83: lload 4
      // 85: dup2_x1
      // 86: pop2
      // 87: bipush 2
      // 88: anewarray 4
      // 8b: dup_x1
      // 8c: swap
      // 8d: bipush 1
      // 8e: swap
      // 8f: aastore
      // 90: dup_x2
      // 91: dup_x2
      // 92: pop
      // 93: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: invokespecial me/rerere/matrix/C__/C_4U_209.m_2_R2 ([Ljava/lang/Object;)V
      // 9c: return
      // try (24 -> 29): 30 java/lang/IllegalArgumentException
      // try (27 -> 45): 46 java/lang/IllegalArgumentException
      // try (49 -> 55): 56 java/lang/IllegalArgumentException
      // try (51 -> 65): 66 java/lang/IllegalArgumentException
   }

   public static void m_6_1816(int[] var0) {
      fd_5_787 = var0;
   }

   public static int[] m_6_R1() {
      return fd_5_787;
   }

   static {
      int[] var10000 = new int[4];
      long var11 = a ^ 61362221852189L;
      m_6_1816(var10000);
      Cipher var13;
      Cipher var24 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "²Ùw³Û\u008cÙ\u001aòáaùw(¿\u0082\u00adÃ\u0092ñØð¨YeÞ*_\u0000\u0080Z!\u001a\u0006\u0011CÉ\u0087B²á\u0098Ók\u008dà´Ý\u0018\u008e\u007fx;\u0083µ°Tm\u009eõUÑ\u009cØ$ì\u0096\u0017\u001e\u008efãM ñh½#\u009fí}8ä.a\u009e8SpÜ5\u0014~\u0087tv#\u0094¨[Ë\u0018Á£SW";
      int var19 = "²Ùw³Û\u008cÙ\u001aòáaùw(¿\u0082\u00adÃ\u0092ñØð¨YeÞ*_\u0000\u0080Z!\u001a\u0006\u0011CÉ\u0087B²á\u0098Ók\u008dà´Ý\u0018\u008e\u007fx;\u0083µ°Tm\u009eõUÑ\u009cØ$ì\u0096\u0017\u001e\u008efãM ñh½#\u009fí}8ä.a\u009e8SpÜ5\u0014~\u0087tv#\u0094¨[Ë\u0018Á£SW"
         .length();
      char var16 = '0';
      int var23 = -1;

      label45:
      while (true) {
         String var25 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var34 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var34;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var27.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "àýÞ¤\u0095Ï÷±YÈ\u0088Ë\u0096*Zû\u000by\u0080´¹ÄÕ:";
                     int var5 = "àýÞ¤\u0095Ï÷±YÈ\u0088Ë\u0096*Zû\u000by\u0080´¹ÄÕ:".length();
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
                        byte var39 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var34;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "\t+\u001d\u0013yð\u0017ýóè\u0007N}+6=ôW\f\u001e.6\u001a\u0091]ûbG\u000fhÚ5·dúD\u0017\u008b\u0098@@\u0012jþþuñïü\u009707\f`ßnÐën\u0015Á\u0095M\u0089]^b\u001b¦\u0004D\u009dvó\u0002¹ü»äËúvÁd~ä1\rmÒ\u0094\u0001\u001bàæßÖ7]ïæG\u0019yÃ";
                  var19 = "\t+\u001d\u0013yð\u0017ýóè\u0007N}+6=ôW\f\u001e.6\u001a\u0091]ûbG\u000fhÚ5·dúD\u0017\u008b\u0098@@\u0012jþþuñïü\u009707\f`ßnÐën\u0015Á\u0095M\u0089]^b\u001b¦\u0004D\u009dvó\u0002¹ü»äËúvÁd~ä1\rmÒ\u0094\u0001\u001bàæßÖ7]ïæG\u0019yÃ"
                     .length();
                  var16 = '(';
                  var23 = -1;
            }

            var25 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14655;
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
            throw new RuntimeException("me/rerere/matrix/_/4U", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4U" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19015;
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
            throw new RuntimeException("me/rerere/matrix/_/4U", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4U" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
