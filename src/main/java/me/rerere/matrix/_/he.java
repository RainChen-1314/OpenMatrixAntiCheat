package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_2Y_148;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.ConfigurationSection;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;

public class he extends kf {
   public static final double fd_6n_1330;
   private int fd_6l_1331;
   private static boolean fd_6u_1332;
   private float fd_63_1333;
   private static boolean fd_6f_1334;
   private float fd_6J_1335;
   private float fd_6A_1336;
   private int fd_8_1337;
   private float fd_7_1338;
   private static boolean fd_6y_1339;
   private static boolean fd_6C_1340;
   private int fd_6__1341;
   private static int fd_6x_1342;
   private static boolean fd_60_1343;
   private float fd_3_1344;
   private long fd_6q_1345;
   public static boolean height;
   private int fd_6w_1346;
   private int fd_9_1347;
   private static boolean fd_6v_1348;
   private float fd_6g_1349;
   private final C_2Y_148 fd_6i_1350;
   private final C_2Y_148 fd_6o_1351;
   private int fd_66_1352;
   private static boolean fd_6M_1353;
   private int fd_6O_1354;
   private long fd_6e_1355;
   private float fd_6Y_1356;
   private static Matrix[] fd_6Q_1357;
   private static final long a = aq.a(7883816517985014151L, 8044018747456770599L, MethodHandles.lookup().lookupClass()).a(274505694709665L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   @Override
   public void h(@NotNull PacketTypeCommon var1, float var2, float var3) {
      long var4 = a ^ 49726235289502L;
      long var6 = var4 ^ 116107058588577L;
      long var8 = var4 ^ 66539074036758L;
      long var10 = var4 ^ 86400592389552L;
      long var12 = var4 ^ 54077980745935L;
      long var14 = var4 ^ 40073485456042L;
      long var16 = var4 ^ 122316035859368L;
      long var18 = var4 ^ 52881161392455L;
      if (height) {
         float var20 = ub.h(var2, this.fd_6g_1349);
         float var21 = ub.h(var3, this.fd_6Y_1356);
         if (rj.fd_6i_1659) {
            Player var10000 = this.h();
            Object[] var10007 = new Object[]{null, null, null, null, var3};
            var10007[3] = var16;
            var10007[2] = var2;
            var10007[1] = var21;
            var10007[0] = var20;
            var10000.sendMessage(m_0_2794(var10007));
         }

         if (this.fd_8_1337 > 0 && fd_6u_1332) {
            if (!(var20 > 0.0F) || var20 % 1.0F != 0.0F || nb.x() - this.fd_6q_1345 < e(19354, 2795302862174177085L ^ var4)) {
               this.fd_66_1352 = d(31734, 753912375568045288L ^ var4);
            } else if (++this.fd_66_1352 > 3) {
               this.fd_66_1352 = d(5049, 4596491144714353829L ^ var4);
               this.h(b(24452, 2925470774852149028L ^ var4), b(14232, 6068496936966829883L ^ var4), 1);
            }
         }

         float var22 = Math.abs(var20 - this.fd_3_1344);
         float var23 = Math.abs(var21 - this.fd_7_1338);
         C_2Y_148 var32 = this.fd_6i_1350;
         Object[] var10004 = new Object[]{null, var22};
         var10004[0] = var8;
         var32.m_0_R0(var10004);
         var32 = this.fd_6o_1351;
         var10004 = new Object[]{null, var23};
         var10004[0] = var8;
         var32.m_0_R0(var10004);
         if (this.fd_6i_1350.m_6_R3(new Object[]{var18}) && this.fd_6o_1351.m_6_R3(new Object[]{var18}) && this.fd_8_1337 > 0 && fd_6M_1353) {
            float var24 = this.fd_6i_1350.m_2_R1(new Object[]{var6});
            float var25 = this.fd_6o_1351.m_2_R1(new Object[]{var6});
            float var26 = this.fd_6i_1350.m_6_R1(new Object[]{var12});
            float var27 = this.fd_6o_1351.m_6_R1(new Object[]{var12});
            boolean var28 = var20 < 1.5F;
            boolean var29 = var24 < 1.0F || var25 < 1.0F && !var28;
            boolean var30 = var26 < 5.0F && var27 > 5.0F && !var28;
            if (var29 && var30) {
               this.fd_6l_1331++;
               if (this.fd_6l_1331 > d(3769, 5191885135752782255L ^ var4)) {
                  String var10001 = b(26978, 4833813578067372503L ^ var4);
                  int var10002 = this.fd_6l_1331;
                  Object[] var10005 = new Object[]{null, var10};
                  var10005[0] = var10002;
                  this.h(var10001, m_4_2796(var10005), fd_6x_1342 / 2);
                  if (this.fd_6l_1331 > d(6718, 2768163344730813751L ^ var4)) {
                     this.fd_6l_1331 = d(30833, 6365134652110051177L ^ var4);
                  }
               }
            } else {
               this.fd_6l_1331 = Math.max(0, this.fd_6l_1331 - 1);
            }
         }

         if (this.fd_9_1347 < 3) {
            this.fd_9_1347++;
            if (this.fd_9_1347 == 2
               && var20 > 20.0F
               && this.fd_6J_1335 > 20.0F
               && Math.abs(var20 - this.fd_6J_1335) <= 3.0F
               && Math.abs(var21 - this.fd_6A_1336) <= 3.0F
               && Math.abs(var3) <= 60.0F
               && fd_6v_1348) {
               this.h(b(26598, 6231539392068806464L ^ var4), b(17706, 4748198427422999942L ^ var4), fd_6x_1342);
            }

            this.fd_6J_1335 = var20;
            this.fd_6A_1336 = var21;
         }

         if (this.fd_8_1337 > 0) {
            if (Math.abs(var3) <= 75.0F) {
               if (var20 > 0.0F && (var21 == 0.0F || this.m_6_2793(var21))) {
                  this.fd_63_1333 = this.fd_63_1333 + Math.min(var20, 5.0F);
                  if (var21 == 0.0F && var20 > 10.0F) {
                     this.fd_63_1333 += 5.0F;
                  }

                  if (this.fd_63_1333 > 50.0F) {
                     if (fd_6f_1334) {
                        this.h(b(19176, 1472784328451181132L ^ var4), b(25849, 3943147298611520599L ^ var4), 2);
                        this.fd_6O_1354 = d(29690, 5896260991143681249L ^ var4);
                     }

                     this.fd_63_1333 = 30.0F;
                  }
               } else {
                  this.fd_63_1333 = Math.max(0.0F, this.fd_63_1333 - (this.fd_63_1333 > 50.0F ? 10.0F : 4.0F));
               }
            }

            long var34 = (long)(var21 * fd_6n_1330);
            long var35 = (long)(this.fd_7_1338 * fd_6n_1330);
            Object[] var37 = new Object[]{null, null, var14};
            var37[1] = var35;
            var37[0] = var34;
            long var31 = this.m_6_2797(var37);
            if (var20 > 0.0F && var21 > 0.0F && this.fd_7_1338 > 0.0F) {
               if (var31 < e(19447, 5017261020565587795L ^ var4)) {
                  this.fd_6__1341++;
                  if (this.fd_6__1341 > d(30833, 6365134652110051177L ^ var4)) {
                     this.fd_6__1341 = d(30833, 6365134652110051177L ^ var4);
                     if (fd_6y_1339 && this.fd_6O_1354 <= 0) {
                        this.h(b(31010, 7119820938948082056L ^ var4), b(7861, 6227285247453175316L ^ var4), 0);
                        this.fd_6O_1354 = d(20136, 8842083953441776059L ^ var4);
                     }
                  }
               } else {
                  this.fd_6__1341 = Math.max(0, this.fd_6__1341 - 1);
               }
            }
         }

         this.fd_6g_1349 = var2;
         this.fd_6Y_1356 = var3;
         this.fd_3_1344 = var20;
         this.fd_7_1338 = var21;
      }
   }

   @Override
   public void x() {
      if (this.fd_8_1337 > 0) {
         this.fd_8_1337--;
      }
   }

   @Override
   public void h(int var1) {
      long var2 = a ^ 130849119362034L;
      if (height) {
         this.fd_9_1347 = d(31734, 753848776276404356L ^ var2);
         this.fd_8_1337 = d(23093, 8503370825507686729L ^ var2);
         long var4 = nb.x() - this.fd_6e_1355;
         if (var4 <= e(15800, 2751576814527696242L ^ var2)) {
            this.fd_6w_1346 = this.fd_6w_1346 + (d(16024, 8931758360228048366L ^ var2) - Math.round((float)var4 / 50.0F));
            if (this.fd_6w_1346 > d(19462, 2899586474581778303L ^ var2)) {
               if (fd_60_1343) {
                  this.h(b(7480, 3978366401967907323L ^ var2), b(28975, 2973998115120975345L ^ var2), fd_6x_1342);
                  this.fd_6O_1354 = d(9286, 6138104681048356670L ^ var2);
               }

               this.fd_6w_1346 = Math.max(0, this.fd_6w_1346 - d(22672, 8240321763779333108L ^ var2));
            }
         } else {
            this.fd_6w_1346 = Math.max(0, this.fd_6w_1346 - d(5170, 5485307637785134919L ^ var2));
         }
      }
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketSendEvent var2, @Nullable PacketWrapper var3) {
      if (var1 == Server.PLAYER_POSITION_AND_LOOK) {
         this.fd_6q_1345 = nb.x();
      }

      return false;
   }

   @Override
   public void z() {
      long var1 = a ^ 130001597710728L;
      ConfigurationSection var3 = this.h();
      fd_6x_1342 = var3.getInt(b(5685, 7667871930126758022L ^ var1), d(27818, 6246657167737349537L ^ var1));
      fd_6f_1334 = var3.getBoolean(b(29276, 7470592093660714211L ^ var1), true);
      fd_6v_1348 = var3.getBoolean(b(10071, 7996512027106460138L ^ var1), true);
      fd_60_1343 = var3.getBoolean(b(16588, 6169579552338290295L ^ var1), true);
      fd_6y_1339 = var3.getBoolean(b(26125, 233132324065247407L ^ var1), true);
      fd_6M_1353 = var3.getBoolean(b(25440, 3452850326517024193L ^ var1), true);
      fd_6u_1332 = var3.getBoolean(b(7224, 1914481816932088454L ^ var1), true);
      fd_6C_1340 = var3.getBoolean(b(18574, 7808186919424503359L ^ var1), true);
   }

   public void m_2_2795(long var1, @NotNull EntityDamageByEntityEvent var3) {
      if (this.fd_6O_1354 > 0) {
         this.fd_6O_1354--;
         if (fd_6C_1340) {
            var3.setCancelled(true);
         }
      }
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      float var4 = Math.abs(var3.getPitch() - var2.getPitch());
      if (var4 > 20.0F) {
         this.fd_6e_1355 = nb.x();
      }
   }

   static {
      long var22 = a ^ 41314133906811L;
      m_6_2798(null);
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[23];
      int var29 = 0;
      String var28 = "~S¦\u00ad¯Ã\u0080'z¹\u009eu\u0080\u0096\u008d³*ÔÑ\"´)©¶¾\u000eÆ\u0087\u008aa½\u00168\u000e¼Ü¾×ññÈÁ¼\"\u0095\u0000Z©\u008ae\u0002ðX$\n¯'ßÔ\u0089È ^\u0016 6ú½Á ã%?\u000f\u0017ËiÚ\u0007\u0017ë³í\u0083÷dh°\u0004 ÔkðË×nË1)-ÀaÀ0\u001aV°É\u0016\u0007\u008a\u009blñ&òäáÖÊ\u0016\u00018>\u00ad\u009aÙ\u001fV\u0007·÷\u001aV+ÖêYÒâôü>yóI\u0091\u009a Æ\"x@çyM+¯\u0083ÈGÍ\u0002\u0012\u0099É±ÅF\u0013Ý,4y?\u0011ò¡} ï`º\u0019`d~\u0016úØr\u0018¯¤ün{ê\fÌþb\u0016\u0092c\u009f°ý6~V\u0098pÉâ~ÜM\u0018@Ìà\u0097\u0093:V\n¡$\u0011 \u009aÐ±sñK¾\u0001\u0083AÜS6æ\u0090ó¹CÂ\u0014ìHËÊ\u00817,¹ëªeEÑ\u009eý»\u008e\u0013\u0089\u0001\u0010I±9\u008e+\u001eÐZh\u001cRñzç\u009dvõ\u008c\u008c\u0016úD~\u0017o\u0004ª\u0091¸¸\u0082%¦n4mñ~ê3FBó/÷3\u0019êäó¶!u Ó}þýÿ\u00928\u008c°\u0005ï\u0081M Ô\u0086tÝV²\u0082|ÆÀ6ÂÂ\u009a,ÿ\u007fÄh\u0080èl\rÐZïË\u0000D`ª\u007f5¸RÕ\u009dI\u001bÂ'W\u000e\u0011ÿ\u009d¯\u0088ªÆRî\u000f0\u008b[ßÓ£Ó\u0097\u0083³\u0087üÝ¼÷Èv^{ðÂÁ\u0011Üµ\u0004\u0096e\u009fè\nB³\u0003~?\u0001\u0087`â-»sëfqÄÍØU\u0005zTò\u0011uî\u009bÙ@\u0001#@\u008aZwI\u001d£ÆX\u0003ªì\u000eÌÙB\u001e\u008d=ù¦¤§\u0004\\\u0083dÍ\u0088&\u0080¯\u0010øØk¡½!\u001d\u0089úE\u008c\u0081¶\u009dîª\u0097ªQ\u0094\"÷¹`ÇZçð++%\u0004õK°\u00adh\u0081\u0013¢\u00929\u000fU¾\r]68GwY³Ò.¼ùÕRgjz'ð \u0017«Îe£q|ûÆ\u009f\u008bD@ÿ0Óó>'<'É¤Uj*,'t\u0018ü_X:\u0087ò¡¯\u0091lÃ+AdÆfwÁûQ\u00adã&WÒX\u0085,~t\u0096þa\u0088í¡\u009ck»?\u009cà\u000e$ÞÔq§0X\u0084ÏM\u0098QôÎ\u0081Ñ\u00870\u000f%\u001c\u0001\u0010ñ¨\u009cy\u0082r{ÒE¶('EªÚ½\u009dÌvwYÜÏÂ\u0006@¹\u0014\u0098\u0091D\u0096ö#\u0099\u000bWÍ\u0084h©âÜÅ-w¢Å\u0085·Ù .ËýÍò\u0015\u00adñã\u008c Ó\u0015Ó\u0085t8\u0013;\u001f1üftI\u009e\u009c\u008fcq¦Õ¾î\u008bèt\u0005 õ½\u007fÅ!³CèÎ2\u007f\u001c\u0080:JÚ \u008dx\u0010þ\u009fq\u0099#LpÐu3\u0015\u001d@däÛ>\u0004¾\n´pü\u0093Û^Q2d\u0083Û½æ\u0087³Ú\u0098Ýá\u0089+\u0000ê/$êa\u0005\u0013ÜùÐ\u008cð÷ã\u009b\u0085\u008c\u0012Z\u009d\u0016#Ü/\u000e¦\u008aXMÓ.|¾ÚÛX±á\u008a\u0084ªþìp\u008fÃF?\u0081ÛÑâ_:¶×\u00ad\u0011\\\u000e\u0099 äÿ\u008401eBëõµp\u0091\u0081\u0097¢¶êþ6|¡Û\u001bªXÉ\u009eNð\u0017Ñ\u000bíÌÙñJB÷ ¿-b\u0019¿ë\u001d\u008cÝÃj\u000f\u009d\u001cXx\u0097\u0007\u0088\u0013©ø@r\u00105\u0081ë({\u0004ö\u0015ä\r0èMÐd\u0097ÖåFÿàÛ\u0099@µ\u000bUF^²\u009dx\u0006´ÿ\u009bDàx\u008e\"\u0081\u0089\u0091í\u00009\u009díÉ\u001c=ßBçú÷¢ÂkñÛ(Ë\u008a¸9\u00ad\u001d¿ö\u0087\u000e}¬øR[\u008a¢\u0014âHÎ^\u0083X¦cè\u008e\u0099bLþ~\u001fäIÛ©±XP·1\u009aU\u009b»\u0089(\u0086\u001e$jªs3É\u0099õ\u0099Å\u0091s¨¨/\u0088bA¥&(úC¸X3nÐ\u0092³\u0083q¦nO\u000ed\u009e¸FøÖ¯\u009cÝ0.jÙ\u0083\u0001u\u0013á±T\u0018°Ç\u00958xgß°dbÈ¼-@·°ï÷#\\`\u0010K!û\u0086RÙ\u008fóò_ë\u0088§ÓÀY\u0004é3\u0092Ü¡w\u0018©ð¯ã\u0018KZLÞ\u0018é\u0015{ßoÑ2L\u0018\u009cµí4\u009b\u0095àcO~\u001dVü ¨\u00969è7I¶åØ¯½!µ·i\u0091=¹Ä>îõÂ\u0017\u0094@\u001e\u00adÉU7ôXï¶c\u0014ÍFxuÌÒmó\\º\u0018\u0088\u001aÚË\u0095yVþ\u009b\u0010õêC\u001f\u0083£ùKÏü=¶kÝ\bWðÚ\u0081hèÆtNµ\u00adÜàl\u009dÔ³¬Ù\u0084\u0090Ð\u001a/*v=\u000eÁ¹\tX-\u0087²7\u0092\u0001\u0019Ñ\u00adò%\"!âBe";
      int var30 = "~S¦\u00ad¯Ã\u0080'z¹\u009eu\u0080\u0096\u008d³*ÔÑ\"´)©¶¾\u000eÆ\u0087\u008aa½\u00168\u000e¼Ü¾×ññÈÁ¼\"\u0095\u0000Z©\u008ae\u0002ðX$\n¯'ßÔ\u0089È ^\u0016 6ú½Á ã%?\u000f\u0017ËiÚ\u0007\u0017ë³í\u0083÷dh°\u0004 ÔkðË×nË1)-ÀaÀ0\u001aV°É\u0016\u0007\u008a\u009blñ&òäáÖÊ\u0016\u00018>\u00ad\u009aÙ\u001fV\u0007·÷\u001aV+ÖêYÒâôü>yóI\u0091\u009a Æ\"x@çyM+¯\u0083ÈGÍ\u0002\u0012\u0099É±ÅF\u0013Ý,4y?\u0011ò¡} ï`º\u0019`d~\u0016úØr\u0018¯¤ün{ê\fÌþb\u0016\u0092c\u009f°ý6~V\u0098pÉâ~ÜM\u0018@Ìà\u0097\u0093:V\n¡$\u0011 \u009aÐ±sñK¾\u0001\u0083AÜS6æ\u0090ó¹CÂ\u0014ìHËÊ\u00817,¹ëªeEÑ\u009eý»\u008e\u0013\u0089\u0001\u0010I±9\u008e+\u001eÐZh\u001cRñzç\u009dvõ\u008c\u008c\u0016úD~\u0017o\u0004ª\u0091¸¸\u0082%¦n4mñ~ê3FBó/÷3\u0019êäó¶!u Ó}þýÿ\u00928\u008c°\u0005ï\u0081M Ô\u0086tÝV²\u0082|ÆÀ6ÂÂ\u009a,ÿ\u007fÄh\u0080èl\rÐZïË\u0000D`ª\u007f5¸RÕ\u009dI\u001bÂ'W\u000e\u0011ÿ\u009d¯\u0088ªÆRî\u000f0\u008b[ßÓ£Ó\u0097\u0083³\u0087üÝ¼÷Èv^{ðÂÁ\u0011Üµ\u0004\u0096e\u009fè\nB³\u0003~?\u0001\u0087`â-»sëfqÄÍØU\u0005zTò\u0011uî\u009bÙ@\u0001#@\u008aZwI\u001d£ÆX\u0003ªì\u000eÌÙB\u001e\u008d=ù¦¤§\u0004\\\u0083dÍ\u0088&\u0080¯\u0010øØk¡½!\u001d\u0089úE\u008c\u0081¶\u009dîª\u0097ªQ\u0094\"÷¹`ÇZçð++%\u0004õK°\u00adh\u0081\u0013¢\u00929\u000fU¾\r]68GwY³Ò.¼ùÕRgjz'ð \u0017«Îe£q|ûÆ\u009f\u008bD@ÿ0Óó>'<'É¤Uj*,'t\u0018ü_X:\u0087ò¡¯\u0091lÃ+AdÆfwÁûQ\u00adã&WÒX\u0085,~t\u0096þa\u0088í¡\u009ck»?\u009cà\u000e$ÞÔq§0X\u0084ÏM\u0098QôÎ\u0081Ñ\u00870\u000f%\u001c\u0001\u0010ñ¨\u009cy\u0082r{ÒE¶('EªÚ½\u009dÌvwYÜÏÂ\u0006@¹\u0014\u0098\u0091D\u0096ö#\u0099\u000bWÍ\u0084h©âÜÅ-w¢Å\u0085·Ù .ËýÍò\u0015\u00adñã\u008c Ó\u0015Ó\u0085t8\u0013;\u001f1üftI\u009e\u009c\u008fcq¦Õ¾î\u008bèt\u0005 õ½\u007fÅ!³CèÎ2\u007f\u001c\u0080:JÚ \u008dx\u0010þ\u009fq\u0099#LpÐu3\u0015\u001d@däÛ>\u0004¾\n´pü\u0093Û^Q2d\u0083Û½æ\u0087³Ú\u0098Ýá\u0089+\u0000ê/$êa\u0005\u0013ÜùÐ\u008cð÷ã\u009b\u0085\u008c\u0012Z\u009d\u0016#Ü/\u000e¦\u008aXMÓ.|¾ÚÛX±á\u008a\u0084ªþìp\u008fÃF?\u0081ÛÑâ_:¶×\u00ad\u0011\\\u000e\u0099 äÿ\u008401eBëõµp\u0091\u0081\u0097¢¶êþ6|¡Û\u001bªXÉ\u009eNð\u0017Ñ\u000bíÌÙñJB÷ ¿-b\u0019¿ë\u001d\u008cÝÃj\u000f\u009d\u001cXx\u0097\u0007\u0088\u0013©ø@r\u00105\u0081ë({\u0004ö\u0015ä\r0èMÐd\u0097ÖåFÿàÛ\u0099@µ\u000bUF^²\u009dx\u0006´ÿ\u009bDàx\u008e\"\u0081\u0089\u0091í\u00009\u009díÉ\u001c=ßBçú÷¢ÂkñÛ(Ë\u008a¸9\u00ad\u001d¿ö\u0087\u000e}¬øR[\u008a¢\u0014âHÎ^\u0083X¦cè\u008e\u0099bLþ~\u001fäIÛ©±XP·1\u009aU\u009b»\u0089(\u0086\u001e$jªs3É\u0099õ\u0099Å\u0091s¨¨/\u0088bA¥&(úC¸X3nÐ\u0092³\u0083q¦nO\u000ed\u009e¸FøÖ¯\u009cÝ0.jÙ\u0083\u0001u\u0013á±T\u0018°Ç\u00958xgß°dbÈ¼-@·°ï÷#\\`\u0010K!û\u0086RÙ\u008fóò_ë\u0088§ÓÀY\u0004é3\u0092Ü¡w\u0018©ð¯ã\u0018KZLÞ\u0018é\u0015{ßoÑ2L\u0018\u009cµí4\u009b\u0095àcO~\u001dVü ¨\u00969è7I¶åØ¯½!µ·i\u0091=¹Ä>îõÂ\u0017\u0094@\u001e\u00adÉU7ôXï¶c\u0014ÍFxuÌÒmó\\º\u0018\u0088\u001aÚË\u0095yVþ\u009b\u0010õêC\u001f\u0083£ùKÏü=¶kÝ\bWðÚ\u0081hèÆtNµ\u00adÜàl\u009dÔ³¬Ù\u0084\u0090Ð\u001a/*v=\u000eÁ¹\tX-\u0087²7\u0092\u0001\u0019Ñ\u00adò%\"!âBe"
         .length();
      char var27 = ' ';
      int var36 = -1;

      label81:
      while (true) {
         String var37 = var28.substring(++var36, var36 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var37.getBytes("ISO-8859-1"));
            String var53 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var53;
                  if ((var36 += var27) >= var30) {
                     f = var31;
                     g = new String[23];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[18];
                     int var14 = 0;
                     String var15 = "sß¶\u0088\u0092ð0\u008f´\u0080F\u0001s\u0092\u009ck8Ü6«î\u009c\u0014¹4ÐqJC²ª\u0015óFÍ\u00840\u001dVM\u0018¬£ÿ\u009c|ÁÎ@\u0084ïY\r7\b\u0012½Ç&êøæ\u0089Ù\u008f+ì5\u008eiªØóuFHu±Ô*\f\u001f\u007f\u008cõ\u0016\u008d-\u008b\u008d\u0004ÿbç.¶z_ÑÀ\u0014ôæz³¤R0¯®çgQ£¯60\u000fÜ}[y{k!\u0013Ï)";
                     int var16 = "sß¶\u0088\u0092ð0\u008f´\u0080F\u0001s\u0092\u009ck8Ü6«î\u009c\u0014¹4ÐqJC²ª\u0015óFÍ\u00840\u001dVM\u0018¬£ÿ\u009c|ÁÎ@\u0084ïY\r7\b\u0012½Ç&êøæ\u0089Ù\u008f+ì5\u008eiªØóuFHu±Ô*\f\u001f\u007f\u008cõ\u0016\u008d-\u008b\u008d\u0004ÿbç.¶z_ÑÀ\u0014ôæz³¤R0¯®çgQ£¯60\u000fÜ}[y{k!\u0013Ï)"
                        .length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var57 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var19 = var57;
                           byte[] var21 = var11.doFinal(
                              new byte[]{
                                 (byte)(var19 >>> 56),
                                 (byte)(var19 >>> 48),
                                 (byte)(var19 >>> 40),
                                 (byte)(var19 >>> 32),
                                 (byte)(var19 >>> 24),
                                 (byte)(var19 >>> 16),
                                 (byte)(var19 >>> 8),
                                 (byte)var19
                              }
                           );
                           long var68 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var63) {
                              case 0:
                                 var40[var10001] = var68;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[18];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[4];
                                    int var3 = 0;
                                    String var4 = "\u0005¼&£;\u0003\u0013±l¦ÙÂ¼\u008f4È";
                                    int var5 = "\u0005¼&£;\u0003\u0013±l¦ÙÂ¼\u008f4È".length();
                                    byte var2 = 0;

                                    label47:
                                    while (true) {
                                       int var49 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var49, var2).getBytes("ISO-8859-1");
                                       long[] var42 = var6;
                                       var49 = var3++;
                                       long var60 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var66 = -1;

                                       while (true) {
                                          long var8 = var60;
                                          byte[] var10 = var0.doFinal(
                                             new byte[]{
                                                (byte)(var8 >>> 56),
                                                (byte)(var8 >>> 48),
                                                (byte)(var8 >>> 40),
                                                (byte)(var8 >>> 32),
                                                (byte)(var8 >>> 24),
                                                (byte)(var8 >>> 16),
                                                (byte)(var8 >>> 8),
                                                (byte)var8
                                             }
                                          );
                                          var68 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var66) {
                                             case 0:
                                                var42[var49] = var68;
                                                if (var2 >= var5) {
                                                   p = var6;
                                                   q = new Long[4];
                                                   fd_6n_1330 = Math.pow(2.0, 24.0);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "\u0016º¾B\u008dòl¤ea\u008aèhVâ\u009c";
                                                var5 = "\u0016º¾B\u008dòl¤ea\u008aèhVâ\u009c".length();
                                                var2 = 0;
                                          }

                                          byte var51 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var51, var2).getBytes("ISO-8859-1");
                                          var42 = var6;
                                          var49 = var3++;
                                          var60 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var40[var10001] = var68;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "\u0089\u0081_=kÔf\u009f\u009dz´ª¿b¢¨";
                                 var16 = "\u0089\u0081_=kÔf\u009f\u009dz´ª¿b¢¨".length();
                                 var13 = 0;
                           }

                           byte var48 = var13;
                           var13 += 8;
                           var18 = var15.substring(var48, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var57 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var36);
                  break;
               default:
                  var31[var29++] = var53;
                  if ((var36 += var27) < var30) {
                     var27 = var28.charAt(var36);
                     continue label81;
                  }

                  var28 = "v\u0082\u008c\u0011Û?1°\u0004÷'î¤ HIÝò<\u0084W®âÚZ\u0086ì\u0019\u008a\t\u0099\u0095w.¯\u0091?L0\u0001\nùK\u009fÃìû·è7áÓ¹H,\u0007Þx¦»Q6ÃÏ\u009b±Äô/Ü\u0019|*<q\u008f\u009eüL\nA²Ú©f\u0096Â\u0006Ãç£u\u0096\u0005Kû°\u0000\u0087¦Òi\u00adù\u0018L$Â;¼¡\u008eî\bâP\u0090æ¸+\u009a&:\u0017UpÛ\bX";
                  var30 = "v\u0082\u008c\u0011Û?1°\u0004÷'î¤ HIÝò<\u0084W®âÚZ\u0086ì\u0019\u008a\t\u0099\u0095w.¯\u0091?L0\u0001\nùK\u009fÃìû·è7áÓ¹H,\u0007Þx¦»Q6ÃÏ\u009b±Äô/Ü\u0019|*<q\u008f\u009eüL\nA²Ú©f\u0096Â\u0006Ãç£u\u0096\u0005Kû°\u0000\u0087¦Òi\u00adù\u0018L$Â;¼¡\u008eî\bâP\u0090æ¸+\u009a&:\u0017UpÛ\bX"
                     .length();
                  var27 = 'h';
                  var36 = -1;
            }

            var37 = var28.substring(++var36, var36 + var27);
            var10001 = 0;
         }
      }
   }

   public he(mk var1) {
      long var2 = a ^ 126835599745598L;
      super(var1);
      this.fd_6O_1354 = d(5921, 45951768896535952L ^ var2);
      this.fd_6w_1346 = d(31734, 753844058413601096L ^ var2);
      this.fd_6__1341 = d(31734, 753844058413601096L ^ var2);
      this.fd_63_1333 = 0.0F;
      this.fd_9_1347 = d(17809, 5390729873580863267L ^ var2);
      this.fd_6i_1350 = new C_2Y_148(d(31981, 3561801476145288794L ^ var2));
      this.fd_6o_1351 = new C_2Y_148(d(5695, 3100527944646720640L ^ var2));
      this.fd_6l_1331 = d(31734, 753844058413601096L ^ var2);
      this.fd_66_1352 = d(31734, 753844058413601096L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.angle});
   }

   public static void m_6_2798(Matrix[] var0) {
      fd_6Q_1357 = var0;
   }

   public static Matrix[] m_6_2799() {
      return fd_6Q_1357;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27902;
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
            throw new RuntimeException("me/rerere/matrix/_/he", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/he" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 833;
      if (m[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = l[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = (Object[])n.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/he", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         m[var3] = var15;
      }

      return m[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/he" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24828;
      if (q[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = p[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = (Object[])r.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/he", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         q[var3] = var15;
      }

      return q[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/he" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
