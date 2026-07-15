package a.core.command;

import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Random;
import net.minecraft.client.Minecraft;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C34 extends C256 {
   private static int f176;
   private transient int f177;
   private static String f178 = ByteBuffer.wrap(m154()).asCharBuffer().toString();
   private static String[] f179 = new String[15];

   public C34() {
      String[] var6 = new String[0];
      super("load", "Loads a script or config from the cloud.", ".load <share code>", var6);
      int var9 = 1781761408;
      this.f177 = 1413950296 ^ f176;
      var9 = m155(var9, 580018686);
      int var10000 = 170041383 ^ var9;
   }

   @Override
   public void execute(String[] var1) {
      int var15 = 1488637820;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -975799326) {
         var15 = 833157353;
         int var5 = var1.length;
         byte var3 = 1;
         if (var5 != var3) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1924675767) {
               var15 = 1351747695;
               this.usage();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -2070920326) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -2070920326) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1763029825);

                  throw new RuntimeException("double");
               }

               var15 = 1540921872;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 32764327) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var16) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                     case -557526910:
                        var15 = 1136665240;
                        break;
                     case 1448163282:
                        var15 = 1389534834;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 503387330) {
                  m155(var15, 1926025381);
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 503387330) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (120489355 ^ var15)) {
                  int var10000 = 1668203222 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -2006478359 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1866638027 ^ var15)) {
                     var10000 = 32708795 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1924675767 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1766706235 ^ var15)) {
                        var10000 = 386043564 ^ var15;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         } else {
            var15 = 31232852;
            byte var11 = 0;
            String var4 = var1[var11];
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 249862816) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -557526910) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 2042738890
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 249862816
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1729857835
               );

               throw new IOException("double");
            } else {
               var15 = 273541891;
               C92.runAsync(
                  () -> {
                     int var72;
                     label355: {
                        label352: {
                           label363: {
                              label356: {
                                 label316: {
                                    label315: {
                                       label314: {
                                          var72 = 316301928;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1764551872) {
                                             var72 = 692447544;
                                             String var3x = xdxhfltldg(m144(), var72);
                                             this.sendChatWithPrefix(var3x);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1244613057) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1028362424) {
                                                   }
                                                } while (
                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1692831501
                                                      || mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1244613057
                                                      || mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1394170444
                                                );

                                                throw new IllegalAccessException("double");
                                             }

                                             var72 = 1662756509;
                                             JsonObject var5x = C299.getData(var4);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 417150187) {
                                                break label314;
                                             }

                                             var72 = 972188258;
                                             if (var5x != null) {
                                                var72 = 1734020838;
                                                String var39 = xdxhfltldg(m145(), var72);
                                                String var16x = var5x.get(var39).getAsString();
                                                String var40 = xdxhfltldg(m146(), var72);
                                                String[] var6 = var16x.split(var40);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 987264819) {
                                                   break label315;
                                                }

                                                var72 = 1091400333;
                                                String var41 = xdxhfltldg(m141(), var72);
                                                String var7 = var5x.get(var41).getAsString();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 141268074) {
                                                   break label315;
                                                }

                                                var72 = 514849658;
                                                byte var42 = 1;
                                                String var22x = var6[var42];
                                                String var43 = xdxhfltldg(m151(), var72);
                                                boolean var8 = var22x.equals(var43);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -176170032) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -176170032) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 795732363);

                                                   throw new RuntimeException("double");
                                                }

                                                var72 = 2041385303;
                                                String var44 = xdxhfltldg(m142(), var72);
                                                String var9 = var5x.get(var44).getAsString();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -848786757) {
                                                   break label316;
                                                }

                                                var72 = 1817243413;
                                                if (var8) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 1653045419) {
                                                      var72 = 1603178732;
                                                      StringBuilder var4x = new StringBuilder();
                                                      File var58 = Minecraft.getMinecraft().mcDataDir;
                                                      StringBuilder var50 = var4x.append(var58);
                                                      String var59 = xdxhfltldg(m147(), var72);
                                                      StringBuilder var51 = var50.append(var59);
                                                      StringBuilder var52 = var51.append(var7);
                                                      String var61 = xdxhfltldg(m148(), var72);
                                                      String var54 = var52.append(var61).toString();
                                                      File var28 = new File(var54);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -59472030) {
                                                         break label352;
                                                      }

                                                      var72 = 418999486;
                                                      this.downloadScriptToFile(var28, var9);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -942971408) {
                                                         break label355;
                                                      }

                                                      var72 = 1238731978;
                                                      C359.INSTANCE.getSideGui().getScriptPanel().refresh();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1319921234) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1319921234) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 553414077);

                                                         throw new IOException("double");
                                                      }

                                                      var72 = 1082869225;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 73019210) {
                                                         label258:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                               case 218994680:
                                                                  var72 = 128545303;
                                                                  break label258;
                                                               case 1016248377:
                                                               default:
                                                                  break label352;
                                                               case 1412335981:
                                                                  break;
                                                               case 1645472646:
                                                                  break label258;
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72) != 120511836) {
                                                               throw null;
                                                            }

                                                            throw new RuntimeException();
                                                         } catch (RuntimeException var66) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var72)) {
                                                               case -351707630:
                                                                  var72 = 958779625 ^ var72;
                                                                  break;
                                                               case 1028362424:
                                                                  var72 = 1676511548 ^ var72;
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 573036891) {
                                                            int var82 = 1992766917 ^ var72;
                                                            return;
                                                         }
                                                         break label355;
                                                      }
                                                      break label316;
                                                   }
                                                   break label315;
                                                }

                                                var72 = m155(var72, 1522725801);
                                                C430 var34 = C359.INSTANCE.getConfigManager();
                                                byte var56 = (byte)(915545276 ^ var72);
                                                if (var34.loadConfig(var9, (boolean)var56) != (915545276 ^ var72)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1265572383) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1265572383) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != (415915480 ^ var72));

                                                      int var81 = 1407184532 ^ var72;
                                                      throw new IllegalAccessException("double");
                                                   }

                                                   var72 = 1383652386 ^ var72;
                                                   String var48 = xdxhfltldg(m149(), var72);
                                                   this.sendChatWithPrefix(var48);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 659948787) {
                                                      break label363;
                                                   }

                                                   label284:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                         case 59159000:
                                                            var72 ^= 723921688;
                                                            break label284;
                                                         case 581595777:
                                                            break;
                                                         case 882481238:
                                                         default:
                                                            break label316;
                                                         case 1719736701:
                                                            break label284;
                                                      }
                                                   }

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72) != 178079647) {
                                                         throw null;
                                                      }

                                                      throw new IOException();
                                                   } catch (IOException var65) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var72)) {
                                                         case 26691851:
                                                            var72 ^= 377885328;
                                                            break;
                                                         case 2120703026:
                                                            var72 ^= 964169783;
                                                            break;
                                                         default:
                                                            throw new RuntimeException("Error in hash");
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1247289973) {
                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1247289973) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (2023383693 ^ var72)) {
                                                               int var78 = 2062350692 ^ var72;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1809942672
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (435441342 ^ var72)) {
                                                                  var78 = 262070771 ^ var72;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                         case 100585746:
                                                            int var77 = 1681339743 ^ var72;
                                                            return;
                                                         case 299944498:
                                                            return;
                                                         case 1242325486:
                                                         default:
                                                            break label363;
                                                         case 1284604389:
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                      case 163258686:
                                                         var72 ^= 550734081;
                                                         break label356;
                                                      case 317096842:
                                                         break;
                                                      case 431504977:
                                                         break label356;
                                                      case 1911109086:
                                                      default:
                                                         break label314;
                                                   }
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -812428527) {
                                                break label314;
                                             }

                                             var72 = 1157086588;
                                             String var49 = xdxhfltldg(m143(), var72);
                                             this.sendChatError(var49);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 666758114) {
                                                return;
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1764551872) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1933058381 ^ var72)) {
                                                int var10000x = 812034220 ^ var72;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 666758114
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (707339182 ^ var72)) {
                                                   var10000x = 1663910998 ^ var72;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -812428527) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (31866913 ^ var72)) {
                                             int var95 = 489359246 ^ var72;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 417150187
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1722927897 ^ var72)) {
                                                var95 = 1991266324 ^ var72;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 987264819) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1360905273 ^ var72)) {
                                          int var91 = 1109935139 ^ var72;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 26691851
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1776324963 ^ var72)) {
                                             var91 = 1336437717 ^ var72;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 1653045419
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1753430800 ^ var72)) {
                                                var91 = 777985705 ^ var72;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 141268074
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1255566045 ^ var72)) {
                                                   var91 = 1299626140 ^ var72;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -848786757) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (121862589 ^ var72)) {
                                       int var86 = 794265098 ^ var72;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 73019210
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (729688954 ^ var72)) {
                                          var86 = 623354423 ^ var72;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 2120703026
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1232429696 ^ var72)) {
                                             var86 = 2137458915 ^ var72;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -351707630
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (611377670 ^ var72)) {
                                                var86 = 473275297 ^ var72;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 536417506
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1497432318 ^ var72)) {
                                                   var86 = 694130598 ^ var72;
                                                   throw new RuntimeException();
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              String var47 = xdxhfltldg(m150(), var72);
                              this.sendChatError(var47);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1307791896) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1307791896) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != (1429859409 ^ var72));

                                 int var76 = 1288107758 ^ var72;
                                 throw new IOException("double");
                              }

                              int var75 = 79846227 ^ var72;
                              return;
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 659948787) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != (1667456590 ^ var72));

                           int var80 = 358677150 ^ var72;
                           throw new RuntimeException("double");
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -59472030) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != (951808335 ^ var72));

                        int var85 = 1469142767 ^ var72;
                        throw new IOException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -942971408) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1726809223 ^ var72)) {
                           int var83 = 46277633 ^ var72;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 573036891 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1985067978 ^ var72)) {
                              var83 = 1114429675 ^ var72;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               );
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -2106632168) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1448163282) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 196399043
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -2106632168
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 586346854
                  );

                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -975799326) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 128517165);

         throw new RuntimeException("double");
      }
   }

   public void downloadScriptToFile(File var1, String var2) {
      int var35;
      label127: {
         label122: {
            var35 = 1357407592;
            label104:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -2025641150) {
               var35 = 324383780;

               try {
                  Path var7 = var1.toPath();
                  Charset var5 = StandardCharsets.UTF_8;
                  byte[] var13 = var2.getBytes(var5);
                  OpenOption[] var23 = new OpenOption[0];
                  Files.write(var7, var13, var23);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1699897056) {
                     break label122;
                  }

                  var35 = 966382327;
                  StringBuilder var14 = new StringBuilder();
                  String var24 = xdxhfltldg(m153(), var35);
                  StringBuilder var15 = var14.append(var24);
                  String var26 = var1.getPath();
                  String var17 = var15.append(var26).toString();
                  this.sendChatWithPrefix(var17);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -858875975) {
                     break label127;
                  }
               } catch (IOException var34) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var35)) {
                     case -1699897056:
                        var35 = m155(var35, 1856261946);
                        break;
                     case -858875975:
                        var35 ^= 1147677161;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -275785485) {
                     break label127;
                  }

                  var35 = 405929927 ^ var35;
                  var34.printStackTrace();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 771761867) {
                     var35 ^= 737543148;
                     StringBuilder var18 = new StringBuilder();
                     String var27 = xdxhfltldg(m152(), var35);
                     StringBuilder var19 = var18.append(var27);
                     String var29 = var1.getAbsolutePath();
                     String var21 = var19.append(var29).toString();
                     this.sendChatError(var21);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 1907374506) {
                        int var10000 = 1921107639 ^ var35;
                        return;
                     }
                  }
                  break label104;
               }

               var35 = 243146148;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 1945169184) {
                  var35 = m155(var35, 405286847);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35) != 189208386) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var33) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var35)) {
                        case -1838731552:
                           var35 = 1254585163 ^ var35;
                           break;
                        case -1296985896:
                           var35 = 1323148428 ^ var35;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1000557382) {
                     m155(var35, 1681676053);
                     return;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1000557382) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1452262379 ^ var35)) {
                  int var37 = 1552539117 ^ var35;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 771761867 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (2121929236 ^ var35)) {
                     var37 = 1252502055 ^ var35;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 1945169184 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (255056483 ^ var35)) {
                        var37 = 816239450 ^ var35;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -2025641150 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1229704962 ^ var35)) {
                           var37 = 2139409355 ^ var35;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 1907374506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1701384097 ^ var35)) {
                              var37 = 440365803 ^ var35;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1699897056) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1233852036);

         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -275785485) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1719982749 ^ var35)) {
            int var42 = 246347056 ^ var35;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -858875975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1708078153 ^ var35)) {
               var42 = 1774275714 ^ var35;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f179[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f179[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f179[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f179[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f179[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f179[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f179[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f179[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f179[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f179[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f179[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f179[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f179[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f179[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f179[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(1962653927602411058L).nextInt();
      f176 = -605596504 ^ var3;
   }

   public static String xdxhfltldg(byte[] var0, int var1) {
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
      String var29 = f178;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var91 = StandardCharsets.UTF_16BE;
            return new String(var11, var91);
         }

         byte var85 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var90 = var8[var92];
         byte var87 = (byte)(var85 ^ var90);
         var11[var12] = var87;
         var12++;
      }
   }

   private static byte[] m141() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 0};
   }

   private static byte[] m142() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 4};
   }

   private static byte[] m143() {
      return new byte[]{0, 0, 0, 27, 0, 0, 0, 8};
   }

   private static byte[] m144() {
      return new byte[]{0, 0, 0, 42, 0, 0, 0, 35};
   }

   private static byte[] m145() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 77};
   }

   private static byte[] m146() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 81};
   }

   private static byte[] m147() {
      return new byte[]{0, 0, 0, 18, 0, 0, 0, 82};
   }

   private static byte[] m148() {
      return new byte[]{0, 0, 0, 3, 0, 0, 0, 100};
   }

   private static byte[] m149() {
      return new byte[]{0, 0, 0, 27, 0, 0, 0, 103};
   }

   private static byte[] m150() {
      return new byte[]{0, 0, 0, 44, 0, 0, 0, -126};
   }

   private static byte[] m151() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, -82};
   }

   private static byte[] m152() {
      return new byte[]{0, 0, 0, 29, 0, 0, 0, -78};
   }

   private static byte[] m153() {
      return new byte[]{0, 0, 0, 21, 0, 0, 0, -49};
   }

   private static byte[] m154() {
      return new byte[]{
         49,
         94,
         57,
         80,
         52,
         93,
         48,
         86,
         50,
         82,
         52,
         94,
         51,
         92,
         53,
         74,
         49,
         101,
         53,
         95,
         48,
         93,
         54,
         21,
         56,
         75,
         49,
         89,
         53,
         86,
         48,
         74,
         54,
         80,
         56,
         24,
         49,
         82,
         53,
         88,
         48,
         92,
         54,
         80,
         56,
         24,
         49,
         70,
         53,
         86,
         48,
         75,
         54,
         21,
         56,
         81,
         49,
         95,
         53,
         65,
         48,
         89,
         54,
         89,
         56,
         81,
         49,
         85,
         53,
         22,
         54,
         117,
         50,
         91,
         52,
         86,
         53,
         80,
         52,
         95,
         57,
         92,
         52,
         83,
         55,
         21,
         52,
         71,
         54,
         90,
         50,
         70,
         52,
         94,
         53,
         68,
         52,
         66,
         57,
         18,
         52,
         91,
         55,
         71,
         52,
         20,
         54,
         90,
         50,
         91,
         52,
         89,
         53,
         82,
         52,
         95,
         57,
         85,
         52,
         20,
         55,
         83,
         52,
         70,
         54,
         86,
         50,
         89,
         52,
         23,
         53,
         64,
         52,
         94,
         57,
         87,
         52,
         20,
         55,
         86,
         52,
         88,
         54,
         86,
         50,
         65,
         52,
         83,
         53,
         26,
         52,
         24,
         57,
         28,
         49,
         90,
         51,
         81,
         48,
         70,
         48,
         89,
         49,
         13,
         49,
         25,
         48,
         103,
         49,
         82,
         56,
         89,
         51,
         83,
         49,
         85,
         48,
         90,
         49,
         67,
         56,
         78,
         51,
         29,
         49,
         101,
         48,
         80,
         49,
         69,
         56,
         94,
         51,
         66,
         49,
         66,
         48,
         64,
         49,
         24,
         49,
         24,
         48,
         89,
         49,
         68,
         49,
         117,
         57,
         92,
         49,
         94,
         54,
         85,
         51,
         93,
         49,
         81,
         57,
         19,
         49,
         92,
         54,
         92,
         51,
         85,
         49,
         82,
         57,
         86,
         49,
         84,
         54,
         19,
         51,
         71,
         49,
         67,
         57,
         80,
         49,
         83,
         54,
         86,
         51,
         71,
         49,
         69,
         57,
         85,
         49,
         69,
         54,
         95,
         51,
         88,
         49,
         79,
         57,
         18,
         51,
         99,
         51,
         91,
         57,
         83,
         57,
         18,
         53,
         92,
         55,
         93,
         51,
         85,
         54,
         80,
         50,
         91,
         51,
         82,
         51,
         19,
         57,
         85,
         57,
         93,
         53,
         93,
         55,
         85,
         51,
         80,
         54,
         94,
         50,
         21,
         51,
         83,
         51,
         90,
         57,
         82,
         57,
         18,
         53,
         93,
         55,
         92,
         51,
         77,
         54,
         25,
         50,
         89,
         51,
         88,
         51,
         82,
         57,
         82,
         57,
         18,
         53,
         64,
         55,
         70,
         51,
         90,
         54,
         90,
         50,
         80,
         51,
         68,
         51,
         64,
         57,
         80,
         57,
         71,
         53,
         95,
         55,
         95,
         51,
         64,
         54,
         24,
         53,
         69,
         52,
         74,
         52,
         76,
         54,
         80,
         49,
         112,
         49,
         93,
         49,
         67,
         51,
         90,
         51,
         83,
         49,
         19,
         49,
         92,
         49,
         89,
         51,
         66,
         51,
         23,
         49,
         87,
         49,
         93,
         49,
         65,
         51,
         88,
         51,
         91,
         49,
         92,
         49,
         83,
         49,
         82,
         51,
         22,
         51,
         68,
         49,
         80,
         49,
         64,
         49,
         95,
         51,
         70,
         51,
         67,
         49,
         19,
         49,
         70,
         49,
         89,
         51,
         22,
         57,
         101,
         54,
         80,
         56,
         64,
         51,
         91,
         55,
         73,
         54,
         66,
         51,
         24,
         50,
         87,
         50,
         88,
         57,
         65,
         54,
         93,
         56,
         94,
         51,
         93,
         55,
         88,
         54,
         82,
         51,
         93,
         50,
         87,
         50,
         23,
         57,
         66,
         54,
         92,
         56,
         18
      };
   }

   private static int m155(int var0, int var1) {
      return var0 ^ var1;
   }
}
