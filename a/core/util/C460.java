package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C460 extends C35 {
   private final String f2964;
   private static int f2965;
   private transient int f2966;
   private static byte[] f2967 = m3108();
   private static String[] f2968 = new String[19];

   public C460(String var1, String var2, String var3, String var4, String var5, String var6, String var7, boolean var8) {
      int var21 = 474488453;
      super(var1, var2, var3, var4, var5, var6, var8);
      m3109(var21, 670218069);
      var21 = 1002088912;
      this.f2966 = 1787430167 ^ f2965;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
            case 62493369:
               var21 = 1925274891;
            case 1830824689:
               var21 = 721307213 ^ var21;
               this.f2964 = var7;
               int var10000 = 454198298 ^ var21;
               return;
            case 753416567:
               break;
            case 944293812:
            default:
               throw new IOException();
         }
      }
   }

   public String getServer() {
      int var5 = 1712658986;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 816370003) {
         return this.f2964;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 816370003) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1967685817
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1001476104
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 810110114
         );

         throw new RuntimeException();
      }
   }

   static {
      f2968[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2968[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2968[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2968[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2968[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2968[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2968[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2968[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2968[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2968[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2968[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2968[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2968[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2968[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2968[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2968[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2968[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2968[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2968[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(5852552779634368092L).nextInt();
      f2965 = -812808789 ^ var3;
   }

   public static String tnszvshgyf(byte[] var0, int var1) {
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
         byte[] var27 = f2967;
         int var35 = f2967.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m3108() {
      return new byte[]{
         80,
         82,
         95,
         97,
         98,
         15,
         76,
         127,
         94,
         117,
         17,
         31,
         68,
         59,
         39,
         10,
         27,
         46,
         71,
         52,
         85,
         90,
         62,
         64,
         46,
         24,
         81,
         100,
         37,
         64,
         51,
         102,
         73,
         11,
         73,
         94,
         9,
         23,
         103,
         36,
         15,
         105,
         82,
         25,
         31,
         23,
         37,
         103,
         56,
         126,
         49,
         84,
         88,
         124,
         15,
         102,
         26,
         50,
         64,
         40,
         49,
         78,
         115,
         16,
         92,
         30,
         59,
         73,
         20,
         9,
         47,
         88,
         36,
         121,
         120,
         95,
         118,
         64,
         56,
         11,
         75,
         82
      };
   }

   private static int m3109(int var0, int var1) {
      return var0 ^ var1;
   }
}
