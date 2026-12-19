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
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_02_3 {
   @NotNull
   private final String fd_2_35;
   @NotNull
   private final String fd_6_36;
   private static String[] fd_0_37;
   private static final long a = aq.a(2201965059600302177L, -1643521567551098058L, MethodHandles.lookup().lookupClass()).a(109120546818186L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   @NotNull
   public final String m_4_66(Object[] var1) {
      return this.fd_6_36;
   }

   @NotNull
   public final String m_2_67(Object[] var1) {
      return this.fd_6_36;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 94018864762701L;
      int var3 = this.fd_6_36.hashCode();
      return var3 * (int)e + this.fd_2_35.hashCode();
   }

   @NotNull
   public final String m_0_68(Object[] var1) {
      return this.fd_2_35;
   }

   public C_02_3(@NotNull String var1, @NotNull String var2) {
      this.fd_6_36 = var1;
      this.fd_2_35 = var2;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_02_3.a J
      // 03: ldc2_w 57431008043311
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: iload 4
      // 10: ifeq 25
      // 13: aload 1
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/C__/C_02_3.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_02_3.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifeq 3e
      // 2a: instanceof me/rerere/matrix/C__/C_02_3
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_02_3.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_02_3.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_02_3
      // 41: astore 5
      // 43: aload 0
      // 44: getfield me/rerere/matrix/C__/C_02_3.fd_6_36 Ljava/lang/String;
      // 47: aload 5
      // 49: getfield me/rerere/matrix/C__/C_02_3.fd_6_36 Ljava/lang/String;
      // 4c: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 4f: iload 4
      // 51: ifeq 70
      // 54: ifne 64
      // 57: goto 5e
      // 5a: invokestatic me/rerere/matrix/C__/C_02_3.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5d: athrow
      // 5e: bipush 0
      // 5f: ireturn
      // 60: invokestatic me/rerere/matrix/C__/C_02_3.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 63: athrow
      // 64: aload 0
      // 65: getfield me/rerere/matrix/C__/C_02_3.fd_2_35 Ljava/lang/String;
      // 68: aload 5
      // 6a: getfield me/rerere/matrix/C__/C_02_3.fd_2_35 Ljava/lang/String;
      // 6d: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 70: iload 4
      // 72: ifeq 86
      // 75: ifne 85
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/C__/C_02_3.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7e: athrow
      // 7f: bipush 0
      // 80: ireturn
      // 81: invokestatic me/rerere/matrix/C__/C_02_3.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 84: athrow
      // 85: bipush 1
      // 86: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 41): 42 me/rerere/matrix/_/ls
      // try (40 -> 46): 46 me/rerere/matrix/_/ls
      // try (53 -> 56): 57 me/rerere/matrix/_/ls
      // try (55 -> 61): 61 me/rerere/matrix/_/ls
   }

   @NotNull
   public final String m_6_R0() {
      return this.fd_2_35;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 96591532889264L;
      long var3 = var1 ^ 137673091154871L;
      String var10001 = this.fd_6_36;
      String var10002 = this.fd_2_35;
      return m_6_R0(new Object[]{var3, var10001, var10002});
   }

   @NotNull
   public final C_02_3 m_6_73(@NotNull String var1, @NotNull String var2) {
      return new C_02_3(var1, var2);
   }

   public static void m_6_74(String[] var0) {
      fd_0_37 = var0;
   }

   public static String[] m_6_R1() {
      return fd_0_37;
   }

   static {
      m_6_74(null);
      long var5 = a ^ 66414009272987L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[2];
      int var12 = 0;
      String var11 = "\u001c¯ìN\u001c£èt«éW\u009d\u008em\u0092\u0092¦µd\u0005ömm\"\u008b@ÉT\u0019_[B ÅÑ\\½\u009c+\u001f\f°½^\u0093IY\u000e_C¸-®ÙHHr \"L\u0099\u000f×%!";
      int var13 = "\u001c¯ìN\u001c£èt«éW\u009d\u008em\u0092\u0092¦µd\u0005ömm\"\u008b@ÉT\u0019_[B ÅÑ\\½\u009c+\u001f\f°½^\u0093IY\u000e_C¸-®ÙHHr \"L\u0099\u000f×%!"
         .length();
      char var10 = ' ';
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new String[2];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = 4315508185029166383L;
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
            long var23 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            e = var23;
            return;
         }

         var10 = var11.charAt(var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25278;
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
            throw new RuntimeException("me/rerere/matrix/_/02", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/02" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
