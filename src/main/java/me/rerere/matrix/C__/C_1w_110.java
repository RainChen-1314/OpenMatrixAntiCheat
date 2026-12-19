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
import org.bukkit.Location;

public class C_1w_110 {
   private long fd_2_327;
   private Location fd_6_328;
   private static boolean fd_0_329;
   private static final long a = aq.a(-5696912188172208253L, 2802486430385218335L, MethodHandles.lookup().lookupClass()).a(13783940125992L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   public boolean m_6_R0(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof C_1w_110;
   }

   public Location m_6_R1(Object[] var1) {
      return this.fd_6_328;
   }

   public long m_6_R2(Object[] var1) {
      return this.fd_2_327;
   }

   @Override
   public int hashCode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_1w_110.a J
      // 03: ldc2_w 9997794593691
      // 06: lxor
      // 07: lstore 1
      // 08: sipush 23199
      // 0b: ldc2_w 7343432293289265658
      // 0e: lload 1
      // 0f: lxor
      // 10: invokedynamic g (IJ)I bsm=me/rerere/matrix/C__/C_1w_110.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: istore 4
      // 17: bipush 1
      // 18: istore 5
      // 1a: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1d: aload 0
      // 1e: bipush 0
      // 1f: anewarray 4
      // 22: invokevirtual me/rerere/matrix/C__/C_1w_110.m_6_R2 ([Ljava/lang/Object;)J
      // 25: lstore 6
      // 27: iload 5
      // 29: sipush 11108
      // 2c: ldc2_w 4008809432948373504
      // 2f: lload 1
      // 30: lxor
      // 31: invokedynamic g (IJ)I bsm=me/rerere/matrix/C__/C_1w_110.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: imul
      // 37: lload 6
      // 39: sipush 1288
      // 3c: ldc2_w 9165750296625075822
      // 3f: lload 1
      // 40: lxor
      // 41: invokedynamic g (IJ)I bsm=me/rerere/matrix/C__/C_1w_110.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: lushr
      // 47: lload 6
      // 49: lxor
      // 4a: l2i
      // 4b: iadd
      // 4c: istore 5
      // 4e: aload 0
      // 4f: bipush 0
      // 50: anewarray 4
      // 53: invokevirtual me/rerere/matrix/C__/C_1w_110.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 56: astore 8
      // 58: istore 3
      // 59: iload 5
      // 5b: sipush 11108
      // 5e: ldc2_w 4008809432948373504
      // 61: lload 1
      // 62: lxor
      // 63: invokedynamic g (IJ)I bsm=me/rerere/matrix/C__/C_1w_110.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: imul
      // 69: aload 8
      // 6b: iload 3
      // 6c: ifeq 8f
      // 6f: ifnonnull 8d
      // 72: goto 79
      // 75: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 78: athrow
      // 79: sipush 10207
      // 7c: ldc2_w 6605995797313811640
      // 7f: lload 1
      // 80: lxor
      // 81: invokedynamic g (IJ)I bsm=me/rerere/matrix/C__/C_1w_110.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: goto 92
      // 89: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8c: athrow
      // 8d: aload 8
      // 8f: invokevirtual java/lang/Object.hashCode ()I
      // 92: iadd
      // 93: istore 5
      // 95: iload 5
      // 97: ireturn
      // try (43 -> 54): 55 me/rerere/matrix/_/ls
      // try (53 -> 63): 63 me/rerere/matrix/_/ls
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
      // 00: getstatic me/rerere/matrix/C__/C_1w_110.a J
      // 03: ldc2_w 41921728822516
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: iload 4
      // 10: ifeq 25
      // 13: aload 0
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifeq 3e
      // 2a: instanceof me/rerere/matrix/C__/C_1w_110
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_1w_110
      // 41: astore 5
      // 43: aload 5
      // 45: aload 0
      // 46: bipush 1
      // 47: anewarray 4
      // 4a: dup_x1
      // 4b: swap
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: invokevirtual me/rerere/matrix/C__/C_1w_110.m_6_R0 ([Ljava/lang/Object;)Z
      // 52: iload 4
      // 54: ifeq 85
      // 57: ifne 67
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: bipush 0
      // 62: ireturn
      // 63: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 66: athrow
      // 67: aload 0
      // 68: iload 4
      // 6a: ifeq 8f
      // 6d: bipush 0
      // 6e: anewarray 4
      // 71: invokevirtual me/rerere/matrix/C__/C_1w_110.m_6_R2 ([Ljava/lang/Object;)J
      // 74: aload 5
      // 76: bipush 0
      // 77: anewarray 4
      // 7a: invokevirtual me/rerere/matrix/C__/C_1w_110.m_6_R2 ([Ljava/lang/Object;)J
      // 7d: lcmp
      // 7e: goto 85
      // 81: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 84: athrow
      // 85: ifeq 8e
      // 88: bipush 0
      // 89: ireturn
      // 8a: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8d: athrow
      // 8e: aload 0
      // 8f: bipush 0
      // 90: anewarray 4
      // 93: invokevirtual me/rerere/matrix/C__/C_1w_110.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 96: astore 6
      // 98: aload 5
      // 9a: bipush 0
      // 9b: anewarray 4
      // 9e: invokevirtual me/rerere/matrix/C__/C_1w_110.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // a1: astore 7
      // a3: aload 6
      // a5: iload 4
      // a7: ifeq c9
      // aa: ifnonnull c7
      // ad: goto b4
      // b0: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b3: athrow
      // b4: aload 7
      // b6: ifnull e3
      // b9: goto c0
      // bc: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // bf: athrow
      // c0: goto dd
      // c3: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // c6: athrow
      // c7: aload 6
      // c9: aload 7
      // cb: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // ce: iload 4
      // d0: ifeq e4
      // d3: ifne e3
      // d6: goto dd
      // d9: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // dc: athrow
      // dd: bipush 0
      // de: ireturn
      // df: invokestatic me/rerere/matrix/C__/C_1w_110.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // e2: athrow
      // e3: bipush 1
      // e4: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (45 -> 51): 51 me/rerere/matrix/_/ls
      // try (53 -> 64): 65 me/rerere/matrix/_/ls
      // try (67 -> 70): 70 me/rerere/matrix/_/ls
      // try (82 -> 86): 87 me/rerere/matrix/_/ls
      // try (85 -> 91): 92 me/rerere/matrix/_/ls
      // try (89 -> 95): 95 me/rerere/matrix/_/ls
      // try (98 -> 103): 104 me/rerere/matrix/_/ls
      // try (102 -> 108): 108 me/rerere/matrix/_/ls
   }

   public C_1w_110(Location var1, long var2) {
      this.fd_6_328 = var1;
      this.fd_2_327 = var2;
   }

   public static void m_6_946(boolean var0) {
      fd_0_329 = var0;
   }

   public static boolean m_2_947() {
      return fd_0_329;
   }

   public static boolean m_6_948() {
      boolean var0 = m_2_947();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 123934162174104L;
      m_6_946(false);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "d\u0018\u0096\u0096:d1£f)ÀxÍ\u0013h»";
      int var7 = "d\u0018\u0096\u0096:d1£f)ÀxÍ\u0013h»".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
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
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new Integer[4];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ò\u008e¾? e^î\\}ô©ÊWzo";
                  var7 = "ò\u008e¾? e^î\\}ô©ÊWzo".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6626;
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
            throw new RuntimeException("me/rerere/matrix/_/1w", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/1w" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
