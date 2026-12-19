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
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class C_48_187 {
   private static boolean fd_6_642;
   private static final long a = aq.a(-7298468129296744190L, 442114970907987193L, MethodHandles.lookup().lookupClass()).a(214694782179168L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   @NotNull
   public static final C_6C_256 m_6_R0(@NotNull Function1 var0) {
      C_6C_256 var1 = new C_6C_256();
      C_6C_256 var2 = var1;
      var0.invoke(var2);
      return var1;
   }

   public static final void m_6_1653(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = (var1 ^ 91209625340971L) >>> 8;
      int var5 = (int)((var1 ^ 91209625340971L) << 56 >>> 56);
      boolean var7 = false;
      C_4U_209 var8 = new C_4U_209();
      C_4U_209 var9 = var8;
      C_4U_209 var10 = var9;
      boolean var11 = false;
      String[] var12 = new String[]{
         a(28311, 6721684612666726792L ^ var1),
         a(17935, 5041656450482974993L ^ var1),
         a(15351, 2106374464666488043L ^ var1),
         a(15351, 2106374464666488043L ^ var1)
      };
      var10.m_6_1810(var3, (byte)var5, var12);
      var10.m_6_1813(() -> {
         long var0x = a ^ 128325046217814L;
         return a(29288, 5279451688577081892L ^ var0x);
      });
      var10.m_6_1800((char)((int)e), var0x -> {
         var0x.m_6_2085(() -> {
            Material var0xx = Material.AIR;
            boolean var1x = false;
            ItemStack var2 = C_0i_46.m_6_422(new ItemStack(var0xx));
            boolean var4 = false;
            return var2;
         });
         return Unit.INSTANCE;
      });
   }

   @NotNull
   public static final C_4U_209 m_6_R1(@NotNull Function1 var0) {
      boolean var1 = false;
      C_4U_209 var2 = new C_4U_209();
      C_4U_209 var3 = var2;
      var0.invoke(var3);
      return var2;
   }

   public static void m_6_1655(boolean var0) {
      fd_6_642 = var0;
   }

   public static boolean m_6_R2() {
      return fd_6_642;
   }

   public static boolean m_2_1656() {
      boolean var0 = m_6_R2();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_6_1655(true);
      long var5 = a ^ 81986516360752L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "ÞØ,w\fI¼¼ÙÐÎ\u0084ÑZáno\u0016.Ö>MÝz\u0018\u0012rF\\0l\u0092iäÂ¢~Ü\u0007\u0014Ù\u0088\u0098ÖpK}G³";
      int var13 = "ÞØ,w\fI¼¼ÙÐÎ\u0084ÑZáno\u0016.Ö>MÝz\u0018\u0012rF\\0l\u0092iäÂ¢~Ü\u0007\u0014Ù\u0088\u0098ÖpK}G³".length();
      char var10 = 24;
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
                     c = new String[4];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 8056468025112699584L;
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

                  var11 = "6\u000b¬?ÂéåÊ\u001doü&\nâQä 8\u0093\u008a\u0017Ýð\u0092±(¢þD0MB\u001c³\u00841fA\u0082Ðà+\u0097\u0011\u000f?/yÊ";
                  var13 = "6\u000b¬?ÂéåÊ\u001doü&\nâQä 8\u0093\u008a\u0017Ýð\u0092±(¢þD0MB\u001c³\u00841fA\u0082Ðà+\u0097\u0011\u000f?/yÊ".length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2872;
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
            throw new RuntimeException("me/rerere/matrix/_/48", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/48" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
