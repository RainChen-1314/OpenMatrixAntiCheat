package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.Pair;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_6V_275 extends C_6n_294 {
   @NotNull
   private List fd_2_1066;
   private static boolean fd_0_1067;
   private static final long a = aq.a(-5762349552651707548L, 4269137331877727448L, MethodHandles.lookup().lookupClass()).a(275497558519251L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public final C_6V_275 m_6_2236(long param1, @NotNull Pair... param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_6V_275.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: aload 0
      // 007: aload 0
      // 008: getfield me/rerere/matrix/C__/C_6V_275.fd_2_1066 Ljava/util/List;
      // 00b: checkcast java/lang/Iterable
      // 00e: astore 5
      // 010: astore 22
      // 012: bipush 0
      // 013: istore 6
      // 015: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 018: aload 5
      // 01a: astore 7
      // 01c: new java/util/ArrayList
      // 01f: dup
      // 020: aload 5
      // 022: sipush 18886
      // 025: ldc2_w 2365525255344386723
      // 028: lload 1
      // 029: lxor
      // 02a: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_6V_275.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
      // 032: invokespecial java/util/ArrayList.<init> (I)V
      // 035: checkcast java/util/Collection
      // 038: astore 8
      // 03a: bipush 0
      // 03b: istore 9
      // 03d: istore 4
      // 03f: aload 7
      // 041: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 046: astore 10
      // 048: aload 10
      // 04a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 04f: ifeq 0f4
      // 052: aload 10
      // 054: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 059: astore 11
      // 05b: aload 8
      // 05d: aload 11
      // 05f: checkcast java/lang/String
      // 062: astore 12
      // 064: astore 23
      // 066: bipush 0
      // 067: istore 13
      // 069: aconst_null
      // 06a: astore 14
      // 06c: aload 12
      // 06e: astore 14
      // 070: aload 3
      // 071: astore 15
      // 073: bipush 0
      // 074: istore 16
      // 076: bipush 0
      // 077: istore 17
      // 079: iload 4
      // 07b: lload 1
      // 07c: lconst_0
      // 07d: lcmp
      // 07e: iflt 087
      // 081: ifeq 106
      // 084: aload 15
      // 086: arraylength
      // 087: istore 18
      // 089: iload 17
      // 08b: iload 18
      // 08d: if_icmpge 0e3
      // 090: aload 15
      // 092: iload 17
      // 094: aaload
      // 095: astore 19
      // 097: aload 19
      // 099: astore 20
      // 09b: bipush 0
      // 09c: istore 21
      // 09e: aload 14
      // 0a0: aload 20
      // 0a2: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 0a5: bipush 1
      // 0a6: anewarray 75
      // 0a9: dup_x1
      // 0aa: swap
      // 0ab: bipush 0
      // 0ac: swap
      // 0ad: aastore
      // 0ae: invokestatic me/rerere/matrix/C__/C_6V_275.m_6_R2 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0b1: aload 20
      // 0b3: invokevirtual me/rerere/matrix/thirdparty/kotlin/Pair.getSecond ()Ljava/lang/Object;
      // 0b6: checkcast java/lang/String
      // 0b9: bipush 0
      // 0ba: bipush 4
      // 0bb: aconst_null
      // 0bc: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 0bf: astore 14
      // 0c1: nop
      // 0c2: nop
      // 0c3: iinc 17 1
      // 0c6: iload 4
      // 0c8: lload 1
      // 0c9: lconst_0
      // 0ca: lcmp
      // 0cb: ifle 0f1
      // 0ce: ifeq 0ef
      // 0d1: iload 4
      // 0d3: ifne 089
      // 0d6: lload 1
      // 0d7: lconst_0
      // 0d8: lcmp
      // 0d9: ifle 0c6
      // 0dc: goto 0e3
      // 0df: invokestatic me/rerere/matrix/C__/C_6V_275.b (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e2: athrow
      // 0e3: nop
      // 0e4: aload 14
      // 0e6: aload 23
      // 0e8: swap
      // 0e9: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 0ee: pop
      // 0ef: iload 4
      // 0f1: ifne 048
      // 0f4: aload 8
      // 0f6: checkcast java/util/List
      // 0f9: nop
      // 0fa: lload 1
      // 0fb: lconst_0
      // 0fc: lcmp
      // 0fd: ifle 059
      // 100: aload 22
      // 102: swap
      // 103: putfield me/rerere/matrix/C__/C_6V_275.fd_2_1066 Ljava/util/List;
      // 106: aload 0
      // 107: areturn
      // try (95 -> 106): 111 me/rerere/matrix/_/ls
   }

   public final void m_6_2237(@NotNull List var1) {
      this.fd_2_1066 = var1;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @NotNull
   public final C_6V_275 m_6_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 21942003636519L;
      Iterable var7 = this.fd_2_1066;
      C_6V_275 var16 = this;
      int var10000 = sb.m_2_3534();
      boolean var8 = false;
      Iterable var9 = var7;
      var var10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, a(30814, 3657316018279668730L ^ var2)));
      int var6 = var10000;
      boolean var11 = false;

      label38:
      for (Object var13 : var9) {
         String var14 = (String)var13;
         ArrayList var17 = var10;
         boolean var15 = false;

         try {
            Object[] var10006 = new Object[]{null, null, null, null, var4};
            var10006[2] = 1;
            var10006[1] = 0;
            var10006[0] = var14;
            var17.add(C_4c_218.m_6_R1(var10006));
         } catch (ls var18) {
            throw b(var18);
         }

         do {
            try {
               var10000 = var6;
               if (var2 >= 0L) {
                  if (var6 == 0) {
                     return this;
                  }

                  var10000 = var6;
               }

               if (var10000 != 0) {
                  continue label38;
               }
            } catch (ls var19) {
               throw b(var19);
            }
         } while (var2 <= 0L);
         break;
      }

      var16.fd_2_1066 = var10;
      return this;
   }

   @NotNull
   public final List m_6_R1(Object[] var1) {
      return this.fd_2_1066;
   }

   @NotNull
   public final List m_6_2241(@Nullable Object var1, @Nullable Object var2) {
      return this.fd_2_1066;
   }

   public C_6V_275(@NotNull C_67_251 var1) {
      long var2 = a ^ 62034634959096L;
      long var4 = var2 ^ 32573273057900L;
      super(null);
      this.fd_2_1066 = var1.m_6_2065(var1, null, var4);
   }

   public static void m_2_2242(boolean var0) {
      fd_0_1067 = var0;
   }

   public static boolean m_0_2243() {
      return fd_0_1067;
   }

   public static boolean m_4_2244() {
      boolean var0 = m_0_2243();

      try {
         return !var0;
      } catch (ls var1) {
         throw b(var1);
      }
   }

   static {
      long var0 = a ^ 121672124601347L;
      m_2_2242(true);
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
      String var6 = "\u0000¯\u009b´î\u0019àñ\"îb\u0091äèY~";
      int var7 = "\u0000¯\u009b´î\u0019àñ\"îb\u0091äèY~".length();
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

   private static ls b(ls var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28414;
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
            throw new RuntimeException("me/rerere/matrix/_/6V", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/6V" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
