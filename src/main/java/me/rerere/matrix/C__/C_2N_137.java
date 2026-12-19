package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class C_2N_137 {
   private static final long a = aq.a(4557448796576994213L, -7959327893261769588L, MethodHandles.lookup().lookupClass()).a(219426444811092L);

   @NotNull
   public static final ItemStack m_6_1212(long param0, @Nullable ItemStack param2, @NotNull Function1 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_2N_137.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 09: istore 4
      // 0b: bipush 0
      // 0c: istore 5
      // 0e: aload 2
      // 0f: iload 4
      // 11: ifeq 34
      // 14: dup
      // 15: ifnonnull 31
      // 18: goto 1f
      // 1b: invokestatic me/rerere/matrix/C__/C_2N_137.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e: athrow
      // 1f: pop
      // 20: new org/bukkit/inventory/ItemStack
      // 23: dup
      // 24: getstatic org/bukkit/Material.AIR Lorg/bukkit/Material;
      // 27: invokespecial org/bukkit/inventory/ItemStack.<init> (Lorg/bukkit/Material;)V
      // 2a: goto 31
      // 2d: invokestatic me/rerere/matrix/C__/C_2N_137.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 30: athrow
      // 31: invokestatic me/rerere/matrix/C__/C_0i_46.m_6_422 (Lorg/bukkit/inventory/ItemStack;)Lorg/bukkit/inventory/ItemStack;
      // 34: astore 6
      // 36: aload 3
      // 37: aload 6
      // 39: bipush 1
      // 3a: anewarray 4
      // 3d: dup_x1
      // 3e: swap
      // 3f: bipush 0
      // 40: swap
      // 41: aastore
      // 42: invokestatic me/rerere/matrix/C__/C_0i_46.m_6_R5 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_0i_46;
      // 45: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 4a: pop
      // 4b: aload 6
      // 4d: areturn
      // try (8 -> 13): 14 me/rerere/matrix/_/ls
      // try (11 -> 21): 22 me/rerere/matrix/_/ls
   }

   @NotNull
   public static final ItemStack m_6_1213(@NotNull Material var0, @NotNull Function1 var1) {
      boolean var2 = false;
      ItemStack var3 = C_0i_46.m_6_422(new ItemStack(var0));
      var1.invoke(C_0i_46.m_6_R5(new Object[]{var3}));
      return var3;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
