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
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class vz {
    @NotNull
    private final List batch;

    public int hashCode() {
        return ((Object)this.batch).hashCode();
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof vz)) {
            return false;
        }
        vz vz2 = (vz)object;
        return Intrinsics.areEqual((Object)this.batch, (Object)vz2.batch);
    }

    @NotNull
    public final List x() {
        return this.batch;
    }

    public vz(@NotNull List list) {
        this.batch = list;
    }

    @NotNull
    public String toString() {
        return vz.m_h_R1(this.batch);
    }

    @NotNull
    public final vz m_h_R0(@NotNull List list) {
        return new vz(list);
    }

    public static /* synthetic */ vz h(vz vz2, List list, int n2, Object object) {
        if ((n2 & 1) != 0) {
            list = vz2.batch;
        }
        return vz2.m_h_R0(list);
    }

    private static /* synthetic */ String m_h_R1(List list) {
        return "AnalysisBatch(batch=" + list + ")";
    }

    @NotNull
    public final List h() {
        return this.batch;
    }
}

