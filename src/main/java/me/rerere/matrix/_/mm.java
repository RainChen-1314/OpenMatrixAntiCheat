package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public final class mm implements Listener {
   private static boolean fd_6_1575;
   private static final long a = aq.a(5088685419257578318L, -1041614808414001349L, MethodHandles.lookup().lookupClass()).a(277025790091051L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   @EventHandler
   public final void m_6_3191(@NotNull EntityExplodeEvent var1) {
      long var2 = a ^ 23069802283165L;

      try {
         if (rj.fd_6A_1665) {
            var1.blockList().clear();
         }
      } catch (ls var4) {
         throw a(var4);
      }
   }

   @EventHandler
   public final void m_6_3192(@NotNull BlockPlaceEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/mm.a J
      // 03: ldc2_w 22326993357440
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: getstatic me/rerere/matrix/_/rj.fd_6A_1665 Z
      // 10: ifeq 7e
      // 13: aload 1
      // 14: invokevirtual org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced ()Lorg/bukkit/block/Block;
      // 17: iload 4
      // 19: ifeq 4c
      // 1c: goto 23
      // 1f: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 22: athrow
      // 23: invokeinterface org/bukkit/block/Block.getType ()Lorg/bukkit/Material; 1
      // 28: getstatic org/bukkit/Material.TNT Lorg/bukkit/Material;
      // 2b: if_acmpne 7e
      // 2e: goto 35
      // 31: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 34: athrow
      // 35: aload 1
      // 36: invokevirtual org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced ()Lorg/bukkit/block/Block;
      // 39: getstatic org/bukkit/Material.AIR Lorg/bukkit/Material;
      // 3c: invokeinterface org/bukkit/block/Block.setType (Lorg/bukkit/Material;)V 2
      // 41: aload 1
      // 42: invokevirtual org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced ()Lorg/bukkit/block/Block;
      // 45: goto 4c
      // 48: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4b: athrow
      // 4c: invokeinterface org/bukkit/block/Block.getWorld ()Lorg/bukkit/World; 1
      // 51: aload 1
      // 52: invokevirtual org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced ()Lorg/bukkit/block/Block;
      // 55: invokeinterface org/bukkit/block/Block.getLocation ()Lorg/bukkit/Location; 1
      // 5a: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 5d: ldc2_w 0.5
      // 60: dconst_0
      // 61: ldc2_w 0.5
      // 64: invokevirtual org/bukkit/Location.add (DDD)Lorg/bukkit/Location;
      // 67: ldc org/bukkit/entity/TNTPrimed
      // 69: invokeinterface org/bukkit/World.spawn (Lorg/bukkit/Location;Ljava/lang/Class;)Lorg/bukkit/entity/Entity; 3
      // 6e: checkcast org/bukkit/entity/TNTPrimed
      // 71: astore 5
      // 73: aload 5
      // 75: getstatic me/rerere/matrix/_/mm.e J
      // 78: l2i
      // 79: invokeinterface org/bukkit/entity/TNTPrimed.setFuseTicks (I)V 2
      // 7e: return
      // try (6 -> 12): 13 me/rerere/matrix/_/ls
      // try (8 -> 18): 19 me/rerere/matrix/_/ls
      // try (15 -> 27): 28 me/rerere/matrix/_/ls
   }

   @EventHandler
   public final void m_6_3193(@NotNull EntityDamageEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/mm.a J
      // 03: ldc2_w 12623208186279
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: getstatic me/rerere/matrix/_/rj.fd_6A_1665 Z
      // 10: ifeq 3c
      // 13: aload 1
      // 14: iload 4
      // 16: ifne 38
      // 19: goto 20
      // 1c: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f: athrow
      // 20: invokevirtual org/bukkit/event/entity/EntityDamageEvent.getCause ()Lorg/bukkit/event/entity/EntityDamageEvent$DamageCause;
      // 23: getstatic org/bukkit/event/entity/EntityDamageEvent$DamageCause.ENTITY_EXPLOSION Lorg/bukkit/event/entity/EntityDamageEvent$DamageCause;
      // 26: if_acmpne 3c
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f: athrow
      // 30: aload 1
      // 31: goto 38
      // 34: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 37: athrow
      // 38: dconst_0
      // 39: invokevirtual org/bukkit/event/entity/EntityDamageEvent.setDamage (D)V
      // 3c: return
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (8 -> 17): 18 me/rerere/matrix/_/ls
      // try (14 -> 21): 22 me/rerere/matrix/_/ls
   }

   public final void m_6_3194(@NotNull PlayerInteractEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/mm.a J
      // 03: ldc2_w 134740980181656
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: invokevirtual org/bukkit/event/player/PlayerInteractEvent.getAction ()Lorg/bukkit/event/block/Action;
      // 11: getstatic org/bukkit/event/block/Action.LEFT_CLICK_BLOCK Lorg/bukkit/event/block/Action;
      // 14: if_acmpne d7
      // 17: getstatic me/rerere/matrix/_/w.opacity Lme/rerere/matrix/_/q;
      // 1a: getstatic me/rerere/matrix/_/w.weight Lme/rerere/matrix/_/w;
      // 1d: invokevirtual me/rerere/matrix/_/q.h (Lme/rerere/matrix/_/w;)Z
      // 20: ifeq 63
      // 23: goto 2a
      // 26: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 29: athrow
      // 2a: aload 1
      // 2b: invokevirtual org/bukkit/event/player/PlayerInteractEvent.getClickedBlock ()Lorg/bukkit/block/Block;
      // 2e: dup
      // 2f: ifnull 5a
      // 32: goto 39
      // 35: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38: athrow
      // 39: invokeinterface org/bukkit/block/Block.getBlockData ()Lorg/bukkit/block/data/BlockData; 1
      // 3e: dup
      // 3f: ifnull 5a
      // 42: goto 49
      // 45: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 48: athrow
      // 49: invokeinterface org/bukkit/block/data/BlockData.getAsString ()Ljava/lang/String; 1
      // 4e: iload 4
      // 50: ifeq aa
      // 53: goto 5a
      // 56: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 59: athrow
      // 5a: pop
      // 5b: aconst_null
      // 5c: goto aa
      // 5f: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 62: athrow
      // 63: aload 1
      // 64: invokevirtual org/bukkit/event/player/PlayerInteractEvent.getClickedBlock ()Lorg/bukkit/block/Block;
      // 67: iload 4
      // 69: ifne 98
      // 6c: aload 1
      // 6d: invokevirtual org/bukkit/event/player/PlayerInteractEvent.getClickedBlock ()Lorg/bukkit/block/Block;
      // 70: dup
      // 71: ifnull 97
      // 74: goto 7b
      // 77: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7a: athrow
      // 7b: invokeinterface org/bukkit/block/Block.getState ()Lorg/bukkit/block/BlockState; 1
      // 80: dup
      // 81: ifnull 97
      // 84: goto 8b
      // 87: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8a: athrow
      // 8b: invokeinterface org/bukkit/block/BlockState.getData ()Lorg/bukkit/material/MaterialData; 1
      // 90: goto 99
      // 93: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 96: athrow
      // 97: pop
      // 98: aconst_null
      // 99: bipush 2
      // 9a: anewarray 4
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 1
      // a0: swap
      // a1: aastore
      // a2: dup_x1
      // a3: swap
      // a4: bipush 0
      // a5: swap
      // a6: aastore
      // a7: invokestatic me/rerere/matrix/_/mm.m_6_3195 ([Ljava/lang/Object;)Ljava/lang/String;
      // aa: astore 5
      // ac: iload 4
      // ae: ifne c6
      // b1: aload 5
      // b3: dup
      // b4: ifnonnull d3
      // b7: goto be
      // ba: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // bd: athrow
      // be: pop
      // bf: goto c6
      // c2: invokestatic me/rerere/matrix/_/mm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // c5: athrow
      // c6: sipush 26085
      // c9: ldc2_w 4771767586860181791
      // cc: lload 2
      // cd: lxor
      // ce: invokedynamic s (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/mm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: invokestatic org/bukkit/Bukkit.broadcastMessage (Ljava/lang/String;)I
      // d6: pop
      // d7: return
      // try (6 -> 14): 15 me/rerere/matrix/_/ls
      // try (10 -> 21): 22 me/rerere/matrix/_/ls
      // try (17 -> 27): 28 me/rerere/matrix/_/ls
      // try (24 -> 33): 34 me/rerere/matrix/_/ls
      // try (30 -> 39): 39 me/rerere/matrix/_/ls
      // try (41 -> 49): 50 me/rerere/matrix/_/ls
      // try (45 -> 55): 56 me/rerere/matrix/_/ls
      // try (52 -> 60): 60 me/rerere/matrix/_/ls
      // try (78 -> 83): 84 me/rerere/matrix/_/ls
      // try (80 -> 87): 88 me/rerere/matrix/_/ls
   }

   public static void m_6_3196(boolean var0) {
      fd_6_1575 = var0;
   }

   public static boolean m_2_3197() {
      return fd_6_1575;
   }

   public static boolean m_6_3198() {
      boolean var0 = m_2_3197();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var5 = a ^ 6276754292006L;
      m_6_3196(true);
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[2];
      int var12 = 0;
      String var11 = "koººB4o\u001a\u0004³\u0087C\b\u009e¬n\u0010AHC²\u001c<¤\u0087Ú5µ2\u0089.öf";
      int var13 = "koººB4o\u001a\u0004³\u0087C\b\u009e¬n\u0010AHC²\u001c<¤\u0087Ú5µ2\u0089.öf".length();
      char var10 = 16;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new String[2];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -6960902351684063481L;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14699;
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
            throw new RuntimeException("me/rerere/matrix/_/mm", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/mm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
