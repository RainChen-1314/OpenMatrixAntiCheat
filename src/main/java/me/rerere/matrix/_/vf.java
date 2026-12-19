package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.C__.C_6p_296;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.block.Block;

public final class vf {
   @NotNull
   private final Set fd_6_1732 = new LinkedHashSet();
   private static String[] fd_2_1733;
   private static final long a = aq.a(-8714600468725582588L, 4733336349064440492L, MethodHandles.lookup().lookupClass()).a(191951863736832L);
   private static final long[] b;
   private static final Long[] c;
   private static final Map d = new HashMap(13);

   public final boolean m_6_3652(long param1, byte param3, @NotNull Location param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 1
      // 01: bipush 8
      // 03: lshl
      // 04: iload 3
      // 05: i2l
      // 06: bipush 56
      // 08: lshl
      // 09: bipush 56
      // 0b: lushr
      // 0c: lor
      // 0d: getstatic me/rerere/matrix/_/vf.a J
      // 10: lxor
      // 11: lstore 5
      // 13: lload 5
      // 15: dup2
      // 16: ldc2_w 123825265943717
      // 19: lxor
      // 1a: lstore 7
      // 1c: pop2
      // 1d: invokestatic me/rerere/matrix/_/nb.m_h_R1 ()J
      // 20: lstore 10
      // 22: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 25: aload 0
      // 26: getfield me/rerere/matrix/_/vf.fd_6_1732 Ljava/util/Set;
      // 29: checkcast java/lang/Iterable
      // 2c: astore 12
      // 2e: istore 9
      // 30: bipush 0
      // 31: istore 13
      // 33: aload 12
      // 35: iload 9
      // 37: ifeq 71
      // 3a: instanceof java/util/Collection
      // 3d: ifeq 6f
      // 40: goto 47
      // 43: invokestatic me/rerere/matrix/_/vf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 46: athrow
      // 47: aload 12
      // 49: checkcast java/util/Collection
      // 4c: iload 9
      // 4e: ifeq 71
      // 51: goto 58
      // 54: invokestatic me/rerere/matrix/_/vf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 57: athrow
      // 58: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 5d: ifeq 6f
      // 60: goto 67
      // 63: invokestatic me/rerere/matrix/_/vf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 66: athrow
      // 67: bipush 0
      // 68: goto ef
      // 6b: invokestatic me/rerere/matrix/_/vf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 6e: athrow
      // 6f: aload 12
      // 71: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 76: astore 14
      // 78: aload 14
      // 7a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 7f: ifeq ee
      // 82: aload 14
      // 84: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 89: astore 15
      // 8b: aload 15
      // 8d: checkcast me/rerere/matrix/C__/C_6p_296
      // 90: astore 16
      // 92: bipush 0
      // 93: istore 17
      // 95: aload 16
      // 97: aload 4
      // 99: lload 7
      // 9b: invokevirtual me/rerere/matrix/C__/C_6p_296.m_6_2381 (Lorg/bukkit/Location;J)Z
      // 9e: iload 9
      // a0: ifeq c8
      // a3: ifeq db
      // a6: lload 10
      // a8: aload 16
      // aa: bipush 0
      // ab: anewarray 4
      // ae: invokevirtual me/rerere/matrix/C__/C_6p_296.m_6_R2 ([Ljava/lang/Object;)J
      // b1: lsub
      // b2: sipush 21043
      // b5: ldc2_w 941404788734232934
      // b8: lload 5
      // ba: lxor
      // bb: invokedynamic f (IJ)J bsm=me/rerere/matrix/_/vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: lcmp
      // c1: goto c8
      // c4: invokestatic me/rerere/matrix/_/vf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // c7: athrow
      // c8: iload 9
      // ca: ifeq d8
      // cd: ifgt db
      // d0: goto d7
      // d3: invokestatic me/rerere/matrix/_/vf.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // d6: athrow
      // d7: bipush 1
      // d8: goto dc
      // db: bipush 0
      // dc: ifeq 78
      // df: bipush 1
      // e0: iload 9
      // e2: lload 1
      // e3: lconst_0
      // e4: lcmp
      // e5: ifle a0
      // e8: ifeq 9e
      // eb: goto ef
      // ee: bipush 0
      // ef: ireturn
      // try (29 -> 34): 35 me/rerere/matrix/_/ls
      // try (32 -> 41): 42 me/rerere/matrix/_/ls
      // try (37 -> 46): 47 me/rerere/matrix/_/ls
      // try (44 -> 51): 51 me/rerere/matrix/_/ls
      // try (73 -> 86): 87 me/rerere/matrix/_/ls
      // try (89 -> 92): 93 me/rerere/matrix/_/ls
   }

   public final void m_6_3653(@NotNull Block var1) {
      this.fd_6_1732.add(new C_6p_296(var1.getX(), var1.getY(), var1.getZ()));
   }

   @NotNull
   public final Set h() {
      return this.fd_6_1732;
   }

   public final void m_6_3654(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (this.fd_6_1732.isEmpty()) {
            return;
         }
      } catch (ls var6) {
         throw a(var6);
      }

      long var4 = nb.x();
      this.fd_6_1732.removeIf(var1x -> (Boolean)var0.invoke(var1x));
   }

   public static void m_6_3655(String[] var0) {
      fd_2_1733 = var0;
   }

   public static String[] m_6_3656() {
      return fd_2_1733;
   }

   static {
      long var0 = a ^ 137506099232595L;
      m_6_3655(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "nÔ\u000bX\u000fó»9\u008bHÚ\u0087\u0098\u0088F\u0016";
      int var7 = "nÔ\u000bX\u000fó»9\u008bHÚ\u0087\u0098\u0088F\u0016".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new Long[2];
   }

   private static ls a(ls var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14;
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
            throw new RuntimeException("me/rerere/matrix/_/vf", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/vf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
