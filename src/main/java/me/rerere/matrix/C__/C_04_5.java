package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.List;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.Chunk;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.MobEffect;
import net.minecraft.server.v1_16_R3.MobEffectList;
import net.minecraft.server.v1_16_R3.VoxelShape;
import net.minecraft.server.v1_16_R3.WorldServer;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_16_R3.CraftChunk;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftLivingEntity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.BoundingBox;

public class C_04_5 implements e {
   private static Matrix[] fd_6_40;
   private static final long a = aq.a(8056243728083480083L, -3709351633122862125L, MethodHandles.lookup().lookupClass()).a(60084495035193L);

   public int m_6_135(long var1, @NotNull Player var3, @NotNull PotionEffectType var4) {
      EntityLiving var5 = ((CraftLivingEntity)var3).getHandle();
      MobEffect var6 = var5.getEffect(MobEffectList.fromId(var4.getId()));
      return var6 == null ? 0 : var6.getAmplifier() + 1;
   }

   public boolean m_6_136(@NotNull World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2, var3);
   }

   public float m_6_137(@NotNull Player var1, long var2, @NotNull Block var4) {
      WorldServer var5 = ((CraftWorld)var4.getWorld()).getHandle();
      BlockPosition var6 = new BlockPosition(var4.getX(), var4.getY(), var4.getZ());
      IBlockData var7 = var5.getType(var6);
      return var7.getDamage(((CraftPlayer)var1).getHandle(), var5, var6);
   }

   @NotNull
   public sb m_6_138(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   public void m_6_139(long var1, byte var3, @NotNull Player var4) {
      ((CraftPlayer)var4).getHandle().clearActiveItem();
   }

   public void m_6_140(@NotNull Entity var1, boolean var2, long var3) {
      ((CraftEntity)var1).getHandle().setOnGround(var2);
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      EntityHuman var2 = (EntityHuman)((CraftLivingEntity)var1).getHandle();
      return var2.dN();
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 74534501527952L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      return ((net.minecraft.server.v1_16_R3.Block)this.m_6_142(var1, var4, (byte)var6)).getFrictionFactor();
   }

   public boolean m_6_141(@NotNull Entity var1) {
      return ((CraftEntity)var1).getHandle().isOnGround();
   }

   @NotNull
   public Object m_6_142(@NotNull Block var1, long var2, byte var4) {
      Chunk var5 = ((CraftChunk)var1.getChunk()).getHandle();
      IBlockData var6 = var5.getType(new BlockPosition(var1.getX(), var1.getY(), var1.getZ()));
      return var6.getBlock();
   }

   @NotNull
   public sb m_6_143(long var1, @NotNull Entity var3) {
      CraftEntity var4 = (CraftEntity)var3;
      net.minecraft.server.v1_16_R3.Entity var5 = var4.getHandle();
      AxisAlignedBB var6 = var5.getBoundingBox();
      return var6 == null ? sb.m_6_R1(var3.getLocation()) : new sb(var6.minX, var6.minY, var6.minZ, var6.maxX, var6.maxY, var6.maxZ);
   }

   public int m_6_144(@NotNull ItemStack var1, LivingEntity var2, long var3) {
      net.minecraft.server.v1_16_R3.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.getItem().e_(var5);
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   public sb[] m_6_145(long var1, @NotNull Block var3, @NotNull fb var4) {
      WorldServer var5 = ((CraftWorld)var3.getWorld()).getHandle();
      BlockPosition var6 = new BlockPosition(var3.getX(), var3.getY(), var3.getZ());
      Chunk var7 = ((CraftChunk)var3.getChunk()).getHandle();
      IBlockData var8 = var7.getType(var6);
      VoxelShape var9 = var4 == fb.radius ? var8.getShape(var5, var6) : var8.getCollisionShape(var5, var6);
      List var10 = var9.d();
      sb[] var11 = new sb[var10.size()];
      int var12 = 0;

      for (AxisAlignedBB var14 : var10) {
         var11[var12++] = new sb(
            var3.getX() + var14.minX,
            var3.getY() + var14.minY,
            var3.getZ() + var14.minZ,
            var3.getX() + var14.maxX,
            var3.getY() + var14.maxY,
            var3.getZ() + var14.maxZ
         );
      }

      return var11;
   }

   public static void m_6_146(Matrix[] var0) {
      fd_6_40 = var0;
   }

   public static Matrix[] m_6_147() {
      return fd_6_40;
   }

   static {
      if (m_6_147() == null) {
         m_6_146(new Matrix[3]);
      }
   }
}
