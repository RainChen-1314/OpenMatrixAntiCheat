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

public class C_1h_97 {
   private final int[] fd_6_298;
   private static final long a = aq.a(-9011707340303328238L, -7175869719346401783L, MethodHandles.lookup().lookupClass()).a(259305673500913L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public static void main(String[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_1h_97.a J
      // 03: ldc2_w 99426231769107
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 131810340868496
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 101959770928470
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: new me/rerere/matrix/C__/C_1h_97
      // 1a: dup
      // 1b: bipush 3
      // 1c: invokespecial me/rerere/matrix/C__/C_1h_97.<init> (I)V
      // 1f: astore 8
      // 21: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 24: bipush 0
      // 25: istore 9
      // 27: istore 7
      // 29: iload 9
      // 2b: getstatic me/rerere/matrix/C__/C_1h_97.e J
      // 2e: l2i
      // 2f: if_icmpge 8a
      // 32: aload 8
      // 34: lload 5
      // 36: iload 9
      // 38: bipush 2
      // 39: anewarray 4
      // 3c: dup_x1
      // 3d: swap
      // 3e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 41: bipush 1
      // 42: swap
      // 43: aastore
      // 44: dup_x2
      // 45: dup_x2
      // 46: pop
      // 47: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a: bipush 0
      // 4b: swap
      // 4c: aastore
      // 4d: invokevirtual me/rerere/matrix/C__/C_1h_97.m_0_892 ([Ljava/lang/Object;)V
      // 50: iload 7
      // 52: ifne 85
      // 55: aload 8
      // 57: lload 3
      // 58: bipush 1
      // 59: anewarray 4
      // 5c: dup_x2
      // 5d: dup_x2
      // 5e: pop
      // 5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62: bipush 0
      // 63: swap
      // 64: aastore
      // 65: invokevirtual me/rerere/matrix/C__/C_1h_97.m_6_R0 ([Ljava/lang/Object;)Z
      // 68: ifeq 82
      // 6b: goto 72
      // 6e: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 71: athrow
      // 72: aload 8
      // 74: bipush 0
      // 75: anewarray 4
      // 78: invokevirtual me/rerere/matrix/C__/C_1h_97.m_2_893 ([Ljava/lang/Object;)V
      // 7b: goto 82
      // 7e: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 81: athrow
      // 82: iinc 9 1
      // 85: iload 7
      // 87: ifeq 29
      // 8a: return
      // try (27 -> 61): 62 java/lang/IllegalArgumentException
      // try (48 -> 68): 69 java/lang/IllegalArgumentException
   }

   public boolean m_6_R0(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/C__/C_1h_97.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 16: astore 5
      // 18: aload 5
      // 1a: arraylength
      // 1b: istore 6
      // 1d: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 20: bipush 0
      // 21: istore 7
      // 23: istore 4
      // 25: iload 7
      // 27: iload 6
      // 29: if_icmpge 68
      // 2c: aload 5
      // 2e: iload 7
      // 30: iaload
      // 31: i2f
      // 32: fstore 8
      // 34: iload 4
      // 36: lload 2
      // 37: lconst_0
      // 38: lcmp
      // 39: ifle 65
      // 3c: ifeq 63
      // 3f: fload 8
      // 41: ldc -1.0
      // 43: fcmpl
      // 44: iload 4
      // 46: ifeq 69
      // 49: goto 50
      // 4c: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4f: athrow
      // 50: ifne 60
      // 53: goto 5a
      // 56: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 59: athrow
      // 5a: bipush 0
      // 5b: ireturn
      // 5c: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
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

   public void m_0_892(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: pop
      // 016: getstatic me/rerere/matrix/C__/C_1h_97.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 99860012427870
      // 021: lxor
      // 022: lstore 5
      // 024: dup2
      // 025: ldc2_w 59543672862429
      // 028: lxor
      // 029: lstore 7
      // 02b: pop2
      // 02c: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 02f: istore 9
      // 031: iload 2
      // 032: iload 9
      // 034: ifeq 07b
      // 037: ifge 068
      // 03a: goto 041
      // 03d: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 040: athrow
      // 041: new java/lang/IllegalArgumentException
      // 044: dup
      // 045: iload 2
      // 046: lload 7
      // 048: bipush 2
      // 049: anewarray 4
      // 04c: dup_x2
      // 04d: dup_x2
      // 04e: pop
      // 04f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 052: bipush 1
      // 053: swap
      // 054: aastore
      // 055: dup_x1
      // 056: swap
      // 057: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05a: bipush 0
      // 05b: swap
      // 05c: aastore
      // 05d: invokestatic me/rerere/matrix/C__/C_1h_97.m_6_R2 ([Ljava/lang/Object;)Ljava/lang/String;
      // 060: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 063: athrow
      // 064: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 067: athrow
      // 068: aload 0
      // 069: lload 5
      // 06b: bipush 1
      // 06c: anewarray 4
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075: bipush 0
      // 076: swap
      // 077: aastore
      // 078: invokevirtual me/rerere/matrix/C__/C_1h_97.m_6_R0 ([Ljava/lang/Object;)Z
      // 07b: iload 9
      // 07d: ifeq 0e8
      // 080: ifeq 0e0
      // 083: goto 08a
      // 086: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 089: athrow
      // 08a: aload 0
      // 08b: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 08e: iload 9
      // 090: lload 3
      // 091: lconst_0
      // 092: lcmp
      // 093: ifle 0d3
      // 096: ifeq 0cc
      // 099: goto 0a0
      // 09c: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 09f: athrow
      // 0a0: arraylength
      // 0a1: bipush 1
      // 0a2: isub
      // 0a3: iflt 0c8
      // 0a6: goto 0ad
      // 0a9: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0ac: athrow
      // 0ad: aload 0
      // 0ae: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 0b1: bipush 1
      // 0b2: aload 0
      // 0b3: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 0b6: bipush 0
      // 0b7: aload 0
      // 0b8: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 0bb: arraylength
      // 0bc: bipush 1
      // 0bd: isub
      // 0be: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0c1: goto 0c8
      // 0c4: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 0cc: aload 0
      // 0cd: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 0d0: arraylength
      // 0d1: bipush 1
      // 0d2: isub
      // 0d3: iload 2
      // 0d4: iastore
      // 0d5: iload 9
      // 0d7: lload 3
      // 0d8: lconst_0
      // 0d9: lcmp
      // 0da: ifle 0e1
      // 0dd: ifne 146
      // 0e0: bipush 0
      // 0e1: goto 0e8
      // 0e4: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0e7: athrow
      // 0e8: istore 10
      // 0ea: iload 10
      // 0ec: aload 0
      // 0ed: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 0f0: arraylength
      // 0f1: if_icmpge 146
      // 0f4: aload 0
      // 0f5: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 0f8: iload 10
      // 0fa: iload 9
      // 0fc: lload 3
      // 0fd: lconst_0
      // 0fe: lcmp
      // 0ff: iflt 125
      // 102: ifeq 124
      // 105: iaload
      // 106: lload 3
      // 107: lconst_0
      // 108: lcmp
      // 109: iflt 136
      // 10c: bipush -1
      // 10d: if_icmpne 131
      // 110: goto 117
      // 113: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 116: athrow
      // 117: aload 0
      // 118: getfield me/rerere/matrix/C__/C_1h_97.fd_6_298 [I
      // 11b: iload 10
      // 11d: goto 124
      // 120: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 123: athrow
      // 124: iload 2
      // 125: iastore
      // 126: iload 9
      // 128: lload 3
      // 129: lconst_0
      // 12a: lcmp
      // 12b: ifle 136
      // 12e: ifne 146
      // 131: iinc 10 1
      // 134: iload 9
      // 136: ifne 0ea
      // 139: lload 3
      // 13a: lconst_0
      // 13b: lcmp
      // 13c: ifle 126
      // 13f: goto 146
      // 142: invokestatic me/rerere/matrix/C__/C_1h_97.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 145: athrow
      // 146: return
      // try (30 -> 34): 35 java/lang/IllegalArgumentException
      // try (33 -> 59): 59 java/lang/IllegalArgumentException
      // try (73 -> 76): 77 java/lang/IllegalArgumentException
      // try (75 -> 87): 88 java/lang/IllegalArgumentException
      // try (79 -> 94): 95 java/lang/IllegalArgumentException
      // try (90 -> 109): 110 java/lang/IllegalArgumentException
      // try (114 -> 128): 129 java/lang/IllegalArgumentException
      // try (137 -> 153): 154 java/lang/IllegalArgumentException
      // try (146 -> 159): 160 java/lang/IllegalArgumentException
      // try (162 -> 173): 178 java/lang/IllegalArgumentException
   }

   public C_1h_97(int var1) {
      long var2 = a ^ 14232941039903L;
      int var4 = sb.m_2_3534();
      super();
      if (var4 != 0) {
         try {
            if (var1 <= 1) {
               throw new IllegalArgumentException(a(20076, 4546861288750220051L ^ var2));
            }
         } catch (IllegalArgumentException var5) {
            throw a(var5);
         }

         this.fd_6_298 = new int[var1];
         Arrays.fill(this.fd_6_298, -1);
      }
   }

   public void m_2_893(Object[] var1) {
      System.out.println(Arrays.toString(this.fd_6_298));
   }

   public int[] m_6_R1(Object[] var1) {
      return this.fd_6_298;
   }

   public void m_6_R3(Object[] var1) {
      Arrays.fill(this.fd_6_298, -1);
   }

   static {
      long var5 = a ^ 106164489454243L;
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
      String var11 = "ýH¼\u0088ßjX\u0019'\u001c×¸äg\u00005\u0085}\u0086p8üY$2S\u0085íe\u0000ò+\u0081Då\u001b:º|\u0013\u009f\u00818ä~\u000f²}U\u0007²¥ ´\u008f\u0082\u0080=?ÇÿE,8?\u0098¾a\u0095\f\u00ad\r(Èí=\u0089%¢¦\u0001÷³/\u000fUÿ\u0085®²*ÝA7H\u0012Ý\u0092\u009b\u0018Äé¬×\tl\u000fZ\u009b\u009eä~M";
      int var13 = "ýH¼\u0088ßjX\u0019'\u001c×¸äg\u00005\u0085}\u0086p8üY$2S\u0085íe\u0000ò+\u0081Då\u001b:º|\u0013\u009f\u00818ä~\u000f²}U\u0007²¥ ´\u008f\u0082\u0080=?ÇÿE,8?\u0098¾a\u0095\f\u00ad\r(Èí=\u0089%¢¦\u0001÷³/\u000fUÿ\u0085®²*ÝA7H\u0012Ý\u0092\u009b\u0018Äé¬×\tl\u000fZ\u009b\u009eä~M"
         .length();
      char var10 = 'H';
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
            long var2 = 1770192211116043909L;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21241;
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
            throw new RuntimeException("me/rerere/matrix/_/1h", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/1h" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
