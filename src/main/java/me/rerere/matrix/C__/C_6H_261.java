package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_6H_261 implements C_6X_277 {
   @NotNull
   public static final C_6H_261 fd_6_1010;
   private static final long a;

   static {
      long var0 = aq.a(4245979167742248799L, 8446579603229263982L, MethodHandles.lookup().lookupClass()).a(73688246135915L) ^ 107180862991283L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 8191159657387763110L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      a = var7;
      fd_6_1010 = new C_6H_261();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @NotNull
   public Collection m_6_2112(@NotNull Collection var1, long var2) {
      Iterable var5 = var1;
      boolean var6 = false;
      Iterable var7 = var5;
      int var10000 = sb.m_6_3533();
      var var8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, (int)a));
      boolean var9 = false;
      int var4 = var10000;
      Iterator var10 = var7.iterator();

      label24:
      while (true) {
         Object var15;
         if (var10.hasNext()) {
            var15 = var10.next();
         } else {
            var15 = var8;
            if (var2 > 0L) {
               var16 = (Collection)var15;
               break;
            }
         }

         do {
            Object var11 = var15;
            C_00_1 var12 = (C_00_1)var11;
            if (var4 != 0) {
               return var8;
            }

            ArrayList var14 = var8;
            boolean var13 = false;
            var14.add(new C_4g_222(var12.m_2_R0(new Object[0]), var12.m_6_R0(new Object[0]), var12.m_6_R1(new Object[0])));
            if (var4 == 0) {
               continue label24;
            }

            var15 = var8;
         } while (var2 <= 0L);

         var16 = var8;
         break;
      }

      return var16;
   }
}
