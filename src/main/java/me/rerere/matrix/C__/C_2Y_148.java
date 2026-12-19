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

public class C_2Y_148 {
   private final float[] fd_6_490;
   private static int fd_2_491;
   private static final long a = aq.a(2275215174044777225L, 5619374964761866452L, MethodHandles.lookup().lookupClass()).a(233018817893199L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public void m_2_R0(Object[] var1) {
      Arrays.fill(this.fd_6_490, -114.514F);
   }

   public void m_6_R0(Object[] var1) {
      System.out.println(Arrays.toString(this.fd_6_490));
   }

   public C_2Y_148(int var1) {
      long var2 = a ^ 9741417408804L;
      int var4 = sb.m_2_3534();
      super();
      if (var4 != 0) {
         try {
            if (var1 <= 1) {
               throw new IllegalArgumentException(a(26437, 4731247891434442130L ^ var2));
            }
         } catch (IllegalArgumentException var5) {
            throw a(var5);
         }

         this.fd_6_490 = new float[var1];
         Arrays.fill(this.fd_6_490, -114.514F);
      }
   }

   public static void main(String[] var0) {
      long var1 = a ^ 27146289625489L;
      long var3 = var1 ^ 87111707183070L;
      C_2Y_148 var6 = new C_2Y_148(4);
      int var10000 = sb.m_6_3533();
      int var7 = 0;
      int var5 = var10000;

      while (var7 < (int)e) {
         Object[] var10004 = new Object[]{null, (float)var7};
         var10004[0] = var3;
         var6.m_0_R0(var10004);
         var6.m_6_R0(new Object[0]);
         var7++;
         if (var5 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public float m_2_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      float var5 = 0.0F;
      float[] var6 = this.fd_6_490;
      int var7 = var6.length;
      int var10000 = sb.m_2_3534();
      int var8 = 0;
      int var4 = var10000;

      label28:
      while (true) {
         float var11;
         if (var8 < var7) {
            var11 = var6[var8];
         } else {
            var11 = var5;
            if (var2 >= 0L) {
               var13 = var5 / this.fd_6_490.length;
               break;
            }
         }

         do {
            float var9 = var11;
            if (var2 > 0L) {
               float var12 = var5 + var9;
               if (var4 == 0) {
                  return var12;
               }

               var5 = var12;
               var8++;
            }

            if (var4 != 0) {
               continue label28;
            }

            var11 = var5;
         } while (var2 < 0L);

         var13 = var5 / this.fd_6_490.length;
         break;
      }

      return var13;
   }

   public float m_6_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 118090753269241L;
      return (float)Math.sqrt(this.m_0_R1(new Object[]{var4}));
   }

   public void m_0_R0(Object[] param1) {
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
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 2
      // 015: pop
      // 016: getstatic me/rerere/matrix/C__/C_2Y_148.a J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: lload 3
      // 01d: dup2
      // 01e: ldc2_w 90056408466256
      // 021: lxor
      // 022: lstore 5
      // 024: pop2
      // 025: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 028: istore 7
      // 02a: fload 2
      // 02b: ldc -114.514
      // 02d: fcmpl
      // 02e: iload 7
      // 030: ifne 068
      // 033: ifne 055
      // 036: goto 03d
      // 039: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 03c: athrow
      // 03d: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 040: sipush 23088
      // 043: ldc2_w 4518232215996862860
      // 046: lload 3
      // 047: lxor
      // 048: invokedynamic y (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 050: return
      // 051: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 054: athrow
      // 055: aload 0
      // 056: lload 5
      // 058: bipush 1
      // 059: anewarray 4
      // 05c: dup_x2
      // 05d: dup_x2
      // 05e: pop
      // 05f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 062: bipush 0
      // 063: swap
      // 064: aastore
      // 065: invokevirtual me/rerere/matrix/C__/C_2Y_148.m_6_R3 ([Ljava/lang/Object;)Z
      // 068: iload 7
      // 06a: ifne 0d5
      // 06d: ifeq 0cd
      // 070: goto 077
      // 073: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 076: athrow
      // 077: aload 0
      // 078: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 07b: iload 7
      // 07d: lload 3
      // 07e: lconst_0
      // 07f: lcmp
      // 080: iflt 0c0
      // 083: ifne 0b9
      // 086: goto 08d
      // 089: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 08c: athrow
      // 08d: arraylength
      // 08e: bipush 1
      // 08f: isub
      // 090: iflt 0b5
      // 093: goto 09a
      // 096: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 099: athrow
      // 09a: aload 0
      // 09b: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 09e: bipush 1
      // 09f: aload 0
      // 0a0: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 0a3: bipush 0
      // 0a4: aload 0
      // 0a5: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 0a8: arraylength
      // 0a9: bipush 1
      // 0aa: isub
      // 0ab: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0ae: goto 0b5
      // 0b1: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 0b9: aload 0
      // 0ba: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 0bd: arraylength
      // 0be: bipush 1
      // 0bf: isub
      // 0c0: fload 2
      // 0c1: fastore
      // 0c2: iload 7
      // 0c4: lload 3
      // 0c5: lconst_0
      // 0c6: lcmp
      // 0c7: iflt 0ce
      // 0ca: ifeq 135
      // 0cd: bipush 0
      // 0ce: goto 0d5
      // 0d1: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 0d4: athrow
      // 0d5: istore 8
      // 0d7: iload 8
      // 0d9: aload 0
      // 0da: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 0dd: arraylength
      // 0de: if_icmpge 135
      // 0e1: aload 0
      // 0e2: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 0e5: iload 8
      // 0e7: lload 3
      // 0e8: lconst_0
      // 0e9: lcmp
      // 0ea: iflt 113
      // 0ed: iload 7
      // 0ef: ifne 113
      // 0f2: faload
      // 0f3: ldc -114.514
      // 0f5: fcmpl
      // 0f6: lload 3
      // 0f7: lconst_0
      // 0f8: lcmp
      // 0f9: ifle 125
      // 0fc: ifne 120
      // 0ff: goto 106
      // 102: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 105: athrow
      // 106: aload 0
      // 107: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 10a: iload 8
      // 10c: goto 113
      // 10f: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 112: athrow
      // 113: fload 2
      // 114: fastore
      // 115: iload 7
      // 117: lload 3
      // 118: lconst_0
      // 119: lcmp
      // 11a: iflt 125
      // 11d: ifeq 135
      // 120: iinc 8 1
      // 123: iload 7
      // 125: ifeq 0d7
      // 128: lload 3
      // 129: lconst_0
      // 12a: lcmp
      // 12b: ifle 115
      // 12e: goto 135
      // 131: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 134: athrow
      // 135: return
      // try (26 -> 32): 33 java/lang/IllegalArgumentException
      // try (31 -> 43): 43 java/lang/IllegalArgumentException
      // try (57 -> 60): 61 java/lang/IllegalArgumentException
      // try (59 -> 71): 72 java/lang/IllegalArgumentException
      // try (63 -> 78): 79 java/lang/IllegalArgumentException
      // try (74 -> 93): 94 java/lang/IllegalArgumentException
      // try (98 -> 112): 113 java/lang/IllegalArgumentException
      // try (121 -> 138): 139 java/lang/IllegalArgumentException
      // try (130 -> 144): 145 java/lang/IllegalArgumentException
      // try (147 -> 158): 163 java/lang/IllegalArgumentException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public float m_0_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int var5 = 0;
      float var6 = 0.0F;
      int var10000 = sb.m_6_3533();
      float var7 = 0.0F;
      float[] var9 = this.fd_6_490;
      int var4 = var10000;
      int var10 = var9.length;
      int var11 = 0;

      label46:
      while (true) {
         float var18;
         if (var11 < var10) {
            var18 = var9[var11];
         } else {
            var18 = var6;
            if (var2 > 0L) {
               var19 = var6 / var5;
               break;
            }
         }

         do {
            float var12 = var18;
            if (var2 >= 0L) {
               var19 = var6 + var12;
               if (var4 != 0) {
                  break label46;
               }

               var6 = var19;
               var5++;
               var11++;
            }

            if (var4 == 0) {
               continue label46;
            }

            var18 = var6;
         } while (var2 <= 0L);

         var19 = var6 / var5;
         break;
      }

      float var8 = var19;
      var9 = this.fd_6_490;
      var10 = var9.length;
      var11 = 0;

      while (true) {
         if (var11 < var10) {
            float var17 = var9[var11];
            if (var2 > 0L) {
               var20 = (float)(var7 + Math.pow(var17 - var8, 2.0));
               if (var4 != 0) {
                  break;
               }

               var7 = var20;
               var11++;
            }

            if (var4 == 0) {
               continue;
            }
         }

         var20 = var7;
         break;
      }

      return var20;
   }

   public float[] m_6_R2(Object[] var1) {
      return this.fd_6_490;
   }

   public boolean m_6_R3(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/C__/C_2Y_148.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: getfield me/rerere/matrix/C__/C_2Y_148.fd_6_490 [F
      // 16: astore 5
      // 18: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1b: aload 5
      // 1d: arraylength
      // 1e: istore 6
      // 20: istore 4
      // 22: bipush 0
      // 23: istore 7
      // 25: iload 7
      // 27: iload 6
      // 29: if_icmpge 67
      // 2c: aload 5
      // 2e: iload 7
      // 30: faload
      // 31: fstore 8
      // 33: iload 4
      // 35: lload 2
      // 36: lconst_0
      // 37: lcmp
      // 38: ifle 64
      // 3b: ifeq 62
      // 3e: fload 8
      // 40: ldc -114.514
      // 42: fcmpl
      // 43: iload 4
      // 45: ifeq 68
      // 48: goto 4f
      // 4b: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 4e: athrow
      // 4f: ifne 5f
      // 52: goto 59
      // 55: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 58: athrow
      // 59: bipush 0
      // 5a: ireturn
      // 5b: invokestatic me/rerere/matrix/C__/C_2Y_148.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 5e: athrow
      // 5f: iinc 7 1
      // 62: iload 4
      // 64: ifne 25
      // 67: bipush 1
      // 68: ireturn
      // try (29 -> 40): 41 java/lang/IllegalArgumentException
      // try (35 -> 44): 45 java/lang/IllegalArgumentException
      // try (43 -> 49): 49 java/lang/IllegalArgumentException
   }

   public static void m_6_1337(int var0) {
      fd_2_491 = var0;
   }

   public static int m_6_1338() {
      return fd_2_491;
   }

   public static int m_2_1339() {
      int var0 = m_6_1338();

      try {
         return var0 == 0 ? 31 : 0;
      } catch (IllegalArgumentException var1) {
         throw a(var1);
      }
   }

   static {
      long var5 = a ^ 3372030150191L;
      m_6_1337(25);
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
      String var11 = "Â°\u009c\u009ePä\u008d\u0082UÍF\u001b\u008b¯ZÎ\u008cy\u0092B®\u009aª×\u008a\u0093\u0017»°ï\u0099xû¾4\u001fç\u0016Ú\u009e8NB\u009dc9É¤\u0086«A¨DÀ*)âÀÆ\u000fâÃàïÄKi\u0085\u0095ªEÊ¡\"@I Úæ\u009aî¼\u0085¶aN=9\u0085n .IgÉC®";
      int var13 = "Â°\u009c\u009ePä\u008d\u0082UÍF\u001b\u008b¯ZÎ\u008cy\u0092B®\u009aª×\u008a\u0093\u0017»°ï\u0099xû¾4\u001fç\u0016Ú\u009e8NB\u009dc9É¤\u0086«A¨DÀ*)âÀÆ\u000fâÃàïÄKi\u0085\u0095ªEÊ¡\"@I Úæ\u009aî¼\u0085¶aN=9\u0085n .IgÉC®"
         .length();
      char var10 = '(';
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
            long var2 = 5289271830349428520L;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13810;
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
            throw new RuntimeException("me/rerere/matrix/_/2Y", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2Y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
