package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.entity.LivingEntity;

public class C_4K_199 {
   private int fd_6_744;
   private final Queue fd_0_745 = new ArrayDeque();
   @Nullable
   private WeakReference fd_4_746;
   private static int[] fd_2_747;
   private static final long a = aq.a(2387167904201743213L, -1142846863615302515L, MethodHandles.lookup().lookupClass()).a(17550527954731L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   public void m_0_1747(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast org/bukkit/entity/LivingEntity
      // 11: astore 2
      // 12: pop
      // 13: getstatic me/rerere/matrix/C__/C_4K_199.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 54467396260859
      // 1e: lxor
      // 1f: lstore 5
      // 21: dup2
      // 22: ldc2_w 33843233911294
      // 25: lxor
      // 26: lstore 7
      // 28: pop2
      // 29: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 2c: istore 9
      // 2e: aload 0
      // 2f: lload 7
      // 31: bipush 1
      // 32: anewarray 4
      // 35: dup_x2
      // 36: dup_x2
      // 37: pop
      // 38: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b: bipush 0
      // 3c: swap
      // 3d: aastore
      // 3e: invokevirtual me/rerere/matrix/C__/C_4K_199.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/entity/LivingEntity;
      // 41: astore 10
      // 43: aload 10
      // 45: iload 9
      // 47: ifeq 7a
      // 4a: ifnonnull 78
      // 4d: goto 54
      // 50: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 53: athrow
      // 54: aload 0
      // 55: lload 5
      // 57: bipush 1
      // 58: anewarray 4
      // 5b: dup_x2
      // 5c: dup_x2
      // 5d: pop
      // 5e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 61: bipush 0
      // 62: swap
      // 63: aastore
      // 64: invokevirtual me/rerere/matrix/C__/C_4K_199.m_6_R0 ([Ljava/lang/Object;)V
      // 67: aload 0
      // 68: new java/lang/ref/WeakReference
      // 6b: dup
      // 6c: aload 2
      // 6d: invokespecial java/lang/ref/WeakReference.<init> (Ljava/lang/Object;)V
      // 70: putfield me/rerere/matrix/C__/C_4K_199.fd_4_746 Ljava/lang/ref/WeakReference;
      // 73: return
      // 74: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 77: athrow
      // 78: aload 10
      // 7a: aload 2
      // 7b: invokeinterface org/bukkit/entity/LivingEntity.equals (Ljava/lang/Object;)Z 2
      // 80: ifne a9
      // 83: aload 0
      // 84: lload 5
      // 86: bipush 1
      // 87: anewarray 4
      // 8a: dup_x2
      // 8b: dup_x2
      // 8c: pop
      // 8d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 90: bipush 0
      // 91: swap
      // 92: aastore
      // 93: invokevirtual me/rerere/matrix/C__/C_4K_199.m_6_R0 ([Ljava/lang/Object;)V
      // 96: aload 0
      // 97: new java/lang/ref/WeakReference
      // 9a: dup
      // 9b: aload 2
      // 9c: invokespecial java/lang/ref/WeakReference.<init> (Ljava/lang/Object;)V
      // 9f: putfield me/rerere/matrix/C__/C_4K_199.fd_4_746 Ljava/lang/ref/WeakReference;
      // a2: goto a9
      // a5: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a8: athrow
      // a9: return
      // try (42 -> 46): 47 me/rerere/matrix/_/ls
      // try (45 -> 68): 68 me/rerere/matrix/_/ls
      // try (71 -> 92): 93 me/rerere/matrix/_/ls
   }

   public void m_6_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.fd_6_744 = a(28710, 5352578069568880486L ^ var2);
      this.fd_4_746 = null;
      this.fd_0_745.clear();
   }

   public void m_2_1753(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic me/rerere/matrix/C__/C_4K_199.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 8455106513467
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1e: istore 6
      // 20: aload 0
      // 21: lload 4
      // 23: bipush 1
      // 24: anewarray 4
      // 27: dup_x2
      // 28: dup_x2
      // 29: pop
      // 2a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d: bipush 0
      // 2e: swap
      // 2f: aastore
      // 30: invokevirtual me/rerere/matrix/C__/C_4K_199.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/entity/LivingEntity;
      // 33: astore 7
      // 35: iload 6
      // 37: ifeq 75
      // 3a: aload 7
      // 3c: ifnull ab
      // 3f: goto 46
      // 42: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 45: athrow
      // 46: aload 0
      // 47: dup
      // 48: getfield me/rerere/matrix/C__/C_4K_199.fd_6_744 I
      // 4b: bipush 1
      // 4c: iadd
      // 4d: putfield me/rerere/matrix/C__/C_4K_199.fd_6_744 I
      // 50: aload 0
      // 51: getfield me/rerere/matrix/C__/C_4K_199.fd_0_745 Ljava/util/Queue;
      // 54: new me/rerere/matrix/C__/C_1w_110
      // 57: dup
      // 58: aload 7
      // 5a: invokeinterface org/bukkit/entity/LivingEntity.getLocation ()Lorg/bukkit/Location; 1
      // 5f: invokevirtual org/bukkit/Location.clone ()Lorg/bukkit/Location;
      // 62: invokestatic me/rerere/matrix/_/nb.x ()J
      // 65: invokespecial me/rerere/matrix/C__/C_1w_110.<init> (Lorg/bukkit/Location;J)V
      // 68: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 6d: pop
      // 6e: goto 75
      // 71: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 74: athrow
      // 75: aload 0
      // 76: getfield me/rerere/matrix/C__/C_4K_199.fd_0_745 Ljava/util/Queue;
      // 79: iload 6
      // 7b: ifeq aa
      // 7e: invokeinterface java/util/Queue.size ()I 1
      // 83: sipush 10083
      // 86: ldc2_w 8734538072906136726
      // 89: lload 2
      // 8a: lxor
      // 8b: invokedynamic r (IJ)I bsm=me/rerere/matrix/C__/C_4K_199.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: if_icmple ab
      // 93: goto 9a
      // 96: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 99: athrow
      // 9a: aload 0
      // 9b: getfield me/rerere/matrix/C__/C_4K_199.fd_0_745 Ljava/util/Queue;
      // 9e: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // a3: goto aa
      // a6: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a9: athrow
      // aa: pop
      // ab: return
      // try (33 -> 37): 38 me/rerere/matrix/_/ls
      // try (35 -> 57): 58 me/rerere/matrix/_/ls
      // try (60 -> 71): 72 me/rerere/matrix/_/ls
      // try (64 -> 77): 78 me/rerere/matrix/_/ls
   }

   @NotNull
   public List m_6_R1(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic me/rerere/matrix/C__/C_4K_199.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: new java/util/ArrayList
      // 22: dup
      // 23: invokespecial java/util/ArrayList.<init> ()V
      // 26: astore 7
      // 28: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 2b: aload 0
      // 2c: getfield me/rerere/matrix/C__/C_4K_199.fd_0_745 Ljava/util/Queue;
      // 2f: invokeinterface java/util/Queue.iterator ()Ljava/util/Iterator; 1
      // 34: astore 8
      // 36: istore 6
      // 38: aload 8
      // 3a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3f: ifeq 7e
      // 42: aload 8
      // 44: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 49: checkcast me/rerere/matrix/C__/C_1w_110
      // 4c: astore 9
      // 4e: aload 9
      // 50: bipush 0
      // 51: anewarray 4
      // 54: invokevirtual me/rerere/matrix/C__/C_1w_110.m_6_R2 ([Ljava/lang/Object;)J
      // 57: lload 2
      // 58: lcmp
      // 59: iload 6
      // 5b: ifne 78
      // 5e: iflt 79
      // 61: goto 68
      // 64: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 67: athrow
      // 68: aload 7
      // 6a: aload 9
      // 6c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 71: goto 78
      // 74: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 77: athrow
      // 78: pop
      // 79: iload 6
      // 7b: ifeq 38
      // 7e: aload 7
      // 80: lload 4
      // 82: lconst_0
      // 83: lcmp
      // 84: ifle 49
      // 87: areturn
      // try (35 -> 44): 45 me/rerere/matrix/_/ls
      // try (43 -> 50): 51 me/rerere/matrix/_/ls
   }

   public Queue m_6_R2(Object[] var1) {
      return this.fd_0_745;
   }

   @Nullable
   public LivingEntity m_6_R3(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic me/rerere/matrix/C__/C_4K_199.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: getfield me/rerere/matrix/C__/C_4K_199.fd_4_746 Ljava/lang/ref/WeakReference;
      // 1b: iload 4
      // 1d: ifne 37
      // 20: ifnonnull 30
      // 23: goto 2a
      // 26: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 29: athrow
      // 2a: aconst_null
      // 2b: areturn
      // 2c: invokestatic me/rerere/matrix/C__/C_4K_199.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f: athrow
      // 30: aload 0
      // 31: getfield me/rerere/matrix/C__/C_4K_199.fd_4_746 Ljava/lang/ref/WeakReference;
      // 34: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
      // 37: checkcast org/bukkit/entity/LivingEntity
      // 3a: areturn
      // try (14 -> 19): 20 me/rerere/matrix/_/ls
      // try (18 -> 24): 24 me/rerere/matrix/_/ls
   }

   public int m_6_R4(Object[] var1) {
      return this.fd_6_744;
   }

   public static void m_6_1754(int[] var0) {
      fd_2_747 = var0;
   }

   public static int[] m_6_1755() {
      return fd_2_747;
   }

   static {
      m_6_1754(null);
      long var0 = a ^ 129874801622386L;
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
      String var6 = "\u0005Õè\u0085»Tè\u0003\u0086Å;\u00973VÜ©";
      int var7 = "\u0005Õè\u0085»Tè\u0003\u0086Å;\u00973VÜ©".length();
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
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13904;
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
            throw new RuntimeException("me/rerere/matrix/_/4K", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4K" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
