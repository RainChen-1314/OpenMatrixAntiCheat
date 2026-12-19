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
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.util.Vector;

public class C_6d_284 {
   private long fd_0_1089;
   @NotNull
   private final Vector fd_4_1090;
   private boolean fd_6_1091;
   private final int fd_2_1092;
   private static int fd_1_1093;
   private static final long a = aq.a(1161977323584233086L, -3173325912452875638L, MethodHandles.lookup().lookupClass()).a(89422992419716L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public void m_4_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      this.fd_0_1089 = var2;
   }

   public int m_0_R0(Object[] var1) {
      return this.fd_2_1092;
   }

   public C_6d_284(@NotNull Vector param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_6d_284.a J
      // 03: ldc2_w 103484219931446
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0f: aload 0
      // 10: invokestatic me/rerere/matrix/_/nb.x ()J
      // 13: putfield me/rerere/matrix/C__/C_6d_284.fd_0_1089 J
      // 16: istore 5
      // 18: aload 0
      // 19: sipush 21313
      // 1c: ldc2_w 646892954150283390
      // 1f: lload 3
      // 20: lxor
      // 21: invokedynamic a (IJ)I bsm=me/rerere/matrix/C__/C_6d_284.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: putfield me/rerere/matrix/C__/C_6d_284.fd_6_1091 Z
      // 29: iload 5
      // 2b: ifeq 5c
      // 2e: aload 1
      // 2f: ifnonnull 52
      // 32: goto 39
      // 35: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 38: athrow
      // 39: new java/lang/NullPointerException
      // 3c: dup
      // 3d: sipush 1932
      // 40: ldc2_w 690000364050156392
      // 43: lload 3
      // 44: lxor
      // 45: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 4d: athrow
      // 4e: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 51: athrow
      // 52: aload 0
      // 53: aload 1
      // 54: putfield me/rerere/matrix/C__/C_6d_284.fd_4_1090 Lorg/bukkit/util/Vector;
      // 57: aload 0
      // 58: iload 2
      // 59: putfield me/rerere/matrix/C__/C_6d_284.fd_2_1092 I
      // 5c: return
      // try (11 -> 22): 23 java/lang/NullPointerException
      // try (20 -> 34): 34 java/lang/NullPointerException
   }

   public void m_6_R0(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_6_1091 = var2;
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
      // 000: getstatic me/rerere/matrix/C__/C_6d_284.a J
      // 003: ldc2_w 35991899919634
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00b: istore 4
      // 00d: aload 1
      // 00e: iload 4
      // 010: ifne 025
      // 013: aload 0
      // 014: if_acmpne 024
      // 017: goto 01e
      // 01a: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 023: athrow
      // 024: aload 1
      // 025: iload 4
      // 027: ifne 03e
      // 02a: instanceof me/rerere/matrix/C__/C_6d_284
      // 02d: ifne 03d
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 036: athrow
      // 037: bipush 0
      // 038: ireturn
      // 039: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast me/rerere/matrix/C__/C_6d_284
      // 041: astore 5
      // 043: aload 5
      // 045: aload 0
      // 046: bipush 1
      // 047: anewarray 4
      // 04a: dup_x1
      // 04b: swap
      // 04c: bipush 0
      // 04d: swap
      // 04e: aastore
      // 04f: invokevirtual me/rerere/matrix/C__/C_6d_284.m_6_R2 ([Ljava/lang/Object;)Z
      // 052: iload 4
      // 054: ifne 06f
      // 057: ifne 067
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 060: athrow
      // 061: bipush 0
      // 062: ireturn
      // 063: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 066: athrow
      // 067: aload 0
      // 068: bipush 0
      // 069: anewarray 4
      // 06c: invokevirtual me/rerere/matrix/C__/C_6d_284.m_4_R1 ([Ljava/lang/Object;)I
      // 06f: iload 4
      // 071: ifne 0ab
      // 074: aload 5
      // 076: bipush 0
      // 077: anewarray 4
      // 07a: invokevirtual me/rerere/matrix/C__/C_6d_284.m_4_R1 ([Ljava/lang/Object;)I
      // 07d: if_icmpeq 08d
      // 080: goto 087
      // 083: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 086: athrow
      // 087: bipush 0
      // 088: ireturn
      // 089: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 08c: athrow
      // 08d: aload 0
      // 08e: iload 4
      // 090: ifne 0b5
      // 093: bipush 0
      // 094: anewarray 4
      // 097: invokevirtual me/rerere/matrix/C__/C_6d_284.m_2_R0 ([Ljava/lang/Object;)J
      // 09a: aload 5
      // 09c: bipush 0
      // 09d: anewarray 4
      // 0a0: invokevirtual me/rerere/matrix/C__/C_6d_284.m_2_R0 ([Ljava/lang/Object;)J
      // 0a3: lcmp
      // 0a4: goto 0ab
      // 0a7: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0aa: athrow
      // 0ab: ifeq 0b4
      // 0ae: bipush 0
      // 0af: ireturn
      // 0b0: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: bipush 0
      // 0b6: anewarray 4
      // 0b9: invokevirtual me/rerere/matrix/C__/C_6d_284.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0bc: astore 6
      // 0be: aload 5
      // 0c0: bipush 0
      // 0c1: anewarray 4
      // 0c4: invokevirtual me/rerere/matrix/C__/C_6d_284.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0c7: astore 7
      // 0c9: aload 6
      // 0cb: iload 4
      // 0cd: ifne 0ef
      // 0d0: ifnonnull 0ed
      // 0d3: goto 0da
      // 0d6: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0d9: athrow
      // 0da: aload 7
      // 0dc: ifnull 109
      // 0df: goto 0e6
      // 0e2: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0e5: athrow
      // 0e6: goto 103
      // 0e9: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0ec: athrow
      // 0ed: aload 6
      // 0ef: aload 7
      // 0f1: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0f4: iload 4
      // 0f6: ifne 10a
      // 0f9: ifne 109
      // 0fc: goto 103
      // 0ff: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 102: athrow
      // 103: bipush 0
      // 104: ireturn
      // 105: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 108: athrow
      // 109: bipush 1
      // 10a: ireturn
      // try (6 -> 11): 12 java/lang/NullPointerException
      // try (9 -> 16): 16 java/lang/NullPointerException
      // try (19 -> 23): 24 java/lang/NullPointerException
      // try (21 -> 28): 28 java/lang/NullPointerException
      // try (33 -> 46): 47 java/lang/NullPointerException
      // try (45 -> 51): 51 java/lang/NullPointerException
      // try (57 -> 64): 65 java/lang/NullPointerException
      // try (59 -> 69): 69 java/lang/NullPointerException
      // try (71 -> 82): 83 java/lang/NullPointerException
      // try (85 -> 88): 88 java/lang/NullPointerException
      // try (100 -> 104): 105 java/lang/NullPointerException
      // try (103 -> 109): 110 java/lang/NullPointerException
      // try (107 -> 113): 113 java/lang/NullPointerException
      // try (116 -> 121): 122 java/lang/NullPointerException
      // try (120 -> 126): 126 java/lang/NullPointerException
   }

   public void m_5_2299(Object[] var1) {
      Vector var2 = (Vector)var1[0];
      this.fd_4_1090 = var2;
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
      // 00: getstatic me/rerere/matrix/C__/C_6d_284.a J
      // 03: ldc2_w 48027211030146
      // 06: lxor
      // 07: lstore 1
      // 08: sipush 1958
      // 0b: ldc2_w 5405492216449931564
      // 0e: lload 1
      // 0f: lxor
      // 10: invokedynamic a (IJ)I bsm=me/rerere/matrix/C__/C_6d_284.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: istore 4
      // 17: bipush 1
      // 18: istore 5
      // 1a: iload 5
      // 1c: sipush 29720
      // 1f: ldc2_w 8514385612615117456
      // 22: lload 1
      // 23: lxor
      // 24: invokedynamic a (IJ)I bsm=me/rerere/matrix/C__/C_6d_284.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: imul
      // 2a: aload 0
      // 2b: bipush 0
      // 2c: anewarray 4
      // 2f: invokevirtual me/rerere/matrix/C__/C_6d_284.m_4_R1 ([Ljava/lang/Object;)I
      // 32: iadd
      // 33: istore 5
      // 35: aload 0
      // 36: bipush 0
      // 37: anewarray 4
      // 3a: invokevirtual me/rerere/matrix/C__/C_6d_284.m_2_R0 ([Ljava/lang/Object;)J
      // 3d: lstore 6
      // 3f: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 42: iload 5
      // 44: sipush 29720
      // 47: ldc2_w 8514385612615117456
      // 4a: lload 1
      // 4b: lxor
      // 4c: invokedynamic a (IJ)I bsm=me/rerere/matrix/C__/C_6d_284.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: imul
      // 52: lload 6
      // 54: sipush 26828
      // 57: ldc2_w 408965276705125957
      // 5a: lload 1
      // 5b: lxor
      // 5c: invokedynamic a (IJ)I bsm=me/rerere/matrix/C__/C_6d_284.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: lushr
      // 62: lload 6
      // 64: lxor
      // 65: l2i
      // 66: iadd
      // 67: istore 5
      // 69: istore 3
      // 6a: aload 0
      // 6b: bipush 0
      // 6c: anewarray 4
      // 6f: invokevirtual me/rerere/matrix/C__/C_6d_284.m_6_R1 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 72: astore 8
      // 74: iload 5
      // 76: sipush 29720
      // 79: ldc2_w 8514385612615117456
      // 7c: lload 1
      // 7d: lxor
      // 7e: invokedynamic a (IJ)I bsm=me/rerere/matrix/C__/C_6d_284.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: imul
      // 84: aload 8
      // 86: iload 3
      // 87: ifne aa
      // 8a: ifnonnull a8
      // 8d: goto 94
      // 90: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 93: athrow
      // 94: sipush 9862
      // 97: ldc2_w 830474079361185801
      // 9a: lload 1
      // 9b: lxor
      // 9c: invokedynamic a (IJ)I bsm=me/rerere/matrix/C__/C_6d_284.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: goto ad
      // a4: invokestatic me/rerere/matrix/C__/C_6d_284.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // a7: athrow
      // a8: aload 8
      // aa: invokevirtual java/lang/Object.hashCode ()I
      // ad: iadd
      // ae: istore 5
      // b0: iload 5
      // b2: ireturn
      // try (56 -> 67): 68 java/lang/NullPointerException
      // try (66 -> 76): 76 java/lang/NullPointerException
   }

   @NotNull
   public Vector m_6_R1(Object[] var1) {
      return this.fd_4_1090;
   }

   public void m_1_2300(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_6_1091 = var2;
   }

   public long m_2_R0(Object[] var1) {
      return this.fd_0_1089;
   }

   public boolean m_6_R2(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof C_6d_284;
   }

   public boolean m_0_R1(Object[] var1) {
      return this.fd_6_1091;
   }

   public void m_0_R2(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.fd_2_1092 = var2;
   }

   @Override
   public String toString() {
      long var1 = a ^ 139521520727512L;
      long var3 = var1 ^ 109510592683646L;
      String var10000 = String.valueOf(this.m_6_R1(new Object[0]));
      int var10001 = this.m_4_R1(new Object[0]);
      long var10002 = this.m_2_R0(new Object[0]);
      Object[] var10006 = new Object[]{null, null, null, null, this.m_2_R2(new Object[0])};
      var10006[3] = var3;
      var10006[2] = var10002;
      var10006[1] = var10001;
      var10006[0] = var10000;
      return m_6_R3(var10006);
   }

   public void m_2_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      this.fd_0_1089 = var2;
   }

   public long m_6_R4(Object[] var1) {
      return this.fd_0_1089;
   }

   public int m_4_R1(Object[] var1) {
      return this.fd_2_1092;
   }

   public boolean m_2_R2(Object[] var1) {
      return this.fd_6_1091;
   }

   public Vector m_2_R3(Object[] var1) {
      return this.fd_4_1090;
   }

   public static void m_4_2305(int var0) {
      fd_1_1093 = var0;
   }

   public static int m_6_2306() {
      return fd_1_1093;
   }

   public static int m_2_2307() {
      int var0 = m_6_2306();

      try {
         return var0 == 0 ? 65 : 0;
      } catch (NullPointerException var1) {
         throw a(var1);
      }
   }

   static {
      m_4_2305(116);
      long var11 = a ^ 71585168285364L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "·\u008e®7¨\u0099\u0018ÚÓ\u0018Á\u0088èþkÕôè\u0081\u0086Ë¢î1êÃ\u0087°÷\u0087dh@ÕÑr\u0096¡\u0094\u0005  j°vX\u0002ûMZ\u0003¿\u008bô\u0019\u0086\u0087N¡\u0080ö°²\u0015X&b9\u0006ÞjuÈjvª\u0090¹\u00180\u001e|}%Y\u001d°[\u009a)¬\u008a5ow\tt\u0018\u0015\u001dm/½º-âïß>]\u0093rU>|E¤\u0092\u0081\u0010p\u0095";
      int var19 = "·\u008e®7¨\u0099\u0018ÚÓ\u0018Á\u0088èþkÕôè\u0081\u0086Ë¢î1êÃ\u0087°÷\u0087dh@ÕÑr\u0096¡\u0094\u0005  j°vX\u0002ûMZ\u0003¿\u008bô\u0019\u0086\u0087N¡\u0080ö°²\u0015X&b9\u0006ÞjuÈjvª\u0090¹\u00180\u001e|}%Y\u001d°[\u009a)¬\u008a5ow\tt\u0018\u0015\u001dm/½º-âïß>]\u0093rU>|E¤\u0092\u0081\u0010p\u0095"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "\f0`\u0081×Æ«D»býÚ½N\u0007ß¬ý¨åsx\u00adp";
                     int var5 = "\f0`\u0081×Æ«D»býÚ½N\u0007ß¬ý¨åsx\u00adp".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u00ad\u008a]IÅ/èäÇ?\u0001B\u008c<(Æ";
                                 var5 = "\u00ad\u008a]IÅ/èäÇ?\u0001B\u008c<(Æ".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "ì¸ö¯2a©mð\u0080\u008f3÷=\u0099«åâQ\u0099m[ØdHJÕ\u009c\u008ceTÇÇï?DlN\u000f\u0088õ\u0082Ñ\u0088Hßå\u00818\u0099¬\u0098æ^æQ|2\u0019Â0)µ\u0017ðfn\u0088\fh3\u0010B\u0097µY¿o\u001a\u008d\u0012)*\r\u0018y\u0099¨¸æ\u0000p\u0012\u009auö\u0086";
                  var19 = "ì¸ö¯2a©mð\u0080\u008f3÷=\u0099«åâQ\u0099m[ØdHJÕ\u009c\u008ceTÇÇï?DlN\u000f\u0088õ\u0082Ñ\u0088Hßå\u00818\u0099¬\u0098æ^æQ|2\u0019Â0)µ\u0017ðfn\u0088\fh3\u0010B\u0097µY¿o\u001a\u008d\u0012)*\r\u0018y\u0099¨¸æ\u0000p\u0012\u009auö\u0086"
                     .length();
                  var16 = 24;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2294;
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
            throw new RuntimeException("me/rerere/matrix/_/6d", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6d" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32556;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/6d", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/6d" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
