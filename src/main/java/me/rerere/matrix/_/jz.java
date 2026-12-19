/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable
 */
package me.rerere.matrix._;

import java.util.UUID;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class jz {
    private final double confidence;
    private final int prediction;
    @NotNull
    private final UUID owner;

    @NotNull
    public final jz m_h_R0(int n2, double d, @NotNull UUID uUID) {
        return new jz(n2, d, uUID);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof jz)) {
            return false;
        }
        jz jz2 = (jz)object;
        if (this.prediction != jz2.prediction) {
            return false;
        }
        if (Double.compare(this.confidence, jz2.confidence) != 0) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.owner, (Object)jz2.owner);
    }

    public final double m_x_R0() {
        return this.confidence;
    }

    public static /* synthetic */ jz h(jz jz2, int n2, double d, UUID uUID, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n2 = jz2.prediction;
        }
        if ((n3 & 2) != 0) {
            d = jz2.confidence;
        }
        if ((n3 & 4) != 0) {
            uUID = jz2.owner;
        }
        return jz2.m_h_R0(n2, d, uUID);
    }

    @NotNull
    public final UUID m_x_R1() {
        return this.owner;
    }

    public final double m_h_R0() {
        return this.confidence;
    }

    @NotNull
    public final UUID m_h_R1() {
        return this.owner;
    }

    private static /* synthetic */ String m_h_R1(int n2, double d, UUID uUID) {
        return "AnalysisResultItem(prediction=" + n2 + ", confidence=" + d + ", owner=" + uUID + ")";
    }

    public int hashCode() {
        int n2 = Integer.hashCode(this.prediction);
        n2 = n2 * 31 + Double.hashCode(this.confidence);
        n2 = n2 * 31 + this.owner.hashCode();
        return n2;
    }

    public final int m_x_R2() {
        return this.prediction;
    }

    @NotNull
    public String toString() {
        return jz.m_h_R1(this.prediction, this.confidence, this.owner);
    }

    public final int m_h_R2() {
        return this.prediction;
    }

    public jz(int n2, double d, @NotNull UUID uUID) {
        this.prediction = n2;
        this.confidence = d;
        this.owner = uUID;
    }
}

