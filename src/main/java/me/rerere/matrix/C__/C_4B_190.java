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
import me.rerere.matrix._.mk;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.w;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerVelocityEvent;
import org.bukkit.potion.PotionEffectType;

public class C_4B_190 extends kf {
   private static boolean fd_3_673;
   private double fd_6y_674;
   private long fd_8_675;
   private long fd_6x_676;
   private static boolean fd_7_677;
   private static int fd_9_678;
   private long fd_6C_679;
   private double fd_6g_680;
   private static String fd_6i_681;
   private static final long a = aq.a(6592856002853350802L, 975921571104602287L, MethodHandles.lookup().lookupClass()).a(246640371043037L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Long[] m;
   private static final Map n;

   @Override
   public void h(@NotNull PlayerTeleportEvent var1) {
      this.fd_8_675 = nb.x();
   }

   @Override
   public void z() {
      long var1 = a ^ 42678148232151L;
      fd_9_678 = this.h().getInt(b(1303, 6917972268286329118L ^ var1), 5);
      fd_7_677 = this.h().getBoolean(b(6245, 2424909298858286190L ^ var1), true);
      fd_3_673 = this.h().getBoolean(b(2955, 1096169922845659015L ^ var1), true);
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 23062056446819L;
      Player var6 = var1.getPlayer();
      if (oa.x(var6) && var3.getY() > var2.getY() && System.currentTimeMillis() - this.fd_6C_679 > d(27053, 4006213003139828263L ^ var4)) {
         this.fd_6g_680 = var3.getY() - var2.getY();
      }

      if (w.t(w.token) && var6.isGliding()) {
         this.fd_6x_676 = nb.x();
      }
   }

   public void m_2_1673(long var1, @NotNull EntityDamageByEntityEvent var3) {
      long var4 = var1 ^ 74099544865557L;
      Player var6 = (Player)var3.getDamager();
      if (var6.getGameMode() == GameMode.SURVIVAL || var6.getGameMode() == GameMode.ADVENTURE) {
         if (!w.t(w.token) || !var6.isGliding() && nb.x() - this.fd_6x_676 > d(20694, 3181201662780374738L ^ var1)) {
            if (!w.x(w.weight) || !var6.isSwimming()) {
               if (nb.m_h_R1() - this.fd_8_675 > d(17088, 7732660437194042566L ^ var1)) {
                  if (var6.getFallDistance() > 0.0F
                     && !oa.m_0_3247(var6)
                     && !var6.isInsideVehicle()
                     && !var6.hasPotionEffect(PotionEffectType.BLINDNESS)
                     && !rb.m_2_3376(var6)
                     && !rb.m_5_3403(var6)
                     && this.h().m_h_R8().fd_6_1589 == 0) {
                     this.m_6_1671(var3, var6, var4);
                  }

                  this.fd_6g_680 = 0.0;
               }
            }
         }
      }
   }

   public C_4B_190(mk var1) {
      super(var1, jv.angle);
   }

   public void m_6_1674(@NotNull PlayerVelocityEvent var1) {
      this.fd_6C_679 = System.currentTimeMillis();
   }

   public static void m_6_1676(String var0) {
      fd_6i_681 = var0;
   }

   public static String m_6_1677() {
      return fd_6i_681;
   }

   static {
      long var11 = a ^ 126394110722817L;
      m_6_1676("IfsYy");
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "\u009b²+Í\u0094\u001eúÁbñ\u009dÄS-¦ðÚ;ù_7¼o;3Û\u0084\u0081\u0084fäª\u0005Él¶1\fÀ\u0091(6âÔ<A¡\u000fe\u0083\u009fý¨2\u00889¨³_\u0002ÐñQn6»å\b%:P¯þ¤\u0003¢ÄÞöû}fa9¸J7WO\u007f¾½\u008a\"Ï\u0087(f\u0083\u0013zB}øµîF3\u001fþè¡ð\u008c\u001d\u0085\u00128On\u008e\u0095I\u0097\u001b\u0095\u008eÒ\u008f^\u0095 %\u008d[Vg ªlX\u0018%\u008aM%\u001c\u00adl£[\u000eüÔîÖ0V3P<\u0019\u0006´×þ\u0011C\u008eT0F©7,\u008a\u009d<\u008e±\u0084\u0097:ÑZ¦\u008d\u009dåË\u0007\u000e}\u008a¸\u0093Éi+¦MOû\u0005f¥<ÐN6ð@ZC`¨bí÷0dlîÍ\u008cgÉ\u00adý°\u0002÷\u0001ô\u0015\u0010³Ç¹L{\ry6\u0016^;.ß¿ßÓ`\u008cÍ\f4¶ô\u007f*?°4\u0094ÕX\u0019(&1\u0003\u0092æjè?Ý¥O\u0099\u001ckócòö\u0011-\u001bW\u001a©¾«sÈÏó_16\u000f\u0080®\u0084¾¾¸0\u0084ª\u000eéÀêve\u0005ªÎæ\u009cÒ\u0003Ö\u001b\u009cáX\"xG;1^nÂr1&·Ú\u0091ò\u0089¦ÔD\u001e\u0090äµE¼ð¹Â\u00104\u0083Gº+»1\u009e\u000bÇkûbþ$\u0017";
      int var19 = "\u009b²+Í\u0094\u001eúÁbñ\u009dÄS-¦ðÚ;ù_7¼o;3Û\u0084\u0081\u0084fäª\u0005Él¶1\fÀ\u0091(6âÔ<A¡\u000fe\u0083\u009fý¨2\u00889¨³_\u0002ÐñQn6»å\b%:P¯þ¤\u0003¢ÄÞöû}fa9¸J7WO\u007f¾½\u008a\"Ï\u0087(f\u0083\u0013zB}øµîF3\u001fþè¡ð\u008c\u001d\u0085\u00128On\u008e\u0095I\u0097\u001b\u0095\u008eÒ\u008f^\u0095 %\u008d[Vg ªlX\u0018%\u008aM%\u001c\u00adl£[\u000eüÔîÖ0V3P<\u0019\u0006´×þ\u0011C\u008eT0F©7,\u008a\u009d<\u008e±\u0084\u0097:ÑZ¦\u008d\u009dåË\u0007\u000e}\u008a¸\u0093Éi+¦MOû\u0005f¥<ÐN6ð@ZC`¨bí÷0dlîÍ\u008cgÉ\u00adý°\u0002÷\u0001ô\u0015\u0010³Ç¹L{\ry6\u0016^;.ß¿ßÓ`\u008cÍ\f4¶ô\u007f*?°4\u0094ÕX\u0019(&1\u0003\u0092æjè?Ý¥O\u0099\u001ckócòö\u0011-\u001bW\u001a©¾«sÈÏó_16\u000f\u0080®\u0084¾¾¸0\u0084ª\u000eéÀêve\u0005ªÎæ\u009cÒ\u0003Ö\u001b\u009cáX\"xG;1^nÂr1&·Ú\u0091ò\u0089¦ÔD\u001e\u0090äµE¼ð¹Â\u00104\u0083Gº+»1\u009e\u000bÇkûbþ$\u0017"
         .length();
      char var16 = '`';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     f = var20;
                     g = new String[10];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "â\f¢ðÕ^\u0096Ý=J0ál\\4Ãìéð\u009dåt\u0092Þ";
                     int var5 = "â\f¢ðÕ^\u0096Ý=J0ál\\4Ãìéð\u009dåt\u0092Þ".length();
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     l = var6;
                     m = new Long[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = ":Ý\u0098ÙL9E R\u0001â*á]½ÊN\r.M¼£x$ªkòõãWÈë\u0000~)í.\u001cì\u0000HÒê¿¨\u0004ÈtÊÉ\u009fZÀ/µÝÂÔ³Ë)\u000f`Ø6c\tâo\u0089nõ\u0001Ø)üPµ ®X2°½ØØ\u0001¿5Z\u001f\u009f<ì¹ÕWÁóL\u0010·ªs¤ýw×·LäDñ\u000e\u0016È¹Ý7j\u008f\u000fuE\u000eÐøn7\u0017RT\b÷7E(\u0014¼kd¿yðQU\u009cV-þC|v¯Ë\u009aj\u009eqÜõ¥\u0085¦Ãe}\u001b¸";
                  var19 = ":Ý\u0098ÙL9E R\u0001â*á]½ÊN\r.M¼£x$ªkòõãWÈë\u0000~)í.\u001cì\u0000HÒê¿¨\u0004ÈtÊÉ\u009fZÀ/µÝÂÔ³Ë)\u000f`Ø6c\tâo\u0089nõ\u0001Ø)üPµ ®X2°½ØØ\u0001¿5Z\u001f\u009f<ì¹ÕWÁóL\u0010·ªs¤ýw×·LäDñ\u000e\u0016È¹Ý7j\u008f\u000fuE\u000eÐøn7\u0017RT\b÷7E(\u0014¼kd¿yðQU\u009cV-þC|v¯Ë\u009aj\u009eqÜõ¥\u0085¦Ãe}\u001b¸"
                     .length();
                  var16 = 'P';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20033;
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
            throw new RuntimeException("me/rerere/matrix/_/4B", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29041;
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
            throw new RuntimeException("me/rerere/matrix/_/4B", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         m[var3] = var15;
      }

      return m[var3];
   }

   private static long d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = d(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/4B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
