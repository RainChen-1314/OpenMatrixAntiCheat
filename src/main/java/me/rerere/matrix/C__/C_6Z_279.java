package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.List;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.bb;
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import net.minecraft.server.v1_13_R2.AxisAlignedBB;
import net.minecraft.server.v1_13_R2.BlockPosition;
import net.minecraft.server.v1_13_R2.EntityPlayer;
import net.minecraft.server.v1_13_R2.IBlockData;
import net.minecraft.server.v1_13_R2.VoxelShape;
import net.minecraft.server.v1_13_R2.WorldServer;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_13_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_13_R2.block.CraftBlock;
import org.bukkit.craftbukkit.v1_13_R2.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_13_R2.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_13_R2.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;

/** @deprecated */
public class C_6Z_279 implements e {
   private static int[] fd_6_1072;
   private static final long a = aq.a(1852759717015194285L, -5814416480969516471L, MethodHandles.lookup().lookupClass()).a(273678433034601L);

   @NotNull
   public sb m_6_2253(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   public sb[] m_6_2254(long var1, @NotNull Block var3, @NotNull fb var4) {
      WorldServer var5 = ((CraftWorld)var3.getWorld()).getHandle();
      BlockPosition var6 = new BlockPosition(var3.getX(), var3.getY(), var3.getZ());
      IBlockData var7 = var5.getType(var6);
      VoxelShape var8 = var4 == fb.radius ? var7.getShape(var5, var6) : var7.getCollisionShape(var5, var6);
      List var9 = var8.d();
      sb[] var10 = new sb[var9.size()];
      int var11 = 0;

      for (AxisAlignedBB var13 : var9) {
         var10[var11++] = new sb(
            var3.getX() + var13.minX,
            var3.getY() + var13.minY,
            var3.getZ() + var13.minZ,
            var3.getX() + var13.maxX,
            var3.getY() + var13.maxY,
            var3.getZ() + var13.maxZ
         );
      }

      return var10;
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      return (float)var1.getAttribute(bb.radius.m_1_2526(new Object[0])).getValue();
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 116019390274997L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      return ((net.minecraft.server.v1_13_R2.Block)this.m_6_2256(var1, var4, (byte)var6)).n();
   }

   public boolean m_6_2255(World var1, int var2, int var3) {
      CraftWorld var4 = (CraftWorld)var1;
      WorldServer var5 = var4.getHandle();
      return var5.getChunkProvider().isLoaded(var2, var3);
   }

   @NotNull
   public Object m_6_2256(@NotNull Block var1, long var2, byte var4) {
      CraftBlock var5 = (CraftBlock)var1;
      return var5.getNMS().getBlock();
   }

   public float m_6_2257(@NotNull Player var1, long var2, @NotNull Block var4) {
      WorldServer var5 = ((CraftWorld)var4.getWorld()).getHandle();
      BlockPosition var6 = new BlockPosition(var4.getX(), var4.getY(), var4.getZ());
      IBlockData var7 = var5.getType(var6);
      return var7.getDamage(((CraftPlayer)var1).getHandle(), var5, var6);
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   public int m_6_2258(@NotNull ItemStack var1, LivingEntity var2, long var3) {
      net.minecraft.server.v1_13_R2.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.getItem().c(var5);
   }

   public boolean m_6_2259(@NotNull Entity var1) {
      return ((CraftEntity)var1).getHandle().onGround;
   }

   @NotNull
   public sb m_6_2260(long var1, @NotNull Entity var3) {
      CraftEntity var4 = (CraftEntity)var3;
      net.minecraft.server.v1_13_R2.Entity var5 = var4.getHandle();
      AxisAlignedBB var6 = var5.getBoundingBox();
      return new sb(var6.minX, var6.minY, var6.minZ, var6.maxX, var6.maxY, var6.maxZ);
   }

   public void m_6_2261(long var1, byte var3, @NotNull Player var4) {
      EntityPlayer var5 = ((CraftPlayer)var4).getHandle();
      var5.clearActiveItem();
   }

   public void m_6_2262(@NotNull Entity var1, boolean var2, long var3) {
      ((CraftEntity)var1).getHandle().onGround = var2;
   }

   public static void m_6_2263(int[] var0) {
      fd_6_1072 = var0;
   }

   public static int[] m_6_2264() {
      return fd_6_1072;
   }

   static {
      if (m_6_2264() == null) {
         m_6_2263(new int[3]);
      }
   }
}
