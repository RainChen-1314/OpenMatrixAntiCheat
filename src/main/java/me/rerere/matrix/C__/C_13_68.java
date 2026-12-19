/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function2
 *  me.rerere.matrix.thirdparty.kotlin.jvm.internal.markers.KMappedMarker
 *  me.rerere.matrix.thirdparty.kotlin.ranges.ClosedRange
 *  me.rerere.matrix.thirdparty.kotlin.sequences.SequencesKt
 */
package me.rerere.matrix.C__;

import java.util.Iterator;
import me.rerere.matrix.C__.C_1R_86;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function2;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.markers.KMappedMarker;
import me.rerere.matrix.thirdparty.kotlin.ranges.ClosedRange;
import me.rerere.matrix.thirdparty.kotlin.sequences.SequencesKt;

public final class C_13_68
implements Iterable,
KMappedMarker {
    public final /* synthetic */ ClosedRange fd_6_176;
    public final /* synthetic */ double fd_2_177;

    public C_13_68(ClosedRange closedRange, double d) {
        this.fd_6_176 = closedRange;
        this.fd_2_177 = d;
    }

    public Iterator iterator() {
        return SequencesKt.iterator((Function2)new C_1R_86(this.fd_6_176, this.fd_2_177, null));
    }
}

