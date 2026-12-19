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
import me.rerere.matrix.thirdparty.kotlin.NoWhenBranchMatchedException;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public abstract class C_6L_265 {
   @NotNull
   private final String fd_6_1019;
   private static String fd_2_1020;
   private static final long a = aq.a(2567287279698189134L, 7549150918352874624L, MethodHandles.lookup().lookupClass()).a(173185365262489L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   @NotNull
   public final String m_2_2131(Object[] var1) {
      return this.fd_6_1019;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 190972602023L;
      long var3 = var1 ^ 12190622671887L;
      return m_6_R0(new Object[]{this.fd_6_1019, var3});
   }

   @NotNull
   public final C_6n_294 m_6_R1(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/C__/C_6L_265.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: astore 5
      // 1a: aload 5
      // 1c: instanceof me/rerere/matrix/C__/C_6f_286
      // 1f: iload 4
      // 21: ifne 48
      // 24: ifeq 43
      // 27: goto 2e
      // 2a: invokestatic me/rerere/matrix/C__/C_6L_265.a (Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;)Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;
      // 2d: athrow
      // 2e: new me/rerere/matrix/C__/C_6s_299
      // 31: dup
      // 32: aload 0
      // 33: checkcast me/rerere/matrix/C__/C_6f_286
      // 36: invokespecial me/rerere/matrix/C__/C_6s_299.<init> (Lme/rerere/matrix/C__/C_6f_286;)V
      // 39: checkcast me/rerere/matrix/C__/C_6n_294
      // 3c: goto 68
      // 3f: invokestatic me/rerere/matrix/C__/C_6L_265.a (Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;)Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;
      // 42: athrow
      // 43: aload 5
      // 45: instanceof me/rerere/matrix/C__/C_67_251
      // 48: ifeq 60
      // 4b: new me/rerere/matrix/C__/C_6V_275
      // 4e: dup
      // 4f: aload 0
      // 50: checkcast me/rerere/matrix/C__/C_67_251
      // 53: invokespecial me/rerere/matrix/C__/C_6V_275.<init> (Lme/rerere/matrix/C__/C_67_251;)V
      // 56: checkcast me/rerere/matrix/C__/C_6n_294
      // 59: goto 68
      // 5c: invokestatic me/rerere/matrix/C__/C_6L_265.a (Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;)Lme/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException;
      // 5f: athrow
      // 60: new me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException
      // 63: dup
      // 64: invokespecial me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException.<init> ()V
      // 67: athrow
      // 68: areturn
      // try (16 -> 21): 22 me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException
      // try (20 -> 31): 31 me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException
      // try (35 -> 43): 43 me/rerere/matrix/thirdparty/kotlin/NoWhenBranchMatchedException
   }

   public static void m_6_2132(String var0) {
      fd_2_1020 = var0;
   }

   public static String m_6_2133() {
      return fd_2_1020;
   }

   static {
      m_6_2132(null);
      long var0 = a ^ 138095461936337L;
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
      String var6 = "©Ç¤>\u0010¥\u0095`Ü1aÍáû'O»&|³\u0010\u009cðI°\u0005p(Û]\u0016A\u0010\u007f/\u001fËöò`@\u0005T¼va\u0016ÏØ";
      int var8 = "©Ç¤>\u0010¥\u0095`Ü1aÍáû'O»&|³\u0010\u009cðI°\u0005p(Û]\u0016A\u0010\u007f/\u001fËöò`@\u0005T¼va\u0016ÏØ".length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3108;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/6L", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("me/rerere/matrix/_/6L" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
