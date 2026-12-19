package me.rerere.matrix.C__;

import java.io.File;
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
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.simpleyaml.configuration.file.YamlFile;

public class C_2_113 {
   @NotNull
   private final String fd_1_333;
   public YamlFile fd_9_334;
   @NotNull
   private static final List fd_2_335;
   @NotNull
   private File fd_4_336;
   @NotNull
   public static final C_10_65 fd_0_337;
   @NotNull
   private static final String fd_6_338;
   private static Matrix[] fd_5_339;
   private static final long b = aq.a(2401015710804537227L, 3946850876164472084L, MethodHandles.lookup().lookupClass()).a(180601380807055L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   static {
      long var20 = b ^ 69333896595498L;
      Matrix[] var10000 = new Matrix[3];
      m_6_974(var10000);
      Cipher var11;
      Cipher var25 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var25.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[14];
      int var16 = 0;
      String var15 = "ÍqiÓY\u009c\u008aú`ÿï,\u008b¡\u0010å\u0018q§õy\u0084çM²½\u0017öc\u0083,\u001d^\u001d\f\u0014íÜO$\u000b(Å\u0082'\u0080\u0094`E\u0085M4rÛ\u00adfà\u008eL·\u001d¥\u000fýµá\u0017\u0085\n%´ÎÚ&}\u0092·5Wd\u008218â\u001b4^8ôiuH\u009c\u008aRö\u009e\u0086ç\u0006\u0013Ù|%\u0006c2×ä\u0088Ïò2'nVÿ\u00ad°ÝHÞÒ/V:\u001dû\u0007\frD\u008d²P0¨\u000by\u0010\u000e\u0082\u0095ån¥á\u0017Ó<.2Br\u0094¡\u0010ô\u0015\u001bV×m\u0001ªÀ%|d1)yÖ\u0010\u0083ÌÛ\u0097f\u0085-$´gúS7\u0013`ï\u0010\u009dôÁ~é¾\u0092\u0019t<ø\u0018Ñã\u009f\u0095\u0010Ô>â§rç\b9ÛG4\u0094Ò&úx\u0010\ngá¾¢J,\u00ad8\u008aãÂ\u0082+\u009bù\u0010)\u0090[Z\u0005UÃRÉpÂ.º\nè^ c?-j^tS?\u0084.v4ÿ0ö%ã\u0007\u001aX oÇ\u0004n\u0006q,«Íºu";
      int var17 = "ÍqiÓY\u009c\u008aú`ÿï,\u008b¡\u0010å\u0018q§õy\u0084çM²½\u0017öc\u0083,\u001d^\u001d\f\u0014íÜO$\u000b(Å\u0082'\u0080\u0094`E\u0085M4rÛ\u00adfà\u008eL·\u001d¥\u000fýµá\u0017\u0085\n%´ÎÚ&}\u0092·5Wd\u008218â\u001b4^8ôiuH\u009c\u008aRö\u009e\u0086ç\u0006\u0013Ù|%\u0006c2×ä\u0088Ïò2'nVÿ\u00ad°ÝHÞÒ/V:\u001dû\u0007\frD\u008d²P0¨\u000by\u0010\u000e\u0082\u0095ån¥á\u0017Ó<.2Br\u0094¡\u0010ô\u0015\u001bV×m\u0001ªÀ%|d1)yÖ\u0010\u0083ÌÛ\u0097f\u0085-$´gúS7\u0013`ï\u0010\u009dôÁ~é¾\u0092\u0019t<ø\u0018Ñã\u009f\u0095\u0010Ô>â§rç\b9ÛG4\u0094Ò&úx\u0010\ngá¾¢J,\u00ad8\u008aãÂ\u0082+\u009bù\u0010)\u0090[Z\u0005UÃRÉpÂ.º\nè^ c?-j^tS?\u0084.v4ÿ0ö%ã\u0007\u001aX oÇ\u0004n\u0006q,«Íºu"
         .length();
      char var14 = 16;
      int var24 = -1;

      label47:
      while (true) {
         String var26 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var26.getBytes("ISO-8859-1"));
            String var35 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var35;
                  if ((var24 += var14) >= var17) {
                     c = var18;
                     d = new String[14];
                     fd_6_338 = a(27186, 4801058170384689806L ^ var20);
                     Cipher var1;
                     Cipher var28 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var28.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "\u001a¢ñOå\\\u0095®¦!âÀ8À[\n";
                     int var6 = "\u001a¢ñOå\\\u0095®¦!âÀ8À[\n".length();
                     byte var3 = 0;

                     do {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        var10001 = var4++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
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
                        byte var40 = -1;
                        var0[var10001] = var10004;
                     } while (var3 < var6);

                     fd_0_337 = new C_10_65(null);
                     String[] var22 = new String[(int)var0[0]];
                     var22[0] = a(18296, 8251357258034776013L ^ var20);
                     var22[1] = a(11432, 2566974473973918736L ^ var20);
                     var22[2] = a(29278, 1240886754137584366L ^ var20);
                     var22[3] = a(15621, 7684297327851830711L ^ var20);
                     var22[4] = a(16322, 4400706503021100913L ^ var20);
                     var22[5] = a(3448, 3614358997250788805L ^ var20);
                     var22[(int)var0[1]] = a(19858, 3888027097896979747L ^ var20);
                     fd_2_335 = CollectionsKt.listOf(var22);
                     return;
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var35;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label47;
                  }

                  var15 = "\u008b\r.ãaÍè\u0091ñ_ rTÀqØ³o\u0000'Ç\"u\u0094Ä°\n+~\u0086\bº\u0010µEåþÍ8\u00956\u009f\u0002K!\u001brM?";
                  var17 = "\u008b\r.ãaÍè\u0091ñ_ rTÀqØ³o\u0000'Ç\"u\u0094Ä°\n+~\u0086\bº\u0010µEåþÍ8\u00956\u009f\u0002K!\u001brM?".length();
                  var14 = ' ';
                  var24 = -1;
            }

            var26 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   public final void m_6_963(long param1, @NotNull String param3, byte param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: lload 1
      // 001: bipush 8
      // 003: lshl
      // 004: iload 4
      // 006: i2l
      // 007: bipush 56
      // 009: lshl
      // 00a: bipush 56
      // 00c: lushr
      // 00d: lor
      // 00e: getstatic me/rerere/matrix/C__/C_2_113.b J
      // 011: lxor
      // 012: lstore 5
      // 014: lload 5
      // 016: dup2
      // 017: ldc2_w 103331020258309
      // 01a: lxor
      // 01b: lstore 7
      // 01d: dup2
      // 01e: ldc2_w 79570935041182
      // 021: lxor
      // 022: lstore 9
      // 024: pop2
      // 025: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 028: istore 11
      // 02a: aload 3
      // 02b: aload 0
      // 02c: getfield me/rerere/matrix/C__/C_2_113.fd_1_333 Ljava/lang/String;
      // 02f: lload 7
      // 031: bipush 3
      // 032: anewarray 4
      // 035: dup_x2
      // 036: dup_x2
      // 037: pop
      // 038: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03b: bipush 2
      // 03c: swap
      // 03d: aastore
      // 03e: dup_x1
      // 03f: swap
      // 040: bipush 1
      // 041: swap
      // 042: aastore
      // 043: dup_x1
      // 044: swap
      // 045: bipush 0
      // 046: swap
      // 047: aastore
      // 048: invokestatic me/rerere/matrix/C__/C_2_113.m_6_R0 ([Ljava/lang/Object;)Ljava/lang/String;
      // 04b: astore 12
      // 04d: iload 11
      // 04f: ifne 070
      // 052: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 055: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 058: aload 12
      // 05a: invokevirtual me/rerere/matrix/Matrix.getResource (Ljava/lang/String;)Ljava/io/InputStream;
      // 05d: dup
      // 05e: ifnonnull 091
      // 061: goto 068
      // 064: invokestatic me/rerere/matrix/C__/C_2_113.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 067: athrow
      // 068: pop
      // 069: goto 070
      // 06c: invokestatic me/rerere/matrix/C__/C_2_113.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06f: athrow
      // 070: new java/lang/IllegalArgumentException
      // 073: dup
      // 074: lload 9
      // 076: aload 12
      // 078: bipush 2
      // 079: anewarray 4
      // 07c: dup_x1
      // 07d: swap
      // 07e: bipush 1
      // 07f: swap
      // 080: aastore
      // 081: dup_x2
      // 082: dup_x2
      // 083: pop
      // 084: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: invokestatic me/rerere/matrix/C__/C_2_113.m_4_959 ([Ljava/lang/Object;)Ljava/lang/String;
      // 08d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 090: athrow
      // 091: astore 13
      // 093: sipush 11673
      // 096: ldc2_w 4631881635023502339
      // 099: lload 5
      // 09b: lxor
      // 09c: invokedynamic r (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2_113.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: aload 0
      // 0a2: getfield me/rerere/matrix/C__/C_2_113.fd_1_333 Ljava/lang/String;
      // 0a5: bipush 1
      // 0a6: anewarray 4
      // 0a9: dup_x1
      // 0aa: swap
      // 0ab: bipush 0
      // 0ac: swap
      // 0ad: aastore
      // 0ae: invokestatic me/rerere/matrix/C__/C_2_113.m_5_962 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0b1: invokestatic java/io/File.createTempFile (Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
      // 0b4: astore 14
      // 0b6: nop
      // 0b7: aload 13
      // 0b9: checkcast java/io/Closeable
      // 0bc: astore 15
      // 0be: aconst_null
      // 0bf: astore 16
      // 0c1: nop
      // 0c2: aload 15
      // 0c4: checkcast java/io/InputStream
      // 0c7: astore 17
      // 0c9: bipush 0
      // 0ca: istore 19
      // 0cc: aload 17
      // 0ce: aload 14
      // 0d0: invokevirtual java/io/File.toPath ()Ljava/nio/file/Path;
      // 0d3: bipush 1
      // 0d4: anewarray 345
      // 0d7: astore 20
      // 0d9: aload 20
      // 0db: bipush 0
      // 0dc: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING Ljava/nio/file/StandardCopyOption;
      // 0df: aastore
      // 0e0: aload 20
      // 0e2: invokestatic java/nio/file/Files.copy (Ljava/io/InputStream;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)J
      // 0e5: lstore 17
      // 0e7: aload 15
      // 0e9: aload 16
      // 0eb: invokestatic me/rerere/matrix/thirdparty/kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 0ee: lload 17
      // 0f0: goto 108
      // 0f3: astore 19
      // 0f5: aload 19
      // 0f7: astore 16
      // 0f9: aload 19
      // 0fb: athrow
      // 0fc: astore 19
      // 0fe: aload 15
      // 100: aload 16
      // 102: invokestatic me/rerere/matrix/thirdparty/kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 105: aload 19
      // 107: athrow
      // 108: pop2
      // 109: new me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile
      // 10c: dup
      // 10d: aload 14
      // 10f: invokespecial me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.<init> (Ljava/io/File;)V
      // 112: astore 16
      // 114: aload 16
      // 116: astore 17
      // 118: bipush 0
      // 119: istore 19
      // 11b: aload 17
      // 11d: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.createOrLoadWithComments ()V
      // 120: aload 16
      // 122: astore 15
      // 124: aload 0
      // 125: invokevirtual me/rerere/matrix/C__/C_2_113.h ()Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 128: astore 16
      // 12a: aload 16
      // 12c: bipush 1
      // 12d: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.getKeys (Z)Ljava/util/Set;
      // 130: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 135: astore 17
      // 137: aload 17
      // 139: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 13e: ifeq 187
      // 141: aload 17
      // 143: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 148: checkcast java/lang/String
      // 14b: astore 19
      // 14d: iload 4
      // 14f: ifle 182
      // 152: aload 16
      // 154: aload 19
      // 156: iload 11
      // 158: ifne 178
      // 15b: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.isConfigurationSection (Ljava/lang/String;)Z
      // 15e: iload 11
      // 160: ifne 19a
      // 163: goto 16a
      // 166: invokestatic me/rerere/matrix/C__/C_2_113.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 169: athrow
      // 16a: ifne 137
      // 16d: goto 174
      // 170: invokestatic me/rerere/matrix/C__/C_2_113.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 173: athrow
      // 174: aload 15
      // 176: aload 19
      // 178: aload 16
      // 17a: aload 19
      // 17c: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.get (Ljava/lang/String;)Ljava/lang/Object;
      // 17f: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.set (Ljava/lang/String;Ljava/lang/Object;)V
      // 182: iload 11
      // 184: ifeq 137
      // 187: aload 15
      // 189: aload 0
      // 18a: getfield me/rerere/matrix/C__/C_2_113.fd_4_336 Ljava/io/File;
      // 18d: invokevirtual me/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile.save (Ljava/io/File;)V
      // 190: aload 14
      // 192: iload 4
      // 194: iflt 148
      // 197: invokevirtual java/io/File.delete ()Z
      // 19a: pop
      // 19b: goto 1a9
      // 19e: astore 15
      // 1a0: aload 14
      // 1a2: invokevirtual java/io/File.delete ()Z
      // 1a5: pop
      // 1a6: aload 15
      // 1a8: athrow
      // 1a9: return
      // try (52 -> 62): 63 java/lang/Throwable
      // try (50 -> 58): 59 java/lang/Throwable
      // try (110 -> 129): 134 java/lang/Throwable
      // try (110 -> 129): 139 null
      // try (134 -> 139): 139 null
      // try (139 -> 140): 139 null
      // try (180 -> 187): 188 java/lang/Throwable
      // try (174 -> 183): 184 java/lang/Throwable
      // try (104 -> 202): 208 null
      // try (208 -> 209): 208 null
   }

   public final void m_6_969(@NotNull File var1) {
      this.fd_4_336 = var1;
   }

   public final void m_6_971(@NotNull YamlFile var1) {
      this.fd_9_334 = var1;
   }

   public void m_0_R1(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: lload 2
      // 0d: dup2
      // 0e: ldc2_w 113197854825974
      // 11: lxor
      // 12: lstore 4
      // 14: pop2
      // 15: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 18: istore 6
      // 1a: aload 0
      // 1b: iload 6
      // 1d: ifeq 4b
      // 20: getfield me/rerere/matrix/C__/C_2_113.fd_4_336 Ljava/io/File;
      // 23: invokevirtual java/io/File.exists ()Z
      // 26: ifne 4a
      // 29: goto 30
      // 2c: invokestatic me/rerere/matrix/C__/C_2_113.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2f: athrow
      // 30: aload 0
      // 31: lload 4
      // 33: bipush 1
      // 34: anewarray 4
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: invokespecial me/rerere/matrix/C__/C_2_113.m_6_R3 ([Ljava/lang/Object;)V
      // 43: goto 4a
      // 46: invokestatic me/rerere/matrix/C__/C_2_113.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 49: athrow
      // 4a: aload 0
      // 4b: aload 0
      // 4c: aload 0
      // 4d: getfield me/rerere/matrix/C__/C_2_113.fd_4_336 Ljava/io/File;
      // 50: bipush 1
      // 51: anewarray 4
      // 54: dup_x1
      // 55: swap
      // 56: bipush 0
      // 57: swap
      // 58: aastore
      // 59: invokespecial me/rerere/matrix/C__/C_2_113.m_6_R2 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;
      // 5c: invokevirtual me/rerere/matrix/C__/C_2_113.m_6_971 (Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/file/YamlFile;)V
      // 5f: return
      // try (16 -> 22): 23 java/lang/IllegalArgumentException
      // try (19 -> 37): 38 java/lang/IllegalArgumentException
   }

   public final void m_2_R1(Object[] var1) {
      this.h().save();
   }

   @NotNull
   public final YamlFile h() {
      long var1 = b ^ 140575768305689L;

      try {
         if (this.fd_9_334 != null) {
            return this.fd_9_334;
         }
      } catch (IllegalArgumentException var3) {
         throw a(var3);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a(23782, 7900190888816833644L ^ var1));
      return null;
   }

   public C_2_113(@NotNull String var1) {
      long var2 = b ^ 18276352769391L;
      long var4 = var2 ^ 15630401517207L;
      super();
      this.fd_1_333 = var1;
      this.fd_4_336 = new File(Matrix.damage.h().getDataFolder(), this.fd_1_333);
      this.m_6_R3(new Object[]{var4});
      this.m_6_971(this.m_6_R2(new Object[]{this.fd_4_336}));
   }

   @NotNull
   public final File m_6_R4(Object[] var1) {
      return this.fd_4_336;
   }

   public static void m_6_974(Matrix[] var0) {
      fd_5_339 = var0;
   }

   public static Matrix[] m_6_975() {
      return fd_5_339;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13089;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/2", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("me/rerere/matrix/_/2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
