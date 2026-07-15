package a.core.command;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.logging.log4j.Logger;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C293 extends C256 {
   private static final Gson f1725;
   private static final File f1726;
   public static final List<String> friends;
   private static int f1727;
   private transient int f1728;
   private static byte[] f1729 = m1522();
   private static String[] f1730 = new String[15];

   public C293() {
      String[] var9 = new String[]{"f"};
      super("friend", "Manage friends", ".f [add/remove] [username]", var9);
      int var12 = 937581042;
      this.f1728 = 1437885104 ^ f1727;
      var12 = m1541(var12, 765576553);
      var12 = 1141386415 ^ var12;
      this.m1517();
      int var10000 = 1629968904 ^ var12;
   }

   @Override
   public void execute(String[] var1) {
      int var94 = 1414595699;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -1568136294) {
         var94 = 945859679;
         byte var5 = 0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -1023057159) {
            label817: {
               label828: {
                  label751: {
                     label829: {
                        label820: {
                           label821: {
                              label746: {
                                 label745: {
                                    label822: {
                                       label743: {
                                          label742: {
                                             label741: {
                                                label740: {
                                                   label739: {
                                                      label738: {
                                                         label771: {
                                                            var94 = 2056412073;
                                                            if (var1.length == 0) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -728572597) {
                                                                  break label745;
                                                               }

                                                               var94 = 1795821092;
                                                               StringBuilder var11 = new StringBuilder();
                                                               String var66 = idoxmfjwlo(m1527(), var94);
                                                               StringBuilder var12 = var11.append(var66);
                                                               int var68 = friends.size();
                                                               StringBuilder var13 = var12.append(var68);
                                                               String var69 = idoxmfjwlo(m1528(), var94);
                                                               C129.print(var13.append(var69).toString());
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1481666851) {
                                                                  break label738;
                                                               }

                                                               var94 = 1610643672;
                                                               if (friends.isEmpty()) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 247491) {
                                                                     break label822;
                                                                  }

                                                                  var94 = 659727905;
                                                                  boolean var24 = false;
                                                                  String var74 = idoxmfjwlo(m1531(), var94);
                                                                  C129.print(var24, var74);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 982855945) {
                                                                     break label745;
                                                                  }

                                                                  var94 = 2055107943;

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94) != 223705353) {
                                                                        throw null;
                                                                     }

                                                                     throw new RuntimeException();
                                                                  } catch (RuntimeException var95) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var94)) {
                                                                        case -739005637:
                                                                           var94 = 749050683;
                                                                           break;
                                                                        case 1934387696:
                                                                           var94 = 1488085858;
                                                                           break;
                                                                        default:
                                                                           throw new RuntimeException("Error in hash");
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1697438169) {
                                                                     break label743;
                                                                  }

                                                                  label626:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                        case 109113447:
                                                                           var94 ^= 1302604258;
                                                                           break label626;
                                                                        case 1764746339:
                                                                           break;
                                                                        case 2057306930:
                                                                        default:
                                                                           break label829;
                                                                        case 2102065312:
                                                                           break label626;
                                                                     }
                                                                  }
                                                               } else {
                                                                  label640:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                        case 167807522:
                                                                           var94 = 1984705210;
                                                                        case 807131066:
                                                                           break label640;
                                                                        case 1165838236:
                                                                        default:
                                                                           break label828;
                                                                        case 2036965425:
                                                                     }
                                                                  }

                                                                  List var18 = friends;
                                                                  Consumer var70 = var0 -> {
                                                                     int var10 = 1096219184;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 179818882) {
                                                                        var10 = 62082627;
                                                                        boolean var1x = false;
                                                                        StringBuilder var2 = new StringBuilder();
                                                                        String var6x = idoxmfjwlo(m1525(), var10);
                                                                        StringBuilder var3x = var2.append(var6x);
                                                                        String var5x = var3x.append(var0).toString();
                                                                        C129.print(var1x, var5x);
                                                                     } else {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 179818882) {
                                                                           }
                                                                        } while (
                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1319270242
                                                                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 496661016
                                                                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1967051624
                                                                        );

                                                                        throw new RuntimeException();
                                                                     }
                                                                  };
                                                                  var18.forEach(var70);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1302227501) {
                                                                     break label742;
                                                                  }

                                                                  var94 = m1541(var94, 1661937412);

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94) != 154267491) {
                                                                        throw null;
                                                                     }

                                                                     throw new IOException();
                                                                  } catch (IOException var96) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var94)) {
                                                                        case -1441223184:
                                                                           var94 = 2007479682 ^ var94;
                                                                           break;
                                                                        case 1453272282:
                                                                           var94 = m1541(var94, 674710951);
                                                                           break;
                                                                        default:
                                                                           throw new IOException("Error in hash");
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 388301283) {
                                                                     break label817;
                                                                  }

                                                                  label633:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                        case 261788816:
                                                                           var94 ^= 65344229;
                                                                        case 343476246:
                                                                           break label633;
                                                                        case 1035810297:
                                                                           break;
                                                                        case 1376664459:
                                                                        default:
                                                                           break label740;
                                                                     }
                                                                  }
                                                               }
                                                            } else {
                                                               var94 = 925056669;
                                                               int var26 = var1.length;
                                                               byte var75 = 2;
                                                               if (var26 >= var75) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1189481239) {
                                                                     break label740;
                                                                  }

                                                                  var94 = 559855920;
                                                                  String var28 = idoxmfjwlo(m1532(), var94);
                                                                  byte var3 = 1;
                                                                  int var91 = var1.length;
                                                                  CharSequence[] var78 = Arrays.copyOfRange(var1, var3, var91);
                                                                  String var6 = String.join(var28, var78);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 183880065) {
                                                                     break label741;
                                                                  }

                                                                  byte var8;
                                                                  label776: {
                                                                     var94 = 1185533430;
                                                                     byte var79 = 0;
                                                                     String var7 = var1[var79].toLowerCase();
                                                                     var8 = -1;
                                                                     int var35 = var7.hashCode();
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35 ^ var94)) {
                                                                        case 81312111:
                                                                           var94 = m1541(var94, 130931635);
                                                                           String var90 = idoxmfjwlo(m1535(), var94);
                                                                           if (var7.equals(var90) != (1097078341 ^ var94)) {
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 186692138) {
                                                                                 break label738;
                                                                              }

                                                                              var94 ^= 2115430713;
                                                                              var8 = (byte)(1064501117 ^ var94);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -73925663) {
                                                                                 break label829;
                                                                              }

                                                                              var94 ^= 14701870;
                                                                           } else {
                                                                              var94 ^= 2130099223;
                                                                           }
                                                                           break label776;
                                                                        case 149330416:
                                                                           var94 = m1541(var94, 445202019);
                                                                           String var80 = idoxmfjwlo(m1529(), var94);
                                                                           if (var7.equals(var80) != (1545663381 ^ var94)) {
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -519594838) {
                                                                                 break label738;
                                                                              }

                                                                              var94 ^= 465061912;
                                                                              var8 = (byte)(1201191821 ^ var94);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1019599978) {
                                                                                 break label751;
                                                                              }

                                                                              var94 = m1541(var94, 1113944050);

                                                                              try {
                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94) != 94237386) {
                                                                                    throw null;
                                                                                 }

                                                                                 throw new RuntimeException();
                                                                              } catch (RuntimeException var102) {
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var94)) {
                                                                                    case -1418725766:
                                                                                       var94 = 1702433211 ^ var94;
                                                                                       break;
                                                                                    case 804168696:
                                                                                       var94 = 904477451 ^ var94;
                                                                                       break;
                                                                                    default:
                                                                                       throw new IOException("Error in hash");
                                                                                 }
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -2136507487) {
                                                                                 break label751;
                                                                              }

                                                                              var94 ^= 260457766;
                                                                              break label776;
                                                                           }

                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                                 case 2998333:
                                                                                 default:
                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 894332850) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (591349162 ^ var94)) {
                                                                                          int var10000 = 1393557756 ^ var94;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -739005637
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (738978394 ^ var94)
                                                                                             )
                                                                                           {
                                                                                             var10000 = 1376684187 ^ var94;
                                                                                             throw new RuntimeException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 case 41913296:
                                                                                    var94 ^= 1672632775;
                                                                                    break label776;
                                                                                 case 387518646:
                                                                                    break;
                                                                                 case 1484215564:
                                                                                    break label776;
                                                                              }
                                                                           }
                                                                     }

                                                                     label730:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                           case 149469605:
                                                                              var94 = 1066576466;
                                                                              break label730;
                                                                           case 216724373:
                                                                              break;
                                                                           case 1311686143:
                                                                           default:
                                                                              break label738;
                                                                           case 1362171047:
                                                                              break label730;
                                                                        }
                                                                     }
                                                                  }

                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8 ^ var94)) {
                                                                     case 187438482:
                                                                        label707:
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                              case 187438700:
                                                                                 var94 ^= 1041484658;
                                                                                 break label707;
                                                                              case 817101734:
                                                                              default:
                                                                                 break label822;
                                                                              case 1743307044:
                                                                                 break;
                                                                              case 2018934549:
                                                                                 break label707;
                                                                           }
                                                                        }

                                                                        if (isFriend(var6) != (25256224 ^ var94)) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 202049792) {
                                                                              break label745;
                                                                           }

                                                                           var94 ^= 545973161;
                                                                           List var45 = friends;
                                                                           Predicate var82 = var1x -> {
                                                                              int var7x = 1852921838;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == 1938472819) {
                                                                                 return var1x.equalsIgnoreCase(var6);
                                                                              } else {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1116589322) {
                                                                                    }
                                                                                 } while (
                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1793299207
                                                                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1938472819
                                                                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 232535519
                                                                                 );

                                                                                 throw new IllegalAccessException();
                                                                              }
                                                                           };
                                                                           var45.removeIf(var82);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 140252233) {
                                                                              break label745;
                                                                           }

                                                                           var94 = 1907913674 ^ var94;
                                                                           StringBuilder var47 = new StringBuilder();
                                                                           String var83 = idoxmfjwlo(m1537(), var94);
                                                                           StringBuilder var48 = var47.append(var83);
                                                                           StringBuilder var49 = var48.append(var6);
                                                                           String var85 = idoxmfjwlo(m1538(), var94);
                                                                           C129.print(var49.append(var85).toString());
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -2053141990) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -2053141990) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != (1211800266 ^ var94));

                                                                              int var129 = 814793414 ^ var94;
                                                                              throw new IllegalAccessException("double");
                                                                           }

                                                                           var94 = m1541(var94, 1309166481);

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94) != 193701709) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IllegalAccessException();
                                                                           } catch (IllegalAccessException var101) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var94)) {
                                                                                 case -170010992:
                                                                                    var94 = 977093249 ^ var94;
                                                                                    break;
                                                                                 case 1774947624:
                                                                                    var94 = 700418550 ^ var94;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IOException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 607634073) {
                                                                              break label771;
                                                                           }

                                                                           label698:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                                 case 113616294:
                                                                                    var94 ^= 934273256;
                                                                                    break label698;
                                                                                 case 816914782:
                                                                                    break;
                                                                                 case 887277701:
                                                                                    break label698;
                                                                                 case 1275586511:
                                                                                 default:
                                                                                    break label821;
                                                                              }
                                                                           }
                                                                        } else {
                                                                           label691:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                                 case 23677583:
                                                                                    var94 ^= 66339098;
                                                                                 case 282380686:
                                                                                    break label691;
                                                                                 case 322724542:
                                                                                    break;
                                                                                 case 1332233163:
                                                                                 default:
                                                                                    break label739;
                                                                              }
                                                                           }

                                                                           C129.print(idoxmfjwlo(m1526(), var94));
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 329843152) {
                                                                              break label745;
                                                                           }

                                                                           var94 ^= 291256449;
                                                                        }

                                                                        save();
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1723284008) {
                                                                           break label746;
                                                                        }

                                                                        var94 ^= 10563444;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1673413000) {
                                                                           break label821;
                                                                        }

                                                                        var94 = 140934437 ^ var94;

                                                                        try {
                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94) != 102607563) {
                                                                              throw null;
                                                                           }

                                                                           throw new IllegalAccessException();
                                                                        } catch (IllegalAccessException var100) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var94)) {
                                                                              case -2035217462:
                                                                                 var94 = 1012980070 ^ var94;
                                                                                 break;
                                                                              case -546154672:
                                                                                 var94 = 2002301685 ^ var94;
                                                                                 break;
                                                                              default:
                                                                                 throw new IOException("Error in hash");
                                                                           }
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1706541307) {
                                                                           break label771;
                                                                        }

                                                                        var94 ^= 1825271255;
                                                                        break;
                                                                     case 187438700:
                                                                        label682:
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                              case 94848289:
                                                                              default:
                                                                                 break label741;
                                                                              case 187438700:
                                                                                 var94 ^= 1462603710;
                                                                                 break label682;
                                                                              case 384596475:
                                                                                 break;
                                                                              case 413390398:
                                                                                 break label682;
                                                                           }
                                                                        }

                                                                        if (isFriend(var6) != (1757357548 ^ var94)) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1173958499) {
                                                                              break label820;
                                                                           }

                                                                           var94 ^= 621486223;
                                                                           C129.print(idoxmfjwlo(m1530(), var94));
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1839213338) {
                                                                              break label745;
                                                                           }

                                                                           var94 = m1541(var94, 869175953);

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94) != 84801566) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IllegalAccessException();
                                                                           } catch (IllegalAccessException var99) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var94)) {
                                                                                 case -1128377887:
                                                                                    var94 = m1541(var94, 723234155);
                                                                                    break;
                                                                                 case -204161133:
                                                                                    var94 = 1660350629 ^ var94;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IOException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -463258952) {
                                                                              break label751;
                                                                           }

                                                                           label673:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                                 case 122688692:
                                                                                    var94 ^= 1903890672;
                                                                                    break label673;
                                                                                 case 825878786:
                                                                                    break;
                                                                                 case 850628831:
                                                                                    break label673;
                                                                                 case 1731492671:
                                                                                 default:
                                                                                    break label817;
                                                                              }
                                                                           }
                                                                        } else {
                                                                           var94 = 2001482355 ^ var94;
                                                                           List var56 = friends;
                                                                           var56.add(var6);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -6767368) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -6767368) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != (33527826 ^ var94));

                                                                              int var125 = 645502813 ^ var94;
                                                                              throw new RuntimeException("double");
                                                                           }

                                                                           var94 = 1458087946 ^ var94;
                                                                           StringBuilder var58 = new StringBuilder();
                                                                           String var87 = idoxmfjwlo(m1533(), var94);
                                                                           StringBuilder var59 = var58.append(var87);
                                                                           StringBuilder var60 = var59.append(var6);
                                                                           String var89 = idoxmfjwlo(m1534(), var94);
                                                                           C129.print(var60.append(var89).toString());
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1222507690) {
                                                                              break label745;
                                                                           }

                                                                           var94 ^= 619497522;
                                                                        }

                                                                        save();
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1874574651) {
                                                                           break label738;
                                                                        }

                                                                        var94 ^= 514319236;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1702584037) {
                                                                           break label741;
                                                                        }

                                                                        label665:
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                              case 258763859:
                                                                                 var94 ^= 1801473730;
                                                                                 break label665;
                                                                              case 1745271750:
                                                                                 break;
                                                                              case 1910979866:
                                                                              default:
                                                                                 break label820;
                                                                              case 1926197472:
                                                                                 break label665;
                                                                           }
                                                                        }

                                                                        try {
                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94) != 249475107) {
                                                                              throw null;
                                                                           }

                                                                           throw new IOException();
                                                                        } catch (IOException var98) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var94)) {
                                                                              case -1394098216:
                                                                                 var94 ^= 915051341;
                                                                                 break;
                                                                              case -1048127736:
                                                                                 var94 ^= 992394839;
                                                                                 break;
                                                                              default:
                                                                                 throw new IOException("Error in hash");
                                                                           }
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 414393777) {
                                                                           break label828;
                                                                        }

                                                                        var94 ^= 594276734;
                                                                        break;
                                                                     default:
                                                                        var94 = m1541(var94, 1668384096);
                                                                        var5 = (byte)(1558392627 ^ var94);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -417760878) {
                                                                           break label741;
                                                                        }

                                                                        var94 ^= 1553906426;
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 65842752) {
                                                                     break label742;
                                                                  }

                                                                  label656:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                        case 7715862:
                                                                           var94 ^= 430217808;
                                                                        case 550400216:
                                                                           break label656;
                                                                        case 1100580717:
                                                                           break;
                                                                        case 1365965787:
                                                                        default:
                                                                           break label743;
                                                                     }
                                                                  }

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94) != 34904047) {
                                                                        throw null;
                                                                     }

                                                                     throw new IOException();
                                                                  } catch (IOException var97) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var94)) {
                                                                        case -825721664:
                                                                           var94 ^= 1671195866;
                                                                           break;
                                                                        case 1784418282:
                                                                           var94 ^= 923722431;
                                                                           break;
                                                                        default:
                                                                           throw new RuntimeException("Error in hash");
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -768927213) {
                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1934387696) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1608750768 ^ var94)) {
                                                                              int var131 = 1317071351 ^ var94;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -768927213
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1476000833 ^ var94)) {
                                                                                 var131 = 397897566 ^ var94;
                                                                                 throw new IllegalAccessException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  label649:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var94)) {
                                                                        case 216402442:
                                                                           var94 ^= 457494939;
                                                                           break label649;
                                                                        case 998906804:
                                                                        default:
                                                                           break label746;
                                                                        case 1278774670:
                                                                           break;
                                                                        case 2020240492:
                                                                           break label649;
                                                                     }
                                                                  }
                                                               } else {
                                                                  var94 = 2054612567;
                                                                  var5 = 1;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -742968645) {
                                                                     break label771;
                                                                  }

                                                                  var94 = 1627501273;
                                                               }
                                                            }

                                                            if (var5 == (1627501273 ^ var94)) {
                                                               m1541(var94, 35484549);
                                                               return;
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 135108299) {
                                                               var94 ^= 603842263;
                                                               StringBuilder var20 = new StringBuilder();
                                                               String var71 = idoxmfjwlo(m1536(), var94);
                                                               StringBuilder var21 = var20.append(var71);
                                                               String var73 = this.getUsage();
                                                               C129.print(var21.append(var73).toString());
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 400728178) {
                                                                  int var157 = 568366418 ^ var94;
                                                                  return;
                                                               }
                                                               break label739;
                                                            }
                                                            break label738;
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 607634073) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (616465707 ^ var94)) {
                                                               int var158 = 1586856627 ^ var94;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -742968645
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (386392198 ^ var94)) {
                                                                  var158 = 376564803 ^ var94;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 1706541307
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (38003423 ^ var94)) {
                                                                     var158 = 1048665445 ^ var94;
                                                                     throw new RuntimeException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1874574651) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1521618080 ^ var94)) {
                                                            int var150 = 21957234 ^ var94;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 186692138
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1723466046 ^ var94)) {
                                                               var150 = 329535074 ^ var94;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -519594838
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1197143381 ^ var94)) {
                                                                  var150 = 174560461 ^ var94;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 1481666851
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (94693258 ^ var94)) {
                                                                     var150 = 1634119954 ^ var94;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 135108299
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1103811579 ^ var94)) {
                                                                        var150 = 1440975360 ^ var94;
                                                                        throw new RuntimeException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 400728178) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1147231448 ^ var94)) {
                                                         int var155 = 313629099 ^ var94;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -2035217462
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (2087502910 ^ var94)) {
                                                            var155 = 271344193 ^ var94;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1453272282) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1668617944 ^ var94)) {
                                                      int var148 = 1313528290 ^ var94;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -1189481239
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1956589327 ^ var94)) {
                                                         var148 = 876183197 ^ var94;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1702584037) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1451308141 ^ var94)) {
                                                   int var145 = 249783368 ^ var94;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -417760878
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1736578526 ^ var94)) {
                                                      var145 = 1067997287 ^ var94;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 183880065
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1925948037 ^ var94)) {
                                                         var145 = 54739711 ^ var94;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 65842752) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1909314076 ^ var94)) {
                                                int var133 = 1642723110 ^ var94;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -1302227501
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1638744349 ^ var94)) {
                                                   var133 = 2041040750 ^ var94;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 417729251
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1568902851 ^ var94)) {
                                                      var133 = 1557591484 ^ var94;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1697438169) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != (1356778629 ^ var94));

                                       int var130 = 2113942446 ^ var94;
                                       throw new RuntimeException("double");
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 247491) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (2144856898 ^ var94)) {
                                          int var126 = 1617165594 ^ var94;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -204161133
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (896888857 ^ var94)) {
                                             var126 = 1507762555 ^ var94;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -1418725766
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1488290433 ^ var94)) {
                                                var126 = 1571160149 ^ var94;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1222507690) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (602536353 ^ var94)) {
                                       int var138 = 1963162752 ^ var94;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 982855945
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (487628410 ^ var94)) {
                                          var138 = 211819041 ^ var94;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 1839213338
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (601821422 ^ var94)) {
                                             var138 = 247374639 ^ var94;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -728572597
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (809317028 ^ var94)) {
                                                var138 = 649377852 ^ var94;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 329843152
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (687962279 ^ var94)) {
                                                   var138 = 928079995 ^ var94;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 202049792
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (781482805 ^ var94)) {
                                                      var138 = 898909770 ^ var94;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 140252233
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (11072967 ^ var94)) {
                                                         var138 = 1271156000 ^ var94;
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
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1723284008) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != (1396373117 ^ var94));

                              int var137 = 1427446206 ^ var94;
                              throw new RuntimeException("double");
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1673413000) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != (314918576 ^ var94));

                           int var136 = 724958617 ^ var94;
                           throw new IllegalAccessException("double");
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1173958499) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != (342292276 ^ var94));

                        int var123 = 1552995524 ^ var94;
                        throw new IllegalAccessException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 1774947624) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (454629905 ^ var94)) {
                           int var114 = 336386564 ^ var94;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -73925663 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1724527056 ^ var94)) {
                              var114 = 19634343 ^ var94;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -463258952) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (552636833 ^ var94)) {
                        int var119 = 1913816104 ^ var94;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -2136507487 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1359998307 ^ var94)) {
                           var119 = 1099998375 ^ var94;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 1019599978 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1804651868 ^ var94)) {
                              var119 = 309649288 ^ var94;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -1128377887 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1672423698 ^ var94)) {
                                 var119 = 2021154354 ^ var94;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 414393777) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != (2027726413 ^ var94));

               int var124 = 131087490 ^ var94;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 804168696) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (411489878 ^ var94)) {
                  int var116 = 1220547102 ^ var94;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == 388301283 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (374579620 ^ var94)) {
                     var116 = 284086279 ^ var94;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == -825721664 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) == (1679111144 ^ var94)) {
                        var116 = 250613316 ^ var94;
                        throw new IOException("double");
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1023057159) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 337998119);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != -1568136294) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var94) != 513260687);

         throw new IOException("double");
      }
   }

   private void m1517() {
      int var30 = 14297008;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 114376064) {
         label165: {
            var30 = 1124535330;
            if (!f1726.exists()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 406348050) {
                  break label165;
               }

               var30 = 1848315096;
               save();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1901618883) {
                  break label165;
               }

               var30 = 1916964082;
            } else {
               var30 = m1541(var30, 826638544);
            }

            label166: {
               label155: {
                  try {
                     Gson var7 = f1725;
                     byte[] var26 = Files.readAllBytes(f1726.toPath());
                     String var2 = new String(var26);
                     JsonObject var4 = (JsonObject)var7.fromJson(var2, JsonObject.class);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1844156525) {
                        break label155;
                     }

                     var30 ^= 1792000533;
                     String var15 = idoxmfjwlo(m1540(), var30);
                     JsonArray var12 = var4.get(var15).getAsJsonArray();
                     Consumer var16 = var0 -> {
                        int var7x = 1798099015;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == 1499890235) {
                           List var1 = friends;
                           String var4x = var0.getAsString();
                           var1.add(var4x);
                        } else {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1499890235) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1770764824
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 688181473
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 83875707
                           );

                           throw new IOException();
                        }
                     };
                     var12.forEach(var16);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -999655624) {
                        break label166;
                     }
                  } catch (Exception var32) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                        case -1844156525:
                           var30 = 1169837277 ^ var30;
                           break;
                        case -999655624:
                           var30 = 796233416 ^ var30;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1077542535) {
                        var30 ^= 252389503;
                        Logger var14 = C359.LOGGER;
                        StringBuilder var17 = new StringBuilder();
                        String var22 = idoxmfjwlo(m1539(), var30);
                        StringBuilder var18 = var17.append(var22);
                        File var23 = f1726;
                        String var20 = var18.append(var23).toString();
                        var14.error(var20, var32);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -945864063) {
                           int var10000 = 123424168 ^ var30;
                           return;
                        }
                     }
                     break label165;
                  }

                  var30 = 2080024571 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 465520867) {
                     var30 = 1719062217 ^ var30;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30) != 78712918) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var31) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                           case 671694504:
                              var30 = 507386978 ^ var30;
                              break;
                           case 1624120176:
                              var30 = m1541(var30, 388430041);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -637936200) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -637936200) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1098548791 ^ var30)) {
                                 int var45 = 242116096 ^ var30;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 671694504 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (898048295 ^ var30)) {
                                    var45 = 48633085 ^ var30;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        int var44 = 613916239 ^ var30;
                        return;
                     }
                  }
                  break label165;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1844156525) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (1771046364 ^ var30));

               int var48 = 851051650 ^ var30;
               throw new IOException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -999655624) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (491500267 ^ var30));

            int var47 = 413463893 ^ var30;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1077542535) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (859914652 ^ var30)) {
               int var37 = 118682348 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1901618883 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1780068457 ^ var30)) {
                  var37 = 1208920622 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -45797439 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (269309715 ^ var30)) {
                     var37 = 131578681 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 465520867 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (853092687 ^ var30)) {
                        var37 = 990833216 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -945864063 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (12039366 ^ var30)) {
                           var37 = 396484241 ^ var30;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 406348050 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1455681704 ^ var30)) {
                              var37 = 1438253206 ^ var30;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1624120176 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1869253435 ^ var30)) {
                                 var37 = 1657350336 ^ var30;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 114376064) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1402814724);

         throw new IOException("double");
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public static boolean save() {
      int var22 = 1901142787;

      byte var13;
      label182: {
         IOException var10000;
         label163: {
            label162: {
               label161: {
                  label160: {
                     label159: {
                        label183: {
                           label184: {
                              label185: {
                                 label155: {
                                    label154: {
                                       label153: {
                                          label152: {
                                             label151: {
                                                try {
                                                   if (f1726.exists()) {
                                                      break label151;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1970726885) {
                                                      break label154;
                                                   }

                                                   var22 = 478037516;
                                                   if (f1726.getParentFile().mkdirs()) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -470667168) {
                                                         break label185;
                                                      }

                                                      var22 = 1195549045;
                                                      f1726.createNewFile();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 974457770) {
                                                         break label184;
                                                      }
                                                      break label152;
                                                   }
                                                } catch (IOException var24) {
                                                   var10000 = var24;
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                                                      case -1970726885:
                                                         break label160;
                                                      case -470667168:
                                                         break label183;
                                                      case -141748909:
                                                         break label162;
                                                      case 974457770:
                                                         break label159;
                                                      case 1717440240:
                                                         break label161;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                                      case 120896457:
                                                         var22 = 2129765034;
                                                         break label153;
                                                      case 509094578:
                                                      default:
                                                         break label185;
                                                      case 1132740981:
                                                         break label153;
                                                      case 1541605762:
                                                   }
                                                }
                                             }

                                             var22 = 2129765034;
                                             break label153;
                                          }

                                          var22 = 2129765034;
                                       }

                                       try {
                                          Path var11 = f1726.toPath();
                                          String var1 = m1518();
                                          Charset var2 = StandardCharsets.UTF_8;
                                          byte[] var17 = var1.getBytes(var2);
                                          OpenOption[] var19 = new OpenOption[(byte)(2129765034 ^ var22)];
                                          Files.write(var11, var17, var19);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -141748909) {
                                             var22 ^= 1916429172;
                                             var13 = (byte)(214680031 ^ var22);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1717440240) {
                                                break label182;
                                             }
                                             break label155;
                                          }
                                       } catch (IOException var23) {
                                          var10000 = var23;
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                                             case -1970726885:
                                                break label160;
                                             case -470667168:
                                                break label183;
                                             case -141748909:
                                                break label162;
                                             case 974457770:
                                                break label159;
                                             case 1717440240:
                                                break label161;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -141748909) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1447958052 ^ var22)) {
                                          int var33 = 1345146731 ^ var22;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1970726885
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (21353398 ^ var22)) {
                                             int var34 = 531047012 ^ var22;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1717440240) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1223987574 ^ var22));

                                 int var35 = 272194473 ^ var22;
                                 throw new IOException("double");
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -470667168) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1779286498);

                              throw new IOException("double");
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 974457770) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 511179821);

                           throw new IOException("double");
                        }

                        var22 = 1430420182 ^ var22;
                        break label163;
                     }

                     var22 = 243178927 ^ var22;
                     break label163;
                  }

                  var22 = 946675673 ^ var22;
                  break label163;
               }

               var22 = m1541(var22, 1173880068);
               break label163;
            }

            var22 = 936222320 ^ var22;
         }

         IOException var3 = var10000;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1239541458) {
            var22 = 761490919 ^ var22;
            var3.printStackTrace();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 586844651) {
               var22 = 1259343391 ^ var22;
               return (boolean)((byte)(793730850 ^ var22));
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 492211339) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1521800633 ^ var22)) {
                  int var30 = 1787060135 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 2054879505 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (235130603 ^ var22)) {
                     int var31 = 1487502561 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 586844651 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1660297036 ^ var22)) {
                        int var32 = 1043828620 ^ var22;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1239541458) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1089532600 ^ var22));

         int var29 = 1472546835 ^ var22;
         throw new IOException("double");
      }

      var22 = 1868632143 ^ var22;
      return (boolean)var13;
   }

   private static String m1518() {
      int var16 = 123052028;
      JsonObject var0 = new JsonObject();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 984416224) {
         var16 = 1892386509;
         JsonArray var3 = new JsonArray();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -2040777109) {
            var16 = 596614956;
            List var4 = friends;
            Consumer var9 = var3::add;
            var4.forEach(var9);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 477952353) {
               var16 = 812032034;
               String var10 = idoxmfjwlo(m1524(), var16);
               var0.add(var10, var3);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -2093678319) {
                  Gson var6 = f1725;
                  return var6.toJson(var0);
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1062907088) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1238286702 ^ var16)) {
               int var10000 = 1306664102 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -2093678319 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1084710506 ^ var16)) {
                  var10000 = 583182673 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 477952353 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1595231069 ^ var16)) {
                     var10000 = 2102106987 ^ var16;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -2040777109 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1777941255 ^ var16)) {
                        var10000 = 293507657 ^ var16;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 984416224) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 11926546);

         throw new IllegalAccessException("double");
      }
   }

   public static boolean isFriend(String var0) {
      int var11 = 289414730;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1979649456) {
         var11 = 343868326;
         if (var0 != null) {
            m1541(var11, 1523866452);
            Stream var4 = friends.stream();
            Predicate var7 = var0::equalsIgnoreCase;
            return var4.anyMatch(var7);
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1544020688) {
            return false;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -290838311) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1665068431 ^ var11)) {
            int var10000 = 1267912177 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1544020688 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1968412659 ^ var11)) {
               var10000 = 1943082103 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1968883602 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (258108688 ^ var11)) {
                  var10000 = 988771998 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1979649456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (487701226 ^ var11)) {
                     var10000 = 198213127 ^ var11;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   static {
      f1730[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1730[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1730[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1730[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1730[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1730[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1730[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1730[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1730[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1730[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1730[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1730[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1730[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1730[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1730[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var13 = 1245635651;
      int var10 = new Random(-7832948765025734614L).nextInt();
      f1727 = 1544779860 ^ var10;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1375150618) {
         var13 = 1006045421;
         GsonBuilder var0 = new GsonBuilder();
         f1725 = var0.excludeFieldsWithoutExposeAnnotation().setPrettyPrinting().create();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -541571223) {
            var13 = 69675280;
            File var1 = C359.DIRECTORY;
            String var2 = idoxmfjwlo(m1523(), var13);
            File var6 = new File(var1, var2);
            f1726 = var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 557402240) {
               ArrayList var7 = new ArrayList();
               friends = var7;
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 557402240) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (282766557 ^ var13)) {
            int var10000 = 1959413413 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -541571223 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1865867568 ^ var13)) {
               var10000 = 142762894 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 875924739 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1448335760 ^ var13)) {
                  var10000 = 1703596426 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1375150618 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (2103478617 ^ var13)) {
                     var10000 = 2042118693 ^ var13;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public static String idoxmfjwlo(byte[] var0, int var1) {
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
         byte[] var27 = f1729;
         int var35 = f1729.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m1522() {
      return new byte[]{23, 127, 19, 35, 66, 105, 35, 34, 99, 125, 13, 96, 124, 70, 84, 2, 110, 69, 91, 62, 62, 14, 25, 9, 50, 75, 53};
   }

   private static byte[] m1523() {
      return new byte[]{-33, -71, 37, 82, 119, 41, 27, 123, 85, 33, 59, 57, 73, 16, 108, 65, 88, 82, 109, 99, 11, 79, 33, 86, 4, 28};
   }

   private static byte[] m1524() {
      return new byte[]{-47, -79, 33, 117, 113, 41, 19, 120, 87, 32, 60, 60, 76, 17, 102, 65};
   }

   private static byte[] m1525() {
      return new byte[]{-33, -78, 35, -68, 112, 104, 17, 56, 85, 111};
   }

   private static byte[] m1526() {
      return new byte[]{
         -35,
         -79,
         33,
         68,
         114,
         50,
         26,
         119,
         87,
         56,
         63,
         115,
         76,
         5,
         109,
         90,
         90,
         21,
         105,
         116,
         14,
         88,
         32,
         79,
         6,
         90,
         7,
         77,
         79,
         83,
         26,
         86,
         93,
         124,
         16,
         63,
         77,
         74,
         89,
         104,
         114,
         12,
         48,
         51,
         117,
         72,
         7,
         115,
         58,
         71,
         59,
         116,
         123,
         116,
         46,
         107,
         39,
         116,
         112,
         40,
         19,
         120,
         90,
         44,
         57,
         63,
         78,
         17,
         100,
         66,
         87,
         81,
         111,
         99,
         12,
         84,
         41,
         73,
         11,
         11,
         1,
         7
      };
   }

   private static byte[] m1527() {
      return new byte[]{-40, -73, 42, 80, 122, 41, 18, 123, 90, 42, 60, 57, 69, 23, 108, 16, 95, 25, 98, 101, 15, 74, 32, 72, 10, 89, 4, 15, 70, -122, 18, 17};
   }

   private static byte[] m1528() {
      return new byte[]{-40, -73, 42, -79, 122, 108, 18, 59, 90, 117};
   }

   private static byte[] m1529() {
      return new byte[]{-40, -75, 39, 119, 116, 59, 16, 117};
   }

   private static byte[] m1530() {
      return new byte[]{
         -40,
         -77,
         35,
         68,
         116,
         53,
         16,
         119,
         90,
         56,
         60,
         115,
         76,
         5,
         98,
         90,
         93,
         16,
         98,
         118,
         15,
         88,
         41,
         72,
         4,
         95,
         6,
         74,
         70,
         81,
         18,
         81,
         89,
         113,
         20,
         59,
         78,
         75,
         89,
         40,
         119,
         6,
         50,
         57,
         115,
         22,
         13,
         42,
         55,
         65,
         56,
         111,
         123,
         38,
         33,
         50,
         32,
         120,
         123,
         45,
         18,
         99,
         83,
         110,
         59,
         50,
         79,
         0,
         109,
         90,
         95,
         19,
         107,
         99,
         8,
         94,
         42,
         78,
         11,
         90,
         4,
         72,
         79,
         73,
         21,
         5,
         90,
         99,
         27,
         115
      };
   }

   private static byte[] m1531() {
      return new byte[]{
         -33,
         -75,
         42,
         -77,
         112,
         105,
         26,
         63,
         86,
         107,
         56,
         0,
         75,
         27,
         99,
         78,
         94,
         80,
         109,
         111,
         7,
         86,
         43,
         30,
         11,
         21,
         0,
         78,
         74,
         94,
         20,
         80,
         94,
         114,
         18,
         55,
         75,
         78,
         89,
         46,
         116,
         67,
         59,
         63,
         112,
         3,
         11,
         126,
         57,
         11,
         62,
         109,
         123,
         114,
         33,
         35,
         42,
         113,
         112,
         48,
         26,
         118,
         86,
         56,
         56,
         120,
         75,
         84,
         99,
         1,
         94,
         88
      };
   }

   private static byte[] m1532() {
      return new byte[]{-36, -75, 42, 59};
   }

   private static byte[] m1533() {
      return new byte[]{-40, -78, 33, 84, 119, 56, 22, 116, 91, 45, 60, 54, 78, 80, 97, -112, 91, 19};
   }

   private static byte[] m1534() {
      return new byte[]{
         -40,
         -78,
         33,
         53,
         119,
         -5,
         22,
         39,
         91,
         60,
         60,
         61,
         78,
         80,
         97,
         78,
         91,
         24,
         99,
         126,
         15,
         78,
         43,
         31,
         7,
         24,
         0,
         87,
         71,
         79,
         18,
         21,
         91,
         123,
         23,
         50,
         72,
         76,
         88,
         105,
         119,
         10,
         48,
         49,
         112,
         29,
         11,
         120,
         54,
         13
      };
   }

   private static byte[] m1535() {
      return new byte[]{-40, -80, 42, 102, 114, 59, 27, 124, 87, 35, 60, 38, 69, 20};
   }

   private static byte[] m1536() {
      return new byte[]{-40, -79, 33, 69, 122, 41, 17, 123, 87, 44, 60, 52, 78, 79, 108, 17};
   }

   private static byte[] m1537() {
      return new byte[]{-40, -77, 38, 66, 123, 58, 26, 118, 91, 37, 60, 37, 73, 16, 109, 80, 87, 92, 99, -82, 15, 89};
   }

   private static byte[] m1538() {
      return new byte[]{
         -40,
         -77,
         38,
         48,
         123,
         -8,
         26,
         44,
         91,
         44,
         60,
         33,
         73,
         26,
         109,
         89,
         87,
         92,
         99,
         112,
         15,
         82,
         44,
         79,
         11,
         15,
         12,
         14,
         71,
         66,
         18,
         3,
         92,
         121,
         27,
         48,
         68,
         90,
         88,
         47,
         119,
         20,
         55,
         125,
         124,
         1,
         7,
         110,
         54,
         93,
         56,
         117,
         126,
         40
      };
   }

   private static byte[] m1539() {
      return new byte[]{-48, -75, 38, 80, 114, 48, 27, 122, 85, 40, 56, 48, 73, 18, 108, 26, 95, 7, 98, 100, 11, 27, 41, 93, 10, 21, 3, 79, 74, 66, 22, 82};
   }

   private static byte[] m1540() {
      return new byte[]{-35, -79, 34, 124, 115, 40, 26, 126, 90, 44, 60, 63, 69, 19, 103, 72};
   }

   private static int m1541(int var0, int var1) {
      return var0 ^ var1;
   }
}
