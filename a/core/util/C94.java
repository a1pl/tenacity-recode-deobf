package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.entity.player.PlayerCapabilities;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C94 {
   public boolean disableDamage;
   public boolean isFlying;
   public boolean allowFlying;
   public boolean isCreativeMode;
   public boolean allowEdit;
   private float f516;
   private float f517;
   private static int f518;
   private transient int f519;
   private static String[] f520 = new String[13];

   public C94() {
      int var10 = 1519309760;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
            case 259317962:
            case 2041601631:
               var10 = 895308679;
               this.f519 = 1689583061 ^ f518;
               var10 = m367(var10, 166967410);
               var10 = 647063484 ^ var10;
               this.allowEdit = true;
               var10 = 1692828419 ^ var10;
               this.f516 = 0.05F;
               int var10000 = 1925537764 ^ var10;
               this.f517 = 0.1F;
               return;
            case 470868978:
            default:
               throw new RuntimeException();
            case 1776570966:
         }
      }
   }

   public PlayerCapabilities getActualAbilites() {
      int var27 = 1842376868;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1854113059) {
         var27 = 1073469569;
         PlayerCapabilities var1 = new PlayerCapabilities();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -2178039) {
            var27 = 199810796;
            float var12 = this.f516;
            var1.setFlySpeed(var12);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1598486368) {
               label79: {
                  var27 = 54952948;
                  float var14 = this.f517;
                  var1.setPlayerWalkSpeed(var14);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 439623584) {
                     var27 = 185939750;
                     boolean var16 = this.allowEdit;
                     var1.allowEdit = var16;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1487518000) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1487518000) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1514967269);

                        throw new IOException("double");
                     }

                     var27 = 164567760;
                     boolean var18 = this.disableDamage;
                     var1.disableDamage = var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1316542080) {
                        var27 = 1387371045;
                        boolean var20 = this.isFlying;
                        var1.isFlying = var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1785933526) {
                           break label79;
                        }

                        var27 = 1172049508;
                        boolean var22 = this.allowFlying;
                        var1.allowFlying = var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 786461474) {
                           var27 = 1828759082;
                           boolean var24 = this.isCreativeMode;
                           var1.isCreativeMode = var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1745170771) {
                              return var1;
                           }
                           break label79;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 439623584) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (2135357647 ^ var27)) {
                        int var10000 = 1321279044 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 786461474 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (139846354 ^ var27)) {
                           var10000 = 1419726217 ^ var27;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1316542080 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1926909111 ^ var27)) {
                              var10000 = 1407043217 ^ var27;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1785933526) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1128849483 ^ var27)) {
                     int var35 = 1387007835 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1745170771 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1138705583 ^ var27)) {
                        var35 = 1606228104 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 723983410 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (884942878 ^ var27)) {
                           var35 = 273610583 ^ var27;
                           throw new IOException();
                        }
                     }
                  }
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1598486368) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 789222683);

               throw new IOException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -2178039) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 2103524934);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1854113059) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 588240752);

         throw new IOException("double");
      }
   }

   public float getFlySpeed() {
      int var5 = 49573849;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 396590792) {
         return this.f516;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 396590792) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 377208636
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2096103670
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 728334732
         );

         throw new IllegalAccessException();
      }
   }

   public void setFlySpeed(float var1) {
      int var6 = 1882043883;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -2123518117) {
         var6 = 1739683773;
         this.f516 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1032568299) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2132166342) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 802438826
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1032568299
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1482851613
            );

            throw new RuntimeException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2123518117) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 520372070);

         throw new RuntimeException("double");
      }
   }

   public float getWalkSpeed() {
      int var5 = 2134732063;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -102012677) {
         return this.f517;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -102012677) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1692328198
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -761620240
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 804967659
         );

         throw new RuntimeException();
      }
   }

   public void setPlayerWalkSpeed(float var1) {
      int var6 = 1149735913;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 607952714) {
         var6 = 2145871095;
         this.f517 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -12900421) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -12900421) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 741687360);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1879397897) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1011752292
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 607952714
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 356775112
         );

         throw new RuntimeException();
      }
   }

   static {
      f520[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f520[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f520[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f520[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f520[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f520[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f520[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f520[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f520[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f520[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f520[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f520[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f520[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(5799707331622204131L).nextInt();
      f518 = -239065927 ^ var3;
   }

   public static String chyprwrsgc(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m366() {
      return new byte[]{
         26,
         59,
         95,
         3,
         96,
         2,
         62,
         112,
         126,
         105,
         1,
         69,
         13,
         16,
         67,
         58,
         23,
         43,
         100,
         48,
         42,
         30,
         105,
         118,
         42,
         43,
         89,
         79,
         82,
         30,
         36,
         94,
         33,
         59,
         17,
         94,
         64,
         43,
         122,
         19,
         77,
         78,
         122,
         36,
         39,
         117,
         46,
         105,
         72,
         14,
         8,
         47,
         60,
         127,
         16,
         17,
         119,
         97,
         71,
         104,
         115,
         77,
         66,
         82,
         9,
         59,
         30
      };
   }

   private static int m367(int var0, int var1) {
      return var0 ^ var1;
   }
}
