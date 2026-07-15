package a.core.config;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.function.Supplier;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C221 extends C41 {
   private boolean f1264;
   private final Supplier<Boolean> f1265;
   private static int f1266;
   private transient int f1267;
   private static byte[] f1268 = m1064();
   private static String[] f1269 = new String[15];

   public C221(String var1, boolean var2) {
      int var12 = 815826127;
      super();
      m1065(var12, 336683486);
      var12 = 615638289;
      this.f1267 = 757129306 ^ f1266;
      var12 = m1065(var12, 73844820);
      var12 = 1713633494 ^ var12;
      this.name = var1;
      var12 = 1663310905 ^ var12;
      this.f1264 = var2;
      var12 = 425202036 ^ var12;
      this.f1265 = null;
      int var10000 = 128297839 ^ var12;
   }

   public C221(String var1, boolean var2, Supplier<Boolean> var3) {
      this.f1267 = 757129306 ^ f1266;
      this.name = var1;
      this.f1264 = var2;
      this.f1265 = var3;
   }

   public Boolean getValue() {
      int var6 = 131698799;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1053590392) {
         return this.f1264;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1053590392) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1651306432
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2025210808
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2059139809
         );

         throw new IOException();
      }
   }

   public void setValue(boolean var1) {
      int var6 = 597864062;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 487945201) {
         var6 = 723044952;
         this.f1264 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1489392321) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -95020760) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 73047706
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1489392321
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1390328892
            );

            throw new IllegalAccessException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 487945201) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1227000306);

         throw new IOException("double");
      }
   }

   public Boolean getConfigValue() {
      int var6 = 727813942;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1527544241) {
         return this.f1264;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1527544241) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1604263501
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 793093504
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 610638277
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f1269[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f1269[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f1269[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f1269[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f1269[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f1269[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f1269[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f1269[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f1269[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f1269[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f1269[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f1269[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f1269[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f1269[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f1269[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var3 = new Random(3656949962769123994L).nextInt();
      f1266 = 1881884564 ^ var3;
   }

   public static String mfdyrqxcvj(byte[] var0, int var1) {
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
         byte[] var28 = f1268;
         int var35 = f1268.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m1064() {
      return new byte[]{
         109,
         28,
         98,
         95,
         98,
         32,
         33,
         70,
         125,
         32,
         37,
         24,
         20,
         115,
         104,
         84,
         67,
         11,
         126,
         43,
         72,
         31,
         90,
         60,
         89,
         26,
         15,
         25,
         127,
         15,
         108,
         78,
         60,
         88,
         57,
         42,
         27,
         55,
         114,
         99,
         99,
         27,
         39,
         36,
         70,
         124,
         103,
         56,
         44,
         86,
         49,
         24,
         42,
         36,
         37,
         21,
         33,
         54,
         12,
         73,
         87,
         15,
         25,
         72,
         40,
         122,
         119,
         74,
         102,
         44,
         8,
         98,
         50
      };
   }

   private static int m1065(int var0, int var1) {
      return var0 ^ var1;
   }
}
