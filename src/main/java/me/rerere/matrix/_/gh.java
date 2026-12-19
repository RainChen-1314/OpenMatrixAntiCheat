package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.util.UUID;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_4U_209;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public final class gh implements Listener {
   @NotNull
   public static final gh angle = new gh();
   @NotNull
   private static final HashMap fd_6_1307 = new HashMap();
   private static Matrix[] fd_2_1308;
   private static final long a = aq.a(-7426916873415674378L, -2803496132243570916L, MethodHandles.lookup().lookupClass()).a(115531641302242L);

   static {
      Matrix[] var10000 = new Matrix[1];
      m_6_2778(var10000);
   }

   public final void m_6_R0(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: pop
      // 02: getstatic me/rerere/matrix/_/gh.a J
      // 05: ldc2_w 128511039856254
      // 08: lxor
      // 09: lstore 2
      // 0a: getstatic me/rerere/matrix/_/gh.fd_6_1307 Ljava/util/HashMap;
      // 0d: checkcast java/util/Map
      // 10: astore 5
      // 12: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 15: bipush 0
      // 16: istore 6
      // 18: istore 4
      // 1a: aload 5
      // 1c: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 21: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 26: astore 7
      // 28: aload 7
      // 2a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2f: ifeq 89
      // 32: aload 7
      // 34: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 39: checkcast java/util/Map$Entry
      // 3c: astore 8
      // 3e: aload 8
      // 40: astore 9
      // 42: bipush 0
      // 43: istore 10
      // 45: aload 9
      // 47: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 4c: checkcast java/util/UUID
      // 4f: astore 11
      // 51: iload 4
      // 53: ifne 90
      // 56: iload 4
      // 58: ifne 7e
      // 5b: goto 62
      // 5e: invokestatic me/rerere/matrix/_/gh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 61: athrow
      // 62: aload 11
      // 64: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/util/UUID;)Lorg/bukkit/entity/Player;
      // 67: dup
      // 68: ifnull 81
      // 6b: goto 72
      // 6e: invokestatic me/rerere/matrix/_/gh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 71: athrow
      // 72: invokeinterface org/bukkit/entity/Player.closeInventory ()V 1
      // 77: goto 7e
      // 7a: invokestatic me/rerere/matrix/_/gh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7d: athrow
      // 7e: goto 82
      // 81: pop
      // 82: nop
      // 83: nop
      // 84: iload 4
      // 86: ifeq 28
      // 89: nop
      // 8a: getstatic me/rerere/matrix/_/gh.fd_6_1307 Ljava/util/HashMap;
      // 8d: invokevirtual java/util/HashMap.clear ()V
      // 90: return
      // try (32 -> 36): 37 me/rerere/matrix/_/ls
      // try (34 -> 43): 44 me/rerere/matrix/_/ls
      // try (39 -> 47): 48 me/rerere/matrix/_/ls
   }

   public final void m_6_2773(@NotNull UUID var1) {
      fd_6_1307.remove(var1);
   }

   @EventHandler
   public final void m_6_2774(@NotNull InventoryClickEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/gh.a J
      // 03: ldc2_w 30814783647760
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 16102526933852
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 65241095126928
      // 14: lxor
      // 15: dup2
      // 16: bipush 8
      // 18: lushr
      // 19: lstore 6
      // 1b: dup2
      // 1c: bipush 56
      // 1e: lshl
      // 1f: bipush 56
      // 21: lushr
      // 22: l2i
      // 23: istore 8
      // 25: pop2
      // 26: pop2
      // 27: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 2a: istore 9
      // 2c: aload 0
      // 2d: aload 1
      // 2e: invokevirtual org/bukkit/event/inventory/InventoryClickEvent.getWhoClicked ()Lorg/bukkit/entity/HumanEntity;
      // 31: invokeinterface org/bukkit/entity/HumanEntity.getUniqueId ()Ljava/util/UUID; 1
      // 36: bipush 1
      // 37: anewarray 4
      // 3a: dup_x1
      // 3b: swap
      // 3c: bipush 0
      // 3d: swap
      // 3e: aastore
      // 3f: invokespecial me/rerere/matrix/_/gh.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_4U_209;
      // 42: dup
      // 43: ifnonnull 4c
      // 46: pop
      // 47: return
      // 48: invokestatic me/rerere/matrix/_/gh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4b: athrow
      // 4c: astore 10
      // 4e: aload 10
      // 50: aload 1
      // 51: iload 9
      // 53: ifeq 79
      // 56: invokevirtual org/bukkit/event/inventory/InventoryClickEvent.getClickedInventory ()Lorg/bukkit/inventory/Inventory;
      // 59: lload 4
      // 5b: dup2_x1
      // 5c: pop2
      // 5d: invokevirtual me/rerere/matrix/C__/C_4U_209.m_6_1812 (JLorg/bukkit/inventory/Inventory;)Z
      // 60: ifeq 81
      // 63: goto 6a
      // 66: invokestatic me/rerere/matrix/_/gh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 69: athrow
      // 6a: aload 1
      // 6b: bipush 1
      // 6c: invokevirtual org/bukkit/event/inventory/InventoryClickEvent.setCancelled (Z)V
      // 6f: aload 10
      // 71: aload 1
      // 72: goto 79
      // 75: invokestatic me/rerere/matrix/_/gh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 78: athrow
      // 79: lload 6
      // 7b: iload 8
      // 7d: i2b
      // 7e: invokevirtual me/rerere/matrix/C__/C_4U_209.m_6_1804 (Lorg/bukkit/event/inventory/InventoryClickEvent;JB)V
      // 81: return
      // try (27 -> 43): 43 me/rerere/matrix/_/ls
      // try (46 -> 56): 57 me/rerere/matrix/_/ls
      // try (50 -> 64): 65 me/rerere/matrix/_/ls
   }

   public final void m_6_2775(@NotNull UUID var1, @NotNull C_4U_209 var2) {
      fd_6_1307.put(var1, var2);
   }

   @EventHandler
   public final void m_6_2776(@NotNull InventoryCloseEvent var1) {
      long var2 = a ^ 15110031595001L;
      long var4 = var2 ^ 34212053696181L;

      C_4U_209 var10000;
      try {
         var10000 = this.m_6_R1(new Object[]{var1.getPlayer().getUniqueId()});
         if (var10000 == null) {
            return;
         }
      } catch (ls var8) {
         throw a(var8);
      }

      C_4U_209 var6 = var10000;

      try {
         if (var6.m_6_1812(var4, var1.getInventory())) {
            this.m_6_2773(var1.getPlayer().getUniqueId());
         }
      } catch (ls var7) {
         throw a(var7);
      }
   }

   @EventHandler
   public final void m_6_2777(@NotNull PlayerQuitEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/gh.a J
      // 03: ldc2_w 18538379942340
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: aload 1
      // 0f: invokevirtual org/bukkit/event/player/PlayerQuitEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 12: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 17: iload 4
      // 19: ifne 44
      // 1c: bipush 1
      // 1d: anewarray 4
      // 20: dup_x1
      // 21: swap
      // 22: bipush 0
      // 23: swap
      // 24: aastore
      // 25: invokespecial me/rerere/matrix/_/gh.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_4U_209;
      // 28: dup
      // 29: ifnonnull 39
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/_/gh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 32: athrow
      // 33: pop
      // 34: return
      // 35: invokestatic me/rerere/matrix/_/gh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38: athrow
      // 39: pop
      // 3a: aload 0
      // 3b: aload 1
      // 3c: invokevirtual org/bukkit/event/player/PlayerQuitEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 3f: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 44: invokevirtual me/rerere/matrix/_/gh.m_6_2773 (Ljava/util/UUID;)V
      // 47: return
      // try (6 -> 22): 23 me/rerere/matrix/_/ls
      // try (12 -> 27): 27 me/rerere/matrix/_/ls
   }

   public static void m_6_2778(Matrix[] var0) {
      fd_2_1308 = var0;
   }

   public static Matrix[] m_6_2779() {
      return fd_2_1308;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
