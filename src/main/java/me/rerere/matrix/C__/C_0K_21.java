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
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.util.Vector;

public class C_0K_21 implements Cloneable {
   private Vector fd_2_72;
   private Vector fd_6_73;
   private static int fd_0_74;
   private static final long a = aq.a(7297575662591164706L, 5703429338995409464L, MethodHandles.lookup().lookupClass()).a(19179660805234L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @Override
   public String toString() {
      long var1 = a ^ 92377475446138L;
      long var3 = var1 ^ 11327193640875L;
      return m_6_R0(new Object[]{String.valueOf(this.m_6_R3(new Object[0])), var3, String.valueOf(this.m_2_262(new Object[0]))});
   }

   @Nullable
   public C_0K_21 m_6_R1(Object[] var1) {
      try {
         C_0K_21 var2 = (C_0K_21)super.clone();
         var2.fd_6_73 = this.fd_6_73.clone();
         var2.fd_2_72 = this.fd_2_72.clone();
         return var2;
      } catch (CloneNotSupportedException var4) {
         var4.printStackTrace();
         return null;
      }
   }

   public boolean m_6_R2(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof C_0K_21;
   }

   public C_0K_21(Vector var1, Vector var2) {
      this.fd_6_73 = var1;
      this.fd_2_72 = var2;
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
      // 00: getstatic me/rerere/matrix/C__/C_0K_21.a J
      // 03: ldc2_w 93656727945980
      // 06: lxor
      // 07: lstore 1
      // 08: sipush 16644
      // 0b: ldc2_w 7474517135737761021
      // 0e: lload 1
      // 0f: lxor
      // 10: invokedynamic p (IJ)I bsm=me/rerere/matrix/C__/C_0K_21.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: istore 4
      // 17: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1a: bipush 1
      // 1b: istore 5
      // 1d: aload 0
      // 1e: bipush 0
      // 1f: anewarray 4
      // 22: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 25: astore 6
      // 27: istore 3
      // 28: iload 5
      // 2a: sipush 9681
      // 2d: ldc2_w 918939945084536875
      // 30: lload 1
      // 31: lxor
      // 32: invokedynamic p (IJ)I bsm=me/rerere/matrix/C__/C_0K_21.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: imul
      // 38: aload 6
      // 3a: iload 3
      // 3b: ifne 5e
      // 3e: ifnonnull 5c
      // 41: goto 48
      // 44: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 47: athrow
      // 48: sipush 15029
      // 4b: ldc2_w 1071762385773778765
      // 4e: lload 1
      // 4f: lxor
      // 50: invokedynamic p (IJ)I bsm=me/rerere/matrix/C__/C_0K_21.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: goto 61
      // 58: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5b: athrow
      // 5c: aload 6
      // 5e: invokevirtual java/lang/Object.hashCode ()I
      // 61: iadd
      // 62: istore 5
      // 64: aload 0
      // 65: bipush 0
      // 66: anewarray 4
      // 69: invokevirtual me/rerere/matrix/C__/C_0K_21.m_2_262 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 6c: astore 7
      // 6e: iload 5
      // 70: sipush 9681
      // 73: ldc2_w 918939945084536875
      // 76: lload 1
      // 77: lxor
      // 78: invokedynamic p (IJ)I bsm=me/rerere/matrix/C__/C_0K_21.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: imul
      // 7e: aload 7
      // 80: iload 3
      // 81: ifne a4
      // 84: ifnonnull a2
      // 87: goto 8e
      // 8a: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8d: athrow
      // 8e: sipush 13080
      // 91: ldc2_w 5369643055535382243
      // 94: lload 1
      // 95: lxor
      // 96: invokedynamic p (IJ)I bsm=me/rerere/matrix/C__/C_0K_21.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: goto a7
      // 9e: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a1: athrow
      // a2: aload 7
      // a4: invokevirtual java/lang/Object.hashCode ()I
      // a7: iadd
      // a8: istore 5
      // aa: iload 5
      // ac: ireturn
      // try (19 -> 30): 31 me/rerere/matrix/_/ls
      // try (29 -> 39): 39 me/rerere/matrix/_/ls
      // try (50 -> 61): 62 me/rerere/matrix/_/ls
      // try (60 -> 70): 70 me/rerere/matrix/_/ls
   }

   public Vector m_2_262(Object[] var1) {
      return this.fd_2_72;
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
      // 000: getstatic me/rerere/matrix/C__/C_0K_21.a J
      // 003: ldc2_w 128388648763067
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 00b: istore 4
      // 00d: aload 1
      // 00e: iload 4
      // 010: ifeq 025
      // 013: aload 0
      // 014: if_acmpne 024
      // 017: goto 01e
      // 01a: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 023: athrow
      // 024: aload 1
      // 025: iload 4
      // 027: ifeq 03e
      // 02a: instanceof me/rerere/matrix/C__/C_0K_21
      // 02d: ifne 03d
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 036: athrow
      // 037: bipush 0
      // 038: ireturn
      // 039: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast me/rerere/matrix/C__/C_0K_21
      // 041: astore 5
      // 043: aload 5
      // 045: iload 4
      // 047: ifeq 068
      // 04a: aload 0
      // 04b: bipush 1
      // 04c: anewarray 4
      // 04f: dup_x1
      // 050: swap
      // 051: bipush 0
      // 052: swap
      // 053: aastore
      // 054: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R2 ([Ljava/lang/Object;)Z
      // 057: ifne 067
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 060: athrow
      // 061: bipush 0
      // 062: ireturn
      // 063: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 066: athrow
      // 067: aload 0
      // 068: bipush 0
      // 069: anewarray 4
      // 06c: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 06f: astore 6
      // 071: aload 5
      // 073: bipush 0
      // 074: anewarray 4
      // 077: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 07a: astore 7
      // 07c: aload 6
      // 07e: iload 4
      // 080: ifeq 0aa
      // 083: ifnonnull 0a8
      // 086: goto 08d
      // 089: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08c: athrow
      // 08d: aload 7
      // 08f: iload 4
      // 091: ifeq 0cc
      // 094: goto 09b
      // 097: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09a: athrow
      // 09b: ifnull 0c4
      // 09e: goto 0a5
      // 0a1: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a4: athrow
      // 0a5: goto 0be
      // 0a8: aload 6
      // 0aa: iload 4
      // 0ac: ifeq 0cc
      // 0af: aload 7
      // 0b1: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0b4: ifne 0c4
      // 0b7: goto 0be
      // 0ba: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bd: athrow
      // 0be: bipush 0
      // 0bf: ireturn
      // 0c0: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c3: athrow
      // 0c4: aload 0
      // 0c5: bipush 0
      // 0c6: anewarray 4
      // 0c9: invokevirtual me/rerere/matrix/C__/C_0K_21.m_2_262 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0cc: astore 8
      // 0ce: aload 5
      // 0d0: bipush 0
      // 0d1: anewarray 4
      // 0d4: invokevirtual me/rerere/matrix/C__/C_0K_21.m_2_262 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0d7: astore 9
      // 0d9: aload 8
      // 0db: iload 4
      // 0dd: ifeq 0ff
      // 0e0: ifnonnull 0fd
      // 0e3: goto 0ea
      // 0e6: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e9: athrow
      // 0ea: aload 9
      // 0ec: ifnull 119
      // 0ef: goto 0f6
      // 0f2: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f5: athrow
      // 0f6: goto 113
      // 0f9: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0fc: athrow
      // 0fd: aload 8
      // 0ff: aload 9
      // 101: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 104: iload 4
      // 106: ifeq 11a
      // 109: ifne 119
      // 10c: goto 113
      // 10f: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 112: athrow
      // 113: bipush 0
      // 114: ireturn
      // 115: invokestatic me/rerere/matrix/C__/C_0K_21.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 118: athrow
      // 119: bipush 1
      // 11a: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (36 -> 51): 51 me/rerere/matrix/_/ls
      // try (63 -> 67): 68 me/rerere/matrix/_/ls
      // try (66 -> 73): 74 me/rerere/matrix/_/ls
      // try (70 -> 77): 78 me/rerere/matrix/_/ls
      // try (82 -> 87): 88 me/rerere/matrix/_/ls
      // try (84 -> 92): 92 me/rerere/matrix/_/ls
      // try (104 -> 108): 109 me/rerere/matrix/_/ls
      // try (107 -> 113): 114 me/rerere/matrix/_/ls
      // try (111 -> 117): 117 me/rerere/matrix/_/ls
      // try (120 -> 125): 126 me/rerere/matrix/_/ls
      // try (124 -> 130): 130 me/rerere/matrix/_/ls
   }

   public Vector m_6_R3(Object[] var1) {
      return this.fd_6_73;
   }

   @NotNull
   public Vector m_0_263(Object[] var1) {
      double var2 = (Double)var1[0];
      Vector var4 = new Vector(this.fd_2_72.getX(), this.fd_2_72.getY(), this.fd_2_72.getZ());
      Vector var5 = new Vector(this.fd_6_73.getX(), this.fd_6_73.getY(), this.fd_6_73.getZ());
      return var5.add(var4.multiply(var2));
   }

   public static void m_6_264(int var0) {
      fd_0_74 = var0;
   }

   public static int m_6_265() {
      return fd_0_74;
   }

   public static int m_2_266() {
      int var0 = m_6_265();

      try {
         return var0 == 0 ? 38 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var11 = a ^ 120138242934226L;
      m_6_264(0);
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "g\u0014ÛHø«û¥Â\u0084Jê%;x÷\u0088\u0084.çJ³«n\u0018ÝíßU&ý/µ¤ú;Yþ\r\u0018Ê&RÔ\u008c\u0099tà»";
      int var19 = "g\u0014ÛHø«û¥Â\u0084Jê%;x÷\u0088\u0084.çJ³«n\u0018ÝíßU&ý/µ¤ú;Yþ\r\u0018Ê&RÔ\u008c\u0099tà»".length();
      char var16 = 24;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new String[2];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[4];
            int var3 = 0;
            String var4 = "ÿÊ\u0092à}\rñÔ¾_¸#\u0002Á\u009b-";
            int var5 = "ÿÊ\u0092à}\rñÔ¾_¸#\u0002Á\u009b-".length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           e = var6;
                           f = new Integer[4];
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "ò\u0002\u008e×û¡2¬Æ´\u007f\\$\u0015\u0098b";
                        var5 = "ò\u0002\u008e×û¡2¬Æ´\u007f\\$\u0015\u0098b".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17887;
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
            throw new RuntimeException("me/rerere/matrix/_/0K", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0K" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15471;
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
            throw new RuntimeException("me/rerere/matrix/_/0K", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/0K" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
