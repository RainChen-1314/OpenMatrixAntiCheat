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
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;

public class C_6J_263 {
   private final double fd_2_1013;
   private final boolean fd_6_1014;
   @NotNull
   private final Location fd_0_1015;
   private static final long a = aq.a(7452294064686384777L, -7409796724927871113L, MethodHandles.lookup().lookupClass()).a(706175865075L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;

   public C_6J_263(boolean var1, double var2, @NotNull Location var4) {
      long var5 = a ^ 119201207532236L;
      int var7 = sb.m_6_3533();
      super();
      if (var7 == 0) {
         try {
            if (var4 == null) {
               throw new NullPointerException(b);
            }
         } catch (NullPointerException var8) {
            throw a(var8);
         }

         this.fd_6_1014 = var1;
         this.fd_2_1013 = var2;
         this.fd_0_1015 = var4;
      }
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
      // 00: getstatic me/rerere/matrix/C__/C_6J_263.a J
      // 03: ldc2_w 108978502502459
      // 06: lxor
      // 07: lstore 1
      // 08: sipush 28135
      // 0b: ldc2_w 3897982838061201555
      // 0e: lload 1
      // 0f: lxor
      // 10: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: istore 4
      // 17: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1a: bipush 1
      // 1b: istore 5
      // 1d: istore 3
      // 1e: iload 5
      // 20: sipush 27197
      // 23: ldc2_w 9143219189102313294
      // 26: lload 1
      // 27: lxor
      // 28: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: imul
      // 2e: aload 0
      // 2f: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R1 ()Z
      // 32: iload 3
      // 33: ifeq 4d
      // 36: ifeq 50
      // 39: goto 40
      // 3c: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 3f: athrow
      // 40: sipush 21481
      // 43: ldc2_w 1796624864636880537
      // 46: lload 1
      // 47: lxor
      // 48: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: goto 5d
      // 50: sipush 28681
      // 53: ldc2_w 3438176607846262136
      // 56: lload 1
      // 57: lxor
      // 58: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: iadd
      // 5e: istore 5
      // 60: aload 0
      // 61: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R0 ()D
      // 64: invokestatic java/lang/Double.doubleToLongBits (D)J
      // 67: lstore 6
      // 69: iload 5
      // 6b: sipush 27197
      // 6e: ldc2_w 9143219189102313294
      // 71: lload 1
      // 72: lxor
      // 73: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: imul
      // 79: lload 6
      // 7b: sipush 15559
      // 7e: ldc2_w 5205992590649764274
      // 81: lload 1
      // 82: lxor
      // 83: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: lushr
      // 89: lload 6
      // 8b: lxor
      // 8c: l2i
      // 8d: iadd
      // 8e: istore 5
      // 90: aload 0
      // 91: bipush 0
      // 92: anewarray 4
      // 95: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // 98: astore 8
      // 9a: iload 5
      // 9c: sipush 27197
      // 9f: ldc2_w 9143219189102313294
      // a2: lload 1
      // a3: lxor
      // a4: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: imul
      // aa: aload 8
      // ac: iload 3
      // ad: ifeq d0
      // b0: ifnonnull ce
      // b3: goto ba
      // b6: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // b9: athrow
      // ba: sipush 8651
      // bd: ldc2_w 3526710523017245881
      // c0: lload 1
      // c1: lxor
      // c2: invokedynamic h (IJ)I bsm=me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: goto d3
      // ca: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // cd: athrow
      // ce: aload 8
      // d0: invokevirtual java/lang/Object.hashCode ()I
      // d3: iadd
      // d4: istore 5
      // d6: iload 5
      // d8: ireturn
      // try (14 -> 26): 27 java/lang/NullPointerException
      // try (70 -> 81): 82 java/lang/NullPointerException
      // try (80 -> 90): 90 java/lang/NullPointerException
   }

   public double m_6_R0() {
      return this.fd_2_1013;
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
      // 00: getstatic me/rerere/matrix/C__/C_6J_263.a J
      // 03: ldc2_w 32396782047947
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
      // 1a: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifeq 3e
      // 2a: instanceof me/rerere/matrix/C__/C_6J_263
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_6J_263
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
      // 4f: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R0 ([Ljava/lang/Object;)Z
      // 52: iload 4
      // 54: ifeq 6b
      // 57: ifne 67
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 60: athrow
      // 61: bipush 0
      // 62: ireturn
      // 63: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 66: athrow
      // 67: aload 0
      // 68: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R1 ()Z
      // 6b: iload 4
      // 6d: ifeq 9d
      // 70: aload 5
      // 72: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R1 ()Z
      // 75: if_icmpeq 85
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 7e: athrow
      // 7f: bipush 0
      // 80: ireturn
      // 81: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 84: athrow
      // 85: aload 0
      // 86: iload 4
      // 88: ifeq a7
      // 8b: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R0 ()D
      // 8e: aload 5
      // 90: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R0 ()D
      // 93: invokestatic java/lang/Double.compare (DD)I
      // 96: goto 9d
      // 99: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 9c: athrow
      // 9d: ifeq a6
      // a0: bipush 0
      // a1: ireturn
      // a2: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // a5: athrow
      // a6: aload 0
      // a7: bipush 0
      // a8: anewarray 4
      // ab: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // ae: astore 6
      // b0: aload 5
      // b2: bipush 0
      // b3: anewarray 4
      // b6: invokevirtual me/rerere/matrix/C__/C_6J_263.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/Location;
      // b9: astore 7
      // bb: aload 6
      // bd: iload 4
      // bf: ifeq e1
      // c2: ifnonnull df
      // c5: goto cc
      // c8: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // cb: athrow
      // cc: aload 7
      // ce: ifnull fb
      // d1: goto d8
      // d4: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // d7: athrow
      // d8: goto f5
      // db: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // de: athrow
      // df: aload 6
      // e1: aload 7
      // e3: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // e6: iload 4
      // e8: ifeq fc
      // eb: ifne fb
      // ee: goto f5
      // f1: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // f4: athrow
      // f5: bipush 0
      // f6: ireturn
      // f7: invokestatic me/rerere/matrix/C__/C_6J_263.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // fa: athrow
      // fb: bipush 1
      // fc: ireturn
      // try (6 -> 11): 12 java/lang/NullPointerException
      // try (9 -> 16): 16 java/lang/NullPointerException
      // try (19 -> 23): 24 java/lang/NullPointerException
      // try (21 -> 28): 28 java/lang/NullPointerException
      // try (33 -> 46): 47 java/lang/NullPointerException
      // try (45 -> 51): 51 java/lang/NullPointerException
      // try (55 -> 60): 61 java/lang/NullPointerException
      // try (57 -> 65): 65 java/lang/NullPointerException
      // try (67 -> 74): 75 java/lang/NullPointerException
      // try (77 -> 80): 80 java/lang/NullPointerException
      // try (92 -> 96): 97 java/lang/NullPointerException
      // try (95 -> 101): 102 java/lang/NullPointerException
      // try (99 -> 105): 105 java/lang/NullPointerException
      // try (108 -> 113): 114 java/lang/NullPointerException
      // try (112 -> 118): 118 java/lang/NullPointerException
   }

   public boolean m_6_R1() {
      return this.fd_6_1014;
   }

   public boolean m_6_R0(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof C_6J_263;
   }

   public double m_2_2120(Object[] var1) {
      return this.fd_2_1013;
   }

   @NotNull
   public Location m_6_R1(Object[] var1) {
      return this.fd_0_1015;
   }

   public void m_6_R2(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_2_1013 = var2;
   }

   static {
      long var11 = a ^ 47408362651035L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal(
         "Q\u001c1ö\r\u0013`ò²ìY«æ\u0018éOÇ¹æ.¿ÒÓ¼û\u0094\u007fW\u0014\u0017\u00ad\u0000JÁ<\u0006Ù\u0013F\u008e".getBytes("ISO-8859-1")
      );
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
      String var4 = "Q\\\u0003ý\u0080AHeåUh¡E\u0087ã?ëMª½\u0014_\t4\u0081ñ,¸WÒ\u0090+";
      int var5 = "Q\\\u0003ý\u0080AHeåUh¡E\u0087ã?ëMª½\u0014_\t4\u0081ñ,¸WÒ\u0090+".length();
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
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "\u009a<7SÜëÔ[ÅH®ä\u001d jM";
                  var5 = "\u009a<7SÜëÔ[ÅH®ä\u001d jM".length();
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

   private static NullPointerException a(NullPointerException var0) {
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28546;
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
            throw new RuntimeException("me/rerere/matrix/_/6J", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/6J" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
