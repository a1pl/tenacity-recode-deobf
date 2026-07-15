package a.modules.impl.combat;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C168 extends C72 {
   private final C52 f961;
   private final C60 f962;
   private int f963;
   private int f964;
   private static int f965;
   private transient int f966;
   private static String[] f967 = new String[17];

   public C168() {
      int var36 = 2130392670;
      C16 var3 = C16.COMBAT;
      super("SprintReset", var3, "Resets sprint on attack for extra knockback (port of Cryptix)");

      label24:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
            case 101107629:
            case 1709052194:
               var36 = 1988500573;
               this.f966 = 1792202787 ^ f965;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                     case 94609522:
                        var36 = 120248439;
                     case 763399223:
                        break label24;
                     case 972908668:
                        break;
                     case 1020933570:
                     default:
                        throw new IllegalAccessException();
                  }
               }
            case 1162639945:
            default:
               throw new IllegalAccessException();
            case 1681532181:
         }
      }

      var36 = 1231378262 ^ var36;
      String[] var28 = new String[]{"WTap/Legit", "Packet"};
      C52 var14 = new C52("Mode", "WTap/Legit", var28);
      this.f961 = var14;
      var36 = 1334561133 ^ var36;
      C60 var15 = new C60("Delay", 5.0, 10.0, 1.0, 1.0);
      this.f962 = var15;
      var36 = 1948463067 ^ var36;
      C41[] var17 = new C41[2];
      C52 var25 = this.f961;
      var17[0] = var25;
      C60 var27 = this.f962;
      var17[1] = var27;
      this.addSettings(var17);
      int var10000 = 1901977977 ^ var36;
   }

   @Override
   public void onAttackEvent(C286 var1) {
      int var23;
      label122: {
         label115: {
            var23 = 1471350455;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1114098246) {
               var23 = 1274540491;
               if (var1.getTargetEntity() == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1606389338) {
                     return;
                  }
               } else {
                  label104:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                        case 53489550:
                           var23 = 1472921020;
                           break label104;
                        case 645673262:
                           break;
                        case 1883916115:
                           break label104;
                        case 2057865023:
                        default:
                           break label115;
                     }
                  }

                  if (this.m884() != (1472921020 ^ var23)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1101533726) {
                        int var31 = 323015235 ^ var23;
                        return;
                     }
                  } else {
                     var23 = 1826871107 ^ var23;
                     int var12 = this.f964;
                     byte var3 = (byte)(992553726 ^ var23);
                     int var13 = var12 + var3;
                     this.f964 = var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -649504775) {
                        break label122;
                     }

                     var23 = 1400833018 ^ var23;
                     int var9 = this.f964;
                     int var17 = this.f962.getValue().intValue();
                     if (var9 >= var17) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1118914603) {
                           var23 = 2077180728 ^ var23;
                           byte var18 = (byte)(328821309 ^ var23);
                           this.f964 = var18;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1664396824) {
                              var23 = 1959202548 ^ var23;
                              byte var19 = (byte)(1734239432 ^ var23);
                              this.f963 = var19;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 989013579) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 989013579) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (2028288706 ^ var23));

                                 int var27 = 327794656 ^ var23;
                                 throw new RuntimeException("double");
                              }

                              int var26 = 9266913 ^ var23;
                              return;
                           }
                           break label122;
                        }
                        break label115;
                     }

                     label97:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                           case 170297135:
                              int var10000 = 260385581 ^ var23;
                              return;
                           case 786271437:
                           default:
                              break label97;
                           case 1030423756:
                              return;
                           case 1063169332:
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1114098246) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (2098944542 ^ var23)) {
                  int var32 = 794611120 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1606389338 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (667059947 ^ var23)) {
                     var32 = 891734918 ^ var23;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1101533726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1525068019 ^ var23)) {
                        var32 = 1498352637 ^ var23;
                        throw new IOException();
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1118914603) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (987094810 ^ var23));

         int var25 = 708625724 ^ var23;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1909692127) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1014749648 ^ var23)) {
            int var28 = 6331190 ^ var23;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1664396824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (2125491810 ^ var23)) {
               var28 = 1677995500 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -649504775 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (81094828 ^ var23)) {
                  var28 = 1974563549 ^ var23;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var47;
      label412: {
         label413: {
            label372: {
               label371: {
                  label389: {
                     var47 = 1272067384;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1586604482) {
                        var47 = 354409564;
                        if (!var1.isPre()) {
                           return;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1459690784) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1459690784) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1993040049);

                           throw new RuntimeException("double");
                        }

                        var47 = 2031787446;
                        if (mc.thePlayer == null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -925569613) {
                              return;
                           }
                        } else {
                           var47 = m887(var47, 218248077);
                           String var31 = this.f961.getMode();
                           this.setSuffix(var31);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1597672997) {
                              break label389;
                           }

                           var47 ^= 704666474;
                           if (this.f963 == (1578693969 ^ var47)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -255350134) {
                                 int var76 = 1563016162 ^ var47;
                                 return;
                              }
                              break label412;
                           }

                           label367:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                 case 105907540:
                                    var47 ^= 1262736919;
                                    break label367;
                                 case 940986104:
                                 default:
                                    break label389;
                                 case 1462650105:
                                    break label367;
                                 case 1973949002:
                              }
                           }

                           C52 var12 = this.f961;
                           String var32 = zbaabdvlvf(m886(), m885(), var47);
                           label352:
                           if (var12.is(var32) != (358294342 ^ var47)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1428612560) {
                                 break label371;
                              }

                              var47 ^= 731447026;
                              int var21 = this.f963;
                              label349:
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21 ^ var47)) {
                                 case 161170253:
                                    var47 = m887(var47, 36692436);
                                    KeyBinding var28 = mc.gameSettings.keyBindForward;
                                    byte var43 = (byte)(1022114912 ^ var47);
                                    var28.pressed = (boolean)var43;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -413015295) {
                                       break label352;
                                    }

                                    var47 = 608713509 ^ var47;
                                    byte var44 = (byte)(413402951 ^ var47);
                                    this.f963 = var44;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -987743704) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -987743704) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1686368928 ^ var47));

                                       int var68 = 147533472 ^ var47;
                                       throw new IllegalAccessException("double");
                                    }

                                    var47 = 1595440967 ^ var47;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1038336018) {
                                       break label413;
                                    }

                                    var47 = m887(var47, 993815651);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 20470779) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var50) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                          case -469720309:
                                             var47 = 1718177811 ^ var47;
                                             break;
                                          case 1807481561:
                                             var47 = 933116713 ^ var47;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -683007088) {
                                       break label412;
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                          case 69463669:
                                             var47 ^= 477406782;
                                          case 282567860:
                                             break label349;
                                          case 1417213280:
                                          default:
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -941549189) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1065944624 ^ var47));

                                             int var63 = 1362189432 ^ var47;
                                             throw new IOException("double");
                                          case 2072454073:
                                       }
                                    }
                                 case 161170259:
                                    label341:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                          case 161170255:
                                             var47 ^= 1546835036;
                                             break label341;
                                          case 476879074:
                                          default:
                                             break label413;
                                          case 643415807:
                                             break label341;
                                          case 2111112259:
                                       }
                                    }

                                    KeyBinding var24 = mc.gameSettings.keyBindForward;
                                    KeyBinding var40 = mc.gameSettings.keyBindForward;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 394809155) {
                                       break label371;
                                    }

                                    var47 ^= 697583999;
                                    boolean var41 = GameSettings.isKeyDown(var40);
                                    var24.pressed = var41;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1529480378) {
                                       break label389;
                                    }

                                    var47 = 72244373 ^ var47;
                                    byte var42 = (byte)(1328225282 ^ var47);
                                    this.f963 = var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2035867666) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2035867666) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1582725389 ^ var47));

                                       int var62 = 482552722 ^ var47;
                                       throw new IllegalAccessException("double");
                                    }

                                    var47 = 1236729422 ^ var47;
                                    break;
                                 default:
                                    label348:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                          case 125850952:
                                          default:
                                             break label372;
                                          case 161170255:
                                             var47 ^= 945700856;
                                          case 971253446:
                                             break label348;
                                          case 2098225183:
                                       }
                                    }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 888083040) {
                                 var47 = m887(var47, 2120335715);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 174652631) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var48) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                       case -1264388392:
                                          var47 = 2001634073 ^ var47;
                                          break;
                                       case -941549189:
                                          var47 = 421986029 ^ var47;
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 248966675) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                          case 228093053:
                                             int var66 = 1299313571 ^ var47;
                                             return;
                                          case 288576563:
                                             return;
                                          case 1492547343:
                                             break;
                                          case 1869383100:
                                          default:
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 712238656) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (2058699779 ^ var47));

                                             int var65 = 1311862425 ^ var47;
                                             throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                                 break label372;
                              }
                           } else {
                              label388: {
                                 var47 = m887(var47, 194087333);
                                 int var15 = this.f963;
                                 byte var33 = (byte)(516598497 ^ var47);
                                 if (var15 <= var33) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -162179304) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -162179304) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1171409819 ^ var47));

                                       int var61 = 718844713 ^ var47;
                                       throw new IOException("double");
                                    }

                                    var47 = 1425261424 ^ var47;
                                    EntityPlayerSP var17 = mc.thePlayer;
                                    byte var34 = (byte)(1245276563 ^ var47);
                                    var17.setSprinting((boolean)var34);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1372277914) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1807481561) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1888879463 ^ var47)) {
                                             int var59 = 754449161 ^ var47;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1372277914
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1293678512 ^ var47)) {
                                                var59 = 314245277 ^ var47;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }

                                    var47 = 1975245521 ^ var47;
                                    int var35 = this.f963;
                                    byte var4 = (byte)(1065530179 ^ var47);
                                    int var36 = var35 + var4;
                                    this.f963 = var36;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -65693167) {
                                       var47 = m887(var47, 1719978640);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 209507584) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var49) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                             case -936128878:
                                                var47 = m887(var47, 416748261);
                                                break;
                                             case -480568037:
                                                var47 = 1035602068 ^ var47;
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 244013498) {
                                          int var58 = 1836729686 ^ var47;
                                          return;
                                       }
                                       break label371;
                                    }
                                    break label389;
                                 }

                                 label359:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                       case 195605981:
                                          var47 ^= 793898662;
                                          break label359;
                                       case 432201319:
                                          break;
                                       case 1203339247:
                                          break label359;
                                       case 1262547264:
                                       default:
                                          break label388;
                                    }
                                 }

                                 byte var37 = (byte)(832259141 ^ var47);
                                 this.f963 = var37;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1931861463) {
                                    int var10000 = 489712164 ^ var47;
                                    return;
                                 }
                                 break label389;
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -413015295) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1963839431 ^ var47)) {
                           int var82 = 2126928953 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -925569613 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1753686942 ^ var47)) {
                              var82 = 1680964757 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1586604482 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1520301680 ^ var47)) {
                                 var82 = 507225998 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 888083040 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1634706747 ^ var47)) {
                                    var82 = 1992635928 ^ var47;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1597672997) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1982987296 ^ var47)) {
                        int var77 = 2109999081 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1931861463 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1863239723 ^ var47)) {
                           var77 = 2067711495 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1529480378 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1403235389 ^ var47)) {
                              var77 = 198578943 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -65693167 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (73307664 ^ var47)) {
                                 var77 = 1825847799 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 428504472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (270016381 ^ var47)) {
                                    var77 = 784247331 ^ var47;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1700360969) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1566262996 ^ var47)) {
                     int var69 = 1944877668 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1428612560 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (204562377 ^ var47)) {
                        var69 = 1366498306 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1264388392 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (934508547 ^ var47)) {
                           var69 = 1968108034 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 394809155 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1731022709 ^ var47)) {
                              var69 = 686005115 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 244013498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (325763012 ^ var47)) {
                                 var69 = 1627624766 ^ var47;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 248966675) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (795972543 ^ var47));

            int var64 = 1967401399 ^ var47;
            throw new RuntimeException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1038336018) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (2082389671 ^ var47));

         int var67 = 266250128 ^ var47;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -255350134) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1277616198 ^ var47)) {
            int var74 = 350916889 ^ var47;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -683007088 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1355515510 ^ var47)) {
               var74 = 938456581 ^ var47;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private boolean m884() {
      int var16 = 1332102962;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 2066889106) {
         var16 = 1621967013;
         C342 var4 = C359.INSTANCE.getModuleCollection();
         C86 var3 = (C86)var4.get(C86.class);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 90834219) {
            var16 = 1271079891;
            if (var3 != null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1578704538) {
                  var16 = 423817326;
                  if (var3.isEnabled()) {
                     m887(var16, 1588633155);
                     return var3.watchdogKeepSprint.isEnabled();
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -904428688) {
                     var16 = 357381414;
                     return (boolean)((byte)(357381414 ^ var16));
                  }
               }
            } else {
               label60:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
                     case 46816939:
                        var16 = 357381414;
                        return (boolean)((byte)(357381414 ^ var16));
                     case 482636404:
                        return (boolean)((byte)(357381414 ^ var16));
                     case 1226994310:
                     default:
                        break label60;
                     case 1370018982:
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -904428688) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (360646957 ^ var16)) {
            int var10000 = 1788200708 ^ var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1578704538 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1284105083 ^ var16)) {
               var10000 = 1462219801 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1435915984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (365184506 ^ var16)) {
                  var10000 = 1897830292 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 90834219 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1751587489 ^ var16)) {
                     var10000 = 1128218231 ^ var16;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 2066889106 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1120276718 ^ var16)) {
                        var10000 = 1783048005 ^ var16;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1066627434 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (383483704 ^ var16)) {
                           var10000 = 36404340 ^ var16;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var12 = 486642599;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -401826504) {
         var12 = 1060281518;
         byte var2 = 0;
         this.f963 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -107682447) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -107682447) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 196133368);

            throw new IOException("double");
         }

         var12 = 1397231440;
         byte var8 = 0;
         this.f964 = var8;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1707050366) {
            var12 = 72402677;
            KeyBinding var6 = mc.gameSettings.keyBindForward;
            boolean var9 = false;
            var6.pressed = var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 579221416) {
               var12 = 1992269704;
               super.onDisable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1241711549) {
                  return;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 749814802) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1509684198 ^ var12)) {
            int var10000 = 131896755 ^ var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 579221416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1475908302 ^ var12)) {
               var10000 = 2123605821 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -401826504 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (818779473 ^ var12)) {
                  var10000 = 25342022 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1241711549 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1174594714 ^ var12)) {
                     var10000 = 1675688951 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1707050366 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (842691033 ^ var12)) {
                        var10000 = 1685073981 ^ var12;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f967[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f967[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f967[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f967[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f967[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f967[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f967[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f967[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f967[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f967[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f967[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f967[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f967[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f967[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f967[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f967[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f967[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(2253538945226685700L).nextInt();
      f965 = 1729262347 ^ var3;
   }

   public static String zbaabdvlvf(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m885() {
      return new byte[]{98, 34, 28, 86, 36, 36, 67, 14, 56, 79, 103, 101, 77, 45, 81, 58, 3, 101, 107, 105, 33, 68, 112, 48, 27, 46, 12, 108, 19, 73, 11, 80};
   }

   private static byte[] m886() {
      return new byte[]{-81, -24, 36, 51, 29, 68, 112, 91, 10, 12, 82, 114, 127, 88, 101, 108, 55, 48, 88, 53, 25, 2};
   }

   private static int m887(int var0, int var1) {
      return var0 ^ var1;
   }
}
