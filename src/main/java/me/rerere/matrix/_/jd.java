package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.util.Vector;

public class jd {
   private long fd_0_1435;
   private hg fd_4_1436;
   private final List fd_6_1437;
   private long fd_2_1438;
   private static String fd_1_1439;
   private static final long a = aq.a(-6087769402120546871L, 9191403853948261450L, MethodHandles.lookup().lookupClass()).a(201672362956954L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long[] f;
   private static final Long[] g;
   private static final Map h;

   @Nullable
   public hg m_z_R0() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/jd.a J
      // 03: ldc2_w 70871563034202
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic java/lang/System.currentTimeMillis ()J
      // 0b: lstore 4
      // 0d: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 10: aload 0
      // 11: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 14: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 19: astore 6
      // 1b: istore 3
      // 1c: aload 6
      // 1e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 23: ifeq 81
      // 26: aload 6
      // 28: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2d: checkcast me/rerere/matrix/_/hg
      // 30: astore 7
      // 32: lload 4
      // 34: aload 7
      // 36: bipush 0
      // 37: anewarray 4
      // 3a: invokevirtual me/rerere/matrix/_/hg.m_2_R0 ([Ljava/lang/Object;)J
      // 3d: lsub
      // 3e: sipush 25993
      // 41: ldc2_w 6689221177191882856
      // 44: lload 1
      // 45: lxor
      // 46: invokedynamic x (IJ)J bsm=me/rerere/matrix/_/jd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: lcmp
      // 4c: iload 3
      // 4d: ifeq 77
      // 50: ifge 7d
      // 53: goto 5a
      // 56: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 59: athrow
      // 5a: aload 7
      // 5c: iload 3
      // 5d: ifeq 7c
      // 60: goto 67
      // 63: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 66: athrow
      // 67: bipush 0
      // 68: anewarray 4
      // 6b: invokevirtual me/rerere/matrix/_/hg.m_4_R0 ([Ljava/lang/Object;)D
      // 6e: dconst_0
      // 6f: dcmpg
      // 70: goto 77
      // 73: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 76: athrow
      // 77: ifge 7d
      // 7a: aload 7
      // 7c: areturn
      // 7d: iload 3
      // 7e: ifne 1c
      // 81: aconst_null
      // 82: areturn
      // try (19 -> 34): 35 me/rerere/matrix/_/ls
      // try (33 -> 40): 41 me/rerere/matrix/_/ls
      // try (37 -> 48): 49 me/rerere/matrix/_/ls
   }

   public Set m_6_R0(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic me/rerere/matrix/_/jd.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: invokestatic java/lang/System.currentTimeMillis ()J
      // 22: lstore 7
      // 24: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 27: new java/util/HashSet
      // 2a: dup
      // 2b: invokespecial java/util/HashSet.<init> ()V
      // 2e: astore 9
      // 30: istore 6
      // 32: aload 0
      // 33: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 36: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 3b: astore 10
      // 3d: aload 10
      // 3f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 44: ifeq e6
      // 47: aload 10
      // 49: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4e: checkcast me/rerere/matrix/_/hg
      // 51: astore 11
      // 53: lload 7
      // 55: aload 11
      // 57: bipush 0
      // 58: anewarray 4
      // 5b: invokevirtual me/rerere/matrix/_/hg.m_2_R0 ([Ljava/lang/Object;)J
      // 5e: lsub
      // 5f: sipush 25993
      // 62: ldc2_w 6689167823599012285
      // 65: lload 4
      // 67: lxor
      // 68: invokedynamic x (IJ)J bsm=me/rerere/matrix/_/jd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: lcmp
      // 6e: iload 6
      // 70: lload 4
      // 72: lconst_0
      // 73: lcmp
      // 74: iflt 9f
      // 77: ifne 9d
      // 7a: ifge e1
      // 7d: goto 84
      // 80: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 83: athrow
      // 84: dload 2
      // 85: aload 11
      // 87: bipush 0
      // 88: anewarray 4
      // 8b: invokevirtual me/rerere/matrix/_/hg.m_4_R0 ([Ljava/lang/Object;)D
      // 8e: dsub
      // 8f: invokestatic java/lang/Math.abs (D)D
      // 92: ldc2_w 0.005
      // 95: dcmpg
      // 96: goto 9d
      // 99: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 9c: athrow
      // 9d: iload 6
      // 9f: lload 4
      // a1: lconst_0
      // a2: lcmp
      // a3: iflt c5
      // a6: ifne c3
      // a9: ifgt e1
      // ac: goto b3
      // af: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b2: athrow
      // b3: aload 11
      // b5: bipush 0
      // b6: anewarray 4
      // b9: invokevirtual me/rerere/matrix/_/hg.m_9_2817 ([Ljava/lang/Object;)Z
      // bc: goto c3
      // bf: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // c2: athrow
      // c3: iload 6
      // c5: ifne e0
      // c8: ifne e1
      // cb: goto d2
      // ce: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // d1: athrow
      // d2: aload 9
      // d4: aload 11
      // d6: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // d9: goto e0
      // dc: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // df: athrow
      // e0: pop
      // e1: iload 6
      // e3: ifeq 3d
      // e6: aload 9
      // e8: lload 4
      // ea: lconst_0
      // eb: lcmp
      // ec: ifle 4e
      // ef: areturn
      // try (37 -> 56): 57 me/rerere/matrix/_/ls
      // try (55 -> 68): 69 me/rerere/matrix/_/ls
      // try (71 -> 78): 79 me/rerere/matrix/_/ls
      // try (77 -> 85): 86 me/rerere/matrix/_/ls
      // try (88 -> 91): 92 me/rerere/matrix/_/ls
      // try (90 -> 97): 98 me/rerere/matrix/_/ls
   }

   public void m_6_R1(Object[] var1) {
      long var2 = System.currentTimeMillis();
      this.fd_6_1437.removeIf(var2x -> {
         long var3 = a ^ 83935549146613L;
         int var5 = sb.m_6_3533();

         try {
            long var7;
            int var10000 = (var7 = var2 - var2x.m_2_R0(new Object[0]) - b(25993, 6689234249759554503L ^ var3)) == 0L ? 0 : (var7 < 0L ? -1 : 1);
            if (var5 != 0) {
               return (boolean)var10000;
            }

            if (var10000 > 0) {
               return true;
            }
         } catch (ls var6) {
            throw a(var6);
         }

         return false;
      });
   }

   public void m_2_R0(Object[] var1) {
      Vector var4 = (Vector)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      hg var5 = new hg(var4.getX(), 114514.191981, var4.getZ(), nb.x(), true);
      var5.m_4_R1(new Object[]{true});
      this.fd_6_1437.add(var5);
      this.fd_2_1438 = System.currentTimeMillis();
      jn.h(a(24942, 2519300011970915463L ^ var2));
   }

   public double m_z_R1() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/jd.a J
      // 03: ldc2_w 66689512254533
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 3
      // 0c: invokestatic java/lang/System.currentTimeMillis ()J
      // 0f: aload 0
      // 10: getfield me/rerere/matrix/_/jd.fd_2_1438 J
      // 13: lsub
      // 14: iload 3
      // 15: ifne 39
      // 18: sipush 25993
      // 1b: ldc2_w 6689147175876432503
      // 1e: lload 1
      // 1f: lxor
      // 20: invokedynamic x (IJ)J bsm=me/rerere/matrix/_/jd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: lcmp
      // 26: ifle 36
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f: athrow
      // 30: dconst_0
      // 31: dreturn
      // 32: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 35: athrow
      // 36: invokestatic java/lang/System.currentTimeMillis ()J
      // 39: lstore 4
      // 3b: dconst_0
      // 3c: dstore 6
      // 3e: aload 0
      // 3f: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 42: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 47: astore 8
      // 49: aload 8
      // 4b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 50: ifeq 96
      // 53: aload 8
      // 55: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5a: checkcast me/rerere/matrix/_/hg
      // 5d: astore 9
      // 5f: aload 9
      // 61: ifnonnull 6b
      // 64: goto 49
      // 67: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6a: athrow
      // 6b: lload 4
      // 6d: aload 9
      // 6f: bipush 0
      // 70: anewarray 4
      // 73: invokevirtual me/rerere/matrix/_/hg.m_2_R0 ([Ljava/lang/Object;)J
      // 76: lsub
      // 77: sipush 25993
      // 7a: ldc2_w 6689147175876432503
      // 7d: lload 1
      // 7e: lxor
      // 7f: invokedynamic x (IJ)J bsm=me/rerere/matrix/_/jd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: lcmp
      // 85: ifgt 92
      // 88: dload 6
      // 8a: aload 9
      // 8c: invokevirtual me/rerere/matrix/_/hg.m_0_R0 ()D
      // 8f: dadd
      // 90: dstore 6
      // 92: iload 3
      // 93: ifeq 49
      // 96: dload 6
      // 98: dreturn
      // try (6 -> 19): 20 me/rerere/matrix/_/ls
      // try (12 -> 24): 24 me/rerere/matrix/_/ls
      // try (41 -> 44): 44 me/rerere/matrix/_/ls
   }

   public boolean m_6_R2(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic me/rerere/matrix/_/jd.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: new java/util/HashSet
      // 15: dup
      // 16: invokespecial java/util/HashSet.<init> ()V
      // 19: astore 5
      // 1b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1e: aload 0
      // 1f: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 22: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 27: astore 6
      // 29: istore 4
      // 2b: aload 6
      // 2d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 32: ifeq a8
      // 35: aload 6
      // 37: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3c: checkcast me/rerere/matrix/_/hg
      // 3f: astore 7
      // 41: aload 7
      // 43: invokevirtual me/rerere/matrix/_/hg.m_0_R1 ()Z
      // 46: iload 4
      // 48: lload 2
      // 49: lconst_0
      // 4a: lcmp
      // 4b: ifle 53
      // 4e: ifeq bb
      // 51: iload 4
      // 53: lload 2
      // 54: lconst_0
      // 55: lcmp
      // 56: ifle 85
      // 59: ifeq 83
      // 5c: goto 63
      // 5f: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 62: athrow
      // 63: lload 2
      // 64: lconst_0
      // 65: lcmp
      // 66: iflt a5
      // 69: ifeq a3
      // 6c: goto 73
      // 6f: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 72: athrow
      // 73: aload 7
      // 75: bipush 0
      // 76: anewarray 4
      // 79: invokevirtual me/rerere/matrix/_/hg.m_2_R2 ([Ljava/lang/Object;)Z
      // 7c: goto 83
      // 7f: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 82: athrow
      // 83: iload 4
      // 85: ifeq a2
      // 88: ifeq a3
      // 8b: goto 92
      // 8e: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 91: athrow
      // 92: aload 5
      // 94: aload 7
      // 96: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // 99: pop
      // 9a: bipush 1
      // 9b: goto a2
      // 9e: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a1: athrow
      // a2: ireturn
      // a3: iload 4
      // a5: ifne 2b
      // a8: aload 0
      // a9: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // ac: aload 5
      // ae: invokeinterface java/util/List.removeAll (Ljava/util/Collection;)Z 2
      // b3: lload 2
      // b4: lconst_0
      // b5: lcmp
      // b6: ifle bb
      // b9: pop
      // ba: bipush 0
      // bb: ireturn
      // try (29 -> 43): 44 me/rerere/matrix/_/ls
      // try (37 -> 51): 52 me/rerere/matrix/_/ls
      // try (46 -> 58): 59 me/rerere/matrix/_/ls
      // try (61 -> 64): 65 me/rerere/matrix/_/ls
      // try (63 -> 72): 73 me/rerere/matrix/_/ls
   }

   public jd() {
      long var1 = a ^ 68200448565835L;
      super();
      this.fd_6_1437 = new CopyOnWriteArrayList();
      this.fd_0_1435 = b(8750, 620902984730565596L ^ var1);
   }

   public String m_h_R0() {
      long var1 = a ^ 138238990860653L;

      try {
         if (this.fd_6_1437.size() == 0) {
            return a(24174, 8851238313522528440L ^ var1);
         }
      } catch (ls var5) {
         throw a(var5);
      }

      long var3 = System.currentTimeMillis();
      return this.fd_6_1437.stream().filter(var2 -> {
         long var3x = a ^ 71693908749344L;
         int var5x = sb.m_2_3534();

         try {
            long var7;
            int var10000 = (var7 = var3 - var2.m_2_R0(new Object[0]) - b(25993, 6689220358574871058L ^ var3x)) == 0L ? 0 : (var7 < 0L ? -1 : 1);
            if (var5x == 0) {
               return (boolean)var10000;
            }

            if (var10000 < 0) {
               return true;
            }
         } catch (ls var6) {
            throw a(var6);
         }

         return false;
      }).map(var0 -> {
         long var1x = a ^ 134175482255815L;

         String var10000;
         label29: {
            try {
               if (var0.m_1_R1(new Object[0])) {
                  var10000 = "E";
                  break label29;
               }
            } catch (ls var4) {
               throw a(var4);
            }

            var10000 = "V";
         }

         try {
            if (var0.m_9_2817(new Object[0])) {
               return m_2_R3(new Object[]{var10000, "A", var0.m_4_R0(new Object[0])});
            }
         } catch (ls var3x) {
            throw a(var3x);
         }

         return m_2_R3(new Object[]{var10000, "U", var0.m_4_R0(new Object[0])});
      }).collect(Collectors.joining(a(7287, 3774447336728576679L ^ var1)));
   }

   public long m_2_R1(Object[] var1) {
      return this.fd_0_1435;
   }

   @Nullable
   public hg h(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/jd.a J
      // 03: ldc2_w 12393753721336
      // 06: lxor
      // 07: lstore 3
      // 08: invokestatic java/lang/System.currentTimeMillis ()J
      // 0b: lstore 6
      // 0d: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 10: aload 0
      // 11: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 14: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 19: astore 8
      // 1b: istore 5
      // 1d: aload 8
      // 1f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 24: ifeq 84
      // 27: aload 8
      // 29: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2e: checkcast me/rerere/matrix/_/hg
      // 31: astore 9
      // 33: lload 6
      // 35: aload 9
      // 37: bipush 0
      // 38: anewarray 4
      // 3b: invokevirtual me/rerere/matrix/_/hg.m_2_R0 ([Ljava/lang/Object;)J
      // 3e: lsub
      // 3f: sipush 25993
      // 42: ldc2_w 6689156101240621002
      // 45: lload 3
      // 46: lxor
      // 47: invokedynamic x (IJ)J bsm=me/rerere/matrix/_/jd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: lcmp
      // 4d: iload 5
      // 4f: ifne 75
      // 52: ifge 7f
      // 55: goto 5c
      // 58: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5b: athrow
      // 5c: dload 1
      // 5d: aload 9
      // 5f: bipush 0
      // 60: anewarray 4
      // 63: invokevirtual me/rerere/matrix/_/hg.m_4_R0 ([Ljava/lang/Object;)D
      // 66: dsub
      // 67: invokestatic java/lang/Math.abs (D)D
      // 6a: ldc2_w 0.005
      // 6d: dcmpg
      // 6e: goto 75
      // 71: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 74: athrow
      // 75: ifgt 7f
      // 78: aload 9
      // 7a: areturn
      // 7b: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7e: athrow
      // 7f: iload 5
      // 81: ifeq 1d
      // 84: aconst_null
      // 85: areturn
      // try (19 -> 34): 35 me/rerere/matrix/_/ls
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (49 -> 52): 52 me/rerere/matrix/_/ls
   }

   public long m_6_R3(Object[] var1) {
      return this.fd_2_1438;
   }

   public double m_x_R0() {
      long var1 = a ^ 82248012106058L;
      int var3 = sb.m_2_3534();
      long var4 = System.currentTimeMillis();

      try {
         if (var4 - this.fd_2_1438 > b(12332, 4343776876333195996L ^ var1)) {
            return 0.0;
         }
      } catch (ls var13) {
         throw a(var13);
      }

      double var6 = 0.0;

      for (hg var9 : this.fd_6_1437) {
         try {
            if (var9 == null) {
               continue;
            }
         } catch (ls var12) {
            throw a(var12);
         }

         if (var4 - var9.m_2_R0(new Object[0]) <= b(25993, 6689228086599726968L ^ var1)) {
            double var10 = Math.abs(var9.t());
            var6 = Math.max(var6, var10);
         }

         if (var3 == 0) {
            break;
         }
      }

      return var6;
   }

   public void x(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/jd.a J
      // 03: ldc2_w 108419311878214
      // 06: lxor
      // 07: lstore 7
      // 09: lload 7
      // 0b: dup2
      // 0c: ldc2_w 113751397038650
      // 0f: lxor
      // 10: lstore 9
      // 12: pop2
      // 13: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 16: istore 11
      // 18: aload 0
      // 19: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 1c: new me/rerere/matrix/_/hg
      // 1f: dup
      // 20: dload 1
      // 21: dload 3
      // 22: dload 5
      // 24: invokestatic me/rerere/matrix/_/nb.x ()J
      // 27: bipush 1
      // 28: invokespecial me/rerere/matrix/_/hg.<init> (DDDJZ)V
      // 2b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 30: pop
      // 31: iload 11
      // 33: ifeq a8
      // 36: invokestatic java/lang/System.currentTimeMillis ()J
      // 39: aload 0
      // 3a: getfield me/rerere/matrix/_/jd.fd_0_1435 J
      // 3d: lsub
      // 3e: sipush 25993
      // 41: ldc2_w 6689184473538264692
      // 44: lload 7
      // 46: lxor
      // 47: invokedynamic x (IJ)J bsm=me/rerere/matrix/_/jd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: lcmp
      // 4d: ifle 6d
      // 50: goto 57
      // 53: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 56: athrow
      // 57: aload 0
      // 58: bipush 0
      // 59: anewarray 4
      // 5c: invokevirtual me/rerere/matrix/_/jd.m_6_R1 ([Ljava/lang/Object;)V
      // 5f: aload 0
      // 60: invokestatic java/lang/System.currentTimeMillis ()J
      // 63: putfield me/rerere/matrix/_/jd.fd_0_1435 J
      // 66: goto 6d
      // 69: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6c: athrow
      // 6d: aload 0
      // 6e: invokestatic java/lang/System.currentTimeMillis ()J
      // 71: putfield me/rerere/matrix/_/jd.fd_2_1438 J
      // 74: lload 9
      // 76: dload 1
      // 77: dload 3
      // 78: dload 5
      // 7a: bipush 4
      // 7b: anewarray 4
      // 7e: dup_x2
      // 7f: dup_x2
      // 80: pop
      // 81: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 84: bipush 3
      // 85: swap
      // 86: aastore
      // 87: dup_x2
      // 88: dup_x2
      // 89: pop
      // 8a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8d: bipush 2
      // 8e: swap
      // 8f: aastore
      // 90: dup_x2
      // 91: dup_x2
      // 92: pop
      // 93: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 96: bipush 1
      // 97: swap
      // 98: aastore
      // 99: dup_x2
      // 9a: dup_x2
      // 9b: pop
      // 9c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9f: bipush 0
      // a0: swap
      // a1: aastore
      // a2: invokestatic me/rerere/matrix/_/jd.m_0_2919 ([Ljava/lang/Object;)Ljava/lang/String;
      // a5: invokestatic me/rerere/matrix/_/jn.h (Ljava/lang/String;)V
      // a8: return
      // try (12 -> 37): 38 me/rerere/matrix/_/ls
      // try (26 -> 47): 48 me/rerere/matrix/_/ls
   }

   public boolean m_h_R1() {
      long var1 = a ^ 21891759358986L;
      int var3 = sb.m_2_3534();

      try {
         long var5;
         int var10000 = (var5 = nb.m_h_R1() - this.fd_2_1438 - b(25993, 6689165565951900216L ^ var1)) == 0L ? 0 : (var5 < 0L ? -1 : 1);
         if (var3 == 0) {
            return (boolean)var10000;
         }

         if (var10000 <= 0) {
            return true;
         }
      } catch (ls var4) {
         throw a(var4);
      }

      return false;
   }

   public hg m_x_R1() {
      return this.fd_4_1436;
   }

   public hg m_6_R4(Object[] var1) {
      return this.fd_4_1436;
   }

   public boolean m_2_R2(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast org/bukkit/util/Vector
      // 011: astore 2
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Double
      // 018: invokevirtual java/lang/Double.doubleValue ()D
      // 01b: dstore 5
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast java/lang/Double
      // 023: invokevirtual java/lang/Double.doubleValue ()D
      // 026: dstore 7
      // 028: pop
      // 029: getstatic me/rerere/matrix/_/jd.a J
      // 02c: lload 3
      // 02d: lxor
      // 02e: lstore 3
      // 02f: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 032: istore 9
      // 034: aload 0
      // 035: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 038: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 03d: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/_/hg.m_0_R1 ()Z, (Lme/rerere/matrix/_/hg;)Z ]
      // 042: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 047: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/_/jd.m_6_R0 (Lme/rerere/matrix/_/hg;)Z, (Lme/rerere/matrix/_/hg;)Z ]
      // 04c: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 051: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/_/jd.m_0_2925 (Lme/rerere/matrix/_/hg;)Z, (Lme/rerere/matrix/_/hg;)Z ]
      // 056: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 05b: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/_/jd.m_2_R0 (Lme/rerere/matrix/_/hg;)Z, (Lme/rerere/matrix/_/hg;)Z ]
      // 060: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 065: invokestatic java/util/stream/Collectors.toList ()Ljava/util/stream/Collector;
      // 068: invokeinterface java/util/stream/Stream.collect (Ljava/util/stream/Collector;)Ljava/lang/Object; 2
      // 06d: checkcast java/util/List
      // 070: astore 10
      // 072: aload 10
      // 074: iload 9
      // 076: ifne 090
      // 079: invokeinterface java/util/List.isEmpty ()Z 1
      // 07e: ifeq 08e
      // 081: goto 088
      // 084: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 087: athrow
      // 088: bipush 0
      // 089: ireturn
      // 08a: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08d: athrow
      // 08e: aload 10
      // 090: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 095: invokedynamic applyAsDouble ()Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, me/rerere/matrix/_/hg.m_0_R0 ()D, (Lme/rerere/matrix/_/hg;)D ]
      // 09a: invokeinterface java/util/stream/Stream.mapToDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/stream/DoubleStream; 2
      // 09f: invokeinterface java/util/stream/DoubleStream.sum ()D 1
      // 0a4: dload 5
      // 0a6: invokestatic java/lang/Math.abs (D)D
      // 0a9: dadd
      // 0aa: dstore 11
      // 0ac: aload 10
      // 0ae: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 0b3: invokedynamic applyAsDouble ()Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, me/rerere/matrix/_/jd.m_6_R3 (Lme/rerere/matrix/_/hg;)D, (Lme/rerere/matrix/_/hg;)D ]
      // 0b8: invokeinterface java/util/stream/Stream.mapToDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/stream/DoubleStream; 2
      // 0bd: invokeinterface java/util/stream/DoubleStream.sum ()D 1
      // 0c2: dload 7
      // 0c4: invokestatic java/lang/Math.abs (D)D
      // 0c7: dadd
      // 0c8: dstore 13
      // 0ca: aload 2
      // 0cb: invokestatic me/rerere/matrix/_/ub.m_6_3576 (Lorg/bukkit/util/Vector;)D
      // 0ce: dload 11
      // 0d0: dcmpl
      // 0d1: iload 9
      // 0d3: ifne 159
      // 0d6: ifgt 100
      // 0d9: goto 0e0
      // 0dc: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0df: athrow
      // 0e0: aload 2
      // 0e1: invokevirtual org/bukkit/util/Vector.getY ()D
      // 0e4: invokestatic java/lang/Math.abs (D)D
      // 0e7: dload 13
      // 0e9: dcmpl
      // 0ea: iload 9
      // 0ec: ifne 159
      // 0ef: goto 0f6
      // 0f2: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0f5: athrow
      // 0f6: ifle 15a
      // 0f9: goto 100
      // 0fc: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ff: athrow
      // 100: sipush 32316
      // 103: ldc2_w 1491992561161722606
      // 106: lload 3
      // 107: lxor
      // 108: invokedynamic z (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/jd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: getstatic me/rerere/matrix/_/jd.e J
      // 110: l2i
      // 111: anewarray 4
      // 114: dup
      // 115: bipush 0
      // 116: aload 2
      // 117: invokestatic me/rerere/matrix/_/ub.m_6_3576 (Lorg/bukkit/util/Vector;)D
      // 11a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11d: aastore
      // 11e: dup
      // 11f: bipush 1
      // 120: dload 11
      // 122: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 125: aastore
      // 126: dup
      // 127: bipush 2
      // 128: aload 2
      // 129: invokevirtual org/bukkit/util/Vector.getY ()D
      // 12c: invokestatic java/lang/Math.abs (D)D
      // 12f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 132: aastore
      // 133: dup
      // 134: bipush 3
      // 135: dload 13
      // 137: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13a: aastore
      // 13b: dup
      // 13c: bipush 4
      // 13d: dload 5
      // 13f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 142: aastore
      // 143: dup
      // 144: bipush 5
      // 145: dload 7
      // 147: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14a: aastore
      // 14b: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 14e: invokestatic me/rerere/matrix/_/jn.h (Ljava/lang/String;)V
      // 151: bipush 0
      // 152: goto 159
      // 155: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 158: athrow
      // 159: ireturn
      // 15a: aload 10
      // 15c: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 161: invokedynamic applyAsLong ()Ljava/util/function/ToLongFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)J, me/rerere/matrix/_/jd.m_6_R1 (Lme/rerere/matrix/_/hg;)J, (Lme/rerere/matrix/_/hg;)J ]
      // 166: invokestatic java/util/Comparator.comparingLong (Ljava/util/function/ToLongFunction;)Ljava/util/Comparator;
      // 169: invokeinterface java/util/stream/Stream.min (Ljava/util/Comparator;)Ljava/util/Optional; 2
      // 16e: astore 15
      // 170: bipush 1
      // 171: ireturn
      // try (46 -> 51): 52 me/rerere/matrix/_/ls
      // try (49 -> 56): 56 me/rerere/matrix/_/ls
      // try (76 -> 83): 84 me/rerere/matrix/_/ls
      // try (82 -> 93): 94 me/rerere/matrix/_/ls
      // try (86 -> 97): 98 me/rerere/matrix/_/ls
      // try (96 -> 144): 145 me/rerere/matrix/_/ls
   }

   public double m_h_R2() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/jd.a J
      // 03: ldc2_w 87702558924075
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 3
      // 0c: invokestatic java/lang/System.currentTimeMillis ()J
      // 0f: aload 0
      // 10: getfield me/rerere/matrix/_/jd.fd_2_1438 J
      // 13: lsub
      // 14: iload 3
      // 15: ifne 39
      // 18: sipush 25993
      // 1b: ldc2_w 6689231445459919641
      // 1e: lload 1
      // 1f: lxor
      // 20: invokedynamic x (IJ)J bsm=me/rerere/matrix/_/jd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: lcmp
      // 26: ifle 36
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f: athrow
      // 30: dconst_0
      // 31: dreturn
      // 32: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 35: athrow
      // 36: invokestatic java/lang/System.currentTimeMillis ()J
      // 39: lstore 4
      // 3b: dconst_0
      // 3c: dstore 6
      // 3e: aload 0
      // 3f: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 42: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 47: astore 8
      // 49: aload 8
      // 4b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 50: ifeq b4
      // 53: aload 8
      // 55: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5a: checkcast me/rerere/matrix/_/hg
      // 5d: astore 9
      // 5f: aload 9
      // 61: ifnonnull 6b
      // 64: goto 49
      // 67: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6a: athrow
      // 6b: lload 4
      // 6d: aload 9
      // 6f: bipush 0
      // 70: anewarray 4
      // 73: invokevirtual me/rerere/matrix/_/hg.m_2_R0 ([Ljava/lang/Object;)J
      // 76: lsub
      // 77: sipush 25993
      // 7a: ldc2_w 6689231445459919641
      // 7d: lload 1
      // 7e: lxor
      // 7f: invokedynamic x (IJ)J bsm=me/rerere/matrix/_/jd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: lcmp
      // 85: iload 3
      // 86: ifne a3
      // 89: ifgt b0
      // 8c: goto 93
      // 8f: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 92: athrow
      // 93: aload 9
      // 95: bipush 0
      // 96: anewarray 4
      // 99: invokevirtual me/rerere/matrix/_/hg.m_9_2817 ([Ljava/lang/Object;)Z
      // 9c: goto a3
      // 9f: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // a2: athrow
      // a3: ifne b0
      // a6: dload 6
      // a8: aload 9
      // aa: invokevirtual me/rerere/matrix/_/hg.m_0_R0 ()D
      // ad: dadd
      // ae: dstore 6
      // b0: iload 3
      // b1: ifeq 49
      // b4: dload 6
      // b6: dreturn
      // try (6 -> 19): 20 me/rerere/matrix/_/ls
      // try (12 -> 24): 24 me/rerere/matrix/_/ls
      // try (41 -> 44): 44 me/rerere/matrix/_/ls
      // try (46 -> 61): 62 me/rerere/matrix/_/ls
      // try (60 -> 68): 69 me/rerere/matrix/_/ls
   }

   public void m_h_R3() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/jd.a J
      // 03: ldc2_w 22139289756516
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic java/lang/System.currentTimeMillis ()J
      // 0b: lstore 4
      // 0d: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 10: aload 0
      // 11: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 14: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 19: lload 4
      // 1b: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, me/rerere/matrix/_/jd.m_6_2926 (JLme/rerere/matrix/_/hg;)Z, (Lme/rerere/matrix/_/hg;)Z ]
      // 20: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 25: invokedynamic applyAsLong ()Ljava/util/function/ToLongFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)J, me/rerere/matrix/_/jd.m_2_R1 (Lme/rerere/matrix/_/hg;)J, (Lme/rerere/matrix/_/hg;)J ]
      // 2a: invokestatic java/util/Comparator.comparingLong (Ljava/util/function/ToLongFunction;)Ljava/util/Comparator;
      // 2d: invokeinterface java/util/stream/Stream.min (Ljava/util/Comparator;)Ljava/util/Optional; 2
      // 32: astore 6
      // 34: istore 3
      // 35: aload 6
      // 37: iload 3
      // 38: ifeq 54
      // 3b: invokevirtual java/util/Optional.isPresent ()Z
      // 3e: ifeq 6b
      // 41: goto 48
      // 44: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 47: athrow
      // 48: aload 6
      // 4a: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 4d: goto 54
      // 50: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 53: athrow
      // 54: checkcast me/rerere/matrix/_/hg
      // 57: astore 7
      // 59: aload 7
      // 5b: bipush 1
      // 5c: bipush 1
      // 5d: anewarray 4
      // 60: dup_x1
      // 61: swap
      // 62: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 65: bipush 0
      // 66: swap
      // 67: aastore
      // 68: invokevirtual me/rerere/matrix/_/hg.m_6_R1 ([Ljava/lang/Object;)V
      // 6b: return
      // try (18 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 29 me/rerere/matrix/_/ls
   }

   public void h(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/jd.a J
      // 03: ldc2_w 73002802563173
      // 06: lxor
      // 07: lstore 7
      // 09: lload 7
      // 0b: dup2
      // 0c: ldc2_w 42797976518368
      // 0f: lxor
      // 10: lstore 9
      // 12: pop2
      // 13: new me/rerere/matrix/_/hg
      // 16: dup
      // 17: dload 1
      // 18: dload 3
      // 19: dload 5
      // 1b: invokestatic me/rerere/matrix/_/nb.x ()J
      // 1e: bipush 0
      // 1f: invokespecial me/rerere/matrix/_/hg.<init> (DDDJZ)V
      // 22: astore 12
      // 24: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 27: aload 0
      // 28: aload 12
      // 2a: putfield me/rerere/matrix/_/jd.fd_4_1436 Lme/rerere/matrix/_/hg;
      // 2d: istore 11
      // 2f: aload 0
      // 30: getfield me/rerere/matrix/_/jd.fd_6_1437 Ljava/util/List;
      // 33: aload 12
      // 35: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 3a: pop
      // 3b: iload 11
      // 3d: ifne b2
      // 40: invokestatic java/lang/System.currentTimeMillis ()J
      // 43: aload 0
      // 44: getfield me/rerere/matrix/_/jd.fd_0_1435 J
      // 47: lsub
      // 48: sipush 25993
      // 4b: ldc2_w 6689218910123816535
      // 4e: lload 7
      // 50: lxor
      // 51: invokedynamic x (IJ)J bsm=me/rerere/matrix/_/jd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: lcmp
      // 57: ifle 77
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: aload 0
      // 62: bipush 0
      // 63: anewarray 4
      // 66: invokevirtual me/rerere/matrix/_/jd.m_6_R1 ([Ljava/lang/Object;)V
      // 69: aload 0
      // 6a: invokestatic java/lang/System.currentTimeMillis ()J
      // 6d: putfield me/rerere/matrix/_/jd.fd_0_1435 J
      // 70: goto 77
      // 73: invokestatic me/rerere/matrix/_/jd.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 76: athrow
      // 77: aload 0
      // 78: invokestatic java/lang/System.currentTimeMillis ()J
      // 7b: putfield me/rerere/matrix/_/jd.fd_2_1438 J
      // 7e: lload 9
      // 80: dload 1
      // 81: dload 3
      // 82: dload 5
      // 84: bipush 4
      // 85: anewarray 4
      // 88: dup_x2
      // 89: dup_x2
      // 8a: pop
      // 8b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8e: bipush 3
      // 8f: swap
      // 90: aastore
      // 91: dup_x2
      // 92: dup_x2
      // 93: pop
      // 94: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 97: bipush 2
      // 98: swap
      // 99: aastore
      // 9a: dup_x2
      // 9b: dup_x2
      // 9c: pop
      // 9d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a0: bipush 1
      // a1: swap
      // a2: aastore
      // a3: dup_x2
      // a4: dup_x2
      // a5: pop
      // a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a9: bipush 0
      // aa: swap
      // ab: aastore
      // ac: invokestatic me/rerere/matrix/_/jd.m_6_R5 ([Ljava/lang/Object;)Ljava/lang/String;
      // af: invokestatic me/rerere/matrix/_/jn.h (Ljava/lang/String;)V
      // b2: return
      // try (24 -> 42): 43 me/rerere/matrix/_/ls
      // try (31 -> 52): 53 me/rerere/matrix/_/ls
   }

   public List m_h_R4() {
      return this.fd_6_1437;
   }

   public static void m_6_2937(String var0) {
      fd_1_1439 = var0;
   }

   public static String m_6_2938() {
      return fd_1_1439;
   }

   static {
      m_6_2937(null);
      long var16 = a ^ 62559089713456L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[7];
      int var23 = 0;
      String var22 = "¢rmBé\u0094M\u008c|\u0003\u0015\u0014\u008dkj\u0080\u009d\u000e\u0097WåR\u000e\f)ª%ý\u0097\u008f6·Kmç¡Øý\\j\rX^\u0081Mãêöh-\u000f\u0088Æì%Ø\u0010\u0094/\u0080òKlwqÅèé¨ -£\u0093\u0011\u0081ø\bé\t}\u0010¸MVè#!·È\u009f\u009dÌÔ'¡h\u008d\u008d)ð\u0016LÈþb>x,X}âE0\u00124\u009bµ»\u0092äÊà\u0016Å\u0019{\u0088ÑR&ß¯!þ\u00ad\u001cF\u001f+GØX\u0007Xi¤\u000f4À«M\u0012|¬\u0000Mf\u0093ªYÌ\u0010C\u0097F\u00adã&=øól\u0094å\u008f\u0000\u0000Ô\u0010°Ì_\u001dá»´Ý b\u008e\u001fhªo3\u0010\fÛþà-gx\u0093Z)¼\u008c³\u0013p\u0091";
      int var24 = "¢rmBé\u0094M\u008c|\u0003\u0015\u0014\u008dkj\u0080\u009d\u000e\u0097WåR\u000e\f)ª%ý\u0097\u008f6·Kmç¡Øý\\j\rX^\u0081Mãêöh-\u000f\u0088Æì%Ø\u0010\u0094/\u0080òKlwqÅèé¨ -£\u0093\u0011\u0081ø\bé\t}\u0010¸MVè#!·È\u009f\u009dÌÔ'¡h\u008d\u008d)ð\u0016LÈþb>x,X}âE0\u00124\u009bµ»\u0092äÊà\u0016Å\u0019{\u0088ÑR&ß¯!þ\u00ad\u001cF\u001f+GØX\u0007Xi¤\u000f4À«M\u0012|¬\u0000Mf\u0093ªYÌ\u0010C\u0097F\u00adã&=øól\u0094å\u008f\u0000\u0000Ô\u0010°Ì_\u001dá»´Ý b\u008e\u001fhªo3\u0010\fÛþà-gx\u0093Z)¼\u008c³\u0013p\u0091"
         .length();
      char var21 = 'p';
      int var28 = -1;

      label57:
      while (true) {
         String var29 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var40;
                  if ((var28 += var21) >= var24) {
                     b = var25;
                     c = new String[7];
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var16 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var13 = 759639884908622047L;
                     byte[] var15 = var11.doFinal(
                        new byte[]{
                           (byte)(var13 >>> 56),
                           (byte)(var13 >>> 48),
                           (byte)(var13 >>> 40),
                           (byte)(var13 >>> 32),
                           (byte)(var13 >>> 24),
                           (byte)(var13 >>> 16),
                           (byte)(var13 >>> 8),
                           (byte)var13
                        }
                     );
                     long var44 = (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L;
                     var10001 = (byte)-1;
                     e = var44;
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "oªnÙÐäÜ\u008cIµUûPa¼\u001d\u000f}öë\u009d\u009d\b\b";
                     int var5 = "oªnÙÐäÜ\u008cIµUûPa¼\u001d\u000f}öë\u009d\u009d\b\b".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)(var8 >>> 56),
                              (byte)(var8 >>> 48),
                              (byte)(var8 >>> 40),
                              (byte)(var8 >>> 32),
                              (byte)(var8 >>> 24),
                              (byte)(var8 >>> 16),
                              (byte)(var8 >>> 8),
                              (byte)var8
                           }
                        );
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var48 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Long[3];
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var40;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label57;
                  }

                  var22 = "²\u008b;¤®Ób¿®[kú\u0093Ëv\u0005[¥qç§â\u0003Æ\u0018í\u0005ÑYU\u0010Õ\u007f\u0086a\u0096õÜü¯\rÅÒì7\u008a\u0085ÝT";
                  var24 = "²\u008b;¤®Ób¿®[kú\u0093Ëv\u0005[¥qç§â\u0003Æ\u0018í\u0005ÑYU\u0010Õ\u007f\u0086a\u0096õÜü¯\rÅÒì7\u008a\u0085ÝT".length();
                  var21 = 24;
                  var28 = -1;
            }

            var29 = var22.substring(++var28, var28 + var21);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27632;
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
            throw new RuntimeException("me/rerere/matrix/_/jd", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/jd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12274;
      if (g[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = f[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/jd", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/jd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
