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
import me.rerere.matrix._.nb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Material;

public final class C_2i_159 {
   @NotNull
   private final String fd_1_538;
   @NotNull
   private final Material fd_9_539;
   private final int fd_2_540;
   private final long fd_4_541;
   private final int fd_0_542;
   private final int fd_6_543;
   private static String[] fd_5_544;
   private static final long a = aq.a(5068078699754970578L, -6394308869128841735L, MethodHandles.lookup().lookupClass()).a(263530077812094L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public final int m_2_R0(Object[] var1) {
      return this.fd_0_542;
   }

   public final int m_0_1446(Object[] var1) {
      return this.fd_6_543;
   }

   public C_2i_159(@NotNull String var1, int var2, int var3, int var4, @NotNull Material var5) {
      this.fd_1_538 = var1;
      this.fd_6_543 = var2;
      this.fd_0_542 = var3;
      this.fd_2_540 = var4;
      this.fd_9_539 = var5;
      this.fd_4_541 = nb.x();
   }

   @NotNull
   public final Material m_6_R0(Object[] var1) {
      return this.fd_9_539;
   }

   public final int m_6_R1(Object[] var1) {
      return this.fd_2_540;
   }

   public final long m_6_R2(Object[] var1) {
      return this.fd_4_541;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 103596397606557L;
      long var3 = var1 ^ 26728548088999L;
      String var10001 = this.fd_1_538;
      int var10002 = this.fd_6_543;
      int var10003 = this.fd_0_542;
      int var10004 = this.fd_2_540;
      Object[] var10008 = new Object[]{null, null, null, null, null, this.fd_9_539, this.fd_4_541};
      var10008[4] = var10004;
      var10008[3] = var10003;
      var10008[2] = var10002;
      var10008[1] = var10001;
      var10008[0] = var3;
      return m_2_R1(var10008);
   }

   @NotNull
   public final String m_6_R3(Object[] var1) {
      return this.fd_1_538;
   }

   public static void m_6_1451(String[] var0) {
      fd_5_544 = var0;
   }

   public static String[] m_6_1452() {
      return fd_5_544;
   }

   static {
      m_6_1451(null);
      long var0 = a ^ 85119340838209L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = ":FØ\u0086Þ\u0099¨\u0011¦\u001a Xéÿñ!\u0010\nÿI/\u0094B:_?b1\u008cÔÞ.\u0005(vúuö?>uvSÊ\u009b\u009c\u0005\u0090ïëRjÁ=\u0019Íê\u0015ôE^\u0017LbyJ\u001bºâ£Ó\u009c\u0092Ê\u0010+:ÍÚ\u001f\u0006\u0018Ô\u009eÚÑp\u001f\u0007÷\u0089";
      int var8 = ":FØ\u0086Þ\u0099¨\u0011¦\u001a Xéÿñ!\u0010\nÿI/\u0094B:_?b1\u008cÔÞ.\u0005(vúuö?>uvSÊ\u009b\u009c\u0005\u0090ïëRjÁ=\u0019Íê\u0015ôE^\u0017LbyJ\u001bºâ£Ó\u009c\u0092Ê\u0010+:ÍÚ\u001f\u0006\u0018Ô\u009eÚÑp\u001f\u0007÷\u0089"
         .length();
      char var5 = 16;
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
                     c = new String[6];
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

                  var6 = "^\u000fËê²\u009d_¯Ù\u0082\u0017ái7¢z\u0099/\u0015%zP8'\u0010¾«CÊ\nd\u008dÆ\b\u0090xùck\u009eQ";
                  var8 = "^\u000fËê²\u009d_¯Ù\u0082\u0017ái7¢z\u0099/\u0015%zP8'\u0010¾«CÊ\nd\u008dÆ\b\u0090xùck\u009eQ".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26129;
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
            throw new RuntimeException("me/rerere/matrix/_/2i", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2i" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
