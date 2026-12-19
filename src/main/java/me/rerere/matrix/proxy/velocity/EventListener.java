package me.rerere.matrix.proxy.velocity;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.event.connection.PluginMessageEvent.ForwardResult;
import com.velocitypowered.api.event.player.ServerConnectedEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.proxy.messages.ChannelMessageSource;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.jvm.optionals.OptionalsKt;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class EventListener {
   @NotNull
   public static final EventListener$Companion Companion = new EventListener$Companion(null);
   @NotNull
   private static final ChannelIdentifier identifier = (ChannelIdentifier)MinecraftChannelIdentifier.create("matrix", "geyser");
   @NotNull
   private final MatrixVelocity plugin;
   @NotNull
   private final ProxyServer proxyServer;

   public EventListener(@NotNull MatrixVelocity var1, @NotNull ProxyServer var2) {
      this.plugin = var1;
      this.proxyServer = var2;
   }

   @Subscribe
   public final void onPm(@NotNull PluginMessageEvent var1) {
      PluginMessageEvent var3 = var1;
      PluginMessageEvent var4 = var3;
      boolean var5 = false;
      PluginMessageEvent var2 = StringsKt.equals(var4.getIdentifier().getId(), "matrix:geyser", true) ? var3 : null;
      if (var2 != null) {
         var4 = var2;
         PluginMessageEvent var9 = var4;
         boolean var6 = false;
         var3 = var9.getSource() instanceof Player ? var4 : null;
         if (var3 != null) {
            PluginMessageEvent var10 = var3;
            var6 = false;
            var10.setResult(ForwardResult.handled());
            ChannelMessageSource var10000 = var10.getSource();
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type com.velocitypowered.api.proxy.Player");
            System.out.println((Object)jvmdowngrader$concat$onPm$1(((Player)var10000).getUsername()));
         }
      }
   }

   @Subscribe
   public final void onSwitch(@NotNull ServerConnectedEvent var1) {
      if (this.isBedrockPlayer(var1.getPlayer())) {
         ByteArrayDataOutput var2 = ByteStreams.newDataOutput();
         var2.writeUTF(var1.getPlayer().getUsername());
         this.proxyServer
            .getScheduler()
            .buildTask(
               this.plugin,
               () -> {
                  ServerConnection var10000;
                  label20: {
                     Player var4 = var1.getPlayer();
                     Player var5 = var4;
                     boolean var6 = false;
                     Player var3 = var5.isActive() ? var4 : null;
                     if (var3 != null) {
                        Optional var7 = var3.getCurrentServer();
                        if (var7 != null) {
                           var10000 = (ServerConnection)OptionalsKt.getOrNull(var7);
                           break label20;
                        }
                     }

                     var10000 = null;
                  }

                  ServerConnection var2x = var10000;
                  if (var2x == null) {
                     System.out.println((Object)"[Matrix] Failed to send data to null server");
                  } else {
                     var2x.sendPluginMessage(identifier, var2.toByteArray());
                     System.out
                        .println((Object)jvmdowngrader$concat$onSwitch$lambda$1$1(var2x.getServer().getServerInfo().getName(), var1.getPlayer().getUsername()));
                  }
               }
            )
            .delay(500L, TimeUnit.MILLISECONDS)
            .schedule();
      }
   }
}
