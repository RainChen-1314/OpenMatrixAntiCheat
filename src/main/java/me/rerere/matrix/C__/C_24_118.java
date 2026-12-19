package me.rerere.matrix.C__;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class C_24_118 {
   private final int fd_2_374;
   private C_0P_26[] fd_6_375;
   private static String fd_0_376;
   private static final long a = aq.a(7395424981283695701L, 2006232482892639611L, MethodHandles.lookup().lookupClass()).a(107386383885819L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public C_24_118(int var1) {
      long var2 = a ^ 87664785277654L;
      int var4 = sb.m_2_3534();
      super();
      if (var4 != 0) {
         try {
            if (var1 <= 0) {
               throw new IllegalArgumentException(a(1567, 6751471415903048833L ^ var2));
            }
         } catch (IllegalArgumentException var5) {
            throw a(var5);
         }

         this.fd_2_374 = var1;
         this.fd_6_375 = new C_0P_26[var1];
      }
   }

   public void m_2_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      System.out.println(a(14586, 3104569728734387615L ^ var2));
      C_0P_26[] var5 = this.fd_6_375;
      int var6 = var5.length;
      int var10000 = sb.m_2_3534();
      int var7 = 0;
      int var4 = var10000;

      while (var7 < var6) {
         C_0P_26 var8 = var5[var7];
         System.out.println(var8.toString());
         var7++;
         if (var4 == 0) {
            break;
         }
      }
   }

   @NotNull
   public static String m_6_1078(@NotNull File var0, long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 68323900487838L;
      byte[] var6 = m_6_1075(var3, var0);
      StringBuilder var7 = new StringBuilder();
      int var10000 = sb.m_2_3534();
      byte[] var8 = var6;
      int var5 = var10000;
      int var9 = var8.length;
      int var10 = 0;

      label34:
      while (var10 < var9) {
         byte var11 = var8[var10];

         do {
            try {
               if (var1 >= 0L) {
                  StringBuilder var14 = var7.append(
                     Integer.toString(
                           (var11 & b(24056, 534502639185890560L ^ var1)) + b(25297, 231642487258886696L ^ var1),
                           b(18808, 8202822164644141443L ^ var1)
                        )
                        .substring(1)
                  );
                  if (var5 == 0) {
                     return var14.toString();
                  }

                  var10++;
               }

               if (var5 != 0) {
                  continue label34;
               }
            } catch (IllegalArgumentException var12) {
               throw a(var12);
            }
         } while (var1 < 0L);
         break;
      }

      return var7.toString();
   }

   public void m_0_1079(Object[] param1) {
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
      // 04: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon
      // 07: astore 7
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 3
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast me/rerere/matrix/C__/C_0X_34
      // 19: astore 2
      // 1a: dup
      // 1b: bipush 3
      // 1c: aaload
      // 1d: checkcast java/lang/Long
      // 20: invokevirtual java/lang/Long.longValue ()J
      // 23: lstore 5
      // 25: pop
      // 26: getstatic me/rerere/matrix/C__/C_24_118.a J
      // 29: lload 5
      // 2b: lxor
      // 2c: lstore 5
      // 2e: new me/rerere/matrix/C__/C_0P_26
      // 31: dup
      // 32: aload 7
      // 34: lload 3
      // 35: aload 2
      // 36: invokespecial me/rerere/matrix/C__/C_0P_26.<init> (Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;JLme/rerere/matrix/C__/C_0X_34;)V
      // 39: astore 9
      // 3b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 3e: bipush 0
      // 3f: istore 10
      // 41: istore 8
      // 43: iload 10
      // 45: aload 0
      // 46: getfield me/rerere/matrix/C__/C_24_118.fd_2_374 I
      // 49: bipush 1
      // 4a: isub
      // 4b: if_icmpge 80
      // 4e: iload 10
      // 50: lload 5
      // 52: lconst_0
      // 53: lcmp
      // 54: iflt 7d
      // 57: ifne 68
      // 5a: aload 0
      // 5b: getfield me/rerere/matrix/C__/C_24_118.fd_6_375 [Lme/rerere/matrix/C__/C_0P_26;
      // 5e: bipush 0
      // 5f: aconst_null
      // 60: aastore
      // 61: goto 68
      // 64: invokestatic me/rerere/matrix/C__/C_24_118.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 67: athrow
      // 68: aload 0
      // 69: getfield me/rerere/matrix/C__/C_24_118.fd_6_375 [Lme/rerere/matrix/C__/C_0P_26;
      // 6c: iload 10
      // 6e: aload 0
      // 6f: getfield me/rerere/matrix/C__/C_24_118.fd_6_375 [Lme/rerere/matrix/C__/C_0P_26;
      // 72: iload 10
      // 74: bipush 1
      // 75: iadd
      // 76: aaload
      // 77: aastore
      // 78: iinc 10 1
      // 7b: iload 8
      // 7d: ifne 43
      // 80: aload 0
      // 81: getfield me/rerere/matrix/C__/C_24_118.fd_6_375 [Lme/rerere/matrix/C__/C_0P_26;
      // 84: aload 0
      // 85: getfield me/rerere/matrix/C__/C_24_118.fd_2_374 I
      // 88: bipush 1
      // 89: isub
      // 8a: aload 9
      // 8c: aastore
      // 8d: lload 5
      // 8f: lconst_0
      // 90: lcmp
      // 91: iflt 7b
      // 94: return
      // try (45 -> 56): 57 java/lang/IllegalArgumentException
   }

   public int m_6_R0(Object[] var1) {
      return this.fd_2_374;
   }

   @Nullable
   public C_0P_26 m_6_R1(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      var3 = a ^ var3;

      try {
         if (var2 >= this.fd_2_374) {
            return null;
         }
      } catch (IllegalArgumentException var5) {
         throw a(var5);
      }

      return this.fd_6_375[var2];
   }

   public void m_6_R2(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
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
      // 0c: getstatic me/rerere/matrix/C__/C_24_118.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 15: istore 4
      // 17: bipush 0
      // 18: istore 5
      // 1a: iload 5
      // 1c: aload 0
      // 1d: getfield me/rerere/matrix/C__/C_24_118.fd_2_374 I
      // 20: if_icmpge 33
      // 23: aload 0
      // 24: getfield me/rerere/matrix/C__/C_24_118.fd_6_375 [Lme/rerere/matrix/C__/C_0P_26;
      // 27: iload 5
      // 29: aconst_null
      // 2a: aastore
      // 2b: iinc 5 1
      // 2e: iload 4
      // 30: ifne 1a
      // 33: lload 2
      // 34: lconst_0
      // 35: lcmp
      // 36: ifle 2e
      // 39: return
   }

   public boolean m_6_R3(Object[] param1) {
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
      // 04: checkcast me/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic me/rerere/matrix/C__/C_24_118.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: aload 0
      // 1b: getfield me/rerere/matrix/C__/C_24_118.fd_6_375 [Lme/rerere/matrix/C__/C_0P_26;
      // 1e: astore 6
      // 20: aload 6
      // 22: arraylength
      // 23: istore 7
      // 25: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 28: bipush 0
      // 29: istore 8
      // 2b: istore 5
      // 2d: iload 8
      // 2f: iload 7
      // 31: if_icmpge 69
      // 34: aload 6
      // 36: iload 8
      // 38: aaload
      // 39: astore 9
      // 3b: iload 5
      // 3d: lload 2
      // 3e: lconst_0
      // 3f: lcmp
      // 40: iflt 66
      // 43: ifne 64
      // 46: aload 9
      // 48: bipush 0
      // 49: anewarray 4
      // 4c: invokevirtual me/rerere/matrix/C__/C_0P_26.m_6_R4 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/com/github/retrooper/packetevents/protocol/packettype/PacketTypeCommon;
      // 4f: aload 4
      // 51: if_acmpne 61
      // 54: goto 5b
      // 57: invokestatic me/rerere/matrix/C__/C_24_118.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 5a: athrow
      // 5b: bipush 1
      // 5c: ireturn
      // 5d: invokestatic me/rerere/matrix/C__/C_24_118.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 60: athrow
      // 61: iinc 8 1
      // 64: iload 5
      // 66: ifeq 2d
      // 69: bipush 0
      // 6a: ireturn
      // try (34 -> 46): 47 java/lang/IllegalArgumentException
      // try (40 -> 51): 51 java/lang/IllegalArgumentException
   }

   public List m_6_R4(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/C__/C_24_118.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 125937065672445
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1e: istore 6
      // 20: aload 0
      // 21: iload 6
      // 23: ifeq 6a
      // 26: lload 4
      // 28: bipush 1
      // 29: anewarray 4
      // 2c: dup_x2
      // 2d: dup_x2
      // 2e: pop
      // 2f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32: bipush 0
      // 33: swap
      // 34: aastore
      // 35: invokevirtual me/rerere/matrix/C__/C_24_118.m_2_R1 ([Ljava/lang/Object;)Z
      // 38: ifne 5b
      // 3b: goto 42
      // 3e: invokestatic me/rerere/matrix/C__/C_24_118.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 41: athrow
      // 42: new java/lang/IllegalStateException
      // 45: dup
      // 46: sipush 32547
      // 49: ldc2_w 274756332848658658
      // 4c: lload 2
      // 4d: lxor
      // 4e: invokedynamic j (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_24_118.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 56: athrow
      // 57: invokestatic me/rerere/matrix/C__/C_24_118.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 5a: athrow
      // 5b: aload 0
      // 5c: getfield me/rerere/matrix/C__/C_24_118.fd_6_375 [Lme/rerere/matrix/C__/C_0P_26;
      // 5f: invokestatic java/util/stream/Stream.of ([Ljava/lang/Object;)Ljava/util/stream/Stream;
      // 62: invokestatic java/util/stream/Collectors.toList ()Ljava/util/stream/Collector;
      // 65: invokeinterface java/util/stream/Stream.collect (Ljava/util/stream/Collector;)Ljava/lang/Object; 2
      // 6a: checkcast java/util/List
      // 6d: areturn
      // try (20 -> 35): 36 java/lang/IllegalArgumentException
      // try (23 -> 47): 47 java/lang/IllegalArgumentException
   }

   public boolean m_2_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (this.fd_6_375[0] != null) {
            return true;
         }
      } catch (IllegalArgumentException var4) {
         throw a(var4);
      }

      return false;
   }

   @NotNull
   public static String m_6_R5(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 18448370200259L;

      try {
         Class var5 = Class.forName(a(29018, 6301691201554299163L ^ var1));
         Field var6 = var5.getDeclaredField(a(31741, 3083349551668933560L ^ var1));
         var6.setAccessible(true);
         File var7 = (File)var6.get(Matrix.fd_7_12);
         return m_6_1078(var7, var3);
      } catch (Exception var8) {
         var8.printStackTrace();
         return a(7581, 7190981624916858335L ^ var1);
      }
   }

   public static void m_6_1086(String var0) {
      fd_0_376 = var0;
   }

   public static String m_2_1087() {
      return fd_0_376;
   }

   static {
      m_6_1086("H0GiPc");
      long var11 = a ^ 59316537800714L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[7];
      int var18 = 0;
      String var17 = "\u008d'>\u0086uq.\u0096Q\u0096ÍÚblÿ'\u00956\u008eÃÛk*\u009eµæ\u0090õ\u009a»\u0005±Õ\u0005Ó{2ö'unâ¦ãº\u0090úF\u0019\bÉsñ-=¥ªB\u009dºs/»Ðò\u0019\u009f}Êµâ\u0018\u0010i\nv1^Gã\u0019\u0011-\u0091ªÙJê¹X\u0099wø\u0015l\u0087D\u0099ùL´}0<\u0000|üý9£jCF¼®\u001d<\u000fzÍþe\u001e\u009f®M`Á»\u0088Ä#ÉÍÀ\u008c\u0085[té×@ÈW^¡$Èéå\u0087)¬T\u0088ØY\u0088kXM\u0002$4\u0096»j\\`^ËC\u0094Ë\u0093¾\u0084}\u0010}ÁÆï4)\\í¦#s}6ó]¨\u0010 \u0088ºûQ\u0013U\u008eE\u001da?J·\u008aª";
      int var19 = "\u008d'>\u0086uq.\u0096Q\u0096ÍÚblÿ'\u00956\u008eÃÛk*\u009eµæ\u0090õ\u009a»\u0005±Õ\u0005Ó{2ö'unâ¦ãº\u0090úF\u0019\bÉsñ-=¥ªB\u009dºs/»Ðò\u0019\u009f}Êµâ\u0018\u0010i\nv1^Gã\u0019\u0011-\u0091ªÙJê¹X\u0099wø\u0015l\u0087D\u0099ùL´}0<\u0000|üý9£jCF¼®\u001d<\u000fzÍþe\u001e\u009f®M`Á»\u0088Ä#ÉÍÀ\u008c\u0085[té×@ÈW^¡$Èéå\u0087)¬T\u0088ØY\u0088kXM\u0002$4\u0096»j\\`^ËC\u0094Ë\u0093¾\u0084}\u0010}ÁÆï4)\\í¦#s}6ó]¨\u0010 \u0088ºûQ\u0013U\u008eE\u001da?J·\u008aª"
         .length();
      char var16 = 'H';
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
                     c = new String[7];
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
                     String var4 = "\u0087ß4\u0019\f÷\u0082~W\u009d\u007f5Êohð";
                     int var5 = "\u0087ß4\u0019\f÷\u0082~W\u009d\u007f5Êohð".length();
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

                                 var4 = "\u0092Z7åú\u0097\u008c\u001c\u009e[Á\u0003X`5\u0092";
                                 var5 = "\u0092Z7åú\u0097\u008c\u001c\u009e[Á\u0003X`5\u0092".length();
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

                  var17 = "<Â'>¢®rK÷m\u007f©Â@\u0085©Ü\fØÑmìCÙ\u009c$gñðýc,@mÞåêÌw¦ÿ}¦<áð]f²Æ\u0098HÖ\u0089\u0019Áw\u001eP\u0099\u00ad×F.f$#5§¼Ípõ\u0017\u001bðUòÐÇi·_O³\rê£â\u0010\"\n2(Ø}\u0003";
                  var19 = "<Â'>¢®rK÷m\u007f©Â@\u0085©Ü\fØÑmìCÙ\u009c$gñðýc,@mÞåêÌw¦ÿ}¦<áð]f²Æ\u0098HÖ\u0089\u0019Áw\u001eP\u0099\u00ad×F.f$#5§¼Ípõ\u0017\u001bðUòÐÇi·_O³\rê£â\u0010\"\n2(Ø}\u0003"
                     .length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12249;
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
            throw new RuntimeException("me/rerere/matrix/_/24", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/24" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26162;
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
            throw new RuntimeException("me/rerere/matrix/_/24", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/24" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
