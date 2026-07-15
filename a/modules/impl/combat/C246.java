package a.modules.impl.combat;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C18PacketSpectate;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C246 extends C72 {
   private boolean f1431;
   private double f1432;
   private int f1433;
   private final C52 f1434;
   private final C52 f1435;
   private final C60 f1436;
   private final C311 f1437;
   private static int f1438;
   private transient int f1439;
   private static String f1440 = ByteBuffer.wrap(m1223()).asCharBuffer().toString();
   private static String[] f1441 = new String[15];

   public C246() {
      C16 var3 = C16.COMBAT;
      super("Criticals", var3, "Crit attacks");
      this.f1439 = 1985942645 ^ f1438;
      String[] var48 = new String[]{"Watchdog", "Packet", "Dev", "Verus"};
      C52 var20 = new C52("Mode", "Watchdog", var48);
      this.f1434 = var20;
      String[] var50 = new String[]{"Packet", "Edit"};
      C52 var21 = new C52("Watchdog Mode", "Packet", var50);
      this.f1435 = var21;
      C60 var22 = new C60("Delay", 1.0, 20.0, 0.0, 1.0);
      this.f1436 = var22;
      C311 var23 = new C311();
      this.f1437 = var23;
      C60 var16 = this.f1436;
      C52 var25 = this.f1434;
      Predicate var31 = var1 -> {
         int var15 = 1139193705;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 523615050) {
            label124: {
               label136: {
                  var15 = 204892508;
                  String var3x = vgwgcxuulx(m1216(), var15);
                  label121:
                  if (!var1.is(var3x)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1639140064) {
                        break label124;
                     }

                     var15 = 1027663740;
                     String var11 = vgwgcxuulx(m1215(), var15);
                     if (var1.is(var11)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -368624671) {
                           break label136;
                        }

                        var15 = 645797964;
                        C52 var8 = this.f1435;
                        String var12 = vgwgcxuulx(m1214(), var15);
                        if (var8.is(var12)) {
                           var15 = 28025845;
                           break label121;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 871416417) {
                           break label136;
                        }

                        var15 = 827075971;
                     } else {
                        label109:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                              case 112065984:
                                 var15 = 827075971;
                                 break label109;
                              case 598591254:
                              default:
                                 break label124;
                              case 760652987:
                                 break label109;
                              case 2091046960:
                           }
                        }
                     }

                     byte var29x = (byte)(827075970 ^ var15);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1973326823) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 721670129) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (21363453 ^ var15)) {
                              int var25x = 2045398468 ^ var15;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1973326823 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1343001218 ^ var15)) {
                                 var25x = 869596691 ^ var15;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     var15 = m1224(var15, 338449533);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 141216060) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var16x) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                           case -232161479:
                              var15 = 1654143477 ^ var15;
                              break;
                           case 721670129:
                              var15 = m1224(var15, 2042458092);
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -420958062) {
                        int var24 = 1947288748 ^ var15;
                        return (boolean)var29x;
                     }
                     break label136;
                  } else {
                     var15 = 28025845;
                  }

                  byte var10 = (byte)(28025845 ^ var15);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 224206760) {
                     int var10000 = 694677835 ^ var15;
                     return (boolean)var10;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1180866033) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1268787096 ^ var15)) {
                     int var19 = 269374613 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -420958062 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (587364642 ^ var15)) {
                        var19 = 1771373118 ^ var15;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -368624671 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1571538542 ^ var15)) {
                           var19 = 1663296621 ^ var15;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 224206760 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1389626304 ^ var15)) {
                              var19 = 1755482256 ^ var15;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 871416417 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1871781792 ^ var15)) {
                                 var19 = 1889818476 ^ var15;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -232161479) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (277486429 ^ var15)) {
                  int var27x = 1835415216 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1639140064 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1780182757 ^ var15)) {
                     var27x = 2121960409 ^ var15;
                     throw new IOException("double");
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 523615050) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1863541658);

            throw new RuntimeException("double");
         }
      };
      var16.addParent(var25, var31);
      C52 var18 = this.f1435;
      C52 var27 = this.f1434;
      Predicate var32 = var0 -> {
         int var6 = 1443043394;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1340554734) {
            var6 = 1702975779;
            String var2 = vgwgcxuulx(m1213(), var6);
            return var0.is(var2);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 738904347) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 846148875
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1340554734
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 765815757
            );

            throw new RuntimeException();
         }
      };
      var18.addParent(var27, var32);
      C41[] var29 = new C41[3];
      C52 var43 = this.f1434;
      var29[0] = var43;
      C52 var45 = this.f1435;
      var29[1] = var45;
      C60 var47 = this.f1436;
      var29[2] = var47;
      this.addSettings(var29);
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var4 = 1857106659;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1971951387) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1315739271) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1382315223
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1971951387
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 2078554825
         );

         throw new RuntimeException();
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var324;
      label1631: {
         label1630: {
            label1772: {
               label1628: {
                  label1773: {
                     label1626: {
                        label1625: {
                           label1624: {
                              label1774: {
                                 label1775: {
                                    label1621: {
                                       label1620: {
                                          label1804: {
                                             label1777: {
                                                label1616: {
                                                   label1615: {
                                                      label1778: {
                                                         label1613: {
                                                            label1779: {
                                                               label1611: {
                                                                  label1610: {
                                                                     label1609: {
                                                                        label1608: {
                                                                           label1780: {
                                                                              label1606: {
                                                                                 label1605: {
                                                                                    label1604: {
                                                                                       label1603: {
                                                                                          label1602: {
                                                                                             label1781: {
                                                                                                label1600: {
                                                                                                   label1677: {
                                                                                                      var324 = 1651801641;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                         == 329511243) {
                                                                                                         var324 = 1238952946;
                                                                                                         String var137 = this.f1434.getMode();
                                                                                                         this.setSuffix(var137);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                            != 1321688978) {
                                                                                                            break label1677;
                                                                                                         }

                                                                                                         byte var16;
                                                                                                         var324 = 898874695;
                                                                                                         String var15 = this.f1434.getMode();
                                                                                                         var16 = -1;
                                                                                                         int var27 = var15.hashCode();
                                                                                                         label1596:
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                            var27 ^ var324
                                                                                                         )) {
                                                                                                            case 41502550:
                                                                                                               label1578:
                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var324
                                                                                                                  )) {
                                                                                                                     case 130943786:
                                                                                                                        var324 = 1852712100;
                                                                                                                        break label1578;
                                                                                                                     case 982722232:
                                                                                                                        break;
                                                                                                                     case 1310625255:
                                                                                                                     default:
                                                                                                                        break label1773;
                                                                                                                     case 1859130305:
                                                                                                                        break label1578;
                                                                                                                  }
                                                                                                               }

                                                                                                               String var193 = vgwgcxuulx(m1221(), var324);
                                                                                                               if (var15.equals(var193)
                                                                                                                  != (1852712100 ^ var324)) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1936794915) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != 1936794915
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != (2012518918 ^ var324)
                                                                                                                     );

                                                                                                                     int var356 = 1850277382 ^ var324;
                                                                                                                     throw new RuntimeException("double");
                                                                                                                  }

                                                                                                                  var324 = 1622282919 ^ var324;
                                                                                                                  var16 = (byte)(249312771 ^ var324);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1994502168) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != 1994502168
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != (1826586356 ^ var324)
                                                                                                                     );

                                                                                                                     int var355 = 1498575857 ^ var324;
                                                                                                                     throw new IllegalAccessException("double");
                                                                                                                  }

                                                                                                                  label1549:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 214607481:
                                                                                                                           var324 ^= 1332899267;
                                                                                                                        case 531522979:
                                                                                                                           break label1549;
                                                                                                                        case 1460560562:
                                                                                                                        default:
                                                                                                                           break label1606;
                                                                                                                        case 1468852718:
                                                                                                                     }
                                                                                                                  }

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        != 255955050) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new IllegalAccessException();
                                                                                                                  } catch (IllegalAccessException var319) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 225631746:
                                                                                                                           var324 = 265880199 ^ var324;
                                                                                                                           break;
                                                                                                                        case 1603779056:
                                                                                                                           var324 = 1166388857 ^ var324;
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1941621306) {
                                                                                                                     break label1605;
                                                                                                                  }

                                                                                                                  var324 = m1224(var324, 1326092570);
                                                                                                                  break;
                                                                                                               } else {
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 99944595:
                                                                                                                           var324 ^= 1863576825;
                                                                                                                           break label1596;
                                                                                                                        case 122310983:
                                                                                                                           break;
                                                                                                                        case 575100161:
                                                                                                                        default:
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    != -377530846
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 != (939221048 ^ var324)
                                                                                                                           );

                                                                                                                           int var357 = 1914158158 ^ var324;
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "double"
                                                                                                                           );
                                                                                                                        case 2048069198:
                                                                                                                           break label1596;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            case 130839658:
                                                                                                               var324 = m1224(var324, 710772312);
                                                                                                               String var194 = vgwgcxuulx(m1222(), var324);
                                                                                                               if (var15.equals(var194) != (533609247 ^ var324)
                                                                                                                  )
                                                                                                                {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -26093320) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != -26093320
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != (881486053 ^ var324)
                                                                                                                     );

                                                                                                                     int var354 = 1376647755 ^ var324;
                                                                                                                     throw new RuntimeException("double");
                                                                                                                  }

                                                                                                                  var324 = 695250430 ^ var324;
                                                                                                                  var16 = (byte)(918460131 ^ var324);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -1242253559) {
                                                                                                                     while (true) {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != 290261616
                                                                                                                        ) {
                                                                                                                        }

                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           == (1533437097 ^ var324)) {
                                                                                                                           int var10000 = 335679667 ^ var324;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 == 1788266977
                                                                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 == (1755868713 ^ var324)) {
                                                                                                                              var10000 = 1170687253 ^ var324;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    == -1242253559
                                                                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    == (645877028 ^ var324)) {
                                                                                                                                 var10000 = 812401380 ^ var324;
                                                                                                                                 throw new IOException("double");
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }

                                                                                                                  var324 = m1224(var324, 2110810979);

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        != 36126789) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new IllegalAccessException();
                                                                                                                  } catch (IllegalAccessException var318) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case -726132069:
                                                                                                                           var324 = m1224(var324, 2140089101);
                                                                                                                           break;
                                                                                                                        case 1534585874:
                                                                                                                           var324 = 1316410844 ^ var324;
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 683754224) {
                                                                                                                     break label1779;
                                                                                                                  }

                                                                                                                  var324 = 73785347 ^ var324;
                                                                                                                  break;
                                                                                                               } else {
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 228560194:
                                                                                                                           var324 ^= 515109698;
                                                                                                                        case 812162808:
                                                                                                                           break label1596;
                                                                                                                        case 1319111555:
                                                                                                                        default:
                                                                                                                           break label1604;
                                                                                                                        case 1534447561:
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            case 192665829:
                                                                                                               var324 = 542665701;
                                                                                                               String var192 = vgwgcxuulx(m1220(), var324);
                                                                                                               if (var15.equals(var192)) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 46358313) {
                                                                                                                     break label1611;
                                                                                                                  }

                                                                                                                  var324 = 1215722601;
                                                                                                                  var16 = 1;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1135846218) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != 1135846218
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != 676345644
                                                                                                                     );

                                                                                                                     throw new RuntimeException("double");
                                                                                                                  }

                                                                                                                  label1592:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 207997437:
                                                                                                                           var324 = 1096247994;
                                                                                                                           break label1592;
                                                                                                                        case 1590423626:
                                                                                                                        default:
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    != 572089923
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 != 221240907
                                                                                                                           );

                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "double"
                                                                                                                           );
                                                                                                                        case 1611160800:
                                                                                                                           break label1592;
                                                                                                                        case 1787745229:
                                                                                                                     }
                                                                                                                  }

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        != 244916127) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new RuntimeException();
                                                                                                                  } catch (RuntimeException var320) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case -508414184:
                                                                                                                           var324 = 536603555 ^ var324;
                                                                                                                           break;
                                                                                                                        case 180049362:
                                                                                                                           var324 = 1117439994 ^ var324;
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new RuntimeException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 510487040) {
                                                                                                                     break label1777;
                                                                                                                  }

                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 59822497:
                                                                                                                           var324 ^= 45114653;
                                                                                                                           break label1596;
                                                                                                                        case 89473639:
                                                                                                                           break;
                                                                                                                        case 654129224:
                                                                                                                           break label1596;
                                                                                                                        case 692837915:
                                                                                                                        default:
                                                                                                                           break label1781;
                                                                                                                     }
                                                                                                                  }
                                                                                                               } else {
                                                                                                                  var324 = 25020509;
                                                                                                                  break;
                                                                                                               }
                                                                                                            case 265868401:
                                                                                                               var324 = 55013535;
                                                                                                               String var138 = vgwgcxuulx(m1217(), var324);
                                                                                                               if (var15.equals(var138)) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 440108280) {
                                                                                                                     break label1625;
                                                                                                                  }

                                                                                                                  var324 = 965812075;
                                                                                                                  var16 = 3;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -863437991) {
                                                                                                                     break label1631;
                                                                                                                  }

                                                                                                                  var324 = 25020509;
                                                                                                                  break;
                                                                                                               } else {
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 51575506:
                                                                                                                           var324 = 25020509;
                                                                                                                           break label1596;
                                                                                                                        case 487315322:
                                                                                                                           break;
                                                                                                                        case 876780092:
                                                                                                                        default:
                                                                                                                           break label1603;
                                                                                                                        case 1316938215:
                                                                                                                           break label1596;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            default:
                                                                                                               var324 = m1224(var324, 888042778);
                                                                                                         }

                                                                                                         label1487:
                                                                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                            var16 ^ var324
                                                                                                         )) {
                                                                                                            case 23456420:
                                                                                                               var324 = m1224(var324, 455505747);
                                                                                                               if (mc.objectMouseOver.entityHit == null) {
                                                                                                                  int var464 = 796609318 ^ var324;
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -757204880) {
                                                                                                                  break label1781;
                                                                                                               }

                                                                                                               var324 ^= 1251082600;
                                                                                                               if (mc.thePlayer.onGround
                                                                                                                  == (1355398758 ^ var324)) {
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 210153516:
                                                                                                                           int var461 = 1709787726 ^ var324;
                                                                                                                           return;
                                                                                                                        case 1118396342:
                                                                                                                           return;
                                                                                                                        case 1482602045:
                                                                                                                           break;
                                                                                                                        case 1663144463:
                                                                                                                        default:
                                                                                                                           break label1602;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -2041711822) {
                                                                                                                  break label1603;
                                                                                                               }

                                                                                                               var324 = 406254206 ^ var324;
                                                                                                               int var63 = mc.objectMouseOver.entityHit.hurtResistantTime;
                                                                                                               int var149 = this.f1436.getValue().intValue();
                                                                                                               if (var63 <= var149) {
                                                                                                                  m1224(var324, 2111813680);
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 1207591106) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != 1207591106
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                        != (590994493 ^ var324)
                                                                                                                  );

                                                                                                                  int var455 = 1105790732 ^ var324;
                                                                                                                  throw new IllegalAccessException("double");
                                                                                                               }

                                                                                                               var324 = 1235468023 ^ var324;
                                                                                                               double[] var65 = new double[(byte)(
                                                                                                                  22868715 ^ var324
                                                                                                               )];
                                                                                                               byte var197 = (byte)(22868719 ^ var324);
                                                                                                               var65[var197] = 0.06253453;
                                                                                                               byte var198 = (byte)(22868718 ^ var324);
                                                                                                               var65[var198] = 0.02253453;
                                                                                                               byte var199 = (byte)(22868717 ^ var324);
                                                                                                               var65[var199] = 0.001253453;
                                                                                                               byte var200 = (byte)(22868716 ^ var324);
                                                                                                               var65[var200] = 1.135346E-4;
                                                                                                               double[] var298 = var65;
                                                                                                               int var300 = var65.length;
                                                                                                               int var302 = (byte)(22868719 ^ var324);
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 182949752) {
                                                                                                                  break label1604;
                                                                                                               }

                                                                                                               for (var324 = 1830587975 ^ var324;
                                                                                                                  var302 < var300;
                                                                                                                  var324 = m1224(var324, 909172100)
                                                                                                               ) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1644422467) {
                                                                                                                     break label1606;
                                                                                                                  }

                                                                                                                  var324 = 756528641 ^ var324;
                                                                                                                  double var304 = var298[var302];
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 180245834) {
                                                                                                                     break label1600;
                                                                                                                  }

                                                                                                                  var324 = 730289871 ^ var324;
                                                                                                                  NetHandlerPlayClient var75 = mc.thePlayer.sendQueue;
                                                                                                                  double var223 = mc.thePlayer.posX;
                                                                                                                  double var258 = mc.thePlayer.posY;
                                                                                                                  double var260 = var258 + var304;
                                                                                                                  double var282 = mc.thePlayer.posZ;
                                                                                                                  byte var294 = (byte)(1792056422 ^ var324);
                                                                                                                  C03PacketPlayer.C04PacketPlayerPosition var152 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                                                     var223, var260, var282, (boolean)var294
                                                                                                                  );
                                                                                                                  var75.addToSendQueue(var152);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1451549491) {
                                                                                                                     break label1780;
                                                                                                                  }

                                                                                                                  var324 = 1943005899 ^ var324;
                                                                                                                  UUID var201 = UUID.randomUUID();
                                                                                                                  C18PacketSpectate var76 = new C18PacketSpectate(
                                                                                                                     var201
                                                                                                                  );
                                                                                                                  C73.sendPacketNoEvent(var76);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -923028120) {
                                                                                                                     break label1608;
                                                                                                                  }

                                                                                                                  var324 = 289485138 ^ var324;
                                                                                                                  var302 += 140396542 ^ var324;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1123172344) {
                                                                                                                     break label1609;
                                                                                                                  }

                                                                                                                  label1134:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 3580704:
                                                                                                                           var324 ^= 1595300085;
                                                                                                                        case 1791503416:
                                                                                                                           try {
                                                                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 != 152824683) {
                                                                                                                                 throw null;
                                                                                                                              }

                                                                                                                              throw new IllegalAccessException();
                                                                                                                           } catch (IllegalAccessException var315) {
                                                                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                 var324
                                                                                                                              )) {
                                                                                                                                 case -1170147246:
                                                                                                                                    var324 = 221822502 ^ var324;
                                                                                                                                    break label1134;
                                                                                                                                 case 290261616:
                                                                                                                                    var324 = 1482227810
                                                                                                                                       ^ var324;
                                                                                                                                    break label1134;
                                                                                                                                 default:
                                                                                                                                    throw new IOException(
                                                                                                                                       "Error in hash"
                                                                                                                                    );
                                                                                                                              }
                                                                                                                           }
                                                                                                                        case 761585229:
                                                                                                                           break;
                                                                                                                        case 880465252:
                                                                                                                        default:
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    != 1986491560
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 != (1889116951 ^ var324)
                                                                                                                           );

                                                                                                                           int var432 = 1247651698 ^ var324;
                                                                                                                           throw new RuntimeException("double");
                                                                                                                     }
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -746256030) {
                                                                                                                     break label1615;
                                                                                                                  }
                                                                                                               }

                                                                                                               var324 = 1981851823 ^ var324;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -754540488) {
                                                                                                                  break label1605;
                                                                                                               }

                                                                                                               var324 = 1196375747 ^ var324;

                                                                                                               try {
                                                                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var324)
                                                                                                                     != 76319732) {
                                                                                                                     throw null;
                                                                                                                  }

                                                                                                                  throw new IOException();
                                                                                                               } catch (IOException var312) {
                                                                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                     var324
                                                                                                                  )) {
                                                                                                                     case -377530846:
                                                                                                                        var324 = 1577185110 ^ var324;
                                                                                                                        break;
                                                                                                                     case 1060455624:
                                                                                                                        var324 = 80260363 ^ var324;
                                                                                                                        break;
                                                                                                                     default:
                                                                                                                        throw new IOException("Error in hash");
                                                                                                                  }
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  == 426781840) {
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 50013718:
                                                                                                                           int var448 = 906949050 ^ var324;
                                                                                                                           return;
                                                                                                                        case 84749840:
                                                                                                                           return;
                                                                                                                        case 1991177441:
                                                                                                                        default:
                                                                                                                           break label1628;
                                                                                                                        case 2079881786:
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                               break label1604;
                                                                                                            case 23456421:
                                                                                                               var324 = m1224(var324, 1501659351);
                                                                                                               if (C86.attacking == (1492928650 ^ var324)) {
                                                                                                                  int var431 = 1843182754 ^ var324;
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -941472686) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != -941472686
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                        != (2080790536 ^ var324)
                                                                                                                  );

                                                                                                                  int var430 = 1006509819 ^ var324;
                                                                                                                  throw new RuntimeException("double");
                                                                                                               }

                                                                                                               var324 = 147576856 ^ var324;
                                                                                                               if (C86.target == null) {
                                                                                                                  int var429 = 1696031930 ^ var324;
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -2118351726) {
                                                                                                                  break label1610;
                                                                                                               }

                                                                                                               var324 = 1659220252 ^ var324;
                                                                                                               if (var1.isOnGround() == (852631950 ^ var324)) {
                                                                                                                  m1224(var324, 133354918);
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -1768878991) {
                                                                                                                  break label1677;
                                                                                                               }

                                                                                                               label1662: {
                                                                                                                  var324 = 637402164 ^ var324;
                                                                                                                  int var82 = C86.target.hurtResistantTime;
                                                                                                                  label1483:
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var82 ^ var324
                                                                                                                  )) {
                                                                                                                     case 216836692:
                                                                                                                        while (true) {
                                                                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                              var324
                                                                                                                           )) {
                                                                                                                              case 216836791:
                                                                                                                                 var324 ^= 813863187;
                                                                                                                                 break label1483;
                                                                                                                              case 1105049745:
                                                                                                                                 break;
                                                                                                                              case 1515943259:
                                                                                                                                 break label1483;
                                                                                                                              case 1552159866:
                                                                                                                              default:
                                                                                                                                 break label1779;
                                                                                                                           }
                                                                                                                        }
                                                                                                                     case 216836696:
                                                                                                                        while (true) {
                                                                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                              var324
                                                                                                                           )) {
                                                                                                                              case 116077297:
                                                                                                                              default:
                                                                                                                                 break label1615;
                                                                                                                              case 216836791:
                                                                                                                                 var324 ^= 813863187;
                                                                                                                                 break label1483;
                                                                                                                              case 338430292:
                                                                                                                                 break;
                                                                                                                              case 1671229575:
                                                                                                                                 break label1483;
                                                                                                                           }
                                                                                                                        }
                                                                                                                     case 216836698:
                                                                                                                        var324 = m1224(var324, 526890720);
                                                                                                                        break label1662;
                                                                                                                     case 216836782:
                                                                                                                        while (true) {
                                                                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                              var324
                                                                                                                           )) {
                                                                                                                              case 216836791:
                                                                                                                                 var324 ^= 526890720;
                                                                                                                              case 838689510:
                                                                                                                                 break label1662;
                                                                                                                              case 1237562493:
                                                                                                                                 break;
                                                                                                                              case 1276669299:
                                                                                                                              default:
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var324
                                                                                                                                          )
                                                                                                                                          != 1534585874
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var324
                                                                                                                                       )
                                                                                                                                       != (393484939 ^ var324)
                                                                                                                                 );

                                                                                                                                 int var412 = 1450482382
                                                                                                                                    ^ var324;
                                                                                                                                 throw new IOException("double");
                                                                                                                           }
                                                                                                                        }
                                                                                                                     default:
                                                                                                                        while (true) {
                                                                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                              var324
                                                                                                                           )) {
                                                                                                                              case 216836791:
                                                                                                                                 int var411 = 571419026
                                                                                                                                    ^ var324;
                                                                                                                                 return;
                                                                                                                              case 391987297:
                                                                                                                              default:
                                                                                                                                 break label1611;
                                                                                                                              case 457442161:
                                                                                                                                 return;
                                                                                                                              case 1431726658:
                                                                                                                           }
                                                                                                                        }
                                                                                                                  }

                                                                                                                  byte var161 = (byte)(665668777 ^ var324);
                                                                                                                  var1.setOnGround((boolean)var161);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1030382921) {
                                                                                                                     break label1613;
                                                                                                                  }

                                                                                                                  var324 = 847096373 ^ var324;
                                                                                                                  double var163 = var1.getY();
                                                                                                                  ThreadLocalRandom var230 = ThreadLocalRandom.current();
                                                                                                                  double var231 = var230.nextDouble(
                                                                                                                     0.001, 0.0011
                                                                                                                  );
                                                                                                                  double var165 = var163 + var231;
                                                                                                                  var1.setY(var165);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -1366870816) {
                                                                                                                     break label1778;
                                                                                                                  }

                                                                                                                  var324 = 444297081 ^ var324;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     == 2103201576) {
                                                                                                                     while (true) {
                                                                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var324
                                                                                                                        )) {
                                                                                                                           case 240931968:
                                                                                                                              var324 ^= 1322822629;
                                                                                                                           case 1617900870:
                                                                                                                              try {
                                                                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    != 248467603) {
                                                                                                                                    throw null;
                                                                                                                                 }

                                                                                                                                 throw new IOException();
                                                                                                                              } catch (IOException var310) {
                                                                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                    var324
                                                                                                                                 )) {
                                                                                                                                    case -1245948536:
                                                                                                                                       var324 = 1482641031
                                                                                                                                          ^ var324;
                                                                                                                                       break;
                                                                                                                                    case 194580482:
                                                                                                                                       var324 = m1224(
                                                                                                                                          var324, 261875254
                                                                                                                                       );
                                                                                                                                       break;
                                                                                                                                    default:
                                                                                                                                       throw new RuntimeException(
                                                                                                                                          "Error in hash"
                                                                                                                                       );
                                                                                                                                 }

                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    != 2001084850) {
                                                                                                                                    do {
                                                                                                                                       while (
                                                                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var324
                                                                                                                                             )
                                                                                                                                             != 2001084850
                                                                                                                                       ) {
                                                                                                                                       }
                                                                                                                                    } while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var324
                                                                                                                                          )
                                                                                                                                          != (
                                                                                                                                             984255738 ^ var324
                                                                                                                                          )
                                                                                                                                    );

                                                                                                                                    int var421 = 1866562943
                                                                                                                                       ^ var324;
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }

                                                                                                                                 int var420 = 2076717086
                                                                                                                                    ^ var324;
                                                                                                                                 return;
                                                                                                                              }
                                                                                                                           case 540197996:
                                                                                                                              break;
                                                                                                                           case 641773632:
                                                                                                                           default:
                                                                                                                              while (true) {
                                                                                                                                 while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var324
                                                                                                                                       )
                                                                                                                                       != 225631746
                                                                                                                                 ) {
                                                                                                                                 }

                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    == (636161685 ^ var324)) {
                                                                                                                                    int var418 = 1513712345
                                                                                                                                       ^ var324;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var324
                                                                                                                                          )
                                                                                                                                          == -508414184
                                                                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var324
                                                                                                                                          )
                                                                                                                                          == (
                                                                                                                                             1627833495
                                                                                                                                                ^ var324
                                                                                                                                          )) {
                                                                                                                                       var418 = 1720943935
                                                                                                                                          ^ var324;
                                                                                                                                       throw new IOException(
                                                                                                                                          "double"
                                                                                                                                       );
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }
                                                                                                                  break label1677;
                                                                                                               }

                                                                                                               byte var153 = (byte)(138963802 ^ var324);
                                                                                                               var1.setOnGround((boolean)var153);
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 1111710416) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != 1111710416
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                        != (254274178 ^ var324)
                                                                                                                  );

                                                                                                                  int var415 = 1524057546 ^ var324;
                                                                                                                  throw new IOException("double");
                                                                                                               }

                                                                                                               var324 = 432626042 ^ var324;
                                                                                                               double var155 = var1.getY();
                                                                                                               double var157 = var155 + 0.03;
                                                                                                               ThreadLocalRandom var227 = ThreadLocalRandom.current();
                                                                                                               double var228 = var227.nextDouble(0.001, 0.0011);
                                                                                                               double var159 = var157 + var228;
                                                                                                               var1.setY(var159);
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  == -1945530112) {
                                                                                                                  int var414 = 614581768 ^ var324;
                                                                                                                  return;
                                                                                                               }
                                                                                                               break label1616;
                                                                                                            case 23456426:
                                                                                                               var324 = m1224(var324, 1862252945);
                                                                                                               C52 var88 = this.f1435;
                                                                                                               String var167 = vgwgcxuulx(m1218(), var324);
                                                                                                               if (var88.is(var167) == (1870819788 ^ var324)) {
                                                                                                                  var324 ^= 1470858382;
                                                                                                               } else {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 2081656419) {
                                                                                                                     break label1677;
                                                                                                                  }

                                                                                                                  var324 ^= 2047491639;
                                                                                                                  if (C86.attacking == (361254907 ^ var324)) {
                                                                                                                     label1511:
                                                                                                                     while (true) {
                                                                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var324
                                                                                                                        )) {
                                                                                                                           case 163057534:
                                                                                                                              var324 ^= 765573817;
                                                                                                                              break label1511;
                                                                                                                           case 531940869:
                                                                                                                           default:
                                                                                                                              break label1626;
                                                                                                                           case 1110915011:
                                                                                                                              break label1511;
                                                                                                                           case 2011842665:
                                                                                                                        }
                                                                                                                     }
                                                                                                                  } else {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        != -1404928040) {
                                                                                                                        break label1775;
                                                                                                                     }

                                                                                                                     var324 = 1458347172 ^ var324;
                                                                                                                     if (var1.isOnGround()
                                                                                                                        == (1130681183 ^ var324)) {
                                                                                                                        var324 = 2068653597 ^ var324;
                                                                                                                     } else {
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != 455514874) {
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    != 455514874
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 != (1391476901 ^ var324)
                                                                                                                           );

                                                                                                                           int var371 = 196587598 ^ var324;
                                                                                                                           throw new RuntimeException("double");
                                                                                                                        }

                                                                                                                        var324 = 16813842 ^ var324;
                                                                                                                        if (C198.isStepping
                                                                                                                           != (1113873485 ^ var324)) {
                                                                                                                           var324 ^= 2051909903;
                                                                                                                        } else {
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != 321053290) {
                                                                                                                              break label1773;
                                                                                                                           }

                                                                                                                           var324 ^= 439909441;
                                                                                                                           if (C86.target == null) {
                                                                                                                              label1505:
                                                                                                                              while (true) {
                                                                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var324
                                                                                                                                 )) {
                                                                                                                                    case 187835979:
                                                                                                                                       var324 ^= 1618335054;
                                                                                                                                    case 286982658:
                                                                                                                                       break label1505;
                                                                                                                                    case 830436306:
                                                                                                                                    default:
                                                                                                                                       break label1616;
                                                                                                                                    case 1897535528:
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           } else {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 != -1025441694) {
                                                                                                                                 break label1781;
                                                                                                                              }

                                                                                                                              var324 ^= 577710546;
                                                                                                                              int var96 = C86.target.hurtTime;
                                                                                                                              int var171 = this.f1436
                                                                                                                                 .getValue()
                                                                                                                                 .intValue();
                                                                                                                              if (var96 < var171) {
                                                                                                                                 var324 ^= 1109064860;
                                                                                                                              } else {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    != -778547469) {
                                                                                                                                    break label1625;
                                                                                                                                 }

                                                                                                                                 var324 = 514383667 ^ var324;
                                                                                                                                 double[] var98 = new double[(byte)(
                                                                                                                                    1687934703 ^ var324
                                                                                                                                 )];
                                                                                                                                 byte var202 = (byte)(
                                                                                                                                    1687934701 ^ var324
                                                                                                                                 );
                                                                                                                                 var98[var202] = 0.06F;
                                                                                                                                 byte var203 = (byte)(
                                                                                                                                    1687934700 ^ var324
                                                                                                                                 );
                                                                                                                                 var98[var203] = 0.01F;
                                                                                                                                 double[] var299 = var98;
                                                                                                                                 int var301 = var98.length;
                                                                                                                                 int var303 = (byte)(
                                                                                                                                    1687934701 ^ var324
                                                                                                                                 );
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    != 618575723) {
                                                                                                                                    break label1778;
                                                                                                                                 }

                                                                                                                                 for (var324 = 1903086388
                                                                                                                                       ^ var324;
                                                                                                                                    var303 < var301;
                                                                                                                                    var324 = m1224(
                                                                                                                                       var324, 447578714
                                                                                                                                    )
                                                                                                                                 ) {
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var324
                                                                                                                                       )
                                                                                                                                       != -1347883320) {
                                                                                                                                       break label1780;
                                                                                                                                    }

                                                                                                                                    var324 = 836839067 ^ var324;
                                                                                                                                    double var306 = var299[var303];
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var324
                                                                                                                                       )
                                                                                                                                       != 547478033) {
                                                                                                                                       break label1677;
                                                                                                                                    }

                                                                                                                                    var324 = 2074034173
                                                                                                                                       ^ var324;
                                                                                                                                    NetHandlerPlayClient var108 = mc.thePlayer
                                                                                                                                       .sendQueue;
                                                                                                                                    double var239 = mc.thePlayer
                                                                                                                                       .posX;
                                                                                                                                    double var264 = mc.thePlayer
                                                                                                                                       .posY;
                                                                                                                                    double var266 = var264
                                                                                                                                       + var306;
                                                                                                                                    double var286 = Math.random();
                                                                                                                                    double var288 = var286
                                                                                                                                       * 0.001;
                                                                                                                                    double var268 = var266
                                                                                                                                       + var288;
                                                                                                                                    double var292 = mc.thePlayer
                                                                                                                                       .posZ;
                                                                                                                                    byte var297 = (byte)(
                                                                                                                                       1602946239 ^ var324
                                                                                                                                    );
                                                                                                                                    C03PacketPlayer.C04PacketPlayerPosition var174 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                                                                       var239,
                                                                                                                                       var268,
                                                                                                                                       var292,
                                                                                                                                       (boolean)var297
                                                                                                                                    );
                                                                                                                                    var108.addToSendQueue(
                                                                                                                                       var174
                                                                                                                                    );
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var324
                                                                                                                                       )
                                                                                                                                       != -61331974) {
                                                                                                                                       break label1624;
                                                                                                                                    }

                                                                                                                                    var324 = 1197840980
                                                                                                                                       ^ var324;
                                                                                                                                    var303 += 418291434
                                                                                                                                       ^ var324;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var324
                                                                                                                                       )
                                                                                                                                       != -948635816) {
                                                                                                                                       break label1628;
                                                                                                                                    }

                                                                                                                                    var324 = m1224(
                                                                                                                                       var324, 961400332
                                                                                                                                    );

                                                                                                                                    try {
                                                                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                             var324
                                                                                                                                          )
                                                                                                                                          != 19680540) {
                                                                                                                                          throw null;
                                                                                                                                       }

                                                                                                                                       throw new IOException();
                                                                                                                                    } catch (IOException var322) {
                                                                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                          var324
                                                                                                                                       )) {
                                                                                                                                          case -1652745101:
                                                                                                                                             var324 = 2096577549
                                                                                                                                                ^ var324;
                                                                                                                                             break;
                                                                                                                                          case 219842361:
                                                                                                                                             var324 = 788254564
                                                                                                                                                ^ var324;
                                                                                                                                             break;
                                                                                                                                          default:
                                                                                                                                             throw new IllegalAccessException(
                                                                                                                                                "Error in hash"
                                                                                                                                             );
                                                                                                                                       }

                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var324
                                                                                                                                          )
                                                                                                                                          != 2059729944) {
                                                                                                                                          break label1615;
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 var324 = m1224(
                                                                                                                                    var324, 769452187
                                                                                                                                 );
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               if (var1.isPre() == (942273858 ^ var324)) {
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 108303543:
                                                                                                                           return;
                                                                                                                        case 215053062:
                                                                                                                           int var409 = 218693994 ^ var324;
                                                                                                                           return;
                                                                                                                        case 597113323:
                                                                                                                        default:
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    != -1373935975
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 != (5000629 ^ var324)
                                                                                                                           );

                                                                                                                           int var408 = 1306651003 ^ var324;
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "double"
                                                                                                                           );
                                                                                                                        case 741265007:
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -1051743727) {
                                                                                                                  break label1677;
                                                                                                               }

                                                                                                               var324 = 1400281799 ^ var324;
                                                                                                               C52 var112 = this.f1435;
                                                                                                               String var175 = vgwgcxuulx(m1219(), var324);
                                                                                                               if (var112.is(var175) == (1801416581 ^ var324)) {
                                                                                                                  int var407 = 1585421229 ^ var324;
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 1526430763) {
                                                                                                                  break label1608;
                                                                                                               }

                                                                                                               var324 = 1937486927 ^ var324;
                                                                                                               C359 var114 = C359.INSTANCE;
                                                                                                               if (var114.isEnabled(C95.class)
                                                                                                                  != (405068746 ^ var324)) {
                                                                                                                  int var406 = 755249122 ^ var324;
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -1054417328) {
                                                                                                                  break label1677;
                                                                                                               }

                                                                                                               var324 ^= 31419197;
                                                                                                               if (C198.isStepping != (435925239 ^ var324)) {
                                                                                                                  m1224(var324, 752567519);
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -807565384) {
                                                                                                                  break label1777;
                                                                                                               }

                                                                                                               var324 = 2077252818 ^ var324;
                                                                                                               if (C86.attacking == (1647045669 ^ var324)) {
                                                                                                                  int var402 = 1460344845 ^ var324;
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 291463467) {
                                                                                                                  while (true) {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != -1510640039
                                                                                                                     ) {
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        == (1980315057 ^ var324)) {
                                                                                                                        int var399 = 1293131019 ^ var324;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              == -1652745101
                                                                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              == (457421293 ^ var324)) {
                                                                                                                           var399 = 1208701725 ^ var324;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 == 291463467
                                                                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 == (766099463 ^ var324)) {
                                                                                                                              var399 = 277934234 ^ var324;
                                                                                                                              throw new IllegalAccessException(
                                                                                                                                 "double"
                                                                                                                              );
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               var324 = 1466898220 ^ var324;
                                                                                                               if (var1.isOnGround() == (893713161 ^ var324)) {
                                                                                                                  label1361:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 34577956:
                                                                                                                        default:
                                                                                                                           break label1613;
                                                                                                                        case 120951589:
                                                                                                                           var324 ^= 1702479186;
                                                                                                                        case 1330704671:
                                                                                                                           break label1361;
                                                                                                                        case 1606152368:
                                                                                                                     }
                                                                                                                  }

                                                                                                                  byte var177 = (byte)(1346190939 ^ var324);
                                                                                                                  this.f1433 = var177;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     == -2115374374) {
                                                                                                                     var324 = 1836393732 ^ var324;

                                                                                                                     try {
                                                                                                                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != 112953408) {
                                                                                                                           throw null;
                                                                                                                        }

                                                                                                                        throw new RuntimeException();
                                                                                                                     } catch (RuntimeException var313) {
                                                                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                           var324
                                                                                                                        )) {
                                                                                                                           case -364848391:
                                                                                                                              var324 = m1224(var324, 1595290546);
                                                                                                                              break;
                                                                                                                           case 1788266977:
                                                                                                                              var324 = 1326248401 ^ var324;
                                                                                                                              break;
                                                                                                                           default:
                                                                                                                              throw new IllegalAccessException(
                                                                                                                                 "Error in hash"
                                                                                                                              );
                                                                                                                        }
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        == 317802347) {
                                                                                                                        m1224(var324, 1467931845);
                                                                                                                        return;
                                                                                                                     }
                                                                                                                     break label1626;
                                                                                                                  }
                                                                                                                  break label1804;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -1440229303) {
                                                                                                                  break label1804;
                                                                                                               }

                                                                                                               var324 = 1264433513 ^ var324;
                                                                                                               int var178 = this.f1433;
                                                                                                               byte var204 = (byte)(2115584609 ^ var324);
                                                                                                               int var179 = var178 + var204;
                                                                                                               this.f1433 = var179;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -255192317) {
                                                                                                                  break label1620;
                                                                                                               }

                                                                                                               var324 ^= 360923025;
                                                                                                               int var123 = this.f1433;
                                                                                                               byte var180 = (byte)(1805286899 ^ var324);
                                                                                                               if (var123 <= var180) {
                                                                                                                  int var393 = 1589283289 ^ var324;
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 1557393291) {
                                                                                                                  break label1621;
                                                                                                               }

                                                                                                               var324 = 209136127 ^ var324;
                                                                                                               byte var191;
                                                                                                               if (this.f1431 == (1743606798 ^ var324)) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1063952499) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != 1063952499
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != (5029060 ^ var324)
                                                                                                                     );

                                                                                                                     int var376 = 1684172938 ^ var324;
                                                                                                                     throw new IOException("double");
                                                                                                                  }

                                                                                                                  var324 ^= 415679906;
                                                                                                                  var191 = (byte)(2133561773 ^ var324);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -111375005) {
                                                                                                                     break label1625;
                                                                                                                  }

                                                                                                                  var324 = 1910996793 ^ var324;

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        != 212664460) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new IOException();
                                                                                                                  } catch (IOException var317) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case -1373935975:
                                                                                                                           var324 = m1224(var324, 1057024634);
                                                                                                                           break;
                                                                                                                        case 1986491560:
                                                                                                                           var324 = m1224(var324, 68118588);
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new RuntimeException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1444689224) {
                                                                                                                     break label1615;
                                                                                                                  }

                                                                                                                  var324 = m1224(var324, 1270316988);
                                                                                                               } else {
                                                                                                                  label1389:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 157005110:
                                                                                                                           var324 ^= 1086352221;
                                                                                                                        case 937810710:
                                                                                                                           var191 = (byte)(657276755 ^ var324);
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != 963246745) {
                                                                                                                              break label1774;
                                                                                                                           }

                                                                                                                           var324 = 1717159494 ^ var324;
                                                                                                                           break label1389;
                                                                                                                        case 1045461208:
                                                                                                                           break;
                                                                                                                        case 1395455343:
                                                                                                                        default:
                                                                                                                           break label1775;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               this.f1431 = (boolean)var191;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 195545258) {
                                                                                                                  break label1609;
                                                                                                               }

                                                                                                               var324 = 83445678 ^ var324;
                                                                                                               double var184 = var1.getY();
                                                                                                               double var247;
                                                                                                               if (this.f1431 != (1166917307 ^ var324)) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 745403866) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != 745403866
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != (208992455 ^ var324)
                                                                                                                     );

                                                                                                                     int var380 = 278228312 ^ var324;
                                                                                                                     throw new RuntimeException("double");
                                                                                                                  }

                                                                                                                  var324 = 705550038 ^ var324;
                                                                                                                  var247 = 0.015;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 2080588651) {
                                                                                                                     break label1774;
                                                                                                                  }

                                                                                                                  var324 = 2040022383 ^ var324;

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        != 181322027) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new IOException();
                                                                                                                  } catch (IOException var316) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case -1329502192:
                                                                                                                           var324 = 1869754863 ^ var324;
                                                                                                                           break;
                                                                                                                        case 700324112:
                                                                                                                           var324 = m1224(var324, 2086526927);
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new RuntimeException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -883890325) {
                                                                                                                     break label1772;
                                                                                                                  }

                                                                                                                  var324 = 2076156851 ^ var324;
                                                                                                               } else {
                                                                                                                  var324 = m1224(var324, 1426398004);
                                                                                                                  var247 = 0.01;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -2075841416) {
                                                                                                                     break label1624;
                                                                                                                  }

                                                                                                                  var324 = 308091601 ^ var324;
                                                                                                               }

                                                                                                               double var186 = var184 + var247;
                                                                                                               double var243 = Math.random();
                                                                                                               double var245 = var243 * 1.0E-4;
                                                                                                               double var188 = var186 - var245;
                                                                                                               var1.setY(var188);
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 380500720) {
                                                                                                                  break label1774;
                                                                                                               }

                                                                                                               var324 = 513081043 ^ var324;
                                                                                                               byte var190 = (byte)(474038669 ^ var324);
                                                                                                               var1.setOnGround((boolean)var190);
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -502657944) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != -502657944
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                        != (425622955 ^ var324)
                                                                                                                  );

                                                                                                                  int var386 = 1714787932 ^ var324;
                                                                                                                  throw new IllegalAccessException("double");
                                                                                                               }

                                                                                                               label1497:
                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var324
                                                                                                                  )) {
                                                                                                                     case 113144640:
                                                                                                                        var324 ^= 2119103102;
                                                                                                                        break label1497;
                                                                                                                     case 907005857:
                                                                                                                        break;
                                                                                                                     case 1238484800:
                                                                                                                        break label1497;
                                                                                                                     case 1595484327:
                                                                                                                     default:
                                                                                                                        break label1487;
                                                                                                                  }
                                                                                                               }

                                                                                                               try {
                                                                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var324)
                                                                                                                     != 234753705) {
                                                                                                                     throw null;
                                                                                                                  }

                                                                                                                  throw new IOException();
                                                                                                               } catch (IOException var314) {
                                                                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                     var324
                                                                                                                  )) {
                                                                                                                     case 95520555:
                                                                                                                        var324 = 1033586775 ^ var324;
                                                                                                                        break;
                                                                                                                     case 276668315:
                                                                                                                        var324 = m1224(var324, 1059244865);
                                                                                                                        break;
                                                                                                                     default:
                                                                                                                        throw new IOException("Error in hash");
                                                                                                                  }
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -378813038) {
                                                                                                                  break label1630;
                                                                                                               }

                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var324
                                                                                                                  )) {
                                                                                                                     case 76039413:
                                                                                                                        int var383 = 1745718426 ^ var324;
                                                                                                                        return;
                                                                                                                     case 296679510:
                                                                                                                        return;
                                                                                                                     case 1236887213:
                                                                                                                     default:
                                                                                                                        break label1608;
                                                                                                                     case 1452943679:
                                                                                                                  }
                                                                                                               }
                                                                                                            case 23456427:
                                                                                                               var324 = 1783563219 ^ var324;
                                                                                                               if (mc.objectMouseOver.entityHit == null) {
                                                                                                                  m1224(var324, 1578254246);
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 1503026291) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != 1503026291
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                        != (509472853 ^ var324)
                                                                                                                  );

                                                                                                                  int var368 = 396071194 ^ var324;
                                                                                                                  throw new IOException("double");
                                                                                                               }

                                                                                                               var324 = 1127360196 ^ var324;
                                                                                                               if (mc.thePlayer.onGround
                                                                                                                  == (671149386 ^ var324)) {
                                                                                                                  int var367 = 488642914 ^ var324;
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 1074227793) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != 1074227793
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                        != (764184819 ^ var324)
                                                                                                                  );

                                                                                                                  int var366 = 532170489 ^ var324;
                                                                                                                  throw new IllegalAccessException("double");
                                                                                                               }

                                                                                                               var324 = 334951536 ^ var324;
                                                                                                               int var41 = mc.objectMouseOver.entityHit.hurtResistantTime;
                                                                                                               int var142 = this.f1436.getValue().intValue();
                                                                                                               if (var41 <= var142) {
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 70052630:
                                                                                                                           int var365 = 248966418 ^ var324;
                                                                                                                           return;
                                                                                                                        case 1123392565:
                                                                                                                        default:
                                                                                                                           break label1621;
                                                                                                                        case 1426790415:
                                                                                                                           break;
                                                                                                                        case 1852388989:
                                                                                                                           return;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != -542062127) {
                                                                                                                  break label1620;
                                                                                                               }

                                                                                                               var324 = 312951821 ^ var324;
                                                                                                               double[] var43 = new double[(byte)(
                                                                                                                  693198132 ^ var324
                                                                                                               )];
                                                                                                               byte var4 = (byte)(693198135 ^ var324);
                                                                                                               var43[var4] = 0.006253453;
                                                                                                               byte var195 = (byte)(693198134 ^ var324);
                                                                                                               var43[var195] = 0.002253453;
                                                                                                               byte var196 = (byte)(693198133 ^ var324);
                                                                                                               var43[var196] = 0.001253453;
                                                                                                               double[] var17 = var43;
                                                                                                               int var18 = var43.length;
                                                                                                               int var19 = (byte)(693198135 ^ var324);
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  != 1250617785) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != 1250617785
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                        != (395750650 ^ var324)
                                                                                                                  );

                                                                                                                  int var364 = 766010181 ^ var324;
                                                                                                                  throw new IOException("double");
                                                                                                               }

                                                                                                               for (var324 = 1720983589 ^ var324;
                                                                                                                  var19 < var18;
                                                                                                                  var324 = 266570812 ^ var324
                                                                                                               ) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 2116806802) {
                                                                                                                     break label1630;
                                                                                                                  }

                                                                                                                  var324 = 608138353 ^ var324;
                                                                                                                  double var20 = var17[var19];
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != 1607486235) {
                                                                                                                     break label1603;
                                                                                                                  }

                                                                                                                  var324 ^= 1458336166;
                                                                                                                  NetHandlerPlayClient var53 = mc.thePlayer.sendQueue;
                                                                                                                  double var211 = mc.thePlayer.posX;
                                                                                                                  double var252 = mc.thePlayer.posY;
                                                                                                                  double var254 = var252 + var20;
                                                                                                                  double var276 = mc.thePlayer.posZ;
                                                                                                                  byte var14 = (byte)(1024882885 ^ var324);
                                                                                                                  C03PacketPlayer.C04PacketPlayerPosition var145 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                                                     var211, var254, var276, (boolean)var14
                                                                                                                  );
                                                                                                                  var53.addToSendQueue(var145);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -390871511) {
                                                                                                                     break label1602;
                                                                                                                  }

                                                                                                                  var324 ^= 21308003;
                                                                                                                  var19 += 1012095655 ^ var324;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     != -493169359) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              != -493169359
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           != (865685496 ^ var324)
                                                                                                                     );

                                                                                                                     int var362 = 1831398792 ^ var324;
                                                                                                                     throw new IOException("double");
                                                                                                                  }

                                                                                                                  label1297:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case 56776724:
                                                                                                                        default:
                                                                                                                           break label1625;
                                                                                                                        case 81871858:
                                                                                                                           var324 ^= 149812333;
                                                                                                                           break label1297;
                                                                                                                        case 913121470:
                                                                                                                           break;
                                                                                                                        case 1190215116:
                                                                                                                           break label1297;
                                                                                                                     }
                                                                                                                  }

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        != 103892503) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new RuntimeException();
                                                                                                                  } catch (RuntimeException var321) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var324
                                                                                                                     )) {
                                                                                                                        case -1510640039:
                                                                                                                           var324 = 1956143077 ^ var324;
                                                                                                                           break;
                                                                                                                        case 572089923:
                                                                                                                           var324 = 610655718 ^ var324;
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new RuntimeException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        != 20416882) {
                                                                                                                        break label1631;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var324
                                                                                                                  )) {
                                                                                                                     case 177139095:
                                                                                                                        var324 ^= 1199766349;
                                                                                                                     case 773973225:
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           == 1111241464) {
                                                                                                                           var324 = 2001426334 ^ var324;

                                                                                                                           try {
                                                                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 != 103328105) {
                                                                                                                                 throw null;
                                                                                                                              }

                                                                                                                              throw new IOException();
                                                                                                                           } catch (IOException var311) {
                                                                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                 var324
                                                                                                                              )) {
                                                                                                                                 case -127496693:
                                                                                                                                    var324 = 255474364 ^ var324;
                                                                                                                                    break;
                                                                                                                                 case 968269523:
                                                                                                                                    var324 = m1224(
                                                                                                                                       var324, 385890471
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                 default:
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                       "Error in hash"
                                                                                                                                    );
                                                                                                                              }
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              == -2118689813) {
                                                                                                                              int var363 = 1159077717 ^ var324;
                                                                                                                              return;
                                                                                                                           }
                                                                                                                           break label1772;
                                                                                                                        }
                                                                                                                        break label1610;
                                                                                                                     case 489170968:
                                                                                                                        break;
                                                                                                                     case 638440888:
                                                                                                                     default:
                                                                                                                        break label1772;
                                                                                                                  }
                                                                                                               }
                                                                                                            default:
                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var324
                                                                                                                  )) {
                                                                                                                     case 23456426:
                                                                                                                        int var358 = 878525557 ^ var324;
                                                                                                                        return;
                                                                                                                     case 59974832:
                                                                                                                        break;
                                                                                                                     case 1078226997:
                                                                                                                        return;
                                                                                                                     case 1979120174:
                                                                                                                     default:
                                                                                                                        break label1600;
                                                                                                                  }
                                                                                                               }
                                                                                                         }
                                                                                                      }

                                                                                                      while (true) {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                               != 329511243
                                                                                                         ) {
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                            == (1174807627 ^ var324)) {
                                                                                                            int var381 = 1025283315 ^ var324;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  == -1398937031
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  == (1448108963 ^ var324)) {
                                                                                                               var381 = 524447937 ^ var324;
                                                                                                               throw new RuntimeException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 968269523
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                         == (2060379381 ^ var324)) {
                                                                                                         int var465 = 433176441 ^ var324;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                               == -1054417328
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                               == (1866935518 ^ var324)) {
                                                                                                            var465 = 1290552387 ^ var324;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  == 700324112
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                  == (1936457451 ^ var324)) {
                                                                                                               var465 = 2119671701 ^ var324;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     == 1321688978
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                     == (1486877538 ^ var324)) {
                                                                                                                  var465 = 949917953 ^ var324;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                                        == -364848391
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var324
                                                                                                                        )
                                                                                                                        == (1903821476 ^ var324)) {
                                                                                                                     var465 = 1309867610 ^ var324;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           == 2081656419
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var324
                                                                                                                           )
                                                                                                                           == (1492551743 ^ var324)) {
                                                                                                                        var465 = 1296005519 ^ var324;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              == -1051743727
                                                                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var324
                                                                                                                              )
                                                                                                                              == (628674146 ^ var324)) {
                                                                                                                           var465 = 235102431 ^ var324;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 == -726132069
                                                                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var324
                                                                                                                                 )
                                                                                                                                 == (152940859 ^ var324)) {
                                                                                                                              var465 = 471900704 ^ var324;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    == 547478033
                                                                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var324
                                                                                                                                    )
                                                                                                                                    == (1174597436 ^ var324)) {
                                                                                                                                 var465 = 1608983387 ^ var324;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var324
                                                                                                                                       )
                                                                                                                                       == 2103201576
                                                                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var324
                                                                                                                                       )
                                                                                                                                       == (192155023 ^ var324)) {
                                                                                                                                    var465 = 1609732166
                                                                                                                                       ^ var324;
                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var324
                                                                                                                                          )
                                                                                                                                          == -1768878991
                                                                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var324
                                                                                                                                          )
                                                                                                                                          == (
                                                                                                                                             403868743 ^ var324
                                                                                                                                          )) {
                                                                                                                                       var465 = 191692001
                                                                                                                                          ^ var324;
                                                                                                                                       throw new IllegalAccessException();
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 180245834
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                      != (612353995 ^ var324)
                                                                                                );

                                                                                                int var445 = 526971775 ^ var324;
                                                                                                throw new RuntimeException("double");
                                                                                             }

                                                                                             while (true) {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -757204880) {
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                   == (879140523 ^ var324)) {
                                                                                                   int var462 = 1964067497 ^ var324;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -1025441694
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                         == (1674911470 ^ var324)) {
                                                                                                      var462 = 549771421 ^ var324;
                                                                                                      throw new IOException("double");
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          while (true) {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 194580482) {
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                == (196263414 ^ var324)) {
                                                                                                int var458 = 1815464638 ^ var324;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -127496693
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                      == (1665334566 ^ var324)) {
                                                                                                   var458 = 231602093 ^ var324;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -390871511
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                         == (475015931 ^ var324)) {
                                                                                                      var458 = 45201231 ^ var324;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       while (true) {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 1607486235) {
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (807751665 ^ var324)
                                                                                             )
                                                                                           {
                                                                                             int var456 = 1744478987 ^ var324;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -2041711822
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                   == (1237527460 ^ var324)) {
                                                                                                var456 = 1700473712 ^ var324;
                                                                                                throw new IOException("double");
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -1182863920) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1609370551 ^ var324)) {
                                                                                          int var451 = 1265658502 ^ var324;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 219842361
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                == (1784887919 ^ var324)) {
                                                                                             var451 = 83947631 ^ var324;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 182949752
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                   == (772067946 ^ var324)) {
                                                                                                var451 = 2006792708 ^ var324;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 426781840
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324)
                                                                                                      == (811202609 ^ var324)) {
                                                                                                   var451 = 2047288078 ^ var324;
                                                                                                   throw new RuntimeException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 1941621306) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (616548058 ^ var324)) {
                                                                                       int var449 = 23376768 ^ var324;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -754540488
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (263886266 ^ var324)) {
                                                                                          var449 = 1466395917 ^ var324;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 1644422467) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != (1920427536 ^ var324));

                                                                              int var446 = 74887277 ^ var324;
                                                                              throw new IOException("double");
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 1451549491) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1840799159 ^ var324)) {
                                                                                 int var443 = 262766753 ^ var324;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -1347883320
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (873566973 ^ var324)) {
                                                                                    var443 = 103403662 ^ var324;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -1459117759) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (721943208 ^ var324)) {
                                                                              int var440 = 865073145 ^ var324;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 1526430763
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (342282494 ^ var324)) {
                                                                                 var440 = 805660123 ^ var324;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -923028120
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1545792671 ^ var324)) {
                                                                                    var440 = 1538855962 ^ var324;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 195545258) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1263788222 ^ var324)) {
                                                                           int var437 = 407583780 ^ var324;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -1170147246
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1711272077 ^ var324)) {
                                                                              var437 = 1441353123 ^ var324;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 1123172344
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (739063650 ^ var324)) {
                                                                                 var437 = 90135456 ^ var324;
                                                                                 throw new IOException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 180049362) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (18545746 ^ var324)) {
                                                                        int var426 = 1281134206 ^ var324;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -2118351726
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1671489248 ^ var324)) {
                                                                           var426 = 781491748 ^ var324;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 1111241464
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1322898894 ^ var324)) {
                                                                              var426 = 1722604807 ^ var324;
                                                                              throw new IllegalAccessException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 46358313) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != (1905543463 ^ var324));

                                                               int var410 = 755040888 ^ var324;
                                                               throw new IOException("double");
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 683754224) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (2011042888 ^ var324)) {
                                                                  int var416 = 526220072 ^ var324;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -1329502192
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (968858753 ^ var324)) {
                                                                     var416 = 262012994 ^ var324;
                                                                     throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 1030382921) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != (515247301 ^ var324));

                                                         int var425 = 49419213 ^ var324;
                                                         throw new RuntimeException("double");
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 618575723) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (821322936 ^ var324)) {
                                                            int var422 = 1889879158 ^ var324;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -1366870816
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (946943399 ^ var324)) {
                                                               var422 = 548710395 ^ var324;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 276668315
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1773297581 ^ var324)) {
                                                                  var422 = 2108461557 ^ var324;
                                                                  throw new RuntimeException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -746256030) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1707771790 ^ var324)) {
                                                         int var433 = 1580981777 ^ var324;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 2059729944
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (539754692 ^ var324)) {
                                                            var433 = 664687198 ^ var324;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 1444689224
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1580139964 ^ var324)) {
                                                               var433 = 587398359 ^ var324;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 200164072
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (626523217 ^ var324)) {
                                                                  var433 = 1410595985 ^ var324;
                                                                  throw new IllegalAccessException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -1945530112) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != (1550301598 ^ var324));

                                                int var413 = 239840676 ^ var324;
                                                throw new IOException("double");
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 510487040) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (345674177 ^ var324)) {
                                                   int var403 = 880348439 ^ var324;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -807565384
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (813024333 ^ var324)) {
                                                      var403 = 310344925 ^ var324;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 1060455624
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (204498489 ^ var324)) {
                                                         var403 = 829657910 ^ var324;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -1440229303) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1741597156 ^ var324)) {
                                                int var396 = 1686606735 ^ var324;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -2115374374
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1126754389 ^ var324)) {
                                                   var396 = 350850698 ^ var324;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -542062127) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1672444349 ^ var324)) {
                                             int var394 = 1455649451 ^ var324;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -255192317
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1274994308 ^ var324)) {
                                                var394 = 1954421272 ^ var324;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 1557393291) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != (583716042 ^ var324));

                                    int var392 = 311023791 ^ var324;
                                    throw new RuntimeException("double");
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -1404928040) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != (2098894982 ^ var324));

                                 int var377 = 1365097855 ^ var324;
                                 throw new IllegalAccessException("double");
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 2080588651) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (354600262 ^ var324)) {
                                    int var389 = 1498202711 ^ var324;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 380500720
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1560445302 ^ var324)) {
                                       var389 = 1345830782 ^ var324;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 963246745
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (329294812 ^ var324)) {
                                          var389 = 902654283 ^ var324;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -61331974) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1865807439 ^ var324)) {
                                 int var387 = 1507764895 ^ var324;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -2075841416
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (219548264 ^ var324)) {
                                    var387 = 2041070012 ^ var324;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -111375005) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1805822508 ^ var324)) {
                              int var372 = 393267929 ^ var324;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -778547469 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1131362727 ^ var324)
                                 )
                               {
                                 var372 = 1061282567 ^ var324;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -1245948536
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (274369125 ^ var324)) {
                                    var372 = 1260412022 ^ var324;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 440108280
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1044183783 ^ var324)) {
                                       var372 = 759483988 ^ var324;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 317802347) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != (1801476845 ^ var324));

                     int var398 = 1268095284 ^ var324;
                     throw new RuntimeException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 321053290) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (330945327 ^ var324)) {
                        int var369 = 1403006438 ^ var324;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 1603779056 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1783404491 ^ var324)) {
                           var369 = 328945968 ^ var324;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -948635816) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != (1207287252 ^ var324));

               int var447 = 933816579 ^ var324;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -2118689813) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (2127565180 ^ var324)) {
                  int var378 = 1704448381 ^ var324;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -883890325 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1217403070 ^ var324)) {
                     var378 = 1986414413 ^ var324;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != 2116806802) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (575745033 ^ var324)) {
               int var384 = 678843563 ^ var324;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == -378813038 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (1862400594 ^ var324)) {
                  var384 = 1248212712 ^ var324;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) != -863437991) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (590196880 ^ var324)) {
            int var359 = 1368734828 ^ var324;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 20416882 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (600072389 ^ var324)) {
               var359 = 974717003 ^ var324;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == 95520555 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var324) == (782240017 ^ var324)) {
                  var359 = 1797426539 ^ var324;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   static {
      f1441[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f1441[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f1441[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f1441[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f1441[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f1441[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f1441[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f1441[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f1441[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f1441[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f1441[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f1441[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f1441[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f1441[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f1441[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(-6105179660288751016L).nextInt();
      f1438 = -1101484342 ^ var3;
   }

   public static String vgwgcxuulx(byte[] var0, int var1) {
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
      String var29 = f1440;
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

   private static byte[] m1213() {
      return new byte[]{0, 0, 0, 8, 0, 0, 0, 0};
   }

   private static byte[] m1214() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 8};
   }

   private static byte[] m1215() {
      return new byte[]{0, 0, 0, 8, 0, 0, 0, 12};
   }

   private static byte[] m1216() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 20};
   }

   private static byte[] m1217() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 25};
   }

   private static byte[] m1218() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 30};
   }

   private static byte[] m1219() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 36};
   }

   private static byte[] m1220() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 40};
   }

   private static byte[] m1221() {
      return new byte[]{0, 0, 0, 8, 0, 0, 0, 46};
   }

   private static byte[] m1222() {
      return new byte[]{0, 0, 0, 3, 0, 0, 0, 54};
   }

   private static byte[] m1223() {
      return new byte[]{
         49,
         96,
         48,
         83,
         57,
         67,
         53,
         84,
         55,
         81,
         49,
         83,
         48,
         93,
         57,
         80,
         54,
         113,
         53,
         83,
         57,
         94,
         57,
         66,
         49,
         103,
         50,
         86,
         54,
         66,
         51,
         84,
         52,
         88,
         49,
         84,
         50,
         88,
         54,
         81,
         50,
         102,
         52,
         93,
         57,
         64,
         53,
         69,
         56,
         65,
         53,
         99,
         48,
         84,
         51,
         71,
         51,
         64,
         53,
         70,
         49,
         104,
         55,
         81,
         56,
         82,
         57,
         92,
         56,
         93,
         49,
         76,
         49,
         125,
         48,
         85,
         52,
         88,
         54,
         65,
         53,
         100,
         50,
         87,
         54,
         86,
         55,
         91,
         49,
         80,
         52,
         70,
         49,
         111,
         53,
         83,
         55,
         69,
         50,
         82,
         48,
         88,
         49,
         92,
         53,
         93,
         55,
         86,
         53,
         119,
         51,
         83,
         48,
         79
      };
   }

   private static int m1224(int var0, int var1) {
      return var1 ^ var0;
   }
}
