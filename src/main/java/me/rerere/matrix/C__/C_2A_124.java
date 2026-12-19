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
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_2A_124 {
   private static final int fd_0_391;
   @NotNull
   private static final Lazy fd_6_392;
   private static final int fd_5_393;
   private static final int fd_4_394;
   private static final int fd_1_395;
   private static boolean fd_2_396;
   private static final long a = aq.a(4777148664406612937L, 7814450028660705948L, MethodHandles.lookup().lookupClass()).a(35016942501947L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;

   public static final boolean m_0_1127(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 1
      // 15: pop
      // 16: getstatic me/rerere/matrix/C__/C_2A_124.a J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1f: istore 4
      // 21: sipush 19686
      // 24: ldc2_w 8088806858553847777
      // 27: lload 1
      // 28: lxor
      // 29: invokedynamic i (IJ)I bsm=me/rerere/matrix/C__/C_2A_124.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: iload 3
      // 2f: iload 4
      // 31: ifeq 5f
      // 34: if_icmpgt 6e
      // 37: goto 3e
      // 3a: invokestatic me/rerere/matrix/C__/C_2A_124.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3d: athrow
      // 3e: iload 3
      // 3f: iload 4
      // 41: ifeq 6b
      // 44: goto 4b
      // 47: invokestatic me/rerere/matrix/C__/C_2A_124.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4a: athrow
      // 4b: sipush 23169
      // 4e: ldc2_w 8251776507045935492
      // 51: lload 1
      // 52: lxor
      // 53: invokedynamic i (IJ)I bsm=me/rerere/matrix/C__/C_2A_124.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: goto 5f
      // 5b: invokestatic me/rerere/matrix/C__/C_2A_124.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5e: athrow
      // 5f: if_icmpgt 6a
      // 62: bipush 1
      // 63: goto 6f
      // 66: invokestatic me/rerere/matrix/C__/C_2A_124.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 69: athrow
      // 6a: bipush 0
      // 6b: goto 6f
      // 6e: bipush 0
      // 6f: ireturn
      // try (20 -> 29): 30 me/rerere/matrix/_/ls
      // try (28 -> 35): 36 me/rerere/matrix/_/ls
      // try (32 -> 43): 44 me/rerere/matrix/_/ls
      // try (46 -> 49): 49 me/rerere/matrix/_/ls
   }

   static {
      long var11 = a ^ 91895439979721L;
      m_6_1130(true);
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("\u0097²°Ã31\u008el¡\u0011»ÁÏäl(>nX\n\u0003¥\u0087ÆnÉg\u008d\u0017¥u\u008c".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      b = var22;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[6];
      int var3 = 0;
      String var4 = "£\n´0ó\u007f·2\u000e\u009c\u0015:£p÷êzja\u0094x®£ÕÖç]õ\u0019X;À";
      int var5 = "£\n´0ó\u007f·2\u000e\u009c\u0015:£p÷êzja\u0094x®£ÕÖç]õ\u0019X;À".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     c = var6;
                     d = new Integer[6];
                     fd_0_391 = a(14865, var11 ^ 689390244793074054L);
                     fd_5_393 = a(7295, var11 ^ 2693155310419175406L);
                     fd_1_395 = a(9768, var11 ^ 387033948926369208L);
                     fd_4_394 = a(29410, var11 ^ 4148022057729329527L);
                     fd_6_392 = LazyKt.lazy(() -> {
                        long var0x = a ^ 135511070051812L;
                        return Matrix.damage.h().m_h_R12().m_6_R0(new Object[0]).h().getBoolean(b, false);
                     });
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "P\u0002\u0084\u0014,V{\u001e\u0010\u001fÈ ÜV\u0098æ";
                  var5 = "P\u0002\u0084\u0014,V{\u001e\u0010\u001fÈ ÜV\u0098æ".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   public static void m_6_1130(boolean var0) {
      fd_2_396 = var0;
   }

   public static boolean m_0_1131() {
      return fd_2_396;
   }

   public static boolean m_1_1132() {
      boolean var0 = m_0_1131();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9868;
      if (d[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/2A", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         d[var3] = var15;
      }

      return d[var3];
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
         throw new RuntimeException("me/rerere/matrix/_/2A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
