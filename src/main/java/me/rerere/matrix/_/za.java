/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Pose
 */
package me.rerere.matrix._;

import org.bukkit.entity.Pose;

public class za {
    public static final /* synthetic */ int[] threshold;
    private static int[] fd_6_1799;

    static {
        if (za.m_6_3831() == null) {
            za.m_6_3830(new int[5]);
        }
        threshold = new int[Pose.values().length];
        try {
            za.threshold[Pose.SNEAKING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            za.threshold[Pose.SWIMMING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }

    public static void m_6_3830(int[] nArray) {
        fd_6_1799 = nArray;
    }

    public static int[] m_6_3831() {
        return fd_6_1799;
    }
}

