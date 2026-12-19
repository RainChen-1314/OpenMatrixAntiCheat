package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public final class cm implements Listener {
   private static final long a = aq.a(-4271173933462670384L, 5738267814391249785L, MethodHandles.lookup().lookupClass()).a(137668150755433L);

   @EventHandler(priority = EventPriority.LOWEST)
   public final void m_6_2567(@NotNull PlayerMoveEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/cm.a J
      // 003: ldc2_w 85647469138931
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00b: istore 4
      // 00d: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 010: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 013: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 016: aload 1
      // 017: invokevirtual org/bukkit/event/player/PlayerMoveEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 01a: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 01f: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 022: dup
      // 023: ifnonnull 02c
      // 026: pop
      // 027: return
      // 028: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 02b: athrow
      // 02c: astore 5
      // 02e: iload 4
      // 030: ifne 068
      // 033: aload 1
      // 034: invokevirtual org/bukkit/event/player/PlayerMoveEvent.getTo ()Lorg/bukkit/Location;
      // 037: dup
      // 038: ifnull 060
      // 03b: goto 042
      // 03e: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 041: athrow
      // 042: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 045: dup
      // 046: ifnull 060
      // 049: goto 050
      // 04c: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 04f: athrow
      // 050: invokeinterface org/bukkit/World.getName ()Ljava/lang/String; 1
      // 055: dup
      // 056: ifnonnull 069
      // 059: goto 060
      // 05c: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05f: athrow
      // 060: pop
      // 061: goto 068
      // 064: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 067: athrow
      // 068: return
      // 069: astore 6
      // 06b: aload 5
      // 06d: bipush 0
      // 06e: anewarray 4
      // 071: invokevirtual me/rerere/matrix/_/mk.m_5_R0 ([Ljava/lang/Object;)Ljava/lang/String;
      // 074: iload 4
      // 076: ifne 0a4
      // 079: ifnonnull 08f
      // 07c: goto 083
      // 07f: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 082: athrow
      // 083: aload 5
      // 085: aload 6
      // 087: invokevirtual me/rerere/matrix/_/mk.m_6_3153 (Ljava/lang/String;)V
      // 08a: return
      // 08b: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08e: athrow
      // 08f: aload 5
      // 091: iload 4
      // 093: ifne 0bc
      // 096: bipush 0
      // 097: anewarray 4
      // 09a: invokevirtual me/rerere/matrix/_/mk.m_5_R0 ([Ljava/lang/Object;)Ljava/lang/String;
      // 09d: goto 0a4
      // 0a0: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a3: athrow
      // 0a4: aload 6
      // 0a6: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0a9: ifne 150
      // 0ac: aload 5
      // 0ae: aload 6
      // 0b0: invokevirtual me/rerere/matrix/_/mk.m_6_3153 (Ljava/lang/String;)V
      // 0b3: aload 5
      // 0b5: goto 0bc
      // 0b8: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bb: athrow
      // 0bc: invokevirtual me/rerere/matrix/_/mk.m_h_R5 ()Lme/rerere/matrix/_/py;
      // 0bf: invokevirtual me/rerere/matrix/_/py.h ()Ljava/util/List;
      // 0c2: checkcast java/lang/Iterable
      // 0c5: astore 7
      // 0c7: bipush 0
      // 0c8: istore 8
      // 0ca: aload 7
      // 0cc: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 0d1: astore 9
      // 0d3: aload 9
      // 0d5: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0da: ifeq 14f
      // 0dd: aload 9
      // 0df: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e4: astore 10
      // 0e6: aload 10
      // 0e8: checkcast me/rerere/matrix/_/kf
      // 0eb: astore 11
      // 0ed: bipush 0
      // 0ee: istore 12
      // 0f0: iload 4
      // 0f2: ifne 150
      // 0f5: iload 4
      // 0f7: ifne 14a
      // 0fa: goto 101
      // 0fd: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 100: athrow
      // 101: aload 11
      // 103: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // 106: invokevirtual me/rerere/matrix/_/jv.m_h_R1 ()Z
      // 109: ifeq 148
      // 10c: goto 113
      // 10f: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 112: athrow
      // 113: aload 5
      // 115: invokevirtual me/rerere/matrix/_/mk.m_x_R1 ()Z
      // 118: ifne 148
      // 11b: goto 122
      // 11e: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 121: athrow
      // 122: aload 11
      // 124: new org/bukkit/event/player/PlayerChangedWorldEvent
      // 127: dup
      // 128: aload 1
      // 129: invokevirtual org/bukkit/event/player/PlayerMoveEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 12c: aload 1
      // 12d: invokevirtual org/bukkit/event/player/PlayerMoveEvent.getTo ()Lorg/bukkit/Location;
      // 130: dup
      // 131: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 134: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 137: dup
      // 138: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 13b: invokespecial org/bukkit/event/player/PlayerChangedWorldEvent.<init> (Lorg/bukkit/entity/Player;Lorg/bukkit/World;)V
      // 13e: invokevirtual me/rerere/matrix/_/kf.h (Lorg/bukkit/event/player/PlayerChangedWorldEvent;)V
      // 141: goto 148
      // 144: invokestatic me/rerere/matrix/_/cm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 147: athrow
      // 148: nop
      // 149: nop
      // 14a: iload 4
      // 14c: ifeq 0d3
      // 14f: nop
      // 150: return
      // try (6 -> 17): 17 me/rerere/matrix/_/ls
      // try (20 -> 26): 27 me/rerere/matrix/_/ls
      // try (22 -> 32): 33 me/rerere/matrix/_/ls
      // try (29 -> 38): 39 me/rerere/matrix/_/ls
      // try (35 -> 42): 43 me/rerere/matrix/_/ls
      // try (47 -> 54): 55 me/rerere/matrix/_/ls
      // try (53 -> 61): 61 me/rerere/matrix/_/ls
      // try (63 -> 69): 70 me/rerere/matrix/_/ls
      // try (72 -> 79): 80 me/rerere/matrix/_/ls
      // try (102 -> 106): 107 me/rerere/matrix/_/ls
      // try (104 -> 113): 114 me/rerere/matrix/_/ls
      // try (109 -> 119): 120 me/rerere/matrix/_/ls
      // try (116 -> 136): 137 me/rerere/matrix/_/ls
   }

   private static ls a(ls var0) {
      return var0;
   }
}
