package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.a_;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.bb;
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.qc;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.bukkit.World;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_19_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_19_R1.block.CraftBlock;
import org.bukkit.craftbukkit.v1_19_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_19_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_19_R1.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class C_2g_157 implements e {
   @NotNull
   private final MethodHandle fd_4_525;
   @NotNull
   private final MethodHandle fd_1_526;
   @NotNull
   private final MethodHandle fd_2_527;
   @NotNull
   private final MethodHandle fd_8_528;
   @NotNull
   private final MethodHandle fd_0_529;
   @NotNull
   private final MethodHandle fd_6_530;
   @NotNull
   private final MethodHandle fd_5_531;
   @NotNull
   private final MethodHandle fd_9_532;
   private static String fd_7_533;
   private static final long a = aq.a(-513415386241414703L, -3556374941768027599L, MethodHandles.lookup().lookupClass()).a(140903168155490L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   @Override
   public float h(@NotNull LivingEntity var1) {
      AttributeInstance var10000 = var1.getAttribute(bb.radius.m_1_2526(new Object[0]));
      Intrinsics.checkNotNull(var10000);
      return (float)var10000.getValue();
   }

   public boolean m_6_1426(@NotNull World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2, var3);
   }

   public float m_6_1427(@NotNull Player var1, long var2, @NotNull Block var4) {
      return var4.getBreakSpeed(var1);
   }

   @NotNull
   public sb m_6_1428(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   @NotNull
   public sb m_6_1429(long var1, @NotNull Entity var3) {
      BoundingBox var4 = var3.getBoundingBox();
      return new sb(var4.getMinX(), var4.getMinY(), var4.getMinZ(), var4.getMaxX(), var4.getMaxY(), var4.getMaxZ());
   }

   @Nullable
   public C_6E_258 m_6_1430(@NotNull World var1, @NotNull Vector var2, @NotNull Vector var3, double var4) {
      RayTraceResult var10000 = var1.rayTraceBlocks(var2.toLocation(var1), var3, var4);
      if (var10000 == null) {
         return null;
      }

      RayTraceResult var6 = var10000;
      return new C_6E_258(var6.getHitPosition(), var6.getHitBlock(), var6.getHitEntity(), var6.getHitBlockFace());
   }

   public boolean m_6_1431(@NotNull Entity var1) {
      return var1.isOnGround();
   }

   public int m_6_1432(@NotNull ItemStack var1, @NotNull LivingEntity var2, long var3) {
      net.minecraft.world.item.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.c().b(var5);
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 40214523328138L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      Object var7 = this.m_6_1433(var1, var4, (byte)var6);
      return (float)this.fd_0_529.invoke((Object)var7);
   }

   @NotNull
   public Object m_6_1433(@NotNull Block var1, long var2, byte var4) {
      long var5 = var2 << 8 | (long)var4 << 56 >>> 56;
      Intrinsics.checkNotNull(var1, b(31666, 5444073649870317602L ^ var5));
      CraftBlock var7 = (CraftBlock)var1;
      return (Object)this.fd_8_528.invoke((IBlockData)var7.getNMS());
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   public C_2g_157() {
      long var1 = a ^ 134236630389164L;
      long var3 = var1 ^ 8636734467663L;
      super();
      Class var10001 = qc.m_2_3322(var3, b(19040, 2226016397834721331L ^ var1));
      Class[] var10004 = new Class[0];
      this.fd_5_531 = qc.h(var10001.getDeclaredMethod(a_.b("A", var10001, var10004), var10004));
      var10001 = qc.m_2_3322(var3, b(32333, 590338916225494032L ^ var1));
      Class[] var5 = new Class[]{int.class, int.class, int.class};
      this.fd_1_526 = qc.m_6_3316(var10001.getDeclaredConstructor(var5));
      Method[] var13 = qc.m_2_3322(var3, b(1977, 3993350272430364140L ^ var1)).getDeclaredMethods();
      C_2g_157 var12 = this;
      boolean var6 = false;
      int var7 = 0;

      for (int var8 = var13.length; var7 < var8; var7++) {
         Method var9 = var13[var7];
         Method var10 = var9;
         boolean var11 = false;
         if (Intrinsics.areEqual(var10.getName(), b(262, 8852555080861340498L ^ var1))) {
            var12.fd_2_527 = qc.h(var9);
            Method[] var14 = qc.m_2_3322(var3, b(25302, 4188062002521288839L ^ var1)).getDeclaredMethods();
            var12 = this;
            var6 = false;
            var7 = 0;

            for (int var24 = var14.length; var7 < var24; var7++) {
               var9 = var14[var7];
               var10 = var9;
               var11 = false;
               if (Intrinsics.areEqual(var10.getName(), "j") && var10.getParameterCount() == 2) {
                  var12.fd_6_530 = qc.h(var9);
                  Method[] var15 = qc.m_2_3322(var3, b(26748, 8118625665353562668L ^ var1)).getDeclaredMethods();
                  var12 = this;
                  var6 = false;
                  var7 = 0;

                  for (int var25 = var15.length; var7 < var25; var7++) {
                     var9 = var15[var7];
                     var10 = var9;
                     var11 = false;
                     if (Intrinsics.areEqual(var10.getName(), "k") && var10.getParameterCount() == 2) {
                        var12.fd_9_532 = qc.h(var9);
                        var10001 = qc.m_2_3322(var3, b(26748, 8118625665353562668L ^ var1));
                        var10004 = new Class[0];
                        this.fd_8_528 = qc.h(var10001.getDeclaredMethod(a_.b("b", var10001, var10004), var10004));
                        var10001 = qc.m_2_3322(var3, b(14288, 6041625255355639179L ^ var1));
                        var5 = new Class[]{boolean.class};
                        this.fd_4_525 = qc.h(var10001.getDeclaredMethod(a_.b("c", var10001, var5), var5));
                        Method[] var17 = qc.m_2_3322(var3, b(12880, 864959819039924239L ^ var1)).getDeclaredMethods();
                        var12 = this;
                        var6 = false;
                        var7 = 0;

                        for (int var26 = var17.length; var7 < var26; var7++) {
                           var9 = var17[var7];
                           var10 = var9;
                           var11 = false;
                           if (Intrinsics.areEqual(var10.getName(), "h") && Intrinsics.areEqual(var10.getReturnType(), float.class)) {
                              var12.fd_0_529 = qc.h(var9);
                              return;
                           }
                        }

                        throw new NoSuchElementException(b(23123, 7682772223324915717L ^ var1));
                     }
                  }

                  throw new NoSuchElementException(b(23123, 7682772223324915717L ^ var1));
               }
            }

            throw new NoSuchElementException(b(23123, 7682772223324915717L ^ var1));
         }
      }

      throw new NoSuchElementException(b(22771, 5008306475427760801L ^ var1));
   }

   @NotNull
   public sb[] m_6_1434(long var1, @NotNull Block var3, @NotNull fb var4) {
      World var10000 = var3.getWorld();
      Intrinsics.checkNotNull(var10000, b(4866, 3699791900665770977L ^ var1));
      WorldServer var5 = ((CraftWorld)var10000).getHandle();
      Object var6 = (Object)this.fd_1_526.invoke((int)var3.getX(), (int)var3.getY(), (int)var3.getZ());
      Object var7 = (Object)this.fd_2_527.invoke((WorldServer)var5, (Object)var6);
      VoxelShape var8 = var4 == fb.radius
         ? (VoxelShape)this.fd_6_530.invoke((Object)var7, (WorldServer)var5, (Object)var6)
         : (VoxelShape)this.fd_9_532.invoke((Object)var7, (WorldServer)var5, (Object)var6);
      List var9 = var8.d();
      sb[] var10 = new sb[var9.size()];
      int var11 = 0;

      for (AxisAlignedBB var13 : var9) {
         var10[var11++] = new sb(
            var3.getX() + var13.a, var3.getY() + var13.b, var3.getZ() + var13.c, var3.getX() + var13.d, var3.getY() + var13.e, var3.getZ() + var13.f
         );
      }

      return var10;
   }

   public void m_6_1435(long var1, byte var3, @NotNull Player var4) {
      long var5 = var1 << 8 | (long)var3 << 56 >>> 56;
      Intrinsics.checkNotNull(var4, b(13425, 1687075422161428894L ^ var5));
      EntityPlayer var7 = ((CraftPlayer)var4).getHandle();
      this.fd_5_531.invoke((EntityPlayer)var7);
   }

   public void m_6_1436(@NotNull Entity var1, boolean var2, long var3) {
      MethodHandle var10000 = this.fd_4_525;
      Intrinsics.checkNotNull(var1, b(3681, 2259417338329312108L ^ var3));
      var10000.invoke((net.minecraft.world.entity.Entity)((CraftEntity)var1).getHandle(), (boolean)var2);
   }

   public static void m_6_1437(String var0) {
      fd_7_533 = var0;
   }

   public static String m_6_1438() {
      return fd_7_533;
   }

   static {
      m_6_1437(null);
      long var0 = a ^ 74535025394414L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[14];
      int var7 = 0;
      String var6 = "Wìòø\u001b°\fr.º´iJ\u00107\u0097g\u0004\u0081¤!&)ÊB\u0092ákÞ\t'®&·7Sip¯ð*\u001cE\u0007*i2Çq\u008da\u0086¤oâ³¬\u001c\u009dL\u0084J>n\u0017\u0004µ¦À\u008c\u0015¨\u001f2\u0082ÔA\u009eÞ\u0007T;ÉíA25©\u0080ä&=\u000bA]¢ÏOÝ½/wèÿð~SÀKØª¿æ±·¾\u0002Á%,¹÷îXn9Ôu;\rb\u0091YÝå\u0096NÜá?\u0014l¥VS\u0088'@Mldå\u0099»féð~â\u0085ZÓ2dÑî4\u0090n\u0004U-<È\u0088Ì\u00060\u0013¯i\u0013\u0083¿\u0005U©\u008c\u0001\u0006Â\u009e©1\u0082¤èd\u0017;â\u009e8\t\t\u0088\u0002¥\u0087?\u009f\u0007\u0019\n\u001e\u009c\u001f\u0010Í«®^\u0084\ntË\u0087\"àõß\\F\u009e0©ý\u0092}|Î¹âîy\u0086]NNe\u0016\u0086\u0005©\u0099²\u0014\u0095¾Ý8\u000ej1$lD¡Z¦÷\u0011Ù°ZÛ\u0002¬\u0006c\t\u0011*X½y\u0089WD\u009a\u001e\u0004ãB\né\u0007I\u008av\u0010/\u000e¶\u0095Ø\f]\u009bWÍ¨³¨=\u009bu\u008f&\u0087=Áf\u0090Ö\bÌ\u009eäûãKl½À|(¸Bi×Ñ{0Þ*\u0085a§Q\u0093[\u0090ø±H\u0082.\u0091ö\u007fÄN6\u0082\u0010/ãÝ6\u009a*0\u0084\tàÑÜ\u0000\u000b\u008e^ØcÍe\u0014³âq qp\u001d5EG²\tÜZ\u001c¢\u0010ùÈ\fÔìN!Eua\u008e=Ñ\u0096.ú\u0002PéK\u001c\u009dË©âPý¨Á¤Þi´\u0096é\u0018³ãÔ\u008bÔ&\u009d¢\r+v\u0002§Än\u0089øv\u0085.çÉ6\u009c\u009c)¿¶U\"Á¤\b¢{\u0097\u000b\u000fÌ\u0095úKÆ,ÈÄhÁË 6\u0002M^¾\u0014Â.X:QíHü¥ÔÑe\u008d\u009cÛ\u001dJ6\u0000K¨\u0091ñG¿\u0006\u0092æõ\u0096óú\u0091=³z^\u008c\u00adF¬Ý¬\u0080bâ·ù\u0097ì\u008cÑ0\thÓÒo\f\u009eKµ\u0001±°°Z¸1³2\u0005\u0016ODô§Â\n\u0088{F\u0094-1IC¸Â\u0086êÕ<ö\u0097+äeêe¢e\u0003ÀX\u009a1.\u001d\u0018äX³-Þ\f¯4\t\u008c\u0094¦¹R»;Ó6Ê@N*é\u0002¤\"í\u0095j\u000eä\u007f\u0006Ç\u0011õ|Ù'ó\u007f\u0099aÖjWÔ\u008a}û¯R\u0098Ø0ÿ\u0006\u0015-½!\u0092C \u009añzcoìIô¬]¨/¿Ö2\u0086¬â¬^±°ª.¦¯Æ'\u0080\u0084 E åaå\u0097\t\u000b¾7¦(ÉÈà3\u009aNe\u0018=\u0098õ¢\u0013ôR\u000f'Á[ñ£k\u001buÇp\u0003\u0082&P+\u0094ßNM\u001bÍ\u0012¦N\u0080ûXX\u0016\u008b¥ýÞ\u0090\u0010\tx\u0098\u0003©\u0012à5/\u0016® ,êÑåÎ0ÆéÀ«+5ß9_¥\u0087®\u001fùÏ\u0085\u0081\u0098`ñ\u008bº\u000eûW=Ü\u0089à©\u0011\"ûÀÒ\u001dMGKÔ\u008dÆt¿²~7çyæîNÂÎ\"JX\u0093\u0012Û¹¹¼ÏØÎû\u009eT~\u0092\u0007à[G+ZtÞ`\u0098\u0001ñÇ±\u0095\u009eý\u009ce\u009f\\\u0002Jé~ÒþK\u0084(\bA\u001cÆAüà9Û7V \u0016¢t°²tK£°ö+õ\n1\u0089ê\u0080\u0001ó@©¸\u0089:IP\u0001ý";
      int var8 = "Wìòø\u001b°\fr.º´iJ\u00107\u0097g\u0004\u0081¤!&)ÊB\u0092ákÞ\t'®&·7Sip¯ð*\u001cE\u0007*i2Çq\u008da\u0086¤oâ³¬\u001c\u009dL\u0084J>n\u0017\u0004µ¦À\u008c\u0015¨\u001f2\u0082ÔA\u009eÞ\u0007T;ÉíA25©\u0080ä&=\u000bA]¢ÏOÝ½/wèÿð~SÀKØª¿æ±·¾\u0002Á%,¹÷îXn9Ôu;\rb\u0091YÝå\u0096NÜá?\u0014l¥VS\u0088'@Mldå\u0099»féð~â\u0085ZÓ2dÑî4\u0090n\u0004U-<È\u0088Ì\u00060\u0013¯i\u0013\u0083¿\u0005U©\u008c\u0001\u0006Â\u009e©1\u0082¤èd\u0017;â\u009e8\t\t\u0088\u0002¥\u0087?\u009f\u0007\u0019\n\u001e\u009c\u001f\u0010Í«®^\u0084\ntË\u0087\"àõß\\F\u009e0©ý\u0092}|Î¹âîy\u0086]NNe\u0016\u0086\u0005©\u0099²\u0014\u0095¾Ý8\u000ej1$lD¡Z¦÷\u0011Ù°ZÛ\u0002¬\u0006c\t\u0011*X½y\u0089WD\u009a\u001e\u0004ãB\né\u0007I\u008av\u0010/\u000e¶\u0095Ø\f]\u009bWÍ¨³¨=\u009bu\u008f&\u0087=Áf\u0090Ö\bÌ\u009eäûãKl½À|(¸Bi×Ñ{0Þ*\u0085a§Q\u0093[\u0090ø±H\u0082.\u0091ö\u007fÄN6\u0082\u0010/ãÝ6\u009a*0\u0084\tàÑÜ\u0000\u000b\u008e^ØcÍe\u0014³âq qp\u001d5EG²\tÜZ\u001c¢\u0010ùÈ\fÔìN!Eua\u008e=Ñ\u0096.ú\u0002PéK\u001c\u009dË©âPý¨Á¤Þi´\u0096é\u0018³ãÔ\u008bÔ&\u009d¢\r+v\u0002§Än\u0089øv\u0085.çÉ6\u009c\u009c)¿¶U\"Á¤\b¢{\u0097\u000b\u000fÌ\u0095úKÆ,ÈÄhÁË 6\u0002M^¾\u0014Â.X:QíHü¥ÔÑe\u008d\u009cÛ\u001dJ6\u0000K¨\u0091ñG¿\u0006\u0092æõ\u0096óú\u0091=³z^\u008c\u00adF¬Ý¬\u0080bâ·ù\u0097ì\u008cÑ0\thÓÒo\f\u009eKµ\u0001±°°Z¸1³2\u0005\u0016ODô§Â\n\u0088{F\u0094-1IC¸Â\u0086êÕ<ö\u0097+äeêe¢e\u0003ÀX\u009a1.\u001d\u0018äX³-Þ\f¯4\t\u008c\u0094¦¹R»;Ó6Ê@N*é\u0002¤\"í\u0095j\u000eä\u007f\u0006Ç\u0011õ|Ù'ó\u007f\u0099aÖjWÔ\u008a}û¯R\u0098Ø0ÿ\u0006\u0015-½!\u0092C \u009añzcoìIô¬]¨/¿Ö2\u0086¬â¬^±°ª.¦¯Æ'\u0080\u0084 E åaå\u0097\t\u000b¾7¦(ÉÈà3\u009aNe\u0018=\u0098õ¢\u0013ôR\u000f'Á[ñ£k\u001buÇp\u0003\u0082&P+\u0094ßNM\u001bÍ\u0012¦N\u0080ûXX\u0016\u008b¥ýÞ\u0090\u0010\tx\u0098\u0003©\u0012à5/\u0016® ,êÑåÎ0ÆéÀ«+5ß9_¥\u0087®\u001fùÏ\u0085\u0081\u0098`ñ\u008bº\u000eûW=Ü\u0089à©\u0011\"ûÀÒ\u001dMGKÔ\u008dÆt¿²~7çyæîNÂÎ\"JX\u0093\u0012Û¹¹¼ÏØÎû\u009eT~\u0092\u0007à[G+ZtÞ`\u0098\u0001ñÇ±\u0095\u009eý\u009ce\u009f\\\u0002Jé~ÒþK\u0084(\bA\u001cÆAüà9Û7V \u0016¢t°²tK£°ö+õ\n1\u0089ê\u0080\u0001ó@©¸\u0089:IP\u0001ý"
         .length();
      char var5 = 'X';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     g = new String[14];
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

                  var6 = "¤ê\u000bº£\u009cvR\u000eÜ3\u007fÂ~ú¡¸~\u0085\u001c¶\u0080¹äÉÁ\u001f\u0010\u0011³\u0006\u00ad#Yál\u0084Á\u0095ðÆ\u001eF=q\u0004Ö\u0095#r\u0004\u0016\b\u008f+R\u009bF\u0081\u008aþ\u0081GðØ\f\u007f>ñ+0½ÛLD\u0099[þfe\u001fì¶Î8*fÅ¿qÑ?\b`a\"#\u001c\u001bqÛêíïsþNÆ\u0093\u009fQÊW\u0000Ú\u008f*÷\u009dEÀ£ã\u0082òí\byÈ\u0088Iº®\u0017\u0017·(n`?¬7)²(Ñô!¡ÒË»Çk{í\u008f\u0016Þ£\u0085Éë\u0090\u008a²\u009b_0ZO\u0018òù\u008fF\u001e";
                  var8 = "¤ê\u000bº£\u009cvR\u000eÜ3\u007fÂ~ú¡¸~\u0085\u001c¶\u0080¹äÉÁ\u001f\u0010\u0011³\u0006\u00ad#Yál\u0084Á\u0095ðÆ\u001eF=q\u0004Ö\u0095#r\u0004\u0016\b\u008f+R\u009bF\u0081\u008aþ\u0081GðØ\f\u007f>ñ+0½ÛLD\u0099[þfe\u001fì¶Î8*fÅ¿qÑ?\b`a\"#\u001c\u001bqÛêíïsþNÆ\u0093\u009fQÊW\u0000Ú\u008f*÷\u009dEÀ£ã\u0082òí\byÈ\u0088Iº®\u0017\u0017·(n`?¬7)²(Ñô!¡ÒË»Çk{í\u008f\u0016Þ£\u0085Éë\u0090\u008a²\u009b_0ZO\u0018òù\u008fF\u001e"
                     .length();
                  var5 = 136;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15452;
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
            throw new RuntimeException("me/rerere/matrix/_/2g", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2g" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
