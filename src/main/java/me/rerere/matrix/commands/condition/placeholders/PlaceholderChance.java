/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  org.bukkit.entity.Player
 */
package me.rerere.matrix.commands.condition.placeholders;

import java.util.concurrent.ThreadLocalRandom;
import me.rerere.matrix.commands.condition.placeholders.AbstractParameteredPlaceholder;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public class PlaceholderChance
extends AbstractParameteredPlaceholder {
    @Override
    @NotNull
    public String getSub(Player player, @NotNull String string) {
        double d;
        if (!string.endsWith("%")) {
            throw new RuntimeException("Invalid chance parameter format, expecting <num>%");
        }
        try {
            d = Double.parseDouble(string.substring(0, string.length() - 1));
        }
        catch (NumberFormatException numberFormatException) {
            throw new RuntimeException(PlaceholderChance.jvmdowngrader$concat$getSub$1(string), numberFormatException);
        }
        if (d > 100.0 || d < 0.0) {
            throw new RuntimeException("Expecting percentage between 0 and 100");
        }
        double d2 = ThreadLocalRandom.current().nextDouble() * 100.0;
        if (d2 < d) {
            return "1.0";
        }
        return "0.0";
    }

    public PlaceholderChance() {
        super("chance");
    }

    private static /* synthetic */ String jvmdowngrader$concat$getSub$1(String string) {
        return "Invalid number format: " + string;
    }
}

