package me.rerere.matrix._;

import java.util.List;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class pi {
   private final int color;
   @Nullable
   private final String url;
   @Nullable
   private final gd author;
   @Nullable
   private final List fields;
   @NotNull
   private final String description;
   @NotNull
   private final String title;
   @NotNull
   private final String type;

   @Nullable
   public final String w() {
      return this.url;
   }

   @Nullable
   public final gd m_x_R0() {
      return this.author;
   }

   @NotNull
   public final pi m_h_R0(
      @NotNull String var1, @NotNull String var2, @NotNull String var3, int var4, @Nullable String var5, @Nullable gd var6, @Nullable List var7
   ) {
      return new pi(var1, var2, var3, var4, var5, var6, var7);
   }

   @Nullable
   public final String u() {
      return this.url;
   }

   public final int m_x_R1() {
      return this.color;
   }

   @NotNull
   public final String y() {
      return this.type;
   }

   @Nullable
   public final gd m_h_R0() {
      return this.author;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof pi)) {
         return false;
      } else {
         pi var2 = (pi)var1;
         if (!Intrinsics.areEqual(this.type, var2.type)) {
            return false;
         } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
         } else if (!Intrinsics.areEqual(this.description, var2.description)) {
            return false;
         } else if (this.color != var2.color) {
            return false;
         } else if (!Intrinsics.areEqual(this.url, var2.url)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.author, var2.author) ? false : Intrinsics.areEqual(this.fields, var2.fields);
         }
      }
   }

   @NotNull
   public final String o() {
      return this.title;
   }

   @NotNull
   public final String t() {
      return this.type;
   }

   @Nullable
   public final List m_x_R2() {
      return this.fields;
   }

   public final int m_h_R1() {
      return this.color;
   }

   @Override
   public int hashCode() {
      int var1 = this.type.hashCode();
      var1 = var1 * 31 + this.title.hashCode();
      var1 = var1 * 31 + this.description.hashCode();
      var1 = var1 * 31 + Integer.hashCode(this.color);
      var1 = var1 * 31 + (this.url == null ? 0 : this.url.hashCode());
      var1 = var1 * 31 + (this.author == null ? 0 : this.author.hashCode());
      return var1 * 31 + (this.fields == null ? 0 : this.fields.hashCode());
   }

   @NotNull
   public final String z() {
      return this.description;
   }

   @NotNull
   public final String m_x_R3() {
      return this.title;
   }

   public pi(@NotNull String var1, @NotNull String var2, @NotNull String var3, int var4, @Nullable String var5, @Nullable gd var6, @Nullable List var7) {
      super();
      this.type = var1;
      this.title = var2;
      this.description = var3;
      this.color = var4;
      this.url = var5;
      this.author = var6;
      this.fields = var7;
   }

   @Nullable
   public final List m_h_R2() {
      return this.fields;
   }

   @NotNull
   public final String m_h_R3() {
      return this.description;
   }

   @NotNull
   @Override
   public String toString() {
      return m_h_R1(this.type, this.title, this.description, this.color, this.url, this.author, this.fields);
   }
}
