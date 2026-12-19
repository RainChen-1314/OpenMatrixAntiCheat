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
import org.bukkit.Location;

public class qi {
   public double fd_0_1620;
   public double fd_4_1621;
   public double fd_6_1622;
   public long fd_2_1623;
   private static boolean fd_1_1624;
   private static final long a = aq.a(-6370990823058020407L, 1806482099551470141L, MethodHandles.lookup().lookupClass()).a(172975375762537L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   public double m_2_3330(Object[] var1) {
      return this.fd_4_1621;
   }

   public double m_6_R0(Object[] var1) {
      return this.fd_6_1622;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 52188727044573L;
      int var3 = a(32163, 8428486725345710292L ^ var1);
      int var4 = 1;
      long var5 = Double.doubleToLongBits(this.m_2_3330(new Object[0]));
      var4 = var4 * a(15922, 7762230501246948167L ^ var1) + (int)(var5 >>> a(5115, 4294080466555633293L ^ var1) ^ var5);
      long var7 = Double.doubleToLongBits(this.m_0_3334(new Object[0]));
      var4 = var4 * a(15922, 7762230501246948167L ^ var1) + (int)(var7 >>> a(12553, 7518263978979023997L ^ var1) ^ var7);
      long var9 = Double.doubleToLongBits(this.m_6_R0(new Object[0]));
      return var4 * a(15922, 7762230501246948167L ^ var1) + (int)(var9 >>> a(12553, 7518263978979023997L ^ var1) ^ var9);
   }

   public boolean m_6_R1(Object[] var1) {
      Object var2 = var1[0];
      return var2 instanceof qi;
   }

   public qi(@NotNull Location var1) {
      this.fd_4_1621 = var1.getX();
      this.fd_0_1620 = var1.getY();
      this.fd_6_1622 = var1.getZ();
   }

   public qi(double var1, double var3, double var5, long var7) {
      this.fd_4_1621 = var1;
      this.fd_0_1620 = var3;
      this.fd_6_1622 = var5;
      this.fd_2_1623 = var7;
   }

   public long m_6_R2(Object[] var1) {
      return this.fd_2_1623;
   }

   public double m_0_3334(Object[] var1) {
      return this.fd_0_1620;
   }

   public qi(double var1, double var3, double var5) {
      this.fd_4_1621 = var1;
      this.fd_0_1620 = var3;
      this.fd_6_1622 = var5;
      this.fd_2_1623 = nb.x();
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
      // 00: getstatic me/rerere/matrix/_/qi.a J
      // 03: ldc2_w 117057242435903
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 4
      // 0d: aload 1
      // 0e: iload 4
      // 10: ifne 25
      // 13: aload 0
      // 14: if_acmpne 24
      // 17: goto 1e
      // 1a: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifne 3e
      // 2a: instanceof me/rerere/matrix/_/qi
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/_/qi
      // 41: astore 5
      // 43: aload 5
      // 45: aload 0
      // 46: bipush 1
      // 47: anewarray 4
      // 4a: dup_x1
      // 4b: swap
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: invokevirtual me/rerere/matrix/_/qi.m_6_R1 ([Ljava/lang/Object;)Z
      // 52: iload 4
      // 54: ifne 7b
      // 57: ifne 67
      // 5a: goto 61
      // 5d: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 60: athrow
      // 61: bipush 0
      // 62: ireturn
      // 63: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 66: athrow
      // 67: aload 0
      // 68: bipush 0
      // 69: anewarray 4
      // 6c: invokevirtual me/rerere/matrix/_/qi.m_2_3330 ([Ljava/lang/Object;)D
      // 6f: aload 5
      // 71: bipush 0
      // 72: anewarray 4
      // 75: invokevirtual me/rerere/matrix/_/qi.m_2_3330 ([Ljava/lang/Object;)D
      // 78: invokestatic java/lang/Double.compare (DD)I
      // 7b: iload 4
      // 7d: ifne a4
      // 80: ifeq 90
      // 83: goto 8a
      // 86: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 89: athrow
      // 8a: bipush 0
      // 8b: ireturn
      // 8c: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 8f: athrow
      // 90: aload 0
      // 91: bipush 0
      // 92: anewarray 4
      // 95: invokevirtual me/rerere/matrix/_/qi.m_0_3334 ([Ljava/lang/Object;)D
      // 98: aload 5
      // 9a: bipush 0
      // 9b: anewarray 4
      // 9e: invokevirtual me/rerere/matrix/_/qi.m_0_3334 ([Ljava/lang/Object;)D
      // a1: invokestatic java/lang/Double.compare (DD)I
      // a4: iload 4
      // a6: ifne cd
      // a9: ifeq b9
      // ac: goto b3
      // af: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b2: athrow
      // b3: bipush 0
      // b4: ireturn
      // b5: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // b8: athrow
      // b9: aload 0
      // ba: bipush 0
      // bb: anewarray 4
      // be: invokevirtual me/rerere/matrix/_/qi.m_6_R0 ([Ljava/lang/Object;)D
      // c1: aload 5
      // c3: bipush 0
      // c4: anewarray 4
      // c7: invokevirtual me/rerere/matrix/_/qi.m_6_R0 ([Ljava/lang/Object;)D
      // ca: invokestatic java/lang/Double.compare (DD)I
      // cd: iload 4
      // cf: ifne e3
      // d2: ifeq e2
      // d5: goto dc
      // d8: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // db: athrow
      // dc: bipush 0
      // dd: ireturn
      // de: invokestatic me/rerere/matrix/_/qi.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // e1: athrow
      // e2: bipush 1
      // e3: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 46): 47 me/rerere/matrix/_/ls
      // try (45 -> 51): 51 me/rerere/matrix/_/ls
      // try (62 -> 65): 66 me/rerere/matrix/_/ls
      // try (64 -> 70): 70 me/rerere/matrix/_/ls
      // try (81 -> 84): 85 me/rerere/matrix/_/ls
      // try (83 -> 89): 89 me/rerere/matrix/_/ls
      // try (100 -> 103): 104 me/rerere/matrix/_/ls
      // try (102 -> 108): 108 me/rerere/matrix/_/ls
   }

   public static void m_6_3335(boolean var0) {
      fd_1_1624 = var0;
   }

   public static boolean m_6_3336() {
      return fd_1_1624;
   }

   public static boolean m_2_3337() {
      boolean var0 = m_6_3336();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
      }
   }

   static {
      m_6_3335(true);
      long var0 = a ^ 113967934475752L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "ÓÛyz²×0¬»É¿Kmúq\u0018";
      int var7 = "ÓÛyz²×0¬»É¿Kmúq\u0018".length();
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
                     c = new Integer[4];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "v\u0089\u0092\u009d%*¿·~fhä\u0096\u001e][";
                  var7 = "v\u0089\u0092\u009d%*¿·~fhä\u0096\u001e][".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21366;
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
            throw new RuntimeException("me/rerere/matrix/_/qi", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/qi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
