package me.rerere.matrix.api.exception;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class UnknownMinecraftVersionException extends RuntimeException {
   public UnknownMinecraftVersionException(@NotNull String var1) {
      super(var1);
   }
}
