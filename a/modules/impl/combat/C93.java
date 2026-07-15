package a.modules.impl.combat;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.item.ItemBow;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.lwjgl.input.Mouse;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C93 extends C72 {
   private final C52 f510;
   private final C60 f511;
   private final C311 f512;
   private static int f513;
   private transient int f514;
   private static String[] f515 = new String[19];

   @Override
   public void onMotionEvent(C108 var1) {
      int var96;
      label525: {
         label524: {
            label523: {
               label522: {
                  label521: {
                     label520: {
                        label519: {
                           label569: {
                              var96 = 1496655481;
                              label508:
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -911658038) {
                                 var96 = 2135875844;
                                 if (mc.thePlayer.getCurrentEquippedItem() == null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -92862429) {
                                       return;
                                    }
                                    break label569;
                                 }

                                 label515:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                       case 111717561:
                                          var96 = 2142632158;
                                          break label515;
                                       case 133087564:
                                       default:
                                          break label508;
                                       case 1097545419:
                                          break;
                                       case 1619806166:
                                          break label515;
                                    }
                                 }

                                 label570: {
                                    label503: {
                                       label571: {
                                          label572: {
                                             C311 var16 = this.f512;
                                             long var61 = this.f511.getValue().longValue();
                                             long var63 = var61 * 250L;
                                             label492:
                                             if (var16.hasTimeElapsed(var63) != (2142632158 ^ var96)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -38811917) {
                                                   break label572;
                                                }

                                                byte var11;
                                                var96 = 1217887228 ^ var96;
                                                String var10 = this.f510.getMode();
                                                var11 = (byte)(-925008675 ^ var96);
                                                int var23 = var10.hashCode();
                                                label489:
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23 ^ var96)) {
                                                   case 63153932:
                                                      var96 = 1052702773 ^ var96;
                                                      String var74 = aihceytsaq(m363(), m362(), var96);
                                                      if (var10.equals(var74) != (161250071 ^ var96)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1290000568) {
                                                            break label524;
                                                         }

                                                         var96 = 1373412478 ^ var96;
                                                         var11 = (byte)(1480648552 ^ var96);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1039713462) {
                                                            break label525;
                                                         }

                                                         var96 = 626636868 ^ var96;
                                                         break;
                                                      } else {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                               case 43984864:
                                                                  var96 ^= 1954882618;
                                                                  break label489;
                                                               case 129760879:
                                                               default:
                                                                  break label521;
                                                               case 432365931:
                                                                  break label489;
                                                               case 632426603:
                                                            }
                                                         }
                                                      }
                                                   case 136030165:
                                                      var96 = m365(var96, 134981068);
                                                      String var65 = aihceytsaq(m364(), m362(), var96);
                                                      if (var10.equals(var65) != (1059661550 ^ var96)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -112642191) {
                                                            break label524;
                                                         }

                                                         var96 = 321879102 ^ var96;
                                                         var11 = (byte)(738613968 ^ var96);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1613944449) {
                                                            break label525;
                                                         }

                                                         label485:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                               case 88892405:
                                                                  var96 ^= 99499974;
                                                               case 194600770:
                                                                  break label485;
                                                               case 975163563:
                                                                  break;
                                                               case 2006186044:
                                                               default:
                                                                  break label519;
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96) != 20081202) {
                                                               throw null;
                                                            }

                                                            throw new RuntimeException();
                                                         } catch (RuntimeException var92) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var96)) {
                                                               case 1329801393:
                                                                  var96 = 1500650790 ^ var96;
                                                                  break;
                                                               case 1848458099:
                                                                  var96 = 492822366 ^ var96;
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -2066497149) {
                                                            break label523;
                                                         }

                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                               case 170604615:
                                                                  var96 ^= 226699037;
                                                               case 253350712:
                                                                  break label489;
                                                               case 921930164:
                                                                  break;
                                                               case 1404701171:
                                                               default:
                                                                  break label572;
                                                            }
                                                         }
                                                      } else {
                                                         var96 = m365(var96, 1110473155);
                                                         break;
                                                      }
                                                   default:
                                                      var96 = 1245436943 ^ var96;
                                                }

                                                label453:
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11 ^ var96)) {
                                                   case 39933308:
                                                      var96 ^= 328175457;
                                                      if (Mouse.isButtonDown((byte)(1855377485 ^ var96)) == (1855377484 ^ var96)) {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                               case 105143557:
                                                                  var96 ^= 1212139450;
                                                               case 552807287:
                                                                  break label453;
                                                               case 1062905882:
                                                                  break;
                                                               case 1210312095:
                                                               default:
                                                                  break label503;
                                                            }
                                                         }
                                                      } else {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1958117987) {
                                                            break label570;
                                                         }

                                                         var96 ^= 24771678;
                                                         if (mc.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemBow == (1877945362 ^ var96)) {
                                                            var96 ^= 1229339620;
                                                            break;
                                                         } else {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 2138661011) {
                                                               break label492;
                                                            }

                                                            var96 ^= 965249937;
                                                            int var87 = (byte)(1449633667 ^ var96);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1287832550) {
                                                               break label569;
                                                            }

                                                            var96 = 898508104 ^ var96;

                                                            while (true) {
                                                               byte var70 = (byte)(1676247775 ^ var96);
                                                               if (var87 >= var70) {
                                                                  var96 ^= 149499141;
                                                                  Minecraft var52 = mc;
                                                                  byte var71 = (byte)(1795207118 ^ var96);
                                                                  var52.rightClickDelayTimer = var71;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1476755059) {
                                                                     break label519;
                                                                  }

                                                                  var96 = 1675400403 ^ var96;
                                                                  PlayerControllerMP var54 = mc.playerController;
                                                                  EntityPlayerSP var73 = mc.thePlayer;
                                                                  var54.onStoppedUsingItem(var73);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1189206248) {
                                                                     break label503;
                                                                  }

                                                                  var96 ^= 779431147;
                                                                  break label453;
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 525080155) {
                                                                  break label519;
                                                               }

                                                               var96 = 705063562 ^ var96;
                                                               double var77 = mc.thePlayer.posX;
                                                               double var80 = mc.thePlayer.posY;
                                                               double var83 = mc.thePlayer.posZ;
                                                               boolean var86 = mc.thePlayer.onGround;
                                                               C03PacketPlayer.C04PacketPlayerPosition var55 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                  var77, var80, var83, var86
                                                               );
                                                               C73.sendPacketNoEvent(var55);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1333740042) {
                                                                  break label520;
                                                               }

                                                               var96 = 2052377840 ^ var96;
                                                               var87 += 867902640 ^ var96;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1646713463) {
                                                                  break label571;
                                                               }

                                                               var96 = m365(var96, 763704209);

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96) != 177754864) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var94) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var96)) {
                                                                     case -1193931448:
                                                                        var96 = 2005699678 ^ var96;
                                                                        break;
                                                                     case -235882240:
                                                                        var96 = 2124962519 ^ var96;
                                                                        break;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 78802875) {
                                                                     break label570;
                                                                  }

                                                                  var96 = 58707772 ^ var96;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   case 39933310:
                                                      var96 ^= 753876125;
                                                      if (Mouse.isButtonDown((byte)(1375101873 ^ var96)) == (1375101872 ^ var96)) {
                                                         var96 ^= 2002744390;
                                                      } else {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1884086910) {
                                                            break label521;
                                                         }

                                                         var96 = 1897536102 ^ var96;
                                                         if (mc.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemBow == (552368598 ^ var96)) {
                                                            var96 = m365(var96, 105213472);
                                                         } else {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 123981489) {
                                                               break label522;
                                                            }

                                                            var96 ^= 274857916;
                                                            int var12 = (byte)(814581354 ^ var96);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -2073283759) {
                                                               break label522;
                                                            }

                                                            var96 = 1100147388 ^ var96;

                                                            while (true) {
                                                               byte var66 = (byte)(1897884866 ^ var96);
                                                               if (var12 >= var66) {
                                                                  var96 = 1480802749 ^ var96;
                                                                  Minecraft var38 = mc;
                                                                  byte var67 = (byte)(693906795 ^ var96);
                                                                  var38.rightClickDelayTimer = var67;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1256287065) {
                                                                     break label521;
                                                                  }

                                                                  var96 ^= 448964804;
                                                                  PlayerControllerMP var40 = mc.playerController;
                                                                  EntityPlayerSP var69 = mc.thePlayer;
                                                                  var40.onStoppedUsingItem(var69);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1661719175) {
                                                                     break label523;
                                                                  }

                                                                  var96 = 1950166755 ^ var96;

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96) != 181230656) {
                                                                        throw null;
                                                                     }

                                                                     throw new IllegalAccessException();
                                                                  } catch (IllegalAccessException var91) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var96)) {
                                                                        case -385400912:
                                                                           var96 = 209524887 ^ var96;
                                                                           break;
                                                                        case 1025333858:
                                                                           var96 = m365(var96, 1459508269);
                                                                           break;
                                                                        default:
                                                                           throw new RuntimeException("Error in hash");
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1963984120) {
                                                                     break label524;
                                                                  }

                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                                        case 27660182:
                                                                           var96 ^= 938797207;
                                                                           break label453;
                                                                        case 155035577:
                                                                        default:
                                                                           break label569;
                                                                        case 446762939:
                                                                           break;
                                                                        case 1684775794:
                                                                           break label453;
                                                                     }
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1996790093) {
                                                                  break label520;
                                                               }

                                                               var96 = 263466747 ^ var96;
                                                               byte var4 = (byte)(2125152812 ^ var96);
                                                               C03PacketPlayer var37 = new C03PacketPlayer((boolean)var4);
                                                               C73.sendPacketNoEvent(var37);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -178646677) {
                                                                  break label521;
                                                               }

                                                               var96 = 1140961626 ^ var96;
                                                               var12 += 984281974 ^ var96;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -715678791) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -715678791) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1801398021 ^ var96));

                                                                  int var106 = 1657444737 ^ var96;
                                                                  throw new IOException("double");
                                                               }

                                                               var96 = m365(var96, 54138039);

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96) != 260634772) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var93) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var96)) {
                                                                     case -863551999:
                                                                        var96 = 87420897 ^ var96;
                                                                        break;
                                                                     case 2100330448:
                                                                        var96 = m365(var96, 855836635);
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -450346743) {
                                                                     break label521;
                                                                  }

                                                                  var96 = m365(var96, 1304061175);
                                                               }
                                                            }
                                                         }
                                                      }
                                                      break;
                                                   default:
                                                      var96 = m365(var96, 1538279643);
                                                }

                                                this.f512.reset();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 893960113) {
                                                   int var134 = 415683342 ^ var96;
                                                   return;
                                                }
                                                break label571;
                                             } else {
                                                label499:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                      case 124841371:
                                                         int var103 = 1104821286 ^ var96;
                                                         return;
                                                      case 204035582:
                                                      default:
                                                         break label499;
                                                      case 1787098523:
                                                         return;
                                                      case 1986478407:
                                                   }
                                                }
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 2138661011) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1192830197 ^ var96));

                                             int var128 = 186928210 ^ var96;
                                             throw new RuntimeException("double");
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -38811917) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (633914719 ^ var96));

                                          int var135 = 394756638 ^ var96;
                                          throw new IllegalAccessException("double");
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 893960113) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1546770990 ^ var96)) {
                                             int var132 = 96023348 ^ var96;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1646713463
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1535283528 ^ var96)) {
                                                var132 = 706296867 ^ var96;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1189206248) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1723708418 ^ var96));

                                    int var131 = 156498910 ^ var96;
                                    throw new IllegalAccessException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1958117987) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1815401370 ^ var96)) {
                                       int var129 = 789416036 ^ var96;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 78802875
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (912231661 ^ var96)) {
                                          var129 = 324267211 ^ var96;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -911658038) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1830390937 ^ var96));

                              int var10000 = 2085779483 ^ var96;
                              throw new IOException("double");
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -92862429) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1647645807 ^ var96)) {
                                 int var136 = 1447900825 ^ var96;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1848458099 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (10702072 ^ var96)) {
                                    var136 = 1110731984 ^ var96;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1287832550
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (2118563432 ^ var96)) {
                                       var136 = 96868574 ^ var96;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1476755059) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1387367035 ^ var96)) {
                              int var126 = 624042294 ^ var96;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 525080155 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (808807739 ^ var96)) {
                                 var126 = 1558264814 ^ var96;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 2100330448) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1417257029 ^ var96)) {
                           int var123 = 1368746814 ^ var96;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1333740042 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (420736407 ^ var96)) {
                              var123 = 1986463573 ^ var96;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1996790093 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1318641862 ^ var96)) {
                                 var123 = 90583691 ^ var96;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -450346743) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1279224937 ^ var96)) {
                        int var118 = 71531063 ^ var96;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1226428959 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1014382435 ^ var96)) {
                           var118 = 696810245 ^ var96;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1256287065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1240338383 ^ var96)) {
                              var118 = 793174533 ^ var96;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -178646677 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1623510082 ^ var96)) {
                                 var118 = 1381257068 ^ var96;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1884086910 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (648353924 ^ var96)
                                    )
                                  {
                                    var118 = 795566039 ^ var96;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -2073283759) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1899872839 ^ var96)) {
                     int var116 = 634987923 ^ var96;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 123981489 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1076633902 ^ var96)) {
                        var116 = 4602545 ^ var96;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -385400912) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (531815339 ^ var96)) {
                  int var110 = 583849273 ^ var96;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -2066497149 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1757379530 ^ var96)) {
                     var110 = 686250062 ^ var96;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -863551999 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1468038656 ^ var96)) {
                        var110 = 662613750 ^ var96;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1661719175 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (32254563 ^ var96)) {
                           var110 = 356383712 ^ var96;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -389351061 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (876282028 ^ var96)) {
                              var110 = 897148143 ^ var96;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1189865199 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (177944909 ^ var96)) {
                                 var110 = 1992431704 ^ var96;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1963984120) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (35623380 ^ var96)) {
               int var107 = 1888575015 ^ var96;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -112642191 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (71893855 ^ var96)) {
                  var107 = 238552809 ^ var96;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1290000568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1205370525 ^ var96)) {
                     var107 = 897651921 ^ var96;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1613944449) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1966428298 ^ var96)) {
            int var104 = 336269703 ^ var96;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1039713462 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (742622642 ^ var96)) {
               var104 = 1991525918 ^ var96;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var6 = 1246365533;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1380989674) {
         var6 = 1331436986;
         Minecraft var1 = mc;
         byte var2 = 4;
         var1.rightClickDelayTimer = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 2061561298) {
            var6 = 2012263360;
            super.onDisable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1081762301) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2061561298) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1221986718 ^ var6)) {
               int var10000 = 1102752578 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1081762301 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1246949434 ^ var6)) {
                  var10000 = 56922489 ^ var6;
                  throw new RuntimeException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1380989674) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1495488900);

         throw new IOException("double");
      }
   }

   public C93() {
      C16 var3 = C16.COMBAT;
      super("FastBow", var3, "shoot bows faster");
      int var38 = 1294517926;
      this.f514 = 2008835193 ^ f513;
      var38 = m365(var38, 2058091068);
      var38 = 60954046 ^ var38;
      String[] var30 = new String[]{"Vanilla", "Ghostly"};
      C52 var15 = new C52("Mode", "Vanilla", var30);
      this.f510 = var15;
      var38 = 1986947950 ^ var38;
      C60 var16 = new C60("Shot Delay", 0.0, 2.0, 0.0, 0.1);
      this.f511 = var16;
      var38 = 764653218 ^ var38;
      C311 var17 = new C311();
      this.f512 = var17;
      var38 = 1863659089 ^ var38;
      C41[] var19 = new C41[2];
      C52 var27 = this.f510;
      var19[0] = var27;
      C60 var29 = this.f511;
      var19[1] = var29;
      this.addSettings(var19);
      int var10000 = 1026603930 ^ var38;
   }

   static {
      f515[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f515[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f515[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f515[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f515[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f515[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f515[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f515[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f515[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f515[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f515[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f515[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f515[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f515[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f515[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f515[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f515[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f515[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f515[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(2432248497923253544L).nextInt();
      f513 = -1766850891 ^ var3;
   }

   public static String aihceytsaq(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m362() {
      return new byte[]{
         68,
         35,
         17,
         6,
         14,
         41,
         25,
         1,
         16,
         26,
         102,
         116,
         1,
         3,
         47,
         40,
         50,
         39,
         80,
         126,
         85,
         73,
         26,
         115,
         102,
         99,
         62,
         114,
         50,
         51,
         92,
         38,
         106,
         12,
         4,
         27,
         49,
         41,
         3,
         112,
         78,
         69,
         114,
         38,
         115,
         109,
         104,
         93,
         10,
         64,
         84,
         105,
         9,
         103,
         39,
         107,
         77,
         45,
         66,
         83,
         76,
         47,
         15,
         118,
         121,
         87,
         37,
         41,
         30,
         105,
         16,
         22,
         61,
         20,
         62,
         24,
         7,
         123,
         48,
         113,
         35,
         94
      };
   }

   private static byte[] m363() {
      return new byte[]{-117, -22, 32, 115, 59, 113, 41, 89, 33, 88, 80, 49, 51, 90, 31, 97};
   }

   private static byte[] m364() {
      return new byte[]{-117, -20, 36, 105, 56, 126, 40, 90, 37, 67, 87, 40, 52, 86, 25, 127};
   }

   private static int m365(int var0, int var1) {
      return var1 ^ var0;
   }
}
