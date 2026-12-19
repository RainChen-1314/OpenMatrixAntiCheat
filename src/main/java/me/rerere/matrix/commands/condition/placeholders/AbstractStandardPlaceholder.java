/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package me.rerere.matrix.commands.condition.placeholders;

import me.rerere.matrix.commands.condition.placeholders.Placeholder;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public abstract class AbstractStandardPlaceholder
implements Placeholder {
    private final String matcher;

    @Override
    public void init(Plugin plugin) {
    }

    @Override
    public final boolean shouldApply(@NotNull String string) {
        return string.contains(this.matcher);
    }

    public abstract double getStat(Player var1);

    public AbstractStandardPlaceholder(String string) {
        this.matcher = AbstractStandardPlaceholder.jvmdowngrader$concat$$init$$1(string);
    }

    private static /* synthetic */ String jvmdowngrader$concat$$init$$1(String string) {
        return "-" + string + "-";
    }

    @Override
    @NotNull
    public final String doSubstitution(@NotNull String string, Player player) {
        return string.replaceAll(this.matcher, Double.toString(this.getStat(player)));
    }
}

