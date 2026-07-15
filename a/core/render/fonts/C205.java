package a.core.render.fonts;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Stream;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C205 implements C387 {
   private static int f1196;
   private transient int f1197;
   private static String f1198 = ByteBuffer.wrap(m1031()).asCharBuffer().toString();
   private static String[] f1199 = new String[15];

   public C205() {
      int var4 = 231617926;
      super();
      m1032(var4, 1363971926);
      this.f1197 = 489622267 ^ f1196;
   }

   public C407 getCustomFont(String var1, int var2) {
      int var18 = 824749818;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1991936047) {
         var18 = 1049643135;
         Stream var6 = Arrays.stream(C150.FontType.values());
         Predicate var13 = var1x -> {
            int var8x = 1401320981;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) == -1674334038) {
               String var4 = var1x.name();
               return var4.equals(var1);
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1257016411) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 1196746109
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != -1674334038
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8x) != 958126401
               );

               throw new RuntimeException();
            }
         };
         Optional var8 = var6.filter(var13).findFirst();
         C150.FontType var14 = C150.FontType.TENACITY;
         C150.FontType var5 = var8.orElse(var14);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -192789511) {
            return var5.size(var2);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -192789511) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1010300531);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1161965768) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1684062987
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1991936047
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 799794645
         );

         throw new RuntimeException();
      }
   }

   public C407 getMinecraftFontRenderer() {
      int var5 = 2005735730;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1133983341) {
         return mc.fontRendererObj;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1133983341) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1381664239
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1448864851
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1940727510
         );

         throw new IOException();
      }
   }

   public C407 getTenacityFont14() {
      int var4 = 196565858;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1572526864) {
         return tenacityFont14;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1572526864) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1860369704
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 813429560
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1259948819
         );

         throw new IOException();
      }
   }

   public C407 getTenacityFont16() {
      int var4 = 855164975;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1748614791) {
         return tenacityFont16;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1221574839) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 406907382
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1748614791
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1841694367
         );

         throw new RuntimeException();
      }
   }

   public C407 getTenacityFont18() {
      int var4 = 1813069804;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1619656547) {
         return tenacityFont18;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 194908706) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 88985034
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1619656547
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 778681806
         );

         throw new RuntimeException();
      }
   }

   public C407 getTenacityFont20() {
      int var4 = 35682859;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 285462872) {
         return tenacityFont20;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1580380832) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1054327103
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 285462872
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 66717873
         );

         throw new RuntimeException();
      }
   }

   public C407 getTenacityFont22() {
      int var4 = 290950666;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1967361968) {
         return tenacityFont22;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1967361968) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 586847344
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1852595520
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 593590350
         );

         throw new IOException();
      }
   }

   public C407 getTenacityFont24() {
      int var4 = 346987718;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1519065552) {
         return tenacityFont24;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1519065552) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 56589504
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 2064100601
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1434033108
         );

         throw new RuntimeException();
      }
   }

   public C407 getTenacityFont26() {
      int var4 = 1903754969;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1949829429) {
         return tenacityFont26;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1241102992) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 8871019
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1949829429
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 15049740
         );

         throw new RuntimeException();
      }
   }

   public C407 getTenacityFont28() {
      int var4 = 1376391147;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1873772710) {
         return tenacityFont28;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1873772710) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1768371361
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -488453192
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1784654922
         );

         throw new IOException();
      }
   }

   public C407 getTenacityFont32() {
      int var4 = 77055654;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 616445232) {
         return tenacityFont32;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 616445232) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1066164640
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 6415210
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 657982776
         );

         throw new RuntimeException();
      }
   }

   public C407 getTenacityFont40() {
      int var4 = 1851925391;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1930501243) {
         return tenacityFont40;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -14032544) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 222834394
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1930501243
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1787767650
         );

         throw new IOException();
      }
   }

   public C407 getTenacityFont80() {
      int var4 = 1128958570;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 441733970) {
         return tenacityFont80;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 441733970) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1382330298
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1704753557
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1088555205
         );

         throw new RuntimeException();
      }
   }

   static {
      f1199[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1199[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1199[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1199[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1199[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1199[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1199[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1199[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1199[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1199[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1199[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1199[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1199[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1199[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1199[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(8106558492752053557L).nextInt();
      f1196 = -2052985982 ^ var3;
   }

   public static String uqzxulizzs(byte[] var0, int var1) {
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
      String var29 = f1198;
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

   private static byte[] m1031() {
      return new byte[0];
   }

   private static int m1032(int var0, int var1) {
      return var0 ^ var1;
   }
}
