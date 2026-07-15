package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.BlockBed;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C463 extends C425 implements C387 {
   private static final Set<BlockPos> f2986;
   private static BlockPos f2987;
   private boolean f2988;
   private static int f2989;
   private transient int f2990;
   private static byte[] f2991 = m3128();
   private static String[] f2992 = new String[15];

   public C463() {
      int var6 = 1657484131;
      super();
      m3135(var6, 1352918515);
      this.f2990 = 1015520373 ^ f2989;
      this.f2988 = false;
   }

   public static boolean isWhitelisted(BlockPos var0) {
      int var47;
      label122: {
         label129: {
            var47 = 1045367216;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -226996863) {
               var47 = 1034433798;
               if (var0 == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -314464207) {
                     return false;
                  }
                  break label122;
               }

               var47 = m3135(var47, 1963001943);
               Iterator var11 = f2986.iterator();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1162472074) {
                  break label129;
               }

               var47 ^= 398590480;

               while (true) {
                  if (var11.hasNext() == (1600864065 ^ var47)) {
                     var47 = m3135(var47, 878795088);
                     return (boolean)((byte)(1795843601 ^ var47));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -77989366) {
                     break label129;
                  }

                  var47 ^= 683708715;
                  BlockPos var12 = (BlockPos)var11.next();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1117949101) {
                     break label129;
                  }

                  var47 = 658162597 ^ var47;
                  double var28 = var0.getX();
                  double var30 = var28 + 0.5;
                  double var34 = var0.getY();
                  double var36 = var34 + 0.5;
                  double var40 = var0.getZ();
                  double var42 = var40 + 0.5;
                  double var22 = var12.distanceSqToCenter(var30, var36, var42);
                  double var61;
                  if (((var61 = var22 - 2.25) == 0.0 ? 0 : (var61 < 0.0 ? -1 : 1)) < (1351708111 ^ var47)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -2071236998) {
                        var47 = 1812798172 ^ var47;
                        return (boolean)((byte)(1016887058 ^ var47));
                     }
                     break;
                  }

                  var47 ^= 1439237733;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 717446480) {
                     break;
                  }

                  var47 = 794010375 ^ var47;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 24575684) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var46) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                        case 414440299:
                           var47 = m3135(var47, 1701702367);
                           break;
                        case 1348355433:
                           var47 = 745560351 ^ var47;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 870092176) {
                        break label122;
                     }

                     var47 = 1494265587 ^ var47;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 414440299) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1692152099 ^ var47)) {
                  int var10000 = 772825663 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -2071236998 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1064120736 ^ var47)) {
                     var10000 = 438098968 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 717446480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1779863054 ^ var47)) {
                        var10000 = 631448930 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -226996863 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2092148546 ^ var47)) {
                           var10000 = 1421949906 ^ var47;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -77989366) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (511340236 ^ var47)) {
               int var55 = 812054281 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1162472074 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (372553311 ^ var47)) {
                  var55 = 442778380 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1450579819 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1626552999 ^ var47)) {
                     var55 = 1990661754 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1117949101 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (39137115 ^ var47)) {
                        var55 = 1120587484 ^ var47;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -314464207) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1482719419 ^ var47)) {
            int var59 = 1764688053 ^ var47;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 870092176 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2031993532 ^ var47)) {
               var59 = 1140863384 ^ var47;
               throw new IOException("double");
            }
         }
      }
   }

   public static BlockPos getOwnBed() {
      return f2987;
   }

   public static void clear() {
      int var4 = 1435884854;
      f2986.clear();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1397823054) {
         var4 = 401017664;
         f2987 = null;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1086825984) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1086825984) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (1216190798 ^ var4)) {
            int var10000 = 1283829376 ^ var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1427013488 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (1026605015 ^ var4)) {
               var10000 = 1125935591 ^ var4;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1397823054 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (2045896047 ^ var4)) {
                  var10000 = 2141690101 ^ var4;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static void rescan(C463 var0) {
      int var7 = 1101249337;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 220060106) {
         var7 = 1139624708;
         f2986.clear();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 527063074) {
            var7 = 519049096;
            f2987 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -142574528) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -142574528) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 494376498);

               throw new RuntimeException("double");
            }

            var7 = 823451630;
            boolean var2 = true;
            var0.f2988 = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -2002321551) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -2002321551) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (826255810 ^ var7)) {
               int var10000 = 1318744290 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 527063074 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (650774382 ^ var7)) {
                  var10000 = 1888065403 ^ var7;
                  throw new RuntimeException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 971224744) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1126157634
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 220060106
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1358013817
         );

         throw new RuntimeException();
      }
   }

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var24 = 1265100765;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1530871530) {
         var24 = 475320887;
         if (!(var1.getPacket() instanceof S02PacketChat)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -492400200) {
               return;
            }
         } else {
            var24 = 843735476;
            String var4 = ((S02PacketChat)var1.getPacket()).getChatComponent().getUnformattedText();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1840050783) {
               label117: {
                  label138: {
                     var24 = 1825372229;
                     if (var4 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1718075947) {
                           return;
                        }
                     } else {
                        label137: {
                           var24 = m3135(var24, 903970512);
                           String var3 = ozyohambui(m3129(), var24);
                           if (var4.contains(var3) == (1496155797 ^ var24)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -915655510) {
                                 break label138;
                              }

                              var24 = 1251074976 ^ var24;
                              String var20 = ozyohambui(m3130(), var24);
                              if (var4.contains(var20) == (331113781 ^ var24)) {
                                 m3135(var24, 1551984584);
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1646057048) {
                                 break label117;
                              }

                              var24 = 203719660 ^ var24;
                           } else {
                              label112:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                                    case 214461933:
                                       var24 ^= 1186291788;
                                    case 886610458:
                                       break label112;
                                    case 1599072207:
                                    default:
                                       break label137;
                                    case 1946643866:
                                 }
                              }
                           }

                           f2986.clear();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -54053176) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -54053176) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (198587172 ^ var24));

                              int var35 = 31547138 ^ var24;
                              throw new RuntimeException("double");
                           }

                           var24 ^= 784817131;
                           f2987 = null;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1963071087) {
                              var24 = 56508148 ^ var24;
                              byte var21 = (byte)(838960071 ^ var24);
                              this.f2988 = (boolean)var21;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1878254031) {
                                 int var34 = 2101117243 ^ var24;
                                 return;
                              }
                              break label117;
                           }
                           break label138;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1718075947) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1416651955 ^ var24)) {
                           int var36 = 1681163311 ^ var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 2045253610 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1112557782 ^ var24)) {
                              var36 = 1216666668 ^ var24;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -915655510) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (381725145 ^ var24)) {
                        int var30 = 550744344 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1963071087 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (938263306 ^ var24)) {
                           var30 = 1057187052 ^ var24;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1878254031) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (848431921 ^ var24)) {
                     int var32 = 1848757963 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1646057048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1498225044 ^ var24)) {
                        var32 = 1838650401 ^ var24;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1840050783) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (53231338 ^ var24)) {
               int var10000 = 2056440104 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -492400200 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1272608565 ^ var24)) {
                  var10000 = 363553532 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 320631970 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (901212272 ^ var24)) {
                     var10000 = 415366622 ^ var24;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1530871530) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1876666914);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var61;
      label254: {
         label253: {
            label266: {
               var61 = 1499895990;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -885733966) {
                  var61 = 1125338327;
                  if (!this.f2988) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 412772026) {
                        return;
                     }
                     break label253;
                  }

                  var61 = 1618262661;
                  if (mc.thePlayer == null) {
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 61199403) {
                     break label266;
                  }

                  var61 = 282038410;
                  if (mc.theWorld == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -2038660016) {
                        return;
                     }
                     break label254;
                  }

                  label249:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                        case 9582788:
                           var61 = 1929199773;
                           break label249;
                        case 701690236:
                        default:
                           break label253;
                        case 1712620328:
                           break;
                        case 1762328656:
                           break label249;
                     }
                  }

                  byte var3 = (byte)(1929199757 ^ var61);
                  BlockPos var5 = this.m3127(var3);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1746270997) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1746270997) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1432008236 ^ var61));

                     int var77 = 1283439762 ^ var61;
                     throw new IOException("double");
                  }

                  var61 ^= 1902574500;
                  if (var5 == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 484301256) {
                        int var76 = 786115693 ^ var61;
                        return;
                     }
                     break label266;
                  }

                  label241:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                        case 1803345:
                        default:
                           break label254;
                        case 56753182:
                           var61 ^= 1989989836;
                        case 1126734543:
                           break label241;
                        case 1939592886:
                     }
                  }

                  f2987 = var5;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1472497749) {
                     break label253;
                  }

                  var61 = 1357196603 ^ var61;
                  Set var19 = f2986;
                  var19.add(var5);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 789716593) {
                     var61 = 1619949736 ^ var61;
                     EnumFacing[] var6 = EnumFacing.VALUES;
                     int var7 = var6.length;
                     int var8 = (byte)(1164720998 ^ var61);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 727833394) {
                        break label266;
                     }

                     var61 ^= 1147144903;

                     while (var8 < var7) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 140610824) {
                           break label266;
                        }

                        var61 ^= 618118214;
                        EnumFacing var9 = var6[var8];
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 786198329) {
                           break label266;
                        }

                        var61 = 168335907 ^ var61;
                        Set var28 = f2986;
                        BlockPos var36 = var5.offset(var9);
                        var28.add(var36);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2123939361) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2123939361) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (653758132 ^ var61));

                           int var67 = 2045678432 ^ var61;
                           throw new IllegalAccessException("double");
                        }

                        var61 = 1955331128 ^ var61;
                        var8 += 1532554237 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -624467998) {
                           break label266;
                        }

                        var61 = m3135(var61, 6797204);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 13277238) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var60) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                              case -637869246:
                                 var61 = m3135(var61, 1848164089);
                                 break;
                              case 1285812259:
                                 var61 = 1552129173 ^ var61;
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1463872375) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1463872375) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1372563754 ^ var61));

                              int var10000 = 174766880 ^ var61;
                              throw new RuntimeException("double");
                           }

                           var61 = m3135(var61, 874238768);
                        }
                     }

                     var61 = m3135(var61, 430202232);
                     byte var37 = (byte)(413691097 ^ var61);
                     this.f2988 = (boolean)var37;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -985438520) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -985438520) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (2029630279 ^ var61));

                        int var75 = 902320731 ^ var61;
                        throw new IOException("double");
                     }

                     var61 = 909618809 ^ var61;
                     byte var31 = (byte)(782221985 ^ var61);
                     StringBuilder var38 = new StringBuilder();
                     String var47 = ozyohambui(m3134(), var61);
                     StringBuilder var39 = var38.append(var47);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1962808577) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1962808577) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (2005646354 ^ var61));

                        int var74 = 1980403283 ^ var61;
                        throw new RuntimeException("double");
                     }

                     var61 = 235897037 ^ var61;
                     int var49 = var5.getX();
                     StringBuilder var40 = var39.append(var49);
                     String var50 = ozyohambui(m3131(), var61);
                     StringBuilder var41 = var40.append(var50);
                     int var52 = var5.getY();
                     StringBuilder var42 = var41.append(var52);
                     String var53 = ozyohambui(m3132(), var61);
                     StringBuilder var43 = var42.append(var53);
                     int var55 = var5.getZ();
                     StringBuilder var44 = var43.append(var55);
                     String var56 = ozyohambui(m3133(), var61);
                     String var46 = var44.append(var56).toString();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 75633513) {
                        break label254;
                     }

                     var61 = 1167789034 ^ var61;
                     C129.print((boolean)var31, var46);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 677006395) {
                        int var73 = 846114850 ^ var61;
                        return;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -637869246) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (661867452 ^ var61)) {
                     int var68 = 1405976570 ^ var61;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 789716593 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (2039357741 ^ var61)) {
                        var68 = 651789138 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -885733966 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (619613348 ^ var61)) {
                           var68 = 238868574 ^ var61;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1800880663 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1139667195 ^ var61)) {
                              var68 = 1148505676 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 677006395 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1203616476 ^ var61)) {
                                 var68 = 1369574509 ^ var61;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 61199403) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1344180138 ^ var61)) {
                  int var80 = 1197016052 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -624467998 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1972000265 ^ var61)) {
                     var80 = 941676470 ^ var61;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 484301256 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (68269862 ^ var61)) {
                        var80 = 293486956 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 786198329 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1697392 ^ var61)) {
                           var80 = 849570656 ^ var61;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 140610824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (485771262 ^ var61)) {
                              var80 = 1537527459 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 727833394 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1373571864 ^ var61)) {
                                 var80 = 212483536 ^ var61;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 412772026) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1088800433 ^ var61)) {
               int var86 = 888988648 ^ var61;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1472497749 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (597149282 ^ var61)) {
                  var86 = 537133881 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 567348689 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (545342622 ^ var61)) {
                     var86 = 145918818 ^ var61;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -2038660016) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1949885761 ^ var61)) {
            int var78 = 940816561 ^ var61;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 75633513 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1184391514 ^ var61)) {
               var78 = 175504192 ^ var61;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onWorldEvent(C102 var1) {
      int var8 = 2133206703;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -114215557) {
         var8 = 1677623233;
         f2986.clear();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 536083979) {
            var8 = 228359864;
            f2987 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1826878912) {
               var8 = 1266138934;
               boolean var3 = false;
               this.f2988 = var3;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1539176882) {
                  return;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1539176882) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1834126192);

               throw new IOException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1826878912) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 766554921);

            throw new IOException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1840947502) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (942779271 ^ var8)) {
            int var10000 = 1882700395 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -114215557 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1424361806 ^ var8)) {
               var10000 = 1092875527 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 536083979 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1941478564 ^ var8)) {
                  var10000 = 1242980391 ^ var8;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   private BlockPos m3127(int var1) {
      int var101;
      label482: {
         label481: {
            label538: {
               label539: {
                  label549: {
                     label475: {
                        label502: {
                           var101 = 1658733166;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == 384963443) {
                              var101 = 187957106;
                              double var9 = mc.thePlayer.posX;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1503656848) {
                                 break label502;
                              }

                              var101 = 992251247;
                              double var32 = mc.thePlayer.posY;
                              double var90 = mc.thePlayer.getEyeHeight();
                              double var11 = var32 + var90;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == -651924615) {
                                 var101 = 1188788468;
                                 double var13 = mc.thePlayer.posZ;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 920373154) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -1083028391) {
                                       }
                                    } while (
                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1618376015
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -603643904
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1156693761
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 920373154
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1006387915
                                    );

                                    throw new IllegalAccessException("double");
                                 }

                                 var101 = 1747008792;
                                 int var15 = MathHelper.floor_double(var9);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1091168451) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -1483091287) {
                                       }
                                    } while (
                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1156245675
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1091168451
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1525119454
                                    );

                                    throw new IllegalAccessException("double");
                                 }

                                 var101 = 1060086519;
                                 int var16 = MathHelper.floor_double(var11);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == -109242439) {
                                    var101 = 1148386436;
                                    int var17 = MathHelper.floor_double(var13);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 597156898) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 597156898) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 509159598);

                                       throw new IOException("double");
                                    }

                                    var101 = 1610645123;
                                    BlockPos var18 = null;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 259099) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 259099) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 766849111);

                                       throw new RuntimeException("double");
                                    }

                                    var101 = 1128248193;
                                    double var19 = Double.MAX_VALUE;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 436050954) {
                                       break label502;
                                    }

                                    var101 = 1838051347;
                                    int var21 = var15 - var1;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1819508891) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1819508891) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 747107486);

                                       throw new IllegalAccessException("double");
                                    }

                                    var101 = 2115807746;

                                    label472:
                                    while (true) {
                                       int var78 = var15 + var1;
                                       if (var21 > var78) {
                                          m3135(var101, 1257214039);
                                          return var18;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -253407213) {
                                          break;
                                       }

                                       var101 = 441302945 ^ var101;
                                       int var22 = var16 - var1;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 579382555) {
                                          break label475;
                                       }

                                       var101 = 744117960 ^ var101;

                                       while (true) {
                                          int var81 = var16 + var1;
                                          if (var22 > var81) {
                                             label392:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var101)) {
                                                   case 151526887:
                                                      break label392;
                                                   case 194353812:
                                                      var101 ^= 1340956459;
                                                      break label392;
                                                   case 912455121:
                                                      break;
                                                   case 1949339400:
                                                   default:
                                                      break label549;
                                                }
                                             }

                                             var21 += 132521025 ^ var101;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1060168192) {
                                                break label539;
                                             }

                                             var101 = 476493888 ^ var101;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var101) != 88680000) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var103) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var101)) {
                                                   case -603643904:
                                                      var101 = m3135(var101, 844667965);
                                                      break;
                                                   case 1509647416:
                                                      var101 = m3135(var101, 585585850);
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1321320937) {
                                                   break label482;
                                                }

                                                var101 ^= 1472500287;
                                                break;
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1079647066) {
                                             break label538;
                                          }

                                          var101 = 1914309402 ^ var101;
                                          int var23 = var17 - var1;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -796245111) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -796245111) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != (2058008866 ^ var101));

                                             int var130 = 1493264464 ^ var101;
                                             throw new IOException("double");
                                          }

                                          var101 = 1680714511 ^ var101;

                                          label468:
                                          while (true) {
                                             int var84 = var17 + var1;
                                             if (var23 > var84) {
                                                var101 = 153982000 ^ var101;
                                                var22 += 1460762447 ^ var101;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -1198802318) {
                                                   break label538;
                                                }

                                                var101 = 2021880357 ^ var101;

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var101) != 204129773) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var104) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var101)) {
                                                      case -1848316742:
                                                         var101 = m3135(var101, 422910617);
                                                         break;
                                                      case 2089823065:
                                                         var101 = 1688044133 ^ var101;
                                                         break;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1484535922) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1484535922) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != (905774780 ^ var101));

                                                      int var129 = 1360505460 ^ var101;
                                                      throw new RuntimeException("double");
                                                   }

                                                   var101 = m3135(var101, 50644069);
                                                   break;
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -236512270) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -236512270) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != (2123380310 ^ var101));

                                                int var128 = 1343618875 ^ var101;
                                                throw new IOException("double");
                                             }

                                             var101 ^= 146580219;
                                             BlockPos var61 = new BlockPos(var21, var22, var23);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -1274934230) {
                                                break label472;
                                             }

                                             var101 = 86857262 ^ var101;
                                             WorldClient var63 = mc.theWorld;
                                             if (var63.getBlockState(var61).getBlock() instanceof BlockBed == (1403852715 ^ var101)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -1654080166) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -1654080166) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != (304612611 ^ var101));

                                                   int var10000 = 1358989995 ^ var101;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var101 = 1003836458 ^ var101;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1136794635) {
                                                   break label481;
                                                }

                                                var101 = 88988332 ^ var101;

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var101) != 60274162) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var102) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var101)) {
                                                      case 1129665649:
                                                         var101 = m3135(var101, 2119655964);
                                                         break;
                                                      case 1772931435:
                                                         var101 = 990400959 ^ var101;
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -1309784942) {
                                                   break label475;
                                                }

                                                var101 = 170953730 ^ var101;
                                             } else {
                                                var101 = 499013309 ^ var101;
                                                double var25 = var61.distanceSqToCenter(var9, var11, var13);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1889142962) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1889142962) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != (78997832 ^ var101));

                                                   int var127 = 1830326088 ^ var101;
                                                   throw new RuntimeException("double");
                                                }

                                                var101 = 1912310355 ^ var101;
                                                double var148;
                                                if (((var148 = var25 - var19) == 0.0 ? 0 : (var148 < 0.0 ? -1 : 1)) < (1072220997 ^ var101)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -12166615) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -12166615) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != (589724604 ^ var101));

                                                      int var122 = 672577277 ^ var101;
                                                      throw new IllegalAccessException("double");
                                                   }

                                                   var101 = 2110869792 ^ var101;
                                                   var19 = var25;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 298636074) {
                                                      break label549;
                                                   }

                                                   var101 = 172480740 ^ var101;
                                                   var18 = var61;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1139938314) {
                                                      break label472;
                                                   }

                                                   var101 = 343082513 ^ var101;
                                                } else {
                                                   var101 = m3135(var101, 1675988949);
                                                }
                                             }

                                             var23 += 1544373393 ^ var101;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -529914750) {
                                                break label481;
                                             }

                                             label382:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var101)) {
                                                   case 39446746:
                                                      var101 ^= 415705831;
                                                   case 212423249:
                                                      break label382;
                                                   case 1104418960:
                                                      break;
                                                   case 1539074247:
                                                   default:
                                                      break label539;
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var101) != 88634060) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var105) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var101)) {
                                                   case -1083028391:
                                                      var101 = 1459997486 ^ var101;
                                                      break;
                                                   case 643003322:
                                                      var101 = 606203090 ^ var101;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 123475243) {
                                                   break label472;
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var101)) {
                                                      case 197668340:
                                                         var101 ^= 1054302683;
                                                         continue label468;
                                                      case 1039714896:
                                                         break;
                                                      case 1057980130:
                                                      default:
                                                         break label482;
                                                      case 1675826722:
                                                         continue label468;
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
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -651924615) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (359693361 ^ var101)) {
                                 int var139 = 1155212365 ^ var101;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == 384963443
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (232745492 ^ var101)) {
                                    var139 = 1944270146 ^ var101;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == -109242439
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (2146859966 ^ var101)) {
                                       var139 = 1989082445 ^ var101;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == 1139938314
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (1101994191 ^ var101)) {
                                          var139 = 960436682 ^ var101;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == -253407213
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (909561781 ^ var101)) {
                                             var139 = 1576843034 ^ var101;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == 123475243
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (352786894 ^ var101)) {
                                                var139 = 772777017 ^ var101;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == -1274934230
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (1956844384 ^ var101)) {
                                                   var139 = 1285785311 ^ var101;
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
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1503656848) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (1567470427 ^ var101)) {
                              int var146 = 630698264 ^ var101;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == 436050954 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (916143245 ^ var101)) {
                                 var146 = 1929079306 ^ var101;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != -1309784942) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (147173739 ^ var101)) {
                           int var137 = 529536649 ^ var101;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == 579382555 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (1961048480 ^ var101)) {
                              var137 = 813448420 ^ var101;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 298636074) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != (149573379 ^ var101));

                  int var134 = 880167140 ^ var101;
                  throw new RuntimeException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1060168192) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != (1742738975 ^ var101));

               int var136 = 84888210 ^ var101;
               throw new IOException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1079647066) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (1511491189 ^ var101)) {
                  int var131 = 1672481670 ^ var101;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == -1198802318 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (810628752 ^ var101)) {
                     var131 = 1670771538 ^ var101;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == -1848316742 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (621346691 ^ var101)) {
                        var131 = 993392164 ^ var101;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 643003322) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (1082431489 ^ var101)) {
               int var123 = 1836185335 ^ var101;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == -529914750 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (10865998 ^ var101)) {
                  var123 = 259134491 ^ var101;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == 1136794635 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (350347114 ^ var101)) {
                     var123 = 1404074065 ^ var101;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == 1772931435 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) == (696570907 ^ var101)) {
                        var123 = 1493450262 ^ var101;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != 1321320937) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var101) != (1288934206 ^ var101));

      int var135 = 999481583 ^ var101;
      throw new IllegalAccessException("double");
   }

   static {
      f2992[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f2992[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f2992[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f2992[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f2992[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f2992[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f2992[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f2992[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f2992[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f2992[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f2992[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f2992[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f2992[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f2992[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f2992[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var7 = 1771998478;
      int var4 = new Random(4956745497394533917L).nextInt();
      f2989 = -901628600 ^ var4;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1291085939) {
         var7 = 1523057897;
         LinkedHashSet var0 = new LinkedHashSet();
         f2986 = var0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -700438710) {
            f2987 = null;
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1291085939) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (957373164 ^ var7)) {
            int var10000 = 2071486264 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -700438710 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (364019405 ^ var7)) {
               var10000 = 1347708304 ^ var7;
               throw new RuntimeException();
            }
         }
      }
   }

   public static String ozyohambui(byte[] var0, int var1) {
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
         byte[] var27 = f2991;
         int var35 = f2991.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m3128() {
      return new byte[]{
         28,
         64,
         126,
         35,
         34,
         24,
         79,
         20,
         51,
         127,
         70,
         19,
         83,
         127,
         42,
         95,
         8,
         27,
         26,
         23,
         99,
         125,
         95,
         9,
         53,
         13,
         111,
         7,
         18,
         13,
         117,
         124,
         65,
         21,
         61,
         6,
         15,
         66,
         60,
         51,
         80,
         5,
         121,
         87,
         118,
         38,
         30,
         18,
         98,
         105,
         80
      };
   }

   private static byte[] m3129() {
      return new byte[]{
         -45, -117, 71, 69, 19, 95, 122, 76, 10, 60, 119, 66, 106, 42, 27, 30, 61, 12, 35, 89, 82, 38, 102, 74, 4, 74, 90, 16, 43, 88, 68, 45, 120, 71
      };
   }

   private static byte[] m3130() {
      return new byte[]{
         -47,
         -116,
         79,
         86,
         19,
         78,
         120,
         95,
         2,
         56,
         117,
         80,
         98,
         33,
         25,
         17,
         48,
         10,
         41,
         80,
         82,
         36,
         110,
         95,
         2,
         21,
         94,
         81,
         33,
         82,
         68,
         40,
         114,
         79,
         5,
         78,
         60,
         81,
         13,
         96,
         97,
         83,
         78,
         11
      };
   }

   private static byte[] m3131() {
      return new byte[]{-41, -117, 72, 60, 16, 13};
   }

   private static byte[] m3132() {
      return new byte[]{-41, -117, 72, 60, 16, 13};
   }

   private static byte[] m3133() {
      return new byte[]{-41, -117, 72, 57};
   }

   private static byte[] m3134() {
      return new byte[]{
         -43,
         -121,
         76,
         -74,
         16,
         72,
         118,
         123,
         7,
         32,
         126,
         72,
         97,
         57,
         27,
         3,
         48,
         67,
         45,
         70,
         81,
         60,
         109,
         76,
         12,
         80,
         91,
         84,
         42,
         31,
         71,
         55,
         112,
         67,
         5,
         71,
         56,
         8,
         14,
         33,
         98,
         86,
         64,
         10,
         66,
         117,
         38,
         0,
         80,
         58,
         97,
         81,
         120,
         106,
         20,
         -67,
         42,
         27,
         38,
         42
      };
   }

   private static int m3135(int var0, int var1) {
      return var0 ^ var1;
   }
}
