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
import me.rerere.matrix._.ls;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientClickWindow;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.event.Event.Result;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryType.SlotType;
import org.bukkit.inventory.ItemStack;

public class C_42_181 extends kf {
   private boolean fd_3_604;
   private long fd_6y_605;
   private static boolean fd_8_606;
   private long fd_6x_607;
   private long fd_7_608;
   private long fd_9_609;
   private long fd_6C_610;
   private static int fd_6g_611;
   private static boolean fd_6i_612;
   private static final long a = aq.a(-5284433651964321206L, 2078161554417548068L, MethodHandles.lookup().lookupClass()).a(98088561339336L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   static {
      long var31 = a ^ 95452050451619L;
      m_6_1615(false);
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[11];
      int var27 = 0;
      String var26 = "¤\u009b\u001104«\u009d\u0099öc3ýZ:x\u0080´¬øàmP\u0092Ó\u0010\u009a]ÊàZ2Ç(F\u0001c \u001ai\u001fz´\u0015 \u008b\u0088¨Ú¿\u0002\u009cmÚ\u0090j\u0081\u000fÇd\u009c·\u0001>!ú\rÝ\u007fÞ\u0086\u0087\u000bÉ \rTóO\u0014«\u0092¥\u0081\u008e5áÆ\u009cþ0Lû\u0018´¸Ì'8Õ3]Ô\u0097î6µ\u0018Ý»\u0082nÃ¬\u0094\u008eò[9Á\\\u0081\nK\u007f\u009a2|ÀÆ6Ø`ñ¸É0\u009f®\u0085ö\u009e\u0003EÒ`\u0092\u0015\u0080%-/¿Á®\"z\\øjÍ\u001d\u009e»í\u0000üêfU}$úÂ\u001bµ!.wR\u0016\u0089µ)J¿êÐãÿà\u0090ÚhV\u0016H±e5±\u0089ü;èî11ÿÙÒfð\u0095OÎ-v*å\u009c\u0087\u0003Y\u0004\u0085¾Î\r\u0010A)Ó¢XäûÄ\u0012Ê,öôi\"\u0004`,büeæ\u000eôØq<»ó\u0087\u00033q\u001d;SH\u00adn÷á¡ÃLüezxåh\u0092ídêîQM?Þ(\fs¹\u0089\u0083J-\u0011\u0089\u00adVSðkïü\u0017\u008d6<}ºÖfÉg\u00876fß\u0085 5Ç;H+\u009fm\u0096\u000b©s¾\u0002\u0086jêÕÜ»dJ þ&ÐE]\u008d\u0007\u0013\fúlßÉO*\u0000 ½÷&\u0097N\u008bÚAÄ\u0083Î@©(F\u0018\u0091ºW\u0082*0fÿ\u0017T*\f~mFÞÅr'\u0087\u0019\u0080ó:";
      int var28 = "¤\u009b\u001104«\u009d\u0099öc3ýZ:x\u0080´¬øàmP\u0092Ó\u0010\u009a]ÊàZ2Ç(F\u0001c \u001ai\u001fz´\u0015 \u008b\u0088¨Ú¿\u0002\u009cmÚ\u0090j\u0081\u000fÇd\u009c·\u0001>!ú\rÝ\u007fÞ\u0086\u0087\u000bÉ \rTóO\u0014«\u0092¥\u0081\u008e5áÆ\u009cþ0Lû\u0018´¸Ì'8Õ3]Ô\u0097î6µ\u0018Ý»\u0082nÃ¬\u0094\u008eò[9Á\\\u0081\nK\u007f\u009a2|ÀÆ6Ø`ñ¸É0\u009f®\u0085ö\u009e\u0003EÒ`\u0092\u0015\u0080%-/¿Á®\"z\\øjÍ\u001d\u009e»í\u0000üêfU}$úÂ\u001bµ!.wR\u0016\u0089µ)J¿êÐãÿà\u0090ÚhV\u0016H±e5±\u0089ü;èî11ÿÙÒfð\u0095OÎ-v*å\u009c\u0087\u0003Y\u0004\u0085¾Î\r\u0010A)Ó¢XäûÄ\u0012Ê,öôi\"\u0004`,büeæ\u000eôØq<»ó\u0087\u00033q\u001d;SH\u00adn÷á¡ÃLüezxåh\u0092ídêîQM?Þ(\fs¹\u0089\u0083J-\u0011\u0089\u00adVSðkïü\u0017\u008d6<}ºÖfÉg\u00876fß\u0085 5Ç;H+\u009fm\u0096\u000b©s¾\u0002\u0086jêÕÜ»dJ þ&ÐE]\u008d\u0007\u0013\fúlßÉO*\u0000 ½÷&\u0097N\u008bÚAÄ\u0083Î@©(F\u0018\u0091ºW\u0082*0fÿ\u0017T*\f~mFÞÅr'\u0087\u0019\u0080ó:"
         .length();
      char var25 = ' ';
      int var36 = -1;

      label81:
      while (true) {
         String var37 = var26.substring(++var36, var36 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var37.getBytes("ISO-8859-1"));
            String var53 = b(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var53;
                  if ((var36 += var25) >= var28) {
                     f = var29;
                     g = new String[11];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[4];
                     int var14 = 0;
                     String var15 = "±ç\u0016\u0014*]\u0015BÚ\u007f×\u009e®\u0005..";
                     int var16 = "±ç\u0016\u0014*]\u0015BÚ\u007f×\u009e®\u0005..".length();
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
                                    m = new Integer[4];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[4];
                                    int var3 = 0;
                                    String var4 = "{µ\u0007¨Bï+\u009dp¿%\u000bUd*\u0002";
                                    int var5 = "{µ\u0007¨Bï+\u009dp¿%\u000bUd*\u0002".length();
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
                                                   fd_6g_611 = d(1566, 7510580011605317988L ^ var31);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "\u000e/0\u0098\u001eßª\u0001+\u000e1\u0093À0\u0006°";
                                                var5 = "\u000e/0\u0098\u001eßª\u0001+\u000e1\u0093À0\u0006°".length();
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

                                 var15 = "^¢Í\u0003o\u0098]ÈD\u001bµå>æ<Î";
                                 var16 = "^¢Í\u0003o\u0098]ÈD\u001bµå>æ<Î".length();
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

                  var25 = var26.charAt(var36);
                  break;
               default:
                  var29[var27++] = var53;
                  if ((var36 += var25) < var28) {
                     var25 = var26.charAt(var36);
                     continue label81;
                  }

                  var26 = " \u0013)QJ2Ì\"G ìÚ©äê\u0007hQl\u0003R\u009fj¾lBG\b\u0086ª!©\u0011×\"xd¯\u0091dW5ê;\u0094\t7¦íÞ]\u0015{\u0007\u000er\u001dcwðË*Tnüª\u0099Oó¤ªÀr\u0088\bS7g\u0090g ó¯´QöAñ\u008d?\u0092\u0018\"\u00ad\f\f?r8{¿\u00994ÀQ(ç'y\u0015hÞâ\u00ad\u0084øÄñ×gê";
                  var28 = " \u0013)QJ2Ì\"G ìÚ©äê\u0007hQl\u0003R\u009fj¾lBG\b\u0086ª!©\u0011×\"xd¯\u0091dW5ê;\u0094\t7¦íÞ]\u0015{\u0007\u000er\u001dcwðË*Tnüª\u0099Oó¤ªÀr\u0088\bS7g\u0090g ó¯´QöAñ\u008d?\u0092\u0018\"\u00ad\f\f?r8{¿\u00994ÀQ(ç'y\u0015hÞâ\u00ad\u0084øÄñ×gê"
                     .length();
                  var25 = 16;
                  var36 = -1;
            }

            var37 = var26.substring(++var36, var36 + var25);
            var10001 = 0;
         }
      }
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 35206933061796L;
      long var6 = (var4 ^ 93878691450759L) >>> 8;
      int var8 = (int)((var4 ^ 93878691450759L) << 56 >>> 56);
      long var9 = var4 ^ 98599229714802L;
      long var11 = var4 ^ 9410026937787L;
      boolean var13 = false;
      if (var1 == Client.HELD_ITEM_CHANGE
         || var1 == Client.CLOSE_WINDOW
         || var1 == Client.CLICK_WINDOW
         || la.m_6_3043(var6, var1, (byte)var8)
         || la.m_6_3041(var11, var2)) {
         long var14 = nb.x();
         if (w.x() == w.token && var1 == Client.CLICK_WINDOW && nb.x() - this.fd_6x_607 <= e(31902, 4469092182755709318L ^ var4)) {
            int var16 = ((WrapperPlayClientClickWindow)var3).getSlot();
            if (var16 != d(9536, 8478237101653636671L ^ var4)) {
               String var10001 = b(25643, 3685563963934377798L ^ var4);
               Object[] var10005 = new Object[]{null, var9};
               var10005[0] = var16;
               this.h(var10001, m_0_1614(var10005), fd_6g_611);
               this.fd_3_604 = (boolean)d(19941, 357039013459615387L ^ var4);
            }
         }

         if (var1 == Client.HELD_ITEM_CHANGE
            && var14 - this.fd_6C_610 <= e(24340, 3594361805399831053L ^ var4)
            && var14 - this.fd_7_608 <= e(968, 3210631972467601106L ^ var4)) {
            this.h(b(25643, 3685563963934377798L ^ var4), b(19074, 6772997331390441953L ^ var4), 0);
            var13 = true;
         }

         if (la.m_6_3041(var11, var2)) {
            this.fd_6x_607 = var14;
         }

         if (la.m_6_3043(var6, var1, (byte)var8)) {
            this.fd_7_608 = var14;
         }

         if (var1 == Client.HELD_ITEM_CHANGE) {
            this.fd_6C_610 = var14;
         }
      }

      return var13;
   }

   @Override
   public void z() {
      long var1 = a ^ 103444492623995L;
      fd_8_606 = this.h().getBoolean(b(12440, 9219479466716320546L ^ var1), true);
      fd_6g_611 = this.h().getInt(b(25469, 4409999639584276678L ^ var1), 1);
   }

   @Override
   public void h(@NotNull InventoryClickEvent var1) {
      long var2 = a ^ 96693387614044L;
      long var4 = var2 ^ 38813000414417L;
      long var6 = var2 ^ 33257297903510L;
      long var8 = var2 ^ 12496744761770L;
      if (!var1.isCancelled()) {
         if (var1.getClick() == ClickType.SHIFT_LEFT && var1.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY && var1.getSlotType() == SlotType.CONTAINER
            )
          {
            C_0x_61 var10 = C_0p_53.m_6_479(var1);
            ItemStack var11 = var1.getCurrentItem();
            if (var10.m_2_575(new Object[]{var6}).getType() == InventoryType.CRAFTING
               && var10.m_6_576(new Object[]{var4}).getType() == InventoryType.PLAYER
               && var11 != null
               && m_6_1613(var11.getType(), var8)) {
               long var12 = nb.x() - this.fd_6y_605;
               this.fd_6y_605 = nb.x();
               if (var12 < e(8124, 9178431272922416479L ^ var2) && fd_6g_611 > 0) {
                  this.h(b(1794, 5480455187869832092L ^ var2), b(19926, 3978280881763637569L ^ var2), fd_6g_611);
                  var1.setResult(Result.DENY);
               }
            }
         }

         if (this.fd_3_604) {
            this.fd_3_604 = (boolean)d(10941, 6249715671016787513L ^ var2);
            if (fd_8_606) {
               var1.setCancelled(true);
               var1.getWhoClicked().closeInventory();
            }
         }
      }
   }

   public C_42_181(mk var1) {
      long var2 = a ^ 3938492267882L;
      super(var1);
      this.fd_3_604 = (boolean)d(1566, 7510497845259241645L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.margin});
   }

   public static void m_6_1615(boolean var0) {
      fd_6i_612 = var0;
   }

   public static boolean m_6_1616() {
      return fd_6i_612;
   }

   public static boolean m_2_1617() {
      boolean var0 = m_6_1616();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27124;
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
            throw new RuntimeException("me/rerere/matrix/_/42", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/42" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6637;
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
            throw new RuntimeException("me/rerere/matrix/_/42", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/42" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26504;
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
            throw new RuntimeException("me/rerere/matrix/_/42", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/42" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
