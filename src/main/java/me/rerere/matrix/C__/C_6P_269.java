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
import org.bukkit.craftbukkit.v1_19_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_19_R2.block.CraftBlock;
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_19_R2.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class C_6P_269 implements e {
   @NotNull
   private final MethodHandle fd_4_1023;
   @NotNull
   private final MethodHandle fd_1_1024;
   @NotNull
   private final MethodHandle fd_2_1025;
   @NotNull
   private final MethodHandle fd_8_1026;
   @NotNull
   private final MethodHandle fd_0_1027;
   @NotNull
   private final MethodHandle fd_6_1028;
   @NotNull
   private final MethodHandle fd_5_1029;
   @NotNull
   private final MethodHandle fd_9_1030;
   private static String fd_7_1031;
   private static final long a = aq.a(-337871162886029786L, 7439580947176889608L, MethodHandles.lookup().lookupClass()).a(228468530192791L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   public C_6P_269() {
      long var1 = a ^ 97608522631742L;
      long var3 = var1 ^ 80505559495234L;
      super();
      Class var10001 = qc.m_2_3322(var3, b(9037, 4715729186105068642L ^ var1));
      Class[] var10004 = new Class[0];
      this.fd_6_1028 = qc.h(var10001.getDeclaredMethod(a_.b("A", var10001, var10004), var10004));
      var10001 = qc.m_2_3322(var3, b(6923, 6635663681362539566L ^ var1));
      Class[] var5 = new Class[]{int.class, int.class, int.class};
      this.fd_1_1024 = qc.m_6_3316(var10001.getDeclaredConstructor(var5));
      Method[] var13 = qc.m_2_3322(var3, b(7832, 7525122450007372216L ^ var1)).getDeclaredMethods();
      C_6P_269 var12 = this;
      boolean var6 = false;
      int var7 = 0;

      for (int var8 = var13.length; var7 < var8; var7++) {
         Method var9 = var13[var7];
         Method var10 = var9;
         boolean var11 = false;
         if (Intrinsics.areEqual(var10.getName(), b(1157, 2146845541050821537L ^ var1))) {
            var12.fd_9_1030 = qc.h(var9);
            Method[] var14 = qc.m_2_3322(var3, b(3442, 6616402124934029907L ^ var1)).getDeclaredMethods();
            var12 = this;
            var6 = false;
            var7 = 0;

            for (int var24 = var14.length; var7 < var24; var7++) {
               var9 = var14[var7];
               var10 = var9;
               var11 = false;
               if (Intrinsics.areEqual(var10.getName(), "j") && var10.getParameterCount() == 2) {
                  var12.fd_4_1023 = qc.h(var9);
                  Method[] var15 = qc.m_2_3322(var3, b(32680, 5705082376476676224L ^ var1)).getDeclaredMethods();
                  var12 = this;
                  var6 = false;
                  var7 = 0;

                  for (int var25 = var15.length; var7 < var25; var7++) {
                     var9 = var15[var7];
                     var10 = var9;
                     var11 = false;
                     if (Intrinsics.areEqual(var10.getName(), "k") && var10.getParameterCount() == 2) {
                        var12.fd_5_1029 = qc.h(var9);
                        var10001 = qc.m_2_3322(var3, b(32680, 5705082376476676224L ^ var1));
                        var10004 = new Class[0];
                        this.fd_8_1026 = qc.h(var10001.getDeclaredMethod(a_.b("b", var10001, var10004), var10004));
                        var10001 = qc.m_2_3322(var3, b(2103, 2750344280429274901L ^ var1));
                        var5 = new Class[]{boolean.class};
                        this.fd_2_1025 = qc.h(var10001.getDeclaredMethod(a_.b("c", var10001, var5), var5));
                        Method[] var17 = qc.m_2_3322(var3, b(19050, 811629762406212928L ^ var1)).getDeclaredMethods();
                        var12 = this;
                        var6 = false;
                        var7 = 0;

                        for (int var26 = var17.length; var7 < var26; var7++) {
                           var9 = var17[var7];
                           var10 = var9;
                           var11 = false;
                           if (Intrinsics.areEqual(var10.getName(), "h") && Intrinsics.areEqual(var10.getReturnType(), float.class)) {
                              var12.fd_0_1027 = qc.h(var9);
                              return;
                           }
                        }

                        throw new NoSuchElementException(b(22394, 247773052642195542L ^ var1));
                     }
                  }

                  throw new NoSuchElementException(b(22394, 247773052642195542L ^ var1));
               }
            }

            throw new NoSuchElementException(b(22394, 247773052642195542L ^ var1));
         }
      }

      throw new NoSuchElementException(b(13827, 1840828996149418282L ^ var1));
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   @NotNull
   public sb[] m_6_2156(long var1, @NotNull Block var3, @NotNull fb var4) {
      World var10000 = var3.getWorld();
      Intrinsics.checkNotNull(var10000, b(9391, 235741623713457462L ^ var1));
      WorldServer var5 = ((CraftWorld)var10000).getHandle();
      Object var6 = (Object)this.fd_1_1024.invoke((int)var3.getX(), (int)var3.getY(), (int)var3.getZ());
      Object var7 = (Object)this.fd_9_1030.invoke((WorldServer)var5, (Object)var6);
      VoxelShape var8 = var4 == fb.radius
         ? (VoxelShape)this.fd_4_1023.invoke((Object)var7, (WorldServer)var5, (Object)var6)
         : (VoxelShape)this.fd_5_1029.invoke((Object)var7, (WorldServer)var5, (Object)var6);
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
   public float h(@NotNull LivingEntity var1) {
      AttributeInstance var10000 = var1.getAttribute(bb.radius.m_1_2526(new Object[0]));
      Intrinsics.checkNotNull(var10000);
      return (float)var10000.getValue();
   }

   public void m_6_2157(@NotNull Entity var1, boolean var2, long var3) {
      MethodHandle var10000 = this.fd_2_1025;
      Intrinsics.checkNotNull(var1, b(24176, 636238313564166665L ^ var3));
      var10000.invoke((net.minecraft.world.entity.Entity)((CraftEntity)var1).getHandle(), (boolean)var2);
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 79859676180757L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      Object var7 = this.m_6_2164(var1, var4, (byte)var6);
      return (float)this.fd_0_1027.invoke((Object)var7);
   }

   @NotNull
   public sb m_6_2158(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   public boolean m_6_2159(@NotNull World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2, var3);
   }

   @Nullable
   public C_6E_258 m_6_2160(@NotNull World var1, @NotNull Vector var2, @NotNull Vector var3, double var4) {
      RayTraceResult var10000 = var1.rayTraceBlocks(var2.toLocation(var1), var3, var4);
      if (var10000 == null) {
         return null;
      }

      RayTraceResult var6 = var10000;
      return new C_6E_258(var6.getHitPosition(), var6.getHitBlock(), var6.getHitEntity(), var6.getHitBlockFace());
   }

   @NotNull
   public sb m_6_2161(long var1, @NotNull Entity var3) {
      BoundingBox var4 = var3.getBoundingBox();
      return new sb(var4.getMinX(), var4.getMinY(), var4.getMinZ(), var4.getMaxX(), var4.getMaxY(), var4.getMaxZ());
   }

   public int m_6_2162(@NotNull ItemStack var1, @NotNull LivingEntity var2, long var3) {
      net.minecraft.world.item.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.c().b(var5);
   }

   public boolean m_6_2163(@NotNull Entity var1) {
      return var1.isOnGround();
   }

   @NotNull
   public Object m_6_2164(@NotNull Block var1, long var2, byte var4) {
      long var5 = var2 << 8 | (long)var4 << 56 >>> 56;
      Intrinsics.checkNotNull(var1, b(20385, 4692959161818266949L ^ var5));
      CraftBlock var7 = (CraftBlock)var1;
      return (Object)this.fd_8_1026.invoke((IBlockData)var7.getNMS());
   }

   public void m_6_2165(long var1, byte var3, @NotNull Player var4) {
      long var5 = var1 << 8 | (long)var3 << 56 >>> 56;
      Intrinsics.checkNotNull(var4, b(31650, 5716841359966179123L ^ var5));
      EntityPlayer var7 = ((CraftPlayer)var4).getHandle();
      this.fd_6_1028.invoke((EntityPlayer)var7);
   }

   public float m_6_2166(@NotNull Player var1, long var2, @NotNull Block var4) {
      return var4.getBreakSpeed(var1);
   }

   public static void m_6_2167(String var0) {
      fd_7_1031 = var0;
   }

   public static String m_6_2168() {
      return fd_7_1031;
   }

   static {
      long var0 = a ^ 21339872483546L;
      m_6_2167("TNHt6");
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
      String var6 = "\u0080¸ÂÇA\u0007.aÞüu\u0015\u0001)§\u0083J<I?\u001a\u0083Z>\u0004C\u0088³F§©ÁN7¶\u009f\u0084³\u008cV\u0007¸B:xç\u009bú\u0017ùHb\u0086¸|Ì\u0018\u0086ï¢ª4%/V\u0012»ÚT¥\u0093s\tÏòÈÿt£M3\"\u00013í R+P¬¸^TÛû\u0094e·]\n>gCÙe¢Üß]À\u0019ø\u0014Æý<\u009eâÕ\u0004ð\u009c\u0002Lf<}\u000fÉC\u0001\u0090\u009cTý:¿\u009eÇõ\u0088Æ\u008aÜ.è`¤g\u007f<0¦Z\u0016L\u001fÑ¦\u0090 \u0001}\u001a³°\u009dx7x\u0086öëý¹Üb»2èÌãÔ<N\u001fpõón}y\u009e×QB@1¼ïÍ4E/\u001a@Wzâ\bW\u0095\u0088FÌ©w_\u00079´Ú\u008eò\u0086\u001bOËå®2V,ò@¨ï^\u0084¶ø\u0019&\u0099²\u0003JøXc\u0011D\u0013\u008e\u008c\u0003\u007fÜ\u0082\u0091\u007fö\r \u0093\u0086\u009cç\u0091r\u0004bÞB\u0089øÁáÿ\u00adÝü¥\u0091\u0006\u0000ÅÕÿ\u00110áê\u0080Ã(&8O\u0001þÈïÂ2Ä\rfÍquöçe!¬ÚbE\u0092\u0083\u001d6;³\u001f)\u009d\u0082`\u0007¸Ò@#KÒØ=\u0090Þ×e\u0000d¾7K\u0085}\u0005¢\u0085,mú¢¸\u0081tµ´`_|æóÚ|\u0011\u009fÔ±sj©ÉAxå\u0014>Î~g\u00132*á\u0014²R¸\u0097?ã¢?¦[3\u000b²/]\u0085ó\u000fª*AlË\u0095ë\u0013\u008e[Éc-)Sÿ\u009fÏßvÊ \u0010\u008f´óîüB\u0086³Ò\u009d×X\u000b7%3¨§Üt\u0088H\\±<¥b.\u0087*\u008b/Æì\u0093oèíý\rüÍk×\u0004ÒÕmU08äôX\f)A¯xìãCÚTIÙ\u009cÒeÌ\\D±tycÓOýLÖ+¿÷ùïBH\u0001þ\u008aÂ\u0098\u009cHñ»øÃkÃ\u0080\u0018ÊDÆY\u0088}.]\u0002Wå¨\u0091a_gR\b9\u000eõ*\u008e9(\u009a\u0099Á¶ÞD~\b/JÜ\u0096\u008d\u008a0¾bùY¾\f\u008bÒ]\u001e\u009c\u009b48\nò¸x,À\u001b¥\u0090<\u0086\u0012\u001cP#×}\u0006øã³D\u0007\tõ®Pó\tí¨Æ;\u008c\u0088\u000fÎú\feò¯\u0015çS\u008d©óL;ÿ~ç8\u0090õ÷\u0082+\u009f\u0087×$\u000b±\u001dÕ1\u0099²> Û:²dz\u000e¯±éùæ\u000bË\u0088\u008ag\u00ad\u008d]\u009cANYB\u0011ðA\u0094v¾óicÀ|õe¦ô#é{ö\u0015Ç\u0099\u0006u³£ôÀþ\u0015üâíXLâíØ\u0082x\tÐ\u001c=?¼¤ýX6ý\u0019èaâWEñ8\u007f\u00069\u0099ßÛ\u0005³a\u0086)â\u0013¦4\u0087Há_\u000bH\u0087>\u001a\u0012tø±Õ÷$ÿ¬¥iMÂ@\u0089\u009dv^Å*\u0019ÊpM\u0093T\u008f\u0085%ìë\u009aÙß\u0080Ìùå#\bF3\u0082¬3òh\u001fN\u0080lç¹\u0019³\u001d\f{ì8\u0089?Y\u0098*(-\u0080ÊÕ\"\u0005æ\u0002\u0012Â~\u009aÊ³}´6 Ò\u0096Âj,\u007fÒmW\u0091Øö'ñänH\u0007õl\u0098Þ\u0088ôXh×@ö\u0097~Ô¬ëÓÐ&\u0019c\u0097\u0097á¹\r«|\u008f?ý\\\u0091 \u0018#\u00adÝ0Sÿ\fÍ§Ä\b\u000b÷jù³³\u0001ª\u0097\u0005\u001cÚ1|\tä\u0090Q+¤lÉÅ}}ÜhW\u008a\u001d¾ëùfø\u0001\u0090\u001cPAuþÍÉdÇ\n\u008d+#óºßâ¢5è\u000b\u0011òã\u001d ?VO&\u009e=\u0013§\u000e\u009bÅ¦®Øu~\u00ad=6r\u0090H§Ç¿\u0083\u0099~h¨§\u0089(üÕ_-\u0004Ûã !µñ²3\u009e¤n&\u008fÈ2Æ\u001a¹û÷Þîw%«\u008d%'f,\u0012r¿\u008f\u0081";
      int var8 = "\u0080¸ÂÇA\u0007.aÞüu\u0015\u0001)§\u0083J<I?\u001a\u0083Z>\u0004C\u0088³F§©ÁN7¶\u009f\u0084³\u008cV\u0007¸B:xç\u009bú\u0017ùHb\u0086¸|Ì\u0018\u0086ï¢ª4%/V\u0012»ÚT¥\u0093s\tÏòÈÿt£M3\"\u00013í R+P¬¸^TÛû\u0094e·]\n>gCÙe¢Üß]À\u0019ø\u0014Æý<\u009eâÕ\u0004ð\u009c\u0002Lf<}\u000fÉC\u0001\u0090\u009cTý:¿\u009eÇõ\u0088Æ\u008aÜ.è`¤g\u007f<0¦Z\u0016L\u001fÑ¦\u0090 \u0001}\u001a³°\u009dx7x\u0086öëý¹Üb»2èÌãÔ<N\u001fpõón}y\u009e×QB@1¼ïÍ4E/\u001a@Wzâ\bW\u0095\u0088FÌ©w_\u00079´Ú\u008eò\u0086\u001bOËå®2V,ò@¨ï^\u0084¶ø\u0019&\u0099²\u0003JøXc\u0011D\u0013\u008e\u008c\u0003\u007fÜ\u0082\u0091\u007fö\r \u0093\u0086\u009cç\u0091r\u0004bÞB\u0089øÁáÿ\u00adÝü¥\u0091\u0006\u0000ÅÕÿ\u00110áê\u0080Ã(&8O\u0001þÈïÂ2Ä\rfÍquöçe!¬ÚbE\u0092\u0083\u001d6;³\u001f)\u009d\u0082`\u0007¸Ò@#KÒØ=\u0090Þ×e\u0000d¾7K\u0085}\u0005¢\u0085,mú¢¸\u0081tµ´`_|æóÚ|\u0011\u009fÔ±sj©ÉAxå\u0014>Î~g\u00132*á\u0014²R¸\u0097?ã¢?¦[3\u000b²/]\u0085ó\u000fª*AlË\u0095ë\u0013\u008e[Éc-)Sÿ\u009fÏßvÊ \u0010\u008f´óîüB\u0086³Ò\u009d×X\u000b7%3¨§Üt\u0088H\\±<¥b.\u0087*\u008b/Æì\u0093oèíý\rüÍk×\u0004ÒÕmU08äôX\f)A¯xìãCÚTIÙ\u009cÒeÌ\\D±tycÓOýLÖ+¿÷ùïBH\u0001þ\u008aÂ\u0098\u009cHñ»øÃkÃ\u0080\u0018ÊDÆY\u0088}.]\u0002Wå¨\u0091a_gR\b9\u000eõ*\u008e9(\u009a\u0099Á¶ÞD~\b/JÜ\u0096\u008d\u008a0¾bùY¾\f\u008bÒ]\u001e\u009c\u009b48\nò¸x,À\u001b¥\u0090<\u0086\u0012\u001cP#×}\u0006øã³D\u0007\tõ®Pó\tí¨Æ;\u008c\u0088\u000fÎú\feò¯\u0015çS\u008d©óL;ÿ~ç8\u0090õ÷\u0082+\u009f\u0087×$\u000b±\u001dÕ1\u0099²> Û:²dz\u000e¯±éùæ\u000bË\u0088\u008ag\u00ad\u008d]\u009cANYB\u0011ðA\u0094v¾óicÀ|õe¦ô#é{ö\u0015Ç\u0099\u0006u³£ôÀþ\u0015üâíXLâíØ\u0082x\tÐ\u001c=?¼¤ýX6ý\u0019èaâWEñ8\u007f\u00069\u0099ßÛ\u0005³a\u0086)â\u0013¦4\u0087Há_\u000bH\u0087>\u001a\u0012tø±Õ÷$ÿ¬¥iMÂ@\u0089\u009dv^Å*\u0019ÊpM\u0093T\u008f\u0085%ìë\u009aÙß\u0080Ìùå#\bF3\u0082¬3òh\u001fN\u0080lç¹\u0019³\u001d\f{ì8\u0089?Y\u0098*(-\u0080ÊÕ\"\u0005æ\u0002\u0012Â~\u009aÊ³}´6 Ò\u0096Âj,\u007fÒmW\u0091Øö'ñänH\u0007õl\u0098Þ\u0088ôXh×@ö\u0097~Ô¬ëÓÐ&\u0019c\u0097\u0097á¹\r«|\u008f?ý\\\u0091 \u0018#\u00adÝ0Sÿ\fÍ§Ä\b\u000b÷jù³³\u0001ª\u0097\u0005\u001cÚ1|\tä\u0090Q+¤lÉÅ}}ÜhW\u008a\u001d¾ëùfø\u0001\u0090\u001cPAuþÍÉdÇ\n\u008d+#óºßâ¢5è\u000b\u0011òã\u001d ?VO&\u009e=\u0013§\u000e\u009bÅ¦®Øu~\u00ad=6r\u0090H§Ç¿\u0083\u0099~h¨§\u0089(üÕ_-\u0004Ûã !µñ²3\u009e¤n&\u008fÈ2Æ\u001a¹û÷Þîw%«\u008d%'f,\u0012r¿\u008f\u0081"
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

                  var6 = "c)\u001dz\u009fA\u0010§É\u0087\u0090\\\u009d ,E\u001e9î2¡\u001f`á\u0018<\u0014\u0007<\u0084õ\u0092\u0081¨²î\u0083ÓYg\u0007I\u007fÔåòPs\u0010göø&ÑÎ\u008d\u0084±Ýæ\u0091Uím@";
                  var8 = "c)\u001dz\u009fA\u0010§É\u0087\u0090\\\u009d ,E\u001e9î2¡\u001f`á\u0018<\u0014\u0007<\u0084õ\u0092\u0081¨²î\u0083ÓYg\u0007I\u007fÔåòPs\u0010göø&ÑÎ\u008d\u0084±Ýæ\u0091Uím@"
                     .length();
                  var5 = '0';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7470;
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
            throw new RuntimeException("me/rerere/matrix/_/6P", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6P" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
