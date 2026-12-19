/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketListenerAbstract
 *  me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent
 *  me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType$Play$Server
 *  me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics
 *  org.bukkit.entity.Player
 */
package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketListenerAbstract;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketSendEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import org.bukkit.entity.Player;

public final class C_6I_262
extends PacketListenerAbstract {
    public final /* synthetic */ Player fd_6_1011;
    private static String[] fd_2_1012;
    private static final long a;

    public void onPacketSend(PacketSendEvent packetSendEvent) {
        block9: {
            PacketSendEvent packetSendEvent2;
            block10: {
                int n2;
                block8: {
                    long l2 = a ^ 0x9600F97CBCEL;
                    n2 = sb.m_6_3533();
                    try {
                        try {
                            packetSendEvent2 = packetSendEvent;
                            if (n2 != 0) break block8;
                            if (!Intrinsics.areEqual((Object)packetSendEvent2.getPlayer(), (Object)this.fd_6_1011)) break block9;
                        }
                        catch (ls ls2) {
                            throw C_6I_262.a(ls2);
                        }
                        packetSendEvent2 = packetSendEvent;
                    }
                    catch (ls ls3) {
                        throw C_6I_262.a(ls3);
                    }
                }
                try {
                    try {
                        if (n2 != 0) break block10;
                        if (packetSendEvent2.getPacketType() == PacketType.Play.Server.KEEP_ALIVE) break block9;
                    }
                    catch (ls ls4) {
                        throw C_6I_262.a(ls4);
                    }
                    packetSendEvent2 = packetSendEvent;
                }
                catch (ls ls5) {
                    throw C_6I_262.a(ls5);
                }
            }
            packetSendEvent2.setCancelled(true);
        }
    }

    public C_6I_262(Player player) {
        this.fd_6_1011 = player;
    }

    public static void m_6_2113(String[] stringArray) {
        fd_2_1012 = stringArray;
    }

    public static String[] m_6_2114() {
        return fd_2_1012;
    }

    static {
        a = aq.a(-4663857499530563747L, -3714122442488673099L, MethodHandles.lookup().lookupClass()).a(153081212006069L);
        if (C_6I_262.m_6_2114() == null) {
            C_6I_262.m_6_2113(new String[4]);
        }
    }

    private static ls a(ls ls2) {
        return ls2;
    }
}

