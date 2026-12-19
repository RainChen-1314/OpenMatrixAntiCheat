/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0
 *  org.bukkit.entity.Player
 *  org.bukkit.scheduler.BukkitRunnable
 */
package me.rerere.matrix.misc.compatibility;

import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public final class FoliaSupport$runAtFixedRateSyncForPlayer$bukkitTask$1
extends BukkitRunnable {
    public final /* synthetic */ Function0 $task;
    public final /* synthetic */ Function0 $tired;
    public final /* synthetic */ Player $player;

    public FoliaSupport$runAtFixedRateSyncForPlayer$bukkitTask$1(Player player, Function0 function0, Function0 function02) {
        this.$player = player;
        this.$task = function0;
        this.$tired = function02;
    }

    public void run() {
        if (this.$player.isOnline()) {
            this.$task.invoke();
        } else {
            this.$tired.invoke();
            this.cancel();
        }
    }
}

