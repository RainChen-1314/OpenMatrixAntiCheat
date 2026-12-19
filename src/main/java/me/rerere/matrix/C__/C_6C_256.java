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
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function0;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function3;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public final class C_6C_256 {
   @Nullable
   private Function3 fd_2_996;
   @Nullable
   private Function0 fd_6_997;
   private static Matrix[] fd_0_998;
   private static final long a = aq.a(-3079356426530157317L, -5569024557835681980L, MethodHandles.lookup().lookupClass()).a(15951760636222L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public final void m_6_2085(@NotNull Function0 var1) {
      this.fd_6_997 = var1;
   }

   @NotNull
   public final ItemStack m_6_2086(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/C__/C_6C_256.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: getfield me/rerere/matrix/C__/C_6C_256.fd_6_997 Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0;
      // 1b: iload 4
      // 1d: ifne 37
      // 20: dup
      // 21: ifnull 3e
      // 24: goto 2b
      // 27: invokestatic me/rerere/matrix/C__/C_6C_256.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2a: athrow
      // 2b: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
      // 30: goto 37
      // 33: invokestatic me/rerere/matrix/C__/C_6C_256.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 36: athrow
      // 37: checkcast org/bukkit/inventory/ItemStack
      // 3a: dup
      // 3b: ifnonnull 5b
      // 3e: pop
      // 3f: new java/lang/IllegalStateException
      // 42: dup
      // 43: sipush 14365
      // 46: ldc2_w 3659111604440352924
      // 49: lload 2
      // 4a: lxor
      // 4b: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6C_256.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 53: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 56: athrow
      // 57: invokestatic me/rerere/matrix/C__/C_6C_256.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 5a: athrow
      // 5b: areturn
      // try (14 -> 20): 21 java/lang/IllegalStateException
      // try (18 -> 24): 25 java/lang/IllegalStateException
      // try (27 -> 41): 41 java/lang/IllegalStateException
   }

   public final void m_6_2087(@NotNull Function3 var1) {
      this.fd_2_996 = var1;
   }

   public final void m_6_2088(@NotNull InventoryClickEvent param1, long param2, byte param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 2
      // 01: bipush 8
      // 03: lshl
      // 04: iload 4
      // 06: i2l
      // 07: bipush 56
      // 09: lshl
      // 0a: bipush 56
      // 0c: lushr
      // 0d: lor
      // 0e: getstatic me/rerere/matrix/C__/C_6C_256.a J
      // 11: lxor
      // 12: lstore 5
      // 14: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 17: istore 7
      // 19: aload 0
      // 1a: getfield me/rerere/matrix/C__/C_6C_256.fd_2_996 Lme/rerere/matrix/thirdparty/kotlin/jvm/functions/Function3;
      // 1d: iload 7
      // 1f: ifne 57
      // 22: dup
      // 23: ifnull 5b
      // 26: goto 2d
      // 29: invokestatic me/rerere/matrix/C__/C_6C_256.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2c: athrow
      // 2d: aload 0
      // 2e: aload 1
      // 2f: invokevirtual org/bukkit/event/inventory/InventoryClickEvent.getWhoClicked ()Lorg/bukkit/entity/HumanEntity;
      // 32: dup
      // 33: sipush 1791
      // 36: ldc2_w 1530158119550080851
      // 39: lload 5
      // 3b: lxor
      // 3c: invokedynamic g (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6C_256.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
      // 44: checkcast org/bukkit/entity/Player
      // 47: aload 1
      // 48: invokevirtual org/bukkit/event/inventory/InventoryClickEvent.getClick ()Lorg/bukkit/event/inventory/ClickType;
      // 4b: invokeinterface me/rerere/matrix/thirdparty/kotlin/jvm/functions/Function3.invoke (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 4
      // 50: goto 57
      // 53: invokestatic me/rerere/matrix/C__/C_6C_256.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 56: athrow
      // 57: pop
      // 58: goto 5c
      // 5b: pop
      // 5c: return
      // try (15 -> 21): 22 java/lang/IllegalStateException
      // try (19 -> 38): 39 java/lang/IllegalStateException
   }

   public static void m_6_2089(Matrix[] var0) {
      fd_0_998 = var0;
   }

   public static Matrix[] m_6_2090() {
      return fd_0_998;
   }

   static {
      Matrix[] var10000 = new Matrix[3];
      m_6_2089(var10000);
      long var0 = a ^ 76036951858807L;
      Cipher var2;
      Cipher var12 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var12.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "Q\tv\u008b²±\u0019>u\\\u00ad\u009dñ²ßªv9a\u0098\u0095É´~\u008cæQm(^'9h\u0095\u0002\u0094µ\u0019\u009dº×!sÆ¡ét\u0014!/[´ö)\u0087\tétþ³G\fäåævæë\u0015³ké²%Ó \f\u0085\u0097\u008c\u0085F\u008e\u0002 )U\u000f\u0099\u000e¸Z_\u000f½@å!w/\u0001Ý\u008a;[Ï9F¿c\u0012#¶(¬\u0090ãbâ+\u0018<ü?)é\u009e,ñ½è\u0012pÍáË&";
      int var8 = "Q\tv\u008b²±\u0019>u\\\u00ad\u009dñ²ßªv9a\u0098\u0095É´~\u008cæQm(^'9h\u0095\u0002\u0094µ\u0019\u009dº×!sÆ¡ét\u0014!/[´ö)\u0087\tétþ³G\fäåævæë\u0015³ké²%Ó \f\u0085\u0097\u008c\u0085F\u008e\u0002 )U\u000f\u0099\u000e¸Z_\u000f½@å!w/\u0001Ý\u008a;[Ï9F¿c\u0012#¶(¬\u0090ãbâ+\u0018<ü?)é\u009e,ñ½è\u0012pÍáË&"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var14 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var14;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16144;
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
            throw new RuntimeException("me/rerere/matrix/_/6C", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
