package a.core.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C352 {
   public C134 success;
   public C134 disable;
   public C134 info;
   public C134 warning;
   private static int f2160;
   private transient int f2161;
   private static byte[] f2162 = m2192();
   private static String[] f2163 = new String[15];

   public C352() {
      int var12 = 1272497144;
      super();
      m2193(var12, 810605039);
      this.f2161 = 1860362539 ^ f2160;
      C134 var2 = C134.SUCCESS;
      this.success = var2;
      C134 var7 = C134.DISABLE;
      this.disable = var7;
      C134 var8 = C134.INFO;
      this.info = var8;
      C134 var9 = C134.WARNING;
      this.warning = var9;
   }

   public void post(C134 var1, String var2, String var3) {
      int var9 = 1774686963;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1312593819) {
         var9 = 633495754;
         C432.post(var1, var2, var3);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 772998737) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 772998737) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1193692427);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1352488205) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 297375311
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1312593819
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1248753995
         );

         throw new RuntimeException();
      }
   }

   public void post(C134 var1, String var2, String var3, long var4) {
      int var14 = 791238492;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2034940641) {
         var14 = 1162472206;
         float var11 = (float)var4;
         C432.post(var1, var2, var3, var11);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 709843058) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1499209205) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (281715967 ^ var14)) {
            int var10000 = 1347361032 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2034940641 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1895999651 ^ var14)) {
               var10000 = 95415481 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 709843058 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1590425075 ^ var14)) {
                  var10000 = 837165811 ^ var14;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   static {
      f2163[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2163[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2163[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f2163[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f2163[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f2163[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f2163[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f2163[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2163[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2163[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2163[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f2163[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f2163[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f2163[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2163[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(-9026140242374655667L).nextInt();
      f2160 = 470680210 ^ var3;
   }

   public static String fatccqtfpo(byte[] var0, int var1) {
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
         byte[] var27 = f2162;
         int var35 = f2162.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m2192() {
      return new byte[]{
         67,
         3,
         83,
         53,
         122,
         1,
         65,
         107,
         115,
         50,
         99,
         43,
         69,
         72,
         77,
         81,
         45,
         94,
         63,
         9,
         102,
         25,
         80,
         121,
         43,
         43,
         47,
         87,
         96,
         72,
         57,
         33,
         48,
         10,
         84,
         58,
         63,
         103,
         55,
         108,
         6,
         15,
         4,
         35,
         26,
         115,
         118,
         127,
         61,
         47,
         98,
         99,
         27,
         75,
         96,
         9,
         23,
         74,
         110,
         70,
         26,
         8,
         42,
         76,
         22,
         117,
         82,
         117,
         4,
         37,
         41,
         84,
         36,
         104,
         52,
         50,
         119,
         85,
         14,
         89,
         76,
         29,
         13,
         78,
         6,
         33,
         22,
         69,
         126,
         72,
         90,
         93,
         11,
         124,
         94,
         29,
         14,
         125,
         49,
         22,
         52,
         118,
         78,
         26
      };
   }

   private static int m2193(int var0, int var1) {
      return var1 ^ var0;
   }
}
