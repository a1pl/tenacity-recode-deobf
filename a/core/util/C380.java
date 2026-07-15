package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C380 {
   private static int f2317;
   private transient int f2318;
   private static String f2319 = ByteBuffer.wrap(m2354()).asCharBuffer().toString();
   private static String[] f2320 = new String[15];

   public C380() {
      int var4 = 887864554;
      super();
      m2355(var4, 345400698);
      var4 = 545118608;
      this.f2318 = 2129882022 ^ f2317;
      m2355(var4, 1925678844);
   }

   public int getKills() {
      int var4 = 1372334962;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1906222190) {
         return C370.killCount;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1906222190) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 2056821130
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 352202353
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1938650390
         );

         throw new IOException();
      }
   }

   public int getDeaths() {
      int var4 = 1545791467;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -518570150) {
         return C370.deathCount;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -518570150) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 335719760
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1478505640
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 827980257
         );

         throw new IllegalAccessException();
      }
   }

   public double getKD() {
      int var24;
      label99: {
         var24 = 1747650318;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1096300659) {
            var24 = 1557046837;
            if (this.getDeaths() != 0) {
               var24 = m2355(var24, 1652853167);
               double var8 = this.getKills();
               double var15 = this.getDeaths();
               double var10 = var8 / var15;
               byte var17 = (byte)(1045049240 ^ var24);
               double var32 = C42.round(var10, (int)var17);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -229540655) {
                  int var31 = 938106625 ^ var24;
                  return var32;
               }
               break label99;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -428527190) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -428527190) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1891528794);

               throw new IOException("double");
            }

            var24 = 707031297;
            double var12 = this.getKills();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1361283081) {
               var24 = m2355(var24, 1211254305);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24) != 235628760) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var21) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var24)) {
                     case -1482092829:
                        var24 = m2355(var24, 2060304730);
                        break;
                     case 280082691:
                        var24 = 1815009190 ^ var24;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1908868144) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1908868144) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (724775386 ^ var24));

                     int var29 = 1855448150 ^ var24;
                     throw new IllegalAccessException("double");
                  }
               }

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                     case 193871163:
                        int var28 = 127438877 ^ var24;
                        return var12;
                     case 941603554:
                        return var12;
                     case 977900876:
                        break;
                     case 1325599379:
                     default:
                        break label99;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 280082691) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1264404363 ^ var24)) {
               int var10000 = 1209032383 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1292076248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (896314150 ^ var24)) {
                  var10000 = 1808954003 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1361283081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1316105992 ^ var24)) {
                     var10000 = 2073443325 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1096300659 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (284673145 ^ var24)) {
                        var10000 = 276693934 ^ var24;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -229540655) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (688366581 ^ var24));

      int var30 = 1595494537 ^ var24;
      throw new IllegalAccessException("double");
   }

   public int getGamesPlayed() {
      int var4 = 1033268056;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -323790143) {
         return C370.gamesPlayed;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1919601327) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 397222809
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -323790143
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 2028625267
         );

         throw new IllegalAccessException();
      }
   }

   public int[] getPlayTime() {
      int var4 = 944288962;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1035622895) {
         return C370.getPlayTime();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1035622895) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1296725566
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1007200747
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1234276189
         );

         throw new IOException();
      }
   }

   static {
      f2320[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2320[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2320[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f2320[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f2320[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f2320[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f2320[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f2320[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2320[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2320[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2320[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f2320[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f2320[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f2320[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2320[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(-7019646529414048592L).nextInt();
      f2317 = -107526271 ^ var3;
   }

   public static String kmgsisbvqm(byte[] var0, int var1) {
      byte[] var8 = Integer.toString(var1).getBytes();
      byte var16 = var0[0];
      int var17 = var16 & 255;
      int var18 = var17 << 24;
      byte var39 = var0[1];
      int var40 = var39 & 255;
      int var41 = var40 << 16;
      int var19 = var18 | var41;
      byte var43 = var0[2];
      int var44 = var43 & 255;
      int var45 = var44 << 8;
      int var20 = var19 | var45;
      byte var47 = var0[3];
      int var48 = var47 & 255;
      int var9 = var20 | var48;
      byte var23 = var0[4];
      int var24 = var23 & 255;
      int var25 = var24 << 24;
      byte var53 = var0[5];
      int var54 = var53 & 255;
      int var55 = var54 << 16;
      int var26 = var25 | var55;
      byte var57 = var0[6];
      int var58 = var57 & 255;
      int var59 = var58 << 8;
      int var27 = var26 | var59;
      byte var61 = var0[7];
      int var62 = var61 & 255;
      int var10 = var27 | var62;
      String var29 = f2319;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var89 = StandardCharsets.UTF_16BE;
            return new String(var11, var89);
         }

         byte var86 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var91 = var8[var92];
         byte var88 = (byte)(var86 ^ var91);
         var11[var12] = var88;
         var12++;
      }
   }

   private static byte[] m2354() {
      return new byte[0];
   }

   private static int m2355(int var0, int var1) {
      return var1 ^ var0;
   }
}
