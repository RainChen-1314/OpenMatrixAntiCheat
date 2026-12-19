package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.sb;

public class C_0m_50 {
   private final long[] fd_6_123;
   private static final long a = aq.a(8879063524592077841L, 8691247758636794837L, MethodHandles.lookup().lookupClass()).a(66959865776777L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long[] f;
   private static final Long[] g;
   private static final Map h;

   public static void main(String[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0m_50.a J
      // 03: ldc2_w 13941126992179
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 82775915035473
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 91065318301295
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: new me/rerere/matrix/C__/C_0m_50
      // 1a: dup
      // 1b: bipush 3
      // 1c: invokespecial me/rerere/matrix/C__/C_0m_50.<init> (I)V
      // 1f: astore 8
      // 21: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 24: bipush 0
      // 25: istore 9
      // 27: istore 7
      // 29: iload 9
      // 2b: getstatic me/rerere/matrix/C__/C_0m_50.e J
      // 2e: l2i
      // 2f: if_icmpge 98
      // 32: aload 8
      // 34: iload 9
      // 36: i2l
      // 37: lload 5
      // 39: bipush 2
      // 3a: anewarray 4
      // 3d: dup_x2
      // 3e: dup_x2
      // 3f: pop
      // 40: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43: bipush 1
      // 44: swap
      // 45: aastore
      // 46: dup_x2
      // 47: dup_x2
      // 48: pop
      // 49: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: invokevirtual me/rerere/matrix/C__/C_0m_50.m_6_R3 ([Ljava/lang/Object;)V
      // 52: iload 7
      // 54: ifeq 93
      // 57: aload 8
      // 59: iload 7
      // 5b: ifeq c4
      // 5e: goto 65
      // 61: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 64: athrow
      // 65: lload 3
      // 66: bipush 1
      // 67: anewarray 4
      // 6a: dup_x2
      // 6b: dup_x2
      // 6c: pop
      // 6d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 70: bipush 0
      // 71: swap
      // 72: aastore
      // 73: invokevirtual me/rerere/matrix/C__/C_0m_50.m_6_R1 ([Ljava/lang/Object;)Z
      // 76: ifeq 90
      // 79: goto 80
      // 7c: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 7f: athrow
      // 80: aload 8
      // 82: bipush 0
      // 83: anewarray 4
      // 86: invokevirtual me/rerere/matrix/C__/C_0m_50.m_2_464 ([Ljava/lang/Object;)V
      // 89: goto 90
      // 8c: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 8f: athrow
      // 90: iinc 9 1
      // 93: iload 7
      // 95: ifne 29
      // 98: aload 8
      // 9a: sipush 32754
      // 9d: ldc2_w 5502740719678085751
      // a0: lload 1
      // a1: lxor
      // a2: invokedynamic g (IJ)J bsm=me/rerere/matrix/C__/C_0m_50.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: lload 5
      // a9: bipush 2
      // aa: anewarray 4
      // ad: dup_x2
      // ae: dup_x2
      // af: pop
      // b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b3: bipush 1
      // b4: swap
      // b5: aastore
      // b6: dup_x2
      // b7: dup_x2
      // b8: pop
      // b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bc: bipush 0
      // bd: swap
      // be: aastore
      // bf: invokevirtual me/rerere/matrix/C__/C_0m_50.m_6_R3 ([Ljava/lang/Object;)V
      // c2: aload 8
      // c4: bipush 0
      // c5: anewarray 4
      // c8: invokevirtual me/rerere/matrix/C__/C_0m_50.m_2_464 ([Ljava/lang/Object;)V
      // cb: return
      // try (27 -> 53): 54 java/lang/IllegalArgumentException
      // try (50 -> 68): 69 java/lang/IllegalArgumentException
      // try (56 -> 75): 76 java/lang/IllegalArgumentException
   }

   public C_0m_50(int var1) {
      long var2 = a ^ 20676671039453L;
      int var4 = sb.m_6_3533();
      super();
      if (var4 == 0) {
         try {
            if (var1 <= 1) {
               throw new IllegalArgumentException(a(5612, 5355493111006260628L ^ var2));
            }
         } catch (IllegalArgumentException var5) {
            throw a(var5);
         }

         this.fd_6_123 = new long[var1];
         Arrays.fill(this.fd_6_123, b(9689, 5822105678216296115L ^ var2));
      }
   }

   public void m_0_463(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      Arrays.fill(this.fd_6_123, b(23509, 8454669070003589001L ^ var2));
   }

   public boolean m_6_R1(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic me/rerere/matrix/C__/C_0m_50.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 16: astore 5
      // 18: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1b: aload 5
      // 1d: arraylength
      // 1e: istore 6
      // 20: bipush 0
      // 21: istore 7
      // 23: istore 4
      // 25: iload 7
      // 27: iload 6
      // 29: if_icmpge 68
      // 2c: aload 5
      // 2e: iload 7
      // 30: laload
      // 31: l2f
      // 32: fstore 8
      // 34: iload 4
      // 36: lload 2
      // 37: lconst_0
      // 38: lcmp
      // 39: iflt 65
      // 3c: ifeq 63
      // 3f: fload 8
      // 41: ldc -1.0
      // 43: fcmpl
      // 44: iload 4
      // 46: ifeq 69
      // 49: goto 50
      // 4c: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4f: athrow
      // 50: ifne 60
      // 53: goto 5a
      // 56: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 59: athrow
      // 5a: bipush 0
      // 5b: ireturn
      // 5c: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 5f: athrow
      // 60: iinc 7 1
      // 63: iload 4
      // 65: ifne 25
      // 68: bipush 1
      // 69: ireturn
      // try (30 -> 41): 42 java/lang/IllegalArgumentException
      // try (36 -> 45): 46 java/lang/IllegalArgumentException
      // try (44 -> 50): 50 java/lang/IllegalArgumentException
   }

   public long[] m_6_R2(Object[] var1) {
      return this.fd_6_123;
   }

   public void m_6_R3(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: pop
      // 017: getstatic me/rerere/matrix/C__/C_0m_50.a J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: lload 4
      // 021: dup2
      // 022: ldc2_w 60497880192270
      // 025: lxor
      // 026: lstore 6
      // 028: dup2
      // 029: ldc2_w 7809041869384
      // 02c: lxor
      // 02d: lstore 8
      // 02f: pop2
      // 030: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 033: istore 10
      // 035: lload 2
      // 036: lconst_0
      // 037: lcmp
      // 038: iload 10
      // 03a: ifeq 082
      // 03d: ifge 06f
      // 040: goto 047
      // 043: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 046: athrow
      // 047: new java/lang/IllegalArgumentException
      // 04a: dup
      // 04b: lload 2
      // 04c: lload 6
      // 04e: bipush 2
      // 04f: anewarray 4
      // 052: dup_x2
      // 053: dup_x2
      // 054: pop
      // 055: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 058: bipush 1
      // 059: swap
      // 05a: aastore
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 061: bipush 0
      // 062: swap
      // 063: aastore
      // 064: invokestatic me/rerere/matrix/C__/C_0m_50.m_6_R0 ([Ljava/lang/Object;)Ljava/lang/String;
      // 067: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 06a: athrow
      // 06b: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 06e: athrow
      // 06f: aload 0
      // 070: lload 8
      // 072: bipush 1
      // 073: anewarray 4
      // 076: dup_x2
      // 077: dup_x2
      // 078: pop
      // 079: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07c: bipush 0
      // 07d: swap
      // 07e: aastore
      // 07f: invokevirtual me/rerere/matrix/C__/C_0m_50.m_6_R1 ([Ljava/lang/Object;)Z
      // 082: iload 10
      // 084: ifeq 0f1
      // 087: ifeq 0e9
      // 08a: goto 091
      // 08d: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 090: athrow
      // 091: aload 0
      // 092: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 095: iload 10
      // 097: lload 4
      // 099: lconst_0
      // 09a: lcmp
      // 09b: ifle 0db
      // 09e: ifeq 0d4
      // 0a1: goto 0a8
      // 0a4: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0a7: athrow
      // 0a8: arraylength
      // 0a9: bipush 1
      // 0aa: isub
      // 0ab: iflt 0d0
      // 0ae: goto 0b5
      // 0b1: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 0b9: bipush 1
      // 0ba: aload 0
      // 0bb: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 0be: bipush 0
      // 0bf: aload 0
      // 0c0: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 0c3: arraylength
      // 0c4: bipush 1
      // 0c5: isub
      // 0c6: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0c9: goto 0d0
      // 0cc: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0cf: athrow
      // 0d0: aload 0
      // 0d1: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 0d4: aload 0
      // 0d5: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 0d8: arraylength
      // 0d9: bipush 1
      // 0da: isub
      // 0db: lload 2
      // 0dc: lastore
      // 0dd: iload 10
      // 0df: lload 4
      // 0e1: lconst_0
      // 0e2: lcmp
      // 0e3: iflt 0ea
      // 0e6: ifne 161
      // 0e9: bipush 0
      // 0ea: goto 0f1
      // 0ed: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0f0: athrow
      // 0f1: istore 11
      // 0f3: iload 11
      // 0f5: aload 0
      // 0f6: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 0f9: arraylength
      // 0fa: if_icmpge 161
      // 0fd: aload 0
      // 0fe: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 101: iload 11
      // 103: lload 4
      // 105: lconst_0
      // 106: lcmp
      // 107: ifle 13d
      // 10a: iload 10
      // 10c: ifeq 13d
      // 10f: laload
      // 110: sipush 23509
      // 113: ldc2_w 8454731355078897482
      // 116: lload 4
      // 118: lxor
      // 119: invokedynamic g (IJ)J bsm=me/rerere/matrix/C__/C_0m_50.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: lcmp
      // 11f: lload 4
      // 121: lconst_0
      // 122: lcmp
      // 123: iflt 150
      // 126: ifne 14b
      // 129: goto 130
      // 12c: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 12f: athrow
      // 130: aload 0
      // 131: getfield me/rerere/matrix/C__/C_0m_50.fd_6_123 [J
      // 134: iload 11
      // 136: goto 13d
      // 139: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 13c: athrow
      // 13d: lload 2
      // 13e: lastore
      // 13f: iload 10
      // 141: lload 4
      // 143: lconst_0
      // 144: lcmp
      // 145: iflt 150
      // 148: ifne 161
      // 14b: iinc 11 1
      // 14e: iload 10
      // 150: ifne 0f3
      // 153: lload 4
      // 155: lconst_0
      // 156: lcmp
      // 157: iflt 13f
      // 15a: goto 161
      // 15d: invokestatic me/rerere/matrix/C__/C_0m_50.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 160: athrow
      // 161: return
      // try (30 -> 36): 37 java/lang/IllegalArgumentException
      // try (35 -> 62): 62 java/lang/IllegalArgumentException
      // try (76 -> 79): 80 java/lang/IllegalArgumentException
      // try (78 -> 90): 91 java/lang/IllegalArgumentException
      // try (82 -> 97): 98 java/lang/IllegalArgumentException
      // try (93 -> 112): 113 java/lang/IllegalArgumentException
      // try (117 -> 131): 132 java/lang/IllegalArgumentException
      // try (140 -> 161): 162 java/lang/IllegalArgumentException
      // try (149 -> 167): 168 java/lang/IllegalArgumentException
      // try (170 -> 181): 186 java/lang/IllegalArgumentException
   }

   public void m_2_464(Object[] var1) {
      System.out.println(Arrays.toString(this.fd_6_123));
   }

   static {
      long var16 = a ^ 60148341898126L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[2];
      int var23 = 0;
      String var22 = "\u0015\u0017fk\u0003P\fß²\u0097\u0093á°ûÀÁ5Ôý\u00ad\u001edRÊW'÷é\u0002üZ$íñù\u0085\u0086Éç\n¨¦B\u008e½9Îé\u009e\u000fÂó¥â¡AÛEÔ.vÈ\u00876B\u001f\u0001p\u0099º\u0003À²\u000e\u0006Ñj¸n(0N\u000b4Æ\\\u001ar»×«\u00158ßú\u0012\u001cf&\u0094{\u0093â'Øºª¹Y\u009aË\u0092xÚ×*é\u009a\u0086~s\u0089Æ\u0097\u009cyCÏ\u001a";
      int var24 = "\u0015\u0017fk\u0003P\fß²\u0097\u0093á°ûÀÁ5Ôý\u00ad\u001edRÊW'÷é\u0002üZ$íñù\u0085\u0086Éç\n¨¦B\u008e½9Îé\u009e\u000fÂó¥â¡AÛEÔ.vÈ\u00876B\u001f\u0001p\u0099º\u0003À²\u000e\u0006Ñj¸n(0N\u000b4Æ\\\u001ar»×«\u00158ßú\u0012\u001cf&\u0094{\u0093â'Øºª¹Y\u009aË\u0092xÚ×*é\u009a\u0086~s\u0089Æ\u0097\u009cyCÏ\u001a"
         .length();
      char var21 = 'P';
      int var20 = -1;

      while (true) {
         byte[] var26 = var18.doFinal(var22.substring(++var20, var20 + var21).getBytes("ISO-8859-1"));
         String var34 = a(var26).intern();
         int var10001 = -1;
         var25[var23++] = var34;
         if ((var20 += var21) >= var24) {
            b = var25;
            c = new String[2];
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)(var16 << var12 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var13 = -5892074448555593324L;
            byte[] var15 = var11.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var37 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var10001 = (byte)-1;
            e = var37;
            h = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[3];
            int var3 = 0;
            String var4 = "\u0010\u0088\u009a\u0011\u001d`\u009d\u0093xv¿\u0086\u0006\u0005ó\u0083\u0094îÿ¾þ&ÌY";
            int var5 = "\u0010\u0088\u009a\u0011\u001d`\u009d\u0093xv¿\u0086\u0006\u0005ó\u0083\u0094îÿ¾þ&ÌY".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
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
               long var10004 = (var10[0] & 255L) << 56
                  | (var10[1] & 255L) << 48
                  | (var10[2] & 255L) << 40
                  | (var10[3] & 255L) << 32
                  | (var10[4] & 255L) << 24
                  | (var10[5] & 255L) << 16
                  | (var10[6] & 255L) << 8
                  | var10[7] & 255L;
               byte var41 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            f = var6;
            g = new Long[3];
            return;
         }

         var21 = var22.charAt(var20);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4306;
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
            throw new RuntimeException("me/rerere/matrix/_/0m", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0m" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15297;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/0m", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/0m" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
