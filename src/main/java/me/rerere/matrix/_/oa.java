package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.potion.PotionType;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Vehicle;

public class oa {
   private static final Predicate fd_6_1594;
   private static int fd_2_1595;
   private static final long a = aq.a(2265976010996727705L, -366816039166526006L, MethodHandles.lookup().lookupClass()).a(48954785538531L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long f;

   public static boolean m_6_R0(@NotNull Player param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 09: istore 3
      // 0a: getstatic me/rerere/matrix/_/w.salt Lme/rerere/matrix/_/w;
      // 0d: invokestatic me/rerere/matrix/_/w.x (Lme/rerere/matrix/_/w;)Z
      // 10: iload 3
      // 11: ifne 3c
      // 14: ifeq 3b
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: aload 0
      // 1f: invokeinterface org/bukkit/entity/Player.getPose ()Lorg/bukkit/entity/Pose; 1
      // 24: getstatic org/bukkit/entity/Pose.SWIMMING Lorg/bukkit/entity/Pose;
      // 27: if_acmpne 39
      // 2a: goto 31
      // 2d: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 30: athrow
      // 31: bipush 1
      // 32: goto 3a
      // 35: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38: athrow
      // 39: bipush 0
      // 3a: ireturn
      // 3b: bipush 0
      // 3c: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (10 -> 18): 19 me/rerere/matrix/_/ls
      // try (14 -> 23): 23 me/rerere/matrix/_/ls
   }

   public static void m_t_R0(@NotNull Player var0) {
      long var1 = a ^ 37190411480640L;
      long var3 = var1 ^ 19815570978048L;
      Location var6 = var0.getLocation().clone();
      int var10000 = sb.m_6_3533();
      Location var7 = null;
      int var5 = var10000;
      int var8 = var6.getBlockY();

      while (var8 >= rb.fd_6_1650) {
         Material var9 = rb.m_2_3385(var6.getWorld(), var6.getBlockX(), var8, var6.getBlockZ());

         label42: {
            try {
               if (var5 != 0) {
                  continue;
               }

               if (!ja.n(var9)) {
                  break label42;
               }
            } catch (ls var11) {
               throw a(var11);
            }

            var8--;
            continue;
         }

         var7 = new Location(var6.getWorld(), var6.getBlockX() + 0.5, var8 + 1, var6.getBlockZ() + 0.5);
         break;
      }

      label31: {
         label30: {
            try {
               var13 = var7;
               if (var5 != 0) {
                  break label31;
               }

               if (var7 != null) {
                  break label30;
               }
            } catch (ls var10) {
               throw a(var10);
            }

            var7 = new Location(var6.getWorld(), var6.getBlockX(), -10.0, var6.getBlockZ());
         }

         var13 = var6;
      }

      double var12 = Math.abs(var13.getY() - var7.getY());
      var0.setFallDistance((float)(var0.getFallDistance() + var12));
      m_6_R0(new Object[]{var0, var7, var3});
   }

   public static boolean h(@NotNull Location param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: ldc2_w 61851036257996
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 0c: astore 4
      // 0e: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 11: aload 4
      // 13: invokevirtual org/bukkit/Location.getBlockY ()I
      // 16: istore 5
      // 18: istore 3
      // 19: iload 5
      // 1b: getstatic me/rerere/matrix/_/rb.fd_6_1650 I
      // 1e: if_icmplt 62
      // 21: aload 4
      // 23: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 26: aload 4
      // 28: invokevirtual org/bukkit/Location.getBlockX ()I
      // 2b: iload 5
      // 2d: aload 4
      // 2f: invokevirtual org/bukkit/Location.getBlockZ ()I
      // 32: invokestatic me/rerere/matrix/_/rb.m_2_3385 (Lorg/bukkit/World;III)Lorg/bukkit/Material;
      // 35: astore 6
      // 37: iload 3
      // 38: ifne 5e
      // 3b: aload 6
      // 3d: invokestatic me/rerere/matrix/_/ja.n (Lorg/bukkit/Material;)Z
      // 40: iload 3
      // 41: ifne 63
      // 44: goto 4b
      // 47: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4a: athrow
      // 4b: ifne 5b
      // 4e: goto 55
      // 51: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 54: athrow
      // 55: bipush 0
      // 56: ireturn
      // 57: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5a: athrow
      // 5b: iinc 5 -1
      // 5e: iload 3
      // 5f: ifeq 19
      // 62: bipush 1
      // 63: ireturn
      // try (24 -> 30): 31 me/rerere/matrix/_/ls
      // try (26 -> 34): 35 me/rerere/matrix/_/ls
      // try (33 -> 39): 39 me/rerere/matrix/_/ls
   }

   public static int h(@NotNull mk param0, @NotNull PotionType param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: ldc2_w 136796935827406
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: invokevirtual me/rerere/matrix/_/mk.m_h_R6 ()Ljava/util/Map;
      // 11: aload 1
      // 12: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 17: checkcast java/lang/Integer
      // 1a: astore 5
      // 1c: aload 5
      // 1e: iload 4
      // 20: ifne 37
      // 23: ifnonnull 35
      // 26: goto 2d
      // 29: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2c: athrow
      // 2d: bipush 0
      // 2e: goto 3c
      // 31: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 34: athrow
      // 35: aload 5
      // 37: invokevirtual java/lang/Integer.intValue ()I
      // 3a: bipush 1
      // 3b: iadd
      // 3c: ireturn
      // try (12 -> 16): 17 me/rerere/matrix/_/ls
      // try (15 -> 21): 21 me/rerere/matrix/_/ls
   }

   public static boolean u(@NotNull Player param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: ldc2_w 76683369277516
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 3
      // 0c: getstatic me/rerere/matrix/_/w.damage Lme/rerere/matrix/_/w;
      // 0f: invokestatic me/rerere/matrix/_/w.x (Lme/rerere/matrix/_/w;)Z
      // 12: iload 3
      // 13: ifne 79
      // 16: ifeq 78
      // 19: goto 20
      // 1c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f: athrow
      // 20: aload 0
      // 21: invokeinterface org/bukkit/entity/Player.getInventory ()Lorg/bukkit/inventory/PlayerInventory; 1
      // 26: invokeinterface org/bukkit/inventory/PlayerInventory.getLeggings ()Lorg/bukkit/inventory/ItemStack; 1
      // 2b: astore 4
      // 2d: aload 4
      // 2f: iload 3
      // 30: ifne 3f
      // 33: ifnull 78
      // 36: goto 3d
      // 39: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 4
      // 3f: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // 42: iload 3
      // 43: ifne 5c
      // 46: ifnull 76
      // 49: goto 50
      // 4c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4f: athrow
      // 50: aload 4
      // 52: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // 55: goto 5c
      // 58: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5b: athrow
      // 5c: getstatic org/bukkit/enchantments/Enchantment.SWIFT_SNEAK Lorg/bukkit/enchantments/Enchantment;
      // 5f: invokeinterface org/bukkit/inventory/meta/ItemMeta.hasEnchant (Lorg/bukkit/enchantments/Enchantment;)Z 2
      // 64: iload 3
      // 65: ifne 73
      // 68: ifeq 76
      // 6b: goto 72
      // 6e: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 71: athrow
      // 72: bipush 1
      // 73: goto 77
      // 76: bipush 0
      // 77: ireturn
      // 78: bipush 0
      // 79: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (18 -> 22): 23 me/rerere/matrix/_/ls
      // try (26 -> 30): 31 me/rerere/matrix/_/ls
      // try (29 -> 35): 36 me/rerere/matrix/_/ls
      // try (38 -> 43): 44 me/rerere/matrix/_/ls
   }

   @NotNull
   public static n m_6_R0(long param0, @Nullable Player param2, byte param3) {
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
      // 00d: getstatic me/rerere/matrix/_/oa.a J
      // 010: lxor
      // 011: lstore 4
      // 013: lload 4
      // 015: dup2
      // 016: ldc2_w 81261479154959
      // 019: lxor
      // 01a: lstore 6
      // 01c: dup2
      // 01d: ldc2_w 93205710325223
      // 020: lxor
      // 021: lstore 8
      // 023: dup2
      // 024: ldc2_w 48865600647105
      // 027: lxor
      // 028: lstore 10
      // 02a: dup2
      // 02b: ldc2_w 45097832561347
      // 02e: lxor
      // 02f: lstore 12
      // 031: pop2
      // 032: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 035: istore 14
      // 037: aload 2
      // 038: ifnonnull 066
      // 03b: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 03e: sipush 2036
      // 041: ldc2_w 3652139422223016469
      // 044: lload 4
      // 046: lxor
      // 047: invokedynamic s (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/oa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 04f: lload 12
      // 051: bipush 1
      // 052: anewarray 4
      // 055: dup_x2
      // 056: dup_x2
      // 057: pop
      // 058: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05b: bipush 0
      // 05c: swap
      // 05d: aastore
      // 05e: invokestatic me/rerere/matrix/_/n.m_6_R5 ([Ljava/lang/Object;)Lme/rerere/matrix/_/n;
      // 061: areturn
      // 062: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 065: athrow
      // 066: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 069: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 06c: aload 2
      // 06d: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 072: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 075: astore 15
      // 077: iload 14
      // 079: ifne 0a3
      // 07c: aload 15
      // 07e: ifnonnull 0b6
      // 081: goto 088
      // 084: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 087: athrow
      // 088: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 08b: sipush 3683
      // 08e: ldc2_w 6313396590771776388
      // 091: lload 4
      // 093: lxor
      // 094: invokedynamic s (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/oa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 09c: goto 0a3
      // 09f: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a2: athrow
      // 0a3: lload 12
      // 0a5: bipush 1
      // 0a6: anewarray 4
      // 0a9: dup_x2
      // 0aa: dup_x2
      // 0ab: pop
      // 0ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0af: bipush 0
      // 0b0: swap
      // 0b1: aastore
      // 0b2: invokestatic me/rerere/matrix/_/n.m_6_R5 ([Ljava/lang/Object;)Lme/rerere/matrix/_/n;
      // 0b5: areturn
      // 0b6: invokestatic me/rerere/matrix/_/s.h ()Z
      // 0b9: iload 14
      // 0bb: lload 0
      // 0bc: lconst_0
      // 0bd: lcmp
      // 0be: iflt 0dc
      // 0c1: ifne 0da
      // 0c4: ifeq 153
      // 0c7: goto 0ce
      // 0ca: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0cd: athrow
      // 0ce: aload 15
      // 0d0: invokevirtual me/rerere/matrix/_/mk.m_h_R9 ()I
      // 0d3: goto 0da
      // 0d6: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d9: athrow
      // 0da: iload 14
      // 0dc: iload 3
      // 0dd: iflt 0e4
      // 0e0: ifne 136
      // 0e3: bipush -1
      // 0e4: if_icmpne 131
      // 0e7: goto 0ee
      // 0ea: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ed: athrow
      // 0ee: aload 15
      // 0f0: lload 10
      // 0f2: aload 2
      // 0f3: invokestatic me/rerere/matrix/_/s.m_6_3478 (JLorg/bukkit/entity/Player;)I
      // 0f6: bipush 1
      // 0f7: anewarray 4
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ff: bipush 0
      // 100: swap
      // 101: aastore
      // 102: invokevirtual me/rerere/matrix/_/mk.m_0_R0 ([Ljava/lang/Object;)V
      // 105: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 108: aload 15
      // 10a: invokevirtual me/rerere/matrix/_/mk.m_h_R9 ()I
      // 10d: lload 8
      // 10f: bipush 2
      // 110: anewarray 4
      // 113: dup_x2
      // 114: dup_x2
      // 115: pop
      // 116: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 119: bipush 1
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x1
      // 11d: swap
      // 11e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 121: bipush 0
      // 122: swap
      // 123: aastore
      // 124: invokestatic me/rerere/matrix/_/oa.m_6_R1 ([Ljava/lang/Object;)Ljava/lang/String;
      // 127: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 12a: goto 131
      // 12d: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 130: athrow
      // 131: aload 15
      // 133: invokevirtual me/rerere/matrix/_/mk.m_h_R9 ()I
      // 136: lload 6
      // 138: dup2_x1
      // 139: pop2
      // 13a: bipush 2
      // 13b: anewarray 4
      // 13e: dup_x1
      // 13f: swap
      // 140: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 143: bipush 1
      // 144: swap
      // 145: aastore
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c: bipush 0
      // 14d: swap
      // 14e: aastore
      // 14f: invokestatic me/rerere/matrix/_/n.m_0_3212 ([Ljava/lang/Object;)Lme/rerere/matrix/_/n;
      // 152: areturn
      // 153: lload 12
      // 155: bipush 1
      // 156: anewarray 4
      // 159: dup_x2
      // 15a: dup_x2
      // 15b: pop
      // 15c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15f: bipush 0
      // 160: swap
      // 161: aastore
      // 162: invokestatic me/rerere/matrix/_/n.m_6_R5 ([Ljava/lang/Object;)Lme/rerere/matrix/_/n;
      // 165: areturn
      // try (33 -> 54): 54 me/rerere/matrix/_/ls
      // try (62 -> 66): 67 me/rerere/matrix/_/ls
      // try (64 -> 76): 77 me/rerere/matrix/_/ls
      // try (91 -> 99): 100 me/rerere/matrix/_/ls
      // try (98 -> 104): 105 me/rerere/matrix/_/ls
      // try (107 -> 113): 114 me/rerere/matrix/_/ls
      // try (111 -> 150): 151 me/rerere/matrix/_/ls
   }

   public static void x(@NotNull Player param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/oa.a J
      // 003: ldc2_w 33525553366584
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 50214541024632
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: aload 0
      // 012: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 017: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 01a: astore 7
      // 01c: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 01f: aconst_null
      // 020: astore 8
      // 022: istore 6
      // 024: aload 7
      // 026: invokevirtual org/bukkit/Location.getBlockY ()I
      // 029: istore 9
      // 02b: iload 9
      // 02d: getstatic me/rerere/matrix/_/rb.fd_6_1650 I
      // 030: if_icmplt 08d
      // 033: aload 7
      // 035: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 038: aload 7
      // 03a: invokevirtual org/bukkit/Location.getBlockX ()I
      // 03d: iload 9
      // 03f: aload 7
      // 041: invokevirtual org/bukkit/Location.getBlockZ ()I
      // 044: invokestatic me/rerere/matrix/_/rb.m_2_3385 (Lorg/bukkit/World;III)Lorg/bukkit/Material;
      // 047: astore 10
      // 049: iload 6
      // 04b: ifne 08a
      // 04e: aload 10
      // 050: invokestatic me/rerere/matrix/_/ja.n (Lorg/bukkit/Material;)Z
      // 053: ifne 087
      // 056: goto 05d
      // 059: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05c: athrow
      // 05d: new org/bukkit/Location
      // 060: dup
      // 061: aload 7
      // 063: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 066: aload 7
      // 068: invokevirtual org/bukkit/Location.getBlockX ()I
      // 06b: i2d
      // 06c: ldc2_w 0.5
      // 06f: dadd
      // 070: iload 9
      // 072: bipush 1
      // 073: iadd
      // 074: i2d
      // 075: aload 7
      // 077: invokevirtual org/bukkit/Location.getBlockZ ()I
      // 07a: i2d
      // 07b: ldc2_w 0.5
      // 07e: dadd
      // 07f: invokespecial org/bukkit/Location.<init> (Lorg/bukkit/World;DDD)V
      // 082: astore 8
      // 084: goto 08d
      // 087: iinc 9 -1
      // 08a: goto 02b
      // 08d: aload 8
      // 08f: iload 6
      // 091: ifne 0bd
      // 094: ifnonnull 0bb
      // 097: goto 09e
      // 09a: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09d: athrow
      // 09e: new org/bukkit/Location
      // 0a1: dup
      // 0a2: aload 7
      // 0a4: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 0a7: aload 7
      // 0a9: invokevirtual org/bukkit/Location.getBlockX ()I
      // 0ac: i2d
      // 0ad: ldc2_w -10.0
      // 0b0: aload 7
      // 0b2: invokevirtual org/bukkit/Location.getBlockZ ()I
      // 0b5: i2d
      // 0b6: invokespecial org/bukkit/Location.<init> (Lorg/bukkit/World;DDD)V
      // 0b9: astore 8
      // 0bb: aload 7
      // 0bd: invokevirtual org/bukkit/Location.getY ()D
      // 0c0: aload 8
      // 0c2: invokevirtual org/bukkit/Location.getY ()D
      // 0c5: dsub
      // 0c6: invokestatic java/lang/Math.abs (D)D
      // 0c9: dstore 9
      // 0cb: aload 8
      // 0cd: aload 0
      // 0ce: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0d3: invokevirtual org/bukkit/Location.getYaw ()F
      // 0d6: invokevirtual org/bukkit/Location.setYaw (F)V
      // 0d9: aload 8
      // 0db: aload 0
      // 0dc: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 0e1: invokevirtual org/bukkit/Location.getPitch ()F
      // 0e4: invokevirtual org/bukkit/Location.setPitch (F)V
      // 0e7: aload 0
      // 0e8: aload 0
      // 0e9: invokeinterface org/bukkit/entity/Player.getFallDistance ()F 1
      // 0ee: f2d
      // 0ef: dload 9
      // 0f1: dadd
      // 0f2: d2f
      // 0f3: invokeinterface org/bukkit/entity/Player.setFallDistance (F)V 2
      // 0f8: iload 6
      // 0fa: ifne 13b
      // 0fd: iload 1
      // 0fe: ifeq 11c
      // 101: goto 108
      // 104: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 107: athrow
      // 108: aload 0
      // 109: aload 0
      // 10a: invokeinterface org/bukkit/entity/Player.getFallDistance ()F 1
      // 10f: f2d
      // 110: invokeinterface org/bukkit/entity/Player.damage (D)V 3
      // 115: goto 11c
      // 118: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 11b: athrow
      // 11c: aload 0
      // 11d: aload 8
      // 11f: lload 4
      // 121: bipush 3
      // 122: anewarray 4
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12b: bipush 2
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: bipush 1
      // 131: swap
      // 132: aastore
      // 133: dup_x1
      // 134: swap
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: invokestatic me/rerere/matrix/_/oa.m_6_R0 ([Ljava/lang/Object;)V
      // 13b: return
      // try (33 -> 38): 39 me/rerere/matrix/_/ls
      // try (64 -> 68): 69 me/rerere/matrix/_/ls
      // try (91 -> 113): 114 me/rerere/matrix/_/ls
      // try (111 -> 121): 122 me/rerere/matrix/_/ls
   }

   public static void m_6_R0(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast org/bukkit/entity/Player
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast org/bukkit/Location
      // 0e: astore 1
      // 0f: dup
      // 10: bipush 2
      // 11: aaload
      // 12: checkcast java/lang/Long
      // 15: invokevirtual java/lang/Long.longValue ()J
      // 18: lstore 3
      // 19: pop
      // 1a: getstatic me/rerere/matrix/_/oa.a J
      // 1d: lload 3
      // 1e: lxor
      // 1f: lstore 3
      // 20: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 23: istore 5
      // 25: aload 1
      // 26: ifnonnull 2e
      // 29: return
      // 2a: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2d: athrow
      // 2e: getstatic me/rerere/matrix/misc/compatibility/FoliaSupport.INSTANCE Lme/rerere/matrix/misc/compatibility/FoliaSupport;
      // 31: invokevirtual me/rerere/matrix/misc/compatibility/FoliaSupport.isUsingFolia ()Z
      // 34: iload 5
      // 36: ifne 6f
      // 39: ifeq 61
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 42: athrow
      // 43: getstatic me/rerere/matrix/misc/compatibility/FoliaSupport.INSTANCE Lme/rerere/matrix/misc/compatibility/FoliaSupport;
      // 46: aload 2
      // 47: aload 1
      // 48: invokevirtual me/rerere/matrix/misc/compatibility/FoliaSupport.teleportAsync (Lorg/bukkit/entity/Entity;Lorg/bukkit/Location;)Ljava/util/concurrent/CompletableFuture;
      // 4b: aload 2
      // 4c: invokedynamic accept (Lorg/bukkit/entity/Player;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, me/rerere/matrix/_/oa.m_6_3244 (Lorg/bukkit/entity/Player;Ljava/lang/Boolean;)V, (Ljava/lang/Boolean;)V ]
      // 51: invokevirtual java/util/concurrent/CompletableFuture.thenAccept (Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
      // 54: pop
      // 55: iload 5
      // 57: ifeq 70
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: aload 2
      // 62: aload 1
      // 63: invokeinterface org/bukkit/entity/Player.teleport (Lorg/bukkit/Location;)Z 2
      // 68: goto 6f
      // 6b: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6e: athrow
      // 6f: pop
      // 70: return
      // try (24 -> 27): 27 me/rerere/matrix/_/ls
      // try (29 -> 34): 35 me/rerere/matrix/_/ls
      // try (33 -> 47): 48 me/rerere/matrix/_/ls
      // try (37 -> 53): 54 me/rerere/matrix/_/ls
   }

   @NotNull
   public static Set h(@NotNull Map var0) {
      return var0.keySet();
   }

   public static boolean m_6_3245(Player var0, @NotNull Vehicle var1) {
      return ((Entity)var1.getPassengers().get(0)).equals(var0);
   }

   public static boolean y(@NotNull Player param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: ldc2_w 89527101545694
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 3
      // 0c: invokestatic me/rerere/matrix/_/w.x ()Lme/rerere/matrix/_/w;
      // 0f: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 12: if_acmpne 1b
      // 15: bipush 0
      // 16: ireturn
      // 17: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a: athrow
      // 1b: invokestatic me/rerere/matrix/_/va.h ()D
      // 1e: ldc2_w 10.0
      // 21: dcmpg
      // 22: iload 3
      // 23: ifeq 31
      // 26: ifge 32
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f: athrow
      // 30: bipush 0
      // 31: ireturn
      // 32: aload 0
      // 33: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // 38: astore 4
      // 3a: aload 0
      // 3b: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 40: ldc2_w 2.0
      // 43: invokestatic me/rerere/matrix/_/rb.m_6_R1 (Lorg/bukkit/Location;D)Ljava/util/List;
      // 46: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4b: astore 5
      // 4d: aload 5
      // 4f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 54: ifeq c3
      // 57: aload 5
      // 59: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5e: checkcast org/bukkit/entity/Entity
      // 61: astore 6
      // 63: aload 6
      // 65: invokeinterface org/bukkit/entity/Entity.getEntityId ()I 1
      // 6a: iload 3
      // 6b: ifeq c4
      // 6e: iload 3
      // 6f: ifeq 95
      // 72: goto 79
      // 75: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 78: athrow
      // 79: aload 0
      // 7a: invokeinterface org/bukkit/entity/Player.getEntityId ()I 1
      // 7f: if_icmpne 90
      // 82: goto 89
      // 85: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 88: athrow
      // 89: goto 4d
      // 8c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8f: athrow
      // 90: aload 6
      // 92: instanceof org/bukkit/entity/LivingEntity
      // 95: iload 3
      // 96: ifeq be
      // 99: ifne bd
      // 9c: goto a3
      // 9f: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a2: athrow
      // a3: aload 6
      // a5: instanceof org/bukkit/entity/Boat
      // a8: iload 3
      // a9: ifeq be
      // ac: goto b3
      // af: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b2: athrow
      // b3: ifeq bf
      // b6: goto bd
      // b9: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // bc: athrow
      // bd: bipush 1
      // be: ireturn
      // bf: iload 3
      // c0: ifne 4d
      // c3: bipush 0
      // c4: ireturn
      // try (6 -> 11): 11 me/rerere/matrix/_/ls
      // try (13 -> 19): 20 me/rerere/matrix/_/ls
      // try (40 -> 46): 47 me/rerere/matrix/_/ls
      // try (44 -> 52): 53 me/rerere/matrix/_/ls
      // try (49 -> 56): 56 me/rerere/matrix/_/ls
      // try (60 -> 63): 64 me/rerere/matrix/_/ls
      // try (62 -> 70): 71 me/rerere/matrix/_/ls
      // try (66 -> 74): 75 me/rerere/matrix/_/ls
   }

   public static void z(@NotNull Player var0) {
      long var1 = a ^ 73617525933784L;
      long var3 = (var1 ^ 79303898505813L) >>> 8;
      int var5 = (int)((var1 ^ 79303898505813L) << 56 >>> 56);
      Matrix.m_x_R0().m_h_R13().h().m_6_2622(var3, (byte)var5, var0);
   }

   public static boolean m_0_3247(@NotNull Player var0) {
      return Matrix.m_x_R0().m_h_R13().h().m_6_2634(var0);
   }

   @NotNull
   public static Set m_6_3250(long param0, @NotNull Location param2, byte param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 0
      // 01: bipush 8
      // 03: lshl
      // 04: iload 3
      // 05: i2l
      // 06: bipush 56
      // 08: lshl
      // 09: bipush 56
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic me/rerere/matrix/_/oa.a J
      // 10: lxor
      // 11: lstore 4
      // 13: new java/util/HashSet
      // 16: dup
      // 17: invokespecial java/util/HashSet.<init> ()V
      // 1a: astore 7
      // 1c: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1f: aload 2
      // 20: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 23: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 26: checkcast org/bukkit/World
      // 29: invokeinterface org/bukkit/World.getPlayers ()Ljava/util/List; 1
      // 2e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 33: astore 8
      // 35: istore 6
      // 37: aload 8
      // 39: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3e: ifeq b3
      // 41: aload 8
      // 43: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 48: checkcast org/bukkit/entity/Player
      // 4b: astore 9
      // 4d: aload 9
      // 4f: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 54: invokevirtual org/bukkit/Location.getY ()D
      // 57: aload 2
      // 58: invokevirtual org/bukkit/Location.getY ()D
      // 5b: dsub
      // 5c: invokestatic java/lang/Math.abs (D)D
      // 5f: ldc2_w 4.0
      // 62: dcmpg
      // 63: iload 6
      // 65: lload 0
      // 66: lconst_0
      // 67: lcmp
      // 68: ifle 90
      // 6b: ifeq 8e
      // 6e: ifgt ae
      // 71: goto 78
      // 74: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 77: athrow
      // 78: aload 9
      // 7a: invokeinterface org/bukkit/entity/Player.getLocation ()Lorg/bukkit/Location; 1
      // 7f: aload 2
      // 80: invokestatic me/rerere/matrix/_/ub.h (Lorg/bukkit/Location;Lorg/bukkit/Location;)D
      // 83: ldc2_w 4.0
      // 86: dcmpg
      // 87: goto 8e
      // 8a: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8d: athrow
      // 8e: iload 6
      // 90: ifeq ad
      // 93: ifgt ae
      // 96: goto 9d
      // 99: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9c: athrow
      // 9d: aload 7
      // 9f: aload 9
      // a1: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // a6: goto ad
      // a9: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ac: athrow
      // ad: pop
      // ae: iload 6
      // b0: ifne 37
      // b3: aload 7
      // b5: iload 3
      // b6: ifgt 48
      // b9: areturn
      // try (33 -> 49): 50 me/rerere/matrix/_/ls
      // try (48 -> 58): 59 me/rerere/matrix/_/ls
      // try (61 -> 64): 65 me/rerere/matrix/_/ls
      // try (63 -> 70): 71 me/rerere/matrix/_/ls
   }

   public static boolean m_t_R1(@Nullable Player param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: ldc2_w 71802166162082
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 3
      // 0c: aload 0
      // 0d: iload 3
      // 0e: ifeq 22
      // 11: ifnonnull 21
      // 14: goto 1b
      // 17: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1a: athrow
      // 1b: bipush 0
      // 1c: ireturn
      // 1d: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 20: athrow
      // 21: aload 0
      // 22: invokeinterface org/bukkit/entity/Player.isInsideVehicle ()Z 1
      // 27: iload 3
      // 28: ifeq 52
      // 2b: ifne 51
      // 2e: goto 35
      // 31: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 34: athrow
      // 35: getstatic me/rerere/matrix/misc/compatibility/MCPetCompat.INSTANCE Lme/rerere/matrix/misc/compatibility/MCPetCompat;
      // 38: aload 0
      // 39: invokevirtual me/rerere/matrix/misc/compatibility/MCPetCompat.isInPetVehicle (Lorg/bukkit/entity/Player;)Z
      // 3c: iload 3
      // 3d: ifeq 52
      // 40: goto 47
      // 43: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 46: athrow
      // 47: ifeq 55
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: bipush 1
      // 52: goto 56
      // 55: bipush 0
      // 56: ireturn
      // try (6 -> 10): 11 me/rerere/matrix/_/ls
      // try (9 -> 15): 15 me/rerere/matrix/_/ls
      // try (18 -> 22): 23 me/rerere/matrix/_/ls
      // try (21 -> 30): 31 me/rerere/matrix/_/ls
      // try (25 -> 34): 35 me/rerere/matrix/_/ls
   }

   public static boolean h(@NotNull Player param0, @NotNull Predicate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: ldc2_w 15813966918215
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: invokestatic me/rerere/matrix/_/w.x ()Lme/rerere/matrix/_/w;
      // 10: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 13: if_acmpne 4d
      // 16: aload 0
      // 17: invokeinterface org/bukkit/entity/Player.getItemInHand ()Lorg/bukkit/inventory/ItemStack; 1
      // 1c: astore 5
      // 1e: aload 5
      // 20: invokevirtual org/bukkit/inventory/ItemStack.getType ()Lorg/bukkit/Material;
      // 23: getstatic org/bukkit/Material.AIR Lorg/bukkit/Material;
      // 26: if_acmpeq 4b
      // 29: aload 1
      // 2a: aload 5
      // 2c: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 31: iload 4
      // 33: ifeq 48
      // 36: goto 3d
      // 39: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: ifeq 4b
      // 40: goto 47
      // 43: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 46: athrow
      // 47: bipush 1
      // 48: goto 4c
      // 4b: bipush 0
      // 4c: ireturn
      // 4d: aload 0
      // 4e: invokeinterface org/bukkit/entity/Player.getInventory ()Lorg/bukkit/inventory/PlayerInventory; 1
      // 53: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInMainHand ()Lorg/bukkit/inventory/ItemStack; 1
      // 58: astore 5
      // 5a: aload 5
      // 5c: iload 4
      // 5e: ifeq 9c
      // 61: invokevirtual org/bukkit/inventory/ItemStack.getType ()Lorg/bukkit/Material;
      // 64: getstatic org/bukkit/Material.AIR Lorg/bukkit/Material;
      // 67: if_acmpeq 91
      // 6a: goto 71
      // 6d: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 70: athrow
      // 71: aload 1
      // 72: aload 5
      // 74: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 79: iload 4
      // 7b: ifeq 90
      // 7e: goto 85
      // 81: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 84: athrow
      // 85: ifeq 91
      // 88: goto 8f
      // 8b: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8e: athrow
      // 8f: bipush 1
      // 90: ireturn
      // 91: aload 0
      // 92: invokeinterface org/bukkit/entity/Player.getInventory ()Lorg/bukkit/inventory/PlayerInventory; 1
      // 97: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand ()Lorg/bukkit/inventory/ItemStack; 1
      // 9c: astore 6
      // 9e: aload 6
      // a0: invokevirtual org/bukkit/inventory/ItemStack.getType ()Lorg/bukkit/Material;
      // a3: getstatic org/bukkit/Material.AIR Lorg/bukkit/Material;
      // a6: if_acmpeq cb
      // a9: aload 1
      // aa: aload 6
      // ac: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // b1: iload 4
      // b3: ifeq c8
      // b6: goto bd
      // b9: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // bc: athrow
      // bd: ifeq cb
      // c0: goto c7
      // c3: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // c6: athrow
      // c7: bipush 1
      // c8: goto cc
      // cb: bipush 0
      // cc: ireturn
      // try (12 -> 21): 22 me/rerere/matrix/_/ls
      // try (16 -> 25): 26 me/rerere/matrix/_/ls
      // try (36 -> 42): 43 me/rerere/matrix/_/ls
      // try (39 -> 50): 51 me/rerere/matrix/_/ls
      // try (45 -> 54): 55 me/rerere/matrix/_/ls
      // try (63 -> 72): 73 me/rerere/matrix/_/ls
      // try (67 -> 76): 77 me/rerere/matrix/_/ls
   }

   public static boolean m_2_R1(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 1
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast org/bukkit/entity/Player
      // 1b: astore 4
      // 1d: pop
      // 1e: lload 2
      // 1f: bipush 8
      // 21: lshl
      // 22: iload 1
      // 23: i2l
      // 24: bipush 56
      // 26: lshl
      // 27: bipush 56
      // 29: lushr
      // 2a: lor
      // 2b: getstatic me/rerere/matrix/_/oa.a J
      // 2e: lxor
      // 2f: lstore 5
      // 31: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 34: istore 7
      // 36: getstatic me/rerere/matrix/_/w.salt Lme/rerere/matrix/_/w;
      // 39: invokestatic me/rerere/matrix/_/w.x (Lme/rerere/matrix/_/w;)Z
      // 3c: iload 7
      // 3e: ifne 8d
      // 41: ifeq 87
      // 44: goto 4b
      // 47: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4a: athrow
      // 4b: aload 4
      // 4d: invokeinterface org/bukkit/entity/Player.getPose ()Lorg/bukkit/entity/Pose; 1
      // 52: astore 8
      // 54: aload 8
      // 56: getstatic org/bukkit/entity/Pose.STANDING Lorg/bukkit/entity/Pose;
      // 59: lload 2
      // 5a: lconst_0
      // 5b: lcmp
      // 5c: iflt 7a
      // 5f: iload 7
      // 61: ifne 7a
      // 64: if_acmpeq 7d
      // 67: goto 6e
      // 6a: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6d: athrow
      // 6e: aload 8
      // 70: getstatic org/bukkit/entity/Pose.SNEAKING Lorg/bukkit/entity/Pose;
      // 73: goto 7a
      // 76: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 79: athrow
      // 7a: if_acmpne 85
      // 7d: bipush 1
      // 7e: goto 86
      // 81: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 84: athrow
      // 85: bipush 0
      // 86: ireturn
      // 87: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 8a: invokestatic me/rerere/matrix/_/w.t (Lme/rerere/matrix/_/w;)Z
      // 8d: iload 7
      // 8f: ifne c0
      // 92: ifeq bf
      // 95: goto 9c
      // 98: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9b: athrow
      // 9c: aload 4
      // 9e: invokeinterface org/bukkit/entity/Player.isGliding ()Z 1
      // a3: iload 7
      // a5: ifne ba
      // a8: goto af
      // ab: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ae: athrow
      // af: ifne bd
      // b2: goto b9
      // b5: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b8: athrow
      // b9: bipush 1
      // ba: goto be
      // bd: bipush 0
      // be: ireturn
      // bf: bipush 1
      // c0: ireturn
      // try (34 -> 39): 40 me/rerere/matrix/_/ls
      // try (45 -> 54): 55 me/rerere/matrix/_/ls
      // try (53 -> 59): 60 me/rerere/matrix/_/ls
      // try (62 -> 65): 65 me/rerere/matrix/_/ls
      // try (71 -> 74): 75 me/rerere/matrix/_/ls
      // try (73 -> 81): 82 me/rerere/matrix/_/ls
      // try (77 -> 85): 86 me/rerere/matrix/_/ls
   }

   public static Optional m_6_R1(long param0, @NotNull Player param2, byte param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 0
      // 01: bipush 8
      // 03: lshl
      // 04: iload 3
      // 05: i2l
      // 06: bipush 56
      // 08: lshl
      // 09: bipush 56
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic me/rerere/matrix/_/oa.a J
      // 10: lxor
      // 11: lstore 4
      // 13: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 16: istore 6
      // 18: aload 2
      // 19: iload 6
      // 1b: ifne 5b
      // 1e: sipush 31828
      // 21: ldc2_w 6026143156901783260
      // 24: lload 4
      // 26: lxor
      // 27: invokedynamic s (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/oa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 2f: pop
      // 30: invokestatic me/rerere/matrix/_/w.x ()Lme/rerere/matrix/_/w;
      // 33: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 36: if_acmpne 53
      // 39: goto 40
      // 3c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3f: athrow
      // 40: aload 2
      // 41: invokeinterface org/bukkit/entity/Player.getItemInHand ()Lorg/bukkit/inventory/ItemStack; 1
      // 46: astore 7
      // 48: lload 0
      // 49: lconst_0
      // 4a: lcmp
      // 4b: ifle 67
      // 4e: iload 6
      // 50: ifeq 67
      // 53: aload 2
      // 54: goto 5b
      // 57: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5a: athrow
      // 5b: invokeinterface org/bukkit/entity/Player.getInventory ()Lorg/bukkit/inventory/PlayerInventory; 1
      // 60: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInMainHand ()Lorg/bukkit/inventory/ItemStack; 1
      // 65: astore 7
      // 67: aload 7
      // 69: iload 6
      // 6b: ifne 88
      // 6e: invokevirtual org/bukkit/inventory/ItemStack.getType ()Lorg/bukkit/Material;
      // 71: getstatic org/bukkit/Material.AIR Lorg/bukkit/Material;
      // 74: if_acmpne 86
      // 77: goto 7e
      // 7a: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7d: athrow
      // 7e: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 81: areturn
      // 82: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 85: athrow
      // 86: aload 7
      // 88: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // 8b: areturn
      // try (15 -> 28): 29 me/rerere/matrix/_/ls
      // try (34 -> 41): 42 me/rerere/matrix/_/ls
      // try (47 -> 53): 54 me/rerere/matrix/_/ls
      // try (50 -> 58): 58 me/rerere/matrix/_/ls
   }

   public static float m_6_R1(@NotNull Player var0) {
      return Matrix.m_x_R0().m_h_R13().h().h(var0);
   }

   public static void m_6_R2(@NotNull Player var0) {
      FoliaSupport.INSTANCE.runSyncForPlayer(var0, () -> {
         var0.updateInventory();
         return Unit.INSTANCE;
      });
   }

   public static boolean x(@NotNull Player var0) {
      long var1 = a ^ 134075453104389L;
      int var3 = sb.m_6_3533();

      try {
         boolean var10000 = w.x(w.pitch);
         if (var3 != 0) {
            return var10000;
         }

         if (!var10000) {
            return m_0_3247(var0);
         }
      } catch (ls var6) {
         throw a(var6);
      }

      mk var4 = Matrix.m_x_R0().m_h_R5().h(var0.getUniqueId());

      try {
         if (var3 != 0) {
            return var4.m_2_R0(new Object[0]);
         }

         if (var4 != null) {
            return var4.m_2_R0(new Object[0]);
         }
      } catch (ls var5) {
         throw a(var5);
      }

      return m_0_3247(var0);
   }

   public static void h(@NotNull Player var0, boolean var1) {
      long var2 = a ^ 56344953166876L;
      long var4 = var2 ^ 7682095958138L;
      Matrix.m_x_R0().m_h_R13().h().m_6_2625(var0, var1, var4);
   }

   public static int m_6_R1(@NotNull Player param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: aload 0
      // 07: invokeinterface org/bukkit/entity/Player.getInventory ()Lorg/bukkit/inventory/PlayerInventory; 1
      // 0c: invokeinterface org/bukkit/inventory/PlayerInventory.getArmorContents ()[Lorg/bukkit/inventory/ItemStack; 1
      // 11: astore 4
      // 13: aload 4
      // 15: astore 5
      // 17: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1a: aload 5
      // 1c: arraylength
      // 1d: istore 6
      // 1f: bipush 0
      // 20: istore 7
      // 22: istore 3
      // 23: iload 7
      // 25: iload 6
      // 27: if_icmpge c8
      // 2a: aload 5
      // 2c: iload 7
      // 2e: aaload
      // 2f: astore 8
      // 31: iload 3
      // 32: lload 1
      // 33: lconst_0
      // 34: lcmp
      // 35: iflt c5
      // 38: ifne c4
      // 3b: aload 8
      // 3d: ifnull c1
      // 40: goto 47
      // 43: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 46: athrow
      // 47: aload 8
      // 49: lload 1
      // 4a: lconst_0
      // 4b: lcmp
      // 4c: iflt 73
      // 4f: iload 3
      // 50: ifne 73
      // 53: goto 5a
      // 56: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 59: athrow
      // 5a: invokevirtual org/bukkit/inventory/ItemStack.getType ()Lorg/bukkit/Material;
      // 5d: getstatic org/bukkit/Material.AIR Lorg/bukkit/Material;
      // 60: if_acmpeq c1
      // 63: goto 6a
      // 66: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 69: athrow
      // 6a: aload 8
      // 6c: goto 73
      // 6f: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 72: athrow
      // 73: invokevirtual org/bukkit/inventory/ItemStack.hasItemMeta ()Z
      // 76: iload 3
      // 77: lload 1
      // 78: lconst_0
      // 79: lcmp
      // 7a: iflt 9f
      // 7d: ifne 9e
      // 80: ifeq c1
      // 83: goto 8a
      // 86: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 89: athrow
      // 8a: aload 8
      // 8c: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // 8f: getstatic org/bukkit/enchantments/Enchantment.DEPTH_STRIDER Lorg/bukkit/enchantments/Enchantment;
      // 92: invokeinterface org/bukkit/inventory/meta/ItemMeta.hasEnchant (Lorg/bukkit/enchantments/Enchantment;)Z 2
      // 97: goto 9e
      // 9a: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9d: athrow
      // 9e: iload 3
      // 9f: ifne c0
      // a2: ifeq c1
      // a5: goto ac
      // a8: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ab: athrow
      // ac: aload 8
      // ae: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // b1: getstatic org/bukkit/enchantments/Enchantment.DEPTH_STRIDER Lorg/bukkit/enchantments/Enchantment;
      // b4: invokeinterface org/bukkit/inventory/meta/ItemMeta.getEnchantLevel (Lorg/bukkit/enchantments/Enchantment;)I 2
      // b9: goto c0
      // bc: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // bf: athrow
      // c0: ireturn
      // c1: iinc 7 1
      // c4: iload 3
      // c5: ifeq 23
      // c8: bipush -1
      // c9: ireturn
      // try (24 -> 32): 33 me/rerere/matrix/_/ls
      // try (30 -> 42): 43 me/rerere/matrix/_/ls
      // try (35 -> 48): 49 me/rerere/matrix/_/ls
      // try (45 -> 52): 53 me/rerere/matrix/_/ls
      // try (55 -> 63): 64 me/rerere/matrix/_/ls
      // try (62 -> 70): 71 me/rerere/matrix/_/ls
      // try (73 -> 76): 77 me/rerere/matrix/_/ls
      // try (75 -> 83): 84 me/rerere/matrix/_/ls
   }

   public static void m_h_R0(Player var0) {
      long var1 = a ^ 67099260624430L;
      int var3 = new Random().nextInt((int)e);
      int var4 = var0.getInventory().getHeldItemSlot();
      var0.getInventory().setHeldItemSlot(var3);
      FoliaSupport.INSTANCE.runDelayedSyncForPlayer(var0, () -> {
         var0.getInventory().setHeldItemSlot(var4);
         return Unit.INSTANCE;
      }, f);
   }

   public static int h(@NotNull Player param0, @NotNull Enchantment param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/oa.a J
      // 003: ldc2_w 115717587472700
      // 006: lxor
      // 007: lstore 2
      // 008: bipush 0
      // 009: istore 5
      // 00b: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00e: aload 0
      // 00f: invokeinterface org/bukkit/entity/Player.getInventory ()Lorg/bukkit/inventory/PlayerInventory; 1
      // 014: invokeinterface org/bukkit/inventory/PlayerInventory.getArmorContents ()[Lorg/bukkit/inventory/ItemStack; 1
      // 019: astore 6
      // 01b: istore 4
      // 01d: aload 6
      // 01f: arraylength
      // 020: istore 7
      // 022: bipush 0
      // 023: istore 8
      // 025: iload 8
      // 027: iload 7
      // 029: if_icmpge 0bb
      // 02c: aload 6
      // 02e: iload 8
      // 030: aaload
      // 031: astore 9
      // 033: iload 4
      // 035: ifne 101
      // 038: iload 4
      // 03a: ifne 0b6
      // 03d: goto 044
      // 040: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 043: athrow
      // 044: aload 9
      // 046: ifnull 0b3
      // 049: goto 050
      // 04c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 04f: athrow
      // 050: aload 9
      // 052: invokevirtual org/bukkit/inventory/ItemStack.hasItemMeta ()Z
      // 055: iload 4
      // 057: ifne 090
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 060: athrow
      // 061: ifeq 0b3
      // 064: goto 06b
      // 067: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06a: athrow
      // 06b: aload 9
      // 06d: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // 070: sipush 924
      // 073: ldc2_w 750229496217918489
      // 076: lload 2
      // 077: lxor
      // 078: invokedynamic s (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/oa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 080: checkcast org/bukkit/inventory/meta/ItemMeta
      // 083: aload 1
      // 084: invokeinterface org/bukkit/inventory/meta/ItemMeta.hasEnchant (Lorg/bukkit/enchantments/Enchantment;)Z 2
      // 089: goto 090
      // 08c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08f: athrow
      // 090: iload 4
      // 092: ifne 0b1
      // 095: ifeq 0b3
      // 098: goto 09f
      // 09b: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09e: athrow
      // 09f: iload 5
      // 0a1: aload 9
      // 0a3: aload 1
      // 0a4: invokevirtual org/bukkit/inventory/ItemStack.getEnchantmentLevel (Lorg/bukkit/enchantments/Enchantment;)I
      // 0a7: invokestatic java/lang/Math.max (II)I
      // 0aa: goto 0b1
      // 0ad: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b0: athrow
      // 0b1: istore 5
      // 0b3: iinc 8 1
      // 0b6: iload 4
      // 0b8: ifeq 025
      // 0bb: getstatic me/rerere/matrix/_/w.token Lme/rerere/matrix/_/w;
      // 0be: invokestatic me/rerere/matrix/_/w.t (Lme/rerere/matrix/_/w;)Z
      // 0c1: iload 4
      // 0c3: ifne 115
      // 0c6: ifeq 101
      // 0c9: goto 0d0
      // 0cc: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0cf: athrow
      // 0d0: iload 5
      // 0d2: aload 0
      // 0d3: invokeinterface org/bukkit/entity/Player.getInventory ()Lorg/bukkit/inventory/PlayerInventory; 1
      // 0d8: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInMainHand ()Lorg/bukkit/inventory/ItemStack; 1
      // 0dd: aload 1
      // 0de: invokevirtual org/bukkit/inventory/ItemStack.getEnchantmentLevel (Lorg/bukkit/enchantments/Enchantment;)I
      // 0e1: invokestatic java/lang/Math.max (II)I
      // 0e4: istore 5
      // 0e6: iload 5
      // 0e8: aload 0
      // 0e9: invokeinterface org/bukkit/entity/Player.getInventory ()Lorg/bukkit/inventory/PlayerInventory; 1
      // 0ee: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInOffHand ()Lorg/bukkit/inventory/ItemStack; 1
      // 0f3: aload 1
      // 0f4: invokevirtual org/bukkit/inventory/ItemStack.getEnchantmentLevel (Lorg/bukkit/enchantments/Enchantment;)I
      // 0f7: invokestatic java/lang/Math.max (II)I
      // 0fa: istore 5
      // 0fc: iload 4
      // 0fe: ifeq 117
      // 101: iload 5
      // 103: aload 0
      // 104: invokeinterface org/bukkit/entity/Player.getInventory ()Lorg/bukkit/inventory/PlayerInventory; 1
      // 109: invokeinterface org/bukkit/inventory/PlayerInventory.getItemInHand ()Lorg/bukkit/inventory/ItemStack; 1
      // 10e: aload 1
      // 10f: invokevirtual org/bukkit/inventory/ItemStack.getEnchantmentLevel (Lorg/bukkit/enchantments/Enchantment;)I
      // 112: invokestatic java/lang/Math.max (II)I
      // 115: istore 5
      // 117: iload 5
      // 119: ireturn
      // try (24 -> 28): 29 me/rerere/matrix/_/ls
      // try (26 -> 33): 34 me/rerere/matrix/_/ls
      // try (31 -> 40): 41 me/rerere/matrix/_/ls
      // try (36 -> 44): 45 me/rerere/matrix/_/ls
      // try (43 -> 58): 59 me/rerere/matrix/_/ls
      // try (61 -> 64): 65 me/rerere/matrix/_/ls
      // try (63 -> 72): 73 me/rerere/matrix/_/ls
      // try (79 -> 84): 85 me/rerere/matrix/_/ls
   }

   public static int m_h_R1(@NotNull Player param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: ldc2_w 119502851733170
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 3
      // 0c: getstatic me/rerere/matrix/_/w.offset Lme/rerere/matrix/_/w;
      // 0f: invokestatic me/rerere/matrix/_/w.h (Lme/rerere/matrix/_/w;)Z
      // 12: iload 3
      // 13: ifne 21
      // 16: ifeq 22
      // 19: goto 20
      // 1c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f: athrow
      // 20: bipush 0
      // 21: ireturn
      // 22: aload 0
      // 23: invokeinterface org/bukkit/entity/Player.getEquipment ()Lorg/bukkit/inventory/EntityEquipment; 1
      // 28: astore 4
      // 2a: aload 4
      // 2c: iload 3
      // 2d: ifne 46
      // 30: ifnonnull 40
      // 33: goto 3a
      // 36: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 39: athrow
      // 3a: bipush 0
      // 3b: ireturn
      // 3c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3f: athrow
      // 40: aload 0
      // 41: invokeinterface org/bukkit/entity/Player.getEquipment ()Lorg/bukkit/inventory/EntityEquipment; 1
      // 46: invokeinterface org/bukkit/inventory/EntityEquipment.getBoots ()Lorg/bukkit/inventory/ItemStack; 1
      // 4b: astore 5
      // 4d: aload 5
      // 4f: iload 3
      // 50: ifne 65
      // 53: ifnonnull 63
      // 56: goto 5d
      // 59: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5c: athrow
      // 5d: bipush 0
      // 5e: ireturn
      // 5f: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 62: athrow
      // 63: aload 5
      // 65: getstatic org/bukkit/enchantments/Enchantment.SOUL_SPEED Lorg/bukkit/enchantments/Enchantment;
      // 68: invokevirtual org/bukkit/inventory/ItemStack.getEnchantmentLevel (Lorg/bukkit/enchantments/Enchantment;)I
      // 6b: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (22 -> 28): 28 me/rerere/matrix/_/ls
      // try (34 -> 38): 39 me/rerere/matrix/_/ls
      // try (37 -> 43): 43 me/rerere/matrix/_/ls
   }

   public static boolean m_h_R2(@NotNull Player param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/oa.a J
      // 03: ldc2_w 127172601305136
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 3
      // 0c: getstatic me/rerere/matrix/_/w.pitch Lme/rerere/matrix/_/w;
      // 0f: invokestatic me/rerere/matrix/_/w.x (Lme/rerere/matrix/_/w;)Z
      // 12: iload 3
      // 13: ifne 2c
      // 16: ifeq 2b
      // 19: goto 20
      // 1c: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f: athrow
      // 20: aload 0
      // 21: invokeinterface org/bukkit/entity/Player.isGliding ()Z 1
      // 26: ireturn
      // 27: invokestatic me/rerere/matrix/_/oa.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2a: athrow
      // 2b: bipush 0
      // 2c: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (10 -> 17): 17 me/rerere/matrix/_/ls
   }

   static {
      long var10 = a ^ 106599676510700L;
      m_6_3255(18);
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var10 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[7];
      int var17 = 0;
      String var16 = "i_å\u0086\u0086\u0004É¨Ùg(\u0088Õç¬W\u0085+\u000f\"\u0013\u0007¹\u00adejï²nZ4ì'ã\u0091e\u0089\u00ad\u0012cV!T£Ø\u0003,+\u0010\u0095\nóütí\u0016\u00820éô}(\u009eúÕ\u0018?î\u000e<u\u001am+Ik;ûãÝU!B\u0090\u0084Ku¡ëÀHÝ¯ý,\"Õì&¥v¾Å¹SçoÂþ©\u0087\u009cb]?*\n\u001f\u001få\u0002Ò\u008d96«\u0081\u009fñ\u0098ûl5ÄJÓ\u0002iÁ@ßÒ\u009d\u0012öB\u001dÑ\u0085'î\u0081¼Fì9\u008f\u0015»?\u0002\tì@º\u008cöP$-Ó\u000e\u0088|\"rv\bJLä\u0091{±\u008dä{¹\u0082\u0092N`+\u001e\u0098\u0080Æv¨ú\u001c\bÇcûÇ\u0088wóÚ\u00062uE¨´ò]¨´cÙ=\u0084*ßé+";
      int var18 = "i_å\u0086\u0086\u0004É¨Ùg(\u0088Õç¬W\u0085+\u000f\"\u0013\u0007¹\u00adejï²nZ4ì'ã\u0091e\u0089\u00ad\u0012cV!T£Ø\u0003,+\u0010\u0095\nóütí\u0016\u00820éô}(\u009eúÕ\u0018?î\u000e<u\u001am+Ik;ûãÝU!B\u0090\u0084Ku¡ëÀHÝ¯ý,\"Õì&¥v¾Å¹SçoÂþ©\u0087\u009cb]?*\n\u001f\u001få\u0002Ò\u008d96«\u0081\u009fñ\u0098ûl5ÄJÓ\u0002iÁ@ßÒ\u009d\u0012öB\u001dÑ\u0085'î\u0081¼Fì9\u008f\u0015»?\u0002\tì@º\u008cöP$-Ó\u000e\u0088|\"rv\bJLä\u0091{±\u008dä{¹\u0082\u0092N`+\u001e\u0098\u0080Æv¨ú\u001c\bÇcûÇ\u0088wóÚ\u00062uE¨´ò]¨´cÙ=\u0084*ßé+"
         .length();
      char var15 = '0';
      int var22 = -1;

      label49:
      while (true) {
         String var23 = var16.substring(++var22, var22 + var15);
         byte var10001 = -1;

         while (true) {
            byte[] var20 = var12.doFinal(var23.getBytes("ISO-8859-1"));
            String var33 = a(var20).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var33;
                  if ((var22 += var15) >= var18) {
                     b = var19;
                     c = new String[7];
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var10 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var7 = 8755308457317597388L;
                     byte[] var9 = var5.doFinal(
                        new byte[]{
                           (byte)(var7 >>> 56),
                           (byte)(var7 >>> 48),
                           (byte)(var7 >>> 40),
                           (byte)(var7 >>> 32),
                           (byte)(var7 >>> 24),
                           (byte)(var7 >>> 16),
                           (byte)(var7 >>> 8),
                           (byte)var7
                        }
                     );
                     long var37 = (var9[0] & 255L) << 56
                        | (var9[1] & 255L) << 48
                        | (var9[2] & 255L) << 40
                        | (var9[3] & 255L) << 32
                        | (var9[4] & 255L) << 24
                        | (var9[5] & 255L) << 16
                        | (var9[6] & 255L) << 8
                        | var9[7] & 255L;
                     var10001 = -1;
                     e = var37;
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var10 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 1738913386425481086L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var39 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     f = var39;
                     fd_6_1594 = var0x -> var0x instanceof Player;
                     return;
                  }

                  var15 = var16.charAt(var22);
                  break;
               default:
                  var19[var17++] = var33;
                  if ((var22 += var15) < var18) {
                     var15 = var16.charAt(var22);
                     continue label49;
                  }

                  var16 = "\u0088\u000e\u009a×T\u0007\u0084ÅÇ{î{÷Ö>\u008e«þð3J\u0088Ô\u008e_QÄ\u001c\u0017g\u001b½iG1ÄVÒ\u001f¾aËÖbF¼ò«\u0085B@5\u009a| \u0000ÔÂùöP\u0011å¼\u001cä+4 \u001clÎ@3u\u001dP4áEÓçÊa\u0013/H#ð\u008c¯ìDú\rl\r0Âë\u0089\u0014ß\u0003ÉJ\u0086£p\u009dxÆu\u0002¸½Ü3\u008d\u008f\u0001\u0012¼Þ\u008eÒ`#8M4¯\u001c\u0014íÔT";
                  var18 = "\u0088\u000e\u009a×T\u0007\u0084ÅÇ{î{÷Ö>\u008e«þð3J\u0088Ô\u008e_QÄ\u001c\u0017g\u001b½iG1ÄVÒ\u001f¾aËÖbF¼ò«\u0085B@5\u009a| \u0000ÔÂùöP\u0011å¼\u001cä+4 \u001clÎ@3u\u001dP4áEÓçÊa\u0013/H#ð\u008c¯ìDú\rl\r0Âë\u0089\u0014ß\u0003ÉJ\u0086£p\u009dxÆu\u0002¸½Ü3\u008d\u008f\u0001\u0012¼Þ\u008eÒ`#8M4¯\u001c\u0014íÔT"
                     .length();
                  var15 = 'H';
                  var22 = -1;
            }

            var23 = var16.substring(++var22, var22 + var15);
            var10001 = 0;
         }
      }
   }

   public static void m_6_3255(int var0) {
      fd_2_1595 = var0;
   }

   public static int m_2_3256() {
      return fd_2_1595;
   }

   public static int m_6_3257() {
      int var0 = m_2_3256();

      try {
         return var0 == 0 ? 38 : 0;
      } catch (ls var1) {
         throw a(var1);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 911;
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
            throw new RuntimeException("me/rerere/matrix/_/oa", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/oa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
