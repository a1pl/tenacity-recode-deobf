package a.core.render.fonts;

import java.awt.Color;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C294 {
   private static final Minecraft f1731;
   private static int f1732;
   private transient int f1733;
   private static String[] f1734 = new String[13];

   public C294() {
      int var4 = 1684120961;
      this.f1733 = 2103380262 ^ f1732;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 41768136:
            case 2029120615:
               return;
            case 65529101:
               break;
            case 1655593663:
            default:
               throw new RuntimeException();
         }
      }
   }

   public static boolean isEntityLoaded(Entity var0) {
      int var12 = 195598960;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1564791680) {
         var12 = 2036306637;
         if (var0 == null) {
            var12 = m1549(var12, 1701949788);
            return (boolean)((byte)(472785809 ^ var12));
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -889416085) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -889416085) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1968064675);

            throw new IOException("double");
         }

         var12 = 1497426949;
         if (f1731.theWorld != null) {
            List var7 = f1731.theWorld.loadedEntityList;
            return var7.contains(var0);
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -905486294) {
            var12 = 472785809;
            return (boolean)((byte)(472785809 ^ var12));
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1847366206) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1847050385 ^ var12)) {
            int var10000 = 1977376174 ^ var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1564791680 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (2097892665 ^ var12)) {
               var10000 = 2047617416 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -905486294 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (734529279 ^ var12)) {
                  var10000 = 2092389381 ^ var12;
                  throw new IOException();
               }
            }
         }
      }
   }

   public static List<Entity> getLoadedEntitiesSorted() {
      int var11 = 1555403715;
      Stream var4 = f1731.theWorld.loadedEntityList.stream();
      Comparator var1 = (var0, var1x) -> {
         double var8x;
         double var10;
         int var52;
         label94: {
            var52 = 896490362;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == -1418011695) {
               var52 = 795411641;
               RenderManager var12x = f1731.getRenderManager();
               double var31 = var0.posX;
               double var41 = var0.posY;
               double var46 = var0.posZ;
               var8x = var12x.getDistanceToCamera(var31, var41, var46);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == 2068325833) {
                  var52 = 1219819769;
                  RenderManager var16 = f1731.getRenderManager();
                  double var34 = var1x.posX;
                  double var44 = var1x.posY;
                  double var49 = var1x.posZ;
                  var10 = var16.getDistanceToCamera(var34, var44, var49);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) != 1168623562) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) != 1168623562) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) != 1640508664);

                     throw new IllegalAccessException("double");
                  }

                  var52 = 832448084;
                  if (var8x < var10) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == -1930349919) {
                        return 1;
                     }
                  } else {
                     label86:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var52)) {
                           case 2251740:
                              var52 = 2110009038;
                              break label94;
                           case 522910109:
                              break;
                           case 885136014:
                              break label94;
                           case 1632461477:
                           default:
                              break label86;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) != 676375297) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == (772711256 ^ var52)) {
                  int var56 = 420365408 ^ var52;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == -1930349919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == (289011599 ^ var52)) {
                     var56 = 576791033 ^ var52;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == 2068325833 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == (1990421202 ^ var52)) {
                        var56 = 106957926 ^ var52;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == -1418011695 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == (1627023351 ^ var52)) {
                           var56 = 989782292 ^ var52;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         label101: {
            double var60;
            if (((var60 = var8x - var10) == 0.0 ? 0 : (var60 < 0.0 ? -1 : 1)) > (2110009038 ^ var52)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) == -299796877) {
                  var52 = 908812162 ^ var52;
                  return (byte)(-1273983309 ^ var52);
               }
            } else {
               label58:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var52)) {
                     case 61630315:
                        int var10000x = 1801006523 ^ var52;
                     case 249868189:
                        break label101;
                     case 998267874:
                     default:
                        break label58;
                     case 1036469563:
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) != -299796877) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var52) != (1751636786 ^ var52));

            int var55 = 771788134 ^ var52;
            throw new IOException("double");
         }

         String var29 = var0.getUniqueID().toString();
         String var38 = var1x.getUniqueID().toString();
         return var29.compareTo(var38);
      };
      Stream var5 = var4.sorted(var1);
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -441672166) {
         var11 = 1745003315;
         Collector var8 = Collectors.toList();
         List var7 = var5.collect(var8);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1075124635) {
            return var7;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -698363367) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1267884703 ^ var11)) {
            int var10000 = 782555831 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1075124635 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1231006948 ^ var11)) {
               var10000 = 549191733 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -441672166 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (142945482 ^ var11)) {
                  var10000 = 1573942044 ^ var11;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static float getHealthScore(EntityLivingBase var0) {
      int var14 = 224159078;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1793272624) {
         var14 = 815979711;
         int var4 = var0.getTotalArmorValue();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -2062096903) {
            float var7;
            float var10;
            label122: {
               var14 = 1128058426;
               var7 = var0.getHealth();
               if (var4 != 0) {
                  var14 = m1549(var14, 873303979);
                  var10 = var4;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1182135157) {
                     int var25 = 117855829 ^ var14;
                     break label122;
                  }
               } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 434532818) {
                  var14 = 381828276;
                  var10 = 1.0F;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1240341088) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1240341088) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 796336849);

                     throw new IllegalAccessException("double");
                  }

                  var14 = 435096622;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14) != 37699190) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var15) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                        case -1259135942:
                           var14 = 592878529;
                           break;
                        case -814194320:
                           var14 = m1549(var14, 1976105030);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1631560515) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1631560515) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (314712422 ^ var14));

                        int var20 = 1255947337 ^ var14;
                        throw new IOException("double");
                     }
                  }

                  label101:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                        case 26019246:
                           int var10000 = 470868908 ^ var14;
                        case 1398806876:
                           break label122;
                        case 1533665322:
                        default:
                           break label101;
                        case 2063874736:
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -814194320) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1965538109 ^ var14)) {
                     int var21 = 677323159 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1182135157 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (199130163 ^ var14)) {
                        var21 = 275178022 ^ var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -2118599133 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1354325464 ^ var14)) {
                           var21 = 452311439 ^ var14;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 434532818 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (2120429294 ^ var14)) {
                              var21 = 486540289 ^ var14;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }

            float var9 = 20.0F / var10;
            return var7 * var9;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -2062096903) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1642007128);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1259135942) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1335587333
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1793272624
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 2071526935
         );

         throw new IOException("double");
      }
   }

   public static Color getTeamColor(EntityPlayer var0, float var1) {
      int var48 = 712561688;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 1405526209) {
         var48 = 128946343;
         int var8 = 0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 1031570744) {
            label99: {
               var48 = 1677998584;
               ScorePlayerTeam var9 = (ScorePlayerTeam)var0.getTeam();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 539086787) {
                  var48 = 614713683;
                  if (var9 != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 622742169) {
                        var48 = 1085730791;
                        String var10 = IFontRenderer.getFormatFromString(var9.getColorPrefix());
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 95911738) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 95911738) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1568481550);

                           throw new IllegalAccessException("double");
                        }

                        var48 = 1167374682;
                        int var19 = var10.length();
                        byte var3 = 2;
                        if (var19 < var3) {
                           var48 = m1549(var48, 415390020);
                           break label99;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 749062866) {
                           var48 = 1068520460;
                           IFontRenderer var21 = f1731.fontRendererObj;
                           byte var4 = 1;
                           char var25 = var10.charAt(var4);
                           var8 = var21.getColorCode(var25);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -41770911) {
                              var48 = 1565974558;
                              break label99;
                           }
                        }
                     }
                  } else {
                     label78:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var48)) {
                           case 117273267:
                              var48 = 1565974558;
                              break label99;
                           case 575725695:
                           default:
                              break label78;
                           case 873252138:
                              break label99;
                           case 2019477665:
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 539086787) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (1514451482 ^ var48)) {
                     int var10000 = 22425923 ^ var48;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -357105422 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (764725906 ^ var48)) {
                        var10000 = 908057395 ^ var48;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 749062866 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (2078141846 ^ var48)) {
                           var10000 = 444355877 ^ var48;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -41770911 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (143982858 ^ var48)) {
                              var10000 = 963116739 ^ var48;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 622742169 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (1064938968 ^ var48)) {
                                 var10000 = 858447325 ^ var48;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            byte var5 = (byte)(1565974542 ^ var48);
            int var27 = var8 >> var5;
            short var31 = (short)(1565974753 ^ var48);
            float var29 = var27 & var31;
            float var30 = var29 / 255.0F;
            byte var6 = (byte)(1565974550 ^ var48);
            int var34 = var8 >> var6;
            short var38 = (short)(1565974753 ^ var48);
            float var36 = var34 & var38;
            float var37 = var36 / 255.0F;
            short var7 = (short)(1565974753 ^ var48);
            float var42 = var8 & var7;
            float var43 = var42 / 255.0F;
            return new Color(var30, var37, var43, var1);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1031570744) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1777376696);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1405526209) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 701541823);

         throw new IOException("double");
      }
   }

   private static char m1542(String var0) {
      int var26 = 671915914;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1080360017) {
         var26 = 1942272665;
         int var4 = 0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1641687861) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1641687861) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1247248885);

            throw new IOException("double");
         }

         var26 = 433648945;

         while (true) {
            int var16 = var0.length();
            byte var3 = (byte)(433648944 ^ var26);
            int var17 = var16 - var3;
            if (var4 >= var17) {
               var26 = m1549(var26, 1244207954);
               return (char)((byte)(1408364131 ^ var26));
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -825775736) {
               break;
            }

            var26 = 678698755 ^ var26;
            char var9 = var0.charAt(var4);
            short var19 = (short)(833415829 ^ var26);
            if (var9 == var19) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1922608751) {
                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1452538858) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (393260751 ^ var26)) {
                        int var36 = 2098626949 ^ var26;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1922608751 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (231166901 ^ var26)) {
                           var36 = 420833704 ^ var26;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               var26 = 273534630 ^ var26;
               byte var23 = (byte)(568403093 ^ var26);
               int var21 = var4 + var23;
               char var5 = Character.toLowerCase(var0.charAt(var21));
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 252257441) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 252257441) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (2116813992 ^ var26));

                  int var35 = 670383206 ^ var26;
                  throw new RuntimeException("double");
               }

               var26 = 879447211 ^ var26;
               String var13 = xyyqgyxcyi(m1546(), m1545(), var26);
               if (var13.indexOf(var5) >= (361392191 ^ var26)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1403829768) {
                     int var10000 = 1791318652 ^ var26;
                     return var5;
                  }
                  break;
               }

               var26 = m1549(var26, 463719980);
            } else {
               var26 = 1065700385 ^ var26;
            }

            var4 += 237610514 ^ var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1900884120) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1900884120) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (172334080 ^ var26));

               int var39 = 818435076 ^ var26;
               throw new IOException("double");
            }

            var26 = m1549(var26, 1157355886);

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26) != 16227792) {
                  throw null;
               }

               throw new IllegalAccessException();
            } catch (IllegalAccessException var27) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var26)) {
                  case 36450587:
                     var26 = m1549(var26, 685287647);
                     break;
                  case 1452538858:
                     var26 = 38752641 ^ var26;
                     break;
                  default:
                     throw new RuntimeException("Error in hash");
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1156151266) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1156151266) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (1216485911 ^ var26));

                  int var38 = 947214319 ^ var26;
                  throw new RuntimeException("double");
               }

               var26 = 1363532749 ^ var26;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 36450587) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (991760810 ^ var26)) {
            int var40 = 1157198787 ^ var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -825775736 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (323007030 ^ var26)) {
               var40 = 1251491676 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1080360017 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1600067049 ^ var26)) {
                  var40 = 1179778206 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1403829768 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (345155778 ^ var26)) {
                     var40 = 516381973 ^ var26;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   private static boolean m1543(String var0, String var1) {
      int var30;
      label198: {
         label183: {
            var30 = 2136013903;
            label153:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -91757957) {
               var30 = 1427464348;
               String var3 = xyyqgyxcyi(m1548(), m1545(), var30);
               String[] var5 = var0.split(var3);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1465187102) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1465187102) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 653857451);

                  throw new IOException("double");
               }

               var30 = 518866025;
               String var18 = xyyqgyxcyi(m1547(), m1545(), var30);
               String[] var6 = var1.split(var18);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -144039096) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 392147114) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 957025601
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -144039096
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1463440282
                  );

                  throw new IOException("double");
               }

               var30 = 1883531657;
               int var11 = var5.length;
               byte var19 = 1;
               if (var11 > var19) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -2111615925) {
                     break label183;
                  }

                  var30 = 1171947016;
                  int var13 = var6.length;
                  byte var20 = 1;
                  if (var13 > var20) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 785641538) {
                        break label198;
                     }

                     var30 = 1735040177;
                     byte var21 = 0;
                     String var15 = var5[var21];
                     byte var4 = 0;
                     String var23 = var6[var4];
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 995419531) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 995419531) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 638912485);

                        throw new RuntimeException("double");
                     }

                     var30 = 430250684;
                     if (var15.equals(var23)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -852961824) {
                           break label198;
                        }

                        var30 = 860577321;
                        byte var17 = 1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1705316023) {
                           break label198;
                        }

                        var30 = 1933813572;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30) != 257124176) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var27) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                              case -1709360605:
                                 var30 = 912621785;
                                 break;
                              case 392147114:
                                 var30 = 130929032;
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1288960311) {
                           int var34 = 1737213827 ^ var30;
                           return (boolean)var17;
                        }
                        break label153;
                     }

                     label167:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                           case 28310121:
                              var30 = 1492144959;
                              break label167;
                           case 583746655:
                           default:
                              break label198;
                           case 1116522617:
                              break;
                           case 1468843646:
                              break label167;
                        }
                     }
                  } else {
                     label161:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                           case 107669634:
                              break;
                           case 123146741:
                              var30 = 1492144959;
                           case 601641603:
                              break label161;
                           case 1814617186:
                           default:
                              break label183;
                        }
                     }
                  }
               } else {
                  var30 = 1492144959;
               }

               byte var43 = (byte)(1492144959 ^ var30);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -947742214) {
                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1709360605) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1793878220 ^ var30)) {
                        int var41 = 1443104621 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -947742214 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (547174185 ^ var30)) {
                           var41 = 1797068255 ^ var30;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               int var40 = 152966245 ^ var30;
               return (boolean)var43;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1288960311) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1092520833 ^ var30)) {
                  int var10000 = 618451773 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -91757957 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (491277454 ^ var30)) {
                     var10000 = 1883391221 ^ var30;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -2111615925) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (619086797 ^ var30));

         int var39 = 1858036206 ^ var30;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1705316023) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1955562175 ^ var30)) {
            int var35 = 831741369 ^ var30;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 785641538 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (373829140 ^ var30)) {
               var35 = 1273827256 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1888339246 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1147525406 ^ var30)) {
                  var35 = 1107044803 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -852961824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (281601658 ^ var30)) {
                     var35 = 1545432750 ^ var30;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public static boolean isSameTeam(EntityPlayer var0) {
      int var109;
      label598: {
         label597: {
            label596: {
               label643: {
                  label592: {
                     label591: {
                        label639: {
                           label589: {
                              label588: {
                                 label587: {
                                    label586: {
                                       label585: {
                                          label584: {
                                             label613: {
                                                var109 = 36233539;
                                                label532:
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 289868312) {
                                                   var109 = 285125203;
                                                   EntityPlayerSP var94 = f1731.thePlayer;
                                                   if (var0 == var94) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -2013965672) {
                                                         return true;
                                                      }
                                                      break label598;
                                                   }

                                                   label580:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var109)) {
                                                         case 15563518:
                                                            var109 = 777663139;
                                                         case 334580471:
                                                            break label580;
                                                         case 338248906:
                                                         default:
                                                            break label532;
                                                         case 1205168992:
                                                      }
                                                   }

                                                   if (f1731.getNetHandler() == null) {
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var109)) {
                                                            case 164555841:
                                                               var109 ^= 1938203154;
                                                               return (boolean)((byte)(1574736049 ^ var109));
                                                            case 840569870:
                                                               break;
                                                            case 1182494893:
                                                            default:
                                                               break label613;
                                                            case 1675087044:
                                                               return (boolean)((byte)(1574736049 ^ var109));
                                                         }
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1926337817) {
                                                      break label584;
                                                   }

                                                   var109 = 502785576 ^ var109;
                                                   if (f1731.theWorld == null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -1653693351) {
                                                         var109 = 1852916794 ^ var109;
                                                         return (boolean)((byte)(1574736049 ^ var109));
                                                      }
                                                      break label585;
                                                   }

                                                   label572:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var109)) {
                                                         case 69269600:
                                                            var109 ^= 1591002426;
                                                            break label572;
                                                         case 122540212:
                                                         default:
                                                            break label585;
                                                         case 651609326:
                                                            break;
                                                         case 936450109:
                                                            break label572;
                                                      }
                                                   }

                                                   ScorePlayerTeam var3 = null;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1808305547) {
                                                      break label586;
                                                   }

                                                   var109 = 19783110 ^ var109;
                                                   ScorePlayerTeam var4 = null;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1655071675) {
                                                      break label587;
                                                   }

                                                   var109 = 760550759 ^ var109;
                                                   NetHandlerPlayClient var22 = f1731.getNetHandler();
                                                   UUID var97 = f1731.thePlayer.getUniqueID();
                                                   NetworkPlayerInfo var5 = var22.getPlayerInfo(var97);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 135186562) {
                                                      break label613;
                                                   }

                                                   var109 ^= 68102754;
                                                   if (var5 != null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 678927250) {
                                                         break label639;
                                                      }

                                                      var109 ^= 369207388;
                                                      var3 = var5.getPlayerTeam();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1736779406) {
                                                         break label589;
                                                      }

                                                      var109 = 1374231023 ^ var109;
                                                   } else {
                                                      var109 = m1549(var109, 1206432179);
                                                   }

                                                   NetHandlerPlayClient var28 = f1731.getNetHandler();
                                                   UUID var99 = var0.getUniqueID();
                                                   NetworkPlayerInfo var6 = var28.getPlayerInfo(var99);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 389158408) {
                                                      break label588;
                                                   }

                                                   var109 = 1708910420 ^ var109;
                                                   if (var6 != null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 971844779) {
                                                         break label639;
                                                      }

                                                      var109 = 744094053 ^ var109;
                                                      var4 = var6.getPlayerTeam();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1529014146) {
                                                         break label588;
                                                      }

                                                      var109 = 1645819471 ^ var109;
                                                   } else {
                                                      var109 = m1549(var109, 1312870186);
                                                   }

                                                   if (var3 == null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1273714169) {
                                                         break label598;
                                                      }

                                                      var109 ^= 1817226482;
                                                      if (f1731.thePlayer.getTeam() instanceof ScorePlayerTeam != (1160627789 ^ var109)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 695087722) {
                                                            break label584;
                                                         }

                                                         var109 ^= 26328581;
                                                         var3 = (ScorePlayerTeam)f1731.thePlayer.getTeam();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 635683394) {
                                                            break label596;
                                                         }

                                                         var109 ^= 1792851766;
                                                      } else {
                                                         var109 = m1549(var109, 1800208691);
                                                      }
                                                   } else {
                                                      label563:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var109)) {
                                                            case 6477743:
                                                               var109 ^= 119385537;
                                                               break label563;
                                                            case 950457040:
                                                            default:
                                                               break label589;
                                                            case 1152300739:
                                                               break label563;
                                                            case 1984367033:
                                                         }
                                                      }
                                                   }

                                                   if (var4 == null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1929788401) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1929788401) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != (896450876 ^ var109));

                                                         int var122 = 1294381194 ^ var109;
                                                         throw new RuntimeException("double");
                                                      }

                                                      var109 ^= 2056422786;
                                                      if (var0.getTeam() instanceof ScorePlayerTeam != (1425163004 ^ var109)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1483597854) {
                                                            break label613;
                                                         }

                                                         var109 = 60105072 ^ var109;
                                                         var4 = (ScorePlayerTeam)var0.getTeam();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1153754014) {
                                                            break label591;
                                                         }

                                                         var109 = 1582460247 ^ var109;
                                                      } else {
                                                         label547:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var109)) {
                                                               case 31866865:
                                                                  break;
                                                               case 76887354:
                                                                  var109 ^= 1573342247;
                                                               case 1407400352:
                                                                  break label547;
                                                               case 1850143578:
                                                               default:
                                                                  break label597;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      label555:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var109)) {
                                                            case 165391588:
                                                               var109 ^= 659933605;
                                                               break label555;
                                                            case 790976160:
                                                               break;
                                                            case 1060058698:
                                                            default:
                                                               break label639;
                                                            case 2093705020:
                                                               break label555;
                                                         }
                                                      }
                                                   }

                                                   if (var3 != null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1235777240) {
                                                         break label596;
                                                      }

                                                      var109 ^= 1157135607;
                                                      if (var4 != null) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1852543330) {
                                                            break label597;
                                                         }

                                                         var109 = 1150073008 ^ var109;
                                                         if (var3.isSameTeam(var4) != (155306652 ^ var109)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1242453216) {
                                                               var109 = 645234434 ^ var109;
                                                               return (boolean)((byte)(791983519 ^ var109));
                                                            }
                                                            break label643;
                                                         }

                                                         var109 = 632900060 ^ var109;
                                                         String var55 = var3.getRegisteredName();
                                                         String var102 = var4.getRegisteredName();
                                                         if (var55.equals(var102) == (754484032 ^ var109)) {
                                                            var109 ^= 382799402;
                                                            String var58 = var3.getColorPrefix();
                                                            String var104 = var4.getColorPrefix();
                                                            if (var58.equals(var104) == (975801706 ^ var109)) {
                                                               var109 = m1549(var109, 1223509592);
                                                               return (boolean)((byte)(1925499698 ^ var109));
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -783520943) {
                                                               var109 = 1074982087 ^ var109;
                                                               return (boolean)((byte)(2050711980 ^ var109));
                                                            }
                                                            break label613;
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1740904961) {
                                                            var109 = 913578258 ^ var109;
                                                            return (boolean)((byte)(445422163 ^ var109));
                                                         }
                                                         break label532;
                                                      }

                                                      var109 ^= 807792636;
                                                   } else {
                                                      label539:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var109)) {
                                                            case 30852605:
                                                               var109 ^= 1960678155;
                                                               break label539;
                                                            case 749555392:
                                                               break;
                                                            case 908767263:
                                                            default:
                                                               break label584;
                                                            case 1589901367:
                                                               break label539;
                                                         }
                                                      }
                                                   }

                                                   IChatComponent var7 = f1731.thePlayer.getDisplayName();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -280695165) {
                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -280695165) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (659389843 ^ var109)) {
                                                            int var144 = 467618356 ^ var109;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -774173333
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (416189877 ^ var109)) {
                                                               var144 = 1753472381 ^ var109;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -287013494
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1778985207 ^ var109)) {
                                                                  var144 = 1900571687 ^ var109;
                                                                  throw new RuntimeException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   var109 = 1178400273 ^ var109;
                                                   IChatComponent var8 = var0.getDisplayName();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -559718903) {
                                                      break label591;
                                                   }

                                                   var109 = 1948261517 ^ var109;
                                                   if (var7 == null) {
                                                      var109 = 158821669 ^ var109;
                                                      return (boolean)((byte)(1182997097 ^ var109));
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 2141436514) {
                                                      break label613;
                                                   }

                                                   var109 = 394748927 ^ var109;
                                                   if (var8 != null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1013406310) {
                                                         break label591;
                                                      }

                                                      var109 = 21623626 ^ var109;
                                                      String var9 = var7.getFormattedText();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -908640310) {
                                                         break label588;
                                                      }

                                                      var109 = 1400964203 ^ var109;
                                                      String var10 = var8.getFormattedText();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1440685200) {
                                                         break label585;
                                                      }

                                                      var109 = 1264929446 ^ var109;
                                                      if (var9 != null) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 250956194) {
                                                            break label592;
                                                         }

                                                         var109 = 1424380083 ^ var109;
                                                         if (var10 == null) {
                                                            var109 = m1549(var109, 1404822510);
                                                            return (boolean)((byte)(1182997097 ^ var109));
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1446523848) {
                                                            break label586;
                                                         }

                                                         var109 = 851589985 ^ var109;
                                                         char var11 = m1542(var9);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1070995249) {
                                                            break label584;
                                                         }

                                                         var109 = 334323132 ^ var109;
                                                         char var12 = m1542(var10);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1598227759) {
                                                            break label643;
                                                         }

                                                         var109 = 11503786 ^ var109;
                                                         if (var11 != (884479984 ^ var109)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1514094719) {
                                                               break label532;
                                                            }

                                                            var109 = 1209725775 ^ var109;
                                                            if (var12 != (2091050175 ^ var109)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -451467781) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -451467781) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != (309711865 ^ var109));

                                                                  int var128 = 79267359 ^ var109;
                                                                  throw new RuntimeException("double");
                                                               }

                                                               var109 = 1375754586 ^ var109;
                                                               if (var11 == var12) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1964371753) {
                                                                     var109 = 379632564 ^ var109;
                                                                     return (boolean)((byte)(939656784 ^ var109));
                                                                  }
                                                                  break label591;
                                                               }

                                                               var109 = 1947429971 ^ var109;
                                                            } else {
                                                               var109 = m1549(var109, 638792969);
                                                            }
                                                         } else {
                                                            var109 = 1846134342 ^ var109;
                                                         }

                                                         String var13 = StringUtils.stripControlCodes(var9);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -712077902) {
                                                            break label643;
                                                         }

                                                         var109 = 1369998858 ^ var109;
                                                         String var14 = StringUtils.stripControlCodes(var10);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1489681888) {
                                                            var109 = 564777370 ^ var109;
                                                            if (m1543(var13, var14) != (716211750 ^ var109)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1434726705) {
                                                                  var109 = 17729151 ^ var109;
                                                                  return (boolean)((byte)(733872216 ^ var109));
                                                               }

                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1434726705) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != (1787612703 ^ var109));

                                                               int var135 = 1683379733 ^ var109;
                                                               throw new IOException("double");
                                                            }

                                                            var109 = 1815321679 ^ var109;
                                                            return (boolean)((byte)(1182997097 ^ var109));
                                                         }
                                                         break label639;
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var109)) {
                                                            case 65252572:
                                                               return (boolean)((byte)(1182997097 ^ var109));
                                                            case 262088202:
                                                               var109 ^= 123581277;
                                                               return (boolean)((byte)(1182997097 ^ var109));
                                                            case 758077445:
                                                               break;
                                                            case 1603719337:
                                                            default:
                                                               break label592;
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var109)) {
                                                         case 190750825:
                                                            var109 ^= 519048922;
                                                            return (boolean)((byte)(1182997097 ^ var109));
                                                         case 1426574305:
                                                            return (boolean)((byte)(1182997097 ^ var109));
                                                         case 1588906998:
                                                         default:
                                                            break label587;
                                                         case 1697875334:
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 289868312) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (393582210 ^ var109)) {
                                                      int var129 = 1909478347 ^ var109;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -1514094719
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1174386922 ^ var109)) {
                                                         var129 = 1749975866 ^ var109;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1740904961
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (2118524475 ^ var109)) {
                                                            var129 = 1213743605 ^ var109;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 2141436514) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (12110853 ^ var109)) {
                                                   int var160 = 1316689061 ^ var109;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -783520943
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (901062390 ^ var109)) {
                                                      var160 = 1240946736 ^ var109;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 135186562
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1177833685 ^ var109)) {
                                                         var160 = 1578155770 ^ var109;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -1483597854
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (572650467 ^ var109)) {
                                                            var160 = 681201170 ^ var109;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 40434995
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1874941707 ^ var109)) {
                                                               var160 = 1695712548 ^ var109;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1576010441
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (670140841 ^ var109)) {
                                                                  var160 = 1802571851 ^ var109;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1926337817) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (815972531 ^ var109)) {
                                                int var156 = 2122372369 ^ var109;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 874042186
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1193882705 ^ var109)) {
                                                   var156 = 431075047 ^ var109;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 695087722
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1894582909 ^ var109)) {
                                                      var156 = 751417928 ^ var109;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1070995249
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (899047683 ^ var109)) {
                                                         var156 = 2081555650 ^ var109;
                                                         throw new IllegalAccessException();
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1653693351) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (649555714 ^ var109)) {
                                             int var154 = 383984331 ^ var109;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1440685200
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (958071331 ^ var109)) {
                                                var154 = 2009276344 ^ var109;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1446523848) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (566993502 ^ var109)) {
                                          int var152 = 1143637936 ^ var109;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1808305547
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (318644084 ^ var109)) {
                                             var152 = 669134993 ^ var109;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1655071675) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (763714615 ^ var109)) {
                                       int var150 = 1340190405 ^ var109;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -1072680311
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1838284264 ^ var109)) {
                                          var150 = 857104461 ^ var109;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1529014146) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (319577057 ^ var109)) {
                                    int var147 = 835511341 ^ var109;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 389158408
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1479077935 ^ var109)) {
                                       var147 = 1628280564 ^ var109;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -908640310
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1881199606 ^ var109)) {
                                          var147 = 1154420145 ^ var109;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1736779406) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != (1861964795 ^ var109));

                           int var10000 = 115679791 ^ var109;
                           throw new IOException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 971844779) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (694937734 ^ var109)) {
                              int var132 = 1724328305 ^ var109;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1489681888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1401579023 ^ var109)
                                 )
                               {
                                 var132 = 2145120251 ^ var109;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 678927250
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (239592110 ^ var109)) {
                                    var132 = 157257508 ^ var109;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1153754014) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (156597443 ^ var109)) {
                           int var140 = 1408165875 ^ var109;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1964371753 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1734032426 ^ var109)) {
                              var140 = 339578366 ^ var109;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -559718903 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (379293781 ^ var109)) {
                                 var140 = 1095758506 ^ var109;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -1013406310
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (695726120 ^ var109)) {
                                    var140 = 1078800943 ^ var109;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 250956194) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != (1842048848 ^ var109));

                  int var139 = 1846570772 ^ var109;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1598227759) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (84821379 ^ var109)) {
                     int var136 = 1479255108 ^ var109;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -712077902 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (946806850 ^ var109)) {
                        var136 = 1534222700 ^ var109;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1242453216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (282192922 ^ var109)) {
                           var136 = 331270622 ^ var109;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1235777240) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1811586940 ^ var109)) {
                  int var125 = 1096165582 ^ var109;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 635683394 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (931292231 ^ var109)) {
                     var125 = 1460661558 ^ var109;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -731590000 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1891478846 ^ var109)) {
                        var125 = 1964342851 ^ var109;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 2040900849) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (504450532 ^ var109)) {
               int var123 = 1815957506 ^ var109;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1852543330 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (559045375 ^ var109)) {
                  var123 = 124982096 ^ var109;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1273714169) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (305770147 ^ var109)) {
            int var166 = 774087709 ^ var109;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -1775871597 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1416030011 ^ var109)) {
               var166 = 689705832 ^ var109;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -2013965672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (19779131 ^ var109)) {
                  var166 = 1649412689 ^ var109;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public static boolean hasTeamColor(EntityLivingBase var0) {
      int var50;
      label167: {
         label174: {
            var50 = 694627137;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1262049801) {
               var50 = 144584528;
               EntityPlayerSP var33 = f1731.thePlayer;
               if (var0 == var33) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1156676224) {
                     return true;
                  }
                  break label174;
               }

               var50 = m1549(var50, 2010251303);
               if (f1731.getNetHandler() == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -94274629) {
                     var50 = 540670953 ^ var50;
                     return (boolean)((byte)(1601557662 ^ var50));
                  }
               } else {
                  label164:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50)) {
                        case 111404218:
                           var50 ^= 188964689;
                        case 584166493:
                           NetHandlerPlayClient var12 = f1731.getNetHandler();
                           UUID var36 = f1731.thePlayer.getUniqueID();
                           NetworkPlayerInfo var5 = var12.getPlayerInfo(var36);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1602518733) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1602518733) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1931759759 ^ var50));

                              int var62 = 88489479 ^ var50;
                              throw new IOException("double");
                           }

                           var50 ^= 1943042015;
                           if (var5 != null) {
                              var50 = m1549(var50, 785306294);
                              ScorePlayerTeam var6 = var5.getPlayerTeam();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1217309305) {
                                 break label174;
                              }

                              var50 ^= 745476039;
                              if (var6 == null) {
                                 var50 = m1549(var50, 275846095);
                                 return (boolean)((byte)(353356103 ^ var50));
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 737596480) {
                                 var50 = 803481385 ^ var50;
                                 int var21 = var6.getColorPrefix().length();
                                 byte var37 = (byte)(714800547 ^ var50);
                                 if (var21 < var37) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1423437065) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1423437065) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1478384205 ^ var50));

                                       int var61 = 1758990580 ^ var50;
                                       throw new RuntimeException("double");
                                    }

                                    var50 = 1066743014 ^ var50;
                                    return (boolean)((byte)(353356103 ^ var50));
                                 }

                                 var50 = m1549(var50, 931405554);
                                 WorldClient var23 = f1731.theWorld;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -386458984) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -386458984) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (705153001 ^ var50)) {
                                          int var58 = 1987968425 ^ var50;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1711271904
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1265803318 ^ var50)) {
                                             var58 = 1480582726 ^ var50;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1468118472
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1513170970 ^ var50)) {
                                                var58 = 2050287393 ^ var50;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 var50 = 1938544321 ^ var50;
                                 AxisAlignedBB var42 = var0.getEntityBoundingBox();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1957276819) {
                                    break label167;
                                 }

                                 var50 ^= 1398391517;
                                 EntityLivingBase var7 = var23.findNearestEntityWithinAABB(EntityArmorStand.class, var42, var0);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -295191943) {
                                    break label167;
                                 }

                                 var50 = 1410829655 ^ var50;
                                 if (var7 == null) {
                                    var50 = m1549(var50, 1742114031);
                                    return (boolean)((byte)(235796215 ^ var50));
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1323028675) {
                                    var50 = 1467513829 ^ var50;
                                    String var29 = var7.getName();
                                    String var40 = var6.getColorPrefix();
                                    byte var43 = (byte)(1050870269 ^ var50);
                                    byte var44 = (byte)(1050870271 ^ var50);
                                    String var41 = var40.substring(var43, var44);
                                    return var29.contains(var41);
                                 }
                                 break label174;
                              }
                              break label164;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1056456648) {
                              var50 = 64817018 ^ var50;
                              return (boolean)((byte)(67240067 ^ var50));
                           }
                        case 221315273:
                        default:
                           break label174;
                        case 1687736036:
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -94274629) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (251318526 ^ var50)) {
                  int var63 = 1908054814 ^ var50;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1262049801 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1828599525 ^ var50)) {
                     var63 = 1837000520 ^ var50;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -72440590 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (780476312 ^ var50)) {
                        var63 = 240413908 ^ var50;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 737596480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (840627734 ^ var50)) {
                           var63 = 690292246 ^ var50;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1056456648) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (464307928 ^ var50)) {
               int var67 = 1692318845 ^ var50;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1323028675 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1183676211 ^ var50)) {
                  var67 = 1411746282 ^ var50;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1156676224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (461208720 ^ var50)) {
                     var67 = 1455112530 ^ var50;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1217309305 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (543504202 ^ var50)) {
                        var67 = 119218743 ^ var50;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1886369720) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (159113951 ^ var50)) {
            int var10000 = 378371638 ^ var50;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -295191943 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (920465489 ^ var50)) {
               var10000 = 978435861 ^ var50;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1957276819 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (355225928 ^ var50)) {
                  var10000 = 1812597359 ^ var50;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public static boolean isFriend(EntityPlayer var0) {
      int var7 = 837323978;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1891342767) {
         List var1 = C293.friends;
         String var4 = var0.getName();
         return var1.contains(var4);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1851355199) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1189887954
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1891342767
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 525866392
         );

         throw new RuntimeException();
      }
   }

   public static boolean isTarget(EntityPlayer var0) {
      int var4 = 5769940;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 46159520) {
         return false;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 46159520) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 561677767
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -518329989
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 753319920
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f1734[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1734[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f1734[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f1734[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f1734[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f1734[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f1734[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f1734[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f1734[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1734[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f1734[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f1734[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f1734[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var6 = 88317218;
      int var3 = new Random(36971415233558259L).nextInt();
      f1732 = 1803024023 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 706537744) {
         f1731 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 706537744) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1604887602
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1839510214
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1658319348
         );

         throw new IllegalAccessException();
      }
   }

   public static String xyyqgyxcyi(byte[] var0, byte[] var1, int var2) {
      byte[] var9 = Integer.toString(var2).getBytes();
      int var10 = 0;

      while (true) {
         int var18 = var0.length;
         if (var10 >= var18) {
            Charset var6 = StandardCharsets.UTF_16;
            return new String(var0, var6);
         }

         byte var21 = var0[var10];
         int var34 = var9.length;
         int var31 = var10 % var34;
         byte var28 = var9[var31];
         byte var23 = (byte)(var21 ^ var28);
         var0[var10] = var23;
         byte var24 = var0[var10];
         int var36 = var1.length;
         int var33 = var10 % var36;
         byte var30 = var1[var33];
         byte var26 = (byte)(var24 ^ var30);
         var0[var10] = var26;
         var10++;
      }
   }

   private static byte[] m1545() {
      return new byte[]{
         59,
         76,
         66,
         32,
         41,
         74,
         108,
         76,
         72,
         75,
         73,
         98,
         94,
         26,
         98,
         114,
         36,
         67,
         68,
         124,
         100,
         9,
         89,
         84,
         50,
         117,
         112,
         59,
         91,
         41,
         101,
         91,
         106,
         89,
         38,
         123,
         34,
         79,
         93,
         69,
         99,
         45,
         34,
         69,
         36,
         49,
         115,
         3,
         52,
         27,
         115,
         49,
         127,
         92,
         93,
         100,
         117,
         81,
         117,
         22,
         123,
         31,
         14,
         92,
         55,
         95,
         21,
         72,
         68,
         123,
         108,
         73,
         9,
         100,
         66,
         4,
         98,
         82,
         30,
         8,
         55,
         67,
         122,
         63,
         46,
         77,
         25,
         126,
         19,
         60,
         113,
         84,
         5,
         120,
         22,
         20,
         39,
         99,
         87,
         117,
         95,
         80,
         102,
         120,
         99,
         91,
         16,
         94,
         91,
         117,
         11,
         57,
         105,
         124,
         40,
         112,
         88,
         70,
         13,
         94,
         126,
         20,
         13,
         39
      };
   }

   private static byte[] m1546() {
      return new byte[]{
         -10, -123, 115, 35, 16, 73, 93, 71, 121, 75, 127, 103, 109, 22, 80, 117, 29, 69, 119, 114, 85, 3, 96, 7, 3, 46, 65, 107, 109, 124, 86, 7, 88, 14
      };
   }

   private static byte[] m1547() {
      return new byte[]{-16, -126, 122, 56};
   }

   private static byte[] m1548() {
      return new byte[]{-12, -121, 112, 55};
   }

   private static int m1549(int var0, int var1) {
      return var0 ^ var1;
   }
}
