package a.modules.impl.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C419 extends C72 {
   private final C52 f2591;
   private double f2592;
   private boolean f2593;
   private double f2594;
   private boolean f2595;
   private boolean f2596;
   private final C311 f2597;
   private static int f2598;
   private transient int f2599;
   private static byte[] f2600 = m2666();
   private static String[] f2601 = new String[15];

   public C419() {
      int var31 = 198602906;
      C16 var3 = C16.PLAYER;
      super("NoFall", var3, "prevents fall damage");
      m2673(var31, 446421512);
      var31 = 290302610;
      this.f2599 = 683564180 ^ f2598;
      var31 = m2673(var31, 597281446);
      var31 = 1325202120 ^ var31;
      String[] var22 = new String[]{"Vanilla", "Packet", "Hypixel", "Spoof"};
      C52 var13 = new C52("Mode", "Vanilla", var22);
      this.f2591 = var13;
      var31 = 2068244278 ^ var31;
      this.f2596 = false;
      var31 = 2004757866 ^ var31;
      C311 var15 = new C311();
      this.f2597 = var15;
      var31 = 29765100 ^ var31;
      C41[] var17 = new C41[1];
      C52 var21 = this.f2591;
      var17[0] = var21;
      this.addSettings(var17);
      int var10000 = 1927323415 ^ var31;
   }

   @Override
   public void onGroundEvent(C413 var1) {
      int var99;
      label866: {
         label874: {
            label795: {
               label794: {
                  label868: {
                     label869: {
                        label791: {
                           label790: {
                              label789: {
                                 label870: {
                                    label787: {
                                       label786: {
                                          label785: {
                                             label871: {
                                                label872: {
                                                   var99 = 923971757;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1198160535) {
                                                      var99 = 998133829;
                                                      if (!var1.isPre()) {
                                                         return;
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -604863959) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -604863959) {
                                                            }
                                                         } while (
                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 445818909
                                                               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1184410018
                                                               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1269596578
                                                         );

                                                         throw new RuntimeException("double");
                                                      }

                                                      var99 = 1638215805;
                                                      String var76 = this.f2591.getMode();
                                                      this.setSuffix(var76);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 220824555) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 220824555) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 466915254);

                                                         throw new IOException("double");
                                                      }

                                                      var99 = 2088656044;
                                                      double var18 = mc.thePlayer.fallDistance;
                                                      if (!(var18 > 3.0)) {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                               case 20230131:
                                                               case 2105205664:
                                                                  return;
                                                               case 569749805:
                                                               default:
                                                                  break label872;
                                                               case 768278331:
                                                            }
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -470620829) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -470620829) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1658101374);

                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var99 = 485234367;
                                                      if (this.m2665()) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -413092360) {
                                                            break label871;
                                                         }

                                                         byte var11;
                                                         var99 = 1644006174;
                                                         String var10 = this.f2591.getMode();
                                                         var11 = -1;
                                                         int var28 = var10.hashCode();
                                                         label770:
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28 ^ var99)) {
                                                            case 11792869:
                                                               label768:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                                     case 232479863:
                                                                        var99 = 1221433461;
                                                                        break label768;
                                                                     case 453287821:
                                                                     default:
                                                                        break label795;
                                                                     case 1047794371:
                                                                        break label768;
                                                                     case 2087254978:
                                                                  }
                                                               }

                                                               String var89 = rbewlxseqj(m2669(), var99);
                                                               if (var10.equals(var89) != (1221433461 ^ var99)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1181533098) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1181533098) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (698494057 ^ var99));

                                                                     int var129 = 1371477727 ^ var99;
                                                                     throw new IllegalAccessException("double");
                                                                  }

                                                                  var99 = 1743843356 ^ var99;
                                                                  var11 = (byte)(792553577 ^ var99);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2045461321) {
                                                                     break label874;
                                                                  }

                                                                  var99 = 1437914996 ^ var99;

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 225089729) {
                                                                        throw null;
                                                                     }

                                                                     throw new RuntimeException();
                                                                  } catch (RuntimeException var106) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                                                        case -733087509:
                                                                           var99 = 699143136 ^ var99;
                                                                           break;
                                                                        case -312384879:
                                                                           var99 = 1854505135 ^ var99;
                                                                           break;
                                                                        default:
                                                                           throw new IllegalAccessException("Error in hash");
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1725077526) {
                                                                     break label871;
                                                                  }

                                                                  var99 = m2673(var99, 842714513);
                                                                  break;
                                                               } else {
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                                        case 107636425:
                                                                           break label770;
                                                                        case 219029423:
                                                                           var99 ^= 701692185;
                                                                           break label770;
                                                                        case 504919151:
                                                                           break;
                                                                        case 810116506:
                                                                        default:
                                                                           break label869;
                                                                     }
                                                                  }
                                                               }
                                                            case 15397828:
                                                               var99 = 1943568297;
                                                               String var77 = rbewlxseqj(m2668(), var99);
                                                               if (var10.equals(var77)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1631322805) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1631322805) {
                                                                        }
                                                                     } while (
                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 9393215
                                                                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 150670179
                                                                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 886202450
                                                                     );

                                                                     throw new IllegalAccessException("double");
                                                                  }

                                                                  var99 = 790494678;
                                                                  var11 = 2;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2028990129) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -733087509) {
                                                                        }
                                                                     } while (
                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1400932830
                                                                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2028990129
                                                                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 576964375
                                                                     );

                                                                     throw new RuntimeException("double");
                                                                  }

                                                                  var99 = m2673(var99, 2137497947);

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 200098603) {
                                                                        throw null;
                                                                     }

                                                                     throw new IOException();
                                                                  } catch (IOException var104) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                                                        case -2083330966:
                                                                           var99 = 327460106 ^ var99;
                                                                           break;
                                                                        case 696801048:
                                                                           var99 = 1188033380 ^ var99;
                                                                           break;
                                                                        default:
                                                                           throw new RuntimeException("Error in hash");
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 536333370) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 536333370) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1420133466 ^ var99));

                                                                        int var128 = 1556080744 ^ var99;
                                                                        throw new IllegalAccessException("double");
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                                        case 62800011:
                                                                           var99 ^= 585210091;
                                                                           break label770;
                                                                        case 1520127497:
                                                                        default:
                                                                           break label791;
                                                                        case 1676573488:
                                                                           break;
                                                                        case 1758726836:
                                                                           break label770;
                                                                     }
                                                                  }
                                                               } else {
                                                                  var99 = m2673(var99, 315039429);
                                                                  break;
                                                               }
                                                            case 69444917:
                                                               label746:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                                     case 232479863:
                                                                        var99 = 169708761;
                                                                     case 412292539:
                                                                        break label746;
                                                                     case 1579609910:
                                                                        break;
                                                                     case 1753381352:
                                                                     default:
                                                                        break label787;
                                                                  }
                                                               }

                                                               String var90 = rbewlxseqj(m2667(), var99);
                                                               if (var10.equals(var90) != (169708761 ^ var99)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1357670088) {
                                                                     break label790;
                                                                  }

                                                                  var99 = 1496686009 ^ var99;
                                                                  var11 = (byte)(1395134819 ^ var99);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1723823358) {
                                                                     break label866;
                                                                  }

                                                                  var99 = 842493964 ^ var99;
                                                               } else {
                                                                  var99 = m2673(var99, 1795354037);
                                                               }
                                                               break;
                                                            case 193929452:
                                                               var99 = m2673(var99, 907451414);
                                                               String var91 = rbewlxseqj(m2670(), var99);
                                                               if (var10.equals(var91) != (1475024648 ^ var99)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1084704702) {
                                                                     break label870;
                                                                  }

                                                                  var99 = 1496712262 ^ var99;
                                                                  var11 = (byte)(249369423 ^ var99);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1994955376) {
                                                                     break label785;
                                                                  }

                                                                  var99 = 869365103 ^ var99;

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 105396435) {
                                                                        throw null;
                                                                     }

                                                                     throw new IllegalAccessException();
                                                                  } catch (IllegalAccessException var105) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                                                        case -396152567:
                                                                           var99 = 2045400610 ^ var99;
                                                                           break;
                                                                        case 1184410018:
                                                                           var99 = 204809527 ^ var99;
                                                                           break;
                                                                        default:
                                                                           throw new IOException("Error in hash");
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 657555482) {
                                                                     break label789;
                                                                  }

                                                                  var99 ^= 637096303;
                                                               } else {
                                                                  var99 = m2673(var99, 921990756);
                                                               }
                                                               break;
                                                            default:
                                                               var99 = 1629446508;
                                                         }

                                                         label739:
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11 ^ var99)) {
                                                            case 204254680:
                                                               label710:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                                     case 204254686:
                                                                        var99 ^= 1935503649;
                                                                        break label710;
                                                                     case 653072876:
                                                                        break;
                                                                     case 831294407:
                                                                     default:
                                                                        break label786;
                                                                     case 1071128935:
                                                                        break label710;
                                                                  }
                                                               }

                                                               float var59 = mc.thePlayer.fallDistance;
                                                               float var172;
                                                               if (((var172 = var59 - 2.0F) == 0.0F ? 0 : (var172 < 0.0F ? -1 : 1)) > (306319437 ^ var99)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1844411800) {
                                                                     break label787;
                                                                  }

                                                                  var99 ^= 502371150;
                                                                  byte var86 = (byte)(263422722 ^ var99);
                                                                  var1.setOnGround((boolean)var86);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2107381784) {
                                                                     break label786;
                                                                  }

                                                                  var99 = 470491697 ^ var99;
                                                                  EntityPlayerSP var63 = mc.thePlayer;
                                                                  var63.fallDistance = 0.0F;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1648031344) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1648031344) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1982137092 ^ var99));

                                                                     int var161 = 628626852 ^ var99;
                                                                     throw new IOException("double");
                                                                  }

                                                                  var99 = 1135834 ^ var99;
                                                               } else {
                                                                  var99 = 32236965 ^ var99;
                                                               }
                                                               break;
                                                            case 204254682:
                                                               var99 = m2673(var99, 1649680584);
                                                               byte var96 = (byte)(55263653 ^ var99);
                                                               C03PacketPlayer var65 = new C03PacketPlayer((boolean)var96);
                                                               C73.sendPacket(var65);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 442109216) {
                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 696801048) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (172266374 ^ var99)) {
                                                                        int var159 = 2130564320 ^ var99;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 442109216
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1069960574 ^ var99)) {
                                                                           var159 = 833842443 ^ var99;
                                                                           throw new IllegalAccessException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               var99 = 630240555 ^ var99;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 920626297) {
                                                                  break label870;
                                                               }

                                                               var99 = m2673(var99, 554909763);

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 122433207) {
                                                                     throw null;
                                                                  }

                                                                  throw new IllegalAccessException();
                                                               } catch (IllegalAccessException var102) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                                                     case -1242307566:
                                                                        var99 = 1056710932 ^ var99;
                                                                        break;
                                                                     case 1044751968:
                                                                        var99 = 1871374682 ^ var99;
                                                                        break;
                                                                     default:
                                                                        throw new IllegalAccessException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1108536499) {
                                                                  break label872;
                                                               }

                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                                     case 167836944:
                                                                        var99 ^= 2079041662;
                                                                     case 897471291:
                                                                        break label739;
                                                                     case 1404867702:
                                                                     default:
                                                                        break label866;
                                                                     case 2077093419:
                                                                  }
                                                               }
                                                            case 204254684:
                                                               var99 = 450080414 ^ var99;
                                                               if (this.f2596 != (2077020146 ^ var99)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -563708013) {
                                                                     break label868;
                                                                  }

                                                                  var99 = 1046251821 ^ var99;
                                                                  double var38 = mc.thePlayer.fallDistance;
                                                                  double var173;
                                                                  if (((var173 = var38 - 3.5) == 0.0 ? 0 : (var173 < 0.0 ? -1 : 1)) > (1167083231 ^ var99)) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 746731258) {
                                                                        break label795;
                                                                     }

                                                                     var99 = 1654638210 ^ var99;
                                                                     byte var78 = (byte)(655327325 ^ var99);
                                                                     this.f2596 = (boolean)var78;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 947651305) {
                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 947651305) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1111077005 ^ var99)) {
                                                                              int var137 = 605662467 ^ var99;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 1139243577
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (392386824 ^ var99)) {
                                                                                 var137 = 659531334 ^ var99;
                                                                                 throw new IllegalAccessException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     var99 = 1211968369 ^ var99;
                                                                     byte var94 = (byte)(1865591624 ^ var99);
                                                                     C240.request(this, 0.5F, var94);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2039830883) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2039830883) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1273771918 ^ var99));

                                                                        int var136 = 936394358 ^ var99;
                                                                        throw new IOException("double");
                                                                     }

                                                                     label717:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                                           case 124929175:
                                                                              var99 ^= 1236382028;
                                                                              break label717;
                                                                           case 174030777:
                                                                              break;
                                                                           case 1378451424:
                                                                              break label717;
                                                                           case 1798055857:
                                                                           default:
                                                                              break label874;
                                                                        }
                                                                     }

                                                                     try {
                                                                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 178136473) {
                                                                           throw null;
                                                                        }

                                                                        throw new IOException();
                                                                     } catch (IOException var100) {
                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                                                           case 874042113:
                                                                              var99 = 2136215237 ^ var99;
                                                                              break;
                                                                           case 1324739667:
                                                                              var99 = 805939503 ^ var99;
                                                                              break;
                                                                           default:
                                                                              throw new RuntimeException("Error in hash");
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -826759894) {
                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -826759894) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (445998743 ^ var99)) {
                                                                                 int var134 = 1463611992 ^ var99;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1287423061
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (158491574 ^ var99)) {
                                                                                    var134 = 494186563 ^ var99;
                                                                                    throw new RuntimeException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        var99 = m2673(var99, 1249829197);
                                                                        break;
                                                                     }
                                                                  }

                                                                  label728:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                                        case 113757376:
                                                                           var99 ^= 1662475247;
                                                                        case 463048564:
                                                                           break label728;
                                                                        case 585136599:
                                                                        default:
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 267147507) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (327432637 ^ var99));

                                                                           int var132 = 2110023618 ^ var99;
                                                                           throw new IOException("double");
                                                                        case 836535257:
                                                                     }
                                                                  }
                                                               } else {
                                                                  var99 = 1565250242 ^ var99;
                                                               }

                                                               if (var1.isOnGround() == (646389040 ^ var99)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 876145025) {
                                                                     break label789;
                                                                  }

                                                                  var99 ^= 1133268273;
                                                                  AxisAlignedBB var49 = mc.thePlayer.getEntityBoundingBox();
                                                                  AxisAlignedBB var12 = var49.expand(2.0, 0.0, 2.0);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 677019659) {
                                                                     break label790;
                                                                  }

                                                                  var99 ^= 1331138268;
                                                                  if (C358.checkInWater(var12) == (710729437 ^ var99)) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1390868201) {
                                                                        break label869;
                                                                     }

                                                                     var99 = 1680261282 ^ var99;
                                                                     this.f2597.reset();
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1943073786) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1943073786) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (479519003 ^ var99));

                                                                        int var143 = 1810558688 ^ var99;
                                                                        throw new IOException("double");
                                                                     }

                                                                     var99 = 1525056230 ^ var99;
                                                                     byte var83 = (byte)(345808024 ^ var99);
                                                                     this.f2596 = (boolean)var83;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1528503096) {
                                                                        break label868;
                                                                     }

                                                                     var99 = 795619384 ^ var99;
                                                                     byte var95 = (byte)(1005628613 ^ var99);
                                                                     C240.request(this, 0.5F, var95);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -544905975) {
                                                                        break label794;
                                                                     }

                                                                     var99 = 1112780313 ^ var99;
                                                                  } else {
                                                                     var99 = m2673(var99, 1409277029);
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -854059581) {
                                                                     break label791;
                                                                  }

                                                                  var99 = m2673(var99, 164161047);

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 164723576) {
                                                                        throw null;
                                                                     }

                                                                     throw new IOException();
                                                                  } catch (IOException var103) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                                                        case -2090916485:
                                                                           var99 = 1748660413 ^ var99;
                                                                           break;
                                                                        case -1287423061:
                                                                           var99 = 1849293671 ^ var99;
                                                                           break;
                                                                        default:
                                                                           throw new IllegalAccessException("Error in hash");
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1030971248) {
                                                                     break label794;
                                                                  }

                                                                  var99 = m2673(var99, 200827386);
                                                               } else {
                                                                  var99 = m2673(var99, 892266712);
                                                               }
                                                               break;
                                                            case 204254686:
                                                               var99 = 980581574 ^ var99;
                                                               byte var88 = (byte)(1533877675 ^ var99);
                                                               var1.setOnGround((boolean)var88);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -613880494) {
                                                                  break label866;
                                                               }

                                                               var99 = 1665118383 ^ var99;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1030395863) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1030395863) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1152518677 ^ var99));

                                                                  int var131 = 382491755 ^ var99;
                                                                  throw new RuntimeException("double");
                                                               }

                                                               var99 = m2673(var99, 271467074);

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99) != 242362341) {
                                                                     throw null;
                                                                  }

                                                                  throw new IllegalAccessException();
                                                               } catch (IllegalAccessException var101) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var99)) {
                                                                     case 1139243577:
                                                                        var99 = 323956620 ^ var99;
                                                                        break;
                                                                     case 1305210056:
                                                                        var99 = m2673(var99, 847953234);
                                                                        break;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -643955111) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -643955111) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (2059703048 ^ var99));

                                                                     int var130 = 1046552216 ^ var99;
                                                                     throw new IOException("double");
                                                                  }
                                                               }

                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                                     case 45383354:
                                                                        var99 ^= 681194787;
                                                                     case 212521111:
                                                                        break label739;
                                                                     case 1059341040:
                                                                     default:
                                                                        break label871;
                                                                     case 1389121823:
                                                                  }
                                                               }
                                                            default:
                                                               var99 = m2673(var99, 1924568196);
                                                         }

                                                         EntityPlayerSP var44 = mc.thePlayer;
                                                         var44.fallDistance = 0.0F;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1655722176) {
                                                            int var168 = 365982999 ^ var99;
                                                            return;
                                                         }
                                                         break label785;
                                                      }

                                                      label637:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var99)) {
                                                            case 134836478:
                                                            case 1931215119:
                                                               return;
                                                            case 359619991:
                                                            default:
                                                               break label637;
                                                            case 1168856613:
                                                         }
                                                      }
                                                   }

                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1198160535) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1450673017 ^ var99));

                                                   int var10000 = 443751798 ^ var99;
                                                   throw new RuntimeException("double");
                                                }

                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1108536499) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (720135969 ^ var99));

                                                int var171 = 539250949 ^ var99;
                                                throw new IllegalAccessException("double");
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1725077526) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (185638133 ^ var99)) {
                                                   int var169 = 110159493 ^ var99;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -413092360
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1241634623 ^ var99)) {
                                                      var169 = 1198116508 ^ var99;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1994955376) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (807046001 ^ var99)) {
                                                int var165 = 209186001 ^ var99;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 1044751968
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (516635359 ^ var99)) {
                                                   var165 = 1707757650 ^ var99;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1655722176
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (903787967 ^ var99)) {
                                                      var165 = 756067461 ^ var99;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2107381784) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (125176245 ^ var99)) {
                                             int var162 = 2122325862 ^ var99;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -2083330966
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (24517689 ^ var99)) {
                                                var162 = 1264002188 ^ var99;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1844411800) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1789900421 ^ var99));

                                    int var164 = 1433671482 ^ var99;
                                    throw new IOException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1084704702) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (514580329 ^ var99)) {
                                       int var157 = 452511363 ^ var99;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 920626297
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (982169575 ^ var99)) {
                                          var157 = 214709417 ^ var99;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 876145025) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (368924618 ^ var99)) {
                                    int var151 = 661056775 ^ var99;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 657555482
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1229504173 ^ var99)) {
                                       var151 = 1658244934 ^ var99;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1242307566
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1699326282 ^ var99)) {
                                          var151 = 1041323368 ^ var99;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 677019659) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (419724652 ^ var99)) {
                                 int var148 = 14773889 ^ var99;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 869009400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (376049926 ^ var99)) {
                                    var148 = 100565003 ^ var99;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 1357670088
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1690496874 ^ var99)) {
                                       var148 = 96217797 ^ var99;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -854059581) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (695678647 ^ var99));

                        int var147 = 1381386857 ^ var99;
                        throw new IllegalAccessException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1390868201) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (650326391 ^ var99));

                     int var144 = 1735186697 ^ var99;
                     throw new RuntimeException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -563708013) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (655580957 ^ var99)) {
                        int var141 = 466598996 ^ var99;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1528503096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1580101859 ^ var99)) {
                           var141 = 1894288656 ^ var99;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -1030971248) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (254934404 ^ var99)) {
                     int var145 = 2003251639 ^ var99;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -544905975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (58794100 ^ var99)) {
                        var145 = 621208245 ^ var99;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 1305210056) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1771723908 ^ var99)) {
                  int var139 = 2105680534 ^ var99;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == 746731258 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1628705337 ^ var99)) {
                     var139 = 914846767 ^ var99;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != 2045461321) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != (1864663907 ^ var99));

         int var133 = 893681774 ^ var99;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) != -312384879) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1714208011 ^ var99)) {
            int var154 = 534750999 ^ var99;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -613880494 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (1531984386 ^ var99)) {
               var154 = 335277953 ^ var99;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == -1723823358 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var99) == (357712494 ^ var99)) {
                  var154 = 839011942 ^ var99;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   @Override
   public void onBoundingBoxEvent(C193 var1) {
      int var44 = 983224073;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -724142007) {
         var44 = 552068408;
         C52 var17 = this.f2591;
         String var3 = rbewlxseqj(m2671(), var44);
         if (var17.is(var3)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 121579969) {
               var44 = 636363619;
               float var21 = mc.thePlayer.fallDistance;
               if (!(var21 > 2.0F)) {
                  m2673(var44, 378871221);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 795941657) {
                  var44 = 2125773864;
                  AxisAlignedBB var25 = AxisAlignedBB.fromBounds(-0.23, -0.5, -0.23, 2.3, 2.3, 2.3);
                  double var32 = var1.getBlockPos().getX();
                  double var37 = var1.getBlockPos().getY();
                  double var41 = var1.getBlockPos().getZ();
                  AxisAlignedBB var16 = var25.offset(var32, var37, var41);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -173678269) {
                     var44 = 1513771581;
                     var1.setBoundingBox(var16);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -774729238) {
                        return;
                     }
                  }
               }
            }
         } else {
            label60:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                  case 43540858:
                     break;
                  case 264334587:
                  case 1492496972:
                     return;
                  case 1461160909:
                  default:
                     break label60;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -724142007) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (809547655 ^ var44)) {
            int var10000 = 1298294494 ^ var44;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -774729238 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (965548809 ^ var44)) {
               var10000 = 1544578144 ^ var44;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 121579969 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1991742988 ^ var44)) {
                  var10000 = 394979097 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 795941657 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1575131204 ^ var44)) {
                     var10000 = 1729165182 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1680214351 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (330593419 ^ var44)) {
                        var10000 = 1100786872 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -173678269 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (612671251 ^ var44)) {
                           var10000 = 1555040074 ^ var44;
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
   public void onTickEvent(C320 var1) {
      int var18 = 1521437929;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -713398454) {
         var18 = 1455526480;
         if (!var1.isPre()) {
            m2673(var18, 426808319);
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1240690046) {
            var18 = 1433747861;
            C52 var7 = this.f2591;
            String var3 = rbewlxseqj(m2672(), var18);
            if (!var7.is(var3)) {
               m2673(var18, 449069114);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1414918998) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1414918998) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 870111735);

               throw new IOException("double");
            }

            var18 = 15928084;
            if (!this.f2596) {
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 127424672) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 127424672) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1180872234);

               throw new IOException("double");
            }

            var18 = 1670134849;
            boolean var4 = true;
            C03PacketPlayer var11 = new C03PacketPlayer(var4);
            C73.sendPacketNoEvent(var11);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 476176907) {
               var18 = 1485847905;
               EntityPlayerSP var13 = mc.thePlayer;
               var13.fallDistance = 0.0F;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -998118646) {
                  var18 = 1521723583;
                  C240.release(this);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -711113222) {
                     return;
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -713398454) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (239926365 ^ var18)) {
            int var10000 = 516850287 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 476176907 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (650674551 ^ var18)) {
               var10000 = 1051376082 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -998118646 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1450451220 ^ var18)) {
                  var10000 = 988684140 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -711113222 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1913825204 ^ var18)) {
                     var10000 = 307236976 ^ var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1240690046 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (971605386 ^ var18)) {
                        var10000 = 917275587 ^ var18;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m2665() {
      int var46;
      label153: {
         var46 = 1060474333;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -106139927) {
            var46 = 1166537243;
            double var11 = mc.thePlayer.posY;
            if (var11 < 0.0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 742363354) {
                  return false;
               }
            } else {
               var46 = 521949620;
               int var8 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -119370336) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -119370336) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 921427390);

                  throw new IOException("double");
               }

               var46 = 218756270;

               while (true) {
                  int var30 = (int)mc.thePlayer.posY;
                  byte var36 = (byte)(218756268 ^ var46);
                  int var31 = var30 + var36;
                  if (var8 >= var31) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                           case 155404056:
                              var46 ^= 154585309;
                           case 832747903:
                              return (boolean)((byte)(71253107 ^ var46));
                           case 1563819868:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 570024856) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1207877332 ^ var46));

                              int var52 = 1775380636 ^ var46;
                              throw new IllegalAccessException("double");
                           case 1694028037:
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1750050160) {
                     break;
                  }

                  var46 = 402285005 ^ var46;
                  AxisAlignedBB var19 = mc.thePlayer.getEntityBoundingBox();
                  double var39 = -var8;
                  AxisAlignedBB var9 = var19.offset(0.0, var39, 0.0);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -677598440) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -677598440) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (27144027 ^ var46));

                     int var51 = 1173809205 ^ var46;
                     throw new IOException("double");
                  }

                  var46 = 265548908 ^ var46;
                  WorldClient var22 = mc.theWorld;
                  EntityPlayerSP var35 = mc.thePlayer;
                  if (var22.getCollidingBoundingBoxes(var35, var9).isEmpty() == (354443535 ^ var46)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1459419016) {
                        var46 = 698229125 ^ var46;
                        return (boolean)((byte)(1019101323 ^ var46));
                     }
                     break label153;
                  }

                  var46 ^= 939738441;
                  var8 += 757277764 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1763254833) {
                     break label153;
                  }

                  var46 = 158454253 ^ var46;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 106995625) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var43) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                        case 97377291:
                           var46 = 683499547 ^ var46;
                           break;
                        case 580365657:
                           var46 = 1817587249 ^ var46;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1076288722) {
                        break label153;
                     }

                     var46 = 1158491956 ^ var46;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 97377291) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (225155891 ^ var46)) {
               int var53 = 593888461 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 742363354 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1221667398 ^ var46)) {
                  var53 = 1888658829 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -437124015 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (278556082 ^ var46)) {
                     var53 = 35207620 ^ var46;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1750050160 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (167682822 ^ var46)) {
                        var53 = 1639183656 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -106139927 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (981675284 ^ var46)) {
                           var53 = 1339573548 ^ var46;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 580365657 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1942748667 ^ var46)) {
                              var53 = 1472939661 ^ var46;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1076288722) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (877588889 ^ var46)) {
            int var10000 = 1024864109 ^ var46;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1459419016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1136880654 ^ var46)) {
               var10000 = 1332004697 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1763254833 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (509008027 ^ var46)) {
                  var10000 = 970965371 ^ var46;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   static {
      f2601[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f2601[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f2601[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f2601[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f2601[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f2601[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f2601[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f2601[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f2601[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f2601[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f2601[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f2601[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f2601[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f2601[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f2601[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(-6324081833202902131L).nextInt();
      f2598 = 1844839081 ^ var3;
   }

   public static String rbewlxseqj(byte[] var0, int var1) {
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
         byte[] var28 = f2600;
         int var35 = f2600.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m2666() {
      return new byte[]{
         102,
         42,
         82,
         107,
         1,
         85,
         24,
         83,
         97,
         15,
         45,
         83,
         50,
         40,
         27,
         31,
         7,
         91,
         70,
         67,
         42,
         115,
         93,
         96,
         48,
         21,
         48,
         103,
         15,
         96,
         61,
         119,
         98,
         6,
         22,
         49,
         101,
         4,
         115,
         126,
         116,
         84,
         69,
         26,
         61,
         69,
         109,
         17,
         77,
         98,
         34,
         37
      };
   }

   private static byte[] m2667() {
      return new byte[]{-87, -29, 107, 15, 49, 29, 47, 10, 80, 81, 27, 12};
   }

   private static byte[] m2668() {
      return new byte[]{-87, -20, 102, 8, 52, 2, 32, 2, 88, 83, 28, 15, 6, 111};
   }

   private static byte[] m2669() {
      return new byte[]{-87, -25, 96, 12, 53, 7, 43, 9, 87, 87, 28, 13, 0, 117, 47, 77};
   }

   private static byte[] m2670() {
      return new byte[]{-87, -31, 101, 22, 49, 30, 44, 21, 85, 94, 28, 31, 5, 120, 43, 65};
   }

   private static byte[] m2671() {
      return new byte[]{-83, -32, 96, 19, 55, 20, 44, 19, 89, 83, 24, 25, 2, 123, 35, 71, 55, 67, 115, 37, 24, 34, 107, 62, 4, 64};
   }

   private static byte[] m2672() {
      return new byte[]{-87, -31, 97, 16, 54, 24, 47, 27, 87, 87, 28, 31, 1, 126, 44, 71};
   }

   private static int m2673(int var0, int var1) {
      return var0 ^ var1;
   }
}
