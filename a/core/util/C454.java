package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C454 {
   private static int f2856;
   private transient int f2857;
   private static String f2858 = ByteBuffer.wrap(m2979()).asCharBuffer().toString();
   private static String[] f2859 = new String[15];

   public C454() {
      int var4 = 1676306854;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 26627931:
            case 391071560:
               var4 = 179754665;
               this.f2857 = 2044892374 ^ f2856;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
                     case 79836497:
                     case 407753223:
                        return;
                     case 1241161199:
                     default:
                        throw new IOException();
                     case 1947216257:
                  }
               }
            case 1383576437:
               break;
            case 1739878503:
            default:
               throw new IOException();
         }
      }
   }

   public static void processDisconnect(C3 var0, IChatComponent var1) {
      int var79;
      label683: {
         label684: {
            label612: {
               label674: {
                  label610: {
                     label675: {
                        label685: {
                           label605: {
                              label632: {
                                 var79 = 1813428434;
                                 label590:
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1622525587) {
                                    var79 = 1898448297;
                                    List var6 = var1.getSiblings();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1992282805) {
                                       break label632;
                                    }

                                    var79 = 357340533;
                                    int var13 = var6.size();
                                    byte var3 = 1;
                                    if (var13 <= var3) {
                                       m2980(var79, 755193578);
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1436243032) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1436243032) {
                                          }
                                       } while (
                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 812891228
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1302095777
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1295702889
                                       );

                                       throw new RuntimeException("double");
                                    }

                                    var79 = 1935578470;
                                    byte var51 = 0;
                                    if (!(var6.get(var51) instanceof ChatComponentText)) {
                                       m2980(var79, 1259427577);
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1695241421) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1695241421) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 278457983);

                                       throw new IOException("double");
                                    }

                                    var79 = 925085303;
                                    byte var52 = 0;
                                    String var7 = ((IChatComponent)var6.get(var52)).getUnformattedText().trim();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1189252167) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1189252167) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 470861022);

                                       throw new RuntimeException("double");
                                    }

                                    var79 = 400869366;
                                    String var8 = var1.toString().toLowerCase();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1088012368) {
                                       break label605;
                                    }

                                    var79 = 1677487057;
                                    C115.Reason var9 = null;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 534994571) {
                                       break label685;
                                    }

                                    var79 = 1252657855;
                                    String var10 = null;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1431328250) {
                                       break label605;
                                    }

                                    var79 = 909640788;
                                    String var53 = fxpsfdnzwt(m2972(), var79);
                                    if (var7.equals(var53)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1312808287) {
                                          break label683;
                                       }

                                       var79 = 1864660601;
                                       String var60 = fxpsfdnzwt(m2977(), var79);
                                       if (var8.contains(var60)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 2032382923) {
                                             break label612;
                                          }

                                          var79 = 477063507;
                                          var9 = C115.Reason.SECURITY_ALERT;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -478459240) {
                                             break label590;
                                          }

                                          label559:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                case 66339653:
                                                   break;
                                                case 68483099:
                                                default:
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1031922439) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 2053251949);

                                                   throw new IOException("double");
                                                case 118997119:
                                                   var79 = 106303486;
                                                case 2064245513:
                                                   break label559;
                                             }
                                          }

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 99657896) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var78) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                case -1487602286:
                                                   var79 = 817521291 ^ var79;
                                                   break;
                                                case 850427888:
                                                   var79 = m2980(var79, 1644622535);
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 579332555) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -638919501) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1322547353 ^ var79)) {
                                                      int var93 = 2144101808 ^ var79;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 579332555
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1234126528 ^ var79)) {
                                                         var93 = 981019641 ^ var79;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          label552:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                case 39620302:
                                                   var79 ^= 1198020682;
                                                case 343649014:
                                                   break label552;
                                                case 1041404141:
                                                   break;
                                                case 1648101564:
                                                default:
                                                   break label683;
                                             }
                                          }
                                       } else {
                                          label576:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                case 123128494:
                                                   var79 = 263882658;
                                                case 197982812:
                                                   break label576;
                                                case 1047436004:
                                                   break;
                                                case 1321057500:
                                                default:
                                                   break label632;
                                             }
                                          }

                                          String var61 = fxpsfdnzwt(m2975(), var79);
                                          if (var8.contains(var61) != (263882658 ^ var79)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 2111061264) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 2111061264) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1388492674 ^ var79));

                                                int var108 = 1015703520 ^ var79;
                                                throw new IOException("double");
                                             }

                                             var79 = 351277598 ^ var79;
                                             var9 = C115.Reason.CHEATING;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -631984672) {
                                                break label684;
                                             }

                                             label543:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                   case 81828182:
                                                      var79 ^= 2129720756;
                                                      break label543;
                                                   case 1079695400:
                                                   default:
                                                      break label685;
                                                   case 1700740930:
                                                      break;
                                                   case 2047148820:
                                                      break label543;
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 85557173) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var75) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                   case -1841568:
                                                      var79 = 2069569643 ^ var79;
                                                      break;
                                                   case 768802883:
                                                      var79 = 18693295 ^ var79;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 624616763) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 101080995) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1576645910 ^ var79)) {
                                                      int var101 = 1586302138 ^ var79;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 624616763
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1708297634 ^ var79)) {
                                                         var101 = 1118072428 ^ var79;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             var79 = m2980(var79, 1201666516);
                                          } else {
                                             var79 = m2980(var79, 1638396044);
                                             var9 = C115.Reason.MISC;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1894496627) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1894496627) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1774174254 ^ var79));

                                                int var121 = 917835631 ^ var79;
                                                throw new IOException("double");
                                             }

                                             var79 = 249412826 ^ var79;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 192277480) {
                                                   throw null;
                                                }

                                                throw new RuntimeException();
                                             } catch (RuntimeException var74) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                   case -638919501:
                                                      var79 = m2980(var79, 594784912);
                                                      break;
                                                   case 101080995:
                                                      var79 = 948839154 ^ var79;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1032370126) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1032370126) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1497158543 ^ var79));

                                                int var120 = 79081636 ^ var79;
                                                throw new IllegalAccessException("double");
                                             }

                                             var79 = m2980(var79, 2071350389);
                                          }
                                       }
                                    } else {
                                       label599:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                             case 78648511:
                                                break;
                                             case 151830106:
                                                var79 = 1585669734;
                                             case 1875451079:
                                                break label599;
                                             case 2048646679:
                                             default:
                                                break label675;
                                          }
                                       }

                                       String var54 = fxpsfdnzwt(m2971(), var79);
                                       if (var7.equals(var54) != (1585669734 ^ var79)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -199544014) {
                                             break label612;
                                          }

                                          var79 ^= 458806434;
                                          byte var55 = (byte)(1172026053 ^ var79);
                                          var10 = ((IChatComponent)var6.get(var55)).getUnformattedText();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 786273826) {
                                             break label674;
                                          }

                                          var79 = 1972008563 ^ var79;
                                          String var56 = fxpsfdnzwt(m2970(), var79);
                                          if (var8.contains(var56) != (810665143 ^ var79)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -2104613447) {
                                                break label684;
                                             }

                                             var79 ^= 319768693;
                                             var9 = C115.Reason.SECURITY_ALERT_PROCCESSED;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 452224529) {
                                                break label684;
                                             }

                                             label535:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                                   case 75961321:
                                                      var79 ^= 432239041;
                                                      break label535;
                                                   case 167879345:
                                                      break;
                                                   case 1425085386:
                                                      break label535;
                                                   case 1488107695:
                                                   default:
                                                      break label605;
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 26353832) {
                                                   throw null;
                                                }

                                                throw new IllegalAccessException();
                                             } catch (IllegalAccessException var76) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                   case -722474983:
                                                      var79 ^= 422763697;
                                                      break;
                                                   case 1302095777:
                                                      var79 ^= 169651526;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 494472593) {
                                                break label684;
                                             }

                                             var79 = 9929921 ^ var79;
                                          } else {
                                             var79 = 930370794 ^ var79;
                                             String var59 = fxpsfdnzwt(m2976(), var79);
                                             if (var8.contains(var59) != (119902301 ^ var79)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 959218408) {
                                                   break label610;
                                                }

                                                var79 = 2017336395 ^ var79;
                                                var9 = C115.Reason.CHEATING;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -119775053) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -119775053) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (898975017 ^ var79));

                                                   int var10000 = 1540207550 ^ var79;
                                                   throw new IOException("double");
                                                }

                                                var79 = 1920336473 ^ var79;

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 168054484) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var77) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                                      case 69415747:
                                                         var79 = 1685894067 ^ var79;
                                                         break;
                                                      case 1802269304:
                                                         var79 = 160783252 ^ var79;
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 667332312) {
                                                   break label675;
                                                }

                                                var79 ^= 666923176;
                                             } else {
                                                var79 = m2980(var79, 1449404273);
                                                var9 = C115.Reason.MISC;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1978812062) {
                                                   break label590;
                                                }

                                                var79 = 1920537183 ^ var79;
                                             }
                                          }
                                       } else {
                                          var79 = m2980(var79, 2109457173);
                                       }
                                    }

                                    C115 var57 = new C115(var9, var10);
                                    var0.hypixelBan = var57;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 432352153) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1841568) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (827856546 ^ var79)) {
                                             int var118 = 25519060 ^ var79;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 432352153
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1323288494 ^ var79)) {
                                                var118 = 135350548 ^ var79;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    var79 ^= 1777087576;
                                    C134 var39 = C134.INFO;
                                    String var58 = fxpsfdnzwt(m2973(), var79);
                                    StringBuilder var62 = new StringBuilder();
                                    String var66 = fxpsfdnzwt(m2974(), var79);
                                    StringBuilder var63 = var62.append(var66);
                                    String var69;
                                    if (var10 == null) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1453623642) {
                                          break label675;
                                       }

                                       var79 = 900843913 ^ var79;
                                       var69 = fxpsfdnzwt(m2978(), var79);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -81083117) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -81083117) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (287662170 ^ var79));

                                          int var109 = 2116522764 ^ var79;
                                          throw new IOException("double");
                                       }

                                       var79 = 676897489 ^ var79;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79) != 151536131) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var73) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var79)) {
                                             case -1175465062:
                                                var79 = 219677138 ^ var79;
                                                break;
                                             case -9513854:
                                                var79 = 97001777 ^ var79;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -785392374) {
                                          break label605;
                                       }

                                       var79 = m2980(var79, 242652350);
                                    } else {
                                       label525:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
                                             case 16487319:
                                                var79 ^= 198479562;
                                                break label525;
                                             case 1028498632:
                                                break;
                                             case 1892479238:
                                                break label525;
                                             case 2045257860:
                                             default:
                                                break label610;
                                          }
                                       }

                                       var69 = var10;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 134283018) {
                                          break label674;
                                       }

                                       var79 = 357789950 ^ var79;
                                    }

                                    String var65 = var63.append(var69).toString();
                                    C432.post(var39, var58, var65, 5.0F);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1566869254) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1566869254) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1702884802 ^ var79));

                                       int var115 = 434960781 ^ var79;
                                       throw new RuntimeException("double");
                                    }

                                    int var114 = 1813818496 ^ var79;
                                    return;
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1978812062) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (445546526 ^ var79)) {
                                       int var95 = 1729667979 ^ var79;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1622525587
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (972478608 ^ var79)) {
                                          var95 = 1281377600 ^ var79;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -478459240
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1290143379 ^ var79)) {
                                             var95 = 1742319001 ^ var79;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1992282805) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1111192556 ^ var79)) {
                                    int var127 = 1639070334 ^ var79;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -722474983
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (631096121 ^ var79)) {
                                       var127 = 518528977 ^ var79;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -785392374) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (2027031575 ^ var79)) {
                                 int var124 = 2112555330 ^ var79;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 1431328250 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (37234392 ^ var79)) {
                                    var124 = 1040123861 ^ var79;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -1088012368
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (626857024 ^ var79)) {
                                       var124 = 362326128 ^ var79;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 534994571) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1847381064 ^ var79));

                        int var123 = 214499912 ^ var79;
                        throw new RuntimeException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 1453623642) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1030249594 ^ var79)) {
                           int var110 = 1642854647 ^ var79;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 667332312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (871752746 ^ var79)) {
                              var110 = 1110643842 ^ var79;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 768802883 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1222113414 ^ var79)) {
                                 var110 = 221683841 ^ var79;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 959218408) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (413202846 ^ var79));

                  int var113 = 887763347 ^ var79;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 134283018) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (2076649383 ^ var79)) {
                     int var116 = 1912916231 ^ var79;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 786273826 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (5546788 ^ var79)) {
                        var116 = 1911589368 ^ var79;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != 2032382923) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (820841076 ^ var79)) {
                  int var98 = 1215769238 ^ var79;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 69415747 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1324109632 ^ var79)) {
                     var98 = 811674524 ^ var79;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -199544014 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1960193949 ^ var79)) {
                        var98 = 352694495 ^ var79;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -631984672) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (1156495852 ^ var79)) {
               int var103 = 1375923387 ^ var79;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 494472593 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (2082568467 ^ var79)) {
                  var103 = 1111814127 ^ var79;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 452224529 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (813821415 ^ var79)) {
                     var103 = 106301537 ^ var79;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == -2104613447 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (497797943 ^ var79)) {
                        var103 = 2100195234 ^ var79;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == 850427888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) == (2134954199 ^ var79)) {
                           var103 = 1356466459 ^ var79;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != -1312808287) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var79) != (1358495142 ^ var79));

      int var122 = 1240606163 ^ var79;
      throw new IOException("double");
   }

   static {
      f2859[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f2859[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f2859[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f2859[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f2859[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f2859[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f2859[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f2859[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f2859[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f2859[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f2859[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f2859[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f2859[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f2859[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f2859[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(-8890323095654803599L).nextInt();
      f2856 = 745931536 ^ var3;
   }

   public static String fxpsfdnzwt(byte[] var0, int var1) {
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
      String var29 = f2858;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var91 = StandardCharsets.UTF_16BE;
            return new String(var11, var91);
         }

         byte var85 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var90 = var8[var92];
         byte var87 = (byte)(var85 ^ var90);
         var11[var12] = var87;
         var12++;
      }
   }

   private static byte[] m2970() {
      return new byte[]{0, 0, 0, 29, 0, 0, 0, 0};
   }

   private static byte[] m2971() {
      return new byte[]{0, 0, 0, 30, 0, 0, 0, 29};
   }

   private static byte[] m2972() {
      return new byte[]{0, 0, 0, 44, 0, 0, 0, 59};
   }

   private static byte[] m2973() {
      return new byte[]{0, 0, 0, 11, 0, 0, 0, 103};
   }

   private static byte[] m2974() {
      return new byte[]{0, 0, 0, 25, 0, 0, 0, 114};
   }

   private static byte[] m2975() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, -117};
   }

   private static byte[] m2976() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, -112};
   }

   private static byte[] m2977() {
      return new byte[]{0, 0, 0, 19, 0, 0, 0, -107};
   }

   private static byte[] m2978() {
      return new byte[]{0, 0, 0, 9, 0, 0, 0, -88};
   }

   private static byte[] m2979() {
      return new byte[]{
         56,
         66,
         48,
         83,
         54,
         86,
         49,
         65,
         51,
         74,
         49,
         89,
         54,
         66,
         53,
         72,
         52,
         19,
         56,
         80,
         48,
         70,
         54,
         69,
         49,
         81,
         51,
         89,
         49,
         92,
         54,
         22,
         53,
         70,
         52,
         82,
         56,
         66,
         48,
         22,
         54,
         69,
         49,
         70,
         51,
         87,
         49,
         83,
         54,
         83,
         53,
         66,
         52,
         64,
         56,
         84,
         48,
         82,
         49,
         108,
         56,
         90,
         54,
         67,
         57,
         23,
         51,
         85,
         49,
         71,
         56,
         80,
         54,
         22,
         57,
         67,
         51,
         81,
         49,
         88,
         56,
         69,
         54,
         89,
         57,
         69,
         51,
         85,
         49,
         71,
         56,
         92,
         54,
         90,
         57,
         78,
         51,
         20,
         49,
         87,
         56,
         84,
         54,
         88,
         57,
         89,
         51,
         81,
         49,
         81,
         56,
         21,
         54,
         80,
         57,
         88,
         51,
         70,
         57,
         105,
         57,
         89,
         52,
         69,
         55,
         24,
         56,
         88,
         48,
         75,
         54,
         81,
         48,
         23,
         56,
         72,
         57,
         85,
         57,
         68,
         52,
         93,
         55,
         89,
         56,
         87,
         48,
         92,
         54,
         90,
         48,
         67,
         56,
         84,
         57,
         73,
         57,
         22,
         52,
         82,
         55,
         89,
         56,
         87,
         48,
         87,
         54,
         81,
         48,
         83,
         56,
         24,
         57,
         86,
         57,
         68,
         52,
         95,
         55,
         85,
         56,
         25,
         48,
         77,
         54,
         92,
         48,
         94,
         56,
         75,
         57,
         16,
         57,
         69,
         52,
         85,
         55,
         74,
         56,
         79,
         48,
         92,
         54,
         70,
         48,
         22,
         49,
         112,
         53,
         84,
         52,
         90,
         52,
         23,
         55,
         109,
         49,
         64,
         53,
         84,
         52,
         87,
         52,
         92,
         55,
         92,
         49,
         64,
         49,
         115,
         53,
         89,
         52,
         64,
         52,
         23,
         55,
         84,
         49,
         83,
         53,
         71,
         52,
         95,
         52,
         82,
         55,
         93,
         49,
         18,
         53,
         84,
         52,
         71,
         52,
         23,
         55,
         91,
         49,
         83,
         53,
         91,
         52,
         90,
         52,
         82,
         55,
         93,
         49,
         18,
         53,
         83,
         52,
         91,
         52,
         69,
         55,
         25,
         50,
         85,
         51,
         80,
         56,
         87,
         54,
         84,
         56,
         70,
         49,
         82,
         57,
         81,
         48,
         87,
         51,
         81,
         49,
         69,
         49,
         75,
         54,
         65,
         54,
         69,
         48,
         70,
         48,
         88,
         49,
         91,
         54,
         93,
         54,
         89,
         48,
         67,
         48,
         66,
         49,
         24,
         54,
         85,
         54,
         85,
         48,
         66,
         48,
         88,
         49,
         78,
         54,
         93,
         54,
         66,
         48,
         79,
         50,
         97,
         51,
         114,
         51,
         102,
         56,
         127,
         53,
         121,
         50,
         127,
         51,
         114,
         51,
         122,
         56,
         102
      };
   }

   private static int m2980(int var0, int var1) {
      return var0 ^ var1;
   }
}
