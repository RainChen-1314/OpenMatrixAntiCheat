package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityType;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityTypes;
import me.rerere.matrix.thirdparty.kotlin.collections.SetsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_2E_128 {
   @NotNull
   private static final Set fd_2_419;
   @NotNull
   private static final Set fd_6_420;
   @NotNull
   private static final Set fd_0_421;

   static {
      long var7 = aq.a(-8720912333227677964L, 2027525333879540930L, MethodHandles.lookup().lookupClass()).a(265637615172511L) ^ 90488223726990L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2499914687345689796L;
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
      long var10 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var10;
      fd_2_419 = SetsKt.setOf(EntityTypes.END_CRYSTAL);
      fd_0_421 = SetsKt.setOf(EntityTypes.ARMOR_STAND);
      EntityType[] var9 = new EntityType[(int)var0];
      var9[0] = EntityTypes.PLAYER;
      var9[1] = EntityTypes.ZOMBIE;
      var9[2] = EntityTypes.VILLAGER;
      var9[3] = EntityTypes.SKELETON;
      var9[4] = EntityTypes.HOGLIN;
      var9[5] = EntityTypes.ENDERMAN;
      fd_6_420 = SetsKt.setOf(var9);
   }
}
