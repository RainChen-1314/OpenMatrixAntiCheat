/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package me.rerere.matrix.commands.condition.placeholders;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.rerere.matrix.commands.condition.placeholders.Placeholder;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public abstract class AbstractParameteredPlaceholder
implements Placeholder {
    @NotNull
    private final Pattern pattern;

    @Override
    public void init(Plugin plugin) {
    }

    private static /* synthetic */ String jvmdowngrader$concat$$init$$1(String string) {
        return "-" + string + ":([A-Za-z0-9%.]*)-";
    }

    @NotNull
    public abstract String getSub(Player var1, String var2);

    @Override
    public boolean shouldApply(@NotNull String string) {
        return this.pattern.matcher(string).find();
    }

    public AbstractParameteredPlaceholder(String string) {
        this.pattern = Pattern.compile(AbstractParameteredPlaceholder.jvmdowngrader$concat$$init$$1(string));
    }

    @Override
    @NotNull
    public String doSubstitution(@NotNull String string, Player player) {
        Matcher matcher = this.pattern.matcher(string);
        while (matcher.find()) {
            string = string.replaceAll(Pattern.quote(matcher.group()), this.getSub(player, matcher.group(1)));
        }
        return string;
    }
}

