package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public final class ub {
   private static Matrix[] fd_6_1706;
   private static final long a = aq.a(4298725133126377940L, 6011065334835591277L, MethodHandles.lookup().lookupClass()).a(180146061270643L);
   private static final String b;

   public static final double m_6_3572(@NotNull Vector var0, @NotNull Vector var1) {
      double var2 = var1.getX() - var0.getX();
      double var4 = var1.getZ() - var0.getZ();
      return Math.abs(var2) + Math.abs(var4);
   }

   public static final double t(@NotNull Location var0, @NotNull Location var1) {
      double var2 = var1.getX() - var0.getX();
      double var4 = var1.getY() - var0.getY();
      double var6 = var1.getZ() - var0.getZ();
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   public static final double m_2_3573(@NotNull Location param0, @NotNull Location param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ub.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 09: istore 4
      // 0b: aload 1
      // 0c: invokevirtual org/bukkit/Location.getX ()D
      // 0f: aload 1
      // 10: invokevirtual org/bukkit/Location.getX ()D
      // 13: invokestatic java/lang/Math.floor (D)D
      // 16: dcmpg
      // 17: iload 4
      // 19: ifne 27
      // 1c: ifne 2a
      // 1f: goto 26
      // 22: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 25: athrow
      // 26: bipush 1
      // 27: goto 2b
      // 2a: bipush 0
      // 2b: lload 2
      // 2c: lconst_0
      // 2d: lcmp
      // 2e: ifle 40
      // 31: ifeq 9c
      // 34: aload 1
      // 35: invokevirtual org/bukkit/Location.getY ()D
      // 38: aload 1
      // 39: invokevirtual org/bukkit/Location.getY ()D
      // 3c: invokestatic java/lang/Math.floor (D)D
      // 3f: dcmpg
      // 40: iload 4
      // 42: ifne 57
      // 45: goto 4c
      // 48: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4b: athrow
      // 4c: ifne 5a
      // 4f: goto 56
      // 52: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 55: athrow
      // 56: bipush 1
      // 57: goto 5b
      // 5a: bipush 0
      // 5b: lload 2
      // 5c: lconst_0
      // 5d: lcmp
      // 5e: ifle 70
      // 61: ifeq 9c
      // 64: aload 1
      // 65: invokevirtual org/bukkit/Location.getZ ()D
      // 68: aload 1
      // 69: invokevirtual org/bukkit/Location.getZ ()D
      // 6c: invokestatic java/lang/Math.floor (D)D
      // 6f: dcmpg
      // 70: iload 4
      // 72: ifne 87
      // 75: goto 7c
      // 78: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 7b: athrow
      // 7c: ifne 8a
      // 7f: goto 86
      // 82: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 85: athrow
      // 86: bipush 1
      // 87: goto 8b
      // 8a: bipush 0
      // 8b: lload 2
      // 8c: lconst_0
      // 8d: lcmp
      // 8e: ifle 95
      // 91: ifeq 9c
      // 94: bipush 1
      // 95: goto 9d
      // 98: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 9b: athrow
      // 9c: bipush 0
      // 9d: ifne b5
      // a0: bipush 0
      // a1: istore 6
      // a3: getstatic me/rerere/matrix/_/ub.b Ljava/lang/String;
      // a6: astore 6
      // a8: new java/lang/IllegalArgumentException
      // ab: dup
      // ac: aload 6
      // ae: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // b1: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // b4: athrow
      // b5: aload 1
      // b6: invokevirtual org/bukkit/Location.getX ()D
      // b9: ldc2_w 0.5
      // bc: dadd
      // bd: aload 0
      // be: invokevirtual org/bukkit/Location.getX ()D
      // c1: dsub
      // c2: dstore 5
      // c4: aload 1
      // c5: invokevirtual org/bukkit/Location.getY ()D
      // c8: ldc2_w 0.5
      // cb: dadd
      // cc: aload 0
      // cd: invokevirtual org/bukkit/Location.getY ()D
      // d0: dsub
      // d1: dstore 7
      // d3: aload 1
      // d4: invokevirtual org/bukkit/Location.getZ ()D
      // d7: ldc2_w 0.5
      // da: dadd
      // db: aload 0
      // dc: invokevirtual org/bukkit/Location.getZ ()D
      // df: dsub
      // e0: dstore 9
      // e2: dload 5
      // e4: dload 5
      // e6: dmul
      // e7: dload 7
      // e9: dload 7
      // eb: dmul
      // ec: dadd
      // ed: dload 9
      // ef: dload 9
      // f1: dmul
      // f2: dadd
      // f3: invokestatic java/lang/Math.sqrt (D)D
      // f6: dreturn
      // try (6 -> 15): 16 java/lang/IllegalArgumentException
      // try (21 -> 34): 35 java/lang/IllegalArgumentException
      // try (26 -> 38): 39 java/lang/IllegalArgumentException
      // try (44 -> 57): 58 java/lang/IllegalArgumentException
      // try (49 -> 61): 62 java/lang/IllegalArgumentException
      // try (67 -> 74): 74 java/lang/IllegalArgumentException
   }

   public static final int x(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ub.a J
      // 03: ldc2_w 72856171559861
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: dload 0
      // 0e: d2i
      // 0f: istore 5
      // 11: dload 0
      // 12: iload 5
      // 14: i2d
      // 15: dcmpg
      // 16: iload 4
      // 18: ifne 30
      // 1b: ifge 33
      // 1e: goto 25
      // 21: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 24: athrow
      // 25: iload 5
      // 27: bipush 1
      // 28: isub
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2f: athrow
      // 30: goto 35
      // 33: iload 5
      // 35: ireturn
      // try (9 -> 16): 17 java/lang/IllegalArgumentException
      // try (15 -> 22): 23 java/lang/IllegalArgumentException
   }

   public static final int m_6_3575(@NotNull List param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ub.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 09: istore 3
      // 0a: aload 0
      // 0b: invokeinterface java/util/List.isEmpty ()Z 1
      // 10: iload 3
      // 11: ifeq 2e
      // 14: ifeq 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1d: athrow
      // 1e: bipush 0
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 23: athrow
      // 24: aload 0
      // 25: checkcast java/lang/Iterable
      // 28: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.averageOfInt (Ljava/lang/Iterable;)D
      // 2b: invokestatic me/rerere/matrix/thirdparty/kotlin/math/MathKt.roundToInt (D)I
      // 2e: ireturn
      // try (6 -> 11): 12 java/lang/IllegalArgumentException
      // try (10 -> 16): 16 java/lang/IllegalArgumentException
   }

   public static final double m_6_3576(@NotNull Vector var0) {
      return Math.sqrt(var0.getX() * var0.getX() + var0.getZ() * var0.getZ());
   }

   public static final int h(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ub.a J
      // 03: ldc2_w 45493746989217
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: dload 0
      // 0e: d2i
      // 0f: istore 5
      // 11: dload 0
      // 12: iload 5
      // 14: i2d
      // 15: dcmpl
      // 16: iload 4
      // 18: ifne 30
      // 1b: ifle 33
      // 1e: goto 25
      // 21: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 24: athrow
      // 25: iload 5
      // 27: bipush 1
      // 28: iadd
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2f: athrow
      // 30: goto 35
      // 33: iload 5
      // 35: ireturn
      // try (9 -> 16): 17 java/lang/IllegalArgumentException
      // try (15 -> 22): 23 java/lang/IllegalArgumentException
   }

   public static final double h(@NotNull Vector var0, @NotNull Vector var1) {
      double var2 = var1.getX() - var0.getX();
      double var4 = var1.getZ() - var0.getZ();
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   public static final double m_6_3577(@NotNull Iterable var0, long var1) {
      var1 = a ^ var1;
      double var4 = CollectionsKt.averageOfFloat(var0);
      int var10000 = sb.m_6_3533();
      Iterable var8 = var0;
      double var9 = 0.0;
      Iterator var11 = var8.iterator();
      int var3 = var10000;

      while (true) {
         if (var11.hasNext()) {
            Object var12 = var11.next();
            float var13 = ((Number)var12).floatValue();
            double var15 = var9;
            boolean var14 = false;
            double var17 = Math.pow(var13 - var4, 2);
            if (var1 > 0L) {
               var20 = var15 + var17;
               if (var3 != 0) {
                  break;
               }

               var9 = var20;
            }

            if (var3 == 0) {
               continue;
            }
         }

         var20 = var9;
         if (var1 >= 0L) {
            var20 = var9 / CollectionsKt.count(var0);
         }
         break;
      }

      double var6 = var20;
      return Math.sqrt(var6);
   }

   public static final boolean m_2_3578(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      double var5 = (Double)var0[2];
      long var7 = (Long)var0[3];
      var7 = a ^ var7;
      int var9 = sb.m_2_3534();

      try {
         double var12;
         int var10000 = (var12 = Math.abs(var1 - var3) - var5) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
         if (var9 == 0) {
            return (boolean)var10000;
         }

         if (var10000 <= 0) {
            return true;
         }
      } catch (IllegalArgumentException var10) {
         throw a(var10);
      }

      return false;
   }

   public static final float h(float param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ub.a J
      // 03: ldc2_w 27156404372187
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: fload 0
      // 0e: fload 1
      // 0f: fsub
      // 10: invokestatic java/lang/Math.abs (F)F
      // 13: ldc 360.0
      // 15: frem
      // 16: fstore 5
      // 18: fload 5
      // 1a: ldc 180.0
      // 1c: iload 4
      // 1e: ifeq 37
      // 21: fcmpl
      // 22: ifle 3b
      // 25: goto 2c
      // 28: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 2b: athrow
      // 2c: ldc 360.0
      // 2e: fload 5
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 36: athrow
      // 37: fsub
      // 38: goto 3d
      // 3b: fload 5
      // 3d: freturn
      // try (13 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 24): 25 java/lang/IllegalArgumentException
   }

   public static final double m_6_3579(@NotNull Location var0, @NotNull Location var1) {
      double var2 = var1.getX() - var0.getX();
      double var4 = var1.getZ() - var0.getZ();
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   @NotNull
   public static final Vector h(@NotNull Vector var0) {
      return new Vector(var0.getX(), var0.getY(), var0.getZ());
   }

   @NotNull
   public static final Vector m_6_3580(@NotNull mk var0, long var1, float var3, float var4, byte var5) {
      long var6 = (var1 << 8 | (long)var5 << 56 >>> 56) ^ a;
      if (var0.m_h_R17().compareTo(n.timeout) <= 0) {
         float var14 = (float)Math.cos(-var3 * (float) (Math.PI / 180.0) - (float) Math.PI);
         float var15 = (float)Math.sin(-var3 * (float) (Math.PI / 180.0) - (float) Math.PI);
         float var16 = -((float)Math.cos(-var4 * (float) (Math.PI / 180.0)));
         float var17 = (float)Math.sin(-var4 * (float) (Math.PI / 180.0));
         return new Vector(var15 * var16, var17, var14 * var16);
      } else {
         float var8 = var4 * (float) (Math.PI / 180.0);
         float var9 = -var3 * (float) (Math.PI / 180.0);
         float var10 = (float)Math.cos(var9);
         float var11 = (float)Math.sin(var9);
         float var12 = (float)Math.cos(var8);
         float var13 = (float)Math.sin(var8);
         return new Vector(var11 * var12, -var13, var10 * var12);
      }
   }

   @NotNull
   public static final Vector m_6_3581(@NotNull Pair var0) {
      Vector var1 = new Vector();
      float var2 = ((Number)var0.getFirst()).floatValue();
      float var3 = ((Number)var0.getSecond()).floatValue();
      var1.setY(-Math.sin(Math.toRadians(var3)));
      double var4 = Math.cos(Math.toRadians(var3));
      var1.setX(-var4 * Math.sin(Math.toRadians(var2)));
      var1.setZ(var4 * Math.cos(Math.toRadians(var2)));
      return var1;
   }

   public static final double m_2_3582(long var0, @NotNull Iterable var2) {
      var0 = a ^ var0;
      double var4 = CollectionsKt.averageOfLong(var2);
      int var10000 = sb.m_6_3533();
      Iterable var8 = var2;
      int var3 = var10000;
      double var9 = 0.0;
      Iterator var11 = var8.iterator();

      while (true) {
         if (var11.hasNext()) {
            Object var12 = var11.next();
            long var13 = ((Number)var12).longValue();
            double var16 = var9;
            boolean var15 = false;
            double var18 = Math.pow(var13 - var4, 2);
            if (var0 > 0L) {
               var21 = var16 + var18;
               if (var3 != 0) {
                  break;
               }

               var9 = var21;
            }

            if (var3 == 0) {
               continue;
            }
         }

         var21 = var9;
         if (var0 >= 0L) {
            var21 = var9 / CollectionsKt.count(var2);
         }
         break;
      }

      double var6 = var21;
      return Math.sqrt(var6);
   }

   public static final long m_6_3583(long param0, @NotNull List param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ub.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 09: istore 3
      // 0a: aload 2
      // 0b: iload 3
      // 0c: ifne 28
      // 0f: invokeinterface java/util/List.isEmpty ()Z 1
      // 14: ifeq 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1d: athrow
      // 1e: lconst_0
      // 1f: lreturn
      // 20: invokestatic me/rerere/matrix/_/ub.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 23: athrow
      // 24: aload 2
      // 25: checkcast java/lang/Iterable
      // 28: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.averageOfLong (Ljava/lang/Iterable;)D
      // 2b: invokestatic me/rerere/matrix/thirdparty/kotlin/math/MathKt.roundToLong (D)J
      // 2e: lreturn
      // try (6 -> 11): 12 java/lang/IllegalArgumentException
      // try (9 -> 16): 16 java/lang/IllegalArgumentException
   }

   public static final double h(@NotNull Location var0, @NotNull Location var1) {
      double var2 = var1.getX() - var0.getX();
      double var4 = var1.getZ() - var0.getZ();
      return Math.abs(var2) + Math.abs(var4);
   }

   public static void m_6_3584(Matrix[] var0) {
      fd_6_1706 = var0;
   }

   public static Matrix[] m_6_3585() {
      return fd_6_1706;
   }

   static {
      long var0 = a ^ 126430887220522L;
      m_6_3584(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Ù¢%:íï\u0085÷\u0010Eô¤ÚÈÁNpa\u008e\u000b\u0084ßÒ®ðBsET\n\u0094vS\u0002+ôèv°Å".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
}
