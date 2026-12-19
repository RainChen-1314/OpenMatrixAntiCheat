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
import me.rerere.matrix.C__.C_0T_30;
import me.rerere.matrix.C__.C_0j_47;
import me.rerere.matrix.C__.C_1O_83;
import me.rerere.matrix.C__.C_6r_298;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientAttack;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.rerere.matrix.thirdparty.kotlin.NoWhenBranchMatchedException;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.PropertyReference1Impl;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Reflection;
import me.rerere.matrix.thirdparty.kotlin.reflect.KProperty;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.util.Vector;

public final class wf extends kf {
   private static boolean fd_3_1743;
   @NotNull
   public static final ik length;
   @NotNull
   private final C_1O_83 fd_6g_1744;
   private boolean fd_8_1745;
   @NotNull
   private final HashMap fd_9_1746;
   @NotNull
   private final C_1O_83 fd_6y_1747;
   @NotNull
   private final C_1O_83 fd_6C_1748;
   private static String fd_6x_1749;
   private static final long a = aq.a(5100473949897576820L, 4779924000381345315L, MethodHandles.lookup().lookupClass()).a(75874674377980L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   public wf(@Nullable mk var1) {
      long var2 = a ^ 19872675655089L;
      super(var1, jv.color);
      this.fd_9_1746 = new HashMap();
      this.fd_6g_1744 = C_0T_30.m_6_R0(this, b(20074, 1491780196652862225L ^ var2), 5);
      this.fd_6y_1747 = C_0T_30.m_6_R0(this, b(12377, 949870130259047706L ^ var2), b(30212, 968594620773430098L ^ var2));
      this.fd_6C_1748 = C_0T_30.m_6_R0(this, b(20175, 941288716807424917L ^ var2), false);
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 37219281855423L;
      long var6 = var4 ^ 118342334024345L;
      long var8 = var4 ^ 14646576165525L;
      if (la.t(var2.getPacketType()) || var2.getPacketType() == Client.PONG || var2.getPacketType() == Client.WINDOW_CONFIRMATION) {
         this.m_5_R0(new Object[]{var6});
      } else if (var2.getPacketType() == Client.INTERACT_ENTITY) {
         if (!fd_3_1743) {
            return false;
         }

         if (var3 == null) {
            return false;
         }

         PacketWrapper var11 = var3;
         boolean var12 = false;
         if (!(var11 instanceof WrapperPlayClientInteractEntity)) {
            throw new ClassCastException(m_4_R0(new Object[]{var8, var11.getClass(), WrapperPlayClientInteractEntity.class}));
         }

         WrapperPlayClientInteractEntity var10 = (WrapperPlayClientInteractEntity)var11;
         this.fd_9_1746
            .put(
               var10.getEntityId(),
               new C_6r_298(
                  new Vector(
                     ((Number)this.h().m_h_R15().m_2_3075(new Object[0]).m_2_916(new Object[0])).doubleValue(),
                     ((Number)this.h().m_h_R15().m_0_3077(new Object[0]).m_2_916(new Object[0])).doubleValue(),
                     ((Number)this.h().m_h_R15().m_4_3078(new Object[0]).m_2_916(new Object[0])).doubleValue()
                  ),
                  var10.getAction()
               )
            );
      } else if (var2.getPacketType() == Client.ATTACK) {
         if (!fd_3_1743) {
            return false;
         }

         if (var3 == null) {
            return false;
         }

         PacketWrapper var14 = var3;
         boolean var15 = false;
         if (!(var14 instanceof WrapperPlayClientAttack)) {
            throw new ClassCastException(m_4_R0(new Object[]{var8, var14.getClass(), WrapperPlayClientAttack.class}));
         }

         WrapperPlayClientAttack var13 = (WrapperPlayClientAttack)var14;
         this.fd_9_1746
            .put(
               var13.getEntityId(),
               new C_6r_298(
                  new Vector(
                     ((Number)this.h().m_h_R15().m_2_3075(new Object[0]).m_2_916(new Object[0])).doubleValue(),
                     ((Number)this.h().m_h_R15().m_0_3077(new Object[0]).m_2_916(new Object[0])).doubleValue(),
                     ((Number)this.h().m_h_R15().m_4_3078(new Object[0]).m_2_916(new Object[0])).doubleValue()
                  ),
                  InteractAction.ATTACK
               )
            );
      }

      return false;
   }

   public void m_2_3703(long var1, @NotNull EntityDamageByEntityEvent var3) {
      long var4 = (var1 ^ 81372321632429L) >>> 8;
      int var6 = (int)((var1 ^ 81372321632429L) << 56 >>> 56);
      if (this.fd_8_1745) {
         this.fd_8_1745 = (boolean)d(7502, 6854844078859845789L ^ var1);
         int var7 = this.h();
         int var8 = this.m_6_R2(new Object[0]);
         if (0 <= var8 ? var8 <= var7 : false) {
            C_0j_47 var9 = C_0j_47.angle.m_6_1519(this.m_1_R0(new Object[0]), var4, (byte)var6);
            switch (var9) {
               case radius:
                  break;
               case damage:
                  var3.setDamage(0.0);
                  break;
               case length:
                  var3.setCancelled(true);
                  break;
               default:
                  throw new NoWhenBranchMatchedException();
            }
         }
      }
   }

   static {
      long var20 = a ^ 98403310681678L;
      m_6_3707(null);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[33];
      int var16 = 0;
      String var15 = "\u0011n°j\u0086X\u001d\u0016^\u0018\u008a\u0083)²¡4\u0010wÝ\u001a\u0098]¦\u009f0bmu»æ·\u0016\u0016\u0010ñ'?c\u008102m\u001d\u0016A]·ëÒ;\u0018\bG=¯\u0085Â/Ôã[\u001fì\u0001ûl\u0089þ\u0081d-Yñ8« /\"¸Í(ê\u000fï¬¨¢\u008b\u0097ñE\u008c\u0016ÐV\u0013%«Ô\u0013\u0091i\u008fOñHrL(!\u009fe\u0083\u0003#L¬~\tÂ¡Áøû½êiÝ\u0085\u008c\u001f\u0080¤ÎE\u000e2Ù;\"óó\u0098\u0014ôÿÁÊO\u0010\u0088\u009eã¶ Ö,¶ÉDÆäH3øÉ\u0010J\u0089\"\u009bz\u0097ËÇ\u0096qºû¨\u009bÓ<\u0010ÈP\u0004°_¨æ\u00120{£\u001fGµ·Þ\u0010oL¥7¶Ã\u0005ùØ\u000fËà\u008fË`m\u0010Ü-\\XÃ#\u0019\u001fäC\nÕN±Õ`\u0010QiËâðH,qùÀ\u008d|I>%Ö(\u0092u5=§ä¨¤áùÎª\u001fñÆãï¥°iNz\u000e¶fWTe\u0088(V\u0007ðº\u0080rÉ\u0096¾)\u0010I\u0010;ÿe\u0081>oA¿\u0012Ï)\bw\u0087\u0010:Üäã\u0090\u0097@á\u000e«¿\tÝî\u0081\u009a\u00103\u0090X¾¢\\«ªÞß\u0010pýcf<0·\u001e´\u0014\u00948ÈÝ\fÇ¨lSG<T¸~=\u0015æ\u0090b\u001d\u001cp\u009a\u0002ÎMðªïÁ\u0006>nÑ\u0081\u009f¿+\u000f\u0096\u007f\u001dsI ì\u0083J»7|½\u0017S\t~~\u0005.Ê`\u009f\u000bÀ9o\u0087e«\u0090Õ®@ KT¨\u0010\u008e\u0085\u00139üÄV\u0006\u0084{{ïÆÓ¹\u001e8&ª\u008fì\u0086oÄ«lY\u000b÷¦Aq|Ä\u0097\u0000hÄ\u0096Àh\u0006ê±\u0014#\u0086\u0016¤\"ò7ÍW\u0095%ð\u0082>\u0002QØõ\f·¡Aú$¨¤aï\u0018f}Éîj\u0095¬\u009a§Ç\t\u00ad4{ZÄPï¹$`½äM\u0010®5O\u0004A\u009bP³p2í*\u0092©Ýº\u0018NEý£©VfØFÌ\"Ù`þÎM\u009d\u001a~\u0086\u000f¹eV ÐÌ\u0000ã\u007fÌ\u000e\u00119ùò\"\u0099ÄàVN\rÎ\\6õDê¼V\u0091_}t\u0001ò\u0018!5\u007f$\u0092ûÉW\u0017O\u009a¸F#Ji}=äç&\u0093\tµ\u0010\u008a/\u00ad£n3ÓgË'²¬kõº°\u0010MÕ#\u001aúAÚ\u0011~t\u0007\u007f[é\u000eáP\t`\u009dì} ã\u0092\u00126\u0007¢\u0004µW0Ð¤ÐwÙNíÀmcÎ¹\u008e\u001c2µ\u0092=*x#ßÛTë¥¹\u000e\u008bx9I¦ç\u001eÓ!]aT!¤\u0000\u0090ï\u0013û(\u0006=\u0086òâ\u000f±í8@c!:~¨Ä(¬²§)Î\u0010c`©\u00824ùw'\bVD.èjy\u0007XjhiYu\u000e\u0087;eÕ~ð¥Ñ\u0015\u0011Æ ög\u007fvv-È\u0089\u001d¡úh).á:ËCês;z\u0019\u0005a\r]bøA\u001aü\u0010ò\\#3ÂÊ\u009a\u0093\u008a´õ¤'\n[½";
      int var17 = "\u0011n°j\u0086X\u001d\u0016^\u0018\u008a\u0083)²¡4\u0010wÝ\u001a\u0098]¦\u009f0bmu»æ·\u0016\u0016\u0010ñ'?c\u008102m\u001d\u0016A]·ëÒ;\u0018\bG=¯\u0085Â/Ôã[\u001fì\u0001ûl\u0089þ\u0081d-Yñ8« /\"¸Í(ê\u000fï¬¨¢\u008b\u0097ñE\u008c\u0016ÐV\u0013%«Ô\u0013\u0091i\u008fOñHrL(!\u009fe\u0083\u0003#L¬~\tÂ¡Áøû½êiÝ\u0085\u008c\u001f\u0080¤ÎE\u000e2Ù;\"óó\u0098\u0014ôÿÁÊO\u0010\u0088\u009eã¶ Ö,¶ÉDÆäH3øÉ\u0010J\u0089\"\u009bz\u0097ËÇ\u0096qºû¨\u009bÓ<\u0010ÈP\u0004°_¨æ\u00120{£\u001fGµ·Þ\u0010oL¥7¶Ã\u0005ùØ\u000fËà\u008fË`m\u0010Ü-\\XÃ#\u0019\u001fäC\nÕN±Õ`\u0010QiËâðH,qùÀ\u008d|I>%Ö(\u0092u5=§ä¨¤áùÎª\u001fñÆãï¥°iNz\u000e¶fWTe\u0088(V\u0007ðº\u0080rÉ\u0096¾)\u0010I\u0010;ÿe\u0081>oA¿\u0012Ï)\bw\u0087\u0010:Üäã\u0090\u0097@á\u000e«¿\tÝî\u0081\u009a\u00103\u0090X¾¢\\«ªÞß\u0010pýcf<0·\u001e´\u0014\u00948ÈÝ\fÇ¨lSG<T¸~=\u0015æ\u0090b\u001d\u001cp\u009a\u0002ÎMðªïÁ\u0006>nÑ\u0081\u009f¿+\u000f\u0096\u007f\u001dsI ì\u0083J»7|½\u0017S\t~~\u0005.Ê`\u009f\u000bÀ9o\u0087e«\u0090Õ®@ KT¨\u0010\u008e\u0085\u00139üÄV\u0006\u0084{{ïÆÓ¹\u001e8&ª\u008fì\u0086oÄ«lY\u000b÷¦Aq|Ä\u0097\u0000hÄ\u0096Àh\u0006ê±\u0014#\u0086\u0016¤\"ò7ÍW\u0095%ð\u0082>\u0002QØõ\f·¡Aú$¨¤aï\u0018f}Éîj\u0095¬\u009a§Ç\t\u00ad4{ZÄPï¹$`½äM\u0010®5O\u0004A\u009bP³p2í*\u0092©Ýº\u0018NEý£©VfØFÌ\"Ù`þÎM\u009d\u001a~\u0086\u000f¹eV ÐÌ\u0000ã\u007fÌ\u000e\u00119ùò\"\u0099ÄàVN\rÎ\\6õDê¼V\u0091_}t\u0001ò\u0018!5\u007f$\u0092ûÉW\u0017O\u009a¸F#Ji}=äç&\u0093\tµ\u0010\u008a/\u00ad£n3ÓgË'²¬kõº°\u0010MÕ#\u001aúAÚ\u0011~t\u0007\u007f[é\u000eáP\t`\u009dì} ã\u0092\u00126\u0007¢\u0004µW0Ð¤ÐwÙNíÀmcÎ¹\u008e\u001c2µ\u0092=*x#ßÛTë¥¹\u000e\u008bx9I¦ç\u001eÓ!]aT!¤\u0000\u0090ï\u0013û(\u0006=\u0086òâ\u000f±í8@c!:~¨Ä(¬²§)Î\u0010c`©\u00824ùw'\bVD.èjy\u0007XjhiYu\u000e\u0087;eÕ~ð¥Ñ\u0015\u0011Æ ög\u007fvv-È\u0089\u001d¡úh).á:ËCês;z\u0019\u0005a\r]bøA\u001aü\u0010ò\\#3ÂÊ\u009a\u0093\u008a´õ¤'\n[½"
         .length();
      char var14 = 16;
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
                     g = new String[33];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0083LoXa\u008fLý!'ì \u0088¡ÑÇ\u0084\u0082U[Sòyß";
                     int var5 = "\u0083LoXa\u008fLý!'ì \u0088¡ÑÇ\u0084\u0082U[Sòyß".length();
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
                     m = new Integer[3];
                     KProperty[] var22 = new KProperty[]{
                        Reflection.property1(
                           (PropertyReference1)(
                              new PropertyReference1Impl(wf.class, b(9853, 6804934719227490500L ^ var20), b(25193, 1723941382107641050L ^ var20), 0)
                           )
                        ),
                        Reflection.property1(
                           (PropertyReference1)(
                              new PropertyReference1Impl(wf.class, b(8390, 522297008977999476L ^ var20), b(24854, 4162557855480821677L ^ var20), 0)
                           )
                        ),
                        Reflection.property1(
                           (PropertyReference1)(
                              new PropertyReference1Impl(wf.class, b(26731, 2551980827667676891L ^ var20), b(21084, 6608591602687345917L ^ var20), 0)
                           )
                        )
                     };
                     fd_7_1742 = var22;
                     length = new ik(null);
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

                  var15 = ";Z©]u\u0012å'\u0012\u0007Ai\u0093+2Ol%\u0000r\u008c\u009epËWf)\bL³-î\"mh#46\u0002å\u0095K\u008d\u0001\u009e\u0090\u0004¼Þà\u0001~ºiPÍ\u0083æÙ&¹\u0007\u0096È\u0018 8Z\u0005±å.1éQk\u0094\f#\u001dò&/¹[i©º\u008c";
                  var17 = ";Z©]u\u0012å'\u0012\u0007Ai\u0093+2Ol%\u0000r\u008c\u009epËWf)\bL³-î\"mh#46\u0002å\u0095K\u008d\u0001\u009e\u0090\u0004¼Þà\u0001~ºiPÍ\u0083æÙ&¹\u0007\u0096È\u0018 8Z\u0005±å.1éQk\u0094\f#\u001dò&/¹[i©º\u008c"
                     .length();
                  var14 = '@';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   public static void m_6_3707(String var0) {
      fd_6x_1749 = var0;
   }

   public static String m_5_3708() {
      return fd_6x_1749;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 452;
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
            throw new RuntimeException("me/rerere/matrix/_/wf", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/wf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17060;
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
            throw new RuntimeException("me/rerere/matrix/_/wf", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/wf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
