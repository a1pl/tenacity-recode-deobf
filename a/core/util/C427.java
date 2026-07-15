package a.core.util;

import com.viaversion.viabackwards.api.ViaBackwardsPlatform;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.logging.Logger;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C427 implements ViaBackwardsPlatform {
   private final File f2616;
   private static int f2617;
   private transient int f2618;
   private static byte[] f2619 = m2680();
   private static String[] f2620 = new String[13];

   public C427(File var1) {
      this.f2618 = 254168448 ^ f2617;
      File var4 = new File(var1, "ViaBackwards");
      this.f2616 = var4;
      this.init(var4);
   }

   public Logger getLogger() {
      int var5 = 1802648922;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1536289491) {
         return C28.getInstance().getjLogger();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1966193376) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2106639540
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1536289491
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1806358197
         );

         throw new RuntimeException();
      }
   }

   public void disable() {
      int var3 = 2071031151;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -611619973) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -611619973) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1221328542
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1524093493
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 177557138
         );

         throw new IllegalAccessException();
      }
   }

   public boolean isOutdated() {
      int var4 = 489019186;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -382813808) {
         return false;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -382813808) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 999007938
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1854836823
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 485815431
         );

         throw new RuntimeException();
      }
   }

   public File getDataFolder() {
      int var7 = 1392733105;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1743037046) {
         var7 = 580374293;
         File var4 = this.f2616;
         String var3 = rkxtbfrwun(m2681(), var7);
         return new File(var4, var3);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1743037046) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1504113257
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 348027049
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 22822883
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f2620[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2620[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f2620[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f2620[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f2620[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f2620[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f2620[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f2620[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f2620[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f2620[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f2620[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f2620[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f2620[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(-169861292983043969L).nextInt();
      f2617 = -864000442 ^ var3;
   }

   public static String rkxtbfrwun(byte[] var0, int var1) {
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
         byte[] var28 = f2619;
         int var35 = f2619.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m2680() {
      return new byte[]{
         111,
         116,
         15,
         72,
         43,
         77,
         55,
         47,
         72,
         17,
         92,
         62,
         99,
         39,
         103,
         13,
         12,
         22,
         63,
         96,
         31,
         23,
         100,
         126,
         66,
         40,
         37,
         86,
         47,
         72,
         101,
         99,
         115,
         14,
         85,
         103,
         104,
         33,
         72,
         29,
         32,
         24,
         122,
         89,
         59,
         101,
         97,
         4,
         46,
         88,
         60,
         127,
         70,
         82,
         86,
         54,
         28,
         2,
         78,
         35,
         23,
         107,
         126,
         57,
         14,
         64,
         126,
         91,
         118,
         99,
         74,
         62,
         39,
         37,
         93,
         50,
         17,
         56,
         83,
         87,
         100,
         40,
         118,
         118,
         111,
         113,
         9,
         66,
         49,
         70,
         17,
         28,
         43,
         15,
         57,
         18,
         6,
         95,
         3,
         29,
         104
      };
   }

   private static byte[] m2681() {
      return new byte[]{-92, -77, 63, 24, 28, 22, 5, 120, 123, 66, 100, 103, 80, 119, 83, 17, 53, 92, 10, 53, 47, 72};
   }
}
