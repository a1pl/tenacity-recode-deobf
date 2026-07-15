package a.modules.impl.combat;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C244 extends C72 {
   private static final Minecraft f1414;
   private static int f1415;
   private transient int f1416;
   private static byte[] f1417 = m1187();
   private static String[] f1418 = new String[15];

   public C244() {
      int var7 = 1873176674;
      C16 var3 = C16.COMBAT;
      super("Teams", var3, "Filters teammates from combat targets");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
            case 139593115:
            case 663731799:
               var7 = 1040467875;
               this.f1416 = 819630709 ^ f1415;
               var7 = m1188(var7, 122248760);
               int var10000 = 490030417 ^ var7;
               return;
            case 504702414:
            default:
               throw new RuntimeException();
            case 1006928016:
         }
      }
   }

   public static boolean isSameTeam(EntityPlayer var0) {
      int var17;
      label143: {
         var17 = 326542337;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1682628600) {
            var17 = 387523176;
            if (var0 == null) {
               var17 = m1188(var17, 2143182476);
               return (boolean)((byte)(1755806948 ^ var17));
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1194781888) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1194781888) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 163606893);

               throw new IOException("double");
            }

            var17 = 760265785;
            if (f1414.thePlayer == null) {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                     case 130826750:
                        var17 = 1755806948;
                        return (boolean)((byte)(1755806948 ^ var17));
                     case 480798771:
                        return (boolean)((byte)(1755806948 ^ var17));
                     case 495071950:
                        break;
                     case 2017768369:
                     default:
                        break label143;
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1787158985) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1787158985) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 898283452);

               throw new IllegalAccessException("double");
            }

            var17 = 150541396;
            if (f1414.theWorld == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1204331168) {
                  var17 = 1755806948;
                  return (boolean)((byte)(1755806948 ^ var17));
               }
               break label143;
            }

            label139:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                  case 23240603:
                     var17 = 598123540;
                     break label139;
                  case 90729838:
                     break;
                  case 953056195:
                     break label139;
                  case 1840084446:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1161553699) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 867948833);

                     throw new IllegalAccessException("double");
               }
            }

            C244 var2 = m1186();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 490021025) {
               var17 = 1893949070 ^ var17;
               if (var2 != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1708141358) {
                     var17 ^= 253020865;
                     if (var2.isEnabled() != (1548824667 ^ var17)) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                              case 48042465:
                                 int var25 = 841616060 ^ var17;
                              case 717533148:
                                 return C294.isSameTeam(var0);
                              case 545152032:
                                 break;
                              case 1034689979:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1943656251) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (745038879 ^ var17));

                                 int var24 = 854228055 ^ var17;
                                 throw new IOException("double");
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -494304550) {
                        var17 = 347121690 ^ var17;
                        return (boolean)((byte)(1222744129 ^ var17));
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1708141358) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1389548983 ^ var17)) {
                        int var22 = 1182483950 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -494304550 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1873370571 ^ var17)) {
                           var22 = 1686868656 ^ var17;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               } else {
                  var17 = 463758043 ^ var17;
                  return (boolean)((byte)(1222744129 ^ var17));
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1682628600) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1271416826 ^ var17)) {
               int var10000 = 1083811739 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 490021025 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1045769777 ^ var17)) {
                  var10000 = 72880184 ^ var17;
                  throw new RuntimeException();
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1204331168) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (1422460452 ^ var17));

      int var26 = 64920722 ^ var17;
      throw new IOException("double");
   }

   public static boolean hasTeamColor(EntityLivingBase var0) {
      int var17;
      label165: {
         label153: {
            var17 = 1514040758;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -772575822) {
               var17 = 2054878382;
               if (var0 == null) {
                  var17 = m1188(var17, 1292869908);
                  return (boolean)((byte)(930436538 ^ var17));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -740842125) {
                  break label153;
               }

               var17 = 2032380416;
               if (f1414.thePlayer == null) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 168802422:
                           return (boolean)((byte)(930436538 ^ var17));
                        case 179658819:
                           var17 = 930436538;
                           return (boolean)((byte)(930436538 ^ var17));
                        case 462332798:
                           break;
                        case 1174374087:
                        default:
                           break label153;
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -920825853) {
                  var17 = 94601939;
                  if (f1414.theWorld == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 756815512) {
                        var17 = 930436538;
                        return (boolean)((byte)(930436538 ^ var17));
                     }
                     break label153;
                  }

                  label139:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 88690438:
                           var17 = 1152125411;
                        case 550722649:
                           break label139;
                        case 1957065487:
                           break;
                        case 2071170128:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1146442287) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 975019589);

                           throw new IllegalAccessException("double");
                     }
                  }

                  C244 var2 = m1186();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 627068698) {
                     break label165;
                  }

                  var17 ^= 1520981138;
                  if (var2 != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -266146936) {
                        var17 = 268729771 ^ var17;
                        if (var2.isEnabled() != (234889434 ^ var17)) {
                           int var21 = 2062558325 ^ var17;
                           return C294.hasTeamColor(var0);
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1879115472) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1879115472) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (13121564 ^ var17));

                           int var20 = 1253126043 ^ var17;
                           throw new RuntimeException("double");
                        }

                        var17 = 298714126 ^ var17;
                        return (boolean)((byte)(533603540 ^ var17));
                     }
                     break label165;
                  }

                  label132:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 170421006:
                           var17 ^= 30046629;
                           return (boolean)((byte)(533603540 ^ var17));
                        case 490016842:
                           break;
                        case 1901775996:
                        default:
                           break label132;
                        case 1994845347:
                           return (boolean)((byte)(533603540 ^ var17));
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -920825853) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (981944326 ^ var17)) {
                  int var10000 = 185177128 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -772575822 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1573313323 ^ var17)) {
                     var10000 = 1846043934 ^ var17;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 756815512) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (237960435 ^ var17)) {
               int var26 = 1226120150 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -740842125 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1593805972 ^ var17)) {
                  var26 = 1245992561 ^ var17;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -266146936) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (384586141 ^ var17)) {
            int var22 = 2093771923 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1484774021 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1171202129 ^ var17)) {
               var22 = 406576859 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -26138976 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1758352510 ^ var17)) {
                  var22 = 1615465614 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 627068698 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1201566198 ^ var17)) {
                     var22 = 2061384367 ^ var17;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   private static C244 m1186() {
      int var12 = 1177077256;
      if (C359.INSTANCE == null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 826683458) {
            return null;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 826683458) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1365049949);

            throw new IOException("double");
         }
      } else {
         label105: {
            var12 = m1188(var12, 2146325300);
            C342 var2 = C359.INSTANCE.getModuleCollection();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -835409439) {
               var12 ^= 1479201174;
               if (var2 != null) {
                  var12 = m1188(var12, 1981825951);
                  C244 var24 = var2.getModule(C244.class);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1100990040) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1100990040) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (1272503085 ^ var12));

                     int var23 = 611459857 ^ var12;
                     throw new IOException("double");
                  }

                  int var22 = 372916293 ^ var12;
                  return var24;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 258090323) {
                  break label105;
               }

               var12 ^= 480415149;
               Object var6 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -361347013) {
                  var12 = m1188(var12, 1996738237);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 66401461) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var13) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                        case -2135805389:
                           var12 = 608835770 ^ var12;
                           break;
                        case 1382563280:
                           var12 = m1188(var12, 1578195270);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1562183710) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                           case 57846868:
                              int var20 = 1437211020 ^ var12;
                              return (C244)var6;
                           case 362430356:
                           default:
                              break label105;
                           case 939587179:
                              break;
                           case 1134622156:
                              return (C244)var6;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -835409439) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1401760686 ^ var12)) {
                  int var10000 = 1904337810 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1562183710 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1134233896 ^ var12)) {
                     var10000 = 1191237141 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -361347013 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1467544960 ^ var12)) {
                        var10000 = 492426916 ^ var12;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1382563280 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (874014089 ^ var12)) {
                           var10000 = 1871236948 ^ var12;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 258090323) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (1150854009 ^ var12));

         int var21 = 537618241 ^ var12;
         throw new IllegalAccessException("double");
      }
   }

   static {
      f1418[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f1418[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f1418[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f1418[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f1418[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f1418[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f1418[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f1418[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f1418[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f1418[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f1418[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f1418[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f1418[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f1418[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f1418[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var6 = 1617160025;
      int var3 = new Random(-1320752129541061058L).nextInt();
      f1415 = -917254967 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 52378315) {
         f1414 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1822024158) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 137912157
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 52378315
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1432570924
         );

         throw new IOException();
      }
   }

   public static String ikbxxcljla(byte[] var0, int var1) {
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
         byte[] var28 = f1417;
         int var35 = f1417.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m1187() {
      return new byte[]{
         20,
         127,
         114,
         59,
         77,
         73,
         84,
         35,
         58,
         88,
         37,
         17,
         79,
         51,
         91,
         56,
         58,
         24,
         6,
         14,
         15,
         75,
         41,
         74,
         100,
         124,
         42,
         118,
         92,
         35,
         23,
         94,
         85,
         55,
         73,
         22,
         44,
         61,
         105,
         90,
         98,
         63,
         38,
         112,
         8,
         37,
         108,
         116,
         14,
         78,
         17,
         74,
         115,
         33,
         87,
         4,
         77,
         75,
         45,
         4,
         22,
         24,
         119,
         23,
         36,
         34,
         76,
         92,
         78,
         2,
         19,
         111,
         123,
         50,
         76,
         54,
         103,
         107,
         55,
         72,
         68,
         106,
         1,
         70,
         54,
         123,
         111,
         115,
         87,
         21,
         12,
         67,
         68,
         39,
         83,
         111,
         29,
         66,
         8,
         16,
         73,
         96,
         20,
         110,
         79,
         88
      };
   }

   private static int m1188(int var0, int var1) {
      return var1 ^ var0;
   }
}
