package me.rerere.matrix.misc.compatibility;

import java.lang.reflect.Method;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.qc;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.JvmInline;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

@JvmInline
public final class AsyncSchedulerProxy {
   @NotNull
   private static final Lazy runDelayedFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = AsyncSchedulerProxy$Companion.access$getClazz(AsyncSchedulerProxy.Companion).getDeclaredMethods();
      boolean var1 = false;
      int var2 = 0;

      for (int var3 = var0.length; var2 < var3; var2++) {
         Method var4 = var0[var2];
         Method var5 = var4;
         boolean var6 = false;
         if (Intrinsics.areEqual(var5.getName(), "runDelayed") && var5.getParameterCount() == 4) {
            return qc.h(var4);
         }
      }

      throw new NoSuchElementException("Array contains no element matching the predicate.");
   });
   @NotNull
   private static final Lazy runAtFixedRateFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = AsyncSchedulerProxy$Companion.access$getClazz(AsyncSchedulerProxy.Companion).getDeclaredMethods();
      boolean var1 = false;
      int var2 = 0;

      for (int var3 = var0.length; var2 < var3; var2++) {
         Method var4 = var0[var2];
         Method var5 = var4;
         boolean var6 = false;
         if (Intrinsics.areEqual(var5.getName(), "runAtFixedRate") && var5.getParameterCount() == 5) {
            return qc.h(var4);
         }
      }

      throw new NoSuchElementException("Array contains no element matching the predicate.");
   });
   @NotNull
   public static final AsyncSchedulerProxy$Companion Companion = new AsyncSchedulerProxy$Companion(null);
   @NotNull
   private final Object internalObject;
   @NotNull
   private static final Lazy runNowFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = AsyncSchedulerProxy$Companion.access$getClazz(Companion).getDeclaredMethods();
      boolean var1 = false;
      int var2 = 0;

      for (int var3 = var0.length; var2 < var3; var2++) {
         Method var4 = var0[var2];
         Method var5 = var4;
         boolean var6 = false;
         if (Intrinsics.areEqual(var5.getName(), "runNow") && var5.getParameterCount() == 2) {
            return qc.h(var4);
         }
      }

      throw new NoSuchElementException("Array contains no element matching the predicate.");
   });
   @NotNull
   private static final Lazy cancelTasksFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = AsyncSchedulerProxy$Companion.access$getClazz(Companion).getDeclaredMethods();
      boolean var1 = false;
      int var2 = 0;

      for (int var3 = var0.length; var2 < var3; var2++) {
         Method var4 = var0[var2];
         Method var5 = var4;
         boolean var6 = false;
         if (Intrinsics.areEqual(var5.getName(), "cancelTasks") && var5.getParameterCount() == 1) {
            return qc.h(var4);
         }
      }

      throw new NoSuchElementException("Array contains no element matching the predicate.");
   });
   @NotNull
   private static final Lazy clazz$delegate = LazyKt.lazy(() -> Class.forName("io.papermc.paper.threadedregions.scheduler.AsyncScheduler"));

   @NotNull
   public static Object m_constructor_impl_3874(@NotNull Object var0) {
      return var0;
   }

   public static int m_hashCode_impl_3875(Object var0) {
      return var0.hashCode();
   }

   @NotNull
   public static final Object m_runNow_Q6brJwE_3877(Object var0, @NotNull Function1 var1) {
      Consumer var2 = var1x -> var1.invoke(ScheduledTaskProxy.m_box_impl_3918(ScheduledTaskProxy.m_constructor_impl_3920(var1x)));
      return ScheduledTaskProxy.m_constructor_impl_3920(
         (Object)AsyncSchedulerProxy$Companion.access$getRunNowFn(Companion).invoke((Object)var0, (Matrix)Matrix.damage.h(), (Consumer)var2)
      );
   }

   @Override
   public boolean equals(Object var1) {
      return m_equals_impl_3885(this.internalObject, var1);
   }

   public static String m_toString_impl_3878(Object var0) {
      return m_jvmdowngrader$concat$toString_impl$1_3882(var0);
   }

   public static final void m_cancelTasks_impl_3879(Object var0) {
      AsyncSchedulerProxy$Companion.access$getCancelTasksFn(Companion).invoke((Object)var0, (Matrix)Matrix.damage.h());
   }

   @NotNull
   public static final Object m_runDelayed_KHBjrWE_3880(Object var0, @NotNull Function1 var1, long var2) {
      Consumer var4 = var1x -> var1.invoke(ScheduledTaskProxy.m_box_impl_3918(ScheduledTaskProxy.m_constructor_impl_3920(var1x)));
      return ScheduledTaskProxy.m_constructor_impl_3920(
         (Object)AsyncSchedulerProxy$Companion.access$getRunDelayedFn(Companion)
            .invoke((Object)var0, (Matrix)Matrix.damage.h(), (Consumer)var4, (long)(var2 * 50L), (TimeUnit)TimeUnit.MILLISECONDS)
      );
   }

   @Override
   public String toString() {
      return m_toString_impl_3878(this.internalObject);
   }

   public static final boolean m_equals_impl0_3881(Object var0, Object var1) {
      return Intrinsics.areEqual(var0, var1);
   }

   @NotNull
   public static final Object m_runAtFixedRate_GX01Rpk_3884(Object var0, @NotNull Function1 var1, long var2, long var4) {
      Consumer var6 = var1x -> var1.invoke(ScheduledTaskProxy.m_box_impl_3918(ScheduledTaskProxy.m_constructor_impl_3920(var1x)));
      return ScheduledTaskProxy.m_constructor_impl_3920(
         (Object)AsyncSchedulerProxy$Companion.access$getRunAtFixedRateFn(Companion)
            .invoke((Object)var0, (Matrix)Matrix.damage.h(), (Consumer)var6, (long)(var2 * 50L), (long)(var4 * 50L), (TimeUnit)TimeUnit.MILLISECONDS)
      );
   }

   @Override
   public int hashCode() {
      return m_hashCode_impl_3875(this.internalObject);
   }

   public static boolean m_equals_impl_3885(Object var0, Object var1) {
      return !(var1 instanceof AsyncSchedulerProxy) ? false : Intrinsics.areEqual(var0, ((AsyncSchedulerProxy)var1).m_unbox_impl_3876());
   }
}
