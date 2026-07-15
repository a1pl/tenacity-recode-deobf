package a.core.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C188 {
   private static int f1067;
   private transient int f1068;
   private static byte[] f1069 = m945();
   private static String[] f1070 = new String[17];

   public C188() {
      this.f1068 = 2051916681 ^ f1067;
   }

   public String uid() {
      int var7 = 776421088;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1916401409) {
         return String.valueOf(C359.INSTANCE.getIntentAccount().client_uid);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1916401409) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1404900965
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 390210410
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1673993319
         );

         throw new RuntimeException();
      }
   }

   public String username() {
      int var7 = 265005775;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 2120046200) {
         return String.valueOf(C359.INSTANCE.getIntentAccount().username);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -761665632) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1073108335
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 2120046200
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 176092897
         );

         throw new IllegalAccessException();
      }
   }

   public String discordTag() {
      int var7 = 1442407309;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1345643414) {
         return String.valueOf(C359.INSTANCE.getIntentAccount().discord_tag);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1345643414) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1899400215
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1508198453
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 838735836
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f1070[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f1070[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f1070[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f1070[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f1070[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f1070[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f1070[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f1070[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f1070[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f1070[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f1070[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f1070[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f1070[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f1070[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f1070[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f1070[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f1070[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(-689719723142326795L).nextInt();
      f1067 = 1137324737 ^ var3;
   }

   public static String uktbihzzyx(byte[] var0, int var1) {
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
         byte[] var27 = f1069;
         int var35 = f1069.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m945() {
      return new byte[]{
         60,
         5,
         116,
         98,
         103,
         84,
         24,
         63,
         78,
         84,
         38,
         11,
         55,
         102,
         44,
         88,
         92,
         121,
         25,
         50,
         125,
         62,
         79,
         112,
         101,
         10,
         99,
         79,
         103,
         27,
         126,
         1,
         63,
         30,
         43,
         61,
         73,
         58,
         123,
         91,
         66,
         90,
         91,
         55,
         21,
         42,
         55,
         100,
         102,
         88,
         8,
         54,
         99,
         60,
         64,
         78,
         75,
         103,
         3,
         23,
         9,
         109,
         24,
         116,
         5,
         56,
         93,
         78,
         30,
         85,
         74,
         4,
         9,
         86,
         33,
         120,
         42,
         68,
         97,
         61,
         97,
         14,
         22,
         44,
         126,
         57,
         32,
         124,
         126
      };
   }
}
