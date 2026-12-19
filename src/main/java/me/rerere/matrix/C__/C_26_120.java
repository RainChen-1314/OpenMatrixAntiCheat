package me.rerere.matrix.C__;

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
import me.rerere.matrix._.aj;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_26_120 {
   private final long fd_4_378;
   private final double fd_0_379;
   @NotNull
   private final UUID fd_9_380;
   private boolean fd_5_381;
   private final double fd_6_382;
   private final double fd_8_383;
   @NotNull
   private final aj fd_2_384;
   private static int[] fd_1_385;
   private static final long a = aq.a(3103233202484736376L, -7357706700740093573L, MethodHandles.lookup().lookupClass()).a(174517202468024L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @Override
   public boolean equals(@Nullable Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_26_120.a J
      // 03: ldc2_w 121897740007164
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
      // 1a: invokestatic me/rerere/matrix/C__/C_26_120.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_26_120.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 0
      // 25: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 28: iload 4
      // 2a: ifeq 50
      // 2d: aload 1
      // 2e: dup
      // 2f: ifnull 48
      // 32: goto 39
      // 35: invokestatic me/rerere/matrix/C__/C_26_120.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38: athrow
      // 39: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 3c: iload 4
      // 3e: ifne 51
      // 41: goto 48
      // 44: invokestatic me/rerere/matrix/C__/C_26_120.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 47: athrow
      // 48: pop
      // 49: goto 50
      // 4c: invokestatic me/rerere/matrix/C__/C_26_120.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4f: athrow
      // 50: aconst_null
      // 51: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 54: iload 4
      // 56: ifeq 8d
      // 59: ifne 69
      // 5c: goto 63
      // 5f: invokestatic me/rerere/matrix/C__/C_26_120.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 62: athrow
      // 63: bipush 0
      // 64: ireturn
      // 65: invokestatic me/rerere/matrix/C__/C_26_120.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 68: athrow
      // 69: aload 1
      // 6a: sipush 795
      // 6d: ldc2_w 4407653367895765597
      // 70: lload 2
      // 71: lxor
      // 72: invokedynamic j (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_26_120.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 7a: aload 1
      // 7b: checkcast me/rerere/matrix/C__/C_26_120
      // 7e: pop
      // 7f: aload 0
      // 80: getfield me/rerere/matrix/C__/C_26_120.fd_9_380 Ljava/util/UUID;
      // 83: aload 1
      // 84: checkcast me/rerere/matrix/C__/C_26_120
      // 87: getfield me/rerere/matrix/C__/C_26_120.fd_9_380 Ljava/util/UUID;
      // 8a: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 8d: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 25): 26 me/rerere/matrix/_/ls
      // try (22 -> 31): 32 me/rerere/matrix/_/ls
      // try (28 -> 35): 36 me/rerere/matrix/_/ls
      // try (39 -> 43): 44 me/rerere/matrix/_/ls
      // try (42 -> 48): 48 me/rerere/matrix/_/ls
   }

   public final long m_2_R0(Object[] var1) {
      return this.fd_4_378;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 83760002179993L;
      long var3 = var1 ^ 121433771513036L;
      double var10000 = this.fd_0_379;
      double var10001 = this.fd_8_383;
      double var10002 = this.fd_6_382;
      aj var10003 = this.fd_2_384;
      long var10004 = this.fd_4_378;
      UUID var10005 = this.fd_9_380;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, null, this.fd_5_381};
      var10009[6] = var3;
      var10009[5] = var10005;
      var10009[4] = var10004;
      var10009[3] = var10003;
      var10009[2] = var10002;
      var10009[1] = var10001;
      var10009[0] = var10000;
      return m_6_R5(var10009);
   }

   public C_26_120(double var1, double var3, double var5, @NotNull aj var7, long var8, @NotNull UUID var10, boolean var11) {
      this.fd_0_379 = var1;
      this.fd_8_383 = var3;
      this.fd_6_382 = var5;
      this.fd_2_384 = var7;
      this.fd_4_378 = var8;
      this.fd_9_380 = var10;
      this.fd_5_381 = var11;
   }

   public final double m_1_1095(Object[] var1) {
      return this.fd_8_383;
   }

   public final long m_6_R0(Object[] var1) {
      return this.fd_4_378;
   }

   public final boolean m_6_R1(Object[] var1) {
      return this.fd_5_381;
   }

   public final double m_5_1104(Object[] var1) {
      return this.fd_6_382;
   }

   @NotNull
   public final UUID m_6_R2(Object[] var1) {
      return this.fd_9_380;
   }

   public final void m_6_R3(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_5_381 = var2;
   }

   public final double m_0_1105(Object[] var1) {
      return this.fd_6_382;
   }

   public final double m_6_R4(Object[] var1) {
      return this.fd_0_379;
   }

   @Override
   public int hashCode() {
      return this.fd_9_380.hashCode();
   }

   @NotNull
   public final UUID m_2_R1(Object[] var1) {
      return this.fd_9_380;
   }

   @NotNull
   public final C_26_120 m_6_1106(double var1, double var3, double var5, @NotNull aj var7, long var8, @NotNull UUID var10, boolean var11) {
      return new C_26_120(var1, var3, var5, var7, var8, var10, var11);
   }

   public final double m_2_R2(Object[] var1) {
      return this.fd_0_379;
   }

   public final double m_4_1107(Object[] var1) {
      return this.fd_8_383;
   }

   @NotNull
   public final aj m_6_R7(Object[] var1) {
      return this.fd_2_384;
   }

   public final boolean m_2_R3(Object[] var1) {
      return this.fd_5_381;
   }

   @NotNull
   public final aj m_2_R4(Object[] var1) {
      return this.fd_2_384;
   }

   public static void m_6_1108(int[] var0) {
      fd_1_385 = var0;
   }

   public static int[] m_6_1109() {
      return fd_1_385;
   }

   static {
      m_6_1108(null);
      long var11 = a ^ 47824564828092L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[8];
      int var18 = 0;
      String var17 = "\u0084Ù\u0002µvZmyB8XO\u0096¶zI[Ü\u0012¤ÖQ\u001e\u008c¥å¢J)\u0011\u0017(\u0010è'Ù\u0019\u0089Bv%üq\u009bºéú\u008a`\u0090g^o\u008c°\u000f®\u0085\u008cB¥FàB\u0016<\u0095iÆ\u0090¡\u0004{\u0085m\u00840\\Ú,\u0092Ñur=D»%=|\u0080OúÉ\u0090ÉÞ%í`\u0015ªÝ¯Þ\u0080\u0085ï[.-\u0087Ýi5\u009aôÀ\u0085\u0010\u0084G=M\u009aïl\u00064\"\u0018OÜ\u0089\u0019\u0014\u0017Y\u008a1ËMn¹cMÂÓ¶tc®éNü\u0014\u0095Sêù¨\u008eM¬ÖÙµø\u0001 \u009fH\u0083pÁÂnJÌ\u001bÄç|¿æ\u001f-=æp\u007f\u0085ýü\u0010\u0090\t5ð,¥ÊðÊÏ\u008fÛ9bv:\u0010+\u001ac¹»º\u001c1ì÷9ePy]Õ\u0010Ü\u0093;2åNc\u0092ß\u0086#\u0084ck=}";
      int var19 = "\u0084Ù\u0002µvZmyB8XO\u0096¶zI[Ü\u0012¤ÖQ\u001e\u008c¥å¢J)\u0011\u0017(\u0010è'Ù\u0019\u0089Bv%üq\u009bºéú\u008a`\u0090g^o\u008c°\u000f®\u0085\u008cB¥FàB\u0016<\u0095iÆ\u0090¡\u0004{\u0085m\u00840\\Ú,\u0092Ñur=D»%=|\u0080OúÉ\u0090ÉÞ%í`\u0015ªÝ¯Þ\u0080\u0085ï[.-\u0087Ýi5\u009aôÀ\u0085\u0010\u0084G=M\u009aïl\u00064\"\u0018OÜ\u0089\u0019\u0014\u0017Y\u008a1ËMn¹cMÂÓ¶tc®éNü\u0014\u0095Sêù¨\u008eM¬ÖÙµø\u0001 \u009fH\u0083pÁÂnJÌ\u001bÄç|¿æ\u001f-=æp\u007f\u0085ýü\u0010\u0090\t5ð,¥ÊðÊÏ\u008fÛ9bv:\u0010+\u001ac¹»º\u001c1ì÷9ePy]Õ\u0010Ü\u0093;2åNc\u0092ß\u0086#\u0084ck=}"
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
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "`Ôïsð\f\u000e\u0081\u0000>\u007f~\u0013÷3*º´\u001a?Æ Û-B©¯\u0001ã\u000b~R4îÀ²\\6lÞ";
                     int var5 = "`Ôïsð\f\u000e\u0081\u0000>\u007f~\u0013÷3*º´\u001a?Æ Û-B©¯\u0001ã\u000b~R4îÀ²\\6lÞ".length();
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
                                    f = new Integer[7];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0004©P{\u008bx\fùß+e\u008bÊ|\u001dk";
                                 var5 = "\u0004©P{\u008bx\fùß+e\u008bÊ|\u001dk".length();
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

                  var17 = "\u0005£\u0082\u009f¨ \u0087|Í\u009d\u00862Rú9\u009f\u0010ô\u0004º1þé\u008al¹]õ¾ô\u008aGk";
                  var19 = "\u0005£\u0082\u009f¨ \u0087|Í\u009d\u00862Rú9\u009f\u0010ô\u0004º1þé\u008al¹]õ¾ô\u008aGk".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 323;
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
            throw new RuntimeException("me/rerere/matrix/_/26", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/26" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14351;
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
            throw new RuntimeException("me/rerere/matrix/_/26", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/26" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
