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
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class C_2a_151 {
   @NotNull
   private final List fd_5_494;
   @NotNull
   private final Player fd_1_495;
   private final int fd_9_496;
   @NotNull
   private final LivingEntity fd_4_497;
   private final boolean fd_3_498;
   @NotNull
   private final List fd_0_499;
   @NotNull
   private final Location fd_6_500;
   @NotNull
   private final String fd_8_501;
   private final int fd_2_502;
   private static int[] fd_7_503;
   private static final long a = aq.a(1757089433020815929L, -5215629025884850636L, MethodHandles.lookup().lookupClass()).a(42501723817447L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public void m_1_1354(Object[] var1) {
      List var2 = (List)var1[0];
      this.fd_5_494 = var2;
   }

   public int m_0_R0(Object[] var1) {
      return this.fd_9_496;
   }

   public List m_4_R0(Object[] var1) {
      return this.fd_5_494;
   }

   public Location m_2_R0(Object[] var1) {
      return this.fd_6_500;
   }

   public void m_5_1367(Object[] var1) {
      Location var2 = (Location)var1[0];
      this.fd_6_500 = var2;
   }

   @NotNull
   public Location m_6_R0(Object[] var1) {
      return this.fd_6_500;
   }

   public int m_2_R1(Object[] var1) {
      return this.fd_2_502;
   }

   public LivingEntity m_2_R2(Object[] var1) {
      return this.fd_4_497;
   }

   public void m_2_R3(Object[] var1) {
      LivingEntity var2 = (LivingEntity)var1[0];
      this.fd_4_497 = var2;
   }

   public List m_6_R1(Object[] var1) {
      return this.fd_0_499;
   }

   public void m_9_1376(Object[] var1) {
      Player var2 = (Player)var1[0];
      this.fd_1_495 = var2;
   }

   @NotNull
   public List m_0_R1(Object[] var1) {
      return this.fd_0_499;
   }

   public void m_4_R1(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.fd_3_498 = var2;
   }

   public int m_6_R2(Object[] var1) {
      return this.fd_9_496;
   }

   public boolean m_6_R3(Object[] var1) {
      return this.fd_3_498;
   }

   @NotNull
   public Player m_6_R4(Object[] var1) {
      return this.fd_1_495;
   }

   public C_2a_151(
      @NotNull Player param1,
      @NotNull LivingEntity param2,
      @NotNull List param3,
      @NotNull List param4,
      int param5,
      int param6,
      @NotNull Location param7,
      @NotNull String param8,
      boolean param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_2a_151.a J
      // 003: ldc2_w 51641982749078
      // 006: lxor
      // 007: lstore 10
      // 009: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 00c: istore 12
      // 00e: aload 0
      // 00f: invokespecial java/lang/Object.<init> ()V
      // 012: aload 1
      // 013: iload 12
      // 015: ifeq 036
      // 018: ifnonnull 035
      // 01b: new java/lang/NullPointerException
      // 01e: dup
      // 01f: sipush 23013
      // 022: ldc2_w 5154172084314495455
      // 025: lload 10
      // 027: lxor
      // 028: invokedynamic d (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 030: athrow
      // 031: invokestatic me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 034: athrow
      // 035: aload 2
      // 036: ifnonnull 053
      // 039: new java/lang/NullPointerException
      // 03c: dup
      // 03d: sipush 7382
      // 040: ldc2_w 3443313296957775081
      // 043: lload 10
      // 045: lxor
      // 046: invokedynamic d (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 04e: athrow
      // 04f: invokestatic me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 052: athrow
      // 053: aload 3
      // 054: iload 12
      // 056: ifeq 07f
      // 059: ifnonnull 07d
      // 05c: goto 063
      // 05f: invokestatic me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 062: athrow
      // 063: new java/lang/NullPointerException
      // 066: dup
      // 067: sipush 8380
      // 06a: ldc2_w 7200743130856333447
      // 06d: lload 10
      // 06f: lxor
      // 070: invokedynamic d (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 078: athrow
      // 079: invokestatic me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 07c: athrow
      // 07d: aload 4
      // 07f: ifnonnull 09c
      // 082: new java/lang/NullPointerException
      // 085: dup
      // 086: sipush 29837
      // 089: ldc2_w 3344121585214223541
      // 08c: lload 10
      // 08e: lxor
      // 08f: invokedynamic d (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 097: athrow
      // 098: invokestatic me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 09b: athrow
      // 09c: aload 7
      // 09e: ifnonnull 0bb
      // 0a1: new java/lang/NullPointerException
      // 0a4: dup
      // 0a5: sipush 13869
      // 0a8: ldc2_w 4443862970028602900
      // 0ab: lload 10
      // 0ad: lxor
      // 0ae: invokedynamic d (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 0b6: athrow
      // 0b7: invokestatic me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0ba: athrow
      // 0bb: aload 8
      // 0bd: ifnonnull 0da
      // 0c0: new java/lang/NullPointerException
      // 0c3: dup
      // 0c4: sipush 9147
      // 0c7: ldc2_w 5080899902797357957
      // 0ca: lload 10
      // 0cc: lxor
      // 0cd: invokedynamic d (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 0d5: athrow
      // 0d6: invokestatic me/rerere/matrix/C__/C_2a_151.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0d9: athrow
      // 0da: aload 0
      // 0db: aload 1
      // 0dc: putfield me/rerere/matrix/C__/C_2a_151.fd_1_495 Lorg/bukkit/entity/Player;
      // 0df: aload 0
      // 0e0: aload 2
      // 0e1: putfield me/rerere/matrix/C__/C_2a_151.fd_4_497 Lorg/bukkit/entity/LivingEntity;
      // 0e4: aload 0
      // 0e5: aload 3
      // 0e6: putfield me/rerere/matrix/C__/C_2a_151.fd_5_494 Ljava/util/List;
      // 0e9: aload 0
      // 0ea: aload 4
      // 0ec: putfield me/rerere/matrix/C__/C_2a_151.fd_0_499 Ljava/util/List;
      // 0ef: aload 0
      // 0f0: iload 5
      // 0f2: putfield me/rerere/matrix/C__/C_2a_151.fd_9_496 I
      // 0f5: aload 0
      // 0f6: iload 6
      // 0f8: putfield me/rerere/matrix/C__/C_2a_151.fd_2_502 I
      // 0fb: aload 0
      // 0fc: aload 7
      // 0fe: putfield me/rerere/matrix/C__/C_2a_151.fd_6_500 Lorg/bukkit/Location;
      // 101: aload 0
      // 102: aload 8
      // 104: putfield me/rerere/matrix/C__/C_2a_151.fd_8_501 Ljava/lang/String;
      // 107: aload 0
      // 108: iload 9
      // 10a: putfield me/rerere/matrix/C__/C_2a_151.fd_3_498 Z
      // 10d: return
      // try (11 -> 21): 21 java/lang/NullPointerException
      // try (24 -> 34): 34 java/lang/NullPointerException
      // try (36 -> 40): 41 java/lang/NullPointerException
      // try (39 -> 52): 52 java/lang/NullPointerException
      // try (55 -> 65): 65 java/lang/NullPointerException
      // try (67 -> 78): 78 java/lang/NullPointerException
      // try (80 -> 91): 91 java/lang/NullPointerException
   }

   @NotNull
   public String m_6_R5(Object[] var1) {
      return this.fd_8_501;
   }

   @NotNull
   public List m_2_R4(Object[] var1) {
      return this.fd_5_494;
   }

   public boolean m_2_R5(Object[] var1) {
      return this.fd_3_498;
   }

   public Player m_2_R6(Object[] var1) {
      return this.fd_1_495;
   }

   public void m_6_R6(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.fd_9_496 = var2;
   }

   public void m_0_R2(Object[] var1) {
      List var2 = (List)var1[0];
      this.fd_0_499 = var2;
   }

   @NotNull
   public LivingEntity m_6_R7(Object[] var1) {
      return this.fd_4_497;
   }

   public static void m_6_1377(int[] var0) {
      fd_7_503 = var0;
   }

   public static int[] m_6_1378() {
      return fd_7_503;
   }

   static {
      m_6_1377(null);
      long var0 = a ^ 91647186631724L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "TJjÜ·8ÙÎ«D¸MÜéÔûÂ\u0017I\u0005±¶*mÍO\u001aYty\u0087\u008bðn\u0092\u000f\\íÜ\u0084lXÅ\u0005¸\u001b\u0081ôx\u0018»\u0098ã1B\u008c)p\t²Ëà®ý|3\t\u0003\u0099\u001f\u0006v@¦\u0006îcè#\u009c¿\u0086ÎÃdØ\u001b8I-\u0094sDy2\u009f4³Ië y¸ûÉæÓ¨ñ§U@¾`lÓ\u001b\u0012\u008fl&Z\f\u0096ìb\u008eá'\u0094û\u0002¹¯a\u008bkP#\u0084¦\u0095\u0011ôfk\u0085\u00ad\u008b\u009fÁ\u0011\n¤Ç÷Ñ$ñ\u0090¾éRI;kÃëÑ\u008e®sL\u0091Á©çÇtGµé5)\u0094TÃºá4|\u0019øO?\u0097Æô\u0088\u001c|í^\u009aáX[«\u009d\u0089¶\u0096CÍ\u0006=\u0015\u009dHÈ¿\u001bµºé\u0085\u00876ì£ß\u009d\u0002\u001emw$n\u0098¨[ø\rÅ\u0086\u0095\u0083a[·²@F±2©0Í¡\u008b]>.Öû\u0000+Ð'·RC-·)\u0003 \u0098/¤\u0087\u0018þR\t?\u001fß\u001cAh";
      int var8 = "TJjÜ·8ÙÎ«D¸MÜéÔûÂ\u0017I\u0005±¶*mÍO\u001aYty\u0087\u008bðn\u0092\u000f\\íÜ\u0084lXÅ\u0005¸\u001b\u0081ôx\u0018»\u0098ã1B\u008c)p\t²Ëà®ý|3\t\u0003\u0099\u001f\u0006v@¦\u0006îcè#\u009c¿\u0086ÎÃdØ\u001b8I-\u0094sDy2\u009f4³Ië y¸ûÉæÓ¨ñ§U@¾`lÓ\u001b\u0012\u008fl&Z\f\u0096ìb\u008eá'\u0094û\u0002¹¯a\u008bkP#\u0084¦\u0095\u0011ôfk\u0085\u00ad\u008b\u009fÁ\u0011\n¤Ç÷Ñ$ñ\u0090¾éRI;kÃëÑ\u008e®sL\u0091Á©çÇtGµé5)\u0094TÃºá4|\u0019øO?\u0097Æô\u0088\u001c|í^\u009aáX[«\u009d\u0089¶\u0096CÍ\u0006=\u0015\u009dHÈ¿\u001bµºé\u0085\u00876ì£ß\u009d\u0002\u001emw$n\u0098¨[ø\rÅ\u0086\u0095\u0083a[·²@F±2©0Í¡\u008b]>.Öû\u0000+Ð'·RC-·)\u0003 \u0098/¤\u0087\u0018þR\t?\u001fß\u001cAh"
         .length();
      char var5 = 'H';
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
                     c = new String[6];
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

                  var6 = "7$üa÷XËï®\u0018Xª\u0004oÌ\u0086K`×[\u001fDý\u009c#úÏ_~ÿ8TÿM\u0083ä{ù¢£eÇ¹áÓÙ\u0006Be2\u007f\u0087ñ`V6HY\u0096¬¤M\u001eAPxãUo#Ææ=çíµÕ{&\u0002a\u0004xßÀ½Ú]N±â{\u009c\u0081=Ï\u001c6=ù£ØêA\u0094y\u008d[Vå\u0092³-\u0005\u008d\t\u0004Ôî1¥ê¹\u0097\u0019ª2®õ§\u00018\u000fqtsºiÂ·-ÎÍçZ";
                  var8 = "7$üa÷XËï®\u0018Xª\u0004oÌ\u0086K`×[\u001fDý\u009c#úÏ_~ÿ8TÿM\u0083ä{ù¢£eÇ¹áÓÙ\u0006Be2\u007f\u0087ñ`V6HY\u0096¬¤M\u001eAPxãUo#Ææ=çíµÕ{&\u0002a\u0004xßÀ½Ú]N±â{\u009c\u0081=Ï\u001c6=ù£ØêA\u0094y\u008d[Vå\u0092³-\u0005\u008d\t\u0004Ôî1¥ê¹\u0097\u0019ª2®õ§\u00018\u000fqtsºiÂ·-ÎÍçZ"
                     .length();
                  var5 = '@';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static NullPointerException a(NullPointerException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12705;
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
            throw new RuntimeException("me/rerere/matrix/_/2a", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2a" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
