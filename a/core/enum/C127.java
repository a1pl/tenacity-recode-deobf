package a.core.enum;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C127 implements C387 {
   private static int f2907;
   private transient int f2908;
   private static String[] f2909 = new String[19];

   public C127() {
      int var4 = 273247010;
      super();
      m3061(var4, 379633643);
      this.f2908 = 837159374 ^ f2907;
   }

   public static void damage(C127.DamageType var0) {
      int var305;
      label946: {
         label945: {
            label944: {
               label943: {
                  label1031: {
                     label941: {
                        label940: {
                           label939: {
                              label938: {
                                 label1044: {
                                    label934: {
                                       label933: {
                                          label932: {
                                             label931: {
                                                label930: {
                                                   label929: {
                                                      label928: {
                                                         label1032: {
                                                            label926: {
                                                               label978: {
                                                                  var305 = 2003869366;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1148914253) {
                                                                     var305 = 306951872;
                                                                     if (mc.thePlayer == null) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1839352320) {
                                                                           return;
                                                                        }
                                                                        break label945;
                                                                     }

                                                                     var305 = m3061(var305, 196250559);
                                                                     double var12 = mc.thePlayer.posX;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -808850440) {
                                                                        break label978;
                                                                     }

                                                                     var305 = 1153087495 ^ var305;
                                                                     double var14 = mc.thePlayer.posY;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -367252542) {
                                                                        break label926;
                                                                     }

                                                                     var305 = 1805282363 ^ var305;
                                                                     double var16 = mc.thePlayer.posZ;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1227929063) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1227929063) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (2887174 ^ var305));

                                                                        int var378 = 453421102 ^ var305;
                                                                        throw new RuntimeException("double");
                                                                     }

                                                                     var305 = 1120901876 ^ var305;
                                                                     int[] var37 = <unrepresentable>.$SwitchMap$dev$tenacity$utils$player$DamageUtils$DamageType;
                                                                     int var75 = var0.ordinal();
                                                                     int var38 = var37[var75];
                                                                     label911:
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38 ^ var305)) {
                                                                        case 15463462:
                                                                           var305 = 1575921886 ^ var305;
                                                                           int var270 = (byte)(704174953 ^ var305);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 1338432329) {
                                                                              var305 = 1949099366 ^ var305;

                                                                              label843:
                                                                              while (true) {
                                                                                 byte var77 = (byte)(1574190654 ^ var305);
                                                                                 if (var270 >= var77) {
                                                                                    var305 = m3061(var305, 759162570);
                                                                                    double var119 = mc.thePlayer.posX;
                                                                                    double var198 = mc.thePlayer.posY;
                                                                                    double var248 = mc.thePlayer.posZ;
                                                                                    byte var266 = (byte)(1894504644 ^ var305);
                                                                                    C03PacketPlayer.C04PacketPlayerPosition var60 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                       var119, var198, var248, (boolean)var266
                                                                                    );
                                                                                    C73.sendPacketNoEvent(var60);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -2023832021) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -2023832021) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (1879909878 ^ var305)
                                                                                       );

                                                                                       int var377 = 62157031 ^ var305;
                                                                                       throw new RuntimeException("double");
                                                                                    }

                                                                                    var305 = 360465531 ^ var305;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 750577139) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 750577139) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (2031849321 ^ var305)
                                                                                       );

                                                                                       int var376 = 893241900 ^ var305;
                                                                                       throw new IOException("double");
                                                                                    }

                                                                                    var305 = 654037794 ^ var305;

                                                                                    try {
                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 44144978) {
                                                                                          throw null;
                                                                                       }

                                                                                       throw new RuntimeException();
                                                                                    } catch (RuntimeException var276) {
                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                          case -277343631:
                                                                                             var305 = m3061(var305, 1558882540);
                                                                                             break;
                                                                                          case 459439330:
                                                                                             var305 = 577365310 ^ var305;
                                                                                             break;
                                                                                          default:
                                                                                             throw new RuntimeException("Error in hash");
                                                                                       }
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 137188627) {
                                                                                       int var375 = 1113654639 ^ var305;
                                                                                       return;
                                                                                    }
                                                                                    break label934;
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -291377030) {
                                                                                    break label928;
                                                                                 }

                                                                                 var305 = 354513267 ^ var305;
                                                                                 double var111 = mc.thePlayer.posX;
                                                                                 double var188 = mc.thePlayer.posY;
                                                                                 double var190 = var188 + 0.0625;
                                                                                 double var240 = mc.thePlayer.posZ;
                                                                                 byte var264 = (byte)(1224036220 ^ var305);
                                                                                 C03PacketPlayer.C04PacketPlayerPosition var58 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                    var111, var190, var240, (boolean)var264
                                                                                 );
                                                                                 C73.sendPacketNoEvent(var58);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1202355170) {
                                                                                    break label929;
                                                                                 }

                                                                                 var305 = 454178758 ^ var305;
                                                                                 double var115 = mc.thePlayer.posX;
                                                                                 double var194 = mc.thePlayer.posY;
                                                                                 double var244 = mc.thePlayer.posZ;
                                                                                 byte var265 = (byte)(1407678650 ^ var305);
                                                                                 C03PacketPlayer.C04PacketPlayerPosition var59 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                    var115, var194, var244, (boolean)var265
                                                                                 );
                                                                                 C73.sendPacketNoEvent(var59);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1623472686) {
                                                                                    break label930;
                                                                                 }

                                                                                 var305 = 2113970947 ^ var305;
                                                                                 var270 += 770169784 ^ var305;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1866390985) {
                                                                                    break label931;
                                                                                 }

                                                                                 var305 = 32671816 ^ var305;

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 90799799) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                 } catch (RuntimeException var280) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                       case 417551160:
                                                                                          var305 = 202917252 ^ var305;
                                                                                          break;
                                                                                       case 1621794697:
                                                                                          var305 = m3061(var305, 588348434);
                                                                                          break;
                                                                                       default:
                                                                                          throw new IllegalAccessException("Error in hash");
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 2015461144) {
                                                                                       break label938;
                                                                                    }

                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305)) {
                                                                                          case 219681731:
                                                                                             var305 ^= 1389367788;
                                                                                             continue label843;
                                                                                          case 1073170482:
                                                                                             break;
                                                                                          case 1324301539:
                                                                                          default:
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1598841413) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var305)
                                                                                                   != (959022783 ^ var305)
                                                                                             );

                                                                                             int var354 = 853080868 ^ var305;
                                                                                             throw new IllegalAccessException("double");
                                                                                          case 1907396476:
                                                                                             continue label843;
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                           break label1032;
                                                                        case 15463472:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305)) {
                                                                                 case 15463460:
                                                                                    var305 ^= 56611063;
                                                                                 case 545171570:
                                                                                    double var154 = var14 - 2.0;
                                                                                    byte var11 = (byte)(2001314624 ^ var305);
                                                                                    C03PacketPlayer.C04PacketPlayerPosition var39 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                       var12, var154, var16, (boolean)var11
                                                                                    );
                                                                                    m3059(var39);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1169352189) {
                                                                                       int var351 = 1412238477 ^ var305;
                                                                                       return;
                                                                                    }
                                                                                    break label932;
                                                                                 case 313781564:
                                                                                 default:
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 237933969) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (272708512 ^ var305));

                                                                                    int var347 = 1253384304 ^ var305;
                                                                                    throw new IllegalAccessException("double");
                                                                                 case 1681389055:
                                                                              }
                                                                           }
                                                                        case 15463480:
                                                                           var305 = m3061(var305, 921259738);
                                                                           int var18 = (byte)(1124023661 ^ var305);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 402254698) {
                                                                              break label929;
                                                                           }

                                                                           var305 = 1771459853 ^ var305;

                                                                           while (true) {
                                                                              byte var76 = (byte)(728328273 ^ var305);
                                                                              if (var18 >= var76) {
                                                                                 var305 = 1832978795 ^ var305;
                                                                                 double var88 = mc.thePlayer.posX;
                                                                                 double var164 = mc.thePlayer.posY;
                                                                                 double var216 = mc.thePlayer.posZ;
                                                                                 byte var258 = (byte)(1177051402 ^ var305);
                                                                                 C03PacketPlayer.C04PacketPlayerPosition var45 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                    var88, var164, var216, (boolean)var258
                                                                                 );
                                                                                 C73.sendPacketNoEvent(var45);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 826476634) {
                                                                                    var305 = 418719468 ^ var305;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -152420550) {
                                                                                       break label933;
                                                                                    }

                                                                                    label875:
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305)) {
                                                                                          case 130868626:
                                                                                             var305 ^= 1871690580;
                                                                                             break label875;
                                                                                          case 1433677563:
                                                                                             break;
                                                                                          case 1649006729:
                                                                                          default:
                                                                                             break label926;
                                                                                          case 1941755524:
                                                                                             break label875;
                                                                                       }
                                                                                    }

                                                                                    try {
                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 261159112) {
                                                                                          throw null;
                                                                                       }

                                                                                       throw new IOException();
                                                                                    } catch (IOException var275) {
                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                          case -1969756775:
                                                                                             var305 = 170073910 ^ var305;
                                                                                             break;
                                                                                          case 237933969:
                                                                                             var305 = 448016695 ^ var305;
                                                                                             break;
                                                                                          default:
                                                                                             throw new IllegalAccessException("Error in hash");
                                                                                       }
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -611378135) {
                                                                                       m3061(var305, 404048968);
                                                                                       return;
                                                                                    }
                                                                                    break label940;
                                                                                 }
                                                                                 break label911;
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1531659009) {
                                                                                 break label1032;
                                                                              }

                                                                              var305 = 740873714 ^ var305;
                                                                              double var92 = mc.thePlayer.posX;
                                                                              double var168 = mc.thePlayer.posY;
                                                                              double var170 = var168 - 0.0625;
                                                                              double var222 = mc.thePlayer.posZ;
                                                                              byte var259 = (byte)(121748882 ^ var305);
                                                                              C03PacketPlayer.C04PacketPlayerPosition var46 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                 var92, var170, var222, (boolean)var259
                                                                              );
                                                                              C73.sendPacketNoEvent(var46);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 973991056) {
                                                                                 break label934;
                                                                              }

                                                                              var305 = 813218344 ^ var305;
                                                                              double var96 = mc.thePlayer.posX;
                                                                              double var174 = mc.thePlayer.posY;
                                                                              double var226 = mc.thePlayer.posZ;
                                                                              byte var260 = (byte)(926484410 ^ var305);
                                                                              C03PacketPlayer.C04PacketPlayerPosition var47 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                 var96, var174, var226, (boolean)var260
                                                                              );
                                                                              C73.sendPacketNoEvent(var47);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1178059311) {
                                                                                 break label1044;
                                                                              }

                                                                              var305 = 1079369019 ^ var305;
                                                                              var18 += 2003622528 ^ var305;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1150888949) {
                                                                                 break label931;
                                                                              }

                                                                              var305 = m3061(var305, 575258669);

                                                                              try {
                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 83342984) {
                                                                                    throw null;
                                                                                 }

                                                                                 throw new IllegalAccessException();
                                                                              } catch (IllegalAccessException var284) {
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                    case -1456941726:
                                                                                       var305 = 1664166460 ^ var305;
                                                                                       break;
                                                                                    case 849494130:
                                                                                       var305 = 1883273374 ^ var305;
                                                                                       break;
                                                                                    default:
                                                                                       throw new RuntimeException("Error in hash");
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1331592063) {
                                                                                    break label939;
                                                                                 }

                                                                                 var305 = m3061(var305, 494754032);
                                                                              }
                                                                           }
                                                                        case 15463482:
                                                                           var305 = 534484207 ^ var305;
                                                                           int var269 = (byte)(1808656216 ^ var305);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1584347843) {
                                                                              break label938;
                                                                           }

                                                                           var305 ^= 973069080;

                                                                           while (true) {
                                                                              double var50 = var269;
                                                                              double var99 = C287.getMaxFallDist();
                                                                              double var101 = var99 / 0.0625;
                                                                              double var385;
                                                                              if (((var385 = var50 - var101) == 0.0 ? 0 : (var385 < 0.0 ? -1 : 1))
                                                                                 > (1379023936 ^ var305)) {
                                                                                 label834:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305)) {
                                                                                       case 255919758:
                                                                                          var305 ^= 1376856879;
                                                                                          break label834;
                                                                                       case 542357071:
                                                                                          break;
                                                                                       case 1426734719:
                                                                                       default:
                                                                                          break label928;
                                                                                       case 1440762493:
                                                                                          break label834;
                                                                                    }
                                                                                 }

                                                                                 byte var261 = (byte)(2299758 ^ var305);
                                                                                 C03PacketPlayer.C04PacketPlayerPosition var53 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                    var12, var14, var16, (boolean)var261
                                                                                 );
                                                                                 m3059(var53);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 18398072) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 18398072) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (183611524 ^ var305));

                                                                                    int var330 = 1129753679 ^ var305;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }

                                                                                 var305 = 1910444651 ^ var305;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1881135069) {
                                                                                    break label939;
                                                                                 }

                                                                                 label780:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305)) {
                                                                                       case 215496779:
                                                                                          var305 ^= 1176934481;
                                                                                          break label780;
                                                                                       case 383020415:
                                                                                          break;
                                                                                       case 1441157098:
                                                                                          break label780;
                                                                                       case 1871371875:
                                                                                       default:
                                                                                          break label933;
                                                                                    }
                                                                                 }

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 204973838) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                 } catch (RuntimeException var277) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                       case -1093342551:
                                                                                          var305 = 799438872 ^ var305;
                                                                                          break;
                                                                                       case 1494910979:
                                                                                          var305 = 1935651917 ^ var305;
                                                                                          break;
                                                                                       default:
                                                                                          throw new IllegalAccessException("Error in hash");
                                                                                    }
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1008260504) {
                                                                                    m3061(var305, 991447680);
                                                                                    return;
                                                                                 }
                                                                                 break label946;
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1852710398) {
                                                                                 break label938;
                                                                              }

                                                                              var305 ^= 19030381;
                                                                              double var182 = var14 + 0.0625;
                                                                              byte var262 = (byte)(1393581357 ^ var305);
                                                                              C03PacketPlayer.C04PacketPlayerPosition var54 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                 var12, var182, var16, (boolean)var262
                                                                              );
                                                                              m3059(var54);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1736251030) {
                                                                                 break label938;
                                                                              }

                                                                              var305 = 227164805 ^ var305;
                                                                              byte var263 = (byte)(1587158952 ^ var305);
                                                                              C03PacketPlayer.C04PacketPlayerPosition var55 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                 var12, var14, var16, (boolean)var263
                                                                              );
                                                                              m3059(var55);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -187630270) {
                                                                                 break label911;
                                                                              }

                                                                              var305 = 552200786 ^ var305;
                                                                              var269 += 2121528827 ^ var305;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -207638573) {
                                                                                 break label940;
                                                                              }

                                                                              var305 = m3061(var305, 725069745);

                                                                              try {
                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 87309237) {
                                                                                    throw null;
                                                                                 }

                                                                                 throw new IllegalAccessException();
                                                                              } catch (IllegalAccessException var283) {
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                    case -1440558502:
                                                                                       var305 = 135171873 ^ var305;
                                                                                       break;
                                                                                    case 1576924128:
                                                                                       var305 = 1458924310 ^ var305;
                                                                                       break;
                                                                                    default:
                                                                                       throw new IOException("Error in hash");
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -363418798) {
                                                                                    break label946;
                                                                                 }

                                                                                 var305 = 259582250 ^ var305;
                                                                              }
                                                                           }
                                                                        case 15463484:
                                                                           var305 = m3061(var305, 2080846442);
                                                                           double var158 = var14 + 3.01;
                                                                           byte var256 = (byte)(135348701 ^ var305);
                                                                           C03PacketPlayer.C04PacketPlayerPosition var40 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                              var12, var158, var16, (boolean)var256
                                                                           );
                                                                           m3059(var40);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1082789608) {
                                                                              break label932;
                                                                           }

                                                                           var305 = 1826890477 ^ var305;
                                                                           byte var257 = (byte)(1693803312 ^ var305);
                                                                           C03PacketPlayer.C04PacketPlayerPosition var41 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                              var12, var14, var16, (boolean)var257
                                                                           );
                                                                           m3059(var41);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 665524611) {
                                                                              break label933;
                                                                           }

                                                                           var305 = 669782316 ^ var305;
                                                                           byte var85 = (byte)(1125741085 ^ var305);
                                                                           C03PacketPlayer var42 = new C03PacketPlayer((boolean)var85);
                                                                           m3059(var42);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 415994082) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 415994082) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (339164961 ^ var305));

                                                                              int var327 = 571492417 ^ var305;
                                                                              throw new IOException("double");
                                                                           }

                                                                           var305 = 283207097 ^ var305;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1614758614) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1614758614) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (618571949 ^ var305));

                                                                              int var326 = 1980610819 ^ var305;
                                                                              throw new IOException("double");
                                                                           }

                                                                           var305 = m3061(var305, 639742555);

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 72729669) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IOException();
                                                                           } catch (IOException var278) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                 case -1601930216:
                                                                                    var305 = m3061(var305, 1482447769);
                                                                                    break;
                                                                                 case -1362284557:
                                                                                    var305 = m3061(var305, 966095332);
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 1650893010) {
                                                                              int var325 = 1864924119 ^ var305;
                                                                              return;
                                                                           }
                                                                           break label931;
                                                                        case 15463486:
                                                                           var305 = m3061(var305, 1735876108);
                                                                           int var271 = (byte)(325135803 ^ var305);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1693880872) {
                                                                              break label941;
                                                                           }

                                                                           var305 ^= 1882453972;

                                                                           while (true) {
                                                                              byte var78 = (byte)(1666374252 ^ var305);
                                                                              if (var271 >= var78) {
                                                                                 label796:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305)) {
                                                                                       case 7398501:
                                                                                          var305 ^= 127460289;
                                                                                          break label796;
                                                                                       case 122542610:
                                                                                          break;
                                                                                       case 1306961005:
                                                                                       default:
                                                                                          break label941;
                                                                                       case 1646818342:
                                                                                          break label796;
                                                                                    }
                                                                                 }

                                                                                 byte var121 = (byte)(1690974639 ^ var305);
                                                                                 C03PacketPlayer var63 = new C03PacketPlayer((boolean)var121);
                                                                                 m3059(var63);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 642895219) {
                                                                                    break label1031;
                                                                                 }

                                                                                 var305 = 1765097697 ^ var305;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1878772344) {
                                                                                    break label943;
                                                                                 }

                                                                                 var305 = 1474582695 ^ var305;

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 244632490) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                 } catch (RuntimeException var279) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                       case -791081150:
                                                                                          var305 = m3061(var305, 1942162616);
                                                                                          break;
                                                                                       case 2071128720:
                                                                                          var305 = 649490434 ^ var305;
                                                                                          break;
                                                                                       default:
                                                                                          throw new RuntimeException("Error in hash");
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1321298561) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1321298561) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (922015095 ^ var305)
                                                                                       );

                                                                                       int var319 = 1753149904 ^ var305;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305)) {
                                                                                       case 18021907:
                                                                                          int var318 = 180126365 ^ var305;
                                                                                          return;
                                                                                       case 241363115:
                                                                                       default:
                                                                                          break label978;
                                                                                       case 1910658748:
                                                                                          break;
                                                                                       case 2048740521:
                                                                                          return;
                                                                                    }
                                                                                 }
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 446092155) {
                                                                                 break label944;
                                                                              }

                                                                              var305 ^= 190323104;
                                                                              double[] var65 = new double[(byte)(1745535941 ^ var305)];
                                                                              byte var122 = (byte)(1745535951 ^ var305);
                                                                              var65[var122] = 0.41999998688698;
                                                                              byte var123 = (byte)(1745535950 ^ var305);
                                                                              var65[var123] = 0.7531999805212;
                                                                              byte var124 = (byte)(1745535949 ^ var305);
                                                                              var65[var124] = 1.00133597911214;
                                                                              byte var125 = (byte)(1745535948 ^ var305);
                                                                              var65[var125] = 1.16610926093821;
                                                                              byte var126 = (byte)(1745535947 ^ var305);
                                                                              var65[var126] = 1.24918707874468;
                                                                              byte var127 = (byte)(1745535946 ^ var305);
                                                                              var65[var127] = 1.1707870772188;
                                                                              byte var128 = (byte)(1745535945 ^ var305);
                                                                              var65[var128] = 1.0155550727022;
                                                                              byte var129 = (byte)(1745535944 ^ var305);
                                                                              var65[var129] = 0.78502770378924;
                                                                              byte var130 = (byte)(1745535943 ^ var305);
                                                                              var65[var130] = 0.4807108763317;
                                                                              byte var131 = (byte)(1745535942 ^ var305);
                                                                              var65[var131] = 0.10408037809304;
                                                                              double[] var19 = var65;
                                                                              int var20 = var65.length;
                                                                              int var21 = (byte)(1745535951 ^ var305);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1079385723) {
                                                                                 break label944;
                                                                              }

                                                                              for (var305 = 1845305011 ^ var305;
                                                                                 var21 < var20;
                                                                                 var305 = m3061(var305, 775755817)
                                                                              ) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 801041376) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 801041376) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (2028401593 ^ var305));

                                                                                    int var314 = 468810340 ^ var305;
                                                                                    throw new IOException("double");
                                                                                 }

                                                                                 var305 = 1623292669 ^ var305;
                                                                                 double var22 = var19[var21];
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 699743243) {
                                                                                    break label930;
                                                                                 }

                                                                                 var305 = 808397565 ^ var305;
                                                                                 double var202 = var14 + var22;
                                                                                 byte var267 = (byte)(1427737980 ^ var305);
                                                                                 C03PacketPlayer.C04PacketPlayerPosition var73 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                    var12, var202, var16, (boolean)var267
                                                                                 );
                                                                                 m3059(var73);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1462998046) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1462998046) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (611902894 ^ var305));

                                                                                    int var10000 = 1729444535 ^ var305;
                                                                                    throw new RuntimeException("double");
                                                                                 }

                                                                                 var305 = 156504919 ^ var305;
                                                                                 var21 += 1548590634 ^ var305;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -496176806) {
                                                                                    break label945;
                                                                                 }

                                                                                 var305 = 293196700 ^ var305;

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 93658022) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new IllegalAccessException();
                                                                                 } catch (IllegalAccessException var281) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                       case 879541394:
                                                                                          var305 = 1833390791 ^ var305;
                                                                                          break;
                                                                                       case 1772252602:
                                                                                          var305 = 1727957218 ^ var305;
                                                                                          break;
                                                                                       default:
                                                                                          throw new RuntimeException("Error in hash");
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1582705321) {
                                                                                       break label1031;
                                                                                    }
                                                                                 }
                                                                              }

                                                                              label851:
                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305)) {
                                                                                    case 93870675:
                                                                                       var305 ^= 1081311388;
                                                                                       break label851;
                                                                                    case 892218540:
                                                                                       break;
                                                                                    case 1072904645:
                                                                                       break label851;
                                                                                    case 1608235532:
                                                                                    default:
                                                                                       break label943;
                                                                                 }
                                                                              }

                                                                              byte var268 = (byte)(1166302688 ^ var305);
                                                                              C03PacketPlayer.C04PacketPlayerPosition var74 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                 var12, var14, var16, (boolean)var268
                                                                              );
                                                                              m3059(var74);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 740486914) {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 740486914) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (1166028412 ^ var305));

                                                                                 int var315 = 1301559388 ^ var305;
                                                                                 throw new RuntimeException("double");
                                                                              }

                                                                              var305 = 1911863706 ^ var305;
                                                                              var271 += 879813755 ^ var305;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1551424559) {
                                                                                 break label928;
                                                                              }

                                                                              var305 = 1381276689 ^ var305;

                                                                              try {
                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var305) != 99012459) {
                                                                                    throw null;
                                                                                 }

                                                                                 throw new RuntimeException();
                                                                              } catch (RuntimeException var282) {
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var305)) {
                                                                                    case 668572227:
                                                                                       var305 = 1604232312 ^ var305;
                                                                                       break;
                                                                                    case 824427355:
                                                                                       var305 = m3061(var305, 1564602203);
                                                                                       break;
                                                                                    default:
                                                                                       throw new RuntimeException("Error in hash");
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -617825919) {
                                                                                    break label1044;
                                                                                 }

                                                                                 var305 = 1480019295 ^ var305;
                                                                              }
                                                                           }
                                                                        default:
                                                                           m3061(var305, 1467145338);
                                                                           return;
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1772252602) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1242310326 ^ var305)) {
                                                                        int var335 = 862234268 ^ var305;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1456941726
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (737206145 ^ var305)) {
                                                                           var335 = 1184127887 ^ var305;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1148914253
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1983346193 ^ var305)) {
                                                                              var335 = 1587384279 ^ var305;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -573767839
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1239534688 ^ var305)) {
                                                                                 var335 = 2023837107 ^ var305;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -187630270
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1675062662 ^ var305)) {
                                                                                    var335 = 887873182 ^ var305;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 826476634
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1166883818 ^ var305)) {
                                                                                       var335 = 44090110 ^ var305;
                                                                                       throw new IOException();
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -808850440) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (48052235 ^ var305)) {
                                                                     int var380 = 710154912 ^ var305;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 879541394
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1357531447 ^ var305)) {
                                                                        var380 = 998473981 ^ var305;
                                                                        throw new IOException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -367252542) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (1332557891 ^ var305));

                                                            int var379 = 653854481 ^ var305;
                                                            throw new IOException("double");
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1531659009) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (282779331 ^ var305)) {
                                                               int var352 = 1670662028 ^ var305;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 1338432329
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1680543641 ^ var305)) {
                                                                  var352 = 415122290 ^ var305;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -291377030) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1506584343 ^ var305)) {
                                                            int var369 = 918790708 ^ var305;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1551424559
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (222604362 ^ var305)) {
                                                               var369 = 316710951 ^ var305;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1093342551
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (661019342 ^ var305)) {
                                                                  var369 = 1226685221 ^ var305;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1202355170) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (2041321201 ^ var305)) {
                                                         int var366 = 731616045 ^ var305;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 402254698
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (596063653 ^ var305)) {
                                                            var366 = 179939163 ^ var305;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 849494130
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (288817976 ^ var305)) {
                                                               var366 = 122348593 ^ var305;
                                                               throw new IllegalAccessException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1623472686) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1639240501 ^ var305)) {
                                                      int var364 = 1142774562 ^ var305;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 699743243
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (407364126 ^ var305)) {
                                                         var364 = 440741099 ^ var305;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1150888949) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1892775719 ^ var305)) {
                                                   int var359 = 901764216 ^ var305;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1440558502
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (489705239 ^ var305)) {
                                                      var359 = 337214205 ^ var305;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 459439330
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (486974083 ^ var305)) {
                                                         var359 = 1310644965 ^ var305;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 1866390985
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1848566302 ^ var305)) {
                                                            var359 = 227786724 ^ var305;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 1650893010
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1874956098 ^ var305)) {
                                                               var359 = 1486427292 ^ var305;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1082789608) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1938165816 ^ var305)) {
                                                int var348 = 822762344 ^ var305;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1169352189
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1125505563 ^ var305)) {
                                                   var348 = 1805372595 ^ var305;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 455442025
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (143139090 ^ var305)) {
                                                      var348 = 934278102 ^ var305;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -152420550) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (237501741 ^ var305)) {
                                             int var344 = 59870677 ^ var305;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 665524611
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1528008133 ^ var305)) {
                                                var344 = 1666128348 ^ var305;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 417551160
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (495347409 ^ var305)) {
                                                   var344 = 238482114 ^ var305;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 2071128720) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1015392156 ^ var305)) {
                                          int var372 = 2013985523 ^ var305;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 137188627
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1319953382 ^ var305)) {
                                             var372 = 2102735772 ^ var305;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 973991056
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (617810403 ^ var305)) {
                                                var372 = 1411190102 ^ var305;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1178059311) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1804104176 ^ var305)) {
                                       int var333 = 250905050 ^ var305;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -617825919
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1063021059 ^ var305)) {
                                          var333 = 329802201 ^ var305;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1852710398) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1180276352 ^ var305)) {
                                    int var355 = 750810738 ^ var305;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1736251030
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (606087939 ^ var305)) {
                                       var355 = 1189829673 ^ var305;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 1584347843
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (893046542 ^ var305)) {
                                          var355 = 189125920 ^ var305;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 2015461144
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (165737646 ^ var305)) {
                                             var355 = 239233075 ^ var305;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1331592063) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (562624946 ^ var305)) {
                                 int var331 = 955922708 ^ var305;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1881135069
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (13036790 ^ var305)) {
                                    var331 = 1018002100 ^ var305;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 824427355) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (912038242 ^ var305)) {
                              int var341 = 1774525609 ^ var305;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -207638573 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1993310135 ^ var305)
                                 )
                               {
                                 var341 = 1504543838 ^ var305;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -611378135
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1375634469 ^ var305)) {
                                    var341 = 477955584 ^ var305;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -1693880872) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != (85380871 ^ var305));

                     int var324 = 557848006 ^ var305;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1582705321) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (2026682627 ^ var305)) {
                        int var322 = 1017373933 ^ var305;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 642895219 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (335924974 ^ var305)) {
                           var322 = 1775833569 ^ var305;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1494910979) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (159573965 ^ var305)) {
                     int var320 = 291013933 ^ var305;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 1878772344 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (2079166706 ^ var305)) {
                        var320 = 161995463 ^ var305;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != 1079385723) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (1335869081 ^ var305)) {
                  int var316 = 55667231 ^ var305;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == 446092155 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (319886421 ^ var305)) {
                     var316 = 183722411 ^ var305;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -496176806) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (436968430 ^ var305)) {
               int var382 = 239349521 ^ var305;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1839352320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (431952199 ^ var305)) {
                  var382 = 584547563 ^ var305;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -277343631 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (149212573 ^ var305)) {
                     var382 = 505118188 ^ var305;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) != -363418798) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (937382069 ^ var305)) {
            int var328 = 46131472 ^ var305;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == -1008260504 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var305) == (539209967 ^ var305)) {
               var328 = 1131771190 ^ var305;
               throw new IOException("double");
            }
         }
      }
   }

   private static void m3059(Packet<?> var0) {
      int var4 = 98593821;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 788750568) {
         var4 = 733569973;
         C73.sendPacketNoEvent(var0);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1573592489) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1573592489) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 743134099
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -399285856
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 102889594
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 788750568) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1949870572);

         throw new IOException("double");
      }
   }

   static {
      f2909[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2909[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2909[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2909[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2909[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2909[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2909[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2909[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2909[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2909[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2909[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2909[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2909[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2909[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2909[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2909[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2909[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2909[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2909[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(2357198863269650223L).nextInt();
      f2907 = -1212455633 ^ var3;
   }

   public static String oihkgxabnj(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m3060() {
      return new byte[]{
         115,
         71,
         63,
         98,
         96,
         25,
         19,
         119,
         78,
         35,
         90,
         9,
         3,
         52,
         7,
         88,
         57,
         42,
         91,
         108,
         16,
         10,
         62,
         13,
         48,
         89,
         73,
         107,
         47,
         13,
         44,
         12,
         26,
         110,
         117,
         123,
         27,
         89,
         5,
         73,
         80,
         87,
         59,
         37,
         110,
         50,
         57,
         79,
         83,
         110,
         27,
         20,
         25,
         91,
         1,
         42,
         69,
         93,
         37,
         106,
         40,
         6,
         17,
         30,
         20,
         23,
         42,
         61,
         81,
         62,
         91,
         126,
         88,
         91,
         30,
         71,
         77,
         5,
         80,
         63,
         35,
         70,
         37,
         91,
         66,
         62,
         37,
         73,
         103,
         108,
         123,
         28,
         126,
         4,
         47,
         71,
         47,
         41,
         47,
         56,
         22,
         37,
         120,
         19,
         2,
         3,
         73,
         38,
         99,
         113,
         10,
         46
      };
   }

   private static int m3061(int var0, int var1) {
      return var0 ^ var1;
   }

   public static enum DamageType {
      WATCHDOGUP,
      WATCHDOGDOWN,
      NCP,
      VANILLA,
      VERUS,
      SUFFOCATE;

      private static byte[] f719 = m505();

      private DamageType() {
         int var8 = 1440115977;
         super(var1, var2);
         m512(var8, 1539494158);
         m512(236239879, 992312523);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         int var34 = 1623752195;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 105115675) {
            var34 = 1896343818;
            String var1 = cqazfbyirx(m506(), var34);
            byte var2 = 0;
            C127.DamageType var0 = new C127.DamageType();
            WATCHDOGUP = var0;
            String var10 = cqazfbyirx(m507(), var34);
            byte var21 = 1;
            C127.DamageType var3 = new C127.DamageType();
            WATCHDOGDOWN = var3;
            String var11 = cqazfbyirx(m508(), var34);
            byte var22 = 2;
            C127.DamageType var4 = new C127.DamageType();
            NCP = var4;
            String var12 = cqazfbyirx(m509(), var34);
            byte var23 = 3;
            C127.DamageType var5 = new C127.DamageType();
            VANILLA = var5;
            String var13 = cqazfbyirx(m510(), var34);
            byte var24 = 4;
            C127.DamageType var6 = new C127.DamageType();
            VERUS = var6;
            String var14 = cqazfbyirx(m511(), var34);
            byte var25 = 5;
            C127.DamageType var7 = new C127.DamageType();
            SUFFOCATE = var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -2009118637) {
               C127.DamageType[] var9 = new C127.DamageType[6];
               byte var15 = 0;
               C127.DamageType var26 = WATCHDOGUP;
               var9[var15] = var26;
               byte var16 = 1;
               C127.DamageType var27 = WATCHDOGDOWN;
               var9[var16] = var27;
               byte var17 = 2;
               C127.DamageType var28 = NCP;
               var9[var17] = var28;
               byte var18 = 3;
               C127.DamageType var29 = VANILLA;
               var9[var18] = var29;
               byte var19 = 4;
               C127.DamageType var30 = VERUS;
               var9[var19] = var30;
               byte var20 = 5;
               C127.DamageType var31 = SUFFOCATE;
               var9[var20] = var31;
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -2009118637) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (522919739 ^ var34)) {
               int var10000 = 1368320514 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 105115675 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2094003344 ^ var34)) {
                  var10000 = 1060466384 ^ var34;
                  throw new IllegalAccessException();
               }
            }
         }
      }

      public static String cqazfbyirx(byte[] var0, int var1) {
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
            byte[] var27 = f719;
            int var35 = f719.length;
            int var32 = var7 % var35;
            byte var28 = var27[var32];
            byte var23 = (byte)(var21 ^ var28);
            var0[var7] = var23;
            var7++;
         }
      }

      private static byte[] m505() {
         return new byte[]{
            10,
            20,
            98,
            32,
            31,
            75,
            74,
            96,
            34,
            80,
            16,
            49,
            62,
            95,
            104,
            52,
            83,
            71,
            96,
            58,
            121,
            82,
            64,
            119,
            7,
            43,
            77,
            51,
            113,
            86,
            99,
            118,
            3,
            19,
            89,
            30,
            91,
            101,
            56,
            87,
            32,
            27,
            46,
            120,
            123,
            47,
            6,
            42,
            119,
            50,
            31,
            126,
            70,
            84,
            90,
            97,
            31,
            75,
            41,
            26,
            55,
            53,
            41,
            101,
            110,
            74,
            92,
            65,
            112,
            19,
            69,
            42,
            103,
            3,
            113,
            18,
            60,
            121,
            90,
            11,
            81,
            20,
            60,
            48,
            53,
            107,
            16,
            29,
            102,
            50,
            108,
            14,
            14,
            9,
            48,
            88,
            28,
            109,
            100,
            102,
            77,
            127,
            74,
            4,
            88,
            31,
            113,
            64,
            80,
            46,
            123,
            27,
            117,
            39,
            72,
            42,
            13,
            81,
            44,
            71,
            47,
            78,
            12,
            34,
            33,
            34
         };
      }

      private static byte[] m506() {
         return new byte[]{-59, -45, 91, 65, 44, 62, 121, 12, 19, 43, 33, 65, 7, 45, 91, 79, 96, 56, 81, 87, 72, 58};
      }

      private static byte[] m507() {
         return new byte[]{-59, -45, 91, 65, 44, 62, 121, 12, 19, 43, 33, 65, 7, 45, 91, 79, 96, 56, 81, 70, 72, 37, 121, 22, 52, 81};
      }

      private static byte[] m508() {
         return new byte[]{-59, -45, 91, 88, 44, 60, 121, 8};
      }

      private static byte[] m509() {
         return new byte[]{-59, -45, 91, 64, 44, 62, 121, 22, 19, 33, 33, 69, 7, 37, 91, 65};
      }

      private static byte[] m510() {
         return new byte[]{-59, -45, 91, 64, 44, 58, 121, 10, 19, 61, 33, 90};
      }

      private static byte[] m511() {
         return new byte[]{-59, -45, 91, 69, 44, 42, 121, 30, 19, 46, 33, 70, 7, 42, 91, 65, 96, 43, 81, 71};
      }

      private static int m512(int var0, int var1) {
         return var0 ^ var1;
      }
   }
}
