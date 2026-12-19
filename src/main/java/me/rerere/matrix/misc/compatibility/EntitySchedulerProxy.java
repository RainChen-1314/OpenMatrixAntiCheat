package me.rerere.matrix.misc.compatibility;

import java.lang.reflect.Method;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.qc;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.JvmInline;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

@JvmInline
public final class EntitySchedulerProxy {
   @NotNull
   private static final Lazy runDelayedFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = EntitySchedulerProxy$Companion.access$getClazz(EntitySchedulerProxy.Companion).getDeclaredMethods();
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
   private static final Lazy clazz$delegate = LazyKt.lazy(() -> Class.forName("io.papermc.paper.threadedregions.scheduler.EntityScheduler"));
   @NotNull
   private static final Lazy runFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = EntitySchedulerProxy$Companion.access$getClazz(EntitySchedulerProxy.Companion).getDeclaredMethods();
      boolean var1 = false;
      int var2 = 0;

      for (int var3 = var0.length; var2 < var3; var2++) {
         Method var4 = var0[var2];
         Method var5 = var4;
         boolean var6 = false;
         if (Intrinsics.areEqual(var5.getName(), "run") && var5.getParameterCount() == 3) {
            return qc.h(var4);
         }
      }

      throw new NoSuchElementException("Array contains no element matching the predicate.");
   });
   @NotNull
   private final Object internalObject;
   @NotNull
   public static final EntitySchedulerProxy$Companion Companion = new EntitySchedulerProxy$Companion(null);
   @NotNull
   private static final Lazy runAtFixedRateFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = EntitySchedulerProxy$Companion.access$getClazz(Companion).getDeclaredMethods();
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

   @Override
   public int hashCode() {
      return m_hashCode_impl_3895(this.internalObject);
   }

   @NotNull
   public static final Object m_run_KHBjrWE_3886(Object var0, @NotNull Function0 var1, @NotNull Function0 var2) {
      Consumer var3 = var1x -> var1.invoke();
      return ScheduledTaskProxy.m_constructor_impl_3920(
         (Object)EntitySchedulerProxy$Companion.access$getRunFn(Companion)
            .invoke((Object)var0, (Matrix)Matrix.damage.h(), (Consumer)var3, (Runnable)(() -> var2.invoke()))
      );
   }

   public static boolean m_equals_impl_3887(Object var0, Object var1) {
      return !(var1 instanceof EntitySchedulerProxy) ? false : Intrinsics.areEqual(var0, ((EntitySchedulerProxy)var1).m_unbox_impl_3890());
   }

   @NotNull
   public static final Object m_runAtFixedRate_Lx6yiw8_3889(Object var0, @NotNull Function1 var1, @NotNull Function0 var2, long var3, long var5) {
      Consumer var7 = var1x -> var1.invoke(ScheduledTaskProxy.m_box_impl_3918(ScheduledTaskProxy.m_constructor_impl_3920(var1x)));
      return ScheduledTaskProxy.m_constructor_impl_3920(
         (Object)EntitySchedulerProxy$Companion.access$getRunAtFixedRateFn(Companion)
            .invoke((Object)var0, (Matrix)Matrix.damage.h(), (Consumer)var7, (Runnable)(() -> var2.invoke()), (long)var3, (long)var5)
      );
   }

   @NotNull
   public static Object m_constructor_impl_3892(@NotNull Object var0) {
      return var0;
   }

   @NotNull
   public static final Object m_runDelayed_GX01Rpk_3893(Object var0, @NotNull Function0 var1, @NotNull Function0 var2, long var3) {
      Consumer var5 = var1x -> var1.invoke();
      return ScheduledTaskProxy.m_constructor_impl_3920(
         (Object)EntitySchedulerProxy$Companion.access$getRunDelayedFn(Companion)
            .invoke((Object)var0, (Matrix)Matrix.damage.h(), (Consumer)var5, (Runnable)(() -> var2.invoke()), (long)var3)
      );
   }

   public static final boolean m_equals_impl0_3894(Object var0, Object var1) {
      return Intrinsics.areEqual(var0, var1);
   }

   @Override
   public String toString() {
      return m_toString_impl_3896(this.internalObject);
   }

   @Override
   public boolean equals(Object var1) {
      return m_equals_impl_3887(this.internalObject, var1);
   }

   public static int m_hashCode_impl_3895(Object var0) {
      return var0.hashCode();
   }

   public static String m_toString_impl_3896(Object var0) {
      return m_jvmdowngrader$concat$toString_impl$1_3888(var0);
   }
}
