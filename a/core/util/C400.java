package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C400 {
   private static final Minecraft f2478;
   private static int f2479;
   private transient int f2480;
   private static byte[] f2481 = m2569();
   private static String[] f2482 = new String[13];

   private C400() {
      int var4 = 217539877;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 153050880:
            case 1597359926:
               this.f2480 = 1799172472 ^ f2479;
               return;
            case 446902457:
               break;
            case 1507456169:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   public static EntityPlayer findClosest(double var0, boolean var2) {
      int var51;
      label431: {
         label383: {
            label438: {
               label380: {
                  label405: {
                     var51 = 190853768;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1526830144) {
                        var51 = 2132438292;
                        if (f2478.theWorld == null) {
                           m2570(var51, 374473844);
                           return null;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -120362845) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -120362845) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1827957840
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1866816344
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 721359845
                           );

                           throw new RuntimeException("double");
                        }

                        var51 = 1435223671;
                        if (f2478.thePlayer == null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1403112518) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1403112518) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 782670482);

                              throw new RuntimeException("double");
                           }

                           return null;
                        }

                        var51 = 2086831823;
                        EntityPlayer var7 = null;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -485214597) {
                           break label405;
                        }

                        var51 = 222725963;
                        double var8 = Double.MAX_VALUE;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1781807704) {
                           var51 = 688412332;
                           Iterator var10 = f2478.theWorld.playerEntities.iterator();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1212331361) {
                              break label380;
                           }

                           var51 = 166130273;

                           label377:
                           while (true) {
                              if (var10.hasNext() == (166130273 ^ var51)) {
                                 int var87 = 574886558 ^ var51;
                                 return var7;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1329042184) {
                                 break label380;
                              }

                              var51 = 1679076191 ^ var51;
                              EntityPlayer var11 = (EntityPlayer)var10.next();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1871890931) {
                                 break label438;
                              }

                              var51 = 350608080 ^ var51;
                              EntityPlayerSP var46 = f2478.thePlayer;
                              if (var11 == var46) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -927195277) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -927195277) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (50211785 ^ var51));

                                    int var82 = 749621125 ^ var51;
                                    throw new IllegalAccessException("double");
                                 }

                                 var51 = 1862655504 ^ var51;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1332547600) {
                                    break label405;
                                 }

                                 var51 = 1918732170 ^ var51;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 39506703) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var54) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                                       case -1291064344:
                                          var51 = 970449804 ^ var51;
                                          break;
                                       case 578737059:
                                          var51 = m2570(var51, 1274627205);
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 2109011849) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 2109011849) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (805965201 ^ var51));

                                       int var81 = 401055206 ^ var51;
                                       throw new IllegalAccessException("double");
                                    }

                                    var51 = 642804880 ^ var51;
                                 }
                              } else {
                                 label355:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                       case 178124426:
                                          var51 ^= 2030699177;
                                          break label355;
                                       case 397906514:
                                          break;
                                       case 682330019:
                                       default:
                                          break label383;
                                       case 1189581312:
                                          break label355;
                                    }
                                 }

                                 if (m2567(var11, var2) == (1933639 ^ var51)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 15469112) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 15469112) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (526237319 ^ var51));

                                       int var80 = 199428871 ^ var51;
                                       throw new IllegalAccessException("double");
                                    }

                                    var51 = 1858172221 ^ var51;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1994892243) {
                                       break label431;
                                    }

                                    var51 = m2570(var51, 1731389890);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 54349946) {
                                          throw null;
                                       }

                                       throw new IllegalAccessException();
                                    } catch (IllegalAccessException var52) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                                          case -2144935430:
                                             var51 = m2570(var51, 1267902892);
                                             break;
                                          case 1332800960:
                                             var51 = 309880875 ^ var51;
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -592204648) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -592204648) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1504685927 ^ var51));

                                          int var76 = 724986575 ^ var51;
                                          throw new RuntimeException("double");
                                       }

                                       var51 = m2570(var51, 309364722);
                                    }
                                 } else {
                                    var51 = m2570(var51, 1377078518);
                                    double var12 = m2568(var11);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1874301558) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1874301558) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1051062482 ^ var51));

                                       int var75 = 1318430164 ^ var51;
                                       throw new IOException("double");
                                    }

                                    var51 = 1086668034 ^ var51;
                                    double var94;
                                    if (((var94 = var12 - var0) == 0.0 ? 0 : (var94 < 0.0 ? -1 : 1)) > (315371699 ^ var51)) {
                                       var51 = m2570(var51, 648318622);
                                    } else {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1771993704) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1771993704) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1878167014 ^ var51));

                                          int var73 = 220043013 ^ var51;
                                          throw new IOException("double");
                                       }

                                       var51 = 1291499872 ^ var51;
                                       double var95;
                                       if (((var95 = var12 - var8) == 0.0 ? 0 : (var95 < 0.0 ? -1 : 1)) < (1580632531 ^ var51)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -239841638) {
                                             break label438;
                                          }

                                          var51 = 1541979627 ^ var51;
                                          var8 = var12;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 787587520) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -817715208) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (796050669 ^ var51)) {
                                                   int var70 = 1445966510 ^ var51;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1561790457
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (937230454 ^ var51)) {
                                                      var70 = 500933801 ^ var51;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 787587520
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1565434572 ^ var51)) {
                                                         var70 = 1242040467 ^ var51;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          var51 = 1882698584 ^ var51;
                                          var7 = var11;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1353958653) {
                                             break label438;
                                          }

                                          var51 ^= 1098987853;
                                       } else {
                                          label345:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                                case 109704510:
                                                   var51 ^= 1784559614;
                                                   break label345;
                                                case 536290414:
                                                default:
                                                   break label377;
                                                case 927622421:
                                                   break label345;
                                                case 967371952:
                                             }
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1555697303) {
                                       break label431;
                                    }

                                    var51 = m2570(var51, 763423442);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 36846918) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var53) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                                          case -1866816344:
                                             var51 = m2570(var51, 649610690);
                                             break;
                                          case -817715208:
                                             var51 = 759645608 ^ var51;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1518826823) {
                                          break label383;
                                       }

                                       var51 = m2570(var51, 1028252470);
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1245924099) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (358373441 ^ var51)) {
                           int var10000 = 487873519 ^ var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1781807704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (652582379 ^ var51)) {
                              var10000 = 110565175 ^ var51;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1526830144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (219821708 ^ var51)) {
                                 var10000 = 934723925 ^ var51;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -485214597) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (42118469 ^ var51)) {
                        int var92 = 596701 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1332547600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (684702670 ^ var51)) {
                           var92 = 951542795 ^ var51;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1329042184) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1455704351 ^ var51)) {
                     int var88 = 1331077971 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 578737059 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (410887829 ^ var51)) {
                        var88 = 1419500577 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1291064344 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (2084367165 ^ var51)) {
                           var88 = 359988660 ^ var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1212331361 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1880391019 ^ var51)) {
                              var88 = 2037344139 ^ var51;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -239841638) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (920437375 ^ var51)) {
                  int var83 = 827108812 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1353958653 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1318827912 ^ var51)) {
                     var83 = 1738528118 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1871890931 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (935962299 ^ var51)) {
                        var83 = 1443711299 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1332800960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1437559068 ^ var51)) {
                           var83 = 1139571326 ^ var51;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1518826823) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (841759113 ^ var51));

         int var74 = 689196171 ^ var51;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1994892243) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (78206710 ^ var51)) {
            int var77 = 1291759129 ^ var51;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -2144935430 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1029587662 ^ var51)) {
               var77 = 1028715690 ^ var51;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1555697303 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (922851555 ^ var51)) {
                  var77 = 1033887842 ^ var51;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public static EntityPlayer findTarget(double var0, boolean var2) {
      int var20 = 1546629945;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -511862326) {
         label218: {
            label217: {
               label216: {
                  label229: {
                     var20 = 770646380;
                     EntityPlayer var13;
                     if (f2478.objectMouseOver == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1870203745) {
                           break label218;
                        }

                        var20 = 2068857047;
                        var13 = null;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -629012805) {
                           break label216;
                        }

                        var20 = m2570(var20, 1999684378);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 133886781) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var22) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                              case 323475610:
                                 var20 = 23513479 ^ var20;
                                 break;
                              case 1661214312:
                                 var20 = m2570(var20, 1332654425);
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 410096802) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 323475610) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (428879686 ^ var20)) {
                                    int var10000 = 153517402 ^ var20;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 410096802
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1611732211 ^ var20)) {
                                       var10000 = 561505871 ^ var20;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }

                        label209:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                              case 32228080:
                                 var20 ^= 843228487;
                              case 1104820046:
                                 break label209;
                              case 1878724264:
                                 break;
                              case 1983076572:
                              default:
                                 break label218;
                           }
                        }
                     } else {
                        var20 = m2570(var20, 1140413084);
                        Entity var12 = f2478.objectMouseOver.entityHit;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1890819971) {
                           break label229;
                        }

                        var20 = 101323366 ^ var20;
                        var13 = asValidPlayer(var12, var0, var2);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1088621747) {
                           break label216;
                        }

                        var20 ^= 424736325;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1973109093) {
                        break label216;
                     }

                     var20 = 1294886308 ^ var20;
                     if (var13 == null) {
                        label192:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                              case 83855780:
                                 var20 ^= 1839562270;
                                 break label192;
                              case 970707248:
                                 break;
                              case 1356736983:
                              default:
                                 break label217;
                              case 1635300214:
                                 break label192;
                           }
                        }

                        EntityPlayer var17 = findClosest(var0, var2);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1908645046) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1908645046) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (136501889 ^ var20));

                           int var36 = 1234086167 ^ var20;
                           throw new IllegalAccessException("double");
                        }

                        int var35 = 1375386223 ^ var20;
                        return var17;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -484994119) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -484994119) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (218338092 ^ var20));

                        int var31 = 892516748 ^ var20;
                        throw new IOException("double");
                     }

                     var20 = 1136254477 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -19307565) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                              case 129554935:
                                 var20 ^= 332216339;
                              case 685604947:
                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 23767965) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var21) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                                       case 1622188875:
                                          var20 = 875772916 ^ var20;
                                          break;
                                       case 1777466931:
                                          var20 = 890966107 ^ var20;
                                          break;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1054245654) {
                                    int var30 = 1477974427 ^ var20;
                                    return var13;
                                 }
                                 break label217;
                              case 1258652782:
                                 break;
                              case 1837293384:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1777466931) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (1489888147 ^ var20));

                                 int var29 = 439605805 ^ var20;
                                 throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1890819971) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1917927438 ^ var20)) {
                        int var40 = 60751719 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -19307565 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (380906022 ^ var20)) {
                           var40 = 1796064290 ^ var20;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -629012805) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (957330008 ^ var20)) {
                     int var37 = 2001701396 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1973109093 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1334391894 ^ var20)) {
                        var37 = 789894296 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1088621747 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1195521490 ^ var20)) {
                           var37 = 832871449 ^ var20;
                           throw new IOException();
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1054245654) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1477446324 ^ var20)) {
                  int var32 = 2069280164 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1661214312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1921982157 ^ var20)) {
                     var32 = 1045417777 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 32092208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (227885846 ^ var20)) {
                        var32 = 1289614223 ^ var20;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1870203745) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (7949197 ^ var20));

         int var28 = 81740991 ^ var20;
         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -511862326) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1266948807
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1622188875
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 339293182
         );

         throw new IOException("double");
      }
   }

   public static EntityPlayer getMouseOverTarget(double var0) {
      int var17 = 70276356;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 562210848) {
         var17 = 766339524;
         if (f2478.objectMouseOver != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1835748897) {
               var17 = 894858971;
               MovingObjectPosition.MovingObjectType var8 = f2478.objectMouseOver.typeOfHit;
               MovingObjectPosition.MovingObjectType var3 = MovingObjectPosition.MovingObjectType.ENTITY;
               if (var8 == var3) {
                  var17 = m2570(var17, 2021719799);
                  Entity var11 = f2478.objectMouseOver.entityHit;
                  byte var4 = (byte)(1305905197 ^ var17);
                  return asValidPlayer(var11, var0, (boolean)var4);
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1431062823) {
                  return null;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1431062823) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (81326384 ^ var17)) {
                  int var10000 = 1441622549 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1835748897 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (301240326 ^ var17)) {
                     var10000 = 238971063 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1857306978 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1126191714 ^ var17)) {
                        var10000 = 64583905 ^ var17;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         } else {
            return null;
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 562210848) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1198137903);

         throw new RuntimeException("double");
      }
   }

   public static EntityPlayer asValidPlayer(Entity var0, double var1, boolean var3) {
      int var29 = 1203185294;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1035547762) {
         var29 = 1471201334;
         if (f2478.theWorld == null) {
            m2570(var29, 889183534);
            return null;
         } else {
            label207: {
               label206: {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1115291214) {
                     var29 = 857248465;
                     if (f2478.thePlayer == null) {
                        m2570(var29, 1347915721);
                        return null;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1731946871) {
                        break label206;
                     }

                     var29 = 77682395;
                     if (!(var0 instanceof EntityPlayer)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 621459160) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 621459160) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 104602464);

                           throw new IllegalAccessException("double");
                        }

                        return null;
                     }

                     var29 = m2570(var29, 53910030);
                     EntityPlayer var8 = (EntityPlayer)var0;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1019111080) {
                        var29 = 1530279408 ^ var29;
                        EntityPlayerSP var25 = f2478.thePlayer;
                        if (var8 != var25) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -451950294) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -451950294) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1670523084 ^ var29));

                              int var44 = 1751711295 ^ var29;
                              throw new IllegalAccessException("double");
                           }

                           var29 = 1777569759 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1433159727) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1433159727) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1141264812 ^ var29));

                              int var43 = 802695408 ^ var29;
                              throw new IOException("double");
                           }

                           var29 = 67863634 ^ var29;
                           if (m2567(var8, var3) != (827978408 ^ var29)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1966107327) {
                                 break label207;
                              }

                              var29 ^= 294423142;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 111920753) {
                                 break label206;
                              }

                              var29 = 556930266 ^ var29;
                              double var20 = m2568(var8);
                              double var52;
                              if (((var52 = var20 - var1) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1)) <= (31943700 ^ var29)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 255549600) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 255549600) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1405345236 ^ var29));

                                    int var40 = 478551671 ^ var29;
                                    throw new RuntimeException("double");
                                 }

                                 var29 = 1480781270 ^ var29;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -852750830) {
                                    break label206;
                                 }

                                 label193:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                                       case 229700290:
                                          var29 ^= 2012772301;
                                          break label193;
                                       case 1221548335:
                                          break;
                                       case 1527731818:
                                          break label193;
                                       case 1869018547:
                                       default:
                                          break label206;
                                    }
                                 }

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 165028576) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var30) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                                       case 1329138787:
                                          var29 = 1357461809 ^ var29;
                                          break;
                                       case 1928310905:
                                          var29 = m2570(var29, 391376562);
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -932133399) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -932133399) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (826594739 ^ var29));

                                       int var39 = 279528820 ^ var29;
                                       throw new RuntimeException("double");
                                    }

                                    m2570(var29, 899939405);
                                    return var8;
                                 }
                              }

                              var29 = 617739523 ^ var29;
                           } else {
                              label176:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                                    case 262043516:
                                       var29 ^= 342846399;
                                    case 1219034951:
                                       break label176;
                                    case 1462659541:
                                    default:
                                       break label207;
                                    case 2065528230:
                                 }
                              }
                           }
                        } else {
                           var29 = 2039963698 ^ var29;
                        }

                        Object var23 = null;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 699713721) {
                           int var45 = 698056167 ^ var29;
                           return (EntityPlayer)var23;
                        }
                        break label206;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1115291214) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1702772234 ^ var29)) {
                        int var10000 = 264116209 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1019111080 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (74477225 ^ var29)) {
                           var10000 = 1236776902 ^ var29;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 699713721) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (819009280 ^ var29)) {
                     int var46 = 1017255069 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 111920753 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1493892464 ^ var29)) {
                        var46 = 387311206 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1731946871 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (543137640 ^ var29)) {
                           var46 = 822842059 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -852750830 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1032618431 ^ var29)) {
                              var46 = 522031495 ^ var29;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1928310905 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1330658771 ^ var29)) {
                                 var46 = 1543473935 ^ var29;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1329138787 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1911309360 ^ var29)
                                    )
                                  {
                                    var46 = 1481586722 ^ var29;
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
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1701783424) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (637125267 ^ var29)) {
                  int var41 = 1653138147 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1966107327 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1597510018 ^ var29)) {
                     var41 = 1862441245 ^ var29;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1035547762) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1553983337);

         throw new RuntimeException("double");
      }
   }

   public static Vec3 getClosestPlayerPos(double var0) {
      int var114;
      label398: {
         label438: {
            label396: {
               label395: {
                  label394: {
                     label393: {
                        var114 = 1005797036;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == -543558303) {
                           var114 = 1076122348;
                           if (f2478.theWorld == null) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var114)) {
                                    case 205922445:
                                    case 611566857:
                                       return null;
                                    case 592607382:
                                       break;
                                    case 956495641:
                                    default:
                                       break label393;
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 19044194) {
                              break label394;
                           }

                           var114 = 457874569;
                           if (f2478.thePlayer == null) {
                              m2570(var114, 370001364);
                              return null;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -631970744) {
                              break label394;
                           }

                           var114 = 500931710;
                           if (f2478.getNetHandler() == null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == -287513616) {
                                 return null;
                              }
                              break label398;
                           }

                           label390:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var114)) {
                                 case 165241583:
                                    var114 = 1739438369;
                                 case 392624216:
                                    Vec3 var8 = null;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 1030605067) {
                                       break label394;
                                    }

                                    var114 = 621809457 ^ var114;
                                    double var9 = var0;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 367898754) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 367898754) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != (917452121 ^ var114));

                                       int var141 = 262294986 ^ var114;
                                       throw new IllegalAccessException("double");
                                    }

                                    var114 = 26898028 ^ var114;
                                    Iterator var11 = f2478.theWorld.playerEntities.iterator();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 423543778) {
                                       break label394;
                                    }

                                    var114 = 560017593 ^ var114;

                                    label384:
                                    while (var11.hasNext() != (1648814277 ^ var114)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 305612331) {
                                          break label390;
                                       }

                                       var114 = 484935366 ^ var114;
                                       EntityPlayer var12 = (EntityPlayer)var11.next();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -183799781) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -183799781) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != (213941213 ^ var114));

                                          int var137 = 1839911501 ^ var114;
                                          throw new IllegalAccessException("double");
                                       }

                                       var114 = 133710991 ^ var114;
                                       EntityPlayerSP var73 = f2478.thePlayer;
                                       if (var12 == var73) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -892775325) {
                                             break label395;
                                          }

                                          var114 = 860256588 ^ var114;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 1358601730) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 1358601730) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != (1119420266 ^ var114));

                                             int var125 = 597685055 ^ var114;
                                             throw new RuntimeException("double");
                                          }

                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var114)) {
                                                case 261945435:
                                                   var114 ^= 907276125;
                                                case 331506421:
                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var114) != 5820796) {
                                                         throw null;
                                                      }

                                                      throw new IllegalAccessException();
                                                   } catch (IllegalAccessException var111) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var114)) {
                                                         case -2094469832:
                                                            var114 = 1877955805 ^ var114;
                                                            break;
                                                         case -530193173:
                                                            var114 = 59176423 ^ var114;
                                                            break;
                                                         default:
                                                            throw new IOException("Error in hash");
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -61715501) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -61715501) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != (1492785182 ^ var114));

                                                         int var124 = 1712969847 ^ var114;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var114 = m2570(var114, 499950015);
                                                      continue label384;
                                                   }
                                                case 1260482638:
                                                default:
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 190871610) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != (1904108206 ^ var114));

                                                   int var10000 = 936861128 ^ var114;
                                                   throw new IllegalAccessException("double");
                                                case 1476178417:
                                             }
                                          }
                                       } else {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var114)) {
                                                case 186432310:
                                                   var114 ^= 45461632;
                                                   break;
                                                case 251682568:
                                                   continue;
                                                case 1324532986:
                                                default:
                                                   break label396;
                                                case 2040629610:
                                             }

                                             NetHandlerPlayClient var41 = f2478.getNetHandler();
                                             UUID var75 = var12.getUniqueID();
                                             if (var41.getPlayerInfo(var75) == null) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -547041181) {
                                                   break label395;
                                                }

                                                var114 ^= 1049303220;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 725358018) {
                                                   break label393;
                                                }

                                                label311:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var114)) {
                                                      case 108578851:
                                                         var114 ^= 1198404409;
                                                         break label311;
                                                      case 757699385:
                                                      default:
                                                         break label398;
                                                      case 1593554606:
                                                         break;
                                                      case 2060417458:
                                                         break label311;
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var114) != 32052321) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var112) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var114)) {
                                                      case -415239200:
                                                         var114 = 1030934570 ^ var114;
                                                         break;
                                                      case 273517576:
                                                         var114 = 597467095 ^ var114;
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 212431537) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 212431537) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != (1574265538 ^ var114));

                                                      int var133 = 1780740105 ^ var114;
                                                      throw new IOException("double");
                                                   }

                                                   var114 = 1137952403 ^ var114;
                                                   break;
                                                }
                                             }

                                             var114 = m2570(var114, 1109164677);
                                             double var44 = var12.posX;
                                             double var77 = f2478.thePlayer.posX;
                                             double var13 = var44 - var77;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -813644727) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -813644727) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != (1460300629 ^ var114));

                                                int var132 = 228949795 ^ var114;
                                                throw new IOException("double");
                                             }

                                             var114 = 1845359758 ^ var114;
                                             double var49 = var12.posY;
                                             double var81 = f2478.thePlayer.posY;
                                             double var15 = var49 - var81;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -1603313606) {
                                                break label438;
                                             }

                                             var114 = 1832204985 ^ var114;
                                             double var54 = var12.posZ;
                                             double var85 = f2478.thePlayer.posZ;
                                             double var17 = var54 - var85;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -909724175) {
                                                break label396;
                                             }

                                             var114 = 1192885146 ^ var114;
                                             double var60 = var13 * var13;
                                             double var91 = var15 * var15;
                                             double var62 = var60 + var91;
                                             double var95 = var17 * var17;
                                             double var19 = var62 + var95;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -251041501) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -251041501) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != (667117743 ^ var114));

                                                int var126 = 418465495 ^ var114;
                                                throw new IllegalAccessException("double");
                                             }

                                             var114 = 753855731 ^ var114;
                                             double var152;
                                             if (((var152 = var19 - var9) == 0.0 ? 0 : (var152 < 0.0 ? -1 : 1)) < (1389347287 ^ var114)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -1770123590) {
                                                   break label438;
                                                }

                                                var114 = 1486264755 ^ var114;
                                                var9 = var19;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 1389019936) {
                                                   break label394;
                                                }

                                                var114 = 789027115 ^ var114;
                                                double var100 = var12.posX;
                                                double var105 = var12.posY;
                                                double var107 = var12.posZ;
                                                Vec3 var71 = new Vec3(var100, var105, var107);
                                                var8 = var71;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 720767609) {
                                                   break label438;
                                                }

                                                var114 ^= 1359332506;
                                             } else {
                                                var114 ^= 647283714;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -1562890581) {
                                                break label438;
                                             }

                                             var114 = m2570(var114, 59289739);

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var114) != 136992949) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var113) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var114)) {
                                                   case -1955153256:
                                                      var114 = m2570(var114, 1330086580);
                                                      break;
                                                   case -1096963341:
                                                      var114 = m2570(var114, 704307385);
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -246763718) {
                                                   break label398;
                                                }

                                                var114 = m2570(var114, 1013955874);
                                                break;
                                             }
                                          }
                                       }
                                    }

                                    int var140 = 590014402 ^ var114;
                                    return var8;
                                 case 1738132426:
                                 default:
                                    break label395;
                                 case 1927230667:
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -543558303) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (465880176 ^ var114)) {
                              int var138 = 1847605762 ^ var114;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == 305612331 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (693685315 ^ var114)) {
                                 var138 = 178643867 ^ var114;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 725358018) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (1473663424 ^ var114)) {
                           int var150 = 1927697532 ^ var114;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == 1782237928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (807093301 ^ var114)) {
                              var150 = 1053100630 ^ var114;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != 1030605067) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (89103940 ^ var114)) {
                        int var145 = 1304898268 ^ var114;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == 423543778 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (888665094 ^ var114)) {
                           var145 = 389968510 ^ var114;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == 1389019936 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (1596053124 ^ var114)) {
                              var145 = 1272044443 ^ var114;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == -631970744 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (1337358139 ^ var114)
                                 )
                               {
                                 var145 = 2065141098 ^ var114;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == 19044194 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (914030551 ^ var114)
                                    )
                                  {
                                    var145 = 392717932 ^ var114;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -547041181) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (382939927 ^ var114)) {
                     int var134 = 714236986 ^ var114;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == -892775325 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (2041262825 ^ var114)) {
                        var134 = 2112597909 ^ var114;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == -530193173 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (627958670 ^ var114)) {
                           var134 = 1318865221 ^ var114;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -909724175) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != (1063863186 ^ var114));

            int var127 = 288849100 ^ var114;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -1603313606) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (1671047224 ^ var114)) {
               int var128 = 1780573579 ^ var114;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == -1770123590 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (187018005 ^ var114)) {
                  var128 = 1514520259 ^ var114;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == -1562890581 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (2058459875 ^ var114)) {
                     var128 = 872043756 ^ var114;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == 720767609 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (1749878358 ^ var114)) {
                        var128 = 1408267323 ^ var114;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) != -1955153256) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (1593406735 ^ var114)) {
            int var142 = 817929969 ^ var114;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == -287513616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (1647818446 ^ var114)) {
               var142 = 1697270011 ^ var114;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == -246763718 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var114) == (2081634762 ^ var114)) {
                  var142 = 109286180 ^ var114;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   private static boolean m2567(EntityPlayer var0, boolean var1) {
      int var24 = 1223584519;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1198741562) {
         var24 = 1740719673;
         if (var0.isDead) {
            var24 = m2570(var24, 1547875716);
            return (boolean)((byte)(998503357 ^ var24));
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1040855499) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -2082587320) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 372983147
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1040855499
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 2102215080
            );

            throw new RuntimeException("double");
         }

         var24 = 380205395;
         if (var0.deathTime <= 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1253324136) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -2065638286) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 643755458
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1253324136
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 710894492
               );

               throw new RuntimeException("double");
            }

            var24 = 2043898506;
            float var8 = var0.getHealth();
            if (!(var8 <= 0.0F)) {
               var24 = 271737125;
               if (C294.isFriend(var0)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -2121070296) {
                     return false;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -2121070296) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 123584836);

                  throw new RuntimeException("double");
               }

               var24 = m2570(var24, 961570249);
               if (C338.isBot(var0) != (694289644 ^ var24)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1259349857) {
                     var24 = 1049243579 ^ var24;
                     return (boolean)((byte)(401091415 ^ var24));
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1259349857) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (1430241976 ^ var24));

                  int var39 = 932791078 ^ var24;
                  throw new IOException("double");
               }

               var24 = m2570(var24, 1758532228);
               if (var1 != (1102255720 ^ var24)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 228111170) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 228111170) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (930885931 ^ var24));

                     int var38 = 214476714 ^ var24;
                     throw new IllegalAccessException("double");
                  }

                  var24 = 491712124 ^ var24;
                  if (C244.isSameTeam(var0) != (1560147988 ^ var24)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -403717982) {
                        var24 = 1283866557 ^ var24;
                        return (boolean)((byte)(276547497 ^ var24));
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -403717982) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (407879253 ^ var24)) {
                           int var36 = 1604938936 ^ var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1850819315 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (740441485 ^ var24)) {
                              var36 = 273606108 ^ var24;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  var24 = m2570(var24, 207741850);
               } else {
                  var24 = m2570(var24, 288296422);
               }

               return (boolean)((byte)(1352407951 ^ var24));
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -828681133) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -828681133) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1519876368);

               throw new RuntimeException("double");
            }

            var24 = 998503357;
            return (boolean)((byte)(998503357 ^ var24));
         }

         label158:
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
               case 199773625:
                  var24 = 998503357;
                  return (boolean)((byte)(998503357 ^ var24));
               case 1573522110:
                  return (boolean)((byte)(998503357 ^ var24));
               case 1804442923:
               default:
                  break label158;
               case 1978037355:
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1198741562) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1047597729 ^ var24)) {
            int var10000 = 639865218 ^ var24;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -601907735 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (342068615 ^ var24)) {
               var10000 = 1947896807 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1086235976 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (13137181 ^ var24)) {
                  var10000 = 599876840 ^ var24;
                  throw new IOException();
               }
            }
         }
      }
   }

   private static double m2568(EntityPlayer var0) {
      int var13 = 1250512424;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1414164802) {
         var13 = 1341937812;
         double var4 = C274.distanceToEntity(var0);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 2145567906) {
            return var4 * var4;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 2145567906) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1688043007 ^ var13)) {
            int var10000 = 268577846 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1414164802 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (74639872 ^ var13)) {
               var10000 = 466440043 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 528772513 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (327776948 ^ var13)) {
                  var10000 = 908310758 ^ var13;
                  throw new IOException();
               }
            }
         }
      }
   }

   public static Comparator<EntityPlayer> closestFirst() {
      return Comparator.comparingDouble(C400::m2568);
   }

   static {
      f2482[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2482[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f2482[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f2482[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f2482[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f2482[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f2482[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f2482[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f2482[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2482[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f2482[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f2482[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f2482[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var6 = 7979076;
      int var3 = new Random(7138455874610331238L).nextInt();
      f2479 = 1050606703 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 63832608) {
         f2478 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 63832608) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1788317981
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -517601661
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 472997873
         );

         throw new IOException();
      }
   }

   public static String vlwvhlwaqf(byte[] var0, int var1) {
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
         byte[] var28 = f2481;
         int var35 = f2481.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m2569() {
      return new byte[]{88, 14, 18, 27, 85, 9, 63, 31, 59, 59, 37, 15, 114, 106, 5, 74, 63, 14, 1, 9, 18, 21, 55};
   }

   private static int m2570(int var0, int var1) {
      return var0 ^ var1;
   }
}
