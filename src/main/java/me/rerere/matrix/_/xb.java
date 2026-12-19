package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class xb {
   private Object[] fd_6_1770;
   private static boolean fd_2_1771;
   private static final long a = aq.a(1759891293850329046L, 4033030583389322208L, MethodHandles.lookup().lookupClass()).a(259118241621605L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public void h(@Nullable Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/xb.a J
      // 03: ldc2_w 70318135984110
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: ifnonnull 2a
      // 11: new java/lang/IllegalArgumentException
      // 14: dup
      // 15: sipush 4582
      // 18: ldc2_w 5980775776330248222
      // 1b: lload 2
      // 1c: lxor
      // 1d: invokedynamic p (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/xb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 25: athrow
      // 26: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 29: athrow
      // 2a: aload 0
      // 2b: invokevirtual me/rerere/matrix/_/xb.m_h_R0 ()Z
      // 2e: iload 4
      // 30: ifeq 8f
      // 33: ifeq 87
      // 36: goto 3d
      // 39: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // 41: iload 4
      // 43: ifeq 79
      // 46: goto 4d
      // 49: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4c: athrow
      // 4d: arraylength
      // 4e: bipush 1
      // 4f: isub
      // 50: iflt 75
      // 53: goto 5a
      // 56: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 59: athrow
      // 5a: aload 0
      // 5b: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // 5e: bipush 1
      // 5f: aload 0
      // 60: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // 63: bipush 0
      // 64: aload 0
      // 65: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // 68: arraylength
      // 69: bipush 1
      // 6a: isub
      // 6b: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 6e: goto 75
      // 71: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 74: athrow
      // 75: aload 0
      // 76: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // 79: aload 0
      // 7a: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // 7d: arraylength
      // 7e: bipush 1
      // 7f: isub
      // 80: aload 1
      // 81: aastore
      // 82: iload 4
      // 84: ifne d4
      // 87: bipush 0
      // 88: goto 8f
      // 8b: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 8e: athrow
      // 8f: istore 5
      // 91: iload 5
      // 93: aload 0
      // 94: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // 97: arraylength
      // 98: if_icmpge d4
      // 9b: aload 0
      // 9c: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // 9f: iload 5
      // a1: iload 4
      // a3: ifeq be
      // a6: aaload
      // a7: ifnonnull c5
      // aa: goto b1
      // ad: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // b0: athrow
      // b1: aload 0
      // b2: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // b5: iload 5
      // b7: goto be
      // ba: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // bd: athrow
      // be: aload 1
      // bf: aastore
      // c0: iload 4
      // c2: ifne d4
      // c5: iinc 5 1
      // c8: iload 4
      // ca: ifne 91
      // cd: goto d4
      // d0: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // d3: athrow
      // d4: return
      // try (6 -> 17): 17 java/lang/IllegalArgumentException
      // try (19 -> 24): 25 java/lang/IllegalArgumentException
      // try (23 -> 31): 32 java/lang/IllegalArgumentException
      // try (27 -> 38): 39 java/lang/IllegalArgumentException
      // try (34 -> 53): 54 java/lang/IllegalArgumentException
      // try (58 -> 68): 69 java/lang/IllegalArgumentException
      // try (77 -> 84): 85 java/lang/IllegalArgumentException
      // try (82 -> 90): 91 java/lang/IllegalArgumentException
      // try (93 -> 100): 101 java/lang/IllegalArgumentException
   }

   public void m_6_3754(Object[] var1) {
      System.out.println(Arrays.toString(this.fd_6_1770));
   }

   public static void main(String[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/xb.a J
      // 03: ldc2_w 25301094988954
      // 06: lxor
      // 07: lstore 1
      // 08: new me/rerere/matrix/_/xb
      // 0b: dup
      // 0c: ldc java/lang/Integer
      // 0e: bipush 5
      // 0f: invokespecial me/rerere/matrix/_/xb.<init> (Ljava/lang/Class;I)V
      // 12: astore 4
      // 14: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 17: bipush 0
      // 18: istore 5
      // 1a: istore 3
      // 1b: iload 5
      // 1d: getstatic me/rerere/matrix/_/xb.e J
      // 20: l2i
      // 21: if_icmpge 58
      // 24: aload 4
      // 26: iload 5
      // 28: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b: invokevirtual me/rerere/matrix/_/xb.h (Ljava/lang/Object;)V
      // 2e: iload 3
      // 2f: ifne 54
      // 32: aload 4
      // 34: invokevirtual me/rerere/matrix/_/xb.m_h_R0 ()Z
      // 37: ifeq 51
      // 3a: goto 41
      // 3d: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 40: athrow
      // 41: aload 4
      // 43: bipush 0
      // 44: anewarray 4
      // 47: invokevirtual me/rerere/matrix/_/xb.m_6_3754 ([Ljava/lang/Object;)V
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 50: athrow
      // 51: iinc 5 1
      // 54: iload 3
      // 55: ifeq 1b
      // 58: return
      // try (18 -> 27): 28 java/lang/IllegalArgumentException
      // try (24 -> 34): 35 java/lang/IllegalArgumentException
   }

   public boolean m_h_R0() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/xb.a J
      // 03: ldc2_w 94263246816602
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: getfield me/rerere/matrix/_/xb.fd_6_1770 [Ljava/lang/Object;
      // 0c: astore 4
      // 0e: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 11: aload 4
      // 13: arraylength
      // 14: istore 5
      // 16: istore 3
      // 17: bipush 0
      // 18: istore 6
      // 1a: iload 6
      // 1c: iload 5
      // 1e: if_icmpge 45
      // 21: aload 4
      // 23: iload 6
      // 25: aaload
      // 26: astore 7
      // 28: iload 3
      // 29: ifeq 41
      // 2c: aload 7
      // 2e: ifnonnull 3e
      // 31: goto 38
      // 34: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 37: athrow
      // 38: bipush 0
      // 39: ireturn
      // 3a: invokestatic me/rerere/matrix/_/xb.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3d: athrow
      // 3e: iinc 6 1
      // 41: iload 3
      // 42: ifne 1a
      // 45: bipush 1
      // 46: ireturn
      // try (21 -> 25): 26 java/lang/IllegalArgumentException
      // try (23 -> 30): 30 java/lang/IllegalArgumentException
   }

   public xb(Class var1, int var2) {
      long var3 = a ^ 122276204366038L;
      int var5 = sb.m_6_3533();
      super();
      if (var5 == 0) {
         try {
            if (var2 <= 1) {
               throw new IllegalArgumentException(a(13714, 2383943518281016147L ^ var3));
            }
         } catch (IllegalArgumentException var6) {
            throw a(var6);
         }

         this.fd_6_1770 = (Object[])Array.newInstance(var1, var2);
      }
   }

   public void m_2_3757(Object[] var1) {
      Arrays.fill(this.fd_6_1770, null);
   }

   public Object[] m_h_R1() {
      return this.fd_6_1770;
   }

   public static void m_6_3758(boolean var0) {
      fd_2_1771 = var0;
   }

   public static boolean m_6_3759() {
      return fd_2_1771;
   }

   public static boolean m_2_3760() {
      boolean var0 = m_6_3759();

      try {
         return !var0;
      } catch (IllegalArgumentException var1) {
         throw a(var1);
      }
   }

   static {
      long var5 = a ^ 65462946313328L;
      m_6_3758(false);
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
      String var11 = "\u001b9ol³`«Ì!zîÒJî~¡H9Ò\u0010\n±rò\u0003¹ßv aâæ³Fÿ£¦\u009e¯\u001a(mÁ½»¿¦Å\u008eZ\u0095Àþz\u0092Àj\u0001QÉ~\u0017qMxyxI9\u0081}8w\u001e\u0086w°Bá}\t";
      int var13 = "\u001b9ol³`«Ì!zîÒJî~¡H9Ò\u0010\n±rò\u0003¹ßv aâæ³Fÿ£¦\u009e¯\u001a(mÁ½»¿¦Å\u008eZ\u0095Àþz\u0092Àj\u0001QÉ~\u0017qMxyxI9\u0081}8w\u001e\u0086w°Bá}\t"
         .length();
      char var10 = '(';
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
            long var2 = -8725179369821743929L;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2956;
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
            throw new RuntimeException("me/rerere/matrix/_/xb", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/xb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
