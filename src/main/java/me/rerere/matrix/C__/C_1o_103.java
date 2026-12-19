package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.a_;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import sun.misc.Unsafe;

public final class C_1o_103 {
   @NotNull
   public static final C_1o_103 fd_6_308;
   @NotNull
   private static final Lazy fd_2_309;
   private static final long a = aq.a(-683479016033979135L, -2671327433948256777L, MethodHandles.lookup().lookupClass()).a(227112089873599L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public final void m_6_R1(Object[] var1) {
      this.m_6_R0(new Object[0]).putAddress(0L, 0L);
   }

   @NotNull
   public final Object m_6_914(@NotNull Class var1) {
      return this.m_6_R0(new Object[0]).allocateInstance(var1);
   }

   public final void m_6_915(@NotNull Class var1, long var2) {
      var2 = a ^ var2;
      Unsafe var4 = this.m_6_R0(new Object[0]);
      Unsafe var5 = var4;
      boolean var6 = false;
      Field var7 = Class.class.getDeclaredField(a_.c(Class.class, a(10958, 5140844528869839413L ^ var2)));
      long var8 = var5.objectFieldOffset(var7);
      var5.putObject(var1, var8, var5.getObject(Object.class, var8));
   }

   static {
      long var0 = a ^ 114811724778178L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "¾\u000b(«\nbåÎ\u0089Ý4¢\u0013j\u008f.\u0018u]#ÀØºÍÈO£\r\u0087ÊÑ÷¼º¢Ö×A»×HX\"õä\u0001Ü¼¬Þ#é£yË´A\u001a\u0089ªhku\u001eà\ne¢oøàío¼\u0092\u000eUIù\u009e?9B=\u0017}g& c¢®ôT\u001c\u000bÖIîv\n¡\u009aø§:V÷ð·\u0091\u0099³` ;Ô<*o27¿\u0087³Ùì'\u0003ì";
      int var8 = "¾\u000b(«\nbåÎ\u0089Ý4¢\u0013j\u008f.\u0018u]#ÀØºÍÈO£\r\u0087ÊÑ÷¼º¢Ö×A»×HX\"õä\u0001Ü¼¬Þ#é£yË´A\u001a\u0089ªhku\u001eà\ne¢oøàío¼\u0092\u000eUIù\u009e?9B=\u0017}g& c¢®ôT\u001c\u000bÖIîv\n¡\u009aø§:V÷ð·\u0091\u0099³` ;Ô<*o27¿\u0087³Ùì'\u0003ì"
         .length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[3];
            fd_6_308 = new C_1o_103();
            fd_2_309 = LazyKt.lazy(() -> {
               long var0x = a ^ 102771054656977L;
               Field var3x = Unsafe.class.getDeclaredField(a(7965, 7245970832297185255L ^ var0x));
               Field var4x = var3x;
               boolean var5x = false;
               var4x.setAccessible(true);
               Object var2x = var3x.get(null);
               Intrinsics.checkNotNull(var2x, a(2146, 3880731744054433947L ^ var0x));
               return (Unsafe)var2x;
            });
            return;
         }

         var5 = var6.charAt(var4);
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9926;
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
            throw new RuntimeException("me/rerere/matrix/_/1o", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/1o" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
