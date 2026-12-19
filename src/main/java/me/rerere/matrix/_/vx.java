package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.kotlin.Result;
import me.rerere.matrix.thirdparty.kotlin.ResultKt;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.command.ConsoleCommandSender;

public final class vx {
   private static int[] fd_6_1736;
   private static final long a = aq.a(-7643301437351753097L, -7505935723304418561L, MethodHandles.lookup().lookupClass()).a(254367513849554L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public final Matrix h() {
      long var1 = a ^ 128846282356585L;

      try {
         Matrix var10000 = Matrix.m_6_R4(new Object[0]);
         if (var10000 != null) {
            return var10000;
         }
      } catch (ls var3) {
         throw a(var3);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a(2806, 787957411974570012L ^ var1));
      return null;
   }

   public final void m_4_3672(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      Matrix.m_8_R0(new Object[]{var2});
   }

   public final boolean m_2_R0(Object[] var1) {
      return Matrix.m_6_R7(new Object[0]);
   }

   public final void m_6_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      long var6 = var4 ^ 17948524283667L;
      vx var8 = this;

      Object var9;
      try {
         var9 = var8;
         boolean var10 = false;
         Thread.sleep(var2);
         var9 = Result.constructor_impl/* $VF was: constructor-impl */(Unit.INSTANCE);
      } catch (Throwable var12) {
         var9 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var12));
      }

      Object var14 = var9;
      if (Result.exceptionOrNull_impl/* $VF was: exceptionOrNull-impl */(var14) != null) {
         boolean var11 = false;
         Logger var10000 = Matrix.damage.h().getLogger();
         Object[] var10004 = new Object[]{null, var6};
         var10004[0] = var2;
         var10000.warning(m_6_R0(var10004));
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public final void m_6_3680(long var1, @Nullable String var3) {
      var1 = a ^ var1;
      int var4 = sb.m_6_3533();

      CharSequence var10000;
      label43: {
         try {
            var10000 = var3;
            if (var4 != 0) {
               break label43;
            }

            if (var3 == null) {
               return;
            }
         } catch (ls var10) {
            throw a(var10);
         }

         var10000 = var3;
      }

      label33: {
         if (StringsKt.contains$default(var10000, "§", false, 2, null)) {
            ConsoleCommandSender var13 = Bukkit.getConsoleSender();
            String var5 = a(23602, 8956238476880790542L ^ var1);
            Object[] var6 = new Object[]{var3};
            var6 = var6;

            try {
               String var10001 = String.format(var5, Arrays.copyOf(var6, var6.length));
               Intrinsics.checkNotNullExpressionValue(var10001, a(11109, 2750414190034236251L ^ var1));
               var13.sendMessage(var10001);
               if (var1 < 0L || var4 == 0) {
                  break label33;
               }
            } catch (ls var9) {
               throw a(var9);
            }
         }

         try {
            this.h().getLogger().info(var3);
         } catch (ls var8) {
            throw a(var8);
         }
      }

      try {
         ;
      } catch (ls var7) {
         throw a(var7);
      }
   }

   public final boolean m_6_R2(Object[] var1) {
      return Matrix.m_2_R0(new Object[0]);
   }

   public final void m_2_R1(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      Matrix.m_1_R1(new Object[]{var2});
   }

   public static void m_6_3681(int[] var0) {
      fd_6_1736 = var0;
   }

   public static int[] m_6_3682() {
      return fd_6_1736;
   }

   static {
      int[] var10000 = new int[5];
      long var0 = a ^ 132020208140206L;
      m_6_3681(var10000);
      Cipher var2;
      Cipher var13 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "bûuÁËò\n\u009c\u0086\u0000i\u0089¦Þ\u0085b /\u0083´¯b#`\t\nÕý\u009a\u0088Úûð\u001fVÒö×¶\u009cò\u0014\u008aM{ô\u0010o\u0004\u0018\u0083÷æc\u0081\u0099\u009ap\u0019ú«F\u008eÜ×\u0003µ\\){w&\u0091¼";
      int var8 = "bûuÁËò\n\u009c\u0086\u0000i\u0089¦Þ\u0085b /\u0083´¯b#`\t\nÕý\u009a\u0088Úûð\u001fVÒö×¶\u009cò\u0014\u008aM{ô\u0010o\u0004\u0018\u0083÷æc\u0081\u0099\u009ap\u0019ú«F\u008eÜ×\u0003µ\\){w&\u0091¼"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var20;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[5];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var20;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "Q²ü®6÷\u0019d\u0004F\u0001\u009b¸\u0005¤\u0082}~\\Ö\u0015\u0095Ç(A\u009a\"lóÒ¶;¾\u0000ü\u0010^&N\u0003(n[FáOÂ4Ðýö\bT\u001e\u0089r¤Nð\u0015Wáz´ý)¹\u0091\u0011QÔ\u0089\u0019\u0090q\u009d\u0091/À\u0018A";
                  var8 = "Q²ü®6÷\u0019d\u0004F\u0001\u009b¸\u0005¤\u0082}~\\Ö\u0015\u0095Ç(A\u009a\"lóÒ¶;¾\u0000ü\u0010^&N\u0003(n[FáOÂ4Ðýö\bT\u001e\u0089r¤Nð\u0015Wáz´ý)¹\u0091\u0011QÔ\u0089\u0019\u0090q\u009d\u0091/À\u0018A"
                     .length();
                  var5 = '(';
                  var12 = -1;
            }

            var14 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13304;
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
            throw new RuntimeException("me/rerere/matrix/_/vx", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/vx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
