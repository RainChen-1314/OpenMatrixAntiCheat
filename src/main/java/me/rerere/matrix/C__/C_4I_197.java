package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import org.bukkit.Bukkit;

public class C_4I_197 {
   private static int[] fd_6_742;
   private static final long a = aq.a(6186888292821819971L, -7801870299024532058L, MethodHandles.lookup().lookupClass()).a(47195644635510L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public static int m_6_R0(Object[] var0) {
      return Bukkit.getOnlinePlayers().size();
   }

   public static boolean m_6_R1(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic me/rerere/matrix/C__/C_4I_197.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: bipush 0
      // 013: istore 4
      // 015: new java/lang/Exception
      // 018: dup
      // 019: invokespecial java/lang/Exception.<init> ()V
      // 01c: invokevirtual java/lang/Exception.getStackTrace ()[Ljava/lang/StackTraceElement;
      // 01f: astore 5
      // 021: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 024: aload 5
      // 026: arraylength
      // 027: istore 6
      // 029: bipush 0
      // 02a: istore 7
      // 02c: istore 3
      // 02d: iload 7
      // 02f: iload 6
      // 031: if_icmpge 119
      // 034: aload 5
      // 036: iload 7
      // 038: aaload
      // 039: astore 8
      // 03b: iload 4
      // 03d: iload 3
      // 03e: lload 1
      // 03f: lconst_0
      // 040: lcmp
      // 041: iflt 048
      // 044: ifeq 11a
      // 047: iload 3
      // 048: lload 1
      // 049: lconst_0
      // 04a: lcmp
      // 04b: iflt 0d2
      // 04e: ifeq 0d1
      // 051: goto 058
      // 054: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 057: athrow
      // 058: ifeq 0bc
      // 05b: goto 062
      // 05e: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 061: athrow
      // 062: aload 8
      // 064: invokevirtual java/lang/StackTraceElement.getClassName ()Ljava/lang/String;
      // 067: sipush 7272
      // 06a: ldc2_w 9084165104793333674
      // 06d: lload 1
      // 06e: lxor
      // 06f: invokedynamic k (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4I_197.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 077: iload 3
      // 078: ifeq 11a
      // 07b: goto 082
      // 07e: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 081: athrow
      // 082: ifne 119
      // 085: goto 08c
      // 088: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08b: athrow
      // 08c: aload 8
      // 08e: invokevirtual java/lang/StackTraceElement.getClassName ()Ljava/lang/String;
      // 091: sipush 2002
      // 094: ldc2_w 4485934822307640339
      // 097: lload 1
      // 098: lxor
      // 099: invokedynamic k (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4I_197.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0a1: iload 3
      // 0a2: ifeq 11a
      // 0a5: goto 0ac
      // 0a8: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0ab: athrow
      // 0ac: ifne 119
      // 0af: goto 0b6
      // 0b2: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b5: athrow
      // 0b6: bipush 1
      // 0b7: ireturn
      // 0b8: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0bb: athrow
      // 0bc: aload 8
      // 0be: invokevirtual java/lang/StackTraceElement.getClassName ()Ljava/lang/String;
      // 0c1: sipush 21710
      // 0c4: ldc2_w 8171711741417973517
      // 0c7: lload 1
      // 0c8: lxor
      // 0c9: invokedynamic k (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4I_197.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0d1: iload 3
      // 0d2: lload 1
      // 0d3: lconst_0
      // 0d4: lcmp
      // 0d5: ifle 102
      // 0d8: ifeq 101
      // 0db: ifeq 112
      // 0de: goto 0e5
      // 0e1: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e4: athrow
      // 0e5: aload 8
      // 0e7: invokevirtual java/lang/StackTraceElement.getMethodName ()Ljava/lang/String;
      // 0ea: sipush 3222
      // 0ed: ldc2_w 4242639530910302038
      // 0f0: lload 1
      // 0f1: lxor
      // 0f2: invokedynamic k (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_4I_197.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0fa: goto 101
      // 0fd: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 100: athrow
      // 101: iload 3
      // 102: ifeq 110
      // 105: ifeq 112
      // 108: goto 10f
      // 10b: invokestatic me/rerere/matrix/C__/C_4I_197.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 10e: athrow
      // 10f: bipush 1
      // 110: istore 4
      // 112: iinc 7 1
      // 115: iload 3
      // 116: ifne 02d
      // 119: bipush 0
      // 11a: ireturn
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (40 -> 50): 51 me/rerere/matrix/_/ls
      // try (49 -> 63): 64 me/rerere/matrix/_/ls
      // try (53 -> 67): 68 me/rerere/matrix/_/ls
      // try (66 -> 80): 81 me/rerere/matrix/_/ls
      // try (70 -> 84): 85 me/rerere/matrix/_/ls
      // try (83 -> 89): 89 me/rerere/matrix/_/ls
      // try (99 -> 106): 107 me/rerere/matrix/_/ls
      // try (105 -> 117): 118 me/rerere/matrix/_/ls
      // try (120 -> 123): 124 me/rerere/matrix/_/ls
   }

   public static Set m_6_R2(Object[] var0) {
      Predicate var1 = (Predicate)var0[0];
      return Bukkit.getOnlinePlayers().stream().filter(var1).collect(Collectors.toSet());
   }

   public static void m_6_1745(int[] var0) {
      fd_6_742 = var0;
   }

   public static int[] m_6_1746() {
      return fd_6_742;
   }

   static {
      long var0 = a ^ 88282249573463L;
      m_6_1745(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u0089ÀI¼/\u0002*æ©\u000b¡ãý\u0016 \n\u0099.Kü\u009d®ònO¯Ó¶Ù`\u000b¥\u0018\u009e:ãÇ\u0098¶\u0000$\u009eÌ¦\u009b\u001aÂûÕÃCd\fUw\u000e\u009b";
      int var8 = "\u0089ÀI¼/\u0002*æ©\u000b¡ãý\u0016 \n\u0099.Kü\u009d®ònO¯Ó¶Ù`\u000b¥\u0018\u009e:ãÇ\u0098¶\u0000$\u009eÌ¦\u009b\u001aÂûÕÃCd\fUw\u000e\u009b"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "3¼÷Æ\u0085b\u0094äü\u0001\r\u0084£nÔ\u0082áã[\u0091\u0003\u008cÇ\u0080¤\u00adùX¸®Í\u001fZ¨\u009e&\\\u0082ðV@[Z\u0088\u000bÝ\\wÿÝÞ\u0095î»°·àãÈ[\u008b:áñsià\u0010(çüÖª=n({\u0006¼ïSúýÆ.9ý{tÍ.àtÝ\u0013iYÿñ¦Ð|\u00931É";
                  var8 = "3¼÷Æ\u0085b\u0094äü\u0001\r\u0084£nÔ\u0082áã[\u0091\u0003\u008cÇ\u0080¤\u00adùX¸®Í\u001fZ¨\u009e&\\\u0082ðV@[Z\u0088\u000bÝ\\wÿÝÞ\u0095î»°·àãÈ[\u008b:áñsià\u0010(çüÖª=n({\u0006¼ïSúýÆ.9ý{tÍ.àtÝ\u0013iYÿñ¦Ð|\u00931É"
                     .length();
                  var5 = '(';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26933;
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
            throw new RuntimeException("me/rerere/matrix/_/4I", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4I" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
