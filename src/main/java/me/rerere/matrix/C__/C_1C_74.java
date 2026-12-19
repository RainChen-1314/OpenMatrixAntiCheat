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

public enum C_1C_74 {
   width,
   radius,
   threshold;

   private static int fd_2_203;
   private static final long a = aq.a(586710223782072497L, 6459989234389509387L, MethodHandles.lookup().lookupClass()).a(76864159424978L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 47586700507708L;
      m_6_670(58);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[5];
      int var5 = 0;
      String var4 = "mA[\u001a»ÅU¤¤\n\u0092Þ\u009eä\u0084N@z\u000bØÆôñA@ft\u008c¡ªý\u0094í\u001dÀÀ»Ü«7PPº9ªàp\u0016DÓ\u00914RK$Â0PK>\u008dRÆoë?\u008b!\u0092\u0085R×ÿ\u0082\u0004\u0096z-v`\"8Yü¬\u0093vç¹÷\u0007jBÛy\u008f\b\u009fõÍ×\u0013 õNy\u0093\u0086\u0004i\u0018é\u009fv'E1Tè¡Y>\u0083¨ÍÆÃç+\u001a\u0099\u001fïh\u009c×Ý\u001c";
      int var6 = "mA[\u001a»ÅU¤¤\n\u0092Þ\u009eä\u0084N@z\u000bØÆôñA@ft\u008c¡ªý\u0094í\u001dÀÀ»Ü«7PPº9ªàp\u0016DÓ\u00914RK$Â0PK>\u008dRÆoë?\u008b!\u0092\u0085R×ÿ\u0082\u0004\u0096z-v`\"8Yü¬\u0093vç¹÷\u0007jBÛy\u008f\b\u009fõÍ×\u0013 õNy\u0093\u0086\u0004i\u0018é\u009fv'E1Tè¡Y>\u0083¨ÍÆÃç+\u001a\u0099\u001fïh\u009c×Ý\u001c"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[5];
                     radius = new C_1C_74();
                     threshold = new C_1C_74();
                     width = new C_1C_74();
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "¤\u0019\u00ad¤\u0006Ã\u0017éÓTÄ9\u0010ÙÒ\u0004\u0010Àm\u008cVr8Y:\u0083«%\u00913¡:Q";
                  var6 = "¤\u0019\u00ad¤\u0006Ã\u0017éÓTÄ9\u0010ÙÒ\u0004\u0010Àm\u008cVr8Y:\u0083«%\u00913¡:Q".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   @NotNull
   public static C_1C_74 m_6_R2(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 1
      // 12: pop
      // 13: getstatic me/rerere/matrix/C__/C_1C_74.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: lload 2
      // 1a: dup2
      // 1b: ldc2_w 5501535919811
      // 1e: lxor
      // 1f: lstore 4
      // 21: pop2
      // 22: invokestatic me/rerere/matrix/C__/C_1C_74.values ()[Lme/rerere/matrix/C__/C_1C_74;
      // 25: astore 7
      // 27: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 2a: aload 7
      // 2c: arraylength
      // 2d: istore 8
      // 2f: bipush 0
      // 30: istore 9
      // 32: istore 6
      // 34: iload 9
      // 36: iload 8
      // 38: if_icmpge 81
      // 3b: aload 7
      // 3d: iload 9
      // 3f: aaload
      // 40: astore 10
      // 42: iload 6
      // 44: lload 2
      // 45: lconst_0
      // 46: lcmp
      // 47: ifle 7e
      // 4a: ifeq 7c
      // 4d: aload 10
      // 4f: lload 2
      // 50: lconst_0
      // 51: lcmp
      // 52: iflt b5
      // 55: invokevirtual me/rerere/matrix/C__/C_1C_74.name ()Ljava/lang/String;
      // 58: iload 6
      // 5a: ifeq af
      // 5d: goto 64
      // 60: invokestatic me/rerere/matrix/C__/C_1C_74.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 63: athrow
      // 64: aload 1
      // 65: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 68: ifeq 79
      // 6b: goto 72
      // 6e: invokestatic me/rerere/matrix/C__/C_1C_74.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 71: athrow
      // 72: aload 10
      // 74: areturn
      // 75: invokestatic me/rerere/matrix/C__/C_1C_74.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 78: athrow
      // 79: iinc 9 1
      // 7c: iload 6
      // 7e: ifne 34
      // 81: lload 4
      // 83: aload 1
      // 84: bipush 2
      // 85: anewarray 196
      // 88: dup_x1
      // 89: swap
      // 8a: bipush 1
      // 8b: swap
      // 8c: aastore
      // 8d: dup_x2
      // 8e: dup_x2
      // 8f: pop
      // 90: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 93: bipush 0
      // 94: swap
      // 95: aastore
      // 96: invokestatic me/rerere/matrix/C__/C_1C_74.m_6_R1 ([Ljava/lang/Object;)Ljava/lang/String;
      // 99: invokestatic me/rerere/matrix/Matrix.h (Ljava/lang/String;)V
      // 9c: lload 2
      // 9d: lconst_0
      // 9e: lcmp
      // 9f: iflt b2
      // a2: sipush 14109
      // a5: ldc2_w 5275698383570187010
      // a8: lload 2
      // a9: lxor
      // aa: invokedynamic p (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_1C_74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: invokestatic me/rerere/matrix/Matrix.h (Ljava/lang/String;)V
      // b2: getstatic me/rerere/matrix/C__/C_1C_74.threshold Lme/rerere/matrix/C__/C_1C_74;
      // b5: areturn
      // try (39 -> 53): 54 me/rerere/matrix/_/ls
      // try (45 -> 59): 60 me/rerere/matrix/_/ls
      // try (56 -> 64): 64 me/rerere/matrix/_/ls
   }

   public static void m_6_670(int var0) {
      fd_2_203 = var0;
   }

   public static int m_6_671() {
      return fd_2_203;
   }

   public static int m_2_672() {
      int var0 = m_6_671();

      try {
         return var0 == 0 ? 85 : 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21794;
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
            throw new RuntimeException("me/rerere/matrix/_/1C", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/1C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
