package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.C__.C_0I_19;
import me.rerere.matrix.C__.C_12_67;
import me.rerere.matrix.C__.C_1J_78;
import me.rerere.matrix.C__.C_2K_134;
import me.rerere.matrix.C__.C_6U_274;
import me.rerere.matrix.api.events.PlayerViolationEvent;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.ConfigurationSection;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public abstract class kf implements C_12_67, C_2K_134 {
   private final mk fd_0_1460;
   private long fd_6_1461;
   private jv fd_5_1462;
   private final Set fd_4_1463 = new HashSet();
   private static final int fd_1_1464;
   private int fd_2_1465;
   private static final long b = aq.a(-8541083127549633983L, 8368628560367343832L, MethodHandles.lookup().lookupClass()).a(228928772276237L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long o;

   public boolean m_6_R0(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof kf;
   }

   public boolean h(@NotNull String var1, @NotNull String var2, @NotNull Map var3, int var4) {
      long var5 = b ^ 81965818396090L;
      long var7 = var5 ^ 11940919846576L;
      long var9 = var5 ^ 127820302358125L;
      long var11 = var5 ^ 52164033351551L;
      if (var4 < 0) {
         return false;
      }

      this.fd_2_1465++;
      if (nb.x() - this.fd_6_1461 > o) {
         this.fd_2_1465 = c(13862, 6356093186954536508L ^ var5);
         this.fd_6_1461 = nb.x();
      }

      if (this.fd_2_1465 > c(26755, 6364572337758402714L ^ var5)) {
         return true;
      }

      if (this.m_h_R0() == null) {
         return false;
      }

      if (hi.fd_6f_1384 != null && hi.fd_6f_1384.contains(var1)) {
         return false;
      }

      if (hi.fd_6y_1373.containsKey(var1)) {
         var4 = (Integer)hi.fd_6y_1373.get(var1);
      }

      if (this.fd_0_1460.h(this.fd_5_1462)) {
         return false;
      }

      if (hi.fd_6l_1393 && va.h() <= hi.fd_6C_1383) {
         if (this.fd_5_1462 == jv.chunkSize
            || this.fd_5_1462 == jv.capacity
            || this.fd_5_1462 == jv.damage
            || this.fd_5_1462 == jv.length
            || this.fd_5_1462 == jv.count) {
            var4 /= 2;
         }

         jn.h(m_6_R2(new Object[]{var9, this.fd_5_1462.m_h_R2(), this.m_h_R0().m_x_R0()}));
      }

      uk var13 = Matrix.m_x_R0().m_h_R5();
      uj var14 = this.fd_0_1460.m_h_R13();
      py var15 = this.fd_0_1460.m_h_R5();
      Objects.requireNonNull(var14, a(25055, 5512439187301309248L ^ var5));
      Objects.requireNonNull(var15, a(13122, 4475796270834665947L ^ var5));
      PlayerViolationEvent var16 = new PlayerViolationEvent(this.m_h_R0().z(), var1, this.m_h_R1().m_h_R0(), var2, var3, var4);
      Bukkit.getPluginManager().callEvent(var16);
      boolean var17 = var16.isCancelled();
      if (var17) {
         return false;
      }

      var4 = var16.getViolations();

      for (kf var19 : var15.h()) {
         if (var19 != this && var19 != null) {
            Object[] var10007 = new Object[]{null, null, var1, var2, var4};
            var10007[1] = var7;
            var10007[0] = this;
            var19.m_2_R0(var10007);
         }
      }

      Player var21 = this.m_h_R0().z();
      this.fd_0_1460.m_6_R3(new Object[0]).h(new C_0I_19(m_2_R1(new Object[]{this.fd_5_1462.m_h_R2(), var2, var11}), var3));
      C_6U_274 var22 = new C_6U_274(var21, this.fd_5_1462, var4, var1, var2, var3, this.fd_0_1460, var13, var14);
      FoliaSupport.INSTANCE.runSyncForPlayer(var21, () -> {
         var22.run();
         return Unit.INSTANCE;
      });
      return true;
   }

   public mk m_h_R0() {
      return this.fd_0_1460;
   }

   public jv m_h_R1() {
      return this.fd_5_1462;
   }

   public void m_2_R0(Object[] var1) {
      kf var6 = (kf)var1[0];
      long var4 = (Long)var1[1];
      String var3 = (String)var1[2];
      String var2 = (String)var1[3];
      int var7 = (Integer)var1[4];
   }

   @Override
   public int hashCode() {
      long var1 = b ^ 90563771454192L;
      int var3 = c(27914, 1461573654871347806L ^ var1);
      int var4 = 1;
      var4 = var4 * c(15390, 7666212554145678156L ^ var1) + this.fd_2_1465;
      long var5 = this.fd_6_1461;
      var4 = var4 * c(15390, 7666212554145678156L ^ var1) + (int)(var5 >>> c(13991, 3924945487137950194L ^ var1) ^ var5);
      mk var7 = this.m_h_R0();
      var4 = var4 * c(15390, 7666212554145678156L ^ var1) + (var7 == null ? c(6830, 4726417454870259193L ^ var1) : var7.hashCode());
      jv var8 = this.m_h_R1();
      var4 = var4 * c(15390, 7666212554145678156L ^ var1) + (var8 == null ? c(15582, 5269830004515095439L ^ var1) : var8.hashCode());
      Set var9 = this.fd_4_1463;
      return var4 * c(15390, 7666212554145678156L ^ var1) + (var9 == null ? c(15582, 5269830004515095439L ^ var1) : var9.hashCode());
   }

   public void m_6_R1(Object[] var1) {
      C_1J_78 var2 = (C_1J_78)var1[0];
      this.fd_4_1463.add(var2);
   }

   public void m_6_2988() {
      this.fd_4_1463.forEach(C_1J_78::m_6_R0);
   }

   @NotNull
   public final ConfigurationSection m_h_R2() {
      return Objects.requireNonNull(this.m_h_R1().m_6_R2(new Object[0])).m_2_R0(new Object[0]);
   }

   @NotNull
   public Player m_h_R3() {
      return this.fd_0_1460.z();
   }

   public final int m_h_R4() {
      return this.m_h_R0().m_h_R13().h(this.m_h_R1());
   }

   public kf(mk var1, jv var2) {
      this.fd_0_1460 = var1;
      this.fd_5_1462 = var2;
   }

   /** @deprecated */
   public boolean h(@NotNull String var1, @NotNull String var2, int var3) {
      return this.h(var1, var2, wm.h(), var3);
   }

   /** @deprecated */
   public void z() {
   }

   /** @deprecated */
   public kf(mk var1) {
      this.fd_0_1460 = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      }

      if (!(var1 instanceof kf)) {
         return false;
      }

      kf var2 = (kf)var1;
      if (!var2.m_6_R0(new Object[]{this})) {
         return false;
      }

      if (this.fd_2_1465 != var2.fd_2_1465) {
         return false;
      }

      if (this.fd_6_1461 != var2.fd_6_1461) {
         return false;
      }

      mk var3 = this.m_h_R0();
      mk var4 = var2.m_h_R0();
      if (var3 == null ? var4 == null : var3.equals(var4)) {
         jv var5 = this.m_h_R1();
         jv var6 = var2.m_h_R1();
         if (var5 == null ? var6 == null : var5.equals(var6)) {
            Set var7 = this.fd_4_1463;
            Set var8 = var2.fd_4_1463;
            return var7 == null ? var8 == null : var7.equals(var8);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void m_0_2989(Object[] var1) {
      jv var2 = (jv)var1[0];
      this.fd_5_1462 = var2;
   }

   static {
      long var16 = b ^ 74399708663475L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[6];
      int var23 = 0;
      String var22 = "?\u0004Sàv\u007fuE_\u0017en1ýÔ\u009dÅz\u000e\fDË#ç¸3e\u009dÌ\u0019\tñó@Jr\u0084l#Ñ\u0018wÊ\u0013\u001fY\u0093\u001c\u009cÉ\u008f\u0080áhã\u0090\u008bÐIÒ{Ð\u008f@;(ß\u008e´2oMîþ_ø±ë\u0013\u001fï©F\u00164]OJÙ\u0097ká¯\u0095-\u008b}ßd\u0096\u000b\u0080\u008bµÝ\n(Öø\u0001\u001fn¶\u0012Ý«Vs>½\u0099ý_\u0002äÇWA@\u0093ÐãSôGÔyv«½É\u0018\u0092,W^\u000b";
      int var24 = "?\u0004Sàv\u007fuE_\u0017en1ýÔ\u009dÅz\u000e\fDË#ç¸3e\u009dÌ\u0019\tñó@Jr\u0084l#Ñ\u0018wÊ\u0013\u001fY\u0093\u001c\u009cÉ\u008f\u0080áhã\u0090\u008bÐIÒ{Ð\u008f@;(ß\u008e´2oMîþ_ø±ë\u0013\u001fï©F\u00164]OJÙ\u0097ká¯\u0095-\u008b}ßd\u0096\u000b\u0080\u008bµÝ\n(Öø\u0001\u001fn¶\u0012Ý«Vs>½\u0099ý_\u0002äÇWA@\u0093ÐãSôGÔyv«½É\u0018\u0092,W^\u000b"
         .length();
      char var21 = '(';
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     c = var25;
                     d = new String[6];
                     k = new HashMap(13);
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
                     String var9 = ">æjè\u0018\u0016\u0095w\u0012ÿ\u001d7\u0015\u0012®\u0098\u0007ÀoÜÿ\u0004\u000bÌK3·½\u008eO<Ë\u000fb\bV°\u0007ð¶½\u0017NþÈßÿã";
                     int var10 = ">æjè\u0018\u0016\u0095w\u0012ÿ\u001d7\u0015\u0012®\u0098\u0007ÀoÜÿ\u0004\u000bÌK3·½\u008eO<Ë\u000fb\bV°\u0007ð¶½\u0017NþÈßÿã"
                        .length();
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
                                    i = var11;
                                    j = new Integer[8];
                                    fd_1_1464 = c(23932, var16 ^ 1586631293585866345L);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = -4093427350405368237L;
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
                                    o = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "³õ\u009bPÀ-®^\u0015mÔ(¢\u0016\u000eÁ";
                                 var10 = "³õ\u009bPÀ-®^\u0015mÔ(¢\u0016\u000eÁ".length();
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

                  var22 = "ÞÌ\u0097o\u0010\u0010:¸\u0090\u001a\t³E(ùµß;Â±bÈ\\\u0013QÎX\u008eâ\r\u001bJ\u0010K\u001d%¡Êb¡Âü½á\u00ad\u0097Ù\u001a~";
                  var24 = "ÞÌ\u0097o\u0010\u0010:¸\u0090\u001a\t³E(ùµß;Â±bÈ\\\u0013QÎX\u008eâ\r\u001bJ\u0010K\u001d%¡Êb¡Âü½á\u00ad\u0097Ù\u001a~".length();
                  var21 = ' ';
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
            var10001 = 0;
         }
      }
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23178;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/kf", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/kf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12297;
      if (j[var3] == null) {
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
         long var5 = i[var3];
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
         Object[] var9 = (Object[])k.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/kf", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         j[var3] = var15;
      }

      return j[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/kf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
