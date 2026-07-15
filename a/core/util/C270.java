package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C270 {
   public boolean attacking;
   public boolean digging;
   public boolean placing;
   public boolean swapping;
   public boolean swinging;
   public boolean inventory;
   private static int f1569;
   private transient int f1570;
   private static String f1571 = ByteBuffer.wrap(m1372()).asCharBuffer().toString();
   private static String[] f1572 = new String[15];

   public C270() {
      int var16 = 557293594;
      this.f1570 = 1802456457 ^ f1569;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
            case 6022917:
               var16 = 1218679765;
            case 28859047:
               var16 = 2011616027 ^ var16;
               this.attacking = false;
               var16 = 1256299193 ^ var16;
               this.digging = false;
               var16 = 893734161 ^ var16;
               this.placing = false;
               var16 = 416385531 ^ var16;
               this.swapping = false;
               var16 = 826972828 ^ var16;
               this.swinging = false;
               int var10000 = 1027600547 ^ var16;
               this.inventory = false;
               return;
            case 220909318:
            default:
               throw new IOException();
            case 261824647:
         }
      }
   }

   public void handlePacket(Packet<?> var1) {
      int var55;
      label354: {
         label353: {
            label352: {
               label351: {
                  label387: {
                     label349: {
                        label348: {
                           label388: {
                              label368: {
                                 var55 = 605494575;
                                 label335:
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 548989305) {
                                    var55 = 229474638;
                                    if (var1 instanceof C02PacketUseEntity) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1835797104) {
                                          break label351;
                                       }

                                       var55 = 1963511468;
                                       C02PacketUseEntity var6 = (C02PacketUseEntity)var1;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1471777437) {
                                          break label354;
                                       }

                                       var55 = 1329525941;
                                       if (isAttackAction(var6.getAction())) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 2046272938) {
                                             break label349;
                                          }

                                          var55 = 1513670630;
                                          boolean var3 = true;
                                          this.attacking = var3;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -775536846) {
                                             break label368;
                                          }

                                          var55 = 655809042;
                                       } else {
                                          var55 = 655809042;
                                       }
                                    } else {
                                       label342:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                             case 176170794:
                                                var55 = 655809042;
                                                break label342;
                                             case 208943889:
                                             default:
                                                break label368;
                                             case 1757411516:
                                                break;
                                             case 2083876294:
                                                break label342;
                                          }
                                       }
                                    }

                                    if (var1 instanceof C07PacketPlayerDigging != (655809042 ^ var55)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 951505041) {
                                          break label354;
                                       }

                                       var55 ^= 1290435501;
                                       byte var40 = (byte)(1811718590 ^ var55);
                                       this.digging = (boolean)var40;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1608846843) {
                                          break label353;
                                       }

                                       var55 ^= 273268471;
                                    } else {
                                       var55 = m1373(var55, 1554236762);
                                    }

                                    if (var1 instanceof C08PacketPlayerBlockPlacement != (2075467592 ^ var55)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -576128445) {
                                          break label352;
                                       }

                                       var55 = 1068507028 ^ var55;
                                       byte var41 = (byte)(1141178589 ^ var55);
                                       this.placing = (boolean)var41;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 539494114) {
                                          break label335;
                                       }

                                       var55 = 635353004 ^ var55;
                                    } else {
                                       label324:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                             case 263100206:
                                                var55 ^= 443459640;
                                             case 1008150172:
                                                break label324;
                                             case 1523635760:
                                                break;
                                             case 1575767229:
                                             default:
                                                break label388;
                                          }
                                       }
                                    }

                                    if (var1 instanceof C09PacketHeldItemChange != (1641789296 ^ var55)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 249412483) {
                                          break label351;
                                       }

                                       var55 ^= 1914654950;
                                       byte var42 = (byte)(331671447 ^ var55);
                                       this.swapping = (boolean)var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1641595728) {
                                          break label354;
                                       }

                                       var55 ^= 1163005111;
                                    } else {
                                       var55 ^= 927816785;
                                    }

                                    if (var1 instanceof C0APacketAnimation != (1452731169 ^ var55)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1263052534) {
                                          break label351;
                                       }

                                       var55 ^= 1090104609;
                                       byte var43 = (byte)(376391169 ^ var55);
                                       this.swinging = (boolean)var43;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1283837952) {
                                          break label387;
                                       }

                                       var55 ^= 1152609611;
                                    } else {
                                       var55 ^= 72007786;
                                    }

                                    label364: {
                                       if (var1 instanceof C0DPacketCloseWindow == (1390160715 ^ var55)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1763616166) {
                                             break label387;
                                          }

                                          var55 ^= 1174414494;
                                          if (var1 instanceof C0EPacketClickWindow == (349966293 ^ var55)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1495236952) {
                                                break label351;
                                             }

                                             var55 = 836808297 ^ var55;
                                             if (var1 instanceof C16PacketClientStatus == (624730556 ^ var55)) {
                                                var55 = 1218671771 ^ var55;
                                                break label364;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 702877153) {
                                                break label335;
                                             }

                                             var55 = 1104436497 ^ var55;
                                             C16PacketClientStatus var29 = (C16PacketClientStatus)var1;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 659023211) {
                                                break label352;
                                             }

                                             var55 ^= 1876758932;
                                             C16PacketClientStatus.EnumState var30 = var29.getStatus();
                                             C16PacketClientStatus.EnumState var44 = C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT;
                                             if (var30 != var44) {
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                                      case 95973547:
                                                         var55 ^= 1722431518;
                                                         break label364;
                                                      case 98254606:
                                                      default:
                                                         break label387;
                                                      case 191013446:
                                                         break;
                                                      case 892179694:
                                                         break label364;
                                                   }
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1504668104) {
                                                break label353;
                                             }

                                             var55 = 1952389561 ^ var55;
                                          } else {
                                             var55 = 1807154005 ^ var55;
                                          }
                                       } else {
                                          var55 = m1373(var55, 766959563);
                                       }

                                       byte var45 = (byte)(2137715841 ^ var55);
                                       this.inventory = (boolean)var45;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -78142461) {
                                          break label348;
                                       }

                                       var55 = 318054823 ^ var55;
                                    }

                                    if (var1 instanceof C03PacketPlayer == (1839191335 ^ var55)) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                             case 73777508:
                                                int var85 = 1356004054 ^ var55;
                                                return;
                                             case 240199344:
                                                break;
                                             case 280159664:
                                                return;
                                             case 580327135:
                                             default:
                                                break label349;
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1828628795) {
                                       var55 ^= 1525958310;
                                       byte var46 = (byte)(929796993 ^ var55);
                                       this.attacking = (boolean)var46;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1151558647) {
                                          var55 = 1836689979 ^ var55;
                                          byte var47 = (byte)(1511143866 ^ var55);
                                          this.digging = (boolean)var47;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -795750958) {
                                             var55 = 1345927048 ^ var55;
                                             byte var48 = (byte)(170593842 ^ var55);
                                             this.placing = (boolean)var48;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1364750736) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1364750736) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (919640978 ^ var55));

                                                int var83 = 646337407 ^ var55;
                                                throw new IOException("double");
                                             }

                                             var55 = 2050795847 ^ var55;
                                             byte var49 = (byte)(1880598389 ^ var55);
                                             this.swapping = (boolean)var49;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -2135082069) {
                                                var55 = 334429246 ^ var55;
                                                byte var50 = (byte)(1677286219 ^ var55);
                                                this.swinging = (boolean)var50;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 533387867) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 533387867) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (989490628 ^ var55));

                                                   int var82 = 339810115 ^ var55;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var55 = 679311834 ^ var55;
                                                byte var51 = (byte)(1266950801 ^ var55);
                                                this.inventory = (boolean)var51;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1545671818) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1545671818) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (695606628 ^ var55));

                                                   int var81 = 1797364298 ^ var55;
                                                   throw new RuntimeException("double");
                                                }

                                                int var80 = 1992887648 ^ var55;
                                                return;
                                             }
                                             break label387;
                                          }
                                          break label348;
                                       }
                                    }
                                    break label388;
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 548989305) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1001001623 ^ var55)) {
                                       int var67 = 1678373809 ^ var55;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 702877153
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (2108125414 ^ var55)) {
                                          var67 = 45397123 ^ var55;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 539494114
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1570708774 ^ var55)) {
                                             var67 = 13941768 ^ var55;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -775536846) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1138544334 ^ var55));

                              int var10000 = 2020418204 ^ var55;
                              throw new IOException("double");
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1151558647) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (372854937 ^ var55)) {
                                 int var74 = 572921196 ^ var55;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1828628795 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (849032681 ^ var55)) {
                                    var74 = 1147990865 ^ var55;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -795750958) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (54251596 ^ var55)) {
                              int var86 = 41115434 ^ var55;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -78142461 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (747103061 ^ var55)) {
                                 var86 = 381020239 ^ var55;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 2046272938) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (286932177 ^ var55));

                     int var84 = 28004970 ^ var55;
                     throw new RuntimeException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -2135082069) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1259475692 ^ var55)) {
                        int var76 = 77492744 ^ var55;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -362184823 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1309484571 ^ var55)) {
                           var76 = 2114518569 ^ var55;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1283837952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1282960959 ^ var55)) {
                              var76 = 1962349046 ^ var55;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1763616166 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1310375555 ^ var55)) {
                                 var76 = 1805622962 ^ var55;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1263052534) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (595962766 ^ var55)) {
                     int var70 = 1879810480 ^ var55;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1835797104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1808080261 ^ var55)) {
                        var70 = 755685288 ^ var55;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 249412483 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (225994693 ^ var55)) {
                           var70 = 605939071 ^ var55;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1495236952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (823742449 ^ var55)) {
                              var70 = 1408565256 ^ var55;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -576128445) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (319460928 ^ var55)) {
                  int var65 = 1210343355 ^ var55;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 659023211 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (738612088 ^ var55)) {
                     var65 = 788072483 ^ var55;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1504668104) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (458923235 ^ var55)) {
               int var63 = 914174806 ^ var55;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1608846843 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (318305160 ^ var55)) {
                  var63 = 944972881 ^ var55;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1641595728) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1274358267 ^ var55)) {
            int var60 = 1508087614 ^ var55;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1471777437 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1804725970 ^ var55)) {
               var60 = 380213709 ^ var55;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 951505041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (745321149 ^ var55)) {
                  var60 = 1388568116 ^ var55;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   static boolean isAttackAction(C02PacketUseEntity.Action var0) {
      int var6;
      label109: {
         var6 = 747466172;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1684762081) {
            var6 = 1475472099;
            C02PacketUseEntity.Action var2 = C02PacketUseEntity.Action.ATTACK;
            if (var0 == var2) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1081125094) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1081125094) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1741682142);

                  throw new IllegalAccessException("double");
               }

               var6 = 1317955133;
               byte var3 = 1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1953706474) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6)) {
                        case 137603224:
                           var6 = 2012800933;
                        case 461752:
                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6) != 141702967) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var7) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var6)) {
                                 case -1077461717:
                                    var6 ^= 1097959919;
                                    break;
                                 case 925518529:
                                    var6 = m1373(var6, 275523346);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1270123951) {
                              m1373(var6, 1195391654);
                              return (boolean)var3;
                           }
                           break label109;
                        case 481587514:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 925518529) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1104933710);

                           throw new RuntimeException("double");
                        case 1185205157:
                     }
                  }
               }
            } else {
               label105:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6)) {
                     case 174383334:
                        var6 = 706847701;
                        break label105;
                     case 286515912:
                     default:
                        break label109;
                     case 367261950:
                        break label105;
                     case 1434755902:
                  }
               }

               byte var14 = (byte)(706847701 ^ var6);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1359814313) {
                  int var13 = 1541994297 ^ var6;
                  return (boolean)var14;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1077461717) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1367305080 ^ var6)) {
               int var8 = 89079637 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1359814313 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1849616427 ^ var6)) {
                  var8 = 1993324709 ^ var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1953706474 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1769221379 ^ var6)) {
                     var8 = 1876649533 ^ var6;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1907710109 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (266763437 ^ var6)) {
                        var8 = 1247550031 ^ var6;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1684762081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (115354751 ^ var6)) {
                           var8 = 1183892708 ^ var6;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1270123951) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != (148336068 ^ var6));

      int var10000 = 1589607694 ^ var6;
      throw new RuntimeException("double");
   }

   static {
      f1572[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f1572[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f1572[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f1572[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f1572[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f1572[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f1572[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f1572[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f1572[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f1572[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f1572[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f1572[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f1572[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f1572[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f1572[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var3 = new Random(-8021062509374610836L).nextInt();
      f1569 = -992366433 ^ var3;
   }

   public static String wywszgwaom(byte[] var0, int var1) {
      byte[] var8 = Integer.toString(var1).getBytes();
      byte var16 = var0[0];
      int var17 = var16 & 255;
      int var18 = var17 << 24;
      byte var39 = var0[1];
      int var40 = var39 & 255;
      int var41 = var40 << 16;
      int var19 = var18 | var41;
      byte var43 = var0[2];
      int var44 = var43 & 255;
      int var45 = var44 << 8;
      int var20 = var19 | var45;
      byte var47 = var0[3];
      int var48 = var47 & 255;
      int var9 = var20 | var48;
      byte var23 = var0[4];
      int var24 = var23 & 255;
      int var25 = var24 << 24;
      byte var53 = var0[5];
      int var54 = var53 & 255;
      int var55 = var54 << 16;
      int var26 = var25 | var55;
      byte var57 = var0[6];
      int var58 = var57 & 255;
      int var59 = var58 << 8;
      int var27 = var26 | var59;
      byte var61 = var0[7];
      int var62 = var61 & 255;
      int var10 = var27 | var62;
      String var29 = f1571;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var89 = StandardCharsets.UTF_16BE;
            return new String(var11, var89);
         }

         byte var86 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var91 = var8[var92];
         byte var88 = (byte)(var86 ^ var91);
         var11[var12] = var88;
         var12++;
      }
   }

   private static byte[] m1372() {
      return new byte[0];
   }

   private static int m1373(int var0, int var1) {
      return var1 ^ var0;
   }
}
