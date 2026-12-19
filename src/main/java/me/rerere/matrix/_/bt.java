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

public final class bt {
    @NotNull
    private final List result;

    @NotNull
    public final List x() {
        return this.result;
    }

    @NotNull
    public final bt m_h_R0(@NotNull List list) {
        return new bt(list);
    }

    private static /* synthetic */ String m_h_R1(List list) {
        return "AnalysisResult(result=" + list + ")";
    }

    @NotNull
    public String toString() {
        return bt.m_h_R1(this.result);
    }

    public bt(@NotNull List list) {
        this.result = list;
    }

    public int hashCode() {
        return ((Object)this.result).hashCode();
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof bt)) {
            return false;
        }
        bt bt2 = (bt)object;
        return Intrinsics.areEqual((Object)this.result, (Object)bt2.result);
    }

    public static /* synthetic */ bt h(bt bt2, List list, int n2, Object object) {
        if ((n2 & 1) != 0) {
            list = bt2.result;
        }
        return bt2.m_h_R0(list);
    }

    @NotNull
    public final List h() {
        return this.result;
    }
}

