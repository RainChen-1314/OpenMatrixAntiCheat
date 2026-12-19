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
import me.rerere.matrix._.a_;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.kotlin.Lazy;
import me.rerere.matrix.thirdparty.kotlin.LazyKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.JvmInline;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.Inventory;

@JvmInline
public final class C_2m_163 implements C_0x_61 {
   @NotNull
   private static final Lazy fd_0_562;
   @NotNull
   private static final Lazy fd_6_563;
   @NotNull
   public static final C_6N_267 fd_5_564;
   @NotNull
   private final Object fd_4_565;
   @NotNull
   private static final Lazy fd_1_566;
   private static int[] fd_2_567;
   private static final long a = aq.a(-8291831119096443685L, 4739069539892341455L, MethodHandles.lookup().lookupClass()).a(87708277568210L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public Inventory m_6_R1(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 89147109489191L;
      return m_4_1503(new Object[]{this.fd_4_565, var4});
   }

   @NotNull
   public static Inventory m_0_R1(Object[] var0) {
      long var2 = (Long)var0[0];
      Object var1 = var0[1];
      var2 = a ^ var2;
      Object var10000 = C_6N_267.m_2_R0(new Object[]{fd_5_564}).invoke(var1);
      Intrinsics.checkNotNull(var10000, a(2949, 3549117187286574545L ^ var2));
      return (Inventory)var10000;
   }

   @NotNull
   public static Inventory m_4_1503(Object[] var0) {
      Object var3 = var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      Object var10000 = C_6N_267.m_0_2140(new Object[]{fd_5_564}).invoke(var3);
      Intrinsics.checkNotNull(var10000, a(24043, 8440441216212619720L ^ var1));
      return (Inventory)var10000;
   }

   @NotNull
   public static Object m_6_1507(@NotNull Object var0) {
      return var0;
   }

   public static boolean m_6_R3(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Object
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Object
      // 0e: astore 1
      // 0f: dup
      // 10: bipush 2
      // 11: aaload
      // 12: checkcast java/lang/Long
      // 15: invokevirtual java/lang/Long.longValue ()J
      // 18: lstore 3
      // 19: pop
      // 1a: getstatic me/rerere/matrix/C__/C_2m_163.a J
      // 1d: lload 3
      // 1e: lxor
      // 1f: lstore 3
      // 20: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 23: istore 5
      // 25: aload 1
      // 26: instanceof me/rerere/matrix/C__/C_2m_163
      // 29: iload 5
      // 2b: ifne 4e
      // 2e: ifne 3e
      // 31: goto 38
      // 34: invokestatic me/rerere/matrix/C__/C_2m_163.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 37: athrow
      // 38: bipush 0
      // 39: ireturn
      // 3a: invokestatic me/rerere/matrix/C__/C_2m_163.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3d: athrow
      // 3e: aload 1
      // 3f: checkcast me/rerere/matrix/C__/C_2m_163
      // 42: bipush 0
      // 43: anewarray 4
      // 46: invokevirtual me/rerere/matrix/C__/C_2m_163.m_6_R0 ([Ljava/lang/Object;)Ljava/lang/Object;
      // 49: aload 2
      // 4a: swap
      // 4b: invokestatic me/rerere/matrix/thirdparty/kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 4e: iload 5
      // 50: ifne 64
      // 53: ifne 63
      // 56: goto 5d
      // 59: invokestatic me/rerere/matrix/C__/C_2m_163.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5c: athrow
      // 5d: bipush 0
      // 5e: ireturn
      // 5f: invokestatic me/rerere/matrix/C__/C_2m_163.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 62: athrow
      // 63: bipush 1
      // 64: ireturn
      // try (24 -> 29): 30 me/rerere/matrix/_/ls
      // try (28 -> 34): 34 me/rerere/matrix/_/ls
      // try (44 -> 47): 48 me/rerere/matrix/_/ls
      // try (46 -> 52): 52 me/rerere/matrix/_/ls
   }

   @Override
   public boolean equals(Object var1) {
      long var2 = a ^ 65230807823474L;
      long var4 = var2 ^ 9070001486943L;
      return m_6_R3(new Object[]{this.fd_4_565, var1, var4});
   }

   @NotNull
   public Inventory m_2_R0(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 82608014283537L;
      Object var10001 = this.fd_4_565;
      return m_0_R1(new Object[]{var4, var10001});
   }

   @Override
   public String toString() {
      long var1 = a ^ 90940612677118L;
      long var3 = var1 ^ 122882837636393L;
      Object var10001 = this.fd_4_565;
      return m_2_R3(new Object[]{var3, var10001});
   }

   @Override
   public int hashCode() {
      return m_6_R4(new Object[]{this.fd_4_565});
   }

   static {
      long var0 = a ^ 75174444786052L;
      m_6_1513(null);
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
      String var6 = "\u009cÖ\u001fÍ\u009f!k»\n\u001f^~\u0098Ë\u0016ýc@!\u0018|à\u0098_9\u0010Ý\u0007\u0081¤;ÅHoÉG|Õ\u0000Ñ%\u0004Rpu\u0096IÊÙI\u0083ìJ\u00883s\u0085\u0012¿hEýO\u0096²ÿ\u009fâÞq\u0081µN±\u0016rý)£äfí\u0002\u0084\u0094ma\u009be\u008e\u0002³\u008aRÖhÛ³×OµÞÆ\u0004¹@Ù¼\u0012ëj\u000e8\u0018cÓØX\u00adö(E\u008eÈÅ²)p5HÖ\u0016TKmhÉ´U&\u001bý2\u008a\u0098\tÁ\u0095\u0097ÍD=Á±«ó\u0017a\u001fúBõÈ=PøÝÆC>pJÂFOýN\u009cãÏ\u0091Rj@ø\u0010\u0019\u0090v\u0096ç(]<ûÞzlë\u0000ÃÁ(^áéÓR0\u0004A~\t#DÀE\u001a\u0093\u0012=Í®\u0094Å\u000b\u001f\u001d?4\u007fÜ]»[\u001f}|Ô\u008aó<Êà\u000f»\u0000f\u000eqBë©\u0011\u0019< \u001cà¬-÷dp|(\u0016\u0097\u0082vÍx\u00ad\u001b»Ã!Ñ\u009cSäà\u0097";
      int var8 = "\u009cÖ\u001fÍ\u009f!k»\n\u001f^~\u0098Ë\u0016ýc@!\u0018|à\u0098_9\u0010Ý\u0007\u0081¤;ÅHoÉG|Õ\u0000Ñ%\u0004Rpu\u0096IÊÙI\u0083ìJ\u00883s\u0085\u0012¿hEýO\u0096²ÿ\u009fâÞq\u0081µN±\u0016rý)£äfí\u0002\u0084\u0094ma\u009be\u008e\u0002³\u008aRÖhÛ³×OµÞÆ\u0004¹@Ù¼\u0012ëj\u000e8\u0018cÓØX\u00adö(E\u008eÈÅ²)p5HÖ\u0016TKmhÉ´U&\u001bý2\u008a\u0098\tÁ\u0095\u0097ÍD=Á±«ó\u0017a\u001fúBõÈ=PøÝÆC>pJÂFOýN\u009cãÏ\u0091Rj@ø\u0010\u0019\u0090v\u0096ç(]<ûÞzlë\u0000ÃÁ(^áéÓR0\u0004A~\t#DÀE\u001a\u0093\u0012=Í®\u0094Å\u000b\u001f\u001d?4\u007fÜ]»[\u001f}|Ô\u008aó<Êà\u000f»\u0000f\u000eqBë©\u0011\u0019< \u001cà¬-÷dp|(\u0016\u0097\u0082vÍx\u00ad\u001b»Ã!Ñ\u009cSäà\u0097"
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
                     c = new String[6];
                     fd_5_564 = new C_6N_267(null);
                     fd_1_566 = LazyKt.lazy(() -> {
                        long var0x = a ^ 123600997059163L;
                        return Class.forName(a(12147, 557773999837403792L ^ var0x));
                     });
                     fd_0_562 = LazyKt.lazy(() -> {
                        long var0x = a ^ 75859880356739L;
                        Class var10000x = C_6N_267.m_2_R1(new Object[]{fd_5_564});
                        String var10001x = a(30440, 5548143892588143314L ^ var0x);
                        Class[] var10003x = new Class[0];
                        return var10000x.getDeclaredMethod(a_.b(var10001x, var10000x, var10003x), var10003x);
                     });
                     fd_6_563 = LazyKt.lazy(() -> {
                        long var0x = a ^ 70293562640887L;
                        Class var10000x = C_6N_267.m_2_R1(new Object[]{fd_5_564});
                        String var10001x = a(18651, 3138135932180758161L ^ var0x);
                        Class[] var10003x = new Class[0];
                        return var10000x.getDeclaredMethod(a_.b(var10001x, var10000x, var10003x), var10003x);
                     });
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

                  var6 = "XW\u0092\"k\u0094½Úây«à58iº2\u0086y\u0091¤å^\u008d\u007f\"æ\u008fn\u0096\u0092Kèý\u0093\u0003\u008bõ\u0094ÕxÏ0ÿ|ôoÜ¤X\u008aÖWÀ½bCwãÇ\u0010\n*\u009d\u008aâ\u0007G\t\u000b\u0013¸³íÚ4\b\u0013?ú\u0004\u0080»8ÀäU\u0088¼3ñ¦\u008f\u0089Þ¤\u0099Û\u0018ý\u0005¨\u0002\u0084)\u009b´¦M\u0092¾\u00952M\u0015r/ré\u008dÙ\u0080©y·¸\u0002ñ\u008dB\u0019W3\u009c\u0004'\u001b\u0000'÷÷\u0092ÉÄT(\u0016½\u008e%Íª\u0095\u0013§\u0004h¬dc!";
                  var8 = "XW\u0092\"k\u0094½Úây«à58iº2\u0086y\u0091¤å^\u008d\u007f\"æ\u008fn\u0096\u0092Kèý\u0093\u0003\u008bõ\u0094ÕxÏ0ÿ|ôoÜ¤X\u008aÖWÀ½bCwãÇ\u0010\n*\u009d\u008aâ\u0007G\t\u000b\u0013¸³íÚ4\b\u0013?ú\u0004\u0080»8ÀäU\u0088¼3ñ¦\u008f\u0089Þ¤\u0099Û\u0018ý\u0005¨\u0002\u0084)\u009b´¦M\u0092¾\u00952M\u0015r/ré\u008dÙ\u0080©y·¸\u0002ñ\u008dB\u0019W3\u009c\u0004'\u001b\u0000'÷÷\u0092ÉÄT(\u0016½\u008e%Íª\u0095\u0013§\u0004h¬dc!"
                     .length();
                  var5 = '(';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   public static int m_6_R4(Object[] var0) {
      Object var1 = var0[0];
      return var1.hashCode();
   }

   public static final boolean m_2_R2(Object[] var0) {
      Object var2 = var0[0];
      Object var1 = var0[1];
      return Intrinsics.areEqual(var2, var1);
   }

   public static String m_2_R3(Object[] var0) {
      long var2 = (Long)var0[0];
      Object var1 = var0[1];
      var2 = a ^ var2;
      long var4 = var2 ^ 60009297370509L;
      return m_6_R2(new Object[]{var4, var1});
   }

   public static void m_6_1513(int[] var0) {
      fd_2_567 = var0;
   }

   public static int[] m_6_R2() {
      return fd_2_567;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19467;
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
            throw new RuntimeException("me/rerere/matrix/_/2m", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/2m" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
