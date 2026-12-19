package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.mk;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class C_1K_79 {
   private static String[] fd_6_223;
   private static final long a = aq.a(-8787133530587125525L, -8331015782235351675L, MethodHandles.lookup().lookupClass()).a(133952244643487L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public static List m_6_723(long var0, @NotNull Location var2, double var3, @NotNull Set var5, int var6) {
      var0 = a ^ var0;
      long var7 = var0 ^ 100628725484904L;
      return m_6_724(var7, var2, var3, var5, var6, 0);
   }

   @NotNull
   public static List m_6_724(long param0, @NotNull Location param2, double param3, @NotNull Set param5, int param6, int param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_1K_79.a J
      // 003: lload 0
      // 004: lxor
      // 005: lstore 0
      // 006: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 009: istore 8
      // 00b: aload 5
      // 00d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 010: pop
      // 011: iload 6
      // 013: iload 8
      // 015: ifeq 043
      // 018: sipush 21840
      // 01b: ldc2_w 5719522597606153263
      // 01e: lload 0
      // 01f: lxor
      // 020: invokedynamic e (IJ)I bsm=me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: if_icmple 045
      // 028: goto 02f
      // 02b: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 02e: athrow
      // 02f: sipush 13548
      // 032: ldc2_w 2234197386614455698
      // 035: lload 0
      // 036: lxor
      // 037: invokedynamic e (IJ)I bsm=me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: goto 043
      // 03f: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 042: athrow
      // 043: istore 6
      // 045: new java/util/ArrayList
      // 048: dup
      // 049: invokespecial java/util/ArrayList.<init> ()V
      // 04c: astore 9
      // 04e: new org/bukkit/util/BlockIterator
      // 051: dup
      // 052: aload 2
      // 053: dload 3
      // 054: iload 6
      // 056: invokespecial org/bukkit/util/BlockIterator.<init> (Lorg/bukkit/Location;DI)V
      // 059: astore 10
      // 05b: aload 10
      // 05d: invokevirtual org/bukkit/util/BlockIterator.hasNext ()Z
      // 060: ifeq 0f3
      // 063: aload 10
      // 065: invokevirtual org/bukkit/util/BlockIterator.next ()Lorg/bukkit/block/Block;
      // 068: astore 11
      // 06a: aload 9
      // 06c: lload 0
      // 06d: lconst_0
      // 06e: lcmp
      // 06f: ifle 100
      // 072: aload 11
      // 074: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 079: pop
      // 07a: iload 8
      // 07c: ifeq 0fe
      // 07f: iload 7
      // 081: iload 8
      // 083: lload 0
      // 084: lconst_0
      // 085: lcmp
      // 086: iflt 0b9
      // 089: ifeq 0b7
      // 08c: goto 093
      // 08f: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 092: athrow
      // 093: ifeq 0cc
      // 096: goto 09d
      // 099: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 09c: athrow
      // 09d: aload 9
      // 09f: iload 8
      // 0a1: ifeq 0cb
      // 0a4: goto 0ab
      // 0a7: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0aa: athrow
      // 0ab: invokeinterface java/util/List.size ()I 1
      // 0b0: goto 0b7
      // 0b3: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b6: athrow
      // 0b7: iload 7
      // 0b9: if_icmple 0cc
      // 0bc: aload 9
      // 0be: bipush 0
      // 0bf: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 0c4: goto 0cb
      // 0c7: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ca: athrow
      // 0cb: pop
      // 0cc: aload 11
      // 0ce: invokeinterface org/bukkit/block/Block.getType ()Lorg/bukkit/Material; 1
      // 0d3: astore 12
      // 0d5: aload 5
      // 0d7: aload 12
      // 0d9: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0de: lload 0
      // 0df: lconst_0
      // 0e0: lcmp
      // 0e1: ifle 0f0
      // 0e4: ifne 0ee
      // 0e7: goto 0f3
      // 0ea: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ed: athrow
      // 0ee: iload 8
      // 0f0: ifne 05b
      // 0f3: lload 0
      // 0f4: lconst_0
      // 0f5: lcmp
      // 0f6: ifle 0fe
      // 0f9: goto 0fe
      // 0fc: astore 10
      // 0fe: aload 9
      // 100: areturn
      // try (93 -> 102): 102 java/lang/IllegalStateException
      // try (81 -> 86): 87 java/lang/IllegalStateException
      // try (71 -> 78): 79 java/lang/IllegalStateException
      // try (67 -> 74): 75 java/lang/IllegalStateException
      // try (57 -> 68): 69 java/lang/IllegalStateException
      // try (47 -> 64): 65 java/lang/IllegalStateException
      // try (12 -> 26): 27 java/lang/IllegalStateException
      // try (6 -> 18): 19 java/lang/IllegalStateException
      // try (34 -> 106): 111 java/lang/IllegalStateException
   }

   public static double m_6_725(@NotNull Player param0, long param1, @NotNull mk param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_1K_79.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 09: istore 4
      // 0b: invokestatic me/rerere/matrix/_/s.h ()Z
      // 0e: iload 4
      // 10: ifeq 2e
      // 13: ifne 28
      // 16: goto 1d
      // 19: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1c: athrow
      // 1d: aload 0
      // 1e: invokeinterface org/bukkit/entity/Player.getEyeHeight ()D 1
      // 23: dreturn
      // 24: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 27: athrow
      // 28: getstatic me/rerere/matrix/_/w.salt Lme/rerere/matrix/_/w;
      // 2b: invokestatic me/rerere/matrix/_/w.z (Lme/rerere/matrix/_/w;)Z
      // 2e: iload 4
      // 30: lload 1
      // 31: lconst_0
      // 32: lcmp
      // 33: iflt 56
      // 36: ifeq 4e
      // 39: ifeq a4
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 42: athrow
      // 43: aload 3
      // 44: invokevirtual me/rerere/matrix/_/mk.m_h_R9 ()I
      // 47: goto 4e
      // 4a: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 4d: athrow
      // 4e: lload 1
      // 4f: lconst_0
      // 50: lcmp
      // 51: ifle 89
      // 54: iload 4
      // 56: ifeq 89
      // 59: sipush 1433
      // 5c: ldc2_w 4730517512019106685
      // 5f: lload 1
      // 60: lxor
      // 61: invokedynamic e (IJ)I bsm=me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: if_icmplt a4
      // 69: goto 70
      // 6c: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 6f: athrow
      // 70: aload 0
      // 71: iload 4
      // 73: ifeq 9e
      // 76: goto 7d
      // 79: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 7c: athrow
      // 7d: invokeinterface org/bukkit/entity/Player.isSneaking ()Z 1
      // 82: goto 89
      // 85: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 88: athrow
      // 89: ifeq 9d
      // 8c: aload 0
      // 8d: invokeinterface org/bukkit/entity/Player.getEyeHeight ()D 1
      // 92: ldc2_w 0.27
      // 95: dsub
      // 96: goto a3
      // 99: invokestatic me/rerere/matrix/C__/C_1K_79.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 9c: athrow
      // 9d: aload 0
      // 9e: invokeinterface org/bukkit/entity/Player.getEyeHeight ()D 1
      // a3: dreturn
      // a4: aload 0
      // a5: invokeinterface org/bukkit/entity/Player.getEyeHeight ()D 1
      // aa: dreturn
      // try (6 -> 10): 11 java/lang/IllegalStateException
      // try (9 -> 16): 16 java/lang/IllegalStateException
      // try (20 -> 27): 28 java/lang/IllegalStateException
      // try (26 -> 32): 33 java/lang/IllegalStateException
      // try (35 -> 47): 48 java/lang/IllegalStateException
      // try (41 -> 53): 54 java/lang/IllegalStateException
      // try (50 -> 57): 58 java/lang/IllegalStateException
      // try (60 -> 66): 66 java/lang/IllegalStateException
   }

   public static void m_6_726(String[] var0) {
      fd_6_223 = var0;
   }

   public static String[] m_6_727() {
      return fd_6_223;
   }

   static {
      long var0 = a ^ 16294467334235L;
      m_6_726(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "ô\u001f\u0015,©!9ôMA\u0094@DúÍ\t\u0005R]ÌÜíæè";
      int var7 = "ô\u001f\u0015,©!9ôMA\u0094@DúÍ\t\u0005R]ÌÜíæè".length();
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
      c = new Integer[3];
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20487;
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
            throw new RuntimeException("me/rerere/matrix/_/1K", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/1K" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
