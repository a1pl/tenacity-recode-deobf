package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C218 {
   private static int f1240;
   private transient int f1241;
   private static String[] f1242 = new String[17];

   public C218() {
      int var4 = 303696378;
      this.f1241 = 284587152 ^ f1240;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 51536206:
            case 336060608:
               return;
            case 572666421:
               break;
            case 1765641420:
            default:
               throw new IOException();
         }
      }
   }

   public static boolean isKeyDown(int var0) {
      int var10 = 1456056013;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1236453782) {
         var10 = 1322142357;
         if (var0 > 0) {
            m1048(var10, 1082650729);
            return Keyboard.isKeyDown(var0);
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1987204266) {
            byte var2 = 100;
            return Mouse.isButtonDown(var0 + var2);
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -638203077) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (934551137 ^ var10)) {
            int var10000 = 1272589816 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1987204266 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (564792564 ^ var10)) {
               var10000 = 1946706002 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1917704160 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (311132377 ^ var10)) {
                  var10000 = 1039408847 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1236453782 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1643913887 ^ var10)) {
                     var10000 = 570264103 ^ var10;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   static {
      f1242[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f1242[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f1242[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f1242[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f1242[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f1242[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f1242[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f1242[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f1242[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f1242[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f1242[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f1242[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f1242[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f1242[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f1242[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f1242[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f1242[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(6676607061232814389L).nextInt();
      f1240 = 362192928 ^ var3;
   }

   public static String dexlcqdryy(byte[] var0, byte[] var1, int var2) {
      byte[] var7 = Integer.toString(var2).getBytes();
      int var8 = 0;

      while (true) {
         int var16 = var0.length;
         if (var8 >= var16) {
            Charset var30 = StandardCharsets.UTF_16;
            return new String(var0, var30);
         }

         byte var19 = var0[var8];
         int var34 = var7.length;
         int var31 = var8 % var34;
         byte var27 = var7[var31];
         byte var21 = (byte)(var19 ^ var27);
         var0[var8] = var21;
         byte var22 = var0[var8];
         int var36 = var1.length;
         int var33 = var8 % var36;
         byte var29 = var1[var33];
         byte var24 = (byte)(var22 ^ var29);
         var0[var8] = var24;
         var8++;
      }
   }

   private static byte[] m1047() {
      return new byte[]{57};
   }

   private static int m1048(int var0, int var1) {
      return var0 ^ var1;
   }
}
