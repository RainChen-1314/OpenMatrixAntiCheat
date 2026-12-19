package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.co;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.event.inventory.InventoryClickEvent;

public final class C_43_182 extends kf {
   private int fd_9_613;
   private static final long a = aq.a(-1604772206448064354L, 8290890091331359640L, MethodHandles.lookup().lookupClass()).a(139978111711708L);
   private static final String f;
   private static final long[] g;
   private static final Integer[] h;
   private static final Map l;
   private static final long m;
   private static final Object[] n = new Object[53];
   private static final String[] p = new String[53];

   public C_43_182(@Nullable mk var1) {
      super(var1, jv.capacity);
   }

   @Override
   public void h(@NotNull InventoryClickEvent var1) {
      long var2 = a ^ 47345800232464L;
      long var4 = var2 ^ 48157393264780L;
      int var6 = var1.getSlot();
      if (var6 == ((Number)C_4p_231.m_6_1936(new Object[0]).get(this.fd_9_613)).intValue()) {
         int var7 = this.fd_9_613++;
         if (this.fd_9_613 == C_4p_231.m_6_1936(new Object[0]).size()) {
            this.fd_9_613 = b(14337, 6957498033911539661L ^ var2);
            d(this, new Object[]{var4, m_4_R0(new Object[]{co.length.o(), co.length.u()})}, -188802286846615996L, var2);
         }
      } else {
         this.fd_9_613 = b(3781, 8950718809415225608L ^ var2);
      }
   }

   static {
      a();
      long var16 = a ^ 28115083015649L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var20 = var18.doFinal(
         "~a\u000e\u008f~X\u001696\u0087P\u0018$»ñô#\u0007¿ø$[\u0084èF\u0091\u009a¦û£Ç*Á\u009c/HÜ¹\u0005Bî.\u0013Îâ1-\u0001".getBytes("ISO-8859-1")
      );
      String var29 = b(var20).intern();
      int var10001 = -1;
      f = var29;
      l = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[4];
      int var8 = 0;
      String var9 = "h\u007fáyÁw\b\u0094cw^-Ö\u000f\u001f«";
      int var10 = "h\u007fáyÁw\b\u0094cw^-Ö\u000f\u001f«".length();
      byte var7 = 0;

      label39:
      while (true) {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var23 = var11;
         var10001 = var8++;
         long var31 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var13 = var31;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var39 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var36) {
               case 0:
                  var23[var10001] = var39;
                  if (var7 >= var10) {
                     g = var11;
                     h = new Integer[4];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7874257383206197278L;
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
                     long var34 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var28 = -1;
                     m = var34;
                     return;
                  }
                  break;
               default:
                  var23[var10001] = var39;
                  if (var7 < var10) {
                     continue label39;
                  }

                  var9 = "+Ï0\u0092w \u008d\u007f³,[wZê\u000b,";
                  var10 = "+Ï0\u0092w \u008d\u007f³,[wZê\u000b,".length();
                  var7 = 0;
            }

            byte var27 = var7;
            var7 += 8;
            var12 = var9.substring(var27, var7).getBytes("ISO-8859-1");
            var23 = var11;
            var10001 = var8++;
            var31 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var36 = 0;
         }
      }
   }

   private static String b(byte[] var0) {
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25253;
      if (h[var3] == null) {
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
         long var5 = g[var3];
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
         Object[] var9 = (Object[])l.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/43", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         h[var3] = var15;
      }

      return h[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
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
         throw new RuntimeException("me/rerere/matrix/_/43" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;
      byte var10000;
      switch ((int)(var0 >>> 42 & 63L)) {
         case 0:
            var10000 = 35;
            break;
         case 1:
            var10000 = 0;
            break;
         case 2:
            var10000 = 8;
            break;
         case 3:
            var10000 = 25;
            break;
         case 4:
            var10000 = 44;
            break;
         case 5:
            var10000 = 47;
            break;
         case 6:
            var10000 = 31;
            break;
         case 7:
            var10000 = 59;
            break;
         case 8:
            var10000 = 19;
            break;
         case 9:
            var10000 = 56;
            break;
         case 10:
            var10000 = 39;
            break;
         case 11:
            var10000 = 3;
            break;
         case 12:
            var10000 = 5;
            break;
         case 13:
            var10000 = 10;
            break;
         case 14:
            var10000 = 21;
            break;
         case 15:
            var10000 = 4;
            break;
         case 16:
            var10000 = 62;
            break;
         case 17:
            var10000 = 46;
            break;
         case 18:
            var10000 = 1;
            break;
         case 19:
            var10000 = 60;
            break;
         case 20:
            var10000 = 51;
            break;
         case 21:
            var10000 = 40;
            break;
         case 22:
            var10000 = 63;
            break;
         case 23:
            var10000 = 15;
            break;
         case 24:
            var10000 = 29;
            break;
         case 25:
            var10000 = 58;
            break;
         case 26:
            var10000 = 26;
            break;
         case 27:
            var10000 = 17;
            break;
         case 28:
            var10000 = 11;
            break;
         case 29:
            var10000 = 52;
            break;
         case 30:
            var10000 = 22;
            break;
         case 31:
            var10000 = 9;
            break;
         case 32:
            var10000 = 28;
            break;
         case 33:
            var10000 = 23;
            break;
         case 34:
            var10000 = 6;
            break;
         case 35:
            var10000 = 2;
            break;
         case 36:
            var10000 = 7;
            break;
         case 37:
            var10000 = 33;
            break;
         case 38:
            var10000 = 32;
            break;
         case 39:
            var10000 = 55;
            break;
         case 40:
            var10000 = 42;
            break;
         case 41:
            var10000 = 54;
            break;
         case 42:
            var10000 = 16;
            break;
         case 43:
            var10000 = 27;
            break;
         case 44:
            var10000 = 61;
            break;
         case 45:
            var10000 = 20;
            break;
         case 46:
            var10000 = 24;
            break;
         case 47:
            var10000 = 34;
            break;
         case 48:
            var10000 = 36;
            break;
         case 49:
            var10000 = 12;
            break;
         case 50:
            var10000 = 43;
            break;
         case 51:
            var10000 = 30;
            break;
         case 52:
            var10000 = 53;
            break;
         case 53:
            var10000 = 38;
            break;
         case 54:
            var10000 = 13;
            break;
         case 55:
            var10000 = 45;
            break;
         case 56:
            var10000 = 57;
            break;
         case 57:
            var10000 = 14;
            break;
         case 58:
            var10000 = 41;
            break;
         case 59:
            var10000 = 49;
            break;
         case 60:
            var10000 = 50;
            break;
         case 61:
            var10000 = 18;
            break;
         case 62:
            var10000 = 37;
            break;
         default:
            var10000 = 48;
      }

      var6 = var10000;
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      p[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      n[0] = "b\u007f\fLn$f{\u000e\u0003eyd02Ybz{K(aUefp\u001fNbcgp";
      n[1] = void.class;
      p[1] = "java/lang/Void";
      n[2] = "VydqifHq~>\u0012Fu\\";
      n[3] = "\u0016*,~=?\u001e=g\"5,\u000f=ktv\u0012U~N";
      n[4] = "O0L\u0014_,:\u0010G\u001bNc[\u001eL\u0010J9/";
      n[5] = int.class;
      p[5] = "java/lang/Integer";
      n[6] = "W\t:\u0003)7_\u001eq_!$N\u001e}\tb\u001a\u0014\u0007r";
      n[7] = "n\u0013fo\u0016rj\nh5Zbo\u0015h5\r)Q\r`8\u0011u";
      n[8] = ".UU[\u007fY&B\u001e\u0007wJ7B\u0012Q4tm\u0002\u0010";
      n[9] = "\u0018\u000e4Ik\u001am.?FzU\f 4M~\u000fx";
      n[10] = "Np\u0014J|\u0014E\u007f\u0005\u0005\u0000\rJe\u000bF7";
      n[11] = "C\u0015\u0005TY=K\u0002N\bQ.Z\u0002B^\u0012\u0010\u0000\u0006S";
      n[12] = "\u0006!S[\u0012\u001b\u000e6\u0018\u0007\u001a\b\u001f6\u0014QY$\n0\u000f@\u000f";
      n[13] = "\u0012#\u0003\u0000\u0015\u0005\u001a4H\\\u001d\u0016\u000b4D\n^\u0003\u0017/_\u0016\u0000\u0016\r2T\\\u0019\u0018Q!D\u0006\u0018\u0002\u001dh_\u0017\u0004\u0005\u0010)]\u0017\u0002Y\u000f'N\u0019\u0015\u0003\u001a0H\u001c\u0004\u0004Q3Y\u001b\u001cY\u0019)A\u001b\u0011Y:(Y\u001b\u0004\u000e,%E\u0017\u0014\u0002\u0013#_";
      n[14] = "a#~R<&e:p\bp6`%p\b'}K?m\u0015**";
      n[15] = "\u0004).d7O\u00000 >{J\u0007..#;\u0014;7<-<T";
      n[16] = "eYBdCX{QX+\u000bXa[@l\u0002C!{[k\u001eXb]F";
      n[17] = "\u0002\f<\u001cSy\t\u0003-S/`\u0006\u0003+\u001f\u0011p";
      n[18] = long.class;
      p[18] = "java/lang/Long";
      n[19] = "\u0015\u0011_VA1\u001d\u0006\u0014\nI\"\f\u0006\u0018\\\n7\u0010\u001d\u0003@T\"\n\u0000\b\nM,V\u0013\u0018PL6\u001aZ\u0003AP1\u0017\u001b\u0001AVm\b\u0015\u0012OA7\u001d\u0002\u0014JP0V\u0001\u0005MHm\u001e\u001b\u001dMEm,\u0015\u0002Os1\u0019\u0004\u0001AV";
      n[20] = "iq\u0011yI\u0019afZ%A\npfVs\u0002\u001fl}Mo\\\nv`F%E\u0004*sV\u007fD\u001ef:MnX\u0019k{On^Etu\\`I\u001fabZeX\u0018*aKb@Eb{SbMEB{SbM8g|ZoY\u0007af";
      n[21] = "V o\u0005(p^7$Y cO7(\u000fc]\u0015qr";
      n[22] = "S/\u001fHiX&\u000f\u0014Gx\u0017G\u0001\u001fL|M3";
      n[23] = "%4eZ?F.;t\u0015B^=<}\\";
      n[24] = "\u0016\u000f$\u000bw!\u0012\u0016*Q;\u0018\u0016\u001e\"Q|;\u0017";
      n[25] = "8EiHZ\\0R\"\u0014RO!R.B\u0011q{T!";
      n[26] = "n\u0000,\u0000\u0010I\u001b '\u000f\u0001\u0006z.,\u0004\u0005\\\u000e";
      n[27] = "!u}`wQ.`%T\u000bs";
      n[28] = "\u001d&\u007f{Ou\u00123'J\u0013t\u000f>";
      n[29] = "f #K=+i5{\u007fA\tO.;Dv&x(:D";
      n[30] = "\u0003u\r\u0017\u007frvU\u0006\u0018n=\u0017[\r\u0013jgc";
      n[31] = "1vG=Y5:yVr8;1rR(";
      n[32] = "\u0015\u0001m\u001c\u00079\u000e\u0007{d\u0015a\u0005\u0011x\u0002\u001fm\u0015\u0006\u001f]\u0015>@\u0017fU\u00070Oz";
      n[33] = "\u001cH*^o\u0006\u001bM}\u0001\u000fZqHzU4\u0018O\u0012$MpfH@}\u000fb\u001f@Rs\u0000\u000f";
      n[34] = "Vm\u0010\u000b5=S!K_D$\u0006w\u0016\u0005!\u00032P6b}\"\u0005x\u000b\u0001xn^,z";
      n[35] = "\b^l)bwL\n90Y92Q<-by\f\u000bb5&\u0007\tI`;;x\rSn/Y";
      n[36] = "[Ume\u0015F]_b~)_gXbyW\u0005\b\u0014jzM?";
      n[37] = "\u000e\u0002_\u00191\u001cY\f\u0015PJI3\u0019^Mq\u0006\rC\u0000U5x\n\u0011Y\u0017'\u0001\u0002\u0003W\u0018J";
      n[38] = "_GtN>z\u0002Br\u0019\u0005(\r\u0007\u0011\u000ec;\u0001\u001e&s:{_FpNg~Y\u0011K";
      n[39] = "A\tp_z\r\u0010\u0002$Z\u0013Uq\u0002$\\c^\nC-]o5";
      n[40] = "kHK\u007f88 C\u0007&Q\u007f'A9/5l+J\u0019B`}#K\t)?;kMu++?7F\u0017(mb8'\u001f :\u007f!_\u0010{3bZM\u0005\u007f*x4\u0019\u0010|)\u00051]\u001e(1td\u0017E Qi\"\u001a\u0015{oddF\u0019B";
      n[41] = "\\zAYYL^e^Of\u0019]ylS\u001a\u0017Ltz^\u0006\u001b\\xEX\u001cv\u0001j\u001f\b\u000fKJaSQf";
      n[42] = "[N_c\u0005\u0017@HI\u001b\u0010IVS@p\u0007.\tY\u0013%\u0016W\u0001K\u001d*{";
      n[43] = "UD!\u0014\u000b|RAvKk$8Dq\u001fPb\u0006\u001e/\u0007\u0014\u001cW\u001b:\u001eV&A\u001au\u0011k";
      n[44] = ",\u0007U\u0011zpq\u0002SFA-z_\u0016,z1vI\bS~+x]j\u0015-s-V\u0013\u001d?}\";";
      n[45] = "T\u0005\u0012b]\t\u0018\r\u0011xg\t\u0004I*{\f\u000f\u0015T\tzg\u0006T_W&YV\u000eVQ\u001c";
      n[46] = "*y\u001ajxs(e\u001b{\u0015fJnNwp<pxO8\u007f\u0001";
      n[47] = "|\u0006R;-b~\u001aS*@b\u001c\u0011\u0006&%-&\u0007\u0007i*\u0010";
      n[48] = "2\u0017\u0018\u0006\u0000\u0002e\u0019RO{Y\u000f\f\u0019R@\u00181VGJ\u0004f6\u0004\u001e\b\u0016\u001f>\u0016\u0010\u0007{";
      n[49] = "K\u0001H4HuI\u001dI%%z+\u0016\u001c)@:\u0011\u0000\u001dfO\u0007";
      n[50] = "\u0004\u0012hHm\u0016\u001f\u0014~0hB\u0013\"}VuB\u0004\u0015FQvB\b\u0014f0(S\n\u001bxO,I\u0004\u000f\u001a\t\u007f\u0011Q\u0004c\u0001m\u001f^i";
      n[51] = "<\u0011~<\u0003\u0012'\u0017hD\u0006F+0a-\u0011w6\u000fa#\u0000WWQp!\u000fI(Uj/\u001b+n\u00062z\u0010Rf\u0014<u}";
      n[52] = "Ung\u001fJLM,7\u0010p\u0010L~8:\u0017\u0011R~5\r\u0011\u0010R\u0013=I\u001d\u0017Pb<K\r\u00104p2\u0014\u000bJEt9\tHw";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            n[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            n[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  n[var4] = var13;
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(2242362033800427L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            n[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2242362033800427L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  n[var4] = var19;
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2242362033800427L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 220 && var8 != 232 && var8 != 244 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 236) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/43" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
