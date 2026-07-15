package a.core.util;

import java.io.IOException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.network.OldServerPinger;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C159 extends C425 implements C387 {
   private final OldServerPinger f892;
   private final Map<String, Long> f893;
   private final Map<String, Boolean> f894;
   private Long f895;
   private static int f896;
   private transient int f897;
   private static String[] f898 = new String[15];

   @Override
   public void onTickEvent(C320 var1) {
      int var7 = 320006806;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1734912848) {
         var7 = 146028722;
         ServerData var4 = Minecraft.getMinecraft().getCurrentServerData();
         this.updateManually(var4);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1168229776) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1168229776) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (318996233 ^ var7)) {
            int var10000 = 780872912 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -121812390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1499063253 ^ var7)) {
               var10000 = 459947875 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1734912848 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1059773433 ^ var7)) {
                  var10000 = 1009803939 ^ var7;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public C159() {
      int var15 = 1365173240;
      super();
      m748(var15, 1876026496);
      this.f897 = 2072826726 ^ f896;
      OldServerPinger var2 = new OldServerPinger();
      this.f892 = var2;
      HashMap var9 = new HashMap();
      this.f893 = var9;
      HashMap var10 = new HashMap();
      this.f894 = var10;
      this.f895 = null;
      C383 var8 = C359.INSTANCE.getEventProtocol();
      var8.register(this);
   }

   public static String getPing() {
      int var39;
      label280: {
         label256: {
            label278: {
               label254: {
                  label267: {
                     var39 = 2142689105;
                     int var4 = 0;
                     label212:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -38356341) {
                        var39 = 685071283;
                        if (!mc.isSingleplayer()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1185602969) {
                              break label267;
                           }

                           var39 = 280838680;
                           if (mc.thePlayer != null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2048257856) {
                                 break label278;
                              }

                              var39 = 297197948;
                              if (mc.getNetHandler() != null) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1917383712) {
                                    break label256;
                                 }

                                 var39 = 402965716;
                                 NetHandlerPlayClient var14 = mc.getNetHandler();
                                 UUID var35 = mc.thePlayer.getUniqueID();
                                 NetworkPlayerInfo var5 = var14.getPlayerInfo(var35);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1071241568) {
                                    break label280;
                                 }

                                 var39 = 571616161;
                                 if (var5 != null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 277961993) {
                                       break label280;
                                    }

                                    var39 = 2107597108;
                                    var4 = var5.getResponseTime();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -319092317) {
                                       break label278;
                                    }

                                    var39 = 831886054;
                                 } else {
                                    var39 = 831886054;
                                 }

                                 Long var6 = C359.INSTANCE.getPingerUtils().getServerPing();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1934846159) {
                                    break label267;
                                 }

                                 var39 ^= 1042950907;
                                 if (C337.isOnHypixel() != (264222749 ^ var39)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 2113781992) {
                                       break label256;
                                    }

                                    var39 ^= 1718115577;
                                    byte var36 = (byte)(1775756517 ^ var39);
                                    if (var4 == var36) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1321150243) {
                                          break label267;
                                       }

                                       var39 ^= 418011748;
                                       if (var6 != null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1980894205) {
                                             break label212;
                                          }

                                          var39 ^= 1270568277;
                                          long var26 = var6;
                                          long var59;
                                          if (((var59 = var26 - -1L) == 0L ? 0 : (var59 < 0L ? -1 : 1)) != (981920725 ^ var39)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -734568791) {
                                                break label212;
                                             }

                                             var39 ^= 1580836354;
                                             var4 = var6.intValue();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 637169339) {
                                                break label254;
                                             }

                                             var39 ^= 1451927567;
                                          } else {
                                             label219:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                                   case 23417450:
                                                      var39 ^= 145952269;
                                                      break label219;
                                                   case 282741735:
                                                   default:
                                                      break label280;
                                                   case 836355472:
                                                      break label219;
                                                   case 1626069309:
                                                }
                                             }
                                          }
                                       } else {
                                          var39 ^= 1124621144;
                                       }
                                    } else {
                                       label235:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                             case 172185064:
                                             default:
                                                break label256;
                                             case 219292334:
                                                var39 ^= 1541538108;
                                             case 1647377225:
                                                break label235;
                                             case 1937030356:
                                          }
                                       }
                                    }
                                 } else {
                                    var39 ^= 1032478149;
                                 }
                              } else {
                                 label229:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                       case 38946134:
                                          var39 = 842393048;
                                       case 75461291:
                                          break label229;
                                       case 1005904462:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -292462928) {
                                             }
                                          } while (
                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 705299972
                                                || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1005826721
                                                || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 673682127
                                          );

                                          throw new RuntimeException("double");
                                       case 1300303376:
                                    }
                                 }
                              }
                           } else {
                              label247:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                    case 7250099:
                                       var39 = 842393048;
                                       break label247;
                                    case 63972035:
                                    default:
                                       break label254;
                                    case 641019598:
                                       break;
                                    case 1154099416:
                                       break label247;
                                 }
                              }
                           }
                        } else {
                           var39 = 842393048;
                        }

                        if (var4 == (842393048 ^ var39)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1850790207) {
                              var39 ^= 766916160;
                              String var33 = hfqlfmbycd(m747(), m746(), var39);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -65102656) {
                                 var39 = m748(var39, 38926414);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 164047164) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var40) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                                       case -292462928:
                                          var39 = m748(var39, 1984756902);
                                          break;
                                       case 1805046507:
                                          var39 = 116133165 ^ var39;
                                          break;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1559673731) {
                                    m748(var39, 1289789732);
                                    return var33;
                                 }
                              }
                              break label267;
                           }
                        } else {
                           var39 = m748(var39, 1988253250);
                           String var60 = String.valueOf(var4);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 633183442) {
                              int var58 = 1674167758 ^ var39;
                              return var60;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -38356341) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (633771645 ^ var39)) {
                           int var53 = 373574143 ^ var39;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 633183442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1332235818 ^ var39)) {
                              var53 = 1970136780 ^ var39;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1980894205 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (2065019882 ^ var39)) {
                                 var53 = 1086695630 ^ var39;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1850790207 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (949899931 ^ var39)
                                    )
                                  {
                                    var53 = 28725321 ^ var39;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -734568791
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1891762622 ^ var39)) {
                                       var53 = 493436018 ^ var39;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1934846159) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1586756141 ^ var39)) {
                        int var48 = 1406113663 ^ var39;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -65102656 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (951088097 ^ var39)) {
                           var48 = 1581173843 ^ var39;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1321150243 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (865607783 ^ var39)) {
                              var48 = 764100080 ^ var39;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1185602969 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (594243395 ^ var39)) {
                                 var48 = 85606854 ^ var39;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1559673731 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1554684395 ^ var39)
                                    )
                                  {
                                    var48 = 1370696599 ^ var39;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 637169339) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (911580164 ^ var39));

               int var47 = 299590912 ^ var39;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2048257856) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1717910930 ^ var39)) {
                  int var45 = 1862084494 ^ var39;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -319092317 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1466864929 ^ var39)) {
                     var45 = 414110115 ^ var39;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 2113781992) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1174399081 ^ var39)) {
               int var43 = 843565063 ^ var39;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1917383712 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1498617508 ^ var39)) {
                  var43 = 903708471 ^ var39;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 277961993) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (558798410 ^ var39)) {
            int var10000 = 1918744045 ^ var39;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1071241568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1668547439 ^ var39)) {
               var10000 = 1572805206 ^ var39;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public void updateManually(ServerData var1) {
      int var55;
      label189: {
         label188: {
            label197: {
               var55 = 879299067;
               label177:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1555542055) {
                  var55 = 103655074;
                  if (var1 == null) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                           case 97176090:
                           case 2022042342:
                              return;
                           case 1591421912:
                              break;
                           case 1860661454:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 610988026) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 40743241);

                              throw new RuntimeException("double");
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 829240592) {
                     break label197;
                  }

                  var55 = 1343957699;
                  Map var9 = this.f893;
                  String var34 = var1.serverIP;
                  Long var7 = (Long)var9.get(var34);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -2133240294) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -2133240294) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1207775702);

                     throw new IllegalAccessException("double");
                  }

                  label184: {
                     var55 = 596915978;
                     if (var7 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 480360529) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 480360529) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1175907807);

                           throw new RuntimeException("double");
                        }

                        var55 = 857515485;
                        long var14 = var7;
                        long var16 = var14 + 30000L;
                        long var43 = System.currentTimeMillis();
                        if (var16 > var43) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                 case 50836032:
                                    var55 = 142134063;
                                 case 210955492:
                                    break label184;
                                 case 305342433:
                                    break;
                                 case 844484672:
                                 default:
                                    break label189;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1729810711) {
                           break label197;
                        }

                        var55 = 1295930475;
                     } else {
                        var55 = 1295930475;
                     }

                     Map var20 = this.f894;
                     String var36 = var1.serverIP;
                     Boolean var46 = Boolean.valueOf((boolean)((byte)(1295930475 ^ var55)));
                     if (var20.getOrDefault(var36, var46) == (1295930475 ^ var55)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1777509210) {
                           break label189;
                        }

                        var55 = 1010226820 ^ var55;
                        Map var25 = this.f894;
                        String var38 = var1.serverIP;
                        Boolean var48 = Boolean.valueOf((boolean)((byte)(1896383214 ^ var55)));
                        var25.put(var38, var48);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -2008803461) {
                           break label177;
                        }

                        var55 = 1787961531 ^ var55;
                        Runnable var50 = () -> {
                           int var25x = 904177677;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == -1356513175) {
                              var25x = 76457438;

                              label140: {
                                 label139: {
                                    label152: {
                                       try {
                                          OldServerPinger var6 = this.f892;
                                          var6.ping(var1);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != 611659504) {
                                             break label139;
                                          }
                                       } catch (UnknownHostException var27x) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25x)) {
                                             case 611659504:
                                                var25x = m748(var25x, 1347588231);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != -1495160118) {
                                                   break label139;
                                                }

                                                var25x ^= 1219287886;
                                                var27x.printStackTrace();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != -477663048) {
                                                   break label139;
                                                }

                                                var25x = 1729983986 ^ var25x;
                                                break label152;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       var25x = 156400392;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != 1251203136) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != 1251203136) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != 1725244173);

                                          throw new IllegalAccessException("double");
                                       }

                                       label133:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25x)) {
                                             case 34588429:
                                                var25x = 2141132161;
                                                break label133;
                                             case 674051101:
                                                break;
                                             case 1306366224:
                                             default:
                                                break label140;
                                             case 1410830061:
                                                break label133;
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25x) != 121914934) {
                                             throw null;
                                          }

                                          throw new IllegalAccessException();
                                       } catch (IllegalAccessException var26) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25x)) {
                                             case -419476295:
                                                var25x = m748(var25x, 1641027758);
                                                break;
                                             case -50811893:
                                                var25x = 579921080 ^ var25x;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != -394294838) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != -394294838) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != (1670081006 ^ var25x));

                                          int var35 = 649608017 ^ var25x;
                                          throw new IOException("double");
                                       }

                                       var25x = m748(var25x, 643984092);
                                    }

                                    Map var10 = this.f894;
                                    String var16x = var1.serverIP;
                                    Boolean var19 = Boolean.valueOf((boolean)((byte)(2070780901 ^ var25x)));
                                    var10.put(var16x, var19);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == -613621973) {
                                       var25x = 1863068734 ^ var25x;
                                       Map var13 = this.f893;
                                       String var18 = var1.serverIP;
                                       Long var22 = System.currentTimeMillis();
                                       var13.put(var18, var22);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == -1559380264) {
                                          int var34x = 1951084724 ^ var25x;
                                          return;
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != -1559380264) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != (1422068939 ^ var25x));

                                       int var33 = 678292918 ^ var25x;
                                       throw new IllegalAccessException("double");
                                    }
                                    break label140;
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != -50811893) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == (1014932883 ^ var25x)) {
                                       int var36x = 1754206663 ^ var25x;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == -477663048
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == (2129883259 ^ var25x)) {
                                          var36x = 774314832 ^ var25x;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == -1495160118
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == (421348181 ^ var25x)) {
                                             var36x = 1112292600 ^ var25x;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == 611659504
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == (1341623960 ^ var25x)) {
                                                var36x = 268544915 ^ var25x;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == 22297467
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == (197410840 ^ var25x)) {
                                                   var36x = 619692446 ^ var25x;
                                                   throw new RuntimeException();
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != -419476295) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == (642871008 ^ var25x)) {
                                    int var10000x = 830254984 ^ var25x;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == -613621973
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) == (1662363908 ^ var25x)) {
                                       var10000x = 1622244358 ^ var25x;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           } else {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != -1356513175) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25x) != 719497261);

                              throw new IllegalAccessException("double");
                           }
                        };
                        Thread var27 = new Thread(var50);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -590015840) {
                           break label197;
                        }

                        var55 = 164549085 ^ var55;
                        var27.start();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1834771384) {
                           break label188;
                        }

                        var55 = 439138470 ^ var55;
                     } else {
                        var55 = m748(var55, 1162256196);
                     }
                  }

                  if (C337.isOnHypixel() != (142134063 ^ var55)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1137072504) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1137072504) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (930535664 ^ var55));

                        int var64 = 1320829479 ^ var55;
                        throw new RuntimeException("double");
                     }

                     var55 = 921874229 ^ var55;
                     long var30 = var1.pingToServer;
                     long var70;
                     if (((var70 = var30 - 1L) == 0L ? 0 : (var70 < 0L ? -1 : 1)) == (1049256986 ^ var55)) {
                        m748(var55, 2047293925);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -195878703) {
                        break label188;
                     }

                     var55 = 305301900 ^ var55;
                  } else {
                     var55 = 616572601 ^ var55;
                  }

                  Long var42 = var1.pingToServer;
                  this.f895 = var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1707568305) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1707568305) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1150642902 ^ var55));

                     int var66 = 1311277930 ^ var55;
                     throw new RuntimeException("double");
                  }

                  int var65 = 1748349033 ^ var55;
                  return;
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1555542055) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (906204738 ^ var55)) {
                     int var10000 = 662918081 ^ var55;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -2008803461 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1128975920 ^ var55)) {
                        var10000 = 433599062 ^ var55;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -590015840) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (368396813 ^ var55)) {
                  int var67 = 1171220499 ^ var55;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1729810711 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1179629616 ^ var55)) {
                     var67 = 1796141066 ^ var55;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 829240592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (467951531 ^ var55)) {
                        var67 = 829747073 ^ var55;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -195878703) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (282556885 ^ var55)) {
               int var62 = 1248198403 ^ var55;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1834771384 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (562330080 ^ var55)) {
                  var62 = 1665424048 ^ var55;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1777509210) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (534586922 ^ var55));

      int var61 = 191445918 ^ var55;
      throw new IOException("double");
   }

   public Long getServerPing() {
      int var5 = 1465164666;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1163584558) {
         return this.f895;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1163584558) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 867057220
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1319214830
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1595283679
         );

         throw new RuntimeException();
      }
   }

   static {
      f898[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f898[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f898[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f898[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f898[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f898[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f898[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f898[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f898[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f898[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f898[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f898[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f898[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f898[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f898[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var6 = 423485369;
      int var3 = new Random(-5344095558538925988L).nextInt();
      f896 = -1959235219 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -907084344) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -907084344) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 523644500
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1015364330
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 990170427
         );

         throw new IOException();
      }
   }

   public static String hfqlfmbycd(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m746() {
      return new byte[]{
         23,
         30,
         106,
         102,
         43,
         3,
         101,
         32,
         111,
         1,
         33,
         72,
         84,
         107,
         109,
         79,
         101,
         25,
         79,
         27,
         74,
         69,
         89,
         51,
         67,
         73,
         12,
         99,
         29,
         94,
         17,
         7,
         84,
         48,
         30,
         124,
         116,
         80,
         20,
         83,
         28,
         1,
         108,
         92,
         51,
         4,
         116,
         2,
         43,
         92,
         126,
         69,
         1,
         40,
         8,
         41,
         11,
         82,
         124,
         121,
         53,
         101,
         121,
         2,
         43,
         97,
         94,
         34,
         33,
         78,
         60,
         20,
         87,
         77,
         72,
         14,
         81,
         70,
         126,
         43,
         76,
         115,
         60,
         112,
         73,
         81,
         73,
         108,
         60
      };
   }

   private static byte[] m747() {
      return new byte[]{-36, -45, 82, 110};
   }

   private static int m748(int var0, int var1) {
      return var0 ^ var1;
   }
}
