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
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_19_R3.block.CraftBlock;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_19_R3.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class C_4W_211 implements e {
   @NotNull
   private final MethodHandle fd_4_788;
   @NotNull
   private final MethodHandle fd_1_789;
   @NotNull
   private final MethodHandle fd_2_790;
   @NotNull
   private final MethodHandle fd_8_791;
   @NotNull
   private final MethodHandle fd_0_792;
   @NotNull
   private final MethodHandle fd_6_793;
   @NotNull
   private final MethodHandle fd_5_794;
   @NotNull
   private final MethodHandle fd_9_795;
   private static String fd_7_796;
   private static final long a = aq.a(8920006806919579031L, 6520997115858918950L, MethodHandles.lookup().lookupClass()).a(8576173035359L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   public C_4W_211() {
      long var1 = a ^ 27685327227758L;
      long var3 = var1 ^ 128796155693072L;
      super();
      Class var10001 = qc.m_2_3322(var3, b(31459, 2499004010939774071L ^ var1));
      Class[] var10004 = new Class[0];
      this.fd_0_792 = qc.h(var10001.getDeclaredMethod(a_.b("C", var10001, var10004), var10004));
      var10001 = qc.m_2_3322(var3, b(8515, 3218821161608425435L ^ var1));
      Class[] var5 = new Class[]{int.class, int.class, int.class};
      this.fd_5_794 = qc.m_6_3316(var10001.getDeclaredConstructor(var5));
      Method[] var6 = qc.m_2_3322(var3, b(13321, 8385402606985034386L ^ var1)).getDeclaredMethods();
      C_4W_211 var13 = this;
      boolean var7 = false;
      int var8 = 0;
      int var9 = var6.length;

      Method var10000;
      while (true) {
         if (var8 >= var9) {
            var10000 = null;
            break;
         }

         Method var10 = var6[var8];
         Method var11 = var10;
         boolean var12 = false;
         if (Intrinsics.areEqual(var11.getName(), b(19160, 46218927733982277L ^ var1))) {
            var10000 = var10;
            break;
         }

         var8++;
      }

      Method var14 = var10000;
      if (var14 != null) {
         MethodHandle var19 = qc.h(var14);
         if (var19 != null) {
            var13.fd_4_788 = var19;
            var6 = qc.m_2_3322(var3, b(13216, 2232863918904982833L ^ var1)).getDeclaredMethods();
            var13 = this;
            var7 = false;
            var8 = 0;
            var9 = var6.length;

            while (true) {
               if (var8 >= var9) {
                  var10000 = null;
                  break;
               }

               Method var35 = var6[var8];
               Method var38 = var35;
               boolean var41 = false;
               if (Intrinsics.areEqual(var38.getName(), "j") && var38.getParameterCount() == 2) {
                  var10000 = var35;
                  break;
               }

               var8++;
            }

            Method var15 = var10000;
            if (var15 != null) {
               MethodHandle var21 = qc.h(var15);
               if (var21 != null) {
                  var13.fd_1_789 = var21;
                  var6 = qc.m_2_3322(var3, b(18056, 8858209259034691608L ^ var1)).getDeclaredMethods();
                  var13 = this;
                  var7 = false;
                  var8 = 0;
                  var9 = var6.length;

                  while (true) {
                     if (var8 >= var9) {
                        var10000 = null;
                        break;
                     }

                     Method var36 = var6[var8];
                     Method var39 = var36;
                     boolean var42 = false;
                     if (Intrinsics.areEqual(var39.getName(), "k") && var39.getParameterCount() == 2) {
                        var10000 = var36;
                        break;
                     }

                     var8++;
                  }

                  Method var16 = var10000;
                  if (var16 != null) {
                     MethodHandle var23 = qc.h(var16);
                     if (var23 != null) {
                        var13.fd_2_790 = var23;
                        var10001 = qc.m_2_3322(var3, b(18056, 8858209259034691608L ^ var1));
                        var10004 = new Class[0];
                        this.fd_6_793 = qc.h(var10001.getDeclaredMethod(a_.b("b", var10001, var10004), var10004));
                        var10001 = qc.m_2_3322(var3, b(12075, 6110083330960761266L ^ var1));
                        var5 = new Class[]{boolean.class};
                        this.fd_9_795 = qc.h(var10001.getDeclaredMethod(a_.b("c", var10001, var5), var5));
                        var6 = qc.m_2_3322(var3, b(32015, 5137999521563308957L ^ var1)).getDeclaredMethods();
                        var13 = this;
                        var7 = false;
                        var8 = 0;
                        var9 = var6.length;

                        while (true) {
                           if (var8 >= var9) {
                              var10000 = null;
                              break;
                           }

                           Method var37 = var6[var8];
                           Method var40 = var37;
                           boolean var43 = false;
                           if (Intrinsics.areEqual(var40.getName(), "i") && Intrinsics.areEqual(var40.getReturnType(), float.class)) {
                              var10000 = var37;
                              break;
                           }

                           var8++;
                        }

                        Method var18 = var10000;
                        if (var18 != null) {
                           MethodHandle var25 = qc.h(var18);
                           if (var25 != null) {
                              var13.fd_8_791 = var25;
                              return;
                           }
                        }

                        throw new IllegalStateException(b(4802, 1388512919477165149L ^ var1).toString());
                     }
                  }

                  throw new IllegalStateException(b(25654, 878740831309327008L ^ var1).toString());
               }
            }

            throw new IllegalStateException(b(13569, 932345954600434589L ^ var1).toString());
         }
      }

      throw new IllegalStateException(b(20603, 7180743257711632104L ^ var1).toString());
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   @NotNull
   public Object m_6_1819(@NotNull Block var1, long var2, byte var4) {
      long var5 = var2 << 8 | (long)var4 << 56 >>> 56;
      Intrinsics.checkNotNull(var1, b(15932, 5322782177383946046L ^ var5));
      CraftBlock var7 = (CraftBlock)var1;
      return (Object)this.fd_6_793.invoke((IBlockData)var7.getNMS());
   }

   @NotNull
   public sb[] m_6_1820(long var1, @NotNull Block var3, @NotNull fb var4) {
      World var10000 = var3.getWorld();
      Intrinsics.checkNotNull(var10000, b(29873, 3948239086585376459L ^ var1));
      WorldServer var5 = ((CraftWorld)var10000).getHandle();
      Object var6 = (Object)this.fd_5_794.invoke((int)var3.getX(), (int)var3.getY(), (int)var3.getZ());
      Object var7 = (Object)this.fd_4_788.invoke((WorldServer)var5, (Object)var6);
      VoxelShape var8 = var4 == fb.radius
         ? (VoxelShape)this.fd_1_789.invoke((Object)var7, (WorldServer)var5, (Object)var6)
         : (VoxelShape)this.fd_2_790.invoke((Object)var7, (WorldServer)var5, (Object)var6);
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

   public float m_6_1821(@NotNull Player var1, long var2, @NotNull Block var4) {
      return var4.getBreakSpeed(var1);
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 58625778633239L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      Object var7 = this.m_6_1819(var1, var4, (byte)var6);
      return (float)this.fd_8_791.invoke((Object)var7);
   }

   public boolean m_6_1822(@NotNull Entity var1) {
      return var1.isOnGround();
   }

   public boolean m_6_1823(@NotNull World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2, var3);
   }

   public void m_6_1824(@NotNull Entity var1, boolean var2, long var3) {
      MethodHandle var10000 = this.fd_9_795;
      Intrinsics.checkNotNull(var1, b(14429, 2264248136845912013L ^ var3));
      var10000.invoke((net.minecraft.world.entity.Entity)((CraftEntity)var1).getHandle(), (boolean)var2);
   }

   @NotNull
   public sb m_6_1825(long var1, @NotNull Entity var3) {
      BoundingBox var4 = var3.getBoundingBox();
      return new sb(var4.getMinX(), var4.getMinY(), var4.getMinZ(), var4.getMaxX(), var4.getMaxY(), var4.getMaxZ());
   }

   public void m_6_1826(long var1, byte var3, @NotNull Player var4) {
      long var5 = var1 << 8 | (long)var3 << 56 >>> 56;
      Intrinsics.checkNotNull(var4, b(12101, 4661982699660476469L ^ var5));
      EntityPlayer var7 = ((CraftPlayer)var4).getHandle();
      this.fd_0_792.invoke((EntityPlayer)var7);
   }

   public int m_6_1827(@NotNull ItemStack var1, @NotNull LivingEntity var2, long var3) {
      net.minecraft.world.item.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return var5.c().b(var5);
   }

   @Nullable
   public C_6E_258 m_6_1828(@NotNull World var1, @NotNull Vector var2, @NotNull Vector var3, double var4) {
      RayTraceResult var10000 = var1.rayTraceBlocks(var2.toLocation(var1), var3, var4);
      if (var10000 == null) {
         return null;
      }

      RayTraceResult var6 = var10000;
      return new C_6E_258(var6.getHitPosition(), var6.getHitBlock(), var6.getHitEntity(), var6.getHitBlockFace());
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      AttributeInstance var10000 = var1.getAttribute(bb.radius.m_1_2526(new Object[0]));
      Intrinsics.checkNotNull(var10000);
      return (float)var10000.getValue();
   }

   @NotNull
   public sb m_6_1829(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   public static void m_6_1830(String var0) {
      fd_7_796 = var0;
   }

   public static String m_6_1831() {
      return fd_7_796;
   }

   static {
      m_6_1830(null);
      long var0 = a ^ 72519121438508L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[16];
      int var7 = 0;
      String var6 = "\r\u0016pE0<o¤èG;´\u001eæl\u000bâlá_¤\u0086÷,¢(\u0011\u0004&\u008eþóÍñ\f\u0095vÿ=¼tb\u008a\u0082õ\u0086\u0092\u0007\u000eÊ?\u0082÷o;^³BT´Kôx\t\f¨5éC\u0089êu¶\u0013\u001d@½@Ø·üà\u0083\u008dó³PoB\u0085G\u00adBHßUo%\u00adònûP_ÐÊ\u0018úqØ¾bºuè!£ÀÜaXÕbz³\fk\u00178©52~3\u001e\u0096ed\u0015\u001b@«\u001bÉ!U>\u0097\u0004Õ_Þ\u0084hsÇÇ,Ä»Ô\u008dùùIRØý\u0089ü\u0016\u000e{û@\u0019\tOÖh`îJ \u001a\u0088§Ü|Õ¨ÚêÈ\u008a|Q\u009c\u0095\u0000â*£\u0098kî#«\tV§*y\u009f\u0002Ídxi'JývÄF\u0013\u0019ÜË,\u008dm:³¿\u000eQ\u001fÚ\u0006(2\u0005\u0004íe·\u000bFs¨ªÌþ\u0082-®â0v\u0013Qr\u0085up`ªWêÐOÇ\u001f÷\u009d¬)\u0082ñ\"Á²\u0010âÒ`\u009b\u009cÅp\u008a¤\u00074ÏÝ\u001bÝd\u009e\u008c\u0007oo\u009c\u0013Ëå\u000eHO0\u001f \u0002ìm\u0085)\u0003k@\u0010\u0087Â²\u008cÄ\u001b8·\u0083T¢0\u0096\u008c6A\u0095|ûEÞ8ìð\r4¼i¤\r=à\u0094\u009b{\u008e\u0002Ì\u0006çQ\u0006B³SUø\u001c¾vø\u0015ª;Ö*tøþ\u0014\u0089·\u0001PÛÂ¤£\u00ad\u0080Ú¿1)>oéW\u0086ªÂF\u000f \u008b5\u001dúî¨e\u0011+êb\u0005Ù\u001d4\u0084N\"%\u0090Ú¢Ly,ð\bx\u0005Ot\u0083»\u000e\u0082\u009fSu\u0080c ½+H\u0015\u0092h)\u0080ð\u001b&ý\u0091ÞÍ\u0002ðÖ\u008dPTÔb%å\u0017\u0006§è3Ù×ß\u0093\fS2\u009cÆb\u009b¡\u0000K0ËäË²6vÿ3z¯Ã¿\u0098[ïúÖ&Æ\u0001Ê]&°aµfg\u0089\u0083\u001f]\u0085\u001bù\u009bÿ6\u0001uÿð°ó¹\u009b²L4òû\u0010\t¨¤8ôº4\u0015½\u001c\u0080^WJ^Òi\u0095\u00022tL\u0097Dp¹í§Py\u008e¿põô!\fåûîÍï&ò°È¹\u0010ÙÅ&FÍ¦ì\u008fö\tDc(ª\u0099hë\u0087\u00939Xq\u001eØ ¥Ìt\u0090\u009d%¨³\u009be´\u00ad\u0006<$\u0016Y=H\u0085\f\u000eðÍ\u0088¯Y\u0004\u0010¹J®kÆ\u0015&1µñXÉÕÄîFH\"Î\u008bÍ\u001aæ\u0016-Q \u0087ó\u001a\u008b\u0006îóð\u009c¢\u0095¨rê²~æßÒ8Ï@¯ÆØé%ÆÐZeeÿ]ù:[Ã\"\u0099ü\u001efæK\u0081ÿâ\u0084í!¡Î_\u0016\u0083<£õ]òe8\u008fÆ\u001fpÿ1\u001fÀËÔ´V.RcG\u001f}Ëk5â\u0001y&!¥bIÜ\u007fû7©8\u008bº\u0018±·hÏØMÒ\u009b\u001d\f{I:U9ÈAá\u0088\f´Ißus\u0097KäÙ\u0011`^±J\u008e\u0096\u0002Ñ¡·\u0013%\u0089ÂuC\u009aÕxÆl\u0003\u0012¬bþ³ÔÖzÜ\u0016r©¢\u0002â\u0017Å\u0001ñÞÍnù\u001d\u0000ÐdÅ!d¥U\u0092\u009dUC*Iýasã^º\u0015Ç\u0087ñ7I8\u001c\u0015úï\u008eîf\u0000d\u008c·aá8å¿NÃ\u0011Fq\\\u0002±ÌèÖjjr\t\u0004:\u009fÄÿZ\u0018\u0090\u009eÀªÇùÎª\u0014\u0087\u008f\u0010\f³(ÛWÆ\u0001ø®O{¨Ý\u008aÔ\u009e\bÿ\u0013r\u0093\u0088 î\u009eKêCY,\u0019ÉEÑ\u008c>Ïï\u0010\u001a5ûK(\u0017ÚÃðü²ÔRO\u0005J3\u008b²PFÆ\u0095\u00178°\u0083Úºs(ù0â¬B\u000f\u0005\u00ad¡c\u009bÐ\u0082ü";
      int var8 = "\r\u0016pE0<o¤èG;´\u001eæl\u000bâlá_¤\u0086÷,¢(\u0011\u0004&\u008eþóÍñ\f\u0095vÿ=¼tb\u008a\u0082õ\u0086\u0092\u0007\u000eÊ?\u0082÷o;^³BT´Kôx\t\f¨5éC\u0089êu¶\u0013\u001d@½@Ø·üà\u0083\u008dó³PoB\u0085G\u00adBHßUo%\u00adònûP_ÐÊ\u0018úqØ¾bºuè!£ÀÜaXÕbz³\fk\u00178©52~3\u001e\u0096ed\u0015\u001b@«\u001bÉ!U>\u0097\u0004Õ_Þ\u0084hsÇÇ,Ä»Ô\u008dùùIRØý\u0089ü\u0016\u000e{û@\u0019\tOÖh`îJ \u001a\u0088§Ü|Õ¨ÚêÈ\u008a|Q\u009c\u0095\u0000â*£\u0098kî#«\tV§*y\u009f\u0002Ídxi'JývÄF\u0013\u0019ÜË,\u008dm:³¿\u000eQ\u001fÚ\u0006(2\u0005\u0004íe·\u000bFs¨ªÌþ\u0082-®â0v\u0013Qr\u0085up`ªWêÐOÇ\u001f÷\u009d¬)\u0082ñ\"Á²\u0010âÒ`\u009b\u009cÅp\u008a¤\u00074ÏÝ\u001bÝd\u009e\u008c\u0007oo\u009c\u0013Ëå\u000eHO0\u001f \u0002ìm\u0085)\u0003k@\u0010\u0087Â²\u008cÄ\u001b8·\u0083T¢0\u0096\u008c6A\u0095|ûEÞ8ìð\r4¼i¤\r=à\u0094\u009b{\u008e\u0002Ì\u0006çQ\u0006B³SUø\u001c¾vø\u0015ª;Ö*tøþ\u0014\u0089·\u0001PÛÂ¤£\u00ad\u0080Ú¿1)>oéW\u0086ªÂF\u000f \u008b5\u001dúî¨e\u0011+êb\u0005Ù\u001d4\u0084N\"%\u0090Ú¢Ly,ð\bx\u0005Ot\u0083»\u000e\u0082\u009fSu\u0080c ½+H\u0015\u0092h)\u0080ð\u001b&ý\u0091ÞÍ\u0002ðÖ\u008dPTÔb%å\u0017\u0006§è3Ù×ß\u0093\fS2\u009cÆb\u009b¡\u0000K0ËäË²6vÿ3z¯Ã¿\u0098[ïúÖ&Æ\u0001Ê]&°aµfg\u0089\u0083\u001f]\u0085\u001bù\u009bÿ6\u0001uÿð°ó¹\u009b²L4òû\u0010\t¨¤8ôº4\u0015½\u001c\u0080^WJ^Òi\u0095\u00022tL\u0097Dp¹í§Py\u008e¿põô!\fåûîÍï&ò°È¹\u0010ÙÅ&FÍ¦ì\u008fö\tDc(ª\u0099hë\u0087\u00939Xq\u001eØ ¥Ìt\u0090\u009d%¨³\u009be´\u00ad\u0006<$\u0016Y=H\u0085\f\u000eðÍ\u0088¯Y\u0004\u0010¹J®kÆ\u0015&1µñXÉÕÄîFH\"Î\u008bÍ\u001aæ\u0016-Q \u0087ó\u001a\u008b\u0006îóð\u009c¢\u0095¨rê²~æßÒ8Ï@¯ÆØé%ÆÐZeeÿ]ù:[Ã\"\u0099ü\u001efæK\u0081ÿâ\u0084í!¡Î_\u0016\u0083<£õ]òe8\u008fÆ\u001fpÿ1\u001fÀËÔ´V.RcG\u001f}Ëk5â\u0001y&!¥bIÜ\u007fû7©8\u008bº\u0018±·hÏØMÒ\u009b\u001d\f{I:U9ÈAá\u0088\f´Ißus\u0097KäÙ\u0011`^±J\u008e\u0096\u0002Ñ¡·\u0013%\u0089ÂuC\u009aÕxÆl\u0003\u0012¬bþ³ÔÖzÜ\u0016r©¢\u0002â\u0017Å\u0001ñÞÍnù\u001d\u0000ÐdÅ!d¥U\u0092\u009dUC*Iýasã^º\u0015Ç\u0087ñ7I8\u001c\u0015úï\u008eîf\u0000d\u008c·aá8å¿NÃ\u0011Fq\\\u0002±ÌèÖjjr\t\u0004:\u009fÄÿZ\u0018\u0090\u009eÀªÇùÎª\u0014\u0087\u008f\u0010\f³(ÛWÆ\u0001ø®O{¨Ý\u008aÔ\u009e\bÿ\u0013r\u0093\u0088 î\u009eKêCY,\u0019ÉEÑ\u008c>Ïï\u0010\u001a5ûK(\u0017ÚÃðü²ÔRO\u0005J3\u008b²PFÆ\u0095\u00178°\u0083Úºs(ù0â¬B\u000f\u0005\u00ad¡c\u009bÐ\u0082ü"
         .length();
      char var5 = 128;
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
                     g = new String[16];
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

                  var6 = "Öl\u009dÿ\u0084ªÞc\u008d2?µ+±l\u000fÉ¯g/\fB¦3óhÙ\u001d\u0087¼Q7;\u0015ÝâÃÆ%h\u0080Ç\u0099·«zC\"\t\u0006\\\u001fÒ\u008b\u009f\u0081å\u009aÏÃ|n4m\u0093\u0005\u001cîþLZ¦\u000f\u0001{jÿ©!\u0002\u0095BU´õ\u0095Lq6\u0002\u0006ùô/³\u0004Ö>ÞÊ\u008e\u001de1ñ\u0089rö|f¶-ï\u0087ìºöÿ(7ë\b4\u0094\u00153WÛNö^ó\u009e3ÁxüKkð29ð9\u0083)\u001cÑ{©RÚÐ#\u0083\u0001ZåõFõ@_êù8z©¥";
                  var8 = "Öl\u009dÿ\u0084ªÞc\u008d2?µ+±l\u000fÉ¯g/\fB¦3óhÙ\u001d\u0087¼Q7;\u0015ÝâÃÆ%h\u0080Ç\u0099·«zC\"\t\u0006\\\u001fÒ\u008b\u009f\u0081å\u009aÏÃ|n4m\u0093\u0005\u001cîþLZ¦\u000f\u0001{jÿ©!\u0002\u0095BU´õ\u0095Lq6\u0002\u0006ùô/³\u0004Ö>ÞÊ\u008e\u001de1ñ\u0089rö|f¶-ï\u0087ìºöÿ(7ë\b4\u0094\u00153WÛNö^ó\u009e3ÁxüKkð29ð9\u0083)\u001cÑ{©RÚÐ#\u0083\u0001ZåõFõ@_êù8z©¥"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18112;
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
            throw new RuntimeException("me/rerere/matrix/_/4W", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4W" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
