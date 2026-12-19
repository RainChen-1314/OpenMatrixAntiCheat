package me.rerere.matrix._;

import java.util.List;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class fn {
   @Nullable
   private final String content;
   @Nullable
   private final List embeds;

   @Nullable
   public final List m_x_R0() {
      return this.embeds;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      }

      if (!(var1 instanceof fn)) {
         return false;
      }

      fn var2 = (fn)var1;
      return !Intrinsics.areEqual(this.content, var2.content) ? false : Intrinsics.areEqual(this.embeds, var2.embeds);
   }

   @NotNull
   @Override
   public String toString() {
      return m_h_R0(this.content, this.embeds);
   }

   @NotNull
   public final fn m_h_R1(@Nullable String var1, @Nullable List var2) {
      return new fn(var1, var2);
   }

   @Nullable
   public final List m_h_R0() {
      return this.embeds;
   }

   @Nullable
   public final String m_x_R1() {
      return this.content;
   }

   @Override
   public int hashCode() {
      int var1 = this.content == null ? 0 : this.content.hashCode();
      return var1 * 31 + (this.embeds == null ? 0 : this.embeds.hashCode());
   }

   @Nullable
   public final String m_h_R1() {
      return this.content;
   }

   public fn(@Nullable String var1, @Nullable List var2) {
      super();
      this.content = var1;
      this.embeds = var2;
   }
}
