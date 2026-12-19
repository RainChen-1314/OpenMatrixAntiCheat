package me.rerere.matrix._;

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
import me.rerere.matrix.C__.C_0T_30;
import me.rerere.matrix.C__.C_1O_83;
import me.rerere.matrix.C__.C_1Z_93;
import me.rerere.matrix.C__.C_1n_102;
import me.rerere.matrix.C__.C_2T_143;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.world.BlockFace;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.util.Vector3i;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerBlockPlacement;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPositionAndRotation;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1Impl;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Reflection;
import me.rerere.matrix.thirdparty.kotlin.reflect.KProperty;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public final class md extends kf {
   @NotNull
   private final C_1O_83 fd_6J_1516;
   private double fd_6g_1517;
   private long fd_6C_1518;
   @NotNull
   private final lb fd_6A_1519;
   private float fd_3_1521;
   private static boolean fd_8_1522;
   private int fd_6n_1523;
   private double fd_6y_1524;
   @NotNull
   public static final an radius;
   private float fd_6i_1525;
   private double fd_7_1526;
   private static boolean fd_6x_1527;
   private static final long a = aq.a(-7805545169533157582L, 5664993694040387089L, MethodHandles.lookup().lookupClass()).a(51162630032935L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 26695992099773L;
      long var6 = (var4 ^ 93878691450759L) >>> 8;
      int var8 = (int)((var4 ^ 93878691450759L) << 56 >>> 56);
      long var9 = var4 ^ 4059215154525L;
      long var11 = var4 ^ 33335055603909L;
      long var13 = var4 ^ 72827153204902L;
      long var15 = var4 ^ 23937512873027L;
      if (!this.m_1_R2(new Object[]{var15})) {
         return false;
      }

      if (la.m_6_3043(var6, var1, (byte)var8)) {
         if (var3 == null) {
            throw new IllegalStateException(b(7333, 5432589805523770412L ^ var4).toString());
         }

         PacketWrapper var19 = var3;
         boolean var20 = false;
         if (!(var19 instanceof WrapperPlayClientPlayerBlockPlacement)) {
            throw new ClassCastException(m_1_R1(new Object[]{var9, var19.getClass(), WrapperPlayClientPlayerBlockPlacement.class}));
         }

         WrapperPlayClientPlayerBlockPlacement var17 = (WrapperPlayClientPlayerBlockPlacement)var19;
         Vector3i var18 = var17.getBlockPosition();
         BlockFace var32 = var17.getFace();
         if (var18.x != -1 && var18.y != -1 && var18.z != -1) {
            lb var10000 = this.fd_6A_1519;
            long var22 = (long)(this.fd_6C_1518++);
            long var37 = var22;
            C_1Z_93 var42 = C_1Z_93.width;
            int var23 = var18.x;
            int var24 = var18.y;
            int var25 = var18.z;
            C_1n_102 var26 = new C_1n_102(this.fd_7_1526, this.fd_6g_1517, this.fd_6y_1524, this.fd_6i_1525, this.fd_3_1521);
            org.bukkit.block.BlockFace var27 = org.bukkit.block.BlockFace.valueOf(var32.name());
            var10000.m_2_R1(new Object[]{new C_2T_143(var37, var42, var23, var24, var25, var27, var26, null, d(16849, 7724217879401483380L ^ var4), null)});
         }
      } else if (var1 == Client.PLAYER_DIGGING) {
         if (var3 == null) {
            throw new IllegalStateException(b(3737, 6902676635054575130L ^ var4).toString());
         }

         PacketWrapper var33 = var3;
         boolean var38 = false;
         if (!(var33 instanceof WrapperPlayClientPlayerDigging)) {
            throw new ClassCastException(m_1_R1(new Object[]{var9, var33.getClass(), WrapperPlayClientPlayerDigging.class}));
         }

         WrapperPlayClientPlayerDigging var28 = (WrapperPlayClientPlayerDigging)var33;
         DiggingAction var30 = var28.getAction();
         if (var30 == DiggingAction.START_DIGGING) {
            Vector3i var34 = var28.getBlockPosition();
            BlockFace var39 = var28.getBlockFace();
            lb var47 = this.fd_6A_1519;
            long var21 = (long)(this.fd_6C_1518++);
            var47.m_2_R1(
               new Object[]{
                  new C_2T_143(
                     var21,
                     C_1Z_93.angle,
                     var34.x,
                     var34.y,
                     var34.z,
                     org.bukkit.block.BlockFace.valueOf(var39.name()),
                     new C_1n_102(this.fd_7_1526, this.fd_6g_1517, this.fd_6y_1524, this.fd_6i_1525, this.fd_3_1521),
                     null,
                     d(28847, 2632445144536874248L ^ var4),
                     null
                  )
               }
            );
         }
      } else if (la.t(var1)) {
         if (var3 == null) {
            throw new IllegalStateException(b(3737, 6902676635054575130L ^ var4).toString());
         }

         PacketWrapper var35 = var3;
         boolean var40 = false;
         if (!(var35 instanceof WrapperPlayClientPlayerPositionAndRotation)) {
            throw new ClassCastException(m_1_R1(new Object[]{var9, var35.getClass(), WrapperPlayClientPlayerPositionAndRotation.class}));
         }

         WrapperPlayClientPlayerPositionAndRotation var29 = (WrapperPlayClientPlayerPositionAndRotation)var35;
         boolean var31 = var29.hasPositionChanged();
         boolean var36 = var29.hasRotationChanged();
         double var41 = var31 ? var29.getPosition().x : this.fd_7_1526;
         double var43 = var31 ? var29.getPosition().y : this.fd_6g_1517;
         double var44 = var31 ? var29.getPosition().z : this.fd_6y_1524;
         float var45 = var36 ? var29.getYaw() : this.fd_6i_1525;
         float var46 = var36 ? var29.getPitch() : this.fd_3_1521;
         if (this.fd_6A_1519.m_0_3059(new Object[]{var13})) {
            this.fd_6A_1519.m_6_3060(var11, var8x -> {
               if (var8x.m_6_R4(new Object[0]) == null) {
                  var8x.m_6_1260(new C_1n_102(var41, var43, var44, var45, var46));
               }

               return Unit.INSTANCE;
            });
         }

         this.fd_7_1526 = var41;
         this.fd_6g_1517 = var43;
         this.fd_6y_1524 = var44;
         this.fd_6i_1525 = var45;
         this.fd_3_1521 = var46;
      }

      return false;
   }

   public void m_6_3100(long var1, @NotNull BlockPlaceEvent var3, byte var4) {
      if (this.fd_6n_1523 > 0) {
         int var5 = this.fd_6n_1523;
         this.fd_6n_1523 = var5 + -1;
         var3.setCancelled(true);
      }
   }

   @Override
   public void x() {
      long var1 = a ^ 114500362365051L;
      if (this.fd_6n_1523 > 5) {
         this.fd_6n_1523 = d(27523, 1258851292676902374L ^ var1);
      }

      if (!this.fd_6A_1519.m_6_R5(new Object[0])) {
         Iterable var3 = this.fd_6A_1519.m_6_R4(new Object[0]);
         boolean var4 = false;
         Iterable var5 = var3;
         var var6 = new ArrayList();
         boolean var7 = false;

         for (Object var9 : var5) {
            C_2T_143 var10 = (C_2T_143)var9;
            boolean var11 = false;
            if (var10.m_6_R4(new Object[0]) == null) {
               var6.add(var9);
            }
         }

         var3 = var6;
         var4 = false;

         for (Object var15 : var3) {
            C_2T_143 var16 = (C_2T_143)var15;
            boolean var17 = false;
            int var18 = var16.m_0_1265(new Object[0]);
            var16.m_2_R0(new Object[]{var18 + 1});
            if (var16.m_0_1265(new Object[0]) > d(15629, 2993299638873332589L ^ var1)) {
               var16.m_6_1260(var16.m_2_R1(new Object[0]));
            }
         }
      }
   }

   public md(@NotNull mk var1) {
      long var2 = a ^ 2117288485983L;
      super(var1);
      this.fd_6A_1519 = new lb(d(15669, 4352154126576916341L ^ var2));
      this.fd_6J_1516 = C_0T_30.m_6_R0(this, b(20869, 313604260635506407L ^ var2), false);
      this._/* $VF was: 0 */(new Object[]{jv.damage});
   }

   @Override
   public void h(@NotNull PlayerTeleportEvent var1) {
      this.fd_6A_1519.m_6_R1(new Object[0]);
   }

   static {
      long var20 = a ^ 94304998201509L;
      m_1_3111(true);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[12];
      int var16 = 0;
      String var15 = "\u0080\u009c.S\u008c]]\u008dÁU_\u0096]Y¾Å\u0084\u009fQKLoßu(é7vJ\u001a9¾d6ïpÒ½Ù\u0095q\u0084¦âø'E\u00146»T0\u000fÖQ\u00874Ü8ã)Á¹S\u0012\u0010\u000e\u0083\u008dú\u0003Ê\u009eWàa:ÒYÏ,4(Ù\u009cõOmÄ\u001cRz/\u0015ÑF²Wäí@\u00ad¸ß-¬¯q\u0014\r{«\u000b¦ó3\u000e\u009c©q´\u001b\u0015\u0010nÇòT\u001e\u0017Äc\u0091ü@ª\bD\u0016\u007f \u0013ûÇþbH@¥¯JÜ+f±r,\u0005zO<ny\u008cåe§ÈSÚ®ò¬ 6¬qZ¢\u009c\u0083-\u0000àzCd\u001f¡àcþv5ÔA¸!âûv¹Øô\u0010Ñ\u0010¿8xÖup\u009f\u0095ÅVîPö¿Î\u009d\u0010JæM=\tPé*\u0086ÀZ)!\u0082\u001b\u0094\u0010w\u008e\u0097Âe\u0003ÕÒN\u00898÷&ö¡\u0095";
      int var17 = "\u0080\u009c.S\u008c]]\u008dÁU_\u0096]Y¾Å\u0084\u009fQKLoßu(é7vJ\u001a9¾d6ïpÒ½Ù\u0095q\u0084¦âø'E\u00146»T0\u000fÖQ\u00874Ü8ã)Á¹S\u0012\u0010\u000e\u0083\u008dú\u0003Ê\u009eWàa:ÒYÏ,4(Ù\u009cõOmÄ\u001cRz/\u0015ÑF²Wäí@\u00ad¸ß-¬¯q\u0014\r{«\u000b¦ó3\u000e\u009c©q´\u001b\u0015\u0010nÇòT\u001e\u0017Äc\u0091ü@ª\bD\u0016\u007f \u0013ûÇþbH@¥¯JÜ+f±r,\u0005zO<ny\u008cåe§ÈSÚ®ò¬ 6¬qZ¢\u009c\u0083-\u0000àzCd\u001f¡àcþv5ÔA¸!âûv¹Øô\u0010Ñ\u0010¿8xÖup\u009f\u0095ÅVîPö¿Î\u009d\u0010JæM=\tPé*\u0086ÀZ)!\u0082\u001b\u0094\u0010w\u008e\u0097Âe\u0003ÕÒN\u00898÷&ö¡\u0095"
         .length();
      char var14 = 24;
      int var25 = -1;

      label54:
      while (true) {
         String var26 = var15.substring(++var25, var25 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var26.getBytes("ISO-8859-1"));
            String var37 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var25 += var14) >= var17) {
                     f = var18;
                     g = new String[12];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "\u0005\u0018_Z\u0080\fÁÍF\u0094örPâr\u0006Ôñ¥F\ng\u0003\u0087z È¡@Õ\u0091\u0014¿ Å)\u008blò,ø@Ì\u0007y\u0019\u0000x";
                     int var5 = "\u0005\u0018_Z\u0080\fÁÍF\u0094örPâr\u0006Ôñ¥F\ng\u0003\u0087z È¡@Õ\u0091\u0014¿ Å)\u008blò,ø@Ì\u0007y\u0019\u0000x".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var29 = var6;
                        var10001 = var3++;
                        long var41 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var29[var10001] = var46;
                                 if (var2 >= var5) {
                                    l = var6;
                                    m = new Integer[8];
                                    KProperty[] var22 = new KProperty[]{
                                       Reflection.property1(
                                          (PropertyReference1)(
                                             new PropertyReference1Impl(
                                                md.class, b(18138, 6021009266648653128L ^ var20), b(23113, 6676394403393831381L ^ var20), 0
                                             )
                                          )
                                       )
                                    };
                                    fd_9_1520 = var22;
                                    radius = new an(null);
                                    return;
                                 }
                                 break;
                              default:
                                 var29[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\r0)4°\u0019gQO²\\äµ\u0018Ã\u009a";
                                 var5 = "\r0)4°\u0019gQO²\\äµ\u0018Ã\u009a".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var29 = var6;
                           var10001 = var3++;
                           var41 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var25);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var25 += var14) < var17) {
                     var14 = var15.charAt(var25);
                     continue label54;
                  }

                  var15 = "\u001bØl ,S·]\\¹w\u0007¯ºÉ\u0006Ó´\u001aËy¤ø\u0097(Å\u0099ëâ&cêá+IAsáüÖÝ\u0012âá\u009b\u0099\u0004@VÏ\u0013\u0092\fª\u009bÐ\r_ú\u0090N\u008dM¯¿";
                  var17 = "\u001bØl ,S·]\\¹w\u0007¯ºÉ\u0006Ó´\u001aËy¤ø\u0097(Å\u0099ëâ&cêá+IAsáüÖÝ\u0012âá\u009b\u0099\u0004@VÏ\u0013\u0092\fª\u009bÐ\r_ú\u0090N\u008dM¯¿"
                     .length();
                  var14 = 24;
                  var25 = -1;
            }

            var26 = var15.substring(++var25, var25 + var14);
            var10001 = 0;
         }
      }
   }

   public void m_6_3108(long var1, @NotNull PlayerInteractEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      long var7 = var5 ^ 16700150285177L;
      long var9 = var5 ^ 36476460434085L;
      this.m_1_R0(new Object[]{var7});
      if (this.fd_6A_1519.m_0_3059(new Object[]{var9})) {
         Block var10000 = var3.getClickedBlock();
         if (var10000 != null) {
            Block var12 = var10000;
            boolean var13 = false;
            Iterable var14 = this.fd_6A_1519;
            boolean var15 = false;
            Iterable var16 = var14;
            var var17 = new ArrayList();
            boolean var18 = false;

            for (Object var20 : var16) {
               C_2T_143 var21 = (C_2T_143)var20;
               boolean var22 = false;
               if (var21.m_6_R4(new Object[0]) == null
                  && var21.m_4_1266(new Object[0]) == var12.getX()
                  && var21.m_2_R2(new Object[0]) == var12.getY()
                  && var21.m_6_R2(new Object[0]) == var12.getZ()
                  && !var21.m_6_R6(new Object[0])) {
                  var17.add(var20);
               }
            }

            List var23 = var17;
            if (this.m_4_R1(new Object[0]) && !var23.isEmpty()) {
               var3.setCancelled(true);
            }
         }
      }

      if (var3.getClickedBlock() != null && this.fd_6n_1523 > 0) {
         int var11 = this.fd_6n_1523;
         this.fd_6n_1523 = var11 + -1;
         var3.setCancelled(true);
      }
   }

   public void m_6_3110(long var1, @NotNull BlockBreakEvent var3) {
      if (this.fd_6n_1523 > 0) {
         int var4 = this.fd_6n_1523;
         this.fd_6n_1523 = var4 + -1;
         var3.setCancelled(true);
      }
   }

   public static void m_1_3111(boolean var0) {
      fd_6x_1527 = var0;
   }

   public static boolean m_5_3112() {
      return fd_6x_1527;
   }

   public static boolean m_6_3113() {
      boolean var0 = m_5_3112();

      try {
         return !var0;
      } catch (ClassCastException var1) {
         throw a(var1);
      }
   }

   private static ClassCastException a(ClassCastException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2579;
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
            throw new RuntimeException("me/rerere/matrix/_/md", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/md" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1846;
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
            throw new RuntimeException("me/rerere/matrix/_/md", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/md" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
