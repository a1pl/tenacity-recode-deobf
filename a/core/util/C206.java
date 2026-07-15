package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C206 extends Logger {
   private final org.apache.logging.log4j.Logger f1200;
   private static int f1201;
   private transient int f1202;
   private static byte[] f1203 = m1033();
   private static String[] f1204 = new String[15];

   public C206(org.apache.logging.log4j.Logger var1) {
      super("logger", null);
      int var9 = 416924086;
      this.f1202 = 1825124271 ^ f1201;
      var9 = m1034(var9, 566960550);
      var9 = 198139017 ^ var9;
      this.f1200 = var1;
      int var10000 = 317275487 ^ var9;
   }

   @Override
   public void log(LogRecord var1) {
      int var9 = 540547013;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 29408809) {
         var9 = 1584742155;
         Level var5 = var1.getLevel();
         String var6 = var1.getMessage();
         this.log(var5, var6);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -206964646) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -206964646) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 552444936
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 525044496
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1352609534
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 29408809) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 256320714);

         throw new IOException("double");
      }
   }

   @Override
   public void log(Level var1, String var2) {
      int var28 = 353497002;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1466991280) {
         label332: {
            label303: {
               label302: {
                  label322: {
                     var28 = 1902778077;
                     Level var4 = Level.FINE;
                     if (var1 == var4) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1957644565) {
                           break label332;
                        }

                        var28 = 1205518127;
                        org.apache.logging.log4j.Logger var17 = this.f1200;
                        var17.debug(var2);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1054210426) {
                           var28 = 238684845;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 194017941) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var30) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                                 case 561760522:
                                    var28 = 1946050712;
                                    break;
                                 case 1909478760:
                                    var28 = m1034(var28, 936450489);
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -816277343) {
                              int var56 = 1774960492 ^ var28;
                              return;
                           }
                           break label322;
                        }
                     } else {
                        label321: {
                           label298:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                                 case 197000486:
                                    var28 = 538614037;
                                 case 503693500:
                                    Level var18 = Level.WARNING;
                                    if (var1 == var18) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 13945001) {
                                          var28 ^= 957268905;
                                          org.apache.logging.log4j.Logger var7 = this.f1200;
                                          var7.warn(var2);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -928852512) {
                                             var28 = m1034(var28, 1889584616);

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 214801670) {
                                                   throw null;
                                                }

                                                throw new IllegalAccessException();
                                             } catch (IllegalAccessException var29) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                                                   case -2028099463:
                                                      var28 = m1034(var28, 1660385163);
                                                      break;
                                                   case 1302657699:
                                                      var28 = 1000365520 ^ var28;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1868164062) {
                                                m1034(var28, 36990716);
                                                return;
                                             }
                                             break label332;
                                          }
                                       }
                                       break label303;
                                    }

                                    label291:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                                          case 142997701:
                                             break label291;
                                          case 238266498:
                                             var28 ^= 1314514215;
                                             break label291;
                                          case 511280574:
                                             break;
                                          case 588556151:
                                          default:
                                             break label321;
                                       }
                                    }

                                    Level var20 = Level.SEVERE;
                                    if (var1 == var20) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1914429843) {
                                          break label302;
                                       }

                                       var28 ^= 1480156812;
                                       org.apache.logging.log4j.Logger var15 = this.f1200;
                                       var15.error(var2);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1278159375) {
                                          break label321;
                                       }

                                       var28 = m1034(var28, 80367121);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 37066403) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var31) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                                             case -1786600071:
                                                var28 = m1034(var28, 955557112);
                                                break;
                                             case -674482357:
                                                var28 = 1891464894 ^ var28;
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1378321080) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                                                case 65379308:
                                                   int var10000 = 1516526639 ^ var28;
                                                   return;
                                                case 429697144:
                                                default:
                                                   break label302;
                                                case 469050735:
                                                   return;
                                                case 540305641:
                                             }
                                          }
                                       }
                                    } else {
                                       label283:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                                             case 94547683:
                                                var28 ^= 1301513999;
                                                break label283;
                                             case 129534697:
                                                break;
                                             case 208076661:
                                             default:
                                                break label322;
                                             case 1730348176:
                                                break label283;
                                          }
                                       }

                                       Level var21 = Level.INFO;
                                       if (var1 != var21) {
                                          var28 ^= 1475380873;
                                          org.apache.logging.log4j.Logger var11 = this.f1200;
                                          var11.trace(var2);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1593578077) {
                                             int var45 = 604033484 ^ var28;
                                             return;
                                          }
                                          break label321;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 512219625) {
                                          break label321;
                                       }

                                       var28 ^= 1065526954;
                                       org.apache.logging.log4j.Logger var13 = this.f1200;
                                       var13.info(var2);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -493687624) {
                                          break label302;
                                       }

                                       var28 = m1034(var28, 1363014421);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 101199732) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var32) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                                             case -1435638045:
                                                var28 = 473236876 ^ var28;
                                                break;
                                             case 1803383826:
                                                var28 = 605493202 ^ var28;
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1271253635) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                                                case 207195763:
                                                   int var42 = 962073896 ^ var28;
                                                   return;
                                                case 978920601:
                                                default:
                                                   break label303;
                                                case 997190070:
                                                   return;
                                                case 1987450396:
                                             }
                                          }
                                       }
                                    }
                                    break label298;
                                 case 1786296591:
                                    break;
                                 case 1867886287:
                                 default:
                                    break label298;
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -2028099463) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (457376262 ^ var28)) {
                                 int var38 = 30795397 ^ var28;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -2130353214 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (292923718 ^ var28)
                                    )
                                  {
                                    var38 = 1155971520 ^ var28;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1378321080
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (475508434 ^ var28)) {
                                       var38 = 1762254590 ^ var28;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1271253635
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1053036522 ^ var28)) {
                                          var38 = 1678300831 ^ var28;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1909478760) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1700780898 ^ var28)) {
                           int var49 = 984774574 ^ var28;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1278159375 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1658700271 ^ var28)) {
                              var49 = 1737143838 ^ var28;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1054210426 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (612479271 ^ var28)) {
                                 var49 = 724693031 ^ var28;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 512219625 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1021890818 ^ var28)) {
                                    var49 = 554697563 ^ var28;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1593578077
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2112403106 ^ var28)) {
                                       var49 = 255536463 ^ var28;
                                       throw new RuntimeException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -816277343) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (673079316 ^ var28)) {
                        int var54 = 39658276 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1803383826 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (861463199 ^ var28)) {
                           var54 = 1751585169 ^ var28;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -493687624) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (948584762 ^ var28)) {
                     int var43 = 2026237443 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1914429843 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1589610562 ^ var28)) {
                        var43 = 496281587 ^ var28;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1302657699) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (545833788 ^ var28)) {
                  int var46 = 304088971 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -928852512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1922109426 ^ var28)) {
                     var46 = 410370507 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 13945001 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2052213052 ^ var28)) {
                        var46 = 402139249 ^ var28;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1868164062) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (744216443 ^ var28)) {
               int var57 = 933903393 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1957644565 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1426816441 ^ var28)) {
                  var57 = 1386645302 ^ var28;
                  throw new IOException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -674482357) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 966127649
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 561760522
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1562475263
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1466991280
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1092019590
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1435638045
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 497117823
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1786600071
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 259560897
         );

         throw new RuntimeException("double");
      }
   }

   @Override
   public void log(Level var1, String var2, Object var3) {
      int var39;
      label309: {
         label343: {
            label321: {
               var39 = 485417005;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -411631256) {
                  var39 = 742473268;
                  Level var5 = Level.FINE;
                  if (var1 == var5) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1644818849) {
                        var39 = 647733758;
                        org.apache.logging.log4j.Logger var8 = this.f1200;
                        var8.debug(var2, var3);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 886902769) {
                           break label309;
                        }

                        label265:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                              case 181251911:
                                 var39 = 2106945943;
                                 break label265;
                              case 530567066:
                                 break;
                              case 641718207:
                              default:
                                 break label343;
                              case 1704354652:
                                 break label265;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 55701889) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var35) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                              case -324301637:
                                 var39 = m1034(var39, 2128381580);
                                 break;
                              case 1609889819:
                                 var39 = m1034(var39, 1756850200);
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 441432280) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 2055893331) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (883184780 ^ var39)) {
                                    int var59 = 128871259 ^ var39;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1609889819
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (89955280 ^ var39)) {
                                       var59 = 1298050295 ^ var39;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 441432280
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (215292433 ^ var39)) {
                                          var59 = 529846943 ^ var39;
                                          throw new IOException();
                                       }
                                    }
                                 }
                              }
                           }

                           m1034(var39, 1813559601);
                           return;
                        }
                     }
                  } else {
                     label303:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                           case 96355525:
                              var39 = 155827270;
                              break label303;
                           case 850617299:
                              break;
                           case 999790787:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 393639840) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 968939097);

                              throw new IllegalAccessException("double");
                           case 1348084671:
                              break label303;
                        }
                     }

                     Level var21 = Level.WARNING;
                     if (var1 == var21) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1246618160) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1246618160) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1384603298 ^ var39));

                           int var53 = 662947695 ^ var39;
                           throw new IllegalAccessException("double");
                        }

                        var39 = 1875684360 ^ var39;
                        org.apache.logging.log4j.Logger var11 = this.f1200;
                        var11.warn(var2, var3);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 875070067) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 875070067) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1106643917 ^ var39));

                           int var52 = 1419559260 ^ var39;
                           throw new RuntimeException("double");
                        }

                        var39 = m1034(var39, 1526487998);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 86720344) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var38) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                              case -473276543:
                                 var39 = m1034(var39, 788681117);
                                 break;
                              case -19161823:
                                 var39 = 748710345 ^ var39;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1680288920) {
                           m1034(var39, 2083148871);
                           return;
                        }
                        break label343;
                     }

                     var39 = m1034(var39, 1028563238);
                     Level var23 = Level.SEVERE;
                     if (var1 != var23) {
                        var39 = 890604632 ^ var39;
                        Level var24 = Level.INFO;
                        if (var1 != var24) {
                           var39 = 1625513175 ^ var39;
                           org.apache.logging.log4j.Logger var17 = this.f1200;
                           var17.trace(var2, var3);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 260992891) {
                              int var51 = 245400517 ^ var39;
                              return;
                           }
                           break label321;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 143952320) {
                           var39 = 1666901709 ^ var39;
                           org.apache.logging.log4j.Logger var15 = this.f1200;
                           var15.info(var2, var3);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 306429867) {
                              break label321;
                           }

                           label277:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                 case 241961506:
                                    var39 ^= 291873440;
                                 case 780853364:
                                    break label277;
                                 case 827806250:
                                    break;
                                 case 1884610337:
                                 default:
                                    break label321;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 254328441) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var37) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                                 case -1720800597:
                                    var39 = m1034(var39, 533508454);
                                    break;
                                 case 393639840:
                                    var39 = 1846520519 ^ var39;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1728782747) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1728782747) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1564911395 ^ var39));

                                 int var47 = 476381496 ^ var39;
                                 throw new IOException("double");
                              }
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                 case 49602243:
                                    int var46 = 61876761 ^ var39;
                                    return;
                                 case 1031458538:
                                    return;
                                 case 1423129857:
                                    break;
                                 case 1648400348:
                                 default:
                                    break label309;
                              }
                           }
                        }
                     } else {
                        label320: {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1606882559) {
                              break label343;
                           }

                           var39 = 305460212 ^ var39;
                           org.apache.logging.log4j.Logger var19 = this.f1200;
                           var19.error(var2, var3);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 832533665) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 832533665) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (414328342 ^ var39));

                              int var45 = 245157294 ^ var39;
                              throw new RuntimeException("double");
                           }

                           label295:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                 case 28148058:
                                    break label295;
                                 case 35391845:
                                 default:
                                    break label320;
                                 case 168081421:
                                    var39 ^= 861917828;
                                    break label295;
                                 case 1875270976:
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 159490355) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var36) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                                 case -1419648896:
                                    var39 = 939927089 ^ var39;
                                    break;
                                 case -662289157:
                                    var39 = 1450889918 ^ var39;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1800458505) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1800458505) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (357867162 ^ var39));

                                 int var10000 = 1845928774 ^ var39;
                                 throw new RuntimeException("double");
                              }

                              m1034(var39, 1111184395);
                              return;
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -411631256) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1375370953 ^ var39)) {
                     int var54 = 2100914709 ^ var39;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 143952320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (2075702832 ^ var39)) {
                        var54 = 519387834 ^ var39;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1644818849 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1750277265 ^ var39)) {
                           var54 = 1162880804 ^ var39;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 306429867) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1742223903 ^ var39)) {
                  int var48 = 1260929826 ^ var39;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 260992891 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (514822164 ^ var39)) {
                     var48 = 1335531789 ^ var39;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -473276543 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (452165203 ^ var39)) {
                        var48 = 1464274226 ^ var39;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1606882559) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1031538097 ^ var39)) {
               int var57 = 883195489 ^ var39;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1680288920 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1784278535 ^ var39)) {
                  var57 = 533317576 ^ var39;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 886902769) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1134667329 ^ var39));

      int var62 = 796240191 ^ var39;
      throw new IllegalAccessException("double");
   }

   @Override
   public void log(Level var1, String var2, Object[] var3) {
      int var11 = 1553392607;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -457761030) {
         var11 = 1223802858;
         String var8 = MessageFormat.format(var2, var3);
         this.log(var1, var8);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1200488274) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1200488274) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 552152512);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -960426238) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 739726314
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -457761030
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1339305302
         );

         throw new IllegalAccessException();
      }
   }

   @Override
   public void log(Level var1, String var2, Throwable var3) {
      int var39;
      label341: {
         label342: {
            label321: {
               var39 = 1300913185;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1817370890) {
                  var39 = 445935851;
                  Level var5 = Level.FINE;
                  if (var1 == var5) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -727480488) {
                        var39 = 101508601;
                        org.apache.logging.log4j.Logger var19 = this.f1200;
                        var19.debug(var2, var3);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 812068808) {
                           var39 = 1730427096;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 131483910) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var36) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                                 case -306208637:
                                    var39 = 723081380;
                                    break;
                                 case 958514883:
                                    var39 = m1034(var39, 1454288052);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1940610207) {
                              int var71 = 1779220909 ^ var39;
                              return;
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1940610207) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (2076453155 ^ var39)) {
                              int var69 = 1340846535 ^ var39;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 812068808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (2115447791 ^ var39)) {
                                 var69 = 992496001 ^ var39;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                     break label341;
                  }

                  label306:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                        case 58687571:
                           var39 = 528973159;
                        case 1592381480:
                           Level var20 = Level.WARNING;
                           if (var1 == var20) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -63182024) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -613494357) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (935103049 ^ var39)) {
                                       int var63 = 1188292810 ^ var39;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -63182024
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1543895694 ^ var39)) {
                                          var63 = 1669391633 ^ var39;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1691933512
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1747548768 ^ var39)) {
                                             var63 = 1339393648 ^ var39;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 958514883
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (259016498 ^ var39)) {
                                                var63 = 499907405 ^ var39;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              var39 = 1454113809 ^ var39;
                              org.apache.logging.log4j.Logger var9 = this.f1200;
                              var9.warn(var2, var3);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1230752690) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1230752690) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (2068598257 ^ var39));

                                 int var62 = 1124405553 ^ var39;
                                 throw new IllegalAccessException("double");
                              }

                              var39 = m1034(var39, 1616883220);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 5392441) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var38) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                                    case 1269218065:
                                       var39 = 1693947822 ^ var39;
                                       break;
                                    case 1691933512:
                                       var39 = 1092115365 ^ var39;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1813644898) {
                                 m1034(var39, 369431821);
                                 return;
                              }
                              break label321;
                           }

                           var39 = 1828584780 ^ var39;
                           Level var22 = Level.SEVERE;
                           if (var1 == var22) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1680604837) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1680604837) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (2049096026 ^ var39));

                                 int var60 = 1377659978 ^ var39;
                                 throw new IllegalAccessException("double");
                              }

                              var39 = 1510613049 ^ var39;
                              org.apache.logging.log4j.Logger var17 = this.f1200;
                              var17.error(var2, var3);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1267007633) {
                                 break label341;
                              }

                              var39 = 1119262965 ^ var39;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 13657593) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var37) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                                    case -613494357:
                                       var39 = m1034(var39, 1119034421);
                                       break;
                                    case 1580320571:
                                       var39 = m1034(var39, 1377369831);
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -822726655) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                       case 2074238:
                                          int var59 = 1649972161 ^ var39;
                                          return;
                                       case 437529318:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1269218065) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (2054359647 ^ var39));

                                          int var58 = 1367346592 ^ var39;
                                          throw new IllegalAccessException("double");
                                       case 1155646569:
                                          break;
                                       case 1239610307:
                                          return;
                                    }
                                 }
                              }
                              break label342;
                           }

                           label293:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                 case 264055593:
                                    var39 ^= 981672256;
                                 case 471404729:
                                    break label293;
                                 case 1485873258:
                                 default:
                                    break label342;
                                 case 1536817785:
                              }
                           }

                           Level var23 = Level.INFO;
                           if (var1 == var23) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1338837850) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1338837850) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (425491338 ^ var39));

                                 int var56 = 598413203 ^ var39;
                                 throw new RuntimeException("double");
                              }

                              var39 = 1146812356 ^ var39;
                              org.apache.logging.log4j.Logger var13 = this.f1200;
                              var13.info(var2, var3);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1830466936) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1830466936) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1293001326 ^ var39));

                                 int var55 = 961307624 ^ var39;
                                 throw new IOException("double");
                              }

                              var39 = 1330950557 ^ var39;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 29363463) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var35) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                                    case 398408082:
                                       var39 = m1034(var39, 1236396124);
                                       break;
                                    case 2016273024:
                                       var39 = m1034(var39, 71545662);
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1513126768) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1580320571) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (793674472 ^ var39)) {
                                          int var53 = 1178015084 ^ var39;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1513126768
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (316521488 ^ var39)) {
                                             var53 = 1204210987 ^ var39;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 m1034(var39, 1354783407);
                                 return;
                              }
                           }

                           var39 = 2144234480 ^ var39;
                           org.apache.logging.log4j.Logger var15 = this.f1200;
                           var15.trace(var2, var3);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1312926503) {
                              int var52 = 1840357210 ^ var39;
                              return;
                           }
                           break label306;
                        case 1509685517:
                           break;
                        case 1723755715:
                        default:
                           break label321;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1312926503) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (2085621836 ^ var39)) {
                     int var10000 = 1101072030 ^ var39;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -306208637 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (279354306 ^ var39)) {
                        var10000 = 310762686 ^ var39;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 398408082 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1766774861 ^ var39)) {
                           var10000 = 872305218 ^ var39;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1817370890 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (465003353 ^ var39)) {
                              var10000 = 1407730625 ^ var39;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1813644898) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1251406881 ^ var39));

            int var61 = 1639985316 ^ var39;
            throw new IOException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -822726655) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1271222804 ^ var39));

         int var57 = 1364315305 ^ var39;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1267007633) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (229969548 ^ var39)) {
            int var67 = 142991751 ^ var39;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -727480488 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1423971703 ^ var39)) {
               var67 = 189129823 ^ var39;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f1204[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f1204[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f1204[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f1204[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f1204[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f1204[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f1204[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f1204[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f1204[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f1204[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f1204[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f1204[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f1204[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f1204[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f1204[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(-7051862560382419887L).nextInt();
      f1201 = -1361739865 ^ var3;
   }

   public static String fzslelwsmc(byte[] var0, int var1) {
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
         byte[] var28 = f1203;
         int var35 = f1203.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m1033() {
      return new byte[]{
         109,
         85,
         28,
         107,
         40,
         17,
         44,
         68,
         123,
         44,
         81,
         119,
         111,
         94,
         112,
         105,
         37,
         73,
         23,
         30,
         46,
         107,
         81,
         124,
         63,
         95,
         91,
         20,
         21,
         64,
         88,
         20,
         23,
         23,
         1,
         7,
         78,
         73,
         118,
         57,
         17
      };
   }

   private static int m1034(int var0, int var1) {
      return var1 ^ var0;
   }
}
