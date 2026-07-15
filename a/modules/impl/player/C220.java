package a.modules.impl.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C220 extends C72 {
   private final C52 f1258;
   private boolean f1259;
   public int tick;
   public boolean block;
   private static int f1260;
   private transient int f1261;
   private static byte[] f1262 = m1062();
   private static String[] f1263 = new String[13];

   public C220() {
      int var21 = 232996836;
      C16 var3 = C16.PLAYER;
      super("NoWeb", var3, "Anti Cobwebs");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
            case 182994474:
            case 1327754793:
               this.f1261 = 1111055843 ^ f1260;
               String[] var18 = new String[]{"Intave"};
               C52 var11 = new C52("Mode", "Intave", var18);
               this.f1258 = var11;
               C41[] var13 = new C41[1];
               C52 var17 = this.f1258;
               var13[0] = var17;
               this.addSettings(var13);
               return;
            case 505621899:
            default:
               throw new IOException();
            case 1831860243:
         }
      }
   }

   @Override
   public void onUpdateEvent(C403 var1) {
      int var28;
      label206: {
         label194: {
            label176: {
               label175: {
                  var28 = 669983484;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1064900577) {
                     var28 = 254081275;
                     if (!mc.thePlayer.isInWeb) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                              case 223849794:
                              case 553727982:
                                 return;
                              case 1622195498:
                              default:
                                 break label175;
                              case 1872229204:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 2032650200) {
                        break label176;
                     }

                     var28 = 1028391700;
                     EntityPlayerSP var7 = mc.thePlayer;
                     boolean var3 = false;
                     var7.isInWeb = var3;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -362800991) {
                        break label175;
                     }

                     var28 = 970914116;
                     if (!C287.isMoving()) {
                        m1063(var28, 485102788);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -822621663) {
                        break label175;
                     }

                     var28 = 1546374021;
                     if (!mc.thePlayer.onGround) {
                        m1063(var28, 2032084485);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -513909718) {
                        break label175;
                     }

                     var28 = 1251066950;
                     int var14 = mc.thePlayer.ticksExisted;
                     byte var22 = 3;
                     if (var14 % var22 != 0) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                              case 8005334:
                                 var28 = 1912752967;
                              case 298789411:
                                 break label194;
                              case 488674890:
                              default:
                                 break label176;
                              case 1159496597:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1418601010) {
                        break label175;
                     }

                     var28 = 32420251;
                     C287.strafe(0.734F);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 259362008) {
                        break label206;
                     }

                     label140:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                           case 30394223:
                              var28 = 502319743;
                              break label140;
                           case 36854909:
                           default:
                              break label206;
                           case 141281164:
                              break;
                           case 2044656304:
                              break label140;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 167941542) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var26) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                           case -276409352:
                              var28 = m1063(var28, 1578066137);
                              break;
                           case 886760456:
                              var28 = m1063(var28, 1164244519);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 536696114) {
                        int var32 = 1724598054 ^ var28;
                        return;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -276409352) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1983436034 ^ var28)) {
                        int var10000 = 1742976415 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1064900577 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (135349825 ^ var28)) {
                           var10000 = 669607646 ^ var28;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 536696114 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (273916275 ^ var28)) {
                              var10000 = 1755052117 ^ var28;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -513909718) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (401024673 ^ var28)) {
                     int var37 = 538178678 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -362800991 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (151745111 ^ var28)) {
                        var37 = 1367978095 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1418601010 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1597518963 ^ var28)) {
                           var37 = 467026201 ^ var28;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 698838017 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (797909329 ^ var28)) {
                              var37 = 1511054558 ^ var28;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -822621663 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1954383538 ^ var28)) {
                                 var37 = 1074286239 ^ var28;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 2032650200) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != (1491354102 ^ var28));

            int var36 = 1713922766 ^ var28;
            throw new IOException("double");
         }

         mc.thePlayer.jump();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1877845445) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1877845445) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != (1155847174 ^ var28));

            int var35 = 1162704767 ^ var28;
            throw new RuntimeException("double");
         }

         var28 = 1112248257 ^ var28;
         C287.strafe(0.346F);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -2108808143) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -2108808143) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != (1580881202 ^ var28));

            int var34 = 1750009983 ^ var28;
            throw new RuntimeException("double");
         }

         int var33 = 360524038 ^ var28;
         return;
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 259362008) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1647232117);

      throw new RuntimeException("double");
   }

   static {
      f1263[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1263[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f1263[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f1263[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f1263[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f1263[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f1263[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f1263[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f1263[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1263[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f1263[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f1263[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f1263[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(4998399634427684521L).nextInt();
      f1260 = -799869312 ^ var3;
   }

   public static String cydqgdtdci(byte[] var0, int var1) {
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
         byte[] var27 = f1262;
         int var35 = f1262.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m1062() {
      return new byte[]{
         89,
         50,
         68,
         45,
         127,
         111,
         49,
         45,
         99,
         57,
         55,
         102,
         85,
         104,
         95,
         56,
         54,
         61,
         40,
         10,
         39,
         101,
         46,
         89,
         95,
         123,
         71,
         102,
         23,
         115,
         72,
         8,
         56,
         70,
         23,
         104,
         30,
         33,
         82,
         51,
         62,
         56,
         68,
         47,
         56,
         31,
         12,
         2,
         59,
         121,
         108
      };
   }

   private static int m1063(int var0, int var1) {
      return var1 ^ var0;
   }
}
