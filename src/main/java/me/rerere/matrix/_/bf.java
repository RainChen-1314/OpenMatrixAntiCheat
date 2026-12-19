package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLoginEvent;

public final class bf implements Runnable, Listener {
   @NotNull
   private final ConcurrentHashMap fd_6_1169 = new ConcurrentHashMap();
   private static int[] fd_2_1170;
   private static final long a = aq.a(-1824745549494303432L, 845556631297228367L, MethodHandles.lookup().lookupClass()).a(211428194376975L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long[] f;
   private static final Long[] g;
   private static final Map h;

   @Override
   public void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/bf.a J
      // 03: ldc2_w 95619422275943
      // 06: lxor
      // 07: lstore 1
      // 08: new java/util/ArrayList
      // 0b: dup
      // 0c: invokespecial java/util/ArrayList.<init> ()V
      // 0f: checkcast java/util/List
      // 12: astore 4
      // 14: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 17: aload 0
      // 18: getfield me/rerere/matrix/_/bf.fd_6_1169 Ljava/util/concurrent/ConcurrentHashMap;
      // 1b: checkcast java/util/Map
      // 1e: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 23: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 28: astore 5
      // 2a: istore 3
      // 2b: aload 5
      // 2d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 32: ifeq 93
      // 35: aload 5
      // 37: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3c: checkcast java/util/Map$Entry
      // 3f: astore 6
      // 41: aload 6
      // 43: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 48: checkcast java/util/UUID
      // 4b: astore 7
      // 4d: aload 6
      // 4f: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 54: checkcast java/lang/Number
      // 57: invokevirtual java/lang/Number.longValue ()J
      // 5a: lstore 8
      // 5c: iload 3
      // 5d: ifne a0
      // 60: invokestatic java/lang/System.currentTimeMillis ()J
      // 63: lload 8
      // 65: lsub
      // 66: getstatic me/rerere/matrix/_/hi.fd_6o_1381 I
      // 69: getstatic me/rerere/matrix/_/bf.e J
      // 6c: l2i
      // 6d: imul
      // 6e: i2l
      // 6f: lcmp
      // 70: iload 3
      // 71: ifne 8e
      // 74: goto 7b
      // 77: invokestatic me/rerere/matrix/_/bf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7a: athrow
      // 7b: ifle 2b
      // 7e: goto 85
      // 81: invokestatic me/rerere/matrix/_/bf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 84: athrow
      // 85: aload 4
      // 87: aload 7
      // 89: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 8e: pop
      // 8f: iload 3
      // 90: ifeq 2b
      // 93: aload 4
      // 95: aload 0
      // 96: invokedynamic accept (Lme/rerere/matrix/_/bf;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, me/rerere/matrix/_/bf.m_6_R1 (Lme/rerere/matrix/_/bf;Ljava/util/UUID;)V, (Ljava/util/UUID;)V ]
      // 9b: invokeinterface java/util/List.forEach (Ljava/util/function/Consumer;)V 2
      // a0: return
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (35 -> 50): 51 me/rerere/matrix/_/ls
   }

   public final void m_6_2529(@NotNull UUID var1) {
      FoliaSupport.INSTANCE.runAtGlobalScheduler(() -> {
         this.fd_6_1169.put(var1, System.currentTimeMillis());
         return Unit.INSTANCE;
      });
   }

   @EventHandler
   public final void m_6_2532(@NotNull PlayerLoginEvent param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/bf.a J
      // 03: ldc2_w 19557104159816
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: invokevirtual org/bukkit/event/player/PlayerLoginEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 11: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 16: astore 5
      // 18: aload 0
      // 19: getfield me/rerere/matrix/_/bf.fd_6_1169 Ljava/util/concurrent/ConcurrentHashMap;
      // 1c: aload 5
      // 1e: invokevirtual java/util/concurrent/ConcurrentHashMap.containsKey (Ljava/lang/Object;)Z
      // 21: ifeq f2
      // 24: invokestatic java/lang/System.currentTimeMillis ()J
      // 27: aload 0
      // 28: getfield me/rerere/matrix/_/bf.fd_6_1169 Ljava/util/concurrent/ConcurrentHashMap;
      // 2b: aload 5
      // 2d: invokevirtual java/util/concurrent/ConcurrentHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 30: dup
      // 31: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 34: checkcast java/lang/Number
      // 37: invokevirtual java/lang/Number.longValue ()J
      // 3a: lsub
      // 3b: lstore 6
      // 3d: lload 6
      // 3f: sipush 18451
      // 42: ldc2_w 2584443254174223026
      // 45: lload 2
      // 46: lxor
      // 47: invokedynamic j (IJ)J bsm=me/rerere/matrix/_/bf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: getstatic me/rerere/matrix/_/hi.fd_6o_1381 I
      // 4f: i2l
      // 50: lmul
      // 51: lcmp
      // 52: iload 4
      // 54: ifne 7e
      // 57: ifge f2
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/_/bf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: aload 1
      // 62: invokevirtual org/bukkit/event/player/PlayerLoginEvent.getPlayer ()Lorg/bukkit/entity/Player;
      // 65: sipush 3451
      // 68: ldc2_w 5864934793543056102
      // 6b: lload 2
      // 6c: lxor
      // 6d: invokedynamic q (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/bf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: invokeinterface org/bukkit/entity/Player.hasPermission (Ljava/lang/String;)Z 2
      // 77: goto 7e
      // 7a: invokestatic me/rerere/matrix/_/bf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7d: athrow
      // 7e: iload 4
      // 80: ifne 90
      // 83: ifne f2
      // 86: goto 8d
      // 89: invokestatic me/rerere/matrix/_/bf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8c: athrow
      // 8d: getstatic me/rerere/matrix/_/hi.fd_6o_1381 I
      // 90: i2l
      // 91: sipush 7429
      // 94: ldc2_w 9190923373531783077
      // 97: lload 2
      // 98: lxor
      // 99: invokedynamic j (IJ)J bsm=me/rerere/matrix/_/bf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: lmul
      // 9f: lload 6
      // a1: lsub
      // a2: lstore 8
      // a4: lload 8
      // a6: sipush 7429
      // a9: ldc2_w 9190923373531783077
      // ac: lload 2
      // ad: lxor
      // ae: invokedynamic j (IJ)J bsm=me/rerere/matrix/_/bf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: ldiv
      // b4: lstore 8
      // b6: iload 4
      // b8: ifne d3
      // bb: lload 8
      // bd: lconst_0
      // be: lcmp
      // bf: ifne cc
      // c2: goto c9
      // c5: invokestatic me/rerere/matrix/_/bf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // c8: athrow
      // c9: lconst_1
      // ca: lstore 8
      // cc: aload 1
      // cd: getstatic org/bukkit/event/player/PlayerLoginEvent$Result.KICK_OTHER Lorg/bukkit/event/player/PlayerLoginEvent$Result;
      // d0: invokevirtual org/bukkit/event/player/PlayerLoginEvent.setResult (Lorg/bukkit/event/player/PlayerLoginEvent$Result;)V
      // d3: aload 1
      // d4: getstatic me/rerere/matrix/_/al.fd_6g_1157 Ljava/lang/String;
      // d7: sipush 30947
      // da: ldc2_w 1402603288432119679
      // dd: lload 2
      // de: lxor
      // df: invokedynamic q (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/bf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: lload 8
      // e6: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // e9: bipush 0
      // ea: bipush 4
      // eb: aconst_null
      // ec: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // ef: invokevirtual org/bukkit/event/player/PlayerLoginEvent.setKickMessage (Ljava/lang/String;)V
      // f2: return
      // try (26 -> 39): 40 me/rerere/matrix/_/ls
      // try (38 -> 50): 51 me/rerere/matrix/_/ls
      // try (53 -> 56): 57 me/rerere/matrix/_/ls
      // try (78 -> 84): 85 me/rerere/matrix/_/ls
   }

   public static void m_6_2533(int[] var0) {
      fd_2_1170 = var0;
   }

   public static int[] m_6_2534() {
      return fd_2_1170;
   }

   static {
      m_6_2533(null);
      long var16 = a ^ 74858865579492L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[2];
      int var23 = 0;
      String var22 = "\u0000«:`\u0001h5>¹Ä\u0019Ã\u0087\u0095$§\u009fmtªF\bÞÈ\u009f®MeZIÿ\f\u0000`8\u009a\u0013Ë\u0000²\u001d\u0089öAknÇE\u0018\u0018åÇnbÃ!´y@G\u0017ò\u001f*\u001bKµÄÇL}\u001b\u008d";
      int var24 = "\u0000«:`\u0001h5>¹Ä\u0019Ã\u0087\u0095$§\u009fmtªF\bÞÈ\u009f®MeZIÿ\f\u0000`8\u009a\u0013Ë\u0000²\u001d\u0089öAknÇE\u0018\u0018åÇnbÃ!´y@G\u0017ò\u001f*\u001bKµÄÇL}\u001b\u008d"
         .length();
      char var21 = '0';
      int var20 = -1;

      while (true) {
         byte[] var26 = var18.doFinal(var22.substring(++var20, var20 + var21).getBytes("ISO-8859-1"));
         String var34 = a(var26).intern();
         int var10001 = -1;
         var25[var23++] = var34;
         if ((var20 += var21) >= var24) {
            b = var25;
            c = new String[2];
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)(var16 << var12 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var13 = 1132603262651040175L;
            byte[] var15 = var11.doFinal(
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
            long var37 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var10001 = (byte)-1;
            e = var37;
            h = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "Ê{\u001az\u009e\u0090è¿¨7±àã\u009f1¹";
            int var5 = "Ê{\u001az\u009e\u0090è¿¨7±àã\u009f1¹".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte[] var10 = var0.doFinal(
                  new byte[]{
                     (byte)(var8 >>> 56),
                     (byte)(var8 >>> 48),
                     (byte)(var8 >>> 40),
                     (byte)(var8 >>> 32),
                     (byte)(var8 >>> 24),
                     (byte)(var8 >>> 16),
                     (byte)(var8 >>> 8),
                     (byte)var8
                  }
               );
               long var10004 = (var10[0] & 255L) << 56
                  | (var10[1] & 255L) << 48
                  | (var10[2] & 255L) << 40
                  | (var10[3] & 255L) << 32
                  | (var10[4] & 255L) << 24
                  | (var10[5] & 255L) << 16
                  | (var10[6] & 255L) << 8
                  | var10[7] & 255L;
               byte var41 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            f = var6;
            g = new Long[2];
            return;
         }

         var21 = var22.charAt(var20);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14338;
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
            throw new RuntimeException("me/rerere/matrix/_/bf", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/bf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3391;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/bf", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/bf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
