package a.modules.impl.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C361 extends C72 {
   private final C60 f2222;
   private EnumFacing f2223;
   private BlockPos f2224;
   private boolean f2225;
   private float f2226;
   private static int f2227;
   private transient int f2228;
   private static byte[] f2229 = m2223();
   private static String[] f2230 = new String[19];

   public C361() {
      int var24 = 1810016284;
      C16 var3 = C16.PLAYER;
      super("SpeedMine", var3, "mines blocks faster");
      m2224(var24, 1694380081);
      var24 = 253532205;
      this.f2228 = 2101554068 ^ f2227;
      var24 = m2224(var24, 694879250);
      var24 = 1423882454 ^ var24;
      C60 var15 = new C60("Speed", 1.4, 3.0, 1.0, 0.1);
      this.f2222 = var15;
      var24 = 295224636 ^ var24;
      C41[] var17 = new C41[1];
      C60 var21 = this.f2222;
      var17[0] = var21;
      this.addSettings(var17);
      int var10000 = 1198856312 ^ var24;
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var69 = 439378537;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -779939000) {
         var69 = 2063230401;
         if (!var1.isPre()) {
            m2224(var69, 152662797);
         } else {
            label392: {
               label349: {
                  label348: {
                     label393: {
                        label346: {
                           label345: {
                              label344: {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -674025973) {
                                    var69 = 47533475;
                                    PlayerControllerMP var12 = mc.playerController;
                                    byte var3 = 0;
                                    var12.blockHitDelay = var3;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 380267800) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 380267800) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1289193833);

                                       throw new RuntimeException("double");
                                    }

                                    var69 = 870533755;
                                    if (this.f2224 == null) {
                                       m2224(var69, 1073765559);
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1625664551) {
                                       break label344;
                                    }

                                    var69 = 82536522;
                                    if (!this.f2225) {
                                       m2224(var69, 1997045382);
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 660292176) {
                                       var69 = 288888159;
                                       WorldClient var18 = mc.theWorld;
                                       BlockPos var36 = this.f2224;
                                       IBlockState var8 = var18.getBlockState(var36);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1983862024) {
                                          break label345;
                                       }

                                       var69 = 718317926;
                                       if (var8 != null) {
                                          var69 = 2055216195;

                                          try {
                                             double var38 = this.f2226;
                                             Block var50 = var8.getBlock();
                                             EntityPlayerSP var59 = mc.thePlayer;
                                             double var52 = var50.getPlayerRelativeBlockHardness(var59);
                                             double var64 = this.f2222.getValue();
                                             double var54 = var52 * var64;
                                             float var42 = (float)(var38 + var54);
                                             this.f2226 = var42;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -738139621) {
                                                break label346;
                                             }
                                          } catch (Exception var73) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var69)) {
                                                case -738139621:
                                                   var69 = 908927159 ^ var69;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1701439394) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1701439394) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (94889294 ^ var69));

                                                      int var85 = 497297235 ^ var69;
                                                      throw new IllegalAccessException("double");
                                                   }

                                                   var69 = 1198979195 ^ var69;
                                                   var73.printStackTrace();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1591616632) {
                                                      int var84 = 673888320 ^ var69;
                                                      return;
                                                   }
                                                   break label345;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }
                                          }

                                          var69 = 1380565689;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1840376374) {
                                             label325:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69)) {
                                                   case 258915087:
                                                      var69 = 1556730551;
                                                      break label325;
                                                   case 478828532:
                                                      break;
                                                   case 1227370873:
                                                      break label325;
                                                   case 1685076643:
                                                   default:
                                                      break label393;
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69) != 63394955) {
                                                   throw null;
                                                }

                                                throw new RuntimeException();
                                             } catch (RuntimeException var71) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var69)) {
                                                   case -1475039710:
                                                      var69 = m2224(var69, 968522043);
                                                      break;
                                                   case -431057478:
                                                      var69 ^= 812727880;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1707567099) {
                                                break label393;
                                             }

                                             var69 = 525086056 ^ var69;
                                             float var23 = this.f2226;
                                             float var110;
                                             if (((var110 = var23 - 1.0F) == 0.0F ? 0 : (var110 < 0.0F ? -1 : 1)) < (1945420183 ^ var69)) {
                                                m2224(var69, 1562459);
                                                return;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1616507717) {
                                                break label348;
                                             }

                                             var69 = 770023347 ^ var69;

                                             try {
                                                WorldClient var26 = mc.theWorld;
                                                BlockPos var45 = this.f2224;
                                                IBlockState var48 = Blocks.air.getDefaultState();
                                                byte var56 = (byte)(1578196527 ^ var69);
                                                var26.setBlockState(var45, var48, var56);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -259329758) {
                                                   break label349;
                                                }
                                             } catch (Exception var72) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var69)) {
                                                   case -259329758:
                                                      var69 = 1075590686 ^ var69;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -261406256) {
                                                         var69 = 578791274 ^ var69;
                                                         var72.printStackTrace();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -476677503) {
                                                            int var87 = 1737978457 ^ var69;
                                                            return;
                                                         }

                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -476677503) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (574470448 ^ var69));

                                                         int var86 = 1513499723 ^ var69;
                                                         throw new RuntimeException("double");
                                                      }
                                                      break label348;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }

                                             var69 = 986744313 ^ var69;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 638508779) {
                                                break label392;
                                             }

                                             label317:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69)) {
                                                   case 54000957:
                                                      var69 ^= 2076182821;
                                                      break label317;
                                                   case 1521982537:
                                                   default:
                                                      break label346;
                                                   case 1769966716:
                                                      break;
                                                   case 1901168456:
                                                      break label317;
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69) != 202610625) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var70) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var69)) {
                                                   case -1443122373:
                                                      var69 ^= 372891028;
                                                      break;
                                                   case -133261376:
                                                      var69 = m2224(var69, 2080864523);
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 406151067) {
                                                break label392;
                                             }

                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69)) {
                                                   case 28526512:
                                                      break;
                                                   case 266112544:
                                                      var69 ^= 1020621790;
                                                   case 153165303:
                                                      C07PacketPlayerDigging.Action var49 = C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
                                                      BlockPos var58 = this.f2224;
                                                      EnumFacing var61 = this.f2223;
                                                      C07PacketPlayerDigging var30 = new C07PacketPlayerDigging(var49, var58, var61);
                                                      C73.sendPacketNoEvent(var30);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -23150230) {
                                                         var69 ^= 1472337432;
                                                         this.f2226 = 0.0F;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1083077032) {
                                                            var69 ^= 448526133;
                                                            byte var47 = (byte)(313145600 ^ var69);
                                                            this.f2225 = (boolean)var47;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1789802496) {
                                                               int var89 = 1632186316 ^ var69;
                                                               return;
                                                            }
                                                         }
                                                         break label392;
                                                      }
                                                      break label348;
                                                   case 1691119508:
                                                   default:
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -133261376) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (1054467839 ^ var69));

                                                      int var88 = 1659072610 ^ var69;
                                                      throw new IOException("double");
                                                }
                                             }
                                          }
                                          break label344;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1451576113) {
                                          return;
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1451576113) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1891349094 ^ var69)) {
                                       int var10000 = 1917796067 ^ var69;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -674025973
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (2139644084 ^ var69)) {
                                          var10000 = 1262012013 ^ var69;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 660292176
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (678035607 ^ var69)) {
                                             var10000 = 957119324 ^ var69;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1625664551) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (243595894 ^ var69)) {
                                    int var107 = 44347523 ^ var69;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1475039710
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (746000181 ^ var69)) {
                                       var107 = 1548921105 ^ var69;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1840376374
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (14501874 ^ var69)) {
                                          var107 = 419910535 ^ var69;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1983862024) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (504783180 ^ var69)) {
                                 int var104 = 1720474355 ^ var69;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1591616632 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1062865734 ^ var69)
                                    )
                                  {
                                    var104 = 313165968 ^ var69;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1625770397
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1278365958 ^ var69)) {
                                       var104 = 1210126573 ^ var69;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -738139621) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (660647085 ^ var69));

                        int var103 = 2116667268 ^ var69;
                        throw new IllegalAccessException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1707567099) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1779448568 ^ var69)) {
                           int var101 = 314437526 ^ var69;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -431057478 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1660203202 ^ var69)) {
                              var101 = 624134692 ^ var69;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -23150230) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1709643387 ^ var69)) {
                        int var97 = 387524372 ^ var69;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1984532256 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (2113589072 ^ var69)) {
                           var97 = 233076476 ^ var69;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1616507717 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1162128626 ^ var69)) {
                              var97 = 77076626 ^ var69;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -261406256 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (206602190 ^ var69)) {
                                 var97 = 1462563089 ^ var69;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -259329758) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (491189625 ^ var69));

               int var96 = 436294103 ^ var69;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 638508779) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (867584017 ^ var69)) {
                  int var90 = 767512634 ^ var69;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1083077032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (979625591 ^ var69)) {
                     var90 = 444527259 ^ var69;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1789802496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (343143483 ^ var69)) {
                        var90 = 1175387656 ^ var69;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 529262201 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (197667699 ^ var69)) {
                           var90 = 1361216175 ^ var69;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 406151067 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1361797593 ^ var69)) {
                              var90 = 1541403587 ^ var69;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -550639542 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (101966998 ^ var69)) {
                                 var90 = 617900922 ^ var69;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -779939000) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1870940246);

         throw new IOException("double");
      }
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var45;
      label374: {
         label373: {
            label411: {
               label421: {
                  label369: {
                     label368: {
                        var45 = 1526060110;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -676421006) {
                           var45 = 361437;
                           if (!(var1.getPacket() instanceof C07PacketPlayerDigging)) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                    case 338842:
                                    case 305212909:
                                       return;
                                    case 690916508:
                                       break;
                                    case 885725707:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 535581833) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 685161724);

                                       throw new IOException("double");
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 2891496) {
                              break label368;
                           }

                           var45 = 846398241;
                           C07PacketPlayerDigging var5 = (C07PacketPlayerDigging)var1.getPacket();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1818748663) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1818748663) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1506426888);

                              throw new IllegalAccessException("double");
                           }

                           var45 = 3106249;
                           C07PacketPlayerDigging.Action var12 = var5.getStatus();
                           C07PacketPlayerDigging.Action var3 = C07PacketPlayerDigging.Action.START_DESTROY_BLOCK;
                           if (var12 == var3) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 24849992) {
                                 var45 = 691761896;
                                 boolean var30 = true;
                                 this.f2225 = var30;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1239127873) {
                                    break label374;
                                 }

                                 var45 = 1792374795;
                                 BlockPos var32 = var5.getPosition();
                                 this.f2224 = var32;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1454096475) {
                                    break label374;
                                 }

                                 var45 = 1480244223;
                                 EnumFacing var34 = var5.getFacing();
                                 this.f2223 = var34;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1042948102) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1042948102) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1252649011);

                                    throw new IOException("double");
                                 }

                                 var45 = 1627287301;
                                 this.f2226 = 0.0F;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 133396523) {
                                    label313:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                          case 200054759:
                                             var45 = 450733414;
                                          case 1520054058:
                                             break label313;
                                          case 1574141627:
                                             break;
                                          case 1606231448:
                                          default:
                                             break label411;
                                       }
                                    }

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 67988136) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var40) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                                          case -1286055383:
                                             var45 ^= 1398240097;
                                             break;
                                          case -689099984:
                                             var45 ^= 2145508674;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 702791971) {
                                       m2224(var45, 1187115701);
                                       return;
                                    }
                                 }
                                 break label368;
                              }
                           } else {
                              label363:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                    case 2912067:
                                       var45 = 1760315367;
                                    case 116399393:
                                       break label363;
                                    case 1038673286:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1115038433) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1307728498);

                                       throw new RuntimeException("double");
                                    case 1702377007:
                                 }
                              }

                              C07PacketPlayerDigging.Action var14 = var5.getStatus();
                              C07PacketPlayerDigging.Action var24 = C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK;
                              byte var19;
                              if (var14 == var24) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1197621051) {
                                    break label373;
                                 }

                                 var45 = 1569541105 ^ var45;
                                 var19 = (byte)(895552535 ^ var45);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1425514319) {
                                    break label368;
                                 }

                                 label354:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                       case 124531211:
                                          var45 ^= 1359404728;
                                       case 1856791010:
                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 42552406) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var42) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                                                case 591304051:
                                                   var45 ^= 1829720190;
                                                   break;
                                                case 1115038433:
                                                   var45 ^= 556156556;
                                                   break;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1262753408) {
                                             break label368;
                                          }

                                          var45 = m2224(var45, 607955711);
                                          break label354;
                                       case 1000527245:
                                          break;
                                       case 1503980034:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1392926552) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (513529293 ^ var45));

                                          int var53 = 400013177 ^ var45;
                                          throw new IOException("double");
                                    }
                                 }
                              } else {
                                 var45 = m2224(var45, 533084894);
                                 var19 = (byte)(1999273273 ^ var45);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1185682997) {
                                    break label369;
                                 }

                                 var45 = 1518228758 ^ var45;
                              }

                              C07PacketPlayerDigging.Action var26 = var5.getStatus();
                              C07PacketPlayerDigging.Action var4 = C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
                              byte var36;
                              if (var26 == var4) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1788952953) {
                                    break label373;
                                 }

                                 var45 = 712140303 ^ var45;
                                 var36 = (byte)(119950881 ^ var45);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 959607040) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 959607040) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1583498309 ^ var45));

                                    int var54 = 1766754228 ^ var45;
                                    throw new RuntimeException("double");
                                 }

                                 var45 = 314145333 ^ var45;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 165962103) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var41) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                                       case -1392926552:
                                          var45 = 641831527 ^ var45;
                                          break;
                                       case -83511582:
                                          var45 = m2224(var45, 1824395438);
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1628097647) {
                                    break label369;
                                 }

                                 var45 = 1388652688 ^ var45;
                              } else {
                                 var45 = m2224(var45, 1129769078);
                                 var36 = (byte)(1845674073 ^ var45);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1880490699) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1880490699) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1507296211 ^ var45));

                                    int var65 = 772970182 ^ var45;
                                    throw new IOException("double");
                                 }

                                 var45 = 253316795 ^ var45;
                              }

                              if ((var19 | var36) == (1629196002 ^ var45)) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                       case 59976216:
                                       default:
                                          break label421;
                                       case 99018305:
                                          break;
                                       case 203752910:
                                          int var63 = 1122370675 ^ var45;
                                          return;
                                       case 964118737:
                                          return;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 148666131) {
                                 break label421;
                              }

                              var45 = 27661317 ^ var45;
                              byte var27 = (byte)(1623038695 ^ var45);
                              this.f2225 = (boolean)var27;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 99407675) {
                                 break label369;
                              }

                              var45 = 907515151 ^ var45;
                              this.f2224 = null;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1253015742) {
                                 break label411;
                              }

                              var45 = 597202337 ^ var45;
                              this.f2223 = null;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1449864629) {
                                 int var60 = 1456410840 ^ var45;
                                 return;
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 24849992) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (755384055 ^ var45)) {
                              int var57 = 311120279 ^ var45;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1449864629 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (2090522342 ^ var45)) {
                                 var57 = 857985878 ^ var45;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -676421006 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1026202092 ^ var45)
                                    )
                                  {
                                    var57 = 888749227 ^ var45;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1425514319) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1350918111 ^ var45)) {
                           int var70 = 1002802940 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 2891496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (388197623 ^ var45)) {
                              var70 = 982621788 ^ var45;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 133396523 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1892431419 ^ var45)) {
                                 var70 = 1630153022 ^ var45;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 702791971 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1135818593 ^ var45)) {
                                    var70 = 1330514814 ^ var45;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1262753408
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1718663360 ^ var45)) {
                                       var70 = 1885164074 ^ var45;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 99407675) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (2131039649 ^ var45)) {
                        int var66 = 1508120528 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -689099984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (284371516 ^ var45)) {
                           var66 = 161711426 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1185682997 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1042549380 ^ var45)) {
                              var66 = 1566783322 ^ var45;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1628097647 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (92515907 ^ var45)) {
                                 var66 = 807736940 ^ var45;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 148666131) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (490177221 ^ var45));

               int var64 = 931293278 ^ var45;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1253015742) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (323591438 ^ var45)) {
                  int var61 = 2038214417 ^ var45;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1286055383 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1575573562 ^ var45)) {
                     var61 = 767075042 ^ var45;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1197621051) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1203314495 ^ var45)) {
               int var55 = 961812321 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1788952953 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (541281504 ^ var45)) {
                  var55 = 1981762636 ^ var45;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1454096475) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (595725706 ^ var45)) {
            int var10000 = 270477742 ^ var45;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1239127873 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (797325001 ^ var45)) {
               var10000 = 1250941931 ^ var45;
               throw new IOException("double");
            }
         }
      }
   }

   static {
      f2230[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2230[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2230[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2230[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2230[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2230[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2230[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2230[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2230[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2230[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2230[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2230[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2230[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2230[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2230[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2230[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2230[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2230[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2230[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(1250330802037431775L).nextInt();
      f2227 = 1264503985 ^ var3;
   }

   public static String hwdsbjwiyk(byte[] var0, int var1) {
      byte[] var6 = Integer.toString(var1).getBytes();
      int var7 = 0;

      while (true) {
         int var15 = var0.length;
         if (var7 >= var15) {
            Charset var29 = StandardCharsets.UTF_16;
            return new String(var0, var29);
         }

         byte var18 = var0[var7];
         int var33 = var6.length;
         int var30 = var7 % var33;
         byte var26 = var6[var30];
         byte var20 = (byte)(var18 ^ var26);
         var0[var7] = var20;
         byte var21 = var0[var7];
         byte[] var27 = f2229;
         int var35 = f2229.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m2223() {
      return new byte[]{
         13, 1, 57, 16, 20, 26, 24, 73, 57, 97, 12, 65, 30, 64, 62, 55, 20, 23, 102, 14, 39, 103, 87, 31, 89, 81, 13, 56, 47, 52, 89, 37, 8, 120, 36, 2, 69, 16
      };
   }

   private static int m2224(int var0, int var1) {
      return var1 ^ var0;
   }
}
