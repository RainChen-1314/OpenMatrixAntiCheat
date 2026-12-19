package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;

public final class C_6_243 {
   private final int fd_6_967;
   private final int fd_0_968;
   private final int fd_4_969;
   private int fd_2_970;
   private static final long a = aq.a(-7263964848689083254L, 2096945527870237778L, MethodHandles.lookup().lookupClass()).a(4794359193350L);
   private static final String b;

   public final int m_4_2005(Object[] var1) {
      return this.fd_2_970;
   }

   public final int m_1_2006(Object[] var1) {
      return this.fd_0_968;
   }

   public final int m_0_2007(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/C__/C_6_243.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: bipush 0
      // 13: istore 5
      // 15: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 18: aload 0
      // 19: getfield me/rerere/matrix/C__/C_6_243.fd_2_970 I
      // 1c: aload 0
      // 1d: getfield me/rerere/matrix/C__/C_6_243.fd_4_969 I
      // 20: iadd
      // 21: istore 5
      // 23: istore 4
      // 25: aload 0
      // 26: getfield me/rerere/matrix/C__/C_6_243.fd_0_968 I
      // 29: istore 6
      // 2b: iload 5
      // 2d: aload 0
      // 2e: getfield me/rerere/matrix/C__/C_6_243.fd_6_967 I
      // 31: iload 4
      // 33: ifne 57
      // 36: if_icmpgt 66
      // 39: goto 40
      // 3c: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3f: athrow
      // 40: iload 6
      // 42: iload 4
      // 44: ifne 63
      // 47: goto 4e
      // 4a: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 4d: athrow
      // 4e: iload 5
      // 50: goto 57
      // 53: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 56: athrow
      // 57: if_icmpgt 62
      // 5a: bipush 1
      // 5b: goto 67
      // 5e: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 61: athrow
      // 62: bipush 0
      // 63: goto 67
      // 66: bipush 0
      // 67: ifne 70
      // 6a: aload 0
      // 6b: getfield me/rerere/matrix/C__/C_6_243.fd_0_968 I
      // 6e: istore 5
      // 70: aload 0
      // 71: getfield me/rerere/matrix/C__/C_6_243.fd_2_970 I
      // 74: istore 6
      // 76: iload 6
      // 78: istore 7
      // 7a: bipush 0
      // 7b: istore 8
      // 7d: aload 0
      // 7e: iload 5
      // 80: putfield me/rerere/matrix/C__/C_6_243.fd_2_970 I
      // 83: nop
      // 84: iload 6
      // 86: ireturn
      // try (25 -> 31): 32 java/lang/IllegalStateException
      // try (30 -> 37): 38 java/lang/IllegalStateException
      // try (34 -> 41): 42 java/lang/IllegalStateException
      // try (44 -> 47): 47 java/lang/IllegalStateException
   }

   public C_6_243(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_6_243.a J
      // 03: ldc2_w 52230734021337
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 94341798287185
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 18: aload 0
      // 19: iload 1
      // 1a: putfield me/rerere/matrix/C__/C_6_243.fd_0_968 I
      // 1d: aload 0
      // 1e: iload 2
      // 1f: putfield me/rerere/matrix/C__/C_6_243.fd_6_967 I
      // 22: istore 7
      // 24: aload 0
      // 25: aload 0
      // 26: getfield me/rerere/matrix/C__/C_6_243.fd_0_968 I
      // 29: iload 7
      // 2b: ifne 44
      // 2e: aload 0
      // 2f: getfield me/rerere/matrix/C__/C_6_243.fd_6_967 I
      // 32: if_icmpge 47
      // 35: goto 3c
      // 38: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3b: athrow
      // 3c: bipush 1
      // 3d: goto 44
      // 40: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 43: athrow
      // 44: goto 48
      // 47: bipush -1
      // 48: putfield me/rerere/matrix/C__/C_6_243.fd_4_969 I
      // 4b: nop
      // 4c: aload 0
      // 4d: getfield me/rerere/matrix/C__/C_6_243.fd_0_968 I
      // 50: lload 5
      // 52: bipush 2
      // 53: anewarray 4
      // 56: dup_x2
      // 57: dup_x2
      // 58: pop
      // 59: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c: bipush 1
      // 5d: swap
      // 5e: aastore
      // 5f: dup_x1
      // 60: swap
      // 61: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokestatic me/rerere/matrix/C__/C_2A_124.m_0_1127 ([Ljava/lang/Object;)Z
      // 6a: iload 7
      // 6c: ifne 9e
      // 6f: ifeq d6
      // 72: goto 79
      // 75: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 78: athrow
      // 79: aload 0
      // 7a: getfield me/rerere/matrix/C__/C_6_243.fd_6_967 I
      // 7d: lload 5
      // 7f: bipush 2
      // 80: anewarray 4
      // 83: dup_x2
      // 84: dup_x2
      // 85: pop
      // 86: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 89: bipush 1
      // 8a: swap
      // 8b: aastore
      // 8c: dup_x1
      // 8d: swap
      // 8e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 91: bipush 0
      // 92: swap
      // 93: aastore
      // 94: invokestatic me/rerere/matrix/C__/C_2A_124.m_0_1127 ([Ljava/lang/Object;)Z
      // 97: goto 9e
      // 9a: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 9d: athrow
      // 9e: iload 7
      // a0: ifne b8
      // a3: ifeq d6
      // a6: goto ad
      // a9: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // ac: athrow
      // ad: aload 0
      // ae: getfield me/rerere/matrix/C__/C_6_243.fd_0_968 I
      // b1: goto b8
      // b4: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // b7: athrow
      // b8: iload 7
      // ba: ifne d3
      // bd: aload 0
      // be: getfield me/rerere/matrix/C__/C_6_243.fd_6_967 I
      // c1: if_icmpeq d6
      // c4: goto cb
      // c7: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // ca: athrow
      // cb: bipush 1
      // cc: goto d3
      // cf: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // d2: athrow
      // d3: goto d7
      // d6: bipush 0
      // d7: ifne eb
      // da: bipush 0
      // db: istore 8
      // dd: new java/lang/IllegalStateException
      // e0: dup
      // e1: getstatic me/rerere/matrix/C__/C_6_243.b Ljava/lang/String;
      // e4: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // e7: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // ea: athrow
      // eb: nop
      // ec: aload 0
      // ed: aload 0
      // ee: getfield me/rerere/matrix/C__/C_6_243.fd_0_968 I
      // f1: putfield me/rerere/matrix/C__/C_6_243.fd_2_970 I
      // f4: return
      // try (20 -> 28): 29 java/lang/IllegalStateException
      // try (25 -> 32): 33 java/lang/IllegalStateException
      // try (37 -> 61): 62 java/lang/IllegalStateException
      // try (60 -> 83): 84 java/lang/IllegalStateException
      // try (86 -> 89): 90 java/lang/IllegalStateException
      // try (88 -> 94): 95 java/lang/IllegalStateException
      // try (97 -> 102): 103 java/lang/IllegalStateException
      // try (99 -> 106): 107 java/lang/IllegalStateException
   }

   public final int m_6_2008(Object[] var1) {
      return this.fd_6_967;
   }

   public final int m_2_2009(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic me/rerere/matrix/C__/C_6_243.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: iload 4
      // 1f: aload 0
      // 20: getfield me/rerere/matrix/C__/C_6_243.fd_4_969 I
      // 23: iadd
      // 24: istore 6
      // 26: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 29: aload 0
      // 2a: getfield me/rerere/matrix/C__/C_6_243.fd_0_968 I
      // 2d: istore 7
      // 2f: istore 5
      // 31: iload 6
      // 33: aload 0
      // 34: getfield me/rerere/matrix/C__/C_6_243.fd_6_967 I
      // 37: iload 5
      // 39: ifne 5d
      // 3c: if_icmpgt 6c
      // 3f: goto 46
      // 42: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 45: athrow
      // 46: iload 7
      // 48: iload 5
      // 4a: ifne 69
      // 4d: goto 54
      // 50: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 53: athrow
      // 54: iload 6
      // 56: goto 5d
      // 59: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 5c: athrow
      // 5d: if_icmpgt 68
      // 60: bipush 1
      // 61: goto 6d
      // 64: invokestatic me/rerere/matrix/C__/C_6_243.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 67: athrow
      // 68: bipush 0
      // 69: goto 6d
      // 6c: bipush 0
      // 6d: ifne 76
      // 70: aload 0
      // 71: getfield me/rerere/matrix/C__/C_6_243.fd_0_968 I
      // 74: istore 6
      // 76: iload 6
      // 78: ireturn
      // try (28 -> 34): 35 java/lang/IllegalStateException
      // try (33 -> 40): 41 java/lang/IllegalStateException
      // try (37 -> 44): 45 java/lang/IllegalStateException
      // try (47 -> 50): 50 java/lang/IllegalStateException
   }

   static {
      long var0 = a ^ 31286536452199L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(
         "\u009a\u0018ÒÎ»k$}@»6Õ\u0080\u0084\u001eëèãv¼>0}Õ\u008e\u001c\u0086HiMj\u0083\rgº\u0010ÿj\u0084¬\u0000|üc\u0089×xÛ¼èY\u0011¶¯²*"
            .getBytes("ISO-8859-1")
      );
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
