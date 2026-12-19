/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  net.md_5.bungee.api.ProxyServer
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.connection.Server
 *  net.md_5.bungee.api.event.PluginMessageEvent
 *  net.md_5.bungee.api.event.ServerSwitchEvent
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.api.plugin.Plugin
 *  net.md_5.bungee.event.EventHandler
 *  org.geysermc.floodgate.api.FloodgateApi
 */
package me.rerere.matrix.proxy.bungee;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import me.rerere.matrix.proxy.bungee.GeyserAccessor;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.event.ServerSwitchEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.event.EventHandler;
import org.geysermc.floodgate.api.FloodgateApi;

public class MatrixBungee
extends Plugin
implements Listener {
    private static boolean FLOODGATE = false;

    @EventHandler
    public void onMessageRece(@NotNull PluginMessageEvent pluginMessageEvent) {
        if (pluginMessageEvent.getTag().equalsIgnoreCase("matrix:geyser") && pluginMessageEvent.getSender() instanceof ProxiedPlayer) {
            pluginMessageEvent.setCancelled(true);
            this.getLogger().info(MatrixBungee.jvmdowngrader$concat$onMessageRece$1(((ProxiedPlayer)pluginMessageEvent.getSender()).getName()));
        }
    }

    private static /* synthetic */ String jvmdowngrader$concat$onChangeServer$1(String string, boolean bl) {
        return "[Debug] " + string + " is not a bedrock player! (f:" + bl + ")";
    }

    private /* synthetic */ void checkGeyser() {
        if (ProxyServer.getInstance().getPluginManager().getPlugin("Geyser-BungeeCord") != null) {
            this.getLogger().info("Detected GeyserMC");
        }
    }

    @EventHandler
    public void onChangeServer(@NotNull ServerSwitchEvent serverSwitchEvent) {
        ProxiedPlayer proxiedPlayer = serverSwitchEvent.getPlayer();
        Server server = proxiedPlayer.getServer();
        if (!this.isBedrockPlayer(proxiedPlayer)) {
            this.getLogger().info(MatrixBungee.jvmdowngrader$concat$onChangeServer$1(proxiedPlayer.getName(), FLOODGATE));
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeUTF(proxiedPlayer.getName());
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.getProxy().getScheduler().schedule((Plugin)this, () -> {
            server.sendData("matrix:geyser", byteArrayOutputStream.toByteArray());
            this.getLogger().info(MatrixBungee.jvmdowngrader$concat$lambda$onChangeServer$0$1(server.getInfo().getName(), proxiedPlayer.getName()));
        }, 500L, TimeUnit.MILLISECONDS);
    }

    public void onEnable() {
        this.getLogger().info("\u00a75    __  ______  __________  _____  __");
        this.getLogger().info("\u00a75   /  |/  /   |/_  __/ __ /  _/ |/ /");
        this.getLogger().info("\u00a75  / /|_/ / /| | / / / /_/ // / |   / ");
        this.getLogger().info("\u00a75 / /  / / ___ |/ / / _, _// / /   |  ");
        this.getLogger().info("\u00a75/_/  /_/_/  |_/_/ /_/ |_/___//_/|_|  ");
        this.getLogger().info("");
        this.getLogger().info("Detecting the Environment");
        this.checkGeyser();
        this.getLogger().info("Registering the listeners");
        this.getProxy().getPluginManager().registerListener((Plugin)this, (Listener)this);
        if (this.getProxy().getPluginManager().getPlugin("floodgate") != null) {
            FLOODGATE = true;
            this.getLogger().info("Detected Floodgate");
        }
        this.getLogger().info("MatrixBungee Loaded <3");
    }

    private /* synthetic */ boolean isBedrockPlayer(@NotNull ProxiedPlayer proxiedPlayer) {
        if (FLOODGATE) {
            return FloodgateApi.getInstance().isFloodgatePlayer(proxiedPlayer.getUniqueId());
        }
        return GeyserAccessor.isBedrockPlayer(proxiedPlayer);
    }

    private static /* synthetic */ String jvmdowngrader$concat$onMessageRece$1(String string) {
        return "[MatrixBungee] Prevented a illegal channel message (" + string + ")";
    }

    private static /* synthetic */ String jvmdowngrader$concat$lambda$onChangeServer$0$1(String string, String string2) {
        return "[GeyserCompatibility] sent data to server " + string + " for " + string2;
    }
}

