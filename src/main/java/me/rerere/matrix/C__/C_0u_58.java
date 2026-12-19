/*
 * Decompiled with CFR 0.152.
 */
package me.rerere.matrix.C__;

import me.rerere.matrix.C__.C_0j_47;

public final class C_0u_58 {
    public static final /* synthetic */ int[] fd_6_149;
    private static String[] fd_2_150;

    static {
        if (C_0u_58.m_6_549() != null) {
            C_0u_58.m_6_548(new String[3]);
        }
        int[] nArray = new int[C_0j_47.values().length];
        try {
            nArray[C_0j_47.radius.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[C_0j_47.damage.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[C_0j_47.length.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fd_6_149 = nArray;
    }

    public static void m_6_548(String[] stringArray) {
        fd_2_150 = stringArray;
    }

    public static String[] m_6_549() {
        return fd_2_150;
    }
}

