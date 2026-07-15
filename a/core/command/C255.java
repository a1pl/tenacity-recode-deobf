package a.core.command;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import org.lwjgl.input.Keyboard;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C255 extends C256 {
   private static int f1492;
   private transient int f1493;
   private static String[] f1494 = new String[17];

   public C255() {
      int var9 = 1391351783;
      String[] var6 = new String[0];
      super("bind", "Binds a module to a certain key", ".bind [module] [key]", var6);

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
            case 11376801:
            case 1232147677:
               this.f1493 = 771884364 ^ f1492;
               return;
            case 814845439:
            default:
               throw new RuntimeException();
            case 1057182640:
         }
      }
   }

   @Override
   public void execute(String[] var1) {
      int var42;
      label231: {
         label212: {
            label221: {
               var42 = 111921725;
               label201:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 895373800) {
                  var42 = 1766884304;
                  int var8 = var1.length;
                  byte var3 = 2;
                  if (var8 != var3) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1250172547) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1250172547) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1347459168
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -558302710
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1848795376
                        );

                        throw new RuntimeException("double");
                     }

                     var42 = 462995589;
                     this.usage();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -591002584) {
                        label179:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                              case 91745945:
                                 var42 = 83717444;
                              case 707497833:
                                 break label179;
                              case 1123703148:
                                 break;
                              case 1824560115:
                              default:
                                 break label231;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 78484114) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var44) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                              case -558302710:
                                 var42 ^= 45472877;
                                 break;
                              case 669739552:
                                 var42 ^= 1570745960;
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -887744158) {
                           m1299(var42, 1504984833);
                           return;
                        }
                     }
                     break label221;
                  }

                  label208:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                        case 202085939:
                           var42 = 1700037427;
                           break label208;
                        case 943560600:
                        default:
                           break label221;
                        case 1074839759:
                           break label208;
                        case 1641187279:
                     }
                  }

                  byte var20 = (byte)(1700037427 ^ var42);
                  String var6 = var1[var20];
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 715397531) {
                     break label221;
                  }

                  var42 ^= 627690248;

                  try {
                     C342 var12 = C359.INSTANCE.getModuleCollection();
                     C72 var7 = var12.getModuleByName(var6);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 32129498) {
                        break label212;
                     }

                     var42 ^= 317552703;
                     C369 var15 = var7.getKeybind();
                     byte var4 = (byte)(1389375493 ^ var42);
                     int var25 = Keyboard.getKeyIndex(var1[var4].toUpperCase());
                     var15.setCode(var25);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1769897950) {
                        break label201;
                     }

                     var42 ^= 1682240791;
                     StringBuilder var26 = new StringBuilder();
                     String var32 = kfctkwjdnb(m1297(), m1296(), var42);
                     StringBuilder var27 = var26.append(var32);
                     String var34 = var7.getName();
                     StringBuilder var28 = var27.append(var34);
                     String var35 = kfctkwjdnb(m1298(), m1296(), var42);
                     StringBuilder var29 = var28.append(var35);
                     byte var5 = (byte)(915719442 ^ var42);
                     String var38 = var1[var5].toUpperCase();
                     String var31 = var29.append(var38).toString();
                     this.sendChatWithPrefix(var31);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1264179047) {
                        break label221;
                     }
                  } catch (Exception var45) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                        case -1769897950:
                           var42 ^= 1176803455;
                           break;
                        case -1264179047:
                           var42 ^= 576744808;
                           break;
                        case 32129498:
                           var42 ^= 1422516288;
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1482341416) {
                        var42 ^= 704759173;
                        this.usage();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -139759631) {
                           int var10000 = 1042518483 ^ var42;
                           return;
                        }
                        break label231;
                     }
                     break label221;
                  }

                  var42 = 1301547583 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -670664349) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -670664349) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (426206623 ^ var42));

                     int var49 = 2019406839 ^ var42;
                     throw new IllegalAccessException("double");
                  }

                  var42 = m1299(var42, 1908036710);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 80316005) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var43) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                        case -287842790:
                           var42 = 263021509 ^ var42;
                           break;
                        case 1440012880:
                           var42 = 1489830732 ^ var42;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1816346574) {
                     int var48 = 1386308651 ^ var42;
                     return;
                  }
                  break label231;
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1769897950) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1614095136 ^ var42)) {
                     int var50 = 1287572496 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 895373800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1700759599 ^ var42)) {
                        var50 = 1449666481 ^ var42;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 669739552) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (2059867354 ^ var42)) {
                  int var57 = 175159078 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -591002584 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (669645859 ^ var42)) {
                     var57 = 1815941590 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -887744158 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (928021670 ^ var42)) {
                        var57 = 1127227524 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1482341416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (955505366 ^ var42)) {
                           var57 = 1001691587 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 715397531 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1083559430 ^ var42)) {
                              var57 = 120475845 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1264179047 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (184434588 ^ var42)) {
                                 var57 = 1417675824 ^ var42;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 32129498) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (513763684 ^ var42));

         int var52 = 145047962 ^ var42;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 112714088) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1084091562 ^ var42)) {
            int var53 = 211065110 ^ var42;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -287842790 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (333887059 ^ var42)) {
               var53 = 1396731355 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1816346574 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (407158457 ^ var42)) {
                  var53 = 814025589 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -139759631 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1153216635 ^ var42)) {
                     var53 = 2022759271 ^ var42;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }
   }

   static {
      f1494[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f1494[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f1494[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f1494[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f1494[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f1494[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f1494[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f1494[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f1494[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f1494[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f1494[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f1494[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f1494[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f1494[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f1494[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f1494[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f1494[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(-3675988478233548330L).nextInt();
      f1492 = -631172173 ^ var3;
   }

   public static String kfctkwjdnb(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1296() {
      return new byte[]{
         39,
         104,
         115,
         27,
         63,
         55,
         43,
         105,
         46,
         3,
         91,
         127,
         70,
         80,
         6,
         23,
         84,
         12,
         29,
         62,
         14,
         88,
         104,
         28,
         124,
         86,
         48,
         48,
         51,
         78,
         97,
         82,
         32,
         88,
         117,
         126,
         95,
         80,
         3,
         116,
         76,
         28,
         121,
         6,
         49
      };
   }

   private static byte[] m1297() {
      return new byte[]{
         -32, -90, 70, 127, 14, 107, 31, 41, 29, 26, 106, 33, 113, 4, 63, 90, 96, 93, 36, 102, 59, 1, 89, 65, 72, 66, 3, 111, 2, 20, 86, 17, 25, 76
      };
   }

   private static byte[] m1298() {
      return new byte[]{-32, -90, 70, 12, 14, 122, 31, 50, 29, 26};
   }

   private static int m1299(int var0, int var1) {
      return var1 ^ var0;
   }
}
