package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.a_;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.bb;
import me.rerere.matrix._.e;
import me.rerere.matrix._.fb;
import me.rerere.matrix._.qc;
import me.rerere.matrix._.sb;
import me.rerere.matrix.thirdparty.kotlin.collections.CollectionsKt;
import me.rerere.matrix.thirdparty.kotlin.jvm.internal.Intrinsics;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectList;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.bukkit.World;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_20_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_20_R1.block.CraftBlock;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_20_R1.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class C_0w_60 implements e {
   @NotNull
   private final MethodHandle fd_6_155;
   @NotNull
   private final MethodHandle fd_6y_156;
   @NotNull
   private final MethodHandle fd_4_157;
   @NotNull
   private final MethodHandle fd_0_158;
   @NotNull
   private final MethodHandle fd_6g_159;
   @NotNull
   private final MethodHandle fd_2_160;
   @NotNull
   private final MethodHandle fd_3_161;
   @NotNull
   private final MethodHandle fd_5_162;
   @NotNull
   private final MethodHandle fd_6x_163;
   @NotNull
   private final MethodHandle fd_6C_164;
   @NotNull
   private final MethodHandle fd_7_165;
   @NotNull
   private final MethodHandle fd_8_166;
   @NotNull
   private final MethodHandle fd_9_167;
   private static Matrix[] fd_1_168;
   private static final long a = aq.a(-5970294810180915776L, 4560091472789798271L, MethodHandles.lookup().lookupClass()).a(61442348741915L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   public boolean m_6_561(@NotNull Entity var1) {
      return var1.isOnGround();
   }

   @Override
   public float h(@NotNull Entity var1, boolean var2, @NotNull Vector var3) {
      long var4 = a ^ 137764186794036L;
      Intrinsics.checkNotNull(var1, b(7633, 5065663956408477892L ^ var4));
      net.minecraft.world.entity.Entity var6 = ((CraftEntity)var1).getHandle();
      World var10000 = ((CraftEntity)var1).getWorld();
      Intrinsics.checkNotNull(var10000, b(10045, 799388378491621951L ^ var4));
      WorldServer var7 = ((CraftWorld)var10000).getHandle();
      this.fd_0_158.invoke((net.minecraft.world.entity.Entity)var6, (boolean)var2, (Vec3D)(new Vec3D(var3.getX(), var3.getY(), var3.getZ())));
      Object var8 = (Object)this.fd_8_166.invoke((net.minecraft.world.entity.Entity)var6);
      Object var9 = (Object)this.fd_6g_159.invoke((WorldServer)var7, (Object)var8);
      return (float)this.fd_7_165.invoke((Object)(Object)this.fd_4_157.invoke((Object)var9));
   }

   public int m_6_562(@NotNull ItemStack var1, @NotNull LivingEntity var2, long var3) {
      net.minecraft.world.item.ItemStack var5 = CraftItemStack.asNMSCopy(var1);
      return (int)this.fd_6C_164.invoke((int)var5.d(), (net.minecraft.world.item.ItemStack)var5);
   }

   @NotNull
   public sb m_6_563(@NotNull Block var1) {
      BoundingBox var2 = var1.getBoundingBox();
      return new sb(var2.getMinX(), var2.getMinY(), var2.getMinZ(), var2.getMaxX(), var2.getMaxY(), var2.getMaxZ());
   }

   @Override
   public float h(@NotNull LivingEntity var1) {
      AttributeInstance var10000 = var1.getAttribute(bb.radius.m_1_2526(new Object[0]));
      Intrinsics.checkNotNull(var10000);
      return (float)var10000.getValue();
   }

   @NotNull
   public sb[] m_6_564(long var1, @NotNull Block var3, @NotNull fb var4) {
      World var10000 = var3.getWorld();
      Intrinsics.checkNotNull(var10000, b(19556, 5331548351336310939L ^ var1));
      WorldServer var5 = ((CraftWorld)var10000).getHandle();
      Object var6 = (Object)this.fd_6x_163.invoke((int)var3.getX(), (int)var3.getY(), (int)var3.getZ());
      Object var7 = (Object)this.fd_6g_159.invoke((WorldServer)var5, (Object)var6);
      VoxelShape var8 = var4 == fb.radius
         ? (VoxelShape)this.fd_6_155.invoke((Object)var7, (WorldServer)var5, (Object)var6)
         : (VoxelShape)this.fd_5_162.invoke((Object)var7, (WorldServer)var5, (Object)var6);
      List var9 = var8.d();
      sb[] var10 = new sb[var9.size()];
      int var11 = 0;

      for (AxisAlignedBB var13 : var9) {
         var10[var11++] = new sb(
            var3.getX() + var13.a, var3.getY() + var13.b, var3.getZ() + var13.c, var3.getX() + var13.d, var3.getY() + var13.e, var3.getZ() + var13.f
         );
      }

      return var10;
   }

   public void m_6_565(long var1, byte var3, @NotNull Player var4) {
      long var5 = var1 << 8 | (long)var3 << 56 >>> 56;
      Intrinsics.checkNotNull(var4, b(13717, 7850964802503058552L ^ var5));
      EntityPlayer var7 = ((CraftPlayer)var4).getHandle();
      this.fd_2_160.invoke((EntityPlayer)var7);
   }

   @Nullable
   public C_6E_258 m_6_566(@NotNull World var1, @NotNull Vector var2, @NotNull Vector var3, double var4) {
      RayTraceResult var10000 = var1.rayTraceBlocks(var2.toLocation(var1), var3, var4);
      if (var10000 == null) {
         return null;
      }

      RayTraceResult var6 = var10000;
      return new C_6E_258(var6.getHitPosition(), var6.getHitBlock(), var6.getHitEntity(), var6.getHitBlockFace());
   }

   public boolean m_6_567(@NotNull World var1, int var2, int var3) {
      return var1.isChunkLoaded(var2, var3);
   }

   public C_0w_60() {
      long var1 = a ^ 104257890433943L;
      long var3 = var1 ^ 70448867008190L;
      long var5 = (var1 ^ 50635388620615L) >>> 8;
      int var7 = (int)((var1 ^ 50635388620615L) << 56 >>> 56);
      super();
      Class var10001 = qc.m_2_3322(var3, b(11708, 9212518405328669452L ^ var1));
      Class[] var10004 = new Class[0];
      this.fd_2_160 = qc.h(var10001.getDeclaredMethod(a_.b("C", var10001, var10004), var10004));
      var10001 = qc.m_2_3322(var3, b(28215, 1272841309017196680L ^ var1));
      Class[] var8 = new Class[]{int.class, int.class, int.class};
      this.fd_6x_163 = qc.m_6_3316(var10001.getDeclaredConstructor(var8));
      Method[] var9 = qc.m_2_3322(var3, b(20690, 6860836823101929062L ^ var1)).getDeclaredMethods();
      C_0w_60 var19 = this;
      boolean var10 = false;
      int var11 = 0;
      int var12 = var9.length;

      Method var10000;
      while (true) {
         if (var11 >= var12) {
            var10000 = null;
            break;
         }

         Method var13 = var9[var11];
         Method var14 = var13;
         boolean var15 = false;
         if (Intrinsics.areEqual(var14.getName(), b(22752, 2853789714394938969L ^ var1))) {
            var10000 = var13;
            break;
         }

         var11++;
      }

      Method var20 = var10000;
      if (var20 != null) {
         MethodHandle var30 = qc.h(var20);
         if (var30 != null) {
            var19.fd_6g_159 = var30;
            var9 = qc.m_2_3322(var3, b(26942, 7824137139686625176L ^ var1)).getDeclaredMethods();
            var19 = this;
            var10 = false;
            var11 = 0;
            var12 = var9.length;

            while (true) {
               if (var11 >= var12) {
                  var10000 = null;
                  break;
               }

               Method var71 = var9[var11];
               Method var79 = var71;
               boolean var87 = false;
               if (Intrinsics.areEqual(var79.getName(), "j") && var79.getParameterCount() == 2) {
                  var10000 = var71;
                  break;
               }

               var11++;
            }

            Method var21 = var10000;
            if (var21 != null) {
               MethodHandle var32 = qc.h(var21);
               if (var32 != null) {
                  var19.fd_6_155 = var32;
                  var9 = qc.m_2_3322(var3, b(6921, 8681794350454095290L ^ var1)).getDeclaredMethods();
                  var19 = this;
                  var10 = false;
                  var11 = 0;
                  var12 = var9.length;

                  while (true) {
                     if (var11 >= var12) {
                        var10000 = null;
                        break;
                     }

                     Method var72 = var9[var11];
                     Method var80 = var72;
                     boolean var88 = false;
                     if (Intrinsics.areEqual(var80.getName(), "k") && var80.getParameterCount() == 2) {
                        var10000 = var72;
                        break;
                     }

                     var11++;
                  }

                  Method var22 = var10000;
                  if (var22 != null) {
                     MethodHandle var34 = qc.h(var22);
                     if (var34 != null) {
                        var19.fd_5_162 = var34;
                        var10001 = qc.m_2_3322(var3, b(6921, 8681794350454095290L ^ var1));
                        var10004 = new Class[0];
                        this.fd_4_157 = qc.h(var10001.getDeclaredMethod(a_.b("b", var10001, var10004), var10004));
                        var10001 = qc.m_2_3322(var3, b(16077, 6138675224360163425L ^ var1));
                        var8 = new Class[]{boolean.class};
                        this.fd_3_161 = qc.h(var10001.getDeclaredMethod(a_.b("c", var10001, var8), var8));
                        var9 = qc.m_2_3322(var3, b(3258, 255519159459654151L ^ var1)).getDeclaredMethods();
                        var19 = this;
                        var10 = false;
                        var11 = 0;
                        var12 = var9.length;

                        while (true) {
                           if (var11 >= var12) {
                              var10000 = null;
                              break;
                           }

                           Method var73 = var9[var11];
                           Method var81 = var73;
                           boolean var89 = false;
                           if (Intrinsics.areEqual(var81.getName(), "h")
                              && Intrinsics.areEqual(var81.getReturnType(), float.class)
                              && var81.getParameterCount() == 0) {
                              var10000 = var73;
                              break;
                           }

                           var11++;
                        }

                        Method var24 = var10000;
                        if (var24 != null) {
                           MethodHandle var36 = qc.h(var24);
                           if (var36 != null) {
                              var19.fd_7_165 = var36;
                              var9 = qc.m_2_3322(var3, b(30473, 180570731717513645L ^ var1)).getDeclaredMethods();
                              var19 = this;
                              var10 = false;
                              var11 = 0;
                              var12 = var9.length;

                              while (true) {
                                 if (var11 >= var12) {
                                    var10000 = null;
                                    break;
                                 }

                                 Method var74 = var9[var11];
                                 Method var82 = var74;
                                 boolean var90 = false;
                                 if (Intrinsics.areEqual(var82.getReturnType().getSimpleName(), b(28385, 1672875963117914203L ^ var1))) {
                                    var10000 = var74;
                                    break;
                                 }

                                 var11++;
                              }

                              Method var25 = var10000;
                              if (var25 != null) {
                                 MethodHandle var38 = qc.h(var25);
                                 if (var38 != null) {
                                    var19.fd_6y_156 = var38;
                                    var9 = qc.m_2_3322(var3, b(11127, 8572474903277899202L ^ var1)).getDeclaredMethods();
                                    var19 = this;
                                    var10 = false;
                                    var11 = 0;
                                    var12 = var9.length;

                                    while (true) {
                                       if (var11 >= var12) {
                                          var10000 = null;
                                          break;
                                       }

                                       Method var75 = var9[var11];
                                       Method var83 = var75;
                                       boolean var91 = false;
                                       if (Intrinsics.areEqual(var83.getReturnType(), int.class)
                                          && var83.getParameterCount() == 1
                                          && Intrinsics.areEqual(var83.getParameterTypes()[0], net.minecraft.world.item.ItemStack.class)) {
                                          var10000 = var75;
                                          break;
                                       }

                                       var11++;
                                    }

                                    Method var26 = var10000;
                                    if (var26 != null) {
                                       MethodHandle var40 = qc.h(var26);
                                       if (var40 != null) {
                                          var19.fd_6C_164 = var40;
                                          Field[] var41 = qc.m_2_3322(var3, b(9812, 2550046011123007724L ^ var1)).getDeclaredFields();
                                          var19 = this;
                                          var10 = false;
                                          Field[] var60 = var41;
                                          var var68 = new ArrayList();
                                          boolean var76 = false;
                                          int var84 = 0;

                                          for (int var92 = var60.length; var84 < var92; var84++) {
                                             Field var16 = var60[var84];
                                             Field var17 = var16;
                                             boolean var18 = false;
                                             if (Intrinsics.areEqual(var17.getType(), int.class) && !Modifier.isStatic(var17.getModifiers())) {
                                                var68.add(var16);
                                             }
                                          }

                                          Field var27 = (Field)CollectionsKt.getOrNull(var68, 1);
                                          if (var27 != null) {
                                             MethodHandle var42 = qc.m_6_3318(var5, var27, (byte)var7);
                                             if (var42 != null) {
                                                var19.fd_9_167 = var42;
                                                var9 = qc.m_2_3322(var3, b(3434, 4876764740828638173L ^ var1)).getDeclaredMethods();
                                                var19 = this;
                                                var10 = false;
                                                var11 = 0;
                                                var12 = var9.length;

                                                while (true) {
                                                   if (var11 >= var12) {
                                                      var10000 = null;
                                                      break;
                                                   }

                                                   Method var77 = var9[var11];
                                                   Method var85 = var77;
                                                   boolean var93 = false;
                                                   if (Intrinsics.areEqual(var85.getName(), b(21294, 6576269047321195911L ^ var1))
                                                      && var85.getParameterCount() == 0
                                                      && Modifier.isProtected(var85.getModifiers())) {
                                                      var10000 = var77;
                                                      break;
                                                   }

                                                   var11++;
                                                }

                                                Method var28 = var10000;
                                                if (var28 != null) {
                                                   MethodHandle var44 = qc.h(var28);
                                                   if (var44 != null) {
                                                      var19.fd_8_166 = var44;
                                                      var9 = qc.m_2_3322(var3, b(3434, 4876764740828638173L ^ var1)).getDeclaredMethods();
                                                      var19 = this;
                                                      var10 = false;
                                                      var11 = 0;
                                                      var12 = var9.length;

                                                      while (true) {
                                                         if (var11 >= var12) {
                                                            var10000 = null;
                                                            break;
                                                         }

                                                         Method var78 = var9[var11];
                                                         Method var86 = var78;
                                                         boolean var94 = false;
                                                         if (Intrinsics.areEqual(var86.getName(), "b")
                                                            && var86.getParameterCount() == 2
                                                            && Modifier.isProtected(var86.getModifiers())
                                                            && Intrinsics.areEqual(var86.getReturnType(), void.class)
                                                            && Intrinsics.areEqual(var86.getParameterTypes()[1], Vec3D.class)) {
                                                            var10000 = var78;
                                                            break;
                                                         }

                                                         var11++;
                                                      }

                                                      Method var29 = var10000;
                                                      if (var29 != null) {
                                                         MethodHandle var46 = qc.h(var29);
                                                         if (var46 != null) {
                                                            var19.fd_0_158 = var46;
                                                            return;
                                                         }
                                                      }

                                                      throw new IllegalStateException(b(6909, 3869194239269780568L ^ var1).toString());
                                                   }
                                                }

                                                throw new IllegalStateException(b(23222, 4389625793527118878L ^ var1).toString());
                                             }
                                          }

                                          throw new IllegalStateException(b(5779, 6208226771336212531L ^ var1).toString());
                                       }
                                    }

                                    throw new IllegalStateException(b(15089, 5021632183640955983L ^ var1).toString());
                                 }
                              }

                              throw new IllegalStateException(b(17120, 6369769170558346319L ^ var1).toString());
                           }
                        }

                        throw new IllegalStateException(b(17239, 8282316453490648555L ^ var1).toString());
                     }
                  }

                  throw new IllegalStateException(b(8872, 2446558307443704858L ^ var1).toString());
               }
            }

            throw new IllegalStateException(b(20840, 1961132161953265610L ^ var1).toString());
         }
      }

      throw new IllegalStateException(b(17223, 1099804096366208484L ^ var1).toString());
   }

   public void m_6_568(@NotNull Entity var1, boolean var2, long var3) {
      MethodHandle var10000 = this.fd_3_161;
      Intrinsics.checkNotNull(var1, b(4744, 3790510466646176644L ^ var3));
      var10000.invoke((net.minecraft.world.entity.Entity)((CraftEntity)var1).getHandle(), (boolean)var2);
   }

   public float m_6_569(@NotNull Player var1, long var2, @NotNull Block var4) {
      return var4.getBreakSpeed(var1);
   }

   @NotNull
   public Object m_6_570(@NotNull Block var1, long var2, byte var4) {
      long var5 = var2 << 8 | (long)var4 << 56 >>> 56;
      Intrinsics.checkNotNull(var1, b(3898, 4250930435193739450L ^ var5));
      CraftBlock var7 = (CraftBlock)var1;
      return (Object)this.fd_4_157.invoke((IBlockData)var7.getNMS());
   }

   @Override
   public boolean h(@NotNull Player var1) {
      return var1.isHandRaised();
   }

   @Override
   public float h(@NotNull Block var1) {
      long var2 = a ^ 78749945113664L;
      long var4 = (var2 ^ 27402375735020L) >>> 8;
      int var6 = (int)((var2 ^ 27402375735020L) << 56 >>> 56);
      Object var7 = this.m_6_570(var1, var4, (byte)var6);
      return (float)this.fd_7_165.invoke((Object)var7);
   }

   public int m_6_571(long var1, @NotNull Player var3, @NotNull PotionEffectType var4) {
      Intrinsics.checkNotNull(var3, b(15768, 404388922332830756L ^ var1));
      EntityPlayer var5 = ((CraftPlayer)var3).getHandle();
      MobEffectList var10001 = MobEffectList.a(var4.getId());
      Intrinsics.checkNotNull(var10001);
      MobEffect var6 = var5.b(var10001);
      return var6 == null ? 0 : (int)this.fd_9_167.invoke((MobEffect)var6) + 1;
   }

   @NotNull
   public sb m_6_572(long var1, @NotNull Entity var3) {
      BoundingBox var4 = var3.getBoundingBox();
      return new sb(var4.getMinX(), var4.getMinY(), var4.getMinZ(), var4.getMaxX(), var4.getMaxY(), var4.getMaxZ());
   }

   public static void m_6_573(Matrix[] var0) {
      fd_1_168 = var0;
   }

   public static Matrix[] m_6_574() {
      return fd_1_168;
   }

   static {
      Matrix[] var10000 = new Matrix[4];
      m_6_573(var10000);
      long var0 = a ^ 109331190026914L;
      Cipher var2;
      Cipher var13 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[30];
      int var7 = 0;
      String var6 = "v\u0092ùHN-VúæÇ\u0081¿ÓZ\u007fU/\u0085\u001f\"ª.k\u008c´{V\u009c8üäûIÙF\u0005J\u007f\u001b]\u0018$m\u0084?J<·o\u00985ú\u008eíµ=enf\u0014\u001f /\u008b8\u0080ÁTÎ\u0002\u008dx\u00830~Ht%\u0085½#\u000e\u0093ëc¡Ë\u0015E£èh(ËiÇ7©\u009a\u009bp1Ü\u008d¤ñoËÙ\u000f\u0001ñÓÒ¤ÁüÄ¨®\u001dff[Í\u001e\u009còçAü]%t)P--ãÿU\u0082f{\u008fÂÊ\u009ez*\u0001»kzümÊ\u0013\u0005\u0095[É/°-}2ºà\u0007°Å\u0080\u000b:±\u0017\u00861ËóÆk\u0081¤G\u0085Í\u0090 dC\u0087ë(}\u001a®ÿýC\u008f_oÖ÷á²\nw\u000b²)çHØË¬<FZkÿM¯\u001cç\u007f³#zz\"Å\u00980>µ\u0007\u0016ñ\u0093õÎ\u0010Õ@èÜµ\u0015\u0018¿ZU)Ô\u0089&¬Ó£j\u0082n\r\u00adGÆ\u0097\u0090ªE¬â\tûró+Åó©\u001f\u0080U=áÅ\u009a¶\u0003O\u0019è\u0018\u009d\u001bS\u0080\nÅÌå7SBfÄ.lá³v:\b¾ÄBeb²ë\u000e<\u0087\u009eÑ¦ZÛ\u0005\u008b\u0084ý£Ç×Øcë6D\nqÎÿZ6mi0fóL]$Ø¥D¡\u0084¡ùé\u000eµB\u001b\u0016Õ²:}\u0004àÀ\u0014þl\u0088dó:VÕK\u0004Kf\u0084\r\u008eI\u0092\u007f\u0012_Iþ¡\u0005}ì\u0088±\u00917\"\u000e`·\u008d@à,S6\u0083\\t\u0094ÑE\r\u0092º\u0085õ\u0012\u008aµ°ÊDó\u008d¨\u0001Ú´B±Fr\u0090\u008f\"\u0012ýulÞ¿\u009bqæ\u009a\u0011\u0096\b½\u0007\rÁ¶óä¶Jº\u0098Ù\u0089\u0087\u0000þ\u008aX¯¬ø4ÖSò!JÞ\u009bÄ½S»\u0090¾ðï QÀ\u008fNN;³í\u0015\u0011\u0011!iH\u0094\u0019ª\u009e=ø·?ï¯\u0011(5³´Ì\u001c96ù¡\u0090ÇØ0\u0087\u0095Ö\u009eé\u009b\\4uÅ\u0097gõXæ\u0006Ù¢Æ*ki\r\u0015ab\u008d=B8U±½ã\u0096ö\u009aÛêdþ\"\u009e\u001a\u001c|©\u0092FBm£Û\r'Ã\u000eF\u0082orÞ\u0085AxPc\u0004} $ëi?\u000fê\b±\u0080ß\u0015\u0018\u009bÞ®¬(\u00ad\u009d&\u0001\u009eÃ/\u000bpU\u0092\u0018$öÊP2\u0098\u001a\\ðØ=*X\u009a  QShêúê^P\u0015v·CPÞö\\\u0083ÙÚë¹Ñ¯-¿C\u0002ãõwP\u0084¢zü\u0006\u000e[¬ËæÁNV¿\"0Í'1C÷Z¼\u0019¯Â¾\u009cÚDè·÷Ù\u0087ó\u0091Úç\u0005\u000795¾\u0004\u009d©\u007f\u0006½?4\b\u000e\u009bV{àIX\u0088Ò(_ÚïV\u0006{F|ÑU¼Hú(VÒh}x\u0016\u0099- ù'Jõ\u009dMÕÎE\u008a\u0090)\u008b\ftló(1Ê\u0090\n\u0018êg|Iu×D¯h)åÇP\u001bÄ>ÙB¾Jäx'UãÊ±\u008c,c¾¿à z\u0010\\¸Q&£Q¢F!µ\u0013¹ukÃ¢ ®¯\u0094ÐRø=ü(@\u0090ëÓø»6½×òðÕâ\u001a\u0004.DpºE{U°\u0090¥jÐ\u009aógßì¤\u000e\u001e\u0011l¬D\u0097X÷ª¶À§ßY\u009eµ=(è;\u0084°\u0087\u000e-\u0000'Áì\u0000Ýìn\u0092\u0094¯ÜzÒ\u0080:ÑÎGðõV\f\u0088G\u001aX1IÈ\u0019\u0096R\u0088Þ÷\u008bÁà÷â*\u0092ø\u0085×Qû-\u0098\u0006´\u0012 Æ®ka\u0004kIIÕ\n\r*Ë[D\b\u0087òc\u0010ÈÔ\u0014Ï½\u0006O\u0087\u000e\u009cè\u0091{t´^r~¿Á°/³¾\u0084á6Z\u0084\"PRUD\u001b\u0018\u008a«ÇýÂ0vöxdj\u001aÒOÔ\u0002\u0088\u0082¼º\u0081J\u001b\u000f@Nu\u009c|\u001ci\u00ad\u009e\u009aõ7\u0094\u001a\u0090\u001c\u0006\u001aTa\u008eS\u0002É\u007f<\u001a]\u0015½a5ðg4\u001c4}$dvoQ®ô:ÿWG5\u001c¢M\u0093)ñ\u009b\u009a\füjºbKWPQh»XÕ\u001b\\#\u0096\u0097Z\u008d·ù<\u0097=a\u009cY\u0016ÆÉu*\n\u0005\u0080\u0003Ìr\u009cq\u001bã\u008fa\u0015Z\u008c\u0096\u009al÷`)°äÁQÔþlzÉå\u008c6Ì\u0003\u0084Ý¥FýpBº\u0097ã\u0012\\TÂEÔeâ÷¬\u0088óÙº\u001bN«¶ê\u008c\u001b\u009cnó\u0084¥\\O®¢¬ÓöÈi¿-Ôq\u001c\u009fXcÉ¹Z\u0015\u008a(\u0080\u00879C[êYàÞq{ê\u001a\tÿ®S\u0001\u0098ªÖê·\u0005¬\u001dúö@\u0099\u0086\u009bMÀ\u009f=Ñ\u00900\u0005K\u0010d¦Ñg~ÝÞmó\u008c\u0001\u0099sz\u0084\u0088\u008fNàH\u008fª\u007fd\u009eä0°y\u0007\u001ao3¿üÚG\u001b&ÓWh\u009d}¥¹éþ\u0011fÑ\u0098AÌr\u0007Xk\u0010ð\u009fná\\é\u0097ÙdsRé7dp\u008d\u001f\u0081\u0096¥Yû\u0093»F\u0003¤/\u0087ULÄ»iy\u0087éì?×Vb\u0015ûR\u00ad\u009bHÑVï°ÇPÚÔ\"9À\u0000mÑ%ÃnÀc\u0091£\u007f±ÿ·É¤\u0085_¹\u0091\u0081\u0088|R\u0002º\u0096xþO\u00adk\u0012÷\u0014p\u009b<eÛ\u008dy\u0099²Val\u008cÁ>h©û ¦×\u0014\u009b|\\\u009aì¿°u\u0014,\u0085ëd\u009aaÚj\u001bÞÐÙ\u009bNH§; ÝfÇYîÉnõy\u00ad@\u001c\u008cùòªä\u009c\u001eF¹ö\u007f\u0090éÐ\u0099\u0005»K&yqþç|àÃ¥ÅV\u0013J\u007fÇ]î\u0015çÕào[\u0094¦wÚ«\u00adîh¥V\u001a@ã\"Þ\u0085§>x\"ú½Ù\u0007>\u0003jú'n2\u0087M\u008a\u008a~0Ï@lÐÄÈ+Ôúlü|C\u0002õ\u0005\u009d\u000eºäT% ¸3ý\u0002ÅâK\u0012|Ô\u0096ý%UWÎ@ö\u0093\u0082\u0098\u00adTÓ\u001cR\u0017ê-ÞÃ\n_\u0088\u000f\u0088s\u0092¯ÙU\fRø\\¿®Æ¢\u0092¡\u0093ãò\u0088¿\u0087\u009dlpNö\u0093E@ÿÎÛ\u001f¹\fÐ¢¢¶ØK]Í¬o(ª¼|=â²¨\u0019u\u0007êÆÅÁ»~°LT\u0089|ä\u0005ãÌyÔvÑ \u009c\u0081×\u0090\u0097«þ\u009eeø\u0088>\u0083øÛy)\u009b\u00ada\u0012Z\tç`¾9-\u0080vÇwd\u0002B\u0012øÈY@Nóq\u009bc\u00158\u0080P\u009eÎö\\àQPàOãfÇ\u001bú\u00123\u0012\u0001ýÕ{\u0088!´ßZÎÜRN\u009fú£\u0015²ü\u0003\u0005\u000bÎä~\u00adq¿øB³ 8I]/\u0081z\u0088\u0096\u000bb\u0007\u0015¼·\f\t<ÿ&\u0082\"õ\u0094EÍEÜh\u0011ßãU\u009fJN\u0014Ñe»\u0002È\u0016qgl'K§\u0001\u0080N6F°|E¦7ê\u000b1\u008c\u0080CÒÂ2;§l\u000b:9*~\u00138Ä$ZJ\u001aNª\u000ee6å\u001dÜNI\u0006ÓJù\u000fÅ\u0081\u000f\nlÜ\u0095\u00ad\b\u00ad\u0002`\u0090ö\u00035ýC\u0085\u009cN\u008d\u008cÐ\u0006Û\u00adÁÙëøO8\u001d\u0097YÎZí\u001b8w\u0013Ì\u0092\u0011Ì4¤\"ÑóÃ´\u0007\u000eD8\u0092\u001b\u0087v.)9¹\u0087\u008c\fi\u0015a>\u0082\u0097\u0087\u0083ÿ^\u0010nP¹ý&ò;I\u0005\u0000\u008f{×S\u0095\u0099ê\u0098F\u007f»%è¾Ã: \u0012\u009e+ÆvïßªýÉ¹\u0090\r¥édW\u0089Õ<\u001b?ò\u008aÐ\u0000\u0007àï+Ò3\u008d]uP:3oµ¸ÿ¶f\u0005\u0087Ò\u0098¸Q9¾\u0000H\u009f";
      int var8 = "v\u0092ùHN-VúæÇ\u0081¿ÓZ\u007fU/\u0085\u001f\"ª.k\u008c´{V\u009c8üäûIÙF\u0005J\u007f\u001b]\u0018$m\u0084?J<·o\u00985ú\u008eíµ=enf\u0014\u001f /\u008b8\u0080ÁTÎ\u0002\u008dx\u00830~Ht%\u0085½#\u000e\u0093ëc¡Ë\u0015E£èh(ËiÇ7©\u009a\u009bp1Ü\u008d¤ñoËÙ\u000f\u0001ñÓÒ¤ÁüÄ¨®\u001dff[Í\u001e\u009còçAü]%t)P--ãÿU\u0082f{\u008fÂÊ\u009ez*\u0001»kzümÊ\u0013\u0005\u0095[É/°-}2ºà\u0007°Å\u0080\u000b:±\u0017\u00861ËóÆk\u0081¤G\u0085Í\u0090 dC\u0087ë(}\u001a®ÿýC\u008f_oÖ÷á²\nw\u000b²)çHØË¬<FZkÿM¯\u001cç\u007f³#zz\"Å\u00980>µ\u0007\u0016ñ\u0093õÎ\u0010Õ@èÜµ\u0015\u0018¿ZU)Ô\u0089&¬Ó£j\u0082n\r\u00adGÆ\u0097\u0090ªE¬â\tûró+Åó©\u001f\u0080U=áÅ\u009a¶\u0003O\u0019è\u0018\u009d\u001bS\u0080\nÅÌå7SBfÄ.lá³v:\b¾ÄBeb²ë\u000e<\u0087\u009eÑ¦ZÛ\u0005\u008b\u0084ý£Ç×Øcë6D\nqÎÿZ6mi0fóL]$Ø¥D¡\u0084¡ùé\u000eµB\u001b\u0016Õ²:}\u0004àÀ\u0014þl\u0088dó:VÕK\u0004Kf\u0084\r\u008eI\u0092\u007f\u0012_Iþ¡\u0005}ì\u0088±\u00917\"\u000e`·\u008d@à,S6\u0083\\t\u0094ÑE\r\u0092º\u0085õ\u0012\u008aµ°ÊDó\u008d¨\u0001Ú´B±Fr\u0090\u008f\"\u0012ýulÞ¿\u009bqæ\u009a\u0011\u0096\b½\u0007\rÁ¶óä¶Jº\u0098Ù\u0089\u0087\u0000þ\u008aX¯¬ø4ÖSò!JÞ\u009bÄ½S»\u0090¾ðï QÀ\u008fNN;³í\u0015\u0011\u0011!iH\u0094\u0019ª\u009e=ø·?ï¯\u0011(5³´Ì\u001c96ù¡\u0090ÇØ0\u0087\u0095Ö\u009eé\u009b\\4uÅ\u0097gõXæ\u0006Ù¢Æ*ki\r\u0015ab\u008d=B8U±½ã\u0096ö\u009aÛêdþ\"\u009e\u001a\u001c|©\u0092FBm£Û\r'Ã\u000eF\u0082orÞ\u0085AxPc\u0004} $ëi?\u000fê\b±\u0080ß\u0015\u0018\u009bÞ®¬(\u00ad\u009d&\u0001\u009eÃ/\u000bpU\u0092\u0018$öÊP2\u0098\u001a\\ðØ=*X\u009a  QShêúê^P\u0015v·CPÞö\\\u0083ÙÚë¹Ñ¯-¿C\u0002ãõwP\u0084¢zü\u0006\u000e[¬ËæÁNV¿\"0Í'1C÷Z¼\u0019¯Â¾\u009cÚDè·÷Ù\u0087ó\u0091Úç\u0005\u000795¾\u0004\u009d©\u007f\u0006½?4\b\u000e\u009bV{àIX\u0088Ò(_ÚïV\u0006{F|ÑU¼Hú(VÒh}x\u0016\u0099- ù'Jõ\u009dMÕÎE\u008a\u0090)\u008b\ftló(1Ê\u0090\n\u0018êg|Iu×D¯h)åÇP\u001bÄ>ÙB¾Jäx'UãÊ±\u008c,c¾¿à z\u0010\\¸Q&£Q¢F!µ\u0013¹ukÃ¢ ®¯\u0094ÐRø=ü(@\u0090ëÓø»6½×òðÕâ\u001a\u0004.DpºE{U°\u0090¥jÐ\u009aógßì¤\u000e\u001e\u0011l¬D\u0097X÷ª¶À§ßY\u009eµ=(è;\u0084°\u0087\u000e-\u0000'Áì\u0000Ýìn\u0092\u0094¯ÜzÒ\u0080:ÑÎGðõV\f\u0088G\u001aX1IÈ\u0019\u0096R\u0088Þ÷\u008bÁà÷â*\u0092ø\u0085×Qû-\u0098\u0006´\u0012 Æ®ka\u0004kIIÕ\n\r*Ë[D\b\u0087òc\u0010ÈÔ\u0014Ï½\u0006O\u0087\u000e\u009cè\u0091{t´^r~¿Á°/³¾\u0084á6Z\u0084\"PRUD\u001b\u0018\u008a«ÇýÂ0vöxdj\u001aÒOÔ\u0002\u0088\u0082¼º\u0081J\u001b\u000f@Nu\u009c|\u001ci\u00ad\u009e\u009aõ7\u0094\u001a\u0090\u001c\u0006\u001aTa\u008eS\u0002É\u007f<\u001a]\u0015½a5ðg4\u001c4}$dvoQ®ô:ÿWG5\u001c¢M\u0093)ñ\u009b\u009a\füjºbKWPQh»XÕ\u001b\\#\u0096\u0097Z\u008d·ù<\u0097=a\u009cY\u0016ÆÉu*\n\u0005\u0080\u0003Ìr\u009cq\u001bã\u008fa\u0015Z\u008c\u0096\u009al÷`)°äÁQÔþlzÉå\u008c6Ì\u0003\u0084Ý¥FýpBº\u0097ã\u0012\\TÂEÔeâ÷¬\u0088óÙº\u001bN«¶ê\u008c\u001b\u009cnó\u0084¥\\O®¢¬ÓöÈi¿-Ôq\u001c\u009fXcÉ¹Z\u0015\u008a(\u0080\u00879C[êYàÞq{ê\u001a\tÿ®S\u0001\u0098ªÖê·\u0005¬\u001dúö@\u0099\u0086\u009bMÀ\u009f=Ñ\u00900\u0005K\u0010d¦Ñg~ÝÞmó\u008c\u0001\u0099sz\u0084\u0088\u008fNàH\u008fª\u007fd\u009eä0°y\u0007\u001ao3¿üÚG\u001b&ÓWh\u009d}¥¹éþ\u0011fÑ\u0098AÌr\u0007Xk\u0010ð\u009fná\\é\u0097ÙdsRé7dp\u008d\u001f\u0081\u0096¥Yû\u0093»F\u0003¤/\u0087ULÄ»iy\u0087éì?×Vb\u0015ûR\u00ad\u009bHÑVï°ÇPÚÔ\"9À\u0000mÑ%ÃnÀc\u0091£\u007f±ÿ·É¤\u0085_¹\u0091\u0081\u0088|R\u0002º\u0096xþO\u00adk\u0012÷\u0014p\u009b<eÛ\u008dy\u0099²Val\u008cÁ>h©û ¦×\u0014\u009b|\\\u009aì¿°u\u0014,\u0085ëd\u009aaÚj\u001bÞÐÙ\u009bNH§; ÝfÇYîÉnõy\u00ad@\u001c\u008cùòªä\u009c\u001eF¹ö\u007f\u0090éÐ\u0099\u0005»K&yqþç|àÃ¥ÅV\u0013J\u007fÇ]î\u0015çÕào[\u0094¦wÚ«\u00adîh¥V\u001a@ã\"Þ\u0085§>x\"ú½Ù\u0007>\u0003jú'n2\u0087M\u008a\u008a~0Ï@lÐÄÈ+Ôúlü|C\u0002õ\u0005\u009d\u000eºäT% ¸3ý\u0002ÅâK\u0012|Ô\u0096ý%UWÎ@ö\u0093\u0082\u0098\u00adTÓ\u001cR\u0017ê-ÞÃ\n_\u0088\u000f\u0088s\u0092¯ÙU\fRø\\¿®Æ¢\u0092¡\u0093ãò\u0088¿\u0087\u009dlpNö\u0093E@ÿÎÛ\u001f¹\fÐ¢¢¶ØK]Í¬o(ª¼|=â²¨\u0019u\u0007êÆÅÁ»~°LT\u0089|ä\u0005ãÌyÔvÑ \u009c\u0081×\u0090\u0097«þ\u009eeø\u0088>\u0083øÛy)\u009b\u00ada\u0012Z\tç`¾9-\u0080vÇwd\u0002B\u0012øÈY@Nóq\u009bc\u00158\u0080P\u009eÎö\\àQPàOãfÇ\u001bú\u00123\u0012\u0001ýÕ{\u0088!´ßZÎÜRN\u009fú£\u0015²ü\u0003\u0005\u000bÎä~\u00adq¿øB³ 8I]/\u0081z\u0088\u0096\u000bb\u0007\u0015¼·\f\t<ÿ&\u0082\"õ\u0094EÍEÜh\u0011ßãU\u009fJN\u0014Ñe»\u0002È\u0016qgl'K§\u0001\u0080N6F°|E¦7ê\u000b1\u008c\u0080CÒÂ2;§l\u000b:9*~\u00138Ä$ZJ\u001aNª\u000ee6å\u001dÜNI\u0006ÓJù\u000fÅ\u0081\u000f\nlÜ\u0095\u00ad\b\u00ad\u0002`\u0090ö\u00035ýC\u0085\u009cN\u008d\u008cÐ\u0006Û\u00adÁÙëøO8\u001d\u0097YÎZí\u001b8w\u0013Ì\u0092\u0011Ì4¤\"ÑóÃ´\u0007\u000eD8\u0092\u001b\u0087v.)9¹\u0087\u008c\fi\u0015a>\u0082\u0097\u0087\u0083ÿ^\u0010nP¹ý&ò;I\u0005\u0000\u008f{×S\u0095\u0099ê\u0098F\u007f»%è¾Ã: \u0012\u009e+ÆvïßªýÉ¹\u0090\r¥édW\u0089Õ<\u001b?ò\u008aÐ\u0000\u0007àï+Ò3\u008d]uP:3oµ¸ÿ¶f\u0005\u0087Ò\u0098¸Q9¾\u0000H\u009f"
         .length();
      char var5 = '(';
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var20;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     g = new String[30];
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

                  var6 = "½\u0011¡::!Ç\u009f\u0089\u001c~\\\u0098\u0016.1Íh~Õ°ø\u0011a\u0019ÖAK\u0090\tg\u0004&:\u000bßÖ\u0081\u0089u\tej\u009fj@f^Þë\u001dÞaÅ°½HÍZh\u00adÖ\u001fA\u0010¥òx\u00ad¯%.{ÊèW$ªm±:";
                  var8 = "½\u0011¡::!Ç\u009f\u0089\u001c~\\\u0098\u0016.1Íh~Õ°ø\u0011a\u0019ÖAK\u0090\tg\u0004&:\u000bßÖ\u0081\u0089u\tej\u009fj@f^Þë\u001dÞaÅ°½HÍZh\u00adÖ\u001fA\u0010¥òx\u00ad¯%.{ÊèW$ªm±:"
                     .length();
                  var5 = '@';
                  var12 = -1;
            }

            var14 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30799;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("me/rerere/matrix/_/0w", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("me/rerere/matrix/_/0w" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
