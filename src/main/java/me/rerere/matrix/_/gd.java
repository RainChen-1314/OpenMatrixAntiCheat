/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable
 */
package me.rerere.matrix._;

import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class gd {
    @NotNull
    private final String name;
    @NotNull
    private final String icon_url;

    @NotNull
    public final String t() {
        return this.icon_url;
    }

    @NotNull
    public final String z() {
        return this.name;
    }

    @NotNull
    public final String x() {
        return this.icon_url;
    }

    @NotNull
    public final String h() {
        return this.name;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof gd)) {
            return false;
        }
        gd gd2 = (gd)object;
        if (!Intrinsics.areEqual((Object)this.name, (Object)gd2.name)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.icon_url, (Object)gd2.icon_url);
    }

    private static /* synthetic */ String m_h_R0(String string, String string2) {
        return "Author(name=" + string + ", icon_url=" + string2 + ")";
    }

    @NotNull
    public String toString() {
        return gd.m_h_R0(this.name, this.icon_url);
    }

    public static /* synthetic */ gd h(gd gd2, String string, String string2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = gd2.name;
        }
        if ((n2 & 2) != 0) {
            string2 = gd2.icon_url;
        }
        return gd2.m_h_R1(string, string2);
    }

    @NotNull
    public final gd m_h_R1(@NotNull String string, @NotNull String string2) {
        return new gd(string, string2);
    }

    public gd(@NotNull String string, @NotNull String string2) {
        this.name = string;
        this.icon_url = string2;
    }

    public int hashCode() {
        int n2 = this.name.hashCode();
        n2 = n2 * 31 + this.icon_url.hashCode();
        return n2;
    }
}

