package a.core.enum;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public enum C50 implements C118 {
   LETTERS,
   DIGITS,
   ARABIC_NUMERALS,
   ASCII_LOWERCASE_LETTERS,
   ASCII_UPPERCASE_LETTERS,
   ASCII_LETTERS,
   ASCII_ALPHA_NUMERALS;

   private static String f2765 = ByteBuffer.wrap(m2774()).asCharBuffer().toString();

   private C50() {
      int var8 = 548678883;
      super(var1, var2);

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
            case 112099701:
            case 257766979:
               m2775(2030174551, 536969299);
               return;
            case 484184755:
               break;
            case 1193283276:
            default:
               throw new RuntimeException();
         }
      }
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var39 = 947212673;
      String var1 = zxhjclohyv(m2769(), var39);
      byte var2 = 0;
      C50 var0 = new C50() {
         private static String f1804 = ByteBuffer.wrap(m1723()).asCharBuffer().toString();

         {
            int var9 = 2069311945;

            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                  case 30306035:
                  default:
                     throw new IOException();
                  case 251169570:
                  case 491444413:
                     var9 = 220875466;

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                           case 159514061:
                           case 1252379558:
                              return;
                           case 946325055:
                              break;
                           case 1275486672:
                           default:
                              throw new IOException();
                        }
                     }
                  case 1721477451:
               }
            }
         }

         @Override
         public boolean test(int var1) {
            int var6 = 2096261579;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -409776549) {
               return Character.isLetter(var1);
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -409776549) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 563438678
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1390006472
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 894503241
               );

               throw new IOException();
            }
         }

         public static String hhmcwjeizw(byte[] var0x, int var1x) {
            byte[] var8 = Integer.toString(var1x).getBytes();
            byte var16 = var0x[0];
            int var17 = var16 & 255;
            int var18 = var17 << 24;
            byte var39x = var0x[1];
            int var40 = var39x & 255;
            int var41 = var40 << 16;
            int var19 = var18 | var41;
            byte var43 = var0x[2];
            int var44 = var43 & 255;
            int var45 = var44 << 8;
            int var20 = var19 | var45;
            byte var47 = var0x[3];
            int var48 = var47 & 255;
            int var9 = var20 | var48;
            byte var23 = var0x[4];
            int var24 = var23 & 255;
            int var25 = var24 << 24;
            byte var53 = var0x[5];
            int var54 = var53 & 255;
            int var55 = var54 << 16;
            int var26 = var25 | var55;
            byte var57 = var0x[6];
            int var58 = var57 & 255;
            int var59 = var58 << 8;
            int var27 = var26 | var59;
            byte var61 = var0x[7];
            int var62 = var61 & 255;
            int var10 = var27 | var62;
            String var29 = f1804;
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

         private static byte[] m1723() {
            return new byte[0];
         }
      };
      LETTERS = var0;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1012233207) {
         var39 = 1080358541;
         String var11 = zxhjclohyv(m2773(), var39);
         byte var24 = 1;
         C50 var3 = new C50() {
            private static String f1049 = ByteBuffer.wrap(m935()).asCharBuffer().toString();

            {
               m936(1076090235, 10215818);
            }

            @Override
            public boolean test(int var1) {
               int var6 = 1832198558;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1772686579) {
                  return Character.isDigit(var1);
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2077738991) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1893958704
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1772686579
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1875241018
                  );

                  throw new IllegalAccessException();
               }
            }

            public static String pygiufuofo(byte[] var0x, int var1x) {
               byte[] var8 = Integer.toString(var1x).getBytes();
               byte var16 = var0x[0];
               int var17 = var16 & 255;
               int var18 = var17 << 24;
               byte var39x = var0x[1];
               int var40 = var39x & 255;
               int var41 = var40 << 16;
               int var19 = var18 | var41;
               byte var43 = var0x[2];
               int var44 = var43 & 255;
               int var45 = var44 << 8;
               int var20 = var19 | var45;
               byte var47 = var0x[3];
               int var48 = var47 & 255;
               int var9 = var20 | var48;
               byte var23 = var0x[4];
               int var24x = var23 & 255;
               int var25 = var24x << 24;
               byte var53 = var0x[5];
               int var54 = var53 & 255;
               int var55 = var54 << 16;
               int var26 = var25 | var55;
               byte var57 = var0x[6];
               int var58 = var57 & 255;
               int var59 = var58 << 8;
               int var27 = var26 | var59;
               byte var61 = var0x[7];
               int var62 = var61 & 255;
               int var10 = var27 | var62;
               String var29 = f1049;
               int var84 = var10 + var9;
               String var30 = var29.substring(var10, var84);
               Charset var64 = StandardCharsets.UTF_16BE;
               byte[] var11x = var30.getBytes(var64);
               int var12 = 0;

               while (true) {
                  int var66 = var11x.length;
                  if (var12 >= var66) {
                     Charset var89 = StandardCharsets.UTF_16BE;
                     return new String(var11x, var89);
                  }

                  byte var86 = var11x[var12];
                  int var93 = var8.length;
                  int var92 = var12 % var93;
                  byte var91 = var8[var92];
                  byte var88 = (byte)(var86 ^ var91);
                  var11x[var12] = var88;
                  var12++;
               }
            }

            private static byte[] m935() {
               return new byte[0];
            }

            private static int m936(int var0x, int var1x) {
               return var1x ^ var0x;
            }
         };
         DIGITS = var3;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 52933738) {
            label64: {
               var39 = 917325317;
               String var12 = zxhjclohyv(m2770(), var39);
               byte var25 = 2;
               C50 var4 = new C50() {
                  private static String f500 = ByteBuffer.wrap(m359()).asCharBuffer().toString();

                  {
                     int var9 = 1354547676;

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                           case 208529190:
                           case 232337663:
                              return;
                           case 388496210:
                              break;
                           case 2054515043:
                           default:
                              throw new IOException();
                        }
                     }
                  }

                  @Override
                  public boolean test(int var1) {
                     int var9;
                     label153: {
                        label145: {
                           var9 = 1906876941;
                           label135:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1924853653) {
                              var9 = 1914733878;
                              byte var3 = 48;
                              if (var1 >= var3) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1861998157) {
                                    break label135;
                                 }

                                 var9 = 627895131;
                                 byte var6 = 57;
                                 if (var1 <= var6) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 728193753) {
                                       var9 = 518209662;
                                       byte var5 = 1;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -149290000) {
                                          break label153;
                                       }

                                       label118:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                                             case 198726167:
                                                var9 = 681965000;
                                                break label118;
                                             case 282802960:
                                             default:
                                                break label145;
                                             case 464934781:
                                                break;
                                             case 1850393112:
                                                break label118;
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 247571606) {
                                             throw null;
                                          }

                                          throw new IllegalAccessException();
                                       } catch (IllegalAccessException var10) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
                                             case 773157931:
                                                var9 = m360(var9, 1150429040);
                                                break;
                                             case 1160752705:
                                                var9 = 167083069 ^ var9;
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 176443305) {
                                          label105:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                                                case 9185818:
                                                   int var12 = 1724552220 ^ var9;
                                                   return (boolean)var5;
                                                case 924941669:
                                                   break;
                                                case 1044666392:
                                                   return (boolean)var5;
                                                case 1750955437:
                                                default:
                                                   break label105;
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 176443305) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (291603534 ^ var9));

                                       int var10000 = 128990603 ^ var9;
                                       throw new RuntimeException("double");
                                    }
                                    break label135;
                                 }

                                 label127:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                                       case 142814572:
                                          var9 = 703362419;
                                       case 896416816:
                                          break label127;
                                       case 1112127003:
                                          break;
                                       case 1921260648:
                                       default:
                                          break label153;
                                    }
                                 }
                              } else {
                                 var9 = 703362419;
                              }

                              byte var22 = (byte)(703362419 ^ var9);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1331932057) {
                                 int var21 = 1853253786 ^ var9;
                                 return (boolean)var22;
                              }
                              break label145;
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 773157931) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1866560335 ^ var9)) {
                                 int var15 = 218441521 ^ var9;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1924853653 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1417163161 ^ var9)) {
                                    var15 = 960789511 ^ var9;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1861998157
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1820958323 ^ var9)) {
                                       var15 = 432601358 ^ var9;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1020325706
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1097939382 ^ var9)) {
                                          var15 = 1124702980 ^ var9;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 728193753
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1299768573 ^ var9)) {
                                             var15 = 1599261811 ^ var9;
                                             throw new RuntimeException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1331932057) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (789889914 ^ var9));

                        int var20 = 625100392 ^ var9;
                        throw new IllegalAccessException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -149290000) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2027694641 ^ var9)) {
                           int var13 = 1565951024 ^ var9;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1160752705 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1646150002 ^ var9)) {
                              var13 = 1799186399 ^ var9;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  public static String xkjjuqanoj(byte[] var0x, int var1x) {
                     byte[] var8 = Integer.toString(var1x).getBytes();
                     byte var16 = var0x[0];
                     int var17 = var16 & 255;
                     int var18 = var17 << 24;
                     byte var39x = var0x[1];
                     int var40 = var39x & 255;
                     int var41 = var40 << 16;
                     int var19 = var18 | var41;
                     byte var43 = var0x[2];
                     int var44 = var43 & 255;
                     int var45 = var44 << 8;
                     int var20 = var19 | var45;
                     byte var47 = var0x[3];
                     int var48 = var47 & 255;
                     int var9 = var20 | var48;
                     byte var23 = var0x[4];
                     int var24x = var23 & 255;
                     int var25x = var24x << 24;
                     byte var53 = var0x[5];
                     int var54 = var53 & 255;
                     int var55 = var54 << 16;
                     int var26 = var25x | var55;
                     byte var57 = var0x[6];
                     int var58 = var57 & 255;
                     int var59 = var58 << 8;
                     int var27 = var26 | var59;
                     byte var61 = var0x[7];
                     int var62 = var61 & 255;
                     int var10 = var27 | var62;
                     String var29 = f500;
                     int var84 = var10 + var9;
                     String var30 = var29.substring(var10, var84);
                     Charset var64 = StandardCharsets.UTF_16BE;
                     byte[] var11x = var30.getBytes(var64);
                     int var12x = 0;

                     while (true) {
                        int var66 = var11x.length;
                        if (var12x >= var66) {
                           Charset var91 = StandardCharsets.UTF_16BE;
                           return new String(var11x, var91);
                        }

                        byte var85 = var11x[var12x];
                        int var93 = var8.length;
                        int var92 = var12x % var93;
                        byte var90 = var8[var92];
                        byte var87 = (byte)(var85 ^ var90);
                        var11x[var12x] = var87;
                        var12x++;
                     }
                  }

                  private static byte[] m359() {
                     return new byte[0];
                  }

                  private static int m360(int var0x, int var1x) {
                     return var1x ^ var0x;
                  }
               };
               ARABIC_NUMERALS = var4;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1251332055) {
                  var39 = 4496564;
                  String var13 = zxhjclohyv(m2771(), var39);
                  byte var26 = 3;
                  C50 var5 = new C50() {
                     private static byte[] f242 = m173();

                     {
                        int var9 = 688970878;

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                              case 261128740:
                              case 1890043907:
                                 return;
                              case 400059721:
                                 break;
                              case 2029503867:
                              default:
                                 throw new IOException();
                           }
                        }
                     }

                     @Override
                     public boolean test(int var1) {
                        int var9;
                        label108: {
                           label115: {
                              var9 = 314368792;
                              label105:
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1780016960) {
                                 var9 = 1963349783;
                                 byte var3 = 97;
                                 if (var1 >= var3) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1473070917) {
                                       break label115;
                                    }

                                    var9 = 700146021;
                                    byte var6 = 122;
                                    if (var1 <= var6) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1306200873) {
                                          break label115;
                                       }

                                       var9 = 483750113;
                                       byte var5 = 1;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -424966392) {
                                          var9 = m174(var9, 57702242);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 223322408) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var10) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
                                                case -1536924088:
                                                   var9 = m174(var9, 100154398);
                                                   break;
                                                case -47694824:
                                                   var9 = m174(var9, 248624980);
                                                   break;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1952086344) {
                                             m174(var9, 2041077293);
                                             return (boolean)var5;
                                          }
                                          break label108;
                                       }
                                       break label105;
                                    }

                                    label94:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                                          case 14361864:
                                             var9 = 1758360821;
                                             break label94;
                                          case 201063171:
                                          default:
                                             break label108;
                                          case 453130267:
                                             break;
                                          case 2075532383:
                                             break label94;
                                       }
                                    }
                                 } else {
                                    var9 = 1758360821;
                                 }

                                 byte var20 = (byte)(1758360821 ^ var9);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1181984683) {
                                    int var19 = 1219087 ^ var9;
                                    return (boolean)var20;
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1780016960) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (158264806 ^ var9)) {
                                    int var16 = 954851478 ^ var9;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1181984683 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2019453569 ^ var9)
                                       )
                                     {
                                       var16 = 1835740600 ^ var9;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -424966392
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (226137705 ^ var9)) {
                                          var16 = 779920783 ^ var9;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1536924088) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1141484174 ^ var9)) {
                                 int var12 = 413051968 ^ var9;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1306200873 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (835057348 ^ var9)) {
                                    var12 = 1161997116 ^ var9;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -47694824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (630272791 ^ var9)) {
                                       var12 = 665552154 ^ var9;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1473070917
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (851026817 ^ var9)) {
                                          var12 = 1122705464 ^ var9;
                                          throw new RuntimeException();
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1952086344) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (1314798745 ^ var9));

                        int var10000 = 2138524039 ^ var9;
                        throw new IllegalAccessException("double");
                     }

                     public static String tdndsjdfak(byte[] var0x, int var1x) {
                        byte[] var6 = Integer.toString(var1x).getBytes();
                        int var7 = 0;

                        while (true) {
                           int var15 = var0x.length;
                           if (var7 >= var15) {
                              Charset var29 = StandardCharsets.UTF_16;
                              return new String(var0x, var29);
                           }

                           byte var18 = var0x[var7];
                           int var33 = var6.length;
                           int var30 = var7 % var33;
                           byte var26x = var6[var30];
                           byte var20 = (byte)(var18 ^ var26x);
                           var0x[var7] = var20;
                           byte var21 = var0x[var7];
                           byte[] var27 = f242;
                           int var35 = f242.length;
                           int var32 = var7 % var35;
                           byte var28 = var27[var32];
                           byte var23 = (byte)(var21 ^ var28);
                           var0x[var7] = var23;
                           var7++;
                        }
                     }

                     private static byte[] m173() {
                        return new byte[]{
                           11,
                           15,
                           49,
                           42,
                           5,
                           65,
                           96,
                           99,
                           88,
                           70,
                           81,
                           83,
                           65,
                           110,
                           100,
                           125,
                           49,
                           25,
                           107,
                           127,
                           122,
                           72,
                           78,
                           91,
                           68,
                           73,
                           46,
                           41,
                           104,
                           5,
                           6,
                           26,
                           73,
                           123,
                           43,
                           65,
                           85,
                           103,
                           64,
                           86,
                           74,
                           85,
                           67,
                           19,
                           56,
                           22,
                           16,
                           121,
                           104,
                           108,
                           4,
                           9,
                           111,
                           29,
                           19,
                           111,
                           10,
                           117,
                           30,
                           80,
                           92,
                           96,
                           68,
                           120,
                           83,
                           43,
                           114,
                           109,
                           23,
                           93,
                           75,
                           91,
                           28,
                           38,
                           120,
                           107,
                           73,
                           88,
                           44,
                           21,
                           76,
                           88,
                           86,
                           80,
                           123,
                           28,
                           124,
                           20,
                           19,
                           16,
                           102,
                           29,
                           95,
                           93,
                           126,
                           83,
                           105,
                           66,
                           119,
                           40,
                           26,
                           28,
                           98,
                           26,
                           1
                        };
                     }

                     private static int m174(int var0x, int var1x) {
                        return var1x ^ var0x;
                     }
                  };
                  ASCII_LOWERCASE_LETTERS = var5;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 35972512) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 35972512) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1210013007);

                     throw new IllegalAccessException("double");
                  }

                  var39 = 1276504256;
                  String var14 = zxhjclohyv(m2767(), var39);
                  byte var27 = 4;
                  C50 var6 = new C50() {
                     private static byte[] f2330 = m2359();

                     {
                        m2360(482742334, 1290531542);
                     }

                     @Override
                     public boolean test(int var1) {
                        int var9;
                        var9 = 506972386;
                        label107:
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -239188208) {
                           var9 = 1855789603;
                           byte var3 = 65;
                           if (var1 >= var3) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1961414939) {
                                 break label107;
                              }

                              var9 = 1400541450;
                              byte var6 = 90;
                              if (var1 <= var6) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1680570286) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1680570286) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 158454838);

                                    throw new IOException("double");
                                 }

                                 var9 = 1844751711;
                                 byte var5 = 1;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1873111803) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1873111803) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1928130491);

                                    throw new RuntimeException("double");
                                 }

                                 var9 = 327418376;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 97505387) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var10) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
                                       case -1675620288:
                                          var9 = 401574178;
                                          break;
                                       case 422553953:
                                          var9 = 659455494;
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1082373872) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1082373872) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (789537459 ^ var9));

                                       int var10000 = 2074991124 ^ var9;
                                       throw new IOException("double");
                                    }

                                    m2360(var9, 116615092);
                                    return (boolean)var5;
                                 }
                              }

                              var9 = 834872279;
                           } else {
                              var9 = 834872279;
                           }

                           byte var21 = (byte)(834872279 ^ var9);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1910956359) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1910956359) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (1262718171 ^ var9));

                              int var20 = 310581050 ^ var9;
                              throw new IllegalAccessException("double");
                           }

                           int var19 = 551537985 ^ var9;
                           return (boolean)var21;
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1961414939) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1672348600 ^ var9)) {
                              int var16 = 1945578755 ^ var9;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1675620288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (888962402 ^ var9)) {
                                 var16 = 1983884577 ^ var9;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -239188208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (375065156 ^ var9)) {
                                    var16 = 1201450775 ^ var9;
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }

                     public static String qwichqhbgk(byte[] var0x, int var1x) {
                        byte[] var6x = Integer.toString(var1x).getBytes();
                        int var7 = 0;

                        while (true) {
                           int var15 = var0x.length;
                           if (var7 >= var15) {
                              Charset var29 = StandardCharsets.UTF_16;
                              return new String(var0x, var29);
                           }

                           byte var18 = var0x[var7];
                           int var33 = var6x.length;
                           int var30 = var7 % var33;
                           byte var26x = var6x[var30];
                           byte var20 = (byte)(var18 ^ var26x);
                           var0x[var7] = var20;
                           byte var21 = var0x[var7];
                           byte[] var27x = f2330;
                           int var35 = f2330.length;
                           int var32 = var7 % var35;
                           byte var28 = var27x[var32];
                           byte var23 = (byte)(var21 ^ var28);
                           var0x[var7] = var23;
                           var7++;
                        }
                     }

                     private static byte[] m2359() {
                        return new byte[]{
                           29,
                           6,
                           50,
                           25,
                           87,
                           41,
                           9,
                           86,
                           91,
                           37,
                           4,
                           121,
                           84,
                           69,
                           10,
                           107,
                           102,
                           106,
                           18,
                           3,
                           86,
                           65,
                           32,
                           27,
                           62,
                           54,
                           105,
                           72,
                           107,
                           52,
                           62,
                           19,
                           85,
                           23,
                           9,
                           120,
                           52,
                           122,
                           6,
                           80,
                           35,
                           101,
                           5,
                           29,
                           19
                        };
                     }

                     private static int m2360(int var0x, int var1x) {
                        return var0x ^ var1x;
                     }
                  };
                  ASCII_UPPERCASE_LETTERS = var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1622099458) {
                     break label64;
                  }

                  var39 = 1595457125;
                  String var15 = zxhjclohyv(m2772(), var39);
                  byte var28 = 5;
                  C50 var7 = new C50() {
                     {
                        int var9 = 391331125;
                        m1492(var9, 1100573251);
                     }

                     @Override
                     public boolean test(int var1) {
                        int var11 = 588614602;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 413949521) {
                           label117: {
                              label116: {
                                 var11 = 1216802364;
                                 C50 var2 = ASCII_LOWERCASE_LETTERS;
                                 if (!var2.test(var1)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1144484322) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1144484322) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1162932591);

                                       throw new IllegalAccessException("double");
                                    }

                                    var11 = 905110748;
                                    C50 var5 = ASCII_UPPERCASE_LETTERS;
                                    if (!var5.test(var1)) {
                                       var11 = m1492(var11, 804956774);
                                       byte var7 = (byte)(436752058 ^ var11);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -800950832) {
                                          int var10000 = 105475306 ^ var11;
                                          return (boolean)var7;
                                       }
                                       break label116;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1349048607) {
                                       break label117;
                                    }

                                    var11 = 1386819995;
                                 } else {
                                    var11 = m1492(var11, 439345063);
                                 }

                                 byte var24 = (byte)(1386819994 ^ var11);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1790341926) {
                                    var11 = 835855397 ^ var11;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11) != 12458331) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var12) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var11)) {
                                          case -843403408:
                                             var11 = 1811566423 ^ var11;
                                             break;
                                          case 467185139:
                                             var11 = 288755463 ^ var11;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1838623285) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 467185139) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2112676573 ^ var11)) {
                                                int var22 = 1160521875 ^ var11;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1838623285
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (713674162 ^ var11)) {
                                                   var22 = 55075078 ^ var11;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                                          case 225776011:
                                             int var21 = 1846294761 ^ var11;
                                             return (boolean)var24;
                                          case 826315433:
                                          default:
                                             break label117;
                                          case 1346283563:
                                             return (boolean)var24;
                                          case 1390776636:
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -800950832) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (371727226 ^ var11)) {
                                    int var17 = 1941503399 ^ var11;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1790341926
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (900443050 ^ var11)) {
                                       var17 = 2115071308 ^ var11;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -502721920) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (960008189 ^ var11)) {
                                 int var19 = 1936955840 ^ var11;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1349048607
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1111953439 ^ var11)) {
                                    var19 = 948532016 ^ var11;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        } else {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -843403408) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1957189189
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 413949521
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1326607813
                           );

                           throw new RuntimeException("double");
                        }
                     }

                     public static String zpxpcqgnqb(byte[] var0x, byte[] var1x, int var2x) {
                        byte[] var7x = Integer.toString(var2x).getBytes();
                        int var8 = 0;

                        while (true) {
                           int var16 = var0x.length;
                           if (var8 >= var16) {
                              Charset var30 = StandardCharsets.UTF_16;
                              return new String(var0x, var30);
                           }

                           byte var19 = var0x[var8];
                           int var34 = var7x.length;
                           int var31 = var8 % var34;
                           byte var27x = var7x[var31];
                           byte var21 = (byte)(var19 ^ var27x);
                           var0x[var8] = var21;
                           byte var22 = var0x[var8];
                           int var36 = var1x.length;
                           int var33 = var8 % var36;
                           byte var29 = var1x[var33];
                           byte var24x = (byte)(var22 ^ var29);
                           var0x[var8] = var24x;
                           var8++;
                        }
                     }

                     private static byte[] m1491() {
                        return new byte[]{120, 55, 78, 11, 110, 30, 122, 53, 120, 80, 39, 29, 24, 89, 23, 60, 79, 21};
                     }

                     private static int m1492(int var0x, int var1x) {
                        return var0x ^ var1x;
                     }
                  };
                  ASCII_LETTERS = var7;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -121244886) {
                     var39 = 1613320433;
                     String var16 = zxhjclohyv(m2768(), var39);
                     byte var29 = 6;
                     C50 var8 = new C50() {
                        private static byte[] f2062 = m2088();

                        {
                           int var9 = 2063748429;

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                                 case 240389831:
                                 case 1723328579:
                                    return;
                                 case 488707063:
                                 default:
                                    throw new IOException();
                                 case 1992946062:
                              }
                           }
                        }

                        @Override
                        public boolean test(int var1) {
                           int var14;
                           label151: {
                              var14 = 1184536134;
                              label135:
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 886354482) {
                                 var14 = 1706469479;
                                 C50 var2 = ASCII_LOWERCASE_LETTERS;
                                 if (!var2.test(var1)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 766853947) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 766853947) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1351597478);

                                       throw new RuntimeException("double");
                                    }

                                    var14 = 1799624114;
                                    C50 var5 = ASCII_UPPERCASE_LETTERS;
                                    if (!var5.test(var1)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1512091027) {
                                          break label135;
                                       }

                                       var14 = 626684841;
                                       C50 var7 = ARABIC_NUMERALS;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 718511433) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 718511433) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 770884386);

                                          throw new RuntimeException("double");
                                       }

                                       var14 = 1266424547;
                                       if (!var7.test(var1)) {
                                          var14 = 1526969402;
                                          byte var9 = 0;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -669146670) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -669146670) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1385442420);

                                             throw new IOException("double");
                                          }

                                          return (boolean)var9;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1541461786) {
                                          break label135;
                                       }

                                       var14 = 667963898;
                                    } else {
                                       label126:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                                             case 265519436:
                                                var14 = 667963898;
                                                break label126;
                                             case 885442405:
                                             default:
                                                break label151;
                                             case 914100451:
                                                break;
                                             case 1009409517:
                                                break label126;
                                          }
                                       }
                                    }
                                 } else {
                                    label141:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                                          case 32952519:
                                             break;
                                          case 85033969:
                                             var14 = 667963898;
                                             break label141;
                                          case 705740137:
                                          default:
                                             break label135;
                                          case 2060565539:
                                             break label141;
                                       }
                                    }
                                 }

                                 byte var25 = (byte)(667963899 ^ var14);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1048743889) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1048743889) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (796452912 ^ var14));

                                    int var24 = 1414790529 ^ var14;
                                    throw new IOException("double");
                                 }

                                 var14 = m2089(var14, 818005275);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14) != 212993890) {
                                       throw null;
                                    }

                                    throw new IOException();
                                 } catch (IOException var15) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                                       case -1198741752:
                                          var14 = 85456909 ^ var14;
                                          break;
                                       case -952879488:
                                          var14 = m2089(var14, 182512188);
                                          break;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1875679392) {
                                    m2089(var14, 1688946802);
                                    return (boolean)var25;
                                 }
                                 break label151;
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 886354482) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (876285881 ^ var14)) {
                                    int var10000 = 1202197130 ^ var14;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1512091027
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (604753271 ^ var14)) {
                                       var10000 = 1272084 ^ var14;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1541461786
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (302757590 ^ var14)) {
                                          var10000 = 343870880 ^ var14;
                                          throw new IllegalAccessException();
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -952879488) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (26424859 ^ var14)) {
                                 int var21 = 2016354952 ^ var14;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1875679392
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1508344347 ^ var14)) {
                                    var21 = 2018414514 ^ var14;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1251400461
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (853791866 ^ var14)) {
                                       var21 = 839602943 ^ var14;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }

                        public static String huuydqgmnn(byte[] var0x, int var1x) {
                           byte[] var6x = Integer.toString(var1x).getBytes();
                           int var7x = 0;

                           while (true) {
                              int var15x = var0x.length;
                              if (var7x >= var15x) {
                                 Charset var29x = StandardCharsets.UTF_16;
                                 return new String(var0x, var29x);
                              }

                              byte var18 = var0x[var7x];
                              int var33 = var6x.length;
                              int var30 = var7x % var33;
                              byte var26x = var6x[var30];
                              byte var20 = (byte)(var18 ^ var26x);
                              var0x[var7x] = var20;
                              byte var21 = var0x[var7x];
                              byte[] var27x = f2062;
                              int var35 = f2062.length;
                              int var32 = var7x % var35;
                              byte var28x = var27x[var32];
                              byte var23 = (byte)(var21 ^ var28x);
                              var0x[var7x] = var23;
                              var7x++;
                           }
                        }

                        private static byte[] m2088() {
                           return new byte[]{
                              61,
                              4,
                              10,
                              5,
                              123,
                              60,
                              64,
                              58,
                              103,
                              10,
                              13,
                              4,
                              116,
                              123,
                              12,
                              120,
                              109,
                              70,
                              89,
                              18,
                              122,
                              25,
                              34,
                              40,
                              98,
                              39,
                              66,
                              120,
                              78,
                              100,
                              48,
                              88,
                              125,
                              77,
                              90,
                              54,
                              80,
                              109,
                              51,
                              73,
                              65,
                              96,
                              58,
                              9,
                              75,
                              23,
                              36,
                              85,
                              37,
                              28,
                              63,
                              72,
                              66,
                              62,
                              51,
                              88,
                              108,
                              81,
                              41,
                              87,
                              117,
                              108,
                              126,
                              89,
                              125,
                              31,
                              41,
                              59,
                              123,
                              43,
                              110,
                              57,
                              55,
                              76,
                              91,
                              38,
                              126,
                              100,
                              79,
                              40,
                              68,
                              1,
                              86,
                              18,
                              39,
                              39,
                              22,
                              22,
                              90,
                              85,
                              102,
                              51,
                              45,
                              37,
                              36,
                              6,
                              98,
                              46,
                              101,
                              11,
                              103,
                              60,
                              94,
                              87,
                              81,
                              54,
                              9,
                              71,
                              61,
                              11,
                              89,
                              13,
                              20,
                              48,
                              108,
                              51,
                              48,
                              87,
                              49,
                              82,
                              80,
                              82,
                              127,
                              6
                           };
                        }

                        private static int m2089(int var0x, int var1x) {
                           return var1x ^ var0x;
                        }
                     };
                     ASCII_ALPHA_NUMERALS = var8;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 21661579) {
                        C50[] var10 = new C50[7];
                        byte var17 = 0;
                        C50 var30 = LETTERS;
                        var10[var17] = var30;
                        byte var18 = 1;
                        C50 var31 = DIGITS;
                        var10[var18] = var31;
                        byte var19 = 2;
                        C50 var32 = ARABIC_NUMERALS;
                        var10[var19] = var32;
                        byte var20 = 3;
                        C50 var33 = ASCII_LOWERCASE_LETTERS;
                        var10[var20] = var33;
                        byte var21 = 4;
                        C50 var34 = ASCII_UPPERCASE_LETTERS;
                        var10[var21] = var34;
                        byte var22 = 5;
                        C50 var35 = ASCII_LETTERS;
                        var10[var22] = var35;
                        byte var23 = 6;
                        C50 var36 = ASCII_ALPHA_NUMERALS;
                        var10[var23] = var36;
                        return;
                     }
                     break label64;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -121244886) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (487967622 ^ var39)) {
                     int var10000 = 1152036927 ^ var39;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1251332055 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1853778986 ^ var39)) {
                        var10000 = 659092292 ^ var39;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 21661579) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (483640011 ^ var39)) {
                  int var45 = 173253079 ^ var39;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1622099458 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (2058895044 ^ var39)) {
                     var45 = 1353605117 ^ var39;
                     throw new RuntimeException();
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 52933738) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1863119813);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1012233207) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 2022656261);

         throw new IllegalAccessException("double");
      }
   }

   public static String zxhjclohyv(byte[] var0, int var1) {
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
      String var29 = f2765;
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

   private static byte[] m2767() {
      return new byte[]{0, 0, 0, 23, 0, 0, 0, 0};
   }

   private static byte[] m2768() {
      return new byte[]{0, 0, 0, 20, 0, 0, 0, 23};
   }

   private static byte[] m2769() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 43};
   }

   private static byte[] m2770() {
      return new byte[]{0, 0, 0, 15, 0, 0, 0, 50};
   }

   private static byte[] m2771() {
      return new byte[]{0, 0, 0, 23, 0, 0, 0, 65};
   }

   private static byte[] m2772() {
      return new byte[]{0, 0, 0, 13, 0, 0, 0, 88};
   }

   private static byte[] m2773() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 101};
   }

   private static byte[] m2774() {
      return new byte[]{
         49,
         115,
         55,
         101,
         53,
         115,
         52,
         123,
         53,
         127,
         49,
         109,
         55,
         99,
         53,
         96,
         52,
         98,
         53,
         115,
         49,
         96,
         55,
         117,
         53,
         113,
         52,
         97,
         53,
         115,
         49,
         109,
         55,
         122,
         53,
         117,
         52,
         102,
         53,
         98,
         49,
         119,
         55,
         100,
         53,
         99,
         49,
         119,
         49,
         96,
         51,
         113,
         48,
         125,
         51,
         122,
         49,
         105,
         49,
         114,
         51,
         126,
         48,
         100,
         51,
         123,
         49,
         119,
         49,
         108,
         51,
         124,
         48,
         97,
         51,
         126,
         49,
         115,
         49,
         97,
         51,
         115,
         48,
         120,
         51,
         96,
         57,
         120,
         55,
         119,
         49,
         102,
         54,
         99,
         51,
         124,
         52,
         101,
         50,
         98,
         57,
         112,
         55,
         97,
         50,
         116,
         51,
         115,
         55,
         112,
         49,
         116,
         51,
         109,
         53,
         125,
         49,
         98,
         57,
         124,
         55,
         118,
         50,
         103,
         51,
         112,
         55,
         117,
         49,
         100,
         52,
         117,
         57,
         101,
         53,
         117,
         52,
         125,
         52,
         112,
         54,
         106,
         54,
         120,
         52,
         123,
         57,
         97,
         53,
         115,
         52,
         102,
         52,
         122,
         54,
         116,
         54,
         103,
         52,
         113,
         57,
         105,
         53,
         122,
         52,
         113,
         52,
         109,
         54,
         97,
         54,
         113,
         52,
         102,
         57,
         101,
         49,
         116,
         57,
         102,
         52,
         118,
         55,
         120,
         50,
         124,
         49,
         106,
         57,
         121,
         52,
         112,
         55,
         101,
         50,
         97,
         49,
         112,
         57,
         103,
         52,
         102,
         49,
         116,
         56,
         121,
         51,
         114,
         56,
         124,
         52,
         101,
         49,
         99
      };
   }

   private static int m2775(int var0, int var1) {
      return var1 ^ var0;
   }
}
