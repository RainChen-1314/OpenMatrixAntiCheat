package me.rerere.matrix.C__;

import java.util.Map;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public class C_0G_17 {
   private final Map fd_6_65 = C_17_71.m_6_R3(new Object[0]);
   private static String[] fd_2_66;

   @NotNull
   public Map m_6_R0(Object[] var1) {
      return this.fd_6_65;
   }

   @NotNull
   public C_0G_17 m_6_R1(Object[] var1) {
      Object var3 = var1[0];
      Object var2 = var1[1];
      this.fd_6_65.put(var3, var2);
      return this;
   }

   public static void m_6_224(String[] var0) {
      fd_2_66 = var0;
   }

   public static String[] m_6_225() {
      return fd_2_66;
   }

   static {
      if (m_6_225() != null) {
         m_6_224(new String[1]);
      }
   }
}
