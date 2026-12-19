package me.rerere.matrix._;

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
import me.rerere.matrix.C__.C_1E_75;
import me.rerere.matrix.C__.C_6v_302;
import me.rerere.matrix.C__.C_9_309;
import me.rerere.matrix.misc.compatibility.FoliaSupport;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.kotlin.sequences.SequencesKt;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;

public final class qn implements Listener {
   @NotNull
   private final Map fd_6_1644;
   @NotNull
   private static final List fd_0_1645;
   @NotNull
   public static final C_1E_75 fd_4_1646;
   private static boolean fd_2_1647;
   private static final long a = aq.a(7440579473160863685L, 7168253153451480762L, MethodHandles.lookup().lookupClass()).a(275743618600030L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Long[] f;
   private static final Map g;

   @EventHandler
   public final void m_6_3361(@NotNull PlayerJoinEvent var1) {
      this.h(var1.getPlayer());
   }

   public qn() {
      long var1 = a ^ 90891219234003L;
      super();
      this.fd_6_1644 = new HashMap();
      Bukkit.getPluginManager().registerEvents(this, (Plugin)Matrix.damage.h());
      FoliaSupport.INSTANCE
         .runTaskTimerAsync(new C_6v_302(this), b(16002, 800646792719380200L ^ var1), hi.fd_6J_1376 * b(23586, 4364410291413535817L ^ var1));
   }

   public final void h(@NotNull Player param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/_/qn.a J
      // 003: ldc2_w 29952451429303
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 63503665548211
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 014: istore 6
      // 016: aload 0
      // 017: getfield me/rerere/matrix/_/qn.fd_6_1644 Ljava/util/Map;
      // 01a: aload 1
      // 01b: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 020: iload 6
      // 022: ifeq 065
      // 025: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 02a: ifne 05b
      // 02d: goto 034
      // 030: invokestatic me/rerere/matrix/_/qn.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 033: athrow
      // 034: aload 0
      // 035: getfield me/rerere/matrix/_/qn.fd_6_1644 Ljava/util/Map;
      // 038: aload 1
      // 039: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 03e: new me/rerere/matrix/C__/C_9_309
      // 041: dup
      // 042: aload 1
      // 043: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 048: aconst_null
      // 049: bipush 2
      // 04a: aconst_null
      // 04b: invokespecial me/rerere/matrix/C__/C_9_309.<init> (Ljava/util/UUID;Ljava/util/Map;ILme/rerere/matrix/thirdparty/kotlin/jvm/internal/DefaultConstructorMarker;)V
      // 04e: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 053: pop
      // 054: goto 05b
      // 057: invokestatic me/rerere/matrix/_/qn.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 05a: athrow
      // 05b: aload 0
      // 05c: getfield me/rerere/matrix/_/qn.fd_6_1644 Ljava/util/Map;
      // 05f: aload 1
      // 060: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 065: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 06a: checkcast me/rerere/matrix/C__/C_9_309
      // 06d: astore 7
      // 06f: getstatic me/rerere/matrix/_/qn.fd_0_1645 Ljava/util/List;
      // 072: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 077: astore 8
      // 079: aload 8
      // 07b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 080: ifeq 108
      // 083: aload 8
      // 085: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 08a: checkcast java/lang/String
      // 08d: astore 9
      // 08f: aload 7
      // 091: dup
      // 092: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 095: aload 9
      // 097: aload 1
      // 098: aload 9
      // 09a: invokeinterface org/bukkit/entity/Player.hasPermission (Ljava/lang/String;)Z 2
      // 09f: invokevirtual me/rerere/matrix/C__/C_9_309.m_6_2454 (Ljava/lang/String;Z)V
      // 0a2: aload 9
      // 0a4: sipush 15264
      // 0a7: ldc2_w 286621416562190012
      // 0aa: lload 2
      // 0ab: lxor
      // 0ac: invokedynamic j (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/qn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: bipush 1
      // 0b2: invokestatic me/rerere/matrix/thirdparty/kotlin/text/StringsKt.equals (Ljava/lang/String;Ljava/lang/String;Z)Z
      // 0b5: iload 6
      // 0b7: ifeq 080
      // 0ba: ifeq 079
      // 0bd: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 0c0: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 0c3: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 0c6: aload 1
      // 0c7: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 0cc: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 0cf: astore 10
      // 0d1: iload 6
      // 0d3: ifeq 103
      // 0d6: aload 10
      // 0d8: dup
      // 0d9: ifnull 102
      // 0dc: goto 0e3
      // 0df: invokestatic me/rerere/matrix/_/qn.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 0e2: athrow
      // 0e3: aload 7
      // 0e5: lload 4
      // 0e7: aload 9
      // 0e9: invokevirtual me/rerere/matrix/C__/C_9_309.m_6_2452 (JLjava/lang/String;)Z
      // 0ec: bipush 1
      // 0ed: anewarray 4
      // 0f0: dup_x1
      // 0f1: swap
      // 0f2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0f5: bipush 0
      // 0f6: swap
      // 0f7: aastore
      // 0f8: invokevirtual me/rerere/matrix/_/mk.m_7_3165 ([Ljava/lang/Object;)V
      // 0fb: goto 079
      // 0fe: invokestatic me/rerere/matrix/_/qn.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 101: athrow
      // 102: pop
      // 103: iload 6
      // 105: ifne 079
      // 108: bipush 0
      // 109: anewarray 4
      // 10c: invokestatic me/rerere/matrix/_/jv.m_6_R1 ([Ljava/lang/Object;)Lme/rerere/matrix/thirdparty/kotlin/enums/EnumEntries;
      // 10f: checkcast java/lang/Iterable
      // 112: astore 8
      // 114: bipush 0
      // 115: istore 9
      // 117: aload 8
      // 119: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 11e: astore 10
      // 120: aload 10
      // 122: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 127: ifeq 20b
      // 12a: aload 10
      // 12c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 131: astore 11
      // 133: aload 11
      // 135: checkcast me/rerere/matrix/_/jv
      // 138: astore 12
      // 13a: bipush 0
      // 13b: istore 13
      // 13d: aload 1
      // 13e: aload 12
      // 140: invokevirtual me/rerere/matrix/_/jv.name ()Ljava/lang/String;
      // 143: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 146: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 149: dup
      // 14a: sipush 25769
      // 14d: ldc2_w 4309012147168688566
      // 150: lload 2
      // 151: lxor
      // 152: invokedynamic j (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/qn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 15a: bipush 1
      // 15b: anewarray 4
      // 15e: dup_x1
      // 15f: swap
      // 160: bipush 0
      // 161: swap
      // 162: aastore
      // 163: invokestatic me/rerere/matrix/_/qn.m_6_R1 ([Ljava/lang/Object;)Ljava/lang/String;
      // 166: invokeinterface org/bukkit/entity/Player.hasPermission (Ljava/lang/String;)Z 2
      // 16b: istore 14
      // 16d: getstatic me/rerere/matrix/Matrix.damage Lme/rerere/matrix/_/vx;
      // 170: invokevirtual me/rerere/matrix/_/vx.h ()Lme/rerere/matrix/Matrix;
      // 173: invokevirtual me/rerere/matrix/Matrix.m_h_R5 ()Lme/rerere/matrix/_/uk;
      // 176: aload 1
      // 177: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 17c: invokevirtual me/rerere/matrix/_/uk.h (Ljava/util/UUID;)Lme/rerere/matrix/_/mk;
      // 17f: astore 15
      // 181: iload 6
      // 183: ifeq 20c
      // 186: aload 15
      // 188: iload 6
      // 18a: ifeq 1a0
      // 18d: goto 194
      // 190: invokestatic me/rerere/matrix/_/qn.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 193: athrow
      // 194: ifnull 1c9
      // 197: goto 19e
      // 19a: invokestatic me/rerere/matrix/_/qn.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 19d: athrow
      // 19e: aload 15
      // 1a0: bipush 0
      // 1a1: anewarray 4
      // 1a4: invokevirtual me/rerere/matrix/_/mk.m_6_R1 ([Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
      // 1a7: astore 16
      // 1a9: aload 16
      // 1ab: ifnull 1c9
      // 1ae: iload 14
      // 1b0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b3: astore 17
      // 1b5: aload 16
      // 1b7: checkcast java/util/Map
      // 1ba: aload 12
      // 1bc: aload 17
      // 1be: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1c3: pop
      // 1c4: iload 6
      // 1c6: ifne 1d1
      // 1c9: nop
      // 1ca: goto 1d1
      // 1cd: invokestatic me/rerere/matrix/_/qn.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1d0: athrow
      // 1d1: aload 7
      // 1d3: dup
      // 1d4: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 1d7: aload 12
      // 1d9: invokevirtual me/rerere/matrix/_/jv.name ()Ljava/lang/String;
      // 1dc: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 1df: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 1e2: dup
      // 1e3: sipush 14208
      // 1e6: ldc2_w 3646480468492446365
      // 1e9: lload 2
      // 1ea: lxor
      // 1eb: invokedynamic j (IJ)Ljava/lang/String; bsm=me/rerere/matrix/_/qn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 1f3: bipush 1
      // 1f4: anewarray 4
      // 1f7: dup_x1
      // 1f8: swap
      // 1f9: bipush 0
      // 1fa: swap
      // 1fb: aastore
      // 1fc: invokestatic me/rerere/matrix/_/qn.m_6_R1 ([Ljava/lang/Object;)Ljava/lang/String;
      // 1ff: iload 14
      // 201: invokevirtual me/rerere/matrix/C__/C_9_309.m_6_2454 (Ljava/lang/String;Z)V
      // 204: nop
      // 205: nop
      // 206: iload 6
      // 208: ifne 120
      // 20b: nop
      // 20c: return
      // try (12 -> 20): 21 me/rerere/matrix/_/ls
      // try (18 -> 37): 38 me/rerere/matrix/_/ls
      // try (83 -> 88): 89 me/rerere/matrix/_/ls
      // try (85 -> 105): 105 me/rerere/matrix/_/ls
      // try (160 -> 165): 166 me/rerere/matrix/_/ls
      // try (162 -> 169): 170 me/rerere/matrix/_/ls
      // try (182 -> 191): 192 me/rerere/matrix/_/ls
   }

   public final void m_6_R0(Object[] var1) {
      long var2 = a ^ 9925118833275L;
      Iterable var5 = Bukkit.getOnlinePlayers();
      int var10000 = sb.m_6_3533();
      boolean var6 = false;
      int var4 = var10000;

      for (Object var8 : var5) {
         Player var9 = (Player)var8;
         boolean var10 = false;

         try {
            this.h(var9);
            if (var4 == 0 && var4 == 0) {
               continue;
            }
            break;
         } catch (ls var11) {
            throw a(var11);
         }
      }
   }

   public static final boolean m_2_3364(@NotNull Player var0, @NotNull String var1) {
      return fd_4_1646.m_6_673(var0, var1);
   }

   static {
      long var11 = a ^ 102172238863043L;
      m_6_3367(true);
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[4];
      int var18 = 0;
      String var17 = "\u001cJ0È´Ã|gQbgà\u0016Îb\u0010q]\u0002\u0085üI¨dØM]F\u0019\\\u0095\u00050\tì\u009fhö\u009cA ÒxÇõO´¶'J8\u0089\u0001\u0084\u000e@I\u0087:Æ)ÚböT\u0018'\u0018âäqjz";
      int var19 = "\u001cJ0È´Ã|gQbgà\u0016Îb\u0010q]\u0002\u0085üI¨dØM]F\u0019\\\u0095\u00050\tì\u009fhö\u009cA ÒxÇõO´¶'J8\u0089\u0001\u0084\u000e@I\u0087:Æ)ÚböT\u0018'\u0018âäqjz"
         .length();
      char var16 = '(';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[4];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u0010\u008b\u000bR\u0088ß]O°wÎúºþøC";
                     int var5 = "\u0010\u008b\u000bR\u0088ß]O°wÎúºþøC".length();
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Long[2];
                     fd_4_1646 = new C_1E_75(null);
                     fd_0_1645 = SequencesKt.toList(
                        SequencesKt.map(CollectionsKt.asSequence(Matrix.damage.h().getDescription().getPermissions()), var0x -> var0x.getName())
                     );
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "èN¿\u007fßìæ\u0097{*\u0093\u0004Ì\u0003\u00adA¼\u0099@Ûv\bÖ\u0000\u008e¾¿\u009cºY|\u0083_ÃT\u008bmÓ£Î\u0018\u0001\u0093æÓ¿?Ú¦\u008c\u0004\u0019Tr\tÔ¦ wò\u008a\u001c©}G";
                  var19 = "èN¿\u007fßìæ\u0097{*\u0093\u0004Ì\u0003\u00adA¼\u0099@Ûv\bÖ\u0000\u008e¾¿\u009cºY|\u0083_ÃT\u008bmÓ£Î\u0018\u0001\u0093æÓ¿?Ú¦\u008c\u0004\u0019Tr\tÔ¦ wò\u008a\u001c©}G"
                     .length();
                  var16 = '(';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public final void m_6_3365(@NotNull PlayerQuitEvent var1) {
      this.fd_6_1644.remove(var1.getPlayer().getUniqueId());
   }

   public final boolean m_6_3366(@NotNull Player var1, @NotNull String var2) {
      long var3 = a ^ 83788988577863L;
      long var5 = var3 ^ 121809109348419L;
      C_9_309 var7 = (C_9_309)this.fd_6_1644.get(var1.getUniqueId());
      Intrinsics.checkNotNull(var7);
      return var7.m_6_2452(var5, var2);
   }

   public static void m_6_3367(boolean var0) {
      fd_2_1647 = var0;
   }

   public static boolean m_6_3368() {
      return fd_2_1647;
   }

   public static boolean m_2_3369() {
      boolean var0 = m_6_3368();

      try {
         return !var0;
      } catch (ls var1) {
         throw a(var1);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13038;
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
            throw new RuntimeException("me/rerere/matrix/_/qn", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/qn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20733;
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
            throw new RuntimeException("me/rerere/matrix/_/qn", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/qn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
