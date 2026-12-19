package me.rerere.matrix.C__;

import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.Optional;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.ls;

public class C_1T_88 {
   private final String fd_6_268;
   private final int fd_0_269;
   private final int fd_4_270;
   private final List fd_2_271;
   private static final long a = aq.a(-5298833232281970137L, 6150593753744035505L, MethodHandles.lookup().lookupClass()).a(20637062931344L);

   public List m_6_R0(Object[] var1) {
      return this.fd_2_271;
   }

   public int m_2_816(Object[] var1) {
      return this.fd_0_269;
   }

   public C_1T_88(String var1, int var2, List var3, int var4) {
      this.fd_6_268 = var1;
      this.fd_4_270 = var2;
      this.fd_2_271 = var3;
      this.fd_0_269 = var4;
   }

   public String m_6_R1(Object[] var1) {
      return this.fd_6_268;
   }

   public void m_6_R2(Object[] var1) {
      this.fd_2_271.forEach(C_09_10::m_6_R0);
   }

   public int m_6_R3(Object[] var1) {
      return this.fd_4_270;
   }

   public Optional m_6_R4(Object[] param1) {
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
      // 0e: checkcast java/lang/String
      // 11: astore 2
      // 12: pop
      // 13: getstatic me/rerere/matrix/C__/C_1T_88.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: aconst_null
      // 1a: astore 6
      // 1c: invokestatic me/rerere/matrix/_/sb.m_2_3534 ()I
      // 1f: aload 0
      // 20: getfield me/rerere/matrix/C__/C_1T_88.fd_2_271 Ljava/util/List;
      // 23: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 28: astore 7
      // 2a: istore 5
      // 2c: aload 7
      // 2e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 33: ifeq ed
      // 36: aload 7
      // 38: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3d: checkcast me/rerere/matrix/C__/C_09_10
      // 40: astore 8
      // 42: aload 8
      // 44: lload 3
      // 45: lconst_0
      // 46: lcmp
      // 47: ifle ef
      // 4a: iload 5
      // 4c: lload 3
      // 4d: lconst_0
      // 4e: lcmp
      // 4f: iflt 57
      // 52: ifeq ef
      // 55: iload 5
      // 57: lload 3
      // 58: lconst_0
      // 59: lcmp
      // 5a: iflt 87
      // 5d: ifeq 85
      // 60: goto 67
      // 63: invokestatic me/rerere/matrix/C__/C_1T_88.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 66: athrow
      // 67: bipush 0
      // 68: anewarray 4
      // 6b: invokevirtual me/rerere/matrix/C__/C_09_10.m_6_R1 ([Ljava/lang/Object;)Ljava/lang/String;
      // 6e: aload 2
      // 6f: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 72: ifne 83
      // 75: goto 7c
      // 78: invokestatic me/rerere/matrix/C__/C_1T_88.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 7b: athrow
      // 7c: goto 2c
      // 7f: invokestatic me/rerere/matrix/C__/C_1T_88.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 82: athrow
      // 83: aload 6
      // 85: iload 5
      // 87: lload 3
      // 88: lconst_0
      // 89: lcmp
      // 8a: iflt ad
      // 8d: ifeq ab
      // 90: ifnonnull a9
      // 93: goto 9a
      // 96: invokestatic me/rerere/matrix/C__/C_1T_88.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // 99: athrow
      // 9a: aload 8
      // 9c: astore 6
      // 9e: iload 5
      // a0: lload 3
      // a1: lconst_0
      // a2: lcmp
      // a3: iflt 33
      // a6: ifne 2c
      // a9: aload 8
      // ab: iload 5
      // ad: lload 3
      // ae: lconst_0
      // af: lcmp
      // b0: iflt b7
      // b3: ifeq e0
      // b6: bipush 0
      // b7: anewarray 4
      // ba: invokevirtual me/rerere/matrix/C__/C_09_10.m_6_R0 ([Ljava/lang/Object;)J
      // bd: aload 6
      // bf: bipush 0
      // c0: anewarray 4
      // c3: invokevirtual me/rerere/matrix/C__/C_09_10.m_6_R0 ([Ljava/lang/Object;)J
      // c6: lcmp
      // c7: lload 3
      // c8: lconst_0
      // c9: lcmp
      // ca: ifle e4
      // cd: ifge e2
      // d0: goto d7
      // d3: invokestatic me/rerere/matrix/C__/C_1T_88.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // d6: athrow
      // d7: aload 8
      // d9: goto e0
      // dc: invokestatic me/rerere/matrix/C__/C_1T_88.a (Lme/rerere/matrix/_/ls;)Lme/rerere/matrix/_/ls;
      // df: athrow
      // e0: astore 6
      // e2: iload 5
      // e4: lload 3
      // e5: lconst_0
      // e6: lcmp
      // e7: iflt 33
      // ea: ifne 2c
      // ed: aload 6
      // ef: invokestatic java/util/Optional.ofNullable (Ljava/lang/Object;)Ljava/util/Optional;
      // f2: areturn
      // try (32 -> 49): 50 me/rerere/matrix/_/ls
      // try (43 -> 58): 59 me/rerere/matrix/_/ls
      // try (52 -> 62): 62 me/rerere/matrix/_/ls
      // try (65 -> 72): 73 me/rerere/matrix/_/ls
      // try (84 -> 103): 104 me/rerere/matrix/_/ls
      // try (90 -> 107): 108 me/rerere/matrix/_/ls
   }

   private static ls a(ls var0) {
      return var0;
   }
}
