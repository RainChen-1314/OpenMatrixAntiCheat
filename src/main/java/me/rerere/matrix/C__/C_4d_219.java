/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.kotlin.enums.EnumEntries
 *  me.rerere.matrix.thirdparty.kotlin.enums.EnumEntriesKt
 */
package me.rerere.matrix.C__;

import me.rerere.matrix._.ls;
import me.rerere.matrix.api.HackType;
import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntries;
import me.rerere.matrix.thirdparty.kotlin.enums.EnumEntriesKt;

public final class C_4d_219 {
    public static final /* synthetic */ EnumEntries fd_6_835;
    private static boolean fd_2_836;

    static {
        if (C_4d_219.m_6_1876()) {
            C_4d_219.m_6_1875(true);
        }
        fd_6_835 = EnumEntriesKt.enumEntries((Enum[])HackType.values());
    }

    public static void m_6_1875(boolean bl) {
        fd_2_836 = bl;
    }

    public static boolean m_6_1876() {
        return fd_2_836;
    }

    public static boolean m_2_1877() {
        boolean bl = C_4d_219.m_6_1876();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (ls ls2) {
            throw C_4d_219.a(ls2);
        }
        return false;
    }

    private static ls a(ls ls2) {
        return ls2;
    }
}

