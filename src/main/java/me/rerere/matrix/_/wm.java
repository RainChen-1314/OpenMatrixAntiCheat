package me.rerere.matrix._;

import com.google.common.collect.Sets;
import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.kotlin.collections.SetsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class wm {
   @NotNull
   public static final wm fd_6_1761;
   private static boolean fd_2_1762;
   private static final long a = aq.a(7147121854570615551L, 7183390429760342592L, MethodHandles.lookup().lookupClass()).a(21568592959157L);
   private static final String b;

   @NotNull
   public static final Map h(@NotNull Object... param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/wm.a J
      // 03: ldc2_w 118648796776954
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 3
      // 0c: aload 0
      // 0d: arraylength
      // 0e: bipush 2
      // 0f: irem
      // 10: iload 3
      // 11: ifeq 1f
      // 14: ifne 22
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/_/wm.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: goto 23
      // 22: bipush 0
      // 23: ifne 3b
      // 26: bipush 0
      // 27: istore 5
      // 29: getstatic me/rerere/matrix/_/wm.b Ljava/lang/String;
      // 2c: astore 5
      // 2e: new java/lang/IllegalArgumentException
      // 31: dup
      // 32: aload 5
      // 34: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 37: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 3a: athrow
      // 3b: new java/util/LinkedHashMap
      // 3e: dup
      // 3f: invokespecial java/util/LinkedHashMap.<init> ()V
      // 42: checkcast java/util/Map
      // 45: astore 4
      // 47: aload 0
      // 48: arraylength
      // 49: bipush -1
      // 4a: iadd
      // 4b: istore 5
      // 4d: bipush 0
      // 4e: istore 6
      // 50: bipush 0
      // 51: iload 5
      // 53: bipush 2
      // 54: invokestatic me/rerere/matrix/thirdparty/kotlin/internal/ProgressionUtilKt.getProgressionLastElement (III)I
      // 57: istore 7
      // 59: iload 6
      // 5b: iload 7
      // 5d: iload 3
      // 5e: ifeq 88
      // 61: if_icmpgt 99
      // 64: goto 6b
      // 67: invokestatic me/rerere/matrix/_/wm.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 6a: athrow
      // 6b: aload 4
      // 6d: aload 0
      // 6e: iload 6
      // 70: aaload
      // 71: aload 0
      // 72: iload 6
      // 74: bipush 1
      // 75: iadd
      // 76: aaload
      // 77: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 7c: pop
      // 7d: iload 6
      // 7f: iload 7
      // 81: goto 88
      // 84: invokestatic me/rerere/matrix/_/wm.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 87: athrow
      // 88: if_icmpeq 99
      // 8b: iinc 6 2
      // 8e: iload 3
      // 8f: ifne 6b
      // 92: goto 99
      // 95: invokestatic me/rerere/matrix/_/wm.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 98: athrow
      // 99: aload 4
      // 9b: areturn
      // try (6 -> 13): 14 java/lang/IllegalArgumentException
      // try (47 -> 52): 53 java/lang/IllegalArgumentException
      // try (51 -> 68): 69 java/lang/IllegalArgumentException
      // try (71 -> 75): 76 java/lang/IllegalArgumentException
   }

   static {
      long var0 = a ^ 75765074560552L;
      m_6_3733(true);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("¢\u0083!Ó£»h\u008akS\u008b\"\u008e\u009e0%À¦¸\u0091}(¢:ÇÊæ¾Á2\u0087I\u007fn\u001d±I±Á\u001d".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      fd_6_1761 = new wm();
   }

   @NotNull
   public static final LinkedHashSet h(Object var0) {
      LinkedHashSet var1 = Sets.newLinkedHashSet();
      var1.add(var0);
      return var1;
   }

   @NotNull
   public static final Set m_6_3732(@NotNull Collection var0, long var1, byte var3) {
      long var4 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;

      try {
         if (var0.isEmpty()) {
            return SetsKt.emptySet();
         }
      } catch (IllegalArgumentException var6) {
         throw a(var6);
      }

      return EnumSet.copyOf(var0);
   }

   public static void m_6_3733(boolean var0) {
      fd_2_1762 = var0;
   }

   public static boolean m_6_3734() {
      return fd_2_1762;
   }

   public static boolean m_2_3735() {
      boolean var0 = m_6_3734();

      try {
         return !var0;
      } catch (IllegalArgumentException var1) {
         throw a(var1);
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
}
