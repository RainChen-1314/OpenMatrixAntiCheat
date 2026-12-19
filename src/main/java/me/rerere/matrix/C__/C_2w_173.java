package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public final class C_2w_173 {
   @NotNull
   private final List fd_6_581;
   @NotNull
   private final Map fd_0_582;
   @NotNull
   private final String fd_4_583;
   @NotNull
   private final List fd_2_584;
   private static final long a = aq.a(-6742727470119736261L, 1219498381063757161L, MethodHandles.lookup().lookupClass()).a(184268687776941L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public final Map m_2_R0(Object[] var1) {
      return this.fd_0_582;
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
      // 00: getstatic me/rerere/matrix/C__/C_2w_173.a J
      // 03: ldc2_w 34303560499083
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
      // 1a: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 23: athrow
      // 24: aload 1
      // 25: iload 4
      // 27: ifeq 3e
      // 2a: instanceof me/rerere/matrix/C__/C_2w_173
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast me/rerere/matrix/C__/C_2w_173
      // 41: astore 5
      // 43: aload 0
      // 44: getfield me/rerere/matrix/C__/C_2w_173.fd_4_583 Ljava/lang/String;
      // 47: aload 5
      // 49: getfield me/rerere/matrix/C__/C_2w_173.fd_4_583 Ljava/lang/String;
      // 4c: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 4f: iload 4
      // 51: ifeq 70
      // 54: ifne 64
      // 57: goto 5e
      // 5a: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 5d: athrow
      // 5e: bipush 0
      // 5f: ireturn
      // 60: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 63: athrow
      // 64: aload 0
      // 65: getfield me/rerere/matrix/C__/C_2w_173.fd_6_581 Ljava/util/List;
      // 68: aload 5
      // 6a: getfield me/rerere/matrix/C__/C_2w_173.fd_6_581 Ljava/util/List;
      // 6d: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 70: iload 4
      // 72: ifeq 91
      // 75: ifne 85
      // 78: goto 7f
      // 7b: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 7e: athrow
      // 7f: bipush 0
      // 80: ireturn
      // 81: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 84: athrow
      // 85: aload 0
      // 86: getfield me/rerere/matrix/C__/C_2w_173.fd_2_584 Ljava/util/List;
      // 89: aload 5
      // 8b: getfield me/rerere/matrix/C__/C_2w_173.fd_2_584 Ljava/util/List;
      // 8e: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 91: iload 4
      // 93: ifeq b2
      // 96: ifne a6
      // 99: goto a0
      // 9c: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 9f: athrow
      // a0: bipush 0
      // a1: ireturn
      // a2: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // a5: athrow
      // a6: aload 0
      // a7: getfield me/rerere/matrix/C__/C_2w_173.fd_0_582 Ljava/util/Map;
      // aa: aload 5
      // ac: getfield me/rerere/matrix/C__/C_2w_173.fd_0_582 Ljava/util/Map;
      // af: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // b2: iload 4
      // b4: ifeq c8
      // b7: ifne c7
      // ba: goto c1
      // bd: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // c0: athrow
      // c1: bipush 0
      // c2: ireturn
      // c3: invokestatic me/rerere/matrix/C__/C_2w_173.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // c6: athrow
      // c7: bipush 1
      // c8: ireturn
      // try (6 -> 11): 12 java/lang/IllegalArgumentException
      // try (9 -> 16): 16 java/lang/IllegalArgumentException
      // try (19 -> 23): 24 java/lang/IllegalArgumentException
      // try (21 -> 28): 28 java/lang/IllegalArgumentException
      // try (33 -> 41): 42 java/lang/IllegalArgumentException
      // try (40 -> 46): 46 java/lang/IllegalArgumentException
      // try (53 -> 56): 57 java/lang/IllegalArgumentException
      // try (55 -> 61): 61 java/lang/IllegalArgumentException
      // try (68 -> 71): 72 java/lang/IllegalArgumentException
      // try (70 -> 76): 76 java/lang/IllegalArgumentException
      // try (83 -> 86): 87 java/lang/IllegalArgumentException
      // try (85 -> 91): 91 java/lang/IllegalArgumentException
   }

   @NotNull
   public final String m_6_R1(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 58785157245873L;
      Object[] var10004 = new Object[]{null, var2};
      var10004[0] = var5;
      return this.m_2_R1(var10004);
   }

   @NotNull
   public final List m_0_R0(Object[] var1) {
      return this.fd_2_584;
   }

   @NotNull
   public final List m_6_R2(Object[] var1) {
      return this.fd_2_584;
   }

   @Nullable
   public final C_2w_173 m_6_1565(long var1, @NotNull String var3, byte var4) {
      long var5 = (var1 << 8 | (long)var4 << 56 >>> 56) ^ a;
      long var7 = var5 ^ 57912203849666L;
      String var10000 = this.m_0_R1(new Object[]{var3});
      C_2w_173 var11;
      if (var10000 != null) {
         String var9 = var10000;
         boolean var10 = false;
         var11 = C_0Y_35.m_6_373(var9, var7);
      } else {
         var11 = null;
      }

      return var11;
   }

   public C_2w_173(@NotNull String var1, @NotNull List var2, @NotNull List var3, @NotNull Map var4) {
      this.fd_4_583 = var1;
      this.fd_6_581 = var2;
      this.fd_2_584 = var3;
      this.fd_0_582 = var4;
   }

   @NotNull
   public final Map m_6_R3(Object[] var1) {
      return this.fd_0_582;
   }

   @Nullable
   public final Double m_6_R0(long var1, @NotNull String var3) {
      var1 = a ^ var1;

      try {
         String var10000 = this.m_0_R1(new Object[]{var3});
         if (var10000 != null) {
            return Double.parseDouble(var10000);
         }
      } catch (IllegalArgumentException var4) {
         throw a(var4);
      }

      return null;
   }

   @Nullable
   public final Player m_6_R4(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 71697302313869L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var5;
      return Bukkit.getPlayer(this.m_2_R1(var10004));
   }

   @NotNull
   public final List m_2_R2(Object[] var1) {
      return this.fd_6_581;
   }

   @NotNull
   public final String m_5_1569(Object[] var1) {
      return this.fd_4_583;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 130204471867536L;
      long var3 = var1 ^ 54206981462212L;
      List var10002 = this.fd_6_581;
      List var10003 = this.fd_2_584;
      Map var10004 = this.fd_0_582;
      return StringsKt.trimIndent(m_9_1568(new Object[]{this.fd_4_583, var3, var10002, var10003, var10004}));
   }

   @Nullable
   public final Player m_6_1570(long var1, byte var3, @NotNull String var4) {
      long var5 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      String var10000 = this.m_0_R1(new Object[]{var4});
      Player var9;
      if (var10000 != null) {
         String var7 = var10000;
         boolean var8 = false;
         var9 = Bukkit.getPlayer(var7);
      } else {
         var9 = null;
      }

      return var9;
   }

   @NotNull
   public final List m_4_R1(Object[] var1) {
      return this.fd_6_581;
   }

   @NotNull
   public final C_2w_173 m_2_R3(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 20288404299192L;
      long var7 = var2 ^ 55680109471259L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var7;
      return C_0Y_35.m_6_373(this.m_2_R1(var10004), var5);
   }

   public final double m_6_R5(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 7174817478706L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var5;
      return Double.parseDouble(this.m_2_R1(var10004));
   }

   @Nullable
   public final Boolean m_6_R1(long var1, @NotNull String var3) {
      var1 = a ^ var1;

      try {
         String var10000 = this.m_0_R1(new Object[]{var3});
         if (var10000 != null) {
            return Boolean.parseBoolean(var10000);
         }
      } catch (IllegalArgumentException var4) {
         throw a(var4);
      }

      return null;
   }

   @NotNull
   public final C_2w_173 m_6_1571(@NotNull String var1, @NotNull List var2, @NotNull List var3, @NotNull Map var4) {
      return new C_2w_173(var1, var2, var3, var4);
   }

   @Nullable
   public final Integer m_6_1572(@NotNull String var1, long var2, byte var4) {
      long var5 = (var2 << 8 | (long)var4 << 56 >>> 56) ^ a;

      try {
         String var10000 = this.m_0_R1(new Object[]{var1});
         if (var10000 != null) {
            return Integer.parseInt(var10000);
         }
      } catch (IllegalArgumentException var7) {
         throw a(var7);
      }

      return null;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 16791008255971L;
      int var3 = this.fd_4_583.hashCode();
      var3 = var3 * b(3534, 2341164154347275063L ^ var1) + this.fd_6_581.hashCode();
      var3 = var3 * b(31303, 5388094874956870845L ^ var1) + this.fd_2_584.hashCode();
      return var3 * b(31303, 5388094874956870845L ^ var1) + this.fd_0_582.hashCode();
   }

   public final int m_6_R6(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 33862502257366L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var5;
      return Integer.parseInt(this.m_2_R1(var10004));
   }

   @NotNull
   public final String m_1_1573(Object[] var1) {
      return this.fd_4_583;
   }

   public final boolean m_6_R7(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 135234495660055L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var5;
      return Boolean.parseBoolean(this.m_2_R1(var10004));
   }

   @Nullable
   public final String m_6_1574(@NotNull String var1) {
      return this.m_0_R1(new Object[]{var1});
   }

   static {
      long var11 = a ^ 15212693969918L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[9];
      int var18 = 0;
      String var17 = ":À\u0085Å·\u0014\u00ad¼Ù\u0000'D$EE8\u009da<\u0091»\u0089â\u0012ã\u0000l²\u0085t4\u0001×¿\u0017 ·\u0096\u008cÏr¾\u0018|\u009ajÍ§Y\u008cs\u0097 {w\u0091(\u0002^\u0099\u001eÕ\u0018ø;ßÛ\u0013`\u0002\u0015¢o~²LÕ¨a\u0000ª¶+\u0019\u00863wÉ\u0099\u0086í}\u0012þ\u001c\u0088w8\u001c\u0007·a\b?]\u0012E\u0096Ú²\n}\\\u009bg\u0081\u0081ÔÊs3Ïg\\uÁÑÍÎ;\u001dÃ$û!Ý2â@ÿJ0\u0094Û^ù\u0085\u0016\\j\u009f+ÃXX\u0092Â\u000bÃ¢\u0010®¾r)\u0014\u0017WåPuüÒ\u001bÅ\u0007\u0080µv.ÓF)` \u0014\u0099\u0089ÇÃ\u0093ÝÎ!¡\u0000¸Õ\u000b \u000e0÷$jwó\u0097&\u0003C\u008aÓ\u0080~\u0091\u0095\u0097ó\u00810EÝ1ûQ`Âq$D\u0081tlÐ\u009d\"\\<P:*Â0a¿Ä\u00923P\u0015\u00ad\u00adî_õì\u0007:«ÄS\u001b þÏ\u0090ÐìóO¦\u0093H¨é\u0099°4\u0096\u008c±¯\u0019\u001fq\u009a\u009bæ\u000fFû(ÕÕ¨Ì²`ç'\u007f3\u009eP\u009cAJ£\u0087\u0088È\u009c\u009a´NkðUÉ\u0085v\u000f}QQu÷A~à^ú8ßB¬\u008eb\u0086¶æºMl4Ø\u0086i:\"\u0090Ø2|ºc@½P¼\u0010¦=üÒÈÏâ§:9\u009fvÞ¥ö¦ /åS{\u0015¤Ø\u0081\u0089u-";
      int var19 = ":À\u0085Å·\u0014\u00ad¼Ù\u0000'D$EE8\u009da<\u0091»\u0089â\u0012ã\u0000l²\u0085t4\u0001×¿\u0017 ·\u0096\u008cÏr¾\u0018|\u009ajÍ§Y\u008cs\u0097 {w\u0091(\u0002^\u0099\u001eÕ\u0018ø;ßÛ\u0013`\u0002\u0015¢o~²LÕ¨a\u0000ª¶+\u0019\u00863wÉ\u0099\u0086í}\u0012þ\u001c\u0088w8\u001c\u0007·a\b?]\u0012E\u0096Ú²\n}\\\u009bg\u0081\u0081ÔÊs3Ïg\\uÁÑÍÎ;\u001dÃ$û!Ý2â@ÿJ0\u0094Û^ù\u0085\u0016\\j\u009f+ÃXX\u0092Â\u000bÃ¢\u0010®¾r)\u0014\u0017WåPuüÒ\u001bÅ\u0007\u0080µv.ÓF)` \u0014\u0099\u0089ÇÃ\u0093ÝÎ!¡\u0000¸Õ\u000b \u000e0÷$jwó\u0097&\u0003C\u008aÓ\u0080~\u0091\u0095\u0097ó\u00810EÝ1ûQ`Âq$D\u0081tlÐ\u009d\"\\<P:*Â0a¿Ä\u00923P\u0015\u00ad\u00adî_õì\u0007:«ÄS\u001b þÏ\u0090ÐìóO¦\u0093H¨é\u0099°4\u0096\u008c±¯\u0019\u001fq\u009a\u009bæ\u000fFû(ÕÕ¨Ì²`ç'\u007f3\u009eP\u009cAJ£\u0087\u0088È\u009c\u009a´NkðUÉ\u0085v\u000f}QQu÷A~à^ú8ßB¬\u008eb\u0086¶æºMl4Ø\u0086i:\"\u0090Ø2|ºc@½P¼\u0010¦=üÒÈÏâ§:9\u009fvÞ¥ö¦ /åS{\u0015¤Ø\u0081\u0089u-"
         .length();
      char var16 = '8';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[9];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\t{@\u001aÈ@0IT ÛÅ¸'@úS\u009e×Lç}\u0015T";
                     int var5 = "\t{@\u001aÈ@0IT ÛÅ¸'@úS\u009e×Lç}\u0015T".length();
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "½áÍa(EZUËR2\u0095\u0012ý\\«\u0087µ(ä|%\u008b\u0018üùA[\u0094\u0013î(Ï£2 \u009f\u008f¹¢CòA\u009a\r\u0088Ü\u0085¨fçf¡o;MèA¢<\u0091\u009ci/ §\u008fY\u0084«R\u0006Mt¤Ï£·\u008f8Ú\u0010ûã´\u0012¢)\u0096V¾Í<\u0090<i×";
                  var19 = "½áÍa(EZUËR2\u0095\u0012ý\\«\u0087µ(ä|%\u008b\u0018üùA[\u0094\u0013î(Ï£2 \u009f\u008f¹¢CòA\u009a\r\u0088Ü\u0085¨fçf¡o;MèA¢<\u0091\u009ci/ §\u008fY\u0084«R\u0006Mt¤Ï£·\u008f8Ú\u0010ûã´\u0012¢)\u0096V¾Í<\u0090<i×"
                     .length();
                  var16 = '@';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21491;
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
            throw new RuntimeException("me/rerere/matrix/_/2w", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2w" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1474;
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
            throw new RuntimeException("me/rerere/matrix/_/2w", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/2w" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
