package a.core.enum;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C327 {
   public static final int AUTO_TOOL = 20;
   public static final int MOVEMENT = 60;
   public static final int COMBAT = 70;
   public static final int PLACEMENT = 80;
   public static final int ACTION = 100;
   private static final Minecraft f2839;
   private static final List<C327.Lease> f2840;
   private static int f2841;
   private static int f2842;
   private static int f2843;
   private static int f2844;
   private transient int f2845;
   private static String[] f2846 = new String[15];

   private C327() {
      int var4 = 488303500;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 140784965:
            case 276569642:
               this.f2845 = 256576752 ^ f2844;
               return;
            case 357825203:
               break;
            case 1474906779:
            default:
               throw new IOException();
         }
      }
   }

   public static C327.Lease selectVisible(Object var0, int var1, int var2) {
      int var10 = 851910891;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1774647463) {
         C327.Mode var5 = C327.Mode.VISIBLE;
         return m2954(var0, var1, var5, var2);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 909693944) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1168281953
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1774647463
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1976739959
         );

         throw new IllegalAccessException();
      }
   }

   public static C327.Lease selectSilent(Object var0, int var1, int var2) {
      int var10 = 477373896;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -475976128) {
         C327.Mode var5 = C327.Mode.SILENT;
         return m2954(var0, var1, var5, var2);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -983960143) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2085912742
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -475976128
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 474398390
         );

         throw new RuntimeException();
      }
   }

   private static C327.Lease m2954(Object var0, int var1, C327.Mode var2, int var3) {
      int var67;
      label342: {
         label379: {
            label340: {
               label339: {
                  label338: {
                     var67 = 1426403832;
                     label337:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1473671230) {
                        var67 = 190625476;
                        if (var0 == null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1525003808) {
                              var67 = 1075791254;
                              String var5 = ecdobwuumh(m2961(), m2960(), var67);
                              IllegalArgumentException var12 = new IllegalArgumentException(var5);
                              throw var12;
                           }
                           break label338;
                        }

                        var67 = m2963(var67, 365922627);
                        m2959(var1);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -191235016) {
                           break label338;
                        }

                        var67 = 2022160270 ^ var67;
                        if (f2840.isEmpty() != (1712621577 ^ var67)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 816070731) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 816070731) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (569875728 ^ var67));

                              int var81 = 1169307085 ^ var67;
                              throw new RuntimeException("double");
                           }

                           var67 = 1871457580 ^ var67;
                           if (f2839.thePlayer != null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1287989544) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1287989544) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (632091808 ^ var67));

                                 int var80 = 1632764849 ^ var67;
                                 throw new RuntimeException("double");
                              }

                              var67 = 644325948 ^ var67;
                              f2842 = f2839.thePlayer.inventory.currentItem;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 2146973897) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 2146973897) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (1275489658 ^ var67));

                                 int var79 = 1997424043 ^ var67;
                                 throw new RuntimeException("double");
                              }

                              var67 = 1747494283 ^ var67;
                              int var41;
                              if (f2841 >= (1205314194 ^ var67)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1052578962) {
                                    break label342;
                                 }

                                 var67 = 173452174 ^ var67;
                                 var41 = f2841;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1812482274) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1812482274) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (21763544 ^ var67));

                                    int var10000 = 928558430 ^ var67;
                                    throw new IOException("double");
                                 }

                                 var67 = 510295111 ^ var67;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var67) != 43540619) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var61) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var67)) {
                                       case -1621382438:
                                          var67 = 1154721506 ^ var67;
                                          break;
                                       case -913702246:
                                          var67 = 1309250538 ^ var67;
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -1178165816) {
                                    break label339;
                                 }

                                 var67 = 1940200126 ^ var67;
                              } else {
                                 var67 = m2963(var67, 404285507);
                                 var41 = f2842;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -25536886) {
                                    break label337;
                                 }

                                 var67 = 995263446 ^ var67;
                              }

                              f2843 = var41;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 619595835) {
                                 break label342;
                              }

                              var67 = 804104926 ^ var67;
                           } else {
                              var67 = m2963(var67, 1122551548);
                           }
                        } else {
                           var67 = 761588688 ^ var67;
                        }

                        int var10 = (byte)(1265656793 ^ var67);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1535319754) {
                           break label339;
                        }

                        var67 = 194602194 ^ var67;

                        while (true) {
                           int var43 = f2840.size();
                           if (var10 >= var43) {
                              var67 = m2963(var67, 180031822);
                              C327.Lease var37 = new C327.Lease(var0, var1, var2, var3);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1385214506) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1385214506) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (1206645187 ^ var67));

                                 int var98 = 1553894561 ^ var67;
                                 throw new IOException("double");
                              }

                              var67 = 1819658186 ^ var67;
                              List var38 = f2840;
                              var38.add(var37);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 826182777) {
                                 var67 ^= 1870233246;
                                 m2956();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1257601162) {
                                    int var97 = 1474072202 ^ var67;
                                    return var37;
                                 }
                                 break label379;
                              }
                              break label340;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 122173530) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 122173530) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (107171391 ^ var67));

                              int var89 = 478327392 ^ var67;
                              throw new IllegalAccessException("double");
                           }

                           var67 = 1048502063 ^ var67;
                           List var25 = f2840;
                           Object var28 = C327.Lease.access$000((C327.Lease)var25.get(var10));
                           if (var28 == var0) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -188825309) {
                                 break label379;
                              }

                              var67 = 480063066 ^ var67;
                              List var29 = f2840;
                              C327.Lease var31 = (C327.Lease)var29.get(var10);
                              byte var47 = (byte)(1644885630 ^ var67);
                              C327.Lease.access$102(var31, (boolean)var47);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 274183155) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 274183155) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (1159645602 ^ var67));

                                 int var88 = 101249293 ^ var67;
                                 throw new IOException("double");
                              }

                              var67 = 716460613 ^ var67;
                              C327.Lease var33 = new C327.Lease(var0, var1, var2, var3);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1173692890) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1173692890) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1816740664 ^ var67)) {
                                       int var86 = 2055117716 ^ var67;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -501496887
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (613997601 ^ var67)) {
                                          var86 = 1585048729 ^ var67;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              var67 = 1776067607 ^ var67;
                              List var34 = f2840;
                              var34.set(var10, var33);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 185598305) {
                                 break label379;
                              }

                              var67 ^= 630546040;
                              m2956();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 666563232) {
                                 int var85 = 305107753 ^ var67;
                                 return var33;
                              }
                              break label338;
                           }

                           label310:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var67)) {
                                 case 88493138:
                                    var67 ^= 1910154048;
                                    break label310;
                                 case 160921776:
                                 default:
                                    break label340;
                                 case 1443226161:
                                    break label310;
                                 case 2067994574:
                              }
                           }

                           var10 += 256736101 ^ var67;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 2053888800) {
                              break label338;
                           }

                           var67 = 1265903509 ^ var67;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var67) != 70213675) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var62) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var67)) {
                                 case -501496887:
                                    var67 = 382873484 ^ var67;
                                    break;
                                 case 566945674:
                                    var67 = m2963(var67, 1856506628);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1418379177) {
                                 break;
                              }

                              var67 = 1786269950 ^ var67;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -1473671230) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (966567479 ^ var67)) {
                           int var82 = 1468498251 ^ var67;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -25536886 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1219117124 ^ var67)) {
                              var82 = 846709314 ^ var67;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1418379177 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (8361086 ^ var67)) {
                                 var82 = 192703231 ^ var67;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 2053888800) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1472918975 ^ var67)) {
                        int var102 = 1933239684 ^ var67;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1525003808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (72876376 ^ var67)) {
                           var102 = 1186501699 ^ var67;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 666563232 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (228406072 ^ var67)) {
                              var102 = 876343067 ^ var67;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -191235016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1856469318 ^ var67)) {
                                 var102 = 1433292243 ^ var67;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -1178165816) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1668474711 ^ var67)) {
                     int var99 = 1144500189 ^ var67;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 16395442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (909344577 ^ var67)) {
                        var99 = 2000350155 ^ var67;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1535319754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (208322418 ^ var67)) {
                           var99 = 363927638 ^ var67;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 826182777) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (1437793950 ^ var67));

            int var90 = 98928746 ^ var67;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -188825309) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (891424887 ^ var67)) {
               int var91 = 2100456941 ^ var67;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 185598305 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (853192626 ^ var67)) {
                  var91 = 1483360608 ^ var67;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -913702246 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1651766468 ^ var67)) {
                     var91 = 1344822492 ^ var67;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1257601162 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (544934561 ^ var67)) {
                        var91 = 404393554 ^ var67;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 566945674 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1615296945 ^ var67)) {
                           var91 = 1888052027 ^ var67;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -200209192 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1534893854 ^ var67)) {
                              var91 = 1627780770 ^ var67;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1052578962) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (2073992705 ^ var67)) {
            int var77 = 1196505162 ^ var67;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 619595835 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (717989937 ^ var67)) {
               var77 = 100699848 ^ var67;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public static void release(Object var0) {
      int var24;
      var24 = 1798178245;
      label130:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1500524075) {
         var24 = 2035292041;
         int var4 = f2840.size();
         byte var2 = 1;
         int var3 = var4 - var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -897532853) {
            var24 = 1829628817;

            while (true) {
               if (var3 < (1829628817 ^ var24)) {
                  var24 ^= 2033046961;
                  m2956();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1593708288) {
                     int var39 = 902496888 ^ var24;
                     return;
                  }
                  break;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1752128651) {
                  break;
               }

               label105: {
                  var24 = 671829772 ^ var24;
                  List var7 = f2840;
                  Object var10 = C327.Lease.access$000((C327.Lease)var7.get(var3));
                  if (var10 == var0) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 674571498) {
                        break label105;
                     }

                     var24 ^= 1968978016;
                     List var11 = f2840;
                     C327.Lease var13 = (C327.Lease)var11.get(var3);
                     byte var20 = (byte)(811244797 ^ var24);
                     C327.Lease.access$102(var13, (boolean)var20);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -2099976215) {
                        break label105;
                     }

                     var24 ^= 126628719;
                     List var15 = f2840;
                     var15.remove(var3);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1095402351) {
                        break label105;
                     }

                     var24 ^= 1520718770;
                  } else {
                     var24 = m2963(var24, 678713533);
                  }

                  var3 += -1836252193 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1805115651) {
                     var24 = 229593846 ^ var24;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24) != 195945059) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var25) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var24)) {
                           case -378637776:
                              var24 = 948039450 ^ var24;
                              break;
                           case 116225715:
                              var24 = 1165070218 ^ var24;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 761334497) {
                           break label130;
                        }

                        var24 = 1218562765 ^ var24;
                        continue;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 674571498) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (647024865 ^ var24)) {
                     int var10000 = 1865292807 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1805115651 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1511995547 ^ var24)) {
                        var10000 = 1858149767 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1095402351 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (172631570 ^ var24)) {
                           var10000 = 521366075 ^ var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -2099976215 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1247823941 ^ var24)) {
                              var10000 = 1114578449 ^ var24;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -378637776) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1439989657 ^ var24)) {
               int var34 = 2059522077 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1752128651 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (21442015 ^ var24)) {
                  var34 = 829656753 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -897532853 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1648331923 ^ var24)) {
                     var34 = 755253778 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 116225715 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1571033923 ^ var24)) {
                        var34 = 501444908 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1593708288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1596331231 ^ var24)) {
                           var34 = 448092553 ^ var24;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1500524075) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (427734896 ^ var24)) {
            int var32 = 1286592183 ^ var24;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 761334497 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (586823465 ^ var24)) {
               var32 = 963132139 ^ var24;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private static void m2955(C327.Lease var0) {
      int var11 = 533346494;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -28195344) {
         var11 = 1550667761;
         if (!C327.Lease.access$100(var0)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -479559798) {
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -479559798) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1408942533);

            throw new IOException("double");
         }

         label74:
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
               case 51615375:
                  var11 = 1539764744;
               case 478657210:
                  byte var2 = (byte)(1539764744 ^ var11);
                  C327.Lease.access$102(var0, (boolean)var2);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -566783934) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -566783934) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (1675356404 ^ var11));

                     int var18 = 821825128 ^ var11;
                     throw new IllegalAccessException("double");
                  }

                  var11 = 55286755 ^ var11;
                  List var6 = f2840;
                  var6.remove(var0);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -999600294) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -793231143) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1754357130 ^ var11)) {
                           int var16 = 2007525397 ^ var11;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -999600294 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1086277187 ^ var11)) {
                              var16 = 1002259030 ^ var11;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  var11 = 719906558 ^ var11;
                  m2956();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1825802069) {
                     int var15 = 1182518042 ^ var11;
                     return;
                  }
                  break label74;
               case 145860575:
                  break;
               case 1194905317:
               default:
                  break label74;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -28195344) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1111119545 ^ var11)) {
            int var10000 = 13485432 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1594744711 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1002080030 ^ var11)) {
               var10000 = 152658091 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1825802069 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1564376291 ^ var11)) {
                  var10000 = 722936973 ^ var11;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public static void onPacket(Packet<?> var0) {
      int var8 = 67554499;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 540435992) {
         var8 = 32439158;
         if (!(var0 instanceof C09PacketHeldItemChange)) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 259513264) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 259513264) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 651435677);

            throw new IOException("double");
         }

         var8 = 1277087818;
         f2841 = ((C09PacketHeldItemChange)var0).getSlotId();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1626767954) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1871241849) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (2076834581 ^ var8)) {
            int var10000 = 1531872378 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1626767954 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1923358908 ^ var8)) {
               var10000 = 1483549567 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 540435992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (828442275 ^ var8)) {
                  var10000 = 1931188543 ^ var8;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static int getServerSlot() {
      int var10 = 1750108695;
      if (f2841 >= 0) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1115967675) {
            return f2841;
         }
      } else {
         label141: {
            label135: {
               var10 = 823365665;
               if (f2839.thePlayer == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -2003009271) {
                     break label141;
                  }

                  var10 = 1560194480;
                  byte var19 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -403346046) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -403346046) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 225095695);

                     throw new IOException("double");
                  }

                  label104:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                        case 70069371:
                           var10 = 1201034596;
                           break label104;
                        case 1436585770:
                           break;
                        case 2088507591:
                           break label104;
                        case 2137087786:
                        default:
                           break label141;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 179503847) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var11) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                        case 1018342178:
                           var10 = m2963(var10, 115048318);
                           break;
                        case 1448745825:
                           var10 = m2963(var10, 1803970934);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 174674130) {
                     m2963(var10, 963084964);
                     return var19;
                  }
               } else {
                  label116:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                        case 253089324:
                           var10 = 1870287096;
                        case 605611879:
                           break label135;
                        case 861213182:
                        default:
                           break label116;
                        case 1423694774:
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 174674130) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (1044358991 ^ var10));

               int var13 = 698669188 ^ var10;
               throw new IllegalAccessException("double");
            }

            int var7 = f2839.thePlayer.inventory.currentItem;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2077394883) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2077394883) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (213155082 ^ var10));

               int var12 = 2105267897 ^ var10;
               throw new RuntimeException("double");
            }

            int var10000 = 391182406 ^ var10;
            return var7;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -2003009271) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (270317252 ^ var10)) {
            int var14 = 350997156 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1448745825 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1852076204 ^ var10)) {
               var14 = 727575639 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1115967675 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1057445792 ^ var10)) {
                  var14 = 1409376772 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1658217617 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1024405515 ^ var10)) {
                     var14 = 1027003772 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1051376141 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1966140410 ^ var10)) {
                        var14 = 397930050 ^ var10;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   public static void withSilentSlot(Object var0, int var1, int var2, Runnable var3) {
      C327.Lease var7;
      Throwable var8;
      int var22;
      label163: {
         label158: {
            var22 = 1101647502;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 223245426) {
               var22 = 42196742;
               var7 = selectSilent(var0, var1, var2);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 337573936) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 337573936) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1292680012);

                  throw new IllegalAccessException("double");
               }

               var22 = 979521277;

               try {
                  var3.run();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -753764375) {
                     break label158;
                  }
               } catch (Throwable var20) {
                  Throwable var10000 = var20;
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                     case -753764375:
                        var22 ^= 1149593834;

                        while (true) {
                           try {
                              var8 = var10000;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -147246917) {
                                 break label163;
                              }
                              break label158;
                           } catch (Throwable var19) {
                              var10000 = var19;
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                                 case -147246917:
                                    var22 ^= 0;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }
                           }
                        }
                     default:
                        throw new RuntimeException("Error in hash");
                  }
               }

               var22 = 1690786352;
               var7.release();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 641388931) {
                  break label158;
               }

               var22 = 852692115;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 41474703) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var18) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                     case -1768397671:
                        var22 = m2963(var22, 515475114);
                        break;
                     case 1303264208:
                        var22 = 386679248;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1666470345) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1666470345) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1217332416 ^ var22));

                     int var27 = 881879456 ^ var22;
                     throw new IllegalAccessException("double");
                  }
               }

               label138:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                     case 101599140:
                        int var26 = 134492851 ^ var22;
                        return;
                     case 487347293:
                     default:
                        break label138;
                     case 970751561:
                        return;
                     case 1418098601:
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 223245426) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (2114248861 ^ var22));

            int var25 = 1172445806 ^ var22;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -147246917) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (335189382 ^ var22)) {
               int var28 = 489936222 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 641388931 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1549245204 ^ var22)) {
                  var28 = 2095512489 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -753764375 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1663378402 ^ var22)) {
                     var28 = 1191380370 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 808469689 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1353649974 ^ var22)) {
                        var28 = 628792746 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 594920529 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (991278383 ^ var22)) {
                           var28 = 67078638 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1303264208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (917227015 ^ var22)) {
                              var28 = 1564719821 ^ var22;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      var22 = 1491152512 ^ var22;
      var7.release();
      throw var8;
   }

   public static void reset() {
      int var20;
      label140: {
         var20 = 1711831503;
         Iterator var2 = f2840.iterator();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 809750139) {
            var20 = 1777850100;

            while (true) {
               if (var2.hasNext() == (1777850100 ^ var20)) {
                  var20 = 253251206 ^ var20;
                  f2840.clear();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 930923411) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 930923411) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (65730022 ^ var20));

                     int var35 = 933587070 ^ var20;
                     throw new IllegalAccessException("double");
                  }

                  var20 = 1504420550 ^ var20;
                  f2841 = (byte)(-1061436085 ^ var20);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -98445919) {
                     var20 = 370553397 ^ var20;
                     f2842 = (byte)(-693241986 ^ var20);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1250968585) {
                        var20 = 1875999001 ^ var20;
                        f2843 = (byte)(-1183019417 ^ var20);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 874220738) {
                           int var34 = 1992893391 ^ var20;
                           return;
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1585169768) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (488597523 ^ var20)) {
                              int var32 = 1516739583 ^ var20;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 874220738 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1377461819 ^ var20)) {
                                 var32 = 1412334825 ^ var20;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                     break label140;
                  }
                  break;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1337898915) {
                  break;
               }

               var20 ^= 1893905550;
               C327.Lease var3 = (C327.Lease)var2.next();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -928312368) {
                  break;
               }

               var20 ^= 1986695995;
               byte var1 = (byte)(1870655809 ^ var20);
               C327.Lease.access$102(var3, (boolean)var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 2080344587) {
                  break;
               }

               var20 = 769751757 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 351558754) {
                  break label140;
               }

               var20 = 1860256976 ^ var20;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 104304061) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var19) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                     case -1585169768:
                        var20 = 563059054 ^ var20;
                        break;
                     case 1677621985:
                        var20 = m2963(var20, 432066913);
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1376194071) {
                     break;
                  }

                  var20 ^= 1548273865;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -98445919) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1306134989 ^ var20)) {
               int var10000 = 1548664635 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1337898915 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (889806713 ^ var20)) {
                  var10000 = 308780501 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 809750139 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (2003800341 ^ var20)) {
                     var10000 = 1471760122 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 2080344587 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (227741395 ^ var20)) {
                        var10000 = 1659436360 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2108517703 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (2042308014 ^ var20)) {
                           var10000 = 193003386 ^ var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1376194071 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (186421660 ^ var20)) {
                              var10000 = 511821080 ^ var20;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -928312368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (859759528 ^ var20)) {
                                 var10000 = 1698337249 ^ var20;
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

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 351558754) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (537978019 ^ var20)) {
            int var30 = 807176901 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1250968585 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1026253292 ^ var20)) {
               var30 = 1554815918 ^ var20;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private static void m2956() {
      int var44;
      label461: {
         var44 = 471019167;
         if (f2839.thePlayer == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -526813960) {
               return;
            }
         } else {
            label469: {
               label418: {
                  label408: {
                     label407: {
                        label406: {
                           label405: {
                              label462: {
                                 label403:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                       case 107296327:
                                          var44 = 778591750;
                                       case 467298347:
                                          C327.Lease var2 = null;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1933766705) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1933766705) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (2069086530 ^ var44));

                                             int var80 = 450847351 ^ var44;
                                             throw new IllegalAccessException("double");
                                          }

                                          var44 = 786906068 ^ var44;
                                          Iterator var3 = f2840.iterator();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 75181712) {
                                             break label462;
                                          }

                                          var44 ^= 747721807;

                                          while (var3.hasNext() != (740176285 ^ var44)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1626442985) {
                                                break label462;
                                             }

                                             var44 = 865882214 ^ var44;
                                             C327.Lease var4 = (C327.Lease)var3.next();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -65859624) {
                                                break label406;
                                             }

                                             label422: {
                                                var44 ^= 32666102;
                                                if (var2 != null) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -209682328) {
                                                      break label407;
                                                   }

                                                   var44 = 423885211 ^ var44;
                                                   int var16 = C327.Lease.access$300(var4);
                                                   int var33 = C327.Lease.access$300(var2);
                                                   if (var16 <= var33) {
                                                      var44 = 596878938 ^ var44;
                                                      break label422;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 966741168) {
                                                      break label462;
                                                   }

                                                   var44 = 690717158 ^ var44;
                                                } else {
                                                   label314:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                                         case 1736159:
                                                            break label314;
                                                         case 184090985:
                                                            var44 ^= 812152957;
                                                            break label314;
                                                         case 276684132:
                                                         default:
                                                            break label461;
                                                         case 1034193864:
                                                      }
                                                   }
                                                }

                                                var2 = var4;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1891844993) {
                                                   break label418;
                                                }

                                                var44 ^= 179840956;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 620920417) {
                                                break label407;
                                             }

                                             var44 = 2029489240 ^ var44;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44) != 48912057) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var42) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                                                   case -490857310:
                                                      var44 = 539996135 ^ var44;
                                                      break;
                                                   case 1595222241:
                                                      var44 = 1469761903 ^ var44;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -473734245) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -473734245) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (703316871 ^ var44));

                                                   int var10000 = 287890241 ^ var44;
                                                   throw new IOException("double");
                                                }

                                                var44 = m2963(var44, 1348885998);
                                             }
                                          }

                                          var44 = m2963(var44, 456538930);
                                          if (var2 != null) {
                                             var44 = m2963(var44, 815452909);
                                             C327.Mode var20 = C327.Lease.access$400(var2);
                                             C327.Mode var34 = C327.Mode.VISIBLE;
                                             if (var20 != var34) {
                                                label353:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                                      case 3399851:
                                                         break;
                                                      case 121089295:
                                                         var44 ^= 252575424;
                                                      case 268239555:
                                                         break label353;
                                                      case 1777532121:
                                                      default:
                                                         break label405;
                                                   }
                                                }

                                                int var23 = getServerSlot();
                                                int var36 = C327.Lease.access$500(var2);
                                                if (var23 != var36) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1173959696) {
                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -490857310) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (429190697 ^ var44)) {
                                                            int var73 = 1227484721 ^ var44;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1173959696
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1720998690 ^ var44)) {
                                                               var73 = 784989603 ^ var44;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1595222241
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (702916126 ^ var44)) {
                                                                  var73 = 517176352 ^ var44;
                                                                  throw new RuntimeException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   var44 = 1336387643 ^ var44;
                                                   m2958(C327.Lease.access$500(var2));
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 952399306) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 952399306) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1033661804 ^ var44));

                                                      int var72 = 787157025 ^ var44;
                                                      throw new RuntimeException("double");
                                                   }

                                                   int var71 = 227863814 ^ var44;
                                                   return;
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                                      case 15880740:
                                                         int var70 = 1110656317 ^ var44;
                                                         return;
                                                      case 311171212:
                                                      default:
                                                         break label406;
                                                      case 819939326:
                                                         break;
                                                      case 1200399562:
                                                         return;
                                                   }
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1033290256) {
                                                break label407;
                                             }

                                             var44 = 1528425686 ^ var44;
                                             m2957(C327.Lease.access$500(var2));
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -447109982) {
                                                var44 = m2963(var44, 886439346);

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44) != 175492551) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var41) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                                                      case -168049055:
                                                         var44 = 1116566697 ^ var44;
                                                         break;
                                                      case 1140214067:
                                                         var44 = 340575555 ^ var44;
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -510631125) {
                                                   int var61 = 918450138 ^ var44;
                                                   return;
                                                }
                                                break label418;
                                             }
                                             break label462;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1186966151) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1186966151) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (863256130 ^ var44));

                                             int var57 = 858024868 ^ var44;
                                             throw new IllegalAccessException("double");
                                          }

                                          var44 = 417374001 ^ var44;
                                          if (f2842 >= (801674654 ^ var44)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2118429937) {
                                                break label407;
                                             }

                                             var44 = 999437731 ^ var44;
                                             m2957(f2842);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1563098648) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1563098648) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (743300309 ^ var44));

                                                int var56 = 1237430297 ^ var44;
                                                throw new IOException("double");
                                             }

                                             var44 = 10957023 ^ var44;
                                          } else {
                                             label365:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                                   case 211062314:
                                                      var44 ^= 993330556;
                                                      break label365;
                                                   case 473770514:
                                                      break;
                                                   case 880258167:
                                                   default:
                                                      break label407;
                                                   case 1070837304:
                                                      break label365;
                                                }
                                             }
                                          }

                                          if (f2843 < (352162018 ^ var44)) {
                                             var44 = 2021358338 ^ var44;
                                             break label408;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1477671152) {
                                             break label405;
                                          }

                                          var44 = 1888862428 ^ var44;
                                          int var29 = getServerSlot();
                                          int var37 = f2843;
                                          if (var29 == var37) {
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                                   case 42630928:
                                                      var44 ^= 149863390;
                                                      break label408;
                                                   case 1140517124:
                                                   default:
                                                      break label469;
                                                   case 1164897126:
                                                      break label408;
                                                   case 1237265047:
                                                }
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 591561203) {
                                             var44 = 1775950490 ^ var44;
                                             m2958(f2843);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1838437664) {
                                                break label461;
                                             }

                                             var44 = 1630822724 ^ var44;
                                             break label408;
                                          }
                                          break label403;
                                       case 1500106470:
                                          break;
                                       case 1550540474:
                                       default:
                                          break label403;
                                    }
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 591561203) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (986327967 ^ var44));

                                 int var51 = 1466923135 ^ var44;
                                 throw new IllegalAccessException("double");
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 75181712) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1489172610 ^ var44)) {
                                    int var76 = 774221985 ^ var44;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 966741168
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1815813863 ^ var44)) {
                                       var76 = 1271441086 ^ var44;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1626442985
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (997355418 ^ var44)) {
                                          var76 = 1588633435 ^ var44;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -447109982
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (785242298 ^ var44)) {
                                             var76 = 61443143 ^ var44;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1477671152) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1389319237 ^ var44)) {
                                 int var66 = 1377579052 ^ var44;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 11149794 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1589992965 ^ var44)) {
                                    var66 = 41493961 ^ var44;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -168049055) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1939997455 ^ var44)) {
                              int var68 = 418316812 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -65859624 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (482443863 ^ var44)) {
                                 var68 = 844642277 ^ var44;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 620920417) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1182344796 ^ var44)) {
                           int var62 = 1736725947 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 2118429937 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (92638503 ^ var44)) {
                              var62 = 589538134 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1033290256 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1020636476 ^ var44)) {
                                 var62 = 1290944806 ^ var44;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -209682328 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (951622275 ^ var44)) {
                                    var62 = 2099202032 ^ var44;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  f2842 = (byte)(-1820781537 ^ var44);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1681350403) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1681350403) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (649138311 ^ var44));

                     int var55 = 1101587117 ^ var44;
                     throw new IllegalAccessException("double");
                  }

                  var44 = 1911548134 ^ var44;
                  f2843 = (byte)(-493421319 ^ var44);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -347596752) {
                     int var54 = 1704193780 ^ var44;
                     return;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -347596752) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1393531211 ^ var44)) {
                     int var58 = 1147502079 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1891844993 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1900756257 ^ var44)) {
                        var58 = 1720777451 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -510631125 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (462180749 ^ var44)) {
                           var58 = 937204628 ^ var44;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -526813960) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1212211624 ^ var44));

         int var81 = 546316524 ^ var44;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -942182509) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1518913772 ^ var44)) {
            int var52 = 1523948413 ^ var44;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1838437664 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (199246676 ^ var44)) {
               var52 = 1838913355 ^ var44;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private static void m2957(int var0) {
      int var21;
      label149: {
         label148: {
            var21 = 2017406593;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1040616437) {
               var21 = 1492964219;
               int var5 = f2839.thePlayer.inventory.currentItem;
               if (var5 != var0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -941188134) {
                     var21 = 2014996626;
                     InventoryPlayer var8 = f2839.thePlayer.inventory;
                     var8.currentItem = var0;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1059896173) {
                        break label148;
                     }

                     var21 = 1079513225;
                     if (f2839.playerController == null) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                              case 212525137:
                              case 1975845507:
                                 return;
                              case 1260230524:
                              default:
                                 break label149;
                              case 1828538512:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 46171210) {
                        break label148;
                     }

                     var21 = 1148401239;
                     f2839.playerController.callSyncCurrentPlayItem();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 597275322) {
                        label141:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                              case 77561147:
                                 var21 = 648824630;
                                 break label141;
                              case 790789513:
                                 break;
                              case 1164998605:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 895629745) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 2030605268);

                                 throw new IOException("double");
                              case 1890179329:
                                 break label141;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21) != 183365460) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var20) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                              case 237632827:
                                 var21 = 1568381849 ^ var21;
                                 break;
                              case 895629745:
                                 var21 = m2963(var21, 437445384);
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -436919823) {
                           break label149;
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                              case 95511174:
                                 int var10000 = 2034886710 ^ var21;
                                 return;
                              case 831618001:
                              default:
                                 break label148;
                              case 1921237452:
                                 break;
                              case 2118689440:
                                 return;
                           }
                        }
                     }
                  }
               } else {
                  var21 = m2963(var21, 1118383675);
                  int var13 = getServerSlot();
                  if (var13 == var0) {
                     m2963(var21, 1604497736);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -760223232) {
                     var21 = 978771464 ^ var21;
                     m2958(var0);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1645121) {
                        int var32 = 1710518080 ^ var21;
                        return;
                     }
                     break label148;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1040616437) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (359393232 ^ var21)) {
                  int var24 = 320241820 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 597275322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1747019055 ^ var21)) {
                     var24 = 620260015 ^ var21;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -941188134 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1067270320 ^ var21)) {
                        var24 = 1934217353 ^ var21;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 237632827 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (268033404 ^ var21)) {
                           var24 = 1553822423 ^ var21;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -760223232 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (2060822656 ^ var21)) {
                              var24 = 1535613283 ^ var21;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1059896173) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (196367240 ^ var21)) {
               int var29 = 107724394 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1645121 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (353056421 ^ var21)) {
                  var29 = 2067360138 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 46171210 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1203231023 ^ var21)) {
                     var29 = 126345972 ^ var21;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -436919823) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1907771624 ^ var21)) {
            int var22 = 1016296998 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 800743490 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (6522997 ^ var21)) {
               var22 = 1354355658 ^ var21;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private static void m2958(int var0) {
      int var5 = 1319388394;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1965172562) {
         var5 = 892923144;
         C09PacketHeldItemChange var1 = new C09PacketHeldItemChange(var0);
         C73.sendPacket(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1446549439) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1446549439) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (129722354 ^ var5)) {
            int var10000 = 695516311 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1965172562 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (466219540 ^ var5)) {
               var10000 = 2095334640 ^ var5;
               throw new IOException();
            }
         }
      }
   }

   private static void m2959(int var0) {
      int var13 = 341273156;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1564782048) {
         var13 = 281751462;
         if (var0 >= 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -2040955600) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 304198027) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 513528684
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -2040955600
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1940394711
               );

               throw new RuntimeException();
            }

            var13 = 165018157;
            byte var2 = 8;
            if (var0 <= var2) {
               m2963(var13, 1207094854);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1320145256) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1320145256) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 519828686);

               throw new RuntimeException("double");
            }

            var13 = 1648637489;
         } else {
            var13 = 1648637489;
         }

         StringBuilder var3 = new StringBuilder();
         String var9 = ecdobwuumh(m2962(), m2960(), var13);
         StringBuilder var6 = var3.append(var9);
         String var8 = var6.append(var0).toString();
         IllegalArgumentException var5 = new IllegalArgumentException(var8);
         throw var5;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1564782048) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1893205373);

         throw new IOException("double");
      }
   }

   static {
      f2846[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f2846[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f2846[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f2846[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f2846[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f2846[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f2846[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f2846[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f2846[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f2846[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f2846[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f2846[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f2846[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f2846[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f2846[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var10 = 2036376244;
      int var7 = new Random(218195400369733480L).nextInt();
      f2844 = -2086852854 ^ var7;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -888859229) {
         var10 = 924086116;
         f2839 = Minecraft.getMinecraft();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1197245663) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1197245663) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1948317740);

            throw new IllegalAccessException("double");
         }

         var10 = 814940537;
         ArrayList var1 = new ArrayList();
         f2840 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -2070410295) {
            var10 = 351794619;
            f2841 = -1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1480610344) {
               var10 = 1527095186;
               f2842 = -1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -668140398) {
                  f2843 = -1;
                  return;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -668140398) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 910301533);

               throw new RuntimeException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1480610344) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 164434763);

            throw new IOException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -2070410295) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1071688742 ^ var10)) {
            int var10000 = 1120566883 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -888859229 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1243491515 ^ var10)) {
               var10000 = 1261427636 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1245754247 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (503389644 ^ var10)) {
                  var10000 = 2098627919 ^ var10;
                  throw new IOException();
               }
            }
         }
      }
   }

   public static String ecdobwuumh(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2960() {
      return new byte[]{
         61,
         96,
         68,
         96,
         44,
         62,
         120,
         61,
         85,
         105,
         32,
         71,
         20,
         19,
         110,
         23,
         1,
         125,
         87,
         17,
         11,
         2,
         59,
         15,
         83,
         99,
         89,
         61,
         106,
         91,
         108,
         20,
         110,
         121,
         19,
         4,
         56,
         20,
         13,
         109,
         75,
         110,
         19,
         99,
         66,
         97,
         29,
         60,
         30,
         122,
         35,
         99,
         99,
         113,
         122,
         100,
         31,
         76,
         94,
         115
      };
   }

   private static byte[] m2961() {
      return new byte[]{-14, -81, 115, 58, 27, 112, 73, 97, 96, 56, 17, 5};
   }

   private static byte[] m2962() {
      return new byte[]{-14, -87, 112, 43, 26, 97, 79, 102, 109, 36, 17, 75, 32, 11};
   }

   private static int m2963(int var0, int var1) {
      return var0 ^ var1;
   }

   public static final class Lease {
      private final Object f2415;
      private final int f2416;
      private final C327.Mode f2417;
      private final int f2418;
      private boolean f2419;
      private static int f2420;
      private transient int f2421;
      private static String[] f2422 = new String[13];

      private Lease(Object var1, int var2, C327.Mode var3, int var4) {
         int var18 = 82191444;
         super();
         m2425(var18, 1238012730);
         var18 = 1294776174;
         this.f2421 = 129975258 ^ f2420;

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
               case 92728905:
                  var18 = 1501559574;
               case 1275004863:
                  var18 = 1912199973 ^ var18;
                  this.f2419 = true;
                  var18 = 1292306201 ^ var18;
                  this.f2415 = var1;
                  var18 = 323369072 ^ var18;
                  this.f2416 = var2;
                  var18 = 1740496943 ^ var18;
                  this.f2417 = var3;
                  var18 = 541936485 ^ var18;
                  this.f2418 = var4;
                  int var10000 = 744045428 ^ var18;
                  return;
               case 468458039:
               default:
                  throw new RuntimeException();
               case 919639579:
            }
         }
      }

      public void release() {
         int var4 = 604589981;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 541752553) {
            C327.access$600(this);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1598985341) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1502131801
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 541752553
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1083788245
            );

            throw new IOException();
         }
      }

      public boolean isActive() {
         int var5 = 479121398;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -461996112) {
            return this.f2419;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2095902696) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1331556885
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -461996112
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2122713348
            );

            throw new RuntimeException();
         }
      }

      public int getSlot() {
         int var5 = 1651768005;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 329242155) {
            return this.f2416;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 329242155) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 507243151
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1015148390
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 218887596
            );

            throw new RuntimeException();
         }
      }

      static {
         f2422[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
         f2422[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
         f2422[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
         f2422[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
         f2422[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
         f2422[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
         f2422[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
         f2422[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
         f2422[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
         f2422[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
         f2422[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
         f2422[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
         f2422[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
         int var3 = new Random(6755040184195764333L).nextInt();
         f2420 = 847710214 ^ var3;
      }

      public static String zbmxwcnmrp(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m2424() {
         return new byte[]{7, 88, 80, 70, 102, 118, 85, 67, 25, 38, 15, 9, 30, 17, 63, 13, 81};
      }

      private static int m2425(int var0, int var1) {
         return var0 ^ var1;
      }
   }

   private static enum Mode {
      VISIBLE,
      SILENT;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         int var14 = 1169908206;
         String var1 = ftplaldwbd(m2352(), m2351(), var14);
         byte var2 = 0;
         C327.Mode var0 = new C327.Mode();
         VISIBLE = var0;
         String var6 = ftplaldwbd(m2353(), m2351(), var14);
         byte var9 = 1;
         C327.Mode var3 = new C327.Mode();
         SILENT = var3;
         C327.Mode[] var5 = new C327.Mode[2];
         byte var7 = 0;
         C327.Mode var10 = VISIBLE;
         var5[var7] = var10;
         byte var8 = 1;
         C327.Mode var11 = SILENT;
         var5[var8] = var11;
      }

      public static String ftplaldwbd(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m2351() {
         return new byte[]{
            24,
            47,
            53,
            7,
            85,
            8,
            60,
            120,
            111,
            43,
            114,
            48,
            126,
            40,
            127,
            73,
            32,
            41,
            83,
            125,
            2,
            15,
            84,
            96,
            119,
            97,
            63,
            94,
            45,
            124,
            43,
            27,
            124,
            85,
            13,
            41,
            74,
            59,
            25,
            11,
            54,
            78,
            85,
            11,
            111,
            45,
            58,
            89,
            14,
            98,
            63,
            82,
            27,
            107,
            115,
            23,
            100,
            123,
            73,
            77,
            45,
            119,
            67,
            28,
            114,
            18,
            126,
            126,
            115,
            86,
            14,
            36,
            27,
            119,
            120,
            109,
            38,
            118,
            19,
            29,
            10,
            124,
            114,
            52,
            29,
            106,
            100,
            82,
            54,
            78,
            15,
            103,
            7,
            120,
            60,
            88,
            85,
            90,
            79,
            31,
            59,
            58,
            33,
            65
         };
      }

      private static byte[] m2352() {
         return new byte[]{-41, -31, 3, 104, 108, 113, 4, 25, 95, 84, 67, 67, 72, 93, 70, 60};
      }

      private static byte[] m2353() {
         return new byte[]{-41, -31, 3, 109, 108, 113, 4, 6, 95, 88, 67, 79, 72, 69};
      }
   }
}
