package a.core.util;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C76 {
   private static int f386;
   private transient int f387;
   private static byte[] f388 = m267();
   private static String[] f389 = new String[15];

   public C76() {
      int var4 = 183507792;
      this.f387 = 375169267 ^ f386;
      m274(var4, 9456461);
   }

   public static ChannelPipeline decodeEncodePlacement(ChannelPipeline var0, String var1, String var2, ChannelHandler var3) {
      int var34;
      label245: {
         label227: {
            label237: {
               var34 = 611853904;
               label207:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 599863937) {
                  var34 = 1252669508;
                  byte var9 = -1;
                  int var12 = var1.hashCode();
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12 ^ var34)) {
                     case 24567685:
                        var34 = m274(var34, 1093729649);
                        String var5 = gnnftnkmtk(m268(), var34);
                        if (var1.equals(var5) != (194692405 ^ var34)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1557539240) {
                              break label207;
                           }

                           var34 ^= 2013626563;
                           var9 = (byte)(1939817974 ^ var34);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1661325389) {
                              break label207;
                           }

                           var34 = 841020623 ^ var34;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 258156257) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var36) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                 case -831448701:
                                    var34 = 1848817427 ^ var34;
                                    break;
                                 case 234719690:
                                    var34 = 1447240986 ^ var34;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1075535592) {
                              break label207;
                           }

                           var34 ^= 988213236;
                        } else {
                           var34 = m274(var34, 645971682);
                        }
                        break;
                     case 109925441:
                        label221:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                              case 11110313:
                                 var34 = 1460053681;
                                 break label221;
                              case 1156212454:
                              default:
                                 break label227;
                              case 1241690025:
                                 break label221;
                              case 1783258677:
                           }
                        }

                        String var31 = gnnftnkmtk(m271(), var34);
                        if (var1.equals(var31) != (1460053681 ^ var34)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1204472438) {
                              break label207;
                           }

                           var34 = 482888046 ^ var34;
                           var9 = (byte)(1271853022 ^ var34);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1584889594) {
                              break label237;
                           }

                           var34 = 1725207560 ^ var34;
                        } else {
                           var34 ^= 2048712038;
                        }
                        break;
                     default:
                        var34 = m274(var34, 1739604883);
                  }

                  label193:
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9 ^ var34)) {
                     case 123953898:
                        var34 = m274(var34, 1147942131);
                        String var30 = gnnftnkmtk(m269(), var34);
                        if (var0.get(var30) == null) {
                           m274(var34, 680805921);
                           return var0.addBefore(var1, var2, var3);
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1269987619) {
                           break label237;
                        }

                        var34 = 785849727 ^ var34;
                        var1 = gnnftnkmtk(m272(), var34);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1024103130) {
                           break label227;
                        }

                        var34 = 69965139 ^ var34;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 48013845) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var35) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                              case -816464591:
                                 var34 = 560237491 ^ var34;
                                 break;
                              case 475412546:
                                 var34 = m274(var34, 1527053085);
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -999169880) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                 case 261328102:
                                    int var55 = 1500263696 ^ var34;
                                    return var0.addBefore(var1, var2, var3);
                                 case 1268894502:
                                    return var0.addBefore(var1, var2, var3);
                                 case 1509069240:
                                 default:
                                    break label245;
                                 case 2146091376:
                              }
                           }
                        }
                        break;
                     case 123953908:
                        label213:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                              case 123953898:
                                 var34 ^= 696795057;
                                 break label213;
                              case 413596235:
                                 break;
                              case 576786086:
                                 break label213;
                              case 944147050:
                              default:
                                 break label193;
                           }
                        }

                        String var28 = gnnftnkmtk(m270(), var34);
                        if (var0.get(var28) == null) {
                           int var42 = 1164987747 ^ var34;
                           return var0.addBefore(var1, var2, var3);
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 613557040) {
                           var34 = 1459855933 ^ var34;
                           var1 = gnnftnkmtk(m273(), var34);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1668336934) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1668336934) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (1413337577 ^ var34));

                              int var41 = 821921395 ^ var34;
                              throw new IOException("double");
                           }

                           int var10000 = 309587806 ^ var34;
                           return var0.addBefore(var1, var2, var3);
                        }
                        break label245;
                     default:
                        m274(var34, 1828221650);
                        return var0.addBefore(var1, var2, var3);
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1204472438) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1272450026 ^ var34)) {
                     int var43 = 1540616897 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 252725290 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1756050845 ^ var34)) {
                        var43 = 515127178 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -999169880 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (172646631 ^ var34)) {
                           var43 = 219278354 ^ var34;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1075535592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1826205195 ^ var34)) {
                              var43 = 1228051407 ^ var34;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 234719690 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (746725972 ^ var34)) {
                                 var43 = 1678703708 ^ var34;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1431421474 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1896740290 ^ var34)
                                    )
                                  {
                                    var43 = 690024918 ^ var34;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -831448701
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (525956193 ^ var34)) {
                                       var43 = 959736947 ^ var34;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 599863937
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1362597522 ^ var34)) {
                                          var43 = 1092038250 ^ var34;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1557539240
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1300563550 ^ var34)) {
                                             var43 = 892871369 ^ var34;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1661325389
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (835557785 ^ var34)) {
                                                var43 = 197191228 ^ var34;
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
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1584889594) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1420561865 ^ var34)) {
                  int var57 = 29776096 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1758715577 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1830900839 ^ var34)) {
                     var57 = 1073720884 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1269987619 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1345749648 ^ var34)) {
                        var57 = 1901377400 ^ var34;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1024103130) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (1989740050 ^ var34));

         int var56 = 107629332 ^ var34;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 613557040) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (45310241 ^ var34)) {
            int var53 = 1305438360 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -816464591 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1242188714 ^ var34)) {
               var53 = 1671938030 ^ var34;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f389[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f389[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f389[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f389[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f389[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f389[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f389[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f389[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f389[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f389[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f389[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f389[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f389[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f389[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f389[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(2058731076556693675L).nextInt();
      f386 = 2113705613 ^ var3;
   }

   public static String gnnftnkmtk(byte[] var0, int var1) {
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
         byte[] var27 = f388;
         int var35 = f388.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m267() {
      return new byte[]{
         115,
         50,
         80,
         100,
         112,
         122,
         53,
         122,
         92,
         16,
         3,
         122,
         29,
         123,
         68,
         13,
         66,
         45,
         118,
         50,
         68,
         11,
         123,
         13,
         103,
         66,
         107,
         116,
         42,
         124,
         94,
         52,
         41,
         107,
         38,
         52,
         34,
         17,
         9,
         34,
         36,
         11,
         16,
         79,
         63,
         53,
         40,
         21,
         74,
         1,
         122,
         61,
         97,
         69,
         7,
         67,
         97,
         63,
         42,
         50,
         97,
         96,
         66,
         7,
         68,
         23,
         5,
         62,
         86,
         60,
         10,
         92,
         95,
         61,
         37,
         122,
         17,
         35,
         46,
         35,
         123,
         105,
         66,
         108,
         120,
         127,
         55,
         69,
         69,
         3,
         90,
         49,
         55,
         8,
         39,
         14,
         87,
         63,
         126,
         49,
         101,
         127,
         119,
         21,
         65,
         16,
         108,
         36,
         17,
         105,
         33
      };
   }

   private static byte[] m268() {
      return new byte[]{-68, -12, 100, 54, 73, 45, 1, 41, 105, 78, 58, 42, 43, 39, 118, 75};
   }

   private static byte[] m269() {
      return new byte[]{-68, -6, 102, 43, 67, 37, 4, 42, 100, 5, 50, 41, 43, 39, 119, 88, 115, 115, 78, 110, 117, 89, 77, 70};
   }

   private static byte[] m270() {
      return new byte[]{-70, -5, 102, 43, 68, 37, 6, 43, 107, 11, 53, 38, 41, 35, 119, 94, 117, 116, 64, 111, 112, 88, 72, 79};
   }

   private static byte[] m271() {
      return new byte[]{-68, -7, 102, 49, 64, 33, 6, 47, 100, 78, 50, 42, 43, 46, 116, 74};
   }

   private static byte[] m272() {
      return new byte[]{-68, -1, 96, 35, 71, 38, 1, 44, 109, 8, 50, 44, 45, 47, 115, 91, 118, 117, 71, 99, 117, 92, 75, 78};
   }

   private static byte[] m273() {
      return new byte[]{-68, -7, 96, 32, 64, 36, 5, 45, 109, 4, 50, 43, 45, 39, 116, 89, 114, 116, 71, 111, 117, 90, 75, 77};
   }

   private static int m274(int var0, int var1) {
      return var1 ^ var0;
   }
}
