package me.rerere.matrix._;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.lang.invoke.MethodHandles;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_4_178;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Chunk;
import org.bukkit.Location;

public final class bg {
   @NotNull
   private final Cache fd_6_1171;
   private static String fd_2_1172;
   private static final long a = aq.a(-670881694922284971L, 8481921583287777792L, MethodHandles.lookup().lookupClass()).a(255438492538870L);
   private static final long b;

   public bg() {
      long var1 = a ^ 56345289702656L;
      super();
      this.fd_6_1171 = CacheBuilder.newBuilder().expireAfterWrite(b, TimeUnit.SECONDS).build();
   }

   public final void m_6_2535(@NotNull Chunk var1) {
      this.fd_6_1171.put(new C_4_178(var1.getWorld().getName(), var1.getX(), var1.getZ()), nb.x());
   }

   public final boolean h(@NotNull Location param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/bg.a J
      // 03: ldc2_w 31112832961294
      // 06: lxor
      // 07: lstore 4
      // 09: aload 1
      // 0a: invokevirtual org/bukkit/Location.getWorld ()Lorg/bukkit/World;
      // 0d: dup
      // 0e: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 11: invokeinterface org/bukkit/World.getName ()Ljava/lang/String; 1
      // 16: astore 7
      // 18: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1b: aload 1
      // 1c: invokevirtual org/bukkit/Location.getBlockX ()I
      // 1f: bipush 4
      // 20: ishr
      // 21: istore 8
      // 23: istore 6
      // 25: aload 1
      // 26: invokevirtual org/bukkit/Location.getBlockZ ()I
      // 29: bipush 4
      // 2a: ishr
      // 2b: istore 9
      // 2d: new me/rerere/matrix/C__/C_4_178
      // 30: dup
      // 31: aload 7
      // 33: iload 8
      // 35: iload 9
      // 37: invokespecial me/rerere/matrix/C__/C_4_178.<init> (Ljava/lang/String;II)V
      // 3a: astore 10
      // 3c: iload 6
      // 3e: ifne 65
      // 41: aload 0
      // 42: getfield me/rerere/matrix/_/bg.fd_6_1171 Lcom/google/common/cache/Cache;
      // 45: aload 10
      // 47: invokeinterface com/google/common/cache/Cache.getIfPresent (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 4c: checkcast java/lang/Long
      // 4f: dup
      // 50: ifnull 64
      // 53: goto 5a
      // 56: invokestatic me/rerere/matrix/_/bg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 59: athrow
      // 5a: invokevirtual java/lang/Long.longValue ()J
      // 5d: goto 67
      // 60: invokestatic me/rerere/matrix/_/bg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 63: athrow
      // 64: pop
      // 65: bipush 0
      // 66: ireturn
      // 67: lstore 11
      // 69: invokestatic me/rerere/matrix/_/nb.x ()J
      // 6c: lload 11
      // 6e: lsub
      // 6f: lload 2
      // 70: lcmp
      // 71: iload 6
      // 73: ifne 81
      // 76: ifgt 84
      // 79: goto 80
      // 7c: invokestatic me/rerere/matrix/_/bg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7f: athrow
      // 80: bipush 1
      // 81: goto 85
      // 84: bipush 0
      // 85: ireturn
      // try (29 -> 38): 39 me/rerere/matrix/_/ls
      // try (31 -> 43): 43 me/rerere/matrix/_/ls
      // try (49 -> 57): 58 me/rerere/matrix/_/ls
   }

   public final boolean m_6_2536(long param1, @NotNull Chunk param3, byte param4, long param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 1
      // 01: bipush 8
      // 03: lshl
      // 04: iload 4
      // 06: i2l
      // 07: bipush 56
      // 09: lshl
      // 0a: bipush 56
      // 0c: lushr
      // 0d: lor
      // 0e: getstatic me/rerere/matrix/_/bg.a J
      // 11: lxor
      // 12: lstore 7
      // 14: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 17: istore 9
      // 19: aload 3
      // 1a: invokeinterface org/bukkit/Chunk.getWorld ()Lorg/bukkit/World; 1
      // 1f: invokeinterface org/bukkit/World.getName ()Ljava/lang/String; 1
      // 24: astore 10
      // 26: new me/rerere/matrix/C__/C_4_178
      // 29: dup
      // 2a: aload 10
      // 2c: aload 3
      // 2d: invokeinterface org/bukkit/Chunk.getX ()I 1
      // 32: aload 3
      // 33: invokeinterface org/bukkit/Chunk.getZ ()I 1
      // 38: invokespecial me/rerere/matrix/C__/C_4_178.<init> (Ljava/lang/String;II)V
      // 3b: astore 11
      // 3d: iload 9
      // 3f: ifeq 66
      // 42: aload 0
      // 43: getfield me/rerere/matrix/_/bg.fd_6_1171 Lcom/google/common/cache/Cache;
      // 46: aload 11
      // 48: invokeinterface com/google/common/cache/Cache.getIfPresent (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 4d: checkcast java/lang/Long
      // 50: dup
      // 51: ifnull 65
      // 54: goto 5b
      // 57: invokestatic me/rerere/matrix/_/bg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5a: athrow
      // 5b: invokevirtual java/lang/Long.longValue ()J
      // 5e: goto 68
      // 61: invokestatic me/rerere/matrix/_/bg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 64: athrow
      // 65: pop
      // 66: bipush 0
      // 67: ireturn
      // 68: lstore 12
      // 6a: invokestatic me/rerere/matrix/_/nb.x ()J
      // 6d: lload 12
      // 6f: lsub
      // 70: lload 5
      // 72: lcmp
      // 73: iload 9
      // 75: ifeq 83
      // 78: ifgt 86
      // 7b: goto 82
      // 7e: invokestatic me/rerere/matrix/_/bg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 81: athrow
      // 82: bipush 1
      // 83: goto 87
      // 86: bipush 0
      // 87: ireturn
      // try (28 -> 37): 38 me/rerere/matrix/_/ls
      // try (30 -> 42): 42 me/rerere/matrix/_/ls
      // try (48 -> 56): 57 me/rerere/matrix/_/ls
   }

   public static void m_6_2537(String var0) {
      fd_2_1172 = var0;
   }

   public static String m_6_2538() {
      return fd_2_1172;
   }

   static {
      long var0 = a ^ 124469326444051L;
      m_6_2537("l5HWTc");
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 4614818779764048588L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
