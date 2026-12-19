package me.rerere.matrix.misc.compatibility;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.qc;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.kotlin.Result;
import me.rerere.matrix.thirdparty.kotlin.ResultKt;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.jvm.JvmOverloads;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public final class FoliaSupport {
   @NotNull
   private static final Lazy isLocationOwnedByCurrentRegionFn$delegate = LazyKt.lazy(() -> {
      Class var10000 = Class.forName("org.bukkit.Bukkit");
      Class[] var0 = new Class[]{Location.class};
      return qc.h(var10000.getDeclaredMethod("isOwnedByCurrentRegion", var0));
   });
   @NotNull
   private static final Lazy entityGetSchedulerFn$delegate = LazyKt.lazy(
      () -> qc.h(Class.forName("org.bukkit.entity.Entity").getDeclaredMethod("getScheduler"))
   );
   @NotNull
   public static final FoliaSupport INSTANCE = new FoliaSupport();
   @NotNull
   private static final Lazy isUsingFolia$delegate = LazyKt.lazy(() -> {
      FoliaSupport var0 = INSTANCE;

      Object var1;
      try {
         boolean var2 = false;
         var1 = Result.constructor_impl/* $VF was: constructor-impl */(Class.forName("io.papermc.paper.threadedregions.RegionizedServer"));
      } catch (Throwable var3) {
         var1 = Result.constructor_impl/* $VF was: constructor-impl */(ResultKt.createFailure(var3));
      }

      return Result.isSuccess_impl/* $VF was: isSuccess-impl */(var1);
   });
   @NotNull
   private static final Lazy getGlobalRegionSchedulerFn$delegate = LazyKt.lazy(
      () -> qc.h(Class.forName("org.bukkit.Bukkit").getDeclaredMethod("getGlobalRegionScheduler"))
   );
   @NotNull
   private static final Lazy teleportAsyncFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = Class.forName("org.bukkit.entity.Entity").getDeclaredMethods();
      boolean var1 = false;
      int var2 = 0;

      for (int var3 = var0.length; var2 < var3; var2++) {
         Method var4 = var0[var2];
         Method var5 = var4;
         boolean var6 = false;
         if (Intrinsics.areEqual(var5.getName(), "teleportAsync") && var5.getParameterCount() == 1) {
            return qc.h(var4);
         }
      }

      throw new NoSuchElementException("Array contains no element matching the predicate.");
   });
   @NotNull
   private static final Lazy asyncGetSchedulerFn$delegate = LazyKt.lazy(() -> qc.h(Class.forName("org.bukkit.Bukkit").getDeclaredMethod("getAsyncScheduler")));

   @NotNull
   public final CompletableFuture teleportAsync(@NotNull Entity var1, @NotNull Location var2) {
      return (CompletableFuture)this.getTeleportAsyncFn().invoke((Entity)var1, (Location)var2);
   }

   @Nullable
   public static final Entity getNearbyEntityById(@NotNull Player var0, int var1) {
      Iterable var2 = var0.getWorld().getNearbyEntities(var0.getLocation(), 8.0, 8.0, 8.0);
      boolean var3 = false;
      Iterator var4 = var2.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object var5 = var4.next();
            Entity var6 = (Entity)var5;
            boolean var7 = false;
            if (var6.getEntityId() != var1) {
               continue;
            }

            var10000 = var5;
            break;
         }

         var10000 = null;
         break;
      }

      return (Entity)var10000;
   }

   public static final boolean isLocationOwnedByCurrentRegion(@NotNull Location var0) {
      return !INSTANCE.isUsingFolia() ? true : (boolean)INSTANCE.isLocationOwnedByCurrentRegionFn().invoke((Location)var0);
   }

   @NotNull
   public final Set newHashSet() {
      return this.isUsingFolia() ? Sets.newConcurrentHashSet() : Sets.newHashSet();
   }

   public final void runDelayedGlobal(@NotNull Function0 var1, long var2) {
      if (!this.isUsingFolia()) {
         Bukkit.getScheduler().runTaskLater((Plugin)Matrix.damage.h(), () -> var1.invoke(), var2);
      } else {
         Object var4 = this.m_getGlobalRegionScheduler_HW2oBaQ_3898();
         ScheduledTaskProxy.m_box_impl_3918(GlobalRegionSchedulerProxy.m_runDelayed_KHBjrWE_3912(var4, var1, var2));
      }
   }

   @JvmOverloads
   public final void runSyncForPlayer(@NotNull Player var1, @NotNull Function0 var2) {
      runSyncForPlayer$default(this, var1, var2, null, 4, null);
   }

   @NotNull
   public final Cancelable runAtFixedRateSyncForPlayer(@NotNull Player var1, @NotNull Function0 var2, @NotNull Function0 var3, long var4, long var6) {
      if (!this.isUsingFolia()) {
         FoliaSupport$runAtFixedRateSyncForPlayer$bukkitTask$1 var9 = new FoliaSupport$runAtFixedRateSyncForPlayer$bukkitTask$1(var1, var2, var3);
         var9.runTaskTimer((Plugin)Matrix.damage.h(), var4, var6);
         return new FoliaSupport$runAtFixedRateSyncForPlayer$2(var9);
      } else {
         Object var8 = this.m_getEntityScheduler_p2xsZPI_3897(var1);
         return ScheduledTaskProxy.m_box_impl_3918(
            EntitySchedulerProxy.m_runAtFixedRate_Lx6yiw8_3889(var8, new FoliaSupport$runAtFixedRateSyncForPlayer$3(var2), var3, var4, var6)
         );
      }
   }

   public final void runTaskTimerAsync(@NotNull Function0 var1, long var2, long var4) {
      if (!this.isUsingFolia()) {
         Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)Matrix.damage.h(), () -> var1.invoke(), var2, var4);
      } else {
         Object var6 = this.m_getAsyncScheduler_JgFyeNQ_3899();
         ScheduledTaskProxy.m_box_impl_3918(AsyncSchedulerProxy.m_runAtFixedRate_GX01Rpk_3884(var6, new FoliaSupport$runTaskTimerAsync$2(var1), var2, var4));
      }
   }

   public final void runDelayedSyncForPlayer(@NotNull Player var1, @NotNull Function0 var2, long var3) {
      if (!this.isUsingFolia()) {
         FoliaSupport$runDelayedSyncForPlayer$bukkitTask$1 var5 = new FoliaSupport$runDelayedSyncForPlayer$bukkitTask$1(var1, var2);
         var5.runTaskLater((Plugin)Matrix.damage.h(), var3);
      } else {
         Object var6 = this.m_getEntityScheduler_p2xsZPI_3897(var1);
         ScheduledTaskProxy.m_box_impl_3918(EntitySchedulerProxy.m_runDelayed_GX01Rpk_3893(var6, () -> {
            var2.invoke();
            return Unit.INSTANCE;
         }, () -> Unit.INSTANCE, var3));
      }
   }

   public final void runAtGlobalScheduler(@NotNull Function0 var1) {
      if (!this.isUsingFolia()) {
         Bukkit.getScheduler().runTask((Plugin)Matrix.damage.h(), () -> var1.invoke());
      } else {
         Object var2 = this.m_getGlobalRegionScheduler_HW2oBaQ_3898();
         ScheduledTaskProxy.m_box_impl_3918(GlobalRegionSchedulerProxy.m_run_Q6brJwE_3908(var2, var1));
      }
   }

   public final void runTaskAsync(@NotNull Function0 var1) {
      if (!this.isUsingFolia()) {
         Bukkit.getScheduler().runTaskAsynchronously((Plugin)Matrix.damage.h(), () -> var1.invoke());
      } else {
         Object var2 = this.m_getAsyncScheduler_JgFyeNQ_3899();
         ScheduledTaskProxy.m_box_impl_3918(AsyncSchedulerProxy.m_runNow_Q6brJwE_3877(var2, new FoliaSupport$runTaskAsync$2(var1)));
      }
   }

   public final void runTaskAsyncLater(@NotNull Function0 var1, long var2) {
      if (!this.isUsingFolia()) {
         Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)Matrix.damage.h(), () -> var1.invoke(), var2);
      } else {
         Object var4 = this.m_getAsyncScheduler_JgFyeNQ_3899();
         ScheduledTaskProxy.m_box_impl_3918(AsyncSchedulerProxy.m_runDelayed_KHBjrWE_3880(var4, new FoliaSupport$runTaskAsyncLater$2(var1), var2));
      }
   }

   @NotNull
   public final Map newHashMap() {
      return this.isUsingFolia() ? Maps.newConcurrentMap() : new HashMap();
   }

   @JvmOverloads
   public final void runSyncForPlayer(@NotNull Player var1, @NotNull Function0 var2, @NotNull Function0 var3) {
      if (!this.isUsingFolia()) {
         FoliaSupport$runSyncForPlayer$bukkitTask$1 var4 = new FoliaSupport$runSyncForPlayer$bukkitTask$1(var1, var2, var3);
         var4.runTask((Plugin)Matrix.damage.h());
      } else {
         Object var5 = this.m_getEntityScheduler_p2xsZPI_3897(var1);
         ScheduledTaskProxy.m_box_impl_3918(EntitySchedulerProxy.m_run_KHBjrWE_3886(var5, () -> {
            var2.invoke();
            return Unit.INSTANCE;
         }, var3));
      }
   }

   public final boolean isUsingFolia() {
      Lazy var1 = isUsingFolia$delegate;
      return (Boolean)var1.getValue();
   }
}
