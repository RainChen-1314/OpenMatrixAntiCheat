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

public final class ko {
    @NotNull
    private final String value;
    @NotNull
    private final String name;
    private final boolean inline;

    public ko(@NotNull String string, @NotNull String string2, boolean bl) {
        this.name = string;
        this.value = string2;
        this.inline = bl;
    }

    @NotNull
    public final String t() {
        return this.value;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ko)) {
            return false;
        }
        ko ko2 = (ko)object;
        if (!Intrinsics.areEqual((Object)this.name, (Object)ko2.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.value, (Object)ko2.value)) {
            return false;
        }
        return this.inline == ko2.inline;
    }

    @NotNull
    public final String z() {
        return this.name;
    }

    @NotNull
    public final ko m_h_R0(@NotNull String string, @NotNull String string2, boolean bl) {
        return new ko(string, string2, bl);
    }

    public int hashCode() {
        int n2 = this.name.hashCode();
        n2 = n2 * 31 + this.value.hashCode();
        n2 = n2 * 31 + Boolean.hashCode(this.inline);
        return n2;
    }

    private static /* synthetic */ String m_h_R1(String string, String string2, boolean bl) {
        return "Field(name=" + string + ", value=" + string2 + ", inline=" + bl + ")";
    }

    public final boolean m_x_R0() {
        return this.inline;
    }

    @NotNull
    public String toString() {
        return ko.m_h_R1(this.name, this.value, this.inline);
    }

    public static /* synthetic */ ko h(ko ko2, String string, String string2, boolean bl, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = ko2.name;
        }
        if ((n2 & 2) != 0) {
            string2 = ko2.value;
        }
        if ((n2 & 4) != 0) {
            bl = ko2.inline;
        }
        return ko2.m_h_R0(string, string2, bl);
    }

    @NotNull
    public final String m_x_R1() {
        return this.value;
    }

    public final boolean m_h_R0() {
        return this.inline;
    }

    @NotNull
    public final String m_h_R1() {
        return this.name;
    }
}

