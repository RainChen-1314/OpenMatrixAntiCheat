/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  org.bukkit.entity.Player
 */
package me.rerere.matrix.commands.condition.placeholders;

import me.rerere.matrix._.jv;
import me.rerere.matrix.api.MatrixAPIProvider;
import me.rerere.matrix.commands.condition.placeholders.AbstractParameteredPlaceholder;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public class PlaceholderMatrixVL
extends AbstractParameteredPlaceholder {
    @Override
    @NotNull
    public String getSub(Player player, @NotNull String string) {
        jv jv2 = jv.h(string.toLowerCase());
        if (jv2 == null) {
            System.out.println(PlaceholderMatrixVL.jvmdowngrader$concat$getSub$1(string));
            return Integer.toString(0);
        }
        return Integer.toString(MatrixAPIProvider.getAPI().getViolations(player, jv2.m_h_R0()));
    }

    public PlaceholderMatrixVL() {
        super("vl");
    }

    private static /* synthetic */ String jvmdowngrader$concat$getSub$1(String string) {
        return "[Matrix/ConditionalCommands] Unknown CheckType: " + string;
    }
}

