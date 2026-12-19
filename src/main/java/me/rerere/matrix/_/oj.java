package me.rerere.matrix._;

import com.destroystokyo.paper.event.server.ServerTickEndEvent;
import java.lang.invoke.MethodHandles;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class oj implements Listener {
   private static int[] fd_6_1596;
   private static final long a = aq.a(-308511721758479663L, 5614528664624986094L, MethodHandles.lookup().lookupClass()).a(106183706561492L);

   @EventHandler
   public final void m_6_3258(@NotNull ServerTickEndEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/oj.a J
      // 003: ldc2_w 44206024771201
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 00b: istore 4
      // 00d: getstatic me/rerere/matrix/misc/compatibility/FoliaSupport.INSTANCE Lme/rerere/matrix/misc/compatibility/FoliaSupport;
      // 010: invokevirtual me/rerere/matrix/misc/compatibility/FoliaSupport.isUsingFolia ()Z
      // 013: ifeq 0ac
      // 016: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 019: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 01c: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 01f: invokevirtual me/rerere/matrix/_/uk.h ()Ljava/util/Map;
      // 022: astore 5
      // 024: bipush 0
      // 025: istore 6
      // 027: aload 5
      // 029: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 02e: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 033: astore 7
      // 035: aload 7
      // 037: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 03c: ifeq 0a6
      // 03f: aload 7
      // 041: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 046: checkcast java/util/Map$Entry
      // 049: astore 8
      // 04b: aload 8
      // 04d: astore 9
      // 04f: bipush 0
      // 050: istore 10
      // 052: aload 9
      // 054: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 059: checkcast java/util/UUID
      // 05c: astore 11
      // 05e: aload 9
      // 060: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 065: checkcast me/rerere/matrix/_/mk
      // 068: astore 12
      // 06a: iload 4
      // 06c: ifeq 0a7
      // 06f: iload 4
      // 071: ifeq 0a1
      // 074: goto 07b
      // 077: invokestatic me/rerere/matrix/_/oj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07a: athrow
      // 07b: aload 12
      // 07d: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 080: checkcast org/bukkit/entity/Entity
      // 083: invokestatic org/bukkit/Bukkit.isOwnedByCurrentRegion (Lorg/bukkit/entity/Entity;)Z
      // 086: ifeq 09f
      // 089: goto 090
      // 08c: invokestatic me/rerere/matrix/_/oj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08f: athrow
      // 090: aload 12
      // 092: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 095: invokevirtual me/rerere/matrix/_/xe.t ()V
      // 098: goto 09f
      // 09b: invokestatic me/rerere/matrix/_/oj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09e: athrow
      // 09f: nop
      // 0a0: nop
      // 0a1: iload 4
      // 0a3: ifne 035
      // 0a6: nop
      // 0a7: iload 4
      // 0a9: ifne 11c
      // 0ac: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 0af: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 0b2: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0b5: invokevirtual me/rerere/matrix/_/uk.h ()Ljava/util/Map;
      // 0b8: astore 5
      // 0ba: bipush 0
      // 0bb: istore 6
      // 0bd: aload 5
      // 0bf: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 0c4: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0c9: astore 7
      // 0cb: aload 7
      // 0cd: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d2: ifeq 11b
      // 0d5: aload 7
      // 0d7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0dc: checkcast java/util/Map$Entry
      // 0df: astore 8
      // 0e1: aload 8
      // 0e3: astore 9
      // 0e5: bipush 0
      // 0e6: istore 10
      // 0e8: aload 9
      // 0ea: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0ef: checkcast java/util/UUID
      // 0f2: astore 11
      // 0f4: aload 9
      // 0f6: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 0fb: checkcast me/rerere/matrix/_/mk
      // 0fe: astore 12
      // 100: aload 12
      // 102: invokevirtual me/rerere/matrix/_/mk.m_h_R0 ()Lme/rerere/matrix/_/xe;
      // 105: invokevirtual me/rerere/matrix/_/xe.t ()V
      // 108: nop
      // 109: nop
      // 10a: iload 4
      // 10c: ifeq 11c
      // 10f: iload 4
      // 111: ifne 0cb
      // 114: goto 11b
      // 117: invokestatic me/rerere/matrix/_/oj.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 11a: athrow
      // 11b: nop
      // 11c: return
      // try (39 -> 43): 44 me/rerere/matrix/_/ls
      // try (41 -> 51): 52 me/rerere/matrix/_/ls
      // try (46 -> 57): 58 me/rerere/matrix/_/ls
      // try (97 -> 106): 107 me/rerere/matrix/_/ls
   }

   public static void m_6_3259(int[] var0) {
      fd_6_1596 = var0;
   }

   public static int[] m_6_3260() {
      return fd_6_1596;
   }

   static {
      if (m_6_3260() != null) {
         m_6_3259(new int[3]);
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
