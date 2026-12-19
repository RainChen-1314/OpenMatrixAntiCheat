package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_68_252 {
   @NotNull
   public static final C_68_252 fd_6_992;
   private static final long a = aq.a(-1788839220934286102L, -1709685107458932346L, MethodHandles.lookup().lookupClass()).a(102159564033577L);
   private static final String b;

   static {
      long var0 = a ^ 72335614373344L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("¤\u000f: \u0014\u008eÐºÇ&åö\u0010E\u0001¼".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      fd_6_992 = new C_68_252();
   }

   @NotNull
   public static final Set m_6_2069(@NotNull String[] param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_68_252.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: new java/util/HashSet
      // 009: dup
      // 00a: invokespecial java/util/HashSet.<init> ()V
      // 00d: checkcast java/util/Set
      // 010: astore 4
      // 012: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 015: bipush 0
      // 016: istore 5
      // 018: istore 3
      // 019: aload 0
      // 01a: arraylength
      // 01b: bipush 1
      // 01c: isub
      // 01d: istore 6
      // 01f: iload 5
      // 021: iload 6
      // 023: if_icmpge 10d
      // 026: aload 0
      // 027: iload 5
      // 029: aaload
      // 02a: ldc "-"
      // 02c: bipush 0
      // 02d: bipush 2
      // 02e: aconst_null
      // 02f: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
      // 032: iload 3
      // 033: lload 1
      // 034: lconst_0
      // 035: lcmp
      // 036: ifle 066
      // 039: ifeq 05f
      // 03c: ifeq 106
      // 03f: goto 046
      // 042: invokestatic me/rerere/matrix/C__/C_68_252.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 045: athrow
      // 046: aload 0
      // 047: iload 5
      // 049: aaload
      // 04a: iload 3
      // 04b: ifeq 07f
      // 04e: goto 055
      // 051: invokestatic me/rerere/matrix/C__/C_68_252.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 054: athrow
      // 055: invokevirtual java/lang/String.length ()I
      // 058: goto 05f
      // 05b: invokestatic me/rerere/matrix/C__/C_68_252.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05e: athrow
      // 05f: lload 1
      // 060: lconst_0
      // 061: lcmp
      // 062: iflt 10a
      // 065: bipush 1
      // 066: if_icmple 106
      // 069: aload 0
      // 06a: iload 5
      // 06c: aaload
      // 06d: bipush 1
      // 06e: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 071: dup
      // 072: getstatic me/rerere/matrix/C__/C_68_252.b Ljava/lang/String;
      // 075: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 078: goto 07f
      // 07b: invokestatic me/rerere/matrix/C__/C_68_252.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07e: athrow
      // 07f: astore 7
      // 081: new java/util/ArrayList
      // 084: dup
      // 085: invokespecial java/util/ArrayList.<init> ()V
      // 088: checkcast java/util/List
      // 08b: astore 8
      // 08d: iload 5
      // 08f: bipush 1
      // 090: iadd
      // 091: istore 9
      // 093: aload 0
      // 094: arraylength
      // 095: istore 10
      // 097: iload 9
      // 099: iload 10
      // 09b: if_icmpge 0e2
      // 09e: aload 0
      // 09f: iload 9
      // 0a1: aaload
      // 0a2: ldc "-"
      // 0a4: bipush 0
      // 0a5: bipush 2
      // 0a6: aconst_null
      // 0a7: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
      // 0aa: iload 3
      // 0ab: lload 1
      // 0ac: lconst_0
      // 0ad: lcmp
      // 0ae: ifle 0b5
      // 0b1: ifeq 105
      // 0b4: iload 3
      // 0b5: ifeq 0da
      // 0b8: goto 0bf
      // 0bb: invokestatic me/rerere/matrix/C__/C_68_252.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0be: athrow
      // 0bf: ifeq 0cf
      // 0c2: goto 0c9
      // 0c5: invokestatic me/rerere/matrix/C__/C_68_252.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c8: athrow
      // 0c9: lload 1
      // 0ca: lconst_0
      // 0cb: lcmp
      // 0cc: ifgt 0e2
      // 0cf: aload 8
      // 0d1: aload 0
      // 0d2: iload 9
      // 0d4: aaload
      // 0d5: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0da: pop
      // 0db: iinc 9 1
      // 0de: iload 3
      // 0df: ifne 097
      // 0e2: aload 4
      // 0e4: lload 1
      // 0e5: lconst_0
      // 0e6: lcmp
      // 0e7: iflt 115
      // 0ea: new me/rerere/matrix/C__/C_02_3
      // 0ed: dup
      // 0ee: aload 7
      // 0f0: ldc " "
      // 0f2: checkcast java/lang/CharSequence
      // 0f5: aload 8
      // 0f7: checkcast java/lang/Iterable
      // 0fa: invokestatic java/lang/String.join (Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;
      // 0fd: invokespecial me/rerere/matrix/C__/C_02_3.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 100: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 105: pop
      // 106: iinc 5 1
      // 109: iload 3
      // 10a: ifne 01f
      // 10d: lload 1
      // 10e: lconst_0
      // 10f: lcmp
      // 110: ifle 109
      // 113: aload 4
      // 115: areturn
      // try (21 -> 36): 37 me/rerere/matrix/_/ls
      // try (35 -> 44): 45 me/rerere/matrix/_/ls
      // try (39 -> 48): 49 me/rerere/matrix/_/ls
      // try (51 -> 65): 66 me/rerere/matrix/_/ls
      // try (84 -> 100): 101 me/rerere/matrix/_/ls
      // try (98 -> 104): 105 me/rerere/matrix/_/ls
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
