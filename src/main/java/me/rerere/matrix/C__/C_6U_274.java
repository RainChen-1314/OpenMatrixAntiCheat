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
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.uj;
import me.rerere.matrix._.uk;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

public class C_6U_274 implements Runnable {
   private int fd_5_1056;
   @NotNull
   private final String fd_1_1057;
   @NotNull
   private final uj fd_9_1058;
   @NotNull
   private final jv fd_4_1059;
   @NotNull
   private final Player fd_3_1060;
   @NotNull
   private final uk fd_0_1061;
   @NotNull
   private final Map fd_6_1062;
   @NotNull
   private final mk fd_8_1063;
   @NotNull
   private final String fd_2_1064;
   private static int[] fd_7_1065;
   private static final long a = aq.a(-8927332740029054177L, -5487902752471224373L, MethodHandles.lookup().lookupClass()).a(133447410326838L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public int m_6_R0(Object[] var1) {
      return this.fd_5_1056;
   }

   @Override
   public void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_6U_274.a J
      // 003: ldc2_w 136626329977455
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 32144642889124
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 61762052399672
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 37862650374079
      // 01a: lxor
      // 01b: lstore 7
      // 01d: pop2
      // 01e: aload 0
      // 01f: getfield me/rerere/matrix/C__/C_6U_274.fd_3_1060 Lorg/bukkit/entity/Player;
      // 022: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 027: astore 10
      // 029: aload 0
      // 02a: getfield me/rerere/matrix/C__/C_6U_274.fd_4_1059 Lme/rerere/matrix/_/jv;
      // 02d: invokevirtual me/rerere/matrix/_/jv.m_h_R2 ()Ljava/lang/String;
      // 030: astore 11
      // 032: aload 0
      // 033: getfield me/rerere/matrix/C__/C_6U_274.fd_3_1060 Lorg/bukkit/entity/Player;
      // 036: invokestatic me/rerere/matrix/_/ha.h (Lorg/bukkit/entity/Player;)I
      // 039: istore 12
      // 03b: invokestatic me/rerere/matrix/_/va.h ()D
      // 03e: bipush 2
      // 03f: invokestatic me/rerere/matrix/_/cj.h (DI)D
      // 042: dstore 13
      // 044: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 047: aload 0
      // 048: getfield me/rerere/matrix/C__/C_6U_274.fd_5_1056 I
      // 04b: aload 0
      // 04c: getfield me/rerere/matrix/C__/C_6U_274.fd_9_1058 Lme/rerere/matrix/_/uj;
      // 04f: aload 0
      // 050: getfield me/rerere/matrix/C__/C_6U_274.fd_4_1059 Lme/rerere/matrix/_/jv;
      // 053: invokevirtual me/rerere/matrix/_/uj.h (Lme/rerere/matrix/_/jv;)I
      // 056: iadd
      // 057: istore 15
      // 059: istore 9
      // 05b: aload 0
      // 05c: getfield me/rerere/matrix/C__/C_6U_274.fd_6_1062 Ljava/util/Map;
      // 05f: lload 3
      // 060: invokestatic me/rerere/matrix/_/km.m_6_3018 (Ljava/util/Map;J)Ljava/lang/String;
      // 063: astore 16
      // 065: getstatic me/rerere/matrix/_/al.fd_6i_1153 Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection;
      // 068: iload 9
      // 06a: ifne 07a
      // 06d: ifnull 08a
      // 070: goto 077
      // 073: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 076: athrow
      // 077: getstatic me/rerere/matrix/_/al.fd_6i_1153 Lme/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection;
      // 07a: aload 0
      // 07b: getfield me/rerere/matrix/C__/C_6U_274.fd_2_1064 Ljava/lang/String;
      // 07e: aload 0
      // 07f: getfield me/rerere/matrix/C__/C_6U_274.fd_2_1064 Ljava/lang/String;
      // 082: invokeinterface me/rerere/matrix/thirdparty/org/simpleyaml/configuration/ConfigurationSection.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 087: goto 08e
      // 08a: aload 0
      // 08b: getfield me/rerere/matrix/C__/C_6U_274.fd_2_1064 Ljava/lang/String;
      // 08e: astore 17
      // 090: getstatic me/rerere/matrix/_/al.health Ljava/lang/String;
      // 093: lload 5
      // 095: invokestatic me/rerere/matrix/C__/C_4c_218.m_6_1866 (Ljava/lang/String;J)Ljava/lang/String;
      // 098: sipush 8621
      // 09b: ldc2_w 2575499170924467463
      // 09e: lload 1
      // 09f: lxor
      // 0a0: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: aload 10
      // 0a7: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0aa: sipush 22754
      // 0ad: ldc2_w 714504659314666563
      // 0b0: lload 1
      // 0b1: lxor
      // 0b2: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: aload 11
      // 0b9: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0bc: sipush 10677
      // 0bf: ldc2_w 1698167227212602651
      // 0c2: lload 1
      // 0c3: lxor
      // 0c4: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 0
      // 0ca: getfield me/rerere/matrix/C__/C_6U_274.fd_1_1057 Ljava/lang/String;
      // 0cd: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0d0: sipush 12528
      // 0d3: ldc2_w 6683425468201108555
      // 0d6: lload 1
      // 0d7: lxor
      // 0d8: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: aload 16
      // 0df: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0e2: sipush 26546
      // 0e5: ldc2_w 4677279957330678545
      // 0e8: lload 1
      // 0e9: lxor
      // 0ea: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: aload 0
      // 0f0: getfield me/rerere/matrix/C__/C_6U_274.fd_5_1056 I
      // 0f3: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 0f6: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0f9: sipush 12672
      // 0fc: ldc2_w 4322683288984225067
      // 0ff: lload 1
      // 100: lxor
      // 101: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: iload 15
      // 108: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 10b: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 10e: sipush 22300
      // 111: ldc2_w 622975367672128433
      // 114: lload 1
      // 115: lxor
      // 116: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: iload 12
      // 11d: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 120: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 123: sipush 26858
      // 126: ldc2_w 3278156473140763714
      // 129: lload 1
      // 12a: lxor
      // 12b: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: dload 13
      // 132: invokestatic java/lang/String.valueOf (D)Ljava/lang/String;
      // 135: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 138: sipush 17031
      // 13b: ldc2_w 6562096378352399912
      // 13e: lload 1
      // 13f: lxor
      // 140: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: aload 0
      // 146: getfield me/rerere/matrix/C__/C_6U_274.fd_2_1064 Ljava/lang/String;
      // 149: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 14c: sipush 28762
      // 14f: ldc2_w 3348306466282292474
      // 152: lload 1
      // 153: lxor
      // 154: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: aload 17
      // 15b: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 15e: sipush 5495
      // 161: ldc2_w 4825822516839358931
      // 164: lload 1
      // 165: lxor
      // 166: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aload 0
      // 16c: getfield me/rerere/matrix/C__/C_6U_274.fd_8_1063 Lme/rerere/matrix/_/mk;
      // 16f: invokevirtual me/rerere/matrix/_/mk.m_h_R17 ()Lme/rerere/matrix/_/n;
      // 172: invokevirtual me/rerere/matrix/_/n.h ()Ljava/lang/String;
      // 175: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 178: astore 18
      // 17a: invokestatic me/rerere/matrix/Matrix.m_x_R1 ()Z
      // 17d: ifeq 18c
      // 180: aload 18
      // 182: invokestatic me/rerere/matrix/Matrix.h (Ljava/lang/String;)V
      // 185: goto 18c
      // 188: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 18b: athrow
      // 18c: aload 0
      // 18d: getfield me/rerere/matrix/C__/C_6U_274.fd_0_1061 Lme/rerere/matrix/_/uk;
      // 190: invokevirtual me/rerere/matrix/_/uk.h ()Ljava/util/Map;
      // 193: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 198: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 19d: astore 19
      // 19f: aload 19
      // 1a1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1a6: ifeq 25a
      // 1a9: aload 19
      // 1ab: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1b0: checkcast me/rerere/matrix/_/mk
      // 1b3: astore 20
      // 1b5: aload 20
      // 1b7: iload 9
      // 1b9: ifne 1d7
      // 1bc: invokevirtual me/rerere/matrix/_/mk.m_t_R0 ()Z
      // 1bf: iload 9
      // 1c1: ifne 25d
      // 1c4: goto 1cb
      // 1c7: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1ca: athrow
      // 1cb: ifeq 255
      // 1ce: goto 1d5
      // 1d1: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1d4: athrow
      // 1d5: aload 20
      // 1d7: iload 9
      // 1d9: ifne 234
      // 1dc: invokevirtual me/rerere/matrix/_/mk.m_h_R3 ()Ljava/util/UUID;
      // 1df: ifnull 22b
      // 1e2: goto 1e9
      // 1e5: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1e8: athrow
      // 1e9: aload 20
      // 1eb: invokevirtual me/rerere/matrix/_/mk.m_h_R3 ()Ljava/util/UUID;
      // 1ee: iload 9
      // 1f0: ifne 220
      // 1f3: goto 1fa
      // 1f6: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 1f9: athrow
      // 1fa: ifnull 255
      // 1fd: goto 204
      // 200: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 203: athrow
      // 204: aload 0
      // 205: getfield me/rerere/matrix/C__/C_6U_274.fd_3_1060 Lorg/bukkit/entity/Player;
      // 208: iload 9
      // 20a: ifne 237
      // 20d: goto 214
      // 210: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 213: athrow
      // 214: invokeinterface org/bukkit/entity/Player.getUniqueId ()Ljava/util/UUID; 1
      // 219: goto 220
      // 21c: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 21f: athrow
      // 220: aload 20
      // 222: invokevirtual me/rerere/matrix/_/mk.m_h_R3 ()Ljava/util/UUID;
      // 225: invokevirtual java/util/UUID.equals (Ljava/lang/Object;)Z
      // 228: ifeq 255
      // 22b: aload 20
      // 22d: goto 234
      // 230: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 233: athrow
      // 234: invokevirtual me/rerere/matrix/_/mk.z ()Lorg/bukkit/entity/Player;
      // 237: lload 7
      // 239: aload 18
      // 23b: bipush 2
      // 23c: anewarray 4
      // 23f: dup_x1
      // 240: swap
      // 241: bipush 1
      // 242: swap
      // 243: aastore
      // 244: dup_x2
      // 245: dup_x2
      // 246: pop
      // 247: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24a: bipush 0
      // 24b: swap
      // 24c: aastore
      // 24d: invokestatic me/rerere/matrix/C__/C_6U_274.m_0_2233 ([Ljava/lang/Object;)Ljava/lang/String;
      // 250: invokeinterface org/bukkit/entity/Player.sendMessage (Ljava/lang/String;)V 2
      // 255: iload 9
      // 257: ifeq 19f
      // 25a: getstatic me/rerere/matrix/_/hi.priority Z
      // 25d: ifeq 277
      // 260: invokestatic me/rerere/matrix/Matrix.m_x_R0 ()Lme/rerere/matrix/Matrix;
      // 263: invokevirtual me/rerere/matrix/Matrix.m_h_R6 ()Lme/rerere/matrix/_/on;
      // 266: aload 18
      // 268: invokedynamic run (Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, me/rerere/matrix/C__/C_6U_274.m_6_2231 (Ljava/lang/String;)V, ()V ]
      // 26d: invokevirtual me/rerere/matrix/_/on.h (Ljava/lang/Runnable;)V
      // 270: goto 277
      // 273: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 276: athrow
      // 277: aload 0
      // 278: getfield me/rerere/matrix/C__/C_6U_274.fd_9_1058 Lme/rerere/matrix/_/uj;
      // 27b: aload 0
      // 27c: getfield me/rerere/matrix/C__/C_6U_274.fd_8_1063 Lme/rerere/matrix/_/mk;
      // 27f: aload 0
      // 280: getfield me/rerere/matrix/C__/C_6U_274.fd_4_1059 Lme/rerere/matrix/_/jv;
      // 283: aload 0
      // 284: getfield me/rerere/matrix/C__/C_6U_274.fd_5_1056 I
      // 287: aload 0
      // 288: getfield me/rerere/matrix/C__/C_6U_274.fd_2_1064 Ljava/lang/String;
      // 28b: aload 0
      // 28c: getfield me/rerere/matrix/C__/C_6U_274.fd_1_1057 Ljava/lang/String;
      // 28f: invokevirtual me/rerere/matrix/_/uj.h (Lme/rerere/matrix/_/mk;Lme/rerere/matrix/_/jv;ILjava/lang/String;Ljava/lang/String;)V
      // 292: return
      // try (50 -> 54): 55 java/lang/NullPointerException
      // try (158 -> 162): 163 java/lang/NullPointerException
      // try (178 -> 184): 185 java/lang/NullPointerException
      // try (181 -> 188): 189 java/lang/NullPointerException
      // try (192 -> 196): 197 java/lang/NullPointerException
      // try (194 -> 203): 204 java/lang/NullPointerException
      // try (199 -> 207): 208 java/lang/NullPointerException
      // try (206 -> 214): 215 java/lang/NullPointerException
      // try (210 -> 218): 219 java/lang/NullPointerException
      // try (221 -> 226): 227 java/lang/NullPointerException
      // try (251 -> 257): 258 java/lang/NullPointerException
   }

   @NotNull
   public uj m_6_R1(Object[] var1) {
      return this.fd_9_1058;
   }

   @NotNull
   public mk m_6_R2(Object[] var1) {
      return this.fd_8_1063;
   }

   @NotNull
   public Map m_6_R3(Object[] var1) {
      return this.fd_6_1062;
   }

   @NotNull
   public jv m_6_R4(Object[] var1) {
      return this.fd_4_1059;
   }

   @NotNull
   public Player m_6_R5(Object[] var1) {
      return this.fd_3_1060;
   }

   @NotNull
   public String m_2_2232(Object[] var1) {
      return this.fd_2_1064;
   }

   public C_6U_274(
      @NotNull Player param1,
      @NotNull jv param2,
      int param3,
      @NotNull String param4,
      @NotNull String param5,
      @NotNull Map param6,
      @NotNull mk param7,
      @NotNull uk param8,
      @NotNull uj param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic me/rerere/matrix/C__/C_6U_274.a J
      // 003: ldc2_w 14411372843658
      // 006: lxor
      // 007: lstore 10
      // 009: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 00c: istore 12
      // 00e: aload 0
      // 00f: invokespecial java/lang/Object.<init> ()V
      // 012: aload 1
      // 013: ifnonnull 02c
      // 016: new java/lang/NullPointerException
      // 019: dup
      // 01a: sipush 8196
      // 01d: ldc2_w 4491278757981635656
      // 020: lload 10
      // 022: lxor
      // 023: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 02b: athrow
      // 02c: aload 2
      // 02d: ifnonnull 04a
      // 030: new java/lang/NullPointerException
      // 033: dup
      // 034: sipush 11713
      // 037: ldc2_w 8809534187668818332
      // 03a: lload 10
      // 03c: lxor
      // 03d: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 045: athrow
      // 046: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 049: athrow
      // 04a: aload 4
      // 04c: iload 12
      // 04e: ifne 077
      // 051: ifnonnull 075
      // 054: goto 05b
      // 057: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 05a: athrow
      // 05b: new java/lang/NullPointerException
      // 05e: dup
      // 05f: sipush 28754
      // 062: ldc2_w 8757839342459524112
      // 065: lload 10
      // 067: lxor
      // 068: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 070: athrow
      // 071: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 074: athrow
      // 075: aload 5
      // 077: ifnonnull 094
      // 07a: new java/lang/NullPointerException
      // 07d: dup
      // 07e: sipush 9813
      // 081: ldc2_w 8115163656072479253
      // 084: lload 10
      // 086: lxor
      // 087: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 08f: athrow
      // 090: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 093: athrow
      // 094: aload 6
      // 096: ifnonnull 0b3
      // 099: new java/lang/NullPointerException
      // 09c: dup
      // 09d: sipush 27186
      // 0a0: ldc2_w 7569624334019202669
      // 0a3: lload 10
      // 0a5: lxor
      // 0a6: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 0ae: athrow
      // 0af: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0b2: athrow
      // 0b3: aload 7
      // 0b5: ifnonnull 0d2
      // 0b8: new java/lang/NullPointerException
      // 0bb: dup
      // 0bc: sipush 17320
      // 0bf: ldc2_w 5086465842899953643
      // 0c2: lload 10
      // 0c4: lxor
      // 0c5: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 0cd: athrow
      // 0ce: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0d1: athrow
      // 0d2: aload 8
      // 0d4: ifnonnull 0f1
      // 0d7: new java/lang/NullPointerException
      // 0da: dup
      // 0db: sipush 8697
      // 0de: ldc2_w 8702682706394695102
      // 0e1: lload 10
      // 0e3: lxor
      // 0e4: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 0ec: athrow
      // 0ed: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 0f0: athrow
      // 0f1: aload 9
      // 0f3: ifnonnull 110
      // 0f6: new java/lang/NullPointerException
      // 0f9: dup
      // 0fa: sipush 25754
      // 0fd: ldc2_w 36677162084663507
      // 100: lload 10
      // 102: lxor
      // 103: invokedynamic o (IJ)Ljava/lang/String; bsm=me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 10b: athrow
      // 10c: invokestatic me/rerere/matrix/C__/C_6U_274.a (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
      // 10f: athrow
      // 110: aload 0
      // 111: aload 1
      // 112: putfield me/rerere/matrix/C__/C_6U_274.fd_3_1060 Lorg/bukkit/entity/Player;
      // 115: aload 0
      // 116: aload 2
      // 117: putfield me/rerere/matrix/C__/C_6U_274.fd_4_1059 Lme/rerere/matrix/_/jv;
      // 11a: aload 0
      // 11b: iload 3
      // 11c: putfield me/rerere/matrix/C__/C_6U_274.fd_5_1056 I
      // 11f: aload 0
      // 120: aload 4
      // 122: putfield me/rerere/matrix/C__/C_6U_274.fd_2_1064 Ljava/lang/String;
      // 125: aload 0
      // 126: aload 5
      // 128: putfield me/rerere/matrix/C__/C_6U_274.fd_1_1057 Ljava/lang/String;
      // 12b: aload 0
      // 12c: aload 6
      // 12e: putfield me/rerere/matrix/C__/C_6U_274.fd_6_1062 Ljava/util/Map;
      // 131: aload 0
      // 132: aload 7
      // 134: putfield me/rerere/matrix/C__/C_6U_274.fd_8_1063 Lme/rerere/matrix/_/mk;
      // 137: aload 0
      // 138: aload 8
      // 13a: putfield me/rerere/matrix/C__/C_6U_274.fd_0_1061 Lme/rerere/matrix/_/uk;
      // 13d: aload 0
      // 13e: aload 9
      // 140: putfield me/rerere/matrix/C__/C_6U_274.fd_9_1058 Lme/rerere/matrix/_/uj;
      // 143: return
      // try (19 -> 30): 30 java/lang/NullPointerException
      // try (32 -> 36): 37 java/lang/NullPointerException
      // try (35 -> 48): 48 java/lang/NullPointerException
      // try (51 -> 61): 61 java/lang/NullPointerException
      // try (63 -> 74): 74 java/lang/NullPointerException
      // try (76 -> 87): 87 java/lang/NullPointerException
      // try (89 -> 100): 100 java/lang/NullPointerException
      // try (102 -> 113): 113 java/lang/NullPointerException
   }

   @NotNull
   public String m_6_R6(Object[] var1) {
      return this.fd_1_1057;
   }

   @NotNull
   public uk m_6_R7(Object[] var1) {
      return this.fd_0_1061;
   }

   public static void m_6_2234(int[] var0) {
      fd_7_1065 = var0;
   }

   public static int[] m_6_2235() {
      return fd_7_1065;
   }

   static {
      int[] var10000 = new int[3];
      m_6_2234(var10000);
      long var0 = a ^ 131157972074027L;
      Cipher var2;
      Cipher var13 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[20];
      int var7 = 0;
      String var6 = "\u0017/w\u0093\u0082 d;\t£QAQñÛ!º?í\t\u008e¬\u009e\u0099\u0085ÊÚe¯2#\u000f\b# wi\u0012\\ÜO ¤m\u0096÷\u0084\u001dFu5Vò:»¬\u0090JÖßj\u001eÂW\u00101ÉWE\u007fð\u007f\u0081wñVÉy\u001boì\u0010«<éV\r¯/ Ñ\u0097b\u001dJ\u009c¬Ä\u0018lçÇ¶¿Óß3\u001aÕÌ\u0019\u0000g¨P\u0019\u0003ùHpÒ¬£\u0010\u007f#´ \u0092D5ÕJ\u008e¦\u0005qauCXT\u0081\u008f6£II`\u0014¸P\u001el\u0016è/\u0007©\u009e\u0092Gã¶\u0087\u0092\u009a÷A£\u009aÜ\u0085òæÜ\u0087\u0013º\u0013ÍRÉà¾\u0090Bµì\u0003ü\\á \u0098mÖ»F¥_à\u001c\u00039±\rÐ\u0098N°\u0088tYq ûÆ\u000b\u0093Ý~2¬P\tX´2 \u0088Ð*\u0080-\u00ad~uáøÒoÕù\u0017²\u0002¹\u0090Ôz\u0010zk(=ßâð\u000fWÙ\u0018òSÏ(Jo\u0011Zý$·½Î\u008fÏx¤W{Vl;À\u0001\u0010\u0091§±\u0092í!¨ýz.\u000e/zKÏ\u008c(\u0013à\u0082\u008fs_¼mr'T¶®¦î¸\u001bc\u0004\u000eåÃ©®J|Ê$UJ\u001b¶}nØ4bªµK E*a\u009f%3+\u0095.Í½\u008az|9ÕW\u0016§\\µ®²¾ú\u0087ñI¡\u0000éUX\u008b\u0015º¨\u0080Üào>\u009bpJ\u0083Pö9\u0080\u0002/õc\u0093ç\u009dD4ô3u\u008d!UMÞ)ù\u00ad¡S\u0086«CÒ[VµOã\tÛ¿pN\u0084µ\u0011\u0019öø9d^Çeèò\u0085s\u0015DV\u0086vË}hq\u0016\u0089?0z\bß=RUóHh\u0092Ç}3ì\u0080f\u0005\u0002¢Ü\u0086\u0002L_Õ,©«Ú+\u0091ñYtJ\u0013ÏV\u0094¢\u0092<x}Ê4nÓúV\u0001nAüÜÒJ\u0086¹t\u0003×\\ã$\u009d4¡û\u0087\u000fìk\u0012Ú¢\b³Jm ¢âÔ\bß\u008fàê(ýEÍn\u0084ÞRd\u0091í\u009dê¹\u0086!âg\u0089\u0015)\u001d\u0092\u0002P¦>T=Ee\u00adz{{E÷ÑJ\u0090\u009d\u0086\u0092C¤|ä]\u0092üneo1i\u0001ç©Ìw\u007f\u0088;\u001e\u008f\u008eB\u009e ¯]\u0084rHw\u001c\u001cKÊAÈ©¥k}Õ·\u0010#E\u001eK\u0083ÅBµIüå,±ÐØ«~H?ÓÖ\b\rPß6ÀÅÛD\u0083¶îb\u0082`%\u0087\u0084m9\u0013>Åô\u001b\u008b!\u0083×MóÿâÇL°Ñîô\u0098öÌ°\u0013\u0017,\u0080\u0091ä\u0013\u008ep\u000eÄpRUÎç¸àÙ1\u0084gÙ\"F\u000e\u0010p?_Î,Å\u0002+±+À³9Éæ\u0017P¤éM@\u0092\u0001 ÞCád5\u0002`\u0089¸î@ìsú\u0000âG&¥\u0014ß\u0098+®S§ÉÖó\u001cÐì\u0019«w\"ò(ú\u00973Rõ¢\u0099\u001fKOæGí8D\u0089æ\u0099°\u0014É³×\u0093\u0089\u0094\u0013\u0082 +Â\u0085HI\u0089";
      int var8 = "\u0017/w\u0093\u0082 d;\t£QAQñÛ!º?í\t\u008e¬\u009e\u0099\u0085ÊÚe¯2#\u000f\b# wi\u0012\\ÜO ¤m\u0096÷\u0084\u001dFu5Vò:»¬\u0090JÖßj\u001eÂW\u00101ÉWE\u007fð\u007f\u0081wñVÉy\u001boì\u0010«<éV\r¯/ Ñ\u0097b\u001dJ\u009c¬Ä\u0018lçÇ¶¿Óß3\u001aÕÌ\u0019\u0000g¨P\u0019\u0003ùHpÒ¬£\u0010\u007f#´ \u0092D5ÕJ\u008e¦\u0005qauCXT\u0081\u008f6£II`\u0014¸P\u001el\u0016è/\u0007©\u009e\u0092Gã¶\u0087\u0092\u009a÷A£\u009aÜ\u0085òæÜ\u0087\u0013º\u0013ÍRÉà¾\u0090Bµì\u0003ü\\á \u0098mÖ»F¥_à\u001c\u00039±\rÐ\u0098N°\u0088tYq ûÆ\u000b\u0093Ý~2¬P\tX´2 \u0088Ð*\u0080-\u00ad~uáøÒoÕù\u0017²\u0002¹\u0090Ôz\u0010zk(=ßâð\u000fWÙ\u0018òSÏ(Jo\u0011Zý$·½Î\u008fÏx¤W{Vl;À\u0001\u0010\u0091§±\u0092í!¨ýz.\u000e/zKÏ\u008c(\u0013à\u0082\u008fs_¼mr'T¶®¦î¸\u001bc\u0004\u000eåÃ©®J|Ê$UJ\u001b¶}nØ4bªµK E*a\u009f%3+\u0095.Í½\u008az|9ÕW\u0016§\\µ®²¾ú\u0087ñI¡\u0000éUX\u008b\u0015º¨\u0080Üào>\u009bpJ\u0083Pö9\u0080\u0002/õc\u0093ç\u009dD4ô3u\u008d!UMÞ)ù\u00ad¡S\u0086«CÒ[VµOã\tÛ¿pN\u0084µ\u0011\u0019öø9d^Çeèò\u0085s\u0015DV\u0086vË}hq\u0016\u0089?0z\bß=RUóHh\u0092Ç}3ì\u0080f\u0005\u0002¢Ü\u0086\u0002L_Õ,©«Ú+\u0091ñYtJ\u0013ÏV\u0094¢\u0092<x}Ê4nÓúV\u0001nAüÜÒJ\u0086¹t\u0003×\\ã$\u009d4¡û\u0087\u000fìk\u0012Ú¢\b³Jm ¢âÔ\bß\u008fàê(ýEÍn\u0084ÞRd\u0091í\u009dê¹\u0086!âg\u0089\u0015)\u001d\u0092\u0002P¦>T=Ee\u00adz{{E÷ÑJ\u0090\u009d\u0086\u0092C¤|ä]\u0092üneo1i\u0001ç©Ìw\u007f\u0088;\u001e\u008f\u008eB\u009e ¯]\u0084rHw\u001c\u001cKÊAÈ©¥k}Õ·\u0010#E\u001eK\u0083ÅBµIüå,±ÐØ«~H?ÓÖ\b\rPß6ÀÅÛD\u0083¶îb\u0082`%\u0087\u0084m9\u0013>Åô\u001b\u008b!\u0083×MóÿâÇL°Ñîô\u0098öÌ°\u0013\u0017,\u0080\u0091ä\u0013\u008ep\u000eÄpRUÎç¸àÙ1\u0084gÙ\"F\u000e\u0010p?_Î,Å\u0002+±+À³9Éæ\u0017P¤éM@\u0092\u0001 ÞCád5\u0002`\u0089¸î@ìsú\u0000âG&¥\u0014ß\u0098+®S§ÉÖó\u001cÐì\u0019«w\"ò(ú\u00973Rõ¢\u0099\u001fKOæGí8D\u0089æ\u0099°\u0014É³×\u0093\u0089\u0094\u0013\u0082 +Â\u0085HI\u0089"
         .length();
      char var5 = '@';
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
                     c = new String[20];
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

                  var6 = "Ì\u0088\u0098A£5¼W\u0014\u0010²ñ\u009d\u009bÑ\t9ãD\\\u0016jÊw¶\u000fø+êên=@J%K\u009b\u008e\u0098AÉ\u0094\u0007e©\u007fß4\u0013¶ÈÙh<\u0088ê\u0014$Ú¾Ó\u008fÈ¤WþFú\u0003zØ\u0012\u0019\u00adqR\u0082÷\u0002ÙÂ³û(Û \u009eM¬/\u008a]A\u0094+\u0091ß";
                  var8 = "Ì\u0088\u0098A£5¼W\u0014\u0010²ñ\u009d\u009bÑ\t9ãD\\\u0016jÊw¶\u000fø+êên=@J%K\u009b\u008e\u0098AÉ\u0094\u0007e©\u007fß4\u0013¶ÈÙh<\u0088ê\u0014$Ú¾Ó\u008fÈ¤WþFú\u0003zØ\u0012\u0019\u00adqR\u0082÷\u0002ÙÂ³û(Û \u009eM¬/\u008a]A\u0094+\u0091ß"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var14 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30581;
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
            throw new RuntimeException("me/rerere/matrix/_/6U", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/6U" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
