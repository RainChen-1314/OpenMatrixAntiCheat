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
import me.rerere.matrix._.jv;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.ConfigurationSection;

public final class C_6m_293 {
   @NotNull
   private final jv fd_2_1113;
   @NotNull
   private final ConfigurationSection fd_6_1114;
   private static int[] fd_0_1115;
   private static final long a = aq.a(-7277268976280139806L, -4847384604938963785L, MethodHandles.lookup().lookupClass()).a(255237259726275L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   @Override
   public int hashCode() {
      long var1 = a ^ 17319557638823L;
      int var3 = this.fd_2_1113.hashCode();
      return var3 * (int)e + this.fd_6_1114.hashCode();
   }

   @NotNull
   public final C_6m_293 m_6_2345(@NotNull jv var1, @NotNull ConfigurationSection var2) {
      return new C_6m_293(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 134990226832800L;
      long var3 = var1 ^ 128878528438202L;
      return m_6_R1(new Object[]{this.fd_2_1113, this.fd_6_1114, var3});
   }

   public C_6m_293(@NotNull jv var1, @NotNull ConfigurationSection var2) {
      this.fd_2_1113 = var1;
      this.fd_6_1114 = var2;
   }

   @NotNull
   public final ConfigurationSection m_2_R0(Object[] var1) {
      return this.fd_6_1114;
   }

   @NotNull
   public final jv m_2_R1(Object[] var1) {
      return this.fd_2_1113;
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
      // 00: getstatic me/rerere/matrix/C__/C_6m_293.a J
      // 03: ldc2_w 79952303442699
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 0
      // 0e: iload 4
      // 10: ifne 25
      // 13: aload 1
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/C__/C_6m_293.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_6m_293.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifne 3e
      // 2a: instanceof me/rerere/matrix/C__/C_6m_293
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_6m_293.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_6m_293.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_6m_293
      // 41: astore 5
      // 43: aload 0
      // 44: iload 4
      // 46: ifne 62
      // 49: getfield me/rerere/matrix/C__/C_6m_293.fd_2_1113 Lme/rerere/matrix/_/jv;
      // 4c: aload 5
      // 4e: getfield me/rerere/matrix/C__/C_6m_293.fd_2_1113 Lme/rerere/matrix/_/jv;
      // 51: if_acmpeq 61
      // 54: goto 5b
      // 57: invokestatic me/rerere/matrix/C__/C_6m_293.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5a: athrow
      // 5b: bipush 0
      // 5c: ireturn
      // 5d: invokestatic me/rerere/matrix/C__/C_6m_293.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: aload 0
      // 62: getfield me/rerere/matrix/C__/C_6m_293.fd_6_1114 Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection;
      // 65: aload 5
      // 67: getfield me/rerere/matrix/C__/C_6m_293.fd_6_1114 Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection;
      // 6a: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 6d: iload 4
      // 6f: ifne 83
      // 72: ifne 82
      // 75: goto 7c
      // 78: invokestatic me/rerere/matrix/C__/C_6m_293.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7b: athrow
      // 7c: bipush 0
      // 7d: ireturn
      // 7e: invokestatic me/rerere/matrix/C__/C_6m_293.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 81: athrow
      // 82: bipush 1
      // 83: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 40): 41 me/rerere/matrix/_/ls
      // try (36 -> 45): 45 me/rerere/matrix/_/ls
      // try (48 -> 55): 56 me/rerere/matrix/_/ls
      // try (54 -> 60): 60 me/rerere/matrix/_/ls
   }

   @NotNull
   public final ConfigurationSection m_6_R2(Object[] var1) {
      return this.fd_6_1114;
   }

   @NotNull
   public final jv m_6_R3(Object[] var1) {
      return this.fd_2_1113;
   }

   public static void m_6_2352(int[] var0) {
      fd_0_1115 = var0;
   }

   public static int[] m_6_2353() {
      return fd_0_1115;
   }

   static {
      long var5 = a ^ 138444069005850L;
      m_6_2352(null);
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
      String var11 = "\u009f\n\bWìÍÊRh\rÃ\u0006\u009e¯\nå\u0091z¢I \u0084N\u009c\u001e\u00adè \u009fÍ7\u0012×\u008djV_\u00ad0q(¶>wæy*GáçFÏ%°\u0014Sø\u007f4[\u000b\u008d\u0016'x\t\u000fåu;N<\"O²\u000e\u008eZ\u001d{¨";
      int var13 = "\u009f\n\bWìÍÊRh\rÃ\u0006\u009e¯\nå\u0091z¢I \u0084N\u009c\u001e\u00adè \u009fÍ7\u0012×\u008djV_\u00ad0q(¶>wæy*GáçFÏ%°\u0014Sø\u007f4[\u000b\u008d\u0016'x\t\u000fåu;N<\"O²\u000e\u008eZ\u001d{¨"
         .length();
      char var10 = '(';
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
            long var2 = 3139260266589740176L;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9580;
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
            throw new RuntimeException("me/rerere/matrix/_/6m", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6m" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
