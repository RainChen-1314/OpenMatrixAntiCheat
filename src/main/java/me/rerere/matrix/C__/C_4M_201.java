package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.ConfigurationSection;

/** @deprecated */
public class C_4M_201 extends kf {
   private Set fd_9_753;
   private static final long a = aq.a(3788733743294241437L, 3857877997121848754L, MethodHandles.lookup().lookupClass()).a(225392553337876L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   public void m_4_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 99465761153074L;
      long var6 = var2 ^ 126312256293629L;
      long var8 = var2 ^ 103732772826094L;
      this.fd_9_753 = new HashSet();
      ConfigurationSection var10 = this.h().getConfigurationSection(b(3540, 7974438610022406801L ^ var2));
      if (var10 != null) {
         for (String var12 : var10.getKeys(false)) {
            List var13 = var10.getStringList(m_4_R0(new Object[]{var6, var12}));
            int var14 = var10.getInt(m_5_1761(new Object[]{var12, var4}));
            int var15 = var10.getInt(m_0_1757(new Object[]{var12, var8}));
            ArrayList var16 = new ArrayList();
            var13.forEach(var1x -> var16.add(new C_09_10(var1x, 0L)));
            C_1T_88 var17 = new C_1T_88(var12, var14, var16, var15);
            this.fd_9_753.add(var17);
         }
      }
   }

   public void m_2_1762(Object[] var1) {
      kf var6 = (kf)var1[0];
      long var4 = (Long)var1[1];
      String var3 = (String)var1[2];
      String var2 = (String)var1[3];
      int var7 = (Integer)var1[4];
      long var8 = var4 ^ 134290054023046L;
      long var10 = var4 ^ 131416897045550L;

      for (C_1T_88 var13 : this.fd_9_753) {
         Optional var14 = var13.m_6_R4(new Object[]{var10, var3});
         if (var14.isPresent()) {
            ((C_09_10)var14.get()).m_6_R2(new Object[]{nb.x()});
            if (var13.m_6_R0(new Object[0]).stream().allMatch(var1x -> nb.x() - var1x.m_6_R0(new Object[0]) <= var13.m_6_R3(new Object[0]))) {
               this.h(b(15605, 4828703977505393849L ^ var4), m_1_1764(new Object[]{var13.m_6_R1(new Object[0]), var8}), var13.m_2_816(new Object[0]));
               var13.m_6_R2(new Object[0]);
            }
         }
      }
   }

   public C_4M_201(mk var1) {
      long var2 = a ^ 107097198854638L;
      long var4 = var2 ^ 26640474120261L;
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.angle});
      this.m_4_R1(new Object[]{var4});
   }

   static {
      long var0 = a ^ 3246258149651L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "Ô¥gGÐ/æ±m\u009dQ²Í:Æ\u0080=\u0095cA¾9É±\u0089À¿Fð K\u0014 GZÒ\u000f+\u0014î°I5|¿ÍÛ\u0085¾\u0018Í\u009at[Ï\fÑ¢\u0014õ\u0095\u0092Ú#y\u0010H\u0019D\u0093Å¢Ý\u0091.¡¥\u008c¯ï\u0000e\u0010â$C\u009dÇz#¹làC\u0084w&¹'\u00107@\u001d Û\u0011væµ\u0084\u009eÊ5\u0018Y3";
      int var8 = "Ô¥gGÐ/æ±m\u009dQ²Í:Æ\u0080=\u0095cA¾9É±\u0089À¿Fð K\u0014 GZÒ\u000f+\u0014î°I5|¿ÍÛ\u0085¾\u0018Í\u009at[Ï\fÑ¢\u0014õ\u0095\u0092Ú#y\u0010H\u0019D\u0093Å¢Ý\u0091.¡¥\u008c¯ï\u0000e\u0010â$C\u009dÇz#¹làC\u0084w&¹'\u00107@\u001d Û\u0011væµ\u0084\u009eÊ5\u0018Y3"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     g = new String[7];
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

                  var6 = "¡iI\u009aiKº¯j:úàçæ\u0088\\ÌïT\u0080,ø.ßÎÐÕ\u0086\u0016Jjq\u009cÃ?!¬£\bÐ\u0010Ò\u0094\u001eè9ª¼?\u001cº\u0019úiÙ;\u00ad";
                  var8 = "¡iI\u009aiKº¯j:úàçæ\u0088\\ÌïT\u0080,ø.ßÎÐÕ\u0086\u0016Jjq\u009cÃ?!¬£\bÐ\u0010Ò\u0094\u001eè9ª¼?\u001cº\u0019úiÙ;\u00ad".length();
                  var5 = '(';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14063;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/4M", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/4M" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
