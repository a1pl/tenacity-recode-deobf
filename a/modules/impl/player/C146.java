package a.modules.impl.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.Vec3;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C146 extends C72 {
   private C73.BlockHandle f830;
   private final C295 f831;
   private final C60 f832;
   private EntityOtherPlayerMP f833;
   List<Vec3> path;
   private static int f834;
   private transient int f835;
   private static byte[] f836 = m716();
   private static String[] f837 = new String[15];

   public C146() {
      int var38 = 183465546;
      C16 var3 = C16.PLAYER;
      super("Blink", var3, "holds movement packets");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
            case 87031744:
            case 1848616603:
               this.f835 = 1946507049 ^ f834;
               C295 var18 = new C295("Pulse", false);
               this.f831 = var18;
               C60 var19 = new C60("Tick Delay", 20.0, 100.0, 4.0, 1.0);
               this.f832 = var19;
               ArrayList var20 = new ArrayList();
               this.path = var20;
               C60 var16 = this.f832;
               C295 var22 = this.f831;
               Predicate var25 = C381.BOOLEAN_CONDITION;
               var16.addParent(var22, var25);
               C41[] var24 = new C41[2];
               C295 var33 = this.f831;
               var24[0] = var33;
               C60 var35 = this.f832;
               var24[1] = var35;
               this.addSettings(var24);
               return;
            case 677026264:
               break;
            case 1973286140:
            default:
               throw new IOException();
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var100;
      label400: {
         label359: {
            label358: {
               label357: {
                  label394: {
                     label355: {
                        label354: {
                           var100 = 163100579;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1304804632) {
                              var100 = 933837212;
                              if (!var1.isPre()) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                       case 198699063:
                                       case 629270610:
                                          return;
                                       case 220825902:
                                       default:
                                          break label354;
                                       case 1424255098:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1119236895) {
                                 break label355;
                              }

                              var100 = 770405382;
                              int var12 = mc.thePlayer.ticksExisted;
                              byte var3 = 50;
                              if (var12 < var3) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1868275761) {
                                    return;
                                 }
                              } else {
                                 label376: {
                                    var100 = 749713444;
                                    if (this.f831.isEnabled()) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1702740257) {
                                          break label376;
                                       }

                                       var100 = 457530627;
                                       if (this.f830 != null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -634722280) {
                                             break label359;
                                          }

                                          var100 = 476194956;
                                          if (this.f830.hasQueuedPackets()) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -485407648) {
                                                break label376;
                                             }

                                             var100 = 16894685;
                                             int var23 = mc.thePlayer.ticksExisted;
                                             C60 var66 = this.f832;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 135157480) {
                                                break label400;
                                             }

                                             var100 = 277352700;
                                             int var68 = var66.getValue().intValue();
                                             if (var23 % var68 == 0) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -2076145696) {
                                                   break label359;
                                                }

                                                var100 = 2092843658;
                                                double var25 = Math.random();
                                                if (var25 > 0.1) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -437119917) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -437119917) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 774511365);

                                                      throw new IllegalAccessException("double");
                                                   }

                                                   var100 = 522433369;
                                                   this.f830.flushAll();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -115500344) {
                                                      break label357;
                                                   }

                                                   var100 = 1527242839;
                                                } else {
                                                   var100 = 1527242839;
                                                }
                                             } else {
                                                var100 = m717(var100, 1267724459);
                                             }
                                          } else {
                                             var100 = 1527242839;
                                          }
                                       } else {
                                          var100 = m717(var100, 1078115668);
                                       }
                                    } else {
                                       var100 = 1527242839;
                                    }

                                    label370: {
                                       double var33 = mc.thePlayer.lastTickPosX;
                                       double var80 = mc.thePlayer.posX;
                                       double var129;
                                       if (((var129 = var33 - var80) == 0.0 ? 0 : (var129 < 0.0 ? -1 : 1)) == (1527242839 ^ var100)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -666959174) {
                                             break label354;
                                          }

                                          var100 = 2105787790 ^ var100;
                                          double var38 = mc.thePlayer.lastTickPosY;
                                          double var84 = mc.thePlayer.posY;
                                          double var130;
                                          if (((var130 = var38 - var84) == 0.0 ? 0 : (var130 < 0.0 ? -1 : 1)) == (646194649 ^ var100)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 874589897) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 874589897) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1706744704 ^ var100)) {
                                                      int var105 = 966542566 ^ var100;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 958793162
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (630832354 ^ var100)) {
                                                         var105 = 229810722 ^ var100;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             var100 = 1561654900 ^ var100;
                                             double var43 = mc.thePlayer.lastTickPosZ;
                                             double var88 = mc.thePlayer.posZ;
                                             double var131;
                                             if (((var131 = var43 - var88) == 0.0 ? 0 : (var131 < 0.0 ? -1 : 1)) == (2073088941 ^ var100)) {
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                      case 73754159:
                                                      default:
                                                         break label400;
                                                      case 113122365:
                                                         break label370;
                                                      case 258531727:
                                                         var100 ^= 492881429;
                                                         break label370;
                                                      case 2093941279:
                                                   }
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -595157653) {
                                                break label376;
                                             }

                                             var100 = 1446020683 ^ var100;
                                          } else {
                                             var100 = m717(var100, 186937407);
                                          }
                                       } else {
                                          var100 = m717(var100, 1990702513);
                                       }

                                       List var47 = this.path;
                                       double var91 = mc.thePlayer.posX;
                                       double var94 = mc.thePlayer.posY;
                                       double var97 = mc.thePlayer.posZ;
                                       Vec3 var69 = new Vec3(var91, var94, var97);
                                       var47.add(var69);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1828892465) {
                                          break label394;
                                       }

                                       var100 = 1263550558 ^ var100;
                                    }

                                    if (this.f831.isEnabled() == (1727010232 ^ var100)) {
                                       var100 ^= 1719257461;
                                    } else {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 931179971) {
                                          break label358;
                                       }

                                       var100 ^= 1826730295;

                                       label318:
                                       while (true) {
                                          int var54 = this.path.size();
                                          int var73 = this.f832.getValue().intValue();
                                          if (var54 <= var73) {
                                             var100 = m717(var100, 177764418);
                                             break;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1351427192) {
                                             break label354;
                                          }

                                          var100 ^= 297312793;
                                          List var56 = this.path;
                                          byte var74 = (byte)(464062102 ^ var100);
                                          var56.remove(var74);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -582470480) {
                                             break label358;
                                          }

                                          label246:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                case 93808491:
                                                   var100 ^= 1940131010;
                                                   break label246;
                                                case 748489526:
                                                   break;
                                                case 996225383:
                                                default:
                                                   break label359;
                                                case 1855294203:
                                                   break label246;
                                             }
                                          }

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100) != 161033231) {
                                                throw null;
                                             }

                                             throw new IOException();
                                          } catch (IOException var101) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var100)) {
                                                case 958793162:
                                                   var100 = m717(var100, 1690976892);
                                                   break;
                                                case 1080578723:
                                                   var100 ^= 1273202833;
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 527701545) {
                                                break label359;
                                             }

                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                   case 94256819:
                                                      var100 ^= 704587338;
                                                      continue label318;
                                                   case 929071652:
                                                      break;
                                                   case 1879507729:
                                                   default:
                                                      break label376;
                                                   case 2011860705:
                                                      continue label318;
                                                }
                                             }
                                          }
                                       }
                                    }

                                    if (this.f831.isEnabled() == (9034957 ^ var100)) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                             case 8470409:
                                                int var122 = 611546422 ^ var100;
                                                return;
                                             case 525073110:
                                                return;
                                             case 790711214:
                                             default:
                                                break label357;
                                             case 1737500230:
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 72279656) {
                                       var100 ^= 26719630;
                                       if (this.f833 != null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 150161944) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 150161944) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (1246029854 ^ var100));

                                             int var119 = 1660079996 ^ var100;
                                             throw new IllegalAccessException("double");
                                          }

                                          var100 = 674349692 ^ var100;
                                          WorldClient var64 = mc.theWorld;
                                          int var77 = this.f833.getEntityId();
                                          var64.removeEntityFromWorld(var77);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1232951801) {
                                             int var118 = 232063684 ^ var100;
                                             return;
                                          }
                                          break label394;
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                             case 13388984:
                                             default:
                                                break label355;
                                             case 17597360:
                                                int var117 = 635748536 ^ var100;
                                                return;
                                             case 1145872084:
                                                break;
                                             case 2136056707:
                                                return;
                                          }
                                       }
                                    }
                                    break label354;
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -485407648) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1629037203 ^ var100)) {
                                 int var107 = 1313115792 ^ var100;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1304804632
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (271643055 ^ var100)) {
                                    var107 = 2088325951 ^ var100;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1702740257
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1618992943 ^ var100)) {
                                       var107 = 1004138312 ^ var100;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1868275761
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (838565741 ^ var100)) {
                                          var107 = 1034507912 ^ var100;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -595157653
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (80816192 ^ var100)) {
                                             var107 = 262566798 ^ var100;
                                             throw new IllegalAccessException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -666959174) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (264982452 ^ var100)) {
                              int var126 = 528259023 ^ var100;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 72279656 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (906892187 ^ var100)) {
                                 var126 = 707294797 ^ var100;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1351427192
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1336015362 ^ var100)) {
                                    var126 = 1966941789 ^ var100;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1119236895) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (329438241 ^ var100));

                     int var125 = 407454572 ^ var100;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1828892465) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1306853158 ^ var100)) {
                        int var123 = 889226337 ^ var100;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1232951801 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1240081808 ^ var100)) {
                           var123 = 1347067947 ^ var100;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 146306275) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1140007124 ^ var100)) {
                     int var120 = 737155153 ^ var100;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -115500344 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1277821121 ^ var100)) {
                        var120 = 840267034 ^ var100;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 931179971) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (2133311149 ^ var100)) {
                  int var115 = 2058953332 ^ var100;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -582470480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1931175985 ^ var100)) {
                     var115 = 1169801422 ^ var100;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 527701545) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1750679483 ^ var100)) {
               int var112 = 1900536994 ^ var100;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -2076145696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (2074013911 ^ var100)) {
                  var112 = 734891501 ^ var100;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -634722280 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1762311784 ^ var100)) {
                     var112 = 1060441702 ^ var100;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 135157480) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (1356224097 ^ var100));

      int var10000 = 1645213129 ^ var100;
      throw new IllegalAccessException("double");
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      int var11 = 535894562;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -7810800) {
         var11 = 586203145;
         C342 var4 = C359.INSTANCE.getModuleCollection();
         C284 var6 = var4.getModule(C284.class);
         List var8 = this.path;
         var6.renderLine(var8);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 394657865) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 394657865) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (264499631 ^ var11)) {
            int var10000 = 1295823418 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -7810800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (903530214 ^ var11)) {
               var10000 = 592156964 ^ var11;
               throw new IOException();
            }
         }
      }
   }

   @Override
   public void onEnable() {
      int var11 = 1585554661;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -200464598) {
         var11 = 564251643;
         this.path.clear();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 219045849) {
            var11 = 1491272401;
            byte var3 = 0;
            Predicate var4 = var0 -> {
               int var19;
               label190: {
                  label220: {
                     label208: {
                        label185: {
                           var19 = 555251408;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 147043969) {
                              var19 = 1909258697;
                              if (mc.thePlayer == null) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                                       case 209539641:
                                          var19 = 86010815;
                                       case 869104636:
                                          break label208;
                                       case 981893029:
                                          break;
                                       case 1773057995:
                                       default:
                                          break label185;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1905799605) {
                                 break label220;
                              }

                              var19 = 1906523814;
                              if (mc.thePlayer.isDead) {
                                 var19 = 86010815;
                                 break label208;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1927678669) {
                                 break label190;
                              }

                              var19 = 503987520;
                              if (mc.isSingleplayer()) {
                                 var19 = 86010815;
                                 break label208;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -263067136) {
                                 break label185;
                              }

                              var19 = 1228146688;
                              int var11x = mc.thePlayer.ticksExisted;
                              byte var2 = 50;
                              if (var11x < var2) {
                                 var19 = 86010815;
                                 break label208;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1235238914) {
                                 break label220;
                              }

                              var19 = 1618682819;
                              if (var0 instanceof C03PacketPlayer) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 64560667) {
                                    var19 = 647444254;
                                    byte var14x = 1;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 884586737) {
                                       label145:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                                             case 127101648:
                                                break;
                                             case 180673629:
                                                var19 = 565304915;
                                             case 1331542208:
                                                break label145;
                                             case 1460363968:
                                             default:
                                                break label220;
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 21544817) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var18) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                             case -776155447:
                                                var19 = m717(var19, 1774284869);
                                                break;
                                             case 227472025:
                                                var19 = 1917269967 ^ var19;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1615377182) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1615377182) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (115004679 ^ var19));

                                             int var25 = 1493210674 ^ var19;
                                             throw new IOException("double");
                                          }
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                                             case 44971880:
                                                int var24 = 1721451554 ^ var19;
                                                return (boolean)var14x;
                                             case 245344873:
                                             default:
                                                break label190;
                                             case 845692741:
                                                return (boolean)var14x;
                                             case 1228706654:
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 label163:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                                       case 183432498:
                                          var19 = 86010815;
                                       case 817028220:
                                          break label208;
                                       case 1301921495:
                                       default:
                                          break label163;
                                       case 1988703329:
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 884586737) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (541548614 ^ var19)) {
                                 int var10000x = 993610828 ^ var19;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 227472025 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1615370682 ^ var19)) {
                                    var10000x = 1297476108 ^ var19;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 64560667
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (2026495561 ^ var19)) {
                                       var10000x = 679668527 ^ var19;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1418891791
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1006334095 ^ var19)) {
                                          var10000x = 198855383 ^ var19;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 147043969
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (151613088 ^ var19)) {
                                             var10000x = 506028859 ^ var19;
                                             throw new IllegalAccessException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -263067136) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (622491482 ^ var19));

                        int var29 = 1483988838 ^ var19;
                        throw new IOException("double");
                     }

                     byte var32 = (byte)(86010815 ^ var19);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 688086520) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 688086520) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (585722683 ^ var19));

                        int var31 = 187426051 ^ var19;
                        throw new IOException("double");
                     }

                     int var30 = 810403329 ^ var19;
                     return (boolean)var32;
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1235238914) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (798214118 ^ var19)) {
                        int var27 = 1590999626 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1905799605 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1308160550 ^ var19)) {
                           var27 = 1194077468 ^ var19;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1927678669) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (1543870948 ^ var19));

               int var26 = 1927031372 ^ var19;
               throw new IllegalAccessException("double");
            };
            C73.BlockHandle var8 = C73.blockOutbound(this, var3, var4);
            this.f830 = var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -954722678) {
               var11 = 1304625376;
               super.onEnable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1847068418) {
                  return;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -954722678) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (275077444 ^ var11)) {
            int var10000 = 1887196389 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1847068418 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1369420654 ^ var11)) {
               var10000 = 656806840 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 219045849 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1495860331 ^ var11)) {
                  var10000 = 1118809264 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -200464598 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1354920829 ^ var11)) {
                     var10000 = 346380004 ^ var11;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var10;
      var10 = 1341359882;
      label56:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 2140944466) {
         var10 = 1467875425;
         if (this.f830 != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1141898486) {
               break label56;
            }

            var10 = 1204655383;
            this.f830.release();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1047308474) {
               break label56;
            }

            var10 = 944286628;
         } else {
            label63:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                  case 159676357:
                     var10 = 944286628;
                     break label63;
                  case 194536956:
                     break;
                  case 521542580:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -2082913640) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2101668336);

                     throw new RuntimeException("double");
                  case 1046240721:
                     break label63;
               }
            }
         }

         this.f830 = null;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1035641567) {
            var10 ^= 601444201;
            super.onDisable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -594598296) {
               int var15 = 199937182 ^ var10;
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1047308474) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (259790678 ^ var10)) {
            int var10000 = 2137905956 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1035641567 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1106958736 ^ var10)) {
               var10000 = 1429299708 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1141898486 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1850456530 ^ var10)) {
                  var10000 = 1705211549 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -594598296 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1655318820 ^ var10)) {
                     var10000 = 1001199961 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 2140944466 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (526221912 ^ var10)) {
                        var10000 = 591659184 ^ var10;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f837[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f837[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f837[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f837[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f837[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f837[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f837[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f837[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f837[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f837[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f837[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f837[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f837[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f837[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f837[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(-5297562299920892249L).nextInt();
      f834 = 259485692 ^ var3;
   }

   public static String vxhjcrwfjw(byte[] var0, int var1) {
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
         byte[] var27 = f836;
         int var35 = f836.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m716() {
      return new byte[]{9, 95, 60, 12, 108, 74, 90, 99, 68, 63, 49, 105, 42, 76, 33, 104};
   }

   private static int m717(int var0, int var1) {
      return var1 ^ var0;
   }
}
