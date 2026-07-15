package a.core.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C410 {
   private static int f2549;
   private transient int f2550;
   private static String f2551 = ByteBuffer.wrap(m2649()).asCharBuffer().toString();
   private static String[] f2552 = new String[15];

   public C410() {
      int var4 = 1094419300;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 241373098:
            case 1211917311:
               var4 = 1287281487;
               this.f2550 = 1940263475 ^ f2549;
               m2650(var4, 1417906494);
               return;
            case 562022905:
            default:
               throw new RuntimeException();
            case 1354611587:
         }
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public static String readFile(File var0) {
      int var33;
      label315: {
         label295: {
            label294: {
               label293: {
                  label306: {
                     var33 = 1839733907;
                     label222:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1832969371) {
                        var33 = 516095235;
                        StringBuilder var1 = new StringBuilder();
                        StringBuilder var4 = var1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -166205416) {
                           break label306;
                        }

                        var33 = 2135530916;

                        Exception var10000;
                        label289: {
                           label288: {
                              label287: {
                                 label286: {
                                    label285: {
                                       label302: {
                                          BufferedReader var6;
                                          try {
                                             FileInputStream var8 = new FileInputStream(var0);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -95621853) {
                                                break label293;
                                             }

                                             var33 = 740692621;
                                             InputStreamReader var21 = new InputStreamReader(var8);
                                             BufferedReader var9 = new BufferedReader(var21);
                                             var6 = var9;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1630573673) {
                                                break label293;
                                             }
                                          } catch (Exception var32) {
                                             var10000 = var32;
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                                case -95621853:
                                                   break label302;
                                                case 1175270337:
                                                   break label285;
                                                case 1501108537:
                                                   break label288;
                                                case 1630573673:
                                                   break label287;
                                                case 1755974577:
                                                   break label286;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }
                                          }

                                          var33 = 683779704;

                                          label280:
                                          while (true) {
                                             String var7;
                                             String var11;
                                             try {
                                                var11 = var6.readLine();
                                                var7 = var11;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1175270337) {
                                                   break label294;
                                                }
                                             } catch (Exception var29) {
                                                var10000 = var29;
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                                   case -95621853:
                                                      break label280;
                                                   case 1175270337:
                                                      break label285;
                                                   case 1501108537:
                                                      break label288;
                                                   case 1630573673:
                                                      break label287;
                                                   case 1755974577:
                                                      break label286;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }

                                             var33 ^= 65963359;
                                             if (var11 == null) {
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                                                      case 61570868:
                                                         var33 ^= 1721014376;
                                                      case 1033852692:
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1843255930) {
                                                            break label295;
                                                         }

                                                         var33 = 2065660295 ^ var33;

                                                         label335: {
                                                            label178: {
                                                               label177: {
                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 165613511) {
                                                                        throw null;
                                                                     }
                                                                  } catch (IllegalAccessException var27) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                                                        case -1860464968:
                                                                           break label178;
                                                                        case -1255795135:
                                                                           break label177;
                                                                        default:
                                                                           throw new RuntimeException("Error in hash");
                                                                     }
                                                                  }

                                                                  try {
                                                                     throw new IllegalAccessException();
                                                                  } catch (IllegalAccessException var26) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                                                        case -1860464968:
                                                                           break label178;
                                                                        case -1255795135:
                                                                           break;
                                                                        default:
                                                                           throw new RuntimeException("Error in hash");
                                                                     }
                                                                  }
                                                               }

                                                               var33 = m2650(var33, 2099450000);
                                                               break label335;
                                                            }

                                                            var33 = 1503961999 ^ var33;
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1547604674) {
                                                            m2650(var33, 2014560060);
                                                            return var4.toString();
                                                         }
                                                      case 1364361745:
                                                      default:
                                                         break label222;
                                                      case 1724640676:
                                                   }
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1501108537) {
                                                   break label306;
                                                }

                                                var33 ^= 104489553;
                                                StringBuilder var15 = var4.append(var7);
                                                byte var20 = (byte)(756367740 ^ var33);
                                                var15.append((char)var20);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1755974577) {
                                                   break label306;
                                                }
                                             } catch (Exception var28) {
                                                var10000 = var28;
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                                   case -95621853:
                                                      break label280;
                                                   case 1175270337:
                                                      break label285;
                                                   case 1501108537:
                                                      break label288;
                                                   case 1630573673:
                                                      break label287;
                                                   case 1755974577:
                                                      break label286;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }

                                             label203:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                                                   case 123274177:
                                                      var33 ^= 909082481;
                                                      break label203;
                                                   case 349745117:
                                                      break;
                                                   case 988424574:
                                                   default:
                                                      break label295;
                                                   case 1829571898:
                                                      break label203;
                                                }
                                             }

                                             label277: {
                                                label276: {
                                                   label275: {
                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 79741719) {
                                                            throw null;
                                                         }
                                                      } catch (IOException var31) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                                            case -640552904:
                                                               break label275;
                                                            case 1950132169:
                                                               break label276;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }
                                                      }

                                                      try {
                                                         throw new IOException();
                                                      } catch (IOException var30) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                                            case -640552904:
                                                               break;
                                                            case 1950132169:
                                                               break label276;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }
                                                      }
                                                   }

                                                   var33 = 1906690520 ^ var33;
                                                   break label277;
                                                }

                                                var33 = 1142448934 ^ var33;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1426046715) {
                                                break label315;
                                             }

                                             var33 = 1113477543 ^ var33;
                                          }
                                       }

                                       var33 = 107033729 ^ var33;
                                       break label289;
                                    }

                                    var33 = 1374228317 ^ var33;
                                    break label289;
                                 }

                                 var33 = 1413343315 ^ var33;
                                 break label289;
                              }

                              var33 = m2650(var33, 1427028904);
                              break label289;
                           }

                           var33 = 1376225794 ^ var33;
                        }

                        Exception var22 = var10000;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -918206165) {
                           var33 ^= 420252803;
                           var22.printStackTrace();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 18951475) {
                              int var35 = 1404061890 ^ var33;
                              return var4.toString();
                           }
                        }
                        break label315;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1547604674) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1627283078 ^ var33)) {
                           int var42 = 771726190 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1667011807 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1502663088 ^ var33)) {
                              var42 = 164004490 ^ var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1832969371 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1604373662 ^ var33)) {
                                 var42 = 1087637762 ^ var33;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -166205416) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1987354696 ^ var33)) {
                        int var50 = 1004463788 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1501108537 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (409574948 ^ var33)) {
                           var50 = 670119460 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1755974577 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1495434728 ^ var33)) {
                              var50 = 1926015755 ^ var33;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1630573673) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (16024531 ^ var33)) {
                     int var48 = 1516887774 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -95621853 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1931060011 ^ var33)) {
                        var48 = 277290050 ^ var33;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1175270337) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (699243546 ^ var33)) {
                  int var46 = 1209486350 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1255795135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1014852653 ^ var33)) {
                     var46 = 614855590 ^ var33;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1843255930) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (815007904 ^ var33));

         int var45 = 323593011 ^ var33;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -918206165) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (9510427 ^ var33)) {
            int var36 = 324382945 ^ var33;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1426046715 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (731454702 ^ var33)) {
               var36 = 1395417987 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1950132169 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1483674779 ^ var33)) {
                  var36 = 578745142 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -640552904 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1219702556 ^ var33)) {
                     var36 = 435865281 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1860464968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1645770371 ^ var33)) {
                        var36 = 135828771 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 18951475 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (204828207 ^ var33)) {
                           var36 = 1701480278 ^ var33;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void writeFile(File var0, String var1) {
      int var14 = 170457620;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1363660960) {
         var14 = 1632024070;

         label191: {
            label192: {
               label193: {
                  label194: {
                     label172: {
                        try {
                           FileWriter var2 = new FileWriter(var0);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 171290675) {
                              break label172;
                           }

                           var14 = 389120491;
                           var2.write(var1);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1182003368) {
                              break label194;
                           }

                           var14 = 187900130;
                           var2.flush();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1503201040) {
                              break label193;
                           }

                           var14 = 1109399350;
                           var2.close();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 285260210) {
                              break label192;
                           }
                        } catch (IOException var16) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                              case -1182003368:
                                 var14 = m2650(var14, 628653480);
                                 break;
                              case 171290675:
                                 var14 = 1393510981 ^ var14;
                                 break;
                              case 285260210:
                                 var14 = 1885989749 ^ var14;
                                 break;
                              case 1503201040:
                                 var14 = m2650(var14, 964353185);
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1840258535) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1840258535) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (304893552 ^ var14));

                              int var20 = 2112225795 ^ var14;
                              throw new IllegalAccessException("double");
                           }

                           var14 = 1170415203 ^ var14;
                           var16.printStackTrace();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1135144701) {
                              int var10000 = 359234673 ^ var14;
                              return;
                           }
                           break label191;
                        }

                        var14 = 8497439;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 67979512) {
                           break label191;
                        }

                        label145:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                              case 7966220:
                                 var14 = 563135649;
                              case 652584484:
                                 break label145;
                              case 1055457604:
                              default:
                                 break label193;
                              case 1258432579:
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14) != 17325415) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var15) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                              case -1710805381:
                                 var14 = 234917416 ^ var14;
                                 break;
                              case 210117897:
                                 var14 = m2650(var14, 1557180230);
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -368877765) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -368877765) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (43891172 ^ var14));

                              int var21 = 1151638324 ^ var14;
                              throw new IOException("double");
                           }

                           m2650(var14, 530838966);
                           return;
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 171290675) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 2106831541);

                     throw new RuntimeException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1182003368) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 262147275);

                  throw new IllegalAccessException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1503201040) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (854079357 ^ var14));

               int var24 = 1836401685 ^ var14;
               throw new IOException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 285260210) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1460081071
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 387773067
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 476228499
            );

            throw new IllegalAccessException();
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1135144701) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1863381353 ^ var14)) {
               int var22 = 1303885439 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 67979512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (868790904 ^ var14)) {
                  var22 = 2008357393 ^ var14;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1363660960) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1832432242);

         throw new IllegalAccessException("double");
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public static String readInputStream(InputStream var0) {
      int var31;
      label268: {
         label290: {
            label293: {
               label280: {
                  var31 = 655433815;
                  label192:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 948503225) {
                     var31 = 556437021;
                     StringBuilder var1 = new StringBuilder();
                     StringBuilder var4 = var1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 156528873) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 156528873) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 633929754);

                        throw new RuntimeException("double");
                     }

                     var31 = 1774303601;

                     Exception var10000;
                     label261: {
                        label260: {
                           label259: {
                              label258: {
                                 label274: {
                                    BufferedReader var5;
                                    try {
                                       InputStreamReader var2 = new InputStreamReader(var0);
                                       BufferedReader var7 = new BufferedReader(var2);
                                       var5 = var7;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1309526923) {
                                          break label280;
                                       }
                                    } catch (Exception var29) {
                                       var10000 = var29;
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                                          case -857344822:
                                             break label274;
                                          case 710229322:
                                             break label259;
                                          case 1309526923:
                                             break label258;
                                          case 1839708258:
                                             break label260;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }
                                    }

                                    var31 = 1162520489;

                                    label253:
                                    while (true) {
                                       String var6;
                                       String var9;
                                       try {
                                          var9 = var5.readLine();
                                          var6 = var9;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 710229322) {
                                             break label293;
                                          }
                                       } catch (Exception var26) {
                                          var10000 = var26;
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                                             case -857344822:
                                                break label253;
                                             case 710229322:
                                                break label259;
                                             case 1309526923:
                                                break label258;
                                             case 1839708258:
                                                break label260;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       var31 ^= 483793200;
                                       if (var9 == null) {
                                          label199:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31)) {
                                                case 21482460:
                                                   break;
                                                case 228583636:
                                                   var31 ^= 287749683;
                                                case 840011201:
                                                   break label199;
                                                case 843863828:
                                                default:
                                                   break label192;
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1171277138) {
                                             var31 = 1157572496 ^ var31;

                                             label164: {
                                                label163: {
                                                   label311: {
                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31) != 130418629) {
                                                            throw null;
                                                         }
                                                      } catch (IOException var24) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                                                            case 275097064:
                                                               break label311;
                                                            case 1646885328:
                                                               break label163;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }
                                                      }

                                                      try {
                                                         throw new IOException();
                                                      } catch (IOException var23) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                                                            case 275097064:
                                                               break;
                                                            case 1646885328:
                                                               break label163;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }
                                                      }
                                                   }

                                                   var31 = m2650(var31, 619509241);
                                                   break label164;
                                                }

                                                var31 = 715484798 ^ var31;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 922880545) {
                                                m2650(var31, 1261662313);
                                                return var4.toString();
                                             }
                                             break label268;
                                          }
                                          break label192;
                                       }

                                       try {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -857344822) {
                                             break label280;
                                          }

                                          var31 ^= 338184597;
                                          StringBuilder var11 = var4.append(var6);
                                          byte var18 = (byte)(1303705350 ^ var31);
                                          var11.append((char)var18);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1839708258) {
                                             break label290;
                                          }
                                       } catch (Exception var25) {
                                          var10000 = var25;
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                                             case -857344822:
                                                break label253;
                                             case 710229322:
                                                break label259;
                                             case 1309526923:
                                                break label258;
                                             case 1839708258:
                                                break label260;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       var31 = m2650(var31, 720182504);

                                       label250: {
                                          label249: {
                                             label248: {
                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31) != 138305104) {
                                                      throw null;
                                                   }
                                                } catch (RuntimeException var28) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                                                      case -1814687967:
                                                         break label248;
                                                      case 986668835:
                                                         break label249;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }
                                                }

                                                try {
                                                   throw new RuntimeException();
                                                } catch (RuntimeException var27) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                                                      case -1814687967:
                                                         break;
                                                      case 986668835:
                                                         break label249;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }
                                                }
                                             }

                                             var31 = m2650(var31, 2009246117);
                                             break label250;
                                          }

                                          var31 = m2650(var31, 585204645);
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 767771146) {
                                          break label280;
                                       }

                                       var31 ^= 15912936;
                                    }
                                 }

                                 var31 = 298056396 ^ var31;
                                 break label261;
                              }

                              var31 = 564067620 ^ var31;
                              break label261;
                           }

                           var31 = m2650(var31, 219538428);
                           break label261;
                        }

                        var31 = 99332953 ^ var31;
                     }

                     Exception var19 = var10000;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1123689130) {
                        var31 ^= 2091207756;
                        var19.printStackTrace();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1479524151) {
                           int var34 = 1495873844 ^ var31;
                           return var4.toString();
                        }
                     }
                     break label268;
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1171277138) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (72334666 ^ var31)) {
                        int var37 = 2080152614 ^ var31;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 948503225 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1597019627 ^ var31)) {
                           var37 = 436859260 ^ var31;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -857344822) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1212019566 ^ var31)) {
                     int var45 = 801334344 ^ var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 767771146 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (771049842 ^ var31)) {
                        var45 = 1398233496 ^ var31;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1309526923 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (932265697 ^ var31)) {
                           var45 = 390580860 ^ var31;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 710229322) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (2093248067 ^ var31));

            int var44 = 302508658 ^ var31;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1839708258) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (170537875 ^ var31)) {
               int var35 = 317941201 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 275097064 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1183858658 ^ var31)) {
                  var35 = 1809446165 ^ var31;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 986668835) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (549259661 ^ var31)) {
            int var39 = 1805689739 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1123689130 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1180534515 ^ var31)) {
               var39 = 416730999 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1814687967 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1478699127 ^ var31)) {
                  var39 = 45821012 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 922880545 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (672074454 ^ var31)) {
                     var39 = 1982672291 ^ var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1479524151 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1601994662 ^ var31)) {
                        var39 = 548292945 ^ var31;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f2552[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2552[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2552[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f2552[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f2552[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f2552[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f2552[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f2552[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2552[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2552[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2552[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f2552[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f2552[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f2552[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2552[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(2452534850944685913L).nextInt();
      f2549 = 1760408420 ^ var3;
   }

   public static String henfmfrsnq(byte[] var0, int var1) {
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
      String var29 = f2551;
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

   private static byte[] m2649() {
      return new byte[0];
   }

   private static int m2650(int var0, int var1) {
      return var0 ^ var1;
   }
}
