package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_0K_21;
import me.rerere.matrix.C__.C_1K_79;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.util.Vector;

public class ue extends kf {
   public static boolean radius;
   private static final Set fd_8_1707;
   private static boolean fd_7_1708;
   private static boolean fd_9_1709;
   private static final long a = aq.a(-4159950457257120989L, -8798309772312673593L, MethodHandles.lookup().lookupClass()).a(263173622361858L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long l;

   static {
      m_6_3589(true);
      long var5 = a ^ 44035624960101L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[5];
      int var12 = 0;
      String var11 = "\u0016²\u001dÕ\u0002`99$æ\u008cÐ\u001cc Ç\u009c\u0007T\u0094\u0080nn=60\u00adêõ¶\u0007Áò³\u007f\u008a\u009f\u0084y8\u0010+\",q\u0018ì\u0015Ø ¬¬iÒpÃ\u0084 ÂrÐÁ\u009e\u0092¤\u0002Ôvxÿl%\u0006f\u0001¡;ðw«\u009a\u008eYQS\u0089\u0011ªÆÈ";
      int var13 = "\u0016²\u001dÕ\u0002`99$æ\u008cÐ\u001cc Ç\u009c\u0007T\u0094\u0080nn=60\u00adêõ¶\u0007Áò³\u007f\u008a\u009f\u0084y8\u0010+\",q\u0018ì\u0015Ø ¬¬iÒpÃ\u0084 ÂrÐÁ\u009e\u0092¤\u0002Ôvxÿl%\u0006f\u0001¡;ðw«\u009a\u008eYQS\u0089\u0011ªÆÈ"
         .length();
      char var10 = '(';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = b(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     f = var14;
                     g = new String[5];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 1338909831856885406L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     l = var30;
                     fd_8_1707 = Stream.of(Material.values()).filter(var0x -> {
                        long var1x = a ^ 32143729325733L;
                        return !var0x.name().startsWith(b(22271, 7574965472140973865L ^ var1x));
                     }).collect(Collectors.toSet());
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = " \u0017v2¦\u0087«1~q¼æ¶ÿ\u00863³!ñÈXÒÁË¿N\u001f'J\u0001µÙ\u0018¡\u0089¿\u0015È\u007fF´Ù?rÄ¡ËM¯\u008bv\u001d\u0004=\u009aA\u001e";
                  var13 = " \u0017v2¦\u0087«1~q¼æ¶ÿ\u00863³!ñÈXÒÁË¿N\u001f'J\u0001µÙ\u0018¡\u0089¿\u0015È\u007fF´Ù?rÄ¡ËM¯\u008bv\u001d\u0004=\u009aA\u001e"
                     .length();
                  var10 = ' ';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   public void m_2_3586(long var1, @NotNull EntityDamageByEntityEvent var3) {
      long var4 = var1 ^ 7729693182822L;
      long var6 = var1 ^ 137127741528942L;
      long var8 = var1 ^ 136790178160228L;
      long var10 = var1 ^ 4899367257213L;
      long var12 = var1 ^ 112871762131500L;
      if (fd_7_1708) {
         if (var3.getCause() == DamageCause.ENTITY_ATTACK) {
            Player var14 = (Player)var3.getDamager();
            LivingEntity var15 = (LivingEntity)var3.getEntity();
            if (var14.getEyeLocation().getBlock().getType() == Material.AIR) {
               C_0K_21 var16 = new C_0K_21(var14.getEyeLocation().toVector(), var14.getLocation().getDirection());
               sb var17 = jb.h(var15);
               Vector var18 = var17.m_6_3508(var16, var10, 0.0F, 10.0F);
               if (var18 != null) {
                  double var19 = var18.distance(var14.getEyeLocation().toVector());
                  boolean var21 = false;
                  Material var22 = Material.AIR;

                  for (Block var24 : C_1K_79.m_6_723(var4, var14.getLocation(), C_1K_79.m_6_725(var14, var8, this.h()), fd_8_1707, (int)l)) {
                     if (!ja.n(var24.getType()) && !var24.isLiquid()) {
                        sb[] var25 = jb.m_6_2899(var24, var12, fb.radius);
                        if (jb.m_6_R0(new Object[]{var25}) && jb.m_6_R0(new Object[]{var25}) && var24.getType().isSolid()) {
                           Vector var26 = var25[0].m_6_3508(var16, var10, 0.0F, 10.0F);
                           if (var26 != null && var26.distance(var16.m_6_R3(new Object[0])) < var19 - 0.1) {
                              var21 = true;
                              var22 = var24.getType();
                              break;
                           }
                        }
                     }
                  }

                  if (var21 && radius) {
                     String var10001 = b(266, 1899433029262394697L ^ var1);
                     Object[] var10006 = new Object[]{null, var22.name().toLowerCase(), cj.h(var19)};
                     var10006[0] = var6;
                     this.h(var10001, m_0_3588(var10006), 1);
                     var3.setCancelled(true);
                  }
               }
            }
         }
      }
   }

   public ue(mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.damage});
   }

   @Override
   public void z() {
      long var1 = a ^ 75633039369738L;
      fd_7_1708 = this.h().getBoolean(b(27557, 6084096240959748830L ^ var1), true);
   }

   public static void m_6_3589(boolean var0) {
      fd_9_1709 = var0;
   }

   public static boolean m_2_3590() {
      return fd_9_1709;
   }

   public static boolean m_6_3591() {
      boolean var0 = m_2_3590();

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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6966;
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
            throw new RuntimeException("me/rerere/matrix/_/ue", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ue" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
