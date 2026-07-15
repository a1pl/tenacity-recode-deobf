package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C157 {
   private static final Minecraft f886;
   private static final int f887 = 47;
   private static int f888;
   private transient int f889;
   private static byte[] f890 = m743();
   private static String[] f891 = new String[15];

   public C157() {
      int var4 = 155243134;
      super();
      m744(var4, 857603970);
      var4 = 979185148;
      this.f889 = 1359198372 ^ f888;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 18133829:
            case 1596383422:
               return;
            case 821909744:
            default:
               throw new IOException();
            case 1437613162:
         }
      }
   }

   public static void sendConditionalSwing(MovingObjectPosition var0) {
      int var9 = 837692100;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1888397791) {
         var9 = 1076022237;
         if (var0 == null) {
            m744(var9, 80597604);
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 18243306) {
            var9 = 94633544;
            MovingObjectPosition.MovingObjectType var4 = var0.typeOfHit;
            MovingObjectPosition.MovingObjectType var2 = MovingObjectPosition.MovingObjectType.ENTITY;
            if (var4 == var2) {
               m744(var9, 1095559153);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 757068352) {
               var9 = 1555452145;
               f886.thePlayer.swingItem();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -441284726) {
                  return;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -441284726) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1782467317 ^ var9)) {
            int var10000 = 399120996 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1888397791 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (51030508 ^ var9)) {
               var10000 = 1403335991 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 662228426 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (424282567 ^ var9)) {
                  var10000 = 13324306 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 18243306 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1036608494 ^ var9)) {
                     var10000 = 1399831937 ^ var9;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 757068352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1867135973 ^ var9)) {
                        var10000 = 1693265768 ^ var9;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   public static void sendFixedAttack(EntityPlayer var0, Entity var1) {
      int var13 = 1647461442;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 294789651) {
         var13 = 1200523202;
         int var4 = C28.getInstance().getVersion();
         int var8 = C313.getProtocolById(47).getVersion();
         if (var4 <= var8) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1014251026) {
               var13 = 444522050;
               m741(var0, var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -738790896) {
                  var13 = 1862881833;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 119693350) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var14) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                        case -1730025271:
                           var13 = m744(var13, 507732134);
                           break;
                        case 2018152779:
                           var13 = m744(var13, 1112936342);
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1794829817) {
                     int var23 = 773528543 ^ var13;
                     return;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1794829817) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (915626635 ^ var13)) {
                  int var19 = 1721967039 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1014251026 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (663768001 ^ var13)) {
                     var19 = 650650832 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -738790896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (959254372 ^ var13)) {
                        var19 = 1315264834 ^ var13;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 2018152779 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (357308287 ^ var13)) {
                           var19 = 364888721 ^ var13;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         } else {
            label88:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                  case 178544777:
                     var13 = 1077553596;
                  case 1840975582:
                     m742(var0, var1);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 30494178) {
                        int var18 = 1132359644 ^ var13;
                        return;
                     }
                     break label88;
                  case 998935172:
                     break;
                  case 1676770448:
                  default:
                     break label88;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1730025271) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (713683488 ^ var13)) {
                  int var10000 = 551885224 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 30494178 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (328857280 ^ var13)) {
                     var10000 = 2146241198 ^ var13;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 294789651) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1248775238
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 438448896
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 124082281
         );

         throw new RuntimeException("double");
      }
   }

   private static void m741(EntityPlayer var0, Entity var1) {
      int var10 = 1163041203;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 714395034) {
         var10 = 565699439;
         f886.thePlayer.swingItem();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 230628217) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 230628217) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1870388984);

            throw new IOException("double");
         }

         var10 = 1127071483;
         PlayerControllerMP var7 = f886.playerController;
         var7.attackEntity(var0, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 426637274) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 714395034) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1669686227 ^ var10)) {
            int var10000 = 545996459 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -717134269 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (423256203 ^ var10)) {
               var10000 = 1189625852 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 426637274 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1483605304 ^ var10)) {
                  var10000 = 1427312739 ^ var10;
                  throw new IOException();
               }
            }
         }
      }
   }

   private static void m742(EntityPlayer var0, Entity var1) {
      int var10 = 1908424320;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1912474621) {
         var10 = 1865005905;
         PlayerControllerMP var5 = f886.playerController;
         var5.attackEntity(var0, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 2035145355) {
            var10 = 1444229452;
            f886.thePlayer.swingItem();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1331066270) {
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1331066270) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1599690822);

            throw new IllegalAccessException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1772678838) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (428443441 ^ var10)) {
            int var10000 = 276488007 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 2035145355 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (2083021281 ^ var10)) {
               var10000 = 1422774618 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1912474621 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1125922723 ^ var10)) {
                  var10000 = 1651144957 ^ var10;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   static {
      f891[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f891[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f891[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f891[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f891[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f891[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f891[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f891[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f891[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f891[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f891[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f891[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f891[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f891[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f891[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var6 = 1514255686;
      int var3 = new Random(-3208592669026388387L).nextInt();
      f888 = -39284105 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -770856398) {
         f886 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -606064792) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 603992872
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -770856398
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1155241888
         );

         throw new IOException();
      }
   }

   public static String ekpuixcybl(byte[] var0, int var1) {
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
         byte[] var27 = f890;
         int var35 = f890.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m743() {
      return new byte[]{71, 102, 16, 10, 96, 1, 100, 43, 26, 106, 72};
   }

   private static int m744(int var0, int var1) {
      return var1 ^ var0;
   }
}
