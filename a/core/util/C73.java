package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C73 implements C387 {
   private static final C73.DirectionalBlockage f2085;
   private static final C73.DirectionalBlockage f2086;
   private static int f2087;
   private transient int f2088;
   private static byte[] f2089 = m2094();
   private static String[] f2090 = new String[19];

   private C73() {
      int var4 = 1553989124;
      super();
      m2095(var4, 2003462017);
      var4 = 737515909;
      this.f2088 = 681383487 ^ f2087;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 86766212:
            case 1488904593:
               return;
            case 1014600312:
               break;
            case 1740094344:
            default:
               throw new RuntimeException();
         }
      }
   }

   public static void sendPacket(Packet<?> var0) {
      int var9;
      label46: {
         var9 = 2039730731;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -862023333) {
            var9 = 734983328;
            if (mc.getNetHandler() == null) {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                     case 81842744:
                     case 448693795:
                        return;
                     case 578473003:
                     default:
                        break label46;
                     case 1368773323:
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1584899329) {
               var9 = 1269271433;
               NetworkManager var6 = mc.getNetHandler().getNetworkManager();
               var6.sendPacket(var0);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1564236874) {
                  return;
               }
               break label46;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -862023333) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (596988621 ^ var9)) {
               int var10000 = 955327159 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1584899329 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2078416077 ^ var9)) {
                  var10000 = 413542713 ^ var9;
                  throw new RuntimeException();
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1564236874) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (638914336 ^ var9));

      int var11 = 759892783 ^ var9;
      throw new RuntimeException("double");
   }

   public static void sendPacketNoEvent(Packet<?> var0) {
      int var9 = 880357932;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1547071135) {
         var9 = 1568499262;
         if (mc.getNetHandler() == null) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -336907790) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -336907790) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1076073481);

            throw new IllegalAccessException("double");
         }

         var9 = 1186300793;
         NetworkManager var6 = mc.getNetHandler().getNetworkManager();
         var6.sendPacketWithoutEvent(var0);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 900471754) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1219802963) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (606326597 ^ var9)) {
            int var10000 = 908768242 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 900471754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1862592177 ^ var9)) {
               var10000 = 2027153443 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1547071135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (976310716 ^ var9)) {
                  var10000 = 1193960616 ^ var9;
                  throw new IOException();
               }
            }
         }
      }
   }

   public static C73.BlockHandle blockOutbound(Object var0, int var1, Predicate<Packet<?>> var2) {
      int var10 = 961608850;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -897063791) {
         C73.DirectionalBlockage var3 = f2085;
         return C73.DirectionalBlockage.access$100(var3, var0, var1, var2);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -897063791) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 622074853
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 688764665
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1293088526
         );

         throw new IllegalAccessException();
      }
   }

   public static C73.BlockHandle blockInbound(Object var0, int var1, Predicate<Packet<?>> var2) {
      int var10 = 1509071172;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -812332510) {
         C73.DirectionalBlockage var3 = f2086;
         return C73.DirectionalBlockage.access$100(var3, var0, var1, var2);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -812332510) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2142899850
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -807017373
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 162790408
         );

         throw new IllegalAccessException();
      }
   }

   public static boolean offerOutbound(Packet<?> var0) {
      int var6 = 116703454;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 933627632) {
         C73.DirectionalBlockage var1 = f2085;
         return C73.DirectionalBlockage.access$200(var1, var0);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1569931912) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1604334344
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 933627632
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2057339133
         );

         throw new RuntimeException();
      }
   }

   public static boolean offerInbound(Packet<?> var0) {
      int var6 = 432321162;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -836398000) {
         C73.DirectionalBlockage var1 = f2086;
         return C73.DirectionalBlockage.access$200(var1, var0);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -5712637) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 744742888
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -836398000
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1721062878
         );

         throw new IllegalAccessException();
      }
   }

   public static void reset() {
      int var4 = 2028485199;
      C73.DirectionalBlockage.access$300(f2085);
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -951987589) {
         var4 = 869906342;
         C73.DirectionalBlockage.access$300(f2086);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1630683855) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1630683855) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (1534125861 ^ var4)) {
            int var10000 = 1892698969 ^ var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -951987589 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (2006813411 ^ var4)) {
               var10000 = 1947874490 ^ var4;
               throw new RuntimeException();
            }
         }
      }
   }

   public static boolean isPacketValid(Packet<?> var0) {
      int var12;
      label157: {
         var12 = 1054132281;
         label129:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -156876343) {
            var12 = 875345766;
            if (!(var0 instanceof C00PacketLoginStart)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1587168463) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1587168463) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1921125991);

                  throw new RuntimeException("double");
               }

               var12 = 321106868;
               if (!(var0 instanceof C00Handshake)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1726112352) {
                     break label129;
                  }

                  var12 = 1533224904;
                  if (!(var0 instanceof C00PacketServerQuery)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -619102654) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -619102654) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 988736595);

                        throw new RuntimeException("double");
                     }

                     var12 = 1004230649;
                     if (!(var0 instanceof C01PacketPing)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -556089399) {
                           break label157;
                        }

                        var12 = 1588577436;
                        byte var9 = 1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -176282398) {
                           var12 = 2111925186;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 65322278) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var13) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                                 case -1433741870:
                                    var12 = 1339397267;
                                    break;
                                 case -284467693:
                                    var12 = m2095(var12, 444911145);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 992816987) {
                              int var10000 = 746912910 ^ var12;
                              return (boolean)var9;
                           }
                           break label157;
                        }
                        break label129;
                     }

                     var12 = 2059677332;
                  } else {
                     label142:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                           case 17843824:
                              var12 = 2059677332;
                              break label142;
                           case 311180001:
                              break;
                           case 1710072504:
                           default:
                              break label129;
                           case 1996729450:
                              break label142;
                        }
                     }
                  }
               } else {
                  label136:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                        case 85278479:
                           var12 = 2059677332;
                           break label136;
                        case 785434292:
                           break;
                        case 936165356:
                           break label136;
                        case 1306907405:
                        default:
                           break label157;
                     }
                  }
               }
            } else {
               var12 = m2095(var12, 1323866610);
            }

            byte var26 = (byte)(2059677332 ^ var12);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -702450525) {
               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -702450525) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (2108065684 ^ var12)) {
                     int var24 = 858511963 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1594542890 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (832246467 ^ var12)) {
                        var24 = 177779143 ^ var12;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            int var23 = 824539121 ^ var12;
            return (boolean)var26;
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1726112352) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1176410585 ^ var12)) {
               int var16 = 129713016 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1433741870 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (415476910 ^ var12)) {
                  var16 = 58650136 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -156876343 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (885927045 ^ var12)) {
                     var16 = 2141069017 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -284467693 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1772763058 ^ var12)) {
                        var16 = 321327453 ^ var12;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -176282398 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (56659345 ^ var12)) {
                           var16 = 201701845 ^ var12;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -556089399) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1230914125 ^ var12)) {
            int var21 = 1326344188 ^ var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 992816987 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (240808988 ^ var12)) {
               var21 = 1427163153 ^ var12;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private static void m2093(boolean var0, Packet<?> var1) {
      int var15;
      label149: {
         var15 = 804404802;
         label123:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 2140271121) {
            var15 = 1360883387;
            if (mc.getNetHandler() == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1997834790) {
                  return;
               }
               break label149;
            }

            label130:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                  case 220813207:
                     var15 = 610290141;
                     break label130;
                  case 718809200:
                  default:
                     break label123;
                  case 732665057:
                     break label130;
                  case 1816418009:
               }
            }

            if (var0 != (610290141 ^ var15)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 587353833) {
                  var15 = 1158099801 ^ var15;
                  NetworkManager var11 = mc.getNetHandler().getNetworkManager();
                  var11.sendPacketDirect(var1);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 188470307) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 188470307) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (764454990 ^ var15));

                     int var21 = 1930169085 ^ var15;
                     throw new IllegalAccessException("double");
                  }

                  label115:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                        case 213392440:
                           var15 ^= 1486841897;
                        case 1276794193:
                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 5283287) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var16) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                                 case -809462423:
                                    var15 ^= 115640042;
                                    break;
                                 case 2053958840:
                                    var15 ^= 810617296;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -119233991) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                                    case 172449877:
                                       int var20 = 1404389462 ^ var15;
                                       return;
                                    case 1588904177:
                                       return;
                                    case 1602836402:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -2059826670) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (1497677203 ^ var15));

                                       int var19 = 1040803161 ^ var15;
                                       throw new IllegalAccessException("double");
                                    case 1717960960:
                                 }
                              }
                           }
                           break label115;
                        case 1236142023:
                           break;
                        case 2108387828:
                        default:
                           break label115;
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -119233991) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (1073180657 ^ var15));

                  int var18 = 279640489 ^ var15;
                  throw new IOException("double");
               }
            } else {
               var15 = m2095(var15, 1276650133);
               NetworkManager var8 = mc.getNetHandler().getNetworkManager();
               var8.processPacketDirect(var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1136876099) {
                  int var22 = 80852825 ^ var15;
                  return;
               }
            }
            break label149;
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 2140271121) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (1892591686 ^ var15));

         int var10000 = 696059089 ^ var15;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1699668107) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1969840530 ^ var15)) {
            int var23 = 263058664 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1136876099 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1289163230 ^ var15)) {
               var23 = 444617309 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 587353833 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (278982729 ^ var15)) {
                  var23 = 2002297504 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -809462423 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (2084035223 ^ var15)) {
                     var23 = 750858090 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1997834790 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1732577589 ^ var15)) {
                        var23 = 1181459382 ^ var15;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f2090[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2090[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2090[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2090[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2090[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2090[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2090[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2090[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2090[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2090[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2090[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2090[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2090[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2090[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2090[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2090[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2090[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2090[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2090[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var11 = 272839461;
      int var8 = new Random(-8006792375261618616L).nextInt();
      f2087 = 1320421518 ^ var8;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2112251608) {
         var11 = 1650401909;
         boolean var1 = true;
         C73.DirectionalBlockage var0 = new C73.DirectionalBlockage(var1);
         f2085 = var0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 318313387) {
            boolean var4 = false;
            C73.DirectionalBlockage var3 = new C73.DirectionalBlockage(var4);
            f2086 = var3;
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 946110651) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1485915463 ^ var11)) {
            int var10000 = 1724492706 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 318313387 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1419077006 ^ var11)) {
               var10000 = 1578433531 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2112251608 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2121875209 ^ var11)) {
                  var10000 = 527785113 ^ var11;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static String qpvqjhrxul(byte[] var0, int var1) {
      byte[] var6 = Integer.toString(var1).getBytes();
      int var7 = 0;

      while (true) {
         int var15 = var0.length;
         if (var7 >= var15) {
            Charset var29 = StandardCharsets.UTF_16;
            return new String(var0, var29);
         }

         byte var18 = var0[var7];
         int var33 = var6.length;
         int var30 = var7 % var33;
         byte var26 = var6[var30];
         byte var20 = (byte)(var18 ^ var26);
         var0[var7] = var20;
         byte var21 = var0[var7];
         byte[] var27 = f2089;
         int var35 = f2089.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m2094() {
      return new byte[]{
         91,
         124,
         57,
         24,
         100,
         111,
         87,
         4,
         64,
         104,
         52,
         91,
         91,
         66,
         124,
         97,
         8,
         77,
         105,
         13,
         23,
         117,
         45,
         109,
         13,
         48,
         96,
         4,
         85,
         41,
         31,
         86,
         36,
         40,
         115,
         1,
         116,
         94,
         48,
         125,
         4,
         38,
         30,
         72,
         60,
         83,
         60,
         85,
         97,
         109,
         57,
         43,
         106,
         65,
         110,
         96,
         76,
         97,
         53,
         110,
         62,
         122,
         33,
         120,
         21,
         47,
         86,
         67,
         49,
         23,
         35,
         111,
         20,
         64,
         45,
         63,
         20,
         122,
         24,
         48,
         38,
         72,
         84,
         30,
         80,
         104,
         24,
         81,
         12,
         82,
         11,
         94,
         82,
         96,
         100,
         84,
         89,
         106,
         55,
         11,
         91,
         44,
         41,
         79,
         123,
         4,
         118,
         59,
         13,
         87,
         127,
         85
      };
   }

   private static int m2095(int var0, int var1) {
      return var0 ^ var1;
   }

   public static final class BlockHandle {
      private final C73.DirectionalBlockage f373;
      private final Object f374;
      private final int f375;
      private final Predicate<Packet<?>> f376;
      private boolean f377;
      private static int f378;
      private transient int f379;
      private static String f380 = ByteBuffer.wrap(m261()).asCharBuffer().toString();
      private static String[] f381 = new String[15];

      private BlockHandle(C73.DirectionalBlockage var1, Object var2, int var3, Predicate<Packet<?>> var4) {
         int var18 = 70320521;
         super();
         m262(var18, 1114416033);
         var18 = 1180541480;
         this.f379 = 1008012368 ^ f378;
         var18 = m262(var18, 955886630);
         var18 = 464555574 ^ var18;
         this.f377 = true;
         var18 = 399890932 ^ var18;
         this.f373 = var1;
         var18 = 2039285318 ^ var18;
         this.f374 = var2;
         var18 = 335746875 ^ var18;
         this.f375 = var3;
         var18 = 72374311 ^ var18;
         this.f376 = var4;
         int var10000 = 1572715752 ^ var18;
      }

      public List<Packet<?>> flushAll() {
         int var9 = 1665731439;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 440949627) {
            C73.DirectionalBlockage var5 = this.f373;
            return C73.DirectionalBlockage.access$1300(var5, this, 0L);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1852960154) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1298387875
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 440949627
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 661146950
            );

            throw new IllegalAccessException();
         }
      }

      public List<Packet<?>> flushOlderThan(long var1) {
         int var14 = 166082339;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1328658712) {
            C73.DirectionalBlockage var9 = this.f373;
            long var11 = Math.max(0L, var1);
            return C73.DirectionalBlockage.access$1300(var9, this, var11);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1328658712) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 963734102
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -830343791
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 502529941
            );

            throw new IllegalAccessException();
         }
      }

      public void release() {
         int var9 = 89457426;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 715659408) {
            var9 = 2110461320;
            if (this.f377) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -296178621) {
                  var9 = 420073401;
                  C73.DirectionalBlockage var6 = this.f373;
                  boolean var3 = false;
                  C73.DirectionalBlockage.access$1400(var6, this, var3);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -934380088) {
                     return;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -296178621) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1232750870 ^ var9)) {
                     int var10000 = 2116754273 ^ var9;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -934380088 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (929305624 ^ var9)) {
                        var10000 = 1504595206 ^ var9;
                        throw new RuntimeException();
                     }
                  }
               }
            } else {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                     case 62456956:
                     case 616184055:
                        return;
                     case 236828306:
                        break;
                     case 922677466:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1173040297) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 365713459);

                        throw new IOException("double");
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 715659408) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2011140096);

            throw new IOException("double");
         }
      }

      public void discard() {
         int var9 = 1000162048;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -588638207) {
            var9 = 1619311708;
            if (!this.f377) {
               m262(var9, 1883349870);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 69591779) {
               var9 = 2123858890;
               C73.DirectionalBlockage var6 = this.f373;
               boolean var3 = true;
               C73.DirectionalBlockage.access$1400(var6, this, var3);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -188998061) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -188998061) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1128897704);

                  throw new RuntimeException("double");
               }

               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -588638207) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (765066450 ^ var9)) {
               int var10000 = 168367756 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -2044135024 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1859879676 ^ var9)) {
                  var10000 = 889502857 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 69591779 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1324270553 ^ var9)) {
                     var10000 = 48588356 ^ var9;
                     throw new IOException();
                  }
               }
            }
         }
      }

      public boolean hasQueuedPackets() {
         int var10;
         var10 = 1035255297;
         label110:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -307892215) {
            label107: {
               var10 = 2034199044;
               if (this.f377) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -906276829) {
                     break label107;
                  }

                  var10 = 1319129488;
                  C73.DirectionalBlockage var5 = this.f373;
                  if (C73.DirectionalBlockage.access$1500(var5, this)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1963101314) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1950173317) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1370158206
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1963101314
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 284102775
                        );

                        throw new RuntimeException("double");
                     }

                     var10 = 844348657;
                     byte var7 = 1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1835145335) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1835145335) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 496414445);

                        throw new RuntimeException("double");
                     }

                     var10 = m262(var10, 1935411117);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 235813389) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var11) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                           case -1950173317:
                              var10 = 1489028703 ^ var10;
                              break;
                           case 142465762:
                              var10 = m262(var10, 1756834796);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1304724865) {
                        m262(var10, 323879496);
                        return (boolean)var7;
                     }
                     break label110;
                  }

                  var10 = m262(var10, 278107484);
               } else {
                  var10 = 1580451020;
               }

               byte var22 = (byte)(1580451020 ^ var10);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -241293726) {
                  int var21 = 1690654260 ^ var10;
                  return (boolean)var22;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 142465762) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (2052099859 ^ var10)) {
                  int var18 = 879001943 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -241293726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (177985928 ^ var10)) {
                     var18 = 1899149685 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -906276829 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (817412807 ^ var10)) {
                        var18 = 854217914 ^ var10;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1304724865) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (374266407 ^ var10)) {
               int var10000 = 2049641383 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -307892215 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (531806932 ^ var10)) {
                  var10000 = 1697311853 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -676030527 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1016074409 ^ var10)) {
                     var10000 = 345745273 ^ var10;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }

      public boolean isActive() {
         int var5 = 851059056;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1781462143) {
            return this.f377;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1781462143) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 971216611
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1009708610
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 425876294
            );

            throw new IOException();
         }
      }

      public Object getOwner() {
         int var5 = 1983931319;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1308418629) {
            return this.f374;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1308418629) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1713186276
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1403431907
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1783325416
            );

            throw new IllegalAccessException();
         }
      }

      public int getPriority() {
         int var5 = 41380246;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 331041968) {
            return this.f375;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 331041968) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1889160612
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1393488856
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 123106613
            );

            throw new IllegalAccessException();
         }
      }

      static {
         f381[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
         f381[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
         f381[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
         f381[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
         f381[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
         f381[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
         f381[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
         f381[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
         f381[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
         f381[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
         f381[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
         f381[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
         f381[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
         f381[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
         f381[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
         int var3 = new Random(8465325392901592481L).nextInt();
         f378 = -316645408 ^ var3;
      }

      public static String pfwymypkpj(byte[] var0, int var1) {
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
         String var29 = f380;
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

      private static byte[] m261() {
         return new byte[0];
      }

      private static int m262(int var0, int var1) {
         return var1 ^ var0;
      }
   }

   private static final class DirectionalBlockage {
      private final boolean f1023;
      private final List<C73.BlockHandle> f1024;
      private final Deque<C73.QueuedPacket> f1025;
      private static int f1026;
      private transient int f1027;
      private static String[] f1028 = new String[13];

      private DirectionalBlockage(boolean var1) {
         int var11 = 1180871472;
         super();
         m926(var11, 1166308090);
         var11 = 65460682;
         this.f1027 = 527750041 ^ f1026;
         var11 = m926(var11, 1083520619);
         var11 = 469374492 ^ var11;
         ArrayList var3 = new ArrayList();
         this.f1024 = var3;
         var11 = 220155866 ^ var11;
         ArrayDeque var7 = new ArrayDeque();
         this.f1025 = var7;
         int var10000 = 1285577518 ^ var11;
         this.f1023 = var1;
      }

      private synchronized C73.BlockHandle m918(Object var1, int var2, Predicate<Packet<?>> var3) {
         int var18 = 1115807712;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 336527106) {
            var18 = 1737817628;
            C73.BlockHandle var4 = new C73.BlockHandle(this, var1, var2, var3);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1017639139) {
               var18 = 872400814;
               List var12 = this.f1024;
               var12.add(var4);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1610728079) {
                  return var4;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1017639139) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1856598807 ^ var18)) {
                  int var10000 = 690864034 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1610728079 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (789377220 ^ var18)) {
                     var10000 = 2075135525 ^ var18;
                     throw new IllegalAccessException();
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 336527106) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1784929095);

            throw new IOException("double");
         }
      }

      private synchronized boolean m919(Packet<?> var1) {
         int var39 = 1398753;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 11190024) {
            var39 = 2042722005;
            ArrayList var2 = new ArrayList();
            ArrayList var8 = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -838093141) {
               var39 = 1747316347;
               Iterator var9 = this.f1024.iterator();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1093628891) {
                  var39 = 683280974;

                  while (true) {
                     label247: {
                        label241: {
                           label229: {
                              label190:
                              if (var9.hasNext() != (683280974 ^ var39)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1171280497) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 409621338) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1960113844 ^ var39)) {
                                          int var60 = 482154533 ^ var39;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1171280497
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (495025857 ^ var39)) {
                                             var60 = 660841383 ^ var39;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 var39 = 599692088 ^ var39;
                                 C73.BlockHandle var10 = (C73.BlockHandle)var9.next();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1478806448) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1478806448) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1536740435 ^ var39));

                                    int var59 = 1769091809 ^ var39;
                                    throw new IllegalAccessException("double");
                                 }

                                 var39 = 984075049 ^ var39;
                                 label187:
                                 if (C73.BlockHandle.access$500(var10) != (832787039 ^ var39)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1927638279) {
                                       break label247;
                                    }

                                    var39 ^= 1630568496;
                                    if (C73.BlockHandle.access$600(var10) != null) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2069982342) {
                                          break label190;
                                       }

                                       var39 ^= 1203171341;
                                       Predicate var24 = C73.BlockHandle.access$600(var10);
                                       if (var24.test(var1) == (388309602 ^ var39)) {
                                          var39 ^= 138727111;
                                          break label187;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1188490480) {
                                          break label241;
                                       }

                                       var39 ^= 1714471163;
                                    } else {
                                       label183:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                             case 203306788:
                                                var39 ^= 562442486;
                                             case 496822640:
                                                break label183;
                                             case 787662554:
                                                break;
                                             case 1330183186:
                                             default:
                                                break label241;
                                          }
                                       }
                                    }

                                    var8.add(var10);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2001791797) {
                                       break label247;
                                    }

                                    var39 ^= 1853099580;
                                 } else {
                                    var39 = m926(var39, 784514810);
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -82877144) {
                                    var39 = m926(var39, 131731716);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39) != 267133916) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var40) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var39)) {
                                          case -1925702184:
                                             var39 = 1325673260 ^ var39;
                                             break;
                                          case -975180536:
                                             var39 = m926(var39, 1176032566);
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -182893382) {
                                          break;
                                       }

                                       var39 = 1981358809 ^ var39;
                                       continue;
                                    }
                                 }
                                 break label241;
                              } else {
                                 var39 = m926(var39, 284253230);
                                 if (var8.isEmpty() != (944461408 ^ var39)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1034243327) {
                                       var39 = 2068192267 ^ var39;
                                       return (boolean)((byte)(1124944491 ^ var39));
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1034243327) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1181103411 ^ var39));

                                    int var47 = 983197075 ^ var39;
                                    throw new RuntimeException("double");
                                 }

                                 label198:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                       case 219270929:
                                          var39 ^= 621449124;
                                       case 229525445:
                                          break label229;
                                       case 879223717:
                                       default:
                                          break label198;
                                       case 1118000621:
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2069982342) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1404031405 ^ var39)) {
                                    int var48 = 1590626022 ^ var39;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1925702184
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1770993804 ^ var39)) {
                                       var48 = 2002203137 ^ var39;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -975180536
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (715345092 ^ var39)) {
                                          var48 = 1049527925 ^ var39;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           Deque var31 = this.f1025;
                           long var4 = System.currentTimeMillis();
                           C73.QueuedPacket var36 = new C73.QueuedPacket(var1, var4, var8);
                           var31.addLast(var36);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -368128480) {
                              var39 = 813880919 ^ var39;
                              return (boolean)((byte)(767758226 ^ var39));
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -368128480) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (208393573 ^ var39));

                           int var10000 = 2036598406 ^ var39;
                           throw new IllegalAccessException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -82877144) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1400760570 ^ var39)) {
                              int var53 = 1748223435 ^ var39;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1188490480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1733456987 ^ var39)) {
                                 var53 = 1996198581 ^ var39;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2001791797) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1086959791 ^ var39)) {
                           int var51 = 758414368 ^ var39;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1927638279 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1923747191 ^ var39)) {
                              var51 = 2091041460 ^ var39;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -182893382) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (239303813 ^ var39)) {
               int var55 = 1295106090 ^ var39;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1093628891 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (220813707 ^ var39)) {
                  var55 = 1900233667 ^ var39;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 11190024 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (926060150 ^ var39)) {
                     var55 = 1297545937 ^ var39;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -838093141 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1054500048 ^ var39)) {
                        var55 = 129236683 ^ var39;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }

      private synchronized List<Packet<?>> m920(C73.BlockHandle var1, long var2) {
         ArrayList var9;
         int var45;
         label241: {
            label214: {
               label213: {
                  label242: {
                     label243: {
                        var45 = 735578340;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1589659425) {
                           var45 = 506159561;
                           long var7 = System.currentTimeMillis();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -245690808) {
                              break label243;
                           }

                           var45 = 1640474535;
                           ArrayList var12 = new ArrayList();
                           var9 = var12;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 238894395) {
                              break label242;
                           }

                           var45 = 2014911714;
                           Iterator var10 = this.f1025.iterator();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1060575469) {
                              break label213;
                           }

                           var45 = 706442224;

                           label209:
                           while (true) {
                              if (var10.hasNext() == (706442224 ^ var45)) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                       case 26548922:
                                          var45 ^= 419503615;
                                          break label241;
                                       case 691673459:
                                          break;
                                       case 1289181840:
                                          break label241;
                                       case 1986925275:
                                       default:
                                          break label214;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1356570497) {
                                 break label213;
                              }

                              var45 ^= 847207042;
                              C73.QueuedPacket var11 = (C73.QueuedPacket)var10.next();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1021228144) {
                                 break label214;
                              }

                              var45 ^= 1899624880;
                              List var22 = C73.QueuedPacket.access$800(var11);
                              if (var22.contains(var1) != (1767755970 ^ var45)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1257145875) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1257145875) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1656487339 ^ var45));

                                    int var48 = 83481862 ^ var45;
                                    throw new IOException("double");
                                 }

                                 var45 ^= 1690268250;
                                 long var40 = C73.QueuedPacket.access$900(var11);
                                 long var26 = var7 - var40;
                                 long var64;
                                 if (((var64 = var26 - var2) == 0L ? 0 : (var64 < 0L ? -1 : 1)) >= (232956568 ^ var45)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1863652544) {
                                       break label242;
                                    }

                                    var45 ^= 500454424;
                                    List var30 = C73.QueuedPacket.access$800(var11);
                                    var30.remove(var1);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -2118667264) {
                                       break label242;
                                    }

                                    var45 ^= 662083815;
                                    Packet var39 = C73.QueuedPacket.access$1000(var11);
                                    var9.add(var39);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1174179015) {
                                       break label242;
                                    }

                                    var45 ^= 2034480006;
                                 } else {
                                    label183:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                          case 182916836:
                                             var45 ^= 1138851705;
                                          case 734569208:
                                             break label183;
                                          case 1257298381:
                                          default:
                                             break label243;
                                          case 1832325502:
                                       }
                                    }
                                 }
                              } else {
                                 label197:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                       case 203795754:
                                          var45 ^= 660475171;
                                       case 310598382:
                                          break label197;
                                       case 807845309:
                                       default:
                                          break label209;
                                       case 1527887252:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1881075466) {
                                 break label213;
                              }

                              var45 = 1512562323 ^ var45;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 117822088) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var46) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                                    case -1591731312:
                                       var45 = 558308939 ^ var45;
                                       break;
                                    case 520226450:
                                       var45 = 1988320747 ^ var45;
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1424430647) {
                                    break label213;
                                 }

                                 var45 = m926(var45, 527986377);
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1589659425) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (718601033 ^ var45));

                        int var10000 = 644730673 ^ var45;
                        throw new RuntimeException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -245690808) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (708370242 ^ var45));

                     int var63 = 954978443 ^ var45;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -2118667264) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (490686712 ^ var45)) {
                        int var59 = 182097857 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1174179015 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1885462628 ^ var45)) {
                           var59 = 151461824 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1863652544 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1423819064 ^ var45)) {
                              var59 = 1200882151 ^ var45;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 238894395 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1529572042 ^ var45)) {
                                 var59 = 1260471589 ^ var45;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1356570497) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1524633813 ^ var45)) {
                     int var52 = 616850813 ^ var45;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1881075466 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (524818765 ^ var45)) {
                        var52 = 386984745 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1424430647 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1852370196 ^ var45)) {
                           var52 = 1008806834 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 520226450 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1669405834 ^ var45)) {
                              var52 = 1032007165 ^ var45;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1489481205 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1431840764 ^ var45)) {
                                 var52 = 562250788 ^ var45;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1591731312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (64735665 ^ var45)) {
                                    var52 = 2105479674 ^ var45;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1060575469
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1010489335 ^ var45)) {
                                       var52 = 1669182451 ^ var45;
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

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1021228144) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1215917705 ^ var45));

            int var49 = 588263425 ^ var45;
            throw new RuntimeException("double");
         }

         this.m922();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1730973575) {
            int var51 = 1207788622 ^ var45;
            return var9;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1730973575) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1545794317 ^ var45));

            int var50 = 1153951858 ^ var45;
            throw new RuntimeException("double");
         }
      }

      private synchronized void m921(C73.BlockHandle var1, boolean var2) {
         int var31 = 1240759298;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1336139794) {
            var31 = 1775318083;
            Iterator var5 = this.f1025.iterator();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1317642779) {
               var31 = 934200384;

               label174:
               while (true) {
                  label171: {
                     label170:
                     while (true) {
                        if (var5.hasNext() != (934200384 ^ var31)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1116331519) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1967319127) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (115065954 ^ var31)) {
                                    int var50 = 1834311345 ^ var31;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1116331519
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (703710400 ^ var31)) {
                                       var50 = 2027017591 ^ var31;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           var31 ^= 830977582;
                           C73.QueuedPacket var6 = (C73.QueuedPacket)var5.next();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 827036528) {
                              break label171;
                           }

                           var31 = 1106019279 ^ var31;
                           List var15 = C73.QueuedPacket.access$800(var6);
                           if (var15.remove(var1) != (1204154785 ^ var31)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1043303690) {
                                 break;
                              }

                              var31 = 145836104 ^ var31;
                              if (var2 != (1333049833 ^ var31)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 2074464074) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 2074464074) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (1890408644 ^ var31));

                                    int var40 = 1137437778 ^ var31;
                                    throw new IOException("double");
                                 }

                                 var31 = 997008175 ^ var31;
                                 byte var26 = (byte)(1947835079 ^ var31);
                                 C73.QueuedPacket.access$1102(var6, (boolean)var26);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1597188557) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1600095417) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1036817260 ^ var31)) {
                                          int var38 = 561407926 ^ var31;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1597188557
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (459530314 ^ var31)) {
                                             var38 = 406232225 ^ var31;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }

                                 var31 = 1756949856 ^ var31;
                              } else {
                                 var31 = m926(var31, 1406520911);
                              }
                           } else {
                              var31 = m926(var31, 1533314567);
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -452215504) {
                              break label171;
                           }

                           var31 = m926(var31, 1148835434);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31) != 203678115) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var32) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                                 case -960164254:
                                    var31 = 1747920594 ^ var31;
                                    break;
                                 case 1600095417:
                                    var31 = 454850441 ^ var31;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -2017707791) {
                                 break label174;
                              }
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31)) {
                                 case 110070307:
                                    continue label170;
                                 case 148614673:
                                 default:
                                    break label171;
                                 case 249537853:
                                    var31 ^= 123290462;
                                    continue label170;
                                 case 594329686:
                              }
                           }
                        }

                        var31 = m926(var31, 857073665);
                        byte var27 = (byte)(79375425 ^ var31);
                        C73.BlockHandle.access$502(var1, (boolean)var27);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 635003400) {
                           var31 = 1026352808 ^ var31;
                           List var23 = this.f1024;
                           var23.remove(var1);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -859941047) {
                              var31 ^= 1443543499;
                              this.m922();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 2095814931) {
                                 int var10000 = 1590350295 ^ var31;
                                 return;
                              }
                           }
                           break label171;
                        }
                        break;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 635003400) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (463378318 ^ var31)) {
                           int var41 = 1676057685 ^ var31;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1043303690 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (283085253 ^ var31)) {
                              var41 = 433511481 ^ var31;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -859941047) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1832456034 ^ var31)) {
                        int var46 = 499990531 ^ var31;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 827036528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1206817896 ^ var31)) {
                           var46 = 1138636491 ^ var31;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 2095814931 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (972087788 ^ var31)) {
                              var46 = 1926415015 ^ var31;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -452215504 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1616660815 ^ var31)) {
                                 var46 = 2046497424 ^ var31;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -2017707791) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (652787631 ^ var31)) {
                  int var43 = 352257350 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -960164254 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1193255155 ^ var31)) {
                     var43 = 1299461737 ^ var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1317642779 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (816469264 ^ var31)) {
                        var43 = 453152907 ^ var31;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1336139794) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 903224251);

            throw new RuntimeException("double");
         }
      }

      private void m922() {
         int var23;
         label200: {
            label185: {
               var23 = 414830577;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -976322680) {
                  var23 = 1377942198;

                  label173:
                  while (true) {
                     if (this.f1025.isEmpty() != (1377942198 ^ var23)) {
                        m926(var23, 1395801438);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1861364302) {
                        break;
                     }

                     var23 = 1374561486 ^ var23;
                     C73.QueuedPacket var3 = this.f1025.peekFirst();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 511505344) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 511505344) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (122995475 ^ var23));

                        int var35 = 376891014 ^ var23;
                        throw new IllegalAccessException("double");
                     }

                     var23 = 1462022874 ^ var23;
                     if (C73.QueuedPacket.access$800(var3).isEmpty() == (1424698530 ^ var23)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1487313646) {
                           int var34 = 1904147030 ^ var23;
                           return;
                        }
                        break label200;
                     }

                     label154:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                           case 76018322:
                              var23 ^= 1341474614;
                              break label154;
                           case 1033071026:
                              break;
                           case 1465918963:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1485130960) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (2140264253 ^ var23));

                              int var10000 = 2115951948 ^ var23;
                              throw new IOException("double");
                           case 1863673838:
                              break label154;
                        }
                     }

                     this.f1025.removeFirst();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -655139680) {
                        break;
                     }

                     var23 ^= 257520387;
                     if (C73.QueuedPacket.access$1100(var3) == (340203671 ^ var23)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1573337928) {
                           break label185;
                        }

                        var23 ^= 2091627167;
                        boolean var19 = this.f1023;
                        Packet var20 = C73.QueuedPacket.access$1000(var3);
                        C73.access$1200(var19, var20);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1197822019) {
                           break label200;
                        }

                        var23 = 1934721258 ^ var23;
                     } else {
                        var23 = m926(var23, 268055157);
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -571910384) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 749647777) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (381655527 ^ var23)) {
                              int var30 = 1026599227 ^ var23;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -571910384 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1857792389 ^ var23)) {
                                 var30 = 1147365204 ^ var23;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     var23 = 279806840 ^ var23;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23) != 91243402) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var24) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var23)) {
                           case 188699378:
                              var23 = 1256216821 ^ var23;
                              break;
                           case 1485130960:
                              var23 = 9902897 ^ var23;
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1547539800) {
                           break label185;
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                              case 106357164:
                                 var23 ^= 1504053277;
                                 continue label173;
                              case 556425318:
                                 break;
                              case 1610940619:
                                 continue label173;
                              case 1956481100:
                              default:
                                 break label185;
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1861364302) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (647883839 ^ var23)) {
                     int var36 = 518867246 ^ var23;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 188699378 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1233994290 ^ var23)) {
                        var36 = 144836976 ^ var23;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -655139680 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (706204540 ^ var23)) {
                           var36 = 928097809 ^ var23;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -976322680 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (828526820 ^ var23)) {
                              var36 = 899258549 ^ var23;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 144457536 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1906556968 ^ var23)) {
                                 var36 = 1840601548 ^ var23;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1573337928) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1322385253 ^ var23)) {
                  int var28 = 890255986 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1547539800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (680386633 ^ var23)) {
                     var28 = 1074167344 ^ var23;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1197822019) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (542747931 ^ var23)) {
               int var32 = 1705184594 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1487313646 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (2106756369 ^ var23)) {
                  var32 = 988128166 ^ var23;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      private synchronized boolean m923(C73.BlockHandle var1) {
         int var23;
         label124: {
            label131: {
               var23 = 457268348;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -636820512) {
                  var23 = 1125163117;
                  Iterator var4 = this.f1025.iterator();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 411370346) {
                     break label131;
                  }

                  var23 = 1446529149;

                  while (true) {
                     if (var4.hasNext() == (1446529149 ^ var23)) {
                        var23 = m926(var23, 1215027810);
                        return (boolean)((byte)(508793375 ^ var23));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1312668694) {
                        break;
                     }

                     var23 = 1967055762 ^ var23;
                     C73.QueuedPacket var5 = (C73.QueuedPacket)var4.next();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 406151033) {
                        break label124;
                     }

                     var23 = 550448111 ^ var23;
                     List var14 = C73.QueuedPacket.access$800(var5);
                     if (var14.contains(var1) != (63537152 ^ var23)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 508297216) {
                           var23 = 400809353 ^ var23;
                           return (boolean)((byte)(338320776 ^ var23));
                        }
                        break label131;
                     }

                     var23 = m926(var23, 1944301356);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -2125366941) {
                        break label124;
                     }

                     label97:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                           case 156355407:
                              var23 ^= 1671334085;
                              break label97;
                           case 925026253:
                              break;
                           case 1004575318:
                           default:
                              break label124;
                           case 2095615135:
                              break label97;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23) != 103683815) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var21) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var23)) {
                           case -1650114744:
                              var23 = 1933095752 ^ var23;
                              break;
                           case 2007490129:
                              var23 = 1316548459 ^ var23;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 73442571) {
                           break;
                        }

                        var23 = m926(var23, 917789916);
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 73442571) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (135432017 ^ var23)) {
                     int var28 = 1820743392 ^ var23;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -636820512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1373297713 ^ var23)) {
                        var28 = 232960216 ^ var23;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -224620296 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (800487667 ^ var23)) {
                           var28 = 1154613112 ^ var23;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1312668694 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (583035599 ^ var23)) {
                              var28 = 607973384 ^ var23;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1650114744) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (2056585686 ^ var23)) {
                  int var32 = 33388526 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 411370346 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1258210871 ^ var23)) {
                     var32 = 2076556288 ^ var23;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 508297216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1175998292 ^ var23)) {
                        var32 = 636368723 ^ var23;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1588401080) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1505120324 ^ var23)) {
               int var10000 = 101254996 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -2125366941 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (239915890 ^ var23)) {
                  var10000 = 2005160554 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 406151033 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (682459498 ^ var23)) {
                     var10000 = 545358626 ^ var23;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      private synchronized void m924() {
         int var22;
         label131: {
            var22 = 427539388;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -874652192) {
               var22 = 1579565299;
               Iterator var3 = this.f1024.iterator();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -248379494) {
                  var22 = 1534216121;

                  while (true) {
                     if (var3.hasNext() == (1534216121 ^ var22)) {
                        var22 = m926(var22, 1605721701);
                        this.f1024.clear();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 641257184) {
                           var22 = 1849034313 ^ var22;
                           this.f1025.clear();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1468595371) {
                              int var35 = 1809690752 ^ var22;
                              return;
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1468595371) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1425276803 ^ var22));

                           int var34 = 1504813292 ^ var22;
                           throw new IllegalAccessException("double");
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 641257184) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1995080521 ^ var22));

                        int var33 = 1288409760 ^ var22;
                        throw new IllegalAccessException("double");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -611172918) {
                        break label131;
                     }

                     var22 ^= 1890385563;
                     C73.BlockHandle var4 = (C73.BlockHandle)var3.next();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1593166097) {
                        break label131;
                     }

                     var22 = 1311479462 ^ var22;
                     byte var2 = (byte)(1710567300 ^ var22);
                     C73.BlockHandle.access$502(var4, (boolean)var2);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 799636515) {
                        break;
                     }

                     var22 = 1494862679 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -412670311) {
                        break label131;
                     }

                     var22 = m926(var22, 167455344);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 115217740) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var21) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                           case -1463913191:
                              var22 = m926(var22, 1806376504);
                              break;
                           case 2016772171:
                              var22 = m926(var22, 834298002);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -169442086) {
                           break label131;
                        }

                        var22 ^= 97425186;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 799636515) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (719685453 ^ var22)) {
                  int var10000 = 843717284 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -248379494 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (106432716 ^ var22)) {
                     var10000 = 944008565 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -874652192 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1190884820 ^ var22)) {
                        var10000 = 1885018078 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 157644968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1574313868 ^ var22)) {
                           var10000 = 90603625 ^ var22;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -169442086) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1766418212 ^ var22)) {
               int var29 = 925197991 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -611172918 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (306940678 ^ var22)) {
                  var29 = 1136750950 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -412670311 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1582151760 ^ var22)) {
                     var29 = 1955119642 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1593166097 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (261074668 ^ var22)) {
                        var29 = 1172663550 ^ var22;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }

      static {
         f1028[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
         f1028[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
         f1028[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
         f1028[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
         f1028[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
         f1028[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
         f1028[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
         f1028[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
         f1028[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
         f1028[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
         f1028[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
         f1028[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
         f1028[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
         int var3 = new Random(439958674440820944L).nextInt();
         f1026 = 1660065878 ^ var3;
      }

      public static String npsjsjpujw(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m925() {
         return new byte[]{
            66, 48, 114, 64, 97, 40, 126, 124, 63, 125, 117, 108, 55, 47, 12, 33, 46, 45, 50, 68, 119, 75, 30, 5, 41, 121, 79, 28, 121, 47, 95, 95
         };
      }

      private static int m926(int var0, int var1) {
         return var1 ^ var0;
      }
   }

   private static final class QueuedPacket {
      private final Packet<?> f1339;
      private final long f1340;
      private final List<C73.BlockHandle> f1341;
      private boolean f1342;
      private static int f1343;
      private transient int f1344;
      private static byte[] f1345 = m1134();
      private static String[] f1346 = new String[15];

      private QueuedPacket(Packet<?> var1, long var2, List<C73.BlockHandle> var4) {
         int var15 = 1462897085;
         super();
         m1135(var15, 746291406);
         var15 = 2068416883;
         this.f1344 = 636432349 ^ f1343;
         var15 = m1135(var15, 517589472);
         var15 = 968610309 ^ var15;
         this.f1339 = var1;
         var15 = 794088385 ^ var15;
         this.f1340 = var2;
         var15 = 342418352 ^ var15;
         this.f1341 = var4;
         int var10000 = 1710944393 ^ var15;
      }

      static {
         f1346[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
         f1346[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
         f1346[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
         f1346[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
         f1346[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
         f1346[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
         f1346[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
         f1346[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
         f1346[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
         f1346[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
         f1346[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
         f1346[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
         f1346[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
         f1346[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
         f1346[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
         int var3 = new Random(5969847515894706710L).nextInt();
         f1343 = 1803745994 ^ var3;
      }

      public static String vchrciswvt(byte[] var0, int var1) {
         byte[] var6 = Integer.toString(var1).getBytes();
         int var7 = 0;

         while (true) {
            int var15 = var0.length;
            if (var7 >= var15) {
               Charset var29 = StandardCharsets.UTF_16;
               return new String(var0, var29);
            }

            byte var18 = var0[var7];
            int var33 = var6.length;
            int var30 = var7 % var33;
            byte var26 = var6[var30];
            byte var20 = (byte)(var18 ^ var26);
            var0[var7] = var20;
            byte var21 = var0[var7];
            byte[] var27 = f1345;
            int var35 = f1345.length;
            int var32 = var7 % var35;
            byte var28 = var27[var32];
            byte var23 = (byte)(var21 ^ var28);
            var0[var7] = var23;
            var7++;
         }
      }

      private static byte[] m1134() {
         return new byte[]{
            86,
            103,
            13,
            3,
            103,
            66,
            73,
            90,
            53,
            94,
            53,
            53,
            117,
            124,
            103,
            36,
            45,
            101,
            115,
            30,
            31,
            125,
            38,
            100,
            34,
            2,
            57,
            29,
            64,
            54,
            25,
            80,
            5,
            4,
            14,
            55,
            99,
            87,
            65,
            116,
            107,
            99,
            38,
            96,
            29,
            107,
            119,
            115
         };
      }

      private static int m1135(int var0, int var1) {
         return var1 ^ var0;
      }
   }
}
