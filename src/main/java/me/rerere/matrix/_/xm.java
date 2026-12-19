package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_03_4;
import me.rerere.matrix.C__.C_07_8;
import me.rerere.matrix.C__.C_08_9;
import me.rerere.matrix.C__.C_0C_13;
import me.rerere.matrix.C__.C_0H_18;
import me.rerere.matrix.C__.C_0J_20;
import me.rerere.matrix.C__.C_0L_22;
import me.rerere.matrix.C__.C_0O_25;
import me.rerere.matrix.C__.C_0Q_27;
import me.rerere.matrix.C__.C_0R_28;
import me.rerere.matrix.C__.C_0S_29;
import me.rerere.matrix.C__.C_0V_32;
import me.rerere.matrix.C__.C_0Z_36;
import me.rerere.matrix.C__.C_0f_43;
import me.rerere.matrix.C__.C_0l_49;
import me.rerere.matrix.C__.C_0s_56;
import me.rerere.matrix.C__.C_0t_57;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class xm implements CommandExecutor, TabCompleter {
   @NotNull
   private final List fd_2_1788;
   public static String width;
   public static String radius;
   private static final int fd_0_1789;
   public static String threshold;
   private static String fd_6_1790;
   private static final long a = aq.a(8214120980158107539L, 1844345522384598836L, MethodHandles.lookup().lookupClass()).a(199005483361372L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[17];
   private static final String[] f = new String[17];

   public List onTabComplete(@NotNull CommandSender param1, @NotNull Command param2, @NotNull String param3, String[] param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/xm.a J
      // 003: ldc2_w 73238182731141
      // 006: lxor
      // 007: lstore 5
      // 009: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 00c: istore 7
      // 00e: aload 4
      // 010: arraylength
      // 011: iload 7
      // 013: ifeq 046
      // 016: ifne 043
      // 019: goto 020
      // 01c: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01f: athrow
      // 020: aload 0
      // 021: getfield me/rerere/matrix/_/xm.fd_2_1788 Ljava/util/List;
      // 024: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 029: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, me/rerere/matrix/C__/C_0n_51.m_4_471 ()Ljava/lang/String;, (Lme/rerere/matrix/C__/C_0n_51;)Ljava/lang/String; ]
      // 02e: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 033: invokestatic java/util/stream/Collectors.toList ()Ljava/util/stream/Collector;
      // 036: invokeinterface java/util/stream/Stream.collect (Ljava/util/stream/Collector;)Ljava/lang/Object; 2
      // 03b: checkcast java/util/List
      // 03e: areturn
      // 03f: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 042: athrow
      // 043: aload 4
      // 045: arraylength
      // 046: bipush 1
      // 047: iload 7
      // 049: ifeq 0f8
      // 04c: if_icmpne 0f4
      // 04f: goto 056
      // 052: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 055: athrow
      // 056: aload 0
      // 057: getfield me/rerere/matrix/_/xm.fd_2_1788 Ljava/util/List;
      // 05a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 05f: astore 8
      // 061: aload 8
      // 063: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 068: ifeq 0d5
      // 06b: aload 8
      // 06d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 072: checkcast me/rerere/matrix/C__/C_0n_51
      // 075: astore 9
      // 077: aload 9
      // 079: invokevirtual me/rerere/matrix/C__/C_0n_51.m_4_471 ()Ljava/lang/String;
      // 07c: iload 7
      // 07e: ifeq 0f0
      // 081: aload 4
      // 083: bipush 0
      // 084: aaload
      // 085: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 088: iload 7
      // 08a: ifeq 0bd
      // 08d: goto 094
      // 090: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 093: athrow
      // 094: ifeq 0d0
      // 097: goto 09e
      // 09a: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09d: athrow
      // 09e: aload 9
      // 0a0: invokevirtual me/rerere/matrix/C__/C_0n_51.m_4_471 ()Ljava/lang/String;
      // 0a3: iload 7
      // 0a5: ifeq 0cc
      // 0a8: goto 0af
      // 0ab: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ae: athrow
      // 0af: aload 4
      // 0b1: bipush 0
      // 0b2: aaload
      // 0b3: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0b6: goto 0bd
      // 0b9: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bc: athrow
      // 0bd: ifne 0d0
      // 0c0: aload 9
      // 0c2: invokevirtual me/rerere/matrix/C__/C_0n_51.m_4_471 ()Ljava/lang/String;
      // 0c5: goto 0cc
      // 0c8: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0cb: athrow
      // 0cc: invokestatic java/util/Collections.singletonList (Ljava/lang/Object;)Ljava/util/List;
      // 0cf: areturn
      // 0d0: iload 7
      // 0d2: ifne 061
      // 0d5: aload 0
      // 0d6: getfield me/rerere/matrix/_/xm.fd_2_1788 Ljava/util/List;
      // 0d9: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 0de: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, me/rerere/matrix/C__/C_0n_51.m_4_471 ()Ljava/lang/String;, (Lme/rerere/matrix/C__/C_0n_51;)Ljava/lang/String; ]
      // 0e3: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 0e8: invokestatic java/util/stream/Collectors.toList ()Ljava/util/stream/Collector;
      // 0eb: invokeinterface java/util/stream/Stream.collect (Ljava/util/stream/Collector;)Ljava/lang/Object; 2
      // 0f0: checkcast java/util/List
      // 0f3: areturn
      // 0f4: aload 4
      // 0f6: arraylength
      // 0f7: bipush 2
      // 0f8: if_icmpne 14d
      // 0fb: aload 0
      // 0fc: getfield me/rerere/matrix/_/xm.fd_2_1788 Ljava/util/List;
      // 0ff: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 104: astore 8
      // 106: aload 8
      // 108: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 10d: ifeq 14d
      // 110: aload 8
      // 112: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 117: checkcast me/rerere/matrix/C__/C_0n_51
      // 11a: astore 9
      // 11c: aload 9
      // 11e: iload 7
      // 120: ifeq 140
      // 123: invokevirtual me/rerere/matrix/C__/C_0n_51.m_4_471 ()Ljava/lang/String;
      // 126: aload 4
      // 128: bipush 0
      // 129: aaload
      // 12a: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 12d: ifeq 148
      // 130: goto 137
      // 133: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 136: athrow
      // 137: aload 9
      // 139: goto 140
      // 13c: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13f: athrow
      // 140: bipush 0
      // 141: anewarray 4
      // 144: invokevirtual me/rerere/matrix/C__/C_0n_51.m_6_R3 ([Ljava/lang/Object;)Ljava/util/List;
      // 147: areturn
      // 148: iload 7
      // 14a: ifne 106
      // 14d: aconst_null
      // 14e: areturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (10 -> 23): 23 me/rerere/matrix/_/ls
      // try (27 -> 31): 32 me/rerere/matrix/_/ls
      // try (45 -> 55): 56 me/rerere/matrix/_/ls
      // try (49 -> 59): 60 me/rerere/matrix/_/ls
      // try (58 -> 66): 67 me/rerere/matrix/_/ls
      // try (62 -> 73): 74 me/rerere/matrix/_/ls
      // try (76 -> 79): 80 me/rerere/matrix/_/ls
      // try (110 -> 119): 120 me/rerere/matrix/_/ls
      // try (113 -> 123): 124 me/rerere/matrix/_/ls
   }

   public void m_0_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      b(this.fd_2_1788, -6425280699197930406L, var2);
      b(this.fd_2_1788, new C_0R_28(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_03_4(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0Q_27(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0J_20(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0s_56(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0O_25(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0L_22(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0Z_36(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0S_29(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_07_8(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0f_43(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0V_32(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new kl(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_08_9(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0C_13(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0H_18(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0l_49(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new rj(), -6425676819572188090L, var2);
      b(this.fd_2_1788, new C_0t_57(), -6425676819572188090L, var2);
   }

   public boolean onCommand(@NotNull CommandSender param1, @NotNull Command param2, @NotNull String param3, String[] param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/xm.a J
      // 003: ldc2_w 130829016234505
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 58284220699007
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 110852383660613
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 114812173374892
      // 01d: lxor
      // 01e: lstore 11
      // 020: dup2
      // 021: ldc2_w 106007467045837
      // 024: lxor
      // 025: lstore 13
      // 027: pop2
      // 028: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 02b: istore 15
      // 02d: aload 1
      // 02e: instanceof org/bukkit/entity/Player
      // 031: iload 15
      // 033: ifne 0fc
      // 036: ifeq 0f9
      // 039: goto 040
      // 03c: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03f: athrow
      // 040: aload 1
      // 041: checkcast org/bukkit/entity/Player
      // 044: sipush 19740
      // 047: ldc2_w 7150856741195270057
      // 04a: lload 5
      // 04c: lxor
      // 04d: invokedynamic m (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/xm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: invokestatic me/rerere/matrix/_/qn.m_2_3364 (Lorg/bukkit/entity/Player;Ljava/lang/String;)Z
      // 055: iload 15
      // 057: ifne 0fc
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 060: athrow
      // 061: ifne 0f9
      // 064: goto 06b
      // 067: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 06a: athrow
      // 06b: aload 1
      // 06c: ldc_w ""
      // 06f: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 074: aload 1
      // 075: sipush 31678
      // 078: ldc2_w 2295627206708982045
      // 07b: lload 5
      // 07d: lxor
      // 07e: invokedynamic m (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/xm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 088: aload 1
      // 089: sipush 1018
      // 08c: ldc2_w 3812295199962499415
      // 08f: lload 5
      // 091: lxor
      // 092: invokedynamic m (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/xm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 09c: aload 1
      // 09d: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 0a0: invokevirtual me/rerere/matrix/Matrix.getDescription ()Lorg/bukkit/plugin/PluginDescriptionFile;
      // 0a3: invokevirtual org/bukkit/plugin/PluginDescriptionFile.getVersion ()Ljava/lang/String;
      // 0a6: lload 13
      // 0a8: bipush 2
      // 0a9: anewarray 4
      // 0ac: dup_x2
      // 0ad: dup_x2
      // 0ae: pop
      // 0af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b2: bipush 1
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x1
      // 0b6: swap
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: invokestatic me/rerere/matrix/_/xm.m_4_R0 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0bd: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0c2: aload 1
      // 0c3: lload 7
      // 0c5: getstatic me/rerere/matrix/_/xm.radius Ljava/lang/String;
      // 0c8: getstatic me/rerere/matrix/_/xm.threshold Ljava/lang/String;
      // 0cb: bipush 3
      // 0cc: anewarray 4
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 2
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 1
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: invokestatic me/rerere/matrix/_/xm.m_7_3810 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0e5: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0ea: aload 1
      // 0eb: ldc_w ""
      // 0ee: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0f3: bipush 1
      // 0f4: ireturn
      // 0f5: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f8: athrow
      // 0f9: aload 4
      // 0fb: arraylength
      // 0fc: ifne 12b
      // 0ff: aload 0
      // 100: aload 1
      // 101: lload 11
      // 103: aload 4
      // 105: bipush 3
      // 106: anewarray 4
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 2
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x2
      // 10f: dup_x2
      // 110: pop
      // 111: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 114: bipush 1
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: invokevirtual me/rerere/matrix/_/xm.m_4_R1 ([Ljava/lang/Object;)V
      // 11f: iload 15
      // 121: ifeq 152
      // 124: goto 12b
      // 127: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 12a: athrow
      // 12b: aload 0
      // 12c: aload 1
      // 12d: lload 9
      // 12f: aload 4
      // 131: bipush 3
      // 132: anewarray 4
      // 135: dup_x1
      // 136: swap
      // 137: bipush 2
      // 138: swap
      // 139: aastore
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 140: bipush 1
      // 141: swap
      // 142: aastore
      // 143: dup_x1
      // 144: swap
      // 145: bipush 0
      // 146: swap
      // 147: aastore
      // 148: invokevirtual me/rerere/matrix/_/xm.m_6_R0 ([Ljava/lang/Object;)V
      // 14b: goto 152
      // 14e: invokestatic me/rerere/matrix/_/xm.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 151: athrow
      // 152: bipush 1
      // 153: ireturn
      // try (24 -> 29): 30 me/rerere/matrix/_/ls
      // try (28 -> 42): 43 me/rerere/matrix/_/ls
      // try (32 -> 46): 47 me/rerere/matrix/_/ls
      // try (45 -> 117): 117 me/rerere/matrix/_/ls
      // try (121 -> 148): 149 me/rerere/matrix/_/ls
      // try (122 -> 175): 176 me/rerere/matrix/_/ls
   }

   public xm() {
      long var1 = a ^ 112005072519601L;
      long var3 = var1 ^ 56211271526246L;
      super();
      this.fd_2_1788 = new ArrayList();
      this.m_0_R0(new Object[]{var3});
   }

   static {
      a();
      long var7 = a ^ 134566024863255L;
      m_6_3815(null);
      Cipher var9;
      Cipher var10000 = var9 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var10 = 1; var10 < 8; var10++) {
         var10003[var10] = (byte)(var7 << var10 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var16 = new String[34];
      int var14 = 0;
      String var13 = "[UºÌý\u0003zúK\u0001>\u008c~äó|ÒDà\u000bÓÖ\u0015í|õý\u001b =Xz\u000fb4\u001dç\u009e7c \u008e¼Wdò\u0096\u000b_´U;¹yî\u001f\u000fFúßªI*$-U×\u009cÂdàñå\u0010\u0093of~¶Àú1\u0010\u001b6,9\u0089X;\u0018*¶\u001eÈÁ.ô\u009cÿ¹Ðcõí¯úàØª\u008dQ\u009aX\u00910\u00028Ý´\u0004\u0002S0`\u0002<)\u0017»×sw\u008bêÓw&\u0005z3\u0080\bq?(á±ÒÞìØ,\u0083\b\u007f\u0017\u0098\u0094\u000bãrÚY\u0010\u00848²K\u0016\u0012\u0016ñ,\u0099ò\u001eI¦{d \u008945\u0010ß°4â¿ñ\u0097Ì\u00828\u008c\u0093\u0095T?OêEâé#·aé\u0012ø$d\u0018â6çJV\t\u000f\u0086\u009c(ÔU«Í(ÂÄ.ðÌ8Ó¿\u00ad\u0018z7{\u0083\u000bÐÐ²\u001c\u0097r´ÌÝzP\u000eÜ\u0007Å\u001eF\u007fc(åÑAÛç8¦\u0019u]}\u0090b\u001eP±92\u0090\u0083x`²ð\u0004sâ_\u00844\u009cÖæ¨0\u0003uØ\u009c}@\u0084Æø!ïyÔ\u0014Ns\u0081ÅOái]L\u009dÜÄ\u0016ä\bk\u0089Vi¥ºât\u001a?õ£=§\u001aëô\nü\u009bJÕSø½\bG\u001dõòë\u0006\u0095óî7c\u0083\u009es[\u0010ÍNC\u0089\u001e×\u0090\u009fZ\u001e#\u0089åÊNn(/\u0080gG\u0007©_\u001fO\u009bvìÚ\u0010ÇÙ}ò²=\\ s\u0086î®°Ë2]ó¨¯roá9°<_(/\u001f\u00adJ*§\u001e}\u0014\n:¾ðK\f)\u0095\\/yî³Á¶P\u0006&þÙ\u0018Ö.Ü¡HÀ\u009a´DG\u0010K\"6@Ò\u0017\u0018\u0080Ö\u0094ÈWä6±\u00920\u008f¼¤µÂþZ\u0004¼õ\u009ey$®B`¿\u008d»J'\u0017\u0011`\u0006®|V@âë(\u0006\u008fÌiJÕ@ª´~Hº\u009cIñ×@ÒS Ë»XîQ¹Â\u0005Ên41\u000bOFAÌs\u009d\u000bè\u0092\u0004\u008bþ\u0086¹6üQ\u0002·¦ ]5º ·ý÷·¤p\f\u0097\nW(\u009b\u007fÜ8ö.% KÝE&0eïnò²Þµ¢%¾\u0090\u008e\u0007bý7nò\u0095q\u0086© S5K^&àX,½£ØC¤D\u000b!ö\u0014\u000649r!\u0099\u009e\u0010Ü\u009bc\u0099×QN½·\u0013C\u001ef:\b×\u0010\u0016P\u0090»|è]Øc½\r\u009cV£¦\u0000 x³«Á\u0097×6?x0Ó«\u0096s\u0092Có\u0018«3½ÂÎæú4m\u00198)Êj\u0010=\u001aÇßxè~Ò§?\u0016Zy\u0016Æî\u0010~Ûa\u0090ÉúeK\u001c)ø\u0016ÌÕÚ\\\u0018õ?ª±º¢n\u0017\u0007\u009bR¹F\u0011\u0083þ\u000b4\u009b[\u001b\u0091z?\u0018Jnì\u0099â¤¾Fh\u0087Nbîñ'Ìèàÿû\u0000?µÿ\u0018@fÓ1\u0012é\u0018\u008f\u000f\u0016\u009fZ(7¢\u001cg\n\u008f\u009d´\u00804C8\u008dÏ\u0019dÒó{yYcfCò\u008alL-\u0018·à\t\u007f\u0082\u0092Æ{\u0002u\u000e\u0081O\u0081ð.±u¸¿Ã\u0097\u001a·ÆD\u0011\u0015\u0082Ó°\u007fU\u001a\u008a\u001e\u0096Ú(-\u0002»hí\u0016Í÷0k±J5\u0018\tH|\u0094°mÏ;õØÉ±ö\u0016;ºû\u0080b\u009b[õ×\u0011j\u0083 ø\u0081®Ý]\u0016ì\u0098W¥btá%\u0083\u0087\u0087)\u0097G\u0002\u008f5\rÜ\u0089\u0003ÇÚð>\u0096\u0018\u000b\u008bI=Â]\u0084{ë¬ÇD¡Ó?Qò\u009dfíÂ?s\u0015@Óòù^ÇÎ>ÅÍ\u000bíHåê3\u0001.÷vêÞæ×ú¥Õ+XF&'aÍ\u0016ý\u0085?D`Çp!÷½û\u001a\u0016â\u0099äa\u0015Kc\u000f\u0002¾\u0095Änr\u0019\u0097\u0096 Ïç\u007f\u009bäýO%Ë6Î-vü§ím®\u00adÏ{\u0083e[¢>Ô\u001eÃ\u009fÃJ";
      int var15 = "[UºÌý\u0003zúK\u0001>\u008c~äó|ÒDà\u000bÓÖ\u0015í|õý\u001b =Xz\u000fb4\u001dç\u009e7c \u008e¼Wdò\u0096\u000b_´U;¹yî\u001f\u000fFúßªI*$-U×\u009cÂdàñå\u0010\u0093of~¶Àú1\u0010\u001b6,9\u0089X;\u0018*¶\u001eÈÁ.ô\u009cÿ¹Ðcõí¯úàØª\u008dQ\u009aX\u00910\u00028Ý´\u0004\u0002S0`\u0002<)\u0017»×sw\u008bêÓw&\u0005z3\u0080\bq?(á±ÒÞìØ,\u0083\b\u007f\u0017\u0098\u0094\u000bãrÚY\u0010\u00848²K\u0016\u0012\u0016ñ,\u0099ò\u001eI¦{d \u008945\u0010ß°4â¿ñ\u0097Ì\u00828\u008c\u0093\u0095T?OêEâé#·aé\u0012ø$d\u0018â6çJV\t\u000f\u0086\u009c(ÔU«Í(ÂÄ.ðÌ8Ó¿\u00ad\u0018z7{\u0083\u000bÐÐ²\u001c\u0097r´ÌÝzP\u000eÜ\u0007Å\u001eF\u007fc(åÑAÛç8¦\u0019u]}\u0090b\u001eP±92\u0090\u0083x`²ð\u0004sâ_\u00844\u009cÖæ¨0\u0003uØ\u009c}@\u0084Æø!ïyÔ\u0014Ns\u0081ÅOái]L\u009dÜÄ\u0016ä\bk\u0089Vi¥ºât\u001a?õ£=§\u001aëô\nü\u009bJÕSø½\bG\u001dõòë\u0006\u0095óî7c\u0083\u009es[\u0010ÍNC\u0089\u001e×\u0090\u009fZ\u001e#\u0089åÊNn(/\u0080gG\u0007©_\u001fO\u009bvìÚ\u0010ÇÙ}ò²=\\ s\u0086î®°Ë2]ó¨¯roá9°<_(/\u001f\u00adJ*§\u001e}\u0014\n:¾ðK\f)\u0095\\/yî³Á¶P\u0006&þÙ\u0018Ö.Ü¡HÀ\u009a´DG\u0010K\"6@Ò\u0017\u0018\u0080Ö\u0094ÈWä6±\u00920\u008f¼¤µÂþZ\u0004¼õ\u009ey$®B`¿\u008d»J'\u0017\u0011`\u0006®|V@âë(\u0006\u008fÌiJÕ@ª´~Hº\u009cIñ×@ÒS Ë»XîQ¹Â\u0005Ên41\u000bOFAÌs\u009d\u000bè\u0092\u0004\u008bþ\u0086¹6üQ\u0002·¦ ]5º ·ý÷·¤p\f\u0097\nW(\u009b\u007fÜ8ö.% KÝE&0eïnò²Þµ¢%¾\u0090\u008e\u0007bý7nò\u0095q\u0086© S5K^&àX,½£ØC¤D\u000b!ö\u0014\u000649r!\u0099\u009e\u0010Ü\u009bc\u0099×QN½·\u0013C\u001ef:\b×\u0010\u0016P\u0090»|è]Øc½\r\u009cV£¦\u0000 x³«Á\u0097×6?x0Ó«\u0096s\u0092Có\u0018«3½ÂÎæú4m\u00198)Êj\u0010=\u001aÇßxè~Ò§?\u0016Zy\u0016Æî\u0010~Ûa\u0090ÉúeK\u001c)ø\u0016ÌÕÚ\\\u0018õ?ª±º¢n\u0017\u0007\u009bR¹F\u0011\u0083þ\u000b4\u009b[\u001b\u0091z?\u0018Jnì\u0099â¤¾Fh\u0087Nbîñ'Ìèàÿû\u0000?µÿ\u0018@fÓ1\u0012é\u0018\u008f\u000f\u0016\u009fZ(7¢\u001cg\n\u008f\u009d´\u00804C8\u008dÏ\u0019dÒó{yYcfCò\u008alL-\u0018·à\t\u007f\u0082\u0092Æ{\u0002u\u000e\u0081O\u0081ð.±u¸¿Ã\u0097\u001a·ÆD\u0011\u0015\u0082Ó°\u007fU\u001a\u008a\u001e\u0096Ú(-\u0002»hí\u0016Í÷0k±J5\u0018\tH|\u0094°mÏ;õØÉ±ö\u0016;ºû\u0080b\u009b[õ×\u0011j\u0083 ø\u0081®Ý]\u0016ì\u0098W¥btá%\u0083\u0087\u0087)\u0097G\u0002\u008f5\rÜ\u0089\u0003ÇÚð>\u0096\u0018\u000b\u008bI=Â]\u0084{ë¬ÇD¡Ó?Qò\u009dfíÂ?s\u0015@Óòù^ÇÎ>ÅÍ\u000bíHåê3\u0001.÷vêÞæ×ú¥Õ+XF&'aÍ\u0016ý\u0085?D`Çp!÷½û\u001a\u0016â\u0099äa\u0015Kc\u000f\u0002¾\u0095Änr\u0019\u0097\u0096 Ïç\u007f\u009bäýO%Ë6Î-vü§ím®\u00adÏ{\u0083e[¢>Ô\u001eÃ\u009fÃJ"
         .length();
      char var12 = '(';
      int var19 = -1;

      label37:
      while (true) {
         String var20 = var13.substring(++var19, var19 + var12);
         byte var10001 = -1;

         while (true) {
            byte[] var17 = var9.doFinal(var20.getBytes("ISO-8859-1"));
            String var28 = a(var17).intern();
            switch (var10001) {
               case 0:
                  var16[var14++] = var28;
                  if ((var19 += var12) >= var15) {
                     b = var16;
                     c = new String[34];
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = -830781282276286516L;
                     byte[] var6 = var2.doFinal(
                        new byte[]{
                           (byte)(var4 >>> 56),
                           (byte)(var4 >>> 48),
                           (byte)(var4 >>> 40),
                           (byte)(var4 >>> 32),
                           (byte)(var4 >>> 24),
                           (byte)(var4 >>> 16),
                           (byte)(var4 >>> 8),
                           (byte)var4
                        }
                     );
                     long var32 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     var10001 = -1;
                     long var0 = var32;
                     fd_0_1789 = (int)var0;
                     width = "";
                     return;
                  }

                  var12 = var13.charAt(var19);
                  break;
               default:
                  var16[var14++] = var28;
                  if ((var19 += var12) < var15) {
                     var12 = var13.charAt(var19);
                     continue label37;
                  }

                  var13 = "\u001blo\u0087¬wÈT(çÌ*T\u001dD÷w\u0001\u001e\u0013p\r¼$ëÐ¨¾oç®%\u0093\u001aÿV/4\u0098ö²5%?½ \u0016Üì\u001a\u0004Ahk*¾½N$ñ\u009fbzª\u0093á\u008bÒ!\u0019Ó¹jN\u008a|\b{¬YÀY?\u0087§\u0004Å\u0013\u0010\u0089á\u0003\u008c\u0019®\u0006\u0087¶Ï\u0086Ìì~ïæ";
                  var15 = "\u001blo\u0087¬wÈT(çÌ*T\u001dD÷w\u0001\u001e\u0013p\r¼$ëÐ¨¾oç®%\u0093\u001aÿV/4\u0098ö²5%?½ \u0016Üì\u001a\u0004Ahk*¾½N$ñ\u009fbzª\u0093á\u008bÒ!\u0019Ó¹jN\u008a|\b{¬YÀY?\u0087§\u0004Å\u0013\u0010\u0089á\u0003\u008c\u0019®\u0006\u0087¶Ï\u0086Ìì~ïæ"
                     .length();
                  var12 = 'X';
                  var19 = -1;
            }

            var20 = var13.substring(++var19, var19 + var12);
            var10001 = 0;
         }
      }
   }

   public static void m_6_3815(String var0) {
      fd_6_1790 = var0;
   }

   public static String m_6_3816() {
      return fd_6_1790;
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23428;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/xm", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/xm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;
      byte var10000;
      switch ((int)(var0 >>> 42 & 63L)) {
         case 0:
            var10000 = 34;
            break;
         case 1:
            var10000 = 46;
            break;
         case 2:
            var10000 = 49;
            break;
         case 3:
            var10000 = 63;
            break;
         case 4:
            var10000 = 33;
            break;
         case 5:
            var10000 = 44;
            break;
         case 6:
            var10000 = 41;
            break;
         case 7:
            var10000 = 14;
            break;
         case 8:
            var10000 = 31;
            break;
         case 9:
            var10000 = 22;
            break;
         case 10:
            var10000 = 6;
            break;
         case 11:
            var10000 = 2;
            break;
         case 12:
            var10000 = 30;
            break;
         case 13:
            var10000 = 11;
            break;
         case 14:
            var10000 = 54;
            break;
         case 15:
            var10000 = 27;
            break;
         case 16:
            var10000 = 56;
            break;
         case 17:
            var10000 = 40;
            break;
         case 18:
            var10000 = 28;
            break;
         case 19:
            var10000 = 50;
            break;
         case 20:
            var10000 = 23;
            break;
         case 21:
            var10000 = 0;
            break;
         case 22:
            var10000 = 53;
            break;
         case 23:
            var10000 = 43;
            break;
         case 24:
            var10000 = 4;
            break;
         case 25:
            var10000 = 51;
            break;
         case 26:
            var10000 = 12;
            break;
         case 27:
            var10000 = 17;
            break;
         case 28:
            var10000 = 45;
            break;
         case 29:
            var10000 = 61;
            break;
         case 30:
            var10000 = 21;
            break;
         case 31:
            var10000 = 36;
            break;
         case 32:
            var10000 = 58;
            break;
         case 33:
            var10000 = 25;
            break;
         case 34:
            var10000 = 20;
            break;
         case 35:
            var10000 = 55;
            break;
         case 36:
            var10000 = 42;
            break;
         case 37:
            var10000 = 47;
            break;
         case 38:
            var10000 = 1;
            break;
         case 39:
            var10000 = 29;
            break;
         case 40:
            var10000 = 32;
            break;
         case 41:
            var10000 = 15;
            break;
         case 42:
            var10000 = 39;
            break;
         case 43:
            var10000 = 62;
            break;
         case 44:
            var10000 = 24;
            break;
         case 45:
            var10000 = 37;
            break;
         case 46:
            var10000 = 7;
            break;
         case 47:
            var10000 = 38;
            break;
         case 48:
            var10000 = 13;
            break;
         case 49:
            var10000 = 35;
            break;
         case 50:
            var10000 = 60;
            break;
         case 51:
            var10000 = 48;
            break;
         case 52:
            var10000 = 19;
            break;
         case 53:
            var10000 = 16;
            break;
         case 54:
            var10000 = 5;
            break;
         case 55:
            var10000 = 18;
            break;
         case 56:
            var10000 = 10;
            break;
         case 57:
            var10000 = 8;
            break;
         case 58:
            var10000 = 59;
            break;
         case 59:
            var10000 = 3;
            break;
         case 60:
            var10000 = 26;
            break;
         case 61:
            var10000 = 57;
            break;
         case 62:
            var10000 = 52;
            break;
         default:
            var10000 = 9;
      }

      var6 = var10000;
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "QzR\u001bCvOrHT!jHo";
      e[1] = "-\u0013e\u0015\n\"&\u001ctZk,-\u0017p\u0000";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = void.class;
      f[3] = "java/lang/Void";
      e[4] = "px\u0004eBdxoO9JwioCo\t[|iX~_";
      e[5] = "N\u0017m)%.F\u0000&u-=W\u0000*#n\u0003\r\n.";
      e[6] = "\u0012\u0018hj@\u0014g8ceQ[\u00066hnU\u0001r";
      e[7] = "0TQ#gw;[@l\u001ao(\\I%";
      e[8] = "c\u0003\u0019\u0004Z\u0016g\u001a\u0017^\u0016\u0013`\u0004\u0019CVM\\\u001d\u000bMQ\rH\u0014\rIJ\n|\u0005\u0017EV%e\u001d\u001b";
      e[9] = "\u0011K\u001chtZ\u0015R\u001228L\u0011T\u0016'xKPz\u0014+{N\u0010](#xK\u001bK";
      e[10] = "\u0010\u0010{i6\u0001N\u0016:+X\t*W7ee\u0017R\t1$'y";
      e[11] = "B-@mJ\u0014\u001c+\u0001/$\u0003\u0015,==_\u0007\u00021\t,E\u000b\u001ePL4X\u0002\u0017mLjT\u0000x";
      e[12] = "v!)0\u000b\u00068caarHJ&w}\u001b\b4cxk\u000bvvhtr\u001e\u0019%|#or";
      e[13] = "N\u001b\u001aT`aNE\u0016V\u000f3\u001e\u00038Wu'\u0012\u0018\u0000:3.\u001e\u0000\nU`:I\u001df";
      e[14] = "Pg<\n\u001f\u0002\fho:O\u0018\u00030x:\u001e\u0012U&|KH\u0001Vf\u0002";
      e[15] = "yl\u0005\u001awd*z\u0006_Hm*w\ne%m<x\tMH*5|\u0019L'y!+\u0004 rx|n\u0018Q$k\u007f.f";
      e[16] = "\u001a)d_i\u0000F&7o;\u0012H\u0017%\u0005*\u001aAz4Tc~\u001dy1\u0016m\u0006\u001e+dPR";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = var13;
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(91193249816037L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            e[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(91193249816037L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  e[var4] = var19;
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(91193249816037L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 210 && var8 != 203 && var8 != 's' && var8 != 211) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/xm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
