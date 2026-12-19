/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable
 */
package me.rerere.matrix._;

import me.rerere.matrix._.ak;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class uf {
    @Nullable
    private final ak latestVersion;
    private final int id;
    @NotNull
    private final String description;
    @NotNull
    private final String name;

    @Nullable
    public final ak m_x_R0() {
        return this.latestVersion;
    }

    private static /* synthetic */ String m_h_R0(int n2, String string, String string2, ak ak2) {
        return "APIProductInfoRO(id=" + n2 + ", name=" + string + ", description=" + string2 + ", latestVersion=" + ak2 + ")";
    }

    public int hashCode() {
        int n2 = Integer.hashCode(this.id);
        n2 = n2 * 31 + this.name.hashCode();
        n2 = n2 * 31 + this.description.hashCode();
        n2 = n2 * 31 + (this.latestVersion == null ? 0 : this.latestVersion.hashCode());
        return n2;
    }

    public final int m_x_R1() {
        return this.id;
    }

    @NotNull
    public final String t() {
        return this.description;
    }

    @NotNull
    public final String z() {
        return this.name;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof uf)) {
            return false;
        }
        uf uf2 = (uf)object;
        if (this.id != uf2.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)uf2.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)uf2.description)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.latestVersion, (Object)uf2.latestVersion);
    }

    @NotNull
    public final String m_x_R2() {
        return this.name;
    }

    @Nullable
    public final ak m_h_R0() {
        return this.latestVersion;
    }

    @NotNull
    public final String m_h_R1() {
        return this.description;
    }

    public final int m_h_R2() {
        return this.id;
    }

    public uf(int n2, @NotNull String string, @NotNull String string2, @Nullable ak ak2) {
        this.id = n2;
        this.name = string;
        this.description = string2;
        this.latestVersion = ak2;
    }

    @NotNull
    public String toString() {
        return uf.m_h_R0(this.id, this.name, this.description, this.latestVersion);
    }

    public static /* synthetic */ uf h(uf uf2, int n2, String string, String string2, ak ak2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n2 = uf2.id;
        }
        if ((n3 & 2) != 0) {
            string = uf2.name;
        }
        if ((n3 & 4) != 0) {
            string2 = uf2.description;
        }
        if ((n3 & 8) != 0) {
            ak2 = uf2.latestVersion;
        }
        return uf2.m_h_R1(n2, string, string2, ak2);
    }

    @NotNull
    public final uf m_h_R1(int n2, @NotNull String string, @NotNull String string2, @Nullable ak ak2) {
        return new uf(n2, string, string2, ak2);
    }
}

