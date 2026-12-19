package me.rerere.matrix.C__;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class C_1P_84 {
   public Location fd_1_236;
   public Location fd_9_237;
   public Player fd_2_238;
   public boolean fd_4_239;
   public Location fd_0_240;
   public Vector fd_6_241;
   private static int[] fd_5_242;

   public Location m_6_R0(Object[] var1) {
      return this.fd_1_236;
   }

   public Location m_0_753(Object[] var1) {
      return this.fd_0_240;
   }

   public Location m_2_754(Object[] var1) {
      return this.fd_9_237;
   }

   public Vector m_6_R1(Object[] var1) {
      return this.fd_6_241;
   }

   public Player m_6_R2(Object[] var1) {
      return this.fd_2_238;
   }

   public boolean m_6_R3(Object[] var1) {
      return this.fd_4_239;
   }

   public C_1P_84(Player var1, Location var2, Location var3, Location var4, Vector var5, boolean var6) {
      this.fd_2_238 = var1;
      this.fd_1_236 = var2;
      this.fd_0_240 = var3;
      this.fd_9_237 = var4;
      this.fd_6_241 = var5;
      this.fd_4_239 = var6;
   }

   public static void m_6_755(int[] var0) {
      fd_5_242 = var0;
   }

   public static int[] m_6_756() {
      return fd_5_242;
   }

   static {
      if (m_6_756() == null) {
         m_6_755(new int[1]);
      }
   }
}
