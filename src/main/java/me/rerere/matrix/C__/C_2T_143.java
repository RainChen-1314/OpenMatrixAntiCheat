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
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;

public final class C_2T_143 {
   @NotNull
   private final C_1n_102 fd_6_468;
   private int fd_0_469;
   @NotNull
   private final BlockFace fd_1_470;
   private final long fd_9_471;
   @Nullable
   private C_1n_102 fd_5_472;
   private boolean fd_6y_473;
   private final int fd_7_474;
   private final int fd_8_475;
   private final int fd_2_476;
   @NotNull
   private final C_1Z_93 fd_3_477;
   private static String[] fd_4_478;
   private static final long a = aq.a(-7862402475180236776L, 954917722566601130L, MethodHandles.lookup().lookupClass()).a(101918100039673L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;

   public final long m_6_R0(Object[] var1) {
      return this.fd_9_471;
   }

   @NotNull
   public final C_1Z_93 m_6_R1(Object[] var1) {
      return this.fd_3_477;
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
      // 00: getstatic me/rerere/matrix/C__/C_2T_143.a J
      // 03: ldc2_w 10575622834777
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
      // 1a: invokestatic me/rerere/matrix/C__/C_2T_143.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_2T_143.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 0
      // 25: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 28: iload 4
      // 2a: ifne 50
      // 2d: aload 1
      // 2e: dup
      // 2f: ifnull 48
      // 32: goto 39
      // 35: invokestatic me/rerere/matrix/C__/C_2T_143.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38: athrow
      // 39: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 3c: iload 4
      // 3e: ifeq 51
      // 41: goto 48
      // 44: invokestatic me/rerere/matrix/C__/C_2T_143.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 47: athrow
      // 48: pop
      // 49: goto 50
      // 4c: invokestatic me/rerere/matrix/C__/C_2T_143.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 4f: athrow
      // 50: aconst_null
      // 51: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 54: iload 4
      // 56: ifne 81
      // 59: ifne 69
      // 5c: goto 63
      // 5f: invokestatic me/rerere/matrix/C__/C_2T_143.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 62: athrow
      // 63: bipush 0
      // 64: ireturn
      // 65: invokestatic me/rerere/matrix/C__/C_2T_143.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 68: athrow
      // 69: aload 1
      // 6a: getstatic me/rerere/matrix/C__/C_2T_143.b Ljava/lang/String;
      // 6d: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 70: aload 1
      // 71: checkcast me/rerere/matrix/C__/C_2T_143
      // 74: pop
      // 75: aload 0
      // 76: getfield me/rerere/matrix/C__/C_2T_143.fd_9_471 J
      // 79: aload 1
      // 7a: checkcast me/rerere/matrix/C__/C_2T_143
      // 7d: getfield me/rerere/matrix/C__/C_2T_143.fd_9_471 J
      // 80: lcmp
      // 81: iload 4
      // 83: ifne 97
      // 86: ifeq 96
      // 89: goto 90
      // 8c: invokestatic me/rerere/matrix/C__/C_2T_143.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8f: athrow
      // 90: bipush 0
      // 91: ireturn
      // 92: invokestatic me/rerere/matrix/C__/C_2T_143.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 95: athrow
      // 96: bipush 1
      // 97: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 25): 26 me/rerere/matrix/_/ls
      // try (22 -> 31): 32 me/rerere/matrix/_/ls
      // try (28 -> 35): 36 me/rerere/matrix/_/ls
      // try (39 -> 43): 44 me/rerere/matrix/_/ls
      // try (42 -> 48): 48 me/rerere/matrix/_/ls
      // try (62 -> 65): 66 me/rerere/matrix/_/ls
      // try (64 -> 70): 70 me/rerere/matrix/_/ls
   }

   public final void m_6_1260(@Nullable C_1n_102 var1) {
      this.fd_5_472 = var1;
   }

   public final void m_2_R0(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.fd_0_469 = var2;
   }

   public final int m_6_R2(Object[] var1) {
      return this.fd_8_475;
   }

   @Override
   public int hashCode() {
      return Long.hashCode(this.fd_9_471);
   }

   public final void m_6_R3(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_6y_473 = var2;
   }

   @NotNull
   public final C_1n_102 m_2_R1(Object[] var1) {
      return this.fd_6_468;
   }

   @NotNull
   public final Block m_6_1264(@NotNull World var1) {
      return var1.getBlockAt(this.fd_7_474, this.fd_2_476, this.fd_8_475);
   }

   public final int m_2_R2(Object[] var1) {
      return this.fd_2_476;
   }

   public final int m_0_1265(Object[] var1) {
      return this.fd_0_469;
   }

   @Nullable
   public final C_1n_102 m_6_R4(Object[] var1) {
      return this.fd_5_472;
   }

   @NotNull
   public final BlockFace m_6_R5(Object[] var1) {
      return this.fd_1_470;
   }

   public final boolean m_6_R6(Object[] var1) {
      return this.fd_6y_473;
   }

   public final int m_4_1266(Object[] var1) {
      return this.fd_7_474;
   }

   public C_2T_143(long var1, @NotNull C_1Z_93 var3, int var4, int var5, int var6, @NotNull BlockFace var7, @NotNull C_1n_102 var8, @Nullable C_1n_102 var9) {
      long var10 = a ^ 108116397366011L;
      super();
      this.fd_9_471 = var1;
      this.fd_3_477 = var3;
      this.fd_7_474 = var4;
      this.fd_2_476 = var5;
      this.fd_8_475 = var6;
      this.fd_1_470 = var7;
      this.fd_6_468 = var8;
      this.fd_5_472 = var9;
      this.fd_6y_473 = (boolean)a(28990, 3609210635089200940L ^ var10);
   }

   public static void m_6_1267(String[] var0) {
      fd_4_478 = var0;
   }

   public static String[] m_6_1268() {
      return fd_4_478;
   }

   static {
      long var11 = a ^ 105099440211357L;
      m_6_1267(null);
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal(
         "³\u001f}\u0001¼³\u000e\u0012\u0096\u0082\u0099ð\u0085\u0010Kc\u0086o¥(vM¼\\×ìE\u0006UðbNýmÎk\"\"çü¶[\u0014±ð\u000e\u0013ÄÄ\u0099dÒÖ\u0084ý×(Ö[m\u0001\u0007m~¹ié\u008cUì\u0005R¹âI\u0091\u009ar°³\u001c@¡=ß\u0011-\u0003»\u008fÐ\u009dúMR\u0016T*YÆËV\u008bÃÈ\u0081\u0095õñ\u001b@R"
            .getBytes("ISO-8859-1")
      );
      String var19 = a(var15).intern();
      int var10001 = -1;
      b = var19;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "çT?ËÔ7K¯\u0096êbYà\u0093/´";
      int var5 = "çT?ËÔ7K¯\u0096êbYà\u0093/´".length();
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
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new Integer[2];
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2433;
      if (d[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/2T", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         d[var3] = var15;
      }

      return d[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/2T" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
