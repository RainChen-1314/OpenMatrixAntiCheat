package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.text.Charsets;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class sl {
   @NotNull
   private static List fd_6_1689;
   private static boolean fd_0_1690;
   @NotNull
   public static final sl threshold;
   private static String fd_2_1691;
   private static final long a = aq.a(5591029744975905456L, 7107935361725796029L, MethodHandles.lookup().lookupClass()).a(46024949449300L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[29];
   private static final String[] i = new String[29];

   static {
      a();
      long var11 = a ^ 127340201662046L;
      m_6_3539("T7YGlc");
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[4];
      int var18 = 0;
      String var17 = "L\u0010 \u0088\\^ûU\u0002Tn|¤³\u009d4\u0018°ý´Û(\u0096ï\u007f\u000bVºXÿ\u00979\u008a)\tõç\u001b²Ïâ";
      int var19 = "L\u0010 \u0088\\^ûU\u0002Tn|¤³\u009d4\u0018°ý´Û(\u0096ï\u007f\u000bVºXÿ\u00979\u008a)\tõç\u001b²Ïâ".length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[4];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "ÔÁ\u0099\u0086e\u0001\fHí,°£ûËL\u000e";
                     int var5 = "ÔÁ\u0099\u0086e\u0001\fHí,°£ûËL\u000e".length();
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[2];
                     threshold = new sl();
                     fd_6_1689 = CollectionsKt.emptyList();
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = " &Õç!)ã\u0084®\u009e1\u007fîåÊ\u0099 .\u0099ve¡\\q¸ wq\u0010)\u009fÿÁ®Ð\u0080Fiç\u009f\u000f(Òk\u000e°\u0094©\u0085";
                  var19 = " &Õç!)ã\u0084®\u009e1\u007fîåÊ\u0099 .\u0099ve¡\\q¸ wq\u0010)\u009fÿÁ®Ð\u0080Fiç\u009f\u000f(Òk\u000e°\u0094©\u0085".length();
                  var16 = 16;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   public final boolean m_6_R0(Object[] var1) {
      return fd_0_1690;
   }

   @NotNull
   public final String m_6_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 2546576362122L;
      String var10000 = c(fd_6_1689, ",", null, null, 0, null, null, b(397, 4165820028650862353L ^ var2), null, -7196643379603326796L, var2);
      Object[] var10004 = new Object[]{null, null, fd_0_1690};
      var10004[1] = var4;
      var10004[0] = var10000;
      return c(var10004, -7195899156391431658L, var2);
   }

   public final boolean m_2_R1(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/_/sl.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 15: istore 4
      // 17: getstatic me/rerere/matrix/_/sl.fd_6_1689 Ljava/util/List;
      // 1a: ldc2_w 6610385164143197588
      // 1d: lload 2
      // 1e: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=me/rerere/matrix/_/sl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: iload 4
      // 25: ifeq 62
      // 28: ifne 61
      // 2b: goto 32
      // 2e: invokestatic me/rerere/matrix/_/sl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 31: athrow
      // 32: getstatic me/rerere/matrix/_/sl.fd_6_1689 Ljava/util/List;
      // 35: sipush 25235
      // 38: ldc2_w 355606616121140588
      // 3b: lload 2
      // 3c: lxor
      // 3d: invokedynamic r (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/sl.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ldc2_w 6611033855941491544
      // 45: lload 2
      // 46: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=me/rerere/matrix/_/sl.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: iload 4
      // 4d: ifeq 62
      // 50: goto 57
      // 53: invokestatic me/rerere/matrix/_/sl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 56: athrow
      // 57: ifeq 65
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/_/sl.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: bipush 1
      // 62: goto 66
      // 65: bipush 0
      // 66: ireturn
      // try (14 -> 21): 22 me/rerere/matrix/_/ls
      // try (20 -> 35): 36 me/rerere/matrix/_/ls
      // try (24 -> 39): 40 me/rerere/matrix/_/ls
   }

   public final void h(@NotNull List var1) {
      long var2 = a ^ 44397875067000L;
      Iterable var5 = var1;
      boolean var6 = false;
      Iterable var7 = var5;
      int var10000 = sb.m_6_3533();
      var var8 = new ArrayList(c(var5, b(1829, 6950241594629300599L ^ var2), -8291219194032825503L, var2));
      int var4 = var10000;
      boolean var9 = false;
      Iterator var10 = c(var7, -8291424650054423046L, var2);

      while (true) {
         if (c(var10, -8291335306432393836L, var2)) {
            Object var11 = c(var10, -8292034708562994150L, var2);
            String var12 = (String)var11;
            ArrayList var15 = var8;
            boolean var13 = false;
            byte[] var16 = c(var12, Charsets.UTF_8, -8291486902617254761L, var2);
            c(var16, a(23546, 8306208774747949911L ^ var2), -8292096772505263522L, var2);
            byte[] var14 = var16;
            c(var15, new String(var14, Charsets.UTF_8), -8291900831248646201L, var2);
            if (var4 != 0) {
               break;
            }

            if (var4 == 0) {
               continue;
            }
         }

         fd_6_1689 = var8;
         break;
      }
   }

   public final void h(boolean var1) {
      fd_0_1690 = var1;
   }

   public static void m_6_3539(String var0) {
      fd_2_1691 = var0;
   }

   public static String m_2_3540() {
      return fd_2_1691;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23620;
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
            throw new RuntimeException("me/rerere/matrix/_/sl", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/sl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10937;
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
            throw new RuntimeException("me/rerere/matrix/_/sl", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/sl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;
      byte var10000;
      switch ((int)(var0 >>> 42 & 63L)) {
         case 0:
            var10000 = 59;
            break;
         case 1:
            var10000 = 28;
            break;
         case 2:
            var10000 = 62;
            break;
         case 3:
            var10000 = 51;
            break;
         case 4:
            var10000 = 21;
            break;
         case 5:
            var10000 = 14;
            break;
         case 6:
            var10000 = 6;
            break;
         case 7:
            var10000 = 61;
            break;
         case 8:
            var10000 = 27;
            break;
         case 9:
            var10000 = 26;
            break;
         case 10:
            var10000 = 44;
            break;
         case 11:
            var10000 = 36;
            break;
         case 12:
            var10000 = 41;
            break;
         case 13:
            var10000 = 32;
            break;
         case 14:
            var10000 = 30;
            break;
         case 15:
            var10000 = 11;
            break;
         case 16:
            var10000 = 43;
            break;
         case 17:
            var10000 = 52;
            break;
         case 18:
            var10000 = 20;
            break;
         case 19:
            var10000 = 35;
            break;
         case 20:
            var10000 = 63;
            break;
         case 21:
            var10000 = 48;
            break;
         case 22:
            var10000 = 39;
            break;
         case 23:
            var10000 = 1;
            break;
         case 24:
            var10000 = 58;
            break;
         case 25:
            var10000 = 55;
            break;
         case 26:
            var10000 = 17;
            break;
         case 27:
            var10000 = 49;
            break;
         case 28:
            var10000 = 9;
            break;
         case 29:
            var10000 = 38;
            break;
         case 30:
            var10000 = 57;
            break;
         case 31:
            var10000 = 23;
            break;
         case 32:
            var10000 = 53;
            break;
         case 33:
            var10000 = 60;
            break;
         case 34:
            var10000 = 18;
            break;
         case 35:
            var10000 = 34;
            break;
         case 36:
            var10000 = 12;
            break;
         case 37:
            var10000 = 0;
            break;
         case 38:
            var10000 = 25;
            break;
         case 39:
            var10000 = 47;
            break;
         case 40:
            var10000 = 22;
            break;
         case 41:
            var10000 = 46;
            break;
         case 42:
            var10000 = 54;
            break;
         case 43:
            var10000 = 10;
            break;
         case 44:
            var10000 = 2;
            break;
         case 45:
            var10000 = 4;
            break;
         case 46:
            var10000 = 8;
            break;
         case 47:
            var10000 = 50;
            break;
         case 48:
            var10000 = 42;
            break;
         case 49:
            var10000 = 56;
            break;
         case 50:
            var10000 = 37;
            break;
         case 51:
            var10000 = 24;
            break;
         case 52:
            var10000 = 5;
            break;
         case 53:
            var10000 = 13;
            break;
         case 54:
            var10000 = 31;
            break;
         case 55:
            var10000 = 40;
            break;
         case 56:
            var10000 = 16;
            break;
         case 57:
            var10000 = 15;
            break;
         case 58:
            var10000 = 3;
            break;
         case 59:
            var10000 = 19;
            break;
         case 60:
            var10000 = 33;
            break;
         case 61:
            var10000 = 45;
            break;
         case 62:
            var10000 = 7;
            break;
         default:
            var10000 = 29;
      }

      var6 = var10000;
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "\u001d\r\rlL\u0010\u0003\u0005\u0017#.\f\u0004\u0018";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = "gD<(#glK-gBig@)=";
      h[3] = "1:o\u0019$\u00109-$E,\u0003(-(\u0013o=r,-";
      h[4] = "ehB\u0018-\u0018\u0010HI\u0017<WqFB\u001c8\r\u0005";
      h[5] = "F&\u0019l\u00115M)\b#l-^.\u0001j";
      h[6] = "wFO'6C\u007fQ\u0004{>PnQ\b-}ErJ\u00131#PhW\u0018{8^nO\b;}RuO\r00EsL\u000f&}ruO\r00EsL\u000f&\u0018EE|>\u0016<]vF\u0002!:^tP*!";
      h[7] = "KSP@(\u001f@\\A\u000fO\u0007D@GCj\u0016";
      h[8] = "<\u001aQd }7\u0015@+My7\tt`\u007fd3\u0015D`";
      h[9] = int.class;
      i[9] = "java/lang/Integer";
      h[10] = "*h@_5\u0012\"\u007f\u000b\u0003=\u00013\u007f\u0007U~\u0014/d\u001cI \u00015y\u0017\u0003;\u000f3a\u0007C~\n1`@K%\u000e$y\u0007B>\u0013iK\u001bC3\u0014.b\u0000\u001c";
      h[11] = "S:Jl \u0006M2P#G\u0007\\)]ya\u0001";
      h[12] = "oB\u0001B9bgUJ\u001e1qvUFHrdjN]T,qpSV\u001e7\u007fvKF^rsmKCU?dkHACrSmKCU?dkHAC\u0017d]xfD9bcECU/[v";
      h[13] = "Q\u007f#/\u0017COw9`zYWr0-M_Tp";
      h[14] = "5g=CvL6ieA0C-u.Vva7g9Q=V";
      h[15] = "\u00121";
      h[16] = "\u0001Y'LA\u0012\tNl\u0010I\u0001\u0018N`F\n\u0014\u0004U{ZT\u0001\u001eHp\u0010O\u000f\u0018P`P\n\n\u001aQ'WJ\u0014\tNg_HN%R}LM\u000e\u001fUjM";
      h[17] = void.class;
      i[17] = "java/lang/Void";
      h[18] = "Tn\f\u0017(h\u001bbBW\u00187\u0015l\u0006Od1\u0013\u0001CTbo\bs\f@)8i";
      h[19] = "I\u0007\u0019574\u0002ZYh\u000b7\u001f\u001b()w5\tg\u000bcf<J\fX2nhr\rZ)p2\u001d\u0017\u0006h7X";
      h[20] = "\u007f\u001f\u0004}&10\u000bO*G#)\u00168)7?@\u001f\u0000/!9{\u001d\u0002~G";
      h[21] = "O\u000e06%5\b\u001d1n\u001d7\u0014\u000e/Pz\u000e\u000f\u0015(jry\u001f\u0002'e`1\u000fotcmdCQ;o#$sR9aq6I\npp-UN\u001f$`~o\u0016V5<\u001dh\u0003\u0002%o'0J\u0013y\f#*\u0002\u000b8bqj\u001e\u0014I1m8\u001f\fsi$)Cov0z2\u0016U.komsQ6}y$\u001d\u0003vafUJ\f'opoI\u001057\u001dn\u0013\u0014$0q%NTy\f";
      h[22] = "\u00017{p#KGu8L!Zql|01!Nwo*:\u001aLu>L";
      h[23] = "\u001fWU(m\u0017H\u0007Zv\u0017\u0018H_\u0000x|\u000fN\\\u0002Nv\u0001B|\u001eYz\u001dFF\u0000i\u0017N@KU%)\u0001L\u0005\u0015\u0015)\f^_\u0015{{LB@d+h\u0002KJ\ny(\u001eT;";
      h[24] = "]\u000f+1tnY\bs>I*gRxn9w\u0005\u000f~5)\u0010\\\to=u|\u0017T/`I";
      h[25] = "wM\r2aH1\u000fN\u000eiE,\u000f\u001bodYJJ\u0011`aOpI\rr9\"8\r\u0019hx\u0019:\u000fH\u000e";
      h[26] = "[Pi'f$\u0014D\"p\u00070\tRo\u001e>5\nA~$=)\u0018\u0019\u0013";
      h[27] = "<Js\u0003\u0003n-]/\u001e;i6I~\u001f}e*bh\u0018_O&\\o\u0011@y7Cs\"Rf+I\u0015EXl5I/FD~m$.\u001c@ojHeA\u00002VO~F_ll[q\fU\u0002";
      h[28] = "GD}\u0004\\\u0017\u0006@o\u0006;\u001b\u001aI\u0004YX\u001c\u0015H>ZD\u000eM%v\u001eP\u0014\f\u001et\u001c\u0001r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = var13;
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(159202002947223L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            h[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(159202002947223L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  h[var4] = var19;
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(159202002947223L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 254 && var8 != 230 && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 253) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/sl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
