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
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.Chunk;
import net.minecraft.server.v1_8_R3.EntityHuman;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.IBlockData;
import net.minecraft.server.v1_8_R3.MobEffect;
import net.minecraft.server.v1_8_R3.MobEffectList;
import net.minecraft.server.v1_8_R3.MovingObjectPosition;
import net.minecraft.server.v1_8_R3.Vec3D;
import net.minecraft.server.v1_8_R3.WorldServer;
import net.minecraft.server.v1_8_R3.MovingObjectPosition.EnumMovingObjectType;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_8_R3.CraftChunk;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftMagicNumbers;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

public class C_2d_154 implements e {
   private static Material[] fd_6_506;
   private static Matrix[] fd_2_507;
   private static final long a = aq.a(8484398250090325754L, 7135191144454872344L, MethodHandles.lookup().lookupClass()).a(70217748819904L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   public C_2d_154() {
      long var1 = a ^ 113975639215627L;
      super();
      Field var3 = null;

      try {
         var3 = Material.class.getDeclaredField(a_.c(Material.class, b(25734, 8905996401924322285L ^ var1)));
         var3.setAccessible(true);
         fd_6_506 = (Material[])var3.get(null);
      } catch (NoSuchFieldException | IllegalAccessException var5) {
         Matrix.h(b(2106, 2607440043494268752L ^ var1));
      }
   }

   public void m_6_1385(@NotNull Entity var1, boolean var2, long var3) {
      CraftEntity var5 = (CraftEntity)var1;
      var5.getHandle().onGround = var2;
   }

   public int m_6_1386(@NotNull ItemStack var1, @NotNull LivingEntity var2, long var3) {
      net.minecraft.server.v1_8_R3.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.getItem().d(var5);
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 102598158549512L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      net.minecraft.server.v1_8_R3.Block var7 = (net.minecraft.server.v1_8_R3.Block)this.m_6_1388(var1, var4, (byte)var6);
      return var7.frictionFactor;
   }

   @Nullable
   public C_6E_258 m_6_1387(@NotNull World var1, @NotNull Vector var2, @NotNull Vector var3, double var4) {
      Vec3D var6 = new Vec3D(var2.getX(), var2.getY(), var2.getZ());
      Vector var7 = var2.clone().add(var3.clone().normalize().multiply(var4));
      Vec3D var8 = new Vec3D(var7.getX(), var7.getY(), var7.getZ());
      MovingObjectPosition var9 = ((CraftWorld)var1).getHandle().rayTrace(var6, var8);
      if (var9 != null && var9.type != EnumMovingObjectType.MISS) {
         net.minecraft.server.v1_8_R3.Entity var10 = var9.entity;
         return new C_6E_258(
            new Vector(var9.pos.a, var9.pos.b, var9.pos.c),
            var1.getBlockAt(var9.a().getX(), var9.a().getY(), var9.a().getZ()),
            var10 == null ? null : var10.getBukkitEntity(),
            m_6_R1(new Object[]{var9.direction})
         );
      } else {
         return null;
      }
   }

   @NotNull
   public Object m_6_1388(@NotNull Block var1, long var2, byte var4) {
      return CraftMagicNumbers.getBlock(var1);
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      EntityHuman var2 = (EntityHuman)((CraftEntity)var1).getHandle();
      return var2.bI();
   }

   public void m_6_1389(long var1, byte var3, @NotNull Player var4) {
      EntityPlayer var5 = ((CraftPlayer)var4).getHandle();
      var5.bV();
   }

   public boolean m_6_1390(@NotNull World var1, int var2, int var3) {
      CraftWorld var4 = (CraftWorld)var1;
      WorldServer var5 = var4.getHandle();
      return var5.getChunkIfLoaded(var2, var3) != null;
   }

   @NotNull
   public sb m_6_1391(@NotNull Block var1) {
      CraftWorld var2 = (CraftWorld)var1.getWorld();
      net.minecraft.server.v1_8_R3.Block var3 = CraftMagicNumbers.getBlock(var1);
      BlockPosition var4 = new BlockPosition(var1.getX(), var1.getY(), var1.getZ());
      IBlockData var5 = var2.getHandle().getType(var4);
      AxisAlignedBB var6 = var3.a(var2.getHandle(), var4, var5);
      return var6 == null ? sb.m_6_R1(var1.getLocation()) : new sb(var6.a, var6.b, var6.c, var6.d, var6.e, var6.f);
   }

   /** @deprecated */
   @Nullable
   public static Material m_6_R0(Object[] var0) {
      int var1 = (Integer)var0[0];
      return fd_6_506.length > var1 && var1 >= 0 ? fd_6_506[var1] : null;
   }

   @NotNull
   public sb m_6_1394(long var1, @NotNull Entity var3) {
      CraftEntity var4 = (CraftEntity)var3;
      net.minecraft.server.v1_8_R3.Entity var5 = var4.getHandle();
      AxisAlignedBB var6 = var5.getBoundingBox();
      return var6 == null ? sb.m_6_R1(var3.getLocation()) : new sb(var6.a, var6.b, var6.c, var6.d, var6.e, var6.f);
   }

   public float m_6_1395(@NotNull Player var1, long var2, @NotNull Block var4) {
      long var5 = (var2 ^ 6393779163257L) >>> 8;
      int var7 = (int)((var2 ^ 6393779163257L) << 56 >>> 56);
      net.minecraft.server.v1_8_R3.Block var8 = (net.minecraft.server.v1_8_R3.Block)this.m_6_1388(var4, var5, (byte)var7);
      return var8.getDamage(
         ((CraftPlayer)var1).getHandle(), ((CraftWorld)var1.getWorld()).getHandle(), new BlockPosition(var4.getX(), var4.getY(), var4.getZ())
      );
   }

   public int m_6_1396(long var1, @NotNull Player var3, @NotNull PotionEffectType var4) {
      EntityPlayer var5 = ((CraftPlayer)var3).getHandle();
      MobEffect var6 = var5.getEffect(MobEffectList.byId[var4.getId()]);
      return var6 == null ? 0 : var6.getAmplifier() + 1;
   }

   @Override
   public boolean h(@NotNull Player var1) {
      CraftEntity var2 = (CraftEntity)var1;
      EntityHuman var3 = (EntityHuman)var2.getHandle();
      return var3.bS();
   }

   public boolean m_6_1397(@NotNull Entity var1) {
      CraftEntity var2 = (CraftEntity)var1;
      return var2.getHandle().onGround;
   }

   public sb[] m_6_1398(long var1, @NotNull Block var3, @NotNull fb var4) {
      CraftWorld var5 = (CraftWorld)var3.getWorld();
      Chunk var6 = ((CraftChunk)var3.getChunk()).getHandle();
      BlockPosition var7 = new BlockPosition(var3.getX(), var3.getY(), var3.getZ());
      IBlockData var8 = var6.getBlockData(var7);
      net.minecraft.server.v1_8_R3.Block var9 = var8.getBlock();
      if (var4 != fb.angle) {
         if (var4 == fb.radius) {
            var9.updateShape(var5.getHandle(), var7);
            sb var15 = new sb(var9.B(), var9.D(), var9.F(), var9.C(), var9.E(), var9.G());
            double var10001 = var3.getX();
            Object[] var10005 = new Object[]{null, null, (double)var3.getZ()};
            var10005[1] = (double)var3.getY();
            var10005[0] = var10001;
            var15.m_1_R1(var10005);
            return new sb[]{var15};
         } else {
            return new sb[0];
         }
      } else {
         ArrayList var10 = new ArrayList();
         AxisAlignedBB var11 = AxisAlignedBB.a(var3.getX(), var3.getY(), var3.getZ(), var3.getX() + 1, var3.getY() + 1, var3.getZ() + 1);
         var9.a(var5.getHandle(), var7, var8, var11, var10, null);
         sb[] var12 = new sb[var10.size()];

         for (int var13 = 0; var13 < var10.size(); var13++) {
            AxisAlignedBB var14 = (AxisAlignedBB)var10.get(var13);
            var12[var13] = new sb(var14.a, var14.b, var14.c, var14.d, var14.e, var14.f);
         }

         return var12;
      }
   }

   public static void m_6_1399(Matrix[] var0) {
      fd_2_507 = var0;
   }

   public static Matrix[] m_6_1400() {
      return fd_2_507;
   }

   static {
      Matrix[] var10000 = new Matrix[4];
      m_6_1399(var10000);
      long var0 = a ^ 94041114799709L;
      Cipher var2;
      Cipher var12 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var12.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "6QPW\u009f`cé\u008d\u0091%>\u0002úÏæ@'ðü¸\u001a\u008dßúø\u00adaí°\u0002CÑÅ\u0080¤Ê\u000eR$\u0010FÂK\u0099\u0015ÜèÑì~v®; «\fKdF\u0085\u0006$ÌtTÀq\u008e&8\u0083Uw\u0015NÉÉeH\f";
      int var8 = "6QPW\u009f`cé\u008d\u0091%>\u0002úÏæ@'ðü¸\u001a\u008dßúø\u00adaí°\u0002CÑÅ\u0080¤Ê\u000eR$\u0010FÂK\u0099\u0015ÜèÑì~v®; «\fKdF\u0085\u0006$ÌtTÀq\u008e&8\u0083Uw\u0015NÉÉeH\f"
         .length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var14 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var14;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4676;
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
            throw new RuntimeException("me/rerere/matrix/_/2d", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2d" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
