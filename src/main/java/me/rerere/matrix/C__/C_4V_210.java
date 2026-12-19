package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public class C_4V_210 {
   private static final long a = aq.a(6644684282588625224L, -3266734588575079701L, MethodHandles.lookup().lookupClass()).a(81121284065935L);
   private static final String b;

   public static boolean m_6_1817(long var0, @NotNull String var2) {
      var0 = a ^ var0;
      return var2.startsWith(b);
   }

   @NotNull
   public static String m_6_1818(long param0, @NotNull String param2, int param3, byte param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:25 from source 22_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
      //
      // Bytecode:
      // 00: lload 0
      // 01: bipush 8
      // 03: lshl
      // 04: iload 4
      // 06: i2l
      // 07: bipush 56
      // 09: lshl
      // 0a: bipush 56
      // 0c: lushr
      // 0d: lor
      // 0e: getstatic me/rerere/matrix/C__/C_4V_210.a J
      // 11: lxor
      // 12: lstore 5
      // 14: lload 5
      // 16: dup2
      // 17: ldc2_w 32452084726088
      // 1a: lxor
      // 1b: lstore 7
      // 1d: dup2
      // 1e: ldc2_w 73000309801523
      // 21: lxor
      // 22: dup2
      // 23: bipush 8
      // 25: lushr
      // 26: lstore 9
      // 28: dup2
      // 29: bipush 56
      // 2b: lshl
      // 2c: bipush 56
      // 2e: lushr
      // 2f: l2i
      // 30: istore 11
      // 32: pop2
      // 33: pop2
      // 34: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 37: istore 12
      // 39: new java/lang/Exception
      // 3c: dup
      // 3d: invokespecial java/lang/Exception.<init> ()V
      // 40: invokevirtual java/lang/Exception.getStackTrace ()[Ljava/lang/StackTraceElement;
      // 43: bipush 1
      // 44: aaload
      // 45: invokevirtual java/lang/StackTraceElement.getClassName ()Ljava/lang/String;
      // 48: iload 12
      // 4a: ifne 6e
      // 4d: lload 7
      // 4f: dup2_x1
      // 50: pop2
      // 51: iload 4
      // 53: ifle 5f
      // 56: invokestatic me/rerere/matrix/C__/C_4V_210.m_6_1817 (JLjava/lang/String;)Z
      // 59: ifne 6d
      // 5c: lload 9
      // 5e: aload 2
      // 5f: iload 3
      // 60: bipush 1
      // 61: iadd
      // 62: iload 11
      // 64: i2b
      // 65: invokestatic me/rerere/matrix/C__/C_4V_210.m_6_1818 (JLjava/lang/String;IB)Ljava/lang/String;
      // 68: areturn
      // 69: invokestatic me/rerere/matrix/C__/C_4V_210.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6c: athrow
      // 6d: aload 2
      // 6e: invokevirtual java/lang/String.toCharArray ()[C
      // 71: astore 13
      // 73: bipush 0
      // 74: istore 14
      // 76: iload 14
      // 78: aload 13
      // 7a: arraylength
      // 7b: if_icmpge 93
      // 7e: aload 13
      // 80: iload 14
      // 82: aload 13
      // 84: iload 14
      // 86: caload
      // 87: iload 3
      // 88: ixor
      // 89: i2c
      // 8a: castore
      // 8b: iinc 14 1
      // 8e: iload 12
      // 90: ifeq 76
      // 93: iload 4
      // 95: ifle 8e
      // 98: new java/lang/String
      // 9b: dup
      // 9c: aload 13
      // 9e: invokespecial java/lang/String.<init> ([C)V
      // a1: areturn
      // try (45 -> 61): 61 me/rerere/matrix/_/ls
   }

   static {
      long var0 = a ^ 53815694076137L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ZIKæ£+34PÙ=d²\u0085®\u000b\u001d\u001bò¿Ùä£b".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static ls a(ls var0) {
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
