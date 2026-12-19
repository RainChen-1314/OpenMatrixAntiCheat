package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class tj {
   private static Matrix[] fd_6_1703;
   private static final long a = aq.a(3480222417083197262L, -3261902793320931004L, MethodHandles.lookup().lookupClass()).a(146094557899736L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[4];
   private static final String[] g = new String[4];

   public final void m_6_R0(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/_/tj.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 38993789217251
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1e: istore 6
      // 20: getstatic me/rerere/matrix/_/hi.fd_6u_1380 Z
      // 23: iload 6
      // 25: ifeq 41
      // 28: ifne 45
      // 2b: goto 32
      // 2e: invokestatic me/rerere/matrix/_/tj.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 31: athrow
      // 32: aload 0
      // 33: bipush 0
      // 34: anewarray 4
      // 37: invokevirtual me/rerere/matrix/_/tj.m_6_R1 ([Ljava/lang/Object;)Z
      // 3a: goto 41
      // 3d: invokestatic me/rerere/matrix/_/tj.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 40: athrow
      // 41: ifne 45
      // 44: return
      // 45: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/rerere/matrix/_/tj.m_2_3560 ()V, ()V ]
      // 4a: astore 7
      // 4c: nop
      // 4d: getstatic me/rerere/matrix/misc/compatibility/FoliaSupport.INSTANCE Lme/rerere/matrix/misc/compatibility/FoliaSupport;
      // 50: new me/rerere/matrix/C__/C_6u_301
      // 53: dup
      // 54: aload 7
      // 56: invokespecial me/rerere/matrix/C__/C_6u_301.<init> (Ljava/lang/Object;)V
      // 59: checkcast me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0
      // 5c: invokevirtual me/rerere/matrix/misc/compatibility/FoliaSupport.runTaskAsync (Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0;)V
      // 5f: goto 79
      // 62: astore 8
      // 64: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 67: lload 4
      // 69: sipush 24625
      // 6c: ldc2_w 7264257180440552340
      // 6f: lload 2
      // 70: lxor
      // 71: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/tj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: invokevirtual me/rerere/matrix/_/vx.m_6_3680 (JLjava/lang/String;)V
      // 79: return
      // try (23 -> 31): 32 java/lang/Exception
      // try (20 -> 24): 25 java/lang/Exception
      // try (38 -> 46): 47 java/lang/Exception
   }

   public final boolean m_6_R1(Object[] var1) {
      return rh.m_6_R1(new Object[0]);
   }

   public final void h(boolean var1) {
      rh.m_6_R0(new Object[]{var1});
   }

   @NotNull
   public final String m_2_3567(Object[] var1) {
      return rh.m_6_R2(new Object[0]);
   }

   public static void m_6_3568(Matrix[] var0) {
      fd_6_1703 = var0;
   }

   public static Matrix[] m_6_3569() {
      return fd_6_1703;
   }

   static {
      a();
      m_6_3568(null);
      long var5 = a ^ 23348352081073L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[8];
      int var12 = 0;
      String var11 = "¯\u0002ð\u0017û\u0094ì¥âZS ¨ßañ¶@\u0005;\u007f\u001c\u0084Í\\\u0006\u009dèÁÏÄ\u0013 \u00053YÜ\u009a\u001e$\u001fÊÙ<®ôa\u0018-\u0089\r¦\u0092\u0086½É~\\AÇ¿-äN\u00020TÌàYâ\u001e)--Z¬ss2ÄÄ¬¶\u008cØ\u0097V\u008e¨l\rÙ\u0081Ñ×\u001fÜpÃ$¿µZ?k-T\u001cÏHOÜ'(=èo2g@çQØQËÈ\u0090ybl\u0017O\u008d%²4Ãå3Þ\u0091ÃoÐÉ5©±$ÈÿÓTäXK®\u0095¯W7\u008ay; \\\u0011Õi,ÑåªÓ»ÌÜS\u0092m\u0091\u001a|\u00856éÀkE#½\u009aì©Â6P\u0013\u009fÛWÝ½4;\u008e¿u\r\u0098\u008fø\u000båâ\u0007MîJÁWSHQZí`£ò§N~D\u0001\u0014ÖtÈÀ¥¼ø1(:JúØ\u0012Nª\u0087|c\u0090\u000eÖ¾ÙOÿx»¬\u0092ðáµ\u0007\u0002,*t\u00139ÒL³\u008fc\u001cÍ¶\u0090";
      int var13 = "¯\u0002ð\u0017û\u0094ì¥âZS ¨ßañ¶@\u0005;\u007f\u001c\u0084Í\\\u0006\u009dèÁÏÄ\u0013 \u00053YÜ\u009a\u001e$\u001fÊÙ<®ôa\u0018-\u0089\r¦\u0092\u0086½É~\\AÇ¿-äN\u00020TÌàYâ\u001e)--Z¬ss2ÄÄ¬¶\u008cØ\u0097V\u008e¨l\rÙ\u0081Ñ×\u001fÜpÃ$¿µZ?k-T\u001cÏHOÜ'(=èo2g@çQØQËÈ\u0090ybl\u0017O\u008d%²4Ãå3Þ\u0091ÃoÐÉ5©±$ÈÿÓTäXK®\u0095¯W7\u008ay; \\\u0011Õi,ÑåªÓ»ÌÜS\u0092m\u0091\u001a|\u00856éÀkE#½\u009aì©Â6P\u0013\u009fÛWÝ½4;\u008e¿u\r\u0098\u008fø\u000båâ\u0007MîJÁWSHQZí`£ò§N~D\u0001\u0014ÖtÈÀ¥¼ø1(:JúØ\u0012Nª\u0087|c\u0090\u000eÖ¾ÙOÿx»¬\u0092ðáµ\u0007\u0002,*t\u00139ÒL³\u008fc\u001cÍ¶\u0090"
         .length();
      char var10 = ' ';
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
                     c = new String[8];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7717120321950464095L;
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

                  var11 = "r-£1\\qz/=ë\u0092tÛi\u008aË\u0091¢\u000e(pý¸\u0004§Ôú\u008e\u0082&Ûª+Z\u009eÍü\u0013ÀF\u0081\t³ÆeÀó>õá\u008eûµ¿\u0007\u0016OóîÎÒPSí\u0000º\u0091m,j\u001byä¹y\u009bm\u009b×E2]\u0094Låù»\u0086X©½ýp6\u0082*ÊÉ¸[\u000fÆ\u0089É>ì%\u000f²A\u001eù\u001cm\u008c],(´\u008b'Ô»B\u001f\u0019{å:ÕB!/.Þ§\u001fìÔ|Û#.é(|ó&%®\fÚG\u0011mî2ð\u0011ËÅöéø\u001dMá\u0005òf\b¨'fM=\\";
                  var13 = "r-£1\\qz/=ë\u0092tÛi\u008aË\u0091¢\u000e(pý¸\u0004§Ôú\u008e\u0082&Ûª+Z\u009eÍü\u0013ÀF\u0081\t³ÆeÀó>õá\u008eûµ¿\u0007\u0016OóîÎÒPSí\u0000º\u0091m,j\u001byä¹y\u009bm\u009b×E2]\u0094Låù»\u0086X©½ýp6\u0082*ÊÉ¸[\u000fÆ\u0089É>ì%\u000f²A\u001eù\u001cm\u008c],(´\u008b'Ô»B\u001f\u0019{å:ÕB!/.Þ§\u001fìÔ|Û#.é(|ó&%®\fÚG\u0011mî2ð\u0011ËÅöéø\u001dMá\u0005òf\b¨'fM=\\"
                     .length();
                  var10 = 'X';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28669;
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
            throw new RuntimeException("me/rerere/matrix/_/tj", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/tj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;
      byte var10000;
      switch ((int)(var0 >>> 42 & 63L)) {
         case 0:
            var10000 = 43;
            break;
         case 1:
            var10000 = 3;
            break;
         case 2:
            var10000 = 33;
            break;
         case 3:
            var10000 = 15;
            break;
         case 4:
            var10000 = 0;
            break;
         case 5:
            var10000 = 21;
            break;
         case 6:
            var10000 = 10;
            break;
         case 7:
            var10000 = 59;
            break;
         case 8:
            var10000 = 56;
            break;
         case 9:
            var10000 = 12;
            break;
         case 10:
            var10000 = 16;
            break;
         case 11:
            var10000 = 31;
            break;
         case 12:
            var10000 = 27;
            break;
         case 13:
            var10000 = 25;
            break;
         case 14:
            var10000 = 46;
            break;
         case 15:
            var10000 = 36;
            break;
         case 16:
            var10000 = 35;
            break;
         case 17:
            var10000 = 58;
            break;
         case 18:
            var10000 = 22;
            break;
         case 19:
            var10000 = 60;
            break;
         case 20:
            var10000 = 62;
            break;
         case 21:
            var10000 = 55;
            break;
         case 22:
            var10000 = 28;
            break;
         case 23:
            var10000 = 32;
            break;
         case 24:
            var10000 = 34;
            break;
         case 25:
            var10000 = 29;
            break;
         case 26:
            var10000 = 40;
            break;
         case 27:
            var10000 = 38;
            break;
         case 28:
            var10000 = 23;
            break;
         case 29:
            var10000 = 61;
            break;
         case 30:
            var10000 = 9;
            break;
         case 31:
            var10000 = 63;
            break;
         case 32:
            var10000 = 8;
            break;
         case 33:
            var10000 = 48;
            break;
         case 34:
            var10000 = 20;
            break;
         case 35:
            var10000 = 39;
            break;
         case 36:
            var10000 = 57;
            break;
         case 37:
            var10000 = 44;
            break;
         case 38:
            var10000 = 5;
            break;
         case 39:
            var10000 = 13;
            break;
         case 40:
            var10000 = 53;
            break;
         case 41:
            var10000 = 42;
            break;
         case 42:
            var10000 = 49;
            break;
         case 43:
            var10000 = 2;
            break;
         case 44:
            var10000 = 6;
            break;
         case 45:
            var10000 = 18;
            break;
         case 46:
            var10000 = 30;
            break;
         case 47:
            var10000 = 52;
            break;
         case 48:
            var10000 = 24;
            break;
         case 49:
            var10000 = 11;
            break;
         case 50:
            var10000 = 54;
            break;
         case 51:
            var10000 = 17;
            break;
         case 52:
            var10000 = 47;
            break;
         case 53:
            var10000 = 1;
            break;
         case 54:
            var10000 = 7;
            break;
         case 55:
            var10000 = 19;
            break;
         case 56:
            var10000 = 37;
            break;
         case 57:
            var10000 = 45;
            break;
         case 58:
            var10000 = 41;
            break;
         case 59:
            var10000 = 26;
            break;
         case 60:
            var10000 = 4;
            break;
         case 61:
            var10000 = 50;
            break;
         case 62:
            var10000 = 51;
            break;
         default:
            var10000 = 14;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "tWG_kJ|@\f\u0003cYm@\u0000U g7H\r";
      f[1] = "\u0002kX3h\u001awKS<yU\u0016EX7}\u000fb";
      f[2] = "d\u00140Rv)o\u001b!\u001d\u0017'd\u0010%G";
      f[3] = "GFl\rN\u0012G\u0014}w\t)\u0011\u0016g\u0010ASZ@{M3\u0010S\u0019z\u0010BIT\u0012|w";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = var13;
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
            var12 = b(182252610208111L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = g[var4];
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
            f[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(182252610208111L, 0L);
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
                  f[var4] = var19;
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
            var23 = b(182252610208111L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 'a' && var8 != 242 && var8 != 194) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/tj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
