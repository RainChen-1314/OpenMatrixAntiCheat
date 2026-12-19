package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.EnumSet;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;

public class jb {
   private static final EnumSet fd_0_1429;
   private static final Material fd_6_1430;
   private static final ThreadLocal fd_5_1431;
   private static final Material fd_4_1432;
   @Nullable
   private static final Material fd_1_1433;
   private static final sb[] fd_2_1434;
   private static final long a = aq.a(8511578285506825391L, -7126681136939772013L, MethodHandles.lookup().lookupClass()).a(160439458144338L);

   /** @deprecated */
   @NotNull
   public static sb m_6_2898(@NotNull Block var0) {
      e var1 = Matrix.m_x_R0().m_h_R13().h();
      return var1.m_6_2630(var0);
   }

   public static sb[] m_6_2899(@Nullable Block var0, long var1, @NotNull fb var3) {
      var1 = a ^ var1;
      long var4 = var1 ^ 109800262374943L;
      Material var6 = rb.h(var0);
      if (var0 == null || ja.n(var6)) {
         return fd_2_1434;
      }

      if (m_6_2904(var6)) {
         return new sb[]{h(var0)};
      }

      if (w.t(w.token) && ja.m_6n_2893(new Object[]{var6})) {
         return new sb[]{h(var0)};
      }

      e var7 = Matrix.m_x_R0().m_h_R13().h();
      return var7.m_6_2624(var4, var0, var3);
   }

   public static sb h(@NotNull Block var0) {
      return new sb(var0.getX(), var0.getY(), var0.getZ(), var0.getX() + 1, var0.getY() + 1, var0.getZ() + 1);
   }

   public static boolean m_6_R0(Object[] var0) {
      sb[] var1 = (sb[])var0[0];
      return var1.length == 1 && var1[0].n() == 1.0 && var1[0].h() == 1.0 && var1[0].w() == 1.0;
   }

   public static sb[] h(Block var0, fb var1, Material var2) {
      long var3 = a ^ 90178042907648L;
      long var5 = var3 ^ 76110674820932L;
      if (var0 == null || ja.n(var2)) {
         return fd_2_1434;
      } else if (!m_6_2904(var2) && (!w.t(w.token) || !ja.m_6n_2893(new Object[]{var2}))) {
         e var7 = Matrix.m_x_R0().m_h_R13().h();
         return var7.m_6_2624(var5, var0, var1);
      } else {
         return m_6_R2(new Object[]{var0});
      }
   }

   public static boolean m_6_2903(long var0, @NotNull Block var2, @NotNull Location var3) {
      var0 = a ^ var0;
      long var4 = var0 ^ 58204824375420L;
      sb[] var6 = m_6_2899(var2, var4, fb.angle);
      if (var6.length == 0) {
         return false;
      }

      if (var3.getY() >= m_6_R1(new Object[]{var6}) && var3.getY() <= h(var6) + 0.031) {
         Block var7 = rb.h(var2.getWorld(), var2.getX(), var2.getY() + 1, var2.getZ());
         sb[] var8 = m_6_2899(var7, var4, fb.angle);
         if (var8.length == 0) {
            return true;
         }

         boolean var9 = false;
         double var10 = var8[0].x();

         for (sb var15 : var8) {
            if (var15.n() < 1.0 || var15.w() < 1.0 || var15.z() <= var3.getY()) {
               var9 = true;
            }

            if (var15.x() < var10) {
               var10 = var15.x();
            }
         }

         return var9 || var10 > m_6_R1(new Object[]{var6}) + 1.0;
      } else {
         return false;
      }
   }

   public static double m_6_R1(Object[] var0) {
      sb[] var1 = (sb[])var0[0];
      if (var1.length == 0) {
         return 0.0;
      }

      double var2 = var1[0].z();

      for (int var4 = 1; var4 < var1.length; var4++) {
         if (var1[var4].z() < var2) {
            var2 = var1[var4].z();
         }
      }

      return var2;
   }

   static {
      long var20 = a ^ 70051548215718L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[7];
      int var17 = 0;
      String var16 = "\u0099R\u0084d\u0010é ÿ|×dZ$\u008bvb\u0010\r;mï\u0091\u008f\u009fÆÁG\u0019+Ä)<\u0015\br\u001d\u0007$ÕLæ\u0001\u0010í\u001e´±5õ\u008aùGKúÑ\u001e\u009a](\u0010þ\u0012.\u0014\u0004/ýÝ\u00157\u008bCÐûÁr";
      int var18 = "\u0099R\u0084d\u0010é ÿ|×dZ$\u008bvb\u0010\r;mï\u0091\u008f\u009fÆÁG\u0019+Ä)<\u0015\br\u001d\u0007$ÕLæ\u0001\u0010í\u001e´±5õ\u008aùGKúÑ\u001e\u009a](\u0010þ\u0012.\u0014\u0004/ýÝ\u00157\u008bCÐûÁr"
         .length();
      char var15 = 16;
      int var23 = -1;

      label65:
      while (true) {
         String var24 = var16.substring(++var23, var23 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var24.getBytes("ISO-8859-1"));
            String var35 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var35;
                  if ((var23 += var15) >= var18) {
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "_dÎè4%·K¢>VRõî\u009e\r";
                     int var6 = "_dÎè4%·K¢>VRõî\u009e\r".length();
                     byte var3 = 0;

                     do {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        var10001 = var4++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
                           new byte[]{
                              (byte)(var8 >>> 56),
                              (byte)(var8 >>> 48),
                              (byte)(var8 >>> 40),
                              (byte)(var8 >>> 32),
                              (byte)(var8 >>> 24),
                              (byte)(var8 >>> 16),
                              (byte)(var8 >>> 8),
                              (byte)var8
                           }
                        );
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var40 = -1;
                        var0[var10001] = var10004;
                     } while (var3 < var6);

                     fd_2_1434 = new sb[0];
                     Material var27 = Material.STONE;
                     Material[] var33 = new Material[(int)var0[0]];
                     var33[0] = Material.SAND;
                     var33[1] = Material.COBBLESTONE;
                     var33[2] = ja.m_6_R0(new Object[]{var11[2], var11[4]});
                     var33[3] = Material.NETHERRACK;
                     var33[4] = ja.m_6_R0(new Object[]{var11[5], var11[0]});
                     var33[5] = Material.OBSIDIAN;
                     var33[(int)var0[1]] = Material.BEDROCK;
                     fd_0_1429 = EnumSet.of(var27, var33);
                     fd_5_1431 = ThreadLocal.withInitial(() -> new sb[]{new sb(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)});
                     fd_4_1432 = w.z(w.weight) ? Material.valueOf(var11[6]) : Material.FARMLAND;
                     fd_1_1433 = w.t(w.token) ? (w.z(w.width) ? Material.valueOf(var11[1]) : Material.DIRT_PATH) : null;
                     fd_6_1430 = w.z(w.weight) ? Material.valueOf(var11[3]) : Material.LILY_PAD;
                     return;
                  }

                  var15 = var16.charAt(var23);
                  break;
               default:
                  var11[var17++] = var35;
                  if ((var23 += var15) < var18) {
                     var15 = var16.charAt(var23);
                     continue label65;
                  }

                  var16 = "D\u0090w]\u0085EÌ\u0083\u000bd-\u0098\bá\u009c%\b»Ø\u0091\u0090\u0000Á\f\u00ad";
                  var18 = "D\u0090w]\u0085EÌ\u0083\u000bd-\u0098\bá\u009c%\b»Ø\u0091\u0090\u0000Á\f\u00ad".length();
                  var15 = 16;
                  var23 = -1;
            }

            var24 = var16.substring(++var23, var23 + var15);
            var10001 = 0;
         }
      }
   }

   public static sb h(@NotNull LivingEntity var0) {
      long var1 = a ^ 56904386204051L;
      long var3 = var1 ^ 120162554027856L;
      e var5 = Matrix.m_x_R0().m_h_R13().h();
      return var5.m_6_2633(var3, var0);
   }

   public static boolean m_6_2905(long var0, @NotNull Block var2) {
      var0 = a ^ var0;
      long var3 = var0 ^ 26106788618567L;
      return ja.n(var2.getType()) ? true : m_6_2899(var2, var3, fb.angle).length == 0;
   }

   public static double m_2_2906(Object[] var0) {
      sb[] var1 = (sb[])var0[0];
      return var1.length == 0 ? 0.0 : var1[0].h();
   }

   public static double h(sb[] var0) {
      if (var0.length == 0) {
         return 0.0;
      }

      double var1 = var0[0].z();

      for (int var3 = 1; var3 < var0.length; var3++) {
         if (var0[var3].z() > var1) {
            var1 = var0[var3].z();
         }
      }

      return var1;
   }

   public static sb[] h(@Nullable Block var0, @NotNull fb var1, @NotNull mk var2) {
      long var3 = a ^ 87992517942977L;
      long var5 = var3 ^ 66054713873515L;
      long var7 = var3 ^ 78321032162693L;
      Material var9 = rb.h(var0);
      if (var0 == null || ja.n(var9)) {
         return fd_2_1434;
      }

      if (m_6_2904(var9)) {
         return new sb[]{h(var0)};
      }

      if (s.h() && var1 == fb.angle && var9 == fd_4_1432) {
         if (var2.m_h_R9() > n.opacity.m_2_R0(new Object[0])) {
            sb var14 = h(var0);
            var14.m_5_3524(new Object[]{var14.x() + 0.9375});
            return new sb[]{var14};
         } else {
            return new sb[]{h(var0)};
         }
      } else if (w.t(w.token) && s.h() && var1 == fb.angle && var9 == fd_1_1433 && var2.m_h_R17() == n.opacity) {
         return new sb[]{h(var0)};
      } else if (w.x(w.salt) && var9 == Material.BAMBOO && var1 == fb.angle) {
         return m_6_2899(var0, var5, fb.radius);
      } else if (s.h() && var9 == fd_6_1430) {
         int var13 = var0.getX();
         int var11 = var0.getY();
         int var12 = var0.getZ();
         return var2.m_h_R9() > n.opacity.m_2_R0(new Object[0])
            ? new sb[]{new sb(var13 + 0.0625, var11, var12 + 0.0625, var13 + 0.9375, var11 + 0.09375, var12 + 0.9375)}
            : new sb[]{new sb(var13, var11, var12, var13 + 1.0, var11 + 0.015625F, var12 + 1.0)};
      } else {
         e var10 = Matrix.m_x_R0().m_h_R13().h();
         return var10.m_6_2624(var7, var0, var1);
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
}
