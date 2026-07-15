package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C201 {
   private static final Minecraft f1157;
   private static int f1158;
   private transient int f1159;
   private static String[] f1160 = new String[18];

   private C201() {
      int var4 = 248157445;
      this.f1159 = 1726237971 ^ f1158;
      m1012(var4, 127954824);
   }

   public static List<EntityLivingBase> getTargets(boolean var0, boolean var1, boolean var2, boolean var3, float var4) {
      int var106;
      label1312: {
         label1311: {
            label1310: {
               label1460: {
                  label1307: {
                     label1306: {
                        label1305: {
                           label1304: {
                              label1303: {
                                 label1302: {
                                    label1301: {
                                       label1300: {
                                          label1436: {
                                             label1461: {
                                                label1296: {
                                                   label1295: {
                                                      label1294: {
                                                         label1293: {
                                                            label1438: {
                                                               label1291: {
                                                                  label1373: {
                                                                     var106 = 1959298306;
                                                                     label1069:
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1505482733) {
                                                                        var106 = 519006538;
                                                                        ArrayList var5 = new ArrayList();
                                                                        ArrayList var7 = var5;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -142914992) {
                                                                           break label1373;
                                                                        }

                                                                        var106 = 1255970884;
                                                                        if (f1157.theWorld == null) {
                                                                           return var5;
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1457832482) {
                                                                           break label1291;
                                                                        }

                                                                        var106 = 1775856923;
                                                                        if (f1157.thePlayer == null) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1321953499) {
                                                                              return var5;
                                                                           }
                                                                           break label1436;
                                                                        }

                                                                        label1287:
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                              case 219491005:
                                                                                 var106 = 369273286;
                                                                                 break label1287;
                                                                              case 284164361:
                                                                              default:
                                                                                 break label1069;
                                                                              case 486914296:
                                                                                 break label1287;
                                                                              case 611071953:
                                                                           }
                                                                        }

                                                                        Iterator var8 = f1157.theWorld.loadedEntityList.iterator();
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1340781008) {
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1340781008) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != (858032932 ^ var106));

                                                                           int var220 = 1455609144 ^ var106;
                                                                           throw new IllegalAccessException("double");
                                                                        }

                                                                        var106 = 447048053 ^ var106;

                                                                        label1280:
                                                                        while (true) {
                                                                           if (var8.hasNext() == (212320435 ^ var106)) {
                                                                              var106 = 54906757 ^ var106;
                                                                              Comparator var82 = Comparator.comparingDouble(C274::distanceToEntity);
                                                                              var7.sort(var82);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 2131786160) {
                                                                                 int var219 = 1374256088 ^ var106;
                                                                                 return var7;
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 2131786160) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1967305389 ^ var106)) {
                                                                                    int var217 = 888293013 ^ var106;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1409909746
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (756311693 ^ var106)) {
                                                                                       var217 = 67176773 ^ var106;
                                                                                       throw new RuntimeException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1698563480) {
                                                                              break label1438;
                                                                           }

                                                                           var106 = 1043829221 ^ var106;
                                                                           Entity var9 = (Entity)var8.next();
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1803384143) {
                                                                              break;
                                                                           }

                                                                           var106 = 1890646777 ^ var106;
                                                                           if (var9 instanceof EntityLivingBase == (1109437359 ^ var106)) {
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 285564282) {
                                                                                 break label1438;
                                                                              }

                                                                              var106 = 945621090 ^ var106;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -739434901) {
                                                                                 break label1460;
                                                                              }

                                                                              var106 = m1012(var106, 944408945);

                                                                              try {
                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106) != 4890875) {
                                                                                    throw null;
                                                                                 }

                                                                                 throw new RuntimeException();
                                                                              } catch (RuntimeException var105) {
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                    case 297358818:
                                                                                       var106 = 797635402 ^ var106;
                                                                                       break;
                                                                                    case 726621219:
                                                                                       var106 = m1012(var106, 148124274);
                                                                                       break;
                                                                                    default:
                                                                                       throw new IllegalAccessException("Error in hash");
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1844367283) {
                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 726621219) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (225181841 ^ var106)) {
                                                                                          int var205 = 1218814026 ^ var106;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1844367283
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                == (59589173 ^ var106)) {
                                                                                             var205 = 1174348854 ^ var106;
                                                                                             throw new RuntimeException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 var106 = 1629100357 ^ var106;
                                                                              }
                                                                           } else {
                                                                              var106 = m1012(var106, 1428622662);
                                                                              EntityLivingBase var10 = (EntityLivingBase)var9;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1203947704) {
                                                                                 break label1293;
                                                                              }

                                                                              var106 ^= 1041320446;
                                                                              EntityPlayerSP var84 = f1157.thePlayer;
                                                                              if (var10 == var84) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1219983545) {
                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1059149845) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (2003311427 ^ var106)) {
                                                                                          int var199 = 45632681 ^ var106;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1219983545
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                == (1024263603 ^ var106)) {
                                                                                             var199 = 1462210159 ^ var106;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1380281938
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                   == (941673277 ^ var106)) {
                                                                                                var199 = 2105273564 ^ var106;
                                                                                                throw new IllegalAccessException("double");
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 var106 = 1877411044 ^ var106;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 932143002) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 932143002) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != (650337108 ^ var106));

                                                                                    int var198 = 1107611519 ^ var106;
                                                                                    throw new RuntimeException("double");
                                                                                 }

                                                                                 var106 = m1012(var106, 953875721);

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106) != 74646191) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new IOException();
                                                                                 } catch (IOException var104) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                       case -802353960:
                                                                                          var106 = 1297102353 ^ var106;
                                                                                          break;
                                                                                       case -245844013:
                                                                                          var106 = m1012(var106, 696156528);
                                                                                          break;
                                                                                       default:
                                                                                          throw new RuntimeException("Error in hash");
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1163084718) {
                                                                                       break label1306;
                                                                                    }

                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                          case 25823286:
                                                                                             continue label1280;
                                                                                          case 154501838:
                                                                                             var106 ^= 1542608697;
                                                                                             continue label1280;
                                                                                          case 292614019:
                                                                                          default:
                                                                                             break label1291;
                                                                                          case 437700827:
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              } else {
                                                                                 label1277:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                       case 261899818:
                                                                                          var106 ^= 2112962833;
                                                                                       case 1709156474:
                                                                                          break label1277;
                                                                                       case 1837862027:
                                                                                       default:
                                                                                          break label1373;
                                                                                       case 2042268816:
                                                                                    }
                                                                                 }

                                                                                 if (var10.isDead != (1424469510 ^ var106)) {
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                          case 75544012:
                                                                                             var106 ^= 1480617653;
                                                                                             continue label1280;
                                                                                          case 527382094:
                                                                                          default:
                                                                                             break label1294;
                                                                                          case 1695351849:
                                                                                             continue label1280;
                                                                                          case 2081201780:
                                                                                       }
                                                                                    }
                                                                                 } else {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1489145806) {
                                                                                       while (true) {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -777959485) {
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                             == (1767057179 ^ var106)) {
                                                                                             int var190 = 2080454938 ^ var106;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1489145806
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                   == (1049090470 ^ var106)) {
                                                                                                var190 = 670986666 ^ var106;
                                                                                                throw new IllegalAccessException("double");
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    var106 = 775672584 ^ var106;
                                                                                    if (var10.deathTime > (2061270286 ^ var106)) {
                                                                                       var106 = m1012(var106, 1987820989);
                                                                                    } else {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -689706893) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -689706893) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != (1497037713 ^ var106)
                                                                                          );

                                                                                          int var189 = 1623030555 ^ var106;
                                                                                          throw new RuntimeException("double");
                                                                                       }

                                                                                       var106 = 361453153 ^ var106;
                                                                                       float var37 = var10.getHealth();
                                                                                       float var229;
                                                                                       if (((var229 = var37 - 0.0F) == 0.0F ? 0 : (var229 < 0.0F ? -1 : 1))
                                                                                          <= (1867983727 ^ var106)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 2058967931) {
                                                                                             break label1307;
                                                                                          }

                                                                                          var106 = 609520328 ^ var106;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1478298938) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1478298938) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                   != (1394223453 ^ var106)
                                                                                             );

                                                                                             int var183 = 669901912 ^ var106;
                                                                                             throw new RuntimeException("double");
                                                                                          }

                                                                                          label1027:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                                case 22495792:
                                                                                                   var106 ^= 1196798098;
                                                                                                   break label1027;
                                                                                                case 516301760:
                                                                                                default:
                                                                                                   break label1461;
                                                                                                case 1055568123:
                                                                                                   break label1027;
                                                                                                case 2001954619:
                                                                                             }
                                                                                          }

                                                                                          try {
                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106) != 132566272) {
                                                                                                throw null;
                                                                                             }

                                                                                             throw new RuntimeException();
                                                                                          } catch (RuntimeException var103) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                case 569460595:
                                                                                                   var106 = 1601046883 ^ var106;
                                                                                                   break;
                                                                                                case 1655736744:
                                                                                                   var106 = 923152568 ^ var106;
                                                                                                   break;
                                                                                                default:
                                                                                                   throw new RuntimeException("Error in hash");
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -629076887) {
                                                                                                break label1312;
                                                                                             }

                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                                   case 4667157:
                                                                                                      continue label1280;
                                                                                                   case 48986705:
                                                                                                      var106 ^= 938991934;
                                                                                                      continue label1280;
                                                                                                   case 1268687605:
                                                                                                      break;
                                                                                                   case 1302455320:
                                                                                                   default:
                                                                                                      break label1310;
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       } else {
                                                                                          var106 = 1573201574 ^ var106;
                                                                                          if (var10 instanceof EntityArmorStand != (848432585 ^ var106)) {
                                                                                             var106 = 1043713402 ^ var106;
                                                                                          } else {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1802473911) {
                                                                                                while (true) {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1802473911
                                                                                                   ) {
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                      == (864713006 ^ var106)) {
                                                                                                      int var175 = 1765763925 ^ var106;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            == -1823613398
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            == (1605041584 ^ var106)) {
                                                                                                         var175 = 1381235744 ^ var106;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               == -1619283469
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               == (416898077 ^ var106)) {
                                                                                                            var175 = 733740869 ^ var106;
                                                                                                            throw new RuntimeException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             var106 = 1666010152 ^ var106;
                                                                                             if (var10 instanceof EntityBat != (1373585889 ^ var106)) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1896214774) {
                                                                                                   break label1310;
                                                                                                }

                                                                                                var106 ^= 1196530256;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1267278456) {
                                                                                                   break label1306;
                                                                                                }

                                                                                                var106 = 1544547279 ^ var106;

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106) != 5900149) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new IllegalAccessException();
                                                                                                } catch (IllegalAccessException var102) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                      case 1409909746:
                                                                                                         var106 = 533222450 ^ var106;
                                                                                                         break;
                                                                                                      case 1798633867:
                                                                                                         var106 = m1012(var106, 942668669);
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IOException("Error in hash");
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1437916574
                                                                                                      )
                                                                                                    {
                                                                                                      break label1307;
                                                                                                   }

                                                                                                   var106 = 1508812031 ^ var106;
                                                                                                }
                                                                                             } else {
                                                                                                label1269:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                                      case 17705396:
                                                                                                      default:
                                                                                                         break label1295;
                                                                                                      case 51169046:
                                                                                                         break label1269;
                                                                                                      case 245423740:
                                                                                                         var106 ^= 387126321;
                                                                                                         break label1269;
                                                                                                      case 595722107:
                                                                                                   }
                                                                                                }

                                                                                                if (var10 instanceof EntityPlayer != (1187796432 ^ var106)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 912436866) {
                                                                                                      while (true) {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               != -646556110
                                                                                                         ) {
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            == (1523053017 ^ var106)) {
                                                                                                            int var154 = 1831163245 ^ var106;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                  == 912436866
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                  == (1666478886 ^ var106)) {
                                                                                                               var154 = 343591578 ^ var106;
                                                                                                               throw new RuntimeException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   var106 = 933178480 ^ var106;
                                                                                                   EntityPlayer var11 = (EntityPlayer)var10;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1969500925
                                                                                                      )
                                                                                                    {
                                                                                                      break label1304;
                                                                                                   }

                                                                                                   var106 ^= 728045076;
                                                                                                   if (var11.isInvisible() != (1513516980 ^ var106)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != -776766046) {
                                                                                                         break label1304;
                                                                                                      }

                                                                                                      var106 = 115098219 ^ var106;
                                                                                                      if (var2 == (1558851039 ^ var106)) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != -414093574) {
                                                                                                            break label1303;
                                                                                                         }

                                                                                                         var106 = 134297858 ^ var106;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != -1487362326) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                     != -1487362326
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                  != (81815987 ^ var106)
                                                                                                            );

                                                                                                            int var140 = 1161415028 ^ var106;
                                                                                                            throw new IllegalAccessException("double");
                                                                                                         }

                                                                                                         var106 = m1012(var106, 101470036);

                                                                                                         try {
                                                                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)
                                                                                                               != 10490814) {
                                                                                                               throw null;
                                                                                                            }

                                                                                                            throw new IllegalAccessException();
                                                                                                         } catch (IllegalAccessException var99) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                               case -1757750198:
                                                                                                                  var106 = 2052183783 ^ var106;
                                                                                                                  break;
                                                                                                               case 1365151115:
                                                                                                                  var106 = 1117609183 ^ var106;
                                                                                                                  break;
                                                                                                               default:
                                                                                                                  throw new IOException("Error in hash");
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               != 1169451889) {
                                                                                                               break label1312;
                                                                                                            }

                                                                                                            while (true) {
                                                                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                                                  case 249666227:
                                                                                                                     var106 ^= 605113821;
                                                                                                                     continue label1280;
                                                                                                                  case 384836244:
                                                                                                                     break;
                                                                                                                  case 516419278:
                                                                                                                     continue label1280;
                                                                                                                  case 1199815311:
                                                                                                                  default:
                                                                                                                     while (true) {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var106
                                                                                                                              )
                                                                                                                              != 1365151115
                                                                                                                        ) {
                                                                                                                        }

                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var106
                                                                                                                           )
                                                                                                                           == (665757432 ^ var106)) {
                                                                                                                           int var10000 = 503324993 ^ var106;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var106
                                                                                                                                 )
                                                                                                                                 == 764834491
                                                                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var106
                                                                                                                                 )
                                                                                                                                 == (263039666 ^ var106)) {
                                                                                                                              var10000 = 1801818770 ^ var106;
                                                                                                                              throw new IOException("double");
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }

                                                                                                      var106 = 382675849 ^ var106;
                                                                                                   } else {
                                                                                                      var106 ^= 269707746;
                                                                                                   }

                                                                                                   if (C244.isSameTeam(var11) != (1243940438 ^ var106)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != 1361588914) {
                                                                                                         break label1304;
                                                                                                      }

                                                                                                      var106 = 1845742759 ^ var106;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != 557209481) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                  != 557209481
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               != (1186674715 ^ var106)
                                                                                                         );

                                                                                                         int var149 = 1259290273 ^ var106;
                                                                                                         throw new RuntimeException("double");
                                                                                                      }

                                                                                                      var106 = m1012(var106, 394142388);

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)
                                                                                                            != 58487133) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new IOException();
                                                                                                      } catch (IOException var100) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                            case -1742104661:
                                                                                                               var106 = 1199718318 ^ var106;
                                                                                                               break;
                                                                                                            case -1698217431:
                                                                                                               var106 = 132113694 ^ var106;
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new IOException("Error in hash");
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != -1539806503) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                     != -1539806503
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                  != (1396612034 ^ var106)
                                                                                                            );

                                                                                                            int var148 = 1075490420 ^ var106;
                                                                                                            throw new IOException("double");
                                                                                                         }

                                                                                                         var106 = 941673960 ^ var106;
                                                                                                         continue;
                                                                                                      }
                                                                                                   }

                                                                                                   var106 = 504215878 ^ var106;
                                                                                                   if (C294.isFriend(var11) != (1411956496 ^ var106)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != -1589249918) {
                                                                                                         break label1460;
                                                                                                      }

                                                                                                      var106 = 56928359 ^ var106;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != -1168065606) {
                                                                                                         break label1304;
                                                                                                      }

                                                                                                      var106 = m1012(var106, 1412735217);

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)
                                                                                                            != 54603637) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new RuntimeException();
                                                                                                      } catch (RuntimeException var98) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                            case 465943600:
                                                                                                               var106 = 1604958856 ^ var106;
                                                                                                               break;
                                                                                                            case 1380281938:
                                                                                                               var106 = m1012(var106, 379166916);
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new IOException("Error in hash");
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != -427267982) {
                                                                                                            break label1302;
                                                                                                         }

                                                                                                         while (true) {
                                                                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                                               case 64312730:
                                                                                                                  var106 ^= 1349963197;
                                                                                                                  continue label1280;
                                                                                                               case 1024943828:
                                                                                                                  break;
                                                                                                               case 1273245300:
                                                                                                               default:
                                                                                                                  break label1311;
                                                                                                               case 1817502907:
                                                                                                                  continue label1280;
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   var106 = m1012(var106, 278258677);
                                                                                                   if (C338.isBot(var11) != (1153260773 ^ var106)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != 636151594) {
                                                                                                         break label1301;
                                                                                                      }

                                                                                                      var106 = 534602766 ^ var106;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != -620640422) {
                                                                                                         break label1307;
                                                                                                      }

                                                                                                      var106 = 5173805 ^ var106;

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)
                                                                                                            != 11203569) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new IllegalAccessException();
                                                                                                      } catch (IllegalAccessException var97) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                            case -646556110:
                                                                                                               var106 = 1473173808 ^ var106;
                                                                                                               break;
                                                                                                            case 1235440432:
                                                                                                               var106 = 97810832 ^ var106;
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new IllegalAccessException("Error in hash");
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != 1728094128) {
                                                                                                            break label1305;
                                                                                                         }

                                                                                                         var106 = m1012(var106, 4707141);
                                                                                                         continue;
                                                                                                      }
                                                                                                   }

                                                                                                   label1259:
                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                                         case 86943558:
                                                                                                            var106 ^= 821291381;
                                                                                                            break label1259;
                                                                                                         case 435292453:
                                                                                                            break;
                                                                                                         case 1710920099:
                                                                                                            break label1259;
                                                                                                         case 1805926562:
                                                                                                         default:
                                                                                                            break label1305;
                                                                                                      }
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1569346429
                                                                                                      )
                                                                                                    {
                                                                                                      break label1306;
                                                                                                   }

                                                                                                   label1251:
                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                                         case 22547337:
                                                                                                            var106 ^= 2105472766;
                                                                                                            break label1251;
                                                                                                         case 849602378:
                                                                                                         default:
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                     != -854098024
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                  != (997810186 ^ var106)
                                                                                                            );

                                                                                                            int var141 = 422032447 ^ var106;
                                                                                                            throw new RuntimeException("double");
                                                                                                         case 1469744514:
                                                                                                            break label1251;
                                                                                                         case 1866656885:
                                                                                                      }
                                                                                                   }

                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106) != 30247829
                                                                                                         )
                                                                                                       {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IOException();
                                                                                                   } catch (IOException var92) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                         case -854098024:
                                                                                                            var106 = m1012(var106, 69431575);
                                                                                                            break;
                                                                                                         case 1233263472:
                                                                                                            var106 = m1012(var106, 347200906);
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new IOException("Error in hash");
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != -334694624) {
                                                                                                         while (true) {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                  != 1235440432
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               == (2084189054 ^ var106)) {
                                                                                                               int var142 = 1183279531 ^ var106;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                     == -334694624
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                     == (230870217 ^ var106)) {
                                                                                                                  var142 = 1456956653 ^ var106;
                                                                                                                  throw new IllegalAccessException("double");
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }

                                                                                                      var106 = m1012(var106, 1055192313);
                                                                                                   }
                                                                                                } else {
                                                                                                   label1350: {
                                                                                                      var106 ^= 1180609067;
                                                                                                      if (var10 instanceof EntityAnimal == (9633787 ^ var106)) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != 77070296) {
                                                                                                            break label1301;
                                                                                                         }

                                                                                                         var106 = 1702132942 ^ var106;
                                                                                                         if (var10 instanceof EntityVillager
                                                                                                            == (1709605685 ^ var106)) {
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               != 791943595) {
                                                                                                               do {
                                                                                                                  while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                        != 791943595
                                                                                                                  ) {
                                                                                                                  }
                                                                                                               } while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                     != (727616149 ^ var106)
                                                                                                               );

                                                                                                               int var161 = 106064521 ^ var106;
                                                                                                               throw new RuntimeException("double");
                                                                                                            }

                                                                                                            var106 = 1567073123 ^ var106;
                                                                                                            if (var10 instanceof EntitySquid
                                                                                                               == (947986518 ^ var106)) {
                                                                                                               var106 = 761351868 ^ var106;
                                                                                                               if (var10 instanceof EntityMob
                                                                                                                  == (367029994 ^ var106)) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                     != -1358727344) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var106
                                                                                                                              )
                                                                                                                              != -1358727344
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var106
                                                                                                                           )
                                                                                                                           != (679143362 ^ var106)
                                                                                                                     );

                                                                                                                     int var158 = 2004482154 ^ var106;
                                                                                                                     throw new IOException("double");
                                                                                                                  }

                                                                                                                  var106 = 1711019743 ^ var106;
                                                                                                                  if (var10 instanceof EntitySlime
                                                                                                                     == (1880913973 ^ var106)) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var106
                                                                                                                        )
                                                                                                                        != -2132557397) {
                                                                                                                        break label1436;
                                                                                                                     }

                                                                                                                     var106 = 1655558492 ^ var106;
                                                                                                                     if (var10 instanceof EntityIronGolem
                                                                                                                        == (313633129 ^ var106)) {
                                                                                                                        var106 = m1012(var106, 504785370);
                                                                                                                        continue;
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var106
                                                                                                                        )
                                                                                                                        != -1785902264) {
                                                                                                                        break label1303;
                                                                                                                     }

                                                                                                                     var106 = 1617932179 ^ var106;
                                                                                                                  } else {
                                                                                                                     var106 = m1012(var106, 46300879);
                                                                                                                  }
                                                                                                               } else {
                                                                                                                  var106 = m1012(var106, 1732143120);
                                                                                                               }

                                                                                                               if (var1 == (1927153402 ^ var106)) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                     != -1762641965) {
                                                                                                                     break label1302;
                                                                                                                  }

                                                                                                                  var106 = 1524093148 ^ var106;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                     != 1078898993) {
                                                                                                                     break label1436;
                                                                                                                  }

                                                                                                                  var106 = 93266132 ^ var106;

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var106
                                                                                                                        )
                                                                                                                        != 137712626) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new IllegalAccessException();
                                                                                                                  } catch (IllegalAccessException var93) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var106
                                                                                                                     )) {
                                                                                                                        case -1823613398:
                                                                                                                           var106 = 2074118018 ^ var106;
                                                                                                                           break;
                                                                                                                        case 1815590801:
                                                                                                                           var106 = m1012(var106, 72338101);
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new IOException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var106
                                                                                                                        )
                                                                                                                        != 1313464889) {
                                                                                                                        break label1310;
                                                                                                                     }

                                                                                                                     var106 = m1012(var106, 628030708);
                                                                                                                     continue;
                                                                                                                  }
                                                                                                               }

                                                                                                               var106 = 1371237607 ^ var106;
                                                                                                               break label1350;
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               != -1006042447) {
                                                                                                               break label1300;
                                                                                                            }

                                                                                                            var106 = 104085768 ^ var106;
                                                                                                         } else {
                                                                                                            var106 = 1532205675 ^ var106;
                                                                                                         }
                                                                                                      } else {
                                                                                                         label1243:
                                                                                                         while (true) {
                                                                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)) {
                                                                                                               case 9031529:
                                                                                                                  var106 ^= 1042802341;
                                                                                                               case 676329291:
                                                                                                                  break label1243;
                                                                                                               case 1001434046:
                                                                                                               default:
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var106
                                                                                                                           )
                                                                                                                           != -1698217431
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                        != (2112593637 ^ var106)
                                                                                                                  );

                                                                                                                  int var164 = 127262093 ^ var106;
                                                                                                                  throw new RuntimeException("double");
                                                                                                               case 1967807443:
                                                                                                            }
                                                                                                         }
                                                                                                      }

                                                                                                      if (var0 == (1052055902 ^ var106)) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != -173487375) {
                                                                                                            break label1293;
                                                                                                         }

                                                                                                         var106 = 959248667 ^ var106;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != 1020199464) {
                                                                                                            break label1300;
                                                                                                         }

                                                                                                         var106 = m1012(var106, 1646190488);

                                                                                                         try {
                                                                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)
                                                                                                               != 79064635) {
                                                                                                               throw null;
                                                                                                            }

                                                                                                            throw new IOException();
                                                                                                         } catch (IOException var101) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                               case 741998315:
                                                                                                                  var106 = 68622602 ^ var106;
                                                                                                                  break;
                                                                                                               case 764834491:
                                                                                                                  var106 = m1012(var106, 69396608);
                                                                                                                  break;
                                                                                                               default:
                                                                                                                  throw new RuntimeException("Error in hash");
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               != 209794747) {
                                                                                                               break label1373;
                                                                                                            }

                                                                                                            var106 ^= 1832380004;
                                                                                                            continue;
                                                                                                         }
                                                                                                      }

                                                                                                      var106 = m1012(var106, 500200259);
                                                                                                   }
                                                                                                }

                                                                                                if (var3 == (593848861 ^ var106)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 455823593) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               != 455823593
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != (822824200 ^ var106)
                                                                                                      );

                                                                                                      int var168 = 517158024 ^ var106;
                                                                                                      throw new IllegalAccessException("double");
                                                                                                   }

                                                                                                   var106 = 1941647165 ^ var106;
                                                                                                   EntityPlayerSP var58 = f1157.thePlayer;
                                                                                                   if (var58.canEntityBeSeen(var10) == (1356743968 ^ var106)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != -2030950142) {
                                                                                                         do {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                                  != -2030950142
                                                                                                            ) {
                                                                                                            }
                                                                                                         } while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                               != (1046968515 ^ var106)
                                                                                                         );

                                                                                                         int var167 = 758085538 ^ var106;
                                                                                                         throw new IOException("double");
                                                                                                      }

                                                                                                      var106 = 588871673 ^ var106;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != -1640393013) {
                                                                                                         break label1296;
                                                                                                      }

                                                                                                      var106 = m1012(var106, 166926881);

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)
                                                                                                            != 214267220) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new RuntimeException();
                                                                                                      } catch (RuntimeException var94) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                            case -1201575430:
                                                                                                               var106 = 975416039 ^ var106;
                                                                                                               break;
                                                                                                            case -777959485:
                                                                                                               var106 = m1012(var106, 387690272);
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new IOException("Error in hash");
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                            != 1769750211) {
                                                                                                            break label1311;
                                                                                                         }

                                                                                                         var106 = m1012(var106, 1636321131);
                                                                                                         continue;
                                                                                                      }
                                                                                                   }

                                                                                                   var106 = m1012(var106, 1104558228);
                                                                                                } else {
                                                                                                   var106 = 846010281 ^ var106;
                                                                                                }

                                                                                                double var61 = C274.distanceToEntity(var10);
                                                                                                double var88 = var4;
                                                                                                double var230;
                                                                                                if ((
                                                                                                      (var230 = var61 - var88) == 0.0
                                                                                                         ? 0
                                                                                                         : (var230 < 0.0 ? -1 : 1)
                                                                                                   )
                                                                                                   > (285769140 ^ var106)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -2008814176
                                                                                                      )
                                                                                                    {
                                                                                                      break label1461;
                                                                                                   }

                                                                                                   var106 = 1497623151 ^ var106;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1113374426) {
                                                                                                      break label1436;
                                                                                                   }

                                                                                                   var106 = m1012(var106, 810566438);

                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)
                                                                                                         != 146117809) {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IOException();
                                                                                                   } catch (IOException var95) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                         case -1619283469:
                                                                                                            var106 = m1012(var106, 850141601);
                                                                                                            break;
                                                                                                         case -1059149845:
                                                                                                            var106 = 962102114 ^ var106;
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new IllegalAccessException("Error in hash");
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != 169524474) {
                                                                                                         break label1295;
                                                                                                      }

                                                                                                      var106 ^= 1306826540;
                                                                                                   }
                                                                                                } else {
                                                                                                   var106 = m1012(var106, 1122948911);
                                                                                                   var7.add(var10);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1623894822
                                                                                                      )
                                                                                                    {
                                                                                                      break label1296;
                                                                                                   }

                                                                                                   var106 = 383811378 ^ var106;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 674671946) {
                                                                                                      break label1294;
                                                                                                   }

                                                                                                   var106 = 36233379 ^ var106;

                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var106)
                                                                                                         != 166314477) {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IllegalAccessException();
                                                                                                   } catch (IllegalAccessException var96) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var106)) {
                                                                                                         case -446719830:
                                                                                                            var106 = 1167344082 ^ var106;
                                                                                                            break;
                                                                                                         case 963749970:
                                                                                                            var106 = 1578207181 ^ var106;
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new IllegalAccessException("Error in hash");
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106)
                                                                                                         != -906127816) {
                                                                                                         break label1307;
                                                                                                      }

                                                                                                      var106 = 362312308 ^ var106;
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
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1803384143) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1397685455 ^ var106)) {
                                                                           int var211 = 340138559 ^ var106;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1505482733
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1497993776 ^ var106)) {
                                                                              var211 = 1569754183 ^ var106;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 465943600
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1955735415 ^ var106)) {
                                                                                 var211 = 2044175290 ^ var106;
                                                                                 throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -142914992) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (789145200 ^ var106)) {
                                                                        int var227 = 1242923447 ^ var106;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 209794747
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1785924936 ^ var106)) {
                                                                           var227 = 1094640431 ^ var106;
                                                                           throw new IOException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1457832482) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != (1606878891 ^ var106));

                                                               int var226 = 198472265 ^ var106;
                                                               throw new IOException("double");
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1698563480) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (310353572 ^ var106)) {
                                                                  int var214 = 1784457738 ^ var106;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 285564282
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1515373475 ^ var106)) {
                                                                     var214 = 1402167491 ^ var106;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 741998315
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (2087877350 ^ var106)) {
                                                                        var214 = 393090246 ^ var106;
                                                                        throw new IOException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1233263472) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (703463468 ^ var106)) {
                                                               int var202 = 110186638 ^ var106;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1203947704
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (867134178 ^ var106)) {
                                                                  var202 = 2124505070 ^ var106;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -173487375
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1265945921 ^ var106)) {
                                                                     var202 = 2100659524 ^ var106;
                                                                     throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 674671946) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (66522546 ^ var106)) {
                                                            int var192 = 1334676335 ^ var106;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 978013544
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (2058210059 ^ var106)) {
                                                               var192 = 1363680507 ^ var106;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 569460595
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1254891296 ^ var106)) {
                                                                  var192 = 1315947998 ^ var106;
                                                                  throw new IllegalAccessException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 169524474) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (2136072432 ^ var106)) {
                                                         int var173 = 1383332330 ^ var106;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1655736744
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1321416922 ^ var106)) {
                                                            var173 = 719172267 ^ var106;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1623894822) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1332162443 ^ var106)) {
                                                      int var169 = 630678413 ^ var106;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1640393013
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1967653713 ^ var106)) {
                                                         var169 = 1562400488 ^ var106;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -2008814176) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != (1698800872 ^ var106));

                                             int var178 = 944190205 ^ var106;
                                             throw new IOException("double");
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -2132557397) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (609163691 ^ var106)) {
                                                int var221 = 728576072 ^ var106;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1321953499
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1884077208 ^ var106)) {
                                                   var221 = 2005873586 ^ var106;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1742104661
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1873984639 ^ var106)) {
                                                      var221 = 1945780389 ^ var106;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1078898993
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1924058817 ^ var106)) {
                                                         var221 = 699186948 ^ var106;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1113374426
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1401803281 ^ var106)) {
                                                            var221 = 1543924926 ^ var106;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1006042447) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1361921132 ^ var106)) {
                                             int var171 = 1947533668 ^ var106;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1020199464
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1087874893 ^ var106)) {
                                                var171 = 561560243 ^ var106;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 636151594) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (98053817 ^ var106)) {
                                          int var162 = 1380357154 ^ var106;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 77070296
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1175816405 ^ var106)) {
                                             var162 = 462085670 ^ var106;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1762641965) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1153673848 ^ var106)) {
                                       int var159 = 1096183348 ^ var106;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -427267982
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1971278834 ^ var106)) {
                                          var159 = 1705492258 ^ var106;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -414093574) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (2007628747 ^ var106)) {
                                    int var156 = 1329934475 ^ var106;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1785902264
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (905597632 ^ var106)) {
                                       var156 = 97329688 ^ var106;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -776766046) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1459676612 ^ var106)) {
                                 int var150 = 44218074 ^ var106;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1361588914
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (413831579 ^ var106)) {
                                    var150 = 1515758851 ^ var106;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1168065606
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1686202927 ^ var106)) {
                                       var150 = 2147427929 ^ var106;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1969500925
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1839366333 ^ var106)) {
                                          var150 = 582661640 ^ var106;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1798633867) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1359463592 ^ var106)) {
                              int var144 = 1211353327 ^ var106;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1728094128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (769873203 ^ var106)) {
                                 var144 = 1595928932 ^ var106;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 963749970
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (286903927 ^ var106)) {
                                    var144 = 1620718188 ^ var106;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1201575430
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (376956289 ^ var106)) {
                                       var144 = 261406125 ^ var106;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1163084718) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (452375190 ^ var106)) {
                           int var195 = 1387384012 ^ var106;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1569346429 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (64699944 ^ var106)) {
                              var195 = 1190017199 ^ var106;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1267278456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (901659299 ^ var106)
                                 )
                               {
                                 var195 = 583383406 ^ var106;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -620640422) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (110285916 ^ var106)) {
                        int var184 = 903921617 ^ var106;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1437916574 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (2014192008 ^ var106)) {
                           var184 = 1161278059 ^ var106;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 2058967931 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1342094263 ^ var106)) {
                              var184 = 1023866903 ^ var106;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -802353960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (613691149 ^ var106)) {
                                 var184 = 474845638 ^ var106;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -906127816
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (334168857 ^ var106)) {
                                    var184 = 1529474967 ^ var106;
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1815590801) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (325340067 ^ var106)) {
                     int var207 = 1922653507 ^ var106;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -739434901 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (151596811 ^ var106)) {
                        var207 = 2060131191 ^ var106;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1589249918 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1944636486 ^ var106)) {
                           var207 = 1942213128 ^ var106;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -262428814 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1646844297 ^ var106)) {
                              var207 = 745114731 ^ var106;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1313464889) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (1946450180 ^ var106)) {
                  int var179 = 1045214070 ^ var106;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -1896214774 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (487508247 ^ var106)) {
                     var179 = 1064013997 ^ var106;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != -1757750198) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (5578430 ^ var106)) {
               int var165 = 1964890522 ^ var106;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == 1769750211 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (917055197 ^ var106)) {
                  var165 = 993359358 ^ var106;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) != 1169451889) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (612980057 ^ var106)) {
            int var181 = 1949272265 ^ var106;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == -629076887 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var106) == (95865711 ^ var106)) {
               var181 = 2138675453 ^ var106;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public static boolean isEntityWithinRange(EntityLivingBase var0, float var1) {
      int var11 = 886330265;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1499292471) {
         var11 = 106946033;
         double var4 = C274.distanceToEntity(var0);
         double var8 = var1;
         byte var7;
         if (var4 <= var8) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 855568264) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 855568264) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 429998590);

               throw new IOException("double");
            }

            var11 = 700497201;
            var7 = 1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1309010313) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 55008619) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 518866177
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 2069827385
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 299591286
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1309010313
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 361704815
               );

               throw new IOException();
            }

            var11 = 795599335;

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11) != 199305924) {
                  throw null;
               }

               throw new RuntimeException();
            } catch (RuntimeException var12) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var11)) {
                  case 55008619:
                     var11 = 1702156085;
                     break;
                  case 2069827385:
                     var11 = 712498559;
                     break;
                  default:
                     throw new IOException("Error in hash");
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1405021177) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1405021177) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (1516475203 ^ var11));

                  int var10000 = 339858091 ^ var11;
                  throw new RuntimeException("double");
               }

               m1012(var11, 1707261127);
            }
         } else {
            var11 = m1012(var11, 1410954981);
            var7 = (byte)(1380363028 ^ var11);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1841997662) {
               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1841997662) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (635998101 ^ var11)) {
                     int var19 = 944074443 ^ var11;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 2108362178 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (909350539 ^ var11)) {
                        var19 = 863899779 ^ var11;
                        throw new IOException("double");
                     }
                  }
               }
            }

            int var18 = 502516396 ^ var11;
         }

         return (boolean)var7;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1499292471) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1848479050);

         throw new RuntimeException("double");
      }
   }

   static {
      f1160[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1160[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var6 = 300757452;
      int var3 = new Random(2898051531281897512L).nextInt();
      f1158 = -1326719670 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1888907680) {
         f1157 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -436383912) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1563943384
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1888907680
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1274569955
         );

         throw new IOException();
      }
   }

   public static String pehpppshvs(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1011() {
      return new byte[]{9, 72, 79, 80, 34, 65, 32, 86, 100, 58, 27, 29, 75, 120, 45, 41, 20, 121, 73};
   }

   private static int m1012(int var0, int var1) {
      return var0 ^ var1;
   }
}
