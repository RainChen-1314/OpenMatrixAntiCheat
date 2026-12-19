package me.rerere.matrix.api;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class MatrixAPIProvider {
   @Nullable
   private static MatrixAPI apiInstance = null;

   public static void register(MatrixAPI var0) {
      apiInstance = var0;
   }

   @NotNull
   public static MatrixAPI getAPI() {
      if (apiInstance == null) {
         throw new IllegalStateException("ERROR#132PA");
      } else {
         return apiInstance;
      }
   }
}
