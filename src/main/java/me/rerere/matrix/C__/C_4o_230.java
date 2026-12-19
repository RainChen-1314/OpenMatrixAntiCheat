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
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.n;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.ConfigurationSection;

public class C_4o_230 extends kf {
   private static int fd_9_891;
   private double fd_6n_892;
   private int fd_3_893;
   private static boolean fd_7_894;
   private int fd_6f_895;
   private static boolean fd_8_896;
   private final List fd_6A_897;
   private boolean fd_6C_898;
   private long fd_6q_899;
   private static boolean fd_6J_900;
   private static int fd_6i_901;
   private long fd_6x_902;
   private static boolean fd_6g_903;
   private static int fd_6y_904;
   private static final long a = aq.a(3283412310137771131L, 6207624562884518718L, MethodHandles.lookup().lookupClass()).a(278966176042577L);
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
      long var31 = a ^ 21318398187698L;
      m_6_1933(22);
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[17];
      int var27 = 0;
      String var26 = "R£WIRíþ¬©UÇß\u0089¶\u0089\u0012 gXõae\u001e}£ýs)â3\u001b\u0017=«BfI²\u00931~±é¬TIÀG©(jù\t| ls¸&!\u008fêMD48¶\u0000Àr«\u009cÒéÊ£8ÇD2¾â\u0080SØ\u0084éMîZ@$\u008b\u0086'{ôO¦æ\u0004Q¶\u0015\tì¦ö\u0015åÛ¿æw¡¬Óó\u001fX³?^È\u008b\u0011ë\u007fn²¬¥¾à+ù$\u0082Õ9\u0080eØö.yFd\u008fôøÉèÿ¨ \u008dáÆÓ`\u0010\u0019Â\b\u009c\u0084\u0098ktÁî\u009aû\u00973±k>l\u0019)nèaÇ³\u008a ãMýH\u001a\u009aÆ`ì Ú7Ç\b\u0014¶»ºÿ²±\u0094®q8\u001f]4\u009d<\u0013,8½?\u0099H3 Âæ 7 UûÓ{.U1ï,[cê\u001dBÍòåÎèÈBzs^\u0001\u0087\u001e/\u008aÀèà\u0093\u0098:[$ý\u0013\u0010\u009b*$4Á ]\u0080 ¤t|Ø\u007f\u000f±dé\u009av\u009f4´²úÊBåQOê´\u009fT¥¹7\u0018 uý\u0003n\u0099\u0083\t,\u0003×\u009c2ÞV\f&çê:\u0081&³°l·\u0000I\u0018õ*Ë\u0014 É\u0007\u001b«\r\u001aUtv\u000e\u0016ô¼k\rTë\u009dþ\u0018Õr\u0001w¼\u0015¶TUFdl\u0018²<2\u0005þ\u0092¦ãµ\u0001×áÎ\u0098j°áï\u0085ÓÊÕÌù í\u00ad\u001c\u0010ÃÐf+c,U*,ãI«\u001dRAØXÑJÃ\u000bb÷\u0099|Y³Z\u0018FÆ©WÈª<\b[Ä<<ÜÜÇ«Ö\u0095Ý!\u0083\u009f=#h;&m¾Ø\u0007l ½²Ë\u0018\u009eq¥Äo0\u008aj,ÒØ\u0001às\u0098FùÒ-}è/\u001d9*¿]\u0015BD'¥¶\u0096ug§mã5¬ºê3Á\u0093R\u0089p´F1|Ð~åÝ\u001e5EæZÓz]ágÐ\u0012\b\u008aRaÁCWd3øJã5¥½ÌÂd\u001a\u0018z\u0003< 8Å÷ìA,mBð \u0016°ÍÌ??¸Óý÷·7aÖ\u00ad\u0007ãù\u009eA¶è";
      int var28 = "R£WIRíþ¬©UÇß\u0089¶\u0089\u0012 gXõae\u001e}£ýs)â3\u001b\u0017=«BfI²\u00931~±é¬TIÀG©(jù\t| ls¸&!\u008fêMD48¶\u0000Àr«\u009cÒéÊ£8ÇD2¾â\u0080SØ\u0084éMîZ@$\u008b\u0086'{ôO¦æ\u0004Q¶\u0015\tì¦ö\u0015åÛ¿æw¡¬Óó\u001fX³?^È\u008b\u0011ë\u007fn²¬¥¾à+ù$\u0082Õ9\u0080eØö.yFd\u008fôøÉèÿ¨ \u008dáÆÓ`\u0010\u0019Â\b\u009c\u0084\u0098ktÁî\u009aû\u00973±k>l\u0019)nèaÇ³\u008a ãMýH\u001a\u009aÆ`ì Ú7Ç\b\u0014¶»ºÿ²±\u0094®q8\u001f]4\u009d<\u0013,8½?\u0099H3 Âæ 7 UûÓ{.U1ï,[cê\u001dBÍòåÎèÈBzs^\u0001\u0087\u001e/\u008aÀèà\u0093\u0098:[$ý\u0013\u0010\u009b*$4Á ]\u0080 ¤t|Ø\u007f\u000f±dé\u009av\u009f4´²úÊBåQOê´\u009fT¥¹7\u0018 uý\u0003n\u0099\u0083\t,\u0003×\u009c2ÞV\f&çê:\u0081&³°l·\u0000I\u0018õ*Ë\u0014 É\u0007\u001b«\r\u001aUtv\u000e\u0016ô¼k\rTë\u009dþ\u0018Õr\u0001w¼\u0015¶TUFdl\u0018²<2\u0005þ\u0092¦ãµ\u0001×áÎ\u0098j°áï\u0085ÓÊÕÌù í\u00ad\u001c\u0010ÃÐf+c,U*,ãI«\u001dRAØXÑJÃ\u000bb÷\u0099|Y³Z\u0018FÆ©WÈª<\b[Ä<<ÜÜÇ«Ö\u0095Ý!\u0083\u009f=#h;&m¾Ø\u0007l ½²Ë\u0018\u009eq¥Äo0\u008aj,ÒØ\u0001às\u0098FùÒ-}è/\u001d9*¿]\u0015BD'¥¶\u0096ug§mã5¬ºê3Á\u0093R\u0089p´F1|Ð~åÝ\u001e5EæZÓz]ágÐ\u0012\b\u008aRaÁCWd3øJã5¥½ÌÂd\u001a\u0018z\u0003< 8Å÷ìA,mBð \u0016°ÍÌ??¸Óý÷·7aÖ\u00ad\u0007ãù\u009eA¶è"
         .length();
      char var25 = 16;
      int var35 = -1;

      label72:
      while (true) {
         String var36 = var26.substring(++var35, var35 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var36.getBytes("ISO-8859-1"));
            String var50 = b(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var50;
                  if ((var35 += var25) >= var28) {
                     f = var29;
                     g = new String[17];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[9];
                     int var14 = 0;
                     String var15 = "\u000bÞ*½(El÷µ¶v´\u0080\u001dO£³ýîs\b\u0085%ÂÁö\u0088Â]\u009fP7ÅrÂU\u0004:;Í\u009b\u008fâ4\u0016ð ¨¼¹f1\"õOc";
                     int var16 = "\u000bÞ*½(El÷µ¶v´\u0080\u001dO£³ýîs\b\u0085%ÂÁö\u0088Â]\u009fP7ÅrÂU\u0004:;Í\u009b\u008fâ4\u0016ð ¨¼¹f1\"õOc".length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var39 = var17;
                        var10001 = var14++;
                        long var54 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var19 = var54;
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
                           long var62 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var39[var10001] = var62;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[9];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "µ\u007fB2Müi\u0093Rc\u0097\u008f¥>eï";
                                    int var5 = "µ\u007fB2Müi\u0093Rc\u0097\u008f¥>eï".length();
                                    byte var2 = 0;

                                    do {
                                       int var47 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var47, var2).getBytes("ISO-8859-1");
                                       var47 = var3++;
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
                                       var62 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var61 = -1;
                                       var6[var47] = var62;
                                    } while (var2 < var5);

                                    p = var6;
                                    q = new Long[2];
                                    fd_6i_901 = d(32013, 458786202863011790L ^ var31);
                                    fd_9_891 = d(10726, 6202382064219706144L ^ var31);
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "Ñgä\u0002¾\u0007Ù=]\u0005\u009bñKo²D";
                                 var16 = "Ñgä\u0002¾\u0007Ù=]\u0005\u009bñKo²D".length();
                                 var13 = 0;
                           }

                           byte var46 = var13;
                           var13 += 8;
                           var18 = var15.substring(var46, var13).getBytes("ISO-8859-1");
                           var39 = var17;
                           var10001 = var14++;
                           var54 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var35);
                  break;
               default:
                  var29[var27++] = var50;
                  if ((var35 += var25) < var28) {
                     var25 = var26.charAt(var35);
                     continue label72;
                  }

                  var26 = "Í\u000e\fÏh\u0004¬ä\u0097\u001dö¬î{o\u0017/½\u009c\u008cQ1\u0003'\u0088\\\u0083@\u008cdõ\u000b\u0098ï)ÁÆ=\u0012hÔ\tm\u0087Q«ÅB÷am\u0081NÁ]Z!Æ\u0007Ö\u0015å/µ*\f7\u008d*AÓÛcyàÈ¥9Ø+\u0016/ñ¿ëª\u0016\u0089!»\u0095\u0092µò*\u001d/\u000b.f3ÆC·ù¢[ \n)-·¸\u000e\u0011Kß\u0010µø¤\t·zÁ)\u0088AL\u0094\u001eH\u0090\u0014È\u0081¶]'\u001få\u0010;0+z\t\u009d\u0094o_´F<Ø]þ-¢Èù";
                  var28 = "Í\u000e\fÏh\u0004¬ä\u0097\u001dö¬î{o\u0017/½\u009c\u008cQ1\u0003'\u0088\\\u0083@\u008cdõ\u000b\u0098ï)ÁÆ=\u0012hÔ\tm\u0087Q«ÅB÷am\u0081NÁ]Z!Æ\u0007Ö\u0015å/µ*\f7\u008d*AÓÛcyàÈ¥9Ø+\u0016/ñ¿ëª\u0016\u0089!»\u0095\u0092µò*\u001d/\u000b.f3ÆC·ù¢[ \n)-·¸\u000e\u0011Kß\u0010µø¤\t·zÁ)\u0088AL\u0094\u001eH\u0090\u0014È\u0081¶]'\u001få\u0010;0+z\t\u009d\u0094o_´F<Ø]þ-¢Èù"
                     .length();
                  var25 = 24;
                  var35 = -1;
            }

            var36 = var26.substring(++var35, var35 + var25);
            var10001 = 0;
         }
      }
   }

   public double m_6_1926(Object[] var1) {
      return this.fd_6n_892;
   }

   public int m_2_1927(Object[] var1) {
      return this.fd_6f_895;
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 93323368911091L;
      if (var1 == Client.ANIMATION) {
         this.fd_6C_898 = (boolean)d(24382, 7200960306270793149L ^ var4);
      }

      return false;
   }

   public C_4o_230(mk var1) {
      long var2 = a ^ 125176739961180L;
      super(var1);
      this.fd_6n_892 = 0.0;
      this.fd_3_893 = d(9200, 6730841393139308767L ^ var2);
      this.fd_6A_897 = new ArrayList();
      this.fd_6C_898 = (boolean)d(9200, 6730841393139308767L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.radius});
   }

   @Override
   public void h(int var1) {
      long var2 = a ^ 48160316279382L;
      long var4 = var2 ^ 105557291575352L;
      long var6 = var2 ^ 134196828553490L;
      long var8 = var2 ^ 139235574366391L;
      long var10 = var2 ^ 111704862147718L;
      if (this.fd_6C_898 && fd_8_896) {
         boolean var12 = this.h().m_h_R17() == me.rerere.matrix._.n.opacity && w.t(w.token);
         if (!var12) {
            this.h(b(2748, 1037348244154482154L ^ var2), m_0_1928(new Object[]{var8, this.h().m_h_R17().h()}), 3);
         }
      }

      this.fd_6C_898 = (boolean)d(18382, 6318953114188804077L ^ var2);
      long var17 = nb.x();
      long var14 = var17 - this.fd_6q_899;
      if (var14 >= e(22459, 7311686257017939983L ^ var2)) {
         this.fd_6q_899 = var17;
      } else {
         this.fd_6A_897.add(Math.round((float)var14 / 50.0F));
         this.fd_3_893++;
         if (var17 - this.fd_6x_902 > e(18725, 7528152915780171408L ^ var2)) {
            this.fd_6n_892 = this.fd_6n_892 + this.fd_3_893;
            this.fd_6n_892 /= 2.0;
            this.fd_6f_895 = this.fd_3_893;
            if (this.fd_3_893 > fd_9_891 && fd_6J_900) {
               if (fd_6g_903) {
                  int var16 = 4 + Math.min(d(13965, 2317858751292219053L ^ var2), (this.fd_3_893 - fd_9_891) / 2);
                  String var10001 = b(25977, 3494560393763230252L ^ var2);
                  int var10003 = this.fd_3_893;
                  Object[] var10006 = new Object[]{null, null, fd_9_891};
                  var10006[1] = var10003;
                  var10006[0] = var6;
                  this.h(var10001, m_4_R1(var10006), var16);
               } else {
                  String var18 = b(23678, 5640793862892464934L ^ var2);
                  int var10002 = this.fd_3_893;
                  Object[] var19 = new Object[]{null, null, fd_9_891};
                  var19[1] = var4;
                  var19[0] = var10002;
                  this.h(var18, m_1_1931(var19), 4);
               }
            }

            this.fd_6x_902 = var17;
            this.fd_3_893 = d(9200, 6730799518390258645L ^ var2);
         }

         if (this.fd_6A_897.size() >= fd_6i_901) {
            this.m_4_R0(new Object[]{var10});
            this.fd_6A_897.clear();
         }

         this.fd_6q_899 = var17;
      }
   }

   @Override
   public void z() {
      long var1 = a ^ 47213615075372L;
      ConfigurationSection var3 = this.h();
      fd_9_891 = var3.getInt(b(6826, 6139125437732550530L ^ var1), d(23907, 6209371045000965949L ^ var1));
      fd_6i_901 = var3.getInt(b(1229, 4766129056939633124L ^ var1), d(16608, 4856757893827556021L ^ var1));
      fd_6J_900 = var3.getBoolean(b(13267, 2919336644719828734L ^ var1), true);
      fd_8_896 = var3.getBoolean(b(15033, 4628847809250318234L ^ var1), true);
      fd_7_894 = var3.getBoolean(b(7980, 7030565511456977420L ^ var1), true);
      fd_6g_903 = var3.getBoolean(b(14228, 2971937366388988606L ^ var1), true);
   }

   public static void m_6_1933(int var0) {
      fd_6y_904 = var0;
   }

   public static int m_6_1934() {
      return fd_6y_904;
   }

   public static int m_0_1935() {
      int var0 = m_6_1934();

      try {
         return var0 == 0 ? 27 : 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26470;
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
            throw new RuntimeException("me/rerere/matrix/_/4o", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4o" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14355;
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
            throw new RuntimeException("me/rerere/matrix/_/4o", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4o" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12161;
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
            throw new RuntimeException("me/rerere/matrix/_/4o", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4o" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
