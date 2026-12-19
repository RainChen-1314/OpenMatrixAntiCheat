package me.rerere.matrix._;

import com.google.common.collect.Sets;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_0U_31;
import me.rerere.matrix.C__.C_1W_90;
import me.rerere.matrix.C__.C_2i_159;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Openable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rb {
   public static int fd_0_1648;
   private static Material[] fd_4_1649;
   public static final int fd_6_1650;
   private static final BlockFace[] fd_2_1651;
   public static final BlockFace[] fd_1_1652;
   private static final long a = aq.a(-4819991701982931382L, -1517229757525499219L, MethodHandles.lookup().lookupClass()).a(259015295818656L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;

   public static List m_6_3370(long var0, @NotNull Location var2) {
      var0 = a ^ var0;
      World var3 = var2.getWorld();
      Objects.requireNonNull(var3);
      ArrayList var4 = new ArrayList(a(2036, 2919691639264259656L ^ var0));

      for (int var5 = var2.getBlockX() - 3; var5 <= var2.getBlockX() + 4; var5++) {
         for (int var6 = var2.getBlockZ() - 3; var6 <= var2.getBlockZ() + 4; var6++) {
            for (int var7 = var2.getBlockY() - 2; var7 <= var2.getBlockY() + 1; var7++) {
               var4.add(h(var3, var5, var7, var6));
            }
         }
      }

      return var4;
   }

   public static boolean m_1_3371(@NotNull Player var0) {
      Location var1 = var0.getLocation();
      Block var2 = var1.getBlock();
      Block var3 = var2.getRelative(BlockFace.DOWN);
      if (m_6_R0(new Object[]{h(var3)})) {
         return true;
      }

      Block var4 = var3.getRelative(BlockFace.DOWN);
      if (m_6_R0(new Object[]{h(var4)})) {
         return true;
      }

      for (BlockFace var8 : fd_1_1652) {
         if (m_6_R0(new Object[]{h(var3.getRelative(var8))})) {
            return true;
         }

         if (m_6_R0(new Object[]{h(var4.getRelative(var8))})) {
            return true;
         }
      }

      return false;
   }

   public static boolean m_1_3372(Object[] var0) {
      Material var1 = (Material)var0[0];
      return var1 == Material.TWISTING_VINES_PLANT || var1 == Material.WEEPING_VINES_PLANT || var1 == Material.TWISTING_VINES || var1 == Material.WEEPING_VINES;
   }

   public static Material[] h() {
      if (fd_4_1649 == null) {
         fd_4_1649 = new Material[]{Material.TWISTING_VINES_PLANT, Material.WEEPING_VINES_PLANT, Material.TWISTING_VINES, Material.WEEPING_VINES};
      }

      return fd_4_1649;
   }

   public static boolean m_6_3373(@NotNull Player var0) {
      Block var1 = var0.getLocation().getBlock();
      if (ja.m_7_2896(new Object[]{h(var1)})) {
         return true;
      }

      if (ja.m_7_2896(new Object[]{h(var1.getRelative(BlockFace.DOWN))})) {
         return true;
      }

      for (BlockFace var5 : fd_1_1652) {
         if (ja.m_7_2896(new Object[]{h(var1.getRelative(var5))})) {
            return true;
         }
      }

      return false;
   }

   public static boolean m_2_3376(@NotNull Player var0) {
      Location var1 = var0.getLocation();
      Material var2 = var1.getBlock().getType();
      return var2 == Material.LADDER || var2 == Material.VINE;
   }

   @NotNull
   public static Material m_6_3377(@NotNull World var0, int var1, int var2, int var3) {
      return var0.getBlockAt(var1, var2, var3).getType();
   }

   public static boolean m_2_R0(Object[] var0) {
      Material var1 = (Material)var0[0];
      return var1 == Material.SLIME_BLOCK;
   }

   public static boolean e(@NotNull Location var0) {
      if (w.z(w.weight)) {
         return false;
      }

      World var1 = var0.getWorld();
      if (var1 == null) {
         return false;
      }

      int var2 = var0.getBlockY() - 3;

      for (int var3 = var0.getBlockY(); var3 >= var2; var3--) {
         Block var4 = var1.getBlockAt(var0.getBlockX(), var3, var0.getBlockZ());
         if (h(var4) == Material.BUBBLE_COLUMN) {
            return true;
         }

         for (BlockFace var8 : fd_1_1652) {
            if (h(var4.getRelative(var8)) == Material.BUBBLE_COLUMN) {
               return true;
            }
         }
      }

      return false;
   }

   static {
      long var14 = a ^ 6682171411144L;
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal(
         "\u001bº\u000eã\\Qº\u0010!\n=\u0080¹!¬O°õÊ\u009fç¤\u008c²\u0096\u0011\rï\u001e'\u008ctÞ\u0091\u009eÐöÞ\u001b\u0097`$¨Öjëè\u009d"
            .getBytes("ISO-8859-1")
      );
      String var23 = a(var13).intern();
      int var10001 = -1;
      b = var23;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "óï \u0002\u0082¨\u0088_\u0097\u0099\u000f\u0083üwéç¯Àe\u001c³\u0013Ð%0Ìm¨ï5¿\u009d-åà\u001f\u0002\u008aùN";
      int var5 = "óï \u0002\u0082¨\u0088_\u0097\u0099\u000f\u0083üwéç¯Àe\u001c³\u0013Ð%0Ìm¨ï5¿\u009d-åà\u001f\u0002\u008aùN".length();
      byte var2 = 0;

      label40:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var25 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var8 = var25;
            byte[] var10 = var0.doFinal(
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
            long var30 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var28) {
               case 0:
                  var18[var10001] = var30;
                  if (var2 >= var5) {
                     c = var6;
                     d = new Integer[7];
                     BlockFace[] var19 = new BlockFace[a(28648, 1462974235948735238L ^ var14)];
                     var19[0] = BlockFace.EAST;
                     var19[1] = BlockFace.NORTH;
                     var19[2] = BlockFace.SOUTH;
                     var19[3] = BlockFace.WEST;
                     var19[4] = BlockFace.NORTH_EAST;
                     var19[5] = BlockFace.NORTH_WEST;
                     var19[a(12352, 6400627664191980719L ^ var14)] = BlockFace.SOUTH_EAST;
                     var19[a(3369, 3377292502468606400L ^ var14)] = BlockFace.SOUTH_WEST;
                     fd_1_1652 = var19;
                     fd_6_1650 = w.x(w.height) ? a(4077, 3964040597230566150L ^ var14) : 0;
                     fd_0_1648 = w.x(w.height) ? a(8231, 7789429568150475981L ^ var14) : a(19423, 7791645342453890867L ^ var14);
                     fd_2_1651 = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var30;
                  if (var2 < var5) {
                     continue label40;
                  }

                  var4 = ":mÉÄ:¾¿ó×ØT\u00054\u0000©\u0095";
                  var5 = ":mÉÄ:¾¿ó×ØT\u00054\u0000©\u0095".length();
                  var2 = 0;
            }

            byte var22 = var2;
            var2 += 8;
            var7 = var4.substring(var22, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var25 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var28 = 0;
         }
      }
   }

   public static boolean m_4_3380(@NotNull Player var0) {
      Location var1 = var0.getLocation();
      Block var2 = var1.getBlock();
      Block var3 = var2.getRelative(BlockFace.DOWN);
      if (m_4_3386(new Object[]{var3.getType()})) {
         return true;
      }

      Block var4 = var3.getRelative(BlockFace.DOWN);
      if (m_4_3386(new Object[]{var4.getType()})) {
         return true;
      }

      for (BlockFace var8 : fd_1_1652) {
         if (m_4_3386(new Object[]{var3.getRelative(var8).getType()})) {
            return true;
         }

         if (m_4_3386(new Object[]{var4.getRelative(var8).getType()})) {
            return true;
         }
      }

      return false;
   }

   public static boolean h(@NotNull Location var0, Material var1) {
      Block var2 = var0.getBlock();
      Block var3 = var2.getRelative(BlockFace.UP);
      Block var4 = var2.getRelative(BlockFace.DOWN);
      if (h(var2) != var1 && h(var3) != var1 && h(var4) != var1) {
         for (BlockFace var8 : fd_1_1652) {
            if (h(var2.getRelative(var8)) == var1) {
               return true;
            }

            if (h(var3.getRelative(var8)) == var1) {
               return true;
            }

            if (h(var4.getRelative(var8)) == var1) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   /** @deprecated */
   public static boolean x(@NotNull Location var0, boolean var1) {
      Block var2 = var0.getBlock();
      Material var3 = var2.getType();
      if (m_1_3410(var0)) {
         return true;
      }

      if (!var1 || !ja.m_5_2889(new Object[]{var3})) {
         return false;
      }

      if (w.z(w.weight)) {
         return var2.getData() > 3;
      }

      Openable var4 = (Openable)var2.getBlockData();
      return var4.isOpen();
   }

   @NotNull
   public static List m_2_R0(@NotNull Location var0) {
      World var1 = var0.getWorld();
      ArrayList var2 = new ArrayList();
      int var3 = var0.getBlockX();
      int var4 = var0.getBlockY();
      int var5 = var0.getBlockZ();

      for (int var6 = var3 - 1; var6 <= var3 + 1; var6++) {
         for (int var7 = var4 - 1; var7 <= var4 + 2; var7++) {
            for (int var8 = var5 - 1; var8 <= var5 + 1; var8++) {
               Block var9 = var1.getBlockAt(var6, var7, var8);
               var2.add(var9);
            }
         }
      }

      return var2;
   }

   public static boolean r(@NotNull Location var0) {
      return ja.n(m_h_R2(var0)) ? ja.n(m_h_R2(var0.clone().add(0.0, 1.0, 0.0))) : false;
   }

   public static boolean p(@NotNull Location var0) {
      for (Entity var2 : m_6_R1(var0, 2.0)) {
         if (m_0_3404(new Object[]{var2.getType()})) {
            return true;
         }
      }

      return false;
   }

   public static boolean m_5_3384(@NotNull Location var0) {
      Block var1 = var0.getBlock();
      Block var2 = var1.getRelative(BlockFace.UP);

      for (BlockFace var6 : fd_1_1652) {
         if (!ja.m_9_2879(new Object[]{var1.getRelative(var6)})) {
            return true;
         }

         if (!ja.m_9_2879(new Object[]{var2.getRelative(var6)})) {
            return true;
         }
      }

      return false;
   }

   public static boolean i(@NotNull Location var0) {
      Block var1 = var0.getBlock();
      Block var2 = var1.getRelative(BlockFace.DOWN);
      if (ja.m_6n_2893(new Object[]{var1.getType()})) {
         return true;
      }

      if (ja.m_6n_2893(new Object[]{var2.getType()})) {
         return true;
      }

      for (BlockFace var6 : fd_1_1652) {
         if (ja.m_6n_2893(new Object[]{var2.getRelative(var6).getType()})) {
            return true;
         }

         if (ja.m_6n_2893(new Object[]{var1.getRelative(var6).getType()})) {
            return true;
         }
      }

      return false;
   }

   @NotNull
   public static Material m_2_3385(@NotNull World var0, int var1, int var2, int var3) {
      return m_6_3377(var0, var1, var2, var3);
   }

   public static boolean m_3_3387(@NotNull Location var0) {
      Block var1 = var0.getBlock();
      return var1.isLiquid() ? true : var1.getRelative(BlockFace.UP).isLiquid();
   }

   public static boolean m_7_3388(@NotNull Player var0, long var1, byte var3) {
      long var4 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long var6 = var4 ^ 33072036078858L;
      Location var8 = var0.getLocation();
      Block var9 = var8.getBlock();
      Block var10 = var9.getRelative(BlockFace.UP);
      if (ja.m_8_2895(var9, var6) && ja.m_8_2895(var10, var6)) {
         for (BlockFace var14 : fd_1_1652) {
            if (!ja.m_8_2895(var10.getRelative(var14), var6)) {
               return false;
            }

            if (!ja.m_8_2895(var9.getRelative(var14), var6)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static Optional m_h_R0(@NotNull Location var0) {
      long var1 = a ^ 85765193170695L;
      long var3 = var1 ^ 32910899833060L;
      long var5 = var1 ^ 98924488304043L;

      for (Block var8 : m_6_3370(var3, var0)) {
         if (jb.m_6_2903(var5, var8, var0)) {
            return Optional.of(var8);
         }
      }

      return Optional.empty();
   }

   public static boolean c(@NotNull Location var0) {
      Block var1 = var0.getBlock();
      Block var2 = var1.getRelative(BlockFace.UP);
      if (!ja.n(var1.getType())) {
         return true;
      }

      if (!ja.n(var2.getType()) && ja.n(var1.getType())) {
         return true;
      }

      for (BlockFace var6 : fd_1_1652) {
         if (!ja.n(var2.getRelative(var6).getType()) && ja.n(var1.getType()) && ja.n(var1.getRelative(var6).getType())) {
            return true;
         }
      }

      return false;
   }

   @NotNull
   public static Material h(@Nullable Block var0) {
      return var0 == null ? Material.AIR : m_6_3377(var0.getWorld(), var0.getX(), var0.getY(), var0.getZ());
   }

   public static boolean m_6_R0(Object[] var0) {
      Material var1 = (Material)var0[0];
      if (var1 == Material.ICE) {
         return true;
      } else if (var1 == Material.PACKED_ICE) {
         return true;
      } else if (w.x(w.pitch) && var1 == Material.FROSTED_ICE) {
         return true;
      } else {
         return w.x(w.weight) ? var1 == Material.BLUE_ICE : false;
      }
   }

   public static boolean l(@NotNull Location var0) {
      long var1 = a ^ 46439868786656L;
      long var3 = var1 ^ 133946981543939L;
      long var5 = var1 ^ 98578632384244L;
      vn var7 = Matrix.m_x_R0().m_h_R17();

      for (Block var9 : m_6_3370(var3, var0)) {
         C_2i_159 var10 = var7.m_6_3663(var5, var9);
         if (var10 != null && ja.m_2_R1(new Object[]{var10.m_6_R0(new Object[0])})) {
            return true;
         }
      }

      return false;
   }

   public static int m_6_R0(@NotNull Block var0) {
      int var1 = 0;

      for (BlockFace var5 : fd_1_1652) {
         if (!ja.n(var0.getRelative(var5).getType())) {
            var1++;
         }
      }

      return var1;
   }

   public static boolean s(@NotNull Location var0) {
      for (Entity var2 : m_6_R1(var0, 5.5)) {
         EntityType var3 = var2.getType();
         double var4 = var0.distance(var2.getLocation());
         if (m_0_3404(new Object[]{var3}) && var2.getLocation().getY() <= var0.getY() && var4 <= 2.3) {
            return true;
         }

         if (w.x(w.pitch) && var2.getType() == EntityType.SHULKER && var2.getLocation().getY() <= var0.getY() && var4 <= 2.3) {
            return true;
         }

         if (w.x(w.speed) && var2.getType() == EntityType.HAPPY_GHAST && var2.getLocation().getY() <= var0.getY()) {
            return true;
         }
      }

      return false;
   }

   public static Optional h(World var0, sb var1, Location var2) {
      long var3 = a ^ 126307302599852L;
      long var5 = var3 ^ 111155108656640L;
      int var7 = ub.x(var1.t());
      int var8 = ub.x(var1.x());
      int var9 = ub.x(var1.v());
      int var10 = ub.x(var1.y() + 1.0);
      int var11 = ub.x(var1.z() + 1.0);
      int var12 = ub.x(var1.o() + 1.0);

      for (int var13 = var7; var13 < var10; var13++) {
         for (int var14 = var8; var14 < var11; var14++) {
            for (int var15 = var9; var15 < var12; var15++) {
               Block var16 = var0.getBlockAt(var13, var14, var15);
               if (jb.m_6_2903(var5, var16, var2)) {
                  return Optional.of(var16);
               }
            }
         }
      }

      return Optional.empty();
   }

   public static boolean q(@NotNull Location var0) {
      long var1 = a ^ 3717493033976L;
      long var3 = var1 ^ 88578910264347L;

      for (Block var6 : m_6_3370(var3, var0)) {
         if (m_2_R0(var6)) {
            return true;
         }
      }

      return false;
   }

   public static boolean h(@NotNull Location var0, boolean var1) {
      Block var2 = var0.getBlock();
      Material var3 = var2.getType();
      if (m_1_3410(var0)) {
         return true;
      }

      if (w.x(w.threadCount) && m_1_3372(new Object[]{var3})) {
         return true;
      }

      if (!w.x(w.width) || var3 != Material.CAVE_VINES && var3 != Material.CAVE_VINES_PLANT) {
         if (!var1 || !ja.m_5_2889(new Object[]{var3})) {
            return false;
         }

         if (w.z(w.weight)) {
            return var2.getData() > 3;
         }

         Openable var4 = (Openable)var2.getBlockData();
         return var4.isOpen();
      } else {
         return true;
      }
   }

   public static boolean m_9_3397(@NotNull Location var0) {
      Block var1 = var0.getBlock();
      if (!ja.n(var1.getType()) && !ja.m_2_R1(new Object[]{var1.getType()})) {
         return true;
      }

      Block var2 = var1.getRelative(BlockFace.DOWN);
      if (!ja.n(var2.getType()) && !ja.m_2_R1(new Object[]{var2.getType()})) {
         return true;
      }

      for (BlockFace var6 : fd_1_1652) {
         Block var7 = var1.getRelative(var6);
         Block var8 = var7.getRelative(BlockFace.DOWN);
         if (!ja.n(var7.getType()) && !ja.m_2_R1(new Object[]{var7.getType()})) {
            return true;
         }

         if (!ja.n(var8.getType()) && !ja.m_2_R1(new Object[]{var8.getType()})) {
            return true;
         }
      }

      return false;
   }

   @NotNull
   public static Block h(@NotNull World var0, int var1, int var2, int var3) {
      return var0.getBlockAt(var1, var2, var3);
   }

   public static void m_6_3398(@NotNull Location var0) {
      Block var1 = var0.getBlock();
      Block var2 = var1.getRelative(BlockFace.DOWN);
      m_6_R1(var1);
      m_6_R1(var2);

      for (BlockFace var6 : fd_1_1652) {
         m_6_R1(var1.getRelative(var6));
         m_6_R1(var2.getRelative(var6));
      }
   }

   public static boolean g(Location var0) {
      for (int var1 = var0.getBlockX() - 1; var1 <= var0.getBlockX() + 1; var1++) {
         for (int var2 = var0.getBlockZ() - 1; var2 <= var0.getBlockZ() + 1; var2++) {
            for (int var3 = var0.getBlockY() - 1; var3 <= var0.getBlockY() + 1; var3++) {
               Block var4 = Objects.requireNonNull(var0.getWorld()).getBlockAt(var1, var3, var2);
               if (var4.isLiquid() && !m_2_R0(var4)) {
                  for (BlockFace var8 : fd_2_1651) {
                     if (ja.n(var4.getRelative(var8).getType())) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   @NotNull
   public static Set m_6_R0(@NotNull Location var0, double var1) {
      double var3 = var0.getX();
      double var5 = var0.getZ();
      double var7 = var3 % 1.0;
      double var9 = var5 % 1.0;
      LinkedHashSet var11 = Sets.newLinkedHashSet();
      if (Math.abs(var7 + var1) > 0.0) {
         var11.add(var0.clone().add(var1, 0.0, 0.0).getBlock());
      }

      if (Math.abs(var7 - var1) > 0.0) {
         var11.add(var0.clone().add(-var1, 0.0, 0.0).getBlock());
      }

      if (Math.abs(var9 + var1) > 0.0) {
         var11.add(var0.clone().add(0.0, 0.0, var1).getBlock());
      }

      if (Math.abs(var9 - var1) > 0.0) {
         var11.add(var0.clone().add(0.0, 0.0, -var1).getBlock());
      }

      return var11;
   }

   @NotNull
   public static BlockData m_6_3401(long var0, @NotNull Block var2) {
      var0 = a ^ var0;
      if (w.z(w.weight)) {
         throw new IllegalStateException(b);
      } else {
         return var2.getBlockData();
      }
   }

   public static boolean d(@NotNull Location var0) {
      long var1 = a ^ 94272882614329L;
      long var3 = var1 ^ 6957646690266L;
      vn var5 = Matrix.m_x_R0().m_h_R17();

      for (Block var7 : m_6_3370(var3, var0)) {
         if (var5.h(var7)) {
            return true;
         }
      }

      return false;
   }

   public static boolean m_5_3403(@NotNull Player var0) {
      Location var1 = var0.getLocation();
      Block var2 = var1.getBlock();
      return ja.m_0_2871(new Object[]{var2}) ? true : ja.m_0_2871(new Object[]{var2.getRelative(BlockFace.UP)});
   }

   public static boolean t(@NotNull Player var0) {
      long var1 = a ^ 81215438483649L;
      long var3 = var1 ^ 125610927150560L;
      Block var5 = var0.getEyeLocation().getBlock();
      Block var6 = var5.getRelative(BlockFace.UP);
      if (!ja.n(var5.getType())) {
         return true;
      }

      if (!ja.n(var6.getType()) && ja.n(var5.getType())) {
         return true;
      }

      for (BlockFace var10 : fd_1_1652) {
         if (!ja.n(var6.getRelative(var10).getType()) && ja.n(var5.getRelative(var10).getType())) {
            return true;
         }

         if (!ja.n(var5.getRelative(var10).getType())) {
            double var11 = jb.m_2_2906(new Object[]{jb.m_6_2899(var5.getRelative(var10), var3, fb.angle)});
            if (var11 > 0.0 && var11 < 1.0) {
               return true;
            }
         }
      }

      return false;
   }

   public static float m_6_R1(Object[] var0) {
      Block var1 = (Block)var0[0];
      List var2 = m_2_R0(var1.getLocation());
      float var3 = 0.0F;

      for (Block var5 : var2) {
         float var6 = m_2_R1(var5);
         if (var6 > var3) {
            var3 = var6;
         }
      }

      return var3;
   }

   public static boolean m_0_3404(Object[] var0) {
      EntityType var1 = (EntityType)var0[0];
      return C_1W_90.m_6_831(var1);
   }

   public static boolean f(@NotNull Location var0) {
      long var1 = a ^ 125761681431086L;
      long var3 = var1 ^ 36899237924301L;
      long var5 = var1 ^ 111709037150338L;

      for (Block var8 : m_6_3370(var3, var0)) {
         if (var8.getY() <= var0.getBlockY() && var8.getY() >= var0.getBlockY() - 1 && jb.m_6_2903(var5, var8, var0)) {
            return true;
         }
      }

      return false;
   }

   public static boolean a(@NotNull Location var0) {
      World var1 = var0.getWorld();
      sb var2 = new sb(var0.toVector(), 0.4, 2.0);
      return var2.m_6_R7(new Object[]{var1}).stream().anyMatch(var0x -> !ja.m_9_2879(new Object[]{var0x}));
   }

   public static void m_6_R1(@NotNull Block var0) {
      var0.getState().update();
   }

   public static boolean m_4_3405(@NotNull Location var0) {
      World var1 = var0.getWorld();
      Objects.requireNonNull(var1);

      for (int var2 = var0.getBlockX() - 3; var2 <= var0.getBlockX() + 4; var2++) {
         for (int var3 = var0.getBlockZ() - 3; var3 <= var0.getBlockZ() + 4; var3++) {
            for (int var4 = var0.getBlockY() - 3; var4 <= var0.getBlockY() + 1; var4++) {
               Block var5 = var1.getBlockAt(var2, var4, var3);
               if (ja.m_6f_2886(new Object[]{h(var5)})) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static boolean m_2_R1(@NotNull Location var0) {
      World var1 = var0.getWorld();
      int var2 = var0.getBlockX();
      int var3 = var0.getBlockY();
      int var4 = var0.getBlockZ();

      for (int var5 = var2 - 2; var5 <= var2 + 2; var5++) {
         for (int var6 = var3 - 3; var6 <= var3 + 2; var6++) {
            for (int var7 = var4 - 2; var7 <= var4 + 2; var7++) {
               Block var8 = h(var1, var5, var6, var7);
               if (ja.m_6f_2886(new Object[]{h(var8)})) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static boolean m_8_3406(@NotNull Player var0) {
      Location var1 = var0.getLocation();
      return ja.m_9_2879(new Object[]{var1.getBlock()}) ? ja.m_9_2879(new Object[]{var1.getBlock().getRelative(BlockFace.UP)}) : false;
   }

   public static boolean m_8_3407(@NotNull Location var0, long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 80495893583877L;
      Block var5 = var0.getBlock();
      Block var6 = var5.getRelative(BlockFace.UP);
      if (!ja.m_8_2895(var5, var3) && !ja.m_8_2895(var6, var3)) {
         for (BlockFace var10 : fd_1_1652) {
            if (ja.m_8_2895(var5.getRelative(var10), var3)) {
               return true;
            }

            if (ja.m_8_2895(var6.getRelative(var10), var3)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public static boolean u(@NotNull Location var0) {
      long var1 = a ^ 50251636930722L;
      long var3 = var1 ^ 138927014342465L;
      vn var5 = Matrix.m_x_R0().m_h_R17();
      Vector var6 = var0.toVector();

      for (Block var8 : m_6_3370(var3, var0)) {
         if (var5.h(var8) && m_6_3383(var8, var6)) {
            return true;
         }
      }

      return false;
   }

   public static boolean m_0_3408(@NotNull Location var0) {
      Block var1 = var0.getBlock();
      Block var2 = var1.getRelative(BlockFace.DOWN);
      if (m_6_R0(new Object[]{var2.getType()})) {
         return true;
      }

      Block var3 = var2.getRelative(BlockFace.DOWN);
      if (m_6_R0(new Object[]{var3.getType()})) {
         return true;
      }

      for (BlockFace var7 : fd_1_1652) {
         if (m_6_R0(new Object[]{var2.getRelative(var7).getType()})) {
            return true;
         }

         if (m_6_R0(new Object[]{var3.getRelative(var7).getType()})) {
            return true;
         }
      }

      return false;
   }

   public static boolean m_0_3409(@Nullable Player var0) {
      if (var0 == null) {
         return false;
      }

      Block var1 = var0.getLocation().getBlock();
      Block var2 = var1.getRelative(BlockFace.UP);

      for (BlockFace var6 : fd_1_1652) {
         if (!ja.m_9_2879(new Object[]{var1.getRelative(var6)})) {
            return true;
         }

         if (!ja.m_9_2879(new Object[]{var2.getRelative(var6)})) {
            return true;
         }
      }

      return t(var0);
   }

   public static boolean m_1_3410(@NotNull Location var0) {
      Material var1 = var0.getBlock().getType();
      if (var1 != Material.LADDER && var1 != Material.VINE) {
         boolean var2 = false;

         for (Block var4 : m_6_R0(var0, 0.1)) {
            Material var5 = var4.getType();
            if (var5 == Material.LADDER || var5 == Material.VINE) {
               var2 = true;
               break;
            }
         }

         return var2;
      } else {
         return true;
      }
   }

   public static float m_2_R1(Object[] var0) {
      e var4 = (e)var0[0];
      mk var2 = (mk)var0[1];
      World var1 = (World)var0[2];
      Location var3 = (Location)var0[3];
      Block var5 = h(var1, qb.h(var3.getX()), qb.h(var3.getY() - 0.5000001), qb.h(var3.getZ()));
      return var4.h(var5);
   }

   @NotNull
   public static List m_6_R1(@NotNull Location var0, double var1) {
      ArrayList var3 = new ArrayList();
      World var4 = var0.getWorld();
      if (var4 == null) {
         return new ArrayList();
      }

      for (int var5 = C_0U_31.m_6_345(new Object[]{var0.getX() - var1}) >> 4; var5 <= C_0U_31.m_6_345(new Object[]{var0.getX() + var1}) >> 4; var5++) {
         for (int var6 = C_0U_31.m_6_345(new Object[]{var0.getZ() - var1}) >> 4; var6 <= C_0U_31.m_6_345(new Object[]{var0.getZ() + var1}) >> 4; var6++) {
            if (var4.isChunkLoaded(var5, var6)) {
               Chunk var7 = var4.getChunkAt(var5, var6);

               for (Entity var11 : var7.getEntities()) {
                  if (var4 == var11.getWorld() && var11.getLocation().distanceSquared(var0) <= var1 * var1) {
                     var3.add(var11);
                  }
               }
            }
         }
      }

      return var3;
   }

   public static boolean m_7_3411(@NotNull Location var0, long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 46730563199631L;
      Block var5 = var0.getBlock();
      Block var6 = var5.getRelative(BlockFace.UP);
      return jb.m_6_2905(var3, var5) || jb.m_6_2905(var3, var6);
   }

   public static float m_2_R1(@NotNull Block var0) {
      return Matrix.m_x_R0().m_h_R13().h().h(var0);
   }

   public static boolean z(@NotNull Location var0) {
      Block var1 = var0.getBlock();
      if (!ja.n(var1.getType()) && var1.getType().isSolid() && !ja.m_2_R1(new Object[]{var1.getType()})) {
         return true;
      }

      Block var2 = var1.getRelative(BlockFace.DOWN);
      if (!ja.n(var2.getType()) && !ja.m_2_R1(new Object[]{var2.getType()})) {
         return true;
      }

      for (BlockFace var6 : fd_1_1652) {
         Block var7 = var1.getRelative(var6);
         Block var8 = var7.getRelative(BlockFace.DOWN);
         if (!ja.n(var7.getType()) && var7.getType().isSolid() && !ja.m_2_R1(new Object[]{var7.getType()})) {
            return true;
         }

         if (!ja.n(var8.getType()) && !ja.m_2_R1(new Object[]{var8.getType()})) {
            return true;
         }
      }

      return false;
   }

   public static boolean m_6_3412(@NotNull Location var0, long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 40651192532695L;
      Block var5 = var0.getBlock();
      Block var6 = var5.getRelative(BlockFace.UP);
      if (!ja.m_8_2895(var5, var3) && !ja.n(var5.getType()) && var5.getType().isSolid()) {
         return true;
      }

      if (!ja.m_8_2895(var6, var3) && !ja.n(var6.getType()) && var6.getType().isSolid()) {
         return true;
      }

      for (BlockFace var10 : fd_1_1652) {
         if (m_0_3402(var5.getRelative(var10))) {
            return true;
         }

         if (m_0_3402(var6.getRelative(var10))) {
            return true;
         }
      }

      return false;
   }

   public static boolean m_h_R1(@NotNull Location var0) {
      Block var1 = var0.getBlock();
      Block var2 = var1.getRelative(BlockFace.DOWN);
      if (ja.m_6J_2876(new Object[]{var1.getType()})) {
         return true;
      }

      if (ja.m_6J_2876(new Object[]{var2.getType()})) {
         return true;
      }

      for (BlockFace var6 : fd_1_1652) {
         if (ja.m_6J_2876(new Object[]{var1.getRelative(var6).getType()})) {
            return true;
         }

         if (ja.m_6J_2876(new Object[]{var2.getRelative(var6).getType()})) {
            return true;
         }
      }

      return false;
   }

   @NotNull
   public static BlockFace m_6_3413(@NotNull Block var0, Block var1) {
      for (BlockFace var5 : fd_1_1652) {
         if (var0.getRelative(var5).equals(var1)) {
            return var5;
         }
      }

      return BlockFace.SELF;
   }

   public static boolean m_9_3414(@NotNull Player var0) {
      Location var1 = var0.getLocation();
      Block var2 = var1.getBlock();
      if (m_2_R0(new Object[]{h(var2)})) {
         return true;
      }

      Block var3 = var2.getRelative(BlockFace.DOWN);
      if (m_2_R0(new Object[]{h(var3)})) {
         return true;
      }

      Block var4 = var3.getRelative(BlockFace.DOWN);
      if (m_2_R0(new Object[]{h(var4)})) {
         return true;
      }

      for (BlockFace var8 : fd_1_1652) {
         if (m_2_R0(new Object[]{h(var3.getRelative(var8))})) {
            return true;
         }

         if (m_2_R0(new Object[]{h(var4.getRelative(var8))})) {
            return true;
         }
      }

      return false;
   }

   @NotNull
   public static Material m_h_R2(@NotNull Location var0) {
      return m_6_3377(var0.getWorld(), var0.getBlockX(), var0.getBlockY(), var0.getBlockZ());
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15965;
      if (d[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = c[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/rb", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         d[var3] = var15;
      }

      return d[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/rb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
