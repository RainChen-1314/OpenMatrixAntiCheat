package me.rerere.matrix.C__;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix.thirdparty.okhttp3.Call;
import me.rerere.matrix.thirdparty.okhttp3.Callback;
import me.rerere.matrix.thirdparty.okhttp3.Response;

public final class C_2M_136 implements Callback {
   private static String[] fd_6_446;
   private static final long a = aq.a(-747760504747052582L, -5599869975308230779L, MethodHandles.lookup().lookupClass()).a(241623620450905L);
   private static final String b;

   public void onResponse(Call param1, Response param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/C__/C_2M_136.a J
      // 03: ldc2_w 87798665388329
      // 06: lxor
      // 07: lstore 3
      // 08: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 0b: istore 5
      // 0d: aload 2
      // 0e: invokevirtual me/rerere/matrix/thirdparty/okhttp3/Response.body ()Lme/rerere/matrix/thirdparty/okhttp3/ResponseBody;
      // 11: dup
      // 12: ifnull 1f
      // 15: invokevirtual me/rerere/matrix/thirdparty/okhttp3/ResponseBody.string ()Ljava/lang/String;
      // 18: goto 21
      // 1b: invokestatic me/rerere/matrix/C__/C_2M_136.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 1e: athrow
      // 1f: pop
      // 20: aconst_null
      // 21: astore 6
      // 23: iload 5
      // 25: ifne 44
      // 28: aload 6
      // 2a: dup
      // 2b: ifnonnull 40
      // 2e: goto 35
      // 31: invokestatic me/rerere/matrix/C__/C_2M_136.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 34: athrow
      // 35: pop
      // 36: getstatic me/rerere/matrix/C__/C_2M_136.b Ljava/lang/String;
      // 39: goto 40
      // 3c: invokestatic me/rerere/matrix/C__/C_2M_136.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 3f: athrow
      // 40: invokestatic org/bukkit/Bukkit.broadcastMessage (Ljava/lang/String;)I
      // 43: pop
      // 44: return
      // try (6 -> 12): 12 me/rerere/matrix/_/ls
      // try (17 -> 22): 23 me/rerere/matrix/_/ls
      // try (19 -> 27): 28 me/rerere/matrix/_/ls
   }

   public void onFailure(Call var1, IOException var2) {
      var2.printStackTrace();
   }

   public static void m_6_1210(String[] var0) {
      fd_6_446 = var0;
   }

   public static String[] m_6_1211() {
      return fd_6_446;
   }

   static {
      long var0 = a ^ 53315014991816L;
      m_6_1210(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ü*«kLº\"V".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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
}
