package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.n;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_4E_193 {
   private static String fd_6_708;
   private static final long a = aq.a(-8651734362960944121L, 6108539243156621990L, MethodHandles.lookup().lookupClass()).a(129507838056786L);

   @NotNull
   public final n m_6_R0(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 113852782790583L;
      int var7 = sb.m_2_3534();

      label33:
      for (Object var10000 : n.m_6_R0(new Object[0])) {
         label31:
         while (true) {
            var10000 = (n)var10000;

            Object var9;
            do {
               var9 = var10000;
               int var11 = var4;
               int var10001 = ((n)var9).m_6_R4(new Object[0]);
               if (var7 != 0) {
                  if (var4 < var10001) {
                     continue label33;
                  }

                  var11 = var4;
                  var10001 = ((n)var9).m_2_R0(new Object[0]);
               }

               if (var11 > var10001) {
                  continue label33;
               }

               var10000 = var9;
               if (var2 <= 0L) {
                  continue label31;
               }
            } while (var7 == 0);

            return (n)var9;
         }
      }

      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var4;
      return this.m_2_1708(var10004);
   }

   @NotNull
   public final n m_2_1708(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic me/rerere/matrix/C__/C_4E_193.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 120254603696965
      // 022: lxor
      // 023: lstore 5
      // 025: pop2
      // 026: bipush 0
      // 027: anewarray 4
      // 02a: invokestatic me/rerere/matrix/_/n.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/enums/EnumEntries;
      // 02d: checkcast java/util/Collection
      // 030: astore 8
      // 032: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 035: bipush 0
      // 036: istore 9
      // 038: aload 8
      // 03a: astore 10
      // 03c: istore 7
      // 03e: aload 10
      // 040: bipush 0
      // 041: anewarray 34
      // 044: invokeinterface java/util/Collection.toArray ([Ljava/lang/Object;)[Ljava/lang/Object; 2
      // 049: astore 8
      // 04b: bipush 0
      // 04c: istore 9
      // 04e: aload 8
      // 050: arraylength
      // 051: iload 7
      // 053: ifne 061
      // 056: ifne 064
      // 059: goto 060
      // 05c: invokestatic me/rerere/matrix/C__/C_4E_193.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05f: athrow
      // 060: bipush 1
      // 061: goto 065
      // 064: bipush 0
      // 065: lload 2
      // 066: lconst_0
      // 067: lcmp
      // 068: ifle 081
      // 06b: ifeq 076
      // 06e: aconst_null
      // 06f: goto 13e
      // 072: invokestatic me/rerere/matrix/C__/C_4E_193.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 075: athrow
      // 076: aload 8
      // 078: bipush 0
      // 079: aaload
      // 07a: astore 10
      // 07c: aload 8
      // 07e: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/ArraysKt.getLastIndex ([Ljava/lang/Object;)I
      // 081: istore 11
      // 083: iload 11
      // 085: ifne 091
      // 088: aload 10
      // 08a: goto 13e
      // 08d: invokestatic me/rerere/matrix/C__/C_4E_193.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 090: athrow
      // 091: aload 10
      // 093: checkcast me/rerere/matrix/_/n
      // 096: astore 12
      // 098: bipush 0
      // 099: istore 13
      // 09b: nop
      // 09c: aload 12
      // 09e: bipush 0
      // 09f: anewarray 4
      // 0a2: invokevirtual me/rerere/matrix/_/n.m_6_R4 ([Ljava/lang/Object;)I
      // 0a5: iload 4
      // 0a7: isub
      // 0a8: invokestatic java/lang/Math.abs (I)I
      // 0ab: aload 12
      // 0ad: bipush 0
      // 0ae: anewarray 4
      // 0b1: invokevirtual me/rerere/matrix/_/n.m_2_R0 ([Ljava/lang/Object;)I
      // 0b4: iload 4
      // 0b6: isub
      // 0b7: invokestatic java/lang/Math.abs (I)I
      // 0ba: invokestatic java/lang/Math.min (II)I
      // 0bd: nop
      // 0be: istore 12
      // 0c0: bipush 1
      // 0c1: istore 13
      // 0c3: iload 13
      // 0c5: iload 11
      // 0c7: if_icmpgt 13c
      // 0ca: aload 8
      // 0cc: iload 13
      // 0ce: aaload
      // 0cf: astore 14
      // 0d1: aload 14
      // 0d3: checkcast me/rerere/matrix/_/n
      // 0d6: astore 15
      // 0d8: bipush 0
      // 0d9: istore 16
      // 0db: nop
      // 0dc: aload 15
      // 0de: bipush 0
      // 0df: anewarray 4
      // 0e2: invokevirtual me/rerere/matrix/_/n.m_6_R4 ([Ljava/lang/Object;)I
      // 0e5: iload 4
      // 0e7: isub
      // 0e8: invokestatic java/lang/Math.abs (I)I
      // 0eb: aload 15
      // 0ed: bipush 0
      // 0ee: anewarray 4
      // 0f1: invokevirtual me/rerere/matrix/_/n.m_2_R0 ([Ljava/lang/Object;)I
      // 0f4: iload 4
      // 0f6: isub
      // 0f7: invokestatic java/lang/Math.abs (I)I
      // 0fa: invokestatic java/lang/Math.min (II)I
      // 0fd: nop
      // 0fe: istore 15
      // 100: iload 12
      // 102: iload 15
      // 104: if_icmple 11a
      // 107: aload 14
      // 109: astore 10
      // 10b: iload 15
      // 10d: iload 7
      // 10f: lload 2
      // 110: lconst_0
      // 111: lcmp
      // 112: ifle 124
      // 115: ifne 11c
      // 118: istore 12
      // 11a: iload 13
      // 11c: lload 2
      // 11d: lconst_0
      // 11e: lcmp
      // 11f: iflt 12c
      // 122: iload 11
      // 124: if_icmpeq 13c
      // 127: iinc 13 1
      // 12a: iload 7
      // 12c: ifeq 0ca
      // 12f: lload 2
      // 130: lconst_0
      // 131: lcmp
      // 132: ifle 10b
      // 135: goto 13c
      // 138: invokestatic me/rerere/matrix/C__/C_4E_193.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13b: athrow
      // 13c: aload 10
      // 13e: checkcast me/rerere/matrix/_/n
      // 141: lload 2
      // 142: lconst_0
      // 143: lcmp
      // 144: iflt 15f
      // 147: dup
      // 148: ifnonnull 166
      // 14b: pop
      // 14c: aload 0
      // 14d: lload 5
      // 14f: bipush 1
      // 150: anewarray 4
      // 153: dup_x2
      // 154: dup_x2
      // 155: pop
      // 156: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 159: bipush 0
      // 15a: swap
      // 15b: aastore
      // 15c: invokevirtual me/rerere/matrix/C__/C_4E_193.m_4_1709 ([Ljava/lang/Object;)Lme/rerere/matrix/_/n;
      // 15f: goto 166
      // 162: invokestatic me/rerere/matrix/C__/C_4E_193.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 165: athrow
      // 166: areturn
      // try (42 -> 47): 48 me/rerere/matrix/_/ls
      // try (53 -> 60): 60 me/rerere/matrix/_/ls
      // try (69 -> 73): 73 me/rerere/matrix/_/ls
      // try (144 -> 153): 158 me/rerere/matrix/_/ls
      // try (161 -> 181): 182 me/rerere/matrix/_/ls
   }

   @NotNull
   public final n m_4_1709(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/C__/C_4E_193.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 15: invokevirtual me/rerere/matrix/_/q.h ()Lme/rerere/matrix/_/w;
      // 18: astore 5
      // 1a: bipush 0
      // 1b: anewarray 4
      // 1e: invokestatic me/rerere/matrix/_/n.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/enums/EnumEntries;
      // 21: checkcast java/util/List
      // 24: astore 6
      // 26: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 29: bipush 0
      // 2a: istore 7
      // 2c: aload 6
      // 2e: aload 6
      // 30: invokeinterface java/util/List.size ()I 1
      // 35: invokeinterface java/util/List.listIterator (I)Ljava/util/ListIterator; 2
      // 3a: astore 8
      // 3c: istore 4
      // 3e: aload 8
      // 40: invokeinterface java/util/ListIterator.hasPrevious ()Z 1
      // 45: ifeq b8
      // 48: aload 8
      // 4a: invokeinterface java/util/ListIterator.previous ()Ljava/lang/Object; 1
      // 4f: astore 9
      // 51: aload 9
      // 53: checkcast me/rerere/matrix/_/n
      // 56: astore 10
      // 58: bipush 0
      // 59: istore 11
      // 5b: aload 10
      // 5d: bipush 0
      // 5e: anewarray 4
      // 61: invokevirtual me/rerere/matrix/_/n.m_6_R3 ([Ljava/lang/Object;)Lme/rerere/matrix/_/w;
      // 64: iload 4
      // 66: ifeq 7c
      // 69: ifnull a4
      // 6c: aload 10
      // 6e: bipush 0
      // 6f: anewarray 4
      // 72: invokevirtual me/rerere/matrix/_/n.m_6_R3 ([Ljava/lang/Object;)Lme/rerere/matrix/_/w;
      // 75: goto 7c
      // 78: invokestatic me/rerere/matrix/C__/C_4E_193.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7b: athrow
      // 7c: invokevirtual me/rerere/matrix/_/w.ordinal ()I
      // 7f: iload 4
      // 81: lload 2
      // 82: lconst_0
      // 83: lcmp
      // 84: ifle 8f
      // 87: ifeq a1
      // 8a: aload 5
      // 8c: invokevirtual me/rerere/matrix/_/w.ordinal ()I
      // 8f: if_icmpgt a4
      // 92: goto 99
      // 95: invokestatic me/rerere/matrix/C__/C_4E_193.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 98: athrow
      // 99: bipush 1
      // 9a: goto a1
      // 9d: invokestatic me/rerere/matrix/C__/C_4E_193.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a0: athrow
      // a1: goto a5
      // a4: bipush 0
      // a5: ifeq 3e
      // a8: aload 9
      // aa: lload 2
      // ab: lconst_0
      // ac: lcmp
      // ad: ifle 4f
      // b0: iload 4
      // b2: ifeq 53
      // b5: goto b9
      // b8: aconst_null
      // b9: checkcast me/rerere/matrix/_/n
      // bc: lload 2
      // bd: lconst_0
      // be: lcmp
      // bf: iflt ca
      // c2: dup
      // c3: ifnonnull d1
      // c6: pop
      // c7: getstatic me/rerere/matrix/_/n.length Lme/rerere/matrix/_/n;
      // ca: goto d1
      // cd: invokestatic me/rerere/matrix/C__/C_4E_193.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // d0: athrow
      // d1: areturn
      // try (46 -> 51): 52 me/rerere/matrix/_/ls
      // try (54 -> 64): 65 me/rerere/matrix/_/ls
      // try (61 -> 68): 69 me/rerere/matrix/_/ls
      // try (83 -> 92): 93 me/rerere/matrix/_/ls
   }

   @NotNull
   public final n m_0_1710(Object[] var1) {
      Lazy var2 = n.m_6_R1(new Object[0]);
      return (n)var2.getValue();
   }

   public static void m_6_1711(String var0) {
      fd_6_708 = var0;
   }

   public static String m_6_1712() {
      return fd_6_708;
   }

   static {
      if (m_6_1712() != null) {
         m_6_1711("vuAzpb");
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
