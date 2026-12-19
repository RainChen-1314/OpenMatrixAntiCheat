package me.rerere.matrix.C__;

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
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class C_0X_34 {
   @Nullable
   private Object fd_6_93 = null;
   private static int[] fd_2_94;
   private static final long a = aq.a(5030088892259008664L, -2964625691597851541L, MethodHandles.lookup().lookupClass()).a(34048383879006L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   @Override
   public int hashCode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0X_34.a J
      // 03: ldc2_w 97964304012066
      // 06: lxor
      // 07: lstore 1
      // 08: sipush 26304
      // 0b: ldc2_w 99034621861050677
      // 0e: lload 1
      // 0f: lxor
      // 10: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_0X_34.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: istore 4
      // 17: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1a: bipush 1
      // 1b: istore 5
      // 1d: istore 3
      // 1e: aload 0
      // 1f: getfield me/rerere/matrix/C__/C_0X_34.fd_6_93 Ljava/lang/Object;
      // 22: astore 6
      // 24: iload 5
      // 26: sipush 14346
      // 29: ldc2_w 6741688951691634684
      // 2c: lload 1
      // 2d: lxor
      // 2e: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_0X_34.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: imul
      // 34: aload 6
      // 36: iload 3
      // 37: ifne 5a
      // 3a: ifnonnull 58
      // 3d: goto 44
      // 40: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 43: athrow
      // 44: sipush 21829
      // 47: ldc2_w 9201534269020146354
      // 4a: lload 1
      // 4b: lxor
      // 4c: invokedynamic t (IJ)I bsm=me/rerere/matrix/C__/C_0X_34.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: goto 5d
      // 54: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 57: athrow
      // 58: aload 6
      // 5a: invokevirtual java/lang/Object.hashCode ()I
      // 5d: iadd
      // 5e: istore 5
      // 60: iload 5
      // 62: ireturn
      // try (17 -> 28): 29 me/rerere/matrix/_/ls
      // try (27 -> 37): 37 me/rerere/matrix/_/ls
   }

   public void m_6_R0(Object[] var1) {
      Object var2 = var1[0];
      this.fd_6_93 = var2;
   }

   public boolean m_6_R1(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof C_0X_34;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0X_34.a J
      // 03: ldc2_w 118471973695542
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: iload 4
      // 10: ifne 25
      // 13: aload 0
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifne 3e
      // 2a: instanceof me/rerere/matrix/C__/C_0X_34
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_0X_34
      // 41: astore 5
      // 43: aload 5
      // 45: iload 4
      // 47: ifne 6b
      // 4a: aload 0
      // 4b: bipush 1
      // 4c: anewarray 4
      // 4f: dup_x1
      // 50: swap
      // 51: bipush 0
      // 52: swap
      // 53: aastore
      // 54: invokevirtual me/rerere/matrix/C__/C_0X_34.m_6_R1 ([Ljava/lang/Object;)Z
      // 57: ifne 67
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: bipush 0
      // 62: ireturn
      // 63: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 66: athrow
      // 67: aload 0
      // 68: getfield me/rerere/matrix/C__/C_0X_34.fd_6_93 Ljava/lang/Object;
      // 6b: astore 6
      // 6d: aload 5
      // 6f: getfield me/rerere/matrix/C__/C_0X_34.fd_6_93 Ljava/lang/Object;
      // 72: astore 7
      // 74: aload 6
      // 76: iload 4
      // 78: ifne 9a
      // 7b: ifnonnull 98
      // 7e: goto 85
      // 81: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 84: athrow
      // 85: aload 7
      // 87: ifnull b4
      // 8a: goto 91
      // 8d: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 90: athrow
      // 91: goto ae
      // 94: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 97: athrow
      // 98: aload 6
      // 9a: aload 7
      // 9c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 9f: iload 4
      // a1: ifne b5
      // a4: ifne b4
      // a7: goto ae
      // aa: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ad: athrow
      // ae: bipush 0
      // af: ireturn
      // b0: invokestatic me/rerere/matrix/C__/C_0X_34.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b3: athrow
      // b4: bipush 1
      // b5: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (36 -> 51): 51 me/rerere/matrix/_/ls
      // try (59 -> 63): 64 me/rerere/matrix/_/ls
      // try (62 -> 68): 69 me/rerere/matrix/_/ls
      // try (66 -> 72): 72 me/rerere/matrix/_/ls
      // try (75 -> 80): 81 me/rerere/matrix/_/ls
      // try (79 -> 85): 85 me/rerere/matrix/_/ls
   }

   public Object m_6_368(@NotNull Class var1) {
      return var1.cast(this.fd_6_93);
   }

   public static void m_6_369(int[] var0) {
      fd_2_94 = var0;
   }

   public static int[] m_6_370() {
      return fd_2_94;
   }

   static {
      int[] var10000 = new int[4];
      long var0 = a ^ 59433042580799L;
      m_6_369(var10000);
      Cipher var2;
      Cipher var13 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "Zý\u009dÀ4a\u0016öËûá\u0002F}'á×T87#Ü½\u0012";
      int var7 = "Zý\u009dÀ4a\u0016öËûá\u0002F}'á×T87#Ü½\u0012".length();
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
         byte var15 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new Integer[3];
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16589;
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
            throw new RuntimeException("me/rerere/matrix/_/0X", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/0X" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
