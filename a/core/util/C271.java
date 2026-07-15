package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.Format;
import java.text.MessageFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Locale.Category;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C271 extends MessageFormat {
   private static final long serialVersionUID = -2362048321261811743L;
   private static final int f1578 = 31;
   private static final String f1579 = "";
   private static final char f1580 = ',';
   private static final char f1581 = '}';
   private static final char f1582 = '{';
   private static final char f1583 = '\'';
   private String f1584;
   private final Map<String, ? extends C44> f1585;
   private static int f1586;
   private transient int f1587;
   private static String[] f1588 = new String[15];

   public C271(String var1) {
      int var8 = 601457641;
      Locale var5 = Locale.getDefault(Category.FORMAT);
      this(var1, var5);
      m1394(var8, 364984331);
      var8 = 907590626;
      this.f1587 = 263754151 ^ f1586;
      var8 = m1394(var8, 1849845751);
      int var10000 = 376561493 ^ var8;
   }

   public C271(String var1, Locale var2) {
      int var9 = 288610645;
      this(var1, var2, null);
      m1394(var9, 1629645048);
      var9 = 1880207789;
      this.f1587 = 263754151 ^ f1586;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
            case 153237550:
               var9 = 1082927652;
            case 364647082:
               int var10000 = 1933901207 ^ var9;
               return;
            case 1198032272:
               break;
            case 1805230739:
            default:
               throw new RuntimeException();
         }
      }
   }

   public C271(String var1, Map<String, ? extends C44> var2) {
      Locale var7 = Locale.getDefault(Category.FORMAT);
      this(var1, var7, var2);
      int var10 = 1452466975;
      this.f1587 = 263754151 ^ f1586;
      var10 = m1394(var10, 1481920299);
      int var10000 = 727568840 ^ var10;
   }

   public C271(String var1, Locale var2, Map<String, ? extends C44> var3) {
      int var14 = 714497610;
      super("");
      m1394(var14, 385418829);
      this.f1587 = 263754151 ^ f1586;
      this.setLocale(var2);
      this.f1585 = var3;
      this.applyPattern(var1);
   }

   @Override
   public String toPattern() {
      int var5 = 1008198858;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -524343727) {
         return this.f1584;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -524343727) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1342110331
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -564542351
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1573039393
         );

         throw new IllegalAccessException();
      }
   }

   @Override
   public final void applyPattern(String var1) {
      int var167;
      label843: {
         label842: {
            label841: {
               label925: {
                  label839: {
                     label926: {
                        label837: {
                           label836: {
                              label835: {
                                 label927: {
                                    label928: {
                                       label832: {
                                          label831: {
                                             label830: {
                                                label829: {
                                                   label828: {
                                                      label868: {
                                                         var167 = 1081948004;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 65649442) {
                                                            var167 = 1931423085;
                                                            if (this.f1585 == null) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1728484501) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1728484501) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 406474092);

                                                                  throw new RuntimeException("double");
                                                               }

                                                               var167 = 1119966794;
                                                               super.applyPattern(var1);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 369799762) {
                                                                  var167 = 69791720;
                                                                  String var122 = super.toPattern();
                                                                  this.f1584 = var122;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 558333760) {
                                                                     return;
                                                                  }

                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 558333760) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 989724446);

                                                                  throw new RuntimeException("double");
                                                               }
                                                               break label835;
                                                            }

                                                            var167 = m1394(var167, 1939795676);
                                                            ArrayList var16 = new ArrayList();
                                                            ArrayList var5 = var16;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 68033928) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 68033928) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (68941463 ^ var167));

                                                               int var241 = 36372178 ^ var167;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var167 = 165661934 ^ var167;
                                                            ArrayList var17 = new ArrayList();
                                                            ArrayList var6 = var17;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1257274104) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1257274104) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1810566195 ^ var167));

                                                               int var240 = 1411127980 ^ var167;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var167 = 670517888 ^ var167;
                                                            int var124 = var1.length();
                                                            StringBuilder var18 = new StringBuilder(var124);
                                                            StringBuilder var7 = var18;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1967795961) {
                                                               break label868;
                                                            }

                                                            var167 = 1375709722 ^ var167;
                                                            byte var125 = (byte)(2136403909 ^ var167);
                                                            ParsePosition var19 = new ParsePosition(var125);
                                                            ParsePosition var8 = var19;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -88637909) {
                                                               break label828;
                                                            }

                                                            var167 = 1737155003 ^ var167;
                                                            char[] var9 = var1.toCharArray();
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -958368784) {
                                                               break label829;
                                                            }

                                                            var167 = 956130504 ^ var167;
                                                            int var10 = (byte)(539060918 ^ var167);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 17520049) {
                                                               break label830;
                                                            }

                                                            var167 = 2128152267 ^ var167;

                                                            label825:
                                                            while (true) {
                                                               int var24 = var8.getIndex();
                                                               int var87 = var1.length();
                                                               if (var24 >= var87) {
                                                                  var167 = m1394(var167, 1757523844);
                                                                  String var114 = var7.toString();
                                                                  super.applyPattern(var114);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1311891511) {
                                                                     break label831;
                                                                  }

                                                                  var167 = 487923560 ^ var167;
                                                                  String var142 = super.toPattern();
                                                                  String var116 = this.m1378(var142, var6);
                                                                  this.f1584 = var116;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1499915401) {
                                                                     break label832;
                                                                  }

                                                                  var167 ^= 1567168123;
                                                                  if (this.m1383(var5) == (1984285418 ^ var167)) {
                                                                     m1394(var167, 913381249);
                                                                     return;
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1305585837) {
                                                                     break label928;
                                                                  }

                                                                  var167 = 810675853 ^ var167;
                                                                  Format[] var149 = this.getFormats();
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 815866682) {
                                                                     break label927;
                                                                  }

                                                                  var167 = 2095887325 ^ var167;
                                                                  int var150 = (byte)(989370298 ^ var167);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -674972207) {
                                                                     break label835;
                                                                  }

                                                                  var167 = 1628475226 ^ var167;
                                                                  Iterator var151 = var5.iterator();
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -549402878) {
                                                                     var167 = 1432381758 ^ var167;

                                                                     while (var151.hasNext() != (243823070 ^ var167)) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1950584560) {
                                                                           break label836;
                                                                        }

                                                                        var167 = 1392289630 ^ var167;
                                                                        Format var152 = (Format)var151.next();
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -475614206) {
                                                                           break label837;
                                                                        }

                                                                        var167 = 398385358 ^ var167;
                                                                        if (var152 != null) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1582412402) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1582412402) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1568720621 ^ var167));

                                                                              int var206 = 1703406941 ^ var167;
                                                                              throw new RuntimeException("double");
                                                                           }

                                                                           var167 = 123101775 ^ var167;
                                                                           var149[var150] = var152;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1692573706) {
                                                                              break label868;
                                                                           }

                                                                           var167 = 261122989 ^ var167;
                                                                        } else {
                                                                           var167 = m1394(var167, 147196386);
                                                                        }

                                                                        var150 += 1124876205 ^ var167;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 409075042) {
                                                                           break label926;
                                                                        }

                                                                        label646:
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                              case 31979601:
                                                                                 var167 ^= 1571337059;
                                                                                 break label646;
                                                                              case 324222472:
                                                                                 break;
                                                                              case 1534595451:
                                                                              default:
                                                                                 break label839;
                                                                              case 1837593837:
                                                                                 break label646;
                                                                           }
                                                                        }

                                                                        try {
                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167) != 190762613) {
                                                                              throw null;
                                                                           }

                                                                           throw new IOException();
                                                                        } catch (IOException var157) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                              case -1189389152:
                                                                                 var167 = 994523470 ^ var167;
                                                                                 break;
                                                                              case -182163848:
                                                                                 var167 = 851500565 ^ var167;
                                                                                 break;
                                                                              default:
                                                                                 throw new IOException("Error in hash");
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1663211217) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1663211217) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (803840898 ^ var167));

                                                                              int var208 = 1313431879 ^ var167;
                                                                              throw new IllegalAccessException("double");
                                                                           }

                                                                           var167 = 585900804 ^ var167;
                                                                        }
                                                                     }

                                                                     var167 = 867601010 ^ var167;
                                                                     super.setFormats(var149);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -369631903) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -369631903) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (2008245590 ^ var167));

                                                                        int var219 = 305902221 ^ var167;
                                                                        throw new RuntimeException("double");
                                                                     }

                                                                     int var218 = 2097817287 ^ var167;
                                                                     return;
                                                                  }
                                                                  break;
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -138189846) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -138189846) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (2135951892 ^ var167));

                                                                  int var203 = 1006665629 ^ var167;
                                                                  throw new IllegalAccessException("double");
                                                               }

                                                               var167 = 1401961069 ^ var167;
                                                               int var89 = var8.getIndex();
                                                               char var26 = var9[var89];
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26 ^ var167)) {
                                                                  case 167389703:
                                                                     label818:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                           case 167390167:
                                                                              var167 ^= 1298446739;
                                                                           case 428461122:
                                                                              break label818;
                                                                           case 988536105:
                                                                           default:
                                                                              break label925;
                                                                           case 1964014025:
                                                                        }
                                                                     }

                                                                     var10 += 1074589570 ^ var167;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 6781978) {
                                                                        break label925;
                                                                     }

                                                                     var167 ^= 1780187384;
                                                                     this.m1379(var1, var8);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1354464217) {
                                                                        break label926;
                                                                     }

                                                                     var167 = 1100149864 ^ var167;
                                                                     int var11 = var8.getIndex();
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1546442907) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1546442907) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (697635138 ^ var167));

                                                                        int var198 = 1219748581 ^ var167;
                                                                        throw new IOException("double");
                                                                     }

                                                                     var167 = 605651979 ^ var167;
                                                                     ParsePosition var128 = this.m1380(var8);
                                                                     int var12 = this.m1376(var1, var128);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 2095118530) {
                                                                        break label830;
                                                                     }

                                                                     var167 ^= 1568159920;
                                                                     byte var92 = (byte)(316942291 ^ var167);
                                                                     StringBuilder var33 = var7.append((char)var92);
                                                                     var33.append(var12);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1759429312) {
                                                                        break label925;
                                                                     }

                                                                     var167 = 1518780926 ^ var167;
                                                                     this.m1379(var1, var8);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1125593778) {
                                                                        break label927;
                                                                     }

                                                                     var167 = 1088121873 ^ var167;
                                                                     Format var13 = null;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1171018296) {
                                                                        break label841;
                                                                     }

                                                                     var167 = 659613024 ^ var167;
                                                                     String var14 = null;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 2135652665) {
                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 2135652665) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1443875246 ^ var167)) {
                                                                              int var193 = 331652925 ^ var167;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -96892590
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1082269953 ^ var167)) {
                                                                                 var193 = 651857541 ^ var167;
                                                                                 throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     var167 = 1076629270 ^ var167;
                                                                     int var96 = var8.getIndex();
                                                                     char var39 = var9[var96];
                                                                     byte var97 = (byte)(1875206173 ^ var167);
                                                                     if (var39 == var97) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 2116747659) {
                                                                           break label829;
                                                                        }

                                                                        var167 = 1257973243 ^ var167;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 703737425) {
                                                                           break label830;
                                                                        }

                                                                        var167 = 1063218565 ^ var167;
                                                                        ParsePosition var131 = this.m1380(var8);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -754367880) {
                                                                           break label841;
                                                                        }

                                                                        var167 = 1167933353 ^ var167;
                                                                        var14 = this.m1377(var1, var131);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -2048206) {
                                                                           break label926;
                                                                        }

                                                                        var167 = 618783819 ^ var167;
                                                                        var13 = this.m1375(var14);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -655385237) {
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -655385237) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1150486785 ^ var167));

                                                                           int var192 = 1530534934 ^ var167;
                                                                           throw new IOException("double");
                                                                        }

                                                                        var167 = 2017628095 ^ var167;
                                                                        if (var13 == null) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 452714640) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 452714640) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (945594881 ^ var167));

                                                                              int var184 = 1773442965 ^ var167;
                                                                              throw new RuntimeException("double");
                                                                           }

                                                                           var167 = 965882284 ^ var167;
                                                                           byte var100 = (byte)(986533266 ^ var167);
                                                                           StringBuilder var46 = var7.append((char)var100);
                                                                           var46.append(var14);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -697668111) {
                                                                              break label829;
                                                                           }

                                                                           var167 ^= 2139538858;
                                                                        } else {
                                                                           var167 = m1394(var167, 1175778310);
                                                                        }
                                                                     } else {
                                                                        label808:
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                              case 143525275:
                                                                                 var167 ^= 714008613;
                                                                                 break label808;
                                                                              case 862411100:
                                                                                 break;
                                                                              case 1003653352:
                                                                              default:
                                                                                 break label837;
                                                                              case 1469183817:
                                                                                 break label808;
                                                                           }
                                                                        }
                                                                     }

                                                                     var5.add(var13);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 710688930) {
                                                                        break label831;
                                                                     }

                                                                     var167 = 1712464959 ^ var167;
                                                                     String var123;
                                                                     if (var13 == null) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 449667417) {
                                                                           break label925;
                                                                        }

                                                                        var167 = 2127620649 ^ var167;
                                                                        var123 = null;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -330682350) {
                                                                           break label842;
                                                                        }

                                                                        label786:
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                              case 87665194:
                                                                                 var167 ^= 1515444578;
                                                                              case 405349084:
                                                                                 break label786;
                                                                              case 1007304990:
                                                                                 break;
                                                                              case 1789198454:
                                                                              default:
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -364878869) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (524645828 ^ var167));

                                                                                 int var185 = 1052131591 ^ var167;
                                                                                 throw new IOException("double");
                                                                           }
                                                                        }

                                                                        try {
                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167) != 123531952) {
                                                                              throw null;
                                                                           }

                                                                           throw new RuntimeException();
                                                                        } catch (RuntimeException var156) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                              case -387195166:
                                                                                 var167 = m1394(var167, 630933472);
                                                                                 break;
                                                                              case 1054145280:
                                                                                 var167 = m1394(var167, 2136777564);
                                                                                 break;
                                                                              default:
                                                                                 throw new IOException("Error in hash");
                                                                           }
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1003363869) {
                                                                           break label828;
                                                                        }

                                                                        var167 = 1149035822 ^ var167;
                                                                     } else {
                                                                        label795:
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                              case 75341514:
                                                                                 var167 ^= 1507232438;
                                                                                 break label795;
                                                                              case 253640624:
                                                                              default:
                                                                                 break label830;
                                                                              case 989170345:
                                                                                 break;
                                                                              case 1082453239:
                                                                                 break label795;
                                                                           }
                                                                        }

                                                                        var123 = var14;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -730254101) {
                                                                           break label926;
                                                                        }

                                                                        var167 = 1182138255 ^ var167;
                                                                     }

                                                                     var6.add(var123);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -405354351) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -405354351) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1147496047 ^ var167));

                                                                        int var189 = 340622831 ^ var167;
                                                                        throw new IllegalAccessException("double");
                                                                     }

                                                                     var167 = 878078494 ^ var167;
                                                                     int var53 = var5.size();
                                                                     if (var53 != var10) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1164286048) {
                                                                           var167 = 868613074 ^ var167;
                                                                           String var132 = jxkmyabtbi(m1387(), m1384(), var167);
                                                                           IllegalArgumentException var54 = new IllegalArgumentException(var132);
                                                                           throw var54;
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1164286048) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1200733391 ^ var167)) {
                                                                              int var187 = 792968686 ^ var167;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -615889167
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (869986487 ^ var167)) {
                                                                                 var187 = 1693434481 ^ var167;
                                                                                 throw new IOException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     label777:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                           case 13537867:
                                                                              var167 ^= 892797388;
                                                                              break label777;
                                                                           case 1399109500:
                                                                           default:
                                                                              break label928;
                                                                           case 1667789921:
                                                                              break;
                                                                           case 2127348161:
                                                                              break label777;
                                                                        }
                                                                     }

                                                                     int var56 = var6.size();
                                                                     if (var56 != var10) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -321022463) {
                                                                           var167 = 111747426 ^ var167;
                                                                           String var133 = jxkmyabtbi(m1385(), m1384(), var167);
                                                                           IllegalArgumentException var57 = new IllegalArgumentException(var133);
                                                                           throw var57;
                                                                        }
                                                                        break label836;
                                                                     }

                                                                     label769:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                           case 123574223:
                                                                              var167 ^= 243213166;
                                                                              break label769;
                                                                           case 201639257:
                                                                           default:
                                                                              break label832;
                                                                           case 554982525:
                                                                              break;
                                                                           case 2024141937:
                                                                              break label769;
                                                                        }
                                                                     }

                                                                     int var107 = var8.getIndex();
                                                                     char var59 = var9[var107];
                                                                     byte var108 = (byte)(870617555 ^ var167);
                                                                     if (var59 != var108) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1624994447) {
                                                                           var167 = 1483084080 ^ var167;
                                                                           StringBuilder var134 = new StringBuilder();
                                                                           String var145 = jxkmyabtbi(m1386(), m1384(), var167);
                                                                           StringBuilder var135 = var134.append(var145);
                                                                           String var137 = var135.append(var11).toString();
                                                                           IllegalArgumentException var60 = new IllegalArgumentException(var137);
                                                                           throw var60;
                                                                        }
                                                                        break label926;
                                                                     }

                                                                     var167 = m1394(var167, 2133403539);
                                                                     break;
                                                                  case 167389794:
                                                                     var167 = 896883929 ^ var167;
                                                                     this.m1381(var1, var8, var7);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1058515383) {
                                                                        break label843;
                                                                     }

                                                                     var167 = 888497930 ^ var167;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1732472344) {
                                                                        break label842;
                                                                     }

                                                                     label627:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                           case 151148609:
                                                                              var167 ^= 1906336190;
                                                                              break label627;
                                                                           case 333890873:
                                                                           default:
                                                                              break label842;
                                                                           case 1379191139:
                                                                              break label627;
                                                                           case 1637377953:
                                                                        }
                                                                     }

                                                                     try {
                                                                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167) != 45868410) {
                                                                           throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                     } catch (IllegalAccessException var159) {
                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                           case -364878869:
                                                                              var167 = m1394(var167, 1118934517);
                                                                              break;
                                                                           case 1318919355:
                                                                              var167 = m1394(var167, 1445607967);
                                                                              break;
                                                                           default:
                                                                              throw new IllegalAccessException("Error in hash");
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -3355583) {
                                                                           break label843;
                                                                        }

                                                                        var167 = m1394(var167, 1627518453);
                                                                        continue;
                                                                     }
                                                                  default:
                                                                     var167 ^= 1101389869;
                                                               }

                                                               int var139 = var8.getIndex();
                                                               char var110 = var9[var139];
                                                               var7.append(var110);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1718465002) {
                                                                  break label839;
                                                               }

                                                               var167 = 1052508914 ^ var167;
                                                               this.m1380(var8);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1819433349) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1819433349) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1869482721 ^ var167));

                                                                  int var186 = 204275563 ^ var167;
                                                                  throw new RuntimeException("double");
                                                               }

                                                               label681:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                     case 230439968:
                                                                        var167 ^= 758547941;
                                                                        break label681;
                                                                     case 1306894913:
                                                                        break;
                                                                     case 1322893794:
                                                                        break label681;
                                                                     case 1749533178:
                                                                     default:
                                                                        break label927;
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167) != 144289798) {
                                                                     throw null;
                                                                  }

                                                                  throw new IOException();
                                                               } catch (IOException var158) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var167)) {
                                                                     case -96892590:
                                                                        var167 = m1394(var167, 250427247);
                                                                        break;
                                                                     case 1285101336:
                                                                        var167 = m1394(var167, 1480139942);
                                                                        break;
                                                                     default:
                                                                        throw new IllegalAccessException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1924124118) {
                                                                     break label868;
                                                                  }

                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var167)) {
                                                                        case 238632335:
                                                                           var167 ^= 257059384;
                                                                           continue label825;
                                                                        case 1057917035:
                                                                        default:
                                                                           break label835;
                                                                        case 1197340207:
                                                                           continue label825;
                                                                        case 2089403098:
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -549402878) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (740943088 ^ var167)) {
                                                               int var204 = 1599716357 ^ var167;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 65649442
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (7815990 ^ var167)) {
                                                                  var204 = 1426254411 ^ var167;
                                                                  throw new IllegalAccessException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1924124118) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1518217129 ^ var167)) {
                                                            int var236 = 452555385 ^ var167;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1692573706
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (2131955242 ^ var167)) {
                                                               var236 = 1201568515 ^ var167;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1967795961
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (329034604 ^ var167)) {
                                                                  var236 = 284761213 ^ var167;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -644571887
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1631347587 ^ var167)) {
                                                                     var236 = 410298743 ^ var167;
                                                                     throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1003363869) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (297480569 ^ var167)) {
                                                         int var234 = 1859650775 ^ var167;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -88637909
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (23562589 ^ var167)) {
                                                            var234 = 115700535 ^ var167;
                                                            throw new RuntimeException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 27716442) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1633739509 ^ var167)) {
                                                      int var230 = 2059926430 ^ var167;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -697668111
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (2041929856 ^ var167)) {
                                                         var230 = 422337984 ^ var167;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -958368784
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (88229687 ^ var167)) {
                                                            var230 = 2018283642 ^ var167;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 2116747659
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (293782071 ^ var167)) {
                                                               var230 = 1997232455 ^ var167;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 703737425) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1146099794 ^ var167)) {
                                                   int var226 = 2039096977 ^ var167;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 17520049
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (665831536 ^ var167)) {
                                                      var226 = 2094621223 ^ var167;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1285101336
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1431126611 ^ var167)) {
                                                         var226 = 1625048706 ^ var167;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 2095118530
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (285770660 ^ var167)) {
                                                            var226 = 390173668 ^ var167;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1311891511) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1591559056 ^ var167)) {
                                                int var224 = 1151200329 ^ var167;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 710688930
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1264930253 ^ var167)) {
                                                   var224 = 1863844699 ^ var167;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1499915401) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (504798532 ^ var167));

                                       int var223 = 166501790 ^ var167;
                                       throw new IOException("double");
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1305585837) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1038939645 ^ var167));

                                    int var222 = 428631976 ^ var167;
                                    throw new RuntimeException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 815866682) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (668199866 ^ var167)) {
                                       int var220 = 632095884 ^ var167;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1125593778
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1213045671 ^ var167)) {
                                          var220 = 1787207062 ^ var167;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 369799762) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1858792778 ^ var167)) {
                                    int var242 = 1263366384 ^ var167;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -674972207
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (178516669 ^ var167)) {
                                       var242 = 613436041 ^ var167;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -321022463) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (2059478005 ^ var167)) {
                                 int var216 = 1419281679 ^ var167;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1950584560
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1887875910 ^ var167)) {
                                    var216 = 707343409 ^ var167;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -475614206) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1709109997 ^ var167));

                        int var215 = 1807506032 ^ var167;
                        throw new IOException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 409075042) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1584478013 ^ var167)) {
                           int var209 = 849201688 ^ var167;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1544815859 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (724516726 ^ var167)) {
                              var209 = 1798965550 ^ var167;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1624994447 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (983925977 ^ var167)
                                 )
                               {
                                 var209 = 1044279096 ^ var167;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1354464217
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (325880985 ^ var167)) {
                                    var209 = 451161264 ^ var167;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -730254101
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1901936439 ^ var167)) {
                                       var209 = 1996192742 ^ var167;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -2048206
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1119836531 ^ var167)) {
                                          var209 = 2081164327 ^ var167;
                                          throw new IOException();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1718465002) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != (1702940233 ^ var167));

                  int var207 = 362808711 ^ var167;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -1759429312) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (389541835 ^ var167)) {
                     int var199 = 1603076347 ^ var167;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1189389152 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (505345496 ^ var167)) {
                        var199 = 1119656103 ^ var167;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 6781978 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1352828243 ^ var167)) {
                           var199 = 1767135619 ^ var167;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 449667417 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1596252221 ^ var167)) {
                              var199 = 751363118 ^ var167;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -387195166) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1842772183 ^ var167)) {
                  int var195 = 2082229476 ^ var167;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -754367880 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1411748470 ^ var167)) {
                     var195 = 363841816 ^ var167;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == 1171018296 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1066469751 ^ var167)) {
                        var195 = 582062519 ^ var167;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != 1732472344) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1670332509 ^ var167)) {
               int var190 = 1112991742 ^ var167;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -330682350 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (489475671 ^ var167)) {
                  var190 = 799084982 ^ var167;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) != -3355583) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1828070970 ^ var167)) {
            int var10000 = 971640550 ^ var167;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == -1058515383 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var167) == (1049618302 ^ var167)) {
               var10000 = 1579107026 ^ var167;
               throw new RuntimeException("double");
            }
         }
      }
   }

   @Override
   public void setFormat(int var1, Format var2) {
      int var6 = 652651558;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 926245169) {
         UnsupportedOperationException var3 = new UnsupportedOperationException();
         throw var3;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 926245169) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 706672862
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1165842711
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 208283983
         );

         throw new RuntimeException();
      }
   }

   @Override
   public void setFormatByArgumentIndex(int var1, Format var2) {
      int var6 = 155229978;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1241839824) {
         UnsupportedOperationException var3 = new UnsupportedOperationException();
         throw var3;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1320680213) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 58270437
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1241839824
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1249785624
         );

         throw new IllegalAccessException();
      }
   }

   @Override
   public void setFormats(Format[] var1) {
      int var5 = 319046767;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1742593160) {
         UnsupportedOperationException var2 = new UnsupportedOperationException();
         throw var2;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1167458325) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2137388331
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1742593160
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1929660848
         );

         throw new IOException();
      }
   }

   @Override
   public void setFormatsByArgumentIndex(Format[] var1) {
      int var5 = 1901364635;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1968952101) {
         UnsupportedOperationException var2 = new UnsupportedOperationException();
         throw var2;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1968952101) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1472287623
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 521464641
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1110737766
         );

         throw new RuntimeException();
      }
   }

   @Override
   public boolean equals(Object var1) {
      int var33 = 474109704;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -502089664) {
         var33 = 2107217798;
         if (var1 == this) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -322126797) {
               return true;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -322126797) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1740154402);

               throw new IllegalAccessException("double");
            }
         } else {
            var33 = m1394(var33, 1555548590);
            if (var1 == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 158527809) {
                  var33 = 1127339469 ^ var33;
                  return (boolean)((byte)(1646234597 ^ var33));
               }
            } else {
               var33 = 715342663 ^ var33;
               Class var7 = this.getClass();
               Class var25 = var1.getClass();
               if (Objects.equals(var7, var25) == (193797487 ^ var33)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1550379896) {
                     var33 = 153918514 ^ var33;
                     return (boolean)((byte)(44138845 ^ var33));
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1550379896) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1347849038 ^ var33)) {
                        int var47 = 797305718 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 958642371 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2019087675 ^ var33)) {
                           var47 = 720972344 ^ var33;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               var33 = 1276071932 ^ var33;
               C271 var4 = (C271)var1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1007850650) {
                  label137: {
                     var33 = 1915623938 ^ var33;
                     String var13 = this.f1584;
                     String var27 = var4.f1584;
                     if (Objects.equals(var13, var27) == (900483217 ^ var33)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1386068855) {
                           var33 = 1205224664 ^ var33;
                           return (boolean)((byte)(1920601161 ^ var33));
                        }
                     } else {
                        label101:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                              case 134084916:
                                 var33 ^= 2046285348;
                                 break label137;
                              case 853058788:
                              default:
                                 break label101;
                              case 940662854:
                                 break;
                              case 1646785787:
                                 break label137;
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1386068855) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (325767698 ^ var33));

                     int var46 = 64027462 ^ var33;
                     throw new RuntimeException("double");
                  }

                  if (super.equals(var1) != (1281072821 ^ var33)) {
                     int var45 = 729803181 ^ var33;
                     Map var20 = this.f1585;
                     Map var30 = var4.f1585;
                     return Objects.equals(var20, var30);
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1658647978) {
                     var33 = 730623571 ^ var33;
                     return (boolean)((byte)(1742205158 ^ var33));
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1658647978) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (1987032283 ^ var33));

                  int var44 = 1332909653 ^ var33;
                  throw new IllegalAccessException("double");
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 158527809) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (845259630 ^ var33)) {
                  int var10000 = 879668143 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -145729134 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (508785278 ^ var33)) {
                     var10000 = 1211642936 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1007850650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (858688454 ^ var33)) {
                        var10000 = 802543403 ^ var33;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -502089664) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1108659215);

         throw new IOException("double");
      }
   }

   @Override
   public int hashCode() {
      int var24;
      label46: {
         var24 = 1939578866;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1663238253) {
            var24 = 33167169;
            int var3 = super.hashCode();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 265337352) {
               break label46;
            }

            var24 = 958272700;
            byte var5 = 31;
            int var6 = var5 * var3;
            int var14 = Objects.hashCode(this.f1585);
            int var19 = var6 + var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -923752991) {
               break label46;
            }

            var24 = 1797113779;
            byte var8 = 31;
            int var9 = var8 * var19;
            int var18 = Objects.hashCode(this.f1584);
            int var20 = var9 + var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1492008347) {
               return var20;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1663238253) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1330689320 ^ var24)) {
               int var10000 = 562309400 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1492008347 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (139850306 ^ var24)) {
                  var10000 = 813694356 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 699564977 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (421757638 ^ var24)) {
                     var10000 = 1837262981 ^ var24;
                     throw new IOException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 265337352) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1666827302 ^ var24)) {
            int var27 = 2093762951 ^ var24;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -923752991 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (2021193868 ^ var24)) {
               var27 = 2002229034 ^ var24;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private Format m1375(String var1) {
      int var40;
      label135: {
         label134: {
            label142: {
               var40 = 86801185;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 694409480) {
                  var40 = 1211074016;
                  if (this.f1585 == null) {
                     m1394(var40, 1984144602);
                     return null;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1098657538) {
                     break label142;
                  }

                  var40 = 216633252;
                  String var6 = var1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1733066016) {
                     break label134;
                  }

                  var40 = 1226181258;
                  String var7 = null;
                  label128:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1219515474) {
                     var40 = 1918299531;
                     byte var3 = 44;
                     int var8 = var1.indexOf(var3);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -1833472933) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -1833472933) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1460300476);

                        throw new IOException("double");
                     }

                     var40 = 1893549850;
                     if (var8 > 0) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -2031470381) {
                           break label128;
                        }

                        var40 = 191986365;
                        byte var30 = 0;
                        var6 = var1.substring(var30, var8).trim();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1535890920) {
                           break label142;
                        }

                        var40 = 1091540098;
                        byte var35 = 1;
                        int var32 = var8 + var35;
                        var7 = var1.substring(var32).trim();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 142386194) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 142386194) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1470760992);

                           throw new IOException("double");
                        }

                        var40 = 1061481877;
                     } else {
                        label113:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40)) {
                              case 8232596:
                                 break label113;
                              case 179095839:
                                 var40 = 1061481877;
                                 break label113;
                              case 1291191770:
                              default:
                                 break label135;
                              case 1987833909:
                           }
                        }
                     }

                     Map var23 = this.f1585;
                     C44 var9 = (C44)var23.get(var6);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -98079575) {
                        var40 ^= 1923493922;
                        if (var9 == null) {
                           int var49 = 1938750605 ^ var40;
                           return null;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1863773626) {
                           int var48 = 1046175444 ^ var40;
                           Locale var37 = this.getLocale();
                           return var9.getFormat(var6, var7, var37);
                        }
                        break label135;
                     }
                     break label134;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -211744303) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (410346612 ^ var40)) {
                     int var10000 = 688306755 ^ var40;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 694409480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1872662438 ^ var40)) {
                        var10000 = 1335303952 ^ var40;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -2031470381 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (865408952 ^ var40)) {
                           var10000 = 1019350372 ^ var40;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1219515474 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1649534049 ^ var40)) {
                              var10000 = 327796879 ^ var40;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1535890920) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1254477561 ^ var40)) {
                  int var52 = 1524736672 ^ var40;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1098657538 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1489160911 ^ var40)) {
                     var52 = 1669305591 ^ var40;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -98079575) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (189855338 ^ var40)) {
               int var50 = 664696911 ^ var40;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1733066016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (990623651 ^ var40)) {
                  var50 = 820165372 ^ var40;
                  throw new IOException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1863773626) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != (1199910296 ^ var40));

      int var47 = 1832595405 ^ var40;
      throw new IllegalAccessException("double");
   }

   private int m1376(String var1, ParsePosition var2) {
      int var38;
      int var82;
      label665: {
         label666: {
            label667: {
               label651: {
                  label582: {
                     label581: {
                        label652: {
                           label579: {
                              label653: {
                                 label577: {
                                    label576: {
                                       label610: {
                                          var82 = 1402269492;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1666745950) {
                                             var82 = 1261514160;
                                             int var8 = var2.getIndex();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 1502178690) {
                                                var82 = 1798355265;
                                                this.m1379(var1, var2);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1501940235) {
                                                   break label610;
                                                }

                                                var82 = 648663223;
                                                StringBuilder var15 = new StringBuilder();
                                                StringBuilder var9 = var15;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 894338489) {
                                                   break label576;
                                                }

                                                var82 = 1210315141;
                                                byte var10 = 0;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1092586538) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1092586538) {
                                                      }
                                                   } while (
                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1397573134
                                                         || mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 606582905
                                                         || mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1113230885
                                                   );

                                                   throw new IllegalAccessException("double");
                                                }

                                                var82 = 1224757147;

                                                label573:
                                                while (true) {
                                                   if (var10 == (1224757147 ^ var82)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1208122586) {
                                                         break label652;
                                                      }

                                                      var82 ^= 1369956997;
                                                      int var19 = var2.getIndex();
                                                      int var49 = var1.length();
                                                      if (var19 < var49) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -985831184) {
                                                            break;
                                                         }

                                                         var82 ^= 769640505;
                                                         int var51 = var2.getIndex();
                                                         char var11 = var1.charAt(var51);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1413273287) {
                                                            break label653;
                                                         }

                                                         label611: {
                                                            var82 ^= 2058106513;
                                                            if (Character.isWhitespace(var11) != (1339315126 ^ var82)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 2124586418) {
                                                                  break label652;
                                                               }

                                                               var82 = 767132363 ^ var82;
                                                               this.m1379(var1, var2);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 326011883) {
                                                                  break label667;
                                                               }

                                                               var82 = 1539934779 ^ var82;
                                                               int var54 = var2.getIndex();
                                                               var11 = var1.charAt(var54);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -853353935) {
                                                                  break label576;
                                                               }

                                                               var82 = 8111652 ^ var82;
                                                               byte var55 = (byte)(970956110 ^ var82);
                                                               if (var11 != var55) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -822285551) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -822285551) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1346962276 ^ var82));

                                                                     int var100 = 1393946418 ^ var82;
                                                                     throw new IllegalAccessException("double");
                                                                  }

                                                                  var82 = 673948794 ^ var82;
                                                                  byte var56 = (byte)(301218149 ^ var82);
                                                                  if (var11 != var56) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1885222720) {
                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1885222720) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (25084293 ^ var82)) {
                                                                              int var98 = 1862332918 ^ var82;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1835596335
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1216984764 ^ var82)) {
                                                                                 var98 = 2053618009 ^ var82;
                                                                                 throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     var82 = 2036366628 ^ var82;
                                                                     var10 = (byte)(1754547261 ^ var82);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1151476195) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1151476195) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1463807091 ^ var82));

                                                                        int var97 = 72268683 ^ var82;
                                                                        throw new RuntimeException("double");
                                                                     }

                                                                     var82 = 422059883 ^ var82;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1914512709) {
                                                                        break label667;
                                                                     }

                                                                     label543:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                                                           case 207388996:
                                                                              var82 ^= 1139719149;
                                                                              break label543;
                                                                           case 537996594:
                                                                              break;
                                                                           case 1015417892:
                                                                           default:
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -186745208) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (714700671 ^ var82));

                                                                              int var10000 = 29629546 ^ var82;
                                                                              throw new IOException("double");
                                                                           case 1280812464:
                                                                              break label543;
                                                                        }
                                                                     }

                                                                     try {
                                                                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82) != 25207098) {
                                                                           throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                     } catch (IllegalAccessException var84) {
                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var82)) {
                                                                           case -1835596335:
                                                                              var82 = 1328804775 ^ var82;
                                                                              break;
                                                                           case -205261598:
                                                                              var82 = 588868993 ^ var82;
                                                                              break;
                                                                           default:
                                                                              throw new RuntimeException("Error in hash");
                                                                        }
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -351758101) {
                                                                        break label666;
                                                                     }

                                                                     var82 = m1394(var82, 2023711295);
                                                                     break label611;
                                                                  }

                                                                  label560:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                                                        case 46743402:
                                                                           var82 ^= 1818612016;
                                                                        case 452645249:
                                                                           break label560;
                                                                        case 1171562746:
                                                                        default:
                                                                           break label582;
                                                                        case 1385237882:
                                                                     }
                                                                  }
                                                               } else {
                                                                  var82 = 1145992522 ^ var82;
                                                               }
                                                            } else {
                                                               label554:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                                                     case 178990564:
                                                                        var82 ^= 843430814;
                                                                        break label554;
                                                                     case 222695687:
                                                                     default:
                                                                        break label610;
                                                                     case 1515601086:
                                                                        break label554;
                                                                     case 1883839045:
                                                                  }
                                                               }
                                                            }

                                                            label536: {
                                                               byte var58 = (byte)(2106714116 ^ var82);
                                                               if (var11 != var58) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -326155965) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -326155965) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1028809353 ^ var82));

                                                                     int var105 = 170603534 ^ var82;
                                                                     throw new RuntimeException("double");
                                                                  }

                                                                  var82 ^= 1993729018;
                                                                  byte var59 = (byte)(189008815 ^ var82);
                                                                  if (var11 != var59) {
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                                                           case 71297221:
                                                                              break;
                                                                           case 97770914:
                                                                              var82 ^= 1645136644;
                                                                           case 476040875:
                                                                              break label536;
                                                                           case 680632872:
                                                                           default:
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1804423093) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1565200239 ^ var82));

                                                                              int var104 = 1302580762 ^ var82;
                                                                              throw new RuntimeException("double");
                                                                        }
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1512070800) {
                                                                     break;
                                                                  }

                                                                  var82 ^= 1980821097;
                                                               } else {
                                                                  var82 = m1394(var82, 12914067);
                                                               }

                                                               if (var9.length() > (2102715835 ^ var82)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -358142501) {
                                                                     break label651;
                                                                  }

                                                                  var82 ^= 1013416073;

                                                                  try {
                                                                     var38 = Integer.parseInt(var9.toString());
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 161163666) {
                                                                        break label665;
                                                                     }
                                                                     break label610;
                                                                  } catch (NumberFormatException var85) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var82)) {
                                                                        case 161163666:
                                                                           var82 ^= 315560150;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1612468446) {
                                                                              break label577;
                                                                           }

                                                                           var82 ^= 985052466;
                                                                           break;
                                                                        default:
                                                                           throw new IOException("Error in hash");
                                                                     }
                                                                  }
                                                               } else {
                                                                  var82 = m1394(var82, 337519981);
                                                               }
                                                            }

                                                            byte var44;
                                                            if (Character.isDigit(var11) != (1766506710 ^ var82)) {
                                                               var82 = m1394(var82, 2081079692);
                                                               var44 = (byte)(356516186 ^ var82);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1442837808) {
                                                                  break label581;
                                                               }

                                                               var82 = 50078430 ^ var82;
                                                            } else {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1247151795) {
                                                                  break label582;
                                                               }

                                                               var82 = 988704691 ^ var82;
                                                               var44 = (byte)(1403301732 ^ var82);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1658488022) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1658488022) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (331453772 ^ var82));

                                                                  int var109 = 926885966 ^ var82;
                                                                  throw new IOException("double");
                                                               }

                                                               label519:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                                                     case 34553975:
                                                                        var82 ^= 1998608490;
                                                                        break label519;
                                                                     case 626907921:
                                                                     default:
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -205261598) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1574652272 ^ var82));

                                                                        int var106 = 1396774488 ^ var82;
                                                                        throw new RuntimeException("double");
                                                                     case 1777498263:
                                                                        break label519;
                                                                     case 1919119336:
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82) != 113359401) {
                                                                     throw null;
                                                                  }

                                                                  throw new IllegalAccessException();
                                                               } catch (IllegalAccessException var83) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var82)) {
                                                                     case -186745208:
                                                                        var82 = 116564836 ^ var82;
                                                                        break;
                                                                     case 606582905:
                                                                        var82 = 1022204858 ^ var82;
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1018468952) {
                                                                  break label666;
                                                               }

                                                               label511:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                                                     case 256662263:
                                                                        var82 ^= 265637681;
                                                                        break label511;
                                                                     case 289994155:
                                                                     default:
                                                                        break label666;
                                                                     case 1082410704:
                                                                        break;
                                                                     case 1996147715:
                                                                        break label511;
                                                                  }
                                                               }
                                                            }

                                                            var10 = var44;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1109320672) {
                                                               break;
                                                            }

                                                            var82 = 1225687710 ^ var82;
                                                            var9.append(var11);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -174782254) {
                                                               break label581;
                                                            }

                                                            var82 = 1531760696 ^ var82;
                                                         }

                                                         this.m1380(var2);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 804489488) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 804489488) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (417117874 ^ var82));

                                                            int var112 = 1573969762 ^ var82;
                                                            throw new RuntimeException("double");
                                                         }

                                                         label448:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                                               case 94277617:
                                                                  var82 ^= 1423252285;
                                                               case 589346708:
                                                                  break label448;
                                                               case 769870472:
                                                                  break;
                                                               case 1892817484:
                                                               default:
                                                                  break label579;
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82) != 222579895) {
                                                               throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var86) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var82)) {
                                                               case -1990504198:
                                                                  var82 = 1673274302 ^ var82;
                                                                  break;
                                                               case -1804423093:
                                                                  var82 = 1075388328 ^ var82;
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1799729911) {
                                                               break label653;
                                                            }

                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                                                  case 33893424:
                                                                     var82 ^= 2073495098;
                                                                     continue label573;
                                                                  case 466053919:
                                                                  default:
                                                                     break label651;
                                                                  case 947221593:
                                                                     break;
                                                                  case 1608456510:
                                                                     continue label573;
                                                               }
                                                            }
                                                         }
                                                      }

                                                      var82 ^= 1999699895;
                                                   } else {
                                                      label474:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var82)) {
                                                            case 225497916:
                                                               var82 ^= 647437618;
                                                               break label474;
                                                            case 345904901:
                                                               break;
                                                            case 631064413:
                                                            default:
                                                               break label577;
                                                            case 1667883067:
                                                               break label474;
                                                         }
                                                      }
                                                   }

                                                   if (var10 == (1872188073 ^ var82)) {
                                                      var82 = 463226729 ^ var82;
                                                      StringBuilder var62 = new StringBuilder();
                                                      String var72 = jxkmyabtbi(m1388(), m1384(), var82);
                                                      StringBuilder var63 = var62.append(var72);
                                                      String var65 = var63.append(var8).toString();
                                                      IllegalArgumentException var46 = new IllegalArgumentException(var65);
                                                      throw var46;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 2092602699) {
                                                      var82 = 629510760 ^ var82;
                                                      IllegalArgumentException var47 = new IllegalArgumentException;
                                                      StringBuilder var66 = new StringBuilder();
                                                      String var74 = jxkmyabtbi(m1389(), m1384(), var82);
                                                      StringBuilder var67 = var66.append(var74);
                                                      StringBuilder var68 = var67.append(var8);
                                                      String var76 = jxkmyabtbi(m1390(), m1384(), var82);
                                                      StringBuilder var69 = var68.append(var76);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 1352009226) {
                                                         int var129 = 473825269 ^ var82;
                                                         int var79 = var2.getIndex();
                                                         String var78 = var1.substring(var8, var79);
                                                         String var71 = var69.append(var78).toString();
                                                         var47.<init>(var71);
                                                         throw var47;
                                                      }
                                                      break label579;
                                                   }
                                                   break label653;
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1109320672) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (439120972 ^ var82)) {
                                                int var117 = 1656702698 ^ var82;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 1512070800
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (187423656 ^ var82)) {
                                                   var117 = 209054500 ^ var82;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -985831184
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1838476660 ^ var82)) {
                                                      var117 = 497715507 ^ var82;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 1502178690
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (753088879 ^ var82)) {
                                                         var117 = 1892646407 ^ var82;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1666745950
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (272026544 ^ var82)) {
                                                            var117 = 734079894 ^ var82;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1501940235) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1531682035 ^ var82)) {
                                             int var132 = 63736226 ^ var82;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 161163666
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (2122182186 ^ var82)) {
                                                var132 = 170919608 ^ var82;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 894338489) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (615654733 ^ var82)) {
                                          int var130 = 231486296 ^ var82;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -853353935
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1699168240 ^ var82)) {
                                             var130 = 1294294642 ^ var82;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1612468446) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1873220052 ^ var82));

                                 int var124 = 1850129079 ^ var82;
                                 throw new IOException("double");
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1799729911) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (610981434 ^ var82)) {
                                    int var125 = 1511692574 ^ var82;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1413273287
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1149901268 ^ var82)) {
                                       var125 = 1721997202 ^ var82;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 2092602699
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (878665199 ^ var82)) {
                                          var125 = 583283965 ^ var82;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1352009226) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1819815229 ^ var82));

                           int var128 = 1604864010 ^ var82;
                           throw new IllegalAccessException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1208122586) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (839128018 ^ var82)) {
                              int var122 = 1974345279 ^ var82;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == 2124586418 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (2136253777 ^ var82)) {
                                 var122 = 1212751142 ^ var82;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1604801021) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (115978289 ^ var82)) {
                           int var113 = 163785322 ^ var82;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -444273253 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1634980556 ^ var82)) {
                              var113 = 424574968 ^ var82;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -174782254 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1115412061 ^ var82)) {
                                 var113 = 429856940 ^ var82;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1442837808
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1537258402 ^ var82)) {
                                    var113 = 415008510 ^ var82;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1247151795) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1392307493 ^ var82));

                  int var110 = 364998815 ^ var82;
                  throw new IllegalAccessException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -358142501) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != (1355696896 ^ var82));

               int var111 = 856049641 ^ var82;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 326011883) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (1082424975 ^ var82)) {
                  int var101 = 1870437183 ^ var82;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1317406302 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (62403173 ^ var82)) {
                     var101 = 556309663 ^ var82;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1914512709 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (9198744 ^ var82)) {
                        var101 = 1691434047 ^ var82;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -351758101) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (467367469 ^ var82)) {
               int var107 = 1556090940 ^ var82;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1018468952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == (2040349478 ^ var82)) {
                  var107 = 1509272407 ^ var82;
                  throw new IOException("double");
               }
            }
         }
      }

      var82 = 1032059009 ^ var82;
      return var38;
   }

   private String m1377(String var1, ParsePosition var2) {
      int var6;
      int var49;
      label395: {
         label394: {
            label393: {
               label392: {
                  label391: {
                     label390: {
                        label429: {
                           label413: {
                              var49 = 781425682;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1956438161) {
                                 var49 = 2086396730;
                                 var6 = var2.getIndex();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -488695341) {
                                    var49 = 555433473;
                                    this.m1379(var1, var2);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 148500489) {
                                       var49 = 226971361;
                                       int var7 = var2.getIndex();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1815770888) {
                                          break label413;
                                       }

                                       var49 = 1674495083;
                                       int var8 = 1;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 511058779) {
                                          break label429;
                                       }

                                       var49 = 91684358;

                                       label386:
                                       while (true) {
                                          int var15 = var2.getIndex();
                                          int var30 = var1.length();
                                          if (var15 >= var30) {
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                                   case 85953363:
                                                      var49 ^= 2106956431;
                                                   case 786748629:
                                                      break label395;
                                                   case 1540130790:
                                                      break;
                                                   case 2120012229:
                                                   default:
                                                      break label429;
                                                }
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 733474864) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 733474864) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1189659206 ^ var49)) {
                                                   int var85 = 1485781169 ^ var49;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1630187643
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1538270213 ^ var49)) {
                                                      var85 = 250093878 ^ var49;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var49 ^= 557473591;
                                          int var32 = var2.getIndex();
                                          char var18 = var1.charAt(var32);
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18 ^ var49)) {
                                             case 106191923:
                                                var49 = 1881958122 ^ var49;
                                                var8 += 1415628762 ^ var49;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1559871782) {
                                                   break label390;
                                                }

                                                var49 = 452178443 ^ var49;
                                                this.m1380(var2);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1956359810) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1956359810) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (478199176 ^ var49));

                                                   int var82 = 733939094 ^ var49;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var49 = 1634804572 ^ var49;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 2131932257) {
                                                   break label386;
                                                }

                                                var49 = m1394(var49, 1832772078);

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 26292626) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var52) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                                                      case -1841712990:
                                                         var49 = m1394(var49, 791221174);
                                                         break;
                                                      case 385727250:
                                                         var49 = 1068602048 ^ var49;
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -344904429) {
                                                      break label386;
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                                         case 50664839:
                                                            var49 ^= 2014895012;
                                                            continue label386;
                                                         case 1085405281:
                                                            break;
                                                         case 1360592903:
                                                         default:
                                                            break label413;
                                                         case 1766989720:
                                                            continue label386;
                                                      }
                                                   }
                                                }
                                             case 106191958:
                                                label383:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                                      case 106191874:
                                                         var49 ^= 764643962;
                                                         break label383;
                                                      case 379886735:
                                                      default:
                                                         break label391;
                                                      case 673880576:
                                                         break;
                                                      case 2145746404:
                                                         break label383;
                                                   }
                                                }

                                                this.m1382(var1, var2);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1324964440) {
                                                   break label386;
                                                }

                                                var49 ^= 125243202;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1967202376) {
                                                   break label392;
                                                }

                                                var49 = m1394(var49, 1316048592);

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 228949981) {
                                                      throw null;
                                                   }

                                                   throw new IllegalAccessException();
                                                } catch (IllegalAccessException var51) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                                                      case 113989322:
                                                         var49 = 255425995 ^ var49;
                                                         break;
                                                      case 1630187643:
                                                         var49 = 600129821 ^ var49;
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 2130753682) {
                                                      break label394;
                                                   }

                                                   var49 ^= 1251404052;
                                                   break;
                                                }
                                             case 106192079:
                                                label371:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                                      case 106191874:
                                                         var49 ^= 591731246;
                                                         break label371;
                                                      case 659722370:
                                                      default:
                                                         break label392;
                                                      case 961908283:
                                                         break;
                                                      case 1404492168:
                                                         break label371;
                                                   }
                                                }

                                                var8 += -118078240 ^ var49;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 944625912) {
                                                   break label386;
                                                }

                                                var49 ^= 1201717188;
                                                if (var8 == (1084818651 ^ var49)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 88614618) {
                                                      int var64 = 600229949 ^ var49;
                                                      int var44 = var2.getIndex();
                                                      return var1.substring(var7, var44);
                                                   }
                                                   break label394;
                                                }

                                                var49 = m1394(var49, 1419922357);
                                                this.m1380(var2);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1604682896) {
                                                   break label393;
                                                }

                                                var49 = 186977496 ^ var49;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -109961808) {
                                                   break label391;
                                                }

                                                var49 = 243930907 ^ var49;

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 36599211) {
                                                      throw null;
                                                   }

                                                   throw new IllegalAccessException();
                                                } catch (IllegalAccessException var50) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                                                      case -1927109272:
                                                         var49 = m1394(var49, 549679068);
                                                         break;
                                                      case 1741377888:
                                                         var49 = 1033785693 ^ var49;
                                                         break;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1959142519) {
                                                      break label394;
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                                         case 263729741:
                                                            var49 ^= 873579895;
                                                            continue label386;
                                                         case 792068286:
                                                            break;
                                                         case 889454539:
                                                            continue label386;
                                                         case 1123260309:
                                                         default:
                                                            break label394;
                                                      }
                                                   }
                                                }
                                             default:
                                                var49 = m1394(var49, 620933263);
                                                this.m1380(var2);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 175148528) {
                                                   break label390;
                                                }

                                                var49 = 1736276928 ^ var49;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 832263155) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 832263155) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (1198529960 ^ var49));

                                                   int var10000 = 11876537 ^ var49;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var49 = 329437451 ^ var49;

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 63581859) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var53) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                                                      case -1754433894:
                                                         var49 = m1394(var49, 1066259871);
                                                         break;
                                                      case -1399989333:
                                                         var49 = 418496569 ^ var49;
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1795414627) {
                                                      break label393;
                                                   }

                                                   var49 = 1746306378 ^ var49;
                                                }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1841712990) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (283899837 ^ var49)) {
                                    int var73 = 130657204 ^ var49;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -344904429
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (613121571 ^ var49)) {
                                       var73 = 686572309 ^ var49;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1324964440
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1308149486 ^ var49)) {
                                          var73 = 281468381 ^ var49;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 2131932257
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1282163942 ^ var49)) {
                                             var73 = 725270557 ^ var49;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1754433894
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1130202246 ^ var49)) {
                                                var73 = 507632694 ^ var49;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1956438161
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (210161187 ^ var49)) {
                                                   var73 = 1272234267 ^ var49;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 944625912
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1323363491 ^ var49)) {
                                                      var73 = 1060683128 ^ var49;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 148500489
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (2037693406 ^ var49)) {
                                                         var73 = 193451791 ^ var49;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -488695341
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1202984811 ^ var49)) {
                                                            var73 = 579031590 ^ var49;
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
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1815770888) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (1597157811 ^ var49));

                           int var89 = 1360503930 ^ var49;
                           throw new IOException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 511058779) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (2141454886 ^ var49)) {
                              int var87 = 769088627 ^ var49;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1741377888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1047172933 ^ var49)) {
                                 var87 = 212380885 ^ var49;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1559871782) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (562498735 ^ var49)) {
                           int var83 = 1135312351 ^ var49;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 175148528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1233536956 ^ var49)) {
                              var83 = 190559033 ^ var49;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 577046921) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1396482248 ^ var49)) {
                        int var65 = 537796831 ^ var49;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -109961808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1655646600 ^ var49)) {
                           var65 = 1497774729 ^ var49;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 461268787) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1160291798 ^ var49)) {
                     int var71 = 422278083 ^ var49;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1967202376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (186178907 ^ var49)) {
                        var71 = 833277787 ^ var49;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1795414627) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1464792094 ^ var49)) {
                  int var62 = 1661956513 ^ var49;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1604682896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (3291921 ^ var49)) {
                     var62 = 1163392739 ^ var49;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1959142519) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1040358114 ^ var49)) {
               int var67 = 271597550 ^ var49;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 113989322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1029789316 ^ var49)) {
                  var67 = 1986077719 ^ var49;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 2130753682 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1803470171 ^ var49)) {
                     var67 = 1826633198 ^ var49;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 88614618 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (583094780 ^ var49)) {
                        var67 = 1291650470 ^ var49;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }
      }

      StringBuilder var38 = new StringBuilder();
      String var45 = jxkmyabtbi(m1391(), m1384(), var49);
      StringBuilder var39 = var38.append(var45);
      String var41 = var39.append(var6).toString();
      IllegalArgumentException var16 = new IllegalArgumentException(var41);
      throw var16;
   }

   private String m1378(String var1, ArrayList<String> var2) {
      int var68 = 338767135;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -1584830216) {
         var68 = 468094218;
         if (!this.m1383(var2)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -550213552) {
               return var1;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -550213552) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1649111122);

            throw new RuntimeException("double");
         }

         label444:
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var68)) {
               case 101624485:
                  var68 = 2041542420;
               case 660720162:
                  label491: {
                     label492: {
                        label430: {
                           label429: {
                              label493: {
                                 label427: {
                                    label426: {
                                       label461: {
                                          int var58 = var1.length();
                                          byte var6 = (byte)(2041542422 ^ var68);
                                          int var59 = var58 * var6;
                                          StringBuilder var15 = new StringBuilder(var59);
                                          StringBuilder var8 = var15;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -847529821) {
                                             var68 = 754294219 ^ var68;
                                             byte var60 = (byte)(1432021727 ^ var68);
                                             ParsePosition var16 = new ParsePosition(var60);
                                             ParsePosition var9 = var16;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -1428728070) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -1428728070) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != (736006127 ^ var68));

                                                int var110 = 829278711 ^ var68;
                                                throw new RuntimeException("double");
                                             }

                                             var68 = 1052148078 ^ var68;
                                             int var10 = (byte)(-1810656178 ^ var68);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1600347531) {
                                                break label461;
                                             }

                                             var68 = 1419069192 ^ var68;
                                             int var11 = (byte)(1064905913 ^ var68);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -70687287) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -70687287) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != (1852200235 ^ var68));

                                                int var103 = 516720326 ^ var68;
                                                throw new IOException("double");
                                             }

                                             var68 = 1948714921 ^ var68;

                                             label423:
                                             while (true) {
                                                int var20 = var9.getIndex();
                                                int var45 = var1.length();
                                                if (var20 >= var45) {
                                                   m1394(var68, 33762075);
                                                   return var8.toString();
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1525766274) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1525766274) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != (1018958585 ^ var68));

                                                   int var102 = 776935908 ^ var68;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var68 = 512001785 ^ var68;
                                                int var47 = var9.getIndex();
                                                char var12 = var1.charAt(var47);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -1361744054) {
                                                   break label426;
                                                }

                                                label451: {
                                                   var68 ^= 193120101;
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12 ^ var68)) {
                                                      case 113971443:
                                                         var68 ^= 386360217;
                                                         this.m1381(var1, var9, var8);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1257785514) {
                                                            break label461;
                                                         }

                                                         var68 ^= 1717844233;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 2044297441) {
                                                            break label492;
                                                         }

                                                         var68 = m1394(var68, 1423259920);

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var68) != 1919593) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var69) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var68)) {
                                                               case -546289565:
                                                                  var68 = 630876528 ^ var68;
                                                                  break;
                                                               case 1131156736:
                                                                  var68 = m1394(var68, 1444537052);
                                                                  break;
                                                               default:
                                                                  throw new IllegalAccessException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -207420446) {
                                                            break label430;
                                                         }

                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var68)) {
                                                               case 117515396:
                                                                  var68 ^= 1475427608;
                                                                  break label451;
                                                               case 674928827:
                                                               default:
                                                                  break label423;
                                                               case 1873865898:
                                                                  break label451;
                                                               case 1971045910:
                                                            }
                                                         }
                                                      case 113971558:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var68)) {
                                                               case 83347804:
                                                                  break;
                                                               case 113971255:
                                                                  var68 ^= 610161040;
                                                               case 1466079786:
                                                                  var11 += 2047228701 ^ var68;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -802039581) {
                                                                     break label461;
                                                                  }

                                                                  var68 = 901383946 ^ var68;
                                                                  byte var50 = (byte)(1337736301 ^ var68);
                                                                  StringBuilder var31 = var8.append((char)var50);
                                                                  ParsePosition var64 = this.m1380(var9);
                                                                  int var52 = this.m1376(var1, var64);
                                                                  var31.append(var52);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 2111955122) {
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1777825456) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (2106381337 ^ var68)) {
                                                                           int var92 = 1887353426 ^ var68;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == 2111955122
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1278790298 ^ var68)) {
                                                                              var92 = 2047556893 ^ var68;
                                                                              throw new RuntimeException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  var68 = 1644010587 ^ var68;
                                                                  byte var53 = (byte)(776052812 ^ var68);
                                                                  if (var11 == var53) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1913455209) {
                                                                        break label429;
                                                                     }

                                                                     var68 = 1752475546 ^ var68;
                                                                     var10 += 1177880534 ^ var68;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 833109690) {
                                                                        break label427;
                                                                     }

                                                                     var68 = 1264487353 ^ var68;
                                                                     String var13 = (String)var2.get(var10);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1801216880) {
                                                                        break label491;
                                                                     }

                                                                     var68 = 1372227095 ^ var68;
                                                                     if (var13 != null) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -452439094) {
                                                                           break label493;
                                                                        }

                                                                        var68 = 2145112716 ^ var68;
                                                                        byte var55 = (byte)(595253465 ^ var68);
                                                                        StringBuilder var39 = var8.append((char)var55);
                                                                        var39.append(var13);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 467060649) {
                                                                           break label491;
                                                                        }

                                                                        var68 = 2024000072 ^ var68;
                                                                     } else {
                                                                        var68 = m1394(var68, 125311172);
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -557279766) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -557279766) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != (133207213 ^ var68));

                                                                        int var86 = 958111782 ^ var68;
                                                                        throw new IllegalAccessException("double");
                                                                     }

                                                                     var68 = m1394(var68, 187794930);

                                                                     try {
                                                                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var68) != 214103489) {
                                                                           throw null;
                                                                        }

                                                                        throw new RuntimeException();
                                                                     } catch (RuntimeException var70) {
                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var68)) {
                                                                           case -2025538950:
                                                                              var68 = m1394(var68, 1289646934);
                                                                              break;
                                                                           case 1777825456:
                                                                              var68 = 285739727 ^ var68;
                                                                              break;
                                                                           default:
                                                                              throw new RuntimeException("Error in hash");
                                                                        }
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -508092216) {
                                                                        break label461;
                                                                     }

                                                                     var68 = m1394(var68, 364099965);
                                                                  } else {
                                                                     var68 = 667221289 ^ var68;
                                                                  }
                                                                  break label451;
                                                               case 1603500793:
                                                               default:
                                                                  break label426;
                                                            }
                                                         }
                                                      case 113971562:
                                                         label414:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var68)) {
                                                               case 47953662:
                                                               default:
                                                                  break label492;
                                                               case 113971255:
                                                                  var68 ^= 1851094668;
                                                               case 717406496:
                                                                  break label414;
                                                               case 1914471652:
                                                            }
                                                         }

                                                         var11 += -806165505 ^ var68;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -2140610559) {
                                                            break label426;
                                                         }

                                                         var68 ^= 1848780204;
                                                         break;
                                                      default:
                                                         label366:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var68)) {
                                                               case 113971255:
                                                                  var68 ^= 6771488;
                                                                  break label366;
                                                               case 817762969:
                                                                  break;
                                                               case 1478985817:
                                                                  break label366;
                                                               case 1863869403:
                                                               default:
                                                                  break label427;
                                                            }
                                                         }
                                                   }

                                                   var8.append(var12);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -235287198) {
                                                      break label493;
                                                   }

                                                   var68 = 1828051095 ^ var68;
                                                   this.m1380(var9);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -1772680743) {
                                                      break label429;
                                                   }

                                                   var68 = 995081311 ^ var68;
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1277881120) {
                                                   break;
                                                }

                                                label344:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var68)) {
                                                      case 41053556:
                                                         var68 ^= 402853928;
                                                      case 429918452:
                                                         break label344;
                                                      case 1198542019:
                                                         break;
                                                      case 1322090441:
                                                      default:
                                                         break label430;
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var68) != 32777285) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var71) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var68)) {
                                                      case -1942853024:
                                                         var68 = m1394(var68, 753010764);
                                                         break;
                                                      case -1420786453:
                                                         var68 = 1208898973 ^ var68;
                                                         break;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -350083071) {
                                                      break label444;
                                                   }

                                                   var68 = m1394(var68, 1983540752);
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -847529821) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1568421720 ^ var68)) {
                                                int var96 = 1626160748 ^ var68;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == 1277881120
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1305360851 ^ var68)) {
                                                   var96 = 60577909 ^ var68;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -802039581) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (533629107 ^ var68)) {
                                             int var104 = 1422511862 ^ var68;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -550807392
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1974201184 ^ var68)) {
                                                var104 = 2076580411 ^ var68;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == 1256718426
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1752955923 ^ var68)) {
                                                   var104 = 651364543 ^ var68;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == 1257785514
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1918957508 ^ var68)) {
                                                      var104 = 492822803 ^ var68;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -508092216
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1814943038 ^ var68)) {
                                                         var104 = 1986379447 ^ var68;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == 1600347531
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (927617537 ^ var68)) {
                                                            var104 = 2112742348 ^ var68;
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
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -2140610559) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1515668347 ^ var68)) {
                                          int var100 = 106778225 ^ var68;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -1361744054
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (802051112 ^ var68)) {
                                             var100 = 1474110701 ^ var68;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 833109690) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != (74872875 ^ var68));

                                 int var89 = 1885129985 ^ var68;
                                 throw new IOException("double");
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -222079902) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (620099272 ^ var68)) {
                                    int var10000 = 1126642669 ^ var68;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -235287198
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (643948937 ^ var68)) {
                                       var10000 = 2014045459 ^ var68;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -452439094
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (677133370 ^ var68)) {
                                          var10000 = 937135959 ^ var68;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == 1131156736
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1846999661 ^ var68)) {
                                             var10000 = 1034708855 ^ var68;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1913455209) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (413056665 ^ var68)) {
                                 int var90 = 486999565 ^ var68;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -1772680743
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1528472610 ^ var68)) {
                                    var90 = 1446106178 ^ var68;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -207420446) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != (1471834135 ^ var68));

                        int var98 = 487550352 ^ var68;
                        throw new IllegalAccessException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 2044297441) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != (2423461 ^ var68));

                     int var99 = 1705361826 ^ var68;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 1801216880) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (2045699777 ^ var68)) {
                        int var87 = 559177907 ^ var68;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == 467060649 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (215998659 ^ var68)) {
                           var87 = 1577976880 ^ var68;
                           throw new IOException("double");
                        }
                     }
                  }
               case 235663034:
               default:
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -2025538950) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != 295077323);

                  throw new RuntimeException("double");
               case 591253123:
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) != -350083071) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (1528315575 ^ var68)) {
            int var94 = 1335536910 ^ var68;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == -1584830216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var68) == (710900820 ^ var68)) {
               var94 = 1323378103 ^ var68;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private void m1379(String var1, ParsePosition var2) {
      int var31;
      label90: {
         var31 = 1549031079;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -492653254) {
            var31 = 704826823;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1343647289) {
               var31 = 1497458643;
               char[] var9 = var1.toCharArray();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -905232742) {
                  var31 = 1755438192;

                  while (true) {
                     C275 var13 = C436.INSTANCE.splitMatcher();
                     int var24 = var2.getIndex();
                     byte var6 = (byte)(1755438192 ^ var31);
                     int var26 = var9.length;
                     int var27 = var13.isMatch(var9, var24, var6, var26);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1158603651) {
                        break label90;
                     }

                     var31 ^= 1823884115;
                     int var20 = var2.getIndex();
                     int var21 = var20 + var27;
                     var2.setIndex(var21);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 549255448) {
                        break label90;
                     }

                     var31 ^= 94278854;
                     if (var27 <= (25758693 ^ var31)) {
                        int var37 = 1008929351 ^ var31;
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 206069544) {
                        break label90;
                     }

                     var31 = 1988360720 ^ var31;
                     int var18 = var2.getIndex();
                     int var23 = var1.length();
                     if (var18 >= var23) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1202221141) {
                           int var36 = 1252061271 ^ var31;
                           return;
                        }
                        break;
                     }

                     var31 = m1394(var31, 531312005);
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1202221141) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (126096178 ^ var31)) {
               int var10000 = 295132138 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1343647289 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (670851892 ^ var31)) {
                  var10000 = 2058041975 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -492653254 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1639398464 ^ var31)) {
                     var10000 = 412242495 ^ var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -313520879 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1568442261 ^ var31)) {
                        var10000 = 1106659474 ^ var31;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -905232742 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (50837092 ^ var31)) {
                           var10000 = 319247744 ^ var31;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 549255448) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (710970711 ^ var31)) {
            int var38 = 60260959 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 206069544 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (474270952 ^ var31)) {
               var38 = 2119820636 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1158603651 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (571113149 ^ var31)) {
                  var38 = 207446410 ^ var31;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   private ParsePosition m1380(ParsePosition var1) {
      int var10 = 42254873;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 338038984) {
         var10 = 1888852942;
         int var6 = var1.getIndex();
         byte var4 = 1;
         int var7 = var6 + var4;
         var1.setIndex(var7);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -2069045645) {
            return var1;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -2069045645) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 443160165);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 570624650) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 816025493
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 338038984
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 90033684
         );

         throw new IOException();
      }
   }

   private StringBuilder m1381(String var1, ParsePosition var2, StringBuilder var3) {
      int var61;
      label364: {
         label350: {
            var61 = 1917375529;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1840864949) {
               var61 = 1465525394;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1160698734) {
                  break label350;
               }

               var61 = 1533465752;
               char[] var12 = var1.toCharArray();
               int var37 = var2.getIndex();
               char var13 = var12[var37];
               byte var38 = 39;
               if (var13 != var38) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -617175870) {
                     var61 = 859521081;
                     String var6 = jxkmyabtbi(m1393(), m1384(), var61);
                     AssertionError var14 = new AssertionError(var6);
                     throw var14;
                  }
               } else {
                  label375: {
                     label333:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                           case 18309248:
                              var61 = 700081922;
                           case 614827768:
                              break label333;
                           case 944709954:
                              break;
                           case 1214293574:
                           default:
                              break label350;
                        }
                     }

                     if (var3 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1305688081) {
                           break label375;
                        }

                        var61 ^= 532476039;
                        byte var39 = (byte)(906401698 ^ var61);
                        var3.append((char)var39);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1338721239) {
                           break label375;
                        }

                        var61 ^= 412280827;
                     } else {
                        label325:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                              case 14224937:
                                 var61 ^= 120461180;
                                 break label325;
                              case 537421329:
                                 break;
                              case 1218490189:
                              default:
                                 break label364;
                              case 1363253149:
                                 break label325;
                           }
                        }
                     }

                     label366: {
                        label302: {
                           label301: {
                              label300: {
                                 label351: {
                                    this.m1380(var2);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1956873201) {
                                       var61 = 1422032738 ^ var61;
                                       int var8 = var2.getIndex();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -760186653) {
                                          break label351;
                                       }

                                       var61 = 1500760202 ^ var61;
                                       char[] var9 = var1.toCharArray();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 422460593) {
                                          var61 = 916466220 ^ var61;
                                          int var10 = var2.getIndex();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1406177840) {
                                             break label300;
                                          }

                                          var61 = 938239876 ^ var61;

                                          while (true) {
                                             int var42 = var1.length();
                                             if (var10 >= var42) {
                                                var61 = 250588055 ^ var61;
                                                StringBuilder var49 = new StringBuilder();
                                                String var54 = jxkmyabtbi(m1392(), m1384(), var61);
                                                StringBuilder var50 = var49.append(var54);
                                                String var52 = var50.append(var8).toString();
                                                IllegalArgumentException var27 = new IllegalArgumentException(var52);
                                                throw var27;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 323768817) {
                                                break label351;
                                             }

                                             var61 = 1043477431 ^ var61;
                                             int var44 = var2.getIndex();
                                             char var29 = var9[var44];
                                             byte var45 = (byte)(475773358 ^ var61);
                                             if (var29 == var45) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -488780728) {
                                                   break label300;
                                                }

                                                var61 ^= 361901376;
                                                this.m1380(var2);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1313646152) {
                                                   break label300;
                                                }

                                                var61 = 1847794571 ^ var61;
                                                if (var3 == null) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1062500883) {
                                                      break label301;
                                                   }

                                                   var61 ^= 1666273691;
                                                   Object var98 = null;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 635369160) {
                                                      var61 = 1063926387 ^ var61;

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 65442008) {
                                                            throw null;
                                                         }

                                                         throw new RuntimeException();
                                                      } catch (RuntimeException var62) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                            case -561044143:
                                                               var61 = 2107974600 ^ var61;
                                                               break;
                                                            case -505539943:
                                                               var61 = 2051999025 ^ var61;
                                                               break;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 866532114) {
                                                         break label366;
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                            case 142738489:
                                                               int var78 = 1720305833 ^ var61;
                                                               return (StringBuilder)var98;
                                                            case 1138976569:
                                                            default:
                                                               break label302;
                                                            case 1492466098:
                                                               return (StringBuilder)var98;
                                                            case 2010918676:
                                                         }
                                                      }
                                                   }
                                                   break label351;
                                                }

                                                label278:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                      case 156635749:
                                                         var61 ^= 1326805481;
                                                      case 292561026:
                                                         break label278;
                                                      case 307714310:
                                                      default:
                                                         break label366;
                                                      case 309516519:
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1207956825) {
                                                   break label351;
                                                }

                                                var61 = 6684143 ^ var61;
                                                int var57 = var2.getIndex();
                                                int var58 = var57 - var8;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1154488865) {
                                                   break label300;
                                                }

                                                var61 = 1905630005 ^ var61;
                                                StringBuilder var34 = var3.append(var9, var8, var58);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -931347574) {
                                                   int var76 = 2045941690 ^ var61;
                                                   return var34;
                                                }
                                                break;
                                             }

                                             var61 = 943591397 ^ var61;
                                             this.m1380(var2);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 590197601) {
                                                break label301;
                                             }

                                             var61 ^= 983800535;
                                             var10 += 516304058 ^ var61;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -164534824) {
                                                break label302;
                                             }

                                             var61 = 1168601732 ^ var61;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 17628667) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var63) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                   case -620039686:
                                                      var61 = 1398529694 ^ var61;
                                                      break;
                                                   case -184685117:
                                                      var61 = m1394(var61, 1990540569);
                                                      break;
                                                   default:
                                                      throw new IllegalAccessException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1104413960) {
                                                   break label364;
                                                }

                                                var61 = m1394(var61, 710085279);
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 422460593) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1948587541 ^ var61)) {
                                          int var71 = 1797184048 ^ var61;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -184685117
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1321436060 ^ var61)) {
                                             var71 = 146637804 ^ var61;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -931347574
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (773341304 ^ var61)) {
                                                var71 = 1929514166 ^ var61;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1680936265
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (911165562 ^ var61)) {
                                                   var71 = 1866633120 ^ var61;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1956873201
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (212638556 ^ var61)) {
                                                      var71 = 181391052 ^ var61;
                                                      throw new IllegalAccessException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 323768817) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1351826968 ^ var61)) {
                                       int var86 = 1158238937 ^ var61;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 635369160
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1834009347 ^ var61)) {
                                          var86 = 2053515623 ^ var61;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1207956825
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (101311136 ^ var61)) {
                                             var86 = 993105476 ^ var61;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 132677209
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1507043761 ^ var61)) {
                                                var86 = 45005346 ^ var61;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -505539943
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1221932081 ^ var61)) {
                                                   var86 = 1659573299 ^ var61;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -620039686
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1921856396 ^ var61)) {
                                                      var86 = 1615026777 ^ var61;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -760186653
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (386181005 ^ var61)) {
                                                         var86 = 317279458 ^ var61;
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

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1406177840) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (790822181 ^ var61)) {
                                    int var82 = 160610398 ^ var61;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -488780728
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (691519544 ^ var61)) {
                                       var82 = 1796377962 ^ var61;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1154488865
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (976573352 ^ var61)) {
                                          var82 = 1522086045 ^ var61;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1313646152
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (108921642 ^ var61)) {
                                             var82 = 57749063 ^ var61;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1062500883) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1629765652 ^ var61)) {
                                 int var80 = 1805733525 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 590197601 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1886092254 ^ var61)) {
                                    var80 = 2127804957 ^ var61;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -164534824) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1364731350 ^ var61));

                        int var77 = 153363768 ^ var61;
                        throw new IOException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 866532114) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (580045530 ^ var61));

                     int var79 = 210598290 ^ var61;
                     throw new IOException("double");
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -617175870) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (2020055920 ^ var61)) {
                  int var93 = 617846517 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1338721239 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (644095805 ^ var61)) {
                     var93 = 1000333123 ^ var61;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1305688081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (929603221 ^ var61)) {
                        var93 = 1681418023 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1840864949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (2094450747 ^ var61)) {
                           var93 = 1363814736 ^ var61;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1160698734) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1089920890 ^ var61));

         int var97 = 84479729 ^ var61;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1713765943) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (508209970 ^ var61)) {
            int var10000 = 1216339276 ^ var61;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1104413960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (925038448 ^ var61)) {
               var10000 = 688040939 ^ var61;
               throw new IOException("double");
            }
         }
      }
   }

   private void m1382(String var1, ParsePosition var2) {
      int var10 = 1486663158;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -991596622) {
         var10 = 553075604;
         this.m1381(var1, var2, null);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 129637537) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 129637537) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1336796164
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1268925240
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1013369095
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -991596622) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1374387574);

         throw new RuntimeException("double");
      }
   }

   private boolean m1383(Collection<?> var1) {
      int var19;
      label187: {
         var19 = 1514409331;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -769627238) {
            var19 = 699258874;
            if (var1 == null) {
               var19 = 533559475;
               return (boolean)((byte)(533559475 ^ var19));
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1299103697) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1299103697) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 14484190);

               throw new IOException("double");
            }

            var19 = 782833915;
            if (var1.isEmpty()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1967704025) {
                  var19 = 533559475;
                  return (boolean)((byte)(533559475 ^ var19));
               }
               break label187;
            }

            label174:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                  case 174558927:
                     var19 = 1237297462;
                     break label174;
                  case 719972966:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -177517181) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 887013405);

                     throw new RuntimeException("double");
                  case 832493629:
                     break label174;
                  case 1540889877:
               }
            }

            Iterator var3 = var1.iterator();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1308445106) {
               var19 = 342821684 ^ var19;

               label167:
               while (true) {
                  if (var3.hasNext() == (1573954050 ^ var19)) {
                     var19 = 1274271984 ^ var19;
                     return (boolean)((byte)(371423986 ^ var19));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -293269486) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -293269486) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (1796828150 ^ var19));

                     int var28 = 612560440 ^ var19;
                     throw new IllegalAccessException("double");
                  }

                  var19 = 1935427494 ^ var19;
                  Object var4 = var3.next();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1952918817) {
                     break label187;
                  }

                  var19 ^= 1094770736;
                  if (var4 != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2120232099) {
                        var19 = 291597348 ^ var19;
                        return (boolean)((byte)(2125294001 ^ var19));
                     }
                     break label187;
                  }

                  var19 = m1394(var19, 214265322);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 407585779) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 407585779) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (1829634262 ^ var19));

                     int var27 = 354841962 ^ var19;
                     throw new IOException("double");
                  }

                  label162:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                        case 266492285:
                           var19 ^= 937169222;
                           break label162;
                        case 462166416:
                        default:
                           break label167;
                        case 1954208407:
                           break label162;
                        case 2023462049:
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 73256457) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var20) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                        case -1897982741:
                           var19 ^= 1467996025;
                           break;
                        case -1498691134:
                           var19 ^= 1920027868;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 891399969) {
                        break label187;
                     }

                     var19 = m1394(var19, 2071238630);
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -769627238) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (975466587 ^ var19)) {
               int var10000 = 711908707 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1308445106 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (319601080 ^ var19)) {
                  var10000 = 614889025 ^ var19;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1897982741) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (573296321 ^ var19)) {
            int var29 = 844725566 ^ var19;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2120232099 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1044666994 ^ var19)) {
               var29 = 2065400111 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1323575408 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1344858874 ^ var19)) {
                  var29 = 59877937 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -26491496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1106203034 ^ var19)) {
                     var29 = 1322416876 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 891399969 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (2032078593 ^ var19)) {
                        var29 = 71059161 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1952918817 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1300091248 ^ var19)) {
                           var29 = 1143672735 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1498691134 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (557283265 ^ var19)) {
                              var29 = 2115210529 ^ var19;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1967704025 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (607575155 ^ var19)) {
                                 var29 = 1101662734 ^ var19;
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

   static {
      f1588[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f1588[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f1588[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f1588[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f1588[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f1588[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f1588[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f1588[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f1588[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f1588[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f1588[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f1588[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f1588[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f1588[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f1588[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var8 = 538104407;
      int var5 = new Random(7396462900089128804L).nextInt();
      f1586 = -762303387 ^ var5;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 9867961) {
         label109: {
            label130: {
               var8 = 2016950531;
               if (C271.class.desiredAssertionStatus()) {
                  var8 = m1394(var8, 463916009);
                  int var16 = (byte)(1671361258 ^ var8);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 485988179) {
                     var16 = 1354685233 ^ var8;
                     break label109;
                  }
               } else {
                  label119: {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1044264933) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1044264933) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 435653070);

                        throw new RuntimeException("double");
                     }

                     var8 = 987709872;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -688255615) {
                        break label130;
                     }

                     label105:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
                           case 34649498:
                              var8 = 1776490348;
                           case 1284331488:
                              break label105;
                           case 1558774942:
                              break;
                           case 2100008343:
                           default:
                              break label119;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8) != 220697730) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var9) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var8)) {
                           case -629994286:
                              var8 ^= 550656899;
                              break;
                           case 1327020899:
                              var8 ^= 310324597;
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -589180725) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
                              case 79853527:
                                 break label109;
                              case 259967756:
                                 int var12 = 1220285378 ^ var8;
                                 break label109;
                              case 1606601191:
                                 break;
                              case 1830483957:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1727967527) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != (2071407471 ^ var8));

                                 int var10000 = 2078662581 ^ var8;
                                 throw new IllegalAccessException("double");
                           }
                        }
                     }
                     break label130;
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 485988179) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != (667437834 ^ var8));

               int var17 = 968067296 ^ var8;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -688255615) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1657651727 ^ var8)) {
                  int var13 = 988289809 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -589180725 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (567919266 ^ var8)) {
                     var13 = 1369523524 ^ var8;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -629994286 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (244364385 ^ var8)) {
                        var13 = 660046423 ^ var8;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 9867961) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1925856708);

         throw new IllegalAccessException("double");
      }
   }

   public static String jxkmyabtbi(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1384() {
      return new byte[]{127, 117, 3, 6, 5, 62, 39, 43, 65, 69, 98, 116, 43, 10};
   }

   private static byte[] m1385() {
      return new byte[]{
         -72,
         -77,
         48,
         99,
         50,
         102,
         20,
         125,
         121,
         92,
         91,
         49,
         26,
         92,
         79,
         42,
         48,
         87,
         60,
         99,
         20,
         123,
         118,
         1,
         81,
         34,
         19,
         87,
         70,
         102,
         50,
         84,
         53,
         117,
         20,
         99,
         120,
         14,
         81,
         32,
         28,
         73,
         76,
         53,
         59,
         86,
         60,
         98,
         22,
         114,
         113,
         86,
         81,
         37,
         18,
         64,
         76,
         100,
         52,
         80,
         54,
         108,
         31,
         126,
         120,
         5,
         83,
         38
      };
   }

   private static byte[] m1386() {
      return new byte[]{
         -80,
         -78,
         51,
         96,
         50,
         97,
         19,
         110,
         112,
         24,
         83,
         45,
         27,
         93,
         72,
         37,
         55,
         83,
         52,
         106,
         22,
         118,
         113,
         86,
         85,
         35,
         31,
         82,
         78,
         63,
         50,
         83,
         53,
         108,
         16,
         110,
         117,
         82,
         83,
         41,
         26,
         94,
         79,
         35,
         52,
         90,
         49,
         108,
         22,
         125,
         112,
         9,
         82,
         103,
         28,
         90,
         75,
         54,
         50,
         30,
         52,
         118,
         23,
         119,
         118,
         7,
         86,
         42,
         26,
         70,
         78,
         36,
         51,
         90,
         50,
         97,
         19,
         60
      };
   }

   private static byte[] m1387() {
      return new byte[]{
         -72,
         -77,
         53,
         101,
         48,
         99,
         17,
         121,
         121,
         92,
         91,
         52,
         28,
         94,
         74,
         47,
         52,
         87,
         60,
         99,
         17,
         125,
         116,
         4,
         84,
         38,
         19,
         87,
         70,
         99,
         52,
         86,
         48,
         112,
         16,
         99,
         120,
         14,
         84,
         38,
         30,
         76,
         73,
         49,
         59,
         86,
         60,
         103,
         16,
         112,
         116,
         83,
         85,
         37,
         18,
         64,
         73,
         98,
         54,
         85,
         51,
         104,
         31,
         126,
         120,
         0,
         85,
         36
      };
   }

   private static byte[] m1388() {
      return new byte[]{
         -80,
         -77,
         55,
         101,
         61,
         104,
         20,
         106,
         115,
         16,
         83,
         63,
         31,
         81,
         71,
         36,
         48,
         93,
         55,
         111,
         22,
         102,
         117,
         22,
         90,
         40,
         24,
         31,
         77,
         35,
         50,
         80,
         49,
         122,
         31,
         126,
         114,
         17,
         80,
         48,
         26,
         19,
         75,
         38,
         59,
         82,
         54,
         110,
         21,
         118,
         112,
         25,
         86,
         44,
         19,
         70,
         76,
         96,
         49,
         87,
         52,
         115,
         19,
         61,
         121,
         13,
         81,
         46,
         25,
         73,
         78,
         37,
         55,
         68,
         61,
         111,
         20,
         113,
         115,
         27,
         83,
         109
      };
   }

   private static byte[] m1389() {
      return new byte[]{
         -80,
         -72,
         55,
         125,
         50,
         100,
         21,
         100,
         118,
         19,
         83,
         42,
         31,
         81,
         72,
         37,
         49,
         31,
         50,
         111,
         22,
         118,
         117,
         5,
         85,
         45,
         25,
         82,
         72,
         54,
         50,
         20,
         49,
         109,
         16,
         109,
         115,
         27,
         85,
         54,
         26,
         85,
         75,
         34,
         52,
         92,
         55,
         115,
         16,
         60,
         112,
         30,
         86,
         40,
         28,
         90,
         77,
         41,
         52,
         73,
         52,
         44,
         19,
         120,
         118,
         5,
         80,
         109,
         28,
         77,
         78,
         40,
         55,
         71,
         50,
         99,
         21,
         102,
         118,
         27,
         83,
         41,
         31,
         86,
         72,
         97
      };
   }

   private static byte[] m1390() {
      return new byte[]{-80, -72, 55, 14, 50, 42};
   }

   private static byte[] m1391() {
      return new byte[]{
         -77,
         -70,
         49,
         107,
         52,
         102,
         31,
         108,
         115,
         25,
         80,
         54,
         25,
         95,
         78,
         42,
         59,
         91,
         55,
         102,
         21,
         111,
         115,
         24,
         83,
         38,
         19,
         25,
         77,
         42,
         49,
         89,
         55,
         116,
         22,
         112,
         121,
         23,
         80,
         57,
         25,
         26,
         77,
         40,
         50,
         92,
         61,
         104,
         21,
         127,
         115,
         16,
         80,
         34,
         26,
         72,
         71,
         102,
         49,
         94,
         55,
         122,
         21,
         51,
         112,
         3,
         90,
         40,
         25,
         64,
         77,
         44,
         49,
         74,
         52,
         97,
         31,
         119,
         115,
         18,
         80,
         100
      };
   }

   private static byte[] m1392() {
      return new byte[]{
         -74,
         -66,
         53,
         106,
         61,
         103,
         30,
         107,
         116,
         23,
         86,
         48,
         18,
         95,
         72,
         37,
         55,
         93,
         50,
         107,
         17,
         102,
         121,
         23,
         91,
         36,
         30,
         29,
         75,
         50,
         58,
         75,
         50,
         104,
         19,
         106,
         118,
         20,
         84,
         41,
         19,
         29,
         70,
         50,
         54,
         69,
         49,
         122,
         30,
         122,
         118,
         18,
         86,
         38,
         28,
         30,
         73,
         45,
         59,
         69,
         60,
         42,
         18,
         108,
         117,
         28,
         91,
         63,
         28,
         90,
         75,
         52,
         52,
         91,
         51,
         104,
         31,
         114,
         120,
         81
      };
   }

   private static byte[] m1393() {
      return new byte[]{
         -71,
         -65,
         58,
         98,
         55,
         122,
         23,
         124,
         112,
         9,
         87,
         40,
         30,
         92,
         78,
         101,
         59,
         68,
         61,
         127,
         30,
         108,
         115,
         29,
         82,
         34,
         26,
         85,
         74,
         108,
         54,
         89,
         52,
         123,
         31,
         105,
         121,
         4,
         91,
         97,
         25,
         72,
         79,
         57,
         50,
         95,
         48,
         117,
         18,
         109,
         112,
         85,
         90,
         50,
         19,
         86,
         70,
         52,
         49,
         95,
         53,
         38,
         22,
         98,
         116,
         9,
         87,
         41,
         26,
         78,
         71,
         33,
         59,
         19,
         60,
         104,
         21,
         114,
         113,
         28,
         83,
         62,
         30,
         82,
         74,
         36,
         50,
         66,
         61,
         106,
         31,
         108
      };
   }

   private static int m1394(int var0, int var1) {
      return var1 ^ var0;
   }
}
