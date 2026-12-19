/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  fr.nocsy.mcpets.api.MCPetsAPI
 *  fr.nocsy.mcpets.data.Pet
 *  me.rerere.matrix.thirdparty.kotlin.Lazy
 *  me.rerere.matrix.thirdparty.kotlin.LazyKt
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package me.rerere.matrix.misc.compatibility;

import fr.nocsy.mcpets.api.MCPetsAPI;
import fr.nocsy.mcpets.data.Pet;
import java.util.UUID;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public final class MCPetCompat {
    @NotNull
    public static final MCPetCompat INSTANCE = new MCPetCompat();
    @NotNull
    private static final Lazy enabled$delegate = LazyKt.lazy(() -> Bukkit.getPluginManager().getPlugin("MCPets") != null);

    private final /* synthetic */ boolean getEnabled() {
        Lazy lazy = enabled$delegate;
        return (Boolean)lazy.getValue();
    }

    public final boolean isInPetVehicle(@NotNull Player player) {
        if (!this.getEnabled()) {
            return false;
        }
        Pet pet = MCPetsAPI.getActivePet((UUID)player.getUniqueId());
        return pet != null ? pet.hasMount((Entity)player) : false;
    }

    private /* synthetic */ MCPetCompat() {
    }
}

