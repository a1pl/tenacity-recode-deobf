package a.modules.impl.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C29 extends C72 {
   private final C52 f129;
   private final C60 f130;
   private final C311 f131;
   private boolean f132;
   private double f133;
   private final List<Packet> f134;
   private static int f135;
   private transient int f136;
   private static String[] f137 = new String[17];

   public C29() {
      C16 var3 = C16.PLAYER;
      super("AntiVoid", var3, "saves you from the void");
      this.f136 = 695034787 ^ f135;
      String[] var32 = new String[]{"Watchdog"};
      C52 var16 = new C52("Mode", "Watchdog", var32);
      this.f129 = var16;
      C60 var17 = new C60("Fall Distance", 3.0, 20.0, 1.0, 0.5);
      this.f130 = var17;
      C311 var18 = new C311();
      this.f131 = var18;
      ArrayList var19 = new ArrayList();
      this.f134 = var19;
      C41[] var21 = new C41[2];
      C52 var29 = this.f129;
      var21[0] = var29;
      C60 var31 = this.f130;
      var21[1] = var31;
      this.addSettings(var21);
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var75;
      label523: {
         label513: {
            label462: {
               label461: {
                  label514: {
                     label459: {
                        label458: {
                           label457: {
                              var75 = 1624229883;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 108937179) {
                                 var75 = 813019737;
                                 C52 var8 = this.f129;
                                 String var3 = rikxqocjsr(m131(), m130(), var75);
                                 if (!var8.is(var3)) {
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -2085776695) {
                                    break label457;
                                 }

                                 var75 = 1950169937;
                                 C342 var11 = C359.INSTANCE.getModuleCollection();
                                 if (var11.getModule(C197.class).isEnabled()) {
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1578509685) {
                                    break label458;
                                 }

                                 var75 = 2116627353;
                                 if (!(var1.getPacket() instanceof C03PacketPlayer)) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                          case 74431057:
                                          case 1405660243:
                                             return;
                                          case 1114814163:
                                          default:
                                             break label459;
                                          case 1454384120:
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -246850357) {
                                    break label514;
                                 }

                                 var75 = 1588143370;
                                 if (this.m129()) {
                                    var75 = 48877475;
                                    double var63 = mc.thePlayer.posY;
                                    this.f133 = var63;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 391019800) {
                                       var75 = 1008203048;
                                       if (!this.f134.isEmpty()) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -524310207) {
                                             var75 = 1984399542;
                                             List var52 = this.f134;
                                             Consumer var65 = C73::sendPacketNoEvent;
                                             var52.forEach(var65);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -1304672845) {
                                                var75 = 406051999;
                                                this.f134.clear();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1046551304) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1046551304) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 999657842);

                                                   throw new IOException("double");
                                                }

                                                return;
                                             }
                                             break label461;
                                          }
                                       } else {
                                          label389:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                                case 74340074:
                                                case 690939857:
                                                   return;
                                                case 1095770501:
                                                default:
                                                   break label389;
                                                case 1919332749:
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -524310207) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 1818714531);

                                       throw new IllegalAccessException("double");
                                    }
                                    break label514;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -179754926) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -179754926) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 1999374055);

                                    throw new IOException("double");
                                 }

                                 var75 = 586470977;
                                 double var23 = mc.thePlayer.fallDistance;
                                 double var68 = this.f130.getValue();
                                 if (!(var23 < var68)) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                          case 62553577:
                                             var75 = 2122161745;
                                          case 678787187:
                                             if (this.f134.isEmpty() != (2122161745 ^ var75)) {
                                                m132(var75, 198663759);
                                                return;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -202575221) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -202575221) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (339458800 ^ var75));

                                                int var101 = 2036675859 ^ var75;
                                                throw new IOException("double");
                                             }

                                             var75 = 1483397863 ^ var75;
                                             Iterator var5 = this.f134.iterator();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 817505713) {
                                                break label513;
                                             }

                                             for (var75 = 921577242 ^ var75; var5.hasNext() != (284779436 ^ var75); var75 = m132(var75, 264897687)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -2016731808) {
                                                   break label514;
                                                }

                                                label479: {
                                                   var75 = 1501148850 ^ var75;
                                                   Packet var6 = (Packet)var5.next();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 1275504882) {
                                                      var75 ^= 1350818931;
                                                      C03PacketPlayer var7 = (C03PacketPlayer)var6;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -937931928) {
                                                         var75 = 2103522107 ^ var75;
                                                         double var59 = this.f133;
                                                         var7.setY(var59);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 588370611) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 588370611) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (1922013446 ^ var75));

                                                            int var94 = 1811267269 ^ var75;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         var75 = 1886185960 ^ var75;
                                                         C73.sendPacketNoEvent(var6);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1602839056) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1602839056) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (1213276959 ^ var75));

                                                            int var93 = 326246224 ^ var75;
                                                            throw new IOException("double");
                                                         }

                                                         var75 = 1326655842 ^ var75;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -655370526) {
                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1386872589) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1490184206 ^ var75)) {
                                                                  int var91 = 1011650886 ^ var75;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -655370526
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1176234483 ^ var75)) {
                                                                     var91 = 189008283 ^ var75;
                                                                     throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         label343:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                                               case 9063703:
                                                                  var75 ^= 2078875671;
                                                                  break label479;
                                                               case 1123440282:
                                                               default:
                                                                  break label343;
                                                               case 1549344479:
                                                                  break;
                                                               case 1721389040:
                                                                  break label479;
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -937931928) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (694896812 ^ var75)) {
                                                         int var89 = 1386443055 ^ var75;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 1275504882
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1916769461 ^ var75)) {
                                                            var89 = 1675341142 ^ var75;
                                                            throw new RuntimeException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75) != 265963293) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var74) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var75)) {
                                                      case -1264938325:
                                                         var75 = 1772107118 ^ var75;
                                                         break;
                                                      case 128374361:
                                                         var75 = 1070054896 ^ var75;
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -107267624) {
                                                      break label458;
                                                   }
                                                }
                                             }

                                             label381:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                                   case 14885348:
                                                      var75 ^= 1214252311;
                                                      break label381;
                                                   case 311811253:
                                                   default:
                                                      break label523;
                                                   case 1017731125:
                                                      break label381;
                                                   case 2052811946:
                                                }
                                             }

                                             this.f134.clear();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -993315366) {
                                                break label523;
                                             }

                                             label373:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                                   case 143739592:
                                                   default:
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1098616614) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (1284646647 ^ var75));

                                                      int var97 = 574669291 ^ var75;
                                                      throw new IOException("double");
                                                   case 195653523:
                                                      var75 ^= 990235140;
                                                      break label373;
                                                   case 219315710:
                                                      break;
                                                   case 1458486558:
                                                      break label373;
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75) != 16772398) {
                                                   throw null;
                                                }

                                                throw new RuntimeException();
                                             } catch (RuntimeException var73) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var75)) {
                                                   case -724292534:
                                                      var75 = 996807792 ^ var75;
                                                      break;
                                                   case 484795899:
                                                      var75 = 40648006 ^ var75;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 260345803) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 260345803) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (1971278730 ^ var75));

                                                   int var96 = 1371285074 ^ var75;
                                                   throw new IOException("double");
                                                }
                                             }

                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                                   case 230849314:
                                                      int var95 = 341463527 ^ var75;
                                                      return;
                                                   case 923036047:
                                                      return;
                                                   case 1547402717:
                                                      break;
                                                   case 1709372590:
                                                   default:
                                                      break label513;
                                                }
                                             }
                                          case 466885106:
                                          default:
                                             break label462;
                                          case 1189592582:
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 396800521) {
                                    break label462;
                                 }

                                 var75 = 1364545458;
                                 var1.cancel();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1968538222) {
                                    break label461;
                                 }

                                 var75 = 1764467975;
                                 List var28 = this.f134;
                                 Packet var57 = var1.getPacket();
                                 var28.add(var57);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 1230841915) {
                                    var75 = m132(var75, 1056647964);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75) != 170148996) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var72) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var75)) {
                                          case -1200404104:
                                             var75 = 1767178380 ^ var75;
                                             break;
                                          case -1098616614:
                                             var75 = 697034680 ^ var75;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -220508901) {
                                       break label459;
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                          case 80831216:
                                             int var88 = 200387005 ^ var75;
                                             return;
                                          case 893489238:
                                             break;
                                          case 1459644005:
                                             return;
                                          case 1983493179:
                                          default:
                                             break label457;
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 108937179) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1415472623 ^ var75)) {
                                    int var10000 = 669175901 ^ var75;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 1230841915
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1786863473 ^ var75)) {
                                       var10000 = 980992641 ^ var75;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1264938325) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1639599411 ^ var75)) {
                                 int var112 = 660701917 ^ var75;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -2085776695 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (440460774 ^ var75)
                                    )
                                  {
                                    var112 = 306682300 ^ var75;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -107267624) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (714967709 ^ var75)) {
                              int var109 = 1952226981 ^ var75;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -1578509685 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1430132707 ^ var75)) {
                                 var109 = 1498521156 ^ var75;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -1200404104
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1467983464 ^ var75)) {
                                    var109 = 1170885109 ^ var75;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -220508901) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (823236555 ^ var75));

                     int var108 = 1857278012 ^ var75;
                     throw new RuntimeException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -724292534) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (113968986 ^ var75)) {
                        int var104 = 2007418848 ^ var75;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -246850357 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1515353021 ^ var75)) {
                           var104 = 565013919 ^ var75;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 391019800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (595080186 ^ var75)) {
                              var104 = 7014419 ^ var75;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -2016731808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (214445854 ^ var75)) {
                                 var104 = 2028794321 ^ var75;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1304672845) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1159966901 ^ var75)) {
                     int var102 = 2091373639 ^ var75;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -1968538222 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (457775284 ^ var75)) {
                        var102 = 1414378538 ^ var75;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 396800521) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 838512793);

            throw new IOException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 817505713) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (1667578208 ^ var75));

         int var100 = 1548203308 ^ var75;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 128374361) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1560687621 ^ var75)) {
            int var98 = 332450758 ^ var75;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -993315366 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1104663540 ^ var75)) {
               var98 = 239222412 ^ var75;
               throw new IOException("double");
            }
         }
      }
   }

   private boolean m129() {
      int var42 = 2075895913;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -572701877) {
         var42 = 329165687;
         double var11 = mc.thePlayer.posY;
         if (var11 < 0.0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1661641800) {
               return false;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1661641800) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 302483182);

               throw new IllegalAccessException("double");
            }
         } else {
            var42 = 1142114055;
            int var8 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 546977850) {
               var42 = 1509508599;

               while (true) {
                  int var30 = (int)mc.thePlayer.posY;
                  byte var36 = (byte)(1509508597 ^ var42);
                  int var31 = var30 + var36;
                  if (var8 >= var31) {
                     var42 = 1924196281 ^ var42;
                     return (boolean)((byte)(726245966 ^ var42));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -808833094) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -808833094) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (503248261 ^ var42));

                     int var60 = 1213905643 ^ var42;
                     throw new RuntimeException("double");
                  }

                  var42 = 829617309 ^ var42;
                  AxisAlignedBB var18 = mc.thePlayer.getEntityBoundingBox();
                  double var39 = -var8;
                  AxisAlignedBB var9 = var18.offset(0.0, var39, 0.0);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1146981203) {
                     var42 = 358796779 ^ var42;
                     WorldClient var21 = mc.theWorld;
                     EntityPlayerSP var35 = mc.thePlayer;
                     if (var21.getCollidingBoundingBoxes(var35, var9).isEmpty() == (2112453761 ^ var42)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -280239093) {
                           var42 = 1397470736 ^ var42;
                           return (boolean)((byte)(782420624 ^ var42));
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -280239093) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (251797028 ^ var42));

                        int var59 = 1853667480 ^ var42;
                        throw new RuntimeException("double");
                     }

                     var42 = m132(var42, 1223808722);
                     var8 += 890808913 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1463463271) {
                        var42 = 969877604 ^ var42;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 148996253) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var43) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                              case -1306858239:
                                 var42 = 292377749 ^ var42;
                                 break;
                              case 1723601336:
                                 var42 = m132(var42, 737774338);
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 963660201) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 844987336) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (490600886 ^ var42)) {
                                    int var55 = 450983087 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1723601336
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1839357221 ^ var42)) {
                                       var55 = 1533817043 ^ var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1964397705
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (457867814 ^ var42)) {
                                          var55 = 1714201575 ^ var42;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 963660201
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (789550746 ^ var42)) {
                                             var55 = 1186445152 ^ var42;
                                             throw new RuntimeException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           var42 = 2128039106 ^ var42;
                           continue;
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1463463271) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1280942309 ^ var42));

                     int var54 = 2032893880 ^ var42;
                     throw new RuntimeException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1146981203) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (607197925 ^ var42));

                  int var10000 = 1689753436 ^ var42;
                  throw new RuntimeException("double");
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 546977850) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1632318924);

               throw new IOException("double");
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -572701877) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 292984280);

         throw new IOException("double");
      }
   }

   static {
      f137[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f137[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f137[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f137[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f137[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f137[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f137[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f137[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f137[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f137[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f137[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f137[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f137[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f137[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f137[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f137[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f137[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(-8143685563864982931L).nextInt();
      f135 = 1518702015 ^ var3;
   }

   public static String rikxqocjsr(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m130() {
      return new byte[]{
         61,
         117,
         3,
         72,
         115,
         107,
         86,
         55,
         126,
         34,
         55,
         96,
         126,
         103,
         7,
         8,
         95,
         32,
         65,
         14,
         122,
         13,
         74,
         112,
         68,
         16,
         112,
         55,
         112,
         117,
         49,
         118,
         63,
         108,
         122,
         79,
         111,
         60,
         88,
         90,
         124,
         78,
         8,
         4,
         93,
         93,
         100,
         59,
         120,
         81,
         38,
         6,
         74,
         109,
         116,
         31,
         60,
         4,
         16,
         45,
         6,
         3,
         5,
         30,
         116
      };
   }

   private static byte[] m131() {
      return new byte[]{-5, -69, 48, 47, 66, 51, 97, 112, 73, 121, 6, 59, 78, 50, 62, 80, 108, 112};
   }

   private static int m132(int var0, int var1) {
      return var0 ^ var1;
   }
}
