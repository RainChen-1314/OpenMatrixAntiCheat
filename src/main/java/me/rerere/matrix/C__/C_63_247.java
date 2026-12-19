package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.Collection;
import java.util.Iterator;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.collections.ArrayDeque;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.markers.KMappedMarker;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public final class C_63_247 implements Iterable, KMappedMarker {
   @NotNull
   private final ArrayDeque fd_2_975;
   private final int fd_6_976;
   private static String fd_0_977;
   private static final long a = aq.a(7769194345889683387L, 5219049154653207048L, MethodHandles.lookup().lookupClass()).a(276012966052572L);

   public final boolean m_0_R0(Object[] param1) {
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
      // 0c: getstatic me/rerere/matrix/C__/C_63_247.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 1b: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.size ()I
      // 1e: iload 4
      // 20: ifne 39
      // 23: aload 0
      // 24: getfield me/rerere/matrix/C__/C_63_247.fd_6_976 I
      // 27: if_icmpne 3c
      // 2a: goto 31
      // 2d: invokestatic me/rerere/matrix/C__/C_63_247.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 30: athrow
      // 31: bipush 1
      // 32: goto 39
      // 35: invokestatic me/rerere/matrix/C__/C_63_247.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 38: athrow
      // 39: goto 3d
      // 3c: bipush 0
      // 3d: ireturn
      // try (14 -> 22): 23 me/rerere/matrix/_/ls
      // try (19 -> 26): 27 me/rerere/matrix/_/ls
   }

   public final Object m_6_R0(Object[] var1) {
      return this.fd_2_975.last();
   }

   @NotNull
   @Override
   public Iterator iterator() {
      return this.fd_2_975.iterator();
   }

   public final void m_2_R0(Object[] var1) {
      Object var2 = var1[0];
      this.fd_2_975.remove(var2);
   }

   public final boolean m_2_R1(Object[] var1) {
      return this.fd_2_975.isEmpty();
   }

   public final void m_6_R1(Object[] param1) {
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
      // 04: checkcast java/lang/Object
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic me/rerere/matrix/C__/C_63_247.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1d: istore 5
      // 1f: aload 0
      // 20: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 23: aload 4
      // 25: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.add (Ljava/lang/Object;)Z
      // 28: pop
      // 29: aload 0
      // 2a: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 2d: iload 5
      // 2f: ifeq 51
      // 32: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.size ()I
      // 35: aload 0
      // 36: getfield me/rerere/matrix/C__/C_63_247.fd_6_976 I
      // 39: if_icmple 52
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/C__/C_63_247.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 42: athrow
      // 43: aload 0
      // 44: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 47: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/C__/C_63_247.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: pop
      // 52: return
      // try (19 -> 32): 33 me/rerere/matrix/_/ls
      // try (28 -> 38): 39 me/rerere/matrix/_/ls
   }

   public final void m_1_2025(Object[] var1) {
      this.fd_2_975.clear();
   }

   public final int m_6_R2(Object[] var1) {
      return this.fd_2_975.size();
   }

   public final boolean m_4_R0(Object[] var1) {
      Object var2 = var1[0];
      return CollectionsKt.contains(this, var2);
   }

   public final void m_0_R1(Object[] var1) {
      long var3 = (Long)var1[0];
      Object var2 = var1[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 114244029430336L;
      this.m_6_R1(new Object[]{var2, var5});
   }

   public final void m_4_R1(Object[] param1) {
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
      // 04: checkcast java/lang/Object
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic me/rerere/matrix/C__/C_63_247.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic me/rerere/matrix/_/sb.m_6_3533 ()I
      // 1d: istore 5
      // 1f: aload 0
      // 20: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 23: aload 4
      // 25: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.add (Ljava/lang/Object;)Z
      // 28: pop
      // 29: aload 0
      // 2a: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 2d: iload 5
      // 2f: ifne 51
      // 32: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.size ()I
      // 35: aload 0
      // 36: getfield me/rerere/matrix/C__/C_63_247.fd_6_976 I
      // 39: if_icmple 52
      // 3c: goto 43
      // 3f: invokestatic me/rerere/matrix/C__/C_63_247.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 42: athrow
      // 43: aload 0
      // 44: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 47: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 4a: goto 51
      // 4d: invokestatic me/rerere/matrix/C__/C_63_247.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 50: athrow
      // 51: pop
      // 52: return
      // try (19 -> 32): 33 me/rerere/matrix/_/ls
      // try (28 -> 38): 39 me/rerere/matrix/_/ls
   }

   public C_63_247(int var1) {
      this.fd_6_976 = var1;
      this.fd_2_975 = new ArrayDeque();
   }

   @Nullable
   public final Object m_2_R2(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic me/rerere/matrix/C__/C_63_247.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 20: istore 5
      // 22: aload 0
      // 23: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 26: iload 5
      // 28: ifeq 46
      // 2b: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.size ()I
      // 2e: iload 4
      // 30: if_icmpgt 42
      // 33: goto 3a
      // 36: invokestatic me/rerere/matrix/C__/C_63_247.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 39: athrow
      // 3a: aconst_null
      // 3b: goto 55
      // 3e: invokestatic me/rerere/matrix/C__/C_63_247.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 41: athrow
      // 42: aload 0
      // 43: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 46: aload 0
      // 47: getfield me/rerere/matrix/C__/C_63_247.fd_2_975 Lme/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque;
      // 4a: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.size ()I
      // 4d: bipush 1
      // 4e: isub
      // 4f: iload 4
      // 51: isub
      // 52: invokevirtual me/rerere/matrix/thirdparty/kotlin/collections/ArrayDeque.get (I)Ljava/lang/Object;
      // 55: areturn
      // try (20 -> 27): 28 me/rerere/matrix/_/ls
      // try (24 -> 32): 32 me/rerere/matrix/_/ls
   }

   public final boolean m_6_R3(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int var4 = sb.m_6_3533();

      try {
         boolean var10000 = ((Collection)this.fd_2_975).isEmpty();
         if (var4 != 0) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (ls var5) {
         throw a(var5);
      }

      return false;
   }

   public static void m_6_2028(String var0) {
      fd_0_977 = var0;
   }

   public static String m_6_2029() {
      return fd_0_977;
   }

   static {
      if (m_6_2029() == null) {
         m_6_2028("QtoI3");
      }
   }

   private static ls a(ls var0) {
      return var0;
   }
}
