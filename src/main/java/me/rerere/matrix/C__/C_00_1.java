/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.kotlin.jvm.internal.DefaultConstructorMarker
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 */
package me.rerere.matrix.C__;

import java.util.Map;
import me.rerere.matrix.C__.C_2z_176;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.DefaultConstructorMarker;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_00_1
implements C_2z_176 {
    @NotNull
    private final String fd_0_29;
    private final long fd_6_30;
    private final long fd_5_31;
    @NotNull
    private final String fd_4_32;
    @NotNull
    private final Map fd_1_33;
    private static int[] fd_2_34;

    @Override
    @NotNull
    public String m_6_R0(Object[] objectArray) {
        return this.fd_4_32;
    }

    @Override
    @NotNull
    public Map m_6_R1(Object[] objectArray) {
        return this.fd_1_33;
    }

    public /* synthetic */ C_00_1(String string, long l2, long l3, String string2, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(string, l2, l3, string2, map);
    }

    private /* synthetic */ C_00_1(String string, long l2, long l3, String string2, Map map) {
        this.fd_0_29 = string;
        this.fd_6_30 = l2;
        this.fd_5_31 = l3;
        this.fd_4_32 = string2;
        this.fd_1_33 = map;
    }

    @Override
    public long m_6_R2(Object[] objectArray) {
        return this.fd_5_31;
    }

    @Override
    @NotNull
    public String m_2_R0(Object[] objectArray) {
        return this.fd_0_29;
    }

    @Override
    public long m_2_R1(Object[] objectArray) {
        return this.fd_6_30;
    }

    public static void m_6_64(int[] nArray) {
        fd_2_34 = nArray;
    }

    public static int[] m_6_65() {
        return fd_2_34;
    }

    static {
        if (C_00_1.m_6_65() != null) {
            C_00_1.m_6_64(new int[1]);
        }
    }
}

