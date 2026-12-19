package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function1;
import me.rerere.matrix.thirdparty.kotlin.jvm.functions.Function2;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.CollectionToArray;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.markers.KMutableList;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public final class C_6i_289 implements List, KMutableList {
   @NotNull
   public static final C_6Y_278 fd_2_1103;
   @NotNull
   private final List fd_6_1104;
   private static String fd_0_1105;
   private static final long a = aq.a(-7657145288997849036L, 5665425851087624545L, MethodHandles.lookup().lookupClass()).a(183739845672324L);
   private static final long b;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @NotNull
   public final C_6i_289 m_6_2327(long var1, byte var3, @NotNull Function2 var4) {
      long var5 = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      boolean var8 = false;
      int var10000 = sb.m_2_3534();
      ArrayList var9 = new ArrayList();
      int var7 = var10000;
      C_11_66 var10 = new C_11_66(var9);
      Iterable var11 = this.m_6_R1(new Object[0]);
      boolean var12 = false;

      label38:
      for (Object var14 : var11) {
         Object var15 = var14;
         boolean var16 = false;

         try {
            var4.invoke(var10, var15);
         } catch (ls var17) {
            throw a(var17);
         }

         do {
            try {
               var10000 = var7;
               if (var3 < 0) {
                  if (var7 == 0) {
                     return new C_6i_289(var9);
                  }

                  var10000 = var7;
               }

               if (var10000 != 0) {
                  continue label38;
               }
            } catch (ls var18) {
               throw a(var18);
            }
         } while (var3 > 0);

         return new C_6i_289(var9);
      }

      return new C_6i_289(var9);
   }

   public int m_6_R0(Object[] var1) {
      return this.fd_6_1104.size();
   }

   @NotNull
   public final List m_6_R1(Object[] var1) {
      return this.fd_6_1104;
   }

   @Override
   public Object[] toArray() {
      return CollectionToArray.toArray(this);
   }

   @NotNull
   @Override
   public ListIterator listIterator() {
      return this.fd_6_1104.listIterator();
   }

   @Override
   public void add(int var1, Object var2) {
      this.fd_6_1104.add(var1, var2);
   }

   @Override
   public Object[] toArray(Object[] var1) {
      return CollectionToArray.toArray(this, var1);
   }

   @Override
   public boolean remove(Object var1) {
      return this.fd_6_1104.remove(var1);
   }

   @Override
   public void clear() {
      this.fd_6_1104.clear();
   }

   @Override
   public int indexOf(Object var1) {
      return this.fd_6_1104.indexOf(var1);
   }

   @Override
   public boolean addAll(int var1, @NotNull Collection var2) {
      return this.fd_6_1104.addAll(var1, var2);
   }

   @Override
   public boolean addAll(@NotNull Collection var1) {
      return this.fd_6_1104.addAll(var1);
   }

   @Override
   public boolean isEmpty() {
      return this.fd_6_1104.isEmpty();
   }

   @Override
   public boolean removeAll(@NotNull Collection var1) {
      return this.fd_6_1104.removeAll(var1);
   }

   @Override
   public int lastIndexOf(Object var1) {
      return this.fd_6_1104.lastIndexOf(var1);
   }

   @Override
   public boolean add(Object var1) {
      return this.fd_6_1104.add(var1);
   }

   @NotNull
   public final C_6i_289 m_6_2331(@NotNull C_6i_289 var1, long var2, @NotNull Function2 var4) {
      var2 = a ^ var2;
      boolean var6 = false;
      int var10000 = sb.m_2_3534();
      ArrayList var7 = new ArrayList();
      int var5 = var10000;

      label54:
      for (Object var9 : this.m_6_R1(new Object[0])) {
         label52:
         while (true) {
            Iterator var10 = var1.m_6_R1(new Object[0]).iterator();

            label50:
            while (true) {
               var10000 = var10.hasNext();

               label48:
               while (true) {
                  if (var10000 == 0) {
                     continue label54;
                  }

                  Object var11 = var10.next();
                  var7.add(var4.invoke(var9, var11));

                  do {
                     var10000 = var5;
                     if (var2 < 0L) {
                        continue label48;
                     }

                     if (var5 == 0) {
                        continue label52;
                     }

                     try {
                        var10000 = var5;
                        if (var2 <= 0L) {
                           continue label48;
                        }

                        if (var2 >= 0L) {
                           if (var5 == 0) {
                              return new C_6i_289(var7);
                           }

                           var10000 = var5;
                        }

                        if (var10000 != 0) {
                           continue label50;
                        }
                     } catch (ls var12) {
                        throw a(var12);
                     }
                  } while (var2 <= 0L);

                  return new C_6i_289(var7);
               }
            }
         }
      }

      return new C_6i_289(var7);
   }

   public C_6i_289(@NotNull List var1) {
      this.fd_6_1104 = var1;
   }

   public Object m_6_R2(Object[] var1) {
      int var2 = (Integer)var1[0];
      return this.fd_6_1104.remove(var2);
   }

   @Override
   public boolean retainAll(@NotNull Collection var1) {
      return this.fd_6_1104.retainAll(var1);
   }

   @Override
   public boolean contains(Object var1) {
      return this.fd_6_1104.contains(var1);
   }

   @NotNull
   public final C_6i_289 m_6_2332(@NotNull Function1 var1, long var2) {
      var2 = a ^ var2;
      boolean var5 = false;
      int var10000 = sb.m_6_3533();
      Iterable var6 = this.m_6_R1(new Object[0]);
      boolean var7 = false;
      Iterable var8 = var6;
      int var4 = var10000;
      var var9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, (int)b));
      boolean var10 = false;
      Iterator var11 = var8.iterator();

      label34:
      while (true) {
         if (var11.hasNext()) {
            Object var12 = var11.next();

            do {
               try {
                  if (var2 >= 0L) {
                     var17 = var9;
                     if (var4 != 0) {
                        break label34;
                     }

                     var9.add(var1.invoke(var12));
                  }

                  if (var4 == 0) {
                     continue label34;
                  }
               } catch (ls var15) {
                  throw a(var15);
               }
            } while (var2 <= 0L);
         }

         var17 = var9;
         break;
      }

      Collection var13 = var17;
      List var14 = new ArrayList(var13);
      return new C_6i_289(var14);
   }

   @NotNull
   @Override
   public List subList(int var1, int var2) {
      return this.fd_6_1104.subList(var1, var2);
   }

   @Override
   public boolean containsAll(@NotNull Collection var1) {
      return this.fd_6_1104.containsAll(var1);
   }

   @Override
   public Object get(int var1) {
      return this.fd_6_1104.get(var1);
   }

   @Override
   public Object set(int var1, Object var2) {
      return this.fd_6_1104.set(var1, var2);
   }

   @NotNull
   @Override
   public ListIterator listIterator(int var1) {
      return this.fd_6_1104.listIterator(var1);
   }

   @NotNull
   @Override
   public Iterator iterator() {
      return this.fd_6_1104.iterator();
   }

   static {
      long var0 = a ^ 75038626225414L;
      m_6_2333("wWjFBb");
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -3925535639521302521L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
      fd_2_1103 = new C_6Y_278(null);
   }

   public static void m_6_2333(String var0) {
      fd_0_1105 = var0;
   }

   public static String m_6_2334() {
      return fd_0_1105;
   }

   private static ls a(ls var0) {
      return var0;
   }
}
