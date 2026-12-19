package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.item.ItemStack;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.item.type.ItemTypes;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_1u_108 {
   @NotNull
   public static final ItemStack[] fd_1_319;
   @NotNull
   public static final ItemStack[] fd_9_320;
   @NotNull
   public static final ItemStack[] fd_2_321;
   @NotNull
   public static final ItemStack[] fd_4_322;
   @NotNull
   public static final C_1u_108 fd_0_323;
   @NotNull
   public static final ItemStack[] fd_6_324;
   private static Matrix[] fd_5_325;

   static {
      long var11 = aq.a(-4478690383683076413L, -8544653955946478631L, MethodHandles.lookup().lookupClass()).a(105651542964037L) ^ 137531524239279L;
      if (m_6_936() != null) {
         m_6_935(new Matrix[2]);
      }

      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "Ag\u0093UÆ¶©§¡\u008aOÒº@y2";
      int var6 = "Ag\u0093UÆ¶©§¡\u008aOÒº@y2".length();
      byte var3 = 0;

      do {
         int var10001 = var3;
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
         byte var19 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      fd_0_323 = new C_1u_108();
      ItemStack[] var13 = new ItemStack[(int)var0[1]];
      var13[0] = ItemStack.builder().type(ItemTypes.IRON_SWORD).build();
      var13[1] = ItemStack.builder().type(ItemTypes.IRON_PICKAXE).build();
      var13[2] = ItemStack.builder().type(ItemTypes.DIAMOND_SWORD).build();
      var13[3] = ItemStack.builder().type(ItemTypes.DIAMOND_AXE).build();
      var13[4] = ItemStack.builder().type(ItemTypes.IRON_AXE).build();
      var13[5] = ItemStack.builder().type(ItemTypes.FISHING_ROD).build();
      var13[(int)var0[0]] = ItemStack.builder().type(ItemTypes.TORCH).build();
      fd_1_319 = var13;
      var13 = new ItemStack[]{
         ItemStack.builder().type(ItemTypes.IRON_BOOTS).build(),
         ItemStack.builder().type(ItemTypes.LEATHER_BOOTS).build(),
         ItemStack.builder().type(ItemTypes.DIAMOND_BOOTS).build()
      };
      fd_2_321 = var13;
      var13 = new ItemStack[]{
         ItemStack.builder().type(ItemTypes.IRON_LEGGINGS).build(),
         ItemStack.builder().type(ItemTypes.DIAMOND_LEGGINGS).build(),
         ItemStack.builder().type(ItemTypes.LEATHER_LEGGINGS).build()
      };
      fd_9_320 = var13;
      var13 = new ItemStack[]{
         ItemStack.builder().type(ItemTypes.IRON_CHESTPLATE).build(),
         ItemStack.builder().type(ItemTypes.DIAMOND_CHESTPLATE).build(),
         ItemStack.builder().type(ItemTypes.LEATHER_CHESTPLATE).build()
      };
      fd_6_324 = var13;
      var13 = new ItemStack[]{
         ItemStack.builder().type(ItemTypes.DIAMOND_HELMET).build(),
         ItemStack.builder().type(ItemTypes.IRON_HELMET).build(),
         ItemStack.builder().type(ItemTypes.LEATHER_HELMET).build()
      };
      fd_4_322 = var13;
   }

   public static void m_6_935(Matrix[] var0) {
      fd_5_325 = var0;
   }

   public static Matrix[] m_6_936() {
      return fd_5_325;
   }
}
