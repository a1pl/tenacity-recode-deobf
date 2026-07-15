package a.modules.impl.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C111 extends C72 {
   private static final int f632 = 2;
   private final C52 f633;
   private final C214 f634;
   private boolean f635;
   private boolean f636;
   public int tick;
   public boolean block;
   private static int f637;
   private transient int f638;
   private static String[] f639 = new String[19];

   public C111() {
      C16 var3 = C16.PLAYER;
      super("NoSlow", var3, "prevent item slowdown");
      int var55 = 864164013;
      this.f638 = 1833520956 ^ f637;
      var55 = m470(var55, 269722665);
      var55 = 301018191 ^ var55;
      String[] var28 = new String[]{"Vanilla", "NCP", "Watchdog", "Watchdog2", "Watchdog Prediction", "Grim2364"};
      C52 var14 = new C52("Mode", "Watchdog", var28);
      this.f633 = var14;
      var55 = 360824723 ^ var55;
      C295[] var23 = new C295[4];
      C295 var38 = new C295("Sword", true);
      var23[0] = var38;
      C295 var39 = new C295("Food", true);
      var23[1] = var39;
      C295 var40 = new C295("Potion", true);
      var23[2] = var40;
      C295 var41 = new C295("Bow", true);
      var23[3] = var41;
      C214 var15 = new C214("Tools", var23);
      this.f634 = var15;
      var55 = 318981710 ^ var55;
      C41[] var17 = new C41[2];
      C52 var25 = this.f633;
      var17[0] = var25;
      C214 var27 = this.f634;
      var17[1] = var27;
      this.addSettings(var17);
      int var10000 = 1805794764 ^ var55;
   }

   public boolean isUsingAllowedNoSlowItem() {
      int var57;
      label318: {
         label317: {
            label316: {
               label350: {
                  label348: {
                     label312: {
                        var57 = 1597539806;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -104583438) {
                           var57 = 1713601429;
                           if (mc.thePlayer == null) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57)) {
                                    case 98883923:
                                       var57 = 1727093964;
                                       return (boolean)((byte)(1727093964 ^ var57));
                                    case 145551596:
                                       break;
                                    case 848477010:
                                    default:
                                       break label312;
                                    case 1806206427:
                                       return (boolean)((byte)(1727093964 ^ var57));
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 823909547) {
                              var57 = 888070451;
                              if (!mc.thePlayer.isUsingItem()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1485370983) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1485370983) {
                                       }
                                    } while (
                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1351827888
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 929231307
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 735001369
                                    );

                                    throw new IOException("double");
                                 }

                                 var57 = 1727093964;
                                 return (boolean)((byte)(1727093964 ^ var57));
                              }

                              var57 = m470(var57, 917005495);
                              ItemStack var3 = mc.thePlayer.getHeldItem();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 305409056) {
                                 break label348;
                              }

                              var57 = 1030076229 ^ var57;
                              if (var3 != null) {
                                 var57 = 2078941641 ^ var57;
                                 Item var4 = var3.getItem();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 642291778) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 642291778) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (1197246064 ^ var57));

                                    int var82 = 1851302061 ^ var57;
                                    throw new IOException("double");
                                 }

                                 var57 = 1057221260 ^ var57;
                                 if (var4 instanceof ItemSword != (2076899716 ^ var57)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -564671453) {
                                       var57 = 584047020 ^ var57;
                                       C214 var20 = this.f634;
                                       String var2 = qffaklbfgy(m459(), m455(), var57);
                                       return var20.isEnabled(var2);
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -564671453) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (2104377221 ^ var57)) {
                                          int var80 = 1796910465 ^ var57;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1285459425
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (156640815 ^ var57)) {
                                             var80 = 233153371 ^ var57;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 var57 = 1921197948 ^ var57;
                                 if (var4 instanceof ItemFood != (155836152 ^ var57)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1246689216) {
                                       var57 = 1873117377 ^ var57;
                                       C214 var39 = this.f634;
                                       String var44 = qffaklbfgy(m457(), m455(), var57);
                                       return var39.isEnabled(var44);
                                    }
                                    break label317;
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57)) {
                                       case 33499465:
                                          var57 ^= 589642638;
                                       case 884300422:
                                          if (var4 instanceof ItemPotion != (711779702 ^ var57)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1399270321) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1399270321) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (871092329 ^ var57));

                                                int var76 = 685147699 ^ var57;
                                                throw new IllegalAccessException("double");
                                             }

                                             var57 = 541779355 ^ var57;
                                             if (ItemPotion.isSplash(var3.getMetadata()) == (170262765 ^ var57)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1362102120) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1362102120) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (2132285597 ^ var57));

                                                   int var71 = 643438202 ^ var57;
                                                   throw new IOException("double");
                                                }

                                                var57 = 637860530 ^ var57;
                                                C214 var30 = this.f634;
                                                String var42 = qffaklbfgy(m458(), m455(), var57);
                                                if (var30.isEnabled(var42) != (740489823 ^ var57)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1628951289) {
                                                      break label318;
                                                   }

                                                   var57 = 1035250174 ^ var57;
                                                   byte var32 = (byte)(295064480 ^ var57);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1934451448) {
                                                      var57 = 808524988 ^ var57;

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57) != 20187375) {
                                                            throw null;
                                                         }

                                                         throw new IllegalAccessException();
                                                      } catch (IllegalAccessException var49) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                                            case -2127070262:
                                                               var57 = m470(var57, 1712565256);
                                                               break;
                                                            case 221935849:
                                                               var57 = 395447404 ^ var57;
                                                               break;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1314251895) {
                                                         m470(var57, 129348335);
                                                         return (boolean)var32;
                                                      }
                                                   }
                                                   break label350;
                                                }

                                                var57 = 150272913 ^ var57;
                                             } else {
                                                var57 = 787480867 ^ var57;
                                             }

                                             byte var86 = (byte)(618004942 ^ var57);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 649072241) {
                                                int var75 = 358019152 ^ var57;
                                                return (boolean)var86;
                                             }
                                             break label350;
                                          }

                                          var57 = m470(var57, 482932559);
                                          if (var4 instanceof ItemBow != (916722233 ^ var57)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1256156727) {
                                                break label317;
                                             }

                                             var57 = 1411533800 ^ var57;
                                             C214 var36 = this.f634;
                                             String var43 = qffaklbfgy(m456(), m455(), var57);
                                             if (var36.isEnabled(var43) != (1652971985 ^ var57)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 338873995) {
                                                   var57 = 1115812445 ^ var57;
                                                   byte var41 = (byte)(537373581 ^ var57);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 4021345) {
                                                      break label318;
                                                   }

                                                   var57 = 1083482800 ^ var57;

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57) != 186417527) {
                                                         throw null;
                                                      }

                                                      throw new IOException();
                                                   } catch (IOException var48) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                                         case -161740989:
                                                            var57 = 1316252727 ^ var57;
                                                            break;
                                                         case 77089251:
                                                            var57 = m470(var57, 1345119715);
                                                            break;
                                                         default:
                                                            throw new RuntimeException("Error in hash");
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -2046859527) {
                                                      int var65 = 1783201632 ^ var57;
                                                      return (boolean)var41;
                                                   }
                                                   break label316;
                                                }
                                                break label348;
                                             }

                                             var57 = 1980888234 ^ var57;
                                          } else {
                                             var57 = 573816642 ^ var57;
                                          }

                                          byte var87 = (byte)(345484667 ^ var57);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1531089960) {
                                             int var68 = 1314995908 ^ var57;
                                             return (boolean)var87;
                                          }
                                          break label316;
                                       case 447549753:
                                          break;
                                       case 1593668806:
                                       default:
                                          break label350;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -115763703) {
                                 var57 = 380691325 ^ var57;
                                 return (boolean)((byte)(697553340 ^ var57));
                              }
                              break label312;
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 823909547) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1266845817 ^ var57)) {
                              int var10000 = 1789233337 ^ var57;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -104583438 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (2118659945 ^ var57)) {
                                 var10000 = 1034353326 ^ var57;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1945662223
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1942839177 ^ var57)) {
                                    var10000 = 2108877054 ^ var57;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -115763703) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (1009417583 ^ var57));

                     int var85 = 639366409 ^ var57;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 305409056) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1231944378 ^ var57)) {
                        int var83 = 160781756 ^ var57;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 338873995 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (494261139 ^ var57)) {
                           var83 = 563116905 ^ var57;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 649072241) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1863929462 ^ var57)) {
                     int var72 = 444601378 ^ var57;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1314251895 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1432530952 ^ var57)) {
                        var72 = 1677551411 ^ var57;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1934451448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (580586177 ^ var57)) {
                           var72 = 1173909048 ^ var57;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -2046859527) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1932834768 ^ var57)) {
                  int var66 = 757631200 ^ var57;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1531089960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (708538760 ^ var57)) {
                     var66 = 1372826303 ^ var57;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1246689216) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (80178428 ^ var57)) {
               int var77 = 110616463 ^ var57;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1256156727 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1026846360 ^ var57)) {
                  var77 = 593639493 ^ var57;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 221935849 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (2003989169 ^ var57)) {
                     var77 = 378397323 ^ var57;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1628951289) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1292178223 ^ var57)) {
            int var69 = 699963974 ^ var57;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 4021345 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (756637187 ^ var57)) {
               var69 = 2087110620 ^ var57;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onSlowDownEvent(C51 var1) {
      int var11 = 1097794002;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 192417426) {
         var11 = 1209550097;
         if (!this.isUsingAllowedNoSlowItem()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1086466186) {
               return;
            }
         } else {
            label64:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                  case 196038088:
                     var11 = 154710740;
                  case 157792527:
                     C52 var6 = this.f633;
                     String var3 = qffaklbfgy(m460(), m455(), var11);
                     if (var6.is(var3) != (154710740 ^ var11)) {
                        m470(var11, 1688160654);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1237685920) {
                        var11 = 978074700 ^ var11;
                        var1.cancel();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1683721023) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1683721023) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (553629869 ^ var11));

                           int var14 = 712765191 ^ var11;
                           throw new IOException("double");
                        }

                        int var10000 = 1590916546 ^ var11;
                        return;
                     }
                  case 684288200:
                  default:
                     break label64;
                  case 2100285680:
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1237685920) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1454134561 ^ var11)) {
               int var15 = 363801015 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1832901331 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (171818387 ^ var11)) {
                  var15 = 881063695 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1086466186 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (682313860 ^ var11)) {
                     var15 = 2097697255 ^ var11;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1786009506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2103429339 ^ var11)) {
                        var15 = 1073583075 ^ var11;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 192417426) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1959028951);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onSprintEvent(C11 var1) {
      int var30;
      label163: {
         label162: {
            label177: {
               label170: {
                  var30 = 799168971;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 2098384473) {
                     var30 = 1200002089;
                     if (!this.isUsingAllowedNoSlowItem()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1010082122) {
                           return;
                        }
                        break label170;
                     }

                     label157:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                           case 64807945:
                              break;
                           case 177535113:
                              var30 = 1263866140;
                              break label157;
                           case 1557040739:
                           default:
                              break label170;
                           case 1751584711:
                              break label157;
                        }
                     }

                     C52 var8 = this.f633;
                     String var3 = qffaklbfgy(m462(), m455(), var30);
                     if (var8.is(var3) == (1263866140 ^ var30)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1520994530) {
                           break label177;
                        }

                        var30 = 796119903 ^ var30;
                        C52 var11 = this.f633;
                        String var25 = qffaklbfgy(m461(), m455(), var30);
                        if (var11.is(var25) == (1680261699 ^ var30)) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                                 case 34307143:
                                    int var32 = 276344010 ^ var30;
                                    return;
                                 case 766714913:
                                    return;
                                 case 1116274202:
                                    break;
                                 case 1496523754:
                                 default:
                                    break label163;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 557191707) {
                           break label163;
                        }

                        var30 = 1726643500 ^ var30;
                     } else {
                        label149:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                              case 32807539:
                                 var30 ^= 1234808435;
                                 break label149;
                              case 469132321:
                              default:
                                 break label177;
                              case 1788696620:
                                 break label149;
                              case 1969876265:
                           }
                        }
                     }

                     double var17 = mc.thePlayer.movementInput.moveForward;
                     double var44;
                     if (((var44 = var17 - 0.05) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1)) < (46972783 ^ var30)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 375782264) {
                           int var43 = 1854045030 ^ var30;
                           return;
                        }
                        break label177;
                     }

                     label141:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                           case 44036532:
                              var30 ^= 1142684388;
                           case 546588887:
                              break label141;
                           case 604805304:
                           default:
                              break label162;
                           case 739999967:
                        }
                     }

                     if (mc.thePlayer.isCollidedHorizontally != (1188513163 ^ var30)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 918170714) {
                           int var40 = 450570973 ^ var30;
                           return;
                        }
                     } else {
                        label169: {
                           label133:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                                 case 155275370:
                                    var30 ^= 1698700713;
                                 case 1174200798:
                                    break label133;
                                 case 1424454422:
                                 default:
                                    break label169;
                                 case 2110839976:
                              }
                           }

                           EntityPlayerSP var24 = mc.thePlayer;
                           byte var26 = (byte)(597121059 ^ var30);
                           var24.setSprinting((boolean)var26);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 482001169) {
                              int var35 = 1472804523 ^ var30;
                              return;
                           }
                           break label162;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -530351438) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1653723292 ^ var30)) {
                        int var36 = 894608243 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 918170714 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (393301201 ^ var30)) {
                           var36 = 1407696362 ^ var30;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1651908683 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (926836377 ^ var30)) {
                              var36 = 1613360687 ^ var30;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 2098384473 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (824439304 ^ var30)) {
                                 var36 = 979301909 ^ var30;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1010082122) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1675700870);

               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1520994530) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1812976375 ^ var30)) {
                  int var41 = 369766867 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 375782264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1898988320 ^ var30)) {
                     var41 = 1019296757 ^ var30;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 482001169) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1024228353 ^ var30)) {
               int var33 = 465928923 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1561103285 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (818260317 ^ var30)) {
                  var33 = 1091800213 ^ var30;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1053215639) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (659982879 ^ var30)) {
            int var10000 = 408738706 ^ var30;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 557191707 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (143924344 ^ var30)) {
               var10000 = 263841945 ^ var30;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   @Override
   public void onMoveInputEvent(C464 var1) {
      int var45 = 528305491;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -68523368) {
         label198: {
            label197: {
               label226: {
                  label213: {
                     var45 = 1743984764;
                     if (!this.isUsingAllowedNoSlowItem()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1066976227) {
                           return;
                        }
                     } else {
                        label212: {
                           var45 = 1781759214;
                           C52 var7 = this.f633;
                           String var3 = qffaklbfgy(m464(), m455(), var45);
                           if (var7.is(var3)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1369171827) {
                                 break label197;
                              }

                              var45 = 1974614198;
                              if (mc.thePlayer.isUsingItem()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1382955597) {
                                    break label212;
                                 }

                                 var45 = 813163731;
                                 if (C287.isMoving()) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -2084624743) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -2084624743) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1078480197);

                                       throw new RuntimeException("double");
                                    }

                                    var45 = 445890158;
                                    if (C31.isActived()) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -727846032) {
                                          break label212;
                                       }

                                       var45 = 1460777239;
                                       float var14 = C31.getPriority();
                                       if (var14 == 2.0F) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1198683974) {
                                             break label226;
                                          }

                                          var45 = 898201463;
                                          C416.fixStrafe(C31.getSmoothedYaw());
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1404322887) {
                                             break label213;
                                          }

                                          var45 = 55468504;
                                       } else {
                                          var45 = m470(var45, 1415565519);
                                       }
                                    } else {
                                       var45 = m470(var45, 433971126);
                                    }

                                    MovementInput var19 = mc.thePlayer.movementInput;
                                    float var35 = var19.moveForward;
                                    float var36 = var35 * 0.2F;
                                    var19.moveForward = var36;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 443748032) {
                                       break label213;
                                    }

                                    var45 ^= 1879632203;
                                    MovementInput var22 = mc.thePlayer.movementInput;
                                    float var37 = var22.moveStrafe;
                                    float var38 = var37 * 0.2F;
                                    var22.moveStrafe = var38;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1707850597) {
                                       break label198;
                                    }

                                    var45 ^= 1296285108;
                                    KeyBinding var25 = mc.gameSettings.keyBindSprint;
                                    byte var39 = (byte)(1040528678 ^ var45);
                                    var25.pressed = (boolean)var39;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -265705159) {
                                       break label212;
                                    }

                                    var45 ^= 1759430858;
                                 } else {
                                    label186:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                          case 7783393:
                                             break;
                                          case 233339695:
                                             var45 = 1457257965;
                                          case 293885351:
                                             break label186;
                                          case 874934147:
                                          default:
                                             break label198;
                                       }
                                    }
                                 }
                              } else {
                                 var45 = 1457257965;
                              }
                           } else {
                              var45 = m470(var45, 1021870339);
                           }

                           C52 var27 = this.f633;
                           String var40 = qffaklbfgy(m463(), m455(), var45);
                           if (var27.is(var40) != (1457257965 ^ var45)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1226838166) {
                                 break label213;
                              }

                              var45 ^= 554153112;
                              if (this.f636 != (2010925429 ^ var45)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1092465749) {
                                    var45 = 168718448 ^ var45;
                                    MovementInput var33 = mc.thePlayer.movementInput;
                                    byte var41 = (byte)(2110929157 ^ var45);
                                    var33.jump = (boolean)var41;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -292435925) {
                                       int var54 = 1579037496 ^ var45;
                                       return;
                                    }
                                    break label197;
                                 }
                                 break label226;
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                    case 138066318:
                                       int var49 = 1410351944 ^ var45;
                                       return;
                                    case 422576444:
                                       break;
                                    case 845876426:
                                       return;
                                    case 1362898042:
                                    default:
                                       break label213;
                                 }
                              }
                           }

                           label179:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                 case 139095328:
                                    int var48 = 1964505040 ^ var45;
                                    return;
                                 case 203200214:
                                 default:
                                    break label179;
                                 case 985332183:
                                    return;
                                 case 1233974880:
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1066976227) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1678462786 ^ var45)) {
                           int var58 = 286116617 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -265705159 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (135296387 ^ var45)) {
                              var58 = 1635803440 ^ var45;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1382955597 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1825389472 ^ var45)) {
                                 var58 = 1746836915 ^ var45;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -727846032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (859964299 ^ var45)) {
                                    var58 = 783717595 ^ var45;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1404322887) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1478228146 ^ var45)) {
                        int var55 = 1383484642 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 443748032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1263086781 ^ var45)) {
                           var55 = 994277015 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1226838166 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1104713727 ^ var45)) {
                              var55 = 1532470230 ^ var45;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1092465749) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1694545302 ^ var45)) {
                     int var50 = 1091176018 ^ var45;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1198683974 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1849416543 ^ var45)) {
                        var50 = 1877009760 ^ var45;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1369171827) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (280424375 ^ var45)) {
                  int var52 = 1854961696 ^ var45;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -292435925 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (458874074 ^ var45)) {
                     var52 = 1861624022 ^ var45;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1707850597) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (459409639 ^ var45));

         int var10000 = 844492102 ^ var45;
         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 779982952) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1531554033
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -68523368
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1973851438
         );

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var175 = 1956732647;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1526008005) {
         label1217: {
            label1218: {
               label1130: {
                  label1219: {
                     label1220: {
                        label1127: {
                           label1126: {
                              label1125: {
                                 label1124: {
                                    label1221: {
                                       label1122: {
                                          label1121: {
                                             label1231: {
                                                label1118: {
                                                   label1223: {
                                                      label1116: {
                                                         label1115: {
                                                            label1114: {
                                                               label1113: {
                                                                  label1112: {
                                                                     label1224: {
                                                                        label1110: {
                                                                           label1164: {
                                                                              var175 = 157862667;
                                                                              String var118 = this.f633.getMode();
                                                                              this.setSuffix(var118);
                                                                              label1023:
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1262901336) {
                                                                                 var175 = 630391053;
                                                                                 if (!this.isUsingAllowedNoSlowItem()) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 748161129) {
                                                                                       break label1219;
                                                                                    }

                                                                                    var175 = 178036200;
                                                                                    boolean var119 = false;
                                                                                    this.f636 = var119;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1424289600) {
                                                                                       var175 = 2145251323;
                                                                                       byte var120 = 0;
                                                                                       this.tick = var120;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -17858597) {
                                                                                          return;
                                                                                       }
                                                                                       break label1126;
                                                                                    }
                                                                                    break label1113;
                                                                                 }

                                                                                 byte var9;
                                                                                 var175 = m470(var175, 403579120);
                                                                                 String var8 = this.f633.getMode();
                                                                                 var9 = (byte)(-1033708030 ^ var175);
                                                                                 int var20 = var8.hashCode();
                                                                                 label1106:
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20 ^ var175)) {
                                                                                    case 9597288:
                                                                                       var175 = m470(var175, 572684375);
                                                                                       String var153 = qffaklbfgy(m469(), m455(), var175);
                                                                                       if (var8.equals(var153) != (532634026 ^ var175)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -33895088) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -33895088) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                   != (229562630 ^ var175)
                                                                                             );

                                                                                             int var203 = 596951263 ^ var175;
                                                                                             throw new RuntimeException("double");
                                                                                          }

                                                                                          var175 = 926865122 ^ var175;
                                                                                          var9 = (byte)(679579465 ^ var175);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1141668417) {
                                                                                             break label1110;
                                                                                          }

                                                                                          label1102:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 198104876:
                                                                                                default:
                                                                                                   break label1126;
                                                                                                case 242953498:
                                                                                                   var175 ^= 1936861064;
                                                                                                case 405476263:
                                                                                                   break label1102;
                                                                                                case 1476792364:
                                                                                             }
                                                                                          }

                                                                                          try {
                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175) != 36195591) {
                                                                                                throw null;
                                                                                             }

                                                                                             throw new RuntimeException();
                                                                                          } catch (RuntimeException var184) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var175)) {
                                                                                                case -884215784:
                                                                                                   var175 ^= 824458314;
                                                                                                   break;
                                                                                                case -543341054:
                                                                                                   var175 = m470(var175, 1941891721);
                                                                                                   break;
                                                                                                default:
                                                                                                   throw new IllegalAccessException("Error in hash");
                                                                                             }
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1114247753) {
                                                                                             break label1217;
                                                                                          }

                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 24238981:
                                                                                                   break label1106;
                                                                                                case 236296224:
                                                                                                   var175 ^= 1717471134;
                                                                                                   break label1106;
                                                                                                case 262253783:
                                                                                                default:
                                                                                                   break label1217;
                                                                                                case 1132046143:
                                                                                             }
                                                                                          }
                                                                                       } else {
                                                                                          var175 = m470(var175, 1370266749);
                                                                                          break;
                                                                                       }
                                                                                    case 32203842:
                                                                                       var175 ^= 1809127768;
                                                                                       String var156 = qffaklbfgy(m468(), m455(), var175);
                                                                                       if (var8.equals(var156) != (1447573669 ^ var175)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1304312534) {
                                                                                             break label1127;
                                                                                          }

                                                                                          var175 = 1631129283 ^ var175;
                                                                                          var9 = (byte)(930166374 ^ var175);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1148603599) {
                                                                                             break label1125;
                                                                                          }

                                                                                          label1086:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 74742574:
                                                                                                default:
                                                                                                   break label1125;
                                                                                                case 191589908:
                                                                                                   var175 ^= 440859501;
                                                                                                case 652437259:
                                                                                                   break label1086;
                                                                                                case 2135503079:
                                                                                             }
                                                                                          }

                                                                                          try {
                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175) != 127676530) {
                                                                                                throw null;
                                                                                             }

                                                                                             throw new IOException();
                                                                                          } catch (IOException var183) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var175)) {
                                                                                                case 1445191410:
                                                                                                   var175 = m470(var175, 1868644196);
                                                                                                   break;
                                                                                                case 1774086233:
                                                                                                   var175 = m470(var175, 143821233);
                                                                                                   break;
                                                                                                default:
                                                                                                   throw new IllegalAccessException("Error in hash");
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 757736913) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 757736913
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                      != (300459176 ^ var175)
                                                                                                );

                                                                                                int var200 = 2037322948 ^ var175;
                                                                                                throw new RuntimeException("double");
                                                                                             }
                                                                                          }

                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 149950605:
                                                                                                   var175 ^= 1807122797;
                                                                                                case 1043826920:
                                                                                                   break label1106;
                                                                                                case 1186074821:
                                                                                                default:
                                                                                                   break label1231;
                                                                                                case 1318486517:
                                                                                             }
                                                                                          }
                                                                                       } else {
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 120306679:
                                                                                                   var175 ^= 408681842;
                                                                                                   break label1106;
                                                                                                case 812843345:
                                                                                                   break;
                                                                                                case 1749730300:
                                                                                                default:
                                                                                                   break label1023;
                                                                                                case 2121417797:
                                                                                                   break label1106;
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    case 32439398:
                                                                                       label1051:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                             case 123751495:
                                                                                                var175 ^= 1024963463;
                                                                                             case 159730236:
                                                                                                break label1051;
                                                                                             case 1326337608:
                                                                                             default:
                                                                                                break label1124;
                                                                                             case 2032505785:
                                                                                          }
                                                                                       }

                                                                                       String var121 = qffaklbfgy(m465(), m455(), var175);
                                                                                       if (var8.equals(var121) != (9081466 ^ var175)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 72651728) {
                                                                                             break label1221;
                                                                                          }

                                                                                          var175 = 1342415560 ^ var175;
                                                                                          var9 = (byte)(1351168182 ^ var175);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -2075556462) {
                                                                                             break label1118;
                                                                                          }

                                                                                          var175 = 513471845 ^ var175;
                                                                                          break;
                                                                                       } else {
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 8514008:
                                                                                                   var175 ^= 1318672301;
                                                                                                case 841126361:
                                                                                                   break label1106;
                                                                                                case 1358656040:
                                                                                                default:
                                                                                                   break label1121;
                                                                                                case 1782014868:
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    case 43768627:
                                                                                       label1066:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                             case 123751495:
                                                                                                var175 ^= 1782673506;
                                                                                                break label1066;
                                                                                             case 183339413:
                                                                                                break;
                                                                                             case 475057796:
                                                                                             default:
                                                                                                break label1127;
                                                                                             case 1309097875:
                                                                                                break label1066;
                                                                                          }
                                                                                       }

                                                                                       String var155 = qffaklbfgy(m466(), m455(), var175);
                                                                                       if (var8.equals(var155) != (1474056607 ^ var175)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1092449030) {
                                                                                             break label1220;
                                                                                          }

                                                                                          var175 ^= 1316090042;
                                                                                          var9 = (byte)(430809383 ^ var175);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -848492248) {
                                                                                             break label1164;
                                                                                          }

                                                                                          var175 = 1019489771 ^ var175;

                                                                                          try {
                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175) != 142386598) {
                                                                                                throw null;
                                                                                             }

                                                                                             throw new IllegalAccessException();
                                                                                          } catch (IllegalAccessException var182) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var175)) {
                                                                                                case 726427249:
                                                                                                   var175 = 1973364791 ^ var175;
                                                                                                   break;
                                                                                                case 2033093088:
                                                                                                   var175 = 1607693765 ^ var175;
                                                                                                   break;
                                                                                                default:
                                                                                                   throw new IllegalAccessException("Error in hash");
                                                                                             }
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -2018170934) {
                                                                                             break label1113;
                                                                                          }

                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 178334526:
                                                                                                   break;
                                                                                                case 215846740:
                                                                                                   var175 ^= 518349102;
                                                                                                case 266113886:
                                                                                                   break label1106;
                                                                                                case 1659687416:
                                                                                                default:
                                                                                                   break label1219;
                                                                                             }
                                                                                          }
                                                                                       } else {
                                                                                          var175 ^= 433034312;
                                                                                          break;
                                                                                       }
                                                                                    case 123626787:
                                                                                       label1037:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                             case 123751495:
                                                                                                var175 ^= 603946047;
                                                                                                break label1037;
                                                                                             case 325765169:
                                                                                             default:
                                                                                                break label1220;
                                                                                             case 580992722:
                                                                                                break;
                                                                                             case 1398570745:
                                                                                                break label1037;
                                                                                          }
                                                                                       }

                                                                                       String var154 = qffaklbfgy(m467(), m455(), var175);
                                                                                       if (var8.equals(var154) != (509763010 ^ var175)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -216863216) {
                                                                                             break label1113;
                                                                                          }

                                                                                          var175 ^= 1519685770;
                                                                                          var9 = (byte)(1157025099 ^ var175);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 666266178) {
                                                                                             break label1219;
                                                                                          }

                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 94267725:
                                                                                                   var175 ^= 1682946419;
                                                                                                case 491442965:
                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)
                                                                                                         != 258437515) {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IllegalAccessException();
                                                                                                   } catch (IllegalAccessException var181) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var175)) {
                                                                                                         case -1399814128:
                                                                                                            var175 = m470(var175, 1974457251);
                                                                                                            break;
                                                                                                         case 97231321:
                                                                                                            var175 = m470(var175, 1082439322);
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new IllegalAccessException("Error in hash");
                                                                                                      }
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 32380171) {
                                                                                                      break label1113;
                                                                                                   }

                                                                                                   var175 ^= 774768502;
                                                                                                   break label1106;
                                                                                                case 976613946:
                                                                                                default:
                                                                                                   break label1164;
                                                                                                case 1781618264:
                                                                                             }
                                                                                          }
                                                                                       } else {
                                                                                          var175 ^= 1349621781;
                                                                                          break;
                                                                                       }
                                                                                    default:
                                                                                       var175 = m470(var175, 1938744362);
                                                                                 }

                                                                                 label1020:
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9 ^ var175)) {
                                                                                    case 122028355:
                                                                                       var175 ^= 1809626298;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 779848553) {
                                                                                          label995:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 155307532:
                                                                                                   var175 ^= 1971078926;
                                                                                                   break label995;
                                                                                                case 568254409:
                                                                                                default:
                                                                                                   break label1110;
                                                                                                case 1458577120:
                                                                                                   break;
                                                                                                case 1542724756:
                                                                                                   break label995;
                                                                                             }
                                                                                          }

                                                                                          try {
                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175) != 207317484) {
                                                                                                throw null;
                                                                                             }

                                                                                             throw new IllegalAccessException();
                                                                                          } catch (IllegalAccessException var176) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var175)) {
                                                                                                case -2053524710:
                                                                                                   var175 = m470(var175, 1944883853);
                                                                                                   break;
                                                                                                case -873740120:
                                                                                                   var175 = 975363579 ^ var175;
                                                                                                   break;
                                                                                                default:
                                                                                                   throw new IllegalAccessException("Error in hash");
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 452798321) {
                                                                                                while (true) {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 2033093088
                                                                                                   ) {
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                      == (812839942 ^ var175)) {
                                                                                                      int var264 = 1754204701 ^ var175;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                            == 452798321
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                            == (1617240687 ^ var175)) {
                                                                                                         var264 = 1141092166 ^ var175;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                               == 726427249
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                               == (598208450 ^ var175)) {
                                                                                                            var264 = 126124564 ^ var175;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                                  == -43188526
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                                  == (1645721724 ^ var175)) {
                                                                                                               var264 = 130048994 ^ var175;
                                                                                                               throw new IllegalAccessException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                   case 76115154:
                                                                                                      int var263 = 2096249652 ^ var175;
                                                                                                      return;
                                                                                                   case 452382466:
                                                                                                      return;
                                                                                                   case 739003150:
                                                                                                      break;
                                                                                                   case 821301856:
                                                                                                   default:
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                               != 1341611931
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                            != (1954778527 ^ var175)
                                                                                                      );

                                                                                                      int var262 = 406047141 ^ var175;
                                                                                                      throw new IOException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                       break label1164;
                                                                                    case 122028377:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                             case 57217340:
                                                                                                break;
                                                                                             case 122028355:
                                                                                                var175 ^= 103343861;
                                                                                             case 334058293:
                                                                                                break label1020;
                                                                                             case 1197976577:
                                                                                             default:
                                                                                                break label1224;
                                                                                          }
                                                                                       }
                                                                                    case 122028379:
                                                                                       var175 = 92596231 ^ var175;
                                                                                       if (var1.isPre() != (1268198864 ^ var175)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1555656322) {
                                                                                             break label1223;
                                                                                          }

                                                                                          var175 = 1765019606 ^ var175;
                                                                                          if (mc.thePlayer.isUsingItem() != (581116422 ^ var175)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 353964081) {
                                                                                                break label1113;
                                                                                             }

                                                                                             var175 ^= 1272888845;
                                                                                             int var31 = this.tick;
                                                                                             byte var122 = (byte)(1769839626 ^ var175);
                                                                                             if (var31 == var122) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1273815131) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                            != 1273815131
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                         != (1918748119 ^ var175)
                                                                                                   );

                                                                                                   int var235 = 1917378122 ^ var175;
                                                                                                   throw new IOException("double");
                                                                                                }

                                                                                                var175 = 1281723478 ^ var175;
                                                                                                if (C287.isMoving() != (622334045 ^ var175)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 683705065) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                               != 683705065
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                            != (2123710538 ^ var175)
                                                                                                      );

                                                                                                      int var234 = 13962442 ^ var175;
                                                                                                      throw new IllegalAccessException("double");
                                                                                                   }

                                                                                                   var175 = 114592743 ^ var175;
                                                                                                   if (mc.thePlayer.isCollidedHorizontally
                                                                                                      == (600611770 ^ var175)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                         != 509926865) {
                                                                                                         break label1118;
                                                                                                      }

                                                                                                      var175 = 735855913 ^ var175;
                                                                                                      if (mc.thePlayer.isSneaking() == (135323283 ^ var175)) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                            != 1082586264) {
                                                                                                            break label1115;
                                                                                                         }

                                                                                                         var175 ^= 1633521444;
                                                                                                         if (mc.gameSettings.keyBindForward.isKeyDown()
                                                                                                            != (1766674871 ^ var175)) {
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                               != 1248497083) {
                                                                                                               break label1231;
                                                                                                            }

                                                                                                            var175 ^= 1983193833;
                                                                                                            EntityPlayerSP var44 = mc.thePlayer;
                                                                                                            byte var123 = (byte)(527987551 ^ var175);
                                                                                                            var44.setSprinting((boolean)var123);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                               != -71066896) {
                                                                                                               break label1121;
                                                                                                            }

                                                                                                            var175 = 1316610082 ^ var175;
                                                                                                            int var127 = mc.thePlayer.inventory.currentItem;
                                                                                                            byte var4 = (byte)(1359057789 ^ var175);
                                                                                                            int var128 = var127 + var4;
                                                                                                            byte var157 = (byte)(1359057781 ^ var175);
                                                                                                            int var129 = var128 % var157;
                                                                                                            byte var158 = (byte)(1359057728 ^ var175);
                                                                                                            C327.selectSilent(this, var129, var158);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                               != -2012439582) {
                                                                                                               break label1118;
                                                                                                            }

                                                                                                            var175 = 674258084 ^ var175;
                                                                                                            C327.release(this);
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                               != -913408317) {
                                                                                                               do {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                                        != -913408317
                                                                                                                  ) {
                                                                                                                  }
                                                                                                               } while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                                     != (1623497830 ^ var175)
                                                                                                               );

                                                                                                               int var220 = 37444282 ^ var175;
                                                                                                               throw new RuntimeException("double");
                                                                                                            }

                                                                                                            var175 = 1775580809 ^ var175;
                                                                                                         } else {
                                                                                                            var175 = 2041161958 ^ var175;
                                                                                                         }
                                                                                                      } else {
                                                                                                         var175 = m470(var175, 418654146);
                                                                                                      }
                                                                                                   } else {
                                                                                                      var175 = 858284779 ^ var175;
                                                                                                   }
                                                                                                } else {
                                                                                                   var175 = 905767180 ^ var175;
                                                                                                }

                                                                                                int var130 = this.tick;
                                                                                                byte var159 = (byte)(283441488 ^ var175);
                                                                                                int var131 = var130 + var159;
                                                                                                this.tick = var131;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -2027435384) {
                                                                                                   break label1114;
                                                                                                }

                                                                                                var175 = 2031751842 ^ var175;

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175) != 224231640) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new RuntimeException();
                                                                                                } catch (RuntimeException var179) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var175)) {
                                                                                                      case 1341611931:
                                                                                                         var175 = 2090932006 ^ var175;
                                                                                                         break;
                                                                                                      case 1996144707:
                                                                                                         var175 = m470(var175, 2072028381);
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IOException("Error in hash");
                                                                                                   }
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1426069848) {
                                                                                                   m470(var175, 1257399055);
                                                                                                   return;
                                                                                                }
                                                                                                break label1113;
                                                                                             }

                                                                                             label975:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                   case 207828776:
                                                                                                      var175 ^= 1477092445;
                                                                                                   case 411431179:
                                                                                                      break label975;
                                                                                                   case 1200655032:
                                                                                                   default:
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                               != -320270359
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                            != (1620161155 ^ var175)
                                                                                                      );

                                                                                                      int var219 = 851831538 ^ var175;
                                                                                                      throw new RuntimeException("double");
                                                                                                   case 1836911705:
                                                                                                }
                                                                                             }
                                                                                          } else {
                                                                                             var175 = m470(var175, 332667472);
                                                                                          }
                                                                                       } else {
                                                                                          var175 = 2061505926 ^ var175;
                                                                                       }

                                                                                       byte var132 = (byte)(829896790 ^ var175);
                                                                                       this.tick = var132;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1950760271) {
                                                                                          int var238 = 1859823500 ^ var175;
                                                                                          return;
                                                                                       }
                                                                                       break label1224;
                                                                                    case 122028381:
                                                                                       var175 = m470(var175, 280994078);
                                                                                       byte var142 = (byte)(1588356297 ^ var175);
                                                                                       this.f636 = (boolean)var142;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -178051510) {
                                                                                          break label1224;
                                                                                       }

                                                                                       var175 ^= 853785355;
                                                                                       if (var1.isPre() == (1817173954 ^ var175)) {
                                                                                          int var218 = 870465560 ^ var175;
                                                                                          return;
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1652489747) {
                                                                                          break label1122;
                                                                                       }

                                                                                       var175 ^= 136961916;
                                                                                       if (mc.thePlayer.isUsingItem() == (1684406462 ^ var175)) {
                                                                                          m470(var175, 1003200356);
                                                                                          return;
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 590349811) {
                                                                                          break label1113;
                                                                                       }

                                                                                       var175 = 1941460948 ^ var175;
                                                                                       float var85 = mc.thePlayer.rotationYaw;
                                                                                       float var144 = C416.getForwardValue();
                                                                                       float var167 = C416.getLeftValue();
                                                                                       float var171 = C416.adjustYaw(var85, var144, var167);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1091388592) {
                                                                                          break label1223;
                                                                                       }

                                                                                       label1159: {
                                                                                          var175 = 1195124149 ^ var175;
                                                                                          if (mc.gameSettings.keyBindJump.isKeyDown() != (1357017823 ^ var175)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -2028759302) {
                                                                                                break label1116;
                                                                                             }

                                                                                             var175 ^= 1681894373;
                                                                                             if (mc.thePlayer.onGround != (886954298 ^ var175)) {
                                                                                                var175 ^= 1704424740;
                                                                                                break label1159;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1494300207) {
                                                                                                break label1124;
                                                                                             }

                                                                                             var175 ^= 90440185;
                                                                                          } else {
                                                                                             label1014:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                   case 213315186:
                                                                                                      var175 ^= 1633397276;
                                                                                                      break label1014;
                                                                                                   case 794904013:
                                                                                                      break;
                                                                                                   case 888959470:
                                                                                                      break label1014;
                                                                                                   case 1631954660:
                                                                                                   default:
                                                                                                      break label1221;
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          var171 -= 45.0F;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1915828711) {
                                                                                             break label1115;
                                                                                          }

                                                                                          var175 ^= 1953209038;
                                                                                          byte var146 = (byte)(1171407372 ^ var175);
                                                                                          this.f636 = (boolean)var146;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 781324394) {
                                                                                             break label1224;
                                                                                          }

                                                                                          var175 ^= 345566739;
                                                                                       }

                                                                                       float var172 = MathHelper.wrapAngleTo180_float(var171);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1974116110) {
                                                                                          break label1112;
                                                                                       }

                                                                                       var175 ^= 550496997;
                                                                                       float var149 = mc.thePlayer.rotationPitch;
                                                                                       C36.Request var100 = C36.request(var172, var149);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1943390245) {
                                                                                          break label1164;
                                                                                       }

                                                                                       var175 = 665293860 ^ var175;
                                                                                       C36.Request var101 = var100.owner(this);
                                                                                       byte var151 = (byte)(1445122781 ^ var175);
                                                                                       C36.Request var102 = var101.priority(var151);
                                                                                       C36.Request var103 = var102.speed(180.0F);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1323919622) {
                                                                                          break label1118;
                                                                                       }

                                                                                       var175 = 567198001 ^ var175;
                                                                                       C36.submit(var103);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1084186765) {
                                                                                          break label1231;
                                                                                       }

                                                                                       var175 ^= 1074687584;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1089213327) {
                                                                                          break label1113;
                                                                                       }

                                                                                       var175 = m470(var175, 241287355);

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175) != 258934549) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new RuntimeException();
                                                                                       } catch (RuntimeException var180) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var175)) {
                                                                                             case -870454871:
                                                                                                var175 = 1389173559 ^ var175;
                                                                                                break;
                                                                                             case 1438291993:
                                                                                                var175 = 1106900225 ^ var175;
                                                                                                break;
                                                                                             default:
                                                                                                throw new IllegalAccessException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1517629459) {
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 266865389:
                                                                                                   int var217 = 887306712 ^ var175;
                                                                                                   return;
                                                                                                case 1484746513:
                                                                                                   return;
                                                                                                case 2099859822:
                                                                                                default:
                                                                                                   break label1130;
                                                                                                case 2130623734:
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                       break label1023;
                                                                                    case 122028383:
                                                                                       var175 = 664133034 ^ var175;
                                                                                       if (var1.isPre() != (1770395773 ^ var175)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1278264299) {
                                                                                             while (true) {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 865550376) {
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                   == (1801451845 ^ var175)) {
                                                                                                   int var209 = 1116480405 ^ var175;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1278264299
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                         == (1295750428 ^ var175)) {
                                                                                                      var209 = 325816144 ^ var175;
                                                                                                      throw new IOException("double");
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          var175 = 2067902044 ^ var175;
                                                                                          if (mc.thePlayer.isUsingItem() != (315078177 ^ var175)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1774341880) {
                                                                                                while (true) {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1083305091
                                                                                                   ) {
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                      == (1768264447 ^ var175)) {
                                                                                                      int var207 = 454917860 ^ var175;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                            == -1774341880
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                            == (972288809 ^ var175)) {
                                                                                                         var207 = 1369877799 ^ var175;
                                                                                                         throw new RuntimeException("double");
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             var175 = 731064614 ^ var175;
                                                                                             int var10 = mc.thePlayer.inventory.currentItem;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -895158215) {
                                                                                                break label1121;
                                                                                             }

                                                                                             var175 = 275580920 ^ var175;
                                                                                             byte var160 = (byte)(691640567 ^ var175);
                                                                                             int var134 = var10 % var160;
                                                                                             byte var161 = (byte)(691640574 ^ var175);
                                                                                             int var135 = var134 + var161;
                                                                                             byte var162 = (byte)(691640515 ^ var175);
                                                                                             C327.selectSilent(this, var135, var162);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1238157305) {
                                                                                                break label1118;
                                                                                             }

                                                                                             var175 = 891872298 ^ var175;
                                                                                             byte var163 = (byte)(470908114 ^ var175);
                                                                                             int var137 = var10 % var163;
                                                                                             byte var164 = (byte)(470908119 ^ var175);
                                                                                             int var138 = var137 + var164;
                                                                                             byte var165 = (byte)(470908137 ^ var175);
                                                                                             C327.selectSilent(this, var138, var165);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -527702360) {
                                                                                                break label1221;
                                                                                             }

                                                                                             var175 = 591430960 ^ var175;
                                                                                             C327.release(this);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -91238615) {
                                                                                                break label1125;
                                                                                             }

                                                                                             var175 = 2003491527 ^ var175;
                                                                                          } else {
                                                                                             var175 = 1526502659 ^ var175;
                                                                                          }
                                                                                       } else {
                                                                                          var175 = m470(var175, 566049631);
                                                                                       }
                                                                                       break;
                                                                                    default:
                                                                                       m470(var175, 297687565);
                                                                                       return;
                                                                                 }

                                                                                 if (mc.thePlayer.isUsingItem() == (1211835170 ^ var175)) {
                                                                                    m470(var175, 395754744);
                                                                                    return;
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1104746770) {
                                                                                    var175 = 931360900 ^ var175;
                                                                                    int var69 = mc.thePlayer.ticksExisted;
                                                                                    byte var139 = (byte)(2142786469 ^ var175);
                                                                                    if (var69 % var139 == (2142786470 ^ var175)) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -37577421) {
                                                                                          var175 = 769409331 ^ var175;
                                                                                          NetHandlerPlayClient var73 = mc.thePlayer.sendQueue;
                                                                                          C07PacketPlayerDigging.Action var5 = C07PacketPlayerDigging.Action.RELEASE_USE_ITEM;
                                                                                          BlockPos var6 = BlockPos.ORIGIN;
                                                                                          EnumFacing var7 = EnumFacing.DOWN;
                                                                                          C07PacketPlayerDigging var140 = new C07PacketPlayerDigging(
                                                                                             var5, var6, var7
                                                                                          );
                                                                                          var73.addToSendQueue(var140);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1826581334) {
                                                                                             label921:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                   case 262256228:
                                                                                                      var175 ^= 1410792080;
                                                                                                   case 764787022:
                                                                                                      break label921;
                                                                                                   case 847346220:
                                                                                                      break;
                                                                                                   case 1866869671:
                                                                                                   default:
                                                                                                      break label1116;
                                                                                                }
                                                                                             }

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175) != 101433334) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new RuntimeException();
                                                                                             } catch (RuntimeException var177) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var175)) {
                                                                                                   case 865550376:
                                                                                                      var175 ^= 1056130071;
                                                                                                      break;
                                                                                                   case 1083305091:
                                                                                                      var175 = m470(var175, 1351848322);
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new IllegalAccessException("Error in hash");
                                                                                                }
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1005756271) {
                                                                                                break label1218;
                                                                                             }

                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                   case 125879633:
                                                                                                      break;
                                                                                                   case 226166243:
                                                                                                      int var256 = 1730950088 ^ var175;
                                                                                                      return;
                                                                                                   case 1488401153:
                                                                                                      return;
                                                                                                   case 2100074542:
                                                                                                   default:
                                                                                                      break label1122;
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                          break label1115;
                                                                                       }
                                                                                       break label1114;
                                                                                    }

                                                                                    var175 = 195856116 ^ var175;
                                                                                    NetHandlerPlayClient var76 = mc.thePlayer.sendQueue;
                                                                                    ItemStack var170 = mc.thePlayer.getHeldItem();
                                                                                    C08PacketPlayerBlockPlacement var141 = new C08PacketPlayerBlockPlacement(
                                                                                       var170
                                                                                    );
                                                                                    var76.addToSendQueue(var141);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1599690093) {
                                                                                       var175 = m470(var175, 1228021596);

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175) != 108730973) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IOException();
                                                                                       } catch (IOException var178) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var175)) {
                                                                                             case -526400358:
                                                                                                var175 = 1001095305 ^ var175;
                                                                                                break;
                                                                                             case -382316431:
                                                                                                var175 = m470(var175, 1520349716);
                                                                                                break;
                                                                                             default:
                                                                                                throw new IllegalAccessException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1036239059) {
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var175)) {
                                                                                                case 29461690:
                                                                                                   break;
                                                                                                case 150277898:
                                                                                                   int var246 = 940959680 ^ var175;
                                                                                                   return;
                                                                                                case 545247835:
                                                                                                default:
                                                                                                   break label1218;
                                                                                                case 2111507379:
                                                                                                   return;
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                       break label1130;
                                                                                    }
                                                                                    break label1113;
                                                                                 }
                                                                                 break label1112;
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1517629459) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1280058950 ^ var175)) {
                                                                                    int var215 = 1214574476 ^ var175;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1262901336
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (641688273 ^ var175)) {
                                                                                       var215 = 909951820 ^ var175;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -848492248) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1890433677 ^ var175)) {
                                                                                 int var258 = 603382837 ^ var175;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 779848553
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (248852592 ^ var175)) {
                                                                                    var258 = 551670566 ^ var175;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1943390245
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (935134028 ^ var175)) {
                                                                                       var258 = 1711233128 ^ var175;
                                                                                       throw new RuntimeException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1141668417) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != (698877304 ^ var175));

                                                                        int var261 = 987718350 ^ var175;
                                                                        throw new RuntimeException("double");
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1774086233) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1765308282 ^ var175)) {
                                                                           int var239 = 747760331 ^ var175;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 781324394
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (2057532015 ^ var175)) {
                                                                              var239 = 643712516 ^ var175;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -178051510
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1605221126 ^ var175)) {
                                                                                 var239 = 1426376144 ^ var175;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1950760271
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (949088365 ^ var175)) {
                                                                                    var239 = 88374256 ^ var175;
                                                                                    throw new RuntimeException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1104746770) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1364155994 ^ var175)) {
                                                                        int var243 = 1975345 ^ var175;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1974116110
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (962765409 ^ var175)) {
                                                                           var243 = 764146154 ^ var175;
                                                                           throw new IOException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 590349811) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (2111015540 ^ var175)) {
                                                                     int var268 = 1584953591 ^ var175;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -216863216
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (2055100339 ^ var175)) {
                                                                        var268 = 700991112 ^ var175;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 32380171
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (799996903 ^ var175)) {
                                                                           var268 = 1718487910 ^ var175;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -2018170934
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1830999630 ^ var175)) {
                                                                              var268 = 1938260040 ^ var175;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1089213327
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (788241804 ^ var175)) {
                                                                                 var268 = 575408404 ^ var175;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 353964081
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1477500435 ^ var175)) {
                                                                                    var268 = 465570152 ^ var175;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1599690093
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (741868013 ^ var175)) {
                                                                                       var268 = 781728103 ^ var175;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1399814128
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (2033487163 ^ var175)
                                                                                          )
                                                                                        {
                                                                                          var268 = 585336825 ^ var175;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1424289600
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                == (710250892 ^ var175)) {
                                                                                             var268 = 663964717 ^ var175;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1426069848
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175)
                                                                                                   == (900557628 ^ var175)) {
                                                                                                var268 = 1511460577 ^ var175;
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

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -382316431) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1423413903 ^ var175)) {
                                                                  int var247 = 51342952 ^ var175;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1438291993
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (621428084 ^ var175)) {
                                                                     var247 = 64136812 ^ var175;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -37577421
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (651708659 ^ var175)) {
                                                                        var247 = 1742061143 ^ var175;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -2027435384
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (699955986 ^ var175)) {
                                                                           var247 = 1161643668 ^ var175;
                                                                           throw new IllegalAccessException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1915828711) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (979342924 ^ var175)) {
                                                               int var251 = 1504549306 ^ var175;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1826581334
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (48246037 ^ var175)) {
                                                                  var251 = 96120586 ^ var175;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1082586264
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (282443576 ^ var175)) {
                                                                     var251 = 449675202 ^ var175;
                                                                     throw new IllegalAccessException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -2028759302) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != (1919684349 ^ var175));

                                                      int var254 = 1854952320 ^ var175;
                                                      throw new IllegalAccessException("double");
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1091388592) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1993614514 ^ var175)) {
                                                         int var236 = 603171493 ^ var175;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1555656322
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1177364988 ^ var175)) {
                                                            var236 = 1992634129 ^ var175;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 509926865) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1496012521 ^ var175)) {
                                                      int var227 = 1286129617 ^ var175;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1323919622
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1091178667 ^ var175)) {
                                                         var227 = 2037901522 ^ var175;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -2012439582
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1405198799 ^ var175)) {
                                                            var227 = 1777264416 ^ var175;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -526400358
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1261601635 ^ var175)) {
                                                               var227 = 1211544234 ^ var175;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1238157305
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1101954074 ^ var175)) {
                                                                  var227 = 1124876700 ^ var175;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1996144707
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (596732706 ^ var175)) {
                                                                     var227 = 75209329 ^ var175;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -2075556462
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1112423717 ^ var175)) {
                                                                        var227 = 302486610 ^ var175;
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

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -884215784) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1283591436 ^ var175)) {
                                                   int var223 = 1386593105 ^ var175;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1084186765
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (219173428 ^ var175)) {
                                                      var223 = 2121153590 ^ var175;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -873740120
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (592561452 ^ var175)) {
                                                         var223 = 1540840886 ^ var175;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1248497083
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1918436055 ^ var175)) {
                                                            var223 = 1443788645 ^ var175;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -895158215) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1898343949 ^ var175)) {
                                                int var221 = 1990454814 ^ var175;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -71066896
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1901570527 ^ var175)) {
                                                   var221 = 1417790124 ^ var175;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1652489747) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != (1571236451 ^ var175));

                                       int var255 = 432086038 ^ var175;
                                       throw new IOException("double");
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -527702360) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (828793014 ^ var175)) {
                                          int var213 = 2038845832 ^ var175;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 72651728
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1219698329 ^ var175)) {
                                             var213 = 1557608732 ^ var175;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1889414842) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (224286635 ^ var175)) {
                                       int var211 = 1854945258 ^ var175;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -1494300207
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (602390540 ^ var175)) {
                                          var211 = 898813457 ^ var175;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1148603599) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1032902288 ^ var175)) {
                                    int var204 = 1644996840 ^ var175;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -91238615
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (161123321 ^ var175)) {
                                       var204 = 1680796542 ^ var175;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 2015636515
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1332385372 ^ var175)) {
                                          var204 = 761865051 ^ var175;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -2053524710) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (826155802 ^ var175)) {
                                 int var278 = 1568627886 ^ var175;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -543341054
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (2122346394 ^ var175)) {
                                    var278 = 1904391787 ^ var175;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == -17858597
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (1819517857 ^ var175)) {
                                       var278 = 29648114 ^ var175;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1304312534) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != (1043519950 ^ var175));

                        int var201 = 1983897748 ^ var175;
                        throw new IOException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1092449030) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != (488938797 ^ var175));

                     int var10000 = 901345058 ^ var175;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 748161129) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (2092089751 ^ var175)) {
                        int var281 = 517801930 ^ var175;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 666266178 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (634226807 ^ var175)) {
                           var281 = 356646856 ^ var175;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == 1445191410 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) == (429850166 ^ var175)) {
                              var281 = 2145583465 ^ var175;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1036239059) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != (2101382440 ^ var175));

               int var245 = 702189539 ^ var175;
               throw new IOException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1005756271) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != (251736506 ^ var175));

            int var257 = 2110287605 ^ var175;
            throw new IOException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1114247753) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != (793215307 ^ var175));

         int var202 = 1716582695 ^ var175;
         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != -1526008005) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var175) != 1249325979);

         throw new IllegalAccessException("double");
      }
   }

   static {
      f639[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f639[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f639[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f639[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f639[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f639[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f639[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f639[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f639[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f639[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f639[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f639[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f639[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f639[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f639[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f639[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f639[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f639[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f639[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-6128292693156677050L).nextInt();
      f637 = -207355964 ^ var3;
   }

   public static String qffaklbfgy(byte[] var0, byte[] var1, int var2) {
      byte[] var7 = Integer.toString(var2).getBytes();
      int var8 = 0;

      while (true) {
         int var16 = var0.length;
         if (var8 >= var16) {
            Charset var30 = StandardCharsets.UTF_16;
            return new String(var0, var30);
         }

         byte var19 = var0[var8];
         int var34 = var7.length;
         int var31 = var8 % var34;
         byte var27 = var7[var31];
         byte var21 = (byte)(var19 ^ var27);
         var0[var8] = var21;
         byte var22 = var0[var8];
         int var36 = var1.length;
         int var33 = var8 % var36;
         byte var29 = var1[var33];
         byte var24 = (byte)(var22 ^ var29);
         var0[var8] = var24;
         var8++;
      }
   }

   private static byte[] m455() {
      return new byte[]{
         44,
         41,
         63,
         21,
         27,
         86,
         39,
         126,
         48,
         104,
         83,
         90,
         5,
         6,
         57,
         1,
         76,
         38,
         66,
         34,
         116,
         126,
         109,
         36,
         28,
         70,
         30,
         23,
         101,
         64,
         23,
         54,
         28,
         3,
         78,
         55,
         60,
         7,
         62,
         68,
         93,
         30,
         72,
         89,
         9,
         11,
         61,
         112,
         52,
         121,
         23,
         115,
         75,
         70,
         97,
         36,
         104,
         41,
         33,
         68,
         108,
         8,
         72,
         18,
         125
      };
   }

   private static byte[] m456() {
      return new byte[]{-29, -32, 10, 101, 34, 14, 22, 48};
   }

   private static byte[] m457() {
      return new byte[]{-29, -31, 13, 101, 44, 15, 17, 39, 4, 53};
   }

   private static byte[] m458() {
      return new byte[]{-27, -30, 15, 113, 35, 0, 31, 56, 3, 54, 103, 5, 49, 80};
   }

   private static byte[] m459() {
      return new byte[]{-29, -30, 6, 117, 46, 17, 31, 32, 3, 44, 98, 10};
   }

   private static byte[] m460() {
      return new byte[]{
         -29,
         -29,
         11,
         117,
         42,
         7,
         16,
         62,
         0,
         58,
         102,
         6,
         50,
         83,
         9,
         89,
         120,
         113,
         115,
         55,
         64,
         25,
         92,
         102,
         43,
         23,
         46,
         66,
         80,
         29,
         32,
         100,
         44,
         64,
         122,
         110,
         13,
         93,
         10,
         29
      };
   }

   private static byte[] m461() {
      return new byte[]{-29, -32, 7, 114, 41, 1, 22, 60, 9, 50, 98, 4, 61, 82, 11, 88, 125, 119, 123, 41};
   }

   private static byte[] m462() {
      return new byte[]{
         -29,
         -28,
         9,
         113,
         35,
         1,
         17,
         59,
         4,
         59,
         98,
         0,
         51,
         81,
         1,
         88,
         122,
         112,
         118,
         50,
         69,
         28,
         91,
         101,
         36,
         21,
         40,
         66,
         81,
         25,
         38,
         103,
         42,
         68,
         118,
         104,
         10,
         89,
         10,
         26
      };
   }

   private static byte[] m463() {
      return new byte[]{-29, -30, 10, 117, 41, 2, 16, 51, 6, 62, 98, 6, 48, 85, 11, 91, 123, 120, 116, 37};
   }

   private static byte[] m464() {
      return new byte[]{-29, -31, 7, 115, 44, 2, 30, 56, 1, 63, 98, 5, 61, 83, 14, 91, 117, 115, 115, 36};
   }

   private static byte[] m465() {
      return new byte[]{-21, -26, 7, 115, 47, 1, 17, 51, 0, 51, 98, 6, 51, 84, 0, 94, 116, 112};
   }

   private static byte[] m466() {
      return new byte[]{-29, -30, 8, 102, 43, 17, 17, 33, 0, 50, 98, 92, 50, 1, 9, 2, 122, 36};
   }

   private static byte[] m467() {
      return new byte[]{-25, -26, 6, 108, 45, 38, 23, 31};
   }

   private static byte[] m468() {
      return new byte[]{
         -29,
         -30,
         11,
         117,
         46,
         0,
         20,
         60,
         6,
         50,
         98,
         6,
         49,
         85,
         12,
         89,
         127,
         119,
         116,
         59,
         69,
         26,
         89,
         97,
         41,
         20,
         45,
         69,
         83,
         16,
         38,
         97,
         40,
         64,
         123,
         105,
         15,
         94,
         8,
         19
      };
   }

   private static byte[] m469() {
      return new byte[]{-25, -27, 13, 116, 40, 3, 23, 56, 6, 62, 96, 0, 51, 81, 13, 94, 126, 119, 119, 35};
   }

   private static int m470(int var0, int var1) {
      return var1 ^ var0;
   }
}
