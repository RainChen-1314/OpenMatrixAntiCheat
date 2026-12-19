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
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public final class C_4H_196 extends kf {
   private static int fd_9_738;
   @NotNull
   public static final C_25_119 fd_7_739;
   private static boolean fd_3_740;
   private long fd_8_741;
   private static final long a = aq.a(4831862240595088689L, -7366286772520837348L, MethodHandles.lookup().lookupClass()).a(71931461389157L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long p;

   static {
      long var16 = a ^ 8051999667315L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[8];
      int var23 = 0;
      String var22 = "\u0083ñ{¤iv\u001a/\u000b:ÅH££bq:TÓÉ\u0088;\u00adê_<\u001dNs4ox\u001e×S¹©\u009f:Ò\u0017L>ÊÐC \u0005uG_v\u008a¹\u008dG_\u008c\u0006øµq½\u008eß?Ê\u0089{Ïxºí:m\nl\u0092Ó\u008bX\u0093'Ä^/ Ë KBþÜ§9Îð)åVÀq¾ÞY«Þ\u0001&\tß\n\u0083\tL\u0002ÛÙ\u0084)\u001c\u0018±ÐÙÙ\u000e\u0095±?\u000bK\u000bÈ\u0016æßV·1\u0001J»qU\u008b\u0010\u0005 \u0089\u001dí¯,=v\u0080ãÏ#\u008d¦÷\u0010=N¡à\u008f\u0080¬>ÔLLÎÊ\u0081\u001d\u0003(?ÜùKý*>O\u0018Ð}Å\u0085\u0088øûhøØuoÌ\u001dBÅ»\u0088$\u0086O¥U´¿\u009e¬Ú[·h";
      int var24 = "\u0083ñ{¤iv\u001a/\u000b:ÅH££bq:TÓÉ\u0088;\u00adê_<\u001dNs4ox\u001e×S¹©\u009f:Ò\u0017L>ÊÐC \u0005uG_v\u008a¹\u008dG_\u008c\u0006øµq½\u008eß?Ê\u0089{Ïxºí:m\nl\u0092Ó\u008bX\u0093'Ä^/ Ë KBþÜ§9Îð)åVÀq¾ÞY«Þ\u0001&\tß\n\u0083\tL\u0002ÛÙ\u0084)\u001c\u0018±ÐÙÙ\u000e\u0095±?\u000bK\u000bÈ\u0016æßV·1\u0001J»qU\u008b\u0010\u0005 \u0089\u001dí¯,=v\u0080ãÏ#\u008d¦÷\u0010=N¡à\u008f\u0080¬>ÔLLÎÊ\u0081\u001d\u0003(?ÜùKý*>O\u0018Ð}Å\u0085\u0088øûhøØuoÌ\u001dBÅ»\u0088$\u0086O¥U´¿\u009e¬Ú[·h"
         .length();
      char var21 = 'X';
      int var28 = -1;

      label56:
      while (true) {
         String var29 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = b(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var40;
                  if ((var28 += var21) >= var24) {
                     f = var25;
                     g = new String[8];
                     n = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[2];
                     int var8 = 0;
                     String var9 = "OEÕyº¶\u0015çÃ¶ì\nØãöÚ";
                     int var10 = "OEÕyº¶\u0015çÃ¶ì\nØãöÚ".length();
                     byte var7 = 0;

                     do {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        var10001 = var8++;
                        long var13 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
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
                        long var10004 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var47 = -1;
                        var11[var10001] = var10004;
                     } while (var7 < var10);

                     l = var11;
                     m = new Integer[2];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -2615777452431449792L;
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
                     long var45 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var38 = -1;
                     p = var45;
                     fd_7_739 = new C_25_119(null);
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var40;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label56;
                  }

                  var22 = "\u0015ãvî\u008c\u0091õ4\u0096^Ø¾^©m¾\u0010ýâ¿P¢\u0091ùÂ,\u0086\u0014U³b\u0010G";
                  var24 = "\u0015ãvî\u008c\u0091õ4\u0096^Ø¾^©m¾\u0010ýâ¿P¢\u0091ùÂ,\u0086\u0014U³b\u0010G".length();
                  var21 = 16;
                  var28 = -1;
            }

            var29 = var22.substring(++var28, var28 + var21);
            var10001 = 0;
         }
      }
   }

   @Override
   public void h(@NotNull InventoryClickEvent var1) {
      long var2 = a ^ 134053637024445L;
      long var4 = var2 ^ 29574061624795L;
      if (fd_9_738 >= 0) {
         if (var1.getClickedInventory() != null) {
            Inventory var10000 = var1.getClickedInventory();
            Intrinsics.checkNotNull(var10000);
            if (var10000.getType() == InventoryType.PLAYER) {
               if (var1.getAction() == InventoryAction.HOTBAR_SWAP) {
                  if (var1.getRawSlot() != d(27040, 2991902623333757177L ^ var2)) {
                     label63: {
                        ItemStack var6 = var1.getCurrentItem();
                        if (var6 != null) {
                           Material var7 = var6.getType();
                           if (var7 != null) {
                              var8 = var7.name();
                              if (var8 != null) {
                                 break label63;
                              }
                           }
                        }

                        var8 = b(1891, 2749616896078896590L ^ var2);
                     }

                     if (StringsKt.contains$default(var8, b(24810, 3754734244706957892L ^ var2), false, 2, null)) {
                        this.fd_8_741 = nb.x();
                     }
                  }

                  if (var1.getRawSlot() == d(18792, 6223500975459242032L ^ var2) && var1.getHotbarButton() >= 0) {
                     label53: {
                        var10000 = var1.getClickedInventory();
                        Intrinsics.checkNotNull(var10000);
                        ItemStack var10 = var10000.getItem(var1.getHotbarButton());
                        if (var10 != null) {
                           Material var11 = var10.getType();
                           if (var11 != null) {
                              var12 = var11.name();
                              if (var12 != null) {
                                 break label53;
                              }
                           }
                        }

                        var12 = b(7189, 6109648954623968956L ^ var2);
                     }

                     if (StringsKt.contains$default(var12, b(6030, 7830284799882972450L ^ var2), false, 2, null)) {
                        this.m_4_1741(new Object[]{var1, var4});
                     }
                  }
               }

               if (var1.getAction() == InventoryAction.PLACE_ALL && var1.getRawSlot() == d(18792, 6223500975459242032L ^ var2) && var1.getCursor() != null
                  )
                {
                  ItemStack var13 = var1.getCursor();
                  Intrinsics.checkNotNull(var13);
                  if (StringsKt.contains$default(var13.getType().name(), b(6030, 7830284799882972450L ^ var2), false, 2, null)) {
                     this.m_4_1741(new Object[]{var1, var4});
                  }
               }

               if (var1.getAction() == InventoryAction.PICKUP_ALL && var1.getCurrentItem() != null) {
                  ItemStack var14 = var1.getCurrentItem();
                  Intrinsics.checkNotNull(var14);
                  if (StringsKt.contains$default(var14.getType().name(), b(6030, 7830284799882972450L ^ var2), false, 2, null)) {
                     this.fd_8_741 = System.currentTimeMillis();
                  }
               }
            }
         }
      }
   }

   public C_4H_196(@NotNull mk var1) {
      super(var1);
      this._/* $VF was: 0 */(new Object[]{jv.margin});
   }

   @Override
   public void z() {
      long var1 = a ^ 123213624614298L;
      fd_3_740 = this.h().getBoolean(b(32114, 4000410876758675710L ^ var1), true);
      fd_9_738 = this.h().getInt(b(8024, 6014451074963649232L ^ var1), 1);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10179;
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
            throw new RuntimeException("me/rerere/matrix/_/4H", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4H" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9265;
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
            throw new RuntimeException("me/rerere/matrix/_/4H", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/4H" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
