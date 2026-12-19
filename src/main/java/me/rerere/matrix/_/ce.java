package me.rerere.matrix._;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class ce {
   @NotNull
   private final hh fd_6_1177;
   @NotNull
   private final al fd_0_1178;
   @NotNull
   private final hi fd_4_1179 = new hi();
   private static int[] fd_2_1180;
   private static final long a = aq.a(5017045531031949279L, 7107632527370505823L, MethodHandles.lookup().lookupClass()).a(203160501818036L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public ce() {
      this.fd_6_1177 = new hh();
      this.fd_0_1178 = new al();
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
      // 00: getstatic me/rerere/matrix/_/ce.a J
      // 03: ldc2_w 87240383666454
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
      // 1a: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d: athrow
      // 1e: bipush 1
      // 1f: ireturn
      // 20: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 23: athrow
      // 24: aload 1
      // 25: instanceof me/rerere/matrix/_/ce
      // 28: iload 4
      // 2a: ifeq 4b
      // 2d: ifne 3d
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3c: athrow
      // 3d: aload 0
      // 3e: getfield me/rerere/matrix/_/ce.fd_4_1179 Lme/rerere/matrix/_/hi;
      // 41: aload 1
      // 42: checkcast me/rerere/matrix/_/ce
      // 45: getfield me/rerere/matrix/_/ce.fd_4_1179 Lme/rerere/matrix/_/hi;
      // 48: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 4b: iload 4
      // 4d: ifeq 6e
      // 50: ifne 60
      // 53: goto 5a
      // 56: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 59: athrow
      // 5a: bipush 0
      // 5b: ireturn
      // 5c: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5f: athrow
      // 60: aload 0
      // 61: getfield me/rerere/matrix/_/ce.fd_6_1177 Lme/rerere/matrix/_/hh;
      // 64: aload 1
      // 65: checkcast me/rerere/matrix/_/ce
      // 68: getfield me/rerere/matrix/_/ce.fd_6_1177 Lme/rerere/matrix/_/hh;
      // 6b: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 6e: iload 4
      // 70: ifeq 91
      // 73: ifne 83
      // 76: goto 7d
      // 79: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7c: athrow
      // 7d: bipush 0
      // 7e: ireturn
      // 7f: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 82: athrow
      // 83: aload 0
      // 84: getfield me/rerere/matrix/_/ce.fd_0_1178 Lme/rerere/matrix/_/al;
      // 87: aload 1
      // 88: checkcast me/rerere/matrix/_/ce
      // 8b: getfield me/rerere/matrix/_/ce.fd_0_1178 Lme/rerere/matrix/_/al;
      // 8e: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 91: iload 4
      // 93: ifeq a7
      // 96: ifne a6
      // 99: goto a0
      // 9c: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 9f: athrow
      // a0: bipush 0
      // a1: ireturn
      // a2: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // a5: athrow
      // a6: bipush 1
      // a7: ireturn
      // try (6 -> 11): 12 me/rerere/matrix/_/ls
      // try (9 -> 16): 16 me/rerere/matrix/_/ls
      // try (19 -> 23): 24 me/rerere/matrix/_/ls
      // try (22 -> 28): 28 me/rerere/matrix/_/ls
      // try (36 -> 39): 40 me/rerere/matrix/_/ls
      // try (38 -> 44): 44 me/rerere/matrix/_/ls
      // try (52 -> 55): 56 me/rerere/matrix/_/ls
      // try (54 -> 60): 60 me/rerere/matrix/_/ls
      // try (68 -> 71): 72 me/rerere/matrix/_/ls
      // try (70 -> 76): 76 me/rerere/matrix/_/ls
   }

   public final void m_6_2551(@NotNull String var1, @NotNull Function0 var2, @NotNull Function1 var3) {
      FoliaSupport.INSTANCE.runTaskAsync(() -> {
         long var4 = a ^ 113128881936596L;
         long var6 = (var4 ^ 59004595218349L) >>> 8;
         int var8 = (int)((var4 ^ 59004595218349L) << 56 >>> 56);

         try {
            this.fd_4_1179._/* $VF was: 6 */(var6, var1, (byte)var8);
            this.fd_6_1177._/* $VF was: 6 */(var6, var1, (byte)var8);
            this.fd_0_1178._/* $VF was: 6 */(var6, var1, (byte)var8);
            FoliaSupport.INSTANCE.runAtGlobalScheduler(() -> {
               long var2xx = a ^ 40281690443082L;
               long var4x = var2xx ^ 122523471836478L;
               this.m_2_2553(new Object[]{var4x});
               var2.invoke();
               return Unit.INSTANCE;
            });
         } catch (Exception var10) {
            FoliaSupport.INSTANCE.runAtGlobalScheduler(() -> {
               var3.invoke(var10);
               return Unit.INSTANCE;
            });
         }

         return Unit.INSTANCE;
      });
   }

   @NotNull
   public final hh h() {
      return this.fd_6_1177;
   }

   @Override
   public int hashCode() {
      Object[] var1 = new Object[]{this.fd_4_1179, this.fd_6_1177, this.fd_0_1178};
      return Objects.hash(var1);
   }

   public final void m_2_2553(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic me/rerere/matrix/_/ce.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 92216010642884
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 66426221100490
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 92216010642884
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 115282182832159
      // 02c: lxor
      // 02d: lstore 10
      // 02f: dup2
      // 030: ldc2_w 92216010642884
      // 033: lxor
      // 034: lstore 12
      // 036: pop2
      // 037: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 03a: istore 14
      // 03c: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 03f: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 042: astore 15
      // 044: iload 14
      // 046: ifeq 0a3
      // 049: aload 15
      // 04b: invokevirtual me/rerere/matrix/Matrix.getDataFolder ()Ljava/io/File;
      // 04e: invokevirtual java/io/File.exists ()Z
      // 051: ifne 06b
      // 054: goto 05b
      // 057: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05a: athrow
      // 05b: aload 15
      // 05d: invokevirtual me/rerere/matrix/Matrix.getDataFolder ()Ljava/io/File;
      // 060: invokevirtual java/io/File.mkdirs ()Z
      // 063: pop
      // 064: goto 06b
      // 067: invokestatic me/rerere/matrix/_/ce.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06a: athrow
      // 06b: aload 0
      // 06c: getfield me/rerere/matrix/_/ce.fd_4_1179 Lme/rerere/matrix/_/hi;
      // 06f: lload 4
      // 071: bipush 1
      // 072: anewarray 4
      // 075: dup_x2
      // 076: dup_x2
      // 077: pop
      // 078: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07b: bipush 0
      // 07c: swap
      // 07d: aastore
      // 07e: invokevirtual me/rerere/matrix/_/hi.m_0_2831 ([Ljava/lang/Object;)V
      // 081: aload 0
      // 082: getfield me/rerere/matrix/_/ce.fd_0_1178 Lme/rerere/matrix/_/al;
      // 085: lload 8
      // 087: bipush 1
      // 088: anewarray 4
      // 08b: dup_x2
      // 08c: dup_x2
      // 08d: pop
      // 08e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 091: bipush 0
      // 092: swap
      // 093: aastore
      // 094: invokevirtual me/rerere/matrix/_/al.m_0_2480 ([Ljava/lang/Object;)V
      // 097: getstatic me/rerere/matrix/C__/C_6h_288.fd_0_1097 Lme/rerere/matrix/C__/C_6h_288;
      // 09a: aload 0
      // 09b: getfield me/rerere/matrix/_/ce.fd_0_1178 Lme/rerere/matrix/_/al;
      // 09e: lload 10
      // 0a0: invokevirtual me/rerere/matrix/C__/C_6h_288.m_6_2322 (Lme/rerere/matrix/_/al;J)V
      // 0a3: aload 0
      // 0a4: astore 16
      // 0a6: nop
      // 0a7: getstatic me/rerere/matrix/thirdparty/kotlin/Result.Companion Lme/rerere/matrix/thirdparty/kotlin/Result$Companion;
      // 0aa: pop
      // 0ab: aload 16
      // 0ad: checkcast me/rerere/matrix/_/ce
      // 0b0: astore 17
      // 0b2: bipush 0
      // 0b3: istore 18
      // 0b5: aload 17
      // 0b7: getfield me/rerere/matrix/_/ce.fd_6_1177 Lme/rerere/matrix/_/hh;
      // 0ba: lload 12
      // 0bc: bipush 1
      // 0bd: anewarray 4
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: invokevirtual me/rerere/matrix/_/hh.m_0_2826 ([Ljava/lang/Object;)V
      // 0cc: getstatic me/rerere/matrix/thirdparty/kotlin/Unit.INSTANCE Lme/rerere/matrix/thirdparty/kotlin/Unit;
      // 0cf: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0d2: astore 17
      // 0d4: goto 0e7
      // 0d7: astore 18
      // 0d9: getstatic me/rerere/matrix/thirdparty/kotlin/Result.Companion Lme/rerere/matrix/thirdparty/kotlin/Result$Companion;
      // 0dc: pop
      // 0dd: aload 18
      // 0df: invokestatic me/rerere/matrix/thirdparty/kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 0e2: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0e5: astore 17
      // 0e7: aload 17
      // 0e9: astore 16
      // 0eb: aload 16
      // 0ed: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
      // 0f0: dup
      // 0f1: ifnull 185
      // 0f4: astore 17
      // 0f6: aload 17
      // 0f8: astore 18
      // 0fa: bipush 0
      // 0fb: istore 19
      // 0fd: aload 18
      // 0ff: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 102: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 105: lload 6
      // 107: sipush 14255
      // 10a: ldc2_w 978879242367242974
      // 10d: lload 2
      // 10e: lxor
      // 10f: invokedynamic s (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/ce.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: invokevirtual me/rerere/matrix/_/vx.m_6_3680 (JLjava/lang/String;)V
      // 117: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 11a: lload 6
      // 11c: sipush 28117
      // 11f: ldc2_w 9136156178265557158
      // 122: lload 2
      // 123: lxor
      // 124: invokedynamic s (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/ce.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: invokevirtual me/rerere/matrix/_/vx.m_6_3680 (JLjava/lang/String;)V
      // 12c: aload 0
      // 12d: astore 20
      // 12f: nop
      // 130: getstatic me/rerere/matrix/thirdparty/kotlin/Result.Companion Lme/rerere/matrix/thirdparty/kotlin/Result$Companion;
      // 133: pop
      // 134: aload 20
      // 136: checkcast me/rerere/matrix/_/ce
      // 139: astore 21
      // 13b: bipush 0
      // 13c: istore 22
      // 13e: getstatic me/rerere/matrix/_/ce.e J
      // 141: invokestatic java/lang/Thread.sleep (J)V
      // 144: getstatic me/rerere/matrix/thirdparty/kotlin/Unit.INSTANCE Lme/rerere/matrix/thirdparty/kotlin/Unit;
      // 147: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 14a: astore 21
      // 14c: goto 15f
      // 14f: astore 22
      // 151: getstatic me/rerere/matrix/thirdparty/kotlin/Result.Companion Lme/rerere/matrix/thirdparty/kotlin/Result$Companion;
      // 154: pop
      // 155: aload 22
      // 157: invokestatic me/rerere/matrix/thirdparty/kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 15a: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 15d: astore 21
      // 15f: aload 21
      // 161: astore 20
      // 163: aload 20
      // 165: invokestatic me/rerere/matrix/thirdparty/kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
      // 168: dup
      // 169: ifnull 17d
      // 16c: astore 21
      // 16e: aload 21
      // 170: astore 22
      // 172: bipush 0
      // 173: istore 23
      // 175: aload 22
      // 177: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 17a: goto 17e
      // 17d: pop
      // 17e: invokestatic org/bukkit/Bukkit.shutdown ()V
      // 181: nop
      // 182: goto 186
      // 185: pop
      // 186: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 189: lload 6
      // 18b: sipush 28187
      // 18e: ldc2_w 8747691023605615465
      // 191: lload 2
      // 192: lxor
      // 193: invokedynamic s (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/ce.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: invokevirtual me/rerere/matrix/_/vx.m_6_3680 (JLjava/lang/String;)V
      // 19b: return
      // try (41 -> 52): 53 java/lang/Throwable
      // try (39 -> 45): 46 java/lang/Throwable
      // try (88 -> 112): 113 java/lang/Throwable
      // try (151 -> 164): 165 java/lang/Throwable
   }

   @NotNull
   public final hi m_6_R0(Object[] var1) {
      return this.fd_4_1179;
   }

   @NotNull
   public final al m_6_R1(Object[] var1) {
      return this.fd_0_1178;
   }

   public static void m_6_2557(int[] var0) {
      fd_2_1180 = var0;
   }

   public static int[] m_6_R1() {
      return fd_2_1180;
   }

   static {
      m_6_2557(null);
      long var5 = a ^ 97493457401998L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "gê;Êg0\u0089n\u001e\u0093 Ù\u00ad¨\n±ïmp\u0090J¹bm8\u00968þ\u009b>Ýkf\u009dûäVÇÔÌpG\u0083÷k,\u001fk\u008bî\u0010vn\u001djº³\u008díV8Ü\u000fßP\u000fÂÝ\u009azâªÆx1¶tÃ¹=Þ\u0099Ë[Js\n\u0013grû\u0083à(\u008e'y\u0098Ç1l\u001dÂ¯'\u0091\u001dIQ\u000b\u001a,KðU1A®\bZ!Ãï¹0ªW\u0089\\þ¨±\u0085Æ\u0005ñ0yM jWß\u0016é)§@V¬èä7\u0016÷¦j\u0097&í6á\u0002ºE\u0098.Nìx08i\u0098@\u009c\"\u0004.Å\u0011&\u0007iÏ\u0080¯\u009d\u009b\\Ó´¹\u0015ÈõËÈ@{öX`ëÒÚ$² Nx\u0081B\u009döíI×Ñ\u008aög÷ß\u000eÅ(ÛÚÈ\rýî\u0002-uÙr.gÃw\u0087yt\u008fýwf\"º3v\u009fXj\u0014°»\u00808ýqWtq\u001aó\"/85/\b>\u0019ª;U¤qßó+\u0092dí.9\u0014Á'°Uö\r8j\u0016JEEÓï)\r¤×pû0Î!Ú";
      int var13 = "gê;Êg0\u0089n\u001e\u0093 Ù\u00ad¨\n±ïmp\u0090J¹bm8\u00968þ\u009b>Ýkf\u009dûäVÇÔÌpG\u0083÷k,\u001fk\u008bî\u0010vn\u001djº³\u008díV8Ü\u000fßP\u000fÂÝ\u009azâªÆx1¶tÃ¹=Þ\u0099Ë[Js\n\u0013grû\u0083à(\u008e'y\u0098Ç1l\u001dÂ¯'\u0091\u001dIQ\u000b\u001a,KðU1A®\bZ!Ãï¹0ªW\u0089\\þ¨±\u0085Æ\u0005ñ0yM jWß\u0016é)§@V¬èä7\u0016÷¦j\u0097&í6á\u0002ºE\u0098.Nìx08i\u0098@\u009c\"\u0004.Å\u0011&\u0007iÏ\u0080¯\u009d\u009b\\Ó´¹\u0015ÈõËÈ@{öX`ëÒÚ$² Nx\u0081B\u009döíI×Ñ\u008aög÷ß\u000eÅ(ÛÚÈ\rýî\u0002-uÙr.gÃw\u0087yt\u008fýwf\"º3v\u009fXj\u0014°»\u00808ýqWtq\u001aó\"/85/\b>\u0019ª;U¤qßó+\u0092dí.9\u0014Á'°Uö\r8j\u0016JEEÓï)\r¤×pû0Î!Ú"
         .length();
      char var10 = 136;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new String[3];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -6081654733993970527L;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23815;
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
            throw new RuntimeException("me/rerere/matrix/_/ce", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/ce" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
