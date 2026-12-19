package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.List;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.bb;
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import net.minecraft.server.v1_13_R1.AxisAlignedBB;
import net.minecraft.server.v1_13_R1.BlockPosition;
import net.minecraft.server.v1_13_R1.EntityPlayer;
import net.minecraft.server.v1_13_R1.IBlockData;
import net.minecraft.server.v1_13_R1.VoxelShape;
import net.minecraft.server.v1_13_R1.WorldServer;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_13_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_13_R1.block.CraftBlock;
import org.bukkit.craftbukkit.v1_13_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_13_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_13_R1.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/** @deprecated */
public class C_2__150 implements e {
   private static final long a = aq.a(4655835243891663699L, -1611121532343272063L, MethodHandles.lookup().lookupClass()).a(208732310878335L);

   public void m_6_1344(@NotNull Entity var1, boolean var2, long var3) {
      ((CraftEntity)var1).getHandle().onGround = var2;
   }

   @NotNull
   public sb m_6_1345(@NotNull Block var1) {
      CraftBlock var2 = (CraftBlock)var1;
      IBlockData var3 = var2.getNMS();
      net.minecraft.server.v1_13_R1.Block var4 = var3.getBlock();
      VoxelShape var5 = var3.g(((CraftWorld)var2.getWorld()).getHandle(), new BlockPosition(var1.getX(), var1.getY(), var1.getZ()));
      if (var5.b()) {
         return sb.m_6_R1(var1.getLocation());
      }

      AxisAlignedBB var6 = var5.a();
      Location var7 = var1.getLocation();
      return new sb(var7.getX() + var6.a, var7.getY() + var6.b, var7.getZ() + var6.c, var7.getX() + var6.d, var7.getY() + var6.e, var7.getZ() + var6.f);
   }

   public sb[] m_6_1346(long var1, @NotNull Block var3, @NotNull fb var4) {
      CraftBlock var5 = (CraftBlock)var3;
      IBlockData var6 = var5.getNMS();
      BlockPosition var7 = new BlockPosition(var3.getX(), var3.getY(), var3.getZ());
      WorldServer var8 = var5.getCraftWorld().getHandle();
      net.minecraft.server.v1_13_R1.Block var9 = var6.getBlock();
      VoxelShape var10 = var4 == fb.radius ? var6.g(var8, var7) : var6.h(var8, var7);
      if (var10.b()) {
         return new sb[]{sb.m_6_R1(var3.getLocation())};
      }

      List var11 = var10.d();
      sb[] var12 = new sb[var11.size()];
      int var13 = 0;

      for (AxisAlignedBB var15 : var11) {
         var12[var13++] = new sb(
            var3.getX() + var15.a, var3.getY() + var15.b, var3.getZ() + var15.c, var3.getX() + var15.d, var3.getY() + var15.e, var3.getZ() + var15.f
         );
      }

      return var12;
   }

   public boolean m_6_1347(World var1, int var2, int var3) {
      CraftWorld var4 = (CraftWorld)var1;
      WorldServer var5 = var4.getHandle();
      return var5.getChunkProviderServer().isLoaded(var2, var3);
   }

   public int m_6_1348(@NotNull ItemStack var1, LivingEntity var2, long var3) {
      net.minecraft.server.v1_13_R1.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.getItem().c(var5);
   }

   @NotNull
   public sb m_6_1349(long var1, @NotNull Entity var3) {
      CraftEntity var4 = (CraftEntity)var3;
      net.minecraft.server.v1_13_R1.Entity var5 = var4.getHandle();
      AxisAlignedBB var6 = var5.getBoundingBox();
      return var6 == null ? sb.m_6_R1(var3.getLocation()) : new sb(var6.a, var6.b, var6.c, var6.d, var6.e, var6.f);
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      return (float)var1.getAttribute(bb.radius.m_1_2526(new Object[0])).getValue();
   }

   public void m_6_1350(long var1, byte var3, @NotNull Player var4) {
      EntityPlayer var5 = ((CraftPlayer)var4).getHandle();
      var5.clearActiveItem();
   }

   @NotNull
   public Object m_6_1351(@NotNull Block var1, long var2, byte var4) {
      CraftBlock var5 = (CraftBlock)var1;
      return var5.getNMS().getBlock();
   }

   public float m_6_1352(@NotNull Player var1, long var2, @NotNull Block var4) {
      CraftBlock var5 = (CraftBlock)var4;
      IBlockData var6 = var5.getNMS();
      BlockPosition var7 = new BlockPosition(var4.getX(), var4.getY(), var4.getZ());
      WorldServer var8 = var5.getCraftWorld().getHandle();
      return var6.getDamage(((CraftPlayer)var1).getHandle(), var8, var7);
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 79146189806618L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      return ((net.minecraft.server.v1_13_R1.Block)this.m_6_1351(var1, var4, (byte)var6)).n();
   }

   public boolean m_6_1353(@NotNull Entity var1) {
      return ((CraftEntity)var1).getHandle().onGround;
   }
}
