package me.rerere.matrix.misc.compatibility;

import me.rerere.matrix._.qc;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.JvmInline;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

@JvmInline
public final class ScheduledTaskProxy implements Cancelable {
   @NotNull
   public static final ScheduledTaskProxy$Companion Companion = new ScheduledTaskProxy$Companion(null);
   @NotNull
   private static final Lazy claszz$delegate = LazyKt.lazy(() -> Class.forName("io.papermc.paper.threadedregions.scheduler.ScheduledTask"));
   @NotNull
   private static final Lazy cancelFn$delegate = LazyKt.lazy(() -> qc.h(ScheduledTaskProxy$Companion.access$getClaszz(Companion).getDeclaredMethod("cancel")));
   @NotNull
   private final Object internalObject;
   @NotNull
   private static final Lazy isRepeatingTaskFn$delegate = LazyKt.lazy(
      () -> qc.h(ScheduledTaskProxy$Companion.access$getClaszz(Companion).getDeclaredMethod("isRepeatingTask"))
   );

   public static boolean m_equals_impl_3914(Object var0, Object var1) {
      return !(var1 instanceof ScheduledTaskProxy) ? false : Intrinsics.areEqual(var0, ((ScheduledTaskProxy)var1).m_unbox_impl_3916());
   }

   @Override
   public String toString() {
      return m_toString_impl_3917(this.internalObject);
   }

   public static final boolean m_equals_impl0_3915(Object var0, Object var1) {
      return Intrinsics.areEqual(var0, var1);
   }

   public static String m_toString_impl_3917(Object var0) {
      return m_jvmdowngrader$concat$toString_impl$1_3923(var0);
   }

   @Override
   public boolean equals(Object var1) {
      return m_equals_impl_3914(this.internalObject, var1);
   }

   public static void m_cancel_impl_3919(Object var0) {
      ScheduledTaskProxy$Companion.access$getCancelFn(Companion).invoke((Object)var0);
   }

   @Override
   public void cancel() {
      m_cancel_impl_3919(this.internalObject);
   }

   @NotNull
   public static Object m_constructor_impl_3920(@NotNull Object var0) {
      return var0;
   }

   public static final boolean m_isRepeatingTask_impl_3921(Object var0) {
      return (boolean)ScheduledTaskProxy$Companion.access$isRepeatingTaskFn(Companion).invoke((Object)var0);
   }

   public static int m_hashCode_impl_3922(Object var0) {
      return var0.hashCode();
   }

   @Override
   public int hashCode() {
      return m_hashCode_impl_3922(this.internalObject);
   }
}
