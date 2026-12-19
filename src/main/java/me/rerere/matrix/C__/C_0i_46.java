package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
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
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.JvmInline;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

@JvmInline
public final class C_0i_46 {
   @NotNull
   private final ItemStack fd_6_114;
   private static String fd_2_115;
   private static final long a = aq.a(4071704875488807099L, 8105510882846626148L, MethodHandles.lookup().lookupClass()).a(29743698802447L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   @NotNull
   public static ItemStack m_6_422(@NotNull ItemStack var0) {
      return var0;
   }

   @NotNull
   public static final String m_2_R0(Object[] param0) {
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
      // 04: checkcast org/bukkit/inventory/ItemStack
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic me/rerere/matrix/C__/C_0i_46.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1c: istore 4
      // 1e: aload 3
      // 1f: iload 4
      // 21: ifne 4b
      // 24: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // 27: dup
      // 28: ifnull 42
      // 2b: goto 32
      // 2e: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 31: athrow
      // 32: invokeinterface org/bukkit/inventory/meta/ItemMeta.getDisplayName ()Ljava/lang/String; 1
      // 37: dup
      // 38: ifnonnull 51
      // 3b: goto 42
      // 3e: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 41: athrow
      // 42: pop
      // 43: aload 3
      // 44: goto 4b
      // 47: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4a: athrow
      // 4b: invokevirtual org/bukkit/inventory/ItemStack.getType ()Lorg/bukkit/Material;
      // 4e: invokevirtual org/bukkit/Material.name ()Ljava/lang/String;
      // 51: areturn
      // try (19 -> 25): 26 me/rerere/matrix/_/ls
      // try (22 -> 31): 32 me/rerere/matrix/_/ls
      // try (28 -> 36): 37 me/rerere/matrix/_/ls
   }

   public static final boolean m_2_R1(Object[] var0) {
      ItemStack var2 = (ItemStack)var0[0];
      ItemStack var1 = (ItemStack)var0[1];
      return Intrinsics.areEqual(var2, var1);
   }

   @NotNull
   public static final ItemStack m_6_428(long param0, ItemStack param2, @NotNull String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0i_46.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: lload 0
      // 07: dup2
      // 08: ldc2_w 96778710893795
      // 0b: lxor
      // 0c: lstore 4
      // 0e: pop2
      // 0f: bipush 0
      // 10: istore 7
      // 12: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 15: aload 2
      // 16: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // 19: astore 8
      // 1b: istore 6
      // 1d: aload 8
      // 1f: dup
      // 20: ifnull ae
      // 23: astore 9
      // 25: bipush 0
      // 26: istore 10
      // 28: aload 9
      // 2a: iload 6
      // 2c: ifeq a1
      // 2f: aload 9
      // 31: invokeinterface org/bukkit/inventory/meta/ItemMeta.getLore ()Ljava/util/List; 1
      // 36: dup
      // 37: ifnull 99
      // 3a: goto 41
      // 3d: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 40: athrow
      // 41: astore 11
      // 43: aload 11
      // 45: astore 12
      // 47: astore 13
      // 49: bipush 0
      // 4a: istore 14
      // 4c: aload 12
      // 4e: aload 3
      // 4f: bipush 0
      // 50: bipush 1
      // 51: aconst_null
      // 52: lload 4
      // 54: bipush 5
      // 55: anewarray 4
      // 58: dup_x2
      // 59: dup_x2
      // 5a: pop
      // 5b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e: bipush 4
      // 5f: swap
      // 60: aastore
      // 61: dup_x1
      // 62: swap
      // 63: bipush 3
      // 64: swap
      // 65: aastore
      // 66: dup_x1
      // 67: swap
      // 68: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6b: bipush 2
      // 6c: swap
      // 6d: aastore
      // 6e: dup_x1
      // 6f: swap
      // 70: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 73: bipush 1
      // 74: swap
      // 75: aastore
      // 76: dup_x1
      // 77: swap
      // 78: bipush 0
      // 79: swap
      // 7a: aastore
      // 7b: invokestatic me/rerere/matrix/C__/C_4c_218.m_6_R1 ([Ljava/lang/Object;)Ljava/lang/String;
      // 7e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 83: pop
      // 84: nop
      // 85: iload 6
      // 87: ifeq ab
      // 8a: aload 13
      // 8c: aload 11
      // 8e: dup
      // 8f: ifnonnull a5
      // 92: goto 99
      // 95: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 98: athrow
      // 99: pop
      // 9a: goto a1
      // 9d: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a0: athrow
      // a1: aload 3
      // a2: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
      // a5: invokeinterface org/bukkit/inventory/meta/ItemMeta.setLore (Ljava/util/List;)V 2
      // aa: nop
      // ab: goto af
      // ae: pop
      // af: aload 2
      // b0: aload 8
      // b2: invokevirtual org/bukkit/inventory/ItemStack.setItemMeta (Lorg/bukkit/inventory/meta/ItemMeta;)Z
      // b5: pop
      // b6: nop
      // b7: aload 2
      // b8: areturn
      // try (23 -> 30): 31 me/rerere/matrix/_/ls
      // try (39 -> 86): 87 me/rerere/matrix/_/ls
      // try (82 -> 90): 91 me/rerere/matrix/_/ls
   }

   @Override
   public boolean equals(Object var1) {
      long var2 = a ^ 27655678412799L;
      long var4 = var2 ^ 117281168093923L;
      ItemStack var10001 = this.fd_6_114;
      return m_6_R2(new Object[]{var4, var10001, var1});
   }

   public static final short m_6_R0(Object[] var0) {
      ItemStack var1 = (ItemStack)var0[0];
      return var1.getDurability();
   }

   @NotNull
   public static final ItemStack m_6_436(long param0, ItemStack param2, @Nullable Player param3, byte param4) {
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
      // 04: iload 4
      // 06: i2l
      // 07: bipush 56
      // 09: lshl
      // 0a: bipush 56
      // 0c: lushr
      // 0d: lor
      // 0e: getstatic me/rerere/matrix/C__/C_0i_46.a J
      // 11: lxor
      // 12: lstore 5
      // 14: bipush 0
      // 15: istore 8
      // 17: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1a: aload 2
      // 1b: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // 1e: astore 9
      // 20: istore 7
      // 22: aload 9
      // 24: dup
      // 25: ifnull c7
      // 28: astore 10
      // 2a: bipush 0
      // 2b: istore 11
      // 2d: lload 0
      // 2e: lconst_0
      // 2f: lcmp
      // 30: iflt 99
      // 33: iload 7
      // 35: ifne 99
      // 38: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 3b: getstatic me/rerere/matrix/_/w.pitch Lme/rerere/matrix/_/w;
      // 3e: invokevirtual me/rerere/matrix/_/q.h (Lme/rerere/matrix/_/w;)Z
      // 41: ifeq 7f
      // 44: goto 4b
      // 47: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4a: athrow
      // 4b: aload 10
      // 4d: sipush 6588
      // 50: ldc2_w 6327941639803089623
      // 53: lload 5
      // 55: lxor
      // 56: invokedynamic q (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0i_46.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 5e: aload 10
      // 60: checkcast org/bukkit/inventory/meta/SkullMeta
      // 63: aload 3
      // 64: checkcast org/bukkit/OfflinePlayer
      // 67: invokeinterface org/bukkit/inventory/meta/SkullMeta.setOwningPlayer (Lorg/bukkit/OfflinePlayer;)Z 2
      // 6c: pop
      // 6d: lload 0
      // 6e: lconst_0
      // 6f: lcmp
      // 70: ifle c4
      // 73: iload 7
      // 75: ifeq c3
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7e: athrow
      // 7f: aload 10
      // 81: sipush 29320
      // 84: ldc2_w 923364485388949985
      // 87: lload 5
      // 89: lxor
      // 8a: invokedynamic q (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0i_46.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 92: goto 99
      // 95: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 98: athrow
      // 99: aload 10
      // 9b: checkcast org/bukkit/inventory/meta/SkullMeta
      // 9e: iload 7
      // a0: ifne bc
      // a3: aload 3
      // a4: dup
      // a5: ifnull bb
      // a8: goto af
      // ab: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ae: athrow
      // af: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // b4: goto bd
      // b7: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ba: athrow
      // bb: pop
      // bc: aconst_null
      // bd: invokeinterface org/bukkit/inventory/meta/SkullMeta.setOwner (Ljava/lang/String;)Z 2
      // c2: pop
      // c3: nop
      // c4: goto c8
      // c7: pop
      // c8: aload 2
      // c9: aload 9
      // cb: invokevirtual org/bukkit/inventory/ItemStack.setItemMeta (Lorg/bukkit/inventory/meta/ItemMeta;)Z
      // ce: pop
      // cf: nop
      // d0: aload 2
      // d1: areturn
      // try (26 -> 36): 37 me/rerere/matrix/_/ls
      // try (32 -> 58): 59 me/rerere/matrix/_/ls
      // try (39 -> 68): 69 me/rerere/matrix/_/ls
      // try (71 -> 78): 79 me/rerere/matrix/_/ls
      // try (75 -> 83): 83 me/rerere/matrix/_/ls
   }

   public static final void m_6_R1(Object[] var0) {
      ItemStack var2 = (ItemStack)var0[0];
      int var1 = (Integer)var0[1];
      var2.setDurability((short)var1);
   }

   public static boolean m_6_R2(Object[] param0) {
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
      // 0e: checkcast org/bukkit/inventory/ItemStack
      // 11: astore 1
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast java/lang/Object
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic me/rerere/matrix/C__/C_0i_46.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 24: istore 5
      // 26: aload 4
      // 28: instanceof me/rerere/matrix/C__/C_0i_46
      // 2b: iload 5
      // 2d: ifeq 51
      // 30: ifne 40
      // 33: goto 3a
      // 36: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 39: athrow
      // 3a: bipush 0
      // 3b: ireturn
      // 3c: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3f: athrow
      // 40: aload 4
      // 42: checkcast me/rerere/matrix/C__/C_0i_46
      // 45: bipush 0
      // 46: anewarray 4
      // 49: invokevirtual me/rerere/matrix/C__/C_0i_46.m_2_R3 ([Ljava/lang/Object;)Lorg/bukkit/inventory/ItemStack;
      // 4c: aload 1
      // 4d: swap
      // 4e: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 51: iload 5
      // 53: ifeq 67
      // 56: ifne 66
      // 59: goto 60
      // 5c: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5f: athrow
      // 60: bipush 0
      // 61: ireturn
      // 62: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 65: athrow
      // 66: bipush 1
      // 67: ireturn
      // try (24 -> 29): 30 me/rerere/matrix/_/ls
      // try (28 -> 34): 34 me/rerere/matrix/_/ls
      // try (44 -> 47): 48 me/rerere/matrix/_/ls
      // try (46 -> 52): 52 me/rerere/matrix/_/ls
   }

   public static String m_6_R3(Object[] var0) {
      long var2 = (Long)var0[0];
      ItemStack var1 = (ItemStack)var0[1];
      var2 = a ^ var2;
      long var4 = var2 ^ 93250376647115L;
      return m_0_442(new Object[]{var1, var4});
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @NotNull
   public static final ItemStack m_6_437(ItemStack var0, long var1, @NotNull List var3, byte var4) {
      ItemMeta var11;
      long var5 = (var1 << 8 | (long)var4 << 56 >>> 56) ^ a;
      long var7 = var5 ^ 100488112639261L;
      boolean var10 = false;
      int var10000 = sb.m_6_3533();
      var11 = var0.getItemMeta();
      int var9 = var10000;
      label42:
      if (var11 != null) {
         ItemMeta var12 = var11;
         boolean var13 = false;
         Iterable var14 = var3;
         ItemMeta var15 = var12;
         boolean var16 = false;
         Iterable var17 = var14;
         var var18 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, (int)e));
         boolean var19 = false;

         label39:
         for (Object var21 : var17) {
            String var22 = (String)var21;
            ArrayList var23 = var18;
            boolean var24 = false;

            try {
               Object[] var10006 = new Object[]{null, null, null, null, var7};
               var10006[2] = 1;
               var10006[1] = 0;
               var10006[0] = var22;
               var23.add(C_4c_218.m_6_R1(var10006));
            } catch (ls var25) {
               throw a(var25);
            }

            while (true) {
               try {
                  var10000 = var9;
                  if (var4 < 0) {
                     if (var9 != 0) {
                        break label42;
                     }

                     var10000 = var9;
                  }

                  if (var10000 == 0) {
                     break;
                  }
               } catch (ls var26) {
                  throw a(var26);
               }

               if (var4 <= 0) {
                  break label39;
               }
            }
         }

         var15.setLore(var18);
      }

      var0.setItemMeta(var11);
      return var0;
   }

   public static final void m_2_R2(Object[] var0) {
      ItemStack var2 = (ItemStack)var0[0];
      int var1 = (Integer)var0[1];
      var2.setAmount(var1);
   }

   @Override
   public String toString() {
      long var1 = a ^ 15577550860288L;
      long var3 = var1 ^ 73070434292900L;
      ItemStack var10001 = this.fd_6_114;
      return m_6_R3(new Object[]{var3, var10001});
   }

   @NotNull
   public static final ItemStack m_6_438(ItemStack param0, long param1, @NotNull Function1 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0i_46.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: bipush 0
      // 07: istore 5
      // 09: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0c: aload 0
      // 0d: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // 10: astore 6
      // 12: istore 4
      // 14: aload 6
      // 16: iload 4
      // 18: ifeq 34
      // 1b: dup
      // 1c: ifnull 38
      // 1f: goto 26
      // 22: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 25: athrow
      // 26: aload 3
      // 27: swap
      // 28: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2d: goto 34
      // 30: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 33: athrow
      // 34: pop
      // 35: goto 39
      // 38: pop
      // 39: aload 0
      // 3a: aload 6
      // 3c: invokevirtual org/bukkit/inventory/ItemStack.setItemMeta (Lorg/bukkit/inventory/meta/ItemMeta;)Z
      // 3f: pop
      // 40: aload 0
      // 41: areturn
      // try (11 -> 16): 17 me/rerere/matrix/_/ls
      // try (14 -> 22): 23 me/rerere/matrix/_/ls
   }

   public static int m_6_R4(Object[] var0) {
      ItemStack var1 = (ItemStack)var0[0];
      return var1.hashCode();
   }

   @NotNull
   public static final ItemStack m_6_439(ItemStack var0, @NotNull Enchantment var1, int var2) {
      var0.addUnsafeEnchantment(var1, var2);
      return var0;
   }

   public static final int m_2_R4(Object[] var0) {
      ItemStack var1 = (ItemStack)var0[0];
      return var1.getAmount();
   }

   public static final void m_6_440(ItemStack var0, long var1, @NotNull String var3) {
      var1 = a ^ var1;
      long var4 = var1 ^ 56348649530366L;
      boolean var6 = false;
      ItemMeta var7 = var0.getItemMeta();
      if (var7 != null) {
         ItemMeta var8 = var7;
         boolean var9 = false;
         Object[] var10007 = new Object[]{null, null, null, null, var4};
         var10007[2] = 1;
         var10007[1] = 0;
         var10007[0] = var3;
         var8.setDisplayName(C_4c_218.m_6_R1(var10007));
      }

      var0.setItemMeta(var7);
   }

   @Override
   public int hashCode() {
      return m_6_R4(new Object[]{this.fd_6_114});
   }

   @NotNull
   public static final ItemStack m_2_441(long param0, ItemStack param2, @NotNull List param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0i_46.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: lload 0
      // 07: dup2
      // 08: ldc2_w 64116769574161
      // 0b: lxor
      // 0c: lstore 4
      // 0e: pop2
      // 0f: bipush 0
      // 10: istore 7
      // 12: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 15: aload 2
      // 16: invokevirtual org/bukkit/inventory/ItemStack.getItemMeta ()Lorg/bukkit/inventory/meta/ItemMeta;
      // 19: astore 8
      // 1b: istore 6
      // 1d: aload 8
      // 1f: dup
      // 20: ifnull ae
      // 23: astore 9
      // 25: bipush 0
      // 26: istore 10
      // 28: aload 9
      // 2a: iload 6
      // 2c: ifeq a4
      // 2f: aload 9
      // 31: invokeinterface org/bukkit/inventory/meta/ItemMeta.getLore ()Ljava/util/List; 1
      // 36: dup
      // 37: ifnull 9c
      // 3a: goto 41
      // 3d: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 40: athrow
      // 41: astore 11
      // 43: aload 11
      // 45: astore 12
      // 47: astore 13
      // 49: bipush 0
      // 4a: istore 14
      // 4c: aload 12
      // 4e: aload 3
      // 4f: bipush 0
      // 50: lload 4
      // 52: bipush 1
      // 53: aconst_null
      // 54: bipush 5
      // 55: anewarray 4
      // 58: dup_x1
      // 59: swap
      // 5a: bipush 4
      // 5b: swap
      // 5c: aastore
      // 5d: dup_x1
      // 5e: swap
      // 5f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 62: bipush 3
      // 63: swap
      // 64: aastore
      // 65: dup_x2
      // 66: dup_x2
      // 67: pop
      // 68: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6b: bipush 2
      // 6c: swap
      // 6d: aastore
      // 6e: dup_x1
      // 6f: swap
      // 70: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 73: bipush 1
      // 74: swap
      // 75: aastore
      // 76: dup_x1
      // 77: swap
      // 78: bipush 0
      // 79: swap
      // 7a: aastore
      // 7b: invokestatic me/rerere/matrix/C__/C_4c_218.m_6_R0 ([Ljava/lang/Object;)Ljava/util/List;
      // 7e: checkcast java/util/Collection
      // 81: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 86: pop
      // 87: nop
      // 88: iload 6
      // 8a: ifeq ab
      // 8d: aload 13
      // 8f: aload 11
      // 91: dup
      // 92: ifnonnull a5
      // 95: goto 9c
      // 98: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9b: athrow
      // 9c: pop
      // 9d: goto a4
      // a0: invokestatic me/rerere/matrix/C__/C_0i_46.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a3: athrow
      // a4: aload 3
      // a5: invokeinterface org/bukkit/inventory/meta/ItemMeta.setLore (Ljava/util/List;)V 2
      // aa: nop
      // ab: goto af
      // ae: pop
      // af: aload 2
      // b0: aload 8
      // b2: invokevirtual org/bukkit/inventory/ItemStack.setItemMeta (Lorg/bukkit/inventory/meta/ItemMeta;)Z
      // b5: pop
      // b6: nop
      // b7: aload 2
      // b8: areturn
      // try (23 -> 30): 31 me/rerere/matrix/_/ls
      // try (39 -> 87): 88 me/rerere/matrix/_/ls
      // try (83 -> 91): 92 me/rerere/matrix/_/ls
   }

   @NotNull
   public final ItemStack m_6_R6(Object[] var1) {
      return this.fd_6_114;
   }

   public static void m_6_443(String var0) {
      fd_2_115 = var0;
   }

   public static String m_6_444() {
      return fd_2_115;
   }

   static {
      m_6_443(null);
      long var5 = a ^ 7541204123801L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "~\u0003Ï\n\u0086rÕOÚ\u009b\u0087b×\u0083\u00adp\u00adãâÝíS\u0000\u0015û[s9u\u008fú[D}U\u0081Ã\u0007q\u0084Daª\u0094\u0012K\u009fÑ6À±WÙ\u0085W\u0014¤3>x\u008e³\u0082Û´«Ù\u0083ÍZ(\u00117îWqyt8Ü\u0018Hã¸±+\u0089»6lPÎ×ÓÅ©m¯L\u000fDÃ!Øª\u0097å\u009f\fc\u009b\u0086\u0096ÎTÔ\u001f·:ô\"\u001bçÂcm*\u0083(ûï\u009dY¤Ø\u0013\u001e¯g¿¢P¯iLx\u00992$<Ù\u009c}ñ\u009aod º8^\u0084Â'õ?j\\¼\u0080\u0091IÿÄ+Ñ7Ãb\u0005Ö\u009eÆ*³@õÁ\u0096Mµ\u000f\u0010\u009f\u00986\u0011¶3\u009e\b\u0094û\u0094\u008b\u0019µmÜïÞÑ*V\u0006\u0080î/èÔ\u009b\ty\u009c]ÀKm\u001a\u0085µÌjò\u0013\u0006\u009eð½Ì ®²:xGU\u000e<z\b\u0095î#Ë\u009a\u009c\u0084\u0000øä^ìÀMÖ^År*Ü\u0019ÈW]ÖÔ0¹5\u000fS'äÆ]§{Ü¡\u009aÝ¿\u0003_õîu";
      int var13 = "~\u0003Ï\n\u0086rÕOÚ\u009b\u0087b×\u0083\u00adp\u00adãâÝíS\u0000\u0015û[s9u\u008fú[D}U\u0081Ã\u0007q\u0084Daª\u0094\u0012K\u009fÑ6À±WÙ\u0085W\u0014¤3>x\u008e³\u0082Û´«Ù\u0083ÍZ(\u00117îWqyt8Ü\u0018Hã¸±+\u0089»6lPÎ×ÓÅ©m¯L\u000fDÃ!Øª\u0097å\u009f\fc\u009b\u0086\u0096ÎTÔ\u001f·:ô\"\u001bçÂcm*\u0083(ûï\u009dY¤Ø\u0013\u001e¯g¿¢P¯iLx\u00992$<Ù\u009c}ñ\u009aod º8^\u0084Â'õ?j\\¼\u0080\u0091IÿÄ+Ñ7Ãb\u0005Ö\u009eÆ*³@õÁ\u0096Mµ\u000f\u0010\u009f\u00986\u0011¶3\u009e\b\u0094û\u0094\u008b\u0019µmÜïÞÑ*V\u0006\u0080î/èÔ\u009b\ty\u009c]ÀKm\u001a\u0085µÌjò\u0013\u0006\u009eð½Ì ®²:xGU\u000e<z\b\u0095î#Ë\u009a\u009c\u0084\u0000øä^ìÀMÖ^År*Ü\u0019ÈW]ÖÔ0¹5\u000fS'äÆ]§{Ü¡\u009aÝ¿\u0003_õîu"
         .length();
      char var10 = 128;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new String[3];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -3992274013491947467L;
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
            long var23 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            e = var23;
            return;
         }

         var10 = var11.charAt(var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1047;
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
            throw new RuntimeException("me/rerere/matrix/_/0i", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0i" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
