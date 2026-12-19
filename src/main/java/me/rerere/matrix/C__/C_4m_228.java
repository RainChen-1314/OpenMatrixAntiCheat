package me.rerere.matrix.C__;

import java.util.Set;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityType;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityTypes;
import me.rerere.matrix.thirdparty.kotlin.collections.SetsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_4m_228 {
   @NotNull
   private static final Set fd_6_887;
   private static String fd_2_888;

   static {
      EntityType[] var0 = new EntityType[]{EntityTypes.END_CRYSTAL, EntityTypes.ITEM_FRAME, null, null};
      m_6_1924(null);
      var0[2] = EntityTypes.PAINTING;
      var0[3] = EntityTypes.ENDER_DRAGON;
      fd_6_887 = SetsKt.setOf(var0);
   }

   public static void m_6_1924(String var0) {
      fd_2_888 = var0;
   }

   public static String m_6_1925() {
      return fd_2_888;
   }
}
