package me.rerere.matrix.C__;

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
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.la;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.ub;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1Impl;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Reflection;
import me.rerere.matrix.thirdparty.kotlin.ranges.RangesKt;
import me.rerere.matrix.thirdparty.kotlin.reflect.KProperty;
import me.rerere.matrix.thirdparty.kotlin.time.Duration;
import me.rerere.matrix.thirdparty.kotlin.time.DurationKt;
import me.rerere.matrix.thirdparty.kotlin.time.DurationUnit;
import me.rerere.matrix.thirdparty.kotlin.time.TimeSource.Monotonic;
import me.rerere.matrix.thirdparty.kotlin.time.TimeSource.Monotonic.ValueTimeMark;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerMoveEvent;

public final class C_46_185 extends kf {
   private long fd_6y_627;
   @NotNull
   private final C_1O_83 fd_6g_628;
   private int fd_8_629;
   @NotNull
   private final C_1t_107 fd_3_630;
   private long fd_9_632;
   private int fd_6C_633;
   private static final long a = aq.a(-5133700549501002053L, -4349172576910423438L, MethodHandles.lookup().lookupClass()).a(139465362149329L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   static {
      long var20 = a ^ 639926871003L;
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[9];
      int var16 = 0;
      String var15 = "Uï\u0088K'qÍgtÁí\u0088\u0013\u0096Ï\f\u0096\fô^\u0086á\u001f\u001c£\u0016«ìòËó4 ·Û>¼\u0094ì¸^Y·\u0099¬x¦¥ðÂ¶9\u0017©Y¨/s\u0086¢SÚÏÅ±(«\u0004t;~¼,²K\u009e\u009aÝ\u00198`4D\u0080'}°\fåd)\u0081\u0001ì|º9\u0018÷\u008a²\u0013¶£?é \u0006eÏ\u0083c£)+\u0096i§Ú!f\u0080ÝÎDã¼ÕÃ¼Ûí\u0096æïoê\u0005Ø ½»WowB>E\t±\u0005¤\u009b\u0082\u0004`ÆÍÚÃàÅÛ8\u0088V!3Êì:Ù ì\u0002Wü¶à\u009dÒ0Xì \u0089\u009b¼\u0017-\u0003³^MA\u009d`þèÕ+Tâ5{0ópË\tþ6÷F¹§ã/s³étUå1\u008fc;è\u0019R\u009a\"~C¢(ãÖcg\u009að\u0013¢å]8\u009a\rñ¤:\u0012";
      int var17 = "Uï\u0088K'qÍgtÁí\u0088\u0013\u0096Ï\f\u0096\fô^\u0086á\u001f\u001c£\u0016«ìòËó4 ·Û>¼\u0094ì¸^Y·\u0099¬x¦¥ðÂ¶9\u0017©Y¨/s\u0086¢SÚÏÅ±(«\u0004t;~¼,²K\u009e\u009aÝ\u00198`4D\u0080'}°\fåd)\u0081\u0001ì|º9\u0018÷\u008a²\u0013¶£?é \u0006eÏ\u0083c£)+\u0096i§Ú!f\u0080ÝÎDã¼ÕÃ¼Ûí\u0096æïoê\u0005Ø ½»WowB>E\t±\u0005¤\u009b\u0082\u0004`ÆÍÚÃàÅÛ8\u0088V!3Êì:Ù ì\u0002Wü¶à\u009dÒ0Xì \u0089\u009b¼\u0017-\u0003³^MA\u009d`þèÕ+Tâ5{0ópË\tþ6÷F¹§ã/s³étUå1\u008fc;è\u0019R\u009a\"~C¢(ãÖcg\u009að\u0013¢å]8\u009a\rñ¤:\u0012"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label45:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var34 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var34;
                  if ((var24 += var14) >= var17) {
                     f = var18;
                     g = new String[9];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u009b\u0018\u0091\u0083î\u0089+³\u001b\u001e)A\u000f)å\u0016";
                     int var5 = "\u009b\u0018\u0091\u0083î\u0089+³\u001b\u001e)A\u000f)å\u0016".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var39 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     l = var6;
                     m = new Integer[2];
                     KProperty[] var22 = new KProperty[]{
                        Reflection.property1(
                           (PropertyReference1)(
                              new PropertyReference1Impl(
                                 C_46_185.class, b(402, 1543264183866131772L ^ var20), b(29956, 8234865568444051885L ^ var20), 0
                              )
                           )
                        )
                     };
                     fd_7_631 = var22;
                     return;
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var34;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label45;
                  }

                  var15 = "z\u0090)\u008f×£\u0016ÀxP\u00001`\u000bÀ\t\u008aeh* \u0085Íì\u0018|wùMÇ?æM(Ú2à=ää\u00981ª\u001a\u0081\u0088 ²\u001e";
                  var17 = "z\u0090)\u008f×£\u0016ÀxP\u00001`\u000bÀ\t\u008aeh* \u0085Íì\u0018|wùMÇ?æM(Ú2à=ää\u00981ª\u001a\u0081\u0088 ²\u001e".length();
                  var14 = 24;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      if (this.fd_6C_633 > 0 && this.h() >= this.m_6_1642(new Object[0]) && this.m_6_1642(new Object[0]) >= 0) {
         double var4 = ub.m_6_3579(var2, var3);
         if (0.2 <= var4 ? var4 <= 1.0 : false) {
            Location var8 = var1.getFrom().clone();
            Location var5 = var8;
            PlayerMoveEvent var7 = var1;
            boolean var6 = false;
            var5.setY(var3.getY());
            var7.setTo(var8);
         }

         int var9 = this.fd_6C_633;
         this.fd_6C_633 = var9 + -1;
      }
   }

   public final void m_1_1641(Object[] var1) {
      Object[] var10005 = new Object[]{null, null, 1, null};
      var10005[1] = 0;
      var10005[0] = this;
      m_4_R0(var10005);
   }

   public C_46_185(@Nullable mk var1) {
      long var2 = a ^ 99782796006644L;
      super(var1, jv.capacity);
      this.fd_6g_628 = C_0T_30.m_6_R0(this, b(20019, 2800186527765446071L ^ var2), 3);
      this.fd_3_630 = new C_1t_107();
      this.fd_9_632 = DurationKt.toDuration(d(520, 365633029154222682L ^ var2), DurationUnit.SECONDS);
      this.fd_6y_627 = Monotonic.INSTANCE.markNow_z9LOYto/* $VF was: markNow-z9LOYto */();
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 66578250080126L;
      long var6 = var4 ^ 114037936123093L;
      long var8 = var4 ^ 55594956688892L;
      long var10 = var4 ^ 57425693427216L;
      long var12 = var4 ^ 106588574654257L;
      if (la.t(var1)) {
         long var14 = C_0A_11.m_0_195(new Object[0]);
         if (this.fd_8_629 > 0) {
            int var23 = this.fd_8_629;
            this.fd_8_629 = var23 + -1;
            this.fd_9_632 = Duration.minus_LRDsOJo/* $VF was: minus-LRDsOJo */(this.fd_9_632, C_2U_144.m_1_1271(new Object[0]));
            return false;
         }

         this.fd_9_632 = Duration.plus_LRDsOJo/* $VF was: plus-LRDsOJo */(
            this.fd_9_632,
            Duration.minus_LRDsOJo/* $VF was: minus-LRDsOJo */(
               Duration.minus_LRDsOJo/* $VF was: minus-LRDsOJo */(
                  C_2U_144.m_1_1271(new Object[0]), ValueTimeMark.elapsedNow_UwyO8pc/* $VF was: elapsedNow-UwyO8pc */(this.fd_6y_627)
               ),
               DurationKt.toDuration(3, DurationUnit.NANOSECONDS)
            )
         );
         this.fd_6y_627 = var14;
         long var16 = this.fd_3_630.m_2_R1(new Object[0]);
         C_1t_107 var10000 = this.fd_3_630;
         Object[] var10004 = new Object[]{null, var12};
         var10004[0] = var14;
         boolean var18 = var10000.m_6_R1(var10004);
         if (0
               <= ((Comparable)ValueTimeMark.box_impl/* $VF was: box-impl */(var16))
                  .compareTo(
                     ValueTimeMark.box_impl/* $VF was: box-impl */(
                        ValueTimeMark.minus_LRDsOJo/* $VF was: minus-LRDsOJo */(var14, DurationKt.toDuration(1, DurationUnit.SECONDS))
                     )
                  )
            ? ((Comparable)ValueTimeMark.box_impl/* $VF was: box-impl */(var16)).compareTo(ValueTimeMark.box_impl/* $VF was: box-impl */(var14)) <= 0
            : false) {
            this.fd_9_632 = DurationKt.toDuration(0, DurationUnit.SECONDS);
         }

         if (ValueTimeMark.compareTo_6eNON_k/* $VF was: compareTo-6eNON_k */(
                  var16, ValueTimeMark.plus_LRDsOJo/* $VF was: plus-LRDsOJo */(var14, C_2U_144.m_4_1269(new Object[0]))
               )
               > 0
            && var18) {
            long var19 = ValueTimeMark.minus_6eNON_k/* $VF was: minus-6eNON_k */(var16, var14);
            long var21 = this.fd_3_630.m_6_R2(new Object[]{var14});
            this.h(
               b(9076, 5845811300954512243L ^ var4),
               m_0_1639(
                  new Object[]{
                     Duration.toString_impl/* $VF was: toString-impl */(var19),
                     Duration.toString_impl/* $VF was: toString-impl */(this.fd_9_632),
                     var10,
                     Duration.toString_impl/* $VF was: toString-impl */(var21)
                  }
               ),
               1
            );
            this.fd_6C_633 = RangesKt.coerceAtMost(this.fd_6C_633 + 1, d(20743, 3838544046844062430L ^ var4));
            this.fd_3_630.m_6_R0(new Object[]{C_2U_144.m_2_1273(new Object[0])});
         } else if (!var18) {
            var10000 = this.fd_3_630;
            var10004 = new Object[]{null, var6};
            var10004[0] = var14;
            var10000.m_2_R0(var10004);
         } else if (Duration.compareTo_LRDsOJo/* $VF was: compareTo-LRDsOJo */(
                  ValueTimeMark.minus_6eNON_k/* $VF was: minus-6eNON_k */(var14, var16), DurationKt.toDuration(5, DurationUnit.SECONDS)
               )
               > 0
            && Duration.compareTo_LRDsOJo/* $VF was: compareTo-LRDsOJo */(this.fd_9_632, DurationKt.toDuration(1, DurationUnit.SECONDS)) > 0) {
            this.h(b(11783, 7470070258081994248L ^ var4), m_4_R1(new Object[]{var8, Duration.toString_impl/* $VF was: toString-impl */(this.fd_9_632)}), 1);
            this.fd_6C_633 = RangesKt.coerceAtMost(this.fd_6C_633 + 1, 5);
         }
      }

      return false;
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketSendEvent var2, @Nullable PacketWrapper var3) {
      if (var1 == Server.PLAYER_POSITION_AND_LOOK) {
         Object[] var10005 = new Object[]{null, null, 1, null};
         var10005[1] = 0;
         var10005[0] = this;
         m_4_R0(var10005);
      }

      return false;
   }

   @Override
   public void x() {
      this.fd_3_630.m_6_926(this.h());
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12958;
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
            throw new RuntimeException("me/rerere/matrix/_/46", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/46" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29001;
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
            throw new RuntimeException("me/rerere/matrix/_/46", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/46" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
