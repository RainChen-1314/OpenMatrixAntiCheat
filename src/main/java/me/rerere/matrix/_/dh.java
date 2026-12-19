package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerRiptideEvent;

public final class dh implements Listener {
   private static final long a = aq.a(-16577854736788729L, -5718961683830870566L, MethodHandles.lookup().lookupClass()).a(151815412469380L);

   @EventHandler
   public final void m_6_2594(@NotNull PlayerRiptideEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/dh.a J
      // 03: ldc2_w 23592956752120
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: invokevirtual org/bukkit/event/player/PlayerRiptideEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 11: astore 5
      // 13: iload 4
      // 15: ifeq 3e
      // 18: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 1b: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 1e: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 21: aload 5
      // 23: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 28: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 2b: dup
      // 2c: ifnonnull 3f
      // 2f: goto 36
      // 32: invokestatic me/rerere/matrix/_/dh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 35: athrow
      // 36: pop
      // 37: goto 3e
      // 3a: invokestatic me/rerere/matrix/_/dh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3d: athrow
      // 3e: return
      // 3f: astore 6
      // 41: aload 6
      // 43: invokevirtual me/rerere/matrix/_/mk.m_h_R7 ()Lme/rerere/matrix/_/jd;
      // 46: ldc2_w 1.5
      // 49: ldc2_w 4.0
      // 4c: ldc2_w 3.0
      // 4f: invokevirtual me/rerere/matrix/_/jd.h (DDD)V
      // 52: aload 6
      // 54: invokevirtual me/rerere/matrix/_/mk.m_h_R5 ()Lme/rerere/matrix/_/py;
      // 57: invokevirtual me/rerere/matrix/_/py.h ()Ljava/util/List;
      // 5a: checkcast java/lang/Iterable
      // 5d: astore 7
      // 5f: bipush 0
      // 60: istore 8
      // 62: aload 7
      // 64: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 69: astore 9
      // 6b: aload 9
      // 6d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 72: ifeq fc
      // 75: aload 9
      // 77: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 7c: astore 10
      // 7e: aload 10
      // 80: checkcast me/rerere/matrix/_/kf
      // 83: astore 11
      // 85: bipush 0
      // 86: istore 12
      // 88: iload 4
      // 8a: ifeq fd
      // 8d: iload 4
      // 8f: ifeq f7
      // 92: goto 99
      // 95: invokestatic me/rerere/matrix/_/dh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 98: athrow
      // 99: aload 11
      // 9b: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // 9e: invokevirtual me/rerere/matrix/_/jv.m_h_R1 ()Z
      // a1: ifeq f5
      // a4: goto ab
      // a7: invokestatic me/rerere/matrix/_/dh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // aa: athrow
      // ab: aload 6
      // ad: aload 11
      // af: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // b2: invokevirtual me/rerere/matrix/_/mk.h (Lme/rerere/matrix/_/jv;)Z
      // b5: iload 4
      // b7: ifeq ed
      // ba: goto c1
      // bd: invokestatic me/rerere/matrix/_/dh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // c0: athrow
      // c1: ifne f5
      // c4: goto cb
      // c7: invokestatic me/rerere/matrix/_/dh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ca: athrow
      // cb: aload 11
      // cd: iload 4
      // cf: ifeq f2
      // d2: goto d9
      // d5: invokestatic me/rerere/matrix/_/dh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // d8: athrow
      // d9: invokevirtual me/rerere/matrix/_/kf.m_h_R1 ()Lme/rerere/matrix/_/jv;
      // dc: aload 5
      // de: invokeinterface org/bukkit/entity/Player.getWorld ()Lorg/bukkit/World; 1
      // e3: invokevirtual me/rerere/matrix/_/jv.h (Lorg/bukkit/World;)Z
      // e6: goto ed
      // e9: invokestatic me/rerere/matrix/_/dh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ec: athrow
      // ed: ifeq f5
      // f0: aload 11
      // f2: invokevirtual me/rerere/matrix/_/kf.h ()V
      // f5: nop
      // f6: nop
      // f7: iload 4
      // f9: ifne 6b
      // fc: nop
      // fd: return
      // try (9 -> 19): 20 me/rerere/matrix/_/ls
      // try (11 -> 23): 24 me/rerere/matrix/_/ls
      // try (55 -> 59): 60 me/rerere/matrix/_/ls
      // try (57 -> 66): 67 me/rerere/matrix/_/ls
      // try (62 -> 75): 76 me/rerere/matrix/_/ls
      // try (69 -> 79): 80 me/rerere/matrix/_/ls
      // try (78 -> 85): 86 me/rerere/matrix/_/ls
      // try (82 -> 92): 93 me/rerere/matrix/_/ls
   }

   private static ls a(ls var0) {
      return var0;
   }
}
