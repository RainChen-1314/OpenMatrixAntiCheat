package me.rerere.matrix._;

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

public class zt {
   private static String fd_6_1826;
   private static final long a = aq.a(6865319738046080081L, 4785246512430904540L, MethodHandles.lookup().lookupClass()).a(256842028410893L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public static String h(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/zt.a J
      // 03: ldc2_w 64848392374753
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 3
      // 0c: aload 0
      // 0d: iload 3
      // 0e: ifne 5d
      // 11: sipush 16210
      // 14: ldc2_w 5677888961219705166
      // 17: lload 1
      // 18: lxor
      // 19: invokedynamic i (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/zt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 21: ifeq 59
      // 24: goto 2b
      // 27: invokestatic me/rerere/matrix/_/zt.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2a: athrow
      // 2b: aload 0
      // 2c: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 2f: astore 4
      // 31: aload 4
      // 33: iload 3
      // 34: ifne 58
      // 37: ifnull 48
      // 3a: goto 41
      // 3d: invokestatic me/rerere/matrix/_/zt.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 40: athrow
      // 41: aload 4
      // 43: areturn
      // 44: invokestatic me/rerere/matrix/_/zt.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 47: athrow
      // 48: sipush 29940
      // 4b: ldc2_w 6086312909931672297
      // 4e: lload 1
      // 4f: lxor
      // 50: invokedynamic i (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/zt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 58: areturn
      // 59: aload 0
      // 5a: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 5d: areturn
      // try (6 -> 16): 17 me/rerere/matrix/_/ls
      // try (22 -> 26): 27 me/rerere/matrix/_/ls
      // try (25 -> 31): 31 me/rerere/matrix/_/ls
   }

   public static void m_6_3872(String var0) {
      fd_6_1826 = var0;
   }

   public static String m_6_3873() {
      return fd_6_1826;
   }

   static {
      long var0 = a ^ 105426752055773L;
      m_6_3872("mnYRMc");
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "\u001fôo\u0011y\u008a®ö\u0096,\u0018Úì\u0083Û\u009dÁ<ýùË¼\u007f1¨7^¸\u0083\u0085ö\u0013\u0018«\u0007mù¾¢Ûéµ6òd\u0097cN\u001d*âB$u\u009c\u008dÑ";
      int var8 = "\u001fôo\u0011y\u008a®ö\u0096,\u0018Úì\u0083Û\u009dÁ<ýùË¼\u007f1¨7^¸\u0083\u0085ö\u0013\u0018«\u0007mù¾¢Ûéµ6òd\u0097cN\u001d*âB$u\u009c\u008dÑ"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6690;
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
            throw new RuntimeException("me/rerere/matrix/_/zt", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/zt" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
