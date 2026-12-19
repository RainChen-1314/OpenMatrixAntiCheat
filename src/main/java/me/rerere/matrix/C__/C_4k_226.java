package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.la;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.ta;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.ConfigurationSection;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class C_4k_226 extends kf {
   private static int fd_6u_863;
   private static double fd_6e_864;
   private static boolean fd_6n_865;
   private static double fd_6g_866;
   private static boolean fd_6w_867;
   private int fd_6__868;
   private static boolean fd_6q_869;
   private static boolean fd_6J_870;
   private static int fd_6y_871;
   private static double fd_3_872;
   private static final Map fd_7_873;
   private static int fd_6f_874;
   public static boolean fd_6Q_875;
   private static boolean fd_6A_876;
   private static boolean fd_6x_877;
   private static double fd_6o_878;
   private static int fd_6O_879;
   private static final Predicate fd_8_880;
   private long fd_6C_881;
   private static boolean fd_9_882;
   @Nullable
   private C_2k_161 fd_6i_883;
   private static String[] fd_60_884;
   private static final long a = aq.a(7257285668477046362L, -2139171554561748351L, MethodHandles.lookup().lookupClass()).a(226083654090150L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long p;

   public void m_4_1915(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 112747460029620L;
      if (this.fd_6i_883 != null) {
         this.fd_6i_883.m_3_1486(new Object[]{var4});
         this.fd_6i_883 = null;
         this.fd_6__868 = d(2320, 5131328534740354464L ^ var2);
      }
   }

   public static void m_1_1916(Object[] var0) {
      Player var2 = (Player)var0[0];
      int var1 = (Integer)var0[1];
      fd_7_873.put(var2, var1);
   }

   @Override
   public void z() {
      long var1 = a ^ 93793066270857L;
      ConfigurationSection var3 = this.h();
      fd_6f_874 = var3.getInt(b(24537, 5733726876993587349L ^ var1), 5);
      fd_6Q_875 = var3.getBoolean(b(2155, 7313754937601416992L ^ var1), true);
      fd_6o_878 = var3.getDouble(b(22075, 3435908114913821042L ^ var1), 3.0);
      fd_3_872 = var3.getDouble(b(4378, 3437094388086490706L ^ var1), 1.0);
      fd_6e_864 = var3.getDouble(b(24720, 4064356386136700882L ^ var1), 2.0);
      fd_6g_866 = var3.getDouble(b(23980, 4571198165739965169L ^ var1), 0.5);
      fd_6q_869 = var3.getBoolean(b(31458, 1246796352488975782L ^ var1), true);
      fd_6J_870 = var3.getBoolean(b(1600, 7320709370949161216L ^ var1), true);
      fd_9_882 = var3.getBoolean(b(20629, 5747681727591712722L ^ var1), false);
      fd_6n_865 = var3.getBoolean(b(2670, 6119542392589507885L ^ var1), true);
      fd_6y_871 = var3.getInt(b(379, 959620384474027572L ^ var1), d(11756, 2523232165326275702L ^ var1));
      fd_6u_863 = var3.getInt(b(25227, 8594794856229189079L ^ var1), d(23726, 2333045900116342070L ^ var1));
      fd_6O_879 = var3.getInt(b(23552, 8838965470634150725L ^ var1), d(13520, 4461320344832859468L ^ var1));
      fd_6A_876 = var3.getBoolean(b(29205, 1379286600305386840L ^ var1), true);
      fd_6x_877 = var3.getBoolean(b(27413, 5267085422006352987L ^ var1), false);
      fd_6w_867 = var3.getBoolean(b(7295, 5453063855310097205L ^ var1), false);
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 47681299038294L;
      if (this.fd_6i_883 != null && la.h(var2)) {
         int var6 = la.h(var3);
         if (var6 == this.fd_6i_883.m_2_R0(new Object[0])) {
            FoliaSupport.INSTANCE.runTaskAsync(() -> {
               long var1x = a ^ 123226714729126L;
               long var3x = var1x ^ 132859955770697L;
               this.fd_6i_883.m_5_1477(new Object[]{var3x});
               return Unit.INSTANCE;
            });
            this.h(b(28691, 756957548476147594L ^ var4), b(21878, 2166098625878655720L ^ var4), fd_6f_874);
            this.fd_6__868 = this.fd_6__868 + fd_6O_879;
            this.fd_6C_881 = System.currentTimeMillis();
            return true;
         }
      }

      return false;
   }

   public C_4k_226(mk var1) {
      long var2 = a ^ 73536060001501L;
      super(var1);
      this.fd_6__868 = d(18589, 8075577701415873872L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.angle});
   }

   @Override
   public void x() {
      long var1 = a ^ 100301422521232L;
      long var3 = var1 ^ 76786997341262L;
      long var5 = var1 ^ 84198358544846L;
      long var7 = var1 ^ 13593458580644L;
      long var9 = var1 ^ 26759693527770L;
      long var11 = var1 ^ 50361470116486L;
      long var13 = var1 ^ 82283389251504L;
      long var15 = var1 ^ 69428748043200L;
      if (this.fd_6i_883 != null && this.fd_6__868 > 0 && --this.fd_6__868 == 0) {
         this.fd_6i_883.m_3_1486(new Object[]{var11});
         this.fd_6i_883 = null;
      }

      if (!fd_7_873.isEmpty()) {
         Player var17 = this.h().z();
         if (fd_7_873.containsKey(var17)) {
            int var18 = (Integer)fd_7_873.get(var17);
            fd_7_873.remove(var17);
            if (this.fd_6i_883 != null) {
               this.fd_6i_883.m_3_1486(new Object[]{var11});
               this.fd_6i_883 = null;
            }

            String var19 = this.m_0_1913(new Object[]{var17, var13});
            UUID var10005 = UUID.randomUUID();
            boolean var10006 = !fd_6J_870;
            Object[] var10009 = new Object[]{null, var9};
            var10009[0] = var10006;
            this.fd_6i_883 = new C_2k_161(var17, var19, var10005, C_1L_80.m_6_R0(var10009), this.m_6_1912(var17.getLocation().clone()));
            this.fd_6i_883.fd_6g_558 = !fd_6A_876;
            this.fd_6i_883.fd_6C_548 = (boolean)d(12248, 6060654788967722335L ^ var1);
            this.fd_6i_883.m_7_1484(new Object[]{var3});
            this.fd_6i_883.m_9_1476(new Object[]{var15});
            if (fd_6A_876) {
               this.fd_6i_883.m_6y_1482(new Object[]{var7});
            } else {
               this.fd_6i_883.m_6_1456(new PotionEffect(PotionEffectType.INVISIBILITY, d(4266, 7357781496956441132L ^ var1), 0, false, false), var5);
            }

            this.fd_6__868 = var18;
         }
      }
   }

   public void m_2_1919(long var1, @NotNull EntityDamageByEntityEvent var3) {
      long var4 = var1 ^ 57838709854830L;
      long var6 = var1 ^ 51875570001871L;
      long var8 = var1 ^ 137508666434180L;
      long var10 = var1 ^ 115563484714234L;
      long var12 = var1 ^ 112575426364501L;
      long var14 = var1 ^ 86216664890848L;
      if (fd_6Q_875) {
         if (var3.getCause() == DamageCause.ENTITY_ATTACK) {
            if (!fd_6n_865 || var3.getEntityType() == EntityType.PLAYER) {
               if (this.fd_6i_883 == null && !fd_9_882) {
                  Player var16 = (Player)var3.getDamager();
                  Location var17 = var16.getLocation();
                  if (var3.getEntityType() == EntityType.PLAYER) {
                     String var18 = var3.getEntity().getName();
                     UUID var10005 = UUID.randomUUID();
                     boolean var10006 = !fd_6J_870;
                     Object[] var10009 = new Object[]{null, var10};
                     var10009[0] = var10006;
                     this.fd_6i_883 = new C_2k_161(var16, var18, var10005, C_1L_80.m_6_R0(var10009), this.m_2_1918(var6, var17.clone()));
                  } else {
                     String var19 = C_1L_80.m_6_R2(new Object[]{var12});
                     UUID var20 = UUID.randomUUID();
                     boolean var21 = !fd_6J_870;
                     Object[] var22 = new Object[]{null, var10};
                     var22[0] = var21;
                     this.fd_6i_883 = new C_2k_161(var16, var19, var20, C_1L_80.m_6_R0(var22), this.m_2_1918(var6, var17.clone()));
                  }

                  this.fd_6i_883.fd_6g_558 = !fd_6A_876;
                  this.fd_6i_883.fd_6C_548 = (boolean)d(14440, 2386900998093145292L ^ var1);
                  this.fd_6i_883.m_7_1484(new Object[]{var4});
                  this.fd_6i_883.m_9_1476(new Object[]{var14});
                  if (fd_6A_876) {
                     this.fd_6i_883.m_6y_1482(new Object[]{var8});
                  }

                  this.fd_6__868 = fd_6y_871;
               } else {
                  this.fd_6__868 = this.fd_6__868 + fd_6u_863;
               }
            }
         }
      }
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 113682081519677L;
      long var6 = var4 ^ 108024469432898L;
      long var8 = var4 ^ 106011179828352L;
      long var10 = var4 ^ 3816907059309L;
      if (this.fd_6__868 > 0 && this.fd_6i_883 != null) {
         if (fd_6q_869) {
            Location var12 = this.m_2_1918(var6, var3.clone());
            var12.setPitch((float)(Math.random() * 30.0 - 0.5));
            var12.setYaw((float)(var12.getYaw() + Math.random()));
            boolean var13 = ta.z(var12);
            Matrix.m_x_R0().m_h_R6().h(() -> {
               long var3x = a ^ 88080350962876L;
               long var5 = var3x ^ 95751005190145L;
               long var7 = var3x ^ 57208216898796L;
               if (this.fd_6i_883 != null) {
                  try {
                     this.fd_6i_883.m_6_1485(var5, var12, var13, fd_6g_866);
                     double var9 = Math.random();
                     if (var9 < 0.1) {
                        this.fd_6i_883.m_9_1476(new Object[]{var7});
                     }
                  } catch (NullPointerException var11) {
                  }
               }
            });
         } else {
            Location var16 = this.m_2_1918(var6, var3.clone());
            var16.setPitch((float)(Math.random() * 30.0 - 0.5));
            var16.setYaw((float)(var16.getYaw() + Math.random()));
            boolean var17 = ta.z(var16);
            this.fd_6i_883.m_6_1485(var8, var16, var17, fd_6g_866);
            double var14 = Math.random();
            if (var14 < 0.1) {
               this.fd_6i_883.m_9_1476(new Object[]{var10});
            }
         }
      }
   }

   @Override
   public void h(@NotNull PlayerChangedWorldEvent var1) {
      long var2 = a ^ 46097311545308L;
      long var4 = var2 ^ 104558072217290L;
      if (this.fd_6i_883 != null) {
         this.fd_6__868 = d(18589, 8075618441843201617L ^ var2);
         this.fd_6i_883.m_3_1486(new Object[]{var4});
      }
   }

   static {
      m_6_1922(null);
      long var16 = a ^ 67289558174326L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[18];
      int var23 = 0;
      String var22 = "\u0013Uõ\u00adS\u008asùYÁ\u0007TüõZ`\u0018$pÇ\u009aæH\u0017\u008b\u0013îLN\u00958é\u000fu7\u0091\u008cKã\u0088(Ù\u0004\u007f\u0092\u001cP·9÷`È\u0019 0¾ég\u001a\u008e±ÎKG'\te\u0012M\u009d¤i/\u0094\u0087\u000fq;ª\u00ad§8Ö\u009a6\u0083\u0018i\u009e\u0099ñy×ûoÑâPvr¦X#üæÁ\u008b¤\u0005¦®Å\u0000±\u001d¹`Ñà*nzðYD\u0092\u0011W¦ü\u001b}U\u0004&\u0089 ]0m\b«Wf\u0005dã\u009c\u009br¢\rë\u0006\u0087j2ëå\u00032\u0002¥Ã5¬\u001a,`*©ñH9\u0000²\u0089°\\X\u00161\u000f\f`©\u0000P ´&Ô\u0012\u001bXAN\töc\u0087\u0094¸K\u0017äq\n3Çáö\u009di ÐW\u0082w®\u00ad½ò|\b³õ5Zû \u009dÛW«8¼Û\u0014²\u0082Ì\\¬ã\u009c\u009fÚWúÞ»`&\u0010éLæ\u0087¥q°ö\u0095E é\u0001HôÁxª\u0019ZÒõò\u0087\u0011ò7NÝ³%»ô\u000e'³\u000bZèÅ¬Ç4|.wVl_5ÆcÈ\u009f\rÞÜf\u0002á¶\u0014\u008fYÓ\u0088mÈÉú»\u008cÇ\u00025¸¨\u000fm\u009c\u0019Ðå:\u009féPß\tÞ±ÅÊ\u0084\u0017\u0003$Xt\u0098y»oÇ®h`Ç\u0096¤\u0007DVÁV\u0018\u0092\u0005ÀK°O\u0001ÂP¬éAO¨+\u0084Ä\u0015?\u0017ØÎ[fÒ$6¯¼vµr\u0095Ü\u008eÊ7âþ\u009d\u0092w\u0091r¨\u0007!\u009e®º:(ÈAþuãWï0=\u0018í\u000b~\u0015\u0012úµ\"#Þ\u0015\u0088÷a¢Ý¸õÃÍ¥\u0017Na\u0091*\u00185,w(ºËIô\u0088·Jj)®\u007fæí8ðe³DÛw\u001f²\u0002\u0014ß\u0015é\txÍ+\u0087/D±ÿC\u001bà\u008d@·à\u0097,ìxä: Â\u0085\u009fM\u0010µ?¹Ø6î\u009dÏM/\u0011èN[\u008b.çH\u0013c¸I\u0016Í+ÏÓIxhô\u0007fÇ[ä\\\u008fuo\u0002ÉÛòÓ«\u0097âï\u0018\u0010¬Èåñ\u0001\u0093\u0003}\u00107Ü¸B´\u008eá@\u000f®ÑÆiÎmP\u0094Í¡ß\u00ad\u0083*Fe©ßD\u0095\u001aE/\u0090\u0086\u001d\u0001%ak\u0094Â\u0081\n9_ø=hWjG\u0003\u00137Kº¾Ç\u0018Næ!`I6Å\u00ad1ú]üå8\u001cÎ!døÍO0<¹\u0088w-£Qé\u008aS\u008eB.=ÄC¼$\u0088\u0083\u009d%94þgû\b\u008c£Ë\u009fZÎ[óR\u00823úx6\u000f\u0090v\u0013è\u0013(\u0096ÊÅü\u0088RZ3\u0013\u001dÖÉ;;Oö R0\u0089©©ÿÕ\u009b)X¿E\u0006¤Ç\u0095kÚº¡µ6bH;\u0086TÜñ·'Y\u00190\u0097OÛ-\u0006©ÄE:»À\u0018F°®>vZÿ\u0097\u009abÆ\u00adµ\u0000¥\u0084k\u0096ÑK$ïÄ\u009bxUÍ\u0096áw³Á\u0003Uê\u0011\u008e\u0003çS^W¢ÞÜ\fÁ \u0094\u0088@\u0097B\u0006 ¥T{®ÉNÏ²\f\u0016Ú0ê\u0013$\\E/Û\u0001ÒíEmp\u0012ßM`='þBùõTµpf¢jú\u009a\u001d«Á\u008aA[ºÊÞ\u0007TÍïþ\u0090s7";
      int var24 = "\u0013Uõ\u00adS\u008asùYÁ\u0007TüõZ`\u0018$pÇ\u009aæH\u0017\u008b\u0013îLN\u00958é\u000fu7\u0091\u008cKã\u0088(Ù\u0004\u007f\u0092\u001cP·9÷`È\u0019 0¾ég\u001a\u008e±ÎKG'\te\u0012M\u009d¤i/\u0094\u0087\u000fq;ª\u00ad§8Ö\u009a6\u0083\u0018i\u009e\u0099ñy×ûoÑâPvr¦X#üæÁ\u008b¤\u0005¦®Å\u0000±\u001d¹`Ñà*nzðYD\u0092\u0011W¦ü\u001b}U\u0004&\u0089 ]0m\b«Wf\u0005dã\u009c\u009br¢\rë\u0006\u0087j2ëå\u00032\u0002¥Ã5¬\u001a,`*©ñH9\u0000²\u0089°\\X\u00161\u000f\f`©\u0000P ´&Ô\u0012\u001bXAN\töc\u0087\u0094¸K\u0017äq\n3Çáö\u009di ÐW\u0082w®\u00ad½ò|\b³õ5Zû \u009dÛW«8¼Û\u0014²\u0082Ì\\¬ã\u009c\u009fÚWúÞ»`&\u0010éLæ\u0087¥q°ö\u0095E é\u0001HôÁxª\u0019ZÒõò\u0087\u0011ò7NÝ³%»ô\u000e'³\u000bZèÅ¬Ç4|.wVl_5ÆcÈ\u009f\rÞÜf\u0002á¶\u0014\u008fYÓ\u0088mÈÉú»\u008cÇ\u00025¸¨\u000fm\u009c\u0019Ðå:\u009féPß\tÞ±ÅÊ\u0084\u0017\u0003$Xt\u0098y»oÇ®h`Ç\u0096¤\u0007DVÁV\u0018\u0092\u0005ÀK°O\u0001ÂP¬éAO¨+\u0084Ä\u0015?\u0017ØÎ[fÒ$6¯¼vµr\u0095Ü\u008eÊ7âþ\u009d\u0092w\u0091r¨\u0007!\u009e®º:(ÈAþuãWï0=\u0018í\u000b~\u0015\u0012úµ\"#Þ\u0015\u0088÷a¢Ý¸õÃÍ¥\u0017Na\u0091*\u00185,w(ºËIô\u0088·Jj)®\u007fæí8ðe³DÛw\u001f²\u0002\u0014ß\u0015é\txÍ+\u0087/D±ÿC\u001bà\u008d@·à\u0097,ìxä: Â\u0085\u009fM\u0010µ?¹Ø6î\u009dÏM/\u0011èN[\u008b.çH\u0013c¸I\u0016Í+ÏÓIxhô\u0007fÇ[ä\\\u008fuo\u0002ÉÛòÓ«\u0097âï\u0018\u0010¬Èåñ\u0001\u0093\u0003}\u00107Ü¸B´\u008eá@\u000f®ÑÆiÎmP\u0094Í¡ß\u00ad\u0083*Fe©ßD\u0095\u001aE/\u0090\u0086\u001d\u0001%ak\u0094Â\u0081\n9_ø=hWjG\u0003\u00137Kº¾Ç\u0018Næ!`I6Å\u00ad1ú]üå8\u001cÎ!døÍO0<¹\u0088w-£Qé\u008aS\u008eB.=ÄC¼$\u0088\u0083\u009d%94þgû\b\u008c£Ë\u009fZÎ[óR\u00823úx6\u000f\u0090v\u0013è\u0013(\u0096ÊÅü\u0088RZ3\u0013\u001dÖÉ;;Oö R0\u0089©©ÿÕ\u009b)X¿E\u0006¤Ç\u0095kÚº¡µ6bH;\u0086TÜñ·'Y\u00190\u0097OÛ-\u0006©ÄE:»À\u0018F°®>vZÿ\u0097\u009abÆ\u00adµ\u0000¥\u0084k\u0096ÑK$ïÄ\u009bxUÍ\u0096áw³Á\u0003Uê\u0011\u008e\u0003çS^W¢ÞÜ\fÁ \u0094\u0088@\u0097B\u0006 ¥T{®ÉNÏ²\f\u0016Ú0ê\u0013$\\E/Û\u0001ÒíEmp\u0012ßM`='þBùõTµpf¢jú\u009a\u001d«Á\u008aA[ºÊÞ\u0007TÍïþ\u0090s7"
         .length();
      char var21 = '(';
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
                     g = new String[18];
                     n = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[8];
                     int var8 = 0;
                     String var9 = "³b ïÅ\u001bß^º\u0007£3\u0090%kF\u000bz¹ºã7\bÿÒ\u0080c\u0014\\¶Ä*Úy\u0007{`\u0001%¥!¡AvyR@µ";
                     int var10 = "³b ïÅ\u001bß^º\u0007£3\u0090%kF\u000bz¹ºã7\bÿÒ\u0080c\u0014\\¶Ä*Úy\u0007{`\u0001%¥!¡AvyR@µ".length();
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
                                    m = new Integer[8];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = 1730927161221266857L;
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
                                    fd_7_873 = new HashMap();
                                    fd_8_880 = var0x -> var0x.getGameMode() != GameMode.SPECTATOR;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "\u0003T#JÄ&xn\u0082!çorÂfÕ";
                                 var10 = "\u0003T#JÄ&xn\u0082!çorÂfÕ".length();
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

                  var22 = "\u0085ß\u0019\u00ad\u0085B\u0007\u009fä¨\u0085¨óDú\u007f\u0082Þ£=ä¸\u001f|\u0091ûàA®ÉÄ\u0019\u009aÒ\u008e'\u0006/¢ñ÷Ò\u0082nGÁ´à>ìärG7\u0086\u0094qòQ\"j\u001a\u009de8D7?2úÄP\u009eËÆ\u0092Ä\u0096Ï\u0007\b\u0014H5½*\u0010í\u0098'\u0017ãviÐ\u0092\u0083\u0006\u0084Õ?ïä\u009dx:\n\u008bmâM\u008f:ÌÚ\u0010ùÅ¡'°";
                  var24 = "\u0085ß\u0019\u00ad\u0085B\u0007\u009fä¨\u0085¨óDú\u007f\u0082Þ£=ä¸\u001f|\u0091ûàA®ÉÄ\u0019\u009aÒ\u008e'\u0006/¢ñ÷Ò\u0082nGÁ´à>ìärG7\u0086\u0094qòQ\"j\u001a\u009de8D7?2úÄP\u009eËÆ\u0092Ä\u0096Ï\u0007\b\u0014H5½*\u0010í\u0098'\u0017ãviÐ\u0092\u0083\u0006\u0084Õ?ïä\u009dx:\n\u008bmâM\u008f:ÌÚ\u0010ùÅ¡'°"
                     .length();
                  var21 = '@';
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
            var10001 = 0;
         }
      }
   }

   public static void m_6_1922(String[] var0) {
      fd_60_884 = var0;
   }

   public static String[] m_6_R1() {
      return fd_60_884;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23810;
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
            throw new RuntimeException("me/rerere/matrix/_/4k", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25556;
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
            throw new RuntimeException("me/rerere/matrix/_/4k", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4k" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
