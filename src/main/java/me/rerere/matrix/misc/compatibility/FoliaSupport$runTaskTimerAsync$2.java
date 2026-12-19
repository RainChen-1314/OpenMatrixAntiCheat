package me.rerere.matrix.misc.compatibility;

import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;

public final class FoliaSupport$runTaskTimerAsync$2 implements Function1 {
   public FoliaSupport$runTaskTimerAsync$2(Function0 var1) {
      this.$task = var1;
   }

   public final void m_invoke__bpQbC4_3903(Object var1) {
      this.$task.invoke();
   }
}
