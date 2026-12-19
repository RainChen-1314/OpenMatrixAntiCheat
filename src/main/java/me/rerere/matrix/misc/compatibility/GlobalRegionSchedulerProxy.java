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
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

@JvmInline
public final class GlobalRegionSchedulerProxy {
   @NotNull
   private final Object internalObject;
   @NotNull
   private static final Lazy clazz$delegate = LazyKt.lazy(() -> Class.forName("io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler"));
   @NotNull
   private static final Lazy runFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = GlobalRegionSchedulerProxy$Companion.access$getClazz(GlobalRegionSchedulerProxy.Companion).getDeclaredMethods();
      boolean var1 = false;
      int var2 = 0;

      for (int var3 = var0.length; var2 < var3; var2++) {
         Method var4 = var0[var2];
         Method var5 = var4;
         boolean var6 = false;
         if (Intrinsics.areEqual(var5.getName(), "run") && var5.getParameterCount() == 2) {
            return qc.h(var4);
         }
      }

      throw new NoSuchElementException("Array contains no element matching the predicate.");
   });
   @NotNull
   public static final GlobalRegionSchedulerProxy$Companion Companion = new GlobalRegionSchedulerProxy$Companion(null);
   @NotNull
   private static final Lazy runDelayedFn$delegate = LazyKt.lazy(() -> {
      Method[] var0 = GlobalRegionSchedulerProxy$Companion.access$getClazz(Companion).getDeclaredMethods();
      boolean var1 = false;
      int var2 = 0;

      for (int var3 = var0.length; var2 < var3; var2++) {
         Method var4 = var0[var2];
         Method var5 = var4;
         boolean var6 = false;
         if (Intrinsics.areEqual(var5.getName(), "runDelayed") && var5.getParameterCount() == 3) {
            return qc.h(var4);
         }
      }

      throw new NoSuchElementException("Array contains no element matching the predicate.");
   });

   @Override
   public String toString() {
      return m_toString_impl_3907(this.internalObject);
   }

   @NotNull
   public static Object m_constructor_impl_3906(@NotNull Object var0) {
      return var0;
   }

   public static String m_toString_impl_3907(Object var0) {
      return m_jvmdowngrader$concat$toString_impl$1_3905(var0);
   }

   @NotNull
   public static final Object m_run_Q6brJwE_3908(Object var0, @NotNull Function0 var1) {
      Consumer var2 = var1x -> var1.invoke();
      return ScheduledTaskProxy.m_constructor_impl_3920(
         (Object)GlobalRegionSchedulerProxy$Companion.access$getRunFn(Companion).invoke((Object)var0, (Matrix)Matrix.damage.h(), (Consumer)var2)
      );
   }

   public static int m_hashCode_impl_3909(Object var0) {
      return var0.hashCode();
   }

   public static final boolean m_equals_impl0_3910(Object var0, Object var1) {
      return Intrinsics.areEqual(var0, var1);
   }

   @NotNull
   public static final Object m_runDelayed_KHBjrWE_3912(Object var0, @NotNull Function0 var1, long var2) {
      Consumer var4 = var1x -> var1.invoke();
      return ScheduledTaskProxy.m_constructor_impl_3920(
         (Object)GlobalRegionSchedulerProxy$Companion.access$getRunDelayedFn(Companion)
            .invoke((Object)var0, (Matrix)Matrix.damage.h(), (Consumer)var4, (long)var2)
      );
   }

   @Override
   public boolean equals(Object var1) {
      return m_equals_impl_3913(this.internalObject, var1);
   }

   @Override
   public int hashCode() {
      return m_hashCode_impl_3909(this.internalObject);
   }

   public static boolean m_equals_impl_3913(Object var0, Object var1) {
      return !(var1 instanceof GlobalRegionSchedulerProxy) ? false : Intrinsics.areEqual(var0, ((GlobalRegionSchedulerProxy)var1).m_unbox_impl_3904());
   }
}
