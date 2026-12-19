package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.kotlin.text.StringsKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.objectweb.asm.ClassReader;
import me.rerere.matrix.thirdparty.org.objectweb.asm.MethodVisitor;

public final class C_2X_147 {
   private static boolean fd_6_489;
   private static final long a = aq.a(-5542455075847904520L, 284323979468143097L, MethodHandles.lookup().lookupClass()).a(203240703682721L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public static final Field m_6_1305(@NotNull Field var0, long var1, @NotNull Function1 var3) {
      var1 = a ^ var1;
      long var4 = var1 ^ 25795138408192L;
      long var6 = var1 ^ 60782568257167L;
      C_2L_135 var9 = new C_2L_135();
      var3.invoke(var9);
      C_2L_135 var8 = var9;

      try {
         if (!var8.m_6_1204(var0, var6)) {
            throw new IllegalArgumentException(m_6_R0(new Object[]{var4, var0}));
         } else {
            return var0;
         }
      } catch (IllegalArgumentException var10) {
         throw a(var10);
      }
   }

   @NotNull
   public static final C_2L_135 m_6_R0(@NotNull Function1 var0) {
      C_2L_135 var1 = new C_2L_135();
      var0.invoke(var1);
      return var1;
   }

   @NotNull
   public static final C_2f_156 m_6_R1(@NotNull Function1 var0) {
      C_2f_156 var1 = new C_2f_156();
      var0.invoke(var1);
      return var1;
   }

   @NotNull
   public static final Class m_6_R0(@NotNull Class var0, @NotNull Function1 var1, long var2) {
      var2 = a ^ var2;
      long var4 = var2 ^ 88508032426226L;
      long var6 = var2 ^ 26472219087226L;
      C_2O_138 var9 = new C_2O_138();
      var1.invoke(var9);
      C_2O_138 var8 = var9;

      try {
         if (!var8.m_6_1219(var0, var4)) {
            throw new IllegalArgumentException(m_4_1325(new Object[]{var0, var6}));
         } else {
            return var0;
         }
      } catch (IllegalArgumentException var10) {
         throw a(var10);
      }
   }

   @NotNull
   public static final Set m_6_R1(@NotNull Class param0, @NotNull Function1 param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_2X_147.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: lload 2
      // 07: dup2
      // 08: ldc2_w 45776626477211
      // 0b: lxor
      // 0c: lstore 4
      // 0e: pop2
      // 0f: new me/rerere/matrix/C__/C_2L_135
      // 12: dup
      // 13: invokespecial me/rerere/matrix/C__/C_2L_135.<init> ()V
      // 16: astore 8
      // 18: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1b: aload 1
      // 1c: aload 8
      // 1e: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 23: pop
      // 24: aload 8
      // 26: astore 7
      // 28: aload 0
      // 29: invokevirtual java/lang/Class.getDeclaredFields ()[Ljava/lang/reflect/Field;
      // 2c: astore 8
      // 2e: bipush 0
      // 2f: istore 9
      // 31: aload 8
      // 33: astore 10
      // 35: new java/util/ArrayList
      // 38: dup
      // 39: invokespecial java/util/ArrayList.<init> ()V
      // 3c: checkcast java/util/Collection
      // 3f: astore 11
      // 41: istore 6
      // 43: bipush 0
      // 44: istore 12
      // 46: bipush 0
      // 47: istore 13
      // 49: aload 10
      // 4b: arraylength
      // 4c: istore 14
      // 4e: iload 13
      // 50: iload 14
      // 52: if_icmpge 9a
      // 55: aload 10
      // 57: iload 13
      // 59: aaload
      // 5a: astore 15
      // 5c: aload 15
      // 5e: astore 16
      // 60: bipush 0
      // 61: istore 17
      // 63: iload 6
      // 65: lload 2
      // 66: lconst_0
      // 67: lcmp
      // 68: ifle 97
      // 6b: ifeq 95
      // 6e: aload 7
      // 70: aload 16
      // 72: lload 4
      // 74: invokevirtual me/rerere/matrix/C__/C_2L_135.m_6_1204 (Ljava/lang/reflect/Field;J)Z
      // 77: ifeq 92
      // 7a: goto 81
      // 7d: invokestatic me/rerere/matrix/C__/C_2X_147.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 80: athrow
      // 81: aload 11
      // 83: aload 15
      // 85: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 8a: pop
      // 8b: goto 92
      // 8e: invokestatic me/rerere/matrix/C__/C_2X_147.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 91: athrow
      // 92: iinc 13 1
      // 95: iload 6
      // 97: ifne 4e
      // 9a: aload 11
      // 9c: checkcast java/util/List
      // 9f: nop
      // a0: checkcast java/lang/Iterable
      // a3: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
      // a6: areturn
      // try (52 -> 63): 64 java/lang/IllegalArgumentException
      // try (58 -> 70): 71 java/lang/IllegalArgumentException
   }

   @NotNull
   public static final Set m_2_1317(@NotNull Class param0, @NotNull Function1 param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_2X_147.a J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: lload 2
      // 07: dup2
      // 08: ldc2_w 103041758545255
      // 0b: lxor
      // 0c: lstore 4
      // 0e: pop2
      // 0f: new me/rerere/matrix/C__/C_2f_156
      // 12: dup
      // 13: invokespecial me/rerere/matrix/C__/C_2f_156.<init> ()V
      // 16: astore 8
      // 18: aload 1
      // 19: aload 8
      // 1b: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 20: pop
      // 21: aload 8
      // 23: astore 7
      // 25: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 28: aload 0
      // 29: invokevirtual java/lang/Class.getDeclaredMethods ()[Ljava/lang/reflect/Method;
      // 2c: astore 8
      // 2e: bipush 0
      // 2f: istore 9
      // 31: aload 8
      // 33: astore 10
      // 35: new java/util/ArrayList
      // 38: dup
      // 39: invokespecial java/util/ArrayList.<init> ()V
      // 3c: checkcast java/util/Collection
      // 3f: astore 11
      // 41: istore 6
      // 43: bipush 0
      // 44: istore 12
      // 46: bipush 0
      // 47: istore 13
      // 49: aload 10
      // 4b: arraylength
      // 4c: istore 14
      // 4e: iload 13
      // 50: iload 14
      // 52: if_icmpge 9a
      // 55: aload 10
      // 57: iload 13
      // 59: aaload
      // 5a: astore 15
      // 5c: aload 15
      // 5e: astore 16
      // 60: bipush 0
      // 61: istore 17
      // 63: iload 6
      // 65: lload 2
      // 66: lconst_0
      // 67: lcmp
      // 68: iflt 97
      // 6b: ifne 95
      // 6e: aload 7
      // 70: lload 4
      // 72: aload 16
      // 74: invokevirtual me/rerere/matrix/C__/C_2f_156.m_6_1423 (JLjava/lang/reflect/Method;)Z
      // 77: ifeq 92
      // 7a: goto 81
      // 7d: invokestatic me/rerere/matrix/C__/C_2X_147.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 80: athrow
      // 81: aload 11
      // 83: aload 15
      // 85: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 8a: pop
      // 8b: goto 92
      // 8e: invokestatic me/rerere/matrix/C__/C_2X_147.a (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
      // 91: athrow
      // 92: iinc 13 1
      // 95: iload 6
      // 97: ifeq 4e
      // 9a: aload 11
      // 9c: checkcast java/util/List
      // 9f: nop
      // a0: checkcast java/lang/Iterable
      // a3: invokestatic me/rerere/matrix/thirdparty/kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
      // a6: areturn
      // try (52 -> 63): 64 java/lang/IllegalArgumentException
      // try (58 -> 70): 71 java/lang/IllegalArgumentException
   }

   public static final void m_6_R1(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 52385793666737L;
      long var5 = var1 ^ 126787790900203L;
      long var7 = var1 ^ 84588496983103L;
      Method var9 = (Method)CollectionsKt.first(
         m_2_1317(
            m_6_R0(C_0d_41.class, var0x -> {
               var0x.m_2_1221(var0xx -> {
                  long var1x = a ^ 27185783683087L;
                  return StringsKt.endsWith$default(var0xx, a(7594, 1156434581534476443L ^ var1x), false, 2, null);
               });
               var0x.m_6_R1(new Object[]{1});
               return Unit.INSTANCE;
            }, var3),
            var0x -> {
               var0x.m_2_1420(var0xx -> {
                  long var1xx = a ^ 53796890886817L;
                  return StringsKt.startsWith$default(var0xx, a(3077, 1952178934579192731L ^ var1xx), false, 2, null);
               });
               var0x.m_2_1421(new Object[]{2});
               var0x.m_6_1417(var0xx -> {
                  Class[] var1xx = new Class[]{String.class};
                  var0xx.m_6_1215(var1xx);
                  return Unit.INSTANCE;
               });
               var0x.m_0_1422(
                  var0xx -> {
                     long var1xx = a ^ 127862522919138L;
                     int[] var3x = new int[]{
                        b(17053, 3299336830958947508L ^ var1xx),
                        b(12511, 1865267617994686199L ^ var1xx),
                        b(23250, 458530025131201784L ^ var1xx),
                        b(8564, 8592308464285527903L ^ var1xx)
                     };
                     var0xx.m_0_1238(var3x);
                     return Unit.INSTANCE;
                  }
               );
               Function1[] var1x = new Function1[]{var0xx -> {
                  var0xx.m_6_R1(new Object[]{4});
                  return Unit.INSTANCE;
               }, var0xx -> {
                  var0xx.m_6_R1(new Object[]{2});
                  return Unit.INSTANCE;
               }};
               var0x.m_6_1418(var1x);
               return Unit.INSTANCE;
            },
            var7
         )
      );
      System.out.println(var9);
      m_6_1324(var5, var9, new C_6F_259());
   }

   @NotNull
   public static final C_2O_138 m_6_R2(@NotNull Function1 var0) {
      C_2O_138 var1 = new C_2O_138();
      var0.invoke(var1);
      return var1;
   }

   @NotNull
   public static final Method m_6_1323(long var0, byte var2, @NotNull Method var3, @NotNull Function1 var4) {
      long var5 = (var0 << 8 | (long)var2 << 56 >>> 56) ^ a;
      long var7 = var5 ^ 6362637092175L;
      long var9 = var5 ^ 37049984511474L;
      C_2f_156 var12 = new C_2f_156();
      var4.invoke(var12);
      C_2f_156 var11 = var12;

      try {
         if (!var11.m_6_1423(var9, var3)) {
            throw new IllegalArgumentException(m_0_1313(new Object[]{var7, var3}));
         } else {
            return var3;
         }
      } catch (IllegalArgumentException var13) {
         throw a(var13);
      }
   }

   public static final void m_6_1324(long var0, @NotNull Method var2, @NotNull MethodVisitor var3) {
      var0 = a ^ var0;
      long var4 = var0 ^ 68046792762287L;
      ClassLoader var6 = var2.getDeclaringClass().getClassLoader();
      ClassReader var7 = new ClassReader(
         var6.getResourceAsStream(m_2_1320(new Object[]{var4, StringsKt.replace$default(var2.getDeclaringClass().getName(), ".", "/", false, 4, null)}))
      );
      var7.accept(new C_1X_91(var2, var3), 0);
   }

   public static void m_6_1326(boolean var0) {
      fd_6_489 = var0;
   }

   public static boolean m_2_1327() {
      return fd_6_489;
   }

   public static boolean m_6_1328() {
      boolean var0 = m_2_1327();

      try {
         return !var0;
      } catch (IllegalArgumentException var1) {
         throw a(var1);
      }
   }

   static {
      long var11 = a ^ 3210774329088L;
      m_6_1326(false);
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[8];
      int var18 = 0;
      String var17 = "i¡ô\u001b\u001cÆà_\f'\u0082\u001e=~\u00825\u0010¡INA/Ý¬Oºü_\u008a\u0011 ¹)\u0010w-\u0015\u0098yÌ\u0089´Â\u0081\u008b\u008aµHa\"\u0010[\u001f´\u001e\u0089\u0018£G\u009c¢\u0001©uÅ|N\u0010¦\u0011Ý\u009aÜ\u0092Ù\u009e¸8Ø°Þ=\"ê\u0010}Ï\u008eÁ\u0015åjìû³\u0007i¯/XÎ";
      int var19 = "i¡ô\u001b\u001cÆà_\f'\u0082\u001e=~\u00825\u0010¡INA/Ý¬Oºü_\u008a\u0011 ¹)\u0010w-\u0015\u0098yÌ\u0089´Â\u0081\u008b\u008aµHa\"\u0010[\u001f´\u001e\u0089\u0018£G\u009c¢\u0001©uÅ|N\u0010¦\u0011Ý\u009aÜ\u0092Ù\u009e¸8Ø°Þ=\"ê\u0010}Ï\u008eÁ\u0015åjìû³\u0007i¯/XÎ"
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
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "ó¯\u0010ðô\u0080¦~·Ð\u00907è\u00984È";
                     int var5 = "ó¯\u0010ðô\u0080¦~·Ð\u00907è\u00984È".length();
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
                                    f = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0015%\u0097*©\u009aNîCP\u0094©,Ì*¦";
                                 var5 = "\u0015%\u0097*©\u009aNîCP\u0094©,Ì*¦".length();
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

                  var17 = "\u0080\u0098bÉSe¡[¢\u0089\fy³'¥wZô\nrS\rXÕi\u0088â\u0014\u0017\u009a\u0088\u001eØ2\u0004\u0013C\u0092ô$\u0094\u0094\"%©§â@\u007fÎí\u001aµL\u0099¸ÔçÞ¤\u0002\u0002k\u0093@ÑC\bB\u0015\u0002m\u001fæ\u000e\u00929\u0013\u008f¨R°Ý0Ò\u001b\u0095Å\u009cº±Á\u0096þ§\u0092uµ\u0097dö\u009d\u008c}\u0019DÚÄÔ~\u0004£îÍ\u00980W\u0091X»_0\u0090:ßº\u0082,Î";
                  var19 = "\u0080\u0098bÉSe¡[¢\u0089\fy³'¥wZô\nrS\rXÕi\u0088â\u0014\u0017\u009a\u0088\u001eØ2\u0004\u0013C\u0092ô$\u0094\u0094\"%©§â@\u007fÎí\u001aµL\u0099¸ÔçÞ¤\u0002\u0002k\u0093@ÑC\bB\u0015\u0002m\u001fæ\u000e\u00929\u0013\u008f¨R°Ý0Ò\u001b\u0095Å\u009cº±Á\u0096þ§\u0092uµ\u0097dö\u009d\u008c}\u0019DÚÄÔ~\u0004£îÍ\u00980W\u0091X»_0\u0090:ßº\u0082,Î"
                     .length();
                  var16 = '@';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19202;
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
            throw new RuntimeException("me/rerere/matrix/_/2X", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2X" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20722;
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
            throw new RuntimeException("me/rerere/matrix/_/2X", var14);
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
         throw new RuntimeException("me/rerere/matrix/_/2X" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
