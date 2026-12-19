package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;

public class ha {
   private static Field fd_2_1327;
   private static Method fd_6_1328;
   private static int[] fd_0_1329;
   private static final long a = aq.a(1798771169650716641L, -7543068332306440670L, MethodHandles.lookup().lookupClass()).a(240981580831429L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public static int m_6_2790(@NotNull Player param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ha.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 09: istore 3
      // 0a: getstatic me/rerere/matrix/_/ha.fd_6_1328 Ljava/lang/reflect/Method;
      // 0d: iload 3
      // 0e: ifeq 59
      // 11: ifnonnull 4e
      // 14: goto 1b
      // 17: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a: athrow
      // 1b: aload 0
      // 1c: invokeinterface org/bukkit/entity/Player.getClass ()Ljava/lang/Class; 1
      // 21: sipush 3537
      // 24: ldc2_w 1606584096249144278
      // 27: lload 1
      // 28: lxor
      // 29: invokedynamic l (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/ha.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: bipush 0
      // 2f: anewarray 53
      // 32: swap
      // 33: dup_x2
      // 34: pop
      // 35: dup2_x1
      // 36: invokestatic me/rerere/matrix/_/a_.b (Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
      // 39: swap
      // 3a: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 3d: putstatic me/rerere/matrix/_/ha.fd_6_1328 Ljava/lang/reflect/Method;
      // 40: getstatic me/rerere/matrix/_/ha.fd_6_1328 Ljava/lang/reflect/Method;
      // 43: bipush 1
      // 44: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 47: goto 4e
      // 4a: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4d: athrow
      // 4e: getstatic me/rerere/matrix/_/ha.fd_6_1328 Ljava/lang/reflect/Method;
      // 51: aload 0
      // 52: bipush 0
      // 53: anewarray 4
      // 56: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 59: astore 4
      // 5b: getstatic me/rerere/matrix/_/ha.fd_2_1327 Ljava/lang/reflect/Field;
      // 5e: ifnonnull ae
      // 61: getstatic me/rerere/matrix/_/w.width Lme/rerere/matrix/_/w;
      // 64: invokestatic me/rerere/matrix/_/w.z (Lme/rerere/matrix/_/w;)Z
      // 67: iload 3
      // 68: lload 1
      // 69: lconst_0
      // 6a: lcmp
      // 6b: iflt b5
      // 6e: ifeq b4
      // 71: goto 78
      // 74: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 77: athrow
      // 78: ifeq ae
      // 7b: goto 82
      // 7e: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 81: athrow
      // 82: aload 4
      // 84: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 87: sipush 7194
      // 8a: ldc2_w 3071709733312754204
      // 8d: lload 1
      // 8e: lxor
      // 8f: invokedynamic l (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/ha.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: dup2
      // 95: invokestatic me/rerere/matrix/_/a_.c (Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
      // 98: swap
      // 99: pop
      // 9a: invokevirtual java/lang/Class.getDeclaredField (Ljava/lang/String;)Ljava/lang/reflect/Field;
      // 9d: putstatic me/rerere/matrix/_/ha.fd_2_1327 Ljava/lang/reflect/Field;
      // a0: getstatic me/rerere/matrix/_/ha.fd_2_1327 Ljava/lang/reflect/Field;
      // a3: bipush 1
      // a4: invokevirtual java/lang/reflect/Field.setAccessible (Z)V
      // a7: goto ae
      // aa: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // ad: athrow
      // ae: getstatic me/rerere/matrix/_/w.width Lme/rerere/matrix/_/w;
      // b1: invokestatic me/rerere/matrix/_/w.x (Lme/rerere/matrix/_/w;)Z
      // b4: iload 3
      // b5: ifeq d1
      // b8: ifeq c9
      // bb: goto c2
      // be: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // c1: athrow
      // c2: aload 0
      // c3: invokeinterface org/bukkit/entity/Player.getPing ()I 1
      // c8: ireturn
      // c9: getstatic me/rerere/matrix/_/ha.fd_2_1327 Ljava/lang/reflect/Field;
      // cc: aload 4
      // ce: invokevirtual java/lang/reflect/Field.getInt (Ljava/lang/Object;)I
      // d1: istore 5
      // d3: iload 5
      // d5: bipush 0
      // d6: invokestatic java/lang/Math.max (II)I
      // d9: ireturn
      // da: astore 4
      // dc: aload 4
      // de: invokevirtual java/lang/Exception.printStackTrace ()V
      // e1: bipush 0
      // e2: ireturn
      // try (80 -> 83): 84 java/lang/Exception
      // try (55 -> 75): 76 java/lang/Exception
      // try (44 -> 56): 57 java/lang/Exception
      // try (42 -> 52): 53 java/lang/Exception
      // try (9 -> 33): 34 java/lang/Exception
      // try (6 -> 10): 11 java/lang/Exception
      // try (6 -> 88): 97 java/lang/Exception
      // try (89 -> 96): 97 java/lang/Exception
   }

   public static int h(@Nullable Player param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/ha.a J
      // 03: ldc2_w 61477385003181
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 606639302764
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 13: istore 5
      // 15: aload 0
      // 16: iload 5
      // 18: ifeq 2c
      // 1b: ifnonnull 2b
      // 1e: goto 25
      // 21: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 24: athrow
      // 25: bipush 0
      // 26: ireturn
      // 27: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2a: athrow
      // 2b: aload 0
      // 2c: invokeinterface org/bukkit/entity/Player.isOnline ()Z 1
      // 31: iload 5
      // 33: ifeq 4c
      // 36: ifne 46
      // 39: goto 40
      // 3c: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3f: athrow
      // 40: bipush 0
      // 41: ireturn
      // 42: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 45: athrow
      // 46: getstatic me/rerere/matrix/_/jv.capacity Lme/rerere/matrix/_/jv;
      // 49: invokevirtual me/rerere/matrix/_/jv.m_h_R1 ()Z
      // 4c: iload 5
      // 4e: ifeq 8d
      // 51: ifeq 88
      // 54: goto 5b
      // 57: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5a: athrow
      // 5b: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 5e: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 61: aload 0
      // 62: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 67: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 6a: astore 6
      // 6c: aload 6
      // 6e: iload 5
      // 70: ifeq 7f
      // 73: ifnull 88
      // 76: goto 7d
      // 79: invokestatic me/rerere/matrix/_/ha.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7c: athrow
      // 7d: aload 6
      // 7f: bipush 0
      // 80: anewarray 4
      // 83: invokevirtual me/rerere/matrix/_/mk.m_9_R1 ([Ljava/lang/Object;)J
      // 86: l2i
      // 87: ireturn
      // 88: aload 0
      // 89: lload 3
      // 8a: invokestatic me/rerere/matrix/_/ha.m_6_2790 (Lorg/bukkit/entity/Player;J)I
      // 8d: ireturn
      // try (12 -> 16): 17 me/rerere/matrix/_/ls
      // try (15 -> 21): 21 me/rerere/matrix/_/ls
      // try (24 -> 28): 29 me/rerere/matrix/_/ls
      // try (27 -> 33): 33 me/rerere/matrix/_/ls
      // try (37 -> 40): 41 me/rerere/matrix/_/ls
      // try (49 -> 53): 54 me/rerere/matrix/_/ls
   }

   public static void m_6_2791(int[] var0) {
      fd_0_1329 = var0;
   }

   public static int[] m_6_2792() {
      return fd_0_1329;
   }

   static {
      long var0 = a ^ 36976486141314L;
      m_6_2791(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "O©\u001f(S\u001aê\u008eu<8ô\u0010ñGÓ 7i\u0007Ó3u\u009b\u009b¾ê.~îQy\u0081¿®\u0081þ\u0088Ï\u0004z~s¿pÜ\u0095'g";
      int var8 = "O©\u001f(S\u001aê\u008eu<8ô\u0010ñGÓ 7i\u0007Ó3u\u009b\u009b¾ê.~îQy\u0081¿®\u0081þ\u0088Ï\u0004z~s¿pÜ\u0095'g".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9927;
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
            throw new RuntimeException("me/rerere/matrix/_/ha", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ha" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
