package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.al;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;

public class C_0C_13 extends C_0n_51 {
   private static boolean fd_9_51;
   private static final long a = aq.a(2452447137652948629L, -2441371460601240737L, MethodHandles.lookup().lookupClass()).a(250748380520966L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public C_0C_13() {
      long var1 = a ^ 42149309879146L;
      long var3 = var1 ^ 9728924115765L;
      super(
         a(9139, 4691945517897043567L ^ var1),
         "",
         al.m_7_2479(a(31910, 1033898895989674360L ^ var1), var3),
         a(6440, 2670734302118573303L ^ var1)
      );
   }

   public List m_6_200(Object[] var1) {
      return null;
   }

   public void m_6_202(@NotNull CommandSender var1, String[] var2) {
      long var3 = a ^ 13724549130744L;
      long var5 = var3 ^ 98725054339667L;
      long var7 = var3 ^ 80120934340265L;
      Matrix.m_x_R0().m_7_43(new Object[]{var5});
      var1.sendMessage(m_4_201(new Object[]{al.name, var7}));
   }

   public static void m_2_203(boolean var0) {
      fd_9_51 = var0;
   }

   public static boolean m_2_204() {
      return fd_9_51;
   }

   public static boolean m_0_205() {
      boolean var0 = m_2_204();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 90857963318192L;
      m_2_203(false);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u0002/¼\u009b¡\u0014ö±ÒÉ$÷ä\\Ê\u0006n\u0000®Óç\u000bÂ\u001dd ³\u009d<jóu vTBOéÒeÚ\u0006ÿ\u001aA-A\u0005ä\u009b.\u008ep\u009c'î\n¬'Mz\u008czá\u0093";
      int var8 = "\u0002/¼\u009b¡\u0014ö±ÒÉ$÷ä\\Ê\u0006n\u0000®Óç\u000bÂ\u001dd ³\u009d<jóu vTBOéÒeÚ\u0006ÿ\u001aA-A\u0005ä\u009b.\u008ep\u009c'î\n¬'Mz\u008czá\u0093"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "Á\u0089±µÏwxß´æ7ÄFÍCA\u0018RùW,vF\u008cÿ±Þ¿rz\u001c:jëá\f\u0002(\u0081oâ";
                  var8 = "Á\u0089±µÏwxß´æ7ÄFÍCA\u0018RùW,vF\u008cÿ±Þ¿rz\u001c:jëá\f\u0002(\u0081oâ".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32052;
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
            throw new RuntimeException("me/rerere/matrix/_/0C", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
