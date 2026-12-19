package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_17_71;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class rl implements Listener {
   private static final int fd_2_1671;
   @NotNull
   private final Map fd_6_1672 = C_17_71.m_6_R3(new Object[0]);
   private static int fd_0_1673;
   private static final long a = aq.a(1363626204915579894L, 2332141397063948185L, MethodHandles.lookup().lookupClass()).a(177891354951848L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   @EventHandler
   public void m_6_3459(@NotNull PlayerQuitEvent var1) {
      this.fd_6_1672.remove(var1.getPlayer().getUniqueId());
   }

   @NotNull
   public Set m_6_R0(Object[] var1) {
      return this.fd_6_1672.keySet();
   }

   @NotNull
   public static Location m_6_3462(@NotNull Location var0) {
      return new Location(var0.getWorld(), var0.getX(), var0.getY(), var0.getZ(), var0.getYaw(), var0.getPitch());
   }

   public rl() {
      Bukkit.getPluginManager().registerEvents(this, Matrix.m_x_R0());
   }

   public Queue m_6_3463(@NotNull Player param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/rl.a J
      // 03: ldc2_w 123900513372352
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: getfield me/rerere/matrix/_/rl.fd_6_1672 Ljava/util/Map;
      // 11: aload 1
      // 12: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 17: iload 4
      // 19: ifeq 3c
      // 1c: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 21: ifeq 45
      // 24: goto 2b
      // 27: invokestatic me/rerere/matrix/_/rl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2a: athrow
      // 2b: aload 0
      // 2c: getfield me/rerere/matrix/_/rl.fd_6_1672 Ljava/util/Map;
      // 2f: aload 1
      // 30: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 35: goto 3c
      // 38: invokestatic me/rerere/matrix/_/rl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3b: athrow
      // 3c: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 41: checkcast java/util/Queue
      // 44: areturn
      // 45: new java/util/ArrayDeque
      // 48: dup
      // 49: invokespecial java/util/ArrayDeque.<init> ()V
      // 4c: areturn
      // try (6 -> 14): 15 me/rerere/matrix/_/ls
      // try (12 -> 21): 22 me/rerere/matrix/_/ls
   }

   public Queue m_6_R1(Object[] param1) {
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
      // 04: checkcast java/util/UUID
      // 07: astore 2
      // 08: pop
      // 09: getstatic me/rerere/matrix/_/rl.a J
      // 0c: ldc2_w 126021306908956
      // 0f: lxor
      // 10: lstore 3
      // 11: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 14: istore 5
      // 16: aload 0
      // 17: getfield me/rerere/matrix/_/rl.fd_6_1672 Ljava/util/Map;
      // 1a: aload 2
      // 1b: iload 5
      // 1d: ifne 3b
      // 20: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 25: ifeq 44
      // 28: goto 2f
      // 2b: invokestatic me/rerere/matrix/_/rl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2e: athrow
      // 2f: aload 0
      // 30: getfield me/rerere/matrix/_/rl.fd_6_1672 Ljava/util/Map;
      // 33: aload 2
      // 34: goto 3b
      // 37: invokestatic me/rerere/matrix/_/rl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3a: athrow
      // 3b: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 40: checkcast java/util/Queue
      // 43: areturn
      // 44: new java/util/ArrayDeque
      // 47: dup
      // 48: invokespecial java/util/ArrayDeque.<init> ()V
      // 4b: areturn
      // try (13 -> 20): 21 me/rerere/matrix/_/ls
      // try (18 -> 26): 27 me/rerere/matrix/_/ls
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void m_6_3464(@NotNull PlayerMoveEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/rl.a J
      // 03: ldc2_w 43309592342256
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: invokevirtual org/bukkit/event/player/PlayerMoveEvent.getTo ()Lorg/bukkit/Location;
      // 0c: astore 5
      // 0e: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 11: aload 1
      // 12: invokevirtual org/bukkit/event/player/PlayerMoveEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 15: astore 6
      // 17: istore 4
      // 19: aload 5
      // 1b: iload 4
      // 1d: ifne 3b
      // 20: ifnonnull 2b
      // 23: goto 2a
      // 26: invokestatic me/rerere/matrix/_/rl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 29: athrow
      // 2a: return
      // 2b: aload 0
      // 2c: getfield me/rerere/matrix/_/rl.fd_6_1672 Ljava/util/Map;
      // 2f: aload 6
      // 31: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 36: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3b: checkcast java/util/Queue
      // 3e: astore 7
      // 40: aload 7
      // 42: iload 4
      // 44: ifne 86
      // 47: ifnonnull 6d
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/_/rl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: new java/util/ArrayDeque
      // 54: dup
      // 55: invokespecial java/util/ArrayDeque.<init> ()V
      // 58: astore 7
      // 5a: aload 0
      // 5b: getfield me/rerere/matrix/_/rl.fd_6_1672 Ljava/util/Map;
      // 5e: aload 6
      // 60: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 65: aload 7
      // 67: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 6c: pop
      // 6d: aload 7
      // 6f: new me/rerere/matrix/C__/C_1w_110
      // 72: dup
      // 73: aload 5
      // 75: invokestatic me/rerere/matrix/_/rl.m_6_3462 (Lorg/bukkit/Location;)Lorg/bukkit/Location;
      // 78: invokestatic me/rerere/matrix/_/nb.x ()J
      // 7b: invokespecial me/rerere/matrix/C__/C_1w_110.<init> (Lorg/bukkit/Location;J)V
      // 7e: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 83: pop
      // 84: aload 7
      // 86: iload 4
      // 88: ifne b5
      // 8b: invokeinterface java/util/Queue.size ()I 1
      // 90: sipush 16241
      // 93: ldc2_w 407119134606698036
      // 96: lload 2
      // 97: lxor
      // 98: invokedynamic y (IJ)I bsm=me/rerere/matrix/_/rl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: if_icmple b6
      // a0: goto a7
      // a3: invokestatic me/rerere/matrix/_/rl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a6: athrow
      // a7: aload 7
      // a9: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // ae: goto b5
      // b1: invokestatic me/rerere/matrix/_/rl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b4: athrow
      // b5: pop
      // b6: return
      // try (12 -> 16): 17 me/rerere/matrix/_/ls
      // try (27 -> 31): 32 me/rerere/matrix/_/ls
      // try (55 -> 64): 65 me/rerere/matrix/_/ls
      // try (57 -> 69): 70 me/rerere/matrix/_/ls
   }

   public static void m_6_3465(int var0) {
      fd_0_1673 = var0;
   }

   public static int m_6_3466() {
      return fd_0_1673;
   }

   public static int m_2_3467() {
      int var0 = m_6_3466();

      try {
         return var0 == 0 ? 125 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_6_3465(109);
      long var0 = a ^ 127912512453390L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "ßÖ\u0084m4cQ fñ×\u0086Ä\u0017Î¶";
      int var7 = "ßÖ\u0084m4cQ fñ×\u0086Ä\u0017Î¶".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new Integer[2];
      fd_2_1671 = a(7896, var0 ^ 4036328034253738594L);
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13227;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/rl", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/rl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
