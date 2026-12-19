/*
 * Decompiled with CFR 0.152.
 */
package me.rerere.matrix.misc.compatibility;

import me.rerere.matrix.misc.compatibility.Cancelable;
import me.rerere.matrix.misc.compatibility.FoliaSupport$runAtFixedRateSyncForPlayer$bukkitTask$1;

public final class FoliaSupport$runAtFixedRateSyncForPlayer$2
implements Cancelable {
    public final /* synthetic */ FoliaSupport$runAtFixedRateSyncForPlayer$bukkitTask$1 $bukkitTask;

    public FoliaSupport$runAtFixedRateSyncForPlayer$2(FoliaSupport$runAtFixedRateSyncForPlayer$bukkitTask$1 var1_1) {
        this.$bukkitTask = var1_1;
    }

    @Override
    public void cancel() {
        this.$bukkitTask.cancel();
    }
}

