package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;

public final class C_0t_57 extends C_0n_51 implements Listener {
   @NotNull
   private final HashMap fd_7_144;
   @NotNull
   private final HashSet fd_3_145;
   @NotNull
   private final HashMap fd_9_146;
   @NotNull
   private final HashMap fd_8_147;
   @Nullable
   private final List fd_6y_148;
   private static final long a = aq.a(8903347186572080024L, -8313275275029223470L, MethodHandles.lookup().lookupClass()).a(144241362480829L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;

   @EventHandler(priority = EventPriority.HIGHEST)
   public final void m_6_507(@NotNull EntityDamageByEntityEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0t_57.a J
      // 03: ldc2_w 52480924605697
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: invokevirtual org/bukkit/event/entity/EntityDamageByEntityEvent.getDamager ()Lorg/bukkit/entity/Entity;
      // 0c: astore 5
      // 0e: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 11: aload 5
      // 13: invokeinterface org/bukkit/entity/Entity.getUniqueId ()Ljava/util/UUID; 1
      // 18: astore 6
      // 1a: istore 4
      // 1c: aload 5
      // 1e: instanceof org/bukkit/entity/Player
      // 21: iload 4
      // 23: ifeq 51
      // 26: ifeq b7
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f: athrow
      // 30: aload 0
      // 31: getfield me/rerere/matrix/C__/C_0t_57.fd_8_147 Ljava/util/HashMap;
      // 34: checkcast java/util/Map
      // 37: iload 4
      // 39: ifeq 64
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 42: athrow
      // 43: aload 6
      // 45: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: ifeq b7
      // 54: aload 0
      // 55: getfield me/rerere/matrix/C__/C_0t_57.fd_8_147 Ljava/util/HashMap;
      // 58: aload 6
      // 5a: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 5d: goto 64
      // 60: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 63: athrow
      // 64: checkcast java/lang/Long
      // 67: dup
      // 68: ifnull 75
      // 6b: invokevirtual java/lang/Long.longValue ()J
      // 6e: goto 77
      // 71: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 74: athrow
      // 75: pop
      // 76: return
      // 77: lstore 7
      // 79: iload 4
      // 7b: ifeq a1
      // 7e: invokestatic java/lang/System.currentTimeMillis ()J
      // 81: lload 7
      // 83: lcmp
      // 84: ifgt a6
      // 87: goto 8e
      // 8a: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8d: athrow
      // 8e: aload 1
      // 8f: aload 1
      // 90: invokevirtual org/bukkit/event/entity/EntityDamageByEntityEvent.getDamage ()D
      // 93: ldc2_w 0.1
      // 96: dmul
      // 97: invokevirtual org/bukkit/event/entity/EntityDamageByEntityEvent.setDamage (D)V
      // 9a: goto a1
      // 9d: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a0: athrow
      // a1: iload 4
      // a3: ifne b7
      // a6: aload 0
      // a7: getfield me/rerere/matrix/C__/C_0t_57.fd_8_147 Ljava/util/HashMap;
      // aa: aload 6
      // ac: invokevirtual java/util/HashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // af: pop
      // b0: goto b7
      // b3: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b6: athrow
      // b7: return
      // try (12 -> 17): 18 me/rerere/matrix/_/ls
      // try (16 -> 25): 26 me/rerere/matrix/_/ls
      // try (20 -> 30): 31 me/rerere/matrix/_/ls
      // try (33 -> 38): 39 me/rerere/matrix/_/ls
      // try (41 -> 46): 46 me/rerere/matrix/_/ls
      // try (51 -> 57): 58 me/rerere/matrix/_/ls
      // try (53 -> 66): 67 me/rerere/matrix/_/ls
      // try (69 -> 76): 77 me/rerere/matrix/_/ls
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public final void m_6_523(@NotNull PlayerCommandPreprocessEvent var1) {
      long var2 = a ^ 55174779699355L;

      try {
         if (this.fd_3_145.contains(var1.getPlayer().getUniqueId())) {
            var1.setCancelled(true);
         }
      } catch (ls var4) {
         throw a(var4);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public final void m_6_529(@NotNull PlayerMoveEvent var1) {
      long var2 = a ^ 109354100060641L;

      try {
         if (this.fd_3_145.contains(var1.getPlayer().getUniqueId())) {
            var1.setTo(var1.getFrom());
         }
      } catch (ls var4) {
         throw a(var4);
      }
   }

   @Nullable
   public List m_6_532(Object[] var1) {
      return this.fd_6y_148;
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public final void m_6_533(@NotNull PlayerBucketEmptyEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0t_57.a J
      // 03: ldc2_w 57586891761270
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: getfield me/rerere/matrix/C__/C_0t_57.fd_7_144 Ljava/util/HashMap;
      // 11: aload 1
      // 12: invokevirtual org/bukkit/event/player/PlayerBucketEmptyEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 15: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 1a: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 1d: bipush 1
      // 1e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 21: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 24: iload 4
      // 26: ifeq 42
      // 29: ifeq 51
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 32: athrow
      // 33: aload 0
      // 34: bipush 0
      // 35: anewarray 121
      // 38: invokespecial me/rerere/matrix/C__/C_0t_57.m_2_R1 ([Ljava/lang/Object;)Z
      // 3b: goto 42
      // 3e: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 41: athrow
      // 42: ifeq 51
      // 45: aload 1
      // 46: bipush 1
      // 47: invokevirtual org/bukkit/event/player/PlayerBucketEmptyEvent.setCancelled (Z)V
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: return
      // try (6 -> 18): 19 me/rerere/matrix/_/ls
      // try (17 -> 25): 26 me/rerere/matrix/_/ls
      // try (28 -> 32): 33 me/rerere/matrix/_/ls
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public final void m_6_534(@NotNull PlayerDropItemEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0t_57.a J
      // 03: ldc2_w 65237004830268
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: getfield me/rerere/matrix/C__/C_0t_57.fd_7_144 Ljava/util/HashMap;
      // 11: aload 1
      // 12: invokevirtual org/bukkit/event/player/PlayerDropItemEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 15: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 1a: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 1d: bipush 1
      // 1e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 21: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 24: iload 4
      // 26: ifeq 6d
      // 29: ifeq 5d
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 32: athrow
      // 33: aload 0
      // 34: bipush 0
      // 35: anewarray 121
      // 38: invokespecial me/rerere/matrix/C__/C_0t_57.m_2_R1 ([Ljava/lang/Object;)Z
      // 3b: iload 4
      // 3d: ifeq 6d
      // 40: goto 47
      // 43: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 46: athrow
      // 47: ifeq 5d
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: aload 1
      // 52: bipush 1
      // 53: invokevirtual org/bukkit/event/player/PlayerDropItemEvent.setCancelled (Z)V
      // 56: goto 5d
      // 59: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5c: athrow
      // 5d: aload 0
      // 5e: getfield me/rerere/matrix/C__/C_0t_57.fd_3_145 Ljava/util/HashSet;
      // 61: aload 1
      // 62: invokevirtual org/bukkit/event/player/PlayerDropItemEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 65: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 6a: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 6d: ifeq 7c
      // 70: aload 1
      // 71: bipush 1
      // 72: invokevirtual org/bukkit/event/player/PlayerDropItemEvent.setCancelled (Z)V
      // 75: goto 7c
      // 78: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7b: athrow
      // 7c: return
      // try (6 -> 18): 19 me/rerere/matrix/_/ls
      // try (17 -> 27): 28 me/rerere/matrix/_/ls
      // try (21 -> 31): 32 me/rerere/matrix/_/ls
      // try (30 -> 37): 38 me/rerere/matrix/_/ls
      // try (46 -> 50): 51 me/rerere/matrix/_/ls
   }

   @EventHandler
   public final void m_6_535(@NotNull PlayerQuitEvent var1) {
      this.fd_3_145.remove(var1.getPlayer().getUniqueId());
      this.fd_8_147.remove(var1.getPlayer().getUniqueId());
      this.fd_7_144.remove(var1.getPlayer().getUniqueId());
   }

   public C_0t_57() {
      long var1 = a ^ 75100789758346L;
      super(
         a(23327, 7677214465413032922L ^ var1),
         a(18523, 4596138030737406118L ^ var1),
         a(9152, 7192953831599657750L ^ var1),
         a(2449, 4470361668373477742L ^ var1)
      );
      this.fd_3_145 = new HashSet();
      this.fd_8_147 = new HashMap();
      this.fd_7_144 = new HashMap();
      this.fd_9_146 = new HashMap();
      Bukkit.getPluginManager().registerEvents(this, (Plugin)Matrix.damage.h());
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public final void m_6_539(@NotNull PlayerInteractEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0t_57.a J
      // 03: ldc2_w 118569981321956
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: getfield me/rerere/matrix/C__/C_0t_57.fd_7_144 Ljava/util/HashMap;
      // 11: aload 1
      // 12: invokevirtual org/bukkit/event/player/PlayerInteractEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 15: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 1a: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 1d: bipush 1
      // 1e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 21: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 24: iload 4
      // 26: ifne 6d
      // 29: ifeq 5d
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 32: athrow
      // 33: aload 0
      // 34: bipush 0
      // 35: anewarray 121
      // 38: invokespecial me/rerere/matrix/C__/C_0t_57.m_2_R1 ([Ljava/lang/Object;)Z
      // 3b: iload 4
      // 3d: ifne 6d
      // 40: goto 47
      // 43: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 46: athrow
      // 47: ifeq 5d
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: aload 1
      // 52: bipush 1
      // 53: invokevirtual org/bukkit/event/player/PlayerInteractEvent.setCancelled (Z)V
      // 56: goto 5d
      // 59: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5c: athrow
      // 5d: aload 0
      // 5e: getfield me/rerere/matrix/C__/C_0t_57.fd_3_145 Ljava/util/HashSet;
      // 61: aload 1
      // 62: invokevirtual org/bukkit/event/player/PlayerInteractEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 65: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 6a: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 6d: ifeq 7c
      // 70: aload 1
      // 71: bipush 1
      // 72: invokevirtual org/bukkit/event/player/PlayerInteractEvent.setCancelled (Z)V
      // 75: goto 7c
      // 78: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7b: athrow
      // 7c: return
      // try (6 -> 18): 19 me/rerere/matrix/_/ls
      // try (17 -> 27): 28 me/rerere/matrix/_/ls
      // try (21 -> 31): 32 me/rerere/matrix/_/ls
      // try (30 -> 37): 38 me/rerere/matrix/_/ls
      // try (46 -> 50): 51 me/rerere/matrix/_/ls
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public final void m_6_543(@NotNull PlayerBucketFillEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0t_57.a J
      // 03: ldc2_w 36069551486342
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: getfield me/rerere/matrix/C__/C_0t_57.fd_7_144 Ljava/util/HashMap;
      // 11: aload 1
      // 12: invokevirtual org/bukkit/event/player/PlayerBucketFillEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 15: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 1a: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 1d: bipush 1
      // 1e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 21: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 24: iload 4
      // 26: ifne 42
      // 29: ifeq 51
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 32: athrow
      // 33: aload 0
      // 34: bipush 0
      // 35: anewarray 121
      // 38: invokespecial me/rerere/matrix/C__/C_0t_57.m_2_R1 ([Ljava/lang/Object;)Z
      // 3b: goto 42
      // 3e: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 41: athrow
      // 42: ifeq 51
      // 45: aload 1
      // 46: bipush 1
      // 47: invokevirtual org/bukkit/event/player/PlayerBucketFillEvent.setCancelled (Z)V
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: return
      // try (6 -> 18): 19 me/rerere/matrix/_/ls
      // try (17 -> 25): 26 me/rerere/matrix/_/ls
      // try (28 -> 32): 33 me/rerere/matrix/_/ls
   }

   public void m_6_547(@NotNull CommandSender param1, @NotNull String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_0t_57.a J
      // 003: ldc2_w 83267588168282
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 65636243178835
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 014: istore 7
      // 016: getstatic me/rerere/matrix/_/sl.threshold Lme/rerere/matrix/_/sl;
      // 019: lload 5
      // 01b: bipush 1
      // 01c: anewarray 121
      // 01f: dup_x2
      // 020: dup_x2
      // 021: pop
      // 022: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 025: bipush 0
      // 026: swap
      // 027: aastore
      // 028: invokevirtual me/rerere/matrix/_/sl.m_2_R1 ([Ljava/lang/Object;)Z
      // 02b: iload 7
      // 02d: ifeq 07f
      // 030: ifeq 071
      // 033: goto 03a
      // 036: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 039: athrow
      // 03a: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 03d: bipush 0
      // 03e: anewarray 121
      // 041: invokevirtual me/rerere/matrix/_/vx.m_2_R0 ([Ljava/lang/Object;)Z
      // 044: ifeq 058
      // 047: goto 04e
      // 04a: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 04d: athrow
      // 04e: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 051: goto 05b
      // 054: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 057: athrow
      // 058: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 05b: astore 8
      // 05d: aload 1
      // 05e: sipush 6344
      // 061: ldc2_w 2883681740029438947
      // 064: lload 3
      // 065: lxor
      // 066: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 070: return
      // 071: aload 2
      // 072: iload 7
      // 074: ifeq 09e
      // 077: arraylength
      // 078: goto 07f
      // 07b: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07e: athrow
      // 07f: bipush 3
      // 080: if_icmpge 09d
      // 083: aload 1
      // 084: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 087: bipush 1
      // 088: anewarray 121
      // 08b: dup_x1
      // 08c: swap
      // 08d: bipush 0
      // 08e: swap
      // 08f: aastore
      // 090: invokestatic me/rerere/matrix/C__/C_0t_57.m_1_R0 ([Ljava/lang/Object;)Ljava/lang/String;
      // 093: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 098: return
      // 099: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09c: athrow
      // 09d: aload 2
      // 09e: bipush 1
      // 09f: aaload
      // 0a0: astore 8
      // 0a2: aload 2
      // 0a3: bipush 2
      // 0a4: aaload
      // 0a5: astore 9
      // 0a7: aload 9
      // 0a9: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 0ac: astore 10
      // 0ae: aload 10
      // 0b0: iload 7
      // 0b2: ifeq 0c0
      // 0b5: ifnonnull 0dc
      // 0b8: goto 0bf
      // 0bb: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0be: athrow
      // 0bf: aload 1
      // 0c0: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 0c3: aload 9
      // 0c5: bipush 2
      // 0c6: anewarray 121
      // 0c9: dup_x1
      // 0ca: swap
      // 0cb: bipush 1
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x1
      // 0cf: swap
      // 0d0: bipush 0
      // 0d1: swap
      // 0d2: aastore
      // 0d3: invokestatic me/rerere/matrix/C__/C_0t_57.m_6f_537 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0d6: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0db: return
      // 0dc: aload 8
      // 0de: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 0e1: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 0e4: dup
      // 0e5: sipush 2544
      // 0e8: ldc2_w 958281621865315033
      // 0eb: lload 3
      // 0ec: lxor
      // 0ed: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 0f5: astore 11
      // 0f7: aload 11
      // 0f9: invokevirtual java/lang/String.hashCode ()I
      // 0fc: iload 7
      // 0fe: ifeq 171
      // 101: lookupswitch 1035 9 -1266402665 194 -1084944867 278 -925180581 130 -892483455 314 3415 222 94416770 158 375741525 87 983548504 250 2072332025 342
      // 154: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 157: athrow
      // 158: aload 11
      // 15a: sipush 7781
      // 15d: ldc2_w 4384879613282364741
      // 160: lload 3
      // 161: lxor
      // 162: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 16a: goto 171
      // 16d: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 170: athrow
      // 171: iload 7
      // 173: ifeq 2e4
      // 176: ifne 2cf
      // 179: goto 180
      // 17c: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 17f: athrow
      // 180: goto 50c
      // 183: aload 11
      // 185: sipush 22856
      // 188: ldc2_w 6788177106150353472
      // 18b: lload 3
      // 18c: lxor
      // 18d: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 195: ifne 273
      // 198: goto 50c
      // 19b: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 19e: athrow
      // 19f: aload 11
      // 1a1: sipush 17002
      // 1a4: ldc2_w 4915584366355411301
      // 1a7: lload 3
      // 1a8: lxor
      // 1a9: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1b1: iload 7
      // 1b3: ifeq 483
      // 1b6: ifne 46e
      // 1b9: goto 1c0
      // 1bc: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1bf: athrow
      // 1c0: goto 50c
      // 1c3: aload 11
      // 1c5: sipush 4033
      // 1c8: ldc2_w 7112276243657702618
      // 1cb: lload 3
      // 1cc: lxor
      // 1cd: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1d5: ifne 28d
      // 1d8: goto 50c
      // 1db: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1de: athrow
      // 1df: aload 11
      // 1e1: sipush 13364
      // 1e4: ldc2_w 7975871242288793388
      // 1e7: lload 3
      // 1e8: lxor
      // 1e9: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1f1: ifne 36d
      // 1f4: goto 50c
      // 1f7: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1fa: athrow
      // 1fb: aload 11
      // 1fd: sipush 5238
      // 200: ldc2_w 6823632832700786543
      // 203: lload 3
      // 204: lxor
      // 205: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 20d: ifne 3af
      // 210: goto 50c
      // 213: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 216: athrow
      // 217: aload 11
      // 219: sipush 20285
      // 21c: ldc2_w 7716045623267359778
      // 21f: lload 3
      // 220: lxor
      // 221: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 229: iload 7
      // 22b: ifeq 3e5
      // 22e: ifne 3d0
      // 231: goto 238
      // 234: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 237: athrow
      // 238: goto 50c
      // 23b: aload 11
      // 23d: sipush 9462
      // 240: ldc2_w 1469790264659875837
      // 243: lload 3
      // 244: lxor
      // 245: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 24d: ifne 2ae
      // 250: goto 50c
      // 253: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 256: athrow
      // 257: aload 11
      // 259: sipush 14827
      // 25c: ldc2_w 7001117923585395432
      // 25f: lload 3
      // 260: lxor
      // 261: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 269: ifne 38e
      // 26c: goto 50c
      // 26f: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 272: athrow
      // 273: aload 0
      // 274: aload 1
      // 275: aload 10
      // 277: bipush 2
      // 278: anewarray 121
      // 27b: dup_x1
      // 27c: swap
      // 27d: bipush 1
      // 27e: swap
      // 27f: aastore
      // 280: dup_x1
      // 281: swap
      // 282: bipush 0
      // 283: swap
      // 284: aastore
      // 285: invokespecial me/rerere/matrix/C__/C_0t_57.m_5_R1 ([Ljava/lang/Object;)V
      // 288: iload 7
      // 28a: ifne 52f
      // 28d: aload 0
      // 28e: aload 1
      // 28f: aload 10
      // 291: bipush 2
      // 292: anewarray 121
      // 295: dup_x1
      // 296: swap
      // 297: bipush 1
      // 298: swap
      // 299: aastore
      // 29a: dup_x1
      // 29b: swap
      // 29c: bipush 0
      // 29d: swap
      // 29e: aastore
      // 29f: invokespecial me/rerere/matrix/C__/C_0t_57.m_0_515 ([Ljava/lang/Object;)V
      // 2a2: iload 7
      // 2a4: ifne 52f
      // 2a7: goto 2ae
      // 2aa: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2ad: athrow
      // 2ae: aload 0
      // 2af: aload 1
      // 2b0: aload 10
      // 2b2: bipush 2
      // 2b3: anewarray 121
      // 2b6: dup_x1
      // 2b7: swap
      // 2b8: bipush 1
      // 2b9: swap
      // 2ba: aastore
      // 2bb: dup_x1
      // 2bc: swap
      // 2bd: bipush 0
      // 2be: swap
      // 2bf: aastore
      // 2c0: invokespecial me/rerere/matrix/C__/C_0t_57.m_7_R0 ([Ljava/lang/Object;)V
      // 2c3: iload 7
      // 2c5: ifne 52f
      // 2c8: goto 2cf
      // 2cb: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2ce: athrow
      // 2cf: aload 2
      // 2d0: iload 7
      // 2d2: ifeq 301
      // 2d5: goto 2dc
      // 2d8: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2db: athrow
      // 2dc: arraylength
      // 2dd: goto 2e4
      // 2e0: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2e3: athrow
      // 2e4: bipush 4
      // 2e5: if_icmpge 300
      // 2e8: aload 1
      // 2e9: sipush 20455
      // 2ec: ldc2_w 3627751010736536783
      // 2ef: lload 3
      // 2f0: lxor
      // 2f1: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 2fb: return
      // 2fc: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2ff: athrow
      // 300: aload 2
      // 301: bipush 3
      // 302: aaload
      // 303: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.toLongOrNull (Ljava/lang/String;)Ljava/lang/Long;
      // 306: astore 12
      // 308: iload 7
      // 30a: ifeq 344
      // 30d: aload 12
      // 30f: ifnull 32a
      // 312: goto 319
      // 315: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 318: athrow
      // 319: aload 12
      // 31b: invokevirtual java/lang/Long.longValue ()J
      // 31e: lconst_0
      // 31f: lcmp
      // 320: ifgt 345
      // 323: goto 32a
      // 326: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 329: athrow
      // 32a: aload 1
      // 32b: sipush 12757
      // 32e: ldc2_w 5074777917813752520
      // 331: lload 3
      // 332: lxor
      // 333: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 33d: goto 344
      // 340: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 343: athrow
      // 344: return
      // 345: aload 0
      // 346: aload 1
      // 347: aload 10
      // 349: aload 12
      // 34b: invokevirtual java/lang/Long.longValue ()J
      // 34e: bipush 3
      // 34f: anewarray 121
      // 352: dup_x2
      // 353: dup_x2
      // 354: pop
      // 355: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 358: bipush 2
      // 359: swap
      // 35a: aastore
      // 35b: dup_x1
      // 35c: swap
      // 35d: bipush 1
      // 35e: swap
      // 35f: aastore
      // 360: dup_x1
      // 361: swap
      // 362: bipush 0
      // 363: swap
      // 364: aastore
      // 365: invokespecial me/rerere/matrix/C__/C_0t_57.m_4_R0 ([Ljava/lang/Object;)V
      // 368: iload 7
      // 36a: ifne 52f
      // 36d: aload 0
      // 36e: aload 1
      // 36f: aload 10
      // 371: bipush 2
      // 372: anewarray 121
      // 375: dup_x1
      // 376: swap
      // 377: bipush 1
      // 378: swap
      // 379: aastore
      // 37a: dup_x1
      // 37b: swap
      // 37c: bipush 0
      // 37d: swap
      // 37e: aastore
      // 37f: invokespecial me/rerere/matrix/C__/C_0t_57.m_2_R0 ([Ljava/lang/Object;)V
      // 382: iload 7
      // 384: ifne 52f
      // 387: goto 38e
      // 38a: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38d: athrow
      // 38e: aload 0
      // 38f: aload 1
      // 390: aload 10
      // 392: bipush 2
      // 393: anewarray 121
      // 396: dup_x1
      // 397: swap
      // 398: bipush 1
      // 399: swap
      // 39a: aastore
      // 39b: dup_x1
      // 39c: swap
      // 39d: bipush 0
      // 39e: swap
      // 39f: aastore
      // 3a0: invokespecial me/rerere/matrix/C__/C_0t_57.m_1_R1 ([Ljava/lang/Object;)V
      // 3a3: iload 7
      // 3a5: ifne 52f
      // 3a8: goto 3af
      // 3ab: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3ae: athrow
      // 3af: aload 0
      // 3b0: aload 1
      // 3b1: aload 10
      // 3b3: bipush 2
      // 3b4: anewarray 121
      // 3b7: dup_x1
      // 3b8: swap
      // 3b9: bipush 1
      // 3ba: swap
      // 3bb: aastore
      // 3bc: dup_x1
      // 3bd: swap
      // 3be: bipush 0
      // 3bf: swap
      // 3c0: aastore
      // 3c1: invokespecial me/rerere/matrix/C__/C_0t_57.m_9_R0 ([Ljava/lang/Object;)V
      // 3c4: iload 7
      // 3c6: ifne 52f
      // 3c9: goto 3d0
      // 3cc: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3cf: athrow
      // 3d0: aload 2
      // 3d1: iload 7
      // 3d3: ifeq 402
      // 3d6: goto 3dd
      // 3d9: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3dc: athrow
      // 3dd: arraylength
      // 3de: goto 3e5
      // 3e1: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3e4: athrow
      // 3e5: bipush 4
      // 3e6: if_icmpge 401
      // 3e9: aload 1
      // 3ea: sipush 7197
      // 3ed: ldc2_w 6335432734374244145
      // 3f0: lload 3
      // 3f1: lxor
      // 3f2: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 3fc: return
      // 3fd: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 400: athrow
      // 401: aload 2
      // 402: bipush 3
      // 403: aaload
      // 404: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.toLongOrNull (Ljava/lang/String;)Ljava/lang/Long;
      // 407: astore 12
      // 409: iload 7
      // 40b: ifeq 445
      // 40e: aload 12
      // 410: ifnull 42b
      // 413: goto 41a
      // 416: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 419: athrow
      // 41a: aload 12
      // 41c: invokevirtual java/lang/Long.longValue ()J
      // 41f: lconst_0
      // 420: lcmp
      // 421: ifgt 446
      // 424: goto 42b
      // 427: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 42a: athrow
      // 42b: aload 1
      // 42c: sipush 6431
      // 42f: ldc2_w 1225183365132364312
      // 432: lload 3
      // 433: lxor
      // 434: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 43e: goto 445
      // 441: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 444: athrow
      // 445: return
      // 446: aload 0
      // 447: aload 1
      // 448: aload 10
      // 44a: aload 12
      // 44c: invokevirtual java/lang/Long.longValue ()J
      // 44f: bipush 3
      // 450: anewarray 121
      // 453: dup_x2
      // 454: dup_x2
      // 455: pop
      // 456: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 459: bipush 2
      // 45a: swap
      // 45b: aastore
      // 45c: dup_x1
      // 45d: swap
      // 45e: bipush 1
      // 45f: swap
      // 460: aastore
      // 461: dup_x1
      // 462: swap
      // 463: bipush 0
      // 464: swap
      // 465: aastore
      // 466: invokespecial me/rerere/matrix/C__/C_0t_57.m_8_R1 ([Ljava/lang/Object;)V
      // 469: iload 7
      // 46b: ifne 52f
      // 46e: aload 2
      // 46f: iload 7
      // 471: ifeq 4a0
      // 474: goto 47b
      // 477: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 47a: athrow
      // 47b: arraylength
      // 47c: goto 483
      // 47f: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 482: athrow
      // 483: bipush 4
      // 484: if_icmpge 49f
      // 487: aload 1
      // 488: sipush 13357
      // 48b: ldc2_w 6648378880131925809
      // 48e: lload 3
      // 48f: lxor
      // 490: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 495: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 49a: return
      // 49b: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 49e: athrow
      // 49f: aload 2
      // 4a0: bipush 3
      // 4a1: aaload
      // 4a2: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.toLongOrNull (Ljava/lang/String;)Ljava/lang/Long;
      // 4a5: astore 12
      // 4a7: iload 7
      // 4a9: ifeq 4e3
      // 4ac: aload 12
      // 4ae: ifnull 4c9
      // 4b1: goto 4b8
      // 4b4: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4b7: athrow
      // 4b8: aload 12
      // 4ba: invokevirtual java/lang/Long.longValue ()J
      // 4bd: lconst_0
      // 4be: lcmp
      // 4bf: ifgt 4e4
      // 4c2: goto 4c9
      // 4c5: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4c8: athrow
      // 4c9: aload 1
      // 4ca: sipush 6431
      // 4cd: ldc2_w 1225183365132364312
      // 4d0: lload 3
      // 4d1: lxor
      // 4d2: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0t_57.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d7: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 4dc: goto 4e3
      // 4df: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4e2: athrow
      // 4e3: return
      // 4e4: aload 0
      // 4e5: aload 1
      // 4e6: aload 10
      // 4e8: aload 12
      // 4ea: invokevirtual java/lang/Long.longValue ()J
      // 4ed: bipush 3
      // 4ee: anewarray 121
      // 4f1: dup_x2
      // 4f2: dup_x2
      // 4f3: pop
      // 4f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f7: bipush 2
      // 4f8: swap
      // 4f9: aastore
      // 4fa: dup_x1
      // 4fb: swap
      // 4fc: bipush 1
      // 4fd: swap
      // 4fe: aastore
      // 4ff: dup_x1
      // 500: swap
      // 501: bipush 0
      // 502: swap
      // 503: aastore
      // 504: invokespecial me/rerere/matrix/C__/C_0t_57.m_3_R1 ([Ljava/lang/Object;)V
      // 507: iload 7
      // 509: ifne 52f
      // 50c: aload 1
      // 50d: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 510: aload 8
      // 512: bipush 2
      // 513: anewarray 121
      // 516: dup_x1
      // 517: swap
      // 518: bipush 1
      // 519: swap
      // 51a: aastore
      // 51b: dup_x1
      // 51c: swap
      // 51d: bipush 0
      // 51e: swap
      // 51f: aastore
      // 520: invokestatic me/rerere/matrix/C__/C_0t_57.m_6g_540 ([Ljava/lang/Object;)Ljava/lang/String;
      // 523: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 528: goto 52f
      // 52b: invokestatic me/rerere/matrix/C__/C_0t_57.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 52e: athrow
      // 52f: return
      // try (12 -> 27): 28 me/rerere/matrix/_/ls
      // try (26 -> 35): 36 me/rerere/matrix/_/ls
      // try (30 -> 40): 40 me/rerere/matrix/_/ls
      // try (52 -> 56): 57 me/rerere/matrix/_/ls
      // try (59 -> 73): 73 me/rerere/matrix/_/ls
      // try (86 -> 90): 91 me/rerere/matrix/_/ls
      // try (122 -> 127): 127 me/rerere/matrix/_/ls
      // try (126 -> 136): 137 me/rerere/matrix/_/ls
      // try (139 -> 142): 143 me/rerere/matrix/_/ls
      // try (146 -> 155): 155 me/rerere/matrix/_/ls
      // try (157 -> 167): 168 me/rerere/matrix/_/ls
      // try (171 -> 180): 180 me/rerere/matrix/_/ls
      // try (182 -> 191): 191 me/rerere/matrix/_/ls
      // try (193 -> 202): 202 me/rerere/matrix/_/ls
      // try (204 -> 214): 215 me/rerere/matrix/_/ls
      // try (218 -> 227): 227 me/rerere/matrix/_/ls
      // try (229 -> 238): 238 me/rerere/matrix/_/ls
      // try (240 -> 276): 277 me/rerere/matrix/_/ls
      // try (258 -> 297): 298 me/rerere/matrix/_/ls
      // try (279 -> 303): 304 me/rerere/matrix/_/ls
      // try (300 -> 307): 308 me/rerere/matrix/_/ls
      // try (310 -> 320): 320 me/rerere/matrix/_/ls
      // try (327 -> 331): 332 me/rerere/matrix/_/ls
      // try (329 -> 339): 340 me/rerere/matrix/_/ls
      // try (334 -> 349): 350 me/rerere/matrix/_/ls
      // try (353 -> 398): 399 me/rerere/matrix/_/ls
      // try (380 -> 419): 420 me/rerere/matrix/_/ls
      // try (401 -> 440): 441 me/rerere/matrix/_/ls
      // try (422 -> 446): 447 me/rerere/matrix/_/ls
      // try (443 -> 450): 451 me/rerere/matrix/_/ls
      // try (453 -> 463): 463 me/rerere/matrix/_/ls
      // try (470 -> 474): 475 me/rerere/matrix/_/ls
      // try (472 -> 482): 483 me/rerere/matrix/_/ls
      // try (477 -> 492): 493 me/rerere/matrix/_/ls
      // try (496 -> 526): 527 me/rerere/matrix/_/ls
      // try (523 -> 530): 531 me/rerere/matrix/_/ls
      // try (533 -> 543): 543 me/rerere/matrix/_/ls
      // try (550 -> 554): 555 me/rerere/matrix/_/ls
      // try (552 -> 562): 563 me/rerere/matrix/_/ls
      // try (557 -> 572): 573 me/rerere/matrix/_/ls
      // try (576 -> 620): 621 me/rerere/matrix/_/ls
   }

   static {
      long var16 = a ^ 47007995783831L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[47];
      int var23 = 0;
      String var22 = "§jÝ.è\u008eT¬ãúr¦k\u008c$å·8Q\n±\u008d\u0091^ã|)\u0087®Ø\u0094Ð\u0001º\u0000\u0094*ãæ^¾\u0001þ¿ïw\\Ic\u009d($â\u0099g:óSuÿ¦@V\u0015J\u0006\u0016\u0081\u0005ÕuA\u0010\u007fñáÝãr\u008fíu±d(C\u0011\u001f¿\u0010\u0092\u008cÿ\u0094ä½ôæ¬l.\u0088d2\u009cÖ\u0010I\u009eF5\u0097\u0010\u0001¶Ò\r\u009cÂ÷ý\u0013Z(aü\u009f\u001bç]ð'¨ÉP\u0011=\"%l,at\u001b\u0012\u0018ÐîÚåª\u0094ÈQP;Êbí\u0011bÉuá\u0010v\u0007$\u00197x,\u0092ø\f4r094ÙH\u0017Þþ\u001c^ü\u0082o'^L\u009dmÎ0\u008c/T\u0084äò\u0082\u008d\u0018$>Eb\u0095\u008c%\u008d\u0084\u0094\t\u008e²ª\u001f\u008d`c\nQjØÛháe\u0098¯\u0088äY\u0017\u0092\u0092þÂò\u00ad~µ`%à±f\u000fsT0\u0099M:¥Sv6UÆ\u0093¿cÁÊQ*$º-ãq\u000e\u009dÔÜ°\u009bª\n\u0015otú\u0011ë\u009cpÕf\u0012\u000bÆ\u0098\u0087ÌóÁ<8wÓq\u0004)\u0001vÕHX\u0085\u0090pêj¬þØ\u007fXâ¡\u0080ûÄV\u0092P»\u0084]\u008böQ]\u00041U%Q\u0014ÒØ¼\rÀ\u0084\u0004âWüÜ½ÖÖæ\u0010FUGtåWì«\\Ñr·0\u0093b\u001e0\u008dç\u0098\u009cÖÇ-\u0005\u008fÌ/\u0098VI\u0090\u0082£\u0084¥;O°Y\u0018yö:¾\u009f\u0016®Øz\u0098»Ã\u009bÎ3âK\f\u0012ÿ4:\u0090»\u0018Ö¨G8\u00907ÕðL\u0004\u0012â\u0081\u0091(\u0091F ¼vÐ\u0086Þç\u0088Æ°¡3\u007fíç±\u0083\u0091\u0097ÿ{\u008aËÐÂ2\bÙ\u0002\t\u0095pn=´Säî\u0006\u00025b\u0090ê©w®\u0095Ð\u0096¨÷²W»\u0086\u0019\n!a¶«\u000e\u001då\u000fÓ^\u0092Å\u009c\u0015[\u0088¦ÂeI8°\u00969³¹_\u000b\u001d\u0094§,ý·\u000fÛz+Â\u0011fé\u0091Ò \u0095®ÜÅÖ¢-\u009f(u®\u0013éuç\u0092ûõ\u0001g¦3\u0017a½\u0007·Â.\u008cÅkÈèö5ÏÄû$\u0097Xmÿß2\u0016)A»²\u0004(eC¢º\r\u008b\u0087\u0096\u0003ª³Óçá)ë\u0097\f\u0019§K±eÛ¾ÞÔ)g\u0085}\u008dºaÌõºÚU(1t1)Ú\u0093\u0095¸MM\u0003ÆWÕ\u009f\u0098ôê¦\u0097_*Kf!\u0016m\u0099¸Ã\by_\u008eo\u0012s(\u0085ÊÏÜ\u009eÚ|¡R0²D,¼\u0097³g,¦=ðI&Ë\u0016÷7b\u0098Æ07¹M¥\u001f½ô»Á ÍÑeõ³\u000fe\u009f\t\u0086Puq¨\ts·hk¼²õ\u009cE -9h\u001e\u0006t¸0\u0011\"4\u000f¿\u0086'LÁ\u0002c\r(G\u0098+êãí.ÜÍøW·aäç©\u0006ý©\u008405\u008d\u0096\u0011H\u00101qq$ñË8s\u0010åU³7Ã\u000f\u0080\u0010\u0000\u0096®,~\u00adnk\u0010\\\b~9d$î\u0091h¯\u00820\u0013\u0092\u0003^ \u0005FA\u008f;4þÅ4°\u000e;Ú|wN;éíô´\u0084¤Éú\u0010·üì\u0090ùª\u00108½ÁÙû)%,\u0001\u0099y\u009dø¾ËÁ\u0010)»\u0001m=Ô\n¨\u0089Ø0rRárWP/}ò\u0011\u007f|%\u0081¥\u0015\u0004ú¸H#]Ð\u0083ê^Ç\u001bU®|\u001cÛ8rAJ¼wØ\u0018²¶\u009aò\u008b\u00897p»e\u001d\u0084\u001et6Yànâ@ù\u0082È&x-kº_\u0089F\u0096aÂ'èÐ.#»\u0090\u0001\u00ad\u001c\u0018Xðý=\u001f¤Ú?÷pHÓw|úÅ\f¥âKè¥»\rN^7ÿLÀ&hÏÜø\u0004UB7G\b±4\u001dL\u0090o¾N\u0019\u0002`_Ô\u009aYº\u0088{©IÍÃ\u0018\u0082\u001b\u0018þ ô\n\u0017IHCw\u0018\u0087\u0088¹\u0089\u0096\u0010'Éú÷p÷@§È-¾E\u0005s\u0082?i*û Çç\u0093\t\u0097O½>»dMþ÷?5\u000f\u0081Ûnã\u0005QbÝ4MèjÅ¦ W£PÀ9¾\u008e\u009b`I\u0017ù9®@¿\u001d=\u009dK@i«åÖM7î¾vúg\u008e9\btø\u008d\u0013E/!h\r\u0085ù\u0087:©µÇ\rËg\u0017Wã\u0007zÓàxSY\u0005?Ö¥Û{ûÛ\n\u0081E·í\u009a~ß\u008au\u0099oä ¡BIÎ2hxg~ä§?ö `!ëù1\u001cëæf»¶UÝ\ns/i°\u0010\u007fÏÎ\u0082\u0006%<d\u0094\u0018\u0086\r\u0093!\u0082\u0095HAj\u0005\u009acàÄ`\u0011|Ê_öþ\u0018#\u0097Þäm²ø®\u0080Ñ428)aé\fxºÓ<*Á\u009a \r@Ï\u00adwJ\u0089Ç'\u007fÄ\u00898½°\f\u008f92©Øþ\u0010 \u0006\u0095\u001e\u0000íuÇ&8FQù¸Ç\u009f\u009eÑÐ6Ò³Yu\u008f`>°(Ú\u0016=\\\u0086Yß\u008fØjo\u0081\u0098 \u0000ï,\u00042õ¦t\u0089\u0090¯jkÞy\u0088p^âïF>ÑH\u0090¯`-\u0001ú\u00056Ãæ\tSÿ\u008aË¥H\u009a\u0017ÊþÆÊ\u0019«ëNz\u007f\u008c\u0087iQ¶\u00ad\u009f½\u0099gPpü\u0002\u008eÔµÇ\u001fäþñ§\u000bx}4\u0092Ù\u001eîJ{'\u009aOÚÜ\u0019k/\u0003í\u0010{!Û\u0096¾_\u00adÉ+®QÁ\u009c¬ç)\u0010\nS¬\u0084,\u0082'·\u0082nWÐL\u00adó\u0018\u00903ð4&ùÆå\u0082\u0090%\u00adwhz¯/îVn\u0095>\u009bôå~#Là\u0089\u0001×UÞþU_\u0083\u0082õÆ6\u0014Íªù)A:/4\u0000¢Ö9\u0088\u009a\b\u009f\u0004g}ª×è\u00adÖÊA»±z\u0007\u0019S\u001e\b\u001d/v\u0005ÉZé'(x£É^µ\u001bñõ_J\u001f9/dvÙxÈÒ$\u0099çÓGAeÈ\u009dÓÐù\t¬Øz÷Ú6ñÜ\u0091\u0018Í\u0080ï©\u009f¼¨¢(\u0099\u0012h\u008eãC/\u001bPè¦ÊÛ¬éÆ\u001d¯Î[\u0085\u009cDJ¾É\u0093\u009føq\u0098é¹ú\u0014\u0017æ\u0095i\u0019v®íâÜGâb\u0004Öêi¶\u0092g\u0091¿\u000b\u0015\u00adm\u00ad\u0005\u0018àãH$\u001aÃtTïàiù½t³Ós\f¿e°\u009fh^\u007f(n\t¬Bë°k}&Z\u008bG!¿ÿ°5? ¹\u0096nkKÇ'=\u0018æ\u009cv\u0095N\u001cLå°\u008d~2 ÖW\bòà\nùR\u001b\u008b\u001d\u001d{\u009fJ-ßM²\u0012\rD\u0019lLJ\u007fý\u0091Ô×Ü \u0099^5Y)ù\u001dîJÇ\u0080û\tùÓàÖ\u001e/\"bW\u001cG\u0013#Oe÷P\u000f'HçéZÈâ°ªVßùª\u001aã\u0019O:[\u009dÛÝµ±ãìOTgoÄ\f»`Í\u009dÃ Û\u0096mMÀ\u0002IÁøAÄò\u0080ûÇ~Ïwu)úÎ\u0019\u0000\u0085\u0005Ù¢¸v×rrQ¢õ0¯\u0016Êb\u0002\u0013»å/â0\u0081\u0007jê\u008a\u009aÔyé\u0016¾O\u00adó4\u008an\u000eÉ·ùíä);Ü»Ñ ¶«\u000e9\u00937ÂÚ0`ß\u0001¢q\u0090Ð¡rn§âìÛ\u0015øÖ'²8W÷\u0083ñ+\u0081Ý¥ÝZ¬\u0085FPDý\u0014\u0081\u001aaÃT\u0088cß e´Hà¯\tñ<¬\u0091\u008e·æm©\u0094!â\u000f½¯i\u0005Û\u009c$¡ëOdþî3\u000eàn\u0016\\\u0084\r>í°\u001cVÁ:bïñ3\u0001\u0081ÔuÐÀwk\u0010¨\u008b\u001ay\u009dô¥ùT\u0099UX!%Æ\u0018à\u0003yô~A5¿\u00ad[!\u008eÉ\u0085ìM)¶4{\u0091\u0018Ñ\u0099@ÐÞ\u009d4¬Ñy|#I\u0018\u0004ã%<\u0085~%Y[¬çÞ+±\u001emò\u008e%Åú& ~$ª.\u0004\u009f~é\u001dc²ñ\n=£©¦ì+õØ.>\u0016d\u0012=@3e(\u001f\u001bõ\u0091\u009eÀ\u001d=GU\u0003¯ZÁa\"\u0087é\u0092.ÝuÐùä¯»~{iØ\u009e£cô*ÍF]õ";
      int var24 = "§jÝ.è\u008eT¬ãúr¦k\u008c$å·8Q\n±\u008d\u0091^ã|)\u0087®Ø\u0094Ð\u0001º\u0000\u0094*ãæ^¾\u0001þ¿ïw\\Ic\u009d($â\u0099g:óSuÿ¦@V\u0015J\u0006\u0016\u0081\u0005ÕuA\u0010\u007fñáÝãr\u008fíu±d(C\u0011\u001f¿\u0010\u0092\u008cÿ\u0094ä½ôæ¬l.\u0088d2\u009cÖ\u0010I\u009eF5\u0097\u0010\u0001¶Ò\r\u009cÂ÷ý\u0013Z(aü\u009f\u001bç]ð'¨ÉP\u0011=\"%l,at\u001b\u0012\u0018ÐîÚåª\u0094ÈQP;Êbí\u0011bÉuá\u0010v\u0007$\u00197x,\u0092ø\f4r094ÙH\u0017Þþ\u001c^ü\u0082o'^L\u009dmÎ0\u008c/T\u0084äò\u0082\u008d\u0018$>Eb\u0095\u008c%\u008d\u0084\u0094\t\u008e²ª\u001f\u008d`c\nQjØÛháe\u0098¯\u0088äY\u0017\u0092\u0092þÂò\u00ad~µ`%à±f\u000fsT0\u0099M:¥Sv6UÆ\u0093¿cÁÊQ*$º-ãq\u000e\u009dÔÜ°\u009bª\n\u0015otú\u0011ë\u009cpÕf\u0012\u000bÆ\u0098\u0087ÌóÁ<8wÓq\u0004)\u0001vÕHX\u0085\u0090pêj¬þØ\u007fXâ¡\u0080ûÄV\u0092P»\u0084]\u008böQ]\u00041U%Q\u0014ÒØ¼\rÀ\u0084\u0004âWüÜ½ÖÖæ\u0010FUGtåWì«\\Ñr·0\u0093b\u001e0\u008dç\u0098\u009cÖÇ-\u0005\u008fÌ/\u0098VI\u0090\u0082£\u0084¥;O°Y\u0018yö:¾\u009f\u0016®Øz\u0098»Ã\u009bÎ3âK\f\u0012ÿ4:\u0090»\u0018Ö¨G8\u00907ÕðL\u0004\u0012â\u0081\u0091(\u0091F ¼vÐ\u0086Þç\u0088Æ°¡3\u007fíç±\u0083\u0091\u0097ÿ{\u008aËÐÂ2\bÙ\u0002\t\u0095pn=´Säî\u0006\u00025b\u0090ê©w®\u0095Ð\u0096¨÷²W»\u0086\u0019\n!a¶«\u000e\u001då\u000fÓ^\u0092Å\u009c\u0015[\u0088¦ÂeI8°\u00969³¹_\u000b\u001d\u0094§,ý·\u000fÛz+Â\u0011fé\u0091Ò \u0095®ÜÅÖ¢-\u009f(u®\u0013éuç\u0092ûõ\u0001g¦3\u0017a½\u0007·Â.\u008cÅkÈèö5ÏÄû$\u0097Xmÿß2\u0016)A»²\u0004(eC¢º\r\u008b\u0087\u0096\u0003ª³Óçá)ë\u0097\f\u0019§K±eÛ¾ÞÔ)g\u0085}\u008dºaÌõºÚU(1t1)Ú\u0093\u0095¸MM\u0003ÆWÕ\u009f\u0098ôê¦\u0097_*Kf!\u0016m\u0099¸Ã\by_\u008eo\u0012s(\u0085ÊÏÜ\u009eÚ|¡R0²D,¼\u0097³g,¦=ðI&Ë\u0016÷7b\u0098Æ07¹M¥\u001f½ô»Á ÍÑeõ³\u000fe\u009f\t\u0086Puq¨\ts·hk¼²õ\u009cE -9h\u001e\u0006t¸0\u0011\"4\u000f¿\u0086'LÁ\u0002c\r(G\u0098+êãí.ÜÍøW·aäç©\u0006ý©\u008405\u008d\u0096\u0011H\u00101qq$ñË8s\u0010åU³7Ã\u000f\u0080\u0010\u0000\u0096®,~\u00adnk\u0010\\\b~9d$î\u0091h¯\u00820\u0013\u0092\u0003^ \u0005FA\u008f;4þÅ4°\u000e;Ú|wN;éíô´\u0084¤Éú\u0010·üì\u0090ùª\u00108½ÁÙû)%,\u0001\u0099y\u009dø¾ËÁ\u0010)»\u0001m=Ô\n¨\u0089Ø0rRárWP/}ò\u0011\u007f|%\u0081¥\u0015\u0004ú¸H#]Ð\u0083ê^Ç\u001bU®|\u001cÛ8rAJ¼wØ\u0018²¶\u009aò\u008b\u00897p»e\u001d\u0084\u001et6Yànâ@ù\u0082È&x-kº_\u0089F\u0096aÂ'èÐ.#»\u0090\u0001\u00ad\u001c\u0018Xðý=\u001f¤Ú?÷pHÓw|úÅ\f¥âKè¥»\rN^7ÿLÀ&hÏÜø\u0004UB7G\b±4\u001dL\u0090o¾N\u0019\u0002`_Ô\u009aYº\u0088{©IÍÃ\u0018\u0082\u001b\u0018þ ô\n\u0017IHCw\u0018\u0087\u0088¹\u0089\u0096\u0010'Éú÷p÷@§È-¾E\u0005s\u0082?i*û Çç\u0093\t\u0097O½>»dMþ÷?5\u000f\u0081Ûnã\u0005QbÝ4MèjÅ¦ W£PÀ9¾\u008e\u009b`I\u0017ù9®@¿\u001d=\u009dK@i«åÖM7î¾vúg\u008e9\btø\u008d\u0013E/!h\r\u0085ù\u0087:©µÇ\rËg\u0017Wã\u0007zÓàxSY\u0005?Ö¥Û{ûÛ\n\u0081E·í\u009a~ß\u008au\u0099oä ¡BIÎ2hxg~ä§?ö `!ëù1\u001cëæf»¶UÝ\ns/i°\u0010\u007fÏÎ\u0082\u0006%<d\u0094\u0018\u0086\r\u0093!\u0082\u0095HAj\u0005\u009acàÄ`\u0011|Ê_öþ\u0018#\u0097Þäm²ø®\u0080Ñ428)aé\fxºÓ<*Á\u009a \r@Ï\u00adwJ\u0089Ç'\u007fÄ\u00898½°\f\u008f92©Øþ\u0010 \u0006\u0095\u001e\u0000íuÇ&8FQù¸Ç\u009f\u009eÑÐ6Ò³Yu\u008f`>°(Ú\u0016=\\\u0086Yß\u008fØjo\u0081\u0098 \u0000ï,\u00042õ¦t\u0089\u0090¯jkÞy\u0088p^âïF>ÑH\u0090¯`-\u0001ú\u00056Ãæ\tSÿ\u008aË¥H\u009a\u0017ÊþÆÊ\u0019«ëNz\u007f\u008c\u0087iQ¶\u00ad\u009f½\u0099gPpü\u0002\u008eÔµÇ\u001fäþñ§\u000bx}4\u0092Ù\u001eîJ{'\u009aOÚÜ\u0019k/\u0003í\u0010{!Û\u0096¾_\u00adÉ+®QÁ\u009c¬ç)\u0010\nS¬\u0084,\u0082'·\u0082nWÐL\u00adó\u0018\u00903ð4&ùÆå\u0082\u0090%\u00adwhz¯/îVn\u0095>\u009bôå~#Là\u0089\u0001×UÞþU_\u0083\u0082õÆ6\u0014Íªù)A:/4\u0000¢Ö9\u0088\u009a\b\u009f\u0004g}ª×è\u00adÖÊA»±z\u0007\u0019S\u001e\b\u001d/v\u0005ÉZé'(x£É^µ\u001bñõ_J\u001f9/dvÙxÈÒ$\u0099çÓGAeÈ\u009dÓÐù\t¬Øz÷Ú6ñÜ\u0091\u0018Í\u0080ï©\u009f¼¨¢(\u0099\u0012h\u008eãC/\u001bPè¦ÊÛ¬éÆ\u001d¯Î[\u0085\u009cDJ¾É\u0093\u009føq\u0098é¹ú\u0014\u0017æ\u0095i\u0019v®íâÜGâb\u0004Öêi¶\u0092g\u0091¿\u000b\u0015\u00adm\u00ad\u0005\u0018àãH$\u001aÃtTïàiù½t³Ós\f¿e°\u009fh^\u007f(n\t¬Bë°k}&Z\u008bG!¿ÿ°5? ¹\u0096nkKÇ'=\u0018æ\u009cv\u0095N\u001cLå°\u008d~2 ÖW\bòà\nùR\u001b\u008b\u001d\u001d{\u009fJ-ßM²\u0012\rD\u0019lLJ\u007fý\u0091Ô×Ü \u0099^5Y)ù\u001dîJÇ\u0080û\tùÓàÖ\u001e/\"bW\u001cG\u0013#Oe÷P\u000f'HçéZÈâ°ªVßùª\u001aã\u0019O:[\u009dÛÝµ±ãìOTgoÄ\f»`Í\u009dÃ Û\u0096mMÀ\u0002IÁøAÄò\u0080ûÇ~Ïwu)úÎ\u0019\u0000\u0085\u0005Ù¢¸v×rrQ¢õ0¯\u0016Êb\u0002\u0013»å/â0\u0081\u0007jê\u008a\u009aÔyé\u0016¾O\u00adó4\u008an\u000eÉ·ùíä);Ü»Ñ ¶«\u000e9\u00937ÂÚ0`ß\u0001¢q\u0090Ð¡rn§âìÛ\u0015øÖ'²8W÷\u0083ñ+\u0081Ý¥ÝZ¬\u0085FPDý\u0014\u0081\u001aaÃT\u0088cß e´Hà¯\tñ<¬\u0091\u008e·æm©\u0094!â\u000f½¯i\u0005Û\u009c$¡ëOdþî3\u000eàn\u0016\\\u0084\r>í°\u001cVÁ:bïñ3\u0001\u0081ÔuÐÀwk\u0010¨\u008b\u001ay\u009dô¥ùT\u0099UX!%Æ\u0018à\u0003yô~A5¿\u00ad[!\u008eÉ\u0085ìM)¶4{\u0091\u0018Ñ\u0099@ÐÞ\u009d4¬Ñy|#I\u0018\u0004ã%<\u0085~%Y[¬çÞ+±\u001emò\u008e%Åú& ~$ª.\u0004\u009f~é\u001dc²ñ\n=£©¦ì+õØ.>\u0016d\u0012=@3e(\u001f\u001bõ\u0091\u009eÀ\u001d=GU\u0003¯ZÁa\"\u0087é\u0092.ÝuÐùä¯»~{iØ\u009e£cô*ÍF]õ"
         .length();
      char var21 = 'H';
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     b = var25;
                     c = new String[47];
                     g = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[7];
                     int var8 = 0;
                     String var9 = "¨\u0011\u0010Ä\u0012e\u0003\u001e¨Üaíe\"¥(]d\u0012`é\u008c(\u009b\u0092!·~yp\u0019f\u008b\u001f\n\u0006ð\u0019ç}";
                     int var10 = "¨\u0011\u0010Ä\u0012e\u0003\u001e¨Üaíe\"¥(]d\u0012`é\u008c(\u009b\u0092!·~yp\u0019f\u008b\u001f\n\u0006ð\u0019ç}".length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)(var13 >>> 56),
                                 (byte)(var13 >>> 48),
                                 (byte)(var13 >>> 40),
                                 (byte)(var13 >>> 32),
                                 (byte)(var13 >>> 24),
                                 (byte)(var13 >>> 16),
                                 (byte)(var13 >>> 8),
                                 (byte)var13
                              }
                           );
                           long var55 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    e = var11;
                                    f = new Integer[7];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = -3908289471548482042L;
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
                                    long var50 = (var4[0] & 255L) << 56
                                       | (var4[1] & 255L) << 48
                                       | (var4[2] & 255L) << 40
                                       | (var4[3] & 255L) << 32
                                       | (var4[4] & 255L) << 24
                                       | (var4[5] & 255L) << 16
                                       | (var4[6] & 255L) << 8
                                       | var4[7] & 255L;
                                    byte var41 = -1;
                                    h = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "O6\u001axéôö\u00020ÞtÕ¸®5\u008d";
                                 var10 = "O6\u001axéôö\u00020ÞtÕ¸®5\u008d".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = (var12[0] & 255L) << 56
                              | (var12[1] & 255L) << 48
                              | (var12[2] & 255L) << 40
                              | (var12[3] & 255L) << 32
                              | (var12[4] & 255L) << 24
                              | (var12[5] & 255L) << 16
                              | (var12[6] & 255L) << 8
                              | var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "\u007fÆ.GW\u0082=¿C3\fo\u0084\u0005\u0015¹(ÿ1\u009cÂHï#Ë]·\u0094ÊÏ¯%\u0081õ\u0094÷B\u009a#O$õ\u0084\t¸(·û\u0010#1M@³[«\u001b";
                  var24 = "\u007fÆ.GW\u0082=¿C3\fo\u0084\u0005\u0015¹(ÿ1\u009cÂHï#Ë]·\u0094ÊÏ¯%\u0081õ\u0094÷B\u009a#O$õ\u0084\t¸(·û\u0010#1M@³[«\u001b"
                     .length();
                  var21 = 16;
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6514;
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
            throw new RuntimeException("me/rerere/matrix/_/0t", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0t" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11658;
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
            throw new RuntimeException("me/rerere/matrix/_/0t", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/0t" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
