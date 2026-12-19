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
import me.rerere.matrix._.al;
import me.rerere.matrix._.aq;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;

public class C_07_8 extends C_0n_51 {
   private static int[] fd_9_45;
   private static final long a = aq.a(2592595084257052833L, 5981936070884894092L, MethodHandles.lookup().lookupClass()).a(232536084905290L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public void m_6_153(@NotNull CommandSender param1, String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_07_8.a J
      // 003: ldc2_w 89290455970852
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 65636243178835
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 109323171252239
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 33325760727734
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 64303788225782
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 123235502005430
      // 029: lxor
      // 02a: lstore 13
      // 02c: dup2
      // 02d: ldc2_w 102680888535475
      // 030: lxor
      // 031: lstore 15
      // 033: dup2
      // 034: ldc2_w 79773216072145
      // 037: lxor
      // 038: lstore 17
      // 03a: pop2
      // 03b: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 03e: istore 19
      // 040: getstatic me/rerere/matrix/_/sl.threshold Lme/rerere/matrix/_/sl;
      // 043: lload 5
      // 045: bipush 1
      // 046: anewarray 87
      // 049: dup_x2
      // 04a: dup_x2
      // 04b: pop
      // 04c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04f: bipush 0
      // 050: swap
      // 051: aastore
      // 052: invokevirtual me/rerere/matrix/_/sl.m_2_R1 ([Ljava/lang/Object;)Z
      // 055: iload 19
      // 057: ifeq 082
      // 05a: ifeq 07c
      // 05d: goto 064
      // 060: invokestatic me/rerere/matrix/C__/C_07_8.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 063: athrow
      // 064: aload 1
      // 065: sipush 26292
      // 068: ldc2_w 1438568461597270407
      // 06b: lload 3
      // 06c: lxor
      // 06d: invokedynamic b (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_07_8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 077: return
      // 078: invokestatic me/rerere/matrix/C__/C_07_8.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07b: athrow
      // 07c: getstatic me/rerere/matrix/_/jv.angle Lme/rerere/matrix/_/jv;
      // 07f: invokevirtual me/rerere/matrix/_/jv.m_h_R1 ()Z
      // 082: iload 19
      // 084: ifeq 0be
      // 087: ifne 0bb
      // 08a: goto 091
      // 08d: invokestatic me/rerere/matrix/C__/C_07_8.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 090: athrow
      // 091: aload 1
      // 092: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 095: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 098: lload 11
      // 09a: dup2_x1
      // 09b: pop2
      // 09c: bipush 2
      // 09d: anewarray 87
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: bipush 1
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ab: bipush 0
      // 0ac: swap
      // 0ad: aastore
      // 0ae: invokestatic me/rerere/matrix/C__/C_07_8.m_9_158 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0b1: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0b6: return
      // 0b7: invokestatic me/rerere/matrix/C__/C_07_8.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ba: athrow
      // 0bb: getstatic me/rerere/matrix/C__/C_4k_226.fd_6Q_875 Z
      // 0be: iload 19
      // 0c0: ifeq 105
      // 0c3: ifne 0f7
      // 0c6: goto 0cd
      // 0c9: invokestatic me/rerere/matrix/C__/C_07_8.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0cc: athrow
      // 0cd: aload 1
      // 0ce: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 0d1: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0d4: lload 7
      // 0d6: dup2_x1
      // 0d7: pop2
      // 0d8: bipush 2
      // 0d9: anewarray 87
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: bipush 1
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x2
      // 0e2: dup_x2
      // 0e3: pop
      // 0e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e7: bipush 0
      // 0e8: swap
      // 0e9: aastore
      // 0ea: invokestatic me/rerere/matrix/C__/C_07_8.m_8_157 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0ed: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0f2: return
      // 0f3: invokestatic me/rerere/matrix/C__/C_07_8.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f6: athrow
      // 0f7: aload 2
      // 0f8: iload 19
      // 0fa: ifeq 134
      // 0fd: arraylength
      // 0fe: goto 105
      // 101: invokestatic me/rerere/matrix/C__/C_07_8.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 104: athrow
      // 105: bipush 3
      // 106: if_icmpge 133
      // 109: aload 1
      // 10a: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 10d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 110: lload 9
      // 112: dup2_x1
      // 113: pop2
      // 114: bipush 2
      // 115: anewarray 87
      // 118: dup_x1
      // 119: swap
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
      // 126: invokestatic me/rerere/matrix/C__/C_07_8.m_7_155 ([Ljava/lang/Object;)Ljava/lang/String;
      // 129: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 12e: return
      // 12f: invokestatic me/rerere/matrix/C__/C_07_8.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 132: athrow
      // 133: aload 2
      // 134: bipush 1
      // 135: aaload
      // 136: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 139: astore 20
      // 13b: aload 20
      // 13d: iload 19
      // 13f: ifeq 14d
      // 142: ifnonnull 17a
      // 145: goto 14c
      // 148: invokestatic me/rerere/matrix/C__/C_07_8.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14b: athrow
      // 14c: aload 1
      // 14d: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 150: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 153: aload 2
      // 154: bipush 1
      // 155: aaload
      // 156: lload 13
      // 158: dup2_x1
      // 159: pop2
      // 15a: bipush 3
      // 15b: anewarray 87
      // 15e: dup_x1
      // 15f: swap
      // 160: bipush 2
      // 161: swap
      // 162: aastore
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 169: bipush 1
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x1
      // 16d: swap
      // 16e: bipush 0
      // 16f: swap
      // 170: aastore
      // 171: invokestatic me/rerere/matrix/C__/C_07_8.m_1_156 ([Ljava/lang/Object;)Ljava/lang/String;
      // 174: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 179: return
      // 17a: aload 2
      // 17b: bipush 2
      // 17c: aaload
      // 17d: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 180: istore 21
      // 182: aload 20
      // 184: iload 21
      // 186: bipush 2
      // 187: anewarray 87
      // 18a: dup_x1
      // 18b: swap
      // 18c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18f: bipush 1
      // 190: swap
      // 191: aastore
      // 192: dup_x1
      // 193: swap
      // 194: bipush 0
      // 195: swap
      // 196: aastore
      // 197: invokestatic me/rerere/matrix/C__/C_4k_226.m_1_1916 ([Ljava/lang/Object;)V
      // 19a: aload 1
      // 19b: getstatic org/bukkit/ChatColor.GREEN Lorg/bukkit/ChatColor;
      // 19e: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1a1: aload 20
      // 1a3: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 1a8: aload 2
      // 1a9: bipush 2
      // 1aa: aaload
      // 1ab: lload 17
      // 1ad: dup2_x1
      // 1ae: pop2
      // 1af: bipush 4
      // 1b0: anewarray 87
      // 1b3: dup_x1
      // 1b4: swap
      // 1b5: bipush 3
      // 1b6: swap
      // 1b7: aastore
      // 1b8: dup_x2
      // 1b9: dup_x2
      // 1ba: pop
      // 1bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1be: bipush 2
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: bipush 1
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: bipush 0
      // 1c9: swap
      // 1ca: aastore
      // 1cb: invokestatic me/rerere/matrix/C__/C_07_8.m_5_152 ([Ljava/lang/Object;)Ljava/lang/String;
      // 1ce: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 1d3: goto 205
      // 1d6: astore 21
      // 1d8: aload 1
      // 1d9: getstatic org/bukkit/ChatColor.RED Lorg/bukkit/ChatColor;
      // 1dc: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1df: aload 2
      // 1e0: bipush 2
      // 1e1: aaload
      // 1e2: lload 15
      // 1e4: dup2_x1
      // 1e5: pop2
      // 1e6: bipush 3
      // 1e7: anewarray 87
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: bipush 2
      // 1ed: swap
      // 1ee: aastore
      // 1ef: dup_x2
      // 1f0: dup_x2
      // 1f1: pop
      // 1f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f5: bipush 1
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: bipush 0
      // 1fb: swap
      // 1fc: aastore
      // 1fd: invokestatic me/rerere/matrix/C__/C_07_8.m_4_154 ([Ljava/lang/Object;)Ljava/lang/String;
      // 200: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 205: return
      // try (168 -> 172): 173 java/lang/Exception
      // try (136 -> 161): 161 java/lang/Exception
      // try (129 -> 133): 134 java/lang/Exception
      // try (100 -> 127): 127 java/lang/Exception
      // try (98 -> 101): 102 java/lang/Exception
      // try (68 -> 95): 95 java/lang/Exception
      // try (66 -> 69): 70 java/lang/Exception
      // try (50 -> 62): 62 java/lang/Exception
      // try (36 -> 51): 52 java/lang/Exception
      // try (206 -> 264): 265 java/lang/Exception
   }

   public C_07_8() {
      long var1 = a ^ 82196374207546L;
      long var3 = var1 ^ 62688018502073L;
      super(
         a(13287, 5012541427975060685L ^ var1),
         a(247, 1837253262405062616L ^ var1),
         al.m_7_2479(a(22355, 8946632037674948721L ^ var1), var3),
         a(4761, 434386930516778426L ^ var1)
      );
   }

   public List m_6_159(Object[] var1) {
      return null;
   }

   public static void m_2_160(int[] var0) {
      fd_9_45 = var0;
   }

   public static int[] m_2_161() {
      return fd_9_45;
   }

   static {
      int[] var10000 = new int[2];
      m_2_160(var10000);
      long var0 = a ^ 19380006672294L;
      Cipher var2;
      Cipher var13 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[14];
      int var7 = 0;
      String var6 = "Ð\u009bòËÀ\u000eìÉÒ\u0094Ï\u0093XØÉÚX\u008aúì|©Õµ³Ñ\u0087\u0080®\u009d¥ô\u0012M\u00946½\u0016\u0011bñ~°¥óÑü\u0094F\u009e°\u00960D¼\u0001¥w3\u008c\u001dÃÉ~\u008a\u0018\u0010ùõ½ñ#ëé®¶ \"\\S«\u009f\u0003\u009b\u007f1íkI\"É«UÞÎ13\u008el\u0001£\u001a\u009f\u0000\u008f8\u0015GÐI;ZTð<¹\u001c9ÖîÉ³©\u0019\fX\u008b²ózS_ølg²D«§Îá·aw¥@¬Ik\u0014¡&5\u000fï«\u0095[2Vù\u0010\u0010½5MZ½\u001b\t\u0082\u0013\u008cìÚ\\Gxâ\u0080\u0016\u008c\u001bÀlèÍ\u0002ÞÌoBxëê\f\u009d\u0095,ô$Ò&y\u008c\n\u0092\r\u009b\u0082\u0000ÔûÑ¿gØO\\\u001bëðU¾Æ¤·\u0018>bé8\u001d|À, 1¯WÔz\u0000æ¯$ùR¡vs?{\u008d¡îÐÞ\u0011&\u0015\u0001\u00908\u0081?[r\u0086-\u000493\u0083¬÷`ÆÝ6kÚN,Hde1@òæ\b#Ú\u009a\u0007\u001e;³\u008bÓOå\u0086=ýfU8£ÔÐ\u009aÚÿ:<Ï\u0005Ñ\rÞ;ì\u0015\u00adM\u0089¦IÒ§\u0080¾í7 \fh.wRl¼\u008d.ì~Ù\u0092(\u0097µí\u0007ØSÐ$Zm(¨\b§(«\fÔ[kª\u0091Sùúk@\u007f³\u0018\\ÉIpã¢®\f\u009f\u001dùÔüÐ\u00801ïÃ)Ò§\u0084´\u0004\u008fh%°fÃ[)\u009em\u0003·ÅÇ§çÐ¹ö\u0019z\u009aø\u0095ÿ:OH\u001dgü#Ý(p-Á\u0082àE\u00837¨-\u001c«¤4\u001dÉd³1\u0096\u0091%\u0010A\u0010÷T5\u0012ó÷\u007f\u009b\u0000\u0090?\u0013ñ4(å\u0080Öt\u0085F`«¨3¢Íu\u0010:Bòi\u009d\u009fácÇ\r%T\tiJö\u0099Q\u0010Í\u001am\u0091tîC\u0081Æ£Ô\u0003È\u0080\u0011Ø ÿP\\@\u0094y)\u0007C\u0018Á\u008aÌ'W\u001bõÂÇµ v*#ú\u0010RyÍf\u008b7 nß\u000bë\u0002â³IsÇªËÅ\u001c@\u0001\u0087Ýêâl-ÄGñ¾´ÑÉR\tp GT\u0004Î\u008f¡\u001aÛ\u0019üp\u0004\u0091j/U`\u001fz1\u0098<ëöú(\u0094\u00906B5\u008b";
      int var8 = "Ð\u009bòËÀ\u000eìÉÒ\u0094Ï\u0093XØÉÚX\u008aúì|©Õµ³Ñ\u0087\u0080®\u009d¥ô\u0012M\u00946½\u0016\u0011bñ~°¥óÑü\u0094F\u009e°\u00960D¼\u0001¥w3\u008c\u001dÃÉ~\u008a\u0018\u0010ùõ½ñ#ëé®¶ \"\\S«\u009f\u0003\u009b\u007f1íkI\"É«UÞÎ13\u008el\u0001£\u001a\u009f\u0000\u008f8\u0015GÐI;ZTð<¹\u001c9ÖîÉ³©\u0019\fX\u008b²ózS_ølg²D«§Îá·aw¥@¬Ik\u0014¡&5\u000fï«\u0095[2Vù\u0010\u0010½5MZ½\u001b\t\u0082\u0013\u008cìÚ\\Gxâ\u0080\u0016\u008c\u001bÀlèÍ\u0002ÞÌoBxëê\f\u009d\u0095,ô$Ò&y\u008c\n\u0092\r\u009b\u0082\u0000ÔûÑ¿gØO\\\u001bëðU¾Æ¤·\u0018>bé8\u001d|À, 1¯WÔz\u0000æ¯$ùR¡vs?{\u008d¡îÐÞ\u0011&\u0015\u0001\u00908\u0081?[r\u0086-\u000493\u0083¬÷`ÆÝ6kÚN,Hde1@òæ\b#Ú\u009a\u0007\u001e;³\u008bÓOå\u0086=ýfU8£ÔÐ\u009aÚÿ:<Ï\u0005Ñ\rÞ;ì\u0015\u00adM\u0089¦IÒ§\u0080¾í7 \fh.wRl¼\u008d.ì~Ù\u0092(\u0097µí\u0007ØSÐ$Zm(¨\b§(«\fÔ[kª\u0091Sùúk@\u007f³\u0018\\ÉIpã¢®\f\u009f\u001dùÔüÐ\u00801ïÃ)Ò§\u0084´\u0004\u008fh%°fÃ[)\u009em\u0003·ÅÇ§çÐ¹ö\u0019z\u009aø\u0095ÿ:OH\u001dgü#Ý(p-Á\u0082àE\u00837¨-\u001c«¤4\u001dÉd³1\u0096\u0091%\u0010A\u0010÷T5\u0012ó÷\u007f\u009b\u0000\u0090?\u0013ñ4(å\u0080Öt\u0085F`«¨3¢Íu\u0010:Bòi\u009d\u009fácÇ\r%T\tiJö\u0099Q\u0010Í\u001am\u0091tîC\u0081Æ£Ô\u0003È\u0080\u0011Ø ÿP\\@\u0094y)\u0007C\u0018Á\u008aÌ'W\u001bõÂÇµ v*#ú\u0010RyÍf\u008b7 nß\u000bë\u0002â³IsÇªËÅ\u001c@\u0001\u0087Ýêâl-ÄGñ¾´ÑÉR\tp GT\u0004Î\u008f¡\u001aÛ\u0019üp\u0004\u0091j/U`\u001fz1\u0098<ëöú(\u0094\u00906B5\u008b"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var20;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[14];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var20;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "v5ç1Æ\u0018\u008a.æ·\u00040dÿÏr@M½&úAi\u0019\u008f±<E\u000bI!*\u0091\u0004iôí\u0005\u0003¬¶\u0084è>\u000eB\u0090\u000bÁ(Í7\u0015uµ¸Ý\u0010;G×\u0004_Õ©ÖÕP¨ó\u0093ØV-ìý\u008bqþ¡o";
                  var8 = "v5ç1Æ\u0018\u008a.æ·\u00040dÿÏr@M½&úAi\u0019\u008f±<E\u000bI!*\u0091\u0004iôí\u0005\u0003¬¶\u0084è>\u000eB\u0090\u000bÁ(Í7\u0015uµ¸Ý\u0010;G×\u0004_Õ©ÖÕP¨ó\u0093ØV-ìý\u008bqþ¡o"
                     .length();
                  var5 = 16;
                  var12 = -1;
            }

            var14 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11599;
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
            throw new RuntimeException("me/rerere/matrix/_/07", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/07" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
