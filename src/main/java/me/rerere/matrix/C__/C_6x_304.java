package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.TuplesKt;
import me.rerere.matrix.thirdparty.kotlin.collections.MapsKt;
import me.rerere.matrix.thirdparty.kotlin.sequences.SequencesKt;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class C_6x_304 {
   private static int[] fd_6_1134;
   private static final long a = aq.a(-7647116187724237560L, -2554482042098001778L, MethodHandles.lookup().lookupClass()).a(73324677317389L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public final void m_6_2416(long var1, @NotNull CommandSender var3, @NotNull String[] var4) {
      var1 = a ^ var1;
      long var5 = var1 ^ 140511435554982L;
      int var7 = sb.m_6_3533();
      if (var4.length <= 1) {
         Map var8 = Matrix.damage.h().m_h_R5().h();
         var3.sendMessage(a(25489, 8898898447784493211L ^ var1));
         String var11 = SequencesKt.joinToString$default(
            SequencesKt.filterNotNull(
               SequencesKt.map(
                  SequencesKt.filter(
                     SequencesKt.filter(
                        SequencesKt.map(MapsKt.asSequence(var8), var0 -> TuplesKt.to(Bukkit.getPlayer((UUID)var0.getKey()), var0.getValue())), var0 -> {
                           long var1x = a ^ 95003442337859L;
                           Player var3x = (Player)var0.component1();

                           try {
                              if (var3x != null) {
                                 return true;
                              }
                           } catch (ls var4x) {
                              throw a(var4x);
                           }

                           return false;
                        }
                     ),
                     var0 -> {
                        long var1x = a ^ 120521851936452L;
                        long var3x = var1x ^ 66674969910223L;
                        int var5x = sb.m_2_3534();
                        mk var6 = (mk)var0.component2();

                        try {
                           int var10000x = var6.m_h_R13().m_6_R1(new Object[]{var3x});
                           if (var5x == 0) {
                              return (boolean)var10000x;
                           }

                           if (var10000x > 0) {
                              return true;
                           }
                        } catch (ls var7x) {
                           throw a(var7x);
                        }

                        return false;
                     }
                  ),
                  var0 -> (Player)var0.component1()
               )
            ),
            " ",
            null,
            null,
            0,
            null,
            var0 -> var0.getName(),
            (int)e,
            null
         );
         String var12 = var11;
         boolean var13 = false;

         boolean var10000;
         label71: {
            label70: {
               try {
                  var10000 = StringsKt.isBlank(var12);
                  if (var7 != 0) {
                     break label71;
                  }

                  if (!var10000) {
                     break label70;
                  }
               } catch (ls var18) {
                  throw a(var18);
               }

               var10000 = false;
               break label71;
            }

            var10000 = true;
         }

         label62: {
            try {
               if (var10000) {
                  var22 = var11;
                  break label62;
               }
            } catch (ls var17) {
               throw a(var17);
            }

            var22 = null;
         }

         String var10 = var22;

         label54: {
            label53: {
               label77: {
                  label51: {
                     try {
                        var23 = var10;
                        if (var7 != 0) {
                           break label51;
                        }

                        if (var10 == null) {
                           break label77;
                        }
                     } catch (ls var16) {
                        throw a(var16);
                     }

                     var23 = var10;
                  }

                  String var21 = var23;
                  boolean var14 = false;
                  var11 = m_6_2421(new Object[]{var21, var5});

                  try {
                     var24 = var11;
                     if (var7 != 0) {
                        break label54;
                     }

                     if (var11 != null) {
                        break label53;
                     }
                  } catch (ls var15) {
                     throw a(var15);
                  }
               }

               var24 = a(3891, 9154375012741983288L ^ var1);
               break label54;
            }

            var24 = var11;
         }

         String var9 = var24;
         var3.sendMessage(var9);
         var3.sendMessage(a(22216, 6860851581071652288L ^ var1));
      }
   }

   public static void m_6_2423(int[] var0) {
      fd_6_1134 = var0;
   }

   public static int[] m_6_2424() {
      return fd_6_1134;
   }

   static {
      long var5 = a ^ 15948685955729L;
      m_6_2423(null);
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
      String var11 = "Í\u0019¯W·\u000f¸K\u009c¼eÕw\u000f\u0094ßX@±Õæ)]\u0095\u001e./¹\u0007\u0082\u001bMiQ+¡T\u008cR>\u000f\u0088\u0098p}Ö`\u001f÷à,w´ñ¾\r\t\u0093\u0003\u0092¨N(ME\u001f0¹\u0084Õ/Oü\u009dr·üÊ\u007fð\u0005òZrdHd±\u0088\u009e,\u008fDñ4ôÎ8-ÖÃë®§ô";
      int var13 = "Í\u0019¯W·\u000f¸K\u009c¼eÕw\u000f\u0094ßX@±Õæ)]\u0095\u001e./¹\u0007\u0082\u001bMiQ+¡T\u008cR>\u000f\u0088\u0098p}Ö`\u001f÷à,w´ñ¾\r\t\u0093\u0003\u0092¨N(ME\u001f0¹\u0084Õ/Oü\u009dr·üÊ\u007fð\u0005òZrdHd±\u0088\u009e,\u008fDñ4ôÎ8-ÖÃë®§ô"
         .length();
      char var10 = 16;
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
                     long var2 = -4766349628172355226L;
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

                  var11 = "Ç²\u0001ËDNÄ\u009f;\\Yj»C¤öIÝWä³\fþF\u0093\t¹ÖiÄ~ÜÃ¿NFÐ\u0005C\u001dlj\u008a^3Î¤þ\u0099\u008c\u0019Hù»l\u001bY\u0097¿\u001eèó\u000b+(]áb\u0089C¬±\u0004È¸!\u0010§ÇãS6´§È\u0096@ñÉ¦§\u001b´\u00ad'\u008aÏêç¢¨7Â|ò";
                  var13 = "Ç²\u0001ËDNÄ\u009f;\\Yj»C¤öIÝWä³\fþF\u0093\t¹ÖiÄ~ÜÃ¿NFÐ\u0005C\u001dlj\u008a^3Î¤þ\u0099\u008c\u0019Hù»l\u001bY\u0097¿\u001eèó\u000b+(]áb\u0089C¬±\u0004È¸!\u0010§ÇãS6´§È\u0096@ñÉ¦§\u001b´\u00ad'\u008aÏêç¢¨7Â|ò"
                     .length();
                  var10 = '@';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28990;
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
            throw new RuntimeException("me/rerere/matrix/_/6x", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6x" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
