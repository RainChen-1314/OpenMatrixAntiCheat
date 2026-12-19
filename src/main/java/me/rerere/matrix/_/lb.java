package me.rerere.matrix._;

import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.thirdparty.kotlin.Unit;
import me.rerere.matrix.thirdparty.kotlin.collections.ArrayDeque;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.markers.KMappedMarker;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class lb implements Iterable, KMappedMarker {
   @NotNull
   private final ArrayDeque fd_6_1479;
   private final int fd_0_1480;
   @NotNull
   private final ReentrantLock fd_4_1481;
   private static String fd_2_1482;
   private static final long a = aq.a(-2730100472340142925L, 754773325651934774L, MethodHandles.lookup().lookupClass()).a(133684222895741L);
   private static final String b;

   public final boolean m_2_R0(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: lload 3
      // 17: bipush 8
      // 19: lshl
      // 1a: iload 2
      // 1b: i2l
      // 1c: bipush 56
      // 1e: lshl
      // 1f: bipush 56
      // 21: lushr
      // 22: lor
      // 23: getstatic me/rerere/matrix/_/lb.a J
      // 26: lxor
      // 27: lstore 5
      // 29: aload 0
      // 2a: getfield me/rerere/matrix/_/lb.fd_4_1481 Ljava/util/concurrent/locks/ReentrantLock;
      // 2d: checkcast java/util/concurrent/locks/Lock
      // 30: astore 8
      // 32: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 35: aload 8
      // 37: invokeinterface java/util/concurrent/locks/Lock.lock ()V 1
      // 3c: istore 7
      // 3e: nop
      // 3f: bipush 0
      // 40: istore 9
      // 42: aload 0
      // 43: getfield me/rerere/matrix/_/lb.fd_6_1479 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 46: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.size ()I
      // 49: iload 7
      // 4b: ifeq 64
      // 4e: aload 0
      // 4f: getfield me/rerere/matrix/_/lb.fd_0_1480 I
      // 52: if_icmpne 67
      // 55: goto 5c
      // 58: invokestatic me/rerere/matrix/_/lb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 5b: athrow
      // 5c: bipush 1
      // 5d: goto 64
      // 60: invokestatic me/rerere/matrix/_/lb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 63: athrow
      // 64: goto 68
      // 67: bipush 0
      // 68: istore 9
      // 6a: aload 8
      // 6c: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 71: iload 9
      // 73: goto 82
      // 76: astore 10
      // 78: aload 8
      // 7a: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 7f: aload 10
      // 81: athrow
      // 82: ireturn
      // try (43 -> 50): 51 me/rerere/matrix/_/ls
      // try (38 -> 46): 47 me/rerere/matrix/_/ls
      // try (35 -> 56): 60 null
      // try (60 -> 61): 60 null
   }

   public final void m_6_R1(Object[] var1) {
      Lock var2 = this.fd_4_1481;
      var2.lock();

      try {
         boolean var3 = false;
         this.fd_6_1479.clear();
         Unit var7 = Unit.INSTANCE;
      } finally {
         var2.unlock();
      }
   }

   public final int m_6_R2(Object[] var1) {
      Lock var2 = this.fd_4_1481;
      var2.lock();

      try {
         boolean var3 = false;
         return this.fd_6_1479.size();
      } finally {
         var2.unlock();
      }
   }

   public final boolean x(Object var1) {
      Lock var2 = this.fd_4_1481;
      var2.lock();

      try {
         boolean var3 = false;
         return this.fd_6_1479.remove(var1);
      } finally {
         var2.unlock();
      }
   }

   @NotNull
   @Override
   public String toString() {
      long var1 = a ^ 73214956398380L;
      long var3 = var1 ^ 83782649362789L;
      Lock var5 = this.fd_4_1481;
      var5.lock();

      try {
         boolean var6 = false;
         return m_6_R0(new Object[]{this.fd_6_1479, var3});
      } finally {
         var5.unlock();
      }
   }

   public final void m_2_R1(Object[] var1) {
      Object var2 = var1[0];
      this.m_h_R1(var2);
   }

   public final boolean m_0_3059(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      Lock var5 = this.fd_4_1481;
      int var10000 = sb.m_6_3533();
      var5.lock();
      int var4 = var10000;

      try {
         boolean var6 = false;

         try {
            boolean var13 = ((Collection)this.fd_6_1479).isEmpty();
            if (var4 != 0) {
               return var13;
            }

            if (!var13) {
               return true;
            }
         } catch (ls var10) {
            throw a(var10);
         }

         return false;
      } finally {
         var5.unlock();
      }
   }

   public lb(int var1) {
      this.fd_0_1480 = var1;
      this.fd_6_1479 = new ArrayDeque();
      this.fd_4_1481 = new ReentrantLock();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public final void m_6_3060(long var1, @NotNull Function1 var3) {
      var1 = a ^ var1;
      Lock var5 = this.fd_4_1481;
      int var10000 = sb.m_6_3533();
      var5.lock();
      int var4 = var10000;

      try {
         boolean var6 = false;
         Iterable var7 = CollectionsKt.toList((Iterable)this.fd_6_1479);
         boolean var8 = false;

         label75:
         for (Object var10 : var7) {
            try {
               var3.invoke(var10);
            } catch (ls var14) {
               throw a(var14);
            }

            while (true) {
               try {
                  var10000 = var4;
                  if (var1 > 0L) {
                     if (var4 != 0) {
                        break label75;
                     }

                     var10000 = var4;
                  }

                  if (var10000 == 0) {
                     break;
                  }
               } catch (ls var15) {
                  throw a(var15);
               }

               if (var1 > 0L) {
                  break label75;
               }
            }
         }

         Unit var18 = Unit.INSTANCE;
      } finally {
         var5.unlock();
      }
   }

   public final boolean m_h_R0(Object var1) {
      Lock var2 = this.fd_4_1481;
      var2.lock();

      try {
         boolean var3 = false;
         return this.fd_6_1479.contains(var1);
      } finally {
         var2.unlock();
      }
   }

   @Nullable
   public final Object m_6_R3(Object[] var1) {
      Lock var2 = this.fd_4_1481;
      var2.lock();

      try {
         boolean var3 = false;
         return this.fd_6_1479.lastOrNull();
      } finally {
         var2.unlock();
      }
   }

   public final void m_h_R1(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic me/rerere/matrix/_/lb.a J
      // 03: ldc2_w 117658244825007
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: getfield me/rerere/matrix/_/lb.fd_4_1481 Ljava/util/concurrent/locks/ReentrantLock;
      // 0c: checkcast java/util/concurrent/locks/Lock
      // 0f: astore 5
      // 11: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 14: aload 5
      // 16: invokeinterface java/util/concurrent/locks/Lock.lock ()V 1
      // 1b: istore 4
      // 1d: nop
      // 1e: bipush 0
      // 1f: istore 6
      // 21: aload 0
      // 22: getfield me/rerere/matrix/_/lb.fd_6_1479 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 25: aload 1
      // 26: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.add (Ljava/lang/Object;)Z
      // 29: pop
      // 2a: iload 4
      // 2c: ifne 54
      // 2f: aload 0
      // 30: getfield me/rerere/matrix/_/lb.fd_6_1479 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 33: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.size ()I
      // 36: aload 0
      // 37: getfield me/rerere/matrix/_/lb.fd_0_1480 I
      // 3a: if_icmple 53
      // 3d: goto 44
      // 40: invokestatic me/rerere/matrix/_/lb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 43: athrow
      // 44: aload 0
      // 45: getfield me/rerere/matrix/_/lb.fd_6_1479 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 48: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 4b: pop
      // 4c: goto 53
      // 4f: invokestatic me/rerere/matrix/_/lb.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 52: athrow
      // 53: nop
      // 54: getstatic me/rerere/matrix/thirdparty/kotlin/Unit.INSTANCE Lme/rerere/matrix/thirdparty/kotlin/Unit;
      // 57: astore 6
      // 59: aload 5
      // 5b: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 60: goto 6f
      // 63: astore 7
      // 65: aload 5
      // 67: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 6c: aload 7
      // 6e: athrow
      // 6f: return
      // try (22 -> 35): 36 me/rerere/matrix/_/ls
      // try (15 -> 28): 29 me/rerere/matrix/_/ls
      // try (12 -> 41): 44 null
      // try (44 -> 45): 44 null
   }

   @NotNull
   public final List m_6_R4(Object[] var1) {
      Lock var2 = this.fd_4_1481;
      var2.lock();

      try {
         boolean var3 = false;
         return CollectionsKt.toList((Iterable)this.fd_6_1479);
      } finally {
         var2.unlock();
      }
   }

   @NotNull
   @Override
   public Iterator iterator() {
      Lock var1 = this.fd_4_1481;
      var1.lock();

      try {
         boolean var2 = false;
         return CollectionsKt.toList((Iterable)this.fd_6_1479).iterator();
      } finally {
         var1.unlock();
      }
   }

   public final boolean m_6_R5(Object[] var1) {
      Lock var2 = this.fd_4_1481;
      var2.lock();

      try {
         boolean var3 = false;
         return this.fd_6_1479.isEmpty();
      } finally {
         var2.unlock();
      }
   }

   public static void m_6_3063(String var0) {
      fd_2_1482 = var0;
   }

   public static String m_6_3064() {
      return fd_2_1482;
   }

   static {
      long var0 = a ^ 100688229102773L;
      m_6_3063(null);
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(":>\u0014-\u0005°Å\u00158\\Mß£\u0085¦Ô8}Ü\u0001è¸\u0098\u0017".getBytes("ISO-8859-1"));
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
