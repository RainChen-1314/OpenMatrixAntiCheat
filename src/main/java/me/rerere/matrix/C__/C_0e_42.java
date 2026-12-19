package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.Set;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ia;
import me.rerere.matrix._.ja;
import me.rerere.matrix._.mb;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.sa;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;

public final class C_0e_42 {
   @NotNull
   public static final C_0e_42 fd_6_103 = new C_0e_42();
   private static final long a = aq.a(374485924412964322L, 5419088892320072079L, MethodHandles.lookup().lookupClass()).a(50267346468982L);

   @NotNull
   public static final sa m_6_402(@NotNull Location var0, @NotNull Location var1, long var2, byte var4, @NotNull Player var5, @NotNull mk var6) {
      long var7 = (var2 << 8 | (long)var4 << 56 >>> 56) ^ a;
      long var9 = var7 ^ 6041821898443L;
      long var11 = (var7 ^ 129837923369325L) >>> 8;
      int var13 = (int)((var7 ^ 129837923369325L) << 56 >>> 56);
      long var14 = var7 ^ 55167494117009L;
      World var10001 = var0.getWorld();
      Intrinsics.checkNotNull(var10001);
      mb var16 = ia.h(var5, var10001, var0, var1, var6.m_h_R17());
      Material[] var18 = new Material[]{Material.SLIME_BLOCK};
      boolean var17 = var16.h(var18);
      Set var10002 = ja.fd_6x_1418;
      boolean var20 = var16.m_6_R0(new Object[]{var14, var10002});
      boolean var19 = var6.m_h_R8().angle.m_6_3652(var11, (byte)var13, var0);
      var6.m_h_R8().angle.m_6_3654(new Object[]{var9});
      return new sa(var19, var17, var20, var16);
   }
}
