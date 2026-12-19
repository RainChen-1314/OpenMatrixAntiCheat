package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.a_;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.bb;
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.Chunk;
import net.minecraft.server.v1_12_R1.ChunkProviderServer;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.IBlockData;
import net.minecraft.server.v1_12_R1.MobEffect;
import net.minecraft.server.v1_12_R1.MobEffectList;
import net.minecraft.server.v1_12_R1.MovingObjectPosition;
import net.minecraft.server.v1_12_R1.Vec3D;
import net.minecraft.server.v1_12_R1.WorldServer;
import net.minecraft.server.v1_12_R1.MovingObjectPosition.EnumMovingObjectType;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftLivingEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

public class C_7_307 implements e {
   private static Material[] fd_6_1143;
   private static final long a = aq.a(6135925354121674829L, 8115819089393150804L, MethodHandles.lookup().lookupClass()).a(262797978321620L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   public boolean m_6_2429(@NotNull Entity var1) {
      return ((CraftEntity)var1).getHandle().onGround;
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   @NotNull
   public sb m_6_2430(@NotNull Block var1) {
      WorldServer var2 = ((CraftWorld)var1.getWorld()).getHandle();
      BlockPosition var3 = new BlockPosition(var1.getX(), var1.getY(), var1.getZ());
      IBlockData var4 = var2.getType(var3);
      AxisAlignedBB var5 = var4.e(var2, var3).a(var3);
      return var5 == null ? sb.m_6_R1(var1.getLocation()) : new sb(var5.a, var5.b, var5.c, var5.d, var5.e, var5.f);
   }

   public void m_6_2431(@NotNull Entity var1, boolean var2, long var3) {
      ((CraftEntity)var1).getHandle().onGround = var2;
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      return (float)var1.getAttribute(bb.radius.m_1_2526(new Object[0])).getValue();
   }

   @Nullable
   public C_6E_258 m_6_2433(@NotNull World var1, @NotNull Vector var2, @NotNull Vector var3, double var4) {
      Vec3D var6 = new Vec3D(var2.getX(), var2.getY(), var2.getZ());
      Vector var7 = var2.clone().add(var3.clone().normalize().multiply(var4));
      Vec3D var8 = new Vec3D(var7.getX(), var7.getY(), var7.getZ());
      MovingObjectPosition var9 = ((CraftWorld)var1).getHandle().rayTrace(var6, var8);
      if (var9 != null && var9.type != EnumMovingObjectType.MISS) {
         net.minecraft.server.v1_12_R1.Entity var10 = var9.entity;
         return new C_6E_258(
            new Vector(var9.pos.x, var9.pos.y, var9.pos.z),
            var1.getBlockAt(var9.a().getX(), var9.a().getY(), var9.a().getZ()),
            var10 == null ? null : var10.getBukkitEntity(),
            m_6_R0(new Object[]{var9.direction})
         );
      } else {
         return null;
      }
   }

   public C_7_307() {
      long var1 = a ^ 32631264343680L;
      super();
      Field var3 = null;

      try {
         var3 = Material.class.getDeclaredField(a_.c(Material.class, b(29023, 7543608732782679966L ^ var1)));
         var3.setAccessible(true);
         fd_6_1143 = (Material[])var3.get(null);
      } catch (NoSuchFieldException | IllegalAccessException var5) {
         Matrix.h(b(15402, 1163761665047567082L ^ var1));
      }
   }

   public boolean m_6_2436(World var1, int var2, int var3) {
      CraftWorld var4 = (CraftWorld)var1;
      WorldServer var5 = var4.getHandle();
      return var5.getChunkProviderServer().isLoaded(var2, var3);
   }

   public float m_6_2438(@NotNull Player var1, long var2, @NotNull Block var4) {
      WorldServer var5 = ((CraftWorld)var4.getWorld()).getHandle();
      BlockPosition var6 = new BlockPosition(var4.getX(), var4.getY(), var4.getZ());
      IBlockData var7 = var5.getType(var6);
      return var7.a(((CraftPlayer)var1).getHandle(), var5, var6);
   }

   @NotNull
   public Object m_6_2439(@NotNull Block var1, long var2, byte var4) {
      WorldServer var5 = ((CraftWorld)var1.getWorld()).getHandle();
      ChunkProviderServer var6 = var5.getChunkProviderServer();
      int var7 = var1.getX();
      int var8 = var1.getY();
      int var9 = var1.getZ();
      Chunk var10 = var6.getChunkIfLoaded(var1.getX() >> 4, var1.getZ() >> 4);
      return var10 == null ? Material.AIR : var10.getBlockData(new BlockPosition(var7, var8, var9)).getBlock();
   }

   public sb[] m_6_2440(long var1, @NotNull Block var3, @NotNull fb var4) {
      WorldServer var5 = ((CraftWorld)var3.getWorld()).getHandle();
      ChunkProviderServer var6 = var5.getChunkProviderServer();
      Chunk var7 = var6.getChunkIfLoaded(var3.getX() >> 4, var3.getZ() >> 4);
      BlockPosition var8 = new BlockPosition(var3.getX(), var3.getY(), var3.getZ());
      IBlockData var9 = var7.getBlockData(var8);
      net.minecraft.server.v1_12_R1.Block var10 = var9.getBlock();
      if (var4 == fb.radius) {
         if (var10.a(var9, false)) {
            AxisAlignedBB var16 = var9.e(var5, var8);
            sb var17 = new sb(var16.a, var16.b, var16.c, var16.d, var16.e, var16.f);
            double var10001 = var3.getX();
            Object[] var10005 = new Object[]{null, null, (double)var3.getZ()};
            var10005[1] = (double)var3.getY();
            var10005[0] = var10001;
            var17.m_1_R1(var10005);
            return new sb[]{var17};
         } else {
            return new sb[0];
         }
      } else {
         if (var4 != fb.angle) {
            return new sb[0];
         }

         ArrayList var11 = new ArrayList();
         AxisAlignedBB var12 = new AxisAlignedBB(var8);
         var9.a(var5, var8, var12, var11, null, false);
         sb[] var13 = new sb[var11.size()];

         for (int var14 = 0; var14 < var11.size(); var14++) {
            AxisAlignedBB var15 = (AxisAlignedBB)var11.get(var14);
            var13[var14] = new sb(var15.a, var15.b, var15.c, var15.d, var15.e, var15.f);
         }

         return var13;
      }
   }

   @NotNull
   public sb m_6_2441(long var1, @NotNull Entity var3) {
      CraftEntity var4 = (CraftEntity)var3;
      net.minecraft.server.v1_12_R1.Entity var5 = var4.getHandle();
      AxisAlignedBB var6 = var5.getBoundingBox();
      return var6 == null ? sb.m_6_R1(var3.getLocation()) : new sb(var6.a, var6.b, var6.c, var6.d, var6.e, var6.f);
   }

   public void m_6_2442(long var1, byte var3, @NotNull Player var4) {
      EntityPlayer var5 = ((CraftPlayer)var4).getHandle();
      var5.clearActiveItem();
   }

   public int m_6_2443(long var1, @NotNull Player var3, @NotNull PotionEffectType var4) {
      CraftLivingEntity var5 = (CraftLivingEntity)var3;
      EntityLiving var6 = var5.getHandle();
      MobEffect var7 = var6.getEffect(MobEffectList.fromId(var4.getId()));
      return var7 == null ? 0 : var7.getAmplifier() + 1;
   }

   public int m_6_2444(@NotNull ItemStack var1, LivingEntity var2, long var3) {
      net.minecraft.server.v1_12_R1.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.getItem().e(var5);
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 85900390756953L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      return ((net.minecraft.server.v1_12_R1.Block)this.m_6_2439(var1, var4, (byte)var6)).frictionFactor;
   }

   /** @deprecated */
   public static Material m_6_R1(Object[] var0) {
      int var1 = (Integer)var0[0];
      return fd_6_1143.length > var1 && var1 >= 0 ? fd_6_1143[var1] : null;
   }

   static {
      long var0 = a ^ 40138883566365L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "ÌAQÄ\u0094`a=üzfLâ\u0018økÄRð¥\u001eÓ\ngé\u008d6\rRµ[\u008et\u0018*6Ò4ãÇIdÆ[$\u0082ECµOdÕÀ\u009d\u007f\u0095\u0004X\u00ad\u0013±Ô:\u0086\u0010î¾\u0003\u0006\u0099·!²\u0080íJDÜ\u0080¦]";
      int var8 = "ÌAQÄ\u0094`a=üzfLâ\u0018økÄRð¥\u001eÓ\ngé\u008d6\rRµ[\u008et\u0018*6Ò4ãÇIdÆ[$\u0082ECµOdÕÀ\u009d\u007f\u0095\u0004X\u00ad\u0013±Ô:\u0086\u0010î¾\u0003\u0006\u0099·!²\u0080íJDÜ\u0080¦]"
         .length();
      char var5 = '@';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            f = var9;
            g = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27445;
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
            throw new RuntimeException("me/rerere/matrix/_/7", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
