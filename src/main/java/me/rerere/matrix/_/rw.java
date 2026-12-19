/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable
 */
package me.rerere.matrix._;

import java.util.List;
import java.util.UUID;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class rw {
    @Nullable
    private UUID owner;
    @NotNull
    private final List data;

    @Nullable
    public final UUID m_x_R0() {
        return this.owner;
    }

    private static /* synthetic */ String m_h_R0(UUID uUID, List list) {
        return "AnalysisRequest(owner=" + uUID + ", data=" + list + ")";
    }

    @NotNull
    public String toString() {
        return rw.m_h_R0(this.owner, this.data);
    }

    @Nullable
    public final UUID m_h_R0() {
        return this.owner;
    }

    public final void h(@Nullable UUID uUID) {
        this.owner = uUID;
    }

    @NotNull
    public final rw m_h_R1(@Nullable UUID uUID, @NotNull List list) {
        return new rw(uUID, list);
    }

    @NotNull
    public final List m_x_R1() {
        return this.data;
    }

    public static /* synthetic */ rw h(rw rw2, UUID uUID, List list, int n2, Object object) {
        if ((n2 & 1) != 0) {
            uUID = rw2.owner;
        }
        if ((n2 & 2) != 0) {
            list = rw2.data;
        }
        return rw2.m_h_R1(uUID, list);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof rw)) {
            return false;
        }
        rw rw2 = (rw)object;
        if (!Intrinsics.areEqual((Object)this.owner, (Object)rw2.owner)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.data, (Object)rw2.data);
    }

    @NotNull
    public final List m_h_R1() {
        return this.data;
    }

    public int hashCode() {
        int n2 = this.owner == null ? 0 : this.owner.hashCode();
        n2 = n2 * 31 + ((Object)this.data).hashCode();
        return n2;
    }

    public rw(@Nullable UUID uUID, @NotNull List list) {
        this.owner = uUID;
        this.data = list;
    }
}

