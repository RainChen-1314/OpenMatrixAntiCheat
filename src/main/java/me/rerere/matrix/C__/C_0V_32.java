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
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;

public class C_0V_32 extends C_0n_51 {
   private static final long a = aq.a(4376226369564082167L, 8078797206797307378L, MethodHandles.lookup().lookupClass()).a(183466122723105L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public List m_6_347(Object[] var1) {
      return null;
   }

   public C_0V_32() {
      long var1 = a ^ 110441838449433L;
      super(
         a(31174, 5699282239662989147L ^ var1),
         a(6356, 1036992738330115651L ^ var1),
         a(9871, 6857308425044574236L ^ var1),
         a(15451, 1477738804088789703L ^ var1)
      );
   }

   public void m_6_351(@NotNull CommandSender param1, String[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_0V_32.a J
      // 003: ldc2_w 113518034138011
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 58806238917521
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 89564062830873
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 74362050933409
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 134557674169252
      // 022: lxor
      // 023: lstore 11
      // 025: pop2
      // 026: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 029: istore 13
      // 02b: aload 2
      // 02c: iload 13
      // 02e: ifeq 063
      // 031: arraylength
      // 032: bipush 4
      // 033: if_icmpge 062
      // 036: goto 03d
      // 039: invokestatic me/rerere/matrix/C__/C_0V_32.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 03c: athrow
      // 03d: aload 1
      // 03e: getstatic me/rerere/matrix/_/al.name Ljava/lang/String;
      // 041: lload 11
      // 043: bipush 2
      // 044: anewarray 104
      // 047: dup_x2
      // 048: dup_x2
      // 049: pop
      // 04a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04d: bipush 1
      // 04e: swap
      // 04f: aastore
      // 050: dup_x1
      // 051: swap
      // 052: bipush 0
      // 053: swap
      // 054: aastore
      // 055: invokestatic me/rerere/matrix/C__/C_0V_32.m_4_348 ([Ljava/lang/Object;)Ljava/lang/String;
      // 058: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 05d: return
      // 05e: invokestatic me/rerere/matrix/C__/C_0V_32.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 061: athrow
      // 062: aload 2
      // 063: bipush 1
      // 064: aaload
      // 065: invokestatic org/bukkit/Bukkit.getPlayer (Ljava/lang/String;)Lorg/bukkit/entity/Player;
      // 068: astore 14
      // 06a: aload 14
      // 06c: iload 13
      // 06e: ifeq 07c
      // 071: ifnonnull 08f
      // 074: goto 07b
      // 077: invokestatic me/rerere/matrix/C__/C_0V_32.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07a: athrow
      // 07b: aload 1
      // 07c: sipush 25742
      // 07f: ldc2_w 665948344091812510
      // 082: lload 3
      // 083: lxor
      // 084: invokedynamic k (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_0V_32.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 08e: return
      // 08f: aload 2
      // 090: bipush 2
      // 091: aaload
      // 092: invokestatic me/rerere/matrix/_/jv.h (Ljava/lang/String;)Lme/rerere/matrix/_/jv;
      // 095: astore 15
      // 097: iload 13
      // 099: ifeq 0d1
      // 09c: aload 15
      // 09e: ifnonnull 0d2
      // 0a1: goto 0a8
      // 0a4: invokestatic me/rerere/matrix/C__/C_0V_32.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a7: athrow
      // 0a8: aload 1
      // 0a9: aload 2
      // 0aa: bipush 2
      // 0ab: aaload
      // 0ac: lload 9
      // 0ae: dup2_x1
      // 0af: pop2
      // 0b0: bipush 2
      // 0b1: anewarray 104
      // 0b4: dup_x1
      // 0b5: swap
      // 0b6: bipush 1
      // 0b7: swap
      // 0b8: aastore
      // 0b9: dup_x2
      // 0ba: dup_x2
      // 0bb: pop
      // 0bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bf: bipush 0
      // 0c0: swap
      // 0c1: aastore
      // 0c2: invokestatic me/rerere/matrix/C__/C_0V_32.m_5_350 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0c5: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 0ca: goto 0d1
      // 0cd: invokestatic me/rerere/matrix/C__/C_0V_32.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d0: athrow
      // 0d1: return
      // 0d2: lconst_0
      // 0d3: lstore 16
      // 0d5: aload 2
      // 0d6: bipush 3
      // 0d7: aaload
      // 0d8: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 0db: lstore 16
      // 0dd: goto 103
      // 0e0: astore 18
      // 0e2: aload 1
      // 0e3: aload 2
      // 0e4: bipush 2
      // 0e5: aaload
      // 0e6: lload 5
      // 0e8: bipush 2
      // 0e9: anewarray 104
      // 0ec: dup_x2
      // 0ed: dup_x2
      // 0ee: pop
      // 0ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f2: bipush 1
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: invokestatic me/rerere/matrix/C__/C_0V_32.m_9_349 ([Ljava/lang/Object;)Ljava/lang/String;
      // 0fd: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 102: return
      // 103: invokestatic me/rerere/matrix/api/MatrixAPIProvider.getAPI ()Lme/rerere/matrix/api/MatrixAPI;
      // 106: aload 14
      // 108: aload 15
      // 10a: invokevirtual me/rerere/matrix/_/jv.m_h_R0 ()Lme/rerere/matrix/api/HackType;
      // 10d: lload 16
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: invokeinterface me/rerere/matrix/api/MatrixAPI.tempBypass (Lorg/bukkit/entity/Player;Lme/rerere/matrix/api/HackType;Ljava/lang/Long;)V 4
      // 117: aload 1
      // 118: aload 15
      // 11a: invokevirtual me/rerere/matrix/_/jv.m_h_R2 ()Ljava/lang/String;
      // 11d: lload 16
      // 11f: lload 7
      // 121: bipush 3
      // 122: anewarray 104
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12b: bipush 2
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x2
      // 12f: dup_x2
      // 130: pop
      // 131: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 134: bipush 1
      // 135: swap
      // 136: aastore
      // 137: dup_x1
      // 138: swap
      // 139: bipush 0
      // 13a: swap
      // 13b: aastore
      // 13c: invokestatic me/rerere/matrix/C__/C_0V_32.m_1_352 ([Ljava/lang/Object;)Ljava/lang/String;
      // 13f: invokeinterface org/bukkit/command/CommandSender.sendMessage (Ljava/lang/String;)V 2
      // 144: return
      // try (82 -> 110): 111 java/lang/Exception
      // try (80 -> 84): 85 java/lang/Exception
      // try (60 -> 64): 65 java/lang/Exception
      // try (27 -> 53): 53 java/lang/Exception
      // try (24 -> 30): 31 java/lang/Exception
      // try (116 -> 121): 122 java/lang/Exception
   }

   static {
      long var0 = a ^ 71729553956842L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[11];
      int var7 = 0;
      String var6 = "e\u0087òYKá\u008aIº\u008cK§@ÎxúB\u0090VÒÅ)þ{\u008by$\u0000áL\u0085o0|òËhh\u00136\u0010v\u00ad\u008eÚ-LRãï0º\u0085$V\u0094û+Ôª2\u0096\u00128ÞÎÊ\t§ÒZ\u0004\u0089qdð.D\u0006µ\t@G¢\u00960\u001c=\u0013ó\u009e\u0090KwKä¯\u0092wù\u0001\u0091ç \u008cWwJ|A3æ 6\u0012¿*ÓZ\u009aã\u009aÜ>à\u000eD\u0083Vôvzx\u001dÇ\u00adÕ\u0019ºÉ~qü]\u009aÛ\u0018\u0089ùñ©Ö\u0007\u009d`\u0013 \f\u0011Ö\u0080 \u009c7\u007f\u0017MÆ\"\u0089k ;×bÁè?\u007f\u0012ûI'í´\u009fÓÊ$óD°Ô0C ¤+ÿÄhþ\u0089@H´\u00adÁQxÛ\\Î÷Þr\u0082Æ²liX/Î(EÅ\u0088\u001d\u0000î\u001b-\u0090U\u0004¿\u008b«Øí\u0017\u000e\u0081j+\u009cÑHP&ù)\u0012?>\u009dâÿtu$\"*$\u0080ifèn%ª\u008c¥µ\u0086ªP´õ\u0086Å¥?b(`¬\u00931JwÃQ\u0096ªdâV_xPhðSQXõ\u0088Õs3hZÛxR\u001e\u000bø\u00869\u009dì¤\u0003rø.-\u009a\u0097\u0001P\u0092\f\u009fx¼¿ÖÑ!(~¾mõ\u008bÚn¬©\u008a\u0084.yÃ8\u0010\u001fVI'\u009c¶\r\u0093\u0016¶ÚQ¤¿ÇopÌu\u001d\u0006«Bu8ÁtàÅv@³\u008f \"®åà<ê\u0087ïEüIFÚY\u001eÑ\"óKZA\u0018*\u001e\u0082Qê\u0002l©åg\u001bMþº0\u0015â=8\u001f£´(-";
      int var8 = "e\u0087òYKá\u008aIº\u008cK§@ÎxúB\u0090VÒÅ)þ{\u008by$\u0000áL\u0085o0|òËhh\u00136\u0010v\u00ad\u008eÚ-LRãï0º\u0085$V\u0094û+Ôª2\u0096\u00128ÞÎÊ\t§ÒZ\u0004\u0089qdð.D\u0006µ\t@G¢\u00960\u001c=\u0013ó\u009e\u0090KwKä¯\u0092wù\u0001\u0091ç \u008cWwJ|A3æ 6\u0012¿*ÓZ\u009aã\u009aÜ>à\u000eD\u0083Vôvzx\u001dÇ\u00adÕ\u0019ºÉ~qü]\u009aÛ\u0018\u0089ùñ©Ö\u0007\u009d`\u0013 \f\u0011Ö\u0080 \u009c7\u007f\u0017MÆ\"\u0089k ;×bÁè?\u007f\u0012ûI'í´\u009fÓÊ$óD°Ô0C ¤+ÿÄhþ\u0089@H´\u00adÁQxÛ\\Î÷Þr\u0082Æ²liX/Î(EÅ\u0088\u001d\u0000î\u001b-\u0090U\u0004¿\u008b«Øí\u0017\u000e\u0081j+\u009cÑHP&ù)\u0012?>\u009dâÿtu$\"*$\u0080ifèn%ª\u008c¥µ\u0086ªP´õ\u0086Å¥?b(`¬\u00931JwÃQ\u0096ªdâV_xPhðSQXõ\u0088Õs3hZÛxR\u001e\u000bø\u00869\u009dì¤\u0003rø.-\u009a\u0097\u0001P\u0092\f\u009fx¼¿ÖÑ!(~¾mõ\u008bÚn¬©\u008a\u0084.yÃ8\u0010\u001fVI'\u009c¶\r\u0093\u0016¶ÚQ¤¿ÇopÌu\u001d\u0006«Bu8ÁtàÅv@³\u008f \"®åà<ê\u0087ïEüIFÚY\u001eÑ\"óKZA\u0018*\u001e\u0082Qê\u0002l©åg\u001bMþº0\u0015â=8\u001f£´(-"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[11];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u00945& \u0019&m\u0017SÝnU`w=©\u008f\u007f[X\u008c»VÌ¹/;rÁé]óµ^ø\u008dÇ\u0011º18E(.%\"ðw\u0097¨\u0080\u009fÆ¸\u0019ÀTç\u0016\u0081ø\u008e\u0082Äò\u00154¤w\u0098ö\u0092j<\u008f\u009eÞdV$;f\u001c2Ä\u001fPè[\"ôá¼¸Û]\u008f";
                  var8 = "\u00945& \u0019&m\u0017SÝnU`w=©\u008f\u007f[X\u008c»VÌ¹/;rÁé]óµ^ø\u008dÇ\u0011º18E(.%\"ðw\u0097¨\u0080\u009fÆ¸\u0019ÀTç\u0016\u0081ø\u008e\u0082Äò\u00154¤w\u0098ö\u0092j<\u008f\u009eÞdV$;f\u001c2Ä\u001fPè[\"ôá¼¸Û]\u008f"
                     .length();
                  var5 = '(';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27759;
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
            throw new RuntimeException("me/rerere/matrix/_/0V", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/0V" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
