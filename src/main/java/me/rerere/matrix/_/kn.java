package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

public final class kn implements PluginMessageListener {
   private static final long a = aq.a(1216348535719132862L, 793293350332684723L, MethodHandles.lookup().lookupClass()).a(243349174296711L);
   private static final String b;

   public void onPluginMessageReceived(@NotNull String param1, @NotNull Player param2, @NotNull byte[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/kn.a J
      // 003: ldc2_w 86366641188357
      // 006: lxor
      // 007: lstore 4
      // 009: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00c: istore 6
      // 00e: aload 1
      // 00f: getstatic me/rerere/matrix/_/kn.b Ljava/lang/String;
      // 012: bipush 1
      // 013: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.equals (Ljava/lang/String;Ljava/lang/String;Z)Z
      // 016: iload 6
      // 018: ifne 029
      // 01b: ifne 026
      // 01e: goto 025
      // 021: invokestatic me/rerere/matrix/_/kn.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 024: athrow
      // 025: return
      // 026: getstatic me/rerere/matrix/_/hi.fd_6Y_1390 Z
      // 029: iload 6
      // 02b: ifne 03f
      // 02e: ifne 039
      // 031: goto 038
      // 034: invokestatic me/rerere/matrix/_/kn.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 037: athrow
      // 038: return
      // 039: nop
      // 03a: getstatic me/rerere/matrix/thirdparty/kotlin/Result.Companion Lme/rerere/matrix/thirdparty/kotlin/Result$Companion;
      // 03d: pop
      // 03e: bipush 0
      // 03f: istore 7
      // 041: new java/io/DataInputStream
      // 044: dup
      // 045: new java/io/ByteArrayInputStream
      // 048: dup
      // 049: aload 3
      // 04a: invokespecial java/io/ByteArrayInputStream.<init> ([B)V
      // 04d: checkcast java/io/InputStream
      // 050: invokespecial java/io/DataInputStream.<init> (Ljava/io/InputStream;)V
      // 053: checkcast java/io/Closeable
      // 056: astore 8
      // 058: aconst_null
      // 059: astore 9
      // 05b: nop
      // 05c: aload 8
      // 05e: checkcast java/io/DataInputStream
      // 061: astore 10
      // 063: bipush 0
      // 064: istore 11
      // 066: aload 10
      // 068: invokevirtual java/io/DataInputStream.readUTF ()Ljava/lang/String;
      // 06b: astore 12
      // 06d: iload 6
      // 06f: ifne 08a
      // 072: aload 12
      // 074: invokestatic org/bukkit/Bukkit.getPlayerExact (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 077: dup
      // 078: ifnonnull 08d
      // 07b: goto 082
      // 07e: invokestatic me/rerere/matrix/_/kn.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 081: athrow
      // 082: pop
      // 083: goto 08a
      // 086: invokestatic me/rerere/matrix/_/kn.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 089: athrow
      // 08a: goto 0c1
      // 08d: astore 13
      // 08f: iload 6
      // 091: ifne 0bc
      // 094: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 097: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 09a: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 09d: aload 13
      // 09f: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 0a4: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 0a7: dup
      // 0a8: ifnull 0bf
      // 0ab: goto 0b2
      // 0ae: invokestatic me/rerere/matrix/_/kn.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b1: athrow
      // 0b2: invokevirtual me/rerere/matrix/_/mk.m_t_R1 ()V
      // 0b5: goto 0bc
      // 0b8: invokestatic me/rerere/matrix/_/kn.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bb: athrow
      // 0bc: goto 0c0
      // 0bf: pop
      // 0c0: nop
      // 0c1: getstatic me/rerere/matrix/thirdparty/kotlin/Unit.INSTANCE Lme/rerere/matrix/thirdparty/kotlin/Unit;
      // 0c4: astore 10
      // 0c6: aload 8
      // 0c8: aload 9
      // 0ca: invokestatic me/rerere/matrix/thirdparty/kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 0cd: goto 0e5
      // 0d0: astore 11
      // 0d2: aload 11
      // 0d4: astore 9
      // 0d6: aload 11
      // 0d8: athrow
      // 0d9: astore 11
      // 0db: aload 8
      // 0dd: aload 9
      // 0df: invokestatic me/rerere/matrix/thirdparty/kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 0e2: aload 11
      // 0e4: athrow
      // 0e5: nop
      // 0e6: getstatic me/rerere/matrix/thirdparty/kotlin/Unit.INSTANCE Lme/rerere/matrix/thirdparty/kotlin/Unit;
      // 0e9: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0ec: astore 7
      // 0ee: goto 101
      // 0f1: astore 8
      // 0f3: getstatic me/rerere/matrix/thirdparty/kotlin/Result.Companion Lme/rerere/matrix/thirdparty/kotlin/Result$Companion;
      // 0f6: pop
      // 0f7: aload 8
      // 0f9: invokestatic me/rerere/matrix/thirdparty/kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 0fc: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0ff: astore 7
      // 101: aload 7
      // 103: astore 7
      // 105: aload 7
      // 107: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
      // 10a: dup
      // 10b: ifnull 120
      // 10e: astore 8
      // 110: aload 8
      // 112: astore 9
      // 114: bipush 0
      // 115: istore 10
      // 117: aload 9
      // 119: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 11c: nop
      // 11d: goto 121
      // 120: pop
      // 121: return
      // try (68 -> 80): 81 java/lang/Throwable
      // try (66 -> 76): 77 java/lang/Throwable
      // try (53 -> 61): 62 java/lang/Throwable
      // try (51 -> 57): 58 java/lang/Throwable
      // try (18 -> 21): 22 java/lang/Throwable
      // try (6 -> 13): 14 java/lang/Throwable
      // try (42 -> 88): 92 java/lang/Throwable
      // try (42 -> 88): 97 null
      // try (92 -> 97): 97 null
      // try (97 -> 98): 97 null
      // try (25 -> 107): 108 java/lang/Throwable
   }

   static {
      long var0 = a ^ 41220764089940L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u0013;!K·ð/ñöÂ\u008eu\u0010ÉÂR".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static Throwable a(Throwable var0) {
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
}
