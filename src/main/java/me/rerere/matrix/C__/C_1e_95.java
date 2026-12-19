package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.sb;

public class C_1e_95 {
   private static int[] fd_6_283;
   private static final long a = aq.a(8485008987379866842L, 292960728738184106L, MethodHandles.lookup().lookupClass()).a(23990287301322L);
   private static final String b;

   public static void m_6_R0(Object[] var0) {
      Collection var3 = (Collection)var0[0];
      long var1 = (Long)var0[1];
      Object var4 = var0[2];
      var1 = a ^ var1;
      long var5 = var1 ^ 80147830744235L;
      int var7 = sb.m_2_3534();

      label36: {
         Collection var13;
         label40: {
            label34: {
               try {
                  var10000 = var3 instanceof List;
                  if (var7 == 0) {
                     break label34;
                  }

                  if (var10000) {
                     break label36;
                  }
               } catch (UnsupportedOperationException var11) {
                  throw a(var11);
               }

               try {
                  var13 = var3;
                  if (var7 == 0) {
                     break label40;
                  }

                  var10000 = var3 instanceof Deque;
               } catch (UnsupportedOperationException var10) {
                  throw a(var10);
               }
            }

            if (!var10000) {
               throw new UnsupportedOperationException(m_6_R1(new Object[]{var3.getClass().getName(), var5}));
            }

            var13 = var3;
         }

         Deque var9 = (Deque)var13;
         var9.addLast(var4);
         return;
      }

      List var8 = (List)var3;
      var8.add(var4);
   }

   public static Object m_6_R2(Object[] var0) {
      Collection var3 = (Collection)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      int var4 = sb.m_2_3534();

      label36: {
         Collection var12;
         label40: {
            label34: {
               try {
                  var10000 = var3 instanceof List;
                  if (var4 == 0) {
                     break label34;
                  }

                  if (var10000) {
                     break label36;
                  }
               } catch (UnsupportedOperationException var8) {
                  throw a(var8);
               }

               try {
                  var12 = var3;
                  if (var4 == 0) {
                     break label40;
                  }

                  var10000 = var3 instanceof Deque;
               } catch (UnsupportedOperationException var7) {
                  throw a(var7);
               }
            }

            if (var10000) {
               Deque var11 = (Deque)var3;
               return var11.removeFirst();
            }

            var12 = var3;
         }

         Iterator var10 = var12.iterator();
         Object var6 = var10.next();
         var10.remove();
         return var6;
      }

      List var5 = (List)var3;
      return var5.remove(0);
   }

   public static void m_6_846(int[] var0) {
      fd_6_283 = var0;
   }

   public static int[] m_6_847() {
      return fd_6_283;
   }

   static {
      long var0 = a ^ 82587819653496L;
      m_6_846(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(
         "ö @½K§þ:\u0011ù\u0095V\u009eU!×U\t\u0014Z\rqOàß\u0086\u001fyÒ\u0087\rÕ\u009cvÑ×XãçÖw\u0017£M\u0080ýÏ\u0097\\É_°ýpôAçèÖÖô\u0011x\u009f"
            .getBytes("ISO-8859-1")
      );
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static UnsupportedOperationException a(UnsupportedOperationException var0) {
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
}
