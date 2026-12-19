package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_18_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_18_R1.block.CraftBlock;
import org.bukkit.craftbukkit.v1_18_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_18_R1.entity.CraftLivingEntity;
import org.bukkit.craftbukkit.v1_18_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_18_R1.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;

public final class C_0W_33 implements e {
   private static int fd_6_92;
   private static final long a = aq.a(8559428829536249624L, -375943348225934983L, MethodHandles.lookup().lookupClass()).a(172487162306857L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   @Override
   public float h(@NotNull LivingEntity var1) {
      long var2 = a ^ 15483342333240L;
      Intrinsics.checkNotNull(var1, b(14718, 201234907986308150L ^ var2));
      EntityLiving var10000 = ((CraftLivingEntity)var1).getHandle();
      Intrinsics.checkNotNull(var10000, b(29392, 1798171473384368029L ^ var2));
      EntityHuman var4 = (EntityHuman)var10000;
      return var4.eC();
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 69016555749013L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      Object var10000 = this.m_6_354(var1, var4, (byte)var6);
      Intrinsics.checkNotNull(var10000, b(3839, 1172371732766113812L ^ var2));
      return ((net.minecraft.world.level.block.Block)var10000).i();
   }

   @NotNull
   public sb m_6_353(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   @NotNull
   public Object m_6_354(@NotNull Block var1, long var2, byte var4) {
      long var5 = var2 << 8 | (long)var4 << 56 >>> 56;
      Intrinsics.checkNotNull(var1, b(30647, 4914458801364213681L ^ var5));
      CraftBlock var7 = (CraftBlock)var1;
      return var7.getNMS().b();
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   @NotNull
   public sb m_6_355(long var1, @NotNull Entity var3) {
      Intrinsics.checkNotNull(var3, b(9978, 1145508268784353282L ^ var1));
      CraftEntity var4 = (CraftEntity)var3;
      net.minecraft.world.entity.Entity var5 = var4.getHandle();
      AxisAlignedBB var10000 = var5.cw();
      if (var10000 == null) {
         return sb.m_6_R1(((CraftEntity)var3).getLocation());
      }

      AxisAlignedBB var6 = var10000;
      return new sb(var6.a, var6.b, var6.c, var6.d, var6.e, var6.f);
   }

   public boolean m_6_356(@NotNull Entity var1) {
      return var1.isOnGround();
   }

   public void m_6_357(long var1, byte var3, @NotNull Player var4) {
      long var5 = var1 << 8 | (long)var3 << 56 >>> 56;
      Intrinsics.checkNotNull(var4, b(26248, 774411986308892923L ^ var5));
      ((CraftPlayer)var4).getHandle().eR();
   }

   public void m_6_358(@NotNull Entity var1, boolean var2, long var3) {
      Intrinsics.checkNotNull(var1, b(19692, 1317716245303579255L ^ var3));
      ((CraftEntity)var1).getHandle().c(var2);
   }

   public boolean m_6_359(@NotNull World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2, var3);
   }

   public int m_6_360(@NotNull ItemStack var1, @NotNull LivingEntity var2, long var3) {
      net.minecraft.world.item.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.c().b(var5);
   }

   public float m_6_361(@NotNull Player var1, long var2, @NotNull Block var4) {
      World var10000 = var4.getWorld();
      Intrinsics.checkNotNull(var10000, b(28680, 8810734729006680191L ^ var2));
      net.minecraft.world.level.World var5 = (net.minecraft.world.level.World)((CraftWorld)var10000).getHandle();
      BlockPosition var6 = new BlockPosition(var4.getX(), var4.getY(), var4.getZ());
      IBlockData var7 = var5.a_(var6);
      Intrinsics.checkNotNull(var1, b(11118, 6698432786968302360L ^ var2));
      return var7.a((EntityHuman)((CraftPlayer)var1).getHandle(), (IBlockAccess)var5, var6);
   }

   @NotNull
   public sb[] m_6_362(long var1, @NotNull Block var3, @NotNull fb var4) {
      World var10000 = var3.getWorld();
      Intrinsics.checkNotNull(var10000, b(22727, 617379415758734271L ^ var1));
      net.minecraft.world.level.World var5 = (net.minecraft.world.level.World)((CraftWorld)var10000).getHandle();
      BlockPosition var6 = new BlockPosition(var3.getX(), var3.getY(), var3.getZ());
      IBlockData var7 = var5.a_(var6);
      VoxelShape var8 = var4 == fb.radius ? var7.j((IBlockAccess)var5, var6) : var7.k((IBlockAccess)var5, var6);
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

   public static void m_6_363(int var0) {
      fd_6_92 = var0;
   }

   public static int m_6_364() {
      return fd_6_92;
   }

   public static int m_2_365() {
      int var0 = m_6_364();

      try {
         return var0 == 0 ? 14 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 120207028619553L;
      m_6_363(0);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[10];
      int var7 = 0;
      String var6 = "\u0093,¢ÁHA\u009e¦\u009eMPpËcÕ7÷\u0016sªØ*\"Páæ\u0018\u001c÷×\u0089yS\u0001Ó\u0006\u009fKoV\u00adááÔý-\u0089\u009e\u0081ìÑWÛ\u0096úeú\u0002x\u0016éÎ\u0089ÛÉ\fv\u0010\u0004ýV¨¦§R÷ff1\u0089ï¯±~\u0083w\u0081\u0087CAýX\u0089  ¯\u0017\u001bóh5À\u009eNÓtùV?\f{L*Ï¢, ~?ÁW\u000b\u0097×tÒFTó\bVûßûàM\u0080º\u009d{\u000enP\u009d\u0015úþÑÝë\u0094\u0089O µZví\u007f§åXÞ³nèn\u0083v]ÒBf\u0001®éû&\u0013jh-þaE+`¿ñ*\u0088î\u008c\u0005«vî\u0006YÆ§\"£Y´\u0015ÚbÎ´\u0015,{IYÂµJÊáµN%¿¯\u0002\u0017Cã>U\u007fª*8x\u0007`U\u0090OÖD`C\u0013wºFhK\u001cBZe®\u00176bh!³*Ì\u0002\u0080~þyÀq\u0090b°ï\tºÝatL\n1\u0010H\u0019\u0089åT\"æe«Ð?Í\u0015mÛìUï\u0018£\u008f(zWO\n\u009b#Ab\u0000¤)²\u001c*Ï,b\u0082¨\u0091Ê\"¹RfòÏ\"/É\u008b\u0005ê>Æe\u0014!\u000b\u0016áH\u0094\u009f\u0086\u008f]©\u009d\u0010gÎÞ\u008aá\u000eîá`û \u001d\u001aÌ¡©ÏÊ\u001bç±,¨A\u0001µ|Òï\u0016»\u0019sÀ!\u0093Lx\u0088.ÑÅ»Þþ\u001e¸ÚO\u0015\u0088d\u009fÅJa<\u0010%ªüÎ4ÄxÁ¿\"NjØÊ\u001c_]\u00037¤\u0093hËiÍc\f\u0010G\u008f{ôiÖ0Ú\u009f\u000fI[àòSÀ_Ëò*g\u009f^\r8\u009db\u0010õVÙ\u008c\u008bznåù\u0086ïøó¡oK\u0017dC\u0001ÜZ®§wuÅ¨=¥\u0094¿ìW4&\u0002âîYþ\u0018,õ¼\u001e\u008eæÒË \u0080 \u0019Q5N-%t2\u0090ì´\u008bB©¤]\u0088Áò´,\u0006\u001d\u0019îÕ\u0092\u0005¡\u00ad\u0095\u0091<Ýn\u008e>ñ\u0017\u0003¸r¸¯óÜ·\u000f°1Þyµ8A¢7Ü\u00ad\u0092ò\u0011Úê|ûI\u009e|)\u0018È÷U¯\bn*àý38\u009f\t6\\\u0011`¹\u00adû\u0006ËÝ\u0007½â¾§-\b\u0080}á«\u0004üÙ\u0084R\u0017þo½\u0084!ØØæ¨\u009dÿë±øÒ\u0005Vº\u007f\\,l?ú½\u0088.âz\u008fN3§Þ¡7\u009bV³C%û\u0090\u0003Ä\u009d|é\u001c>.\u009aÉ\u00adµ\u009e^â*E¢K\u009cºNµ,\u00adî%[o¹\u0081ç\u0084ÄýÑ\u000bû\u0090÷s\u0094\u000b\u008f\u00172q\u0083\u0016\u009c°÷hÑí\u009cÁÅwÝèK\u008a\u0003\u0012@ðÓ\u0004\u0014+4¦æJ¤ÇS\u0086\u008f\u0010Ø¡Úï¡P÷t°\u0019\u0084Þ0úï³\u0093º\u0002dg©H>c\u0091áó143çþÕGn[Ì\u008e~\u0019\u00991\u0095Ü>à^¨/81Ð\u0003¯×\u001e.>Ê\u0005\u0010Y\u0098ñrÉ\u008e\u009aDÍÖg\u009f\u009bl\u007fUÍlP\u008bÂ}Ì4_÷ÂÉ\u0093Ãl\u0005ÖèuÜ\u0093ðN¤Æ\u001d\u0015ë\"£\u0097\u008c]Bu\u0004\u0086¿Íë\u0092\u0092\u009e\u008296ì¨þ\u000eñÙ»\u0098^Gàø\u0098ã÷µàWèH$Ø¨ÙJ\ttdÏ7øré\u0086?,ôç(\u0006}wú9®-Ò\u009e\u000fK>OúOûéuÝ%?&\u0083\u001bûYµ&ÔÑeªgÊKéh<Üýò\u000e\u0003¥ß\u0011\nÑo\u0080q\u0007Ð\u0088\u0089\u0099S\bÂ\u009cGCìÃÞ\f£G\u0086µ6\u0003t2ë´Æû\u0007tPP\u0088\u001d)Óòí¹Ã3i\u001aüLÞÓ\u0095\u0090¤·èüw\u008eºA:\u009e\núpÇ¡6Ö\u0098¸-CI\u009cJº×#\u001eL*\u001b±¬\u001er\u008cã¾Î]¯Ö\u0088º\u009d¿¶áå\u001c)\u0012M\tÐ¤\u001c_Ëâü9»º;RæB0\u0007Ê5 \u0007&® \u0019§è]=s¡Æ\u001fÿ@\nÜ¶";
      int var8 = "\u0093,¢ÁHA\u009e¦\u009eMPpËcÕ7÷\u0016sªØ*\"Páæ\u0018\u001c÷×\u0089yS\u0001Ó\u0006\u009fKoV\u00adááÔý-\u0089\u009e\u0081ìÑWÛ\u0096úeú\u0002x\u0016éÎ\u0089ÛÉ\fv\u0010\u0004ýV¨¦§R÷ff1\u0089ï¯±~\u0083w\u0081\u0087CAýX\u0089  ¯\u0017\u001bóh5À\u009eNÓtùV?\f{L*Ï¢, ~?ÁW\u000b\u0097×tÒFTó\bVûßûàM\u0080º\u009d{\u000enP\u009d\u0015úþÑÝë\u0094\u0089O µZví\u007f§åXÞ³nèn\u0083v]ÒBf\u0001®éû&\u0013jh-þaE+`¿ñ*\u0088î\u008c\u0005«vî\u0006YÆ§\"£Y´\u0015ÚbÎ´\u0015,{IYÂµJÊáµN%¿¯\u0002\u0017Cã>U\u007fª*8x\u0007`U\u0090OÖD`C\u0013wºFhK\u001cBZe®\u00176bh!³*Ì\u0002\u0080~þyÀq\u0090b°ï\tºÝatL\n1\u0010H\u0019\u0089åT\"æe«Ð?Í\u0015mÛìUï\u0018£\u008f(zWO\n\u009b#Ab\u0000¤)²\u001c*Ï,b\u0082¨\u0091Ê\"¹RfòÏ\"/É\u008b\u0005ê>Æe\u0014!\u000b\u0016áH\u0094\u009f\u0086\u008f]©\u009d\u0010gÎÞ\u008aá\u000eîá`û \u001d\u001aÌ¡©ÏÊ\u001bç±,¨A\u0001µ|Òï\u0016»\u0019sÀ!\u0093Lx\u0088.ÑÅ»Þþ\u001e¸ÚO\u0015\u0088d\u009fÅJa<\u0010%ªüÎ4ÄxÁ¿\"NjØÊ\u001c_]\u00037¤\u0093hËiÍc\f\u0010G\u008f{ôiÖ0Ú\u009f\u000fI[àòSÀ_Ëò*g\u009f^\r8\u009db\u0010õVÙ\u008c\u008bznåù\u0086ïøó¡oK\u0017dC\u0001ÜZ®§wuÅ¨=¥\u0094¿ìW4&\u0002âîYþ\u0018,õ¼\u001e\u008eæÒË \u0080 \u0019Q5N-%t2\u0090ì´\u008bB©¤]\u0088Áò´,\u0006\u001d\u0019îÕ\u0092\u0005¡\u00ad\u0095\u0091<Ýn\u008e>ñ\u0017\u0003¸r¸¯óÜ·\u000f°1Þyµ8A¢7Ü\u00ad\u0092ò\u0011Úê|ûI\u009e|)\u0018È÷U¯\bn*àý38\u009f\t6\\\u0011`¹\u00adû\u0006ËÝ\u0007½â¾§-\b\u0080}á«\u0004üÙ\u0084R\u0017þo½\u0084!ØØæ¨\u009dÿë±øÒ\u0005Vº\u007f\\,l?ú½\u0088.âz\u008fN3§Þ¡7\u009bV³C%û\u0090\u0003Ä\u009d|é\u001c>.\u009aÉ\u00adµ\u009e^â*E¢K\u009cºNµ,\u00adî%[o¹\u0081ç\u0084ÄýÑ\u000bû\u0090÷s\u0094\u000b\u008f\u00172q\u0083\u0016\u009c°÷hÑí\u009cÁÅwÝèK\u008a\u0003\u0012@ðÓ\u0004\u0014+4¦æJ¤ÇS\u0086\u008f\u0010Ø¡Úï¡P÷t°\u0019\u0084Þ0úï³\u0093º\u0002dg©H>c\u0091áó143çþÕGn[Ì\u008e~\u0019\u00991\u0095Ü>à^¨/81Ð\u0003¯×\u001e.>Ê\u0005\u0010Y\u0098ñrÉ\u008e\u009aDÍÖg\u009f\u009bl\u007fUÍlP\u008bÂ}Ì4_÷ÂÉ\u0093Ãl\u0005ÖèuÜ\u0093ðN¤Æ\u001d\u0015ë\"£\u0097\u008c]Bu\u0004\u0086¿Íë\u0092\u0092\u009e\u008296ì¨þ\u000eñÙ»\u0098^Gàø\u0098ã÷µàWèH$Ø¨ÙJ\ttdÏ7øré\u0086?,ôç(\u0006}wú9®-Ò\u009e\u000fK>OúOûéuÝ%?&\u0083\u001bûYµ&ÔÑeªgÊKéh<Üýò\u000e\u0003¥ß\u0011\nÑo\u0080q\u0007Ð\u0088\u0089\u0099S\bÂ\u009cGCìÃÞ\f£G\u0086µ6\u0003t2ë´Æû\u0007tPP\u0088\u001d)Óòí¹Ã3i\u001aüLÞÓ\u0095\u0090¤·èüw\u008eºA:\u009e\núpÇ¡6Ö\u0098¸-CI\u009cJº×#\u001eL*\u001b±¬\u001er\u008cã¾Î]¯Ö\u0088º\u009d¿¶áå\u001c)\u0012M\tÐ¤\u001c_Ëâü9»º;RæB0\u0007Ê5 \u0007&® \u0019§è]=s¡Æ\u001fÿ@\nÜ¶"
         .length();
      char var5 = 136;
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
                     g = new String[10];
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

                  var6 = "\u001a\u008fºã\u008dÞ\u008e\u001e/B\rê,eãZ\u0090v\u000f®7\u0085$O{\tdJ_Pºm\u000f©Ud«\u001b\u0013)-\u0018 ÞÛùlë\u000eÚÙM\u0000%.\u00999\u001cG%\u0012Ìñ`\u009f©þg×_soîxb\u0086\u00adK\u0086ÏÇTô\u0018\rjÃä\f.â\u001aÂ\u0097©\t\né uFçwÌ¹Ù;ÏcL\u0007ûÌvYéRäac*ºLâp©\u0018½\u00800Äúé\u0097ÔO;þ\u0086y$ø|ÆçLÑã\u0006R\u0099Ñ\u001b3ËF4`\u0012uö\u007f\u0083h¯EG\u0001¬\u00114OÉ\f±bG\u001b×\u0082\u00060\u009e~ \u00adó\u0014½HÚâã\tïM%\u0099¢Á\b½\u0090f\u0087Z\u008d~¤lÿ´R\u008að¯Qºæ\"Î«û[¢GB÷ÂÄØðJ\u009bsÄK¼pÕ^.T\u008cQjÇ&ªß<(\u00adß©Qa";
                  var8 = "\u001a\u008fºã\u008dÞ\u008e\u001e/B\rê,eãZ\u0090v\u000f®7\u0085$O{\tdJ_Pºm\u000f©Ud«\u001b\u0013)-\u0018 ÞÛùlë\u000eÚÙM\u0000%.\u00999\u001cG%\u0012Ìñ`\u009f©þg×_soîxb\u0086\u00adK\u0086ÏÇTô\u0018\rjÃä\f.â\u001aÂ\u0097©\t\né uFçwÌ¹Ù;ÏcL\u0007ûÌvYéRäac*ºLâp©\u0018½\u00800Äúé\u0097ÔO;þ\u0086y$ø|ÆçLÑã\u0006R\u0099Ñ\u001b3ËF4`\u0012uö\u007f\u0083h¯EG\u0001¬\u00114OÉ\f±bG\u001b×\u0082\u00060\u009e~ \u00adó\u0014½HÚâã\tïM%\u0099¢Á\b½\u0090f\u0087Z\u008d~¤lÿ´R\u008að¯Qºæ\"Î«û[¢GB÷ÂÄØðJ\u009bsÄK¼pÕ^.T\u008cQjÇ&ªß<(\u00adß©Qa"
                     .length();
                  var5 = 128;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1999;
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
            throw new RuntimeException("me/rerere/matrix/_/0W", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0W" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
