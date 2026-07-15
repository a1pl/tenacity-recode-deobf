package a.core.enum;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

final class C100 {
   private int f2446;
   private int f2447;
   private static int f2448;
   private transient int f2449;
   private static byte[] f2450 = m2439();
   private static String[] f2451 = new String[13];

   C100() {
      int var4 = 2031495403;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 177903185:
            case 1660364681:
               var4 = 1313225195;
               this.f2449 = 1653399522 ^ f2448;
               m2440(var4, 2129153710);
               return;
            case 511269381:
               break;
            case 2141164686:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   C100.Step next() {
      int var27;
      label96: {
         var27 = 185343041;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1482744328) {
            var27 = 930023532;
            int var3 = this.f2446;
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var3 ^ var27)) {
               case 191305532:
                  var27 = 1721172084;
                  int var8 = this.f2447;
                  byte var19 = 1;
                  if ((var8 & var19) == 0) {
                     var27 = 247090579;
                     byte var21 = 2;
                     this.f2446 = var21;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1976724632) {
                        return C100.Step.RESTORE_ONLY;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1976724632) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1338785046);

                     throw new RuntimeException("double");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 884474787) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 884474787) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1972817086);

                     throw new IllegalAccessException("double");
                  }

                  var27 = 1935848603;
                  byte var20 = 0;
                  this.f2446 = var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1693080357) {
                     return C100.Step.RESTORE_ATTACK;
                  }
                  break;
               case 191305534:
                  var27 = 1100791182;
                  int var16 = this.f2447;
                  byte var2 = 1;
                  int var17 = var16 + var2;
                  this.f2447 = var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 216394866) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 216394866) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1139412368);

                     throw new IOException("double");
                  }

                  var27 = 1763534138;
                  byte var18 = 1;
                  this.f2446 = var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1223371219) {
                     return C100.Step.SPOOF_UNBLOCK;
                  }
                  break label96;
               default:
                  var27 = m2440(var27, 685071905);
                  byte var22 = (byte)(532305485 ^ var27);
                  this.f2446 = var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -36523416) {
                     int var10000 = 820540305 ^ var27;
                     return C100.Step.ATTACK;
                  }
                  break label96;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1693080357) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1609141435 ^ var27)) {
               int var36 = 1366798076 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1482744328 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (203199658 ^ var27)) {
                  var36 = 725340130 ^ var27;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1223371219) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1913365230 ^ var27)) {
            int var31 = 1279596586 ^ var27;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -36523416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1617768412 ^ var27)) {
               var31 = 1370857187 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1149746335 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (930697323 ^ var27)) {
                  var31 = 2104023293 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1155564962 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1518365529 ^ var27)) {
                     var31 = 654298123 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1089160400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1702104471 ^ var27)) {
                        var31 = 1926752583 ^ var27;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   void reset() {
      int var7 = 2126634761;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -166791093) {
         var7 = 1647139140;
         byte var2 = 0;
         this.f2446 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 292211235) {
            var7 = 1221579503;
            byte var4 = 0;
            this.f2447 = var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1182701434) {
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1182701434) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1621277607);

            throw new RuntimeException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1252995968) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1110294313 ^ var7)) {
            int var10000 = 1630475468 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 292211235 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1782144055 ^ var7)) {
               var10000 = 1520662554 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -166791093 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1514778913 ^ var7)) {
                  var10000 = 1580073521 ^ var7;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   static {
      f2451[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2451[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f2451[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f2451[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f2451[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f2451[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f2451[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f2451[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f2451[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2451[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f2451[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f2451[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f2451[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(4389316153768952382L).nextInt();
      f2448 = -1928614341 ^ var3;
   }

   public static String havkpowfet(byte[] var0, int var1) {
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
         byte[] var28 = f2450;
         int var35 = f2450.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m2439() {
      return new byte[]{
         65,
         93,
         74,
         85,
         22,
         127,
         126,
         36,
         101,
         49,
         62,
         87,
         67,
         40,
         74,
         51,
         1,
         12,
         1,
         17,
         118,
         96,
         106,
         4,
         83,
         46,
         15,
         58,
         96,
         9,
         94,
         22,
         41,
         41,
         35,
         92,
         65,
         58,
         98,
         26,
         36,
         87,
         118,
         23,
         12,
         62,
         57,
         113,
         112,
         95,
         88,
         90,
         95,
         3,
         66,
         53,
         115,
         46,
         75,
         24,
         63,
         13,
         92,
         3,
         113,
         47,
         27,
         26,
         33,
         53,
         65,
         42,
         6,
         50,
         121,
         72,
         39,
         75,
         40,
         11,
         119,
         101,
         67
      };
   }

   private static int m2440(int var0, int var1) {
      return var0 ^ var1;
   }

   static enum Step {
      SPOOF_UNBLOCK,
      RESTORE_ATTACK,
      RESTORE_ONLY,
      ATTACK;

      private static String f586 = ByteBuffer.wrap(m425()).asCharBuffer().toString();

      private Step() {
         int var8 = 2103481694;
         super(var1, var2);

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
               case 48978950:
               case 926147145:
                  var8 = 952202086;

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
                        case 234288980:
                        case 958651643:
                           return;
                        case 366503260:
                        default:
                           throw new RuntimeException();
                        case 913913463:
                     }
                  }
               case 889861678:
               default:
                  throw new RuntimeException();
               case 1286371925:
            }
         }
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         int var24 = 1076294103;
         String var1 = eqoekilbkb(m422(), var24);
         byte var2 = 0;
         C100.Step var0 = new C100.Step();
         SPOOF_UNBLOCK = var0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 20418234) {
            var24 = 104724990;
            String var8 = eqoekilbkb(m423(), var24);
            byte var15 = 1;
            C100.Step var3 = new C100.Step();
            RESTORE_ATTACK = var3;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 837799920) {
               var24 = 1956032243;
               String var9 = eqoekilbkb(m424(), var24);
               byte var16 = 2;
               C100.Step var4 = new C100.Step();
               RESTORE_ONLY = var4;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1531611237) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1531611237) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1704328762);

                  throw new IOException("double");
               }

               var24 = 272377368;
               String var10 = eqoekilbkb(m421(), var24);
               byte var17 = 3;
               C100.Step var5 = new C100.Step();
               ATTACK = var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -2115948352) {
                  C100.Step[] var7 = new C100.Step[4];
                  byte var11 = 0;
                  C100.Step var18 = SPOOF_UNBLOCK;
                  var7[var11] = var18;
                  byte var12 = 1;
                  C100.Step var19 = RESTORE_ATTACK;
                  var7[var12] = var19;
                  byte var13 = 2;
                  C100.Step var20 = RESTORE_ONLY;
                  var7[var13] = var20;
                  byte var14 = 3;
                  C100.Step var21 = ATTACK;
                  var7[var14] = var21;
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 837799920) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1583584268 ^ var24)) {
                  int var10000 = 1676260350 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -2115948352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (792361758 ^ var24)) {
                     var10000 = 241919943 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1958245943 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1674245773 ^ var24)) {
                        var10000 = 1859725893 ^ var24;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 20418234) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1155598071);

            throw new RuntimeException("double");
         }
      }

      public static String eqoekilbkb(byte[] var0, int var1) {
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
         String var29 = f586;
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

      private static byte[] m421() {
         return new byte[]{0, 0, 0, 6, 0, 0, 0, 0};
      }

      private static byte[] m422() {
         return new byte[]{0, 0, 0, 13, 0, 0, 0, 6};
      }

      private static byte[] m423() {
         return new byte[]{0, 0, 0, 14, 0, 0, 0, 19};
      }

      private static byte[] m424() {
         return new byte[]{0, 0, 0, 12, 0, 0, 0, 33};
      }

      private static byte[] m425() {
         return new byte[]{
            50,
            118,
            50,
            103,
            55,
            99,
            51,
            119,
            56,
            113,
            55,
            121,
            49,
            99,
            55,
            102,
            50,
            118,
            52,
            126,
            48,
            117,
            49,
            111,
            55,
            99,
            50,
            119,
            52,
            115,
            48,
            127,
            49,
            127,
            55,
            117,
            50,
            114,
            49,
            98,
            52,
            114,
            50,
            103,
            57,
            109,
            48,
            126,
            48,
            102,
            55,
            119,
            52,
            102,
            57,
            113,
            49,
            100,
            52,
            99,
            50,
            117,
            57,
            122,
            48,
            122,
            49,
            107,
            53,
            115,
            48,
            96,
            50,
            102,
            52,
            124,
            49,
            107,
            53,
            115,
            48,
            108,
            50,
            125,
            52,
            125,
            49,
            117,
            53,
            111
         };
      }
   }
}
