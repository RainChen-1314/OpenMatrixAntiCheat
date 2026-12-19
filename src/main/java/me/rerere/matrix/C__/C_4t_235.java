package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.bb;
import me.rerere.matrix._.cj;
import me.rerere.matrix._.ja;
import me.rerere.matrix._.jb;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.qb;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.sb;
import me.rerere.matrix._.ta;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.vehicle.VehicleEnterEvent;

public class C_4t_235 extends kf {
   private long fd_3_927;
   private static List fd_6y_928;
   private static int fd_8_929;
   private static boolean fd_6x_930;
   private int fd_7_931;
   private int fd_9_932;
   private int fd_6C_933;
   private static int fd_6g_934;
   private double fd_6i_935;
   private static final long a = aq.a(2292168211872935761L, 2527886488485509209L, MethodHandles.lookup().lookupClass()).a(189159097734940L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long p;

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 111450114266424L;
      long var6 = var4 ^ 8427350509302L;
      long var8 = var4 ^ 6042996250059L;
      long var10 = var4 ^ 67018920421115L;
      long var12 = var4 ^ 16009680691411L;
      long var14 = var4 ^ 24473742076848L;
      long var16 = var4 ^ 8282556598205L;
      long var18 = var4 ^ 128722229561967L;
      Player var20 = var1.getPlayer();
      if (fd_6x_930 && var20.isInsideVehicle() && var20.getVehicle() != null) {
         if (rb.m_9_3414(var20) || rb.m_4_3405(var2)) {
            this.fd_6C_933 = d(151, 7919352357157073029L ^ var4);
         }

         if (this.fd_6C_933 > 0) {
            this.fd_6C_933--;
            return;
         }

         Entity var21 = var20.getVehicle();
         if (rb.m_0_3408(var2) || rb.m_5_3403(var20) || var21.getLocation().getBlock().isLiquid()) {
            this.fd_3_927 = System.currentTimeMillis();
         }

         double var22 = var3.getY() - var2.getY();
         boolean var24 = false;
         if (!var21.isOnGround() && rb.r(var2) && !rb.m_5_3403(var20) && ja.n(var2.getBlock().getRelative(BlockFace.DOWN).getType())) {
            this.fd_7_931++;
            if (var22 < 0.0) {
               this.fd_9_932++;
            }
         }

         if (var21.isOnGround() || ta.z(var3)) {
            this.fd_7_931 = d(11039, 5035377746891954956L ^ var4);
            this.fd_9_932 = d(22634, 3840808708827457663L ^ var4);
         }

         if (var22 == 0.0 && var21.getLocation().getY() % 1.0 == 0.0 && var21.getLocation().getBlock().getRelative(BlockFace.DOWN).getType().isSolid()) {
            this.fd_7_931 = d(22634, 3840808708827457663L ^ var4);
            this.fd_9_932 = d(22634, 3840808708827457663L ^ var4);
         }

         if (var22 >= 0.0) {
            this.fd_9_932 = d(22634, 3840808708827457663L ^ var4);
         }

         if (rb.m_0_3404(new Object[]{var21.getType()}) && !rb.m_8_3407(var2, var8)) {
            if (this.fd_7_931 > 2 && var22 >= 0.0) {
               String var10001 = b(16679, 9075948501775985504L ^ var4);
               double var10003 = cj.h(var22);
               Object[] var10007 = new Object[]{null, null, var21.getType().name().toLowerCase(), this.fd_7_931};
               var10007[1] = var10003;
               var10007[0] = var10;
               this.h(var10001, m_4_1978(var10007), 2);
               var24 = true;
            }

            if (var22 < 0.0) {
               if (this.fd_9_932 > 1) {
                  double var25 = this.fd_6i_935 - 0.0399;
                  if (var25 < 0.0
                     && Math.abs(var22) < Math.abs(var25) * 0.95
                     && ja.n(var3.getBlock().getType())
                     && ja.n(var3.getBlock().getRelative(BlockFace.DOWN).getType())
                     && !rb.e(var2)
                     && !rb.h(var2, ja.x())) {
                     String var31 = b(3107, 3965050924578236015L ^ var4);
                     double var10002 = cj.h(var22);
                     double var39 = cj.h(var25);
                     String var10004 = var21.getType().name().toLowerCase();
                     int var10006 = this.fd_7_931;
                     Object[] var10009 = new Object[]{null, null, null, null, null, this.fd_9_932};
                     var10009[4] = var10006;
                     var10009[3] = var6;
                     var10009[2] = var10004;
                     var10009[1] = var39;
                     var10009[0] = var10002;
                     this.h(var31, m_1_1974(var10009), 2);
                     var24 = true;
                  }
               }

               if (ja.n(var2.getBlock().getRelative(BlockFace.DOWN).getType()) && System.currentTimeMillis() - this.fd_3_927 > p) {
                  sb var10000 = jb.h(var20);
                  Object[] var10005 = new Object[]{null, null, 0.5};
                  var10005[1] = 1.0;
                  var10005[0] = 0.5;
                  sb var28 = var10000.m_6_R3(var10005);
                  if (!var28.m_6_3528(var2.getWorld(), var14)) {
                     double var26 = qb.m_6_3308(var2, var3);
                     if (var26 > 0.42) {
                        String var32 = b(86, 9107222296002652692L ^ var4);
                        var10005 = new Object[]{null, cj.h(var26)};
                        var10005[0] = var16;
                        this.h(var32, m_5_1975(var10005), 2);
                        var24 = true;
                        if (var26 > 1.0) {
                           var1.setTo(var2);
                        }
                     }
                  }
               }
            }
         }

         if ((
               var21.getType() == EntityType.HORSE
                  || var21.getType() == EntityType.SKELETON_HORSE
                  || var21.getType() == EntityType.ZOMBIE_HORSE
                  || var21.getType() == EntityType.DONKEY
            )
            && !((LivingEntity)var21).isLeashed()) {
            double var29 = ((AbstractHorse)var21).getAttribute(bb.radius.h()).getValue();
            if (this.fd_7_931 > d(192, 3440196348555063508L ^ var4) && var22 >= 0.0 && !rb.m_5_3403(var20)) {
               boolean var27 = false;
               if (w.x(w.salt) && rb.h(var2, Material.SCAFFOLDING)) {
                  var27 = true;
               }

               if (!var27 && !rb.x(var21.getLocation(), false) && !rb.m_h_R1(var21.getLocation()) && !rb.e(var2)) {
                  String var33 = b(811, 8499501464713226611L ^ var4);
                  double var37 = cj.h(var22);
                  String var40 = var21.getType().name().toLowerCase();
                  int var43 = this.fd_7_931;
                  double var45 = cj.h(var29);
                  Object[] var10008 = new Object[]{null, null, null, null, var12};
                  var10008[3] = var45;
                  var10008[2] = var43;
                  var10008[1] = var40;
                  var10008[0] = var37;
                  this.h(var33, m_0_1977(var10008), 2);
                  var24 = true;
               }
            }

            if (var22 < 0.0
               && this.fd_6i_935 < 0.0
               && this.fd_7_931 > 5
               && !var21.isOnGround()
               && !rb.m_8_3407(var2, var8)
               && Math.abs(var22) < 0.075
               && Math.abs(this.fd_6i_935) < 0.075
               && !ta.z(var3)
               && ja.m_9_2879(new Object[]{var3.getBlock()})
               && ja.n(var3.getBlock().getRelative(BlockFace.DOWN).getType())
               && !rb.h(var2, ja.x())) {
               String var34 = b(25694, 4917113148001717763L ^ var4);
               double var38 = cj.h(var22);
               Object[] var46 = new Object[]{null, var18};
               var46[0] = var38;
               this.h(var34, m_9_1979(var46), 1);
            }
         }

         if (w.x(w.pitch) && var21 instanceof Llama && this.fd_7_931 > d(23831, 6551818543332633863L ^ var4) && var22 >= 0.0 && !rb.m_5_3403(var20)) {
            boolean var30 = false;
            if (w.x(w.salt) && rb.h(var2, Material.SCAFFOLDING)) {
               var30 = true;
            }

            if (!var30 && !rb.x(var21.getLocation(), false) && !rb.m_h_R1(var21.getLocation()) && !rb.e(var2)) {
               String var35 = b(811, 8499501464713226611L ^ var4);
               double var41 = cj.h(var22);
               Object[] var47 = new Object[]{null, null, var21.getType().name().toLowerCase(), this.fd_7_931};
               var47[1] = var41;
               var47[0] = var10;
               this.h(var35, m_4_1978(var47), 2);
               var24 = true;
            }
         }

         if (var21.getType() == EntityType.PIG
            && !((LivingEntity)var21).isLeashed()
            && this.fd_7_931 > 5
            && var22 >= 0.0
            && !rb.x(var21.getLocation(), false)
            && !rb.m_h_R1(var21.getLocation())) {
            String var36 = b(811, 8499501464713226611L ^ var4);
            double var42 = cj.h(var22);
            Object[] var48 = new Object[]{null, null, var21.getType().name().toLowerCase(), this.fd_7_931};
            var48[1] = var42;
            var48[0] = var10;
            this.h(var36, m_4_1978(var48), 2);
            var24 = true;
         }

         if (var24) {
            if (fd_8_929 > 0 && this.h() >= fd_8_929) {
               var1.setTo(var2);
            }

            if (fd_6g_934 > 0 && this.h() >= fd_6g_934) {
               var20.leaveVehicle();
            }
         }

         this.fd_6i_935 = var22;
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 96156970077580L;
      fd_6x_930 = this.h().getBoolean(b(1652, 7834046981931480197L ^ var1), true);
      fd_8_929 = this.h().getInt(b(18402, 1055234879743096073L ^ var1), 4);
      fd_6g_934 = this.h().getInt(b(18727, 6380998950535953354L ^ var1), d(27289, 1698139716889559612L ^ var1));
      fd_6y_928 = this.h().getStringList(b(26438, 5448279605916161468L ^ var1));
      if (fd_6y_928 == null) {
         fd_6y_928 = new ArrayList();
      }
   }

   public void m_6_1976(@NotNull VehicleEnterEvent var1, long var2) {
      if (fd_6y_928 != null && !fd_6y_928.isEmpty()) {
         String var4 = var1.getVehicle().getType().name();
         Player var5 = (Player)var1.getEntered();

         for (String var7 : fd_6y_928) {
            if (var4.equalsIgnoreCase(var7)) {
               var1.setCancelled(true);
               var5.sendMessage(b(14918, 6807289208159359679L ^ var2));
               return;
            }
         }
      }
   }

   public C_4t_235(mk var1) {
      long var2 = a ^ 17288098599558L;
      super(var1);
      this.fd_6C_933 = d(22634, 3840763233940172737L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.depth});
   }

   static {
      long var16 = a ^ 779404276771L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[23];
      int var23 = 0;
      String var22 = "\u0019Ì?pà³®Øn¤íg\u0098Åôs ÁÛn¨ª+H\u001aÅ?U\u0092£@Ë¼\u008d\u009fZt?lJbÑäêo\"\u0084CF8Þ\u0010|\u00adQó!\f¢çI\u0015M\u0005i\u009eËÇa¯=dý\u0085\u00141Öbb\u009fÝ]0¡\u0099\"K\u0003©kªÑ\u0007eÃ5÷\u0089¢îû4\u001bºTK\u0010HÈ{\u0096\u008cú´ª :¶#\u0003\u0010\u000ey(¬\u008bybÍ¡,¼ÇXÿB\r9ùÌ\u0084Túô\u0006ÞRþ\u001c\u001bb²v\u008c6á\u000b\u0097Ë\u0004è\u0085-® Ñ?\u00adä¤ÐLô\u0094x7íÚ\u0010i(.¼óÍ\u0010^`\u0089çW O\u00058ã= \u00aduÍ\u0082\u0016|t'\u008d§N>\u009dË_\u0011:_w\u0007I\u001eoäù\u0099ïZqf\u000f\u00028\u0016gsìÊ_éÖñ\u00adóÒãv\u0018RÐÀtÆ\u0093æ2\u0080=ïäc\nQË·þÌ\u0092\u001fÄ:\u000b-\u008fÞ\u0096°u5~×\u000f\u0019l3\u0090ë9\u0016(¤^kæè\u0018æ\u0006\u0002ØP\u008ePÏcé\u0095äFÿ\u0084h\u001ba¨7Ôt\u009bÃ#Ó\u0096\u0096\u0016\u000e iDo\u0018\u0015î\u0012¢\u0081ß\u0010\u0015nk\u009f<C+Lá¤!äQ\u0093g\u009a0\u0010²ä\u001c\u008b\u0003~Ô\u0090P*;\u0013?\u008dWN\u0010\u0080,üM\r£Ò\u0000Þx]¼vBnï\u0010ö\u001aªâ\u008eêûñÖÕÂ¨\u0016B²Õ ì£ôØ\u009f]µñDü\u0095Ó\u009a\u0099À\u00852åP\u0002 e¶åà\u0098Û®ÇÙ¯¯\u0010@\u008e\u0082ñÜ\u008bhÚnDµ<9.ÕW\u0010\u0006Ö\u000b\u00158¼\u00ad\u001fm\u008fG\u0083C\u0096 }(ðêÅü%\u00adQ\u001b\u009bpN\u0017d_½w\u0098,\b&Y1wÁ¹¹\u0085!c=«\u0093âªïKå\u008eS\u0097\u0010Ò\u001c\u0005\u009dÁ3\u008b°Æ\u0000¨¯%ì§¸8v\u0096\u0003c2`Y\u009c\u009aÚå\u0082\u0097\u009a\u0099â(¼'pÑ\u009e©éû3ëévq´oNx\u0012ÿ¤v<\u0085M\u009e\u001b/;\t¦\u0082wB\u000fa*OVO(\u0014\u001f¯\\\u0086\u0099\u008c©JgYgT'A\u0091\u001eY\")Á\u0082Á4AºÎÐÇ\u0096\u0090W\u0089{`qß8½ê\u0010¾=\u0001As¯É\u0019°;\u00877\u0095U\\\u0006";
      int var24 = "\u0019Ì?pà³®Øn¤íg\u0098Åôs ÁÛn¨ª+H\u001aÅ?U\u0092£@Ë¼\u008d\u009fZt?lJbÑäêo\"\u0084CF8Þ\u0010|\u00adQó!\f¢çI\u0015M\u0005i\u009eËÇa¯=dý\u0085\u00141Öbb\u009fÝ]0¡\u0099\"K\u0003©kªÑ\u0007eÃ5÷\u0089¢îû4\u001bºTK\u0010HÈ{\u0096\u008cú´ª :¶#\u0003\u0010\u000ey(¬\u008bybÍ¡,¼ÇXÿB\r9ùÌ\u0084Túô\u0006ÞRþ\u001c\u001bb²v\u008c6á\u000b\u0097Ë\u0004è\u0085-® Ñ?\u00adä¤ÐLô\u0094x7íÚ\u0010i(.¼óÍ\u0010^`\u0089çW O\u00058ã= \u00aduÍ\u0082\u0016|t'\u008d§N>\u009dË_\u0011:_w\u0007I\u001eoäù\u0099ïZqf\u000f\u00028\u0016gsìÊ_éÖñ\u00adóÒãv\u0018RÐÀtÆ\u0093æ2\u0080=ïäc\nQË·þÌ\u0092\u001fÄ:\u000b-\u008fÞ\u0096°u5~×\u000f\u0019l3\u0090ë9\u0016(¤^kæè\u0018æ\u0006\u0002ØP\u008ePÏcé\u0095äFÿ\u0084h\u001ba¨7Ôt\u009bÃ#Ó\u0096\u0096\u0016\u000e iDo\u0018\u0015î\u0012¢\u0081ß\u0010\u0015nk\u009f<C+Lá¤!äQ\u0093g\u009a0\u0010²ä\u001c\u008b\u0003~Ô\u0090P*;\u0013?\u008dWN\u0010\u0080,üM\r£Ò\u0000Þx]¼vBnï\u0010ö\u001aªâ\u008eêûñÖÕÂ¨\u0016B²Õ ì£ôØ\u009f]µñDü\u0095Ó\u009a\u0099À\u00852åP\u0002 e¶åà\u0098Û®ÇÙ¯¯\u0010@\u008e\u0082ñÜ\u008bhÚnDµ<9.ÕW\u0010\u0006Ö\u000b\u00158¼\u00ad\u001fm\u008fG\u0083C\u0096 }(ðêÅü%\u00adQ\u001b\u009bpN\u0017d_½w\u0098,\b&Y1wÁ¹¹\u0085!c=«\u0093âªïKå\u008eS\u0097\u0010Ò\u001c\u0005\u009dÁ3\u008b°Æ\u0000¨¯%ì§¸8v\u0096\u0003c2`Y\u009c\u009aÚå\u0082\u0097\u009a\u0099â(¼'pÑ\u009e©éû3ëévq´oNx\u0012ÿ¤v<\u0085M\u009e\u001b/;\t¦\u0082wB\u000fa*OVO(\u0014\u001f¯\\\u0086\u0099\u008c©JgYgT'A\u0091\u001eY\")Á\u0082Á4AºÎÐÇ\u0096\u0090W\u0089{`qß8½ê\u0010¾=\u0001As¯É\u0019°;\u00877\u0095U\\\u0006"
         .length();
      char var21 = 16;
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = b(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     f = var25;
                     g = new String[23];
                     n = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[6];
                     int var8 = 0;
                     String var9 = "k'úò1\u0095|ØM0D\u0018ÁwþÉí×\u009dñ®æÀµýqÚýàÑB(";
                     int var10 = "k'úò1\u0095|ØM0D\u0018ÁwþÉí×\u009dñ®æÀµýqÚýàÑB(".length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)(var13 >>> 56),
                                 (byte)(var13 >>> 48),
                                 (byte)(var13 >>> 40),
                                 (byte)(var13 >>> 32),
                                 (byte)(var13 >>> 24),
                                 (byte)(var13 >>> 16),
                                 (byte)(var13 >>> 8),
                                 (byte)var13
                              }
                           );
                           long var55 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    l = var11;
                                    m = new Integer[6];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = -5666988963779146558L;
                                    byte[] var4 = var0.doFinal(
                                       new byte[]{
                                          (byte)(var2 >>> 56),
                                          (byte)(var2 >>> 48),
                                          (byte)(var2 >>> 40),
                                          (byte)(var2 >>> 32),
                                          (byte)(var2 >>> 24),
                                          (byte)(var2 >>> 16),
                                          (byte)(var2 >>> 8),
                                          (byte)var2
                                       }
                                    );
                                    long var50 = (var4[0] & 255L) << 56
                                       | (var4[1] & 255L) << 48
                                       | (var4[2] & 255L) << 40
                                       | (var4[3] & 255L) << 32
                                       | (var4[4] & 255L) << 24
                                       | (var4[5] & 255L) << 16
                                       | (var4[6] & 255L) << 8
                                       | var4[7] & 255L;
                                    byte var41 = -1;
                                    p = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "ýMàè\u0013?\u0098×\u008bc$åck©0";
                                 var10 = "ýMàè\u0013?\u0098×\u008bc$åck©0".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = (var12[0] & 255L) << 56
                              | (var12[1] & 255L) << 48
                              | (var12[2] & 255L) << 40
                              | (var12[3] & 255L) << 32
                              | (var12[4] & 255L) << 24
                              | (var12[5] & 255L) << 16
                              | (var12[6] & 255L) << 8
                              | var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "\u0012\n!±\r\u0098è4\u0011®g\u0097\u0014\u0015°©%\u0003\u0001U\u0096\u008fuwêç£C\u0012¼Ý\u009dW.ømÝ\n»ñ@Ì¢-\u0080\u0099m¹c®ý^>FyØ\u0085 Y÷\u009c=tQxø\u0088;\u0094®=\u001fÝ#»\u009bdSÕ,8!\no\u0010\"ÃFrïX±\u0011$¡á§\u007f\u0010Ðß%\"&1";
                  var24 = "\u0012\n!±\r\u0098è4\u0011®g\u0097\u0014\u0015°©%\u0003\u0001U\u0096\u008fuwêç£C\u0012¼Ý\u009dW.ømÝ\n»ñ@Ì¢-\u0080\u0099m¹c®ý^>FyØ\u0085 Y÷\u009c=tQxø\u0088;\u0094®=\u001fÝ#»\u009bdSÕ,8!\no\u0010\"ÃFrïX±\u0011$¡á§\u007f\u0010Ðß%\"&1"
                     .length();
                  var21 = '(';
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14518;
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
            throw new RuntimeException("me/rerere/matrix/_/4t", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4t" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8938;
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
            throw new RuntimeException("me/rerere/matrix/_/4t", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4t" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
