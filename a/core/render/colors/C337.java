package a.core.render.colors;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C337 implements C387 {
   public static ServerData lastServer;
   private static boolean f2091;
   private static int f2092;
   private transient int f2093;
   private static String[] f2094 = new String[19];

   public C337() {
      int var4 = 1326779114;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 154700336:
            case 1878250680:
               var4 = 1475462592;
               this.f2093 = 111571977 ^ f2092;
               m2119(var4, 1451507252);
               return;
            case 1109805915:
               break;
            case 1879500744:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   public static ArrayList<String> getScoreboardLines() {
      Scoreboard var1;
      ScoreObjective var2;
      label114: {
         int var27 = 333711856;
         if (mc.theWorld == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1625272448) {
               return new ArrayList<>();
            }
         } else {
            label121: {
               label105:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                     case 109691045:
                        var27 = 1866982664;
                     case 1079547336:
                        var1 = mc.theWorld.getScoreboard();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 2050959427) {
                           break label121;
                        }

                        var27 ^= 1087825254;
                        if (var1 == null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 2089288561) {
                              int var31 = 2094365442 ^ var27;
                              return new ArrayList<>();
                           }
                           break label121;
                        }

                        label98:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                              case 8726442:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 338678880) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (343921653 ^ var27));

                                 int var30 = 1979115071 ^ var27;
                                 throw new RuntimeException("double");
                              case 204005188:
                                 var27 ^= 511151371;
                              case 364525067:
                                 break label98;
                              case 673354846:
                           }
                        }

                        byte var20 = (byte)(837193060 ^ var27);
                        var2 = var1.getObjectiveInDisplaySlot(var20);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1892390103) {
                           break label121;
                        }

                        var27 ^= 298566285;
                        if (var2 != null) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                                 case 79584430:
                                 default:
                                    break label121;
                                 case 146232710:
                                    break;
                                 case 240642812:
                                    int var29 = 647206227 ^ var27;
                                 case 265745776:
                                    break label114;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 23756609) {
                           int var28 = 581481828 ^ var27;
                           return new ArrayList<>();
                        }
                        break label105;
                     case 1543472012:
                        break;
                     case 2005998230:
                     default:
                        break label105;
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 23756609) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (519521404 ^ var27));

               int var10000 = 545788783 ^ var27;
               throw new RuntimeException("double");
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1708926110) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1896489292 ^ var27)) {
               int var32 = 1574630185 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 905369048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1975241076 ^ var27)) {
                  var32 = 1678999603 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1892390103 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1817686202 ^ var27)) {
                     var32 = 1964537280 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1153103434 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (519797683 ^ var27)) {
                        var32 = 45636530 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 2089288561 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (489761513 ^ var27)) {
                           var32 = 980655550 ^ var27;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 2050959427 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1590413947 ^ var27)) {
                              var32 = 541008827 ^ var27;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1625272448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (926049370 ^ var27)) {
                                 var32 = 1618054871 ^ var27;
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

      Stream var15 = var1.getSortedScores(var2).stream();
      Function var23 = var1x -> {
         int var11 = 710744713;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1390990409) {
            String var6 = var1x.getPlayerName();
            ScorePlayerTeam var4 = var1.getPlayersTeam(var6);
            String var8 = var1x.getPlayerName();
            return ScorePlayerTeam.formatPlayerName(var4, var8);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1240262598) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 499029055
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1390990409
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 198707326
            );

            throw new IllegalAccessException();
         }
      };
      Stream var16 = var15.map(var23);
      Collector var24 = Collectors.toList();
      return var16.collect(var24);
   }

   public static boolean serverCheck(String var0) {
      int var31;
      label218: {
         var31 = 1830250834;
         label207:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1757104787) {
            var31 = 606624216;
            if (mc.getCurrentServerData() == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 558026433) {
                  return false;
               }
               break label218;
            }

            var31 = m2119(var31, 1901691271);
            String var25 = var0.toLowerCase();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1416707334) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1416707334) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (953904032 ^ var31));

               int var52 = 1179175388 ^ var31;
               throw new IllegalAccessException("double");
            }

            var31 = 121514546 ^ var31;
            String var9;
            if (mc.isSingleplayer() != (1380971117 ^ var31)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1837132950) {
                  break label218;
               }

               var31 = 1464889513 ^ var31;
               var9 = jznljprpxc(m2101(), m2099(), var31);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 687609376) {
                  break label207;
               }

               var31 = m2119(var31, 351039637);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31) != 46707855) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var30) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                     case -1885367672:
                        var31 = m2119(var31, 1043947036);
                        break;
                     case 1119551096:
                        var31 = 664662914 ^ var31;
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 2119524969) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 2119524969) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (563840587 ^ var31));

                     int var10000 = 1218753012 ^ var31;
                     throw new RuntimeException("double");
                  }

                  var31 = m2119(var31, 624852316);
               }
            } else {
               var31 = 2123205057 ^ var31;
               var9 = mc.getCurrentServerData().serverIP.toLowerCase();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1712577889) {
                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1712577889) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1989166669 ^ var31)) {
                        int var50 = 1605894867 ^ var31;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1885367672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (881258530 ^ var31)) {
                           var50 = 428925067 ^ var31;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               var31 = 641116861 ^ var31;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1470531720) {
               var31 = 1973992448 ^ var31;
               StringBuilder var2 = new StringBuilder();
               String var23 = jznljprpxc(m2100(), m2099(), var31);
               StringBuilder var19 = var2.append(var23);
               String var21 = var19.append(var25).toString();
               if (var9.endsWith(var21) == (2136763665 ^ var31)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -85759861) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -85759861) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (1175822035 ^ var31));

                     int var46 = 1856456622 ^ var31;
                     throw new IOException("double");
                  }

                  var31 = 974639410 ^ var31;
                  if (var9.equals(var25) == (1162591267 ^ var31)) {
                     var31 = 1480245176 ^ var31;
                     byte var18 = (byte)(493945755 ^ var31);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -343401256) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -343401256) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (424504074 ^ var31));

                        int var45 = 269064564 ^ var31;
                        throw new IOException("double");
                     }

                     int var44 = 1209325269 ^ var31;
                     return (boolean)var18;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 710795546) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 710795546) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (1582303478 ^ var31));

                     int var43 = 1189562272 ^ var31;
                     throw new IllegalAccessException("double");
                  }

                  var31 = 775060765 ^ var31;
               } else {
                  var31 = m2119(var31, 338013231);
               }

               byte var57 = (byte)(1803141439 ^ var31);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1540229619) {
                  var31 = 1904669068 ^ var31;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31) != 72250535) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var29) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                        case -671513200:
                           var31 = 1669470939 ^ var31;
                           break;
                        case 1991212849:
                           var31 = 1470678415 ^ var31;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -873901237) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -873901237) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (349813174 ^ var31)) {
                              int var48 = 550628484 ^ var31;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -671513200 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (827564183 ^ var31)) {
                                 var48 = 78772054 ^ var31;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     int var47 = 739835687 ^ var31;
                     return (boolean)var57;
                  }
               }
            }
            break label218;
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 687609376) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1073017202 ^ var31)) {
               int var41 = 1053677972 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1757104787 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (695684863 ^ var31)) {
                  var41 = 1280450606 ^ var31;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1540229619) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (902503869 ^ var31)) {
            int var53 = 76080777 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 558026433 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (714313030 ^ var31)) {
               var53 = 1818815880 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1470531720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1864682976 ^ var31)) {
                  var53 = 2089679646 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1837132950 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (67488742 ^ var31)) {
                     var53 = 401959626 ^ var31;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   public static boolean isGeniuneHypixel() {
      int var7;
      label91: {
         var7 = 1239691775;
         if (isOnHypixel()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1327599610) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1327599610) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 745594359);

               throw new RuntimeException("double");
            }

            var7 = 1227118051;
            if (!f2091) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1227009818) {
                  var7 = 950933608;
                  byte var2 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -982465727) {
                     var7 = 2002692322;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7) != 122097771) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var6) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var7)) {
                           case -1158330605:
                              var7 = m2119(var7, 1079371450);
                              break;
                           case 1363559065:
                              var7 = m2119(var7, 488867339);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1202031935) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1202031935) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != (421248894 ^ var7));

                           int var10 = 68553540 ^ var7;
                           throw new IOException("double");
                        }

                        int var10000 = 1763109275 ^ var7;
                        return (boolean)var2;
                     }
                  }
               }
               break label91;
            }

            var7 = 1814993779;
         } else {
            var7 = 1814993779;
         }

         byte var17 = (byte)(1814993779 ^ var7);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1635048347) {
            int var16 = 842218672 ^ var7;
            return (boolean)var17;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -252887526) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2012172157 ^ var7)) {
            int var11 = 209205328 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1635048347 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1213660629 ^ var7)) {
               var11 = 1848519855 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -982465727 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (510048677 ^ var7)) {
                  var11 = 764873178 ^ var7;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1227009818 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1269878190 ^ var7)) {
                     var11 = 1933531285 ^ var7;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1363559065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1638320003 ^ var7)) {
                        var11 = 335478547 ^ var7;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean isOnHypixel() {
      int var47;
      label301: {
         label333: {
            label299: {
               label334: {
                  var47 = 290512231;
                  if (!mc.isSingleplayer()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1970869448) {
                        break label334;
                     }

                     var47 = 1991312483;
                     if (mc.getCurrentServerData() == null) {
                        var47 = 122282233;
                        return (boolean)((byte)(122282233 ^ var47));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1249369317) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1249369317) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1333262482
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2031874281
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1098403126
                        );

                        throw new IllegalAccessException("double");
                     }

                     var47 = 1854490579;
                     if (mc.getCurrentServerData().serverIP == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1951022747) {
                           var47 = 122282233;
                           return (boolean)((byte)(122282233 ^ var47));
                        }
                        break label334;
                     }

                     label295:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                           case 103388577:
                              var47 = 915375213;
                           case 207430290:
                              ArrayList var2 = getScoreboardLines();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1266932887) {
                                 break label334;
                              }

                              var47 ^= 76148629;
                              if (var2.isEmpty() == (839281656 ^ var47)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1875681343) {
                                    break label299;
                                 }

                                 var47 = 1883836025 ^ var47;
                                 byte var1 = (byte)(1112499585 ^ var47);
                                 String var3 = (String)var2.get(var1);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 310062090) {
                                    break label333;
                                 }

                                 var47 = 159070178 ^ var47;
                                 String var40 = jznljprpxc(m2102(), m2099(), var47);
                                 if (var3.equals(var40) != (1261720163 ^ var47)) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                          case 28644523:
                                             var47 ^= 1679240318;
                                             return (boolean)((byte)(790855196 ^ var47));
                                          case 1088460585:
                                          default:
                                             break label301;
                                          case 1503530114:
                                             return (boolean)((byte)(790855196 ^ var47));
                                          case 1579085916:
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1503826714) {
                                    break label334;
                                 }

                                 var47 = 1570037740 ^ var47;
                                 String var41 = jznljprpxc(m2105(), m2099(), var47);
                                 if (var3.equals(var41) != (379620751 ^ var47)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1258001288) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1258001288) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (2109032567 ^ var47));

                                       int var10000 = 918260170 ^ var47;
                                       throw new IllegalAccessException("double");
                                    }

                                    var47 = 964948882 ^ var47;
                                    return (boolean)((byte)(790855196 ^ var47));
                                 }

                                 var47 = m2119(var47, 134987386);
                              } else {
                                 var47 = 749557773 ^ var47;
                              }

                              String var44 = mc.getCurrentServerData().serverIP.toLowerCase();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -178675800) {
                                 break label333;
                              }

                              var47 ^= 949811267;
                              String var42 = jznljprpxc(m2103(), m2099(), var47);
                              if (var44.contains(var42) == (641190838 ^ var47)) {
                                 var47 = 1664960505 ^ var47;
                                 return (boolean)((byte)(1158319183 ^ var47));
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 834559409) {
                                 break label333;
                              }

                              var47 ^= 1651097241;
                              if (mc.thePlayer == null) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 586393978) {
                                    var47 = 254386215 ^ var47;
                                    return (boolean)((byte)(1266144521 ^ var47));
                                 }
                                 break label333;
                              }

                              var47 = m2119(var47, 152102687);
                              String var4 = mc.thePlayer.getClientBrand();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1786024322) {
                                 break label301;
                              }

                              var47 ^= 1930039202;
                              if (var4 != null) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -232461167) {
                                    break label295;
                                 }

                                 var47 = 160763378 ^ var47;
                                 String var43 = jznljprpxc(m2104(), m2099(), var47);
                                 if (var4.startsWith(var43) != (936480864 ^ var47)) {
                                    label225:
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1098087679) {
                                       var47 ^= 808908693;
                                       byte var37 = (byte)(132605940 ^ var47);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1060847528) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1060847528) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1367324827 ^ var47));

                                          int var60 = 1962360557 ^ var47;
                                          throw new IllegalAccessException("double");
                                       }

                                       label232:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                             case 124319378:
                                                var47 ^= 175201195;
                                             case 243713705:
                                                break label232;
                                             case 1166006373:
                                                break;
                                             case 2017407261:
                                             default:
                                                break label225;
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 173218144) {
                                             throw null;
                                          }

                                          throw new IOException();
                                       } catch (IOException var48) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                                             case 1412087538:
                                                var47 = 1950248082 ^ var47;
                                                break;
                                             case 1823597296:
                                                var47 = 858588946 ^ var47;
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -170272159) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 416652227) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (450749223 ^ var47)) {
                                                   int var58 = 1473073232 ^ var47;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -170272159
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1639100465 ^ var47)) {
                                                      var58 = 583178712 ^ var47;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          m2119(var47, 1570867252);
                                          return (boolean)var37;
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1098087679) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1486236226 ^ var47));

                                    int var57 = 141263736 ^ var47;
                                    throw new IOException("double");
                                 }

                                 var47 = 368633415 ^ var47;
                              } else {
                                 var47 ^= 476965813;
                              }

                              byte var76 = (byte)(573142567 ^ var47);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 290173241) {
                                 int var61 = 1093911903 ^ var47;
                                 return (boolean)var76;
                              }
                              break label334;
                           case 121234495:
                           default:
                              break label299;
                           case 957357997:
                        }
                     }
                  } else {
                     label259:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                           case 26000807:
                              var47 = 122282233;
                              return (boolean)((byte)(122282233 ^ var47));
                           case 1648311495:
                              break;
                           case 1934201652:
                           default:
                              break label259;
                           case 2110661936:
                              return (boolean)((byte)(122282233 ^ var47));
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -232461167) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1593612218 ^ var47));

                  int var75 = 1183943172 ^ var47;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1970869448) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1784521053 ^ var47)) {
                     int var68 = 1086970245 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 290173241 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1368209773 ^ var47)) {
                        var68 = 1660824734 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1539221570 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (159088283 ^ var47)) {
                           var68 = 1847644091 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1951022747 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (919606668 ^ var47)) {
                              var68 = 1004471178 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1412087538 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1106626826 ^ var47)) {
                                 var68 = 1851118138 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1266932887 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (612833364 ^ var47)
                                    )
                                  {
                                    var68 = 1482228155 ^ var47;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1503826714
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (750810021 ^ var47)) {
                                       var68 = 274918788 ^ var47;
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

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1875681343) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1452738334 ^ var47));

            int var56 = 1117444457 ^ var47;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -178675800) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1877590957 ^ var47)) {
               int var64 = 996600025 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 310062090 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (822873451 ^ var47)) {
                  var64 = 1436560676 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 834559409 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1353893982 ^ var47)) {
                     var64 = 503008515 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 586393978 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (867680195 ^ var47)) {
                        var64 = 1430404550 ^ var47;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1786024322) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1282085642 ^ var47)) {
            int var62 = 1133499034 ^ var47;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 978257864 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2114488812 ^ var47)) {
               var62 = 653519592 ^ var47;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public static boolean hasPlayerCountInfo() {
      int var18;
      label148: {
         var18 = 1832862256;
         Iterator var2 = getScoreboardLines().iterator();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1777996163) {
            var18 = 897763953;

            while (var2.hasNext() != (897763953 ^ var18)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1407822967) {
                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1972132421) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1531749320 ^ var18)) {
                        int var28 = 1856649861 ^ var18;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1407822967 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1376915561 ^ var18)) {
                           var28 = 499245653 ^ var18;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               var18 = 1800769894 ^ var18;
               String var3 = (String)var2.next();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -155526982) {
                  break label148;
               }

               var18 = 396873248 ^ var18;
               String var1 = jznljprpxc(m2106(), m2099(), var18);
               if (var3.matches(var1) != (1232114999 ^ var18)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1266985402) {
                     var18 = 1971315579 ^ var18;
                     return (boolean)((byte)(1007646285 ^ var18));
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1266985402) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != (438387645 ^ var18));

                  int var23 = 1309451230 ^ var18;
                  throw new RuntimeException("double");
               }

               var18 = 67592874 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1807727850) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1807727850) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != (1812806337 ^ var18));

                  int var10000 = 184738684 ^ var18;
                  throw new IllegalAccessException("double");
               }

               var18 = 85568865 ^ var18;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18) != 206936102) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var17) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var18)) {
                     case -1972132421:
                        var18 = 663089852 ^ var18;
                        break;
                     case 1131599842:
                        var18 = 514186487 ^ var18;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1235472294) {
                     break label148;
                  }

                  var18 = 1665748090 ^ var18;
               }
            }

            label117:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                  case 128802232:
                     var18 ^= 1669249714;
                     return (boolean)((byte)(1459384515 ^ var18));
                  case 231672027:
                     break;
                  case 472398438:
                     return (boolean)((byte)(1459384515 ^ var18));
                  case 1131324275:
                  default:
                     break label117;
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1777996163) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != (2122166968 ^ var18));

         int var30 = 524383922 ^ var18;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -155526982) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1658803418 ^ var18)) {
            int var24 = 2051806909 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -528764319 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1283520481 ^ var18)) {
               var24 = 2017970460 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1235472294 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1101018418 ^ var18)) {
                  var24 = 491305751 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1209825766 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (217280298 ^ var18)) {
                     var24 = 1352387278 ^ var18;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public static boolean isPreGame() {
      return hasPlayerCountInfo();
   }

   public static boolean isInLobby() {
      int var43 = 338392013;
      if (mc.theWorld == null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -1587831192) {
            return true;
         }
      } else {
         label312: {
            label271: {
               label288: {
                  var43 = m2119(var43, 1445413529);
                  Iterator var2 = getScoreboardLines().iterator();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 274827938) {
                     for (var43 = 1565395221 ^ var43; var2.hasNext() != (524433473 ^ var43); var43 = 961422588 ^ var43) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -99499512) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -99499512) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != (572058923 ^ var43));

                           int var61 = 333777457 ^ var43;
                           throw new IOException("double");
                        }

                        var43 = 822205242 ^ var43;
                        String var3 = (String)var2.next();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1914641369) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1914641369) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (2067898816 ^ var43)) {
                                 int var59 = 1239350326 ^ var43;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -941460983 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (842133248 ^ var43)) {
                                    var59 = 886931775 ^ var43;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        var43 = 371880938 ^ var43;
                        String var4 = StringUtils.stripControlCodes(var3).toLowerCase();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1018395511) {
                           break label288;
                        }

                        var43 ^= 492510595;
                        String var1 = jznljprpxc(m2107(), m2099(), var43);
                        if (var4.contains(var1) != (624069906 ^ var43)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 697591953) {
                              var43 = 1672146601 ^ var43;
                              return (boolean)((byte)(1184392122 ^ var43));
                           }
                           break label288;
                        }

                        var43 = m2119(var43, 665310078);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 346747744) {
                           break label271;
                        }

                        var43 = m2119(var43, 979963949);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43) != 241758049) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var45) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var43)) {
                              case -941460983:
                                 var43 = 519066364 ^ var43;
                                 break;
                              case 1036702336:
                                 var43 = 565528301 ^ var43;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 811656681) {
                              break label312;
                           }
                        }
                     }

                     var43 = m2119(var43, 1085476992);
                     List var38 = mc.theWorld.getLoadedEntityList();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -7780854) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -7780854) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (376277212 ^ var43)) {
                              int var75 = 52615584 ^ var43;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -2013464264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (2092601667 ^ var43)) {
                                 var75 = 2009088884 ^ var43;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 581824232 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1291012553 ^ var43)) {
                                    var75 = 1799649929 ^ var43;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }

                     var43 = 1214770991 ^ var43;
                     int var39 = (byte)(395757550 ^ var43);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1128906896) {
                        break label288;
                     }

                     var43 ^= 812189477;

                     label250:
                     while (true) {
                        int var35 = var38.size();
                        if (var39 >= var35) {
                           var43 = m2119(var43, 205188776);
                           return (boolean)((byte)(734342755 ^ var43));
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1073612377) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1073612377) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != (164991386 ^ var43));

                           int var69 = 592763985 ^ var43;
                           throw new IllegalAccessException("double");
                        }

                        var43 = 1276910429 ^ var43;
                        Entity var40 = (Entity)var38.get(var39);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1595858099) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1595858099) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1820038062 ^ var43)) {
                                 int var67 = 1733764271 ^ var43;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1036702336 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1128121757 ^ var43)
                                    )
                                  {
                                    var67 = 242947523 ^ var43;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        var43 = 695348426 ^ var43;
                        if (var40 != null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 344963810) {
                              break label271;
                           }

                           var43 = 935344828 ^ var43;
                           String var30 = var40.getName();
                           String var37 = jznljprpxc(m2108(), m2099(), var43);
                           if (var30.equals(var37) != (1968295392 ^ var43)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -1433506045) {
                                 var43 = 291051058 ^ var43;
                                 return (boolean)((byte)(1678302163 ^ var43));
                              }
                              break label288;
                           }

                           var43 = m2119(var43, 389933362);
                        } else {
                           var43 = m2119(var43, 553505678);
                        }

                        var39 += 1651254483 ^ var43;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 325133971) {
                           break;
                        }

                        var43 = m2119(var43, 1922284533);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43) != 15684772) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var44) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var43)) {
                              case -2013464264:
                                 var43 = m2119(var43, 1477179024);
                                 break;
                              case 581824232:
                                 var43 = m2119(var43, 1285674090);
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1201884602) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1201884602) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != (1315399848 ^ var43));

                              int var64 = 952751737 ^ var43;
                              throw new IOException("double");
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43)) {
                                 case 76569669:
                                    break;
                                 case 223986726:
                                    var43 ^= 1863035260;
                                    continue label250;
                                 case 288374622:
                                 default:
                                    break label288;
                                 case 644551394:
                                    continue label250;
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 274827938) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1106203437 ^ var43)) {
                        int var65 = 1457816129 ^ var43;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 325133971 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (931463216 ^ var43)) {
                           var65 = 531381457 ^ var43;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1018395511) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (839842295 ^ var43)) {
                     int var70 = 1021731995 ^ var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -1128906896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (708261323 ^ var43)) {
                        var70 = 1760685387 ^ var43;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -1433506045 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (203601847 ^ var43)) {
                           var70 = 1854447689 ^ var43;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 697591953 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1889785118 ^ var43)) {
                              var70 = 84414785 ^ var43;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -7969687 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1364752813 ^ var43)) {
                                 var70 = 2036530860 ^ var43;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 344963810) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (2045720130 ^ var43)) {
                  int var62 = 1580468454 ^ var43;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 346747744 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (931223144 ^ var43)) {
                     var62 = 1620364161 ^ var43;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1587831192) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1573549762 ^ var43)) {
            int var10000 = 1697443201 ^ var43;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 811656681 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1466725871 ^ var43)) {
               var10000 = 157924294 ^ var43;
               throw new IOException("double");
            }
         }
      }
   }

   public static boolean isHostsRedirectingHypixel() throws IOException {
      int var22;
      label119: {
         label126: {
            var22 = 850244131;
            StringBuilder var0 = new StringBuilder();
            String var13 = System.getenv(jznljprpxc(m2109(), m2099(), var22));
            StringBuilder var2 = var0.append(var13);
            String var14 = jznljprpxc(m2110(), m2099(), var22);
            String var4 = var2.append(var14).toString();
            String[] var16 = new String[0];
            Path var1 = Paths.get(var4, var16);
            label107:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1787981543) {
               var22 = 738886621;
               LinkOption[] var18 = new LinkOption[0];
               if (!Files.notExists(var1, var18)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1616125673) {
                     break label119;
                  }

                  var22 = 1085438345;
                  Stream var9 = Files.lines(var1);
                  Predicate var19 = var0x -> {
                     int var7 = 2019794029;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1021516949) {
                        var7 = 191935147;
                        String var3 = var0x.toLowerCase();
                        String var2x = jznljprpxc(m2118(), m2099(), var7);
                        return var3.contains(var2x);
                     } else {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1535481176) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1902677581
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1021516949
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1780021255
                        );

                        throw new IOException();
                     }
                  };
                  if (var9.anyMatch(var19)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 93572170) {
                        var22 = 716549007;
                        byte var11 = 1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1437424761) {
                           var22 = 650988302;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 187557798) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var23) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                                 case 912939121:
                                    var22 = 816263940;
                                    break;
                                 case 1593282083:
                                    var22 = m2119(var22, 1534706368);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2059823071) {
                              m2119(var22, 609740480);
                              return (boolean)var11;
                           }
                           break label126;
                        }
                     }
                     break label107;
                  }

                  label99:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                        case 223972299:
                           var22 = 857743114;
                        case 666753570:
                           break label99;
                        case 1704500877:
                           break;
                        case 1911286879:
                        default:
                           break label119;
                     }
                  }
               } else {
                  label114:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                        case 89420662:
                           var22 = 857743114;
                           break label114;
                        case 500791962:
                        default:
                           break label126;
                        case 1488975749:
                           break;
                        case 2002362800:
                           break label114;
                     }
                  }
               }

               byte var34 = (byte)(857743114 ^ var22);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1727989679) {
                  int var33 = 667994830 ^ var22;
                  return (boolean)var34;
               }
               break label126;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1593282083) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2088373505 ^ var22)) {
                  int var10000 = 230844226 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 912939121 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1034606179 ^ var22)) {
                     var10000 = 1925774248 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1787981543 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1298095053 ^ var22)) {
                        var10000 = 1680059616 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1437424761 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1494053724 ^ var22)) {
                           var10000 = 2073980711 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 93572170 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1536045149 ^ var22)) {
                              var10000 = 1293360446 ^ var22;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2059823071) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (168834943 ^ var22)) {
               int var31 = 1478948290 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1727989679 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (272577227 ^ var22)) {
                  var31 = 510506787 ^ var22;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1484345824) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1586867098 ^ var22)) {
            int var29 = 1082588697 ^ var22;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1616125673 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1003375645 ^ var22)) {
               var29 = 1532351186 ^ var22;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public static void updateRedirecting() throws IOException {
      int var3 = 295007833;
      f2091 = isHostsRedirectingHypixel();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1934904632) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 2097852600) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 907776685
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1934904632
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1645970598
         );

         throw new IllegalAccessException();
      }
   }

   public static boolean isOnSameTeam(EntityLivingBase var0) {
      int var10 = 752691142;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1726561841) {
         var10 = 1949432968;
         if (!(var0 instanceof EntityPlayer)) {
            m2119(var10, 393682796);
            return C294.hasTeamColor(var0);
         } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1584405437) {
            return C294.isSameTeam((EntityPlayer)var0);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1584405437) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 387337502);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 439820067) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1170833429
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1726561841
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2028100933
         );

         throw new IllegalAccessException();
      }
   }

   public static int getBedwarsStatus() {
      int var63 = 1212926774;
      if (mc.theWorld == null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 1113479602) {
            return -1;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1113479602) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1041122451);

            throw new IOException("double");
         }
      } else {
         label337: {
            label377: {
               label370: {
                  label333: {
                     label332: {
                        label331:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63)) {
                              case 202543603:
                                 var63 = 34232538;
                              case 826197881:
                                 Scoreboard var2 = mc.theWorld.getScoreboard();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 273860304) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 273860304) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1938416722 ^ var63)) {
                                          int var98 = 1342133205 ^ var63;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 1051842664
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1120957675 ^ var63)) {
                                             var98 = 1100768648 ^ var63;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 var63 = 1090441673 ^ var63;
                                 if (var2 == null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 396642458) {
                                       var63 = 1991795121 ^ var63;
                                       return (byte)(-877455523 ^ var63);
                                    }
                                    break label370;
                                 }

                                 var63 ^= 2004136816;
                                 byte var1 = (byte)(897596002 ^ var63);
                                 ScoreObjective var3 = var2.getObjectiveInDisplaySlot(var1);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1409166567) {
                                    break label332;
                                 }

                                 var63 = 1767548940 ^ var63;
                                 if (var3 == null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -422276230) {
                                       var63 = 1082175120 ^ var63;
                                       return (byte)(-475675904 ^ var63);
                                    }
                                    break label377;
                                 }

                                 var63 = m2119(var63, 851905928);
                                 String var19 = m2096(var3.getDisplayName());
                                 String var51 = jznljprpxc(m2111(), m2099(), var63);
                                 if (var19.contains(var51) == (1847435239 ^ var63)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 1894580027) {
                                       var63 = 1774953706 ^ var63;
                                       return (byte)(-131480334 ^ var63);
                                    }
                                    break label331;
                                 }

                                 var63 = m2119(var63, 721467226);
                                 Iterator var4 = getScoreboardLines().iterator();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 686376426) {
                                    break label333;
                                 }

                                 for (var63 = 811602353 ^ var63; var4.hasNext() != (1971140876 ^ var63); var63 = 979852246 ^ var63) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1410742173) {
                                       break label332;
                                    }

                                    var63 = 1063919663 ^ var63;
                                    String var5 = (String)var4.next();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1354287386) {
                                       break label377;
                                    }

                                    var63 = 1865781654 ^ var63;
                                    String var60 = m2096(var5);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 689194409) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 689194409) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (154697057 ^ var63));

                                       int var80 = 1014543366 ^ var63;
                                       throw new RuntimeException("double");
                                    }

                                    var63 = 1996111041 ^ var63;
                                    String var52 = jznljprpxc(m2112(), m2099(), var63);
                                    String[] var6 = var60.split(var52);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1631214686) {
                                       break label331;
                                    }

                                    var63 = 1293339131 ^ var63;
                                    int var35 = var6.length;
                                    byte var53 = (byte)(516849038 ^ var63);
                                    if (var35 <= var53) {
                                       var63 = m2119(var63, 2010243954);
                                       String var54 = jznljprpxc(m2114(), m2099(), var63);
                                       if (var60.equals(var54) != (1763679997 ^ var63)) {
                                          var63 = m2119(var63, 2007735676);
                                          return (byte)(515113856 ^ var63);
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1224538091) {
                                          break label370;
                                       }

                                       var63 = 1492535670 ^ var63;
                                       String var55 = jznljprpxc(m2117(), m2099(), var63);
                                       if (var60.startsWith(var55) != (837408651 ^ var63)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1890665383) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1890665383) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (1241858192 ^ var63));

                                             int var79 = 300504834 ^ var63;
                                             throw new RuntimeException("double");
                                          }

                                          var63 = 794678282 ^ var63;
                                          return (byte)(515113856 ^ var63);
                                       }

                                       var63 = m2119(var63, 1824856835);
                                       String var56 = jznljprpxc(m2113(), m2099(), var63);
                                       if (var60.startsWith(var56) != (1563217032 ^ var63)) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63)) {
                                                case 75927915:
                                                   var63 ^= 1063267997;
                                                   return (byte)(1649205783 ^ var63);
                                                case 783857648:
                                                   break;
                                                case 1485802653:
                                                   return (byte)(1649205783 ^ var63);
                                                case 1507383120:
                                                default:
                                                   break label333;
                                             }
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -379165630) {
                                          break label337;
                                       }

                                       var63 = 802249756 ^ var63;
                                       String var57 = jznljprpxc(m2116(), m2099(), var63);
                                       if (var60.startsWith(var57) != (1929220244 ^ var63)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -1746107229) {
                                             var63 = 280064641 ^ var63;
                                             return (byte)(1649205783 ^ var63);
                                          }
                                          break label331;
                                       }

                                       var63 = m2119(var63, 2008899042);
                                    } else {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -160174984) {
                                          break label337;
                                       }

                                       var63 = 1884959682 ^ var63;
                                       byte var58 = (byte)(1855213132 ^ var63);
                                       String var47 = var6[var58];
                                       String var59 = jznljprpxc(m2115(), m2099(), var63);
                                       if (var47.startsWith(var59) != (1855213133 ^ var63)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 1956803179) {
                                             var63 = 964506900 ^ var63;
                                             return (byte)(1474919257 ^ var63);
                                          }
                                          break label377;
                                       }

                                       label317:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63)) {
                                             case 104806689:
                                                var63 ^= 1809089339;
                                                break label317;
                                             case 855117846:
                                                break;
                                             case 1048941335:
                                                break label317;
                                             case 1711154245:
                                             default:
                                                break label377;
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 705063856) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 705063856) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (148142073 ^ var63));

                                       int var10000 = 1227795645 ^ var63;
                                       throw new IllegalAccessException("double");
                                    }

                                    var63 = 1623401414 ^ var63;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63) != 78642166) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var64) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var63)) {
                                          case -1245987222:
                                             var63 = 430773527 ^ var63;
                                             break;
                                          case 740259203:
                                             var63 = 714706026 ^ var63;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 2027099858) {
                                          break label331;
                                       }
                                    }
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63)) {
                                       case 61008890:
                                          var63 ^= 2025159578;
                                          return (byte)(-231228055 ^ var63);
                                       case 914910116:
                                          break;
                                       case 1140547420:
                                       default:
                                          break label370;
                                       case 1694609552:
                                          return (byte)(-231228055 ^ var63);
                                    }
                                 }
                              case 1754815301:
                                 break;
                              case 2113168634:
                              default:
                                 break label331;
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1746107229) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (808869577 ^ var63)) {
                              int var82 = 1560399980 ^ var63;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 2027099858 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (968615768 ^ var63)) {
                                 var82 = 214772765 ^ var63;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -1631214686
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1004038715 ^ var63)) {
                                    var82 = 1000247805 ^ var63;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 740259203
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1822547618 ^ var63)) {
                                       var82 = 1737905541 ^ var63;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -1088186245
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1709202642 ^ var63)) {
                                          var82 = 1461605383 ^ var63;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 1849824432
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (833475413 ^ var63)) {
                                             var82 = 2106917088 ^ var63;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 308744363
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (381082342 ^ var63)) {
                                                var82 = 1194392002 ^ var63;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 1894580027
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (842966565 ^ var63)) {
                                                   var82 = 1051922209 ^ var63;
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

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1085547830) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (298034813 ^ var63)) {
                           int var93 = 1074508389 ^ var63;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -1409166567 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1114830004 ^ var63)) {
                              var93 = 139809244 ^ var63;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -1410742173 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1802402660 ^ var63)) {
                                 var93 = 1060137889 ^ var63;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 686376426) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (1876887488 ^ var63));

                  int var81 = 1308568601 ^ var63;
                  throw new RuntimeException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1224538091) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (904481100 ^ var63)) {
                     int var96 = 25175754 ^ var63;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 396642458 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (189661953 ^ var63)) {
                        var96 = 1849206435 ^ var63;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1354287386) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1459266826 ^ var63)) {
                  int var90 = 1741146586 ^ var63;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 1956803179 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (46470990 ^ var63)) {
                     var90 = 479752398 ^ var63;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -422276230 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (705480216 ^ var63)) {
                        var90 = 229106463 ^ var63;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1245987222) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1192956560 ^ var63)) {
               int var76 = 494559324 ^ var63;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -379165630 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (2145665061 ^ var63)) {
                  var76 = 171349977 ^ var63;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -160174984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (32981493 ^ var63)) {
                     var76 = 1906908265 ^ var63;
                     throw new IOException("double");
                  }
               }
            }
         }
      }
   }

   public static boolean isBedwars() {
      int var5 = 75332611;
      int var0 = getBedwarsStatus();
      byte var1 = 2;
      if (var0 == var1) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 602660888) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 602660888) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 292938947);

            throw new IllegalAccessException("double");
         }

         var5 = 1264950173;
         byte var2 = 1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1529666794) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1529666794) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 919272700);

            throw new IllegalAccessException("double");
         }

         var5 = m2119(var5, 206185083);

         try {
            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var5) != 166477570) {
               throw null;
            }

            throw new IllegalAccessException();
         } catch (IllegalAccessException var6) {
            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var5)) {
               case -1992349861:
                  var5 = 411028903 ^ var5;
                  break;
               case 964546354:
                  var5 = 779587754 ^ var5;
                  break;
               default:
                  throw new IllegalAccessException("Error in hash");
            }
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1254181475) {
            int var10000 = 676660025 ^ var5;
            return (boolean)var2;
         }
      } else {
         var5 = m2119(var5, 350544688);
         byte var16 = (byte)(278503219 ^ var5);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -2066941544) {
            int var15 = 1368700230 ^ var5;
            return (boolean)var16;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 964546354) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1202397853 ^ var5)) {
            int var10 = 1299291750 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1992349861 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (180321580 ^ var5)) {
               var10 = 1877050810 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -2066941544 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1415883764 ^ var5)) {
                  var10 = 547378622 ^ var5;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1254181475 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1653790331 ^ var5)) {
                     var10 = 273037634 ^ var5;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 141120426 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (740783204 ^ var5)) {
                        var10 = 842147203 ^ var5;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   private static String m2096(String var0) {
      int var5 = 1384994376;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1804946878) {
         return StringUtils.stripControlCodes(var0);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1804946878) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2098965141
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 986038392
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 218230869
         );

         throw new RuntimeException();
      }
   }

   static {
      f2094[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2094[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2094[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2094[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2094[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2094[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2094[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2094[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2094[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2094[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2094[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2094[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2094[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2094[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2094[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2094[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2094[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2094[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2094[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(1663277377670641191L).nextInt();
      f2092 = -413549564 ^ var3;
   }

   public static String jznljprpxc(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2099() {
      return new byte[]{
         24,
         125,
         65,
         43,
         78,
         73,
         30,
         82,
         94,
         87,
         68,
         122,
         107,
         117,
         67,
         125,
         122,
         37,
         32,
         102,
         90,
         13,
         67,
         7,
         16,
         122,
         65,
         74,
         48,
         38,
         62,
         15,
         115,
         66,
         22,
         15,
         67,
         109,
         92,
         30,
         117,
         71,
         40,
         40,
         67,
         31,
         28,
         99,
         40,
         55,
         4,
         49,
         12,
         56,
         30,
         39,
         91,
         95,
         112,
         91,
         121,
         71,
         112,
         19,
         110,
         114,
         16,
         15,
         49,
         125,
         57,
         30,
         68,
         57,
         41,
         127,
         41,
         67,
         110,
         46,
         75,
         116,
         32,
         86,
         78,
         35,
         119,
         12,
         101,
         33,
         93,
         67,
         25,
         77,
         29,
         61,
         51,
         52,
         31,
         75,
         107,
         124,
         27,
         17,
         100,
         35,
         111,
         15,
         58,
         68,
         18,
         104,
         117,
         28,
         50,
         35,
         67,
         124,
         82,
         106
      };
   }

   private static byte[] m2100() {
      return new byte[]{-44, -77, 114, 51};
   }

   private static byte[] m2101() {
      return new byte[0];
   }

   private static byte[] m2102() {
      return new byte[]{
         -41,
         -80,
         119,
         -67,
         121,
         30,
         46,
         20,
         104,
         19,
         117,
         63,
         93,
         106,
         116,
         39,
         74,
         109,
         22,
         37,
         107,
         86,
         117,
         78,
         39,
         45,
         113,
         23,
         6,
         59,
         15,
         83,
         69,
         22,
         -7,
         1,
         -84,
         -34,
         106,
         -118,
         68,
         16,
         30,
         109
      };
   }

   private static byte[] m2103() {
      return new byte[]{-48, -74, 112, 114, 119, 0, 38, 17, 102, 8, 112, 51, 90, 41, 115, 41};
   }

   private static byte[] m2104() {
      return new byte[]{
         -33,
         -79,
         119,
         87,
         118,
         0,
         38,
         20,
         106,
         7,
         119,
         52,
         95,
         40,
         115,
         41,
         76,
         49,
         25,
         23,
         108,
         76,
         123,
         89,
         40,
         43,
         117,
         22,
         3,
         117,
         10,
         116,
         67,
         21,
         32,
         73,
         122,
         58
      };
   }

   private static byte[] m2105() {
      return new byte[]{
         -43,
         -75,
         120,
         -70,
         124,
         28,
         41,
         16,
         111,
         19,
         115,
         52,
         93,
         105,
         115,
         34,
         79,
         109,
         19,
         33,
         99,
         82,
         113,
         79,
         39,
         42,
         112,
         21,
         7,
         49,
         8,
         83,
         67,
         16,
         35,
         -103,
         112,
         61,
         101,
         -113,
         71,
         18,
         31,
         105
      };
   }

   private static byte[] m2106() {
      return new byte[]{
         -41,
         -80,
         114,
         55,
         127,
         82,
         42,
         59,
         103,
         2,
         117,
         41,
         88,
         62,
         114,
         41,
         78,
         110,
         25,
         44,
         107,
         5,
         112,
         21,
         33,
         -20,
         117,
         18,
         9,
         67,
         15,
         89,
         64,
         91,
         39,
         17,
         119,
         8,
         101,
         67,
         68,
         94,
         27,
         52,
         114,
         4
      };
   }

   private static byte[] m2107() {
      return new byte[]{-48, -80, 117, 119, 120, 31, 39, 0, 104, 3, 118, 55};
   }

   private static byte[] m2108() {
      return new byte[]{
         -41,
         -69,
         119,
         -76,
         124,
         21,
         43,
         -58,
         103,
         9,
         117,
         0,
         93,
         1,
         113,
         13,
         79,
         85,
         25,
         31,
         107,
         20,
         117,
         107,
         34,
         12,
         116,
         89,
         9,
         68,
         15,
         122,
         69,
         59,
         36,
         111
      };
   }

   private static byte[] m2109() {
      return new byte[]{-34, -73, 113, 74, 122, 4, 47, 18, 111, 27, 113, 47, 89, 44, 119, 8, 73, 102, 24, 58, 106, 73, 119, 86};
   }

   private static byte[] m2110() {
      return new byte[]{
         -34,
         -73,
         113,
         69,
         122,
         42,
         47,
         8,
         111,
         1,
         113,
         46,
         89,
         46,
         119,
         59,
         73,
         103,
         24,
         15,
         106,
         108,
         119,
         74,
         33,
         58,
         112,
         6,
         5,
         115,
         12,
         86,
         71,
         64,
         37,
         12,
         123,
         4,
         108,
         72,
         65,
         1,
         25,
         114,
         114,
         81,
         41,
         54,
         26,
         113,
         48,
         115,
         63,
         85,
         38,
         119,
         107,
         25,
         68,
         12,
         72,
         40,
         65,
         67,
         91,
         45,
         34,
         72,
         5,
         56,
         10,
         92
      };
   }

   private static byte[] m2111() {
      return new byte[]{-41, -70, 117, 94, 122, 63, 43, 36, 109, 78, 117, 21, 95, 3, 119, 28, 79, 68};
   }

   private static byte[] m2112() {
      return new byte[]{-41, -74, 113, 61, 121, 88};
   }

   private static byte[] m2113() {
      return new byte[]{-41, -73, 119, 74, 124, 88, 41, 48, 109, 0, 117, 43, 93, 124};
   }

   private static byte[] m2114() {
      return new byte[]{-41, -75, 119, 79, 120, 31, 39, 2, 103, 20, 117, 36, 93, 40, 117, 45, 67, 50, 25, 127, 107, 20};
   }

   private static byte[] m2115() {
      return new byte[]{-41, -70, 116, 82};
   }

   private static byte[] m2116() {
      return new byte[]{-41, -69, 115, 80, 124, 91, 46, 34, 106, 15, 117, 54, 89, 41, 113, 117};
   }

   private static byte[] m2117() {
      return new byte[]{-34, -79, 118, 76, 126, 5, 40, 6, 111, 29, 119, 57, 95, 44, 123, 37, 79, 115, 24, 117, 109, 80, 115, 81};
   }

   private static byte[] m2118() {
      return new byte[]{-41, -69, 112, 122, 125, 5, 47, 22, 105, 15, 125, 51, 82, 35, 118, 32};
   }

   private static int m2119(int var0, int var1) {
      return var1 ^ var0;
   }
}
