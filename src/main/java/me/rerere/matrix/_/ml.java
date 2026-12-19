package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerShearEntityEvent;

public final class ml implements Listener {
   private static int fd_6_1574;
   private static final long a = aq.a(7732712681445050216L, 4171348659436294731L, MethodHandles.lookup().lookupClass()).a(224331074367441L);

   @EventHandler(ignoreCancelled = true)
   public final void m_6_3187(@NotNull PlayerShearEntityEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ml.a J
      // 03: ldc2_w 111861496199970
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: invokevirtual org/bukkit/event/player/PlayerShearEntityEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 11: getstatic org/bukkit/Material.SHEARS Lorg/bukkit/Material;
      // 14: iload 4
      // 16: ifeq 47
      // 19: invokeinterface org/bukkit/entity/Player.hasCooldown (Lorg/bukkit/Material;)Z 2
      // 1e: ifeq 39
      // 21: goto 28
      // 24: invokestatic me/rerere/matrix/_/ml.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 27: athrow
      // 28: aload 1
      // 29: bipush 1
      // 2a: invokevirtual org/bukkit/event/player/PlayerShearEntityEvent.setCancelled (Z)V
      // 2d: iload 4
      // 2f: ifne 4d
      // 32: goto 39
      // 35: invokestatic me/rerere/matrix/_/ml.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38: athrow
      // 39: aload 1
      // 3a: invokevirtual org/bukkit/event/player/PlayerShearEntityEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 3d: getstatic org/bukkit/Material.SHEARS Lorg/bukkit/Material;
      // 40: goto 47
      // 43: invokestatic me/rerere/matrix/_/ml.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 46: athrow
      // 47: bipush 2
      // 48: invokeinterface org/bukkit/entity/Player.setCooldown (Lorg/bukkit/Material;I)V 3
      // 4d: return
      // try (6 -> 13): 14 me/rerere/matrix/_/ls
      // try (11 -> 21): 22 me/rerere/matrix/_/ls
      // try (16 -> 27): 28 me/rerere/matrix/_/ls
   }

   public static void m_6_3188(int var0) {
      fd_6_1574 = var0;
   }

   public static int m_6_3189() {
      return fd_6_1574;
   }

   public static int m_2_3190() {
      int var0 = m_6_3189();

      try {
         return var0 == 0 ? 10 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      if (m_2_3190() != 0) {
         m_6_3188(34);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
