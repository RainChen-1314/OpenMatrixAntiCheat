/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.particle.type.ParticleType
 *  me.rerere.matrix.thirdparty.kotlin.ranges.ClosedRange
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  org.bukkit.entity.Player
 */
package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix.C__.C_13_68;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.particle.type.ParticleType;
import me.rerere.matrix.thirdparty.kotlin.ranges.ClosedRange;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public final class C_1v_109 {
    private static boolean fd_6_326;
    private static final long a;

    /*
     * Exception decompiling
     */
    public static final void m_6_937(@NotNull sb var0, @NotNull Player var1_1, @NotNull ParticleType var2_2, double var3_3, long var5_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[DOLOOP], 5[DOLOOP]], but top level block is 7[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static /* synthetic */ void m_6_R0(Object[] objectArray) {
        sb sb2 = (sb)objectArray[0];
        long l2 = (Long)objectArray[1];
        Player player = (Player)objectArray[2];
        ParticleType particleType = (ParticleType)objectArray[3];
        double d = (Double)objectArray[4];
        int n2 = (Integer)objectArray[5];
        Object object = objectArray[6];
        long l3 = (l2 = a ^ l2) ^ 0x65ACA06954D2L;
        if ((n2 & 4) != 0) {
            d = 0.1;
        }
        C_1v_109.m_6_937(sb2, player, particleType, d, l3);
    }

    private static final /* synthetic */ Iterable m_6_R1(Object[] objectArray) {
        ClosedRange closedRange = (ClosedRange)objectArray[0];
        double d = (Double)objectArray[1];
        return new C_13_68(closedRange, d);
    }

    public static void m_6_940(boolean bl) {
        fd_6_326 = bl;
    }

    public static boolean m_6_941() {
        return fd_6_326;
    }

    public static boolean m_2_942() {
        boolean bl = C_1v_109.m_6_941();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (ls ls2) {
            throw C_1v_109.a(ls2);
        }
        return false;
    }

    static {
        a = aq.a(366907902678008331L, -1801049738533258626L, MethodHandles.lookup().lookupClass()).a(154790536386814L);
        if (C_1v_109.m_6_941()) {
            C_1v_109.m_6_940(true);
        }
    }

    private static ls a(ls ls2) {
        return ls2;
    }
}

