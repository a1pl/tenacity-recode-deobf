package a.modules.impl.movement;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C331 extends C72 {
   private final C295 f2018;
   private static int f2019;
   private transient int f2020;
   private static byte[] f2021 = m2047();
   private static String[] f2022 = new String[18];

   public C331() {
      int var17 = 865537435;
      C16 var3 = C16.MOVEMENT;
      super("Sprint", var3, "Sprints automatically");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
            case 66361803:
            case 1613951189:
               var17 = 442654140;
               this.f2020 = 151585166 ^ f2019;
               var17 = m2048(var17, 420716363);
               var17 = 440848957 ^ var17;
               C295 var8 = new C295("Omni Sprint", false);
               this.f2018 = var8;
               var17 = 1043105592 ^ var17;
               C41[] var10 = new C41[1];
               C295 var14 = this.f2018;
               var10[0] = var14;
               this.addSettings(var10);
               int var10000 = 266550925 ^ var17;
               return;
            case 1684882699:
               break;
            case 1966872238:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var47 = 1695041061;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 675426603) {
         label310: {
            label326: {
               var47 = 636123312;
               if (this.f2018.isEnabled()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 794019201) {
                     var47 = 1583878630;
                     EntityPlayerSP var8 = mc.thePlayer;
                     boolean var3 = true;
                     var8.setSprinting(var3);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -213872846) {
                        label231:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                              case 115997893:
                                 var47 = 743661305;
                              case 944186710:
                                 break label231;
                              case 1146773877:
                                 break;
                              case 1865948949:
                              default:
                                 break label310;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 98673745) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var49) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                              case 171565434:
                                 var47 = m2048(var47, 1285555746);
                                 break;
                              case 1654323145:
                                 var47 ^= 565470452;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1866059880) {
                           int var74 = 2122671799 ^ var47;
                           return;
                        }
                        break label310;
                     }
                  }
               } else {
                  label325: {
                     label306: {
                        label305: {
                           label304: {
                              var47 = m2048(var47, 387049459);
                              if (mc.thePlayer.isUsingItem() != (855351107 ^ var47)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1747125735) {
                                    break label304;
                                 }

                                 var47 ^= 389787675;
                                 C342 var16 = C359.INSTANCE.getModuleCollection();
                                 C111 var4 = var16.getModule(C111.class);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 771848897) {
                                    var47 ^= 525824759;
                                    float var21 = mc.thePlayer.moveForward;
                                    float var75;
                                    if (((var75 = var21 - 0.0F) == 0.0F ? 0 : (var75 < 0.0F ? -1 : 1)) > (982998447 ^ var47)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -725947015) {
                                          break label305;
                                       }

                                       var47 ^= 2021624325;
                                       if (var4 != null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 390511954) {
                                             break label305;
                                          }

                                          var47 ^= 707494422;
                                          if (var4.isEnabled() != (1757631932 ^ var47)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1176153571) {
                                                break label306;
                                             }

                                             var47 ^= 1676166062;
                                             if (var4.isUsingAllowedNoSlowItem() != (187373074 ^ var47)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1498984592) {
                                                   break label325;
                                                }

                                                var47 ^= 1666134409;
                                                if (mc.thePlayer.isSneaking() == (1751394203 ^ var47)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1126251739) {
                                                      break label326;
                                                   }

                                                   var47 ^= 1620999997;
                                                   if (mc.thePlayer.isCollidedHorizontally == (150624422 ^ var47)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1204995376) {
                                                         break label310;
                                                      }

                                                      var47 = 1033965538 ^ var47;
                                                      int var37 = mc.thePlayer.getFoodStats().getFoodLevel();
                                                      byte var43 = (byte)(895178562 ^ var47);
                                                      if (var37 > var43) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1428506079) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1428506079) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1588617420 ^ var47));

                                                            int var10000 = 1785988290 ^ var47;
                                                            throw new RuntimeException("double");
                                                         }

                                                         var47 = 158780538 ^ var47;
                                                         EntityPlayerSP var39 = mc.thePlayer;
                                                         byte var44 = (byte)(1009621823 ^ var47);
                                                         var39.setSprinting((boolean)var44);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -512960015) {
                                                            break label310;
                                                         }

                                                         var47 ^= 1571117383;
                                                      } else {
                                                         var47 = m2048(var47, 1423152445);
                                                      }
                                                   } else {
                                                      label276:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                                            case 23397179:
                                                               var47 ^= 1769118431;
                                                               break label276;
                                                            case 492779285:
                                                               break;
                                                            case 818320211:
                                                               break label276;
                                                            case 1782767491:
                                                            default:
                                                               break label306;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   label284:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                                         case 14982992:
                                                            break;
                                                         case 172123352:
                                                            var47 ^= 166520290;
                                                         case 975501385:
                                                            break label284;
                                                         case 2121485096:
                                                         default:
                                                            break label305;
                                                      }
                                                   }
                                                }
                                             } else {
                                                label270:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                                      case 94597609:
                                                         var47 ^= 1789121643;
                                                         break label270;
                                                      case 604938694:
                                                      default:
                                                         break label325;
                                                      case 793091748:
                                                         break;
                                                      case 1119201721:
                                                         break label270;
                                                   }
                                                }
                                             }
                                          } else {
                                             var47 = m2048(var47, 155948997);
                                          }
                                       } else {
                                          label296:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                                case 27484977:
                                                   var47 ^= 593499603;
                                                   break label296;
                                                case 1643385373:
                                                   break;
                                                case 1801924691:
                                                   break label296;
                                                case 1840516880:
                                                default:
                                                   break label304;
                                             }
                                          }
                                       }
                                    } else {
                                       var47 ^= 1528799190;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 205919179) {
                                       var47 = 978107037 ^ var47;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 30208509) {
                                             throw null;
                                          }

                                          throw new IOException();
                                       } catch (IOException var48) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                             case -568080606:
                                                var47 = 1818170925 ^ var47;
                                                break;
                                             case 1669639731:
                                                var47 = 1542191887 ^ var47;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1126468023) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                                case 196940094:
                                                   int var60 = 1157182067 ^ var47;
                                                   return;
                                                case 1416958953:
                                                default:
                                                   break label326;
                                                case 1484973023:
                                                   return;
                                                case 1530293141:
                                             }
                                          }
                                       }
                                       break label325;
                                    }
                                    break label304;
                                 }
                              } else {
                                 label239:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                       case 46642794:
                                          var47 ^= 1976496184;
                                       case 1122109546:
                                          KeyBinding var14 = mc.gameSettings.keyBindSprint;
                                          byte var40 = (byte)(1194684282 ^ var47);
                                          var14.pressed = (boolean)var40;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 967539674) {
                                             int var66 = 878130113 ^ var47;
                                             return;
                                          }
                                          break label239;
                                       case 69881352:
                                          break;
                                       case 1972521226:
                                       default:
                                          break label239;
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 967539674) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (501472992 ^ var47)) {
                                    int var64 = 972837535 ^ var47;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 771848897
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1986772888 ^ var47)) {
                                       var64 = 1673479872 ^ var47;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 205919179) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1364306778 ^ var47)) {
                                 int var61 = 74680769 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -568080606 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1181525732 ^ var47)
                                    )
                                  {
                                    var61 = 126348485 ^ var47;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1747125735
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (341373357 ^ var47)) {
                                       var61 = 1743564100 ^ var47;
                                       throw new IllegalAccessException();
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 390511954) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (829556917 ^ var47)) {
                              int var55 = 1359172056 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -725947015 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (535180887 ^ var47)) {
                                 var55 = 1374742431 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1654323145 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1939582964 ^ var47)
                                    )
                                  {
                                    var55 = 2075322951 ^ var47;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1693260333) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (234790986 ^ var47)) {
                           int var53 = 1204830526 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1176153571 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2056852527 ^ var47)) {
                              var53 = 1390610626 ^ var47;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -213872846) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2005575593 ^ var47)) {
                     int var67 = 1600059386 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1498984592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (33767825 ^ var47)) {
                        var67 = 853508117 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 794019201 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (155639757 ^ var47)) {
                           var67 = 1284072488 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1126468023 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (400016952 ^ var47)) {
                              var67 = 1117554805 ^ var47;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 171565434) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (505625768 ^ var47)) {
                  int var58 = 1182545806 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1126251739 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1303234837 ^ var47)) {
                     var58 = 463289482 ^ var47;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1866059880) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1069634953 ^ var47)) {
               int var71 = 53026342 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1204995376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (435885411 ^ var47)) {
                  var71 = 1595089611 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -512960015 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1604324229 ^ var47)) {
                     var71 = 1910289927 ^ var47;
                     throw new IOException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 675426603) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 437396299
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1669639731
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 57690623
         );

         throw new IOException("double");
      }
   }

   @Override
   public void onDisable() {
      int var11 = 792896826;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 2048207313) {
         var11 = 1845223077;
         EntityPlayerSP var3 = mc.thePlayer;
         boolean var2 = false;
         var3.setSprinting(var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1876882731) {
            var11 = 1502232160;
            KeyBinding var6 = mc.gameSettings.keyBindSprint;
            boolean var8 = false;
            var6.pressed = var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -867044606) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -867044606) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 24548816);

               throw new RuntimeException("double");
            }

            var11 = 1927194714;
            super.onDisable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1762311469) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1762311469) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1734657434 ^ var11)) {
               int var10000 = 2027915978 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1876882731 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (892053064 ^ var11)) {
                  var10000 = 1069322125 ^ var11;
                  throw new IllegalAccessException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 2048207313) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1092986491);

         throw new IllegalAccessException("double");
      }
   }

   static {
      f2022[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2022[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-1280240758080608559L).nextInt();
      f2019 = 577989857 ^ var3;
   }

   public static String zltpwiiqxe(byte[] var0, int var1) {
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
         byte[] var28 = f2021;
         int var35 = f2021.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m2047() {
      return new byte[]{
         106,
         87,
         122,
         98,
         85,
         60,
         84,
         104,
         103,
         86,
         63,
         13,
         19,
         96,
         10,
         117,
         65,
         36,
         5,
         60,
         121,
         48,
         45,
         80,
         43,
         57,
         21,
         97,
         69,
         96,
         122,
         68,
         106,
         119,
         59,
         102,
         38,
         101,
         92,
         38,
         25,
         127,
         20,
         59,
         27,
         70,
         85,
         76,
         92,
         109,
         60,
         106,
         33,
         60,
         74,
         119,
         17,
         77,
         21,
         44,
         115,
         29,
         21,
         119,
         68,
         103,
         13,
         62,
         5,
         26,
         118,
         117,
         4,
         52,
         6,
         104,
         60,
         28,
         102,
         51,
         34,
         13,
         93,
         26
      };
   }

   private static int m2048(int var0, int var1) {
      return var1 ^ var0;
   }
}
