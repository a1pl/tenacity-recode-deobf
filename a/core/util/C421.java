package a.core.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C421<T> extends C269<T> {
   private static int f2602;
   private transient int f2603;
   private static byte[] f2604 = m2674();
   private static String[] f2605 = new String[15];

   public C421(T var1) {
      int var6 = 1396373900;
      super((T)var1);
      m2675(var6, 596844973);
      var6 = 1890179105;
      this.f2603 = 2076397220 ^ f2602;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6)) {
            case 172581398:
               var6 = 659584097;
            case 356086185:
               int var10000 = 258276577 ^ var6;
               return;
            case 275470140:
            default:
               throw new IllegalAccessException();
            case 566385972:
         }
      }
   }

   @Override
   public void accept(C209<T> var1) {
      int var7 = 1343804546;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -2134465518) {
         var7 = 1112002892;
         Object var4 = this.getObject();
         var1.visitInsertCommand(var4);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 306088546) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 306088546) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2052254543 ^ var7)) {
            int var10000 = 933036527 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -2134465518 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (416935085 ^ var7)) {
               var10000 = 923946288 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1342108471 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1743834345 ^ var7)) {
                  var10000 = 780283430 ^ var7;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   static {
      f2605[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2605[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2605[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f2605[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f2605[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f2605[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f2605[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f2605[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2605[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2605[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2605[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f2605[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f2605[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f2605[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2605[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(7839648304601039981L).nextInt();
      f2602 = -178822018 ^ var3;
   }

   public static String oqltvcswjr(byte[] var0, int var1) {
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
         byte[] var27 = f2604;
         int var35 = f2604.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m2674() {
      return new byte[]{
         20,
         90,
         12,
         119,
         62,
         34,
         15,
         121,
         91,
         12,
         41,
         4,
         87,
         47,
         90,
         52,
         26,
         39,
         74,
         85,
         44,
         45,
         7,
         118,
         37,
         104,
         18,
         56,
         44,
         19,
         35,
         16,
         16,
         19,
         94,
         44,
         31,
         49,
         80,
         5,
         48,
         61,
         91,
         35,
         17,
         5,
         87,
         57,
         30,
         96,
         52,
         123,
         71,
         126,
         92,
         72,
         15,
         8,
         107,
         60,
         57,
         11,
         85,
         69,
         21,
         56,
         114,
         50,
         84,
         30,
         44,
         37,
         8,
         69,
         14,
         127,
         7,
         102,
         117,
         66,
         18,
         25,
         87,
         49,
         5,
         95,
         86,
         100,
         28,
         43,
         44,
         113,
         51,
         16,
         41
      };
   }

   private static int m2675(int var0, int var1) {
      return var1 ^ var0;
   }
}
