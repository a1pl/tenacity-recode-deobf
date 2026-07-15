package a.core.util;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.script.ScriptException;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C252 implements C387 {
   private final File f1481;
   private final List<C55> f1482;
   private static int f1483;
   private transient int f1484;
   private static String f1485 = ByteBuffer.wrap(m1292()).asCharBuffer().toString();
   private static String[] f1486 = new String[18];

   public C252() {
      int var17 = 2084676830;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
            case 12538671:
            case 921087721:
               this.f1484 = 194757800 ^ f1483;
               File var14 = mc.mcDataDir;
               File var2 = new File(var14, "/Tenacity/Scripts");
               this.f1481 = var2;
               ArrayList var13 = new ArrayList();
               this.f1482 = var13;
               var17 = 1943166230;
               if (!this.f1481.exists()) {
                  this.f1481.mkdirs();
                  return;
               }

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                     case 6809480:
                     case 1703160150:
                        return;
                     case 135945359:
                     default:
                        throw new IOException();
                     case 1926536146:
                  }
               }
            case 233204300:
            default:
               throw new IOException();
            case 1778798201:
         }
      }
   }

   public void reloadScripts() {
      int var127;
      label569: {
         label568: {
            label567: {
               label566: {
                  label565: {
                     label564: {
                        label630: {
                           label592: {
                              var127 = 348480656;
                              label502:
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1507122048) {
                                 var127 = 1498624099;
                                 HashMap var5 = C359.INSTANCE.getModuleCollection().getModuleMap();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -895909094) {
                                    break label592;
                                 }

                                 var127 = 931325262;
                                 List var15 = this.f1482;
                                 Predicate var2 = C55::isReloadable;
                                 var15.removeIf(var2);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1139332495) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1139332495) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 631563024);

                                    throw new RuntimeException("double");
                                 }

                                 var127 = 36080592;
                                 File var18 = this.f1481;
                                 FilenameFilter var68 = (var0, var1) -> {
                                    int var7x = 1249104580;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == 1402902050) {
                                       var7x = 805161381;
                                       String var3 = hbfejyuswr(m1276(), var7x);
                                       return var1.endsWith(var3);
                                    } else {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 2146323753) {
                                          }
                                       } while (
                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 805434726
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1402902050
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 792290280
                                       );

                                       throw new IOException();
                                    }
                                 };
                                 File[] var6 = var18.listFiles(var68);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 288644736) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -719430399) {
                                       }
                                    } while (
                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 365089944
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 288644736
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 2037656923
                                    );

                                    throw new IllegalAccessException("double");
                                 }

                                 var127 = 454255489;
                                 if (var6 == null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -660923384) {
                                       return;
                                    }
                                    break label564;
                                 }

                                 var127 = m1293(var127, 1551595444);
                                 Iterator var7 = var5.values().iterator();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 994091434) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 994091434) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (763542604 ^ var127));

                                    int var175 = 741704244 ^ var127;
                                    throw new IOException("double");
                                 }

                                 var127 = 1718114413 ^ var127;

                                 label560:
                                 while (var7.hasNext() != (553667672 ^ var127)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 134374081) {
                                       break label630;
                                    }

                                    var127 = 323814299 ^ var127;
                                    C72 var113 = (C72)var7.next();
                                    label452:
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1838514663) {
                                       var127 ^= 1646138291;
                                       C16 var60 = var113.getCategory();
                                       C16 var90 = C16.SCRIPTS;
                                       if (var60.equals(var90) != (1347640432 ^ var127)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -2103778430) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -2103778430) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1318087106 ^ var127));

                                             int var143 = 235245562 ^ var127;
                                             throw new RuntimeException("double");
                                          }

                                          var127 ^= 638846639;
                                          if (var113.isEnabled() != (1984387807 ^ var127)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1304766725) {
                                                break label569;
                                             }

                                             var127 = 337600877 ^ var127;
                                             if (((C160)var113).isReloadable() != (1649949618 ^ var127)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 314695059) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 314695059) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1859212899 ^ var127));

                                                   int var140 = 1900489745 ^ var127;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var127 = 1967442436 ^ var127;
                                                var113.toggleSilent();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1192784464) {
                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1192784464) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1753349468 ^ var127)) {
                                                         int var10000 = 93078018 ^ var127;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1591288072
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (404828697 ^ var127)) {
                                                            var10000 = 915613049 ^ var127;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                var127 = 152651402 ^ var127;
                                             } else {
                                                var127 = m1293(var127, 2086505614);
                                             }
                                          } else {
                                             label458:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                   case 86652503:
                                                      var127 ^= 1749216739;
                                                      break label458;
                                                   case 96821972:
                                                      break;
                                                   case 1084054502:
                                                   default:
                                                      break label452;
                                                   case 1263500348:
                                                      break label458;
                                                }
                                             }
                                          }
                                       } else {
                                          label449:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                case 49879387:
                                                   break;
                                                case 195154762:
                                                   var127 ^= 1314319180;
                                                case 519339316:
                                                   break label449;
                                                case 1942318644:
                                                default:
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1995086206) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1329124798 ^ var127));

                                                   int var144 = 154809056 ^ var127;
                                                   throw new IOException("double");
                                             }
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -265438752) {
                                          break label568;
                                       }

                                       var127 = m1293(var127, 1956263407);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127) != 244672487) {
                                             throw null;
                                          }

                                          throw new IllegalAccessException();
                                       } catch (IllegalAccessException var121) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var127)) {
                                             case 115409386:
                                                var127 = 1067004910 ^ var127;
                                                break;
                                             case 1425807003:
                                                var127 = m1293(var127, 366645504);
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -98001253) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -98001253) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (418606230 ^ var127));

                                             int var145 = 58560303 ^ var127;
                                             throw new RuntimeException("double");
                                          }

                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                                case 110471469:
                                                   var127 ^= 1581604747;
                                                   continue label560;
                                                case 389330379:
                                                default:
                                                   break label592;
                                                case 772265775:
                                                   break;
                                                case 1705075386:
                                                   continue label560;
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 858564098) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1638748768 ^ var127)) {
                                          int var141 = 450855354 ^ var127;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1838514663
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (285849023 ^ var127)) {
                                             var141 = 1020713284 ^ var127;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 var127 ^= 888233508;
                                 Collection var27 = var5.values();
                                 Predicate var69 = var0 -> {
                                    int var11;
                                    var11 = 178724278;
                                    label93:
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1429794224) {
                                       var11 = 814512656;
                                       C16 var3 = var0.getCategory();
                                       C16 var2x = C16.SCRIPTS;
                                       if (var3.equals(var2x)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -2073833343) {
                                             break label93;
                                          }

                                          var11 = 1486800742;
                                          if (((C160)var0).isReloadable()) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -990495950) {
                                                var11 = 870575055;
                                                byte var8x = 1;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1625334151) {
                                                   var11 = 1933669003;

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11) != 256818860) {
                                                         throw null;
                                                      }

                                                      throw new RuntimeException();
                                                   } catch (RuntimeException var12) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var11)) {
                                                         case -2140929592:
                                                            var11 = m1293(var11, 634477832);
                                                            break;
                                                         case -1710517157:
                                                            var11 = 903732529;
                                                            break;
                                                         default:
                                                            throw new RuntimeException("Error in hash");
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1360074359) {
                                                      m1293(var11, 1291242023);
                                                      return (boolean)var8x;
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1625334151) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (832108801 ^ var11)) {
                                                      int var10000x = 1263795848 ^ var11;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1360074359
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (462877212 ^ var11)) {
                                                         var10000x = 136708521 ^ var11;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }
                                             break label93;
                                          }

                                          var11 = m1293(var11, 1800835766);
                                       } else {
                                          var11 = 868767184;
                                       }

                                       byte var23 = (byte)(868767184 ^ var11);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1639797119) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1639797119) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (460006871 ^ var11));

                                          int var22 = 1112965127 ^ var11;
                                          throw new RuntimeException("double");
                                       }

                                       int var21 = 1256407750 ^ var11;
                                       return (boolean)var23;
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -2140929592) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (54717217 ^ var11)) {
                                          int var17 = 732164142 ^ var11;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -990495950
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (359168091 ^ var11)) {
                                             var17 = 484538817 ^ var11;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2073833343
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1063412114 ^ var11)) {
                                                var17 = 1959821921 ^ var11;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1429794224
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (136302767 ^ var11)) {
                                                   var17 = 613220419 ^ var11;
                                                   throw new IllegalAccessException();
                                                }
                                             }
                                          }
                                       }
                                    }
                                 };
                                 var27.removeIf(var69);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1350003744) {
                                    break label630;
                                 }

                                 var127 = 316968335 ^ var127;
                                 File[] var112 = var6;
                                 int var8 = var6.length;
                                 int var9 = (byte)(118857715 ^ var127);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 950861720) {
                                    break label564;
                                 }

                                 var127 = 107588498 ^ var127;

                                 while (var9 < var8) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 199336712) {
                                       break label566;
                                    }

                                    var127 = 1089603592 ^ var127;
                                    File var10 = var112[var9];
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 208790346) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 208790346) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (2132142718 ^ var127));

                                       int var157 = 60351588 ^ var127;
                                       throw new RuntimeException("double");
                                    }

                                    var127 = 1750858245 ^ var127;
                                    Stream var38 = this.f1482.stream();
                                    Predicate var73 = var1 -> {
                                       int var8x = 1432039530;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == -1428585646) {
                                          File var4x = var1.getFile();
                                          return var4x.equals(var10);
                                       } else {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != -345958231) {
                                             }
                                          } while (
                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 430454275
                                                || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != -1428585646
                                                || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1408959314
                                          );

                                          throw new RuntimeException();
                                       }
                                    };
                                    if (var38.anyMatch(var73) != (701875820 ^ var127)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1320039265) {
                                          break label566;
                                       }

                                       var127 = 1455524307 ^ var127;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -123568645) {
                                          break label567;
                                       }

                                       var127 = m1293(var127, 898320721);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127) != 9721842) {
                                             throw null;
                                          }

                                          throw new IOException();
                                       } catch (IOException var118) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var127)) {
                                             case -719430399:
                                                var127 = 293215807 ^ var127;
                                                break;
                                             case 1425553266:
                                                var127 = 1632031601 ^ var127;
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1590603001) {
                                             break label566;
                                          }

                                          var127 = m1293(var127, 959914259);
                                       }
                                    } else {
                                       label595: {
                                          var127 ^= 645617283;

                                          try {
                                             List var41 = this.f1482;
                                             C55 var74 = new C55(var10);
                                             var41.add(var74);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 2104788856) {
                                                break label502;
                                             }
                                          } catch (Exception var120) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var127)) {
                                                case 2104788856:
                                                   var127 = m1293(var127, 1500794863);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1227425790) {
                                                      break label502;
                                                   }

                                                   var127 = 1438728165 ^ var127;
                                                   byte var44 = (byte)(52158693 ^ var127);
                                                   String var75 = hbfejyuswr(m1288(), var127);
                                                   C129.print((boolean)var44, var75);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 417269544) {
                                                      break label568;
                                                   }

                                                   var127 ^= 1069554931;
                                                   String var76 = hbfejyuswr(m1281(), var127);
                                                   C129.scriptError(var10, var76);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -421535567) {
                                                      break label568;
                                                   }

                                                   var127 = 1870198218 ^ var127;
                                                   byte var46 = (byte)(1403193820 ^ var127);
                                                   StringBuilder var77 = new StringBuilder();
                                                   String var92 = var120.getMessage();
                                                   String var101 = hbfejyuswr(m1282(), var127);
                                                   String var4 = hbfejyuswr(m1283(), var127);
                                                   String var93 = var92.replace(var101, var4);
                                                   String var102 = hbfejyuswr(m1284(), var127);
                                                   StringBuilder var103 = new StringBuilder();
                                                   String var108 = hbfejyuswr(m1285(), var127);
                                                   StringBuilder var104 = var103.append(var108);
                                                   String var110 = var10.getName();
                                                   StringBuilder var105 = var104.append(var110);
                                                   String var111 = hbfejyuswr(m1286(), var127);
                                                   String var107 = var105.append(var111).toString();
                                                   String var94 = var93.replace(var102, var107);
                                                   StringBuilder var78 = var77.append(var94);
                                                   String var95 = hbfejyuswr(m1287(), var127);
                                                   String var80 = var78.append(var95).toString();
                                                   C129.print((boolean)var46, var80);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1659351326) {
                                                      break label630;
                                                   }

                                                   var127 = 588429032 ^ var127;
                                                   C134 var47 = C134.WARNING;
                                                   StringBuilder var81 = new StringBuilder();
                                                   String var96 = hbfejyuswr(m1279(), var127);
                                                   StringBuilder var82 = var81.append(var96);
                                                   String var98 = var10.getName();
                                                   String var84 = var82.append(var98).toString();
                                                   String var99 = hbfejyuswr(m1280(), var127);
                                                   C432.post(var47, var84, var99);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -2054293085) {
                                                      break label569;
                                                   }

                                                   var127 ^= 1650412472;
                                                   break label595;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }
                                          }

                                          var127 = 1163874408 ^ var127;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1468924986) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1425553266) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (75911727 ^ var127)) {
                                                   int var155 = 1458557896 ^ var127;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1468924986
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (644229777 ^ var127)) {
                                                      var155 = 420155095 ^ var127;
                                                      throw new IllegalAccessException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var127 = 1093330086 ^ var127;

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127) != 116956708) {
                                                throw null;
                                             }

                                             throw new RuntimeException();
                                          } catch (RuntimeException var119) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var127)) {
                                                case -1995086206:
                                                   var127 = m1293(var127, 1380428304);
                                                   break;
                                                case 1591288072:
                                                   var127 = 146678497 ^ var127;
                                                   break;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 455620096) {
                                                break label565;
                                             }

                                             var127 = m1293(var127, 294384204);
                                          }
                                       }
                                    }

                                    var9 += 317650061 ^ var127;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1753766816) {
                                       break label569;
                                    }

                                    var127 = 1438710027 ^ var127;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127) != 166296859) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var117) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var127)) {
                                          case 803902624:
                                             var127 = m1293(var127, 629446638);
                                             break;
                                          case 963669050:
                                             var127 = 1733806333 ^ var127;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 63843281) {
                                       break label567;
                                    }

                                    var127 = 554037531 ^ var127;
                                 }

                                 label513:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var127)) {
                                       case 23359590:
                                          var127 ^= 1042652755;
                                          break label513;
                                       case 1176813707:
                                          break;
                                       case 1180197187:
                                       default:
                                          break label502;
                                       case 1351507909:
                                          break label513;
                                    }
                                 }

                                 List var49 = this.f1482;
                                 Consumer var86 = var1 -> {
                                    int var17 = 1993542172;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1231531805) {
                                       StringBuilder var3 = new StringBuilder();
                                       String var10x = var1.getName();
                                       StringBuilder var6x = var3.append(var10x);
                                       String var12 = var1.getDescription();
                                       String var8x = var6x.append(var12).toString();
                                       C160 var14 = var1.getScriptModule();
                                       C72 var10000x = var5.put(var8x, var14);
                                    } else {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1231531805) {
                                          }
                                       } while (
                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1043097801
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 272915642
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 905138709
                                       );

                                       throw new IllegalAccessException();
                                    }
                                 };
                                 var49.forEach(var86);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -87207535) {
                                    var127 = 1684065186 ^ var127;
                                    Stream var52 = this.f1482.stream();
                                    Predicate var87 = var0 -> {
                                       int var6x = 1827384327;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == 1734172731) {
                                          var6x = 768810262;
                                          if (!var0.isReloadable()) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == 1855514801) {
                                                var6x = 1751325231;
                                                byte var3 = 1;
                                                label84:
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == 1125699963) {
                                                   label90:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6x)) {
                                                         case 171993816:
                                                            var6x = 162889816;
                                                         case 496983648:
                                                            break label90;
                                                         case 657129765:
                                                         default:
                                                            break label84;
                                                         case 1985177201:
                                                      }
                                                   }

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6x) != 47161631) {
                                                         throw null;
                                                      }

                                                      throw new RuntimeException();
                                                   } catch (RuntimeException var7x) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var6x)) {
                                                         case -1598259784:
                                                            var6x = 669028223 ^ var6x;
                                                            break;
                                                         case 1303118528:
                                                            var6x = m1293(var6x, 977436816);
                                                            break;
                                                         default:
                                                            throw new IOException("Error in hash");
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) != -1615329727) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) != -1615329727) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) != (1390075462 ^ var6x));

                                                         int var10x = 55541128 ^ var6x;
                                                         throw new RuntimeException("double");
                                                      }

                                                      int var10000x = 970058988 ^ var6x;
                                                      return (boolean)var3;
                                                   }
                                                }

                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) != 1125699963) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) != 1016376887);

                                                throw new IllegalAccessException("double");
                                             }
                                          } else {
                                             var6x = m1293(var6x, 938155349);
                                             byte var17 = (byte)(439877699 ^ var6x);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == -775945704) {
                                                int var16 = 270462055 ^ var6x;
                                                return (boolean)var17;
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) != -1598259784) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == (1178119971 ^ var6x)) {
                                             int var11 = 173373481 ^ var6x;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == 1303118528
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == (626318885 ^ var6x)) {
                                                var11 = 1049495656 ^ var6x;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == 1855514801
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == (716012077 ^ var6x)) {
                                                   var11 = 2052023524 ^ var6x;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == -775945704
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == (1819609625 ^ var6x)) {
                                                      var11 = 1542448665 ^ var6x;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == 1734172731
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6x) == (1688287648 ^ var6x)) {
                                                         var11 = 1319880564 ^ var6x;
                                                         throw new RuntimeException();
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    };
                                    Stream var53 = var52.filter(var87);
                                    Consumer var88 = var0 -> {
                                       int var8x = 1805466175;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == 1558827515) {
                                          var8x = 2087397290;
                                          boolean var2x = true;
                                          var0.setReloadable(var2x);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == -480690861) {
                                             var8x = 1808937097;
                                             C160 var4x = var0.getScriptModule();
                                             boolean var5x = true;
                                             var4x.setReloadable(var5x);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == 1586594891) {
                                                return;
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1586594891) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 995766897);

                                             throw new IllegalAccessException("double");
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1558827515) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == (1300953209 ^ var8x)) {
                                             int var10000x = 53916133 ^ var8x;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == -231713639
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == (1485850334 ^ var8x)) {
                                                var10000x = 276670317 ^ var8x;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == -480690861
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == (1125890643 ^ var8x)) {
                                                   var10000x = 1252327890 ^ var8x;
                                                   throw new IOException();
                                                }
                                             }
                                          }
                                       }
                                    };
                                    var53.forEach(var88);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -641004414) {
                                       var127 = 1980056065 ^ var127;
                                       C342.reloadModules = (boolean)((byte)(758915984 ^ var127));
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1776360585) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1776360585) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (205778647 ^ var127));

                                          int var170 = 1412601233 ^ var127;
                                          throw new RuntimeException("double");
                                       }

                                       var127 = 892114698 ^ var127;
                                       C134 var55 = C134.SUCCESS;
                                       String var89 = hbfejyuswr(m1277(), var127);
                                       String var100 = hbfejyuswr(m1278(), var127);
                                       C432.post(var55, var89, var100);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1064983336) {
                                          int var169 = 1584734299 ^ var127;
                                          return;
                                       }
                                    }
                                    break label565;
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1227425790) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1815030217 ^ var127)) {
                                    int var161 = 534758959 ^ var127;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 2104788856
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1097245492 ^ var127)) {
                                       var161 = 1440949629 ^ var127;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -87207535
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (2012276221 ^ var127)) {
                                          var161 = 1782554957 ^ var127;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1507122048
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (320121702 ^ var127)) {
                                             var161 = 910975132 ^ var127;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -895909094) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != (1191593846 ^ var127));

                           int var178 = 780406214 ^ var127;
                           throw new RuntimeException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 803902624) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (523975177 ^ var127)) {
                              int var171 = 766868335 ^ var127;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1350003744 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (805809985 ^ var127)
                                 )
                               {
                                 var171 = 923035001 ^ var127;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1659351326
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1714608590 ^ var127)) {
                                    var171 = 2077935689 ^ var127;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 134374081
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (2063049127 ^ var127)) {
                                       var171 = 960263727 ^ var127;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -660923384) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1548227626 ^ var127)) {
                           int var176 = 1476514846 ^ var127;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 950861720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1296886544 ^ var127)) {
                              var176 = 1472355923 ^ var127;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -641004414) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1408692032 ^ var127)) {
                        int var165 = 834040708 ^ var127;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 455620096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (770124026 ^ var127)) {
                           var165 = 1002460079 ^ var127;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1064983336 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (487187824 ^ var127)) {
                              var165 = 1928906933 ^ var127;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1324664656 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (147132059 ^ var127)
                                 )
                               {
                                 var165 = 1825131075 ^ var127;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 1320039265) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (428031278 ^ var127)) {
                     int var158 = 462569028 ^ var127;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 199336712 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (593558767 ^ var127)) {
                        var158 = 1690554978 ^ var127;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 1590603001 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (944321356 ^ var127)) {
                           var158 = 1299302678 ^ var127;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != 63843281) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1030993236 ^ var127)) {
                  int var149 = 1979078418 ^ var127;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -123568645 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (432101349 ^ var127)) {
                     var149 = 873212079 ^ var127;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -265438752) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1308478347 ^ var127)) {
               int var146 = 266913244 ^ var127;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 417269544 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (188213015 ^ var127)) {
                  var146 = 664945270 ^ var127;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -421535567 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (240515318 ^ var127)) {
                     var146 = 2120496194 ^ var127;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) != -1753766816) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1583993385 ^ var127)) {
            int var151 = 189108813 ^ var127;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -1304766725 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1562690241 ^ var127)) {
               var151 = 1307265668 ^ var127;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == 115409386 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (1971134153 ^ var127)) {
                  var151 = 773001258 ^ var127;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == -2054293085 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var127) == (187623730 ^ var127)) {
                     var151 = 1781862517 ^ var127;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public String[] getScriptFileNameList() {
      int var46;
      label293: {
         label292: {
            label314: {
               label305: {
                  var46 = 1040662658;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -264633327) {
                     var46 = 621362347;
                     File var10 = this.f1481;
                     FilenameFilter var2 = (var0, var1) -> {
                        int var7x = 447736392;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) == -713076160) {
                           var7x = 668105833;
                           String var3 = hbfejyuswr(m1275(), var7x);
                           return var1.endsWith(var3);
                        } else {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1049879369) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 1603606581
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != -713076160
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7x) != 717189700
                           );

                           throw new IOException();
                        }
                     };
                     List var6 = Arrays.asList(Objects.requireNonNull(var10.listFiles(var2)));
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 675931481) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 675931481) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 151399187);

                        throw new IllegalAccessException("double");
                     }

                     var46 = 1718705072;
                     HashMap var15 = new HashMap();
                     HashMap var7 = var15;
                     label209:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 864738691) {
                        var46 = 1319695418;

                        label328: {
                           label299: {
                              IOException var10000;
                              label285: {
                                 label284: {
                                    label283: {
                                       label282: {
                                          label281: {
                                             label300: {
                                                Iterator var8;
                                                try {
                                                   var8 = var6.iterator();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1967628754) {
                                                      break label209;
                                                   }
                                                } catch (IOException var52) {
                                                   var10000 = var52;
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                                      case -947663176:
                                                         break label282;
                                                      case -760952776:
                                                         break label283;
                                                      case 108738665:
                                                         break label281;
                                                      case 1867276520:
                                                         break label300;
                                                      case 1967628754:
                                                         break label284;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }
                                                }

                                                var46 = 233409565;

                                                label276:
                                                while (true) {
                                                   try {
                                                      if (var8.hasNext() == (233409565 ^ var46)) {
                                                         break label299;
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1867276520) {
                                                         break label314;
                                                      }

                                                      var46 ^= 354022858;
                                                      File var9 = (File)var8.next();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -947663176) {
                                                         break label209;
                                                      }

                                                      var46 ^= 44359888;
                                                      Path var40 = var9.toPath();
                                                      LinkOption[] var42 = new LinkOption[(byte)(441751815 ^ var46)];
                                                      BasicFileAttributes var41 = Files.readAttributes(var40, BasicFileAttributes.class, var42);
                                                      var7.put(var9, var41);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -760952776) {
                                                         break label292;
                                                      }

                                                      var46 ^= 983301642;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 108738665) {
                                                         break label293;
                                                      }
                                                   } catch (IOException var49) {
                                                      var10000 = var49;
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                                         case -947663176:
                                                            break label282;
                                                         case -760952776:
                                                            break label283;
                                                         case 108738665:
                                                            break label281;
                                                         case 1867276520:
                                                            break label276;
                                                         case 1967628754:
                                                            break label284;
                                                         default:
                                                            throw new IllegalAccessException("Error in hash");
                                                      }
                                                   }

                                                   var46 = m1293(var46, 2132543713);

                                                   label273: {
                                                      label272: {
                                                         label271: {
                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 162133770) {
                                                                  throw null;
                                                               }
                                                            } catch (IllegalAccessException var51) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                                                  case -232957086:
                                                                     break label272;
                                                                  case -23363742:
                                                                     break label271;
                                                                  default:
                                                                     throw new IOException("Error in hash");
                                                               }
                                                            }

                                                            try {
                                                               throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var50) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                                                  case -232957086:
                                                                     break label272;
                                                                  case -23363742:
                                                                     break;
                                                                  default:
                                                                     throw new IOException("Error in hash");
                                                               }
                                                            }
                                                         }

                                                         var46 = m1293(var46, 1751577149);
                                                         break label273;
                                                      }

                                                      var46 = m1293(var46, 1777743549);
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1112740215) {
                                                      break label292;
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                                         case 200267377:
                                                            var46 ^= 979112396;
                                                            continue label276;
                                                         case 289403771:
                                                            break;
                                                         case 628648577:
                                                         default:
                                                            break label209;
                                                         case 1085176573:
                                                            continue label276;
                                                      }
                                                   }
                                                }
                                             }

                                             var46 ^= 651145552;
                                             break label285;
                                          }

                                          var46 ^= 199842368;
                                          break label285;
                                       }

                                       var46 = m1293(var46, 869680282);
                                       break label285;
                                    }

                                    var46 ^= 829596746;
                                    break label285;
                                 }

                                 var46 = m1293(var46, 1703856503);
                              }

                              IOException var43 = var10000;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1496443497) {
                                 break label292;
                              }

                              var46 ^= 800275977;
                              var43.printStackTrace();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 614996512) {
                                 break label305;
                              }

                              var46 ^= 11227173;
                              break label328;
                           }

                           var46 ^= 1008274880;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1887170839) {
                              break label209;
                           }

                           label220:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                 case 12700268:
                                    var46 ^= 1995359752;
                                    break label220;
                                 case 853518667:
                                 default:
                                    break label305;
                                 case 950278945:
                                    break;
                                 case 1302906164:
                                    break label220;
                              }
                           }

                           label180: {
                              label179: {
                                 label178: {
                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 164293682) {
                                          throw null;
                                       }
                                    } catch (RuntimeException var48) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                          case 855041907:
                                             break label179;
                                          case 955399850:
                                             break label178;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    try {
                                       throw new RuntimeException();
                                    } catch (RuntimeException var47) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                          case 855041907:
                                             break label179;
                                          case 955399850:
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }
                                 }

                                 var46 = m1293(var46, 139347125);
                                 break label180;
                              }

                              var46 ^= 688840590;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 2055215874) {
                              break label293;
                           }

                           var46 ^= 1265520641;
                        }

                        Comparator var36 = Comparator.<File>comparingLong(
                              var1 -> {
                                 int var10x = 1281975714;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) == 1665871122) {
                                    return ((BasicFileAttributes)var7.get(var1)).lastModifiedTime().toMillis();
                                 } else {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) != 1665871122) {
                                       }
                                    } while (
                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) != 89870263
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) != 539481418
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) != 1380186012
                                    );

                                    throw new IllegalAccessException();
                                 }
                              }
                           )
                           .reversed();
                        var6.sort(var36);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 569547528) {
                           int var61 = 129466509 ^ var46;
                           Stream var22 = var6.stream();
                           Function var37 = File::getName;
                           Stream var23 = var22.map(var37);
                           IntFunction var38 = var0 -> {
                              int var5 = 151077537;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1208620296) {
                                 return new String[var0];
                              } else {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 768996201) {
                                    }
                                 } while (
                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1944099413
                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1208620296
                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 702948404
                                 );

                                 throw new IllegalAccessException();
                              }
                           };
                           return var23.toArray(var38);
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -264633327) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (2098608486 ^ var46)) {
                        int var65 = 172049422 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -232957086 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (42349718 ^ var46)) {
                           var65 = 1045088571 ^ var46;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1967628754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1909421463 ^ var46)) {
                              var65 = 526470344 ^ var46;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 864738691 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (38425840 ^ var46)) {
                                 var65 = 1762655309 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 569547528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1363862722 ^ var46)) {
                                    var65 = 84126406 ^ var46;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1887170839
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (738329635 ^ var46)) {
                                       var65 = 267319498 ^ var46;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -947663176
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1419898757 ^ var46)) {
                                          var65 = 1799874969 ^ var46;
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

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 614996512) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (269726765 ^ var46));

               int var60 = 871996396 ^ var46;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 955399850) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1992257094 ^ var46)) {
                  int var58 = 102926377 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1867276520 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (641955161 ^ var46)) {
                     var58 = 1557248244 ^ var46;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1496443497) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (650347004 ^ var46)) {
               int var55 = 1163158683 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -760952776 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1429359180 ^ var46)) {
                  var55 = 1240969633 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1112740215 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1176374934 ^ var46)) {
                     var55 = 211015917 ^ var46;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 474914656) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (442207446 ^ var46)) {
            int var62 = 526491029 ^ var46;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 2055215874 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1589498571 ^ var46)) {
               var62 = 430560778 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 108738665 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1334893318 ^ var46)) {
                  var62 = 146947728 ^ var46;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public boolean processScriptData(File var1) {
      int var24;
      label148: {
         label147: {
            var24 = 451780198;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -680725712) {
               var24 = 1825692519;

               C55 var5;
               try {
                  C55 var2 = new C55(var1);
                  var5 = var2;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1720638267) {
                     break label147;
                  }
               } catch (ScriptException var26) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var24)) {
                     case 1720638267:
                        var24 = 1749958123 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 620704864) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 620704864) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (1761257841 ^ var24));

                           int var10000 = 1884543636 ^ var24;
                           throw new RuntimeException("double");
                        }

                        var24 = 949190598 ^ var24;
                        C134 var8 = C134.WARNING;
                        String var16 = hbfejyuswr(m1289(), var24);
                        String var19 = var26.getMessage();
                        C432.post(var8, var16, var19, 10.0F);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -530265519) {
                           var24 = 1637016520 ^ var24;
                           return (boolean)((byte)(1570667138 ^ var24));
                        }
                        break label148;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               var24 = 2052579255;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -759235141) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1000726144) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 755455682
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -759235141
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1298177603
                  );

                  throw new RuntimeException("double");
               }

               var24 = m1293(var24, 1499046040);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24) != 65811813) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var25) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var24)) {
                     case -244909608:
                        var24 = 745266877 ^ var24;
                        break;
                     case 410253689:
                        var24 = 290029225 ^ var24;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1841820623) {
                  var24 ^= 908469723;
                  if (var5.getEventHashMap().isEmpty() == (73475165 ^ var24)) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                           case 68884086:
                              var24 ^= 485122157;
                              return (boolean)((byte)(411780145 ^ var24));
                           case 303870926:
                           default:
                              break label148;
                           case 1885900518:
                              return (boolean)((byte)(411780145 ^ var24));
                           case 1967914338:
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 587801320) {
                     var24 = 444739498 ^ var24;
                     C134 var14 = C134.WARNING;
                     String var17 = hbfejyuswr(m1290(), var24);
                     String var20 = hbfejyuswr(m1291(), var24);
                     C432.post(var14, var17, var20, 10.0F);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -149397576) {
                        var24 = 643773447 ^ var24;
                        return (boolean)((byte)(951861232 ^ var24));
                     }
                     break label147;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 587801320) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (901111733 ^ var24)) {
                  int var33 = 237361853 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -319564782 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1231152076 ^ var24)) {
                     var33 = 2073430740 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1841820623 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1273035617 ^ var24)) {
                        var33 = 1406687406 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -680725712 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1825576193 ^ var24)) {
                           var33 = 1329541411 ^ var24;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -975044735) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1291527572 ^ var24)) {
               int var39 = 178817063 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -149397576 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1932775585 ^ var24)) {
                  var39 = 1531232572 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1720638267 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1145016820 ^ var24)) {
                     var39 = 196112957 ^ var24;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 410253689) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1518080613 ^ var24)) {
            int var37 = 1768228892 ^ var24;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -530265519 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (808941795 ^ var24)) {
               var37 = 1191175839 ^ var24;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public File getScriptDirectory() {
      int var5 = 290875944;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1967959744) {
         return this.f1481;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1967959744) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1609083654
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1207656768
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2088439590
         );

         throw new IOException();
      }
   }

   public List<C55> getScripts() {
      int var5 = 1376772084;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1870725214) {
         return this.f1482;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1870725214) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1817901150
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 991338496
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 230862080
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f1486[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1486[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-8312861794030979360L).nextInt();
      f1483 = 2078951103 ^ var3;
   }

   public static String hbfejyuswr(byte[] var0, int var1) {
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
      String var29 = f1485;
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

   private static byte[] m1275() {
      return new byte[]{0, 0, 0, 3, 0, 0, 0, 0};
   }

   private static byte[] m1276() {
      return new byte[]{0, 0, 0, 3, 0, 0, 0, 3};
   }

   private static byte[] m1277() {
      return new byte[]{0, 0, 0, 14, 0, 0, 0, 6};
   }

   private static byte[] m1278() {
      return new byte[]{0, 0, 0, 20, 0, 0, 0, 20};
   }

   private static byte[] m1279() {
      return new byte[]{0, 0, 0, 24, 0, 0, 0, 40};
   }

   private static byte[] m1280() {
      return new byte[]{0, 0, 0, 32, 0, 0, 0, 64};
   }

   private static byte[] m1281() {
      return new byte[]{0, 0, 0, 16, 0, 0, 0, 96};
   }

   private static byte[] m1282() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 112};
   }

   private static byte[] m1283() {
      return new byte[]{0, 0, 0, 0, 0, 0, 0, 113};
   }

   private static byte[] m1284() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 113};
   }

   private static byte[] m1285() {
      return new byte[]{0, 0, 0, 2, 0, 0, 0, 119};
   }

   private static byte[] m1286() {
      return new byte[]{0, 0, 0, 2, 0, 0, 0, 121};
   }

   private static byte[] m1287() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 123};
   }

   private static byte[] m1288() {
      return new byte[]{0, 0, 0, 0, 0, 0, 0, 124};
   }

   private static byte[] m1289() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 124};
   }

   private static byte[] m1290() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, -127};
   }

   private static byte[] m1291() {
      return new byte[]{0, 0, 0, 31, 0, 0, 0, -122};
   }

   private static byte[] m1292() {
      return new byte[]{
         54,
         24,
         56,
         91,
         48,
         70,
         56,
         30,
         53,
         91,
         54,
         66,
         52,
         99,
         51,
         84,
         52,
         69,
         57,
         80,
         53,
         68,
         48,
         71,
         55,
         20,
         55,
         116,
         57,
         84,
         52,
         94,
         51,
         86,
         52,
         80,
         57,
         92,
         53,
         70,
         52,
         124,
         51,
         88,
         52,
         84,
         57,
         88,
         53,
         88,
         48,
         19,
         55,
         71,
         55,
         90,
         57,
         71,
         52,
         89,
         51,
         71,
         52,
         67,
         57,
         74,
         53,
         20,
         48,
         95,
         55,
         91,
         55,
         88,
         57,
         81,
         52,
         85,
         51,
         83,
         49,
         126,
         57,
         81,
         54,
         80,
         55,
         92,
         49,
         87,
         49,
         92,
         57,
         16,
         54,
         77,
         55,
         95,
         49,
         18,
         49,
         84,
         57,
         95,
         54,
         88,
         55,
         84,
         49,
         18,
         49,
         75,
         57,
         83,
         54,
         75,
         55,
         89,
         49,
         66,
         49,
         76,
         57,
         16,
         54,
         -98,
         55,
         92,
         49,
         123,
         57,
         88,
         54,
         92,
         55,
         83,
         49,
         89,
         49,
         24,
         57,
         83,
         54,
         81,
         55,
         81,
         49,
         70,
         49,
         24,
         57,
         86,
         54,
         86,
         55,
         66,
         49,
         18,
         49,
         85,
         57,
         95,
         54,
         75,
         55,
         85,
         49,
         18,
         49,
         81,
         57,
         94,
         54,
         95,
         55,
         95,
         49,
         64,
         49,
         85,
         57,
         81,
         54,
         77,
         55,
         89,
         49,
         93,
         49,
         86,
         57,
         30,
         49,
         24,
         50,
         119,
         48,
         85,
         57,
         81,
         55,
         84,
         49,
         85,
         50,
         85,
         48,
         20,
         57,
         76,
         55,
         87,
         49,
         16,
         50,
         93,
         48,
         91,
         57,
         89,
         55,
         92,
         49,
         25,
         49,
         57,
         49,
         8,
         48,
         86,
         49,
         79,
         51,
         89,
         50,
         92,
         49,
         10,
         49,
         -109,
         48,
         95,
         49,
         -109,
         48,
         65,
         49,
         62,
         49,
         117,
         48,
         69,
         52,
         71,
         56,
         89,
         51,
         70,
         53,
         116,
         56,
         67,
         57,
         68,
         50,
         94,
         53,
         71,
         53,
         104,
         56,
         94,
         57,
         67,
         50,
         17,
         53,
         86,
         49,
         89,
         49,
         87,
         54,
         92,
         49,
         90,
         53,
         69,
         56,
         17,
         57,
         67,
         50,
         65,
         53,
         89,
         49,
         87,
         49,
         88,
         54,
         86,
         49,
         21,
         53,
         84,
         56,
         92,
         57,
         70,
         50,
         69,
         53,
         76,
         49,
         24,
         49,
         74,
         54,
         81,
         49,
         71,
         53,
         88,
         56,
         65,
         57,
         66,
         50,
         66
      };
   }

   private static int m1293(int var0, int var1) {
      return var1 ^ var0;
   }
}
