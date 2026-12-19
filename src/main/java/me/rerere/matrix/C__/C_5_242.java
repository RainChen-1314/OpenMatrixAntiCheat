package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_5_242 {
   @NotNull
   public static final C_5_242 fd_6_965;
   private static int fd_2_966;
   private static final long a = aq.a(-1300394693719305452L, 4374150324973270430L, MethodHandles.lookup().lookupClass()).a(182017231586521L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   @NotNull
   public static final String m_6_1999(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic me/rerere/matrix/C__/C_5_242.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w 74814204696143
      // 017: lxor
      // 018: lstore 3
      // 019: pop2
      // 01a: ldc ""
      // 01c: astore 6
      // 01e: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 021: invokestatic java/lang/management/ManagementFactory.getOperatingSystemMXBean ()Ljava/lang/management/OperatingSystemMXBean;
      // 024: astore 7
      // 026: sipush 26821
      // 029: ldc2_w 3854103774662464411
      // 02c: lload 1
      // 02d: lxor
      // 02e: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_5_242.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: invokestatic java/lang/System.getenv (Ljava/lang/String;)Ljava/lang/String;
      // 036: sipush 18456
      // 039: ldc2_w 8451851272149054276
      // 03c: lload 1
      // 03d: lxor
      // 03e: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_5_242.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: invokestatic java/lang/System.getenv (Ljava/lang/String;)Ljava/lang/String;
      // 046: sipush 17605
      // 049: ldc2_w 43472446954815386
      // 04c: lload 1
      // 04d: lxor
      // 04e: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_5_242.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: invokestatic me/rerere/matrix/_/zt.h (Ljava/lang/String;)Ljava/lang/String;
      // 056: astore 9
      // 058: astore 20
      // 05a: astore 19
      // 05c: bipush 0
      // 05d: istore 10
      // 05f: aload 9
      // 061: checkcast java/lang/CharSequence
      // 064: astore 11
      // 066: bipush 0
      // 067: istore 12
      // 069: bipush 0
      // 06a: istore 13
      // 06c: istore 5
      // 06e: aload 11
      // 070: invokeinterface java/lang/CharSequence.length ()I 1
      // 075: bipush 1
      // 076: isub
      // 077: istore 14
      // 079: bipush 0
      // 07a: istore 15
      // 07c: iload 13
      // 07e: iload 14
      // 080: if_icmpgt 125
      // 083: iload 15
      // 085: iload 5
      // 087: ifeq 096
      // 08a: ifne 099
      // 08d: goto 094
      // 090: invokestatic me/rerere/matrix/C__/C_5_242.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 093: athrow
      // 094: iload 13
      // 096: goto 09b
      // 099: iload 14
      // 09b: istore 16
      // 09d: aload 11
      // 09f: iload 16
      // 0a1: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 0a6: istore 17
      // 0a8: bipush 0
      // 0a9: istore 18
      // 0ab: iload 17
      // 0ad: getstatic me/rerere/matrix/C__/C_5_242.e J
      // 0b0: l2i
      // 0b1: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.compare (II)I
      // 0b4: iload 5
      // 0b6: ifeq 0c4
      // 0b9: ifgt 0c7
      // 0bc: goto 0c3
      // 0bf: invokestatic me/rerere/matrix/C__/C_5_242.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c2: athrow
      // 0c3: bipush 1
      // 0c4: goto 0c8
      // 0c7: bipush 0
      // 0c8: istore 17
      // 0ca: iload 15
      // 0cc: iload 5
      // 0ce: ifeq 117
      // 0d1: ifne 115
      // 0d4: goto 0db
      // 0d7: invokestatic me/rerere/matrix/C__/C_5_242.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0da: athrow
      // 0db: iload 17
      // 0dd: lload 1
      // 0de: lconst_0
      // 0df: lcmp
      // 0e0: iflt 0fe
      // 0e3: iload 5
      // 0e5: ifeq 0fa
      // 0e8: goto 0ef
      // 0eb: invokestatic me/rerere/matrix/C__/C_5_242.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ee: athrow
      // 0ef: ifne 107
      // 0f2: goto 0f9
      // 0f5: invokestatic me/rerere/matrix/C__/C_5_242.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f8: athrow
      // 0f9: bipush 1
      // 0fa: istore 15
      // 0fc: iload 5
      // 0fe: lload 1
      // 0ff: lconst_0
      // 100: lcmp
      // 101: iflt 10c
      // 104: ifne 07c
      // 107: iinc 13 1
      // 10a: iload 5
      // 10c: lload 1
      // 10d: lconst_0
      // 10e: lcmp
      // 10f: iflt 07e
      // 112: ifne 07c
      // 115: iload 17
      // 117: ifne 11d
      // 11a: goto 125
      // 11d: iinc 14 -1
      // 120: iload 5
      // 122: ifne 07c
      // 125: aload 11
      // 127: iload 13
      // 129: iload 14
      // 12b: bipush 1
      // 12c: iadd
      // 12d: invokeinterface java/lang/CharSequence.subSequence (II)Ljava/lang/CharSequence; 3
      // 132: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 135: astore 21
      // 137: aload 19
      // 139: aload 20
      // 13b: aload 21
      // 13d: sipush 15379
      // 140: ldc2_w 8834837280257754958
      // 143: lload 1
      // 144: lxor
      // 145: invokedynamic e (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_5_242.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: invokestatic me/rerere/matrix/_/zt.h (Ljava/lang/String;)Ljava/lang/String;
      // 14d: aload 7
      // 14f: invokeinterface java/lang/management/OperatingSystemMXBean.getAvailableProcessors ()I 1
      // 154: aload 7
      // 156: invokeinterface java/lang/management/OperatingSystemMXBean.getArch ()Ljava/lang/String; 1
      // 15b: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 15e: invokevirtual java/util/Locale.getLanguage ()Ljava/lang/String;
      // 161: bipush 7
      // 163: anewarray 4
      // 166: dup_x1
      // 167: swap
      // 168: bipush 6
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x1
      // 16d: swap
      // 16e: bipush 5
      // 16f: swap
      // 170: aastore
      // 171: dup_x1
      // 172: swap
      // 173: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 176: bipush 4
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: bipush 3
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: bipush 2
      // 181: swap
      // 182: aastore
      // 183: dup_x1
      // 184: swap
      // 185: bipush 1
      // 186: swap
      // 187: aastore
      // 188: dup_x1
      // 189: swap
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: invokestatic me/rerere/matrix/C__/C_5_242.m_2_2000 ([Ljava/lang/Object;)Ljava/lang/String;
      // 190: astore 8
      // 192: lload 1
      // 193: lconst_0
      // 194: lcmp
      // 195: ifle 07c
      // 198: lload 3
      // 199: aload 8
      // 19b: invokestatic me/rerere/matrix/C__/C_2F_129.m_6_1176 (JLjava/lang/String;)Ljava/lang/String;
      // 19e: areturn
      // try (64 -> 68): 69 me/rerere/matrix/_/ls
      // try (81 -> 88): 89 me/rerere/matrix/_/ls
      // try (95 -> 99): 100 me/rerere/matrix/_/ls
      // try (98 -> 109): 110 me/rerere/matrix/_/ls
      // try (102 -> 113): 114 me/rerere/matrix/_/ls
   }

   static {
      m_6_2002(62);
      long var5 = a ^ 83490962392944L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "X\u000b|\f0éÖÖ~àM³ç\u001e£\u0002 \u0098)øùÊS¥xÑ&¼]\u0086e\u0084³\u0016Û=\u0018H\u0007Q\u0089W \u009cÇ\u008d\u0094O\u0082";
      int var13 = "X\u000b|\f0éÖÖ~àM³ç\u001e£\u0002 \u0098)øùÊS¥xÑ&¼]\u0086e\u0084³\u0016Û=\u0018H\u0007Q\u0089W \u009cÇ\u008d\u0094O\u0082".length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[4];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 8166023632224232186L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     fd_6_965 = new C_5_242();
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "\u0091e¼\u0099\u001d\u0088Ç\u0088\u0093K°\u0081\u00933Ép\u0092u®È\u009f!;þ\b>)÷\u001e\u0093Ç'(\u0097Z«\u0094\">\"\u000f\u0007\u0010g%ýçøë\u0097\u000e®ãÅ\u0001\u0010kA<Ñ]ÀÐò]\u0014Ð\u00ad[\u0086ÙN°";
                  var13 = "\u0091e¼\u0099\u001d\u0088Ç\u0088\u0093K°\u0081\u00933Ép\u0092u®È\u009f!;þ\b>)÷\u001e\u0093Ç'(\u0097Z«\u0094\">\"\u000f\u0007\u0010g%ýçøë\u0097\u000e®ãÅ\u0001\u0010kA<Ñ]ÀÐò]\u0014Ð\u00ad[\u0086ÙN°"
                     .length();
                  var10 = ' ';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   @NotNull
   public static final Optional m_6_2001(@Nullable String var0) {
      return Optional.ofNullable(System.getenv(var0));
   }

   public static void m_6_2002(int var0) {
      fd_2_966 = var0;
   }

   public static int m_6_2003() {
      return fd_2_966;
   }

   public static int m_2_2004() {
      int var0 = m_6_2003();

      try {
         return var0 == 0 ? 12 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21769;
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
            throw new RuntimeException("me/rerere/matrix/_/5", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
