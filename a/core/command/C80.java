package a.core.command;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C80 extends C256 {
   private static int f409;
   private transient int f410;
   private static byte[] f411 = m285();
   private static String[] f412 = new String[15];

   public C80() {
      int var9 = 41224949;
      String[] var6 = new String[0];
      super("clearbinds", "Clears all of your keybinds", ".clearbinds", var6);

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
            case 38647856:
            case 2025564241:
               this.f410 = 1875367567 ^ f409;
               return;
            case 1735319598:
               break;
            case 1783174075:
            default:
               throw new IOException();
         }
      }
   }

   @Override
   public void execute(String[] var1) {
      int var36;
      label175: {
         var36 = 1090316086;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 132594098) {
            var36 = 1150515537;
            int var4 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 614189706) {
               var36 = 1823700326;
               Iterator var5 = C359.INSTANCE.getModuleCollection().getModules().iterator();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1704700723) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1704700723) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 942763559);

                  throw new RuntimeException("double");
               }

               var36 = 1134171334;

               label164:
               while (true) {
                  if (var5.hasNext() == (1134171334 ^ var36)) {
                     var36 = 2134970409 ^ var36;
                     StringBuilder var23 = new StringBuilder();
                     String var28 = ghiclumtto(m286(), var36);
                     StringBuilder var24 = var23.append(var28);
                     StringBuilder var25 = var24.append(var4);
                     String var30 = ghiclumtto(m287(), var36);
                     String var27 = var25.append(var30).toString();
                     this.sendChatWithPrefix(var27);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -422041735) {
                        int var52 = 1535389867 ^ var36;
                        return;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -422041735) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (1634909172 ^ var36));

                     int var51 = 728633440 ^ var36;
                     throw new IllegalAccessException("double");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 483436082) {
                     break label175;
                  }

                  var36 = 1316925648 ^ var36;
                  C72 var6 = (C72)var5.next();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1864704176) {
                     break;
                  }

                  var36 ^= 1328883456;
                  C369 var7 = var6.getKeybind();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 378280114) {
                     break;
                  }

                  var36 ^= 202568543;
                  if (var7.getCode() != (1321431113 ^ var36)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1981514314) {
                        break;
                     }

                     var36 ^= 1172920306;
                     byte var3 = (byte)(187312059 ^ var36);
                     var7.setCode(var3);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1498496472) {
                        break;
                     }

                     var36 ^= 58207002;
                     var4 += 139594912 ^ var36;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1116759304) {
                        break;
                     }

                     var36 ^= 823077830;
                  } else {
                     var36 ^= 2006865710;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -890684615) {
                     break;
                  }

                  var36 = m288(var36, 866403012);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36) != 88292882) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var34) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var36)) {
                        case 1430923083:
                           var36 = 1334741454 ^ var36;
                           break;
                        case 1472933144:
                           var36 = m288(var36, 803121284);
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 691956025) {
                        break label175;
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                           case 134035548:
                              var36 ^= 1723718113;
                           case 267114741:
                              continue label164;
                           case 1367857714:
                              break;
                           case 1870662138:
                           default:
                              break label175;
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1981514314) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (961386522 ^ var36)) {
               int var10000 = 1451644861 ^ var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1430923083 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1678910157 ^ var36)) {
                  var10000 = 800693934 ^ var36;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 989438499 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (526937972 ^ var36)) {
                     var10000 = 1838924256 ^ var36;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 614189706 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (658963207 ^ var36)) {
                        var10000 = 455889820 ^ var36;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -890684615 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (945438499 ^ var36)) {
                           var10000 = 1930133733 ^ var36;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1498496472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (724853481 ^ var36)) {
                              var10000 = 131963874 ^ var36;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1472933144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (830088120 ^ var36)) {
                                 var10000 = 18869551 ^ var36;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 378280114 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1784234077 ^ var36)) {
                                    var10000 = 1053856551 ^ var36;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1864704176
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1169524365 ^ var36)) {
                                       var10000 = 1376286466 ^ var36;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1116759304
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (353666466 ^ var36)) {
                                          var10000 = 372157077 ^ var36;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 132594098
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1324147397 ^ var36)) {
                                             var10000 = 26240309 ^ var36;
                                             throw new RuntimeException();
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
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 483436082) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1813999227 ^ var36)) {
            int var49 = 1644036259 ^ var36;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 691956025 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (491398866 ^ var36)) {
               var49 = 425121615 ^ var36;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   static {
      f412[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f412[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f412[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f412[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f412[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f412[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f412[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f412[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f412[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f412[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f412[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f412[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f412[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f412[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f412[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(-3916186275371746281L).nextInt();
      f409 = 1864043941 ^ var3;
   }

   public static String ghiclumtto(byte[] var0, int var1) {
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
         byte[] var28 = f411;
         int var35 = f411.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m285() {
      return new byte[]{44, 27, 3, 123, 42, 9, 33, 114, 81, 15, 98, 42, 87, 73, 77, 113, 10, 118, 72, 35, 102, 88, 112, 65, 123, 60, 32, 16, 86, 35, 31, 107};
   }

   private static byte[] m286() {
      return new byte[]{-29, -44, 49, 9, 19, 88, 23, 42, 97, 92, 83, 105, 101, 89, 116, 42, 60, 44, 120, 113, 87, 9, 66, 3, 66, 97, 22, 66, 102, 53, 46, 123};
   }

   private static byte[] m287() {
      return new byte[]{
         -29,
         -44,
         49,
         107,
         19,
         92,
         23,
         43,
         97,
         92,
         83,
         111,
         101,
         21,
         116,
         44,
         60,
         51,
         120,
         52,
         87,
         9,
         66,
         23,
         66,
         98,
         22,
         67,
         102,
         119,
         46,
         47,
         30,
         78,
         58,
         39,
         28,
         17
      };
   }

   private static int m288(int var0, int var1) {
      return var1 ^ var0;
   }
}
