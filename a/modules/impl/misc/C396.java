package a.modules.impl.misc;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C396 extends C72 {
   public static final File INSULT_DIR;
   private final List<String> f2452;
   private int f2453;
   private static int f2454;
   private transient int f2455;
   private static String f2456 = ByteBuffer.wrap(m2455()).asCharBuffer().toString();
   private static String[] f2457 = new String[15];

   public C396() {
      C16 var3 = C16.MISC;
      super("Killsults", var3, "Insults the player that you just killed");
      int var9 = 811678819;
      this.f2455 = 293487527 ^ f2454;
      var9 = m2456(var9, 2075355986);
      var9 = 1510092011 ^ var9;
      ArrayList var6 = new ArrayList();
      this.f2452 = var6;
      int var10000 = 769414930 ^ var9;
   }

   @Override
   public void onChatReceivedEvent(C236 var1) {
      int var76;
      label282: {
         label253: {
            label264: {
               var76 = 738105349;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1609875497) {
                  var76 = 1230895174;
                  String var6 = StringUtils.stripControlCodes(var1.message.getUnformattedText());
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1257226802) {
                     break label264;
                  }

                  var76 = 1327469391;
                  String var3 = dddqzqczya(m2450(), var76);
                  if (var6.contains(var3)) {
                     m2456(var76, 1616646846);
                     return;
                  }

                  label247:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 2029820538) {
                     var76 = 104587879;
                     StringBuilder var26 = new StringBuilder();
                     String var51 = dddqzqczya(m2447(), var76);
                     StringBuilder var27 = var26.append(var51);
                     EntityPlayerSP var53 = mc.thePlayer;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 836703032) {
                        break label264;
                     }

                     var76 = 1206316583;
                     String var54 = var53.getName();
                     String var29 = var27.append(var54).toString();
                     if (!var6.contains(var29)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1060598074) {
                           break label264;
                        }

                        var76 = 718406696;
                        StringBuilder var30 = new StringBuilder();
                        String var55 = dddqzqczya(m2446(), var76);
                        StringBuilder var31 = var30.append(var55);
                        EntityPlayerSP var57 = mc.thePlayer;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1452286273) {
                           break label247;
                        }

                        var76 = 773114909;
                        String var58 = var57.getName();
                        String var33 = var31.append(var58).toString();
                        if (!var6.contains(var33)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1889951977) {
                              break label282;
                           }

                           var76 = 961872382;
                           StringBuilder var34 = new StringBuilder();
                           String var59 = dddqzqczya(m2448(), var76);
                           StringBuilder var35 = var34.append(var59);
                           EntityPlayerSP var61 = mc.thePlayer;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -894955535) {
                              break label282;
                           }

                           var76 = 1817439894;
                           String var62 = var61.getName();
                           String var37 = var35.append(var62).toString();
                           if (!var6.contains(var37)) {
                              m2456(var76, 1125150567);
                              return;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1654617267) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1654617267) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 879479369);

                              throw new IOException("double");
                           }

                           var76 = 792144938;
                        } else {
                           var76 = 792144938;
                        }
                     } else {
                        var76 = m2456(var76, 1758577165);
                     }

                     int var19 = this.f2453;
                     int var40 = this.f2452.size();
                     if (var19 >= var40) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 2042192209) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 2042192209) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (193641777 ^ var76));

                           int var90 = 399519301 ^ var76;
                           throw new RuntimeException("double");
                        }

                        var76 = 1925843787 ^ var76;
                        byte var41 = (byte)(1576871777 ^ var76);
                        this.f2453 = var41;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -269927670) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -269927670) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (1963167131 ^ var76));

                           int var89 = 2074050661 ^ var76;
                           throw new RuntimeException("double");
                        }

                        var76 = 1902563027 ^ var76;
                     } else {
                        var76 = 61654424 ^ var76;
                     }

                     StringBuilder var21 = new StringBuilder();
                     String var50;
                     if (C337.isGeniuneHypixel() != (748415410 ^ var76)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1692355985) {
                           break label253;
                        }

                        var76 = 208236052 ^ var76;
                        var50 = dddqzqczya(m2451(), var76);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 127155505) {
                           break label264;
                        }

                        var76 = m2456(var76, 493719294);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76) != 124002181) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var74) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var76)) {
                              case -319272255:
                                 var76 = m2456(var76, 1119759722);
                                 break;
                              case 2041828081:
                                 var76 = 1343708780 ^ var76;
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -116842093) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 2041828081) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (2143059968 ^ var76)) {
                                    int var91 = 531840582 ^ var76;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -116842093
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1343840975 ^ var76)) {
                                       var91 = 355695777 ^ var76;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        label235:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                              case 65412575:
                              default:
                                 break label253;
                              case 105924865:
                                 var76 ^= 998387625;
                              case 1152908398:
                                 break label235;
                              case 1179955540:
                           }
                        }
                     } else {
                        var76 = m2456(var76, 582523134);
                        var50 = dddqzqczya(m2449(), var76);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1897630304) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1897630304) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (1755647156 ^ var76));

                           int var98 = 960613285 ^ var76;
                           throw new IOException("double");
                        }

                        var76 = 1249934039 ^ var76;
                     }

                     StringBuilder var22 = var21.append(var50);
                     List var44 = this.f2452;
                     int var64 = this.f2453;
                     String var46 = (String)var44.get(var64);
                     String var65 = dddqzqczya(m2444(), var76);
                     String var67 = var6.trim();
                     String var5 = dddqzqczya(m2445(), var76);
                     String[] var68 = var67.split(var5);
                     byte var70 = (byte)(1151536027 ^ var76);
                     String var69 = var68[var70];
                     String var47 = var46.replace(var65, var69);
                     C129.send(var22.append(var47).toString());
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 622353626) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 622353626) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (1585791200 ^ var76));

                        int var97 = 241513003 ^ var76;
                        throw new IOException("double");
                     }

                     var76 = 1362859671 ^ var76;
                     int var48 = this.f2453;
                     byte var66 = (byte)(362323213 ^ var76);
                     int var49 = var48 + var66;
                     this.f2453 = var49;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1396381600) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1396381600) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1757662301 ^ var76)) {
                              int var95 = 305863916 ^ var76;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 2048659337 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1635719297 ^ var76)) {
                                 var95 = 1881470737 ^ var76;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     int var94 = 987438333 ^ var76;
                     return;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 2029820538) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (515527888 ^ var76)) {
                     int var86 = 1082380754 ^ var76;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1452286273 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (379995162 ^ var76)) {
                        var86 = 479101126 ^ var76;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1609875497 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (841923555 ^ var76)) {
                           var86 = 58551992 ^ var76;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 127155505) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1050416978 ^ var76)) {
                  int var99 = 51621334 ^ var76;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 836703032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1964613209 ^ var76)) {
                     var99 = 959042211 ^ var76;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1060598074 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (548886353 ^ var76)) {
                        var99 = 1383212146 ^ var76;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1257226802 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (368389906 ^ var76)) {
                           var99 = 957009719 ^ var76;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1692355985) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (1982525893 ^ var76));

         int var93 = 1530755760 ^ var76;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -894955535) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1080033755 ^ var76)) {
            int var10000 = 611985250 ^ var76;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1889951977 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1502504082 ^ var76)) {
               var10000 = 1777437943 ^ var76;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -319272255 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1137120761 ^ var76)) {
                  var10000 = 1858570915 ^ var76;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      int var20 = 818755197;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2039893015) {
         label161: {
            label137: {
               var20 = 964186418;
               this.f2452.clear();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -876443247) {
                  var20 = 452138621;
                  if (!INSULT_DIR.exists()) {
                     var20 = m2456(var20, 1953248691);
                     this.m2441();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1962483315) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1962483315) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (1370784080 ^ var20));

                        int var37 = 1406583889 ^ var20;
                        throw new RuntimeException("double");
                     }

                     var20 = 631938302 ^ var20;
                     this.m2442();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1504573826) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1504573826) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (1238603984 ^ var20));

                        int var36 = 869442105 ^ var20;
                        throw new RuntimeException("double");
                     }

                     var20 = 1402367350 ^ var20;
                     break label137;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -677858328) {
                     break label161;
                  }

                  var20 = 557158162;
                  String var4 = C410.readFile(INSULT_DIR);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 162298001) {
                     var20 = 1959314448;
                     List var11 = this.f2452;
                     String var3 = dddqzqczya(m2452(), var20);
                     List var17 = Arrays.asList(var4.split(var3));
                     var11.addAll(var17);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1505353597) {
                        break label161;
                     }

                     var20 = 827382070;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1970878031) {
                        break label161;
                     }

                     label129:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                           case 260871560:
                              var20 = 1781640921;
                              break label129;
                           case 939940623:
                              break;
                           case 1364232983:
                              break label129;
                           case 2083076609:
                           default:
                              break label161;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 230697205) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var21) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                           case -1998591469:
                              var20 = 1154093030 ^ var20;
                              break;
                           case 1368225483:
                              var20 = 1608539261 ^ var20;
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1366321887) {
                        var20 = 762454242 ^ var20;
                        break label137;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -876443247) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1219172676 ^ var20)) {
                     int var10000 = 476647416 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 162298001 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (626180198 ^ var20)) {
                        var10000 = 67821640 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1366321887 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (40651108 ^ var20)) {
                           var10000 = 767431196 ^ var20;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            super.onEnable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -987852240) {
               int var35 = 1142577918 ^ var20;
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -987852240) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (1381700599 ^ var20));

            int var34 = 1128106969 ^ var20;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -677858328) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (527952984 ^ var20)) {
               int var29 = 465975416 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1505353597 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1467974130 ^ var20)) {
                  var29 = 378461623 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1970878031 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (15591609 ^ var20)) {
                     var29 = 1199864214 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -439597630 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1723853322 ^ var20)) {
                        var29 = 1662851326 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1368225483 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1398344087 ^ var20)) {
                           var29 = 2027525528 ^ var20;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -2039893015) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1345957639);

         throw new IOException("double");
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   private void m2441() {
      int var25 = 133232176;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1065857408) {
         var25 = 2141978469;

         label390: {
            label391: {
               label392: {
                  label352: {
                     label351: {
                        label393: {
                           label349: {
                              Exception var10000;
                              label348: {
                                 label347: {
                                    label346: {
                                       label345: {
                                          label344: {
                                             label343: {
                                                label342: {
                                                   label374: {
                                                      C272.HttpResponse var4;
                                                      try {
                                                         var4 = C272.httpsConnection(dddqzqczya(m2453(), var25));
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -44041429) {
                                                            break label349;
                                                         }
                                                      } catch (Exception var33) {
                                                         var10000 = var33;
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                                            case -1438896423:
                                                               break label344;
                                                            case -1105208174:
                                                               break label342;
                                                            case -568258814:
                                                               break label347;
                                                            case -44041429:
                                                               break label346;
                                                            case 187207427:
                                                               break label374;
                                                            case 1406964377:
                                                               break label345;
                                                            case 1567890984:
                                                               break label343;
                                                            default:
                                                               throw new IllegalAccessException("Error in hash");
                                                         }
                                                      }

                                                      var25 = 1472461714;
                                                      label336:
                                                      if (var4 != null) {
                                                         label370: {
                                                            Scanner var5;
                                                            try {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1105208174) {
                                                                  break label352;
                                                               }

                                                               var25 = 195986373;
                                                               int var9 = var4.getResponse();
                                                               short var2 = 200;
                                                               if (var9 != var2) {
                                                                  break label370;
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1567890984) {
                                                                  break label393;
                                                               }

                                                               var25 = 893879771;
                                                               String var21 = var4.getContent();
                                                               Scanner var10 = new Scanner(var21);
                                                               var5 = var10;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1438896423) {
                                                                  break label392;
                                                               }
                                                            } catch (Exception var32) {
                                                               var10000 = var32;
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                                                  case -1438896423:
                                                                     break label344;
                                                                  case -1105208174:
                                                                     break label342;
                                                                  case -568258814:
                                                                     break label347;
                                                                  case -44041429:
                                                                     break label346;
                                                                  case 187207427:
                                                                     break label374;
                                                                  case 1406964377:
                                                                     break label345;
                                                                  case 1567890984:
                                                                     break label343;
                                                                  default:
                                                                     throw new IllegalAccessException("Error in hash");
                                                               }
                                                            }

                                                            var25 = 1539580384;

                                                            while (true) {
                                                               try {
                                                                  if (var5.hasNextLine() == (1539580384 ^ var25)) {
                                                                     break;
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -568258814) {
                                                                     break label351;
                                                                  }

                                                                  var25 ^= 983642112;
                                                                  List var17 = this.f2452;
                                                                  String var20 = var5.nextLine();
                                                                  var17.add(var20);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 187207427) {
                                                                     break label390;
                                                                  }
                                                               } catch (Exception var31) {
                                                                  var10000 = var31;
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                                                     case -1438896423:
                                                                        break label344;
                                                                     case -1105208174:
                                                                        break label342;
                                                                     case -568258814:
                                                                        break label347;
                                                                     case -44041429:
                                                                        break label346;
                                                                     case 187207427:
                                                                        break label374;
                                                                     case 1406964377:
                                                                        break label345;
                                                                     case 1567890984:
                                                                        break label343;
                                                                     default:
                                                                        throw new IllegalAccessException("Error in hash");
                                                                  }
                                                               }

                                                               label226:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                                                                     case 213103559:
                                                                        var25 ^= 129760625;
                                                                        break label226;
                                                                     case 427703746:
                                                                     default:
                                                                        break label392;
                                                                     case 1711963135:
                                                                        break;
                                                                     case 2042586630:
                                                                        break label226;
                                                                  }
                                                               }

                                                               label317: {
                                                                  label316: {
                                                                     label315: {
                                                                        try {
                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 122653830) {
                                                                              throw null;
                                                                           }
                                                                        } catch (RuntimeException var30) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                                                              case 500567089:
                                                                                 break label315;
                                                                              case 922182795:
                                                                                 break label316;
                                                                              default:
                                                                                 throw new IllegalAccessException("Error in hash");
                                                                           }
                                                                        }

                                                                        try {
                                                                           throw new RuntimeException();
                                                                        } catch (RuntimeException var29) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                                                              case 500567089:
                                                                                 break;
                                                                              case 922182795:
                                                                                 break label316;
                                                                              default:
                                                                                 throw new IllegalAccessException("Error in hash");
                                                                           }
                                                                        }
                                                                     }

                                                                     var25 = m2456(var25, 1665894635);
                                                                     break label317;
                                                                  }

                                                                  var25 = 640656892 ^ var25;
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 126503786) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 126503786) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (812902199 ^ var25));

                                                                  int var37 = 1435538435 ^ var25;
                                                                  throw new IOException("double");
                                                               }

                                                               var25 = 456485005 ^ var25;
                                                            }

                                                            label296:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                                                                  case 30169702:
                                                                     var25 ^= 1908388787;
                                                                     break label296;
                                                                  case 73363018:
                                                                  default:
                                                                     break label391;
                                                                  case 606034747:
                                                                     break;
                                                                  case 738572427:
                                                                     break label296;
                                                               }
                                                            }

                                                            try {
                                                               var5.close();
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1406964377) {
                                                                  break label391;
                                                               }
                                                            } catch (Exception var28) {
                                                               var10000 = var28;
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                                                  case -1438896423:
                                                                     break label344;
                                                                  case -1105208174:
                                                                     break label342;
                                                                  case -568258814:
                                                                     break label347;
                                                                  case -44041429:
                                                                     break label346;
                                                                  case 187207427:
                                                                     break label374;
                                                                  case 1406964377:
                                                                     break label345;
                                                                  case 1567890984:
                                                                     break label343;
                                                                  default:
                                                                     throw new IllegalAccessException("Error in hash");
                                                               }
                                                            }

                                                            var25 ^= 1291776126;
                                                            break label336;
                                                         }

                                                         var25 = m2456(var25, 1831592424);
                                                      } else {
                                                         label244:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                                                               case 168550569:
                                                                  var25 = 1720017453;
                                                                  break label244;
                                                               case 380400100:
                                                               default:
                                                                  break label393;
                                                               case 886452539:
                                                                  break label244;
                                                               case 1025926794:
                                                            }
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 875237739) {
                                                         break label351;
                                                      }

                                                      var25 = m2456(var25, 1892435160);

                                                      label203: {
                                                         label202: {
                                                            label413: {
                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 187542835) {
                                                                     throw null;
                                                                  }
                                                               } catch (IllegalAccessException var27) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                                                     case -1303824472:
                                                                        break label413;
                                                                     case -848812864:
                                                                        break label202;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }
                                                               }

                                                               try {
                                                                  throw new IllegalAccessException();
                                                               } catch (IllegalAccessException var26) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                                                     case -1303824472:
                                                                        break;
                                                                     case -848812864:
                                                                        break label202;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }
                                                               }
                                                            }

                                                            var25 = 524256268 ^ var25;
                                                            break label203;
                                                         }

                                                         var25 = m2456(var25, 282830433);
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1270159304) {
                                                         m2456(var25, 1780764351);
                                                         return;
                                                      }
                                                      break label393;
                                                   }

                                                   var25 = m2456(var25, 353937276);
                                                   break label348;
                                                }

                                                var25 ^= 599674126;
                                                break label348;
                                             }

                                             var25 ^= 2144548185;
                                             break label348;
                                          }

                                          var25 ^= 1094333255;
                                          break label348;
                                       }

                                       var25 = m2456(var25, 1577460943);
                                       break label348;
                                    }

                                    var25 ^= 198593017;
                                    break label348;
                                 }

                                 var25 ^= 800692092;
                              }

                              Exception var22 = var10000;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1544702749) {
                                 var25 ^= 958306550;
                                 var22.printStackTrace();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1796830034) {
                                    int var41 = 775012908 ^ var25;
                                    return;
                                 }
                              }
                              break label393;
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -44041429) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 309975024);

                           throw new IOException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1796830034) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1007282191 ^ var25)) {
                              int var44 = 1097757523 ^ var25;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1270159304 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1051174023 ^ var25)) {
                                 var44 = 620642682 ^ var25;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1567890984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (572615584 ^ var25)) {
                                    var44 = 12815627 ^ var25;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1544702749
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1852858616 ^ var25)) {
                                       var44 = 1733233002 ^ var25;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 875237739) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1388136848 ^ var25)) {
                           int var48 = 1045967544 ^ var25;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -568258814 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (628908941 ^ var25)) {
                              var48 = 356300462 ^ var25;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1105208174) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1746969672
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -848812864
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 623141398
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 922182795
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 489817057
                  );

                  throw new IllegalAccessException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1438896423) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1881795434 ^ var25));

               int var43 = 2133256875 ^ var25;
               throw new RuntimeException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1406964377) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (2101582911 ^ var25));

            int var42 = 435330815 ^ var25;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 187207427) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1739816708 ^ var25)) {
               int var38 = 575774214 ^ var25;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 500567089 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1115101057 ^ var25)) {
                  var38 = 577906520 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1303824472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (757829271 ^ var25)) {
                     var38 = 488492675 ^ var25;
                     throw new IOException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1065857408) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1078601748);

         throw new RuntimeException("double");
      }
   }

   private void m2442() {
      int var8 = 353912203;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1463669672) {
         var8 = 1747681898;
         File var1 = INSULT_DIR;
         String var2 = dddqzqczya(m2454(), var8);
         List var5 = this.f2452;
         String var4 = String.join(var2, var5);
         C410.writeFile(var1, var4);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1096553299) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1096553299) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (2071730517 ^ var8)) {
            int var10000 = 581815739 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1463669672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (101169170 ^ var8)) {
               var10000 = 1755214526 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -669484414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1840770162 ^ var8)) {
                  var10000 = 816709416 ^ var8;
                  throw new IOException();
               }
            }
         }
      }
   }

   static {
      f2457[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f2457[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f2457[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f2457[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f2457[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f2457[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f2457[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f2457[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f2457[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f2457[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f2457[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f2457[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f2457[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f2457[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f2457[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var8 = 1574481532;
      int var5 = new Random(5275251337643968880L).nextInt();
      f2454 = 790964100 ^ var5;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -289049630) {
         var8 = 1411685569;
         File var1 = C359.DIRECTORY;
         String var2 = dddqzqczya(m2443(), var8);
         File var0 = new File(var1, var2);
         INSULT_DIR = var0;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1591417334) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 45207191
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -289049630
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1968749089
         );

         throw new IllegalAccessException();
      }
   }

   public static String dddqzqczya(byte[] var0, int var1) {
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
      String var29 = f2456;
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

   private static byte[] m2443() {
      return new byte[]{0, 0, 0, 13, 0, 0, 0, 0};
   }

   private static byte[] m2444() {
      return new byte[]{0, 0, 0, 8, 0, 0, 0, 13};
   }

   private static byte[] m2445() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 21};
   }

   private static byte[] m2446() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 22};
   }

   private static byte[] m2447() {
      return new byte[]{0, 0, 0, 3, 0, 0, 0, 27};
   }

   private static byte[] m2448() {
      return new byte[]{0, 0, 0, 26, 0, 0, 0, 30};
   }

   private static byte[] m2449() {
      return new byte[]{0, 0, 0, 0, 0, 0, 0, 56};
   }

   private static byte[] m2450() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 56};
   }

   private static byte[] m2451() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 57};
   }

   private static byte[] m2452() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 61};
   }

   private static byte[] m2453() {
      return new byte[]{0, 0, 0, 80, 0, 0, 0, 62};
   }

   private static byte[] m2454() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, -114};
   }

   private static byte[] m2455() {
      return new byte[]{
         49,
         127,
         49,
         88,
         54,
         84,
         53,
         89,
         54,
         74,
         49,
         65,
         49,
         93,
         54,
         76,
         53,
         70,
         54,
         23,
         49,
         64,
         49,
         73,
         54,
         76,
         49,
         74,
         53,
         65,
         53,
         95,
         54,
         81,
         50,
         78,
         49,
         84,
         53,
         67,
         53,
         78,
         49,
         17,
         55,
         65,
         56,
         85,
         48,
         68,
         54,
         88,
         54,
         23,
         49,
         82,
         52,
         76,
         56,
         23,
         57,
         80,
         49,
         77,
         55,
         87,
         51,
         24,
         50,
         93,
         54,
         84,
         56,
         68,
         50,
         71,
         56,
         64,
         57,
         89,
         49,
         66,
         55,
         83,
         51,
         92,
         50,
         86,
         54,
         17,
         56,
         86,
         50,
         19,
         56,
         95,
         57,
         87,
         49,
         86,
         55,
         93,
         51,
         75,
         50,
         25,
         54,
         85,
         56,
         82,
         50,
         19,
         49,
         9,
         53,
         26,
         50,
         86,
         54,
         86,
         51,
         21,
         49,
         51,
         50,
         89,
         52,
         69,
         57,
         67,
         56,
         68,
         54,
         74,
         50,
         11,
         52,
         30,
         57,
         24,
         56,
         70,
         54,
         88,
         50,
         70,
         52,
         31,
         57,
         80,
         56,
         93,
         54,
         77,
         50,
         89,
         52,
         68,
         57,
         85,
         56,
         65,
         54,
         74,
         50,
         84,
         52,
         67,
         57,
         84,
         56,
         91,
         54,
         87,
         50,
         69,
         52,
         84,
         57,
         89,
         56,
         64,
         54,
         23,
         50,
         82,
         52,
         94,
         57,
         90,
         56,
         27,
         54,
         109,
         50,
         84,
         52,
         95,
         57,
         86,
         56,
         87,
         54,
         80,
         50,
         69,
         52,
         72,
         57,
         26,
         56,
         119,
         54,
         85,
         50,
         88,
         52,
         84,
         57,
         89,
         56,
         64,
         54,
         22,
         50,
         97,
         52,
         68,
         57,
         85,
         56,
         88,
         54,
         80,
         50,
         82,
         52,
         28,
         57,
         101,
         56,
         81,
         54,
         73,
         50,
         94,
         52,
         30,
         57,
         90,
         56,
         85,
         54,
         80,
         50,
         95,
         52,
         30,
         57,
         92,
         56,
         93,
         54,
         85,
         50,
         93,
         52,
         66,
         57,
         66,
         56,
         88,
         54,
         77,
         50,
         66,
         52,
         31,
         57,
         67,
         56,
         76,
         54,
         77,
         49,
         61
      };
   }

   private static int m2456(int var0, int var1) {
      return var0 ^ var1;
   }
}
