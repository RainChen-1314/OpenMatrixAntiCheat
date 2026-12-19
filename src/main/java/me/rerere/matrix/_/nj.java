package me.rerere.matrix._;

import java.util.List;
import me.rerere.matrix.Matrix;
import me.rerere.matrix.misc.compatibility.Mainthread;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketListenerAbstract;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.EntityPositionData;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.entity.type.EntityTypes;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.util.Vector3d;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerPositionAndRotation;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientTeleportConfirm;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerAttachEntity;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerDestroyEntities;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityEffect;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityPositionSync;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMove;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMoveAndRotation;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRotation;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityTeleport;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityVelocity;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerExplosion;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerPositionAndLook;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerRemoveEntityEffect;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSetPassengers;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnEntity;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnLivingEntity;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnPlayer;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes;
import me.rerere.matrix.thirdparty.io.github.retrooper.packetevents.util.SpigotConversionUtil;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class nj extends PacketListenerAbstract {
   public void onPacketSend(@NotNull PacketSendEvent var1) {
      if (var1.getPlayer() != null && var1.getPlayer() instanceof Player) {
         if (!var1.isCancelled()) {
            Object var10000 = var1.getPlayer();
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.bukkit.entity.Player");
            Player var2 = (Player)var10000;
            PacketTypeCommon var3 = var1.getPacketType();
            mk var63 = Matrix.damage.h().m_h_R5().h(var2.getUniqueId());
            if (var63 != null) {
               mk var4 = var63;
               PacketWrapper var5 = u.h(var1);
               if (var5 instanceof WrapperPlayServerEntityVelocity && ((WrapperPlayServerEntityVelocity)var5).getEntityId() == var2.getEntityId()) {
                  Vector3d var20 = ((WrapperPlayServerEntityVelocity)var5).getVelocity();
                  this.x(var4, var20.x, var20.y, var20.z, var1);
               } else if (var5 instanceof WrapperPlayServerExplosion) {
                  Vector3d var6 = ((WrapperPlayServerExplosion)var5).getKnockback();
                  if (var6 != null) {
                     this.h(var4, var6.x, var6.y, var6.z, var1);
                  }
               } else if (var5 instanceof WrapperPlayServerPlayerPositionAndLook) {
                  Location var19 = new Location(
                     var2.getWorld(),
                     ((WrapperPlayServerPlayerPositionAndLook)var5).getX(),
                     ((WrapperPlayServerPlayerPositionAndLook)var5).getY(),
                     ((WrapperPlayServerPlayerPositionAndLook)var5).getZ()
                  );
                  if (w.opacity.z(w.pitch)) {
                     var4.m_h_R4().x(var19);
                  } else {
                     var4.m_h_R4().h(var19, ((WrapperPlayServerPlayerPositionAndLook)var5).getTeleportId());
                  }
               }

               PacketTypeCommon var21 = var3;
               if (var21 == Server.SPAWN_ENTITY) {
                  WrapperPlayServerSpawnEntity var7 = new WrapperPlayServerSpawnEntity(var1);
                  var4.m_h_R16()
                     .h(new dg(var7.getEntityId(), var7.getEntityType(), var4, new Vector(var7.getPosition().x, var7.getPosition().y, var7.getPosition().z)));
               } else if (var21 == Server.SPAWN_PLAYER) {
                  WrapperPlayServerSpawnPlayer var23 = new WrapperPlayServerSpawnPlayer(var1);
                  var4.m_h_R16()
                     .h(new dg(var23.getEntityId(), EntityTypes.PLAYER, var4, new Vector(var23.getPosition().x, var23.getPosition().y, var23.getPosition().z)));
               } else if (var21 == Server.SPAWN_LIVING_ENTITY) {
                  WrapperPlayServerSpawnLivingEntity var24 = new WrapperPlayServerSpawnLivingEntity(var1);
                  var4.m_h_R16()
                     .h(
                        new dg(
                           var24.getEntityId(), var24.getEntityType(), var4, new Vector(var24.getPosition().x, var24.getPosition().y, var24.getPosition().z)
                        )
                     );
               } else if (var21 == Server.DESTROY_ENTITIES) {
                  WrapperPlayServerDestroyEntities var25 = new WrapperPlayServerDestroyEntities(var1);
                  int[] var8 = var25.getEntityIds();
                  boolean var9 = false;
                  int var10 = 0;

                  for (int var11 = var8.length; var10 < var11; var10++) {
                     int var12 = var8[var10];
                     int var13 = var12;
                     boolean var14 = false;
                     this.h(var4, var13, new int[0]);
                  }

                  var4.m_h_R16().h(var25.getEntityIds());
               } else if (var21 == Server.UPDATE_ATTRIBUTES) {
                  WrapperPlayServerUpdateAttributes var26 = new WrapperPlayServerUpdateAttributes(var1);
                  dg var38 = var4.m_h_R16().h(var26.getEntityId());
                  if (var38 != null) {
                     var38.h(var26);
                  }
               } else if (var21 == Server.ENTITY_METADATA) {
                  WrapperPlayServerEntityMetadata var27 = new WrapperPlayServerEntityMetadata(var1);
                  dg var39 = var4.m_h_R16().h(var27.getEntityId());
                  if (var39 != null) {
                     var39.h(var27);
                  }
               } else if (var21 == Server.ENTITY_TELEPORT) {
                  WrapperPlayServerEntityTeleport var28 = new WrapperPlayServerEntityTeleport(var1);
                  double var40 = var28.getPosition().x;
                  double var49 = var28.getPosition().y;
                  double var54 = var28.getPosition().z;
                  dg var59 = var4.m_h_R16().h(var28.getEntityId());
                  if (var59 != null) {
                     boolean var17 = false;
                     this.h(var4, var59, var40, var49, var54, false);
                  }
               } else if (var21 == Server.ENTITY_POSITION_SYNC) {
                  WrapperPlayServerEntityPositionSync var29 = new WrapperPlayServerEntityPositionSync(var1);
                  EntityPositionData var41 = var29.getValues();
                  dg var47 = var4.m_h_R16().h(var29.getId());
                  double var50 = var41.getPosition().x;
                  double var55 = var41.getPosition().y;
                  double var60 = var41.getPosition().z;
                  if (var47 != null) {
                     boolean var18 = false;
                     this.h(var4, var47, var50, var55, var60, false);
                  }
               } else if (var21 == Server.SET_PASSENGERS) {
                  WrapperPlayServerSetPassengers var30 = new WrapperPlayServerSetPassengers(var1);
                  this.h(var4, var30.getEntityId(), var30.getPassengers());
               } else if (var21 == Server.ATTACH_ENTITY) {
                  WrapperPlayServerAttachEntity var31 = new WrapperPlayServerAttachEntity(var1);
                  if (w.opacity.h().compareTo(w.token) <= 0 && !var31.isLeash()) {
                     dg var42 = var4.m_h_R16().h(var31.getAttachedId());
                     dg var48 = var4.m_h_R16().h(var31.getHoldingId());
                     if (var42 != null) {
                        dg var53 = var42;
                        boolean var56 = false;
                        var53.h(var48 != null ? var48.m_h_R0() : null);
                     }
                  }
               } else if (var21 == Server.ENTITY_RELATIVE_MOVE) {
                  WrapperPlayServerEntityRelativeMove var32 = new WrapperPlayServerEntityRelativeMove(var1);
                  double var43 = var32.getDeltaX();
                  double var51 = var32.getDeltaY();
                  double var57 = var32.getDeltaZ();
                  dg var61 = var4.m_h_R16().h(var32.getEntityId());
                  if (var61 != null) {
                     this.h(var4, var61, var43, var51, var57, true);
                  }
               } else if (var21 == Server.ENTITY_RELATIVE_MOVE_AND_ROTATION) {
                  WrapperPlayServerEntityRelativeMoveAndRotation var33 = new WrapperPlayServerEntityRelativeMoveAndRotation(var1);
                  double var44 = var33.getDeltaX();
                  double var52 = var33.getDeltaY();
                  double var58 = var33.getDeltaZ();
                  dg var62 = var4.m_h_R16().h(var33.getEntityId());
                  if (var62 != null) {
                     this.h(var4, var62, var44, var52, var58, true);
                  }
               } else if (var21 == Server.ENTITY_ROTATION) {
                  WrapperPlayServerEntityRotation var34 = new WrapperPlayServerEntityRotation(var1);
                  dg var45 = var4.m_h_R16().h(var34.getEntityId());
                  if (var45 != null) {
                     this.h(var4, var45, 0.0, 0.0, 0.0, true);
                  }
               } else if (var21 == Server.ENTITY_EFFECT) {
                  WrapperPlayServerEntityEffect var35 = new WrapperPlayServerEntityEffect(var1);
                  if (var35.getEntityId() == var4.z().getEntityId()) {
                     var4.m_h_R0().h(() -> {
                        Mainthread.executeOnEventLoop(var2, () -> var4.m_h_R6().put(var35.getPotionType(), var35.getEffectAmplifier()));
                        return Unit.INSTANCE;
                     }, () -> Unit.INSTANCE);
                  }
               } else if (var21 == Server.REMOVE_ENTITY_EFFECT) {
                  WrapperPlayServerRemoveEntityEffect var36 = new WrapperPlayServerRemoveEntityEffect(var1);
                  if (var36.getEntityId() == var4.z().getEntityId()) {
                     var4.m_h_R0().h(() -> {
                        Mainthread.executeOnEventLoop(var2, () -> var4.m_h_R6().remove(var36.getPotionType()));
                        return Unit.INSTANCE;
                     }, () -> Unit.INSTANCE);
                  }
               }

               for (kf var37 : var4.m_h_R5().h()) {
                  if (var37 != null && var37.m_h_R1().m_h_R1() && !var4.h(var37.m_h_R1()) && var37.m_h_R1().h(var2.getWorld())) {
                     boolean var46 = var37.h(var3, var1, var5);
                     if (var46) {
                        var1.setCancelled(true);
                     }
                  }
               }
            }
         }
      }
   }

   public void onPacketReceive(@NotNull PacketReceiveEvent var1) {
      if (var1.getPlayer() != null && var1.getPlayer() instanceof Player) {
         if (!var1.isCancelled()) {
            Object var10000 = var1.getPlayer();
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type org.bukkit.entity.Player");
            Player var2 = (Player)var10000;
            PacketTypeCommon var3 = var1.getPacketType();
            mk var23 = Matrix.damage.h().m_h_R5().h(var2.getUniqueId());
            if (var23 != null) {
               mk var4 = var23;
               if (!var4.m_h_R12()) {
                  PacketWrapper var5 = u.h(var1);
                  if (la.t(var3)) {
                     if (!(var5 instanceof WrapperPlayClientPlayerPositionAndRotation)) {
                        String var19 = "Failed requirement.";
                        throw new IllegalArgumentException(var19.toString());
                     }

                     boolean var6 = var4.m_h_R14().h(var1);
                     if (var6 || var1.isCancelled()) {
                        return;
                     }

                     Double var7;
                     Double var8;
                     Double var9;
                     Float var10;
                     Float var11;
                     boolean var12;
                     var4.m_h_R15().h((WrapperPlayClientPlayerPositionAndRotation)var5);
                     Location var24 = var4.m_h_R4().m_h_R0();
                     var7 = var24 != null ? var24.getX() : null;
                     Location var25 = var4.m_h_R4().m_h_R0();
                     var8 = var25 != null ? var25.getY() : null;
                     Location var26 = var4.m_h_R4().m_h_R0();
                     var9 = var26 != null ? var26.getZ() : null;
                     Location var27 = var4.m_h_R4().m_h_R0();
                     var10 = var27 != null ? var27.getYaw() : null;
                     Location var28 = var4.m_h_R4().m_h_R0();
                     var11 = var28 != null ? var28.getPitch() : null;
                     var12 = false;
                     label184:
                     if (((WrapperPlayClientPlayerPositionAndRotation)var5).hasPositionChanged()) {
                        double var29 = ((WrapperPlayClientPlayerPositionAndRotation)var5).getPosition().x;
                        Location var10001 = var4.m_h_R4().m_h_R0();
                        if (Intrinsics.areEqual(var29, var10001 != null ? var10001.getX() : null)) {
                           double var30 = ((WrapperPlayClientPlayerPositionAndRotation)var5).getPosition().y;
                           var10001 = var4.m_h_R4().m_h_R0();
                           if (Intrinsics.areEqual(var30, var10001 != null ? var10001.getY() : null)) {
                              double var31 = ((WrapperPlayClientPlayerPositionAndRotation)var5).getPosition().z;
                              var10001 = var4.m_h_R4().m_h_R0();
                              if (Intrinsics.areEqual(var31, var10001 != null ? var10001.getZ() : null)) {
                                 break label184;
                              }
                           }
                        }

                        var12 = true;
                     }

                     label173:
                     if (((WrapperPlayClientPlayerPositionAndRotation)var5).hasRotationChanged()) {
                        float var32 = ((WrapperPlayClientPlayerPositionAndRotation)var5).getYaw();
                        Location var38 = var4.m_h_R4().m_h_R0();
                        if (Intrinsics.areEqual(var32, var38 != null ? var38.getYaw() : null)) {
                           float var33 = ((WrapperPlayClientPlayerPositionAndRotation)var5).getPitch();
                           var38 = var4.m_h_R4().m_h_R0();
                           if (Intrinsics.areEqual(var33, var38 != null ? var38.getPitch() : null)) {
                              break label173;
                           }
                        }

                        var12 = true;
                     }

                     if (((WrapperPlayClientPlayerPositionAndRotation)var5).isOnGround() != var4.m_h_R4().m_h_R1()) {
                        var12 = true;
                     }

                     if (var7 != null && var8 != null && var9 != null && var10 != null && var11 != null && var12) {
                        List var13 = var4.m_h_R2().m_h_R1();
                        Mainthread.executeOnEventLoop(var2, () -> var4.m_h_R2().h(var13));
                     }

                     if (var3 == Client.PLAYER_POSITION || var3 == Client.PLAYER_POSITION_AND_ROTATION) {
                        var4.m_h_R10()
                           .h(
                              new qi(
                                 ((WrapperPlayClientPlayerPositionAndRotation)var5).getPosition().getX(),
                                 ((WrapperPlayClientPlayerPositionAndRotation)var5).getPosition().getY(),
                                 ((WrapperPlayClientPlayerPositionAndRotation)var5).getPosition().getZ()
                              ),
                              ((WrapperPlayClientPlayerPositionAndRotation)var5).isOnGround()
                           );
                     }
                  }

                  if (la.h(var1)) {
                     Intrinsics.checkNotNull(var5);
                     int var14 = la.h(var5);

                     for (kf var20 : var4.m_h_R5().h()) {
                        if (var20 != null && var20.m_h_R1().m_h_R1() && !var4.h(var20.m_h_R1()) && var20.m_h_R1().h(var2.getWorld())) {
                           var20.h(var14);
                        }
                     }

                     pb.h(var4.m_h_R11(), () -> {
                        Mainthread.executeOnEventLoop(var2, () -> {
                           try {
                              Entity var3x = SpigotConversionUtil.getEntityById(var2.getWorld(), var14);
                              if (var3x != null) {
                                 for (kf var5x : var4.m_h_R5().h()) {
                                    if (var5x != null && var5x.m_h_R1().m_h_R1() && !var4.h(var5x.m_h_R1()) && var5x.m_h_R1().h(var2.getWorld())) {
                                       var5x.h(var3x, CollectionsKt.emptyList());
                                    }
                                 }
                              }
                           } catch (Exception var6x) {
                           }
                        });
                        return Unit.INSTANCE;
                     }, null, 2, null);
                  }

                  if (var3 == Client.TELEPORT_CONFIRM) {
                     WrapperPlayClientTeleportConfirm var15 = (WrapperPlayClientTeleportConfirm)var5;
                     ig var34 = var4.m_h_R4();
                     Intrinsics.checkNotNull(var15);
                     var34.h(var15.getTeleportId());
                  }

                  if (var3 == Client.PLAYER_BLOCK_PLACEMENT) {
                     var4.m_h_R14().h(true);
                  }

                  for (kf var18 : var4.m_h_R5().h()) {
                     if (var18 != null && var18.m_h_R1().m_h_R1() && !var4.h(var18.m_h_R1()) && var18.m_h_R1().h(var2.getWorld())) {
                        boolean var21 = var18.h(var3, var1, var5);
                        if (var21) {
                           var1.setCancelled(true);
                        }

                        if (!var21 && la.h(var3)) {
                           WrapperPlayClientPlayerPositionAndRotation var22 = (WrapperPlayClientPlayerPositionAndRotation)var5;
                           Intrinsics.checkNotNull(var22);
                           var18.h(var3, var22.getYaw(), var22.getPitch());
                        }
                     }
                  }

                  if (WrapperPlayClientPlayerFlying.isFlying(var3) || var3 == Client.VEHICLE_MOVE) {
                     ig var35 = var4.m_h_R4();
                     Intrinsics.checkNotNull(var5);
                     var35.h(var1, var2, var5);
                  }

                  if (WrapperPlayClientPlayerFlying.isFlying(var3)) {
                     var4.m_h_R16().m_h_R1();
                     var4.m_h_R2().m_h_R0();
                  }

                  var4.z(System.currentTimeMillis());
               }
            }
         }
      }
   }
}
