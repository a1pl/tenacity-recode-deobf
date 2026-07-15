package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

abstract class C106 implements C275 {
   private static int f603;
   private transient int f604;
   private static String[] f605 = new String[19];

   protected C106() {
      int var4 = 1384088722;
      super();

      label24:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 265765541:
            case 542479120:
               var4 = 647765988;
               this.f604 = 1984541843 ^ f603;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
                     case 181295957:
                        var4 = 1421726692;
                        break label24;
                     case 941241860:
                        break;
                     case 1596369675:
                        break label24;
                     case 1651051865:
                     default:
                        throw new IOException();
                  }
               }
            case 828436042:
            default:
               throw new IOException();
            case 1624829416:
         }
      }

      int var10000 = 2127255900 ^ var4;
   }

   static {
      f605[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f605[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f605[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f605[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f605[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f605[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f605[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f605[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f605[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f605[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f605[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f605[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f605[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f605[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f605[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f605[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f605[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f605[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f605[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-7473487917549384209L).nextInt();
      f603 = -1320341446 ^ var3;
   }

   static final class AndStringMatcher extends C106 {
      private final C275[] f1243;
      private static int f1244;
      private transient int f1245;
      private static byte[] f1246 = m1049();
      private static String[] f1247 = new String[18];

      AndStringMatcher(C275... var1) {
         int var9 = 162807551;
         super();

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
               case 47002554:
               case 662951795:
                  var9 = 2088285966;
                  this.f1245 = 2034202895 ^ f1244;
                  var9 = m1050(var9, 1502856456);
                  var9 = 1926474117 ^ var9;
                  C275[] var6 = (C275[])var1.clone();
                  this.f1243 = var6;
                  int var10000 = 1007221221 ^ var9;
                  return;
               case 443415310:
               default:
                  throw new IOException();
               case 2101359457:
            }
         }
      }

      @Override
      public int isMatch(char[] var1, int var2, int var3, int var4) {
         int var47;
         label241: {
            label214: {
               label224: {
                  var47 = 784840312;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1983755201) {
                     var47 = 752079043;
                     int var10 = 0;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1721665049) {
                        break label224;
                     }

                     var47 = 1587688827;
                     int var11 = var2;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -183391270) {
                        break label224;
                     }

                     var47 = 551689515;
                     C275[] var12 = this.f1243;
                     int var13 = var12.length;
                     int var14 = 0;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 118548825) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 118548825) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 945645905);

                        throw new IllegalAccessException("double");
                     }

                     var47 = 931231098;

                     label211:
                     while (true) {
                        if (var14 >= var13) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                 case 69085146:
                                    break;
                                 case 171420795:
                                    return var10;
                                 case 193651741:
                                    int var63 = 65465578 ^ var47;
                                    return var10;
                                 case 769906543:
                                 default:
                                    break label224;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1140085807) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1140085807) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (629798306 ^ var47));

                           int var62 = 1017783100 ^ var47;
                           throw new RuntimeException("double");
                        }

                        var47 = 882384226 ^ var47;
                        C275 var15 = var12[var14];
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 415973568) {
                           break;
                        }

                        var47 = 239690345 ^ var47;
                        if (var15 != null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1786794888) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1786794888) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1397720223 ^ var47));

                              int var53 = 1797386287 ^ var47;
                              throw new IllegalAccessException("double");
                           }

                           var47 = 705534064 ^ var47;
                           int var16 = var15.isMatch(var1, var11, var3, var4);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 988581897) {
                              break;
                           }

                           var47 = 1299395653 ^ var47;
                           if (var16 == (1781442116 ^ var47)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1366635043) {
                                 var47 = 1094062481 ^ var47;
                                 return (byte)(723040213 ^ var47);
                              }
                              break label241;
                           }

                           var47 = m1050(var47, 1348604811);
                           var10 += var16;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -765088135) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -765088135) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (988238422 ^ var47));

                              int var10000 = 1161955000 ^ var47;
                              throw new IOException("double");
                           }

                           var47 = 1917781572 ^ var47;
                           var11 += var16;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1075682394) {
                              break label241;
                           }

                           var47 = 1922677442 ^ var47;
                        } else {
                           var47 = m1050(var47, 935985976);
                        }

                        var14 += 983173448 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -724546999) {
                           break label214;
                        }

                        var47 = m1050(var47, 948583309);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 32451975) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var43) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                              case -503333742:
                                 var47 = m1050(var47, 1300135494);
                                 break;
                              case 276928032:
                                 var47 = 324123408 ^ var47;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1978904928) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1978904928) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (2073188614 ^ var47));

                              int var54 = 812231505 ^ var47;
                              throw new RuntimeException("double");
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                 case 24046155:
                                    var47 ^= 650181806;
                                    continue label211;
                                 case 500477145:
                                    break;
                                 case 645137004:
                                 default:
                                    break label214;
                                 case 1726337005:
                                    continue label211;
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -503333742) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1161548637 ^ var47)) {
                        int var56 = 1589762798 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1556296575 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (350471533 ^ var47)) {
                           var56 = 1925318335 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 988581897 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (299187991 ^ var47)) {
                              var56 = 1865111221 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1983755201 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1675243110 ^ var47)) {
                                 var56 = 948958389 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 415973568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (581548630 ^ var47)) {
                                    var56 = 1764458745 ^ var47;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1489354409
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1892024670 ^ var47)) {
                                       var56 = 2043005482 ^ var47;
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1721665049) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2095158145 ^ var47)) {
                     int var64 = 1021501100 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -183391270 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (505216869 ^ var47)) {
                        var64 = 894286007 ^ var47;
                        throw new IOException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -724546999) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1256600615 ^ var47));

            int var55 = 305332037 ^ var47;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1366635043) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (150267292 ^ var47)) {
               int var51 = 956571496 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1075682394 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1207458279 ^ var47)) {
                  var51 = 1390842174 ^ var47;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      @Override
      public int isMatch(CharSequence var1, int var2, int var3, int var4) {
         int var44;
         label259: {
            label228: {
               label253: {
                  label226: {
                     label241: {
                        var44 = 194226830;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1553814640) {
                           var44 = 111139158;
                           int var10 = 0;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 889113264) {
                              break label241;
                           }

                           var44 = 1739279066;
                           int var11 = var2;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1029330643) {
                              break label241;
                           }

                           var44 = 1860277111;
                           C275[] var12 = this.f1243;
                           int var13 = var12.length;
                           int var14 = 0;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1997315003) {
                              break label226;
                           }

                           var44 = 1642121420;

                           label223:
                           while (true) {
                              if (var14 >= var13) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                       case 228844779:
                                          int var56 = 257365940 ^ var44;
                                          return var10;
                                       case 1466332814:
                                          return var10;
                                       case 1951848907:
                                       default:
                                          break label253;
                                       case 2029950355:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 252069475) {
                                 break label253;
                              }

                              var44 = 533198296 ^ var44;
                              C275 var15 = var12[var14];
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -247863133) {
                                 break;
                              }

                              var44 = 658063277 ^ var44;
                              if (var15 != null) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -923789878) {
                                    break label241;
                                 }

                                 var44 ^= 1420747370;
                                 int var16 = var15.isMatch(var1, var11, var3, var4);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1837565592) {
                                    break label228;
                                 }

                                 var44 ^= 1018970767;
                                 if (var16 == (822911580 ^ var44)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -2006641951) {
                                       var44 = 1494959227 ^ var44;
                                       return (byte)(1746396711 ^ var44);
                                    }
                                    break label259;
                                 }

                                 var44 = m1050(var44, 391326179);
                                 var10 += var16;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 855399929) {
                                    break label241;
                                 }

                                 var44 = 1124849066 ^ var44;
                                 var11 += var16;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 715321515) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1975450563) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (533910356 ^ var44)) {
                                          int var10000 = 1255175357 ^ var44;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 715321515
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (532252569 ^ var44)) {
                                             var10000 = 475860554 ^ var44;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 var44 = 1111963806 ^ var44;
                              } else {
                                 label195:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                       case 212499544:
                                          var44 ^= 2114806834;
                                          break label195;
                                       case 296595133:
                                          break;
                                       case 1462732401:
                                       default:
                                          break label226;
                                       case 2082706890:
                                          break label195;
                                    }
                                 }
                              }

                              var14 += 655582858 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 949695577) {
                                 break label253;
                              }

                              label161:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                    case 196456894:
                                       var44 ^= 733753943;
                                       break label161;
                                    case 707222201:
                                    default:
                                       break label228;
                                    case 1097535062:
                                       break label161;
                                    case 1488844244:
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44) != 143898821) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var43) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                                    case -1823205504:
                                       var44 ^= 1662400320;
                                       break;
                                    case 1702536928:
                                       var44 ^= 2111037804;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1947882109) {
                                    break label259;
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                       case 199348601:
                                          var44 ^= 278691196;
                                          continue label223;
                                       case 870914636:
                                       default:
                                          break label241;
                                       case 1109200400:
                                          break;
                                       case 1220910639:
                                          continue label223;
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1702536928) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (939058592 ^ var44)) {
                              int var51 = 770282735 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1553814640 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (509982837 ^ var44)) {
                                 var51 = 1565231655 ^ var44;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -247863133 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (181013727 ^ var44)) {
                                    var51 = 378098066 ^ var44;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1029330643) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (798150327 ^ var44)) {
                           int var58 = 1913272703 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 889113264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (335130507 ^ var44)) {
                              var58 = 1815747030 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1086271803 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1700986604 ^ var44)) {
                                 var58 = 1823250437 ^ var44;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 855399929 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1690720342 ^ var44)) {
                                    var58 = 1714451962 ^ var44;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -923789878
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (479961257 ^ var44)) {
                                       var58 = 522971070 ^ var44;
                                       throw new RuntimeException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1997315003) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1723261991 ^ var44));

                  int var57 = 1177458807 ^ var44;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 949695577) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (421230831 ^ var44)) {
                     int var54 = 1327403967 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 252069475 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (316399355 ^ var44)) {
                        var54 = 1770323736 ^ var44;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1837565592) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1001452405 ^ var44));

            int var50 = 467319794 ^ var44;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -2006641951) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (695272663 ^ var44)) {
               int var48 = 1545391581 ^ var44;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1947882109 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (424130040 ^ var44)) {
                  var48 = 130107732 ^ var44;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      @Override
      public int size() {
         int var25;
         var25 = 1468927159;
         label151:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1133484614) {
            var25 = 321680862;
            int var3 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1721520400) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1721520400) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 204945458);

               throw new IllegalAccessException("double");
            }

            label159: {
               var25 = 1989349398;
               C275[] var4 = this.f1243;
               int var5 = var4.length;
               int var6 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1265073997) {
                  var25 = 2134816327;

                  label145:
                  while (true) {
                     if (var6 >= var5) {
                        m1050(var25, 1180673312);
                        return var3;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -101338565) {
                        break label159;
                     }

                     var25 = 245144326 ^ var25;
                     C275 var7 = var4[var6];
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1928238581) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1928238581) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1790992769 ^ var25));

                        int var37 = 1605140441 ^ var25;
                        throw new IllegalAccessException("double");
                     }

                     var25 = 1786677126 ^ var25;
                     if (var7 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -555395528) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -555395528) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (141365900 ^ var25));

                           int var10000 = 1693502680 ^ var25;
                           throw new RuntimeException("double");
                        }

                        var25 = 2085530610 ^ var25;
                        int var22 = var7.size();
                        var3 += var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1016072619) {
                           break label159;
                        }

                        var25 = 282664183 ^ var25;
                     } else {
                        var25 = m1050(var25, 1821882117);
                     }

                     var6 += 2001411523 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1168577005) {
                        break;
                     }

                     var25 = 1997428675 ^ var25;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 4257061) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var26) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                           case 36327432:
                              var25 = 1386026608 ^ var25;
                              break;
                           case 1254923977:
                              var25 = 2072104872 ^ var25;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1765612662) {
                           break label151;
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                              case 8610242:
                                 var25 ^= 770107958;
                              case 801126807:
                                 continue label145;
                              case 922695155:
                              default:
                                 break label151;
                              case 1700905882:
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1168577005) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (2002759762 ^ var25)) {
                     int var35 = 1010481685 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1265073997 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (2021164552 ^ var25)) {
                        var35 = 1101782827 ^ var25;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1016072619) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (2026429111 ^ var25)) {
                  int var38 = 200581281 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 36327432 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (29530311 ^ var25)) {
                     var38 = 535881407 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -101338565 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (658872854 ^ var25)) {
                        var38 = 2078410869 ^ var25;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -888628423) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1185880751 ^ var25)) {
               int var32 = 1072935356 ^ var25;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1133484614 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1828130730 ^ var25)) {
                  var32 = 1551021 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1765612662 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (435881763 ^ var25)) {
                     var32 = 1772990592 ^ var25;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      static {
         f1247[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1247[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         int var3 = new Random(6099947283030289106L).nextInt();
         f1244 = 1350135500 ^ var3;
      }

      public static String ushteasvje(byte[] var0, int var1) {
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
            byte[] var27 = f1246;
            int var35 = f1246.length;
            int var32 = var7 % var35;
            byte var28 = var27[var32];
            byte var23 = (byte)(var21 ^ var28);
            var0[var7] = var23;
            var7++;
         }
      }

      private static byte[] m1049() {
         return new byte[]{
            31,
            11,
            33,
            38,
            10,
            120,
            125,
            124,
            121,
            41,
            112,
            87,
            106,
            115,
            121,
            108,
            18,
            121,
            51,
            19,
            41,
            104,
            13,
            93,
            21,
            112,
            103,
            116,
            33,
            45,
            113,
            43,
            39,
            60,
            57,
            49,
            109,
            73,
            127,
            44,
            13,
            42,
            97,
            58,
            17,
            54,
            7,
            7,
            101,
            37,
            105,
            34,
            60,
            7,
            11,
            41,
            21,
            26,
            67,
            8,
            60,
            21,
            67,
            70,
            2,
            22,
            61,
            112,
            31,
            62
         };
      }

      private static int m1050(int var0, int var1) {
         return var1 ^ var0;
      }
   }

   static final class CharArrayMatcher extends C106 {
      private final char[] f666;
      private final String f667;
      private static int f668;
      private transient int f669;
      private static String[] f670 = new String[15];

      CharArrayMatcher(char... var1) {
         this.f669 = 1877767397 ^ f668;
         String var6 = String.valueOf(var1);
         this.f667 = var6;
         char[] var9 = (char[])var1.clone();
         this.f666 = var9;
      }

      @Override
      public int isMatch(char[] var1, int var2, int var3, int var4) {
         int var32;
         label163: {
            var32 = 1971434532;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1408392925) {
               var32 = 1542067930;
               int var8 = this.size();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -548358446) {
                  break label163;
               }

               var32 = 1023527797;
               int var13 = var2 + var8;
               if (var13 > var4) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -401712215) {
                     return 0;
                  }
               } else {
                  label159:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                        case 104023859:
                           var32 = 1590545049;
                        case 2132565689:
                           int var9 = var2;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -160541494) {
                              var32 = 2139254801 ^ var32;
                              int var10 = (byte)(558873224 ^ var32);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 176018497) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 176018497) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (699858594 ^ var32));

                                 int var44 = 779017773 ^ var32;
                                 throw new RuntimeException("double");
                              }

                              var32 = 1314606436 ^ var32;

                              while (var10 < var8) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 2024259427) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 2024259427) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (657889578 ^ var32));

                                    int var42 = 892197373 ^ var32;
                                    throw new IOException("double");
                                 }

                                 var32 = 723791698 ^ var32;
                                 char[] var18 = this.f666;
                                 char var19 = var18[var10];
                                 char var27 = var1[var9];
                                 if (var19 != var27) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 562480626) {
                                       var32 = 1865001004 ^ var32;
                                       return (byte)(723087506 ^ var32);
                                    }
                                    break label163;
                                 }

                                 var32 ^= 1423592436;
                                 var10 += 283808587 ^ var32;
                                 var9 += 283808587 ^ var32;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -2024498608) {
                                    break label163;
                                 }

                                 label136:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                                       case 13004213:
                                          var32 ^= 81214111;
                                          break label136;
                                       case 533301888:
                                          break;
                                       case 761522622:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -675481376) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (256362791 ^ var32));

                                          int var39 = 1151968728 ^ var32;
                                          throw new RuntimeException("double");
                                       case 1804763760:
                                          break label136;
                                    }
                                 }

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32) != 121072945) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var31) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var32)) {
                                       case -1578283352:
                                          var32 = 192860303 ^ var32;
                                          break;
                                       case 373026706:
                                          var32 = m485(var32, 1568933032);
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -98841904) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -98841904) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (470950810 ^ var32)) {
                                             int var40 = 198034446 ^ var32;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1578283352
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1903964378 ^ var32)) {
                                                var40 = 1911205702 ^ var32;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    var32 = 1884786358 ^ var32;
                                 }
                              }

                              int var43 = 636527737 ^ var32;
                              return var8;
                           }
                           break label159;
                        case 220409592:
                           break;
                        case 887181906:
                        default:
                           break label159;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -401712215) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (888209861 ^ var32)) {
                  int var10000 = 1351062744 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -160541494 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (903142908 ^ var32)) {
                     var10000 = 1555566151 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1408392925 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1345485127 ^ var32)) {
                        var10000 = 1228281821 ^ var32;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -2024498608) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1070076881 ^ var32)) {
               int var45 = 972839715 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 373026706 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1354150515 ^ var32)) {
                  var45 = 1951479053 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1461886122 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1286979623 ^ var32)) {
                     var45 = 810045708 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1489732753 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (708082068 ^ var32)) {
                        var45 = 728092063 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 562480626 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (970036519 ^ var32)) {
                           var45 = 980534758 ^ var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -548358446 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1326284489 ^ var32)) {
                              var45 = 1950917192 ^ var32;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      @Override
      public int isMatch(CharSequence var1, int var2, int var3, int var4) {
         int var30 = 765080482;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1825676561) {
            label175: {
               var30 = 2106864092;
               int var8 = this.size();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -324956445) {
                  var30 = 506892527;
                  int var13 = var2 + var8;
                  if (var13 > var4) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -239827080) {
                        return 0;
                     }
                  } else {
                     label156:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                           case 176793337:
                              var30 = 2031535946;
                           case 661022981:
                              break label156;
                           case 982323301:
                              break;
                           case 1007387596:
                           default:
                              break label175;
                        }
                     }

                     int var9 = var2;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -927581613) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -927581613) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (182881060 ^ var30)) {
                              int var42 = 307127251 ^ var30;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1488244677 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (417215022 ^ var30)) {
                                 var42 = 229318040 ^ var30;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     var30 ^= 1941837486;
                     int var10 = (byte)(178835940 ^ var30);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1430687520) {
                        break label175;
                     }

                     var30 = 2075713083 ^ var30;

                     while (true) {
                        if (var10 >= var8) {
                           int var40 = 100231640 ^ var30;
                           return var8;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -2004844805) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 928920658) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1622384490 ^ var30)) {
                                 int var38 = 680992850 ^ var30;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -2004844805 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (728739974 ^ var30)
                                    )
                                  {
                                    var38 = 141720089 ^ var30;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        var30 = 651757450 ^ var30;
                        char[] var18 = this.f666;
                        char var19 = var18[var10];
                        char var27 = var1.charAt(var9);
                        if (var19 != var27) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1102560598) {
                              var30 = 1782438029 ^ var30;
                              return (byte)(1039454424 ^ var30);
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1102560598) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (447900186 ^ var30)) {
                                 int var10000 = 165096643 ^ var30;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1313937986 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2053464348 ^ var30)
                                    )
                                  {
                                    var10000 = 1867631271 ^ var30;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        var30 = m485(var30, 984829369);
                        var10 += 1836729837 ^ var30;
                        var9 += 1836729837 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1808936803) {
                           break;
                        }

                        var30 = 615540388 ^ var30;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30) != 251129233) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var31) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                              case -126136421:
                                 var30 = 1388054749 ^ var30;
                                 break;
                              case 1313937986:
                                 var30 = 1685668454 ^ var30;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1838877041) {
                              break;
                           }

                           var30 = m485(var30, 1554214641);
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1838877041) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1965928859 ^ var30)) {
                     int var44 = 278030856 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -239827080 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (407018225 ^ var30)) {
                        var44 = 905827016 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -274299199 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2004218106 ^ var30)) {
                           var44 = 323936518 ^ var30;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -324956445 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1802213075 ^ var30)) {
                              var44 = 196585228 ^ var30;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1808936803 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (673241336 ^ var30)) {
                                 var44 = 264425420 ^ var30;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -126136421 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (63103001 ^ var30)) {
                                    var44 = 1884279168 ^ var30;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1430687520) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (320857979 ^ var30));

            int var41 = 1897618196 ^ var30;
            throw new IOException("double");
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1825676561) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1479253913);

            throw new RuntimeException("double");
         }
      }

      @Override
      public int size() {
         int var6 = 2070709084;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -614196509) {
            return this.f666.length;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 263684819) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 903404301
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -614196509
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 392529089
            );

            throw new IllegalAccessException();
         }
      }

      @Override
      public String toString() {
         int var15 = 880684606;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1544457743) {
            var15 = 1255314363;
            StringBuilder var1 = new StringBuilder();
            String var8 = super.toString();
            StringBuilder var2 = var1.append(var8);
            String var9 = jlohsbdqws(m483(), m482(), var15);
            StringBuilder var3 = var2.append(var9);
            String var11 = this.f667;
            StringBuilder var4 = var3.append(var11);
            String var12 = jlohsbdqws(m484(), m482(), var15);
            return var4.append(var12).toString();
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1452580314) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 933750009
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1544457743
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 482142299
            );

            throw new IOException();
         }
      }

      static {
         f670[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
         f670[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
         f670[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
         f670[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
         f670[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
         f670[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
         f670[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
         f670[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
         f670[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
         f670[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
         f670[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
         f670[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
         f670[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
         f670[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
         f670[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
         int var3 = new Random(7701897596252892091L).nextInt();
         f668 = -694996833 ^ var3;
      }

      public static String jlohsbdqws(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m482() {
         return new byte[]{89, 3, 31, 99, 14, 43, 122, 9, 110, 88, 41, 42, 123, 49, 15, 76, 46, 19, 96, 76, 40, 14, 24};
      }

      private static byte[] m483() {
         return new byte[]{-106, -50, 42, 13, 61, 56};
      }

      private static byte[] m484() {
         return new byte[]{-106, -50, 42, 116, 61, 71};
      }

      private static int m485(int var0, int var1) {
         return var0 ^ var1;
      }
   }

   static final class CharMatcher extends C106 {
      private final char f870;
      private static int f871;
      private transient int f872;
      private static String[] f873 = new String[19];

      CharMatcher(char var1) {
         int var7 = 1913000443;
         this.f872 = 1491438061 ^ f871;
         var7 = m737(var7, 909946107);
         var7 = 2079645370 ^ var7;
         this.f870 = var1;
         int var10000 = 1277666346 ^ var7;
      }

      @Override
      public int isMatch(char[] var1, int var2, int var3, int var4) {
         int var13 = 485701019;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -409359144) {
            var13 = 313581818;
            char var8 = this.f870;
            char var10 = var1[var2];
            if (var8 != var10) {
               var13 = 230795158;
               byte var21 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1846361264) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1761071759) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1948184136
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1846361264
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 777840990
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1386527589
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 962867560
                  );

                  throw new IOException("double");
               }

               return var21;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1786312752) {
               var13 = 2068993670;
               byte var9 = 1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -627919821) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1091686232) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 891529964
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -627919821
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1934390488
                  );

                  throw new IOException("double");
               }

               var13 = 853607854;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 43239904) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var14) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                     case -1761071759:
                        var13 = m737(var13, 1559677549);
                        break;
                     case -1091686232:
                        var13 = 1261112440;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1891532315) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1891532315) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (1450339254 ^ var13));

                     int var20 = 962746251 ^ var13;
                     throw new RuntimeException("double");
                  }
               }

               label102:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                     case 89017502:
                        int var19 = 465348432 ^ var13;
                        return var9;
                     case 663393814:
                        return var9;
                     case 1478887590:
                        break;
                     case 2079293217:
                     default:
                        break label102;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1786312752) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (944640323 ^ var13)) {
               int var10000 = 750706701 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -409359144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (542045600 ^ var13)) {
                  var10000 = 1594056002 ^ var13;
                  throw new RuntimeException();
               }
            }
         }
      }

      @Override
      public int isMatch(CharSequence var1, int var2, int var3, int var4) {
         int var13 = 1590498071;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -160917318) {
            var13 = 1648340036;
            char var8 = this.f870;
            char var10 = var1.charAt(var2);
            if (var8 == var10) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 301818403) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 301818403) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1960060152);

                  throw new IllegalAccessException("double");
               }

               var13 = 1220130842;
               byte var21 = 1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1171112146) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1171112146) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 955291272);

                  throw new IllegalAccessException("double");
               }

               var13 = 1566128757;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 81574939) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var14) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                     case -448355135:
                        var13 = m737(var13, 1223735718);
                        break;
                     case -355871830:
                        var13 = 1951952190;
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1564251661) {
                  m737(var13, 1070080335);
                  return var21;
               }
            } else {
               label107: {
                  label93:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                        case 240861180:
                           var13 = 1036570314;
                           break label93;
                        case 521036996:
                        default:
                           break label107;
                        case 1822564045:
                           break label93;
                        case 1981261625:
                     }
                  }

                  byte var9 = (byte)(1036570314 ^ var13);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -297372079) {
                     int var10000 = 1985512123 ^ var13;
                     return var9;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -297372079) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (571917488 ^ var13)) {
                  int var18 = 737986891 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1564251661 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (2070351530 ^ var13)) {
                     var18 = 1604671648 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -448355135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (428970574 ^ var13)) {
                        var18 = 1923332877 ^ var13;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1552049034) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1576106050
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -160917318
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1303173832
            );

            throw new RuntimeException("double");
         }
      }

      @Override
      public int size() {
         int var4 = 394525423;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1138763912) {
            return 1;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -2026396741) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1632754869
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1138763912
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1089267847
            );

            throw new IOException();
         }
      }

      @Override
      public String toString() {
         int var15 = 1120354274;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 372899602) {
            var15 = 934481173;
            StringBuilder var1 = new StringBuilder();
            String var8 = super.toString();
            StringBuilder var2 = var1.append(var8);
            String var9 = llojgogdpt(m735(), m734(), var15);
            StringBuilder var3 = var2.append(var9);
            char var11 = this.f870;
            StringBuilder var4 = var3.append(var11);
            String var12 = llojgogdpt(m736(), m734(), var15);
            return var4.append(var12).toString();
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1114085207) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1386694516
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 372899602
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1433774240
            );

            throw new IOException();
         }
      }

      static {
         f873[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
         f873[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
         f873[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
         f873[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
         f873[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
         f873[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
         f873[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
         f873[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
         f873[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
         f873[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
         f873[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f873[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f873[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
         f873[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
         f873[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
         f873[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
         f873[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
         f873[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
         f873[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         int var3 = new Random(-1954027103807694186L).nextInt();
         f871 = -707848512 ^ var3;
      }

      public static String llojgogdpt(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m734() {
         return new byte[]{
            68,
            37,
            5,
            74,
            48,
            55,
            83,
            53,
            13,
            49,
            100,
            76,
            59,
            88,
            49,
            117,
            59,
            9,
            52,
            114,
            25,
            74,
            60,
            68,
            107,
            107,
            45,
            73,
            19,
            6,
            40,
            108,
            55,
            97,
            12,
            89,
            110,
            120,
            79,
            103,
            115,
            82,
            17,
            71,
            10,
            109,
            45,
            22,
            119,
            45,
            6,
            85,
            18,
            54,
            32,
            13,
            125,
            57,
            123,
            36,
            39,
            93,
            8,
            105,
            66,
            121,
            111,
            57,
            79,
            80,
            90,
            44,
            38,
            125,
            68,
            4,
            95,
            101,
            16,
            66,
            22,
            86,
            4,
            42,
            71,
            65,
            86,
            79,
            113,
            97,
            99,
            119,
            122
         };
      }

      private static byte[] m735() {
         return new byte[]{-125, -23, 49, 37, 8, 33};
      }

      private static byte[] m736() {
         return new byte[]{-125, -23, 49, 89, 8, 91};
      }

      private static int m737(int var0, int var1) {
         return var0 ^ var1;
      }
   }

   static final class CharSetMatcher extends C106 {
      private final char[] f1973;
      private static int f1974;
      private transient int f1975;
      private static byte[] f1976 = m2020();
      private static String[] f1977 = new String[15];

      CharSetMatcher(char[] var1) {
         int var11 = 1639409489;
         super();
         m2021(var11, 514075116);
         var11 = 2131971773;
         this.f1975 = 1786177155 ^ f1974;

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
               case 104142749:
                  var11 = 2142828950;
               case 453596357:
                  var11 = 1564147061 ^ var11;
                  char[] var8 = (char[])var1.clone();
                  this.f1973 = var8;
                  var11 = 1852059555 ^ var11;
                  Arrays.sort(this.f1973);
                  int var10000 = 454331337 ^ var11;
                  return;
               case 1901741222:
                  break;
               case 2098227406:
               default:
                  throw new IOException();
            }
         }
      }

      @Override
      public int isMatch(char[] var1, int var2, int var3, int var4) {
         int var14;
         label79: {
            var14 = 644661136;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 862321793) {
               var14 = 1331187435;
               char[] var8 = this.f1973;
               char var11 = var1[var2];
               if (Arrays.binarySearch(var8, var11) >= 0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 2059564890) {
                     break label79;
                  }

                  var14 = 1369957778;
                  byte var10 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1925239662) {
                     label73:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                           case 238361965:
                              var14 = 2081549249;
                              break label73;
                           case 515545723:
                              break;
                           case 1227713283:
                              break label73;
                           case 1433760980:
                           default:
                              break label79;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14) != 6472916) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var15) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                           case -827627614:
                              var14 = m2021(var14, 2058328380);
                              break;
                           case -527475189:
                              var14 ^= 1600855561;
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 467119681) {
                        int var10000 = 330526510 ^ var14;
                        return var10;
                     }
                     break label79;
                  }
               } else {
                  var14 = 296443012;
                  byte var21 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1923423200) {
                     return var21;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1925239662) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (2066025361 ^ var14)) {
                  int var18 = 644971122 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1923423200 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (833130825 ^ var14)) {
                     var18 = 1084789119 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 862321793 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (826702573 ^ var14)) {
                        var18 = 1397202162 ^ var14;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 467119681) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1577146169 ^ var14)) {
               int var16 = 183844772 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2059564890 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (984589823 ^ var14)) {
                  var16 = 2047224753 ^ var14;
                  throw new IOException();
               }
            }
         }
      }

      @Override
      public int isMatch(CharSequence var1, int var2, int var3, int var4) {
         int var18;
         label78: {
            var18 = 1525937705;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -677400246) {
               var18 = 464172727;
               char[] var8 = this.f1973;
               char var11 = var1.charAt(var2);
               if (Arrays.binarySearch(var8, var11) < 0) {
                  var18 = m2021(var18, 1815744186);
                  byte var23 = (byte)(2005973005 ^ var18);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1132085141) {
                     int var22 = 1177123104 ^ var18;
                     return var23;
                  }
                  break label78;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -581585480) {
                  var18 = 208408229;
                  byte var10 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1667265832) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1667265832) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1166735159);

                     throw new IOException("double");
                  }

                  var18 = 1968911083;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18) != 56674300) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var15) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var18)) {
                        case -1428580517:
                           var18 = m2021(var18, 1592551919);
                           break;
                        case 200858755:
                           var18 = 1066627711;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1572526113) {
                     m2021(var18, 437164585);
                     return var10;
                  }
                  break label78;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -677400246) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (205933360 ^ var18)) {
                  int var10000 = 361973939 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -581585480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1151200766 ^ var18)) {
                     var10000 = 300658241 ^ var18;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1572526113) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (969406853 ^ var18)) {
               int var20 = 1063141135 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1132085141 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1219277160 ^ var18)) {
                  var20 = 111543371 ^ var18;
                  throw new IllegalAccessException();
               }
            }
         }
      }

      @Override
      public int size() {
         int var4 = 863945345;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1678371831) {
            return 1;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1770298842) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1456509993
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1678371831
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1750696839
            );

            throw new IllegalAccessException();
         }
      }

      @Override
      public String toString() {
         int var12 = 1664546355;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 431468955) {
            StringBuilder var1 = new StringBuilder();
            String var6 = super.toString();
            StringBuilder var2 = var1.append(var6);
            String var9 = Arrays.toString(this.f1973);
            return var2.append(var9).toString();
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -171377456) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1954327582
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 431468955
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 890547016
            );

            throw new IllegalAccessException();
         }
      }

      static {
         f1977[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1977[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1977[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
         f1977[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
         f1977[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
         f1977[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
         f1977[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
         f1977[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f1977[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f1977[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f1977[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
         f1977[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
         f1977[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
         f1977[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1977[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
         int var3 = new Random(982844393427264063L).nextInt();
         f1974 = 1191761418 ^ var3;
      }

      public static String awzcuijekv(byte[] var0, int var1) {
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
            byte[] var28 = f1976;
            int var35 = f1976.length;
            int var32 = var9 % var35;
            byte var29 = var28[var32];
            byte var25 = (byte)(var23 ^ var29);
            var0[var9] = var25;
            var9++;
         }
      }

      private static byte[] m2020() {
         return new byte[]{
            65,
            77,
            84,
            105,
            105,
            73,
            81,
            66,
            45,
            12,
            59,
            27,
            99,
            59,
            121,
            79,
            101,
            24,
            75,
            126,
            28,
            55,
            68,
            22,
            92,
            6,
            22,
            40,
            60,
            55,
            37,
            121,
            112,
            115,
            108,
            39,
            12,
            117,
            81,
            96,
            29,
            51,
            125,
            23,
            51,
            6,
            7,
            120,
            42,
            125
         };
      }

      private static int m2021(int var0, int var1) {
         return var1 ^ var0;
      }
   }

   static final class NoneMatcher extends C106 {
      private static int f1740;
      private transient int f1741;
      private static String f1742 = ByteBuffer.wrap(m1553()).asCharBuffer().toString();
      private static String[] f1743 = new String[19];

      NoneMatcher() {
         int var4 = 634778817;
         super();
         m1554(var4, 813739696);
         this.f1741 = 1693240182 ^ f1740;
      }

      @Override
      public int isMatch(char[] var1, int var2, int var3, int var4) {
         int var8 = 1220136075;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1171154010) {
            return 0;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1282102402) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1266156248
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1171154010
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 119678589
            );

            throw new IOException();
         }
      }

      @Override
      public int isMatch(CharSequence var1, int var2, int var3, int var4) {
         int var8 = 342474682;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1555169840) {
            return 0;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 129184120) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 567136408
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1555169840
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 592231345
            );

            throw new IllegalAccessException();
         }
      }

      @Override
      public int size() {
         int var4 = 961816290;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -895404271) {
            return 0;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -895404271) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1100354138
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -894702439
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 929056431
            );

            throw new RuntimeException();
         }
      }

      static {
         f1743[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1743[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
         f1743[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
         f1743[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
         f1743[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
         f1743[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
         f1743[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
         f1743[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
         f1743[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
         f1743[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
         f1743[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f1743[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f1743[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
         f1743[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
         f1743[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
         f1743[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
         f1743[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
         f1743[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
         f1743[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         int var3 = new Random(5877662426964719473L).nextInt();
         f1740 = 1553194377 ^ var3;
      }

      public static String lhvwkzdipu(byte[] var0, int var1) {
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
         String var29 = f1742;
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

      private static byte[] m1553() {
         return new byte[0];
      }

      private static int m1554(int var0, int var1) {
         return var1 ^ var0;
      }
   }

   static final class TrimMatcher extends C106 {
      private static final int f1451 = 32;
      private static int f1452;
      private transient int f1453;
      private static String f1454 = ByteBuffer.wrap(m1229()).asCharBuffer().toString();
      private static String[] f1455 = new String[15];

      TrimMatcher() {
         int var4 = 1387411429;
         super();

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
               case 3743481:
               case 1079779226:
                  var4 = 1230213292;
                  this.f1453 = 2128631899 ^ f1452;
                  var4 = m1230(var4, 1775185380);
                  int var10000 = 458466938 ^ var4;
                  return;
               case 283059811:
               default:
                  throw new IOException();
               case 1540022150:
            }
         }
      }

      @Override
      public int isMatch(char[] var1, int var2, int var3, int var4) {
         int var12 = 1261191677;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1499598826) {
            var12 = 727831291;
            char var7 = var1[var2];
            byte var9 = 32;
            if (var7 <= var9) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1527683033) {
                  var12 = 1549847236;
                  byte var22 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -486123998) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -486123998) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1297818423);

                     throw new IllegalAccessException("double");
                  }

                  var12 = 1806257877;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 9986837) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var13) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                        case -1744416568:
                           var12 = 1835920559;
                           break;
                        case 1565161131:
                           var12 = m1230(var12, 2121082550);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1373420776) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1373420776) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (2124530091 ^ var12));

                        int var21 = 1319468802 ^ var12;
                        throw new IllegalAccessException("double");
                     }

                     m1230(var12, 596414476);
                     return var22;
                  }
               }
            } else {
               label104: {
                  label89:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                        case 68002727:
                           var12 = 1507761613;
                           break label89;
                        case 350667422:
                           break;
                        case 650802268:
                           break label89;
                        case 969936626:
                        default:
                           break label104;
                     }
                  }

                  byte var8 = (byte)(1507761613 ^ var12);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -822808982) {
                     int var10000 = 1872127394 ^ var12;
                     return var8;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1527683033) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1913587172 ^ var12)) {
                  int var18 = 1919800645 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1303919751 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1907167046 ^ var12)) {
                     var18 = 1600387630 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -822808982 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1706115651 ^ var12)) {
                        var18 = 965739205 ^ var12;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1499598826) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1108937084);

            throw new IllegalAccessException("double");
         }
      }

      @Override
      public int isMatch(CharSequence var1, int var2, int var3, int var4) {
         int var12 = 1481673984;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1031510014) {
            var12 = 1382708473;
            char var7 = var1.charAt(var2);
            byte var9 = 32;
            if (var7 <= var9) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1823234102) {
                  var12 = 1097818297;
                  byte var8 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 192611786) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 962226875) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 759185794
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 192611786
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1271457482
                     );

                     throw new IllegalAccessException("double");
                  }

                  var12 = 1730891095;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 132350707) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var13) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                        case -1847065791:
                           var12 = 1307060901;
                           break;
                        case 962226875:
                           var12 = 419325850;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -940360496) {
                     int var10000 = 374181538 ^ var12;
                     return var8;
                  }
               }
            } else {
               var12 = 18103090;
               byte var21 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 144824720) {
                  return var21;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1973373376) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (2050389721 ^ var12)) {
               int var16 = 1181616577 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 144824720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1768091591 ^ var12)) {
                  var16 = 847887603 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1031510014 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (899797122 ^ var12)) {
                     var16 = 1379018320 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -940360496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (549568419 ^ var12)) {
                        var16 = 505191260 ^ var12;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1823234102 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1171039665 ^ var12)) {
                           var16 = 1246286932 ^ var12;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }

      @Override
      public int size() {
         int var4 = 1513749799;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -774903494) {
            return 1;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -774903494) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 537580281
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 656664219
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 38387273
            );

            throw new IllegalAccessException();
         }
      }

      static {
         f1455[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
         f1455[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
         f1455[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
         f1455[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
         f1455[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
         f1455[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
         f1455[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
         f1455[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
         f1455[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
         f1455[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
         f1455[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
         f1455[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
         f1455[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
         f1455[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
         f1455[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
         int var3 = new Random(-2238462676256684225L).nextInt();
         f1452 = 1600580045 ^ var3;
      }

      public static String pjvamrctjf(byte[] var0, int var1) {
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
         String var29 = f1454;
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

      private static byte[] m1229() {
         return new byte[0];
      }

      private static int m1230(int var0, int var1) {
         return var1 ^ var0;
      }
   }
}
