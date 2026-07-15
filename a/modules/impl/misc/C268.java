package a.modules.impl.misc;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import net.minecraft.client.network.NetworkPlayerInfo;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C268 extends C72 {
   public final C466 username;
   private final C52 f1552;
   private final C52 f1553;
   private final C52 f1554;
   private final C52 f1555;
   private final C60 f1556;
   private final C311 f1557;
   boolean reset;
   private static int f1558;
   private transient int f1559;
   private static String[] f1560 = new String[18];

   public C268() {
      int var106 = 337390149;
      C16 var3 = C16.MISC;
      super("Sniper", var3, "Joins new games until you join a game with the specified username in it.");
      m1369(var106, 3386895);
      var106 = 338658378;
      this.f1559 = 1314221159 ^ f1558;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
            case 119276640:
               var106 = 2053692072;
            case 1827858457:
               var106 = 148306175 ^ var106;
               C466 var26 = new C466("Target");
               this.username = var26;
               var106 = 1456489511 ^ var106;
               String[] var74 = new String[]{"Skywars", "Bedwars"};
               C52 var27 = new C52("Game Type", "Skywars", var74);
               this.f1552 = var27;
               var106 = 840355297 ^ var106;
               String[] var76 = new String[]{"Solo", "Doubles"};
               C52 var28 = new C52("Skywars Mode", "Solo", var76);
               this.f1553 = var28;
               var106 = 1898095291 ^ var106;
               String[] var78 = new String[]{"Normal", "Insane", "Ranked"};
               C52 var29 = new C52("Skywars Type", "Normal", var78);
               this.f1554 = var29;
               var106 = 1014398906 ^ var106;
               String[] var80 = new String[]{"Solo", "Doubles", "Triples", "Quads"};
               C52 var30 = new C52("Bedwars Mode", "Solo", var80);
               this.f1555 = var30;
               var106 = 1877359341 ^ var106;
               C60 var31 = new C60("Join Delay", 3.0, 10.0, 2.0, 0.5);
               this.f1556 = var31;
               var106 = 286992127 ^ var106;
               C311 var32 = new C311();
               this.f1557 = var32;
               var106 = 1259432818 ^ var106;
               this.reset = false;
               var106 = 1198859303 ^ var106;
               C52 var20 = this.f1553;
               C52 var35 = this.f1552;
               Predicate var42 = var0 -> {
                  int var6 = 513514339;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -186852584) {
                     var6 = 55786845;
                     String var2 = zknnebjndu(m1347(), m1344(), var6);
                     return var0.is(var2);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 446294760) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 918527697
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -186852584
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 163280671
                     );

                     throw new IOException();
                  }
               };
               var20.addParent(var35, var42);
               var106 = 1170241656 ^ var106;
               C52 var22 = this.f1554;
               C52 var37 = this.f1552;
               Predicate var43 = var0 -> {
                  int var6 = 500093633;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -294218232) {
                     var6 = 1357290920;
                     String var2 = zknnebjndu(m1346(), m1344(), var6);
                     return var0.is(var2);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2026574526) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1881415490
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -294218232
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1698467621
                     );

                     throw new RuntimeException();
                  }
               };
               var22.addParent(var37, var43);
               var106 = 1085749502 ^ var106;
               C52 var24 = this.f1555;
               C52 var39 = this.f1552;
               Predicate var44 = var0 -> {
                  int var6 = 362756664;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1392913984) {
                     var6 = 674082135;
                     String var2 = zknnebjndu(m1345(), m1344(), var6);
                     return var0.is(var2);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1097689785) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 570201285
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1392913984
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 951690314
                     );

                     throw new IllegalAccessException();
                  }
               };
               var24.addParent(var39, var44);
               var106 = 1964128528 ^ var106;
               C41[] var41 = new C41[6];
               C466 var63 = this.username;
               var41[0] = var63;
               C60 var65 = this.f1556;
               var41[1] = var65;
               C52 var67 = this.f1552;
               var41[2] = var67;
               C52 var69 = this.f1553;
               var41[3] = var69;
               C52 var71 = this.f1554;
               var41[4] = var71;
               C52 var73 = this.f1555;
               var41[5] = var73;
               this.addSettings(var41);
               int var10000 = 1233212706 ^ var106;
               return;
            case 950332209:
               break;
            case 1651552580:
            default:
               throw new IOException();
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var54 = 1237554606;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1310502258) {
         var54 = 1494280485;
         if (!var1.isPre()) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -930658006) {
            label397: {
               label349: {
                  label348: {
                     label347: {
                        label346: {
                           label345: {
                              var54 = 1864085809;
                              if (C337.isGeniuneHypixel()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 2027784587) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 2027784587) {
                                       }
                                    } while (
                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 543586483
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -556691901
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 109576138
                                    );

                                    throw new IllegalAccessException("double");
                                 }

                                 var54 = 1530719453;
                                 if (!mc.isSingleplayer()) {
                                    var54 = m1369(var54, 1176195341);
                                    Iterator var6 = mc.thePlayer.sendQueue.getPlayerInfoMap().iterator();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -381817216) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -381817216) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (1990915227 ^ var54));

                                       int var84 = 1233255232 ^ var54;
                                       throw new IllegalAccessException("double");
                                    }

                                    var54 = 1999656461 ^ var54;

                                    label339:
                                    while (var6.hasNext() != (1779952605 ^ var54)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1354718955) {
                                          break label347;
                                       }

                                       var54 = 1258734803 ^ var54;
                                       NetworkPlayerInfo var7 = (NetworkPlayerInfo)var6.next();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 143226993) {
                                          break label345;
                                       }

                                       var54 = 464741666 ^ var54;
                                       if (var7.getGameProfile().getName() == null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -720219807) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -720219807) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (478137492 ^ var54));

                                             int var75 = 59425170 ^ var54;
                                             throw new IOException("double");
                                          }

                                          var54 = 822081872 ^ var54;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1391303648) {
                                             break label348;
                                          }

                                          label276:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54)) {
                                                case 68518301:
                                                   var54 ^= 1201743040;
                                                   break label276;
                                                case 928705555:
                                                default:
                                                   break label349;
                                                case 1216169411:
                                                   break label276;
                                                case 1614670957:
                                             }
                                          }

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54) != 119089152) {
                                                throw null;
                                             }

                                             throw new RuntimeException();
                                          } catch (RuntimeException var55) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var54)) {
                                                case 826692616:
                                                   var54 = 380929701 ^ var54;
                                                   break;
                                                case 1877261794:
                                                   var54 = m1369(var54, 1566628760);
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -2065538784) {
                                                break label397;
                                             }

                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54)) {
                                                   case 3064601:
                                                      var54 ^= 2055972857;
                                                   case 937434781:
                                                      continue label339;
                                                   case 1478665208:
                                                   default:
                                                      break label397;
                                                   case 1598382753:
                                                }
                                             }
                                          }
                                       } else {
                                          var54 = m1369(var54, 136713570);
                                          String var8 = var7.getGameProfile().getName();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1809646991) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1809646991) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (174161059 ^ var54));

                                             int var70 = 177829124 ^ var54;
                                             throw new RuntimeException("double");
                                          }

                                          var54 = 921120149 ^ var54;
                                          String var42 = this.username.getString();
                                          if (var8.equalsIgnoreCase(var42) != (73626331 ^ var54)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 589010648) {
                                                var54 = 1363098991 ^ var54;
                                                C134 var31 = C134.SUCCESS;
                                                String var43 = zknnebjndu(m1350(), m1344(), var54);
                                                String var4 = zknnebjndu(m1351(), m1344(), var54);
                                                C432.post(var31, var43, var4);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1427997278) {
                                                   var54 ^= 81069479;
                                                   this.toggle();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1941286758) {
                                                      int var69 = 1978673184 ^ var54;
                                                      return;
                                                   }
                                                   break label349;
                                                }
                                                break label348;
                                             }
                                             break label346;
                                          }

                                          var54 = m1369(var54, 1460576018);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1687196086) {
                                             break label345;
                                          }

                                          label294:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54)) {
                                                case 27570136:
                                                   var54 ^= 831708733;
                                                   break label294;
                                                case 1115232445:
                                                default:
                                                   break label348;
                                                case 1243954058:
                                                   break label294;
                                                case 1483494715:
                                             }
                                          }

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54) != 265164375) {
                                                throw null;
                                             }

                                             throw new IOException();
                                          } catch (IOException var56) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var54)) {
                                                case -195237176:
                                                   var54 = 856563479 ^ var54;
                                                   break;
                                                case 402235299:
                                                   var54 = m1369(var54, 1333440954);
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1814827633) {
                                                break label347;
                                             }

                                             var54 = m1369(var54, 1200777619);
                                          }
                                       }
                                    }

                                    var54 = 273474155 ^ var54;
                                    if (this.reset != (2052786614 ^ var54)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -757576269) {
                                          break label346;
                                       }

                                       var54 ^= 1625772262;
                                       Runnable var36 = () -> {
                                          int var5x = 2054026373;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) == -747658197) {
                                             C129.send(this.m1339());
                                          } else {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != -207529696) {
                                                }
                                             } while (
                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1753826519
                                                   || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != -747658197
                                                   || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1074098768
                                             );

                                             throw new IOException();
                                          }
                                       };
                                       long var47 = this.f1556.getValue().longValue();
                                       TimeUnit var5 = TimeUnit.SECONDS;
                                       C92.schedule(var36, var47, var5);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -706557312) {
                                          var54 = 1174129784 ^ var54;
                                          byte var49 = (byte)(1598526760 ^ var54);
                                          this.reset = (boolean)var49;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -96687806) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -96687806) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (403909935 ^ var54));

                                             int var79 = 37893756 ^ var54;
                                             throw new RuntimeException("double");
                                          }

                                          int var78 = 614311136 ^ var54;
                                          return;
                                       }
                                    } else {
                                       label283:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54)) {
                                             case 28385675:
                                                return;
                                             case 219158667:
                                                int var83 = 25245822 ^ var54;
                                                return;
                                             case 1103447906:
                                             default:
                                                break label283;
                                             case 1522574530:
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -706557312) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (808851087 ^ var54));

                                    int var82 = 2089242956 ^ var54;
                                    throw new IllegalAccessException("double");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -639146262) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 826692616) {
                                       }
                                    } while (
                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1556435092
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -639146262
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1834438878
                                    );

                                    throw new IOException("double");
                                 }

                                 var54 = 1453932366;
                              } else {
                                 var54 = 1453932366;
                              }

                              C134 var39 = C134.WARNING;
                              String var50 = zknnebjndu(m1348(), m1344(), var54);
                              String var51 = zknnebjndu(m1349(), m1344(), var54);
                              C432.post(var39, var50, var51);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1253442958) {
                                 var54 = 887215178 ^ var54;
                                 this.toggleSilent();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 306665507) {
                                    int var90 = 2029205637 ^ var54;
                                    return;
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 306665507) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (1932733404 ^ var54));

                                 int var89 = 571380895 ^ var54;
                                 throw new IllegalAccessException("double");
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1877261794) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (480080765 ^ var54)) {
                                 int var85 = 1334594531 ^ var54;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1253442958
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1365720698 ^ var54)) {
                                    var85 = 1101602680 ^ var54;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1687196086
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (753018748 ^ var54)) {
                                       var85 = 12820735 ^ var54;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 143226993
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (912602756 ^ var54)) {
                                          var85 = 1688115313 ^ var54;
                                          throw new IllegalAccessException();
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -757576269) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1767047631 ^ var54)) {
                              int var80 = 1369893205 ^ var54;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 589010648 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (196917453 ^ var54)) {
                                 var80 = 633524683 ^ var54;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1354718955) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1557145052 ^ var54)) {
                           int var76 = 804941474 ^ var54;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1814827633 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (557739113 ^ var54)) {
                              var76 = 1988506435 ^ var54;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1391303648) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (2107622985 ^ var54)) {
                        int var73 = 760272295 ^ var54;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1427997278 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1171180352 ^ var54)) {
                           var73 = 1347479857 ^ var54;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1941286758) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (1210231287 ^ var54));

               int var71 = 456896647 ^ var54;
               throw new IOException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -2065538784) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (180439995 ^ var54));

            int var72 = 653330367 ^ var54;
            throw new IOException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1310502258) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (574114356 ^ var54)) {
            int var10000 = 1623028741 ^ var54;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -195237176 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1088376053 ^ var54)) {
               var10000 = 1965599743 ^ var54;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -930658006 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (2003998844 ^ var54)) {
                  var10000 = 2081524332 ^ var54;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   @Override
   public void onWorldEvent(C102 var1) {
      int var8 = 1842041246;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1851428083) {
         var8 = 1557793164;
         if (!(var1 instanceof C102.Load)) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -422556574) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -422556574) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1229052834);

            throw new IOException("double");
         }

         var8 = 667875974;
         boolean var3 = true;
         this.reset = var3;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1048040497) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1048040497) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1182504169 ^ var8)) {
            int var10000 = 146147852 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1851428083 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (623772739 ^ var8)) {
               var10000 = 1628656133 ^ var8;
               throw new IllegalAccessException();
            }
         }
      }
   }

   private String m1339() {
      int var90 = 458750955;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -624959656) {
         label840: {
            label749: {
               label748: {
                  label841: {
                     label745: {
                        label842: {
                           label742: {
                              label741: {
                                 label740: {
                                    label739: {
                                       label772: {
                                          byte var4;
                                          var90 = 1107856033;
                                          String var3 = this.f1552.getMode();
                                          var4 = -1;
                                          int var11 = var3.hashCode();
                                          label737:
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11 ^ var90)) {
                                             case 29940459:
                                                var90 = 457226366;
                                                String var85 = zknnebjndu(m1356(), m1344(), var90);
                                                if (var3.equals(var85)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -637156368) {
                                                      break label748;
                                                   }

                                                   var90 = 426034604;
                                                   var4 = 0;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -886690464) {
                                                      break label772;
                                                   }

                                                   var90 = m1369(var90, 1498491870);

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 208158153) {
                                                         throw null;
                                                      }

                                                      throw new IOException();
                                                   } catch (IOException var97) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                         case 28275602:
                                                            var90 = 677956827 ^ var90;
                                                            break;
                                                         case 2108425283:
                                                            var90 = 132686369 ^ var90;
                                                            break;
                                                         default:
                                                            throw new IOException("Error in hash");
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1122571595) {
                                                      break label749;
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                         case 171187066:
                                                            var90 ^= 996261654;
                                                            break label737;
                                                         case 198709820:
                                                         default:
                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1690883686) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (251022774 ^ var90)) {
                                                                  int var10000 = 619399491 ^ var90;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 28275602
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (214747657 ^ var90)) {
                                                                     var10000 = 1882387579 ^ var90;
                                                                     throw new RuntimeException("double");
                                                                  }
                                                               }
                                                            }
                                                         case 486278852:
                                                            break;
                                                         case 1929292203:
                                                            break label737;
                                                      }
                                                   }
                                                } else {
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                         case 80576052:
                                                            var90 = 1396481471;
                                                         case 1738926388:
                                                            break label737;
                                                         case 1773600014:
                                                            break;
                                                         case 1851407393:
                                                         default:
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1852231037) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1408278712);

                                                            throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             case 223714600:
                                                var90 = m1369(var90, 1808524317);
                                                String var2 = zknnebjndu(m1361(), m1344(), var90);
                                                if (var3.equals(var2) != (700673724 ^ var90)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1310422497) {
                                                      break label842;
                                                   }

                                                   var90 ^= 833446403;
                                                   var4 = (byte)(409865406 ^ var90);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1016044040) {
                                                      break label841;
                                                   }

                                                   var90 ^= 1263702272;
                                                } else {
                                                   var90 ^= 2063594243;
                                                }
                                                break;
                                             default:
                                                label722:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                      case 157163313:
                                                         break;
                                                      case 267439775:
                                                         var90 = 1396481471;
                                                         break label722;
                                                      case 1533361471:
                                                      default:
                                                         break label772;
                                                      case 1595989682:
                                                         break label722;
                                                   }
                                                }
                                          }

                                          label688:
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4 ^ var90)) {
                                             case 21308060:
                                                byte var6;
                                                var90 = m1369(var90, 1028842943);
                                                String var5 = this.f1555.getMode();
                                                var6 = (byte)(-1852733441 ^ var90);
                                                int var21 = var5.hashCode();
                                                label714:
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21 ^ var90)) {
                                                   case 5550608:
                                                      var90 ^= 1180925274;
                                                      String var68 = zknnebjndu(m1366(), m1344(), var90);
                                                      if (var5.equals(var68) != (671941978 ^ var90)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1080568529) {
                                                            break label740;
                                                         }

                                                         var90 = 1441215938 ^ var90;
                                                         var6 = (byte)(2112499866 ^ var90);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -279870269) {
                                                            break label741;
                                                         }

                                                         var90 = 1545369963 ^ var90;

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 30215856) {
                                                               throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var96) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                               case -1690883686:
                                                                  var90 = m1369(var90, 1733589794);
                                                                  break;
                                                               case 263344025:
                                                                  var90 = m1369(var90, 365221858);
                                                                  break;
                                                               default:
                                                                  throw new IllegalAccessException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1584074615) {
                                                            break label688;
                                                         }

                                                         var90 = m1369(var90, 1174517825);
                                                      } else {
                                                         var90 ^= 1514021642;
                                                      }
                                                      break;
                                                   case 46616839:
                                                      var90 = m1369(var90, 1512755052);
                                                      String var69 = zknnebjndu(m1354(), m1344(), var90);
                                                      if (var5.equals(var69) != (876918636 ^ var90)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1574585503) {
                                                            break label742;
                                                         }

                                                         var90 = 520568165 ^ var90;
                                                         var6 = (byte)(725846536 ^ var90);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1511805001) {
                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 2108425283) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (392968140 ^ var90)) {
                                                                  int var136 = 561698341 ^ var90;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1511805001
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (326347115 ^ var90)) {
                                                                     var136 = 1822884832 ^ var90;
                                                                     throw new RuntimeException("double");
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                               case 64155698:
                                                                  var90 ^= 1009622630;
                                                               case 1401237402:
                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 224743673) {
                                                                        throw null;
                                                                     }

                                                                     throw new RuntimeException();
                                                                  } catch (RuntimeException var94) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                                        case -1150246024:
                                                                           var90 = m1369(var90, 1448977398);
                                                                           break;
                                                                        case -83666414:
                                                                           var90 = m1369(var90, 508812507);
                                                                           break;
                                                                        default:
                                                                           throw new RuntimeException("Error in hash");
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 161332426) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 161332426) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (767622873 ^ var90));

                                                                        int var135 = 831036809 ^ var90;
                                                                        throw new IOException("double");
                                                                     }

                                                                     var90 = m1369(var90, 855675337);
                                                                     break label714;
                                                                  }
                                                               case 547310344:
                                                                  break;
                                                               case 646635631:
                                                               default:
                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -656904349) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (481185045 ^ var90)) {
                                                                        int var133 = 629898572 ^ var90;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -377739589
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (500563109 ^ var90)) {
                                                                           var133 = 268608964 ^ var90;
                                                                           throw new IOException("double");
                                                                        }
                                                                     }
                                                                  }
                                                            }
                                                         }
                                                      } else {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                               case 88413989:
                                                                  var90 ^= 1182241084;
                                                                  break label714;
                                                               case 509456018:
                                                                  break;
                                                               case 1215469573:
                                                               default:
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1823431368) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1734112639 ^ var90));

                                                                  int var142 = 1117898563 ^ var90;
                                                                  throw new IllegalAccessException("double");
                                                               case 1468490193:
                                                                  break label714;
                                                            }
                                                         }
                                                      }
                                                   case 95288999:
                                                      label705:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                            case 100034286:
                                                               var90 ^= 1133419368;
                                                               break label705;
                                                            case 718230031:
                                                               break;
                                                            case 759678923:
                                                            default:
                                                               break label740;
                                                            case 911054407:
                                                               break label705;
                                                         }
                                                      }

                                                      String var70 = zknnebjndu(m1363(), m1344(), var90);
                                                      if (var5.equals(var70) != (769713000 ^ var90)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1862736705) {
                                                            break label842;
                                                         }

                                                         var90 ^= 2090227874;
                                                         var6 = (byte)(1366735818 ^ var90);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1951015342) {
                                                            break label688;
                                                         }

                                                         label696:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                               case 232151713:
                                                                  var90 ^= 718410879;
                                                                  break label696;
                                                               case 745626164:
                                                                  break;
                                                               case 928475988:
                                                                  break label696;
                                                               case 1164172613:
                                                               default:
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1581642816) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1194883399 ^ var90));

                                                                  int var128 = 1788346872 ^ var90;
                                                                  throw new IllegalAccessException("double");
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 261058506) {
                                                               throw null;
                                                            }

                                                            throw new RuntimeException();
                                                         } catch (RuntimeException var95) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                               case -584745557:
                                                                  var90 = m1369(var90, 742291333);
                                                                  break;
                                                               case 1090243072:
                                                                  var90 ^= 1602593136;
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1126776446) {
                                                            break label740;
                                                         }

                                                         var90 = m1369(var90, 631897696);
                                                      } else {
                                                         var90 ^= 1607714104;
                                                      }
                                                      break;
                                                   case 249090587:
                                                      var90 = m1369(var90, 1353814455);
                                                      String var71 = zknnebjndu(m1355(), m1344(), var90);
                                                      if (var5.equals(var71) != (1054861751 ^ var90)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -151040583) {
                                                            break label739;
                                                         }

                                                         var90 ^= 1622414250;
                                                         var6 = (byte)(1584134686 ^ var90);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -211824406) {
                                                            break label745;
                                                         }

                                                         var90 ^= 744021069;
                                                      } else {
                                                         var90 ^= 1290588135;
                                                      }
                                                      break;
                                                   default:
                                                      var90 ^= 475881040;
                                                }

                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6 ^ var90)) {
                                                   case 222521352:
                                                      var90 = m1369(var90, 2047318889);
                                                      return zknnebjndu(m1364(), m1344(), var90);
                                                   case 222521357:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                            case 222521352:
                                                               var90 ^= 2063888010;
                                                               return zknnebjndu(m1367(), m1344(), var90);
                                                            case 264832892:
                                                            default:
                                                               break label739;
                                                            case 812462518:
                                                               return zknnebjndu(m1367(), m1344(), var90);
                                                            case 1544143928:
                                                         }
                                                      }
                                                   case 222521359:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                            case 222521352:
                                                               var90 ^= 1497425836;
                                                            case 2782500:
                                                               return zknnebjndu(m1368(), m1344(), var90);
                                                            case 637732322:
                                                            default:
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -391888502) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (462751800 ^ var90));

                                                               int var156 = 1061105580 ^ var90;
                                                               throw new RuntimeException("double");
                                                            case 771864106:
                                                         }
                                                      }
                                                   case 222521459:
                                                      var90 = m1369(var90, 791129697);
                                                      return zknnebjndu(m1365(), m1344(), var90);
                                                   default:
                                                      var90 = 777394709 ^ var90;
                                                      return zknnebjndu(m1352(), m1344(), var90);
                                                }
                                             case 21308062:
                                                var90 = m1369(var90, 175600182);
                                                String var86 = this.f1553.getMode();
                                                byte var87 = (byte)(-1498148746 ^ var90);
                                                int var45 = var86.hashCode();
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45 ^ var90)) {
                                                   case 66356321:
                                                      label662:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                            case 218331474:
                                                               var90 ^= 1961691229;
                                                               break label662;
                                                            case 477738010:
                                                               break;
                                                            case 1364215874:
                                                               break label662;
                                                            case 1697784124:
                                                            default:
                                                               break label742;
                                                         }
                                                      }

                                                      String var83 = zknnebjndu(m1353(), m1344(), var90);
                                                      if (var86.equals(var83) != (765913044 ^ var90)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1832337057) {
                                                            break label748;
                                                         }

                                                         var90 = 2136493478 ^ var90;
                                                         var87 = (byte)(1392421488 ^ var90);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1745529966) {
                                                            break label741;
                                                         }

                                                         var90 = 1600864555 ^ var90;
                                                      } else {
                                                         var90 ^= 540216461;
                                                      }
                                                      break;
                                                   case 141537976:
                                                      label669:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                            case 218331474:
                                                               var90 ^= 965526964;
                                                               break label669;
                                                            case 241757128:
                                                            default:
                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 263344025) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1778815390 ^ var90)) {
                                                                     int var118 = 736431416 ^ var90;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1090243072
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1554398108 ^ var90)) {
                                                                        var118 = 285655274 ^ var90;
                                                                        throw new IOException("double");
                                                                     }
                                                                  }
                                                               }
                                                            case 1338296659:
                                                               break;
                                                            case 1873307304:
                                                               break label669;
                                                         }
                                                      }

                                                      String var84 = zknnebjndu(m1358(), m1344(), var90);
                                                      if (var86.equals(var84) != (1623665213 ^ var90)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 104419819) {
                                                            break label842;
                                                         }

                                                         var90 = 934455247 ^ var90;
                                                         var87 = (byte)(1467321843 ^ var90);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1146327150) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1146327150) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1094867013 ^ var90));

                                                            int var120 = 1610012483 ^ var90;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         var90 = 1960928371 ^ var90;

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 82880509) {
                                                               throw null;
                                                            }

                                                            throw new RuntimeException();
                                                         } catch (RuntimeException var92) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                               case -1586402223:
                                                                  var90 = 308589843 ^ var90;
                                                                  break;
                                                               case 480726025:
                                                                  var90 = 98464024 ^ var90;
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 844416201) {
                                                            break label748;
                                                         }

                                                         var90 ^= 736064448;
                                                      } else {
                                                         var90 ^= 1834140004;
                                                      }
                                                      break;
                                                   case 222437144:
                                                      var90 ^= 461152238;
                                                      String var72 = zknnebjndu(m1359(), m1344(), var90);
                                                      if (var86.equals(var72) != (1110929511 ^ var90)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 297501498) {
                                                            break label688;
                                                         }

                                                         var90 ^= 1340178289;
                                                         var87 = (byte)(232132374 ^ var90);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1857058992) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1857058992) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (402649545 ^ var90));

                                                            int var117 = 1849517879 ^ var90;
                                                            throw new RuntimeException("double");
                                                         }

                                                         label676:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                               case 181317868:
                                                                  var90 ^= 1922647955;
                                                                  break label676;
                                                               case 378757190:
                                                               default:
                                                                  break label749;
                                                               case 859718946:
                                                                  break label676;
                                                               case 1773314970:
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 111797198) {
                                                               throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var93) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                               case -92650453:
                                                                  var90 = m1369(var90, 1763657976);
                                                                  break;
                                                               case 535866074:
                                                                  var90 = m1369(var90, 1437472038);
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1300233240) {
                                                            break label841;
                                                         }

                                                         var90 ^= 465955620;
                                                      } else {
                                                         var90 = m1369(var90, 1336056638);
                                                      }
                                                      break;
                                                   default:
                                                      label685:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                            case 218331474:
                                                               var90 ^= 1423836368;
                                                               break label685;
                                                            case 459976114:
                                                            default:
                                                               break label841;
                                                            case 880595848:
                                                               break label685;
                                                            case 1960050835:
                                                         }
                                                      }
                                                }

                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var87 ^ var90)) {
                                                   case 173176213:
                                                      var90 = 1964936190 ^ var90;
                                                      return zknnebjndu(m1357(), m1344(), var90);
                                                   case 173177449:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                            case 173177449:
                                                               var90 ^= 747848246;
                                                            case 209544336:
                                                               break label840;
                                                            case 1028473906:
                                                            default:
                                                               break label745;
                                                            case 1539758327:
                                                         }
                                                      }
                                                   case 173177455:
                                                      var90 = 1891266446 ^ var90;
                                                      StringBuilder var55 = new StringBuilder();
                                                      String var78 = zknnebjndu(m1362(), m1344(), var90);
                                                      StringBuilder var56 = var55.append(var78);
                                                      String var82 = this.f1554.getMode().toLowerCase();
                                                      return var56.append(var82).toString();
                                                   default:
                                                      var90 = m1369(var90, 916270857);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -666492287) {
                                                         var90 = m1369(var90, 1075038652);

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 243536354) {
                                                               throw null;
                                                            }

                                                            throw new RuntimeException();
                                                         } catch (RuntimeException var91) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                               case -656904349:
                                                                  var90 = 322269265 ^ var90;
                                                                  break;
                                                               case 1581642816:
                                                                  var90 = m1369(var90, 1676067637);
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1098116587) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1098116587) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (674219830 ^ var90));

                                                               int var125 = 2054228818 ^ var90;
                                                               throw new IOException("double");
                                                            }

                                                            var90 = m1369(var90, 877347320);
                                                            return zknnebjndu(m1352(), m1344(), var90);
                                                         }
                                                      }
                                                      break label739;
                                                }
                                             default:
                                                var90 = m1369(var90, 257532410);
                                                return zknnebjndu(m1352(), m1344(), var90);
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1101392328) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (695683799 ^ var90)) {
                                             int var143 = 1464381954 ^ var90;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 297501498
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (946080374 ^ var90)) {
                                                var143 = 1572643826 ^ var90;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -1584074615
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (2047222625 ^ var90)) {
                                                   var143 = 1945753816 ^ var90;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 480726025
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1378143339 ^ var90)) {
                                                      var143 = 1616879194 ^ var90;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -1951015342
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (130156674 ^ var90)) {
                                                         var143 = 1211213556 ^ var90;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -92650453
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (953783515 ^ var90)) {
                                                            var143 = 670175412 ^ var90;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -886690464
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (617771410 ^ var90)) {
                                                               var143 = 2126668753 ^ var90;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -83666414
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (2053529530 ^ var90)) {
                                                                  var143 = 923470679 ^ var90;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -483794390
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1352744666 ^ var90)) {
                                                                     var143 = 1700452251 ^ var90;
                                                                     throw new RuntimeException();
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
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1150246024) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (2038143203 ^ var90)) {
                                          int var157 = 493295072 ^ var90;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 137710457
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1227657085 ^ var90)) {
                                             var157 = 699354535 ^ var90;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -151040583
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1115218841 ^ var90)) {
                                                var157 = 708299056 ^ var90;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -666492287
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (496726106 ^ var90)) {
                                                   var157 = 1255236279 ^ var90;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 272913674
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1161280740 ^ var90)) {
                                                      var157 = 1041369265 ^ var90;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1080568529) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (701138714 ^ var90)) {
                                       int var154 = 1927742252 ^ var90;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -1126776446
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1547006513 ^ var90)) {
                                          var154 = 1660413112 ^ var90;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -279870269) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1342424545 ^ var90)) {
                                    int var152 = 2104985167 ^ var90;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -1745529966
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1597670105 ^ var90)) {
                                       var152 = 1790253908 ^ var90;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1713050118) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1830259856 ^ var90)) {
                                 int var138 = 253024956 ^ var90;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -1000667845
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (2135713505 ^ var90)) {
                                    var138 = 1027184503 ^ var90;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -1574585503
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1265566372 ^ var90)) {
                                       var138 = 1905471746 ^ var90;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -584745557
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1589189109 ^ var90)) {
                                          var138 = 1400327081 ^ var90;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1586402223) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1687668587 ^ var90)) {
                              int var129 = 1458947299 ^ var90;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1862736705 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1023584073 ^ var90)) {
                                 var129 = 1550129525 ^ var90;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1310422497 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1097345602 ^ var90)
                                    )
                                  {
                                    var129 = 401438922 ^ var90;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 104419819
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (895554110 ^ var90)) {
                                       var129 = 583953695 ^ var90;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -211824406) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (677937977 ^ var90)) {
                           int var126 = 2072550002 ^ var90;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -899711926 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1603512234 ^ var90)) {
                              var126 = 2023795569 ^ var90;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1300233240) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1317868963 ^ var90)) {
                        int var115 = 781475729 ^ var90;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -1016044040 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (26300381 ^ var90)) {
                           var115 = 1474133196 ^ var90;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 535866074) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1694838081 ^ var90)) {
                     int var121 = 1088260472 ^ var90;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 844416201 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1215479918 ^ var90)) {
                        var121 = 1598215818 ^ var90;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -637156368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1050006281 ^ var90)) {
                           var121 = 337748072 ^ var90;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1832337057 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (2034640508 ^ var90)) {
                              var121 = 1725572105 ^ var90;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1122571595) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1280898960 ^ var90));

            int var114 = 976699620 ^ var90;
            throw new IOException("double");
         }

         StringBuilder var51 = new StringBuilder();
         String var73 = zknnebjndu(m1360(), m1344(), var90);
         StringBuilder var52 = var51.append(var73);
         String var77 = this.f1554.getMode().toLowerCase();
         return var52.append(var77).toString();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -624959656) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 115920757);

         throw new IOException("double");
      }
   }

   static {
      f1560[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1560[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-6601548541429224959L).nextInt();
      f1558 = 1126633095 ^ var3;
   }

   public static String zknnebjndu(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1344() {
      return new byte[]{
         19,
         78,
         15,
         59,
         106,
         55,
         104,
         29,
         4,
         60,
         55,
         2,
         67,
         103,
         88,
         89,
         33,
         76,
         28,
         84,
         37,
         11,
         105,
         10,
         14,
         93,
         82,
         28,
         59,
         77,
         60,
         116,
         45,
         27,
         114,
         13,
         39,
         86,
         112,
         64,
         94,
         87,
         87,
         83,
         62
      };
   }

   private static byte[] m1345() {
      return new byte[]{-37, -122, 59, 73, 82, 96, 89, 74, 49, 125, 0, 87, 115, 45, 106, 27};
   }

   private static byte[] m1346() {
      return new byte[]{-36, -126, 58, 95, 88, 101, 88, 93, 54, 123, 6, 80, 118, 34, 106, 19};
   }

   private static byte[] m1347() {
      return new byte[]{-40, -124, 56, 80, 92, 100, 92, 81, 49, 126, 0, 91, 117, 45, 108, 31};
   }

   private static byte[] m1348() {
      return new byte[]{-36, -123, 58, 77, 83, 118, 90, 92, 50, 101, 6, 68};
   }

   private static byte[] m1349() {
      return new byte[]{
         -36,
         -123,
         58,
         92,
         83,
         108,
         90,
         71,
         50,
         121,
         6,
         22,
         118,
         57,
         97,
         5,
         19,
         27,
         42,
         23,
         20,
         83,
         92,
         92,
         55,
         78,
         96,
         64,
         13,
         21,
         13,
         44,
         24,
         81,
         75,
         30,
         21,
         18,
         70,
         25,
         111,
         17,
         98,
         11,
         7,
         83,
         124,
         28,
         13,
         51,
         6,
         50,
         40,
         23,
         5,
         76,
         48,
         9,
         81,
         30,
         104,
         124,
         121,
         87,
         109,
         115,
         57,
         54,
         60,
         24,
         108,
         21,
         41,
         109,
         116,
         125,
         70,
         104,
         45,
         33,
         60,
         97,
         99,
         48,
         121,
         67
      };
   }

   private static byte[] m1350() {
      return new byte[]{-36, -123, 60, 90, 91, 115, 91, 78, 51, 105, 6, 83, 112, 38, 105, 27};
   }

   private static byte[] m1351() {
      return new byte[]{-36, -123, 60, 79, 91, 105, 91, 88, 51, 100, 6, 82, 112, 117, 105, 28, 18, 29, 43, 16, 20, 88, 90, 93, 63, 24, 97, 13};
   }

   private static byte[] m1352() {
      return new byte[]{-36, -124, 58, 36, 91, 104};
   }

   private static byte[] m1353() {
      return new byte[]{-38, -121, 58, 80, 91, 101, 88, 71, 48, 96, 1, 82, 122, 50};
   }

   private static byte[] m1354() {
      return new byte[]{-43, -122, 57, 70, 91, 96, 94, 91, 50, 102, 0, 88, 122, 51, 96, 28};
   }

   private static byte[] m1355() {
      return new byte[]{-36, -127, 58, 94, 82, 116, 89, 75, 49, 105, 6, 65};
   }

   private static byte[] m1356() {
      return new byte[]{-39, -124, 56, 90, 88, 106, 91, 82, 50, 127, 2, 84, 113, 39, 110, 25};
   }

   private static byte[] m1357() {
      return new byte[]{
         -33,
         -127,
         61,
         38,
         94,
         119,
         88,
         64,
         50,
         106,
         5,
         75,
         113,
         117,
         108,
         27,
         17,
         28,
         42,
         13,
         23,
         80,
         91,
         93,
         58,
         9,
         98,
         114,
         13,
         20,
         14,
         43,
         31,
         91,
         70,
         80,
         23,
         6,
         70,
         27
      };
   }

   private static byte[] m1358() {
      return new byte[]{-36, -121, 61, 76, 92, 110, 93, 90, 53, 109, 6, 88, 113, 49, 110, 28};
   }

   private static byte[] m1359() {
      return new byte[]{-36, -128, 62, 88, 83, 106, 81, 68, 53, 98};
   }

   private static byte[] m1360() {
      return new byte[]{-40, -124, 59, 36, 82, 115, 95, 64, 61, 104, 2, 79, 115, 127, 108, 29, 16, 26, 41, 13, 17, 84, 81, 97};
   }

   private static byte[] m1361() {
      return new byte[]{-38, -127, 63, 79, 93, 97, 95, 75, 48, 124, 7, 83, 117, 34, 107, 29};
   }

   private static byte[] m1362() {
      return new byte[]{-33, -128, 63, 36, 88, 113, 94, 64, 61, 100, 5, 74, 115, 119, 106, 27, 23, 24, 37, 12, 23, 87, 89, 73, 60, 52};
   }

   private static byte[] m1363() {
      return new byte[]{-38, -121, 54, 95, 91, 107, 88, 65, 52, 100};
   }

   private static byte[] m1364() {
      return new byte[]{
         -36,
         -126,
         56,
         34,
         93,
         115,
         88,
         69,
         53,
         108,
         4,
         76,
         117,
         112,
         108,
         11,
         21,
         24,
         45,
         3,
         18,
         74,
         94,
         95,
         62,
         27,
         99,
         94,
         8,
         37,
         10,
         38,
         25,
         66,
         70,
         91,
         22,
         13,
         71,
         2,
         105,
         60,
         103,
         8,
         15,
         76,
         125,
         93
      };
   }

   private static byte[] m1365() {
      return new byte[]{
         -36,
         -124,
         57,
         37,
         92,
         117,
         94,
         71,
         51,
         110,
         6,
         78,
         117,
         118,
         110,
         9,
         23,
         31,
         43,
         3,
         20,
         73,
         95,
         90,
         56,
         29,
         100,
         89,
         12,
         33,
         13,
         39,
         27,
         69,
         68,
         74,
         17,
         18,
         71,
         44,
         111,
         4,
         97,
         13,
         8,
         84,
         120,
         75
      };
   }

   private static byte[] m1366() {
      return new byte[]{-37, -122, 62, 86, 94, 116, 81, 67, 60, 122, 0, 95, 122, 54, 105, 19};
   }

   private static byte[] m1367() {
      return new byte[]{
         -36,
         -124,
         59,
         34,
         91,
         127,
         88,
         70,
         48,
         108,
         2,
         79,
         117,
         118,
         96,
         11,
         22,
         29,
         45,
         5,
         17,
         74,
         88,
         83,
         62,
         24,
         102,
         94,
         14,
         38,
         10,
         35,
         21,
         68,
         69,
         76,
         22,
         17,
         68,
         41,
         111,
         27,
         103,
         12,
         10,
         80,
         123,
         94,
         13,
         62
      };
   }

   private static byte[] m1368() {
      return new byte[]{
         -38,
         -125,
         54,
         36,
         90,
         113,
         93,
         73,
         60,
         106,
         5,
         66,
         115,
         119,
         110,
         14,
         25,
         17,
         43,
         2,
         28,
         76,
         89,
         93,
         59,
         23,
         106,
         88,
         9,
         43,
         12,
         33,
         27,
         71,
         74,
         82,
         16,
         12,
         73,
         4,
         110,
         62,
         98,
         31,
         6,
         83,
         124,
         89
      };
   }

   private static int m1369(int var0, int var1) {
      return var1 ^ var0;
   }
}
