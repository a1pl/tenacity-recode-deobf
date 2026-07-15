package a.core.command;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C171 extends C256 {
   private static int f981;
   private transient int f982;
   private static String[] f983 = new String[13];

   public C171() {
      String[] var8 = new String[]{"t"};
      super("toggle", "Toggles a module", ".t [module]", var8);
      int var11 = 2062971402;
      this.f982 = 315520813 ^ f981;
      var11 = m895(var11, 1863635150);
      int var10000 = 2142925117 ^ var11;
   }

   @Override
   public void execute(String[] var1) {
      int var46;
      label230: {
         label213: {
            label212: {
               label211: {
                  var46 = 1613267305;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 21236555) {
                     var46 = 177397181;
                     if (var1.length == 0) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1419177448) {
                           break label230;
                        }

                        var46 = 35643319;
                        this.usage();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 285146552) {
                           var46 = m895(var46, 31149340);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 59263556) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var44) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                 case -2140285327:
                                    var46 = 366262859 ^ var46;
                                    break;
                                 case 505714008:
                                    var46 = 639472174 ^ var46;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 784860201) {
                              label170:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                    case 152721176:
                                    default:
                                       break label170;
                                    case 156521688:
                                       int var61 = 1784807623 ^ var46;
                                       return;
                                    case 241197958:
                                       return;
                                    case 1583586381:
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 505714008) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1946509307 ^ var46)) {
                                 int var62 = 1437706046 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 784860201 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (243807158 ^ var46)) {
                                    var62 = 830374466 ^ var46;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -2140285327
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1631285553 ^ var46)) {
                                       var62 = 959823128 ^ var46;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -896610616
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1390717109 ^ var46)) {
                                          var62 = 2110520106 ^ var46;
                                          throw new IllegalAccessException();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                        break label211;
                     }

                     var46 = m895(var46, 1450994362);
                     Stream var10 = Arrays.stream(var1);
                     Stream var11 = var10.skip(0L);
                     Collector var22 = Collectors.joining(ckpoofgaxu(m890(), m889(), var46));
                     String var5 = var11.collect(var22);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -411715526) {
                        var46 = 2013556644 ^ var46;
                        C342 var15 = C359.INSTANCE.getModuleCollection();
                        C72 var6 = var15.getModuleByName(var5);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 659997977) {
                           var46 = 1241038492 ^ var46;
                           if (var6 == null) {
                              var46 = 2103513056 ^ var46;
                              StringBuilder var29 = new StringBuilder();
                              String var38 = ckpoofgaxu(m893(), m889(), var46);
                              StringBuilder var30 = var29.append(var38);
                              StringBuilder var31 = var30.append(var5);
                              String var40 = ckpoofgaxu(m894(), m889(), var46);
                              String var33 = var31.append(var40).toString();
                              this.sendChatWithPrefix(var33);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -2086973704) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -2086973704) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (655968801 ^ var46));

                                 int var57 = 339740297 ^ var46;
                                 throw new RuntimeException("double");
                              }

                              int var56 = 1606969757 ^ var46;
                              return;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1754477051) {
                              break label212;
                           }

                           var46 ^= 1746285654;
                           var6.toggle();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 673354568) {
                              break label212;
                           }

                           var46 = 2083895701 ^ var46;
                           StringBuilder var24 = new StringBuilder();
                           String var34 = ckpoofgaxu(m891(), m889(), var46);
                           StringBuilder var25 = var24.append(var34);
                           String var36 = var6.getName();
                           StringBuilder var26 = var25.append(var36);
                           String var37 = ckpoofgaxu(m892(), m889(), var46);
                           String var28 = var26.append(var37).toString();
                           this.sendChatWithPrefix(var28);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -913350685) {
                              break label213;
                           }

                           label196:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                 case 69174213:
                                    break label196;
                                 case 181452809:
                                    var46 ^= 1616917029;
                                    break label196;
                                 case 385356262:
                                 default:
                                    break label230;
                                 case 1725946676:
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 17731397) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var45) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                 case -896610616:
                                    var46 ^= 2087878757;
                                    break;
                                 case 735583632:
                                    var46 ^= 1616402958;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 689622499) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                    case 66328831:
                                       int var52 = 714627582 ^ var46;
                                       return;
                                    case 471528043:
                                       return;
                                    case 844165245:
                                       break;
                                    case 1581504169:
                                    default:
                                       break label213;
                                 }
                              }
                           }
                        }
                        break label211;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 21236555) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1505166589 ^ var46)) {
                        int var10000 = 1188489771 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -411715526 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1568700823 ^ var46)) {
                           var10000 = 1415053109 ^ var46;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 285146552) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1501733096 ^ var46)) {
                     int var58 = 1610676297 ^ var46;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 689622499 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1953831991 ^ var46)) {
                        var58 = 1452701156 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 659997977 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1285215898 ^ var46)) {
                           var58 = 1903759922 ^ var46;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1754477051) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (278203893 ^ var46)) {
                  int var54 = 1042851879 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 673354568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (611928198 ^ var46)) {
                     var54 = 1497243482 ^ var46;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -913350685) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (2080014922 ^ var46));

         int var53 = 1139629580 ^ var46;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 735583632) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1497537421 ^ var46)) {
            int var66 = 1580870460 ^ var46;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1419177448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1561898464 ^ var46)) {
               var66 = 862383151 ^ var46;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f983[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f983[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f983[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f983[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f983[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f983[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f983[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f983[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f983[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f983[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f983[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f983[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f983[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(-9194678923194586629L).nextInt();
      f981 = -635311594 ^ var3;
   }

   public static String ckpoofgaxu(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m889() {
      return new byte[]{86, 98, 15, 14, 56, 80, 80, 39, 102, 5, 23, 86, 52, 48};
   }

   private static byte[] m890() {
      return new byte[]{-103, -88, 58, 23};
   }

   private static byte[] m891() {
      return new byte[]{-102, -83, 60, 105, 11, 14, 100, 120, 87, 80, 37, 10, 7, 102, 101, 55, 59, 22};
   }

   private static byte[] m892() {
      return new byte[]{-102, -83, 60, 28};
   }

   private static byte[] m893() {
      return new byte[]{-102, -86, 58, 99, 1, 1, 97, 123, 95, 23, 32, 14, 13, 102, 111, 55, 54, 66, 10, 11, 101, 123, 95, 28, 38, 77};
   }

   private static byte[] m894() {
      return new byte[]{
         -102, -86, 58, 21, 1, 73, 97, 122, 95, 88, 32, 6, 13, 122, 111, 115, 54, 89, 10, 8, 101, 106, 95, 28, 38, 10, 13, 122, 97, 62, 54, 68, 1, 21, 105, 63
      };
   }

   private static int m895(int var0, int var1) {
      return var0 ^ var1;
   }
}
