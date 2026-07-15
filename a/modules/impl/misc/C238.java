package a.modules.impl.misc;

import java.awt.Color;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.apache.commons.lang3.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C238 extends C72 {
   private final C60 f1362;
   private final C466 f1363;
   private final C148 f1364;
   private final String[] f1365;
   private long f1366;
   private long f1367;
   private String f1368;
   private C296 f1369;
   private static int f1370;
   private transient int f1371;
   private static byte[] f1372 = m1146();
   private static String[] f1373 = new String[15];

   public C238() {
      int var47 = 1419059979;
      C16 var3 = C16.MISC;
      super("AutoAuthenticate", var3, "Auto login/register on cracked servers");
      m1153(var47, 226962975);
      var47 = 1494355220;
      this.f1371 = 1620507428 ^ f1370;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
            case 210935876:
               var47 = 1568579578;
            case 1167464877:
               var47 = 298881975 ^ var47;
               C60 var18 = new C60("Delay", 2000.0, 5000.0, 0.0, 100.0);
               this.f1362 = var18;
               var47 = 316298137 ^ var47;
               C466 var19 = new C466("Password", "dog123");
               this.f1363 = var19;
               var47 = 97827471 ^ var47;
               C74 var20 = new C74(500, 1.0);
               this.f1364 = var20;
               var47 = 1456542839 ^ var47;
               String[] var22 = new String[]{"password", "pass", "contrasena", "contraseña"};
               this.f1365 = var22;
               var47 = 640703732 ^ var47;
               C41[] var24 = new C41[2];
               C60 var42 = this.f1362;
               var24[0] = var42;
               C466 var44 = this.f1363;
               var24[1] = var44;
               this.addSettings(var24);
               int var10000 = 895429131 ^ var47;
               return;
            case 859215212:
               break;
            case 1406793685:
            default:
               throw new RuntimeException();
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var19 = 1683841381;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 585829163) {
         var19 = 171990021;
         long var6 = this.f1366;
         long var4 = System.currentTimeMillis();
         if (var6 >= var4) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1375920168) {
            var19 = 790555321;
            if (this.f1368 == null) {
               m1153(var19, 1617344512);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2029475273) {
               var19 = 1034269714;
               C148 var12 = this.f1364;
               C155 var3 = C155.BACKWARDS;
               var12.setDirection(var3);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -315776879) {
                  var19 = 806283370;
                  C129.send(this.f1368);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -2139667631) {
                     var19 = 2143844998;
                     this.m1145();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -29109197) {
                        return;
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -2139667631) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1870149706 ^ var19)) {
            int var10000 = 430303545 ^ var19;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -315776879 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1802275177 ^ var19)) {
               var10000 = 450981047 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1375920168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (49103466 ^ var19)) {
                  var10000 = 408678162 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 585829163 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (681948561 ^ var19)) {
                     var10000 = 1484590113 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2076349898 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1294806843 ^ var19)) {
                        var10000 = 1581741924 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -29109197 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1127073905 ^ var19)) {
                           var10000 = 958713687 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2029475273 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (104005351 ^ var19)) {
                              var10000 = 603939357 ^ var19;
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

   @Override
   public void onChatReceivedEvent(C236 var1) {
      int var51 = 1440366687;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1361968390) {
         var51 = 769928496;
         String var4 = var1.message.getUnformattedText();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1864460673) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1864460673) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 328666869);

            throw new IllegalAccessException("double");
         }

         var51 = 1583419957;
         String var5 = this.f1363.getString();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -217542230) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -217542230) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 894103422);

            throw new RuntimeException("double");
         }

         var51 = 34279392;
         int var6 = this.m1143(var4);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 274235136) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 274235136) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 845698198);

            throw new IOException("double");
         }

         var51 = 1626758040;
         if (var6 <= 0) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 129162435) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 129162435) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 789567413);

            throw new IOException("double");
         }

         var51 = 263490894;
         String var21 = jtznhmnlzz(m1147(), var51);
         if (var4.contains(var21)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 2107927152) {
               var51 = 821219967;
               StringBuilder var27 = new StringBuilder();
               String var37 = jtznhmnlzz(m1149(), var51);
               StringBuilder var28 = var27.append(var37);
               StringBuilder var38 = new StringBuilder();
               StringBuilder var39 = var38.append(var5);
               String var47 = jtznhmnlzz(m1150(), var51);
               String var41 = var39.append(var47).toString();
               String var42 = StringUtils.repeat(var41, var6);
               String var30 = var28.append(var42).toString();
               this.m1144(var30);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2020174855) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2020174855) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 792529036);

                  throw new RuntimeException("double");
               }

               var51 = m1153(var51, 1379702752);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 258982954) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var52) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                     case 292863817:
                        var51 = m1153(var51, 493332585);
                        break;
                     case 376581371:
                        var51 = 1569159711 ^ var51;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -95814655) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -95814655) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1534580405 ^ var51));

                     int var61 = 1275828361 ^ var51;
                     throw new RuntimeException("double");
                  }

                  int var10000 = 1238865562 ^ var51;
                  return;
               }
            }
         } else {
            var51 = m1153(var51, 2029572741);
            String var22 = jtznhmnlzz(m1148(), var51);
            if (var4.contains(var22) == (2001493963 ^ var51)) {
               int var69 = 30602961 ^ var51;
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1167917477) {
               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 376581371) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (501233607 ^ var51)) {
                     int var67 = 374297262 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1167917477 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (2034027972 ^ var51)) {
                        var67 = 31920832 ^ var51;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            var51 = 1076337926 ^ var51;
            StringBuilder var23 = new StringBuilder();
            String var31 = jtznhmnlzz(m1151(), var51);
            StringBuilder var24 = var23.append(var31);
            StringBuilder var32 = new StringBuilder();
            StringBuilder var33 = var32.append(var5);
            String var44 = jtznhmnlzz(m1152(), var51);
            String var35 = var33.append(var44).toString();
            String var36 = StringUtils.repeat(var35, var6);
            String var26 = var24.append(var36).toString();
            this.m1144(var26);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1151461783) {
               int var66 = 1106602967 ^ var51;
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1151461783) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1243814280 ^ var51)) {
            int var62 = 1869682191 ^ var51;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1258993453 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1245580953 ^ var51)) {
               var62 = 482727471 ^ var51;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 2107927152 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (707605655 ^ var51)) {
                  var62 = 1648438722 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1361968390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (711972854 ^ var51)) {
                     var62 = 1083589680 ^ var51;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      int var156;
      label373: {
         label372: {
            label371: {
               label370: {
                  var156 = 1041973722;
                  label369:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == -254144815) {
                     label379: {
                        var156 = 1759969160;
                        long var22 = this.f1366;
                        long var4 = System.currentTimeMillis();
                        if (var22 > var4) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1194851395) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1791219677) {
                                 }
                              } while (
                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1489020412
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1194851395
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 395850117
                              );

                              throw new RuntimeException("double");
                           }

                           var156 = 26206183;
                           if (this.f1368 != null) {
                              var156 = 1134373502;
                              break label379;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 209649464) {
                              break label369;
                           }

                           var156 = 1982810119;
                        } else {
                           label365:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var156)) {
                                 case 188737521:
                                    var156 = 1982810119;
                                 case 940747750:
                                    break label365;
                                 case 1214242609:
                                    break;
                                 case 1761060788:
                                 default:
                                    break label370;
                              }
                           }
                        }

                        if (this.f1364.isDone() != (1982810119 ^ var156)) {
                           m1153(var156, 76074243);
                           return;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1317388229) {
                           break label370;
                        }

                        var156 = 900883065 ^ var156;
                     }

                     if (this.f1369 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 485053426) {
                           break label373;
                        }

                        var156 = 1794292309 ^ var156;
                        C342 var88 = C359.INSTANCE.getModuleCollection();
                        C296 var90 = var88.getModule(C296.class);
                        this.f1369 = var90;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1266450777) {
                           break label369;
                        }

                        var156 = 827628012 ^ var156;
                     } else {
                        var156 = 1537614777 ^ var156;
                     }

                     Minecraft var112 = mc;
                     ScaledResolution var33 = new ScaledResolution(var112);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1042788808) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1042788808) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (1327070221 ^ var156));

                        int var196 = 1351974204 ^ var156;
                        throw new IOException("double");
                     }

                     var156 = 596470226 ^ var156;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -575471447) {
                        break label371;
                     }

                     var156 = 1157094676 ^ var156;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -99751925) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -99751925) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (781159695 ^ var156));

                        int var193 = 1876536522 ^ var156;
                        throw new IOException("double");
                     }

                     var156 = 1731032338 ^ var156;
                     float var14 = 60.0F;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1016708968) {
                        break label372;
                     }

                     var156 = 743574468 ^ var156;
                     long var39 = this.f1366;
                     float var42;
                     long var199;
                     if (((var199 = var39 - 0L) == 0L ? 0 : (var199 < 0L ? -1 : 1)) == (876528599 ^ var156)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1577705799) {
                           break label369;
                        }

                        var156 ^= 1876016434;
                        var42 = 1.0F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -545523926) {
                           break label369;
                        }

                        label338:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var156)) {
                              case 35675700:
                                 var156 ^= 648502415;
                              case 483250159:
                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var156) != 45858789) {
                                       throw null;
                                    }

                                    throw new IOException();
                                 } catch (IOException var154) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var156)) {
                                       case -364833965:
                                          var156 = 1964949095 ^ var156;
                                          break;
                                       case -303607064:
                                          var156 = 367687248 ^ var156;
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1119150184) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1119150184) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (353197705 ^ var156));

                                       int var10000 = 734765312 ^ var156;
                                       throw new IOException("double");
                                    }

                                    var156 = 63970783 ^ var156;
                                    break label338;
                                 }
                              case 1086577329:
                                 break;
                              case 1892872304:
                              default:
                                 break label371;
                           }
                        }
                     } else {
                        var156 = 872926503 ^ var156;
                        long var83 = System.currentTimeMillis();
                        long var123 = this.f1367;
                        float var87 = (float)(var83 - var123);
                        long var106 = this.f1366;
                        long var125 = this.f1367;
                        float var110 = (float)(var106 - var125);
                        var42 = var87 / var110;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 29915008) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 29915008) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (1237512942 ^ var156));

                           int var190 = 440522609 ^ var156;
                           throw new RuntimeException("double");
                        }

                        var156 = 197103394 ^ var156;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == 1546915472) {
                        var156 = 996333706 ^ var156;
                        float var16 = this.f1364.getOutput().floatValue();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -2027763007) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -2027763007) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (521134262 ^ var156));

                           int var189 = 1259239734 ^ var156;
                           throw new IllegalAccessException("double");
                        }

                        var156 = 846738482 ^ var156;
                        float var49 = var33.getScaledWidth();
                        float var50 = var49 / 2.0F;
                        float var51 = var50 / var16;
                        float var17 = var51 - var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 350448464) {
                           break label373;
                        }

                        var156 = 256910744 ^ var156;
                        float var55 = var33.getScaledHeight();
                        float var56 = var55 / 2.0F;
                        float var18 = var56 + 30.0F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1851934608) {
                           break label372;
                        }

                        var156 = 1900647974 ^ var156;
                        float var60 = var33.getScaledHeight();
                        float var61 = var60 / 2.0F;
                        float var62 = var61 + 30.0F;
                        float var63 = var62 / var16;
                        float var19 = var63 + 5.0F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -466684253) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -466684253) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (813604850 ^ var156));

                           int var185 = 982391749 ^ var156;
                           throw new RuntimeException("double");
                        }

                        var156 = 1308844783 ^ var156;
                        float var67 = var33.getScaledWidth();
                        float var20 = var67 / 2.0F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1808408103) {
                           break label373;
                        }

                        var156 = 1961030295 ^ var156;
                        float var149 = var18 / var16;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 857896290) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 857896290) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (1169807302 ^ var156));

                           int var184 = 1316170069 ^ var156;
                           throw new RuntimeException("double");
                        }

                        var156 = 197291122 ^ var156;
                        float var150 = var20 / var16;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1831933682) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1831933682) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (1942265959 ^ var156));

                           int var183 = 1692790061 ^ var156;
                           throw new IOException("double");
                        }

                        var156 = 151012614 ^ var156;
                        GlStateManager.pushMatrix();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 624115394) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 624115394) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (1568850647 ^ var156));

                           int var182 = 1870608287 ^ var156;
                           throw new IOException("double");
                        }

                        var156 = 1317433623 ^ var156;
                        GlStateManager.scale(var16, var16, var16);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1359001208) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 1359001208) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != (403663409 ^ var156));

                           int var181 = 156990587 ^ var156;
                           throw new IllegalAccessException("double");
                        }

                        var156 = 303837419 ^ var156;
                        Color var21 = C296.getClientColors().getFirst();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1042206432) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1042206432) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1330633930 ^ var156)) {
                                 int var179 = 745440336 ^ var156;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == -364833965
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (937374496 ^ var156)) {
                                    var179 = 481776319 ^ var156;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        var156 = 1129931542 ^ var156;
                        double var78 = var17;
                        double var117 = var149;
                        double var128 = var150 + var14;
                        double var138 = var19;
                        int var146 = var21.darker().darker().getRGB();
                        Gui.drawRect(var78, var117, var128, var138, var146);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -617993838) {
                           break label371;
                        }

                        var156 = 1811027885 ^ var156;
                        double var81 = var17;
                        double var120 = var149;
                        float var131 = var150 - var14;
                        float var137 = 120.0F * var42;
                        double var133 = var131 + var137;
                        double var142 = var19;
                        int var148 = var21.getRGB();
                        Gui.drawRect(var81, var120, var133, var142, var148);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -2068146951) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -2068146951) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (806097273 ^ var156)) {
                                 int var177 = 1057411089 ^ var156;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == -303607064
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (628426894 ^ var156)) {
                                    var177 = 1927283854 ^ var156;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        var156 = 1814112161 ^ var156;
                        GlStateManager.popMatrix();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == -441210382) {
                           int var176 = 772927546 ^ var156;
                           return;
                        }
                        break label370;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1577705799) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (693890506 ^ var156)) {
                        int var170 = 783714018 ^ var156;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == -254144815 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (973071053 ^ var156)) {
                           var170 = 114140565 ^ var156;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == 1546915472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (162011026 ^ var156)) {
                              var170 = 538719823 ^ var156;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == -545523926 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1052325927 ^ var156)
                                 )
                               {
                                 var170 = 880271042 ^ var156;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == 1266450777
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (981051775 ^ var156)) {
                                    var170 = 1995248382 ^ var156;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == 209649464
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1673111073 ^ var156)) {
                                       var170 = 453132356 ^ var156;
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1317388229) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1432115330 ^ var156)) {
                     int var197 = 1304296296 ^ var156;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == -441210382 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1435481503 ^ var156)) {
                        var197 = 1515910937 ^ var156;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -617993838) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1627121275 ^ var156)) {
                  int var194 = 155400419 ^ var156;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == -575471447 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1077840705 ^ var156)) {
                     var194 = 2080760075 ^ var156;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != -1016708968) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1069893399 ^ var156)) {
               int var191 = 1904873977 ^ var156;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == 1851934608 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1396192831 ^ var156)) {
                  var191 = 424415387 ^ var156;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) != 350448464) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1721620264 ^ var156)) {
            int var186 = 614114608 ^ var156;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == 485053426 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (551930076 ^ var156)) {
               var186 = 1390621790 ^ var156;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == -1808408103 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var156) == (1757656563 ^ var156)) {
                  var186 = 1900365360 ^ var156;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   @Override
   public void onWorldEvent(C102 var1) {
      int var5 = 548586651;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 93725913) {
         var5 = 652403863;
         this.m1145();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 924263609) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 924263609) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (2002113329 ^ var5)) {
            int var10000 = 1155652994 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1949389759 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1513362342 ^ var5)) {
               var10000 = 675191758 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 93725913 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (778767733 ^ var5)) {
                  var10000 = 1647816451 ^ var5;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      int var5 = 577478794;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 324863057) {
         var5 = 781629740;
         this.m1145();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1958070625) {
            var5 = 282986356;
            super.onEnable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -2031076448) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2031076448) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1489424624 ^ var5)) {
               int var10000 = 1909632180 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 655016441 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (172456482 ^ var5)) {
                  var10000 = 931370877 ^ var5;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1958070625 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (593384489 ^ var5)) {
                     var10000 = 1268667461 ^ var5;
                     throw new IOException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 324863057) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1799438227);

         throw new RuntimeException("double");
      }
   }

   private int m1143(String var1) {
      int var31;
      label134: {
         var31 = 1618687802;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 64600531) {
            var31 = 1274065775;
            int var5 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1602591610) {
               break label134;
            }

            var31 = 1845134646;
            String var26 = var1.toLowerCase();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1876175283) {
               var31 = 475527904;
               String[] var6 = this.f1365;
               int var7 = var6.length;
               int var8 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -490744064) {
                  break label134;
               }

               for (var31 = 1490729201; var8 < var7; var31 = 737472527 ^ var31) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -959068278) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -959068278) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (2104592215 ^ var31));

                     int var39 = 315716610 ^ var31;
                     throw new RuntimeException("double");
                  }

                  var31 = 812178882 ^ var31;
                  String var9 = var6[var8];
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1167272347) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1167272347) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (1184498986 ^ var31));

                     int var38 = 1440333570 ^ var31;
                     throw new IllegalAccessException("double");
                  }

                  var31 = 110954394 ^ var31;
                  int var25 = StringUtils.countMatches(var26, var9);
                  var5 += var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1903891787) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1903891787) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (1186712549 ^ var31));

                     int var37 = 9485234 ^ var31;
                     throw new IOException("double");
                  }

                  var31 = 1026490182 ^ var31;
                  var8 += 1392614894 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1743982726) {
                     break label134;
                  }

                  var31 = 1203311633 ^ var31;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31) != 136683492) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var30) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                        case -1513861136:
                           var31 = 1737933056 ^ var31;
                           break;
                        case 1654583041:
                           var31 = 1602065694 ^ var31;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1720563725) {
                        break label134;
                     }
                  }
               }

               int var40 = 1648118274 ^ var31;
               return var5;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1876175283) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (557541046 ^ var31)) {
               int var10000 = 728969014 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 64600531 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (325136279 ^ var31)) {
                  var10000 = 1435452752 ^ var31;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1513861136) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1158818926 ^ var31)) {
            int var41 = 943536878 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1743982726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (135305123 ^ var31)) {
               var41 = 850188656 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -490744064 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (19572137 ^ var31)) {
                  var41 = 1279240587 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1654583041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (799818918 ^ var31)) {
                     var41 = 658976756 ^ var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1602591610 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1205244222 ^ var31)) {
                        var41 = 434879374 ^ var31;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1720563725 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1325720426 ^ var31)) {
                           var41 = 911197990 ^ var31;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -684222567 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1807006667 ^ var31)) {
                              var41 = 2000222768 ^ var31;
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

   private void m1144(String var1) {
      int var27 = 1016001371;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -461923623) {
         var27 = 1003559867;
         long var6 = System.currentTimeMillis();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -561455655) {
            var27 = 1696683274;
            C148 var9 = this.f1364;
            C155 var4 = C155.FORWARDS;
            var9.setDirection(var4);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 688564307) {
               var27 = 770939835;
               this.f1367 = var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1872551385) {
                  var27 = 1555888998;
                  long var24 = this.f1362.getValue().longValue();
                  long var18 = var6 + var24;
                  this.f1366 = var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -437789902) {
                     var27 = 1428301710;
                     String var21 = var1.trim();
                     this.f1368 = var21;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1458488206) {
                        return;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1458488206) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (410190407 ^ var27)) {
                        int var10000 = 665127503 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -437789902 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (48496901 ^ var27)) {
                           var10000 = 1892067763 ^ var27;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1872551385) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 169397308);

                  throw new RuntimeException("double");
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 688564307) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1155705272);

               throw new IllegalAccessException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -561455655) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1157177651);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -461923623) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 776164713);

         throw new RuntimeException("double");
      }
   }

   private void m1145() {
      int var13 = 997481359;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -610083719) {
         var13 = 568339783;
         C148 var5 = this.f1364;
         C155 var2 = C155.BACKWARDS;
         var5.setDirection(var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 251750969) {
            var13 = 1973524927;
            this.f1366 = 0L;
            this.f1367 = 0L;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1391669765) {
               var13 = 1885170654;
               this.f1368 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -2098503949) {
                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 251750969) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (850464038 ^ var13)) {
               int var10000 = 998008416 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1391669765 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1190518032 ^ var13)) {
                  var10000 = 1270916919 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -2098503949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1715602001 ^ var13)) {
                     var10000 = 560887236 ^ var13;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -610083719) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 2019692782);

         throw new IllegalAccessException("double");
      }
   }

   static {
      f1373[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1373[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1373[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1373[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1373[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1373[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1373[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1373[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1373[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1373[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1373[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1373[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1373[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1373[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1373[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(8449496058004324116L).nextInt();
      f1370 = -652491211 ^ var3;
   }

   public static String jtznhmnlzz(byte[] var0, int var1) {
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
         byte[] var28 = f1372;
         int var35 = f1372.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m1146() {
      return new byte[]{
         57,
         77,
         117,
         57,
         41,
         45,
         123,
         32,
         74,
         93,
         7,
         103,
         124,
         79,
         75,
         10,
         28,
         4,
         99,
         68,
         2,
         110,
         102,
         52,
         66,
         14,
         10,
         12,
         64,
         71,
         113,
         109,
         48,
         56,
         13,
         117,
         74,
         108,
         45,
         120,
         86,
         76,
         22,
         12,
         18,
         35,
         115,
         118,
         43,
         26,
         75,
         40,
         53,
         62,
         8,
         34,
         115,
         127,
         46,
         53,
         60,
         39,
         108,
         110,
         28,
         5,
         29,
         15,
         17,
         39,
         59,
         80,
         4,
         121,
         64,
         63
      };
   }

   private static byte[] m1147() {
      return new byte[]{-11, -124, 70, 34, 16, 111, 67, 124, 126, 8, 49, 61, 72, 5, 123, 70, 37, 85, 81, 0, 49, 122};
   }

   private static byte[] m1148() {
      return new byte[]{-11, -126, 69, 39, 29, 120, 72, 118, 124, 9, 53, 62, 76, 16, 127, 19};
   }

   private static byte[] m1149() {
      return new byte[]{-1, -128, 68, 36, 24, 102, 66, 115, 125, 2, 53, 63, 78, 13, 114, 71, 42, 86, 91, 4, 51, 124};
   }

   private static byte[] m1150() {
      return new byte[]{-1, -128, 68, 43};
   }

   private static byte[] m1151() {
      return new byte[]{-2, -128, 76, 46, 25, 120, 74, 127, 123, 3, 53, 55, 68, 17, 114, 27};
   }

   private static byte[] m1152() {
      return new byte[]{-2, -128, 76, 33};
   }

   private static int m1153(int var0, int var1) {
      return var0 ^ var1;
   }
}
