/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.inventory.ClickType
 */
package me.rerere.matrix.C__;

import org.bukkit.event.inventory.ClickType;

public final class C_6A_254 {
    public static final /* synthetic */ int[] fd_6_993;
    private static int[] fd_2_994;

    static {
        if (C_6A_254.m_6_2072() == null) {
            C_6A_254.m_6_2071(new int[4]);
        }
        int[] nArray = new int[ClickType.values().length];
        try {
            nArray[ClickType.LEFT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[ClickType.RIGHT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fd_6_993 = nArray;
    }

    public static void m_6_2071(int[] nArray) {
        fd_2_994 = nArray;
    }

    public static int[] m_6_2072() {
        return fd_2_994;
    }
}

