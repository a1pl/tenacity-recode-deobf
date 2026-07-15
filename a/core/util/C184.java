package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Map.Entry;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C184<K, V> implements Entry<K, V> {
   private final K f1040;
   private V f1041;
   private static int f1042;
   private transient int f1043;
   private static byte[] f1044 = m933();
   private static String[] f1045 = new String[15];

   public C184(K var1, V var2) {
      int var10 = 772250832;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
            case 154046932:
            case 1912987470:
               var10 = 958969569;
               this.f1043 = 1281480048 ^ f1042;
               var10 = m934(var10, 1455041042);
               var10 = 1394678243 ^ var10;
               this.f1040 = (K)var1;
               var10 = 281824706 ^ var10;
               this.f1041 = (V)var2;
               int var10000 = 1797618779 ^ var10;
               return;
            case 754417188:
               break;
            case 1634219773:
            default:
               throw new IOException();
         }
      }
   }

   @Override
   public K getKey() {
      int var5 = 749356800;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1699887105) {
         return this.f1040;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1699887105) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 504964967
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -524216272
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 460102366
         );

         throw new RuntimeException();
      }
   }

   @Override
   public V getValue() {
      int var5 = 45266306;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 362130448) {
         return this.f1041;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1071890368) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 954897563
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 362130448
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2048169723
         );

         throw new IllegalAccessException();
      }
   }

   @Override
   public V setValue(V var1) {
      int var10 = 1147941886;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 593600498) {
         var10 = 1056028920;
         Object var4 = this.f1041;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -141703231) {
            var10 = 2104498158;
            this.f1041 = (V)var1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -343883917) {
               return (V)var4;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -141703231) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1655139028 ^ var10)) {
               int var10000 = 999535065 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -343883917 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (366242484 ^ var10)) {
                  var10000 = 1090828572 ^ var10;
                  throw new RuntimeException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 593600498) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 977029012);

         throw new IOException("double");
      }
   }

   static {
      f1045[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1045[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1045[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1045[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1045[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1045[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1045[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1045[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1045[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1045[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1045[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1045[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1045[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1045[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1045[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(4549137534578904699L).nextInt();
      f1042 = -181087435 ^ var3;
   }

   public static String rlpvbytwbk(byte[] var0, int var1) {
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
         byte[] var28 = f1044;
         int var35 = f1044.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m933() {
      return new byte[]{
         111,
         98,
         66,
         110,
         50,
         111,
         45,
         90,
         105,
         51,
         41,
         74,
         25,
         106,
         121,
         115,
         66,
         22,
         107,
         32,
         85,
         34,
         107,
         72,
         72,
         100,
         44,
         29,
         20,
         5,
         126,
         110,
         26,
         29,
         127,
         124,
         65,
         94,
         98,
         19,
         52,
         86,
         37,
         64,
         98,
         89,
         11,
         114,
         56,
         35,
         7,
         120,
         92,
         4,
         127,
         36,
         56,
         103,
         59,
         95,
         4,
         72,
         99,
         53,
         122,
         10,
         69
      };
   }

   private static int m934(int var0, int var1) {
      return var1 ^ var0;
   }
}
