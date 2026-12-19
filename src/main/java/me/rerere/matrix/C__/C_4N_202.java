package me.rerere.matrix.C__;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.rerere.matrix.Matrix;
import me.rerere.matrix._.aq;
import me.rerere.matrix._.jv;
import me.rerere.matrix._.kf;
import me.rerere.matrix._.mk;
import me.rerere.matrix._.n;
import me.rerere.matrix._.nb;
import me.rerere.matrix._.oa;
import me.rerere.matrix._.rb;
import me.rerere.matrix._.w;
import me.rerere.matrix._.wm;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.event.PacketReceiveEvent;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Client;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.PacketWrapper;
import me.rerere.matrix.thirdparty.com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.ItemStack;

public class C_4N_202 extends kf {
   private static boolean fd_6C_754;
   private static int fd_6y_755;
   private static final Set fd_6g_756;
   private boolean fd_3_757;
   private boolean fd_6A_758;
   private boolean fd_7_759;
   private int fd_9_760;
   private long fd_6x_761;
   private static int fd_8_762;
   private static int[] fd_6i_763;
   private static final long a = aq.a(5164675743109426849L, 2350733027066833337L, MethodHandles.lookup().lookupClass()).a(215023182362993L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;

   public void m_6_1765(long var1, @NotNull BlockBreakEvent var3) {
      long var4 = var1 ^ 58682595963868L;
      long var6 = (var1 ^ 105750085033620L) >>> 8;
      int var8 = (int)((var1 ^ 105750085033620L) << 56 >>> 56);
      long var9 = var1 ^ 123611927622938L;
      Player var11 = var3.getPlayer();
      Block var12 = var3.getBlock();
      if (this.fd_6A_758) {
         this.fd_6A_758 = (boolean)d(24214, 8599294883643252564L ^ var1);
         float var13 = Matrix.m_x_R0().m_h_R13().h().m_6_2627(var11, var9, var12);
         int var14 = (int)(1.0F / var13);
         if (this.fd_9_760 < var14 && Math.abs(this.fd_9_760 - var14) <= 1) {
            this.fd_9_760++;
         }

         if (this.fd_3_757 && this.fd_9_760 < var14 && this.fd_9_760 > var14 * 0.75) {
            this.fd_9_760 = var14;
         }

         Optional var15 = oa.m_6_R1(var6, var11, (byte)var8);
         if (var15.isPresent()) {
            ItemStack var16 = (ItemStack)var15.get();
            if (var16.hasItemMeta()
               && Objects.requireNonNull(var16.getItemMeta(), b(19214, 1416806198812686184L ^ var1)).hasEnchant(C_0q_54.fd_6_135.m_6_481(new Object[0]))
               && var16.getItemMeta().getEnchantLevel(C_0q_54.fd_6_135.m_6_481(new Object[0])) > 5) {
               return;
            }
         }

         if (var12.getType() == Material.COBBLESTONE || var12.getType() == Material.STONE) {
            boolean var21 = false;

            for (BlockFace var20 : rb.fd_1_1652) {
               if (var12.getRelative(var20).isLiquid()) {
                  var21 = true;
                  break;
               }
            }

            if (var12.getRelative(BlockFace.UP).isLiquid() || var12.getRelative(BlockFace.DOWN).isLiquid()) {
               var21 = true;
            }

            if (var21) {
               var14 /= 4;
            }
         }

         if (!fd_6g_756.contains(var12.getType())) {
            if (w.z(w.threadCount)
               && this.h().m_h_R17().ordinal() >= me.rerere.matrix._.n.name.ordinal()
               && var11.getItemInHand().getType().name().endsWith(b(10150, 6763136745597819851L ^ var1))) {
               Material var22 = var12.getType();
               if (var22 == Material.HAY_BLOCK || var22 == Material.SPONGE) {
                  return;
               }

               if (w.t(w.token) && var22 == Material.NETHER_WART_BLOCK) {
                  return;
               }
            }

            if (this.h().m_h_R17().ordinal() >= me.rerere.matrix._.n.depth.ordinal()
               || !w.x(w.width)
               || !var12.getType().name().startsWith(b(12806, 1757231370602925676L ^ var1))) {
               if (nb.x() - this.fd_6x_761 <= e(12237, 3797261998616194703L ^ var1) + var14 * e(14448, 1499534994339707187L ^ var1)
                  && this.fd_9_760 >= 2) {
                  var14 = 2;
               }

               if (fd_6C_754 && this.fd_9_760 < var14 && !C_4I_197.m_6_R1(new Object[]{var4})) {
                  String var10001 = b(29053, 529855539475287324L ^ var1);
                  String var10002 = b(19813, 4370947774932005125L ^ var1);
                  String[] var10003 = new String[d(17740, 5561161551843083401L ^ var1)];
                  var10003[0] = b(28321, 3870447678100345539L ^ var1);
                  var10003[1] = String.valueOf(this.fd_9_760);
                  var10003[2] = b(11317, 3337818678268416081L ^ var1);
                  var10003[3] = String.valueOf(var14);
                  var10003[4] = b(13542, 5249631220092323982L ^ var1);
                  var10003[5] = var12.getType().name().toLowerCase();
                  var10003[d(14935, 4849135120591305616L ^ var1)] = "j";
                  var10003[d(25690, 651791729908508059L ^ var1)] = String.valueOf(this.fd_3_757);
                  boolean var23 = this.h(var10001, var10002, wm.h(var10003), fd_6y_755);
                  if (var23 && this.h() >= fd_8_762) {
                     var3.setCancelled(true);
                  }
               }

               this.fd_9_760 = d(24214, 8599294883643252564L ^ var1);
               this.fd_3_757 = (boolean)d(24214, 8599294883643252564L ^ var1);
            }
         }
      }
   }

   public C_4N_202(mk var1) {
      long var2 = a ^ 36680770672701L;
      super(var1);
      this.fd_9_760 = d(24767, 6164112356958601651L ^ var2);
      this.fd_7_759 = (boolean)d(24214, 8599227183350628254L ^ var2);
      this.fd_3_757 = (boolean)d(24214, 8599227183350628254L ^ var2);
      this._/* $VF was: 0 */(new Object[]{jv.length});
   }

   @Override
   public void z() {
      long var1 = a ^ 11509007349786L;
      fd_8_762 = this.h()
         .m_6_R2(new Object[0])
         .m_2_R0(new Object[0])
         .getInt(b(20755, 4010523872898018715L ^ var1), d(31522, 2421066109168368139L ^ var1));
      fd_6C_754 = this.h().getBoolean(b(4686, 6940595944128851648L ^ var1), true);
      fd_6y_755 = this.h().getInt(b(8811, 9010665803578220269L ^ var1));
   }

   static {
      long var22 = a ^ 35919375798824L;
      m_6_1770(null);
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[14];
      int var29 = 0;
      String var28 = "àÕØ\u009296ª4ý\u0087\u009ed©h·Êjßò±\u0096Ù§·\u0099è~\u00948\u0081\u0010µ01Í5b§\u0087\u0019.ÈrÚ\u0014È²:üÒ\u0012%ÿRÎ\r\u0003\u000e`ñ3\u0015\u0086\u0085rdT\u0094«é£,.²\u0091À£¼,ÀØ0Ô®+bX\u000e¢¶\u0095¿Ílú÷\u009c{!R¶\u00ad5\nãú¾\u009f<9/\u0001Sà\u009c^ï\u009d+´\u008fßéo¦-\n»\rÃ\u0010a\u0017{\u009f9\u0083)df¹Zo}W\u0099ñ Ê\u0011a/e\u001b\u008c\u009eP\u008cÍ°è\u0091å\u0087Ó\u008b,uæüX$±RK\fÏ\u0001P\u0001\u0010J\u0006\u0088®ê\u0098\u0097nÕ7\u0001\u0086ÔAã\u0098\u0010ü(\t&\u0001í÷q4\u0017÷\u0084\u001bwòA(]OÞ\u0084V©E\u009c\u0015,L`÷î\u0015¤å]\u009e\u00136=\u0017M\u009b3\u0013ñó\u001a\båPÿ?¬9~\u008bÕ\u0010\u0087ïÌü\u0097;z\u0092éi\nëúß9Ï\u0010\u001f¨8±$/¼\u0012A9\u008aám\u008cQC0}\u008dÏ\u0015?~#Ì\nØ\u0084öG{g ËEÇ\u0090÷`ó©\u0016]Ùó\u0012\u0096'\u0010T¨~õêY&\u0083ùPþ\u008cì*ÂÅ ^°tç'4¶2Ç]Ë\u000fó\u0091\u000fb3\u008as ÜGæª[\u0013\u0000\u0007\u0092.\u001a4";
      int var30 = "àÕØ\u009296ª4ý\u0087\u009ed©h·Êjßò±\u0096Ù§·\u0099è~\u00948\u0081\u0010µ01Í5b§\u0087\u0019.ÈrÚ\u0014È²:üÒ\u0012%ÿRÎ\r\u0003\u000e`ñ3\u0015\u0086\u0085rdT\u0094«é£,.²\u0091À£¼,ÀØ0Ô®+bX\u000e¢¶\u0095¿Ílú÷\u009c{!R¶\u00ad5\nãú¾\u009f<9/\u0001Sà\u009c^ï\u009d+´\u008fßéo¦-\n»\rÃ\u0010a\u0017{\u009f9\u0083)df¹Zo}W\u0099ñ Ê\u0011a/e\u001b\u008c\u009eP\u008cÍ°è\u0091å\u0087Ó\u008b,uæüX$±RK\fÏ\u0001P\u0001\u0010J\u0006\u0088®ê\u0098\u0097nÕ7\u0001\u0086ÔAã\u0098\u0010ü(\t&\u0001í÷q4\u0017÷\u0084\u001bwòA(]OÞ\u0084V©E\u009c\u0015,L`÷î\u0015¤å]\u009e\u00136=\u0017M\u009b3\u0013ñó\u001a\båPÿ?¬9~\u008bÕ\u0010\u0087ïÌü\u0097;z\u0092éi\nëúß9Ï\u0010\u001f¨8±$/¼\u0012A9\u008aám\u008cQC0}\u008dÏ\u0015?~#Ì\nØ\u0084öG{g ËEÇ\u0090÷`ó©\u0016]Ùó\u0012\u0096'\u0010T¨~õêY&\u0083ùPþ\u008cì*ÂÅ ^°tç'4¶2Ç]Ë\u000fó\u0091\u000fb3\u008as ÜGæª[\u0013\u0000\u0007\u0092.\u001a4"
         .length();
      char var27 = ' ';
      int var35 = -1;

      label72:
      while (true) {
         String var36 = var28.substring(++var35, var35 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var36.getBytes("ISO-8859-1"));
            String var50 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var50;
                  if ((var35 += var27) >= var30) {
                     f = var31;
                     g = new String[14];
                     n = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[8];
                     int var14 = 0;
                     String var15 = "§\u001c±F\u00048Z\u0089>ý® \u009f\u0099\u008cM<\u0006øE0îgf\u001c·Å`0>S3n@¡EmÎ\u0081\u0002ò\u0007\u001a ÆB\u0010\u008b";
                     int var16 = "§\u001c±F\u00048Z\u0089>ý® \u009f\u0099\u008cM<\u0006øE0îgf\u001c·Å`0>S3n@¡EmÎ\u0081\u0002ò\u0007\u001a ÆB\u0010\u008b"
                        .length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var39 = var17;
                        var10001 = var14++;
                        long var54 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var19 = var54;
                           byte[] var21 = var11.doFinal(
                              new byte[]{
                                 (byte)(var19 >>> 56),
                                 (byte)(var19 >>> 48),
                                 (byte)(var19 >>> 40),
                                 (byte)(var19 >>> 32),
                                 (byte)(var19 >>> 24),
                                 (byte)(var19 >>> 16),
                                 (byte)(var19 >>> 8),
                                 (byte)var19
                              }
                           );
                           long var62 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var39[var10001] = var62;
                                 if (var13 >= var16) {
                                    l = var17;
                                    m = new Integer[8];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "Á\u000bã\u009f\tO¹UÿP\\¬ûÓb¢";
                                    int var5 = "Á\u000bã\u009f\tO¹UÿP\\¬ûÓb¢".length();
                                    byte var2 = 0;

                                    do {
                                       int var47 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var47, var2).getBytes("ISO-8859-1");
                                       var47 = var3++;
                                       long var8 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte[] var10 = var0.doFinal(
                                          new byte[]{
                                             (byte)(var8 >>> 56),
                                             (byte)(var8 >>> 48),
                                             (byte)(var8 >>> 40),
                                             (byte)(var8 >>> 32),
                                             (byte)(var8 >>> 24),
                                             (byte)(var8 >>> 16),
                                             (byte)(var8 >>> 8),
                                             (byte)var8
                                          }
                                       );
                                       var62 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var61 = -1;
                                       var6[var47] = var62;
                                    } while (var2 < var5);

                                    p = var6;
                                    q = new Long[2];
                                    fd_6g_756 = Stream.of(Material.values())
                                       .filter(var0x -> {
                                          long var1x = a ^ 68162630236283L;
                                          return !var0x.name().startsWith(b(27439, 3887429923780728772L ^ var1x));
                                       })
                                       .filter(
                                          var0x -> {
                                             long var1x = a ^ 128715315788753L;
                                             return var0x.name().contains(b(1815, 7221889784706168925L ^ var1x))
                                                || var0x.name().contains(b(9361, 8120103456374545374L ^ var1x));
                                          }
                                       )
                                       .collect(Collectors.toSet());
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "1\u0086IÉvL\u001aLòi\u0099OÜõø ";
                                 var16 = "1\u0086IÉvL\u001aLòi\u0099OÜõø ".length();
                                 var13 = 0;
                           }

                           byte var46 = var13;
                           var13 += 8;
                           var18 = var15.substring(var46, var13).getBytes("ISO-8859-1");
                           var39 = var17;
                           var10001 = var14++;
                           var54 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var50;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label72;
                  }

                  var28 = "û\u0098÷&T\u000e\u0093ØÎcPC\u0000Szæ\u0010aó«\u0085Õ¯Õ.~£Ø\u00adõ9Ñ\u0081";
                  var30 = "û\u0098÷&T\u000e\u0093ØÎcPC\u0000Szæ\u0010aó«\u0085Õ¯Õ.~£Ø\u00adõ9Ñ\u0081".length();
                  var27 = 16;
                  var35 = -1;
            }

            var36 = var28.substring(++var35, var35 + var27);
            var10001 = 0;
         }
      }
   }

   public void m_6_1768(@NotNull PlayerAnimationEvent var1, long var2) {
      this.fd_9_760++;
      if (this.fd_7_759 && var1.getPlayer().hasPotionEffect(C_0F_16.fd_6_61.m_2_218(new Object[0]))) {
         this.fd_6x_761 = nb.x();
      }
   }

   @Override
   public void h(@NotNull PlayerMoveEvent var1, @NotNull Location var2, @NotNull Location var3) {
      long var4 = a ^ 61980341215406L;
      if (oa.x(var1.getPlayer()) && var3.getY() - var2.getY() > 0.0) {
         this.fd_3_757 = (boolean)d(13957, 6427057438417727260L ^ var4);
      }
   }

   public void m_6_1769(long var1, @NotNull PlayerInteractEvent var3, byte var4) {
      long var5 = var1 << 8 | (long)var4 << 56 >>> 56;
      if (var3.getAction() == Action.LEFT_CLICK_BLOCK && var3.getPlayer().getGameMode() == GameMode.SURVIVAL) {
         this.fd_9_760 = d(24214, 8599238363948833637L ^ var5);
         this.fd_3_757 = (boolean)d(24214, 8599238363948833637L ^ var5);
      }
   }

   @Override
   public boolean h(@NotNull PacketTypeCommon var1, @NotNull PacketReceiveEvent var2, @Nullable PacketWrapper var3) {
      long var4 = a ^ 127989669624005L;
      if (var1 == Client.PLAYER_DIGGING && var3 != null) {
         WrapperPlayClientPlayerDigging var6 = (WrapperPlayClientPlayerDigging)var3;
         DiggingAction var7 = var6.getAction();
         if (var7 == DiggingAction.START_DIGGING) {
            this.fd_7_759 = (boolean)d(30381, 8885948472668010332L ^ var4);
         } else if (var7 == DiggingAction.CANCELLED_DIGGING) {
            this.fd_7_759 = (boolean)d(24214, 8599274580436819814L ^ var4);
         } else if (var7 == DiggingAction.FINISHED_DIGGING) {
            this.fd_6A_758 = (boolean)d(30381, 8885948472668010332L ^ var4);
            this.fd_7_759 = (boolean)d(24214, 8599274580436819814L ^ var4);
         }
      }

      return false;
   }

   public static void m_6_1770(int[] var0) {
      fd_6i_763 = var0;
   }

   public static int[] m_6_1771() {
      return fd_6i_763;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14018;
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
            throw new RuntimeException("me/rerere/matrix/_/4N", var10);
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
         throw new RuntimeException("me/rerere/matrix/_/4N" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19303;
      if (m[var3] == null) {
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
         long var5 = l[var3];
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
         Object[] var9 = (Object[])n.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/4N", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         m[var3] = var15;
      }

      return m[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/4N" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19425;
      if (q[var3] == null) {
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
         long var5 = p[var3];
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
         Object[] var9 = (Object[])r.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("me/rerere/matrix/_/4N", var14);
         }

         long var15 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         q[var3] = var15;
      }

      return q[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("me/rerere/matrix/_/4N" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
