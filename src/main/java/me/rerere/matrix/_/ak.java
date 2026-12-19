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

public final class ak {
    @NotNull
    private final String description;
    private final long date;
    @Nullable
    private final Long file;
    private final long id;
    @NotNull
    private final String version;
    private final int productId;
    private final int downloadCount;

    public ak(long l2, int n2, @NotNull String string, @NotNull String string2, long l3, int n3, @Nullable Long l4) {
        this.id = l2;
        this.productId = n2;
        this.version = string;
        this.description = string2;
        this.date = l3;
        this.downloadCount = n3;
        this.file = l4;
    }

    public final int m_t_R0() {
        return this.productId;
    }

    @Nullable
    public final Long m_x_R0() {
        return this.file;
    }

    @NotNull
    public final String m_t_R1() {
        return this.description;
    }

    @NotNull
    public String toString() {
        return ak.m_h_R0(this.id, this.productId, this.version, this.description, this.date, this.downloadCount, this.file);
    }

    private static /* synthetic */ String m_h_R0(long l2, int n2, String string, String string2, long l3, int n3, Long l4) {
        return "ProductVersion(id=" + l2 + ", productId=" + n2 + ", version=" + string + ", description=" + string2 + ", date=" + l3 + ", downloadCount=" + n3 + ", file=" + l4 + ")";
    }

    public int hashCode() {
        int n2 = Long.hashCode(this.id);
        n2 = n2 * 31 + Integer.hashCode(this.productId);
        n2 = n2 * 31 + this.version.hashCode();
        n2 = n2 * 31 + this.description.hashCode();
        n2 = n2 * 31 + Long.hashCode(this.date);
        n2 = n2 * 31 + Integer.hashCode(this.downloadCount);
        n2 = n2 * 31 + (this.file == null ? 0 : ((Object)this.file).hashCode());
        return n2;
    }

    public final long m_t_R2() {
        return this.id;
    }

    public final int m_z_R0() {
        return this.downloadCount;
    }

    public final int m_x_R1() {
        return this.productId;
    }

    @Nullable
    public final Long m_h_R0() {
        return this.file;
    }

    @NotNull
    public final String m_z_R1() {
        return this.description;
    }

    public final long m_z_R2() {
        return this.date;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ak)) {
            return false;
        }
        ak ak2 = (ak)object;
        if (this.id != ak2.id) {
            return false;
        }
        if (this.productId != ak2.productId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.version, (Object)ak2.version)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)ak2.description)) {
            return false;
        }
        if (this.date != ak2.date) {
            return false;
        }
        if (this.downloadCount != ak2.downloadCount) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.file, (Object)ak2.file);
    }

    @NotNull
    public final String m_x_R2() {
        return this.version;
    }

    public final int m_h_R1() {
        return this.downloadCount;
    }

    public final long m_x_R3() {
        return this.date;
    }

    public static /* synthetic */ ak h(ak ak2, long l2, int n2, String string, String string2, long l3, int n3, Long l4, int n4, Object object) {
        if ((n4 & 1) != 0) {
            l2 = ak2.id;
        }
        if ((n4 & 2) != 0) {
            n2 = ak2.productId;
        }
        if ((n4 & 4) != 0) {
            string = ak2.version;
        }
        if ((n4 & 8) != 0) {
            string2 = ak2.description;
        }
        if ((n4 & 0x10) != 0) {
            l3 = ak2.date;
        }
        if ((n4 & 0x20) != 0) {
            n3 = ak2.downloadCount;
        }
        if ((n4 & 0x40) != 0) {
            l4 = ak2.file;
        }
        return ak2.m_h_R1(l2, n2, string, string2, l3, n3, l4);
    }

    public final long m_h_R2() {
        return this.id;
    }

    @NotNull
    public final ak m_h_R1(long l2, int n2, @NotNull String string, @NotNull String string2, long l3, int n3, @Nullable Long l4) {
        return new ak(l2, n2, string, string2, l3, n3, l4);
    }

    @NotNull
    public final String m_h_R3() {
        return this.version;
    }
}

