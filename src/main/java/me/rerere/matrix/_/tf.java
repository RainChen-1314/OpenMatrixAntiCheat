package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class tf {
   private static boolean fd_6_1702;
   private static final long a = aq.a(-1764937608638464004L, 1416066619898725355L, MethodHandles.lookup().lookupClass()).a(114683774957282L);
   private static final String b;

   @NotNull
   public final String u() {
      return co.m_0_2570(new Object[0]);
   }

   @NotNull
   public final String m_6_3555(Object[] var1) {
      return co.m_2_2569(new Object[0]);
   }

   @NotNull
   public final String o() {
      return co.m_6_2571(new Object[0]);
   }

   @NotNull
   public final String t() {
      return co.m_1_2573(new Object[0]);
   }

   @NotNull
   public final String z() {
      return co.m_4_2568(new Object[0]);
   }

   @NotNull
   public final String x() {
      return co.m_5_2572(new Object[0]);
   }

   @NotNull
   public final String m_2_3556(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/_/tf.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: invokevirtual me/rerere/matrix/_/tf.u ()Ljava/lang/String;
      // 1b: iload 4
      // 1d: ifne 3b
      // 20: getstatic me/rerere/matrix/_/tf.b Ljava/lang/String;
      // 23: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 26: ifne 3e
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/_/tf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 2f: athrow
      // 30: aload 0
      // 31: invokevirtual me/rerere/matrix/_/tf.u ()Ljava/lang/String;
      // 34: goto 3b
      // 37: invokestatic me/rerere/matrix/_/tf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3a: athrow
      // 3b: goto 41
      // 3e: getstatic me/rerere/matrix/_/hi.name Ljava/lang/String;
      // 41: areturn
      // try (14 -> 21): 22 me/rerere/matrix/_/ls
      // try (18 -> 26): 27 me/rerere/matrix/_/ls
   }

   public static void m_6_3557(boolean var0) {
      fd_6_1702 = var0;
   }

   public static boolean m_2_3558() {
      return fd_6_1702;
   }

   public static boolean m_6_3559() {
      boolean var0 = m_2_3558();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 121714983019801L;
      m_6_3557(false);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Ud|+ËoUÚöëHqí\u0087z\u0086".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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
}
