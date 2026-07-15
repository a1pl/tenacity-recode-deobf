package a.core.command;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C377 extends C256 {
   private static int f2298;
   private transient int f2299;
   private static byte[] f2300 = m2321();
   private static String[] f2301 = new String[19];

   public C377() {
      int var9 = 20881580;
      String[] var6 = new String[0];
      super("vclip", "vertical clip", ".vclip [distance]", var6);
      m2324(var9, 1992066625);
      var9 = 2005018349;
      this.f2299 = 1170291728 ^ f2298;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
            case 126639337:
               var9 = 608567540;
            case 1099587532:
               int var10000 = 890576071 ^ var9;
               return;
            case 890892777:
            default:
               throw new RuntimeException();
            case 1025667698:
         }
      }
   }

   @Override
   public void execute(String[] var1) {
      int var47;
      label189: {
         label188: {
            var47 = 1619809181;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 73571563) {
               var47 = 1577971589;
               int var9 = var1.length;
               byte var3 = 1;
               if (var9 != var3) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -261129174) {
                     break label189;
                  }

                  var47 = 161183908;
                  this.usage();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1289471264) {
                     label176:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                           case 43855910:
                              var47 = 964365796;
                              break label176;
                           case 250594707:
                           default:
                              break label188;
                           case 417167165:
                              break label176;
                           case 486713253:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 257840018) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var48) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                           case -1369789005:
                              var47 = m2324(var47, 1104185928);
                              break;
                           case -875008223:
                              var47 = 224449050 ^ var47;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1595998223) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1595998223) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (384452751 ^ var47));

                           int var53 = 617980989 ^ var47;
                           throw new RuntimeException("double");
                        }

                        int var10000 = 1201578064 ^ var47;
                        return;
                     }
                  }
               } else {
                  label194: {
                     var47 = 1124238273;

                     try {
                        EntityPlayerSP var12 = this.mc.thePlayer;
                        double var24 = this.mc.thePlayer.posX;
                        double var34 = this.mc.thePlayer.posY;
                        byte var7 = 0;
                        double var39 = Double.parseDouble(var1[var7]);
                        double var36 = var34 + var39;
                        double var44 = this.mc.thePlayer.posZ;
                        var12.setPosition(var24, var36, var44);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 403971594) {
                           break label194;
                        }

                        var47 = 1421508234;
                        StringBuilder var13 = new StringBuilder();
                        String var26 = ibztufeyes(m2322(), var47);
                        StringBuilder var14 = var13.append(var26);
                        byte var4 = 0;
                        double var29 = Double.parseDouble(var1[var4]);
                        StringBuilder var15 = var14.append(var29);
                        String var31 = ibztufeyes(m2323(), var47);
                        C129.print(var15.append(var31).toString());
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1512836014) {
                           break label188;
                        }
                     } catch (NumberFormatException var50) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                           case -1512836014:
                              var47 = m2324(var47, 1257341486);
                              break;
                           case 403971594:
                              var47 ^= 1565097829;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -228596448) {
                           var47 = 59413253 ^ var47;
                           this.usage();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -301236984) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -301236984) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (225087483 ^ var47));

                              int var55 = 1238921506 ^ var47;
                              throw new IllegalAccessException("double");
                           }

                           int var54 = 1849954319 ^ var47;
                           return;
                        }
                        break label188;
                     }

                     var47 = 1918577773;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1831246997) {
                        label161:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                              case 227595336:
                                 var47 = 1705610739;
                                 break label161;
                              case 1364632905:
                              default:
                                 break label189;
                              case 1399395989:
                                 break label161;
                              case 2018448579:
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 83420847) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var49) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                              case -1504504823:
                                 var47 ^= 1691688892;
                                 break;
                              case 759984027:
                                 var47 = m2324(var47, 901181646);
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -2130974230) {
                           m2324(var47, 597295763);
                           return;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 73571563) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (128592549 ^ var47)) {
                  int var62 = 1579379007 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -2130974230 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1574539937 ^ var47)) {
                     var62 = 1502256799 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1289471264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1894566427 ^ var47)) {
                        var62 = 962426826 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 403971594 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1308540017 ^ var47)) {
                           var62 = 355945100 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 759984027 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2030139393 ^ var47)) {
                              var62 = 488521080 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1831246997 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (962210557 ^ var47)) {
                                 var62 = 1039557467 ^ var47;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -228596448) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (738905591 ^ var47)) {
               int var59 = 202588221 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1512836014 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (234686372 ^ var47)) {
                  var59 = 1688500611 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1504504823 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1508413136 ^ var47)) {
                     var59 = 1644940635 ^ var47;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -875008223) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (896556773 ^ var47)) {
            int var56 = 1418797899 ^ var47;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -261129174 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (801024196 ^ var47)) {
               var56 = 1760587053 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1674838669 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (278813078 ^ var47)) {
                  var56 = 1178921074 ^ var47;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   static {
      f2301[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2301[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2301[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2301[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2301[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2301[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2301[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2301[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2301[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2301[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2301[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2301[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2301[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2301[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2301[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2301[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2301[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2301[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2301[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(4144104433209528428L).nextInt();
      f2298 = 990314330 ^ var3;
   }

   public static String ibztufeyes(byte[] var0, int var1) {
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
         byte[] var27 = f2300;
         int var35 = f2300.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m2321() {
      return new byte[]{
         93,
         116,
         8,
         124,
         105,
         99,
         5,
         90,
         82,
         81,
         46,
         34,
         110,
         118,
         121,
         18,
         35,
         36,
         80,
         81,
         20,
         127,
         92,
         47,
         19,
         9,
         95,
         60,
         47,
         51,
         91,
         13,
         52,
         117,
         53,
         87,
         32,
         44,
         48,
         101,
         76,
         9,
         118,
         46,
         113,
         50,
         40,
         65,
         17,
         72,
         24,
         44,
         75,
         41,
         12,
         107,
         93,
         75,
         1,
         29,
         66,
         103,
         45,
         36,
         93,
         61,
         121,
         28,
         59,
         1,
         114,
         10,
         63,
         11,
         113,
         8,
         68,
         51,
         94,
         46,
         93,
         51,
         50,
         72,
         42
      };
   }

   private static byte[] m2322() {
      return new byte[]{-110, -65, 58, 14, 92, 63, 61, 1, 97, 21, 31, 102, 92, 34, 76, 70, 27, 54};
   }

   private static byte[] m2323() {
      return new byte[]{-110, -65, 58, 109, 92, 49, 61, 4, 97, 10, 31, 117, 92, 44, 76, 81, 27, 55};
   }

   private static int m2324(int var0, int var1) {
      return var0 ^ var1;
   }
}
