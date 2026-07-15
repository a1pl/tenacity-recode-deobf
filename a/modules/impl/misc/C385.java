package a.modules.impl.misc;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C385 extends C72 {
   private final C52 f2338;
   private static int f2339;
   private transient int f2340;
   private static String[] f2341 = new String[19];

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var36;
      label190: {
         label199: {
            var36 = 252079066;
            label174:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 2016632528) {
               var36 = 1667404781;
               if (var1.getPacket() instanceof S2DPacketOpenWindow) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 454336363) {
                     break label174;
                  }

                  var36 = 1544396319;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -529731334) {
                     break label174;
                  }

                  var36 = 799567417;
                  String var10 = ((S2DPacketOpenWindow)var1.getPacket()).getWindowTitle().getUnformattedText();
                  String var3 = wboqxzrndf(m2363(), m2361(), var36);
                  if (var10.contains(var3)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 2101572041) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 2101572041) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 996349346);

                        throw new IOException("double");
                     }

                     var36 = 404487575;
                     var1.cancel();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1059066696) {
                        break label174;
                     }

                     label180:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                           case 246817615:
                              var36 = 272040794;
                              break label180;
                           case 592353061:
                           default:
                              break label174;
                           case 1411782263:
                              break label180;
                           case 2002359904:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36) != 258639433) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var34) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var36)) {
                           case -2118640944:
                              var36 = 856376493 ^ var36;
                              break;
                           case 1984758473:
                              var36 = 234219438 ^ var36;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 434257849) {
                        break label190;
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                           case 71624786:
                              int var10000 = 636939301 ^ var36;
                              return;
                           case 197175414:
                           default:
                              break label199;
                           case 1772456952:
                              return;
                           case 1973818985:
                        }
                     }
                  }

                  var36 = m2365(var36, 1662560005);
               } else {
                  var36 = 1286654268;
               }

               if (var1.getPacket() instanceof S02PacketChat == (1286654268 ^ var36)) {
                  m2365(var36, 1249534702);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1703299554) {
                  var36 ^= 918152900;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -800489533) {
                     var36 = 639936178 ^ var36;
                     String var20 = ((S02PacketChat)var1.getPacket()).getChatComponent().getUnformattedText();
                     String var28 = wboqxzrndf(m2362(), m2361(), var36);
                     if (var20.contains(var28) == (1546488138 ^ var36)) {
                        int var54 = 1525097112 ^ var36;
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -512996782) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -512996782) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (1059631840 ^ var36));

                        int var53 = 2077972609 ^ var36;
                        throw new IllegalAccessException("double");
                     }

                     var36 = 399442932 ^ var36;
                     C52 var23 = this.f2338;
                     String var29 = wboqxzrndf(m2364(), m2361(), var36);
                     if (var23.is(var29) != (1273137854 ^ var36)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1595168242) {
                           break label190;
                        }

                        var36 = 1049579772 ^ var36;
                        EntityPlayerSP var26 = mc.thePlayer;
                        var26.posY = -999.0;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1418800621) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1984758473) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (471668148 ^ var36)) {
                                 int var46 = 715861340 ^ var36;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1418800621 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (792869166 ^ var36)
                                    )
                                  {
                                    var46 = 1715976716 ^ var36;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        var36 = 2120809069 ^ var36;
                     } else {
                        var36 = m2365(var36, 1088924305);
                     }

                     var1.cancel();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1479082360) {
                        int var52 = 231705597 ^ var36;
                        return;
                     }
                     break label199;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1703299554) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (172508825 ^ var36)) {
                  int var39 = 829988950 ^ var36;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -529731334 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1488140579 ^ var36)) {
                     var39 = 503343695 ^ var36;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1059066696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1841608615 ^ var36)) {
                        var39 = 704941999 ^ var36;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 2016632528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1034726489 ^ var36)) {
                           var39 = 518288665 ^ var36;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -2118640944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (635229763 ^ var36)) {
                              var39 = 428208845 ^ var36;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 454336363 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (513675539 ^ var36)) {
                                 var39 = 740018642 ^ var36;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -800489533 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1350628499 ^ var36)
                                    )
                                  {
                                    var39 = 899722541 ^ var36;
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

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 911564432) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1427619357 ^ var36)) {
               int var50 = 1026749368 ^ var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1479082360 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1757986036 ^ var36)) {
                  var50 = 454942127 ^ var36;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1595168242) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (2034331767 ^ var36)) {
            int var48 = 255374787 ^ var36;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 434257849 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (999354670 ^ var36)) {
               var48 = 1327843735 ^ var36;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public C385() {
      int var17 = 433840457;
      C16 var3 = C16.MISC;
      super("AntiFreeze", var3, "prevents server plugins from freezing you");
      m2365(var17, 173818294);
      var17 = 327655679;
      this.f2340 = 1047500281 ^ f2339;
      var17 = m2365(var17, 1184521686);
      var17 = 516870530 ^ var17;
      String[] var12 = new String[]{"Normal", "Teleport"};
      C52 var10 = new C52("Mode", "Normal", var12);
      this.f2338 = var10;
      int var10000 = 833984610 ^ var17;
   }

   static {
      f2341[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2341[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2341[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2341[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2341[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2341[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2341[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2341[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2341[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2341[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2341[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2341[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2341[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2341[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2341[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2341[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2341[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2341[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2341[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(3886000423678250831L).nextInt();
      f2339 = -1394381726 ^ var3;
   }

   public static String wboqxzrndf(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2361() {
      return new byte[]{
         107,
         111,
         88,
         125,
         35,
         126,
         91,
         64,
         86,
         2,
         127,
         59,
         62,
         99,
         27,
         74,
         100,
         31,
         61,
         43,
         22,
         7,
         97,
         116,
         33,
         52,
         29,
         10,
         12,
         88,
         31,
         81,
         5,
         61,
         103,
         61,
         16,
         18,
         27,
         76,
         12,
         41,
         112,
         44,
         102,
         91,
         55,
         29,
         77,
         78,
         95,
         118,
         76,
         63,
         117,
         112,
         74,
         119,
         9,
         36,
         62,
         48,
         81,
         125,
         17,
         93,
         5,
         73,
         119,
         114,
         93,
         46,
         8,
         43,
         14,
         26,
         7,
         118
      };
   }

   private static byte[] m2362() {
      return new byte[]{-92, -91, 108, 45, 23, 52, 99, 30, 101, 64, 78, 107, 10, 59};
   }

   private static byte[] m2363() {
      return new byte[]{-94, -87, 97, 46, 21, 59, 111, 30, 97, 79, 70, 103, 11, 59};
   }

   private static byte[] m2364() {
      return new byte[]{-92, -94, 111, 26, 18, 40, 108, 20, 99, 83, 78, 121, 9, 63, 42, 11, 83, 83};
   }

   private static int m2365(int var0, int var1) {
      return var1 ^ var0;
   }
}
