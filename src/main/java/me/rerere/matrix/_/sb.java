package me.rerere.matrix._;

import java.io.PrintStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_0K_21;
import me.rerere.matrix.C__.C_1z_112;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;

public final class sb {
   private double fd_1_1682;
   private double fd_9_1683;
   private double fd_2_1684;
   private double fd_4_1685;
   private double fd_0_1686;
   private double fd_6_1687;
   private static int fd_5_1688;
   private static final long a = aq.a(-947245451393695810L, 4835839938433026396L, MethodHandles.lookup().lookupClass()).a(88916147800946L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public double m_6_R0(Object[] var1) {
      return Math.sqrt(Math.pow(this.fd_6_1687 - this.fd_1_1682, 2.0) + Math.pow(this.fd_4_1685 - this.fd_2_1684, 2.0));
   }

   public double v() {
      return this.fd_2_1684;
   }

   public void m_4_R0(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_4_1685 = var2;
   }

   public void m_6_3507(long var1, @NotNull C_1z_112 var3, double var4) {
      var1 = a ^ var1;

      label23: {
         label22: {
            try {
               switch (var3) {
                  case width:
                     this.fd_1_1682 = var4;
                     return;
                  case radius:
                     break label23;
                  case angle:
                     break label22;
               }
            } catch (IllegalStateException var6) {
               throw a(var6);
            }

            System.out.println(a(28754, 4525174966312038533L ^ var1));
            return;
         }

         this.fd_2_1684 = var4;
         return;
      }

      this.fd_9_1683 = var4;
   }

   @Nullable
   public Vector m_6_3508(@NotNull C_0K_21 param1, long param2, float param4, float param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/sb.a J
      // 003: lload 2
      // 004: lxor
      // 005: lstore 2
      // 006: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 009: istore 6
      // 00b: new org/bukkit/util/Vector
      // 00e: dup
      // 00f: dconst_1
      // 010: aload 1
      // 011: bipush 0
      // 012: anewarray 4
      // 015: invokevirtual me/rerere/matrix/C__/C_0K_21.m_2_262 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 018: invokevirtual org/bukkit/util/Vector.getX ()D
      // 01b: ddiv
      // 01c: dconst_1
      // 01d: aload 1
      // 01e: bipush 0
      // 01f: anewarray 4
      // 022: invokevirtual me/rerere/matrix/C__/C_0K_21.m_2_262 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 025: invokevirtual org/bukkit/util/Vector.getY ()D
      // 028: ddiv
      // 029: dconst_1
      // 02a: aload 1
      // 02b: bipush 0
      // 02c: anewarray 4
      // 02f: invokevirtual me/rerere/matrix/C__/C_0K_21.m_2_262 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 032: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 035: ddiv
      // 036: invokespecial org/bukkit/util/Vector.<init> (DDD)V
      // 039: astore 7
      // 03b: aload 7
      // 03d: invokevirtual org/bukkit/util/Vector.getX ()D
      // 040: dconst_0
      // 041: dcmpg
      // 042: iload 6
      // 044: ifne 052
      // 047: ifge 055
      // 04a: goto 051
      // 04d: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 050: athrow
      // 051: bipush 1
      // 052: goto 056
      // 055: bipush 0
      // 056: istore 8
      // 058: aload 7
      // 05a: invokevirtual org/bukkit/util/Vector.getY ()D
      // 05d: dconst_0
      // 05e: dcmpg
      // 05f: iload 6
      // 061: ifne 06f
      // 064: ifge 072
      // 067: goto 06e
      // 06a: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 06d: athrow
      // 06e: bipush 1
      // 06f: goto 073
      // 072: bipush 0
      // 073: istore 9
      // 075: aload 7
      // 077: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 07a: dconst_0
      // 07b: dcmpg
      // 07c: iload 6
      // 07e: ifne 08c
      // 081: ifge 08f
      // 084: goto 08b
      // 087: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 08a: athrow
      // 08b: bipush 1
      // 08c: goto 090
      // 08f: bipush 0
      // 090: istore 10
      // 092: new org/bukkit/util/Vector
      // 095: dup
      // 096: aload 0
      // 097: getfield me/rerere/matrix/_/sb.fd_1_1682 D
      // 09a: aload 0
      // 09b: getfield me/rerere/matrix/_/sb.fd_9_1683 D
      // 09e: aload 0
      // 09f: getfield me/rerere/matrix/_/sb.fd_2_1684 D
      // 0a2: invokespecial org/bukkit/util/Vector.<init> (DDD)V
      // 0a5: astore 11
      // 0a7: new org/bukkit/util/Vector
      // 0aa: dup
      // 0ab: aload 0
      // 0ac: getfield me/rerere/matrix/_/sb.fd_6_1687 D
      // 0af: aload 0
      // 0b0: getfield me/rerere/matrix/_/sb.fd_0_1686 D
      // 0b3: aload 0
      // 0b4: getfield me/rerere/matrix/_/sb.fd_4_1685 D
      // 0b7: invokespecial org/bukkit/util/Vector.<init> (DDD)V
      // 0ba: astore 12
      // 0bc: iload 8
      // 0be: ifeq 0ca
      // 0c1: aload 12
      // 0c3: goto 0cc
      // 0c6: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0c9: athrow
      // 0ca: aload 11
      // 0cc: astore 13
      // 0ce: aload 13
      // 0d0: invokevirtual org/bukkit/util/Vector.getX ()D
      // 0d3: aload 1
      // 0d4: bipush 0
      // 0d5: anewarray 4
      // 0d8: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 0db: invokevirtual org/bukkit/util/Vector.getX ()D
      // 0de: dsub
      // 0df: aload 7
      // 0e1: invokevirtual org/bukkit/util/Vector.getX ()D
      // 0e4: dmul
      // 0e5: dstore 14
      // 0e7: iload 8
      // 0e9: ifeq 0f5
      // 0ec: aload 11
      // 0ee: goto 0f7
      // 0f1: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0f4: athrow
      // 0f5: aload 12
      // 0f7: astore 13
      // 0f9: aload 13
      // 0fb: invokevirtual org/bukkit/util/Vector.getX ()D
      // 0fe: aload 1
      // 0ff: bipush 0
      // 100: anewarray 4
      // 103: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 106: invokevirtual org/bukkit/util/Vector.getX ()D
      // 109: dsub
      // 10a: aload 7
      // 10c: invokevirtual org/bukkit/util/Vector.getX ()D
      // 10f: dmul
      // 110: dstore 16
      // 112: iload 9
      // 114: ifeq 120
      // 117: aload 12
      // 119: goto 122
      // 11c: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 11f: athrow
      // 120: aload 11
      // 122: astore 13
      // 124: aload 13
      // 126: invokevirtual org/bukkit/util/Vector.getY ()D
      // 129: aload 1
      // 12a: bipush 0
      // 12b: anewarray 4
      // 12e: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 131: invokevirtual org/bukkit/util/Vector.getY ()D
      // 134: dsub
      // 135: aload 7
      // 137: invokevirtual org/bukkit/util/Vector.getY ()D
      // 13a: dmul
      // 13b: dstore 18
      // 13d: iload 9
      // 13f: ifeq 14b
      // 142: aload 11
      // 144: goto 14d
      // 147: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 14a: athrow
      // 14b: aload 12
      // 14d: astore 13
      // 14f: aload 13
      // 151: invokevirtual org/bukkit/util/Vector.getY ()D
      // 154: aload 1
      // 155: bipush 0
      // 156: anewarray 4
      // 159: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 15c: invokevirtual org/bukkit/util/Vector.getY ()D
      // 15f: dsub
      // 160: aload 7
      // 162: invokevirtual org/bukkit/util/Vector.getY ()D
      // 165: dmul
      // 166: dstore 20
      // 168: dload 14
      // 16a: dload 20
      // 16c: dcmpl
      // 16d: iload 6
      // 16f: lload 2
      // 170: lconst_0
      // 171: lcmp
      // 172: ifle 190
      // 175: ifne 18e
      // 178: ifgt 1a3
      // 17b: goto 182
      // 17e: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 181: athrow
      // 182: dload 18
      // 184: dload 16
      // 186: dcmpl
      // 187: goto 18e
      // 18a: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 18d: athrow
      // 18e: iload 6
      // 190: lload 2
      // 191: lconst_0
      // 192: lcmp
      // 193: ifle 1b0
      // 196: ifne 1ae
      // 199: ifle 1a9
      // 19c: goto 1a3
      // 19f: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1a2: athrow
      // 1a3: aconst_null
      // 1a4: areturn
      // 1a5: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1a8: athrow
      // 1a9: dload 18
      // 1ab: dload 14
      // 1ad: dcmpl
      // 1ae: iload 6
      // 1b0: lload 2
      // 1b1: lconst_0
      // 1b2: lcmp
      // 1b3: ifle 1d4
      // 1b6: ifne 1cc
      // 1b9: ifle 1c7
      // 1bc: goto 1c3
      // 1bf: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1c2: athrow
      // 1c3: dload 18
      // 1c5: dstore 14
      // 1c7: dload 20
      // 1c9: dload 16
      // 1cb: dcmpg
      // 1cc: lload 2
      // 1cd: lconst_0
      // 1ce: lcmp
      // 1cf: iflt 1e7
      // 1d2: iload 6
      // 1d4: ifne 1e7
      // 1d7: ifge 1e5
      // 1da: goto 1e1
      // 1dd: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1e0: athrow
      // 1e1: dload 20
      // 1e3: dstore 16
      // 1e5: iload 10
      // 1e7: ifeq 1f3
      // 1ea: aload 12
      // 1ec: goto 1f5
      // 1ef: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1f2: athrow
      // 1f3: aload 11
      // 1f5: astore 13
      // 1f7: aload 13
      // 1f9: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 1fc: aload 1
      // 1fd: bipush 0
      // 1fe: anewarray 4
      // 201: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 204: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 207: dsub
      // 208: aload 7
      // 20a: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 20d: dmul
      // 20e: dstore 22
      // 210: iload 10
      // 212: ifeq 21e
      // 215: aload 11
      // 217: goto 220
      // 21a: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 21d: athrow
      // 21e: aload 12
      // 220: astore 13
      // 222: aload 13
      // 224: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 227: aload 1
      // 228: bipush 0
      // 229: anewarray 4
      // 22c: invokevirtual me/rerere/matrix/C__/C_0K_21.m_6_R3 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 22f: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 232: dsub
      // 233: aload 7
      // 235: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 238: dmul
      // 239: dstore 24
      // 23b: dload 14
      // 23d: dload 24
      // 23f: dcmpl
      // 240: iload 6
      // 242: lload 2
      // 243: lconst_0
      // 244: lcmp
      // 245: ifle 263
      // 248: ifne 261
      // 24b: ifgt 276
      // 24e: goto 255
      // 251: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 254: athrow
      // 255: dload 22
      // 257: dload 16
      // 259: dcmpl
      // 25a: goto 261
      // 25d: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 260: athrow
      // 261: iload 6
      // 263: lload 2
      // 264: lconst_0
      // 265: lcmp
      // 266: iflt 283
      // 269: ifne 281
      // 26c: ifle 27c
      // 26f: goto 276
      // 272: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 275: athrow
      // 276: aconst_null
      // 277: areturn
      // 278: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 27b: athrow
      // 27c: dload 22
      // 27e: dload 14
      // 280: dcmpl
      // 281: iload 6
      // 283: lload 2
      // 284: lconst_0
      // 285: lcmp
      // 286: iflt 2a1
      // 289: ifne 29f
      // 28c: ifle 29a
      // 28f: goto 296
      // 292: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 295: athrow
      // 296: dload 22
      // 298: dstore 14
      // 29a: dload 24
      // 29c: dload 16
      // 29e: dcmpg
      // 29f: iload 6
      // 2a1: lload 2
      // 2a2: lconst_0
      // 2a3: lcmp
      // 2a4: ifle 2c6
      // 2a7: ifne 2be
      // 2aa: ifge 2b8
      // 2ad: goto 2b4
      // 2b0: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2b3: athrow
      // 2b4: dload 24
      // 2b6: dstore 16
      // 2b8: dload 14
      // 2ba: fload 5
      // 2bc: f2d
      // 2bd: dcmpg
      // 2be: lload 2
      // 2bf: lconst_0
      // 2c0: lcmp
      // 2c1: iflt 2e0
      // 2c4: iload 6
      // 2c6: ifne 2e0
      // 2c9: ifge 2fb
      // 2cc: goto 2d3
      // 2cf: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2d2: athrow
      // 2d3: dload 16
      // 2d5: fload 4
      // 2d7: f2d
      // 2d8: dcmpl
      // 2d9: goto 2e0
      // 2dc: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2df: athrow
      // 2e0: ifle 2fb
      // 2e3: aload 1
      // 2e4: dload 14
      // 2e6: bipush 1
      // 2e7: anewarray 4
      // 2ea: dup_x2
      // 2eb: dup_x2
      // 2ec: pop
      // 2ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2f0: bipush 0
      // 2f1: swap
      // 2f2: aastore
      // 2f3: invokevirtual me/rerere/matrix/C__/C_0K_21.m_0_263 ([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
      // 2f6: areturn
      // 2f7: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2fa: athrow
      // 2fb: aconst_null
      // 2fc: areturn
      // try (31 -> 38): 39 java/lang/IllegalStateException
      // try (45 -> 52): 53 java/lang/IllegalStateException
      // try (59 -> 66): 67 java/lang/IllegalStateException
      // try (93 -> 97): 97 java/lang/IllegalStateException
      // try (113 -> 117): 117 java/lang/IllegalStateException
      // try (133 -> 137): 137 java/lang/IllegalStateException
      // try (153 -> 157): 157 java/lang/IllegalStateException
      // try (173 -> 183): 184 java/lang/IllegalStateException
      // try (182 -> 189): 190 java/lang/IllegalStateException
      // try (192 -> 199): 200 java/lang/IllegalStateException
      // try (198 -> 204): 204 java/lang/IllegalStateException
      // try (209 -> 216): 217 java/lang/IllegalStateException
      // try (224 -> 231): 232 java/lang/IllegalStateException
      // try (237 -> 240): 240 java/lang/IllegalStateException
      // try (256 -> 260): 260 java/lang/IllegalStateException
      // try (276 -> 286): 287 java/lang/IllegalStateException
      // try (285 -> 292): 293 java/lang/IllegalStateException
      // try (295 -> 302): 303 java/lang/IllegalStateException
      // try (301 -> 307): 307 java/lang/IllegalStateException
      // try (312 -> 319): 320 java/lang/IllegalStateException
      // try (327 -> 334): 335 java/lang/IllegalStateException
      // try (343 -> 350): 351 java/lang/IllegalStateException
      // try (349 -> 357): 358 java/lang/IllegalStateException
      // try (360 -> 374): 374 java/lang/IllegalStateException
   }

   public Vector m_0_R0(Object[] var1) {
      return new Vector((this.fd_6_1687 + this.fd_1_1682) / 2.0, (this.fd_0_1686 + this.fd_9_1683) / 2.0, (this.fd_4_1685 + this.fd_2_1684) / 2.0);
   }

   public static sb m_0_R1(Object[] var0) {
      Vector var2 = (Vector)var0[0];
      float var1 = (Float)var0[1];
      float var3 = (Float)var0[2];
      double var4 = var2.getX() - var1 / 2.0F;
      double var6 = var2.getY();
      double var8 = var2.getZ() - var1 / 2.0F;
      double var10 = var2.getX() + var1 / 2.0F;
      double var12 = var2.getY() + var3;
      double var14 = var2.getZ() + var1 / 2.0F;
      return new sb(var4, var6, var8, var10, var12, var14);
   }

   public sb(@NotNull Vector var1, double var2, double var4) {
      this.fd_1_1682 = var1.getX() - var2;
      this.fd_6_1687 = var1.getX() + var2;
      this.fd_2_1684 = var1.getZ() - var2;
      this.fd_4_1685 = var1.getZ() + var2;
      this.fd_9_1683 = var1.getY();
      this.fd_0_1686 = var1.getY() + var4;
   }

   public void o(double var1) {
      this.fd_9_1683 = var1;
   }

   public boolean h(@NotNull sb param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/sb.a J
      // 003: ldc2_w 120450142244856
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 114435071855735
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 014: istore 6
      // 016: aload 0
      // 017: lload 4
      // 019: aload 0
      // 01a: invokevirtual me/rerere/matrix/_/sb.m_6_3500 (JLme/rerere/matrix/_/sb;)Z
      // 01d: iload 6
      // 01f: ifne 051
      // 022: ifne 049
      // 025: goto 02c
      // 028: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 02b: athrow
      // 02c: aload 0
      // 02d: iload 6
      // 02f: ifne 053
      // 032: goto 039
      // 035: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 038: athrow
      // 039: lload 4
      // 03b: aload 1
      // 03c: invokevirtual me/rerere/matrix/_/sb.m_6_3500 (JLme/rerere/matrix/_/sb;)Z
      // 03f: ifeq 052
      // 042: goto 049
      // 045: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 048: athrow
      // 049: bipush 0
      // 04a: goto 051
      // 04d: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 050: athrow
      // 051: ireturn
      // 052: aload 0
      // 053: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 056: aload 1
      // 057: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 05a: invokestatic java/lang/Math.max (DD)D
      // 05d: dstore 7
      // 05f: aload 0
      // 060: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 063: aload 1
      // 064: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 067: invokestatic java/lang/Math.max (DD)D
      // 06a: dstore 9
      // 06c: aload 0
      // 06d: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 070: aload 1
      // 071: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 074: invokestatic java/lang/Math.max (DD)D
      // 077: dstore 11
      // 079: aload 0
      // 07a: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 07d: aload 1
      // 07e: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 081: invokestatic java/lang/Math.min (DD)D
      // 084: dstore 13
      // 086: aload 0
      // 087: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 08a: aload 1
      // 08b: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 08e: invokestatic java/lang/Math.min (DD)D
      // 091: dstore 15
      // 093: aload 0
      // 094: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 097: aload 1
      // 098: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 09b: invokestatic java/lang/Math.min (DD)D
      // 09e: dstore 17
      // 0a0: aload 0
      // 0a1: invokevirtual me/rerere/matrix/_/sb.h ()D
      // 0a4: dconst_0
      // 0a5: dcmpl
      // 0a6: iload 6
      // 0a8: ifne 134
      // 0ab: ifne 12f
      // 0ae: goto 0b5
      // 0b1: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b4: athrow
      // 0b5: dload 13
      // 0b7: dload 7
      // 0b9: dcmpl
      // 0ba: iload 6
      // 0bc: ifne 0dc
      // 0bf: goto 0c6
      // 0c2: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0c5: athrow
      // 0c6: ifle 12d
      // 0c9: goto 0d0
      // 0cc: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0cf: athrow
      // 0d0: dload 17
      // 0d2: dload 11
      // 0d4: dcmpl
      // 0d5: goto 0dc
      // 0d8: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0db: athrow
      // 0dc: iload 6
      // 0de: ifne 0fb
      // 0e1: ifle 12d
      // 0e4: goto 0eb
      // 0e7: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 0ef: aload 1
      // 0f0: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 0f3: dcmpl
      // 0f4: goto 0fb
      // 0f7: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0fa: athrow
      // 0fb: iload 6
      // 0fd: ifne 11a
      // 100: ifle 12d
      // 103: goto 10a
      // 106: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 109: athrow
      // 10a: aload 0
      // 10b: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 10e: aload 1
      // 10f: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 112: dcmpg
      // 113: goto 11a
      // 116: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 119: athrow
      // 11a: iload 6
      // 11c: ifne 12a
      // 11f: ifge 12d
      // 122: goto 129
      // 125: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 128: athrow
      // 129: bipush 1
      // 12a: goto 12e
      // 12d: bipush 0
      // 12e: ireturn
      // 12f: dload 13
      // 131: dload 7
      // 133: dcmpl
      // 134: iload 6
      // 136: ifne 14f
      // 139: ifle 17d
      // 13c: goto 143
      // 13f: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 142: athrow
      // 143: dload 15
      // 145: dload 9
      // 147: dcmpl
      // 148: goto 14f
      // 14b: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 14e: athrow
      // 14f: iload 6
      // 151: ifne 16a
      // 154: ifle 17d
      // 157: goto 15e
      // 15a: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 15d: athrow
      // 15e: dload 17
      // 160: dload 11
      // 162: dcmpl
      // 163: goto 16a
      // 166: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 169: athrow
      // 16a: iload 6
      // 16c: ifne 17a
      // 16f: ifle 17d
      // 172: goto 179
      // 175: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 178: athrow
      // 179: bipush 1
      // 17a: goto 17e
      // 17d: bipush 0
      // 17e: ireturn
      // try (12 -> 19): 20 java/lang/IllegalStateException
      // try (18 -> 25): 26 java/lang/IllegalStateException
      // try (22 -> 32): 33 java/lang/IllegalStateException
      // try (28 -> 36): 37 java/lang/IllegalStateException
      // try (76 -> 83): 84 java/lang/IllegalStateException
      // try (82 -> 91): 92 java/lang/IllegalStateException
      // try (86 -> 95): 96 java/lang/IllegalStateException
      // try (94 -> 101): 102 java/lang/IllegalStateException
      // try (104 -> 107): 108 java/lang/IllegalStateException
      // try (106 -> 115): 116 java/lang/IllegalStateException
      // try (118 -> 121): 122 java/lang/IllegalStateException
      // try (120 -> 129): 130 java/lang/IllegalStateException
      // try (132 -> 135): 136 java/lang/IllegalStateException
      // try (145 -> 148): 149 java/lang/IllegalStateException
      // try (147 -> 154): 155 java/lang/IllegalStateException
      // try (157 -> 160): 161 java/lang/IllegalStateException
      // try (159 -> 166): 167 java/lang/IllegalStateException
      // try (169 -> 172): 173 java/lang/IllegalStateException
   }

   @NotNull
   public Location m_6_R2(Object[] var1) {
      World var2 = (World)var1[0];
      double[] var3 = this.m_6_R5(new Object[0]);
      return new Location(var2, var3[0], var3[1], var3[2]);
   }

   public boolean m_6_3514(@NotNull Vector param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/sb.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: aload 1
      // 07: invokevirtual org/bukkit/util/Vector.getX ()D
      // 0a: dstore 5
      // 0c: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0f: aload 1
      // 10: invokevirtual org/bukkit/util/Vector.getY ()D
      // 13: dstore 7
      // 15: aload 1
      // 16: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 19: dstore 9
      // 1b: istore 4
      // 1d: dload 5
      // 1f: aload 0
      // 20: getfield me/rerere/matrix/_/sb.fd_1_1682 D
      // 23: dcmpl
      // 24: iload 4
      // 26: ifne 41
      // 29: iflt e0
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 32: athrow
      // 33: dload 5
      // 35: aload 0
      // 36: getfield me/rerere/matrix/_/sb.fd_6_1687 D
      // 39: dcmpg
      // 3a: goto 41
      // 3d: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 40: athrow
      // 41: iload 4
      // 43: lload 2
      // 44: lconst_0
      // 45: lcmp
      // 46: ifle 66
      // 49: ifne 64
      // 4c: ifgt e0
      // 4f: goto 56
      // 52: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 55: athrow
      // 56: dload 7
      // 58: aload 0
      // 59: getfield me/rerere/matrix/_/sb.fd_9_1683 D
      // 5c: dcmpl
      // 5d: goto 64
      // 60: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 63: athrow
      // 64: iload 4
      // 66: lload 2
      // 67: lconst_0
      // 68: lcmp
      // 69: iflt 89
      // 6c: ifne 87
      // 6f: iflt e0
      // 72: goto 79
      // 75: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 78: athrow
      // 79: dload 7
      // 7b: aload 0
      // 7c: getfield me/rerere/matrix/_/sb.fd_0_1686 D
      // 7f: dcmpg
      // 80: goto 87
      // 83: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 86: athrow
      // 87: iload 4
      // 89: lload 2
      // 8a: lconst_0
      // 8b: lcmp
      // 8c: ifle ac
      // 8f: ifne aa
      // 92: ifgt e0
      // 95: goto 9c
      // 98: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 9b: athrow
      // 9c: dload 9
      // 9e: aload 0
      // 9f: getfield me/rerere/matrix/_/sb.fd_2_1684 D
      // a2: dcmpl
      // a3: goto aa
      // a6: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a9: athrow
      // aa: iload 4
      // ac: lload 2
      // ad: lconst_0
      // ae: lcmp
      // af: ifle cf
      // b2: ifne cd
      // b5: iflt e0
      // b8: goto bf
      // bb: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // be: athrow
      // bf: dload 9
      // c1: aload 0
      // c2: getfield me/rerere/matrix/_/sb.fd_4_1685 D
      // c5: dcmpg
      // c6: goto cd
      // c9: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // cc: athrow
      // cd: iload 4
      // cf: ifne dd
      // d2: ifgt e0
      // d5: goto dc
      // d8: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // db: athrow
      // dc: bipush 1
      // dd: goto e1
      // e0: bipush 0
      // e1: ireturn
      // try (15 -> 22): 23 java/lang/IllegalStateException
      // try (21 -> 29): 30 java/lang/IllegalStateException
      // try (32 -> 39): 40 java/lang/IllegalStateException
      // try (38 -> 46): 47 java/lang/IllegalStateException
      // try (49 -> 56): 57 java/lang/IllegalStateException
      // try (55 -> 63): 64 java/lang/IllegalStateException
      // try (66 -> 73): 74 java/lang/IllegalStateException
      // try (72 -> 80): 81 java/lang/IllegalStateException
      // try (83 -> 90): 91 java/lang/IllegalStateException
      // try (89 -> 97): 98 java/lang/IllegalStateException
      // try (100 -> 103): 104 java/lang/IllegalStateException
   }

   public double n() {
      return Math.abs(this.fd_6_1687 - this.fd_1_1682);
   }

   public double m_0_3515(long var1, @NotNull C_1z_112 var3, byte var4) {
      long var5 = (var1 << 8 | (long)var4 << 56 >>> 56) ^ a;
      long var7 = var5 ^ 69056816428402L;

      try {
         switch (var3) {
            case width:
               return this.n();
            case radius:
               return this.h();
            case angle:
               return this.w();
         }
      } catch (IllegalStateException var9) {
         throw a(var9);
      }

      throw new IllegalStateException(m_2_R1(new Object[]{var7, var3.name()}));
   }

   @NotNull
   public sb z(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/sb.a J
      // 03: ldc2_w 122557859039076
      // 06: lxor
      // 07: lstore 7
      // 09: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0c: istore 9
      // 0e: dload 1
      // 0f: dconst_0
      // 10: dcmpg
      // 11: iload 9
      // 13: ifeq 34
      // 16: ifge 31
      // 19: goto 20
      // 1c: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1f: athrow
      // 20: aload 0
      // 21: aload 0
      // 22: getfield me/rerere/matrix/_/sb.fd_1_1682 D
      // 25: dload 1
      // 26: dadd
      // 27: putfield me/rerere/matrix/_/sb.fd_1_1682 D
      // 2a: goto 31
      // 2d: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 30: athrow
      // 31: dload 1
      // 32: dconst_0
      // 33: dcmpl
      // 34: iload 9
      // 36: ifeq 57
      // 39: ifle 54
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 42: athrow
      // 43: aload 0
      // 44: aload 0
      // 45: getfield me/rerere/matrix/_/sb.fd_6_1687 D
      // 48: dload 1
      // 49: dadd
      // 4a: putfield me/rerere/matrix/_/sb.fd_6_1687 D
      // 4d: goto 54
      // 50: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 53: athrow
      // 54: dload 3
      // 55: dconst_0
      // 56: dcmpg
      // 57: iload 9
      // 59: ifeq 7a
      // 5c: ifge 77
      // 5f: goto 66
      // 62: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 65: athrow
      // 66: aload 0
      // 67: aload 0
      // 68: getfield me/rerere/matrix/_/sb.fd_9_1683 D
      // 6b: dload 3
      // 6c: dadd
      // 6d: putfield me/rerere/matrix/_/sb.fd_9_1683 D
      // 70: goto 77
      // 73: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 76: athrow
      // 77: dload 3
      // 78: dconst_0
      // 79: dcmpl
      // 7a: iload 9
      // 7c: ifeq 9e
      // 7f: ifle 9a
      // 82: goto 89
      // 85: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 88: athrow
      // 89: aload 0
      // 8a: aload 0
      // 8b: getfield me/rerere/matrix/_/sb.fd_0_1686 D
      // 8e: dload 3
      // 8f: dadd
      // 90: putfield me/rerere/matrix/_/sb.fd_0_1686 D
      // 93: goto 9a
      // 96: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 99: athrow
      // 9a: dload 5
      // 9c: dconst_0
      // 9d: dcmpg
      // 9e: iload 9
      // a0: ifeq c3
      // a3: ifge bf
      // a6: goto ad
      // a9: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // ac: athrow
      // ad: aload 0
      // ae: aload 0
      // af: getfield me/rerere/matrix/_/sb.fd_2_1684 D
      // b2: dload 5
      // b4: dadd
      // b5: putfield me/rerere/matrix/_/sb.fd_2_1684 D
      // b8: goto bf
      // bb: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // be: athrow
      // bf: dload 5
      // c1: dconst_0
      // c2: dcmpl
      // c3: ifle d8
      // c6: aload 0
      // c7: aload 0
      // c8: getfield me/rerere/matrix/_/sb.fd_4_1685 D
      // cb: dload 5
      // cd: dadd
      // ce: putfield me/rerere/matrix/_/sb.fd_4_1685 D
      // d1: goto d8
      // d4: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // d7: athrow
      // d8: aload 0
      // d9: areturn
      // try (6 -> 12): 13 java/lang/IllegalStateException
      // try (11 -> 21): 22 java/lang/IllegalStateException
      // try (27 -> 30): 31 java/lang/IllegalStateException
      // try (29 -> 39): 40 java/lang/IllegalStateException
      // try (45 -> 48): 49 java/lang/IllegalStateException
      // try (47 -> 57): 58 java/lang/IllegalStateException
      // try (63 -> 66): 67 java/lang/IllegalStateException
      // try (65 -> 75): 76 java/lang/IllegalStateException
      // try (81 -> 84): 85 java/lang/IllegalStateException
      // try (83 -> 93): 94 java/lang/IllegalStateException
      // try (99 -> 106): 107 java/lang/IllegalStateException
   }

   @NotNull
   public sb x(double var1, double var3, double var5) {
      double var7 = this.fd_1_1682 - var1;
      double var9 = this.fd_9_1683 - var3;
      double var11 = this.fd_2_1684 - var5;
      double var13 = this.fd_6_1687 + var1;
      double var15 = this.fd_0_1686 + var3;
      double var17 = this.fd_4_1685 + var5;
      return new sb(var7, var9, var11, var13, var15, var17);
   }

   public sb m_6_R0(sb var1) {
      return new sb(
         Math.min(this.fd_1_1682, var1.fd_1_1682),
         Math.min(this.fd_9_1683, var1.fd_9_1683),
         Math.min(this.fd_2_1684, var1.fd_2_1684),
         Math.max(this.fd_6_1687, var1.fd_6_1687),
         Math.max(this.fd_0_1686, var1.fd_0_1686),
         Math.max(this.fd_4_1685, var1.fd_4_1685)
      );
   }

   public void m_2_3518(long var1, @NotNull C_1z_112 var3, double var4) {
      var1 = a ^ var1;

      label23: {
         label22: {
            try {
               switch (var3) {
                  case width:
                     this.fd_6_1687 = var4;
                     return;
                  case radius:
                     break label23;
                  case angle:
                     break label22;
               }
            } catch (IllegalStateException var6) {
               throw a(var6);
            }

            System.out.println(a(24766, 8741711168481415093L ^ var1));
            return;
         }

         this.fd_4_1685 = var4;
         return;
      }

      this.fd_0_1686 = var4;
   }

   @NotNull
   public sb m_1_R0(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_9_1683 -= var2;
      return this;
   }

   public sb(double var1, double var3, double var5, double var7, double var9, double var11) {
      double var13 = Math.min(var1, var7);
      double var15 = Math.max(var1, var7);
      double var17 = Math.min(var3, var9);
      double var19 = Math.max(var3, var9);
      double var21 = Math.min(var5, var11);
      double var23 = Math.max(var5, var11);
      this.fd_1_1682 = var13;
      this.fd_9_1683 = var17;
      this.fd_2_1684 = var21;
      this.fd_6_1687 = var15;
      this.fd_0_1686 = var19;
      this.fd_4_1685 = var23;
   }

   public double w() {
      return Math.abs(this.fd_4_1685 - this.fd_2_1684);
   }

   public double m_2_R2(Object[] var1) {
      return Math.sqrt(
         Math.pow(this.fd_6_1687 - this.fd_1_1682, 2.0) + Math.pow(this.fd_0_1686 - this.fd_9_1683, 2.0) + Math.pow(this.fd_4_1685 - this.fd_2_1684, 2.0)
      );
   }

   @NotNull
   public sb m_6_R3(Object[] var1) {
      double var2 = (Double)var1[0];
      double var4 = (Double)var1[1];
      double var6 = (Double)var1[2];
      this.fd_1_1682 -= var2;
      this.fd_6_1687 += var2;
      this.fd_9_1683 -= var4;
      this.fd_0_1686 += var4;
      this.fd_2_1684 -= var6;
      this.fd_4_1685 += var6;
      return this;
   }

   public sb x(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/sb.a J
      // 03: ldc2_w 83699883375112
      // 06: lxor
      // 07: lstore 3
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 5
      // 0d: dload 1
      // 0e: dconst_0
      // 0f: iload 5
      // 11: ifne 3d
      // 14: dcmpg
      // 15: ifgt 38
      // 18: goto 1f
      // 1b: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1e: athrow
      // 1f: new java/lang/IllegalArgumentException
      // 22: dup
      // 23: sipush 23742
      // 26: ldc2_w 5021066664718684547
      // 29: lload 3
      // 2a: lxor
      // 2b: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/sb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 33: athrow
      // 34: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 37: athrow
      // 38: aload 0
      // 39: getfield me/rerere/matrix/_/sb.fd_1_1682 D
      // 3c: dload 1
      // 3d: dadd
      // 3e: dstore 6
      // 40: aload 0
      // 41: getfield me/rerere/matrix/_/sb.fd_9_1683 D
      // 44: dload 1
      // 45: dadd
      // 46: dstore 8
      // 48: aload 0
      // 49: getfield me/rerere/matrix/_/sb.fd_2_1684 D
      // 4c: dload 1
      // 4d: dadd
      // 4e: dstore 10
      // 50: aload 0
      // 51: getfield me/rerere/matrix/_/sb.fd_6_1687 D
      // 54: dload 1
      // 55: dsub
      // 56: dstore 12
      // 58: aload 0
      // 59: getfield me/rerere/matrix/_/sb.fd_0_1686 D
      // 5c: dload 1
      // 5d: dsub
      // 5e: dstore 14
      // 60: aload 0
      // 61: getfield me/rerere/matrix/_/sb.fd_4_1685 D
      // 64: dload 1
      // 65: dsub
      // 66: dstore 16
      // 68: dload 6
      // 6a: dload 12
      // 6c: dcmpl
      // 6d: iload 5
      // 6f: ifne 88
      // 72: ifgt a6
      // 75: goto 7c
      // 78: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 7b: athrow
      // 7c: dload 8
      // 7e: dload 14
      // 80: dcmpl
      // 81: goto 88
      // 84: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 87: athrow
      // 88: iload 5
      // 8a: ifne a3
      // 8d: ifgt a6
      // 90: goto 97
      // 93: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 96: athrow
      // 97: dload 10
      // 99: dload 16
      // 9b: dcmpl
      // 9c: goto a3
      // 9f: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a2: athrow
      // a3: ifle bf
      // a6: new java/lang/IllegalArgumentException
      // a9: dup
      // aa: sipush 27414
      // ad: ldc2_w 4911577387977860642
      // b0: lload 3
      // b1: lxor
      // b2: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/sb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // ba: athrow
      // bb: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // be: athrow
      // bf: new me/rerere/matrix/_/sb
      // c2: dup
      // c3: dload 6
      // c5: dload 8
      // c7: dload 10
      // c9: dload 12
      // cb: dload 14
      // cd: dload 16
      // cf: invokespecial me/rerere/matrix/_/sb.<init> (DDDDDD)V
      // d2: areturn
      // try (6 -> 12): 13 java/lang/IllegalStateException
      // try (10 -> 24): 24 java/lang/IllegalStateException
      // try (56 -> 62): 63 java/lang/IllegalStateException
      // try (61 -> 68): 69 java/lang/IllegalStateException
      // try (71 -> 74): 75 java/lang/IllegalStateException
      // try (73 -> 80): 81 java/lang/IllegalStateException
      // try (83 -> 93): 93 java/lang/IllegalStateException
   }

   public boolean m_6_R4(Object[] param1) {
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
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Double
      // 1c: invokevirtual java/lang/Double.doubleValue ()D
      // 1f: dstore 6
      // 21: pop
      // 22: getstatic me/rerere/matrix/_/sb.a J
      // 25: lload 4
      // 27: lxor
      // 28: lstore 4
      // 2a: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 2d: istore 8
      // 2f: dload 2
      // 30: aload 0
      // 31: getfield me/rerere/matrix/_/sb.fd_1_1682 D
      // 34: dcmpl
      // 35: iload 8
      // 37: ifne 51
      // 3a: iflt ac
      // 3d: goto 44
      // 40: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 43: athrow
      // 44: dload 2
      // 45: aload 0
      // 46: getfield me/rerere/matrix/_/sb.fd_6_1687 D
      // 49: dcmpg
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 50: athrow
      // 51: iload 8
      // 53: lload 4
      // 55: lconst_0
      // 56: lcmp
      // 57: iflt 77
      // 5a: ifne 75
      // 5d: ifgt ac
      // 60: goto 67
      // 63: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 66: athrow
      // 67: dload 6
      // 69: aload 0
      // 6a: getfield me/rerere/matrix/_/sb.fd_2_1684 D
      // 6d: dcmpl
      // 6e: goto 75
      // 71: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 74: athrow
      // 75: iload 8
      // 77: lload 4
      // 79: lconst_0
      // 7a: lcmp
      // 7b: iflt 9b
      // 7e: ifne 99
      // 81: iflt ac
      // 84: goto 8b
      // 87: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 8a: athrow
      // 8b: dload 6
      // 8d: aload 0
      // 8e: getfield me/rerere/matrix/_/sb.fd_4_1685 D
      // 91: dcmpg
      // 92: goto 99
      // 95: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 98: athrow
      // 99: iload 8
      // 9b: ifne a9
      // 9e: ifgt ac
      // a1: goto a8
      // a4: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a7: athrow
      // a8: bipush 1
      // a9: goto ad
      // ac: bipush 0
      // ad: ireturn
      // try (26 -> 33): 34 java/lang/IllegalStateException
      // try (32 -> 40): 41 java/lang/IllegalStateException
      // try (43 -> 50): 51 java/lang/IllegalStateException
      // try (49 -> 57): 58 java/lang/IllegalStateException
      // try (60 -> 67): 68 java/lang/IllegalStateException
      // try (66 -> 74): 75 java/lang/IllegalStateException
      // try (77 -> 80): 81 java/lang/IllegalStateException
   }

   public double m_6_3521(@NotNull Vector var1) {
      double var2 = Math.min(Math.abs(var1.getX() - this.fd_6_1687), Math.abs(var1.getX() - this.fd_1_1682));
      double var4 = Math.min(Math.abs(var1.getY() - this.fd_0_1686), Math.abs(var1.getY() - this.fd_9_1683));
      double var6 = Math.min(Math.abs(var1.getZ() - this.fd_4_1685), Math.abs(var1.getZ() - this.fd_2_1684));
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   public boolean h(sb... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/sb.a J
      // 03: ldc2_w 91508875322063
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: astore 5
      // 0b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0e: aload 5
      // 10: arraylength
      // 11: istore 6
      // 13: istore 4
      // 15: bipush 0
      // 16: istore 7
      // 18: iload 7
      // 1a: iload 6
      // 1c: if_icmpge 55
      // 1f: aload 5
      // 21: iload 7
      // 23: aaload
      // 24: astore 8
      // 26: iload 4
      // 28: ifeq 50
      // 2b: aload 0
      // 2c: aload 8
      // 2e: invokevirtual me/rerere/matrix/_/sb.h (Lme/rerere/matrix/_/sb;)Z
      // 31: iload 4
      // 33: ifeq 56
      // 36: goto 3d
      // 39: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3c: athrow
      // 3d: ifeq 4d
      // 40: goto 47
      // 43: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 46: athrow
      // 47: bipush 1
      // 48: ireturn
      // 49: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 4c: athrow
      // 4d: iinc 7 1
      // 50: iload 4
      // 52: ifne 18
      // 55: bipush 0
      // 56: ireturn
      // try (20 -> 27): 28 java/lang/IllegalStateException
      // try (22 -> 31): 32 java/lang/IllegalStateException
      // try (30 -> 36): 36 java/lang/IllegalStateException
   }

   public double m_2_3522(@NotNull C_1z_112 var1, long var2) {
      var2 = a ^ var2;

      try {
         switch (var1) {
            case width:
               return this.fd_6_1687;
            case radius:
               return this.fd_0_1686;
            case angle:
               return this.fd_4_1685;
         }
      } catch (IllegalStateException var4) {
         throw a(var4);
      }

      System.out.println(a(31090, 2388386357696976957L ^ var2));
      return 0.0;
   }

   public double[] m_6_R5(Object[] var1) {
      return new double[]{(this.fd_6_1687 + this.fd_1_1682) / 2.0, (this.fd_0_1686 + this.fd_9_1683) / 2.0, (this.fd_4_1685 + this.fd_2_1684) / 2.0};
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 110800511731767L;
      long var3 = var1 ^ 19488500591477L;
      double var10000 = this.fd_1_1682;
      double var10001 = this.fd_9_1683;
      double var10002 = this.fd_2_1684;
      double var10003 = this.fd_6_1687;
      double var10004 = this.fd_0_1686;
      double var10005 = this.fd_4_1685;
      Object[] var10008 = new Object[]{null, null, null, null, null, null, var3};
      var10008[5] = var10005;
      var10008[4] = var10004;
      var10008[3] = var10003;
      var10008[2] = var10002;
      var10008[1] = var10001;
      var10008[0] = var10000;
      return m_6_R6(var10008);
   }

   public double y() {
      return this.fd_6_1687;
   }

   public double o() {
      return this.fd_4_1685;
   }

   public double m_6_3523(long var1, @NotNull C_1z_112 var3, byte var4) {
      long var5 = (var1 << 8 | (long)var4 << 56 >>> 56) ^ a;

      try {
         switch (var3) {
            case width:
               return this.fd_1_1682;
            case radius:
               return this.fd_9_1683;
            case angle:
               return this.fd_2_1684;
         }
      } catch (IllegalStateException var7) {
         throw a(var7);
      }

      System.out.println(a(28218, 366841247202195800L ^ var5));
      return 0.0;
   }

   public void m_5_3524(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_0_1686 = var2;
   }

   public static void main(String[] var0) {
      long var1 = a ^ 105666782040802L;
      long var3 = var1 ^ 135618048686852L;
      sb var5 = new sb(0.0, -1.0, 0.0, 1.0, 1.0, 1.0);
      sb var6 = new sb(0.0, 0.0, 0.0, 1.0, 0.0, 1.0);
      PrintStream var10000 = System.out;
      boolean var10001 = var5.h(var6);
      Object[] var10004 = new Object[]{null, var6.m_2_R0(new Object[]{var3})};
      var10004[0] = var10001;
      var10000.println(m_0_R3(var10004));
   }

   public boolean m_0_R2(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 4
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 6
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Double
      // 027: invokevirtual java/lang/Double.doubleValue ()D
      // 02a: dstore 8
      // 02c: pop
      // 02d: getstatic me/rerere/matrix/_/sb.a J
      // 030: lload 6
      // 032: lxor
      // 033: lstore 6
      // 035: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 038: istore 10
      // 03a: dload 2
      // 03b: aload 0
      // 03c: getfield me/rerere/matrix/_/sb.fd_1_1682 D
      // 03f: dcmpl
      // 040: iload 10
      // 042: ifeq 05c
      // 045: iflt 0ff
      // 048: goto 04f
      // 04b: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 04e: athrow
      // 04f: dload 2
      // 050: aload 0
      // 051: getfield me/rerere/matrix/_/sb.fd_6_1687 D
      // 054: dcmpg
      // 055: goto 05c
      // 058: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 05b: athrow
      // 05c: iload 10
      // 05e: lload 6
      // 060: lconst_0
      // 061: lcmp
      // 062: ifle 082
      // 065: ifeq 080
      // 068: ifgt 0ff
      // 06b: goto 072
      // 06e: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 071: athrow
      // 072: dload 4
      // 074: aload 0
      // 075: getfield me/rerere/matrix/_/sb.fd_9_1683 D
      // 078: dcmpl
      // 079: goto 080
      // 07c: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 07f: athrow
      // 080: iload 10
      // 082: lload 6
      // 084: lconst_0
      // 085: lcmp
      // 086: ifle 0a6
      // 089: ifeq 0a4
      // 08c: iflt 0ff
      // 08f: goto 096
      // 092: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 095: athrow
      // 096: dload 4
      // 098: aload 0
      // 099: getfield me/rerere/matrix/_/sb.fd_0_1686 D
      // 09c: dcmpg
      // 09d: goto 0a4
      // 0a0: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0a3: athrow
      // 0a4: iload 10
      // 0a6: lload 6
      // 0a8: lconst_0
      // 0a9: lcmp
      // 0aa: iflt 0ca
      // 0ad: ifeq 0c8
      // 0b0: ifgt 0ff
      // 0b3: goto 0ba
      // 0b6: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b9: athrow
      // 0ba: dload 8
      // 0bc: aload 0
      // 0bd: getfield me/rerere/matrix/_/sb.fd_2_1684 D
      // 0c0: dcmpl
      // 0c1: goto 0c8
      // 0c4: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0c7: athrow
      // 0c8: iload 10
      // 0ca: lload 6
      // 0cc: lconst_0
      // 0cd: lcmp
      // 0ce: iflt 0ee
      // 0d1: ifeq 0ec
      // 0d4: iflt 0ff
      // 0d7: goto 0de
      // 0da: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0dd: athrow
      // 0de: dload 8
      // 0e0: aload 0
      // 0e1: getfield me/rerere/matrix/_/sb.fd_4_1685 D
      // 0e4: dcmpg
      // 0e5: goto 0ec
      // 0e8: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0eb: athrow
      // 0ec: iload 10
      // 0ee: ifeq 0fc
      // 0f1: ifgt 0ff
      // 0f4: goto 0fb
      // 0f7: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0fa: athrow
      // 0fb: bipush 1
      // 0fc: goto 100
      // 0ff: bipush 0
      // 100: ireturn
      // try (32 -> 39): 40 java/lang/IllegalStateException
      // try (38 -> 46): 47 java/lang/IllegalStateException
      // try (49 -> 56): 57 java/lang/IllegalStateException
      // try (55 -> 63): 64 java/lang/IllegalStateException
      // try (66 -> 73): 74 java/lang/IllegalStateException
      // try (72 -> 80): 81 java/lang/IllegalStateException
      // try (83 -> 90): 91 java/lang/IllegalStateException
      // try (89 -> 97): 98 java/lang/IllegalStateException
      // try (100 -> 107): 108 java/lang/IllegalStateException
      // try (106 -> 114): 115 java/lang/IllegalStateException
      // try (117 -> 120): 121 java/lang/IllegalStateException
   }

   public double t() {
      return this.fd_1_1682;
   }

   public double m_4_3525(@NotNull sb var1) {
      return Math.min(Math.abs(var1.x() - this.fd_0_1686), Math.abs(var1.z() - this.fd_9_1683));
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 55179283151543L;
      int var3 = b(14551, 8744673069438928613L ^ var1);
      int var4 = 1;
      long var5 = Double.doubleToLongBits(this.t());
      var4 = var4 * b(6964, 6718735110250702084L ^ var1) + (int)(var5 >>> b(31303, 752689456856220788L ^ var1) ^ var5);
      long var7 = Double.doubleToLongBits(this.x());
      var4 = var4 * b(6964, 6718735110250702084L ^ var1) + (int)(var7 >>> b(9724, 6062046019680148429L ^ var1) ^ var7);
      long var9 = Double.doubleToLongBits(this.v());
      var4 = var4 * b(6964, 6718735110250702084L ^ var1) + (int)(var9 >>> b(9724, 6062046019680148429L ^ var1) ^ var9);
      long var11 = Double.doubleToLongBits(this.y());
      var4 = var4 * b(6964, 6718735110250702084L ^ var1) + (int)(var11 >>> b(9724, 6062046019680148429L ^ var1) ^ var11);
      long var13 = Double.doubleToLongBits(this.z());
      var4 = var4 * b(6964, 6718735110250702084L ^ var1) + (int)(var13 >>> b(9724, 6062046019680148429L ^ var1) ^ var13);
      long var15 = Double.doubleToLongBits(this.o());
      return var4 * b(6964, 6718735110250702084L ^ var1) + (int)(var15 >>> b(9724, 6062046019680148429L ^ var1) ^ var15);
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/sb.a J
      // 003: ldc2_w 78327582139577
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00b: istore 4
      // 00d: aload 1
      // 00e: iload 4
      // 010: ifne 025
      // 013: aload 0
      // 014: if_acmpne 024
      // 017: goto 01e
      // 01a: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 023: athrow
      // 024: aload 1
      // 025: iload 4
      // 027: ifne 03e
      // 02a: instanceof me/rerere/matrix/_/sb
      // 02d: ifne 03d
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 036: athrow
      // 037: bipush 0
      // 038: ireturn
      // 039: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast me/rerere/matrix/_/sb
      // 041: astore 5
      // 043: aload 0
      // 044: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 047: aload 5
      // 049: invokevirtual me/rerere/matrix/_/sb.t ()D
      // 04c: invokestatic java/lang/Double.compare (DD)I
      // 04f: iload 4
      // 051: ifne 070
      // 054: ifeq 064
      // 057: goto 05e
      // 05a: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 05d: athrow
      // 05e: bipush 0
      // 05f: ireturn
      // 060: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 063: athrow
      // 064: aload 0
      // 065: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 068: aload 5
      // 06a: invokevirtual me/rerere/matrix/_/sb.x ()D
      // 06d: invokestatic java/lang/Double.compare (DD)I
      // 070: iload 4
      // 072: ifne 091
      // 075: ifeq 085
      // 078: goto 07f
      // 07b: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 07e: athrow
      // 07f: bipush 0
      // 080: ireturn
      // 081: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 084: athrow
      // 085: aload 0
      // 086: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 089: aload 5
      // 08b: invokevirtual me/rerere/matrix/_/sb.v ()D
      // 08e: invokestatic java/lang/Double.compare (DD)I
      // 091: iload 4
      // 093: ifne 0b2
      // 096: ifeq 0a6
      // 099: goto 0a0
      // 09c: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 09f: athrow
      // 0a0: bipush 0
      // 0a1: ireturn
      // 0a2: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 0aa: aload 5
      // 0ac: invokevirtual me/rerere/matrix/_/sb.y ()D
      // 0af: invokestatic java/lang/Double.compare (DD)I
      // 0b2: iload 4
      // 0b4: ifne 0d3
      // 0b7: ifeq 0c7
      // 0ba: goto 0c1
      // 0bd: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0c0: athrow
      // 0c1: bipush 0
      // 0c2: ireturn
      // 0c3: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0c6: athrow
      // 0c7: aload 0
      // 0c8: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 0cb: aload 5
      // 0cd: invokevirtual me/rerere/matrix/_/sb.z ()D
      // 0d0: invokestatic java/lang/Double.compare (DD)I
      // 0d3: iload 4
      // 0d5: ifne 0f4
      // 0d8: ifeq 0e8
      // 0db: goto 0e2
      // 0de: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e1: athrow
      // 0e2: bipush 0
      // 0e3: ireturn
      // 0e4: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 0ec: aload 5
      // 0ee: invokevirtual me/rerere/matrix/_/sb.o ()D
      // 0f1: invokestatic java/lang/Double.compare (DD)I
      // 0f4: iload 4
      // 0f6: ifne 10a
      // 0f9: ifeq 109
      // 0fc: goto 103
      // 0ff: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 102: athrow
      // 103: bipush 0
      // 104: ireturn
      // 105: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 108: athrow
      // 109: bipush 1
      // 10a: ireturn
      // try (6 -> 11): 12 java/lang/IllegalStateException
      // try (9 -> 16): 16 java/lang/IllegalStateException
      // try (19 -> 23): 24 java/lang/IllegalStateException
      // try (21 -> 28): 28 java/lang/IllegalStateException
      // try (33 -> 41): 42 java/lang/IllegalStateException
      // try (40 -> 46): 46 java/lang/IllegalStateException
      // try (53 -> 56): 57 java/lang/IllegalStateException
      // try (55 -> 61): 61 java/lang/IllegalStateException
      // try (68 -> 71): 72 java/lang/IllegalStateException
      // try (70 -> 76): 76 java/lang/IllegalStateException
      // try (83 -> 86): 87 java/lang/IllegalStateException
      // try (85 -> 91): 91 java/lang/IllegalStateException
      // try (98 -> 101): 102 java/lang/IllegalStateException
      // try (100 -> 106): 106 java/lang/IllegalStateException
      // try (113 -> 116): 117 java/lang/IllegalStateException
      // try (115 -> 121): 121 java/lang/IllegalStateException
   }

   public double z() {
      return this.fd_0_1686;
   }

   public double x() {
      return this.fd_9_1683;
   }

   @NotNull
   public sb m_4_R1(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_0_1686 += var2;
      return this;
   }

   public void m_2_R3(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_6_1687 = var2;
   }

   public boolean m_2_3526(long param1, @NotNull Vector param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/sb.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: aload 3
      // 07: invokevirtual org/bukkit/util/Vector.getX ()D
      // 0a: dstore 5
      // 0c: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0f: aload 3
      // 10: invokevirtual org/bukkit/util/Vector.getY ()D
      // 13: dstore 7
      // 15: aload 3
      // 16: invokevirtual org/bukkit/util/Vector.getZ ()D
      // 19: dstore 9
      // 1b: istore 4
      // 1d: dload 5
      // 1f: aload 0
      // 20: getfield me/rerere/matrix/_/sb.fd_1_1682 D
      // 23: dcmpl
      // 24: iload 4
      // 26: ifeq 41
      // 29: iflt e0
      // 2c: goto 33
      // 2f: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 32: athrow
      // 33: dload 5
      // 35: aload 0
      // 36: getfield me/rerere/matrix/_/sb.fd_6_1687 D
      // 39: dcmpg
      // 3a: goto 41
      // 3d: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 40: athrow
      // 41: iload 4
      // 43: lload 1
      // 44: lconst_0
      // 45: lcmp
      // 46: ifle 66
      // 49: ifeq 64
      // 4c: ifgt e0
      // 4f: goto 56
      // 52: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 55: athrow
      // 56: dload 7
      // 58: aload 0
      // 59: getfield me/rerere/matrix/_/sb.fd_9_1683 D
      // 5c: dcmpl
      // 5d: goto 64
      // 60: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 63: athrow
      // 64: iload 4
      // 66: lload 1
      // 67: lconst_0
      // 68: lcmp
      // 69: iflt 89
      // 6c: ifeq 87
      // 6f: iflt e0
      // 72: goto 79
      // 75: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 78: athrow
      // 79: dload 7
      // 7b: aload 0
      // 7c: getfield me/rerere/matrix/_/sb.fd_0_1686 D
      // 7f: dcmpg
      // 80: goto 87
      // 83: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 86: athrow
      // 87: iload 4
      // 89: lload 1
      // 8a: lconst_0
      // 8b: lcmp
      // 8c: iflt ac
      // 8f: ifeq aa
      // 92: ifgt e0
      // 95: goto 9c
      // 98: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 9b: athrow
      // 9c: dload 9
      // 9e: aload 0
      // 9f: getfield me/rerere/matrix/_/sb.fd_2_1684 D
      // a2: dcmpl
      // a3: goto aa
      // a6: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a9: athrow
      // aa: iload 4
      // ac: lload 1
      // ad: lconst_0
      // ae: lcmp
      // af: ifle cf
      // b2: ifeq cd
      // b5: iflt e0
      // b8: goto bf
      // bb: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // be: athrow
      // bf: dload 9
      // c1: aload 0
      // c2: getfield me/rerere/matrix/_/sb.fd_4_1685 D
      // c5: dcmpg
      // c6: goto cd
      // c9: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // cc: athrow
      // cd: iload 4
      // cf: ifeq dd
      // d2: ifgt e0
      // d5: goto dc
      // d8: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // db: athrow
      // dc: bipush 1
      // dd: goto e1
      // e0: bipush 0
      // e1: ireturn
      // try (15 -> 22): 23 java/lang/IllegalStateException
      // try (21 -> 29): 30 java/lang/IllegalStateException
      // try (32 -> 39): 40 java/lang/IllegalStateException
      // try (38 -> 46): 47 java/lang/IllegalStateException
      // try (49 -> 56): 57 java/lang/IllegalStateException
      // try (55 -> 63): 64 java/lang/IllegalStateException
      // try (66 -> 73): 74 java/lang/IllegalStateException
      // try (72 -> 80): 81 java/lang/IllegalStateException
      // try (83 -> 90): 91 java/lang/IllegalStateException
      // try (89 -> 97): 98 java/lang/IllegalStateException
      // try (100 -> 103): 104 java/lang/IllegalStateException
   }

   public double m_2_3527(@NotNull sb var1) {
      return Math.min(Math.abs(var1.t() - this.fd_6_1687), Math.abs(var1.y() - this.fd_1_1682));
   }

   public Vector m_2_R4(Object[] var1) {
      return new Vector(this.fd_1_1682, this.fd_9_1683, this.fd_2_1684);
   }

   public double m_6_R1(@NotNull sb var1) {
      double var2 = Math.min(var1.z(), this.z());
      double var4 = Math.max(var1.x(), this.x());
      return Math.abs(var2 - var4);
   }

   public boolean m_6_3528(@NotNull World param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/sb.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: aload 0
      // 07: getfield me/rerere/matrix/_/sb.fd_6_1687 D
      // 0a: invokestatic java/lang/Math.ceil (D)D
      // 0d: d2i
      // 0e: istore 5
      // 10: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 13: aload 0
      // 14: getfield me/rerere/matrix/_/sb.fd_0_1686 D
      // 17: invokestatic java/lang/Math.ceil (D)D
      // 1a: d2i
      // 1b: istore 6
      // 1d: istore 4
      // 1f: aload 0
      // 20: getfield me/rerere/matrix/_/sb.fd_4_1685 D
      // 23: invokestatic java/lang/Math.ceil (D)D
      // 26: d2i
      // 27: istore 7
      // 29: aload 0
      // 2a: getfield me/rerere/matrix/_/sb.fd_1_1682 D
      // 2d: invokestatic java/lang/Math.floor (D)D
      // 30: d2i
      // 31: istore 8
      // 33: iload 8
      // 35: iload 5
      // 37: if_icmpgt e4
      // 3a: aload 0
      // 3b: getfield me/rerere/matrix/_/sb.fd_9_1683 D
      // 3e: invokestatic java/lang/Math.floor (D)D
      // 41: d2i
      // 42: iload 4
      // 44: ifeq e5
      // 47: istore 9
      // 49: iload 9
      // 4b: iload 6
      // 4d: if_icmpgt d6
      // 50: aload 0
      // 51: getfield me/rerere/matrix/_/sb.fd_2_1684 D
      // 54: invokestatic java/lang/Math.floor (D)D
      // 57: d2i
      // 58: iload 4
      // 5a: ifeq 35
      // 5d: istore 10
      // 5f: iload 10
      // 61: iload 7
      // 63: if_icmpgt c8
      // 66: aload 1
      // 67: iload 8
      // 69: iload 9
      // 6b: iload 10
      // 6d: invokeinterface org/bukkit/World.getBlockAt (III)Lorg/bukkit/block/Block; 4
      // 72: astore 11
      // 74: aload 11
      // 76: invokeinterface org/bukkit/block/Block.getType ()Lorg/bukkit/Material; 1
      // 7b: invokestatic me/rerere/matrix/_/ja.n (Lorg/bukkit/Material;)Z
      // 7e: iload 4
      // 80: ifeq 4b
      // 83: iload 4
      // 85: lload 2
      // 86: lconst_0
      // 87: lcmp
      // 88: iflt 5a
      // 8b: lload 2
      // 8c: lconst_0
      // 8d: lcmp
      // 8e: ifle b1
      // 91: ifeq af
      // 94: ifne a4
      // 97: goto 9e
      // 9a: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 9d: athrow
      // 9e: bipush 1
      // 9f: ireturn
      // a0: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a3: athrow
      // a4: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // a7: invokevirtual me/rerere/matrix/Matrix.m_h_R17 ()Lme/rerere/matrix/_/vn;
      // aa: aload 11
      // ac: invokevirtual me/rerere/matrix/_/vn.h (Lorg/bukkit/block/Block;)Z
      // af: iload 4
      // b1: ifeq bf
      // b4: ifeq c0
      // b7: goto be
      // ba: invokestatic me/rerere/matrix/_/sb.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // bd: athrow
      // be: bipush 1
      // bf: ireturn
      // c0: iinc 10 1
      // c3: iload 4
      // c5: ifne 5f
      // c8: iinc 9 1
      // cb: iload 4
      // cd: lload 2
      // ce: lconst_0
      // cf: lcmp
      // d0: ifle 4b
      // d3: ifne 49
      // d6: iinc 8 1
      // d9: iload 4
      // db: lload 2
      // dc: lconst_0
      // dd: lcmp
      // de: iflt 58
      // e1: ifne 33
      // e4: bipush 0
      // e5: ireturn
      // try (60 -> 71): 72 java/lang/IllegalStateException
      // try (70 -> 76): 76 java/lang/IllegalStateException
      // try (82 -> 85): 86 java/lang/IllegalStateException
   }

   public void m_0_R4(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_2_1684 = var2;
   }

   @NotNull
   public List m_6_R7(Object[] var1) {
      World var2 = (World)var1[0];
      ArrayList var3 = new ArrayList();
      var3.add(new Location(var2, this.fd_1_1682, this.fd_9_1683, this.fd_2_1684).getBlock());
      var3.add(new Location(var2, this.fd_1_1682, this.fd_0_1686, this.fd_2_1684).getBlock());
      var3.add(new Location(var2, this.fd_6_1687, this.fd_0_1686, this.fd_4_1685).getBlock());
      var3.add(new Location(var2, this.fd_6_1687, this.fd_9_1683, this.fd_4_1685).getBlock());
      return var3;
   }

   public double m_6_R0(@NotNull Location var1) {
      Location var2 = this.m_6_R2(new Object[]{var1.getWorld()});
      return var1.distance(var2);
   }

   @NotNull
   public sb m_2_R5(Object[] var1) {
      return new sb(this.fd_1_1682, this.fd_9_1683, this.fd_2_1684, this.fd_6_1687, this.fd_0_1686, this.fd_4_1685);
   }

   public void m_1_R1(Object[] var1) {
      double var2 = (Double)var1[0];
      double var4 = (Double)var1[1];
      double var6 = (Double)var1[2];
      this.fd_1_1682 += var2;
      this.fd_9_1683 += var4;
      this.fd_2_1684 += var6;
      this.fd_6_1687 += var2;
      this.fd_0_1686 += var4;
      this.fd_4_1685 += var6;
   }

   @NotNull
   public static sb m_6_R1(@NotNull Location var0) {
      return new sb(var0.getX(), var0.getY(), var0.getZ(), var0.getX(), var0.getY(), var0.getZ());
   }

   public void m_6_R8(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_1_1682 = var2;
   }

   public Vector m_6_R9(Object[] var1) {
      return new Vector(this.fd_6_1687, this.fd_0_1686, this.fd_4_1685);
   }

   public double h() {
      return Math.abs(this.fd_0_1686 - this.fd_9_1683);
   }

   public double m_0_3531(@NotNull sb var1) {
      return Math.min(Math.abs(var1.v() - this.fd_4_1685), Math.abs(var1.o() - this.fd_2_1684));
   }

   public static void m_6_3532(int var0) {
      fd_5_1688 = var0;
   }

   public static int m_6_3533() {
      return fd_5_1688;
   }

   public static int m_2_3534() {
      int var0 = m_6_3533();

      try {
         return var0 == 0 ? 14 : 0;
      } catch (IllegalStateException var1) {
         throw a(var1);
      }
   }

   static {
      m_6_3532(0);
      long var11 = a ^ 95638625110462L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[13];
      int var18 = 0;
      String var17 = ")ÄbCM\u0011Mtð\u0090\u0016ÙK8\\9Qj\u0000G#w\u009cÝÔ\u00898QøbtN þ\u0001\u000eWb|\u0093Âi^\u001d\u009dßÜÒÐâ/\t_&¼é\u0002\u0006Éû\u0004TU\u0019©\u0081iN°n´ú\\j}PLÉ¼\u0099%¾ØÑSÉK\u008f\u0010yU\u0094\u0006ì\u0084Ùë\u0084º\"³\u001e¬z (\u0094\u0015\u0083¦¤à9¨\u009bn¼Ls\u0014JÅy3\u009cL¥y®\u008a\u001eî4ùT'\u00169ê{îö\u0003Þ«FX&\u0085g\"ª\u009cj\u0019¯ÛÃ\u001aï>ªª\u0005\u0094\u001dä4~\u001f\u008e\u0001D\u001cÔôJ%éq\u008f,\u0001\u0095\u0002V!\u001aÛ\u0003\u008d\\u\u0002\u00121\u0085Ý¾aùjb\u0010\u008dÝ\u0014Ó¬U)8Â¹\u0089À\u0085ì$û\tò>×\u0014\u001aH5\u008b\f#\u0018åé\u009e [\u0018å\u000f\u0014iGÿ´\u0087²ò\u008a`n\u0007µÉF\u000enR\u0094\u0015½\u0018\u0001i=ò\u0007\u008b\u0010\u0094\b\u008e\nÈ|\u0014°)Í2ëõ¼z\u0006\u0010Ö\u000e\u0015mN\t\u0081ßïÔÙ\u00882t2ü\u0010µV«-âbö\"ã\u0006ëð3ç\u009c\u000fXi\u001f£\u0094\u0099í¥.Ã>\u0086:ðôd8°µ\u0092'G6Ð\u001e¶WFÊ\u00142\u009c1Î4C\u009dS,ó¹Ã\u0087\u0006Ä#4\u001cà\u0003×ZN.ö}º[Í\u001d\u0014Ç/Ð\u0016`Ùÿü\u007f\u009f\u0081\u008bóµ`È]¶\u001b3U¹ù¢-xÒt\u0010\u0007#hMd6_0;zè³¤ß·L`\u0095?\u000b4Ð±^\u0018UZ,ï\n|\u0085ö§-Vµ\u001a\u0004Õe\u0013\u0005¼\u009e\u0092NOÒâíø\u008f\u001c@¿Z«îä\u0096zz8\u0099\u0018¥\u0007\u001a|\u0095\u0080\u008bù\u00887\u0004]îÿC%ÚöXNÌWxà¶¨ç\n¦V¶\rèö»c7×höÏáiO{RQ";
      int var19 = ")ÄbCM\u0011Mtð\u0090\u0016ÙK8\\9Qj\u0000G#w\u009cÝÔ\u00898QøbtN þ\u0001\u000eWb|\u0093Âi^\u001d\u009dßÜÒÐâ/\t_&¼é\u0002\u0006Éû\u0004TU\u0019©\u0081iN°n´ú\\j}PLÉ¼\u0099%¾ØÑSÉK\u008f\u0010yU\u0094\u0006ì\u0084Ùë\u0084º\"³\u001e¬z (\u0094\u0015\u0083¦¤à9¨\u009bn¼Ls\u0014JÅy3\u009cL¥y®\u008a\u001eî4ùT'\u00169ê{îö\u0003Þ«FX&\u0085g\"ª\u009cj\u0019¯ÛÃ\u001aï>ªª\u0005\u0094\u001dä4~\u001f\u008e\u0001D\u001cÔôJ%éq\u008f,\u0001\u0095\u0002V!\u001aÛ\u0003\u008d\\u\u0002\u00121\u0085Ý¾aùjb\u0010\u008dÝ\u0014Ó¬U)8Â¹\u0089À\u0085ì$û\tò>×\u0014\u001aH5\u008b\f#\u0018åé\u009e [\u0018å\u000f\u0014iGÿ´\u0087²ò\u008a`n\u0007µÉF\u000enR\u0094\u0015½\u0018\u0001i=ò\u0007\u008b\u0010\u0094\b\u008e\nÈ|\u0014°)Í2ëõ¼z\u0006\u0010Ö\u000e\u0015mN\t\u0081ßïÔÙ\u00882t2ü\u0010µV«-âbö\"ã\u0006ëð3ç\u009c\u000fXi\u001f£\u0094\u0099í¥.Ã>\u0086:ðôd8°µ\u0092'G6Ð\u001e¶WFÊ\u00142\u009c1Î4C\u009dS,ó¹Ã\u0087\u0006Ä#4\u001cà\u0003×ZN.ö}º[Í\u001d\u0014Ç/Ð\u0016`Ùÿü\u007f\u009f\u0081\u008bóµ`È]¶\u001b3U¹ù¢-xÒt\u0010\u0007#hMd6_0;zè³¤ß·L`\u0095?\u000b4Ð±^\u0018UZ,ï\n|\u0085ö§-Vµ\u001a\u0004Õe\u0013\u0005¼\u009e\u0092NOÒâíø\u008f\u001c@¿Z«îä\u0096zz8\u0099\u0018¥\u0007\u001a|\u0095\u0080\u008bù\u00887\u0004]îÿC%ÚöXNÌWxà¶¨ç\n¦V¶\rèö»c7×höÏáiO{RQ"
         .length();
      char var16 = 'X';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[13];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "J²,\u0093\u001dê\u009b\u008b3§áVë\u0004 \u0018";
                     int var5 = "J²,\u0093\u001dê\u009b\u008b3§áVë\u0004 \u0018".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "©îø3}G±(m°äNA\u0097[\t";
                                 var5 = "©îø3}G±(m°äNA\u0097[\t".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "¸\u0007kÝì@ï\u0098ßXxÀÂkÒQ®£æ{+¢I\u0081\u0010ÐcgK\b\u0000A\u0000\u0097 lþç\u0095!O";
                  var19 = "¸\u0007kÝì@ï\u0098ßXxÀÂkÒQ®£æ{+¢I\u0081\u0010ÐcgK\b\u0000A\u0000\u0097 lþç\u0095!O".length();
                  var16 = 24;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28342;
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
            throw new RuntimeException("me/rerere/matrix/_/sb", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/sb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7428;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/sb", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/sb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
