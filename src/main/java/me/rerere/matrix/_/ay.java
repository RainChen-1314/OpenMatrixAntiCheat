/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable
 */
package me.rerere.matrix._;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class ay {
    private final float dPitch;
    private final boolean attack;
    private final float dYaw;
    private final double dx;
    private final float yaw;
    private final double dz;
    private final double dy;
    private final float aPitch;
    private final float pitch;
    private final float aYaw;
    private final double rx;
    private final double rz;

    public final double m_v_R0() {
        return this.rx;
    }

    public final float f() {
        return this.aPitch;
    }

    public final double m_n_R0() {
        return this.rz;
    }

    private static /* synthetic */ String m_h_R0(float f, float f2, float f3, float f4, float f5, float f6, double d, double d2, double d3, double d4, double d5, boolean bl) {
        return "SampleTick(yaw=" + f + ", pitch=" + f2 + ", dYaw=" + f3 + ", dPitch=" + f4 + ", aYaw=" + f5 + ", aPitch=" + f6 + ", dx=" + d + ", dy=" + d2 + ", dz=" + d3 + ", rx=" + d4 + ", rz=" + d5 + ", attack=" + bl + ")";
    }

    public final float a() {
        return this.dPitch;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ay)) {
            return false;
        }
        ay ay2 = (ay)object;
        if (Float.compare(this.yaw, ay2.yaw) != 0) {
            return false;
        }
        if (Float.compare(this.pitch, ay2.pitch) != 0) {
            return false;
        }
        if (Float.compare(this.dYaw, ay2.dYaw) != 0) {
            return false;
        }
        if (Float.compare(this.dPitch, ay2.dPitch) != 0) {
            return false;
        }
        if (Float.compare(this.aYaw, ay2.aYaw) != 0) {
            return false;
        }
        if (Float.compare(this.aPitch, ay2.aPitch) != 0) {
            return false;
        }
        if (Double.compare(this.dx, ay2.dx) != 0) {
            return false;
        }
        if (Double.compare(this.dy, ay2.dy) != 0) {
            return false;
        }
        if (Double.compare(this.dz, ay2.dz) != 0) {
            return false;
        }
        if (Double.compare(this.rx, ay2.rx) != 0) {
            return false;
        }
        if (Double.compare(this.rz, ay2.rz) != 0) {
            return false;
        }
        return this.attack == ay2.attack;
    }

    public static /* synthetic */ ay h(ay ay2, float f, float f2, float f3, float f4, float f5, float f6, double d, double d2, double d3, double d4, double d5, boolean bl, int n2, Object object) {
        if ((n2 & 1) != 0) {
            f = ay2.yaw;
        }
        if ((n2 & 2) != 0) {
            f2 = ay2.pitch;
        }
        if ((n2 & 4) != 0) {
            f3 = ay2.dYaw;
        }
        if ((n2 & 8) != 0) {
            f4 = ay2.dPitch;
        }
        if ((n2 & 0x10) != 0) {
            f5 = ay2.aYaw;
        }
        if ((n2 & 0x20) != 0) {
            f6 = ay2.aPitch;
        }
        if ((n2 & 0x40) != 0) {
            d = ay2.dx;
        }
        if ((n2 & 0x80) != 0) {
            d2 = ay2.dy;
        }
        if ((n2 & 0x100) != 0) {
            d3 = ay2.dz;
        }
        if ((n2 & 0x200) != 0) {
            d4 = ay2.rx;
        }
        if ((n2 & 0x400) != 0) {
            d5 = ay2.rz;
        }
        if ((n2 & 0x800) != 0) {
            bl = ay2.attack;
        }
        return ay2.m_h_R1(f, f2, f3, f4, f5, f6, d, d2, d3, d4, d5, bl);
    }

    public final double m_w_R0() {
        return this.dz;
    }

    public int hashCode() {
        int n2 = Float.hashCode(this.yaw);
        n2 = n2 * 31 + Float.hashCode(this.pitch);
        n2 = n2 * 31 + Float.hashCode(this.dYaw);
        n2 = n2 * 31 + Float.hashCode(this.dPitch);
        n2 = n2 * 31 + Float.hashCode(this.aYaw);
        n2 = n2 * 31 + Float.hashCode(this.aPitch);
        n2 = n2 * 31 + Double.hashCode(this.dx);
        n2 = n2 * 31 + Double.hashCode(this.dy);
        n2 = n2 * 31 + Double.hashCode(this.dz);
        n2 = n2 * 31 + Double.hashCode(this.rx);
        n2 = n2 * 31 + Double.hashCode(this.rz);
        n2 = n2 * 31 + Boolean.hashCode(this.attack);
        return n2;
    }

    public final float m_v_R1() {
        return this.dPitch;
    }

    public final float m_n_R1() {
        return this.pitch;
    }

    @NotNull
    public String toString() {
        return ay.m_h_R0(this.yaw, this.pitch, this.dYaw, this.dPitch, this.aYaw, this.aPitch, this.dx, this.dy, this.dz, this.rx, this.rz, this.attack);
    }

    public final float m_w_R1() {
        return this.dYaw;
    }

    public final float m_u_R0() {
        return this.yaw;
    }

    public final double m_u_R1() {
        return this.dy;
    }

    public final float m_y_R0() {
        return this.yaw;
    }

    public final float m_o_R0() {
        return this.dYaw;
    }

    public final double m_y_R1() {
        return this.rz;
    }

    public ay(float f, float f2, float f3, float f4, float f5, float f6, double d, double d2, double d3, double d4, double d5, boolean bl) {
        this.yaw = f;
        this.pitch = f2;
        this.dYaw = f3;
        this.dPitch = f4;
        this.aYaw = f5;
        this.aPitch = f6;
        this.dx = d;
        this.dy = d2;
        this.dz = d3;
        this.rx = d4;
        this.rz = d5;
        this.attack = bl;
    }

    public final double m_o_R1() {
        return this.dx;
    }

    public final double m_t_R0() {
        return this.dx;
    }

    public final boolean m_x_R0() {
        return this.attack;
    }

    public final double m_z_R0() {
        return this.dy;
    }

    public final float m_t_R1() {
        return this.aYaw;
    }

    @NotNull
    public final ay m_h_R1(float f, float f2, float f3, float f4, float f5, float f6, double d, double d2, double d3, double d4, double d5, boolean bl) {
        return new ay(f, f2, f3, f4, f5, f6, d, d2, d3, d4, d5, bl);
    }

    public final float m_z_R1() {
        return this.aYaw;
    }

    public final boolean m_h_R0() {
        return this.attack;
    }

    public final float m_x_R1() {
        return this.pitch;
    }

    public final double m_x_R2() {
        return this.dz;
    }

    public final double m_h_R1() {
        return this.rx;
    }

    public final float m_h_R2() {
        return this.aPitch;
    }
}

