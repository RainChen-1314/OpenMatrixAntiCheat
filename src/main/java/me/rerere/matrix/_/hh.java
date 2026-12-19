package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_2_113;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class hh extends C_2_113 {
   public static String fd_3_1366;
   public static boolean fd_6y_1367;
   public static boolean fd_8_1368;
   public static boolean fd_7_1369;
   private static int fd_6C_1370;
   private static final long a = aq.a(4161437821415111882L, 4421629313264051403L, MethodHandles.lookup().lookupClass()).a(196948919969363L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long i;
   private static final long j;

   @Nullable
   public static List m_6_2821(long param0, @Nullable List param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/hh.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 09: istore 3
      // 0a: aload 2
      // 0b: iload 3
      // 0c: ifne 3a
      // 0f: ifnonnull 1f
      // 12: goto 19
      // 15: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 18: athrow
      // 19: aconst_null
      // 1a: areturn
      // 1b: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e: athrow
      // 1f: aload 2
      // 20: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 25: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, me/rerere/matrix/_/hh.m_6_2823 (Ljava/lang/String;)Ljava/lang/String;, (Ljava/lang/String;)Ljava/lang/String; ]
      // 2a: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 2f: invokestatic java/util/stream/Collectors.toList ()Ljava/util/stream/Collector;
      // 32: invokeinterface java/util/stream/Stream.collect (Ljava/util/stream/Collector;)Ljava/lang/Object; 2
      // 37: checkcast java/util/List
      // 3a: areturn
      // try (6 -> 10): 11 me/rerere/matrix/_/ls
      // try (9 -> 15): 15 me/rerere/matrix/_/ls
   }

   public hh() {
      long var1 = a ^ 6384524555904L;
      super(b(10938, 5127614419681035866L ^ var1));
   }

   public static String m_6_2823(String var0) {
      long var1 = a ^ 26237122308184L;
      int var3 = sb.m_2_3534();
      if (al.fd_6A_1155.size() <= 0) {
         return var0;
      }

      String var4 = var0;
      Iterator var5 = al.fd_6A_1155.entrySet().iterator();

      String var10000;
      while (true) {
         if (var5.hasNext()) {
            Entry var6 = (Entry)var5.next();
            var10000 = var4.replace((CharSequence)var6.getKey(), (CharSequence)var6.getValue());
            if (var3 == 0) {
               break;
            }

            var4 = var10000;
            if (var3 != 0) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   public void m_0_2826(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: lload 2
      // 00d: dup2
      // 00e: ldc2_w 63231966662642
      // 011: lxor
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w 92434680973344
      // 018: lxor
      // 019: lstore 6
      // 01b: dup2
      // 01c: ldc2_w 0
      // 01f: lxor
      // 020: lstore 8
      // 022: dup2
      // 023: ldc2_w 93299885319901
      // 026: lxor
      // 027: lstore 10
      // 029: dup2
      // 02a: ldc2_w 112516055396192
      // 02d: lxor
      // 02e: lstore 12
      // 030: dup2
      // 031: ldc2_w 5237074015451
      // 034: lxor
      // 035: lstore 14
      // 037: pop2
      // 038: aload 0
      // 039: lload 8
      // 03b: bipush 1
      // 03c: anewarray 205
      // 03f: dup_x2
      // 040: dup_x2
      // 041: pop
      // 042: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 045: bipush 0
      // 046: swap
      // 047: aastore
      // 048: invokespecial me/rerere/matrix/C__/C_2_113.m_0_R1 ([Ljava/lang/Object;)V
      // 04b: bipush 0
      // 04c: istore 17
      // 04e: bipush 0
      // 04f: istore 18
      // 051: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 054: aload 0
      // 055: invokevirtual me/rerere/matrix/_/hh.h ()Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 058: bipush 0
      // 059: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.getKeys (Z)Ljava/util/Set;
      // 05c: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 061: astore 19
      // 063: istore 16
      // 065: aload 19
      // 067: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06c: ifeq 4bd
      // 06f: aload 19
      // 071: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 076: checkcast java/lang/String
      // 079: astore 20
      // 07b: aload 20
      // 07d: invokestatic me/rerere/matrix/_/jv.h (Ljava/lang/String;)Lme/rerere/matrix/_/jv;
      // 080: astore 21
      // 082: iload 16
      // 084: lload 2
      // 085: lconst_0
      // 086: lcmp
      // 087: iflt 555
      // 08a: ifne 552
      // 08d: aload 21
      // 08f: ifnonnull 0a0
      // 092: goto 099
      // 095: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 098: athrow
      // 099: goto 065
      // 09c: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: invokevirtual me/rerere/matrix/_/hh.h ()Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 0a4: lload 2
      // 0a5: lconst_0
      // 0a6: lcmp
      // 0a7: iflt 0ce
      // 0aa: aload 20
      // 0ac: iload 16
      // 0ae: ifne 0cb
      // 0b1: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.isConfigurationSection (Ljava/lang/String;)Z
      // 0b4: ifne 0c5
      // 0b7: goto 0be
      // 0ba: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bd: athrow
      // 0be: goto 065
      // 0c1: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c4: athrow
      // 0c5: aload 0
      // 0c6: invokevirtual me/rerere/matrix/_/hh.h ()Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 0c9: aload 20
      // 0cb: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.getConfigurationSection (Ljava/lang/String;)Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection;
      // 0ce: astore 22
      // 0d0: aload 22
      // 0d2: iload 16
      // 0d4: lload 2
      // 0d5: lconst_0
      // 0d6: lcmp
      // 0d7: iflt 102
      // 0da: ifne 0ff
      // 0dd: ifnonnull 0ed
      // 0e0: goto 0e7
      // 0e3: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e6: athrow
      // 0e7: lload 2
      // 0e8: lconst_0
      // 0e9: lcmp
      // 0ea: ifge 065
      // 0ed: aload 21
      // 0ef: new me/rerere/matrix/C__/C_6m_293
      // 0f2: dup
      // 0f3: aload 21
      // 0f5: aload 22
      // 0f7: invokespecial me/rerere/matrix/C__/C_6m_293.<init> (Lme/rerere/matrix/_/jv;Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection;)V
      // 0fa: invokevirtual me/rerere/matrix/_/jv.m_6_2948 (Lme/rerere/matrix/C__/C_6m_293;)V
      // 0fd: aload 22
      // 0ff: sipush 14409
      // 102: ldc2_w 4645746014847069154
      // 105: lload 2
      // 106: lxor
      // 107: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: bipush 1
      // 10d: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getBoolean (Ljava/lang/String;Z)Z 3
      // 112: istore 23
      // 114: iload 16
      // 116: lload 2
      // 117: lconst_0
      // 118: lcmp
      // 119: iflt 13d
      // 11c: ifne 135
      // 11f: iload 23
      // 121: ifeq 140
      // 124: goto 12b
      // 127: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 12a: athrow
      // 12b: iinc 17 1
      // 12e: goto 135
      // 131: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 134: athrow
      // 135: lload 2
      // 136: lconst_0
      // 137: lcmp
      // 138: ifle 151
      // 13b: iload 16
      // 13d: ifeq 14a
      // 140: iinc 18 1
      // 143: goto 14a
      // 146: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 149: athrow
      // 14a: aload 21
      // 14c: iload 23
      // 14e: invokevirtual me/rerere/matrix/_/jv.h (Z)V
      // 151: aload 21
      // 153: getstatic me/rerere/matrix/_/jv.capacity Lme/rerere/matrix/_/jv;
      // 156: if_acmpne 1c8
      // 159: iload 23
      // 15b: iload 16
      // 15d: lload 2
      // 15e: lconst_0
      // 15f: lcmp
      // 160: ifle 1e4
      // 163: ifne 1dc
      // 166: goto 16d
      // 169: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 16c: athrow
      // 16d: ifne 1c8
      // 170: goto 177
      // 173: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 176: athrow
      // 177: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 17a: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 17d: sipush 32106
      // 180: ldc2_w 4210794261651762887
      // 183: lload 2
      // 184: lxor
      // 185: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 18d: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 190: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 193: sipush 21000
      // 196: ldc2_w 8204793004280611234
      // 199: lload 2
      // 19a: lxor
      // 19b: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 1a3: getstatic me/rerere/matrix/_/hh.j J
      // 1a6: lload 4
      // 1a8: bipush 2
      // 1a9: anewarray 205
      // 1ac: dup_x2
      // 1ad: dup_x2
      // 1ae: pop
      // 1af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b2: bipush 1
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 0
      // 1bc: swap
      // 1bd: aastore
      // 1be: invokestatic me/rerere/matrix/Matrix.m_6_R6 ([Ljava/lang/Object;)V
      // 1c1: goto 1c8
      // 1c4: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1c7: athrow
      // 1c8: aload 22
      // 1ca: sipush 12345
      // 1cd: ldc2_w 7710509049576612738
      // 1d0: lload 2
      // 1d1: lxor
      // 1d2: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.contains (Ljava/lang/String;)Z 2
      // 1dc: lload 2
      // 1dd: lconst_0
      // 1de: lcmp
      // 1df: ifle 29b
      // 1e2: iload 16
      // 1e4: ifne 29b
      // 1e7: ifeq 21e
      // 1ea: goto 1f1
      // 1ed: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1f0: athrow
      // 1f1: aload 21
      // 1f3: aload 22
      // 1f5: sipush 4919
      // 1f8: ldc2_w 7909114283596824711
      // 1fb: lload 2
      // 1fc: lxor
      // 1fd: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: sipush 29864
      // 205: ldc2_w 1125108207105681161
      // 208: lload 2
      // 209: lxor
      // 20a: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 214: invokevirtual me/rerere/matrix/_/jv.m_6_2956 (Ljava/lang/String;)V
      // 217: goto 21e
      // 21a: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 21d: athrow
      // 21e: aload 21
      // 220: aload 22
      // 222: sipush 685
      // 225: ldc2_w 7859658239456760092
      // 228: lload 2
      // 229: lxor
      // 22a: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: getstatic me/rerere/matrix/_/hh.i J
      // 232: l2i
      // 233: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getInt (Ljava/lang/String;I)I 3
      // 238: bipush 1
      // 239: anewarray 205
      // 23c: dup_x1
      // 23d: swap
      // 23e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 241: bipush 0
      // 242: swap
      // 243: aastore
      // 244: invokevirtual me/rerere/matrix/_/jv.m_2_R1 ([Ljava/lang/Object;)V
      // 247: aload 21
      // 249: iload 16
      // 24b: lload 2
      // 24c: lconst_0
      // 24d: lcmp
      // 24e: ifle 271
      // 251: ifne 336
      // 254: aload 22
      // 256: sipush 903
      // 259: ldc2_w 4794495062203289657
      // 25c: lload 2
      // 25d: lxor
      // 25e: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: aload 21
      // 265: bipush 0
      // 266: anewarray 205
      // 269: invokevirtual me/rerere/matrix/_/jv.m_6_R7 ([Ljava/lang/Object;)I
      // 26c: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getInt (Ljava/lang/String;I)I 3
      // 271: bipush 1
      // 272: anewarray 205
      // 275: dup_x1
      // 276: swap
      // 277: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27a: bipush 0
      // 27b: swap
      // 27c: aastore
      // 27d: invokevirtual me/rerere/matrix/_/jv.m_6_R5 ([Ljava/lang/Object;)V
      // 280: aload 22
      // 282: sipush 17076
      // 285: ldc2_w 4402881938055336194
      // 288: lload 2
      // 289: lxor
      // 28a: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.contains (Ljava/lang/String;)Z 2
      // 294: goto 29b
      // 297: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 29a: athrow
      // 29b: ifeq 32d
      // 29e: aload 21
      // 2a0: new java/util/HashSet
      // 2a3: dup
      // 2a4: aload 22
      // 2a6: sipush 6533
      // 2a9: ldc2_w 4641504320497076784
      // 2ac: lload 2
      // 2ad: lxor
      // 2ae: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getStringList (Ljava/lang/String;)Ljava/util/List; 2
      // 2b8: invokespecial java/util/HashSet.<init> (Ljava/util/Collection;)V
      // 2bb: invokevirtual me/rerere/matrix/_/jv.m_6_2968 (Ljava/util/Set;)V
      // 2be: aload 21
      // 2c0: lload 2
      // 2c1: lconst_0
      // 2c2: lcmp
      // 2c3: ifle 2f1
      // 2c6: iload 16
      // 2c8: ifne 2f1
      // 2cb: goto 2d2
      // 2ce: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2d1: athrow
      // 2d2: bipush 0
      // 2d3: anewarray 205
      // 2d6: invokevirtual me/rerere/matrix/_/jv.m_6_R4 ([Ljava/lang/Object;)Ljava/util/Set;
      // 2d9: invokeinterface java/util/Set.size ()I 1
      // 2de: ifle 33a
      // 2e1: goto 2e8
      // 2e4: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2e7: athrow
      // 2e8: aload 21
      // 2ea: goto 2f1
      // 2ed: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f0: athrow
      // 2f1: lload 2
      // 2f2: lconst_0
      // 2f3: lcmp
      // 2f4: iflt 32f
      // 2f7: invokevirtual me/rerere/matrix/_/jv.m_h_R2 ()Ljava/lang/String;
      // 2fa: ldc_w ","
      // 2fd: aload 21
      // 2ff: bipush 0
      // 300: anewarray 205
      // 303: invokevirtual me/rerere/matrix/_/jv.m_6_R4 ([Ljava/lang/Object;)Ljava/util/Set;
      // 306: invokestatic java/lang/String.join (Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;
      // 309: lload 10
      // 30b: bipush 3
      // 30c: anewarray 205
      // 30f: dup_x2
      // 310: dup_x2
      // 311: pop
      // 312: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 315: bipush 2
      // 316: swap
      // 317: aastore
      // 318: dup_x1
      // 319: swap
      // 31a: bipush 1
      // 31b: swap
      // 31c: aastore
      // 31d: dup_x1
      // 31e: swap
      // 31f: bipush 0
      // 320: swap
      // 321: aastore
      // 322: invokestatic me/rerere/matrix/_/hh.m_7_2824 ([Ljava/lang/Object;)Ljava/lang/String;
      // 325: invokestatic me/rerere/matrix/Matrix.h (Ljava/lang/String;)V
      // 328: iload 16
      // 32a: ifeq 33a
      // 32d: aload 21
      // 32f: goto 336
      // 332: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 335: athrow
      // 336: aconst_null
      // 337: invokevirtual me/rerere/matrix/_/jv.m_6_2968 (Ljava/util/Set;)V
      // 33a: new java/util/HashMap
      // 33d: dup
      // 33e: invokespecial java/util/HashMap.<init> ()V
      // 341: astore 24
      // 343: aload 22
      // 345: sipush 6905
      // 348: ldc2_w 6390451921617406273
      // 34b: lload 2
      // 34c: lxor
      // 34d: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getConfigurationSection (Ljava/lang/String;)Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection; 2
      // 357: bipush 0
      // 358: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getKeys (Z)Ljava/util/Set; 2
      // 35d: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 362: astore 25
      // 364: aload 25
      // 366: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 36b: ifeq 47f
      // 36e: aload 25
      // 370: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 375: checkcast java/lang/String
      // 378: astore 26
      // 37a: aload 22
      // 37c: sipush 29446
      // 37f: ldc2_w 7035660800903749797
      // 382: lload 2
      // 383: lxor
      // 384: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getConfigurationSection (Ljava/lang/String;)Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection; 2
      // 38e: astore 27
      // 390: aload 26
      // 392: invokestatic me/rerere/matrix/_/cj.m_6_R0 (Ljava/lang/String;)Z
      // 395: iload 16
      // 397: ifne 06c
      // 39a: iload 16
      // 39c: lload 2
      // 39d: lconst_0
      // 39e: lcmp
      // 39f: iflt 557
      // 3a2: ifne 3e2
      // 3a5: ifne 3dd
      // 3a8: goto 3af
      // 3ab: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3ae: athrow
      // 3af: lload 14
      // 3b1: aload 20
      // 3b3: bipush 2
      // 3b4: anewarray 205
      // 3b7: dup_x1
      // 3b8: swap
      // 3b9: bipush 1
      // 3ba: swap
      // 3bb: aastore
      // 3bc: dup_x2
      // 3bd: dup_x2
      // 3be: pop
      // 3bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c2: bipush 0
      // 3c3: swap
      // 3c4: aastore
      // 3c5: invokestatic me/rerere/matrix/_/hh.m_8_2825 ([Ljava/lang/Object;)Ljava/lang/String;
      // 3c8: invokestatic me/rerere/matrix/Matrix.h (Ljava/lang/String;)V
      // 3cb: iload 16
      // 3cd: lload 2
      // 3ce: lconst_0
      // 3cf: lcmp
      // 3d0: ifle 36b
      // 3d3: ifeq 364
      // 3d6: goto 3dd
      // 3d9: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3dc: athrow
      // 3dd: aload 26
      // 3df: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 3e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e5: astore 28
      // 3e7: aload 27
      // 3e9: aload 26
      // 3eb: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.isString (Ljava/lang/String;)Z 2
      // 3f0: lload 2
      // 3f1: lconst_0
      // 3f2: lcmp
      // 3f3: ifle 450
      // 3f6: iload 16
      // 3f8: ifne 450
      // 3fb: ifeq 434
      // 3fe: goto 405
      // 401: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 404: athrow
      // 405: aload 24
      // 407: aload 28
      // 409: aload 27
      // 40b: aload 26
      // 40d: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getString (Ljava/lang/String;)Ljava/lang/String; 2
      // 412: invokestatic java/util/Collections.singletonList (Ljava/lang/Object;)Ljava/util/List;
      // 415: lload 12
      // 417: dup2_x1
      // 418: pop2
      // 419: invokestatic me/rerere/matrix/_/hh.m_6_2821 (JLjava/util/List;)Ljava/util/List;
      // 41c: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 421: pop
      // 422: iload 16
      // 424: lload 2
      // 425: lconst_0
      // 426: lcmp
      // 427: iflt 47c
      // 42a: ifeq 47a
      // 42d: goto 434
      // 430: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 433: athrow
      // 434: aload 27
      // 436: iload 16
      // 438: ifne 479
      // 43b: goto 442
      // 43e: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 441: athrow
      // 442: aload 26
      // 444: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.isList (Ljava/lang/String;)Z 2
      // 449: goto 450
      // 44c: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 44f: athrow
      // 450: lload 2
      // 451: lconst_0
      // 452: lcmp
      // 453: iflt 47c
      // 456: ifeq 47a
      // 459: aload 24
      // 45b: aload 28
      // 45d: aload 27
      // 45f: aload 26
      // 461: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getStringList (Ljava/lang/String;)Ljava/util/List; 2
      // 466: lload 12
      // 468: dup2_x1
      // 469: pop2
      // 46a: invokestatic me/rerere/matrix/_/hh.m_6_2821 (JLjava/util/List;)Ljava/util/List;
      // 46d: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 472: goto 479
      // 475: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 478: athrow
      // 479: pop
      // 47a: iload 16
      // 47c: ifeq 364
      // 47f: aload 21
      // 481: aload 24
      // 483: invokevirtual me/rerere/matrix/_/jv.m_6_2967 (Ljava/util/Map;)V
      // 486: aload 21
      // 488: aload 22
      // 48a: sipush 7024
      // 48d: ldc2_w 3513196725872183503
      // 490: lload 2
      // 491: lxor
      // 492: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 497: bipush 0
      // 498: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getInt (Ljava/lang/String;I)I 3
      // 49d: bipush 1
      // 49e: anewarray 205
      // 4a1: dup_x1
      // 4a2: swap
      // 4a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a6: bipush 0
      // 4a7: swap
      // 4a8: aastore
      // 4a9: invokevirtual me/rerere/matrix/_/jv.m_0_R0 ([Ljava/lang/Object;)V
      // 4ac: iload 16
      // 4ae: lload 2
      // 4af: lconst_0
      // 4b0: lcmp
      // 4b1: ifle 06c
      // 4b4: lload 2
      // 4b5: lconst_0
      // 4b6: lcmp
      // 4b7: ifle 54f
      // 4ba: ifeq 065
      // 4bd: iload 17
      // 4bf: iload 18
      // 4c1: lload 6
      // 4c3: bipush 3
      // 4c4: anewarray 205
      // 4c7: dup_x2
      // 4c8: dup_x2
      // 4c9: pop
      // 4ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4cd: bipush 2
      // 4ce: swap
      // 4cf: aastore
      // 4d0: dup_x1
      // 4d1: swap
      // 4d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4d5: bipush 1
      // 4d6: swap
      // 4d7: aastore
      // 4d8: dup_x1
      // 4d9: swap
      // 4da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4dd: bipush 0
      // 4de: swap
      // 4df: aastore
      // 4e0: invokestatic me/rerere/matrix/_/hh.m_9_2822 ([Ljava/lang/Object;)Ljava/lang/String;
      // 4e3: invokestatic me/rerere/matrix/Matrix.h (Ljava/lang/String;)V
      // 4e6: aload 0
      // 4e7: invokevirtual me/rerere/matrix/_/hh.h ()Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 4ea: sipush 7862
      // 4ed: ldc2_w 3155777168971844882
      // 4f0: lload 2
      // 4f1: lxor
      // 4f2: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f7: bipush 1
      // 4f8: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.getBoolean (Ljava/lang/String;Z)Z
      // 4fb: putstatic me/rerere/matrix/_/hh.fd_8_1368 Z
      // 4fe: aload 0
      // 4ff: invokevirtual me/rerere/matrix/_/hh.h ()Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 502: sipush 28330
      // 505: ldc2_w 3514414973890772228
      // 508: lload 2
      // 509: lxor
      // 50a: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50f: bipush 0
      // 510: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.getBoolean (Ljava/lang/String;Z)Z
      // 513: putstatic me/rerere/matrix/_/hh.fd_6y_1367 Z
      // 516: aload 0
      // 517: invokevirtual me/rerere/matrix/_/hh.h ()Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 51a: sipush 29945
      // 51d: ldc2_w 5703822202930243402
      // 520: lload 2
      // 521: lxor
      // 522: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 527: sipush 26289
      // 52a: ldc2_w 3842978102820484358
      // 52d: lload 2
      // 52e: lxor
      // 52f: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 537: putstatic me/rerere/matrix/_/hh.fd_3_1366 Ljava/lang/String;
      // 53a: aload 0
      // 53b: invokevirtual me/rerere/matrix/_/hh.h ()Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 53e: sipush 22076
      // 541: ldc2_w 573375972069606789
      // 544: lload 2
      // 545: lxor
      // 546: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54b: bipush 0
      // 54c: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.getBoolean (Ljava/lang/String;Z)Z
      // 54f: putstatic me/rerere/matrix/_/hh.fd_7_1369 Z
      // 552: getstatic me/rerere/matrix/_/hh.fd_7_1369 Z
      // 555: iload 16
      // 557: lload 2
      // 558: lconst_0
      // 559: lcmp
      // 55a: iflt 59c
      // 55d: ifne 59a
      // 560: ifeq 587
      // 563: goto 56a
      // 566: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 569: athrow
      // 56a: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 56d: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 570: sipush 8543
      // 573: ldc2_w 4645702743433671418
      // 576: lload 2
      // 577: lxor
      // 578: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57d: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 580: goto 587
      // 583: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 586: athrow
      // 587: getstatic me/rerere/matrix/_/hh.fd_3_1366 Ljava/lang/String;
      // 58a: sipush 16999
      // 58d: ldc2_w 9070654096755921371
      // 590: lload 2
      // 591: lxor
      // 592: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 597: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 59a: iload 16
      // 59c: lload 2
      // 59d: lconst_0
      // 59e: lcmp
      // 59f: iflt 5d1
      // 5a2: ifne 5c9
      // 5a5: ifeq 5c6
      // 5a8: goto 5af
      // 5ab: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5ae: athrow
      // 5af: sipush 21530
      // 5b2: ldc2_w 5868699279961458610
      // 5b5: lload 2
      // 5b6: lxor
      // 5b7: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: invokestatic me/rerere/matrix/Matrix.h (Ljava/lang/String;)V
      // 5bf: goto 5c6
      // 5c2: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5c5: athrow
      // 5c6: getstatic me/rerere/matrix/_/hh.fd_6y_1367 Z
      // 5c9: lload 2
      // 5ca: lconst_0
      // 5cb: lcmp
      // 5cc: ifle 610
      // 5cf: iload 16
      // 5d1: ifne 610
      // 5d4: ifeq 5fb
      // 5d7: goto 5de
      // 5da: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5dd: athrow
      // 5de: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 5e1: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 5e4: sipush 25859
      // 5e7: ldc2_w 5836663681063761585
      // 5ea: lload 2
      // 5eb: lxor
      // 5ec: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f1: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 5f4: goto 5fb
      // 5f7: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5fa: athrow
      // 5fb: aload 0
      // 5fc: invokevirtual me/rerere/matrix/_/hh.h ()Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 5ff: sipush 981
      // 602: ldc2_w 1565935661363843187
      // 605: lload 2
      // 606: lxor
      // 607: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: bipush 0
      // 60d: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.getBoolean (Ljava/lang/String;Z)Z
      // 610: ifeq 630
      // 613: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 616: invokevirtual me/rerere/matrix/Matrix.getLogger ()Ljava/util/logging/Logger;
      // 619: sipush 3021
      // 61c: ldc2_w 6964924979020748921
      // 61f: lload 2
      // 620: lxor
      // 621: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/hh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 626: invokevirtual java/util/logging/Logger.warning (Ljava/lang/String;)V
      // 629: goto 630
      // 62c: invokestatic me/rerere/matrix/_/hh.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 62f: athrow
      // 630: invokestatic me/rerere/matrix/_/ia.h ()V
      // 633: return
      // try (68 -> 76): 77 me/rerere/matrix/_/ls
      // try (74 -> 80): 80 me/rerere/matrix/_/ls
      // try (82 -> 93): 94 me/rerere/matrix/_/ls
      // try (91 -> 97): 97 me/rerere/matrix/_/ls
      // try (104 -> 112): 113 me/rerere/matrix/_/ls
      // try (135 -> 143): 144 me/rerere/matrix/_/ls
      // try (141 -> 147): 148 me/rerere/matrix/_/ls
      // try (150 -> 157): 158 me/rerere/matrix/_/ls
      // try (160 -> 173): 174 me/rerere/matrix/_/ls
      // try (166 -> 177): 178 me/rerere/matrix/_/ls
      // try (176 -> 215): 216 me/rerere/matrix/_/ls
      // try (225 -> 232): 233 me/rerere/matrix/_/ls
      // try (231 -> 249): 250 me/rerere/matrix/_/ls
      // try (252 -> 305): 306 me/rerere/matrix/_/ls
      // try (308 -> 328): 329 me/rerere/matrix/_/ls
      // try (309 -> 336): 337 me/rerere/matrix/_/ls
      // try (331 -> 340): 341 me/rerere/matrix/_/ls
      // try (343 -> 379): 380 me/rerere/matrix/_/ls
      // try (418 -> 425): 426 me/rerere/matrix/_/ls
      // try (424 -> 452): 453 me/rerere/matrix/_/ls
      // try (459 -> 469): 470 me/rerere/matrix/_/ls
      // try (468 -> 490): 491 me/rerere/matrix/_/ls
      // try (472 -> 496): 497 me/rerere/matrix/_/ls
      // try (493 -> 501): 502 me/rerere/matrix/_/ls
      // try (504 -> 519): 520 me/rerere/matrix/_/ls
      // try (626 -> 634): 635 me/rerere/matrix/_/ls
      // try (633 -> 645): 646 me/rerere/matrix/_/ls
      // try (655 -> 662): 663 me/rerere/matrix/_/ls
      // try (661 -> 671): 672 me/rerere/matrix/_/ls
      // try (675 -> 682): 683 me/rerere/matrix/_/ls
      // try (681 -> 693): 694 me/rerere/matrix/_/ls
      // try (705 -> 714): 715 me/rerere/matrix/_/ls
   }

   public static void m_6_2827(int var0) {
      fd_6C_1370 = var0;
   }

   public static int m_6_2828() {
      return fd_6C_1370;
   }

   public static int m_2_2829() {
      int var0 = m_6_2828();

      try {
         return var0 == 0 ? 78 : 0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_6_2827(89);
      long var10 = a ^ 72692667384319L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var10 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[32];
      int var17 = 0;
      String var16 = "\u007f~\u009a`\u0006tß\u0087ý.w\u001b\u0097næK°¹\u009bkHR£\u0018\u0010.Ø×P~ÐmÙ\u0006\u001e0\u008b§6ä\u0015Ð×âñ6\u0097\n®å\u0015@U\u0005$D\u0092cMuÂóRÖ\u0081%³\u0015I7\u008b²ßÔ\u0098d½\u0084²çú[`\\\u0007>ä\u0096ãþn.\u0081´\u0017\u0080\u000eé\u008c[â\tu\u0019ÙßF\u000f+ÞÖàZf1\u0096ANÄ{\u0097ñÀF¢Èú\u0014±«ZÁVL,]\u0001*Lj\u001e}\u0005}\u0003°\u008b\u009f'\u0083¿\u009a\u0088|°]\u0019\fN Ç¨#W½sÇ\u0085\u009b«Î\u001cÅ-\u001eër7¸½\u0089\u0086F×\u0089L\"\u009a\u00113àíÉÛ\u0092\u0097i\u0016 Pþ\u0094\u001a(î\u007f\u008cèQwv\u0003\u0082ü¦<\f£l,/¯R£\u0003\u001aÄØ\u00adãÈ_Þ\u0099\u001cCõï\u0086Z\u009bØ[T\u00880÷\u007fCº\u0018~}Ãs¸\u0018\u001f²\u0098\u0090\u001c\u008c\u0003:^;ÆØ&ñ+¦âÄ\u0088\u0003\u008ct°µ\u0012ø\u0098\u0087NÅ9Z4ô\u0014,y/\u0082\u0094Np¨êû+à\nÐãæ\u00133Èl}\u001c!Ì4'!\u0094õÃ±E|`l¼ìï\u0083\u0004n\u007f\u0007-PzÌAý¬\u0085\u0093\u008cTW·m\u0001ñ$n*\u0000 1ºðá©\u008e\n)*s\u008dj\u000f\u0080Ò.\u0005p\u0088*\u0084®áâ]©§}*\u0099\u0094Ý\u0015ØtNx\u009f\u0016AtÇß\u000b2wÂg\u0011i\u0011¼DLºW CÂû¤\u0006ä\u009dy¬®Û¸Ç÷»<ê¬3\u00055´?'TÉ\u0004¤½6\u0007É\u0010\u0002Íh\u0082.\nÉ\u0092û(Q)ða.\u0001 O\u0011CC@ù§\u0002\u001f\u009d©\"þª\u0017~pCñ\u009c0Á\\O ù®°î/-> \u0089mì\u0099HÂÈ´ ø4ÖÁÏÌþ»íÔí\u009e¢°A\bunj\u0096pÚN(=r\u0019\u0017÷9&@ºé·OÌ2úîÿ·\u008fwy\u008e\u0013Y\u009a,é<Ûp\u0089¹\u001e¤TOÞÞ\u008cR\u0010]a\t\u0092ÓÙ·\u008eû*ôÂÄ}÷ X\u001fï+E^zãÃ\u009e®ÇÚfáH\u008b\u0088ÊS¹(\u0019O,è[5D+X¡5]¯\u0096\u0012`Òz¦®þ6Ôó Ç\u001a\u0096e\u000e?Cç\u0016Ahòà©1zG«ô«7ø²\f\u0010_ä`\u009bI\u0098¶!üÉèÊ\u001c6\u001cáV ×Ï%°\u008d)Ñ\u0082ÀÐ\u0003C·6+¬óç;ô\u0091\u009e£\u0015\u009cÿ1\u0098ÎCíÏ\u0010,:\u0099¡)b3q¯5<>9QÕ\u0001 <Ó\u0003\u009a\u0096»\u009aÌxÛ*ß\nÁ*:Îïù\u0092×\u001c;º<\u0092s\u008b]\u001e\u0007$((\nô\u0010Á_F:^\u009ecfFÎ\u0019»\u001c{\r`\u00920\u0091\u0001L<§Çø§\u0015\u0080ÀÛivCnf9(àÃ£t[BÅ§\u0091|#õ\u0081Í\u001fL\u0007`ý\u0098['\u007f\u0010n2º¤º\b·Ç\u0094l£Å£d\u0001# \u009e°$\"\u0081.}\u0004E\u0015D\u0089ê\u001dùE²\u001fíâ\u0082\u0013r·O\u0087\u0018BÜð¸~0\u0082\u0082K\u0018WðUÇç\u0099\u0017r\u0088Ùh¸óymh*ávë\u000e\u0095\b\u009e\u008f\u0000p\u0097\u00820ªgAPXÊ¹e\u0007êÆzçaÐ\u0098É;\u0006¾7\u0090\u0092\u0014îR@eEÓy\u0014!\u0097Zs ã¼HÍ>\u0089½\u009cªXS\u0011³{Í5$2¾pWúa\u0017#\u0011¼\u0081¬_9óÞ×@\u001ew¨\u009aÕò@jºm°NAPÙ\u0007ÀMû]PÈ\u0095Êä\u0016éhdÃÏ\u009aC»ü,ñÿ\u0083¤\u008arHDÍÓF¨=ÞíD¯N§²\u0019MVìsæ³\f\"Ê\u0010\u0017¶\u0010|g%Záá\u0019ÐèÜÁJ\u0086\u0090élPjÙ\u001e¼·\u009b\u0005¡l\u00ad\u0093GD~]È¦\u00825ª\u0085t\b0\u0085e`\u0083°¨³'t\u001eUØ\u0086Êl\u001e\u000b\u000b\u008a\u0093æ)\u009bø§fÝd4¯ÓRÛ\u0002\u0096\u008b\u001b\u001dù°(C´Ü£2L'IÂ\u000e\u0005¸\u0092\u0080¡\u007fÕ.\u001d<Äø\u0017;ÿ\u0005a_\u000e ]d\u0006¶È§\u009cl\u0019\u0015 Â\u009dTê\u0083;ÉXp\u0014ÔEw-Í\u00adrÕJÊ\u0087ü\u0010\u0089ÍÎ\u0013¬\u000b]\u001a®\u0010§Üï\u009c,{\u0018/¬\u0096\u0015K\u000bYÍ¾\u0010\u0084¶Ü\u0081µ6\rÇá:\u009dDÚÅ'.@\b\t+í(\u0098\u009f\u0017\u0011;î\u0005\u001b\u0012G°¸²Ra\u0093W\rë»\u0012Ñ\u0089\u0093|%óÅ\u009eÖyØ©\u0016M²Â\"ªí\u0097S³¢§\u007f\u0096\b\u0096£¯âI\u009eÚ\u009a\\õQ Ñ\u0086Fjüßã\bûÒMÄ\u0087ÐóA9t\bM\"õ\u0086mª\u001e\u0080\u0085Ç~T\u009d 8Öº¾\u001b¡pn\u0097LT\u009c¦v·\u000f°Ýd_Ván\u008dô5tø®Ý\u0088~X\u009cúÑ\u008a\u0084q\u0007î\u0091Ò\u008f\u0002\u0016\u0016;/³ÓÅ:¬#\\+Â\u0082WL\rÿ×,\u0016=9½\u008e«|¨\u009c\toÃÕ\u00ad2ÐNéíçóñQ\u001fã\u0096Éîí\u0086\bÂÔ±\u008f2\u001aÁ[?ÅX{\u0016\u0088\u0003¶¾£\u0010kÐý\u0096b\u009fX9{cÂEÝä\u0018yê/tøÊ§^\u0003Ðâ\u001bF£Ï1øÅEA¥êa>\u007f<Ï\u0014\bÉeµs^Bq\u009a¹Uö{\u009d\u001b\u00109ú\u0087ý\u0089\u0092{\u000fuQ'Ã\u0015\u0006SZ\u000e\u000eP`å\u0083\u0018ô\u008d\u008cAãäª2¨§ø2~\u0010ýÐ9cie>êåkÝ\u0093¤}\u0086ó";
      int var18 = "\u007f~\u009a`\u0006tß\u0087ý.w\u001b\u0097næK°¹\u009bkHR£\u0018\u0010.Ø×P~ÐmÙ\u0006\u001e0\u008b§6ä\u0015Ð×âñ6\u0097\n®å\u0015@U\u0005$D\u0092cMuÂóRÖ\u0081%³\u0015I7\u008b²ßÔ\u0098d½\u0084²çú[`\\\u0007>ä\u0096ãþn.\u0081´\u0017\u0080\u000eé\u008c[â\tu\u0019ÙßF\u000f+ÞÖàZf1\u0096ANÄ{\u0097ñÀF¢Èú\u0014±«ZÁVL,]\u0001*Lj\u001e}\u0005}\u0003°\u008b\u009f'\u0083¿\u009a\u0088|°]\u0019\fN Ç¨#W½sÇ\u0085\u009b«Î\u001cÅ-\u001eër7¸½\u0089\u0086F×\u0089L\"\u009a\u00113àíÉÛ\u0092\u0097i\u0016 Pþ\u0094\u001a(î\u007f\u008cèQwv\u0003\u0082ü¦<\f£l,/¯R£\u0003\u001aÄØ\u00adãÈ_Þ\u0099\u001cCõï\u0086Z\u009bØ[T\u00880÷\u007fCº\u0018~}Ãs¸\u0018\u001f²\u0098\u0090\u001c\u008c\u0003:^;ÆØ&ñ+¦âÄ\u0088\u0003\u008ct°µ\u0012ø\u0098\u0087NÅ9Z4ô\u0014,y/\u0082\u0094Np¨êû+à\nÐãæ\u00133Èl}\u001c!Ì4'!\u0094õÃ±E|`l¼ìï\u0083\u0004n\u007f\u0007-PzÌAý¬\u0085\u0093\u008cTW·m\u0001ñ$n*\u0000 1ºðá©\u008e\n)*s\u008dj\u000f\u0080Ò.\u0005p\u0088*\u0084®áâ]©§}*\u0099\u0094Ý\u0015ØtNx\u009f\u0016AtÇß\u000b2wÂg\u0011i\u0011¼DLºW CÂû¤\u0006ä\u009dy¬®Û¸Ç÷»<ê¬3\u00055´?'TÉ\u0004¤½6\u0007É\u0010\u0002Íh\u0082.\nÉ\u0092û(Q)ða.\u0001 O\u0011CC@ù§\u0002\u001f\u009d©\"þª\u0017~pCñ\u009c0Á\\O ù®°î/-> \u0089mì\u0099HÂÈ´ ø4ÖÁÏÌþ»íÔí\u009e¢°A\bunj\u0096pÚN(=r\u0019\u0017÷9&@ºé·OÌ2úîÿ·\u008fwy\u008e\u0013Y\u009a,é<Ûp\u0089¹\u001e¤TOÞÞ\u008cR\u0010]a\t\u0092ÓÙ·\u008eû*ôÂÄ}÷ X\u001fï+E^zãÃ\u009e®ÇÚfáH\u008b\u0088ÊS¹(\u0019O,è[5D+X¡5]¯\u0096\u0012`Òz¦®þ6Ôó Ç\u001a\u0096e\u000e?Cç\u0016Ahòà©1zG«ô«7ø²\f\u0010_ä`\u009bI\u0098¶!üÉèÊ\u001c6\u001cáV ×Ï%°\u008d)Ñ\u0082ÀÐ\u0003C·6+¬óç;ô\u0091\u009e£\u0015\u009cÿ1\u0098ÎCíÏ\u0010,:\u0099¡)b3q¯5<>9QÕ\u0001 <Ó\u0003\u009a\u0096»\u009aÌxÛ*ß\nÁ*:Îïù\u0092×\u001c;º<\u0092s\u008b]\u001e\u0007$((\nô\u0010Á_F:^\u009ecfFÎ\u0019»\u001c{\r`\u00920\u0091\u0001L<§Çø§\u0015\u0080ÀÛivCnf9(àÃ£t[BÅ§\u0091|#õ\u0081Í\u001fL\u0007`ý\u0098['\u007f\u0010n2º¤º\b·Ç\u0094l£Å£d\u0001# \u009e°$\"\u0081.}\u0004E\u0015D\u0089ê\u001dùE²\u001fíâ\u0082\u0013r·O\u0087\u0018BÜð¸~0\u0082\u0082K\u0018WðUÇç\u0099\u0017r\u0088Ùh¸óymh*ávë\u000e\u0095\b\u009e\u008f\u0000p\u0097\u00820ªgAPXÊ¹e\u0007êÆzçaÐ\u0098É;\u0006¾7\u0090\u0092\u0014îR@eEÓy\u0014!\u0097Zs ã¼HÍ>\u0089½\u009cªXS\u0011³{Í5$2¾pWúa\u0017#\u0011¼\u0081¬_9óÞ×@\u001ew¨\u009aÕò@jºm°NAPÙ\u0007ÀMû]PÈ\u0095Êä\u0016éhdÃÏ\u009aC»ü,ñÿ\u0083¤\u008arHDÍÓF¨=ÞíD¯N§²\u0019MVìsæ³\f\"Ê\u0010\u0017¶\u0010|g%Záá\u0019ÐèÜÁJ\u0086\u0090élPjÙ\u001e¼·\u009b\u0005¡l\u00ad\u0093GD~]È¦\u00825ª\u0085t\b0\u0085e`\u0083°¨³'t\u001eUØ\u0086Êl\u001e\u000b\u000b\u008a\u0093æ)\u009bø§fÝd4¯ÓRÛ\u0002\u0096\u008b\u001b\u001dù°(C´Ü£2L'IÂ\u000e\u0005¸\u0092\u0080¡\u007fÕ.\u001d<Äø\u0017;ÿ\u0005a_\u000e ]d\u0006¶È§\u009cl\u0019\u0015 Â\u009dTê\u0083;ÉXp\u0014ÔEw-Í\u00adrÕJÊ\u0087ü\u0010\u0089ÍÎ\u0013¬\u000b]\u001a®\u0010§Üï\u009c,{\u0018/¬\u0096\u0015K\u000bYÍ¾\u0010\u0084¶Ü\u0081µ6\rÇá:\u009dDÚÅ'.@\b\t+í(\u0098\u009f\u0017\u0011;î\u0005\u001b\u0012G°¸²Ra\u0093W\rë»\u0012Ñ\u0089\u0093|%óÅ\u009eÖyØ©\u0016M²Â\"ªí\u0097S³¢§\u007f\u0096\b\u0096£¯âI\u009eÚ\u009a\\õQ Ñ\u0086Fjüßã\bûÒMÄ\u0087ÐóA9t\bM\"õ\u0086mª\u001e\u0080\u0085Ç~T\u009d 8Öº¾\u001b¡pn\u0097LT\u009c¦v·\u000f°Ýd_Ván\u008dô5tø®Ý\u0088~X\u009cúÑ\u008a\u0084q\u0007î\u0091Ò\u008f\u0002\u0016\u0016;/³ÓÅ:¬#\\+Â\u0082WL\rÿ×,\u0016=9½\u008e«|¨\u009c\toÃÕ\u00ad2ÐNéíçóñQ\u001fã\u0096Éîí\u0086\bÂÔ±\u008f2\u001aÁ[?ÅX{\u0016\u0088\u0003¶¾£\u0010kÐý\u0096b\u009fX9{cÂEÝä\u0018yê/tøÊ§^\u0003Ðâ\u001bF£Ï1øÅEA¥êa>\u007f<Ï\u0014\bÉeµs^Bq\u009a¹Uö{\u009d\u001b\u00109ú\u0087ý\u0089\u0092{\u000fuQ'Ã\u0015\u0006SZ\u000e\u000eP`å\u0083\u0018ô\u008d\u008cAãäª2¨§ø2~\u0010ýÐ9cie>êåkÝ\u0093¤}\u0086ó"
         .length();
      char var15 = 24;
      int var22 = -1;

      label49:
      while (true) {
         String var23 = var16.substring(++var22, var22 + var15);
         byte var10001 = -1;

         while (true) {
            byte[] var20 = var12.doFinal(var23.getBytes("ISO-8859-1"));
            String var33 = b(var20).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var33;
                  if ((var22 += var15) >= var18) {
                     f = var19;
                     g = new String[32];
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var10 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var7 = 7012286628601065448L;
                     byte[] var9 = var5.doFinal(
                        new byte[]{
                           (byte)(var7 >>> 56),
                           (byte)(var7 >>> 48),
                           (byte)(var7 >>> 40),
                           (byte)(var7 >>> 32),
                           (byte)(var7 >>> 24),
                           (byte)(var7 >>> 16),
                           (byte)(var7 >>> 8),
                           (byte)var7
                        }
                     );
                     long var37 = (var9[0] & 255L) << 56
                        | (var9[1] & 255L) << 48
                        | (var9[2] & 255L) << 40
                        | (var9[3] & 255L) << 32
                        | (var9[4] & 255L) << 24
                        | (var9[5] & 255L) << 16
                        | (var9[6] & 255L) << 8
                        | var9[7] & 255L;
                     var10001 = -1;
                     i = var37;
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var10 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 3417636634660770000L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var39 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     j = var39;
                     return;
                  }

                  var15 = var16.charAt(var22);
                  break;
               default:
                  var19[var17++] = var33;
                  if ((var22 += var15) < var18) {
                     var15 = var16.charAt(var22);
                     continue label49;
                  }

                  var16 = "\u009e\\NÕ>³Åê\\I\tÍÃïÌ\u000e®°\u000fnPc\u0089Ò»Ï\u00ad_¶÷>X\u0015\fìp×\"_b4T\u0002À\u0004>\u009f\u0005\u009cJ:z\tÍO\u001d»\u0097&ÜªDB\u0012\u0012K\u008c\u0017îÅ/`Ç\u0081?\fØÌÏ%\u001f.k6¸7T2Ñºý3\u0084ºi\u009d\u0087ýp\u001dy¼t©±\u0093\u0003\u008aÎm='Æ>f?<fñ§(ØÊ\u0087¦Cj\nþ=÷þw¢\u0095Oîòçl\u0001R\u0007I¤X+\u0086£\u0019b\u0005\nóGâT\u001a¿¸½";
                  var18 = "\u009e\\NÕ>³Åê\\I\tÍÃïÌ\u000e®°\u000fnPc\u0089Ò»Ï\u00ad_¶÷>X\u0015\fìp×\"_b4T\u0002À\u0004>\u009f\u0005\u009cJ:z\tÍO\u001d»\u0097&ÜªDB\u0012\u0012K\u008c\u0017îÅ/`Ç\u0081?\fØÌÏ%\u001f.k6¸7T2Ñºý3\u0084ºi\u009d\u0087ýp\u001dy¼t©±\u0093\u0003\u008aÎm='Æ>f?<fñ§(ØÊ\u0087¦Cj\nþ=÷þw¢\u0095Oîòçl\u0001R\u0007I¤X+\u0086£\u0019b\u0005\nóGâT\u001a¿¸½"
                     .length();
                  var15 = 'x';
                  var22 = -1;
            }

            var23 = var16.substring(++var22, var22 + var15);
            var10001 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15878;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/hh", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/hh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
