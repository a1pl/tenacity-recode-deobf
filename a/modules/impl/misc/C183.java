package a.modules.impl.misc;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumChatFormatting;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C183 extends C72 {
   private final C98 f1034;
   private final C311 f1035;
   private final C214 f1036;
   private static int f1037;
   private transient int f1038;
   private static String[] f1039 = new String[19];

   public C183() {
      int var34 = 1625117189;
      C16 var3 = C16.MISC;
      super("HackerDetector", var3, "Detects people using cheats inside your game");
      m932(var34, 1821533613);
      this.f1038 = 240214634 ^ f1037;
      C98 var14 = new C98();
      this.f1034 = var14;
      C311 var15 = new C311();
      this.f1035 = var15;
      C295[] var21 = new C295[3];
      C295 var7 = new C295("Flight A", true);
      var21[0] = var7;
      C295 var26 = new C295("Flight B", true);
      var21[1] = var26;
      C295 var27 = new C295("Reach A", true);
      var21[2] = var27;
      C214 var16 = new C214("Detections", var21);
      this.f1036 = var16;
      C41[] var18 = new C41[1];
      C214 var23 = this.f1036;
      var18[0] = var23;
      this.addSettings(var18);
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var81;
      label351: {
         label350: {
            label349: {
               label348: {
                  label347: {
                     label369: {
                        var81 = 140837086;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 1126696688) {
                           var81 = 447025199;
                           if (mc.theWorld == null) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                    case 60806654:
                                    case 187676783:
                                       return;
                                    case 1248479567:
                                       break;
                                    case 1545530591:
                                    default:
                                       break label369;
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -718765704) {
                              var81 = 617644428;
                              if (mc.thePlayer == null) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 646188129) {
                                    return;
                                 }
                                 break label369;
                              }

                              var81 = m932(var81, 2106869823);
                              Iterator var7 = mc.theWorld.getLoadedEntityList().iterator();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -903459430) {
                                 break label369;
                              }

                              var81 ^= 133687558;

                              label344:
                              while (true) {
                                 if (var7.hasNext() == (1588797621 ^ var81)) {
                                    int var106 = 529424426 ^ var81;
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -174520918) {
                                    break;
                                 }

                                 var81 ^= 1224826026;
                                 Entity var8 = (Entity)var7.next();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1114382088) {
                                    break label347;
                                 }

                                 var81 ^= 1189807641;
                                 if (var8 instanceof EntityPlayer == (1364818438 ^ var81)) {
                                    label317:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                          case 13716863:
                                             break label317;
                                          case 228396338:
                                             var81 ^= 2053051557;
                                             break label317;
                                          case 1185279420:
                                          default:
                                             break label348;
                                          case 1526969229:
                                       }
                                    }
                                 } else {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1966354382) {
                                       break label349;
                                    }

                                    var81 ^= 1369901156;
                                    EntityPlayer var9 = (EntityPlayer)var8;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 133403408) {
                                       break label348;
                                    }

                                    var81 = 1504247045 ^ var81;
                                    EntityPlayerSP var50 = mc.thePlayer;
                                    if (var9 == var50) {
                                       var81 = m932(var81, 1917903300);
                                    } else {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -894141638) {
                                          break label350;
                                       }

                                       var81 = 1655795521 ^ var81;
                                       Iterator var10 = this.f1034.getDetections().iterator();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -549519055) {
                                          break label348;
                                       }

                                       for (var81 ^= 920237735; var10.hasNext() != (222189185 ^ var81); var81 ^= 1908220718) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1777513480) {
                                             break label349;
                                          }

                                          var81 ^= 890960668;
                                          C355 var11 = (C355)var10.next();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1054511895) {
                                             break label347;
                                          }

                                          var81 ^= 448454628;
                                          C214 var39 = this.f1036;
                                          String var52 = var11.getName();
                                          if (var39.getSetting(var52).isEnabled() != (580809337 ^ var81)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 351507401) {
                                                break label369;
                                             }

                                             var81 ^= 844755087;
                                             if (var11.runCheck(var9) != (281510646 ^ var81)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -2042882128) {
                                                   break label344;
                                                }

                                                var81 ^= 538380848;
                                                long var44 = System.currentTimeMillis();
                                                long var60 = var11.getLastViolated();
                                                long var62 = var60 + 500L;
                                                long var113;
                                                if (((var113 = var44 - var62) == 0L ? 0 : (var113 < 0L ? -1 : 1)) > (818972870 ^ var81)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -2038151631) {
                                                      break label344;
                                                   }

                                                   var81 ^= 855509160;
                                                   C134 var47 = C134.WARNING;
                                                   String var55 = var9.getName();
                                                   StringBuilder var64 = new StringBuilder();
                                                   String var72 = gldazdlmyx(m930(), m929(), var81);
                                                   StringBuilder var65 = var64.append(var72);
                                                   String var74 = var11.getName();
                                                   StringBuilder var66 = var65.append(var74);
                                                   String var75 = gldazdlmyx(m931(), m929(), var81);
                                                   StringBuilder var67 = var66.append(var75);
                                                   EnumChatFormatting var76 = EnumChatFormatting.BOLD;
                                                   StringBuilder var68 = var67.append(var76);
                                                   int var78 = var9.VL;
                                                   String var70 = var68.append(var78).toString();
                                                   C432.post(var47, var55, var70);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 292815728) {
                                                      break label347;
                                                   }

                                                   var81 ^= 1563797435;
                                                   int var56 = var9.VL;
                                                   byte var71 = (byte)(1595615188 ^ var81);
                                                   int var57 = var56 + var71;
                                                   var9.VL = var57;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -119980374) {
                                                      break label344;
                                                   }

                                                   var81 ^= 130953684;
                                                   long var58 = System.currentTimeMillis();
                                                   var11.setLastViolated(var58);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -962023414) {
                                                      break label351;
                                                   }

                                                   var81 ^= 742834479;
                                                } else {
                                                   var81 ^= 1145266152;
                                                }
                                             } else {
                                                var81 ^= 1683248600;
                                             }
                                          } else {
                                             label300:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                                   case 51568468:
                                                      var81 ^= 1443734871;
                                                      break label300;
                                                   case 279382791:
                                                   default:
                                                      break label344;
                                                   case 1531962175:
                                                      break label300;
                                                   case 1952079125:
                                                }
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1533101709) {
                                             break label347;
                                          }

                                          var81 = 790580201 ^ var81;

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81) != 23082061) {
                                                throw null;
                                             }

                                             throw new IOException();
                                          } catch (IOException var83) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var81)) {
                                                case -597367238:
                                                   var81 = m932(var81, 655354216);
                                                   break;
                                                case 1310290522:
                                                   var81 = 893410276 ^ var81;
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -467948165) {
                                                break label369;
                                             }
                                          }
                                       }

                                       label323:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                             case 162056871:
                                                var81 ^= 641218594;
                                                break label323;
                                             case 491197322:
                                             default:
                                                break label351;
                                             case 1727936899:
                                                break label323;
                                             case 2068579625:
                                          }
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1479767321) {
                                    break label347;
                                 }

                                 label256:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81)) {
                                       case 1155335:
                                          break;
                                       case 56384861:
                                          var81 ^= 1711417177;
                                       case 893071874:
                                          break label256;
                                       case 1434119865:
                                       default:
                                          break label347;
                                    }
                                 }

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var81) != 87556688) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var82) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var81)) {
                                       case 275892744:
                                          var81 = 588724825 ^ var81;
                                          break;
                                       case 1747079122:
                                          var81 = 1813859042 ^ var81;
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 147331265) {
                                       break label350;
                                    }

                                    var81 = 2141856685 ^ var81;
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -2038151631) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1469016687 ^ var81)) {
                              int var100 = 2014235135 ^ var81;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -174520918 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (762270294 ^ var81)) {
                                 var100 = 799586793 ^ var81;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -718765704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (19955901 ^ var81)) {
                                    var100 = 580752006 ^ var81;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -119980374
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1899907882 ^ var81)) {
                                       var100 = 1579927111 ^ var81;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -2042882128
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (726309759 ^ var81)) {
                                          var100 = 1400936191 ^ var81;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 1126696688
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (479022698 ^ var81)) {
                                             var100 = 1463803735 ^ var81;
                                             throw new RuntimeException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 646188129) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1232353551 ^ var81)) {
                           int var107 = 1955366483 ^ var81;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -467948165 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1933244970 ^ var81)) {
                              var107 = 987817476 ^ var81;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -903459430 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (2124873724 ^ var81)) {
                                 var107 = 281244717 ^ var81;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -952223789 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1490298754 ^ var81)
                                    )
                                  {
                                    var107 = 1893318369 ^ var81;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 351507401
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1941491081 ^ var81)) {
                                       var107 = 537146250 ^ var81;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 1310290522
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1499148771 ^ var81)) {
                                          var107 = 23224683 ^ var81;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1054511895) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (918002226 ^ var81)) {
                        int var94 = 1324813559 ^ var81;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -1533101709 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (763802500 ^ var81)) {
                           var94 = 1402593741 ^ var81;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 292815728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (234560041 ^ var81)) {
                              var94 = 1335991375 ^ var81;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 1479767321 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (407544470 ^ var81)) {
                                 var94 = 1105489874 ^ var81;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -597367238 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1947743074 ^ var81)
                                    )
                                  {
                                    var94 = 2074591472 ^ var81;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -1114382088
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1961771631 ^ var81)) {
                                       var94 = 1197013173 ^ var81;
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 133403408) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (136966271 ^ var81)) {
                     int var90 = 572822292 ^ var81;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -549519055 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1013423335 ^ var81)) {
                        var90 = 910076861 ^ var81;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != -1966354382) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1442550054 ^ var81)) {
                  int var87 = 164124549 ^ var81;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 275892744 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1879680352 ^ var81)) {
                     var87 = 314634846 ^ var81;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == 1777513480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (2137076681 ^ var81)) {
                        var87 = 824902765 ^ var81;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 147331265) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (66053037 ^ var81)) {
               int var92 = 1349225850 ^ var81;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -894141638 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (1670634442 ^ var81)) {
                  var92 = 1733286209 ^ var81;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) != 1747079122) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (902601855 ^ var81)) {
            int var10000 = 1834556670 ^ var81;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == -962023414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var81) == (943954292 ^ var81)) {
               var10000 = 1918459077 ^ var81;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   static {
      f1039[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1039[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f1039[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f1039[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f1039[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f1039[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f1039[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f1039[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f1039[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f1039[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f1039[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1039[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1039[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f1039[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f1039[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f1039[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f1039[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f1039[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f1039[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(3082886208430714630L).nextInt();
      f1037 = 543183177 ^ var3;
   }

   public static String gldazdlmyx(byte[] var0, byte[] var1, int var2) {
      byte[] var9 = Integer.toString(var2).getBytes();
      int var10 = 0;

      while (true) {
         int var18 = var0.length;
         if (var10 >= var18) {
            Charset var6 = StandardCharsets.UTF_16;
            return new String(var0, var6);
         }

         byte var21 = var0[var10];
         int var34 = var9.length;
         int var31 = var10 % var34;
         byte var28 = var9[var31];
         byte var23 = (byte)(var21 ^ var28);
         var0[var10] = var23;
         byte var24 = var0[var10];
         int var36 = var1.length;
         int var33 = var10 % var36;
         byte var30 = var1[var33];
         byte var26 = (byte)(var24 ^ var30);
         var0[var10] = var26;
         var10++;
      }
   }

   private static byte[] m929() {
      return new byte[]{
         47,
         79,
         80,
         117,
         7,
         79,
         22,
         4,
         90,
         23,
         8,
         1,
         125,
         67,
         13,
         91,
         92,
         68,
         119,
         101,
         33,
         110,
         69,
         83,
         55,
         29,
         34,
         115,
         96,
         3,
         29,
         75,
         57,
         120,
         21,
         75,
         18,
         56,
         104,
         108,
         54,
         71,
         19,
         48,
         33,
         43,
         66
      };
   }

   private static byte[] m930() {
      return new byte[]{-30, -122, 102, 45, 54, 23, 32, 65, 105, 1, 62, 87, 76, 22, 59, 12, 111, 21, 65, 50, 16, 50, 115, 1, 4, 11};
   }

   private static byte[] m931() {
      return new byte[]{-30, -122, 102, 101, 54, 10, 32, 18};
   }

   private static int m932(int var0, int var1) {
      return var1 ^ var0;
   }
}
