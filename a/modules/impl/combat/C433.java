package a.modules.impl.combat;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C433 extends C72 {
   private static final int f2647 = 10;
   private static final int f2648 = 32;
   private static final int f2649 = 12;
   private static final int f2650 = 10;
   private static final double f2651 = 0.5;
   private static final double f2652 = 0.5;
   private static final double f2653 = 6.0;
   private static final double f2654 = 0.45;
   private static final double f2655 = 0.25;
   private static final double f2656 = 0.03;
   private static final long f2657 = 250L;
   private static final double f2658 = 0.24;
   private static final double f2659 = 0.74;
   private static final double f2660 = 0.08;
   private static final double f2661 = 0.18;
   private static final double f2662 = 0.52;
   private static final double f2663 = 0.3;
   private static final double[] f2664;
   private static final double[] f2665;
   private static final int f2666 = 2;
   private final C60 f2667;
   private final C52 f2668;
   private final C60 f2669;
   private final C52 f2670;
   private final C295 f2671;
   private final C295 f2672;
   private final C295 f2673;
   private final C295 f2674;
   private final C295 f2675;
   private final C466 f2676;
   private boolean f2677;
   private boolean f2678;
   private boolean f2679;
   private boolean f2680;
   private boolean f2681;
   private boolean f2682;
   private Float f2683;
   private Float f2684;
   private EntityPlayer f2685;
   private Float f2686;
   private EntityPlayer f2687;
   private long f2688;
   private Float f2689;
   private EntityPlayer f2690;
   private long f2691;
   private int f2692;
   private final Map<Integer, Integer> f2693;
   private static int f2694;
   private transient int f2695;
   private static byte[] f2696;
   private static String[] f2697;

   public C433() {
      C16 var3 = C16.COMBAT;
      super("Displace", var3, "Aims KB-impaired targets toward void (Raven BS port).");
      this.f2695 = 1396827878 ^ f2694;
      this.f2677 = false;
      this.f2678 = false;
      this.f2679 = false;
      this.f2680 = false;
      this.f2681 = false;
      this.f2682 = false;
      this.f2683 = null;
      this.f2684 = null;
      this.f2685 = null;
      this.f2686 = null;
      this.f2687 = null;
      this.f2688 = 0L;
      this.f2689 = null;
      this.f2690 = null;
      this.f2691 = 0L;
      HashMap var48 = new HashMap();
      this.f2693 = var48;
      C41[] var50 = new C41[10];
      String[] var98 = new String[]{"Static", "Dynamic"};
      C52 var6 = new C52("Dynamic angle", "Static", var98);
      this.f2668 = var6;
      var50[0] = var6;
      C60 var70 = new C60("Yaw offset", 90.0, 180.0, 0.0, 1.0);
      this.f2667 = var70;
      var50[1] = var70;
      C60 var71 = new C60("Delay", 0.0, 500.0, 0.0, 50.0);
      this.f2669 = var71;
      var50[2] = var71;
      String[] var100 = new String[]{"Left", "Right"};
      C52 var72 = new C52("Direction", "Left", var100);
      this.f2670 = var72;
      var50[3] = var72;
      C295 var73 = new C295("Show direction", true);
      this.f2671 = var73;
      var50[4] = var73;
      C295 var74 = new C295("Find void", false);
      this.f2672 = var74;
      var50[5] = var74;
      C295 var75 = new C295("Ignore teammates", true);
      this.f2673 = var75;
      var50[6] = var75;
      C295 var76 = new C295("Has knockback", false);
      this.f2674 = var76;
      var50[7] = var76;
      C295 var77 = new C295("Item whitelist", false);
      this.f2675 = var77;
      var50[8] = var77;
      C466 var78 = new C466("Whitelisted items");
      this.f2676 = var78;
      var50[9] = var78;
      this.addSettings(var50);
   }

   @Override
   public String getSuffix() {
      int var18 = 757134569;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1762109257) {
         var18 = 2048559982;
         int var2 = (int)Math.round(this.f2669.getValue());
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -791389325) {
            var18 = 942638070;
            StringBuilder var10 = new StringBuilder();
            StringBuilder var11 = var10.append(var2);
            String var15 = nqzzgqdctk(m2727(), var18);
            return var11.append(var15).toString();
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -791389325) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (775064174 ^ var18)) {
            int var10000 = 628958062 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1048830031 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (621489056 ^ var18)) {
               var10000 = 1370528140 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1762109257 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (141395412 ^ var18)) {
                  var10000 = 1048458133 ^ var18;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      int var28;
      label135: {
         label134: {
            var28 = 2139319430;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -65313741) {
               var28 = 806550693;
               super.onEnable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -2137529047) {
                  break label134;
               }

               var28 = 1764440370;
               boolean var2 = false;
               this.f2677 = var2;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1230621075) {
                  var28 = 847257390;
                  boolean var15 = false;
                  this.f2678 = var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1811875471) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1811875471) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 574823306);

                     throw new IllegalAccessException("double");
                  }

                  var28 = 726187079;
                  boolean var16 = false;
                  this.f2679 = var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1514529337) {
                     break label135;
                  }

                  var28 = 461981;
                  boolean var17 = false;
                  this.f2680 = var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 3695848) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 3695848) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1018480647);

                     throw new IOException("double");
                  }

                  var28 = 558643681;
                  boolean var18 = false;
                  this.f2682 = var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 174182153) {
                     break label135;
                  }

                  var28 = 1552757677;
                  this.f2683 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -462840470) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -462840470) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 571842014);

                     throw new RuntimeException("double");
                  }

                  var28 = 483146740;
                  this.f2684 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -429793376) {
                     break label135;
                  }

                  var28 = 1694699736;
                  this.f2685 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 672696003) {
                     break label135;
                  }

                  var28 = 1502881784;
                  this.m2719();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -861847614) {
                     break label135;
                  }

                  var28 = 176679225;
                  byte var22 = 0;
                  this.f2692 = var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1413433800) {
                     var28 = 931954412;
                     this.f2693.clear();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1134299295) {
                        return;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1134299295) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1902113970);

                     throw new IOException("double");
                  }
                  break label134;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -65313741) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (895501482 ^ var28)) {
                  int var10000 = 1488224067 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1230621075 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (557370864 ^ var28)) {
                     var10000 = 2023322684 ^ var28;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -2137529047) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (760430107 ^ var28)) {
               int var39 = 1104949318 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1413433800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2016127155 ^ var28)) {
                  var39 = 1587776850 ^ var28;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 699320051) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (233662404 ^ var28)) {
            int var33 = 995237619 ^ var28;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 174182153 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1243720664 ^ var28)) {
               var33 = 19085641 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1514529337 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1989361184 ^ var28)) {
                  var33 = 1398234767 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -861847614 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (800793264 ^ var28)) {
                     var33 = 1229113331 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 672696003 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (131697719 ^ var28)) {
                        var33 = 929007434 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -429793376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (397270301 ^ var28)) {
                           var33 = 1087446573 ^ var28;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var22;
      label103: {
         label102: {
            var22 = 1090856930;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 136920850) {
               var22 = 1784686042;
               super.onDisable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1392586451) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1392586451) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 475368103);

                  throw new IOException("double");
               }

               var22 = 515932699;
               boolean var2 = false;
               this.f2678 = var2;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -167505704) {
                  break label102;
               }

               var22 = 1318607847;
               boolean var12 = false;
               this.f2680 = var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1958928186) {
                  break label103;
               }

               var22 = 1748726067;
               boolean var13 = false;
               this.f2682 = var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1104906651) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1104906651) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 757422824);

                  throw new IllegalAccessException("double");
               }

               var22 = 626060963;
               this.f2683 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 713520409) {
                  break label102;
               }

               var22 = 866798395;
               this.f2684 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1655547431) {
                  break label103;
               }

               var22 = 1288633985;
               this.f2685 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1719137290) {
                  var22 = 2067583459;
                  this.m2719();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -639201509) {
                     var22 = 759489768;
                     this.f2693.clear();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1780950849) {
                        return;
                     }
                  }
                  break label102;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1719137290) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (189702852 ^ var22)) {
                  int var10000 = 2084017061 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 136920850 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (801193945 ^ var22)) {
                     var10000 = 849097116 ^ var22;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1780950849) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (569855910 ^ var22)) {
               int var27 = 2108752981 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 2042974048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (396810404 ^ var22)) {
                  var27 = 1587575715 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -639201509 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (711843865 ^ var22)) {
                     var27 = 220210951 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 713520409 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (293661170 ^ var22)) {
                        var27 = 1605733626 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -167505704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (588104678 ^ var22)) {
                           var27 = 275396205 ^ var22;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1655547431) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1056839847 ^ var22)) {
            int var25 = 255386531 ^ var22;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1958928186 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1472778925 ^ var22)) {
               var25 = 1155093938 ^ var22;
               throw new IOException("double");
            }
         }
      }
   }

   private static int m2705(double var0) {
      int var18 = 1204677258;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1047483474) {
         var18 = 71964454;
         if (!(var0 <= 0.0)) {
            m2731(var18, 2054371021);
            return (int)Math.ceil(var0 / 50.0);
         } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 575715632) {
            return 0;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 575715632) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 49142526);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1638743583) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 562679087
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1047483474
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1365806102
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -238481573
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 889096285
         );

         throw new IllegalAccessException();
      }
   }

   private boolean m2706() {
      int var20;
      label196: {
         label195: {
            label194: {
               label193: {
                  label192: {
                     var20 = 846203928;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1820303167) {
                        var20 = 1974125345;
                        if (mc.gameSettings.keyBindForward.isKeyDown()) {
                           var20 = m2731(var20, 1701774829);
                        } else {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1386866421) {
                              break label193;
                           }

                           var20 = 106355186;
                           KeyBinding var7 = mc.gameSettings.keyBindBack;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 850841488) {
                              break label194;
                           }

                           var20 = 1044869667;
                           if (!var7.isKeyDown()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -230977255) {
                                 break label192;
                              }

                              var20 = 396988212;
                              KeyBinding var11 = mc.gameSettings.keyBindLeft;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1119061600) {
                                 break label195;
                              }

                              var20 = 769219767;
                              if (!var11.isKeyDown()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1858790841) {
                                    break label195;
                                 }

                                 var20 = 1609602185;
                                 KeyBinding var15 = mc.gameSettings.keyBindRight;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -8084406) {
                                    break label195;
                                 }

                                 var20 = 1973621113;
                                 if (!var15.isKeyDown()) {
                                    var20 = m2731(var20, 983363926);
                                    byte var17 = (byte)(1329586223 ^ var20);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 2046755194) {
                                       int var24 = 1445433445 ^ var20;
                                       return (boolean)var17;
                                    }
                                    break label194;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1390900277) {
                                    break label196;
                                 }

                                 var20 = 281396940;
                              } else {
                                 label174:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                                       case 148180603:
                                          var20 = 281396940;
                                       case 281940016:
                                          break label174;
                                       case 494461034:
                                       default:
                                          break label196;
                                       case 1298699511:
                                    }
                                 }
                              }
                           } else {
                              label187:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                                    case 145380196:
                                       var20 = 281396940;
                                    case 230184390:
                                       break label187;
                                    case 297275794:
                                    default:
                                       break label193;
                                    case 1477765996:
                                 }
                              }
                           }
                        }

                        byte var38 = (byte)(281396941 ^ var20);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2043791776) {
                           label162:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                                 case 8331758:
                                    var20 ^= 1278704959;
                                    break label162;
                                 case 632886092:
                                    break;
                                 case 686408654:
                                    break label162;
                                 case 1609214629:
                                 default:
                                    break label192;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 68554964) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var21) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                                 case -409608294:
                                    var20 = m2731(var20, 57200240);
                                    break;
                                 case 507051202:
                                    var20 ^= 475884059;
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -53236710) {
                              int var37 = 1182926281 ^ var20;
                              return (boolean)var38;
                           }
                           break label192;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1820303167) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (2121638717 ^ var20)) {
                           int var32 = 722966916 ^ var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2043791776 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1636571673 ^ var20)) {
                              var32 = 1413306413 ^ var20;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -230977255) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1422247126 ^ var20)) {
                        int var34 = 528915554 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -409608294 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (82833372 ^ var20)) {
                           var34 = 1099154922 ^ var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -53236710 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1627965800 ^ var20)) {
                              var34 = 375263793 ^ var20;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1386866421) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (198197492 ^ var20)) {
                     int var30 = 1712240267 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 507051202 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (240143065 ^ var20)) {
                        var30 = 1983367514 ^ var20;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 2046755194) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (117661647 ^ var20)) {
                  int var28 = 1609761267 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 850841488 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (720717240 ^ var20)) {
                     var28 = 1529323395 ^ var20;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1119061600) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (730385087 ^ var20)) {
               int var25 = 768148017 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1858790841 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1011966765 ^ var20)) {
                  var25 = 420100207 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -8084406 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (10850527 ^ var20)) {
                     var25 = 664750588 ^ var20;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1390900277) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1511848222 ^ var20)) {
            int var10000 = 503582125 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -926711216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1076700196 ^ var20)) {
               var10000 = 1765941953 ^ var20;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private boolean m2707() {
      int var7 = 467049195;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -558573736) {
         var7 = 1900425176;
         C52 var3 = this.f2668;
         String var2 = nqzzgqdctk(m2728(), var7);
         return var3.is(var2);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1976467773) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1887835283
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -558573736
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1856750524
         );

         throw new IllegalAccessException();
      }
   }

   private Float m2708(EntityPlayer var1) {
      int var286;
      label763: {
         label764: {
            label703: {
               label702: {
                  label701: {
                     label700: {
                        label699: {
                           label698: {
                              label697: {
                                 label696: {
                                    label695: {
                                       label765: {
                                          label693: {
                                             label692: {
                                                label727: {
                                                   var286 = 1428506798;
                                                   label621:
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -1456847502) {
                                                      var286 = 1509467074;
                                                      if (var1 == null) {
                                                         return null;
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -809165294) {
                                                         break label727;
                                                      }

                                                      var286 = 583606139;
                                                      if (mc.thePlayer == null) {
                                                         m2731(var286, 721766625);
                                                         return null;
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 373881817) {
                                                         break label692;
                                                      }

                                                      var286 = 520784201;
                                                      if (mc.theWorld == null) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -128693688) {
                                                            return null;
                                                         }
                                                         break label727;
                                                      }

                                                      label688:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286)) {
                                                            case 203716343:
                                                               var286 = 764137659;
                                                               break label688;
                                                            case 428425595:
                                                               break;
                                                            case 606988388:
                                                               break label688;
                                                            case 908967613:
                                                            default:
                                                               break label693;
                                                         }
                                                      }

                                                      double var16 = 0.0;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1818133977) {
                                                         break label765;
                                                      }

                                                      var286 ^= 207607479;
                                                      double var18 = 0.0;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 245379169) {
                                                         break label765;
                                                      }

                                                      var286 ^= 424964275;
                                                      double var20 = Double.MAX_VALUE;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1006389767) {
                                                         break label695;
                                                      }

                                                      var286 = 1243340434 ^ var286;
                                                      int var22 = (byte)(1922803756 ^ var286);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1797439125) {
                                                         break label696;
                                                      }

                                                      var286 ^= 715524291;

                                                      label680:
                                                      while (true) {
                                                         byte var3 = (byte)(1480433890 ^ var286);
                                                         if (var22 > var3) {
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286)) {
                                                                  case 117351296:
                                                                     break;
                                                                  case 183975920:
                                                                     var286 ^= 916716397;
                                                                  case 1122321852:
                                                                     break label680;
                                                                  case 1781384752:
                                                                  default:
                                                                     break label697;
                                                               }
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1041430670) {
                                                            break label696;
                                                         }

                                                         var286 = 312835892 ^ var286;
                                                         double var61 = var22;
                                                         double var23 = var61 * 0.5;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1422327506) {
                                                            break label702;
                                                         }

                                                         var286 = 1084898461 ^ var286;
                                                         byte var27 = (byte)(171107143 ^ var286);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1368857144) {
                                                            break label692;
                                                         }

                                                         var286 = 1552796799 ^ var286;
                                                         int var28 = (byte)(1455370040 ^ var286);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1241941566) {
                                                            break label698;
                                                         }

                                                         var286 = 1930035230 ^ var286;

                                                         label678:
                                                         while (true) {
                                                            byte var160 = (byte)(632631046 ^ var286);
                                                            if (var28 >= var160) {
                                                               var286 = 1100712395 ^ var286;
                                                               if (var27 == (1680778989 ^ var286)) {
                                                                  var286 = 1231646477 ^ var286;
                                                                  var22 += 759679457 ^ var286;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1782468353) {
                                                                     break label703;
                                                                  }

                                                                  label518:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286)) {
                                                                        case 129710693:
                                                                           var286 ^= 1531813130;
                                                                           break label518;
                                                                        case 806006128:
                                                                           break;
                                                                        case 1749052350:
                                                                           break label518;
                                                                        case 2069303989:
                                                                        default:
                                                                           break label764;
                                                                     }
                                                                  }

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286) != 78934671) {
                                                                        throw null;
                                                                     }

                                                                     throw new IllegalAccessException();
                                                                  } catch (IllegalAccessException var284) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var286)) {
                                                                        case -1644059597:
                                                                           var286 ^= 2058583657;
                                                                           break;
                                                                        case -1336760493:
                                                                           var286 ^= 2138643973;
                                                                           break;
                                                                        default:
                                                                           throw new IllegalAccessException("Error in hash");
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1268406136) {
                                                                        break label763;
                                                                     }

                                                                     var286 = m2731(var286, 1364126209);
                                                                     break;
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 561330027) {
                                                                  break label692;
                                                               }

                                                               var286 = 913081803 ^ var286;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1844373198) {
                                                                  break label699;
                                                               }

                                                               var286 = 223420453 ^ var286;

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286) != 137661126) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var282) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var286)) {
                                                                     case -124250086:
                                                                        var286 = 587050472 ^ var286;
                                                                        break;
                                                                     case 2083257656:
                                                                        var286 = m2731(var286, 1919668556);
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -277514405) {
                                                                  break label700;
                                                               }

                                                               var286 = 326169960 ^ var286;
                                                               break label680;
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 766081329) {
                                                               break label695;
                                                            }

                                                            var286 ^= 1901491879;
                                                            double var116 = var1.posX;
                                                            double[] var200 = f2664;
                                                            double var201 = var200[var28];
                                                            double var203 = var201 * var23;
                                                            double var29 = var116 + var203;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1491416054) {
                                                               break label702;
                                                            }

                                                            var286 ^= 849594395;
                                                            double var121 = var1.posZ;
                                                            double[] var205 = f2665;
                                                            double var206 = var205[var28];
                                                            double var208 = var206 * var23;
                                                            double var33 = var121 + var208;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 839158995) {
                                                               break label695;
                                                            }

                                                            var286 = 1740850547 ^ var286;
                                                            double var235 = var1.posY;
                                                            if (this.m2714(var29, var235, var33) != (25416937 ^ var286)) {
                                                               var286 = 2141978440 ^ var286;
                                                               double var212 = mc.thePlayer.posX;
                                                               double var37 = var29 - var212;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -247374581) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -247374581) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != (1586762457 ^ var286));

                                                                  int var301 = 1831510333 ^ var286;
                                                                  throw new IOException("double");
                                                               }

                                                               var286 = 560681950 ^ var286;
                                                               double var216 = mc.thePlayer.posZ;
                                                               double var41 = var33 - var216;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -98843654) {
                                                                  break label621;
                                                               }

                                                               var286 = 2021091323 ^ var286;
                                                               double var137 = var37 * var37;
                                                               double var222 = var41 * var41;
                                                               double var44 = var137 + var222;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 966851617) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 966851617) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != (625021035 ^ var286));

                                                                  int var298 = 664147383 ^ var286;
                                                                  throw new IOException("double");
                                                               }

                                                               var286 = 868513396 ^ var286;
                                                               double var143 = var23 * var23;
                                                               double var145 = var143 * 1000.0;
                                                               double var46 = var145 + var44;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1484566656) {
                                                                  break label765;
                                                               }

                                                               var286 ^= 402999708;
                                                               double var355;
                                                               if (((var355 = var46 - var20) == 0.0 ? 0 : (var355 < 0.0 ? -1 : 1)) < (217391212 ^ var286)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1739129696) {
                                                                     break label702;
                                                                  }

                                                                  var286 = 613987541 ^ var286;
                                                                  var20 = var46;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1131193801) {
                                                                     break label701;
                                                                  }

                                                                  var286 = 544687362 ^ var286;
                                                                  var16 = var29;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1087802840) {
                                                                     break label695;
                                                                  }

                                                                  var286 ^= 1812504340;
                                                                  var18 = var33;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 546469243) {
                                                                     break label693;
                                                                  }

                                                                  var286 = 1484978075 ^ var286;
                                                                  var27 = (byte)(1016117557 ^ var286);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -460994143) {
                                                                     break label697;
                                                                  }

                                                                  var286 = 1478862114 ^ var286;
                                                               } else {
                                                                  label512:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286)) {
                                                                        case 152756772:
                                                                           var286 ^= 1749040250;
                                                                        case 475616361:
                                                                           break label512;
                                                                        case 1123750116:
                                                                        default:
                                                                           break label763;
                                                                        case 1190201253:
                                                                     }
                                                                  }
                                                               }
                                                            } else {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 203335496) {
                                                                  break label697;
                                                               }

                                                               var286 = 73940006 ^ var286;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 794773112) {
                                                                  break label765;
                                                               }

                                                               label652:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286)) {
                                                                     case 93138857:
                                                                        var286 ^= 1208552912;
                                                                        break label652;
                                                                     case 368343012:
                                                                        break;
                                                                     case 511805755:
                                                                        break label652;
                                                                     case 1036122189:
                                                                     default:
                                                                        break label703;
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286) != 115856910) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var283) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var286)) {
                                                                     case 309276753:
                                                                        var286 ^= 1959260412;
                                                                        break;
                                                                     case 1863788794:
                                                                        var286 ^= 459863017;
                                                                        break;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1269778510) {
                                                                  break label699;
                                                               }

                                                               label644:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286)) {
                                                                     case 128703222:
                                                                        var286 ^= 842992352;
                                                                     case 1025789173:
                                                                        break label644;
                                                                     case 1369469377:
                                                                        break;
                                                                     case 1732402303:
                                                                     default:
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 382891515) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != (1860972247 ^ var286));

                                                                        int var10000 = 1702075648 ^ var286;
                                                                        throw new IllegalAccessException("double");
                                                                  }
                                                               }
                                                            }

                                                            var28 += 1689590807 ^ var286;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 631824563) {
                                                               break label764;
                                                            }

                                                            var286 = m2731(var286, 107958953);

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286) != 260479560) {
                                                                  throw null;
                                                               }

                                                               throw new RuntimeException();
                                                            } catch (RuntimeException var285) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var286)) {
                                                                  case -207023862:
                                                                     var286 = 54999948 ^ var286;
                                                                     break;
                                                                  case 382891515:
                                                                     var286 = m2731(var286, 1072191250);
                                                                     break;
                                                                  default:
                                                                     throw new RuntimeException("Error in hash");
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -376386198) {
                                                                  break label765;
                                                               }

                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286)) {
                                                                     case 76631181:
                                                                        var286 ^= 2022127243;
                                                                     case 1003782047:
                                                                        continue label678;
                                                                     case 1891014607:
                                                                     default:
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1356564754) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != (1720402898 ^ var286));

                                                                        int var297 = 1201254711 ^ var286;
                                                                        throw new IllegalAccessException("double");
                                                                     case 1923930304:
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      double var356;
                                                      if (((var356 = var20 - (Double.MAX_VALUE)) == 0.0 ? 0 : (var356 < 0.0 ? -1 : 1)) == (1855871875 ^ var286)
                                                         )
                                                       {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1962073115) {
                                                            int var327 = 1244270343 ^ var286;
                                                            return null;
                                                         }
                                                         break label701;
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var286)) {
                                                            case 106086355:
                                                               var286 ^= 1917079747;
                                                            case 593900663:
                                                               this.m2715(var1, var16, var18);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -422553088) {
                                                                  break label698;
                                                               }

                                                               var286 = 957693600 ^ var286;
                                                               double var171 = var1.posX;
                                                               double var276 = var16 - var171;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 779726593) {
                                                                  break label765;
                                                               }

                                                               var286 = 1912085577 ^ var286;
                                                               double var174 = var1.posZ;
                                                               double var25 = var18 - var174;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1581691574) {
                                                                  break label698;
                                                               }

                                                               var286 = 1458071454 ^ var286;
                                                               double var83 = var276 * var276;
                                                               double var180 = var25 * var25;
                                                               double var278 = Math.sqrt(var83 + var180);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 385511864) {
                                                                  var286 ^= 1901662547;
                                                                  double var357;
                                                                  if (((var357 = var278 - 0.001) == 0.0 ? 0 : (var357 < 0.0 ? -1 : 1)) < (1938186084 ^ var286)) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -1674380509) {
                                                                        int var320 = 693332102 ^ var286;
                                                                        return null;
                                                                     }
                                                                     break label765;
                                                                  }

                                                                  var286 = 1570691629 ^ var286;
                                                                  double var241 = var1.width;
                                                                  double var243 = var241 * 0.5;
                                                                  double var245 = var243 + 0.15;
                                                                  double var186 = Math.max(0.35, var245);
                                                                  double var31 = Math.min(var278, var186);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1891904073) {
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1891904073) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (53525157 ^ var286)) {
                                                                           int var318 = 1769338730 ^ var286;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -124250086
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1212527191 ^ var286)) {
                                                                              var318 = 48202312 ^ var286;
                                                                              throw new IllegalAccessException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  var286 = 1101361438 ^ var286;
                                                                  double var98 = var1.posX;
                                                                  double var190 = var276 / var278;
                                                                  double var192 = var190 * var31;
                                                                  double var35 = var98 + var192;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 2112856763) {
                                                                     break label699;
                                                                  }

                                                                  var286 = 1941191389 ^ var286;
                                                                  double var103 = var1.posZ;
                                                                  double var196 = var25 / var278;
                                                                  double var198 = var196 * var31;
                                                                  double var39 = var103 + var198;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -531729328) {
                                                                     var286 = 387275618 ^ var286;
                                                                     EntityPlayerSP var108 = mc.thePlayer;
                                                                     Vec3 var43 = var108.getPositionEyes(1.0F);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1491382080) {
                                                                        break label765;
                                                                     }

                                                                     var286 = 1330534651 ^ var286;
                                                                     Vec3 var163 = new Vec3;
                                                                     double var261 = var1.posY;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 580282522) {
                                                                        var286 = 579542293 ^ var286;
                                                                        double var270 = var1.getEyeHeight();
                                                                        double var272 = var270 * 0.5;
                                                                        double var263 = var261 + var272;
                                                                        var163.<init>(var35, var263, var39);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 919502899) {
                                                                           break label700;
                                                                        }

                                                                        var286 = 1737845665 ^ var286;
                                                                        C36.Rotation var111 = C36.lookAt(var43, var163);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 174447928) {
                                                                           var286 = 1776243033 ^ var286;
                                                                           float var112 = var111.getYaw();
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1151293427) {
                                                                              int var312 = 579378140 ^ var286;
                                                                              return var112;
                                                                           }

                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1151293427) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != (982944880 ^ var286));

                                                                           int var311 = 1296904933 ^ var286;
                                                                           throw new RuntimeException("double");
                                                                        }
                                                                        break label765;
                                                                     }
                                                                  }
                                                                  break label692;
                                                               }
                                                               break label727;
                                                            case 594339691:
                                                               break;
                                                            case 1884023835:
                                                            default:
                                                               break label698;
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1456847502) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1273774020 ^ var286)) {
                                                         int var299 = 48129356 ^ var286;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -98843654
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1559976724 ^ var286)) {
                                                            var299 = 1795093305 ^ var286;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -809165294) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (376211005 ^ var286)) {
                                                      int var350 = 213863917 ^ var286;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1863788794
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1857916032 ^ var286)) {
                                                         var350 = 495967264 ^ var286;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 2083257656
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1146233304 ^ var286)) {
                                                            var350 = 890487116 ^ var286;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 385511864
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (7725766 ^ var286)) {
                                                               var350 = 1002449022 ^ var286;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -128693688
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1346898395 ^ var286)) {
                                                                  var350 = 301523975 ^ var286;
                                                                  throw new IllegalAccessException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 561330027) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1576143860 ^ var286)) {
                                                   int var345 = 892633584 ^ var286;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1368857144
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1012656202 ^ var286)) {
                                                      var345 = 618722272 ^ var286;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 580282522
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1281370686 ^ var286)) {
                                                         var345 = 106142297 ^ var286;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -531729328
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (608473479 ^ var286)) {
                                                            var345 = 1382556267 ^ var286;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 373881817
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (261942672 ^ var286)) {
                                                               var345 = 1523236358 ^ var286;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 546469243) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != (2008382188 ^ var286));

                                          int var296 = 1198292774 ^ var286;
                                          throw new IllegalAccessException("double");
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 794773112) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (332152257 ^ var286)) {
                                             int var336 = 970505364 ^ var286;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 174447928
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1028397288 ^ var286)) {
                                                var336 = 1753985218 ^ var286;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -376386198
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (952416073 ^ var286)) {
                                                   var336 = 897288170 ^ var286;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1818133977
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1374748822 ^ var286)) {
                                                      var336 = 1469568882 ^ var286;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -1674380509
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1834769015 ^ var286)) {
                                                         var336 = 1080204464 ^ var286;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -1484566656
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1214624002 ^ var286)) {
                                                            var336 = 83628494 ^ var286;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 779726593
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1884368960 ^ var286)) {
                                                               var336 = 1723201225 ^ var286;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1491382080
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1439920830 ^ var286)) {
                                                                  var336 = 1511091913 ^ var286;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 245379169
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1734271595 ^ var286)) {
                                                                     var336 = 491924487 ^ var286;
                                                                     throw new RuntimeException();
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1006389767) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (750864970 ^ var286)) {
                                          int var330 = 1654043503 ^ var286;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -1644059597
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1196838226 ^ var286)) {
                                             var330 = 1808927542 ^ var286;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1087802840
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1424192135 ^ var286)) {
                                                var330 = 2117442209 ^ var286;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 631415841
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (867005196 ^ var286)) {
                                                   var330 = 653587946 ^ var286;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 839158995
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1396072234 ^ var286)) {
                                                      var330 = 1706906066 ^ var286;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 766081329
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (415760130 ^ var286)) {
                                                         var330 = 2052471847 ^ var286;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1041430670) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1120163660 ^ var286)) {
                                       int var328 = 1632824138 ^ var286;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -1797439125
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (709402042 ^ var286)) {
                                          var328 = 831686805 ^ var286;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 203335496) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (2085234719 ^ var286)) {
                                    int var309 = 1279584175 ^ var286;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -460994143
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1721078456 ^ var286)) {
                                       var309 = 279006996 ^ var286;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1241941566) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (430806285 ^ var286)) {
                                 int var321 = 993931838 ^ var286;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -1581691574
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1882615248 ^ var286)) {
                                    var321 = 2121776584 ^ var286;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -422553088
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1493576539 ^ var286)) {
                                       var321 = 2127649982 ^ var286;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1269778510) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (984769196 ^ var286)) {
                              int var315 = 1556659073 ^ var286;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -1844373198
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1322142280 ^ var286)) {
                                 var315 = 318652688 ^ var286;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 2112856763
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1955532677 ^ var286)) {
                                    var315 = 726348351 ^ var286;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -277514405) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1149908481 ^ var286)) {
                           int var313 = 2093330672 ^ var286;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 919502899 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1971902245 ^ var286)) {
                              var313 = 1710209169 ^ var286;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1962073115) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (887737907 ^ var286)) {
                        int var324 = 1979919104 ^ var286;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1131193801 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (2090337990 ^ var286)) {
                           var324 = 1512956345 ^ var286;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -207023862 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (509474290 ^ var286)) {
                              var324 = 1745463074 ^ var286;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != -1491416054) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (844763475 ^ var286)) {
                     int var305 = 1235434339 ^ var286;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1422327506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (2061515696 ^ var286)) {
                        var305 = 807205542 ^ var286;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == -1336760493 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (332396549 ^ var286)) {
                           var305 = 980626911 ^ var286;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == 1739129696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) == (1454311181 ^ var286)) {
                              var305 = 1950038551 ^ var286;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1782468353) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != (112433143 ^ var286));

            int var304 = 1782936442 ^ var286;
            throw new IllegalAccessException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 631824563) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != (1431102038 ^ var286));

         int var302 = 1372079259 ^ var286;
         throw new IOException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != 1268406136) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var286) != (123307762 ^ var286));

      int var303 = 1236294294 ^ var286;
      throw new IOException("double");
   }

   private Float m2709(EntityPlayer var1) {
      int var92;
      label284: {
         label283: {
            label282: {
               label293: {
                  var92 = 2132612686;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -118967693) {
                     var92 = 679933988;
                     if (var1 == null) {
                        m2731(var92, 264937400);
                        return null;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1144504609) {
                        break label293;
                     }

                     var92 = 21531553;
                     if (mc.thePlayer == null) {
                        m2731(var92, 637856829);
                        return null;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 172252424) {
                        break label282;
                     }

                     var92 = 1826465428;
                     if (mc.theWorld == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1726821539) {
                           return null;
                        }
                        break label293;
                     }

                     label279:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var92)) {
                           case 49094243:
                              var92 = 235740216;
                           case 467976610:
                              double var12 = 0.0;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1885921728) {
                                 break label279;
                              }

                              var92 = 854748352 ^ var92;
                              double var14 = 0.0;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -402946111) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -402946111) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != (1181222851 ^ var92));

                                 int var110 = 202771595 ^ var92;
                                 throw new IllegalAccessException("double");
                              }

                              var92 = 78351079 ^ var92;
                              double var16 = 0.0;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -1029189383) {
                                 break label279;
                              }

                              var92 = 1414118955 ^ var92;
                              int var18 = (byte)(1813857332 ^ var92);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1625956771) {
                                 break label283;
                              }

                              var92 = 125249523 ^ var92;

                              label266:
                              while (true) {
                                 byte var3 = (byte)(1802134503 ^ var92);
                                 if (var18 >= var3) {
                                    var92 ^= 1112103778;
                                    double var123;
                                    if (((var123 = var16 - 0.0) == 0.0 ? 0 : (var123 < 0.0 ? -1 : 1)) > (690174117 ^ var92)) {
                                       var92 = 1101519743 ^ var92;
                                       double var71 = var1.posX;
                                       double var73 = var71 + var12;
                                       double var80 = var1.posZ;
                                       double var82 = var80 + var14;
                                       this.m2715(var1, var73, var82);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1143414483) {
                                          int var107 = 2041631216 ^ var92;
                                          return this.m2710(var12, var14);
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1143414483) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != (1791966691 ^ var92));

                                       int var106 = 1841563169 ^ var92;
                                       throw new IllegalAccessException("double");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1226425641) {
                                       int var105 = 1867984061 ^ var92;
                                       return null;
                                    }
                                    break label279;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1532173883) {
                                    break label279;
                                 }

                                 var92 = 1601939274 ^ var92;
                                 double[] var45 = f2664;
                                 double var19 = var45[var18];
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -1601297303) {
                                    break label284;
                                 }

                                 var92 = 664545850 ^ var92;
                                 double[] var48 = f2665;
                                 double var21 = var48[var18];
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -1670416968) {
                                    break label282;
                                 }

                                 var92 = 679692968 ^ var92;
                                 double var23 = this.m2711(var1, var19, var21);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -663412487) {
                                    break label293;
                                 }

                                 var92 = 1333324623 ^ var92;
                                 double var124;
                                 if (((var124 = var23 - var16) == 0.0 ? 0 : (var124 < 0.0 ? -1 : 1)) > (1953910608 ^ var92)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -1548584317) {
                                       break label284;
                                    }

                                    var92 = 707193424 ^ var92;
                                    var16 = var23;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -226154494) {
                                       break label279;
                                    }

                                    var92 = 2080831979 ^ var92;
                                    var12 = var19;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 313714521) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 313714521) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != (670326688 ^ var92));

                                       int var97 = 1337254413 ^ var92;
                                       throw new IllegalAccessException("double");
                                    }

                                    var92 = 1207917151 ^ var92;
                                    var14 = var21;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 759707043) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 759707043) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != (1191821262 ^ var92));

                                       int var10000 = 1095210682 ^ var92;
                                       throw new IOException("double");
                                    }

                                    var92 = 741769024 ^ var92;
                                 } else {
                                    var92 = m2731(var92, 1038694052);
                                 }

                                 var18 += 1235188213 ^ var92;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1291571106) {
                                    break label283;
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var92)) {
                                       case 245675479:
                                          var92 ^= 632919840;
                                       case 703760461:
                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var92) != 25887388) {
                                                throw null;
                                             }

                                             throw new IOException();
                                          } catch (IOException var88) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var92)) {
                                                case 757933810:
                                                   var92 = 1256064136 ^ var92;
                                                   break;
                                                case 1631024803:
                                                   var92 = 1667059330 ^ var92;
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 2078081712) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 866164930) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1454618529 ^ var92)) {
                                                      int var99 = 293439387 ^ var92;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 2078081712
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (371234722 ^ var92)) {
                                                         var99 = 1456262680 ^ var92;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             var92 = 1678885777 ^ var92;
                                             continue label266;
                                          }
                                       case 1772265590:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 979582177) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != (565505945 ^ var92));

                                          int var98 = 2145182343 ^ var92;
                                          throw new RuntimeException("double");
                                       case 1972826756:
                                    }
                                 }
                              }
                           case 1130783087:
                              break;
                           case 2089277819:
                           default:
                              break label279;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != -1029189383) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1844613326 ^ var92)) {
                        int var111 = 392243230 ^ var92;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1885921728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1476950973 ^ var92)) {
                           var111 = 226918932 ^ var92;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -118967693 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1121835072 ^ var92)) {
                              var111 = 378771548 ^ var92;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -226154494 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1244352557 ^ var92)) {
                                 var111 = 495261750 ^ var92;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1226425641 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (909212024 ^ var92)) {
                                    var111 = 531705550 ^ var92;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1532173883
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1100539987 ^ var92)) {
                                       var111 = 1945876592 ^ var92;
                                       throw new IllegalAccessException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1726821539) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (143824071 ^ var92)) {
                     int var120 = 926195478 ^ var92;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1144504609 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1844010847 ^ var92)) {
                        var120 = 891382476 ^ var92;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -663412487 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1003983584 ^ var92)) {
                           var120 = 345568183 ^ var92;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 757933810) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1613819920 ^ var92)) {
                  int var117 = 14827183 ^ var92;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 172252424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1292481544 ^ var92)) {
                     var117 = 1783940431 ^ var92;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -1670416968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (742122264 ^ var92)) {
                        var117 = 1263516242 ^ var92;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1625956771) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (939986529 ^ var92)) {
               int var108 = 245358993 ^ var92;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == 1291571106 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (1925301471 ^ var92)) {
                  var108 = 392021814 ^ var92;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) != 1631024803) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (236242215 ^ var92)) {
            int var101 = 57987544 ^ var92;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -1985900208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (874834531 ^ var92)) {
               var101 = 666976156 ^ var92;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -1601297303 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (512673539 ^ var92)) {
                  var101 = 737967287 ^ var92;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == -1548584317 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var92) == (626562346 ^ var92)) {
                     var101 = 488173103 ^ var92;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }
   }

   private float m2710(double var1, double var3) {
      int var19 = 1403895839;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1653735174) {
         double var11 = Math.toDegrees(Math.atan2(var3, var1));
         return (float)(var11 - 90.0);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1653735174) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1187359812
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1170859551
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1933445278
         );

         throw new RuntimeException();
      }
   }

   private double m2711(EntityPlayer var1, double var2, double var4) {
      int var168;
      label688: {
         label687: {
            label748: {
               label685: {
                  label684: {
                     label749: {
                        label682: {
                           label681: {
                              label680: {
                                 label750: {
                                    label710: {
                                       var168 = 259127961;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 2073023688) {
                                          var168 = 1415177963;
                                          double var24 = -var4;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1563478182) {
                                             break label710;
                                          }

                                          var168 = 1167241614;
                                          double var26 = var2;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 747998322) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 747998322) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1440032164);

                                             throw new IOException("double");
                                          }

                                          var168 = 434543436;
                                          double var28 = 0.0;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -818619808) {
                                             break label750;
                                          }

                                          var168 = 349717297;
                                          double var30 = 0.0;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1497228920) {
                                             break label680;
                                          }

                                          var168 = 1831561931;
                                          int var32 = 0;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1767593563) {
                                             break label681;
                                          }

                                          var168 = 1655475351;
                                          AxisAlignedBB var57 = var1.getEntityBoundingBox();
                                          AxisAlignedBB var33 = var57.contract(0.03, 0.0, 0.03);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 358900923) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 358900923) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 656491962);

                                             throw new IOException("double");
                                          }

                                          var168 = 285610479;
                                          int var34 = 1;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -2010083464) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -2010083464) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1363810298);

                                             throw new RuntimeException("double");
                                          }

                                          var168 = 619690063;

                                          label676:
                                          while (true) {
                                             byte var111 = (byte)(619690051 ^ var168);
                                             if (var34 > var111) {
                                                m2731(var168, 114242671);
                                                return var28;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 662553209) {
                                                break label682;
                                             }

                                             var168 = 897682056 ^ var168;
                                             double var62 = var34;
                                             double var35 = var62 * 0.5;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1955490248) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1955490248) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (76819527 ^ var168));

                                                int var211 = 721426283 ^ var168;
                                                throw new IOException("double");
                                             }

                                             var168 = 1707456462 ^ var168;
                                             if (this.m2712(var1, var33, var2, var4, var30, var35) == (1957397769 ^ var168)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1520687029) {
                                                   break label681;
                                                }

                                                var168 = 686219207 ^ var168;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -496314766) {
                                                   label519:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                         case 47547298:
                                                            var168 ^= 1477156725;
                                                         case 1271452441:
                                                            break label519;
                                                         case 1520744223:
                                                            break;
                                                         case 1576565790:
                                                         default:
                                                            break label687;
                                                      }
                                                   }

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 67263769) {
                                                         throw null;
                                                      }

                                                      throw new RuntimeException();
                                                   } catch (RuntimeException var169) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                         case -2072684216:
                                                            var168 ^= 918581679;
                                                            break;
                                                         case 573976024:
                                                            var168 ^= 570957629;
                                                            break;
                                                         default:
                                                            throw new RuntimeException("Error in hash");
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 846648369) {
                                                      m2731(var168, 74340006);
                                                      return var28;
                                                   }
                                                }
                                                break label750;
                                             }

                                             var168 = 1484409658 ^ var168;
                                             var30 = var35;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1720611225) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1720611225) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1199311557 ^ var168));

                                                int var207 = 1220745377 ^ var168;
                                                throw new IllegalAccessException("double");
                                             }

                                             var168 = 753790822 ^ var168;
                                             byte var37 = (byte)(3940693 ^ var168);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 31525544) {
                                                break label681;
                                             }

                                             var168 = 1744674501 ^ var168;
                                             int var38 = (byte)(-1740750737 ^ var168);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1041104003) {
                                                break label749;
                                             }

                                             var168 ^= 259911720;

                                             while (true) {
                                                byte var113 = (byte)(1757171641 ^ var168);
                                                if (var38 > var113) {
                                                   label603:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                         case 81774627:
                                                            break;
                                                         case 183284424:
                                                            var168 ^= 2125930353;
                                                            break label603;
                                                         case 791011380:
                                                         default:
                                                            break label684;
                                                         case 920906093:
                                                            break label603;
                                                      }
                                                   }

                                                   if (var37 != (369840329 ^ var168)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1336244664) {
                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 573976024) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (2036422259 ^ var168)) {
                                                               int var201 = 612946878 ^ var168;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1336244664
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1398698323 ^ var168)) {
                                                                  var201 = 876097207 ^ var168;
                                                                  throw new IllegalAccessException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      var168 = 621502396 ^ var168;
                                                      var32 += 855641972 ^ var168;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1744798807) {
                                                         break label748;
                                                      }

                                                      var168 = 1993025067 ^ var168;
                                                      double var142 = var32;
                                                      double var144 = var142 * 2.0;
                                                      var28 += var144;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 777603826) {
                                                         break label681;
                                                      }

                                                      var168 = m2731(var168, 1295526269);

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 22468784) {
                                                            throw null;
                                                         }

                                                         throw new IOException();
                                                      } catch (IOException var172) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                            case -328408055:
                                                               var168 = 996198086 ^ var168;
                                                               break;
                                                            case 1201144088:
                                                               var168 = m2731(var168, 236870244);
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 929747512) {
                                                         break label750;
                                                      }

                                                      var168 = m2731(var168, 1091945274);
                                                   } else {
                                                      label570:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                            case 179698318:
                                                               var168 ^= 872274326;
                                                            case 1824578779:
                                                               var32 = (byte)(636914015 ^ var168);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 800344825) {
                                                                  break label680;
                                                               }

                                                               var168 = 1645088802 ^ var168;
                                                               break label570;
                                                            case 407582695:
                                                            default:
                                                               break label685;
                                                            case 2129939481:
                                                         }
                                                      }
                                                   }

                                                   var34 += 1207474556 ^ var168;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1069861866) {
                                                      break label681;
                                                   }

                                                   var168 = m2731(var168, 866934421);

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 23344901) {
                                                         throw null;
                                                      }

                                                      throw new RuntimeException();
                                                   } catch (RuntimeException var173) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                         case -1892025703:
                                                            var168 = 1441541933 ^ var168;
                                                            break;
                                                         case -1566163133:
                                                            var168 = 274716566 ^ var168;
                                                            break;
                                                         default:
                                                            throw new RuntimeException("Error in hash");
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 542671859) {
                                                         break label687;
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                            case 30739455:
                                                               var168 ^= 1088727089;
                                                            case 828113856:
                                                               continue label676;
                                                            case 1278277110:
                                                               break;
                                                            case 2040318238:
                                                            default:
                                                               break label688;
                                                         }
                                                      }
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1172471235) {
                                                   break label684;
                                                }

                                                var168 = 343860146 ^ var168;
                                                double var76 = var38;
                                                double var39 = var76 * 0.45;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -434806701) {
                                                   break label748;
                                                }

                                                var168 = 1404557404 ^ var168;
                                                double var81 = var1.posX;
                                                double var123 = var2 * var35;
                                                double var83 = var81 + var123;
                                                double var127 = var24 * var39;
                                                double var41 = var83 + var127;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 2074845873) {
                                                   break label750;
                                                }

                                                var168 = 1222701306 ^ var168;
                                                double var88 = var1.posZ;
                                                double var131 = var4 * var35;
                                                double var90 = var88 + var131;
                                                double var135 = var26 * var39;
                                                double var43 = var90 + var135;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1017914723) {
                                                   break label681;
                                                }

                                                var168 = 370382301 ^ var168;
                                                double var149 = var1.posY;
                                                if (this.m2714(var41, var149, var43) != (1904611697 ^ var168)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1942975605) {
                                                      break label750;
                                                   }

                                                   var168 ^= 1143852185;
                                                   double var109;
                                                   if (var38 == (900455912 ^ var168)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1386287295) {
                                                         break label676;
                                                      }

                                                      var168 ^= 2102274264;
                                                      var109 = 1.4;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1194305922) {
                                                         break label750;
                                                      }

                                                      label649:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                            case 222151656:
                                                               var168 ^= 1150401886;
                                                               break label649;
                                                            case 351771956:
                                                               break;
                                                            case 764047595:
                                                            default:
                                                               break label710;
                                                            case 892135739:
                                                               break label649;
                                                         }
                                                      }

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 136396833) {
                                                            throw null;
                                                         }

                                                         throw new IllegalAccessException();
                                                      } catch (IllegalAccessException var171) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                            case 1558217474:
                                                               var168 ^= 1458547316;
                                                               break;
                                                            case 1671578480:
                                                               var168 ^= 285733498;
                                                               break;
                                                            default:
                                                               throw new IllegalAccessException("Error in hash");
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -341978976) {
                                                         break label688;
                                                      }

                                                      var168 = m2731(var168, 1942717908);
                                                   } else {
                                                      label658:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                            case 134006874:
                                                               var168 ^= 286245845;
                                                            case 730728852:
                                                               break label658;
                                                            case 1804209120:
                                                            default:
                                                               break label750;
                                                            case 1847628836:
                                                         }
                                                      }

                                                      var109 = 1.0;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 622916073) {
                                                         break label750;
                                                      }

                                                      var168 ^= 1243357693;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1975647747) {
                                                      break label687;
                                                   }

                                                   var168 = 798344535 ^ var168;
                                                   double var159 = 6.5 - var35;
                                                   double var139 = var109 * var159;
                                                   var28 += var139;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 158323898) {
                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -901098231) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (968551471 ^ var168)) {
                                                            int var190 = 2125801347 ^ var168;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 158323898
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1795432625 ^ var168)) {
                                                               var190 = 694757912 ^ var168;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1566163133
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (360217132 ^ var168)) {
                                                                  var190 = 651602759 ^ var168;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   var168 = 2015550132 ^ var168;
                                                   byte var117;
                                                   if (var38 == (957292579 ^ var168)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -931593959) {
                                                         break label685;
                                                      }

                                                      var168 ^= 29782888;
                                                      var117 = (byte)(952718154 ^ var168);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -968189351) {
                                                         break label684;
                                                      }

                                                      label629:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                            case 185601414:
                                                               break label629;
                                                            case 235284904:
                                                               var168 ^= 1730576296;
                                                               break label629;
                                                            case 1716166015:
                                                            default:
                                                               break label749;
                                                            case 1975811707:
                                                         }
                                                      }

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 165624088) {
                                                            throw null;
                                                         }

                                                         throw new IllegalAccessException();
                                                      } catch (IllegalAccessException var170) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                            case -916683207:
                                                               var168 = 2032670658 ^ var168;
                                                               break;
                                                            case -8820966:
                                                               var168 = m2731(var168, 535604198);
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1849386) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1849386) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (981153464 ^ var168));

                                                         int var189 = 975892563 ^ var168;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var168 = 1326357450 ^ var168;
                                                   } else {
                                                      label638:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                            case 244152140:
                                                               var168 ^= 2137592122;
                                                            case 1065737441:
                                                               break label638;
                                                            case 1713083132:
                                                            default:
                                                               break label682;
                                                            case 1849099217:
                                                         }
                                                      }

                                                      var117 = (byte)(1181102361 ^ var168);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 858884298) {
                                                         break label750;
                                                      }

                                                      var168 = 1231760854 ^ var168;
                                                   }

                                                   var37 |= var117;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 2020140664) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 2020140664) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1904750481 ^ var168));

                                                      int var10000 = 1562386847 ^ var168;
                                                      throw new RuntimeException("double");
                                                   }

                                                   var168 = 1826364486 ^ var168;
                                                } else {
                                                   label668:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                         case 200519756:
                                                            var168 ^= 307696120;
                                                            break label668;
                                                         case 772114149:
                                                         default:
                                                            break label680;
                                                         case 1660434823:
                                                            break label668;
                                                         case 1905428393:
                                                      }
                                                   }
                                                }

                                                var38 += 1674641544 ^ var168;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 512230475) {
                                                   break label750;
                                                }

                                                var168 = 786037578 ^ var168;

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 88156865) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var174) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                      case -901098231:
                                                         var168 = 1872575953 ^ var168;
                                                         break;
                                                      case 1749540378:
                                                         var168 = m2731(var168, 467438771);
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1230783614) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1230783614) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1110226229 ^ var168));

                                                      int var195 = 679635761 ^ var168;
                                                      throw new RuntimeException("double");
                                                   }

                                                   var168 = 1047017672 ^ var168;
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 2073023688) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (665922071 ^ var168)) {
                                             int var193 = 31067208 ^ var168;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1386287295
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1375654091 ^ var168)) {
                                                var193 = 431276854 ^ var168;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1563478182) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (212331852 ^ var168));

                                    int var234 = 1378940415 ^ var168;
                                    throw new IllegalAccessException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 2074845873) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (477664586 ^ var168)) {
                                       int var222 = 1363590001 ^ var168;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -818619808
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1263115528 ^ var168)) {
                                          var222 = 223655386 ^ var168;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 858884298
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1962171205 ^ var168)) {
                                             var222 = 2034851178 ^ var168;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 1201144088
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1004008479 ^ var168)) {
                                                var222 = 2104033777 ^ var168;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 512230475
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1995435486 ^ var168)) {
                                                   var222 = 2114384833 ^ var168;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 1194305922
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1648977947 ^ var168)) {
                                                      var222 = 168323060 ^ var168;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -328408055
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (73451704 ^ var168)) {
                                                         var222 = 1261770800 ^ var168;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 929747512
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1955374922 ^ var168)) {
                                                            var222 = 1717642845 ^ var168;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 846648369
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1490753949 ^ var168)) {
                                                               var222 = 1357478424 ^ var168;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 622916073
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (312685725 ^ var168)) {
                                                                  var222 = 93572469 ^ var168;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1942975605
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (38034194 ^ var168)) {
                                                                     var222 = 1118788569 ^ var168;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -496314766
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1281256210 ^ var168)) {
                                                                        var222 = 174281686 ^ var168;
                                                                        throw new IllegalAccessException();
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 800344825) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1704299922 ^ var168)) {
                                    int var220 = 796788839 ^ var168;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1497228920
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1161208128 ^ var168)) {
                                       var220 = 1525761822 ^ var168;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1017914723) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (586945079 ^ var168)) {
                                 int var213 = 1807044068 ^ var168;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 777603826
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (129473455 ^ var168)) {
                                    var213 = 1748974465 ^ var168;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1520687029
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1023018622 ^ var168)) {
                                       var213 = 881311921 ^ var168;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 1069861866
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1877331829 ^ var168)) {
                                          var213 = 858668621 ^ var168;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 31525544
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1362458079 ^ var168)) {
                                             var213 = 239771038 ^ var168;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 1767593563
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1687728760 ^ var168)) {
                                                var213 = 1063394643 ^ var168;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 285499649
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1871357926 ^ var168)) {
                                                   var213 = 336322483 ^ var168;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 662553209) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (284070060 ^ var168));

                        int var212 = 974010148 ^ var168;
                        throw new RuntimeException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1041104003) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1701599616 ^ var168)) {
                           int var205 = 499374565 ^ var168;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -8820966 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (203372321 ^ var168)) {
                              var205 = 1036494163 ^ var168;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -968189351) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1042213536 ^ var168)) {
                        int var196 = 546481548 ^ var168;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -2072684216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1321528173 ^ var168)) {
                           var196 = 1102327857 ^ var168;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 1172471235 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (7650723 ^ var168)) {
                              var196 = 870674514 ^ var168;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -931593959) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1930911736 ^ var168));

               int var203 = 1950920831 ^ var168;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1744798807) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (110320025 ^ var168)) {
                  int var199 = 885086644 ^ var168;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -434806701 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (260532693 ^ var168)) {
                     var199 = 1888562098 ^ var168;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1975647747) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1973889825 ^ var168)) {
               int var208 = 138576355 ^ var168;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -916683207 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1743177858 ^ var168)) {
                  var208 = 307918504 ^ var168;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 542671859 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1087833693 ^ var168)) {
                     var208 = 156401445 ^ var168;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -341978976) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1894430256 ^ var168));

      int var204 = 673941474 ^ var168;
      throw new IOException("double");
   }

   private boolean m2712(EntityPlayer var1, AxisAlignedBB var2, double var3, double var5, double var7, double var9) {
      int var58 = 605032976;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 545296513) {
         var58 = 24591354;
         double var25 = var7 + 0.25;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 196730832) {
            var58 = 2082617859;

            while (true) {
               double var48 = var9 + 1.0E-4;
               double var74;
               if (((var74 = var25 - var48) == 0.0 ? 0 : (var74 < 0.0 ? -1 : 1)) > (2082617859 ^ var58)) {
                  var58 = m2731(var58, 670322106);
                  return (boolean)((byte)(1540782008 ^ var58));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -518926309) {
                  break;
               }

               var58 = 1488504055 ^ var58;
               double var43 = var3 * var25;
               double var55 = var5 * var25;
               AxisAlignedBB var27 = var2.offset(var43, 0.0, var55);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 618133409) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 618133409) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != (1163161636 ^ var58));

                  int var67 = 1189444226 ^ var58;
                  throw new IOException("double");
               }

               var58 = 1530173034 ^ var58;
               if (this.m2713(var1, var27) != (2142136478 ^ var58)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -42777357) {
                     var58 = 2024434671 ^ var58;
                     return (boolean)((byte)(117703537 ^ var58));
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -42777357) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (754364417 ^ var58)) {
                        int var10000 = 1141466531 ^ var58;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -558645814 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (253699095 ^ var58)) {
                           var10000 = 689954023 ^ var58;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               var58 = m2731(var58, 826108752);
               var25 += 0.25;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 1956126322) {
                  break;
               }

               var58 = m2731(var58, 1459394960);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var58) != 257434489) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var59) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var58)) {
                     case -1767411712:
                        var58 = 1020455354 ^ var58;
                        break;
                     case -1015229712:
                        var58 = 912891364 ^ var58;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 1882209745) {
                     break;
                  }

                  var58 ^= 1378106809;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -1767411712) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (180260384 ^ var58)) {
               int var68 = 709506219 ^ var58;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1015229712 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1468522178 ^ var58)) {
                  var68 = 1317185983 ^ var58;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 1882209745 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (511411938 ^ var58)) {
                     var68 = 1045014932 ^ var58;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 1956126322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (422029508 ^ var58)) {
                        var68 = 365597298 ^ var58;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -518926309 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1014218141 ^ var58)) {
                           var68 = 1804049276 ^ var58;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 196730832 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1850139040 ^ var58)) {
                              var68 = 1848504011 ^ var58;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 545296513) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 1414427649
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 941628296
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 810255199
         );

         throw new IOException("double");
      }
   }

   private boolean m2713(EntityPlayer var1, AxisAlignedBB var2) {
      int var99 = 2140155063;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -58628677) {
         label444: {
            label443: {
               label442: {
                  label474: {
                     var99 = 334889040;
                     int var10 = MathHelper.floor_double(var2.minX);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1615854976) {
                        var99 = 843284527;
                        double var26 = var2.maxX;
                        int var11 = MathHelper.floor_double(var26 + 1.0);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1843658375) {
                           var99 = 1398116703;
                           int var12 = MathHelper.floor_double(var2.minY);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1699968262) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1699968262) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 218872018);

                              throw new IOException("double");
                           }

                           var99 = 1502601683;
                           double var36 = var2.maxY;
                           int var13 = MathHelper.floor_double(var36 + 1.0);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -864088422) {
                              break label474;
                           }

                           var99 = 253782041;
                           int var14 = MathHelper.floor_double(var2.minZ);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2030256328) {
                              break label442;
                           }

                           var99 = 519121361;
                           double var46 = var2.maxZ;
                           int var15 = MathHelper.floor_double(var46 + 1.0);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -141996408) {
                              break label474;
                           }

                           var99 = 1481059752;
                           ArrayList var51 = new ArrayList();
                           ArrayList var16 = var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1036423870) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1036423870) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 874631534);

                              throw new IOException("double");
                           }

                           var99 = 362028368;
                           BlockPos.MutableBlockPos var52 = new BlockPos.MutableBlockPos();
                           BlockPos.MutableBlockPos var17 = var52;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1398740352) {
                              break label443;
                           }

                           var99 = 2035945861;
                           int var18 = var10;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -892302293) {
                              break label444;
                           }

                           var99 = 1825723122;

                           label439:
                           while (true) {
                              if (var18 >= var11) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                       case 47705190:
                                          var99 ^= 602432933;
                                          return (boolean)((byte)(1329215319 ^ var99));
                                       case 964939764:
                                          return (boolean)((byte)(1329215319 ^ var99));
                                       case 1223697851:
                                       default:
                                          break label444;
                                       case 2086609038:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1720883091) {
                                 break label444;
                              }

                              var99 = 736376623 ^ var99;
                              int var19 = var14;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 968044266) {
                                 break label442;
                              }

                              var99 = 477643924 ^ var99;

                              while (var19 < var15) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -630126006) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -630126006) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (806619551 ^ var99));

                                    int var141 = 1537186237 ^ var99;
                                    throw new RuntimeException("double");
                                 }

                                 var99 = 177069024 ^ var99;
                                 WorldClient var59 = mc.theWorld;
                                 byte var6 = (byte)(1371798249 ^ var99);
                                 BlockPos.MutableBlockPos var80 = var17.set(var18, var6, var19);
                                 if (var59.isBlockLoaded(var80) == (1371798185 ^ var99)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1910516406) {
                                       var99 = 445067661 ^ var99;
                                       return (boolean)((byte)(1262799653 ^ var99));
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1910516406) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (224816265 ^ var99)) {
                                          int var139 = 267698116 ^ var99;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1997924111
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1245635138 ^ var99)) {
                                             var139 = 1530298004 ^ var99;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 var99 = 278130788 ^ var99;
                                 int var20 = var12;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 176182890) {
                                    break label439;
                                 }

                                 var99 = 1143534197 ^ var99;

                                 while (true) {
                                    if (var20 < var13) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 734512576) {
                                          break label443;
                                       }

                                       var99 = 1151663860 ^ var99;
                                       if (var20 >= (1104938572 ^ var99)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 249573986) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 249573986) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (729663830 ^ var99)) {
                                                   int var134 = 153763624 ^ var99;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1845950144
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (102622171 ^ var99)) {
                                                      var134 = 1045660176 ^ var99;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var99 = 1117910751 ^ var99;
                                          short var82 = (short)(58585491 ^ var99);
                                          if (var20 >= var82) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 468681880) {
                                                var99 = 1929567078 ^ var99;
                                                return (boolean)((byte)(1887382516 ^ var99));
                                             }
                                             break label444;
                                          }

                                          var99 = m2731(var99, 1312848455);
                                          var17.set(var18, var20, var19);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1777096354) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1777096354) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1623882921 ^ var99));

                                             int var133 = 766327818 ^ var99;
                                             throw new IllegalAccessException("double");
                                          }

                                          var99 = 1951849828 ^ var99;
                                          WorldClient var70 = mc.theWorld;
                                          IBlockState var21 = var70.getBlockState(var17);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -883245695) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1075982281) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1853599856 ^ var99)) {
                                                   int var131 = 1696984994 ^ var99;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -883245695
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1125861885 ^ var99)) {
                                                      var131 = 1727252622 ^ var99;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var99 = 306543980 ^ var99;
                                          Block var73 = var21.getBlock();
                                          WorldClient var86 = mc.theWorld;
                                          var73.addCollisionBoxesToList(var86, var17, var21, var2, var16, var1);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1500600033) {
                                             break label444;
                                          }

                                          var99 = 1803311186 ^ var99;
                                          if (var16.isEmpty() == (1079145102 ^ var99)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 43226226) {
                                                var99 = 1553188988 ^ var99;
                                                return (boolean)((byte)(482458355 ^ var99));
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 43226226) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1692961106 ^ var99)) {
                                                   int var129 = 1690526902 ^ var99;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 1512462626
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1313674086 ^ var99)) {
                                                      var129 = 1615201604 ^ var99;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var99 = m2731(var99, 1462086098);
                                          var20 += 393730909 ^ var99;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1145120032) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1145120032) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1903516680 ^ var99));

                                             int var128 = 1227859917 ^ var99;
                                             throw new IOException("double");
                                          }

                                          var99 = 1888560856 ^ var99;

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 156232905) {
                                                throw null;
                                             }

                                             throw new RuntimeException();
                                          } catch (RuntimeException var100) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                                case 1060629539:
                                                   var99 = 187010053 ^ var99;
                                                   break;
                                                case 1954532115:
                                                   var99 = 38570211 ^ var99;
                                                   break;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1713081355) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1713081355) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1275377668 ^ var99));

                                                int var127 = 929313052 ^ var99;
                                                throw new IOException("double");
                                             }

                                             var99 = m2731(var99, 1773898041);
                                             continue;
                                          }
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                             case 261754351:
                                                var99 ^= 832777657;
                                                return (boolean)((byte)(1887382516 ^ var99));
                                             case 360004797:
                                                break;
                                             case 441974470:
                                             default:
                                                break label442;
                                             case 1942045768:
                                                return (boolean)((byte)(1887382516 ^ var99));
                                          }
                                       }
                                    }

                                    var99 = 1954192296 ^ var99;
                                    var19 += 1895981841 ^ var99;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -2012014461) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -2012014461) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (299546738 ^ var99));

                                       int var126 = 171015413 ^ var99;
                                       throw new IOException("double");
                                    }

                                    var99 = m2731(var99, 336095382);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 63116121) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var102) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                          case -1997924111:
                                             var99 = 1410331981 ^ var99;
                                             break;
                                          case 676355123:
                                             var99 = 1621461 ^ var99;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 680899227) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -435300464) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1933779554 ^ var99)) {
                                                int var10000 = 2023013418 ^ var99;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 680899227
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1187908532 ^ var99)) {
                                                   var10000 = 692251621 ^ var99;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }

                                       var99 = 1046255386 ^ var99;
                                       break;
                                    }
                                 }
                              }

                              var99 = m2731(var99, 2048127804);
                              var18 += 559796852 ^ var99;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 183407529) {
                                 break label444;
                              }

                              var99 = m2731(var99, 862122845);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 56246786) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var101) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                    case -1845950144:
                                       var99 = m2731(var99, 98510860);
                                       break;
                                    case 1075982281:
                                       var99 = m2731(var99, 1071926493);
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1090500320) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1090500320) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (864074715 ^ var99));

                                    int var142 = 431214885 ^ var99;
                                    throw new RuntimeException("double");
                                 }

                                 var99 = 2066897878 ^ var99;
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1843658375) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (144294490 ^ var99)) {
                           int var136 = 2109751669 ^ var99;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1615854976 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (961426736 ^ var99)) {
                              var136 = 1131240447 ^ var99;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 176182890 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (2063628896 ^ var99)) {
                                 var136 = 1610208444 ^ var99;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -864088422) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (362144346 ^ var99)) {
                        int var152 = 237408033 ^ var99;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -141996408 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (947157524 ^ var99)) {
                           var152 = 1440217832 ^ var99;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2030256328) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (37233056 ^ var99)) {
                     int var150 = 1529166175 ^ var99;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 968044266 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1237479347 ^ var99)) {
                        var150 = 1128704393 ^ var99;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 734512576) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (559073497 ^ var99)) {
                  int var148 = 1065927102 ^ var99;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1398740352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (2117968830 ^ var99)) {
                     var148 = 496488237 ^ var99;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 468681880) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1701712634 ^ var99)) {
               int var143 = 724028807 ^ var99;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 1720883091 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (338106263 ^ var99)) {
                  var143 = 2096954806 ^ var99;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -892302293 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1284346321 ^ var99)) {
                     var143 = 1622149861 ^ var99;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 183407529 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (693458678 ^ var99)) {
                        var143 = 931766190 ^ var99;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 1500600033 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1473322857 ^ var99)) {
                           var143 = 1781055919 ^ var99;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -58628677) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 368463067);

         throw new IOException("double");
      }
   }

   private boolean m2714(double var1, double var3, double var5) {
      int var42 = 322510933;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1714879832) {
         var42 = 186410703;
         int var14 = MathHelper.floor_double(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1491285624) {
            var42 = 1199139466;
            int var15 = MathHelper.floor_double(var5);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1003181138) {
               var42 = 195166375;
               int var25 = MathHelper.floor_double(var3);
               byte var9 = 1;
               int var16 = var25 - var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1561331000) {
                  label199: {
                     var42 = 2016256955;
                     byte var27 = 0;
                     byte var10 = 10;
                     int var37 = var16 - var10;
                     int var17 = Math.max(var27, var37);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1049813541) {
                        var42 = 989781269;
                        int var18 = var16;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -671684439) {
                           break label199;
                        }

                        var42 = 1224855195;

                        while (var18 >= var17) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1208906970) {
                              break label199;
                           }

                           var42 = 1386086624 ^ var42;
                           WorldClient var32 = mc.theWorld;
                           BlockPos var39 = new BlockPos(var14, var18, var15);
                           if (var32.isAirBlock(var39) == (463457915 ^ var42)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -587303976) {
                                 var42 = 2009037310 ^ var42;
                                 return (boolean)((byte)(1814083461 ^ var42));
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -587303976) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (388400237 ^ var42)) {
                                    int var53 = 977354603 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1627765803
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (304737718 ^ var42)) {
                                       var53 = 93905476 ^ var42;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           var42 = 1791946801 ^ var42;
                           var18 += -1901149771 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1970671021) {
                              break label199;
                           }

                           var42 = m2731(var42, 1456618842);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 210629228) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var43) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                 case -1308045229:
                                    var42 = m2731(var42, 1788728017);
                                    break;
                                 case 1008212097:
                                    var42 = m2731(var42, 996133835);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -421116200) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 440712843) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1690360226 ^ var42)) {
                                       int var10000 = 1569784932 ^ var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -421116200
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (952097143 ^ var42)) {
                                          var10000 = 1159472183 ^ var42;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              var42 = m2731(var42, 1440548416);
                           }
                        }

                        label135:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                              case 225691981:
                                 var42 ^= 709450058;
                                 return (boolean)((byte)(1665701840 ^ var42));
                              case 595200108:
                              default:
                                 break label135;
                              case 1244492855:
                                 return (boolean)((byte)(1665701840 ^ var42));
                              case 1382165559:
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1049813541) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (100666323 ^ var42));

                     int var55 = 894300327 ^ var42;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1308045229) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1197014985 ^ var42)) {
                        int var56 = 1987500710 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1970671021 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1960195547 ^ var42)) {
                           var56 = 1163653534 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -671684439 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (374291173 ^ var42)) {
                              var56 = 637559231 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1008212097 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1651983400 ^ var42)) {
                                 var56 = 1851872785 ^ var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1208906970 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1369388999 ^ var42)
                                    )
                                  {
                                    var56 = 1080008624 ^ var42;
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1561331000) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1944095239);

                  throw new RuntimeException("double");
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1003181138) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1149818273);

               throw new IOException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1491285624) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1485960666);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1714879832) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 303520258);

         throw new RuntimeException("double");
      }
   }

   private void m2715(EntityPlayer var1, double var2, double var4) {
      boolean var49;
      int var80;
      label151: {
         label150: {
            label149: {
               var80 = 712004910;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 1401071985) {
                  var80 = 127303940;
                  double var24 = var1.posX;
                  double var51 = mc.thePlayer.posX;
                  double var14 = var24 - var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1018431520) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1018431520) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1630463442);

                     throw new RuntimeException("double");
                  }

                  var80 = 159653636;
                  double var29 = var1.posZ;
                  double var55 = mc.thePlayer.posZ;
                  double var16 = var29 - var55;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1277229088) {
                     break label149;
                  }

                  var80 = 1974716656;
                  double var59 = mc.thePlayer.posX;
                  double var18 = var2 - var59;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1382135933) {
                     break label150;
                  }

                  var80 = 384360000;
                  double var63 = mc.thePlayer.posZ;
                  double var20 = var4 - var63;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -1220087296) {
                     var80 = 1662779171;
                     double var43 = var14 * var20;
                     double var69 = var16 * var18;
                     double var22 = var43 - var69;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 417331483) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 417331483) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 2073821934);

                        throw new IOException("double");
                     }

                     var80 = 1875935091;
                     if (!(var22 < 0.0)) {
                        var80 = 188592626;
                        var49 = false;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 1508741008) {
                           var80 = 1612424037;
                           break label151;
                        }
                        break label150;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 2122578843) {
                        var80 = 263179586;
                        var49 = true;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 2105436688) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 2105436688) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 85284360
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1687783344
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1950649799
                           );

                           throw new IOException("double");
                        }

                        var80 = 1403201767;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80) != 34360476) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var73) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var80)) {
                              case -1659287750:
                                 var80 = m2731(var80, 727759738);
                                 break;
                              case -1502708319:
                                 var80 = 531461326;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -971203349) {
                           var80 = m2731(var80, 416821496);
                           break label151;
                        }
                        break label150;
                     }
                     break label149;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1401071985) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (632731302 ^ var80)) {
                     int var10000 = 1383396214 ^ var80;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -1220087296 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (10191643 ^ var80)) {
                        var10000 = 1231157286 ^ var80;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1502708319) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (837148650 ^ var80)) {
                  int var87 = 1198283889 ^ var80;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 2122578843 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (794058421 ^ var80)) {
                     var87 = 1322034893 ^ var80;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 1277229088 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1872431236 ^ var80)) {
                        var87 = 1423411606 ^ var80;
                        throw new IOException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1508741008) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (460407828 ^ var80)) {
               int var84 = 1982713426 ^ var80;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -1382135933 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1217764241 ^ var80)) {
                  var84 = 400343088 ^ var80;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -971203349 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1374403797 ^ var80)) {
                     var84 = 692063108 ^ var80;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      this.f2681 = var49;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 14490411) {
         int var83 = 1820890003 ^ var80;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 14490411) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (501362580 ^ var80));

         int var82 = 1323382028 ^ var80;
         throw new RuntimeException("double");
      }
   }

   private float m2716() {
      float var5;
      int var23;
      label237: {
         var23 = 1690183594;
         label198:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 636566867) {
            var23 = 633286889;
            if (C31.isActived()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 771327817) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 771327817) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 971179486
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -2038066789
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 380693869
                  );

                  throw new RuntimeException("double");
               }

               var23 = 610227681;
               var5 = C31.getSmoothedYaw();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 586854153) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 586854153) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 534566999);

                  throw new IOException("double");
               }

               var23 = 1892725299;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23) != 177482130) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var22) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var23)) {
                     case -2038066789:
                        var23 = 218536063;
                        break;
                     case 2133672026:
                        var23 = m2731(var23, 1122185332);
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1748288504) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1748288504) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (1160969618 ^ var23));

                  int var42 = 2010061196 ^ var23;
                  throw new RuntimeException("double");
               }

               var23 = m2731(var23, 264432132);
               break label237;
            }

            label205:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                  case 153242492:
                     var23 = 2107668471;
                  case 482157338:
                     break label205;
                  case 902618317:
                     break;
                  case 2074153022:
                  default:
                     break label198;
               }
            }

            var5 = mc.thePlayer.rotationYaw;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -318521413) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -318521413) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (842493043 ^ var23));

               int var32 = 1172424402 ^ var23;
               throw new IllegalAccessException("double");
            }

            var23 = 2137261452 ^ var23;
            break label237;
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 636566867) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (94728943 ^ var23));

         int var10000 = 1019179502 ^ var23;
         throw new RuntimeException("double");
      }

      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 371430360) {
         var23 = 1547037757 ^ var23;
         float var4 = this.f2667.getValue().floatValue();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -141757902) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -141757902) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (286975917 ^ var23));

            int var41 = 653094446 ^ var23;
            throw new IllegalAccessException("double");
         }

         var23 = 632320267 ^ var23;
         if (this.f2681 != (2067918669 ^ var23)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -636519829) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -636519829) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (1450328 ^ var23));

               int var40 = 540324966 ^ var23;
               throw new IOException("double");
            }

            var23 = 1084829272 ^ var23;
            float var43 = var5 - var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -549058391) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -549058391) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (1396121844 ^ var23));

               int var39 = 1281843466 ^ var23;
               throw new RuntimeException("double");
            }

            var23 = m2731(var23, 733313032);

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23) != 263554805) {
                  throw null;
               }

               throw new IllegalAccessException();
            } catch (IllegalAccessException var21) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var23)) {
                  case -2098345752:
                     var23 = m2731(var23, 233814053);
                     break;
                  case 453865128:
                     var23 = m2731(var23, 517188845);
                     break;
                  default:
                     throw new IllegalAccessException("Error in hash");
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -309327424) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -309327424) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (2097129182 ^ var23));

                  int var38 = 806276040 ^ var23;
                  throw new IOException("double");
               }

               m2731(var23, 603132559);
               return var43;
            }
         }

         var23 = m2731(var23, 2008818829);
         float var16 = var5 + var4;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1743674880) {
            int var37 = 851236983 ^ var23;
            return var16;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1743674880) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (146927042 ^ var23)) {
            int var33 = 1178014111 ^ var23;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 371430360 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (613635858 ^ var23)) {
               var33 = 1620182493 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -2098345752 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (2108988208 ^ var23)) {
                  var33 = 756683911 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 2133672026 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1291622372 ^ var23)) {
                     var33 = 1215393547 ^ var23;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   private void m2717() {
      int var20;
      label87: {
         label86: {
            var20 = 173004483;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1384035864) {
               var20 = 1100964605;
               this.m2720();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 217782250) {
                  break label86;
               }

               var20 = 1505516598;
               boolean var2 = false;
               this.f2678 = var2;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -840769102) {
                  break label87;
               }

               var20 = 1996997082;
               boolean var10 = false;
               this.f2677 = var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1203892525) {
                  break label87;
               }

               var20 = 1843117270;
               boolean var11 = false;
               this.f2680 = var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1860036275) {
                  break label87;
               }

               var20 = 1937441519;
               boolean var12 = false;
               this.f2682 = var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1680337029) {
                  var20 = 868215843;
                  this.f2683 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1644207847) {
                     break label87;
                  }

                  var20 = 84003927;
                  this.f2684 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 672031416) {
                     break label87;
                  }

                  var20 = 1024244681;
                  this.f2685 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -395977143) {
                     return;
                  }
                  break label86;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1384035864) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (112499777 ^ var20)) {
                  int var10000 = 2033398843 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1680337029 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (829805870 ^ var20)) {
                     var10000 = 2051441848 ^ var20;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -395977143) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (2088673536 ^ var20)) {
               int var28 = 1786294499 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 217782250 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (243085777 ^ var20)) {
                  var28 = 785597386 ^ var20;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1644207847) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1781235500 ^ var20)) {
            int var22 = 1560802202 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1860036275 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1690100876 ^ var20)) {
               var22 = 216151055 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 672031416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1899601948 ^ var20)) {
                  var22 = 1967029788 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1203892525 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (627968577 ^ var20)) {
                     var22 = 729072971 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -840769102 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1817411788 ^ var20)) {
                        var22 = 1086329627 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1579634441 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1876091474 ^ var20)) {
                           var22 = 460223482 ^ var20;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void m2718() {
      int var9 = 277160569;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -2077682744) {
         var9 = 1052250940;
         this.f2686 = null;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -171927071) {
            var9 = 1530194256;
            this.f2687 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -643347838) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -643347838) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 634887716);

               throw new RuntimeException("double");
            }

            var9 = 1983266730;
            this.f2688 = 0L;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1313735341) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -171927071) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1449515865 ^ var9)) {
               int var10000 = 1151302854 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1313735341 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1335870633 ^ var9)) {
                  var10000 = 1241624251 ^ var9;
                  throw new IllegalAccessException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -2077682744) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1552555172);

         throw new RuntimeException("double");
      }
   }

   private void m2719() {
      int var10 = 1263021792;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1514239746) {
         var10 = 1481881100;
         this.m2718();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1029853086) {
            var10 = 1256817752;
            this.f2689 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1464607426) {
               var10 = 1318635205;
               this.f2690 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1959147050) {
                  var10 = 189296560;
                  this.f2691 = 0L;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1514372480) {
                     return;
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1464607426) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1579075036 ^ var10)) {
            int var10000 = 1641099874 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1029853086 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (302377042 ^ var10)) {
               var10000 = 1723860890 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1514239746 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1285664681 ^ var10)) {
                  var10000 = 1255903442 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1514372480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (755157962 ^ var10)) {
                     var10000 = 492464685 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1959147050 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (722385772 ^ var10)) {
                        var10000 = 1423912633 ^ var10;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   private void m2720() {
      int var41;
      label144: {
         label150: {
            var41 = 121805406;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 974443248) {
               var41 = 112703778;
               long var5 = System.currentTimeMillis();
               label139:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 901630224) {
                  var41 = 844655031;
                  if (this.f2689 != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1832694343) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1832694343) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1646159717);

                        throw new IllegalAccessException("double");
                     }

                     var41 = 1386228605;
                     if (this.f2690 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1795073046) {
                           break label144;
                        }

                        var41 = 1819640575;
                        if (!this.f2690.isDead) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1672222715) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1672222715) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 17122222);

                              throw new IOException("double");
                           }

                           var41 = 1469750340;
                           long var34 = this.f2691;
                           long var16 = var5 - var34;
                           if (var16 <= 250L) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1126899166) {
                                 break label139;
                              }

                              var41 = 1991533190;
                              Float var25 = this.f2689;
                              this.f2686 = var25;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1247603661) {
                                 break label150;
                              }

                              var41 = 184680780;
                              EntityPlayer var27 = this.f2690;
                              this.f2687 = var27;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1477446240) {
                                 break label144;
                              }

                              var41 = 398826474;
                              this.f2688 = var5;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1104355504) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1104355504) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1387123773);

                                 throw new IllegalAccessException("double");
                              }

                              var41 = 486024312;
                           } else {
                              var41 = m2731(var41, 1264760892);
                           }
                        } else {
                           var41 = m2731(var41, 1888331399);
                        }
                     } else {
                        var41 = m2731(var41, 1314393861);
                     }
                  } else {
                     var41 = 486024312;
                  }

                  this.f2689 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -406772800) {
                     var41 ^= 1554669958;
                     this.f2690 = null;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 43134962) {
                        var41 = 869614194 ^ var41;
                        this.f2691 = 0L;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1674036125) {
                           int var55 = 1725001299 ^ var41;
                           return;
                        }
                        break label150;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -406772800) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1080779432 ^ var41)) {
                        int var50 = 1512425631 ^ var41;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 43134962 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1180041966 ^ var41)) {
                           var50 = 236559326 ^ var41;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 974443248) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (498699448 ^ var41)) {
                  int var10000 = 1569393229 ^ var41;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 901630224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1458352124 ^ var41)) {
                     var10000 = 2004966440 ^ var41;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1126899166 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (619228879 ^ var41)) {
                        var10000 = 1162876178 ^ var41;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1431089416) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (513251072 ^ var41)) {
               int var52 = 1309694070 ^ var41;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1247603661 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (151777988 ^ var41)) {
                  var52 = 1342455318 ^ var41;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1674036125 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (2014987788 ^ var41)) {
                     var52 = 954580070 ^ var41;
                     throw new IOException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1477446240) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (971174452 ^ var41)) {
            int var48 = 1102445308 ^ var41;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1795073046 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1909676508 ^ var41)) {
               var48 = 735234727 ^ var41;
               throw new IOException("double");
            }
         }
      }
   }

   private void m2721() {
      int var34 = 812179761;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -2092496503) {
         label235: {
            var34 = 835564424;
            if (mc.theWorld == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1905419199) {
                  var34 = 1481997418;
                  this.f2693.clear();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1028922542) {
                     return;
                  }
                  break label235;
               }
            } else {
               label258: {
                  label252: {
                     label213:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                           case 8305178:
                              var34 = 215025419;
                           case 2070391246:
                              Iterator var3 = this.f2693.entrySet().iterator();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1720203352) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1720203352) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (1033290768 ^ var34));

                                 int var49 = 892471182 ^ var34;
                                 throw new IllegalAccessException("double");
                              }

                              for (var34 = 841182761 ^ var34; var3.hasNext() != (1056074018 ^ var34); var34 = 2014677508 ^ var34) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -141342447) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -141342447) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (1680161996 ^ var34));

                                    int var45 = 206439490 ^ var34;
                                    throw new IOException("double");
                                 }

                                 var34 = 1585438012 ^ var34;
                                 Entry var4 = (Entry)var3.next();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 74293491) {
                                    break label258;
                                 }

                                 var34 = 1663765348 ^ var34;
                                 WorldClient var19 = mc.theWorld;
                                 int var31 = (Integer)var4.getKey();
                                 Entity var5 = var19.getEntityByID(var31);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 490077136) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 490077136) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (881243543 ^ var34));

                                    int var44 = 1591509883 ^ var34;
                                    throw new IllegalAccessException("double");
                                 }

                                 label231: {
                                    var34 = 196676971 ^ var34;
                                    if (var5 instanceof EntityPlayer != (136294929 ^ var34)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1090359432) {
                                          break label258;
                                       }

                                       var34 ^= 1417658565;
                                       if (var5.isDead == (1549824724 ^ var34)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -486304094) {
                                             break label213;
                                          }

                                          var34 = 1428757319 ^ var34;
                                          if (((EntityPlayer)var5).deathTime == (155806099 ^ var34)) {
                                             var34 = m2731(var34, 1417632616);
                                             break label231;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1246448792) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1246448792) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (244794878 ^ var34)) {
                                                   int var10000 = 1394850067 ^ var34;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1838914439
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (151873864 ^ var34)) {
                                                      var10000 = 538653830 ^ var34;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var34 = 807863912 ^ var34;
                                       } else {
                                          var34 = 1695423791 ^ var34;
                                       }
                                    } else {
                                       var34 = 829545962 ^ var34;
                                    }

                                    var3.remove();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -881623079) {
                                       break label252;
                                    }

                                    var34 = 1683512576 ^ var34;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -374237222) {
                                    break label235;
                                 }

                                 var34 = m2731(var34, 1870315124);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 24404505) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var35) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                       case -1838914439:
                                          var34 = 1957392297 ^ var34;
                                          break;
                                       case -1502517967:
                                          var34 = 1915342720 ^ var34;
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 926882098) {
                                       break label258;
                                    }
                                 }
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                    case 167089475:
                                       int var48 = 781957218 ^ var34;
                                       return;
                                    case 466638165:
                                       break;
                                    case 1146091612:
                                       return;
                                    case 1197125507:
                                    default:
                                       break label252;
                                 }
                              }
                           case 1744618259:
                              break;
                           case 1821881596:
                           default:
                              break label213;
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -486304094) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (791894160 ^ var34));

                     int var43 = 68472677 ^ var34;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -881623079) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1195616038 ^ var34)) {
                        int var46 = 1798395786 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1502517967 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (326579281 ^ var34)) {
                           var46 = 1537535258 ^ var34;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 926882098) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1156221605 ^ var34)) {
                  int var50 = 1164216850 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1090359432 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (25862121 ^ var34)) {
                     var50 = 12935500 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -2092004864 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (728697559 ^ var34)) {
                        var50 = 1102204975 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1905419199 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1804371206 ^ var34)) {
                           var50 = 771870681 ^ var34;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 74293491 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1172453117 ^ var34)) {
                              var50 = 744615202 ^ var34;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -374237222) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1177250210 ^ var34)) {
               int var55 = 2081446494 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1028922542 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (218999067 ^ var34)) {
                  var55 = 1650203747 ^ var34;
                  throw new RuntimeException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -2092496503) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 86995019);

         throw new RuntimeException("double");
      }
   }

   private boolean m2722(EntityPlayer var1, int var2) {
      int var50;
      label230: {
         int var6;
         label204: {
            var50 = 1308691955;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1879601050) {
               var50 = 1943698634;
               if (var1 == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1630280109) {
                     return true;
                  }
                  break label230;
               }

               var50 = 1560367677;
               var6 = var1.getEntityId();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -401960470) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -401960470) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 572356900);

                  throw new IOException("double");
               }

               var50 = 1708363070;
               Map var13 = this.f2693;
               Integer var36 = var6;
               Integer var7 = (Integer)var13.get(var36);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 782002675) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 782002675) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1078613271);

                  throw new IOException("double");
               }

               var50 = 1925038112;
               if (var7 == null) {
                  var50 = 614946760;
                  break label204;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1779564285) {
                  var50 = 1305394985;
                  int var38 = var7;
                  int var18 = var2 - var38;
                  byte var39 = 10;
                  if (var18 >= var39) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1853225290) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1853225290) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1299330532);

                        throw new IOException("double");
                     }

                     var50 = 614946760;
                     break label204;
                  }

                  var50 = m2731(var50, 724090293);
                  int var8 = m2705(this.f2669.getValue());
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 925897955) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 925897955) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (492322940 ^ var50));

                     int var68 = 666785960 ^ var50;
                     throw new IllegalAccessException("double");
                  }

                  var50 = 347751465 ^ var50;
                  if (var8 <= (1918650037 ^ var50)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1830668885) {
                        var50 = 2085812991 ^ var50;
                        return (boolean)((byte)(235846731 ^ var50));
                     }
                  } else {
                     var50 ^= 663813776;
                     int var43 = var7;
                     int var9 = var2 - var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1369063126) {
                        var50 = 309800474 ^ var50;
                        if (var9 >= var8) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1037873658) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1037873658) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1034593696 ^ var50));

                              int var67 = 1905224674 ^ var50;
                              throw new RuntimeException("double");
                           }

                           var50 = 1310894734 ^ var50;
                           byte var73 = (byte)(161037488 ^ var50);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1288299912) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50)) {
                                    case 43576335:
                                       var50 ^= 904303767;
                                    case 2124212689:
                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50) != 87517622) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var49) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var50)) {
                                             case -469941967:
                                                var50 = m2731(var50, 1164913292);
                                                break;
                                             case 1424069664:
                                                var50 = 1938599982 ^ var50;
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -930867885) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -930867885) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (616125580 ^ var50));

                                             int var66 = 971502165 ^ var50;
                                             throw new IllegalAccessException("double");
                                          }

                                          m2731(var50, 1644793995);
                                          return (boolean)var73;
                                       }
                                    case 1096075061:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -469941967) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1135218234 ^ var50));

                                       int var65 = 796406649 ^ var50;
                                       throw new RuntimeException("double");
                                    case 1630692708:
                                 }
                              }
                           }
                           break label230;
                        }

                        var50 = m2731(var50, 1212082720);
                        byte var34 = (byte)(260406303 ^ var50);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 2083250424) {
                           int var64 = 345796158 ^ var50;
                           return (boolean)var34;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 2083250424) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1272799255 ^ var50)) {
                  int var10000 = 2046675240 ^ var50;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1830668885 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (150587825 ^ var50)) {
                     var10000 = 994597313 ^ var50;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1879601050 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (634145949 ^ var50)) {
                        var10000 = 1868842800 ^ var50;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1779564285 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1843249232 ^ var50)) {
                           var10000 = 1079649977 ^ var50;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1369063126 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (203217925 ^ var50)) {
                              var10000 = 1097910461 ^ var50;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }

         Map var20 = this.f2693;
         Integer var41 = var6;
         Integer var45 = var2;
         var20.put(var41, var45);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 624606785) {
            var50 = 1166603081 ^ var50;
            return (boolean)((byte)(1630512256 ^ var50));
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 624606785) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1632196111 ^ var50));

         int var69 = 1209538587 ^ var50;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1630280109) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1504658516 ^ var50)) {
            int var70 = 1961671308 ^ var50;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1886773840 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (984145187 ^ var50)) {
               var70 = 264383022 ^ var50;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1288299912 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1848223409 ^ var50)) {
                  var70 = 297347487 ^ var50;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var189;
      label1920: {
         label1921: {
            label1785: {
               label1784: {
                  label1935: {
                     label1781: {
                        label1780: {
                           label1923: {
                              label1778: {
                                 label1924: {
                                    label1776: {
                                       label1925: {
                                          label1774: {
                                             label1926: {
                                                label1772: {
                                                   label1936: {
                                                      label1928: {
                                                         label1768: {
                                                            label1767: {
                                                               label1766: {
                                                                  label1765: {
                                                                     label1764: {
                                                                        label1763: {
                                                                           label1762: {
                                                                              label1761: {
                                                                                 label1760: {
                                                                                    label1759: {
                                                                                       label1758: {
                                                                                          label1757: {
                                                                                             label1756: {
                                                                                                label1755: {
                                                                                                   label1754: {
                                                                                                      label1753: {
                                                                                                         label1752: {
                                                                                                            label1751: {
                                                                                                               var189 = 1874483801;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                  == 2110968523) {
                                                                                                                  var189 = 1826010390;
                                                                                                                  if (!this.isEnabled()) {
                                                                                                                     m2731(var189, 1545552325);
                                                                                                                     return;
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     != 1723181235) {
                                                                                                                     break label1751;
                                                                                                                  }

                                                                                                                  var189 = 1863280599;
                                                                                                                  if (var1.isPost()) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        == 2021342907) {
                                                                                                                        return;
                                                                                                                     }
                                                                                                                     break label1758;
                                                                                                                  }

                                                                                                                  var189 = m2731(var189, 306848887);
                                                                                                                  if (this.isInGame() == (2101691296 ^ var189)) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        != -366338813) {
                                                                                                                        break label1920;
                                                                                                                     }

                                                                                                                     var189 = 1095312534 ^ var189;
                                                                                                                     this.m2717();
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        == -530368079) {
                                                                                                                        int var360 = 1521839092 ^ var189;
                                                                                                                        return;
                                                                                                                     }
                                                                                                                     break label1926;
                                                                                                                  }

                                                                                                                  var189 = 1975078858 ^ var189;
                                                                                                                  int var113 = this.f2692;
                                                                                                                  byte var3 = (byte)(150735979 ^ var189);
                                                                                                                  int var114 = var113 + var3;
                                                                                                                  this.f2692 = var114;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     != 1205887824) {
                                                                                                                     break label1752;
                                                                                                                  }

                                                                                                                  var189 = 2007920098 ^ var189;
                                                                                                                  int var4 = this.f2692;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     != -91026365) {
                                                                                                                     while (true) {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != -754755127
                                                                                                                        ) {
                                                                                                                        }

                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           == (1719475956 ^ var189)) {
                                                                                                                           int var352 = 669190748 ^ var189;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 == -1779092519
                                                                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 == (1953325926 ^ var189)) {
                                                                                                                              var352 = 333063930 ^ var189;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    == -91026365
                                                                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    == (318352610 ^ var189)) {
                                                                                                                                 var352 = 149432510 ^ var189;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       == 358236443
                                                                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       == (1769873423 ^ var189)
                                                                                                                                    )
                                                                                                                                  {
                                                                                                                                    var352 = 1775783377
                                                                                                                                       ^ var189;
                                                                                                                                    throw new IOException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }

                                                                                                                  var189 = 1693221274 ^ var189;
                                                                                                                  this.m2721();
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     != -571015024) {
                                                                                                                     break label1753;
                                                                                                                  }

                                                                                                                  var189 = 1571655911 ^ var189;
                                                                                                                  byte var5 = (byte)(1175679220 ^ var189);
                                                                                                                  label1745:
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     == 815499178) {
                                                                                                                     label1793: {
                                                                                                                        var189 = 1718456617 ^ var189;
                                                                                                                        if (this.f2674.isEnabled()
                                                                                                                           == (545186268 ^ var189)) {
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != 66522849) {
                                                                                                                              break label1920;
                                                                                                                           }

                                                                                                                           var189 = 1086228195 ^ var189;
                                                                                                                           if (this.f2675.isEnabled()
                                                                                                                              == (1623222079 ^ var189)) {
                                                                                                                              var189 = m2731(var189, 2101536859);
                                                                                                                              break label1793;
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != 100874747) {
                                                                                                                              do {
                                                                                                                                 while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 100874747
                                                                                                                                 ) {
                                                                                                                                 }
                                                                                                                              } while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != (1327686885 ^ var189)
                                                                                                                              );

                                                                                                                              int var10000 = 1849514759
                                                                                                                                 ^ var189;
                                                                                                                              throw new IllegalAccessException(
                                                                                                                                 "double"
                                                                                                                              );
                                                                                                                           }

                                                                                                                           var189 = 1297107130 ^ var189;
                                                                                                                        } else {
                                                                                                                           var189 = m2731(var189, 233754201);
                                                                                                                        }

                                                                                                                        byte var109;
                                                                                                                        label1795: {
                                                                                                                           if (this.f2674.isEnabled()
                                                                                                                              != (764424069 ^ var189)) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 1820425257) {
                                                                                                                                 break label1745;
                                                                                                                              }

                                                                                                                              var189 = 1944080031 ^ var189;
                                                                                                                              if (EnchantmentHelper.getKnockbackModifier(
                                                                                                                                    mc.thePlayer
                                                                                                                                 )
                                                                                                                                 <= (1584423194 ^ var189)) {
                                                                                                                                 var189 = 895326373 ^ var189;
                                                                                                                                 var109 = (byte)(
                                                                                                                                    1798175167 ^ var189
                                                                                                                                 );
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != 1500499451) {
                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             != 1500499451
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             1822523833
                                                                                                                                                ^ var189
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var229 = 514532102
                                                                                                                                       ^ var189;
                                                                                                                                    throw new IOException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 var189 = 1191227744 ^ var189;
                                                                                                                                 break label1795;
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != -209516334) {
                                                                                                                                 break label1924;
                                                                                                                              }

                                                                                                                              var189 = 908076869 ^ var189;
                                                                                                                           } else {
                                                                                                                              var189 = 1170237914 ^ var189;
                                                                                                                           }

                                                                                                                           var109 = (byte)(1750091358 ^ var189);
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != 1115828987) {
                                                                                                                              do {
                                                                                                                                 while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 1115828987
                                                                                                                                 ) {
                                                                                                                                 }
                                                                                                                              } while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != (1196216793 ^ var189)
                                                                                                                              );

                                                                                                                              int var346 = 1783276366 ^ var189;
                                                                                                                              throw new IOException("double");
                                                                                                                           }

                                                                                                                           label1734:
                                                                                                                           while (true) {
                                                                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var189
                                                                                                                              )) {
                                                                                                                                 case 169598984:
                                                                                                                                    var189 ^= 892176423;
                                                                                                                                    break label1734;
                                                                                                                                 case 972837245:
                                                                                                                                    break;
                                                                                                                                 case 1663269307:
                                                                                                                                    break label1734;
                                                                                                                                 case 1821973236:
                                                                                                                                 default:
                                                                                                                                    break label1754;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           try {
                                                                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 86220149) {
                                                                                                                                 throw null;
                                                                                                                              }

                                                                                                                              throw new IllegalAccessException();
                                                                                                                           } catch (IllegalAccessException var186) {
                                                                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                 var189
                                                                                                                              )) {
                                                                                                                                 case -336694334:
                                                                                                                                    var189 = 248969609 ^ var189;
                                                                                                                                    break;
                                                                                                                                 case 966235536:
                                                                                                                                    var189 = 1419363651
                                                                                                                                       ^ var189;
                                                                                                                                    break;
                                                                                                                                 default:
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                       "Error in hash"
                                                                                                                                    );
                                                                                                                              }
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != -1655062646) {
                                                                                                                              break label1921;
                                                                                                                           }

                                                                                                                           var189 = m2731(var189, 2139520814);
                                                                                                                        }

                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != 1634354937) {
                                                                                                                           break label1755;
                                                                                                                        }

                                                                                                                        byte var37;
                                                                                                                        label1797: {
                                                                                                                           var189 = 304721105 ^ var189;
                                                                                                                           if (this.f2675.isEnabled()
                                                                                                                              != (1040507918 ^ var189)) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != -265871247) {
                                                                                                                                 break label1757;
                                                                                                                              }

                                                                                                                              var189 = 567054004 ^ var189;
                                                                                                                              ItemStack var117 = mc.thePlayer
                                                                                                                                 .getHeldItem();
                                                                                                                              if (this.m2724(var117)
                                                                                                                                 == (533228218 ^ var189)) {
                                                                                                                                 label1708:
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 227823872:
                                                                                                                                          var189 ^= 1534196437;
                                                                                                                                       case 639311349:
                                                                                                                                          break label1708;
                                                                                                                                       case 723809832:
                                                                                                                                          break;
                                                                                                                                       case 1856714443:
                                                                                                                                       default:
                                                                                                                                          break label1758;
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 var37 = (byte)(
                                                                                                                                    1153011823 ^ var189
                                                                                                                                 );
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != 634159994) {
                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             != 634159994
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             1297060205
                                                                                                                                                ^ var189
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var231 = 1901390277
                                                                                                                                       ^ var189;
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 var189 = 1885597939 ^ var189;
                                                                                                                                 break label1797;
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != -29141552) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != -29141552
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != (15396158 ^ var189)
                                                                                                                                 );

                                                                                                                                 int var230 = 1511367340
                                                                                                                                    ^ var189;
                                                                                                                                 throw new IllegalAccessException(
                                                                                                                                    "double"
                                                                                                                                 );
                                                                                                                              }

                                                                                                                              var189 = 264017699 ^ var189;
                                                                                                                           } else {
                                                                                                                              label1718:
                                                                                                                              while (true) {
                                                                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var189
                                                                                                                                 )) {
                                                                                                                                    case 136923103:
                                                                                                                                       var189 ^= 779098519;
                                                                                                                                    case 958311883:
                                                                                                                                       break label1718;
                                                                                                                                    case 1724833340:
                                                                                                                                       break;
                                                                                                                                    case 1943971474:
                                                                                                                                    default:
                                                                                                                                       break label1753;
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           }

                                                                                                                           var37 = (byte)(276102552 ^ var189);
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != -2086146872) {
                                                                                                                              break label1756;
                                                                                                                           }

                                                                                                                           var189 = m2731(var189, 610287350);

                                                                                                                           try {
                                                                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 82316979) {
                                                                                                                                 throw null;
                                                                                                                              }

                                                                                                                              throw new IOException();
                                                                                                                           } catch (IOException var185) {
                                                                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                 var189
                                                                                                                              )) {
                                                                                                                                 case -1599726727:
                                                                                                                                    var189 = 438402996 ^ var189;
                                                                                                                                    break;
                                                                                                                                 case -234824742:
                                                                                                                                    var189 = 1886758816
                                                                                                                                       ^ var189;
                                                                                                                                    break;
                                                                                                                                 default:
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                       "Error in hash"
                                                                                                                                    );
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 1907222233) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != 1907222233
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != (697774049 ^ var189)
                                                                                                                                 );

                                                                                                                                 int var333 = 329688470
                                                                                                                                    ^ var189;
                                                                                                                                 throw new IllegalAccessException(
                                                                                                                                    "double"
                                                                                                                                 );
                                                                                                                              }

                                                                                                                              var189 = m2731(var189, 451927111);
                                                                                                                           }
                                                                                                                        }

                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != -1496120095) {
                                                                                                                           break label1759;
                                                                                                                        }

                                                                                                                        byte var112;
                                                                                                                        label1801: {
                                                                                                                           var189 = 1429248314 ^ var189;
                                                                                                                           if (var109 == (1642789286 ^ var189)) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 257412403) {
                                                                                                                                 break label1760;
                                                                                                                              }

                                                                                                                              var189 = 1868900039 ^ var189;
                                                                                                                              if (var37 == (244309857 ^ var189)
                                                                                                                                 )
                                                                                                                               {
                                                                                                                                 var189 = 146866527 ^ var189;
                                                                                                                                 var112 = (byte)(
                                                                                                                                    105831998 ^ var189
                                                                                                                                 );
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != 846655984) {
                                                                                                                                    break label1761;
                                                                                                                                 }

                                                                                                                                 var189 ^= 997823834;
                                                                                                                                 break label1801;
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 1954478856) {
                                                                                                                                 break label1781;
                                                                                                                              }

                                                                                                                              var189 = 1636629810 ^ var189;
                                                                                                                           } else {
                                                                                                                              var189 = 250207221 ^ var189;
                                                                                                                           }

                                                                                                                           var112 = (byte)(1862476370 ^ var189);
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != 2014909083) {
                                                                                                                              do {
                                                                                                                                 while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 2014909083
                                                                                                                                 ) {
                                                                                                                                 }
                                                                                                                              } while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != (1207122251 ^ var189)
                                                                                                                              );

                                                                                                                              int var328 = 2032760478 ^ var189;
                                                                                                                              throw new RuntimeException(
                                                                                                                                 "double"
                                                                                                                              );
                                                                                                                           }

                                                                                                                           var189 = 1305304418 ^ var189;

                                                                                                                           try {
                                                                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 57685152) {
                                                                                                                                 throw null;
                                                                                                                              }

                                                                                                                              throw new RuntimeException();
                                                                                                                           } catch (RuntimeException var184) {
                                                                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                 var189
                                                                                                                              )) {
                                                                                                                                 case 263036963:
                                                                                                                                    var189 = 1179539402
                                                                                                                                       ^ var189;
                                                                                                                                    break;
                                                                                                                                 case 376699273:
                                                                                                                                    var189 = m2731(
                                                                                                                                       var189, 91593983
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                 default:
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                       "Error in hash"
                                                                                                                                    );
                                                                                                                              }
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != 1038032497) {
                                                                                                                              break label1923;
                                                                                                                           }

                                                                                                                           label1697:
                                                                                                                           while (true) {
                                                                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var189
                                                                                                                              )) {
                                                                                                                                 case 217853668:
                                                                                                                                    var189 ^= 445425834;
                                                                                                                                 case 549332165:
                                                                                                                                    break label1697;
                                                                                                                                 case 553772209:
                                                                                                                                 default:
                                                                                                                                    break label1761;
                                                                                                                                 case 1632149371:
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }

                                                                                                                        var5 = var112;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != -373662943) {
                                                                                                                           break label1762;
                                                                                                                        }

                                                                                                                        var189 = 548783104 ^ var189;
                                                                                                                     }

                                                                                                                     if (var5 == (495095652 ^ var189)) {
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != -334202080) {
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -334202080
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != (1123414626 ^ var189)
                                                                                                                           );

                                                                                                                           int var322 = 2120789731 ^ var189;
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "double"
                                                                                                                           );
                                                                                                                        }

                                                                                                                        var189 = 1481630931 ^ var189;
                                                                                                                        this.m2717();
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           == 778788282) {
                                                                                                                           int var321 = 1668281378 ^ var189;
                                                                                                                           return;
                                                                                                                        }
                                                                                                                        break label1935;
                                                                                                                     }

                                                                                                                     var189 = 769444247 ^ var189;
                                                                                                                     EntityPlayer var170 = null;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        != -2098055271) {
                                                                                                                        break label1763;
                                                                                                                     }

                                                                                                                     byte var111;
                                                                                                                     label1803: {
                                                                                                                        label1804: {
                                                                                                                           var189 ^= 450710855;
                                                                                                                           if (mc.gameSettings
                                                                                                                                 .keyBindAttack
                                                                                                                                 .isKeyDown()
                                                                                                                              == (713231284 ^ var189)) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 1410882977) {
                                                                                                                                 break label1762;
                                                                                                                              }

                                                                                                                              var189 = 1521045693 ^ var189;
                                                                                                                              if (C86.target == null) {
                                                                                                                                 var189 = 562973676 ^ var189;
                                                                                                                                 break label1804;
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != -2125277109) {
                                                                                                                                 break label1745;
                                                                                                                              }

                                                                                                                              var189 = 1610940576 ^ var189;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != -2122654392) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != -2122654392
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != (973638751 ^ var189)
                                                                                                                                 );

                                                                                                                                 int var232 = 1822027036
                                                                                                                                    ^ var189;
                                                                                                                                 throw new IOException("double");
                                                                                                                              }

                                                                                                                              var189 = 2084059282 ^ var189;
                                                                                                                              if (this.m2723()
                                                                                                                                 == (1813472059 ^ var189)) {
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 23936085:
                                                                                                                                          var189 ^= 1035170782;
                                                                                                                                          break label1804;
                                                                                                                                       case 620090316:
                                                                                                                                          break;
                                                                                                                                       case 1079777053:
                                                                                                                                          break label1804;
                                                                                                                                       case 1552422812:
                                                                                                                                       default:
                                                                                                                                          break label1921;
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 1622874587) {
                                                                                                                                 break label1753;
                                                                                                                              }

                                                                                                                              var189 = 608956344 ^ var189;
                                                                                                                           } else {
                                                                                                                              var189 = 1658816311 ^ var189;
                                                                                                                           }

                                                                                                                           var111 = (byte)(1214024834 ^ var189);
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != 1122264090) {
                                                                                                                              break label1764;
                                                                                                                           }

                                                                                                                           var189 = m2731(var189, 1690047749);

                                                                                                                           try {
                                                                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 116589971) {
                                                                                                                                 throw null;
                                                                                                                              }

                                                                                                                              throw new IllegalAccessException();
                                                                                                                           } catch (IllegalAccessException var183) {
                                                                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                 var189
                                                                                                                              )) {
                                                                                                                                 case -710008936:
                                                                                                                                    var189 = 868848481 ^ var189;
                                                                                                                                    break;
                                                                                                                                 case 1728367665:
                                                                                                                                    var189 = m2731(
                                                                                                                                       var189, 94161172
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                 default:
                                                                                                                                    throw new IOException(
                                                                                                                                       "Error in hash"
                                                                                                                                    );
                                                                                                                              }
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != 1273136273) {
                                                                                                                              break label1923;
                                                                                                                           }

                                                                                                                           while (true) {
                                                                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var189
                                                                                                                              )) {
                                                                                                                                 case 6354278:
                                                                                                                                    var189 ^= 412903403;
                                                                                                                                    break label1803;
                                                                                                                                 case 484679914:
                                                                                                                                 default:
                                                                                                                                    break label1776;
                                                                                                                                 case 1020866643:
                                                                                                                                    break label1803;
                                                                                                                                 case 2110123874:
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }

                                                                                                                        var111 = (byte)(1369706725 ^ var189);
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != -1927248086) {
                                                                                                                           break label1765;
                                                                                                                        }

                                                                                                                        var189 = 1615079324 ^ var189;
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        != -1895711799) {
                                                                                                                        break label1763;
                                                                                                                     }

                                                                                                                     var189 = 1666446820 ^ var189;
                                                                                                                     if (var111 != (1387512477 ^ var189)) {
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != -1784802070) {
                                                                                                                           break label1935;
                                                                                                                        }

                                                                                                                        var189 = 1994395366 ^ var189;
                                                                                                                        boolean var165 = this.f2673.isEnabled();
                                                                                                                        var170 = C400.findClosest(9.0, var165);
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != 580805593) {
                                                                                                                           break label1751;
                                                                                                                        }

                                                                                                                        var189 = 398427046 ^ var189;
                                                                                                                     } else {
                                                                                                                        var189 = m2731(var189, 1633652032);
                                                                                                                     }

                                                                                                                     byte var56;
                                                                                                                     if (EnchantmentHelper.getKnockbackModifier(
                                                                                                                           mc.thePlayer
                                                                                                                        )
                                                                                                                        > (871124957 ^ var189)) {
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != -1620934935) {
                                                                                                                           break label1936;
                                                                                                                        }

                                                                                                                        var189 ^= 2073958144;
                                                                                                                        var56 = (byte)(1215453404 ^ var189);
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != 1133692650) {
                                                                                                                           break label1784;
                                                                                                                        }

                                                                                                                        var189 = m2731(var189, 2083382747);

                                                                                                                        try {
                                                                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != 91834980) {
                                                                                                                              throw null;
                                                                                                                           }

                                                                                                                           throw new IllegalAccessException();
                                                                                                                        } catch (IllegalAccessException var182) {
                                                                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                              var189
                                                                                                                           )) {
                                                                                                                              case -1560418255:
                                                                                                                                 var189 = m2731(
                                                                                                                                    var189, 1135799321
                                                                                                                                 );
                                                                                                                                 break;
                                                                                                                              case -1031829656:
                                                                                                                                 var189 = 1872929266 ^ var189;
                                                                                                                                 break;
                                                                                                                              default:
                                                                                                                                 throw new IllegalAccessException(
                                                                                                                                    "Error in hash"
                                                                                                                                 );
                                                                                                                           }
                                                                                                                        }

                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != -1083537157) {
                                                                                                                           break label1754;
                                                                                                                        }

                                                                                                                        var189 = 1155433282 ^ var189;
                                                                                                                     } else {
                                                                                                                        var189 = m2731(var189, 679587313);
                                                                                                                        var56 = (byte)(460186156 ^ var189);
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != -613478048) {
                                                                                                                           break label1757;
                                                                                                                        }

                                                                                                                        var189 = 677261425 ^ var189;
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        != -1717660951) {
                                                                                                                        break label1766;
                                                                                                                     }

                                                                                                                     byte var122;
                                                                                                                     label1827: {
                                                                                                                        var189 = 1647650628 ^ var189;
                                                                                                                        label1649:
                                                                                                                        if (var170 != null) {
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != -2009618230) {
                                                                                                                              break label1745;
                                                                                                                           }

                                                                                                                           var189 = 1904311614 ^ var189;
                                                                                                                           if (var56 == (545753127 ^ var189)) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 71057721) {
                                                                                                                                 break label1765;
                                                                                                                              }

                                                                                                                              var189 = 250925895 ^ var189;
                                                                                                                              if (this.m2706()
                                                                                                                                 == (779311968 ^ var189)) {
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 46509979:
                                                                                                                                          break;
                                                                                                                                       case 167751545:
                                                                                                                                          var189 ^= 573205520;
                                                                                                                                       case 209722669:
                                                                                                                                          break label1649;
                                                                                                                                       case 1253089178:
                                                                                                                                       default:
                                                                                                                                          break label1785;
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 1939528449) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != 1939528449
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != (464587571 ^ var189)
                                                                                                                                 );

                                                                                                                                 int var233 = 668425062
                                                                                                                                    ^ var189;
                                                                                                                                 throw new IllegalAccessException(
                                                                                                                                    "double"
                                                                                                                                 );
                                                                                                                              }

                                                                                                                              var189 = 73541770 ^ var189;
                                                                                                                           } else {
                                                                                                                              var189 = m2731(var189, 177667021);
                                                                                                                           }

                                                                                                                           var122 = (byte)(705786859 ^ var189);
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != 1351327569) {
                                                                                                                              break label1764;
                                                                                                                           }

                                                                                                                           var189 = m2731(var189, 379780185);

                                                                                                                           try {
                                                                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 94100185) {
                                                                                                                                 throw null;
                                                                                                                              }

                                                                                                                              throw new IOException();
                                                                                                                           } catch (IOException var181) {
                                                                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                 var189
                                                                                                                              )) {
                                                                                                                                 case -754755127:
                                                                                                                                    var189 = 210746023 ^ var189;
                                                                                                                                    break;
                                                                                                                                 case -442729063:
                                                                                                                                    var189 = 173825581 ^ var189;
                                                                                                                                    break;
                                                                                                                                 default:
                                                                                                                                    throw new IOException(
                                                                                                                                       "Error in hash"
                                                                                                                                    );
                                                                                                                              }
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != -1216443151) {
                                                                                                                              break label1925;
                                                                                                                           }

                                                                                                                           var189 = m2731(var189, 1075827748);
                                                                                                                           break label1827;
                                                                                                                        } else {
                                                                                                                           var189 = m2731(var189, 1566556777);
                                                                                                                        }

                                                                                                                        var122 = (byte)(207173488 ^ var189);
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           != 1657387904) {
                                                                                                                           break label1767;
                                                                                                                        }

                                                                                                                        var189 = 2057908938 ^ var189;
                                                                                                                     }

                                                                                                                     this.f2678 = (boolean)var122;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        != -1216336429) {
                                                                                                                        do {
                                                                                                                           while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != -1216336429
                                                                                                                           ) {
                                                                                                                           }
                                                                                                                        } while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              != (65258982 ^ var189)
                                                                                                                        );

                                                                                                                        int var297 = 702032713 ^ var189;
                                                                                                                        throw new IOException("double");
                                                                                                                     }

                                                                                                                     var189 = 1055586327 ^ var189;
                                                                                                                     if (this.f2678 == (1209728429 ^ var189)) {
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           == 1087892842) {
                                                                                                                           var189 = 469117669 ^ var189;
                                                                                                                           this.m2717();
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              == -1620657598) {
                                                                                                                              int var296 = 1355695619 ^ var189;
                                                                                                                              return;
                                                                                                                           }

                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1620657598
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != (1061778583 ^ var189)
                                                                                                                           );

                                                                                                                           int var295 = 1770827496 ^ var189;
                                                                                                                           throw new RuntimeException("double");
                                                                                                                        }
                                                                                                                        break label1784;
                                                                                                                     }

                                                                                                                     label1631:
                                                                                                                     while (true) {
                                                                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var189
                                                                                                                        )) {
                                                                                                                           case 196346725:
                                                                                                                              var189 ^= 808444932;
                                                                                                                           case 713799958:
                                                                                                                              Float var128;
                                                                                                                              if (this.m2707()
                                                                                                                                 != (2016745897 ^ var189)) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1045902005) {
                                                                                                                                    break label1924;
                                                                                                                                 }

                                                                                                                                 var189 = 1865047716 ^ var189;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1191561112) {
                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             != -1191561112
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             698336792 ^ var189
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var236 = 990839406
                                                                                                                                       ^ var189;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 var189 = 148583813 ^ var189;
                                                                                                                                 var128 = this.m2709(var170);
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -31222720) {
                                                                                                                                    break label1763;
                                                                                                                                 }

                                                                                                                                 var189 = m2731(
                                                                                                                                    var189, 1065814213
                                                                                                                                 );

                                                                                                                                 try {
                                                                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 243440822) {
                                                                                                                                       throw null;
                                                                                                                                    }

                                                                                                                                    throw new IllegalAccessException();
                                                                                                                                 } catch (IllegalAccessException var179) {
                                                                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 35377769:
                                                                                                                                          var189 = 587946687
                                                                                                                                             ^ var189;
                                                                                                                                          break;
                                                                                                                                       case 485143417:
                                                                                                                                          var189 = m2731(
                                                                                                                                             var189, 550860445
                                                                                                                                          );
                                                                                                                                          break;
                                                                                                                                       default:
                                                                                                                                          throw new RuntimeException(
                                                                                                                                             "Error in hash"
                                                                                                                                          );
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != 440469392) {
                                                                                                                                    break label1781;
                                                                                                                                 }

                                                                                                                                 var189 = 702251562 ^ var189;
                                                                                                                              } else {
                                                                                                                                 label1623:
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 149330306:
                                                                                                                                          var189 ^= 690492465;
                                                                                                                                          break label1623;
                                                                                                                                       case 710786481:
                                                                                                                                       default:
                                                                                                                                          do {
                                                                                                                                             while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var189
                                                                                                                                                   )
                                                                                                                                                   != 271221699
                                                                                                                                             ) {
                                                                                                                                             }
                                                                                                                                          } while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var189
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                   756643924
                                                                                                                                                      ^ var189
                                                                                                                                                )
                                                                                                                                          );

                                                                                                                                          int var237 = 953050024
                                                                                                                                             ^ var189;
                                                                                                                                          throw new IOException(
                                                                                                                                             "double"
                                                                                                                                          );
                                                                                                                                       case 859366085:
                                                                                                                                          break;
                                                                                                                                       case 1680341169:
                                                                                                                                          break label1623;
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 C295 var126 = this.f2672;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1998033726) {
                                                                                                                                    break label1928;
                                                                                                                                 }

                                                                                                                                 var189 = 1889023666 ^ var189;
                                                                                                                                 if (var126.isEnabled()
                                                                                                                                    != (562379562 ^ var189)) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 204069201) {
                                                                                                                                       do {
                                                                                                                                          while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var189
                                                                                                                                                )
                                                                                                                                                != 204069201
                                                                                                                                          ) {
                                                                                                                                          }
                                                                                                                                       } while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             != (
                                                                                                                                                684267840
                                                                                                                                                   ^ var189
                                                                                                                                             )
                                                                                                                                       );

                                                                                                                                       int var238 = 526252043
                                                                                                                                          ^ var189;
                                                                                                                                       throw new IOException(
                                                                                                                                          "double"
                                                                                                                                       );
                                                                                                                                    }

                                                                                                                                    var189 = 721871347 ^ var189;
                                                                                                                                    var128 = this.m2708(var170);
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 1411307208) {
                                                                                                                                       break label1755;
                                                                                                                                    }

                                                                                                                                    var189 = 993813097 ^ var189;

                                                                                                                                    try {
                                                                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != 6505578) {
                                                                                                                                          throw null;
                                                                                                                                       }

                                                                                                                                       throw new IOException();
                                                                                                                                    } catch (IOException var180) {
                                                                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                          var189
                                                                                                                                       )) {
                                                                                                                                          case -1912748671:
                                                                                                                                             var189 = 1861103509
                                                                                                                                                ^ var189;
                                                                                                                                             break;
                                                                                                                                          case -1779092519:
                                                                                                                                             var189 = 1844392286
                                                                                                                                                ^ var189;
                                                                                                                                             break;
                                                                                                                                          default:
                                                                                                                                             throw new RuntimeException(
                                                                                                                                                "Error in hash"
                                                                                                                                             );
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != -91440854) {
                                                                                                                                       break label1758;
                                                                                                                                    }

                                                                                                                                    var189 = m2731(
                                                                                                                                       var189, 1975662077
                                                                                                                                    );
                                                                                                                                 } else {
                                                                                                                                    var189 = m2731(
                                                                                                                                       var189, 1133878579
                                                                                                                                    );
                                                                                                                                    var128 = null;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 277164235) {
                                                                                                                                       break label1754;
                                                                                                                                    }

                                                                                                                                    var189 = 1216545985
                                                                                                                                       ^ var189;
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              this.f2683 = var128;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 1419581121) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != 1419581121
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != (1646691590 ^ var189)
                                                                                                                                 );

                                                                                                                                 int var287 = 1394913164
                                                                                                                                    ^ var189;
                                                                                                                                 throw new IOException("double");
                                                                                                                              }

                                                                                                                              var189 = 1746511717 ^ var189;
                                                                                                                              if (this.f2683 == null) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != 340798954) {
                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             != 340798954
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             1112630643
                                                                                                                                                ^ var189
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var239 = 272811094
                                                                                                                                       ^ var189;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 var189 = 485877569 ^ var189;
                                                                                                                                 if (this.m2707()
                                                                                                                                    == (1585439484 ^ var189)) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != -201386014) {
                                                                                                                                       break label1753;
                                                                                                                                    }

                                                                                                                                    var189 ^= 573920233;
                                                                                                                                    C52 var130 = this.f2670;
                                                                                                                                    String var166 = nqzzgqdctk(
                                                                                                                                       m2729(), var189
                                                                                                                                    );
                                                                                                                                    boolean var131 = var130.is(
                                                                                                                                       var166
                                                                                                                                    );
                                                                                                                                    this.f2681 = var131;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != -497710933) {
                                                                                                                                       break label1757;
                                                                                                                                    }

                                                                                                                                    var189 ^= 660588022;
                                                                                                                                 } else {
                                                                                                                                    label1611:
                                                                                                                                    while (true) {
                                                                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var189
                                                                                                                                       )) {
                                                                                                                                          case 118987191:
                                                                                                                                             var189 ^= 90871327;
                                                                                                                                             break label1611;
                                                                                                                                          case 556689266:
                                                                                                                                          default:
                                                                                                                                             break label1774;
                                                                                                                                          case 927170265:
                                                                                                                                             break label1611;
                                                                                                                                          case 1385379730:
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              } else {
                                                                                                                                 var189 = 429879646 ^ var189;
                                                                                                                              }

                                                                                                                              Float var159;
                                                                                                                              if (this.f2683 != null) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -659839206) {
                                                                                                                                    break label1778;
                                                                                                                                 }

                                                                                                                                 var189 = 629051485 ^ var189;
                                                                                                                                 var159 = this.f2683;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -211868173) {
                                                                                                                                    break label1781;
                                                                                                                                 }

                                                                                                                                 label1592:
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 82933083:
                                                                                                                                          var189 ^= 482389149;
                                                                                                                                          break label1592;
                                                                                                                                       case 435336923:
                                                                                                                                          break;
                                                                                                                                       case 1079653030:
                                                                                                                                          break label1592;
                                                                                                                                       case 1591326608:
                                                                                                                                       default:
                                                                                                                                          break label1935;
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 try {
                                                                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 254523752) {
                                                                                                                                       throw null;
                                                                                                                                    }

                                                                                                                                    throw new IOException();
                                                                                                                                 } catch (IOException var177) {
                                                                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 85679921:
                                                                                                                                          var189 = m2731(
                                                                                                                                             var189, 1161473057
                                                                                                                                          );
                                                                                                                                          break;
                                                                                                                                       case 358236443:
                                                                                                                                          var189 = 120754148
                                                                                                                                             ^ var189;
                                                                                                                                          break;
                                                                                                                                       default:
                                                                                                                                          throw new IllegalAccessException(
                                                                                                                                             "Error in hash"
                                                                                                                                          );
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != 751713851) {
                                                                                                                                    break label1756;
                                                                                                                                 }

                                                                                                                                 var189 = 877282356 ^ var189;
                                                                                                                              } else {
                                                                                                                                 var189 ^= 1708222293;
                                                                                                                                 if (this.m2707()
                                                                                                                                    != (1053037494 ^ var189)) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != -165634639) {
                                                                                                                                       do {
                                                                                                                                          while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var189
                                                                                                                                                )
                                                                                                                                                != -165634639
                                                                                                                                          ) {
                                                                                                                                          }
                                                                                                                                       } while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             != (
                                                                                                                                                2012671845
                                                                                                                                                   ^ var189
                                                                                                                                             )
                                                                                                                                       );

                                                                                                                                       int var245 = 665168206
                                                                                                                                          ^ var189;
                                                                                                                                       throw new RuntimeException(
                                                                                                                                          "double"
                                                                                                                                       );
                                                                                                                                    }

                                                                                                                                    var189 = 131969468 ^ var189;
                                                                                                                                    var159 = null;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != -926085039) {
                                                                                                                                       break label1780;
                                                                                                                                    }

                                                                                                                                    var189 = 1809230762
                                                                                                                                       ^ var189;

                                                                                                                                    try {
                                                                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != 7434345) {
                                                                                                                                          throw null;
                                                                                                                                       }

                                                                                                                                       throw new IOException();
                                                                                                                                    } catch (IOException var178) {
                                                                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                          var189
                                                                                                                                       )) {
                                                                                                                                          case -1770500862:
                                                                                                                                             var189 = m2731(
                                                                                                                                                var189,
                                                                                                                                                1614825327
                                                                                                                                             );
                                                                                                                                             break;
                                                                                                                                          case 613078979:
                                                                                                                                             var189 = 1444811831
                                                                                                                                                ^ var189;
                                                                                                                                             break;
                                                                                                                                          default:
                                                                                                                                             throw new IOException(
                                                                                                                                                "Error in hash"
                                                                                                                                             );
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != -1803913607) {
                                                                                                                                       break label1785;
                                                                                                                                    }

                                                                                                                                    var189 = m2731(
                                                                                                                                       var189, 1667026236
                                                                                                                                    );
                                                                                                                                 } else {
                                                                                                                                    label1600:
                                                                                                                                    while (true) {
                                                                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var189
                                                                                                                                       )) {
                                                                                                                                          case 161208564:
                                                                                                                                             var189 ^= 199607983;
                                                                                                                                             break label1600;
                                                                                                                                          case 525168501:
                                                                                                                                          default:
                                                                                                                                             break label1936;
                                                                                                                                          case 1259062021:
                                                                                                                                             break;
                                                                                                                                          case 1682621632:
                                                                                                                                             break label1600;
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    var159 = this.m2716();
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != -1458657079) {
                                                                                                                                       break label1772;
                                                                                                                                    }

                                                                                                                                    var189 = 1693603562
                                                                                                                                       ^ var189;
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              this.f2684 = var159;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != -1902370918) {
                                                                                                                                 break label1766;
                                                                                                                              }

                                                                                                                              var189 = 1612248411 ^ var189;
                                                                                                                              EntityPlayer var158;
                                                                                                                              if (this.f2684 != null) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1906592447) {
                                                                                                                                    break label1752;
                                                                                                                                 }

                                                                                                                                 var189 = 70503433 ^ var189;
                                                                                                                                 var158 = var170;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1345989367) {
                                                                                                                                    break label1928;
                                                                                                                                 }

                                                                                                                                 label1580:
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 143776879:
                                                                                                                                          var189 ^= 1476258521;
                                                                                                                                       case 967589822:
                                                                                                                                          break label1580;
                                                                                                                                       case 1285383461:
                                                                                                                                          break;
                                                                                                                                       case 1651235898:
                                                                                                                                       default:
                                                                                                                                          do {
                                                                                                                                             while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var189
                                                                                                                                                   )
                                                                                                                                                   != 485143417
                                                                                                                                             ) {
                                                                                                                                             }
                                                                                                                                          } while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var189
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                   501796787
                                                                                                                                                      ^ var189
                                                                                                                                                )
                                                                                                                                          );

                                                                                                                                          int var246 = 563779656
                                                                                                                                             ^ var189;
                                                                                                                                          throw new IOException(
                                                                                                                                             "double"
                                                                                                                                          );
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 try {
                                                                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 233449965) {
                                                                                                                                       throw null;
                                                                                                                                    }

                                                                                                                                    throw new IllegalAccessException();
                                                                                                                                 } catch (IllegalAccessException var176) {
                                                                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 271221699:
                                                                                                                                          var189 = 2117791023
                                                                                                                                             ^ var189;
                                                                                                                                          break;
                                                                                                                                       case 868579643:
                                                                                                                                          var189 = 2051478128
                                                                                                                                             ^ var189;
                                                                                                                                          break;
                                                                                                                                       default:
                                                                                                                                          throw new IllegalAccessException(
                                                                                                                                             "Error in hash"
                                                                                                                                          );
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -503453000) {
                                                                                                                                    break label1760;
                                                                                                                                 }

                                                                                                                                 var189 = m2731(
                                                                                                                                    var189, 979238548
                                                                                                                                 );
                                                                                                                              } else {
                                                                                                                                 var189 = 1153884923 ^ var189;
                                                                                                                                 var158 = null;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1469275493) {
                                                                                                                                    break label1759;
                                                                                                                                 }

                                                                                                                                 var189 = 1399838608 ^ var189;
                                                                                                                              }

                                                                                                                              this.f2685 = var158;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 856825369) {
                                                                                                                                 break label1766;
                                                                                                                              }

                                                                                                                              var189 = 744734309 ^ var189;
                                                                                                                              if (this.f2684 == null) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    == 1343221040) {
                                                                                                                                    var189 = 197208235 ^ var189;
                                                                                                                                    this.m2717();
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       == 235317352) {
                                                                                                                                       int var285 = 1412454756
                                                                                                                                          ^ var189;
                                                                                                                                       return;
                                                                                                                                    }

                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             != 235317352
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             1097422948
                                                                                                                                                ^ var189
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var284 = 685621230
                                                                                                                                       ^ var189;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }
                                                                                                                                 break label1760;
                                                                                                                              }

                                                                                                                              var189 = m2731(var189, 746232039);
                                                                                                                              this.f2679 = (boolean)var56;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 870001161) {
                                                                                                                                 break label1753;
                                                                                                                              }

                                                                                                                              var189 = 1425720984 ^ var189;
                                                                                                                              byte var157;
                                                                                                                              if (this.f2677
                                                                                                                                 == (1921098713 ^ var189)) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1811079477) {
                                                                                                                                    break label1766;
                                                                                                                                 }

                                                                                                                                 var189 = 1335603811 ^ var189;
                                                                                                                                 var157 = (byte)(
                                                                                                                                    1025118651 ^ var189
                                                                                                                                 );
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -388985391) {
                                                                                                                                    break label1753;
                                                                                                                                 }

                                                                                                                                 var189 = 1059208448 ^ var189;

                                                                                                                                 try {
                                                                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 34909142) {
                                                                                                                                       throw null;
                                                                                                                                    }

                                                                                                                                    throw new IOException();
                                                                                                                                 } catch (IOException var175) {
                                                                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case -616767501:
                                                                                                                                          var189 = 136333708
                                                                                                                                             ^ var189;
                                                                                                                                          break;
                                                                                                                                       case 297887184:
                                                                                                                                          var189 = 1904213704
                                                                                                                                             ^ var189;
                                                                                                                                          break;
                                                                                                                                       default:
                                                                                                                                          throw new IOException(
                                                                                                                                             "Error in hash"
                                                                                                                                          );
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1707175021) {
                                                                                                                                    break label1768;
                                                                                                                                 }

                                                                                                                                 label1569:
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 257643771:
                                                                                                                                          var189 ^= 371569881;
                                                                                                                                          break label1569;
                                                                                                                                       case 893388279:
                                                                                                                                       default:
                                                                                                                                          break label1772;
                                                                                                                                       case 1568082543:
                                                                                                                                          break;
                                                                                                                                       case 1897237805:
                                                                                                                                          break label1569;
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              } else {
                                                                                                                                 label1562:
                                                                                                                                 while (true) {
                                                                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var189
                                                                                                                                    )) {
                                                                                                                                       case 232480757:
                                                                                                                                          var189 ^= 261302903;
                                                                                                                                       case 276956658:
                                                                                                                                          break label1562;
                                                                                                                                       case 803794130:
                                                                                                                                          break;
                                                                                                                                       case 1094651036:
                                                                                                                                       default:
                                                                                                                                          break label1763;
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 var157 = (byte)(
                                                                                                                                    2098366894 ^ var189
                                                                                                                                 );
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -392934029) {
                                                                                                                                    break label1926;
                                                                                                                                 }

                                                                                                                                 var189 = 410054405 ^ var189;
                                                                                                                              }

                                                                                                                              this.f2677 = (boolean)var157;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 722679131) {
                                                                                                                                 while (true) {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != 722679131
                                                                                                                                    ) {
                                                                                                                                    }

                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       == (1866166015 ^ var189)
                                                                                                                                       )
                                                                                                                                     {
                                                                                                                                       int var279 = 41856374
                                                                                                                                          ^ var189;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             == -2041600359
                                                                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             == (
                                                                                                                                                928832393
                                                                                                                                                   ^ var189
                                                                                                                                             )) {
                                                                                                                                          var279 = 1550050233
                                                                                                                                             ^ var189;
                                                                                                                                          throw new IOException(
                                                                                                                                             "double"
                                                                                                                                          );
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              var189 = 1918840051 ^ var189;
                                                                                                                              if (this.f2677
                                                                                                                                 != (389892696 ^ var189)) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != -1175825728) {
                                                                                                                                    break label1780;
                                                                                                                                 }

                                                                                                                                 var189 = 774383059 ^ var189;
                                                                                                                                 if (this.m2722(var170, var4)
                                                                                                                                    == (957706123 ^ var189)) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != -928285607) {
                                                                                                                                       do {
                                                                                                                                          while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var189
                                                                                                                                                )
                                                                                                                                                != -928285607
                                                                                                                                          ) {
                                                                                                                                          }
                                                                                                                                       } while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             != (
                                                                                                                                                1922604860
                                                                                                                                                   ^ var189
                                                                                                                                             )
                                                                                                                                       );

                                                                                                                                       int var258 = 1333576962
                                                                                                                                          ^ var189;
                                                                                                                                       throw new IOException(
                                                                                                                                          "double"
                                                                                                                                       );
                                                                                                                                    }

                                                                                                                                    var189 = 1331270814
                                                                                                                                       ^ var189;
                                                                                                                                    this.m2720();
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != -1301817173) {
                                                                                                                                       break label1767;
                                                                                                                                    }

                                                                                                                                    var189 = 452450967 ^ var189;
                                                                                                                                    byte var151 = (byte)(
                                                                                                                                       1824203138 ^ var189
                                                                                                                                    );
                                                                                                                                    this.f2677 = (boolean)var151;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 1708723219) {
                                                                                                                                       break label1751;
                                                                                                                                    }

                                                                                                                                    var189 = 856091634 ^ var189;
                                                                                                                                    byte var152 = (byte)(
                                                                                                                                       1606273648 ^ var189
                                                                                                                                    );
                                                                                                                                    this.f2680 = (boolean)var152;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       == -34712702) {
                                                                                                                                       var189 = 576806466
                                                                                                                                          ^ var189;
                                                                                                                                       byte var153 = (byte)(
                                                                                                                                          2111607858 ^ var189
                                                                                                                                       );
                                                                                                                                       this.f2682 = (boolean)var153;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != -287006317) {
                                                                                                                                          break label1761;
                                                                                                                                       }

                                                                                                                                       var189 = 746244376
                                                                                                                                          ^ var189;
                                                                                                                                       this.f2683 = null;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != -1926043310) {
                                                                                                                                          break label1759;
                                                                                                                                       }

                                                                                                                                       var189 = 598689673
                                                                                                                                          ^ var189;
                                                                                                                                       this.f2684 = null;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          == -1874275045) {
                                                                                                                                          var189 = 1151428200
                                                                                                                                             ^ var189;
                                                                                                                                          this.f2685 = null;
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             == -1253841319) {
                                                                                                                                             int var250 = 338326397
                                                                                                                                                ^ var189;
                                                                                                                                             return;
                                                                                                                                          }

                                                                                                                                          while (true) {
                                                                                                                                             while (
                                                                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var189
                                                                                                                                                   )
                                                                                                                                                   != -234824742
                                                                                                                                             ) {
                                                                                                                                             }

                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var189
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                   725773154
                                                                                                                                                      ^ var189
                                                                                                                                                )) {
                                                                                                                                                int var248 = 1396779154
                                                                                                                                                   ^ var189;
                                                                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var189
                                                                                                                                                      )
                                                                                                                                                      == -1253841319
                                                                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                         var189
                                                                                                                                                      )
                                                                                                                                                      == (
                                                                                                                                                         1130620430
                                                                                                                                                            ^ var189
                                                                                                                                                      )) {
                                                                                                                                                   var248 = 1598887774
                                                                                                                                                      ^ var189;
                                                                                                                                                   throw new IllegalAccessException(
                                                                                                                                                      "double"
                                                                                                                                                   );
                                                                                                                                                }
                                                                                                                                             }
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                       break label1756;
                                                                                                                                    }
                                                                                                                                    break label1631;
                                                                                                                                 }

                                                                                                                                 var189 = 456976982 ^ var189;
                                                                                                                              } else {
                                                                                                                                 var189 = 890556293 ^ var189;
                                                                                                                              }

                                                                                                                              if (this.f2677
                                                                                                                                 == (573146589 ^ var189)) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != 290205417) {
                                                                                                                                    break label1757;
                                                                                                                                 }

                                                                                                                                 var189 = 1238018996 ^ var189;
                                                                                                                                 if (this.f2682
                                                                                                                                    != (1810050665 ^ var189)) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 1595503435) {
                                                                                                                                       while (true) {
                                                                                                                                          while (
                                                                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var189
                                                                                                                                                )
                                                                                                                                                != -1560418255
                                                                                                                                          ) {
                                                                                                                                          }

                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             == (
                                                                                                                                                1571309307
                                                                                                                                                   ^ var189
                                                                                                                                             )) {
                                                                                                                                             int var269 = 1329541715
                                                                                                                                                ^ var189;
                                                                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var189
                                                                                                                                                   )
                                                                                                                                                   == 1595503435
                                                                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                      var189
                                                                                                                                                   )
                                                                                                                                                   == (
                                                                                                                                                      1183009698
                                                                                                                                                         ^ var189
                                                                                                                                                   )) {
                                                                                                                                                var269 = 180356898
                                                                                                                                                   ^ var189;
                                                                                                                                                throw new IOException(
                                                                                                                                                   "double"
                                                                                                                                                );
                                                                                                                                             }
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                    }

                                                                                                                                    var189 = 1179155134
                                                                                                                                       ^ var189;
                                                                                                                                    int var9 = mc.gameSettings
                                                                                                                                       .keyBindAttack
                                                                                                                                       .getKeyCode();
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != 1834657465) {
                                                                                                                                       break label1924;
                                                                                                                                    }

                                                                                                                                    var189 ^= 2057144356;
                                                                                                                                    if (var9
                                                                                                                                       != (1463213299 ^ var189)
                                                                                                                                       )
                                                                                                                                     {
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != -1179195494) {
                                                                                                                                          break label1936;
                                                                                                                                       }

                                                                                                                                       var189 = 1645260273
                                                                                                                                          ^ var189;
                                                                                                                                       KeyBinding.onTick(var9);
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != -1456240623) {
                                                                                                                                          break label1923;
                                                                                                                                       }

                                                                                                                                       var189 = 321320625
                                                                                                                                          ^ var189;
                                                                                                                                    } else {
                                                                                                                                       label1391:
                                                                                                                                       while (true) {
                                                                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                             var189
                                                                                                                                          )) {
                                                                                                                                             case 150608672:
                                                                                                                                                var189 ^= 1899387712;
                                                                                                                                                break label1391;
                                                                                                                                             case 831857466:
                                                                                                                                             default:
                                                                                                                                                break label1778;
                                                                                                                                             case 991841887:
                                                                                                                                                break label1391;
                                                                                                                                             case 1104998505:
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 } else {
                                                                                                                                    var189 = 1306765786
                                                                                                                                       ^ var189;
                                                                                                                                 }
                                                                                                                              } else {
                                                                                                                                 var189 = m2731(
                                                                                                                                    var189, 69796462
                                                                                                                                 );
                                                                                                                              }

                                                                                                                              boolean var145 = this.f2677;
                                                                                                                              this.f2682 = var145;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 805584281) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          != 805584281
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       != (1120023551 ^ var189)
                                                                                                                                 );

                                                                                                                                 int var278 = 636338039
                                                                                                                                    ^ var189;
                                                                                                                                 throw new IOException("double");
                                                                                                                              }

                                                                                                                              var189 ^= 556545802;
                                                                                                                              if (this.f2677
                                                                                                                                 == (120369337 ^ var189)) {
                                                                                                                                 int var277 = 6517250 ^ var189;
                                                                                                                                 return;
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 != 962954696) {
                                                                                                                                 break label1774;
                                                                                                                              }

                                                                                                                              var189 ^= 1846931794;
                                                                                                                              if (this.f2684 != null) {
                                                                                                                                 var189 = m2731(
                                                                                                                                    var189, 1818354569
                                                                                                                                 );
                                                                                                                                 float var95 = this.f2684;
                                                                                                                                 float var147 = var1.getPitch();
                                                                                                                                 C36.Request var96 = C36.request(
                                                                                                                                    var95, var147
                                                                                                                                 );
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    != 717558544) {
                                                                                                                                    while (true) {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var189
                                                                                                                                             )
                                                                                                                                             != 717558544
                                                                                                                                       ) {
                                                                                                                                       }

                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var189
                                                                                                                                          )
                                                                                                                                          == (
                                                                                                                                             1925313734
                                                                                                                                                ^ var189
                                                                                                                                          )) {
                                                                                                                                          int var274 = 1916052903
                                                                                                                                             ^ var189;
                                                                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var189
                                                                                                                                                )
                                                                                                                                                == 966235536
                                                                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                   var189
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                   2079719078
                                                                                                                                                      ^ var189
                                                                                                                                                )) {
                                                                                                                                             var274 = 973588992
                                                                                                                                                ^ var189;
                                                                                                                                             throw new IOException(
                                                                                                                                                "double"
                                                                                                                                             );
                                                                                                                                          }
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 var189 = 1678385924 ^ var189;
                                                                                                                                 C36.Request var97 = var96.owner(
                                                                                                                                    this
                                                                                                                                 );
                                                                                                                                 byte var149 = (byte)(
                                                                                                                                    1632797028 ^ var189
                                                                                                                                 );
                                                                                                                                 C36.Request var98 = var97.priority(
                                                                                                                                    var149
                                                                                                                                 );
                                                                                                                                 C36.Request var99 = var98.speed(
                                                                                                                                    180.0F
                                                                                                                                 );
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    == 177474355) {
                                                                                                                                    var189 = 1243921109
                                                                                                                                       ^ var189;
                                                                                                                                    C36.submit(var99);
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       == 1538383257) {
                                                                                                                                       int var273 = 823253333
                                                                                                                                          ^ var189;
                                                                                                                                       return;
                                                                                                                                    }
                                                                                                                                    break label1776;
                                                                                                                                 }
                                                                                                                                 break label1925;
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 == 1237978971) {
                                                                                                                                 int var271 = 1853260624
                                                                                                                                    ^ var189;
                                                                                                                                 return;
                                                                                                                              }
                                                                                                                              break label1928;
                                                                                                                           case 1142000725:
                                                                                                                              break;
                                                                                                                           case 1952415678:
                                                                                                                           default:
                                                                                                                              break label1768;
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               while (true) {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                        != -2009618230
                                                                                                                  ) {
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     == (2022093449 ^ var189)) {
                                                                                                                     int var300 = 320479122 ^ var189;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           == 1820425257
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           == (850605296 ^ var189)) {
                                                                                                                        var300 = 290967166 ^ var189;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              == -2125277109
                                                                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var189
                                                                                                                              )
                                                                                                                              == (1751353585 ^ var189)) {
                                                                                                                           var300 = 179366160 ^ var189;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 == 815499178
                                                                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var189
                                                                                                                                 )
                                                                                                                                 == (156448927 ^ var189)) {
                                                                                                                              var300 = 1032152845 ^ var189;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    == -34712702
                                                                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var189
                                                                                                                                    )
                                                                                                                                    == (106955397 ^ var189)) {
                                                                                                                                 var300 = 265261979 ^ var189;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       == 2110968523
                                                                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var189
                                                                                                                                       )
                                                                                                                                       == (1743525777 ^ var189)
                                                                                                                                    )
                                                                                                                                  {
                                                                                                                                    var300 = 850188439 ^ var189;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            }

                                                                                                            while (true) {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     != 1708723219
                                                                                                               ) {
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                  == (1371059606 ^ var189)) {
                                                                                                                  int var365 = 1874167386 ^ var189;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                        == 1723181235
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        == (893097263 ^ var189)) {
                                                                                                                     var365 = 1503012152 ^ var189;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           == 580805593
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           == (13054247 ^ var189)) {
                                                                                                                        var365 = 1884138658 ^ var189;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                           "double"
                                                                                                                        );
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }

                                                                                                         while (true) {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                  != 1205887824
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                               == (740735856 ^ var189)) {
                                                                                                               int var356 = 360737435 ^ var189;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     == -1906592447
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     == (1341888338 ^ var189)) {
                                                                                                                  var356 = 775999367 ^ var189;
                                                                                                                  throw new IOException("double");
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }

                                                                                                      while (true) {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                               != -201386014
                                                                                                         ) {
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                            == (458950482 ^ var189)) {
                                                                                                            int var347 = 1360719726 ^ var189;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                  == -388985391
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                  == (1465623831 ^ var189)) {
                                                                                                               var347 = 1439326044 ^ var189;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     == 870001161
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     == (1637799198 ^ var189)) {
                                                                                                                  var347 = 1491851150 ^ var189;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                        == -571015024
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        == (1151343017 ^ var189)) {
                                                                                                                     var347 = 483657539 ^ var189;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           == 1622874587
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var189
                                                                                                                           )
                                                                                                                           == (532169629 ^ var189)) {
                                                                                                                        var347 = 711719440 ^ var189;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                           "double"
                                                                                                                        );
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                            != -1083537157
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                         == (1440099852 ^ var189)) {
                                                                                                         int var288 = 1907819592 ^ var189;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                               == 277164235
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                               == (144520265 ^ var189)) {
                                                                                                            var288 = 2012183931 ^ var189;
                                                                                                            throw new IOException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                while (true) {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 613078979
                                                                                                   ) {
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                      == (200046974 ^ var189)) {
                                                                                                      int var341 = 153543387 ^ var189;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                            == 1411307208
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                            == (1003502733 ^ var189)) {
                                                                                                         var341 = 606819596 ^ var189;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                               == 1728367665
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                               == (138873771 ^ var189)) {
                                                                                                            var341 = 456826151 ^ var189;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                  == 1634354937
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                  == (896857986 ^ var189)) {
                                                                                                               var341 = 1900391913 ^ var189;
                                                                                                               throw new IOException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             while (true) {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 751713851) {
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                   == (469311295 ^ var189)) {
                                                                                                   int var334 = 702988037 ^ var189;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1874275045
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                         == (1877336300 ^ var189)) {
                                                                                                      var334 = 2002067095 ^ var189;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                            == 890567849
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                            == (1556452936 ^ var189)) {
                                                                                                         var334 = 2009754064 ^ var189;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                               == -1599726727
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                               == (905671006 ^ var189)) {
                                                                                                            var334 = 1469267918 ^ var189;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                  == -2086146872
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                  == (1357344824 ^ var189)) {
                                                                                                               var334 = 2141884178 ^ var189;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     == 420776536
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                     == (2079405431 ^ var189)) {
                                                                                                                  var334 = 238138424 ^ var189;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                                        == 85679921
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var189
                                                                                                                        )
                                                                                                                        == (1539241870 ^ var189)) {
                                                                                                                     var334 = 2011176709 ^ var189;
                                                                                                                     throw new IOException();
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          while (true) {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 290205417) {
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                == (1412731697 ^ var189)) {
                                                                                                int var310 = 1165378200 ^ var189;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -613478048
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                      == (420408920 ^ var189)) {
                                                                                                   var310 = 2115141566 ^ var189;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -497710933
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                         == (142848922 ^ var189)) {
                                                                                                      var310 = 151513183 ^ var189;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                            == -265871247
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                            == (1817455953 ^ var189)) {
                                                                                                         var310 = 1712089761 ^ var189;
                                                                                                         throw new IllegalAccessException("double");
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       while (true) {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 2021342907) {
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (673225423 ^ var189)
                                                                                             )
                                                                                           {
                                                                                             int var363 = 1330600429 ^ var189;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -91440854
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                   == (1730564340 ^ var189)) {
                                                                                                var363 = 583384873 ^ var189;
                                                                                                throw new IllegalAccessException("double");
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1926043310) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1610701310 ^ var189)) {
                                                                                          int var329 = 1816679145 ^ var189;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1496120095
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                == (1936628160 ^ var189)) {
                                                                                             var329 = 472775018 ^ var189;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 981341656
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                   == (1591215578 ^ var189)) {
                                                                                                var329 = 866435381 ^ var189;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1469275493
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                      == (455175830 ^ var189)) {
                                                                                                   var329 = 8648302 ^ var189;
                                                                                                   throw new IOException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 257412403) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1060246933 ^ var189)) {
                                                                                       int var281 = 2059211779 ^ var189;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -503453000
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1138008244 ^ var189)
                                                                                          )
                                                                                        {
                                                                                          var281 = 1772613797 ^ var189;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1343221040
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                == (754990320 ^ var189)) {
                                                                                             var281 = 1367031655 ^ var189;
                                                                                             throw new RuntimeException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 846655984) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (752046100 ^ var189)) {
                                                                                    int var251 = 1978604172 ^ var189;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1350278326
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (585043138 ^ var189)) {
                                                                                       var251 = 841881651 ^ var189;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -710008936
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (251573489 ^ var189)) {
                                                                                          var251 = 2145939138 ^ var189;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -287006317
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                == (460062980 ^ var189)) {
                                                                                             var251 = 1154896986 ^ var189;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -373662943) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1450295176 ^ var189)) {
                                                                                 int var323 = 1888354107 ^ var189;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1410882977
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1655334614 ^ var189)) {
                                                                                    var323 = 960679246 ^ var189;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1895711799) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1780245033 ^ var189)) {
                                                                              int var316 = 613478839 ^ var189;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -2098055271
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1119428456 ^ var189)) {
                                                                                 var316 = 182740647 ^ var189;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -31222720
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (924227439 ^ var189)) {
                                                                                    var316 = 1687727731 ^ var189;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1351327569) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1828631348 ^ var189)) {
                                                                           int var314 = 627540331 ^ var189;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1122264090
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1453230224 ^ var189)) {
                                                                              var314 = 149906781 ^ var189;
                                                                              throw new RuntimeException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 71057721) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (2025819710 ^ var189)) {
                                                                        int var234 = 1059169726 ^ var189;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1927248086
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (838267552 ^ var189)) {
                                                                           var234 = 874397933 ^ var189;
                                                                           throw new RuntimeException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 856825369) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (503637342 ^ var189)) {
                                                                     int var306 = 1818916204 ^ var189;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1717660951
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (540419564 ^ var189)) {
                                                                        var306 = 1897403912 ^ var189;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1902370918
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1088553426 ^ var189)) {
                                                                           var306 = 490308854 ^ var189;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1811079477
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1479700526 ^ var189)) {
                                                                              var306 = 581038297 ^ var189;
                                                                              throw new IllegalAccessException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 35377769) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1815697991 ^ var189)) {
                                                                  int var255 = 1221776486 ^ var189;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1301817173
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1365469093 ^ var189)) {
                                                                     var255 = 636012139 ^ var189;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1657387904
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (995852681 ^ var189)) {
                                                                        var255 = 1009324771 ^ var189;
                                                                        throw new IllegalAccessException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1707175021) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1800991285 ^ var189));

                                                         int var247 = 1104662124 ^ var189;
                                                         throw new RuntimeException("double");
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1345989367) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1935486708 ^ var189)) {
                                                            int var290 = 91961722 ^ var189;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1237978971
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1604906349 ^ var189)) {
                                                               var290 = 1354501932 ^ var189;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1998033726
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (941003921 ^ var189)) {
                                                                  var290 = 1056461860 ^ var189;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1620934935) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1634799075 ^ var189)) {
                                                         int var262 = 708988128 ^ var189;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 263036963
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1167708598 ^ var189)) {
                                                            var262 = 393486046 ^ var189;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1179195494
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1077489960 ^ var189)) {
                                                               var262 = 419490525 ^ var189;
                                                               throw new IllegalAccessException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1458657079) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1541622169 ^ var189));

                                                int var286 = 1578753718 ^ var189;
                                                throw new RuntimeException("double");
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -392934029) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (553785544 ^ var189)) {
                                                   int var358 = 1973840426 ^ var189;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -530368079
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1277336429 ^ var189)) {
                                                      var358 = 374698062 ^ var189;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 962954696) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1520579752 ^ var189));

                                          int var276 = 1174907360 ^ var189;
                                          throw new RuntimeException("double");
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1216443151) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (264597306 ^ var189)) {
                                             int var298 = 2072187556 ^ var189;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 177474355
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (749222787 ^ var189)) {
                                                var298 = 286143763 ^ var189;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1538383257) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (544547706 ^ var189));

                                    int var272 = 1740380807 ^ var189;
                                    throw new IllegalAccessException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -209516334) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (986564555 ^ var189)) {
                                       int var266 = 100709004 ^ var189;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1834657465
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (235719086 ^ var189)) {
                                          var266 = 558799414 ^ var189;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1045902005
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1209209748 ^ var189)) {
                                             var266 = 1374164476 ^ var189;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -659839206) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (498792967 ^ var189));

                              int var265 = 1658420675 ^ var189;
                              throw new IllegalAccessException("double");
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1038032497) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1374403491 ^ var189)) {
                                 int var325 = 950886138 ^ var189;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1273136273
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (507496704 ^ var189)) {
                                    var325 = 1388519188 ^ var189;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1456240623
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1767567881 ^ var189)) {
                                       var325 = 909671543 ^ var189;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -926085039) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1380655703 ^ var189)) {
                              int var259 = 1466963609 ^ var189;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1175825728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (808655192 ^ var189)
                                 )
                               {
                                 var259 = 1131788679 ^ var189;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1912748671
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1090808862 ^ var189)) {
                                    var259 = 1450318562 ^ var189;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 440469392) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (475253750 ^ var189)) {
                           int var240 = 1328193334 ^ var189;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -211868173 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (821842379 ^ var189)) {
                              var240 = 727123051 ^ var189;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -442729063 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (2121494786 ^ var189)
                                 )
                               {
                                 var240 = 1010205730 ^ var189;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1954478856
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (76261761 ^ var189)) {
                                    var240 = 804576777 ^ var189;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1784802070) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (2040491348 ^ var189)) {
                        int var319 = 1515863787 ^ var189;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 778788282 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1467998572 ^ var189)) {
                           var319 = 852635861 ^ var189;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1087892842) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (229180046 ^ var189)) {
                     int var293 = 663584255 ^ var189;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1133692650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1136778652 ^ var189)) {
                        var293 = 14679435 ^ var189;
                        throw new IOException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1803913607) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1485997637 ^ var189));

            int var244 = 630100641 ^ var189;
            throw new RuntimeException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1655062646) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1272977143 ^ var189));

         int var345 = 1177272114 ^ var189;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 66522849) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (611346043 ^ var189)) {
            int var361 = 421347725 ^ var189;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -366338813 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1210249672 ^ var189)) {
               var361 = 1556601954 ^ var189;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private boolean m2723() {
      int var13 = 200682697;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1605461576) {
         var13 = 1495085992;
         C342 var4 = C359.INSTANCE.getModuleCollection();
         C86 var3 = var4.getModule(C86.class);
         label93:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -924213950) {
            var13 = 2117499070;
            if (var3 != null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -239876621) {
                  break label93;
               }

               var13 = 334157256;
               if (var3.isEnabled()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1621709248) {
                     break label93;
                  }

                  var13 = 244542682;
                  byte var10 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1956341456) {
                     break label93;
                  }

                  var13 = 617039236;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 121778792) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var14) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                        case -2141097952:
                           var13 = m2731(var13, 1438694222);
                           break;
                        case 641346593:
                           var13 = 1171035466;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 778349138) {
                     break label93;
                  }

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                        case 121382131:
                           int var10000 = 1171253032 ^ var13;
                           return (boolean)var10;
                        case 1155339237:
                           break;
                        case 1949857744:
                           return (boolean)var10;
                        case 2103815166:
                        default:
                           break label93;
                     }
                  }
               }

               label110:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                     case 110554585:
                        var13 = 1521796390;
                        break label110;
                     case 911797859:
                     default:
                        break label93;
                     case 1156462751:
                        break label110;
                     case 1751142836:
                  }
               }
            } else {
               var13 = m2731(var13, 612547992);
            }

            byte var27 = (byte)(1521796390 ^ var13);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -710530766) {
               int var26 = 1521989444 ^ var13;
               return (boolean)var27;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 641346593) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1465872597 ^ var13)) {
            int var16 = 529775253 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1621709248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1971702454 ^ var13)) {
               var16 = 71839530 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1605461576 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (609930214 ^ var13)) {
                  var16 = 586862026 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 778349138 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (640570706 ^ var13)) {
                     var16 = 955557647 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -239876621 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (2119022975 ^ var13)) {
                        var16 = 632971670 ^ var13;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1807120 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1182114350 ^ var13)) {
                           var16 = 1443729714 ^ var13;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1956341456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1236791716 ^ var13)) {
                              var16 = 840584794 ^ var13;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -2141097952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1384020123 ^ var13)) {
                                 var16 = 590108736 ^ var13;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -924213950 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1092209968 ^ var13)
                                    )
                                  {
                                    var16 = 896829248 ^ var13;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -710530766
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1373437711 ^ var13)) {
                                       var16 = 895012921 ^ var13;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m2724(ItemStack var1) {
      int var51;
      label295: {
         label294: {
            label293: {
               label292: {
                  var51 = 122977786;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 983822288) {
                     var51 = 1280293693;
                     if (var1 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1652414954) {
                           return false;
                        }
                        break label292;
                     }

                     var51 = 1246291932;
                     String var4 = this.f2676.getString();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1380400866) {
                        var51 = 1376656362;
                        if (var4 == null) {
                           var51 = 990289820;
                           return (boolean)((byte)(990289820 ^ var51));
                        }

                        label307: {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1871650990) {
                              var51 = 542514803;
                              if (var4.trim().isEmpty()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 45151129) {
                                    var51 = 990289820;
                                    return (boolean)((byte)(990289820 ^ var51));
                                 }
                                 break label307;
                              }

                              label283:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                    case 43115017:
                                       break label283;
                                    case 245824168:
                                       var51 = 1390159545;
                                       break label283;
                                    case 836620034:
                                    default:
                                       break label307;
                                    case 1265567043:
                                 }
                              }

                              String var5 = var1.getUnlocalizedName();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1763625526) {
                                 break label307;
                              }

                              var51 = 2039419074 ^ var51;
                              String var3 = nqzzgqdctk(m2730(), var51);
                              String[] var6 = var4.split(var3);
                              int var7 = var6.length;
                              int var8 = (byte)(726873723 ^ var51);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1520022489) {
                                 var51 ^= 995795592;

                                 while (true) {
                                    if (var8 >= var7) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                             case 252870815:
                                                var51 ^= 41347260;
                                                return (boolean)((byte)(310344783 ^ var51));
                                             case 261060899:
                                                return (boolean)((byte)(310344783 ^ var51));
                                             case 338353452:
                                             default:
                                                break label292;
                                             case 390988478:
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2142460008) {
                                       break;
                                    }

                                    var51 = 849757042 ^ var51;
                                    String var9 = var6[var8];
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 360627209) {
                                       break label293;
                                    }

                                    var51 = 1163405768 ^ var51;
                                    String var10 = var9.trim().toLowerCase();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1069544011) {
                                       break label292;
                                    }

                                    var51 ^= 1472852400;
                                    if (var10.isEmpty() != (809373689 ^ var51)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2114945079) {
                                          break;
                                       }

                                       var51 = 2057585318 ^ var51;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1423076090) {
                                          break label294;
                                       }

                                       var51 = m2731(var51, 1661363872);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 10402978) {
                                             throw null;
                                          }

                                          throw new IllegalAccessException();
                                       } catch (IllegalAccessException var47) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                                             case -1904032431:
                                                var51 = 782553640 ^ var51;
                                                break;
                                             case 1289838585:
                                                var51 = 921215357 ^ var51;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -73116656) {
                                             break label294;
                                          }

                                          label263:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                                case 217174831:
                                                   var51 ^= 68312141;
                                                   break label263;
                                                case 945515066:
                                                default:
                                                   break label295;
                                                case 2030283776:
                                                   break;
                                                case 2046635425:
                                                   break label263;
                                             }
                                          }
                                       }
                                    } else {
                                       var51 = m2731(var51, 728935707);
                                       String var36 = var5.toLowerCase();
                                       if (var36.contains(var10) != (458007266 ^ var51)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -630909168) {
                                             var51 = 2100795443 ^ var51;
                                             return (boolean)((byte)(1719352016 ^ var51));
                                          }
                                          break label295;
                                       }

                                       var51 = m2731(var51, 2782253);
                                    }

                                    var8 += 459724494 ^ var51;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -617171336) {
                                       break label294;
                                    }

                                    label211:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                          case 85416791:
                                             var51 ^= 1688024917;
                                          case 257044732:
                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 133724897) {
                                                   throw null;
                                                }

                                                throw new RuntimeException();
                                             } catch (RuntimeException var46) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                                                   case -2159405:
                                                      var51 = 1077184875 ^ var51;
                                                      break label211;
                                                   case 1465923784:
                                                      var51 = m2731(var51, 891514856);
                                                      break label211;
                                                   default:
                                                      throw new IllegalAccessException("Error in hash");
                                                }
                                             }
                                          case 275724130:
                                             break;
                                          case 739157032:
                                          default:
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 869914251) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1480111687 ^ var51));

                                             int var56 = 409126360 ^ var51;
                                             throw new IOException("double");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -25475191) {
                                       break label293;
                                    }

                                    var51 = m2731(var51, 801569794);
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1520022489) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (647831353 ^ var51)) {
                                 int var66 = 789215432 ^ var51;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -2114945079 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (882805105 ^ var51)
                                    )
                                  {
                                    var66 = 221556199 ^ var51;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1871650990
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1162780210 ^ var51)) {
                                       var66 = 922463757 ^ var51;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1812209032
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (190589065 ^ var51)) {
                                          var66 = 329163292 ^ var51;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -2159405
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (668634491 ^ var51)) {
                                             var66 = 5061343 ^ var51;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -2142460008
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (500392279 ^ var51)) {
                                                var66 = 169333438 ^ var51;
                                                throw new IOException();
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 45151129) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (2041351248 ^ var51)) {
                              int var72 = 924131067 ^ var51;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1763625526 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (502128475 ^ var51)) {
                                 var72 = 1565549172 ^ var51;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 983822288) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (12516901 ^ var51)) {
                        int var10000 = 1247933904 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1380400866 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (30396609 ^ var51)) {
                           var10000 = 1334767149 ^ var51;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1289838585) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1870334860 ^ var51)) {
                     int var74 = 1741865503 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1904032431 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1545618086 ^ var51)) {
                        var74 = 98509848 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1069544011 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1555008449 ^ var51)) {
                           var74 = 1434528268 ^ var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1652414954 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1201005979 ^ var51)) {
                              var74 = 1455281287 ^ var51;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -25475191) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (2099215534 ^ var51)) {
                  int var63 = 1530307247 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 2133254706 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1978121619 ^ var51)) {
                     var63 = 1967428298 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 360627209 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (237469882 ^ var51)) {
                        var63 = 254901911 ^ var51;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -73116656) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (135722843 ^ var51)) {
               int var57 = 953474325 ^ var51;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -617171336 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1706046628 ^ var51)) {
                  var57 = 895182915 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1423076090 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1963933113 ^ var51)) {
                     var57 = 1018905716 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1465923784 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1296137849 ^ var51)) {
                        var57 = 288024548 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -667616031 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1307516572 ^ var51)) {
                           var57 = 1622313530 ^ var51;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -630909168) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1527808480 ^ var51));

      int var62 = 1447443126 ^ var51;
      throw new IllegalAccessException("double");
   }

   @Override
   public void onMoveEvent(C194 var1) {
      int var10;
      label108: {
         var10 = 124338601;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 994708808) {
            var10 = 1250309767;
            if (!this.f2678) {
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1412543546) {
               break label108;
            }

            var10 = 1835342858;
            if (!this.f2677) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1797840979) {
                  return;
               }
            } else {
               label107: {
                  label97:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                        case 66292534:
                           var10 = 995407214;
                           break label97;
                        case 179972114:
                        default:
                           break label107;
                        case 545937486:
                           break;
                        case 1192197984:
                           break label97;
                     }
                  }

                  if (C31.isActived() != (995407214 ^ var10)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -626676879) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -626676879) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (73167038 ^ var10)) {
                              int var14 = 1929873572 ^ var10;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -959659688 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (2011738466 ^ var10)) {
                                 var14 = 765042847 ^ var10;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     var10 = 1594130916 ^ var10;
                     C416.fixStrafe(C31.getSmoothedYaw());
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 578921555) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 578921555) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (45895509 ^ var10));

                        int var13 = 823628454 ^ var10;
                        throw new IllegalAccessException("double");
                     }

                     int var12 = 1610479046 ^ var10;
                     return;
                  }

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                        case 49554641:
                           int var10000 = 16348194 ^ var10;
                           return;
                        case 285413134:
                        default:
                           break label108;
                        case 1479686703:
                           return;
                        case 1759689579:
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1797840979) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1754280772 ^ var10)) {
               int var16 = 1121183417 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 994708808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (255100207 ^ var10)) {
                  var16 = 2120415029 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -579990943 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (930996854 ^ var10)) {
                     var16 = 1440895571 ^ var10;
                     throw new IOException();
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1412543546) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (277394762 ^ var10));

      int var19 = 437578134 ^ var10;
      throw new IllegalAccessException("double");
   }

   @Override
   public void onMoveInputEvent(C464 var1) {
      int var37;
      label230: {
         label229: {
            label228: {
               label227: {
                  var37 = 1593469740;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -137143966) {
                     var37 = 725919057;
                     if (!this.f2678) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1512385161) {
                           var37 = 1716129587;
                           boolean var3 = false;
                           this.f2680 = var3;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 844134811) {
                              return;
                           }
                        }
                        break label227;
                     }

                     var37 = 767836097;
                     if (this.f2680) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1847721481) {
                           break label229;
                        }

                        var37 = 135133614;
                        if (!this.f2677) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1081068912) {
                              break label228;
                           }

                           var37 = 1437039470;
                           boolean var24 = false;
                           this.f2680 = var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1388586126) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1388586126) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1615928223);

                              throw new IllegalAccessException("double");
                           }

                           var37 = 1620451179;
                           MovementInput var13 = mc.thePlayer.movementInput;
                           float var27;
                           if (this.f2681) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 78707547) {
                                 break label229;
                              }

                              var37 = 289056643;
                              var27 = -1.0F;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1982514152) {
                                 break label230;
                              }

                              var37 = 2016523134;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var37) != 148911093) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var33) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var37)) {
                                    case -1547140750:
                                       var37 = 1786694086;
                                       break;
                                    case -1047684109:
                                       var37 = 1177971350;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 833836210) {
                                 break label230;
                              }

                              var37 = m2731(var37, 895776179);
                           } else {
                              label208:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var37)) {
                                    case 186825801:
                                       var37 = 411809087;
                                       break label208;
                                    case 583970998:
                                       break;
                                    case 916487545:
                                    default:
                                       break label229;
                                    case 1785471917:
                                       break label208;
                                 }
                              }

                              var27 = 1.0F;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1000494600) {
                                 break label228;
                              }

                              var37 ^= 1809426970;
                           }

                           var13.moveStrafe = var27;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1701775061) {
                              int var41 = 1350307579 ^ var37;
                              return;
                           }
                           break label228;
                        }

                        var37 = 692011647;
                     } else {
                        var37 = 692011647;
                     }

                     if (this.f2677 == (692011647 ^ var37)) {
                        int var55 = 2015523531 ^ var37;
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1241125881) {
                        break label227;
                     }

                     var37 = 101557724 ^ var37;
                     if (this.f2679 == (791865251 ^ var37)) {
                        var37 = m2731(var37, 1834268103);
                        if (this.m2706() == (1114002020 ^ var37)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 322081570) {
                              int var54 = 496880414 ^ var37;
                              return;
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 322081570) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != (809443971 ^ var37));

                           int var53 = 852399540 ^ var37;
                           throw new IOException("double");
                        }

                        var37 = m2731(var37, 511600037);
                        MovementInput var22 = mc.thePlayer.movementInput;
                        var22.moveForward = 1.0F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -524173814) {
                           var37 = 836840556 ^ var37;
                           byte var29 = (byte)(1845042092 ^ var37);
                           this.f2680 = (boolean)var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1875434859) {
                              int var52 = 113489108 ^ var37;
                              return;
                           }
                           break label228;
                        }
                        break label227;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 2039954713) {
                        int var46 = 2117064471 ^ var37;
                        return;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 2039954713) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1416983352 ^ var37)) {
                        int var44 = 1438710882 ^ var37;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -137143966 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1316634113 ^ var37)) {
                           var44 = 545987771 ^ var37;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 844134811) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (321702562 ^ var37)) {
                     int var56 = 2036383293 ^ var37;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1512385161 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1659457478 ^ var37)) {
                        var56 = 365807562 ^ var37;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1997961822 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (313345191 ^ var37)) {
                           var56 = 1825822542 ^ var37;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 426807025 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1564647446 ^ var37)) {
                              var56 = 745774653 ^ var37;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1547140750 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1506271460 ^ var37)) {
                                 var56 = 1610910049 ^ var37;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -524173814 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (853800449 ^ var37)) {
                                    var56 = 1077869153 ^ var37;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1241125881
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (897316934 ^ var37)) {
                                       var56 = 241590263 ^ var37;
                                       throw new RuntimeException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1701775061) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (280548437 ^ var37)) {
                  int var47 = 80762997 ^ var37;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1000494600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (448711199 ^ var37)) {
                     var47 = 1971340133 ^ var37;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1081068912 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (439490484 ^ var37)) {
                        var47 = 1080050449 ^ var37;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1875434859 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (169865924 ^ var37)) {
                           var47 = 583769179 ^ var37;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1047684109 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1839011993 ^ var37)) {
                              var47 = 1479996709 ^ var37;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1847721481) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1234086549 ^ var37)) {
               int var42 = 1079394656 ^ var37;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 78707547 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1406654898 ^ var37)) {
                  var42 = 2115863125 ^ var37;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1982514152) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1249796921 ^ var37)) {
            int var10000 = 1205152902 ^ var37;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 833836210 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1497943624 ^ var37)) {
               var10000 = 1640778601 ^ var37;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      int var613;
      label1059: {
         label1058: {
            label1057: {
               label1056: {
                  label1055: {
                     label1159: {
                        label1052: {
                           label1051: {
                              label1050: {
                                 label1049: {
                                    label1048: {
                                       label1154: {
                                          label1046: {
                                             label1045: {
                                                label1044: {
                                                   label1155: {
                                                      label1160: {
                                                         label1040: {
                                                            label1039: {
                                                               label1038: {
                                                                  label1037: {
                                                                     label1036: {
                                                                        label1063: {
                                                                           label1081: {
                                                                              var613 = 448792055;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -704630856) {
                                                                                 var613 = 964721058;
                                                                                 if (!this.isInGame()) {
                                                                                    var613 = m2731(var613, 1892027531);
                                                                                    break label1081;
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -872166127) {
                                                                                    var613 = 536426186;
                                                                                    if (!this.f2671.isEnabled()) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -3557808) {
                                                                                          break label1057;
                                                                                       }

                                                                                       var613 = 1229354281;
                                                                                       break label1081;
                                                                                    }

                                                                                    label1031:
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var613)) {
                                                                                          case 234014174:
                                                                                             var613 = 671513996;
                                                                                             break label1031;
                                                                                          case 329297905:
                                                                                             break;
                                                                                          case 1668357840:
                                                                                          default:
                                                                                             break label1063;
                                                                                          case 1944079161:
                                                                                             break label1031;
                                                                                       }
                                                                                    }

                                                                                    long var20 = System.currentTimeMillis();
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1077144673) {
                                                                                       break label1036;
                                                                                    }

                                                                                    byte var250;
                                                                                    label1065: {
                                                                                       var613 = 115363943 ^ var613;
                                                                                       if (this.f2678 != (786836971 ^ var613)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1999728473) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1999728473) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                   != (248589385 ^ var613)
                                                                                             );

                                                                                             int var653 = 1751978309 ^ var613;
                                                                                             throw new RuntimeException("double");
                                                                                          }

                                                                                          var613 = 1163175540 ^ var613;
                                                                                          if (this.f2684 != null) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1570004219) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1570004219
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                      != (1304330575 ^ var613)
                                                                                                );

                                                                                                int var652 = 468495969 ^ var613;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             var613 = 152907231 ^ var613;
                                                                                             if (this.f2685 != null) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 360526339) {
                                                                                                   break label1044;
                                                                                                }

                                                                                                var613 = 603402622 ^ var613;
                                                                                                if (this.f2685.isDead == (1096324926 ^ var613)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 180664818) {
                                                                                                      break label1051;
                                                                                                   }

                                                                                                   var613 = 419357009 ^ var613;
                                                                                                   var250 = (byte)(1504081518 ^ var613);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -852249734) {
                                                                                                      break label1059;
                                                                                                   }

                                                                                                   label1005:
                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var613)) {
                                                                                                         case 229825745:
                                                                                                            var613 ^= 1809674822;
                                                                                                            break label1005;
                                                                                                         case 744991559:
                                                                                                         default:
                                                                                                            break label1046;
                                                                                                         case 1160512575:
                                                                                                            break label1005;
                                                                                                         case 1339235756:
                                                                                                      }
                                                                                                   }

                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var613) != 30304884
                                                                                                         )
                                                                                                       {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IOException();
                                                                                                   } catch (IOException var615) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var613)) {
                                                                                                         case -1814552247:
                                                                                                            var613 = 1902019327 ^ var613;
                                                                                                            break;
                                                                                                         case -1275722784:
                                                                                                            var613 = 1432045226 ^ var613;
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new RuntimeException("Error in hash");
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                         != 422327986) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                  != 422327986
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != (2089929849 ^ var613)
                                                                                                         );

                                                                                                         int var10000 = 507938460 ^ var613;
                                                                                                         throw new IllegalAccessException("double");
                                                                                                      }
                                                                                                   }

                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var613)) {
                                                                                                         case 35190299:
                                                                                                            var613 ^= 1034181937;
                                                                                                            break label1065;
                                                                                                         case 117572398:
                                                                                                         default:
                                                                                                            break label1155;
                                                                                                         case 1533050249:
                                                                                                            break;
                                                                                                         case 1539046177:
                                                                                                            break label1065;
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                label1016:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var613)) {
                                                                                                      case 159213009:
                                                                                                         break;
                                                                                                      case 245097552:
                                                                                                         var613 ^= 2137960109;
                                                                                                         break label1016;
                                                                                                      case 1347527963:
                                                                                                      default:
                                                                                                         break label1048;
                                                                                                      case 1808553304:
                                                                                                         break label1016;
                                                                                                   }
                                                                                                }
                                                                                             } else {
                                                                                                var613 = m2731(var613, 1553571795);
                                                                                             }
                                                                                          } else {
                                                                                             var613 = 1434759692 ^ var613;
                                                                                          }
                                                                                       } else {
                                                                                          var613 = m2731(var613, 282072184);
                                                                                       }

                                                                                       var250 = (byte)(1043741075 ^ var613);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -240005991) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -240005991) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != (1590027863 ^ var613)
                                                                                          );

                                                                                          int var737 = 409719691 ^ var613;
                                                                                          throw new IOException("double");
                                                                                       }

                                                                                       var613 = 1085792884 ^ var613;
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -200351941) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -200351941) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != (1987527768 ^ var613)
                                                                                       );

                                                                                       int var736 = 835130662 ^ var613;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }

                                                                                    var613 = 641912192 ^ var613;
                                                                                    Float var23 = this.f2684;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -971459782) {
                                                                                       break label1037;
                                                                                    }

                                                                                    var613 = 43025571 ^ var613;
                                                                                    EntityPlayer var24 = this.f2685;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -761489886) {
                                                                                       break label1038;
                                                                                    }

                                                                                    var613 = 1745781442 ^ var613;
                                                                                    float var25 = 1.0F;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1830256591) {
                                                                                       break label1039;
                                                                                    }

                                                                                    var613 = 749428904 ^ var613;
                                                                                    if (var250 != (519467182 ^ var613)) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -139229840) {
                                                                                          break label1051;
                                                                                       }

                                                                                       var613 = 12516013 ^ var613;
                                                                                       this.m2718();
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -230404072) {
                                                                                          break label1059;
                                                                                       }

                                                                                       var613 = 345897274 ^ var613;

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var613) != 83723755) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IllegalAccessException();
                                                                                       } catch (IllegalAccessException var614) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var613)) {
                                                                                             case -268658309:
                                                                                                var613 = m2731(var613, 333786446);
                                                                                                break;
                                                                                             case 1454086600:
                                                                                                var613 = 1691340120 ^ var613;
                                                                                                break;
                                                                                             default:
                                                                                                throw new IllegalAccessException("Error in hash");
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1893069579) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1893069579) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                   != (1915234225 ^ var613)
                                                                                             );

                                                                                             int var654 = 1194507159 ^ var613;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }
                                                                                       }

                                                                                       label995:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var613)) {
                                                                                             case 89374401:
                                                                                                var613 ^= 1280176200;
                                                                                                break label995;
                                                                                             case 228584407:
                                                                                             default:
                                                                                                break label1059;
                                                                                             case 732336871:
                                                                                                break;
                                                                                             case 1972987089:
                                                                                                break label995;
                                                                                          }
                                                                                       }
                                                                                    } else {
                                                                                       var613 = m2731(var613, 1068078176);
                                                                                       if (this.f2686 == null) {
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var613)) {
                                                                                                case 11135504:
                                                                                                   var613 ^= 893432077;
                                                                                                   break label1160;
                                                                                                case 92313267:
                                                                                                default:
                                                                                                   break label1040;
                                                                                                case 559583070:
                                                                                                   break label1160;
                                                                                                case 1386088593:
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 184493681) {
                                                                                          break label1155;
                                                                                       }

                                                                                       var613 = 2041278257 ^ var613;
                                                                                       if (this.f2687 == null) {
                                                                                          var613 = 1290526268 ^ var613;
                                                                                          break label1160;
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -945528838) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -945528838) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != (341213986 ^ var613)
                                                                                          );

                                                                                          int var721 = 1049319029 ^ var613;
                                                                                          throw new RuntimeException("double");
                                                                                       }

                                                                                       var613 = 1242069084 ^ var613;
                                                                                       if (this.f2687.isDead != (318567331 ^ var613)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -1746428648) {
                                                                                             var613 = 115582560 ^ var613;
                                                                                             break label1160;
                                                                                          }
                                                                                          break label1063;
                                                                                       }

                                                                                       var613 = 1553484508 ^ var613;
                                                                                       long var284 = this.f2688;
                                                                                       long var26 = var20 - var284;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1931856890) {
                                                                                          break label1039;
                                                                                       }

                                                                                       var613 = 1724887383 ^ var613;
                                                                                       long var748;
                                                                                       if (((var748 = var26 - 250L) == 0L ? 0 : (var748 < 0L ? -1 : 1))
                                                                                          >= (682297384 ^ var613)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1163411777) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1163411777) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                   != (1718192541 ^ var613)
                                                                                             );

                                                                                             int var718 = 101152170 ^ var613;
                                                                                             throw new RuntimeException("double");
                                                                                          }

                                                                                          var613 = 618079243 ^ var613;
                                                                                          this.m2718();
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1675714840) {
                                                                                             int var717 = 634817438 ^ var613;
                                                                                             return;
                                                                                          }
                                                                                          break label1155;
                                                                                       }

                                                                                       var613 = m2731(var613, 1004088683);
                                                                                       var23 = this.f2686;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1684985320) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1684985320) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != (703252823 ^ var613)
                                                                                          );

                                                                                          int var716 = 2020182881 ^ var613;
                                                                                          throw new IOException("double");
                                                                                       }

                                                                                       var613 = 60661103 ^ var613;
                                                                                       var24 = this.f2687;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -2021801632) {
                                                                                          break label1044;
                                                                                       }

                                                                                       var613 = 722285116 ^ var613;
                                                                                       float var251 = (float)var26;
                                                                                       float var252 = var251 / 250.0F;
                                                                                       var25 = 1.0F - var252;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -552316799) {
                                                                                          break label1045;
                                                                                       }

                                                                                       var613 = 431342649 ^ var613;
                                                                                    }

                                                                                    float var610 = var1.getTicks();
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 314208585) {
                                                                                       var613 = 1516306922 ^ var613;
                                                                                       double var110 = var24.lastTickPosX;
                                                                                       double var290 = var24.posX;
                                                                                       double var417 = var24.lastTickPosX;
                                                                                       double var292 = var290 - var417;
                                                                                       double var420 = var610;
                                                                                       double var294 = var292 * var420;
                                                                                       double var28 = var110 + var294;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1045266917) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1045266917) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != (1828455914 ^ var613)
                                                                                          );

                                                                                          int var708 = 57972125 ^ var613;
                                                                                          throw new RuntimeException("double");
                                                                                       }

                                                                                       var613 = 395958106 ^ var613;
                                                                                       double var115 = var24.lastTickPosY;
                                                                                       double var297 = var24.posY;
                                                                                       double var423 = var24.lastTickPosY;
                                                                                       double var299 = var297 - var423;
                                                                                       double var426 = var610;
                                                                                       double var301 = var299 * var426;
                                                                                       double var117 = var115 + var301;
                                                                                       double var305 = var24.height;
                                                                                       double var307 = var305 * 0.5;
                                                                                       double var30 = var117 + var307;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 2105328843) {
                                                                                          break label1046;
                                                                                       }

                                                                                       var613 ^= 949991239;
                                                                                       double var122 = var24.lastTickPosZ;
                                                                                       double var310 = var24.posZ;
                                                                                       double var431 = var24.lastTickPosZ;
                                                                                       double var312 = var310 - var431;
                                                                                       double var434 = var610;
                                                                                       double var314 = var312 * var434;
                                                                                       double var32 = var122 + var314;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -1182695694) {
                                                                                          var613 = 290986813 ^ var613;
                                                                                          double var34 = Math.toRadians(var23.floatValue());
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 859940634) {
                                                                                             break label1154;
                                                                                          }

                                                                                          var613 = 1215561479 ^ var613;
                                                                                          double var36 = -Math.sin(var34);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1893621536) {
                                                                                             break label1036;
                                                                                          }

                                                                                          var613 ^= 1860874730;
                                                                                          double var38 = Math.cos(var34);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 126603379) {
                                                                                             break label1063;
                                                                                          }

                                                                                          var613 = 1327804114 ^ var613;
                                                                                          double var144 = var24.width;
                                                                                          double var146 = var144 * 0.5;
                                                                                          double var40 = var146 + 0.24;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 2125375201) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 2125375201) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                   != (1043643712 ^ var613)
                                                                                             );

                                                                                             int var703 = 947256628 ^ var613;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }

                                                                                          var613 = 571271756 ^ var613;
                                                                                          double var322 = var36 * var40;
                                                                                          double var42 = var28 + var322;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1858729088) {
                                                                                             var613 = 1217006799 ^ var613;
                                                                                             double var326 = var38 * var40;
                                                                                             double var44 = var32 + var326;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 714707706) {
                                                                                                break label1048;
                                                                                             }

                                                                                             var613 ^= 1105515971;
                                                                                             double var330 = var36 * 0.74;
                                                                                             double var46 = var42 + var330;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 633289952) {
                                                                                                break label1048;
                                                                                             }

                                                                                             var613 = 1092537580 ^ var613;
                                                                                             double var334 = var38 * 0.74;
                                                                                             double var48 = var44 + var334;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 759782274) {
                                                                                                break label1049;
                                                                                             }

                                                                                             var613 = 529828261 ^ var613;
                                                                                             double var338 = var36 * 0.56;
                                                                                             double var50 = var42 + var338;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -772991318) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -772991318
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                      != (520471421 ^ var613)
                                                                                                );

                                                                                                int var697 = 708979007 ^ var613;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             var613 = 1947671005 ^ var613;
                                                                                             double var342 = var38 * 0.56;
                                                                                             double var52 = var44 + var342;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1901451329) {
                                                                                                break label1050;
                                                                                             }

                                                                                             var613 = 25874554 ^ var613;
                                                                                             double var346 = var36 * 0.52;
                                                                                             double var54 = var46 + var346;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 2097372049) {
                                                                                                break label1038;
                                                                                             }

                                                                                             var613 = 1138890130 ^ var613;
                                                                                             double var350 = var38 * 0.52;
                                                                                             double var56 = var48 + var350;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1645475587) {
                                                                                                break label1051;
                                                                                             }

                                                                                             var613 = 1904610985 ^ var613;
                                                                                             double var58 = mc.getRenderManager().viewerPosX;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -299662776) {
                                                                                                break label1040;
                                                                                             }

                                                                                             var613 = 1927000149 ^ var613;
                                                                                             double var60 = mc.getRenderManager().viewerPosY;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 2029912291) {
                                                                                                break label1050;
                                                                                             }

                                                                                             var613 = 1008280601 ^ var613;
                                                                                             double var62 = mc.getRenderManager().viewerPosZ;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1741217750) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1741217750
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                      != (1716557689 ^ var613)
                                                                                                );

                                                                                                int var688 = 230465071 ^ var613;
                                                                                                throw new IllegalAccessException("double");
                                                                                             }

                                                                                             var613 = 49769318 ^ var613;
                                                                                             GL11.glPushMatrix();
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1886618854) {
                                                                                                while (true) {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1886618854
                                                                                                   ) {
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                      == (1064906528 ^ var613)) {
                                                                                                      int var686 = 285251546 ^ var613;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            == -441308590
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            == (1450024492 ^ var613)) {
                                                                                                         var686 = 1548717284 ^ var613;
                                                                                                         throw new RuntimeException("double");
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             var613 = 277478163 ^ var613;
                                                                                             GL11.glPushAttrib((short)(1098388853 ^ var613));
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 197370754) {
                                                                                                var613 = 756680677 ^ var613;
                                                                                                GL11.glEnable((short)(1818392695 ^ var613));
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1662229675) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            != 1662229675
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                         != (2036022309 ^ var613)
                                                                                                   );

                                                                                                   int var685 = 351945269 ^ var613;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }

                                                                                                var613 = 304422083 ^ var613;
                                                                                                short var196 = (short)(2118610004 ^ var613);
                                                                                                short var253 = (short)(2118610005 ^ var613);
                                                                                                GL11.glBlendFunc(var196, var253);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -230982989) {
                                                                                                   break label1052;
                                                                                                }

                                                                                                var613 = 1932349739 ^ var613;
                                                                                                GL11.glDisable((short)(225063836 ^ var613));
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1800532968) {
                                                                                                   break label1159;
                                                                                                }

                                                                                                var613 = 647924106 ^ var613;
                                                                                                GL11.glDisable((short)(737459367 ^ var613));
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1604698041) {
                                                                                                   break label1051;
                                                                                                }

                                                                                                var613 = 1507278542 ^ var613;
                                                                                                GL11.glDisable((short)(1914929736 ^ var613));
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -1860417077) {
                                                                                                   var613 = 1172810302 ^ var613;
                                                                                                   GL11.glDisable((short)(935602243 ^ var613));
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1105127367
                                                                                                      )
                                                                                                    {
                                                                                                      break label1154;
                                                                                                   }

                                                                                                   var613 = 564764278 ^ var613;
                                                                                                   GL11.glDepthMask((boolean)((byte)(376290673 ^ var613)));
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1284641912
                                                                                                      )
                                                                                                    {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != -1284641912
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            != (1356794873 ^ var613)
                                                                                                      );

                                                                                                      int var679 = 814900606 ^ var613;
                                                                                                      throw new IOException("double");
                                                                                                   }

                                                                                                   var613 = 1459494920 ^ var613;
                                                                                                   GL11.glEnable((short)(1083414105 ^ var613));
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 77392842) {
                                                                                                      break label1044;
                                                                                                   }

                                                                                                   var613 = 1504389748 ^ var613;
                                                                                                   float var390 = 0.82F * var25;
                                                                                                   GL11.glColor4f(1.0F, 1.0F, 1.0F, var390);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -909789080) {
                                                                                                      break label1049;
                                                                                                   }

                                                                                                   var613 = 1559769331 ^ var613;
                                                                                                   GL11.glBegin((byte)(1170245626 ^ var613));
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 772030450) {
                                                                                                      break label1159;
                                                                                                   }

                                                                                                   var613 = 666059407 ^ var613;
                                                                                                   double var207 = var42 - var58;
                                                                                                   double var357 = var30 - var60;
                                                                                                   double var457 = var44 - var62;
                                                                                                   GL11.glVertex3d(var207, var357, var457);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 329132939) {
                                                                                                      break label1045;
                                                                                                   }

                                                                                                   var613 = 621779006 ^ var613;
                                                                                                   this.m2725(var46, var30, var48, -0.08, var58, var60, var62);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1004726906) {
                                                                                                      var613 = 61804210 ^ var613;
                                                                                                      this.m2725(var46, var30, var48, 0.08, var58, var60, var62);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                         != 647667690) {
                                                                                                         break label1036;
                                                                                                      }

                                                                                                      var613 = 1387295106 ^ var613;
                                                                                                      this.m2725(
                                                                                                         var46, var30, var48, -0.08, var58, var60, var62
                                                                                                      );
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                         != -1290202120) {
                                                                                                         break label1052;
                                                                                                      }

                                                                                                      var613 = 333818960 ^ var613;
                                                                                                      this.m2725(var50, var30, var52, -0.3, var58, var60, var62);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                         != 741634424) {
                                                                                                         break label1154;
                                                                                                      }

                                                                                                      var613 = 2052012385 ^ var613;
                                                                                                      double var215 = var54 - var58;
                                                                                                      double var363 = var30 - var60;
                                                                                                      double var463 = var56 - var62;
                                                                                                      GL11.glVertex3d(var215, var363, var463);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                         == -28460429) {
                                                                                                         var613 = 1253110813 ^ var613;
                                                                                                         this.m2725(
                                                                                                            var46, var30, var48, -0.08, var58, var60, var62
                                                                                                         );
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            != -1412818279) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                     != -1412818279
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                  != (1054407419 ^ var613)
                                                                                                            );

                                                                                                            int var678 = 1595873589 ^ var613;
                                                                                                            throw new IOException("double");
                                                                                                         }

                                                                                                         var613 = 532307087 ^ var613;
                                                                                                         double var220 = var54 - var58;
                                                                                                         double var369 = var30 - var60;
                                                                                                         double var469 = var56 - var62;
                                                                                                         GL11.glVertex3d(var220, var369, var469);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            != 1444478689) {
                                                                                                            break label1055;
                                                                                                         }

                                                                                                         var613 = 792811677 ^ var613;
                                                                                                         this.m2725(
                                                                                                            var46, var30, var48, 0.08, var58, var60, var62
                                                                                                         );
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            != 739392008) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                     != 739392008
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                  != (1977566328 ^ var613)
                                                                                                            );

                                                                                                            int var675 = 351421237 ^ var613;
                                                                                                            throw new IOException("double");
                                                                                                         }

                                                                                                         var613 = 2120807665 ^ var613;
                                                                                                         this.m2725(
                                                                                                            var46, var30, var48, 0.08, var58, var60, var62
                                                                                                         );
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            != -548037245) {
                                                                                                            break label1055;
                                                                                                         }

                                                                                                         var613 = 939089055 ^ var613;
                                                                                                         double var226 = var54 - var58;
                                                                                                         double var375 = var30 - var60;
                                                                                                         double var475 = var56 - var62;
                                                                                                         GL11.glVertex3d(var226, var375, var475);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            != 1621064058) {
                                                                                                            break label1048;
                                                                                                         }

                                                                                                         var613 = 206823524 ^ var613;
                                                                                                         this.m2725(
                                                                                                            var50, var30, var52, 0.3, var58, var60, var62
                                                                                                         );
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            != 33585754) {
                                                                                                            break label1056;
                                                                                                         }

                                                                                                         var613 = 651382823 ^ var613;
                                                                                                         GL11.glEnd();
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            == 882572131) {
                                                                                                            var613 ^= 1008275384;
                                                                                                            GL11.glLineWidth(2.0F);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != -732789086) {
                                                                                                               break label1057;
                                                                                                            }

                                                                                                            var613 = 1822671559 ^ var613;
                                                                                                            float var408 = 0.95F * var25;
                                                                                                            GL11.glColor4f(0.0F, 0.0F, 0.0F, var408);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != -1320382311) {
                                                                                                               break label1058;
                                                                                                            }

                                                                                                            var613 = 2049351090 ^ var613;
                                                                                                            GL11.glBegin((byte)(1276055459 ^ var613));
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != 1618509066) {
                                                                                                               break label1037;
                                                                                                            }

                                                                                                            var613 = 1690330057 ^ var613;
                                                                                                            double var234 = var42 - var58;
                                                                                                            double var382 = var30 - var60;
                                                                                                            double var482 = var44 - var62;
                                                                                                            GL11.glVertex3d(var234, var382, var482);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != 1182491457) {
                                                                                                               break label1045;
                                                                                                            }

                                                                                                            var613 = 678442581 ^ var613;
                                                                                                            this.m2725(
                                                                                                               var46, var30, var48, -0.08, var58, var60, var62
                                                                                                            );
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != 100323816) {
                                                                                                               do {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                        != 100323816
                                                                                                                  ) {
                                                                                                                  }
                                                                                                               } while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                     != (1887710198 ^ var613)
                                                                                                               );

                                                                                                               int var670 = 1820205414 ^ var613;
                                                                                                               throw new IOException("double");
                                                                                                            }

                                                                                                            var613 = 1849173766 ^ var613;
                                                                                                            this.m2725(
                                                                                                               var50, var30, var52, -0.3, var58, var60, var62
                                                                                                            );
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != 1950083547) {
                                                                                                               break label1058;
                                                                                                            }

                                                                                                            var613 = 527864930 ^ var613;
                                                                                                            double var240 = var54 - var58;
                                                                                                            double var388 = var30 - var60;
                                                                                                            double var488 = var56 - var62;
                                                                                                            GL11.glVertex3d(var240, var388, var488);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != -1886434613) {
                                                                                                               do {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                        != -1886434613
                                                                                                                  ) {
                                                                                                                  }
                                                                                                               } while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                     != (1006034860 ^ var613)
                                                                                                               );

                                                                                                               int var669 = 1691178924 ^ var613;
                                                                                                               throw new IOException("double");
                                                                                                            }

                                                                                                            var613 = 1863510319 ^ var613;
                                                                                                            this.m2725(
                                                                                                               var50, var30, var52, 0.3, var58, var60, var62
                                                                                                            );
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != -149421136) {
                                                                                                               break label1044;
                                                                                                            }

                                                                                                            var613 = 1723515702 ^ var613;
                                                                                                            this.m2725(
                                                                                                               var46, var30, var48, 0.08, var58, var60, var62
                                                                                                            );
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != -1026680317) {
                                                                                                               do {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                        != -1026680317
                                                                                                                  ) {
                                                                                                                  }
                                                                                                               } while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                     != (1713865128 ^ var613)
                                                                                                               );

                                                                                                               int var668 = 1772110830 ^ var613;
                                                                                                               throw new IOException("double");
                                                                                                            }

                                                                                                            var613 = 1018370199 ^ var613;
                                                                                                            GL11.glEnd();
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               != 660004538) {
                                                                                                               break label1050;
                                                                                                            }

                                                                                                            var613 = 1167405443 ^ var613;
                                                                                                            GL11.glPopAttrib();
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               == 201282208) {
                                                                                                               var613 = 528007741 ^ var613;
                                                                                                               GL11.glPopMatrix();
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                  != -264682680) {
                                                                                                                  break label1056;
                                                                                                               }

                                                                                                               var613 = 1162635743 ^ var613;
                                                                                                               if (var250 == (1531658678 ^ var613)) {
                                                                                                                  m2731(var613, 134022396);
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                  == -631632462) {
                                                                                                                  var613 ^= 659846987;
                                                                                                                  this.f2689 = var23;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                                     == -520505365) {
                                                                                                                     var613 = 1467194167 ^ var613;
                                                                                                                     this.f2690 = var24;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var613
                                                                                                                        )
                                                                                                                        == 1533374033) {
                                                                                                                        var613 = 1005826927 ^ var613;
                                                                                                                        this.f2691 = var20;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var613
                                                                                                                           )
                                                                                                                           != -2064059096) {
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var613
                                                                                                                                    )
                                                                                                                                    != -2064059096
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var613
                                                                                                                                 )
                                                                                                                                 != (687504713 ^ var613)
                                                                                                                           );

                                                                                                                           int var667 = 1662690647 ^ var613;
                                                                                                                           throw new RuntimeException("double");
                                                                                                                        }

                                                                                                                        int var666 = 1277778927 ^ var613;
                                                                                                                        return;
                                                                                                                     }
                                                                                                                     break label1052;
                                                                                                                  }
                                                                                                               }
                                                                                                               break label1039;
                                                                                                            }
                                                                                                         }
                                                                                                         break label1036;
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1182695694) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (2005602117 ^ var613)) {
                                                                                    int var657 = 301043078 ^ var613;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -872166127
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (716819181 ^ var613)) {
                                                                                       var657 = 678085639 ^ var613;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1004726906
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (371150152 ^ var613)) {
                                                                                          var657 = 211660019 ^ var613;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -704630856
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                == (1604439833 ^ var613)) {
                                                                                             var657 = 245872068 ^ var613;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -1860417077
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                   == (1097977012 ^ var613)) {
                                                                                                var657 = 1521449244 ^ var613;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 197370754
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                      == (479671468 ^ var613)) {
                                                                                                   var657 = 1149571353 ^ var613;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -28460429
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                         == (532624768 ^ var613)) {
                                                                                                      var657 = 781185777 ^ var613;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            == 1858729088
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                            == (924757265 ^ var613)) {
                                                                                                         var657 = 2075977314 ^ var613;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               == 314208585
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613)
                                                                                                               == (1794935094 ^ var613)) {
                                                                                                            var657 = 697799078 ^ var613;
                                                                                                            throw new RuntimeException();
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           this.m2719();
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1244899658) {
                                                                              int var747 = 123078720 ^ var613;
                                                                              return;
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1244899658) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1034943627 ^ var613)) {
                                                                                 int var745 = 1790937544 ^ var613;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -268658309
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1506016574 ^ var613)) {
                                                                                    var745 = 1368745991 ^ var613;
                                                                                    throw new IOException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 126603379) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (42718034 ^ var613)) {
                                                                              int var719 = 123213914 ^ var613;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -1746428648
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (983160617 ^ var613)) {
                                                                                 var719 = 1492433820 ^ var613;
                                                                                 throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 201282208) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (973907162 ^ var613)) {
                                                                           int var738 = 1534117114 ^ var613;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 882572131
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (2099109636 ^ var613)) {
                                                                              var738 = 149243739 ^ var613;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1893621536
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (367183443 ^ var613)) {
                                                                                 var738 = 686284915 ^ var613;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1077144673
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1349003477 ^ var613)) {
                                                                                    var738 = 1508500742 ^ var613;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 647667690
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1207277371 ^ var613)) {
                                                                                       var738 = 298897256 ^ var613;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -971459782) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (819441998 ^ var613)) {
                                                                        int var734 = 2075624086 ^ var613;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1618509066
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1981682448 ^ var613)) {
                                                                           var734 = 1644809193 ^ var613;
                                                                           throw new RuntimeException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 2097372049) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1289715742 ^ var613)) {
                                                                     int var732 = 1267610184 ^ var613;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -761489886
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1234987494 ^ var613)) {
                                                                        var732 = 540224236 ^ var613;
                                                                        throw new IOException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1830256591) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1853736166 ^ var613)) {
                                                                  int var728 = 94264655 ^ var613;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1931856890
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (794415048 ^ var613)) {
                                                                     var728 = 83649142 ^ var613;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -631632462
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1203758311 ^ var613)) {
                                                                        var728 = 1695562045 ^ var613;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -520505365
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (591209335 ^ var613)) {
                                                                           var728 = 476813679 ^ var613;
                                                                           throw new IOException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -299662776) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != (1007149225 ^ var613));

                                                         int var725 = 229646304 ^ var613;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      this.m2718();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -1594184168) {
                                                         int var727 = 841410927 ^ var613;
                                                         return;
                                                      }

                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -1594184168) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != (612300480 ^ var613));

                                                      int var726 = 1839405834 ^ var613;
                                                      throw new RuntimeException("double");
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1454086600) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1075443754 ^ var613)) {
                                                         int var722 = 1932986291 ^ var613;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 184493681
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1483153357 ^ var613)) {
                                                            var722 = 2123002957 ^ var613;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1675714840
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1832517158 ^ var613)) {
                                                               var722 = 1247498238 ^ var613;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -2021801632) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1746061354 ^ var613)) {
                                                      int var712 = 2059509918 ^ var613;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -149421136
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1802401059 ^ var613)) {
                                                         var712 = 1423647959 ^ var613;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 360526339
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (815372703 ^ var613)) {
                                                            var712 = 1832499771 ^ var613;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 77392842
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1099254751 ^ var613)) {
                                                               var712 = 758849913 ^ var613;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -552316799) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1401650306 ^ var613)) {
                                                   int var709 = 1130902409 ^ var613;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 329132939
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (5514001 ^ var613)) {
                                                      var709 = 1549097522 ^ var613;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1182491457
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (113588182 ^ var613)) {
                                                         var709 = 911928939 ^ var613;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 2105328843) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != (441582032 ^ var613));

                                          int var707 = 5795395 ^ var613;
                                          throw new IOException("double");
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 741634424) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (128152554 ^ var613)) {
                                             int var704 = 601219419 ^ var613;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -1105127367
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (68893616 ^ var613)) {
                                                var704 = 1743957648 ^ var613;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 859940634
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (230321618 ^ var613)) {
                                                   var704 = 1033277277 ^ var613;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 633289952) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1261436848 ^ var613)) {
                                          int var700 = 200918229 ^ var613;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1621064058
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (714368740 ^ var613)) {
                                             var700 = 782572962 ^ var613;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 714707706
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1814916275 ^ var613)) {
                                                var700 = 662774307 ^ var613;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 759782274) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (693099628 ^ var613)) {
                                       int var698 = 777550356 ^ var613;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -909789080
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1467676386 ^ var613)) {
                                          var698 = 834674141 ^ var613;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1901451329) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1119916335 ^ var613)) {
                                    int var693 = 987461700 ^ var613;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1297432041
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1922598064 ^ var613)) {
                                       var693 = 1716489677 ^ var613;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 2029912291
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1700549067 ^ var613)) {
                                          var693 = 1149743784 ^ var613;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 660004538
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1974759865 ^ var613)) {
                                             var693 = 1084879366 ^ var613;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 180664818) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (510846284 ^ var613)) {
                                 int var689 = 827676207 ^ var613;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -139229840
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1144492170 ^ var613)) {
                                    var689 = 1718863963 ^ var613;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1645475587
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1681509946 ^ var613)) {
                                       var689 = 262330148 ^ var613;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 1604698041
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (509427863 ^ var613)) {
                                          var689 = 1891172444 ^ var613;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1533374033) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (389582911 ^ var613)) {
                              int var682 = 999883029 ^ var613;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -230982989 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1939402250 ^ var613)
                                 )
                               {
                                 var682 = 1707795067 ^ var613;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -1290202120
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1290918366 ^ var613)) {
                                    var682 = 1768643535 ^ var613;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1800532968) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1810236078 ^ var613)) {
                           int var680 = 2143667194 ^ var613;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 772030450 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (566068981 ^ var613)) {
                              var680 = 2116960095 ^ var613;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1444478689) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (820413394 ^ var613)) {
                        int var676 = 572437230 ^ var613;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -548037245 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (308151657 ^ var613)) {
                           var676 = 2055930757 ^ var613;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -264682680) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (816418413 ^ var613)) {
                     int var673 = 1281530795 ^ var613;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == 33585754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (2072968313 ^ var613)) {
                        var673 = 1431151085 ^ var613;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -3557808) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (1751040313 ^ var613)) {
                  int var743 = 240457442 ^ var613;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -732789086 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (50011941 ^ var613)) {
                     var743 = 769144331 ^ var613;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != 1950083547) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (944678703 ^ var613)) {
               int var671 = 1930214955 ^ var613;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -1320382311 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (395601632 ^ var613)) {
                  var671 = 961953128 ^ var613;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) != -230404072) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (563686119 ^ var613)) {
            int var655 = 1065937275 ^ var613;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == -852249734 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var613) == (637299715 ^ var613)) {
               var655 = 244095990 ^ var613;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private void m2725(double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      int var38 = 957883719;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -926864839) {
         var38 = 1900603750;
         double var23 = var1 - var9;
         double var27 = var3 + var7;
         double var29 = var27 - var11;
         double var35 = var5 - var13;
         GL11.glVertex3d(var23, var29, var35);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1975039181) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1975039181) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (982049850 ^ var38)) {
            int var10000 = 1726725752 ^ var38;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -926864839 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1119228192 ^ var38)) {
               var10000 = 2030637080 ^ var38;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1897802793 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1965563744 ^ var38)) {
                  var10000 = 97603015 ^ var38;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   static {
      label191: {
         int var41;
         label168: {
            label177: {
               f2697 = new String[18];
               f2697[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2697[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               var41 = 927475496;
               f2696 = m2726();
               int var34 = new Random(6097774902360895002L).nextInt();
               f2694 = 294965925 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1170130623) {
                  var41 = 280040431;
                  f2664 = new double[32];
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -2054643848) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -2054643848) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 371415704);

                     throw new IllegalAccessException("double");
                  }

                  var41 = 1563351725;
                  f2665 = new double[32];
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -378088086) {
                     break label177;
                  }

                  var41 = 958405731;
                  int var3 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -922688743) {
                     break label177;
                  }

                  var41 = 602568614;

                  while (true) {
                     byte var1 = (byte)(602568582 ^ var41);
                     if (var3 >= var1) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var41)) {
                              case 93742139:
                                 int var54 = 508959086 ^ var41;
                                 break label191;
                              case 990137106:
                                 break;
                              case 1423163874:
                              default:
                                 break label168;
                              case 2138189981:
                                 break label191;
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 525581617) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 525581617) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != (572491999 ^ var41));

                        int var52 = 716861870 ^ var41;
                        throw new IllegalAccessException("double");
                     }

                     var41 = 30855774 ^ var41;
                     double var21 = var3;
                     double var13 = (Math.PI * 2) * var21;
                     double var4 = var13 / 32.0;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 300232641) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 300232641) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (487960268 ^ var41)) {
                              int var50 = 280162041 ^ var41;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -188919880 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1519348936 ^ var41)) {
                                 var50 = 1621741500 ^ var41;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     var41 = 791675679 ^ var41;
                     double[] var17 = f2664;
                     double var27 = Math.cos(var4);
                     var17[var3] = var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1751463736) {
                        break label168;
                     }

                     var41 = 1366321044 ^ var41;
                     double[] var18 = f2665;
                     double var31 = Math.sin(var4);
                     var18[var3] = var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -471463014) {
                        break;
                     }

                     var41 = 946263317 ^ var41;
                     var3 += 1679430759 ^ var41;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 550544179) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 550544179) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != (1503471392 ^ var41));

                        int var10000 = 1457450561 ^ var41;
                        throw new IllegalAccessException("double");
                     }

                     var41 = 1769706068 ^ var41;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var41) != 166525281) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var38) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var41)) {
                           case -188919880:
                              var41 = 568886072 ^ var41;
                              break;
                           case 1795961232:
                              var41 = 840871165 ^ var41;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -67545479) {
                           break;
                        }

                        var41 = 479550825 ^ var41;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1795961232) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1839886612 ^ var41)) {
                     int var45 = 568520050 ^ var41;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -471463014 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (67203185 ^ var41)) {
                        var45 = 1095880580 ^ var41;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -303860159 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1510712502 ^ var41)) {
                           var45 = 663793792 ^ var41;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -67545479 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1405070957 ^ var41)) {
                              var45 = 44181464 ^ var41;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1170130623 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (512868682 ^ var41)) {
                                 var45 = 1038328604 ^ var41;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -378088086) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1108107400 ^ var41)) {
                  int var55 = 2098384629 ^ var41;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -922688743 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (816662512 ^ var41)) {
                     var55 = 232930071 ^ var41;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1751463736) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != (1293502055 ^ var41));

         int var53 = 1577051234 ^ var41;
         throw new IllegalAccessException("double");
      }
   }

   public static String nqzzgqdctk(byte[] var0, int var1) {
      byte[] var8 = Integer.toString(var1).getBytes();
      int var9 = 0;

      while (true) {
         int var17 = var0.length;
         if (var9 >= var17) {
            Charset var5 = StandardCharsets.UTF_16;
            return new String(var0, var5);
         }

         byte var20 = var0[var9];
         int var33 = var8.length;
         int var30 = var9 % var33;
         byte var27 = var8[var30];
         byte var22 = (byte)(var20 ^ var27);
         var0[var9] = var22;
         byte var23 = var0[var9];
         byte[] var28 = f2696;
         int var35 = f2696.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m2726() {
      return new byte[]{
         127,
         110,
         93,
         99,
         67,
         96,
         63,
         118,
         32,
         111,
         36,
         16,
         42,
         108,
         116,
         41,
         33,
         100,
         49,
         69,
         111,
         103,
         39,
         12,
         56,
         42,
         44,
         114,
         102,
         98,
         120,
         33,
         17,
         9,
         126,
         38,
         109,
         88,
         65,
         9,
         68,
         34,
         63,
         86,
         8,
         9,
         11,
         76,
         84,
         84,
         75,
         54,
         14,
         73,
         112,
         84,
         44,
         1,
         96,
         51,
         126,
         27,
         29,
         16,
         112,
         24,
         25,
         64,
         97,
         7,
         53,
         37,
         77,
         50,
         48,
         119,
         61
      };
   }

   private static byte[] m2727() {
      return new byte[]{-72, -91, 111, 56, 112, 43};
   }

   private static byte[] m2728() {
      return new byte[]{-80, -88, 109, 23, 119, 43, 10, 41, 23, 56, 21, 68, 26, 53, 64, 120};
   }

   private static byte[] m2729() {
      return new byte[]{-77, -95, 101, 26, 113, 51, 6, 39, 24, 42};
   }

   private static byte[] m2730() {
      return new byte[]{-74, -93, 107, 119};
   }

   private static int m2731(int var0, int var1) {
      return var1 ^ var0;
   }
}
