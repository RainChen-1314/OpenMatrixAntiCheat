package me.rerere.matrix._;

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
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public class sa {
   private final boolean fd_0_1677;
   private final boolean fd_4_1678;
   @NotNull
   private final mb fd_6_1679;
   private final boolean fd_2_1680;
   private static boolean fd_1_1681;
   private static final long a = aq.a(-6318103931521305659L, 8587074509215249681L, MethodHandles.lookup().lookupClass()).a(130701959650806L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public mb m_h_R0() {
      return this.fd_6_1679;
   }

   public boolean z() {
      return this.fd_2_1680;
   }

   public boolean m_6_R0(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof sa;
   }

   public boolean x() {
      return this.fd_0_1677;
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
      // 000: getstatic me/rerere/matrix/_/sa.a J
      // 003: ldc2_w 11760575622014
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 00b: istore 4
      // 00d: aload 1
      // 00e: iload 4
      // 010: ifeq 025
      // 013: aload 0
      // 014: if_acmpne 024
      // 017: goto 01e
      // 01a: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 023: athrow
      // 024: aload 1
      // 025: iload 4
      // 027: ifeq 03e
      // 02a: instanceof me/rerere/matrix/_/sa
      // 02d: ifne 03d
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 036: athrow
      // 037: bipush 0
      // 038: ireturn
      // 039: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast me/rerere/matrix/_/sa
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
      // 04f: invokevirtual me/rerere/matrix/_/sa.m_6_R0 ([Ljava/lang/Object;)Z
      // 052: iload 4
      // 054: ifeq 06b
      // 057: ifne 067
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 060: athrow
      // 061: bipush 0
      // 062: ireturn
      // 063: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 066: athrow
      // 067: aload 0
      // 068: invokevirtual me/rerere/matrix/_/sa.m_h_R1 ()Z
      // 06b: aload 5
      // 06d: invokevirtual me/rerere/matrix/_/sa.m_h_R1 ()Z
      // 070: iload 4
      // 072: ifeq 08e
      // 075: if_icmpeq 085
      // 078: goto 07f
      // 07b: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 07e: athrow
      // 07f: bipush 0
      // 080: ireturn
      // 081: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 084: athrow
      // 085: aload 0
      // 086: invokevirtual me/rerere/matrix/_/sa.x ()Z
      // 089: aload 5
      // 08b: invokevirtual me/rerere/matrix/_/sa.x ()Z
      // 08e: iload 4
      // 090: ifeq 0b8
      // 093: if_icmpeq 0a3
      // 096: goto 09d
      // 099: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 09c: athrow
      // 09d: bipush 0
      // 09e: ireturn
      // 09f: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: iload 4
      // 0a6: ifeq 0c2
      // 0a9: invokevirtual me/rerere/matrix/_/sa.z ()Z
      // 0ac: aload 5
      // 0ae: invokevirtual me/rerere/matrix/_/sa.z ()Z
      // 0b1: goto 0b8
      // 0b4: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0b7: athrow
      // 0b8: if_icmpeq 0c1
      // 0bb: bipush 0
      // 0bc: ireturn
      // 0bd: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: invokevirtual me/rerere/matrix/_/sa.m_h_R0 ()Lme/rerere/matrix/_/mb;
      // 0c5: astore 6
      // 0c7: aload 5
      // 0c9: invokevirtual me/rerere/matrix/_/sa.m_h_R0 ()Lme/rerere/matrix/_/mb;
      // 0cc: astore 7
      // 0ce: aload 6
      // 0d0: iload 4
      // 0d2: ifeq 0f4
      // 0d5: ifnonnull 0f2
      // 0d8: goto 0df
      // 0db: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0de: athrow
      // 0df: aload 7
      // 0e1: ifnull 10e
      // 0e4: goto 0eb
      // 0e7: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0ea: athrow
      // 0eb: goto 108
      // 0ee: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0f1: athrow
      // 0f2: aload 6
      // 0f4: aload 7
      // 0f6: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0f9: iload 4
      // 0fb: ifeq 10f
      // 0fe: ifne 10e
      // 101: goto 108
      // 104: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 107: athrow
      // 108: bipush 0
      // 109: ireturn
      // 10a: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 10d: athrow
      // 10e: bipush 1
      // 10f: ireturn
      // try (6 -> 11): 12 java/lang/NullPointerException
      // try (9 -> 16): 16 java/lang/NullPointerException
      // try (19 -> 23): 24 java/lang/NullPointerException
      // try (21 -> 28): 28 java/lang/NullPointerException
      // try (33 -> 46): 47 java/lang/NullPointerException
      // try (45 -> 51): 51 java/lang/NullPointerException
      // try (55 -> 60): 61 java/lang/NullPointerException
      // try (59 -> 65): 65 java/lang/NullPointerException
      // try (71 -> 74): 75 java/lang/NullPointerException
      // try (73 -> 79): 79 java/lang/NullPointerException
      // try (81 -> 87): 88 java/lang/NullPointerException
      // try (90 -> 93): 93 java/lang/NullPointerException
      // try (101 -> 105): 106 java/lang/NullPointerException
      // try (104 -> 110): 111 java/lang/NullPointerException
      // try (108 -> 114): 114 java/lang/NullPointerException
      // try (117 -> 122): 123 java/lang/NullPointerException
      // try (121 -> 127): 127 java/lang/NullPointerException
   }

   public sa(boolean var1, boolean var2, boolean var3, @NotNull mb var4) {
      long var5 = a ^ 3590036786276L;
      int var7 = sb.m_6_3533();
      super();
      if (var7 == 0) {
         try {
            if (var4 == null) {
               throw new NullPointerException(a(20385, 2094430868657287624L ^ var5));
            }
         } catch (NullPointerException var8) {
            throw a(var8);
         }

         this.fd_4_1678 = var1;
         this.fd_0_1677 = var2;
         this.fd_2_1680 = var3;
         this.fd_6_1679 = var4;
      }
   }

   @Override
   public String toString() {
      long var1 = a ^ 36137483283024L;
      long var3 = var1 ^ 38071735587766L;
      boolean var10000 = this.m_h_R1();
      boolean var10002 = this.x();
      Object[] var10006 = new Object[]{null, null, null, null, String.valueOf(this.m_h_R0())};
      var10006[3] = this.z();
      var10006[2] = var10002;
      var10006[1] = var3;
      var10006[0] = var10000;
      return m_6_R1(var10006);
   }

   public boolean m_h_R1() {
      return this.fd_4_1678;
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
      // 000: getstatic me/rerere/matrix/_/sa.a J
      // 003: ldc2_w 117041920149964
      // 006: lxor
      // 007: lstore 1
      // 008: sipush 28531
      // 00b: ldc2_w 7912347077293560652
      // 00e: lload 1
      // 00f: lxor
      // 010: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: istore 4
      // 017: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 01a: bipush 1
      // 01b: istore 5
      // 01d: istore 3
      // 01e: iload 5
      // 020: sipush 258
      // 023: ldc2_w 5486884306883493176
      // 026: lload 1
      // 027: lxor
      // 028: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: imul
      // 02e: aload 0
      // 02f: invokevirtual me/rerere/matrix/_/sa.m_h_R1 ()Z
      // 032: iload 3
      // 033: ifeq 04d
      // 036: ifeq 050
      // 039: goto 040
      // 03c: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 03f: athrow
      // 040: sipush 27545
      // 043: ldc2_w 1076234510508873632
      // 046: lload 1
      // 047: lxor
      // 048: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: goto 05d
      // 050: sipush 16869
      // 053: ldc2_w 6616981868852477400
      // 056: lload 1
      // 057: lxor
      // 058: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: iadd
      // 05e: istore 5
      // 060: iload 5
      // 062: sipush 258
      // 065: ldc2_w 5486884306883493176
      // 068: lload 1
      // 069: lxor
      // 06a: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: imul
      // 070: aload 0
      // 071: invokevirtual me/rerere/matrix/_/sa.x ()Z
      // 074: iload 3
      // 075: ifeq 08f
      // 078: ifeq 092
      // 07b: goto 082
      // 07e: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 081: athrow
      // 082: sipush 23352
      // 085: ldc2_w 2676497817406891779
      // 088: lload 1
      // 089: lxor
      // 08a: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: goto 09f
      // 092: sipush 27831
      // 095: ldc2_w 4089543166488039563
      // 098: lload 1
      // 099: lxor
      // 09a: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: iadd
      // 0a0: istore 5
      // 0a2: iload 5
      // 0a4: sipush 258
      // 0a7: ldc2_w 5486884306883493176
      // 0aa: lload 1
      // 0ab: lxor
      // 0ac: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: imul
      // 0b2: aload 0
      // 0b3: invokevirtual me/rerere/matrix/_/sa.z ()Z
      // 0b6: iload 3
      // 0b7: ifeq 0d1
      // 0ba: ifeq 0d4
      // 0bd: goto 0c4
      // 0c0: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0c3: athrow
      // 0c4: sipush 23352
      // 0c7: ldc2_w 2676497817406891779
      // 0ca: lload 1
      // 0cb: lxor
      // 0cc: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: goto 0e1
      // 0d4: sipush 27831
      // 0d7: ldc2_w 4089543166488039563
      // 0da: lload 1
      // 0db: lxor
      // 0dc: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: iadd
      // 0e2: istore 5
      // 0e4: aload 0
      // 0e5: invokevirtual me/rerere/matrix/_/sa.m_h_R0 ()Lme/rerere/matrix/_/mb;
      // 0e8: astore 6
      // 0ea: iload 5
      // 0ec: sipush 258
      // 0ef: ldc2_w 5486884306883493176
      // 0f2: lload 1
      // 0f3: lxor
      // 0f4: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: imul
      // 0fa: aload 6
      // 0fc: iload 3
      // 0fd: ifeq 120
      // 100: ifnonnull 11e
      // 103: goto 10a
      // 106: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 109: athrow
      // 10a: sipush 22928
      // 10d: ldc2_w 2808625705513051566
      // 110: lload 1
      // 111: lxor
      // 112: invokedynamic s (IJ)I bsm=me/rerere/matrix/_/sa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: goto 123
      // 11a: invokestatic me/rerere/matrix/_/sa.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 11d: athrow
      // 11e: aload 6
      // 120: invokevirtual java/lang/Object.hashCode ()I
      // 123: iadd
      // 124: istore 5
      // 126: iload 5
      // 128: ireturn
      // try (14 -> 26): 27 java/lang/NullPointerException
      // try (42 -> 54): 55 java/lang/NullPointerException
      // try (70 -> 82): 83 java/lang/NullPointerException
      // try (101 -> 112): 113 java/lang/NullPointerException
      // try (111 -> 121): 121 java/lang/NullPointerException
   }

   public static void m_6_3485(boolean var0) {
      fd_1_1681 = var0;
   }

   public static boolean m_6_3486() {
      return fd_1_1681;
   }

   public static boolean m_2_3487() {
      boolean var0 = m_6_3486();

      try {
         return !var0;
      } catch (NullPointerException var1) {
         throw a(var1);
      }
   }

   static {
      m_6_3485(false);
      long var11 = a ^ 75001287719674L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "\u0007¹\u0094\u001f\u00915¼Âàö\u00adtýà0t\u008dg\u0001S,ëO\u0082?ù¡,\u0080%ù;ïÍm\\\u0000e\u0095R\u0018èPç\u001d=ÃÑs=×A\u0006\u009bÄ\u009d½F\u0016\u001f\u008f&ÿQYH¢²c3\u0005ì´\u000eç\u0007$@_ï\u0080×\u00027T\u001bäcÕ5\u0093¨æ¤ÐNv\u0086ä`õC`\u0096\u0001[Ðü¹Q»Þ\buiÜ\u0016;º6þ\u0082Þ\u000b÷fµpá®,\u001d;©$=\u0084â";
      int var19 = "\u0007¹\u0094\u001f\u00915¼Âàö\u00adtýà0t\u008dg\u0001S,ëO\u0082?ù¡,\u0080%ù;ïÍm\\\u0000e\u0095R\u0018èPç\u001d=ÃÑs=×A\u0006\u009bÄ\u009d½F\u0016\u001f\u008f&ÿQYH¢²c3\u0005ì´\u000eç\u0007$@_ï\u0080×\u00027T\u001bäcÕ5\u0093¨æ¤ÐNv\u0086ä`õC`\u0096\u0001[Ðü¹Q»Þ\buiÜ\u0016;º6þ\u0082Þ\u000b÷fµpá®,\u001d;©$=\u0084â"
         .length();
      char var16 = '(';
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
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "~+É\u0083Bl\u0002ÿ#ÓönËilc5\u0095d<3`\n·%B}\u0000\u0092æôå\u001dEùú\u00adídc";
                     int var5 = "~+É\u0083Bl\u0002ÿ#ÓönËilc5\u0095d<3`\n·%B}\u0000\u0092æôå\u001dEùú\u00adídc".length();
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
                                    f = new Integer[7];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Z3Ð\u0011\u00ad²Ó\u0004P-kÓ\boDM";
                                 var5 = "Z3Ð\u0011\u00ad²Ó\u0004P-kÓ\boDM".length();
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

                  var17 = "©9²à\u0095F$Ë0ÜÒ~k\u0014\u001d\u0011\u008e\fF\u000b§fwc¬3\u0084µæØ#P(¯<G\u0087\u008b\u0016d»ç \u0010\u001a\u007f6A\u0006\u0082ÔHO:ÍDu\t\u000b\u001aaLÜ\u0099R²\u0017ïf\u0088¢é\u0092";
                  var19 = "©9²à\u0095F$Ë0ÜÒ~k\u0014\u001d\u0011\u008e\fF\u000b§fwc¬3\u0084µæØ#P(¯<G\u0087\u008b\u0016d»ç \u0010\u001a\u007f6A\u0006\u0082ÔHO:ÍDu\t\u000b\u001aaLÜ\u0099R²\u0017ïf\u0088¢é\u0092"
                     .length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static NullPointerException a(NullPointerException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17113;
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
            throw new RuntimeException("me/rerere/matrix/_/sa", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/sa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1317;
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
            throw new RuntimeException("me/rerere/matrix/_/sa", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/sa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
