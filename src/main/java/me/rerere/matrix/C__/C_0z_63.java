package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.List;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import net.minecraft.server.v1_16_R2.AxisAlignedBB;
import net.minecraft.server.v1_16_R2.BlockPosition;
import net.minecraft.server.v1_16_R2.EntityHuman;
import net.minecraft.server.v1_16_R2.IBlockData;
import net.minecraft.server.v1_16_R2.VoxelShape;
import net.minecraft.server.v1_16_R2.WorldServer;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_16_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_16_R2.block.CraftBlock;
import org.bukkit.craftbukkit.v1_16_R2.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_16_R2.entity.CraftLivingEntity;
import org.bukkit.craftbukkit.v1_16_R2.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_16_R2.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;

/** @deprecated */
public class C_0z_63 implements e {
   private static final long a = aq.a(-3057856713827890451L, 3477895458656653877L, MethodHandles.lookup().lookupClass()).a(152914665810116L);

   @NotNull
   public sb m_6_587(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   public void m_6_588(@NotNull Entity var1, boolean var2, long var3) {
      ((CraftEntity)var1).getHandle().setOnGround(var2);
   }

   public boolean m_6_589(@NotNull Entity var1) {
      return ((CraftEntity)var1).getHandle().isOnGround();
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 128412107219569L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      return ((net.minecraft.server.v1_16_R2.Block)this.m_6_593(var1, var4, (byte)var6)).getFrictionFactor();
   }

   @NotNull
   public sb m_6_590(long var1, @NotNull Entity var3) {
      CraftEntity var4 = (CraftEntity)var3;
      net.minecraft.server.v1_16_R2.Entity var5 = var4.getHandle();
      AxisAlignedBB var6 = var5.getBoundingBox();
      return var6 == null ? sb.m_6_R1(var3.getLocation()) : new sb(var6.minX, var6.minY, var6.minZ, var6.maxX, var6.maxY, var6.maxZ);
   }

   public void m_6_591(long var1, byte var3, @NotNull Player var4) {
      ((CraftPlayer)var4).getHandle().clearActiveItem();
   }

   public sb[] m_6_592(long var1, @NotNull Block var3, @NotNull fb var4) {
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

   @NotNull
   public Object m_6_593(@NotNull Block var1, long var2, byte var4) {
      CraftBlock var5 = (CraftBlock)var1;
      return var5.getNMS().getBlock();
   }

   public int m_6_594(@NotNull ItemStack var1, LivingEntity var2, long var3) {
      net.minecraft.server.v1_16_R2.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.getItem().e_(var5);
   }

   public float m_6_595(@NotNull Player var1, long var2, @NotNull Block var4) {
      WorldServer var5 = ((CraftWorld)var4.getWorld()).getHandle();
      BlockPosition var6 = new BlockPosition(var4.getX(), var4.getY(), var4.getZ());
      IBlockData var7 = var5.getType(var6);
      return var7.getDamage(((CraftPlayer)var1).getHandle(), var5, var6);
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   public boolean m_6_596(@NotNull World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2, var3);
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      EntityHuman var2 = (EntityHuman)((CraftLivingEntity)var1).getHandle();
      return var2.dM();
   }
}
