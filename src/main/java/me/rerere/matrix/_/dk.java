package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

/** @deprecated */
public final class dk {
   @NotNull
   private final jv fd_6_1204;
   private int fd_0_1205;
   @NotNull
   private final UUID fd_4_1206;
   private static String[] fd_2_1207;
   private static final long a = aq.a(8649728845131966293L, 2057092118966185965L, MethodHandles.lookup().lookupClass()).a(273154585556605L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;

   @Override
   public int hashCode() {
      long var1 = a ^ 69355916743038L;
      int var3 = this.fd_4_1206.hashCode();
      return a(14669, 8099078158682910469L ^ var1) * var3 + this.fd_6_1204.hashCode();
   }

   public final void m_6_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.fd_0_1205 = a(5205, 4832513906451235703L ^ var2);
   }

   public final void m_0_2599(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: getstatic me/rerere/matrix/_/dk.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1f: istore 5
      // 21: aload 0
      // 22: aload 0
      // 23: getfield me/rerere/matrix/_/dk.fd_0_1205 I
      // 26: iload 2
      // 27: iadd
      // 28: putfield me/rerere/matrix/_/dk.fd_0_1205 I
      // 2b: aload 0
      // 2c: iload 5
      // 2e: ifeq 46
      // 31: getfield me/rerere/matrix/_/dk.fd_0_1205 I
      // 34: ifge 56
      // 37: goto 3e
      // 3a: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3d: athrow
      // 3e: aload 0
      // 3f: goto 46
      // 42: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 45: athrow
      // 46: sipush 5205
      // 49: ldc2_w 4832570153567053352
      // 4c: lload 3
      // 4d: lxor
      // 4e: invokedynamic n (IJ)I bsm=me/rerere/matrix/_/dk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: putfield me/rerere/matrix/_/dk.fd_0_1205 I
      // 56: return
      // try (20 -> 31): 32 me/rerere/matrix/_/ls
      // try (29 -> 35): 36 me/rerere/matrix/_/ls
   }

   public dk(@NotNull UUID var1, @NotNull jv var2) {
      this.fd_4_1206 = var1;
      this.fd_6_1204 = var2;
   }

   public final void m_2_2600(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: getstatic me/rerere/matrix/_/dk.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1f: istore 5
      // 21: aload 0
      // 22: aload 0
      // 23: getfield me/rerere/matrix/_/dk.fd_0_1205 I
      // 26: iload 2
      // 27: isub
      // 28: putfield me/rerere/matrix/_/dk.fd_0_1205 I
      // 2b: aload 0
      // 2c: iload 5
      // 2e: ifeq 46
      // 31: getfield me/rerere/matrix/_/dk.fd_0_1205 I
      // 34: ifge 56
      // 37: goto 3e
      // 3a: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3d: athrow
      // 3e: aload 0
      // 3f: goto 46
      // 42: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 45: athrow
      // 46: sipush 26119
      // 49: ldc2_w 2098022160077732937
      // 4c: lload 3
      // 4d: lxor
      // 4e: invokedynamic n (IJ)I bsm=me/rerere/matrix/_/dk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: putfield me/rerere/matrix/_/dk.fd_0_1205 I
      // 56: return
      // try (20 -> 31): 32 me/rerere/matrix/_/ls
      // try (29 -> 35): 36 me/rerere/matrix/_/ls
   }

   @NotNull
   public final UUID m_6_R1(Object[] var1) {
      return this.fd_4_1206;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/dk.a J
      // 03: ldc2_w 105354742432167
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: iload 4
      // 10: ifeq 25
      // 13: aload 1
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 0
      // 25: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 28: iload 4
      // 2a: ifeq 50
      // 2d: aload 1
      // 2e: dup
      // 2f: ifnull 48
      // 32: goto 39
      // 35: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38: athrow
      // 39: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 3c: iload 4
      // 3e: ifne 51
      // 41: goto 48
      // 44: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 47: athrow
      // 48: pop
      // 49: goto 50
      // 4c: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4f: athrow
      // 50: aconst_null
      // 51: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 54: iload 4
      // 56: ifeq 8f
      // 59: ifne 69
      // 5c: goto 63
      // 5f: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 62: athrow
      // 63: bipush 0
      // 64: ireturn
      // 65: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 68: athrow
      // 69: aload 1
      // 6a: getstatic me/rerere/matrix/_/dk.b Ljava/lang/String;
      // 6d: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 70: aload 1
      // 71: checkcast me/rerere/matrix/_/dk
      // 74: pop
      // 75: aload 0
      // 76: iload 4
      // 78: ifeq 99
      // 7b: getfield me/rerere/matrix/_/dk.fd_4_1206 Ljava/util/UUID;
      // 7e: aload 1
      // 7f: checkcast me/rerere/matrix/_/dk
      // 82: getfield me/rerere/matrix/_/dk.fd_4_1206 Ljava/util/UUID;
      // 85: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 88: goto 8f
      // 8b: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8e: athrow
      // 8f: ifne 98
      // 92: bipush 0
      // 93: ireturn
      // 94: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 97: athrow
      // 98: aload 0
      // 99: getfield me/rerere/matrix/_/dk.fd_6_1204 Lme/rerere/matrix/_/jv;
      // 9c: aload 1
      // 9d: checkcast me/rerere/matrix/_/dk
      // a0: getfield me/rerere/matrix/_/dk.fd_6_1204 Lme/rerere/matrix/_/jv;
      // a3: if_acmpeq ac
      // a6: bipush 0
      // a7: ireturn
      // a8: invokestatic me/rerere/matrix/_/dk.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // ab: athrow
      // ac: bipush 1
      // ad: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 25): 26 me/rerere/matrix/_/ls
      // try (22 -> 31): 32 me/rerere/matrix/_/ls
      // try (28 -> 35): 36 me/rerere/matrix/_/ls
      // try (39 -> 43): 44 me/rerere/matrix/_/ls
      // try (42 -> 48): 48 me/rerere/matrix/_/ls
      // try (50 -> 64): 65 me/rerere/matrix/_/ls
      // try (67 -> 70): 70 me/rerere/matrix/_/ls
      // try (73 -> 80): 80 me/rerere/matrix/_/ls
   }

   @NotNull
   public final jv m_6_R2(Object[] var1) {
      return this.fd_6_1204;
   }

   public final void h(int var1) {
      this.fd_0_1205 = var1;
   }

   public final int m_6_R3(Object[] var1) {
      return this.fd_0_1205;
   }

   public static void m_6_2601(String[] var0) {
      fd_2_1207 = var0;
   }

   public static String[] m_6_2602() {
      return fd_2_1207;
   }

   static {
      long var11 = a ^ 55984568187581L;
      m_6_2601(null);
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal(
         "\u0001»Ó\u0095½?Ð\u009feÐ\u0010!]\u0096Z³P$K``\u0084\u0010û²ñ^\u0007Vn\u0014x»\u0096\u0019wÌWÚM\u0099\u001eI\u00ad\u0089ÀkÉ\"æY\u001cJ|\u0019`:.rÿ49\u0000Q,:d\u008cHÅaÒ\u000fM\r\u0080+»\u0092(æzVY\u0091tã\u000e"
            .getBytes("ISO-8859-1")
      );
      String var19 = a(var15).intern();
      int var10001 = -1;
      b = var19;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "ÁIÜúUÒZ\u001a¯\u000577VÃ)|JÙËlî¦>D";
      int var5 = "ÁIÜúUÒZ\u001a¯\u000577VÃ)|JÙËlî¦>D".length();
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
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new Integer[3];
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10763;
      if (d[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/dk", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         d[var3] = var15;
      }

      return d[var3];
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
         throw new RuntimeException("me/rerere/matrix/_/dk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
