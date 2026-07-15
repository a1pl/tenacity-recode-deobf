package a.modules.impl.misc;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C473 extends C72 {
   private boolean f3063;
   private static int f3064;
   private transient int f3065;
   private static String f3066 = ByteBuffer.wrap(m3253()).asCharBuffer().toString();
   private static String[] f3067 = new String[18];

   public C473() {
      C16 var3 = C16.MISC;
      super("MCF", var3, "middle click friends");
      int var7 = 578388264;
      this.f3065 = 1506109539 ^ f3064;
      var7 = m3254(var7, 1483727058);
      int var10000 = 1252233990 ^ var7;
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var66;
      label297: {
         label296: {
            label307: {
               var66 = 406134053;
               label293:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -1045894872) {
                  var66 = 1682332460;
                  if (!mc.inGameHasFocus) {
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 573757795) {
                     break label307;
                  }

                  var66 = 469685503;
                  byte var5 = mc.gameSettings.keyBindPickBlock.isKeyDown();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -537483272) {
                     break label296;
                  }

                  var66 = 1153083406;
                  if (var5 != 0) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 634732658) {
                        break label293;
                     }

                     var66 = 1482671331;
                     if (!this.f3063) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -1023531238) {
                           var66 = 1086532392;
                           if (mc.objectMouseOver == null) {
                              return;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 102324546) {
                              var66 = 509474689;
                              if (!(mc.objectMouseOver.entityHit instanceof EntityPlayer)) {
                                 m3254(var66, 975581937);
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -219169784) {
                                 var66 = 1034399934;
                                 EntityPlayer var6 = (EntityPlayer)mc.objectMouseOver.entityHit;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -314735119) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -314735119) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 1363626184);

                                    throw new IOException("double");
                                 }

                                 var66 = 1578907345;
                                 String var7 = StringUtils.stripControlCodes(var6.getName());
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -253643126) {
                                    var66 = 151673836;
                                    if (C293.isFriend(var7)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 1213390688) {
                                          break label293;
                                       }

                                       var66 = 834936702;
                                       List var38 = C293.friends;
                                       Predicate var45 = var1x -> {
                                          int var7x = 1133791897;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == 480400586) {
                                             return var1x.equalsIgnoreCase(var7);
                                          } else {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 480400586) {
                                                }
                                             } while (
                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1006263553
                                                   || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != -2090911797
                                                   || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1168888635
                                             );

                                             throw new IllegalAccessException();
                                          }
                                       };
                                       var38.removeIf(var45);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -1910440975) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -1910440975) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 2038867402);

                                          throw new IllegalAccessException("double");
                                       }

                                       var66 = 1775595135;
                                       C134 var40 = C134.SUCCESS;
                                       String var46 = gazrhsczdk(m3250(), var66);
                                       StringBuilder var51 = new StringBuilder();
                                       String var60 = gazrhsczdk(m3251(), var66);
                                       StringBuilder var52 = var51.append(var60);
                                       StringBuilder var53 = var52.append(var7);
                                       String var62 = gazrhsczdk(m3252(), var66);
                                       String var55 = var53.append(var62).toString();
                                       C432.post(var40, var46, var55, 2.0F);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 1319859195) {
                                          break label296;
                                       }

                                       var66 = m3254(var66, 37571823);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var66) != 17934623) {
                                             throw null;
                                          }

                                          throw new IllegalAccessException();
                                       } catch (IllegalAccessException var68) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var66)) {
                                             case -196750727:
                                                var66 = 1484407158 ^ var66;
                                                break;
                                             case 1598100611:
                                                var66 = 219863465 ^ var66;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 932698571) {
                                          break label293;
                                       }

                                       var66 = 1569230157 ^ var66;
                                    } else {
                                       label269:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var66)) {
                                             case 25434899:
                                                var66 = 1569631686;
                                             case 141381280:
                                                List var33 = C293.friends;
                                                var33.add(var7);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -327848398) {
                                                   break label297;
                                                }

                                                var66 = 1317601777 ^ var66;
                                                C134 var35 = C134.SUCCESS;
                                                String var42 = gazrhsczdk(m3247(), var66);
                                                StringBuilder var4 = new StringBuilder();
                                                String var56 = gazrhsczdk(m3248(), var66);
                                                StringBuilder var47 = var4.append(var56);
                                                StringBuilder var48 = var47.append(var7);
                                                String var58 = gazrhsczdk(m3249(), var66);
                                                String var50 = var48.append(var58).toString();
                                                C432.post(var35, var42, var50, 2.0F);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -1740807752) {
                                                   break label307;
                                                }

                                                var66 = 679336515 ^ var66;
                                                break label269;
                                             case 1061811113:
                                             default:
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -196750727) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 72597344);

                                                throw new IllegalAccessException("double");
                                             case 1926042689:
                                          }
                                       }
                                    }

                                    C293.save();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -606882911) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -606882911) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != (674709136 ^ var66));

                                       int var79 = 1365720301 ^ var66;
                                       throw new IllegalAccessException("double");
                                    }

                                    var66 = 37342248 ^ var66;
                                    byte var43 = (byte)(960739933 ^ var66);
                                    this.f3063 = (boolean)var43;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -904015135) {
                                       break label307;
                                    }

                                    var66 = 1041323949 ^ var66;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 983003016) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 983003016) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != (608738972 ^ var66));

                                       int var78 = 1879348279 ^ var66;
                                       throw new RuntimeException("double");
                                    }

                                    var66 = 1368946650 ^ var66;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var66) != 136895609) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var67) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var66)) {
                                          case -1235955366:
                                             var66 = 1016900113 ^ var66;
                                             break;
                                          case -1158304119:
                                             var66 = 1560839659 ^ var66;
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 1387364819) {
                                       int var10000 = 1311634762 ^ var66;
                                       return;
                                    }
                                 }
                              }
                           }
                        }
                        break label293;
                     }

                     var66 = m3254(var66, 1027890116);
                  } else {
                     var66 = m3254(var66, 564213545);
                  }

                  if (var5 != (1696309031 ^ var66)) {
                     int var95 = 1096833623 ^ var66;
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 685570363) {
                     var66 = 1277546091 ^ var66;
                     byte var3 = (byte)(691949900 ^ var66);
                     this.f3063 = (boolean)var3;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 1240631905) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 1240631905) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != (175027588 ^ var66));

                        int var94 = 1157473726 ^ var66;
                        throw new IllegalAccessException("double");
                     }

                     int var93 = 222663740 ^ var66;
                     return;
                  }
                  break label297;
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != -1235955366) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (88000366 ^ var66)) {
                     int var80 = 1853323458 ^ var66;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -1023531238 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1070572290 ^ var66)) {
                        var80 = 1029270687 ^ var66;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -1045894872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1382613274 ^ var66)) {
                           var80 = 120418857 ^ var66;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -253643126 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (827580676 ^ var66)) {
                              var80 = 1179960425 ^ var66;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 932698571 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (2011191425 ^ var66)) {
                                 var80 = 210137661 ^ var66;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -1158304119
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1410517362 ^ var66)) {
                                    var80 = 1717196902 ^ var66;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 634732658
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1459048224 ^ var66)) {
                                       var80 = 1191905002 ^ var66;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 1387364819
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1984441383 ^ var66)) {
                                          var80 = 1780662598 ^ var66;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 102324546
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1596937923 ^ var66)) {
                                             var80 = 604095947 ^ var66;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -219169784
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (457249076 ^ var66)) {
                                                var80 = 1172826524 ^ var66;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 1213390688
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (923133216 ^ var66)) {
                                                   var80 = 1117454943 ^ var66;
                                                   throw new IOException();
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

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 573757795) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1847612492 ^ var66)) {
                  int var98 = 1885199214 ^ var66;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -904015135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1516620902 ^ var66)) {
                     var98 = 455601798 ^ var66;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == 601762689 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (23470921 ^ var66)) {
                        var98 = 223802326 ^ var66;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -1740807752 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (465095954 ^ var66)) {
                           var98 = 938049966 ^ var66;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 1319859195) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1482903564 ^ var66)) {
               int var96 = 2134033539 ^ var66;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -537483272 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (644128327 ^ var66)) {
                  var96 = 596781888 ^ var66;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) != 685570363) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1927015246 ^ var66)) {
            int var91 = 1246165766 ^ var66;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == -327848398 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var66) == (1757299882 ^ var66)) {
               var91 = 2101865650 ^ var66;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   static {
      f3067[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3067[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-5340066649082501983L).nextInt();
      f3064 = 1789736247 ^ var3;
   }

   public static String gazrhsczdk(byte[] var0, int var1) {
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
      String var29 = f3066;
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

   private static byte[] m3247() {
      return new byte[]{0, 0, 0, 14, 0, 0, 0, 0};
   }

   private static byte[] m3248() {
      return new byte[]{0, 0, 0, 25, 0, 0, 0, 14};
   }

   private static byte[] m3249() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 39};
   }

   private static byte[] m3250() {
      return new byte[]{0, 0, 0, 14, 0, 0, 0, 40};
   }

   private static byte[] m3251() {
      return new byte[]{0, 0, 0, 31, 0, 0, 0, 54};
   }

   private static byte[] m3252() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 85};
   }

   private static byte[] m3253() {
      return new byte[]{
         51,
         119,
         57,
         64,
         54,
         80,
         57,
         81,
         51,
         93,
         49,
         93,
         50,
         22,
         57,
         116,
         52,
         82,
         51,
         95,
         57,
         83,
         54,
         94,
         57,
         81,
         51,
         65,
         51,
         104,
         57,
         93,
         54,
         76,
         57,
         20,
         51,
         82,
         49,
         75,
         50,
         83,
         57,
         25,
         52,
         93,
         51,
         94,
         57,
         69,
         54,
         25,
         57,
         82,
         51,
         65,
         49,
         80,
         50,
         83,
         57,
         87,
         52,
         87,
         51,
         66,
         57,
         18,
         54,
         78,
         57,
         93,
         51,
         71,
         49,
         81,
         50,
         22,
         51,
         16,
         49,
         113,
         55,
         71,
         53,
         80,
         53,
         84,
         51,
         91,
         49,
         83,
         55,
         21,
         53,
         116,
         53,
         80,
         51,
         91,
         49,
         86,
         55,
         82,
         53,
         92,
         53,
         67,
         49,
         110,
         55,
         90,
         53,
         76,
         53,
         17,
         51,
         84,
         49,
         69,
         55,
         80,
         53,
         25,
         53,
         95,
         51,
         90,
         49,
         23,
         55,
         89,
         53,
         86,
         53,
         95,
         51,
         82,
         49,
         82,
         55,
         71,
         53,
         25,
         53,
         87,
         51,
         71,
         49,
         94,
         55,
         80,
         53,
         87,
         53,
         85,
         51,
         70,
         49,
         23,
         55,
         66,
         53,
         80,
         53,
         69,
         51,
         93,
         49,
         23,
         49,
         22
      };
   }

   private static int m3254(int var0, int var1) {
      return var0 ^ var1;
   }
}
