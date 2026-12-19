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
import org.bukkit.util.Vector;

public class hg {
   private boolean fd_4_1358;
   private final double fd_0_1359;
   private boolean fd_9_1360;
   private final double fd_5_1361;
   private final double fd_6_1362;
   private final boolean fd_8_1363;
   private final long fd_2_1364;
   private static boolean fd_1_1365;
   private static final long a = aq.a(3990210658328567139L, -896732147397496118L, MethodHandles.lookup().lookupClass()).a(174839777142227L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   public double m_4_R0(Object[] var1) {
      return this.fd_6_1362;
   }

   public long m_2_R0(Object[] var1) {
      return this.fd_2_1364;
   }

   public boolean m_5_R0(Object[] var1) {
      return this.fd_4_1358;
   }

   public double t() {
      return this.fd_6_1362;
   }

   public void m_2_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      this.fd_2_1364 = var2;
   }

   public void m_1_R0(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_4_1358 = var2;
   }

   public double m_0_R0() {
      return Math.sqrt(this.fd_0_1359 * this.fd_0_1359 + this.fd_5_1361 * this.fd_5_1361);
   }

   public void m_0_2812(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_8_1363 = var2;
   }

   @NotNull
   public Vector h() {
      return new Vector(this.fd_0_1359, this.fd_6_1362, this.fd_5_1361);
   }

   public boolean m_2_R2(Object[] var1) {
      return this.fd_9_1360;
   }

   public hg(double var1, double var3, double var5, long var7, boolean var9) {
      long var10 = a ^ 92874744273847L;
      super();
      this.fd_4_1358 = (boolean)a(15079, 8715794846555559942L ^ var10);
      this.fd_9_1360 = (boolean)a(32610, 1080617234204073344L ^ var10);
      this.fd_0_1359 = var1;
      this.fd_6_1362 = var3;
      this.fd_5_1361 = var5;
      this.fd_2_1364 = var7;
      this.fd_8_1363 = var9;
   }

   public boolean m_6_R0(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof hg;
   }

   public boolean m_9_2817(Object[] var1) {
      return this.fd_4_1358;
   }

   public void m_6_R1(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_4_1358 = var2;
   }

   public boolean m_1_R1(Object[] var1) {
      return this.fd_8_1363;
   }

   public boolean m_0_R1() {
      return this.fd_8_1363;
   }

   public double m_2_R3(Object[] var1) {
      return this.fd_5_1361;
   }

   public void m_4_R1(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_9_1360 = var2;
   }

   public double m_6_R2(Object[] var1) {
      return this.fd_0_1359;
   }

   public void m_5_R1(Object[] var1) {
      double var2 = (Double)var1[0];
      this.fd_6_1362 = var2;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 93545839224825L;
      int var4 = a(7505, 5183177348650763260L ^ var1);
      int var5 = 1;
      long var6 = Double.doubleToLongBits(this.m_6_R2(new Object[0]));
      var5 = var5 * a(17360, 8082224473838542202L ^ var1) + (int)(var6 >>> a(29012, 8114441908852322303L ^ var1) ^ var6);
      long var8 = Double.doubleToLongBits(this.t());
      var5 = var5 * a(17360, 8082224473838542202L ^ var1) + (int)(var8 >>> a(8197, 5348633168916790956L ^ var1) ^ var8);
      long var10 = Double.doubleToLongBits(this.m_2_R3(new Object[0]));
      int var10000 = sb.m_2_3534();
      var5 = var5 * a(17360, 8082224473838542202L ^ var1) + (int)(var10 >>> a(8197, 5348633168916790956L ^ var1) ^ var10);
      long var12 = this.m_6_R3(new Object[0]);
      var5 = var5 * a(17360, 8082224473838542202L ^ var1) + (int)(var12 >>> a(8197, 5348633168916790956L ^ var1) ^ var12);
      int var3 = var10000;

      int var10001;
      label60: {
         label59: {
            try {
               var10000 = var5 * a(17360, 8082224473838542202L ^ var1);
               var10001 = this.m_0_R1();
               if (var3 == 0) {
                  break label60;
               }

               if (var10001 != 0) {
                  break label59;
               }
            } catch (ls var16) {
               throw a(var16);
            }

            var10001 = a(15044, 318419034481009772L ^ var1);
            break label60;
         }

         var10001 = a(5031, 6569980924217003265L ^ var1);
      }

      var5 = var10000 + var10001;

      label50: {
         label49: {
            try {
               var10000 = var5 * a(17360, 8082224473838542202L ^ var1);
               var10001 = this.m_5_R0(new Object[0]);
               if (var3 == 0) {
                  break label50;
               }

               if (var10001 != 0) {
                  break label49;
               }
            } catch (ls var15) {
               throw a(var15);
            }

            var10001 = a(11547, 2591901902489990076L ^ var1);
            break label50;
         }

         var10001 = a(24706, 4126479519714901548L ^ var1);
      }

      var5 = var10000 + var10001;

      try {
         var10000 = var5 * a(17360, 8082224473838542202L ^ var1);
         byte var27 = this.m_2_R2(new Object[0]);
         if (var3 == 0) {
            return var10000 + var27;
         }

         if (var27 != 0) {
            return var10000 + a(24706, 4126479519714901548L ^ var1);
         }
      } catch (ls var14) {
         throw a(var14);
      }

      return var10000 + a(11547, 2591901902489990076L ^ var1);
   }

   public long m_6_R3(Object[] var1) {
      return this.fd_2_1364;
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
      // 000: getstatic me/rerere/matrix/_/hg.a J
      // 003: ldc2_w 9688383892926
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
      // 01a: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 023: athrow
      // 024: aload 1
      // 025: iload 4
      // 027: ifne 03e
      // 02a: instanceof me/rerere/matrix/_/hg
      // 02d: ifne 03d
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 036: athrow
      // 037: bipush 0
      // 038: ireturn
      // 039: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast me/rerere/matrix/_/hg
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
      // 04f: invokevirtual me/rerere/matrix/_/hg.m_6_R0 ([Ljava/lang/Object;)Z
      // 052: iload 4
      // 054: ifne 07b
      // 057: ifne 067
      // 05a: goto 061
      // 05d: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 060: athrow
      // 061: bipush 0
      // 062: ireturn
      // 063: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 066: athrow
      // 067: aload 0
      // 068: bipush 0
      // 069: anewarray 4
      // 06c: invokevirtual me/rerere/matrix/_/hg.m_6_R2 ([Ljava/lang/Object;)D
      // 06f: aload 5
      // 071: bipush 0
      // 072: anewarray 4
      // 075: invokevirtual me/rerere/matrix/_/hg.m_6_R2 ([Ljava/lang/Object;)D
      // 078: invokestatic java/lang/Double.compare (DD)I
      // 07b: iload 4
      // 07d: ifne 09c
      // 080: ifeq 090
      // 083: goto 08a
      // 086: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 089: athrow
      // 08a: bipush 0
      // 08b: ireturn
      // 08c: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 08f: athrow
      // 090: aload 0
      // 091: invokevirtual me/rerere/matrix/_/hg.t ()D
      // 094: aload 5
      // 096: invokevirtual me/rerere/matrix/_/hg.t ()D
      // 099: invokestatic java/lang/Double.compare (DD)I
      // 09c: iload 4
      // 09e: ifne 0c5
      // 0a1: ifeq 0b1
      // 0a4: goto 0ab
      // 0a7: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0aa: athrow
      // 0ab: bipush 0
      // 0ac: ireturn
      // 0ad: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: bipush 0
      // 0b3: anewarray 4
      // 0b6: invokevirtual me/rerere/matrix/_/hg.m_2_R3 ([Ljava/lang/Object;)D
      // 0b9: aload 5
      // 0bb: bipush 0
      // 0bc: anewarray 4
      // 0bf: invokevirtual me/rerere/matrix/_/hg.m_2_R3 ([Ljava/lang/Object;)D
      // 0c2: invokestatic java/lang/Double.compare (DD)I
      // 0c5: iload 4
      // 0c7: ifne 0ec
      // 0ca: ifeq 0da
      // 0cd: goto 0d4
      // 0d0: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d3: athrow
      // 0d4: bipush 0
      // 0d5: ireturn
      // 0d6: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0d9: athrow
      // 0da: aload 0
      // 0db: bipush 0
      // 0dc: anewarray 4
      // 0df: invokevirtual me/rerere/matrix/_/hg.m_6_R3 ([Ljava/lang/Object;)J
      // 0e2: aload 5
      // 0e4: bipush 0
      // 0e5: anewarray 4
      // 0e8: invokevirtual me/rerere/matrix/_/hg.m_6_R3 ([Ljava/lang/Object;)J
      // 0eb: lcmp
      // 0ec: iload 4
      // 0ee: ifne 105
      // 0f1: ifeq 101
      // 0f4: goto 0fb
      // 0f7: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0fa: athrow
      // 0fb: bipush 0
      // 0fc: ireturn
      // 0fd: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 100: athrow
      // 101: aload 0
      // 102: invokevirtual me/rerere/matrix/_/hg.m_0_R1 ()Z
      // 105: aload 5
      // 107: invokevirtual me/rerere/matrix/_/hg.m_0_R1 ()Z
      // 10a: iload 4
      // 10c: ifne 130
      // 10f: if_icmpeq 11f
      // 112: goto 119
      // 115: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 118: athrow
      // 119: bipush 0
      // 11a: ireturn
      // 11b: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 11e: athrow
      // 11f: aload 0
      // 120: bipush 0
      // 121: anewarray 4
      // 124: invokevirtual me/rerere/matrix/_/hg.m_5_R0 ([Ljava/lang/Object;)Z
      // 127: aload 5
      // 129: bipush 0
      // 12a: anewarray 4
      // 12d: invokevirtual me/rerere/matrix/_/hg.m_5_R0 ([Ljava/lang/Object;)Z
      // 130: iload 4
      // 132: ifne 162
      // 135: if_icmpeq 145
      // 138: goto 13f
      // 13b: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 13e: athrow
      // 13f: bipush 0
      // 140: ireturn
      // 141: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 144: athrow
      // 145: aload 0
      // 146: bipush 0
      // 147: anewarray 4
      // 14a: invokevirtual me/rerere/matrix/_/hg.m_2_R2 ([Ljava/lang/Object;)Z
      // 14d: iload 4
      // 14f: ifne 16c
      // 152: aload 5
      // 154: bipush 0
      // 155: anewarray 4
      // 158: invokevirtual me/rerere/matrix/_/hg.m_2_R2 ([Ljava/lang/Object;)Z
      // 15b: goto 162
      // 15e: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 161: athrow
      // 162: if_icmpeq 16b
      // 165: bipush 0
      // 166: ireturn
      // 167: invokestatic me/rerere/matrix/_/hg.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 16a: athrow
      // 16b: bipush 1
      // 16c: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (45 -> 51): 51 me/rerere/matrix/_/ls
      // try (62 -> 65): 66 me/rerere/matrix/_/ls
      // try (64 -> 70): 70 me/rerere/matrix/_/ls
      // try (77 -> 80): 81 me/rerere/matrix/_/ls
      // try (79 -> 85): 85 me/rerere/matrix/_/ls
      // try (96 -> 99): 100 me/rerere/matrix/_/ls
      // try (98 -> 104): 104 me/rerere/matrix/_/ls
      // try (115 -> 118): 119 me/rerere/matrix/_/ls
      // try (117 -> 123): 123 me/rerere/matrix/_/ls
      // try (127 -> 132): 133 me/rerere/matrix/_/ls
      // try (131 -> 137): 137 me/rerere/matrix/_/ls
      // try (147 -> 150): 151 me/rerere/matrix/_/ls
      // try (149 -> 155): 155 me/rerere/matrix/_/ls
      // try (157 -> 167): 168 me/rerere/matrix/_/ls
      // try (170 -> 173): 173 me/rerere/matrix/_/ls
   }

   public static void m_2_2818(boolean var0) {
      fd_1_1365 = var0;
   }

   public static boolean m_4_2819() {
      return fd_1_1365;
   }

   public static boolean m_6_2820() {
      boolean var0 = m_4_2819();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 73671292678550L;
      m_2_2818(false);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[10];
      int var5 = 0;
      String var6 = "T¿ªñÐ\u0087e¥ÕË\u0005ÿ[ç\u000fI5yoà\u0012\u008a \u0096íð±î\u0089\u008a\u007f0ÿà9pÿ\u000bô\u0010ëOÔ\u009bæ8iJkú¾öÚ\u008fuÈ#\u008e\u001dØÆå¾\u0097";
      int var7 = "T¿ªñÐ\u0087e¥ÕË\u0005ÿ[ç\u000fI5yoà\u0012\u008a \u0096íð±î\u0089\u008a\u007f0ÿà9pÿ\u000bô\u0010ëOÔ\u009bæ8iJkú¾öÚ\u008fuÈ#\u008e\u001dØÆå¾\u0097"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new Integer[10];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0096õ\b[Bº\u0092ÚiW\tY\u009d±ñ_";
                  var7 = "\u0096õ\b[Bº\u0092ÚiW\tY\u009d±ñ_".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27708;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/hg", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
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
         throw new RuntimeException("me/rerere/matrix/_/hg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
