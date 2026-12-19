/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.block.data.Waterlogged
 */
package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import me.rerere.matrix.C__.C_17_71;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.w;
import me.rerere.matrix._.wm;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Waterlogged;

public class ja {
    private static final Set fd_9_1414;
    private static final Set fd_5_1415;
    private static final Material fd_4_1416;
    private static final Set fd_6g_1417;
    public static final Set fd_6x_1418;
    private static final Set fd_3_1419;
    private static final Set fd_6C_1420;
    public static final Set health;
    private static Material fd_8_1421;
    private static final Set fd_6_1422;
    private static final Set fd_6i_1423;
    private static final Set fd_7_1424;
    private static final Set fd_6y_1425;
    public static final Material fd_2_1426;
    private static final Set fd_0_1427;
    public static final Material fd_1_1428;
    private static final long a;

    public static boolean m_0_2871(Object[] objectArray) {
        Block block = (Block)objectArray[0];
        return fd_6y_1425.contains(rb.h(block));
    }

    public static Material x() {
        if (w.x(w.weight)) {
            return Material.COBWEB;
        }
        return fd_8_1421;
    }

    public static boolean m_3_2872(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_6C_1420.contains(material);
    }

    public static Optional h(String string) {
        Material material = null;
        try {
            material = Material.valueOf((String)string);
        }
        catch (Exception exception) {
            for (Material material2 : Material.values()) {
                String string2 = material2.name();
                if (string2.startsWith("LEGACY_") || !string2.equalsIgnoreCase(string)) continue;
                material = material2;
                break;
            }
        }
        return Optional.ofNullable(material);
    }

    public static boolean m_4_2875(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_6g_1417.contains(material);
    }

    public static boolean m_6J_2876(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_6i_1423.contains(material);
    }

    public static boolean m_9_2879(Object[] objectArray) {
        Block block = (Block)objectArray[0];
        return ja.n(rb.h(block));
    }

    public static Material m_6_R0(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = (String)objectArray[1];
        if (w.z(w.weight)) {
            return Material.valueOf((String)string);
        }
        return Material.valueOf((String)string2);
    }

    public static Set m_6_R1(Object[] objectArray) {
        return fd_7_1424;
    }

    public static boolean m_6o_2883(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        if (w.x(w.weight)) {
            return material == Material.COBWEB;
        }
        return material == fd_8_1421;
    }

    public static boolean m_6f_2886(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_5_1415.contains(material);
    }

    private static /* synthetic */ boolean m_6_R2(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return material == Material.GRASS_BLOCK || material == Material.SAND || material == Material.STONE || material == Material.NETHERRACK || material == Material.END_STONE;
    }

    public static boolean n(Material material) {
        if (w.z(w.weight)) {
            return material == Material.AIR;
        }
        return material == Material.AIR || material == Material.CAVE_AIR || material == Material.VOID_AIR;
    }

    public static boolean m_6A_2888(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_6_1422.contains(material);
    }

    public static boolean m_5_2889(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_9_1414.contains(material);
    }

    public static boolean y(Material material) {
        return fd_3_1419.contains(material);
    }

    public static boolean h(Block block, Material material) {
        long l2 = a ^ 0x71D86C439F43L;
        long l3 = l2 ^ 0x6646FB441766L;
        if (w.z(w.weight)) {
            return fd_6y_1425.contains(material);
        }
        if (ja.m_6_R2(new Object[]{material})) {
            return false;
        }
        BlockData blockData = rb.m_6_3401(l3, block);
        return ja.m_0_2871(new Object[]{block}) || blockData instanceof Waterlogged && ((Waterlogged)blockData).isWaterlogged() || material == Material.SEAGRASS || material == Material.BUBBLE_COLUMN || material == Material.TALL_SEAGRASS || material == Material.KELP || material == Material.KELP_PLANT;
    }

    static {
        a = aq.a(-8569724486223238065L, 2478292806484240540L, MethodHandles.lookup().lookupClass()).a(281417386538041L);
        long l2 = a ^ 0x41819EC2E88AL;
        long l3 = l2 ^ 0x283892ECF28BL;
        long l4 = l3 >>> 8;
        int n2 = (int)(l3 << 56 >>> 56);
        Object[] objectArray = new Object[2];
        objectArray[1] = "CARROT_ON_A_STICK";
        objectArray[0] = "CARROT_STICK";
        fd_2_1426 = ja.m_6_R0(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "LILY_PAD";
        objectArray2[0] = "WATER_LILY";
        fd_1_1428 = ja.m_6_R0(objectArray2);
        fd_0_1427 = wm.m_6_3732(Stream.of(Material.values()).filter(material -> !material.name().startsWith("LEGACY_")).filter(material -> material.name().contains("SLAB") || material.name().contains("STEP")).collect(Collectors.toSet()), l4, (byte)n2);
        fd_3_1419 = wm.m_6_3732(Stream.of(Material.values()).filter(material -> !material.name().startsWith("LEGACY_")).filter(material -> material.name().contains("ICE")).collect(Collectors.toSet()), l4, (byte)n2);
        fd_6C_1420 = wm.m_6_3732(Stream.of(Material.values()).filter(material -> !material.name().startsWith("LEGACY_")).filter(material -> material.name().contains("BOAT")).collect(Collectors.toSet()), l4, (byte)n2);
        health = wm.m_6_3732(Stream.of(Material.values()).filter(material -> material.name().endsWith("_SPEAR")).collect(Collectors.toSet()), l4, (byte)n2);
        fd_6y_1425 = w.z(w.weight) ? EnumSet.copyOf(C_17_71.m_6_R1(new Object[]{new Material[]{Material.valueOf((String)"STATIONARY_WATER"), Material.WATER, Material.valueOf((String)"STATIONARY_LAVA"), Material.LAVA}})) : EnumSet.copyOf(C_17_71.m_6_R1(new Object[]{new Material[]{Material.WATER, Material.LAVA}}));
        fd_9_1414 = w.z(w.weight) ? EnumSet.of(Material.valueOf((String)"TRAP_DOOR"), Material.valueOf((String)"IRON_TRAPDOOR")) : EnumSet.copyOf(Arrays.stream(Material.values()).filter(material -> !material.name().startsWith("LEGACY_") && material.name().endsWith("TRAPDOOR")).collect(Collectors.toSet()));
        if (w.z(w.weight)) {
            fd_8_1421 = Material.valueOf((String)"WEB");
        }
        ArrayList<Material> arrayList = new ArrayList<Material>();
        ArrayList<Material> arrayList2 = new ArrayList<Material>();
        ArrayList<Material> arrayList3 = new ArrayList<Material>();
        ArrayList<Material> arrayList4 = new ArrayList<Material>();
        ArrayList<Material> arrayList5 = new ArrayList<Material>();
        ArrayList<Material> arrayList6 = new ArrayList<Material>();
        arrayList3.add(Material.SNOW);
        if (w.z(w.weight)) {
            arrayList3.add(Material.valueOf((String)"CAKE_BLOCK"));
        } else {
            arrayList3.add(Material.CAKE);
        }
        if (w.z(w.weight)) {
            arrayList5.add(Material.valueOf((String)"BED_BLOCK"));
        }
        for (Material material2 : Material.values()) {
            if (material2.name().startsWith("LEGACY_")) continue;
            if (material2.name().contains("SHULKER_BOX")) {
                arrayList6.add(material2);
            }
            if (w.x(w.weight) && material2.name().endsWith("_BED")) {
                arrayList5.add(material2);
            }
            if (material2.name().contains("SIGN")) {
                arrayList4.add(material2);
            }
            if (material2.name().endsWith("STAIRS")) {
                arrayList3.add(material2);
            }
            if (material2.name().endsWith("SLAB")) {
                arrayList3.add(material2);
            }
            if (material2.name().endsWith("SKULL")) {
                arrayList3.add(material2);
            }
            if (w.z(w.weight)) {
                if (material2.name().endsWith("FENCE") || material2.name().toLowerCase().contains("fence")) {
                    arrayList.add(material2);
                }
                if (material2.name().endsWith("_WALL")) {
                    arrayList.add(material2);
                }
                if (material2.name().startsWith("PISTON")) {
                    arrayList2.add(material2);
                }
                if (material2.name().endsWith("STEP")) {
                    arrayList3.add(material2);
                }
                arrayList3.add(Material.valueOf((String)"BED_BLOCK"));
                continue;
            }
            if (material2.name().endsWith("FENCE") || material2.name().toLowerCase().contains("fence")) {
                arrayList.add(material2);
            }
            if (material2.name().endsWith("_WALL")) {
                arrayList.add(material2);
            }
            if (material2.name().endsWith("PISTON")) {
                arrayList2.add(material2);
            }
            if (!material2.name().endsWith("BED")) continue;
            arrayList3.add(material2);
        }
        fd_6i_1423 = wm.m_6_3732(arrayList3, l4, (byte)n2);
        fd_6_1422 = wm.m_6_3732(arrayList, l4, (byte)n2);
        fd_5_1415 = wm.m_6_3732(arrayList2, l4, (byte)n2);
        fd_6g_1417 = wm.m_6_3732(arrayList4, l4, (byte)n2);
        fd_6x_1418 = wm.m_6_3732(arrayList5, l4, (byte)n2);
        fd_7_1424 = wm.m_6_3732(arrayList6, l4, (byte)n2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "SPAWNER";
        objectArray3[0] = "MOB_SPAWNER";
        fd_4_1416 = ja.m_6_R0(objectArray3);
    }

    public static Material m_2_R0(Object[] objectArray) {
        return fd_4_1416;
    }

    public static boolean m_6n_2893(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_7_1424.contains(material);
    }

    public static boolean m_2_R1(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_6y_1425.contains(material);
    }

    public static boolean m_1_2894(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_0_1427.contains(material);
    }

    public static boolean m_8_2895(@NotNull Block block, long l2) {
        long l3 = (l2 = a ^ l2) ^ 0x4B8FB2EED76BL;
        if (w.z(w.weight)) {
            return ja.m_0_2871(new Object[]{block});
        }
        BlockData blockData = rb.m_6_3401(l3, block);
        Material material = rb.h(block);
        return ja.m_0_2871(new Object[]{block}) || blockData instanceof Waterlogged && ((Waterlogged)blockData).isWaterlogged() || material == Material.SEAGRASS || material == Material.BUBBLE_COLUMN || material == Material.TALL_SEAGRASS || material == Material.KELP || material == Material.KELP_PLANT;
    }

    public static boolean m_7_2896(Object[] objectArray) {
        Material material = (Material)objectArray[0];
        return fd_6x_1418.contains(material);
    }
}

