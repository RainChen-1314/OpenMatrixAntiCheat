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
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.fn;
import me.rerere.matrix._.hi;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.com.google.gson.Gson;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.okhttp3.MediaType;
import me.rerere.matrix.thirdparty.okhttp3.Request;
import me.rerere.matrix.thirdparty.okhttp3.RequestBody;
import me.rerere.matrix.thirdparty.okhttp3.Request.Builder;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public final class C_6K_264 {
   @NotNull
   public static final C_0a_38 fd_2_1016;
   @NotNull
   private final Lazy fd_6_1017 = LazyKt.lazy(() -> new Gson());
   private static Matrix[] fd_0_1018;
   private static final long a = aq.a(5965217417416591567L, -3522385304043326031L, MethodHandles.lookup().lookupClass()).a(25396942749710L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   static {
      Matrix[] var10000 = new Matrix[5];
      m_6_2127(var10000);
      long var11 = a ^ 44602520066274L;
      Cipher var13;
      Cipher var24 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "\u0015\u0097X4þÄíáò\u0092l\u001cÒÆ\u008fá2DØÀ=}ÕM69\u0086ß\u0098Ë\u000fN(*\u001bM9ÄíF\u0014\r¶\u008fsè.\u001d\t«RCTQ©!¨¥\u001f\u0090\u0003þ-êËW¤õ@\u0018b\"U\u0010ìt\u0084\u009dKçÅ3zM-¼Yw\u0018\u0019";
      int var19 = "\u0015\u0097X4þÄíáò\u0092l\u001cÒÆ\u008fá2DØÀ=}ÕM69\u0086ß\u0098Ë\u000fN(*\u001bM9ÄíF\u0014\r¶\u008fsè.\u001d\t«RCTQ©!¨¥\u001f\u0090\u0003þ-êËW¤õ@\u0018b\"U\u0010ìt\u0084\u009dKçÅ3zM-¼Yw\u0018\u0019"
         .length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var25 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var34 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var34;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var27.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "Í\u0097a¸¾=í\u008b\"ËqôÂ|R\u0082";
                     int var5 = "Í\u0097a¸¾=í\u008b\"ËqôÂ|R\u0082".length();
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
                        byte var39 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[2];
                     fd_2_1016 = new C_0a_38(null);
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var34;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "\u000bhÜi%mL\u0096õ\n9>\u0000\u0080\u000e\nøÀ\nFù\u0012i+yd\u008b%8D\u0019ÂPþÆ\u0093*°%\u008c\u0010#½Ý]\u008eÉë²\u0096 -\u0099\u001c\u0095²¸";
                  var19 = "\u000bhÜi%mL\u0096õ\n9>\u0000\u0080\u000e\nøÀ\nFù\u0012i+yd\u008b%8D\u0019ÂPþÆ\u0093*°%\u008c\u0010#½Ý]\u008eÉë²\u0096 -\u0099\u001c\u0095²¸"
                     .length();
                  var16 = '(';
                  var23 = -1;
            }

            var25 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   public final void m_6_2125(long param1, @NotNull Player param3, @NotNull String param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_6K_264.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 125365764201227
      // 00b: lxor
      // 00c: lstore 5
      // 00e: dup2
      // 00f: ldc2_w 75375563926930
      // 012: lxor
      // 013: lstore 7
      // 015: dup2
      // 016: ldc2_w 105684064512893
      // 019: lxor
      // 01a: lstore 9
      // 01c: dup2
      // 01d: ldc2_w 129887098651570
      // 020: lxor
      // 021: dup2
      // 022: bipush 8
      // 024: lushr
      // 025: lstore 11
      // 027: dup2
      // 028: bipush 56
      // 02a: lshl
      // 02b: bipush 56
      // 02d: lushr
      // 02e: l2i
      // 02f: istore 13
      // 031: pop2
      // 032: dup2
      // 033: ldc2_w 120322372255596
      // 036: lxor
      // 037: lstore 14
      // 039: pop2
      // 03a: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 03d: istore 16
      // 03f: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 042: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 045: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 048: aload 3
      // 049: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 04e: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 051: dup
      // 052: ifnull 05f
      // 055: invokevirtual me/rerere/matrix/_/mk.m_h_R13 ()Lme/rerere/matrix/_/uj;
      // 058: goto 061
      // 05b: invokestatic me/rerere/matrix/C__/C_6K_264.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05e: athrow
      // 05f: pop
      // 060: aconst_null
      // 061: astore 17
      // 063: iload 16
      // 065: ifne 155
      // 068: aload 17
      // 06a: dup
      // 06b: ifnull 14d
      // 06e: goto 075
      // 071: invokestatic me/rerere/matrix/C__/C_6K_264.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 074: athrow
      // 075: lload 14
      // 077: bipush 1
      // 078: anewarray 4
      // 07b: dup_x2
      // 07c: dup_x2
      // 07d: pop
      // 07e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 081: bipush 0
      // 082: swap
      // 083: aastore
      // 084: invokevirtual me/rerere/matrix/_/uj.m_6_R4 ([Ljava/lang/Object;)Ljava/util/Map;
      // 087: dup
      // 088: ifnull 14d
      // 08b: goto 092
      // 08e: invokestatic me/rerere/matrix/C__/C_6K_264.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 091: athrow
      // 092: astore 20
      // 094: bipush 0
      // 095: istore 21
      // 097: aload 20
      // 099: astore 22
      // 09b: new java/util/ArrayList
      // 09e: dup
      // 09f: aload 20
      // 0a1: invokeinterface java/util/Map.size ()I 1
      // 0a6: invokespecial java/util/ArrayList.<init> (I)V
      // 0a9: checkcast java/util/Collection
      // 0ac: astore 23
      // 0ae: bipush 0
      // 0af: istore 24
      // 0b1: aload 22
      // 0b3: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 0b8: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0bd: astore 25
      // 0bf: aload 25
      // 0c1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c6: ifeq 13c
      // 0c9: aload 25
      // 0cb: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d0: checkcast java/util/Map$Entry
      // 0d3: astore 26
      // 0d5: aload 23
      // 0d7: aload 26
      // 0d9: astore 27
      // 0db: lload 1
      // 0dc: lconst_0
      // 0dd: lcmp
      // 0de: ifle 144
      // 0e1: iload 16
      // 0e3: ifne 144
      // 0e6: astore 29
      // 0e8: bipush 0
      // 0e9: istore 28
      // 0eb: new me/rerere/matrix/_/ko
      // 0ee: dup
      // 0ef: aload 27
      // 0f1: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0f6: checkcast me/rerere/matrix/_/jv
      // 0f9: invokevirtual me/rerere/matrix/_/jv.name ()Ljava/lang/String;
      // 0fc: aload 27
      // 0fe: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 103: checkcast me/rerere/matrix/_/dk
      // 106: bipush 0
      // 107: anewarray 4
      // 10a: invokevirtual me/rerere/matrix/_/dk.m_6_R3 ([Ljava/lang/Object;)I
      // 10d: lload 9
      // 10f: dup2_x1
      // 110: pop2
      // 111: bipush 2
      // 112: anewarray 4
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a: bipush 1
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: invokestatic me/rerere/matrix/C__/C_6K_264.m_2_2122 ([Ljava/lang/Object;)Ljava/lang/String;
      // 129: bipush 1
      // 12a: invokespecial me/rerere/matrix/_/ko.<init> (Ljava/lang/String;Ljava/lang/String;Z)V
      // 12d: nop
      // 12e: aload 29
      // 130: swap
      // 131: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 136: pop
      // 137: iload 16
      // 139: ifeq 0bf
      // 13c: lload 1
      // 13d: lconst_0
      // 13e: lcmp
      // 13f: ifle 14e
      // 142: aload 23
      // 144: checkcast java/util/List
      // 147: nop
      // 148: iload 16
      // 14a: ifeq 158
      // 14d: pop
      // 14e: goto 155
      // 151: invokestatic me/rerere/matrix/C__/C_6K_264.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 154: athrow
      // 155: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
      // 158: astore 18
      // 15a: new me/rerere/matrix/_/fn
      // 15d: dup
      // 15e: aconst_null
      // 15f: new me/rerere/matrix/_/pi
      // 162: dup
      // 163: sipush 1568
      // 166: ldc2_w 9125218383461273900
      // 169: lload 1
      // 16a: lxor
      // 16b: invokedynamic t (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6K_264.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: sipush 25020
      // 173: ldc2_w 837974809746749107
      // 176: lload 1
      // 177: lxor
      // 178: invokedynamic t (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6K_264.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: lload 5
      // 17f: aload 4
      // 181: bipush 2
      // 182: anewarray 4
      // 185: dup_x1
      // 186: swap
      // 187: bipush 1
      // 188: swap
      // 189: aastore
      // 18a: dup_x2
      // 18b: dup_x2
      // 18c: pop
      // 18d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 190: bipush 0
      // 191: swap
      // 192: aastore
      // 193: invokestatic me/rerere/matrix/C__/C_6K_264.m_6_R0 ([Ljava/lang/Object;)Ljava/lang/String;
      // 196: sipush 25685
      // 199: ldc2_w 8950871914372021444
      // 19c: lload 1
      // 19d: lxor
      // 19e: invokedynamic v (IJ)I bsm=me/rerere/matrix/C__/C_6K_264.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: aconst_null
      // 1a4: new me/rerere/matrix/_/gd
      // 1a7: dup
      // 1a8: aload 3
      // 1a9: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 1ae: getstatic me/rerere/matrix/C__/C_6K_264.fd_2_1016 Lme/rerere/matrix/C__/C_0a_38;
      // 1b1: aload 3
      // 1b2: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 1b7: lload 7
      // 1b9: dup2_x1
      // 1ba: pop2
      // 1bb: invokevirtual me/rerere/matrix/C__/C_0a_38.m_2_388 (JLjava/util/UUID;)Ljava/lang/String;
      // 1be: invokespecial me/rerere/matrix/_/gd.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 1c1: aload 18
      // 1c3: sipush 24077
      // 1c6: ldc2_w 6702078086634669725
      // 1c9: lload 1
      // 1ca: lxor
      // 1cb: invokedynamic v (IJ)I bsm=me/rerere/matrix/C__/C_6K_264.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: aconst_null
      // 1d1: invokespecial me/rerere/matrix/_/pi.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lme/rerere/matrix/_/gd;Ljava/util/List;ILme/rerere/matrix/thirdparty/kotlin/jvm/internal/DefaultConstructorMarker;)V
      // 1d4: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
      // 1d7: bipush 1
      // 1d8: aconst_null
      // 1d9: invokespecial me/rerere/matrix/_/fn.<init> (Ljava/lang/String;Ljava/util/List;ILme/rerere/matrix/thirdparty/kotlin/jvm/internal/DefaultConstructorMarker;)V
      // 1dc: astore 19
      // 1de: aload 0
      // 1df: aload 19
      // 1e1: lload 11
      // 1e3: iload 13
      // 1e5: i2b
      // 1e6: invokevirtual me/rerere/matrix/C__/C_6K_264.m_6_2126 (Lme/rerere/matrix/_/fn;JB)V
      // 1e9: return
      // try (39 -> 49): 49 me/rerere/matrix/_/ls
      // try (54 -> 59): 60 me/rerere/matrix/_/ls
      // try (56 -> 75): 76 me/rerere/matrix/_/ls
      // try (160 -> 165): 166 me/rerere/matrix/_/ls
   }

   public final void m_6_2126(@NotNull fn var1, long var2, byte var4) {
      long var5 = (var2 << 8 | (long)var4 << 56 >>> 56) ^ a;

      try {
         if (!hi.fd_6q_1375) {
            return;
         }
      } catch (ls var8) {
         throw a(var8);
      }

      Request var7 = new Builder()
         .url(hi.fd_6O_1374)
         .post(RequestBody.Companion.create(this.m_6_R1(new Object[0]).toJson(var1), MediaType.Companion.get(a(32301, 1708667433621604102L ^ var5))))
         .build();
      Matrix.damage.h().m_h_R8().m_6_R1(new Object[0]).newCall(var7).enqueue(new C_6b_282());
   }

   public static void m_6_2127(Matrix[] var0) {
      fd_0_1018 = var0;
   }

   public static Matrix[] m_6_2128() {
      return fd_0_1018;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 993;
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
            throw new RuntimeException("me/rerere/matrix/_/6K", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6K" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3198;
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
            throw new RuntimeException("me/rerere/matrix/_/6K", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/6K" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
