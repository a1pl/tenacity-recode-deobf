package a.core.command;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C71 extends C256 {
   private static int f362;
   private transient int f363;
   private static String[] f364 = new String[13];

   public C71() {
      String[] var6 = new String[0];
      super("help", "Displays information about the commands", ".help", var6);
      int var9 = 1804450885;
      this.f363 = 868473990 ^ f362;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
            case 6485832:
               var9 = 1162056599;
            case 2074084351:
               int var10000 = 791969433 ^ var9;
               return;
            case 39857977:
            default:
               throw new IllegalAccessException();
            case 233043933:
         }
      }
   }

   @Override
   public void execute(String[] var1) {
      int var98;
      label239: {
         label238: {
            label237: {
               label236: {
                  label235: {
                     label248: {
                        var98 = 1609749710;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -6904206) {
                           var98 = 114389273;
                           StringBuilder var3 = new StringBuilder();
                           String var64 = lusulnlzmr(m252(), m251(), var98);
                           StringBuilder var57 = var3.append(var64);
                           String var66 = C359.RELEASE.getName();
                           StringBuilder var58 = var57.append(var66);
                           String var67 = lusulnlzmr(m253(), m251(), var98);
                           String var60 = var58.append(var67).toString();
                           ChatComponentText var2 = new ChatComponentText(var60);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 915114184) {
                              break label248;
                           }

                           var98 = 817403822;
                           String var61 = lusulnlzmr(m255(), m251(), var98);
                           ChatComponentText var17 = new ChatComponentText(var61);
                           ChatComponentText var12 = var17;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -2050704015) {
                              break label235;
                           }

                           var98 = 681656172;
                           float var13 = 0.0F;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1158282081) {
                              break label236;
                           }

                           var98 = 165436891;
                           Iterator var14 = C359.INSTANCE.getCommandHandler().getCommands().iterator();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1323495128) {
                              break label248;
                           }

                           var98 = 964940879;

                           label232:
                           while (true) {
                              if (var14.hasNext() == (964940879 ^ var98)) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98)) {
                                       case 258953946:
                                          var98 ^= 229167076;
                                       case 240239154:
                                          String var72 = lusulnlzmr(m256(), m251(), var98);
                                          Object[] var79 = new Object[(byte)(875240362 ^ var98)];
                                          byte var80 = (byte)(875240363 ^ var98);
                                          String var81 = lusulnlzmr(m257(), m251(), var98);
                                          int var86 = (int)(var13 / 4.0F);
                                          String var82 = StringUtils.repeat(var81, var86);
                                          var79[var80] = var82;
                                          String var73 = String.format(var72, var79);
                                          ChatComponentText var54 = new ChatComponentText(var73);
                                          IChatComponent var42 = var2.appendSibling(var54);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -1588011687) {
                                             var98 ^= 210792112;
                                             var42.appendSibling(var12);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -975460135) {
                                                var98 = 271809529 ^ var98;
                                                EntityPlayerSP var46 = this.mc.thePlayer;
                                                var46.addChatMessage(var2);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1145075473) {
                                                   int var109 = 1517649496 ^ var98;
                                                   return;
                                                }
                                                break label232;
                                             }
                                          }
                                       case 562349021:
                                       default:
                                          break label237;
                                       case 673408296:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -870407559) {
                                 break label238;
                              }

                              var98 = 536337184 ^ var98;
                              C256 var15 = (C256)var14.next();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 866155385) {
                                 break label236;
                              }

                              var98 = 481199105 ^ var98;
                              String var28 = lusulnlzmr(m254(), m251(), var98);
                              Object[] var48 = new Object[(byte)(987401068 ^ var98)];
                              byte var68 = (byte)(987401070 ^ var98);
                              String var75 = var15.getName().toLowerCase();
                              var48[var68] = var75;
                              byte var69 = (byte)(987401071 ^ var98);
                              String var77 = var15.getDescription();
                              var48[var69] = var77;
                              String var16 = String.format(var28, var48);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -690726031) {
                                 break;
                              }

                              var98 = 1814633281 ^ var98;
                              ChatComponentText var49 = new ChatComponentText(var16);
                              ChatStyle var62 = new ChatStyle();
                              HoverEvent var71 = new HoverEvent;
                              HoverEvent.Action var5 = HoverEvent.Action.SHOW_TEXT;
                              ChatComponentText var6 = new ChatComponentText;
                              String var7 = lusulnlzmr(m258(), m251(), var98);
                              Object[] var87 = new Object[(byte)(1458802734 ^ var98)];
                              byte var9 = (byte)(1458802735 ^ var98);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -1214480006) {
                                 break label248;
                              }

                              var98 = 394010118 ^ var98;
                              String var89 = var15.getUsage();
                              var87[var9] = var89;
                              String var83 = String.format(var7, var87);
                              var6.<init>(var83);
                              var71.<init>(var5, var6);
                              ChatStyle var63 = var62.setChatHoverEvent(var71);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 209482058) {
                                 break label235;
                              }

                              var98 = 1726559134 ^ var98;
                              IChatComponent var50 = var49.setChatStyle(var63);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 993390009) {
                                 break label239;
                              }

                              var98 = 1325644018 ^ var98;
                              var12.appendSibling(var50);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1126705707) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1126705707) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != (1889152766 ^ var98));

                                 int var10000 = 974819671 ^ var98;
                                 throw new IllegalAccessException("double");
                              }

                              var98 = 1238140982 ^ var98;
                              IFontRenderer var34 = this.mc.fontRendererObj;
                              float var35 = var34.getStringWidth(var16);
                              float var120;
                              if (((var120 = var35 - var13) == 0.0F ? 0 : (var120 < 0.0F ? -1 : 1)) > (564759923 ^ var98)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 223112089) {
                                    break label236;
                                 }

                                 var98 = 1735184411 ^ var98;
                                 IFontRenderer var39 = this.mc.fontRendererObj;
                                 var13 = var39.getStringWidth(var16);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 908782402) {
                                    break label238;
                                 }

                                 var98 = 953963049 ^ var98;
                              } else {
                                 var98 = m259(var98, 1605403186);
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -255297013) {
                                 break label239;
                              }

                              var98 = m259(var98, 429184255);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98) != 144883277) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var93) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var98)) {
                                    case 94845266:
                                       var98 = 76810567 ^ var98;
                                       break;
                                    case 1013898739:
                                       var98 = 598554067 ^ var98;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 554136426) {
                                    break label238;
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98)) {
                                       case 67078611:
                                          var98 ^= 2107849250;
                                          continue label232;
                                       case 910222191:
                                          break;
                                       case 1293453772:
                                       default:
                                          break label238;
                                       case 1582973242:
                                          continue label232;
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1145075473) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1268817469 ^ var98)) {
                              int var106 = 697035951 ^ var98;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -690726031 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (293876848 ^ var98)) {
                                 var106 = 375566814 ^ var98;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -6904206 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (151548532 ^ var98)) {
                                    var106 = 404344080 ^ var98;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -1214480006) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (397708210 ^ var98)) {
                           int var117 = 1604302059 ^ var98;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1323495128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1631970290 ^ var98)) {
                              var117 = 1395681339 ^ var98;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 915114184 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (747293824 ^ var98)) {
                                 var117 = 36473904 ^ var98;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 209482058) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1759037352 ^ var98)) {
                        int var115 = 897017283 ^ var98;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -2050704015 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (142392213 ^ var98)) {
                           var115 = 1567366044 ^ var98;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 866155385) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1287538029 ^ var98)) {
                     int var112 = 890837783 ^ var98;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1158282081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (2077910752 ^ var98)) {
                        var112 = 71459825 ^ var98;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 223112089 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1371510590 ^ var98)) {
                           var112 = 629090720 ^ var98;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -1588011687) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1080289052 ^ var98)) {
                  int var110 = 1039200392 ^ var98;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -975460135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1086488801 ^ var98)) {
                     var110 = 543883521 ^ var98;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 554136426) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (2013632003 ^ var98)) {
               int var103 = 299937648 ^ var98;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -870407559 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (357739027 ^ var98)) {
                  var103 = 2053043620 ^ var98;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 908782402 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1042393837 ^ var98)) {
                     var103 = 1697826175 ^ var98;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -255297013) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (348840972 ^ var98)) {
            int var101 = 1398397113 ^ var98;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 993390009 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (738457629 ^ var98)) {
               var101 = 233491572 ^ var98;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   static {
      f364[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f364[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f364[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f364[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f364[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f364[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f364[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f364[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f364[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f364[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f364[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f364[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f364[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(5560587103979666593L).nextInt();
      f362 = 1948480236 ^ var3;
   }

   public static String lusulnlzmr(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m251() {
      return new byte[]{
         105,
         37,
         59,
         24,
         27,
         32,
         6,
         30,
         44,
         42,
         96,
         124,
         93,
         92,
         51,
         45,
         126,
         76,
         15,
         39,
         119,
         71,
         71,
         57,
         125,
         114,
         100,
         120,
         5,
         88,
         102,
         63,
         80,
         92,
         23,
         85,
         120,
         4,
         117,
         29,
         100,
         12,
         1,
         78,
         65,
         50,
         2,
         103,
         91,
         8,
         121,
         31,
         74,
         79,
         49,
         8,
         16,
         6,
         109,
         87,
         91,
         75,
         75
      };
   }

   private static byte[] m252() {
      return new byte[]{
         -90,
         -21,
         15,
         33,
         35,
         -66,
         52,
         69,
         31,
         -68,
         81,
         44,
         110,
         48,
         10,
         122,
         73,
         17,
         62,
         119,
         67,
         23,
         127,
         105,
         79,
         49,
         87,
         48,
         52,
         76,
         85,
         -96,
         105,
         28,
         32,
         -63,
         73,
         81,
         65,
         27,
         92,
         27,
         51,
         72,
         114,
         49,
         51,
         125,
         104,
         4,
         64,
         -118,
         125,
         16,
         0,
         25
      };
   }

   private static byte[] m253() {
      return new byte[]{
         -90,
         -21,
         15,
         11,
         35,
         -66,
         52,
         30,
         31,
         54,
         81,
         104,
         110,
         -61,
         10,
         109,
         73,
         -40,
         62,
         32,
         67,
         60,
         127,
         111,
         79,
         51,
         87,
         44,
         52,
         30,
         85,
         39,
         105,
         26,
         32,
         9,
         73,
         21,
         65,
         93,
         92,
         80,
         51,
         28,
         114,
         35,
         51,
         48,
         104,
         95,
         64,
         64,
         125,
         17,
         0,
         88,
         36,
         91,
         85,
         10,
         105,
         92,
         120,
         45,
         20,
         124,
         43,
         66,
         25,
         83,
         41,
         122,
         27,
         34,
         72,
         64
      };
   }

   private static byte[] m254() {
      return new byte[]{-82, -30, 12, 38, 43, -74, 54, 91, 28, -76, 88, 41, 105, 66, 2, 56, 73, 15, 54, 63, 96, 81, 119, 40, 77, -30, 84, 118, 61, 74, 82, 124};
   }

   private static byte[] m255() {
      return new byte[0];
   }

   private static byte[] m256() {
      return new byte[]{-81, -19, 14, 32, 47, -73, 53, 31, 31, -75, 87, 36, 111, 77, 3, 109, 72, -40, 55, 98};
   }

   private static byte[] m257() {
      return new byte[]{-81, -19, 14, 10};
   }

   private static byte[] m258() {
      return new byte[]{-90, -18, 14, -121, 35, 39, 52, 124, 31, 108, 81, 41, 104, 3, 11, 120, 76, 65, 60, 50, 70, -44, 114, 100, 69, 103, 86, 60};
   }

   private static int m259(int var0, int var1) {
      return var0 ^ var1;
   }
}
