package a.modules.impl.combat;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScorePlayerTeam;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C338 extends C72 {
   private static final Minecraft f2095;
   private static final String f2096 = "^[a-zA-Z0-9_]{1,16}$";
   private final C295 f2097;
   private final C295 f2098;
   private final C295 f2099;
   private final C295 f2100;
   private final C295 f2101;
   private final C295 f2102;
   private final C295 f2103;
   private static int f2104;
   private transient int f2105;
   private static String[] f2106 = new String[19];

   public C338() {
      C16 var3 = C16.COMBAT;
      super("AntiBot", var3, "Filters out NPCs and anticheat bots from combat targets");
      int var59 = 616495004;
      this.f2105 = 1313595860 ^ f2104;
      var59 = m2127(var59, 1289650223);
      var59 = 1200840475 ^ var59;
      C295 var14 = new C295("TabList", true);
      this.f2097 = var14;
      var59 = 262050993 ^ var59;
      C295 var15 = new C295("Latency", true);
      this.f2098 = var15;
      var59 = 939823260 ^ var59;
      C295 var16 = new C295("ValidName", true);
      this.f2099 = var16;
      var59 = 613973040 ^ var59;
      C295 var17 = new C295("NPC Prefix", true);
      this.f2100 = var17;
      var59 = 1319423734 ^ var59;
      C295 var18 = new C295("HasMoved", true);
      this.f2101 = var18;
      var59 = 1170874846 ^ var59;
      C295 var19 = new C295("Age", true);
      this.f2102 = var19;
      var59 = 1499584561 ^ var59;
      C295 var20 = new C295("ColorPrefix", true);
      this.f2103 = var20;
      var59 = 1153813471 ^ var59;
      C41[] var22 = new C41[7];
      C295 var44 = this.f2097;
      var22[0] = var44;
      C295 var46 = this.f2098;
      var22[1] = var46;
      C295 var48 = this.f2099;
      var22[2] = var48;
      C295 var50 = this.f2100;
      var22[3] = var50;
      C295 var52 = this.f2101;
      var22[4] = var52;
      C295 var54 = this.f2102;
      var22[5] = var54;
      C295 var56 = this.f2103;
      var22[6] = var56;
      this.addSettings(var22);
      int var10000 = 2092659629 ^ var59;
   }

   public static boolean isBot(EntityPlayer var0) {
      int var127;
      label911: {
         label817: {
            label897: {
               label898: {
                  label814: {
                     label813: {
                        label899: {
                           label811: {
                              label810: {
                                 label900: {
                                    label808: {
                                       label807: {
                                          label806: {
                                             label901: {
                                                var127 = 909294572;
                                                label776:
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1315578015) {
                                                   var127 = 1930234456;
                                                   if (var0 == null) {
                                                      var127 = m2127(var127, 267929105);
                                                      return (boolean)((byte)(2096450633 ^ var127));
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1737993533) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1737993533) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 2006060760);

                                                      throw new IOException("double");
                                                   }

                                                   var127 = 1195352865;
                                                   if (f2095.thePlayer == null) {
                                                      var127 = m2127(var127, 1003155304);
                                                      return (boolean)((byte)(2096450633 ^ var127));
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 972888330) {
                                                      break label901;
                                                   }

                                                   var127 = 1843928494;
                                                   if (f2095.theWorld == null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1866526067) {
                                                         var127 = 2096450633;
                                                         return (boolean)((byte)(2096450633 ^ var127));
                                                      }
                                                      break label806;
                                                   }

                                                   label802:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                         case 82957417:
                                                            var127 = 329344408;
                                                            break label802;
                                                         case 332587474:
                                                         default:
                                                            break label806;
                                                         case 483501689:
                                                            break label802;
                                                         case 2084552058:
                                                      }
                                                   }

                                                   EntityPlayerSP var104 = f2095.thePlayer;
                                                   if (var0 == var104) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1660212032) {
                                                         var127 = 1767314154 ^ var127;
                                                         return (boolean)((byte)(2062972786 ^ var127));
                                                      }
                                                      break label814;
                                                   }

                                                   var127 = 686101589 ^ var127;
                                                   C342 var13 = C359.INSTANCE.getModuleCollection();
                                                   C338 var4 = var13.getModule(C338.class);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -635203991) {
                                                      break label807;
                                                   }

                                                   var127 = 1328249889 ^ var127;
                                                   if (var4 == null) {
                                                      var127 = 991631237 ^ var127;
                                                      return (boolean)((byte)(1333009001 ^ var127));
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1552388253) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1552388253) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1479964543 ^ var127));

                                                      int var197 = 952886571 ^ var127;
                                                      throw new RuntimeException("double");
                                                   }

                                                   var127 = 1237779811 ^ var127;
                                                   if (var4.isEnabled() == (1034422415 ^ var127)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -314555271) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -314555271) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1940427867 ^ var127));

                                                         int var196 = 847630710 ^ var127;
                                                         throw new IOException("double");
                                                      }

                                                      var127 = 1927025382 ^ var127;
                                                      return (boolean)((byte)(1333009001 ^ var127));
                                                   }

                                                   var127 = 211152046 ^ var127;
                                                   NetworkPlayerInfo var103;
                                                   if (f2095.getNetHandler() != null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1980817143) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1980817143) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (138307194 ^ var127));

                                                         int var10000 = 1295524849 ^ var127;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var127 = 1695707426 ^ var127;
                                                      Minecraft var22 = f2095;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1585666022) {
                                                         break label911;
                                                      }

                                                      var127 ^= 1804550726;
                                                      NetHandlerPlayClient var23 = var22.getNetHandler();
                                                      String var107 = var0.getName();
                                                      var103 = var23.getPlayerInfo(var107);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -49890775) {
                                                         break label810;
                                                      }

                                                      var127 = 1278205360 ^ var127;

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127) != 266688181) {
                                                            throw null;
                                                         }

                                                         throw new RuntimeException();
                                                      } catch (RuntimeException var128) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var127)) {
                                                            case -1669834837:
                                                               var127 = 1385320761 ^ var127;
                                                               break;
                                                            case 1174308706:
                                                               var127 = 1772260128 ^ var127;
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 149610081) {
                                                         break label897;
                                                      }

                                                      var127 = m2127(var127, 1937000928);
                                                   } else {
                                                      label792:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                            case 95518677:
                                                               break;
                                                            case 258463938:
                                                               var127 ^= 621818375;
                                                            case 1706449762:
                                                               break label792;
                                                            case 1731710460:
                                                            default:
                                                               break label808;
                                                         }
                                                      }

                                                      var103 = null;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1586581200) {
                                                         break label806;
                                                      }

                                                      var127 = 1178911754 ^ var127;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1823960734) {
                                                      break label900;
                                                   }

                                                   var127 ^= 1412196206;
                                                   if (var4.f2097.isEnabled() != (105215298 ^ var127)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 841722384) {
                                                         break label807;
                                                      }

                                                      var127 = 1637416956 ^ var127;
                                                      if (var103 == null) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1055675891) {
                                                            var127 = 1893469678 ^ var127;
                                                            return (boolean)((byte)(385976145 ^ var127));
                                                         }
                                                         break label806;
                                                      }

                                                      var127 = m2127(var127, 98476394);
                                                   } else {
                                                      label783:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                            case 98638760:
                                                               var127 ^= 1682333334;
                                                            case 245702882:
                                                               break label783;
                                                            case 1570340248:
                                                            default:
                                                               break label810;
                                                            case 1791737952:
                                                         }
                                                      }
                                                   }

                                                   if (var4.f2098.isEnabled() != (1644374996 ^ var127)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 270098083) {
                                                         break label901;
                                                      }

                                                      var127 = 1298171406 ^ var127;
                                                      if (var103 != null) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 2065526481) {
                                                            break label899;
                                                         }

                                                         var127 = 1386248835 ^ var127;
                                                         if (var103.getResponseTime() == (2109986649 ^ var127)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -299975989) {
                                                               var127 = 1769879246 ^ var127;
                                                               return (boolean)((byte)(347988374 ^ var127));
                                                            }
                                                            break label806;
                                                         }

                                                         var127 = m2127(var127, 1630405267);
                                                      } else {
                                                         var127 = m2127(var127, 864974864);
                                                      }
                                                   } else {
                                                      var127 ^= 2129591838;
                                                   }

                                                   if (var4.f2099.isEnabled() != (485348810 ^ var127)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -412176816) {
                                                         break label807;
                                                      }

                                                      var127 = 1528761050 ^ var127;
                                                      String var6 = var0.getName();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1066858626) {
                                                         break label808;
                                                      }

                                                      var127 = 1469667024 ^ var127;
                                                      if (var6 == null) {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                               case 265308815:
                                                                  var127 ^= 1522043687;
                                                                  return (boolean)((byte)(1255342822 ^ var127));
                                                               case 854827064:
                                                               default:
                                                                  break label776;
                                                               case 906961558:
                                                                  return (boolean)((byte)(1255342822 ^ var127));
                                                               case 1168438217:
                                                            }
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -2091102720) {
                                                         break label900;
                                                      }

                                                      var127 ^= 301190208;
                                                      String var108 = hlsnioaxpp(m2122(), m2120(), var127);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 214051840) {
                                                         break label807;
                                                      }

                                                      var127 = 2083198441 ^ var127;
                                                      if (var6.contains(var108) != (2108903529 ^ var127)) {
                                                         var127 = 929059470 ^ var127;
                                                         return (boolean)((byte)(1255342822 ^ var127));
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -308640949) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -308640949) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1360095279 ^ var127));

                                                         int var161 = 437896458 ^ var127;
                                                         throw new RuntimeException("double");
                                                      }

                                                      var127 = 1865758783 ^ var127;
                                                      String var109 = hlsnioaxpp(m2121(), m2120(), var127);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1808579920) {
                                                         break label900;
                                                      }

                                                      var127 ^= 624404990;
                                                      if (var6.contains(var109) != (934396328 ^ var127)) {
                                                         var127 = m2127(var127, 2103624527);
                                                         return (boolean)((byte)(1255342822 ^ var127));
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1114763967) {
                                                         break label901;
                                                      }

                                                      var127 ^= 1690384213;
                                                      String var110 = hlsnioaxpp(m2123(), m2120(), var127);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1685604374) {
                                                         break label900;
                                                      }

                                                      var127 ^= 91866227;
                                                      if (var6.startsWith(var110) != (1443443342 ^ var127)) {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                               case 112297978:
                                                                  var127 ^= 484061289;
                                                                  return (boolean)((byte)(1255342822 ^ var127));
                                                               case 403979854:
                                                                  break;
                                                               case 1852676617:
                                                               default:
                                                                  break label911;
                                                               case 2061026242:
                                                                  return (boolean)((byte)(1255342822 ^ var127));
                                                            }
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1337355150) {
                                                         break label817;
                                                      }

                                                      var127 = 1243719975 ^ var127;
                                                      String var111 = hlsnioaxpp(m2126(), m2120(), var127);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -515580600) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -515580600) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1500866751 ^ var127));

                                                         int var157 = 1765838674 ^ var127;
                                                         throw new RuntimeException("double");
                                                      }

                                                      var127 = 1224356434 ^ var127;
                                                      if (var6.matches(var111) == (1423092219 ^ var127)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1500164134) {
                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1174308706) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (723740052 ^ var127)) {
                                                                  int var155 = 691944262 ^ var127;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1500164134
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (911147489 ^ var127)) {
                                                                     var155 = 760467888 ^ var127;
                                                                     throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         var127 = 503425820 ^ var127;
                                                         return (boolean)((byte)(1255342822 ^ var127));
                                                      }

                                                      var127 = m2127(var127, 878148339);
                                                   } else {
                                                      label768:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                            case 135058138:
                                                               var127 ^= 2087192258;
                                                               break label768;
                                                            case 292350226:
                                                            default:
                                                               break label811;
                                                            case 357642479:
                                                               break label768;
                                                            case 2119191680:
                                                         }
                                                      }
                                                   }

                                                   if (var4.f2100.isEnabled() != (1619383048 ^ var127)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 70162499) {
                                                         break label897;
                                                      }

                                                      var127 ^= 1643051121;
                                                      if (var103 != null) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 190405576) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 190405576) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1312225004 ^ var127));

                                                            int var168 = 402106607 ^ var127;
                                                            throw new IOException("double");
                                                         }

                                                         var127 = 1443892910 ^ var127;
                                                         if (var103.getDisplayName() != null) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1143394630) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1143394630) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1984585385 ^ var127));

                                                               int var167 = 1154772069 ^ var127;
                                                               throw new RuntimeException("double");
                                                            }

                                                            var127 = 1635061667 ^ var127;
                                                            String var123 = var103.getDisplayName().getFormattedText();
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1334750303) {
                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1207158144) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1674536972 ^ var127)) {
                                                                     int var165 = 1449104857 ^ var127;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1334750303
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (578651973 ^ var127)) {
                                                                        var165 = 1394278096 ^ var127;
                                                                        throw new IllegalAccessException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            var127 = 1307737094 ^ var127;
                                                            if (var123 != null) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -538791021) {
                                                                  break label807;
                                                               }

                                                               var127 = 408586415 ^ var127;
                                                               String var112 = hlsnioaxpp(m2124(), m2120(), var127);
                                                               if (var123.startsWith(var112) != (1671880413 ^ var127)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 490141419) {
                                                                     var127 = 1309940326 ^ var127;
                                                                     return (boolean)((byte)(766690490 ^ var127));
                                                                  }
                                                                  break label813;
                                                               }

                                                               var127 = m2127(var127, 5447721);
                                                            } else {
                                                               label707:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                                     case 3710080:
                                                                        var127 ^= 403286150;
                                                                     case 747424802:
                                                                        break label707;
                                                                     case 1555423279:
                                                                        break;
                                                                     case 2028457739:
                                                                     default:
                                                                        break label817;
                                                                  }
                                                               }
                                                            }
                                                         } else {
                                                            var127 = 881777443 ^ var127;
                                                         }
                                                      } else {
                                                         label713:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                               case 22313386:
                                                                  var127 ^= 1654576525;
                                                                  break label713;
                                                               case 74478401:
                                                               default:
                                                                  break label898;
                                                               case 271952224:
                                                                  break;
                                                               case 717827209:
                                                                  break label713;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      label760:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                            case 184756314:
                                                               var127 ^= 57683452;
                                                            case 731495281:
                                                               break label760;
                                                            case 799539134:
                                                            default:
                                                               break label901;
                                                            case 1259745743:
                                                         }
                                                      }
                                                   }

                                                   if (var4.f2101.isEnabled() != (1677065972 ^ var127)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 531625891) {
                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 2074137418) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1769421836 ^ var127)) {
                                                               int var173 = 1756258619 ^ var127;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 531625891
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1262259495 ^ var127)) {
                                                                  var173 = 846543520 ^ var127;
                                                                  throw new IllegalAccessException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      var127 ^= 798481393;
                                                      double var67 = var0.posX;
                                                      double var115 = var0.prevPosX;
                                                      double var212;
                                                      if (((var212 = var67 - var115) == 0.0 ? 0 : (var212 < 0.0 ? -1 : 1)) == (1281500421 ^ var127)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1662068778) {
                                                            break label898;
                                                         }

                                                         var127 = 671814860 ^ var127;
                                                         double var71 = var0.posY;
                                                         double var118 = var0.prevPosY;
                                                         double var213;
                                                         if (((var213 = var71 - var118) == 0.0 ? 0 : (var213 < 0.0 ? -1 : 1)) == (1684615625 ^ var127)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 592023115) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 592023115) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1965644235 ^ var127));

                                                               int var171 = 111087795 ^ var127;
                                                               throw new IOException("double");
                                                            }

                                                            var127 = 511435018 ^ var127;
                                                            double var75 = var0.posZ;
                                                            double var121 = var0.prevPosZ;
                                                            double var214;
                                                            if (((var214 = var75 - var121) == 0.0 ? 0 : (var214 < 0.0 ? -1 : 1)) == (2048053443 ^ var127)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -795441637) {
                                                                  var127 = 1191141751 ^ var127;
                                                                  return (boolean)((byte)(1022210485 ^ var127));
                                                               }
                                                               break label900;
                                                            }

                                                            var127 = 1192623598 ^ var127;
                                                         } else {
                                                            var127 = m2127(var127, 1500388580);
                                                         }
                                                      } else {
                                                         var127 = 1902446632 ^ var127;
                                                      }
                                                   } else {
                                                      var127 = 1592972249 ^ var127;
                                                   }

                                                   if (var4.f2102.isEnabled() != (1023880493 ^ var127)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -398890647) {
                                                         break label899;
                                                      }

                                                      var127 = 1460197575 ^ var127;
                                                      int var83 = var0.ticksExisted;
                                                      byte var113 = (byte)(1779430910 ^ var127);
                                                      if (var83 < var113) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1350545235) {
                                                            var127 = 479405135 ^ var127;
                                                            return (boolean)((byte)(1989988772 ^ var127));
                                                         }
                                                         break label811;
                                                      }

                                                      var127 = m2127(var127, 1332980826);
                                                   } else {
                                                      var127 = m2127(var127, 410743965);
                                                   }

                                                   if (var4.f2103.isEnabled() == (628906416 ^ var127)) {
                                                      var127 = m2127(var127, 446352620);
                                                      return (boolean)((byte)(1072076124 ^ var127));
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 736284033) {
                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1511060296) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1189300177 ^ var127)) {
                                                            int var188 = 348534148 ^ var127;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 736284033
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (673612481 ^ var127)) {
                                                               var188 = 1639811575 ^ var127;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   }

                                                   var127 = 1864048803 ^ var127;
                                                   if (var103 == null) {
                                                      var127 = m2127(var127, 1971448911);
                                                      return (boolean)((byte)(1072076124 ^ var127));
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1396426906) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1396426906) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1961235507 ^ var127));

                                                      int var187 = 1265050314 ^ var127;
                                                      throw new IllegalAccessException("double");
                                                   }

                                                   var127 = 433820985 ^ var127;
                                                   ScorePlayerTeam var124 = var103.getPlayerTeam();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1645780654) {
                                                      var127 = 430151770 ^ var127;
                                                      if (var124 == null) {
                                                         var127 = 1979310380 ^ var127;
                                                         return (boolean)((byte)(1072076124 ^ var127));
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1358668674) {
                                                         var127 = 1570263503 ^ var127;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1137103368) {
                                                            var127 = 601853638 ^ var127;
                                                            if (var124.getTeamName().isEmpty() != (878226297 ^ var127)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1564124215) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1564124215) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1620632095 ^ var127));

                                                                  int var186 = 106202616 ^ var127;
                                                                  throw new RuntimeException("double");
                                                               }

                                                               var127 = 1524910160 ^ var127;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1978079563) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1978079563) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (983717119 ^ var127));

                                                                  int var185 = 1795162733 ^ var127;
                                                                  throw new IllegalAccessException("double");
                                                               }

                                                               var127 = 1360783224 ^ var127;
                                                               String var96 = var124.getColorPrefix();
                                                               String var114 = hlsnioaxpp(m2125(), m2120(), var127);
                                                               if (var96.equals(var114) != (1067910225 ^ var127)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -46652791) {
                                                                     var127 = 1881361366 ^ var127;
                                                                     return (boolean)((byte)(1334071174 ^ var127));
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -13325599) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (282003551 ^ var127)) {
                                                                        int var183 = 2065129527 ^ var127;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -46652791
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (384024835 ^ var127)) {
                                                                           var183 = 1213862185 ^ var127;
                                                                           throw new IOException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               var127 = 4296973 ^ var127;
                                                               return (boolean)((byte)(1072076124 ^ var127));
                                                            }

                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                                  case 90962018:
                                                                     var127 ^= 197017125;
                                                                     return (boolean)((byte)(1072076124 ^ var127));
                                                                  case 406706470:
                                                                     break;
                                                                  case 1132371757:
                                                                     return (boolean)((byte)(1072076124 ^ var127));
                                                                  case 1615447836:
                                                                  default:
                                                                     break label814;
                                                               }
                                                            }
                                                         }
                                                         break label813;
                                                      }
                                                      break label899;
                                                   }
                                                   break label810;
                                                }

                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1315578015) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (314696543 ^ var127));

                                                int var162 = 1278764402 ^ var127;
                                                throw new IOException("double");
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 270098083) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1156585506 ^ var127)) {
                                                   int var209 = 1742579409 ^ var127;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 972888330
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (826654370 ^ var127)) {
                                                      var209 = 636265543 ^ var127;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1114763967
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (27546837 ^ var127)) {
                                                         var209 = 2116626830 ^ var127;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1586581200) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1886696916 ^ var127)) {
                                                int var204 = 136016004 ^ var127;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -299975989
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1542232043 ^ var127)) {
                                                   var204 = 852293788 ^ var127;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1055675891
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1183038026 ^ var127)) {
                                                      var204 = 40621213 ^ var127;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1866526067
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (2003595347 ^ var127)) {
                                                         var204 = 929140683 ^ var127;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -408264117
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1280362462 ^ var127)) {
                                                            var204 = 2135512472 ^ var127;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -635203991) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1847270547 ^ var127)) {
                                             int var198 = 1399854400 ^ var127;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -412176816
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1331850755 ^ var127)) {
                                                var198 = 2004344253 ^ var127;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -538791021
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (757538170 ^ var127)) {
                                                   var198 = 1997012210 ^ var127;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 841722384
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (520054604 ^ var127)) {
                                                      var198 = 651723584 ^ var127;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 214051840
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1923623472 ^ var127)) {
                                                         var198 = 1509303686 ^ var127;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1066858626) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1402913720 ^ var127));

                                    int var163 = 667659770 ^ var127;
                                    throw new RuntimeException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1823960734) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (664422269 ^ var127)) {
                                       int var190 = 1306087654 ^ var127;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1685604374
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (2070446596 ^ var127)) {
                                          var190 = 159854502 ^ var127;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -795441637
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1256709337 ^ var127)) {
                                             var190 = 872172629 ^ var127;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1452807994
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (644592843 ^ var127)) {
                                                var190 = 673008269 ^ var127;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1808579920
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (409151944 ^ var127)) {
                                                   var190 = 331307121 ^ var127;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -2091102720
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1445990948 ^ var127)) {
                                                      var190 = 645013914 ^ var127;
                                                      throw new RuntimeException();
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -49890775) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1547639702 ^ var127)) {
                                    int var176 = 925443938 ^ var127;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1645780654
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1518424986 ^ var127)) {
                                       var176 = 1372036862 ^ var127;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1350545235) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1090061831 ^ var127));

                           int var175 = 951287135 ^ var127;
                           throw new RuntimeException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1358668674) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1137568565 ^ var127)) {
                              int var178 = 1521383869 ^ var127;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 2065526481 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (2097443044 ^ var127)
                                 )
                               {
                                 var178 = 982121094 ^ var127;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -398890647
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (110176677 ^ var127)) {
                                    var178 = 232780145 ^ var127;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1137103368) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1065432112 ^ var127)) {
                           int var181 = 419210857 ^ var127;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 490141419 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1069508135 ^ var127)) {
                              var181 = 388413212 ^ var127;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1660212032) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (916190486 ^ var127));

                  int var203 = 1260001458 ^ var127;
                  throw new IllegalAccessException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1662068778) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (203794558 ^ var127));

               int var172 = 1900664854 ^ var127;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 70162499) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (521002791 ^ var127)) {
                  int var169 = 1225070093 ^ var127;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 149610081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (798180516 ^ var127)) {
                     var169 = 1457604884 ^ var127;
                     throw new IOException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1337355150) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1230674734 ^ var127));

         int var164 = 812460282 ^ var127;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1585666022) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (614466909 ^ var127)) {
            int var158 = 118668456 ^ var127;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -412250719 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (693604327 ^ var127)) {
               var158 = 2057224859 ^ var127;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1669834837 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (518677677 ^ var127)) {
                  var158 = 1597152854 ^ var127;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   static {
      f2106[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2106[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2106[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2106[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2106[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2106[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2106[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2106[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2106[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2106[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2106[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2106[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2106[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2106[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2106[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2106[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2106[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2106[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2106[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var6 = 717512012;
      int var3 = new Random(-8751430425208301142L).nextInt();
      f2104 = 1556784183 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1445128801) {
         f2095 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -206832206) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1659805857
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1445128801
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1346823064
         );

         throw new RuntimeException();
      }
   }

   public static String hlsnioaxpp(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2120() {
      return new byte[]{30, 6, 99, 62, 105, 90, 6, 110, 18, 24, 58, 93, 126, 56};
   }

   private static byte[] m2121() {
      return new byte[]{-45, -56, 83, 71, 80, 50, 50, 31};
   }

   private static byte[] m2122() {
      return new byte[]{-46, -49, 84, 43};
   }

   private static byte[] m2123() {
      return new byte[]{-47, -54, 90, -96};
   }

   private static byte[] m2124() {
      return new byte[]{-47, -49, 84, 84, 81, 44, 54, 10, 35, 104, 11, 54};
   }

   private static byte[] m2125() {
      return new byte[]{-47, -55, 85, -82, 80, 8};
   }

   private static byte[] m2126() {
      return new byte[]{
         -44,
         -50,
         81,
         84,
         91,
         50,
         53,
         60,
         37,
         1,
         13,
         21,
         74,
         75,
         45,
         24,
         80,
         83,
         93,
         93,
         52,
         119,
         32,
         18,
         9,
         49,
         73,
         81,
         41,
         79,
         87,
         61,
         90,
         69,
         53,
         104,
         38,
         25,
         8,
         20,
         76,
         47
      };
   }

   private static int m2127(int var0, int var1) {
      return var1 ^ var0;
   }
}
