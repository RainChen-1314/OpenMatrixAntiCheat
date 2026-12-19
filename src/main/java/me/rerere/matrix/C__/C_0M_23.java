/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.kotlin.enums.EnumEntries
 *  me.rerere.matrix.thirdparty.kotlin.enums.EnumEntriesKt
 *  org.bukkit.entity.EntityType
 */
package me.rerere.matrix.C__;

import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntries;
import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntriesKt;
import org.bukkit.entity.EntityType;

public final class C_0M_23 {
    public static final /* synthetic */ EnumEntries fd_6_75;
    private static int[] fd_2_76;

    static {
        if (C_0M_23.m_6_273() == null) {
            C_0M_23.m_6_272(new int[2]);
        }
        fd_6_75 = EnumEntriesKt.enumEntries((Enum[])((Enum[])EntityType.values()));
    }

    public static void m_6_272(int[] nArray) {
        fd_2_76 = nArray;
    }

    public static int[] m_6_273() {
        return fd_2_76;
    }
}

