package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class C_0P_26 {
   private C_0X_34 fd_6_81;
   private PacketTypeCommon fd_0_82;
   private long fd_4_83;
   private static String[] fd_2_84;
   private static final long a = aq.a(-5249478936526308297L, 1717384473538729970L, MethodHandles.lookup().lookupClass()).a(119814646909853L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public C_0X_34 m_6_R0(Object[] var1) {
      return this.fd_6_81;
   }

   public boolean m_6_R1(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof C_0P_26;
   }

   public long m_6_R2(Object[] var1) {
      return this.fd_4_83;
   }

   public void m_6_R3(Object[] var1) {
      C_0X_34 var2 = (C_0X_34)var1[0];
      this.fd_6_81 = var2;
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
      // 000: getstatic me/rerere/matrix/C__/C_0P_26.a J
      // 003: ldc2_w 75859448816094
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
      // 01a: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 023: athrow
      // 024: aload 1
      // 025: iload 4
      // 027: ifne 03e
      // 02a: instanceof me/rerere/matrix/C__/C_0P_26
      // 02d: ifne 03d
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 036: athrow
      // 037: bipush 0
      // 038: ireturn
      // 039: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast me/rerere/matrix/C__/C_0P_26
      // 041: astore 5
      // 043: aload 5
      // 045: aload 0
      // 046: bipush 1
      // 047: anewarray 4
      // 04a: dup_x1
      // 04b: swap
      // 04c: bipush 0
      // 04d: swap
      // 04e: aastore
      // 04f: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R1 ([Ljava/lang/Object;)Z
      // 052: iload 4
      // 054: ifne 085
      // 057: ifne 067
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 060: athrow
      // 061: bipush 0
      // 062: ireturn
      // 063: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 066: athrow
      // 067: aload 0
      // 068: iload 4
      // 06a: ifne 08f
      // 06d: bipush 0
      // 06e: anewarray 4
      // 071: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R2 ([Ljava/lang/Object;)J
      // 074: aload 5
      // 076: bipush 0
      // 077: anewarray 4
      // 07a: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R2 ([Ljava/lang/Object;)J
      // 07d: lcmp
      // 07e: goto 085
      // 081: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 084: athrow
      // 085: ifeq 08e
      // 088: bipush 0
      // 089: ireturn
      // 08a: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08d: athrow
      // 08e: aload 0
      // 08f: bipush 0
      // 090: anewarray 4
      // 093: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R4 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 096: astore 6
      // 098: aload 5
      // 09a: bipush 0
      // 09b: anewarray 4
      // 09e: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R4 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 0a1: astore 7
      // 0a3: aload 6
      // 0a5: iload 4
      // 0a7: ifne 0c9
      // 0aa: ifnonnull 0c7
      // 0ad: goto 0b4
      // 0b0: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b3: athrow
      // 0b4: aload 7
      // 0b6: ifnull 0df
      // 0b9: goto 0c0
      // 0bc: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bf: athrow
      // 0c0: goto 0dd
      // 0c3: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c6: athrow
      // 0c7: aload 6
      // 0c9: aload 7
      // 0cb: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0ce: iload 4
      // 0d0: ifne 0de
      // 0d3: ifne 0df
      // 0d6: goto 0dd
      // 0d9: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0dc: athrow
      // 0dd: bipush 0
      // 0de: ireturn
      // 0df: aload 0
      // 0e0: bipush 0
      // 0e1: anewarray 4
      // 0e4: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_0X_34;
      // 0e7: astore 8
      // 0e9: aload 5
      // 0eb: bipush 0
      // 0ec: anewarray 4
      // 0ef: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_0X_34;
      // 0f2: astore 9
      // 0f4: aload 8
      // 0f6: iload 4
      // 0f8: ifne 11a
      // 0fb: ifnonnull 118
      // 0fe: goto 105
      // 101: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 104: athrow
      // 105: aload 9
      // 107: ifnull 134
      // 10a: goto 111
      // 10d: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 110: athrow
      // 111: goto 12e
      // 114: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 117: athrow
      // 118: aload 8
      // 11a: aload 9
      // 11c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 11f: iload 4
      // 121: ifne 135
      // 124: ifne 134
      // 127: goto 12e
      // 12a: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 12d: athrow
      // 12e: bipush 0
      // 12f: ireturn
      // 130: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 133: athrow
      // 134: bipush 1
      // 135: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (45 -> 51): 51 me/rerere/matrix/_/ls
      // try (53 -> 64): 65 me/rerere/matrix/_/ls
      // try (67 -> 70): 70 me/rerere/matrix/_/ls
      // try (82 -> 86): 87 me/rerere/matrix/_/ls
      // try (85 -> 91): 92 me/rerere/matrix/_/ls
      // try (89 -> 95): 95 me/rerere/matrix/_/ls
      // try (98 -> 103): 104 me/rerere/matrix/_/ls
      // try (118 -> 122): 123 me/rerere/matrix/_/ls
      // try (121 -> 127): 128 me/rerere/matrix/_/ls
      // try (125 -> 131): 131 me/rerere/matrix/_/ls
      // try (134 -> 139): 140 me/rerere/matrix/_/ls
      // try (138 -> 144): 144 me/rerere/matrix/_/ls
   }

   public void m_2_295(Object[] var1) {
      long var2 = (Long)var1[0];
      this.fd_4_83 = var2;
   }

   @Nullable
   @Override
   public String toString() {
      long var1 = a ^ 30298081928131L;
      long var3 = var1 ^ 97034243380857L;

      String var10000;
      long var10001;
      boolean var10002;
      label17: {
         try {
            var10000 = this.fd_0_82.getName();
            var10001 = this.fd_4_83;
            if (this.fd_6_81 != null) {
               var10002 = true;
               break label17;
            }
         } catch (ls var5) {
            throw a(var5);
         }

         var10002 = false;
      }

      Object[] var10005 = new Object[]{null, null, null, var10002};
      var10005[2] = var3;
      var10005[1] = var10001;
      var10005[0] = var10000;
      return m_6_R5(var10005);
   }

   public PacketTypeCommon m_6_R4(Object[] var1) {
      return this.fd_0_82;
   }

   @Override
   public int hashCode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_0P_26.a J
      // 03: ldc2_w 138489373722060
      // 06: lxor
      // 07: lstore 1
      // 08: sipush 32470
      // 0b: ldc2_w 8445143340188296180
      // 0e: lload 1
      // 0f: lxor
      // 10: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_0P_26.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: istore 4
      // 17: bipush 1
      // 18: istore 5
      // 1a: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1d: aload 0
      // 1e: bipush 0
      // 1f: anewarray 4
      // 22: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R2 ([Ljava/lang/Object;)J
      // 25: lstore 6
      // 27: iload 5
      // 29: sipush 14563
      // 2c: ldc2_w 452286469339489731
      // 2f: lload 1
      // 30: lxor
      // 31: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_0P_26.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: imul
      // 37: lload 6
      // 39: sipush 2837
      // 3c: ldc2_w 2062106901694027315
      // 3f: lload 1
      // 40: lxor
      // 41: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_0P_26.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: lushr
      // 47: lload 6
      // 49: lxor
      // 4a: l2i
      // 4b: iadd
      // 4c: istore 5
      // 4e: aload 0
      // 4f: bipush 0
      // 50: anewarray 4
      // 53: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R4 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 56: astore 8
      // 58: istore 3
      // 59: iload 5
      // 5b: sipush 14563
      // 5e: ldc2_w 452286469339489731
      // 61: lload 1
      // 62: lxor
      // 63: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_0P_26.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: imul
      // 69: aload 8
      // 6b: iload 3
      // 6c: ifne 8f
      // 6f: ifnonnull 8d
      // 72: goto 79
      // 75: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 78: athrow
      // 79: sipush 30407
      // 7c: ldc2_w 509676339572108260
      // 7f: lload 1
      // 80: lxor
      // 81: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_0P_26.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: goto 92
      // 89: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8c: athrow
      // 8d: aload 8
      // 8f: invokevirtual java/lang/Object.hashCode ()I
      // 92: iadd
      // 93: istore 5
      // 95: aload 0
      // 96: bipush 0
      // 97: anewarray 4
      // 9a: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R0 ([Ljava/lang/Object;)Lme/rerere/matrix/C__/C_0X_34;
      // 9d: astore 9
      // 9f: iload 5
      // a1: sipush 14563
      // a4: ldc2_w 452286469339489731
      // a7: lload 1
      // a8: lxor
      // a9: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_0P_26.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: imul
      // af: aload 9
      // b1: iload 3
      // b2: ifne d5
      // b5: ifnonnull d3
      // b8: goto bf
      // bb: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // be: athrow
      // bf: sipush 25419
      // c2: ldc2_w 2233897741662453354
      // c5: lload 1
      // c6: lxor
      // c7: invokedynamic m (IJ)I bsm=me/rerere/matrix/C__/C_0P_26.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: goto d8
      // cf: invokestatic me/rerere/matrix/C__/C_0P_26.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // d2: athrow
      // d3: aload 9
      // d5: invokevirtual java/lang/Object.hashCode ()I
      // d8: iadd
      // d9: istore 5
      // db: iload 5
      // dd: ireturn
      // try (43 -> 54): 55 me/rerere/matrix/_/ls
      // try (53 -> 63): 63 me/rerere/matrix/_/ls
      // try (74 -> 85): 86 me/rerere/matrix/_/ls
      // try (84 -> 94): 94 me/rerere/matrix/_/ls
   }

   public void m_6_296(@NotNull C_0P_26 var1) {
      this.fd_0_82 = var1.fd_0_82;
      this.fd_4_83 = var1.fd_4_83;
      this.fd_6_81 = var1.fd_6_81;
   }

   public void m_0_297(Object[] var1) {
      PacketTypeCommon var2 = (PacketTypeCommon)var1[0];
      this.fd_0_82 = var2;
   }

   public C_0P_26(PacketTypeCommon var1, long var2, C_0X_34 var4) {
      this.fd_0_82 = var1;
      this.fd_4_83 = var2;
      this.fd_6_81 = var4;
   }

   public static void m_6_298(String[] var0) {
      fd_2_84 = var0;
   }

   public static String[] m_6_299() {
      return fd_2_84;
   }

   static {
      String[] var10000 = new String[2];
      m_6_298(var10000);
      long var11 = a ^ 38687171987012L;
      Cipher var13;
      Cipher var24 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "É\u009b\u0099VGn\u0087\u008d\u0096|\u0081§ßKçm\u0010÷\"o\u008f½ \u009fZ°\u0085¤\u008b\u0085\u0090ÇÑ";
      int var19 = "É\u009b\u0099VGn\u0087\u008d\u0096|\u0081§ßKçm\u0010÷\"o\u008f½ \u009fZ°\u0085¤\u008b\u0085\u0090ÇÑ".length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var31 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var31;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new String[2];
            g = new HashMap(13);
            Cipher var0;
            Cipher var25 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var25.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[5];
            int var3 = 0;
            String var4 = "~K\u0019¡è?\u00990~\u00adm÷v\u007føÌS;[zül±\u009b";
            int var5 = "~K\u0019¡è?\u00990~\u00adm÷v\u007føÌS;[zül±\u009b".length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var26 = var6;
               var10001 = var3++;
               long var34 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var37 = -1;

               while (true) {
                  long var8 = var34;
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
                  long var39 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var37) {
                     case 0:
                        var26[var10001] = var39;
                        if (var2 >= var5) {
                           e = var6;
                           f = new Integer[5];
                           return;
                        }
                        break;
                     default:
                        var26[var10001] = var39;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "ýÒ¥\u008f\u0083`¯pë¿\u009d\u0017ªS\u0097Ç";
                        var5 = "ýÒ¥\u008f\u0083`¯pë¿\u009d\u0017ªS\u0097Ç".length();
                        var2 = 0;
                  }

                  byte var30 = var2;
                  var2 += 8;
                  var7 = var4.substring(var30, var2).getBytes("ISO-8859-1");
                  var26 = var6;
                  var10001 = var3++;
                  var34 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var37 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25213;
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
            throw new RuntimeException("me/rerere/matrix/_/0P", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0P" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31157;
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
            throw new RuntimeException("me/rerere/matrix/_/0P", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/0P" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
