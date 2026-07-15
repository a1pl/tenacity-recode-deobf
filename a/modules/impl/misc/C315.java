package a.modules.impl.misc;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C315 extends C72 {
   private final C52 f1892;
   private final C295 f1893;
   private static int f1894;
   private transient int f1895;
   private static byte[] f1896 = m1853();
   private static String[] f1897 = new String[13];

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var62;
      label337: {
         label372: {
            label334: {
               label333: {
                  label332: {
                     label348: {
                        var62 = 1797626323;
                        label295:
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 1496108699) {
                           var62 = 791810607;
                           if (mc.thePlayer == null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 2039517561) {
                                 return;
                              }
                              break label334;
                           }

                           label328:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var62)) {
                                 case 191966217:
                                    var62 = 63004597;
                                    break label328;
                                 case 1255422231:
                                    break;
                                 case 1736271071:
                                 default:
                                    break label348;
                                 case 1749770907:
                                    break label328;
                              }
                           }

                           if (var1.getPacket() instanceof S08PacketPlayerPosLook == (63004597 ^ var62)) {
                              int var94 = 792505056 ^ var62;
                              return;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 504036776) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 504036776) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != (394190276 ^ var62));

                              int var93 = 1212587699 ^ var62;
                              throw new RuntimeException("double");
                           }

                           var62 = 1261984664 ^ var62;
                           S08PacketPlayerPosLook var10 = (S08PacketPlayerPosLook)var1.getPacket();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 1204298090) {
                              break label332;
                           }

                           byte var12;
                           var62 = 1752421648 ^ var62;
                           String var11 = this.f1892.getMode();
                           var12 = (byte)(-545968446 ^ var62);
                           int var25 = var11.hashCode();
                           label320:
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25 ^ var62)) {
                              case 154561990:
                                 var62 ^= 1287577644;
                                 String var46 = sqrnvjnymd(m1854(), var62);
                                 if (var11.equals(var46) != (1815359761 ^ var62)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 1637976203) {
                                       break label333;
                                    }

                                    var62 ^= 175145232;
                                    var12 = (byte)(1715777536 ^ var62);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 841318411) {
                                       break label333;
                                    }

                                    var62 ^= 232876434;
                                 } else {
                                    var62 ^= 127002754;
                                 }
                                 break;
                              case 218395409:
                                 label318:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var62)) {
                                       case 248770962:
                                       default:
                                          break label337;
                                       case 252499436:
                                          var62 ^= 1691805830;
                                          break label318;
                                       case 574754447:
                                          break;
                                       case 1595008004:
                                          break label318;
                                    }
                                 }

                                 String var3 = sqrnvjnymd(m1855(), var62);
                                 if (var11.equals(var3) != (1146894779 ^ var62)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 585223642) {
                                       break label295;
                                    }

                                    var62 = 1417196679 ^ var62;
                                    var12 = (byte)(270830908 ^ var62);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -2128320032) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -2128320032) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != (1341556140 ^ var62));

                                       int var10000 = 775095162 ^ var62;
                                       throw new RuntimeException("double");
                                    }

                                    var62 = m1856(var62, 439031863);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var62) != 58604234) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var64) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var62)) {
                                          case -1421583022:
                                             var62 = 2060939274 ^ var62;
                                             break;
                                          case 1350346840:
                                             var62 = 632319659 ^ var62;
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 2113920257) {
                                       break label337;
                                    }

                                    var62 ^= 1142563379;
                                    break;
                                 } else {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var62)) {
                                          case 74640262:
                                             var62 ^= 804905000;
                                          case 1457628331:
                                             break label320;
                                          case 1468966644:
                                          default:
                                             break label295;
                                          case 1872228074:
                                       }
                                    }
                                 }
                              default:
                                 var62 = m1856(var62, 1261373614);
                           }

                           label304:
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12 ^ var62)) {
                              case 9518633:
                                 var62 ^= 133432052;
                                 float var42 = mc.thePlayer.rotationYaw;
                                 var10.setYaw(var42);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 1653529403) {
                                    break label295;
                                 }

                                 var62 ^= 1602171201;
                                 float var45 = mc.thePlayer.rotationPitch;
                                 var10.setPitch(var45);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -1720233679) {
                                    break label372;
                                 }

                                 var62 ^= 1392130205;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 245798363) {
                                    break label348;
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var62)) {
                                       case 227293598:
                                          var62 ^= 65118969;
                                       case 1682271811:
                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var62) != 239594314) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var63) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var62)) {
                                                case 144572072:
                                                   var62 = m1856(var62, 236334596);
                                                   break;
                                                case 296452627:
                                                   var62 ^= 1831920019;
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 2016185992) {
                                             break label333;
                                          }

                                          var62 = m1856(var62, 1195484860);
                                          break label304;
                                       case 893071112:
                                       default:
                                          break label372;
                                       case 1892500901:
                                    }
                                 }
                              case 9518639:
                                 var62 = 329295333 ^ var62;
                                 var1.cancel();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -1070865485) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -1070865485) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != (217893702 ^ var62));

                                    int var71 = 2069832990 ^ var62;
                                    throw new IOException("double");
                                 }

                                 var62 = 809585435 ^ var62;
                                 break;
                              default:
                                 label303:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var62)) {
                                       case 9518633:
                                          var62 ^= 602009342;
                                       case 551337297:
                                          break label303;
                                       case 1583492384:
                                       default:
                                          break label333;
                                       case 1636835222:
                                    }
                                 }
                           }

                           if (this.f1893.isEnabled() == (1212430189 ^ var62)) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var62)) {
                                    case 74577068:
                                    default:
                                       break label334;
                                    case 201614119:
                                       int var74 = 1689895480 ^ var62;
                                       return;
                                    case 290521200:
                                       return;
                                    case 1542161160:
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 1109506922) {
                              var62 = 1357986816 ^ var62;
                              C03PacketPlayer.C06PacketPlayerPosLook var35 = new C03PacketPlayer.C06PacketPlayerPosLook;
                              double var48 = mc.thePlayer.posX;
                              double var51 = mc.thePlayer.posY;
                              double var54 = mc.thePlayer.posZ;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -978822296) {
                                 break label332;
                              }

                              var62 = 1632690029 ^ var62;
                              float var56 = var10.getYaw();
                              float var57 = var10.getPitch();
                              boolean var59 = mc.thePlayer.onGround;
                              var35.<init>(var48, var51, var54, var56, var57, var59);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -819027965) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -819027965) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != (567267736 ^ var62));

                                 int var73 = 1047402842 ^ var62;
                                 throw new IOException("double");
                              }

                              var62 = 2092290634 ^ var62;
                              C73.sendPacketNoEvent(var35);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 713044560) {
                                 int var72 = 699265823 ^ var62;
                                 return;
                              }
                           }
                           break label348;
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 585223642) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (679017332 ^ var62)) {
                              int var87 = 1397440122 ^ var62;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 1653529403 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (1379013772 ^ var62)) {
                                 var87 = 1905120531 ^ var62;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 1496108699 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (486563594 ^ var62)) {
                                    var87 = 695471757 ^ var62;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 713044560) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (1373401704 ^ var62)) {
                           int var80 = 2090578810 ^ var62;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 1109506922 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (1971734794 ^ var62)) {
                              var80 = 2080423519 ^ var62;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 144572072 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (687667714 ^ var62)) {
                                 var80 = 1279422622 ^ var62;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 245798363 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (292983978 ^ var62)) {
                                    var80 = 1588523760 ^ var62;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 296452627 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (7955656 ^ var62)) {
                                       var80 = 125854041 ^ var62;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -978822296) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (52147314 ^ var62)) {
                        int var90 = 1605195536 ^ var62;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 1204298090 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (168630253 ^ var62)) {
                           var90 = 1021364224 ^ var62;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 1563348123 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (1002043205 ^ var62)) {
                              var90 = 1562293732 ^ var62;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != -1421583022) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (1958729389 ^ var62)) {
                     int var75 = 51851943 ^ var62;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 2016185992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (122748206 ^ var62)) {
                        var75 = 108724655 ^ var62;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 1743760041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (892434326 ^ var62)) {
                           var75 = 1937366377 ^ var62;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 1637976203 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (1462055927 ^ var62)) {
                              var75 = 1583079608 ^ var62;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == 841318411 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (791835215 ^ var62)) {
                                 var75 = 1514931156 ^ var62;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 2039517561) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != (1957613062 ^ var62));

            int var95 = 1358893065 ^ var62;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 1350346840) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (194649113 ^ var62)) {
               int var85 = 1649944692 ^ var62;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == -1720233679 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) == (748869644 ^ var62)) {
                  var85 = 1373768232 ^ var62;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != 2113920257) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var62) != (1784345659 ^ var62));

      int var70 = 789178972 ^ var62;
      throw new RuntimeException("double");
   }

   public C315() {
      int var27 = 102100602;
      C16 var3 = C16.MISC;
      super("NoRotate", var3, "Prevents servers from rotating you");
      m1856(var27, 1126057936);
      this.f1895 = 2003513765 ^ f1894;
      String[] var22 = new String[]{"Normal", "Cancel"};
      C52 var12 = new C52("Mode", "Normal", var22);
      this.f1892 = var12;
      C295 var13 = new C295("Fake Update", false);
      this.f1893 = var13;
      C41[] var15 = new C41[1];
      C295 var21 = this.f1893;
      var15[0] = var21;
      this.addSettings(var15);
   }

   static {
      f1897[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1897[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f1897[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f1897[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f1897[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f1897[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f1897[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f1897[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f1897[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1897[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f1897[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f1897[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f1897[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(7995480963431522852L).nextInt();
      f1894 = -1334108211 ^ var3;
   }

   public static String sqrnvjnymd(byte[] var0, int var1) {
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
         byte[] var27 = f1896;
         int var35 = f1896.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m1853() {
      return new byte[]{
         22, 57, 93, 6, 121, 40, 59, 64, 104, 54, 70, 20, 95, 90, 32, 51, 122, 106, 23, 94, 86, 64, 96, 36, 51, 77, 76, 4, 84, 122, 46, 45, 106, 62, 48, 37
      };
   }

   private static byte[] m1854() {
      return new byte[]{-39, -2, 108, 112, 74, 124, 2, 25, 94, 100, 119, 73, 110, 3};
   }

   private static byte[] m1855() {
      return new byte[]{-39, -9, 105, 126, 65, 126, 15, 5, 95, 98, 119, 68, 107, 0};
   }

   private static int m1856(int var0, int var1) {
      return var0 ^ var1;
   }
}
