package a.core.util;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Map.Entry;
import org.apache.commons.lang3.ArrayUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C312 {
   private final Map<Integer, String> f1846;
   private final Map<String, String> f1847;
   private final int f1848;
   private static final String f1849 = " -> ";
   private static int f1850;
   private transient int f1851;
   private static String f1852 = ByteBuffer.wrap(m1790()).asCharBuffer().toString();
   private static String[] f1853 = new String[15];

   private C312(Map<Integer, String> var1, Map<String, String> var2, int var3) {
      int var13 = 1374063472;
      this.f1851 = 246140862 ^ f1850;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
            case 246349775:
               var13 = 407673306;
            case 929779600:
               var13 = 1715837556 ^ var13;
               this.f1846 = var1;
               var13 = 952812827 ^ var13;
               this.f1847 = var2;
               var13 = 377554202 ^ var13;
               this.f1848 = var3;
               int var10000 = 272677275 ^ var13;
               return;
            case 775949410:
            default:
               throw new IllegalAccessException();
            case 923580340:
         }
      }
   }

   public String encode(String var1) throws UnsupportedEncodingException {
      int var46;
      label189: {
         label197: {
            var46 = 552345204;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 123794337) {
               var46 = 410205443;
               if (var1 == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1013323752) {
                     return null;
                  }
               } else {
                  var46 = m1791(var46, 726123283);
                  StringBuilder var8 = new StringBuilder();
                  StringBuilder var4 = var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1717047167) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1717047167) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1013960564 ^ var46));

                     int var64 = 1730940862 ^ var46;
                     throw new IllegalAccessException("double");
                  }

                  var46 = 1593409544 ^ var46;
                  int var5 = (byte)(1842183704 ^ var46);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1852567747) {
                     break label197;
                  }

                  var46 = 849689886 ^ var46;

                  label185:
                  while (true) {
                     int var27 = var1.length();
                     if (var5 >= var27) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                              case 95468996:
                              default:
                                 break label185;
                              case 148528819:
                                 int var60 = 346476206 ^ var46;
                                 return var4.toString();
                              case 1779995753:
                                 break;
                              case 1792726357:
                                 return var4.toString();
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -79554510) {
                        break label189;
                     }

                     var46 = 1642190076 ^ var46;
                     int var6 = var1.codePointAt(var5);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -196296751) {
                        break label197;
                     }

                     var46 = 813796428 ^ var46;
                     Map var14 = this.f1846;
                     Integer var30 = var6;
                     String var7 = (String)var14.get(var30);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1883299248) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1883299248) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (932087973 ^ var46));

                        int var56 = 887884385 ^ var46;
                        throw new IllegalAccessException("double");
                     }

                     var46 = 1656133145 ^ var46;
                     if (var7 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1710517627) {
                           break label189;
                        }

                        var46 = 296223533 ^ var46;
                        UnsupportedEncodingException var18 = new UnsupportedEncodingException;
                        StringBuilder var3 = new StringBuilder();
                        String var39 = ocqitqvfka(m1785(), var46);
                        StringBuilder var34 = var3.append(var39);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -390826989) {
                           var46 = 949886691 ^ var46;
                           String var41 = m1777(var6);
                           StringBuilder var35 = var34.append(var41);
                           String var42 = ocqitqvfka(m1784(), var46);
                           StringBuilder var36 = var35.append(var42);
                           String var38 = var36.append(var1).toString();
                           var18.<init>(var38);
                           throw var18;
                        }
                        break label197;
                     }

                     label152:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                           case 45178429:
                              var46 ^= 990749302;
                           case 555382246:
                              var4.append(var7);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1114014006) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1114014006) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (718657844 ^ var46));

                                 int var55 = 1022789772 ^ var46;
                                 throw new IllegalAccessException("double");
                              }

                              var46 ^= 1163004475;
                              int var33 = Character.charCount(var6);
                              var5 += var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1761005808) {
                                 var46 = 489347269 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 2120214840) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 2120214840) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (170929532 ^ var46));

                                    int var54 = 715450781 ^ var46;
                                    throw new RuntimeException("double");
                                 }

                                 var46 = m1791(var46, 1466496076);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 196852380) {
                                       throw null;
                                    }

                                    throw new IOException();
                                 } catch (IOException var47) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                       case -1916479454:
                                          var46 = 335593710 ^ var46;
                                          break label152;
                                       case -988263590:
                                          var46 = 488329857 ^ var46;
                                          break label152;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }
                                 }
                              }
                           case 1606970699:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1761005808) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (850788691 ^ var46));

                              int var10000 = 2027476630 ^ var46;
                              throw new RuntimeException("double");
                           case 1231444627:
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 767745874) {
                        break label189;
                     }

                     var46 = m1791(var46, 449845484);
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1013323752) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1655939985 ^ var46)) {
                  int var65 = 55932688 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 123794337 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (232595926 ^ var46)) {
                     var65 = 985795172 ^ var46;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1852567747) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (36758730 ^ var46)) {
               int var61 = 1926813919 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -390826989 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (366997444 ^ var46)) {
                  var61 = 818095080 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -196296751 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (425036673 ^ var46)) {
                     var61 = 431475233 ^ var46;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -79554510) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (742670281 ^ var46)) {
            int var57 = 1689425604 ^ var46;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 767745874 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (2115037118 ^ var46)) {
               var57 = 1913487081 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1710517627 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (678648012 ^ var46)) {
                  var57 = 498964892 ^ var46;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   public String decode(String var1) throws UnsupportedEncodingException {
      int var78;
      label333: {
         label332: {
            label363: {
               label330: {
                  label369: {
                     label345: {
                        var78 = 2043668388;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -830522077) {
                           var78 = 1721434122;
                           if (var1 == null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 886571091) {
                                 return null;
                              }
                              break label345;
                           }

                           label324:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78)) {
                                 case 114046600:
                                    var78 = 869822517;
                                 case 668664960:
                                    break label324;
                                 case 1198058128:
                                    break;
                                 case 1336915662:
                                 default:
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 986194882) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1654978915);

                                    throw new RuntimeException("double");
                              }
                           }

                           StringBuilder var11 = new StringBuilder();
                           StringBuilder var4 = var11;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -1631354455) {
                              var78 ^= 1921312241;
                              int var5 = (byte)(1096586692 ^ var78);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 182758946) {
                                 break label345;
                              }

                              var78 ^= 1348824001;

                              label317:
                              while (true) {
                                 int var40 = var1.length();
                                 if (var5 >= var40) {
                                    int var105 = 1105476029 ^ var78;
                                    return var4.toString();
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1982861272) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1982861272) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != (1759616226 ^ var78));

                                    int var104 = 873055854 ^ var78;
                                    throw new IOException("double");
                                 }

                                 var78 ^= 631223590;
                                 int var6 = var1.codePointAt(var5);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1523427047) {
                                    break label369;
                                 }

                                 var78 = 429136464 ^ var78;
                                 String var7 = m1777(var6);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1771211673) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1771211673) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != (606140858 ^ var78));

                                    int var100 = 183731236 ^ var78;
                                    throw new IOException("double");
                                 }

                                 var78 = 33543678 ^ var78;
                                 Map var43 = this.f1846;
                                 Integer var55 = var6;
                                 Object var44 = var43.get(var55);
                                 if (var7.equals(var44) != (751666317 ^ var78)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1718363241) {
                                       break label363;
                                    }

                                    var78 ^= 1988743981;
                                    var4.append(var7);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -769475326) {
                                       break label333;
                                    }

                                    var78 ^= 554358572;
                                    var5 += 2068742285 ^ var78;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -629930909) {
                                       break label330;
                                    }

                                    var78 = m1791(var78, 713269091);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78) != 243088402) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var79) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var78)) {
                                          case -1905721478:
                                             var78 = m1791(var78, 1129529486);
                                             break;
                                          case -751079325:
                                             var78 = 1761161581 ^ var78;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1796015352) {
                                       break label332;
                                    }

                                    var78 = 911741585 ^ var78;
                                 } else {
                                    label296:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78)) {
                                          case 114170908:
                                             var78 ^= 2121812918;
                                             break label296;
                                          case 370248056:
                                             break;
                                          case 583464716:
                                          default:
                                             break label330;
                                          case 1289468919:
                                             break label296;
                                       }
                                    }

                                    int var46 = this.f1848;
                                    int var23 = var5 + var46;
                                    int var48 = var1.length();
                                    if (var23 > var48) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -1783727654) {
                                          var78 = 903337987 ^ var78;
                                          StringBuilder var56 = new StringBuilder();
                                          String var68 = ocqitqvfka(m1788(), var78);
                                          StringBuilder var57 = var56.append(var68);
                                          String var59 = var57.append(var1).toString();
                                          UnsupportedEncodingException var24 = new UnsupportedEncodingException(var59);
                                          throw var24;
                                       }
                                       break;
                                    }

                                    label288:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78)) {
                                          case 4199223:
                                             var78 ^= 494680229;
                                             break label288;
                                          case 768519806:
                                             break;
                                          case 1573973200:
                                             break label288;
                                          case 1634957320:
                                          default:
                                             break label317;
                                       }
                                    }

                                    int var71 = this.f1848;
                                    int var61 = var5 + var71;
                                    String var8 = var1.substring(var5, var61);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 2119154930) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 2119154930) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != (121600676 ^ var78));

                                       int var10000 = 436142785 ^ var78;
                                       throw new RuntimeException("double");
                                    }

                                    var78 ^= 360114297;
                                    Map var28 = this.f1847;
                                    String var9 = (String)var28.get(var8);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -705102022) {
                                       break label363;
                                    }

                                    var78 ^= 1930581791;
                                    if (var9 == null) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 1298810817) {
                                          var78 = 1933601559 ^ var78;
                                          StringBuilder var62 = new StringBuilder();
                                          String var72 = ocqitqvfka(m1786(), var78);
                                          StringBuilder var63 = var62.append(var72);
                                          StringBuilder var64 = var63.append(var8);
                                          String var74 = ocqitqvfka(m1787(), var78);
                                          StringBuilder var65 = var64.append(var74);
                                          String var67 = var65.append(var1).toString();
                                          UnsupportedEncodingException var36 = new UnsupportedEncodingException(var67);
                                          throw var36;
                                       }
                                       break label333;
                                    }

                                    label279:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78)) {
                                          case 12555469:
                                             var78 ^= 1283521817;
                                          case 2027444613:
                                             var4.append(var9);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 695054091) {
                                                break label369;
                                             }

                                             var78 = 780363250 ^ var78;
                                             int var53 = this.f1848;
                                             var5 += var53;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1568047258) {
                                                break label332;
                                             }

                                             var78 = 1869127139 ^ var78;
                                             break label279;
                                          case 348675980:
                                          default:
                                             break label345;
                                          case 2016789581:
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 640839553) {
                                    break;
                                 }

                                 var78 = m1791(var78, 1671383432);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78) != 171720689) {
                                       throw null;
                                    }

                                    throw new IOException();
                                 } catch (IOException var80) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var78)) {
                                       case 515756409:
                                          var78 = m1791(var78, 1942603368);
                                          break;
                                       case 986194882:
                                          var78 = m1791(var78, 390559807);
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -2131500486) {
                                       break label369;
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78)) {
                                          case 188432599:
                                             var78 ^= 1093108290;
                                          case 522202522:
                                             continue label317;
                                          case 595400488:
                                             break;
                                          case 1115599048:
                                          default:
                                             break label369;
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 640839553) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (43852497 ^ var78)) {
                              int var87 = 1617008373 ^ var78;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -1631354455 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (464057656 ^ var78)) {
                                 var87 = 304690781 ^ var78;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -830522077 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (401503629 ^ var78)) {
                                    var87 = 1288652630 ^ var78;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -1783727654
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1474373139 ^ var78)) {
                                       var87 = 567445315 ^ var78;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 886571091) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (850532907 ^ var78)) {
                           int var106 = 821978272 ^ var78;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 182758946 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (470616961 ^ var78)) {
                              var106 = 835093122 ^ var78;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -2031206974 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (548513763 ^ var78)) {
                                 var106 = 2011595123 ^ var78;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -680976518 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1770684976 ^ var78)
                                    )
                                  {
                                    var106 = 579030079 ^ var78;
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -2131500486) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1648207550 ^ var78)) {
                        int var101 = 1108107069 ^ var78;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 695054091 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (807355961 ^ var78)) {
                           var101 = 1942695995 ^ var78;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -1523427047 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (379242419 ^ var78)) {
                              var101 = 365357879 ^ var78;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -629930909) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != (570153882 ^ var78));

               int var94 = 452506824 ^ var78;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -751079325) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1812214473 ^ var78)) {
                  int var97 = 516404300 ^ var78;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 1718363241 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (158044358 ^ var78)) {
                     var97 = 1758949281 ^ var78;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -705102022 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1111985463 ^ var78)) {
                        var97 = 957465292 ^ var78;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1568047258) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1393963037 ^ var78)) {
               int var91 = 1486734373 ^ var78;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -688677320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (394045053 ^ var78)) {
                  var91 = 215662259 ^ var78;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -1796015352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1246312417 ^ var78)) {
                     var91 = 203407203 ^ var78;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -769475326) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1131874773 ^ var78)) {
            int var95 = 1386467275 ^ var78;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 1298810817 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (514508480 ^ var78)) {
               var95 = 2082973701 ^ var78;
               throw new IOException("double");
            }
         }
      }
   }

   public int getEncodedCharLength() {
      int var5 = 1992170657;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1242503925) {
         return this.f1848;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1867327214) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1809951826
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1242503925
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 175644814
         );

         throw new RuntimeException();
      }
   }

   public Map<Integer, String> getOriginalToEncoded() {
      int var6 = 90655961;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 725247688) {
         return Collections.unmodifiableMap(this.f1846);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 80515794) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 630611587
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 725247688
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 555383764
         );

         throw new IllegalAccessException();
      }
   }

   private void m1775(int var1, String var2, Collection<Integer> var3, Iterator<Integer> var4, Map<Integer, String> var5) {
      int var82 = 1564782556;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -366641438) {
         label511: {
            label510: {
               label581: {
                  label507: {
                     label506: {
                        label536: {
                           var82 = 1476303420;
                           if (var1 > 0) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1074474526) {
                                 break label510;
                              }

                              var82 = 129688083;
                              Iterator var11 = var3.iterator();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1037504664) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1037504664) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 408827619);

                                 throw new IllegalAccessException("double");
                              }

                              var82 = 1992234761;

                              label486:
                              while (true) {
                                 if (var11.hasNext() == (1992234761 ^ var82)) {
                                    label466:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                          case 101861918:
                                             var82 ^= 2125035475;
                                             break label466;
                                          case 612785001:
                                          default:
                                             break label486;
                                          case 664478514:
                                             break label466;
                                          case 937503315:
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 1085474512) {
                                       var82 = m1791(var82, 616135883);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82) != 110324431) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var83) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var82)) {
                                             case -1299993325:
                                                var82 = m1791(var82, 748259308);
                                                break;
                                             case 1702420617:
                                                var82 = 1986457183 ^ var82;
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -699428238) {
                                          int var137 = 1799502063 ^ var82;
                                          return;
                                       }
                                       break label511;
                                    }
                                    break label536;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1241991093) {
                                    break label506;
                                 }

                                 var82 ^= 1327077813;
                                 int var12 = (Integer)var11.next();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -852199967) {
                                    break;
                                 }

                                 var82 ^= 1219776759;
                                 if (var4.hasNext() == (1897061963 ^ var82)) {
                                    int var121 = 1681199960 ^ var82;
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -2003373477) {
                                    break label536;
                                 }

                                 label528: {
                                    var82 = 860856716 ^ var82;
                                    int var55 = this.f1848;
                                    if (var1 == var55) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 317455930) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 317455930) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (415021927 ^ var82));

                                          int var109 = 1719660365 ^ var82;
                                          throw new IOException("double");
                                       }

                                       var82 = 1489993933 ^ var82;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -728238000) {
                                          break label510;
                                       }

                                       var82 = 797461725 ^ var82;
                                       Integer var57 = var12;
                                       if (var5.containsKey(var57) != (890942423 ^ var82)) {
                                          var82 = m1791(var82, 1091284295);
                                          break label528;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1462395207) {
                                          break label511;
                                       }

                                       var82 = 2041896678 ^ var82;
                                    } else {
                                       var82 = m1791(var82, 250811126);
                                    }

                                    byte var8 = (byte)(1286499632 ^ var82);
                                    int var59 = var1 - var8;
                                    StringBuilder var65 = new StringBuilder();
                                    StringBuilder var66 = var65.append(var2);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1702062474) {
                                       break label507;
                                    }

                                    var82 = 667762281 ^ var82;
                                    String var75 = m1777(var12);
                                    String var68 = var66.append(var75).toString();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1528470211) {
                                       break label581;
                                    }

                                    var82 = 1769870222 ^ var82;
                                    this.m1775(var59, var68, var3, var4, var5);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 283772592) {
                                       break label506;
                                    }

                                    var82 = 1107111640 ^ var82;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82) != 58889947) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var84) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var82)) {
                                          case 520319090:
                                             var82 = 433128680 ^ var82;
                                             break;
                                          case 780475352:
                                             var82 = 1608632733 ^ var82;
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -779397326) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -779397326) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (956580773 ^ var82));

                                          int var115 = 231103004 ^ var82;
                                          throw new IllegalAccessException("double");
                                       }
                                    }

                                    label435:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                          case 247457068:
                                             var82 ^= 773878902;
                                          case 494543770:
                                             break label435;
                                          case 1006327059:
                                             break;
                                          case 1856873016:
                                          default:
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1455527784) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (316718960 ^ var82));

                                             int var110 = 826581059 ^ var82;
                                             throw new IOException("double");
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1601637245) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1601637245) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (943551108 ^ var82));

                                    int var114 = 427822231 ^ var82;
                                    throw new IllegalAccessException("double");
                                 }

                                 var82 = 1934016662 ^ var82;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82) != 115500914) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var85) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var82)) {
                                       case -1224902863:
                                          var82 = m1791(var82, 1979711299);
                                          break;
                                       case 985591856:
                                          var82 = 1148686243 ^ var82;
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 419597610) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 419597610) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1983008572 ^ var82));

                                       int var113 = 1288992268 ^ var82;
                                       throw new IOException("double");
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                          case 34528527:
                                             var82 ^= 899630764;
                                             continue label486;
                                          case 286353146:
                                          default:
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 520319090) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1998997105 ^ var82)) {
                                                   int var111 = 1738286309 ^ var82;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 780475352
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (877073051 ^ var82)) {
                                                      var111 = 697135612 ^ var82;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          case 1334806794:
                                             continue label486;
                                          case 1833264718:
                                       }
                                    }
                                 }
                              }
                           } else {
                              label503:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                    case 175971626:
                                       var82 = 18634229;
                                    case 9951033:
                                       Integer var77 = (Integer)var4.next();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 149073832) {
                                          break label503;
                                       }

                                       var82 ^= 608268772;

                                       while (var5.containsKey(var77) != (626861073 ^ var82)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 719921289) {
                                             break label536;
                                          }

                                          var82 = 728395882 ^ var82;
                                          String var79 = m1777(var77);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1908057048) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1908057048) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (30678598 ^ var82));

                                             int var106 = 419589966 ^ var82;
                                             throw new IOException("double");
                                          }

                                          var82 = 845163162 ^ var82;
                                          Map var45 = this.f1846;
                                          var45.put(var77, var79);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -490998007) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1939974903) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1939167554 ^ var82)) {
                                                   int var104 = 1554458717 ^ var82;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -490998007
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (308239820 ^ var82)) {
                                                      var104 = 530985024 ^ var82;
                                                      throw new IllegalAccessException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var82 = 1956781360 ^ var82;
                                          Map var48 = this.f1847;
                                          var48.put(var79, var79);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1202396810) {
                                             break label507;
                                          }

                                          var82 = 757514282 ^ var82;
                                          if (var4.hasNext() == (1708368891 ^ var82)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 782049243) {
                                                int var103 = 1831241000 ^ var82;
                                                return;
                                             }
                                             break label581;
                                          }

                                          var82 = m1791(var82, 2062140812);
                                          var77 = (Integer)var4.next();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -103599176) {
                                             break label503;
                                          }

                                          var82 ^= 1207180649;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -965486350) {
                                             break label536;
                                          }

                                          var82 = m1791(var82, 515265085);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82) != 143165899) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var86) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var82)) {
                                                case -174412343:
                                                   var82 = m1791(var82, 792812018);
                                                   break;
                                                case 868305178:
                                                   var82 = 1468671336 ^ var82;
                                                   break;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1886363048) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -174412343) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1142807316 ^ var82)) {
                                                      int var10000 = 1069575307 ^ var82;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1886363048
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1001175262 ^ var82)) {
                                                         var10000 = 524834140 ^ var82;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             var82 = m1791(var82, 883894362);
                                          }
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                             case 140791997:
                                                var82 ^= 843277303;
                                             case 117753426:
                                                String var78 = m1777(var77);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1192083664) {
                                                   break label506;
                                                }

                                                var82 ^= 123400575;
                                                Map var36 = this.f1846;
                                                var36.put(var77, var2);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -2111458104) {
                                                   var82 = 1635003442 ^ var82;
                                                   Map var39 = this.f1847;
                                                   var39.put(var2, var78);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1987783333) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1987783333) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (2049895317 ^ var82));

                                                      int var108 = 1885471593 ^ var82;
                                                      throw new RuntimeException("double");
                                                   }

                                                   int var107 = 1086017546 ^ var82;
                                                   return;
                                                }
                                                break label536;
                                             case 517659014:
                                                break;
                                             case 741131042:
                                             default:
                                                break label536;
                                          }
                                       }
                                    case 1878772767:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1224902863) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1982257529);

                                       throw new IllegalAccessException("double");
                                    case 2007485368:
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -852199967) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (723305481 ^ var82)) {
                                 int var125 = 1937911321 ^ var82;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -103599176 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1037570359 ^ var82)
                                    )
                                  {
                                    var125 = 1467553019 ^ var82;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 149073832
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1297966876 ^ var82)) {
                                       var125 = 2035676837 ^ var82;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 1702420617
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1727559899 ^ var82)) {
                                          var125 = 1697555159 ^ var82;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -965486350) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (475332425 ^ var82)) {
                              int var129 = 685275827 ^ var82;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1299993325 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (31054571 ^ var82)) {
                                 var129 = 1447676201 ^ var82;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 1085474512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (2106063451 ^ var82)
                                    )
                                  {
                                    var129 = 426039495 ^ var82;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -2003373477
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1355909864 ^ var82)) {
                                       var129 = 1900196394 ^ var82;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -2111458104
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (781646153 ^ var82)) {
                                          var129 = 1311039738 ^ var82;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 719921289
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (354437191 ^ var82)) {
                                             var129 = 633388984 ^ var82;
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
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1192083664) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (93627372 ^ var82)) {
                           int var122 = 600527308 ^ var82;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 283772592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1376109276 ^ var82)) {
                              var122 = 1939298336 ^ var82;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1241991093 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (108811728 ^ var82)) {
                                 var122 = 2011890984 ^ var82;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1202396810) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (70725380 ^ var82)) {
                        int var119 = 2103348574 ^ var82;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 1702062474 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (903479475 ^ var82)) {
                           var119 = 1629753618 ^ var82;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 782049243) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (2083671194 ^ var82)) {
                     int var116 = 156446370 ^ var82;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 985591856 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1930876977 ^ var82)) {
                        var116 = 640887402 ^ var82;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 1528470211 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1703148531 ^ var82)) {
                           var116 = 551555315 ^ var82;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -728238000) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1907112063 ^ var82)) {
                  int var138 = 1835068556 ^ var82;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1074474526 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1537025753 ^ var82)) {
                     var138 = 1303279639 ^ var82;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1462395207) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (860381022 ^ var82)) {
               int var135 = 1170509383 ^ var82;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -699428238 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1669651392 ^ var82)) {
                  var135 = 1068709659 ^ var82;
                  throw new IOException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -366641438) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1694979408);

         throw new RuntimeException("double");
      }
   }

   @Override
   public String toString() {
      int var37;
      label155: {
         var37 = 2086847249;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -485091189) {
            var37 = 1257467244;
            StringBuilder var1 = new StringBuilder();
            StringBuilder var2 = var1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1469803362) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1469803362) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1590929861);

               throw new RuntimeException("double");
            }

            var37 = 126847548;
            Iterator var3 = this.f1846.entrySet().iterator();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1014780384) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1014780384) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 546236332
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 186909826
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 455507373
               );

               throw new RuntimeException("double");
            }

            var37 = 357290903;

            while (true) {
               if (var3.hasNext() == (357290903 ^ var37)) {
                  int var47 = 1412387591 ^ var37;
                  return var2.toString();
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1436640072) {
                  break label155;
               }

               var37 ^= 1241148353;
               Entry var4 = (Entry)var3.next();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -443694414) {
                  break label155;
               }

               var37 ^= 264765143;
               String var25 = m1777((Integer)var4.getKey());
               StringBuilder var15 = var2.append(var25);
               String var26 = ocqitqvfka(m1789(), var37);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1682820086) {
                  break label155;
               }

               var37 = 1964095502 ^ var37;
               StringBuilder var16 = var15.append(var26);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 859829369) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 859829369) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != (958051935 ^ var37));

                  int var42 = 625384905 ^ var37;
                  throw new RuntimeException("double");
               }

               var37 = 879910069 ^ var37;
               String var29 = (String)var4.getValue();
               StringBuilder var17 = var16.append(var29);
               String var30 = System.lineSeparator();
               var17.append(var30);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1867705904) {
                  break;
               }

               var37 = 470876915 ^ var37;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1881474632) {
                  break label155;
               }

               label135:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var37)) {
                     case 76379983:
                        break;
                     case 187234689:
                        var37 ^= 2083277068;
                     case 768866293:
                        break label135;
                     case 1154380835:
                     default:
                        break label155;
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var37) != 221198021) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var34) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var37)) {
                     case -1857597909:
                        var37 = 1875347727 ^ var37;
                        break;
                     case -1485631070:
                        var37 = m1791(var37, 1224803070);
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -277150128) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -277150128) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != (281522914 ^ var37));

                     int var10000 = 864472949 ^ var37;
                     throw new RuntimeException("double");
                  }

                  var37 = m1791(var37, 145011549);
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1867705904) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (785084196 ^ var37)) {
               int var40 = 12334287 ^ var37;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -485091189 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1133463352 ^ var37)) {
                  var40 = 1174094673 ^ var37;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1436640072) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1922853662 ^ var37)) {
            int var43 = 518279331 ^ var37;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -443694414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (612893943 ^ var37)) {
               var43 = 742458761 ^ var37;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1682820086 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (915805744 ^ var37)) {
                  var43 = 645672690 ^ var37;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1881474632 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1137574152 ^ var37)) {
                     var43 = 137957229 ^ var37;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      int var30 = 1540959360;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -557227006) {
         label224: {
            label199: {
               label198: {
                  var30 = 1297201945;
                  if (var1 == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1787680970) {
                        return false;
                     }
                  } else {
                     var30 = m1791(var30, 351563532);
                     if (var1 == this) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -852582230) {
                           var30 = 843721948 ^ var30;
                           return (boolean)((byte)(1810888904 ^ var30));
                        }
                        break label224;
                     }

                     label195:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                           case 229708621:
                              var30 ^= 1880587091;
                           case 676969350:
                              if (var1 instanceof C312 == (699576134 ^ var30)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1301641777) {
                                    var30 = 1466686219 ^ var30;
                                    return (boolean)((byte)(2128180301 ^ var30));
                                 }
                                 break label199;
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                                    case 13244965:
                                       var30 ^= 717266232;
                                    case 637799487:
                                       C312 var4 = (C312)var1;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 462525424) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 462525424) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (70993008 ^ var30));

                                          int var48 = 1850670850 ^ var30;
                                          throw new RuntimeException("double");
                                       }

                                       var30 = 1190277961 ^ var30;
                                       Map var12 = this.f1846;
                                       Map var23 = var4.f1846;
                                       if (var12.equals(var23) != (1166016823 ^ var30)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 738199994) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 738199994) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1952120032 ^ var30)) {
                                                   int var41 = 1092047210 ^ var30;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 2091663506
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (774372841 ^ var30)) {
                                                      var41 = 1135670322 ^ var30;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var30 = 156672675 ^ var30;
                                          Map var15 = this.f1847;
                                          Map var25 = var4.f1847;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1723145378) {
                                             break label195;
                                          }

                                          var30 ^= 1826255450;
                                          if (var15.equals(var25) != (537711054 ^ var30)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 6721137) {
                                                break label198;
                                             }

                                             var30 ^= 920369522;
                                             int var18 = this.f1848;
                                             int var27 = var4.f1848;
                                             if (var18 == var27) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1229240864) {
                                                   var30 ^= 1556116744;
                                                   byte var21 = (byte)(1243028917 ^ var30);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1354296738) {
                                                      var30 = 92444070 ^ var30;

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30) != 171046967) {
                                                            throw null;
                                                         }

                                                         throw new IOException();
                                                      } catch (IOException var31) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                                                            case 1349510712:
                                                               var30 = m1791(var30, 346317662);
                                                               break;
                                                            case 2091663506:
                                                               var30 = 1362892683 ^ var30;
                                                               break;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -179503928) {
                                                         break label224;
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                                                            case 191413137:
                                                               int var10000 = 310827954 ^ var30;
                                                               return (boolean)var21;
                                                            case 420764893:
                                                               return (boolean)var21;
                                                            case 751854306:
                                                               break;
                                                            case 1710606721:
                                                            default:
                                                               break label199;
                                                         }
                                                      }
                                                   }
                                                }
                                                break label195;
                                             }

                                             var30 ^= 823408491;
                                          } else {
                                             var30 = m1791(var30, 131042841);
                                          }
                                       } else {
                                          var30 = m1791(var30, 1648582368);
                                       }

                                       byte var53 = (byte)(667115479 ^ var30);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1041956537) {
                                          int var47 = 736893948 ^ var30;
                                          return (boolean)var53;
                                       }
                                       break label198;
                                    case 281709545:
                                       break;
                                    case 1894121392:
                                    default:
                                       break label198;
                                 }
                              }
                           case 326409062:
                           default:
                              break label195;
                           case 656272872:
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1723145378) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (873374967 ^ var30)) {
                        int var37 = 506644962 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1354296738 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1718377174 ^ var30)) {
                           var37 = 620279921 ^ var30;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1787680970 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2097399119 ^ var30)) {
                              var37 = 23305039 ^ var30;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1229240864 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (664410889 ^ var30)) {
                                 var37 = 469029097 ^ var30;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -154426773) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (386133404 ^ var30)) {
                     int var43 = 1275105003 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1041956537 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1574243029 ^ var30)) {
                        var43 = 843092802 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 6721137 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (187989531 ^ var30)) {
                           var43 = 825867151 ^ var30;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1635393880 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2111706207 ^ var30)) {
                              var43 = 812180312 ^ var30;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1301641777) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (2089638233 ^ var30));

            int var49 = 998713885 ^ var30;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 2052544787) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (440856131 ^ var30)) {
               int var50 = 1756783953 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -179503928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (412992569 ^ var30)) {
                  var50 = 96238434 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -852582230 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (883193275 ^ var30)) {
                     var50 = 901465028 ^ var30;
                     throw new IOException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -557227006) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 749598397);

         throw new IOException("double");
      }
   }

   @Override
   public int hashCode() {
      int var16 = 829653932;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1952703135) {
         var16 = 526368318;
         Object[] var4 = new Object[3];
         byte var2 = 0;
         Map var8 = this.f1846;
         var4[var2] = var8;
         byte var6 = 1;
         Map var10 = this.f1847;
         var4[var6] = var10;
         byte var7 = 2;
         int var12 = this.f1848;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -84020752) {
            var16 = 1494178118;
            Integer var13 = var12;
            var4[var7] = var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -931476942) {
               return Objects.hash(var4);
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -931476942) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1426951264);

            throw new RuntimeException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1958390544) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (759034029 ^ var16)) {
            int var10000 = 512811992 ^ var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -84020752 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1163503773 ^ var16)) {
               var10000 = 1892235694 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1952703135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1413140252 ^ var16)) {
                  var10000 = 1714608332 ^ var16;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public static C312 createConverterFromMap(Map<Integer, String> var0) {
      int var44;
      label208: {
         label207: {
            label206: {
               label218: {
                  var44 = 1527791036;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -662573598) {
                     var44 = 1005963868;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -542223647) {
                        break label218;
                     }

                     var44 = 2034306144;
                     Map var5 = Collections.unmodifiableMap(var0);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -905420029) {
                        var44 = 317528041;
                        LinkedHashMap var12 = new LinkedHashMap();
                        LinkedHashMap var6 = var12;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1754742968) {
                           var44 = 1011948538;
                           int var7 = 1;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -494346287) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -494346287) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2037283694);

                              throw new IllegalAccessException("double");
                           }

                           var44 = 1310106956;
                           Iterator var8 = var5.entrySet().iterator();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1890921058) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1890921058) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 103931270);

                              throw new IOException("double");
                           }

                           var44 = 872925200;

                           label203:
                           while (true) {
                              if (var8.hasNext() == (872925200 ^ var44)) {
                                 m1791(var44, 713207328);
                                 return new C312(var5, var6, var7);
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1606532991) {
                                 break label206;
                              }

                              var44 ^= 533615269;
                              Entry var9 = (Entry)var8.next();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1582093737) {
                                 break label218;
                              }

                              var44 = 36210943 ^ var44;
                              String var10 = m1777((Integer)var9.getKey());
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1325961809) {
                                 break label207;
                              }

                              var44 = 859160602 ^ var44;
                              Object var39 = var9.getValue();
                              var6.put(var39, var10);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -693726592) {
                                 break label206;
                              }

                              var44 = 1690228667 ^ var44;
                              int var32 = ((String)var9.getValue()).length();
                              if (var32 > var7) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -212848805) {
                                    break;
                                 }

                                 var44 ^= 124084540;
                                 var7 = ((String)var9.getValue()).length();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -931453253) {
                                    break label208;
                                 }

                                 var44 ^= 138121830;
                              } else {
                                 label162:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                       case 82646301:
                                          var44 ^= 257880922;
                                       case 1762072712:
                                          break label162;
                                       case 1980939642:
                                          break;
                                       case 2127970550:
                                       default:
                                          break label207;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1985497717) {
                                 break label208;
                              }

                              var44 = 756061169 ^ var44;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44) != 42391560) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var45) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                                    case -517789182:
                                       var44 = m1791(var44, 2001048167);
                                       break;
                                    case -237808712:
                                       var44 = 895196496 ^ var44;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1527757113) {
                                    break label218;
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                       case 68019642:
                                          var44 ^= 526794551;
                                       case 334443913:
                                          continue label203;
                                       case 1307125715:
                                          break;
                                       case 1762440525:
                                       default:
                                          break label206;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -212848805) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1469887581 ^ var44)) {
                        int var10000 = 748342829 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1754742968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (191138678 ^ var44)) {
                           var10000 = 1051448314 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -662573598 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1094817348 ^ var44)) {
                              var10000 = 1470888577 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -905420029 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1209553413 ^ var44)) {
                                 var10000 = 863156031 ^ var44;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1527757113) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1214327725 ^ var44)) {
                     int var61 = 400034315 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -542223647 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1110098668 ^ var44)) {
                        var61 = 789833793 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1582093737 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (14577032 ^ var44)) {
                           var61 = 1204345404 ^ var44;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -198495872) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1620093151 ^ var44)) {
                  int var57 = 1452368893 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -693726592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1610066598 ^ var44)) {
                     var57 = 1970130157 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -517789182 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (496922846 ^ var44)) {
                        var57 = 1628113677 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1606532991 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (788905908 ^ var44)) {
                           var57 = 890490875 ^ var44;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -237808712) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1409471751 ^ var44)) {
               int var55 = 829981972 ^ var44;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1325961809 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (108848475 ^ var44)) {
                  var55 = 194744446 ^ var44;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -931453253) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1116014123 ^ var44)) {
            int var53 = 1855431348 ^ var44;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1985497717 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (495468982 ^ var44)) {
               var53 = 1547272512 ^ var44;
               throw new IOException("double");
            }
         }
      }
   }

   public static C312 createConverterFromChars(Character[] var0, Character[] var1, Character[] var2) {
      int var12 = 300616699;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1890033704) {
         var12 = 1769659743;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1272376059) {
            var12 = 567848708;
            Integer[] var6 = m1776(var0);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 247822369) {
               var12 = 185182610;
               Integer[] var8 = m1776(var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1481460880) {
                  var12 = 1588131012;
                  Integer[] var9 = m1776(var2);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -179853790) {
                     return createConverter(var6, var8, var9);
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -179853790) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 271604698);

                  throw new RuntimeException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1481460880) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1534933053);

               throw new IOException("double");
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 247822369) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1368006613 ^ var12)) {
            int var10000 = 715149985 ^ var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1890033704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1426765021 ^ var12)) {
               var10000 = 1722041887 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1638229662 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (860489416 ^ var12)) {
                  var10000 = 162151500 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1272376059 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (527898671 ^ var12)) {
                     var10000 = 1508416546 ^ var12;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   private static Integer[] m1776(Character[] var0) {
      int var23;
      label144: {
         var23 = 1315660734;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1935351282) {
            var23 = 1878059955;
            if (ArrayUtils.isEmpty(var0)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 2139577755) {
                  return ArrayUtils.EMPTY_INTEGER_OBJECT_ARRAY;
               }
               break label144;
            }

            label141:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                  case 149071706:
                     var23 = 1043803365;
                  case 1832046913:
                     Integer[] var5 = new Integer[var0.length];
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -239507671) {
                        var23 = 2128173202 ^ var23;
                        int var6 = (byte)(1089369207 ^ var23);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 125019066) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 2088887729) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1186466395 ^ var23)) {
                                 int var33 = 1873893551 ^ var23;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 125019066 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (164270928 ^ var23)) {
                                    var33 = 934854524 ^ var23;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        var23 = 254947867 ^ var23;

                        label134:
                        while (true) {
                           int var16 = var0.length;
                           if (var6 >= var16) {
                              int var32 = 1615624922 ^ var23;
                              return var5;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 2128753506) {
                              break label144;
                           }

                           var23 = 957034753 ^ var23;
                           Integer var20 = Integer.valueOf(var0[var6]);
                           var5[var6] = var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1229210773) {
                              var23 ^= 730801076;
                              var6 += 1566069976 ^ var23;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -356342070) {
                                 var23 = m1791(var23, 998714949);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23) != 122723153) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var24) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var23)) {
                                       case 922473699:
                                          var23 = m1791(var23, 539362540);
                                          break;
                                       case 1829186416:
                                          var23 = 1264163614 ^ var23;
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 936113026) {
                                       break label144;
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                                          case 159588864:
                                             var23 ^= 153434140;
                                             continue label134;
                                          case 244219965:
                                             break;
                                          case 632321450:
                                             continue label134;
                                          case 813296557:
                                          default:
                                             break label141;
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -356342070) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (315051897 ^ var23)) {
                                 int var10000 = 655857362 ^ var23;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1229210773
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1101227184 ^ var23)) {
                                    var10000 = 1251996660 ^ var23;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }
                     break label141;
                  case 185339337:
                     break;
                  case 234608292:
                  default:
                     break label144;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1882325954) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1118752321 ^ var23)) {
               int var29 = 1030776307 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -239507671 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (473768164 ^ var23)) {
                  var29 = 954350760 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1935351282 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1195694110 ^ var23)) {
                     var29 = 200554895 ^ var23;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 936113026) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1612438968 ^ var23)) {
            int var35 = 1702396044 ^ var23;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1829186416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1854313467 ^ var23)) {
               var35 = 42577044 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 922473699 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (169651706 ^ var23)) {
                  var35 = 806795533 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 2139577755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1875849517 ^ var23)) {
                     var35 = 1632299441 ^ var23;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 2128753506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (943070240 ^ var23)) {
                        var35 = 650821202 ^ var23;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   public static C312 createConverter(Integer[] var0, Integer[] var1, Integer[] var2) {
      int var186;
      var186 = 317113338;
      label761:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1758060592) {
         label755: {
            label754: {
               label824: {
                  label752: {
                     label751: {
                        label750: {
                           label749: {
                              label748: {
                                 label747: {
                                    label746: {
                                       label745: {
                                          label744: {
                                             label781: {
                                                var186 = 2042775162;
                                                List var128 = Arrays.asList(var0);
                                                LinkedHashSet var3 = new LinkedHashSet(var128);
                                                LinkedHashSet var7 = var3;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -837667885) {
                                                   var186 = 816147204;
                                                   List var130 = Arrays.asList(var1);
                                                   LinkedHashSet var20 = new LinkedHashSet(var130);
                                                   LinkedHashSet var8 = var20;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -2060756959) {
                                                      break label781;
                                                   }

                                                   var186 = 1199807912;
                                                   List var132 = Arrays.asList(var2);
                                                   LinkedHashSet var21 = new LinkedHashSet(var132);
                                                   LinkedHashSet var9 = var21;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1008528706) {
                                                      break label744;
                                                   }

                                                   var186 = 2029089630;
                                                   LinkedHashMap var22 = new LinkedHashMap();
                                                   LinkedHashMap var10 = var22;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -947152141) {
                                                      break label745;
                                                   }

                                                   var186 = 1222069498;
                                                   LinkedHashMap var23 = new LinkedHashMap();
                                                   LinkedHashMap var11 = var23;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1186621394) {
                                                      break label745;
                                                   }

                                                   var186 = 781463447;
                                                   HashMap var24 = new HashMap();
                                                   HashMap var12 = var24;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1956740281) {
                                                      break label746;
                                                   }

                                                   var186 = 198655254;
                                                   Iterator var14 = var21.iterator();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1589242032) {
                                                      break label747;
                                                   }

                                                   for (var186 = 203046823; var14.hasNext() != (203046823 ^ var186); var186 = m1791(var186, 837742488)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1624374584) {
                                                         break label751;
                                                      }

                                                      var186 = 1254211500 ^ var186;
                                                      int var15 = (Integer)var14.next();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 920387674) {
                                                         break label754;
                                                      }

                                                      var186 = 1739750596 ^ var186;
                                                      Integer var97 = var15;
                                                      if (var7.contains(var97) == (560594127 ^ var186)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 189785721) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 189785721) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (253127737 ^ var186));

                                                            int var214 = 174530978 ^ var186;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         var186 = 1212592112 ^ var186;
                                                         IllegalArgumentException var40 = new IllegalArgumentException;
                                                         StringBuilder var140 = new StringBuilder();
                                                         String var162 = ocqitqvfka(m1780(), var186);
                                                         StringBuilder var141 = var140.append(var162);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1232771579) {
                                                            var186 = 2107771157 ^ var186;
                                                            String var164 = m1777(var15);
                                                            StringBuilder var142 = var141.append(var164);
                                                            String var165 = ocqitqvfka(m1782(), var186);
                                                            String var144 = var142.append(var165).toString();
                                                            var40.<init>(var144);
                                                            throw var40;
                                                         }
                                                         break label744;
                                                      }

                                                      var186 = m1791(var186, 1441681691);
                                                      Integer var99 = var15;
                                                      if (var8.contains(var99) == (1955048916 ^ var186)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1539477853) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1539477853) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (1607798863 ^ var186));

                                                            int var213 = 465989219 ^ var186;
                                                            throw new RuntimeException("double");
                                                         }

                                                         var186 = 1566194701 ^ var186;
                                                         IllegalArgumentException var37 = new IllegalArgumentException;
                                                         StringBuilder var133 = new StringBuilder();
                                                         String var158 = ocqitqvfka(m1779(), var186);
                                                         StringBuilder var134 = var133.append(var158);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1324125897) {
                                                            var186 = 780367083 ^ var186;
                                                            String var160 = m1777(var15);
                                                            StringBuilder var135 = var134.append(var160);
                                                            String var161 = ocqitqvfka(m1778(), var186);
                                                            String var137 = var135.append(var161).toString();
                                                            var37.<init>(var137);
                                                            throw var37;
                                                         }
                                                         break label750;
                                                      }

                                                      label590:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186)) {
                                                            case 29791309:
                                                               var186 ^= 1752628563;
                                                               break label590;
                                                            case 233079911:
                                                            default:
                                                               break label751;
                                                            case 1885310822:
                                                               break label590;
                                                            case 2000249774:
                                                         }
                                                      }

                                                      Integer var101 = var15;
                                                      String var139 = m1777(var15);
                                                      var12.put(var101, var139);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -410352584) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -410352584) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (1691803170 ^ var186));

                                                         int var10000 = 859108305 ^ var186;
                                                         throw new IOException("double");
                                                      }

                                                      var186 = 121302752 ^ var186;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -564268232) {
                                                         break label755;
                                                      }

                                                      var186 = m1791(var186, 834280891);

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186) != 37488395) {
                                                            throw null;
                                                         }

                                                         throw new IOException();
                                                      } catch (IOException var191) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var186)) {
                                                            case -200023999:
                                                               var186 = m1791(var186, 58108983);
                                                               break;
                                                            case 1401757409:
                                                               var186 = 394621923 ^ var186;
                                                               break;
                                                            default:
                                                               throw new IllegalAccessException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -274300423) {
                                                            break label745;
                                                         }
                                                      }
                                                   }

                                                   var186 = m1791(var186, 33376319);
                                                   int var42 = var8.size();
                                                   int var103 = var7.size();
                                                   if (var42 >= var103) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1866185920) {
                                                         break label744;
                                                      }

                                                      var186 = 807366500 ^ var186;
                                                      byte var178 = (byte)(1039669501 ^ var186);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -272578591) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -272578591) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (284111396 ^ var186));

                                                         int var255 = 321913953 ^ var186;
                                                         throw new IOException("double");
                                                      }

                                                      var186 = 217305619 ^ var186;
                                                      Iterator var180 = var8.iterator();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -2007083143) {
                                                         break label747;
                                                      }

                                                      var186 = 1464511028 ^ var186;
                                                      Iterator var182 = var7.iterator();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 839583451) {
                                                         break label748;
                                                      }

                                                      for (var186 = 770902 ^ var186;
                                                         var182.hasNext() != (1716167565 ^ var186);
                                                         var186 = m1791(var186, 1887413968)
                                                      ) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 844438635) {
                                                            break label824;
                                                         }

                                                         var186 = 1312093358 ^ var186;
                                                         int var183 = (Integer)var182.next();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1139980569) {
                                                            break label754;
                                                         }

                                                         var186 = 109759344 ^ var186;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 2007294617) {
                                                            break label749;
                                                         }

                                                         var186 = 814993435 ^ var186;
                                                         String var17 = m1777(var183);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -214277568) {
                                                            break label781;
                                                         }

                                                         var186 ^= 1302237645;
                                                         Integer var120 = var183;
                                                         if (var12.containsKey(var120) != (1408884101 ^ var186)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1613829078) {
                                                               break label755;
                                                            }

                                                            var186 ^= 1101629798;
                                                            Integer var126 = var183;
                                                            var10.put(var126, var17);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1836931304) {
                                                               break label750;
                                                            }

                                                            var186 = 1162017415 ^ var186;
                                                            var11.put(var17, var17);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1198165214) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1198165214) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (202947191 ^ var186));

                                                               int var232 = 827396199 ^ var186;
                                                               throw new RuntimeException("double");
                                                            }

                                                            label698:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186)) {
                                                                  case 146040563:
                                                                     var186 ^= 385168132;
                                                                     break label698;
                                                                  case 153416453:
                                                                     break;
                                                                  case 690814467:
                                                                  default:
                                                                     break label824;
                                                                  case 839264712:
                                                                     break label698;
                                                               }
                                                            }

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186) != 263225613) {
                                                                  throw null;
                                                               }

                                                               throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var187) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var186)) {
                                                                  case 255650562:
                                                                     var186 = m1791(var186, 491118517);
                                                                     break;
                                                                  case 331015009:
                                                                     var186 = m1791(var186, 2127896249);
                                                                     break;
                                                                  default:
                                                                     throw new RuntimeException("Error in hash");
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -451799382) {
                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -843180678) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (2144150421 ^ var186)) {
                                                                        int var230 = 1238158888 ^ var186;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -451799382
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1520295690 ^ var186)) {
                                                                           var230 = 266255255 ^ var186;
                                                                           throw new IllegalAccessException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            label691:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186)) {
                                                                  case 58342878:
                                                                     var186 ^= 1203537080;
                                                                  case 1057922559:
                                                                     break label691;
                                                                  case 1447899878:
                                                                     break;
                                                                  case 1690066275:
                                                                  default:
                                                                     break label752;
                                                               }
                                                            }
                                                         } else {
                                                            label720:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186)) {
                                                                  case 45371080:
                                                                     var186 ^= 1038807308;
                                                                     break label720;
                                                                  case 805729958:
                                                                     break;
                                                                  case 1324666800:
                                                                     break label720;
                                                                  case 1533040036:
                                                                  default:
                                                                     break label781;
                                                               }
                                                            }

                                                            Integer var18 = (Integer)var180.next();
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1889100875) {
                                                               break label750;
                                                            }

                                                            for (var186 = 467384131 ^ var186;
                                                               var9.contains(var18) != (1976081354 ^ var186);
                                                               var186 = 2111949678 ^ var186
                                                            ) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1371218349) {
                                                                  break label745;
                                                               }

                                                               var186 ^= 2118385119;
                                                               var18 = (Integer)var180.next();
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1549480104) {
                                                                  break label745;
                                                               }

                                                               var186 = m1791(var186, 640163336);

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186) != 141333787) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var190) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var186)) {
                                                                     case -1898880741:
                                                                        var186 = 2046000263 ^ var186;
                                                                        break;
                                                                     case 1830535401:
                                                                        var186 = 629811385 ^ var186;
                                                                        break;
                                                                     default:
                                                                        throw new IllegalAccessException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1095402784) {
                                                                     break label761;
                                                                  }
                                                               }
                                                            }

                                                            var186 = m1791(var186, 127856286);
                                                            String var19 = m1777(var18);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1833719133) {
                                                               break label745;
                                                            }

                                                            var186 = 1365180905 ^ var186;
                                                            Integer var123 = var183;
                                                            var10.put(var123, var19);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 407610857) {
                                                               break label754;
                                                            }

                                                            var186 = 1068797967 ^ var186;
                                                            var11.put(var19, var17);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -437312112) {
                                                               break label744;
                                                            }

                                                            var186 = 128131807 ^ var186;
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -654953624) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -654953624) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (1256116071 ^ var186));

                                                            int var229 = 595196783 ^ var186;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         var186 = m1791(var186, 1561528260);

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186) != 129687866) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var189) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var186)) {
                                                               case 812518730:
                                                                  var186 = 1345897716 ^ var186;
                                                                  break;
                                                               case 1037088042:
                                                                  var186 = m1791(var186, 1368331256);
                                                                  break;
                                                               default:
                                                                  throw new IllegalAccessException("Error in hash");
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1314379032) {
                                                               break label747;
                                                            }
                                                         }
                                                      }

                                                      m1791(var186, 1377203359);
                                                      return new C312(var10, var11, var178);
                                                   }

                                                   var186 = m1791(var186, 729844387);
                                                   int var44 = var8.size();
                                                   int var105 = var21.size();
                                                   int var45 = var44 - var105;
                                                   byte var106 = (byte)(644349241 ^ var186);
                                                   if (var45 < var106) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 859826649) {
                                                         break label752;
                                                      }

                                                      var186 = 534931018 ^ var186;
                                                      IllegalArgumentException var46 = new IllegalArgumentException;
                                                      StringBuilder var145 = new StringBuilder();
                                                      String var166 = ocqitqvfka(m1783(), var186);
                                                      StringBuilder var146 = var145.append(var166);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -869475447) {
                                                         int var225 = 861108737 ^ var186;
                                                         int var168 = var8.size();
                                                         int var173 = var21.size();
                                                         int var169 = var168 - var173;
                                                         String var148 = var146.append(var169).toString();
                                                         var46.<init>(var148);
                                                         throw var46;
                                                      }
                                                      break label746;
                                                   }

                                                   var186 = m1791(var186, 572845179);
                                                   int var179 = (byte)(71504193 ^ var186);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 572033536) {
                                                      break label745;
                                                   }

                                                   var186 = 728266269 ^ var186;
                                                   int var49 = var7.size();
                                                   int var108 = var21.size();
                                                   int var50 = var49 - var108;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 2036021993) {
                                                      var186 = 1698361392 ^ var186;
                                                      int var110 = var8.size();
                                                      int var150 = var21.size();
                                                      int var111 = var110 - var150;
                                                      int var181 = var50 / var111;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1351400298) {
                                                         var186 ^= 831792063;

                                                         while (true) {
                                                            int var113 = var8.size();
                                                            int var53 = var181 / var113;
                                                            byte var114 = (byte)(2072360147 ^ var186);
                                                            if (var53 < var114) {
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186)) {
                                                                     case 143721984:
                                                                        break;
                                                                     case 257127891:
                                                                        var186 ^= 96380279;
                                                                     case 487137382:
                                                                        byte var117 = (byte)(2117800356 ^ var186);
                                                                        int var13 = var179 + var117;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -237466325) {
                                                                           var186 = 1207384456 ^ var186;
                                                                           C312 var58 = new C312(var22, var23, var13);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -832487063) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -832487063) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (717278873 ^ var186));

                                                                              int var224 = 644626776 ^ var186;
                                                                              throw new IllegalAccessException("double");
                                                                           }

                                                                           var186 = 610883513 ^ var186;
                                                                           String var152 = ocqitqvfka(m1781(), var186);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -315884384) {
                                                                              var186 = 535347763 ^ var186;
                                                                              Iterator var176 = var7.iterator();
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 309194040) {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 309194040) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (789048088 ^ var186));

                                                                                 int var223 = 886749973 ^ var186;
                                                                                 throw new RuntimeException("double");
                                                                              }

                                                                              var186 = 821134732 ^ var186;
                                                                              var58.m1775(var13, var152, var8, var176, var12);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1780367015) {
                                                                                 int var222 = 1587374387 ^ var186;
                                                                                 return var58;
                                                                              }
                                                                              break label750;
                                                                           }
                                                                           break label749;
                                                                        }
                                                                        break label748;
                                                                     case 970293476:
                                                                     default:
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1454836608) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (1645395365 ^ var186));

                                                                        int var221 = 134720665 ^ var186;
                                                                        throw new RuntimeException("double");
                                                                  }
                                                               }
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -600988013) {
                                                               break label750;
                                                            }

                                                            var186 ^= 1867586574;
                                                            int var116 = var8.size();
                                                            var181 /= var116;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1499117856) {
                                                               break label750;
                                                            }

                                                            var186 = 721863146 ^ var186;
                                                            var179 += 1070754103 ^ var186;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -23901775) {
                                                               break label751;
                                                            }

                                                            var186 = m1791(var186, 1717939097);

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var186) != 232018052) {
                                                                  throw null;
                                                               }

                                                               throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var188) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var186)) {
                                                                  case -843180678:
                                                                     var186 = 233528302 ^ var186;
                                                                     break;
                                                                  case -37103645:
                                                                     var186 = 736469949 ^ var186;
                                                                     break;
                                                                  default:
                                                                     throw new RuntimeException("Error in hash");
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1562064374) {
                                                                  break label745;
                                                               }

                                                               var186 = m1791(var186, 802762131);
                                                            }
                                                         }
                                                      }
                                                      break label781;
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 2036021993) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1616013106 ^ var186)) {
                                                      int var215 = 1640698558 ^ var186;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -837667885
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1457316740 ^ var186)) {
                                                         var215 = 1379729258 ^ var186;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -214277568) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1968006220 ^ var186)) {
                                                   int var275 = 1047229516 ^ var186;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -2060756959
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (413474992 ^ var186)) {
                                                      var275 = 185291685 ^ var186;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1351400298
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1501794010 ^ var186)) {
                                                         var275 = 310180511 ^ var186;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -437312112) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (2145259834 ^ var186)) {
                                                int var271 = 1421719644 ^ var186;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1232771579
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (641459403 ^ var186)) {
                                                   var271 = 918186801 ^ var186;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1866185920
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (280348062 ^ var186)) {
                                                      var271 = 333597482 ^ var186;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1008528706
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (2013391891 ^ var186)) {
                                                         var271 = 1054515907 ^ var186;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1562064374) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (652006911 ^ var186)) {
                                             int var261 = 925813348 ^ var186;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -947152141
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (182261210 ^ var186)) {
                                                var261 = 1227050714 ^ var186;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1037088042
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1047306132 ^ var186)) {
                                                   var261 = 1198610271 ^ var186;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 572033536
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (925829712 ^ var186)) {
                                                      var261 = 1720968209 ^ var186;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1549480104
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (832844933 ^ var186)) {
                                                         var261 = 1204643512 ^ var186;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -274300423
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (44131098 ^ var186)) {
                                                            var261 = 222741244 ^ var186;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1186621394
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (25391922 ^ var186)) {
                                                               var261 = 1114926550 ^ var186;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 255650562
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (440241732 ^ var186)) {
                                                                  var261 = 859165482 ^ var186;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1833719133
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1772935065 ^ var186)) {
                                                                     var261 = 971941653 ^ var186;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1371218349
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1265000205 ^ var186)) {
                                                                        var261 = 636621169 ^ var186;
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
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -869475447) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1933636185 ^ var186)) {
                                          int var259 = 1432018629 ^ var186;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1956740281
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (217545578 ^ var186)) {
                                             var259 = 2100384983 ^ var186;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1589242032) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (450524536 ^ var186)) {
                                       int var256 = 397620151 ^ var186;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -2007083143
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1638303673 ^ var186)) {
                                          var256 = 848114544 ^ var186;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1314379032
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (145443534 ^ var186)) {
                                             var256 = 389130915 ^ var186;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 839583451) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1984996553 ^ var186)) {
                                    int var253 = 266592622 ^ var186;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -237466325
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (712055006 ^ var186)) {
                                       var253 = 1185289514 ^ var186;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1898880741) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (997722580 ^ var186)) {
                                 int var242 = 342388058 ^ var186;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 2007294617
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1080264242 ^ var186)) {
                                    var242 = 1211495834 ^ var186;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -315884384
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1046478924 ^ var186)) {
                                       var242 = 1601319574 ^ var186;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -600988013) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (2122988745 ^ var186)) {
                              int var233 = 1846195171 ^ var186;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1780367015
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1556467987 ^ var186)) {
                                 var233 = 443579033 ^ var186;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1499117856
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1250344271 ^ var186)) {
                                    var233 = 1141140407 ^ var186;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1836931304
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1995797681 ^ var186)) {
                                       var233 = 248205832 ^ var186;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1324125897
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (764499341 ^ var186)) {
                                          var233 = 1902685312 ^ var186;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1889100875
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1202651033 ^ var186)) {
                                             var233 = 745678653 ^ var186;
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
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -1536503472) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1638029194 ^ var186)) {
                           int var217 = 1420525763 ^ var186;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -200023999 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1185114452 ^ var186)) {
                              var217 = 1960894246 ^ var186;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -23901775 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1925473789 ^ var186)) {
                                 var217 = 1280016648 ^ var186;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1624374584
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1733741359 ^ var186)) {
                                    var217 = 773087987 ^ var186;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 859826649) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != (1361219665 ^ var186));

                  int var228 = 1186660364 ^ var186;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 331015009) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (2074531362 ^ var186)) {
                     int var251 = 1927416468 ^ var186;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 844438635 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1823990643 ^ var186)) {
                        var251 = 1596063330 ^ var186;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1628080323) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (882318684 ^ var186)) {
                  int var245 = 1093341590 ^ var186;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 920387674 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1397535020 ^ var186)) {
                     var245 = 1115482258 ^ var186;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1139980569 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (221791170 ^ var186)) {
                        var245 = 259207453 ^ var186;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1561937775 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1594852136 ^ var186)) {
                           var245 = 1554377564 ^ var186;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 407610857 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (938112265 ^ var186)) {
                              var245 = 1672002197 ^ var186;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 989276560 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (381582849 ^ var186)) {
                                 var245 = 492559776 ^ var186;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != -564268232) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (954413203 ^ var186)) {
               int var239 = 494150264 ^ var186;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == 1401757409 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1306940858 ^ var186)) {
                  var239 = 358175243 ^ var186;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1613829078 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (982694222 ^ var186)) {
                     var239 = 1457789015 ^ var186;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) != 1095402784) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (360792301 ^ var186)) {
            int var226 = 164276193 ^ var186;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == -1758060592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var186) == (1481999833 ^ var186)) {
               var226 = 1644286081 ^ var186;
               throw new IOException("double");
            }
         }
      }
   }

   private static String m1777(int var0) {
      int var12 = 105243271;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 841946168) {
         var12 = 457002936;
         int var4 = Character.charCount(var0);
         byte var2 = 1;
         if (var4 == var2) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -638943808) {
               return String.valueOf((char)var0);
            }
         } else {
            label42:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                  case 80138569:
                  case 1784912976:
                     char[] var9 = Character.toChars(var0);
                     return new String(var9);
                  case 206085989:
                  default:
                     break label42;
                  case 548422988:
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -638943808) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 36204117);

         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 841946168) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1054560653
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -587143062
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 102603319
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -523518344
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1833029051
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f1853[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1853[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1853[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1853[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1853[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1853[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1853[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1853[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1853[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1853[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1853[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1853[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1853[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1853[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1853[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(-4000311676394691259L).nextInt();
      f1850 = 1167714625 ^ var3;
   }

   public static String ocqitqvfka(byte[] var0, int var1) {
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
      String var29 = f1852;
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

   private static byte[] m1778() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 0};
   }

   private static byte[] m1779() {
      return new byte[]{0, 0, 0, 77, 0, 0, 0, 1};
   }

   private static byte[] m1780() {
      return new byte[]{0, 0, 0, 77, 0, 0, 0, 78};
   }

   private static byte[] m1781() {
      return new byte[]{0, 0, 0, 0, 0, 0, 0, -101};
   }

   private static byte[] m1782() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, -101};
   }

   private static byte[] m1783() {
      return new byte[]{0, 0, 0, 98, 0, 0, 0, -100};
   }

   private static byte[] m1784() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, -2};
   }

   private static byte[] m1785() {
      return new byte[]{0, 0, 0, 28, 0, 0, 1, 3};
   }

   private static byte[] m1786() {
      return new byte[]{0, 0, 0, 36, 0, 0, 1, 31};
   }

   private static byte[] m1787() {
      return new byte[]{0, 0, 0, 5, 0, 0, 1, 67};
   }

   private static byte[] m1788() {
      return new byte[]{0, 0, 0, 40, 0, 0, 1, 72};
   }

   private static byte[] m1789() {
      return new byte[]{0, 0, 0, 4, 0, 0, 1, 112};
   }

   private static byte[] m1790() {
      return new byte[]{
         49,
         21,
         55,
         115,
         50,
         82,
         56,
         88,
         54,
         20,
         57,
         89,
         48,
         93,
         51,
         76,
         54,
         22,
         52,
         76,
         55,
         67,
         50,
         86,
         56,
         22,
         54,
         19,
         57,
         83,
         48,
         93,
         51,
         24,
         54,
         88,
         52,
         86,
         55,
         68,
         50,
         19,
         56,
         83,
         54,
         90,
         57,
         84,
         48,
         93,
         51,
         92,
         54,
         83,
         52,
         30,
         55,
         16,
         50,
         95,
         56,
         95,
         54,
         71,
         57,
         67,
         48,
         18,
         51,
         90,
         54,
         83,
         52,
         90,
         55,
         81,
         50,
         70,
         56,
         69,
         54,
         81,
         57,
         23,
         48,
         87,
         51,
         86,
         54,
         85,
         52,
         86,
         55,
         84,
         50,
         90,
         56,
         88,
         54,
         83,
         57,
         23,
         48,
         83,
         51,
         84,
         54,
         70,
         52,
         81,
         55,
         81,
         50,
         81,
         56,
         83,
         54,
         64,
         57,
         23,
         48,
         86,
         51,
         87,
         54,
         83,
         52,
         74,
         55,
         16,
         50,
         93,
         56,
         89,
         54,
         64,
         57,
         23,
         48,
         81,
         51,
         87,
         54,
         88,
         52,
         77,
         55,
         81,
         50,
         90,
         56,
         88,
         54,
         20,
         57,
         16,
         49,
         116,
         54,
         85,
         55,
         94,
         57,
         17,
         56,
         93,
         49,
         88,
         54,
         64,
         55,
         16,
         57,
         68,
         56,
         64,
         49,
         82,
         54,
         20,
         55,
         23,
         57,
         85,
         56,
         92,
         49,
         23,
         54,
         90,
         55,
         95,
         57,
         69,
         56,
         19,
         49,
         82,
         54,
         90,
         55,
         83,
         57,
         94,
         56,
         87,
         49,
         82,
         54,
         19,
         55,
         16,
         57,
         93,
         56,
         90,
         49,
         68,
         54,
         64,
         55,
         16,
         57,
         83,
         56,
         86,
         49,
         84,
         54,
         85,
         55,
         69,
         57,
         66,
         56,
         86,
         49,
         23,
         54,
         91,
         55,
         66,
         57,
         88,
         56,
         84,
         49,
         94,
         54,
         90,
         55,
         81,
         57,
         93,
         56,
         19,
         49,
         86,
         54,
         88,
         55,
         64,
         57,
         89,
         56,
         82,
         49,
         85,
         54,
         81,
         55,
         68,
         57,
         17,
         56,
         87,
         49,
         88,
         54,
         81,
         55,
         67,
         57,
         17,
         56,
         93,
         49,
         88,
         54,
         64,
         55,
         16,
         57,
         82,
         56,
         92,
         49,
         89,
         54,
         64,
         55,
         81,
         57,
         88,
         56,
         93,
         49,
         23,
         54,
         19,
         51,
         19,
         57,
         123,
         53,
         69,
         53,
         68,
         51,
         77,
         51,
         25,
         54,
         93,
         48,
         84,
         55,
         69,
         57,
         86,
         57,
         22,
         53,
         81,
         53,
         67,
         51,
         25,
         51,
         85,
         54,
         80,
         48,
         84,
         55,
         64,
         57,
         71,
         57,
         22,
         53,
         68,
         53,
         64,
         51,
         86,
         51,
         25,
         54,
         80,
         48,
         91,
         55,
         80,
         57,
         92,
         57,
         82,
         53,
         89,
         53,
         89,
         51,
         94,
         51,
         25,
         54,
         86,
         48,
         93,
         55,
         82,
         57,
         65,
         57,
         87,
         53,
         83,
         53,
         67,
         51,
         92,
         51,
         75,
         54,
         70,
         48,
         21,
         55,
         27,
         57,
         86,
         57,
         78,
         53,
         83,
         53,
         91,
         51,
         76,
         51,
         93,
         54,
         92,
         48,
         91,
         55,
         84,
         57,
         19,
         57,
         66,
         53,
         88,
         53,
         88,
         51,
         74,
         51,
         92,
         54,
         21,
         48,
         92,
         55,
         93,
         57,
         19,
         57,
         66,
         53,
         88,
         53,
         82,
         51,
         25,
         51,
         30,
         54,
         81,
         48,
         90,
         55,
         19,
         57,
         93,
         57,
         89,
         53,
         68,
         53,
         23,
         51,
         92,
         51,
         87,
         54,
         86,
         48,
         90,
         55,
         87,
         57,
         86,
         57,
         17,
         53,
         16,
         53,
         91,
         51,
         80,
         51,
         74,
         54,
         65,
         48,
         28,
         55,
         31,
         57,
         19,
         57,
         84,
         53,
         69,
         53,
         67,
         51,
         25,
         51,
         81,
         54,
         84,
         48,
         70,
         55,
         19,
         49,
         22,
         54,
         22,
         53,
         94,
         55,
         89,
         54,
         17,
         50,
         115,
         57,
         87,
         54,
         70,
         48,
         94,
         55,
         80,
         50,
         94,
         57,
         31,
         54,
         71,
         48,
         18,
         55,
         82,
         50,
         89,
         57,
         86,
         54,
         87,
         48,
         18,
         55,
         81,
         50,
         94,
         57,
         91,
         54,
         92,
         48,
         86,
         55,
         93,
         50,
         94,
         57,
         95,
         54,
         19,
         48,
         84,
         55,
         91,
         50,
         66,
         57,
         24,
         54,
         20,
         49,
         96,
         50,
         91,
         52,
         92,
         48,
         78,
         55,
         65,
         49,
         80,
         50,
         86,
         52,
         77,
         48,
         83,
         55,
         85,
         49,
         21,
         50,
         70,
         52,
         77,
         48,
         68,
         55,
         88,
         49,
         91,
         50,
         82,
         52,
         25,
         48,
         65,
         55,
         88,
         49,
         65,
         50,
         93,
         52,
         86,
         48,
         67,
         55,
         69,
         49,
         21,
         50,
         81,
         52,
         92,
         48,
         85,
         55,
         94,
         49,
         81,
         50,
         92,
         52,
         87,
         48,
         81,
         55,
         17,
         49,
         29,
         49,
         28,
         50,
         21,
         52,
         80,
         48,
         88,
         55,
         17,
         49,
         98,
         51,
         90,
         52,
         93,
         49,
         79,
         50,
         64,
         49,
         82,
         51,
         87,
         52,
         76,
         49,
         82,
         50,
         84,
         49,
         23,
         51,
         81,
         52,
         86,
         49,
         83,
         50,
         16,
         49,
         88,
         51,
         82,
         52,
         24,
         49,
         68,
         50,
         68,
         49,
         69,
         51,
         93,
         52,
         86,
         49,
         80,
         50,
         16,
         49,
         64,
         51,
         92,
         52,
         81,
         49,
         91,
         50,
         85,
         49,
         23,
         51,
         80,
         52,
         93,
         49,
         84,
         50,
         95,
         49,
         83,
         51,
         93,
         52,
         86,
         49,
         80,
         50,
         16,
         49,
         20,
         48,
         29,
         50,
         8,
         48,
         18
      };
   }

   private static int m1791(int var0, int var1) {
      return var1 ^ var0;
   }
}
