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
import me.rerere.matrix._.mk;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public final class C_0r_55 {
   @NotNull
   private final Vector fd_1_137;
   private final float fd_9_138;
   @NotNull
   private final Location fd_2_139;
   @NotNull
   private final Location fd_4_140;
   @NotNull
   private final Vector fd_0_141;
   @NotNull
   private final mk fd_6_142;
   private static String fd_5_143;
   private static final long a = aq.a(-3127007783959374747L, -5540722754833160479L, MethodHandles.lookup().lookupClass()).a(272234427456714L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public final float m_6_R0(Object[] var1) {
      return this.fd_9_138;
   }

   @NotNull
   public final mk m_2_R0(Object[] var1) {
      return this.fd_6_142;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 28705147312681L;
      int var3 = this.fd_6_142.hashCode();
      var3 = var3 * b(18228, 2424909337310262201L ^ var1) + this.fd_1_137.hashCode();
      var3 = var3 * b(17516, 4605154335426441445L ^ var1) + this.fd_0_141.hashCode();
      var3 = var3 * b(17516, 4605154335426441445L ^ var1) + this.fd_2_139.hashCode();
      var3 = var3 * b(17516, 4605154335426441445L ^ var1) + this.fd_4_140.hashCode();
      return var3 * b(17516, 4605154335426441445L ^ var1) + Float.hashCode(this.fd_9_138);
   }

   @NotNull
   public final mk m_6_R1(Object[] var1) {
      return this.fd_6_142;
   }

   public C_0r_55(@NotNull mk var1, @NotNull Vector var2, @NotNull Vector var3, @NotNull Location var4, @NotNull Location var5, float var6) {
      this.fd_6_142 = var1;
      this.fd_1_137 = var2;
      this.fd_0_141 = var3;
      this.fd_2_139 = var4;
      this.fd_4_140 = var5;
      this.fd_9_138 = var6;
   }

   @NotNull
   public final Vector m_2_R1(Object[] var1) {
      return this.fd_0_141;
   }

   @NotNull
   public final Location m_2_R2(Object[] var1) {
      return this.fd_4_140;
   }

   @NotNull
   public final Location m_4_R0(Object[] var1) {
      return this.fd_2_139;
   }

   @NotNull
   public final C_0r_55 m_6_496(@NotNull mk var1, @NotNull Vector var2, @NotNull Vector var3, @NotNull Location var4, @NotNull Location var5, float var6) {
      return new C_0r_55(var1, var2, var3, var4, var5, var6);
   }

   public final float m_2_R3(Object[] var1) {
      return this.fd_9_138;
   }

   @NotNull
   public final Location m_0_R0(Object[] var1) {
      return this.fd_2_139;
   }

   @NotNull
   public final Location m_6_R3(Object[] var1) {
      return this.fd_4_140;
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 7407136240517L;
      long var3 = var1 ^ 41376040671467L;
      mk var10000 = this.fd_6_142;
      Object[] var10008 = new Object[]{null, null, this.fd_1_137, this.fd_0_141, this.fd_2_139, this.fd_4_140, this.fd_9_138};
      var10008[1] = var3;
      var10008[0] = var10000;
      return m_6_R5(var10008);
   }

   @NotNull
   public final Vector m_6_R4(Object[] var1) {
      return this.fd_0_141;
   }

   @NotNull
   public final Vector m_4_R1(Object[] var1) {
      return this.fd_1_137;
   }

   @NotNull
   public final Vector m_0_R1(Object[] var1) {
      return this.fd_1_137;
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
      // 000: getstatic me/rerere/matrix/C__/C_0r_55.a J
      // 003: ldc2_w 111943825454333
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00b: istore 4
      // 00d: aload 0
      // 00e: iload 4
      // 010: ifne 025
      // 013: aload 1
      // 014: if_acmpne 024
      // 017: goto 01e
      // 01a: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 023: athrow
      // 024: aload 1
      // 025: iload 4
      // 027: ifne 03e
      // 02a: instanceof me/rerere/matrix/C__/C_0r_55
      // 02d: ifne 03d
      // 030: goto 037
      // 033: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 036: athrow
      // 037: bipush 0
      // 038: ireturn
      // 039: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast me/rerere/matrix/C__/C_0r_55
      // 041: astore 5
      // 043: aload 0
      // 044: getfield me/rerere/matrix/C__/C_0r_55.fd_6_142 Lme/rerere/matrix/_/mk;
      // 047: aload 5
      // 049: getfield me/rerere/matrix/C__/C_0r_55.fd_6_142 Lme/rerere/matrix/_/mk;
      // 04c: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 04f: iload 4
      // 051: ifne 070
      // 054: ifne 064
      // 057: goto 05e
      // 05a: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05d: athrow
      // 05e: bipush 0
      // 05f: ireturn
      // 060: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 063: athrow
      // 064: aload 0
      // 065: getfield me/rerere/matrix/C__/C_0r_55.fd_1_137 Lorg/bukkit/util/Vector;
      // 068: aload 5
      // 06a: getfield me/rerere/matrix/C__/C_0r_55.fd_1_137 Lorg/bukkit/util/Vector;
      // 06d: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 070: iload 4
      // 072: ifne 091
      // 075: ifne 085
      // 078: goto 07f
      // 07b: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 07e: athrow
      // 07f: bipush 0
      // 080: ireturn
      // 081: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 084: athrow
      // 085: aload 0
      // 086: getfield me/rerere/matrix/C__/C_0r_55.fd_0_141 Lorg/bukkit/util/Vector;
      // 089: aload 5
      // 08b: getfield me/rerere/matrix/C__/C_0r_55.fd_0_141 Lorg/bukkit/util/Vector;
      // 08e: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 091: iload 4
      // 093: ifne 0b2
      // 096: ifne 0a6
      // 099: goto 0a0
      // 09c: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 09f: athrow
      // 0a0: bipush 0
      // 0a1: ireturn
      // 0a2: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: getfield me/rerere/matrix/C__/C_0r_55.fd_2_139 Lorg/bukkit/Location;
      // 0aa: aload 5
      // 0ac: getfield me/rerere/matrix/C__/C_0r_55.fd_2_139 Lorg/bukkit/Location;
      // 0af: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0b2: iload 4
      // 0b4: ifne 0d3
      // 0b7: ifne 0c7
      // 0ba: goto 0c1
      // 0bd: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c0: athrow
      // 0c1: bipush 0
      // 0c2: ireturn
      // 0c3: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0c6: athrow
      // 0c7: aload 0
      // 0c8: getfield me/rerere/matrix/C__/C_0r_55.fd_4_140 Lorg/bukkit/Location;
      // 0cb: aload 5
      // 0cd: getfield me/rerere/matrix/C__/C_0r_55.fd_4_140 Lorg/bukkit/Location;
      // 0d0: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0d3: iload 4
      // 0d5: ifne 0f4
      // 0d8: ifne 0e8
      // 0db: goto 0e2
      // 0de: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e1: athrow
      // 0e2: bipush 0
      // 0e3: ireturn
      // 0e4: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: getfield me/rerere/matrix/C__/C_0r_55.fd_9_138 F
      // 0ec: aload 5
      // 0ee: getfield me/rerere/matrix/C__/C_0r_55.fd_9_138 F
      // 0f1: invokestatic java/lang/Float.compare (FF)I
      // 0f4: iload 4
      // 0f6: ifne 10a
      // 0f9: ifeq 109
      // 0fc: goto 103
      // 0ff: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 102: athrow
      // 103: bipush 0
      // 104: ireturn
      // 105: invokestatic me/rerere/matrix/C__/C_0r_55.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 108: athrow
      // 109: bipush 1
      // 10a: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (21 -> 28): 28 me/rerere/matrix/_/ls
      // try (33 -> 41): 42 me/rerere/matrix/_/ls
      // try (40 -> 46): 46 me/rerere/matrix/_/ls
      // try (53 -> 56): 57 me/rerere/matrix/_/ls
      // try (55 -> 61): 61 me/rerere/matrix/_/ls
      // try (68 -> 71): 72 me/rerere/matrix/_/ls
      // try (70 -> 76): 76 me/rerere/matrix/_/ls
      // try (83 -> 86): 87 me/rerere/matrix/_/ls
      // try (85 -> 91): 91 me/rerere/matrix/_/ls
      // try (98 -> 101): 102 me/rerere/matrix/_/ls
      // try (100 -> 106): 106 me/rerere/matrix/_/ls
      // try (113 -> 116): 117 me/rerere/matrix/_/ls
      // try (115 -> 121): 121 me/rerere/matrix/_/ls
   }

   public static void m_6_499(String var0) {
      fd_5_143 = var0;
   }

   public static String m_6_500() {
      return fd_5_143;
   }

   static {
      m_6_499(null);
      long var11 = a ^ 68451071868230L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[6];
      int var18 = 0;
      String var17 = "uIáº,\u0007E\u0096\u0017«¿5À\u0097\u0095q\u0010ï\u0087}Ý\u0091\u0013\u008bZ\u008cß¶À%+\\ã8k\u00803Þ½æ5\u0098Ø$CDø=U\"ÆÚS\u0090ÕÄÍª>0:µpu×j\u0091\u009cÆ¬ó¼\u000f'ãè¦Uz\u0088çø¤}\u0097ÖÐU\nû 4\f\u0011·.i\u001f¦´Võbc\"\u0085ôé|G´\nQ\u001fÁù\u0083±ó@\u0001W\u001d";
      int var19 = "uIáº,\u0007E\u0096\u0017«¿5À\u0097\u0095q\u0010ï\u0087}Ý\u0091\u0013\u008bZ\u008cß¶À%+\\ã8k\u00803Þ½æ5\u0098Ø$CDø=U\"ÆÚS\u0090ÕÄÍª>0:µpu×j\u0091\u009cÆ¬ó¼\u000f'ãè¦Uz\u0088çø¤}\u0097ÖÐU\nû 4\f\u0011·.i\u001f¦´Võbc\"\u0085ôé|G´\nQ\u001fÁù\u0083±ó@\u0001W\u001d"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[6];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "¡ú8Ú\u0012\u0098:\u0000Û}³Â\u0099ù\u0000:»\u0087~\u001c\nÍáï";
                     int var5 = "¡ú8Ú\u0012\u0098:\u0000Û}³Â\u0099ù\u0000:»\u0087~\u001c\nÍáï".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "$ÑD\rsá\u001diUHa\u0007;µõ¥";
                                 var5 = "$ÑD\rsá\u001diUHa\u0007;µõ¥".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "9\u0082XÞWôÒê#Èm¶ÓMÃ\b\u0018ö\u009fú/3øu\u00ad!Q7Bþ&²í)\u00908\b&\u009e\u0089-";
                  var19 = "9\u0082XÞWôÒê#Èm¶ÓMÃ\b\u0018ö\u009fú/3øu\u00ad!Q7Bþ&²í)\u00908\b&\u009e\u0089-".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25499;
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
            throw new RuntimeException("me/rerere/matrix/_/0r", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0r" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16317;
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
            throw new RuntimeException("me/rerere/matrix/_/0r", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/0r" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
