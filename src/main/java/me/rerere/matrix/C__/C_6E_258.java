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
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public final class C_6E_258 {
   @Nullable
   private final Entity fd_0_1001;
   @NotNull
   private final Vector fd_4_1002;
   @Nullable
   private final Block fd_6_1003;
   @Nullable
   private final BlockFace fd_2_1004;
   private static Matrix[] fd_1_1005;
   private static final long a = aq.a(-928942303901739206L, 8830938056001871098L, MethodHandles.lookup().lookupClass()).a(74137399773727L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @Override
   public int hashCode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_6E_258.a J
      // 03: ldc2_w 132094036787195
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 3
      // 0c: aload 0
      // 0d: getfield me/rerere/matrix/C__/C_6E_258.fd_4_1002 Lorg/bukkit/util/Vector;
      // 10: invokevirtual org/bukkit/util/Vector.hashCode ()I
      // 13: istore 4
      // 15: iload 4
      // 17: sipush 10566
      // 1a: ldc2_w 6021430817779134506
      // 1d: lload 1
      // 1e: lxor
      // 1f: invokedynamic e (IJ)I bsm=me/rerere/matrix/C__/C_6E_258.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: imul
      // 25: aload 0
      // 26: getfield me/rerere/matrix/C__/C_6E_258.fd_6_1003 Lorg/bukkit/block/Block;
      // 29: iload 3
      // 2a: ifeq 43
      // 2d: ifnonnull 3f
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: goto 46
      // 3b: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3e: athrow
      // 3f: aload 0
      // 40: getfield me/rerere/matrix/C__/C_6E_258.fd_6_1003 Lorg/bukkit/block/Block;
      // 43: invokevirtual java/lang/Object.hashCode ()I
      // 46: iadd
      // 47: istore 4
      // 49: iload 4
      // 4b: sipush 3055
      // 4e: ldc2_w 138567358201631361
      // 51: lload 1
      // 52: lxor
      // 53: invokedynamic e (IJ)I bsm=me/rerere/matrix/C__/C_6E_258.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: imul
      // 59: aload 0
      // 5a: getfield me/rerere/matrix/C__/C_6E_258.fd_0_1001 Lorg/bukkit/entity/Entity;
      // 5d: iload 3
      // 5e: ifeq 77
      // 61: ifnonnull 73
      // 64: goto 6b
      // 67: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6a: athrow
      // 6b: bipush 0
      // 6c: goto 7a
      // 6f: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 72: athrow
      // 73: aload 0
      // 74: getfield me/rerere/matrix/C__/C_6E_258.fd_0_1001 Lorg/bukkit/entity/Entity;
      // 77: invokevirtual java/lang/Object.hashCode ()I
      // 7a: iadd
      // 7b: istore 4
      // 7d: iload 4
      // 7f: sipush 3055
      // 82: ldc2_w 138567358201631361
      // 85: lload 1
      // 86: lxor
      // 87: invokedynamic e (IJ)I bsm=me/rerere/matrix/C__/C_6E_258.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: imul
      // 8d: aload 0
      // 8e: getfield me/rerere/matrix/C__/C_6E_258.fd_2_1004 Lorg/bukkit/block/BlockFace;
      // 91: iload 3
      // 92: ifeq ab
      // 95: ifnonnull a7
      // 98: goto 9f
      // 9b: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9e: athrow
      // 9f: bipush 0
      // a0: goto ae
      // a3: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a6: athrow
      // a7: aload 0
      // a8: getfield me/rerere/matrix/C__/C_6E_258.fd_2_1004 Lorg/bukkit/block/BlockFace;
      // ab: invokevirtual org/bukkit/block/BlockFace.hashCode ()I
      // ae: iadd
      // af: istore 4
      // b1: iload 4
      // b3: ireturn
      // try (10 -> 22): 23 me/rerere/matrix/_/ls
      // try (21 -> 27): 27 me/rerere/matrix/_/ls
      // try (34 -> 46): 47 me/rerere/matrix/_/ls
      // try (45 -> 51): 51 me/rerere/matrix/_/ls
      // try (58 -> 70): 71 me/rerere/matrix/_/ls
      // try (69 -> 75): 75 me/rerere/matrix/_/ls
   }

   public C_6E_258(@NotNull Vector var1, @Nullable Block var2, @Nullable Entity var3, @Nullable BlockFace var4) {
      this.fd_4_1002 = var1;
      this.fd_6_1003 = var2;
      this.fd_0_1001 = var3;
      this.fd_2_1004 = var4;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 45697880952885L;
      long var3 = var1 ^ 32847166325986L;
      Vector var10001 = this.fd_4_1002;
      Block var10002 = this.fd_6_1003;
      Entity var10003 = this.fd_0_1001;
      BlockFace var10004 = this.fd_2_1004;
      return m_6_R5(new Object[]{var3, var10001, var10002, var10003, var10004});
   }

   @Nullable
   public final Entity m_6_R1(Object[] var1) {
      return this.fd_0_1001;
   }

   @Nullable
   public final Entity m_2_R0(Object[] var1) {
      return this.fd_0_1001;
   }

   @Nullable
   public final Block m_2_R1(Object[] var1) {
      return this.fd_6_1003;
   }

   @Nullable
   public final Block m_6_R2(Object[] var1) {
      return this.fd_6_1003;
   }

   @NotNull
   public final Vector m_2_R2(Object[] var1) {
      return this.fd_4_1002;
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
      // 00: getstatic me/rerere/matrix/C__/C_6E_258.a J
      // 03: ldc2_w 138815349774371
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
      // 1a: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifeq 3e
      // 2a: instanceof me/rerere/matrix/C__/C_6E_258
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_6E_258
      // 41: astore 5
      // 43: aload 0
      // 44: getfield me/rerere/matrix/C__/C_6E_258.fd_4_1002 Lorg/bukkit/util/Vector;
      // 47: aload 5
      // 49: getfield me/rerere/matrix/C__/C_6E_258.fd_4_1002 Lorg/bukkit/util/Vector;
      // 4c: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 4f: iload 4
      // 51: ifeq 70
      // 54: ifne 64
      // 57: goto 5e
      // 5a: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5d: athrow
      // 5e: bipush 0
      // 5f: ireturn
      // 60: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 63: athrow
      // 64: aload 0
      // 65: getfield me/rerere/matrix/C__/C_6E_258.fd_6_1003 Lorg/bukkit/block/Block;
      // 68: aload 5
      // 6a: getfield me/rerere/matrix/C__/C_6E_258.fd_6_1003 Lorg/bukkit/block/Block;
      // 6d: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 70: iload 4
      // 72: ifeq 9d
      // 75: ifne 85
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7e: athrow
      // 7f: bipush 0
      // 80: ireturn
      // 81: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 84: athrow
      // 85: aload 0
      // 86: iload 4
      // 88: ifeq a7
      // 8b: getfield me/rerere/matrix/C__/C_6E_258.fd_0_1001 Lorg/bukkit/entity/Entity;
      // 8e: aload 5
      // 90: getfield me/rerere/matrix/C__/C_6E_258.fd_0_1001 Lorg/bukkit/entity/Entity;
      // 93: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 96: goto 9d
      // 99: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9c: athrow
      // 9d: ifne a6
      // a0: bipush 0
      // a1: ireturn
      // a2: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a5: athrow
      // a6: aload 0
      // a7: getfield me/rerere/matrix/C__/C_6E_258.fd_2_1004 Lorg/bukkit/block/BlockFace;
      // aa: aload 5
      // ac: getfield me/rerere/matrix/C__/C_6E_258.fd_2_1004 Lorg/bukkit/block/BlockFace;
      // af: if_acmpeq b8
      // b2: bipush 0
      // b3: ireturn
      // b4: invokestatic me/rerere/matrix/C__/C_6E_258.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b7: athrow
      // b8: bipush 1
      // b9: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 41): 42 me/rerere/matrix/_/ls
      // try (40 -> 46): 46 me/rerere/matrix/_/ls
      // try (53 -> 56): 57 me/rerere/matrix/_/ls
      // try (55 -> 61): 61 me/rerere/matrix/_/ls
      // try (63 -> 70): 71 me/rerere/matrix/_/ls
      // try (73 -> 76): 76 me/rerere/matrix/_/ls
      // try (79 -> 85): 85 me/rerere/matrix/_/ls
   }

   @Nullable
   public final BlockFace m_2_R3(Object[] var1) {
      return this.fd_2_1004;
   }

   @NotNull
   public final Vector m_6_R3(Object[] var1) {
      return this.fd_4_1002;
   }

   @NotNull
   public final C_6E_258 m_6_2103(@NotNull Vector var1, @Nullable Block var2, @Nullable Entity var3, @Nullable BlockFace var4) {
      return new C_6E_258(var1, var2, var3, var4);
   }

   @Nullable
   public final BlockFace m_6_R4(Object[] var1) {
      return this.fd_2_1004;
   }

   public static void m_6_2104(Matrix[] var0) {
      fd_1_1005 = var0;
   }

   public static Matrix[] m_6_2105() {
      return fd_1_1005;
   }

   static {
      Matrix[] var10000 = new Matrix[3];
      m_6_2104(var10000);
      long var11 = a ^ 92124014692112L;
      Cipher var13;
      Cipher var24 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[4];
      int var18 = 0;
      String var17 = "{LIÖ´¯´XsdâÈ¢\u001e2t\u001f\u000f\u008cüWÙï\u0092µ%\\\u001dÞï\u001f\u0080Êú¼½-(\u001dÅ\u0007\u001aíØ)\u0088ü¤Å#2\u001fÒ\u0084\u000em ¸¤\u0004û\u008b{d\u0083ÀÁk\u009dð»cK\u0088\u0001+Byò\u0092\u0019³\u0001Â,\u0003Y\u0082\u000e";
      int var19 = "{LIÖ´¯´XsdâÈ¢\u001e2t\u001f\u000f\u008cüWÙï\u0092µ%\\\u001dÞï\u001f\u0080Êú¼½-(\u001dÅ\u0007\u001aíØ)\u0088ü¤Å#2\u001fÒ\u0084\u000em ¸¤\u0004û\u008b{d\u0083ÀÁk\u009dð»cK\u0088\u0001+Byò\u0092\u0019³\u0001Â,\u0003Y\u0082\u000e"
         .length();
      char var16 = '8';
      int var23 = -1;

      label45:
      while (true) {
         String var25 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var34 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var34;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[4];
                     g = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var27.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "c¡â\u0099ÙnÄ\u0007\u0012§jX:\u0094\u0085Ì3©\u0089«å\u008a\u001a3";
                     int var5 = "c¡â\u0099ÙnÄ\u0007\u0012§jX:\u0094\u0085Ì3©\u0089«å\u008a\u001a3".length();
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
                        byte var39 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var34;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "21Â¡xÞ\u009byU½m(É/a¥ÙLF!aZïO?I\u001a\u0084Ã\fDí\u0018)È`Ú\u009e`ø£LÞ\u0097¥\u0004^·R\u0001\u008fB1\u0097ÌT\u0001";
                  var19 = "21Â¡xÞ\u009byU½m(É/a¥ÙLF!aZïO?I\u001a\u0084Ã\fDí\u0018)È`Ú\u009e`ø£LÞ\u0097¥\u0004^·R\u0001\u008fB1\u0097ÌT\u0001".length();
                  var16 = ' ';
                  var23 = -1;
            }

            var25 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31387;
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
            throw new RuntimeException("me/rerere/matrix/_/6E", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26992;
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
            throw new RuntimeException("me/rerere/matrix/_/6E", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/6E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
