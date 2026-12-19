package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_0B_12;
import me.rerere.matrix.C__.C_0I_19;
import me.rerere.matrix.C__.C_2G_130;
import me.rerere.matrix.C__.C_2q_167;
import me.rerere.matrix.C__.C_6M_266;
import me.rerere.matrix.C__.C_6W_276;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.User;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.potion.PotionType;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPing;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerWindowConfirmation;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.kotlin.time.Duration;
import me.rerere.matrix.thirdparty.kotlin.time.DurationKt;
import me.rerere.matrix.thirdparty.kotlin.time.DurationUnit;
import me.rerere.matrix.thirdparty.kotlin.time.TimeSource.Monotonic;
import me.rerere.matrix.thirdparty.kotlin.time.TimeSource.Monotonic.ValueTimeMark;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public final class mk {
   private boolean fd_4_1528;
   @Nullable
   private String fd_6F_1529;
   @Nullable
   private Player fd_63_1530;
   private long fd_6y_1531;
   @Nullable
   private Location fd_6T_1532;
   @NotNull
   private nh fd_7_1533;
   private boolean fd_6G_1534;
   @NotNull
   private final ConcurrentHashMap fd_6n_1535;
   @NotNull
   private final bh fd_6g_1536;
   @NotNull
   private final dl fd_6_1537;
   @NotNull
   private final Map fd_6Q_1538;
   private long fd_6t_1539;
   private long fd_6J_1540;
   private boolean fd_6__1541;
   @NotNull
   private final ConcurrentLinkedQueue fd_6O_1542;
   private boolean fd_2_1543;
   @NotNull
   private final C_2G_130 fd_5_1544;
   @NotNull
   private final kk fd_60_1545;
   private long fd_0_1546;
   @NotNull
   private final pb fd_66_1547;
   private boolean fd_6i_1548;
   private long fd_1_1549;
   @NotNull
   private final UUID fd_6u_1550;
   @NotNull
   private final User fd_6w_1551;
   @NotNull
   private final py fd_6R_1552;
   @NotNull
   private final Map fd_6K_1553;
   @NotNull
   private final lj fd_6x_1554;
   private int fd_6v_1555;
   @NotNull
   private final xe fd_6M_1556;
   @NotNull
   private final lm fd_6o_1557;
   @NotNull
   private final C_0B_12 fd_6W_1558;
   @Nullable
   private UUID fd_6E_1559;
   @NotNull
   private n fd_6m_1560;
   private boolean fd_64_1561;
   @NotNull
   private final gl fd_6A_1562;
   private boolean fd_8_1563;
   @NotNull
   private final String fd_6C_1564;
   @NotNull
   private final jd fd_62_1565;
   @Nullable
   private GameMode fd_6e_1566;
   @NotNull
   private final uj fd_9_1567;
   private long fd_6f_1568;
   @NotNull
   private final xb fd_6k_1569;
   @NotNull
   private final ig fd_3_1570;
   private boolean fd_6l_1571;
   @NotNull
   private GameMode fd_6q_1572;
   private boolean fd_6Y_1573;
   private static final long a = aq.a(-6340468132640406915L, 4828642006114788848L, MethodHandles.lookup().lookupClass()).a(278899126644507L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   @NotNull
   public final xe m_h_R0() {
      return this.fd_6M_1556;
   }

   @NotNull
   public final String m_x_R0() {
      return this.fd_6C_1564;
   }

   public final void n(boolean var1) {
      this.fd_2_1543 = var1;
   }

   @NotNull
   public final kk m_h_R1() {
      return this.fd_60_1545;
   }

   public final void m_6y_3148(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_4_1528 = var2;
   }

   public final boolean n() {
      return this.fd_2_1543;
   }

   public final void h(@NotNull Runnable var1) {
      this.fd_6O_1542.add(var1);
   }

   public final boolean m_4_R0(Object[] var1) {
      return this.fd_6i_1548;
   }

   public final void z(long var1) {
      this.fd_6f_1568 = var1;
   }

   public final void m_6_3153(@Nullable String var1) {
      this.fd_6F_1529 = var1;
   }

   @NotNull
   public final dl m_h_R2() {
      return this.fd_6_1537;
   }

   @NotNull
   public final ConcurrentHashMap m_6_R1(Object[] var1) {
      return this.fd_6n_1535;
   }

   @NotNull
   public final UUID m_6_R2(Object[] var1) {
      return this.fd_6u_1550;
   }

   @NotNull
   public final xb m_6_R3(Object[] var1) {
      return this.fd_6k_1569;
   }

   public final void u(boolean var1) {
      this.fd_6G_1534 = var1;
   }

   /** @deprecated */
   public final void m_6_3154(@NotNull Function0 var1) {
      this.fd_6M_1556.h(var1, () -> Unit.INSTANCE);
   }

   public final void y(boolean var1) {
      this.fd_2_1543 = this.fd_6l_1571;
      this.fd_6l_1571 = var1;
   }

   @Nullable
   public final UUID m_h_R3() {
      return this.fd_6E_1559;
   }

   public final void h(@Nullable UUID var1) {
      this.fd_6E_1559 = var1;
   }

   public final boolean m_2_R0(Object[] var1) {
      return this.fd_8_1563;
   }

   public final long m_4_R1(Object[] var1) {
      return this.fd_6f_1568;
   }

   @NotNull
   public final Player z() {
      return this.m_6_R10(new Object[0]);
   }

   public final void m_8_3161(Object[] var1) {
      long var2 = (Long)var1[0];
      this.fd_1_1549 = var2;
   }

   public final boolean y() {
      return this.fd_6l_1571;
   }

   @NotNull
   public final ig m_h_R4() {
      return this.fd_3_1570;
   }

   @Nullable
   public final Player m_2_R1(Object[] var1) {
      return this.fd_63_1530;
   }

   public final boolean m_6_R4(Object[] var1) {
      return this.fd_6G_1534;
   }

   public final long m_1_R0(Object[] var1) {
      return this.fd_0_1546;
   }

   @NotNull
   public final py m_h_R5() {
      return this.fd_6R_1552;
   }

   public final void m_7_3165(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_64_1561 = var2;
   }

   @NotNull
   public final Map m_h_R6() {
      return this.fd_6Q_1538;
   }

   @Nullable
   public final String m_5_R0(Object[] var1) {
      return this.fd_6F_1529;
   }

   public final long m_5_R1(Object[] var1) {
      return this.fd_6y_1531;
   }

   @NotNull
   public final jd m_h_R7() {
      return this.fd_62_1565;
   }

   public final boolean m_t_R0() {
      return this.fd_6__1541;
   }

   public final void m_0_R0(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.fd_6v_1555 = var2;
   }

   public final void m_9_R0(Object[] var1) {
      int var2 = (Integer)var1[0];
      w var4 = w.opacity.h();
      w var5 = w.token;
      PacketWrapper var3 = (var4.compareTo(w.volume) <= 0 ? 0 <= var4.compareTo(var5) : false)
         ? (PacketWrapper)(new WrapperPlayServerWindowConfirmation(0, (short)var2, false))
         : (PacketWrapper)(new WrapperPlayServerPing(var2));
      this.fd_6w_1551.writePacket(var3);
   }

   public final void m_6_3179(@Nullable Location var1) {
      this.fd_6T_1532 = var1;
   }

   @Nullable
   public final Location m_6_R5(Object[] var1) {
      return this.fd_6T_1532;
   }

   public final void h(@NotNull jv var1, long var2) {
      Long var4 = var2;
      this.fd_6K_1553.put(var1, var4);
   }

   public final void m_t_R1() {
      long var1 = a ^ 130784684431815L;
      if (!this.fd_4_1528) {
         this.fd_4_1528 = (boolean)a(12805, 1458835150016058080L ^ var1);
         Matrix.damage.h().getLogger().info(m_1_R1(new Object[]{this.fd_6C_1564}));
      }
   }

   @NotNull
   public final nh m_h_R8() {
      return this.fd_7_1533;
   }

   public final long m_6_R6(Object[] var1) {
      return this.fd_6t_1539;
   }

   public final boolean m_0_R1(Object[] var1) {
      return this.fd_6Y_1573;
   }

   public final void m_3_3180(Object[] var1) {
      if (!this.fd_6O_1542.isEmpty()) {
         while (true) {
            Runnable var10000 = (Runnable)this.fd_6O_1542.poll();
            if (var10000 == null) {
               return;
            }

            Runnable var2 = var10000;

            try {
               var2.run();
            } catch (Exception var4) {
               var4.printStackTrace();
            }
         }
      }
   }

   public final long m_0_R2(Object[] var1) {
      return this.fd_1_1549;
   }

   public final void m_6_R7(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_6i_1548 = var2;
   }

   public final void m_5_R2(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_6Y_1573 = var2;
   }

   public final int m_h_R9() {
      return this.fd_6v_1555;
   }

   @NotNull
   public final gl m_h_R10() {
      return this.fd_6A_1562;
   }

   @NotNull
   public final User m_6_R8(Object[] var1) {
      return this.fd_6w_1551;
   }

   @NotNull
   public final GameMode m_6_R9(Object[] var1) {
      return this.fd_6q_1572;
   }

   public final boolean h(@NotNull jv var1) {
      Long var10000 = (Long)this.fd_6K_1553.get(var1);
      if (var10000 != null) {
         long var2 = var10000.longValue();
         boolean var4 = false;
         if (var2 >= System.currentTimeMillis()) {
            return true;
         }
      }

      if (this.fd_4_1528) {
         return true;
      }

      if (hi.fd_7_1377) {
         return false;
      }

      if (this.fd_64_1561) {
         return true;
      }

      Boolean var5 = (Boolean)this.fd_6n_1535.get(var1);
      return var5 != null ? var5 : false;
   }

   public final long m_9_R1(Object[] var1) {
      return Duration.getInWholeMilliseconds_impl/* $VF was: getInWholeMilliseconds-impl */(this.m_5_R1(new Object[0]));
   }

   public final long m_2_R3(Object[] var1) {
      return this.fd_6J_1540;
   }

   @NotNull
   public final C_0B_12 m_6_R11(Object[] var1) {
      return this.fd_6W_1558;
   }

   public final boolean m_x_R1() {
      return this.fd_64_1561;
   }

   @NotNull
   public final pb m_h_R11() {
      return this.fd_66_1547;
   }

   @Nullable
   public final GameMode m_2_R4(Object[] var1) {
      return this.fd_6e_1566;
   }

   public final void m_6_3181(@NotNull n var1) {
      this.fd_6m_1560 = var1;
   }

   public final void m_6_3182(@NotNull Player var1) {
      this.fd_63_1530 = var1;
   }

   public final void m_6_3183(@Nullable GameMode var1) {
      this.fd_6e_1566 = var1;
   }

   public final boolean m_h_R12() {
      return this.fd_4_1528;
   }

   public mk(@NotNull UUID var1, @NotNull String var2, @NotNull User var3) {
      long var4 = a ^ 137722761832266L;
      long var6 = var4 ^ 63462253643002L;
      long var8 = var4 ^ 68838878019688L;
      super();
      this.fd_6u_1550 = var1;
      this.fd_6C_1564 = var2;
      this.fd_6w_1551 = var3;
      this.fd_63_1530 = Bukkit.getPlayerExact(this.fd_6C_1564);
      this.fd_6R_1552 = new py(this);
      this.fd_9_1567 = new uj(this.fd_6u_1550);
      this.fd_5_1544 = new C_2G_130(this);
      this.fd_6O_1542 = new ConcurrentLinkedQueue();
      this.fd_6v_1555 = a(24820, 8279389144954338973L ^ var4);
      this.fd_6m_1560 = n.scale.m_4_1709(new Object[]{var6});
      this.fd_6K_1553 = new EnumMap<>(jv.class);
      this.fd_6n_1535 = new ConcurrentHashMap();
      this.fd_62_1565 = new jd();
      this.fd_6_1537 = new dl(this);
      this.fd_6A_1562 = new gl();
      this.fd_60_1545 = new kk();
      this.fd_3_1570 = new ig(this);
      this.fd_6x_1554 = new lj(this);
      this.fd_6Q_1538 = new HashMap();
      this.fd_6o_1557 = new lm();
      this.fd_6g_1536 = new bh(this);
      this.fd_6W_1558 = new C_2q_167();
      this.fd_7_1533 = new nh();
      this.fd_6Y_1573 = (boolean)a(17204, 4708969402637835610L ^ var4);
      this.fd_6M_1556 = new xe(this);
      this.fd_0_1546 = ValueTimeMark.minus_LRDsOJo/* $VF was: minus-LRDsOJo */(
         Monotonic.INSTANCE.markNow_z9LOYto/* $VF was: markNow-z9LOYto */(),
         DurationKt.toDuration(a(22797, 8934285683375982438L ^ var4), DurationUnit.SECONDS)
      );
      this.fd_6y_1531 = Duration.Companion.getZERO_UwyO8pc/* $VF was: getZERO-UwyO8pc */();
      this.fd_6t_1539 = Duration.Companion.getZERO_UwyO8pc/* $VF was: getZERO-UwyO8pc */();
      this.fd_6J_1540 = Duration.Companion.getZERO_UwyO8pc/* $VF was: getZERO-UwyO8pc */();
      this.fd_6k_1569 = new xb(C_0I_19.class, 3);
      this.fd_6G_1534 = oa.m_t_R1(this.fd_63_1530);
      this.fd_6q_1572 = this.z().getGameMode();
      this.fd_6l_1571 = w.opacity.t(w.token) ? this.z().isGliding() : false;
      this.fd_2_1543 = this.fd_6l_1571;
      this.fd_66_1547 = new pb(a(12275, 6023455244473938329L ^ var4));
      if (s.h()) {
         this.fd_6v_1555 = n.scale.m_4_1709(new Object[]{var6}).m_6_R4(new Object[0]);
         Runnable var10 = () -> {
            long var1x = a ^ 64210006004271L;
            long var3x = (var1x ^ 23667165268819L) >>> 8;
            int var5 = (int)((var1x ^ 23667165268819L) << 56 >>> 56);
            long var6x = var1x ^ 51360841656740L;
            this.fd_6v_1555 = s.m_6_3478(var6x, this.z());
            this.fd_6m_1560 = oa.m_6_R0(var3x, this.z(), (byte)var5);
            Matrix.damage.h().getLogger().info(m_6_R0(new Object[]{this.fd_6C_1564, this.fd_6m_1560.h(), this.fd_6v_1555}));
         };
         FoliaSupport.INSTANCE.runDelayedSyncForPlayer(this.z(), new C_6M_266(var10), e);
      }

      if (C_6W_276.fd_2_1068 && C_6W_276.m_6_2246(this.z(), var8)) {
         this.fd_4_1528 = (boolean)a(12805, 1458842362706668653L ^ var4);
         Matrix.damage.h().getLogger().info(m_4_R2(new Object[]{this.fd_6C_1564}));
      }

      if (StringsKt.startsWith$default(this.fd_6u_1550.toString(), "00000000-0000-", false, 2, null)) {
         this.fd_4_1528 = (boolean)a(12805, 1458842362706668653L ^ var4);
         Matrix.damage.h().getLogger().info(m_2_R2(new Object[]{this.fd_6C_1564}));
      }

      this.fd_5_1544.m_2_1180(new Object[0]);
   }

   public final void x(boolean var1) {
      this.fd_6__1541 = var1;
   }

   @NotNull
   public final uj m_h_R13() {
      return this.fd_9_1567;
   }

   @NotNull
   public final List m_6_R12(Object[] var1) {
      n var2 = this.fd_6m_1560;
      n var3 = n.offset;
      List var10000;
      if (var2.compareTo(n.scale.m_0_1710(new Object[0])) <= 0 ? 0 <= var2.compareTo(var3) : false) {
         Double[] var4 = new Double[]{0.4, 1.27, 1.62};
         var10000 = CollectionsKt.mutableListOf(var4);
      } else {
         var3 = n.delay;
         if (var2.compareTo(n.threshold) <= 0 ? 0 <= var2.compareTo(var3) : false) {
            Double[] var6 = new Double[]{0.4, 1.54, 1.62};
            var10000 = CollectionsKt.mutableListOf(var6);
         } else {
            Double[] var7 = new Double[]{1.54, 1.62};
            var10000 = CollectionsKt.listOf(var7);
         }
      }

      return var10000;
   }

   @NotNull
   public final lj m_h_R14() {
      return this.fd_6x_1554;
   }

   public final void m_2_R5(Object[] var1) {
      this.fd_6q_1572 = this.z().getGameMode();
      if (this.fd_6l_1571) {
         this.fd_1_1549 = System.currentTimeMillis();
      }
   }

   @NotNull
   public final lm m_h_R15() {
      return this.fd_6o_1557;
   }

   public final boolean h(@NotNull PotionType var1) {
      return this.fd_6Q_1538.containsKey(var1);
   }

   public final void m_1_R2(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_8_1563 = var2;
   }

   @NotNull
   public final bh m_h_R16() {
      return this.fd_6g_1536;
   }

   @NotNull
   public final n m_h_R17() {
      return this.fd_6m_1560;
   }

   public final void m_2_3185(@NotNull GameMode var1) {
      this.fd_6q_1572 = var1;
   }

   @NotNull
   public final C_2G_130 m_6_R13(Object[] var1) {
      return this.fd_5_1544;
   }

   public final void m_4_R3(Object[] var1) {
      sa var2 = this.fd_7_1533.height;
      this.fd_7_1533 = new nh();
      this.fd_7_1533.height = var2;
   }

   public final void m_6C_3186(Object[] var1) {
      long var2 = (Long)var1[0];
      this.fd_0_1546 = var2;
      long var4 = ValueTimeMark.elapsedNow_UwyO8pc/* $VF was: elapsedNow-UwyO8pc */(var2);
      this.fd_6y_1531 = Duration.plus_LRDsOJo/* $VF was: plus-LRDsOJo */(
         Duration.times_UwyO8pc/* $VF was: times-UwyO8pc */(this.fd_6y_1531, 0.7), Duration.times_UwyO8pc/* $VF was: times-UwyO8pc */(var4, 0.3)
      );
      this.fd_6J_1540 = this.fd_6t_1539;
      this.fd_6t_1539 = var4;
   }

   static {
      long var5 = a ^ 57869329750477L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[5];
      int var10 = 0;
      String var11 = "èø%Þ=Ó\u0096\u008ayJ\u001fJ\u0003Ö±\u0007¿\u009629ImLÉ";
      int var12 = "èø%Þ=Ó\u0096\u008ayJ\u001fJ\u0003Ö±\u0007¿\u009629ImLÉ".length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var19 = var13;
         var10001 = var10++;
         long var24 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var15 = var24;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var31 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var9 >= var12) {
                     b = var13;
                     c = new Integer[5];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -8640120972255896880L;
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
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     e = var27;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "2n&\u0010Mê\u009f+Q\u0093Ã±\u008d\u0007Ûä";
                  var12 = "2n&\u0010Mê\u009f+Q\u0093Ã±\u008d\u0007Ûä".length();
                  var9 = 0;
            }

            byte var22 = var9;
            var9 += 8;
            var14 = var11.substring(var22, var9).getBytes("ISO-8859-1");
            var19 = var13;
            var10001 = var10++;
            var24 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19207;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/mk", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/mk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
