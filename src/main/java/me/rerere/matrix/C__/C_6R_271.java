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
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.bukkit.World;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_18_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_18_R2.block.CraftBlock;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_18_R2.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;

public final class C_6R_271 implements e {
   @NotNull
   private final MethodHandle fd_4_1032;
   @NotNull
   private final MethodHandle fd_0_1033;
   @NotNull
   private final MethodHandle fd_9_1034;
   @NotNull
   private final MethodHandle fd_5_1035;
   @NotNull
   private final MethodHandle fd_6_1036;
   @NotNull
   private final MethodHandle fd_8_1037;
   @NotNull
   private final MethodHandle fd_2_1038;
   @NotNull
   private final MethodHandle fd_1_1039;
   private static final long a = aq.a(5554569707319870493L, -4879871481638142917L, MethodHandles.lookup().lookupClass()).a(266411270773555L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   @NotNull
   public sb[] m_6_2170(long var1, @NotNull Block var3, @NotNull fb var4) {
      World var10000 = var3.getWorld();
      Intrinsics.checkNotNull(var10000, b(31514, 1037807324045122506L ^ var1));
      WorldServer var5 = ((CraftWorld)var10000).getHandle();
      Object var6 = (Object)this.fd_5_1035.invoke((int)var3.getX(), (int)var3.getY(), (int)var3.getZ());
      Object var7 = (Object)this.fd_9_1034.invoke((WorldServer)var5, (Object)var6);
      VoxelShape var8 = var4 == fb.radius
         ? (VoxelShape)this.fd_0_1033.invoke((Object)var7, (WorldServer)var5, (Object)var6)
         : (VoxelShape)this.fd_2_1038.invoke((Object)var7, (WorldServer)var5, (Object)var6);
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

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   public C_6R_271() {
      long var1 = a ^ 46906570068216L;
      long var3 = var1 ^ 106935340915192L;
      super();
      Class var10001 = qc.m_2_3322(var3, b(1803, 5918838817562190545L ^ var1));
      String var10002 = b(10332, 2672377951945018757L ^ var1);
      Class[] var10004 = new Class[0];
      this.fd_6_1036 = qc.h(var10001.getDeclaredMethod(a_.b(var10002, var10001, var10004), var10004));
      var10001 = qc.m_2_3322(var3, b(9922, 1142020011887444761L ^ var1));
      Class[] var5 = new Class[]{int.class, int.class, int.class};
      this.fd_5_1035 = qc.m_6_3316(var10001.getDeclaredConstructor(var5));
      Method[] var13 = qc.m_2_3322(var3, b(26129, 1328785942712189903L ^ var1)).getDeclaredMethods();
      C_6R_271 var12 = this;
      boolean var6 = false;
      int var7 = 0;

      for (int var8 = var13.length; var7 < var8; var7++) {
         Method var9 = var13[var7];
         Method var10 = var9;
         boolean var11 = false;
         if (Intrinsics.areEqual(var10.getName(), b(6552, 6179288077868760132L ^ var1))) {
            var12.fd_9_1034 = qc.h(var9);
            Method[] var14 = qc.m_2_3322(var3, b(25292, 1378854232711956252L ^ var1)).getDeclaredMethods();
            var12 = this;
            var6 = false;
            var7 = 0;

            for (int var24 = var14.length; var7 < var24; var7++) {
               var9 = var14[var7];
               var10 = var9;
               var11 = false;
               if (Intrinsics.areEqual(var10.getName(), "j") && var10.getParameterCount() == 2) {
                  var12.fd_0_1033 = qc.h(var9);
                  Method[] var15 = qc.m_2_3322(var3, b(24674, 2462253942070216125L ^ var1)).getDeclaredMethods();
                  var12 = this;
                  var6 = false;
                  var7 = 0;

                  for (int var25 = var15.length; var7 < var25; var7++) {
                     var9 = var15[var7];
                     var10 = var9;
                     var11 = false;
                     if (Intrinsics.areEqual(var10.getName(), "k") && var10.getParameterCount() == 2) {
                        var12.fd_2_1038 = qc.h(var9);
                        var10001 = qc.m_2_3322(var3, b(24674, 2462253942070216125L ^ var1));
                        var10004 = new Class[0];
                        this.fd_8_1037 = qc.h(var10001.getDeclaredMethod(a_.b("b", var10001, var10004), var10004));
                        var10001 = qc.m_2_3322(var3, b(5590, 547249906318438407L ^ var1));
                        var5 = new Class[]{boolean.class};
                        this.fd_1_1039 = qc.h(var10001.getDeclaredMethod(a_.b("c", var10001, var5), var5));
                        Method[] var17 = qc.m_2_3322(var3, b(29848, 2630045388976853317L ^ var1)).getDeclaredMethods();
                        var12 = this;
                        var6 = false;
                        var7 = 0;

                        for (int var26 = var17.length; var7 < var26; var7++) {
                           var9 = var17[var7];
                           var10 = var9;
                           var11 = false;
                           if (Intrinsics.areEqual(var10.getName(), "i") && Intrinsics.areEqual(var10.getReturnType(), float.class)) {
                              var12.fd_4_1032 = qc.h(var9);
                              return;
                           }
                        }

                        throw new NoSuchElementException(b(14625, 4310747854554422516L ^ var1));
                     }
                  }

                  throw new NoSuchElementException(b(14625, 4310747854554422516L ^ var1));
               }
            }

            throw new NoSuchElementException(b(14625, 4310747854554422516L ^ var1));
         }
      }

      throw new NoSuchElementException(b(4760, 7638932671509329738L ^ var1));
   }

   @NotNull
   public sb m_6_2171(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   @NotNull
   public sb m_6_2172(long var1, @NotNull Entity var3) {
      BoundingBox var4 = var3.getBoundingBox();
      return new sb(var4.getMinX(), var4.getMinY(), var4.getMinZ(), var4.getMaxX(), var4.getMaxY(), var4.getMaxZ());
   }

   public void m_6_2173(long var1, byte var3, @NotNull Player var4) {
      long var5 = var1 << 8 | (long)var3 << 56 >>> 56;
      Intrinsics.checkNotNull(var4, b(15807, 2324701622197741679L ^ var5));
      EntityPlayer var7 = ((CraftPlayer)var4).getHandle();
      this.fd_6_1036.invoke((EntityPlayer)var7);
   }

   public boolean m_6_2174(@NotNull World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2, var3);
   }

   public void m_6_2175(@NotNull Entity var1, boolean var2, long var3) {
      MethodHandle var10000 = this.fd_1_1039;
      Intrinsics.checkNotNull(var1, b(19345, 7035730558134021803L ^ var3));
      var10000.invoke((net.minecraft.world.entity.Entity)((CraftEntity)var1).getHandle(), (boolean)var2);
   }

   @NotNull
   public Object m_6_2176(@NotNull Block var1, long var2, byte var4) {
      long var5 = var2 << 8 | (long)var4 << 56 >>> 56;
      Intrinsics.checkNotNull(var1, b(5406, 8821871872419579575L ^ var5));
      CraftBlock var7 = (CraftBlock)var1;
      return (Object)this.fd_8_1037.invoke((IBlockData)var7.getNMS());
   }

   public int m_6_2177(@NotNull ItemStack var1, @NotNull LivingEntity var2, long var3) {
      net.minecraft.world.item.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.c().b(var5);
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      AttributeInstance var10000 = var1.getAttribute(bb.radius.m_1_2526(new Object[0]));
      Intrinsics.checkNotNull(var10000);
      return (float)var10000.getValue();
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 20578090500201L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      Object var7 = this.m_6_2176(var1, var4, (byte)var6);
      return (float)this.fd_4_1032.invoke((Object)var7);
   }

   public float m_6_2178(@NotNull Player var1, long var2, @NotNull Block var4) {
      return var4.getBreakSpeed(var1);
   }

   public boolean m_6_2179(@NotNull Entity var1) {
      return var1.isOnGround();
   }

   static {
      long var0 = a ^ 37948862529876L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[15];
      int var7 = 0;
      String var6 = "²m+¾\u001d\u0012»¼\u001cøyYtq«Ð(<ÊM\u0080O\u0006\u0017§\u009a\u0006Ú«¼á\u000fûôÝ\u0010\\O\u001d\u008fRÄ]D\u0092p9p®(¨jo\u009f\u0096\u008aÜ(2\u0097((v\fI\u0000Û\u0000\u0010U8\u0095Bº>ß4\u0004\tÔW\u0006|àë\u008a\u0013\u0018y>°\u009cøq\u008dÃZWX\u0018\u0088Ð\u0007\u0081Ê÷\u009b¹\u0085yy\u0084®@OÎb\u008e\u008a\u0012\u0001Ä¦+K>8\u009bKÂ\u0017.ý¯¥Ko5¤î\u001bo¬\u0006³ `\u0017 0\u00ad  axÇQ\u0085¹µ\u001aòà\u007fnyäôe\u001fÊ_\u0094 b¬\u0096º\"%<Û-:Ð²§x\u0011>uf³º\u0013R\u0011<Â}Ì]u\b\u008bîì\u0087´\u0018DÀàQhËÁÅ\t¯±\u008c¾\u00106Í¯¹\u0086nS|\u0015\u000fª©©ß\u0017\u0002 &êx\u0015\u0011L?\u008e\u0016\u008dI×\u0011\u00adÀY\u0080&\u0081«¿×Øÿe\u000f¿¤Ùöãè\u0017\u001e\u009aÁG\u0086²ÁDº\u008dÄ°Ö'ù\u001fÅ<ù-ñ\u0014v©¹\r(M¤\u0080\u009aÒ\u0095Ë\u00108ª¡ÂÒÄD¯\u0092\u0012h²_¦^Ï0±ß\u001c=Y,H¹Õ\u001cgò\\\u0080mlzßL\u008aîu\u009b\u0084¤h\u0019²\u0096ì{`k¶CaÁ\u007f\u0094\u009d\u0007&J¥\u0095Y_ñ(T\rE\u0084G;z[·\u0087Ê\u008c´®cggô\u0014\u008c0ßé\u001d\u0083ÒÓ\u008cPç\u0084ú1ßfh.\u0096²ä\u0080ù)Ø\u0083a¹\u001d±\u0096áNm0.³åz÷«Öû\u0007R\u0018<BzG\u008d<\u0017µS\u0097|Gý\u001b¯ «E¢ëT\u0081t§\u0000Ð|\u0082`^[fÊ§J\fÔ'\u001bA`ü\u008d!§±ùÌJt\u0093\u001c¤sW\u0010\u0002ëºf|\u0013Ö\\o·\u0089\u008b´r¿ô|-¾wM\u0003FÌè\u0004°6êë±\u008b\u0092\n%\u000b¯\u001dt\u0093<ÄDÄ\u0090¼¥BX\u008eÙ\u0000o´ÆmÿQ\"µJ\u0083\u0015²£Ý[\u008fq\u0095\u0094'§ñO\u0090`>¯ØYBæ\u001b\u009c\\ÒM¼¿\u009aÄ+\u008e\u009bD\"T0àþ¡'\u008a_s:NØÉÞ3\u009e«Ó0Çß)¡.qH\"ªBðÜ\u0002\u0081\u0087s\u0013µz\u008dÇ\u0090å\u000b§²\u0017-NqÝCÜn\u001c%G\u0019\u0012®º`Y9è\u0080 ß¼¦\u0019_\u0005\u0014\u0098ù\u0083ª\u008fûßRØÇ\u0082>\u0006+øtdÔ\u0094î²\u0013\u00160rf\u008fI]û®û\u001c>\u008f®Y·V\u0018\u0087\u0019\u0018åËåÒ;Ý\r\u0093AÎ*W\u0084q%&Ss\u0014Ý\u0092«\f\f\u008f¸<À^\u0091\u0088ää\n?/<Ó9ñ>§zà\u000fó¤=N-àkdÇuï§¹ç¬¸\u0005H¢þ ëðÎ\u0080Ëe\\-xÍH\u0012\u0002+\u0007PVð\u0093|\u008bó¨R\u009b 'ú£;öR\u0000Ô{\u0080\u001ek(ºC·wjÑ×Zl<a\u0018¶jov_\u0080\u000fmóq4¸\u0000Ú\u001e\u0095ä\u0013_ Ä\u007f1^·\u0006\u0098\t¿~J\u0011s<¤¶à÷\u0087](Ò7\u009dIöèt\u0094p\u0086/nuB¦¶o»5\u009dCõ@Ñ\u0082\u008f\"\u00805æ\u0003K\u0011\f\u0090¦¥³¯§P\u00907QcDî(ý|Ê\u0096ìm½\u0099\"Ô\u0085DÆÎ\u0017_x;Ïaòø\u0015,ç\u0018\u0091év\u009dsþ\u009fî1Bc\u0006ÛÄm©W£\u001c\u00ad\u0011ö\u009d0\u000e]Ê\u0097\u0093ÿ\u009eÝ\u0096\u008b¶¹È\u0090.Õ$)òtÔ+,";
      int var8 = "²m+¾\u001d\u0012»¼\u001cøyYtq«Ð(<ÊM\u0080O\u0006\u0017§\u009a\u0006Ú«¼á\u000fûôÝ\u0010\\O\u001d\u008fRÄ]D\u0092p9p®(¨jo\u009f\u0096\u008aÜ(2\u0097((v\fI\u0000Û\u0000\u0010U8\u0095Bº>ß4\u0004\tÔW\u0006|àë\u008a\u0013\u0018y>°\u009cøq\u008dÃZWX\u0018\u0088Ð\u0007\u0081Ê÷\u009b¹\u0085yy\u0084®@OÎb\u008e\u008a\u0012\u0001Ä¦+K>8\u009bKÂ\u0017.ý¯¥Ko5¤î\u001bo¬\u0006³ `\u0017 0\u00ad  axÇQ\u0085¹µ\u001aòà\u007fnyäôe\u001fÊ_\u0094 b¬\u0096º\"%<Û-:Ð²§x\u0011>uf³º\u0013R\u0011<Â}Ì]u\b\u008bîì\u0087´\u0018DÀàQhËÁÅ\t¯±\u008c¾\u00106Í¯¹\u0086nS|\u0015\u000fª©©ß\u0017\u0002 &êx\u0015\u0011L?\u008e\u0016\u008dI×\u0011\u00adÀY\u0080&\u0081«¿×Øÿe\u000f¿¤Ùöãè\u0017\u001e\u009aÁG\u0086²ÁDº\u008dÄ°Ö'ù\u001fÅ<ù-ñ\u0014v©¹\r(M¤\u0080\u009aÒ\u0095Ë\u00108ª¡ÂÒÄD¯\u0092\u0012h²_¦^Ï0±ß\u001c=Y,H¹Õ\u001cgò\\\u0080mlzßL\u008aîu\u009b\u0084¤h\u0019²\u0096ì{`k¶CaÁ\u007f\u0094\u009d\u0007&J¥\u0095Y_ñ(T\rE\u0084G;z[·\u0087Ê\u008c´®cggô\u0014\u008c0ßé\u001d\u0083ÒÓ\u008cPç\u0084ú1ßfh.\u0096²ä\u0080ù)Ø\u0083a¹\u001d±\u0096áNm0.³åz÷«Öû\u0007R\u0018<BzG\u008d<\u0017µS\u0097|Gý\u001b¯ «E¢ëT\u0081t§\u0000Ð|\u0082`^[fÊ§J\fÔ'\u001bA`ü\u008d!§±ùÌJt\u0093\u001c¤sW\u0010\u0002ëºf|\u0013Ö\\o·\u0089\u008b´r¿ô|-¾wM\u0003FÌè\u0004°6êë±\u008b\u0092\n%\u000b¯\u001dt\u0093<ÄDÄ\u0090¼¥BX\u008eÙ\u0000o´ÆmÿQ\"µJ\u0083\u0015²£Ý[\u008fq\u0095\u0094'§ñO\u0090`>¯ØYBæ\u001b\u009c\\ÒM¼¿\u009aÄ+\u008e\u009bD\"T0àþ¡'\u008a_s:NØÉÞ3\u009e«Ó0Çß)¡.qH\"ªBðÜ\u0002\u0081\u0087s\u0013µz\u008dÇ\u0090å\u000b§²\u0017-NqÝCÜn\u001c%G\u0019\u0012®º`Y9è\u0080 ß¼¦\u0019_\u0005\u0014\u0098ù\u0083ª\u008fûßRØÇ\u0082>\u0006+øtdÔ\u0094î²\u0013\u00160rf\u008fI]û®û\u001c>\u008f®Y·V\u0018\u0087\u0019\u0018åËåÒ;Ý\r\u0093AÎ*W\u0084q%&Ss\u0014Ý\u0092«\f\f\u008f¸<À^\u0091\u0088ää\n?/<Ó9ñ>§zà\u000fó¤=N-àkdÇuï§¹ç¬¸\u0005H¢þ ëðÎ\u0080Ëe\\-xÍH\u0012\u0002+\u0007PVð\u0093|\u008bó¨R\u009b 'ú£;öR\u0000Ô{\u0080\u001ek(ºC·wjÑ×Zl<a\u0018¶jov_\u0080\u000fmóq4¸\u0000Ú\u001e\u0095ä\u0013_ Ä\u007f1^·\u0006\u0098\t¿~J\u0011s<¤¶à÷\u0087](Ò7\u009dIöèt\u0094p\u0086/nuB¦¶o»5\u009dCõ@Ñ\u0082\u008f\"\u00805æ\u0003K\u0011\f\u0090¦¥³¯§P\u00907QcDî(ý|Ê\u0096ìm½\u0099\"Ô\u0085DÆÎ\u0017_x;Ïaòø\u0015,ç\u0018\u0091év\u009dsþ\u009fî1Bc\u0006ÛÄm©W£\u001c\u00ad\u0011ö\u009d0\u000e]Ê\u0097\u0093ÿ\u009eÝ\u0096\u008b¶¹È\u0090.Õ$)òtÔ+,"
         .length();
      char var5 = 16;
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
                     g = new String[15];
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

                  var6 = "n\u0082\r7¶Æ¨\u0097\u0017Ú¶2Á\u0004×÷\u009dRç\u008dÏ¨\u0086hR\u008e\u0094¿Ýã:\u00913\rªI\u0097§æ°X0uÌ\u0097\u0015¾¿Ä\u0092É\u008bÊÑwS³ª\u0099ÿ^\u0004:ìÛú_\u009aH\"\u001b\u009dY\\T7D\u0015\r÷x´h×v JÀ\u0012\u008cìD-e/Æ\u0095\u0094@§OR@f·ø~¥\u001bÁ=\u0097iZl>sÔ\u0084èás\r«Ñ#\u0013fÄ";
                  var8 = "n\u0082\r7¶Æ¨\u0097\u0017Ú¶2Á\u0004×÷\u009dRç\u008dÏ¨\u0086hR\u008e\u0094¿Ýã:\u00913\rªI\u0097§æ°X0uÌ\u0097\u0015¾¿Ä\u0092É\u008bÊÑwS³ª\u0099ÿ^\u0004:ìÛú_\u009aH\"\u001b\u009dY\\T7D\u0015\r÷x´h×v JÀ\u0012\u008cìD-e/Æ\u0095\u0094@§OR@f·ø~¥\u001bÁ=\u0097iZl>sÔ\u0084èás\r«Ñ#\u0013fÄ"
                     .length();
                  var5 = '(';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15457;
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
            throw new RuntimeException("me/rerere/matrix/_/6R", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6R" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
